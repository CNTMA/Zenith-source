package org.zenith;

import java.lang.runtime.ObjectMethods;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class I11llII1IlIll1lllllII1IlI {
   private static final int acN = 192;
   private static final double acO = 0.62;
   private static final double acP = 0.13;
   private static final double acQ = 0.012;
   private static final double acR = 0.006;
   private static final float acS = 0.03F;
   private static final int acT = 14;
   private static final float acU = 3.5F;
   private static final float acV = 0.55F;
   private static final float acW = 0.014F;
   private static final Identifier acX = org.zenith.II1Il11l111II11IIl.II1Il11l111II11IIl("visuals/weather/print.png");
   private static final Identifier acY = org.zenith.II1Il11l111II11IIl.II1Il11l111II11IIl("visuals/weather/flake.png");
   private static final long acZ = 420L;
   private static final double ada = 0.105;
   private static final double adb = 0.165;
   private final ArrayDeque<I11llII1IlIll1lllllII1IlI.II1Il11l111II11IIl> adc = new ArrayDeque<>();
   private final Map<UUID, I11llII1IlIll1lllllII1IlI.l1I1IlllIlI> add = new HashMap<>();
   private static final int __avt = __aetherealVaultGate();

   private static float I1IIIIl1lIIlI1Il1lIl1lIII1lI(float var0) {
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   private static boolean II1Il11l111II11IIl(World var0, II1IIll1IlI1llII1lIlI1I1 var1, double var2, double var4, double var6) {
      return var1 != null ? var1.l1I1lI1I11(var2, var4, var6) : var0.isSkyVisible(BlockPos.ofFloored(var2, var4 + 0.2, var6));
   }

   public void II1Il11l111II11IIl(
      World var1, Iterable<? extends PlayerEntity> var2, l1111IIIII1l var3, long var4, II1IIll1IlI1llII1lIlI1I1 var6, double var7, double var9
   ) {
      if (__avt == 23070) {
         if (var3.ajB > 0 && var1 != null) {
            for (PlayerEntity var12 : var2) {
               if (!var12.isSpectator() && var12.isOnGround()) {
                  double var13 = var12.getX();
                  double var15 = var12.getZ();
                  double var17 = var12.getY();
                  double var19 = var13 - var7;
                  double var21 = var15 - var9;
                  if (!(var19 * var19 + var21 * var21 > 400.0)) {
                     UUID var23 = var12.getUuid();
                     I11llII1IlIll1lllllII1IlI.l1I1IlllIlI var24 = this.add.get(var23);
                     if (var24 == null) {
                        var24 = new I11llII1IlIll1lllllII1IlI.l1I1IlllIlI();
                        var24.I1IIl1l1I = var13;
                        var24.lIlIlI1l11lI1ll1lIll1I = var15;
                        this.add.put(var23, var24);
                     }

                     var24.lll11llll1l = var4;
                     double var25 = var13 - var24.I1IIl1l1I;
                     double var27 = var15 - var24.lIlIlI1l11lI1ll1lIll1I;
                     if (!(var25 * var25 + var27 * var27 < 0.3844)) {
                        var24.I1IIl1l1I = var13;
                        var24.lIlIlI1l11lI1ll1lIll1I = var15;
                        var24.left = !var24.left;
                        float var29 = (float)Math.toDegrees(Math.atan2(-var25, var27));
                        double var30 = Math.toRadians(var29);
                        double var32 = Math.cos(var30);
                        double var34 = Math.sin(var30);
                        double var36 = var24.left ? -0.13 : 0.13;
                        double var38 = var13 + var32 * var36;
                        double var40 = var15 + var34 * var36;
                        if (II1Il11l111II11IIl(var1, var38, var17, var40) && II1Il11l111II11IIl(var1, var6, var38, var17, var40)) {
                           this.II1Il11l111II11IIl(new I11llII1IlIll1lllllII1IlI.II1Il11l111II11IIl(var38, var17 + 0.012, var40, var29, var24.left, var4));
                        }
                     }
                  }
               }
            }

            Iterator var42 = this.add.values().iterator();

            while (var42.hasNext()) {
               if (var4 - ((I11llII1IlIll1lllllII1IlI.l1I1IlllIlI)var42.next()).lll11llll1l > 30000L) {
                  var42.remove();
               }
            }

            this.II1Il11l111II11IIl(var3, var4);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static void II1Il11l111II11IIl(JumpCircleRenderer var0, double var1, double var3, double var5, double var7, double var9, double var11, int var13) {
      var0.II1Il11l111II11IIl(var1, var3, var5, var7, var9, 0.105 * var11, 0.165 * var11, 0.0F, 0.0F, 1.0F, 1.0F, var13);
   }

   private static boolean II1Il11l111II11IIl(World var0, double var1, double var3, double var5) {
      if (__avt == 23070) {
         BlockPos var7 = BlockPos.ofFloored(var1, var3 - 0.1, var5);
         if (!var0.isChunkLoaded(var7.getX() >> 4, var7.getZ() >> 4)) {
            return false;
         }

         BlockState var8 = var0.getBlockState(var7);
         return !var8.isAir() && var8.isFullCube(var0, var7) && var8.getFluidState().isEmpty();
      } else {
         throw new IllegalStateException();
      }
   }

   private static void II1Il11l111II11IIl(JumpCircleRenderer var0, I11llII1IlIll1lllllII1IlI.II1Il11l111II11IIl var1, float var2, float var3, float var4) {
      float var5 = (1.0F - var2) * (1.0F - var2);
      int var6 = ConfigManager(-591105, (int)(150.0F * var5 * Math.clamp(var3, 0.0F, 1.0F)));
      if (var6 >>> 24 != 0) {
         long var7 = Double.doubleToLongBits(var1.ll1I1I1Il1l111l1I11Ill11I11l1()) ^ Long.rotateLeft(var1.lIll11I1lllIl(), 17);

         for (int var9 = 0; var9 < 5; var9++) {
            float var10 = 0.05F + 0.16F * JumpCircleRenderer.II1Il11l111II11IIl(var7, var9, 0);
            double var11 = JumpCircleRenderer.II1Il11l111II11IIl(var7, var9, 1) * Math.PI * 2.0;
            double var13 = var1.ll1I1I1Il1l111l1I11Ill11I11l1() + Math.cos(var11) * var10 * (0.4 + var2);
            double var15 = var1.l11I1l1l11l111IIl1() + Math.sin(var11) * var10 * (0.4 + var2);
            double var17 = 0.2 * (0.5 + 0.5 * JumpCircleRenderer.II1Il11l111II11IIl(var7, var9, 2));
            double var19 = var1.ll1II11l1lI1llI() + var4 + var17 * (var2 * 2.2 - var2 * var2 * 2.4);
            float var21 = 0.035F + 0.03F * JumpCircleRenderer.II1Il11l111II11IIl(var7, var9, 3);
            var0.II1Il11l111II11IIl(var13, var19, var15, 0.0, 1.0, 0.0, var21, var21, 0.5F, 0.5F, 1.0F, 1.0F, var6);
         }
      }
   }

   private void II1Il11l111II11IIl(I11llII1IlIll1lllllII1IlI.II1Il11l111II11IIl var1) {
      if (this.adc.size() >= 192) {
         this.adc.pollFirst();
      }

      this.adc.addLast(var1);
   }

   private static int ConfigManager(int var0, int var1) {
      return Math.clamp(var1, 0, 255) << 24 | var0 & 16777215;
   }

   private void II1Il11l111II11IIl(l1111IIIII1l var1, long var2) {
      Iterator var4 = this.adc.iterator();

      while (var4.hasNext() && var2 - ((I11llII1IlIll1lllllII1IlI.II1Il11l111II11IIl)var4.next()).lIll11I1lllIl() > var1.ajB) {
         var4.remove();
      }
   }

   public void II1Il11l111II11IIl(JumpCircleRenderer var1, l1111IIIII1l var2, float var3, long var4, double var6, double var8, double var10) {
      if (var2.ajB > 0 && !this.adc.isEmpty()) {
         var1.MojangApi(acX);
         boolean var12 = false;

         for (I11llII1IlIll1lllllII1IlI.II1Il11l111II11IIl var14 : this.adc) {
            float var15 = (float)(var4 - var14.lIll11I1lllIl()) / var2.ajB;
            if (!(var15 >= 1.0F)) {
               double var16 = var14.ll1I1I1Il1l111l1I11Ill11I11l1() - var6;
               double var18 = var14.l11I1l1l11l111IIl1() - var10;
               double var20 = Math.sqrt(var16 * var16 + var18 * var18);
               if (!(var20 > 14.0)
                  && !(Math.abs(var14.ll1II11l1lI1llI() - var8) > 12.0)
                  && (!(var20 > 3.0) || !(var16 * var1.l1ll1ll1l11lI() + var18 * var1.ll1Il1l11Il1IIllll1l11IIlII() < -0.25 * var20))) {
                  float var22 = (float)Math.min(1.0, (14.0 - var20) / 3.5);
                  double var23 = 0.0;
                  if (var2.ajz) {
                     float var25 = lI11l1IIl1II11l11lI11.CloudSocial(var14.ll1I1I1Il1l111l1I11Ill11I11l1(), var14.l11I1l1l11l111IIl1());
                     if (var25 <= 0.03F) {
                        continue;
                     }

                     var23 = var25 + 0.006;
                  }

                  II1Il11l111II11IIl(
                     var1,
                     var2,
                     var14.ll1I1I1Il1l111l1I11Ill11I11l1(),
                     var14.ll1II11l1lI1llI() + var23,
                     var14.l11I1l1l11l111IIl1(),
                     var14.Il1II1lIlll11II1111II1() + (var14.I1IlII1lI1I1lIl1I() ? -8.0F : 8.0F),
                     var3 * l1lI1l1111II111I11l(var15) * var22,
                     var15
                  );
                  var12 |= var2.ajz && var4 - var14.lIll11I1lllIl() < 420L;
               }
            }
         }

         if (var12) {
            var1.MojangApi(acY);

            for (I11llII1IlIll1lllllII1IlI.II1Il11l111II11IIl var27 : this.adc) {
               long var28 = var4 - var27.lIll11I1lllIl();
               if (var28 < 420L) {
                  float var17 = lI11l1IIl1II11l11lI11.CloudSocial(var27.ll1I1I1Il1l111l1I11Ill11I11l1(), var27.l11I1l1l11l111IIl1());
                  if (var17 > 0.03F) {
                     II1Il11l111II11IIl(var1, var27, (float)var28 / 420.0F, var3, var17);
                  }
               }
            }
         }
      }
   }

   private static void II1Il11l111II11IIl(
      JumpCircleRenderer var0, l1111IIIII1l var1, double var2, double var4, double var6, float var8, float var9, float var10
   ) {
      if (!(var9 <= 0.01F)) {
         double var11 = Math.toRadians(var8);
         double var13 = -Math.sin(var11);
         double var15 = Math.cos(var11);
         int var17 = ConfigManager(var1.ajA, (int)((var1.ajA >>> 24 & 0xFF) * Math.clamp(var9, 0.0F, 1.0F)));
         if (var1.ajz) {
            float var18 = Math.clamp(1.0F - var10 * 1.8F, 0.0F, 1.0F) * var9;
            if (var18 > 0.02F) {
               II1Il11l111II11IIl(var0, var2, var4, var6, var13, var15, 1.22, ConfigManager(-722689, (int)(70.0F * var18)));
            }

            II1Il11l111II11IIl(var0, var2, var4 + 0.001, var6, var13, var15, 1.0 - 0.35 * var10, var17);
         } else {
            II1Il11l111II11IIl(var0, var2, var4, var6, var13, var15, 1.0, var17);
         }
      }
   }

   public void clear() {
      this.adc.clear();
      this.add.clear();
   }

   private static float l1lI1l1111II111I11l(float var0) {
      float var1 = I1IIIIl1lIIlI1Il1lIl1lIII1lI(Math.clamp(var0 / 0.014F, 0.0F, 1.0F));
      if (var0 <= 0.55F) {
         return var1;
      }

      float var2 = (var0 - 0.55F) / 0.45F;
      return var1 * (1.0F - I1IIIIl1lIIlI1Il1lIl1lIII1lI(Math.clamp(var2, 0.0F, 1.0F)));
   }

   public static final class II1Il11l111II11IIl {
      private final double ade;
      private final double adf;
      private final double adg;
      private final float adh;
      private final boolean adi;
      private final long adj;
      private static final int __avt = 23070;

      private II1Il11l111II11IIl(double var1, double var3, double var5, float var7, boolean var8, long var9) {
         this.ade = var1;
         this.adf = var3;
         this.adg = var5;
         this.adh = var7;
         this.adi = var8;
         this.adj = var9;
      }

      public boolean I1IlII1lI1I1lIl1I() {
         return this.adi;
      }

      public double ll1I1I1Il1l111l1I11Ill11I11l1() {
         return this.ade;
      }

      public float Il1II1lIlll11II1111II1() {
         return this.adh;
      }

      public long lIll11I1lllIl() {
         return this.adj;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.ade, this.adf, this.adg, this.adh, this.adi, this.adj);
      }

      public double ll1II11l1lI1llI() {
         return this.adf;
      }

      public double l11I1l1l11l111IIl1() {
         return this.adg;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "x=" + this.ade + ", " + "y=" + this.adf + ", " + "z=" + this.adg + ", " + "yaw=" + this.adh + ", " + "left=" + this.adi + ", " + "spawn=" + this.adj + "]";
      }
   }

   public static final class l1I1IlllIlI {
      private double I1IIl1l1I;
      private double lIlIlI1l11lI1ll1lIll1I;
      private boolean left;
      private long lll11llll1l;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }
}
