package org.zenith;

import texture2.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import java.util.ArrayList;
import java.util.Locale;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.text.Text;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import org.mozilla.javascript.Scriptable;

public final class l1II1lIIlII {
   private static final float[] lllIIlI1I1l1I1II11IIlll1 = new float[]{1.0F};
   private static final int __avt = __aetherealVaultGate();

   private l1II1lIIlII() {
   }

   static Scriptable II1Il11l111II11IIl(Scriptable var0, Box var1) {
      return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0)
         .l1I1IlllIlI("x1", var1.minX)
         .l1I1IlllIlI("y1", var1.minY)
         .l1I1IlllIlI("z1", var1.minZ)
         .l1I1IlllIlI("x2", var1.maxX)
         .l1I1IlllIlI("y2", var1.maxY)
         .l1I1IlllIlI("z2", var1.maxZ)
         .l1I1IlllIlI("width", var1.getLengthX())
         .l1I1IlllIlI("height", var1.getLengthY())
         .l1I1IlllIlI("depth", var1.getLengthZ())
         .ll11Il1II1III1lIll11ll11lIIl();
   }

   public static Object II1Il11l111II11IIl(Scriptable var0, BlockPos var1) {
      if (mc().world == null) {
         org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var6 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0)
            .l1I1IlllIlI("id", "minecraft:air")
            .l1I1IlllIlI("x", (double)var1.getX())
            .l1I1IlllIlI("y", (double)var1.getY())
            .l1I1IlllIlI("z", (double)var1.getZ())
            .l1I1IlllIlI("air", true)
            .l1I1IlllIlI("liquid", false)
            .l1I1IlllIlI("solid", false)
            .l1I1IlllIlI("replaceable", true)
            .l1I1IlllIlI("full", false)
            .l1I1IlllIlI("hardness", 0.0)
            .l1I1IlllIlI("luminance", 0.0)
            .l1I1IlllIlI("properties", org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0).ll11Il1II1III1lIll11ll11lIIl());
         var6.II1Il11l111II11IIl("is", var0x -> matches("minecraft:air", org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, "")));
         var6.II1Il11l111II11IIl("toString", var0x -> "minecraft:air");
         var6.II1Il11l111II11IIl("valueOf", var0x -> "minecraft:air");
         return var6.ll11Il1II1III1lIll11ll11lIIl();
      } else {
         BlockState var2 = mc().world.getBlockState(var1);
         String var3 = Registries.BLOCK.getId(var2.getBlock()).toString();
         org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var4 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0)
            .l1I1IlllIlI("id", var3)
            .l1I1IlllIlI("x", (double)var1.getX())
            .l1I1IlllIlI("y", (double)var1.getY())
            .l1I1IlllIlI("z", (double)var1.getZ())
            .l1I1IlllIlI("air", var2.isAir())
            .l1I1IlllIlI("liquid", !var2.getFluidState().isEmpty())
            .l1I1IlllIlI("solid", var2.isSolidBlock(mc().world, var1))
            .l1I1IlllIlI("replaceable", var2.isReplaceable())
            .l1I1IlllIlI("full", var2.isFullCube(mc().world, var1))
            .l1I1IlllIlI("hardness", (double)var2.getHardness(mc().world, var1))
            .l1I1IlllIlI("luminance", (double)var2.getLuminance());
         var4.II1Il11l111II11IIl("is", var1x -> matches(var3, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, "")));
         var4.II1Il11l111II11IIl("toString", var1x -> var3);
         var4.II1Il11l111II11IIl("valueOf", var1x -> var3);
         org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var5 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0);
         var2.getEntries().forEach((var1x, var2x) -> var5.l1I1IlllIlI(var1x.getName(), String.valueOf(var2x).toLowerCase(Locale.ROOT)));
         var4.l1I1IlllIlI("properties", var5.ll11Il1II1III1lIll11ll11lIIl());
         return var4.ll11Il1II1III1lIll11ll11lIIl();
      }
   }

   static void Il1II11Ill1Il11l1llIl11lIIIIl(float var0) {
      if (__avt == 23070) {
         lllIIlI1I1l1I1II11IIlll1[0] = var0;
      } else {
         throw new IllegalStateException();
      }
   }

   static Object II1Il11l111II11IIl(Scriptable var0, HitResult var1) {
      if (var1 != null && var1.getType() != Type.MISS) {
         Vec3d var2 = var1.getPos();
         org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var3 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0)
            .l1I1IlllIlI("pos", org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0, var2.x, var2.y, var2.z));
         if (var1 instanceof BlockHitResult var4) {
            var3.l1I1IlllIlI("type", "block");
            var3.l1I1IlllIlI("side", var4.getSide().asString());
            var3.l1I1IlllIlI("block", II1Il11l111II11IIl(var0, var4.getBlockPos()));
         } else if (var1 instanceof EntityHitResult var5) {
            var3.l1I1IlllIlI("type", "entity");
            var3.l1I1IlllIlI("entity", II1Il11l111II11IIl(var0, var5.getEntity()));
         }

         return var3.ll11Il1II1III1lIll11ll11lIIl();
      } else {
         return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0).l1I1IlllIlI("type", "miss").ll11Il1II1III1lIll11ll11lIIl();
      }
   }

   static float l1IIl11I1l11l1I1lI111I1IIII() {
      if (__avt == 23070) {
         return lllIIlI1I1l1I1II11IIlll1[0];
      } else {
         throw new IllegalStateException();
      }
   }

   static HitResult II1Il11l111II11IIl(Vec3d var0, Vec3d var1, boolean var2) {
      return mc().world != null && mc().player != null
         ? mc().world.raycast(new RaycastContext(var0, var1, ShapeType.OUTLINE, var2 ? FluidHandling.ANY : FluidHandling.NONE, mc().player))
         : null;
   }

   static boolean matches(String var0, String var1) {
      if (var1 != null && !var1.isEmpty()) {
         String var2 = var1.toLowerCase(Locale.ROOT);
         return var0.equals(var2) || var0.equals("minecraft:" + var2);
      } else {
         return false;
      }
   }

   public static Object II1Il11l111II11IIl(Scriptable var0, Entity var1) {
      if (var1 == null) {
         return null;
      }

      LivingEntity var2 = var1 instanceof LivingEntity var3 ? var3 : null;
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var4 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0);
      var4.II1Il11l111II11IIl("id", var1x -> (double)var1.getId());
      var4.II1Il11l111II11IIl("name", var1x -> var1.getName().getString());
      var4.II1Il11l111II11IIl("displayName", var1x -> var1.getDisplayName() == null ? var1.getName().getString() : var1.getDisplayName().getString());
      var4.II1Il11l111II11IIl("type", var1x -> Registries.ENTITY_TYPE.getId(var1.getType()).toString());
      var4.II1Il11l111II11IIl("uuid", var1x -> var1.getUuidAsString());
      var4.II1Il11l111II11IIl("x", var1x -> var1.getX());
      var4.II1Il11l111II11IIl("y", var1x -> var1.getY());
      var4.II1Il11l111II11IIl("z", var1x -> var1.getZ());
      var4.II1Il11l111II11IIl("pos", var2x -> org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0, var1.getX(), var1.getY(), var1.getZ()));
      var4.II1Il11l111II11IIl("prevPos", var2x -> org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0, var1.lastX, var1.lastY, var1.lastZ));
      var4.II1Il11l111II11IIl(
         "renderPos",
         var2x -> {
            float var3x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2x, 0)
               ? (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2x, 0, 1.0)
               : l1IIl11I1l11l1I1lI111I1IIII();
            return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(
               var0,
               var1.lastX + (var1.getX() - var1.lastX) * var3x,
               var1.lastY + (var1.getY() - var1.lastY) * var3x,
               var1.lastZ + (var1.getZ() - var1.lastZ) * var3x
            );
         }
      );
      var4.II1Il11l111II11IIl("velocity", var2x -> {
         Vec3d var3x = var1.getVelocity();
         return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0, var3x.x, var3x.y, var3x.z);
      });
      var4.II1Il11l111II11IIl("yaw", var1x -> (double)var1.getYaw());
      var4.II1Il11l111II11IIl("pitch", var1x -> (double)var1.getPitch());
      var4.II1Il11l111II11IIl("headYaw", var1x -> (double)var1.getHeadYaw());
      var4.II1Il11l111II11IIl("eyeY", var1x -> var1.getEyeY());
      var4.II1Il11l111II11IIl("width", var1x -> (double)var1.getWidth());
      var4.II1Il11l111II11IIl("height", var1x -> (double)var1.getHeight());
      var4.II1Il11l111II11IIl("box", var2x -> II1Il11l111II11IIl(var0, var1.getBoundingBox()));
      var4.II1Il11l111II11IIl("alive", var1x -> var1.isAlive() && !var1.isRemoved());
      var4.II1Il11l111II11IIl("isPlayer", var1x -> var1 instanceof PlayerEntity);
      var4.II1Il11l111II11IIl("isLiving", var1x -> var2 != null);
      var4.II1Il11l111II11IIl("isSelf", var1x -> var1 == mc().player);
      var4.II1Il11l111II11IIl("isFriend", var1x -> var1 instanceof PlayerEntity && II1Il11l111II11IIl.l1I1IlllIlI().l1IIIIl1lII1IlIIIll1().l1I1IlllIlI(var1));
      var4.II1Il11l111II11IIl("onGround", var1x -> var1.isOnGround());
      var4.II1Il11l111II11IIl("sneaking", var1x -> var1.isSneaking());
      var4.II1Il11l111II11IIl("sprinting", var1x -> var1.isSprinting());
      var4.II1Il11l111II11IIl("invisible", var1x -> var1.isInvisible());
      var4.II1Il11l111II11IIl("onFire", var1x -> var1.isOnFire());
      var4.II1Il11l111II11IIl("inWater", var1x -> var1.isTouchingWater());
      var4.II1Il11l111II11IIl("glowing", var1x -> var1.isGlowing());
      var4.II1Il11l111II11IIl("fallDistance", var1x -> var1.fallDistance);
      var4.II1Il11l111II11IIl("age", var1x -> (double)var1.age);
      var4.II1Il11l111II11IIl("distance", var1x -> mc().player == null ? 0.0 : mc().player.distanceTo(var1));
      var4.II1Il11l111II11IIl(
         "distanceTo",
         var1x -> Math.sqrt(
            var1.squaredDistanceTo(
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, 0.0),
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, 0.0),
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 2, 0.0)
            )
         )
      );
      var4.II1Il11l111II11IIl("canSee", var1x -> mc().player != null && mc().player.canSee(var1));
      var4.II1Il11l111II11IIl("health", var1x -> var2 == null ? 0.0 : var2.getHealth());
      var4.II1Il11l111II11IIl("maxHealth", var1x -> var2 == null ? 0.0 : var2.getMaxHealth());
      var4.II1Il11l111II11IIl("absorption", var1x -> var2 == null ? 0.0 : var2.getAbsorptionAmount());
      var4.II1Il11l111II11IIl("armor", var1x -> var2 == null ? 0.0 : var2.getArmor());
      var4.II1Il11l111II11IIl("hurtTime", var1x -> var2 == null ? 0.0 : var2.hurtTime);
      var4.II1Il11l111II11IIl("gliding", var1x -> var2 != null && var2.isGliding());
      var4.II1Il11l111II11IIl("usingItem", var1x -> var2 != null && var2.isUsingItem());
      var4.II1Il11l111II11IIl("blocking", var1x -> var2 != null && var2.isBlocking());
      var4.II1Il11l111II11IIl("mainHand", var2x -> var2 == null ? l1I1IlllIlI(var0, ItemStack.EMPTY) : l1I1IlllIlI(var0, var2.getMainHandStack()));
      var4.II1Il11l111II11IIl("offHand", var2x -> var2 == null ? l1I1IlllIlI(var0, ItemStack.EMPTY) : l1I1IlllIlI(var0, var2.getOffHandStack()));
      var4.II1Il11l111II11IIl("armorItems", var2x -> {
         ArrayList var3x = new ArrayList();
         if (var2 != null) {
            for (EquipmentSlot var7 : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
               var3x.add(l1I1IlllIlI(var0, var2.getEquippedStack(var7)));
            }
         }

         return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0, var3x);
      });
      var4.II1Il11l111II11IIl("effects", var2x -> {
         ArrayList var3x = new ArrayList();
         if (var2 != null) {
            for (StatusEffectInstance var5 : var2.getStatusEffects()) {
               var3x.add(II1Il11l111II11IIl(var0, var5));
            }
         }

         return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0, var3x);
      });
      var4.II1Il11l111II11IIl("ping", var1x -> {
         if (var1 instanceof PlayerEntity && mc().getNetworkHandler() != null) {
            PlayerListEntry var2x = mc().getNetworkHandler().getPlayerListEntry(var1.getUuid());
            return var2x == null ? 0.0 : var2x.getLatency();
         } else {
            return 0.0;
         }
      });
      return var4.ll11Il1II1III1lIll11ll11lIIl();
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   static Scriptable II1Il11l111II11IIl(Scriptable var0, StatusEffectInstance var1) {
      return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0)
         .l1I1IlllIlI("id", var1.getEffectType().getIdAsString())
         .l1I1IlllIlI("level", var1.getAmplifier() + 1.0)
         .l1I1IlllIlI("amplifier", (double)var1.getAmplifier())
         .l1I1IlllIlI("duration", (double)var1.getDuration())
         .l1I1IlllIlI("ambient", var1.isAmbient())
         .ll11Il1II1III1lIll11ll11lIIl();
   }

   private static Scriptable IllI1l1l1(Scriptable var0, StatusEffectInstance var1) {
      return null;
   }

   public static Object l1I1IlllIlI(Scriptable var0, ItemStack var1) {
      ItemStack var2 = var1 == null ? ItemStack.EMPTY : var1;
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var3 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0);
      String var4 = Registries.ITEM.getId(var2.getItem()).toString();
      var3.l1I1IlllIlI("empty", var2.isEmpty());
      var3.l1I1IlllIlI("id", var4);
      var3.l1I1IlllIlI("count", (double)var2.getCount());
      var3.l1I1IlllIlI("name", var2.isEmpty() ? "" : var2.getName().getString());
      var3.II1Il11l111II11IIl("is", var1x -> matches(var4, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, "")));
      var3.II1Il11l111II11IIl("details", var2x -> I1IIl1lllI1111I1ll.II1Il11l111II11IIl(var0, var2));
      var3.II1Il11l111II11IIl("toString", var1x -> var4);
      if (var2.isEmpty()) {
         return var3.ll11Il1II1III1lIll11ll11lIIl();
      }

      var3.l1I1IlllIlI("maxCount", (double)var2.getMaxCount());
      var3.l1I1IlllIlI("damage", (double)var2.getDamage());
      var3.l1I1IlllIlI("maxDamage", (double)var2.getMaxDamage());
      var3.l1I1IlllIlI("durability", var2.getMaxDamage() <= 0 ? 1.0 : 1.0 - (double)var2.getDamage() / var2.getMaxDamage());
      var3.l1I1IlllIlI("damageable", var2.isDamageable());
      var3.l1I1IlllIlI("stackable", var2.isStackable());
      var3.l1I1IlllIlI("food", var2.get(DataComponentTypes.FOOD) != null);
      var3.l1I1IlllIlI("block", var2.getItem() instanceof BlockItem);
      var3.l1I1IlllIlI("customName", var2.get(DataComponentTypes.CUSTOM_NAME) != null);
      var3.l1I1IlllIlI("cooldown", mc().player != null && mc().player.getItemCooldownManager().isCoolingDown(var2));
      ArrayList var5 = new ArrayList();
      LoreComponent var6 = (LoreComponent)var2.get(DataComponentTypes.LORE);
      if (var6 != null) {
         for (Text var8 : var6.lines()) {
            if (var5.size() >= 64) {
               break;
            }

            var5.add(var8.getString());
         }
      }

      var3.l1I1IlllIlI("lore", org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0, var5));
      ArrayList var10 = new ArrayList();

      for (Entry var9 : var2.getEnchantments().getEnchantmentEntries()) {
         var10.add(
            org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0)
               .l1I1IlllIlI("id", ((RegistryEntry)var9.getKey()).getIdAsString())
               .l1I1IlllIlI("level", (double)var9.getIntValue())
               .ll11Il1II1III1lIll11ll11lIIl()
         );
      }

      var3.l1I1IlllIlI("enchants", org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0, var10));
      var3.II1Il11l111II11IIl("enchant", var1x -> {
         String var2x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, "");

         for (Entry var4x : var2.getEnchantments().getEnchantmentEntries()) {
            if (matches(((RegistryEntry)var4x.getKey()).getIdAsString(), var2x)) {
               return (double)var4x.getIntValue();
            }
         }

         return 0.0;
      });
      return var3.ll11Il1II1III1lIll11ll11lIIl();
   }

   static MinecraftClient mc() {
      return MinecraftClient.getInstance();
   }
}
