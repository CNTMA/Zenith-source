package org.zenith.utility.mixin.optimization;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.client.render.block.entity.BlockEntityRenderManager;
import net.minecraft.resource.ResourceManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.zenith.I11IlIIlI11l111lIIlIl1lIl;
import org.zenith.Ill1IIlll1IIl1III1l1I11I1;

@Mixin(BlockEntityRenderManager.class)
public class MixinOptBlockEntityRenderManager {
   @WrapOperation(
      method = "getRenderState(Lnet/minecraft/block/entity/BlockEntity;FLnet/minecraft/client/render/command/ModelCommandRenderer$CrumblingOverlayCommand;)Lnet/minecraft/client/render/block/entity/state/BlockEntityRenderState;",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/block/entity/BlockEntityType;supports(Lnet/minecraft/block/BlockState;)Z")
   )
   private boolean zenith$cachedSupports(BlockEntityType<?> var1, BlockState var2, Operation<Boolean> var3, BlockEntity var4) {
      if (!I11IlIIlI11l111lIIlIl1lIl.In) {
         return (Boolean)var3.call(new Object[]{var1, var2});
      }

      Ill1IIlll1IIl1III1l1I11I1.II1Il11l111II11IIl var5 = Ill1IIlll1IIl1III1l1I11I1.IllI1l1l1(var4);
      if (var5.HI != var2) {
         var5.HJ = (Boolean)var3.call(new Object[]{var1, var2});
         var5.HI = var2;
      }

      return var5.HJ;
   }

   @Inject(method = "reload(Lnet/minecraft/resource/ResourceManager;)zoomSetting", at = @At("RETURN"))
   private void zenith$onReload(ResourceManager var1, CallbackInfo var2) {
      Ill1IIlll1IIl1III1l1I11I1.I1l1IIllI111IIllI1llIIll1();
   }
}
