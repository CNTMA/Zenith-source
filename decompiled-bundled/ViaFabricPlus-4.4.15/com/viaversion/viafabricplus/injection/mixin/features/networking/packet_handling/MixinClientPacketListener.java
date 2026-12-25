package com.viaversion.viafabricplus.injection.mixin.features.networking.packet_handling;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.sugar.Local;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import java.util.LinkedHashSet;
import java.util.OptionalInt;
import java.util.Set;
import net.minecraft.class_10255;
import net.minecraft.class_11653;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1934;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2535;
import net.minecraft.class_2596;
import net.minecraft.class_2625;
import net.minecraft.class_2693;
import net.minecraft.class_2708;
import net.minecraft.class_2799;
import net.minecraft.class_310;
import net.minecraft.class_3928;
import net.minecraft.class_4273;
import net.minecraft.class_437;
import net.minecraft.class_5131;
import net.minecraft.class_5321;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_640;
import net.minecraft.class_6682;
import net.minecraft.class_7422;
import net.minecraft.class_746;
import net.minecraft.class_8673;
import net.minecraft.class_8675;
import net.minecraft.class_2799.class_2800;
import net.minecraft.class_3872.class_3931;
import net.minecraft.class_3928.class_9678;
import net.raphimc.viabedrock.api.BedrockProtocolVersion;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_634.class)
public abstract class MixinClientPacketListener extends class_8673 {
   @Mutable
   @Shadow
   @Final
   private Set<class_640> field_40489;
   @Shadow
   private class_638 field_3699;
   @Shadow
   @Nullable
   private class_11653 field_61723;
   @Unique
   private class_2596<?> viaFabricPlus$teleportConfirmPacket;

   @Shadow
   public abstract void method_39025(class_6682 var1);

   @Shadow
   public abstract class_2535 method_48296();

   protected MixinClientPacketListener(class_310 client, class_2535 connection, class_8675 connectionState) {
      super(client, connection, connectionState);
   }

