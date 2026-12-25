package com.viaversion.viafabricplus.features.block.connections;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viafabricplus.settings.impl.GeneralSettings;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.minecraft.class_2248;
import net.minecraft.class_2281;
import net.minecraft.class_2323;
import net.minecraft.class_2338;
import net.minecraft.class_2349;
import net.minecraft.class_2354;
import net.minecraft.class_2358;
import net.minecraft.class_2389;
import net.minecraft.class_2429;
import net.minecraft.class_2457;
import net.minecraft.class_2462;
import net.minecraft.class_2490;
import net.minecraft.class_2493;
import net.minecraft.class_2510;
import net.minecraft.class_2544;
import net.minecraft.class_2680;
import net.minecraft.class_2791;
import net.minecraft.class_2826;
import net.minecraft.class_3481;
import net.minecraft.class_4076;
import net.minecraft.class_4538;
import net.minecraft.class_2338.class_2339;
import net.raphimc.viabedrock.api.BedrockProtocolVersion;
import org.jspecify.annotations.Nullable;

public final class BlockConnectionsEmulation1_12_2 {
   private static final int UPDATE_FLAGS = 18;
   private static final Object2ObjectOpenHashMap<Class<? extends class_2248>, IBlockStateHandler> connectionHandlers = new Object2ObjectOpenHashMap();
   private static final Object2ObjectOpenHashMap<Class<? extends class_2248>, IBlockStateHandler> lookupCache = new Object2ObjectOpenHashMap();

   public static void init() {
      connectionHandlers.put(class_2323.class, new DoorStateHandler());
      connectionHandlers.put(class_2281.class, new DoubleChestStateHandler());
      connectionHandlers.put(class_2349.class, new FenceGateStateHandler());
      connectionHandlers.put(
         class_2354.class,
         new CrossCollisionStateHandler(
            state -> state.method_26164(class_3481.field_16584) || state.method_26164(class_3481.field_25147) || state.method_26204() instanceof class_2490
         )
      );
      connectionHandlers.put(class_2358.class, new FireStateHandler());
      connectionHandlers.put(class_2389.class, new CrossCollisionStateHandler(state -> state.method_26204() instanceof class_2389));
      connectionHandlers.put(class_2429.class, new PipeStateHandler());
      connectionHandlers.put(class_2462.class, new RedStoneRepeaterStateHandler());
      connectionHandlers.put(class_2457.class, new RedStoneStateHandler());
      connectionHandlers.put(class_2493.class, new SnowyGrassStateHandler());
      connectionHandlers.put(class_2510.class, new StairsStateHandler());
      connectionHandlers.put(class_2544.class, new WallStateHandler());
   }

   public static void updateChunkConnections(class_4538 levelReader, int chunkX, int chunkZ) {
      if (isApplicable() && levelReader.method_8393(chunkX, chunkZ)) {
         class_2791 chunkAccess = levelReader.method_8392(chunkX, chunkZ);
         class_2339 blockPos = new class_2339();

         for (int sectionY = chunkAccess.method_32891(); sectionY < chunkAccess.method_31597(); sectionY++) {
            class_2826 section = chunkAccess.method_38259(chunkAccess.method_31603(sectionY));
            if (!section.method_38292()) {
               int baseY = class_4076.method_18688(sectionY);

               for (int x = -1; x <= 16; x++) {
                  boolean insideX = x >= 0 && x < 16;

                  for (int y = baseY; y < baseY + 16; y++) {
                     for (int z = -1; z <= 16; z++) {
                        blockPos.method_10103(class_4076.method_18688(chunkX) + x, y, class_4076.method_18688(chunkZ) + z);
                        if (levelReader.method_8393(class_4076.method_18675(blockPos.method_10263()), class_4076.method_18675(blockPos.method_10260()))) {
                           class_2680 blockState = levelReader.method_8320(blockPos);
                           if (!blockState.method_26215()) {
                              IBlockStateHandler connectionHandler = getConnectionHandler((Class<? extends class_2248>)blockState.method_26204().getClass());
                              if (connectionHandler != null) {
                                 class_2680 newState = connectionHandler.connect(blockState, levelReader, blockPos);
                                 if (newState != blockState && insideX && z >= 0 && z < 16) {
                                    chunkAccess.method_12010(blockPos, newState, 18);
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public static void updateChunkNeighborConnections(class_4538 levelReader, int chunkX, int chunkZ) {
      updateChunkConnections(levelReader, chunkX, chunkZ);
      updateChunkConnections(levelReader, chunkX + 1, chunkZ);
      updateChunkConnections(levelReader, chunkX - 1, chunkZ);
      updateChunkConnections(levelReader, chunkX, chunkZ + 1);
      updateChunkConnections(levelReader, chunkX, chunkZ - 1);
   }

   public static void updateChunkNeighborConnections(class_4538 levelReader, class_2338 blockPos) {
      updateChunkNeighborConnections(levelReader, class_4076.method_18675(blockPos.method_10263()), class_4076.method_18675(blockPos.method_10260()));
   }

   private static @Nullable IBlockStateHandler getConnectionHandler(Class<? extends class_2248> blockClass) {
      return (IBlockStateHandler)lookupCache.computeIfAbsent(blockClass, clazz -> {
         for (Class<?> current = (Class<?>)clazz; current != class_2248.class && current != null; current = current.getSuperclass()) {
            IBlockStateHandler handler = (IBlockStateHandler)connectionHandlers.get(current);
            if (handler != null) {
               return handler;
            }
         }

         return null;
      });
   }

   private static boolean isApplicable() {
      return !GeneralSettings.INSTANCE.experimentalBlockConnections.getValue()
         ? false
         : ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_12_2)
            || ProtocolTranslator.getTargetVersion().equals(BedrockProtocolVersion.bedrockLatest);
   }
}
