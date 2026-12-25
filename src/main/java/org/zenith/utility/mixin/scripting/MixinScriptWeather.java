package org.zenith.utility.mixin.scripting;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.zenith.IIl1111llIIIl1lII1lIlI;

@Mixin(World.class)
public abstract class MixinScriptWeather {
   @ModifyReturnValue(method = "getRainGradient(F)F", at = @At("RETURN"))
   private float zenith$scriptRain(float var1) {
      return IIl1111llIIIl1lII1lIlI.llll11l11l11IlIl1III.active() && this instanceof ClientWorld
         ? (float)Math.max(0.0, Math.min(1.0, IIl1111llIIIl1lII1lIlI.II1Il11l111II11IIl(IIl1111llIIIl1lII1lIlI.llll11l11l11IlIl1III, var1)))
         : var1;
   }

   @ModifyReturnValue(method = "getThunderGradient(F)F", at = @At("RETURN"))
   private float zenith$scriptThunder(float var1) {
      return IIl1111llIIIl1lII1lIlI.II1IlII11I1.active() && this instanceof ClientWorld
         ? (float)Math.max(0.0, Math.min(1.0, IIl1111llIIIl1lII1lIlI.II1Il11l111II11IIl(IIl1111llIIIl1lII1lIlI.II1IlII11I1, var1)))
         : var1;
   }
}
