package org.zenith.client.modules.impl.render;

import com.darkmagician6.eventapi.EventTarget;
import java.awt.Color;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;
import net.minecraft.block.AirBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.MapColor;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.Frustum;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.item.Items;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.ChunkStatus;
import org.zenith.Color;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.Il111IlI1lI1I1IIIl11lll11l1I;
import org.zenith.NumberSetting;
import org.zenith.IlIlllI1I1lI1lI1;
import org.zenith.Module;
import org.zenith.l1l1IIlI11l11I1l1l;
import org.zenith.BooleanSetting;
import org.zenith.PlayerTickEvent;
import org.zenith.PacketEvent;
import org.zenith.ModeSetting;
import org.zenith.Render3DEvent;
import org.zenith.client.modules.impl.misc.FreeCam;
import org.zenith.client.screens.esp.ModulePreviewStage;
import org.zenith.utility.render.display.base.CustomDrawContext;

@ModuleInfo(name = "BlockESP", category = ModuleCategory.RENDER, llIIl1lllllII = true, description = "module.blockesp.description")
public final class BlockESP extends Module {
   private final Map<Long, BlockESP.II1Il11l111II11IIl> Il1Il1lIlI1l1I1I1ll1Il1111I = new ConcurrentHashMap<>();
   private static final int I1lI1II11l1III111IIlI111lIlI = 16384;
   private static final int IIlI1lIIIlIlllI1IllI1l1 = 2048;
   private static final int l111111l1Illll1I = 4096;
   private final List<BlockESP.II1Il11l111II11IIl> IIl11lII11lIlII1III = new ArrayList<>();
   private int IIll1I1I1II1II11IIIIIl = -1;
   private ClientWorld Il111IIIIllIII;
   private boolean III1IllII1llI;
   private final Il111IlI1lI1I1IIIl11lll11l1I lIlllI1l11l1lIl1llIl1I1111Il = new Il111IlI1lI1I1IIIl11lll11l1I(
      "module.blockESP.itemSelectSetting", "module.blockESP.itemSelectSetting.desc", new ArrayList<>(), () -> true
   );
   private final ModeSetting mode = new ModeSetting("module.blockESP.mode", "module.blockESP.mode.desc");
   private final ModeSetting.II1Il11l111II11IIl llIlIllIIIIl1lI11ll1 = new ModeSetting.II1Il11l111II11IIl(
         this.mode, "module.blockESP.onlyUpdate"
      )
      .IIllI1lIlI11II1IllI();
   private final ModeSetting.II1Il11l111II11IIl I1ll11I1lll1II1Il11l11l1IIl11 = new ModeSetting.II1Il11l111II11IIl(
      this.mode, "module.blockESP.all"
   );
   private final NumberSetting range = new NumberSetting(
      "module.blockESP.range", 8.0F, 1.0F, 32.0F, 1.0F, "module.blockESP.range.desc", "ch", this.I1ll11I1lll1II1Il11l11l1IIl11::isSelected, null
   );
   private final BooleanSetting tracers = new BooleanSetting("module.blockESP.tracers", "module.blockESP.tracers.desc", false);
   public static final BlockESP o = new BlockESP();
   private static final float q = 45.0F;
   private static final float B = 30.0F;
   private static final float C = 10.0F;
   private int D = -1;
   private Block F = Blocks.DIRT;
   private static final int __avt = __aetherealVaultGate();

   public void IllI1l1l1(CustomDrawContext var1, float var2, float var3, float var4, float var5) {
      if (var1 != null) {
         Block var6 = this.II11IlIIl1l1ll();
         int var7 = Ill111IlI11l(var6);
         if (this.tracers.isEnabled()) {
            this.II1Il11l111II11IIl(var1, var2, var5, var2, var3, 1.2F, Color.Ill1lI1l1IlI1ll1llll(var7).I1lllIIlIlll(0.9F));
         }

         float var8 = var4 / 10.0F;
         float var9 = 16.0F * var8;
         var1.pushMatrix();
         var1.getMatrices().translate(var2 - var9 / 2.0F, var3 - var9 / 2.0F);
         var1.getMatrices().scale(var8, var8);
         var1.drawItem(var6.asItem().getDefaultStack(), 0, 0);
         var1.popMatrix();
         this.IllI1l1l1(var1, var2, var3, var4, Color.Ill1lI1l1IlI1ll1llll(var7));
      }
   }

