package org.zenith;

import java.util.ArrayList;
import java.util.List;
import lombok.Generated;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public class IlIl1II1ll11 implements l1lIlI11ll11l111 {
   private Vec3d lIl11lIIIlI1lI1llll;
   private Vec3d IlIl11IIlIl;
   private Vec3d lIlI1Il11;
   private Vec3d Ja;
   private int l11lll1lllI1l1I;
   private int IV;
   private final int Jb;
   private final float size;
   private Color IIIl1llll1l11I11lI1lII1IIIII;
   private final List<IlIl1II1ll11.II1Il11l111II11IIl> Jd = new ArrayList<>();
   private static final int Je = 15;
   private int Jf = -1;
   private float IU = 1.0F;
   private static final int __avt = 23070;

   @Generated
   public int ll11IIlI1Il1IIll1llIIlIlIlI1l() {
      return this.Jf;
   }

   @Generated
   public float I1l1I111l1l1IIIllII1lll111() {
      return this.IU;
   }

   @Override
   public float l1llIl1I11ll11l() {
      if (__avt == 23070) {
         return 0.0F;
      } else {
         throw new IllegalStateException();
      }
   }

   public void IlllIlII1l1III1lIIlII1I1l() {
      this.l11lll1lllI1l1I = this.Jb;
   }

   @Generated
   public Vec3d I1l1IIIlllII() {
      return this.lIlI1Il11;
   }

   @Generated
   @Override
   public Vec3d IlI11lIlIII1I1II() {
      return this.IlIl11IIlIl;
   }

   @Override
   public String I1llI1I1lI1I111l11lI1l() {
      if (__avt == 23070) {
         return "particle.texture.firefly";
      } else {
         throw new IllegalStateException();
      }
   }

   public void NbtItemFilter(Vec3d var1, Vec3d var2) {
      this.IlIl11IIlIl = this.lIl11lIIIlI1lI1llll;
      this.lIl11lIIIlI1lI1llll = var1;
      this.lIlI1Il11 = var2;
      this.Ja = var2;
      this.Jd.add(new IlIl1II1ll11.II1Il11l111II11IIl(this.IlIl11IIlIl, this.lIl11lIIIlI1lI1llll, this.IIIl1llll1l11I11lI1lII1IIIII));
      this.Jd.removeIf(var0 -> {
         var0.update();
         return var0.ll11I11l11I1IlllI1I1();
      });
   }

   @Override
   public float IlllIl1IIII(float var1) {
      float var2 = this.IV + (this.l11lll1lllI1l1I - this.IV) * var1;
      float var3 = var2 / this.Jb;
      return var3 * this.IU;
   }

   public Vec3d I1l1I111l1l1IIIllII1lll111_R1() {
      return null;
   }

   public void EmoteManager(Vec3d var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      this.IV = this.l11lll1lllI1l1I;
      double var3 = this.lIl11lIIIlI1lI1llll.distanceTo(var1);
      this.l11lll1lllI1l1I -= var3 > 64.0 ? 8 : 1;
      if (this.l11lll1lllI1l1I > 0) {
         Vec3d var5 = this.lIl11lIIIlI1lI1llll;
         this.IlIl11IIlIl = this.lIl11lIIIlI1lI1llll;
         float var6 = 1.0F - (float)this.l11lll1lllI1l1I / this.Jb;
         if (var6 < 0.35F) {
            float var7 = 1.0F - (float)Math.pow(1.0F - var6 / 0.35F, 3.0);
            this.lIlI1Il11 = this.Ja.multiply(var7);
         } else if (var6 > 0.6F) {
            float var9 = 1.0F - (float)Math.pow((var6 - 0.6F) / 0.4F, 3.0);
            this.lIlI1Il11 = this.lIlI1Il11.multiply(0.92 + 0.08 * var9);
         } else {
            this.lIlI1Il11 = this.lIlI1Il11.multiply(0.998);
         }

         if (var2.world != null) {
            this.Jf = -1;
            Vec3d var10 = this.lIl11lIIIlI1lI1llll;

            for (int var8 = 1; var8 <= 15; var8++) {
               var10 = var10.add(this.lIlI1Il11);
               if (!var2.world.getBlockState(BlockPos.ofFloored(var10)).isAir()) {
                  this.Jf = var8;
                  break;
               }
            }

            if (this.Jf > 0) {
               this.IU = this.Jf / 15.0F;
               this.IU = this.IU * this.IU;
               if (this.Jf <= 1) {
                  this.l11lll1lllI1l1I = 0;
                  return;
               }
            } else {
               this.IU = Math.min(this.IU + 0.1F, 1.0F);
            }
         }

         this.lIl11lIIIlI1lI1llll = this.lIl11lIIIlI1lI1llll.add(this.lIlI1Il11);
         this.Jd.add(new IlIl1II1ll11.II1Il11l111II11IIl(var5, this.lIl11lIIIlI1lI1llll, this.IIIl1llll1l11I11lI1lII1IIIII));
         this.Jd.removeIf(var0 -> {
            var0.update();
            return var0.ll11I11l11I1IlllI1I1();
         });
      }
   }

   @Override
   public boolean ll11I11l11I1IlllI1I1() {
      return this.l11lll1lllI1l1I <= 0;
   }

   @Override
   public float getAlpha() {
      return this.IlllIl1IIII(1.0F);
   }

   public IlIl1II1ll11(Vec3d var1, Vec3d var2, int var3, float var4, Color var5) {
      this.lIl11lIIIlI1lI1llll = var1;
      this.IlIl11IIlIl = var1;
      this.lIlI1Il11 = Vec3d.ZERO;
      this.Ja = var2;
      this.l11lll1lllI1l1I = var3;
      this.IV = var3;
      this.Jb = var3;
      this.size = var4;
      this.IIIl1llll1l11I11lI1lII1IIIII = var5;
   }

   @Generated
   public int IllII1IllIllIlIlI1() {
      return this.l11lll1lllI1l1I;
   }

   @Generated
   public Vec3d IIllllIl1l1l11lI1II1I1() {
      return this.Ja;
   }

   @Generated
   public void I1I1lI1Illl1I1Il(Vec3d var1) {
      this.lIlI1Il11 = var1;
   }

   public void lIIllII111II() {
      this.l11lll1lllI1l1I = this.Jb / 2;
   }

   @Generated
   @Override
   public Color lI11lIl11Il11111llll() {
      return this.IIIl1llll1l11I11lI1lII1IIIII;
   }

   @Generated
   @Override
   public Vec3d l111Illlll11I1IIIl() {
      return this.lIl11lIIIlI1lI1llll;
   }

   @Generated
   public int ll111l1III1() {
      return this.Jb;
   }

   @Generated
   @Override
   public float getSize() {
      return this.size;
   }

   @Generated
   public void IllI1l1l1(Color var1) {
      this.IIIl1llll1l11I11lI1lII1IIIII = var1;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Generated
   public int l1I1lIlIlIl1lI() {
      return this.IV;
   }

   @Generated
   public List<IlIl1II1ll11.II1Il11l111II11IIl> l1lIlllII111lIIII11() {
      return this.Jd;
   }

   public static class II1Il11l111II11IIl {
      private final Vec3d Jg;
      private final Vec3d Jh;
      private final Color Ji;
      private int l11lll1lllI1l1I;
      private static final int Jj = 20;
      private static final int __avt = 23070;

      @Generated
      public int IllII1IllIllIlIlI1() {
         return this.l11lll1lllI1l1I;
      }

      public void update() {
         if (__avt == 23070) {
            this.l11lll1lllI1l1I--;
         } else {
            throw new IllegalStateException();
         }
      }

      @Generated
      public Vec3d IlIl1lI11l11lI() {
         return this.Jg;
      }

      public boolean ll11I11l11I1IlllI1I1() {
         if (__avt == 23070) {
            return this.l11lll1lllI1l1I <= 0;
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public float getAlpha() {
         return this.l11lll1lllI1l1I / 20.0F;
      }

      @Generated
      public Vec3d lIlllI111I1II1IIll1II1() {
         return this.Jh;
      }

      public II1Il11l111II11IIl(Vec3d var1, Vec3d var2, Color var3) {
         this.Jg = var1;
         this.Jh = var2;
         this.Ji = var3;
         this.l11lll1lllI1l1I = 20;
      }

      @Generated
      public Color lI11lIl11Il11111llll() {
         return this.Ji;
      }
   }
}
