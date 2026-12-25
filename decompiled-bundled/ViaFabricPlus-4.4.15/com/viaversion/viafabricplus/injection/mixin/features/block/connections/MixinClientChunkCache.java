package com.viaversion.viafabricplus.injection.mixin.features.block.connections;

import com.viaversion.viafabricplus.features.block.connections.BlockConnectionsEmulation1_12_2;
import net.minecraft.class_2620;
import net.minecraft.class_2623;
import net.minecraft.class_2626;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_6603;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_634.class)
public abstract class MixinClientChunkCache {
   @Shadow
   private class_638 field_3699;

   @Inject(method = "method_38539", at = @At("TAIL"))
   private void updateBlockConnections(int chunkX, int chunkZ, class_6603 clientboundLevelChunkPacketData, CallbackInfo ci) {
      BlockConnectionsEmulation1_12_2.updateChunkNeighborConnections(this.field_3699, chunkX, chunkZ);
   }

   @Inject(method = "method_11136", at = @At("TAIL"))
   private void updateBlockConnections(class_2626 clientboundBlockUpdatePacket, CallbackInfo ci) {
      BlockConnectionsEmulation1_12_2.updateChunkNeighborConnections(this.field_3699, clientboundBlockUpdatePacket.method_11309());
   }

   @Inject(method = "method_11158", at = @At("TAIL"))
   private void updateBlockConnections(class_2623 clientboundBlockEventPacket, CallbackInfo ci) {
      BlockConnectionsEmulation1_12_2.updateChunkNeighborConnections(this.field_3699, clientboundBlockEventPacket.method_11298());
   }

   @Inject(method = "method_11116", at = @At("TAIL"))
   private void updateBlockConnections(class_2620 clientboundBlockDestructionPacket, CallbackInfo ci) {
      BlockConnectionsEmulation1_12_2.updateChunkNeighborConnections(this.field_3699, clientboundBlockDestructionPacket.method_11277());
   }
}
