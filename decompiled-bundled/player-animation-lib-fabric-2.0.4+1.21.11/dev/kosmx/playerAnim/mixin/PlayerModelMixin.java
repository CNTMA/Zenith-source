package dev.kosmx.playerAnim.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import dev.kosmx.playerAnim.api.PartKey;
import dev.kosmx.playerAnim.api.firstPerson.FirstPersonConfiguration;
import dev.kosmx.playerAnim.api.firstPerson.FirstPersonMode;
import dev.kosmx.playerAnim.impl.IMutableModel;
import dev.kosmx.playerAnim.impl.IPlayerAnimationState;
import dev.kosmx.playerAnim.impl.IPlayerModel;
import dev.kosmx.playerAnim.impl.animation.AnimationApplier;
import net.minecraft.class_10055;
import net.minecraft.class_4587;
import net.minecraft.class_572;
import net.minecraft.class_591;
import net.minecraft.class_630;
import org.joml.Quaternionf;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = class_591.class, priority = 2000)
public class PlayerModelMixin extends class_572<class_10055> implements IPlayerModel {
   @Shadow
   @Final
   public class_630 field_3486;
   @Shadow
   @Final
   public class_630 field_3484;
   @Unique
   private boolean firstPersonNext = false;
   @Unique
   private boolean playerAnimator$partsHidden = false;
   @Unique
   private boolean playerAnimator$outerFirstPersonPass = false;

   public PlayerModelMixin(class_630 modelPart) {
      super(modelPart);
   }

   @Inject(method = "method_62110(Lnet/minecraft/class_10055;)V", at = @At("HEAD"))
   private void enterFirstPersonPass(class_10055 avatarRenderState, CallbackInfo ci) {
      this.playerAnimator$outerFirstPersonPass = FirstPersonMode.isFirstPersonPass();
      FirstPersonMode.setFirstPersonPass(((IPlayerAnimationState)avatarRenderState).playerAnimator$isFirstPersonPass());
   }

   @Inject(method = "method_62110(Lnet/minecraft/class_10055;)V", at = @At("RETURN"))
   private void setupPlayerAnimation(class_10055 avatarRenderState, CallbackInfo ci) {
      IPlayerAnimationState state = (IPlayerAnimationState)avatarRenderState;
      if (!this.firstPersonNext && state.playerAnimator$getAnimationApplier().isActive()) {
         AnimationApplier emote = state.playerAnimator$getAnimationApplier();
         ((IMutableModel)this).playerAnimator$setAnimation(emote);
         emote.updatePart(PartKey.HEAD, this.field_3398);
         emote.updatePart(PartKey.RIGHT_ARM, this.field_3401);
         emote.updatePart(PartKey.LEFT_ARM, this.field_27433);
         emote.updatePart(PartKey.RIGHT_LEG, this.field_3392);
         emote.updatePart(PartKey.LEFT_LEG, this.field_3397);
         emote.updatePart(PartKey.TORSO, this.field_3391);
      } else {
         this.firstPersonNext = false;
         ((IMutableModel)this).playerAnimator$setAnimation(AnimationApplier.EMPTY);
      }

      if (state.playerAnimator$isFirstPersonPass()) {
         FirstPersonConfiguration config = state.playerAnimator$getAnimationApplier().getFirstPersonConfiguration();
         this.playerAnimator$setAllPartsVisible(false);
         boolean skipRightArm = !config.isShowRightArm();
         boolean skipLeftArm = !config.isShowLeftArm();
         this.field_3401.field_38456 = skipRightArm;
         this.field_3486.field_38456 = skipRightArm;
         this.field_27433.field_38456 = skipLeftArm;
         this.field_3484.field_38456 = skipLeftArm;
         this.playerAnimator$partsHidden = true;
      } else if (this.playerAnimator$partsHidden) {
         this.playerAnimator$setAllPartsVisible(true);
         this.playerAnimator$partsHidden = false;
      }

      FirstPersonMode.setFirstPersonPass(this.playerAnimator$outerFirstPersonPass);
   }

   @WrapWithCondition(
      method = "method_72859(Lnet/minecraft/class_10055;Lnet/minecraft/class_1306;Lnet/minecraft/class_4587;)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_630;method_22703(Lnet/minecraft/class_4587;)V")
   )
   private boolean translateToHand(class_630 modelPart, class_4587 poseStack) {
      if (!((IMutableModel)this).playerAnimator$getAnimation().isActive()) {
         return true;
      }

      poseStack.method_46416(modelPart.field_3657 / 16.0F, modelPart.field_3656 / 16.0F, modelPart.field_3655 / 16.0F);
      if (modelPart.field_3654 != 0.0F || modelPart.field_3675 != 0.0F || modelPart.field_3674 != 0.0F) {
         poseStack.method_22907(new Quaternionf().rotationZYX(modelPart.field_3674, modelPart.field_3675, modelPart.field_3654));
      }

      poseStack.method_22904(0.0, (modelPart.field_37939 - 1.0F) * 0.609375, (modelPart.field_37940 - 1.0F) * 0.0625);
      return false;
   }

   @Unique
   private void playerAnimator$setAllPartsVisible(boolean visible) {
      boolean skip = !visible;
      this.field_3398.method_32088().forEach(p -> p.field_38456 = skip);
      this.field_3391.method_32088().forEach(p -> p.field_38456 = skip);
      this.field_3397.method_32088().forEach(p -> p.field_38456 = skip);
      this.field_3392.method_32088().forEach(p -> p.field_38456 = skip);
      this.field_3401.method_32088().forEach(p -> p.field_38456 = skip);
      this.field_27433.method_32088().forEach(p -> p.field_38456 = skip);
   }

   @Override
   public void playerAnimator_prepForFirstPersonRender() {
      this.firstPersonNext = true;
   }
}
