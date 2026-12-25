package com.viaversion.viafabricplus.injection.mixin.base.integration;

import com.viaversion.viafabricplus.settings.impl.BedrockSettings;
import net.raphimc.viabedrock.ViaBedrockConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

@Mixin(value = ViaBedrockConfig.class, remap = false)
public abstract class MixinViaBedrockConfig {
   @Overwrite
   public boolean shouldEnableExperimentalFeatures() {
      return (Boolean)BedrockSettings.INSTANCE.experimentalFeatures.getValue();
   }
}
