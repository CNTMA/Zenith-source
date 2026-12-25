package org.mozilla.javascript;

class DefaultErrorReporter implements ErrorReporter {
   static final DefaultErrorReporter instance = new DefaultErrorReporter();
   private boolean forEval;
   private ErrorReporter chainedReporter;

   private DefaultErrorReporter() {
   }

   static ErrorReporter forEval(ErrorReporter var0) {
      DefaultErrorReporter var1 = new DefaultErrorReporter();
      var1.forEval = true;
      var1.chainedReporter = var0;
      return var1;
   }

   @Override
   public void warning(String var1, String var2, int var3, String var4, int var5) {
      if (this.chainedReporter != null) {
         this.chainedReporter.warning(var1, var2, var3, var4, var5);
      }
   }

   @Override
   public void error(String var1, String var2, int var3, String var4, int var5) {
      if (this.forEval) {
         String var6 = "SyntaxError";
         String var7 = "TypeError";
         String var8 = ": ";
         String var9 = "TypeError: ";
         if (var1.startsWith("TypeError: ")) {
            var6 = "TypeError";
            var1 = var1.substring("TypeError: ".length());
         }

         throw ScriptRuntime.constructError(var6, var1, var2, var3, var4, var5);
      } else if (this.chainedReporter != null) {
         this.chainedReporter.error(var1, var2, var3, var4, var5);
      } else {
         throw this.runtimeError(var1, var2, var3, var4, var5);
      }
   }

   @Override
   public EvaluatorException runtimeError(String var1, String var2, int var3, String var4, int var5) {
      return this.chainedReporter != null
         ? this.chainedReporter.runtimeError(var1, var2, var3, var4, var5)
         : new EvaluatorException(var1, var2, var3, var4, var5);
   }
}
