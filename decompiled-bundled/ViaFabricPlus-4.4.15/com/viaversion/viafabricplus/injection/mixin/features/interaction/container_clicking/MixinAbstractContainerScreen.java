package com.viaversion.viafabricplus.injection.mixin.features.interaction.container_clicking;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_1713;
import net.minecraft.class_1735;
import net.minecraft.class_2561;
import net.minecraft.class_304;
import net.minecraft.class_437;
import net.minecraft.class_465;
import net.raphimc.vialegacy.api.LegacyProtocolVersion;
import org.jspecify.annotations.NonNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_465.class)
public abstract class MixinAbstractContainerScreen extends class_437 {
   @Shadow
   public abstract boolean method_25402(@NonNull class_11909 var1, boolean var2);

   protected MixinAbstractContainerScreen(class_2561 component) {
      super(component);
   }

   @Redirect(method = {"method_25402", "method_25406"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/class_11909;method_74239()Z"))
   private boolean disableShiftClickItems(class_11909 instance) {
      return instance.method_74239() && ProtocolTranslator.getTargetVersion().newerThanOrEqualTo(LegacyProtocolVersion.r1_6_1);
   }

   @Inject(method = "method_25403", at = @At("HEAD"), cancellable = true)
   private void disableItemDragging(class_11909 mouseButtonEvent, double mouseX, double mouseY, CallbackInfoReturnable<Boolean> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThan(LegacyProtocolVersion.r1_5tor1_5_1)) {
         cir.setReturnValue(super.method_25403(mouseButtonEvent, mouseX, mouseY));
      }
   }

   @WrapWithCondition(
      method = "method_25404",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_465;method_2383(Lnet/minecraft/class_1735;IILnet/minecraft/class_1713;)V", ordinal = 0)
   )
   private boolean disableItemCloning(class_465<?> instance, class_1735 slot, int slotIndex, int count, class_1713 clickType) {
      return ProtocolTranslator.getTargetVersion().newerThanOrEqualTo(LegacyProtocolVersion.r1_4_2);
   }

   @Redirect(method = "method_2384", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_304;method_1417(Lnet/minecraft/class_11908;)Z", ordinal = 1))
   private boolean disableHotbarKeys(class_304 instance, class_11908 keyEvent) {
      return instance.method_1417(keyEvent) && ProtocolTranslator.getTargetVersion().newerThanOrEqualTo(LegacyProtocolVersion.r1_4_2);
   }
}
