package org.apache.bcel.verifier.exc;

public abstract class VerifierConstraintViolatedException extends RuntimeException {
   private static final long serialVersionUID = 2946136970490179465L;
   private String detailMessage;

   VerifierConstraintViolatedException() {
   }

   VerifierConstraintViolatedException(String var1) {
      super(var1);
      this.detailMessage = var1;
   }

   VerifierConstraintViolatedException(String var1, Throwable var2) {
      super(var1, var2);
      this.detailMessage = var1;
   }

   public void extendMessage(String var1, String var2) {
      if (var1 == null) {
         var1 = "";
      }

      if (this.detailMessage == null) {
         this.detailMessage = "";
      }

      if (var2 == null) {
         var2 = "";
      }

      this.detailMessage = var1 + this.detailMessage + var2;
   }

   @Override
   public String getMessage() {
      return this.detailMessage;
   }
}
