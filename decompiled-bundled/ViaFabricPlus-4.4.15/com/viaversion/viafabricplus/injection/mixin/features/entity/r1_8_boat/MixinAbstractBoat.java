package com.viaversion.viafabricplus.injection.mixin.features.entity.r1_8_boat;

import com.viaversion.viafabricplus.features.entity.r1_8_boat.PositionInterpolator1_8;
import com.viaversion.viafabricplus.injection.access.entity.r1_8_boat.IAbstractBoat;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_10255;
import net.minecraft.class_10584;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1313;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_3486;
import net.minecraft.class_3532;
import net.minecraft.class_8836;
import net.minecraft.class_10255.class_1691;
import net.minecraft.class_10584.class_10585;
import net.raphimc.vialegacy.api.LegacyProtocolVersion;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_10255.class)
public abstract class MixinAbstractBoat extends class_8836 implements IAbstractBoat {
   @Shadow
   private class_1691 field_54433;
   @Unique
   private final class_10584 viaFabricPlus$positionInterpolator = new PositionInterpolator1_8((class_10255)this);
   @Unique
   private double viaFabricPlus$speedMultiplier = 0.07;
   @Unique
   private int viaFabricPlus$boatInterpolationSteps;
   @Unique
   private class_243 viaFabricPlus$boatVelocity = class_243.field_1353;

   @Shadow
   public abstract class_10584 method_66233();

   public MixinAbstractBoat(class_1299<?> entityType, class_1937 world) {
      super(entityType, world);
   }

