package org.zenith.base.figura.mixin;

import net.minecraft.class_1702;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(class_1702.class)
public interface HungerManagerAccessor {
   @Accessor("field_7752")
   float figura$getExhaustion();
}
