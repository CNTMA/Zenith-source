package com.viaversion.viafabricplus.injection.mixin.features.bedrock.movement;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.connection.UserConnection;
import net.minecraft.class_1297;
import net.minecraft.class_243;
import net.raphimc.viabedrock.api.BedrockProtocolVersion;
import net.raphimc.viabedrock.protocol.data.enums.bedrock.generated.PlayerAuthInputPacket_InputData;
import net.raphimc.viabedrock.protocol.storage.EntityTracker;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_1297.class)
public abstract class MixinEntity {
   @Shadow
   protected class_243 field_17046;

   @Shadow
   public abstract boolean method_5681();

   @Inject(method = "method_5796", at = @At("HEAD"))
   private void cancelSwimming(boolean swimming, CallbackInfo ci) {
      if (ProtocolTranslator.getTargetVersion().equals(BedrockProtocolVersion.bedrockLatest)) {
         UserConnection connection = ProtocolTranslator.getPlayNetworkUserConnection();
         if (connection != null && swimming != this.method_5681()) {
            ((EntityTracker)connection.get(EntityTracker.class))
               .getClientPlayer()
               .addAuthInputData(swimming ? PlayerAuthInputPacket_InputData.StartSwimming : PlayerAuthInputPacket_InputData.StopSwimming);
         }
      }
   }

   @Redirect(method = "method_5844", at = @At(value = "FIELD", target = "Lnet/minecraft/class_1297;field_17046:Lnet/minecraft/class_243;"))
   private void prioritySlowestMovementMultiplier(class_1297 instance, class_243 value) {
      if (ProtocolTranslator.getTargetVersion().equals(BedrockProtocolVersion.bedrockLatest) && this.field_17046 != class_243.field_1353) {
         this.field_17046 = new class_243(
            Math.min(this.field_17046.field_1352, value.field_1352),
            Math.min(this.field_17046.field_1351, value.field_1351),
            Math.min(this.field_17046.field_1350, value.field_1350)
         );
      } else {
         this.field_17046 = value;
      }
   }
}
