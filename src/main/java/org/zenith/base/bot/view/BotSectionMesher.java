package org.zenith.base.bot.view;

import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.block.BlockRenderType;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.BlockRenderLayer;
import net.minecraft.client.render.BlockRenderLayers;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.block.BlockModelRenderer;
import net.minecraft.client.render.block.BlockRenderManager;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.fluid.FluidState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.chunk.WorldChunk;
import org.zenith.base.bot.world.BotWorld;

final class BotSectionMesher {
   private static final int INITIAL_LAYER_BUFFER_SIZE = 65536;
   private static final int __avt = 23070;

   private BotSectionMesher() {
   }

   static BotSectionMesher.MeshResult build(BotWorld var0, long var1) {
      if (__avt == 23070) {
         int var3 = ChunkSectionPos.unpackX(var1);
         int var4 = ChunkSectionPos.unpackY(var1);
         int var5 = ChunkSectionPos.unpackZ(var1);
         WorldChunk var6 = var0.getChunkManager().getChunk(var3, var5, null, false);
         if (var6 == null) {
            return new BotSectionMesher.MeshResult(var1, List.of(), List.of(), true);
         }

         int var7 = var0.sectionCoordToIndex(var4);
         if (var7 >= 0 && var7 < var6.getSectionArray().length && !var6.getSectionArray()[var7].isEmpty()) {
            BlockRenderManager var8 = MinecraftClient.getInstance().getBlockRenderManager();
            BlockPos var9 = new BlockPos(var3 << 4, var4 << 4, var5 << 4);
            BlockPos var10 = var9.add(15, 15, 15);
            HashMap var11 = new HashMap();
            HashMap var12 = new HashMap();
            ArrayList var13 = new ArrayList();
            MatrixStack var14 = new MatrixStack();
            Random var15 = Random.create();
            ArrayList var16 = new ArrayList();
            BlockModelRenderer.enableBrightnessCache();

            try {
               for (BlockPos var29 : BlockPos.iterate(var9, var10)) {
                  BlockState var31 = var0.getBlockState(var29);
                  if (!var31.isAir()) {
                     if (var31.hasBlockEntity()) {
                        BlockEntity var20 = var0.getBlockEntity(var29);
                        if (var20 != null) {
                           var13.add(var20);
                        }
                     }

                     FluidState var33 = var31.getFluidState();
                     if (!var33.isEmpty()) {
                        BlockRenderLayer var21 = BlockRenderLayers.getFluidLayer(var33);
                        BufferBuilder var22 = beginLayer(var11, var12, var21);
                        var8.renderFluid(var29, var0, var22, var31, var33);
                     }

                     if (var31.getRenderType() == BlockRenderType.MODEL) {
                        BlockRenderLayer var35 = BlockRenderLayers.getBlockLayer(var31);
                        BufferBuilder var37 = beginLayer(var11, var12, var35);
                        var14.push();
                        var14.translate(var29.getX() & 15, var29.getY() & 15, var29.getZ() & 15);
                        var16.clear();
                        var15.setSeed(var31.getRenderingSeed(var29));
                        var8.getModels().getModel(var31).addParts(var15, var16);
                        var8.renderBlock(var31, var29, var0, var14, var37, true, var16);
                        var14.pop();
                     }
                  }
               }
            } catch (Throwable var26) {
               for (BufferAllocator var19 : var12.values()) {
                  var19.close();
               }

               throw var26;
            } finally {
               BlockModelRenderer.disableBrightnessCache();
            }

            ArrayList var28 = new ArrayList(var11.size());

            for (Entry var32 : var11.entrySet()) {
               BuiltBuffer var34 = ((BufferBuilder)var32.getValue()).endNullable();
               BufferAllocator var36 = (BufferAllocator)var12.get(var32.getKey());
               if (var34 != null) {
                  var28.add(new BotSectionMesher.LayerMesh((BlockRenderLayer)var32.getKey(), var34, var36));
               } else {
                  var36.close();
               }
            }

            return new BotSectionMesher.MeshResult(var1, var28, var13, false);
         } else {
            return new BotSectionMesher.MeshResult(var1, List.of(), List.of(), false);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static BufferBuilder beginLayer(Map<BlockRenderLayer, BufferBuilder> var0, Map<BlockRenderLayer, BufferAllocator> var1, BlockRenderLayer var2) {
      if (__avt == 23070) {
         BufferBuilder var3 = (BufferBuilder)var0.get(var2);
         if (var3 == null) {
            BufferAllocator var4 = new BufferAllocator(Math.min(var2.getBufferSize(), 65536));
            var1.put(var2, var4);
            var3 = new BufferBuilder(var4, DrawMode.QUADS, VertexFormats.POSITION_COLOR_TEXTURE_LIGHT_NORMAL);
            var0.put(var2, var3);
         }

         return var3;
      } else {
         throw new IllegalStateException();
      }
   }

   public static final class LayerMesh {
      private final BlockRenderLayer layer;
      private final BuiltBuffer buffer;
      private final BufferAllocator allocator;
      private static final int __avt = 23070;

      LayerMesh(BlockRenderLayer var1, BuiltBuffer var2, BufferAllocator var3) {
         this.layer = var1;
         this.buffer = var2;
         this.allocator = var3;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.layer, this.buffer, this.allocator);
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final String toString() {
         return "LayerMesh[" + "layer=" + this.layer + ", " + "buffer=" + this.buffer + ", " + "allocator=" + this.allocator + "]";
      }
   }

   public static final class MeshResult {
      private final long sectionPos;
      private final List<BotSectionMesher.LayerMesh> layers;
      private final List<BlockEntity> blockEntities;
      private final boolean chunkMissing;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.sectionPos, this.layers, this.blockEntities, this.chunkMissing);
      }

      @Override
      public final String toString() {
         return "MeshResult[" + "sectionPos=" + this.sectionPos + ", " + "layers=" + this.layers + ", " + "blockEntities=" + this.blockEntities + ", " + "chunkMissing=" + this.chunkMissing + "]";
      }

      MeshResult(long var1, List<BotSectionMesher.LayerMesh> var3, List<BlockEntity> var4, boolean var5) {
         this.sectionPos = var1;
         this.layers = var3;
         this.blockEntities = var4;
         this.chunkMissing = var5;
      }
   }
}
