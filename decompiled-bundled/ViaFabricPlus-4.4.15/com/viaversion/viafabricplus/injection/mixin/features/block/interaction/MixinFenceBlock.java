package com.viaversion.viafabricplus.injection.mixin.features.block.interaction;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1937;
import net.minecraft.class_2310;
import net.minecraft.class_2338;
import net.minecraft.class_2354;
import net.minecraft.class_2680;
import net.minecraft.class_3965;
import net.minecraft.class_4970.class_2251;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(class_2354.class)
public abstract class MixinFenceBlock extends class_2310 {
   protected MixinFenceBlock(float radius1, float radius2, float boundingHeight1, float boundingHeight2, float collisionHeight, class_2251 settings) {
      super(radius1, radius2, boundingHeight1, boundingHeight2, collisionHeight, settings);
   }

   protected class_1269 method_55765(class_1799 stack, class_2680 state, class_1937 world, class_2338 pos, class_1657 player, class_1268 hand, class_3965 hit) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21)) {
         return (class_1269)(stack.method_31574(class_1802.field_8719) ? class_1269.field_5812 : class_1269.field_5811);
      } else {
         return (class_1269)(ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_10)
            ? class_1269.field_5812
            : super.method_55765(stack, state, world, pos, player, hand, hit));
      }
   }
}
