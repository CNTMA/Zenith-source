package org.zenith.utility.mixin.optimization;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.render.block.entity.state.BlockEntityRenderState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockRenderView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.zenith.I11IlIIlI11l111lIIlIl1lIl;
import org.zenith.Ill1IIlll1IIl1III1l1I11I1;

@Mixin(BlockEntityRenderState.class)
public class MixinOptBlockEntityRenderState {
   @WrapOperation(
      method = "updateBlockEntityRenderState(Lnet/minecraft/block/entity/BlockEntity;Lnet/minecraft/client/render/block/entity/state/BlockEntityRenderState;Lnet/minecraft/client/render/command/ModelCommandRenderer$CrumblingOverlayCommand;)zoomSetting",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/WorldRenderer;getLightmapCoordinates(Lnet/minecraft/world/BlockRenderView;Lnet/minecraft/util/math/BlockPos;)I"
      )
   )
   private static int zenith$cachedLight(BlockRenderView var0, BlockPos var1, Operation<Integer> var2, BlockEntity var3) {
      if (!I11IlIIlI11l111lIIlIl1lIl.In) {
         return (Integer)var2.call(new Object[]{var0, var1});
      }

      Ill1IIlll1IIl1III1l1I11I1.II1Il11l111II11IIl var4 = Ill1IIlll1IIl1III1l1I11I1.IllI1l1l1(var3);
      long var5 = Ill1IIlll1IIl1III1l1I11I1.Hz;
      if (var4.HH != var5) {
         var4.l11l111I1l1Il1llIllI1lI1l11 = (Integer)var2.call(new Object[]{var0, var1});
         var4.HH = var5;
      }

      return var4.l11l111I1l1Il1llIllI1lI1l11;
   }
}
