package org.zenith.client.modules.impl.movement;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.entity.Entity;
import net.minecraft.entity.vehicle.BoatEntity;
import net.minecraft.util.math.Box;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.Module;
import org.zenith.PlayerTickEvent;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "BoatLongJump", category = ModuleCategory.MOVEMENT, description = "module.boatlongjump.description")
@Allow2Generation(level = GenerationLevel.FAST)
public final class BoatLongJump extends Module {
   public static final BoatLongJump llIIl1l1I1lIl1ll1Ill1lI11I = new BoatLongJump();
   private boolean llIllll1IIIIII1IllI11I1IlII = false;
   private static final int __avt = __aetherealVaultGate();

   private BoatLongJump() {
   }

   private Entity IIllII1lII1l11IIlI1111() {
      if (__avt == 23070) {
         Box var1 = GC.player.getBoundingBox().expand(1.0);

         for (Entity var3 : GC.world.getEntities()) {
            if (var3 instanceof BoatEntity var4 && !var4.hasPassenger(GC.player) && var4.getBoundingBox().intersects(var1)) {
               return var4;
            }
         }

         return null;
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (__avt == 23070) {
         if (GC.player != null && GC.world != null) {
            if (GC.player.getVehicle() == null) {
               if (GC.player.isOnGround()) {
                  if (GC.options.jumpKey.isPressed() && !this.llIllll1IIIIII1IllI11I1IlII && GC.player.isSprinting() && this.IIllII1lII1l11IIlI1111() != null) {
                     float var2 = GC.player.getYaw();
                     double var3 = GC.player.getVelocity().x + -Math.sin(Math.toRadians(var2)) * 0.9F;
                     double var5 = GC.player.getVelocity().z + Math.cos(Math.toRadians(var2)) * 0.9F;
                     GC.player.setVelocity(var3, GC.player.getVelocity().y, var5);
                     this.llIllll1IIIIII1IllI11I1IlII = true;
                  }
               } else {
                  this.llIllll1IIIIII1IllI11I1IlII = false;
               }
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public void onDisable() {
      this.llIllll1IIIIII1IllI11I1IlII = false;
      super.onDisable();
   }
}
