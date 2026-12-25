package org.zenith.client.modules.impl.combat;

import com.darkmagician6.eventapi.EventTarget;
import java.lang.runtime.ObjectMethods;
import java.util.HashSet;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import net.minecraft.entity.ItemEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.common.ResourcePackStatusC2SPacket;
import net.minecraft.network.packet.c2s.play.ChatMessageC2SPacket;
import net.minecraft.network.packet.c2s.play.CommandExecutionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.s2c.common.DisconnectS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.zenith.PreRenderTickEvent;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.IIlI11l1lll1l1II1;
import org.zenith.NumberSetting;
import org.zenith.Module;
import org.zenith.lll111IIIlI1Il1l1Ill1Il1l;
import org.zenith.PacketEvent;

@ModuleInfo(name = "Blink", description = "module.blink.description", category = ModuleCategory.COMBAT)
public final class Blink extends Module {
   public static final Blink II1I1I1lIlIIIIIlIlIlI = new Blink();
   private static final long lIll1I1I1I1 = 1000L;
   private static final double IlIIlIII11I1I1llI1lI1IIll = 1.5;
   private final NumberSetting packetsPerSecond = new NumberSetting(
      "module.blink.packetsPerSecond", 283.0F, 1.0F, 500.0F, 1.0F, "module.blink.packetsPerSecond.desc", "pps"
   );
   private final Queue<Blink.II1Il11l111II11IIl> l1III1l1II = new ConcurrentLinkedQueue<>();
   private final Set<Integer> l1l11I1l1IIIII1 = new HashSet<>();
   private volatile boolean I1l1IllIIl11l1II1l11II;
   private final AtomicBoolean Illll1lIl11l11IIIIIlI1 = new AtomicBoolean();
   private boolean I1llIll1lI1Il1I11lIlI1l1I1III;
   private boolean l1Il1IlIII1IIll1I111I;
   private long I1IlI1lIIIII111I;
   private long l1IlII1I1lllI111lIIlII1l;
   private double lIl1Il1I11II1IllI;
   private Vec3d IIllIl1l1lII1IIl1Il1II1;
   private static final int __avt = __aetherealVaultGate();

