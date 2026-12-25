package com.viaversion.viafabricplus.injection.mixin.features.movement.liquid;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_3486;
import net.minecraft.class_3611;
import net.minecraft.class_6862;
import net.raphimc.viabedrock.api.BedrockProtocolVersion;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_1309.class)
public abstract class MixinLivingEntity extends class_1297 {
   public MixinLivingEntity(class_1299<?> type, class_1937 world) {
      super(type, world);
   }

   @Shadow
   protected abstract float method_6120();

   @Shadow
   public abstract boolean method_70673();

   @Redirect(method = "method_76089", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1309;method_5861(Lnet/minecraft/class_6862;)D"))
   private double dontApplyLavaMovement(class_1309 instance, class_6862<class_3611> tagKey) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_15_2) ? Double.MAX_VALUE : instance.method_5861(tagKey);
   }

   @Redirect(
      method = "method_76087",
      slice = @Slice(from = @At(value = "FIELD", target = "Lnet/minecraft/class_1294;field_5900:Lnet/minecraft/class_6880;")),
      at = @At(value = "FIELD", target = "Lnet/minecraft/class_1309;field_5976:Z", ordinal = 0)
   )
   private boolean disableClimbing(class_1309 instance) {
      return ProtocolTranslator.getTargetVersion().newerThan(ProtocolVersion.v1_13_2) && instance.field_5976;
   }

   @ModifyVariable(method = "method_26317", ordinal = 0, at = @At("HEAD"), argsOnly = true)
   private boolean modifyMovingDown(boolean movingDown) {
      return ProtocolTranslator.getTargetVersion().newerThan(ProtocolVersion.v1_13_2) && movingDown;
   }

   @Redirect(method = "method_76087", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1309;method_5624()Z", ordinal = 0))
   private boolean modifySwimSprintSpeed(class_1309 instance) {
      return ProtocolTranslator.getTargetVersion().newerThan(ProtocolVersion.v1_12_2) && instance.method_5624();
   }

   @Redirect(method = "method_6007", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1309;method_5861(Lnet/minecraft/class_6862;)D"))
   private double redirectFluidHeight(class_1309 instance, class_6862<class_3611> tagKey) {
      return (
               ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_12_2)
                  || ProtocolTranslator.getTargetVersion().equals(BedrockProtocolVersion.bedrockLatest)
            )
            && tagKey == class_3486.field_15517
            && this.method_5799()
         ? 1.0
         : instance.method_5861(tagKey);
   }

   @Inject(method = "method_26317", at = @At("HEAD"), cancellable = true)
   private void modifySwimSprintFallSpeed(double gravity, boolean movingDown, class_243 velocity, CallbackInfoReturnable<class_243> ci) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_12_2) && !this.method_5740()) {
         ci.setReturnValue(new class_243(velocity.field_1352, velocity.field_1351 - 0.02, velocity.field_1350));
      }
   }

   @ModifyConstant(method = "method_76087", constant = @Constant(floatValue = 0.9F))
   private float modifySwimFriction(float constant) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_12_2) ? this.method_6120() : constant;
   }
}
