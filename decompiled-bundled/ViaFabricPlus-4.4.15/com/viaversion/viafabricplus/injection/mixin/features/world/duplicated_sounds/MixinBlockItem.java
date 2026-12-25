package com.viaversion.viafabricplus.injection.mixin.features.world.duplicated_sounds;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.viaversion.viafabricplus.settings.impl.DebugSettings;
import net.minecraft.class_1297;
import net.minecraft.class_1747;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_3414;
import net.minecraft.class_3419;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(class_1747.class)
public abstract class MixinBlockItem {
   @WrapWithCondition(
      method = "method_7712(Lnet/minecraft/class_1750;)Lnet/minecraft/class_1269;",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1937;method_8396(Lnet/minecraft/class_1297;Lnet/minecraft/class_2338;Lnet/minecraft/class_3414;Lnet/minecraft/class_3419;FF)V"
      )
   )
   private boolean disableBlockPlaceSounds(
      class_1937 instance, class_1297 source, class_2338 pos, class_3414 sound, class_3419 category, float volume, float pitch
   ) {
      return !DebugSettings.INSTANCE.serversidePlaceSounds.isEnabled();
   }
}