   private void l1111IlIlIII1ll1I(long var1) {
      long var3 = Math.max(0L, var1 - this.l1IlII1I1lllI111lIIlII1l);
      this.l1IlII1I1lllI111lIIlII1l = var1;
      this.lIl1Il1I11II1IllI = this.lIl1Il1I11II1IllI + this.lIlIIIlIIllIIll11I() * (var3 / 1000.0);
      this.lIl1Il1I11II1IllI = Math.min(this.lIl1Il1I11II1IllI, this.lIlIIIlIIllIIll11I());
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         if (this.l1Il1IlIII1IIll1I111I) {
            if (!this.l1III1l1II.isEmpty() && GC.getNetworkHandler() != null) {
               this.I1II1IlIIlI();
               this.I11II11IllII1I1l11();
            } else {
               this.I11IlII1IIl1();
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private void lIIl11l111lIIl1ll(Packet<?> var1) {
      this.l1III1l1II.add(new Blink.II1Il11l111II11IIl(var1, this.l1IIl11lI(var1)));
   }

   private double II11l1llll() {
      return this.lIlIIIlIIllIIll11I() / 20.0;
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (var1.Ill1ll1I11l1lllIIl() && var1.lII11l1II11lllI111I1l1I1l1() != null) {
         if (GC.player != null && !GC.player.isDead()) {
            if (var1.lII11l1II11lllI111I1l1I1l1() instanceof DisconnectS2CPacket) {
               this.l1111Il11llI1lIlI1Il11Il11();
            } else if (var1.lII11l1II11lllI111I1l1I1l1() instanceof PlayerPositionLookS2CPacket) {
               this.IIIll11lIl1lIllI1Il();
            }
         } else {
            if (this.Illll1lIl11l11IIIIIlI1.compareAndSet(false, true)) {
               GC.execute(this::ll1ll1l11lI1);
            }
         }
      }
   }

   static double lIlIIIlIIllIIll11I(Vec3d var0, Vec3d var1, Vec3d var2) {
      return 0.0;
   }

   private double II1Il11l111II11IIl(Vec3d var1, Vec3d var2, Vec3d var3) {
      double var4 = var3.x - var2.x;
      double var6 = var3.y - var2.y;
      double var8 = var3.z - var2.z;
      double var10 = var4 * var4 + var6 * var6 + var8 * var8;
      if (var10 <= 1.0E-6) {
         return var1.squaredDistanceTo(var3);
      }

      double var12 = ((var1.x - var2.x) * var4 + (var1.y - var2.y) * var6 + (var1.z - var2.z) * var8) / var10;
      var12 = Math.max(0.0, Math.min(1.0, var12));
      double var14 = var2.x + var4 * var12;
      double var16 = var2.y + var6 * var12;
      double var18 = var2.z + var8 * var12;
      double var20 = var1.x - var14;
      double var22 = var1.y - var16;
      double var24 = var1.z - var18;
      return var20 * var20 + var22 * var22 + var24 * var24;
   }

   @EventTarget(0)
   public void II1Il11l111II11IIl(lll111IIIlI1Il1l1Ill1Il1l var1) {
      if (!var1.isCancelled() && !this.I1llIll1lI1Il1I11lIlI1l1I1III && var1.lII11l1II11lllI111I1l1I1l1() != null) {
         Packet var2 = var1.lII11l1II11lllI111I1l1I1l1();
         if (this.I1l1IllIIl11l1II1l11II) {
            var1.cancel();
            this.lIIl11l111lIIl1ll(var2);
         } else if (GC.player == null || GC.world == null) {
            this.l1111Il11llI1lIlI1Il11Il11();
         } else if (!this.l1lll11l1l(var2)) {
            var1.cancel();
            this.lIIl11l111lIIl1ll(var2);
         }
      }
   }

   @EventTarget
   public void onPreRenderTick(PreRenderTickEvent var1) {
      if (this.I1l1IllIIl11l1II1l11II) {
         this.I11II11IllII1I1l11();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void ll1ll1l11lI1() {
      this.Illll1lIl11l11IIIIIlI1.set(false);
      if (GC.player != null && GC.getNetworkHandler() != null) {
         this.IIIll11lIl1lIllI1Il();

         Blink.II1Il11l111II11IIl var1;
         while ((var1 = this.l1III1l1II.poll()) != null) {
            this.II1Il11l111II11IIl(var1);
         }
      } else {
         this.l1111Il11llI1lIlI1Il11Il11();
      }

      if (this.isEnabled()) {
         this.setToggled(false);
      } else if (this.I1l1IllIIl11l1II1l11II) {
         this.I11IlII1IIl1();
      }
   }

   private boolean I1l11IIlIIIll1l1lI1II(Vec3d var1) {
      Vec3d var2 = this.IIllIl1l1lII1IIl1Il1II1 == null ? var1 : this.IIllIl1l1lII1IIl1Il1II1;
      this.IIllIl1l1lII1IIl1Il1II1 = var1;
      return this.l1lll11l1l(var2, var1);
   }

   public boolean II1IIllllI1ll111I11lIIl() {
      return this.I1l1IllIIl11l1II1l11II || this.I1llIll1lI1Il1I11lIlI1l1I1III;
   }

   private void I11IlII1IIl1() {
      this.l1111Il11llI1lIlI1Il11Il11();
      this.III111l1I1lIII1llIIII11Il1();
      if (this.l1Il1IlIII1IIll1I111I) {
         this.l1Il1IlIII1IIll1I111I = false;
         super.onDisable();
      }
   }

   private Blink() {
   }

   private void l1111Il11llI1lIlI1Il11Il11() {
      this.l1III1l1II.clear();
   }

   private double lIlIIIlIIllIIll11I() {
      return Math.max(1.0, this.packetsPerSecond.IlIIl1IIl1IlI1IIl1Il1() * 2.0F);
   }

   private void III111l1I1lIII1llIIII11Il1() {
      this.I1l1IllIIl11l1II1l11II = false;
      this.I1llIll1lI1Il1I11lIlI1l1I1III = false;
      this.I1IlI1lIIIII111I = 0L;
      this.l1IlII1I1lllI111lIIlII1l = 0L;
      this.lIl1Il1I11II1IllI = 0.0;
      this.IIllIl1l1lII1IIl1Il1II1 = null;
      this.l1l11I1l1IIIII1.clear();
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         this.l1III1l1II.clear();
         this.III111l1I1lIII1llIIII11Il1();
         if (!this.l1Il1IlIII1IIll1I111I) {
            this.l1Il1IlIII1IIll1I111I = true;
            super.onEnable();
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private void I1II1IlIIlI() {
      this.I1l1IllIIl11l1II1l11II = true;
      this.I1llIll1lI1Il1I11lIlI1l1I1III = false;
      this.l1IlII1I1lllI111lIIlII1l = System.currentTimeMillis();
      this.I1IlI1lIIIII111I = 0L;
      this.lIl1Il1I11II1IllI = Math.max(1.0, this.II11l1llll());
      this.IIllIl1l1lII1IIl1Il1II1 = null;
      this.l1l11I1l1IIIII1.clear();
   }

   private void II1Il11l111II11IIl(Blink.II1Il11l111II11IIl var1) {
      if (GC.getNetworkHandler() != null) {
         this.I1llIll1lI1Il1I11lIlI1l1I1III = true;

         try {
            GC.getNetworkHandler().sendPacket(var1.IIlIIllllI1l11Il1II());
         } finally {
            this.I1llIll1lI1Il1I11lIlI1l1I1III = false;
         }
      }
   }

   private boolean l1lll11l1l(Vec3d var1, Vec3d var2) {
      if (GC.world == null) {
         return false;
      }

      Box var3 = new Box(
            Math.min(var1.x, var2.x),
            Math.min(var1.y, var2.y),
            Math.min(var1.z, var2.z),
            Math.max(var1.x, var2.x),
            Math.max(var1.y, var2.y),
            Math.max(var1.z, var2.z)
         )
         .expand(1.5);
      boolean var4 = false;
      double var5 = 2.25;

      for (ItemEntity var8 : GC.world.getEntitiesByClass(ItemEntity.class, var3, var0 -> !var0.isRemoved())) {
         if (!this.l1l11I1l1IIIII1.contains(var8.getId()) && this.II1Il11l111II11IIl(var8.getEntityPos(), var1, var2) <= var5) {
            this.l1l11I1l1IIIII1.add(var8.getId());
            var4 = true;
         }
      }

      return var4;
   }

   private void I11II11IllII1I1l11() {
      if (this.I1l1IllIIl11l1II1l11II) {
         if (GC.getNetworkHandler() == null || GC.world == null) {
            this.I11IlII1IIl1();
         } else if (this.l1III1l1II.isEmpty()) {
            this.I11IlII1IIl1();
         } else {
            long var1 = System.currentTimeMillis();
            if (this.I1IlI1lIIIII111I > var1) {
               this.l1IlII1I1lllI111lIIlII1l = var1;
            } else {
               if (this.I1IlI1lIIIII111I != 0L) {
                  this.I1IlI1lIIIII111I = 0L;
                  this.l1IlII1I1lllI111lIIlII1l = var1;
                  this.lIl1Il1I11II1IllI = Math.max(this.lIl1Il1I11II1IllI, 1.0);
               } else {
                  this.l1111IlIlIII1ll1I(var1);
               }

               while (this.lIl1Il1I11II1IllI >= 1.0 && !this.l1III1l1II.isEmpty()) {
                  Blink.II1Il11l111II11IIl var3 = this.l1III1l1II.poll();
                  this.II1Il11l111II11IIl(var3);
                  this.lIl1Il1I11II1IllI--;
                  if (var3.llIIl1lI1I1I111lIllIIl1II() != null && this.I1l11IIlIIIll1l1lI1II(var3.llIIl1lI1I1I111lIllIIl1II())) {
                     this.I1IlI1lIIIII111I = System.currentTimeMillis() + 200L;
                     this.l1IlII1I1lllI111lIIlII1l = System.currentTimeMillis();
                     this.lIl1Il1I11II1IllI = 0.0;
                     break;
                  }
               }

               if (this.l1III1l1II.isEmpty()) {
                  this.I11IlII1IIl1();
               }
            }
         }
      }
   }

   private boolean l1lll11l1l(Packet<?> var1) {
      return var1 instanceof ChatMessageC2SPacket || var1 instanceof CommandExecutionC2SPacket || var1 instanceof ResourcePackStatusC2SPacket;
   }

   private void IIIll11lIl1lIllI1Il() {
      this.l1III1l1II.removeIf(var0 -> IIlI11l1lll1l1II1.ItemFilter(var0.IIlIIllllI1l11Il1II()));
   }

   private Vec3d l1IIl11lI(Packet<?> var1) {
      if (var1 instanceof PlayerMoveC2SPacket var2 && GC.player != null) {
         double var3 = var2.getX(Double.NaN);
         double var5 = var2.getY(Double.NaN);
         double var7 = var2.getZ(Double.NaN);
         return !Double.isNaN(var3) && !Double.isNaN(var5) && !Double.isNaN(var7) ? new Vec3d(var3, var5, var7) : null;
      } else {
         return null;
      }
   }

   public static final class II1Il11l111II11IIl {
      private final Packet<?> IIlIl11I11l;
      private final Vec3d ll11II1I11I;
      private static final int __avt = 23070;

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.IIlIl11I11l, this.ll11II1I11I);
      }

      public Packet<?> IIlIIllllI1l11Il1II() {
         return this.IIlIl11I11l;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "packet=" + this.IIlIl11I11l + ", " + "position=" + this.ll11II1I11I + "]";
      }

      private II1Il11l111II11IIl(Packet<?> var1, Vec3d var2) {
         this.IIlIl11I11l = var1;
         this.ll11II1I11I = var2;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public Vec3d llIIl1lI1I1I111lIllIIl1II() {
         return this.ll11II1I11I;
      }
   }
}
