package dev.kosmx.playerAnim.mixin;

import dev.kosmx.playerAnim.api.PartKey;
import dev.kosmx.playerAnim.api.TransformType;
import dev.kosmx.playerAnim.core.util.Vec3f;
import dev.kosmx.playerAnim.impl.IPlayerAnimationState;
import dev.kosmx.playerAnim.impl.animation.AnimationApplier;
import net.minecraft.class_10055;
import net.minecraft.class_630;
import net.minecraft.class_9950;
import org.joml.Quaternionf;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_9950.class)
public class CapeModelMixin {
   @Shadow
   @Final
   private class_630 field_52927;

   @Inject(method = "method_62110(Lnet/minecraft/class_10055;)V", at = @At("RETURN"))
   private void playerAnimator$animateCape(class_10055 avatarRenderState, CallbackInfo ci) {
      AnimationApplier emote = ((IPlayerAnimationState)avatarRenderState).playerAnimator$getAnimationApplier();
      if (emote.isActive()) {
         Vec3f position = emote.get3DTransform(PartKey.CAPE, TransformType.POSITION, Vec3f.ZERO);
         Vec3f rotation = emote.get3DTransform(PartKey.CAPE, TransformType.ROTATION, Vec3f.ZERO);
         Vec3f scale = emote.get3DTransform(PartKey.CAPE, TransformType.SCALE, Vec3f.ONE);
         this.field_52927.field_3657 = -position.getX();
         this.field_52927.field_3656 = position.getY();
         this.field_52927.field_3655 = 2.0F - position.getZ();
         this.field_52927.method_33425(0.0F, (float) Math.PI, 0.0F);
         this.field_52927.method_62132(new Quaternionf().rotationZYX(rotation.getZ(), rotation.getY(), rotation.getX()));
         this.field_52927.field_37938 = scale.getX();
         this.field_52927.field_37939 = scale.getY();
         this.field_52927.field_37940 = scale.getZ();
      }
   }
}
