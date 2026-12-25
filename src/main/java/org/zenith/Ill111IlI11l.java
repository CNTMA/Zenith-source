package org.zenith;

import lombok.Generated;

public interface Ill111IlI11l {
   Ill111IlI11l IlII1111lllIlllIlllII = II1Il11l111II11IIl(0.45F, 1.45F, 0.49F, 1.15F);
   Ill111IlI11l lII11l11I1lIl11II11II1Il1lll = II1Il11l111II11IIl(0.45F, 1.45F, 0.43F, 0.91F);
   Ill111IlI11l Il1II11111lIl1l1lllllllI11I = II1Il11l111II11IIl(0.1F, 1.07F, 0.34F, 1.04F);
   Ill111IlI11l l1IlI1lll = II1Il11l111II11IIl(0.27F, 1.09F, 0.49F, 1.06F);
   Ill111IlI11l ll1l11l11l1llI1 = II1Il11l111II11IIl(0.62, -0.16, 0.8, 0.37);
   Ill111IlI11l MovementPacketEvent = II1Il11l111II11IIl(0.25, 1.07, 0.11, 1.1);
   Ill111IlI11l Illl1IlIlI1Il11ll11 = II1Il11l111II11IIl(0.42, 0.0, 0.58, 1.0);
   Ill111IlI11l PostRenderTickEvent = (var0, var1, var2, var3) -> {
      float var4 = var2 * var0 / var3 + var1;
      return (float)(-2.0 * Math.pow(var4, 3.0) + 3.0 * Math.pow(var4, 2.0));
   };
   Ill111IlI11l Ill1I111I1l1 = (var0, var1, var2, var3) -> {
      float var4 = var2 * var0 / var3 + var1;
      return var4 < 0.5 ? 4.0F * var4 * var4 * var4 : (float)(1.0 - Math.pow(-2.0F * var4 + 2.0F, 3.0) / 2.0);
   };
   Ill111IlI11l I1I11lIII111lIll1 = (var0, var1, var2, var3) -> var2 * var0 / var3 + var1;
   Ill111IlI11l IlllI1llllII1II111IlI = (var0, var1, var2, var3) -> {
      float var4;
      return var2 * (var4 = var0 / var3) * var4 + var1;
   };
   Ill111IlI11l ll1I1II1Il = (var0, var1, var2, var3) -> {
      float var4;
      return -var2 * (var4 = var0 / var3) * (var4 - 2.0F) + var1;
   };
   Ill111IlI11l ClientTickEvent = (var0, var1, var2, var3) -> {
      float var4;
      return (var4 = var0 / (var3 / 2.0F)) < 1.0F ? var2 / 2.0F * var4 * var4 + var1 : -var2 / 2.0F * (--var4 * (var4 - 2.0F) - 1.0F) + var1;
   };
   Ill111IlI11l PreRenderTickEvent = (var0, var1, var2, var3) -> {
      float var4;
      return var2 * (var4 = var0 / var3) * var4 * var4 + var1;
   };
   Ill111IlI11l l1llIlll1IIIIll11l1l11lII = (var0, var1, var2, var3) -> {
      float var4;
      return var2 * ((var4 = var0 / var3 - 1.0F) * var4 * var4 + 1.0F) + var1;
   };
   Ill111IlI11l lll1IIll1Il1lIIIIIllI11I1l1l1 = (var0, var1, var2, var3) -> {
      float var4;
      float var5;
      return (var4 = var0 / (var3 / 2.0F)) < 1.0F ? var2 / 2.0F * var4 * var4 * var4 + var1 : var2 / 2.0F * ((var5 = var4 - 2.0F) * var5 * var5 + 2.0F) + var1;
   };
   Ill111IlI11l AttackEntityEvent = (var0, var1, var2, var3) -> {
      float var4;
      return var2 * (var4 = var0 / var3) * var4 * var4 * var4 + var1;
   };
   Ill111IlI11l I1II11IlIl1Il1II = (var0, var1, var2, var3) -> {
      float var4;
      return -var2 * ((var4 = var0 / var3 - 1.0F) * var4 * var4 * var4 - 1.0F) + var1;
   };
   Ill111IlI11l EventDirection = (var0, var1, var2, var3) -> {
      float var4;
      float var5;
      return (var4 = var0 / (var3 / 2.0F)) < 1.0F
         ? var2 / 2.0F * var4 * var4 * var4 * var4 + var1
         : -var2 / 2.0F * ((var5 = var4 - 2.0F) * var5 * var5 * var5 - 2.0F) + var1;
   };
   Ill111IlI11l EventEntityHitBox = (var0, var1, var2, var3) -> {
      float var4;
      return var2 * (var4 = var0 / var3) * var4 * var4 * var4 * var4 + var1;
   };
   Ill111IlI11l IlI11I1Il11 = (var0, var1, var2, var3) -> {
      float var4;
      return var2 * ((var4 = var0 / var3 - 1.0F) * var4 * var4 * var4 * var4 + 1.0F) + var1;
   };
   Ill111IlI11l IIl111l1IIl11I1IIII11 = (var0, var1, var2, var3) -> {
      float var4;
      float var5;
      return (var4 = var0 / (var3 / 2.0F)) < 1.0F
         ? var2 / 2.0F * var4 * var4 * var4 * var4 * var4 + var1
         : var2 / 2.0F * ((var5 = var4 - 2.0F) * var5 * var5 * var5 * var5 + 2.0F) + var1;
   };
   Ill111IlI11l IllI1IIIllIll111l = (var0, var1, var2, var3) -> -var2 * (float)lIlIIlI1IlllI11.cos(var0 / var3 * (Math.PI / 2)) + var2 + var1;
   Ill111IlI11l I1I1l1I11l = (var0, var1, var2, var3) -> var2 * (float)lIlIIlI1IlllI11.sin(var0 / var3 * (Math.PI / 2)) + var1;
   Ill111IlI11l PlayerInputEvent = (var0, var1, var2, var3) -> -var2 / 2.0F * ((float)lIlIIlI1IlllI11.cos(Math.PI * var0 / var3) - 1.0F) + var1;
   Ill111IlI11l l11Il1I1IIl1lll111l1111lllIIl = (var0, var1, var2, var3) -> var0 == 0.0F
      ? var1
      : var2 * (float)Math.pow(2.0, 10.0F * (var0 / var3 - 1.0F)) + var1;
   Ill111IlI11l II1ll11lIl1l1I1ll1lllI1l = (var0, var1, var2, var3) -> var0 == var3
      ? var1 + var2
      : var2 * (-((float)Math.pow(2.0, -10.0F * var0 / var3)) + 1.0F) + var1;
   Ill111IlI11l RenderTickEvent = (var0, var1, var2, var3) -> {
      if (var0 == 0.0F) {
         return var1;
      }

      if (var0 == var3) {
         return var1 + var2;
      }

      float var4;
      return (var4 = var0 / (var3 / 2.0F)) < 1.0F
         ? var2 / 2.0F * (float)Math.pow(2.0, 10.0F * (var4 - 1.0F)) + var1
         : var2 / 2.0F * (-((float)Math.pow(2.0, -10.0F * --var4)) + 2.0F) + var1;
   };
   Ill111IlI11l Il11lIll1lIl1l1IIll = (var0, var1, var2, var3) -> {
      float var4;
      return -var2 * ((float)Math.sqrt(1.0F - (var4 = var0 / var3) * var4) - 1.0F) + var1;
   };
   Ill111IlI11l I1Illl111l11Illl1Il111 = (var0, var1, var2, var3) -> {
      float var4;
      return var2 * (float)Math.sqrt(1.0F - (var4 = var0 / var3 - 1.0F) * var4) + var1;
   };
   Ill111IlI11l l11llIlIl1 = (var0, var1, var2, var3) -> {
      float var4;
      float var5;
      return (var4 = var0 / (var3 / 2.0F)) < 1.0F
         ? -var2 / 2.0F * ((float)Math.sqrt(1.0F - var4 * var4) - 1.0F) + var1
         : var2 / 2.0F * ((float)Math.sqrt(1.0F - (var5 = var4 - 2.0F) * var5) + 1.0F) + var1;
   };
   Ill111IlI11l.lIIl11l111lIIl1ll IIIII1111111I11l1l1I1l1I1lI1l = new Ill111IlI11l.l1IIl11lI();
   Ill111IlI11l.lIIl11l111lIIl1ll lIlIlI1l1IIl = new Ill111IlI11l.MojangApi();
   Ill111IlI11l.lIIl11l111lIIl1ll IllIlll1II11l1I1l = new Ill111IlI11l.I1lIIII1III1lIlIl1l();
   Ill111IlI11l.II1Il11l111II11IIl IlllIl1IIII = new Ill111IlI11l.l1I1IlllIlI();
   Ill111IlI11l.II1Il11l111II11IIl I1llIIIll1Il1l1lIlII1lIIl = new Ill111IlI11l.l1lll11l1l();
   Ill111IlI11l.II1Il11l111II11IIl ll11l1I1l1II = new Ill111IlI11l.IllI1l1l1();
   Ill111IlI11l PlayerTickEvent = (var0, var1, var2, var3) -> {
      if ((var0 = var0 / var3) < 0.36363637F) {
         return var2 * (7.5625F * var0 * var0) + var1;
      } else if (var0 < 0.72727275F) {
         float var7;
         return var2 * (7.5625F * (var7 = var0 - 0.54545456F) * var7 + 0.75F) + var1;
      } else {
         float var5;
         float var6;
         return var0 < 0.90909094F
            ? var2 * (7.5625F * (var5 = var0 - 0.8181818F) * var5 + 0.9375F) + var1
            : var2 * (7.5625F * (var6 = var0 - 0.95454544F) * var6 + 0.984375F) + var1;
      }
   };
   Ill111IlI11l PlayerTickEndEvent = (var0, var1, var2, var3) -> var2 - PlayerTickEvent.ease(var3 - var0, 0.0F, var2, var3) + var1;
   Ill111IlI11l l1I1lII1llI1Il1I11lII1lll = (var0, var1, var2, var3) -> var0 < var3 / 2.0F
      ? PlayerTickEndEvent.ease(var0 * 2.0F, 0.0F, var2, var3) * 0.5F + var1
      : PlayerTickEvent.ease(var0 * 2.0F - var3, 0.0F, var2, var3) * 0.5F + var2 * 0.5F + var1;

