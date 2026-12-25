package org.apache.bcel.verifier.exc;

public abstract class CodeConstraintException extends VerificationException {
   private static final long serialVersionUID = -7265388214714996640L;

   CodeConstraintException() {
   }

   CodeConstraintException(String var1) {
      super(var1);
   }
}
