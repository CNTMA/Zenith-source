package dev.kosmx.playerAnim.impl;

import dev.kosmx.playerAnim.core.impl.AnimationProcessor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.Internal;

@Internal
public interface IMutableModel {
   void playerAnimator$setAnimation(@NotNull AnimationProcessor var1);

   @NotNull
   AnimationProcessor playerAnimator$getAnimation();
}
