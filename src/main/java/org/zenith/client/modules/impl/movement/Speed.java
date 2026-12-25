package org.zenith.client.modules.impl.movement;

import com.darkmagician6.eventapi.EventTarget;
import java.util.Comparator;
import java.util.List;
import lombok.Generated;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.vehicle.BoatEntity;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.SimulatedPlayerInput;
import org.zenith.I1llIIIll1Il1l1lIlII1lIIl;
import org.zenith.Rotation;
import org.zenith.IIIII1111111I11l1l1I1l1I1lI1l;
import org.zenith.IlII11Il1lIllI1II;
import org.zenith.NumberSetting;
import org.zenith.IlIll11I1lll1II1llI1I1II;
import org.zenith.MovementPacketEvent;
import org.zenith.Module;
import org.zenith.l11Il1I1IIl1lll111l1111lllIIl;
import org.zenith.l1lII1IllIII;
import org.zenith.BooleanSetting;
import org.zenith.PlayerTickEvent;
import org.zenith.PlayerInputEvent;
import org.zenith.ll1ll1l11l1lllIIIIl1;
import org.zenith.PacketEvent;
import org.zenith.ModeSetting;
import org.zenith.lllll1l1I11I1Il1111IIl1I111I;
import org.zenith.lllllIIII1l1111IllI;
import org.zenith.client.modules.impl.combat.Aura;
import org.zenith.client.modules.impl.combat.Backtrack;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "Speed", description = "module.speed.description", category = ModuleCategory.MOVEMENT)
@Allow2Generation(level = GenerationLevel.FAST)
public final class Speed extends Module {
   public static final Speed l1IIII111Il = new Speed();
   private static final int l11111llIIIII1l = 16;
   private final ModeSetting mode = new ModeSetting(
      "module.speed.mode",
      "module.speed.mode.desc",
      "module.speed.mode.holyWorld",
      "module.speed.mode.grimOld",
      "module.speed.mode.reallyWorld",
      "module.speed.mode.grimElytra",
      "module.speed.mode.grim72"
   );
   private final NumberSetting grim72SlowTimer = new NumberSetting(
      "module.speed.grim72SlowTimer", 0.4F, 0.0F, 2.0F, 0.1F, "module.speed.grim72SlowTimer.desc", "x", this::IlII1l1I11l1II11l1Il11
   );
   private final NumberSetting grim72FastTimer = new NumberSetting(
      "module.speed.grim72FastTimer", 3.4F, 1.0F, 5.0F, 0.1F, "module.speed.grim72FastTimer.desc", "x", this::IlII1l1I11l1II11l1Il11
   );
   private final NumberSetting speed = new NumberSetting(
      "module.speed.speed", 0.1F, 0.0F, 0.5F, 0.01F, "module.speed.speed.desc", "x", this::Il1llI1lIl11l1III
   );
   private final NumberSetting collisionRadius = new NumberSetting(
      "module.speed.collisionRadius", 0.3F, 0.0F, 1.0F, 0.01F, "module.speed.collisionRadius.desc", "b", this::Il1llI1lIl11l1III
   );
   private final BooleanSetting onlyAura = new BooleanSetting("module.speed.onlyAura", "module.speed.onlyAura.desc", true, this::Il1llI1lIl11l1III);
   private int ticks = 0;
   private int III1l1llIlll1l1II1Il1l1lIlllI = 0;
   private double IlIl1lllIlIl1I11lI;
   boolean lIllIllllll11I = false;
   int lI1ll11Il1lllllIlIl1l11I1I11I = 0;
   private static final int __avt = __aetherealVaultGate();

   @Generated
   public int l1ll111lIlII() {
      return this.lI1ll11Il1lllllIlIl1l11I1I11I;
   }

   @EventTarget(4)
   public void onPlayerTick(PlayerTickEvent var1) {
      if (this.lI1ll11Il1lllllIlIl1l11I1I11I > 0) {
         this.lI1ll11Il1lllllIlIl1l11I1I11I--;
      }

      if (this.Il1llI1lIl11l1III()) {
         if (Aura.lIII11IlIIIlIIl1llllI11I.isEnabled() || !this.onlyAura.isEnabled()) {
            this.lIIIlI1III1(null);
         }
      }
   }

