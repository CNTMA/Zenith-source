package org.zenith.client.modules.impl.movement;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.entity.effect.StatusEffects;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.Rotation;
import org.zenith.IIIII1111111I11l1l1I1l1I1lI1l;
import org.zenith.Module;
import org.zenith.PlayerInputEvent;
import org.zenith.lllllIIII1l1111IllI;

@ModuleInfo(name = "WaterRise", category = ModuleCategory.MOVEMENT, description = "module.waterrise.description")
public final class WaterRise extends Module {
   public static final WaterRise IIIllllIllII1lII = new WaterRise();
   public static final float I1I1I1l1Ill1 = 1.0E-4F;
   private int lIlIlI11lll1l1 = -1073741824;
   private static final int __avt = __aetherealVaultGate();

   public float I1II11l1l1IIIII1I() {
      if (GC.player == null
         || GC.player.isSprinting()
         || !this.canStartSprinting()
         || GC.player.age - this.lIlIlI11lll1l1 < 10 && GC.player.age >= this.lIlIlI11lll1l1) {
         return 1.0E-4F;
      }

      this.lIlIlI11lll1l1 = GC.player.age;
      GC.player.setSprinting(true);
      return 1.0F;
   }

   public boolean II1II1ll1I1II11l1lll1() {
      return this.isEnabled() && this.active();
   }

   @EventTarget
   public void l1lll11l1l(IIIII1111111I11l1l1I1l1I1lI1l var1) {
      if (this.active()) {
         float var2 = this.IIll11I111lIl11l1lIII1l1I1IIl1() ? 90.0F : -90.0F;
         Rotation var3 = new Rotation(GC.player.getYaw(), var2);
         GA.II1Il11l111II11IIl(new lllllIIII1l1111IllI(var3, () -> var3, GB.IIIl11IIII11llIIl111l()), 0, this);
      }
   }

   @EventTarget
   public void onPlayerInput(PlayerInputEvent var1) {
      if (this.active()) {
         if (var1.Il1l11I1I1Il1lIl1lI1l().forward()) {
            var1.l1lll11l1l(true);
         }

         if (var1.Il1l11I1I1Il1lIl1lI1l().sneak()) {
            var1.lIIl11l111lIIl1ll(false);
         }
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void ll1l11I11l111IlIIIIll1IIl1lI() {
      if (GC.player != null && !GC.player.isSprinting() && this.canStartSprinting()) {
         GC.player.setSprinting(true);
      }
   }

   private boolean active() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else if (GC.player == null || GC.world == null || GC.currentScreen != null) {
         return false;
      } else {
         return GC.player.isTouchingWater() && !GC.player.hasVehicle() && !GC.player.isGliding() && !GC.player.getAbilities().flying
            ? GC.options.jumpKey.isPressed() || this.IIll11I111lIl11l1lIII1l1I1IIl1()
            : false;
      }
   }

   private boolean canStartSprinting() {
      return GC.player.isSubmergedInWater()
         && (GC.player.getHungerManager().getFoodLevel() > 6 || GC.player.getAbilities().allowFlying)
         && !GC.player.hasStatusEffect(StatusEffects.BLINDNESS)
         && !GC.player.isUsingItem();
   }

   private WaterRise() {
   }

   private boolean IIll11I111lIl11l1lIII1l1I1IIl1() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return GC.options.sneakKey.isPressed() && !GC.options.jumpKey.isPressed();
      }
   }
}
