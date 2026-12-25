package org.zenith;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;

public final class IlI1IlI1lIIlll1 {
   private static I1Ill1ll1IIlIIIllIIlI aby;
   private static boolean abz = true;
   private static float[] Xh = new float[6144];
   private static int[] uh = new int[2048];
   private static int abu;
   private static final int abA = 16;
   private static final int abB = 10;
   private static final int abC = 80;
   private static final IlI1IlI1lIIlll1.II1Il11l111II11IIl[] abD = new IlI1IlI1lIIlll1.II1Il11l111II11IIl[100];
   private static double abE;
   private static double abF;
   private static double abG;
   private static int abH;
   private static int[] abI = new int[512];
   private static int[] abJ = new int[512];
   private static final int[] abK = new int[100];
   private static final int[] abL = new int[100];
   private static final int[] abM = new int[100];
   private static double abN;
   private static double abO;
   private static double abP;
   private static boolean abQ;
   private static boolean abR;
   private static final double abS = 24.0;
   private static boolean abT;
   private static double abU;
   private static double abV;
   private static double abW;
   private static BufferAllocator allocator;
   private static final Matrix4f abX = new Matrix4f();
   private static final Matrix4f abY = new Matrix4f();
   private static final float[] abZ = new float[16];
   private static final List<llII1lIlI1l11lIIlI11IllIlIII> aca = new ArrayList<>(100);
   private static boolean lI1l1lI1llI11l11I1IllI11lII;
   private static boolean acb;
   private static final double acc = 256.0;
   private static double Ku;
   private static double Kv;
   private static double Kw;
   private static float acd;
   private static float ace;
   private static float acf;
   private static float acg = 24.0F;
   private static float ach = 1.0F;
   private static float aci = 0.6F;
   private static float acj = 0.19F;
   private static float ack = 0.3F;
   private static float acl = 1.0F;
   private static float[] acm = new float[]{0.3F, 0.9F, 0.3F};
   private static float[] acn = new float[]{1.0F, 0.98F, 0.94F};
   private static float[] aco = new float[]{0.52F, 0.56F, 0.62F};
   private static final int __avt = __aetherealVaultGate();

   public static boolean isEmpty() {
      return abu == 0;
   }

   public static boolean lIII11IlllIl() {
      return abR;
   }

   public static boolean Il1IIlIIll1IlI1ll1() {
      abz = !abz;
      return abz;
   }

   private IlI1IlI1lIIlll1() {
   }

   private static int Il11lIIlI111Il(float var0, float var1) {
      int var2 = Math.clamp((int)Math.floor((var0 + 80.0F) / 16.0F), 0, 9);
      int var3 = Math.clamp((int)Math.floor((var1 + 80.0F) / 16.0F), 0, 9);
      return var3 * 10 + var2;
   }

   private static void l1IlllIIllllI1II11l1() {
      abQ = false;
      abR = true;
      if (abu == 0) {
         ll1l11I111llIIIlII1();
      } else {
         for (IlI1IlI1lIIlll1.II1Il11l111II11IIl var3 : abD) {
            if (var3 != null) {
               var3.abu = 0;
            }
         }

         int[] var4 = abM;
         Arrays.fill(var4, 0);

         for (int var5 = 0; var5 < abu; var5++) {
            var4[abI[var5]]++;
         }

         if (abJ.length < abu) {
            abJ = new int[Math.max(abu, abJ.length * 2)];
         }

         int var6 = 0;

         for (int var7 = 0; var7 < var4.length; var7++) {
            abK[var7] = var6;
            var6 += var4[var7];
         }

         System.arraycopy(abK, 0, abL, 0, var4.length);
         int var8 = 0;

         while (var8 < abu) {
            abJ[abL[abI[var8]]++] = var8++;
         }

         for (int var9 = 0; var9 < var4.length; var9++) {
            if (var4[var9] > 0) {
               Illll1l1l1Il(var9, abK[var9], var4[var9]);
            }
         }

         abE = abN;
         abF = abO;
         abG = abP;
         abH = abu;
      }
   }

