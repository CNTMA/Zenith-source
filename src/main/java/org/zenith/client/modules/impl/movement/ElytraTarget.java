package org.zenith.client.modules.impl.movement;

import com.darkmagician6.eventapi.EventTarget;
import java.util.Comparator;
import lombok.Generated;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.zenith.I11lI1Il11IllIlIl11I;
import org.zenith.I1I111ll;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.SimulatedPlayerInput;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.Rotation;
import org.zenith.IIIII1111111I11l1l1I1l1I1lI1l;
import org.zenith.IlI11lIIlIl1Il1I1lI;
import org.zenith.NumberSetting;
import org.zenith.IllIlII1l1IIII11lllll1III1;
import org.zenith.Module;
import org.zenith.l1l1IIlI11l11I1l1l;
import org.zenith.l1lII1IllIII;
import org.zenith.BooleanSetting;
import org.zenith.lIIIl1IllIlIIll1II;
import org.zenith.ModeSetting;
import org.zenith.Render3DEvent;
import org.zenith.lllllIIII1l1111IllI;
import org.zenith.client.modules.impl.combat.Aura;
import org.zenith.client.modules.impl.combat.AutoTotem;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "ElytraTarget", description = "module.elytratarget.description", category = ModuleCategory.MOVEMENT)
@Allow2Generation(level = GenerationLevel.FAST)
public final class ElytraTarget extends Module {
   private static final double I1l1lllIll = 0.35;
   public static final ElytraTarget lIll1lI1lI1II11lllI = new ElytraTarget();
   private final NumberSetting pursuitDistance = new NumberSetting(
      "module.elytraTarget.pursuitDistance", 30.0F, 10.0F, 100.0F, 5.0F, "module.elytraTarget.pursuitDistance.desc", "b"
   );
   private final BooleanSetting autoFWSetting = new BooleanSetting("module.elytraTarget.autoFWSetting", "module.elytraTarget.autoFWSetting.desc", true);
   private final ModeSetting predictMode = new ModeSetting(
      "module.elytraTarget.predictMode",
      "module.elytraTarget.predictMode.desc",
      "module.elytraTarget.predictMode.simulation",
      "module.elytraTarget.predictMode.velocity",
      "module.elytraTarget.predictMode.rotation"
   );
   private final NumberSetting predictDistance = new NumberSetting(
      "module.elytraTarget.predictDistance", 2.7F, 1.0F, 5.0F, 0.1F, "module.elytraTarget.predictDistance.desc", "", this::lll11lIll1I1I, null
   );
   private final NumberSetting predictTicks = new NumberSetting(
      "module.elytraTarget.predictTicks", 3.0F, 0.0F, 6.0F, 1.0F, "module.elytraTarget.predictTicks.desc", "t", this::llI1llII11lI1IllllllIIl1, null
   );
   private final NumberSetting predictStrength = new NumberSetting(
      "module.elytraTarget.predictStrength", 3.0F, 1.5F, 10.0F, 0.5F, "module.elytraTarget.predictStrength.desc", "b", this::l11IlIIIlIlIl1llIIl1lll1l1I, null
   );
   private final NumberSetting overtakeBps = new NumberSetting(
      "module.elytraTarget.overtakeBps", 15.0F, 10.0F, 30.0F, 1.0F, "module.elytraTarget.overtakeBps.desc", "bps", this::l11IlIIIlIlIl1llIIl1lll1l1I, null
   );
   private final BooleanSetting instantResponse = new BooleanSetting(
      "module.elytraTarget.instantResponse", "module.elytraTarget.instantResponse.desc", true
   );
   private final NumberSetting responseSpeed = new NumberSetting(
      "module.elytraTarget.responseSpeed", 1.7F, 1.0F, 3.0F, 0.05F, "module.elytraTarget.responseSpeed.desc", "", this.instantResponse::isEnabled, null
   );
   private final BooleanSetting predictCube = new BooleanSetting("module.elytraTarget.predictCube", "module.elytraTarget.predictCube.desc", true);
   private final NumberSetting predictFillAlpha = new NumberSetting(
      "module.elytraTarget.predictFillAlpha", 40.0F, 0.0F, 255.0F, 1.0F, "module.elytraTarget.predictFillAlpha.desc", "", this.predictCube::isEnabled
   );
   private final IlI11lIIlIl1Il1I1lI lII1IllIlll1I1 = new IlI11lIIlIl1Il1I1lI();
   private final IlI11lIIlIl1Il1I1lI III1I1IlIlI1 = new IlI11lIIlIl1Il1I1lI();
   private LivingEntity IllIlllII1II1111Ill1l1I;
   private Box lIIlI1lIllI1I1lllIll111;
   private static final int __avt = __aetherealVaultGate();

