package dev.kosmx.playerAnim.mixin;

import dev.kosmx.playerAnim.api.PartKey;
import dev.kosmx.playerAnim.api.TransformType;
import dev.kosmx.playerAnim.core.util.Vec3f;
import dev.kosmx.playerAnim.impl.IPlayerAnimationState;
import dev.kosmx.playerAnim.impl.animation.AnimationApplier;
import net.minecraft.class_10034;
import net.minecraft.class_11659;
import net.minecraft.class_3883;
import net.minecraft.class_3887;
import net.minecraft.class_4587;
import net.minecraft.class_583;
import net.minecraft.class_979;
import org.joml.Quaternionf;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_979.class)
public abstract class ElytraLayerMixin<S extends class_10034, M extends class_583<S>> extends class_3887<S, M> {
   private ElytraLayerMixin(class_3883<S, M> renderLayerParent, Void v) {
      super(renderLayerParent);
   }

   @Inject(
      method = "method_17161(Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;ILnet/minecraft/class_10034;FF)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_4587;method_46416(FFF)V")
   )
   private void inject(class_4587 poseStack, class_11659 submitNodeCollector, int i, S humanoidRenderState, float f, float g, CallbackInfo ci) {
      if (humanoidRenderState instanceof IPlayerAnimationState animationState) {
         AnimationApplier emote = animationState.playerAnimator$getAnimationApplier();
         if (emote.isActive()) {
            Vec3f translation = emote.get3DTransform(PartKey.TORSO, TransformType.POSITION, Vec3f.ZERO);
            Vec3f rotation = emote.get3DTransform(PartKey.TORSO, TransformType.ROTATION, Vec3f.ZERO);
            translation = emote.get3DTransform(PartKey.CAPE, TransformType.POSITION, translation);
            rotation = emote.get3DTransform(PartKey.CAPE, TransformType.ROTATION, rotation);
            translation = emote.get3DTransform(PartKey.ELYTRA, TransformType.POSITION, translation);
            rotation = emote.get3DTransform(PartKey.ELYTRA, TransformType.ROTATION, rotation);
            poseStack.method_46416(translation.getX() / 16.0F, translation.getY() / 16.0F, translation.getZ() / 16.0F);
            poseStack.method_22907(new Quaternionf().rotateXYZ(rotation.getX(), rotation.getY(), rotation.getZ()));
            Vec3f scale = emote.get3DTransform(PartKey.ELYTRA, TransformType.SCALE, Vec3f.ONE);
            poseStack.method_22905(scale.getX(), scale.getY(), scale.getZ());
         }
      }
   }
}
