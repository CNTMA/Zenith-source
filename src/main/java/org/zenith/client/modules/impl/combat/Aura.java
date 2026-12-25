package org.zenith.client.modules.impl.combat;

import com.darkmagician6.eventapi.EventTarget;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import lombok.Generated;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.DoorBlock;
import net.minecraft.block.GrassBlock;
import net.minecraft.block.StairsBlock;
import net.minecraft.block.TrapdoorBlock;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.AxeItem;
import net.minecraft.item.ShieldItem;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.zenith.I1I111ll;
import org.zenith.I1I1lIllIllll11;
import org.zenith.ModuleInfo;
import org.zenith.I1l1I1IIIIl111I1Ill1ll1lI111I;
import org.zenith.ModuleCategory;
import org.zenith.I1lI1lll1ll11Il;
import org.zenith.SimulatedPlayerInput;
import org.zenith.I1llIIIll1Il1l1lIlII1lIIl;
import org.zenith.Rotation;
import org.zenith.IIIII1111111I11l1l1I1l1I1lI1l;
import org.zenith.IIlIl1Il1IIIl;
import org.zenith.ListSetting;
import org.zenith.IlI11lIIlIl1Il1I1lI;
import org.zenith.GroupSetting;
import org.zenith.NumberSetting;
import org.zenith.MovementPacketEvent;
import org.zenith.IllIlII1l1IIII11lllll1III1;
import org.zenith.Module;
import org.zenith.l1IlI1lll;
import org.zenith.l1lII1IllIII;
import org.zenith.BooleanSetting;
import org.zenith.lIIII11lIIl1;
import org.zenith.PlayerTickEvent;
import org.zenith.lIlIlI1l1IIl;
import org.zenith.lIllI1llllIII1;
import org.zenith.ll1I1II1Il;
import org.zenith.PlayerInputEvent;
import org.zenith.ll1ll1l11l1lllIIIIl1;
import org.zenith.PacketEvent;
import org.zenith.ModeSetting;
import org.zenith.lllllIIII1l1111IllI;
import org.zenith.base.rotation.mods.I1I1lI111lII1;
import org.zenith.client.modules.impl.movement.WallBypass;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "Aura", category = ModuleCategory.COMBAT, description = "module.aura.description")
@Allow2Generation(level = GenerationLevel.FAST)
public final class Aura extends Module {
   public static final Aura lIII11IlIIIlIIl1llllI11I = new Aura();
   private final GroupSetting targetSettingWindow = new GroupSetting(
      "module.aura.targetSettingWindow",
      "module.aura.targetWindow.desc",
      () -> true,
      ListSetting.II1Il11l111II11IIl(
         "module.aura.targetTypeSetting",
         "module.aura.targetTypeSetting.desc",
         List.of("module.aura.targetPlayers", "module.aura.noarmor", "module.aura.targetHostile", "module.aura.targetPeaceful")
      ),
      ListSetting.II1Il11l111II11IIl(
         "module.aura.targetSortSetting",
         "module.aura.targetSortSetting.desc",
         List.of("module.aura.targetFov", "module.aura.targetArmor", "module.aura.targetHp", "module.aura.targetDistance")
      ),
      new BooleanSetting("module.aura.safeTarget", "module.aura.safeTarget.desc", true)
   );
   private final NumberSetting distance = new NumberSetting(
      "module.aura.distance", 3.0F, 0.5F, 6.0F, 0.1F, "module.aura.distance.desc", "b"
   );
   private final NumberSetting distanceRotation = new NumberSetting(
      "module.aura.distanceRotation", 0.1F, 0.0F, 6.0F, 0.1F, "module.aura.distanceRotation.desc", "b"
   );
   private final BooleanSetting onlyCrit = new BooleanSetting("module.aura.onlyCrit", "module.aura.onlyCrit.desc", true);
   private final BooleanSetting smartCrit = new BooleanSetting(
      "module.aura.smartCrit", "module.aura.smartCrit.desc", false, this.onlyCrit::isEnabled
   );
   private final ModeSetting cooldownMode = new ModeSetting("module.aura.cooldownMode", "module.aura.cooldownMode.desc");
   private final ModeSetting.II1Il11l111II11IIl lIl1I1IlIII = new ModeSetting.II1Il11l111II11IIl(
      this.cooldownMode, "module.aura.slowMode"
   );
   private final ModeSetting.II1Il11l111II11IIl IlIII1lIl1l11I11111l11l1 = new ModeSetting.II1Il11l111II11IIl(
         this.cooldownMode, "module.aura.speedMode"
      )
      .IIllI1lIlI11II1IllI();
   private final ModeSetting.II1Il11l111II11IIl IllIIl1lIIIl1Il = new ModeSetting.II1Il11l111II11IIl(
      this.cooldownMode, "module.aura.customMode"
   );
   private final NumberSetting timeCooldown = new NumberSetting(
      "module.aura.timeCooldown", 0.0F, -1.0F, 1.0F, 0.5F, "module.aura.timeCooldown.desc", "t", this.IllIIl1lIIIl1Il::isSelected, null
   );
   private final NumberSetting attackCooldown = new NumberSetting(
      "module.aura.attackCooldown", 1.0F, 0.0F, 1.0F, 0.01F, "module.aura.attackCooldown.desc", "%", this.IllIIl1lIIIl1Il::isSelected, null
   );
   private final BooleanSetting tpsSynch = new BooleanSetting("module.aura.tpsSynch", "module.aura.tpsSynch.desc", false);
   private final ModeSetting rotationMode = new ModeSetting("module.aura.rotationMode", "module.aura.rotationMode.desc");
   private final ModeSetting.II1Il11l111II11IIl lI111llllII = new ModeSetting.II1Il11l111II11IIl(
         this.rotationMode, "HolyWorld"
      )
      .IIllI1lIlI11II1IllI();
   private final ModeSetting.II1Il11l111II11IIl llll1l11IIllII1 = new ModeSetting.II1Il11l111II11IIl(
      this.rotationMode, "FunTime"
   );
   private final ModeSetting.II1Il11l111II11IIl II11ll1lIlIl = new ModeSetting.II1Il11l111II11IIl(
      this.rotationMode, "SpokyTime"
   );
   private final ModeSetting.II1Il11l111II11IIl I111I1ll11lll1IIl11Il1 = new ModeSetting.II1Il11l111II11IIl(
      this.rotationMode, "FuntimeExploit"
   );
   private final ModeSetting.II1Il11l111II11IIl Ill1ll1I1Il111I1Il1111 = new ModeSetting.II1Il11l111II11IIl(
      this.rotationMode, "module.aura.legit"
   );
   private final ModeSetting.II1Il11l111II11IIl lI1IIIIlI = new ModeSetting.II1Il11l111II11IIl(
      this.rotationMode, "module.aura.snap"
   );
   private final ModeSetting.II1Il11l111II11IIl I1lI1IlII11llllIlI1I11l1 = new ModeSetting.II1Il11l111II11IIl(
      this.rotationMode, "module.aura.hvh"
   );
   private final ModeSetting.II1Il11l111II11IIl llllIII1IIl1III11111ll111IlI = new ModeSetting.II1Il11l111II11IIl(
      this.rotationMode, "ReallyWorld"
   );
   private final ModeSetting.II1Il11l111II11IIl IlI1Ill1llIIIIl11Illll1lll1111 = new ModeSetting.II1Il11l111II11IIl(
      this.rotationMode, "NeuroBC"
   );
   private final ModeSetting.II1Il11l111II11IIl l1IIlI111Il1lIlllIll1 = new ModeSetting.II1Il11l111II11IIl(
      this.rotationMode, "NeuroBC-2"
   );
   private final ModeSetting.II1Il11l111II11IIl Il1ll111Il1ll = new ModeSetting.II1Il11l111II11IIl(
      this.rotationMode, "TestNerv"
   );
   private final ModeSetting.II1Il11l111II11IIl II11llI11II11lIIlI1lIII1 = new ModeSetting.II1Il11l111II11IIl(
      this.rotationMode, "TestNerv-2"
   );
   private final NumberSetting TestNerv = new NumberSetting(
      "TestNerv удержание",
      50.0F,
      0.0F,
      100.0F,
      5.0F,
      "Доля времени прицела на цели (0 — слабый, 100 — профи)",
      "%",
      () -> this.lI1l1l1111l1I1I1II1IIlll() || this.II11llI11II11lIIlI1lIII1.isSelected()
   );
   private final ModeSetting.II1Il11l111II11IIl IIlIll1lII1l1IlIII111IIllI1I = new ModeSetting.II1Il11l111II11IIl(
      this.rotationMode, "NeuroBC-Hand"
   );
   private final ModeSetting legitMode = new ModeSetting(
      "module.aura.legitMode", "module.aura.legitMode.desc", this.Ill1ll1I1Il111I1Il1111::isSelected
   );
   private final ModeSetting.II1Il11l111II11IIl l11I1l1I111I = new ModeSetting.II1Il11l111II11IIl(
         this.legitMode, "module.aura.legitSnap"
      )
      .IIllI1lIlI11II1IllI();
   private final ModeSetting.II1Il11l111II11IIl IIIllIll1IlII1ll1Ill = new ModeSetting.II1Il11l111II11IIl(
      this.legitMode, "module.aura.legitJerk"
   );
   private final ModeSetting.II1Il11l111II11IIl ll1lllI111 = new ModeSetting.II1Il11l111II11IIl(
      this.legitMode, "module.aura.legitConstant"
   );
   private final NumberSetting legitMaxAngle = new NumberSetting(
      "module.aura.legitMaxAngle", 5.0F, 0.5F, 180.0F, 0.5F, "module.aura.legitMaxAngle.desc", "°", this.Ill1ll1I1Il111I1Il1111::isSelected, null
   );
   private final ModeSetting sprintMode = new ModeSetting("module.aura.sprintMode", "module.aura.sprintMode.desc");
   private final ModeSetting.II1Il11l111II11IIl IIll1l1111III1 = new ModeSetting.II1Il11l111II11IIl(
      this.sprintMode, "module.aura.sprintHvh"
   );
   private final ModeSetting.II1Il11l111II11IIl III1ll1lI1l11 = new ModeSetting.II1Il11l111II11IIl(
         this.sprintMode, "module.aura.sprintNormal"
      )
      .IIllI1lIlI11II1IllI();
   private final ModeSetting.II1Il11l111II11IIl I1I1IlllIlI1llllIIlII = new ModeSetting.II1Il11l111II11IIl(
      this.sprintMode, "module.aura.sprintLegit"
   );
   private final ModeSetting.II1Il11l111II11IIl III1II1l1lIII1l = new ModeSetting.II1Il11l111II11IIl(
      this.sprintMode, "module.aura.sprintSuperLegit"
   );
   private final ModeSetting.II1Il11l111II11IIl Il1lIlllII1I1ll1lI11lI11ll = new ModeSetting.II1Il11l111II11IIl(
      this.sprintMode, "module.aura.sprintNone"
   );
   private final ModeSetting correction = new ModeSetting("module.aura.correction", "module.aura.correction.desc");
   private final ModeSetting.II1Il11l111II11IIl IlI1I11l11lIl1I1ll1l1I = new ModeSetting.II1Il11l111II11IIl(
      this.correction, "module.aura.correctionFocus"
   );
   private final ModeSetting.II1Il11l111II11IIl I1l1lIlI11IlIIll = new ModeSetting.II1Il11l111II11IIl(
         this.correction, "module.aura.correctionGood"
      )
      .IIllI1lIlI11II1IllI();
   private final ModeSetting.II1Il11l111II11IIl lI1Il111lll1I11IlI1 = new ModeSetting.II1Il11l111II11IIl(
      this.correction, "module.aura.correctionNone"
   );
   private final BooleanSetting akbExploit = new BooleanSetting(
      "module.aura.akbExploit",
      "module.aura.akbExploit.desc",
      false,
      () -> this.I1lI1IlII11llllIlI1I11l1.isSelected() || this.llllIII1IIl1III11111ll111IlI.isSelected()
   );
   private final ListSetting settings = new ListSetting("module.aura.settings", "module.aura.settings.desc");
   private final ListSetting.II1Il11l111II11IIl II1lIllllII1IllIlII1 = new ListSetting.II1Il11l111II11IIl(
      this.settings, "module.aura.shieldBreak", true
   );
   private final ListSetting.II1Il11l111II11IIl IlII1IIIII1ll111lIlll11I1ll = new ListSetting.II1Il11l111II11IIl(
      this.settings, "module.aura.shielRealese", true
   );
   private final ListSetting.II1Il11l111II11IIl Illll1lll11ll1 = new ListSetting.II1Il11l111II11IIl(
      this.settings, "module.aura.eatUseAttack", true
   );
   private final ListSetting.II1Il11l111II11IIl llIlII111l11Il11lI = new ListSetting.II1Il11l111II11IIl(
      this.settings, "module.aura.attackIgnoreWals", true
   );
   private final ModeSetting wallBypassMode = new ModeSetting(
      "module.aura.wallBypassMode",
      "module.aura.wallBypassMode.desc",
      this.llIlII111l11Il11lI::isEnabled,
      "module.aura.wallBypassMode.realyworld",
      "module.aura.wallBypassMode.none"
   );
   private final BooleanSetting wallbypass = new BooleanSetting(
      "module.aura.wallbypass", "module.aura.wallbypass.desc", true, () -> !this.llIlII111l11Il11lI.isEnabled()
   );
   private final IIlIl1Il1IIIl IIlI1llI11I1lIIl1lI = new IIlIl1Il1IIIl();
   private LivingEntity IllIlllII1II1111Ill1l1I = null;
   private int I1IlII11II1 = -1;
   private final List<Entity> Illl11IllllI1IIllllI11I1l1 = new ArrayList<>();
   private LivingEntity Il1I1IlIl1l11I11IIIII1IIl = null;
   private final IlI11lIIlIl1Il1I1lI IllIl11l1lll1111Il1111Il1ll1lI = new IlI11lIIlIl1Il1I1lI();
   private boolean I11l1I1I1ll1llII1l1l11lI = false;
   private boolean l11I11Il111111lIl11l1I1lIIlIl = false;
   private boolean III11I1I1I1IIllII1I = false;
   private static final double IIllllll111llIlllll11l = 0.2;
   private static final double Il1lIl1llll = 0.3;
   private int I1IIIIII1llII = 0;
   private int lI1llll11I11I1I1I11I1 = 2;
   private boolean l11IIl1Il1l1llIIlIIl11I = false;
   int I1I1I11Il1 = 0;
   private static final int __avt = __aetherealVaultGate();

