package org.apache.bcel.verifier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.apache.bcel.Repository;
import org.apache.bcel.classfile.JavaClass;
import org.apache.bcel.classfile.Utility;
import org.apache.bcel.verifier.statics.Pass1Verifier;
import org.apache.bcel.verifier.statics.Pass2Verifier;
import org.apache.bcel.verifier.statics.Pass3aVerifier;
import org.apache.bcel.verifier.structurals.Pass3bVerifier;
import org.apache.commons.lang3.ArrayUtils;

public class Verifier {
   static final Verifier[] EMPTY_ARRAY = new Verifier[0];
   private final String className;
   private Pass1Verifier p1v;
   private Pass2Verifier p2v;
   private final Map<String, Pass3aVerifier> p3avs = new HashMap<>();
   private final Map<String, Pass3bVerifier> p3bvs = new HashMap<>();

   public static void main(String[] var0) {
      System.out.println("JustIce by Enver Haase, (C) 2001-2002.\n<http://bcel.sourceforge.net>\n<https://commons.apache.org/bcel>\n");

      for (int var1 = 0; var1 < var0.length; var1++) {
         try {
            if (var0[var1].endsWith(".class")) {
               int var2 = var0[var1].lastIndexOf(".class");
               if (var2 != -1) {
                  var0[var1] = var0[var1].substring(0, var2);
               }
            }

            var0[var1] = Utility.pathToPackage(var0[var1]);
            System.out.println("Now verifying: " + var0[var1] + "\n");
            verifyType(var0[var1]);
            Repository.clearCache();
            System.gc();
         } catch (ClassNotFoundException var3) {
            var3.printStackTrace();
         }
      }
   }

   static void verifyType(String var0) throws ClassNotFoundException {
      Verifier var1 = VerifierFactory.getVerifier(var0);
      VerificationResult var2 = var1.doPass1();
      System.out.println("Pass 1:\n" + var2);
      var2 = var1.doPass2();
      System.out.println("Pass 2:\n" + var2);
      if (var2 == VerificationResult.VR_OK) {
         JavaClass var3 = Repository.lookupClass(var0);

         for (int var4 = 0; var4 < var3.getMethods().length; var4++) {
            var2 = var1.doPass3a(var4);
            System.out.println("Pass 3a, method number " + var4 + " ['" + var3.getMethods()[var4] + "']:\n" + var2);
            var2 = var1.doPass3b(var4);
            System.out.println("Pass 3b, method number " + var4 + " ['" + var3.getMethods()[var4] + "']:\n" + var2);
         }
      }

      System.out.println("Warnings:");
      String[] var11 = var1.getMessages();
      if (var11.length == 0) {
         System.out.println("<none>");
      }

      for (String var7 : var11) {
         System.out.println(var7);
      }

      System.out.println("\n");
      var1.flush();
   }

   Verifier(String var1) {
      this.className = var1;
   }

   public VerificationResult doPass1() {
      if (this.p1v == null) {
         this.p1v = new Pass1Verifier(this);
      }

      return this.p1v.verify();
   }

   public VerificationResult doPass2() {
      if (this.p2v == null) {
         this.p2v = new Pass2Verifier(this);
      }

      return this.p2v.verify();
   }

   public VerificationResult doPass3a(int var1) {
      return this.p3avs.computeIfAbsent(Integer.toString(var1), var2 -> new Pass3aVerifier(this, var1)).verify();
   }

   public VerificationResult doPass3b(int var1) {
      return this.p3bvs.computeIfAbsent(Integer.toString(var1), var2 -> new Pass3bVerifier(this, var1)).verify();
   }

   public void flush() {
      this.p1v = null;
      this.p2v = null;
      this.p3avs.clear();
      this.p3bvs.clear();
   }

   public final String getClassName() {
      return this.className;
   }

   public String[] getMessages() throws ClassNotFoundException {
      ArrayList var1 = new ArrayList();
      if (this.p1v != null) {
         this.p1v.getMessagesList().forEach(var1x -> var1.add("Pass 1: " + var1x));
      }

      if (this.p2v != null) {
         this.p2v.getMessagesList().forEach(var1x -> var1.add("Pass 2: " + var1x));
      }

      for (Pass3aVerifier var3 : this.p3avs.values()) {
         int var4 = var3.getMethodNo();

         for (String var8 : var3.getMessages()) {
            var1.add("Pass 3a, method " + var4 + " ('" + Repository.lookupClass(this.className).getMethods()[var4] + "'): " + var8);
         }
      }

      for (Pass3bVerifier var10 : this.p3bvs.values()) {
         int var11 = var10.getMethodNo();

         for (String var15 : var10.getMessages()) {
            var1.add("Pass 3b, method " + var11 + " ('" + Repository.lookupClass(this.className).getMethods()[var11] + "'): " + var15);
         }
      }

      return var1.toArray(ArrayUtils.EMPTY_STRING_ARRAY);
   }
}
