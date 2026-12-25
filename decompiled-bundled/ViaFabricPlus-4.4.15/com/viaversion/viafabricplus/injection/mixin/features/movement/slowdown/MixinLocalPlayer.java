package com.viaversion.viafabricplus.injection.mixin.features.movement.slowdown;

import com.mojang.authlib.GameProfile;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_241;
import net.minecraft.class_310;
import net.minecraft.class_638;
import net.minecraft.class_742;
import net.minecraft.class_744;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_746.class)
public abstract class MixinLocalPlayer extends class_742 {
   @Shadow
   public class_744 field_3913;

   public MixinLocalPlayer(class_638 world, GameProfile profile) {
      super(world, profile);
   }

   @Redirect(method = "method_67270", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_746;method_20303()Z"))
   private boolean changeSneakSlowdownCondition(class_746 instance) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_13_2)) {
         return instance.field_3913.field_54155.comp_3164();
      } else {
         return !ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_14_4)
            ? instance.method_20303()
            : !class_310.method_1551().field_1724.method_7325() && (instance.field_3913.field_54155.comp_3164() || instance.method_20303());
      }
   }

   @Inject(
      method = "method_6007()V",
      slice = @Slice(from = @At(value = "INVOKE", target = "Lnet/minecraft/class_746;method_3134()Z")),
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_10185;comp_3164()Z", ordinal = 0)
   )
   private void undoSneakSlowdownForFly(CallbackInfo ci) {
      if (ProtocolTranslator.getTargetVersion().betweenInclusive(ProtocolVersion.v1_9, ProtocolVersion.v1_14_4) && this.field_3913.field_54155.comp_3164()) {
         float movementSideways = (float)(this.field_3913.field_55868.field_1343 / 0.3);
         float movementForward = (float)(this.field_3913.field_55868.field_1342 / 0.3);
         this.field_3913.field_55868 = new class_241(movementSideways, movementForward);
      }
   }
}
