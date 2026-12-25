package org.zenith.base.figura.mixin.gui;

import net.minecraft.class_1309;
import net.minecraft.class_332;
import net.minecraft.class_490;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.zenith.base.figura.model.rendering.EntityRenderMode;
import org.zenith.base.figura.render.FiguraGuiRenderContext;

@Mixin(value = class_490.class, priority = 999)
public abstract class InventoryScreenMixin {
   @Inject(method = "method_2486(Lnet/minecraft/class_332;IIIIIFFFLnet/minecraft/class_1309;)V", at = @At("HEAD"))
   private static void figura$markInventoryRender(
      class_332 var0, int var1, int var2, int var3, int var4, int var5, float var6, float var7, float var8, class_1309 var9, CallbackInfo var10
   ) {
      FiguraGuiRenderContext.mark(var9, EntityRenderMode.MINECRAFT_GUI);
   }
}
