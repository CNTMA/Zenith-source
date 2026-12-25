package org.zenith.client.modules.impl.combat;

import com.darkmagician6.eventapi.EventTarget;
import java.util.List;
import lombok.Generated;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.AxeItem;
import net.minecraft.item.ShieldItem;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.zenith.I1I1lI111lII1;
import org.zenith.I1I1lIllIllll11;
import org.zenith.ModuleInfo;
import org.zenith.I1l1I1IIIIl111I1Ill1ll1lI111I;
import org.zenith.ModuleCategory;
import org.zenith.SimulatedPlayerInput;
import org.zenith.I1llIIIll1Il1l1lIlII1lIIl;
import org.zenith.Rotation;
import org.zenith.IIIII1111111I11l1l1I1l1I1lI1l;
import org.zenith.ListSetting;
import org.zenith.IlI11lIIlIl1Il1I1lI;
import org.zenith.GroupSetting;
import org.zenith.NumberSetting;
import org.zenith.IllIlII1l1IIII11lllll1III1;
import org.zenith.Module;
import org.zenith.l1IlI1lll;
import org.zenith.l1lII1IllIII;
import org.zenith.BooleanSetting;
import org.zenith.lIIII11lIIl1;
import org.zenith.PlayerTickEvent;
import org.zenith.lIlIIlI1IlllI11;
import org.zenith.lIlIlI1l1IIl;
import org.zenith.ll1I1II1Il;
import org.zenith.PlayerInputEvent;
import org.zenith.ModeSetting;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "TriggerBot", category = ModuleCategory.COMBAT, description = "module.triggerbot.description")
@Allow2Generation(level = GenerationLevel.FAST)
public final class TriggerBot extends Module {
   public static final TriggerBot llI1l11l11IllI1I1I1l1lI11lII = new TriggerBot();
   private final GroupSetting targetWindow = new GroupSetting(
      "module.aura.targetWindow",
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
   private final NumberSetting distance = new NumberSetting(
      "module.aura.distance", 3.0F, 0.5F, 6.0F, 0.1F, "module.aura.distance.desc", "b"
   );
   private final BooleanSetting onlyCrit = new BooleanSetting("module.aura.onlyCrit", "module.aura.onlyCrit.desc", true);
   private final BooleanSetting smartCrit = new BooleanSetting(
      "module.aura.smartCrit", "module.aura.smartCrit.desc", false, this.onlyCrit::isEnabled
   );
   private final ModeSetting cooldownMode = new ModeSetting("module.aura.cooldownMode", "module.aura.cooldownMode.desc");
   private final ModeSetting.II1Il11l111II11IIl I1IIlII = new ModeSetting.II1Il11l111II11IIl(
      this.cooldownMode, "module.aura.slowMode"
   );
   private final ModeSetting.II1Il11l111II11IIl lI11l1I11lIII111IlIlI11I1II = new ModeSetting.II1Il11l111II11IIl(
         this.cooldownMode, "module.aura.speedMode"
      )
      .IIllI1lIlI11II1IllI();
   private final ModeSetting.II1Il11l111II11IIl l1l1l1lIl = new ModeSetting.II1Il11l111II11IIl(
      this.cooldownMode, "module.aura.customMode"
   );
   private final ModeSetting.II1Il11l111II11IIl l1lI11lIII1l = new ModeSetting.II1Il11l111II11IIl(
      this.cooldownMode, "module.triggerbot.neuroMode"
   );
   private final ModeSetting neuroProfile = new ModeSetting(
      "module.triggerbot.neuroProfile", "module.triggerbot.neuroProfile.desc", this.l1lI11lIII1l::isSelected
   );
   private final ModeSetting.II1Il11l111II11IIl IlllIIIIIII11lI1Il1llI1 = new ModeSetting.II1Il11l111II11IIl(
         this.neuroProfile, "module.triggerbot.profileStrong"
      )
      .IIllI1lIlI11II1IllI();
   private final ModeSetting.II1Il11l111II11IIl I11lIIIII1l1Il = new ModeSetting.II1Il11l111II11IIl(
      this.neuroProfile, "module.triggerbot.profileEarly"
   );
   private final ModeSetting.II1Il11l111II11IIl lllIIlI1l1lI1lllI1IllllI1l1 = new ModeSetting.II1Il11l111II11IIl(
      this.neuroProfile, "module.triggerbot.profileExact"
   );
   private final ModeSetting.II1Il11l111II11IIl II1I1III1Ill1l1lII1l111111lll = new ModeSetting.II1Il11l111II11IIl(
      this.neuroProfile, "module.triggerbot.profileRelaxed"
   );
   private final NumberSetting timeCooldown = new NumberSetting(
      "module.aura.timeCooldown", 0.0F, -1.0F, 1.0F, 0.5F, "module.aura.timeCooldown.desc", "t", this.l1l1l1lIl::isSelected, null
   );
   private final NumberSetting attackCooldown = new NumberSetting(
      "module.aura.attackCooldown", 1.0F, 0.0F, 1.0F, 0.01F, "module.aura.attackCooldown.desc", "%", this.l1l1l1lIl::isSelected, null
   );
   private final BooleanSetting randomDelay = new BooleanSetting("module.aura.randomDelay", "module.aura.randomDelay.desc", false);
   private final ModeSetting sprintMode = new ModeSetting("module.aura.sprintMode", "module.aura.sprintMode.desc");
   private final ModeSetting.II1Il11l111II11IIl lIllI11l1lI1ll1III1Il1lI = new ModeSetting.II1Il11l111II11IIl(
      this.sprintMode, "module.aura.sprintHvh"
   );
   private final ModeSetting.II1Il11l111II11IIl Il1IIllIII1ll1llI11I111l1 = new ModeSetting.II1Il11l111II11IIl(
         this.sprintMode, "module.aura.sprintNormal"
      )
      .IIllI1lIlI11II1IllI();
   private final ModeSetting.II1Il11l111II11IIl l1I11I1lI1I1l1lII11I1lIll1IlIl = new ModeSetting.II1Il11l111II11IIl(
      this.sprintMode, "module.aura.sprintLegit"
   );
   private final ModeSetting.II1Il11l111II11IIl lIIII1l1l1I1llIIIIII = new ModeSetting.II1Il11l111II11IIl(
      this.sprintMode, "module.aura.sprintSuperLegit"
   );
   private final ModeSetting.II1Il11l111II11IIl l1l1lIIIIIlll = new ModeSetting.II1Il11l111II11IIl(
      this.sprintMode, "module.aura.sprintNone"
   );
   private final ModeSetting.II1Il11l111II11IIl IlIlIIlIlIlll1lIIIIlIllI = new ModeSetting.II1Il11l111II11IIl(
      this.sprintMode, "module.triggerbot.sprintNeuro"
   );
   private final BooleanSetting neuroWtap = new BooleanSetting(
      "module.triggerbot.neuroWtap", "module.triggerbot.neuroWtap.desc", false, this.IlIlIIlIlIlll1lIIIIlIllI::isSelected
   );
   private final ListSetting settings = new ListSetting("module.aura.settings", "module.aura.settings.desc");
   private final ListSetting.II1Il11l111II11IIl llllIIllIl1lllIlIlIII111l1l = new ListSetting.II1Il11l111II11IIl(
      this.settings, "module.aura.shieldBreak", true
   );
   private final ListSetting.II1Il11l111II11IIl llIIIIIl111lll1III1l = new ListSetting.II1Il11l111II11IIl(
      this.settings, "module.aura.shielRealese", true
   );
   private final ListSetting.II1Il11l111II11IIl I11I1I1IlIll1lI11I1l1l = new ListSetting.II1Il11l111II11IIl(
      this.settings, "module.aura.eatUseAttack", true
   );
   private final ListSetting.II1Il11l111II11IIl lIIl1lI11111Il11IlIIll = new ListSetting.II1Il11l111II11IIl(
      this.settings, "module.aura.attackIgnoreWals", true
   );
   private LivingEntity IllIlllII1II1111Ill1l1I = null;
   private int I1IlII11II1 = -1;
   private LivingEntity Il1I1IlIl1l11I11IIIII1IIl = null;
   private final IlI11lIIlIl1Il1I1lI IlIl1ll1ll1lI1lIlI1IlI11l = new IlI11lIIlIl1Il1I1lI();
   private boolean I11l1I1I1ll1llII1l1l11lI = false;
   private boolean l11I11Il111111lIl11l1I1lIIlIl = false;
   private boolean l11IIl1Il1l1llIIlIIl11I = false;
   private IlI11lIIlIl1Il1I1lI IIlIlIl11I;
   private final I1I1lI111lII1 I1lll1IlIll1II1I1lI11Illl11I = I1I1lI111lII1.ChatReceiveEvent;
   int lIIIlI1IIIlII1 = 0;
   int lI1lII1ll1lI11lI1III11llll1I = 0;
   private static final int __avt = __aetherealVaultGate();

   public void l1lll11l1l(PlayerInputEvent var1) {
      if (this.lIll111l111I1l11()) {
         if (this.IlIlIIlIlIlll1lIIIIlIllI.isSelected()) {
            if (this.I1lll1IlIll1II1I1lI11Illl11I.IlllI1l1llII1II1II1llllII1I1l()) {
               boolean var6 = var1.Il1l11I1I1Il1lIl1lI1l().forward();
               boolean var7 = GC.player.isSprinting() || org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lI1IlIl1I11II111l11l().I1Il1l1lIlll1111l111Illll1I();
               boolean var4 = this.llIIl1lI1lIl1III111I1lIlIl() && !GC.player.isOnGround() && this.l1l1Il11I1IIIIll111II();
               boolean var5 = this.I1lll1IlIll1II1I1lI11Illl11I.l1I1IlllIlI(var6, var7, var4);
               if (!var5 && var6) {
                  var1.IllI1l1l1(false);
               }

               this.I1lll1IlIll1II1I1lI11Illl11I.II1Il11l111II11IIl(true, var6, var5, var7, this.lI1lII1ll1lI11lI1III11llll1I == GC.player.age);
            }
         } else {
            boolean var2 = GC.options.sprintKey.isPressed();
            boolean var3 = GC.options.forwardKey.isPressed();
            if (this.lIIII1l1l1I1llIIIIII.isSelected()) {
               if (!GC.player.isOnGround()) {
                  var2 = false;
                  if (GC.player.isSprinting()) {
                     var3 = false;
                  }
               }
            } else if (!this.l11IIl1Il1l1llIIlIIl11I && !GC.player.isOnGround() && this.l1l1Il11I1IIIIll111II()) {
               if (this.l1I11I1lI1I1l1lII11I1lIll1IlIl.isSelected()) {
                  var2 = false;
                  if (GC.player.isSprinting()) {
                     var3 = false;
                  }
               }

               if (this.Il1IIllIII1ll1llI11I111l1.isSelected()) {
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
   }

   private boolean l1lI11I111IlllI1lII1Ill() {
      return this.l1lI11lIII1l.isSelected() && this.I1lll1IlIll1II1I1lI11Illl11I.IlllI1l1llII1II1II1llllII1I1l();
   }

   public boolean llIIl1lI1lIl1III111I1lIlIl() {
      if (GC.player.isGliding() || I1I1lIllIllll11.II11l111l1IllII()) {
         return false;
      } else {
         return !this.onlyCrit.isEnabled() ? false : !this.smartCrit.isEnabled() || !GC.player.isOnGround() || GC.options.jumpKey.isPressed();
      }
   }

   @Generated
   public boolean IlllI111lllIII1Il1IllIll1Ill() {
      return this.l11I11Il111111lIl11l1I1lIIlIl;
   }

   public Vec3d II1Il11l111II11IIl(Box var1, float var2) {
      return new Vec3d(MathHelper.lerp(0.5, var1.minX, var1.maxX), MathHelper.lerp(var2, var1.minY, var1.maxY), MathHelper.lerp(0.5, var1.minZ, var1.maxZ));
   }

   @EventTarget(0)
   public void II1Il11l111II11IIl(l1IlI1lll var1) {
      if (this.l11IIl1Il1l1llIIlIIl11I) {
         var1.cancel();
      }
   }

   private boolean IIIlI11l111Il1ll1I1l1I1lllll(int var1) {
      if (IllIlII1l1IIII11lllll1III1.CloudManager(this.IllIlllII1II1111Ill1l1I)) {
         return false;
      }

      if (GC.player.isUsingItem()
         && (!this.llIIIIIl111lll1III1l.isEnabled() || !(GC.player.getActiveItem().getItem() instanceof ShieldItem))
         && !this.I11I1I1IlIll1lI11I1l1l.isEnabled()) {
         return false;
      }

      if (this.onlyCrit.isEnabled()) {
         SimulatedPlayerInput var2 = SimulatedPlayerInput.HandRotationConfig(var1);
         if (!I1I1lIllIllll11.II1Il11l111II11IIl(var2)
            && !I1I1lIllIllll11.l1I1IlllIlI(var2)
            && (!this.smartCrit.isEnabled() || !var2.IIIlIIllI1I1lI111I11lIl1lIIl || GC.options.jumpKey.isPressed())) {
            return false;
         }
      }

      return this.l1I1IlllIlI(1.0F, !this.llIIl1lI1lIl1III111I1lIlIl());
   }

   public boolean l1lI1Il1l11I1Il111l1llIIIl1I1() {
      if (IllIlII1l1IIII11lllll1III1.CloudManager(this.IllIlllII1II1111Ill1l1I)) {
         return false;
      }

      if (GC.player.isUsingItem() && !this.I11I1I1IlIll1lI11I1l1l.isEnabled()) {
         return false;
      }

      if (!this.llIIl1lI1lIl1III111I1lIlIl()
         || I1I1lIllIllll11.l1I1111ll11lI1lllI1()
            && (
               !org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lI1IlIl1I11II111l11l().I1Il1l1lIlll1111l111Illll1I()
                  || this.l1l1lIIIIIlll.isSelected()
                  || this.lIllI11l1lI1ll1III1Il1lI.isSelected()
            )) {
         if (this.randomDelay.isEnabled() && !this.l1lI11I111IlllI1lII1Ill()) {
            long var1 = GC.player.age - this.lI1lII1ll1lI11lI1III11llll1I;
            if (lIlIIlI1IlllI11.CosmeticsConfig((float)var1, this.lIIIlI1IIIlII1) == 0.0F) {
               return false;
            }
         }

         return this.l1I1IlllIlI(0.0F, !this.llIIl1lI1lIl1III111I1lIlIl() || this.I11l1I1I1ll1llII1l1l11lI);
      } else {
         return false;
      }
   }

   @EventTarget
   public void II1Il11l111II11IIl(ll1I1II1Il var1) {
      if (__avt == 23070) {
         if (var1.lII111IlIl1l1l() instanceof ClientPlayerEntity) {
            this.IllIlllII1II1111Ill1l1I = null;
            this.Il1I1IlIl1l11I11IIIII1IIl = null;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public IlI11lIIlIl1Il1I1lI l1lII1I1IIIIIlllIll1lI() {
      return this.IIlIlIl11I;
   }

   public LivingEntity l1IlI11ll1l11II11() {
      return this.isEnabled() ? this.IllIlllII1II1111Ill1l1I : null;
   }

   public Box II1111IIIIl1IlIll111l1() {
      return this.IllIlllII1II1111Ill1l1I.getBoundingBox();
   }

   @EventTarget
   public void l1I1IlllIlI(IIIII1111111I11l1l1I1l1I1lI1l var1) {
      this.l11IIl1Il1l1llIIlIIl11I = false;
      if (GC.player.isDead()) {
         this.IllIlllII1II1111Ill1l1I = null;
         this.I1lll1IlIll1II1I1lI11Illl11I.reset();
      } else {
         if ((this.l1lI11lIII1l.isSelected() || this.IlIlIIlIlIlll1lIIIIlIllI.isSelected())
            && this.I1lll1IlIll1II1I1lI11Illl11I.IlllI1l1llII1II1II1llllII1I1l()) {
            this.I1lll1IlIll1II1I1lI11Illl11I.I111lIlIIll1III1IIII1();
         }

         this.IllIlllII1II1111Ill1l1I = this.IIl11Ill();
         if (GC.targetedEntity instanceof LivingEntity var2
            && I1l1I1IIIIl111I1Ill1ll1lI111I.II1Il11l111II11IIl(((ListSetting)this.targetWindow.getSettings().get(0)).lI1ll11lll1I1Il1(), var2)) {
            this.IllIlllII1II1111Ill1l1I = var2;
         }

         if (this.IllIlllII1II1111Ill1l1I != null) {
            if (GC.world.getEntityById(this.IllIlllII1II1111Ill1l1I.getId()) instanceof LivingEntity var4) {
               this.IllIlllII1II1111Ill1l1I = var4;
            } else {
               this.IllIlllII1II1111Ill1l1I = null;
            }

            this.Il1I1IlIl1l11I11IIIII1IIl = this.IllIlllII1II1111Ill1l1I;
         }

         this.I11l1I1I1ll1llII1l1l11lI = false;
         this.l11I11Il111111lIl11l1I1lIIlIl = false;
         if (this.IllIlllII1II1111Ill1l1I == null) {
            this.lIIlI11I1111II1l1llI();
         } else {
            this.I11l1I1I1ll1llII1l1l11lI = this.l1l1Il11I1IIIIll111II();
            this.l11I11Il111111lIl11l1I1lIIlIl = this.l1lI1Il1l11I1Il111l1llIIIl1I1();
            int var5 = l1lII1IllIII.II1Il11l111II11IIl(var0 -> GC.player.getInventory().getStack(var0).getItem() instanceof AxeItem);
            boolean var7 = this.llllIIllIl1lllIlIlIII111l1l.isEnabled()
               && this.IlIl1ll1ll1lI1lIlI1IlI11l.IIIIlIllI1111I1lIl(300L)
               && org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1I1IIl111Il1l1l().IllI1l1l1(TriggerBot.class)
               && var5 != -1
               && IllIlII1l1IIII11lllll1III1.CloudManager(this.IllIlllII1II1111Ill1l1I);
            if (var7) {
               if (GC.player.getMainHandStack().getItem() instanceof AxeItem) {
                  if (this.IIlIlIll1I1I1l1I()) {
                     if (this.llIIIIIl111lll1III1l.isEnabled() && GC.player.isUsingItem() && GC.player.getActiveItem().getItem() instanceof ShieldItem) {
                        GC.interactionManager.stopUsingItem(GC.player);
                     }

                     I1I1lIllIllll11.l1lll11l1l(this.IllIlllII1II1111Ill1l1I);
                     this.IlIl1ll1ll1lI1lIlI1IlI11l.reset();
                     this.I11l1I1I1ll1llII1l1l11lI = false;
                     this.l11I11Il111111lIl11l1I1lIIlIl = false;
                  }
               } else {
                  if (this.I1IlII11II1 == -1) {
                     this.I1IlII11II1 = GC.player.getInventory().getSelectedSlot();
                  }

                  GC.player.getInventory().setSelectedSlot(var5);
               }
            } else {
               this.lIIlI11I1111II1l1llI();
            }

            if (this.I11l1I1I1ll1llII1l1l11lI
               && this.llIIIIIl111lll1III1l.isEnabled()
               && GC.player.isUsingItem()
               && GC.player.getActiveItem().getItem() instanceof ShieldItem) {
               GC.interactionManager.stopUsingItem(GC.player);
            }
         }
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public boolean l1IIl11lI(Rotation var1) {
      return this.l1I1IlllIlI(var1, this.IIll1llIllIl1(), this.IllIlllII1II1111Ill1l1I.getBoundingBox());
   }

   private String I1lI11llIll1l1llIlIll1l11() {
      if (this.I11lIIIII1l1Il.isSelected()) {
         return "early";
      } else if (this.lllIIlI1l1lI1lllI1IllllI1l1.isSelected()) {
         return "exact";
      } else {
         return this.II1I1III1Ill1l1lII1l111111lll.isSelected() ? "relaxed" : "strong";
      }
   }

   public boolean lIll111l111I1l11() {
      return !this.l1l1lIIIIIlll.isSelected() && !I1I1lIllIllll11.II11l111l1IllII();
   }

   @Override
   public void onDisable() {
      if (this.I1IlII11II1 != -1 && GC.player != null) {
         GC.player.getInventory().setSelectedSlot(this.I1IlII11II1);
      }

      this.I1IlII11II1 = -1;
      this.l11IIl1Il1l1llIIlIIl11I = false;
      this.I11l1I1I1ll1llII1l1l11lI = false;
      this.l11I11Il111111lIl11l1I1lIIlIl = false;
      this.IllIlllII1II1111Ill1l1I = null;
      this.Il1I1IlIl1l11I11IIIII1IIl = null;
      this.I1lll1IlIll1II1I1lI11Illl11I.reset();
      super.onDisable();
   }

   public boolean IIlIlIll1I1I1l1I() {
      return this.l1IIl11lI(GA.I1IIIII1IIlIIllIlI1I1l1l1lIII());
   }

   public boolean l1I1IlllIlI(float var1, boolean var2) {
      if (this.l1lI11I111IlllI1lII1Ill()) {
         return this.I1lll1IlIll1II1I1lI11Illl11I.II1Il11l111II11IIl(this.llIIl1lI1lIl1III111I1lIlIl(), this.I1lI11llIll1l1llIlIll1l11(), (int)var1);
      }

      if (this.cooldownMode.lI1IlIl1I11II111l11l(1)) {
         return !I1I1lIllIllll11.II11l111l1IllII() && !GC.player.isOnGround()
            ? GC.player.getAttackCooldownProgress(0.5F) > 0.9
            : GC.player.getAttackCooldownProgress(0.5F) >= 1.0F;
      }

      if (!this.I1IIlII.isSelected()) {
         var2 = false;
      }

      float var3 = this.l1l1l1lIl.isSelected() ? this.timeCooldown.IlIIl1IIl1IlI1IIl1Il1() : 1.0F;
      float var4 = this.l1l1l1lIl.isSelected() ? this.attackCooldown.IlIIl1IIl1IlI1IIl1Il1() : 1.0F;
      return var2 && !GC.player.isSubmergedInWater()
         ? GC.player.getAttackCooldownProgress(0.0F + var1) == 1.0F
         : GC.player.getAttackCooldownProgress(var3 + var1) >= var4;
   }

   @EventTarget
   public void II1Il11l111II11IIl(I1llIIIll1Il1l1lIlII1lIIl var1) {
      if (this.IllIlllII1II1111Ill1l1I != null
         && this.Il1IIllIII1ll1llI11I111l1.isSelected()
         && !this.l11IIl1Il1l1llIIlIIl11I
         && !GC.player.isOnGround()
         && this.l1l1Il11I1IIIIll111II()) {
         var1.Ill111IlI11l(false);
      }
   }

   private LivingEntity IIl11Ill() {
      return I1l1I1IIIIl111I1Ill1ll1lI111I.II1Il11l111II11IIl(
         GC.world.getEntities(),
         this.distance.IlIIl1IIl1IlI1IIl1Il1() + 0.5F,
         this.lIIl1lI11111Il11IlIIll.isEnabled(),
         ((ListSetting)this.targetWindow.getSettings().get(0)).lI1ll11lll1I1Il1(),
         ((ListSetting)this.targetWindow.getSettings().get(1)).lI1ll11lll1I1Il1(),
         ((BooleanSetting)this.targetWindow.getSettings().get(2)).isEnabled()
      );
   }

   @Generated
   public LivingEntity IlIIl11I1lllI1I1lI() {
      return this.Il1I1IlIl1l11I11IIIII1IIl;
   }

   @EventTarget
   public void l1lll11l1l(lIlIlI1l1IIl var1) {
      if (__avt == 23070) {
         if (this.IllIlllII1II1111Ill1l1I != null) {
            if (this.l11I11Il111111lIl11l1I1lIIlIl
               && this.IIlIlIll1I1I1l1I()
               && (
                  !this.l1lI11I111IlllI1lII1Ill()
                     || this.I1lll1IlIll1II1I1lI11Illl11I.II1Il11l111II11IIl(this.llIIl1lI1lIl1III111I1lIlIl(), this.I1lI11llIll1l1llIlIll1l11())
               )) {
               this.I11l1I1I1ll1llII1l1l11lI = false;
               this.l11I11Il111111lIl11l1I1lIIlIl = false;
               this.l11IIl1Il1l1llIIlIIl11I = true;
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private void lIIlI11I1111II1l1llI() {
      if (this.I1IlII11II1 != -1) {
         GC.player.getInventory().setSelectedSlot(this.I1IlII11II1);
         this.I1IlII11II1 = -1;
      }
   }

   @EventTarget
   public void onPlayerInput(PlayerInputEvent var1) {
      if (this.IllIlllII1II1111Ill1l1I != null) {
         this.l1lll11l1l(var1);
      }
   }

   @Generated
   public boolean l1111lll1l1IlI111() {
      return this.I11l1I1I1ll1llII1l1l11lI;
   }

   private Vec3d IllI11(Box var1) {
      return null;
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (this.IIlIlIl11I == null) {
         this.IIlIlIl11I = new IlI11lIIlIl1Il1I1lI();
      }

      if (GC.player.isDead() || this.IllIlllII1II1111Ill1l1I == null) {
         this.l11IIl1Il1l1llIIlIIl11I = false;
      }

      if (this.l11IIl1Il1l1llIIlIIl11I) {
         if (this.lIllI11l1lI1ll1III1Il1lI.isSelected() && org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lI1IlIl1I11II111l11l().I1Il1l1lIlll1111l111Illll1I()) {
            GC.player.setSprinting(false);
            GC.player.sendSprintingPacket();
         }

         boolean var2 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lI1IlIl1I11II111l11l().I1Il1l1lIlll1111l111Illll1I();
         I1I1lIllIllll11.l1lll11l1l(this.IllIlllII1II1111Ill1l1I);
         this.lIIIlI1IIIlII1 = GC.player.age - this.lI1lII1ll1lI11lI1III11llll1I;
         this.lI1lII1ll1lI11lI1III11llll1I = GC.player.age;
         if (this.IlIlIIlIlIlll1lIIIIlIllI.isSelected() && this.I1lll1IlIll1II1I1lI11Illl11I.IlllI1l1llII1II1II1llllII1I1l()) {
            this.I1lll1IlIll1II1I1lI11Illl11I.II1Il11l111II11IIl(var2, GC.options.forwardKey.isPressed(), this.neuroWtap.isEnabled());
         }
      }
   }

   public boolean l1I1IlllIlI(Rotation var1, Vec3d var2, Box var3) {
      return lIIII11lIIl1.II1Il11l111II11IIl(var1, var2, var3, this.distance.IlIIl1IIl1IlI1IIl1Il1(), !this.lIIl1lI11111Il11IlIIll.isEnabled());
   }

   @Override
   public void onEnable() {
      super.onEnable();
   }

   private boolean l1l1Il11I1IIIIll111II() {
      return this.IIIlI11l111Il1ll1I1l1I1lllll(1);
   }

   public Vec3d IIll1llIllIl1() {
      return GC.player.getCameraPosVec(1.0F);
   }

   private TriggerBot() {
   }
}
