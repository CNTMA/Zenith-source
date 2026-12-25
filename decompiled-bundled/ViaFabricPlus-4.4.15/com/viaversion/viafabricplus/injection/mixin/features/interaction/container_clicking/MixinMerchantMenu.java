package com.viaversion.viafabricplus.injection.mixin.features.interaction.container_clicking;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1703;
import net.minecraft.class_1713;
import net.minecraft.class_1725;
import net.minecraft.class_1728;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_1914;
import net.minecraft.class_1916;
import net.minecraft.class_310;
import net.minecraft.class_3917;
import net.minecraft.class_636;
import net.minecraft.class_746;
import net.minecraft.class_9306;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_1728.class)
public abstract class MixinMerchantMenu extends class_1703 {
   @Shadow
   @Final
   private class_1725 field_7861;

   @Shadow
   public abstract class_1916 method_17438();

   protected MixinMerchantMenu(@Nullable class_3917<?> type, int syncId) {
      super(type, syncId);
   }

   @Inject(method = "method_20215", at = @At("HEAD"), cancellable = true)
   private void onSwitchTo(int recipeId, CallbackInfo ci) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_13_2)) {
         ci.cancel();
         if (recipeId >= this.method_17438().size()) {
            return;
         }

         class_636 interactionManager = class_310.method_1551().field_1761;
         class_746 player = class_310.method_1551().field_1724;
         if (!this.field_7861.method_5438(0).method_7960()) {
            int count = this.field_7861.method_5438(0).method_7947();
            interactionManager.method_2906(this.field_7763, 0, 0, class_1713.field_7794, player);
            if (count == this.field_7861.method_5438(0).method_7947()) {
               return;
            }
         }

         if (!this.field_7861.method_5438(1).method_7960()) {
            int count = this.field_7861.method_5438(1).method_7947();
            interactionManager.method_2906(this.field_7763, 1, 0, class_1713.field_7794, player);
            if (count == this.field_7861.method_5438(1).method_7947()) {
               return;
            }
         }

         if (this.field_7861.method_5438(0).method_7960() && this.field_7861.method_5438(1).method_7960()) {
            class_1914 tradeOffer = (class_1914)this.method_17438().get(recipeId);
            this.viaFabricPlus$autofill(interactionManager, player, 0, tradeOffer.method_57556());
            tradeOffer.method_57557().ifPresent(item -> this.viaFabricPlus$autofill(interactionManager, player, 1, item));
         }
      }
   }

   @Inject(method = "method_7613", at = @At("HEAD"), cancellable = true)
   private void modifyCanInsertIntoSlot(class_1799 stack, class_1735 slot, CallbackInfoReturnable<Boolean> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_13_2)) {
         cir.setReturnValue(true);
      }
   }

   @Unique
   private void viaFabricPlus$autofill(class_636 interactionManager, class_746 player, int inputSlot, class_9306 stackNeeded) {
      int slot;
      for (slot = 3; slot < 39; slot++) {
         class_1799 itemStack = ((class_1735)this.field_7761.get(slot)).method_7677();
         if (!itemStack.method_7960() && stackNeeded.method_57552(itemStack)) {
            class_1799 itemStack2 = this.field_7861.method_5438(inputSlot);
            if (itemStack2.method_7960() || class_1799.method_31577(itemStack, itemStack2)) {
               break;
            }
         }
      }

      if (slot != 39) {
         boolean wasHoldingItem = !player.field_7512.method_34255().method_7960();
         interactionManager.method_2906(this.field_7763, slot, 0, class_1713.field_7790, player);
         interactionManager.method_2906(this.field_7763, slot, 0, class_1713.field_7793, player);
         interactionManager.method_2906(this.field_7763, inputSlot, 0, class_1713.field_7790, player);
         if (wasHoldingItem) {
            interactionManager.method_2906(this.field_7763, slot, 0, class_1713.field_7790, player);
         }
      }
   }
}
