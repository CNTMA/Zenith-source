package com.viaversion.viafabricplus.injection.mixin.features.block.shape;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1922;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2577;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3726;
import net.minecraft.class_4970.class_2251;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(class_2577.class)
public abstract class MixinCarpetBlock extends class_2248 {
   @Unique
   private static final class_265 viaFabricPlus$shape_r1_7_10 = class_2248.method_9541(0.0, -1.0E-5, 0.0, 16.0, 0.0, 16.0);

   public MixinCarpetBlock(class_2251 settings) {
      super(settings);
   }

   public class_265 method_9549(class_2680 state, class_1922 world, class_2338 pos, class_3726 context) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_7_6)
         ? viaFabricPlus$shape_r1_7_10
         : super.method_9549(state, world, pos, context);
   }
}
