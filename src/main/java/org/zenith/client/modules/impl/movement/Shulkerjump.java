package org.zenith.client.modules.impl.movement;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.screen.ShulkerBoxScreenHandler;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.Module;
import org.zenith.PlayerTickEvent;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "ShulkerJump", category = ModuleCategory.MOVEMENT, description = "module.shulkerjump.description")
@Allow2Generation(level = GenerationLevel.FAST)
public final class Shulkerjump extends Module {
   public static final Shulkerjump I1IIl1lIl1I1I1III1III1llI = new Shulkerjump();
   int IIl1111llIIIl1lII1lIlI = 0;
   boolean lI1IIIllI = false;
   private static final int __avt = __aetherealVaultGate();

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (__avt == 23070) {
         if (GC.player != null && GC.world != null) {
            if (GC.player.currentScreenHandler instanceof ShulkerBoxScreenHandler && !this.lI1IIIllI) {
               GC.options.jumpKey.setPressed(true);
               GC.player.closeHandledScreen();
               GC.player.addVelocity(0.0, 2.4, 0.0);
               this.lI1IIIllI = true;
               this.IIl1111llIIIl1lII1lIlI = 0;
            }

            if (this.lI1IIIllI) {
               if (this.IIl1111llIIIl1lII1lIlI >= 5) {
                  GC.player.closeHandledScreen();
                  GC.options.jumpKey.setPressed(false);
                  this.lI1IIIllI = false;
                  this.IIl1111llIIIl1lII1lIlI = 0;
               } else {
                  this.IIl1111llIIIl1lII1lIlI++;
               }
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }
}
