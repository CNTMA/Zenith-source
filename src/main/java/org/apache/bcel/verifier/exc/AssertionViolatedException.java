package org.apache.bcel.verifier.exc;

import java.util.Arrays;

public final class AssertionViolatedException extends RuntimeException {
   private static final long serialVersionUID = -129822266349567409L;
   private String detailMessage;

   public static void main(String[] var0) {
      AssertionViolatedException var1 = new AssertionViolatedException(Arrays.toString(var0));
      var1.extendMessage("\nFOUND:\n\t", "\nExiting!!\n");
      throw var1;
   }

   public AssertionViolatedException() {
   }

   public AssertionViolatedException(String var1) {
      String var2;
      super(var2 = "INTERNAL ERROR: " + var1);
      this.detailMessage = var2;
   }

   public AssertionViolatedException(String var1, Throwable var2) {
      String var3;
      super(var3 = "INTERNAL ERROR: " + var1, var2);
      this.detailMessage = var3;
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
