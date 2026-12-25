package org.zenith.client.modules.impl.render.embers;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.zenith.JumpCircleRenderer;
import org.zenith.l1lII1IIl1lllll1II11l11IIl;

final class II1Il11l111II11IIl {
   private static final int pW = 2000;
   private static final float pX = (float) (Math.PI * 2);
   private static final int pY = 0;
   private static final int pZ = 1;
   private final List<II1Il11l111II11IIl.IllI1l1l1> qa = new ArrayList<>();
   private final List<II1Il11l111II11IIl.lIIl11l111lIIl1ll> qb = new ArrayList<>();
   private final List<II1Il11l111II11IIl.II1Il11l111II11IIl_1> qc = new ArrayList<>();
   private final List<II1Il11l111II11IIl.l1lll11l1l> qd = new ArrayList<>();
   private final Random qe = new Random();
   private long hh;
   private float qf;
   private II1Il11l111II11IIl.l1I1IlllIlI qg;
   private static final int __avt = 23070;

   private void IllI1l1l1(double var1, double var3, double var5, float var7, float var8) {
      II1Il11l111II11IIl.II1Il11l111II11IIl_1 var9 = new II1Il11l111II11IIl.II1Il11l111II11IIl_1();
      var9.I1IIl1l1I = var1;
      var9.I11IlIIlI11l111lIIlIl1lIl = var3;
      var9.lIlIlI1l11lI1ll1lIll1I = var5;
      var9.size = var7;
      var9.qi = var8;
      this.qc.add(var9);
   }

   private static double[] II1Il11l111II11IIl(II1Il11l111II11IIl.l1lll11l1l var0, float var1) {
      double var2 = (var0.qj + var0.llI1Il111l11l1IlI) * 0.5 + var0.qm;
      double var4 = (var0.qk + var0.qq) * 0.5 + var0.qn;
      double var6 = (var0.ql + var0.qr) * 0.5 + var0.qo;
      double var8 = 1.0F - var1;
      return new double[]{
         var8 * var8 * var0.qj + 2.0 * var8 * var1 * var2 + var1 * var1 * var0.llI1Il111l11l1IlI,
         var8 * var8 * var0.qk + 2.0 * var8 * var1 * var4 + var1 * var1 * var0.qq,
         var8 * var8 * var0.ql + 2.0 * var8 * var1 * var6 + var1 * var1 * var0.qr
      };
   }

   private static void II1Il11l111II11IIl(Collection var0) {
   }

   void clear() {
      if (__avt == 23070) {
         this.qa.clear();
         this.qb.clear();
         this.qc.clear();
         this.qd.clear();
         this.qf = 0.0F;
      } else {
         throw new IllegalStateException();
      }
   }

   float lIIlllIIllIl11l1IIl1l1I1I() {
      return this.qf;
   }

   private static Vec3d II1Il11l111II11IIl(LivingEntity var0, float var1, long var2) {
      Vec3d var4 = var0.getLerpedPos(var1);
      double var5 = var0.getHeight() * (0.45 + 0.3 * JumpCircleRenderer.II1Il11l111II11IIl(var2, 0, 1));
      double var7 = var0.getWidth() * 0.3;
      return var4.add(
         (JumpCircleRenderer.II1Il11l111II11IIl(var2, 0, 2) - 0.5) * var7, var5, (JumpCircleRenderer.II1Il11l111II11IIl(var2, 0, 3) - 0.5) * var7
      );
   }

