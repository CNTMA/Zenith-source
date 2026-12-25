package org.apache.bcel.verifier.exc;

public abstract class VerificationException extends VerifierConstraintViolatedException {
   private static final long serialVersionUID = 8012776320318623652L;

   VerificationException() {
   }

   VerificationException(String var1) {
      super(var1);
   }

   VerificationException(String var1, Throwable var2) {
      super(var1, var2);
   }
}
