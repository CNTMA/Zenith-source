package org.zenith.client.modules.impl.combat;

import com.darkmagician6.eventapi.EventTarget;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.zenith.I111lIlIIll1III1IIII1;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.I1I111ll;
import org.zenith.ModuleInfo;
import org.zenith.I1l1I1IIIIl111I1Ill1ll1lI111I;
import org.zenith.ModuleCategory;
import org.zenith.ButtonSetting;
import org.zenith.Rotation;
import org.zenith.ListSetting;
import org.zenith.GroupSetting;
import org.zenith.NumberSetting;
import org.zenith.Module;
import org.zenith.BooleanSetting;
import org.zenith.lIIIlI1III1;
import org.zenith.lIll1Il1lll111l11l1I1llllI;
import org.zenith.PlayerInputEvent;
import org.zenith.ll1ll1l11l1lllIIIIl1;
import org.zenith.ModeSetting;
import org.zenith.lllll1l1IlIIIIIIIlIlII11;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "AimAssist", description = "module.aimassist.description", category = ModuleCategory.COMBAT)
@Allow2Generation(level = GenerationLevel.FAST)
public class AimAssist extends Module {
   public static final AimAssist Ill1II11IIlI1I1I1l = new AimAssist();
   private final GroupSetting targetSettingWindow = new GroupSetting(
      "module.aimAssist.targetSettingWindow",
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
      new BooleanSetting("module.aura.safeTarget", "module.aura.safeTarget.desc", false)
   );
   private final NumberSetting distance = new NumberSetting("module.aimAssist.distance", 4.0F, 0.5F, 6.0F, 0.1F);
   private final ModeSetting Il1IIlIlIIIl1l1llI = new ModeSetting(
      "module.aimAssist.mode",
      "module.aimAssist.mode.desc",
      "module.aimAssist.mode.multiply",
      "module.aimAssist.mode.silent",
      "module.aimAssist.mode.silentStrong",
      "module.aimAssist.mode.replay"
   );
   private final BooleanSetting replayLearn = new BooleanSetting(
      "module.aimAssist.replayLearn", "module.aimAssist.replayLearn.desc", true, this::l1Il11ll111I1IIl1Il1lll1l
   );
   private final NumberSetting replayFov = new NumberSetting(
      "module.aimAssist.replayFov", 60.0F, 5.0F, 180.0F, 5.0F, "module.aimAssist.replayFov.desc", "°", this::l1Il11ll111I1IIl1Il1lll1l
   );
   private final NumberSetting replayIdle = new NumberSetting(
      "module.aimAssist.replayIdle", 2.0F, 1.0F, 10.0F, 1.0F, "module.aimAssist.replayIdle.desc", "t", this::l1Il11ll111I1IIl1Il1lll1l
   );
   private final BooleanSetting replayPitch = new BooleanSetting(
      "module.aimAssist.replayPitch", "module.aimAssist.replayPitch.desc", false, this::l1Il11ll111I1IIl1Il1lll1l
   );
   private final ButtonSetting replayClear = new ButtonSetting(
      "module.aimAssist.replayClear", "t", "module.aimAssist.replayClear.desc", () -> {
         lIll1Il1lll111l11l1I1llllI.Ill11II1IlIl1lIIlI1IlIIl.clear();
         I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III(org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate("module.aimAssist.replayCleared"));
      }
   );
   private final BooleanSetting neuroDebug = new BooleanSetting(
      "module.aimAssist.neuroDebug", false, () -> org.zenith.II1Il11l111II11IIl.II1Il11l111II11IIl() && !this.l1I1111Il1lllI1111lIIl()
   );
   private int lI1lI1I11Il1111Il1l11lIl = Integer.MIN_VALUE;
   private int II11I1I1I11III11Ill1I111llll;
   private final BooleanSetting changeX = new BooleanSetting("module.aimAssist.changeX", true, this::l1I1111Il1lllI1111lIIl);
   private final NumberSetting accelerationX = new NumberSetting(
      "module.aimAssist.accelerationX", 1.75F, 0.1F, 2.5F, 0.05F, () -> this.l1I1111Il1lllI1111lIIl() && this.changeX.isEnabled()
   );
   private final NumberSetting decelerationX = new NumberSetting(
      "module.aimAssist.decelerationX", 0.4F, 0.1F, 1.0F, 0.05F, () -> this.l1I1111Il1lllI1111lIIl() && this.changeX.isEnabled()
   );
   private final NumberSetting diffRangeX = new NumberSetting(
      "module.aimAssist.diffRangeX", 20.0F, 0.0F, 100.0F, 5.0F, () -> this.l1I1111Il1lllI1111lIIl() && this.changeX.isEnabled()
   );
   private final BooleanSetting changeY = new BooleanSetting("module.aimAssist.changeY", false, this::l1I1111Il1lllI1111lIIl);
   private final NumberSetting accelerationY = new NumberSetting(
      "module.aimAssist.accelerationY", 1.25F, 0.1F, 2.5F, 0.05F, () -> this.l1I1111Il1lllI1111lIIl() && this.changeY.isEnabled()
   );
   private final NumberSetting decelerationY = new NumberSetting(
      "module.aimAssist.decelerationY", 0.75F, 0.1F, 1.0F, 0.05F, () -> this.l1I1111Il1lllI1111lIIl() && this.changeY.isEnabled()
   );
   private final NumberSetting diffRangeY = new NumberSetting(
      "module.aimAssist.diffRangeY", 20.0F, 0.0F, 100.0F, 5.0F, () -> this.l1I1111Il1lllI1111lIIl() && this.changeY.isEnabled()
   );
   private final ModeSetting correction = new ModeSetting("module.aura.correction", "module.aura.correction.desc");
   private final ModeSetting.II1Il11l111II11IIl l1lIIl111l = new ModeSetting.II1Il11l111II11IIl(
         this.correction, "module.aura.correctionFocus"
      )
      .IIllI1lIlI11II1IllI();
   private final ModeSetting.II1Il11l111II11IIl lIllI1llllIIllIIIl1 = new ModeSetting.II1Il11l111II11IIl(
      this.correction, "module.aura.correctionNone"
   );
   private LivingEntity IllIlllII1II1111Ill1l1I;
   private final List<Entity> l11lI11Il1Ill1lll1l = new ArrayList<>();
   private static final int __avt = __aetherealVaultGate();

