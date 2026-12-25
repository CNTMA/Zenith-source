package org.zenith.base.figura.mixin.render.layers.elytra;

import net.minecraft.class_563;
import net.minecraft.class_630;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(class_563.class)
public interface ElytraModelAccessor {
   @Accessor("field_3365")
   class_630 getLeftWing();

   @Accessor("field_27412")
   class_630 getRightWing();
}
