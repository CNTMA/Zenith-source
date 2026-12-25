package com.viaversion.viafabricplus.injection.mixin.features.networking.registry_validation;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import java.util.List;
import net.minecraft.class_6880;
import net.minecraft.class_6885.class_6888;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_6888.class)
public abstract class MixinHolderSet_Named {
   @Shadow
   @Nullable
   private List<class_6880> field_36460;

   @Shadow
   abstract void method_40250(List<class_6880> var1);

   @Inject(method = "method_40249", at = @At("HEAD"))
   private void preventNullableEntries(CallbackInfoReturnable<List<class_6880<?>>> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21) && this.field_36460 == null) {
         this.method_40250(List.of());
      }
   }

   @Inject(method = "method_62680", at = @At("HEAD"), cancellable = true)
   private void alwaysBound(CallbackInfoReturnable<Boolean> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21)) {
         cir.setReturnValue(true);
      }
   }
}
