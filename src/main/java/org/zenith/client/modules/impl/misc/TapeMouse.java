package org.zenith.client.modules.impl.misc;

import com.darkmagician6.eventapi.EventTarget;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.IlI11lIIlIl1Il1I1lI;
import org.zenith.NumberSetting;
import org.zenith.Module;
import org.zenith.PlayerTickEvent;
import org.zenith.ModeSetting;

@ModuleInfo(name = "TapeMouse", category = ModuleCategory.MISC, description = "module.tapemouse.description")
public final class TapeMouse extends Module {
   public static final TapeMouse I1l1111III = new TapeMouse();
   private final ModeSetting mouseButton = new ModeSetting(
      "module.tapeMouse.mouseButton", "module.tapeMouse.mouseButton.desc", "module.tapeMouse.right", "module.tapeMouse.left"
   );
   private final NumberSetting delay = new NumberSetting(
      "module.tapeMouse.delay", 100.0F, 0.0F, 1000.0F, 10.0F, "module.tapeMouse.delay.desc", "ms"
   );
   private final IlI11lIIlIl1Il1I1lI IIlll1II1ll1II1I = new IlI11lIIlIl1Il1I1lI();
   private static final int __avt = __aetherealVaultGate();

   private TapeMouse() {
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (__avt == 23070) {
         if (GC.player != null && GC.world != null && GC.currentScreen == null) {
            if (!this.IIlll1II1ll1II1I.IIIIlIllI1111I1lIl((long)this.delay.IlIIl1IIl1IlI1IIl1Il1())) {
               this.II1IllII1l1I();
            } else {
               this.II1IllII1l1I();
               this.l1I1IlllIlI(this.lIIllllllI11Ill());
               this.IIlll1II1ll1II1I.reset();
            }
         } else {
            this.II1IllII1l1I();
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private void II1IllII1l1I() {
      GC.options.useKey.setPressed(false);
      GC.options.attackKey.setPressed(false);
   }

   private KeyBinding lIIllllllI11Ill() {
      return this.mouseButton.lI1IlIl1I11II111l11l(0) ? GC.options.useKey : GC.options.attackKey;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void l1I1IlllIlI(KeyBinding var1) {
      var1.setPressed(true);
      KeyBinding.onKeyPressed(KeyBindingHelper.getBoundKeyOf(var1));
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         this.II1IllII1l1I();
         super.onDisable();
      } else {
         throw new IllegalStateException();
      }
   }
}
