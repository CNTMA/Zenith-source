package org.zenith.base.figura.mixin;

import net.minecraft.class_1309;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(class_1309.class)
public interface LivingEntityAccessor {
   @Accessor("field_6282")
   boolean figura$isJumping();

   @Invoker("method_48565")
   void figura$updateWalkAnimation(float var1);
}
