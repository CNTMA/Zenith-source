package com.viaversion.viafabricplus.injection.mixin.features.movement.sprinting_and_sneaking;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalBooleanRef;
import com.mojang.authlib.GameProfile;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.v1_21_4to1_21_5.packet.ServerboundPackets1_21_5;
import com.viaversion.viaversion.protocols.v1_21_5to1_21_6.Protocol1_21_5To1_21_6;
import net.minecraft.class_10185;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_241;
import net.minecraft.class_2596;
import net.minecraft.class_2851;
import net.minecraft.class_299;
import net.minecraft.class_310;
import net.minecraft.class_3469;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_742;
import net.minecraft.class_744;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_746.class)
public abstract class MixinLocalPlayer extends class_742 {
   @Shadow
   public class_744 field_3913;
   @Shadow
   @Final
   protected class_310 field_3937;
   @Shadow
   protected int field_3935;
   @Shadow
   private boolean field_23093;
   @Unique
   private boolean viaFabricPlus$lastSneaking;

   public MixinLocalPlayer(class_638 world, GameProfile profile) {
      super(world, profile);
   }

   @Shadow
   private static class_241 method_67271(class_241 vec) {
      return null;
   }

   @Shadow
   protected abstract boolean method_65949();

   @Shadow
   public abstract boolean method_20303();

   @Shadow
   protected abstract boolean method_48301(class_1297 var1);

   @Shadow
   public abstract void method_66282();

   @Shadow
   protected abstract boolean method_48300();

   @Shadow
   protected abstract class_241 method_67270(class_241 var1);

   @Shadow
   public abstract boolean method_5715();

   @Shadow
   public abstract boolean method_5869();

   @Shadow
   public abstract boolean method_6115();

   @Inject(method = "<init>", at = @At("RETURN"))
   private void initLastSneaking(
      class_310 client,
      class_638 world,
      class_634 networkHandler,
      class_3469 stats,
      class_299 recipeBook,
      class_10185 lastPlayerInput,
      boolean lastSprinting,
      CallbackInfo ci
   ) {
      this.viaFabricPlus$lastSneaking = lastPlayerInput.comp_3164();
   }

