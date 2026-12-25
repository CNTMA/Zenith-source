package dev.kosmx.playerAnim.mixin;

import dev.kosmx.playerAnim.impl.IUpperPartHelper;
import net.minecraft.class_630;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(class_630.class)
public class ModelPartMixin implements IUpperPartHelper {
   @Unique
   private boolean playerAnimator$isUpper = false;

   @Override
   public boolean playerAnimator$isUpperPart() {
      return this.playerAnimator$isUpper;
   }

   @Override
   public void playerAnimator$setUpperPart(boolean bl) {
      this.playerAnimator$isUpper = bl;
   }
}
