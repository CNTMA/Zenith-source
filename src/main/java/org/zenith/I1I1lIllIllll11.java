package org.zenith;

import lombok.Generated;
import net.minecraft.block.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.util.Hand;
import org.zenith.client.modules.impl.combat.Criticals;

public final class I1I1lIllIllll11 implements IIIlIl1l1IlIl {
   private static final int __avt = 23070;

   private static boolean Il1llIII1l1I11() {
      return GC.player.isOnGround() || GC.player.fallDistance < 0.12F || GC.player.isSwimming();
   }

   public static boolean II11l111l1IllII() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return GC.player.hasStatusEffect(StatusEffects.BLINDNESS)
            || GC.player.hasStatusEffect(StatusEffects.LEVITATION)
            || IllIlII1l1IIII11lllll1III1.I1l11IIlIIIll1l1lI1II(Blocks.COBWEB)
            || GC.player.isSubmergedInWater()
            || GC.player.isSwimming()
            || GC.player.isInLava()
            || GC.player.isClimbing()
            || !IllIlII1l1IIII11lllll1III1.l1I1IlllIlI(EntityPose.STANDING) && GC.player.isInSneakingPose()
            || GC.player.getAbilities().flying;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static boolean l1I1111ll11lI1lllI1() {
      boolean var0 = GC.player.fallDistance > (I1III1I11l() ? lIlIIlI1IlllI11.lIIll1llIll11I11Il(0.15F, 0.7F) : 0.0F)
         && (GC.player.fallDistance < 0.08 || !SimulatedPlayerInput.HandRotationConfig(1).IIIlIIllI1I1lI111I11lIl1lIIl);
      return !GC.player.isOnGround() && var0
         || Criticals.lI1Il1llIIlI1l1l1I11Ill11IIl1I.isEnabled() && Criticals.lI1Il1llIIlI1l1l1I11Ill11IIl1I.lI11I111IIlII11I1ll11l();
   }

   @Generated
   private I1I1lIllIllll11() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   private static boolean I1III1I11l() {
      return false;
   }

   public static boolean II1Il11l111II11IIl(SimulatedPlayerInput var0) {
      return var0.I1l11IIlIIIll1l1lI1II(StatusEffects.BLINDNESS)
         || var0.I1l11IIlIIIll1l1lI1II(StatusEffects.LEVITATION)
         || IllIlII1l1IIII11lllll1III1.II1Il11l111II11IIl(var0.zv, Blocks.COBWEB)
         || var0.IIIl11IIIll()
         || var0.zy
         || var0.llII1IIII1I1lIlI()
         || var0.Il1l1I1II11llI1ll1111()
         || !IllIlII1l1IIII11lllll1III1.l1I1IlllIlI(EntityPose.STANDING) && GC.player.isInSneakingPose()
         || GC.player.getAbilities().flying;
   }

   public static void l1lll11l1l(Entity var0) {
      if (__avt == 23070) {
         GC.interactionManager.attackEntity(GC.player, var0);
         GC.player.swingHand(Hand.MAIN_HAND);
         org.zenith.base.rotation.mods.IllI1l1l1.lI1II1llI1II1l11IIl();
      } else {
         throw new IllegalStateException();
      }
   }

   public static boolean l1I1IlllIlI(SimulatedPlayerInput var0) {
      boolean var1 = var0.IllIII1I1llll1lll > 0.0F
         && (var0.IllIII1I1llll1lll < 0.08 || !SimulatedPlayerInput.HandRotationConfig(2).IIIlIIllI1I1lI111I11lIl1lIIl);
      return !var0.IIIlIIllI1I1lI111I11lIl1lIIl && var1
         || Criticals.lI1Il1llIIlI1l1l1I11Ill11IIl1I.isEnabled() && Criticals.lI1Il1llIIlI1l1l1I11Ill11IIl1I.lI11I111IIlII11I1ll11l();
   }
}
