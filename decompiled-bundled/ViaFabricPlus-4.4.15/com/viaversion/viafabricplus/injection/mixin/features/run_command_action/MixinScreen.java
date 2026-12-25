package com.viaversion.viafabricplus.injection.mixin.features.run_command_action;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_310;
import net.minecraft.class_437;
import net.minecraft.class_746;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_437.class)
public abstract class MixinScreen {
   @Final
   @Shadow
   @Nullable
   protected class_310 field_22787;

   @Inject(method = "method_71844", at = @At("HEAD"), cancellable = true)
   private static void changeCommandHandling(class_746 player, String command, class_437 screenAfterRun, CallbackInfo ci) {
      if (!ProtocolTranslator.getTargetVersion().newerThan(ProtocolVersion.v1_21_4)) {
         if (!command.startsWith("/")) {
            ci.cancel();
            if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_19)) {
               player.field_3944.method_45729(command);
            }
         }
      }
   }
}
