package org.zenith.client.modules.impl.combat;

import com.darkmagician6.eventapi.EventTarget;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import lombok.Generated;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.network.OffThreadException;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ChatMessageC2SPacket;
import net.minecraft.network.packet.c2s.play.CommandExecutionC2SPacket;
import net.minecraft.network.packet.s2c.common.DisconnectS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityPositionS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityPositionSyncS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityS2CPacket;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.HealthUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.zenith.PreRenderTickEvent;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.PlayerTickEndEvent;
import org.zenith.IlI11lIIlIl1Il1I1lI;
import org.zenith.NumberSetting;
import org.zenith.Module;
import org.zenith.l1l1IIlI11l11I1l1l;
import org.zenith.BooleanSetting;
import org.zenith.PlayerTickEvent;
import org.zenith.PacketEvent;
import org.zenith.Render3DEvent;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "ReachV3", description = "module.backtrack.description", category = ModuleCategory.COMBAT)
@Allow2Generation(level = GenerationLevel.FAST)
public final class Backtrack extends Module {
   public static final Backtrack I1l1ll1IllllI = new Backtrack();
   private final NumberSetting delay = new NumberSetting(
      "module.backtrack.delay", 300.0F, 50.0F, 1000.0F, 50.0F, "module.backtrack.delay.desc", "ms"
   );
   private final BooleanSetting renderBox = new BooleanSetting("module.backtrack.renderBox", "module.backtrack.renderBox.desc", true);
   private static final int IIIII1I1IIIl11l1 = Integer.MIN_VALUE;
   private final Queue<Backtrack.II1Il11l111II11IIl> IIlI111I1l1I1Il1II1lIllII = new ConcurrentLinkedQueue<>();
   private Vec3d IllIIllllIlI11l11IIlI = null;
   private volatile int lIlI1IlIl11ll1IIllIII11l1 = Integer.MIN_VALUE;
   private Vec3d I1l1lIl1l1lllIII1II1 = null;
   private IlI11lIIlIl1Il1I1lI l1I1lII1I1l11lllII1I11 = new IlI11lIIlIl1Il1I1lI();
   private final IlI11lIIlIl1Il1I1lI l1llllIll11ll1I11llI = new IlI11lIIlIl1Il1I1lI();
   private final IlI11lIIlIl1Il1I1lI Il111Il1Il1I = new IlI11lIIlIl1Il1I1lI();
   private Box I1IIllI11IIlIlI = null;
   private static final int __avt = __aetherealVaultGate();

   private void l11IllI1I11(LivingEntity var1) {
      Vec3d var2 = var1.getTrackedPosition().getPos();

      for (Backtrack.II1Il11l111II11IIl var4 : this.IIlI111I1l1I1Il1II1lIllII) {
         Vec3d var5 = this.II1Il11l111II11IIl(var4.lII11l1II11lllI111I1l1I1l1(), var1, var2);
         if (var5 != null) {
            var2 = var5;
         }
      }

      this.IllIIllllIlI11l11IIlI = var2;
      this.I1l1lIl1l1lllIII1II1 = var2;
      this.lIlI1IlIl11ll1IIllIII11l1 = var1.getId();
   }

   private LivingEntity l1IlI11ll1l11II11() {
      return TriggerBot.llI1l11l11IllI1I1I1l1lI11lII.l1IlI11ll1l11II11() != null
         ? TriggerBot.llI1l11l11IllI1I1I1l1lI11lII.l1IlI11ll1l11II11()
         : Aura.lIII11IlIIIlIIl1llllI11I.l1IlI11ll1l11II11();
   }

   private void II1Il11l111II11IIl(Backtrack.II1Il11l111II11IIl var1) {
      try {
         var1.lII11l1II11lllI111I1l1I1l1().apply(GC.getNetworkHandler());
      } catch (OffThreadException var3) {
      } catch (ClassCastException var4) {
      } catch (Throwable var5) {
         var5.printStackTrace();
      }
   }

   @Generated
   public Vec3d IllIll1II1IIll1l1IlII1() {
      return this.IllIIllllIlI11l11IIlI;
   }

   @EventTarget
   public void onRender3D(Render3DEvent var1) {
      if (this.I1IIllI11IIlIlI != null && this.renderBox.isEnabled()) {
         l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(this.I1IIllI11IIlIlI, -1, 1.0F);
      }
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      LivingEntity var2 = this.l1IlI11ll1l11II11();
      if (var2 == null) {
         this.l1I1l11I1ll1IIlllIl11111l11lI();
      } else {
         if (this.IllIIllllIlI11l11IIlI == null || var2.getId() != this.lIlI1IlIl11ll1IIllIII11l1 || this.l1I1lII1I1l11lllII1I11.IIIIlIllI1111I1lIl(1000L)) {
            this.l11IllI1I11(var2);
         }

         Vec3d var3 = this.IllIIllllIlI11l11IIlI;
         this.I1IIllI11IIlIlI = var3 != null ? var2.dimensions.getBoxAt(var3) : null;
      }
   }

