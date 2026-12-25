package org.zenith;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Random;

public final class lIll1II1l111IIIIII1l {
   public static final int II111lI11I111I11Ill111 = 0;
   public static final int lll1I1111l1l1 = 1;
   public static final int lIIII1III1IlIIIl1I = 2;
   public static final int l1lIIII1 = 3;
   public static final int IlI1ll11l1llll11lll1IllIl1 = 4;
   public static final String[] I11Il11lllllllI1IlllI = new String[]{"flick", "correction", "tracking", "settle"};
   public static final int llIl1lI1I1lIlllIIII1llIlI1lI = 8;
   private static final float[] I1lll1Il1I1IlIlIIll = new float[]{1.0F, 1.0F, 0.5F, 0.5F, 0.0F, 0.0F, 0.6F, 0.6F};
   private static final String l11l11III1111Il1Il11l1I1lllll = "/assets/zenith/aimpipe/intent_library_rt.json";
   private static final Path IIl1lIllIll1IlIlI1IlI1l = Path.of("intent_library_rt.json");
   private static final Path[] I11II11I11IIl1I1 = new Path[]{
      Path.of("..", "scripts", "motor_intents", "out", "intent_library_rt.json"), Path.of("scripts", "motor_intents", "out", "intent_library_rt.json")
   };
   private final lIll1II1l111IIIIII1l.l1I1IlllIlI[] ll11l1Il1l1IlIll;
   private final lIll1II1l111IIIIII1l.II1Il11l111II11IIl[] l1IlIlI1111II11lIIll = new lIll1II1l111IIIIII1l.II1Il11l111II11IIl[4];
   private static final int __avt = __aetherealVaultGate();

   private lIll1II1l111IIIIII1l(lIll1II1l111IIIIII1l.l1I1IlllIlI[] var1, float[][] var2) {
      this.ll11l1Il1l1IlIll = var1;
      int[] var3 = new int[4];

      for (lIll1II1l111IIIIII1l.l1I1IlllIlI var7 : var1) {
         var3[var7.lII1llIII1l1IllIl]++;
      }

      for (int var16 = 0; var16 < 4; var16++) {
         lIll1II1l111IIIIII1l.II1Il11l111II11IIl var18 = new lIll1II1l111IIIIII1l.II1Il11l111II11IIl();
         int var21 = var3[var16];
         var18.lIlI1llIl1l11lI1111l = new int[var21];
         var18.IlIll1I1llI = new float[var21][8];
         var18.ll1lI1l1IIIlIII1l1l11l1lI = new float[var21];
         var18.llllI1IlllII1 = new float[var21];
         var18.l1llI1111IlIl1 = new float[var21];
         var18.Ill11111Ill11lI1ll111I11I1lII = new float[var21];
         var18.II11ll1l11Il1IIllIl1l1l11l1ll = new float[var21];
         var18.l11IlIlI1IllllllI1llI1l1 = new float[var21];
         var18.l11l11Il1 = new float[var21];
         var18.lI11Ill111Il11111l1Ill1l1IlIlI = new float[var21];
         this.l1IlIlI1111II11lIIll[var16] = var18;
      }

      int[] var17 = new int[4];

      for (lIll1II1l111IIIIII1l.l1I1IlllIlI var8 : var1) {
         lIll1II1l111IIIIII1l.II1Il11l111II11IIl var9 = this.l1IlIlI1111II11lIIll[var8.lII1llIII1l1IllIl];
         Object var10 = var17[var8.lII1llIII1l1IllIl]++;
         var9.lIlI1llIl1l11lI1111l[var10] = var8.l1I1IIIlII11llIII;
         System.arraycopy(var2[var8.l1I1IIIlII11llIII], 0, var9.IlIll1I1llI[var10], 0, 8);
         var9.ll1lI1l1IIIlIII1l1l11l1lI[var10] = var8.ll1lll1I1lll1II11Il;
         var9.llllI1IlllII1[var10] = var8.II111IlI1l1II11111I1l1;
         var9.l1llI1111IlIl1[var10] = var8.length();
         var9.Ill11111Ill11lI1ll111I11I1lII[var10] = var8.IlIIllIllIl1lllII1lIl1I1Il[0];
         var9.II11ll1l11Il1IIllIl1l1l11l1ll[var10] = var8.IlI111lIl1Il1II1111Il[0];
         int var11 = Math.min(var8.length(), 4);
         int var12 = 0;
         int var13 = 0;

         for (int var14 = 0; var14 < var11; var14++) {
            var12 += var8.IlIIllIllIl1lllII1lIl1I1Il[var14];
            var13 += var8.IlI111lIl1Il1II1111Il[var14];
         }

         var9.l11IlIlI1IllllllI1llI1l1[var10] = var12;
         var9.l11l11Il1[var10] = var13;
         var9.lI11Ill111Il11111l1Ill1l1IlIlI[var10] = var11;
      }

      for (int var20 = 0; var20 < 4; var20++) {
         lIll1II1l111IIIIII1l.II1Il11l111II11IIl var23 = this.l1IlIlI1111II11lIIll[var20];
         int var25 = var23.lIlI1llIl1l11lI1111l.length;
         if (var25 == 0) {
            throw new IllegalStateException("library has no primitives of intent " + I11Il11lllllllI1IlllI[var20]);
         }

         for (int var26 = 0; var26 < 8; var26++) {
            double var27 = 0.0;

            for (int var29 = 0; var29 < var25; var29++) {
               var27 += var23.IlIll1I1llI[var29][var26];
            }

            var27 /= var25;
            double var30 = 0.0;

            for (int var31 = 0; var31 < var25; var31++) {
               double var33 = var23.IlIll1I1llI[var31][var26] - var27;
               var30 += var33 * var33;
            }

            double var32 = Math.max(Math.sqrt(var30 / var25), 1.0E-6);
            var23.IIl11lI1llI1I11[var26] = (float)var27;
            var23.std[var26] = (float)var32;

            for (int var15 = 0; var15 < var25; var15++) {
               var23.IlIll1I1llI[var15][var26] = (float)((var23.IlIll1I1llI[var15][var26] - var27) / var32);
            }
         }
      }
   }

