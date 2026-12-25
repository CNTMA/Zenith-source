package org.zenith;

import texture2.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.enums.DoubleBlockHalf;
import net.minecraft.registry.Registries;
import net.minecraft.state.property.Properties;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;

public final class l11II1lIlIIIlll11lIII {
   public static volatile boolean enabled = false;
   private static final String[] MV = new String[]{
      "short_grass", "tall_grass", "fern", "large_fern", "dead_bush", "seagrass", "tall_seagrass", "short_dry_grass", "tall_dry_grass", "bush"
   };
   private static final int __avt = __aetherealVaultGate();

   private static float hash(int var0, int var1, int var2) {
      long var3 = var0 * -7046029254386353131L ^ var1 * -4417276706812531889L ^ var2 * 1609587929392839161L;
      var3 ^= var3 >>> 31;
      var3 *= -4658895280553007687L;
      var3 ^= var3 >>> 29;
      return (float)(var3 >>> 40) / 1.6777216E7F;
   }

   private l11II1lIlIIIlll11lIII() {
   }

   public static boolean IllI1l1l1(BlockState var0, BlockPos var1) {
      if (__avt == 23070) {
         if (!enabled || var0 == null || var1 == null) {
            return false;
         }

         if (!CaptchaLogger(var0)) {
            return false;
         }

         int var2 = var1.getY();
         if (var0.contains(Properties.DOUBLE_BLOCK_HALF) && var0.get(Properties.DOUBLE_BLOCK_HALF) == DoubleBlockHalf.UPPER) {
            var2--;
         }

         return hash(var1.getX(), var2, var1.getZ()) < 0.5F;
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static boolean CaptchaLogger(BlockState var0) {
      if (__avt == 23070) {
         return l11II1lIlIIIlll11lIII.II1Il11l111II11IIl.MW.contains(var0.getBlock());
      } else {
         throw new IllegalStateException();
      }
   }

   public static final class II1Il11l111II11IIl {
      private static final Set<Block> MW = build();
      private static final int __avt = __aetherealVaultGate();

      private static Set<Block> build() {
         if (__avt != 23070) {
            throw new IllegalStateException();
         }

         ReferenceOpenHashSet var0 = new ReferenceOpenHashSet();

         for (String var4 : l11II1lIlIIIlll11lIII.MV) {
            Registries.BLOCK.getOptionalValue(Identifier.ofVanilla(var4)).ifPresent(var0::add);
         }

         return var0;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
