package org.apache.bcel.verifier;

import org.apache.bcel.Repository;
import org.apache.bcel.classfile.JavaClass;
import org.apache.bcel.classfile.Utility;

public class TransitiveHull implements VerifierFactoryObserver {
   private int indent;

   public static void main(String[] var0) {
      if (var0.length != 1) {
         System.out.println("Need exactly one argument: The root class to verify.");
         System.exit(1);
      }

      int var1 = var0[0].lastIndexOf(".class");
      if (var1 != -1) {
         var0[0] = var0[0].substring(0, var1);
      }

      var0[0] = Utility.pathToPackage(var0[0]);
      TransitiveHull var2 = new TransitiveHull();
      VerifierFactory.attach(var2);
      VerifierFactory.getVerifier(var0[0]);
      VerifierFactory.detach(var2);
   }

   private TransitiveHull() {
   }

   @Override
   public void update(String var1) {
      System.gc();

      for (int var2 = 0; var2 < this.indent; var2++) {
         System.out.print(" ");
      }

      System.out.println(var1);
      this.indent++;
      Verifier var7 = VerifierFactory.getVerifier(var1);
      VerificationResult var3 = var7.doPass1();
      if (var3 != VerificationResult.VR_OK) {
         System.out.println("Pass 1:\n" + var3);
      }

      var3 = var7.doPass2();
      if (var3 != VerificationResult.VR_OK) {
         System.out.println("Pass 2:\n" + var3);
      }

      if (var3 == VerificationResult.VR_OK) {
         try {
            JavaClass var4 = Repository.lookupClass(var7.getClassName());

            for (int var5 = 0; var5 < var4.getMethods().length; var5++) {
               var3 = var7.doPass3a(var5);
               if (var3 != VerificationResult.VR_OK) {
                  System.out.println(var7.getClassName() + ", Pass 3a, method " + var5 + " ['" + var4.getMethods()[var5] + "']:\n" + var3);
               }

               var3 = var7.doPass3b(var5);
               if (var3 != VerificationResult.VR_OK) {
                  System.out.println(var7.getClassName() + ", Pass 3b, method " + var5 + " ['" + var4.getMethods()[var5] + "']:\n" + var3);
               }
            }
         } catch (ClassNotFoundException var6) {
            System.err.println("Could not find class " + var7.getClassName() + " in Repository");
         }
      }

      this.indent--;
   }
}