   private void II1Il11l111II11IIl(double var1, double var3, double var5, double var7, double var9, double var11) {
      this.IllI1l1l1(var1, var3, var5, 0.6F, 0.24F);
      this.II1Il11l111II11IIl(var1, var3, var5, var7, var9, var11, 0.8F, 0.42F, 0.17F);
      this.II1Il11l111II11IIl(var1, var3, var5, var7, var9, var11, 1.4F, 0.55F, 0.06F);

      for (int var13 = 0; var13 < 10; var13++) {
         double var14 = var7 + this.qe.nextGaussian() * 0.6;
         double var16 = var9 + this.qe.nextGaussian() * 0.6;
         double var18 = var11 + this.qe.nextGaussian() * 0.6;
         double var20 = Math.sqrt(var14 * var14 + var16 * var16 + var18 * var18);
         if (!(var20 < 1.0E-4)) {
            double var22 = 13.0 + this.qe.nextDouble() * 12.0;
            this.II1Il11l111II11IIl(
               1, var1, var3, var5, var14 / var20 * var22, var16 / var20 * var22, var18 / var20 * var22, 0.09F + this.qe.nextFloat() * 0.12F, 0.03F
            );
         }
      }

      for (int var24 = 0; var24 < 8; var24++) {
         this.II1Il11l111II11IIl(
            var1,
            var3,
            var5,
            var7 * 1.5 + this.qe.nextGaussian() * 1.2,
            0.6 + this.qe.nextDouble(),
            var11 * 1.5 + this.qe.nextGaussian() * 1.2,
            0.018F + this.qe.nextFloat() * 0.025F
         );
      }

      this.qf = Math.min(1.2F, Math.max(this.qf, 0.4F));
   }

   void update(float var1, float var2) {
      this.qf = Math.max(0.0F, this.qf - var1 * 4.2F);

      for (int var3 = this.qa.size() - 1; var3 >= 0; var3--) {
         II1Il11l111II11IIl.IllI1l1l1 var4 = this.qa.get(var3);
         var4.qh += var1;
         if (var4.qh >= var4.qi) {
            IllI1l1l1(this.qa, var3);
         } else {
            if (var4.kind == 0) {
               double var5 = Math.pow(0.45, var1);
               var4.IlI1111lI1IllIl = var4.IlI1111lI1IllIl * var5 + MathHelper.sin(var4.qh * 6.3F + (float)var4.lll11I1III1lIlIl1IIl) * 0.9 * var1;
               var4.llI111ll1IlI1II = var4.llI111ll1IlI1II * var5 + MathHelper.cos(var4.qh * 5.1F + (float)var4.lll11I1III1lIlIl1IIl * 0.7F) * 0.9 * var1;
               var4.Il11IIII11IlI1I1IIIl11l11 = var4.Il11IIII11IlI1I1IIIl11l11 * var5 + 0.9 * var1;
               var4.I1l1IIlllI1IlIl1IllI1I = var4.I1l1IIlllI1IlIl1IllI1I + var4.l1I1ll1IlII1l1I * var1;
            } else {
               double var11 = Math.pow(0.03, var1);
               var4.IlI1111lI1IllIl *= var11;
               var4.Il11IIII11IlI1I1IIIl11l11 *= var11;
               var4.llI111ll1IlI1II *= var11;
            }

            var4.I1IIl1l1I = var4.I1IIl1l1I + var4.IlI1111lI1IllIl * var1;
            var4.I11IlIIlI11l111lIIlIl1lIl = var4.I11IlIIlI11l111lIIlIl1lIl + var4.Il11IIII11IlI1I1IIIl11l11 * var1;
            var4.lIlIlI1l11lI1ll1lIll1I = var4.lIlIlI1l11lI1ll1lIll1I + var4.llI111ll1IlI1II * var1;
         }
      }

      for (int var7 = this.qb.size() - 1; var7 >= 0; var7--) {
         II1Il11l111II11IIl.lIIl11l111lIIl1ll var9 = this.qb.get(var7);
         var9.qh += var1;
         if (var9.qh >= var9.qi) {
            IllI1l1l1(this.qb, var7);
         }
      }

      for (int var8 = this.qc.size() - 1; var8 >= 0; var8--) {
         II1Il11l111II11IIl.II1Il11l111II11IIl_1 var10 = this.qc.get(var8);
         var10.qh += var1;
         if (var10.qh >= var10.qi) {
            IllI1l1l1(this.qc, var8);
         }
      }

      this.Il11I1lI1llll1I1111ll(var1, var2);
   }

