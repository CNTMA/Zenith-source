package com.viaversion.viafabricplus.injection.mixin.features.bedrock.block;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import java.util.Map;
import net.minecraft.class_2350;
import net.minecraft.class_2383;
import net.minecraft.class_2533;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2746;
import net.minecraft.class_2754;
import net.minecraft.class_2760;
import net.minecraft.class_4970.class_2251;
import net.raphimc.viabedrock.api.BedrockProtocolVersion;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(class_2533.class)
public abstract class MixinTrapDoorBlock extends class_2383 {
   @Unique
   private static final Map<class_2350, class_265> viaFabricPlus$shape_bedrock = Map.of(
      class_2350.field_11043,
      class_259.method_1081(0.0, 0.0, 0.8175, 1.0, 1.0, 1.0),
      class_2350.field_11035,
      class_259.method_1081(0.0, 0.0, 0.0, 1.0, 1.0, 0.1825),
      class_2350.field_11039,
      class_259.method_1081(0.8175, 0.0, 0.0, 1.0, 1.0, 1.0),
      class_2350.field_11034,
      class_259.method_1081(0.0, 0.0, 0.0, 0.1825, 1.0, 1.0),
      class_2350.field_11033,
      class_259.method_1081(0.0, 0.8175, 0.0, 1.0, 1.0, 1.0),
      class_2350.field_11036,
      class_259.method_1081(0.0, 0.0, 0.0, 1.0, 0.1825, 1.0)
   );
   @Shadow
   @Final
   private static Map<class_2350, class_265> field_55805;
   @Shadow
   @Final
   public static class_2754<class_2760> field_11625;
   @Shadow
   @Final
   public static class_2746 field_11631;

   public MixinTrapDoorBlock(class_2251 settings) {
      super(settings);
   }

   @Redirect(method = "method_9530", at = @At(value = "FIELD", target = "Lnet/minecraft/class_2533;field_55805:Ljava/util/Map;"))
   private Map<class_2350, class_265> changeOutlineShape() {
      return ProtocolTranslator.getTargetVersion().equals(BedrockProtocolVersion.bedrockLatest) ? viaFabricPlus$shape_bedrock : field_55805;
   }

   public class_265 method_9571(class_2680 state) {
      return ProtocolTranslator.getTargetVersion().equals(BedrockProtocolVersion.bedrockLatest)
         ? field_55805.get(
            state.method_11654(field_11631)
               ? state.method_11654(field_11177)
               : (state.method_11654(field_11625) == class_2760.field_12619 ? class_2350.field_11033 : class_2350.field_11036)
         )
         : super.method_9571(state);
   }
}
