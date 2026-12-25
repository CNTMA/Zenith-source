package org.zenith.utility.mixin.world;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.world.ClientWorld.Properties;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.zenith.lIl111lll1llIlI;
import org.zenith.client.modules.impl.render.WorldWeather;

@Mixin(value = Properties.class, priority = 1100)
public abstract class MixinClientWorldProperties implements lIl111lll1llIlI {
   @Shadow
   private long timeOfDay;
   @Unique
   private long zenith$shown = Long.MIN_VALUE;

   @Inject(method = "setTimeOfDay(J)zoomSetting", at = @At("HEAD"), cancellable = true)
   private void zenith$advanceRealTime(long var1, CallbackInfo var3) {
      if (this.zenith$shown != Long.MIN_VALUE && var1 == this.zenith$shown + 1L) {
         this.timeOfDay++;
         var3.cancel();
      }
   }

   @Override
   public long zenith$realTimeOfDay() {
      return this.timeOfDay;
   }

   @ModifyReturnValue(method = "getTimeOfDay()J", at = @At("RETURN"))
   private long zenith$shownTimeOfDay(long var1) {
      float var3 = WorldWeather.mY.III1lI1lIllIIIl1I1111l1II();
      float var4 = WorldWeather.mY.IlI1lI111llIl1lIIIl();
      long var5 = var1;
      if (var3 != -1.0F && var4 > 0.0F) {
         float var7 = (var3 % 24.0F + 24.0F) % 24.0F;
         long var8 = (long)((var7 + 18.0F) % 24.0F * 1000.0F);
         long var10 = Math.floorMod(var8 - Math.floorMod(var1, 24000L) + 12000L, 24000L) - 12000L;
         var5 = var1 + Math.round((double)var10 * Math.min(var4, 1.0F));
      }

      this.zenith$shown = var5;
      return var5;
   }
}
