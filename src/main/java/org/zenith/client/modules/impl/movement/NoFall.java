package org.zenith.client.modules.impl.movement;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.OnGroundOnly;
import net.minecraft.network.packet.s2c.play.GameJoinS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerRespawnS2CPacket;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.SimulatedPlayerInput;
import org.zenith.IlI11lIIlIl1Il1I1lI;
import org.zenith.IlII11Il1lIllI1II;
import org.zenith.Module;
import org.zenith.PlayerTickEvent;
import org.zenith.PlayerInputEvent;
import org.zenith.PacketEvent;
import org.zenith.ModeSetting;
import org.zenith.lllll1l1I11I1Il1111IIl1I111I;

@ModuleInfo(name = "NoFall", description = "module.nofall.description", category = ModuleCategory.MOVEMENT)
public final class NoFall extends Module {
   public static final NoFall II1II1ll1I1 = new NoFall();
   private static final double I1llIIlI1II111 = 3.0;
   private final ModeSetting mode = new ModeSetting(
      "module.noFall.mode", "module.noFall.mode.desc", "module.noFall.mode.grim72", "module.noFall.mode.grim73"
   );
   private final IlI11lIIlIl1Il1I1lI lIl1lI11II1lII = new IlI11lIIlIl1Il1I1lI();
   private final IlI11lIIlIl1Il1I1lI l1I1llI11llIl = new IlI11lIIlIl1Il1I1lI();
   private boolean falling;
   private boolean lll11ll1l1I11I;
   private int l111IIl1llI;
   private boolean IIlII1ll1II1lI111II;
   private static final int __avt = __aetherealVaultGate();

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         this.reset();
         super.onEnable();
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         this.reset();
         super.onDisable();
      } else {
         throw new IllegalStateException();
      }
   }

   private boolean IlII1l1I11l1II11l1Il11() {
      return this.mode.lI1IlIl1I11II111l11l(0);
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (GC.player != null) {
         if (var1.l1IlIl1lllllllI1l1()) {
            if (this.l1IIIl1I1I1lI111lI()
               && var1.lII11l1II11lllI111I1l1I1l1() instanceof PlayerMoveC2SPacket var2
               && !IlII11Il1lIllI1II.I11I1lI1I1().contains(var2)
               && this.falling
               && var2.isOnGround()
               && this.l111IIl1llI == 0) {
               IlII11Il1lIllI1II.l1IIIIl1lII1IlIIIll1(new OnGroundOnly(true, false));
               this.lIl1lI11II1lII.reset();
               this.lll11ll1l1I11I = true;
            }
         } else if (!(var1.lII11l1II11lllI111I1l1I1l1() instanceof GameJoinS2CPacket) && !(var1.lII11l1II11lllI111I1l1I1l1() instanceof PlayerRespawnS2CPacket)
            )
          {
            if (var1.lII11l1II11lllI111I1l1I1l1() instanceof PlayerPositionLookS2CPacket) {
               GC.execute(() -> {
                  if (this.lll11ll1l1I11I) {
                     this.l111IIl1llI = 2;
                     this.lll11ll1l1I11I = false;
                  }
               });
            }
         } else {
            GC.execute(this::reset);
         }
      }
   }

   private void reset() {
      this.falling = false;
      this.lll11ll1l1I11I = false;
      this.l111IIl1llI = 0;
      if (this.IIlII1ll1II1lI111II) {
         lllll1l1I11I1Il1111IIl1I111I.IllIl11l111Il11IlI1Il(1.0F);
         this.IIlII1ll1II1lI111II = false;
      }
   }

   private boolean l1IIIl1I1I1lI111lI() {
      return this.mode.lI1IlIl1I11II111l11l(1);
   }

   private NoFall() {
   }

   @EventTarget
   public void onPlayerInput(PlayerInputEvent var1) {
      if (this.lll11ll1l1I11I || this.l111IIl1llI == 2) {
         var1.l1IIl11lI(false);
      } else if (this.l111IIl1llI == 1) {
         var1.l1IIl11lI(true);
      }
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (GC.player != null && GC.world != null) {
         this.falling = GC.player.fallDistance > 3.0;
         if (this.IlII1l1I11l1II11l1Il11()) {
            if (this.falling
               && !GC.player.isOnGround()
               && this.l1I1llI11llIl.IIIIlIllI1111I1lIl(200L)
               && SimulatedPlayerInput.HandRotationConfig(1).IIIlIIllI1I1lI111I11lIl1lIIl) {
               IlII11Il1lIllI1II.l1IIIIl1lII1IlIIIll1(new ClientCommandC2SPacket(GC.player, Mode.START_FALL_FLYING));
               IlII11Il1lIllI1II.l1IIIIl1lII1IlIIIll1(new ClientCommandC2SPacket(GC.player, Mode.START_FALL_FLYING));
               this.l1I1llI11llIl.reset();
               this.lIl1lI11II1lII.reset();
               this.lll11ll1l1I11I = true;
            }
         } else if (this.l111IIl1llI == 2) {
            lllll1l1I11I1Il1111IIl1I111I.IllIl11l111Il11IlI1Il(0.5F);
            this.IIlII1ll1II1lI111II = true;
         } else if (this.IIlII1ll1II1lI111II) {
            lllll1l1I11I1Il1111IIl1I111I.IllIl11l111Il11IlI1Il(1.0F);
            this.IIlII1ll1II1lI111II = false;
         }

         if (this.l111IIl1llI > 0) {
            this.l111IIl1llI--;
         }

         if (this.lIl1lI11II1lII.IIIIlIllI1111I1lIl(300L)) {
            this.lll11ll1l1I11I = false;
            this.l111IIl1llI = 0;
         }
      }
   }
}
