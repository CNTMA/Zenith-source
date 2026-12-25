package org.mozilla.javascript;

import java.io.CharArrayWriter;
import java.io.FilenameFilter;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public abstract class RhinoException extends RuntimeException {
   private static final Pattern JAVA_STACK_PATTERN = Pattern.compile("_c_(.*)_\\d+");
   private static final long serialVersionUID = 1883500631321581169L;
   private static StackStyle stackStyle = StackStyle.RHINO;
   private String sourceName;
   private int lineNumber;
   private String lineSource;
   private int columnNumber;
   Object interpreterStackInfo;
   int[] interpreterLineData;

   RhinoException() {
      Evaluator var1 = Context.createInterpreter();
      if (var1 != null) {
         var1.captureStackInfo(this);
      }
   }

   RhinoException(String var1) {
      super(var1);
      Evaluator var2 = Context.createInterpreter();
      if (var2 != null) {
         var2.captureStackInfo(this);
      }
   }

   @Override
   public final String getMessage() {
      String var1 = this.details();
      if (this.sourceName != null && this.lineNumber > 0) {
         StringBuilder var2 = new StringBuilder(var1);
         var2.append(" (");
         var2.append(this.sourceName);
         if (this.lineNumber > 0) {
            var2.append('#');
            var2.append(this.lineNumber);
         }

         var2.append(')');
         return var2.toString();
      } else {
         return var1;
      }
   }

   public String details() {
      return super.getMessage();
   }

   public final String sourceName() {
      return this.sourceName;
   }

   public final void initSourceName(String var1) {
      if (var1 == null) {
         throw new IllegalArgumentException();
      }

      if (this.sourceName != null) {
         throw new IllegalStateException();
      }

      this.sourceName = var1;
   }

   public final int lineNumber() {
      return this.lineNumber;
   }

   public final void initLineNumber(int var1) {
      if (var1 <= 0) {
         throw new IllegalArgumentException(String.valueOf(var1));
      }

      if (this.lineNumber > 0) {
         throw new IllegalStateException();
      }

      this.lineNumber = var1;
   }

   public final int columnNumber() {
      return this.columnNumber;
   }

   public final void initColumnNumber(int var1) {
      if (var1 <= 0) {
         throw new IllegalArgumentException(String.valueOf(var1));
      }

      if (this.columnNumber > 0) {
         throw new IllegalStateException();
      }

      this.columnNumber = var1;
   }

   public final String lineSource() {
      return this.lineSource;
   }

   public final void initLineSource(String var1) {
      if (var1 == null) {
         throw new IllegalArgumentException();
      }

      if (this.lineSource != null) {
         throw new IllegalStateException();
      }

      this.lineSource = var1;
   }

   final void recordErrorOrigin(String var1, int var2, String var3, int var4) {
      if (var2 == -1) {
         var2 = 0;
      }

      if (var1 != null) {
         this.initSourceName(var1);
      }

      if (var2 != 0) {
         this.initLineNumber(var2);
      }

      if (var3 != null) {
         this.initLineSource(var3);
      }

      if (var4 != 0) {
         this.initColumnNumber(var4);
      }
   }

   private String generateStackTrace() {
      CharArrayWriter var1 = new CharArrayWriter();
      super.printStackTrace(new PrintWriter(var1));
      String var2 = var1.toString();
      Evaluator var3 = Context.createInterpreter();
      return var3 != null ? var3.getPatchedStack(this, var2) : null;
   }

   public String getScriptStackTrace() {
      return this.getScriptStackTrace(-1, null);
   }

   public String getScriptStackTrace(int var1, String var2) {
      ScriptStackElement[] var3 = this.getScriptStack(var1, var2);
      return formatStackTrace(var3, this.details());
   }

   static String formatStackTrace(ScriptStackElement[] var0, String var1) {
      StringBuilder var2 = new StringBuilder();
      String var3 = SecurityUtilities.getSystemProperty("line.separator");
      if (stackStyle == StackStyle.V8 && !"null".equals(var1)) {
         var2.append(var1);
         var2.append(var3);
      }

      for (ScriptStackElement var7 : var0) {
         switch (stackStyle) {
            case MOZILLA:
               var7.renderMozillaStyle(var2);
               var2.append(var3);
               break;
            case MOZILLA_LF:
               var7.renderMozillaStyle(var2);
               var2.append('\n');
               break;
            case V8:
               var7.renderV8Style(var2);
               var2.append(var3);
               break;
            case RHINO:
               var7.renderJavaStyle(var2);
               var2.append(var3);
         }
      }

      return var2.toString();
   }

   @Deprecated
   public String getScriptStackTrace(FilenameFilter var1) {
      return this.getScriptStackTrace();
   }

   public ScriptStackElement[] getScriptStack() {
      return this.getScriptStack(-1, null);
   }

   public ScriptStackElement[] getScriptStack(int var1, String var2) {
      ArrayList var3 = new ArrayList();
      ScriptStackElement[][] var4 = (ScriptStackElement[][])null;
      if (this.interpreterStackInfo != null) {
         Evaluator var5 = Context.createInterpreter();
         if (var5 instanceof Interpreter) {
            var4 = ((Interpreter)var5).getScriptStackElements(this);
         }
      }

      int var18 = 0;
      StackTraceElement[] var6 = this.getStackTrace();
      int var7 = 0;
      boolean var8 = var2 == null;

      for (StackTraceElement var12 : var6) {
         String var13 = var12.getFileName();
         if (!var12.getMethodName().startsWith("_c_") || var12.getLineNumber() <= -1 || var13 != null && var13.endsWith(".java")) {
            if ("org.mozilla.javascript.Interpreter".equals(var12.getClassName())
               && "interpretLoop".equals(var12.getMethodName())
               && var4 != null
               && var4.length > var18) {
               for (ScriptStackElement var17 : var4[var18++]) {
                  if (!var8 && var2.equals(var17.functionName)) {
                     var8 = true;
                  } else if (var8 && (var1 < 0 || var7 < var1)) {
                     var3.add(var17);
                     var7++;
                  }
               }
            }
         } else {
            String var14 = var12.getMethodName();
            Matcher var15 = JAVA_STACK_PATTERN.matcher(var14);
            var14 = !"_c_script_0".equals(var14) && var15.find() ? var15.group(1) : null;
            if (!var8 && var2.equals(var14)) {
               var8 = true;
            } else if (var8 && (var1 < 0 || var7 < var1)) {
               String var16 = var13 == null ? "(unknown)" : var13;
               var3.add(new ScriptStackElement(var16, var14, var12.getLineNumber()));
               var7++;
            }
         }
      }

      return var3.toArray(new ScriptStackElement[0]);
   }

   @Override
   public void printStackTrace(PrintWriter var1) {
      if (this.interpreterStackInfo == null) {
         super.printStackTrace(var1);
      } else {
         var1.print(this.generateStackTrace());
      }
   }

   @Override
   public void printStackTrace(PrintStream var1) {
      if (this.interpreterStackInfo == null) {
         super.printStackTrace(var1);
      } else {
         var1.print(this.generateStackTrace());
      }
   }

   public static boolean usesMozillaStackStyle() {
      return stackStyle == StackStyle.MOZILLA;
   }

   public static void useMozillaStackStyle(boolean var0) {
      stackStyle = var0 ? StackStyle.MOZILLA : StackStyle.RHINO;
   }

   public static void setStackStyle(StackStyle var0) {
      stackStyle = var0;
   }

   public static StackStyle getStackStyle() {
      return stackStyle;
   }

   static {
      String var0 = System.getProperty("rhino.stack.style");
      if (var0 != null) {
         if ("Rhino".equalsIgnoreCase(var0)) {
            stackStyle = StackStyle.RHINO;
         } else if ("Mozilla".equalsIgnoreCase(var0)) {
            stackStyle = StackStyle.MOZILLA;
         } else if ("V8".equalsIgnoreCase(var0)) {
            stackStyle = StackStyle.V8;
         }
      }
   }
}