   public double I1lIII1lII() {
      return 0.0;
   }

   @EventTarget
   public void onPlayerInput(PlayerInputEvent var1) {
      if (this.IlI1I11l11lIl1I1ll1l1I.isSelected() && this.IllIlllII1II1111Ill1l1I != null) {
         SimulatedPlayerInput var2 = SimulatedPlayerInput.HandRotationConfig(1);
         Box var3 = Backtrack.I1l1ll1IllllI.isEnabled() && Backtrack.I1l1ll1IllllI.Illl1III1I1IIIIlll1III11Ill() != null
            ? this.IllIlllII1II1111Ill1l1I.dimensions.getBoxAt(Backtrack.I1l1ll1IllllI.Illl1III1I1IIIIlll1III11Ill())
            : (
               this.IllIlllII1II1111Ill1l1I instanceof PlayerEntity var4
                  ? SimulatedPlayerInput.l1I1IlllIlI(var4, 1).zv
                  : this.IllIlllII1II1111Ill1l1I.getBoundingBox()
            );
         Rotation var6 = I1I111ll.IIIl1llll1lIIlI1lIlII1l1lI1III(var3.getCenter().subtract(var2.lIl11lIIIlI1lI1llll));
         ll1ll1l11l1lllIIIIl1.II1Il11l111II11IIl(var1, GA.I1IIIII1IIlIIllIlI1I1l1l1lIII().I1lIlI1lI11I1lIIII(), var6.I1lIlI1lI11I1lIIII());
      } else if (this.I1l1lIlI11IlIIll.isSelected() || this.IllIlllII1II1111Ill1l1I == null) {
         ll1ll1l11l1lllIIIIl1.II1Il11l111II11IIl(var1, GA.I1IIIII1IIlIIllIlI1I1l1l1lIII().I1lIlI1lI11I1lIIII(), GC.player.getYaw());
      }

      if (this.IllIlllII1II1111Ill1l1I != null) {
         this.l1lll11l1l(var1);
      }
   }

