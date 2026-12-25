package org.zenith;

import java.awt.Color;
import java.nio.ByteBuffer;
import java.util.Objects;
import lombok.Generated;
import net.minecraft.util.math.MathHelper;

public class Color {
   public static final Color Sa = new Color(255, 255, 255);
   public static final Color Sb = new Color(0, 0, 0);
   public static final Color Sc = new Color(0, 255, 0);
   public static final Color Sd = new Color(255, 0, 0);
   public static final Color Se = new Color(0, 0, 255);
   public static final Color Sf = new Color(255, 255, 0);
   public static final Color Sg = new Color(88, 87, 93);
   public static final Color Sh = new Color(0, 0, 0, 0);
   public static final Color Si = IIll111I1I1I("#0E0E10");
   private transient float[] Sj;
   private final int Sk;
   private final int Sl;
   private final int Sm;
   private final int Sn;
   private static final ByteBuffer So = ByteBuffer.allocateDirect(4);
   private static final int __avt = __aetherealVaultGate();

   @Generated
   public int l111lIlll1l() {
      return this.Sm;
   }

   public Color IllI1l1l1(Color var1, float var2) {
      var2 = Math.min(1.0F, Math.max(0.0F, var2));
      return new Color(
         (int)lIlIIlI1IlllI11.NbtItemFilter(this.ll1Il1I111I1II11l1(), var1.ll1Il1I111I1II11l1(), var2),
         (int)lIlIIlI1IlllI11.NbtItemFilter(this.I11l1III1l11l1llII(), var1.I11l1III1l11l1llII(), var2),
         (int)lIlIIlI1IlllI11.NbtItemFilter(this.l111lIlll1l(), var1.l111lIlll1l(), var2),
         (int)lIlIIlI1IlllI11.NbtItemFilter(this.I1I111Il11l11lIlIll11I11l(), var1.I1I111Il11l11lIlIll11I11l(), var2)
      );
   }

