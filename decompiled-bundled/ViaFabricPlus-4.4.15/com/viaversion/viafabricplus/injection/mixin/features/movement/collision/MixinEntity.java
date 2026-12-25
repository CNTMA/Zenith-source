package com.viaversion.viafabricplus.injection.mixin.features.movement.collision;

import com.google.common.collect.ImmutableList;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import java.util.List;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2349;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3481;
import net.minecraft.class_3532;
import net.minecraft.class_1297.class_10365;
import net.minecraft.class_2350.class_2351;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_1297.class)
public abstract class MixinEntity {
   @Shadow
   private class_243 field_22467;
   @Shadow
   private class_1937 field_6002;

   @Shadow
   public abstract class_238 method_5829();

   @Shadow
   public abstract boolean method_24828();

   @Shadow
   public abstract float method_49476();

   @Shadow
   public abstract class_1937 method_73183();

   @WrapWithCondition(
      method = "method_5784",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1297;method_71966(Lnet/minecraft/class_1297$class_10365;)V")
   )
   private boolean removeExtraCollisionChecks(class_1297 instance, class_10365 queuedCollisionCheck) {
      return ProtocolTranslator.getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_21_5);
   }

   @Redirect(
      method = "method_5784",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_243;method_1027()D", ordinal = 1),
      slice = @Slice(from = @At(value = "INVOKE", target = "Lnet/minecraft/class_1297;method_17835(Lnet/minecraft/class_243;)Lnet/minecraft/class_243;"))
   )
   private double allowSmallValues(class_243 instance) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21) ? Double.MAX_VALUE : instance.method_1027();
   }

   @Inject(method = "method_17835(Lnet/minecraft/class_243;)Lnet/minecraft/class_243;", at = @At("HEAD"), cancellable = true)
   private void use1_20_6StepCollisionCalculation(class_243 movement, CallbackInfoReturnable<class_243> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_20_5)) {
         class_1297 thiz = (class_1297)this;
         class_238 box = this.method_5829();
         List<class_265> collisions = this.method_73183().method_20743(thiz, box.method_18804(movement));
         class_243 adjustedMovement = movement.method_1027() == 0.0 ? movement : class_1297.method_20736(thiz, movement, box, this.method_73183(), collisions);
         boolean changedX = movement.field_1352 != adjustedMovement.field_1352;
         boolean changedY = movement.field_1351 != adjustedMovement.field_1351;
         boolean changedZ = movement.field_1350 != adjustedMovement.field_1350;
         boolean mayTouchGround = this.method_24828() || changedY && movement.field_1351 < 0.0;
         if (this.method_49476() > 0.0F && mayTouchGround && (changedX || changedZ)) {
            class_243 vec3d2 = class_1297.method_20736(
               thiz, new class_243(movement.field_1352, this.method_49476(), movement.field_1350), box, this.method_73183(), collisions
            );
            class_243 vec3d3 = class_1297.method_20736(
               thiz,
               new class_243(0.0, this.method_49476(), 0.0),
               box.method_1012(movement.field_1352, 0.0, movement.field_1350),
               this.method_73183(),
               collisions
            );
            if (vec3d3.field_1351 < this.method_49476()) {
               class_243 vec3d4 = class_1297.method_20736(
                     thiz, new class_243(movement.field_1352, 0.0, movement.field_1350), box.method_997(vec3d3), this.method_73183(), collisions
                  )
                  .method_1019(vec3d3);
               if (vec3d4.method_37268() > vec3d2.method_37268()) {
                  vec3d2 = vec3d4;
               }
            }

            if (vec3d2.method_37268() > adjustedMovement.method_37268()) {
               adjustedMovement = vec3d2.method_1019(
                  class_1297.method_20736(
                     thiz,
                     new class_243(
                        0.0,
                        -vec3d2.field_1351 + (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_13_2) ? 0.0 : movement.field_1351),
                        0.0
                     ),
                     box.method_997(vec3d2),
                     this.method_73183(),
                     collisions
                  )
               );
            }
         }

         cir.setReturnValue(adjustedMovement);
      }
   }

   @Inject(method = "method_43258(F)Lnet/minecraft/class_2338;", at = @At("HEAD"), cancellable = true)
   private void modifyPosWithYOffset(float offset, CallbackInfoReturnable<class_2338> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_19_4)) {
         int i = class_3532.method_15357(this.field_22467.field_1352);
         int j = class_3532.method_15357(
            this.field_22467.field_1351
               - (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_18_2) && offset == 1.0E-5F ? 0.2F : offset)
         );
         int k = class_3532.method_15357(this.field_22467.field_1350);
         class_2338 blockPos = new class_2338(i, j, k);
         if (this.field_6002.method_8320(blockPos).method_26215()) {
            class_2338 downPos = blockPos.method_10074();
            class_2680 blockState = this.field_6002.method_8320(downPos);
            if (blockState.method_26164(class_3481.field_16584)
               || blockState.method_26164(class_3481.field_15504)
               || blockState.method_26204() instanceof class_2349) {
               cir.setReturnValue(downPos);
               return;
            }
         }

         cir.setReturnValue(blockPos);
      }
   }

   @Inject(method = "method_23314", at = @At("HEAD"), cancellable = true)
   private void modifyVelocityAffectingPos(CallbackInfoReturnable<class_2338> cir) {
      ProtocolVersion target = ProtocolTranslator.getTargetVersion();
      if (target.olderThanOrEqualTo(ProtocolVersion.v1_19_4)) {
         cir.setReturnValue(
            class_2338.method_49637(
               this.field_22467.field_1352,
               this.method_5829().field_1322 - (target.olderThanOrEqualTo(ProtocolVersion.v1_14_4) ? 1.0 : 0.5000001),
               this.field_22467.field_1350
            )
         );
      }
   }

   @Redirect(
      method = {
            "method_20737(Lnet/minecraft/class_243;Lnet/minecraft/class_238;Ljava/util/List;)Lnet/minecraft/class_243;",
            "method_65037(Ljava/util/List;Lnet/minecraft/class_10774$class_10775;)V"
      },
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_2350;method_73163(Lnet/minecraft/class_243;)Lcom/google/common/collect/ImmutableList;")
   )
   private static ImmutableList<class_2351> alwaysSortYXZ(class_243 movement) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_13_2) ? class_2350.field_61964 : class_2350.method_73163(movement);
   }

   @Redirect(method = "method_5784", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_3532;method_20390(DD)Z"))
   private static boolean horizontalExactCollisionEqualness(double a, double b) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_12_2) ? a == b : class_3532.method_20390(a, b);
   }
}
