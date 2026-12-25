package com.viaversion.viafabricplus.injection.mixin.features.bedrock.movement;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_10774;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_4622;
import net.minecraft.class_4970.class_2251;
import net.raphimc.viabedrock.api.BedrockProtocolVersion;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_4622.class)
public abstract class MixinHoneyBlock extends class_2248 {
   public MixinHoneyBlock(class_2251 settings) {
      super(settings);
   }

   @Shadow
   protected abstract boolean method_23356(class_2338 var1, class_1297 var2);

   @Shadow
   protected abstract void method_24177(class_1937 var1, class_1297 var2);

   @Inject(method = "method_9548", at = @At("HEAD"), cancellable = true)
   private void applyBedrockHoneyCollision(
      class_2680 state, class_1937 world, class_2338 pos, class_1297 entity, class_10774 handler, boolean bl, CallbackInfo ci
   ) {
      if (ProtocolTranslator.getTargetVersion().equals(BedrockProtocolVersion.bedrockLatest)) {
         ci.cancel();
         if (this.method_23356(pos, entity)) {
            this.method_24177(world, entity);
         }

         class_243 velocity = entity.method_18798();
         entity.method_18799(new class_243(velocity.field_1352 * 0.4F, Math.max(-0.12F, velocity.field_1351), velocity.field_1350 * 0.4F));
      }
   }

   public void method_9591(class_1937 world, class_2338 pos, class_2680 state, class_1297 entity) {
      if (ProtocolTranslator.getTargetVersion().equals(BedrockProtocolVersion.bedrockLatest)) {
         double absoluteY = Math.abs(entity.method_18798().field_1351);
         if (absoluteY < 0.1 && !entity.method_21749()) {
            double frictionFactor = 0.4 + absoluteY * 0.2;
            entity.method_18799(entity.method_18798().method_18805(frictionFactor, 1.0, frictionFactor));
         }
      } else {
         super.method_9591(world, pos, state, entity);
      }
   }

   public float method_9499() {
      return ProtocolTranslator.getTargetVersion().equals(BedrockProtocolVersion.bedrockLatest) ? 0.8F : super.method_9499();
   }

   public float method_23349() {
      return ProtocolTranslator.getTargetVersion().equals(BedrockProtocolVersion.bedrockLatest) ? 1.0F : super.method_23349();
   }

   public float method_23350() {
      return ProtocolTranslator.getTargetVersion().equals(BedrockProtocolVersion.bedrockLatest) ? 0.6F : super.method_23350();
   }

   @Inject(method = {"method_65067", "method_65068"}, at = @At("HEAD"), cancellable = true)
   private static void simplifyVelocityComparisons(double d, CallbackInfoReturnable<Double> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21)) {
         cir.setReturnValue(d);
      }
   }
}