   private List<Entity> l1lIIl1IlI1IIII1llIII1l1lI(float var1) {
      this.l11lI11Il1Ill1lll1l.clear();
      Vec3d var2 = GC.player.getEyePos();
      double var3 = (var1 + 0.01) * (var1 + 0.01);

      for (Entity var6 : GC.world.getEntities()) {
         if (var6 instanceof LivingEntity && var6.getBoundingBox().squaredMagnitude(var2) <= var3) {
            this.l11lI11Il1Ill1lll1l.add(var6);
         }
      }

      return this.l11lI11Il1Ill1lll1l;
   }

   private boolean l1Il11ll111I1IIl1Il1lll1l() {
      if (__avt == 23070) {
         return this.Il1IIlIlIIIl1l1llI.lIl11IlII1Ill111llIll("module.aimAssist.mode.replay");
      } else {
         throw new IllegalStateException();
      }
   }

   @EventTarget
   private void l1I1IlllIlI(PlayerInputEvent var1) {
      if (!this.lIllI1llllIIllIIIl1.isSelected() && this.IllIlllII1II1111Ill1l1I != null) {
         Rotation var2 = I1I111ll.IIIl1llll1lIIlI1lIlII1l1lI1III(
            this.IllIlllII1II1111Ill1l1I.getBoundingBox().getCenter().subtract(GC.player.getBoundingBox().getCenter())
         );
         ll1ll1l11l1lllIIIIl1.II1Il11l111II11IIl(var1, GA.I1IIIII1IIlIIllIlI1I1l1l1lIII().I1lIlI1lI11I1lIIII(), var2.I1lIlI1lI11I1lIIII());
      }
   }

