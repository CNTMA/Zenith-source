package com.viaversion.viafabricplus.injection.mixin.features.movement.vehicle;

import com.mojang.authlib.GameProfile;
import com.viaversion.viafabricplus.injection.access.base.IConnection;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.packet.ServerboundPackets1_20_5;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.Protocol1_21To1_21_2;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.storage.ClientVehicleStorage;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.storage.ProtocolStorables1_21_2;
import net.minecraft.class_1297;
import net.minecraft.class_1690;
import net.minecraft.class_2596;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_742;
import net.minecraft.class_746;
import net.raphimc.vialegacy.api.LegacyProtocolVersion;
import net.raphimc.vialegacy.protocol.release.r1_5_2tor1_6_1.Protocolr1_5_2Tor1_6_1;
import net.raphimc.vialegacy.protocol.release.r1_5_2tor1_6_1.packet.ServerboundPackets1_5_2;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_746.class)
public abstract class MixinLocalPlayer extends class_742 {
   @Shadow
   @Final
   public class_634 field_3944;

   public MixinLocalPlayer(class_638 world, GameProfile profile) {
      super(world, profile);
   }

   @Redirect(method = "method_6007", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_746;method_5765()Z", ordinal = 0))
   private boolean removeVehicleRequirement(class_746 instance) {
      return ProtocolTranslator.getTargetVersion().newerThan(ProtocolVersion.v1_20) && instance.method_5765();
   }

   @Inject(method = "method_5873", at = @At("RETURN"))
   private void setRotationsWhenInBoat(class_1297 entity, boolean force, boolean emitEvent, CallbackInfoReturnable<Boolean> cir) {
      if (cir.getReturnValueZ() && entity instanceof class_1690 && ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_18)) {
         this.field_5982 = entity.method_36454();
         this.method_36456(entity.method_36454());
         this.method_5847(entity.method_36454());
      }
   }

   @Redirect(
      method = "method_5773",
      slice = @Slice(from = @At(value = "INVOKE", target = "Lnet/minecraft/class_746;method_5765()Z")),
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_634;method_52787(Lnet/minecraft/class_2596;)V", ordinal = 0)
   )
   private void modifyPositionPacket(class_634 instance, class_2596<?> packet) {
      if (ProtocolTranslator.getTargetVersion().newerThan(LegacyProtocolVersion.r1_5_2)) {
         instance.method_52787(packet);
      } else {
         UserConnection connection = ((IConnection)this.field_3944.method_48296()).viaFabricPlus$getUserConnection();
         connection.getChannel().eventLoop().execute(() -> {
            PacketWrapper movePlayerPosRot = PacketWrapper.create(ServerboundPackets1_5_2.MOVE_PLAYER_POS_ROT, connection);
            movePlayerPosRot.write(Types.DOUBLE, this.method_18798().field_1352);
            movePlayerPosRot.write(Types.DOUBLE, -999.0);
            movePlayerPosRot.write(Types.DOUBLE, -999.0);
            movePlayerPosRot.write(Types.DOUBLE, this.method_18798().field_1350);
            movePlayerPosRot.write(Types.FLOAT, this.method_36454());
            movePlayerPosRot.write(Types.FLOAT, this.method_36455());
            movePlayerPosRot.write(Types.BOOLEAN, this.method_24828());
            movePlayerPosRot.sendToServer(Protocolr1_5_2Tor1_6_1.class);
            ClientVehicleStorage vehicleStorage = ((ProtocolStorables1_21_2)connection.storables(Protocol1_21To1_21_2.class)).clientVehicleStorage();
            if (vehicleStorage != null) {
               PacketWrapper playerInput = PacketWrapper.create(ServerboundPackets1_20_5.PLAYER_INPUT, connection);
               playerInput.write(Types.FLOAT, vehicleStorage.sidewaysMovement());
               playerInput.write(Types.FLOAT, vehicleStorage.forwardMovement());
               playerInput.write(Types.BYTE, vehicleStorage.flags());
               playerInput.sendToServer(Protocol1_21To1_21_2.class);
            }
         });
      }
   }
}
