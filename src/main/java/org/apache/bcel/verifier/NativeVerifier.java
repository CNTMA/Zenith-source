package org.apache.bcel.verifier;

import org.apache.bcel.classfile.Utility;

public abstract class NativeVerifier {
   public static void main(String[] var0) {
      if (var0.length != 1) {
         System.out.println("Verifier front-end: need exactly one argument.");
         System.exit(1);
      }

      int var1 = var0[0].lastIndexOf(".class");
      if (var1 != -1) {
         var0[0] = var0[0].substring(0, var1);
      }

      var0[0] = Utility.pathToPackage(var0[0]);

      try {
         Class.forName(var0[0]);
      } catch (ExceptionInInitializerError var3) {
         System.out.println("NativeVerifier: ExceptionInInitializerError encountered on '" + var0[0] + "'.");
         System.out.println(var3);
         System.exit(1);
      } catch (LinkageError var4) {
         System.out.println("NativeVerifier: LinkageError encountered on '" + var0[0] + "'.");
         System.out.println(var4);
         System.exit(1);
      } catch (ClassNotFoundException var5) {
         System.out.println("NativeVerifier: FILE NOT FOUND: '" + var0[0] + "'.");
         System.exit(1);
      } catch (Throwable var6) {
         System.out.println("NativeVerifier: Unspecified verification error on '" + var0[0] + "'.");
         System.exit(1);
      }

      System.out.println("NativeVerifier: Class file '" + var0[0] + "' seems to be okay.");
      System.exit(0);
   }

   private NativeVerifier() {
   }
}
