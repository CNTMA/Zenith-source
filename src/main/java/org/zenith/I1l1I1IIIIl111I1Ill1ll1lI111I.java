package org.zenith;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;
import lombok.Generated;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import org.zenith.client.modules.impl.combat.AntiBot;

public final class I1l1I1IIIIl111I1Ill1ll1lI111I implements IIIlIl1l1IlIl {
   private static final IIlIl1Il1IIIl zH = new IIlIl1Il1IIIl();
   private static LivingEntity zI;
   private static final int __avt = __aetherealVaultGate();

   private static boolean CloudSocial(LivingEntity var0) {
      return var0 == GC.player;
   }

   public static LivingEntity II1Il11l111II11IIl(Iterable<Entity> var0, float var1, boolean var2, List<String> var3, List<String> var4, boolean var5) {
      return II1Il11l111II11IIl(var0, var1, var2, var3, var4, var0x -> true, var5);
   }

   private static double IIlIlll11I1III1IIlIl111111ll(LivingEntity var0) {
      if (GC.player == null) {
         return Double.MAX_VALUE;
      }

      Rotation var1 = new Rotation(GC.player.getYaw(), GC.player.getPitch());
      Vec3d var2 = GC.player.getEyePos();
      Rotation var3 = Rotation.ItemFilter(var0.getBoundingBox().getCenter(), var2);
      return var1.IIIl1lIl1I1111llIlI1IIlIlI(var3);
   }

   public static LivingEntity II1Il11l111II11IIl(
      Iterable<Entity> var0, float var1, boolean var2, List<String> var3, List<String> var4, Predicate<LivingEntity> var5, boolean var6
   ) {
      if (__avt == 23070) {
         if (var6 && zI != null && II1Il11l111II11IIl(var3, zI, var1, var2, var5)) {
            return zI;
         }

         ArrayList var7 = new ArrayList();

         for (Entity var9 : var0) {
            if (var9 instanceof LivingEntity var10 && II1Il11l111II11IIl(var3, var9, var1, var2, var5)) {
               var7.add(var10);
            }
         }

         var7.sort(II1Il11l111II11IIl(Comparator.comparing(var0x -> true), var4));
         zI = var7.isEmpty() ? null : (LivingEntity)var7.getFirst();
         return zI;
      } else {
         throw new IllegalStateException();
      }
   }

   private static boolean CloudPresence(LivingEntity var0) {
      return !var0.isAlive() || var0.getHealth() <= 0.0F;
   }

   private static boolean l1I1IlllIlI(List<String> var0, LivingEntity var1) {
      if (var1 instanceof PlayerEntity var2) {
         if (lIl1lIll1IllIllllIl.CloudAvatarApi(var2.getId())) {
            return false;
         } else if (II1Il11l111II11IIl.l1I1IlllIlI().l1IIIIl1lII1IlIIIll1().l1l1I1I1II1Il1l1lI(var2.getGameProfile().name())) {
            return false;
         } else {
            return IllIlII1l1IIII11lllll1III1.JsonFileUtils(var2) == 0.0F
               ? var0.contains("module.aura.noarmor")
               : var0.contains("module.aura.targetPlayers");
         }
      } else if (var1 instanceof MobEntity) {
         return var0.contains("module.aura.targetHostile");
      } else {
         return var1 instanceof AnimalEntity ? var0.contains("module.aura.targetPeaceful") : !(var1 instanceof ArmorStandEntity);
      }
   }

   public static Comparator<LivingEntity> II1Il11l111II11IIl(Comparator<LivingEntity> var0, List<String> var1) {
      if (__avt == 23070) {
         var0 = var0.thenComparing((var0x, var1x) -> Boolean.compare(!(var0x instanceof PlayerEntity), !(var1x instanceof PlayerEntity)));
         if (var1.contains("module.aura.targetFov")) {
            var0 = var0.thenComparingDouble(I1l1I1IIIIl111I1Ill1ll1lI111I::IIlIlll11I1III1IIlIl111111ll);
         }

         if (var1.contains("module.aura.targetArmor")) {
            var0 = var0.thenComparing(Comparator.comparingDouble(IllIlII1l1IIII11lllll1III1::JsonFileUtils).reversed());
         }

         if (var1.contains("module.aura.targetHp")) {
            var0 = var0.thenComparingDouble(IllIlII1l1IIII11lllll1III1::IlllIlllllllIIlI1lI11I11lIll);
         }

         if (var1.contains("module.aura.targetDistance")) {
            var0 = var0.thenComparingDouble(GC.player::squaredDistanceTo);
         }

         return var0;
      } else {
         throw new IllegalStateException();
      }
   }

   public static boolean II1Il11l111II11IIl(List<String> var0, LivingEntity var1) {
      if (CloudSocial(var1)) {
         return false;
      } else if (CloudPresence(var1)) {
         return false;
      } else {
         return I1lll11Il1l1lIllIll(var1) ? false : l1I1IlllIlI(var0, var1);
      }
   }

   public static boolean II1Il11l111II11IIl(List<String> var0, Entity var1, float var2, boolean var3, Predicate<LivingEntity> var4) {
      return var1 instanceof LivingEntity var5 && II1Il11l111II11IIl(var0, var5) && var4.test((LivingEntity)var1)
         ? zH.II1Il11l111II11IIl(var5, var2, var3)
         : false;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static boolean I1lll11Il1l1lIllIll(LivingEntity var0) {
      return var0 instanceof PlayerEntity var1 && AntiBot.I1lI1111lII.l1IIl11lI(var1);
   }

   @Generated
   private I1l1I1IIIIl111I1Ill1ll1lI111I() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }
}
