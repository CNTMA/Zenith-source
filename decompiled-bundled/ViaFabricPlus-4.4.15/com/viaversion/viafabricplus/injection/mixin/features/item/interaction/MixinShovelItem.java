package com.viaversion.viafabricplus.injection.mixin.features.item.interaction;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import java.util.Map;
import net.minecraft.class_1821;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.Slice;

@Mixin(class_1821.class)
public abstract class MixinShovelItem {
   @Redirect(
      method = "method_7884",
      slice = @Slice(from = @At(value = "FIELD", target = "Lnet/minecraft/class_1821;field_8912:Ljava/util/Map;")),
      at = @At(value = "INVOKE", target = "Ljava/util/Map;get(Ljava/lang/Object;)Ljava/lang/Object;", ordinal = 0, remap = false)
   )
   private Object disablePathAction(Map<Object, Object> instance, Object grassBlock) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_8) ? null : instance.get(grassBlock);
   }
}
