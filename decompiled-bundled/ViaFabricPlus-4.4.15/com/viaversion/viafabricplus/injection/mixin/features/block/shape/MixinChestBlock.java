package com.viaversion.viafabricplus.injection.mixin.features.block.shape;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import java.util.Map;
import java.util.function.Supplier;
import net.minecraft.class_1922;
import net.minecraft.class_2281;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_259;
import net.minecraft.class_2591;
import net.minecraft.class_2595;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2745;
import net.minecraft.class_2754;
import net.minecraft.class_3726;
import net.minecraft.class_4739;
import net.minecraft.class_4970.class_2251;
import net.raphimc.viabedrock.api.BedrockProtocolVersion;
import net.raphimc.vialegacy.api.LegacyProtocolVersion;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_2281.class)
public abstract class MixinChestBlock extends class_4739<class_2595> {
   @Unique
   private static final class_265 viaFabricPlus$single_chest_shape_bedrock = class_259.method_1081(0.025, 0.0, 0.025, 0.975, 0.95, 0.975);
   @Unique
   private static final Map<class_2350, class_265> viaFabricPlus$double_chest_shapes_bedrock = Map.of(
      class_2350.field_11043,
      class_259.method_1081(0.025, 0.0, 0.0, 0.975, 0.95, 0.975),
      class_2350.field_11035,
      class_259.method_1081(0.025, 0.0, 0.025, 0.975, 0.95, 1.0),
      class_2350.field_11039,
      class_259.method_1081(0.0, 0.0, 0.025, 0.975, 0.95, 0.975),
      class_2350.field_11034,
      class_259.method_1081(0.025, 0.0, 0.025, 1.0, 0.95, 0.975)
   );
   @Shadow
   @Final
   private static Map<class_2350, class_265> field_55748;
   @Shadow
   @Final
   private static class_265 field_55747;
   @Shadow
   @Final
   public static class_2754<class_2745> field_10770;

   @Shadow
   public static class_2350 method_9758(class_2680 state) {
      return null;
   }

   protected MixinChestBlock(class_2251 settings, Supplier<class_2591<? extends class_2595>> blockEntityTypeSupplier) {
      super(settings, blockEntityTypeSupplier);
   }

   @Inject(method = "method_9530", at = @At("HEAD"), cancellable = true)
   private void changeOutlineShape(class_2680 state, class_1922 world, class_2338 pos, class_3726 context, CallbackInfoReturnable<class_265> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(LegacyProtocolVersion.r1_4_2)) {
         cir.setReturnValue(class_259.method_1077());
      } else if (ProtocolTranslator.getTargetVersion().equals(BedrockProtocolVersion.bedrockLatest)) {
         cir.setReturnValue(switch ((class_2745)state.method_11654(field_10770)) {
            case field_12569 -> viaFabricPlus$single_chest_shape_bedrock;
            case field_12574, field_12571 -> (class_265)viaFabricPlus$double_chest_shapes_bedrock.get(method_9758(state));
            default -> throw new MatchException(null, null);
         });
      }
   }

   public class_265 method_9571(class_2680 state) {
      if (!ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(LegacyProtocolVersion.r1_4_2)
         && !ProtocolTranslator.getTargetVersion().equals(BedrockProtocolVersion.bedrockLatest)) {
         return super.method_9571(state);
      } else {
         return state.method_11654(class_2281.field_10770) == class_2745.field_12569 ? field_55747 : field_55748.get(class_2281.method_9758(state));
      }
   }
}
