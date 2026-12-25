package org.zenith.base.figura.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.class_1297;
import net.minecraft.class_243;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.zenith.base.figura.avatar.Avatar;
import org.zenith.base.figura.avatar.AvatarManager;
import org.zenith.base.figura.math.vector.FiguraVec3;

@Mixin(class_1297.class)
public abstract class EntityMixin {
   @ModifyReturnValue(method = "method_5836(F)Lnet/minecraft/class_243;", at = @At("RETURN"))
   private class_243 figura$offsetEyePosition(class_243 original) {
      Avatar avatar = AvatarManager.getAvatar((class_1297)this);
      if (avatar != null && avatar.luaRuntime != null) {
         FiguraVec3 offset = avatar.luaRuntime.renderer.getEyeOffset();
         return offset != null && offset.notNaN() ? original.method_1019(offset.asVec3()) : original;
      } else {
         return original;
      }
   }
}
