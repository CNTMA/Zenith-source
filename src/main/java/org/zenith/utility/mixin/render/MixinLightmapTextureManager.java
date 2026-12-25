package org.zenith.utility.mixin.render;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.render.LightmapTextureManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Slice;
import org.zenith.IIl1111llIIIl1lII1lIlI;
import org.zenith.client.modules.impl.render.WorldVisuals;

@Mixin(LightmapTextureManager.class)
public class MixinLightmapTextureManager {
   @ModifyExpressionValue(
      method = "update(F)zoomSetting",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/network/ClientPlayerEntity;getEffectFadeFactor(Lnet/minecraft/registry/entry/RegistryEntry;F)F"
      )
   )
   private float zenith$darknessFactor(float var1) {
      return var1 > 0.0F ? (float)IIl1111llIIIl1lII1lIlI.II1Il11l111II11IIl(IIl1111llIIIl1lII1lIlI.lI1l1I1I1IlIllI, var1) : var1;
   }

   @ModifyExpressionValue(
      method = "update(F)zoomSetting",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/option/SimpleOption;getValue()Ljava/lang/Object;"),
      slice = @Slice(from = @At(value = "INVOKE", target = "Lnet/minecraft/client/option/GameOptions;getGamma()Lnet/minecraft/client/option/SimpleOption;"))
   )
   private Object injectXRayFullBright(Object var1) {
      if (var1 instanceof Double var2) {
         float var3 = WorldVisuals.mP.lI1IIIlIlI1lIlIIll11II111Il1I();
         Object var4 = var1;
         if (var3 >= 0.0F) {
            var4 = Math.max(var2, var3 * 10.0F);
         }

         if (IIl1111llIIIl1lII1lIlI.lII1l1l1lIlIl1I1III11lI11.active() && var4 instanceof Double var5) {
            var4 = Math.max(0.0, Math.min(15.0, IIl1111llIIIl1lII1lIlI.II1Il11l111II11IIl(IIl1111llIIIl1lII1lIlI.lII1l1l1lIlIl1I1III11lI11, var5)));
         }

         return var4;
      } else {
         return var1;
      }
   }
}
