package com.viaversion.viafabricplus.injection.mixin.features.interaction.r1_18_2_block_ack_emulation;

import com.viaversion.viafabricplus.features.interaction.r1_18_2_block_ack_emulation.ClientPlayerInteractionManager1_18_2;
import com.viaversion.viafabricplus.injection.access.interaction.r1_18_2_block_ack_emulation.IMultiPlayerGameMode;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2846;
import net.minecraft.class_636;
import net.minecraft.class_638;
import net.minecraft.class_7204;
import net.minecraft.class_2846.class_2847;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_636.class)
public abstract class MixinMultiPlayerGameMode implements IMultiPlayerGameMode {
   @Unique
   private final ClientPlayerInteractionManager1_18_2 viaFabricPlus$1_18_2InteractionManager = new ClientPlayerInteractionManager1_18_2();

   @Inject(method = "method_41931", at = @At("HEAD"))
   private void trackPlayerAction(class_638 world, class_7204 packetCreator, CallbackInfo ci) {
      if (ProtocolTranslator.getTargetVersion().betweenInclusive(ProtocolVersion.v1_14_4, ProtocolVersion.v1_18_2)
         && packetCreator instanceof class_2846 playerActionC2SPacket) {
         this.viaFabricPlus$1_18_2InteractionManager.trackPlayerAction(playerActionC2SPacket.method_12363(), playerActionC2SPacket.method_12362());
      }
   }

   @Redirect(
      method = {"method_2910", "method_2925"},
      at = @At(value = "NEW", target = "(Lnet/minecraft/class_2846$class_2847;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)Lnet/minecraft/class_2846;")
   )
   private class_2846 trackPlayerAction(class_2847 action, class_2338 pos, class_2350 direction) {
      if (ProtocolTranslator.getTargetVersion().betweenInclusive(ProtocolVersion.v1_14_4, ProtocolVersion.v1_18_2)) {
         this.viaFabricPlus$1_18_2InteractionManager.trackPlayerAction(action, pos);
      }

      return new class_2846(action, pos, direction);
   }

   @Override
   public ClientPlayerInteractionManager1_18_2 viaFabricPlus$get1_18_2InteractionManager() {
      return this.viaFabricPlus$1_18_2InteractionManager;
   }
}