   @Inject(method = "method_5697", at = @At("HEAD"), cancellable = true)
   private void pushAwayFrom1_8(class_1297 entity, CallbackInfo ci) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_8)) {
         ci.cancel();
         super.method_5697(entity);
      }
   }

   @Inject(method = "method_66233", at = @At("HEAD"), cancellable = true)
   private void replaceInterpolation(CallbackInfoReturnable<class_10584> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_8)) {
         cir.setReturnValue(this.viaFabricPlus$positionInterpolator);
      }
   }

   public void method_5750(class_243 clientVelocity) {
      super.method_5750(clientVelocity);
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_8)) {
         this.viaFabricPlus$boatVelocity = clientVelocity;
      }
   }

   @Inject(method = "method_5773", at = @At("HEAD"), cancellable = true)
   private void tick1_8(CallbackInfo ci) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_8)) {
         ci.cancel();
         super.method_5773();
         if (this.method_54295() > 0) {
            this.method_54299(this.method_54295() - 1);
         }

         if (this.method_54294() > 0.0F) {
            this.method_54297(this.method_54294() - 1.0F);
         }

         this.field_6014 = this.method_23317();
         this.field_6036 = this.method_23318();
         this.field_5969 = this.method_23321();
         int yPartitions = 5;
         double percentSubmerged = 0.0;

         for (int partitionIndex = 0; partitionIndex < 5; partitionIndex++) {
            double minY = this.method_5829().field_1322 + this.method_5829().method_17940() * partitionIndex / 5.0 - 0.125;
            double maxY = this.method_5829().field_1322 + this.method_5829().method_17940() * (partitionIndex + 1) / 5.0 - 0.125;
            class_238 box = new class_238(
               this.method_5829().field_1323, minY, this.method_5829().field_1321, this.method_5829().field_1320, maxY, this.method_5829().field_1324
            );
            if (class_2338.method_29715(box).anyMatch(posx -> this.method_73183().method_8316(posx).method_15767(class_3486.field_15517))) {
               percentSubmerged += 0.2;
            }
         }

         double oldHorizontalSpeed = this.method_18798().method_37267();
         if (oldHorizontalSpeed > (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_7_6) ? 0.2625 : 0.2975)) {
            double rx = Math.cos(this.method_36454() * Math.PI / 180.0);
            double rz = Math.sin(this.method_36454() * Math.PI / 180.0);

            for (int i = 0; i < 1.0 + oldHorizontalSpeed * 60.0; i++) {
               double dForward = this.field_5974.method_43057() * 2.0F - 1.0F;
               double dSideways = (this.field_5974.method_43048(2) * 2 - 1) * 0.7;
               if (this.field_5974.method_43056()) {
                  double x = this.method_23317() - rx * dForward * 0.8 + rz * dSideways;
                  double z = this.method_23321() - rz * dForward * 0.8 - rx * dSideways;
                  this.method_73183()
                     .method_8406(
                        class_2398.field_11202,
                        x,
                        this.method_23318() - 0.125,
                        z,
                        this.method_18798().field_1352,
                        this.method_18798().field_1351,
                        this.method_18798().field_1350
                     );
               } else {
                  double x = this.method_23317() + rx + rz * dForward * 0.7;
                  double z = this.method_23321() + rz - rx * dForward * 0.7;
                  this.method_73183()
                     .method_8406(
                        class_2398.field_11202,
                        x,
                        this.method_23318() - 0.125,
                        z,
                        this.method_18798().field_1352,
                        this.method_18798().field_1351,
                        this.method_18798().field_1350
                     );
               }
            }
         }

         if (this.method_73183().method_8608() && !this.method_5782()) {
            if (this.viaFabricPlus$boatInterpolationSteps > 0) {
               class_10585 data = this.viaFabricPlus$positionInterpolator.field_55666;
               double newX = this.method_23317() + (data.field_55671.field_1352 - this.method_23317()) / this.viaFabricPlus$boatInterpolationSteps;
               double newY = this.method_23318() + (data.field_55671.field_1351 - this.method_23318()) / this.viaFabricPlus$boatInterpolationSteps;
               double newZ = this.method_23321() + (data.field_55671.field_1350 - this.method_23321()) / this.viaFabricPlus$boatInterpolationSteps;
               double newYaw = this.method_36454()
                  + class_3532.method_15393(data.field_55672 - this.method_36454()) / this.viaFabricPlus$boatInterpolationSteps;
               double newPitch = this.method_36455() + (data.field_55673 - this.method_36455()) / this.viaFabricPlus$boatInterpolationSteps;
               this.viaFabricPlus$boatInterpolationSteps--;
               this.method_5814(newX, newY, newZ);
               this.method_5710((float)newYaw, (float)newPitch);
            } else {
               this.method_5814(
                  this.method_23317() + this.method_18798().field_1352,
                  this.method_23318() + this.method_18798().field_1351,
                  this.method_23321() + this.method_18798().field_1350
               );
               if (this.method_24828()) {
                  this.method_18799(this.method_18798().method_1021(0.5));
               }

               this.method_18799(this.method_18798().method_18805(0.99, 0.95, 0.99));
            }
         } else {
            if (percentSubmerged < 1.0) {
               double normalizedDistanceFromMiddle = percentSubmerged * 2.0 - 1.0;
               this.method_18799(this.method_18798().method_1031(0.0, 0.04 * normalizedDistanceFromMiddle, 0.0));
            } else {
               if (this.method_18798().field_1351 < 0.0) {
                  this.method_18799(this.method_18798().method_18805(1.0, 0.5, 1.0));
               }

               this.method_18799(this.method_18798().method_1031(0.0, 0.007, 0.0));
            }

            if (this.method_5642() != null) {
               class_1309 passenger = this.method_5642();
               if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(LegacyProtocolVersion.r1_5_2)) {
                  double xAcceleration = passenger.method_18798().field_1352 * this.viaFabricPlus$speedMultiplier;
                  double zAcceleration = passenger.method_18798().field_1350 * this.viaFabricPlus$speedMultiplier;
                  this.method_18799(this.method_18798().method_1031(xAcceleration, 0.0, zAcceleration));
               } else if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(LegacyProtocolVersion.r1_6_4)) {
                  if (passenger.field_6250 > 0.0F) {
                     double xAcceleration = -Math.sin(passenger.method_36454() * Math.PI / 180.0) * this.viaFabricPlus$speedMultiplier * 0.05;
                     double zAcceleration = Math.cos(passenger.method_36454() * Math.PI / 180.0) * this.viaFabricPlus$speedMultiplier * 0.05;
                     this.method_18799(this.method_18798().method_1031(xAcceleration, 0.0, zAcceleration));
                  }
               } else {
                  float boatAngle = passenger.method_36454() - passenger.field_6212 * 90.0F;
                  double xAcceleration = -Math.sin(boatAngle * Math.PI / 180.0) * this.viaFabricPlus$speedMultiplier * passenger.field_6250 * 0.05;
                  double zAcceleration = Math.cos(boatAngle * Math.PI / 180.0) * this.viaFabricPlus$speedMultiplier * passenger.field_6250 * 0.05;
                  this.method_18799(this.method_18798().method_1031(xAcceleration, 0.0, zAcceleration));
               }
            }

            double newHorizontalSpeed = this.method_18798().method_37267();
            if (newHorizontalSpeed > 0.35) {
               double multiplier = 0.35 / newHorizontalSpeed;
               this.method_18799(this.method_18798().method_18805(multiplier, 1.0, multiplier));
               newHorizontalSpeed = 0.35;
            }

            if (newHorizontalSpeed > oldHorizontalSpeed && this.viaFabricPlus$speedMultiplier < 0.35) {
               this.viaFabricPlus$speedMultiplier = this.viaFabricPlus$speedMultiplier + (0.35 - this.viaFabricPlus$speedMultiplier) / 35.0;
               if (this.viaFabricPlus$speedMultiplier > 0.35) {
                  this.viaFabricPlus$speedMultiplier = 0.35;
               }
            } else {
               this.viaFabricPlus$speedMultiplier = this.viaFabricPlus$speedMultiplier - (this.viaFabricPlus$speedMultiplier - 0.07) / 35.0;
               if (this.viaFabricPlus$speedMultiplier < 0.07) {
                  this.viaFabricPlus$speedMultiplier = 0.07;
               }
            }

            if (ProtocolTranslator.getTargetVersion().newerThan(LegacyProtocolVersion.r1_6_4)) {
               for (int i = 0; i < 4; i++) {
                  int dx = class_3532.method_15357(this.method_23317() + (i % 2 - 0.5) * 0.8);
                  int dz = class_3532.method_15357(this.method_23321() + (i / 2 - 0.5) * 0.8);

                  for (int ddy = 0; ddy < 2; ddy++) {
                     int dy = class_3532.method_15357(this.method_23318()) + ddy;
                     class_2338 pos = new class_2338(dx, dy, dz);
                     class_2248 block = this.method_73183().method_8320(pos).method_26204();
                     if (block == class_2246.field_10477) {
                        this.method_73183().method_8501(pos, class_2246.field_10124.method_9564());
                        this.field_5976 = false;
                     } else if (block == class_2246.field_10588) {
                        this.method_73183().method_22352(pos, true);
                        this.field_5976 = false;
                     }
                  }
               }
            }

            if (this.method_24828()) {
               this.method_18799(this.method_18798().method_1021(0.5));
            }

            this.method_5784(class_1313.field_6308, this.method_18798());
            if (!this.field_5976 || oldHorizontalSpeed <= 0.2975) {
               this.method_18799(this.method_18798().method_18805(0.99, 0.95, 0.99));
            }

            this.method_36457(0.0F);
            double deltaX = this.field_6014 - this.method_23317();
            double deltaZ = this.field_5969 - this.method_23321();
            if (deltaX * deltaX + deltaZ * deltaZ > 0.001) {
               double yawDelta = class_3532.method_15350(
                  class_3532.method_15338(class_3532.method_15349(deltaZ, deltaX) * 180.0 / Math.PI - this.method_36454()), -20.0, 20.0
               );
               this.method_36456((float)(this.method_36454() + yawDelta));
            }
         }
      }
   }

   @Inject(method = "method_5644", at = @At("HEAD"), cancellable = true)
   private void onPassengerLookAround1_8(class_1297 passenger, CallbackInfo ci) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_8)) {
         ci.cancel();
         super.method_5644(passenger);
      }
   }

   @Inject(method = "method_5623", at = @At("HEAD"), cancellable = true)
   private void fall1_8(double heightDifference, boolean onGround, class_2680 state, class_2338 landedPosition, CallbackInfo ci) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(LegacyProtocolVersion.r1_6_4)) {
         ci.cancel();
         super.method_5623(heightDifference, onGround, state, landedPosition);
      } else if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_8)) {
         this.field_54433 = class_1691.field_7719;
      }
   }

   @Inject(method = "method_5818", at = @At("HEAD"), cancellable = true)
   private void canAddPassenger1_8(class_1297 passenger, CallbackInfoReturnable<Boolean> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_8)) {
         cir.setReturnValue(super.method_5818(passenger));
      }
   }

   @Override
   public void viaFabricPlus$setBoatInterpolationSteps(int steps) {
      this.viaFabricPlus$boatInterpolationSteps = steps;
   }

   @Override
   public class_243 viaFabricPlus$getBoatVelocity() {
      return this.viaFabricPlus$boatVelocity;
   }

   @Override
   public void viaFabricPlus$setBoatVelocity(class_243 velocity) {
      this.viaFabricPlus$boatVelocity = velocity;
   }
}
