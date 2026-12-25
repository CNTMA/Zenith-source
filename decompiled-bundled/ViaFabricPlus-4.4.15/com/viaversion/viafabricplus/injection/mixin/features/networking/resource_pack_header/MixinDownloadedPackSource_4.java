package com.viaversion.viafabricplus.injection.mixin.features.networking.resource_pack_header;

import com.viaversion.viafabricplus.features.networking.resource_pack_header.ResourcePackHeaderDiff;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.class_11555;
import net.minecraft.class_6489;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "net/minecraft/class_1066$4")
public abstract class MixinDownloadedPackSource_4 {
   @Redirect(method = "method_55545", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_155;method_16673()Lnet/minecraft/class_6489;"))
   private class_6489 editHeaders() {
      return ResourcePackHeaderDiff.get(ProtocolTranslator.getTargetVersion());
   }

   @Redirect(method = "method_55545", at = @At(value = "INVOKE", target = "Ljava/lang/String;valueOf(Ljava/lang/Object;)Ljava/lang/String;"))
   private String editHeaders(Object obj) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21_7) && obj instanceof class_11555 packVersion
         ? String.valueOf(packVersion.comp_4416())
         : String.valueOf(obj);
   }

   @Inject(method = "method_55545", at = @At("TAIL"), cancellable = true)
   private void removeHeaders(CallbackInfoReturnable<Map<String, String>> cir) {
      LinkedHashMap<String, String> modifiableMap = new LinkedHashMap<>((Map<? extends String, ? extends String>)cir.getReturnValue());
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_14_3)) {
         modifiableMap.remove("X-Minecraft-Version-ID");
         if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_12_2)) {
            modifiableMap.remove("X-Minecraft-Pack-Format");
            modifiableMap.remove("User-Agent");
         }
      }

      cir.setReturnValue(modifiableMap);
   }
}
