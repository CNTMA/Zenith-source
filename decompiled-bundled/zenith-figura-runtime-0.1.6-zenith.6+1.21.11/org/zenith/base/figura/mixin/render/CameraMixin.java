package org.zenith.base.figura.mixin.render;

import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_4184;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.zenith.base.figura.avatar.Avatar;
import org.zenith.base.figura.avatar.AvatarManager;
import org.zenith.base.figura.math.vector.FiguraVec3;
import org.zenith.base.figura.utils.RenderUtils;

@Mixin(class_4184.class)
public abstract class CameraMixin {
   @Shadow
   private float field_18717;
   @Shadow
   private float field_18718;
   @Unique
   private Avatar figura$avatar;

   @Shadow
   protected abstract void method_19325(float var1, float var2);

   @Shadow
   protected abstract void method_19324(float var1, float var2, float var3);

   @Inject(method = "method_19321(Lnet/minecraft/class_1937;Lnet/minecraft/class_1297;ZZF)V", at = @At("HEAD"))
   private void figura$captureAvatar(class_1937 area, class_1297 focusedEntity, boolean thirdPerson, boolean inverseView, float tickDelta, CallbackInfo ci) {
      this.figura$avatar = AvatarManager.getAvatar(focusedEntity);
   }

   @Inject(
      method = "method_19321(Lnet/minecraft/class_1937;Lnet/minecraft/class_1297;ZZF)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_4184;method_19325(FF)V", shift = Shift.AFTER)
   )
   private void figura$setupRot(class_1937 area, class_1297 focusedEntity, boolean thirdPerson, boolean inverseView, float tickDelta, CallbackInfo ci) {
      if (RenderUtils.vanillaModelAndScript(this.figura$avatar)) {
         float x = this.field_18717;
         float y = this.field_18718;
         FiguraVec3 rot = this.figura$avatar.luaRuntime.renderer.cameraRot;
         if (rot != null && rot.notNaN()) {
            x = (float)rot.x;
            y = (float)rot.y;
         }

         FiguraVec3 offset = this.figura$avatar.luaRuntime.renderer.cameraOffsetRot;
         if (offset != null && offset.notNaN()) {
            x += (float)offset.x;
            y += (float)offset.y;
         }

         this.method_19325(y, x);
      }
   }

   @ModifyArg(
      method = "method_19321(Lnet/minecraft/class_1937;Lnet/minecraft/class_1297;ZZF)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_4184;method_19327(DDD)V"),
      index = 0
   )
   private double figura$setupPivotX(double originalX) {
      if (!RenderUtils.vanillaModelAndScript(this.figura$avatar)) {
         return originalX;
      }

      double x = originalX;
      FiguraVec3 piv = this.figura$avatar.luaRuntime.renderer.cameraPivot;
      if (piv != null && piv.notNaN()) {
         x = piv.x;
      }

      FiguraVec3 offset = this.figura$avatar.luaRuntime.renderer.cameraOffsetPivot;
      if (offset != null && offset.notNaN()) {
         x += offset.x;
      }

      return x;
   }

   @ModifyArg(
      method = "method_19321(Lnet/minecraft/class_1937;Lnet/minecraft/class_1297;ZZF)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_4184;method_19327(DDD)V"),
      index = 1
   )
   private double figura$setupPivotY(double originalY) {
      if (!RenderUtils.vanillaModelAndScript(this.figura$avatar)) {
         return originalY;
      }

      double y = originalY;
      FiguraVec3 piv = this.figura$avatar.luaRuntime.renderer.cameraPivot;
      if (piv != null && piv.notNaN()) {
         y = piv.y;
      }

      FiguraVec3 offset = this.figura$avatar.luaRuntime.renderer.cameraOffsetPivot;
      if (offset != null && offset.notNaN()) {
         y += offset.y;
      }

      return y;
   }

   @ModifyArg(
      method = "method_19321(Lnet/minecraft/class_1937;Lnet/minecraft/class_1297;ZZF)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_4184;method_19327(DDD)V"),
      index = 2
   )
   private double figura$setupPivotZ(double originalZ) {
      if (!RenderUtils.vanillaModelAndScript(this.figura$avatar)) {
         return originalZ;
      }

      double z = originalZ;
      FiguraVec3 piv = this.figura$avatar.luaRuntime.renderer.cameraPivot;
      if (piv != null && piv.notNaN()) {
         z = piv.z;
      }

      FiguraVec3 offset = this.figura$avatar.luaRuntime.renderer.cameraOffsetPivot;
      if (offset != null && offset.notNaN()) {
         z += offset.z;
      }

      return z;
   }

   @Inject(method = "method_19321(Lnet/minecraft/class_1937;Lnet/minecraft/class_1297;ZZF)V", at = @At("RETURN"))
   private void figura$setupPos(class_1937 area, class_1297 focusedEntity, boolean thirdPerson, boolean inverseView, float tickDelta, CallbackInfo ci) {
      if (RenderUtils.vanillaModelAndScript(this.figura$avatar)) {
         FiguraVec3 pos = this.figura$avatar.luaRuntime.renderer.cameraPos;
         if (pos != null && pos.notNaN()) {
            this.method_19324((float)(-pos.z), (float)pos.y, (float)(-pos.x));
         }
      }

      this.figura$avatar = null;
   }
}
