package org.zenith.client.modules.impl.misc;

import com.darkmagician6.eventapi.EventTarget;
import java.util.Set;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.Entity.RemovalReason;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.Module;
import org.zenith.BooleanSetting;
import org.zenith.PlayerTickEvent;
import org.zenith.AttackEntityEvent;
import org.zenith.client.modules.impl.combat.CrystalAura;

@ModuleInfo(name = "CrystalOptimizer", category = ModuleCategory.MISC, description = "module.crystaloptimizer.description")
public final class CrystalOptimizer extends Module {
   public static final CrystalOptimizer l1II11ll1llII = new CrystalOptimizer();
   private static final double I11IIl1lIII1I1l1l111lIIllllI1l = 3.0;
   private static final double IlllIl11lIIl1I1IIl1I1llI = 3.0;
   private static final double lII111IIlI1IlIIIIl1l1I1I = 2.0;
   private static final Set<Item> l1I1l1lIIlII1I1l1 = Set.of(
      Items.NETHERITE_HELMET,
      Items.NETHERITE_CHESTPLATE,
      Items.NETHERITE_LEGGINGS,
      Items.NETHERITE_BOOTS,
      Items.DIAMOND_HELMET,
      Items.DIAMOND_CHESTPLATE,
      Items.DIAMOND_LEGGINGS,
      Items.DIAMOND_BOOTS,
      Items.NETHERITE_SWORD,
      Items.DIAMOND_SWORD,
      Items.NETHERITE_PICKAXE,
      Items.DIAMOND_PICKAXE,
      Items.NETHERITE_SHOVEL,
      Items.DIAMOND_SHOVEL,
      Items.NETHERITE_AXE,
      Items.DIAMOND_AXE,
      Items.TOTEM_OF_UNDYING,
      Items.END_CRYSTAL,
      Items.ENCHANTED_GOLDEN_APPLE,
      Items.GOLDEN_APPLE,
      Items.ENDER_PEARL,
      Items.TRIDENT,
      Items.CROSSBOW,
      Items.ELYTRA
   );
   private final BooleanSetting protectValuableDrops = new BooleanSetting(
      "module.crystalOptimizer.protectValuableDrops", "module.crystalOptimizer.protectValuableDrops.desc", true
   );
   private EndCrystalEntity Illl11I1IlIIl1Il1IIIlI11Il1;
   private static final int __avt = __aetherealVaultGate();

   @EventTarget
   public void onAttackEntity(AttackEntityEvent var1) {
      if (__avt == 23070) {
         if (!CrystalAura.lllI1ll1IlI1l1111IlIlII.isEnabled() && GC.isOnThread()) {
            if (var1.l1I1l11llIIlIIl111l1lllI1I() == AttackEntityEvent.II1Il11l111II11IIl.llII1111IIl1lIl1
               && var1.I1l1lII1ll11II1lll11l1l1I() instanceof EndCrystalEntity var2) {
               var2.remove(RemovalReason.DISCARDED);
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public EndCrystalEntity IlIl1llIIlIlll1l1IIIll() {
      return this.Illl11I1IlIIl1Il1IIIlI11Il1;
   }

   private boolean I1lll11Il1l1lIllIll(BlockPos var1) {
      Box var2 = new Box(var1.getX() - 3.0, var1.getY() - 3.0, var1.getZ() - 3.0, var1.getX() + 3.0 + 1.0, var1.getY() + 3.0 + 2.0, var1.getZ() + 3.0 + 1.0);
      return GC.world
         .getOtherEntities(null, var2)
         .stream()
         .filter(ItemEntity.class::isInstance)
         .map(ItemEntity.class::cast)
         .map(var0 -> var0.getStack().getItem())
         .anyMatch(l1I1l1lIIlII1I1l1::contains);
   }

   private boolean I1lIIII1III1lIlIl1l(EndCrystalEntity var1) {
      Vec3d var2 = GC.player.getEyePos();
      Vec3d var3 = var2.add(GC.player.getRotationVec(1.0F).multiply(3.0));
      EntityHitResult var4 = ProjectileUtil.getEntityCollision(GC.world, GC.player, var2, var3, new Box(var2, var3).expand(1.0), var1x -> var1x == var1, 0.3F);
      if (var4 != null) {
         return true;
      }

      BlockHitResult var5 = GC.world.raycast(new RaycastContext(var2, var3, ShapeType.OUTLINE, FluidHandling.NONE, GC.player));
      return var5.getType() == Type.BLOCK && var5.getBlockPos().equals(var1.getBlockPos().down());
   }

   private CrystalOptimizer() {
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (__avt == 23070) {
         if (GC.player != null && GC.world != null && GC.interactionManager != null) {
            this.Illl11I1IlIIl1Il1IIIlI11Il1 = this.lIll1lll1lI1I();
            if (this.Illl11I1IlIIl1Il1IIIlI11Il1 != null && GC.options.useKey.isPressed()) {
               GC.itemUseCooldown = 0;
               GC.interactionManager.attackEntity(GC.player, this.Illl11I1IlIIl1Il1IIIlI11Il1);
               GC.player.swingHand(Hand.MAIN_HAND);
            }
         } else {
            this.Illl11I1IlIIl1Il1IIIlI11Il1 = null;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private EndCrystalEntity lIll1lll1lI1I() {
      for (Entity var2 : GC.world.getEntities()) {
         if (var2 instanceof EndCrystalEntity var3
            && !(GC.player.distanceTo(var3) > 3.0)
            && this.I1lIIII1III1lIlIl1l(var3)
            && (!this.protectValuableDrops.isEnabled() || !this.I1lll11Il1l1lIllIll(var3.getBlockPos()))) {
            return var3;
         }
      }

      return null;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
