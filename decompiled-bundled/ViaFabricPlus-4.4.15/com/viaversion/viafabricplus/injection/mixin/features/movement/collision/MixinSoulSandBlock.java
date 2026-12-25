package com.viaversion.viafabricplus.injection.mixin.features.movement.collision;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_10774;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2492;
import net.minecraft.class_2680;
import net.minecraft.class_4970.class_2251;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(class_2492.class)
public abstract class MixinSoulSandBlock extends class_2248 {
   public MixinSoulSandBlock(class_2251 settings) {
      super(settings);
   }

   protected void method_9548(class_2680 state, class_1937 world, class_2338 pos, class_1297 entity, class_10774 handler, boolean bl) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_14_4)) {
         entity.method_18799(entity.method_18798().method_18805(0.4, 1.0, 0.4));
      }
   }

   public float method_23349() {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_14_4) ? 1.0F : super.method_23349();
   }
}
