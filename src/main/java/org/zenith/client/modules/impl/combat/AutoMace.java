package org.zenith.client.modules.impl.combat;

import com.darkmagician6.eventapi.EventTarget;
import java.util.HashMap;
import java.util.Map;
import lombok.Generated;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.zenith.I111Ill1lIllIIIl;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.SimulatedPlayerInput;
import org.zenith.IIIII1111111I11l1l1I1l1I1lI1l;
import org.zenith.NumberSetting;
import org.zenith.IllIlII1l1IIII11lllll1III1;
import org.zenith.Module;
import org.zenith.l1lII1IllIII;
import org.zenith.BooleanSetting;

@ModuleInfo(name = "AutoMace", category = ModuleCategory.COMBAT, description = "module.autoMace.description")
public final class AutoMace extends Module {
   public static final AutoMace Il1llIlI1l11IlIlII1lIIl = new AutoMace();
   private static final float llIlI1l1lIlI1lll1 = 1.5F;
   private static final double IlllIl1lIIII = 0.5;
   private static final int llll11IIlllI1llllI1I = 2;
   private static final int III1111II1lIIlIIl1l1lI = 30;
   private static final double lII1IllII1I1Il1II = 0.06;
   private final NumberSetting minFall = new NumberSetting(
      "module.autoMace.minFall", 3.0F, 1.5F, 30.0F, 0.5F, "module.autoMace.minFall.desc", "b"
   );
   private final NumberSetting predictTicks = new NumberSetting(
      "module.autoMace.predictTicks", 40.0F, 5.0F, 100.0F, 1.0F, "module.autoMace.predictTicks.desc", "t"
   );
   private final NumberSetting swapRadius = new NumberSetting(
      "module.autoMace.swapRadius", 6.0F, 3.0F, 20.0F, 0.5F, "module.autoMace.swapRadius.desc", "b"
   );
   private final BooleanSetting holdAura = new BooleanSetting("module.autoMace.holdAura", "module.autoMace.holdAura.desc", true);
   private final BooleanSetting fullCooldown = new BooleanSetting("module.autoMace.fullCooldown", "module.autoMace.fullCooldown.desc", true);
   private final BooleanSetting swapBack = new BooleanSetting("module.autoMace.swapBack", "module.autoMace.swapBack.desc", true);
   private final BooleanSetting fromInventory = new BooleanSetting("module.autoMace.fromInventory", "module.autoMace.fromInventory.desc", true);
   private boolean Il1Il1II;
   private int III111IIll11I1llI1111lll = -1;
   private float II1111l111Il1Il;
   private Vec3d Il1II1I1I1l1I1lIlIll111l;
   private final Map<Integer, Box> IlI1I1llIlII1lIIl1llIIlll = new HashMap<>();
   private int Il111lI1lIlll = -1;
   private boolean llIlllIlllIlI11I1lllll;
   private boolean Ill1llllll11lI1IIl1;
   private int lIIIIl11IIlI1lIl1l1IlI1I;
   private int IIIlll11l;
   private int I1lIIlIllll1llllIlI1lIII = -1;
   private int I11Il1Illl1I1I11IlI = -1;
   private int l111lll111lII1lI1III1lllIII = -1;
   private AutoMace.II1Il11l111II11IIl ll1I11ll111l1I1111III1ll1 = AutoMace.II1Il11l111II11IIl.lllIII1ll11Illl;
   private static final int __avt = __aetherealVaultGate();

   private void l11lI11llI1lIl1I1IIlllIl1IlI1I() {
      this.Il1Il1II = false;
      this.llIlllIlllIlI11I1lllll = false;
      this.III111IIll11I1llI1111lll = -1;
      this.II1111l111Il1Il = 0.0F;
      this.Il1II1I1I1l1I1lIlIll111l = null;
      this.IlI1I1llIlII1lIIl1llIIlll.clear();
      this.l111lll111lII1lI1III1lllIII = -1;
      this.ll1I11ll111l1I1111III1ll1 = AutoMace.II1Il11l111II11IIl.lllIII1ll11Illl;
   }

