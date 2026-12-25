package org.zenith;

import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ChestBlock;
import net.minecraft.block.HopperBlock;
import net.minecraft.block.entity.BarrelBlockEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.block.enums.ChestType;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;

public final class ll1I1Il1111lIIIl {
   private static final long IIllllIl1IllI1I1lllII = 750L;
   private static final long llI11ll1lI = 15000L;
   private final Map<BlockPos, l1l11lII1I> IlI111lIIll1lI111lllllI11 = new HashMap<>();
   private final Map<BlockPos, Long> lIl1l1ll1IIl = new HashMap<>();
   private List<I1llIIl1l11lIIl1IlIIl1> IllII1l11lI = List.of();
   private Map<BlockPos, I1llIIl1l11lIIl1IlIIl1> Il1IlI11III1Il = Map.of();
   private List<ll1I1Il1111lIIIl.II1Il11l111II11IIl> l1II11IIIlIll = List.of();
   private ClientWorld I11IIlIl1;
   private Vec3d I111l1II111ll11I1IIIl;
   private long l1III11IIIIII1III1IlI1lII1ll;
   private int version;
   private static final int __avt = 23070;

   public int lII1l1I1IlIlll1ll1l1I() {
      int var1 = 0;

      for (I1llIIl1l11lIIl1IlIIl1 var3 : this.IllII1l11lI) {
         if (!var3.lI1IlI1I111()) {
            var1++;
         }
      }

      return var1;
   }

   private static boolean II1Il11l111II11IIl(ClientWorld var0, BlockPos var1) {
      return var0.getBlockState(var1.down()).isOf(Blocks.HOPPER);
   }

   public boolean I1l1llll1llIlIl1II11II(BlockPos var1) {
      Long var2 = this.lIl1l1ll1IIl.get(var1);
      if (var2 == null) {
         return false;
      } else if (var2 < System.currentTimeMillis()) {
         this.lIl1l1ll1IIl.remove(var1);
         return false;
      } else {
         return true;
      }
   }

   public int version() {
      return this.version;
   }

   private static boolean l1I1IlllIlI(ClientWorld var0, BlockPos var1) {
      for (Direction var5 : Direction.values()) {
         BlockState var6 = var0.getBlockState(var1.offset(var5));
         if (var6.isOf(Blocks.HOPPER) && var6.get(HopperBlock.FACING) == var5.getOpposite()) {
            return true;
         }
      }

      return false;
   }