   private void Il11I1lI1llll1I1111ll(float var1, float var2) {
      for (int var3 = this.qd.size() - 1; var3 >= 0; var3--) {
         II1Il11l111II11IIl.l1lll11l1l var4 = this.qd.get(var3);
         var4.qh += var1;
         LivingEntity var5 = var4.qp.get();
         if (!var4.llIII1lI1lll) {
            if (var5 != null && var5.isAlive()) {
               Vec3d var6 = II1Il11l111II11IIl(var5, var2, var4.lll11I1III1lIlIl1IIl);
               var4.llI1Il111l11l1IlI = var6.x;
               var4.qq = var6.y;
               var4.qr = var6.z;
            }

            float var9 = (var4.qh - var4.qs) / var4.qt;
            if (!(var9 < 1.0F)) {
               var4.llIII1lI1lll = true;
               double[] var7 = l1I1IlllIlI(var4, 1.0F);
               var4.qv = var7[0];
               var4.I1ll1IIlIl11111lIlIIIIIIlllI1l = var7[1];
               var4.qw = var7[2];
               if (var5 != null) {
                  Vec3d var8 = var5.getLerpedPos(var2);
                  var4.qx = var4.llI1Il111l11l1IlI - var8.x;
                  var4.qy = var4.qq - var8.y;
                  var4.qz = var4.qr - var8.z;
               }

               this.II1Il11l111II11IIl(var4.llI1Il111l11l1IlI, var4.qq, var4.qr, var4.qv, var4.I1ll1IIlIl11111lIlIIIIIIlllI1l, var4.qw);
               if (this.qg != null) {
                  this.qg.onShardHit(var4.llI1Il111l11l1IlI, var4.qq, var4.qr);
               }
            }
         } else {
            var4.qu += var1;
            if (var5 != null && var5.isAlive()) {
               Vec3d var10 = var5.getLerpedPos(var2);
               var4.llI1Il111l11l1IlI = var10.x + var4.qx;
               var4.qq = var10.y + var4.qy;
               var4.qr = var10.z + var4.qz;
            }

            if (var4.qu >= 0.9F) {
               IllI1l1l1(this.qd, var3);
            }
         }
      }
   }

   private static void II1Il11l111II11IIl(
      JumpCircleRenderer var0, double var1, double var3, double var5, double var7, double var9, double var11, float var13, float var14, int var15
   ) {
      if (var15 >>> 24 != 0 && !(var13 <= 0.001F)) {
         double var16 = Math.sqrt(var7 * var7 + var9 * var9 + var11 * var11);
         if (!(var16 < 1.0E-6)) {
            var7 /= var16;
            var9 /= var16;
            var11 /= var16;
            double var18 = -var11;
            double var20 = 0.0;
            double var22 = var7;
            double var24 = Math.sqrt(var18 * var18 + var22 * var22);
            if (var24 < 1.0E-4) {
               var18 = 1.0;
               var22 = 0.0;
               var24 = 1.0;
            }

            var18 /= var24;
            var22 /= var24;
            double var26 = var9 * var22 - var11 * var20;
            double var28 = var11 * var18 - var7 * var22;
            double var30 = var7 * var20 - var9 * var18;
            double var32 = Math.max(0.0, var13 - var14 * 0.5);
            double var34 = var13 + var14 * 0.5;
            byte var36 = 32;
            double var37 = 1.0;
            double var39 = 0.0;

            for (int var41 = 1; var41 <= var36; var41++) {
               double var42 = var41 * (Math.PI * 2) / var36;
               double var44 = Math.cos(var42);
               double var46 = Math.sin(var42);
               double var48 = var18 * var37 + var26 * var39;
               double var50 = var20 * var37 + var28 * var39;
               double var52 = var22 * var37 + var30 * var39;
               double var54 = var18 * var44 + var26 * var46;
               double var56 = var20 * var44 + var28 * var46;
               double var58 = var22 * var44 + var30 * var46;
               var0.l1I1IlllIlI(
                  var1 + var48 * var32,
                  var3 + var50 * var32,
                  var5 + var52 * var32,
                  var1 + var54 * var32,
                  var3 + var56 * var32,
                  var5 + var58 * var32,
                  var1 + var54 * var34,
                  var3 + var56 * var34,
                  var5 + var58 * var34,
                  var1 + var48 * var34,
                  var3 + var50 * var34,
                  var5 + var52 * var34,
                  var15
               );
               var37 = var44;
               var39 = var46;
            }
         }
      }
   }

