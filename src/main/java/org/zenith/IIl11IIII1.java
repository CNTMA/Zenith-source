package org.zenith;

import java.util.List;
import net.minecraft.item.ItemStack;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.CustomDrawContext;

public class IIl11IIII1 extends ll1lIl1II1IIl1l {
   private static final float lll1lIlI11IlIl = 22.0F;
   private static final int l1l1lIlIllIlI = 4;
   private static final int __avt = 23070;

   public IIl11IIII1(String var1, float var2, float var3, float var4, float var5, float var6, float var7, ll1lIl1II1IIl1l.II1Il11l111II11IIl var8) {
      super(var1, var2, var3, var4, var5, var6, var7, var8);
      this.width = 88.0F;
      this.height = 22.0F;
   }

   @Override
   public void l1IIl11lI(CustomDrawContext var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      ZenithStyle var2 = II1l11Il1IIlIlIIl.style();
      this.width = 88.0F;
      this.height = 22.0F;
      var1.pushMatrix();
      II1l11Il1IIlIlIIl.II1Il11l111II11IIl(var1, this.x, this.y, this.width, this.height);
      List var3 = l1l11l1I1l1II1llII1I11.lIIll1llIll11I11Il(GC.player);
      float var4 = this.x;

      for (int var5 = 0; var5 < 4; var5++) {
         II1Il11l111II11IIl(var1, (ItemStack)var3.get(3 - var5), var4, this.y, var2);
         var4 += 22.0F;
      }

      var1.popMatrix();
   }

   private static void II1Il11l111II11IIl(CustomDrawContext var0, ItemStack var1, float var2, float var3, ZenithStyle var4) {
      if (__avt == 23070) {
         if (var1.isEmpty()) {
            Font var7 = Fonts.ICONS.getFont(4.5F);
            var0.drawText(
               var7, "M", var2 + (22.0F - var7.width("M")) / 2.0F, var3 + (22.0F - var7.height()) / 2.0F, var4.getTextTertiary().lI11lIl11Il11111llll()
            );
         } else {
            II1l11Il1IIlIlIIl.II1Il11l111II11IIl(var0, var1, var2, var3);
            if (var1.getCount() > 1) {
               Font var5 = Fonts.NEW_MEDIUM.getFont(5.4F);
               String var6 = "x" + var1.getCount();
               var0.drawText(
                  var5, var6, var2 + 22.0F - var5.width(var6) - 3.0F, var3 + 22.0F - var5.height() - 3.0F, var4.getTextEnable().lI11lIl11Il11111llll()
               );
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
