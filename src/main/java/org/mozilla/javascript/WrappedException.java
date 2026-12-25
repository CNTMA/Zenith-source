package org.mozilla.javascript;

public class WrappedException extends EvaluatorException {
   private static final long serialVersionUID = -1551979216966520648L;
   private Throwable exception;

   public WrappedException(Throwable var1) {
      super("Wrapped " + var1);
      this.exception = var1;
      this.initCause(var1);
      int[] var2 = new int[]{0};
      String var3 = Context.getSourcePositionFromStack(var2);
      int var4 = var2[0];
      if (var3 != null) {
         this.initSourceName(var3);
      }

      if (var4 != 0) {
         this.initLineNumber(var4);
      }
   }

   public Throwable getWrappedException() {
      return this.exception;
   }

   @Deprecated
   public Object unwrap() {
      return this.getWrappedException();
   }
}
