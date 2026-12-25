package org.zenith.client.modules.impl.movement;

import com.darkmagician6.eventapi.EventTarget;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.ShulkerEntity;
import net.minecraft.entity.passive.HappyGhastEntity;
import net.minecraft.entity.vehicle.AbstractBoatEntity;
import net.minecraft.network.packet.s2c.play.VehicleMoveS2CPacket;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.NumberSetting;
import org.zenith.Module;
import org.zenith.BooleanSetting;
import org.zenith.PlayerTickEvent;
import org.zenith.PacketEvent;
import org.zenith.ModeSetting;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "BoatFly", category = ModuleCategory.MOVEMENT, description = "module.boatfly.description")
@Allow2Generation(level = GenerationLevel.FAST)
public final class BoatFly extends Module {
   public static final BoatFly I1I1IlIl1I1II1l = new BoatFly();
   private static final double IllIl1l1II1lll1ll1lII1 = 1.0;
   private static final int IIllII1I1I1llI11lll1l1I1llI11I = 3;
   private static final double lIIIll1ll1I1II1 = 1.1;
   private static final int lII11lllIII11IIIlII1I = 40;
   private static final double IlII11IlII1 = 0.04;
   private final ModeSetting mode = new ModeSetting(
      "module.boatfly.mode", "module.boatfly.mode.desc", "module.boatfly.mode.grim", "module.boatfly.mode.vanilla"
   );
   private final NumberSetting speed = new NumberSetting(
      "module.boatfly.speed", 22.0F, 1.0F, 60.0F, 0.5F, "module.boatfly.speed.desc", "bps"
   );
   private final BooleanSetting vertical = new BooleanSetting("module.boatfly.vertical", "module.boatfly.vertical.desc", false);
   private final NumberSetting verticalSpeed = new NumberSetting(
      "module.boatfly.verticalSpeed", 8.0F, 1.0F, 30.0F, 0.5F, "module.boatfly.verticalSpeed.desc", "bps", this.vertical::isEnabled
   );
   private final BooleanSetting antiKick = new BooleanSetting("module.boatfly.antiKick", "module.boatfly.antiKick.desc", true);
   private final BooleanSetting debug = new BooleanSetting("module.boatfly.debug", "module.boatfly.debug.desc", false);
   private volatile boolean l1I1lI1IIlIlI11ll11;
   private final AtomicInteger III1IIII1Il1 = new AtomicInteger();
   private AbstractBoatEntity l11Ill1I;
   private int IlIl1Il1IIlI1II = -3;
   private int IIl1111llIIIl1lII1lIlI;
   private boolean Ill1I1lI1l111l11l11111111II;
   private boolean Ill1lII1I111I1l;
   private int IIlllI1ll1Il1l1ll11lIIlIlI11II;
   private boolean l1ll1l11II1IlIIIlI1lIl11lI11;
   private int II11I1I1I11III11Ill1I111llll;
   private static final int __avt = __aetherealVaultGate();