   @Redirect(method = "method_11134", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_243;method_1022(Lnet/minecraft/class_243;)D"))
   private double allowSmallValues(class_243 instance, class_243 vec) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21_2) ? 2.147483647E9 : instance.method_1022(vec);
   }

   @WrapWithCondition(
      method = "method_11157",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_2535;method_10743(Lnet/minecraft/class_2596;)V", ordinal = 0)
   )
   private boolean changePacketOrder(class_2535 instance, class_2596<?> packet) {
      boolean cancel = ProtocolTranslator.getTargetVersion().equalTo(ProtocolVersion.v1_21_2);
      if (cancel) {
         this.viaFabricPlus$teleportConfirmPacket = packet;
      }

      return !cancel;
   }

   @Inject(method = "method_11157", at = @At("RETURN"))
   private void changePacketOrder(class_2708 packet, CallbackInfo ci) {
      if (this.viaFabricPlus$teleportConfirmPacket != null) {
         this.field_45589.method_10743(this.viaFabricPlus$teleportConfirmPacket);
         this.viaFabricPlus$teleportConfirmPacket = null;
      }
   }

   @WrapWithCondition(
      method = "method_11155",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_7422;method_43494(Lnet/minecraft/class_243;)V", ordinal = 0)
   )
   private boolean dontHandleEntityPositionChange(class_7422 instance, class_243 pos) {
      return ProtocolTranslator.getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_21_2);
   }

   @Redirect(method = "method_11086", at = @At(value = "INVOKE", target = "Ljava/util/OptionalInt;isPresent()Z"))
   private boolean dontHandleRemovedVehiclePositionChange(OptionalInt instance) {
      return ProtocolTranslator.getTargetVersion().newerThan(ProtocolVersion.v1_21) && instance.isPresent();
   }

   @Redirect(
      method = "method_11108",
      at = @At(value = "INVOKE", target = "Lorg/slf4j/Logger;warn(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V", remap = false)
   )
   private void openEmptySignEditor(Logger instance, String format, Object arg1, Object arg2, @Local(argsOnly = true) class_2693 packet) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21)) {
         class_2338 pos = packet.method_11677();
         class_2625 emptySignBlockEntity = new class_2625(pos, this.field_3699.method_8320(pos));
         emptySignBlockEntity.method_31662(this.field_3699);
         this.field_45588.field_1724.method_7311(emptySignBlockEntity, packet.method_49995());
      } else {
         instance.warn(format, arg1, arg2);
      }
   }

   @WrapWithCondition(method = "method_11117", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_5131;method_60614(Lnet/minecraft/class_5131;)V"))
   private boolean dontApplyBaseValues(class_5131 instance, class_5131 other) {
      return ProtocolTranslator.getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_21);
   }

   @Redirect(method = "method_11085", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_310;method_1507(Lnet/minecraft/class_437;)V", ordinal = 0))
   private void handleWinGameState0(class_310 instance, class_437 screen, @Local int i) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_20_5)) {
         if (i == 0) {
            this.field_45588.field_1724.field_3944.method_52787(new class_2799(class_2800.field_12774));
            this.field_45588.method_1507(new class_3928(this.field_61723, class_9678.field_51488));
         } else if (i == 1) {
            instance.method_1507(screen);
         }
      } else {
         instance.method_1507(screen);
      }
   }

   @WrapWithCondition(method = "method_52798", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_634;method_45737()V"))
   private boolean dontSendChatAck(class_634 instance) {
      return ProtocolTranslator.getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_20_5);
   }

   @Redirect(
      method = "method_17186",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_3872$class_3931;method_17562(Lnet/minecraft/class_1799;)Lnet/minecraft/class_3872$class_3931;")
   )
   private class_3931 dontOpenWriteableBookScreen(class_1799 stack) {
      return !ProtocolTranslator.getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_20_5) && !stack.method_31574(class_1802.field_8360)
         ? null
         : class_3931.method_17562(stack);
   }

   @WrapWithCondition(
      method = "method_11117",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_634;method_54133(Lnet/minecraft/class_746;Lnet/minecraft/class_638;Lnet/minecraft/class_3928$class_9678;)V"
      )
   )
   private boolean checkDimensionChange(
      class_634 instance, class_746 player, class_638 world, class_9678 worldEntryReason, @Local(ordinal = 0) class_5321<class_1937> registryKey
   ) {
      return ProtocolTranslator.getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_20_3)
         || registryKey != this.field_45588.field_1724.method_73183().method_27983();
   }

   @WrapWithCondition(
      method = "method_43595",
      at = @At(value = "INVOKE", target = "Lorg/slf4j/Logger;error(Ljava/lang/String;Ljava/lang/Object;)V", remap = false)
   )
   private boolean removeChatPacketError(Logger instance, String s, Object o) {
      return ProtocolTranslator.getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_20_2);
   }

   @Redirect(method = "method_45726", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_746;method_51889(Lnet/minecraft/class_1934;)V"))
   private void dontResetVelocity(class_746 instance, class_1934 gameMode) {
      if (ProtocolTranslator.getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_20)) {
         instance.method_51889(gameMode);
      }
   }

   @WrapWithCondition(
      method = "method_45727",
      at = @At(value = "INVOKE", target = "Lorg/slf4j/Logger;warn(Ljava/lang/String;Ljava/lang/Object;)V", remap = false)
   )
   private boolean removeInvalidSignatureWarning(Logger instance, String s, Object o) {
      return ProtocolTranslator.getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_19_4);
   }

   @WrapWithCondition(
      method = "method_11113",
      at = @At(value = "INVOKE", target = "Lorg/slf4j/Logger;warn(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V", remap = false)
   )
   private boolean removeUnknownPlayerListEntryWarning(Logger instance, String s, Object object1, Object object2) {
      return ProtocolTranslator.getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_19_3);
   }

   @Redirect(method = {"method_64553", "method_11155"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1297;method_66247()Z"))
   private boolean allowPlayerToBeMovedByEntityPackets(class_1297 instance) {
      if (!ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_19_3)
         && !ProtocolTranslator.getTargetVersion().equals(BedrockProtocolVersion.bedrockLatest)) {
         return instance.method_66247();
      } else {
         return instance.method_5642() instanceof class_1657 player ? player.method_7340() : !instance.method_73183().method_8608();
      }
   }

   @Inject(method = "<init>", at = @At("RETURN"))
   private void fixPlayerListOrdering(class_310 client, class_2535 clientConnection, class_8675 clientConnectionState, CallbackInfo ci) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_19_1)) {
         this.field_40489 = new LinkedHashSet<>();
      }
   }

   @ModifyConstant(method = "method_11080", constant = @Constant(classValue = class_10255.class))
   private boolean dontChangeYawWhenMountingBoats(Object entity, Class<?> boatClass) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_18) ? false : boatClass.isInstance(entity);
   }

   @Inject(method = "method_20203", at = @At("RETURN"))
   private void emulateSimulationDistance(class_4273 packet, CallbackInfo ci) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_17_1)) {
         this.method_39025(new class_6682(packet.method_20206()));
      }
   }

   @Redirect(method = "method_64897", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1297;method_66246(Lnet/minecraft/class_243;FF)V"))
   private static void cancelSmallChanges(class_1297 instance, class_243 pos, float yaw, float pitch) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_16_1)
         && Math.abs(instance.method_23317() - pos.field_1352) < 0.03125
         && Math.abs(instance.method_23318() - pos.field_1351) < 0.015625
         && Math.abs(instance.method_23321() - pos.field_1350) < 0.03125) {
         if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_15_2) && instance.method_66233() != null) {
            instance.method_66233().method_66266(0);
         }

         instance.method_66246(instance.method_73189(), yaw, pitch);
      } else {
         instance.method_66246(pos, yaw, pitch);
      }
   }
}
