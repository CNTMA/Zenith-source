package org.zenith;

import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.modules.impl.combat.AutoTotem;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.CustomDrawContext;

public class IIllll1I1I extends ll1lIl1II1IIl1l {
   private static final float llll11Il1ll1l1lI1IIIII = 22.0F;
   private static final Color Il1IllIlI1l1l1lll = new Color(80, 220, 120, 255);
   private static final Color l11lI11ll1I11111IlllI1111 = new Color(255, 200, 60, 255);
   private static final Color llll11llI111l1ll11 = new Color(255, 70, 70, 255);
   private static final ItemStack l1111I11IllIIIIIIIIIl11IllIlI = new ItemStack(Items.TOTEM_OF_UNDYING);
   private static final int __avt = __aetherealVaultGate();

   public IIllll1I1I(String var1, float var2, float var3, float var4, float var5, float var6, float var7, ll1lIl1II1IIl1l.II1Il11l111II11IIl var8) {
      super(var1, var2, var3, var4, var5, var6, var7, var8);
      this.width = 44.0F;
      this.height = 22.0F;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Override
   public void l1IIl11lI(CustomDrawContext var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (GC.player != null) {
         ZenithStyle var2 = II1l11Il1IIlIlIIl.style();
         this.width = 44.0F;
         this.height = 22.0F;
         int var3 = 0;

         for (int var4 = 0; var4 < GC.player.getInventory().size(); var4++) {
            ItemStack var5 = GC.player.getInventory().getStack(var4);
            if (var5.isOf(Items.TOTEM_OF_UNDYING)) {
               var3 += var5.getCount();
            }
         }

         boolean var8 = GC.player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING);
         Color var9 = AutoTotem.l1ll11lllIlIlll1l11I1II1lll.Ill1111IIlII1111llII1Il1()
            ? l11lI11ll1I11111IlllI1111
            : (var8 && AutoTotem.l1ll11lllIlIlll1l11I1II1lll.I111lIIlIII1II1lII() ? Il1IllIlI1l1l1lll : llll11llI111l1ll11);
         II1l11Il1IIlIlIIl.II1Il11l111II11IIl(var1, this.x, this.y, this.width, this.height);
         var1.pushMatrix();
         var1.getMatrices().translate(this.x + 4.6F, this.y + 4.6F);
         var1.getMatrices().scale(0.8F, 0.8F);
         var1.drawItem(l1111I11IllIIIIIIIIIl11IllIlI, 0, 0);
         var1.popMatrix();
         Font var6 = Fonts.NEW_MEDIUM.getFont(7.0F);
         String var7 = String.valueOf(var3);
         var1.drawText(
            var6,
            var7,
            this.x + 22.0F + (22.0F - var6.width(var7)) / 2.0F,
            this.y + (22.0F - var6.height()) / 2.0F,
            var3 > 0 ? var2.getTextEnable().lI11lIl11Il11111llll() : llll11llI111l1ll11
         );
         var1.drawRoundedRect(
            this.x + 3.0F, this.y + 22.0F - 3.0F, this.width - 6.0F, 1.5F, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(0.75F), var9
         );
      }
   }
}
