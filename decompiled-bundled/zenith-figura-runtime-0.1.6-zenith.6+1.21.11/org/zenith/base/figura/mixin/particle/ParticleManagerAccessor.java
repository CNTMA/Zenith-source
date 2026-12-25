package org.zenith.base.figura.mixin.particle;

import net.minecraft.class_2394;
import net.minecraft.class_702;
import net.minecraft.class_703;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(class_702.class)
public interface ParticleManagerAccessor {
   @Invoker("method_3055")
   <T extends class_2394> class_703 figura$createParticle(T var1, double var2, double var4, double var6, double var8, double var10, double var12);
}