   public static lIll1II1l111IIIIII1l Il1ll1llllIl() {
      lIll1II1l111IIIIII1l var0 = SkullItemFilter(IIl1lIllIll1IlIlI1IlI1l);
      if (var0 != null) {
         return var0;
      }

      for (Path var4 : I11II11I11IIl1I1) {
         var0 = SkullItemFilter(var4);
         if (var0 != null) {
            return var0;
         }
      }

      return I111IIlI1Ill1IIlll();
   }

   private static int[] II1Il11l111II11IIl(double[] var0, int var1) {
      Integer[] var2 = new Integer[var0.length];

      for (int var3 = 0; var3 < var0.length; var3++) {
         var2[var3] = var3;
      }

      Arrays.sort(var2, (var1x, var2x) -> Double.compare(var0[var1x], var0[var2x]));
      int[] var5 = new int[var1];

      for (int var4 = 0; var4 < var1; var4++) {
         var5[var4] = var2[var4];
      }

      return var5;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static lIll1II1l111IIIIII1l IlllIlllllllIIlI1lI11I11lIll(String var0, String var1) {
      JsonObject var2 = JsonParser.parseString(var0).getAsJsonObject();
      if (var2.get("format_version").getAsInt() == 1 && "motor_intent_runtime_library".equals(var2.get("artifact").getAsString())) {
         JsonArray var3 = var2.getAsJsonArray("intent_types");
         if (var3.size() != 4) {
            throw new IllegalStateException("intent taxonomy mismatch");
         }

         for (int var4 = 0; var4 < 4; var4++) {
            if (!I11Il11lllllllI1IlllI[var4].equals(var3.get(var4).getAsString())) {
               throw new IllegalStateException("intent taxonomy mismatch at " + var4);
            }
         }

         JsonArray var15 = var2.getAsJsonArray("primitives");
         lIll1II1l111IIIIII1l.l1I1IlllIlI[] var5 = new lIll1II1l111IIIIII1l.l1I1IlllIlI[var15.size()];
         float[][] var6 = new float[var15.size()][8];

         for (int var7 = 0; var7 < var15.size(); var7++) {
            JsonArray var8 = var15.get(var7).getAsJsonArray();
            int var9 = var8.get(0).getAsInt();
            if (var9 < 0 || var9 >= 4) {
               throw new IllegalStateException("bad intent index " + var9);
            }

            JsonArray var10 = var8.get(1).getAsJsonArray();
            if (var10.size() < 1) {
               throw new IllegalStateException("empty primitive " + var7);
            }

            int[] var11 = new int[var10.size()];
            int[] var12 = new int[var10.size()];

            for (int var13 = 0; var13 < var10.size(); var13++) {
               JsonArray var14 = var10.get(var13).getAsJsonArray();
               var11[var13] = var14.get(0).getAsInt();
               var12[var13] = var14.get(1).getAsInt();
            }

            JsonArray var17 = var8.get(2).getAsJsonArray();
            if (var17.size() != 8) {
               throw new IllegalStateException("bad descriptor size for primitive " + var7);
            }

            for (int var18 = 0; var18 < 8; var18++) {
               var6[var7][var18] = var17.get(var18).getAsFloat();
            }

            var5[var7] = new lIll1II1l111IIIIII1l.l1I1IlllIlI(var7, var9, var11, var12);
         }

         if (var2.has("count") && var2.get("count").getAsInt() != var5.length) {
            throw new IllegalStateException("library count mismatch");
         }

         lIll1II1l111IIIIII1l var16 = new lIll1II1l111IIIIII1l(var5, var6);
         System.out.println("[MotorIntent] loaded library " + var1 + " (" + var5.length + " primitives)");
         return var16;
      } else {
         throw new IllegalStateException("unsupported motor-intent library artifact");
      }
   }

   private static lIll1II1l111IIIIII1l SkullItemFilter(Path var0) {
      try {
         return !Files.isRegularFile(var0)
            ? null
            : IlllIlllllllIIlI1lI11I11lIll(Files.readString(var0, StandardCharsets.UTF_8), var0.toAbsolutePath().toString());
      } catch (Throwable var2) {
         System.err.println("[MotorIntent] failed to load " + var0 + ": " + var2);
         return null;
      }
   }

   private static lIll1II1l111IIIIII1l I111IIlI1Ill1IIlll() {
      try (InputStream var0 = lIll1II1l111IIIIII1l.class.getResourceAsStream("/assets/zenith/aimpipe/intent_library_rt.json")) {
         return var0 == null
            ? null
            : IlllIlllllllIIlI1lI11I11lIll(new String(var0.readAllBytes(), StandardCharsets.UTF_8), "/assets/zenith/aimpipe/intent_library_rt.json");
      } catch (Throwable var5) {
         System.err.println("[MotorIntent] failed to load /assets/zenith/aimpipe/intent_library_rt.json: " + var5);
         return null;
      }
   }

   public lIll1II1l111IIIIII1l.l1I1IlllIlI IIlIlll11I1III1IIlIl111111ll(int var1) {
      if (__avt == 23070) {
         return this.ll11l1Il1l1IlIll[var1];
      } else {
         throw new IllegalStateException();
      }
   }

   public int size() {
      if (__avt == 23070) {
         return this.ll11l1Il1l1IlIll.length;
      } else {
         throw new IllegalStateException();
      }
   }

   public lIll1II1l111IIIIII1l.l1I1IlllIlI II1Il11l111II11IIl(
      int var1,
      double[] var2,
      lIll1II1l111IIIIII1l.IllI1l1l1 var3,
      Random var4,
      int var5,
      double var6,
      int var8,
      double var9,
      double var11,
      double var13,
      double var15,
      double var17,
      double var19
   ) {
      lIll1II1l111IIIIII1l.II1Il11l111II11IIl var21 = this.l1IlIlI1111II11lIIll[var1];
      int var22 = var21.lIlI1llIl1l11lI1111l.length;
      double[] var23 = new double[var22];

      for (int var24 = 0; var24 < var22; var24++) {
         double var25 = 0.0;
         float[] var27 = var21.IlIll1I1llI[var24];

         for (int var28 = 0; var28 < 8; var28++) {
            if (I1lll1Il1I1IlIlIIll[var28] != 0.0F) {
               double var29 = (var2[var28] - var21.IIl11lI1llI1I11[var28]) / var21.std[var28];
               double var31 = (var27[var28] - var29) * I1lll1Il1I1IlIlIIll[var28];
               var25 += var31 * var31;
            }
         }

         var23[var24] = Math.sqrt(var25);
         if (var21.lIlI1llIl1l11lI1111l[var24] == var8 && var22 > 1) {
            var23[var24] = Double.POSITIVE_INFINITY;
         }
      }

      int var50 = Math.min(var5 * 4, var22);
      int[] var51 = II1Il11l111II11IIl(var23, var50);
      double var26 = Math.hypot(var3.I1Illl1Il111IIIl, var3.l11Il1llIl11l11IIlII1I);
      boolean var52 = var13 > 0.0 && (var3.lI1IlI111II111llI1l111 != 0 || var3.l1lIIIl11IIllI1 != 0);
      double var53 = Math.hypot(var3.lI1IlI111II111llI1l111, var3.l1lIIIl11IIllI1);
      double[] var54 = new double[var50];

      for (int var32 = 0; var32 < var50; var32++) {
         int var33 = var51[var32];
         double var34 = var23[var33];
         if (var9 > 0.0) {
            double var36 = var3.I1Illl1Il111IIIl - var21.ll1lI1l1IIIlIII1l1l11l1lI[var33] + var3.llIl1I11111IIIIII11II111I * var21.l1llI1111IlIl1[var33];
            double var38 = var3.l11Il1llIl11l11IIlII1I - var21.llllI1IlllII1[var33] + var3.llIlIl1lII1II1ll11 * var21.l1llI1111IlIl1[var33];
            double var40 = Math.max(var3.I1111I1lIlIll * var11, 1.0);
            double var42 = Math.max(var3.Illl11l1IllllIl11II11IllII1 * var11, 1.0);
            double var44 = Math.max(Math.abs(var36) - var40, 0.0);
            double var46 = Math.max(Math.abs(var38) - var42, 0.0);
            double var48 = Math.hypot(var44, var46);
            var34 += var9 * Math.log1p(var48);
         }

         if (var52) {
            double var59 = var21.Ill11111Ill11lI1ll111I11I1lII[var33] - var3.lI1IlI111II111llI1l111;
            double var61 = var21.II11ll1l11Il1IIllIl1l1l11l1ll[var33] - var3.l1lIIIl11IIllI1;
            double var64 = Math.hypot(var59, var61);
            double var68 = Math.hypot(var21.Ill11111Ill11lI1ll111I11I1lII[var33], var21.II11ll1l11Il1IIllIl1l1l11l1ll[var33]);
            var34 += var13 * (var64 / (var53 + var68 + 1.0));
         }

         if (var15 > 0.0 && var26 > var19) {
            double var60 = var3.I1Illl1Il111IIIl
               - var21.l11IlIlI1IllllllI1llI1l1[var33]
               + var3.llIl1I11111IIIIII11II111I * var21.lI11Ill111Il11111l1Ill1l1IlIlI[var33];
            double var62 = var3.l11Il1llIl11l11IIlII1I - var21.l11l11Il1[var33] + var3.llIlIl1lII1II1ll11 * var21.lI11Ill111Il11111l1Ill1l1IlIlI[var33];
            double var65 = Math.hypot(var60, var62) / var26;
            var34 += var15 * Math.abs(var65 - var17);
         }

         var54[var32] = var34;
      }

      int var55 = Math.min(var5, var50);
      int[] var56 = II1Il11l111II11IIl(var54, var55);
      if (var6 <= 1.0E-9) {
         return this.ll11l1Il1l1IlIll[var21.lIlI1llIl1l11lI1111l[var51[var56[0]]]];
      }

      double[] var57 = new double[var55];

      for (int var35 = 0; var35 < var55; var35++) {
         var57[var35] = var54[var56[var35]];
      }

      double var58 = Math.max(l1I1IlllIlI(var57), 1.0E-6);
      double[] var37 = new double[var55];
      double var63 = Double.NEGATIVE_INFINITY;

      for (int var66 = 0; var66 < var55; var66++) {
         var37[var66] = -var57[var66] / (var58 * var6);
         var63 = Math.max(var63, var37[var66]);
      }

      double var67 = 0.0;

      for (int var69 = 0; var69 < var55; var69++) {
         var37[var69] = Math.exp(var37[var69] - var63);
         var67 += var37[var69];
      }

      double var70 = var4.nextDouble() * var67;
      int var71 = var55 - 1;
      double var45 = 0.0;

      for (int var47 = 0; var47 < var55; var47++) {
         var45 += var37[var47];
         if (var70 <= var45) {
            var71 = var47;
            break;
         }
      }

      return this.ll11l1Il1l1IlIll[var21.lIlI1llIl1l11lI1111l[var51[var56[var71]]]];
   }

   private static double l1I1IlllIlI(double[] var0) {
      double[] var1 = (double[])var0.clone();
      Arrays.sort(var1);
      int var2 = var1.length / 2;
      return var1.length % 2 == 1 ? var1[var2] : 0.5 * (var1[var2 - 1] + var1[var2]);
   }

   public static final class II1Il11l111II11IIl {
      int[] lIlI1llIl1l11lI1111l;
      float[][] IlIll1I1llI;
      float[] IIl11lI1llI1I11 = new float[8];
      float[] std = new float[8];
      float[] ll1lI1l1IIIlIII1l1l11l1lI;
      float[] llllI1IlllII1;
      float[] l1llI1111IlIl1;
      float[] Ill11111Ill11lI1ll111I11I1lII;
      float[] II11ll1l11Il1IIllIl1l1l11l1ll;
      float[] l11IlIlI1IllllllI1llI1l1;
      float[] l11l11Il1;
      float[] lI11Ill111Il11111l1Ill1l1IlIlI;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }

   public static final class IllI1l1l1 {
      public double I1Illl1Il111IIIl;
      public double l11Il1llIl11l11IIlII1I;
      public double llIl1I11111IIIIII11II111I;
      public double llIlIl1lII1II1ll11;
      public double I1111I1lIlIll;
      public double Illl11l1IllllIl11II11IllII1;
      public int lI1IlI111II111llI1l111;
      public int l1lIIIl11IIllI1;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }

   public static final class l1I1IlllIlI {
      public final int l1I1IIIlII11llIII;
      public final int lII1llIII1l1IllIl;
      public final int[] IlIIllIllIl1lllII1lIl1I1Il;
      public final int[] IlI111lIl1Il1II1111Il;
      public final int ll1lll1I1lll1II11Il;
      public final int II111IlI1l1II11111I1l1;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private l1I1IlllIlI(int var1, int var2, int[] var3, int[] var4) {
         this.l1I1IIIlII11llIII = var1;
         this.lII1llIII1l1IllIl = var2;
         this.IlIIllIllIl1lllII1lIl1I1Il = var3;
         this.IlI111lIl1Il1II1111Il = var4;
         int var5 = 0;
         int var6 = 0;

         for (int var7 = 0; var7 < var3.length; var7++) {
            var5 += var3[var7];
            var6 += var4[var7];
         }

         this.ll1lll1I1lll1II11Il = var5;
         this.II111IlI1l1II11111I1l1 = var6;
      }

      public int length() {
         if (__avt == 23070) {
            return this.IlIIllIllIl1lllII1lIl1I1Il.length;
         } else {
            throw new IllegalStateException();
         }
      }
   }
}