   @EventTarget(4)
   public void onPacket(PacketEvent var1) {
      if (var1.Ill1ll1I11l1lllIIl() && !var1.isCancelled()) {
         if (this.l1I1lII1I1l11lllII1I11 == null) {
            this.l1I1lII1I1l11lllII1I11 = new IlI11lIIlIl1Il1I1lI();
         }

         try {
            Packet var2 = var1.lII11l1II11lllI111I1l1I1l1();
            if (var2 instanceof DisconnectS2CPacket || var2 instanceof PlayerPositionLookS2CPacket) {
               this.l1llllIll11ll1I11llI.reset();
               this.Il111Il1Il1I.reset();
            }

            LivingEntity var3 = GC.world == null ? null : this.l1IlI11ll1l11II11();
            Vec3d var4 = null;
            if (var3 != null) {
               if (var3.getId() != this.lIlI1IlIl11ll1IIllIII11l1 || this.IllIIllllIlI11l11IIlI == null) {
                  this.l11IllI1I11(var3);
               }

               Vec3d var5 = this.IllIIllllIlI11l11IIlI;
               Vec3d var6 = var5 == null ? null : this.II1Il11l111II11IIl(var2, var3, var5);
               if (var6 != null) {
                  this.IllIIllllIlI11l11IIlI = var6;
                  var4 = var6;
                  this.l1I1lII1I1l11lllII1I11.reset();
               }
            }

            if (this.IIlI111I1l1I1Il1II1lIllII.isEmpty()
               && (!this.l1llllIll11ll1I11llI.IIIIlIllI1111I1lIl(200L) || GC.world == null || var3 == null || !this.Il111Il1Il1I.IIIIlIllI1111I1lIl(200L))) {
               return;
            }

            if (var2 instanceof ChatMessageC2SPacket
               || var2 instanceof HealthUpdateS2CPacket
               || var2 instanceof PlaySoundS2CPacket
               || var2 instanceof GameMessageS2CPacket
               || var2 instanceof CommandExecutionC2SPacket) {
               return;
            }

            var1.cancel();
            this.IIlI111I1l1I1Il1II1lIllII.add(new Backtrack.II1Il11l111II11IIl(var2, var4, var4 != null ? var3.getId() : Integer.MIN_VALUE));
            if (!this.isEnabled()) {
               this.releaseAll();
            }
         } catch (Exception var7) {
            var7.printStackTrace();
         }
      }
   }

   @Generated
   public void Ill111IlI11l(Vec3d var1) {
      this.IllIIllllIlI11l11IIlI = var1;
   }

   @EventTarget
   public void onPreRenderTick(PreRenderTickEvent var1) {
      long var2 = System.currentTimeMillis();
      if (GC.world == null || GC.player == null) {
         this.IIlI111I1l1I1Il1II1lIllII.clear();
      }

      try {
         synchronized (this.IIlI111I1l1I1Il1II1lIllII) {
            this.IIlI111I1l1I1Il1II1lIllII.removeIf(var3 -> {
               boolean var4 = (float)(var2 - var3.getTime()) >= this.delay.IlIIl1IIl1IlI1IIl1Il1();
               boolean var5 = var3.I1lIlllIII1l1lIIlI1Il();
               if (!var4 && this.l1llllIll11ll1I11llI.IIIIlIllI1111I1lIl(200L) && !var5 && GC.world != null && this.l1IlI11ll1l11II11() != null) {
                  return false;
               }

               this.II1Il11l111II11IIl(var3);
               return true;
            });
         }
      } catch (Exception var7) {
         var7.printStackTrace();
      }
   }

   public void Animation(Vec3d var1) {
      if (var1 != null && !this.IIlI111I1l1I1Il1II1lIllII.isEmpty()) {
         for (Backtrack.II1Il11l111II11IIl var3 : this.IIlI111I1l1I1Il1II1lIllII) {
            var3.II1Il11I11lIlII1I1l11lIlIIl1l(true);
            if (var3.l111l1lIIl111lI1ll1llIlIlI() != null && var3.l111l1lIIl111lI1ll1llIlIlI().equals(var1)) {
               break;
            }
         }
      }
   }

   private void II1Il11l111II11IIl(Vec3d var1) {
   }

   private void releaseAll() {
      if (__avt == 23070) {
         synchronized (this.IIlI111I1l1I1Il1II1lIllII) {
            if (GC.getNetworkHandler() == null) {
               this.IIlI111I1l1I1Il1II1lIllII.clear();
            }

            Backtrack.II1Il11l111II11IIl var2;
            while ((var2 = this.IIlI111I1l1I1Il1II1lIllII.poll()) != null) {
               this.II1Il11l111II11IIl(var2);
            }

            this.l1I1l11I1ll1IIlllIl11111l11lI();
         }
      } else {
         throw new IllegalStateException();
      }
   }