   private double II1Il11l111II11IIl(double var1, float var3, float var4, float var5) {
      boolean var6 = Math.signum(var1) == Math.signum(var3);
      float var7 = var6 ? var4 : var5;
      return var1 * var7;
   }

   @EventTarget
   public void II1Il11l111II11IIl(lllll1l1IlIIIIIIIlIlII11 var1) {
      if (GC.player != null && GC.world != null) {
         this.IllIlllII1II1111Ill1l1I = this.IIl11Ill();
         if (!RotationRecorder.l1llI1IllIlI.isEnabled()) {
            if (this.l1Il11ll111I1IIl1Il1lll1l()) {
               lIll1Il1lll111l11l1I1llllI.Ill11II1IlIl1lIIlI1IlIIl
                  .II1Il11l111II11IIl(
                     var1,
                     this.IllIlllII1II1111Ill1l1I,
                     this.replayLearn.isEnabled(),
                     this.replayFov.IlIIl1IIl1IlI1IIl1Il1(),
                     this.replayPitch.isEnabled(),
                     this.replayIdle.IlIIl1IIl1IlI1IIl1Il1() * 50.0
                  );
               if (org.zenith.II1Il11l111II11IIl.II1Il11l111II11IIl()
                  && this.neuroDebug.isEnabled()
                  && GC.player.age != this.lI1lI1I11Il1111Il1l11lIl) {
                  this.lI1lI1I11Il1111Il1l11lIl = GC.player.age;
                  if (++this.II11I1I1I11III11Ill1I111llll >= 20) {
                     this.II11I1I1I11III11Ill1I111llll = 0;
                     I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III(lIll1Il1lll111l11l1I1llllI.Ill11II1IlIl1lIIlI1IlIIl.lIlII1lIlIllI1lIIl1IIIIll1l());
                  }
               }
            } else {
               lIll1Il1lll111l11l1I1llllI.Ill11II1IlIl1lIIlI1IlIIl.reset();
               if (this.lIl11ll11IlI1lIlIIlllIlIll1lI() == null) {
                  if (this.IllIlllII1II1111Ill1l1I != null) {
                     Rotation var2 = new Rotation(GC.player.getYaw(), GC.player.getPitch());
                     Rotation var3 = I1I111ll.IIIl1llll1lIIlI1lIlII1l1lI1III(
                        this.IllIlllII1II1111Ill1l1I.getBoundingBox().getCenter().subtract(GC.player.getEyePos())
                     );
                     float var4 = MathHelper.wrapDegrees(var3.I1lIlI1lI11I1lIIII() - var2.I1lIlI1lI11I1lIIII());
                     float var5 = MathHelper.wrapDegrees(var3.lIl11l1I1lllI1I1l() - var2.lIl11l1I1lllI1I1l());
                     if (this.changeX.isEnabled() && Math.abs(var4) > this.diffRangeX.IlIIl1IIl1IlI1IIl1Il1()) {
                        var1.l1lll11l1l(
                           this.II1Il11l111II11IIl(
                              var1.lllllIIll1Ill11l1111l1l11(),
                              var4,
                              this.accelerationX.IlIIl1IIl1IlI1IIl1Il1(),
                              Math.abs(var4) < 40.0F ? this.decelerationX.IlIIl1IIl1IlI1IIl1Il1() : 1.0F
                           )
                        );
                     }

                     if (this.changeY.isEnabled() && Math.abs(var5) > this.diffRangeY.IlIIl1IIl1IlI1IIl1Il1()) {
                        var1.lIIl11l111lIIl1ll(
                           this.II1Il11l111II11IIl(
                              var1.I1Ill1Il1I1lIlIIIl11llI(),
                              var5,
                              this.accelerationY.IlIIl1IIl1IlI1IIl1Il1(),
                              this.decelerationY.IlIIl1IIl1IlI1IIl1Il1()
                           )
                        );
                     }
                  }
               }
            }
         }
      } else {
         this.IllIlllII1II1111Ill1l1I = null;
      }
   }

