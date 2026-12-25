package com.viaversion.viafabricplus.injection.mixin.features.entity.allow_duplicated_uuid;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_5568;
import net.minecraft.class_5570;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_5570.class)
public abstract class MixinEntityLookup<T extends class_5568> {
   @Shadow
   @Final
   private Int2ObjectMap<T> field_27245;

   @Redirect(method = "method_31753", at = @At(value = "INVOKE", target = "Ljava/util/Map;containsKey(Ljava/lang/Object;)Z", remap = false))
   private boolean allowDuplicateUuid(Map<UUID, T> instance, Object o) {
      return instance.containsKey(o) && ProtocolTranslator.getTargetVersion().newerThan(ProtocolVersion.v1_16_4);
   }

   @Inject(method = "method_31756", at = @At("HEAD"), cancellable = true)
   private void returnRealSize(CallbackInfoReturnable<Integer> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_16_4)) {
         cir.setReturnValue(this.field_27245.size());
      }
   }
}
