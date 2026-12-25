package org.zenith.utility.mixin.scripting;

import net.minecraft.client.sound.SoundInstance;
import net.minecraft.client.sound.SoundManager;
import net.minecraft.client.sound.SoundSystem.PlayResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.zenith.IIl1111llIIIl1lII1lIlI;

@Mixin(SoundManager.class)
public abstract class MixinScriptSound {
   @Inject(
      method = "play(Lnet/minecraft/client/sound/SoundInstance;)Lnet/minecraft/client/sound/SoundSystem$PlayResult;",
      at = @At("HEAD"),
      cancellable = true
   )
   private void zenith$scriptSound(SoundInstance var1, CallbackInfoReturnable<PlayResult> var2) {
      if (IIl1111llIIIl1lII1lIlI.IlI1I1l1llI1I.active() && var1 != null) {
         IIl1111llIIIl1lII1lIlI.IllI1l1l1 var3 = new IIl1111llIIIl1lII1lIlI.IllI1l1l1(
            String.valueOf(var1.getId()), var1.getCategory().getName(), var1.getX(), var1.getY(), var1.getZ(), 1.0F, 1.0F
         );
         if (IIl1111llIIIl1lII1lIlI.IlI1I1l1llI1I.l1I1IlllIlI(var3).cancelled) {
            var2.setReturnValue(PlayResult.NOT_STARTED);
         }
      }
   }
}
