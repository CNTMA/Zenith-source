package org.zenith;

public final class lII1llI1Ill1lllIlll11ll11I1l {
   private static final float lIlIIIllllIIIII11I1II111 = 0.38F;
   private static final float I1lIllIlIlll11l1lllI = 0.26F;
   private final float[] l1lIlIllIll1IlIl1IlllI1Il = new float[9];
   private String I1IlIIlll1Il11lllI11Il = "idle";
   private float IlI11l111IlII1l;
   private String current = "idle";
   private float II1Il11IIl1l1l1I11lllllII111II;
   private String previous;
   private float III1ll1III1IIlIII111I;
   private float ll1l1Ill11IIIllIl11I11IIII = -10.0F;
   private float lIIIIII1l11Ill1I111I1I1lIl1 = 0.38F;
   private boolean I111lIlIl1llII1;
   private float speed = 1.0F;
   private float IIl111lIl1lI = 1.0F;
   private float ll1I1IIll1Il11ll1I = Float.NaN;
   private float[] IIIII1IIlII1IIl11l1llll = new float[0];
   private float[] llIl11I1IllI = new float[0];
   private boolean frozen;
   private static final int __avt = 23070;

   private static String II1Il11l111II11IIl(lIIIIIll1I1I1I var0, String var1) {
      if (var0.lIl1ll1IIIl11IIll1Il1lll1I1(var1) != null) {
         return var1;
      }

      return switch (var1) {
         case "run" -> var0.lIl1ll1IIIl11IIll1Il1lll1I1("walk") != null ? "walk" : II1Il11l111II11IIl(var0, "idle");
         case "perch" -> var0.lIl1ll1IIIl11IIll1Il1lll1I1("sit") != null ? "sit" : II1Il11l111II11IIl(var0, "idle");
         case "walk", "fly", "sleep", "sneak", "glide", "idle2", "sit", "lie" -> II1Il11l111II11IIl(var0, "idle");
         case "idle" -> var0.lIl1ll1IIIl11IIll1Il1lll1I1("idle") != null ? "idle" : null;
         default -> II1Il11l111II11IIl(var0, "idle");
      };
   }

   public float CaptchaLogger(float var1) {
      return 0.0F;
   }

