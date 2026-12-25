package com.viaversion.viafabricplus.injection.mixin.features.entity.metadata_handling;

import com.viaversion.viafabricplus.features.entity.metadata_handling.WolfHealthTracker1_14_4;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1299;
import net.minecraft.class_1321;
import net.minecraft.class_1493;
import net.minecraft.class_1937;
import net.minecraft.class_5354;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(class_1493.class)
public abstract class MixinWolf extends class_1321 implements class_5354 {
   protected MixinWolf(class_1299<? extends class_1321> entityType, class_1937 world) {
      super(entityType, world);
   }

   @Redirect(method = "*", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1493;method_6032()F"))
   private float fixWolfHealth(class_1493 instance) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_14_4)
         ? WolfHealthTracker1_14_4.getWolfHealth(this)
         : instance.method_6032();
   }
}