   private static <ratioSetting> void IllI1l1l1(List<ratioSetting> var0, int var1) {
      int var2 = var0.size() - 1;
      if (var1 != var2) {
         var0.set(var1, var0.get(var2));
      }

      var0.remove(var2);
   }

   void II1Il11l111II11IIl(JumpCircleRenderer var1, int var2) {
      int var3 = mix(var2, -1, 0.55F);

      for (II1Il11l111II11IIl.IllI1l1l1 var5 : this.qa) {
         float var6 = var5.qh / var5.qi;
         if (var5.kind == 0) {
            float var7 = 0.7F + 0.3F * MathHelper.sin(var5.qh * 23.0F + (float)var5.lll11I1III1lIlIl1IIl);
            float var8 = JumpCircleRenderer.NbtItemFilter(var6, 0.12F, 0.4F) * var7;
            float var9 = var5.size * (1.0F - var6 * 0.5F);
            var1.II1Il11l111II11IIl(
               var5.I1IIl1l1I,
               var5.I11IlIIlI11l111lIIlIl1lIl,
               var5.lIlIlI1l11lI1ll1lIll1I,
               var9,
               var5.I1l1IIlllI1IlIl1IllI1I,
               l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(var3, var8)
            );
            var1.II1Il11l111II11IIl(var5.I1IIl1l1I, var5.I11IlIIlI11l111lIIlIl1lIl, var5.lIlIlI1l11lI1ll1lIll1I, var9 * 3.6F, var2, var8 * 0.55F);
         } else {
            float var34 = 1.0F - var6;
            var1.II1Il11l111II11IIl(
               var5.I1IIl1l1I,
               var5.I11IlIIlI11l111lIIlIl1lIl,
               var5.lIlIlI1l11lI1ll1lIll1I,
               var5.I1IIl1l1I - var5.IlI1111lI1IllIl * 0.032,
               var5.I11IlIIlI11l111lIIlIl1lIl - var5.Il11IIII11IlI1I1IIIl11l11 * 0.032,
               var5.lIlIlI1l11lI1ll1lIll1I - var5.llI111ll1IlI1II * 0.032,
               l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(var3, var34)
            );
            var1.II1Il11l111II11IIl(var5.I1IIl1l1I, var5.I11IlIIlI11l111lIIlIl1lIl, var5.lIlIlI1l11lI1ll1lIll1I, 0.07F, var2, var34 * 0.5F);
         }
      }

      for (II1Il11l111II11IIl.lIIl11l111lIIl1ll var28 : this.qb) {
         float var31 = var28.qh / var28.qi;
         float var35 = JumpCircleRenderer.easeOut(var31);
         float var37 = var28.l1l1I1lII111II11I1I * (0.12F + 0.88F * var35);
         float var39 = var28.width * (1.0F - var31) + 0.008F;
         float var10 = (1.0F - var31) * (1.0F - var31);
         II1Il11l111II11IIl(
            var1,
            var28.I1IIl1l1I,
            var28.I11IlIIlI11l111lIIlIl1lIl,
            var28.lIlIlI1l11lI1ll1lIll1I,
            var28.qA,
            var28.qB,
            var28.qC,
            var37,
            var39,
            l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(var2, 0.95F * var10)
         );
         II1Il11l111II11IIl(
            var1,
            var28.I1IIl1l1I,
            var28.I11IlIIlI11l111lIIlIl1lIl,
            var28.lIlIlI1l11lI1ll1lIll1I,
            var28.qA,
            var28.qB,
            var28.qC,
            var37 * 0.8F,
            var39 * 0.35F,
            l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(var3, 0.7F * var10)
         );
      }

      for (II1Il11l111II11IIl.II1Il11l111II11IIl_1 var29 : this.qc) {
         float var32 = var29.qh / var29.qi;
         float var36 = (1.0F - var32) * (1.0F - var32);
         var1.II1Il11l111II11IIl(
            var29.I1IIl1l1I, var29.I11IlIIlI11l111lIIlIl1lIl, var29.lIlIlI1l11lI1ll1lIll1I, var29.size * (0.55F + var32 * 0.9F), var2, var36 * 1.3F
         );
         var1.II1Il11l111II11IIl(var29.I1IIl1l1I, var29.I11IlIIlI11l111lIIlIl1lIl, var29.lIlIlI1l11lI1ll1lIll1I, var29.size * 0.35F, var3, var36 * var36 * 1.4F);
      }

      Iterator var27 = this.qd.iterator();

      while (true) {
         double var12;
         double var14;
         double var16;
         float var18;
         double var33;
         double var38;
         double var40;
         label44:
         while (true) {
            if (!var27.hasNext()) {
               return;
            }

            II1Il11l111II11IIl.l1lll11l1l var30 = (II1Il11l111II11IIl.l1lll11l1l)var27.next();
            if (!var30.llIII1lI1lll) {
               float var41 = (var30.qh - var30.qs) / var30.qt;
               if (var41 < 0.0F) {
                  continue;
               }

               double[] var20 = II1Il11l111II11IIl(var30, var41);
               double[] var21 = l1I1IlllIlI(var30, var41);
               var33 = var20[0];
               var38 = var20[1];
               var40 = var20[2];
               var12 = var21[0];
               var14 = var21[1];
               var16 = var21[2];
               var18 = Math.min(1.0F, var41 * 6.0F + 0.2F);
               int var22 = 1;

               while (true) {
                  if (var22 > 5) {
                     break label44;
                  }

                  float var23 = var41 - var22 * 0.06F;
                  if (var23 < 0.0F) {
                     break label44;
                  }

                  double[] var24 = II1Il11l111II11IIl(var30, var23);
                  var1.II1Il11l111II11IIl(var24[0], var24[1], var24[2], 0.16F - var22 * 0.02F, var2, var18 * (0.5F - var22 * 0.08F));
                  var22++;
               }
            }

            var33 = var30.llI1Il111l11l1IlI - var30.qv * 0.12;
            var38 = var30.qq - var30.I1ll1IIlIl11111lIlIIIIIIlllI1l * 0.12;
            var40 = var30.qr - var30.qw * 0.12;
            var12 = var30.qv;
            var14 = var30.I1ll1IIlIl11111lIlIIIIIIlllI1l;
            var16 = var30.qw;
            float var19 = 1.0F - var30.qu / 0.9F;
            var18 = var19 * var19;
            break;
         }

         II1Il11l111II11IIl(var1, var33, var38, var40, var12, var14, var16, 0.5F, 0.075F, var2, var3, var18);
      }
   }