   public void II1Il11l111II11IIl(boolean var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.player != null && var2.world != null) {
         if (var2.world != this.I11IIlIl1) {
            this.reset();
            this.I11IIlIl1 = var2.world;
         }

         Vec3d var3 = var2.player.getEyePos();
         long var4 = System.currentTimeMillis();
         boolean var6 = this.I111l1II111ll11I1IIIl == null || var3.squaredDistanceTo(this.I111l1II111ll11I1IIIl) >= 0.0025;
         if (var1 || var6 && var4 - this.l1III11IIIIII1III1IlI1lII1ll >= 200L || var4 - this.l1III11IIIIII1III1IlI1lII1ll >= 750L) {
            this.I111l1II111ll11I1IIIl = var3;
            this.l1III11IIIIII1III1IlI1lII1ll = var4;
            this.l1I1IlllIlI(var2, var3);
            this.version++;
         }
      }
   }

   public ll1I1Il1111lIIIl.II1Il11l111II11IIl lIII11ll() {
      for (ll1I1Il1111lIIIl.II1Il11l111II11IIl var2 : this.l1II11IIIlIll) {
         if (var2.lI1IlI1I111() && !this.I1l1llll1llIlIl1II11II(var2.pos())) {
            return var2;
         }
      }

      return null;
   }

   private static boolean II1Il11l111II11IIl(BlockEntity var0) {
      return var0 instanceof ChestBlockEntity || var0 instanceof BarrelBlockEntity || var0 instanceof ShulkerBoxBlockEntity;
   }

   public List<ll1I1Il1111lIIIl.II1Il11l111II11IIl> III1lII1lIllI1IlIIlIIIIIll() {
      return this.l1II11IIIlIll;
   }

   public void reset() {
      if (__avt == 23070) {
         this.IlI111lIIll1lI111lllllI11.clear();
         this.lIl1l1ll1IIl.clear();
         this.IllII1l11lI = List.of();
         this.Il1IlI11III1Il = Map.of();
         this.l1II11IIIlIll = List.of();
         this.I111l1II111ll11I1IIIl = null;
         this.l1III11IIIIII1III1IlI1lII1ll = 0L;
         this.version++;
      } else {
         throw new IllegalStateException();
      }
   }

   private static BlockPos II1Il11l111II11IIl(ClientWorld var0, BlockPos var1, BlockState var2) {
      if (var2.getBlock() instanceof ChestBlock && var2.contains(ChestBlock.CHEST_TYPE) && var2.get(ChestBlock.CHEST_TYPE) != ChestType.SINGLE) {
         BlockPos var3 = var1.offset(ChestBlock.getFacing(var2));
         if (var0.getBlockState(var3).getBlock() == var2.getBlock()) {
            return var3.toImmutable();
         }
      }

      return null;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public int II1Il11l111II11IIl(I1lIIIl1l11II1l1l11lIIIIl11ll var1, boolean var2) {
      int var3 = 0;

      for (I1llIIl1l11lIIl1IlIIl1 var5 : this.IllII1l11lI) {
         if (var5.ll11l1ll1() == var1 && (!var2 || var5.lI1IlI1I111())) {
            var3++;
         }
      }

      return var3;
   }

   public void l11I1I11llI() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      for (l1l11lII1I var2 : this.IlI111lIIll1lI111lllllI11.values()) {
         var2.ll1lI1l111lllllI1();
      }
   }

   private static boolean II1Il11l111II11IIl(int var0, int var1, int var2) {
      return false;
   }

   public void l11Il1Il1IIl(BlockPos var1) {
      this.lIl1l1ll1IIl.put(var1.toImmutable(), System.currentTimeMillis() + 15000L);
   }

   private void l1I1IlllIlI(MinecraftClient var1, Vec3d var2) {
      ClientWorld var3 = var1.world;
      double var4 = var1.player.getBlockInteractionRange();
      int var6 = (int)Math.ceil(var4) + 1;
      BlockPos var7 = BlockPos.ofFloored(var2);
      double var8 = (var4 + 0.5) * (var4 + 0.5);
      ArrayList var10 = new ArrayList();
      HashMap var11 = new HashMap();
      ArrayList var12 = new ArrayList();
      HashSet var13 = new HashSet();
      Mutable var14 = new Mutable();

      for (int var15 = -var6; var15 <= var6; var15++) {
         for (int var16 = -var6; var16 <= var6; var16++) {
            for (int var17 = -var6; var17 <= var6; var17++) {
               var14.set(var7.getX() + var15, var7.getY() + var16, var7.getZ() + var17);
               if (!(new Box(var14).squaredMagnitude(var2) > var8)) {
                  BlockState var18 = var3.getBlockState(var14);
                  if (var18.isOf(Blocks.CRAFTING_TABLE)) {
                     BlockPos var19 = var14.toImmutable();
                     var12.add(new ll1I1Il1111lIIIl.II1Il11l111II11IIl(var19, l1lIll1I1llII.II1Il11l111II11IIl(var19, null, var2, var4)));
                  } else if (var18.hasBlockEntity() && II1Il11l111II11IIl(var3.getBlockEntity(var14))) {
                     BlockPos var26 = var14.toImmutable();
                     BlockPos var20 = II1Il11l111II11IIl(var3, var26, var18);
                     BlockPos var21 = var20 != null && var20.asLong() < var26.asLong() ? var20 : var26;
                     if (var13.add(var21)) {
                        BlockPos var22 = var21 == var26 ? var20 : var26;
                        BlockHitResult var23 = l1lIll1I1llII.II1Il11l111II11IIl(var21, var22, var2, var4);
                        if (var23 == null && var22 != null) {
                           var23 = l1lIll1I1llII.II1Il11l111II11IIl(var22, var21, var2, var4);
                        }

                        l1l11lII1I var24 = this.IlI111lIIll1lI111lllllI11.computeIfAbsent(var21, var0 -> new l1l11lII1I());
                        I1llIIl1l11lIIl1IlIIl1 var25 = new I1llIIl1l11lIIl1IlIIl1(var21, var22, II1Il11l111II11IIl(var3, var21, var22), var23, var24);
                        var10.add(var25);
                        var11.put(var21, var25);
                        if (var22 != null) {
                           var11.put(var22, var25);
                        }
                     }
                  }
               }
            }
         }
      }

      var10.sort(Comparator.comparingDouble(var1x -> var1x.llllllII11Il1Ill1Il1IllIIlIl().squaredDistanceTo(var2)));
      var12.sort(Comparator.comparingDouble(var1x -> Vec3d.ofCenter(var1x.pos()).squaredDistanceTo(var2)));
      this.IllII1l11lI = Collections.unmodifiableList(var10);
      this.Il1IlI11III1Il = var11;
      this.l1II11IIIlIll = Collections.unmodifiableList(var12);
   }

   public I1llIIl1l11lIIl1IlIIl1 Il11I1lI1llll1I1111ll(BlockPos var1) {
      return var1 == null ? null : this.Il1IlI11III1Il.get(var1);
   }

   private static I1lIIIl1l11II1l1l11lIIIIl11ll II1Il11l111II11IIl(ClientWorld var0, BlockPos var1, BlockPos var2) {
      if (!II1Il11l111II11IIl(var0, var1) && (var2 == null || !II1Il11l111II11IIl(var0, var2))) {
         return !l1I1IlllIlI(var0, var1) && (var2 == null || !l1I1IlllIlI(var0, var2))
            ? I1lIIIl1l11II1l1l11lIIIIl11ll.III11II1I1IlIl
            : I1lIIIl1l11II1l1l11lIIIIl11ll.Il1IllI1l1Il11l1IllI;
      } else {
         return I1lIIIl1l11II1l1l11lIIIIl11ll.IIlllIIl1lIlI;
      }
   }

   public List<I1llIIl1l11lIIl1IlIIl1> llIIII1llIIIlll1() {
      return this.IllII1l11lI;
   }

   public boolean IllI1l1l1(I1llIIl1l11lIIl1IlIIl1 var1) {
      return var1 != null && var1.lI1IlI1I111() && !this.I1l1llll1llIlIl1II11II(var1.pos());
   }

   public static final class II1Il11l111II11IIl {
      private final BlockPos III1lll11I1I1l1;
      private final BlockHitResult l111111l1l1I1Il11I11l;
      private static final int __avt = 23070;

      public II1Il11l111II11IIl(BlockPos var1, BlockHitResult var2) {
         this.III1lll11I1I1l1 = var1;
         this.l111111l1l1I1Il11I11l = var2;
      }

      public boolean lI1IlI1I111() {
         if (__avt == 23070) {
            return this.l111111l1l1I1Il11I11l != null;
         } else {
            throw new IllegalStateException();
         }
      }

      public BlockPos pos() {
         return this.III1lll11I1I1l1;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "pos=" + this.III1lll11I1I1l1 + ", " + "reach=" + this.l111111l1l1I1Il11I11l + "]";
      }

      public BlockHitResult I1I11IIlIl() {
         return this.l111111l1l1I1Il11I11l;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
