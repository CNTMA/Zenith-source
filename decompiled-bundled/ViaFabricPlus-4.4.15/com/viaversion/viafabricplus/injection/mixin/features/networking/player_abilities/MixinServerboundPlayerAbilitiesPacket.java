package com.viaversion.viafabricplus.injection.mixin.features.networking.player_abilities;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1656;
import net.minecraft.class_2540;
import net.minecraft.class_2842;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_2842.class)
public abstract class MixinServerboundPlayerAbilitiesPacket {
   @Unique
   private class_1656 viaFabricPlus$abilities;

   @Inject(method = "<init>(Lnet/minecraft/class_1656;)V", at = @At("RETURN"))
   private void capturePlayerAbilities(class_1656 abilities, CallbackInfo ci) {
      this.viaFabricPlus$abilities = abilities;
   }

   @Redirect(method = "method_55987", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_2540;method_52997(I)Lnet/minecraft/class_2540;"))
   private class_2540 implementFlags(class_2540 instance, int value) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_15_2)) {
         if (this.viaFabricPlus$abilities.field_7480) {
            value |= 1;
         }

         if (this.viaFabricPlus$abilities.field_7478) {
            value |= 4;
         }

         if (this.viaFabricPlus$abilities.field_7477) {
            value |= 8;
         }
      }

      return instance.method_52997(value);
   }
}
