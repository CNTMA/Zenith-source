package org.zenith;

import texture2.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import texture2.unimi.dsi.fastutil.longs.LongArrayList;
import texture2.unimi.dsi.fastutil.longs.LongOpenHashSet;
import texture2.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import texture2.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDataS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.UnloadChunkS2CPacket;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.util.shape.VoxelShape;

public final class Il11lII1II1I implements Globals {
   private static final int Cj = 256;
   private static final int Ck = 128;
   private static final int Cl = 64;
   private static final int Cm = 32;
   private static final int Cn = 31;
   private static final int Co = 8;
   private static final int Cp = 160;
   private final Long2ObjectOpenHashMap<short[]> Cq = new Long2ObjectOpenHashMap();
   private final Queue<Long> Cr = new ConcurrentLinkedQueue<>();
   private final Queue<Long> Cs = new ConcurrentLinkedQueue<>();
   private final LongArrayList Ct = new LongArrayList();
   private final LongArrayList Cu = new LongArrayList();
   private final LongOpenHashSet Cv = new LongOpenHashSet();
   private final LongOpenHashSet Cw = new LongOpenHashSet();
   private final Mutable Cx = new Mutable();
   private int Cy;
   private int Cz;
   private int CA;
   private BlockPos CB;
   private static final int __avt = 23070;

   public LongOpenHashSet l11Illl11l1IIIlIIll11() {
      return this.Cv;
   }

   public boolean IIl1IlII1III1IIl1IIl(int var1, int var2, int var3) {
      if (!this.lIIIlI1III1(var1, var2, var3)) {
         return false;
      }

      int var4 = this.IIIlll111l111(var1, var2 + 2, var3);
      return (var4 & 31) == 0 && (var4 & 64) == 0;
   }

