package org.zenith.client.modules.impl.movement;

import com.darkmagician6.eventapi.EventTarget;
import java.util.List;
import java.util.Objects;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.ListSetting;
import org.zenith.Module;
import org.zenith.PlayerTickEvent;

@ModuleInfo(name = "NoDelay", description = "module.nodelay.description", category = ModuleCategory.MOVEMENT)
public final class NoDelay extends Module {
   private final ListSetting l11l11l111l1lII = ListSetting.II1Il11l111II11IIl(
      "module.noDelay.ignoreSetting",
      "module.noDelay.ignoreSetting.desc",
      List.of("module.noDelay.ignoreSetting.jump", "module.noDelay.ignoreSetting.use", "module.noDelay.ignoreSetting.break")
   );
   public static final NoDelay l1I1II111I = new NoDelay();
   private static final int __avt = __aetherealVaultGate();

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (__avt == 23070) {
         if (this.l11l11l111l1lII.EmoteManager(2)) {
            GC.interactionManager.blockBreakingCooldown = 0;
         }

         if (this.l11l11l111l1lII.EmoteManager(0)) {
            Objects.requireNonNull(GC.player).jumpingCooldown = 0;
         }

         if (this.l11l11l111l1lII.EmoteManager(1)) {
            GC.itemUseCooldown = 0;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private NoDelay() {
   }
}