   static Ill111IlI11l II1Il11l111II11IIl(final double var0, final double var2, final double var4, final double var6) {
      return new Ill111IlI11l() {
         private static final int __avt = 23070;

         private float l1I1IlllIlI(float var1, float var2x, float var3) {
            return 3.0F * (1.0F - var1) * (1.0F - var1) * var1 * var2x + 3.0F * (1.0F - var1) * var1 * var1 * var3 + var1 * var1 * var1;
         }

         @Override
         public float ease(float var1, float var2x, float var3, float var4x) {
            if (__avt == 23070) {
               if (var4x <= 0.0F || var1 <= 0.0F) {
                  return var2x;
               }

               if (var1 >= var4x) {
                  return var2x + var3;
               }

               float var5 = var1 / var4x;
               float var6x = this.II1Il11l111II11IIl((float)var0, (float)var4, var5);
               float var7 = this.l1lll11l1l(var6x, (float)var2, (float)var6);
               return var2x + var3 * var7;
            } else {
               throw new IllegalStateException();
            }
         }

         private float II1Il11l111II11IIl(float var1, float var2x, float var3) {
            if (__avt != 23070) {
               throw new IllegalStateException();
            }

            float var4x = var3;
            byte var5 = 8;
            float var6x = 1.0E-5F;

            for (int var7 = 0; var7 < 8; var7++) {
               float var8 = this.l1I1IlllIlI(var4x, var1, var2x);
               float var9 = this.IllI1l1l1(var4x, var1, var2x);
               if (Math.abs(var8 - var3) < 1.0E-5F || Math.abs(var9) < 1.0E-6F) {
                  break;
               }

               var4x -= (var8 - var3) / var9;
               var4x = Math.max(0.0F, Math.min(1.0F, var4x));
            }

            return var4x;
         }

         private static int __aetherealVaultGate() {
            return 23070;
         }

         private void ease(double var1, double var3, double var5, double var7) {
         }

         private float l1lll11l1l(float var1, float var2x, float var3) {
            return 3.0F * (1.0F - var1) * (1.0F - var1) * var1 * var2x + 3.0F * (1.0F - var1) * var1 * var1 * var3 + var1 * var1 * var1;
         }

         private float IllI1l1l1(float var1, float var2x, float var3) {
            return 3.0F * ((1.0F - var1) * (1.0F - 3.0F * var1) * var2x + (2.0F * var1 - 3.0F * var1 * var1) * var3) + 3.0F * var1 * var1;
         }
      };
   }

