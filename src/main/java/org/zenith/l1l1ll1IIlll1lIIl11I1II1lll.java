package org.zenith;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public class l1l1ll1IIlll1lIIl11I1II1lll extends l11I11lIII1I1 {
   private static final MinecraftClient IR = MinecraftClient.getInstance();
   private static final int IS = 10;
   private final Vec3d IT;
   private float IU = 1.0F;
   private static final int __avt = __aetherealVaultGate();

   @Override
   public float getAlpha() {
      if (__avt == 23070) {
         return this.IlllIl1IIII(1.0F);
      } else {
         throw new IllegalStateException();
      }
   }

   public void II1Il11l111II11IIl(Vec3d var1, boolean var2, float var3) {
      if (__avt == 23070) {
         this.IV = this.l11lll1lllI1l1I;
         this.I1IIIlll11l1llIl1ll(var1);
         if (this.l11lll1lllI1l1I > 0) {
            this.IlIl11IIlIl = this.lIl11lIIIlI1lI1llll;
            Vec3d var4 = this.lIlI1Il11.multiply(var3);
            if (IR.world != null) {
               int var5 = -1;
               Vec3d var6 = this.lIl11lIIIlI1lI1llll;

               for (int var7 = 1; var7 <= 10; var7++) {
                  var6 = var6.add(var4);
                  if (!IR.world.getBlockState(BlockPos.ofFloored(var6)).isAir()) {
                     var5 = var7;
                     break;
                  }
               }

               if (var5 > 0) {
                  float var9 = var5 / 10.0F;
                  this.IU = var9 * var9;
                  if (var5 <= 1) {
                     this.l11lll1lllI1l1I = 0;
                     return;
                  }
               } else {
                  this.IU = Math.min(this.IU + 0.1F, 1.0F);
               }
            }

            this.lIl11lIIIlI1lI1llll = this.lIl11lIIIlI1lI1llll.add(var4);
            if (var2) {
               this.lIlI1Il11 = this.lIlI1Il11.multiply(0.9);
               this.lIlI1Il11 = new Vec3d(this.lIlI1Il11.x * 0.85, this.lIlI1Il11.y - 0.008, this.lIlI1Il11.z * 0.85);
               if (this.lIlI1Il11.y < -0.5) {
                  this.lIlI1Il11 = new Vec3d(this.lIlI1Il11.x, -0.5, this.lIlI1Il11.z);
               }

               if (this.lIl11lIIIlI1lI1llll.y <= IR.world.getBottomY()) {
                  this.l11lll1lllI1l1I = 0;
               }
            } else {
               float var8 = 1.0F - (float)this.l11lll1lllI1l1I / this.IW;
               if (var8 < 0.7F) {
                  this.lIlI1Il11 = this.lIlI1Il11.multiply(0.995);
               } else {
                  this.lIlI1Il11 = this.lIlI1Il11.multiply(0.92);
               }

               if (this.lIl11lIIIlI1lI1llll.y <= IR.world.getBottomY() || this.lIl11lIIIlI1lI1llll.y > 320.0) {
                  this.l11lll1lllI1l1I = 0;
               }
            }

            this.I11lllIlI();
         }
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public float IlllIl1IIII(float var1) {
      float var2 = this.I1llIIIll1Il1l1lIlII1lIIl(var1);
      float var3;
      if (var2 < 0.1F) {
         var3 = var2 / 0.1F;
      } else if (var2 > 0.7F) {
         var3 = 1.0F - (var2 - 0.7F) / 0.3F;
      } else {
         var3 = 1.0F;
      }

      return var3 * this.IU;
   }

   public l1l1ll1IIlll1lIIl11I1II1lll(Vec3d var1, Vec3d var2, int var3, float var4, Color var5, String var6, float var7, float var8) {
      super(var1, var2, var3, var4, var5, var6, var7, var8);
      ThreadLocalRandom var9 = ThreadLocalRandom.current();
      double var10 = Math.toRadians(var9.nextDouble() * 80.0);
      double var12 = var9.nextDouble() * Math.PI * 2.0;
      double var14 = Math.sin(var10);
      double var16 = -Math.cos(var10);
      this.IT = new Vec3d(Math.cos(var12) * var14, var16, Math.sin(var12) * var14).normalize();
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
