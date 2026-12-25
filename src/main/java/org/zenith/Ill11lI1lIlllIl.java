package org.zenith;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.player.PlayerEntity;
import org.zenith.client.modules.impl.render.Interface;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.CustomDrawContext;

public final class Ill11lI1lIlllIl {
   private static final int l1lI1IlI1I11IlIl1IIll11I11llI = 10;
   private static final float ll1lI11I1III1IIIll11I111ll1I = 8.0F;
   private static final float I11l1lIlIl111l1Illl = 2.0F;
   private static final float lIllll1I11I1I11lI = 1.0F;
   private static final float lIIllI11I11l11I = 3.0F;
   private static final Color lll1ll1lll1ll1ll1l1I1I = new Color(255, 193, 74, 255);
   private static final Color lI1Il1IllI = new Color(255, 107, 74, 255);
   private static final int __avt = __aetherealVaultGate();

   private Ill11lI1lIlllIl() {
   }

   public static void II1Il11l111II11IIl(DrawContext var0, PlayerEntity var1, int var2, int var3) {
      if (__avt == 23070) {
         if (var1 != null && Interface.hr.isEnabled() && Interface.hr.I1Ill1l11I1lIIl1lllIlII()) {
            float var4 = Math.max(0.0F, var1.getHungerManager().getSaturationLevel());
            float var5 = Math.min(1.0F, var4 / 20.0F);
            ZenithStyle var6 = II1l11Il1IIlIlIIl.style();
            CustomDrawContext var7 = new CustomDrawContext(var0);
            float var8 = var3;
            float var9 = var2 - 3.0F;
            float var10 = 79.0F;
            float var11 = var8 - 80.0F - 1.0F;
            org.zenith.utility.render.display.base.II1Il11l111II11IIl var12 = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.0F);
            var7.drawRoundedRect(var11, var9, var10, 2.0F, var12, var6.getHeaderHudBackground().lI11lIl11Il11111llll().I1lllIIlIlll(0.85F));
            if (!(var5 <= 0.0F)) {
               Color var13 = var5 < 0.15F ? lI1Il1IllI : lll1ll1lll1ll1ll1l1I1I;
               var7.drawRoundedRect(var11, var9, Math.max(2.0F, var10 * var5), 2.0F, var12, var13);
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
