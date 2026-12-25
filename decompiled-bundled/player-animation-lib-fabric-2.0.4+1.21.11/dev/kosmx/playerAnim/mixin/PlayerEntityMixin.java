package dev.kosmx.playerAnim.mixin;

import dev.kosmx.playerAnim.api.layered.AnimationStack;
import dev.kosmx.playerAnim.api.layered.IAnimation;
import dev.kosmx.playerAnim.impl.IAnimatedPlayer;
import dev.kosmx.playerAnim.impl.animation.AnimationApplier;
import dev.kosmx.playerAnim.minecraftApi.PlayerAnimationAccess;
import dev.kosmx.playerAnim.minecraftApi.PlayerAnimationFactory;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1657;
import net.minecraft.class_2960;
import net.minecraft.class_742;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_1657.class)
public abstract class PlayerEntityMixin implements IAnimatedPlayer {
   @Unique
   private final Map<class_2960, IAnimation> playerAnimator$modAnimationData = new HashMap<>();
   @Unique
   private final AnimationStack playerAnimator$animationStack = this.playerAnimator$createAnimationStack();
   @Unique
   private final AnimationApplier playerAnimator$animationApplier = new AnimationApplier(this.playerAnimator$animationStack);

   @Unique
   private AnimationStack playerAnimator$createAnimationStack() {
      AnimationStack stack = new AnimationStack();
      if (class_742.class.isInstance(this)) {
         PlayerAnimationFactory.ANIMATION_DATA_FACTORY.prepareAnimations((class_742)this, stack, this.playerAnimator$modAnimationData);
         PlayerAnimationAccess.REGISTER_ANIMATION_EVENT.invoker().registerAnimation((class_742)this, stack);
      }

      return stack;
   }

   @NotNull
   @Override
   public AnimationStack playerAnimator$getAnimationStack() {
      return this.playerAnimator$animationStack;
   }

   @Override
   public AnimationApplier playerAnimator_getAnimation() {
      return this.playerAnimator$animationApplier;
   }

   @Nullable
   @Override
   public IAnimation playerAnimator_getAnimation(@NotNull class_2960 id) {
      return this.playerAnimator$modAnimationData.get(id);
   }

   @Nullable
   @Override
   public IAnimation playerAnimator_setAnimation(@NotNull class_2960 id, @Nullable IAnimation animation) {
      return animation == null ? this.playerAnimator$modAnimationData.remove(id) : this.playerAnimator$modAnimationData.put(id, animation);
   }

   @Inject(method = "method_5773()V", at = @At("HEAD"))
   private void tick(CallbackInfo ci) {
      if (class_742.class.isInstance(this)) {
         this.playerAnimator$animationStack.tick();
      }
   }
}
