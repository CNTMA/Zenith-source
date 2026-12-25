package com.viaversion.viafabricplus.injection.mixin.features.block.mining_calculation;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1922;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2384;
import net.minecraft.class_2480;
import net.minecraft.class_4970.class_4971;
import net.raphimc.vialegacy.api.LegacyProtocolVersion;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_4971.class)
public abstract class MixinBlockBehaviour_BlockStateBase {
   @Shadow
   @Final
   private boolean field_25184;

   @Shadow
   public abstract class_2248 method_26204();

   @Overwrite
   public boolean method_29291() {
      return this.method_26204() instanceof class_2480 && ProtocolTranslator.getTargetVersion().olderThan(ProtocolVersion.v1_14) ? true : this.field_25184;
   }

   @Inject(method = "method_26214", at = @At("RETURN"), cancellable = true)
   private void changeHardness(class_1922 world, class_2338 pos, CallbackInfoReturnable<Float> cir) {
      class_2248 block = this.method_26204();
      if (block.equals(class_2246.field_10462)
         || block.equals(class_2246.field_10064)
         || block.equals(class_2246.field_10012)
         || block.equals(class_2246.field_10001)) {
         if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_14_4)) {
            cir.setReturnValue(0.8F);
         }
      } else if (block.equals(class_2246.field_10560) || block.equals(class_2246.field_10615) || block.equals(class_2246.field_10379)) {
         if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_15_2)) {
            cir.setReturnValue(0.5F);
         }
      } else if (block instanceof class_2384) {
         if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_12_2)) {
            cir.setReturnValue(0.75F);
         } else if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_16_4)) {
            cir.setReturnValue(0.0F);
         }
      } else if (block.equals(class_2246.field_10540) && ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(LegacyProtocolVersion.b1_8tob1_8_1)) {
         cir.setReturnValue(10.0F);
      }
   }
}
