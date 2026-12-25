package org.zenith.client.modules.impl.movement;

import com.darkmagician6.eventapi.EventTarget;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.IllIlII1l1IIII11lllll1III1;
import org.zenith.Module;
import org.zenith.BooleanSetting;
import org.zenith.PlayerTickEvent;
import org.zenith.AttackEntityEvent;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "AutoSprint", category = ModuleCategory.MOVEMENT, description = "module.autosprint.description")
@Allow2Generation(level = GenerationLevel.FAST)
public final class AutoSprint extends Module {
   public static final AutoSprint Il1II1I1Illlll = new AutoSprint();
   private final BooleanSetting keepSwing = new BooleanSetting("module.autoSprint.keepSwing", "module.autoSprint.keepSwing.desc", false);
   private boolean sprint = false;
   private static final int __avt = __aetherealVaultGate();

   public void onUpdate() {
   }

   @EventTarget
   public void onAttackEntity(AttackEntityEvent var1) {
      if (this.keepSwing.isEnabled()) {
         if (var1.l1I1l11llIIlIIl111l1lllI1I() == AttackEntityEvent.II1Il11l111II11IIl.I1l111l1ll11lIl1lIl) {
            this.sprint = GC.player.isSprinting();
         } else if (this.sprint) {
            GC.player.setSprinting(true);
         }
      }
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      GC.options.sprintKey.setPressed(true);
      if (this.keepSwing.isEnabled() && GC.player != null && GC.player.isSubmergedInWater()) {
         GC.player.setSwimming(true);
      }
   }

   private AutoSprint() {
   }

   public double l1lIIIlIllIlII1IIIlII1l1l1() {
      return 1.0;
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         super.onEnable();
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public boolean II1l1l1lI1111() {
      if (__avt == 23070) {
         return this.keepSwing.isEnabled();
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public void onDisable() {
      super.onDisable();
      if (GC.options != null && !IllIlII1l1IIII11lllll1III1.II1Il11l111II11IIl(KeyBindingHelper.getBoundKeyOf(GC.options.sprintKey))) {
         GC.options.sprintKey.setPressed(false);
      }
   }
}
