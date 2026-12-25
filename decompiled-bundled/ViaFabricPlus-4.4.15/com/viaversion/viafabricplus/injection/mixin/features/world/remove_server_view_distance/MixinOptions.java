package com.viaversion.viafabricplus.injection.mixin.features.world.remove_server_view_distance;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_315;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(class_315.class)
public abstract class MixinOptions {
   @ModifyVariable(method = "method_38520", at = @At("HEAD"), ordinal = 0, argsOnly = true)
   private int changeServerViewDistance(int viewDistance) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_17_1) ? 0 : viewDistance;
   }
}
