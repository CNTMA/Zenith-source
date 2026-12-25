package org.mozilla.javascript.tools;

import java.io.PrintStream;
import java.text.MessageFormat;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.ResourceBundle;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.EcmaError;
import org.mozilla.javascript.ErrorReporter;
import org.mozilla.javascript.EvaluatorException;
import org.mozilla.javascript.JavaScriptException;
import org.mozilla.javascript.RhinoException;
import org.mozilla.javascript.SecurityUtilities;
import org.mozilla.javascript.WrappedException;

public class ToolErrorReporter implements ErrorReporter {
   private static final String messagePrefix = "js: ";
   private boolean hasReportedErrorFlag;
   private boolean reportWarnings;
   private PrintStream err;

   public ToolErrorReporter(boolean var1) {
      this(var1, System.err);
   }

   public ToolErrorReporter(boolean var1, PrintStream var2) {
      this.reportWarnings = var1;
      this.err = var2;
   }

   public static String getMessage(String var0) {
      return getMessage(var0, (Object[])null);
   }

   public static String getMessage(String var0, String var1) {
      Object[] var2 = new Object[]{var1};
      return getMessage(var0, var2);
   }

   public static String getMessage(String var0, Object var1, Object var2) {
      Object[] var3 = new Object[]{var1, var2};
      return getMessage(var0, var3);
   }

   public static String getMessage(String var0, Object[] var1) {
      Context var2 = Context.getCurrentContext();
      Locale var3 = var2 == null ? Locale.getDefault() : var2.getLocale();
      ResourceBundle var4 = ResourceBundle.getBundle("org.mozilla.javascript.tools.resources.Messages", var3);

      String var5;
      try {
         var5 = var4.getString(var0);
      } catch (MissingResourceException var7) {
         throw new RuntimeException("no message resource found for message property " + var0);
      }

      if (var1 == null) {
         return var5;
      }

      MessageFormat var6 = new MessageFormat(var5);
      return var6.format(var1);
   }

   private static String getExceptionMessage(RhinoException var0) {
      String var1;
      if (var0 instanceof JavaScriptException) {
         var1 = getMessage("msg.uncaughtJSException", var0.details());
      } else if (var0 instanceof EcmaError) {
         var1 = getMessage("msg.uncaughtEcmaError", var0.details());
      } else if (var0 instanceof EvaluatorException) {
         var1 = var0.details();
      } else {
         var1 = var0.toString();
      }

      return var1;
   }

   @Override
   public void warning(String var1, String var2, int var3, String var4, int var5) {
      if (this.reportWarnings) {
         this.reportErrorMessage(var1, var2, var3, var4, var5, true);
      }
   }

   @Override
   public void error(String var1, String var2, int var3, String var4, int var5) {
      this.hasReportedErrorFlag = true;
      this.reportErrorMessage(var1, var2, var3, var4, var5, false);
   }

   @Override
   public EvaluatorException runtimeError(String var1, String var2, int var3, String var4, int var5) {
      return new EvaluatorException(var1, var2, var3, var4, var5);
   }

   public boolean hasReportedError() {
      return this.hasReportedErrorFlag;
   }

   public boolean isReportingWarnings() {
      return this.reportWarnings;
   }

   public void setIsReportingWarnings(boolean var1) {
      this.reportWarnings = var1;
   }

   public static void reportException(ErrorReporter var0, RhinoException var1) {
      if (var0 instanceof ToolErrorReporter) {
         ((ToolErrorReporter)var0).reportException(var1);
      } else {
         String var2 = getExceptionMessage(var1);
         var0.error(var2, var1.sourceName(), var1.lineNumber(), var1.lineSource(), var1.columnNumber());
      }
   }

   public void reportException(RhinoException var1) {
      if (var1 instanceof WrappedException) {
         WrappedException var2 = (WrappedException)var1;
         var2.printStackTrace(this.err);
      } else {
         String var4 = SecurityUtilities.getSystemProperty("line.separator");
         String var3 = getExceptionMessage(var1) + var4 + var1.getScriptStackTrace();
         this.reportErrorMessage(var3, var1.sourceName(), var1.lineNumber(), var1.lineSource(), var1.columnNumber(), false);
      }
   }

   private void reportErrorMessage(String var1, String var2, int var3, String var4, int var5, boolean var6) {
      if (var3 > 0) {
         String var7 = String.valueOf(var3);
         if (var2 != null) {
            Object[] var8 = new Object[]{var2, var7, var1};
            var1 = getMessage("msg.format3", var8);
         } else {
            Object[] var11 = new Object[]{var7, var1};
            var1 = getMessage("msg.format2", var11);
         }
      } else {
         Object[] var10 = new Object[]{var1};
         var1 = getMessage("msg.format1", var10);
      }

      if (var6) {
         var1 = getMessage("msg.warning", var1);
      }

      this.err.println("js: " + var1);
      if (null != var4) {
         this.err.println("js: " + var4);
         this.err.println("js: " + this.buildIndicator(var5));
      }
   }

   private String buildIndicator(int var1) {
      StringBuilder var2 = new StringBuilder();

      for (int var3 = 0; var3 < var1 - 1; var3++) {
         var2.append(".");
      }

      var2.append("^");
      return var2.toString();
   }
}
