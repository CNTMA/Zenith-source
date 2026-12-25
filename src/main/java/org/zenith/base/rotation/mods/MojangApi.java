package org.zenith.base.rotation.mods;

import java.io.BufferedWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.zenith.I1l1I1II1ll1ll1111;
import org.zenith.SimulatedPlayerInput;
import org.zenith.Rotation;
import org.zenith.client.modules.impl.combat.Aura;

public final class MojangApi extends I1l1I1II1ll1ll1111 {
   private static final int l1lll1lIlI1II11l1 = Integer.MIN_VALUE;
   private static final boolean II1I1l1I1111II1llI11l1lI = false;
   private static final boolean III1IlI11IIl = true;
   private BufferedWriter I111II1l11;
   private int l1Illl1lllllll1l1l1l1IlI11l1;
   private final MojangApi.l1I1IlllIlI I1l11l1I1I11I1I1IIll1Il1 = new MojangApi.l1I1IlllIlI();
   private final MojangApi.II1Il11l111II11IIl II1lI1lII1I11lIlI = new MojangApi.II1Il11l111II11IIl(this.I1l11l1I1I11I1I1IIll1Il1);
   private final Random IlIl11II1I1 = new Random();
   private int lll1II1lI1II11IlIlI = Integer.MIN_VALUE;
   private int lll11l1ll11I1I11I1III1l1l111 = Integer.MIN_VALUE;
   private int II11Il1lI1l11I1I = Integer.MIN_VALUE;
   private Rotation lI11IlIIllI111I1lllIlIl1l111;
   private Vec3d l1I11lll1;
   private Vec3d IIlI1l1II1IIIIIl1l = Vec3d.ZERO;
   private Vec3d[] lIlIl1IIlIllII11IIIlI;
   private Vec3d lIlIllIIlII1III11I11lll11lIll;
   private Box lllIlIl1IIIlll1IIIlIl;
   private static final String Il1l11II11I = "\n";
   private static final int __avt = 23070;

   private void predict(int var1, double[] var2) {
      if (__avt == 23070) {
         var1 = Math.max(0, Math.min(var1, this.I1l11l1I1I11I1I1IIll1Il1.Il11lI1ll1111IIl1llIIlllI1));
         Vec3d var3;
         if (var1 == 0) {
            var3 = this.lIlIllIIlII1III11I11lll11lIll;
         } else {
            if (this.lIlIl1IIlIllII11IIIlI == null) {
               this.lIlIl1IIlIllII11IIIlI = this.ConfigManager(this.I1l11l1I1I11I1I1IIll1Il1.Il11lI1ll1111IIl1llIIlllI1);
            }

            var3 = this.lIlIl1IIlIllII11IIIlI[var1 - 1];
         }

         Vec3d var4 = this.IIlI1l1II1IIIIIl1l.multiply(var1);
         Vec3d var5 = this.lllIlIl1IIIlll1IIIlIl.getCenter().add(var4);
         double var6 = var5.x - var3.x;
         double var8 = var5.y - var3.y;
         double var10 = var5.z - var3.z;
         double var12 = Math.toDegrees(Math.atan2(-var6, var10));
         double var14 = Math.toDegrees(Math.atan2(-var8, Math.hypot(var6, var10)));
         double var16 = Double.MAX_VALUE;
         double var18 = -Double.MAX_VALUE;
         double var20 = Double.MAX_VALUE;
         double var22 = -Double.MAX_VALUE;

         for (int var24 = 0; var24 < 8; var24++) {
            double var25 = ((var24 & 1) == 0 ? this.lllIlIl1IIIlll1IIIlIl.minX : this.lllIlIl1IIIlll1IIIlIl.maxX) + var4.x - var3.x;
            double var27 = ((var24 & 2) == 0 ? this.lllIlIl1IIIlll1IIIlIl.minY : this.lllIlIl1IIIlll1IIIlIl.maxY) + var4.y - var3.y;
            double var29 = ((var24 & 4) == 0 ? this.lllIlIl1IIIlll1IIIlIl.minZ : this.lllIlIl1IIIlll1IIIlIl.maxZ) + var4.z - var3.z;
            double var31 = Math.toDegrees(Math.atan2(-var25, var29));
            double var33 = Math.toDegrees(Math.atan2(-var27, Math.hypot(var25, var29)));
            if (Double.isFinite(var31) && Double.isFinite(var33)) {
               double var35 = MojangApi.II1Il11l111II11IIl.lIll1Il1lll111l11l1I1llllI(var31 - var12);
               double var37 = var33 - var14;
               var16 = Math.min(var16, var35);
               var18 = Math.max(var18, var35);
               var20 = Math.min(var20, var37);
               var22 = Math.max(var22, var37);
            }
         }

         var2[0] = var12;
         var2[1] = var14;
         var2[2] = var16 == Double.MAX_VALUE ? 0.001 : 0.5 * (var18 - var16);
         var2[3] = var20 == Double.MAX_VALUE ? 0.001 : 0.5 * (var22 - var20);
      } else {
         throw new IllegalStateException();
      }
   }

