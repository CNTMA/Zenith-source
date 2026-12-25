package org.zenith.utility.render.display.base;

import org.jetbrains.annotations.NotNull;

public final class II1Il11l111II11IIl {
   private final float RK;
   private final float RL;
   private final float RM;
   private final float RN;
   public static final II1Il11l111II11IIl RO = new II1Il11l111II11IIl(0.0F, 0.0F, 0.0F, 0.0F);
   private static final int __avt = __aetherealVaultGate();

   public float l11lII1I1II11I1111lIllII1IIIl() {
      return this.RL;
   }

   public static II1Il11l111II11IIl PacketEvent(float var0) {
      return new II1Il11l111II11IIl(0.0F, var0, 0.0F, 0.0F);
   }

   @NotNull
   @Override
   public String toString() {
      return "BorderRadius{topLeftRadius=" + this.RK + ", topRightRadius=" + this.RL + ", bottomRightRadius=" + this.RM + ", bottomLeftRadius=" + this.RN + "}";
   }

   public float I1I1IIIlllI() {
      return this.RK;
   }

   public static II1Il11l111II11IIl II1IIlI11I1IlIllIIIIII111lll1I(float var0, float var1) {
      return new II1Il11l111II11IIl(0.0F, var0, var1, 0.0F);
   }

   public static II1Il11l111II11IIl lIllI1llllIII1(float var0) {
      return new II1Il11l111II11IIl(0.0F, 0.0F, 0.0F, var0);
   }

   public static II1Il11l111II11IIl lIl11I1111lIll1lIll(float var0, float var1) {
      return new II1Il11l111II11IIl(0.0F, 0.0F, var1, var0);
   }

   public static II1Il11l111II11IIl l111IlI1IIIl11I1II1l1l(float var0) {
      return new II1Il11l111II11IIl(0.0F, 0.0F, var0, 0.0F);
   }

   public II1Il11l111II11IIl(float var1, float var2, float var3, float var4) {
      this.RK = var1;
      this.RL = var2;
      this.RM = var3;
      this.RN = var4;
   }

   public static II1Il11l111II11IIl lll111IIIlI1Il1l1Ill1Il1l(float var0) {
      return new II1Il11l111II11IIl(var0, var0, 0.0F, 0.0F);
   }

   public static II1Il11l111II11IIl lIl1IllIII1lI(float var0, float var1) {
      return new II1Il11l111II11IIl(var0, var1, 0.0F, 0.0F);
   }

   public static II1Il11l111II11IIl RenderScreenEvent(float var0) {
      if (__avt == 23070) {
         return new II1Il11l111II11IIl(var0, var0, var0, var0);
      } else {
         throw new IllegalStateException();
      }
   }

   public static II1Il11l111II11IIl lIll1l111l1l11II11I1II11II1(float var0) {
      return new II1Il11l111II11IIl(0.0F, 0.0F, var0, var0);
   }

   public float llll1III1IIl() {
      return this.RN;
   }

   public static II1Il11l111II11IIl ChatReceiveEvent(float var0) {
      if (__avt == 23070) {
         return new II1Il11l111II11IIl(var0, 0.0F, 0.0F, 0.0F);
      } else {
         throw new IllegalStateException();
      }
   }

   public float IIl11l1lll() {
      return this.RM;
   }

   public static II1Il11l111II11IIl lll11lIl1IlllI11lIlI1IlIlIIIIl(float var0, float var1) {
      return new II1Il11l111II11IIl(var0, 0.0F, 0.0F, var1);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