   @EventTarget
   public void onPlayerTick2(PlayerTickEvent var1) {
      if (this.l1IlIll1lllIIl1IllII() && GC.player != null && GC.world != null) {
         if (this.lll1IllI1Il1lI1IIIIl1()) {
            GC.player.setSprinting(true);
         }

         if (!GC.player.isOnGround() && !GC.player.isGliding() && GC.player.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.ELYTRA)) {
            IlII11Il1lIllI1II.l1IIIIl1lII1IlIIIll1(new ClientCommandC2SPacket(GC.player, Mode.START_FALL_FLYING));
            GC.player.startGliding();
         }

         if (GC.player.isOnGround()) {
            this.ticks = 16;
            this.IlIl1lllIlIl1I11lI = GC.player.getY();
         }
      }
   }

   @EventTarget
   public void II1Il11l111II11IIl(l11Il1I1IIl1lll111l1111lllIIl var1) {
      if (this.Illll11Il1lll1II1IIII() && GC.player != null) {
         lllll1l1I11I1Il1111IIl1I111I.IllIl11l111Il11IlI1Il(1.7F);
         if (this.ticks > 3) {
            double var2 = 0.03;
            if (this.ticks % 2 == 0) {
               GC.player.addVelocity(0.0, 0.03F, 0.0);
               var2 = GC.player.isOnGround() ? 0.085 : 0.03;
            }

            if (this.lll1IllI1Il1lI1IIIIl1()) {
               double var4 = ll1ll1l11l1lllIIIIl1.l1IIIIl1lII1IlIIIll1(
                  GC.player.getYaw(), IlIll11I1lll1II1llI1I1II.II1Il11l111II11IIl(GC.player.input), IlIll11I1lll1II1llI1I1II.l1I1IlllIlI(GC.player.input)
               );
               GC.player.addVelocity(-Math.sin(var4) * var2, 0.0, Math.cos(var4) * var2);
            }
         }

         this.ticks++;
      }
   }

   private void lIIIlI1III1(PlayerInputEvent var1) {
      boolean var2 = GC.player.isSprinting();
      if (var2) {
         GC.player.setSprinting(false);
      }

      SimulatedPlayerInput var3 = SimulatedPlayerInput.HandRotationConfig(1);
      if (var2) {
         GC.player.setSprinting(true);
      }

      Box var4 = var3.zv
         .expand(
            this.collisionRadius.IlIIl1IIl1IlI1IIl1Il1(),
            this.collisionRadius.IlIIl1IIl1IlI1IIl1Il1(),
            this.collisionRadius.IlIIl1IIl1IlI1IIl1Il1()
         );
      Object var5 = null;
      if (!this.onlyAura.isEnabled()) {
         if (Aura.lIII11IlIIIlIIl1llllI11I.l1IlI11ll1l11II11() == null) {
            for (Entity var7 : GC.world.getEntities()) {
               if (var7 != GC.player && (var7 instanceof LivingEntity || var7 instanceof BoatEntity) && var4.intersects(var7.getBoundingBox())) {
                  var5 = var7;
                  break;
               }
            }
         }
      } else {
         if (Aura.lIII11IlIIIlIIl1llllI11I.l1IlI11ll1l11II11() == null) {
            return;
         }

         if (var4.intersects(Aura.lIII11IlIIIlIIl1llllI11I.l1IlI11ll1l11II11().getBoundingBox())) {
            var5 = Aura.lIII11IlIIIlIIl1llllI11I.l1IlI11ll1l11II11();
         }
      }

      if (var5 instanceof PlayerEntity) {
         Vec3d var23 = var3.lIl11lIIIlI1lI1llll;
         Vec3d var24 = (Backtrack.I1l1ll1IllllI.isEnabled() && Backtrack.I1l1ll1IllllI.Illl1III1I1IIIIlll1III11Ill() != null
               ? ((Entity)var5).dimensions.getBoxAt(Backtrack.I1l1ll1IllllI.Illl1III1I1IIIIlll1III11Ill())
               : (var5 instanceof PlayerEntity ? SimulatedPlayerInput.l1I1IlllIlI((PlayerEntity)var5, 2).zv : var5.getBoundingBox()))
            .getCenter();
         double var8 = var24.x - var23.x;
         double var10 = var24.z - var23.z;
         double var12 = Math.sqrt(var8 * var8 + var10 * var10);
         double var14 = this.speed.IlIIl1IIl1IlI1IIl1Il1();
         double var16 = 0.0;
         double var18 = Math.max(0.0, var12 - var16);
         double var20 = Math.min(var14, var18);
         double[] var22 = new double[]{var8 * var20, var10 * var20};
         GC.player.addVelocity(var22[0], 0.0, var22[1]);
         if (this.mode.lI1IlIl1I11II111l11l(0)) {
            if (GC.player.lastSprinting) {
               GC.player.addVelocity(-var22[0], 0.0, -var22[1]);
            }

            GC.player.setSprinting(false);
            GC.options.sprintKey.setPressed(false);
            this.lIllIllllll11I = true;
         }

         if (GC.player.getBoundingBox().intersects(var5.getBoundingBox())) {
            this.lI1ll11Il1lllllIlIl1l11I1I11I = 3;
            return;
         }
      } else {
         this.lI1ll11Il1lllllIlIl1l11I1I11I = 0;
      }
   }

   @EventTarget
   public void onPlayerInput(PlayerInputEvent var1) {
      if (this.Illll11Il1lll1II1IIII() && GC.player != null) {
         if (GC.player.verticalCollision) {
            this.III1l1llIlll1l1II1Il1l1lIlllI++;
         } else {
            this.III1l1llIlll1l1II1Il1l1lIlllI = 0;
         }

         if (this.III1l1llIlll1l1II1Il1l1lIlllI >= 1) {
            GC.player.jump();
         }
      }
   }

   public boolean l1IlIll1lllIIl1IllII() {
      return this.mode.lI1IlIl1I11II111l11l(3);
   }

   @EventTarget
   public void l1I1IlllIlI(I1llIIIll1Il1l1lIlII1lIIl var1) {
      if (this.lIllIllllll11I) {
         var1.Ill111IlI11l(false);
         this.lIllIllllll11I = false;
      }
   }

   private boolean llI111IIIIlI1() {
      return GC.player == null
         || GC.world == null
         || GC.getNetworkHandler() == null
         || !this.lll1IllI1Il1lI1IIIIl1()
         || GC.player.hasVehicle()
         || GC.player.getAbilities().flying;
   }

   public boolean IIlIlll11I1III1IIlIl111111ll() {
      return false;
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         this.lI1ll11Il1lllllIlIl1l11I1I11I = 0;
         this.lIllIllllll11I = false;
         this.ticks = 0;
         this.III1l1llIlll1l1II1Il1l1lIlllI = 0;
         lllll1l1I11I1Il1111IIl1I111I.IllIl11l111Il11IlI1Il(1.0F);
         if (this.l1IlIll1lllIIl1IllII() && GC.player != null && !GC.player.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.ELYTRA)) {
            this.III11II1I1II11lIlI1lIl111I1IIl();
         }

         super.onEnable();
      } else {
         throw new IllegalStateException();
      }
   }

   @EventTarget
   public void onMovementPacket(MovementPacketEvent var1) {
      if (this.Illll11Il1lll1II1IIII() && GC.player != null && GC.getNetworkHandler() != null) {
         if (this.ticks % 2 == 0) {
            lllll1l1I11I1Il1111IIl1I111I.IllIl11l111Il11IlI1Il(0.3F);
            IlII11Il1lIllI1II.l1IIIIl1lII1IlIIIll1(new ClientCommandC2SPacket(GC.player, Mode.START_FALL_FLYING));
         }
      }
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (this.Illll11Il1lll1II1IIII()) {
         if (var1.lII11l1II11lllI111I1l1I1l1() instanceof PlayerPositionLookS2CPacket) {
            GC.execute(() -> {
               if (this.ticks % 2 == 1) {
                  this.ticks++;
               }

               lllll1l1I11I1Il1111IIl1I111I.IllIl11l111Il11IlI1Il(1.0F);
            });
         }
      }
   }

   private void III11II1I1II11lIlI1lIl111I1IIl() {
      if (GC.player != null) {
         Slot var1;
         if (GC.player.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.ELYTRA)) {
            var1 = l1lII1IllIII.l1I1IlllIlI(
               List.of(
                  Items.NETHERITE_CHESTPLATE,
                  Items.DIAMOND_CHESTPLATE,
                  Items.CHAINMAIL_CHESTPLATE,
                  Items.IRON_CHESTPLATE,
                  Items.GOLDEN_CHESTPLATE,
                  Items.LEATHER_CHESTPLATE
               ),
               Comparator.comparingInt(var0 -> var0.id)
            );
         } else {
            var1 = l1lII1IllIII.II1Il11l111II11IIl(GC.player.playerScreenHandler, Items.ELYTRA, Comparator.comparingInt(var0 -> var0.id), var0 -> true);
         }

         if (var1 != null) {
            l1lII1IllIII.II1Il11l111II11IIl(var1, 6, true, false);
         }
      }
   }

   @EventTarget
   public void Animation(IIIII1111111I11l1l1I1l1I1lI1l var1) {
      if (this.l1IlIll1lllIIl1IllII()
         && GC.player != null
         && GC.world != null
         && this.lll1IllI1Il1lI1IIIIl1()
         && !GC.player.isOnGround()
         && GC.player.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.ELYTRA)) {
         float var2 = (float)Math.toDegrees(
            ll1ll1l11l1lllIIIIl1.l1IIIIl1lII1IlIIIll1(
               GC.player.getYaw(), IlIll11I1lll1II1llI1I1II.II1Il11l111II11IIl(GC.player.input), IlIll11I1lll1II1llI1I1II.l1I1IlllIlI(GC.player.input)
            )
         );
         if (this.ticks > 0) {
            double var3 = Math.abs(GC.player.getY() - this.IlIl1lllIlIl1I11lI);
            double var5 = Math.max(0.0, 1.0 - var3);
            float var7 = 75.0F;
            Rotation var8 = new Rotation(var2, var7);
            Gy.PotionItemFilter().II1Il11l111II11IIl(new lllllIIII1l1111IllI(var8, () -> var8, GB.IIIl11IIII11llIIl111l()), 2, this);
         }
      }
   }

   private boolean Il1llI1lIl11l1III() {
      return this.mode.lI1IlIl1I11II111l11l(0) || this.mode.lI1IlIl1I11II111l11l(1);
   }

   @EventTarget
   public void onMovementPacket2(MovementPacketEvent var1) {
      if (this.IlII1l1I11l1II11l1Il11()) {
         if (this.llI111IIIIlI1()) {
            this.III1ll1llI();
         } else {
            if (this.ticks % 2 == 0) {
               lllll1l1I11I1Il1111IIl1I111I.IllIl11l111Il11IlI1Il(this.grim72SlowTimer.IlIIl1IIl1IlI1IIl1Il1());
               IlII11Il1lIllI1II.l1IIIIl1lII1IlIIIll1(new ClientCommandC2SPacket(GC.player, Mode.START_FALL_FLYING));
               IlII11Il1lIllI1II.l1IIIIl1lII1IlIIIll1(new ClientCommandC2SPacket(GC.player, Mode.START_FALL_FLYING));
            }
         }
      }
   }

   private boolean Illll11Il1lll1II1IIII() {
      return this.mode.lI1IlIl1I11II111l11l(2);
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         lllll1l1I11I1Il1111IIl1I111I.IllIl11l111Il11IlI1Il(1.0F);
         if (this.l1IlIll1lllIIl1IllII() && GC.player != null && GC.player.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.ELYTRA)) {
            this.III11II1I1II11lIlI1lIl111I1IIl();
         }

         super.onDisable();
      } else {
         throw new IllegalStateException();
      }
   }

   private boolean lll1IllI1Il1lI1IIIIl1() {
      return IlIll11I1lll1II1llI1I1II.II1Il11l111II11IIl(GC.player.input) != 0.0F || IlIll11I1lll1II1llI1I1II.l1I1IlllIlI(GC.player.input) != 0.0F;
   }

   private void III1ll1llI() {
      this.ticks = 0;
      lllll1l1I11I1Il1111IIl1I111I.IllIl11l111Il11IlI1Il(1.0F);
   }

   @EventTarget
   public void l1I1IlllIlI(l11Il1I1IIl1lll111l1111lllIIl var1) {
      if (this.IlII1l1I11l1II11l1Il11()) {
         if (this.llI111IIIIlI1()) {
            this.III1ll1llI();
         } else {
            lllll1l1I11I1Il1111IIl1I111I.IllIl11l111Il11IlI1Il(this.grim72FastTimer.IlIIl1IIl1IlI1IIl1Il1());
            if (this.ticks > 3) {
               double var2 = 0.03;
               if (this.ticks % 2 == 0) {
                  GC.player.addVelocity(0.0, 0.03, 0.0);
                  var2 = GC.player.isOnGround() ? 0.085 : 0.03;
               }

               double var4 = ll1ll1l11l1lllIIIIl1.l1IIIIl1lII1IlIIIll1(
                  GC.player.getYaw(), IlIll11I1lll1II1llI1I1II.II1Il11l111II11IIl(GC.player.input), IlIll11I1lll1II1llI1I1II.l1I1IlllIlI(GC.player.input)
               );
               GC.player.addVelocity(-Math.sin(var4) * var2, 0.0, Math.cos(var4) * var2);
            }

            this.ticks++;
         }
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public boolean IlII1l1I11l1II11l1Il11() {
      return this.mode.lI1IlIl1I11II111l11l(4);
   }

   @EventTarget
   public void onPacket2(PacketEvent var1) {
      if (this.IlII1l1I11l1II11l1Il11() && var1.Ill1ll1I11l1lllIIl() && var1.lII11l1II11lllI111I1l1I1l1() instanceof PlayerPositionLookS2CPacket) {
         GC.execute(() -> {
            if (!this.llI111IIIIlI1()) {
               if (this.ticks % 2 == 1) {
                  this.ticks++;
               }

               lllll1l1I11I1Il1111IIl1I111I.IllIl11l111Il11IlI1Il(1.0F);
            }
         });
      }
   }

   private Speed() {
   }
}
