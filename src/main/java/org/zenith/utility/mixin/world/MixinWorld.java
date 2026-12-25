package org.zenith.utility.mixin.world;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.zenith.l1l11Il1l11IlllIIllI;
import org.zenith.client.modules.impl.render.WorldWeather;

@Mixin(value = World.class, priority = 900)
public abstract class MixinWorld implements l1l11Il1l11IlllIIllI {
   @Shadow
   protected float lastRainGradient;
   @Shadow
   protected float rainGradient;

   @ModifyReturnValue(method = "getRainGradient(F)F", at = @At("RETURN"))
   private float zenith$weatherRain(float var1) {
      if (!(this instanceof ClientWorld)) {
         return var1;
      }

      float var2 = WorldWeather.mY.lI11Il11I111IlIl1ll1111l1l();
      return var2 >= 0.0F ? var2 : var1;
   }

   @ModifyReturnValue(method = "getThunderGradient(F)F", at = @At("RETURN"))
   private float zenith$weatherThunder(float var1) {
      if (!(this instanceof ClientWorld)) {
         return var1;
      }

      float var2 = WorldWeather.mY.I1II11I1lI1III111I();
      return var2 >= 0.0F ? var2 : var1;
   }

   @Override
   public float zenith$realRainGradient(float var1) {
      return MathHelper.lerp(var1, this.lastRainGradient, this.rainGradient);
   }
}
