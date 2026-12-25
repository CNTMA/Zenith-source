package org.zenith;

import texture2.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
import texture2.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.function.BiPredicate;
import java.util.function.Consumer;
import java.util.function.Predicate;
import lombok.Generated;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;

public final class IlIIl1l1Ill1 implements Globals {
   private static final long lI11llIIIl1I11lI1 = 15000L;
   private static final long ll1l1IIlIl1lIIlII1IllIIl = 20000L;
   private static final long l1ll1Il1IIl111I11llI1llIl = 60000L;
   private static final long l1II11I1l11l = 30000L;
   private static final long ll1llIIllI = 20000L;
   private static final long Il1lIII1lIII1IlIII1llIII11lIl = 30000L;
   private static final String lII1IIIIIlI1Il1II1lI = "block.piston.extend";
   private static final String lI1I1llll1llll11ll = "block.anvil.place";
   private static final String IIl1lIl1lIIlI1l1llI1lI1 = "entity.ender_dragon.growl";
   private static final long l1I1l11IlIIlI11Ill = 180L;
   private static final long II11llIIIIIIll11 = 1500L;
   private static final int I1lI1l1ll1IIlIll1l1IlIIl1 = 128;
   private static final float l1I1l111l1lllllIl1IIl11llI11I = 0.01F;
   private static final long IllIIllIlllI1lII11llll = 250L;
   private static final double l1ll11IlIlIIIlII1l11l1lIIllI = 16.0;
   private static final long IlllIl1I1I11llIllIl = 500L;
   private static final double I11IIlIl11llIII1IIlllI = 2.25;
   private static final long Il1I1I1IlI = 1000L;
   private static final double Illl111Illlll1l1llIlll11 = 16.0;
   private static final long I1IIIll1IlIIIl1 = 450L;
   private static final long l1I1I1II1ll1l1llI = 450L;
   private static final long Illl111IIIl11111IIIllI1l1ll = 350L;
   private static final long l11ll1IllIllllIllI11I11llIll1I = 500L;
   private static final IlIIl1l1Ill1.lIIl11l111lIIl1ll[] llll111I1I1II1lI1II11l1 = new IlIIl1l1Ill1.lIIl11l111lIIl1ll[]{
      new IlIIl1l1Ill1.lIIl11l111lIIl1ll(
         30000L,
         0L,
         new IlIIl1l1Ill1.I1lIIII1III1lIlIl1l("entity.wither.break_block", 1.0F, 0.7F),
         new IlIIl1l1Ill1.I1lIIII1III1lIlIl1l("entity.ender_dragon.growl", 1.5F, 0.2F),
         new IlIIl1l1Ill1.I1lIIII1III1lIlIl1l("ui.toast.challenge_complete", 1.5F, 0.35F),
         new IlIIl1l1Ill1.I1lIIII1III1lIlIl1l("entity.evoker_fangs.attack", 0.85F, 0.5F)
      )
   };
   private static final Set<Block> lI1II1Il1Ill1lIIlII11l111I11 = Set.of(
      Blocks.GRASS_BLOCK,
      Blocks.DIRT,
      Blocks.COARSE_DIRT,
      Blocks.PODZOL,
      Blocks.ROOTED_DIRT,
      Blocks.MUD,
      Blocks.DIRT_PATH,
      Blocks.FARMLAND,
      Blocks.MYCELIUM,
      Blocks.MOSS_BLOCK,
      Blocks.STONE,
      Blocks.GRANITE,
      Blocks.DIORITE,
      Blocks.ANDESITE,
      Blocks.DEEPSLATE,
      Blocks.COBBLED_DEEPSLATE,
      Blocks.TUFF,
      Blocks.CALCITE,
      Blocks.COBBLESTONE,
      Blocks.MOSSY_COBBLESTONE,
      Blocks.SAND,
      Blocks.RED_SAND,
      Blocks.GRAVEL,
      Blocks.CLAY,
      Blocks.SANDSTONE,
      Blocks.BEDROCK,
      Blocks.DEAD_TUBE_CORAL_BLOCK,
      Blocks.SNOW_BLOCK,
      Blocks.ICE,
      Blocks.PACKED_ICE,
      Blocks.BLUE_ICE,
      Blocks.NETHERRACK,
      Blocks.MAGMA_BLOCK
   );
   private final List<IlIIl1l1Ill1.l1I1IlllIlI> Il11IIll1II11IIl = new ArrayList<>();
   private final ConcurrentLinkedDeque<IlIIl1l1Ill1.l1IIl11lI> II111IIl1l1I1111l11l = new ConcurrentLinkedDeque<>();
   private static final int __avt = __aetherealVaultGate();

