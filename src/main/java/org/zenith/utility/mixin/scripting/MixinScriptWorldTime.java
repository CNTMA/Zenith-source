package org.zenith.utility.mixin.scripting;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.world.ClientWorld.Properties;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.zenith.IIl1111llIIIl1lII1lIlI;

@Mixin(Properties.class)
public abstract class MixinScriptWorldTime {
   @ModifyReturnValue(method = "getTimeOfDay()J", at = @At("RETURN"))
   private long zenith$scriptTime(long var1) {
      return !IIl1111llIIIl1lII1lIlI.l1lI1Il1l11I1Il111l1llIIIl1I1.active()
         ? var1
         : (long)IIl1111llIIIl1lII1lIlI.II1Il11l111II11IIl(IIl1111llIIIl1lII1lIlI.l1lI1Il1l11I1Il111l1llIIIl1I1, var1);
   }
}
