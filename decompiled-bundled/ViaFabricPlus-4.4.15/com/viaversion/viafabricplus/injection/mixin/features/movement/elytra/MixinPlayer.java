package com.viaversion.viafabricplus.injection.mixin.features.movement.elytra;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1299;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1937;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_1657.class)
public abstract class MixinPlayer extends class_1309 {
   protected MixinPlayer(class_1299<? extends class_1309> entityType, class_1937 world) {
      super(entityType, world);
   }

   @Inject(method = "method_23668", at = @At("HEAD"), cancellable = true)
   private void replaceGlidingCondition(CallbackInfoReturnable<Boolean> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_14_4)) {
         if (!this.method_24828() && this.method_18798().field_1351 < 0.0 && !this.method_6128()) {
            class_1799 itemStack = this.method_6118(class_1304.field_6174);
            if (itemStack.method_31574(class_1802.field_8833) && method_63624(itemStack, class_1304.field_6174)) {
               cir.setReturnValue(true);
               return;
            }
         }

         cir.setReturnValue(false);
      }
   }
}
