package com.viaversion.viafabricplus.injection.mixin.base.access;

import com.viaversion.viafabricplus.injection.access.base.bedrock.IChunkTracker;
import com.viaversion.viaversion.libs.fastutil.longs.Long2ObjectMap;
import java.util.Set;
import net.raphimc.viabedrock.api.chunk.BedrockChunk;
import net.raphimc.viabedrock.protocol.storage.ChunkTracker;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(value = ChunkTracker.class, remap = false)
public abstract class MixinChunkTracker implements IChunkTracker {
   @Shadow
   @Final
   private Set<?> subChunkRequests;
   @Shadow
   @Final
   private Set<?> pendingSubChunks;
   @Shadow
   @Final
   private Long2ObjectMap<BedrockChunk> chunks;

   @Override
   public int viaFabricPlus$getSubChunkRequests() {
      return this.subChunkRequests.size();
   }

   @Override
   public int viaFabricPlus$getPendingSubChunks() {
      return this.pendingSubChunks.size();
   }

   @Override
   public int viaFabricPlus$getChunks() {
      return this.chunks.size();
   }
}
