package com.viaversion.viafabricplus.injection.mixin.features.networking.packet_handling;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viafabricplus.settings.impl.DebugSettings;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import java.net.URL;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Optional;
import java.util.function.BooleanSupplier;
import net.minecraft.class_2535;
import net.minecraft.class_2596;
import net.minecraft.class_2720;
import net.minecraft.class_2856;
import net.minecraft.class_310;
import net.minecraft.class_6373;
import net.minecraft.class_8673;
import net.minecraft.class_8701;
import net.minecraft.class_9812;
import net.minecraft.class_2856.class_2857;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_8673.class)
public abstract class MixinClientCommonPacketListenerImpl {
   @Shadow
   @Final
   protected class_310 field_45588;
   @Shadow
   @Final
   protected class_2535 field_45589;

   @Shadow
   protected abstract void method_52779(class_2596<? extends class_8701> var1, BooleanSupplier var2, Duration var3);

   @Shadow
   public abstract void method_52787(class_2596<?> var1);

   @Shadow
   @Nullable
   private static URL method_52773(String url) {
      return null;
   }

   @Inject(method = "method_60882", at = @At("HEAD"), cancellable = true)
   private void dontCreatePacketErrorCrashReports(CallbackInfoReturnable<Optional<Path>> cir) {
      if (DebugSettings.INSTANCE.dontCreatePacketErrorCrashReports.isEnabled()) {
         cir.setReturnValue(Optional.empty());
      }
   }

   @WrapWithCondition(method = "method_59807", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_2535;method_60924(Lnet/minecraft/class_9812;)V"))
   private boolean dontDisconnectOnPacketException(class_2535 instance, class_9812 disconnectionInfo) {
      return ProtocolTranslator.getTargetVersion().newerThan(ProtocolVersion.v1_20_3);
   }

   @Inject(method = "method_52784", at = @At("HEAD"), cancellable = true)
   private void validateUrlInNetworkThread(class_2720 packet, CallbackInfo ci) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_20_2) && method_52773(packet.comp_2159()) == null) {
         this.field_45589.method_10743(new class_2856(packet.comp_2158(), class_2857.field_47667));
         ci.cancel();
      }
   }

   @Redirect(
      method = "method_52782",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_8673;method_52779(Lnet/minecraft/class_2596;Ljava/util/function/BooleanSupplier;Ljava/time/Duration;)V"
      )
   )
   private void forceSendKeepAlive(class_8673 instance, class_2596<? extends class_8701> packet, BooleanSupplier sendCondition, Duration expiry) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_19_3)) {
         this.method_52787(packet);
      } else {
         this.method_52779(packet, sendCondition, expiry);
      }
   }

   @Inject(
      method = "method_52783",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      ),
      cancellable = true
   )
   private void addMissingConditions(class_6373 packet, CallbackInfo ci) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_16_4)) {
         short inventoryId = (short)(packet.method_36950() >> 16 & 0xFF);
         if (inventoryId != 0 && inventoryId != this.field_45588.field_1724.field_7512.field_7763) {
            ci.cancel();
         }
      }
   }
}
