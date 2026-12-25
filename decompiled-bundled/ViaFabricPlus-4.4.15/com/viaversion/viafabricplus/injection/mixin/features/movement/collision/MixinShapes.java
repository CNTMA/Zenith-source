package com.viaversion.viafabricplus.injection.mixin.features.movement.collision;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_238;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_2350.class_2351;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_259.class)
public abstract class MixinShapes {
   @Inject(method = "method_1085", at = @At("HEAD"), cancellable = true)
   private static void calculateMaxOffset1_12_2(class_2351 axis, class_238 box, Iterable<class_265> shapes, double maxDist, CallbackInfoReturnable<Double> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_12_2)) {
         for (class_265 shape : shapes) {
            for (class_238 shapeBox : shape.method_1090()) {
               maxDist = switch (axis) {
                  case field_11048 -> viaFabricPlus$intersectX(box, shapeBox, maxDist);
                  case field_11052 -> viaFabricPlus$intersectY(box, shapeBox, maxDist);
                  case field_11051 -> viaFabricPlus$intersectZ(box, shapeBox, maxDist);
                  default -> throw new MatchException(null, null);
               };
            }
         }

         cir.setReturnValue(maxDist);
      }
   }

   @Unique
   private static double viaFabricPlus$intersectX(class_238 box, class_238 shapeBox, double maxDist) {
      if (!(box.field_1325 <= shapeBox.field_1322)
         && !(box.field_1322 >= shapeBox.field_1325)
         && !(box.field_1324 <= shapeBox.field_1321)
         && !(box.field_1321 >= shapeBox.field_1324)) {
         if (maxDist > 0.0 && box.field_1320 <= shapeBox.field_1323) {
            double d = shapeBox.field_1323 - box.field_1320;
            if (d < maxDist) {
               maxDist = d;
            }
         } else {
            double e;
            if (maxDist < 0.0 && box.field_1323 >= shapeBox.field_1320 && (e = shapeBox.field_1320 - box.field_1323) > maxDist) {
               maxDist = e;
            }
         }

         return maxDist;
      } else {
         return maxDist;
      }
   }

   @Unique
   private static double viaFabricPlus$intersectY(class_238 playerBox, class_238 shapeBox, double maxDist) {
      if (!(playerBox.field_1320 <= shapeBox.field_1323)
         && !(playerBox.field_1323 >= shapeBox.field_1320)
         && !(playerBox.field_1324 <= shapeBox.field_1321)
         && !(playerBox.field_1321 >= shapeBox.field_1324)) {
         if (maxDist > 0.0 && playerBox.field_1325 <= shapeBox.field_1322) {
            double d = shapeBox.field_1322 - playerBox.field_1325;
            if (d < maxDist) {
               maxDist = d;
            }
         } else {
            double e;
            if (maxDist < 0.0 && playerBox.field_1322 >= shapeBox.field_1325 && (e = shapeBox.field_1325 - playerBox.field_1322) > maxDist) {
               maxDist = e;
            }
         }

         return maxDist;
      } else {
         return maxDist;
      }
   }

   @Unique
   private static double viaFabricPlus$intersectZ(class_238 playerBox, class_238 shapeBox, double maxDist) {
      if (!(playerBox.field_1320 <= shapeBox.field_1323)
         && !(playerBox.field_1323 >= shapeBox.field_1320)
         && !(playerBox.field_1325 <= shapeBox.field_1322)
         && !(playerBox.field_1322 >= shapeBox.field_1325)) {
         if (maxDist > 0.0 && playerBox.field_1324 <= shapeBox.field_1321) {
            double d = shapeBox.field_1321 - playerBox.field_1324;
            if (d < maxDist) {
               maxDist = d;
            }
         } else {
            double e;
            if (maxDist < 0.0 && playerBox.field_1321 >= shapeBox.field_1324 && (e = shapeBox.field_1324 - playerBox.field_1321) > maxDist) {
               maxDist = e;
            }
         }

         return maxDist;
      } else {
         return maxDist;
      }
   }
}
