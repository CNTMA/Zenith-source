package com.viaversion.viafabricplus.injection.mixin.features.movement.collision;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import java.util.Optional;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2533;
import net.minecraft.class_2680;
import net.minecraft.class_3481;
import net.raphimc.vialegacy.api.LegacyProtocolVersion;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_1309.class)
public abstract class MixinLivingEntity extends class_1297 {
   @Shadow
   private Optional<class_2338> field_22418;

   public MixinLivingEntity(class_1299<?> type, class_1937 world) {
      super(type, world);
   }

   @Shadow
   protected abstract boolean method_6077(class_2338 var1, class_2680 var2);

   @Redirect(method = "method_26318", at = @At(value = "FIELD", target = "Lnet/minecraft/class_1309;field_28628:Z"))
   private boolean dontCheckLastTick(class_1309 instance) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21_4)
         ? this.method_55667().method_27852(class_2246.field_27879)
         : instance.field_28628;
   }

   @Inject(method = "method_6070", at = @At("HEAD"), cancellable = true)
   private void preventEntityPush(CallbackInfo ci) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_8)) {
         ci.cancel();
      }
   }

   @Inject(method = "method_6077", at = @At("HEAD"), cancellable = true)
   private void disableCrawling(CallbackInfoReturnable<Boolean> ci) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_8)) {
         ci.setReturnValue(false);
      }
   }

   @Inject(method = "method_6101", at = @At("RETURN"), cancellable = true)
   private void allowGappedLadderClimb(CallbackInfoReturnable<Boolean> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThan(LegacyProtocolVersion.b1_5tob1_5_2) && !cir.getReturnValueZ() && !this.method_7325()) {
         class_2338 blockPos = this.method_24515().method_10084();
         class_2680 blockState = this.method_73183().method_8320(blockPos);
         if (blockState.method_26164(class_3481.field_22414)) {
            this.field_22418 = Optional.of(blockPos);
            cir.setReturnValue(true);
         } else if (blockState.method_26204() instanceof class_2533 && this.method_6077(blockPos, blockState)) {
            this.field_22418 = Optional.of(blockPos);
            cir.setReturnValue(true);
         }
      }
   }
}
