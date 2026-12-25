package org.zenith;

import lombok.Generated;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class Rotation {
   private final float zQ;
   private final float zR;
   private boolean zS;
   public static final Rotation zT = new Rotation(0.0F, 0.0F);
   private static final int __avt = __aetherealVaultGate();

   public boolean II1Il11l111II11IIl(Rotation var1, float var2) {
      return this.IIIl1lIl1I1111llIlI1IIlIlI(var1) <= var2;
   }

   public l1I11III1lllIII1l CosmeticsConfig(Rotation var1) {
      return new l1I11III1lllIII1l(this.lllI1IIllI1II1(var1.zQ, this.zQ), this.lllI1IIllI1II1(var1.zR, this.zR));
   }

   public l1I11III1lllIII1l CosmeticsAssets(Rotation var1) {
      return new l1I11III1lllIII1l(var1.zQ - this.zQ, var1.zR - this.zR);
   }

   public float IIIl1lIl1I1111llIlI1IIlIlI(Rotation var1) {
      return Math.min(this.CosmeticsConfig(var1).lll1lI1llll1IIllIIIII1lll(), 180.0F);
   }

   public Rotation(float var1, float var2) {
      this(var1, var2, false);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static float IllI11l1III() {
      double var0 = (Double)MinecraftClient.getInstance().options.getMouseSensitivity().getValue() * 0.6F + 0.2F;
      return (float)(var0 * var0 * var0 * 8.0 * 0.15F);
   }

   public boolean llIIl11I11I1lllllIlIlII1I() {
      return this.zS;
   }

   public Rotation Ill1lI1III11I111IlIIl(Rotation var1) {
      if (!this.zS && !this.equals(var1)) {
         l1I11III1lllIII1l var2 = var1.CosmeticsConfig(this);
         float var3 = IllI11l1III();
         if (!Float.isNaN(var3) && !Float.isInfinite(var3) && !(var3 <= 0.0F)) {
            float var4 = Math.round(var2.l1llI1lI1l1I1lIIl1lIll() / var3) * var3;
            float var5 = Math.round(var2.l1llIlI1Il() / var3) * var3;
            return new Rotation(var1.I1lIlI1lI11I1lIIII() + var4, var1.lIl11l1I1lllI1I1l() + var5, true);
         } else {
            return this;
         }
      } else {
         return this;
      }
   }

   public void lllI1IIllI1II1() {
   }

   public Rotation IlII1lII1lIIIll(float var1, float var2) {
      return new Rotation(this.zQ + var1, MathHelper.clamp(this.zR + var2, -90.0F, 90.0F));
   }

   @Override
   public boolean equals(Object var1) {
      return !(var1 instanceof Rotation var2) ? false : var2.zQ == this.zQ && var2.zR == this.zR;
   }

   @Generated
   public float I1lIlI1lI11I1lIIII() {
      return this.zQ;
   }

   public Rotation IllI1l1l1(Rotation var1, float var2, float var3) {
      l1I11III1lllIII1l var4 = this.CosmeticsConfig(var1);
      float var5 = var4.lll1lI1llll1IIllIIIII1lll();
      if (!(var5 <= 0.0F) && !Float.isNaN(var5)) {
         float var6 = Math.abs(var4.l1llI1lI1l1I1lIIl1lIll() / var5) * var2;
         float var7 = Math.abs(var4.l1llIlI1Il() / var5) * var3;
         float var8 = MathHelper.clamp(var4.l1llI1lI1l1I1lIIl1lIll(), -var6, var6);
         float var9 = MathHelper.clamp(var4.l1llIlI1Il(), -var7, var7);
         return new Rotation(this.zQ + var8, this.zR + var9);
      } else {
         return this;
      }
   }

   public static Rotation ItemFilter(Vec3d var0, Vec3d var1) {
      if (__avt == 23070) {
         return IlI11II1l1Ill1lllIl1(var0.subtract(var1));
      } else {
         throw new IllegalStateException();
      }
   }

   public boolean IIIIl11lII1I1lIllIl() {
      return Float.isInfinite(this.zQ) || Float.isNaN(this.zQ) || Float.isInfinite(this.zR) || Float.isNaN(this.zR);
   }

   public Rotation II1Il11l111II11IIl(l1I11III1lllIII1l var1) {
      return new Rotation(this.zQ + var1.l1llI1lI1l1I1lIIl1lIll(), MathHelper.clamp(this.zR + var1.l1llIlI1Il(), -90.0F, 90.0F));
   }

   private float lllI1IIllI1II1(float var1, float var2) {
      return MathHelper.wrapDegrees(var1 - var2);
   }

   public Vec3d Il1I1llIIIlIlIllllllIIIlI1() {
      return Vec3d.fromPolar(this.zR, this.zQ);
   }

   public static Rotation IlI11II1l1Ill1lllIl1(Vec3d var0) {
      if (__avt == 23070) {
         double var1 = var0.x;
         double var3 = var0.y;
         double var5 = var0.z;
         return new Rotation(
            (float)MathHelper.wrapDegrees(Math.toDegrees(Math.atan2(var5, var1)) - 90.0),
            (float)MathHelper.wrapDegrees(-Math.toDegrees(Math.atan2(var3, Math.sqrt(var1 * var1 + var5 * var5))))
         );
      } else {
         throw new IllegalStateException();
      }
   }

   public Rotation(float var1, float var2, boolean var3) {
      this.zQ = var1;
      this.zR = MathHelper.clamp(var2, -90.0F, 90.0F);
      this.zS = var3;
   }

   @Generated
   public float lIl11l1I1lllI1I1l() {
      return this.zR;
   }
}