   private boolean Animation(Block var1) {
      return !(var1 instanceof AirBlock) && this.lIlllI1l11l1lIl1llIl1I1111Il.l1lll11l1l(var1);
   }

   private void II1Il11l111II11IIl(CustomDrawContext var1, float var2, float var3, float var4, float var5, float var6, Color var7) {
      float var8 = var4 - var2;
      float var9 = var5 - var3;
      float var10 = (float)Math.hypot(var8, var9);
      if (!(var10 < 0.01F)) {
         var1.pushMatrix();
         var1.getMatrices().translate(var2, var3);
         var1.getMatrices().rotate((float)Math.atan2(var9, var8));
         var1.drawRect(0.0F, -var6 / 2.0F, var10, var6, var7);
         var1.popMatrix();
      }
   }

   private void l111lIIlll1ll111I11lllIIII1() {
      for (BlockESP.II1Il11l111II11IIl var2 : this.Il1Il1lIlI1l1I1I1ll1Il1111I.values()) {
         var2.I.values().removeIf(var1 -> !this.lIlllI1l11l1lIl1llIl1I1111Il.l1lll11l1l(var1.block()));
      }

      this.Il1Il1lIlI1l1I1I1ll1Il1111I.values().removeIf(var0 -> var0.I.isEmpty());
   }

   private Block II11IlIIl1l1ll() {
      int var1 = this.lIlllI1l11l1lIl1llIl1I1111Il.l1l1Il1I11IlI1I1l1IIl1l1111lIl();
      if (var1 != this.D) {
         this.D = var1;
         this.F = Blocks.DIRT;

         for (Object var5 : this.lIlllI1l11l1lIl1llIl1I1111Il.ll1l1l1I1l1II111l1IIllIl1lI1I().toArray()) {
            Block var6 = Il111IlI1lI1I1IIIl11lll11l1I.Il11lIII1l1lI((String)var5);
            if (var6 != null && var6.asItem() != Items.AIR) {
               this.F = var6;
               break;
            }
         }
      }

      return this.F;
   }

   private void II1Il11l111II11IIl(Chunk var1, int var2, int var3, Predicate<BlockState> var4) {
      BlockESP.II1Il11l111II11IIl var5 = new BlockESP.II1Il11l111II11IIl(var2, var3);
      long var6 = ChunkPos.toLong(var2, var3);

      try {
         ChunkSection[] var8 = var1.getSectionArray();
         int var9 = var1.getBottomSectionCoord();
         int var10 = var2 << 4;
         int var11 = var3 << 4;
         int var12 = 0;

         label65:
         for (int var13 = 0; var13 < var8.length; var13++) {
            ChunkSection var14 = var8[var13];
            if (var14 != null && !var14.isEmpty() && var14.hasAny(var4)) {
               int var15 = var9 + var13 << 4;

               for (int var16 = 0; var16 < 16; var16++) {
                  for (int var17 = 0; var17 < 16; var17++) {
                     for (int var18 = 0; var18 < 16; var18++) {
                        BlockState var19 = var14.getBlockState(var16, var18, var17);
                        if (var4.test(var19)) {
                           Block var20 = var19.getBlock();
                           var5.I.put(new BlockPos(var10 + var16, var15 + var18, var11 + var17), new BlockESP.l1I1IlllIlI(var20, Ill111IlI11l(var20)));
                           if (++var12 >= 4096) {
                              break label65;
                           }
                        }
                     }
                  }
               }
            }
         }
      } catch (Exception var21) {
         return;
      }

      if (var5.I.isEmpty()) {
         this.Il1Il1lIlI1l1I1I1ll1Il1111I.remove(var6);
      } else {
         this.Il1Il1lIlI1l1I1I1ll1Il1111I.put(var6, var5);
      }
   }

   public void StoreManager(int var1, int var2) {
      this.Il1Il1lIlI1l1I1I1ll1Il1111I.remove(ChunkPos.toLong(var1, var2));
   }

