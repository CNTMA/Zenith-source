package org.zenith.client.modules.impl.combat;

import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.IIl1111llIIIl1lII1lIlI;
import org.zenith.ListSetting;
import org.zenith.NumberSetting;
import org.zenith.Module;

@ModuleInfo(name = "Reach", category = ModuleCategory.COMBAT, description = "module.reach.description")
public final class Reach extends Module {
   public static final Reach II1IIl1l1l1I = new Reach();
   private Runnable l1ll1I1111IlIIIlIlII11I1ll1lIl;
   private Runnable I1ll11Il111lIll1l;
   public final ListSetting mods = new ListSetting("module.reach.mods", "module.reach.mods.desc");
   public final ListSetting.II1Il11l111II11IIl l1Il1l1I1Il11Il1IlIl1l1 = new ListSetting.II1Il11l111II11IIl(
      this.mods, "module.reach.defoult", true
   );
   public final NumberSetting reach = new NumberSetting(
      "module.reach.reach", 3.0F, 3.0F, 6.0F, 0.05F, "module.reach.reach.desc", "b", this.l1Il1l1I1Il11Il1IlIl1l1::isEnabled, null
   );
   public final NumberSetting reachBlock = new NumberSetting(
      "module.reach.reachBlock", 3.0F, 3.0F, 20.0F, 0.05F, "module.reach.reachBlock.desc", "b", this.l1Il1l1I1Il11Il1IlIl1l1::isEnabled, null
   );
   private static final int __avt = __aetherealVaultGate();

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         if (this.l1ll1I1111IlIIIlIlII11I1ll1lIl != null) {
            this.l1ll1I1111IlIIIlIlII11I1ll1lIl.run();
            this.l1ll1I1111IlIIIlIlII11I1ll1lIl = null;
         }

         if (this.I1ll11Il111lIll1l != null) {
            this.I1ll11Il111lIll1l.run();
            this.I1ll11Il111lIll1l = null;
         }

         super.onDisable();
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private Reach() {
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         if (this.l1ll1I1111IlIIIlIlII11I1ll1lIl == null) {
            this.l1ll1I1111IlIIIlIlII11I1ll1lIl = IIl1111llIIIl1lII1lIlI.IIII1II1IIII11II1.II1Il11l111II11IIl(0, var1 -> {
               if (this.isEnabled() && this.l1Il1l1I1Il11Il1IlIl1l1.isEnabled() && this.reach.IlIIl1IIl1IlI1IIl1Il1() > var1.value) {
                  var1.value = this.reach.IlIIl1IIl1IlI1IIl1Il1();
               }
            });
         }

         if (this.I1ll11Il111lIll1l == null) {
            this.I1ll11Il111lIll1l = IIl1111llIIIl1lII1lIlI.IIll1llIllIl1.II1Il11l111II11IIl(0, var1 -> {
               if (this.isEnabled() && this.l1Il1l1I1Il11Il1IlIl1l1.isEnabled() && this.reachBlock.IlIIl1IIl1IlI1IIl1Il1() > var1.value) {
                  var1.value = this.reachBlock.IlIIl1IIl1IlI1IIl1Il1();
               }
            });
         }

         super.onEnable();
      } else {
         throw new IllegalStateException();
      }
   }
}