   private boolean l1I1111Il1lllI1111lIIl() {
      if (__avt == 23070) {
         return this.Il1IIlIlIIIl1l1llI.lIl11IlII1Ill111llIll("module.aimAssist.mode.multiply");
      } else {
         throw new IllegalStateException();
      }
   }

   private LivingEntity IIl11Ill() {
      float var1 = this.distance.IlIIl1IIl1IlI1IIl1Il1();
      LivingEntity var2 = I1l1I1IIIIl111I1Ill1ll1lI111I.II1Il11l111II11IIl(
         this.l1lIIl1IlI1IIII1llIII1l1lI(var1),
         var1,
         true,
         ((ListSetting)this.targetSettingWindow.getSettings().get(0)).lI1ll11lll1I1Il1(),
         ((ListSetting)this.targetSettingWindow.getSettings().get(1)).lI1ll11lll1I1Il1(),
         ((BooleanSetting)this.targetSettingWindow.getSettings().get(2)).isEnabled()
      );
      this.l11lI11Il1Ill1lll1l.clear();
      return var2;
   }

   public LivingEntity l1IlI11ll1l11II11() {
      return !this.isEnabled() ? null : this.IllIlllII1II1111Ill1l1I;
   }

   @Override
   public void onDisable() {
      super.onDisable();
      this.IllIlllII1II1111Ill1l1I = null;
      lIIIlI1III1.Ill1lI1l1IlI1ll1llll.reset();
      lIIIlI1III1.IlI11I1llI1IIlIIIIlII1l1.reset();
      lIll1Il1lll111l11l1I1llllI.Ill11II1IlIl1lIIlI1IlIIl.shutdown();
   }

   private lIIIlI1III1 lIl11ll11IlI1lIlIIlllIlIll1lI() {
      if (this.Il1IIlIlIIIl1l1llI.lIl11IlII1Ill111llIll("module.aimAssist.mode.silent")) {
         return lIIIlI1III1.Ill1lI1l1IlI1ll1llll;
      } else {
         return this.Il1IIlIlIIIl1l1llI.lIl11IlII1Ill111llIll("module.aimAssist.mode.silentStrong") ? lIIIlI1III1.IlI11I1llI1IIlIIIIlII1l1 : null;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private AimAssist() {
      this.replayClear.setVisible(this::l1Il11ll111I1IIl1Il1lll1l);
   }

   @EventTarget
   public void IllI1l1l1(I111lIlIIll1III1IIII1 var1) {
      lIIIlI1III1 var2 = this.lIl11ll11IlI1lIlIIlllIlIll1lI();
      if (var2 != lIIIlI1III1.Ill1lI1l1IlI1ll1llll) {
         lIIIlI1III1.Ill1lI1l1IlI1ll1llll.reset();
      }

      if (var2 != lIIIlI1III1.IlI11I1llI1IIlIIIIlII1l1) {
         lIIIlI1III1.IlI11I1llI1IIlIIIIlII1l1.reset();
      }

      if (var2 != null && GC.player != null && GC.world != null && !RotationRecorder.l1llI1IllIlI.isEnabled()) {
         this.IllIlllII1II1111Ill1l1I = this.IIl11Ill();
         var2.II1Il11l111II11IIl(this.IllIlllII1II1111Ill1l1I, this);
         if (org.zenith.II1Il11l111II11IIl.II1Il11l111II11IIl() && this.neuroDebug.isEnabled() && ++this.II11I1I1I11III11Ill1I111llll >= 20) {
            this.II11I1I1I11III11Ill1I111llll = 0;
            I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III(var2.lIlII1lIlIllI1lIIl1IIIIll1l());
         }
      }
   }
}
