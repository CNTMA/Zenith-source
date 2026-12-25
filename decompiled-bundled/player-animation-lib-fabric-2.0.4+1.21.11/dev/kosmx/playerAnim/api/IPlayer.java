package dev.kosmx.playerAnim.api;

import dev.kosmx.playerAnim.api.layered.AnimationStack;
import org.jetbrains.annotations.NotNull;

public interface IPlayer {
   @Deprecated(forRemoval = true)
   default AnimationStack getAnimationStack() {
      return this.playerAnimator$getAnimationStack();
   }

   @NotNull
   AnimationStack playerAnimator$getAnimationStack();
}