   private AutoMace.II1Il11l111II11IIl lI1IlIl1I11II111l11l(LivingEntity var1) {
      if (this.III111IIll11I1llI1111lll == 1) {
         return this.llIlllIlllIlI11I1lllll ? AutoMace.II1Il11l111II11IIl.lllIII1ll11Illl : AutoMace.II1Il11l111II11IIl.lIl1I1111IIl1ll1I1Ill111lI;
      }

      if (!this.holdAura.isEnabled()) {
         return AutoMace.II1Il11l111II11IIl.lllIII1ll11Illl;
      }

      Box var2 = this.IlI1I1llIlII1lIIl1llIIlll.get(var1.getId());
      if (var2 == null) {
         var2 = this.II1Il11l111II11IIl(var1, this.III111IIll11I1llI1111lll - 1);
      }

      return Aura.lIII11IlIIIlIIl1llllI11I.l1I1IlllIlI(var2, this.Il1II1I1I1l1I1lIlIll111l)
         ? AutoMace.II1Il11l111II11IIl.IlI1II1lIIl1Il11IlIlIII1ll
         : AutoMace.II1Il11l111II11IIl.lllIII1ll11Illl;
   }

   private boolean III1Ill111I1lIllll1I() {
      int var1 = this.III111IIll11I1llI1111lll - 1;
      double var2 = this.swapRadius.IlIIl1IIl1IlI1IIl1Il1();
      double var4 = var2 + 0.5 * var1;
      double var6 = var4 * var4;
      double var8 = var2 * var2;
      boolean var10 = false;

      for (Entity var12 : GC.world.getEntities()) {
         if (var12 instanceof LivingEntity var13
            && !(var12.getBoundingBox().squaredMagnitude(this.Il1II1I1I1l1I1lIlIll111l) > var6)
            && Aura.lIII11IlIIIlIIl1llllI11I.l1I1IIl111Il1l1l(var13)
            && !IllIlII1l1IIII11lllll1III1.CloudManager(var13)) {
            Box var14 = this.II1Il11l111II11IIl(var13, var1);
            this.IlI1I1llIlII1lIIl1llIIlll.put(var12.getId(), var14);
            if (var14.squaredMagnitude(this.Il1II1I1I1l1I1lIlIll111l) <= var8) {
               var10 = true;
            }
         }
      }

      return var10;
   }

   @Generated
   public float I11Ill1ll1ll11llI1I() {
      return this.II1111l111Il1Il;
   }

   private void l1I1IllIIlIlII() {
      this.lIIIIl11IIlI1lIl1l1IlI1I = 0;
      if (this.Ill1llllll11lI1IIl1) {
         this.Ill1llllll11lI1IIl1 = false;
         l1lII1IllIII.I1lIIII1III1lIlIl1l(AutoMace.class);
      }
   }

   @Generated
   public int IIIIllI11l() {
      return this.III111IIll11I1llI1111lll;
   }

   private AutoMace() {
   }

   private Box II1Il11l111II11IIl(LivingEntity var1, int var2) {
      return var1 instanceof PlayerEntity var3 ? SimulatedPlayerInput.l1I1IlllIlI(var3, var2).zv : var1.getBoundingBox();
   }

