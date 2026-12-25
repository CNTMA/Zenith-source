package org.zenith.client.modules.impl.movement;

import com.darkmagician6.eventapi.EventTarget;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import lombok.Generated;
import net.minecraft.network.OffThreadException;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ChatMessageC2SPacket;
import net.minecraft.network.packet.c2s.play.CommandExecutionC2SPacket;
import net.minecraft.network.packet.s2c.common.DisconnectS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityVelocityUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.HealthUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.PreRenderTickEvent;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.IlI11lIIlIl1Il1I1lI;
import org.zenith.NumberSetting;
import org.zenith.Module;
import org.zenith.PacketEvent;
import org.zenith.client.modules.impl.combat.Backtrack;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "Velocity", category = ModuleCategory.MOVEMENT, description = "module.velocity.description")
@Allow2Generation(level = GenerationLevel.FAST)
public final class Velocity extends Module {
   public static final Velocity llIl1l1I1ll1I11Il1I1 = new Velocity();
   private static final long lI11Il1IIIIl1l111II111I1IIl11 = 2000L;
   private final NumberSetting delay = new NumberSetting(
      "module.backtrack.delay", 300.0F, 50.0F, 1000.0F, 50.0F, "module.backtrack.delay.desc", "ms"
   );
   private final Queue<Velocity.II1Il11l111II11IIl> lIl1IlI1l1111l1IIII11I = new ConcurrentLinkedQueue<>();
   private final IlI11lIIlIl1Il1I1lI Il1IllIIlI11 = new IlI11lIIlIl1Il1I1lI();
   private boolean Il111l11ll11IIl11Ill1l1IlIl;
   private boolean Il1l11II1l1ll1;
   private long ll1Ill1I1ll1I1I1IIII1I1lll1;
   private final AtomicBoolean IlIl1IIll = new AtomicBoolean();
   private static final int __avt = __aetherealVaultGate();

   private boolean lI1IlIl1I11II111l11l(Packet<?> var1) {
      return GC.player != null && var1 instanceof EntityVelocityUpdateS2CPacket var2 && var2.getEntityId() == GC.player.getId();
   }

   static void olIn1lii() {
   }

   @EventTarget
   public void onPreRenderTick(PreRenderTickEvent var1) {
      if (GC.world == null || GC.player == null) {
         this.lIl1IlI1l1111l1IIII11I.clear();
         this.Il111l11ll11IIl11Ill1l1IlIl = false;
      }

      if (this.Il111l11ll11IIl11Ill1l1IlIl && !this.lIl1IlI1l1111l1IIII11I.isEmpty()) {
         boolean var2 = GC.player != null && GC.player.isOnGround();
         boolean var3 = this.Il1IllIIlI11.IIIIlIllI1111I1lIl((long)this.delay.IlIIl1IIl1IlI1IIl1Il1());
         if (var2 || var3) {
            this.lllIlIIlIl();
         }
      }

      if (this.Il1l11II1l1ll1) {
         this.Il1l11II1l1ll1 = false;
         this.lllIlIIlIl();
         super.onDisable();
      }
   }

   private Velocity() {
   }

   private void lllIlIIlIl() {
      while (!this.lIl1IlI1l1111l1IIII11I.isEmpty()) {
         Velocity.II1Il11l111II11IIl var1 = this.lIl1IlI1l1111l1IIII11I.poll();
         if (var1 != null) {
            try {
               var1.lII11l1II11lllI111I1l1I1l1().apply(GC.getNetworkHandler());
            } catch (Throwable var3) {
               if (!(var3 instanceof ClassCastException) && !(var3 instanceof OffThreadException)) {
                  var3.printStackTrace();
               }
            }
         }
      }

      this.Il111l11ll11IIl11Ill1l1IlIl = false;
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         this.Il1l11II1l1ll1 = false;
         if (Backtrack.I1l1ll1IllllI.isEnabled()) {
            I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Не работает с ReachV3");
         }

         super.onEnable();
      } else {
         throw new IllegalStateException();
      }
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (Backtrack.I1l1ll1IllllI.isEnabled()) {
         if (this.IlIl1IIll.compareAndSet(false, true)) {
            GC.execute(() -> {
               this.IlIl1IIll.set(false);
               if (this.isEnabled() && Backtrack.I1l1ll1IllllI.isEnabled()) {
                  I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Не работает с ReachV3");
                  this.setToggled(false);
               }
            });
         }
      } else if (var1.Ill1ll1I11l1lllIIl()) {
         try {
            Packet var2 = var1.lII11l1II11lllI111I1l1I1l1();
            if (var2 instanceof DisconnectS2CPacket) {
               this.lllIlIIlIl();
               return;
            }

            if (var2 instanceof PlayerPositionLookS2CPacket) {
               this.lllIlIIlIl();
               this.ll1Ill1I1ll1I1I1IIII1I1lll1 = System.currentTimeMillis() + 2000L;
               return;
            }

            if (GC.player == null || GC.world == null) {
               return;
            }

            if (System.currentTimeMillis() < this.ll1Ill1I1ll1I1I1IIII1I1lll1) {
               return;
            }

            if (!this.Il111l11ll11IIl11Ill1l1IlIl) {
               if (!this.lI1IlIl1I11II111l11l(var2) || GC.player.isOnGround()) {
                  return;
               }

               this.Il111l11ll11IIl11Ill1l1IlIl = true;
               this.Il1IllIIlI11.reset();
            }

            if (var2 instanceof ChatMessageC2SPacket
               || var2 instanceof HealthUpdateS2CPacket
               || var2 instanceof PlaySoundS2CPacket
               || var2 instanceof GameMessageS2CPacket
               || var2 instanceof CommandExecutionC2SPacket) {
               return;
            }

            var1.cancel();
            this.lIl1IlI1l1111l1IIII11I.add(new Velocity.II1Il11l111II11IIl(var2));
         } catch (Exception var3) {
            var3.printStackTrace();
         }
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         this.Il1l11II1l1ll1 = true;
      } else {
         throw new IllegalStateException();
      }
   }

   public static class II1Il11l111II11IIl {
      private final Packet<?> lIIlIl11l11lIIII1I;
      private final long time;
      private static final int __avt = 23070;

      public II1Il11l111II11IIl(Packet<?> var1) {
         this.lIIlIl11l11lIIII1I = var1;
         this.time = System.currentTimeMillis();
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Generated
      public long getTime() {
         return this.time;
      }

      @Generated
      public Packet<?> lI111lIlII1IIlllIl1I1ll11lIl() {
         if (__avt == 23070) {
            return this.lIIlIl11l11lIIII1I;
         } else {
            throw new IllegalStateException();
         }
      }

      public Packet<ClientPlayPacketListener> lII11l1II11lllI111I1l1I1l1() {
         if (__avt == 23070) {
            return (Packet<ClientPlayPacketListener>)this.lIIlIl11l11lIIII1I;
         } else {
            throw new IllegalStateException();
         }
      }
   }
}
