package com.viaversion.viafabricplus.injection.mixin.base.access;

import com.viaversion.viafabricplus.injection.access.base.bedrock.IRakSessionCodec;
import io.netty.util.collection.IntObjectMap;
import org.cloudburstmc.netty.channel.raknet.packet.EncapsulatedPacket;
import org.cloudburstmc.netty.channel.raknet.packet.RakDatagramPacket;
import org.cloudburstmc.netty.handler.codec.raknet.common.RakSessionCodec;
import org.cloudburstmc.netty.util.FastBinaryMinHeap;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(value = RakSessionCodec.class, remap = false)
public abstract class MixinRakSessionCodec implements IRakSessionCodec {
   @Shadow
   private FastBinaryMinHeap<EncapsulatedPacket> outgoingPackets;
   @Shadow
   private IntObjectMap<RakDatagramPacket> sentDatagrams;

   @Override
   public int viaFabricPlus$getOutgoingPackets() {
      return this.outgoingPackets.size();
   }

   @Override
   public int viaFabricPlus$SentDatagrams() {
      return this.sentDatagrams.size();
   }
}