   private boolean l1I11l1I1l1() {
      if (!this.I11II111l11I1II11l()) {
         return false;
      }

      float var1 = GC.player.getEyeHeight(GC.player.getPose());
      SimulatedPlayerInput var2 = SimulatedPlayerInput.HandRotationConfig(0);
      Vec3d var3 = var2.lIl11lIIIlI1lI1llll.add(0.0, var1, 0.0);
      float var4 = var2.IllIII1I1llll1lll;
      int var5 = (int)this.predictTicks.IlIIl1IIl1IlI1IIl1Il1();

      for (int var6 = 1; var6 <= var5; var6++) {
         var2.tick();
         if (var2.IIIlIIllI1I1lI111I11lIl1lIIl) {
            if (!(var4 <= 1.5F) && !(var4 < this.minFall.IlIIl1IIl1IlI1IIl1Il1())) {
               this.III111IIll11I1llI1111lll = var6;
               this.II1111l111Il1Il = var4;
               this.Il1II1I1I1l1I1lIlIll111l = var3;
               return true;
            }

            return false;
         }

         if (var2.zx || var2.l11IIIll1I1II1Il || var2.Il1l1I1II11llI1ll1111() || var2.llII1IIII1I1lIlI()) {
            return false;
         }

         var3 = var2.lIl11lIIIlI1lI1llll.add(0.0, var1, 0.0);
         var4 = var2.IllIII1I1llll1lll;
      }

      return false;
   }