   private BoatFly() {
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         this.resetState();
         super.onEnable();
         if (this.mode.lI1IlIl1I11II111l11l(0)) {
            I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III(
               "BoatFly: посади шалкера пассажиром в свою лодку — он катится с тобой и даёт лениенси, можно лететь соло вверх. Или держи рядом другую лодку / моба"
            );
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private boolean I1lII1l11l1lII1l1lIIl11111I11() {
      return this.IIl1111llIIIl1lII1lIlI - this.IlIl1Il1IIlI1II < 3;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (GC.player != null && GC.world != null) {
         if (GC.player.getVehicle() instanceof AbstractBoatEntity var2 && var2.getControllingPassenger() == GC.player) {
            this.IIl1111llIIIl1lII1lIlI++;
            if (var2 != this.l11Ill1I) {
               this.l11Ill1I = var2;
               this.Ill1I1lI1l111l11l11111111II = false;
            }

            if (this.mode.lI1IlIl1I11II111l11l(0)) {
               if (this.II1Il11l111II11IIl(var2)) {
                  this.IlIl1Il1IIlI1II = this.IIl1111llIIIl1lII1lIlI;
                  this.Ill1I1lI1l111l11l11111111II = false;
               } else if (!this.I1lII1l11l1lII1l1lIIl11111I11() && !this.Ill1I1lI1l111l11l11111111II) {
                  this.Ill1I1lI1l111l11l11111111II = true;
                  I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI("BoatFly: рядом нет коллайдера — не лечу. Подведи к лодке другую лодку, моба или шалкера");
               }

               if (!this.Ill1lII1I111I1l && this.speed.IlIIl1IIl1IlI1IIl1Il1() > 22.0) {
                  this.Ill1lII1I111I1l = true;
                  I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI("BoatFly: скорость выше ~22 бпс выходит за лениенси Grim и даст флаг");
               }
            }

            if (this.debug.isEnabled() && ++this.II11I1I1I11III11Ill1I111llll >= 20) {
               this.II11I1I1I11III11Ill1I111llll = 0;
               int var4 = this.III1IIII1Il1.getAndSet(0);
               I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III(
                  "BoatFly: коллайдер " + (this.I1lII1l11l1lII1l1lIIl11111I11() ? "есть" : "нет") + ", коррекций сервера за секунду: " + var4
               );
            }
         } else {
            this.l1I1lI1IIlIlI11ll11 = false;
            this.l11Ill1I = null;
         }
      } else {
         this.resetState();
      }
   }

   private void resetState() {
      this.l1I1lI1IIlIlI11ll11 = false;
      this.III1IIII1Il1.set(0);
      this.l11Ill1I = null;
      this.IlIl1Il1IIlI1II = -3;
      this.IIl1111llIIIl1lII1lIlI = 0;
      this.Ill1I1lI1l111l11l11111111II = false;
      this.Ill1lII1I111I1l = false;
      this.IIlllI1ll1Il1l1ll11lIIlIlI11II = 0;
      this.l1ll1l11II1IlIIIlI1lIl11lI11 = false;
      this.II11I1I1I11III11Ill1I111llll = 0;
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         this.resetState();
         super.onDisable();
      } else {
         throw new IllegalStateException();
      }
   }

   public Vec3d II1Il11l111II11IIl(AbstractBoatEntity var1, Vec3d var2) {
      if (!this.isEnabled() || GC.player == null || var1.getControllingPassenger() != GC.player) {
         return var2;
      }

      if (this.mode.lI1IlIl1I11II111l11l(0) && !this.I1lII1l11l1lII1l1lIIl11111I11()) {
         this.l1I1lI1IIlIlI11ll11 = false;
         return var2;
      }

      PlayerInput var3 = GC.player.input.playerInput;
      double var4 = (var3.forward() ? 1.0 : 0.0) - (var3.backward() ? 1.0 : 0.0);
      double var6 = (var3.left() ? 1.0 : 0.0) - (var3.right() ? 1.0 : 0.0);
      double var8 = this.vertical.isEnabled() ? (var3.jump() ? 1.0 : 0.0) - (var3.sprint() ? 1.0 : 0.0) : 0.0;
      double var10 = Math.sqrt(var4 * var4 + var6 * var6);
      if (var10 != 0.0 || var8 != 0.0 || !var1.isOnGround() && !var1.isTouchingWater()) {
         this.l1I1lI1IIlIlI11ll11 = true;
         float var12 = GC.player.getYaw();
         var1.setYaw(var12);
         double var13 = 0.0;
         double var15 = 0.0;
         if (var10 > 0.0) {
            double var17 = this.speed.IlIIl1IIl1IlI1IIl1Il1() / 20.0 / var10;
            double var19 = Math.toRadians(var12);
            double var21 = Math.sin(var19);
            double var23 = Math.cos(var19);
            var13 = (var6 * var23 - var4 * var21) * var17;
            var15 = (var4 * var23 + var6 * var21) * var17;
         }

         double var25 = var8 * this.verticalSpeed.IlIIl1IIl1IlI1IIl1Il1() / 20.0;
         this.IIlllI1ll1Il1l1ll11lIIlIlI11II++;
         if (this.l1ll1l11II1IlIIIlI1lIl11lI11) {
            var25 += 0.04;
            this.l1ll1l11II1IlIIIlI1lIl11lI11 = false;
         } else if (this.antiKick.isEnabled() && var25 >= 0.0 && this.IIlllI1ll1Il1l1ll11lIIlIlI11II % 40 == 0 && !var1.isOnGround()) {
            var25 -= 0.04;
            this.l1ll1l11II1IlIIIlI1lIl11lI11 = true;
         }

         if (this.mode.lI1IlIl1I11II111l11l(0)) {
            double var26 = Math.sqrt(var13 * var13 + var25 * var25 + var15 * var15);
            if (var26 > 1.1) {
               double var28 = 1.1 / var26;
               var13 *= var28;
               var25 *= var28;
               var15 *= var28;
            }
         }

         Vec3d var27 = new Vec3d(var13, var25, var15);
         var1.setVelocity(var27);
         var1.fallDistance = 0.0;
         return var27;
      } else {
         this.l1I1lI1IIlIlI11ll11 = false;
         this.l1ll1l11II1IlIIIlI1lIl11lI11 = false;
         return var2;
      }
   }

   private boolean II1Il11l111II11IIl(AbstractBoatEntity var1) {
      Box var2 = var1.getBoundingBox().expand(1.0);

      for (Entity var4 : GC.world.getEntities()) {
         if (var4 != var1 && var4 != GC.player && var4.getBoundingBox().intersects(var2)) {
            if (var4 instanceof ShulkerEntity || var4 instanceof AbstractBoatEntity || var4 instanceof HappyGhastEntity) {
               return true;
            }

            if (var4 instanceof LivingEntity && !var1.hasPassenger(var4)) {
               return true;
            }
         }
      }

      return false;
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (var1.Ill1ll1I11l1lllIIl() && this.l1I1lI1IIlIlI11ll11 && var1.lII11l1II11lllI111I1l1I1l1() instanceof VehicleMoveS2CPacket) {
         this.III1IIII1Il1.incrementAndGet();
      }
   }
}