   private void I1I11llII1ll11lII1ll1IllIl111(long var1) {
      int var3 = ChunkPos.getPackedX(var1);
      int var4 = ChunkPos.getPackedZ(var1);
      ObjectIterator var5 = this.Cq.long2ObjectEntrySet().fastIterator();

      while (var5.hasNext()) {
         Entry var6 = (Entry)var5.next();
         long var7 = var6.getLongKey();
         if (BlockPos.unpackLongX(var7) == var3 && BlockPos.unpackLongZ(var7) == var4) {
            var5.remove();
         }
      }

      this.Cv.removeIf(var2 -> BlockPos.unpackLongX(var2) >> 4 == var3 && BlockPos.unpackLongZ(var2) >> 4 == var4);
      this.Cw.removeIf(var2 -> BlockPos.unpackLongX(var2) >> 4 == var3 && BlockPos.unpackLongZ(var2) >> 4 == var4);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public boolean l11II1IIl1IIlIll1IIl(int var1, int var2, int var3) {
      int var4 = this.IIIlll111l111(var1, var2, var3);
      return var4 != 0 && (var4 & 64) == 0 && (var4 & 31) == 0;
   }

   public void tick() {
      for (int var1 = 0; var1 < this.Ct.size(); var1++) {
         this.ll1lI1l111lllllI1(this.Ct.getLong(var1));
      }

      this.Ct.clear();

      for (int var5 = 0; var5 < this.Cu.size(); var5++) {
         this.I1I11llII1ll11lII1ll1IllIl111(this.Cu.getLong(var5));
      }

      this.Cu.clear();

      Long var6;
      while ((var6 = this.Cr.poll()) != null) {
         this.ll1lI1l111lllllI1(var6);
         this.Ct.add(var6);
      }

      while ((var6 = this.Cs.poll()) != null) {
         this.I1I11llII1ll11lII1ll1IllIl111(var6);
         this.Cu.add(var6);
      }

      if (GC.player != null && GC.player.age % 200 == 0) {
         int var2 = GC.player.getBlockX() >> 4;
         int var3 = GC.player.getBlockZ() >> 4;
         byte var4 = 10;
         this.Cq.long2ObjectEntrySet().removeIf(var3x -> {
            long var4x = var3x.getLongKey();
            return Math.abs(BlockPos.unpackLongX(var4x) - var2) > var4 || Math.abs(BlockPos.unpackLongZ(var4x) - var3) > var4;
         });
      }
   }

   public void reset() {
      if (__avt == 23070) {
         this.Cq.clear();
         this.Cr.clear();
         this.Cs.clear();
         this.Ct.clear();
         this.Cu.clear();
         this.Cv.clear();
         this.Cw.clear();
         this.CB = null;
      } else {
         throw new IllegalStateException();
      }
   }

   private int lI1IlIl1I11II111l11l(int var1, int var2, int var3) {
      this.Cx.set(var1, var2, var3);
      BlockState var4 = GC.world.getBlockState(this.Cx);
      int var5 = 256;
      if (!var4.isAir()) {
         VoxelShape var6 = var4.getCollisionShape(GC.world, this.Cx);
         if (!var6.isEmpty()) {
            var5 |= Math.min(31, (int)Math.ceil(var6.getMax(Axis.Y) * 16.0 - 1.0E-4));
         }

         if (SkullItemFilter(var4)) {
            var5 |= 64;
         }

         if (I1l1llll1llIlIl1II11II(var4)) {
            var5 |= 32;
         }

         if (var4.isIn(BlockTags.DAMPENS_VIBRATIONS)) {
            var5 |= 128;
         }

         long var7 = BlockPos.asLong(var1, var2, var3);
         if (var4.isOf(Blocks.SCULK_SENSOR) || var4.isOf(Blocks.CALIBRATED_SCULK_SENSOR)) {
            this.Cv.add(var7);
         } else if (var4.isOf(Blocks.SCULK_SHRIEKER)) {
            this.Cw.add(var7);
         }
      }

      return var5;
   }

   public void l1I1IlllIlI(Packet<?> var1) {
      if (__avt == 23070) {
         if (var1 instanceof BlockUpdateS2CPacket var2) {
            this.Cr.add(var2.getPos().asLong());
         } else if (var1 instanceof ChunkDeltaUpdateS2CPacket var3) {
            var3.visitUpdates((var1x, var2x) -> this.Cr.add(var1x.asLong()));
         } else if (var1 instanceof ChunkDataS2CPacket var4) {
            this.Cs.add(ChunkPos.toLong(var4.getChunkX(), var4.getChunkZ()));
         } else if (var1 instanceof UnloadChunkS2CPacket var5) {
            this.Cs.add(var5.pos().toLong());
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public void lIll1Il1lll111l11l1I1llllI(BlockPos var1, int var2) {
      if (GC.world != null) {
         if (this.CB == null || this.CB.getManhattanDistance(var1) > 10) {
            this.CB = var1.toImmutable();
            this.Cy = -24;
            this.Cz = -10;
            this.CA = -24;
         }

         for (int var3 = 0; var3 < var2; var3++) {
            if (this.Cz > 10) {
               return;
            }

            this.IIIlll111l111(this.CB.getX() + this.Cy, this.CB.getY() + this.Cz, this.CB.getZ() + this.CA);
            if (++this.Cy > 24) {
               this.Cy = -24;
               if (++this.CA > 24) {
                  this.CA = -24;
                  this.Cz++;
               }
            }
         }
      }
   }

   public boolean lIIIlI1III1(int var1, int var2, int var3) {
      int var4 = this.IIIlll111l111(var1, var2, var3);
      if (var4 == 0) {
         return false;
      }

      int var5 = this.IIIlll111l111(var1, var2 + 1, var3);
      if (var5 != 0 && (var4 & 64) == 0 && (var5 & 64) == 0) {
         int var6 = var4 & 31;
         if (var6 <= 9 && (var5 & 31) == 0) {
            if (var6 > 3 && (this.IIIlll111l111(var1, var2 + 2, var3) & 31) != 0) {
               return false;
            }

            if (var6 > 0) {
               return true;
            }

            int var7 = this.IIIlll111l111(var1, var2 - 1, var3);
            return (var7 & 31) >= 8 && (var7 & 32) == 0;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private void ll1lI1l111lllllI1(long var1) {
      int var3 = BlockPos.unpackLongX(var1);
      int var4 = BlockPos.unpackLongY(var1);
      int var5 = BlockPos.unpackLongZ(var1);
      short[] var6 = (short[])this.Cq.get(BlockPos.asLong(var3 >> 4, var4 >> 4, var5 >> 4));
      if (var6 != null) {
         var6[(var4 & 15) << 8 | (var5 & 15) << 4 | var3 & 15] = 0;
      }

      this.Cv.remove(var1);
      this.Cw.remove(var1);
   }

   private static boolean SkullItemFilter(BlockState var0) {
      return var0.isIn(BlockTags.CANDLES)
         || var0.isOf(Blocks.SCULK_SHRIEKER)
         || var0.isOf(Blocks.SCULK_SENSOR)
         || var0.isOf(Blocks.CALIBRATED_SCULK_SENSOR)
         || var0.isOf(Blocks.LAVA)
         || var0.isOf(Blocks.FIRE)
         || var0.isOf(Blocks.SOUL_FIRE)
         || var0.isOf(Blocks.COBWEB)
         || var0.isOf(Blocks.POWDER_SNOW)
         || var0.isOf(Blocks.SWEET_BERRY_BUSH);
   }

   public LongOpenHashSet lIl11IIlIIlI1l1ll1IIIl1I1l111() {
      return this.Cw;
   }

   public int IIIlll111l111(int var1, int var2, int var3) {
      long var4 = BlockPos.asLong(var1 >> 4, var2 >> 4, var3 >> 4);
      short[] var6 = (short[])this.Cq.get(var4);
      int var7 = (var2 & 15) << 8 | (var3 & 15) << 4 | var1 & 15;
      if (var6 != null) {
         short var8 = var6[var7];
         if (var8 != 0) {
            return var8;
         }
      }

      if (GC.world != null && GC.world.isChunkLoaded(var1 >> 4, var3 >> 4)) {
         int var9 = this.lI1IlIl1I11II111l11l(var1, var2, var3);
         if (var6 == null) {
            var6 = new short[4096];
            this.Cq.put(var4, var6);
         }

         var6[var7] = (short)var9;
         return var9;
      } else {
         return 0;
      }
   }

   public boolean l1I1IIl111Il1l1l(int var1, int var2, int var3) {
      int var4 = this.IIIlll111l111(var1, var2, var3);
      return (var4 & 128) != 0 && (var4 & 31) > 0 || (this.IIIlll111l111(var1, var2 - 1, var3) & 128) != 0;
   }

   private static boolean I1l1llll1llIlIl1II11II(BlockState var0) {
      return var0.isOf(Blocks.SCULK_SHRIEKER) || var0.isOf(Blocks.SCULK_SENSOR) || var0.isOf(Blocks.CALIBRATED_SCULK_SENSOR) || var0.isOf(Blocks.MAGMA_BLOCK);
   }

   public void SkullItemFilter() {
   }
}
