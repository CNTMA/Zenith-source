package org.zenith.base.bot.world;

import texture2.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import texture2.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import texture2.unimi.dsi.fastutil.objects.ObjectIterator;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public final class BotPendingUpdateManager implements AutoCloseable {
   private final Long2ObjectOpenHashMap<BotPendingUpdateManager.PendingUpdate> blockPosToPendingUpdate = new Long2ObjectOpenHashMap();
   private int sequence;
   private boolean pendingSequence;
   private static final int __avt = 23070;

   public void processPendingUpdates(int var1, BotWorld var2) {
      ObjectIterator var3 = this.blockPosToPendingUpdate.long2ObjectEntrySet().iterator();

      while (var3.hasNext()) {
         Entry var4 = (Entry)var3.next();
         BotPendingUpdateManager.PendingUpdate var5 = (BotPendingUpdateManager.PendingUpdate)var4.getValue();
         if (var5.sequence <= var1) {
            BlockPos var6 = BlockPos.fromLong(var4.getLongKey());
            var3.remove();
            var2.processPendingUpdate(var6, var5.blockState, var5.playerPos);
         }
      }
   }

   public boolean hasPendingSequence() {
      return this.pendingSequence;
   }

   @Override
   public void close() {
      this.pendingSequence = false;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public BotPendingUpdateManager incrementSequence() {
      this.sequence++;
      this.pendingSequence = true;
      return this;
   }

   public void addPendingUpdate(BlockPos var1, BlockState var2, PlayerEntity var3) {
      if (__avt == 23070) {
         this.blockPosToPendingUpdate
            .compute(
               var1.asLong(),
               (var3x, var4) -> var4 != null
                  ? var4.withSequence(this.sequence)
                  : new BotPendingUpdateManager.PendingUpdate(this.sequence, var2, var3.getEntityPos())
            );
      } else {
         throw new IllegalStateException();
      }
   }

   public boolean hasPendingUpdate(BlockPos var1, BlockState var2) {
      if (__avt == 23070) {
         BotPendingUpdateManager.PendingUpdate var3 = (BotPendingUpdateManager.PendingUpdate)this.blockPosToPendingUpdate.get(var1.asLong());
         if (var3 == null) {
            return false;
         }

         var3.setBlockState(var2);
         return true;
      } else {
         throw new IllegalStateException();
      }
   }

   public int getSequence() {
      return this.sequence;
   }

   public static final class PendingUpdate {
      final Vec3d playerPos;
      int sequence;
      BlockState blockState;
      private static final int __avt = 23070;

      BotPendingUpdateManager.PendingUpdate withSequence(int var1) {
         if (__avt == 23070) {
            this.sequence = var1;
            return this;
         } else {
            throw new IllegalStateException();
         }
      }

      PendingUpdate(int var1, BlockState var2, Vec3d var3) {
         this.sequence = var1;
         this.blockState = var2;
         this.playerPos = var3;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      void setBlockState(BlockState var1) {
         if (__avt == 23070) {
            this.blockState = var1;
         } else {
            throw new IllegalStateException();
         }
      }
   }
}
