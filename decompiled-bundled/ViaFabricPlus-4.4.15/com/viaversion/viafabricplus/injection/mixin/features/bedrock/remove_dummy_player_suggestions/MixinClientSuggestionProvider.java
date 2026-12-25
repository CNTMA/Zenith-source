package com.viaversion.viafabricplus.injection.mixin.features.bedrock.remove_dummy_player_suggestions;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import java.util.Collection;
import java.util.Set;
import net.minecraft.class_637;
import net.raphimc.viabedrock.api.BedrockProtocolVersion;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_637.class)
public abstract class MixinClientSuggestionProvider {
   @Shadow
   @Final
   private Set<String> field_39794;

   @Inject(method = {"method_9262", "method_44750"}, at = @At("HEAD"), cancellable = true)
   private void returnChatSuggestions(CallbackInfoReturnable<Collection<String>> cir) {
      if (ProtocolTranslator.getTargetVersion().equals(BedrockProtocolVersion.bedrockLatest)) {
         cir.setReturnValue(this.field_39794);
      }
   }
}