   private void IllI1l1l1(IlIIl1l1Ill1.l1I1IlllIlI var1) {
      IlIIl1l1Ill1.l1lll11l1l var2 = this.II1Il11l111II11IIl(
         BlockPos.ofFloored(var1.IllIIIllIlIl1IIll1l1I1lII1I), 2, 18, 9000, this::II1Il11l111II11IIl, var0 -> true
      );
      if (var2 != null && var2.count >= 12) {
         var1.IIll1I1l1Ill1I11II11 = false;
         int var3 = Math.min(var2.width(), Math.min(var2.height(), var2.depth()));
         int var4 = Math.max(var2.width(), Math.max(var2.height(), var2.depth()));
         if (var3 * 3 > var4) {
            var1.IIII11IlIIlIIlIlI1Il1 = IlIIl1l1Ill1.IllI1l1l1.l1Il11lII1llII1l1I1;
            var1.II1IIIIIl111 = var1.l1IIlI1Ill11ll1IIlIIIlII1IIl1.lIlIIIII11I;
            var1.lII1lll1Il1I11l = null;
         } else {
            boolean var5 = var2.height() <= var2.width() && var2.height() <= var2.depth();
            var1.IIII11IlIIlIIlIlI1Il1 = IlIIl1l1Ill1.IllI1l1l1.I111llllIIll1I1lIII1lII1lllII;
            var1.lII1lll1Il1I11l = var2.llllllII11Il1Ill1Il1IllIIlIl();
            var1.II1IIIIIl111 = var1.l1IIlI1Ill11ll1IIlIIIlII1IIl1.llII11ll1Il1lll1ll1lIIl1l1ll1l > 0L
               ? var1.l1IIlI1Ill11ll1IIlIIIlII1IIl1.llII11ll1Il1lll1ll1lIIl1l1ll1l
               : (var5 ? 60000L : 20000L);
         }
      }
   }

   private void II1Il11l111II11IIl(IlIIl1l1Ill1.l1I1IlllIlI var1, long var2) {
      if (var1.llIIIIlI11lI) {
         if (var2 < 500L) {
            return;
         }

         var1.llIIIIlI11lI = false;
         if (this.II1Il11l111II11IIl(var1.IllIIIllIlIl1IIll1l1I1lII1I, Blocks.NETHERITE_BLOCK, 5, 9, 5)) {
            var1.IIII11IlIIlIIlIlI1Il1 = IlIIl1l1Ill1.IllI1l1l1.ll1IIl11IIl1IIll1Il1I1l1l;
            var1.II1IIIIIl111 = 30000L;
         } else {
            var1.IIII11IlIIlIIlIlI1Il1 = IlIIl1l1Ill1.IllI1l1l1.I111llllIIll1I1lIII1lII1lllII;
            var1.llI1ll1lIlIII = true;
            this.II1Il11l111II11IIl(var1);
         }
      } else if (var1.IIll1I1l1Ill1I11II11) {
         if (var2 > 450L) {
            var1.IIll1I1l1Ill1I11II11 = false;
         } else {
            this.IllI1l1l1(var1);
         }
      } else if (var1.llI1ll1lIlIII) {
         if (var2 > 450L) {
            var1.llI1ll1lIlIII = false;
         } else {
            this.II1Il11l111II11IIl(var1);
         }
      } else if (var1.II11lII1Il1l11Illl) {
         if (var2 > 350L) {
            var1.II11lII1Il1l11Illl = false;
         } else {
            this.l1I1IlllIlI(var1);
         }
      }
   }

   public void II1Il11l111II11IIl(String var1, float var2, float var3, double var4, double var6, double var8) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      this.II111IIl1l1I1111l11l.add(new IlIIl1l1Ill1.l1IIl11lI(var1, var2, var3, var4, var6, var8, System.currentTimeMillis()));

