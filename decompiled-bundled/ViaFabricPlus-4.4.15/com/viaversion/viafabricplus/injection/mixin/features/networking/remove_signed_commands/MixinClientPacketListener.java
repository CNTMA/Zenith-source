package com.viaversion.viafabricplus.injection.mixin.features.networking.remove_signed_commands;

import com.llamalad7.mixinextras.sugar.Local;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import java.time.Instant;
import java.util.List;
import net.minecraft.class_2535;
import net.minecraft.class_2596;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_7450;
import net.minecraft.class_7637;
import net.minecraft.class_8673;
import net.minecraft.class_8675;
import net.minecraft.class_9449;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(class_634.class)
public abstract class MixinClientPacketListener extends class_8673 {
   @Shadow
   private class_7637 field_39858;

   protected MixinClientPacketListener(class_310 client, class_2535 connection, class_8675 connectionState) {
      super(client, connection, connectionState);
   }

   @Redirect(method = "method_45730", at = @At(value = "INVOKE", target = "Ljava/util/List;isEmpty()Z"))
   private boolean alwaysSignCommands(List<?> instance) {
      return ProtocolTranslator.getTargetVersion().newerThan(ProtocolVersion.v1_20_3) && instance.isEmpty();
   }

   @Redirect(method = "method_71927", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_634;method_52787(Lnet/minecraft/class_2596;)V"))
   private void alwaysSignCommands(class_634 instance, class_2596<?> packet, @Local(argsOnly = true) String command) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_20_3)) {
         this.method_52787(new class_9449(command, Instant.now(), 0L, class_7450.field_39807, this.field_39858.method_46266().comp_1074()));
      } else {
         instance.method_52787(packet);
      }
   }
}
