package org.zenith;

import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.SourceFactor;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.Arrays;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class lI1IlllIll {
   public static final int tz = 0;
   public static final int tA = 1;
   public static final int tB = 2;
   public static final int tC = 3;
   public static final int tD = 4;
   private static final Identifier tE = II1Il11l111II11IIl("soft_64");
   private static final Identifier tF = II1Il11l111II11IIl("heart_atlas_128");
   private static final Identifier tG = II1Il11l111II11IIl("heart_atlas_48");
   private static final Identifier tH = II1Il11l111II11IIl("star_128");
   private static final Identifier tI = II1Il11l111II11IIl("star_48");
   private static final Identifier tJ = II1Il11l111II11IIl("dot_64");
   private static final Identifier tK = II1Il11l111II11IIl("dot_24");
   private static final float tL = (float) (Math.PI * 2);
   private static final float tM = (float) Math.PI;
   private static final int tN = -1;
   private static final int tO = 12;
   private static final int tP = 4;
   private static final int tQ = 6;
   private static final int tR = 40;
   private static final int tS = 72;
   private static final int tT = 48;
   private static final int tU = 64;
   private static final int tV = 24;
   private static final int tW = 3;
   private final lI1IlllIll.II1Il11l111II11IIl tX = new lI1IlllIll.II1Il11l111II11IIl();
   private final lI1IlllIll.II1Il11l111II11IIl tY = new lI1IlllIll.II1Il11l111II11IIl();
   private final lI1IlllIll.II1Il11l111II11IIl tZ = new lI1IlllIll.II1Il11l111II11IIl();
   private final lI1IlllIll.II1Il11l111II11IIl ua = new lI1IlllIll.II1Il11l111II11IIl();
   private final Matrix4f ub = new Matrix4f();
   private final Vector3f uc = new Vector3f();
   private Integer[] ud = new Integer[64];
   private float[] ue = new float[64];
   private float uf;
   private static final int __avt = __aetherealVaultGate();

   private static int mix(int var0, int var1, float var2) {
      int var3 = MathHelper.lerp(var2, var0 >> 16 & 0xFF, var1 >> 16 & 0xFF);
      int var4 = MathHelper.lerp(var2, var0 >> 8 & 0xFF, var1 >> 8 & 0xFF);
      int var5 = MathHelper.lerp(var2, var0 & 0xFF, var1 & 0xFF);
      return var0 & 0xFF000000 | var3 << 16 | var4 << 8 | var5;
   }

   private static double II1Il11l111II11IIl(double var0, float var2, float var3, int var4) {
      return var0 + var2 * 0.56F + MathHelper.sin(var3 * 1.4F + var4 * 2.1F) * var2 * 0.1F;
   }

   private void II1Il11l111II11IIl(Matrix4f var1, float var2, float var3, boolean var4, boolean var5) {
      RenderState.lllllll1ll11I();
      if (var4) {
         RenderState.II1Il1ll1I1I11I1IIl1I();
      } else {
         RenderState.I11lI1lII1ll1IIlIIllI11l1l111();
      }

      RenderState.I11ll1111lIl11I(false);
      RenderState.IlI1I1llIIlI();
      RenderState.Il11l1Il11("core/position_tex_color");

      try {
         RenderState.II1Il11l111II11IIl(SourceFactor.SRC_ALPHA, DestFactor.ONE, SourceFactor.ZERO, DestFactor.ONE);
         this.II1Il11l111II11IIl(this.tX, tE, var1, var2, var3, false);
         this.II1Il11l111II11IIl(this.tY, var5 ? tH : tI, var1, var2, var3, false);
         RenderState.II1Il11l111II11IIl(SourceFactor.SRC_ALPHA, DestFactor.ONE_MINUS_SRC_ALPHA, SourceFactor.ZERO, DestFactor.ONE);
         this.II1Il11l111II11IIl(this.tZ, var5 ? tJ : tK, var1, var2, var3, false);
         this.II1Il11l111II11IIl(this.ua, var5 ? tF : tG, var1, var2, var3, true);
      } finally {
         RenderState.I11ll1111lIl11I(true);
         RenderState.II1Il1ll1I1I11I1IIl1I();
         RenderState.lIllllll1I11IIIlllI11Il11l1();
         RenderState.III11lIlI();
         RenderState.Il1IIlI1II1lIl11();
      }
   }

   private void lIIl11l111lIIl1ll(double var1, double var3, double var5, float var7, float var8, float var9, int[] var10, float var11, float var12, float var13) {
      float var14 = var7 * 1.1F;

      for (int var15 = 0; var15 < 4; var15++) {
         int var16 = var10[var15 % var10.length];

         for (int var17 = 24; var17 >= 1; var17--) {
            float var18 = var17 * 0.045F;
            float var19 = 1.0F - var17 / 25.0F;
            this.tX
               .II1Il11l111II11IIl(
                  l1I1IlllIlI(var1, var14, var9 - var18, var15),
                  IllI1l1l1(var3, var8, var9 - var18, var15) - var18 * var18 * 0.9F,
                  l1lll11l1l(var5, var14, var9 - var18, var15),
                  (0.03F + 0.1F * var19) * var13,
                  0.0F,
                  0.0F,
                  Ill111IlI11l(var16, var11 * var19 * var19 * 0.5F)
               );
         }

         for (int var24 = 1; var24 <= 3; var24++) {
            float var26 = var24 * 0.25F;
            float var27 = 1.0F - var26;
            float var20 = 0.75F + 0.25F * MathHelper.sin(var9 * 3.0F + var15 + var26 * 5.0F);
            this.tY
               .II1Il11l111II11IIl(
                  l1I1IlllIlI(var1, var14, var9 - var26, var15),
                  IllI1l1l1(var3, var8, var9 - var26, var15) - var26 * var26 * 0.9F,
                  l1lll11l1l(var5, var14, var9 - var26, var15),
                  0.1F * var13 * var27,
                  var26 * 3.0F + var15,
                  0.0F,
                  Ill111IlI11l(var16, var11 * var27 * 0.7F * var20)
               );
         }

         double var25 = l1I1IlllIlI(var1, var14, var9, var15);
         double var28 = IllI1l1l1(var3, var8, var9, var15);
         double var21 = l1lll11l1l(var5, var14, var9, var15);
         float var23 = 0.34F * var13 * (0.9F + 0.1F * MathHelper.sin(var9 * 3.0F + var15 * 2.0F)) * (1.0F + 0.4F * var12);
         this.tX.II1Il11l111II11IIl(var25, var28, var21, var23 * 1.5F, 0.0F, 0.0F, Ill111IlI11l(var16, var11 * 0.3F));
         this.tY.II1Il11l111II11IIl(var25, var28, var21, var23, var9 * 0.6F + var15, 0.0F, Ill111IlI11l(mix(var16, -1, 0.2F + 0.4F * var12), var11));
         this.tZ.II1Il11l111II11IIl(var25, var28, var21, var23 * 0.2F, 0.0F, 0.0F, Ill111IlI11l(mix(var16, -1, 0.5F), var11));
      }
   }

   private static float Ill1lI1III11I111IlIIl(float var0) {
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   private void IllI1l1l1(double var1, double var3, double var5, float var7, float var8, float var9, int[] var10, float var11, float var12, float var13) {
      float var14 = var7 * 0.9F;
      float var15 = var11 * 1.2F;

      for (int var16 = 0; var16 <= 48; var16++) {
         float var17 = var16 / 48.0F;
         float var18 = MathHelper.clamp((var15 - var17) * 8.0F, 0.0F, 1.0F);
         if (var18 <= 0.0F) {
            break;
         }

         float var19 = Math.min(1.0F, Math.min(var17, 1.0F - var17) * 6.0F + 0.2F) * var18;
         float var20 = 0.5F + 0.5F * MathHelper.sin(var17 * (float) (Math.PI * 2) * 1.5F - var9 * 2.6F);
         float var21 = Ill1lI1III11I111IlIIl(MathHelper.clamp((var20 - 0.7F) / 0.3F, 0.0F, 1.0F));
         float var22 = var17 * (float) (Math.PI * 2) * 1.5F + var9 * 1.4F;
         float var23 = var14 * (1.0F + 0.12F * var12 * MathHelper.sin(var17 * (float) Math.PI));
         double var24 = var3 + var17 * var8 * 1.05F - 0.02F;
         double var26 = 0.0;
         double var28 = 0.0;
         double var30 = 0.0;
         double var32 = 0.0;

         for (int var34 = 0; var34 < 2; var34++) {
            float var35 = var22 + var34 * (float) Math.PI;
            double var36 = var1 + MathHelper.cos(var35) * var23;
            double var38 = var5 + MathHelper.sin(var35) * var23;
            int var40 = var10[var34 * 2 % var10.length];
            this.tX
               .II1Il11l111II11IIl(
                  var36, var24, var38, (0.07F + 0.05F * var20) * var13, 0.0F, 0.0F, Ill111IlI11l(var40, var11 * var19 * (0.22F + 0.4F * var20))
               );
            if (var21 > 0.01F) {
               this.tZ.II1Il11l111II11IIl(var36, var24, var38, 0.065F * var13 * var21, 0.0F, 0.0F, Ill111IlI11l(mix(var40, -1, 0.3F), var11 * var19 * var21));
            }

            if (var34 == 0) {
               var26 = var36;
               var28 = var38;
            } else {
               var30 = var36;
               var32 = var38;
            }
         }

         if (var16 % 8 == 4) {
            for (int var41 = 1; var41 <= 5; var41++) {
               float var42 = var41 / 6.0F;
               this.tX
                  .II1Il11l111II11IIl(
                     var26 + (var30 - var26) * var42,
                     var24,
                     var28 + (var32 - var28) * var42,
                     0.04F * var13,
                     0.0F,
                     0.0F,
                     Ill111IlI11l(mix(var10[0], var10[2 % var10.length], var42), var11 * var19 * 0.18F)
                  );
            }
         }
      }
   }

   private static int Ill111IlI11l(int var0, float var1) {
      return l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(var0, MathHelper.clamp(var1, 0.0F, 1.0F));
   }

   private float IllI1IIIllIll111l(float var1) {
      float var2 = (float)Math.atan2(MathHelper.cos(var1), MathHelper.sin(var1)) + this.uf;
      return 0.35F * MathHelper.sin(2.0F * var2);
   }

   private void II1Il11l111II11IIl(
      double var1, double var3, double var5, float var7, float var8, float var9, int[] var10, float var11, float var12, float var13
   ) {
      float var14 = var7 * 1.05F;
      float var15 = 1.0F + 0.3F * var12;

      for (int var16 = 0; var16 < 3; var16++) {
         int var17 = var10[var16 % var10.length];
         float var18 = lIIl11l111lIIl1ll(var9, var16);

         for (int var19 = 12; var19 >= 1; var19--) {
            float var20 = var18 - var19 * 0.05F;
            float var21 = 1.0F - var19 / 13.0F;
            this.tX
               .II1Il11l111II11IIl(
                  var1 + MathHelper.cos(var20) * var14,
                  II1Il11l111II11IIl(var3, var8, var9 - var19 * 0.04F, var16),
                  var5 + MathHelper.sin(var20) * var14,
                  (0.05F + 0.12F * var21) * var13,
                  0.0F,
                  0.0F,
                  Ill111IlI11l(var17, var11 * var21 * var21 * 0.3F)
               );
         }

         for (int var35 = 0; var35 < 4; var35++) {
            float var37 = PlayerInputEvent(var9 * 0.55F + var35 / 4.0F + var16 * 0.13F);
            float var39 = var9 - var37 / 0.55F;
            float var22 = lIIl11l111lIIl1ll(var39, var16);
            float var23 = 1.0F + var37 * 0.25F;
            double var24 = var1 + MathHelper.cos(var22) * var14 * var23;
            double var26 = II1Il11l111II11IIl(var3, var8, var39, var16) + var37 * 0.5F * var13;
            double var28 = var5 + MathHelper.sin(var22) * var14 * var23;
            float var30 = var37 < 0.15F ? l11Il1I1IIl1lll111l1111lllIIl(var37 / 0.15F) : 1.0F - 0.35F * (var37 - 0.15F) / 0.85F;
            float var31 = 1.0F - var37;
            this.II1Il11l111II11IIl(
               var24,
               var26,
               var28,
               0.11F * var13 * var30,
               MathHelper.sin(var37 * 7.0F + var35 * 2.0F) * 0.3F,
               this.IllI1IIIllIll111l(var22),
               var17,
               var11 * var31 * var31 * 0.95F
            );
         }

         double var36 = var1 + MathHelper.cos(var18) * var14;
         double var40 = II1Il11l111II11IIl(var3, var8, var9, var16);
         double var42 = var5 + MathHelper.sin(var18) * var14;
         float var25 = 0.3F * var13 * I1I1l1I11l(var9 / 1.1F + var16 * 0.31F) * var15;
         this.tX.II1Il11l111II11IIl(var36, var40, var42, var25 * 1.6F, 0.0F, 0.0F, Ill111IlI11l(var17, var11 * (0.2F + 0.25F * var12)));
         this.II1Il11l111II11IIl(var36, var40, var42, var25, MathHelper.sin(var9 * 1.3F + var16 * 2.0F) * 0.12F, this.IllI1IIIllIll111l(var18), var17, var11);
      }

      if (var12 > 0.01F) {
         float var32 = easeOut(1.0F - var12);
         float var33 = var7 * (0.35F + var32 * 1.2F);
         double var34 = var3 + var8 * 0.62F + var32 * 0.35F * var13;

         for (int var38 = 0; var38 < 6; var38++) {
            float var41 = var38 / 6.0F * (float) (Math.PI * 2) + 0.4F;
            this.II1Il11l111II11IIl(
               var1 + MathHelper.cos(var41) * var33,
               var34,
               var5 + MathHelper.sin(var41) * var33,
               0.14F * var13 * (1.0F - 0.35F * var32),
               (var38 - 2.5F) * 0.1F,
               this.IllI1IIIllIll111l(var41),
               var10[1],
               var12 * var11
            );
         }
      }
   }

   private void l1lll11l1l(double var1, double var3, double var5, float var7, float var8, float var9, int[] var10, float var11, float var12, float var13) {
      double var14 = var3 + var8 * 0.58F + MathHelper.sin(var9 * 1.2F) * 0.04F * var13;
      float var16 = var9 * 0.3F;
      float var17 = MathHelper.cos(var16);
      float var18 = MathHelper.sin(var16);

      for (int var19 = 0; var19 < 2; var19++) {
         float var20 = var7 * (1.15F + var19 * 0.18F) * (1.0F + 0.18F * var12);
         float var21 = var19 == 0 ? 0.38F : -0.38F;
         float var22 = MathHelper.cos(var21);
         float var23 = MathHelper.sin(var21);
         float var24 = var9 * (var19 == 0 ? 1.1F : -0.9F);
         int var25 = var10[var19 * 2 % var10.length];

         for (int var26 = 0; var26 <= 64; var26++) {
            boolean var27 = var26 == 64;
            float var28 = var27 ? var24 : var26 / 64.0F * (float) (Math.PI * 2);
            float var29 = MathHelper.cos(var28) * var20;
            float var30 = MathHelper.sin(var28) * var20;
            float var31;
            float var32;
            float var33;
            if (var19 == 0) {
               var31 = var29;
               var32 = -var30 * var23;
               var33 = var30 * var22;
            } else {
               var31 = var29 * var22;
               var32 = var29 * var23;
               var33 = var30;
            }

            double var34 = var1 + var31 * var17 - var33 * var18;
            double var36 = var5 + var31 * var18 + var33 * var17;
            if (var27) {
               this.tX.II1Il11l111II11IIl(var34, var14 + var32, var36, 0.34F * var13, 0.0F, 0.0F, Ill111IlI11l(var25, var11 * 0.3F * (1.0F + 0.6F * var12)));
               this.tZ.II1Il11l111II11IIl(var34, var14 + var32, var36, 0.08F * var13, 0.0F, 0.0F, Ill111IlI11l(mix(var25, -1, 0.35F), var11));
            } else {
               float var38 = l11Il1Il1IIl(var28, var24);
               this.tX
                  .II1Il11l111II11IIl(
                     var34,
                     var14 + var32,
                     var36,
                     (0.05F + 0.1F * var38) * var13,
                     0.0F,
                     0.0F,
                     Ill111IlI11l(mix(var25, -1, var38 * 0.25F), var11 * (0.16F + 0.6F * var38))
                  );
            }
         }
      }
   }

   private static double l1lll11l1l(double var0, float var2, float var3, int var4) {
      return var0 + MathHelper.sin(var3 * 1.1F + var4 * (float) (Math.PI * 2) / 4.0F) * var2;
   }

   private void l1I1IlllIlI(double var1, double var3, double var5, float var7, float var8, float var9, int[] var10, float var11, float var12, float var13) {
      double var14 = var3 + var8 * 0.55F;
      float var16 = var7 * 1.05F * (1.0F + 0.12F * var12);
      float var17 = 1.05F;
      float var18 = MathHelper.cos(var17);
      float var19 = MathHelper.sin(var17);

      for (int var20 = 0; var20 < 3; var20++) {
         float var21 = var20 * (float) (Math.PI * 2) / 3.0F + var9 * 0.25F;
         float var22 = MathHelper.cos(var21);
         float var23 = MathHelper.sin(var21);
         double var24 = -var23 * var18;
         double var26 = var19;
         double var28 = var22 * var18;
         int var30 = var10[var20 % var10.length];

         for (int var31 = 0; var31 < 72; var31++) {
            float var32 = var31 / 72.0F * (float) (Math.PI * 2);
            float var33 = MathHelper.cos(var32) * var16;
            float var34 = MathHelper.sin(var32) * var16;
            this.tX
               .II1Il11l111II11IIl(
                  var1 + var22 * var33 + var24 * var34,
                  var14 + var26 * var34,
                  var5 + var23 * var33 + var28 * var34,
                  0.05F * var13,
                  0.0F,
                  0.0F,
                  Ill111IlI11l(var30, var11 * 0.07F)
               );
         }

         float var43 = var9 * 2.2F + var20 * 2.1F;

         for (int var44 = 40; var44 >= 0; var44--) {
            float var45 = var43 - var44 * 0.04F;
            float var46 = MathHelper.cos(var45) * var16;
            float var35 = MathHelper.sin(var45) * var16;
            double var36 = var1 + var22 * var46 + var24 * var35;
            double var38 = var14 + var26 * var35;
            double var40 = var5 + var23 * var46 + var28 * var35;
            if (var44 == 0) {
               this.tX.II1Il11l111II11IIl(var36, var38, var40, 0.4F * var13, 0.0F, 0.0F, Ill111IlI11l(var30, var11 * 0.3F * (1.0F + 0.8F * var12)));
               this.tZ.II1Il11l111II11IIl(var36, var38, var40, 0.1F * var13 * (1.0F + 0.4F * var12), 0.0F, 0.0F, Ill111IlI11l(mix(var30, -1, 0.35F), var11));
            } else {
               float var42 = 1.0F - var44 / 41.0F;
               this.tX
                  .II1Il11l111II11IIl(
                     var36, var38, var40, MathHelper.lerp(var42, 0.03F, 0.2F) * var13, 0.0F, 0.0F, Ill111IlI11l(var30, var11 * var42 * var42 * 0.6F)
                  );
            }
         }
      }
   }

   private static float l11Il1I1IIl1lll111l1111lllIIl(float var0) {
      if (var0 <= 0.0F) {
         return 0.0F;
      }

      float var1 = var0 - 1.0F;
      return 1.0F + 2.70158F * var1 * var1 * var1 + 1.70158F * var1 * var1;
   }

   private static float lIIl11l111lIIl1ll(float var0, int var1) {
      return var0 * 1.25F + var1 * (float) (Math.PI * 2) / 3.0F;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void II1Il11l111II11IIl(
      int var1,
      Matrix4f var2,
      double var3,
      double var5,
      double var7,
      float var9,
      float var10,
      float var11,
      int[] var12,
      float var13,
      float var14,
      float var15,
      float var16,
      float var17,
      boolean var18,
      float var19
   ) {
      if (__avt == 23070) {
         if (!(var13 <= 0.01F)) {
            this.tX.count = 0;
            this.tY.count = 0;
            this.tZ.count = 0;
            this.ua.count = 0;
            this.uf = var16;
            float var20 = easeOut(var13);
            float var21 = var15 * (0.7F + 0.3F * var20);
            float var22 = (var9 + 0.1F) * var21;
            switch (var1) {
               case 0:
                  this.II1Il11l111II11IIl(var3, var5, var7, var22, var10, var11, var12, var13, var14, var21);
                  break;
               case 1:
                  this.l1I1IlllIlI(var3, var5, var7, var22, var10, var11, var12, var13, var14, var21);
                  break;
               case 2:
                  this.IllI1l1l1(var3, var5, var7, var22, var10, var11, var12, var13, var14, var21);
                  break;
               case 3:
                  this.l1lll11l1l(var3, var5, var7, var22, var10, var11, var12, var13, var14, var21);
                  break;
               default:
                  this.lIIl11l111lIIl1ll(var3, var5, var7, var22, var10, var11, var12, var13, var14, var21);
            }

            boolean var23 = var19 * 0.3F * var15 > 40.0F;
            this.II1Il11l111II11IIl(var2, var16, var17, var18, var23);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static Identifier II1Il11l111II11IIl(String var0) {
      if (__avt == 23070) {
         Identifier var1 = org.zenith.II1Il11l111II11IIl.II1Il11l111II11IIl("visuals/targetesp/" + var0 + ".png");
         I111lIIlI1I1IIIl.smooth(var1);
         return var1;
      } else {
         throw new IllegalStateException();
      }
   }

   private static float easeOut(float var0) {
      float var1 = 1.0F - var0;
      return 1.0F - var1 * var1 * var1;
   }

   private void II1Il11l111II11IIl(lI1IlllIll.II1Il11l111II11IIl var1, Identifier var2, Matrix4f var3, float var4, float var5, boolean var6) {
      int var7 = var1.count;
      if (var7 != 0) {
         if (var6) {
            this.II1Il11l111II11IIl(var1, var3);
         }

         RenderState.II1Il11l111II11IIl(0, var2);
         BufferBuilder var8 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);

         for (int var9 = 0; var9 < var7; var9++) {
            int var10 = var6 ? this.ud[var9] : var9;
            int var11 = var10 * 8;
            float[] var12 = var1.I1l1lI1l11lIl11l1llIIIlI;
            float var13 = var12[var11 + 3] * 0.5F;
            float var14 = var12[var11 + 6];
            float var15 = var12[var11 + 7];
            int var16 = var1.uh[var10];
            this.ub
               .set(var3)
               .translate(var12[var11], var12[var11 + 1], var12[var11 + 2])
               .rotateY(-var4 + var12[var11 + 5])
               .rotateX(var5)
               .rotateZ(var12[var11 + 4]);
            var8.vertex(this.ub, -var13, var13, 0.0F).texture(var14, 0.0F).color(var16);
            var8.vertex(this.ub, -var13, -var13, 0.0F).texture(var14, 1.0F).color(var16);
            var8.vertex(this.ub, var13, -var13, 0.0F).texture(var15, 1.0F).color(var16);
            var8.vertex(this.ub, var13, var13, 0.0F).texture(var15, 0.0F).color(var16);
         }

         BuiltBuffer var17 = var8.endNullable();
         if (var17 != null) {
            l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var17);
         }
      }
   }

   private static double l1I1IlllIlI(double var0, float var2, float var3, int var4) {
      return var0 + MathHelper.cos(var3 * 1.1F + var4 * (float) (Math.PI * 2) / 4.0F) * var2;
   }

   private void II1Il11l111II11IIl(double var1, double var3, double var5, float var7, float var8, float var9, int var10, float var11) {
      if (!(var11 < 0.01F) && !(var7 < 0.002F)) {
         this.ua.II1Il11l111II11IIl(var1, var3, var5, var7, var8, var9, Ill111IlI11l(var10, var11), 0.0F, 0.5F);
         this.ua.II1Il11l111II11IIl(var1, var3, var5, var7, var8, var9, Ill111IlI11l(-1, var11 * 0.9F), 0.5F, 1.0F);
      }
   }

   private static float l11Il1Il1IIl(float var0, float var1) {
      float var2 = var0 - var1;
      var2 -= (float) (Math.PI * 2) * (float)Math.floor(var2 / (float) (Math.PI * 2) + 0.5F);
      return (float)Math.exp(-var2 * var2 * 2.0F);
   }

   private static float PlayerInputEvent(float var0) {
      return var0 - (float)Math.floor(var0);
   }

   private void II1Il11l111II11IIl(lI1IlllIll.II1Il11l111II11IIl var1, Matrix4f var2) {
      int var3 = var1.count;
      if (this.ud.length < var3) {
         this.ud = new Integer[var3 * 2];
         this.ue = new float[var3 * 2];
      }

      for (int var4 = 0; var4 < var3; var4++) {
         int var5 = var4 * 8;
         var2.transformPosition(var1.I1l1lI1l11lIl11l1llIIIlI[var5], var1.I1l1lI1l11lIl11l1llIIIlI[var5 + 1], var1.I1l1lI1l11lIl11l1llIIIlI[var5 + 2], this.uc);
         this.ue[var4] = this.uc.z + (var4 & 1) * 1.0E-4F;
         this.ud[var4] = var4;
      }

      float[] var6 = this.ue;
      Arrays.sort(this.ud, 0, var3, (var1x, var2x) -> Float.compare(var6[var1x], var6[var2x]));
   }

   private static float I1I1l1I11l(float var0) {
      float var1 = var0 - (float)Math.floor(var0);
      float var2 = (var1 - 0.1F) / 0.09F;
      float var3 = (var1 - 0.33F) / 0.1F;
      return 1.0F + 0.09F * (float)Math.exp(-var2 * var2) + 0.05F * (float)Math.exp(-var3 * var3);
   }

   private static double IllI1l1l1(double var0, float var2, float var3, int var4) {
      return var0 + var2 * 0.55F + MathHelper.sin(var3 * 1.5F + var4 * 1.7F) * var2 * 0.16F;
   }

   public static final class II1Il11l111II11IIl {
      static final int ug = 8;
      float[] I1l1lI1l11lIl11l1llIIIlI = new float[4096];
      int[] uh = new int[512];
      int count;
      private static final int __avt = 23070;

      void II1Il11l111II11IIl(double var1, double var3, double var5, float var7, float var8, float var9, int var10, float var11, float var12) {
         if (__avt == 23070) {
            if (var10 >>> 24 != 0 && !(var7 <= 0.001F)) {
               if (this.count == this.uh.length) {
                  this.I1l1lI1l11lIl11l1llIIIlI = Arrays.copyOf(this.I1l1lI1l11lIl11l1llIIIlI, this.I1l1lI1l11lIl11l1llIIIlI.length * 2);
                  this.uh = Arrays.copyOf(this.uh, this.uh.length * 2);
               }

               int var13 = this.count * 8;
               this.I1l1lI1l11lIl11l1llIIIlI[var13] = (float)var1;
               this.I1l1lI1l11lIl11l1llIIIlI[var13 + 1] = (float)var3;
               this.I1l1lI1l11lIl11l1llIIIlI[var13 + 2] = (float)var5;
               this.I1l1lI1l11lIl11l1llIIIlI[var13 + 3] = var7;
               this.I1l1lI1l11lIl11l1llIIIlI[var13 + 4] = var8;
               this.I1l1lI1l11lIl11l1llIIIlI[var13 + 5] = var9;
               this.I1l1lI1l11lIl11l1llIIIlI[var13 + 6] = var11;
               this.I1l1lI1l11lIl11l1llIIIlI[var13 + 7] = var12;
               this.uh[this.count++] = var10;
            }
         } else {
            throw new IllegalStateException();
         }
      }

      void II1Il11l111II11IIl(double var1, double var3, double var5, float var7, float var8, float var9, int var10) {
         if (__avt == 23070) {
            this.II1Il11l111II11IIl(var1, var3, var5, var7, var8, var9, var10, 0.0F, 1.0F);
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