   public boolean l1IIl11lI(Rotation var1) {
      return this.l1I1IlllIlI(var1, this.IIll1llIllIl1(), this.IllIlllII1II1111Ill1l1I.getBoundingBox())
         || this.l1I1IlllIlI(var1, this.IIll1llIllIl1(), this.II1111IIIIl1IlIll111l1());
   }

   @EventTarget
   public void II1Il11l111II11IIl(I1llIIIll1Il1l1lIlII1lIIl var1) {
      if (this.IllIlllII1II1111Ill1l1I != null
         && !this.l11IIl1Il1l1llIIlIIl11I
         && !GC.player.isOnGround()
         && this.l1l1Il11I1IIIIll111II()
         && this.III1ll1lI1l11.isSelected()) {
         var1.Ill111IlI11l(false);
      }
   }

   @Override
   public void onEnable() {
      super.onEnable();
   }

   public boolean l1I1IlllIlI(float var1, boolean var2) {
      if (this.tpsSynch.isEnabled()) {
         return Criticals.lI1Il1llIIlI1l1l1I11Ill11IIl1I.lI1lIIl1Il1l1IIII11l1()
            ? Criticals.lI1Il1llIIlI1l1l1I11Ill11IIl1I.I1IlII1l1l1lll(var1)
            : org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lI1IlIl1I11II111l11l().I1111l1IIIlllllI1II11l1Il111I().l1I1lI1I11(this.llll11l11l11IlIl1III(), var1);
      }

      if (this.cooldownMode.lI1IlIl1I11II111l11l(1)) {
         return !I1I1lIllIllll11.II11l111l1IllII() && !GC.player.isOnGround()
            ? GC.player.getAttackCooldownProgress(0.5F) > 0.9
            : GC.player.getAttackCooldownProgress(0.5F) >= 1.0F;
      }

      if (!this.lIl1I1IlIII.isSelected()) {
         var2 = false;
      }

      float var3 = this.IllIIl1lIIIl1Il.isSelected() ? this.timeCooldown.IlIIl1IIl1IlI1IIl1Il1() : 1.0F;
      float var4 = this.IllIIl1lIIIl1Il.isSelected() ? this.attackCooldown.IlIIl1IIl1IlI1IIl1Il1() : 1.0F;
      return var2 && !GC.player.isSubmergedInWater()
         ? GC.player.getAttackCooldownProgress(0.0F + var1) == 1.0F
         : GC.player.getAttackCooldownProgress(var3 + var1) >= var4;
   }