   public float l1Ill1llllI1II11lIl11() {
      return this.IIlllll1lIll1IlIlIll1Il()[0];
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         Color var2 = (Color)var1;
         return Float.compare(this.Sk, var2.Sk) == 0
            && Float.compare(this.Sl, var2.Sl) == 0
            && Float.compare(this.Sm, var2.Sm) == 0
            && Float.compare(this.Sn, var2.Sn) == 0;
      } else {
         return false;
      }
   }

   public float lIll11Il11() {
      return this.IIlllll1lIll1IlIlIll1Il()[1];
   }

   @Generated
   public int I11l1III1l11l1llII() {
      return this.Sl;
   }

   public Color III1lII1lI1llIlllIl11lI1I1I1l1(float var1) {
      var1 = MathHelper.clamp(var1, 0.0F, 1.0F);
      return new Color(
         (int)(this.Sk + (255.0F - this.Sk) * var1), (int)(this.Sl + (255.0F - this.Sl) * var1), (int)(this.Sm + (255.0F - this.Sm) * var1), this.Sn
      );
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static Color IIll111I1I1I(String var0) {
      String var1 = var0.startsWith("#") ? var0.substring(1) : var0;
      if (var1.length() != 6 && var1.length() != 8) {
         throw new IllegalArgumentException("Hex color must be in the format #RRGGBB or #RRGGBBAA");
      }

      int var2 = Integer.parseInt(var1.substring(0, 2), 16);
      int var3 = Integer.parseInt(var1.substring(2, 4), 16);
      int var4 = Integer.parseInt(var1.substring(4, 6), 16);
      int var5 = var1.length() == 8 ? Integer.parseInt(var1.substring(6, 8), 16) : 255;
      return new Color(var2, var3, var4, var5);
   }

   private int llIll1lIlIIlIlII(float var1) {
      if (__avt == 23070) {
         return (int)Math.max(0.0F, Math.min(255.0F, var1));
      } else {
         throw new IllegalStateException();
      }
   }

   private float[] IIlllll1lIll1IlIlIll1Il() {
      if (this.Sj == null) {
         this.Sj = this.llllI1ll1Il1IIlIl11I11llI();
      }

      return this.Sj;
   }

   public Color(int var1) {
      this(
         l1lII1IIl1lllll1II11l11IIl.I11llllI1I1lII1Ill1(var1),
         l1lII1IIl1lllll1II11l11IIl.I1IlII1l1II1lI(var1),
         l1lII1IIl1lllll1II11l11IIl.I1llI11ll1(var1),
         l1lII1IIl1lllll1II11l11IIl.IIlI1lIlI1I1l1I11l1lII1IIlI(var1)
      );
   }

   public static Color CloudAvatarApi(float var0, float var1, float var2) {
      if (var1 == 0.0F) {
         int var11 = (int)(var2 * 255.0F + 0.5F);
         return new Color(var11, var11, var11);
      }

      float var3 = (var0 - (float)Math.floor(var0)) * 6.0F;
      float var4 = var3 - (float)Math.floor(var3);
      float var5 = var2 * (1.0F - var1);
      float var6 = var2 * (1.0F - var1 * var4);
      float var7 = var2 * (1.0F - var1 * (1.0F - var4));
      float var8 = 0.0F;
      float var9 = 0.0F;
      float var10 = 0.0F;
      switch ((int)var3) {
         case 0:
            var8 = var2;
            var9 = var7;
            var10 = var5;
            break;
         case 1:
            var8 = var6;
            var9 = var2;
            var10 = var5;
            break;
         case 2:
            var8 = var5;
            var9 = var2;
            var10 = var7;
            break;
         case 3:
            var8 = var5;
            var9 = var6;
            var10 = var2;
            break;
         case 4:
            var8 = var7;
            var9 = var5;
            var10 = var2;
            break;
         case 5:
            var8 = var2;
            var9 = var5;
            var10 = var6;
      }

      return new Color((int)(var8 * 255.0F), (int)(var9 * 255.0F), (int)(var10 * 255.0F));
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.Sk, this.Sl, this.Sm, this.Sn);
   }

   @Generated
   public int I1I111Il11l11lIlIll11I11l() {
      return this.Sn;
   }

   public Color I1lllIIlIlll(float var1) {
      return this.IlI11I1llI1IIlIIIIlII1l1(Math.max(0, Math.min(255, (int)(this.Sn * var1))));
   }

   public Color(int var1, int var2, int var3) {
      this(var1, var2, var3, 255);
   }

   public Color IlIIlllII11lIIIIllIIIlIlllIl(Color var1, float var2) {
      return null;
   }

   private float[] llllI1ll1Il1IIlIl11I11llI() {
      float var1 = this.Sk / 255.0F;
      float var2 = this.Sl / 255.0F;
      float var3 = this.Sm / 255.0F;
      float var4 = Math.max(var1, Math.max(var2, var3));
      float var5 = Math.min(var1, Math.min(var2, var3));
      float var6 = var4 - var5;
      float var7 = 0.0F;
      if (var6 != 0.0F) {
         if (var4 == var1) {
            var7 = (var2 - var3) / var6;
         } else if (var4 == var2) {
            var7 = (var3 - var1) / var6 + 2.0F;
         } else {
            var7 = (var1 - var2) / var6 + 4.0F;
         }

         var7 /= 6.0F;
         if (var7 < 0.0F) {
            var7++;
         }
      }

      float var8 = var4 == 0.0F ? 0.0F : var6 / var4;
      float var9 = var4;
      return new float[]{var7, var8, var9};
   }

   public float IlIIlllII11lIIIIllIIIlIlllIl() {
      return this.IIlllll1lIll1IlIlIll1Il()[2];
   }

   public static Color Ill1lI1l1IlI1ll1llll(int var0) {
      int var1 = var0 >> 24 & 0xFF;
      int var2 = var0 >> 16 & 0xFF;
      int var3 = var0 >> 8 & 0xFF;
      int var4 = var0 & 0xFF;
      return new Color(var2, var3, var4, var1);
   }

   public Color CosmeticsCatalog(float var1) {
      return new Color(this.Sk, this.Sl, this.Sm, this.llIll1lIlIIlIlII((int)(255.0F * var1)));
   }

   public int II11IllIIll1Ill1llIIlllIlI() {
      if (__avt == 23070) {
         int var1 = Math.round(this.llIll1lIlIIlIlII(this.Sn));
         int var2 = Math.round(this.llIll1lIlIIlIlII(this.Sk));
         int var3 = Math.round(this.llIll1lIlIIlIlII(this.Sl));
         int var4 = Math.round(this.llIll1lIlIIlIlII(this.Sm));
         return (var1 & 0xFF) << 24 | (var2 & 0xFF) << 16 | (var3 & 0xFF) << 8 | var4 & 0xFF;
      } else {
         throw new IllegalStateException();
      }
   }

   public Color IIIIlIllI1111I1lIl(float var1) {
      var1 = MathHelper.clamp(var1, 0.0F, 1.0F);
      return new Color((int)(this.Sk * (1.0F - var1)), (int)(this.Sl * (1.0F - var1)), (int)(this.Sm * (1.0F - var1)), this.Sn);
   }

   public float CloudSocial(Color var1) {
      return Math.abs(this.l1Ill1llllI1II11lIl11() - var1.l1Ill1llllI1II11lIl11())
         + Math.abs(this.IlIIlllII11lIIIIllIIIlIlllIl() - var1.IlIIlllII11lIIIIllIIIlIlllIl())
         + Math.abs(this.lIll11Il11() - var1.lIll11Il11());
   }

   @Generated
   public int ll1Il1I111I1II11l1() {
      return this.Sk;
   }

   public Color(String var1) {
      if (var1.startsWith("#")) {
         var1 = var1.substring(1);
      }

      long var2 = Long.parseLong(var1, 16);
      int var4;
      int var5;
      int var6;
      int var7;
      if (var1.length() == 8) {
         var4 = (int)(var2 >> 24 & 255L);
         var5 = (int)(var2 >> 16 & 255L);
         var6 = (int)(var2 >> 8 & 255L);
         var7 = (int)(var2 & 255L);
      } else {
         if (var1.length() != 6) {
            throw new IllegalArgumentException("Invalid hex color: " + var1);
         }

         var4 = (int)(var2 >> 16 & 255L);
         var5 = (int)(var2 >> 8 & 255L);
         var6 = (int)(var2 & 255L);
         var7 = 255;
      }

      this.Sk = var4;
      this.Sl = var5;
      this.Sm = var6;
      this.Sn = var7;
   }

   public Color(Color var1) {
      this(var1.getRed(), var1.getGreen(), var1.getBlue(), var1.getAlpha());
   }

   public Color(int var1, int var2, int var3, int var4) {
      var1 = MathHelper.clamp(var1, 0, 255);
      var2 = MathHelper.clamp(var2, 0, 255);
      var3 = MathHelper.clamp(var3, 0, 255);
      var4 = MathHelper.clamp(var4, 0, 255);
      this.Sk = var1;
      this.Sl = var2;
      this.Sm = var3;
      this.Sn = var4;
   }

   public static Color II1Il11l111II11IIl(Color var0, Color var1, float var2) {
      float var3 = Math.max(0.0F, Math.min(1.0F, var2));
      int var4 = (int)(var0.ll1Il1I111I1II11l1() + (var1.ll1Il1I111I1II11l1() - var0.ll1Il1I111I1II11l1()) * var3);
      int var5 = (int)(var0.I11l1III1l11l1llII() + (var1.I11l1III1l11l1llII() - var0.I11l1III1l11l1llII()) * var3);
      int var6 = (int)(var0.l111lIlll1l() + (var1.l111lIlll1l() - var0.l111lIlll1l()) * var3);
      int var7 = (int)(var0.I1I111Il11l11lIlIll11I11l() + (var1.I1I111Il11l11lIlIll11I11l() - var0.I1I111Il11l11lIlIll11I11l()) * var3);
      return new Color(var4, var5, var6, var7);
   }

   public Color IlI11I1llI1IIlIIIIlII1l1(int var1) {
      return new Color(this.Sk, this.Sl, this.Sm, var1);
   }
}
