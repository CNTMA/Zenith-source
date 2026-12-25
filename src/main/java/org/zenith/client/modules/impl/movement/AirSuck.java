package org.zenith.client.modules.impl.movement;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.Full;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.OnGroundOnly;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.PositionAndOnGround;
import net.minecraft.util.math.Vec3d;
import org.zenith.I1I1l1I11l;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.PlayerTickEndEvent;
import org.zenith.IllIlII1l1IIII11lllll1III1;
import org.zenith.Module;
import org.zenith.BooleanSetting;
import org.zenith.ClientTickEvent;
import org.zenith.PlayerTickEvent;
import org.zenith.PacketEvent;
import org.zenith.ModeSetting;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "AirStuck", description = "module.airsuck.description", category = ModuleCategory.MOVEMENT)
@Allow2Generation(level = GenerationLevel.FAST)
public final class AirSuck extends Module {
   public static final AirSuck Il11l1lll111lI = new AirSuck();
   private final BooleanSetting onlyFalling = new BooleanSetting("module.airStuck.onlyFalling", "module.airStuck.onlyFalling.desc", false);
   private final ModeSetting mode = new ModeSetting(
      "module.airSuck.mode", "module.airSuck.mode.desc", "1.21.4", "1.17.1"
   );
   private Vec3d lII1Il11Il = Vec3d.ZERO;
   private boolean frozen;
   private boolean IIIlIllII1l11l1IllIl11I111III;
   private static final int __avt = __aetherealVaultGate();

   @Override
   public void onDisable() {
      super.onDisable();
      if (GC.player != null) {
         if (!GC.player.isOnGround() && this.llll11IIII() && this.lII1Il11Il != null) {
            GC.player.setVelocity(this.lII1Il11Il);
         }

         GC.player.setNoGravity(false);
      }
   }

   @EventTarget
   public void onClientTick(ClientTickEvent var1) {
      if (__avt == 23070) {
         if (GC.player != null) {
            if (!this.llll11IIII()) {
               this.frozen = false;
               GC.player.setNoGravity(false);
            } else {
               if (!this.frozen) {
                  this.frozen = true;
                  this.IIIlIllII1l11l1IllIl11I111III = GC.player.isOnGround();
               }

               GC.player.setVelocity(Vec3d.ZERO);
               GC.player.setNoGravity(true);
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public void onEnable() {
      super.onEnable();
      if (GC.player != null) {
         this.lII1Il11Il = GC.player.getVelocity();
         this.frozen = false;
         if (this.llll11IIII()) {
            GC.player.setNoGravity(true);
         }
      }
   }

   public boolean llll11IIII(boolean var1) {
      return false;
   }

   @EventTarget
   public void II1Il11l111II11IIl(I1I1l1I11l var1) {
      if (__avt == 23070) {
         if (this.llll11IIII()) {
            var1.l1I1IlllIlI(Vec3d.ZERO);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (GC.player != null && this.llll11IIII()) {
         if (this.Ill1II1lI1Il11IIIIIl1I1lllI()) {
            if (var1.lII11l1II11lllI111I1l1I1l1() instanceof PlayerMoveC2SPacket) {
               var1.setCancelled(true);
            }
         } else if (var1.lII11l1II11lllI111I1l1I1l1() instanceof PositionAndOnGround
            || var1.lII11l1II11lllI111I1l1I1l1() instanceof Full
            || var1.lII11l1II11lllI111I1l1I1l1() instanceof OnGroundOnly) {
            var1.setCancelled(true);
         }
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private boolean llll11IIII() {
      return GC.player != null && (!this.onlyFalling.isEnabled() || !GC.player.isOnGround() && GC.player.fallDistance > 0.0);
   }

   public void ll1IllllIl111lI1l1II1IlIII() {
      this.onEnable();
   }

   private boolean Ill1II1lI1Il11IIIIIl1I1lllI() {
      return this.mode.lIl11IlII1Ill111llIll("1.21.4");
   }

   private AirSuck() {
   }

   @EventTarget
   public void onPlayerTickEnd(PlayerTickEndEvent var1) {
      if (GC.player != null && this.frozen && this.IIIlIllII1l11l1IllIl11I111III && this.llll11IIII()) {
         GC.player.setOnGround(true);
      }
   }

   @EventTarget(0)
   public void onPlayerTick(PlayerTickEvent var1) {
      if (GC.player != null && !this.Ill1II1lI1Il11IIIIIl1I1lllI() && this.llll11IIII()) {
         if (Math.abs(Gy.PotionItemFilter().I1IIIII1IIlIIllIlI1I1l1l1lIII().I1lIlI1lI11I1lIIII() - GC.player.lastYawClient) != 0.0F
            || Math.abs(Gy.PotionItemFilter().I1IIIII1IIlIIllIlI1I1l1l1lIII().lIl11l1I1lllI1I1l() - GC.player.lastPitchClient) != 0.0F) {
            IllIlII1l1IIII11lllll1III1.II1Il11l111II11IIl(0.0, Gy.PotionItemFilter().I1IIIII1IIlIIllIlI1I1l1l1lIII());
         }
      }
   }
}
