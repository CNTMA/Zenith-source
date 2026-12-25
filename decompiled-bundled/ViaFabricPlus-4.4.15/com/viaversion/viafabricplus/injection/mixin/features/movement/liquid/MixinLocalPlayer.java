package com.viaversion.viafabricplus.injection.mixin.features.movement.liquid;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.authlib.GameProfile;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_638;
import net.minecraft.class_742;
import net.minecraft.class_744;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.Slice;

@Mixin(class_746.class)
public abstract class MixinLocalPlayer extends class_742 {
   @Shadow
   public class_744 field_3913;

   public MixinLocalPlayer(class_638 world, GameProfile profile) {
      super(world, profile);
   }

   @WrapOperation(method = "method_6007", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_744;method_20622()Z"))
   private boolean easierUnderwaterSprinting(class_744 instance, Operation<Boolean> original) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21_4)
         ? this.viaFabricPlus$isWalking1_21_4()
         : (Boolean)original.call(new Object[]{instance});
   }

   @Redirect(
      method = "method_6007",
      slice = @Slice(from = @At(value = "INVOKE", target = "Lnet/minecraft/class_744;method_20622()Z")),
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_746;method_5681()Z", ordinal = 0)
   )
   private boolean dontAllowSneakingWhileSwimming(class_746 instance) {
      return ProtocolTranslator.getTargetVersion().newerThan(ProtocolVersion.v1_14_1) && instance.method_5681();
   }

   @Redirect(method = "method_6007", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_746;method_5799()Z"))
   private boolean disableWaterRelatedMovement(class_746 self) {
      return ProtocolTranslator.getTargetVersion().newerThan(ProtocolVersion.v1_12_2) && self.method_5799();
   }

   @Unique
   private boolean viaFabricPlus$isWalking1_21_4() {
      boolean submergedInWater = ProtocolTranslator.getTargetVersion().newerThan(ProtocolVersion.v1_14_1) && this.method_5869();
      return submergedInWater ? this.field_3913.method_20622() : this.field_3913.field_55868.field_1342 >= 0.8;
   }
}
