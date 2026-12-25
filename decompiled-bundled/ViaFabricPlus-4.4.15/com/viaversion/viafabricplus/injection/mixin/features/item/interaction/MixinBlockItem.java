package com.viaversion.viafabricplus.injection.mixin.features.item.interaction;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1747;
import net.minecraft.class_1750;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2281;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_2745;
import net.minecraft.class_2350.class_2353;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_1747.class)
public abstract class MixinBlockItem {
   @Inject(method = "method_7709", at = @At("HEAD"), cancellable = true)
   private void checkChestPlacement(class_1750 context, class_2680 state, CallbackInfoReturnable<Boolean> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_12_2)) {
         class_2248 block = state.method_26204();
         if (block == class_2246.field_10034 || block == class_2246.field_10380) {
            class_1937 world = context.method_8045();
            class_2338 pos = context.method_8037();
            boolean foundAdjChest = false;

            for (class_2350 dir : class_2353.field_11062) {
               class_2680 otherState = world.method_8320(pos.method_10093(dir));
               if (otherState.method_26204() == block) {
                  if (foundAdjChest) {
                     cir.setReturnValue(false);
                     return;
                  }

                  foundAdjChest = true;
                  if (otherState.method_11654(class_2281.field_10770) != class_2745.field_12569) {
                     cir.setReturnValue(false);
                     return;
                  }
               }
            }
         }
      }
   }
}
