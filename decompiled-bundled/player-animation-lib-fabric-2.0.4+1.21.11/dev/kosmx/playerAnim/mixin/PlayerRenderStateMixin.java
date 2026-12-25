package dev.kosmx.playerAnim.mixin;

import dev.kosmx.playerAnim.impl.IPlayerAnimationState;
import dev.kosmx.playerAnim.impl.animation.AnimationApplier;
import net.minecraft.class_10055;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(class_10055.class)
public class PlayerRenderStateMixin implements IPlayerAnimationState {
   @Unique
   boolean playerAnimator$isLocalPlayer = false;
   @Unique
   boolean playerAnimator$isCameraEntity = false;
   @Unique
   boolean playerAnimator$isFirstPersonPass = false;
   @Unique
   AnimationApplier playerAnimator$animationApplier = AnimationApplier.EMPTY;

   @Override
   public boolean playerAnimator$isLocalPlayer() {
      return this.playerAnimator$isLocalPlayer;
   }

   @Override
   public void playerAnimator$setLocalPlayer(boolean value) {
      this.playerAnimator$isLocalPlayer = value;
   }

   @Override
   public boolean playerAnimator$isCameraEntity() {
      return this.playerAnimator$isCameraEntity;
   }

   @Override
   public void playerAnimator$setCameraEntity(boolean value) {
      this.playerAnimator$isCameraEntity = value;
   }

   @Override
   public boolean playerAnimator$isFirstPersonPass() {
      return this.playerAnimator$isFirstPersonPass;
   }

   @Override
   public void playerAnimator$setFirstPersonPass(boolean value) {
      this.playerAnimator$isFirstPersonPass = value;
   }

   @Override
   public void playerAnimator$setAnimationApplier(AnimationApplier value) {
      this.playerAnimator$animationApplier = value;
   }

   @NotNull
   @Override
   public AnimationApplier playerAnimator$getAnimationApplier() {
      return this.playerAnimator$animationApplier;
   }
}