   @EventTarget
   public void onPlayerTickEnd(PlayerTickEndEvent var1) {
      LivingEntity var2 = this.l1IlI11ll1l11II11();
      if (GC.player != null && var2 != null) {
         int var3 = var2.getId();
         Vec3d var4 = GC.player.getCameraPosVec(1.0F);
         Box var5 = GC.player.getBoundingBox();
         Backtrack.II1Il11l111II11IIl var6 = null;
         Backtrack.II1Il11l111II11IIl var7 = null;
         int var8 = 0;

         for (Backtrack.II1Il11l111II11IIl var10 : this.IIlI111I1l1I1Il1II1lIllII) {
            if (var10.l111l1lIIl111lI1ll1llIlIlI() != null
               && var10.llllI1IlIIl1I11lIIIl11lIlI() == var3
               && var2.dimensions.getBoxAt(var10.l111l1lIIl111lI1ll1llIlIlI()).intersects(GC.player.getBoundingBox())) {
               var7 = var10;
               if (var8 > 0) {
                  break;
               }

               var8++;
            }
         }

         if (var7 != null) {
            var6 = var7;
         } else {
            double var17 = Double.POSITIVE_INFINITY;
            Backtrack.II1Il11l111II11IIl var11 = null;

            for (Backtrack.II1Il11l111II11IIl var13 : this.IIlI111I1l1I1Il1II1lIllII) {
               if (var13.l111l1lIIl111lI1ll1llIlIlI() != null && var13.llllI1IlIIl1I11lIIIl11lIlI() == var3) {
                  double var14 = GC.player.squaredDistanceTo(var13.IIl1ll1I1I1ll11lI);
                  if (var14 < var17) {
                     var17 = var14;
                     var11 = var13;
                  }
               }
            }

            var6 = var11;
         }

         Vec3d var18 = var6 != null ? var6.l111l1lIIl111lI1ll1llIlIlI() : null;
         this.I1l1lIl1l1lllIII1II1 = var18;
         this.Animation(var18);
      } else {
         this.I1l1lIl1l1lllIII1II1 = null;
      }
   }

   private Vec3d II1Il11l111II11IIl(Packet<?> var1, Entity var2, Vec3d var3) {
      int var4 = var2.getId();
      if (var1 instanceof EntityPositionS2CPacket var5 && var5.entityId() == var4) {
         return var5.change().position();
      } else if (var1 instanceof EntityPositionSyncS2CPacket var6 && var6.id() == var4) {
         return var6.values().position();
      } else {
         return var1 instanceof EntityS2CPacket var7 && var7.id == var4
            ? var3.add(var7.getDeltaX() / 4096.0, var7.getDeltaY() / 4096.0, var7.getDeltaZ() / 4096.0)
            : null;
      }
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         super.onDisable();
         if (GC.isOnThread()) {
            this.releaseAll();
         } else {
            GC.execute(this::releaseAll);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private void l1I1l11I1ll1IIlllIl11111l11lI() {
      this.IllIIllllIlI11l11IIlI = null;
      this.lIlI1IlIl11ll1IIllIII11l1 = Integer.MIN_VALUE;
      this.I1IIllI11IIlIlI = null;
      this.I1l1lIl1l1lllIII1II1 = null;
   }

   @Generated
   public Vec3d Illl1III1I1IIIIlll1III11Ill() {
      return this.I1l1lIl1l1lllIII1II1;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static class II1Il11l111II11IIl {
      private final Packet<?> I1I1I1llI;
      private final long time;
      private final Vec3d IIl1ll1I1I1ll11lI;
      private final int ll1I1Il1l1lI1IIIl1I1llIllI11;
      private boolean IIIlIII11lI11l11IlIl;
      private static final int __avt = 23070;

      public II1Il11l111II11IIl(Packet<?> var1, Vec3d var2) {
         this(var1, var2, Integer.MIN_VALUE);
      }

      @Generated
      public long getTime() {
         return this.time;
      }

      @Generated
      public Vec3d l111l1lIIl111lI1ll1llIlIlI() {
         return this.IIl1ll1I1I1ll11lI;
      }

      @Generated
      public Packet<?> lI111lIlII1IIlllIl1I1ll11lIl() {
         if (__avt == 23070) {
            return this.I1I1I1llI;
         } else {
            throw new IllegalStateException();
         }
      }

      public Packet<ClientPlayPacketListener> lII11l1II11lllI111I1l1I1l1() {
         if (__avt == 23070) {
            return (Packet<ClientPlayPacketListener>)this.I1I1I1llI;
         } else {
            throw new IllegalStateException();
         }
      }

      @Generated
      public boolean I1lIlllIII1l1lIIlI1Il() {
         return this.IIIlIII11lI11l11IlIl;
      }

      @Generated
      public int llllI1IlIIl1I11lIIIl11lIlI() {
         return this.ll1I1Il1l1lI1IIIl1I1llIllI11;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public II1Il11l111II11IIl(Packet<?> var1, Vec3d var2, int var3) {
         this.I1I1I1llI = var1;
         this.time = System.currentTimeMillis();
         this.IIl1ll1I1I1ll11lI = var2;
         this.ll1I1Il1l1lI1IIIl1I1llIllI11 = var3;
         this.IIIlIII11lI11l11IlIl = false;
      }

      @Generated
      public void II1Il11I11lIlII1I1l11lIlIIl1l(boolean var1) {
         this.IIIlIII11lI11l11IlIl = var1;
      }
   }
}