   public Vec3d l1I1IlllIlI(Vec3d var1, Vec3d var2, Vec3d var3) {
      ClientPlayerEntity var4 = GC.player;
      if (this.isEnabled()
         && this.instantResponse.isEnabled()
         && var4 != null
         && GC.world != null
         && var4.isGliding()
         && IllIlII1l1IIII11lllll1III1.I111llIlIlllII1l11llIlIl() != null) {
         LivingEntity var5 = this.IllIlllII1II1111Ill1l1I;
         if (var5 != null && !var5.isGliding() && var4.getEyePos().distanceTo(IllI1l1l1(var4.getEyePos(), var5.getBoundingBox())) < 2.6) {
            return var2;
         }

         double var6 = this.responseSpeed.IlIIl1IIl1IlI1IIl1Il1();
         if (var5 != null && var4.getEyePos().distanceTo(var5.getEyePos().add(var5.getVelocity())) < 2.0) {
            var6 = var5.getVelocity().length();
         }

         return lIIIl1IllIlIIll1II.II1Il11l111II11IIl(var4, var3.multiply(var6), var3, 1.0);
      } else {
         return var2;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @EventTarget
   public void onRender3D(Render3DEvent var1) {
      if (this.predictCube.isEnabled() && this.lIIlI1lIllI1I1lllIll111 != null) {
         int var2 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(0).II11IllIIll1Ill1llIIlllIlI();
         int var3 = Math.round(this.predictFillAlpha.IlIIl1IIl1IlI1IIl1Il1());
         int var4 = var3 << 24 | var2 & 16777215;
         l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(this.lIIlI1lIllI1I1lllIll111, var4, 1.5F, true, true, false);
      }
   }

   private static double l1I1lI1I11(LivingEntity var0) {
      double var1 = var0.getX() - var0.lastX;
      double var3 = var0.getY() - var0.lastY;
      double var5 = var0.getZ() - var0.lastZ;
      return Math.sqrt(var1 * var1 + var3 * var3 + var5 * var5) * 20.0;
   }

   private void I1lIIIlI1l1l1l1Il1() {
      this.lIIlI1lIllI1I1lllIll111 = null;
   }

   private boolean l11IlIIIlIlIl1llIIl1lll1l1I() {
      return this.predictMode.lIl11IlII1Ill111llIll("module.elytraTarget.predictMode.rotation");
   }

   private Box NetRegionManager(Vec3d var1) {
      return new Box(var1.x - 0.35, var1.y - 0.35, var1.z - 0.35, var1.x + 0.35, var1.y + 0.35, var1.z + 0.35);
   }

   private LivingEntity lll1l1l1lI1II1l1l1() {
      LivingEntity var1 = Aura.lIII11IlIIIlIIl1llllI11I.l1IlI11ll1l11II11();
      if (this.NetRegionManager(var1)) {
         return var1;
      }

      ClientPlayerEntity var2 = GC.player;
      return var2 != null && GC.world != null
         ? GC.world
            .getPlayers()
            .stream()
            .filter(var1x -> var1x != var2)
            .filter(this::NetRegionManager)
            .filter(var0 -> !II1Il11l111II11IIl.l1I1IlllIlI().l1IIIIl1lII1IlIIIll1().l1I1IlllIlI(var0))
            .min(Comparator.comparingDouble(var2::distanceTo))
            .orElse(null)
         : null;
   }

   private boolean llI1llII11lI1IllllllIIl1() {
      return this.predictMode.lIl11IlII1Ill111llIll("module.elytraTarget.predictMode.simulation");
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

   private static Vec3d IllI1l1l1(Vec3d var0, Box var1) {
      return new Vec3d(
         MathHelper.clamp(var0.x, var1.minX, var1.maxX), MathHelper.clamp(var0.y, var1.minY, var1.maxY), MathHelper.clamp(var0.z, var1.minZ, var1.maxZ)
      );
   }

   private boolean NetRegionManager(LivingEntity var1) {
      ClientPlayerEntity var2 = GC.player;
      return var2 != null
         && var1 != null
         && var1.isAlive()
         && var2.isGliding()
         && var1.isGliding()
         && var2.distanceTo(var1) <= this.pursuitDistance.IlIIl1IIl1IlI1IIl1Il1();
   }

   private void resetState() {
      this.IllIlllII1II1111Ill1l1I = null;
      this.lIIlI1lIllI1I1lllIll111 = null;
      this.lII1IllIlll1I1.reset();
      this.III1I1IlIlI1.reset();
   }

   @Generated
   public Box lIlII1IIIII11Il1Il1111III() {
      return this.lIIlI1lIllI1I1lllIll111;
   }

   @EventTarget
   public void l1IIl11lI(IIIII1111111I11l1l1I1l1I1lI1l var1) {
      ClientPlayerEntity var2 = GC.player;
      this.IllIlllII1II1111Ill1l1I = this.lll1l1l1lI1II1l1l1();
      if (var2 != null && this.CaptchaLogger(this.IllIlllII1II1111Ill1l1I)) {
         Vec3d var3 = this.CloudAvatarApi(this.IllIlllII1II1111Ill1l1I);
         this.lIIlI1lIllI1I1lllIll111 = this.NetRegionManager(var3);
         Vec3d var4 = var2.getEyePos();
         Rotation var5 = I1I111ll.IIIl1llll1lIIlI1lIlII1l1lI1III(var3.subtract(var4));
         Rotation var6 = var5;
         GA.II1Il11l111II11IIl(
            new lllllIIII1l1111IllI(
               var6, () -> GB.II1Il11l111II11IIl(Aura.lIII11IlIIIlIIl1llllI11I.lI1III1IIlIl1(), var6), Aura.lIII11IlIIIlIIl1llllI11I.lI1III1IIlIl1()
            ),
            7,
            this
         );
         if (this.autoFWSetting.isEnabled()
            && !ElytraMotion.II1l1ll1lll11.I111I1l1I1lI111()
            && !AutoTotem.l1ll11lllIlIlll1l11I1II1lll.Il1Il11IIIIlI11l1I()
            && this.lII1IllIlll1I1.IIIIlIllI1111I1lIl(400L)) {
            l1lII1IllIII.II1Il11l111II11IIl(Items.FIREWORK_ROCKET, var0 -> true, Hand.OFF_HAND);
            this.lII1IllIlll1I1.reset();
         }
      } else {
         this.I1lIIIlI1l1l1l1Il1();
      }
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         this.resetState();
         super.onEnable();
      } else {
         throw new IllegalStateException();
      }
   }

   private Vec3d CloudAvatarApi(LivingEntity var1) {
      if (this.llI1llII11lI1IllllllIIl1()) {
         int var5 = this.lI1l1111III1Il11IIIIl();
         return var1 instanceof PlayerEntity var3
            ? SimulatedPlayerInput.l1I1IlllIlI(var3, var5).zv.getCenter()
            : var1.getBoundingBox().getCenter().add(var1.getVelocity().multiply(var5));
      } else if (this.lll11lIll1I1I()) {
         Vec3d var4 = var1.getTrackedPosition().getPos();
         return var1.dimensions
            .getBoxAt(var4)
            .getCenter()
            .add(((I11lI1Il11IllIlIl11I)var1).zenithDLC$getServerDelta().multiply(this.predictDistance.IlIIl1IIl1IlI1IIl1Il1()));
      } else if (this.l11IlIIIlIlIl1llIIl1lll1l1I()) {
         Vec3d var2 = var1.getBoundingBox().getCenter();
         return l1I1lI1I11(var1) <= this.overtakeBps.IlIIl1IIl1IlI1IIl1Il1()
            ? var2
            : var2.add(var1.getRotationVector().multiply(this.predictStrength.IlIIl1IIl1IlI1IIl1Il1()));
      } else {
         return var1.getTrackedPosition().getPos();
      }
   }

   private int lI1l1111III1Il11IIIIl() {
      return (int)this.predictTicks.IlIIl1IIl1IlI1IIl1Il1();
   }

   public boolean CaptchaLogger(LivingEntity var1) {
      return this.isEnabled() && this.NetRegionManager(var1);
   }

   private ElytraTarget() {
   }

   private boolean lll11lIll1I1I() {
      return this.predictMode.lIl11IlII1Ill111llIll("module.elytraTarget.predictMode.velocity");
   }
}
