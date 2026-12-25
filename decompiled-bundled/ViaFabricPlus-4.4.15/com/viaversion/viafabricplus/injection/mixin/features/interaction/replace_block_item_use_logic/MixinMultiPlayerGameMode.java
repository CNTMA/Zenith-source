package com.viaversion.viafabricplus.injection.mixin.features.interaction.replace_block_item_use_logic;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.sugar.Local;
import com.viaversion.viafabricplus.features.interaction.replace_block_placement_logic.ActionResultException1_12_2;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viafabricplus.protocoltranslator.impl.provider.viaversion.ViaFabricPlusHandItemProvider;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import java.util.Objects;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1747;
import net.minecraft.class_1750;
import net.minecraft.class_1799;
import net.minecraft.class_1838;
import net.minecraft.class_1934;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2488;
import net.minecraft.class_2596;
import net.minecraft.class_2680;
import net.minecraft.class_2885;
import net.minecraft.class_2886;
import net.minecraft.class_310;
import net.minecraft.class_3965;
import net.minecraft.class_634;
import net.minecraft.class_636;
import net.minecraft.class_638;
import net.minecraft.class_7204;
import net.minecraft.class_746;
import net.minecraft.class_1269.class_9860;
import net.minecraft.class_2828.class_2830;
import org.apache.commons.lang3.mutable.MutableObject;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_636.class)
public abstract class MixinMultiPlayerGameMode {
   @Shadow
   @Final
   private class_310 field_3712;
   @Shadow
   @Final
   private class_634 field_3720;
   @Shadow
   private class_2338 field_3714;
   @Shadow
   private float field_3715;
   @Shadow
   private class_1934 field_3719;
   @Shadow
   private boolean field_3717;

   @Shadow
   protected abstract class_1269 method_41934(class_746 var1, class_1268 var2, class_3965 var3);

   @Shadow
   protected abstract void method_41931(class_638 var1, class_7204 var2);

