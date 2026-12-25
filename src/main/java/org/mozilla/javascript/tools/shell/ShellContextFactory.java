package org.mozilla.javascript.tools.shell;

import org.mozilla.javascript.Context;
import org.mozilla.javascript.ContextFactory;
import org.mozilla.javascript.ErrorReporter;

public class ShellContextFactory extends ContextFactory {
   private boolean strictMode;
   private boolean warningAsError;
   private int languageVersion = 180;
   private int optimizationLevel;
   private boolean generatingDebug;
   private boolean allowReservedKeywords = true;
   private ErrorReporter errorReporter;
   private String characterEncoding;

   @Override
   protected boolean hasFeature(Context var1, int var2) {
      switch (var2) {
         case 3:
            return this.allowReservedKeywords;
         case 4:
         case 5:
         case 6:
         case 7:
         default:
            return super.hasFeature(var1, var2);
         case 8:
         case 9:
         case 11:
            return this.strictMode;
         case 10:
            return this.generatingDebug;
         case 12:
            return this.warningAsError;
      }
   }

   @Override
   protected void onContextCreated(Context var1) {
      var1.setLanguageVersion(this.languageVersion);
      var1.setOptimizationLevel(this.optimizationLevel);
      if (this.errorReporter != null) {
         var1.setErrorReporter(this.errorReporter);
      }

      var1.setGeneratingDebug(this.generatingDebug);
      super.onContextCreated(var1);
   }

   public void setStrictMode(boolean var1) {
      this.checkNotSealed();
      this.strictMode = var1;
   }

   public void setWarningAsError(boolean var1) {
      this.checkNotSealed();
      this.warningAsError = var1;
   }

   public void setLanguageVersion(int var1) {
      Context.checkLanguageVersion(var1);
      this.checkNotSealed();
      this.languageVersion = var1;
   }

   public void setOptimizationLevel(int var1) {
      Context.checkOptimizationLevel(var1);
      this.checkNotSealed();
      this.optimizationLevel = var1;
   }

   public void setErrorReporter(ErrorReporter var1) {
      if (var1 == null) {
         throw new IllegalArgumentException();
      }

      this.errorReporter = var1;
   }

   public void setGeneratingDebug(boolean var1) {
      this.generatingDebug = var1;
   }

   public String getCharacterEncoding() {
      return this.characterEncoding;
   }

   public void setCharacterEncoding(String var1) {
      this.characterEncoding = var1;
   }

   public void setAllowReservedKeywords(boolean var1) {
      this.allowReservedKeywords = var1;
   }
}