   @Inject(method = "method_74047", at = @At("HEAD"), cancellable = true)
   private void isSprintingPossible1_21_10(boolean bl, CallbackInfoReturnable<Boolean> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21_9)) {
         cir.setReturnValue(
            !this.method_74025()
               && this.viaFabricPlus$hasEnoughFoodToSprint1_19_1()
               && (!this.method_5765() || this.method_48301(this.method_5854()))
               && (bl || !this.method_74016())
         );
      }
   }

   @Inject(method = "method_5773", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_742;method_5773()V", shift = Shift.AFTER))
   private void sendSneakingPacket(CallbackInfo ci) {
      if (ProtocolTranslator.getTargetVersion().betweenInclusive(ProtocolVersion.v1_21_2, ProtocolVersion.v1_21_5)) {
         this.viaFabricPlus$sendSneakingPacket();
      }
   }

   @Redirect(method = "method_5773", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_634;method_52787(Lnet/minecraft/class_2596;)V", ordinal = 0))
   private void skipVVProtocol(class_634 instance, class_2596<?> packet) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21_5) && packet instanceof class_2851 var3) {
         class_2851 var10000 = var3;

         try {
            var7 = var10000.comp_3139();
         } catch (Throwable var6) {
            throw new MatchException(var6.toString(), var6);
         }

         class_10185 var5 = var7;
         class_10185 i = var5;
         this.viaFabricPlus$sendInputPacket(i);
      } else {
         instance.method_52787(packet);
      }
   }

   @Redirect(
      method = "method_66282",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_746;method_67270(Lnet/minecraft/class_241;)Lnet/minecraft/class_241;")
   )
   private class_241 moveMovementSpeedFactors(class_746 instance, class_241 input) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21_4) ? input : this.method_67270(input);
   }

   @Redirect(
      method = "method_67270",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_746;method_67271(Lnet/minecraft/class_241;)Lnet/minecraft/class_241;")
   )
   private class_241 moveMovementSpeedFactors(class_241 vec) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21_4) ? vec : method_67271(vec);
   }

   @Redirect(method = "method_67270", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_241;method_35582(F)Lnet/minecraft/class_241;", ordinal = 0))
   private class_241 moveMovementSpeedFactors(class_241 instance, float value) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21_4) ? instance : instance.method_35582(value);
   }

   @Inject(
      method = "method_6007",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1156;method_4909(Lnet/minecraft/class_744;)V", shift = Shift.AFTER)
   )
   private void moveMovementSpeedFactors(CallbackInfo ci) {
      if (ProtocolTranslator.getTargetVersion().equals(ProtocolVersion.v1_21_4) && this.method_65949()) {
         this.method_5728(false);
      }

      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21_4)) {
         this.field_3913.field_55868 = this.method_67270(this.field_3913.field_55868);
      }
   }

   @Redirect(method = "method_6007", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_10185;comp_3160()Z"))
   private boolean dontResetDoubleTapTicks(class_10185 instance) {
      return ProtocolTranslator.getTargetVersion().newerThan(ProtocolVersion.v1_21_4) && instance.comp_3160();
   }

   @Redirect(method = "method_6007", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_746;method_65949()Z"))
   private boolean changeStopSprintingConditions(class_746 instance) {
      return !ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21_4)
         ? this.method_65949()
         : this.viaFabricPlus$shouldCancelSprinting() || this.field_5976 && !this.field_34927 || !this.viaFabricPlus$canWaterSprint();
   }

   @Inject(method = "method_3136", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_746;method_46742()V", shift = Shift.AFTER))
   private void sendSneakingAfterSprinting(CallbackInfo ci) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21)) {
         this.viaFabricPlus$sendSneakingPacket();
      }
   }

   @Inject(method = "method_6007", at = @At("HEAD"))
   private void storeSprintingSneakingState(CallbackInfo ci, @Share("sneakSprint") LocalBooleanRef ref) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21_4)) {
         ref.set(!this.field_3913.field_54155.comp_3164() && !this.viaFabricPlus$isWalking1_21_4());
      }
   }

   @Redirect(method = "method_6007", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_746;method_48300()Z"))
   private boolean changeCanStartSprintingConditions(class_746 instance, @Share("sneakSprint") LocalBooleanRef ref) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21_4)) {
         boolean canStartSprinting = this.method_48300();
         boolean onGround = this.method_5765() ? this.method_5854().method_24828() : this.method_24828();
         if ((onGround || this.method_5869()) && ref.get() && canStartSprinting) {
            if (this.field_3935 <= 0 && !this.field_3937.field_1690.field_1867.method_1434()) {
               this.field_3935 = (Integer)this.field_3937.field_1690.method_72709().method_41753();
            } else {
               this.method_5728(true);
            }
         }

         if (this.viaFabricPlus$canWaterSprint() && canStartSprinting && this.field_3937.field_1690.field_1867.method_1434()) {
            this.method_5728(true);
         }

         return false;
      } else {
         return this.method_48300();
      }
   }

   @Inject(method = "method_48300", at = @At("HEAD"), cancellable = true)
   private void changeCanStartSprintingConditions(CallbackInfoReturnable<Boolean> cir) {
      ProtocolVersion version = ProtocolTranslator.getTargetVersion();
      if (version.olderThanOrEqualTo(ProtocolVersion.v1_21_7)) {
         cir.setReturnValue(
            !this.method_5624()
               && (version.olderThanOrEqualTo(ProtocolVersion.v1_21_4) ? this.viaFabricPlus$isWalking1_21_4() : this.field_3913.method_20622())
               && this.viaFabricPlus$hasEnoughFoodToSprint1_19_1()
               && !this.method_6115()
               && !this.method_74025()
               && (!version.newerThan(ProtocolVersion.v1_19_3) || !this.method_5765() || this.method_48301(this.method_5854()))
               && (!version.newerThan(ProtocolVersion.v1_19_3) || !this.method_6128() || this.method_5869())
               && (!this.method_20303() || !version.equals(ProtocolVersion.v1_21_4) || this.method_5869() && version.equals(ProtocolVersion.v1_21_4))
               && (
                  !version.olderThanOrEqualTo(ProtocolVersion.v1_21_4) && (!this.method_5799() || this.method_5869())
                     || version.olderThanOrEqualTo(ProtocolVersion.v1_21_4)
               )
         );
      }
   }

   @Inject(method = "method_67472", at = @At("HEAD"), cancellable = true)
   private void changeStopSwimSprintingConditions(CallbackInfoReturnable<Boolean> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21_4)) {
         cir.setReturnValue(
            !this.method_24828() && !this.field_3913.field_54155.comp_3164() && this.viaFabricPlus$shouldCancelSprinting() || !this.method_5799()
         );
      } else if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21_7)) {
         cir.setReturnValue(
            this.method_74025()
               || this.method_5765() && !this.method_48301(this.method_5854())
               || !this.method_5799()
               || !this.field_3913.method_20622() && !this.method_24828() && !this.field_3913.field_54155.comp_3164()
               || !this.viaFabricPlus$hasEnoughFoodToSprint1_19_1()
         );
      }
   }

   @Inject(method = "method_65949", at = @At("HEAD"), cancellable = true)
   private void changeStopSprintingConditions(CallbackInfoReturnable<Boolean> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21_4)) {
         boolean ridingCamel = this.method_5854() != null && this.method_5854().method_5864() == class_1299.field_40116;
         cir.setReturnValue(
            this.method_6128()
               || this.method_74025()
               || this.method_20303()
               || this.method_5765() && !ridingCamel
               || this.method_6115() && !this.method_5765() && !this.method_5869()
         );
      } else if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21_7)) {
         cir.setReturnValue(
            this.method_74025()
               || this.method_5765() && !this.method_48301(this.method_5854())
               || !this.field_3913.method_20622()
               || !this.viaFabricPlus$hasEnoughFoodToSprint1_19_1()
               || this.field_5976 && !this.field_34927
               || this.method_5799() && !this.method_5869()
         );
      }
   }

   @WrapWithCondition(method = "method_5773", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_746;method_46742()V"))
   private boolean removeSprintingPacket(class_746 instance) {
      return ProtocolTranslator.getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_19_3);
   }

   @Inject(method = "method_6007", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_744;method_3129()V"))
   private void removeSneakingConditions(CallbackInfo ci) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_13_2)) {
         this.field_23093 = this.method_5715() && !this.method_6113();
      }
   }

   @Unique
   private void viaFabricPlus$sendSneakingPacket() {
      boolean sneaking = this.method_5715();
      if (sneaking != this.viaFabricPlus$lastSneaking) {
         PacketWrapper sneakingPacket = PacketWrapper.create(ServerboundPackets1_21_5.PLAYER_COMMAND, ProtocolTranslator.getPlayNetworkUserConnection());
         sneakingPacket.write(Types.VAR_INT, this.method_5628());
         sneakingPacket.write(Types.VAR_INT, sneaking ? 0 : 1);
         sneakingPacket.write(Types.VAR_INT, 0);
         sneakingPacket.scheduleSendToServer(Protocol1_21_5To1_21_6.class);
         this.viaFabricPlus$lastSneaking = sneaking;
      }
   }

   @Unique
   private void viaFabricPlus$sendInputPacket(class_10185 playerInput) {
      byte flags = 0;
      flags = (byte)(flags | (playerInput.comp_3159() ? 1 : 0));
      flags = (byte)(flags | (playerInput.comp_3160() ? 2 : 0));
      flags = (byte)(flags | (playerInput.comp_3161() ? 4 : 0));
      flags = (byte)(flags | (playerInput.comp_3162() ? 8 : 0));
      flags = (byte)(flags | (playerInput.comp_3163() ? 16 : 0));
      flags = (byte)(flags | (playerInput.comp_3164() ? 32 : 0));
      flags = (byte)(flags | (playerInput.comp_3165() ? 64 : 0));
      PacketWrapper inputPacket = PacketWrapper.create(ServerboundPackets1_21_5.PLAYER_INPUT, ProtocolTranslator.getPlayNetworkUserConnection());
      inputPacket.write(Types.BYTE, flags);
      inputPacket.scheduleSendToServer(Protocol1_21_5To1_21_6.class);
   }

   @Unique
   private boolean viaFabricPlus$shouldCancelSprinting() {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_14_1)
         ? !(this.field_3913.field_55868.field_1342 >= 0.8F) || !this.viaFabricPlus$hasEnoughFoodToSprint1_19_1()
         : !this.field_3913.method_20622() || !this.viaFabricPlus$hasEnoughFoodToSprint1_19_1();
   }

   @Unique
   private boolean viaFabricPlus$hasEnoughFoodToSprint1_19_1() {
      return ProtocolTranslator.getTargetVersion().newerThan(ProtocolVersion.v1_19_1) && this.method_5765() || this.method_76458();
   }

   @Unique
   private boolean viaFabricPlus$isWalking1_21_4() {
      boolean submergedInWater = ProtocolTranslator.getTargetVersion().newerThan(ProtocolVersion.v1_14_1) && this.method_5869();
      return submergedInWater ? this.field_3913.method_20622() : this.field_3913.field_55868.field_1342 >= 0.8;
   }

   @Unique
   private boolean viaFabricPlus$canWaterSprint() {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_12_2) || !this.method_5799() || this.method_5869();
   }
}
