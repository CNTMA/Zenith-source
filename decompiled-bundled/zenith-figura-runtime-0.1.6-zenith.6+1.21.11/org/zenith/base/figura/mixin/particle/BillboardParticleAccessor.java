package org.zenith.base.figura.mixin.particle;

import net.minecraft.class_3940;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(class_3940.class)
public interface BillboardParticleAccessor {
   @Accessor("field_17867")
   void figura$setScale(float var1);

   @Accessor("field_62633")
   float figura$getRed();

   @Accessor("field_62634")
   float figura$getGreen();

   @Accessor("field_62635")
   float figura$getBlue();

   @Accessor("field_62636")
   float figura$getAlpha();

   @Invoker("method_74308")
   void figura$setAlpha(float var1);
}