   public void II1Il11l111II11IIl(lIIIIIll1I1I1I var1, float var2) {
      this.CosmeticsAssets(var2);
      if (this.I111lIlIl1llII1) {
         I1I11llIlIIl1I1Illl1l1llI var3 = var1.lIl1ll1IIIl11IIll1Il1lll1I1(this.current);
         if (var3 == null || this.II1Il11IIl1l1l1I11lllllII111II >= var3.lll1lI1llll1IIllIIIII1lll()) {
            this.I111lIlIl1llII1 = false;
            this.II1Il11l111II11IIl(this.I1IlIIlll1Il11lllI11Il, var2, this.IlI11l111IlII1l, 0.38F);
         }
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void CosmeticsConfig(float var1) {
      this.I111lIlIl1llII1 = false;
      this.II1Il11l111II11IIl(this.I1IlIIlll1Il11lllI11Il, var1, this.IlI11l111IlII1l, 0.38F);
   }

   private void CosmeticsAssets(float var1) {
      if (Float.isNaN(this.ll1I1IIll1Il11ll1I)) {
         this.ll1I1IIll1Il11ll1I = var1;
      } else {
         float var2 = Math.max(0.0F, Math.min(0.25F, var1 - this.ll1I1IIll1Il11ll1I));
         this.ll1I1IIll1Il11ll1I = var1;
         if (!(var2 <= 0.0F)) {
            this.speed = this.speed + (this.IIl111lIl1lI - this.speed) * Math.min(1.0F, var2 * 6.0F);
            boolean var3 = !this.I111lIlIl1llII1;
            float var4 = var3 ? this.speed : 1.0F;
            this.II1Il11IIl1l1l1I11lllllII111II += var2 * var4;
            if (this.previous != null) {
               this.III1ll1III1IIlIII111I += var2 * var4;
            }

            if (this.I111lIlIl1llII1) {
               this.IlI11l111IlII1l += var2;
            } else {
               this.IlI11l111IlII1l = this.II1Il11IIl1l1l1I11lllllII111II;
            }
         }
      }
   }

   private void l1I1IlllIlI(int var1, float[] var2) {
      int var3 = (var1 + 1) * 9;
      if (this.IIIII1IIlII1IIl11l1llll.length < var3) {
         float[] var4 = new float[Math.max(var3, this.IIIII1IIlII1IIl11l1llll.length * 2)];
         System.arraycopy(this.IIIII1IIlII1IIl11l1llll, 0, var4, 0, this.IIIII1IIlII1IIl11l1llll.length);

         for (int var5 = this.IIIII1IIlII1IIl11l1llll.length; var5 < var4.length; var5 += 9) {
            var4[var5 + 6] = var4[var5 + 7] = var4[var5 + 8] = 1.0F;
         }

         this.IIIII1IIlII1IIl11l1llll = var4;
      }

      System.arraycopy(var2, 0, this.IIIII1IIlII1IIl11l1llll, var1 * 9, 9);
   }

   public void IIIl1lIl1I1111llIlI1IIlIlI(float var1) {
      this.IIl111lIl1lI = var1;
   }

   public boolean l1I1IlllIlI(lIIIIIll1I1I1I var1, String var2, float var3) {
      I1I11llIlIIl1I1Illl1l1llI var4 = var1.lIl1ll1IIIl11IIll1Il1lll1I1(var2);
      if (var4 == null) {
         return false;
      }

      this.I111lIlIl1llII1 = !var4.Ill1l1IlIll();
      this.II1Il11l111II11IIl(var2, var3, 0.0F, 0.26F);
      return true;
   }

   public String Ill111l1IIIll1ll1IllI() {
      if (__avt == 23070) {
         return this.current;
      } else {
         throw new IllegalStateException();
      }
   }

   public void II1Il11l111II11IIl(lIIIIIll1I1I1I var1, String var2, float var3) {
      String var4 = II1Il11l111II11IIl(var1, var2);
      if (var4 != null && !var4.equals(this.I1IlIIlll1Il11lllI11Il)) {
         this.I1IlIIlll1Il11lllI11Il = var4;
         this.IlI11l111IlII1l = 0.0F;
         if (!this.I111lIlIl1llII1) {
            this.II1Il11l111II11IIl(var4, var3, 0.0F, 0.38F);
         }
      }
   }

   public void II1Il11l111II11IIl(lIIIIIll1I1I1I var1, int var2, float var3, float[] var4) {
      this.CosmeticsAssets(var3);
      I1I11llIlIIl1I1Illl1l1llI var5 = var1.lIl1ll1IIIl11IIll1Il1lll1I1(this.current);
      if (var5 == null) {
         CaptchaLogger(var4);
      } else {
         var5.II1Il11l111II11IIl(var2, var5.wrap(this.II1Il11IIl1l1l1I11lllllII111II), var4);
      }

      float var6 = (var3 - this.ll1l1Ill11IIIllIl11I11IIII) / this.lIIIIII1l11Ill1I111I1I1lIl1;
      if (var6 < 1.0F && this.previous != null) {
         float var7 = Ill1lI1III11I111IlIIl(Math.max(0.0F, var6));
         if (this.frozen && var2 * 9 + 9 <= this.llIl11I1IllI.length) {
            for (int var10 = 0; var10 < 9; var10++) {
               float var11 = this.llIl11I1IllI[var2 * 9 + var10];
               var4[var10] = var11 + (var4[var10] - var11) * var7;
            }
         } else {
            I1I11llIlIIl1I1Illl1l1llI var8 = var1.lIl1ll1IIIl11IIll1Il1lll1I1(this.previous);
            if (var8 != null) {
               var8.II1Il11l111II11IIl(var2, var8.wrap(this.III1ll1III1IIlIII111I), this.l1lIlIllIll1IlIl1IlllI1Il);

               for (int var9 = 0; var9 < 9; var9++) {
                  var4[var9] = this.l1lIlIllIll1IlIl1IlllI1Il[var9] + (var4[var9] - this.l1lIlIllIll1IlIl1IlllI1Il[var9]) * var7;
               }
            }
         }
      }

      this.l1I1IlllIlI(var2, var4);
   }

   private static float Ill1lI1III11I111IlIIl(float var0) {
      return var0 * var0 * var0 * (var0 * (var0 * 6.0F - 15.0F) + 10.0F);
   }

   public void II1Il11l111II11IIl(lIIIIIll1I1I1I var1, String var2, int var3, float var4, float[] var5) {
      I1I11llIlIIl1I1Illl1l1llI var6 = var1.lIl1ll1IIIl11IIll1Il1lll1I1(var2);
      if (var6 == null) {
         CaptchaLogger(var5);
      } else {
         var6.II1Il11l111II11IIl(var3, Math.max(0.0F, Math.min(1.0F, var4)) * var6.lll1lI1llll1IIllIIIII1lll(), var5);
      }
   }

   private void II1Il11l111II11IIl(String var1, float var2, float var3, float var4) {
      if (!var1.equals(this.current)) {
         float var5 = (var2 - this.ll1l1Ill11IIIllIl11I11IIII) / this.lIIIIII1l11Ill1I111I1I1lIl1;
         if (var5 < 1.0F && this.IIIII1IIlII1IIl11l1llll.length > 0) {
            if (this.llIl11I1IllI.length != this.IIIII1IIlII1IIl11l1llll.length) {
               this.llIl11I1IllI = new float[this.IIIII1IIlII1IIl11l1llll.length];
            }

            System.arraycopy(this.IIIII1IIlII1IIl11l1llll, 0, this.llIl11I1IllI, 0, this.IIIII1IIlII1IIl11l1llll.length);
            this.frozen = true;
         } else {
            this.frozen = false;
         }

         this.previous = this.current;
         this.III1ll1III1IIlIII111I = this.II1Il11IIl1l1l1I11lllllII111II;
         this.current = var1;
         this.II1Il11IIl1l1l1I11lllllII111II = var3;
         this.ll1l1Ill11IIIllIl11I11IIII = var2;
         this.lIIIIII1l11Ill1I111I1I1lIl1 = var4;
      }
   }

   public boolean II1I1l1IlIIII1I111I1II() {
      if (__avt == 23070) {
         return this.I111lIlIl1llII1;
      } else {
         throw new IllegalStateException();
      }
   }

   private static void CaptchaLogger(float[] var0) {
      var0[0] = var0[1] = var0[2] = 0.0F;
      var0[3] = var0[4] = var0[5] = 0.0F;
      var0[6] = var0[7] = var0[8] = 1.0F;
   }
}
