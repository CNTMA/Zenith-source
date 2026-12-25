package org.zenith.base.figura.mixin.particle;

import net.minecraft.class_703;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(class_703.class)
public interface FiguraParticleAccessor {
   @Accessor("field_3858")
   void figura$setPrevPosX(double var1);

   @Accessor("field_3838")
   void figura$setPrevPosY(double var1);

   @Accessor("field_3856")
   void figura$setPrevPosZ(double var1);

   @Accessor("field_3874")
   double figura$getX();

   @Accessor("field_3854")
   double figura$getY();

   @Accessor("field_3871")
   double figura$getZ();

   @Accessor("field_3852")
   double figura$getVelocityX();

   @Accessor("field_3869")
   double figura$getVelocityY();

   @Accessor("field_3850")
   double figura$getVelocityZ();

   @Accessor("field_3849")
   float figura$getSpacingXZ();

   @Accessor("field_3844")
   float figura$getGravity();

   @Accessor("field_3844")
   void figura$setGravity(float var1);

   @Accessor("field_3862")
   boolean figura$hasPhysics();

   @Accessor("field_3862")
   void figura$setPhysics(boolean var1);
}
