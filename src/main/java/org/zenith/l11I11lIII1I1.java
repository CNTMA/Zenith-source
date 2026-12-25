package org.zenith;

import dev.redstones.mediaplayerinfo.IMediaSession;
import dev.redstones.mediaplayerinfo.MediaInfo;
import lombok.Generated;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.util.math.Vec3d;

public abstract class l11I11lIII1I1 implements l1lIlI11ll11l111 {
   protected Vec3d lIl11lIIIlI1lI1llll;
   protected Vec3d IlIl11IIlIl;
   protected Vec3d lIlI1Il11;
   protected int l11lll1lllI1l1I;
   protected int IV;
   protected final int IW;
   protected final float size;
   protected Color IIIl1llll1l11I11lI1lII1IIIII;
   protected final String IY;
   protected float llIIIII11I1;
   protected final float IZ;
   private static final int __avt = 23070;

   @Generated
   public float I1I11I1lIIIlII1II1III1l1I1Il11() {
      return this.IZ;
   }

   @Generated
   @Override
   public Vec3d IlI11lIlIII1I1II() {
      return this.IlIl11IIlIl;
   }

   @Override
   public boolean ll11I11l11I1IlllI1I1() {
      if (__avt == 23070) {
         return this.l11lll1lllI1l1I <= 0;
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   @Override
   public String I1llI1I1lI1I111l11lI1l() {
      return this.IY;
   }

   @Generated
   public void IllI1l1l1(Vec3d var1) {
      this.lIl11lIIIlI1lI1llll = var1;
   }

   protected l11I11lIII1I1(Vec3d var1, Vec3d var2, int var3, float var4, Color var5, String var6, float var7, float var8) {
      this.lIl11lIIIlI1lI1llll = var1;
      this.IlIl11IIlIl = var1;
      this.lIlI1Il11 = var2;
      this.l11lll1lllI1l1I = var3;
      this.IV = var3;
      this.IW = var3;
      this.size = var4;
      this.IIIl1llll1l11I11lI1lII1IIIII = var5;
      this.IY = var6;
      this.llIIIII11I1 = var7;
      this.IZ = var8;
   }

   protected void I11lllIlI() {
      if (__avt == 23070) {
         this.llIIIII11I1 = this.llIIIII11I1 + this.IZ;
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public int IllII1IllIllIlIlI1() {
      return this.l11lll1lllI1l1I;
   }

   @Generated
   @Override
   public float getSize() {
      return this.size;
   }

   @Generated
   public void lI1ll11IlIl1II1lIlll1I(Vec3d var1) {
      this.IlIl11IIlIl = var1;
   }

   @Generated
   public Vec3d I1l1IIIlllII() {
      return this.lIlI1Il11;
   }

   @Generated
   public void IllI1l1l1(Color var1) {
      this.IIIl1llll1l11I11lI1lII1IIIII = var1;
   }

   @Generated
   public int l1I1lIlIlIl1lI() {
      return this.IV;
   }

   protected void ll11l1I1l1II(
      IMediaSession var1, MediaInfo var2, String var3, byte[] var4, boolean var5, NativeImage var6, Color[] var7, int[] var8, int[] var9
   ) {
   }

   protected float I1llIIIll1Il1l1lIlII1lIIl(float var1) {
      float var2 = this.IV + (this.l11lll1lllI1l1I - this.IV) * var1;
      return 1.0F - var2 / this.IW;
   }

   @Generated
   public void I11IIllll1l1IllII1l(int var1) {
      this.IV = var1;
   }

   @Generated
   public int ll111l1III1() {
      return this.IW;
   }

   @Generated
   public void ll11l1I1l1II(float var1) {
      this.llIIIII11I1 = var1;
   }

   @Generated
   public void Illl11Illl1ll(int var1) {
      this.l11lll1lllI1l1I = var1;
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
   public void I1I1lI1Illl1I1Il(Vec3d var1) {
      this.lIlI1Il11 = var1;
   }

   protected void I1IIIlll11l1llIl1ll(Vec3d var1) {
      double var2 = this.lIl11lIIIlI1lI1llll.distanceTo(var1);
      this.l11lll1lllI1l1I -= var2 > 64.0 ? 8 : 1;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Generated
   @Override
   public float l1llIl1I11ll11l() {
      return this.llIIIII11I1;
   }
}
