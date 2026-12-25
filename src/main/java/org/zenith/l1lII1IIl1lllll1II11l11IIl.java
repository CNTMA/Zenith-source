package org.zenith;

import java.awt.Color;
import java.util.regex.Pattern;
import lombok.Generated;
import net.minecraft.util.math.MathHelper;

public final class l1lII1IIl1lllll1II11l11IIl {
   public static final int Sp = MojangApi(255, 85, 85, 255);
   private static final Pattern Sq = Pattern.compile("(?i)§[0-9a-f-or]");
   private static final int __avt = __aetherealVaultGate();

   public static Color II1Il11l111II11IIl(int var0, int var1, Color... var2) {
      int var3 = (int)((System.currentTimeMillis() / var0 + var1) % 360L);
      var3 = (var3 > 180 ? 360 - var3 : var3) + 180;
      int var4 = (int)(var3 / 360.0F * var2.length);
      if (var4 == var2.length) {
         var4--;
      }

      Color var5 = var2[var4];
      Color var6 = var2[var4 == var2.length - 1 ? 0 : var4 + 1];
      return l1I1IlllIlI(var5, var6, var3 / 360.0F * var2.length - var4);
   }

   public static float[] IIIlII11IIlIllllI11IIlIll1ll(int var0) {
      return new float[]{I1lIlIIIII11IllIl(var0), I1IIl1lllI1111I1ll(var0), l1II1lIIlII(var0)};
   }

   public static String Ill1IIlll1IIl1III1l1I11I1(String var0) {
      return var0 != null && !var0.isEmpty() ? Sq.matcher(var0).replaceAll("") : null;
   }

   public static int lIll1Il1lll111l11l1I1llllI(int var0, float var1) {
      return MojangApi(I11llllI1I1lII1Ill1(var0), I1IlII1l1II1lI(var0), I1llI11ll1(var0), Math.round(IIlI1lIlI1I1l1I11l1lII1IIlI(var0) * var1));
   }

   public static int II1Il11l111II11IIl(int var0) {
      return 0;
   }

   public static int[] ll11IIll1l11l1l1111I1(int var0) {
      return new int[]{I11llllI1I1lII1Ill1(var0), I1IlII1l1II1lI(var0), I1llI11ll1(var0), IIlI1lIlI1I1l1I11l1lII1IIlI(var0)};
   }

   public static Color II1Il11l111II11IIl(String var0, Color var1) {
      if (!llIlI1I1Il1I(var0)) {
         return var1;
      }

      int var2 = Integer.parseInt(var0, 16);
      int var3 = var2 >> 16 & 0xFF;
      int var4 = var2 >> 8 & 0xFF;
      int var5 = var2 & 0xFF;
      return new Color(new Color(var3, var4, var5));
   }

   @Generated
   private l1lII1IIl1lllll1II11l11IIl() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   public static int IIlI1lIlI1I1l1I11l1lII1IIlI(int var0) {
      return var0 >> 24 & 0xFF;
   }

   public static float I1IIl1lllI1111I1ll(int var0) {
      return I1IlII1l1II1lI(var0) / 255.0F;
   }

   public static int[] I11IIll1llI1lI11Il1IllI1(int var0) {
      return new int[]{I11llllI1I1lII1Ill1(var0), I1IlII1l1II1lI(var0), I1llI11ll1(var0)};
   }

   public static int I1llI11ll1(int var0) {
      return var0 & 0xFF;
   }

   public static int lll1I1IIlllI11lI11IIlllI(int var0) {
      return II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(var0).II11IllIIll1Ill1llIIlllIlI();
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static String CloudPresence(Color var0) {
      int var1 = var0.II11IllIIll1Ill1llIIlllIlI();
      return String.format("%06X", var1 & 16777215);
   }

   public static Color II1Il11l111II11IIl(int var0, int var1, Color var2, Color var3) {
      int var4 = (int)((System.currentTimeMillis() / var0 + var1) % 360L);
      var4 = (var4 >= 180 ? 360 - var4 : var4) * 2;
      return l1I1IlllIlI(var2, var3, var4 / 360.0F);
   }

   private static int MojangApi(int var0, int var1, int var2, int var3) {
      return MathHelper.clamp(var3, 0, 255) << 24 | MathHelper.clamp(var0, 0, 255) << 16 | MathHelper.clamp(var1, 0, 255) << 8 | MathHelper.clamp(var2, 0, 255);
   }

   public static int I1IlII1l1II1lI(int var0) {
      if (__avt == 23070) {
         return var0 >> 8 & 0xFF;
      } else {
         throw new IllegalStateException();
      }
   }

   public static float lIlI1I111IIlI11I1I1l(int var0) {
      return IIlI1lIlI1I1l1I11l1lII1IIlI(var0) / 255.0F;
   }

   public static float[] lI11II1Ill111l11llI1Il11I1lIll(int var0) {
      return new float[]{I1lIlIIIII11IllIl(var0), I1IIl1lllI1111I1ll(var0), l1II1lIIlII(var0), lIlI1I111IIlI11I1I1l(var0)};
   }

   public static int I11llllI1I1lII1Ill1(int var0) {
      if (__avt == 23070) {
         return var0 >> 16 & 0xFF;
      } else {
         throw new IllegalStateException();
      }
   }

   public static Color l1I1IlllIlI(Color var0, Color var1, float var2) {
      return var0.IllI1l1l1(var1, var2);
   }

   public static float I1lIlIIIII11IllIl(int var0) {
      return I11llllI1I1lII1Ill1(var0) / 255.0F;
   }

   public static boolean llIlI1I1Il1I(String var0) {
      return var0 != null && var0.matches("(?i)^[a-f0-9]{6}$");
   }

   public static float l1II1lIIlII(int var0) {
      return I1llI11ll1(var0) / 255.0F;
   }
}
