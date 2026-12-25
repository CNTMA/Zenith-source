package com.viaversion.viafabricplus.injection.mixin.features.movement.liquid;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import it.unimi.dsi.fastutil.objects.Object2DoubleMap;
import net.minecraft.class_1297;
import net.minecraft.class_1922;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_3486;
import net.minecraft.class_3532;
import net.minecraft.class_3610;
import net.minecraft.class_3611;
import net.minecraft.class_6862;
import net.minecraft.class_2338.class_2339;
import net.raphimc.viabedrock.api.BedrockProtocolVersion;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_1297.class)
public abstract class MixinEntity {
   @Shadow
   protected Object2DoubleMap<class_6862<class_3611>> field_5964;
   @Shadow
   private class_1937 field_6002;

   @Shadow
   public abstract class_238 method_5829();

   @Shadow
   public abstract class_243 method_18798();

   @Shadow
   public abstract void method_18799(class_243 var1);

   @Redirect(method = "method_5630", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1297;method_23320()D"))
   private double subtractMagicOffset(class_1297 instance) {
      return ProtocolTranslator.getTargetVersion().betweenInclusive(ProtocolVersion.v1_16, ProtocolVersion.v1_20_3)
         ? instance.method_23320() - 0.11111111F
         : instance.method_23320();
   }

   @Redirect(
      method = "method_5630",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_3610;method_15763(Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;)F")
   )
   private float addMagicOffset(class_3610 instance, class_1922 blockGetter, class_2338 blockPos) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_15_2)
         ? instance.method_15763(blockGetter, blockPos) + 0.11111111F
         : instance.method_15763(blockGetter, blockPos);
   }

   @Inject(method = "method_5771", at = @At("RETURN"), cancellable = true)
   private void replaceLavaCheck1_13_2(CallbackInfoReturnable<Boolean> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_13_2)) {
         class_238 aabb = this.method_5829().method_35580(0.1F, 0.4F, 0.1F);
         cir.setReturnValue(this.field_6002.method_29556(aabb).anyMatch(key -> key.method_26227().method_15767(class_3486.field_15518)));
      }
   }

   @Inject(method = "method_5796", at = @At("HEAD"), cancellable = true)
   private void cancelSwimming(boolean swimming, CallbackInfo ci) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_12_2) && swimming) {
         ci.cancel();
      }
   }

   @Inject(method = "method_5692", at = @At("HEAD"), cancellable = true)
   private void modifyFluidMovementBoundingBox(class_6862<class_3611> fluidTag, double d, CallbackInfoReturnable<Boolean> cir) {
      if (!ProtocolTranslator.getTargetVersion().newerThan(ProtocolVersion.v1_12_2)
         || ProtocolTranslator.getTargetVersion().equals(BedrockProtocolVersion.bedrockLatest)) {
         class_238 box = this.method_5829().method_1009(0.0, -0.4, 0.0).method_1011(0.001);
         int minX = class_3532.method_15357(box.field_1323);
         int maxX = class_3532.method_15384(box.field_1320);
         int minY = class_3532.method_15357(box.field_1322);
         int maxY = class_3532.method_15384(box.field_1325);
         int minZ = class_3532.method_15357(box.field_1321);
         int maxZ = class_3532.method_15384(box.field_1324);
         if (!this.field_6002.method_22341(minX, minY, minZ, maxX, maxY, maxZ)) {
            cir.setReturnValue(false);
         } else {
            double waterHeight = 0.0;
            boolean foundFluid = false;
            class_243 pushVec = class_243.field_1353;
            class_2339 mutable = new class_2339();

            for (int x = minX; x < maxX; x++) {
               for (int y = minY - 1; y < maxY; y++) {
                  for (int z = minZ; z < maxZ; z++) {
                     mutable.method_10103(x, y, z);
                     class_3610 state = this.field_6002.method_8316(mutable);
                     if (state.method_15767(fluidTag)) {
                        double height = y + state.method_15763(this.field_6002, mutable);
                        if (height >= box.field_1322 - 0.4) {
                           waterHeight = Math.max(height - box.field_1322 + 0.4, waterHeight);
                        }

                        if (y >= minY && maxY >= height) {
                           foundFluid = true;
                           pushVec = pushVec.method_1019(state.method_15758(this.field_6002, mutable));
                        }
                     }
                  }
               }
            }

            if (pushVec.method_1033() > 0.0) {
               pushVec = pushVec.method_1029().method_1021(0.014);
               this.method_18799(this.method_18798().method_1019(pushVec));
            }

            this.field_5964.put(fluidTag, waterHeight);
            cir.setReturnValue(foundFluid);
         }
      }
   }
}
