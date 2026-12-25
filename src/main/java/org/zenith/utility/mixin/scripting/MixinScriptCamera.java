package org.zenith.utility.mixin.scripting;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.zenith.I1IlII1l1II1lI;
import org.zenith.IIl1111llIIIl1lII1lIlI;

@Mixin(GameRenderer.class)
public abstract class MixinScriptCamera {
   @Inject(method = "tiltViewWhenHurt(Lnet/minecraft/client/util/math/MatrixStack;F)zoomSetting", at = @At("HEAD"), cancellable = true)
   private void zenith$hurtCam(MatrixStack var1, float var2, CallbackInfo var3) {
      if (IIl1111llIIIl1lII1lIlI.II1Il11l111II11IIl(IIl1111llIIIl1lII1lIlI.III11Il1l1l)) {
         var3.cancel();
      }
   }

   @Inject(method = "bobView(Lnet/minecraft/client/util/math/MatrixStack;F)zoomSetting", at = @At("HEAD"), cancellable = true)
   private void zenith$viewBob(MatrixStack var1, float var2, CallbackInfo var3) {
      if (IIl1111llIIIl1lII1lIlI.II1Il11l111II11IIl(IIl1111llIIIl1lII1lIlI.I1lIII1lII)) {
         var3.cancel();
      }
   }

   @ModifyExpressionValue(
      method = "renderWorld(Lnet/minecraft/client/render/RenderTickCounter;)zoomSetting",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/network/ClientPlayerEntity;getEffectFadeFactor(Lnet/minecraft/registry/entry/RegistryEntry;F)F"
      )
   )
   private float zenith$nausea(float var1) {
      return var1 > 0.0F ? (float)IIl1111llIIIl1lII1lIlI.II1Il11l111II11IIl(IIl1111llIIIl1lII1lIlI.II1I11lIl1l, var1) : var1;
   }

   @ModifyReturnValue(method = "getFov(Lnet/minecraft/client/render/Camera;FZ)F", at = @At("RETURN"))
   private float zenith$scriptZoom(float var1) {
      float var2 = I1IlII1l1II1lI.lI1llIlIlllIllIlIIllIll1lI11();
      return var2 > 1.001F ? Math.max(1.0F, var1 / var2) : var1;
   }
}