   private static void II1Il11l111II11IIl(
      JumpCircleRenderer var0,
      double var1,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      float var13,
      float var14,
      int var15,
      int var16,
      float var17
   ) {
      if (!(var17 < 0.02F)) {
         double var18 = -var11;
         double var20 = 0.0;
         double var22 = var7;
         double var24 = Math.sqrt(var18 * var18 + var22 * var22);
         if (var24 < 1.0E-4) {
            var18 = 1.0;
            var22 = 0.0;
            var24 = 1.0;
         }

         var18 /= var24;
         var22 /= var24;
         double var26 = var9 * var22 - var11 * var20;
         double var28 = var11 * var18 - var7 * var22;
         double var30 = var7 * var20 - var9 * var18;
         double var32 = var1 + var7 * var13 * 0.6;
         double var34 = var3 + var9 * var13 * 0.6;
         double var36 = var5 + var11 * var13 * 0.6;
         double var38 = var1 - var7 * var13 * 0.4;
         double var40 = var3 - var9 * var13 * 0.4;
         double var42 = var5 - var11 * var13 * 0.4;
         int var44 = l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(var15, 0.75F * var17);
         var0.l1I1IlllIlI(
            var32,
            var34,
            var36,
            var1 + var18 * var14,
            var3 + var20 * var14,
            var5 + var22 * var14,
            var38,
            var40,
            var42,
            var1 - var18 * var14,
            var3 - var20 * var14,
            var5 - var22 * var14,
            var44
         );
         var0.l1I1IlllIlI(
            var32,
            var34,
            var36,
            var1 + var26 * var14,
            var3 + var28 * var14,
            var5 + var30 * var14,
            var38,
            var40,
            var42,
            var1 - var26 * var14,
            var3 - var28 * var14,
            var5 - var30 * var14,
            var44
         );
         var0.II1Il11l111II11IIl(var32, var34, var36, var38, var40, var42, l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(var16, var17));
         var0.II1Il11l111II11IIl(var1, var3, var5, var13 * 0.55F, var15, var17 * 0.7F);
      }
   }

