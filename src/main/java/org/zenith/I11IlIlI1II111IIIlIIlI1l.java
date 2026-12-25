package org.zenith;

import lombok.Generated;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import org.zenith.client.screens.nlgui.style.ZenithStyle;

public final class I11IlIlI1II111IIIlIIlI1l implements Globals {
   public static final Text vR = II1Il11l111II11IIl(Color.Se, Color.Sa, Color.Sg);
   private static final String vS = "\\u00A7.";
   private static final int __avt = __aetherealVaultGate();

   public static void lI1Il1ll1l1l11III(String var0) {
      if (__avt == 23070) {
         II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV, var0);
      } else {
         throw new IllegalStateException();
      }
   }

   public static void II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl var0, String var1) {
      if (__avt == 23070) {
         if (GC.player != null) {
            ZenithStyle var2 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
            MutableText var3 = II1Il11l111II11IIl(
                  var2.getPrimaryColor().lI11lIl11Il11111llll(),
                  var2.getSecondaryPrimaryColor().lI11lIl11Il11111llll(),
                  var2.getTextSecondary().lI11lIl11Il11111llll()
               )
               .append(Text.literal(" "))
               .append(II1Il11l111II11IIl(var1, var0, var2));
            GC.player.sendMessage(var3, false);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static MutableText l11I1l(Color var0, Color var1, Color var2) {
      return null;
   }

   private static MutableText II1Il11l111II11IIl(String var0, I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl var1, ZenithStyle var2) {
      String var3 = var0 == null ? "" : var0.replaceAll("\\u00A7.", "");
      int var4 = Math.min(8, var3.codePointCount(0, var3.length()));
      Color var5 = var1.lI11lIl11Il11111llll()
         .IllI1l1l1(var2.getPrimaryColor().lI11lIl11Il11111llll(), 0.3F)
         .III1lII1lI1llIlllIl11lI1I1I1l1(0.12F);
      Color var6 = var2.getTextEnable().lI11lIl11Il11111llll().IllI1l1l1(var2.getSecondaryPrimaryColor().lI11lIl11Il11111llll(), 0.15F);
      return II1Il11l111II11IIl(var3, var5, var6, false, var4);
   }

   public static void SimulatedPlayerInput(String var0) {
      II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vU, var0);
   }

   @Generated
   private I11IlIlI1II111IIIlIIlI1l() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   private static MutableText II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl var0, III11l1l1Il111lII1I1IIl var1) {
      Color var2 = var0.lI11lIl11Il11111llll().IllI1l1l1(var1.lI11lIl11Il11111llll(), 0.15F).III1lII1lI1llIlllIl11lI1I1I1l1(0.08F);
      Color var3 = var2.IllI1l1l1(var1.lll11111llI1lI11I(), 0.25F);
      return Text.empty()
         .append(II1Il11l111II11IIl("<", var1.lI1IIlIIIlI1l11Il(), false))
         .append(II1Il11l111II11IIl(var0.I1lllllI1Il11I11I1(), var2, var3, true, 0))
         .append(II1Il11l111II11IIl(">", var1.lI1IIlIIIlI1l11Il(), false));
   }

   private static MutableText II1Il11l111II11IIl(String var0, Color var1, boolean var2) {
      return Text.literal(var0).setStyle(Style.EMPTY.withColor(var1.II11IllIIll1Ill1llIIlllIlI()).withBold(var2));
   }

   private static MutableText II1Il11l111II11IIl(String var0, Color var1, Color var2, boolean var3, int var4) {
      MutableText var5 = Text.empty();
      if (var0 != null && !var0.isEmpty()) {
         int var6 = var0.codePointCount(0, var0.length());
         int[] var7 = new int[]{0};
         var0.codePoints().forEach(var7x -> {
            float var8 = var6 <= 1 ? 0.0F : (float)var7[0] / (var6 - 1);
            Color var9 = var1.IllI1l1l1(var2, var8);
            boolean var10 = var3 || var7[0] < var4;
            var5.append(Text.literal(new String(Character.toChars(var7x))).setStyle(Style.EMPTY.withColor(var9.II11IllIIll1Ill1llIIlllIlI()).withBold(var10)));
            var7[0]++;
         });
         return var5;
      } else {
         return var5;
      }
   }

   private static MutableText II1Il11l111II11IIl(Color var0, Color var1, Color var2) {
      return Text.empty()
         .append(II1Il11l111II11IIl("[ ", var2, false))
         .append(II1Il11l111II11IIl("Zenith", var0.III1lII1lI1llIlllIl11lI1I1I1l1(0.12F), var1.III1lII1lI1llIlllIl11lI1I1I1l1(0.08F), true, 0))
         .append(II1Il11l111II11IIl(" ]", var2, false));
   }

   public static void IIl11I11lI1lI(String var0) {
      II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vT, var0);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public enum II1Il11l111II11IIl {
      vT("WARN", new Color(247, 206, 59)),
      vU("ERROR", new Color(242, 79, 68)),
      vV("INFO", new Color(87, 126, 255));

      private final String vW;
      private final Color vX;
      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Generated
      public String I1lllllI1Il11I11I1() {
         return this.vW;
      }

      @Generated
      public Color lI11lIl11Il11111llll() {
         return this.vX;
      }

      @Generated
      II1Il11l111II11IIl(String var3, Color var4) {
         this.vW = var3;
         this.vX = var4;
      }
   }
}