   float ease(float var1, float var2, float var3, float var4);

   class I1lIIII1III1lIlIl1l extends Ill111IlI11l.lIIl11l111lIIl1ll {
      private static final int __avt = 23070;

      @Override
      public float ease(float var1, float var2, float var3, float var4) {
         if (__avt == 23070) {
            float var5 = this.II1IIIII1ll1IIIl1lI1l1IIlI1I();
            float var6 = this.I1lllII11Il();
            if (var1 == 0.0F) {
               return var2;
            }

            if ((var1 = var1 / (var4 / 2.0F)) == 2.0F) {
               return var2 + var3;
            }

            if (var6 == 0.0F) {
               var6 = var4 * 0.45000002F;
            }

            float var7 = 0.0F;
            if (var5 < Math.abs(var3)) {
               var5 = var3;
               var7 = var6 / 4.0F;
            } else {
               var7 = var6 / (float) (Math.PI * 2) * (float)Math.asin(var3 / var5);
            }

            return var1 < 1.0F
               ? -0.5F * (var5 * (float)Math.pow(2.0, 10.0F * --var1) * (float)lIlIIlI1IlllI11.sin((var1 * var4 - var7) * (Math.PI * 2) / var6)) + var2
               : var5 * (float)Math.pow(2.0, -10.0F * --var1) * (float)lIlIIlI1IlllI11.sin((var1 * var4 - var7) * (Math.PI * 2) / var6) * 0.5F + var3 + var2;
         } else {
            throw new IllegalStateException();
         }
      }

