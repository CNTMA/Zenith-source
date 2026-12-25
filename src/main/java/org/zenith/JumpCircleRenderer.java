package org.zenith;

import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.SourceFactor;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.Arrays;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.lwjgl.opengl.GL11;

public final class JumpCircleRenderer {
   private static final Identifier Kr = II1Il11l111II11IIl.II1Il11l111II11IIl("visuals/jumpcircle/glowboost.png");
   private static final float Ks = 1.7F;
   private static final boolean Kt = !FabricLoader.getInstance().isModLoaded("sodium");
   private double Ku;
   private double Kv;
   private double Kw;
   private double Kx;
   private double Ky;
   private double Kz;
   private double KA;
   private double KB;
   private double KC;
   private double KD;
   private double KE;
   private double KF;
   private float KG;
   private boolean KH;
   private float[] KI = new float[24576];
   private int[] KJ = new int[4096];
   private int KK;
   private float[] KL = new float[12288];
   private int[] KM = new int[2048];
   private int KN;
   private float[] KO = new float[16384];
   private int[] KP = new int[4096];
   private int Il1lIIIl1Il11IIlIl1IIl1I1;
   private float[] KQ = new float[16384];
   private int[] KR = new int[4096];
   private int KS;
   private float[] KT = new float[12288];
   private int[] KU = new int[1024];
   private int KV;
   private float[] KW = new float[24576];
   private int[] KX = new int[8192];
   private int KY;
   private float[] KZ = new float[12288];
   private int[] La = new int[1024];
   private int Lb;
   private float[] Lc = new float[20480];
   private int[] Ld = new int[4096];
   private int Le;
   private float[] Lf = new float[49152];
   private float[] Lg = new float[16384];
   private int[] Lh = new int[4096];
   private int[] Li = new int[4096];
   private int Lj;
   private final Identifier[] Lk = new Identifier[8];
   private int Ll;
   private int Lm;
   private final Vector3f Ln = new Vector3f();
   private final Vector3f Lo = new Vector3f();
   private static final int __avt = __aetherealVaultGate();

