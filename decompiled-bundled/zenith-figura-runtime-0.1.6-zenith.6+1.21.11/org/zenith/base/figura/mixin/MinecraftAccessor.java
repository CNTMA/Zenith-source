package org.zenith.base.figura.mixin;

import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(class_310.class)
public interface MinecraftAccessor {
   @Invoker("method_54785")
   float figura$getTargetMillisPerTick(float var1);
}
