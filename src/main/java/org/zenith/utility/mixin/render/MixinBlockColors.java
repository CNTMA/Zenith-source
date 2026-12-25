package org.zenith.utility.mixin.render;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.block.BlockState;
import net.minecraft.client.color.block.BlockColors;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockRenderView;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.zenith.III1l1lIl1lI1Il11l1;
import org.zenith.IIIlI1lI11l1111IlIl11;
import org.zenith.client.modules.impl.render.WorldSeasons;

@Mixin(BlockColors.class)
public class MixinBlockColors {
   @ModifyReturnValue(
      method = "method_1687(Lnet/minecraft/block/BlockState;Lnet/minecraft/world/BlockRenderView;Lnet/minecraft/util/math/BlockPos;I)I",
      at = @At("RETURN")
   )
   private static int zenith$seasonBirch(int var0, BlockState var1, @Nullable BlockRenderView var2, @Nullable BlockPos var3, int var4) {
      III1l1lIl1lI1Il11l1 var5 = WorldSeasons.mf.ll1II1I1lIlIIl11lIIIlIllIllll_R1();
      if (var5 == null) {
         return var0;
      }

      double var6 = var3 == null ? 0.0 : var3.getX();
      double var8 = var3 == null ? 0.0 : var3.getZ();
      return IIIlI1lI11l1111IlIl11.II1Il11l111II11IIl(var5, var0, var6, var8);
   }

   @ModifyReturnValue(
      method = "method_1695(Lnet/minecraft/block/BlockState;Lnet/minecraft/world/BlockRenderView;Lnet/minecraft/util/math/BlockPos;I)I",
      at = @At("RETURN")
   )
   private static int zenith$seasonSpruce(int var0, BlockState var1, @Nullable BlockRenderView var2, @Nullable BlockPos var3, int var4) {
      III1l1lIl1lI1Il11l1 var5 = WorldSeasons.mf.ll1II1I1lIlIIl11lIIIlIllIllll_R1();
      return var5 == null ? var0 : IIIlI1lI11l1111IlIl11.l1I1IlllIlI(var5, var0);
   }
}
