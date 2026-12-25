package org.apache.bcel.verifier;

public class VerificationResult {
   public static final int VERIFIED_NOTYET = 0;
   public static final int VERIFIED_OK = 1;
   public static final int VERIFIED_REJECTED = 2;
   private static final String VERIFIED_NOTYET_MSG = "Not yet verified.";
   private static final String VERIFIED_OK_MSG = "Passed verification.";
   public static final VerificationResult VR_NOTYET = new VerificationResult(0, "Not yet verified.");
   public static final VerificationResult VR_OK = new VerificationResult(1, "Passed verification.");
   private final int numeric;
   private final String detailMessage;

   public VerificationResult(int var1, String var2) {
      this.numeric = var1;
      this.detailMessage = var2;
   }

   @Override
   public boolean equals(Object var1) {
      if (!(var1 instanceof VerificationResult)) {
         return false;
      }

      VerificationResult var2 = (VerificationResult)var1;
      return var2.numeric == this.numeric && var2.detailMessage.equals(this.detailMessage);
   }

   public String getMessage() {
      return this.detailMessage;
   }

   public int getStatus() {
      return this.numeric;
   }

   @Override
   public int hashCode() {
      return this.numeric ^ this.detailMessage.hashCode();
   }

   @Override
   public String toString() {
      String var1 = "";
      if (this.numeric == 0) {
         var1 = "VERIFIED_NOTYET";
      }

      if (this.numeric == 1) {
         var1 = "VERIFIED_OK";
      }

      if (this.numeric == 2) {
         var1 = "VERIFIED_REJECTED";
      }

      return var1 + "\n" + this.detailMessage + "\n";
   }
}
