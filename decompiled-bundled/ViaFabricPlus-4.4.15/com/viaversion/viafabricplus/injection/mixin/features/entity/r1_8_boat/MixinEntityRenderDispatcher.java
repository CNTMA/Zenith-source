package com.viaversion.viafabricplus.injection.mixin.features.entity.r1_8_boat;

import com.llamalad7.mixinextras.sugar.Local;
import com.viaversion.viafabricplus.features.entity.r1_8_boat.BoatRenderer1_8;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_10004;
import net.minecraft.class_10017;
import net.minecraft.class_3300;
import net.minecraft.class_897;
import net.minecraft.class_898;
import net.minecraft.class_5617.class_5618;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_898.class)
public abstract class MixinEntityRenderDispatcher {
   @Unique
   private BoatRenderer1_8 viaFabricPlus$boatRenderer;

   @Inject(method = "method_14491", at = @At("TAIL"))
   private void createBoatRenderer1_8(class_3300 manager, CallbackInfo ci, @Local class_5618 context) {
      this.viaFabricPlus$boatRenderer = new BoatRenderer1_8(context);
   }

   @Inject(method = "method_68832(Lnet/minecraft/class_10017;)Lnet/minecraft/class_897;", at = @At("HEAD"), cancellable = true)
   private <S extends class_10017> void useBoatRenderer1_8(S state, CallbackInfoReturnable<class_897<?, ? super S>> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_8) && state instanceof class_10004) {
         cir.setReturnValue(this.viaFabricPlus$boatRenderer);
      }
   }
}
