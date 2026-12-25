package com.viaversion.viafabricplus.injection.mixin.features.movement.limitation;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1291;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_6880;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(class_1309.class)
public abstract class MixinLivingEntity extends class_1297 {
   public MixinLivingEntity(class_1299<?> type, class_1937 world) {
      super(type, world);
   }

   @Shadow
   public abstract boolean method_6059(class_6880<class_1291> var1);

   @Redirect(method = "method_6007", at = @At(value = "INVOKE", target = "Ljava/lang/Object;equals(Ljava/lang/Object;)Z"))
   private boolean useEuclideanDistanceCalculation(Object instance, Object o) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21_4) && instance instanceof class_1299 ? false : instance.equals(o);
   }

   @Redirect(method = "method_61428", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1937;method_22340(Lnet/minecraft/class_2338;)Z"))
   private boolean modifyLoadedCheck(class_1937 instance, class_2338 blockPos) {
      return !ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_13_2)
         ? this.method_73183().method_22340(blockPos)
         : this.method_73183().method_22340(blockPos) && instance.method_8398().method_12123(blockPos.method_10263() >> 4, blockPos.method_10260() >> 4);
   }

   @Redirect(method = "method_6007", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1309;method_38785()V"))
   private void dontResetLevitationFallDistance(class_1309 instance) {
      if (this.method_6059(class_1294.field_5906) || ProtocolTranslator.getTargetVersion().newerThan(ProtocolVersion.v1_12_2)) {
         instance.method_38785();
      }
   }
}