   @EventTarget
   public void II1Il11l111II11IIl(lIlIlI1l1IIl var1) {
      if (this.IllIlllII1II1111Ill1l1I != null) {
         if (this.l11I11Il111111lIl11l1I1lIIlIl && this.IIlIlIll1I1I1l1I()) {
            this.I11l1I1I1ll1llII1l1l11lI = false;
            this.l11I11Il111111lIl11l1I1lIIlIl = false;
            this.l11IIl1Il1l1llIIlIIl11I = true;
         }
      }
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (GC.player.isDead() || this.IllIlllII1II1111Ill1l1I == null) {
         this.l11IIl1Il1l1llIIlIIl11I = false;
      }

      if (this.l11IIl1Il1l1llIIlIIl11I && this.IllIlllII1II1111Ill1l1I != null && !GC.player.isDead()) {
         if (this.IIll1l1111III1.isSelected() && org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lI1IlIl1I11II111l11l().I1Il1l1lIlll1111l111Illll1I()) {
            GC.player.setSprinting(false);
            GC.player.sendSprintingPacket();
         }

         this.IlIl1lIl1lllIl1lIl1111lI1lI111();
         I1I1lIllIllll11.l1lll11l1l(this.IllIlllII1II1111Ill1l1I);
         if (this.I111I1ll11lll1IIl11Il1.isSelected()) {
            Rotation var2 = Gy.PotionItemFilter().I1IIIII1IIlIIllIlI1I1l1l1lIII();
            org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().IllI1l1l1(var2.IlII1lII1lIIIll(-0.1248F, -0.1747F));
            IllIlII1l1IIII11lllll1III1.useItem(Hand.MAIN_HAND);
            org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().IllI1l1l1(var2);
            IllIlII1l1IIII11lllll1III1.useItem(Hand.MAIN_HAND);
            org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().IllI1l1l1(var2.IlII1lII1lIIIll(-0.2745F, -0.2246F));
            IllIlII1l1IIII11lllll1III1.useItem(Hand.MAIN_HAND);
            org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().IllI1l1l1(var2);
            IllIlII1l1IIII11lllll1III1.useItem(Hand.MAIN_HAND);
            org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().IllI1l1l1(var2.IlII1lII1lIIIll(-0.2995F, -0.0749F));
            IllIlII1l1IIII11lllll1III1.useItem(Hand.MAIN_HAND);
            org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().IllI1l1l1(var2);
            IllIlII1l1IIII11lllll1III1.useItem(Hand.MAIN_HAND);
            org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().IllI1l1l1(var2.IlII1lII1lIIIll(-0.0749F, 0.0499F));
            IllIlII1l1IIII11lllll1III1.useItem(Hand.MAIN_HAND);
            org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().IllI1l1l1(var2);
            IllIlII1l1IIII11lllll1III1.useItem(Hand.MAIN_HAND);
            org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().IllI1l1l1(var2.IlII1lII1lIIIll(0.4243F, 0.4991F));
            IllIlII1l1IIII11lllll1III1.useItem(Hand.MAIN_HAND);
            org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().IllI1l1l1(var2);
            IllIlII1l1IIII11lllll1III1.useItem(Hand.MAIN_HAND);
            org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().IllI1l1l1(var2.IlII1lII1lIIIll(0.6239F, 0.3993F));
            IllIlII1l1IIII11lllll1III1.useItem(Hand.MAIN_HAND);
            org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().IllI1l1l1(var2);
            IllIlII1l1IIII11lllll1III1.useItem(Hand.MAIN_HAND);
            org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().IllI1l1l1(var2.IlII1lII1lIIIll(0.1497F, 0.0F));
            IllIlII1l1IIII11lllll1III1.useItem(Hand.MAIN_HAND);
            org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().IllI1l1l1(var2);
            IllIlII1l1IIII11lllll1III1.useItem(Hand.MAIN_HAND);
            org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().IllI1l1l1(var2.IlII1lII1lIIIll(-0.025F, -0.0749F));
            IllIlII1l1IIII11lllll1III1.useItem(Hand.MAIN_HAND);
            org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().IllI1l1l1(var2);
            IllIlII1l1IIII11lllll1III1.useItem(Hand.MAIN_HAND);
            org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().IllI1l1l1(var2.IlII1lII1lIIIll(-0.2246F, -0.2246F));
            IllIlII1l1IIII11lllll1III1.useItem(Hand.MAIN_HAND);
            org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().IllI1l1l1(var2);
            IllIlII1l1IIII11lllll1III1.useItem(Hand.MAIN_HAND);
            org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().IllI1l1l1(var2.IlII1lII1lIIIll(-0.1747F, -0.1747F));
            IllIlII1l1IIII11lllll1III1.useItem(Hand.MAIN_HAND);
            org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().IllI1l1l1(var2);
            IllIlII1l1IIII11lllll1III1.useItem(Hand.MAIN_HAND);
         }
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private boolean III11Il1l1l() {
      return this.smartCrit.isEnabled() && GC.player.isOnGround() && !GC.options.jumpKey.isPressed();
   }

   @EventTarget
   public void II1Il11l111II11IIl(lIllI1llllIII1 var1) {
   }

   public boolean llIIl1lI1lIl1III111I1lIlIl() {
      if (!this.II11ll1lIlIl.isSelected()) {
         if (GC.player.isGliding() || I1I1lIllIllll11.II11l111l1IllII()) {
            return false;
         } else {
            return !this.onlyCrit.isEnabled() ? false : !this.III11Il1l1l();
         }
      } else {
         return this.onlyCrit.isEnabled() && this.I1lIII1lII_R1() && !this.III11Il1l1l();
      }
   }

   public boolean IIlIlIll1I1I1l1I() {
      return this.l1IIl11lI(GA.I1IIIII1IIlIIllIlI1I1l1l1lIII());
   }

   public void II1Il11l111II11IIl(Rotation var1, boolean var2, boolean var3) {
      if (this.Ill1ll1I1Il111I1Il1111.isSelected()) {
         this.CloudPresence(var3);
      } else {
         GB.llI1lIl111l1I1l1().l11llI111I1Il();
         if (this.IIlIll1lII1l1IlIII111IIllI1I.isSelected()) {
            GA.II1Il11l111II11IIl(new lllllIIII1l1111IllI(var1, () -> GB.II1Il11l111II11IIl(GB.l1111II_R1(), var1), GB.l1111II_R1()), 1, this);
         } else if (this.II11llI11II11lIIlI1lIII1.isSelected()) {
            GA.II1Il11l111II11IIl(
               new lllllIIII1l1111IllI(var1, () -> GB.II1Il11l111II11IIl(GB.l1Il1IIl11ll1l1lI1I1I1I(), var1), GB.l1Il1IIl11ll1l1lI1I1I1I()), 1, this
            );
         } else if (this.lI1l1l1111l1I1I1II1IIlll()) {
            GA.II1Il11l111II11IIl(
               new lllllIIII1l1111IllI(var1, () -> GB.II1Il11l111II11IIl(GB.I11IlllIlI1l1ll1lI1IIll1I11I1(), var1), GB.I11IlllIlI1l1ll1lI1IIll1I11I1()),
               1,
               this
            );
         } else if (this.l1IIlI111Il1lIlllIll1.isSelected()) {
            GA.II1Il11l111II11IIl(
               new lllllIIII1l1111IllI(var1, () -> GB.II1Il11l111II11IIl(GB.l11I11l111l11ll1II1l11Illl1I11(), var1), GB.l11I11l111l11ll1II1l11Illl1I11()),
               1,
               this
            );
         } else if (this.IlI1Ill1llIIIIl11Illll1lll1111.isSelected()) {
            GA.II1Il11l111II11IIl(new lllllIIII1l1111IllI(var1, () -> GB.II1Il11l111II11IIl(GB.Il1lIll11I1I(), var1), GB.Il1lIll11I1I()), 1, this);
         } else if (this.lI111llllII.isSelected()) {
            GA.II1Il11l111II11IIl(
               new lllllIIII1l1111IllI(var1, () -> GB.II1Il11l111II11IIl(GB.ll1IlI1l1lIlIlI111lII(), var1), GB.ll1IlI1l1lIlIlI111lII()), 1, this
            );
         } else {
            if (var3 && this.lI1IIIIlI.isSelected() || this.I1lI1IlII11llllIlI1I11l1.isSelected() || this.llllIII1IIl1III11111ll111IlI.isSelected()) {
               Rotation var4 = var1;
               if (!var3
                  && var2
                  && this.akbExploit.isEnabled()
                  && (this.I1lI1IlII11llllIlI1I11l1.isSelected() || this.llllIII1IIl1III11111ll111IlI.isSelected())
                  && this.l1IIl11lI(var1)) {
                  var4 = new Rotation(var1.I1lIlI1lI11I1lIIII() + 179.0F, var1.lIl11l1I1lllI1I1l());
               }

               Rotation var5 = var4;
               GA.II1Il11l111II11IIl(
                  new lllllIIII1l1111IllI(var5, () -> GB.II1Il11l111II11IIl(GB.IIIl11IIII11llIIl111l(), var5), GB.IIIl11IIII11llIIl111l()), var3 ? 3 : 3, this
               );
            }
         }
      }
   }

   public boolean lIll111l111I1l11() {
      return !this.Il1lIlllII1I1ll1lI11lI11ll.isSelected() && !I1I1lIllIllll11.II11l111l1IllII();
   }

   private Box llI1ll1ll1IIl11Il1llI1() {
      return GC.player != null
            && GC.world != null
            && this.IllIlllII1II1111Ill1l1I != null
            && !IllIlII1l1IIII11lllll1III1.CloudManager(this.IllIlllII1II1111Ill1l1I)
            && (!GC.player.isUsingItem() || this.Illll1lll11ll1.isEnabled())
            && (this.lI1llll1() || GC.player.canSee(this.IllIlllII1II1111Ill1l1I))
         ? this.lll11Il11IlI1l1I1()
         : null;
   }

   @EventTarget
   public void II1Il11l111II11IIl(ll1I1II1Il var1) {
      if (__avt == 23070) {
         if (var1.lII111IlIl1l1l() instanceof ClientPlayerEntity) {
            this.IllIlllII1II1111Ill1l1I = null;
            this.Il1I1IlIl1l11I11IIIII1IIl = null;
            this.l11IIl1Il1l1llIIlIIl11I = false;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private Box lll11Il11IlI1l1I1() {
      return this.IllIlllII1II1111Ill1l1I instanceof PlayerEntity var1
         ? SimulatedPlayerInput.l1I1IlllIlI(var1, 1).zv
         : this.IllIlllII1II1111Ill1l1I.getBoundingBox();
   }

   public int[] l1lll1lllI1I11(int var1) {
      Box var2 = this.llI1ll1ll1IIl11Il1llI1();
      if (var2 == null) {
         return null;
      }

      SimulatedPlayerInput var3 = SimulatedPlayerInput.II1Il11l111II11IIl(
         SimulatedPlayerInput.II1Il11l111II11IIl.lIIl11l111lIIl1ll(GC.player.input.playerInput)
      );
      int var4 = MathHelper.clamp(var1, 1, 20);
      int var5 = -1;

      for (int var6 = 1; var6 <= var4; var6++) {
         var3.tick();
         if (this.II1Il11l111II11IIl(var3, var2, true)) {
            if (var5 < 0) {
               var5 = var6;
            }
         } else if (var5 >= 0) {
            return new int[]{var5, var6 - 1};
         }
      }

      return var5 < 0 ? null : new int[]{var5, var4};
   }

   public boolean l1I1IlllIlI(Box var1, Vec3d var2) {
      Vec3d var3 = new Vec3d(
         MathHelper.clamp(var2.x, var1.minX, var1.maxX), MathHelper.clamp(var2.y, var1.minY, var1.maxY), MathHelper.clamp(var2.z, var1.minZ, var1.maxZ)
      );
      return var3.isInRange(var2, this.IIII1II1IIII11II1());
   }

   private int II1Il11l111II11IIl(int var1, SimulatedPlayerInput var2) {
      int var3 = this.I1IIIIII1llII;

      for (int var4 = 1; var4 <= var1; var4++) {
         SimulatedPlayerInput var5 = var4 == var1 ? var2 : SimulatedPlayerInput.HandRotationConfig(var4);
         var3 = II1Il11l111II11IIl(var5.IIIlIIllI1I1lI111I11lIl1lIIl, var5.IllIII1I1llll1lll) ? var3 + 1 : 0;
      }

      return var3;
   }

   public boolean lI1l1I1I1IlIllI() {
      return this.II11ll1lIlIl.isSelected()
         ? this.II1I11lIl1l()
         : !this.llIIl1lI1lIl1III111I1lIlIl()
            || I1I1lIllIllll11.l1I1111ll11lI1lllI1()
               && (!GC.player.lastSprinting || this.Il1lIlllII1I1ll1lI11lI11ll.isSelected() || this.IIll1l1111III1.isSelected());
   }

   public boolean II1IlII11I1() {
      return this.tpsSynch.isEnabled();
   }

   public boolean II1Il11l111II11IIl(BlockHitResult var1) {
      if (var1 != null && this.wallbypass.isEnabled()) {
         BlockState var2 = GC.world.getBlockState(var1.getBlockPos());
         return !(var2.getBlock() instanceof StairsBlock)
            && var2.getBlock() != Blocks.KELP
            && var2.getBlock() != Blocks.KELP_PLANT
            && var2.getBlock() != Blocks.TALL_SEAGRASS
            && var2.getBlock() != Blocks.TALL_GRASS
            && !(var2.getBlock() instanceof GrassBlock)
            && !(var2.getBlock() instanceof TrapdoorBlock)
            && var2.getBlock() != Blocks.COBWEB
            && !(var2.getBlock() instanceof DoorBlock);
      } else {
         return true;
      }
   }

   public Rotation I1I1llllIIIl1() {
      Vec3d var1 = GC.player.getCameraPosVec(1.0F);
      if (this.IllIlllII1II1111Ill1l1I instanceof PlayerEntity var2) {
         Box var6 = Backtrack.I1l1ll1IllllI.isEnabled() && Backtrack.I1l1ll1IllllI.IllIll1II1IIll1l1IlII1() != null
            ? this.IllIlllII1II1111Ill1l1I.dimensions.getBoxAt(Backtrack.I1l1ll1IllllI.IllIll1II1IIll1l1IlII1())
            : SimulatedPlayerInput.l1I1IlllIlI(var2, 1).zv;
         Rotation var4 = I1I111ll.IIIl1llll1lIIlI1lIlII1l1lI1III(
            this.II1Il11l111II11IIl(var6, 0.5F)
               .subtract(SimulatedPlayerInput.HandRotationConfig(1).lIl11lIIIlI1lI1llll.add(0.0, GC.player.getEyeHeight(GC.player.getPose()), 0.0))
         );
         if (this.l1IIl11lI(var4) || !this.l11I11Il111111lIl11l1I1lIIlIl) {
            return var4;
         }
      }

      Vec3d var5 = this.IIlI1llI11I1lIIl1lI
         .II1Il11l111II11IIl(var1, this.II1111IIIIl1IlIll111l1(), this.IIII1II1IIII11II1(), new Vec3d(0.0, 0.0, 0.0), this.lI1llll1());
      return I1I111ll.IIIl1llll1lIIlI1lIlII1l1lI1III(var5.subtract(var1));
   }

   public int I11ll1111lIl11I(int var1) {
      if (GC.player != null && !GC.player.isOnGround() && !(GC.player.fallDistance <= 0.0)) {
         Box var2 = this.llI1ll1ll1IIl11Il1llI1();
         if (var2 == null) {
            return -1;
         }

         SimulatedPlayerInput var3 = SimulatedPlayerInput.II1Il11l111II11IIl(
            SimulatedPlayerInput.II1Il11l111II11IIl.lIIl11l111lIIl1ll(GC.player.input.playerInput)
         );
         int var4 = 0;
         int var5 = MathHelper.clamp(var1, 1, 20);

         for (int var6 = 1; var6 <= var5; var4 = var6++) {
            var3.tick();
            if (!this.II1Il11l111II11IIl(var3, var2, true)) {
               break;
            }
         }

         return var4 > 0 ? var4 : -1;
      } else {
         return -1;
      }
   }

   public double lIl1IIlI1111IlIIlIIl1l1() {
      return this.I111I1ll11lll1IIl11Il1.isSelected() ? 1.0 : this.TestNerv.IlIIl1IIl1IlI1IIl1Il1() / 100.0;
   }

   public Box II1111IIIIl1IlIll111l1() {
      return this.IllIlllII1II1111Ill1l1I instanceof PlayerEntity var1
         ? this.IllIlllII1II1111Ill1l1I.getBoundingBox()
         : this.IllIlllII1II1111Ill1l1I.getBoundingBox();
   }

   @EventTarget
   public void onMovementPacket(MovementPacketEvent var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }
   }

   @EventTarget
   public void l1I1IlllIlI(IIIII1111111I11l1l1I1l1I1lI1l var1) {
      this.III11I1I1I1IIllII1I = false;
      this.l11IIl1Il1l1llIIlIIl11I = false;
      if (GC.player.isDead()) {
         this.IllIlllII1II1111Ill1l1I = null;
         this.I1IIIIII1llII = 0;
         GB.llI1lIl111l1I1l1().l11llI111I1Il();
      } else {
         this.lII1l1l1lIlIl1I1III11lI11();
         this.IllIlllII1II1111Ill1l1I = this.IIl11Ill();
         if (this.IllIlllII1II1111Ill1l1I != null) {
            if (GC.world.getEntityById(this.IllIlllII1II1111Ill1l1I.getId()) instanceof LivingEntity var2) {
               this.IllIlllII1II1111Ill1l1I = var2;
            } else {
               this.IllIlllII1II1111Ill1l1I = null;
            }

            this.Il1I1IlIl1l11I11IIIII1IIl = this.IllIlllII1II1111Ill1l1I;
         }

         this.I11l1I1I1ll1llII1l1l11lI = false;
         this.l11I11Il111111lIl11l1I1lIIlIl = false;
         if (this.IllIlllII1II1111Ill1l1I == null) {
            GB.llI1lIl111l1I1l1().l11llI111I1Il();
         } else {
            this.I11l1I1I1ll1llII1l1l11lI = this.l1l1Il11I1IIIIll111II();
            this.l11I11Il111111lIl11l1I1lIIlIl = this.l1lI1Il1l11I1Il111l1llIIIl1I1();
            Rotation var5 = this.I1I1llllIIIl1();
            int var6 = l1lII1IllIII.II1Il11l111II11IIl(var0 -> GC.player.getInventory().getStack(var0).getItem() instanceof AxeItem);
            boolean var4 = this.II1lIllllII1IllIlII1.isEnabled()
               && this.IllIl11l1lll1111Il1111Il1ll1lI.IIIIlIllI1111I1lIl(300L)
               && org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1I1IIl111Il1l1l().lllIllllI()
               && var6 != -1
               && IllIlII1l1IIII11lllll1III1.CloudManager(this.IllIlllII1II1111Ill1l1I);
            if (var4 && GC.player.getMainHandStack().getItem() instanceof AxeItem && this.IIlIlIll1I1I1l1I()) {
               if (this.IlII1IIIII1ll111lIlll11I1ll.isEnabled() && GC.player.isUsingItem() && GC.player.getActiveItem().getItem() instanceof ShieldItem) {
                  GC.interactionManager.stopUsingItem(GC.player);
                  this.III11I1I1I1IIllII1I = true;
               }

               this.IlIl1lIl1lllIl1lIl1111lI1lI111();
               I1I1lIllIllll11.l1lll11l1l(this.IllIlllII1II1111Ill1l1I);
               this.IllIl11l1lll1111Il1111Il1ll1lI.reset();
               this.I11l1I1I1ll1llII1l1l11lI = false;
               this.l11I11Il111111lIl11l1I1lIIlIl = false;
            }

            this.II1Il11l111II11IIl(var5, this.I11l1I1I1ll1llII1l1l11lI || var4, this.l11I11Il111111lIl11l1I1lIIlIl || var4);
            if (var4) {
               if (!(GC.player.getMainHandStack().getItem() instanceof AxeItem)) {
                  if (this.I1IlII11II1 == -1) {
                     this.I1IlII11II1 = GC.player.getInventory().getSelectedSlot();
                  }

                  GC.player.getInventory().setSelectedSlot(var6);
               }
            } else if (this.I1IlII11II1 != -1
               && this.II1lIllllII1IllIlII1.isEnabled()
               && !IllIlII1l1IIII11lllll1III1.CloudManager(this.IllIlllII1II1111Ill1l1I)) {
               GC.player.getInventory().setSelectedSlot(this.I1IlII11II1);
               this.I1IlII11II1 = -1;
            }

            if (this.I11l1I1I1ll1llII1l1l11lI
               && this.IlII1IIIII1ll111lIlll11I1ll.isEnabled()
               && GC.player.isUsingItem()
               && GC.player.getActiveItem().getItem() instanceof ShieldItem) {
               GC.interactionManager.stopUsingItem(GC.player);
               this.III11I1I1I1IIllII1I = true;
            }
         }
      }
   }

   public boolean l1111IlIlIII1ll1I(int var1) {
      return var1 == 5
         ? this.II11llI11II11lIIlI1lIII1.isSelected()
         : (
            var1 == 4
               ? this.lI1l1l1111l1I1I1II1IIlll()
               : (
                  var1 == 3
                     ? this.IIlIll1lII1l1IlIII111IIllI1I.isSelected()
                     : (var1 == 2 ? this.l1IIlI111Il1lIlllIll1.isSelected() : this.IlI1Ill1llIIIIl11Illll1lll1111.isSelected())
               )
         );
   }

   public Box l11IIIl1ll1II1I1I() {
      return null;
   }

   private boolean I111l11l1lIlll1lI111llIIl111II() {
      return WallBypass.IIl1l1lI1I11llIlIl11.ModeSetting();
   }

   private boolean II1Il11l111II11IIl(SimulatedPlayerInput var1, Box var2, boolean var3) {
      if (!var3 || !var1.IIIlIIllI1I1lI111I11lIl1lIIl && !(var1.IllIII1I1llll1lll <= 0.0F)) {
         if (!this.llIIl1lI1lIl1III111I1lIlIl() || I1I1lIllIllll11.l1I1IlllIlI(var1) && !var1.IIIlIIllI1I1lI111I11lIl1lIIl) {
            Vec3d var4 = var1.lIl11lIIIlI1lI1llll.add(0.0, GC.player.getEyeHeight(GC.player.getPose()), 0.0);
            return this.l1I1IlllIlI(var2, var4);
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private float IIII1II1IIII11II1() {
      return this.I111l11l1lIlll1lI111llIIl111II() ? WallBypass.IIl1l1lI1I11llIlIl11.IIII1II1IIII11II1() : this.distance.IlIIl1IIl1IlI1IIl1Il1();
   }

   private void lII1l1l1lIlIl1I1III11lI11() {
      if (!II1Il11l111II11IIl(GC.player.isOnGround(), GC.player.fallDistance)) {
         if (this.I1IIIIII1llII > 0) {
            double var1 = Math.random();
            this.lI1llll11I11I1I1I11I1 = var1 < 0.2 ? 1 : (var1 < 0.5 ? 3 : 2);
         }

         this.I1IIIIII1llII = 0;
      } else {
         this.I1IIIIII1llII++;
      }
   }

   public LivingEntity l1IlI11ll1l11II11() {
      return this.isEnabled() ? this.IllIlllII1II1111Ill1l1I : null;
   }

   private boolean l1lI1Il1l11I1Il111l1llIIIl1I1() {
      if (this.I1I1I11Il1 > 0) {
         this.I1I1I11Il1--;
         return false;
      } else if (IllIlII1l1IIII11lllll1III1.CloudManager(this.IllIlllII1II1111Ill1l1I)) {
         return false;
      } else if (GC.player.isUsingItem() && !this.Illll1lll11ll1.isEnabled()) {
         return false;
      } else if (CrystalAura.lllI1ll1IlI1l1111IlIlII.Animation(this.IllIlllII1II1111Ill1l1I)) {
         return false;
      } else {
         AutoMace.II1Il11l111II11IIl var1 = AutoMace.Il1llIlI1l11IlIlII1lIIl.IIIlll111l111(this.IllIlllII1II1111Ill1l1I);
         if (var1 == AutoMace.II1Il11l111II11IIl.lIl1I1111IIl1ll1I1Ill111lI) {
            return true;
         } else if (var1 == AutoMace.II1Il11l111II11IIl.IlI1II1lIIl1Il11IlIlIII1ll) {
            return false;
         } else {
            return !this.lI1l1I1I1IlIllI() ? false : this.l1I1IlllIlI(0.0F, !this.llIIl1lI1lIl1III111I1lIlIl() || this.I11l1I1I1ll1llII1l1l11lI);
         }
      }
   }

   public boolean IlI1I1l1llI1I() {
      if (GC.player == null || GC.world == null || this.IllIlllII1II1111Ill1l1I == null || this.I1I1I11Il1 > 0) {
         return false;
      } else if (IllIlII1l1IIII11lllll1III1.CloudManager(this.IllIlllII1II1111Ill1l1I)) {
         return false;
      } else if (GC.player.isUsingItem() && !this.Illll1lll11ll1.isEnabled()) {
         return false;
      } else {
         return !this.lI1l1I1I1IlIllI() ? false : this.IIlIlIll1I1I1l1I();
      }
   }

   private void IIIl1l1lI11llIlllII1l1lIl1lI1() {
      if (this.IllIlllII1II1111Ill1l1I != null) {
         Vec3d var1 = GC.player.getEyePos();
         Vec3d var2 = this.IllIlllII1II1111Ill1l1I.getEyePos();
         Vec3d var3 = var2.subtract(var1);
         double var4 = var3.length();
         if (!(var4 < 0.01)) {
            int var6 = Math.max(1, (int)Math.ceil(var4 * 2.0));
            HashSet var7 = new HashSet();

            for (int var8 = 0; var8 <= var6; var8++) {
               double var9 = (double)var8 / var6;
               BlockPos var11 = BlockPos.ofFloored(var1.x + var3.x * var9, var1.y + var3.y * var9, var1.z + var3.z * var9);
               if (var7.add(var11) && !GC.world.getBlockState(var11).isAir()) {
                  Vec3d var12 = var1.subtract(var11.toCenterPos());
                  double var13 = Math.abs(var12.x);
                  double var15 = Math.abs(var12.y);
                  double var17 = Math.abs(var12.z);
                  Direction var19 = var15 >= var13 && var15 >= var17
                     ? (var12.y > 0.0 ? Direction.UP : Direction.DOWN)
                     : (var13 >= var17 ? (var12.x > 0.0 ? Direction.EAST : Direction.WEST) : (var12.z > 0.0 ? Direction.SOUTH : Direction.NORTH));
                  GC.player.networkHandler.sendPacket(new PlayerActionC2SPacket(Action.START_DESTROY_BLOCK, var11, var19, 0));
                  GC.player.networkHandler.sendPacket(new PlayerActionC2SPacket(Action.STOP_DESTROY_BLOCK, var11, var19, 0));
               }
            }
         }
      }
   }

   private LivingEntity IIl11Ill() {
      float var1 = this.IIII1II1IIII11II1() + this.distanceRotation.IlIIl1IIl1IlI1IIl1Il1();
      LivingEntity var2 = I1l1I1IIIIl111I1Ill1ll1lI111I.II1Il11l111II11IIl(
         this.l1lIIl1IlI1IIII1llIII1l1lI(var1),
         var1,
         this.lI1llll1(),
         ((ListSetting)this.targetSettingWindow.getSettings().get(0)).lI1ll11lll1I1Il1(),
         ((ListSetting)this.targetSettingWindow.getSettings().get(1)).lI1ll11lll1I1Il1(),
         ((BooleanSetting)this.targetSettingWindow.getSettings().get(2)).isEnabled()
      );
      this.Illl11IllllI1IIllllI11I1l1.clear();
      return var2;
   }

   public I1lI1lll1ll11Il lI1III1IIlIl1() {
      return GB.IIIl11IIII11llIIl111l();
   }

   public boolean IIIlI11l111Il1ll1I1l1I1lllll(int var1) {
      SimulatedPlayerInput var2 = SimulatedPlayerInput.HandRotationConfig(var1);
      if (IllIlII1l1IIII11lllll1III1.CloudManager(this.IllIlllII1II1111Ill1l1I)) {
         return false;
      }

      if (CrystalAura.lllI1ll1IlI1l1111IlIlII.Animation(this.IllIlllII1II1111Ill1l1I)) {
         return false;
      }

      if (GC.player.isUsingItem()
         && (!this.IlII1IIIII1ll111lIlll11I1ll.isEnabled() || !(GC.player.getActiveItem().getItem() instanceof ShieldItem))
         && !this.Illll1lll11ll1.isEnabled()) {
         return false;
      }

      if (AutoMace.Il1llIlI1l11IlIlII1lIIl.IIIlll111l111(this.IllIlllII1II1111Ill1l1I) != AutoMace.II1Il11l111II11IIl.lllIII1ll11Illl) {
         return AutoMace.Il1llIlI1l11IlIlII1lIIl.IIIIllI11l() <= var1 + 1;
      }

      if (this.onlyCrit.isEnabled() && !I1I1lIllIllll11.II1Il11l111II11IIl(var2) && (!this.II11ll1lIlIl.isSelected() || this.I1lIII1lII_R1())) {
         boolean var3 = this.smartCrit.isEnabled() && var2.IIIlIIllI1I1lI111I11lIl1lIIl && !GC.options.jumpKey.isPressed();
         if (!I1I1lIllIllll11.l1I1IlllIlI(var2) && !var3) {
            return false;
         }

         if (this.II11ll1lIlIl.isSelected() && !var3 && !this.I111lIIlll1Illll1I() && !this.I1l1llll1llIlIl1II11II(this.II1Il11l111II11IIl(var1, var2), var1)) {
            return false;
         }
      }

      return this.l1I1IlllIlI(1 + var1, !this.llIIl1lI1lIl1III111I1lIlIl());
   }

   @Generated
   public boolean l1111lll1l1IlI111() {
      return this.I11l1I1I1ll1llII1l1l11lI;
   }

   public Vec3d II1Il11l111II11IIl(Box var1, float var2) {
      return new Vec3d(MathHelper.lerp(0.5, var1.minX, var1.maxX), MathHelper.lerp(var2, var1.minY, var1.maxY), MathHelper.lerp(0.5, var1.minZ, var1.maxZ));
   }

   private boolean lI1l1l1111l1I1I1II1IIlll() {
      return this.Il1ll111Il1ll.isSelected() || this.llll1l11IIllII1.isSelected() || this.II11ll1lIlIl.isSelected() || this.I111I1ll11lll1IIl11Il1.isSelected();
   }

   private boolean I111lIIlll1Illll1I() {
      return Criticals.lI1Il1llIIlI1l1l1I11Ill11IIl1I.isEnabled() && Criticals.lI1Il1llIIlI1l1l1I11Ill11IIl1I.lI11I111IIlII11I1ll11l();
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (var1.Ill1ll1I11l1lllIIl()) {
         Packet var2 = var1.lII11l1II11lllI111I1l1I1l1();
         if (var2 instanceof PlayerPositionLookS2CPacket) {
            this.I1I1I11Il1 = 3;
         }
      }
   }

   public List I111l11l1lIlll1lI111llIIl111II(LivingEntity var1) {
      return null;
   }

   private boolean l1l1Il11I1IIIIll111II() {
      return this.IIIlI11l111Il1ll1I1l1I1lllll(1);
   }

   public Vec3d IIll1llIllIl1() {
      return GC.player.getCameraPosVec(1.0F);
   }

   private boolean I1l1llll1llIlIl1II11II(int var1, int var2) {
      return var1 < 1 ? false : var1 >= this.lI1llll11I11I1I1I11I1 || SimulatedPlayerInput.HandRotationConfig(var2 + 1).IIIlIIllI1I1lI111I11lIl1lIIl;
   }

   @Override
   public void onDisable() {
      if (this.I1IlII11II1 != -1 && GC.player != null) {
         GC.player.getInventory().setSelectedSlot(this.I1IlII11II1);
      }

      this.I1IlII11II1 = -1;
      this.l11IIl1Il1l1llIIlIIl11I = false;
      this.IllIlllII1II1111Ill1l1I = null;
      super.onDisable();
   }

   public boolean l1I1IIl111Il1l1l(LivingEntity var1) {
      return I1l1I1IIIIl111I1Ill1ll1lI111I.II1Il11l111II11IIl(((ListSetting)this.targetSettingWindow.getSettings().get(0)).lI1ll11lll1I1Il1(), var1);
   }

   public double llll11l11l11IlIl1III() {
      if (GC.player == null) {
         return 0.0;
      }

      double var1 = GC.player.getAttributeValue(EntityAttributes.ATTACK_SPEED);
      if (!Double.isFinite(var1) || var1 <= 0.0) {
         var1 = 4.0;
      }

      double var3 = 20.0 / var1;
      double var5;
      double var7;
      if (this.cooldownMode.lI1IlIl1I11II111l11l(1)) {
         var5 = 0.5;
         var7 = Math.nextUp(0.9F);
      } else {
         var5 = this.IllIIl1lIIIl1Il.isSelected() ? this.timeCooldown.IlIIl1IIl1IlI1IIl1Il1() : 1.0;
         var7 = this.IllIIl1lIIIl1Il.isSelected() ? this.attackCooldown.IlIIl1IIl1IlI1IIl1Il1() : 1.0;
      }

      return Math.max(0.0, var3 * var7 - var5);
   }

   private boolean I1lIII1lII_R1() {
      return !GC.player.hasStatusEffect(StatusEffects.LEVITATION)
         && !GC.player.hasStatusEffect(StatusEffects.BLINDNESS)
         && !GC.player.isTouchingWater()
         && !GC.player.isInLava()
         && !GC.player.getAbilities().flying
         && !GC.player.isGliding()
         && !GC.player.isClimbing()
         && !GC.player.hasVehicle()
         && !I1I1lIllIllll11.II11l111l1IllII();
   }

   private static boolean II1Il11l111II11IIl(boolean var0, double var1) {
      return !var0 && var1 > 0.0;
   }

   private boolean lI1llll1() {
      return this.llIlII111l11Il11lI.isEnabled() || this.I111l11l1lIlll1lI111llIIl111II();
   }

   @Generated
   public LivingEntity IlIIl11I1lllI1I1lI() {
      return this.Il1I1IlIl1l11I11IIIII1IIl;
   }

   public void l1lll11l1l(PlayerInputEvent var1) {
      if (this.lIll111l111I1l11()) {
         boolean var2 = GC.options.sprintKey.isPressed();
         boolean var3 = GC.options.forwardKey.isPressed();
         if (this.III1II1l1lIII1l.isSelected()) {
            if (!GC.player.isOnGround() && (!(GC.player.fallDistance > 0.0) || this.l1I1IlllIlI(0.0F, false))) {
               var2 = false;
               if (GC.player.isSprinting()) {
                  var3 = false;
               }
            }
         } else if (!this.l11IIl1Il1l1llIIlIIl11I && !GC.player.isOnGround() && this.l1l1Il11I1IIIIll111II()) {
            if (this.I1I1IlllIlI1llllIIlII.isSelected()) {
               var2 = false;
               if (GC.player.isSprinting()) {
                  var3 = false;
               }
            }

            if (this.III1ll1lI1l11.isSelected()) {
               if (GC.player.isSprinting()) {
                  GC.player.setSprinting(false);
               }

               var2 = false;
            }
         }

         if (!var2) {
            GC.options.sprintKey.setPressed(false);
            var1.l1lll11l1l(false);
         }

         if (!var3) {
            var1.IllI1l1l1(false);
         }
      }
   }

   private void CloudPresence(boolean var1) {
      boolean var2 = this.ll1lllI111.isSelected();
      I1I1lI111lII1 var3 = GB.llI1lIl111l1I1l1();
      I1I1lI111lII1.II1Il11l111II11IIl var4;
      if (var2) {
         var4 = var3.II1Il11l111II11IIl(
            new Rotation(GC.player.getYaw(), GC.player.getPitch(), true),
            GA.I1IIIII1IIlIIllIlI1I1l1l1lIII(),
            this.IIll1llIllIl1(),
            this.II1111IIIIl1IlIll111l1(),
            this.legitMaxAngle.IlIIl1IIl1IlI1IIl1Il1(),
            this.IllIlllII1II1111Ill1l1I.getId(),
            GC.player.age
         );
      } else {
         var3.l11llI111I1Il();
         var4 = var3.II1Il11l111II11IIl(
            GA.I1IIIII1IIlIIllIlI1I1l1l1lIII(), this.IIll1llIllIl1(), this.II1111IIIIl1IlIll111l1(), this.legitMaxAngle.IlIIl1IIl1IlI1IIl1Il1(), false
         );
      }

      if (var4.llllll1I1II1ll11I11l1l()) {
         if (this.l11I1l1I111I.isSelected()) {
            if (!var1) {
               return;
            }
         } else if (!this.IIIllIll1IlII1ll1Ill.isSelected() && !var2) {
            return;
         }

         if (var2 || var4.l1I1lIIIl1l1IlIIII11()) {
            int var5 = this.l11I1l1I111I.isSelected() ? 3 : 1;
            GA.II1Il11l111II11IIl(new lllllIIII1l1111IllI(var4.rotation(), var4::rotation, GB.IIIl11IIII11llIIl111l()), var5, this);
         }
      }
   }

   private boolean II1I11lIl1l() {
      if (!this.onlyCrit.isEnabled()) {
         return true;
      } else if (!this.I1lIII1lII_R1()) {
         return true;
      } else if (this.III11Il1l1l()) {
         return true;
      } else if (GC.player.lastSprinting && !this.Il1lIlllII1I1ll1lI11lI11ll.isSelected() && !this.IIll1l1111III1.isSelected()) {
         return false;
      } else {
         return this.I111lIIlll1Illll1I() ? true : this.I1l1llll1llIlIl1II11II(this.I1IIIIII1llII, 0);
      }
   }

   private void IlIl1lIl1lllIl1lIl1111lI1lI111() {
      if (this.IllIlllII1II1111Ill1l1I != null
         && this.llIlII111l11Il11lI.isEnabled()
         && this.wallBypassMode.lIl11IlII1Ill111llIll("module.aura.wallBypassMode.realyworld")
         && !GC.player.canSee(this.IllIlllII1II1111Ill1l1I)) {
         this.IIIl1l1lI11llIlllII1l1lIl1lI1();
      }
   }

   public boolean l1I1IlllIlI(Rotation var1, Vec3d var2, Box var3) {
      return this.I111l11l1lIlll1lI111llIIl111II()
         ? this.l1I1IlllIlI(var3, var2)
         : lIIII11lIIl1.II1Il11l111II11IIl(var1, var2, var3, this.IIII1II1IIII11II1(), !this.lI1llll1());
   }

   @EventTarget(0)
   public void II1Il11l111II11IIl(l1IlI1lll var1) {
      if (this.l11IIl1Il1l1llIIlIIl11I || this.III11I1I1I1IIllII1I) {
         var1.cancel();
      }
   }

   private Aura() {
   }

   @Generated
   public boolean IlllI111lllIII1Il1IllIll1Ill() {
      return this.l11I11Il111111lIl11l1I1lIIlIl;
   }

   public boolean II11IlllIl1l() {
      return lIIII11lIIl1.II1Il11l111II11IIl(
         Gy.PotionItemFilter().I1IIIII1IIlIIllIlI1I1l1l1lIII(),
         SimulatedPlayerInput.HandRotationConfig(1).lIl11lIIIlI1lI1llll.add(0.0, GC.player.getEyeHeight(GC.player.getPose()), 0.0),
         this.lll11Il11IlI1l1I1(),
         6.0,
         false
      );
   }

   private List<Entity> l1lIIl1IlI1IIII1llIII1l1lI(float var1) {
      this.Illl11IllllI1IIllllI11I1l1.clear();
      Vec3d var2 = GC.player.getEyePos();
      double var3 = (var1 + 0.01) * (var1 + 0.01);

      for (Entity var6 : GC.world.getEntities()) {
         if (var6 instanceof LivingEntity && var6.getBoundingBox().squaredMagnitude(var2) <= var3) {
            this.Illl11IllllI1IIllllI11I1l1.add(var6);
         }
      }

      return this.Illl11IllllI1IIllllI11I1l1;
   }

   public static class II1Il11l111II11IIl {
      private double I1IIl1l1I;
      private double I11IlIIlI11l111lIIlIl1lIl;
      private double lIlIlI1l11lI1ll1lIll1I;
      private int ticks;
      private static final int __avt = 23070;

      public double l1lll1IIIIII1l() {
         if (__avt == 23070) {
            return this.I1IIl1l1I;
         } else {
            throw new IllegalStateException();
         }
      }

      public double lIlIlIll1I1l1III11IllI111l1IlI() {
         return this.lIlIlI1l11lI1ll1lIll1I;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public II1Il11l111II11IIl(double var1, double var3, double var5) {
         this.I1IIl1l1I = var1;
         this.I11IlIIlI11l111lIIlIl1lIl = var3;
         this.lIlIlI1l11lI1ll1lIll1I = var5;
      }

      public boolean I1ll111Ill1II1IllIIl1I() {
         if (__avt == 23070) {
            return this.ticks++ > 2;
         } else {
            throw new IllegalStateException();
         }
      }

      public double I1IllI1II1l11lI1IlIII1() {
         return this.I11IlIIlI11l111lIIlIl1lIl;
      }
   }
}
