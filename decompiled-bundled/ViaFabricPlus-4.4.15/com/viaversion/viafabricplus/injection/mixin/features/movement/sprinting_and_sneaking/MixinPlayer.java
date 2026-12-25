package com.viaversion.viafabricplus.injection.mixin.features.movement.sprinting_and_sneaking;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_1657.class)
public abstract class MixinPlayer extends class_1309 {
   @Unique
   public boolean viaFabricPlus$isSprinting;

   protected MixinPlayer(class_1299<? extends class_1309> entityType, class_1937 world) {
      super(entityType, world);
   }

   @Inject(method = "method_6007", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1657;method_6125(F)V"))
   private void storeSprintingState(CallbackInfo ci) {
      this.viaFabricPlus$isSprinting = this.method_5624();
   }

   @Redirect(method = "method_49484", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1657;method_5624()Z"))
   private boolean useLastSprintingState(class_1657 instance) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_19_3) ? this.viaFabricPlus$isSprinting : instance.method_5624();
   }
}
