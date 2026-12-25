package com.viaversion.viafabricplus.injection.mixin.features.block.mining_calculation;

import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalFloatRef;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1291;
import net.minecraft.class_1294;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1937;
import net.minecraft.class_2680;
import net.minecraft.class_5134;
import net.minecraft.class_6880;
import net.raphimc.vialegacy.api.LegacyProtocolVersion;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_1657.class)
public abstract class MixinPlayer extends class_1309 {
   @Shadow
   @Final
   class_1661 field_7514;

   @Shadow
   public abstract boolean method_7305(class_2680 var1);

   protected MixinPlayer(class_1299<? extends class_1309> entityType, class_1937 world) {
      super(entityType, world);
   }

   @Redirect(method = "method_7351", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1657;method_6059(Lnet/minecraft/class_6880;)Z"))
   private boolean changeSpeedCalculation(class_1657 instance, class_6880<class_1291> statusEffect, @Local LocalFloatRef f) {
      boolean hasMiningFatigue = instance.method_6059(statusEffect);
      if (hasMiningFatigue && ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_7_6)) {
         f.set(f.get() * (1.0F - (this.method_6112(class_1294.field_5901).method_5578() + 1) * 0.2F));
         if (f.get() < 0.0F) {
            f.set(0.0F);
         }

         return false;
      } else {
         return hasMiningFatigue;
      }
   }

   @Inject(method = "method_7351", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1292;method_5576(Lnet/minecraft/class_1309;)Z"))
   private void changeSpeedCalculation(class_2680 block, CallbackInfoReturnable<Float> cir, @Local LocalFloatRef f) {
      float efficiency = (float)this.method_45325(class_5134.field_51581);
      if (!(efficiency <= 0.0F)) {
         float speed = this.field_7514.method_7391().method_7924(block);
         if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(LegacyProtocolVersion.r1_4_4tor1_4_5) && this.method_7305(block)) {
            f.set(speed + efficiency);
         } else if ((speed > 1.0F || ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(LegacyProtocolVersion.r1_4_6tor1_4_7))
            && !this.method_6047().method_7960()
            && ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_7_6)) {
            if (speed <= 1.0 && !this.method_7305(block)) {
               f.set(speed + efficiency * 0.08F);
            } else {
               f.set(speed + efficiency);
            }
         }
      }
   }
}
