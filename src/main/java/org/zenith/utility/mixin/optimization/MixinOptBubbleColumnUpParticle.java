package org.zenith.utility.mixin.optimization;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.particle.BubbleColumnUpParticle;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.fluid.FluidState;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.zenith.I11IlIIlI11l111lIIlIl1lIl;
import org.zenith.lIlIlI1l11lI1ll1lIll1I;

@Mixin(BubbleColumnUpParticle.class)
public abstract class MixinOptBubbleColumnUpParticle {
   @WrapOperation(
      method = "tick()zoomSetting",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/world/ClientWorld;getFluidState(Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/fluid/FluidState;"
      )
   )
   private FluidState zenith$cachedFluid(ClientWorld var1, BlockPos var2, Operation<FluidState> var3) {
      if (!I11IlIIlI11l111lIIlIl1lIl.Ik) {
         return (FluidState)var3.call(new Object[]{var1, var2});
      }

      FluidState var4 = lIlIlI1l11lI1ll1lIll1I.l1lll11l1l(var1, var2);
      if (var4 == null) {
         var4 = (FluidState)var3.call(new Object[]{var1, var2});
         lIlIlI1l11lI1ll1lIll1I.II1Il11l111II11IIl(var2, var4);
      }

      return var4;
   }
}
