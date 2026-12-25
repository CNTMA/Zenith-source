package org.zenith.client.modules.impl.combat;

import com.darkmagician6.eventapi.EventTarget;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.common.ResourcePackStatusC2SPacket;
import net.minecraft.network.packet.c2s.play.ChatMessageC2SPacket;
import net.minecraft.network.packet.c2s.play.CommandExecutionC2SPacket;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSignC2SPacket;
import net.minecraft.network.packet.s2c.common.DisconnectS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityVelocityUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ExplosionS2CPacket;
import net.minecraft.network.packet.s2c.play.HealthUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.zenith.PreRenderTickEvent;
import org.zenith.ModuleInfo;
import org.zenith.I1l1I1IIIIl111I1Ill1ll1lI111I;
import org.zenith.ModuleCategory;
import org.zenith.IIlI11l1lll1l1II1;
import org.zenith.ListSetting;
import org.zenith.IlI11lIIlIl1Il1I1lI;
import org.zenith.NumberSetting;
import org.zenith.Module;
import org.zenith.l1l1IIlI11l11I1l1l;
import org.zenith.BooleanSetting;
import org.zenith.PlayerTickEvent;
import org.zenith.lll111IIIlI1Il1l1Ill1Il1l;
import org.zenith.PacketEvent;
import org.zenith.ModeSetting;
import org.zenith.Render3DEvent;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "FakeLag", description = "module.fakelag.description", category = ModuleCategory.COMBAT)
@Allow2Generation(level = GenerationLevel.FAST)
public final class FakeLag extends Module {
   public static final FakeLag lIIll11IlI1111l = new FakeLag();
   private static final List<String> lll1llII1l11III1l1ll111lII = List.of(
      "module.aura.targetPlayers", "module.aura.noarmor", "module.aura.targetHostile", "module.aura.targetPeaceful"
   );
   private final ModeSetting mode = new ModeSetting("module.fakeLag.mode", "module.fakeLag.mode.desc");
   private final ModeSetting.II1Il11l111II11IIl IlllI1l1lI1lII1l1ll1IllI1ll1Il = new ModeSetting.II1Il11l111II11IIl(
      this.mode, "module.fakeLag.mode.constant"
   );
   private final ModeSetting.II1Il11l111II11IIl l1III1II11Il1I11IllllllIl = new ModeSetting.II1Il11l111II11IIl(
         this.mode, "module.fakeLag.mode.dynamic"
      )
      .IIllI1lIlI11II1IllI();
   private final NumberSetting minRange = new NumberSetting(
      "module.fakeLag.minRange", 2.0F, 0.0F, 10.0F, 0.1F, "module.fakeLag.minRange.desc", "b"
   );
   private final NumberSetting maxRange = new NumberSetting(
      "module.fakeLag.maxRange", 5.0F, 0.0F, 10.0F, 0.1F, "module.fakeLag.maxRange.desc", "b"
   );
   private final NumberSetting minDelay = new NumberSetting(
      "module.fakeLag.minDelay", 300.0F, 0.0F, 1000.0F, 25.0F, "module.fakeLag.minDelay.desc", "ms"
   );
   private final NumberSetting maxDelay = new NumberSetting(
      "module.fakeLag.maxDelay", 600.0F, 0.0F, 1000.0F, 25.0F, "module.fakeLag.maxDelay.desc", "ms"
   );
   private final NumberSetting recoilTime = new NumberSetting(
      "module.fakeLag.recoilTime", 250.0F, 0.0F, 1000.0F, 25.0F, "module.fakeLag.recoilTime.desc", "ms"
   );
   private final ListSetting flushOn = new ListSetting("module.fakeLag.flushOn", "module.fakeLag.flushOn.desc");
   private final ListSetting.II1Il11l111II11IIl IlIll1IlI11111I1 = new ListSetting.II1Il11l111II11IIl(
      this.flushOn, "module.fakeLag.flushEntityInteract", true
   );
   private final ListSetting.II1Il11l111II11IIl IIlII11IIIl1l1IIl1lI1I = new ListSetting.II1Il11l111II11IIl(
      this.flushOn, "module.fakeLag.flushBlockInteract", true
   );
   private final ListSetting.II1Il11l111II11IIl III1IllIIIll1Ill1111l1l11lll = new ListSetting.II1Il11l111II11IIl(
      this.flushOn, "module.fakeLag.flushAction", true
   );
   private final BooleanSetting renderBox = new BooleanSetting("module.fakeLag.renderBox", "module.fakeLag.renderBox.desc", true);
   private static final int IIllIlll1lIIlIllI11Ill1lIllIl = 1;
   private static final int ll1I1lllI1II1lI1I1I1II1l11l = 2;
   private static final int l11Ill1Il1 = 4;
   private final Queue<FakeLag.II1Il11l111II11IIl> lIIlIlIIlllII1l1IlIII1IllIII = new ConcurrentLinkedQueue<>();
   private final IlI11lIIlIl1Il1I1lI I1l1lI1lIIl1Ill1IIIl1l111Il = new IlI11lIIlIl1Il1I1lI();
   private final AtomicInteger I1lIl1lIl1llIlIIlllllI = new AtomicInteger();
   private long lI11lIIIl = this.I1IIll11I();
   private boolean ll1I1l11IIl1lllIIl1lll11;
   private volatile boolean I1l1IllIIl11l1II1l11II;
   private static final int __avt = __aetherealVaultGate();

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (var1.lII11l1II11lllI111I1l1I1l1() != null) {
         if (var1.Ill1ll1I11l1lllIIl()) {
            this.Animation(var1.lII11l1II11lllI111I1l1I1l1());
         }
      }
   }

   private boolean lI1l11l1l1lll1I1I1l11IlI1I11() {
      if (this.IlllI1l1lI1lII1l1ll1IllI1ll1Il.isSelected()) {
         return false;
      }

      if (this.l1III1II11Il1I11IllllllIl.isSelected() && this.ll1I1l11IIl1lllIIl1lll11) {
         Vec3d var1 = this.l1Il1ll1ll1I();
         if (var1 == null) {
            return false;
         }

         if (GC.player == null) {
            return true;
         }

         LivingEntity var2 = this.l11IllI1I11(var1);
         if (var2 == null) {
            return true;
         }

         Box var3 = GC.player.getDimensions(GC.player.getPose()).getBoxAt(var1);
         boolean var4 = var2.getBoundingBox().intersects(var3);
         double var5 = var2.getEntityPos().distanceTo(var1);
         double var7 = var2.getEntityPos().distanceTo(GC.player.getEntityPos());
         return var5 < var7 || var4;
      } else {
         return true;
      }
   }

   private void PlayerInputEvent(int var1) {
      this.I1lIl1I1llI111lllI1l();
      if ((var1 & 4) != 0) {
         this.lI11lIIIl = this.I1IIll11I();
      }

      if ((var1 & 2) != 0) {
         this.I1l1lI1lIIl1Ill1IIIl1l111Il.reset();
      }
   }

   private FakeLag() {
   }

   @EventTarget
   public void onPreRenderTick(PreRenderTickEvent var1) {
      if (GC.player != null && GC.world != null) {
         this.ll1l11l11Il();
         if (!this.lIIlIlIIlllII1l1IlIII1IllIII.isEmpty()) {
            if (this.lII111I1IIII() || !this.I1l1lI1lIIl1Ill1IIIl1l111Il.IIIIlIllI1111I1lIl((long)this.recoilTime.IlIIl1IIl1IlI1IIl1Il1())) {
               this.ll1lI1l1l();
            } else if (this.I1IIlIl1()) {
               this.l1lIIlI1lII111lll1IIlll1lIIll();
            } else {
               if (this.lI1I1Illl1lIl1IllIIl1l11l() || this.lI1l11l1l1lll1I1I1l11IlI1I11()) {
                  this.ll1lI1l1l();
               }
            }
         }
      } else {
         this.I1lIl1lIl1llIlIIlllllI.set(0);
         this.l1111Il11llI1lIlI1Il11Il11();
      }
   }

   private Vec3d l1Il1ll1ll1I() {
      for (FakeLag.II1Il11l111II11IIl var2 : this.lIIlIlIIlllII1l1IlIII1IllIII) {
         if (var2.llIIl1lI1I1I111lIllIIl1II() != null) {
            return var2.llIIl1lI1I1I111lIllIIl1II();
         }
      }

      return null;
   }

   private Iterable<LivingEntity> ItemFilter(Vec3d var1) {
      if (GC.world == null) {
         return List.of();
      }

      double var2 = Math.max(this.minRange.IlIIl1IIl1IlI1IIl1Il1(), this.maxRange.IlIIl1IIl1IlI1IIl1Il1()) + 2.0;
      Box var4 = new Box(var1.x - var2, var1.y - var2, var1.z - var2, var1.x + var2, var1.y + var2, var1.z + var2);
      return GC.world.getEntitiesByClass(LivingEntity.class, var4, var0 -> true);
   }

   private boolean Ill111IlI11l(Packet<?> var1) {
      return var1 instanceof ChatMessageC2SPacket || var1 instanceof CommandExecutionC2SPacket;
   }

   private boolean lI1I1Illl1lIl1IllIIl1l11l() {
      if (GC.player != null && GC.player.isUsingItem()) {
         ItemStack var1 = GC.player.getActiveItem();
         return var1.contains(DataComponentTypes.FOOD)
            || var1.isOf(Items.MILK_BUCKET)
            || var1.isOf(Items.POTION)
            || var1.isOf(Items.SPLASH_POTION)
            || var1.isOf(Items.LINGERING_POTION);
      } else {
         return false;
      }
   }

   private boolean lII111I1IIII() {
      return GC.player == null || GC.world == null || GC.player.isDead() || GC.player.isTouchingWater() || GC.currentScreen != null;
   }

   private boolean II1Il11l111II11IIl(World var1, BlockPos var2, double var3) {
      return false;
   }

   @EventTarget(3)
   public void II1Il11l111II11IIl(lll111IIIlI1Il1l1Ill1Il1l var1) {
      if (!var1.isCancelled()
         && !this.I1l1IllIIl11l1II1l11II
         && !Blink.II1I1I1lIlIIIIIlIlIlI.II1IIllllI1ll111I11lIIl()
         && !TrapTp.ll1Illl1ll11I1IlI1lIl1llI11.II1IIllllI1ll111I11lIIl()
         && var1.lII11l1II11lllI111I1l1I1l1() != null) {
         if (GC.player != null && GC.world != null) {
            boolean var2 = GC.isOnThread();
            if (var2) {
               this.ll1l11l11Il();
            }

            Packet var3 = var1.lII11l1II11lllI111I1l1I1l1();
            int var4 = this.MojangApi(var3);
            if (var4 >= 0) {
               if (!var2 && !this.lIIlIlIIlllII1l1IlIII1IllIII.isEmpty()) {
                  var1.cancel();
                  this.lIIlIlIIlllII1l1IlIII1IllIII.add(new FakeLag.II1Il11l111II11IIl(var3, this.l1IIl11lI(var3)));
               }

               this.I1I1l1I11l(var4);
            } else if (!this.Ill111IlI11l(var3)) {
               var1.cancel();
               this.lIIlIlIIlllII1l1IlIII1IllIII.add(new FakeLag.II1Il11l111II11IIl(var3, this.l1IIl11lI(var3)));
            }
         } else {
            this.l1111Il11llI1lIlI1Il11Il11();
         }
      }
   }

   private void ll1l11l11Il() {
      int var1 = this.I1lIl1lIl1llIlIIlllllI.getAndSet(0);
      if (var1 != 0) {
         this.PlayerInputEvent(var1);
      }
   }

   private void I1lIl1I1llI111lllI1l() {
      if (!this.lIIlIlIIlllII1l1IlIII1IllIII.isEmpty() && GC.getNetworkHandler() != null) {
         this.I1l1IllIIl11l1II1l11II = true;

         FakeLag.II1Il11l111II11IIl var1;
         try {
            while ((var1 = this.lIIlIlIIlllII1l1IlIII1IllIII.poll()) != null) {
               GC.getNetworkHandler().sendPacket(var1.IIlIIllllI1l11Il1II());
            }
         } finally {
            this.I1l1IllIIl11l1II1l11II = false;
         }
      } else {
         this.lIIlIlIIlllII1l1IlIII1IllIII.clear();
      }
   }

   private LivingEntity l1IIIIl1lII1IlIIIll1(Vec3d var1) {
      double var2 = Math.min(this.minRange.IlIIl1IIl1IlI1IIl1Il1(), this.maxRange.IlIIl1IIl1IlI1IIl1Il1());
      double var4 = Math.max(this.minRange.IlIIl1IIl1IlI1IIl1Il1(), this.maxRange.IlIIl1IIl1IlI1IIl1Il1());
      double var6 = var2 * var2;
      double var8 = var4 * var4;
      LivingEntity var10 = null;
      double var11 = Double.MAX_VALUE;

      for (LivingEntity var14 : this.ItemFilter(var1)) {
         if (!this.ItemFilter(var14)) {
            double var15 = var14.squaredDistanceTo(var1);
            if (var15 >= var6 && var15 <= var8 && var15 < var11) {
               var10 = var14;
               var11 = var15;
            }
         }
      }

      return var10;
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (GC.player != null && GC.world != null) {
         this.ll1I1l11IIl1lllIIl1lll11 = this.l1IIIIl1lII1IlIIIll1(GC.player.getEntityPos()) != null;
      } else {
         this.ll1I1l11IIl1lllIIl1lll11 = false;
         this.l1111Il11llI1lIlI1Il11Il11();
      }
   }

   private LivingEntity l11IllI1I11(Vec3d var1) {
      double var2 = Math.max(this.minRange.IlIIl1IIl1IlI1IIl1Il1(), this.maxRange.IlIIl1IIl1IlI1IIl1Il1());
      double var4 = var2 * var2;
      LivingEntity var6 = null;
      double var7 = Double.MAX_VALUE;

      for (LivingEntity var10 : this.ItemFilter(var1)) {
         if (!this.ItemFilter(var10)) {
            double var11 = var10.getEntityPos().squaredDistanceTo(var1);
            if (var11 <= var4 && var11 < var7) {
               var6 = var10;
               var7 = var11;
            }
         }
      }

      return var6;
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

   private void I1I1l1I11l(int var1) {
      var1 |= 1;
      if (GC.isOnThread()) {
         this.PlayerInputEvent(var1);
      } else {
         this.I1lIl1lIl1llIlIIlllllI.accumulateAndGet(var1, (var0, var1x) -> var0 | var1x);
      }
   }

   private void Animation(Packet<?> var1) {
      if (var1 instanceof DisconnectS2CPacket) {
         this.l1111Il11llI1lIlI1Il11Il11();
         this.I1l1lI1lIIl1Ill1IIIl1l111Il.reset();
      } else if (var1 instanceof PlayerPositionLookS2CPacket) {
         this.lIIlIlIIlllII1l1IlIII1IllIII.removeIf(var0 -> IIlI11l1lll1l1II1.ItemFilter(var0.IIlIIllllI1l11Il1II()));
         this.IIl11l11lI1I11IIIl111l();
      } else if (var1 instanceof HealthUpdateS2CPacket) {
         this.IIl11l11lI1I11IIIl111l();
      } else if (!(
         var1 instanceof EntityVelocityUpdateS2CPacket var2
            && GC.player != null
            && var2.getEntityId() == GC.player.getId()
            && (var2.getVelocity().x != 0.0 || var2.getVelocity().y != 0.0 || var2.getVelocity().z != 0.0)
      )) {
         if (var1 instanceof ExplosionS2CPacket var3) {
            var3.playerKnockback().ifPresent(var1x -> {
               if (var1x.x != 0.0 || var1x.y != 0.0 || var1x.z != 0.0) {
                  this.IIl11l11lI1I11IIIl111l();
               }
            });
         }
      } else {
         this.IIl11l11lI1I11IIIl111l();
      }
   }

   private boolean I1IIlIl1() {
      FakeLag.II1Il11l111II11IIl var1 = this.lIIlIlIIlllII1l1IlIII1IllIII.peek();
      return var1 != null && System.currentTimeMillis() - var1.time() >= this.lI11lIIIl;
   }

   private boolean I1l11IIlIIIll1l1lI1II(Packet<?> var1) {
      if (var1 instanceof ResourcePackStatusC2SPacket) {
         return true;
      } else if (!this.IlIll1IlI11111I1.isEnabled() || !(var1 instanceof PlayerInteractEntityC2SPacket) && !(var1 instanceof HandSwingC2SPacket)) {
         return !this.IIlII11IIIl1l1IIl1lI1I.isEnabled() || !(var1 instanceof PlayerInteractBlockC2SPacket) && !(var1 instanceof UpdateSignC2SPacket)
            ? this.III1IllIIIll1Ill1111l1l11lll.isEnabled() && var1 instanceof PlayerActionC2SPacket
            : true;
      } else {
         return true;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private boolean ItemFilter(LivingEntity var1) {
      return var1 instanceof ArmorStandEntity || !I1l1I1IIIIl111I1Ill1ll1lI111I.II1Il11l111II11IIl(lll1llII1l11III1l1ll111lII, var1);
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         this.ll1l11l11Il();
         this.I1lIl1I1llI111lllI1l();
         this.ll1I1l11IIl1lllIIl1lll11 = false;
         super.onDisable();
      } else {
         throw new IllegalStateException();
      }
   }

   private void IIl11l11lI1I11IIIl111l() {
      this.I1I1l1I11l(2);
   }

   private void l1111Il11llI1lIlI1Il11Il11() {
      this.lIIlIlIIlllII1l1IlIII1IllIII.clear();
   }

   @EventTarget
   public void onRender3D(Render3DEvent var1) {
      if (this.renderBox.isEnabled() && GC.player != null) {
         Vec3d var2 = this.l1Il1ll1ll1I();
         if (var2 != null) {
            l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(GC.player.getDimensions(GC.player.getPose()).getBoxAt(var2), -1, 1.0F);
         }
      }
   }

   private long I1IIll11I() {
      int var1 = Math.round(Math.min(this.minDelay.IlIIl1IIl1IlI1IIl1Il1(), this.maxDelay.IlIIl1IIl1IlI1IIl1Il1()));
      int var2 = Math.round(Math.max(this.minDelay.IlIIl1IIl1IlI1IIl1Il1(), this.maxDelay.IlIIl1IIl1IlI1IIl1Il1()));
      return var2 <= var1 ? var1 : ThreadLocalRandom.current().nextInt(var1, var2 + 1);
   }

   private void l1lIIlI1lII111lll1IIlll1lIIll() {
      this.I1I1l1I11l(4);
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         this.lIIlIlIIlllII1l1IlIII1IllIII.clear();
         this.I1lIl1lIl1llIlIIlllllI.set(0);
         this.ll1I1l11IIl1lllIIl1lll11 = false;
         this.I1l1IllIIl11l1II1l11II = false;
         this.lI11lIIIl = this.I1IIll11I();
         this.I1l1lI1lIIl1Ill1IIIl1l111Il.reset();
         super.onEnable();
      } else {
         throw new IllegalStateException();
      }
   }

   private void ll1lI1l1l() {
      this.I1I1l1I11l(0);
   }

   private int MojangApi(Packet<?> var1) {
      if (this.lII111I1IIII() || !this.I1l1lI1lIIl1Ill1IIIl1l111Il.IIIIlIllI1111I1lIl((long)this.recoilTime.IlIIl1IIl1IlI1IIl1Il1())) {
         return 0;
      } else if (this.I1IIlIl1()) {
         return 4;
      } else if (this.I1l11IIlIIIll1l1lI1II(var1)) {
         return 2;
      } else {
         return !this.lI1I1Illl1lIl1IllIIl1l11l() && !this.lI1l11l1l1lll1I1I1l11IlI1I11() ? -1 : 0;
      }
   }

   public static final class II1Il11l111II11IIl {
      private final Packet<?> I11IIllIIl11llIll1IllI111;
      private final Vec3d l1I11I1llIII1I1;
      private final long III1III1l111l1llIllI11l1lI;
      private static final int __avt = 23070;

      private II1Il11l111II11IIl(Packet<?> var1, Vec3d var2, long var3) {
         this.I11IIllIIl11llIll1IllI111 = var1;
         this.l1I11I1llIII1I1 = var2;
         this.III1III1l111l1llIllI11l1lI = var3;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "packet=" + this.I11IIllIIl11llIll1IllI111 + ", " + "position=" + this.l1I11I1llIII1I1 + ", " + "time=" + this.III1III1l111l1llIllI11l1lI + "]";
      }

      public long time() {
         return this.III1III1l111l1llIllI11l1lI;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public Vec3d llIIl1lI1I1I111lIllIIl1II() {
         return this.l1I11I1llIII1I1;
      }

      public Packet<?> IIlIIllllI1l11Il1II() {
         return this.I11IIllIIl11llIll1IllI111;
      }

      private II1Il11l111II11IIl(Packet<?> var1, Vec3d var2) {
         this(var1, var2, System.currentTimeMillis());
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.I11IIllIIl11llIll1IllI111, this.l1I11I1llIII1I1, this.III1III1l111l1llIllI11l1lI);
      }
   }
}
