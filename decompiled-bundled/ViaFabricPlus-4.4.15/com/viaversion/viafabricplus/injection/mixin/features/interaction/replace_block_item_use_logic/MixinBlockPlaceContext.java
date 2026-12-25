package com.viaversion.viafabricplus.injection.mixin.features.interaction.replace_block_item_use_logic;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viafabricplus.protocoltranslator.impl.ViaFabricPlusMappingDataLoader;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1268;
import net.minecraft.class_1657;
import net.minecraft.class_1750;
import net.minecraft.class_1838;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_3965;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_1750.class)
public abstract class MixinBlockPlaceContext extends class_1838 {
   public MixinBlockPlaceContext(class_1657 player, class_1268 hand, class_3965 hit) {
      super(player, hand, hit);
   }

   @Inject(method = "method_7715", at = @At("HEAD"), cancellable = true)
   private void getPlayerLookDirection1_12_2(CallbackInfoReturnable<class_2350> cir) {
      class_1750 self = (class_1750)this;
      class_1657 player = self.method_8036();
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_12_2)) {
         class_2338 placementPos = self.method_8037();
         double blockPosCenterFactor = ProtocolTranslator.getTargetVersion().newerThan(ProtocolVersion.v1_10) ? 0.5 : 0.0;
         if (Math.abs(player.method_23317() - (placementPos.method_10263() + blockPosCenterFactor)) < 2.0
            && Math.abs(player.method_23321() - (placementPos.method_10260() + blockPosCenterFactor)) < 2.0) {
            double eyeY = player.method_23318() + player.method_18381(player.method_18376());
            if (eyeY - placementPos.method_10264() > 2.0) {
               cir.setReturnValue(class_2350.field_11033);
               return;
            }

            if (placementPos.method_10264() - eyeY > 0.0) {
               cir.setReturnValue(class_2350.field_11036);
               return;
            }
         }

         cir.setReturnValue(player.method_5735());
      }
   }

   @Inject(method = "method_7716", at = @At("RETURN"), cancellable = true)
   private void canPlace1_12_2(CallbackInfoReturnable<Boolean> cir) {
      if (!cir.getReturnValueZ() && ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_12_2)) {
         cir.setReturnValue(
            ViaFabricPlusMappingDataLoader.getBlockMaterial(this.method_8045().method_8320(this.method_8037()).method_26204()).equals("decoration")
               && class_2248.method_9503(this.method_8041().method_7909()).equals(class_2246.field_10535)
         );
      }
   }
}
