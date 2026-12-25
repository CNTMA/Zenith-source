package org.zenith.utility.mixin.input;

import net.minecraft.client.input.Input;
import net.minecraft.util.math.Vec2f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.zenith.IlIll11I1lll1II1llI1I1II;

@Mixin(Input.class)
public abstract class MixinInput implements IlIll11I1lll1II1llI1I1II.II1Il11l111II11IIl {
   @Shadow
   protected Vec2f movementVector;

   @Override
   public void zenith$setMovementVector(Vec2f var1) {
      this.movementVector = var1;
   }
}
