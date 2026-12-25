package org.zenith.utility.mixin.scripting;

import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.entity.EntityRenderManager;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.zenith.I1IlII1l1II1lI;

@Mixin(EntityRenderManager.class)
public abstract class MixinScriptEntityRender {
   @Inject(method = "shouldRender(Lnet/minecraft/entity/Entity;Lnet/minecraft/client/render/Frustum;DDD)Z", at = @At("HEAD"), cancellable = true)
   private <E extends Entity> void zenith$scriptHidden(E var1, Frustum var2, double var3, double var5, double var7, CallbackInfoReturnable<Boolean> var9) {
      if (I1IlII1l1II1lI.lIl11I1111lIll1lIll(var1.getId())) {
         var9.setReturnValue(false);
      }
   }
}
