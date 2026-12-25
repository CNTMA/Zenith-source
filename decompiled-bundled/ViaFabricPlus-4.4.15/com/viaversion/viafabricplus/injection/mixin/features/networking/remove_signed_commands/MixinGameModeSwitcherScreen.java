package com.viaversion.viafabricplus.injection.mixin.features.networking.remove_signed_commands;

import com.viaversion.viafabricplus.features.networking.remove_signed_commands.SignedCommands1_21_6;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_11410;
import net.minecraft.class_1934;
import net.minecraft.class_2596;
import net.minecraft.class_2792;
import net.minecraft.class_5289;
import net.minecraft.class_634;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(class_5289.class)
public abstract class MixinGameModeSwitcherScreen {
   @Redirect(
      method = "method_28064(Lnet/minecraft/class_310;Lnet/minecraft/class_5289$class_5290;)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_634;method_52787(Lnet/minecraft/class_2596;)V")
   )
   private static void wrapAsCommand(class_634 instance, class_2596<class_2792> packet) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21_5) && packet instanceof class_11410 var2) {
         class_11410 var10000 = var2;

         try {
            var6 = var10000.comp_4293();
         } catch (Throwable var5) {
            throw new MatchException(var5.toString(), var5);
         }

         class_1934 var4 = var6;
         class_1934 mode = var4;
         SignedCommands1_21_6.sendGameMode(mode);
      } else {
         instance.method_52787(packet);
      }
   }
}