      while (this.II111IIl1l1I1111l11l.size() > 128) {
         this.II111IIl1l1I1111l11l.pollFirst();
      }
   }

   private static boolean I1lIIII1III1lIlIl1l(BlockState var0) {
      return var0.isOf(Blocks.COBBLESTONE) || var0.isOf(Blocks.ANDESITE) || var0.isOf(Blocks.DEAD_TUBE_CORAL_BLOCK);
   }

   private void II1Il11l111II11IIl(IlIIl1l1Ill1.lIIl11l111lIIl1ll var1) {
      for (IlIIl1l1Ill1.l1IIl11lI var3 : this.II111IIl1l1I1111l11l) {
         if (!var3.Il1llI1Illl1II && var1.II1Il11l111II11IIl(var3)) {
            IlIIl1l1Ill1.l1IIl11lI[] var4 = new IlIIl1l1Ill1.l1IIl11lI[var1.I1IIl1ll1l11I1l11.length];
            if (this.II1Il11l111II11IIl(var1, var3, var4)) {
               for (IlIIl1l1Ill1.l1IIl11lI var8 : var4) {
                  var8.Il1llI1Illl1II = true;
               }

               this.II1Il11l111II11IIl(new Vec3d(var3.ll1ll1I1II1ll, var3.lIll1lIl1II11l1Illlll1I1II11l1, var3.l1I1I111I1Il), var1);
            }
         }
      }
   }

   public List<IlIIl1l1Ill1.l1I1IlllIlI> entries() {
      if (__avt == 23070) {
         return Collections.unmodifiableList(this.Il11IIll1II11IIl);
      } else {
         throw new IllegalStateException();
      }
   }

   private boolean II1Il11l111II11IIl(IlIIl1l1Ill1.lIIl11l111lIIl1ll var1, IlIIl1l1Ill1.l1IIl11lI var2, IlIIl1l1Ill1.l1IIl11lI[] var3) {
      for (int var4 = 0; var4 < var1.I1IIl1ll1l11I1l11.length; var4++) {
         for (IlIIl1l1Ill1.l1IIl11lI var6 : this.II111IIl1l1I1111l11l) {
            if (!var6.Il1llI1Illl1II
               && !II1Il11l111II11IIl(var3, var6)
               && var1.I1IIl1ll1l11I1l11[var4].l1I1IlllIlI(var6)
               && Math.abs(var6.ll11Il11llIlI11I1l1I1Il111 - var2.ll11Il11llIlI11I1l1I1Il111) <= 250L
               && II1Il11l111II11IIl(var6, var2) <= 16.0) {
               var3[var4] = var6;
               break;
            }
         }

         if (var3[var4] == null) {
            return false;
         }
      }

      return true;
   }

   public void CosmeticsAssets(boolean var1) {
      if (GC.world != null) {
         long var2 = System.currentTimeMillis();
         this.II1Il11l111II11IIl(var2, var1);

         for (int var4 = this.Il11IIll1II11IIl.size() - 1; var4 >= 0; var4--) {
            IlIIl1l1Ill1.l1I1IlllIlI var5 = this.Il11IIll1II11IIl.get(var4);
            this.II1Il11l111II11IIl(var5, var2 - var5.lI1lIII111);
            if (var2 - var5.lI1lIII111 > var5.II1IIIIIl111) {
               this.Il11IIll1II11IIl.remove(var4);
            } else if (!var5.lll1Ill1111l1IIlI1l11 && !var5.lI1lI11Ill()) {
               var5.lll1Ill1111l1IIlI1l11 = true;
               llIllll1I1I11IIII1II11Il.l1lll11l1l(var5.IIII11IlIIlIIlIlI1Il1.Il1l1l1Illll1Il1IIl1lII1l, var5.I111lIlIIll1III1IIII1(var2));
            }
         }
      }
   }

   public void II1Il11l111II11IIl(Vec3d var1, IlIIl1l1Ill1.IllI1l1l1 var2, long var3) {
      long var5 = System.currentTimeMillis();

      for (IlIIl1l1Ill1.l1I1IlllIlI var8 : this.Il11IIll1II11IIl) {
         if (var5 - var8.lI1lIII111 <= 1000L && var8.IllIIIllIlIl1IIll1l1I1lII1I.squaredDistanceTo(var1) <= 16.0) {
            return;
         }
      }

      IlIIl1l1Ill1.l1I1IlllIlI var9 = new IlIIl1l1Ill1.l1I1IlllIlI(var1, var5, var2, var3);
      var9.Il11111I1ll111I1ll = true;
      this.Il11IIll1II11IIl.add(var9);
   }

   public void clear() {
      this.Il11IIll1II11IIl.clear();
      this.II111IIl1l1I1111l11l.clear();
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void II1Il11l111II11IIl(Vec3d var1, IlIIl1l1Ill1.lIIl11l111lIIl1ll var2) {
      this.l1I1IlllIlI(var1, IlIIl1l1Ill1.IllI1l1l1.l1Il11lII1llII1l1I1, var2.lIlIIIII11I).l1lll11l1l(var2x -> {
         var2x.l1IIlI1Ill11ll1IIlIIIlII1IIl1 = var2;
         var2x.IIll1I1l1Ill1I11II11 = true;
         this.IllI1l1l1(var2x);
      });
   }

   private void II1Il11l111II11IIl(IlIIl1l1Ill1.l1I1IlllIlI var1) {
      BlockPos var2 = BlockPos.ofFloored(var1.IllIIIllIlIl1IIll1l1I1lII1I);
      IlIIl1l1Ill1.l1lll11l1l var3 = this.II1Il11l111II11IIl(
         var2, 3, 16, 6000, (var0, var1x) -> I1lIIII1III1lIlIl1l(var0), var0 -> var0.isOf(Blocks.DEAD_TUBE_CORAL_BLOCK)
      );
      if (var3 != null && var3.count >= 3) {
         var1.lII1lll1Il1I11l = var3.llllllII11Il1Ill1Il1IllIIlIl();
         var1.II1IIIIIl111 = var3.height() < var3.width() && var3.height() < var3.depth() ? 60000L : 20000L;
         var1.llI1ll1lIlIII = false;
      }
   }

   private void II1Il11l111II11IIl(IlIIl1l1Ill1.l1IIl11lI var1, boolean var2) {
      Vec3d var3 = new Vec3d(var1.ll1ll1I1II1ll, var1.lIll1lIl1II11l1Illlll1I1II11l1, var1.l1I1I111I1Il);
      if (var2) {
         if (var1.II1Il11l111II11IIl("block.piston.extend", 0.5F, 0.5F)) {
            this.l1I1IlllIlI(var3, IlIIl1l1Ill1.IllI1l1l1.l1Il11lII1llII1l1I1, 15000L);
         } else if (var1.II1Il11l111II11IIl("block.anvil.place", 0.5F, 0.5F)) {
            this.l1I1IlllIlI(var3, IlIIl1l1Ill1.IllI1l1l1.I111llllIIll1I1lIII1lII1lllII, 20000L).l1lll11l1l(var0 -> var0.llIIIIlI11lI = true);
         } else if (var1.II1Il11l111II11IIl("entity.ender_dragon.growl", 0.7F, 0.5F)) {
            this.CloudAvatarApi(var3);
         }
      } else if (var1.II1Il11l111II11IIl("block.anvil.place", 1.1F, 0.7F)) {
         this.l1I1IlllIlI(var3, IlIIl1l1Ill1.IllI1l1l1.I111llllIIll1I1lIII1lII1lllII, 20000L).l1lll11l1l(var1x -> {
            var1x.llI1ll1lIlIII = true;
            this.II1Il11l111II11IIl(var1x);
         });
      } else if (var1.II1Il11l111II11IIl("block.piston.extend", 0.5F, 0.7F)) {
         this.l1I1IlllIlI(var3, IlIIl1l1Ill1.IllI1l1l1.l1Il11lII1llII1l1I1, 15000L);
      } else if (var1.II1Il11l111II11IIl("entity.ender_dragon.growl", 1.0F, 0.2F)) {
         this.CloudAvatarApi(var3);
      }
   }

   private void CosmeticsAssets(IlIIl1l1Ill1.l1I1IlllIlI var1) {
   }

   private void CloudAvatarApi(Vec3d var1) {
      this.l1I1IlllIlI(var1, IlIIl1l1Ill1.IllI1l1l1.ll1IIl11IIl1IIll1Il1I1l1l, 20000L).l1lll11l1l(var1x -> {
         var1x.II11lII1Il1l11Illl = true;
         this.l1I1IlllIlI(var1x);
      });
   }

   private void l1I1IlllIlI(IlIIl1l1Ill1.l1I1IlllIlI var1) {
      if (this.II1Il11l111II11IIl(var1.IllIIIllIlIl1IIll1l1I1lII1I, Blocks.RESPAWN_ANCHOR, 6, 3, 6)) {
         var1.IIII11IlIIlIIlIlI1Il1 = IlIIl1l1Ill1.IllI1l1l1.lIIIl1l1Il11II1II1;
         var1.II1IIIIIl111 = 30000L;
         var1.II11lII1Il1l11Illl = false;
      }
   }

   private static boolean II1Il11l111II11IIl(IlIIl1l1Ill1.l1IIl11lI[] var0, IlIIl1l1Ill1.l1IIl11lI var1) {
      for (IlIIl1l1Ill1.l1IIl11lI var5 : var0) {
         if (var5 == var1) {
            return true;
         }
      }

      return false;
   }

   private IlIIl1l1Ill1.II1Il11l111II11IIl l1I1IlllIlI(Vec3d var1, IlIIl1l1Ill1.IllI1l1l1 var2, long var3) {
      long var5 = System.currentTimeMillis();
      Iterator var7 = this.Il11IIll1II11IIl.iterator();

      while (var7.hasNext()) {
         IlIIl1l1Ill1.l1I1IlllIlI var8 = (IlIIl1l1Ill1.l1I1IlllIlI)var7.next();
         long var9 = var5 - var8.lI1lIII111;
         double var11 = var8.IllIIIllIlIl1IIll1l1I1lII1I.squaredDistanceTo(var1);
         if (!var8.Il11111I1ll111I1ll && var9 <= 500L && var11 <= 2.25) {
            return IlIIl1l1Ill1.II1Il11l111II11IIl.I11II1IlIIlll11l11IlIll;
         }

         if (var8.Il11111I1ll111I1ll && var9 <= 1000L && var11 <= 16.0) {
            var7.remove();
         }
      }

      IlIIl1l1Ill1.l1I1IlllIlI var13 = new IlIIl1l1Ill1.l1I1IlllIlI(var1, var5, var2, var3);
      this.Il11IIll1II11IIl.add(var13);
      return new IlIIl1l1Ill1.II1Il11l111II11IIl(var13);
   }

   private boolean II1Il11l111II11IIl(BlockState var1, BlockPos var2) {
      return !var1.isAir() && !lI1II1Il1Ill1lIIlII11l111I11.contains(var1.getBlock()) && !var1.getCollisionShape(GC.world, var2).isEmpty();
   }

   private boolean II1Il11l111II11IIl(Vec3d var1, Block var2, int var3, int var4, int var5) {
      BlockPos var6 = BlockPos.ofFloored(var1);
      Mutable var7 = new Mutable();

      for (int var8 = -var3; var8 <= var3; var8++) {
         for (int var9 = -var5; var9 <= var5; var9++) {
            for (int var10 = -var4; var10 <= var4; var10++) {
               var7.set(var6.getX() + var8, var6.getY() + var10, var6.getZ() + var9);
               if (GC.world.getBlockState(var7).isOf(var2)) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   private void II1Il11l111II11IIl(long var1, boolean var3) {
      if (!this.II111IIl1l1I1111l11l.isEmpty()) {
         for (IlIIl1l1Ill1.lIIl11l111lIIl1ll var7 : llll111I1I1II1lI1II11l1) {
            this.II1Il11l111II11IIl(var7);
         }

         for (IlIIl1l1Ill1.l1IIl11lI var9 : this.II111IIl1l1I1111l11l) {
            if (!var9.Il1llI1Illl1II && var1 - var9.ll11Il11llIlI11I1l1I1Il111 >= 180L) {
               this.II1Il11l111II11IIl(var9, var3);
               var9.Il1llI1Illl1II = true;
            }
         }

         this.II111IIl1l1I1111l11l.removeIf(var2 -> var1 - var2.ll11Il11llIlI11I1l1I1Il111 > 1500L);
      }
   }

   private IlIIl1l1Ill1.l1lll11l1l II1Il11l111II11IIl(
      BlockPos var1, int var2, int var3, int var4, BiPredicate<BlockState, BlockPos> var5, Predicate<BlockState> var6
   ) {
      Mutable var7 = new Mutable();
      long var8 = Long.MIN_VALUE;
      int var10 = Integer.MAX_VALUE;

      for (int var11 = -var2; var11 <= var2; var11++) {
         for (int var12 = -var2; var12 <= var2; var12++) {
            for (int var13 = -var2; var13 <= var2; var13++) {
               var7.set(var1.getX() + var11, var1.getY() + var12, var1.getZ() + var13);
               int var14 = var11 * var11 + var12 * var12 + var13 * var13;
               if (var14 < var10 && var5.test(GC.world.getBlockState(var7), var7)) {
                  var10 = var14;
                  var8 = var7.asLong();
               }
            }
         }
      }

      if (var10 == Integer.MAX_VALUE) {
         return null;
      }

      LongArrayFIFOQueue var28 = new LongArrayFIFOQueue();
      LongOpenHashSet var29 = new LongOpenHashSet();
      var28.enqueue(var8);
      var29.add(var8);
      IlIIl1l1Ill1.l1lll11l1l var30 = new IlIIl1l1Ill1.l1lll11l1l();

      while (!var28.isEmpty() && var29.size() <= var4) {
         long var31 = var28.dequeueLong();
         int var16 = BlockPos.unpackLongX(var31);
         int var17 = BlockPos.unpackLongY(var31);
         int var18 = BlockPos.unpackLongZ(var31);
         var7.set(var16, var17, var18);
         if (var6.test(GC.world.getBlockState(var7))) {
            var30.Animation(var16, var17, var18);
         }

         for (Direction var22 : Direction.values()) {
            int var23 = var16 + var22.getOffsetX();
            int var24 = var17 + var22.getOffsetY();
            int var25 = var18 + var22.getOffsetZ();
            if (Math.abs(var23 - var1.getX()) <= var3 && Math.abs(var24 - var1.getY()) <= var3 && Math.abs(var25 - var1.getZ()) <= var3) {
               var7.set(var23, var24, var25);
               long var26 = var7.asLong();
               if (!var29.contains(var26) && var5.test(GC.world.getBlockState(var7), var7)) {
                  var29.add(var26);
                  var28.enqueue(var26);
               }
            }
         }
      }

      return var30;
   }

   private static double II1Il11l111II11IIl(IlIIl1l1Ill1.l1IIl11lI var0, IlIIl1l1Ill1.l1IIl11lI var1) {
      double var2 = var0.ll1ll1I1II1ll - var1.ll1ll1I1II1ll;
      double var4 = var0.lIll1lIl1II11l1Illlll1I1II11l1 - var1.lIll1lIl1II11l1Illlll1I1II11l1;
      double var6 = var0.l1I1I111I1Il - var1.l1I1I111I1Il;
      return var2 * var2 + var4 * var4 + var6 * var6;
   }

   public static final class I1lIIII1III1lIlIl1l {
      private final String l1111IlIIII1Il1I11IIllI1ll;
      private final float Illl1I1l1l1Il;
      private final float lIII1llI11Illll;
      private static final int __avt = 23070;

      public String l1ll11llI11ll11l() {
         return this.l1111IlIIII1Il1I11IIllI1ll;
      }

      private I1lIIII1III1lIlIl1l(String var1, float var2, float var3) {
         this.l1111IlIIII1Il1I11IIllI1ll = var1;
         this.Illl1I1l1l1Il = var2;
         this.lIII1llI11Illll = var3;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private boolean l1I1IlllIlI(IlIIl1l1Ill1.l1IIl11lI var1) {
         if (__avt == 23070) {
            return var1.II1Il11l111II11IIl(this.l1111IlIIII1Il1I11IIllI1ll, this.Illl1I1l1l1Il, this.lIII1llI11Illll);
         } else {
            throw new IllegalStateException();
         }
      }

      public float III11I1lI1I() {
         return this.lIII1llI11Illll;
      }

      @Override
      public final String toString() {
         return "I1lIIII1III1lIlIl1l[" + "path=" + this.l1111IlIIII1Il1I11IIllI1ll + ", " + "pitch=" + this.Illl1I1l1l1Il + ", " + "volume=" + this.lIII1llI11Illll + "]";
      }

      public float I1l11l1lI1l1I() {
         return this.Illl1I1l1l1Il;
      }
   }

   public static final class II1Il11l111II11IIl {
      private final IlIIl1l1Ill1.l1I1IlllIlI Ill1I1I1IlIlII11lIlI11l;
      private static final IlIIl1l1Ill1.II1Il11l111II11IIl I11II1IlIIlll11l11IlIll = new IlIIl1l1Ill1.II1Il11l111II11IIl(null);
      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private void l1lll11l1l(Consumer<IlIIl1l1Ill1.l1I1IlllIlI> var1) {
         if (__avt == 23070) {
            if (this.Ill1I1I1IlIlII11lIlI11l != null) {
               var1.accept(this.Ill1I1I1IlIlII11lIlI11l);
            }
         } else {
            throw new IllegalStateException();
         }
      }

      private II1Il11l111II11IIl(IlIIl1l1Ill1.l1I1IlllIlI var1) {
         this.Ill1I1I1IlIlII11lIlI11l = var1;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "entry=" + this.Ill1I1I1IlIlII11lIlI11l + "]";
      }

      public IlIIl1l1Ill1.l1I1IlllIlI IIIllIll11Ill1I1l() {
         return this.Ill1I1I1IlIlII11lIlI11l;
      }
   }

   public enum IllI1l1l1 {
      l1Il11lII1llII1l1I1(Items.NETHERITE_SCRAP, "trap"),
      I111llllIIll1I1lIII1lII1lllII(Items.DRIED_KELP, "plast"),
      lIIIl1l1Il11II1II1(Items.DRAGON_EGG, "bigTrap"),
      ll1IIl11IIl1IIll1Il1I1l1l(Items.DRAGON_BREATH, "plast");

      private final Item lIl11I1;
      private final String Il1l1l1Illll1Il1IIl1lII1l;
      private static final int __avt = __aetherealVaultGate();

      IllI1l1l1(Item var3, String var4) {
         this.lIl11I1 = var3;
         this.Il1l1l1Illll1Il1IIl1lII1l = var4;
      }

      @Generated
      public Item lIlIIIIIl1() {
         return this.lIl11I1;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class l1I1IlllIlI {
      private final Vec3d IllIIIllIlIl1IIll1l1I1lII1I;
      private final long lI1lIII111;
      private final String IlIIII11II1l1Il;
      private final int I1111I1ll11llIllI111Il;
      private IlIIl1l1Ill1.IllI1l1l1 IIII11IlIIlIIlIlI1Il1;
      private long II1IIIIIl111;
      private Vec3d lII1lll1Il1I11l;
      private IlIIl1l1Ill1.lIIl11l111lIIl1ll l1IIlI1Ill11ll1IIlIIIlII1IIl1;
      private boolean llIIIIlI11lI;
      private boolean llI1ll1lIlIII;
      private boolean II11lII1Il1l11Illl;
      private boolean IIll1I1l1Ill1I11II11;
      private boolean Il11111I1ll111I1ll;
      private boolean lll1Ill1111l1IIlI1l11;
      private static final int __avt = 23070;

      private l1I1IlllIlI(Vec3d var1, long var2, IlIIl1l1Ill1.IllI1l1l1 var4, long var5) {
         this.IllIIIllIlIl1IIll1l1I1lII1I = var1;
         this.lI1lIII111 = var2;
         this.IIII11IlIIlIIlIlI1Il1 = var4;
         this.II1IIIIIl111 = var5;
         this.IlIIII11II1l1Il = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lI1IlIl1I11II111l11l().I1l1Il1111I1IIl();
         this.I1111I1ll11llIllI111Il = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lI1IlIl1I11II111l11l().lll1I1l1l111ll();
      }

      public long I111lIlIIll1III1IIII1(long var1) {
         if (__avt == 23070) {
            return this.II1IIIIIl111 - (var1 - this.lI1lIII111);
         } else {
            throw new IllegalStateException();
         }
      }

      private boolean lI1lI11Ill() {
         return this.llIIIIlI11lI || this.llI1ll1lIlIII || this.II11lII1Il1l11Illl || this.IIll1I1l1Ill1I11II11;
      }

      @Generated
      public int lll1I1l1l111ll() {
         return this.I1111I1ll11llIllI111Il;
      }

      public Vec3d IlI1IIII111I1I1IlllII11111I() {
         if (__avt == 23070) {
            return this.lII1lll1Il1I11l != null ? this.lII1lll1Il1I11l : this.IllIIIllIlIl1IIll1l1I1lII1I;
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Generated
      public String I11llllIII1lIllIl1Il11() {
         return this.IlIIII11II1l1Il;
      }

      @Generated
      public IlIIl1l1Ill1.IllI1l1l1 ll1IIIllIlI1ll() {
         return this.IIII11IlIIlIIlIlI1Il1;
      }
   }

   public static final class l1IIl11lI {
      private final String Ill1Il11lII1ll1II11lIl111l;
      private final float lI11l1lIl1IIl1111I1l1l11l11;
      private final float lI11IIIlI1IIllIllI1IIII;
      private final double ll1ll1I1II1ll;
      private final double lIll1lIl1II11l1Illlll1I1II11l1;
      private final double l1I1I111I1Il;
      private final long ll11Il11llIlI11I1l1I1Il111;
      private volatile boolean Il1llI1Illl1II;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private l1IIl11lI(String var1, float var2, float var3, double var4, double var6, double var8, long var10) {
         this.Ill1Il11lII1ll1II11lIl111l = var1;
         this.lI11l1lIl1IIl1111I1l1l11l11 = var2;
         this.lI11IIIlI1IIllIllI1IIII = var3;
         this.ll1ll1I1II1ll = var4;
         this.lIll1lIl1II11l1Illlll1I1II11l1 = var6;
         this.l1I1I111I1Il = var8;
         this.ll11Il11llIlI11I1l1I1Il111 = var10;
      }

      private boolean II1Il11l111II11IIl(String var1, float var2, float var3) {
         if (__avt != 23070) {
            throw new IllegalStateException();
         } else {
            return this.Ill1Il11lII1ll1II11lIl111l.equals(var1)
               && MathHelper.abs(this.lI11l1lIl1IIl1111I1l1l11l11 - var2) < 0.01F
               && MathHelper.abs(this.lI11IIIlI1IIllIllI1IIII - var3) < 0.01F;
         }
      }
   }

   public static final class l1lll11l1l {
      private int count;
      private int ll1l11lI111I1l1l1 = Integer.MAX_VALUE;
      private int IIlI11111II1lI11III11III1 = Integer.MAX_VALUE;
      private int ll1l1Il1l1lI111IIl = Integer.MAX_VALUE;
      private int ll111lI1lll1III1I1I = Integer.MIN_VALUE;
      private int IlIl1I1II1IIl11 = Integer.MIN_VALUE;
      private int ll1111l1ll1lIlI = Integer.MIN_VALUE;
      private static final int __avt = 23070;

      private int depth() {
         return this.ll1111l1ll1lIlI - this.ll1l1Il1l1lI111IIl;
      }

      private int height() {
         return this.IlIl1I1II1IIl11 - this.IIlI11111II1lI11III11III1;
      }

      private Vec3d llllllII11Il1Ill1Il1IllIIlIl() {
         return new Vec3d(
            (this.ll1l11lI111I1l1l1 + this.ll111lI1lll1III1I1I) / 2.0 + 0.5,
            (this.IIlI11111II1lI11III11III1 + this.IlIl1I1II1IIl11) / 2.0 + 0.5,
            (this.ll1l1Il1l1lI111IIl + this.ll1111l1ll1lIlI) / 2.0 + 0.5
         );
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private int width() {
         if (__avt == 23070) {
            return this.ll111lI1lll1III1I1I - this.ll1l11lI111I1l1l1;
         } else {
            throw new IllegalStateException();
         }
      }

      private void Animation(int var1, int var2, int var3) {
         if (__avt == 23070) {
            this.count++;
            this.ll1l11lI111I1l1l1 = Math.min(this.ll1l11lI111I1l1l1, var1);
            this.IIlI11111II1lI11III11III1 = Math.min(this.IIlI11111II1lI11III11III1, var2);
            this.ll1l1Il1l1lI111IIl = Math.min(this.ll1l1Il1l1lI111IIl, var3);
            this.ll111lI1lll1III1I1I = Math.max(this.ll111lI1lll1III1I1I, var1);
            this.IlIl1I1II1IIl11 = Math.max(this.IlIl1I1II1IIl11, var2);
            this.ll1111l1ll1lIlI = Math.max(this.ll1111l1ll1lIlI, var3);
         } else {
            throw new IllegalStateException();
         }
      }
   }

   public static final class lIIl11l111lIIl1ll {
      private final long lIlIIIII11I;
      private final long llII11ll1Il1lll1ll1lIIl1l1ll1l;
      private final IlIIl1l1Ill1.I1lIIII1III1lIlIl1l[] I1IIl1ll1l11I1l11;
      private static final int __avt = 23070;

      private boolean II1Il11l111II11IIl(IlIIl1l1Ill1.l1IIl11lI var1) {
         if (__avt == 23070) {
            for (IlIIl1l1Ill1.I1lIIII1III1lIlIl1l var5 : this.I1IIl1ll1l11I1l11) {
               if (var5.l1I1IlllIlI(var1)) {
                  return true;
               }
            }

            return false;
         } else {
            throw new IllegalStateException();
         }
      }

      public IlIIl1l1Ill1.I1lIIII1III1lIlIl1l[] lI11lI11I111I() {
         return this.I1IIl1ll1l11I1l11;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public long I11lI1l1llIIlIIIl1ll() {
         return this.llII11ll1Il1lll1ll1lIIl1l1ll1l;
      }

      public long IIIII1I1II1llII() {
         return this.lIlIIIII11I;
      }

      private lIIl11l111lIIl1ll(long var1, long var3, IlIIl1l1Ill1.I1lIIII1III1lIlIl1l... var5) {
         this.lIlIIIII11I = var1;
         this.llII11ll1Il1lll1ll1lIIl1l1ll1l = var3;
         this.I1IIl1ll1l11I1l11 = var5;
      }

      @Override
      public final String toString() {
         return "lIIl11l111lIIl1ll[" + "trapMs=" + this.lIlIIIII11I + ", " + "plastMs=" + this.llII11ll1Il1lll1ll1lIIl1l1ll1l + ", " + "sounds=" + this.I1IIl1ll1l11I1l11 + "]";
      }

      public final boolean hashCode(Object var1) {
         return false;
      }
   }
}
