package com.viaversion.viafabricplus.injection.mixin.features.bedrock.block;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_6673;
import net.minecraft.class_6676;
import net.minecraft.class_4970.class_2250;
import net.minecraft.class_4970.class_2251;
import net.minecraft.class_4970.class_8176;
import net.raphimc.viabedrock.api.BedrockProtocolVersion;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_2251.class)
public abstract class MixinBlockBehaviour_Properties {
   @Unique
   private static final float viaFabricPlus$OFFSET_MIN = -0.25F;
   @Unique
   private static final float viaFabricPlus$OFFSET_MAX = 0.25F;
   @Unique
   private static final int viaFabricPlus$STEPS = 16;
   @Shadow
   class_8176 field_42818;

   @Inject(method = "method_49229", at = @At("RETURN"))
   private void fixBlockOffsets(class_2250 offsetType, CallbackInfoReturnable<class_2251> cir) {
      if (ProtocolTranslator.getTargetVersion().equals(BedrockProtocolVersion.bedrockLatest) && offsetType != class_2250.field_10656) {
         this.field_42818 = (state, pos) -> viaFabricPlus$randomlyModifyPosition(pos, offsetType);
      }
   }

   @Unique
   private static long viaFabricPlus$positionHash(int x, int z) {
      long v1 = 116129781L * z ^ 13442693585698817L * Integer.toUnsignedLong(x) >> 32;
      long temp = v1 * (42317861L * v1 + 11L) >>> 16;
      return (int)temp ^ 7640891576956012809L;
   }

   @Unique
   private static float viaFabricPlus$randomToFloat(long random) {
      return (float)(random >>> 40) * 5.9604645E-8F;
   }

   @Unique
   private static float viaFabricPlus$calculateOffsetValue(float min, float max, float random) {
      if (min >= max) {
         return min;
      }

      float range = max - min;
      float stepSize = range / 15.0F;
      float index = (float)Math.floor(16.0F * random);
      return min + index * stepSize;
   }

   @Unique
   private static class_243 viaFabricPlus$randomlyModifyPosition(class_2338 pos, class_2250 type) {
      long seed = viaFabricPlus$positionHash(pos.method_10263(), pos.method_10260());
      long s0 = class_6673.method_39002(seed);
      long s1 = class_6673.method_39002(seed + -7046029254386353131L);
      class_6676 prng = new class_6676(s0, s1);
      float offsetX = viaFabricPlus$calculateOffsetValue(-0.25F, 0.25F, viaFabricPlus$randomToFloat(prng.method_39007()));

      float offsetY = switch (type) {
         case field_10657 -> {
            prng.method_39007();
            yield 0.0F;
         }
         case field_10655 -> viaFabricPlus$calculateOffsetValue(-0.2F, 0.0F, viaFabricPlus$randomToFloat(prng.method_39007()));
         case field_10656 -> 0.0F;
         default -> throw new MatchException(null, null);
      };
      float offsetZ = viaFabricPlus$calculateOffsetValue(-0.25F, 0.25F, viaFabricPlus$randomToFloat(prng.method_39007()));
      return new class_243(offsetX, offsetY, offsetZ);
   }
}