   @Redirect(method = "method_41934", at = @At(value = "FIELD", target = "Lnet/minecraft/class_1269;field_21466:Lnet/minecraft/class_1269$class_9860;"))
   private class_9860 changeSpectatorAction() {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21) ? class_1269.field_5812 : class_1269.field_21466;
   }

   @Inject(method = "method_2919", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_636;method_2911()V", shift = Shift.AFTER))
   private void sendPlayerPosPacket(class_1657 player, class_1268 hand, CallbackInfoReturnable<class_1269> cir) {
      if (ProtocolTranslator.getTargetVersion().betweenInclusive(ProtocolVersion.v1_17, ProtocolVersion.v1_20_5)) {
         this.field_3720
            .method_52787(
               new class_2830(
                  player.method_23317(),
                  player.method_23318(),
                  player.method_23321(),
                  player.method_36454(),
                  player.method_36455(),
                  player.method_24828(),
                  player.field_5976
               )
            );
      }
   }

   @Inject(method = "method_51888", at = @At("HEAD"), cancellable = true)
   private void changeCalculation(CallbackInfoReturnable<Integer> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_19_4)) {
         cir.setReturnValue((int)(this.field_3715 * 10.0F) - 1);
      }
   }

   @WrapWithCondition(
      method = "method_2919",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_636;method_41931(Lnet/minecraft/class_638;Lnet/minecraft/class_7204;)V")
   )
   private boolean fixPacketOrder(class_636 instance, class_638 clientLevel, class_7204 predictiveAction, class_1657 player, class_1268 interactionHand) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_18_2)) {
         this.field_3720.method_52787(new class_2886(interactionHand, 0, player.method_36454(), player.method_36455()));
         predictiveAction.predict(0);
         return false;
      } else {
         return true;
      }
   }

   @Redirect(
      method = {"method_41936", "method_41935"},
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_636;method_2899(Lnet/minecraft/class_2338;)Z")
   )
   private boolean checkFireBlock(class_636 instance, class_2338 pos, @Local(argsOnly = true) class_2350 direction) {
      return !ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_15_2)
         ? instance.method_2899(pos)
         : !this.viaFabricPlus$extinguishFire(pos, direction) && instance.method_2899(pos);
   }

   @Inject(method = "method_2899", at = @At("TAIL"))
   private void resetBlockBreaking(class_2338 pos, CallbackInfoReturnable<Boolean> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_14_3)) {
         this.field_3714 = new class_2338(this.field_3714.method_10263(), -1, this.field_3714.method_10260());
      }
   }

   @Inject(method = "method_41934", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1799;method_7960()Z", ordinal = 2))
   private void interactBlock1_12_2(class_746 player, class_1268 hand, class_3965 hitResult, CallbackInfoReturnable<class_1269> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_12_2)) {
         class_1799 itemStack = player.method_5998(hand);
         class_3965 checkHitResult = hitResult;
         if (itemStack.method_7909() instanceof class_1747) {
            class_2680 clickedBlock = this.field_3712.field_1687.method_8320(hitResult.method_17777());
            if (clickedBlock.method_26204().equals(class_2246.field_10477) && (Integer)clickedBlock.method_11654(class_2488.field_11518) == 1) {
               checkHitResult = hitResult.method_17779(class_2350.field_11036);
            }

            class_1838 itemUsageContext = new class_1838(player, hand, checkHitResult);
            class_1750 itemPlacementContext = new class_1750(itemUsageContext);
            if (!itemPlacementContext.method_7716() || ((class_1747)itemPlacementContext.method_8041().method_7909()).method_7707(itemPlacementContext) == null
               )
             {
               throw new ActionResultException1_12_2(class_1269.field_5811);
            }
         }

         this.field_3720.method_52787(new class_2885(hand, hitResult, 0));
         if (itemStack.method_7960()) {
            throw new ActionResultException1_12_2(class_1269.field_5811);
         }

         class_1838 itemUsageContext = new class_1838(player, hand, checkHitResult);
         class_1269 actionResult;
         if (this.field_3719.method_8386()) {
            int count = itemStack.method_7947();
            actionResult = itemStack.method_7981(itemUsageContext);
            itemStack.method_7939(count);
         } else {
            actionResult = itemStack.method_7981(itemUsageContext);
         }

         if (!actionResult.method_23665()) {
            actionResult = class_1269.field_5811;
         }

         throw new ActionResultException1_12_2(actionResult);
      }
   }

   @Inject(method = "method_2919", at = @At("HEAD"), cancellable = true)
   private void cancelOffHandItemInteract(class_1657 player, class_1268 hand, CallbackInfoReturnable<class_1269> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_8) && !class_1268.field_5808.equals(hand)) {
         cir.setReturnValue(class_1269.field_5811);
      }
   }

   @Inject(method = "method_2896", at = @At("HEAD"), cancellable = true)
   private void cancelOffHandBlockPlace(class_746 player, class_1268 hand, class_3965 hitResult, CallbackInfoReturnable<class_1269> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_8) && !class_1268.field_5808.equals(hand)) {
         cir.setReturnValue(class_1269.field_5811);
      }
   }

   @Redirect(
      method = "method_41929",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1799;method_7913(Lnet/minecraft/class_1937;Lnet/minecraft/class_1657;Lnet/minecraft/class_1268;)Lnet/minecraft/class_1269;"
      )
   )
   private class_1269 eitherSuccessOrPass(class_1799 instance, class_1937 world, class_1657 user, class_1268 hand, @Local class_1799 itemStack) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_8)) {
         int count = instance.method_7947();
         class_1269 actionResult = instance.method_7913(world, user, hand);
         class_1799 output;
         if (actionResult instanceof class_9860 success) {
            output = Objects.requireNonNullElseGet(success.method_61396(), () -> user.method_5998(hand));
         } else {
            output = user.method_5998(hand);
         }

         boolean accepted = !output.method_7960() && (output != itemStack || output.method_7947() != count);
         if (actionResult.method_23665() == accepted) {
            return actionResult;
         } else {
            return (class_1269)(accepted ? class_1269.field_5812.method_61393(output) : class_1269.field_5811);
         }
      } else {
         return instance.method_7913(world, user, hand);
      }
   }

   @Inject(method = "method_41929", at = @At("HEAD"))
   private void trackLastUsedItem(
      class_1268 hand, class_1657 playerEntity, MutableObject<class_1269> mutableObject, int sequence, CallbackInfoReturnable<class_2596<?>> cir
   ) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_8)) {
         ViaFabricPlusHandItemProvider.lastUsedItem = playerEntity.method_5998(hand).method_7972();
      }
   }

   @Overwrite
   private class_2596<?> method_41933(
      MutableObject<class_1269> mutableObject, class_746 clientPlayerEntity, class_1268 hand, class_3965 blockHitResult, int sequence
   ) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_8)) {
         ViaFabricPlusHandItemProvider.lastUsedItem = clientPlayerEntity.method_5998(hand).method_7972();
      }

      try {
         mutableObject.setValue(this.method_41934(clientPlayerEntity, hand, blockHitResult));
         return new class_2885(hand, blockHitResult, sequence);
      } catch (ActionResultException1_12_2 e) {
         mutableObject.setValue(e.getActionResult());
         throw e;
      }
   }

   @Redirect(
      method = "method_2896",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_636;method_41931(Lnet/minecraft/class_638;Lnet/minecraft/class_7204;)V")
   )
   private void catchPacketCancelException(class_636 instance, class_638 world, class_7204 packetCreator) {
      try {
         this.method_41931(world, packetCreator);
      } catch (ActionResultException1_12_2 var5) {
      }
   }

   @Redirect(method = "method_2925", at = @At(value = "FIELD", target = "Lnet/minecraft/class_636;field_3717:Z", opcode = 180))
   private boolean fixMiningReset1_7(class_636 instance) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_7_6) || instance.method_2923();
   }

   @WrapWithCondition(method = "method_2925", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_634;method_52787(Lnet/minecraft/class_2596;)V"))
   private boolean preventPacketWhenNotMining1_7(class_634 instance, class_2596<?> packet) {
      return ProtocolTranslator.getTargetVersion().newerThan(ProtocolVersion.v1_7_6) || this.field_3717;
   }

   @WrapWithCondition(method = "method_2925", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_746;method_7350()V"))
   private boolean preventAttackResetWhenNotMining1_7(class_746 instance) {
      return ProtocolTranslator.getTargetVersion().newerThan(ProtocolVersion.v1_7_6) || this.field_3717;
   }

   @Unique
   private boolean viaFabricPlus$extinguishFire(class_2338 blockPos, class_2350 direction) {
      blockPos = blockPos.method_10093(direction);
      if (this.field_3712.field_1687.method_8320(blockPos).method_26204() == class_2246.field_10036) {
         this.field_3712.field_1687.method_8444(this.field_3712.field_1724, 1009, blockPos, 0);
         this.field_3712.field_1687.method_8650(blockPos, false);
         return true;
      } else {
         return false;
      }
   }
}