   private static void Illll1l1l1Il(int var0, int var1, int var2) {
      IlI1IlI1lIIlll1.II1Il11l111II11IIl var3 = abD[var0];
      if (var3 == null) {
         var3 = new IlI1IlI1lIIlll1.II1Il11l111II11IIl();
         abD[var0] = var3;
      }

      if (var3.acp == null) {
         var3.acp = new llII1lIlI1l11lIIlI11IllIlIII("zenith snow tile " + var0);
      }

      if (var3.lIIl11l111lIIl1ll(abJ, var1, var2) && !var3.acp.isEmpty()) {
         var3.abu = var2;
      } else {
         var3.acq = 0;
         var3.reset();
         if (allocator == null) {
            allocator = new BufferAllocator(262144);
         }

         allocator.reset();
         BufferBuilder var4 = new BufferBuilder(allocator, DrawMode.QUADS, VertexFormats.POSITION_COLOR);

         for (int var5 = var1; var5 < var1 + var2; var5++) {
            int var6 = abJ[var5];
            int var7 = var6 * 12;
            int var8 = var6 * 4;

            for (int var9 = 0; var9 < 4; var9++) {
               float var10 = Xh[var7 + var9 * 3];
               float var11 = Xh[var7 + var9 * 3 + 1];
               float var12 = Xh[var7 + var9 * 3 + 2];
               var3.UserSearchApi(var10, var11, var12);
               var4.vertex(var10, var11, var12).color(uh[var8 + var9]);
            }
         }

         BuiltBuffer var13 = var4.endNullable();
         if (var13 != null) {
            var3.acp.l1I1IlllIlI(var13);
            var3.abu = var2;
            var3.l1IIl11lI(abJ, var1, var2);
         }
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static void IIIlIIllI1I1lI111I11lIl1lIIl(float var0) {
      acl = Math.clamp(var0, 0.0F, 2.5F);
   }

   public static void II1Il11l111II11IIl(Vec3d var0, l1111IIIII1l var1, float var2) {
      Ku = var0.x;
      Kv = var0.y;
      Kw = var0.z;
      abu = 0;
      abQ = false;
      acb = false;
      float var3 = (float)Math.sqrt(var1.aiJ[0] * var1.aiJ[0] + var1.aiJ[1] * var1.aiJ[1] + var1.aiJ[2] * var1.aiJ[2]);
      if (var3 < 1.0E-5F) {
         var3 = 1.0F;
      }

      acm[0] = var1.aiJ[0] / var3;
      acm[1] = var1.aiJ[1] / var3;
      acm[2] = var1.aiJ[2] / var3;
      System.arraycopy(var1.aiK, 0, acn, 0, 3);
      float var4 = (var1.aiG[0] + var1.aiH[0]) * 0.5F + 0.16F;
      float var5 = (var1.aiG[1] + var1.aiH[1]) * 0.5F + 0.16F;
      float var6 = (var1.aiG[2] + var1.aiH[2]) * 0.5F + 0.17F;
      float var7 = var4 * 0.2126F + var5 * 0.7152F + var6 * 0.0722F;
      var4 = var7 * 0.97F + (var4 - var7) * 0.3F;
      var5 = var7 * 0.99F + (var5 - var7) * 0.3F;
      var6 = var7 * 1.04F + (var6 - var7) * 0.3F;
      float var8 = Math.clamp(var1.ajE, 0.0F, 1.0F);
      if (var8 > 0.0F) {
         float var9 = (var1.aje >> 16 & 0xFF) / 255.0F;
         float var10 = (var1.aje >> 8 & 0xFF) / 255.0F;
         float var11 = (var1.aje & 0xFF) / 255.0F;
         var4 += (var9 - var4) * var8;
         var5 += (var10 - var5) * var8;
         var6 += (var11 - var6) * var8;
      }

      aco[0] = var4;
      aco[1] = var5;
      aco[2] = var6;
      ack = var2;
   }

   private static void I1Il1I1II1ll1l11lIIl1lIllIII() {
      double var0 = Math.floor(Ku);
      double var2 = Math.floor(Kv);
      double var4 = Math.floor(Kw);
      if (!abT || Math.abs(var0 - abU) > 24.0 || Math.abs(var2 - abV) > 24.0 || Math.abs(var4 - abW) > 24.0) {
         abU = var0;
         abV = var2;
         abW = var4;
         abT = true;
      }

      abN = abU;
      abO = abV;
      abP = abW;
   }

   public static void l1I1IlllIlI(
      double var0,
      double var2,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      double var14,
      double var16,
      double var18,
      double var20,
      double var22,
      int var24,
      int var25,
      int var26,
      int var27
   ) {
      if (!abQ) {
         I1Il1I1II1ll1l11lIIl1lIllIII();
         abQ = true;
      }

      ensure(abu + 1);
      int var28 = abu * 12;
      Xh[var28] = (float)(var0 - abN);
      Xh[var28 + 1] = (float)(var2 - abO);
      Xh[var28 + 2] = (float)(var4 - abP);
      Xh[var28 + 3] = (float)(var6 - abN);
      Xh[var28 + 4] = (float)(var8 - abO);
      Xh[var28 + 5] = (float)(var10 - abP);
      Xh[var28 + 6] = (float)(var12 - abN);
      Xh[var28 + 7] = (float)(var14 - abO);
      Xh[var28 + 8] = (float)(var16 - abP);
      Xh[var28 + 9] = (float)(var18 - abN);
      Xh[var28 + 10] = (float)(var20 - abO);
      Xh[var28 + 11] = (float)(var22 - abP);
      int var29 = abu * 4;
      uh[var29] = var24;
      uh[var29 + 1] = var25;
      uh[var29 + 2] = var26;
      uh[var29 + 3] = var27;
      abI[abu] = Il11lIIlI111Il(Xh[var28], Xh[var28 + 2]);
      abu++;
   }

   private static void l1I1IlllIlI(String var0, Matrix4f var1) {
      IlI1Il1I11 var2 = aby.lI11llll1I11II1(var0);
      if (var2 != null) {
         var1.get(abZ);
         var2.UserSearchApi(abZ);
      }
   }

   public static void III11l1Il() {
      I1Il1I1II1ll1l11lIIl1lIllIII();
      abu = 0;
      abQ = true;
      abR = false;
   }

   public static void CloudSocial(float var0, float var1, float var2, float var3) {
      acg = Math.max(1.0F, Math.round(var0));
      ach = var1;
      aci = var2;
      acj = var3;
   }

   public static void l1lll11l1l(MatrixStack var0) {
      if (abQ) {
         long var1 = WProf.lll1ll11III1();
         l1IlllIIllllI1II11l1();
         WProf.Animation(15, var1);
         WProf.III1II11I111(2);
      }

      if (abH != 0 && I1l1I111Il1l1111IIl1Il()) {
         I1Ill1ll1IIlIIIllIIlI var12 = aby.IIIIIlIl111I1lIl();
         if (var12 == null) {
            abu = 0;
         } else {
            acd = (float)II1Il11l111II11IIl(Ku);
            ace = (float)II1Il11l111II11IIl(Kv);
            acf = (float)II1Il11l111II11IIl(Kw);
            l1lll11l1l("Origin", acd, ace, acf);
            l1lll11l1l("SunDir", acm[0], acm[1], acm[2]);
            l1lll11l1l("SunColor", acn[0], acn[1], acn[2]);
            l1lll11l1l("SkyColor", aco[0], aco[1], aco[2]);
            I1lIIII1III1lIlIl1l("GrainScale", acg);
            I1lIIII1III1lIlIl1l("GrainStrength", ach);
            I1lIIII1III1lIlIl1l("CrustAmount", aci);
            I1lIIII1III1lIlIl1l("SparkleAmount", acj);
            I1lIIII1III1lIlIl1l("Wetness", ack);
            I1lIIII1III1lIlIl1l("Sheen", acl);
            I1lIIII1III1lIlIl1l("WrapPeriod", (float)(256.0 * acg));
            RenderState.lllllll1ll11I();
            RenderState.Il1IIlI1II1lIl11();
            RenderState.IlI1I1llIIlI();
            RenderState.II1Il1ll1I1I11I1IIl1I();
            RenderState.I11ll1111lIl11I(true);
            float var2 = (float)(abE - Ku);
            float var3 = (float)(abF - Kv);
            float var4 = (float)(abG - Kw);
            Matrix4f var5 = abX.set(var0.peek().getPositionMatrix()).translate(var2, var3, var4);
            l1I1IlllIlI("InverseView", abY.translation(var2, var3, var4));
            Frustum var6 = IlIlllI1I1lI1lI1.Il11lIl1111lI();
            List var7 = aca;
            var7.clear();

            for (IlI1IlI1lIIlll1.II1Il11l111II11IIl var11 : abD) {
               if (var11 != null
                  && var11.abu != 0
                  && var11.acp != null
                  && !var11.acp.isEmpty()
                  && (
                     var6 == null
                        || var6.isVisible(
                           new Box(
                              abE + var11.lI11111III,
                              abF + var11.lIlll111l1ll111lIlll11l1I1,
                              abG + var11.l1ll11Il1111,
                              abE + var11.IIIl1Il1I1ll1I1I,
                              abF + var11.lll1II1I1111IlIlIl11IlIIll1Il,
                              abG + var11.Il11l1IlI1lI
                           )
                        )
                  )) {
                  var7.add(var11.acp);
               }
            }

            if (!var7.isEmpty()) {
               RenderPipeline var13 = aby.II1Il11l111II11IIl(VertexFormats.POSITION_COLOR, DrawMode.QUADS, RenderState.IIl1Il11l1l11lllIl1IIl11());
               if (var13 != null) {
                  llII1lIlI1l11lIIlI11IllIlIII.II1Il11l111II11IIl(var7, var13, var5, null, aby.ll11IllllI1I1I1I1IIIlIl1Il());
               }

               var7.clear();
            }

            l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl((IllIIlIlIl1I1I111111IIlI11)null);
            RenderState.lIllllll1I11IIIlllI11Il11l1();
            RenderState.III11lIlI();
            abu = 0;
         }
      } else {
         abu = 0;
      }
   }

   public static boolean I1l1I111Il1l1111IIl1Il() {
      if (!acb) {
         lI1l1lI1llI11l11I1IllI11lII = I11IlIlIII11();
         acb = true;
      }

      return lI1l1lI1llI11l11I1IllI11lII;
   }

   private static void ll1l11I111llIIIlII1() {
      abH = 0;

      for (IlI1IlI1lIIlll1.II1Il11l111II11IIl var3 : abD) {
         if (var3 != null) {
            var3.abu = 0;
         }
      }
   }

   public static String lI11lI111III1ll1I1111llII1l1I() {
      if (aby == null) {
         return "программа не создана";
      }

      if (aby.ZN != null) {
         return aby.ZN;
      }

      try {
         if (!l1lllII11IIIlll1I1IIII1I11.I1I1lI111lII1(aby.llIl1Ill1IIII())) {
            return "исходники шейдера не прочитаны";
         } else {
            return aby.lIllIl11I1l1IlIllI1l1l11Il("Origin") ? "ок" : "юниформ Origin не найден";
         }
      } catch (RuntimeException var1) {
         return "программа не загрузилась: " + var1;
      }
   }

   private static void ensure(int var0) {
      if (var0 * 12 > Xh.length) {
         float[] var1 = new float[Math.max(Xh.length * 2, var0 * 12)];
         int[] var2 = new int[Math.max(uh.length * 2, var0 * 4)];
         int[] var3 = new int[Math.max(abI.length * 2, var0)];
         System.arraycopy(Xh, 0, var1, 0, abu * 12);
         System.arraycopy(uh, 0, var2, 0, abu * 4);
         System.arraycopy(abI, 0, var3, 0, abu);
         Xh = var1;
         uh = var2;
         abI = var3;
      }
   }

   public static boolean II1I1IIl1I11I11Il1ll111() {
      if (__avt == 23070) {
         return abz;
      } else {
         throw new IllegalStateException();
      }
   }

   private static boolean I11IlIlIII11() {
      if (aby != null && aby.ZN == null) {
         try {
            return l1lllII11IIIlll1I1IIII1I11.I1I1lI111lII1(aby.llIl1Ill1IIII()) && aby.lIllIl11I1l1IlIllI1l1l11Il("Origin");
         } catch (RuntimeException var1) {
            return false;
         }
      } else {
         return false;
      }
   }

   private static void I1lIIII1III1lIlIl1l(String var0, float var1) {
      IlI1Il1I11 var2 = aby.lI11llll1I11II1(var0);
      if (var2 != null) {
         var2.Illll1l1l1Il(var1);
      }
   }

   public static void l11111II11III11IlIlIlIllIll1() {
      abH = 0;
      abQ = false;
      abu = 0;
      abR = false;
   }

   public void Illll1l1l1Il() {
   }

   private static double II1Il11l111II11IIl(double var0) {
      return var0 - Math.floor(var0 / 256.0) * 256.0;
   }

   public static void lll11I1Il() {
      if (__avt == 23070) {
         if (aby == null) {
            aby = new I1Ill1ll1IIlIIIllIIlI(org.zenith.II1Il11l111II11IIl.II1Il11l111II11IIl("snow/data"), VertexFormats.POSITION_COLOR);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static void l1lll11l1l(String var0, float var1, float var2, float var3) {
      IlI1Il1I11 var4 = aby.lI11llll1I11II1(var0);
      if (var4 != null) {
         var4.l1I1lI1I11(var1, var2, var3);
      }
   }

   public static final class II1Il11l111II11IIl {
      private llII1lIlI1l11lIIlI11IllIlIII acp;
      private int abu;
      private float lI11111III;
      private float lIlll111l1ll111lIlll11l1I1;
      private float l1ll11Il1111;
      private float IIIl1Il1I1ll1I1I;
      private float lll1II1I1111IlIlIl11IlIIll1Il;
      private float Il11l1IlI1lI;
      private int acq;
      private int[] acr = new int[0];
      private int[] acs = new int[0];
      private static final int __avt = 23070;

      private void UserSearchApi(float var1, float var2, float var3) {
         if (var1 < this.lI11111III) {
            this.lI11111III = var1;
         }

         if (var2 < this.lIlll111l1ll111lIlll11l1I1) {
            this.lIlll111l1ll111lIlll11l1I1 = var2;
         }

         if (var3 < this.l1ll11Il1111) {
            this.l1ll11Il1111 = var3;
         }

         if (var1 > this.IIIl1Il1I1ll1I1I) {
            this.IIIl1Il1I1ll1I1I = var1;
         }

         if (var2 > this.lll1II1I1111IlIlIl11IlIIll1Il) {
            this.lll1II1I1111IlIlIl11IlIIll1Il = var2;
         }

         if (var3 > this.Il11l1IlI1lI) {
            this.Il11l1IlI1lI = var3;
         }
      }

      private void l1IIl11lI(int[] var1, int var2, int var3) {
         if (__avt != 23070) {
            throw new IllegalStateException();
         }

         if (this.acr.length < var3 * 12) {
            this.acr = new int[Math.max(var3 * 12, this.acr.length * 2)];
            this.acs = new int[Math.max(var3 * 4, this.acs.length * 2)];
         }

         for (int var4 = 0; var4 < var3; var4++) {
            int var5 = var1[var2 + var4];
            int var6 = var5 * 12;
            int var7 = var5 * 4;

            for (int var8 = 0; var8 < 12; var8++) {
               this.acr[var4 * 12 + var8] = Float.floatToRawIntBits(IlI1IlI1lIIlll1.Xh[var6 + var8]);
            }

            System.arraycopy(IlI1IlI1lIIlll1.uh, var7, this.acs, var4 * 4, 4);
         }

         this.acq = var3;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private boolean lIIl11l111lIIl1ll(int[] var1, int var2, int var3) {
         if (__avt != 23070) {
            throw new IllegalStateException();
         }

         if (this.acq != var3) {
            return false;
         }

         int[] var4 = this.acr;
         int[] var5 = this.acs;

         for (int var6 = 0; var6 < var3; var6++) {
            int var7 = var1[var2 + var6];
            int var8 = var7 * 12;
            int var9 = var7 * 4;
            int var10 = var6 * 12;
            int var11 = var6 * 4;

            for (int var12 = 0; var12 < 12; var12++) {
               if (Float.floatToRawIntBits(IlI1IlI1lIIlll1.Xh[var8 + var12]) != var4[var10 + var12]) {
                  return false;
               }
            }

            for (int var13 = 0; var13 < 4; var13++) {
               if (IlI1IlI1lIIlll1.uh[var9 + var13] != var5[var11 + var13]) {
                  return false;
               }
            }
         }

         return true;
      }

      private void reset() {
         this.lI11111III = Float.MAX_VALUE;
         this.lIlll111l1ll111lIlll11l1I1 = Float.MAX_VALUE;
         this.l1ll11Il1111 = Float.MAX_VALUE;
         this.IIIl1Il1I1ll1I1I = -Float.MAX_VALUE;
         this.lll1II1I1111IlIlIl11IlIIll1Il = -Float.MAX_VALUE;
         this.Il11l1IlI1lI = -Float.MAX_VALUE;
      }
   }
}