   void II1Il11l111II11IIl(double var1, double var3, double var5, double var7, double var9, double var11, float var13) {
      this.II1Il11l111II11IIl(0, var1, var3, var5, var7, var9, var11, 0.7F + this.qe.nextFloat() * 0.9F, var13);
   }

   static int mix(int var0, int var1, float var2) {
      float var3 = MathHelper.clamp(var2, 0.0F, 1.0F);
      int var4 = var0 >>> 24 & 0xFF;
      int var5 = var0 >> 16 & 0xFF;
      int var6 = var0 >> 8 & 0xFF;
      int var7 = var0 & 0xFF;
      int var8 = var1 >>> 24 & 0xFF;
      int var9 = var1 >> 16 & 0xFF;
      int var10 = var1 >> 8 & 0xFF;
      int var11 = var1 & 0xFF;
      return Math.round(var4 + (var8 - var4) * var3) << 24
         | Math.round(var5 + (var9 - var5) * var3) << 16
         | Math.round(var6 + (var10 - var6) * var3) << 8
         | Math.round(var7 + (var11 - var7) * var3);
   }

   private void II1Il11l111II11IIl(int var1, double var2, double var4, double var6, double var8, double var10, double var12, float var14, float var15) {
      if (this.qa.size() < 2000) {
         II1Il11l111II11IIl.IllI1l1l1 var16 = new II1Il11l111II11IIl.IllI1l1l1();
         var16.kind = var1;
         var16.I1IIl1l1I = var2;
         var16.I11IlIIlI11l111lIIlIl1lIl = var4;
         var16.lIlIlI1l11lI1ll1lIll1I = var6;
         var16.IlI1111lI1IllIl = var8;
         var16.Il11IIII11IlI1I1IIIl11l11 = var10;
         var16.llI111ll1IlI1II = var12;
         var16.qi = var14;
         var16.size = var15;
         var16.lll11I1III1lIlIl1IIl = ++this.hh;
         var16.I1l1IIlllI1IlIl1IllI1I = this.qe.nextFloat() * (float) (Math.PI * 2);
         var16.l1I1ll1IlII1l1I = (this.qe.nextFloat() - 0.5F) * 9.0F;
         this.qa.add(var16);
      }
   }

   private static double Ill1lI1III11I111IlIIl(double var0) {
      return var0 * var0;
   }

   void II1Il11l111II11IIl(double var1, double var3, double var5, LivingEntity var7, float var8, float var9) {
      if (var7 != null) {
         II1Il11l111II11IIl.l1lll11l1l var10 = new II1Il11l111II11IIl.l1lll11l1l();
         var10.qj = var1;
         var10.qk = var3;
         var10.ql = var5;
         var10.qp = new WeakReference<>(var7);
         var10.qs = var8;
         var10.lll11I1III1lIlIl1IIl = ++this.hh;
         Vec3d var11 = II1Il11l111II11IIl(var7, var9, var10.lll11I1III1lIlIl1IIl);
         var10.llI1Il111l11l1IlI = var11.x;
         var10.qq = var11.y;
         var10.qr = var11.z;
         double var12 = Math.sqrt(Ill1lI1III11I111IlIIl(var11.x - var1) + Ill1lI1III11I111IlIIl(var11.y - var3) + Ill1lI1III11I111IlIIl(var11.z - var5));
         var10.qt = (float)(0.12 + var12 * 0.022);
         var10.qm = this.qe.nextGaussian() * 0.5;
         var10.qn = 0.5 + this.qe.nextDouble() * 0.7;
         var10.qo = this.qe.nextGaussian() * 0.5;
         this.qd.add(var10);
      }
   }

