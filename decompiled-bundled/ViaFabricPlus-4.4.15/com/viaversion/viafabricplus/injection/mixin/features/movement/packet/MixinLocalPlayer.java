package com.viaversion.viafabricplus.injection.mixin.features.movement.packet;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.authlib.GameProfile;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_310;
import net.minecraft.class_638;
import net.minecraft.class_742;
import net.minecraft.class_744;
import net.minecraft.class_746;
import net.raphimc.vialegacy.api.LegacyProtocolVersion;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(class_746.class)
public abstract class MixinLocalPlayer extends class_742 {
   @Shadow
   public class_744 field_3913;
   @Shadow
   @Final
   protected class_310 field_3937;
   @Shadow
   private boolean field_3920;

   public MixinLocalPlayer(class_638 world, GameProfile profile) {
      super(world, profile);
   }

   @ModifyExpressionValue(method = "method_3136", at = @At(value = "FIELD", target = "Lnet/minecraft/class_746;field_3923:I", ordinal = 2))
   private int moveLastPosPacketIncrement(int original) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_8) ? original - 1 : original;
   }

   @Redirect(method = "method_3136", at = @At(value = "FIELD", target = "Lnet/minecraft/class_746;field_3920:Z", ordinal = 0, opcode = 180))
   private boolean sendIdlePacket(class_746 instance) {
      return !ProtocolTranslator.getTargetVersion().betweenInclusive(LegacyProtocolVersion.r1_4_2, ProtocolVersion.v1_8)
            && !ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(LegacyProtocolVersion.r1_2_4tor1_2_5)
         ? this.field_3920
         : !this.method_24828();
   }
}
