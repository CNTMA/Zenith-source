package com.viaversion.viafabricplus.injection.mixin.features.world.duplicated_sounds;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.viaversion.viafabricplus.settings.impl.DebugSettings;
import net.minecraft.class_1297;
import net.minecraft.class_1936;
import net.minecraft.class_2269;
import net.minecraft.class_2338;
import net.minecraft.class_3414;
import net.minecraft.class_3419;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(class_2269.class)
public abstract class MixinButtonBlock {
   @WrapWithCondition(
      method = "method_9714",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1936;method_45447(Lnet/minecraft/class_1297;Lnet/minecraft/class_2338;Lnet/minecraft/class_3414;Lnet/minecraft/class_3419;)V"
      )
   )
   private boolean disableClickSounds(class_1936 instance, class_1297 source, class_2338 pos, class_3414 sound, class_3419 category) {
      return !DebugSettings.INSTANCE.serversidePlaceSounds.isEnabled();
   }
}
