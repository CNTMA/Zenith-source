package com.viaversion.viafabricplus.injection.mixin.features.entity.pose;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_4050;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_1657.class)
public abstract class MixinPlayer extends class_1309 {
   protected MixinPlayer(class_1299<? extends class_1309> entityType, class_1937 world) {
      super(entityType, world);
   }

   @Inject(method = "method_7318", at = @At("HEAD"), cancellable = true)
   private void onUpdatePose(CallbackInfo ci) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_13_2)) {
         class_4050 pose;
         if (this.method_6128()) {
            pose = class_4050.field_18077;
         } else if (this.method_6113()) {
            pose = class_4050.field_18078;
         } else if (this.method_5681()) {
            pose = class_4050.field_18079;
         } else if (this.method_6123()) {
            pose = class_4050.field_18080;
         } else if (this.method_5715()) {
            pose = class_4050.field_18081;
         } else {
            pose = class_4050.field_18076;
         }

         this.method_18380(pose);
         ci.cancel();
      }
   }
}