   private void l1IIl11lI(Entry var1) {
      if (this.KS != 0) {
         RenderState.lllllll1ll11I();
         RenderState.Il1IIlI1II1lIl11();
         RenderState.IlI1I1llIIlI();
         RenderState.II1Il1ll1I1I11I1IIl1I();
         RenderState.I11ll1111lIl11I(false);
         RenderState.Il11l1Il11("core/position_tex_color");
         RenderState.II1Il11l111II11IIl(0, Kr);
         BufferBuilder var2 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
         Matrix4f var3 = var1.getPositionMatrix();

         for (int var4 = 0; var4 < this.KS; var4++) {
            int var5 = var4 * 4;
            float var6 = this.KQ[var5];
            float var7 = this.KQ[var5 + 1];
            float var8 = this.KQ[var5 + 2];
            float var9 = this.KQ[var5 + 3];
            int var10 = this.KR[var4];
            float var11 = (float)(this.Kx * var9);
            float var12 = (float)(this.Ky * var9);
            float var13 = (float)(this.Kz * var9);
            float var14 = (float)(this.KA * var9);
            float var15 = (float)(this.KB * var9);
            float var16 = (float)(this.KC * var9);
            this.II1Il11l111II11IIl(var2, var3, var6 + var11 - var14, var7 + var12 - var15, var8 + var13 - var16).texture(0.0F, 1.0F).color(var10);
            this.II1Il11l111II11IIl(var2, var3, var6 - var11 - var14, var7 - var12 - var15, var8 - var13 - var16).texture(1.0F, 1.0F).color(var10);
            this.II1Il11l111II11IIl(var2, var3, var6 - var11 + var14, var7 - var12 + var15, var8 - var13 + var16).texture(1.0F, 0.0F).color(var10);
            this.II1Il11l111II11IIl(var2, var3, var6 + var11 + var14, var7 + var12 + var15, var8 + var13 + var16).texture(0.0F, 0.0F).color(var10);
         }

         BuiltBuffer var17 = var2.endNullable();
         if (var17 != null) {
            l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var17);
         }

         RenderState.I11ll1111lIl11I(true);
         RenderState.lIllllll1I11IIIlllI11Il11l1();
         RenderState.III11lIlI();
      }
   }

   public void II1Il11l111II11IIl(double var1, double var3, double var5, float var7, float var8, int var9) {
      if (var9 >>> 24 != 0 && !(var7 <= 0.0F)) {
         if ((this.Le + 1) * 5 > this.Lc.length) {
            this.Lc = Arrays.copyOf(this.Lc, this.Lc.length * 2);
         }

         if (this.Le >= this.Ld.length) {
            this.Ld = Arrays.copyOf(this.Ld, this.Ld.length * 2);
         }

         int var10 = this.Le * 5;
         this.Lc[var10] = (float)(var1 - this.Ku);
         this.Lc[var10 + 1] = (float)(var3 - this.Kv);
         this.Lc[var10 + 2] = (float)(var5 - this.Kw);
         this.Lc[var10 + 3] = var7;
         this.Lc[var10 + 4] = var8;
         this.Ld[this.Le++] = var9;
      }
   }

   public void MojangApi(Identifier var1) {
      for (int var2 = 0; var2 < this.Ll; var2++) {
         if (this.Lk[var2] == var1) {
            this.Lm = var2;
            return;
         }
      }

      if (this.Ll == this.Lk.length) {
         this.Lm = this.Ll - 1;
         this.Lk[this.Lm] = var1;
      } else {
         this.Lk[this.Ll] = var1;
         this.Lm = this.Ll++;
      }
   }

   private void lI1l1l11I1IlIlllI11III11() {
      if ((this.Lj + 1) * 12 > this.Lf.length) {
         this.Lf = Arrays.copyOf(this.Lf, this.Lf.length * 2);
         this.Lg = Arrays.copyOf(this.Lg, this.Lg.length * 2);
         this.Lh = Arrays.copyOf(this.Lh, this.Lh.length * 2);
         this.Li = Arrays.copyOf(this.Li, this.Li.length * 2);
      }
   }

   public double ll1I1I1lll111llI1lIl1l1l() {
      return this.Ku;
   }

   public double lIlll1111lIIlllllllII1l1() {
      return this.Kv;
   }

   public void II1Il11l111II11IIl(Camera var1, float var2) {
      if (__avt == 23070) {
         Vec3d var3 = var1.getCameraPos();
         this.Ku = var3.x;
         this.Kv = var3.y;
         this.Kw = var3.z;
         this.Ill1lI1III11I111IlIIl(var1.getPitch(), var1.getYaw());
         this.KG = Math.max(0.0F, var2);
         this.KH = false;
         this.reset();
      } else {
         throw new IllegalStateException();
      }
   }

   private void II1Il11l111II11IIl(double var1, double var3, double var5, float var7, int var8) {
      if (var8 >>> 24 != 0) {
         if ((this.Il1lIIIl1Il11IIlIl1IIl1I1 + 1) * 4 > this.KO.length) {
            this.KO = Arrays.copyOf(this.KO, this.KO.length * 2);
         }

         if (this.Il1lIIIl1Il11IIlIl1IIl1I1 >= this.KP.length) {
            this.KP = Arrays.copyOf(this.KP, this.KP.length * 2);
         }

         int var9 = this.Il1lIIIl1Il11IIlIl1IIl1I1 * 4;
         this.KO[var9] = (float)(var1 - this.Ku);
         this.KO[var9 + 1] = (float)(var3 - this.Kv);
         this.KO[var9 + 2] = (float)(var5 - this.Kw);
         this.KO[var9 + 3] = var7;
         this.KP[this.Il1lIIIl1Il11IIlIl1IIl1I1++] = var8;
      }
   }

   private void l1lll11l1l(Entry var1) {
      if (this.Lj != 0) {
         RenderState.lllllll1ll11I();
         RenderState.Il1IIlI1II1lIl11();
         RenderState.IlI1I1llIIlI();
         RenderState.II1Il1ll1I1I11I1IIl1I();
         RenderState.I11ll1111lIl11I(false);
         int var2 = 0;

         while (var2 < this.Lj) {
            int var3 = this.Li[var2];
            int var4 = var2 + 1;

            while (var4 < this.Lj && this.Li[var4] == var3) {
               var4++;
            }

            this.II1Il11l111II11IIl(var1, var2, var4, this.Lk[var3]);
            var2 = var4;
         }

         RenderState.I11ll1111lIl11I(true);
         RenderState.lIllllll1I11IIIlllI11Il11l1();
         RenderState.III11lIlI();
      }
   }

   public double ll1Il1l11Il1IIllll1l11IIlII() {
      return this.KF;
   }

   public double l1I1IlllIlI() {
      return 0.0;
   }

   private void II1Il11l111II11IIl(Entry var1, float[] var2, int[] var3, int var4) {
      BufferBuilder var5 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
      Matrix4f var6 = var1.getPositionMatrix();

      for (int var7 = 0; var7 < var4; var7++) {
         int var8 = var7 * 12;
         int var9 = var3[var7];
         this.II1Il11l111II11IIl(var5, var6, var2[var8], var2[var8 + 1], var2[var8 + 2]).color(var9);
         this.II1Il11l111II11IIl(var5, var6, var2[var8 + 3], var2[var8 + 4], var2[var8 + 5]).color(var9);
         this.II1Il11l111II11IIl(var5, var6, var2[var8 + 6], var2[var8 + 7], var2[var8 + 8]).color(var9);
         this.II1Il11l111II11IIl(var5, var6, var2[var8 + 9], var2[var8 + 10], var2[var8 + 11]).color(var9);
      }

      BuiltBuffer var10 = var5.endNullable();
      if (var10 != null) {
         l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var10);
      }
   }

   public static float easeOut(float var0) {
      float var1 = 1.0F - var0;
      return 1.0F - var1 * var1 * var1;
   }

   private void MojangApi(Entry var1) {
      if (this.KK != 0 || this.KN != 0) {
         GL11.glEnable(2848);
         GL11.glHint(3154, 4354);
         GL11.glEnable(2881);

         try {
            RenderState.lllllll1ll11I();
            RenderState.IlI1I1llIIlI();
            RenderState.II1Il1ll1I1I11I1IIl1I();
            RenderState.I11ll1111lIl11I(false);
            RenderState.II1Il11l111II11IIl(SourceFactor.SRC_ALPHA, DestFactor.ONE_MINUS_CONSTANT_ALPHA);
            RenderState.Il11l1Il11("core/rendertype_lines");
            if (this.KN > 0) {
               RenderState.l11I11IIlIlI(5.44F);
               this.l1I1IlllIlI(var1, this.KL, this.KM, this.KN);
            }

            if (this.KK > 0) {
               RenderState.l11I11IIlIlI(1.7F);
               this.l1I1IlllIlI(var1, this.KI, this.KJ, this.KK);
            }
         } finally {
            RenderState.I11ll1111lIl11I(true);
            RenderState.lIllllll1I11IIIlllI11Il11l1();
            RenderState.III11lIlI();
            RenderState.Il1IIlI1II1lIl11();
            RenderState.l11I11IIlIlI(1.0F);
            GL11.glDisable(2881);
            GL11.glDisable(2848);
         }
      }
   }

   public static float II1Il11l111II11IIl(long var0, int var2, int var3) {
      long var4 = var0 * -7046029254386353131L + var2 * -4658895280553007687L + var3 * -7723592293110705685L;
      var4 ^= var4 >>> 30;
      var4 *= -4658895280553007687L;
      var4 ^= var4 >>> 27;
      var4 *= -7723592293110705685L;
      var4 ^= var4 >>> 31;
      return (float)(var4 >>> 40) / 1.6777216E7F;
   }

   public void II1Il11l111II11IIl(
      double var1,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      float var13,
      float var14,
      float var15,
      float var16,
      float var17,
      float var18,
      int var19
   ) {
      if (var19 >>> 24 != 0 && !(var13 <= 0.0F) && !(var14 <= 0.0F)) {
         double var20 = Math.sqrt(var7 * var7 + var9 * var9 + var11 * var11);
         if (!(var20 < 1.0E-6)) {
            double var22 = var7 / var20 * var13;
            double var24 = var9 / var20 * var13;
            double var26 = var11 / var20 * var13;
            double var28 = var9 / var20 * this.KF - var11 / var20 * this.KE;
            double var30 = var11 / var20 * this.KD - var7 / var20 * this.KF;
            double var32 = var7 / var20 * this.KE - var9 / var20 * this.KD;
            double var34 = Math.sqrt(var28 * var28 + var30 * var30 + var32 * var32);
            if (!(var34 < 1.0E-4)) {
               double var36 = var28 / var34 * var14;
               double var38 = var30 / var34 * var14;
               double var40 = var32 / var34 * var14;
               this.lI1l1l11I1IlIlllI11III11();
               int var42 = this.Lj * 12;
               float var43 = (float)(var1 - this.Ku);
               float var44 = (float)(var3 - this.Kv);
               float var45 = (float)(var5 - this.Kw);
               this.Lf[var42] = (float)(var43 - var36 + var22);
               this.Lf[var42 + 1] = (float)(var44 - var38 + var24);
               this.Lf[var42 + 2] = (float)(var45 - var40 + var26);
               this.Lf[var42 + 3] = (float)(var43 + var36 + var22);
               this.Lf[var42 + 4] = (float)(var44 + var38 + var24);
               this.Lf[var42 + 5] = (float)(var45 + var40 + var26);
               this.Lf[var42 + 6] = (float)(var43 + var36 - var22);
               this.Lf[var42 + 7] = (float)(var44 + var38 - var24);
               this.Lf[var42 + 8] = (float)(var45 + var40 - var26);
               this.Lf[var42 + 9] = (float)(var43 - var36 - var22);
               this.Lf[var42 + 10] = (float)(var44 - var38 - var24);
               this.Lf[var42 + 11] = (float)(var45 - var40 - var26);
               this.II1Il11l111II11IIl(var15, var16, var17, var18, var19);
            }
         }
      }
   }

   public void II1Il11l111II11IIl(double var1, double var3, double var5, float var7, int var8, float var9) {
      if (!(this.KG <= 0.02F) && !(var7 < 0.001F)) {
         float var10 = var9 * Math.min(1.5F, this.KG);
         if (!(var10 < 0.01F)) {
            this.II1Il11l111II11IIl(var1, var3, var5, var7 * 2.1F, l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(var8, Math.min(1.0F, var10 * 0.22F)));
            this.II1Il11l111II11IIl(var1, var3, var5, var7, l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(var8, Math.min(1.0F, var10 * 0.55F)));
         }
      }
   }

   private int II1Il11l111II11IIl(
      float[] var1,
      int[] var2,
      int var3,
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
      double var24,
      double var26,
      int var28
   ) {
      int var29 = var3 * 12;
      var1[var29] = (float)(var4 - this.Ku);
      var1[var29 + 1] = (float)(var6 - this.Kv);
      var1[var29 + 2] = (float)(var8 - this.Kw);
      var1[var29 + 3] = (float)(var10 - this.Ku);
      var1[var29 + 4] = (float)(var12 - this.Kv);
      var1[var29 + 5] = (float)(var14 - this.Kw);
      var1[var29 + 6] = (float)(var16 - this.Ku);
      var1[var29 + 7] = (float)(var18 - this.Kv);
      var1[var29 + 8] = (float)(var20 - this.Kw);
      var1[var29 + 9] = (float)(var22 - this.Ku);
      var1[var29 + 10] = (float)(var24 - this.Kv);
      var1[var29 + 11] = (float)(var26 - this.Kw);
      var2[var3] = var28;
      return var3 + 1;
   }

   public double l1I1l1ll1llII111I11II1IlI1() {
      return this.KB;
   }

   public double l1llIll111l1lllI1I() {
      return this.Kx;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void easeOut(boolean var1) {
   }

   public void II1Il11l111II11IIl(
      double var1,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      double var15,
      double var17,
      double var19,
      double var21,
      double var23,
      float var25,
      float var26,
      float var27,
      float var28,
      int var29
   ) {
      if (var29 >>> 24 != 0) {
         this.lI1l1l11I1IlIlllI11III11();
         int var30 = this.Lj * 12;
         this.Lf[var30] = (float)(var1 - this.Ku);
         this.Lf[var30 + 1] = (float)(var3 - this.Kv);
         this.Lf[var30 + 2] = (float)(var5 - this.Kw);
         this.Lf[var30 + 3] = (float)(var7 - this.Ku);
         this.Lf[var30 + 4] = (float)(var9 - this.Kv);
         this.Lf[var30 + 5] = (float)(var11 - this.Kw);
         this.Lf[var30 + 6] = (float)(var13 - this.Ku);
         this.Lf[var30 + 7] = (float)(var15 - this.Kv);
         this.Lf[var30 + 8] = (float)(var17 - this.Kw);
         this.Lf[var30 + 9] = (float)(var19 - this.Ku);
         this.Lf[var30 + 10] = (float)(var21 - this.Kv);
         this.Lf[var30 + 11] = (float)(var23 - this.Kw);
         this.II1Il11l111II11IIl(var25, var26, var27, var28, var29);
      }
   }

   public void l1I1IlllIlI(double var1, double var3, double var5, float var7, int var8, float var9) {
      if (!(var7 < 0.001F) && !(var9 < 0.002F)) {
         int var10 = l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(var8, Math.min(1.0F, var9));
         if (var10 >>> 24 != 0) {
            if ((this.KS + 1) * 4 > this.KQ.length) {
               this.KQ = Arrays.copyOf(this.KQ, this.KQ.length * 2);
            }

            if (this.KS >= this.KR.length) {
               this.KR = Arrays.copyOf(this.KR, this.KR.length * 2);
            }

            int var11 = this.KS * 4;
            this.KQ[var11] = (float)(var1 - this.Ku);
            this.KQ[var11 + 1] = (float)(var3 - this.Kv);
            this.KQ[var11 + 2] = (float)(var5 - this.Kw);
            this.KQ[var11 + 3] = var7;
            this.KR[this.KS++] = var10;
         }
      }
   }

   private void I1lIIII1III1lIlIl1l(Entry var1) {
      if (this.Il1lIIIl1Il11IIlIl1IIl1I1 != 0) {
         RenderState.lllllll1ll11I();
         RenderState.IlI1I1llIIlI();
         RenderState.II1Il11l111II11IIl(SourceFactor.SRC_ALPHA, DestFactor.ONE, SourceFactor.ZERO, DestFactor.ONE);
         RenderState.II1Il1ll1I1I11I1IIl1I();
         RenderState.I11ll1111lIl11I(false);
         RenderState.Il11l1Il11("core/position_tex_color");
         RenderState.II1Il11l111II11IIl(0, Kr);
         BufferBuilder var2 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
         Matrix4f var3 = var1.getPositionMatrix();

         for (int var4 = 0; var4 < this.Il1lIIIl1Il11IIlIl1IIl1I1; var4++) {
            int var5 = var4 * 4;
            float var6 = this.KO[var5];
            float var7 = this.KO[var5 + 1];
            float var8 = this.KO[var5 + 2];
            float var9 = this.KO[var5 + 3];
            int var10 = this.KP[var4];
            float var11 = (float)(this.Kx * var9);
            float var12 = (float)(this.Ky * var9);
            float var13 = (float)(this.Kz * var9);
            float var14 = (float)(this.KA * var9);
            float var15 = (float)(this.KB * var9);
            float var16 = (float)(this.KC * var9);
            this.II1Il11l111II11IIl(var2, var3, var6 + var11 - var14, var7 + var12 - var15, var8 + var13 - var16).texture(0.0F, 1.0F).color(var10);
            this.II1Il11l111II11IIl(var2, var3, var6 - var11 - var14, var7 - var12 - var15, var8 - var13 - var16).texture(1.0F, 1.0F).color(var10);
            this.II1Il11l111II11IIl(var2, var3, var6 - var11 + var14, var7 - var12 + var15, var8 - var13 + var16).texture(1.0F, 0.0F).color(var10);
            this.II1Il11l111II11IIl(var2, var3, var6 + var11 + var14, var7 + var12 + var15, var8 + var13 + var16).texture(0.0F, 0.0F).color(var10);
         }

         BuiltBuffer var17 = var2.endNullable();
         if (var17 != null) {
            l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var17);
         }

         RenderState.I11ll1111lIl11I(true);
         RenderState.lIllllll1I11IIIlllI11Il11l1();
         RenderState.III11lIlI();
         RenderState.Il1IIlI1II1lIl11();
      }
   }

   private void II1Il11l111II11IIl(Entry var1) {
      if (this.KV != 0 || this.KY != 0) {
         RenderState.lllllll1ll11I();
         RenderState.Il1IIlI1II1lIl11();
         RenderState.IlI1I1llIIlI();
         RenderState.II1Il1ll1I1I11I1IIl1I();
         RenderState.I11ll1111lIl11I(false);
         RenderState.Il11l1Il11("core/position_color");
         if (this.KV > 0) {
            this.II1Il11l111II11IIl(var1, this.KT, this.KU, this.KV);
         }

         if (this.KY > 0) {
            RenderState.I11ll1111lIl11I(true);
            this.l1I1IlllIlI(var1);
            RenderState.I11ll1111lIl11I(false);
         }

         RenderState.I11ll1111lIl11I(true);
         RenderState.lIllllll1I11IIIlllI11Il11l1();
         RenderState.III11lIlI();
      }
   }

   public static float NbtItemFilter(float var0, float var1, float var2) {
      float var3 = var0 < var1 ? var0 / var1 : 1.0F;
      float var4 = var0 > var2 ? (1.0F - var0) / (1.0F - var2) : 1.0F;
      return var3 * var4 * var4;
   }

   public void llllII1lIII1I1ll1lIIIl(float var1) {
      this.KG = Math.max(0.0F, var1);
   }

   public void II1Il11l111II11IIl(
      double var1,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      float var15,
      float var16,
      float var17,
      float var18,
      int var19
   ) {
      double var20 = var7 * var13;
      double var22 = var9 * var13;
      double var24 = -var9 * var11;
      double var26 = var7 * var11;
      this.II1Il11l111II11IIl(
         var1 - var24 + var20,
         var3,
         var5 - var26 + var22,
         var1 + var24 + var20,
         var3,
         var5 + var26 + var22,
         var1 + var24 - var20,
         var3,
         var5 + var26 - var22,
         var1 - var24 - var20,
         var3,
         var5 - var26 - var22,
         var15,
         var16,
         var17,
         var18,
         var19
      );
   }

   public void I1I1lI1Illl1I1Il(boolean var1) {
      this.KH = var1;
   }

   private void IllI1l1l1(Entry var1) {
      if (this.Lb != 0) {
         RenderState.lllllll1ll11I();
         RenderState.II1Il11l111II11IIl(SourceFactor.SRC_ALPHA, DestFactor.ONE, SourceFactor.ZERO, DestFactor.ONE);
         RenderState.IlI1I1llIIlI();
         RenderState.II1Il1ll1I1I11I1IIl1I();
         RenderState.I11ll1111lIl11I(false);
         RenderState.Il11l1Il11("core/position_color");
         this.II1Il11l111II11IIl(var1, this.KZ, this.La, this.Lb);
         RenderState.I11ll1111lIl11I(true);
         RenderState.lIllllll1I11IIIlllI11Il11l1();
         RenderState.III11lIlI();
         RenderState.Il1IIlI1II1lIl11();
      }
   }

   public void IlIlII1l1lI1I1l1III1llllI1111(float var1, float var2, float var3) {
      if (__avt == 23070) {
         this.Ku = 0.0;
         this.Kv = 0.0;
         this.Kw = 0.0;
         this.Ill1lI1III11I111IlIIl(var1, var2);
         this.KG = Math.max(0.0F, var3);
         this.KH = false;
         this.reset();
      } else {
         throw new IllegalStateException();
      }
   }

   public static float l1lI1l1111II111I11l(float var0) {
      return NbtItemFilter(var0, 0.1F, 0.45F);
   }

   public boolean isEmpty() {
      return this.KK == 0
         && this.KN == 0
         && this.Il1lIIIl1Il11IIlIl1IIl1I1 == 0
         && this.KS == 0
         && this.KV == 0
         && this.Lb == 0
         && this.Le == 0
         && this.Lj == 0;
   }

   public void l1I1IlllIlI(
      double var1,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      double var15,
      double var17,
      double var19,
      double var21,
      double var23,
      int var25
   ) {
      if (var25 >>> 24 != 0) {
         if ((this.Lb + 1) * 12 > this.KZ.length) {
            this.KZ = Arrays.copyOf(this.KZ, this.KZ.length * 2);
         }

         if (this.Lb >= this.La.length) {
            this.La = Arrays.copyOf(this.La, this.La.length * 2);
         }

         this.Lb = this.II1Il11l111II11IIl(this.KZ, this.La, this.Lb, var1, var3, var5, var7, var9, var11, var13, var15, var17, var19, var21, var23, var25);
      }
   }

   private void II1Il11l111II11IIl(Entry var1, int var2, int var3, Identifier var4) {
      boolean var5 = var4 != null;
      if (var5) {
         RenderState.Il11l1Il11("core/position_tex_color");
         RenderState.II1Il11l111II11IIl(0, var4);
      } else {
         RenderState.Il11l1Il11("core/position_color");
      }

      BufferBuilder var6 = Tessellator.getInstance().begin(DrawMode.QUADS, var5 ? VertexFormats.POSITION_TEXTURE_COLOR : VertexFormats.POSITION_COLOR);
      Matrix4f var7 = var1.getPositionMatrix();

      for (int var8 = var2; var8 < var3; var8++) {
         int var9 = var8 * 12;
         int var10 = this.Lh[var8];
         if (var5) {
            int var11 = var8 * 4;
            float var12 = this.Lg[var11];
            float var13 = this.Lg[var11 + 1];
            float var14 = this.Lg[var11 + 2];
            float var15 = this.Lg[var11 + 3];
            this.II1Il11l111II11IIl(var6, var7, this.Lf[var9], this.Lf[var9 + 1], this.Lf[var9 + 2]).texture(var12, var13).color(var10);
            this.II1Il11l111II11IIl(var6, var7, this.Lf[var9 + 3], this.Lf[var9 + 4], this.Lf[var9 + 5]).texture(var14, var13).color(var10);
            this.II1Il11l111II11IIl(var6, var7, this.Lf[var9 + 6], this.Lf[var9 + 7], this.Lf[var9 + 8]).texture(var14, var15).color(var10);
            this.II1Il11l111II11IIl(var6, var7, this.Lf[var9 + 9], this.Lf[var9 + 10], this.Lf[var9 + 11]).texture(var12, var15).color(var10);
         } else {
            this.II1Il11l111II11IIl(var6, var7, this.Lf[var9], this.Lf[var9 + 1], this.Lf[var9 + 2]).color(var10);
            this.II1Il11l111II11IIl(var6, var7, this.Lf[var9 + 3], this.Lf[var9 + 4], this.Lf[var9 + 5]).color(var10);
            this.II1Il11l111II11IIl(var6, var7, this.Lf[var9 + 6], this.Lf[var9 + 7], this.Lf[var9 + 8]).color(var10);
            this.II1Il11l111II11IIl(var6, var7, this.Lf[var9 + 9], this.Lf[var9 + 10], this.Lf[var9 + 11]).color(var10);
         }
      }

      BuiltBuffer var16 = var6.endNullable();
      if (var16 != null) {
         l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var16);
      }
   }

   private VertexConsumer II1Il11l111II11IIl(BufferBuilder var1, Matrix4f var2, float var3, float var4, float var5) {
      if (Kt) {
         var2.transformPosition(var3, var4, var5, this.Ln);
         return var1.vertex(this.Ln.x, this.Ln.y, this.Ln.z);
      } else {
         return var1.vertex(var2, var3, var4, var5);
      }
   }

   public double IllIII1lIlIlI() {
      return this.KC;
   }

   private void Ill1lI1III11I111IlIIl(float var1, float var2) {
      float var3 = var1 * (float) (Math.PI / 180.0);
      float var4 = -var2 * (float) (Math.PI / 180.0);
      float var5 = MathHelper.cos(var3);
      this.KD = MathHelper.sin(var4) * var5;
      this.KE = -MathHelper.sin(var3);
      this.KF = MathHelper.cos(var4) * var5;
      double var6 = -this.KF;
      double var8 = this.KD;
      double var10 = Math.sqrt(var6 * var6 + var8 * var8);
      if (var10 < 1.0E-6) {
         var6 = 1.0;
         var8 = 0.0;
         var10 = 1.0;
      }

      this.Kx = var6 / var10;
      this.Ky = 0.0;
      this.Kz = var8 / var10;
      this.KA = this.Ky * this.KF - this.Kz * this.KE;
      this.KB = this.Kz * this.KD - this.Kx * this.KF;
      this.KC = this.Kx * this.KE - this.Ky * this.KD;
   }

   public float ll111ll1l11llI1I1l11ll111l1I() {
      return this.KG;
   }

   public double Ill1IlIIIllll11l1() {
      return this.Kz;
   }

   public void II1Il11l111II11IIl(double var1, double var3, double var5, double var7, double var9, double var11, int var13) {
      if (var13 >>> 24 != 0) {
         float var14 = (float)(var1 - this.Ku);
         float var15 = (float)(var3 - this.Kv);
         float var16 = (float)(var5 - this.Kw);
         float var17 = (float)(var7 - this.Ku);
         float var18 = (float)(var9 - this.Kv);
         float var19 = (float)(var11 - this.Kw);
         if (this.KG > 0.05F) {
            if ((this.KN + 1) * 6 > this.KL.length) {
               this.KL = Arrays.copyOf(this.KL, this.KL.length * 2);
            }

            if (this.KN >= this.KM.length) {
               this.KM = Arrays.copyOf(this.KM, this.KM.length * 2);
            }

            int var20 = this.KN * 6;
            this.KL[var20] = var14;
            this.KL[var20 + 1] = var15;
            this.KL[var20 + 2] = var16;
            this.KL[var20 + 3] = var17;
            this.KL[var20 + 4] = var18;
            this.KL[var20 + 5] = var19;
            this.KM[this.KN++] = l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(var13, 0.2F + 0.1F * this.KG);
         }

         if ((this.KK + 1) * 6 > this.KI.length) {
            this.KI = Arrays.copyOf(this.KI, this.KI.length * 2);
         }

         if (this.KK >= this.KJ.length) {
            this.KJ = Arrays.copyOf(this.KJ, this.KJ.length * 2);
         }

         int var21 = this.KK * 6;
         this.KI[var21] = var14;
         this.KI[var21 + 1] = var15;
         this.KI[var21 + 2] = var16;
         this.KI[var21 + 3] = var17;
         this.KI[var21 + 4] = var18;
         this.KI[var21 + 5] = var19;
         this.KJ[this.KK++] = var13;
      }
   }

   public double Ill11lIlIIIIlI11() {
      return this.KA;
   }

   private void lIIl11l111lIIl1ll(Entry var1) {
      if (this.Le != 0) {
         RenderState.lllllll1ll11I();
         RenderState.Il1IIlI1II1lIl11();
         RenderState.IlI1I1llIIlI();
         RenderState.II1Il1ll1I1I11I1IIl1I();
         RenderState.I11ll1111lIl11I(false);
         RenderState.Il11l1Il11("core/position_color");
         BufferBuilder var2 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
         Matrix4f var3 = var1.getPositionMatrix();

         for (int var4 = 0; var4 < this.Le; var4++) {
            int var5 = var4 * 5;
            float var6 = this.Lc[var5];
            float var7 = this.Lc[var5 + 1];
            float var8 = this.Lc[var5 + 2];
            float var9 = this.Lc[var5 + 3];
            float var10 = this.Lc[var5 + 4];
            int var11 = this.Ld[var4];
            float var12 = MathHelper.cos(var10) * var9;
            float var13 = MathHelper.sin(var10) * var9;
            float var14 = (float)(this.Kx * var12 + this.KA * var13);
            float var15 = (float)(this.Ky * var12 + this.KB * var13);
            float var16 = (float)(this.Kz * var12 + this.KC * var13);
            float var17 = (float)(this.KA * var12 - this.Kx * var13);
            float var18 = (float)(this.KB * var12 - this.Ky * var13);
            float var19 = (float)(this.KC * var12 - this.Kz * var13);
            this.II1Il11l111II11IIl(var2, var3, var6 + var14, var7 + var15, var8 + var16).color(var11);
            this.II1Il11l111II11IIl(var2, var3, var6 + var17, var7 + var18, var8 + var19).color(var11);
            this.II1Il11l111II11IIl(var2, var3, var6 - var14, var7 - var15, var8 - var16).color(var11);
            this.II1Il11l111II11IIl(var2, var3, var6 - var17, var7 - var18, var8 - var19).color(var11);
         }

         BuiltBuffer var20 = var2.endNullable();
         if (var20 != null) {
            l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var20);
         }

         RenderState.I11ll1111lIl11I(true);
         RenderState.lIllllll1I11IIIlllI11Il11l1();
         RenderState.III11lIlI();
      }
   }

   private void l1I1IlllIlI(Entry var1, float[] var2, int[] var3, int var4) {
      BufferBuilder var5 = Tessellator.getInstance().begin(DrawMode.LINES, VertexFormats.POSITION_COLOR_NORMAL_LINE_WIDTH);
      float var6 = RenderState.l1I1IlIIIIIIlI1II1I1l1l1lI1l();
      Matrix4f var7 = var1.getPositionMatrix();

      for (int var8 = 0; var8 < var4; var8++) {
         int var9 = var8 * 6;
         float var10 = var2[var9];
         float var11 = var2[var9 + 1];
         float var12 = var2[var9 + 2];
         float var13 = var2[var9 + 3];
         float var14 = var2[var9 + 4];
         float var15 = var2[var9 + 5];
         int var16 = var3[var8];
         float var17 = var13 - var10;
         float var18 = var14 - var11;
         float var19 = var15 - var12;
         float var20 = var17 * var17 + var18 * var18 + var19 * var19;
         float var21 = var20 > 1.0E-12F ? 1.0F / (float)Math.sqrt(var20) : 1.0F;
         float var22 = var17 * var21;
         float var23 = var18 * var21;
         float var24 = var19 * var21;
         if (Kt) {
            var1.transformNormal(var22, var23, var24, this.Lo);
            float var25 = this.Lo.x;
            float var26 = this.Lo.y;
            float var27 = this.Lo.z;
            this.II1Il11l111II11IIl(var5, var7, var10, var11, var12).color(var16).normal(var25, var26, var27).lineWidth(var6);
            this.II1Il11l111II11IIl(var5, var7, var13, var14, var15).color(var16).normal(var25, var26, var27).lineWidth(var6);
         } else {
            var5.vertex(var7, var10, var11, var12).color(var16).normal(var1, var22, var23, var24).lineWidth(var6);
            var5.vertex(var7, var13, var14, var15).color(var16).normal(var1, var22, var23, var24).lineWidth(var6);
         }
      }

      BuiltBuffer var28 = var5.endNullable();
      if (var28 != null) {
         l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var28);
      }
   }

   public void II1Il11l111II11IIl(
      double var1,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      double var15,
      double var17,
      double var19,
      double var21,
      double var23,
      int var25,
      int var26,
      int var27,
      int var28
   ) {
      if ((var25 | var26 | var27 | var28) >>> 24 != 0) {
         if ((this.KY + 1) * 12 > this.KW.length) {
            this.KW = Arrays.copyOf(this.KW, this.KW.length * 2);
         }

         if ((this.KY + 1) * 4 > this.KX.length) {
            this.KX = Arrays.copyOf(this.KX, this.KX.length * 2);
         }

         int var29 = this.KY * 12;
         this.KW[var29] = (float)(var1 - this.Ku);
         this.KW[var29 + 1] = (float)(var3 - this.Kv);
         this.KW[var29 + 2] = (float)(var5 - this.Kw);
         this.KW[var29 + 3] = (float)(var7 - this.Ku);
         this.KW[var29 + 4] = (float)(var9 - this.Kv);
         this.KW[var29 + 5] = (float)(var11 - this.Kw);
         this.KW[var29 + 6] = (float)(var13 - this.Ku);
         this.KW[var29 + 7] = (float)(var15 - this.Kv);
         this.KW[var29 + 8] = (float)(var17 - this.Kw);
         this.KW[var29 + 9] = (float)(var19 - this.Ku);
         this.KW[var29 + 10] = (float)(var21 - this.Kv);
         this.KW[var29 + 11] = (float)(var23 - this.Kw);
         int var30 = this.KY * 4;
         this.KX[var30] = var25;
         this.KX[var30 + 1] = var26;
         this.KX[var30 + 2] = var27;
         this.KX[var30 + 3] = var28;
         this.KY++;
      }
   }

   public void II1Il11l111II11IIl(
      double var1,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      double var15,
      double var17,
      double var19,
      double var21,
      double var23,
      int var25
   ) {
      if (var25 >>> 24 != 0) {
         if ((this.KV + 1) * 12 > this.KT.length) {
            this.KT = Arrays.copyOf(this.KT, this.KT.length * 2);
         }

         if (this.KV >= this.KU.length) {
            this.KU = Arrays.copyOf(this.KU, this.KU.length * 2);
         }

         this.KV = this.II1Il11l111II11IIl(this.KT, this.KU, this.KV, var1, var3, var5, var7, var9, var11, var13, var15, var17, var19, var21, var23, var25);
      }
   }

   public void l1lll11l1l(MatrixStack var1) {
      if (!this.isEmpty()) {
         Entry var2 = var1.peek();
         GL11.glDepthRange(0.0, this.KH ? 0.01 : 1.0);

         try {
            this.II1Il11l111II11IIl(var2);
            this.IllI1l1l1(var2);
            this.l1lll11l1l(var2);
            this.lIIl11l111lIIl1ll(var2);
            this.l1IIl11lI(var2);
            this.I1lIIII1III1lIlIl1l(var2);
            this.MojangApi(var2);
         } finally {
            GL11.glDepthRange(0.0, 1.0);
            this.reset();
            RenderState.I1l11lllI1IIlI1IIIIl1llIIIll();
         }
      }
   }

   public double ll1ll1l1llIll() {
      return this.KE;
   }

   public double l1ll1ll1l11lI() {
      return this.KD;
   }

   public void II1Il11l111II11IIl(double var1, double var3, double var5, double var7, double var9, int var11, int var12, boolean var13) {
      if (var12 >>> 24 != 0 && !(var7 <= 5.0E-4)) {
         int var14 = Math.max(6, var11);
         double var15 = Math.max(0.0, var7 - var9 * 0.5);
         double var17 = var7 + var9 * 0.5;
         double var19 = 1.0;
         double var21 = 0.0;

         for (int var23 = 1; var23 <= var14; var23++) {
            double var24 = var23 * (Math.PI * 2) / var14;
            double var26 = Math.cos(var24);
            double var28 = Math.sin(var24);
            if (var13) {
               this.l1I1IlllIlI(
                  var1 + var19 * var15,
                  var3,
                  var5 + var21 * var15,
                  var1 + var26 * var15,
                  var3,
                  var5 + var28 * var15,
                  var1 + var26 * var17,
                  var3,
                  var5 + var28 * var17,
                  var1 + var19 * var17,
                  var3,
                  var5 + var21 * var17,
                  var12
               );
            } else {
               this.II1Il11l111II11IIl(
                  var1 + var19 * var15,
                  var3,
                  var5 + var21 * var15,
                  var1 + var26 * var15,
                  var3,
                  var5 + var28 * var15,
                  var1 + var26 * var17,
                  var3,
                  var5 + var28 * var17,
                  var1 + var19 * var17,
                  var3,
                  var5 + var21 * var17,
                  var12
               );
            }

            var19 = var26;
            var21 = var28;
         }
      }
   }

   private void reset() {
      this.KK = 0;
      this.KN = 0;
      this.Il1lIIIl1Il11IIlIl1IIl1I1 = 0;
      this.KS = 0;
      this.KV = 0;
      this.KY = 0;
      this.Lb = 0;
      this.Le = 0;
      this.Lj = 0;
      this.Ll = 0;
      this.Lm = 0;
      Arrays.fill(this.Lk, null);
   }

   private void l1I1IlllIlI(Entry var1) {
      BufferBuilder var2 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
      Matrix4f var3 = var1.getPositionMatrix();

      for (int var4 = 0; var4 < this.KY; var4++) {
         int var5 = var4 * 12;
         int var6 = var4 * 4;
         this.II1Il11l111II11IIl(var2, var3, this.KW[var5], this.KW[var5 + 1], this.KW[var5 + 2]).color(this.KX[var6]);
         this.II1Il11l111II11IIl(var2, var3, this.KW[var5 + 3], this.KW[var5 + 4], this.KW[var5 + 5]).color(this.KX[var6 + 1]);
         this.II1Il11l111II11IIl(var2, var3, this.KW[var5 + 6], this.KW[var5 + 7], this.KW[var5 + 8]).color(this.KX[var6 + 2]);
         this.II1Il11l111II11IIl(var2, var3, this.KW[var5 + 9], this.KW[var5 + 10], this.KW[var5 + 11]).color(this.KX[var6 + 3]);
      }

      BuiltBuffer var7 = var2.endNullable();
      if (var7 != null) {
         l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var7);
      }
   }

   public void II1Il11l111II11IIl(double var1, double var3, double var5, double var7, int var9, long var10, float var12, int var13, boolean var14) {
      if (var13 >>> 24 != 0 && !(var7 <= 5.0E-4)) {
         int var15 = Math.max(5, var9);
         double var16 = 0.0;
         double var18 = 0.0;

         for (int var20 = 0; var20 <= var15; var20++) {
            int var21 = var20 % var15;
            double var22 = var21 * (Math.PI * 2) / var15;
            double var24 = 1.0 - var12 * 0.5 + var12 * II1Il11l111II11IIl(var10, var21, 11);
            double var26 = var1 + Math.cos(var22) * var7 * var24;
            double var28 = var5 + Math.sin(var22) * var7 * var24;
            if (var20 > 0) {
               if (var14) {
                  this.l1I1IlllIlI(var1, var3, var5, var16, var3, var18, var26, var3, var28, var1, var3, var5, var13);
               } else {
                  this.II1Il11l111II11IIl(var1, var3, var5, var16, var3, var18, var26, var3, var28, var1, var3, var5, var13);
               }
            }

            var16 = var26;
            var18 = var28;
         }
      }
   }

   private void II1Il11l111II11IIl(float var1, float var2, float var3, float var4, int var5) {
      int var6 = this.Lj * 4;
      this.Lg[var6] = var1;
      this.Lg[var6 + 1] = var2;
      this.Lg[var6 + 2] = var3;
      this.Lg[var6 + 3] = var4;
      this.Li[this.Lj] = this.Lm;
      this.Lh[this.Lj++] = var5;
   }

   public double lIlll1IIl1l1llI1ll11I1I1lIIl() {
      return this.Kw;
   }

   public double IIII111Ill1I1IIl11ll1l1Ill() {
      return this.Ky;
   }
}
