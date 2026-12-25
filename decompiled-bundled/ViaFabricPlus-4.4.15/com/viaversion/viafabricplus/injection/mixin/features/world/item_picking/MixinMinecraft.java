package com.viaversion.viafabricplus.injection.mixin.features.world.item_picking;

import com.viaversion.viafabricplus.features.world.item_picking.ItemPick1_21_3;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_310.class)
public abstract class MixinMinecraft {
   @Inject(method = "method_1511", at = @At("HEAD"), cancellable = true)
   private void pickItemClientside(CallbackInfo ci) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21_2)) {
         ItemPick1_21_3.doItemPick((class_310)this);
         ci.cancel();
      }
   }
}
