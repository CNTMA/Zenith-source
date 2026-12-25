package org.zenith.client.modules.impl.combat;

import com.darkmagician6.eventapi.EventTarget;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.item.BowItem;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.IIIII1111111I11l1l1I1l1I1lI1l;
import org.zenith.NumberSetting;
import org.zenith.IllIlII1l1IIII11lllll1III1;
import org.zenith.Module;

@ModuleInfo(name = "FastBow", description = "module.fastbow.description", category = ModuleCategory.COMBAT)
public final class FastBow extends Module {
   public static final FastBow llIIl1lIIlll1lI1llIl11l1111 = new FastBow();
   private static final int lI1IlIl1IIIlIIIIIIll = 3;
   private final NumberSetting charge = new NumberSetting(
      "module.fastBow.charge", 3.0F, 3.0F, 20.0F, 1.0F, "module.fastBow.charge.desc", "t"
   );
   private boolean Il1l11lll11lII1I11IllIll;
   private static final int __avt = __aetherealVaultGate();

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @EventTarget
   public void l1lll11l1l(IIIII1111111I11l1l1I1l1I1lI1l var1) {
      if (__avt == 23070) {
         if (GC.player != null && GC.world != null) {
            if (this.Il1l11lll11lII1I11IllIll) {
               this.Il1l11lll11lII1I11IllIll = false;
               this.lI1l1lIIIIl1l1IIIIl1111lIIl();
            } else if (GC.currentScreen == null && this.I1111I1lIIIl1IIlllI1lII11IIII()) {
               if (GC.player.isUsingItem()
                  && GC.player.getActiveItem().getItem() instanceof BowItem
                  && GC.player.getItemUseTime() >= this.charge.IlIIl1IIl1IlI1IIl1Il1()) {
                  GC.options.useKey.setPressed(false);
                  this.Il1l11lll11lII1I11IllIll = true;
               }
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private FastBow() {
   }

   private boolean I1111I1lIIIl1IIlllI1lII11IIII() {
      return IllIlII1l1IIII11lllll1III1.II1Il11l111II11IIl(KeyBindingHelper.getBoundKeyOf(GC.options.useKey));
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         super.onDisable();
         if (this.Il1l11lll11lII1I11IllIll) {
            this.Il1l11lll11lII1I11IllIll = false;
            this.lI1l1lIIIIl1l1IIIIl1111lIIl();
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private void lI1l1lIIIIl1l1IIIIl1111lIIl() {
      GC.options.useKey.setPressed(this.I1111I1lIIIl1IIlllI1lII11IIII());
   }
}
