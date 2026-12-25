package org.zenith.client.modules.impl.misc;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.client.gui.screen.DeathScreen;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.Module;
import org.zenith.PlayerTickEvent;

@ModuleInfo(name = "AutoRespawn", category = ModuleCategory.MISC, description = "module.autorespawn.description")
public final class AutoRespawn extends Module {
   public static final AutoRespawn llII1IIlI11III1I1 = new AutoRespawn();
   private static final int __avt = __aetherealVaultGate();

   private AutoRespawn() {
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (__avt == 23070) {
         if (GC.player != null && GC.world != null) {
            if (GC.currentScreen instanceof DeathScreen && GC.player.deathTime > 5) {
               GC.player.requestRespawn();
               GC.setScreen(null);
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
