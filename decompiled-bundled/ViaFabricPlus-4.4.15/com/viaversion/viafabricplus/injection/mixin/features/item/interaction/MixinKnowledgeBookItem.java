package com.viaversion.viafabricplus.injection.mixin.features.item.interaction;

import com.llamalad7.mixinextras.sugar.Local;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1268;
import net.minecraft.class_1309;
import net.minecraft.class_1799;
import net.minecraft.class_1801;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(class_1801.class)
public abstract class MixinKnowledgeBookItem {
   @Redirect(method = "method_7836", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1799;method_57008(ILnet/minecraft/class_1309;)V"))
   private void removeFullStack(class_1799 instance, int amount, class_1309 entity, @Local(argsOnly = true) class_1268 hand) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_20_5)) {
         if (!entity.method_56992()) {
            entity.method_6122(hand, class_1799.field_8037);
         }
      } else {
         instance.method_57008(amount, entity);
      }
   }
}
