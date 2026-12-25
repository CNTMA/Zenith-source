package org.zenith;

import lombok.Generated;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public class l1I11IIIl11lIIllI1II1lI1I1 implements l1lIlI11ll11l111 {
   private Vec3d lIl11lIIIlI1lI1llll;
   private Vec3d IlIl11IIlIl;
   private Vec3d lIlI1Il11;
   private int Kb;
   private int Kc;
   private int Kd;
   private final int Ke;
   private final float size;
   private final Color Kg;
   private final String Kh;
   private float llIIIII11I1;
   private final float Ki;
   private boolean IIIlIIllI1I1lI111I11lIl1lIIl;
   private static final MinecraftClient Kj = MinecraftClient.getInstance();
   private static final int __avt = __aetherealVaultGate();

   @Generated
   public boolean IIlIl11l1IIII1Illll1l1() {
      return this.IIIlIIllI1I1lI111I11lIl1lIIl;
   }

   @Generated
   @Override
   public Color lI11lIl11Il11111llll() {
      return this.Kg;
   }

   @Generated
   public void IllI1l1l1(Vec3d var1) {
      this.lIl11lIIIlI1lI1llll = var1;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Generated
   public int IIl1lII1I1lI11l1lIllIll() {
      return this.Kd;
   }

   @Generated
   @Override
   public Vec3d IlI11lIlIII1I1II() {
      return this.IlIl11IIlIl;
   }

   @Generated
   @Override
   public Vec3d l111Illlll11I1IIIl() {
      return this.lIl11lIIIlI1lI1llll;
   }

   @Override
   public float getAlpha() {
      return this.IlllIl1IIII(1.0F);
   }

   @Generated
   public int IlIIIl1111lI1lIl1l1Il() {
      return this.Kb;
   }

   @Generated
   public float I1I11I1lIIIlII1II1III1l1I1Il11() {
      return this.Ki;
   }

   @Generated
   public Vec3d I1l1IIIlllII() {
      return this.lIlI1Il11;
   }

   @Generated
   @Override
   public float getSize() {
      return this.size;
   }

   @Generated
   public void lI1ll11IlIl1II1lIlll1I(boolean var1) {
      this.IIIlIIllI1I1lI111I11lIl1lIIl = var1;
   }

   @Generated
   public void I1llll1l111IlI11l11IIIl1I1I11I(int var1) {
      this.Kc = var1;
   }

   public void update() {
      if (__avt == 23070) {
         this.Kb++;
         this.IlIl11IIlIl = this.lIl11lIIIlI1lI1llll;
         this.Kd = this.Kc;
         if (this.IIIlIIllI1I1lI111I11lIl1lIIl) {
            this.Kc++;
         } else if (Kj.world != null) {
            float var1 = this.size / 2.0F;
            double var2 = this.lIl11lIIIlI1lI1llll.x;
            double var4 = this.lIl11lIIIlI1lI1llll.y;
            double var6 = this.lIl11lIIIlI1lI1llll.z;
            Vec3d var8 = this.lIlI1Il11;
            Box var9 = new Box(var2 - var1, var4 - var1 * 2.0F + var8.y, var6 - var1, var2 + var1, var4 + var1 + var8.y, var6 + var1);
            if (!Kj.world.isSpaceEmpty(null, var9)) {
               if (var8.y < 0.0) {
                  this.IIIlIIllI1I1lI111I11lIl1lIIl = true;
               }

               var8 = new Vec3d(var8.x, 0.0, var8.z);
            } else {
               var4 += var8.y;
            }

            Box var10 = new Box(var2 - var1 + var8.x, var4 - var1, var6 - var1, var2 + var1 + var8.x, var4 + var1, var6 + var1);
            if (!Kj.world.isSpaceEmpty(null, var10)) {
               var8 = new Vec3d(0.0, var8.y, var8.z);
            } else {
               var2 += var8.x;
            }

            Box var11 = new Box(var2 - var1, var4 - var1, var6 - var1 + var8.z, var2 + var1, var4 + var1, var6 + var1 + var8.z);
            if (!Kj.world.isSpaceEmpty(null, var11)) {
               var8 = new Vec3d(var8.x, var8.y, 0.0);
            } else {
               var6 += var8.z;
            }

            this.lIlI1Il11 = var8;
            this.lIl11lIIIlI1lI1llll = new Vec3d(var2, var4, var6);
            if (this.IIIlIIllI1I1lI111I11lIl1lIIl) {
               this.lIlI1Il11 = Vec3d.ZERO;
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   @Override
   public String I1llI1I1lI1I111l11lI1l() {
      return this.Kh;
   }

   @Generated
   public void lI1ll11IlIl1II1lIlll1I(Vec3d var1) {
      this.IlIl11IIlIl = var1;
   }

   @Generated
   public void ll11l1I1l1II(float var1) {
      this.llIIIII11I1 = var1;
   }

   @Override
   public float IlllIl1IIII(float var1) {
      if (!this.IIIlIIllI1I1lI111I11lIl1lIIl) {
         return 1.0F;
      }

      float var2 = this.Kd + (this.Kc - this.Kd) * var1;
      return 1.0F - var2 / this.Ke;
   }

   @Generated
   public int II1l11lIl1IIlI11I() {
      return this.Kc;
   }

   public l1I11IIIl11lIIllI1II1lI1I1(Vec3d var1, Vec3d var2, int var3, float var4, Color var5, String var6, float var7, float var8) {
      this.lIl11lIIIlI1lI1llll = var1;
      this.IlIl11IIlIl = var1;
      this.lIlI1Il11 = var2;
      this.Kb = 0;
      this.Kc = 0;
      this.Ke = var3;
      this.size = var4;
      this.Kg = var5;
      this.Kh = var6;
      this.llIIIII11I1 = var7;
      this.Ki = var8;
      this.IIIlIIllI1I1lI111I11lIl1lIIl = false;
   }

   @Generated
   @Override
   public float l1llIl1I11ll11l() {
      return this.llIIIII11I1;
   }

   @Override
   public boolean ll11I11l11I1IlllI1I1() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return this.Kb >= this.Ke * 2 || this.Kc >= this.Ke;
      }
   }

   @Generated
   public void l1I1llll1llIIl11llll(int var1) {
      this.Kd = var1;
   }

   @Generated
   public void I1I1lI1Illl1I1Il(Vec3d var1) {
      this.lIlI1Il11 = var1;
   }

   @Generated
   public int Il1lIIl1l1l1I1Il1II11I1() {
      return this.Ke;
   }

   @Generated
   public void lIIIIIll1IIlIllIIl11IlllI1ll(int var1) {
      this.Kb = var1;
   }
}
