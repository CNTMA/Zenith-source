package com.viaversion.viafabricplus.injection.mixin.features.movement.constants;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_238;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_1657.class)
public abstract class MixinPlayer extends class_1309 {
   protected MixinPlayer(class_1299<? extends class_1309> entityType, class_1937 world) {
      super(entityType, world);
   }

   @Inject(method = "method_59818", at = @At("HEAD"), cancellable = true)
   private void changeOffsetsForSneakingCollisionDetection(double offsetX, double offsetZ, double d, CallbackInfoReturnable<Boolean> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21_4)) {
         double constant;
         if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_20_3)) {
            constant = 0.0;
         } else {
            constant = 1.0E-5F;
         }

         class_238 box = this.method_5829();
         cir.setReturnValue(
            this.method_73183()
               .method_8587(
                  this,
                  new class_238(
                     box.field_1323 + offsetX,
                     box.field_1322 - d - constant,
                     box.field_1321 + offsetZ,
                     box.field_1320 + offsetX,
                     box.field_1322,
                     box.field_1324 + offsetZ
                  )
               )
         );
      }
   }

   @Redirect(method = "method_18796", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1657;method_49476()F"))
   private float modifyStepHeight(class_1657 instance) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_10) ? 1.0F : instance.method_49476();
   }
}