   public Rotation lIIIIl11l111IIIIl1lI1I11I() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      Rotation var1 = GA.I1IIIII1IIlIIllIlI1I1l1l1lIII();
      LivingEntity var2 = Aura.lIII11IlIIIlIIl1llllI11I.l1IlI11ll1l11II11();
      if (GC.player != null && var2 != null && var2.isAlive()) {
         int var3 = GC.player.age;
         if (var3 == this.II11Il1lI1l11I1I && this.lI11IlIIllI111I1lllIlIl1l111 != null) {
            return this.lI11IlIIllI111I1lllIlIl1l111;
         }

         if (this.lll11l1ll11I1I11I1III1l1l111 != Integer.MIN_VALUE && var3 != this.lll11l1ll11I1I11I1III1l1l111 + 1) {
            this.CloudSocial(var2.getId());
         } else if (var2.getId() != this.lll1II1lI1II11IlIlI) {
            this.CloudSocial(var2.getId());
         }

         this.lll11l1ll11I1I11I1III1l1l111 = var3;
         this.lllIlIl1IIIlll1IIIlIl = var2.getBoundingBox();
         Vec3d var4 = this.lllIlIl1IIIlll1IIIlIl.getCenter();
         this.IIlI1l1II1IIIIIl1l = this.l1I11lll1 == null ? Vec3d.ZERO : var4.subtract(this.l1I11lll1);
         this.l1I11lll1 = var4;
         this.lIlIllIIlII1III11I11lll11lIll = GC.player.getEyePos();
         this.lIlIl1IIlIllII11IIIlI = null;
         double[] var5 = new double[]{var1.I1lIlI1lI11I1lIIII(), var1.lIl11l1I1lllI1I1l()};
         int var6 = this.II1lI1lII1I11lIlI.l11llI1Il1lIII1ll1I1I.size();
         double var7 = GC.player.getAttackCooldownProgress(0.0F);
         int[] var9 = this.II1lI1lII1I11lIlI.l1I1IlllIlI(var5, this::predict, this.IlIl11II1I1, var7);
         double var10 = this.I1l11l1I1I11I1I1IIll1Il1.I1lIl111lIllIlllII1l1I1;
         Rotation var12 = var1.IlII1lII1lIIIll((float)(var9[0] * var10), (float)(var9[1] * var10));
         this.II1Il11l111II11IIl(var3, var5, var9, var6);
         this.II1Il11l111II11IIl(var3, var12);
         return var12;
      } else {
         this.reset();
         if (GC.player != null) {
            GC.player.setYaw(var1.I1lIlI1lI11I1lIIII());
            GC.player.setPitch(var1.lIl11l1I1lllI1I1l());
         }

         return var1;
      }
   }

   private void CloudSocial(int var1) {
      this.II1lI1lII1I11lIlI.reset();
      this.lll1II1lI1II11IlIlI = var1;
      this.lll11l1ll11I1I11I1III1l1l111 = Integer.MIN_VALUE;
      this.II11Il1lI1l11I1I = Integer.MIN_VALUE;
      this.lI11IlIIllI111I1lllIlIl1l111 = null;
      this.l1I11lll1 = null;
      this.IIlI1l1II1IIIIIl1l = Vec3d.ZERO;
      this.lIlIl1IIlIllII11IIIlI = null;
   }

   public void reset() {
      this.CloudSocial(Integer.MIN_VALUE);
   }

   private Vec3d[] ConfigManager(int var1) {
      Vec3d[] var2 = new Vec3d[var1];
      Vec3d var3 = this.lIlIllIIlII1III11I11lll11lIll.subtract(GC.player.getEntityPos());

      try {
         SimulatedPlayerInput var4 = SimulatedPlayerInput.II1Il11l111II11IIl(
            SimulatedPlayerInput.II1Il11l111II11IIl.lIIl11l111lIIl1ll(GC.player.input.playerInput)
         );
         Vec3d var19 = this.lllIlIl1IIIlll1IIIlIl.getCenter();

         for (int var6 = 0; var6 < var1; var6++) {
            var4.tick();
            Vec3d var7 = var4.lIl11lIIIlI1lI1llll.add(var3);
            boolean var8 = Double.isFinite(var7.x) && Double.isFinite(var7.y) && Double.isFinite(var7.z);
            if (!var8) {
               var2[var6] = var6 == 0 ? this.lIlIllIIlII1III11I11lll11lIll : var2[var6 - 1];
            } else {
               Vec3d var9 = var19.add(this.IIlI1l1II1IIIIIl1l.multiply(var6 + 1));
               double var10 = var7.x - var9.x;
               double var12 = var7.z - var9.z;
               double var14 = Math.hypot(var10, var12);
               if (var14 < this.lI1IlIIlll11l1IIll().III1l11111lllI && var14 > 1.0E-9) {
                  double var16 = this.lI1IlIIlll11l1IIll().III1l11111lllI / var14;
                  var7 = new Vec3d(var9.x + var10 * var16, var7.y, var9.z + var12 * var16);
                  var4.lIl11lIIIlI1lI1llll = new Vec3d(var7.x - var3.x, var4.lIl11lIIIlI1lI1llll.y, var7.z - var3.z);
               }

               var2[var6] = var7;
            }
         }
      } catch (Throwable var18) {
         for (int var5 = 0; var5 < var1; var5++) {
            var2[var5] = this.lIlIllIIlII1III11I11lll11lIll;
         }
      }

      return var2;
   }

   private MojangApi.l1I1IlllIlI lI1IlIIlll11l1IIll() {
      return this.I1l11l1I1I11I1I1IIll1Il1;
   }

   private void II1Il11l111II11IIl(int var1, double[] var2, int[] var3, int var4) {
      try {
         if (this.I111II1l11 == null) {
            Path var5 = Path.of("hand_v6_log.csv");
            boolean var6 = !Files.exists(var5);
            this.I111II1l11 = Files.newBufferedWriter(var5, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            if (var6) {
               this.I111II1l11
                  .write(
                     "age,cam_yaw,cam_pitch,tgt_yaw1,tgt_pitch1,half_yaw,half_pitch,tgt_yaw4,eye_x,eye_y,eye_z,cen_x,cen_y,cen_z,follow,cp,active_before,active_after,forward,back,left,right,jump,eye4_x,eye4_z,hdist\n"
                  );
            }
         }

         double[] var12 = new double[4];
         this.predict(1, var12);
         double[] var13 = new double[4];
         this.predict(4, var13);
         Vec3d var7 = this.lllIlIl1IIIlll1IIIlIl.getCenter();
         PlayerInput var8 = GC.player.input.playerInput;
         if (this.lIlIl1IIlIllII11IIIlI == null) {
            this.lIlIl1IIlIllII11IIIlI = this.ConfigManager(this.I1l11l1I1I11I1I1IIll1Il1.Il11lI1ll1111IIl1llIIlllI1);
         }

         Vec3d var9 = this.lIlIl1IIlIllII11IIIlI[3];
         this.I111II1l11
            .write(
               var1
                  + ","
                  + var2[0]
                  + ","
                  + var2[1]
                  + ","
                  + var12[0]
                  + ","
                  + var12[1]
                  + ","
                  + var12[2]
                  + ","
                  + var12[3]
                  + ","
                  + var13[0]
                  + ","
                  + this.lIlIllIIlII1III11I11lll11lIll.x
                  + ","
                  + this.lIlIllIIlII1III11I11lll11lIll.y
                  + ","
                  + this.lIlIllIIlII1III11I11lll11lIll.z
                  + ","
                  + var7.x
                  + ","
                  + var7.y
                  + ","
                  + var7.z
                  + ","
                  + var3[0]
                  + ","
                  + var3[1]
                  + ","
                  + var4
                  + ","
                  + this.II1lI1lII1I11lIlI.l11llI1Il1lIII1ll1I1I.size()
                  + ","
                  + (var8.forward() ? 1 : 0)
                  + ","
                  + (var8.backward() ? 1 : 0)
                  + ","
                  + (var8.left() ? 1 : 0)
                  + ","
                  + (var8.right() ? 1 : 0)
                  + ","
                  + (var8.jump() ? 1 : 0)
                  + ","
                  + var9.x
                  + ","
                  + var9.z
                  + ","
                  + Math.hypot(var7.x - this.lIlIllIIlII1III11I11lll11lIll.x, var7.z - this.lIlIllIIlII1III11I11lll11lIll.z)
                  + "\n"
            );
         if (++this.l1Illl1lllllll1l1l1l1IlI11l1 % 40 == 0) {
            this.I111II1l11.flush();
         }
      } catch (Exception var11) {
         if (this.I111II1l11 != null) {
            try {
               this.I111II1l11.close();
            } catch (Exception var10) {
            }
         }

         this.I111II1l11 = null;
      }
   }

   public static String II11lI11l11IIIllIl11l() {
      return "без прогиба:\n" + Illll1l1l1Il(0.0) + "\nпрогиб c = 0.10:\n" + Illll1l1l1Il(0.1);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public boolean lll1I11l1111II111IlIlI1Il() {
      return true;
   }

   private static String Illll1l1l1Il(double var0) {
      MojangApi.l1I1IlllIlI var2 = new MojangApi.l1I1IlllIlI();
      var2.lIlIl1ll1lIll1llIlllIll = true;
      var2.I1l1IIIIl111IIlI = var0;
      MojangApi.II1Il11l111II11IIl var3 = new MojangApi.II1Il11l111II11IIl(var2);
      Random var4 = new Random(0L);
      double[] var5 = new double[]{0.0, 0.0};
      StringBuilder var6 = new StringBuilder();
      StringBuilder var7 = new StringBuilder();
      double[] var8 = new double[]{30.0, -5.0};

      for (int var9 = 0; var9 < 40; var9++) {
         if (var9 == 20) {
            var8[0] = -20.0;
            var8[1] = 10.0;
         }

         MojangApi.IllI1l1l1 var10 = (var1, var2x) -> {
            var2x[0] = var8[0];
            var2x[1] = var8[1];
            var2x[2] = 6.0;
            var2x[3] = 17.0;
         };
         int[] var11 = var3.l1I1IlllIlI(var5, var10, var4, 1.0);
         var5[0] += var11[0] * var2.I1lIl111lIllIlllII1l1I1;
         var5[1] = Math.max(-90.0, Math.min(90.0, var5[1] + var11[1] * var2.I1lIl111lIllIlllII1l1I1));
         var6.append(var9 > 0 ? " " : "").append(var11[0]);
         var7.append(var9 > 0 ? " " : "").append(var11[1]);
      }

      return "yaw:   " + var6 + "\npitch: " + var7;
   }

   private void II1Il11l111II11IIl(int var1, Rotation var2) {
      this.II11Il1lI1l11I1I = var1;
      this.lI11IlIIllI111I1lllIlIl1l111 = var2;
   }

   public static final class II1Il11l111II11IIl {
      final MojangApi.l1I1IlllIlI l1lI1llll1l1Illl;
      final List<double[][]> l11llI1Il1lIII1ll1I1I = new ArrayList<>();
      int llI11lIl111l111Ill1IIlI;
      int II1lI11Il1IlI11l1lI1II1;
      double l11Il1ll1lll1ll1lI;
      double l1Ill1lIl1IIIlI;
      private static final int __avt = 23070;

      static double lIll1Il1lll111l11l1I1llllI(double var0) {
         if (__avt == 23070) {
            double var2 = (var0 + 180.0) % 360.0;
            if (var2 < 0.0) {
               var2 += 360.0;
            }

            return var2 - 180.0;
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public void reset() {
         if (__avt == 23070) {
            this.l11llI1Il1lIII1ll1I1I.clear();
            this.llI11lIl111l111Ill1IIlI = 0;
            this.II1lI11Il1IlI11l1lI1II1 = 0;
            this.l11Il1ll1lll1ll1lI = 0.0;
            this.l1Ill1lIl1IIIlI = 0.0;
         } else {
            throw new IllegalStateException();
         }
      }

      double[] I1I111II1l1l1llI() {
         int var1 = 0;
         double var2 = 0.0;
         double var4 = 0.0;

         for (double[][] var7 : this.l11llI1Il1lIII1ll1I1I) {
            var1 = Math.max(var1, var7[0].length);

            for (double var11 : var7[0]) {
               var2 += var11;
            }

            for (double var16 : var7[1]) {
               var4 += var16;
            }
         }

         return new double[]{var1, var2, var4};
      }

      void II1Il11l111II11IIl(double[] var1, MojangApi.IllI1l1l1 var2, Random var3, double var4) {
         int var6 = (int)this.I1I111II1l1l1llI()[0];
         double[] var7 = this.II1Il11l111II11IIl(var1, var2, Math.max(var6, this.l1lI1llll1l1Illl.lII1IlIIlIlIII1lIlI));
         int var8 = this.II1Il11l111II11IIl(Math.hypot(var7[0], var7[1]), var3, var4);
         var7 = this.II1Il11l111II11IIl(var1, var2, Math.max(var6, var8));
         double var9 = Math.hypot(var7[0], var7[1]);
         if (!(var9 < 1.0E-6)) {
            var8 = this.II1Il11l111II11IIl(var9, var3, var4);
            double var11 = this.II1Il11l111II11IIl(var9, var3);
            double var13 = var11 * var7[0];
            double var15 = var11 * var7[1];
            double var17 = this.I1I111II1l1l1llI()[1];
            if (Math.abs(var17) > 1.0E-9 && Math.signum(var13) == -Math.signum(var17) && Math.abs(var13) > 1.0E-9) {
               double var19 = Math.max(Math.abs(var7[0]) / Math.max(var7[2], 0.001), Math.abs(var7[1]) / Math.max(var7[3], 0.001));
               if (var19 < this.l1lI1llll1l1Illl.llIII1IlIl * this.NbtItemFilter(var4)) {
                  return;
               }
            }

            if (!this.l1lI1llll1l1Illl.lIlIl1ll1lIll1llIlllIll) {
               double var29 = var7[0] / var9;
               double var21 = var7[1] / var9;
               double var23 = var3.nextGaussian() * this.l1lI1llll1l1Illl.lI1lIll1ll111lI * var9;
               double var25 = var3.nextGaussian() * this.l1lI1llll1l1Illl.lIIl11lIl11l1l1lI11I1111I11 * var9;
               var13 += var29 * var23 + -var21 * var25;
               var15 += var21 * var23 + var29 * var25;
            }

            this.l11llI1Il1lIII1ll1I1I.add(this.II1Il11l111II11IIl(var13, var15, var8, var3));
         }
      }

      Vec3d l1I1IlllIlI() {
         return null;
      }

      double II1Il11l111II11IIl(double var1, Random var3) {
         double var4;
         if (var1 >= this.l1lI1llll1l1Illl.Il1lI1l1lIl1lIIl) {
            var4 = this.l1lI1llll1l1Illl.IlI1III1IIl;
         } else if (var1 <= this.l1lI1llll1l1Illl.Il11l11I1lI1IlI1II1IIl1) {
            var4 = this.l1lI1llll1l1Illl.IIIII1II11IIIII11l11IlIIlIllI;
         } else {
            double var6 = (var1 - this.l1lI1llll1l1Illl.Il11l11I1lI1IlI1II1IIl1)
               / (this.l1lI1llll1l1Illl.Il1lI1l1lIl1lIIl - this.l1lI1llll1l1Illl.Il11l11I1lI1IlI1II1IIl1);
            var4 = this.l1lI1llll1l1Illl.IIIII1II11IIIII11l11IlIIlIllI
               + var6 * (this.l1lI1llll1l1Illl.IlI1III1IIl - this.l1lI1llll1l1Illl.IIIII1II11IIIII11l11IlIIlIllI);
         }

         return var4 * (this.l1lI1llll1l1Illl.lIlIl1ll1lIll1llIlllIll ? 1.0 : Math.exp(var3.nextGaussian() * this.l1lI1llll1l1Illl.I1llll1lIlI1Ill1l11l1l1l));
      }

      double NbtItemFilter(double var1) {
         return this.l1lI1llll1l1Illl.l11Il1IllIl1ll1lIl
            + (this.l1lI1llll1l1Illl.I111lI11lI1lIIIlll11l - this.l1lI1llll1l1Illl.l11Il1IllIl1ll1lIl) * this.IlIlII1l1lI1I1l1III1llllI1111(var1);
      }

      double IlIlII1l1lI1I1l1III1llllI1111(double var1) {
         return Math.max(
            0.0,
            Math.min(
               1.0, (var1 - this.l1lI1llll1l1Illl.IllllIl111ll) / Math.max(this.l1lI1llll1l1Illl.lIlIIl11l1III11l - this.l1lI1llll1l1Illl.IllllIl111ll, 1.0E-6)
            )
         );
      }

      public int[] l1I1IlllIlI(double[] var1, MojangApi.IllI1l1l1 var2, Random var3, double var4) {
         var4 = Math.max(0.0, Math.min(1.0, var4));
         if (this.II1lI11Il1IlI11l1lI1II1 >= this.llI11lIl111l111Ill1IIlI
            || this.l1lI1llll1l1Illl.lI11I11I1Il1IlI1IlI1lI && this.l11llI1Il1lIII1ll1I1I.isEmpty()) {
            int var6 = (int)this.I1I111II1l1l1llI()[0];
            double[] var7 = this.II1Il11l111II11IIl(var1, var2, Math.max(var6, this.l1lI1llll1l1Illl.lII1IlIIlIlIII1lIlI));
            double var8 = Math.max(Math.abs(var7[0]) / Math.max(var7[2], 0.001), Math.abs(var7[1]) / Math.max(var7[3], 0.001));
            if (var8 > this.NbtItemFilter(var4)) {
               this.II1Il11l111II11IIl(var1, var2, var3, var4);
            }

            int var10 = this.l1lI1llll1l1Illl.lIlIl1ll1lIll1llIlllIll
               ? (this.l1lI1llll1l1Illl.lII1IlIIlIlIII1lIlI + this.l1lI1llll1l1Illl.II1ll11lIl11IlIll1Il111l11) / 2
               : this.l1lI1llll1l1Illl.lII1IlIIlIlIII1lIlI
                  + var3.nextInt(this.l1lI1llll1l1Illl.II1ll11lIl11IlIll1Il111l11 - this.l1lI1llll1l1Illl.lII1IlIIlIlIII1lIlI + 1);
            this.llI11lIl111l111Ill1IIlI = this.II1lI11Il1IlI11l1lI1II1 + var10;
         }

         this.II1lI11Il1IlI11l1lI1II1++;
         if (this.l11llI1Il1lIII1ll1I1I.isEmpty()) {
            return new int[]{0, 0};
         }

         double var18 = 0.0;
         double var19 = 0.0;
         ArrayList var20 = new ArrayList();

         for (double[][] var12 : this.l11llI1Il1lIII1ll1I1I) {
            var18 += var12[0][0];
            var19 += var12[1][0];
            if (var12[0].length > 1) {
               double[] var13 = new double[var12[0].length - 1];
               double[] var14 = new double[var12[1].length - 1];
               System.arraycopy(var12[0], 1, var13, 0, var13.length);
               System.arraycopy(var12[1], 1, var14, 0, var14.length);
               var20.add(new double[][]{var13, var14});
            }
         }

         this.l11llI1Il1lIII1ll1I1I.clear();
         this.l11llI1Il1lIII1ll1I1I.addAll(var20);
         double var21 = var18 / this.l1lI1llll1l1Illl.I1lIl111lIllIlllII1l1I1 + this.l11Il1ll1lll1ll1lI;
         double var22 = var19 / this.l1lI1llll1l1Illl.I1lIl111lIllIlllII1l1I1 + this.l1Ill1lIl1IIIlI;
         int var15 = (int)(var21 < 0.0 ? Math.ceil(var21) : Math.floor(var21));
         int var16 = (int)(var22 < 0.0 ? Math.ceil(var22) : Math.floor(var22));
         this.l11Il1ll1lll1ll1lI = var21 - var15;
         this.l1Ill1lIl1IIIlI = var22 - var16;
         return new int[]{var15, var16};
      }

      static double[] Il11I1lI1llll1I1111ll(int var0) {
         double[] var1 = new double[var0];
         double var2 = 0.0;

         for (int var4 = 1; var4 <= var0; var4++) {
            double var5 = (double)var4 / var0;
            double var7 = 10.0 * Math.pow(var5, 3.0) - 15.0 * Math.pow(var5, 4.0) + 6.0 * Math.pow(var5, 5.0);
            var1[var4 - 1] = var7 - var2;
            var2 = var7;
         }

         return var1;
      }

      double[][] II1Il11l111II11IIl(double var1, double var3, int var5, Random var6) {
         double[] var7 = Il11I1lI1llll1I1111ll(var5);
         double[] var8 = new double[var5];
         double[] var9 = new double[var5];
         double var10 = Math.hypot(var1, var3);
         double var12 = this.l1lI1llll1l1Illl.lIlIl1ll1lIll1llIlllIll
            ? this.l1lI1llll1l1Illl.I1l1IIIIl111IIlI
            : Math.max(
               -this.l1lI1llll1l1Illl.III1I11l1l1l1,
               Math.min(this.l1lI1llll1l1Illl.III1I11l1l1l1, var6.nextGaussian() * this.l1lI1llll1l1Illl.III1III1l1lIlIl1I1)
            );
         if (!(var10 < 1.0E-9) && var12 != 0.0) {
            double var27 = -var3 / var10;
            double var16 = var1 / var10;
            double var18 = 0.0;
            double var20 = 0.0;

            for (int var22 = 0; var22 < var5; var22++) {
               var18 += var7[var22];
               double var23 = 4.0 * var18 * (1.0 - var18);
               double var25 = var10 * (var23 - var20);
               var20 = var23;
               var8[var22] = var1 * var7[var22] + var12 * var25 * var27;
               var9[var22] = var3 * var7[var22] + var12 * var25 * var16;
            }

            return new double[][]{var8, var9};
         } else {
            for (int var14 = 0; var14 < var5; var14++) {
               var8[var14] = var1 * var7[var14];
               var9[var14] = var3 * var7[var14];
            }

            return new double[][]{var8, var9};
         }
      }

      public II1Il11l111II11IIl(MojangApi.l1I1IlllIlI var1) {
         this.l1lI1llll1l1Illl = var1;
      }

      double[] II1Il11l111II11IIl(double[] var1, MojangApi.IllI1l1l1 var2, int var3) {
         double[] var4 = this.I1I111II1l1l1llI();
         double[] var5 = new double[4];
         var2.predict(var3, var5);
         double var6 = lIll1Il1lll111l11l1I1llllI(var5[0] - (var1[0] + var4[1]));
         if (Math.abs(var6) > this.l1lI1llll1l1Illl.ll1II1II111l11lI) {
            double[] var8 = new double[4];
            var2.predict(Math.max(var3 - 1, 0), var8);
            double var9 = lIll1Il1lll111l11l1I1llllI(var5[0] - var8[0]);
            if (Math.abs(var9) > this.l1lI1llll1l1Illl.lI1lI11lI1l1111 && Math.signum(var9) != Math.signum(var6)) {
               var6 -= 360.0 * Math.signum(var6);
            }
         }

         return new double[]{var6, var5[1] - (var1[1] + var4[2]), var5[2], var5[3]};
      }

      int II1Il11l111II11IIl(double var1, Random var3, double var4) {
         double var6 = this.IlIlII1l1lI1I1l1III1llllI1111(var4);
         double var8 = this.l1lI1llll1l1Illl.IlIIIll1ll
            * Math.pow(Math.max(var1, 0.5), this.l1lI1llll1l1Illl.lII1IlI11I1111IlI1llIlIllIlIl)
            * (this.l1lI1llll1l1Illl.llIIlIlIIl1l1Il1l1I1lll - (this.l1lI1llll1l1Illl.llIIlIlIIl1l1Il1l1I1lll - this.l1lI1llll1l1Illl.II1I111II) * var6);
         double var10 = this.l1lI1llll1l1Illl.lIlIl1ll1lIll1llIlllIll ? 1.0 : Math.exp(var3.nextGaussian() * this.l1lI1llll1l1Illl.lI1IlIl11lIl1111l);
         long var12 = Math.max(Math.round(Math.rint(var8 * var10)), (long)Math.ceil(var1 / this.l1lI1llll1l1Illl.Il1lIIlI1llI1l1));
         return (int)Math.max(this.l1lI1llll1l1Illl.l1IllI1l1lI1l1lII1, Math.min(this.l1lI1llll1l1Illl.Il11lI1ll1111IIl1llIIlllI1, var12));
      }
   }

   public interface IllI1l1l1 {
      void predict(int var1, double[] var2);
   }

   public static final class l1I1IlllIlI {
      public double I1lIl111lIllIlllII1l1I1 = 0.15190947;
      public double IlIIIll1ll = 1.66;
      public double lII1IlI11I1111IlI1llIlIllIlIl = 0.32;
      public double lI1IlIl11lIl1111l = 0.25;
      public int l1IllI1l1lI1l1lII1 = 2;
      public int Il11lI1ll1111IIl1llIIlllI1 = 14;
      public double Il1lIIlI1llI1l1 = 35.0;
      public double III1l11111lllI = 0.6;
      public double III1III1l1lIlIl1I1 = 0.065;
      public double III1I11l1l1l1 = 0.3;
      public double I1l1IIIIl111IIlI = 0.0;
      public double IlI1III1IIl = 0.95;
      public double IIIII1II11IIIII11l11IlIIlIllI = 0.7;
      public double Il11l11I1lI1IlI1II1IIl1 = 30.0;
      public double Il1lI1l1lIl1lIIl = 60.0;
      public double I1llll1lIlI1Ill1l11l1l1l = 0.12;
      public double lI1lIll1ll111lI = 0.05;
      public double lIIl11lIl11l1l1lI11I1111I11 = 0.05;
      public int lII1IlIIlIlIII1lIlI = 2;
      public int II1ll11lIl11IlIll1Il111l11 = 4;
      public double I111lI11lI1lIIIlll11l = 0.05;
      public boolean lI11I11I1Il1IlI1IlI1lI = true;
      public double ll1II1II111l11lI = 90.0;
      public double lI1lI11lI1l1111 = 3.0;
      public double llIII1IlIl = 2.0;
      public double l11Il1IllIl1ll1lIl = 0.9;
      public double llIIlIlIIl1l1Il1l1I1lll = 1.2;
      public double II1I111II = 0.75;
      public double IllllIl111ll = 0.25;
      public double lIlIIl11l1III11l = 0.55;
      public boolean lIlIl1ll1lIll1llIlllIll = false;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      MojangApi.l1I1IlllIlI ll1Il1lIIlIII1l1Il1I11l1() {
         if (__avt == 23070) {
            MojangApi.l1I1IlllIlI var1 = new MojangApi.l1I1IlllIlI();
            var1.I1lIl111lIllIlllII1l1I1 = this.I1lIl111lIllIlllII1l1I1;
            var1.IlIIIll1ll = this.IlIIIll1ll;
            var1.lII1IlI11I1111IlI1llIlIllIlIl = this.lII1IlI11I1111IlI1llIlIllIlIl;
            var1.lI1IlIl11lIl1111l = this.lI1IlIl11lIl1111l;
            var1.l1IllI1l1lI1l1lII1 = this.l1IllI1l1lI1l1lII1;
            var1.Il11lI1ll1111IIl1llIIlllI1 = this.Il11lI1ll1111IIl1llIIlllI1;
            var1.IlI1III1IIl = this.IlI1III1IIl;
            var1.IIIII1II11IIIII11l11IlIIlIllI = this.IIIII1II11IIIII11l11IlIIlIllI;
            var1.Il11l11I1lI1IlI1II1IIl1 = this.Il11l11I1lI1IlI1II1IIl1;
            var1.Il1lI1l1lIl1lIIl = this.Il1lI1l1lIl1lIIl;
            var1.I1llll1lIlI1Ill1l11l1l1l = this.I1llll1lIlI1Ill1l11l1l1l;
            var1.lI1lIll1ll111lI = this.lI1lIll1ll111lI;
            var1.lIIl11lIl11l1l1lI11I1111I11 = this.lIIl11lIl11l1l1lI11I1111I11;
            var1.lII1IlIIlIlIII1lIlI = this.lII1IlIIlIlIII1lIlI;
            var1.II1ll11lIl11IlIll1Il111l11 = this.II1ll11lIl11IlIll1Il111l11;
            var1.I111lI11lI1lIIIlll11l = this.I111lI11lI1lIIIlll11l;
            var1.lI11I11I1Il1IlI1IlI1lI = this.lI11I11I1Il1IlI1IlI1lI;
            var1.lIlIl1ll1lIll1llIlllIll = this.lIlIl1ll1lIll1llIlllIll;
            var1.ll1II1II111l11lI = this.ll1II1II111l11lI;
            var1.lI1lI11lI1l1111 = this.lI1lI11lI1l1111;
            var1.llIII1IlIl = this.llIII1IlIl;
            var1.Il1lIIlI1llI1l1 = this.Il1lIIlI1llI1l1;
            var1.III1l11111lllI = this.III1l11111lllI;
            var1.l11Il1IllIl1ll1lIl = this.l11Il1IllIl1ll1lIl;
            var1.llIIlIlIIl1l1Il1l1I1lll = this.llIIlIlIIl1l1Il1l1I1lll;
            var1.II1I111II = this.II1I111II;
            var1.IllllIl111ll = this.IllllIl111ll;
            var1.lIlIIl11l1III11l = this.lIlIIl11l1III11l;
            var1.III1III1l1lIlIl1I1 = this.III1III1l1lIlIl1I1;
            var1.III1I11l1l1l1 = this.III1I11l1l1l1;
            var1.I1l1IIIIl111IIlI = this.I1l1IIIIl111IIlI;
            return var1;
         } else {
            throw new IllegalStateException();
         }
      }
   }
}
