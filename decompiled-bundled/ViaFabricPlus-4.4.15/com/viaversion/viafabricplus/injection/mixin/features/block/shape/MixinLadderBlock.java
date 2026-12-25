package com.viaversion.viafabricplus.injection.mixin.features.block.shape;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import java.util.Map;
import net.minecraft.class_2248;
import net.minecraft.class_2350;
import net.minecraft.class_2399;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2754;
import net.minecraft.class_4970.class_2251;
import net.raphimc.viabedrock.api.BedrockProtocolVersion;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(class_2399.class)
public abstract class MixinLadderBlock extends class_2248 {
   @Unique
   private static final Map<class_2350, class_265> viaFabricPlus$shapes_r1_8_x = Map.of(
      class_2350.field_11043,
      class_2248.method_9541(0.0, 0.0, 14.0, 16.0, 16.0, 16.0),
      class_2350.field_11035,
      class_2248.method_9541(0.0, 0.0, 0.0, 16.0, 16.0, 2.0),
      class_2350.field_11039,
      class_2248.method_9541(14.0, 0.0, 0.0, 16.0, 16.0, 16.0),
      class_2350.field_11034,
      class_2248.method_9541(0.0, 0.0, 0.0, 2.0, 16.0, 16.0)
   );
   @Unique
   private static final Map<class_2350, class_265> viaFabricPlus$shapes_bedrock = Map.of(
      class_2350.field_11043,
      class_259.method_1081(0.0, 0.0, 0.8125, 1.0, 1.0, 1.0),
      class_2350.field_11035,
      class_259.method_1081(0.0, 0.0, 0.0, 1.0, 1.0, 0.1875),
      class_2350.field_11039,
      class_259.method_1081(0.8125, 0.0, 0.0, 1.0, 1.0, 1.0),
      class_2350.field_11034,
      class_259.method_1081(0.0, 0.0, 0.0, 0.1875, 1.0, 1.0)
   );
   @Shadow
   @Final
   public static Map<class_2350, class_265> field_55768;
   @Shadow
   @Final
   public static class_2754<class_2350> field_11253;

   public MixinLadderBlock(class_2251 settings) {
      super(settings);
   }

   @Redirect(method = "method_9530", at = @At(value = "FIELD", target = "Lnet/minecraft/class_2399;field_55768:Ljava/util/Map;"))
   private Map<class_2350, class_265> changeOutlineShape() {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_8)) {
         return viaFabricPlus$shapes_r1_8_x;
      } else {
         return ProtocolTranslator.getTargetVersion().equals(BedrockProtocolVersion.bedrockLatest) ? viaFabricPlus$shapes_bedrock : field_55768;
      }
   }

   public class_265 method_9571(class_2680 state) {
      return !ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_8)
            && !ProtocolTranslator.getTargetVersion().equals(BedrockProtocolVersion.bedrockLatest)
         ? super.method_9571(state)
         : field_55768.get(state.method_11654(field_11253));
   }
}
