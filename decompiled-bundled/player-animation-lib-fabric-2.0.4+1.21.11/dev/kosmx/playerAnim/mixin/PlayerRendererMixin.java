package dev.kosmx.playerAnim.mixin;

import dev.kosmx.playerAnim.api.PartKey;
import dev.kosmx.playerAnim.api.TransformType;
import dev.kosmx.playerAnim.api.firstPerson.FirstPersonMode;
import dev.kosmx.playerAnim.core.util.Vec3f;
import dev.kosmx.playerAnim.impl.IAnimatedPlayer;
import dev.kosmx.playerAnim.impl.IPlayerAnimationState;
import dev.kosmx.playerAnim.impl.animation.AnimationApplier;
import net.minecraft.class_10055;
import net.minecraft.class_1007;
import net.minecraft.class_11890;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_591;
import net.minecraft.class_7833;
import net.minecraft.class_922;
import net.minecraft.class_5617.class_5618;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_1007.class)
public abstract class PlayerRendererMixin extends class_922<class_11890, class_10055, class_591> {
   public PlayerRendererMixin(class_5618 context, class_591 entityModel, float f, Void v) {
      super(context, entityModel, f);
   }

   @Inject(method = "method_62604(Lnet/minecraft/class_11890;Lnet/minecraft/class_10055;F)V", at = @At("HEAD"))
   private void modifyRenderState(class_11890 avatar, class_10055 avatarRenderState, float f, CallbackInfo ci) {
      IPlayerAnimationState state = (IPlayerAnimationState)avatarRenderState;
      if (avatar instanceof IAnimatedPlayer player) {
         AnimationApplier animation = player.playerAnimator_getAnimation();
         animation.setTickDelta(f);
         state.playerAnimator$setAnimationApplier(AnimationApplier.snapshot(player.playerAnimator$getAnimationStack(), f));
      } else {
         state.playerAnimator$setAnimationApplier(AnimationApplier.EMPTY);
      }

      state.playerAnimator$setLocalPlayer(avatar == class_310.method_1551().field_1724);
   }

   @Inject(method = "method_4212(Lnet/minecraft/class_10055;Lnet/minecraft/class_4587;FF)V", at = @At("RETURN"))
   private void applyBodyTransforms(class_10055 avatarRenderState, class_4587 matrixStack, float f, float g, CallbackInfo ci) {
      AnimationApplier animationPlayer = ((IPlayerAnimationState)avatarRenderState).playerAnimator$getAnimationApplier();
      if (animationPlayer.isActive()) {
         Vec3f vec3e = animationPlayer.get3DTransform(PartKey.BODY, TransformType.SCALE, new Vec3f(1.0F, 1.0F, 1.0F));
         matrixStack.method_22905(vec3e.getX(), vec3e.getY(), vec3e.getZ());
         Vec3f vec3d = animationPlayer.get3DTransform(PartKey.BODY, TransformType.POSITION, Vec3f.ZERO);
         matrixStack.method_22904(vec3d.getX().floatValue(), vec3d.getY().floatValue() + 0.7, vec3d.getZ().floatValue());
         Vec3f vec3f = animationPlayer.get3DTransform(PartKey.BODY, TransformType.ROTATION, Vec3f.ZERO);
         matrixStack.method_22907(class_7833.field_40718.rotation(vec3f.getZ()));
         matrixStack.method_22907(class_7833.field_40716.rotation(vec3f.getY()));
         matrixStack.method_22907(class_7833.field_40714.rotation(vec3f.getX()));
         matrixStack.method_22904(0.0, -0.7, 0.0);
      }
   }

   @Inject(method = "method_62604(Lnet/minecraft/class_11890;Lnet/minecraft/class_10055;F)V", at = @At("TAIL"))
   private void extractRenderState(class_11890 avatar, class_10055 avatarRenderState, float f, CallbackInfo ci) {
      IPlayerAnimationState state = (IPlayerAnimationState)avatarRenderState;
      boolean camera = avatar == class_310.method_1551().method_1560();
      state.playerAnimator$setCameraEntity(camera);
      state.playerAnimator$setFirstPersonPass(camera && FirstPersonMode.isFirstPersonPass());
   }
}