      public I1lIIII1III1lIlIl1l() {
      }

      public I1lIIII1III1lIlIl1l(float var1, float var2) {
         super(var1, var2);
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   abstract class II1Il11l111II11IIl implements Ill111IlI11l {
      public static final float l1lI1l1111II111I11l = 1.70158F;
      private float II1l11Il1I1I;
      private static final int __avt = 23070;

      public II1Il11l111II11IIl(float var1) {
         this.II1l11Il1I1I = var1;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public II1Il11l111II11IIl() {
         this(1.70158F);
      }

      @Generated
      public void l1IIl11lI(float var1) {
         if (__avt == 23070) {
            this.II1l11Il1I1I = var1;
         } else {
            throw new IllegalStateException();
         }
      }

      @Generated
      public float ll1l1II1ll1lI1Il() {
         if (__avt == 23070) {
            return this.II1l11Il1I1I;
         } else {
            throw new IllegalStateException();
         }
      }
   }

   class IllI1l1l1 extends Ill111IlI11l.II1Il11l111II11IIl {
      private static final int __avt = 23070;

      public IllI1l1l1() {
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public IllI1l1l1(float var1) {
         super(var1);
      }

      @Override
      public float ease(float var1, float var2, float var3, float var4) {
         if (__avt == 23070) {
            float var5 = this.ll1l1II1ll1lI1Il();
            float var6;
            float var7;
            float var8;
            float var9;
            return (var6 = var1 / (var4 / 2.0F)) < 1.0F
               ? var3 / 2.0F * (var6 * var6 * (((var8 = var5 * 1.525F) + 1.0F) * var6 - var8)) + var2
               : var3 / 2.0F * ((var7 = var6 - 2.0F) * var7 * (((var9 = var5 * 1.525F) + 1.0F) * var7 + var9) + 2.0F) + var2;
         } else {
            throw new IllegalStateException();
         }
      }
   }

   class MojangApi extends Ill111IlI11l.lIIl11l111lIIl1ll {
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public MojangApi() {
      }

      public MojangApi(float var1, float var2) {
         super(var1, var2);
      }

      @Override
      public float ease(float var1, float var2, float var3, float var4) {
         if (__avt == 23070) {
            float var5 = this.II1IIIII1ll1IIIl1lI1l1IIlI1I();
            float var6 = this.I1lllII11Il();
            if (var1 == 0.0F) {
               return var2;
            }

            if ((var1 = var1 / var4) == 1.0F) {
               return var2 + var3;
            }

            if (var6 == 0.0F) {
               var6 = var4 * 0.3F;
            }

            float var7 = 0.0F;
            if (var5 < Math.abs(var3)) {
               var5 = var3;
               var7 = var6 / 4.0F;
            } else {
               var7 = var6 / (float) (Math.PI * 2) * (float)Math.asin(var3 / var5);
            }

            return var5 * (float)Math.pow(2.0, -10.0F * var1) * (float)lIlIIlI1IlllI11.sin((var1 * var4 - var7) * (Math.PI * 2) / var6) + var3 + var2;
         } else {
            throw new IllegalStateException();
         }
      }
   }

   class l1I1IlllIlI extends Ill111IlI11l.II1Il11l111II11IIl {
      private static final int __avt = 23070;

      @Override
      public float ease(float var1, float var2, float var3, float var4) {
         if (__avt == 23070) {
            float var5 = this.ll1l1II1ll1lI1Il();
            float var6;
            return var3 * (var6 = var1 / var4) * var6 * ((var5 + 1.0F) * var6 - var5) + var2;
         } else {
            throw new IllegalStateException();
         }
      }

      public l1I1IlllIlI() {
      }

      public l1I1IlllIlI(float var1) {
         super(var1);
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   class l1IIl11lI extends Ill111IlI11l.lIIl11l111lIIl1ll {
      private static final int __avt = 23070;

      public l1IIl11lI() {
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public l1IIl11lI(float var1, float var2) {
         super(var1, var2);
      }

      @Override
      public float ease(float var1, float var2, float var3, float var4) {
         if (__avt == 23070) {
            float var5 = this.II1IIIII1ll1IIIl1lI1l1IIlI1I();
            float var6 = this.I1lllII11Il();
            if (var1 == 0.0F) {
               return var2;
            }

            if ((var1 = var1 / var4) == 1.0F) {
               return var2 + var3;
            }

            if (var6 == 0.0F) {
               var6 = var4 * 0.3F;
            }

            float var7 = 0.0F;
            if (var5 < Math.abs(var3)) {
               var5 = var3;
               var7 = var6 / 4.0F;
            } else {
               var7 = var6 / (float) (Math.PI * 2) * (float)Math.asin(var3 / var5);
            }

            return -(var5 * (float)Math.pow(2.0, 10.0F * --var1) * (float)lIlIIlI1IlllI11.sin((var1 * var4 - var7) * (Math.PI * 2) / var6)) + var2;
         } else {
            throw new IllegalStateException();
         }
      }
   }

   class l1lll11l1l extends Ill111IlI11l.II1Il11l111II11IIl {
      private static final int __avt = 23070;

      public l1lll11l1l(float var1) {
         super(var1);
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public float ease(float var1, float var2, float var3, float var4) {
         if (__avt == 23070) {
            float var5 = this.ll1l1II1ll1lI1Il();
            float var6;
            return var3 * ((var6 = var1 / var4 - 1.0F) * var6 * ((var5 + 1.0F) * var6 + var5) + 1.0F) + var2;
         } else {
            throw new IllegalStateException();
         }
      }

      public l1lll11l1l() {
      }
   }

   abstract class lIIl11l111lIIl1ll implements Ill111IlI11l {
      private float Render2DEvent;
      private float Render3DEvent;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public lIIl11l111lIIl1ll() {
         this(-1.0F, 0.0F);
      }

      public lIIl11l111lIIl1ll(float var1, float var2) {
         this.Render2DEvent = var1;
         this.Render3DEvent = var2;
      }

      @Generated
      public float I1lllII11Il() {
         return this.Render3DEvent;
      }

      @Generated
      public void MojangApi(float var1) {
         if (__avt == 23070) {
            this.Render3DEvent = var1;
         } else {
            throw new IllegalStateException();
         }
      }

      @Generated
      public void I1lIIII1III1lIlIl1l(float var1) {
         if (__avt == 23070) {
            this.Render2DEvent = var1;
         } else {
            throw new IllegalStateException();
         }
      }

      @Generated
      public float II1IIIII1ll1IIIl1lI1l1IIlI1I() {
         return this.Render2DEvent;
      }
   }
}