   public static int Ill111IlI11l(Block var0) {
      if (var0 == Blocks.DIAMOND_ORE || var0 == Blocks.DEEPSLATE_DIAMOND_ORE) {
         return Color.cyan.getRGB();
      } else if (var0 == Blocks.GOLD_ORE || var0 == Blocks.DEEPSLATE_GOLD_ORE || var0 == Blocks.NETHER_GOLD_ORE) {
         return -10496;
      } else if (var0 == Blocks.EMERALD_ORE || var0 == Blocks.DEEPSLATE_EMERALD_ORE) {
         return -16711859;
      } else if (var0 == Blocks.IRON_ORE || var0 == Blocks.DEEPSLATE_IRON_ORE) {
         return -2763307;
      } else if (var0 == Blocks.REDSTONE_ORE || var0 == Blocks.DEEPSLATE_REDSTONE_ORE) {
         return -65536;
      } else if (var0 == Blocks.ANCIENT_DEBRIS) {
         return -1;
      } else {
         MapColor var1 = var0.getDefaultMapColor();
         if (var1 != null && var1 != MapColor.CLEAR) {
            return 0xFF000000 | var1.color;
         } else {
            return var0 == Blocks.NETHER_PORTAL ? -5222145 : -1;
         }
      }
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (var1.Ill1ll1I11l1lllIIl()) {
         if (var1.lII11l1II11lllI111I1l1I1l1() instanceof ChunkDeltaUpdateS2CPacket var2) {
            var2.visitUpdates((var1x, var2x) -> this.II1Il11l111II11IIl(var1x.toImmutable(), var2x.getBlock()));
         }

         if (var1.lII11l1II11lllI111I1l1I1l1() instanceof BlockUpdateS2CPacket var4) {
            this.II1Il11l111II11IIl(var4.getPos().toImmutable(), var4.getState().getBlock());
         }
      }
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         this.Il1Il1lIlI1l1I1I1ll1Il1111I.clear();
         this.Il111IIIIllIII = null;
         super.onDisable();
      } else {
         throw new IllegalStateException();
      }
   }

   private void IllI1l1l1(ClientWorld var1) {
      if (!this.Il1Il1lIlI1l1I1I1ll1Il1111I.isEmpty()) {
         this.Il1Il1lIlI1l1I1I1ll1Il1111I.values().removeIf(var1x -> !var1.isChunkLoaded(var1x.G, var1x.H));
      }
   }

   public Vec3d II1Il11l111II11IIl() {
      return null;
   }

   private Predicate<BlockState> MojangApi(Map<Block, Boolean> var1) {
      return var2 -> var1.computeIfAbsent(var2.getBlock(), this::Animation);
   }

   @EventTarget
   public void onRender3D(Render3DEvent var1) {
      if (GC.world != null && GC.player != null) {
         boolean var2 = this.I1ll11I1lll1II1Il11l11l1IIl11.isSelected();
         int var3 = (int)this.range.IlIIl1IIl1IlI1IIl1Il1();
         int var4 = GC.player.getBlockX() >> 4;
         int var5 = GC.player.getBlockZ() >> 4;
         Vec3d var6 = this.tracers.isEnabled() ? this.Il1lII1I11IIIlll111IIIllll1l() : null;
         Frustum var7 = IlIlllI1I1lI1lI1.Il11lIl1111lI();
         int var8 = GC.world.getBottomY();
         int var9 = GC.world.getTopYInclusive() + 1;
         this.IIl11lII11lIlII1III.clear();

         for (BlockESP.II1Il11l111II11IIl var11 : this.Il1Il1lIlI1l1I1I1ll1Il1111I.values()) {
            if (!var11.I.isEmpty() && (!var2 || Math.abs(var11.G - var4) <= var3 && Math.abs(var11.H - var5) <= var3)) {
               this.IIl11lII11lIlII1III.add(var11);
            }
         }

         this.IIl11lII11lIlII1III.sort(Comparator.comparingInt(var2x -> {
            int var3x = var2x.G - var4;
            int var4x = var2x.H - var5;
            return var3x * var3x + var4x * var4x;
         }));
         int var23 = 0;
         int var24 = 0;

         for (BlockESP.II1Il11l111II11IIl var13 : this.IIl11lII11lIlII1III) {
            boolean var14 = var23 < 16384;
            boolean var15 = var6 != null && var24 < 2048;
            if (!var14 && !var15) {
               break;
            }

            int var16 = var13.G << 4;
            int var17 = var13.H << 4;
            boolean var18 = var14 && (var7 == null || var7.isVisible(new Box(var16, var8, var17, var16 + 16, var9, var17 + 16)));
            if (var18 || var15) {
               for (Entry var20 : var13.I.entrySet()) {
                  int var21 = ((BlockESP.l1I1IlllIlI)var20.getValue()).color();
                  BlockPos var22 = (BlockPos)var20.getKey();
                  if (var18 && var23 < 16384) {
                     l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(new Box(var22), var21, 1.0F);
                     var23++;
                  }

                  if (var15 && var24 < 2048) {
                     l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(var6, var22.toCenterPos(), var21, 1.0F, false);
                     var24++;
                  }

                  if ((!var18 || var23 >= 16384) && (!var15 || var24 >= 2048)) {
                     break;
                  }
               }
            }
         }

         this.IIl11lII11lIlII1III.clear();
      }
   }

   @Override
   public ModulePreviewStage.Kind previewKind_R1() {
      return ModulePreviewStage.Kind.BLOCK;
   }

   private BlockESP() {
      this.lIlllI1l11l1lIl1llIl1I1111Il.l1I1IlllIlI(Blocks.DIAMOND_ORE);
      this.lIlllI1l11l1lIl1llIl1I1111Il.II1Il11l111II11IIl(BlockESP::Ill111IlI11l);
   }

   private Vec3d Il1lII1I11IIIlll111IIIllll1l() {
      return new Vec3d(0.0, 0.0, 75.0)
         .rotateX(-((float)Math.toRadians(GC.gameRenderer.getCamera().getPitch())))
         .rotateY(-((float)Math.toRadians(GC.gameRenderer.getCamera().getYaw())))
         .add(FreeCam.Il1II11llI1111llll.IIll1llIllIl1());
   }

   public void II1Il11l111II11IIl(Chunk var1, int var2, int var3) {
      if (this.isEnabled() && this.I1ll11I1lll1II1Il11l11l1IIl11.isSelected()) {
         this.II1Il11l111II11IIl(var1, var2, var3, this.MojangApi(new HashMap<>()));
      }
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         this.Il1Il1lIlI1l1I1I1ll1Il1111I.clear();
         this.IIll1I1I1II1II11IIIIIl = this.lIlllI1l11l1lIl1llIl1I1111Il.l1l1Il1I11IlI1I1l1IIl1l1111lIl();
         this.III1IllII1llI = this.I1ll11I1lll1II1Il11l11l1IIl11.isSelected();
         this.Il111IIIIllIII = GC.world;
         super.onEnable();
         if (this.isEnabled() && this.I1ll11I1lll1II1Il11l11l1IIl11.isSelected()) {
            this.l1I1lI1llI1lI1lI111Il111();
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void II1Il11l111II11IIl(BlockPos var1, Block var2) {
      int var3 = var1.getX() >> 4;
      int var4 = var1.getZ() >> 4;
      long var5 = ChunkPos.toLong(var3, var4);
      if (this.Animation(var2)) {
         BlockESP.II1Il11l111II11IIl var7 = this.Il1Il1lIlI1l1I1I1ll1Il1111I.computeIfAbsent(var5, var2x -> new BlockESP.II1Il11l111II11IIl(var3, var4));
         if (var7.I.size() < 4096 || var7.I.containsKey(var1)) {
            var7.I.put(var1, new BlockESP.l1I1IlllIlI(var2, Ill111IlI11l(var2)));
         }
      } else {
         BlockESP.II1Il11l111II11IIl var8 = this.Il1Il1lIlI1l1I1I1ll1Il1111I.get(var5);
         if (var8 != null) {
            var8.I.remove(var1);
         }
      }
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      ClientWorld var2 = GC.world;
      if (GC.player == null || var2 == null) {
         this.Il1Il1lIlI1l1I1I1ll1Il1111I.clear();
         this.Il111IIIIllIII = null;
      } else if (var2 != this.Il111IIIIllIII) {
         this.Il111IIIIllIII = var2;
         this.Il1Il1lIlI1l1I1I1ll1Il1111I.clear();
         this.III1IllII1llI = this.I1ll11I1lll1II1Il11l11l1IIl11.isSelected();
         if (this.III1IllII1llI) {
            this.l1I1lI1llI1lI1lI111Il111();
         }
      } else {
         boolean var3 = this.I1ll11I1lll1II1Il11l11l1IIl11.isSelected();
         if (var3 && !this.III1IllII1llI) {
            this.III1IllII1llI = true;
            this.l1I1lI1llI1lI1lI111Il111();
         } else {
            this.III1IllII1llI = var3;
            if (this.lIlllI1l11l1lIl1llIl1I1111Il.l1l1Il1I11IlI1I1l1IIl1l1111lIl() != this.IIll1I1I1II1II11IIIIIl) {
               this.IIll1I1I1II1II11IIIIIl = this.lIlllI1l11l1lIl1llIl1I1111Il.l1l1Il1I11IlI1I1l1IIl1l1111lIl();
               this.l111lIIlll1ll111I11lllIIII1();
               if (var3) {
                  this.l1I1lI1llI1lI1lI111Il111();
               }
            }

            this.IllI1l1l1(var2);
         }
      }
   }

   private void l1I1lI1llI1lI1lI111Il111() {
      ClientWorld var1 = GC.world;
      ClientPlayerEntity var2 = GC.player;
      if (var1 != null && var2 != null) {
         int var3 = Math.max((int)this.range.IlIIl1IIl1IlI1IIl1Il1(), (Integer)GC.options.getViewDistance().getValue() + 3);
         int var4 = var2.getBlockX() >> 4;
         int var5 = var2.getBlockZ() >> 4;
         Predicate var6 = this.MojangApi(new HashMap<>());

         for (int var7 = var4 - var3; var7 <= var4 + var3; var7++) {
            for (int var8 = var5 - var3; var8 <= var5 + var3; var8++) {
               Chunk var9 = var1.getChunk(var7, var8, ChunkStatus.FULL, false);
               if (var9 != null) {
                  this.II1Il11l111II11IIl(var9, var7, var8, var6);
               }
            }
         }
      }
   }

   private void IllI1l1l1(CustomDrawContext var1, float var2, float var3, float var4, Color var5) {
      float var6 = (float)Math.toRadians(45.0);
      float var7 = (float)Math.toRadians(30.0);
      float var8 = (float)Math.cos(var6);
      float var9 = (float)Math.sin(var6);
      float var10 = (float)Math.cos(var7);
      float var11 = (float)Math.sin(var7);
      float var12 = 0.5F;
      float[][] var13 = new float[][]{
         {-var12, -var12, -var12},
         {var12, -var12, -var12},
         {var12, -var12, var12},
         {-var12, -var12, var12},
         {-var12, var12, -var12},
         {var12, var12, -var12},
         {0.5F, 0.5F, 0.5F},
         {-var12, var12, var12}
      };
      float[][] var14 = new float[8][2];

      for (int var15 = 0; var15 < 8; var15++) {
         float var16 = var13[var15][0] * var8 + var13[var15][2] * var9;
         float var17 = -var13[var15][0] * var9 + var13[var15][2] * var8;
         var14[var15][0] = var2 + var16 * var4;
         var14[var15][1] = var3 - (var13[var15][1] * var10 - var17 * var11) * var4;
      }

      for (int var18 = 0; var18 < 4; var18++) {
         int var19 = (var18 + 1) % 4;
         this.II1Il11l111II11IIl(var1, var14[var18][0], var14[var18][1], var14[var19][0], var14[var19][1], 1.0F, var5);
         this.II1Il11l111II11IIl(var1, var14[var18 + 4][0], var14[var18 + 4][1], var14[var19 + 4][0], var14[var19 + 4][1], 1.0F, var5);
         this.II1Il11l111II11IIl(var1, var14[var18][0], var14[var18][1], var14[var18 + 4][0], var14[var18 + 4][1], 1.0F, var5);
      }
   }

   public static final class II1Il11l111II11IIl {
      private final int G;
      private final int H;
      private final Map<BlockPos, BlockESP.l1I1IlllIlI> I = new ConcurrentHashMap<>();
      private static final int __avt = 0;

      private II1Il11l111II11IIl(int var1, int var2) {
         this.G = var1;
         this.H = var2;
      }

      private static int __aetherealVaultGate() {
         return 0;
      }
   }

   public static final class l1I1IlllIlI {
      private final Block J;
      private final int K;
      private static final int __avt = 23070;

      @Override
      public final String toString() {
         return "l1I1IlllIlI[" + "block=" + this.J + ", " + "color=" + this.K + "]";
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.J, this.K);
      }

      private l1I1IlllIlI(Block var1, int var2) {
         this.J = var1;
         this.K = var2;
      }

      public int color() {
         return this.K;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public Block block() {
         return this.J;
      }
   }
}