   void II1Il11l111II11IIl(II1Il11l111II11IIl.l1I1IlllIlI var1) {
      if (__avt == 23070) {
         this.qg = var1;
      } else {
         throw new IllegalStateException();
      }
   }

   private static double[] l1I1IlllIlI(II1Il11l111II11IIl.l1lll11l1l var0, float var1) {
      double var2 = (var0.qj + var0.llI1Il111l11l1IlI) * 0.5 + var0.qm;
      double var4 = (var0.qk + var0.qq) * 0.5 + var0.qn;
      double var6 = (var0.ql + var0.qr) * 0.5 + var0.qo;
      double var8 = 2.0F * (1.0F - var1) * (var2 - var0.qj) + 2.0F * var1 * (var0.llI1Il111l11l1IlI - var2);
      double var10 = 2.0F * (1.0F - var1) * (var4 - var0.qk) + 2.0F * var1 * (var0.qq - var4);
      double var12 = 2.0F * (1.0F - var1) * (var6 - var0.ql) + 2.0F * var1 * (var0.qr - var6);
      double var14 = Math.sqrt(var8 * var8 + var10 * var10 + var12 * var12);
      return var14 < 1.0E-6 ? new double[]{0.0, 0.0, 1.0} : new double[]{var8 / var14, var10 / var14, var12 / var14};
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void II1Il11l111II11IIl(double var1, double var3, double var5, double var7, double var9, double var11, float var13, float var14, float var15) {
      II1Il11l111II11IIl.lIIl11l111lIIl1ll var16 = new II1Il11l111II11IIl.lIIl11l111lIIl1ll();
      var16.I1IIl1l1I = var1;
      var16.I11IlIIlI11l111lIIlIl1lIl = var3;
      var16.lIlIlI1l11lI1ll1lIll1I = var5;
      var16.qA = var7;
      var16.qB = var9;
      var16.qC = var11;
      var16.l1l1I1lII111II11I1I = var13;
      var16.qi = var14;
      var16.width = var15;
      this.qb.add(var16);
   }

   public static final class II1Il11l111II11IIl_1 {
      double I1IIl1l1I;
      double I11IlIIlI11l111lIIlIl1lIl;
      double lIlIlI1l11lI1ll1lIll1I;
      float qh;
      float qi;
      float size;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }

   public static final class IllI1l1l1 {
      int kind;
      double I1IIl1l1I;
      double I11IlIIlI11l111lIIlIl1lIl;
      double lIlIlI1l11lI1ll1lIll1I;
      double IlI1111lI1IllIl;
      double Il11IIII11IlI1I1IIIl11l11;
      double llI111ll1IlI1II;
      float qh;
      float qi;
      float size;
      float I1l1IIlllI1IlIl1IllI1I;
      float l1I1ll1IlII1l1I;
      long lll11I1III1lIlIl1IIl;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }

   interface l1I1IlllIlI {
      void onShardHit(double var1, double var3, double var5);
   }

   public static final class l1lll11l1l {
      double qj;
      double qk;
      double ql;
      double qm;
      double qn;
      double qo;
      WeakReference<LivingEntity> qp;
      double llI1Il111l11l1IlI;
      double qq;
      double qr;
      float qs;
      float qh;
      float qt;
      boolean llIII1lI1lll;
      float qu;
      double qv;
      double I1ll1IIlIl11111lIlIIIIIIlllI1l;
      double qw;
      double qx;
      double qy;
      double qz;
      long lll11I1III1lIlIl1IIl;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }

   public static final class lIIl11l111lIIl1ll {
      double I1IIl1l1I;
      double I11IlIIlI11l111lIIlIl1lIl;
      double lIlIlI1l11lI1ll1lIll1I;
      double qA;
      double qB;
      double qC;
      float qh;
      float qi;
      float l1l1I1lII111II11I1I;
      float width;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }
}