   public AutoMace.II1Il11l111II11IIl IIIlll111l111(LivingEntity var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (this.isEnabled()
         && this.Il1Il1II
         && var1 != null
         && GC.player != null
         && (this.llIlllIlllIlI11I1lllll || GC.player.getMainHandStack().isOf(Items.MACE))) {
         if (this.l111lll111lII1lI1III1lllIII != var1.getId()) {
            this.l111lll111lII1lI1III1lllIII = var1.getId();
            this.ll1I11ll111l1I1111III1ll1 = this.lI1IlIl1I11II111l11l(var1);
         }

         return this.ll1I11ll111l1I1111III1ll1;
      } else {
         return AutoMace.II1Il11l111II11IIl.lllIII1ll11Illl;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Override
   public void onDisable() {
      this.l11lI11llI1lIl1I1IIlllIl1IlI1I();
      this.l1I1IllIIlIlII();
      this.IIIlll11l = 0;
      this.I1l11Ill11lII1lIIlIII();
      super.onDisable();
   }

   private boolean l1lIIl11Il() {
      return GC.player.currentScreenHandler instanceof PlayerScreenHandler
         && GC.player.currentScreenHandler.getCursorStack().isEmpty()
         && I111Ill1lIllIIIl.IllI1l1l1(AutoTotem.class);
   }

   @EventTarget(0)
   public void l1lll11l1l(IIIII1111111I11l1l1I1l1I1lI1l var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      this.l11lI11llI1lIl1I1IIlllIl1IlI1I();
      if (GC.player != null && GC.world != null && !GC.player.isDead()) {
         int var2 = l1lII1IllIII.II1Il11l111II11IIl(var0 -> GC.player.getInventory().getStack(var0).isOf(Items.MACE));
         boolean var3 = var2 != -1
            || this.fromInventory.isEnabled() && l1lII1IllIII.lI1IlIl1I11II111l11l(var0 -> var0.isOf(Items.MACE)) != null;
         if (Aura.lIII11IlIIIlIIl1llllI11I.isEnabled() && var3 && this.l1I11l1I1l1() && this.III1Ill111I1lIllll1I()) {
            this.Il1Il1II = true;
            if (var2 == -1) {
               this.llIlllIlllIlI11I1lllll = this.lI1lII1IlII11IIlllI1111lI1Illl();
            } else {
               int var4 = GC.player.getInventory().getSelectedSlot();
               if (var4 != var2 && !GC.player.isUsingItem()) {
                  if (this.Il111lI1lIlll == -1) {
                     this.Il111lI1lIlll = var4;
                  }

                  GC.player.getInventory().setSelectedSlot(var2);
                  GC.interactionManager.syncSelectedSlot();
               }

               if (this.III111IIll11I1llI1111lll == 1 && this.fullCooldown.isEnabled() && GC.player.getMainHandStack().isOf(Items.MACE)) {
                  GC.player.ticksSinceLastAttack = MathHelper.ceil(GC.player.getAttackCooldownProgressPerTick()) + 1;
               }
            }
         } else {
            this.l1I1IllIIlIlII();
            if (!this.I11II111l11I1II11l()) {
               this.IIIlll11l = 0;
               this.I1l11Ill11lII1lIIlIII();
            }
         }
      }
   }

   private void l1Il11I() {
      if (this.I1lIIlIllll1llllIlI1lIII != -1) {
         if (!this.swapBack.isEnabled() || GC.player == null) {
            this.I1lIIlIllll1llllIlI1lIII = -1;
         } else if (I111Ill1lIllIIIl.IllI1l1l1(AutoMace.class) && this.l1lIIl11Il()) {
            I111Ill1lIllIIIl.II1Il11l111II11IIl(AutoMace.class, () -> {
               if (!this.Il1Il1II && this.I1lIIlIllll1llllIlI1lIII != -1 && this.l1lIIl11Il()) {
                  if (GC.player.getInventory().getStack(this.I11Il1Illl1I1I11IlI).isOf(Items.MACE)) {
                     l1lII1IllIII.l1I1IlllIlI(GC.player.playerScreenHandler.getSlot(this.I1lIIlIllll1llllIlI1lIII), this.I11Il1Illl1I1I11IlI);
                  }

                  this.I1lIIlIllll1llllIlI1lIII = -1;
               }
            });
         }
      }
   }

   private void I1l11Ill11lII1lIIlIII() {
      if (this.Il111lI1lIlll != -1) {
         if (this.swapBack.isEnabled() && GC.player != null && GC.player.getInventory().getSelectedSlot() != this.Il111lI1lIlll) {
            GC.player.getInventory().setSelectedSlot(this.Il111lI1lIlll);
         }

         this.Il111lI1lIlll = -1;
      }

      this.l1Il11I();
   }

   private boolean lI1lII1IlII11IIlllI1111lI1Illl() {
      if (this.Ill1llllll11lI1IIl1) {
         return true;
      } else if (this.IIIlll11l > 30 || GC.player.isUsingItem() || !this.l1lIIl11Il() || !I111Ill1lIllIIIl.IllI1l1l1(AutoMace.class)) {
         return false;
      } else if (GC.player.getVelocity().y > 0.06) {
         this.lIIIIl11IIlI1lIl1l1IlI1I = 0;
         this.IIIlll11l++;
         return true;
      } else if (++this.lIIIIl11IIlI1lIl1l1IlI1I < 2) {
         this.IIIlll11l++;
         return true;
      } else {
         this.Ill1llllll11lI1IIl1 = true;
         I111Ill1lIllIIIl.II1Il11l111II11IIl(AutoMace.class, () -> {
            this.Ill1llllll11lI1IIl1 = false;
            this.lIIIIl11IIlI1lIl1l1IlI1I = 0;
            Slot var1 = l1lII1IllIII.lI1IlIl1I11II111l11l(var0 -> var0.isOf(Items.MACE));
            if (this.Il1Il1II && var1 != null && this.l1lIIl11Il()) {
               this.I1lIIlIllll1llllIlI1lIII = var1.id;
               this.I11Il1Illl1I1I11IlI = l1lII1IllIII.llIII1l1I1llIIllI();
               l1lII1IllIII.l1I1IlllIlI(var1, this.I11Il1Illl1I1I11IlI);
            }
         });
         return true;
      }
   }

   private boolean I11II111l11I1II11l() {
      return !GC.player.isOnGround()
         && !GC.player.isGliding()
         && !GC.player.isTouchingWater()
         && !GC.player.isClimbing()
         && !GC.player.hasVehicle()
         && !GC.player.getAbilities().flying;
   }

   public enum II1Il11l111II11IIl {
      lllIII1ll11Illl,
      IlI1II1lIIl1Il11IlIlIII1ll,
      lIl1I1111IIl1ll1I1Ill111lI;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
