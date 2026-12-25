package com.viaversion.viafabricplus.injection.mixin.features.bedrock.reach_around_raycast;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import net.minecraft.class_1297;
import net.minecraft.class_2338;
import net.minecraft.class_239;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3965;
import net.minecraft.class_757;
import net.minecraft.class_239.class_240;
import net.raphimc.viabedrock.api.BedrockProtocolVersion;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(class_757.class)
public abstract class MixinGameRenderer {
   @Shadow
   @Final
   private class_310 field_4015;

   @ModifyExpressionValue(
      method = "method_3190(F)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_746;method_76762(FLnet/minecraft/class_1297;)Lnet/minecraft/class_239;")
   )
   private class_239 bedrockReachAroundRaycast(class_239 hitResult) {
      if (ProtocolTranslator.getTargetVersion().equals(BedrockProtocolVersion.bedrockLatest)) {
         class_1297 entity = this.field_4015.method_1560();
         if (hitResult.method_17783() != class_240.field_1333) {
            return hitResult;
         }

         if (!this.viaFabricPlus$canReachAround(entity)) {
            return hitResult;
         }

         int x = class_3532.method_15357(entity.method_23317());
         int y = class_3532.method_15357(entity.method_23318() - 0.2F);
         int z = class_3532.method_15357(entity.method_23321());
         class_2338 floorPos = new class_2338(x, y, z);
         return new class_3965(floorPos.method_46558(), entity.method_5735(), floorPos, false);
      } else {
         return hitResult;
      }
   }

   @Unique
   private boolean viaFabricPlus$canReachAround(class_1297 entity) {
      return entity.method_24828() && entity.method_5854() == null && entity.method_36455() >= 45.0F;
   }
}
