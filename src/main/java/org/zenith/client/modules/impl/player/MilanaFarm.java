package org.zenith.client.modules.impl.player;

import com.darkmagician6.eventapi.EventTarget;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.Map.Entry;
import java.util.function.Consumer;
import net.minecraft.block.BeetrootsBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.CropBlock;
import net.minecraft.block.NetherWartBlock;
import net.minecraft.block.PitcherCropBlock;
import net.minecraft.block.enums.DoubleBlockHalf;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.item.HoeItem;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.BlockPos.Mutable;
import org.zenith.Color;
import org.zenith.I111Ill1lIllIIIl;
import org.zenith.I1I111ll;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.Rotation;
import org.zenith.IIIII1111111I11l1l1I1l1I1lI1l;
import org.zenith.IlI11lIIlIl1Il1I1lI;
import org.zenith.IllIlII1l1IIII11lllll1III1;
import org.zenith.Module;
import org.zenith.l1l1IIlI11l11I1l1l;
import org.zenith.l1lII1IllIII;
import org.zenith.BooleanSetting;
import org.zenith.lIIII11lIIl1;
import org.zenith.PlayerTickEvent;
import org.zenith.lIlIIlI1IlllI11;
import org.zenith.PlayerInputEvent;
import org.zenith.ModeSetting;
import org.zenith.Render3DEvent;
import org.zenith.lllllIIII1l1111IllI;
import org.zenith.base.font.Font;
import org.zenith.client.modules.impl.combat.AutoTotem;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "CropFarmer", category = ModuleCategory.PLAYER, description = "module.milanafarm.description")
@Allow2Generation(level = GenerationLevel.FAST)
public final class MilanaFarm extends Module {
   public static final MilanaFarm Ill1II11IlI11l1l1 = new MilanaFarm();
   private static final long ll1l1IIIllIII = 1000000000L;
   private final ModeSetting crop = new ModeSetting(
      "module.cropFarmer.crop",
      "module.cropFarmer.crop.desc",
      MilanaFarm.II1Il11l111II11IIl.II1I1111I1IllIll1I1llllII1.IIl11lIl1lll1II1l11I1l11,
      MilanaFarm.II1Il11l111II11IIl.IlI1lIIIIlIll1ll1lIIl11I.IIl11lIl1lll1II1l11I1l11,
      MilanaFarm.II1Il11l111II11IIl.lIIlIIIII1111lII.IIl11lIl1lll1II1l11I1l11,
      MilanaFarm.II1Il11l111II11IIl.lIIlI11lI1I1ll1lI1IIllI.IIl11lIl1lll1II1l11I1l11,
      MilanaFarm.II1Il11l111II11IIl.l11lIIlIII11lll1Ill1lllIIll1l.IIl11lIl1lll1II1l11I1l11,
      MilanaFarm.II1Il11l111II11IIl.IIll11l1II1I1l1lIIlll1I1Il.IIl11lIl1lll1II1l11I1l11,
      MilanaFarm.II1Il11l111II11IIl.lI1I1I111I1lIIlIII11Il.IIl11lIl1lll1II1l11I1l11
   );
   private final BooleanSetting renderUnsuitableBeds = new BooleanSetting(
      "module.cropFarmer.renderUnsuitableBeds", "module.cropFarmer.renderUnsuitableBeds.desc", false, this::IIII11IlII1lllIll1llIIll11lII
   );
   private final BooleanSetting renderLowLightBeds = new BooleanSetting(
      "module.cropFarmer.renderLowLightBeds", "module.cropFarmer.renderLowLightBeds.desc", false, () -> this.II1lll1IIll1I11ll().I1l1ll1III > 0
   );
   private final BooleanSetting renderWaterPositions = new BooleanSetting(
      "module.cropFarmer.renderWaterPositions", "module.cropFarmer.renderWaterPositions.desc", false, this::IIII11IlII1lllIll1llIIll11lII
   );
   private final BooleanSetting x = new BooleanSetting("1.20.x", "module.cropFarmer.legacyBypass.desc", false);
   private final IlI11lIIlIl1Il1I1lI IIIIlll1lI = new IlI11lIIlIl1Il1I1lI();
   private final IlI11lIIlIl1Il1I1lI I11111IIII1 = new IlI11lIIlIl1Il1I1lI();
   private final IlI11lIIlIl1Il1I1lI IIII1IIlIIllllIII1I1ll11I = new IlI11lIIlIl1Il1I1lI();
   private final Set<Integer> I11Ill1IlIl1lllIll = new HashSet<>();
   private final Map<BlockPos, MilanaFarm.IllI1l1l1> lI1111IIIIlll1l11111ll1l1I1 = new HashMap<>();
   private List<BlockPos> llI1IIlIl1Il11ll11I1lIl1l11l1l = Collections.emptyList();
   private boolean IIll1l1Ill1llIIlIlIlII1II1I;
   private List<BlockPos> lI1ll1IllI1ll1ll1IllllIlII1I;
   private BitSet ll1ll1I1lI1IllIlI11Il1I;
   private List<BlockPos> I1IlIllII11ll1lII111l1I1IlIII = Collections.emptyList();
   private String lIl1lIlI1l11IIl1lIl1;
   private MilanaFarm.II1Il11l111II11IIl IIlI111l1I11II1l;
   private static final int I1II1lI1I1 = 4194304;
   private byte[] IIllII11lll1IlII1Il11l1I1 = new byte[0];
   private boolean IIl11l11l1lII11l1lI1I1I1lIlI1;
   private int II1l1I1l1II;
   private int ll1llIlIIIlI111ll1l1IlI111I1l;
   private int I1II1lIl1lIIIIlll1I11I1III1;
   private int IIIllIlI11Il1llll1;
   private int l111IIl1l1IllllI;
   private int IIll1lI11lllIl111Il1I1lI;
   private BlockHitResult l11lIIIIII1111111Il1IIl = null;
   private static final Comparator<BlockPos> llII1l1IlI1lI1I1IlI1II1IIlIll1 = Comparator.<BlockPos>comparingInt(Vec3i::getX)
      .thenComparingInt(Vec3i::getZ)
      .thenComparingInt(Vec3i::getY);
   private static final int __avt = __aetherealVaultGate();

   private List<BlockPos> l1lll11l1l(BlockPos var1, BlockPos var2) {
      TreeMap var3 = new TreeMap();
      HashMap var4 = new HashMap();
      ArrayList var5 = new ArrayList();
      BitSet var6 = new BitSet();
      this.lIIl11l111lIIl1ll(var1, var2);

      try {
         for (BlockPos var8 : getBlocksInZone(var1, var2)) {
            if (this.II1ll11lIl1l1I1ll1lllI1l(var8)) {
               var3.computeIfAbsent(var8.getY(), var0 -> new ArrayList<>()).add(var8);
               if (!this.I1Illl111l11Illl1Il111(var8)) {
                  var6.set(var5.size());
                  var4.computeIfAbsent(var8.getY(), var0 -> new ArrayList<>()).add(var8);
               }

               var5.add(var8);
            }
         }
      } finally {
         this.Il1l1lII();
      }

      if (var5.equals(this.lI1ll1IllI1ll1ll1IllllIlII1I) && var6.equals(this.ll1ll1I1lI1IllIlI11Il1I)) {
         return this.I1IlIllII11ll1lII111l1I1IlIII;
      }

      ArrayList var12 = new ArrayList();

      for (Entry var9 : var3.entrySet()) {
         var12.addAll(this.l1I1IlllIlI((List<BlockPos>)var9.getValue(), var4.getOrDefault(var9.getKey(), Collections.emptyList())));
      }

      this.lI1ll1IllI1ll1ll1IllllIlII1I = var5;
      this.ll1ll1I1lI1IllIlI11Il1I = var6;
      this.I1IlIllII11ll1lII111l1I1IlIII = var12;
      return var12;
   }

   private void Il1l1lII() {
      this.IIl11l11l1lII11l1lI1I1I1lIlI1 = false;
   }

   private boolean l11IllI1I11(BlockState var1) {
      return var1.isOf(Blocks.GRASS_BLOCK)
         || var1.isOf(Blocks.DIRT_PATH)
         || var1.isOf(Blocks.DIRT)
         || var1.isOf(Blocks.COARSE_DIRT)
         || var1.isOf(Blocks.ROOTED_DIRT);
   }

   public Rotation I11l111111() {
      return this.l1IIl11lI(Collections.emptySet());
   }

   @EventTarget
   public void onRender3D(Render3DEvent var1) {
      if (this.renderUnsuitableBeds.isEnabled() && this.IIII11IlII1lllIll1llIIll11lII()) {
         BlockPos var2 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().IlIlII1l1lI1I1l1III1llllI1111().l11l11llllI11111Il1IIll();
         BlockPos var3 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().IlIlII1l1lI1I1l1III1llllI1111().lIlI1ll1I1I();
         if (var2 != null && var3 != null) {
            int var4 = Color.RED.getRGB();
            this.lIIl11l111lIIl1ll(var2, var3);

            try {
               II1Il11l111II11IIl(var2, var3, var2x -> {
                  if (this.II1ll11lIl1l1I1ll1lllI1l(var2x) && !this.RenderTickEvent(var2x)) {
                     l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(new Box(var2x), var4, 1.0F);
                  }
               });
            } finally {
               this.Il1l1lII();
            }
         }
      }
   }

   private MilanaFarm.II1Il11l111II11IIl II1lll1IIll1I11ll() {
      String var1 = this.crop.get();
      MilanaFarm.II1Il11l111II11IIl var2 = this.IIlI111l1I11II1l;
      if (var2 == null || !var1.equals(this.lIl1lIlI1l11IIl1lIl1)) {
         var2 = MilanaFarm.II1Il11l111II11IIl.llIlIl1lllI1III1I(var1);
         this.IIlI111l1I11II1l = var2;
         this.lIl1lIlI1l11IIl1lIl1 = var1;
      }

      return var2;
   }

   private Rotation l1IIl11lI(Set<BlockPos> var1) {
      BlockPos var2 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().IlIlII1l1lI1I1l1III1llllI1111().l11l11llllI11111Il1IIll();
      BlockPos var3 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().IlIlII1l1lI1I1l1III1llllI1111().lIlI1ll1I1I();
      boolean var4 = this.I1I1llIIIl11();
      boolean var5 = this.Illlll1ll1lllI1l1();
      BlockPos var6 = null;
      BlockPos var7 = null;
      BlockPos var8 = null;
      double var9 = Double.MAX_VALUE;
      double var11 = Double.MAX_VALUE;
      double var13 = Double.MAX_VALUE;
      int var15 = Math.min(var2.getX(), var3.getX());
      int var16 = Math.max(var2.getX(), var3.getX());
      int var17 = Math.min(var2.getY(), var3.getY());
      int var18 = Math.max(var2.getY(), var3.getY());
      int var19 = Math.min(var2.getZ(), var3.getZ());
      int var20 = Math.max(var2.getZ(), var3.getZ());
      Mutable var21 = new Mutable();
      Mutable var22 = new Mutable();
      this.lIIl11l111lIIl1ll(var2, var3);

      try {
         for (int var23 = var15; var23 <= var16; var23++) {
            for (int var24 = var17; var24 <= var18; var24++) {
               for (int var25 = var19; var25 <= var20; var25++) {
                  var21.set(var23, var24, var25);
                  if (!var1.contains(var21)) {
                     BlockState var26 = GC.world.getBlockState(var21);
                     BlockState var27 = GC.world.getBlockState(var22.set(var23, var24 + 1, var25));
                     if (var4 && this.II1Il11l111II11IIl(var21, var26, var27)) {
                        double var35 = GC.player.squaredDistanceTo(Vec3d.of(var21));
                        if (var35 < var9) {
                           var9 = var35;
                           var6 = var21.toImmutable();
                        }
                     } else if (var5 && this.l1I1IlllIlI(var26, var27)) {
                        double var28 = GC.player.squaredDistanceTo(Vec3d.of(var21));
                        if (var28 < var11) {
                           var11 = var28;
                           var7 = var21.toImmutable();
                        }
                     }

                     if (this.l1IIIIl1lII1IlIIIll1(var26)) {
                        double var36 = GC.player.squaredDistanceTo(Vec3d.ofCenter(var21));
                        if (var36 < var13) {
                           var13 = var36;
                           var8 = var21.toImmutable();
                        }
                     }
                  }
               }
            }
         }
      } finally {
         this.Il1l1lII();
      }

      Vec3d var34 = GC.player.getEyePos();
      Rotation var33;
      if (var4 && var6 != null) {
         var33 = I1I111ll.IIIl1llll1lIIlI1lIlII1l1lI1III(var6.toCenterPos().add(0.0, 0.5, 0.0).subtract(var34));
      } else if (var7 == null || !(var7.toCenterPos().squaredDistanceTo(var34) < 20.0) && var8 != null) {
         if (var8 != null) {
            var33 = I1I111ll.IIIl1llll1lIIlI1lIlII1l1lI1III(var8.toCenterPos().add(0.0, -0.5, 0.0).subtract(var34));
         } else {
            var33 = null;
         }
      } else {
         var33 = I1I111ll.IIIl1llll1lIIlI1lIlII1l1lI1III(var7.toCenterPos().add(0.0, 0.5, 0.0).subtract(var34));
      }

      return var33 == null
         ? null
         : Gy.PotionItemFilter().I1IIIII1IIlIIllIlI1I1l1l1lIII().II1Il11l111II11IIl(GA.I1IIIII1IIlIIllIlI1I1l1l1lIII().CosmeticsConfig(var33));
   }

   private BlockHitResult II1Il11l111II11IIl(Rotation var1, Set<BlockPos> var2) {
      BlockHitResult var3 = lIIII11lIIl1.II1Il11l111II11IIl(GC.player.getCameraPosVec(1.0F), var1, GC.player.getBlockInteractionRange(), var2x -> {
         if (var2x == null) {
            return false;
         }

         BlockPos var3x = var2x.getBlockPos();
         if (var2.contains(var3x)) {
            return false;
         }

         BlockState var4 = GC.world.getBlockState(var3x);
         BlockState var5 = GC.world.getBlockState(var3x.up());
         return this.l1IIIIl1lII1IlIIIll1(var4) || this.II1Il11l111II11IIl(var3x, var4, var5) || this.Illlll1ll1lllI1l1() && this.l1I1IlllIlI(var4, var5);
      });
      return var3 != null && var3.getType() != Type.MISS ? var3 : null;
   }

   private boolean Illlll1ll1lllI1l1() {
      return GC.player.getMainHandStack().getItem() instanceof HoeItem;
   }

   public boolean l1IIIIl1lII1IlIIIll1(BlockState var1) {
      return switch (this.II1lll1IIll1I11ll()) {
         case II1I1111I1IllIll1I1llllII1 -> var1.isOf(Blocks.NETHER_WART) && var1.get(NetherWartBlock.AGE) == 3;
         case IlI1lIIIIlIll1ll1lIIl11I -> var1.isOf(Blocks.CARROTS) && var1.get(CropBlock.AGE) == 7;
         case lIIlIIIII1111lII -> var1.isOf(Blocks.POTATOES) && var1.get(CropBlock.AGE) == 7;
         case lIIlI11lI1I1ll1lI1IIllI -> var1.isOf(Blocks.BEETROOTS) && var1.get(BeetrootsBlock.AGE) == 3;
         case l11lIIlIII11lll1Ill1lllIIll1l -> var1.isOf(Blocks.WHEAT) && var1.get(CropBlock.AGE) == 7;
         case IIll11l1II1I1l1lIIlll1I1Il -> var1.isOf(Blocks.TORCHFLOWER);
         case lI1I1I111I1lIIlIII11Il -> var1.isOf(Blocks.PITCHER_CROP)
            && var1.get(PitcherCropBlock.AGE) == 4
            && var1.get(PitcherCropBlock.HALF) == DoubleBlockHalf.LOWER;
      };
   }

   public Item llIlIIIl1Il11() {
      return this.II1lll1IIll1I11ll().lIllI11I1I1lII;
   }

   private boolean RenderTickEvent(BlockPos var1) {
      if (!this.IIII11IlII1lllIll1llIIll11lII()) {
         return true;
      }

      BlockPos var2 = var1.up();
      if (!this.I1Illl111l11Illl1Il111(var1) && !GC.world.hasRain(var2)) {
         return false;
      }

      BlockState var3 = GC.world.getBlockState(var2.up());
      return this.II1lll1IIll1I11ll() != MilanaFarm.II1Il11l111II11IIl.lI1I1I111I1lIIlIII11Il || var3.isAir() || var3.isOf(Blocks.PITCHER_CROP);
   }

   private void PlayerInputEvent(BlockPos var1) {
      BlockPos var2 = var1.down();
      BlockState var3 = GC.world.getBlockState(var2);
      if (this.I1I1llIIIl11()
         && var3.isOf(this.II1lll1IIll1I11ll().llI11lI1111lIIll1llIIIlIlIlI)
         && (!this.IIII11IlII1lllIll1llIIll11lII() || this.RenderTickEvent(var2))) {
         IllIlII1l1IIII11lllll1III1.II1Il11l111II11IIl(this.l11Il1I1IIl1lll111l1111lllIIl(var2), Hand.OFF_HAND);
      }
   }

   public void II1Il11l111II11IIl(BlockHitResult var1, BlockState var2) {
      if (this.l1IIIIl1lII1IlIIIll1(var2)) {
         GC.interactionManager.updateBlockBreakingProgress(var1.getBlockPos(), var1.getSide());
         GC.player.swingHand(Hand.MAIN_HAND);
         this.PlayerInputEvent(var1.getBlockPos());
      } else if (this.l1I1IlllIlI(var2, GC.world.getBlockState(var1.getBlockPos().up()))) {
         if (this.Illlll1ll1lllI1l1()) {
            IllIlII1l1IIII11lllll1III1.II1Il11l111II11IIl(var1, Hand.MAIN_HAND);
         }
      } else if (this.II1Il11l111II11IIl(var1.getBlockPos(), var2, GC.world.getBlockState(var1.getBlockPos().up()))) {
         IllIlII1l1IIII11lllll1III1.II1Il11l111II11IIl(this.l11Il1I1IIl1lll111l1111lllIIl(var1.getBlockPos()), Hand.OFF_HAND);
      }
   }

   @EventTarget
   public void onRender3D2(Render3DEvent var1) {
      if (this.renderWaterPositions.isEnabled() && this.IIII11IlII1lllIll1llIIll11lII()) {
         BlockPos var2 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().IlIlII1l1lI1I1l1III1llllI1111().l11l11llllI11111Il1IIll();
         BlockPos var3 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().IlIlII1l1lI1I1l1III1llllI1111().lIlI1ll1I1I();
         if (var2 != null && var3 != null) {
            if (!this.IIll1l1Ill1llIIlIlIlII1II1I || this.IIII1IIlIIllllIII1I1ll11I.I1lllIIlIlll(1000L)) {
               this.llI1IIlIl1Il11ll11I1lIl1l11l1l = this.l1lll11l1l(var2, var3);
               this.IIll1l1Ill1llIIlIlIlII1II1I = true;
            }

            this.llI1IIlIl1Il11ll11I1lIl1l11l1l.forEach(var0 -> l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(new Box(var0), new Color(0, 120, 255).getRGB(), 1.0F));
         }
      }
   }

   private MilanaFarm.l1I1IlllIlI Animation(BlockPos var1, BlockState var2) {
      if (this.l1IIIIl1lII1IlIIIll1(var2)) {
         return MilanaFarm.l1I1IlllIlI.lII1IlIl1l1ll1l;
      } else {
         BlockState var3 = GC.world.getBlockState(var1.up());
         if (this.Illlll1ll1lllI1l1() && this.l1I1IlllIlI(var2, var3)) {
            return MilanaFarm.l1I1IlllIlI.lIIll1lllll1lIll;
         } else {
            return this.II1Il11l111II11IIl(var1, var2, var3) ? MilanaFarm.l1I1IlllIlI.l1llII1llI1 : null;
         }
      }
   }

   public void II1l1lIllllll11ll1() {
      this.llIll1IIIIIll1ll1llI1I1I1I();
      Rotation var1 = null;
      HashSet var2 = new HashSet<>(this.lI1111IIIIlll1l11111ll1l1I1.keySet());

      for (int var3 = 0; var3 < 4; var3++) {
         Rotation var4 = this.l1IIl11lI(var2);
         if (var4 == null) {
            break;
         }

         BlockHitResult var5 = this.II1Il11l111II11IIl(var4, var2);
         if (var5 == null) {
            var1 = var4;
            break;
         }

         BlockPos var6 = var5.getBlockPos();
         var2.add(var6);
         BlockState var7 = GC.world.getBlockState(var6);
         MilanaFarm.l1I1IlllIlI var8 = this.Animation(var6, var7);
         if (var8 != null) {
            IllIlII1l1IIII11lllll1III1.II1Il11l111II11IIl(0.0, var4);
            this.l1I1IlllIlI(var5, var7);
            this.lI1111IIIIlll1l11111ll1l1I1.put(var6, new MilanaFarm.IllI1l1l1(var8, System.nanoTime()));
         }

         var1 = var4;
      }

      Rotation var9 = this.l1IIl11lI(var2);
      Rotation var10 = var9 != null ? var9 : (var1 == null ? Gy.PotionItemFilter().I1IIIII1IIlIIllIlI1I1l1l1lIII() : var1);
      Rotation var11 = this.l11Il1Il1IIl(var10)
         .IlII1lII1lIIIll((float)lIlIIlI1IlllI11.UserSearchApi(-5.0, 5.0), (float)lIlIIlI1IlllI11.UserSearchApi(-5.0, 5.0));
      org.zenith.II1Il11l111II11IIl.l1I1IlllIlI()
         .PotionItemFilter()
         .II1Il11l111II11IIl(
            new lllllIIII1l1111IllI(var11, () -> GB.II1Il11l111II11IIl(GB.IIIl11IIII11llIIl111l(), var11), GB.IIIl11IIII11llIIl111l()), 7, this
         );
   }

   private boolean IIII11IlII1lllIll1llIIll11lII() {
      return this.II1lll1IIll1I11ll().llI11lI1111lIIll1llIIIlIlIlI == Blocks.FARMLAND;
   }

   private void I1II1Il1I1ll11Il1I1llI11(Font var1, String var2, float var3, float var4, Color var5) {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private boolean I1I1llIIIl11() {
      return GC.player.getStackInHand(Hand.OFF_HAND).getItem() == this.I1I1lll1llIlI1l1ll_R1();
   }

   private void lIIl11l111lIIl1ll(BlockPos var1, BlockPos var2) {
      int var3 = Math.min(var1.getX(), var2.getX()) - 4;
      int var4 = Math.max(var1.getX(), var2.getX()) + 4;
      int var5 = Math.min(var1.getY(), var2.getY());
      int var6 = Math.max(var1.getY(), var2.getY()) + 1;
      int var7 = Math.min(var1.getZ(), var2.getZ()) - 4;
      int var8 = Math.max(var1.getZ(), var2.getZ()) + 4;
      long var9 = (long)(var4 - var3 + 1) * (var6 - var5 + 1) * (var8 - var7 + 1);
      if (var9 > 0L && var9 <= 4194304L) {
         int var11 = (int)var9;
         if (this.IIllII11lll1IlII1Il11l1I1.length < var11) {
            this.IIllII11lll1IlII1Il11l1I1 = new byte[var11];
         } else {
            Arrays.fill(this.IIllII11lll1IlII1Il11l1I1, 0, var11, (byte)0);
         }

         this.II1l1I1l1II = var3;
         this.ll1llIlIIIlI111ll1l1IlI111I1l = var5;
         this.I1II1lIl1lIIIIlll1I11I1III1 = var7;
         this.IIIllIlI11Il1llll1 = var4 - var3 + 1;
         this.l111IIl1l1IllllI = var6 - var5 + 1;
         this.IIll1lI11lllIl111Il1I1lI = var8 - var7 + 1;
         this.IIl11l11l1lII11l1lI1I1I1lIlI1 = true;
      } else {
         this.IIl11l11l1lII11l1lI1I1I1lIlI1 = false;
      }
   }

   private boolean l1I1IlllIlI(BlockState var1, BlockState var2) {
      return this.IIII11IlII1lllIll1llIIll11lII() && var2.isAir() && this.l11IllI1I11(var1);
   }

   public void l1I1IlllIlI(BlockHitResult var1, BlockState var2) {
      if (this.l1IIIIl1lII1IlIIIll1(var2)) {
         GC.interactionManager.updateBlockBreakingProgress(var1.getBlockPos(), var1.getSide());
         this.PlayerInputEvent(var1.getBlockPos());
      } else if (this.l1I1IlllIlI(var2, GC.world.getBlockState(var1.getBlockPos().up()))) {
         if (this.Illlll1ll1lllI1l1()) {
            IllIlII1l1IIII11lllll1III1.II1Il11l111II11IIl(var1, Hand.MAIN_HAND);
         }
      } else if (this.II1Il11l111II11IIl(var1.getBlockPos(), var2, GC.world.getBlockState(var1.getBlockPos().up()))) {
         IllIlII1l1IIII11lllll1III1.II1Il11l111II11IIl(this.l11Il1I1IIl1lll111l1111lllIIl(var1.getBlockPos()), Hand.OFF_HAND);
      }
   }

   private boolean II1ll11lIl1l1I1ll1lllI1l(BlockPos var1) {
      BlockState var2 = GC.world.getBlockState(var1);
      return var2.isOf(Blocks.FARMLAND) || this.l11IllI1I11(var2) && GC.world.getBlockState(var1.up()).isAir();
   }

   public void I1I1lll1llIlI1l1ll() {
   }

   public boolean IIIII111lIIIIIIlIlII11() {
      return org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().IlIlII1l1lI1I1l1III1llllI1111().l11l11llllI11111Il1IIll() != null
            && org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().IlIlII1l1lI1I1l1III1llllI1111().lIlI1ll1I1I() != null
         ? GC.player.isUsingItem()
            || GC.currentScreen instanceof ChatScreen
            || GC.currentScreen instanceof InventoryScreen
            || !(GC.player.currentScreenHandler instanceof PlayerScreenHandler)
         : true;
   }

   public static List<BlockPos> getBlocksInZone(BlockPos var0, BlockPos var1) {
      ArrayList var2 = new ArrayList();
      int var3 = Math.min(var0.getX(), var1.getX());
      int var4 = Math.max(var0.getX(), var1.getX());
      int var5 = Math.min(var0.getY(), var1.getY());
      int var6 = Math.max(var0.getY(), var1.getY());
      int var7 = Math.min(var0.getZ(), var1.getZ());
      int var8 = Math.max(var0.getZ(), var1.getZ());

      for (int var9 = var3; var9 <= var4; var9++) {
         for (int var10 = var5; var10 <= var6; var10++) {
            for (int var11 = var7; var11 <= var8; var11++) {
               var2.add(new BlockPos(var9, var10, var11));
            }
         }
      }

      return var2;
   }

   public boolean II1Il11l111II11IIl(BlockState var1, BlockState var2) {
      return var1.isOf(this.II1lll1IIll1I11ll().llI11lI1111lIIll1llIIIlIlIlI) && var2.isAir();
   }

   private Rotation l11Il1Il1IIl(Rotation var1) {
      Rotation var2 = Gy.PotionItemFilter().I1IIIII1IIlIIllIlI1I1l1l1lIII();
      return var2.II1Il11l111II11IIl(var2.CosmeticsConfig(var1));
   }

   private BlockHitResult l11Il1I1IIl1lll111l1111lllIIl(BlockPos var1) {
      return new BlockHitResult(var1.toCenterPos().add(0.0, 0.5, 0.0), Direction.UP, var1, false);
   }

   @EventTarget
   public void l1I1IlllIlI(IIIII1111111I11l1l1I1l1I1lI1l var1) {
      if (org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().IlIlII1l1lI1I1l1III1llllI1111().l11l11llllI11111Il1IIll() == null) {
         if (GC.player.age % 80 == 0) {
            org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().CaptchaLogger().II1Il11l111II11IIl("4", Text.of("Отметьте точку .region pos1"), 4000L);
         }
      } else if (org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().IlIlII1l1lI1I1l1III1llllI1111().lIlI1ll1I1I() == null) {
         if (GC.player.age % 80 == 0) {
            org.zenith.II1Il11l111II11IIl.l1I1IlllIlI()
               .CaptchaLogger()
               .II1Il11l111II11IIl(
                  "4",
                  Text.of("Отметьте точку .region ")
                     .copy()
                     .append(
                        Text.of("pos2")
                           .copy()
                           .setStyle(
                              Style.EMPTY
                                 .withColor(Gy.MojangApi().getCurrentStyle().getPrimaryColor().lI11lIl11Il11111llll().II11IllIIll1Ill1llIIlllIlI())
                           )
                     ),
                  4000L
               );
         }
      } else if (!this.IIIII111lIIIIIIlIlII11()) {
         Slot var2 = l1lII1IllIII.II1Il11l111II11IIl(GC.player.playerScreenHandler, this.I1I1lll1llIlI1l1ll_R1());
         if (!this.I1I1llIIIl11() && var2 != null && I111Ill1lIllIIIl.IllI1l1l1(AutoTotem.class) && I111Ill1lIllIIIl.IllI1l1l1(MilanaFarm.class)) {
            I111Ill1lIllIIIl.II1Il11l111II11IIl(MilanaFarm.class, () -> {
               if (!(GC.player.currentScreenHandler instanceof PlayerScreenHandler)) {
                  l1lII1IllIII.closeScreen();
               }

               l1lII1IllIII.II1Il11l111II11IIl(var2, Hand.OFF_HAND, true);
            });
         } else {
            Rotation var3 = this.I11l111111();
            if (var3 != null) {
               if (this.x.isEnabled()) {
                  this.II1l1lIllllll11ll1();
               } else {
                  Rotation var4 = this.l11Il1Il1IIl(var3);
                  org.zenith.II1Il11l111II11IIl.l1I1IlllIlI()
                     .PotionItemFilter()
                     .II1Il11l111II11IIl(
                        new lllllIIII1l1111IllI(var4, () -> GB.II1Il11l111II11IIl(GB.IIIl11IIII11llIIl111l(), var4), GB.lIll1I111lIll1ll1II1I1II()), 7, this
                     );
               }
            }
         }
      }
   }

   private boolean I1Illl111l11Illl1Il111(BlockPos var1) {
      int var2 = var1.getX();
      int var3 = var1.getY();
      int var4 = var1.getZ();
      Mutable var5 = new Mutable();

      for (int var6 = -4; var6 <= 4; var6++) {
         for (int var7 = 0; var7 <= 1; var7++) {
            for (int var8 = -4; var8 <= 4; var8++) {
               if (this.l11llIlIl1(var5.set(var2 + var8, var3 + var7, var4 + var6))) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   @Override
   public boolean isPremium() {
      if (__avt == 23070) {
         return true;
      } else {
         throw new IllegalStateException();
      }
   }

   @EventTarget(0)
   public void onPlayerInput(PlayerInputEvent var1) {
      if (!this.IIIII111lIIIIIIlIlII11() && this.I11l111111() != null) {
         var1.IllI1l1l1(true);
      }
   }

   private MilanaFarm() {
   }

   private void llIll1IIIIIll1ll1llI1I1I1I() {
      long var1 = System.nanoTime();
      this.lI1111IIIIlll1l11111ll1l1I1
         .entrySet()
         .removeIf(
            var3 -> var1 - var3.getValue().IIl1I1IIllIlIIl1II >= 1000000000L
               || this.II1Il11l111II11IIl(var3.getKey(), var3.getValue().IIll1l1II1IIllI1l11l11I11)
         );
   }

   private boolean II1Il11l111II11IIl(BlockPos var1, MilanaFarm.l1I1IlllIlI var2) {
      BlockState var3 = GC.world.getBlockState(var1);
      BlockState var4 = GC.world.getBlockState(var1.up());

      return switch (var2) {
         case lII1IlIl1l1ll1l -> !this.l1IIIIl1lII1IlIIIll1(var3);
         case lIIll1lllll1lIll -> !this.l1I1IlllIlI(var3, var4);
         case l1llII1llI1 -> !var4.isAir();
      };
   }

   @EventTarget
   public void onRender3D3(Render3DEvent var1) {
      if (this.renderLowLightBeds.isEnabled() && this.II1lll1IIll1I11ll().I1l1ll1III != 0) {
         BlockPos var2 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().IlIlII1l1lI1I1l1III1llllI1111().l11l11llllI11111Il1IIll();
         BlockPos var3 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().IlIlII1l1lI1I1l1III1llllI1111().lIlI1ll1I1I();
         if (var2 != null && var3 != null) {
            int var4 = Color.YELLOW.getRGB();
            II1Il11l111II11IIl(var2, var3, var2x -> {
               if (this.II1ll11lIl1l1I1ll1lllI1l(var2x) && !this.Il11lIll1lIl1l1IIll(var2x)) {
                  l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(new Box(var2x), var4, 1.0F);
               }
            });
         }
      }
   }

   private static void II1Il11l111II11IIl(BlockPos var0, BlockPos var1, Consumer<BlockPos> var2) {
      int var3 = Math.min(var0.getX(), var1.getX());
      int var4 = Math.max(var0.getX(), var1.getX());
      int var5 = Math.min(var0.getY(), var1.getY());
      int var6 = Math.max(var0.getY(), var1.getY());
      int var7 = Math.min(var0.getZ(), var1.getZ());
      int var8 = Math.max(var0.getZ(), var1.getZ());
      Mutable var9 = new Mutable();

      for (int var10 = var3; var10 <= var4; var10++) {
         for (int var11 = var5; var11 <= var6; var11++) {
            for (int var12 = var7; var12 <= var8; var12++) {
               var2.accept(var9.set(var10, var11, var12));
            }
         }
      }
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (!this.IIIII111lIIIIIIlIlII11()) {
         if (!this.x.isEnabled()) {
            BlockHitResult var2 = this.Il1II11Ill1Il11l1llIl11lIIIIl(Gy.PotionItemFilter().I1IIIII1IIlIIllIlI1I1l1l1lIII());
            if (var2 != null) {
               if (this.l11lIIIIII1111111Il1IIl != null && this.l11lIIIIII1111111Il1IIl.getBlockPos().equals(var2.getBlockPos())) {
                  this.l11lIIIIII1111111Il1IIl = var2;
                  BlockState var3 = GC.world.getBlockState(var2.getBlockPos());
                  this.II1Il11l111II11IIl(var2, var3);
               } else {
                  this.l11lIIIIII1111111Il1IIl = var2;
               }
            }
         }
      }
   }

   private boolean II1Il11l111II11IIl(BlockPos var1, BlockState var2, BlockState var3) {
      return this.I1I1llIIIl11() && this.II1Il11l111II11IIl(var2, var3) && (!this.IIII11IlII1lllIll1llIIll11lII() || this.RenderTickEvent(var1));
   }

   private boolean l11llIlIl1(BlockPos var1) {
      if (this.IIl11l11l1lII11l1lI1I1I1lIlI1) {
         int var2 = var1.getX() - this.II1l1I1l1II;
         int var3 = var1.getY() - this.ll1llIlIIIlI111ll1l1IlI111I1l;
         int var4 = var1.getZ() - this.I1II1lIl1lIIIIlll1I11I1III1;
         if (var2 >= 0 && var2 < this.IIIllIlI11Il1llll1 && var3 >= 0 && var3 < this.l111IIl1l1IllllI && var4 >= 0 && var4 < this.IIll1lI11lllIl111Il1I1lI) {
            int var5 = (var2 * this.l111IIl1l1IllllI + var3) * this.IIll1lI11lllIl111Il1I1lI + var4;
            byte var6 = this.IIllII11lll1IlII1Il11l1I1[var5];
            if (var6 == 0) {
               var6 = (byte)(GC.world.getFluidState(var1).isIn(FluidTags.WATER) ? 1 : 2);
               this.IIllII11lll1IlII1Il11l1I1[var5] = var6;
            }

            return var6 == 1;
         }
      }

      return GC.world.getFluidState(var1).isIn(FluidTags.WATER);
   }

   @EventTarget
   public void onRender3D4(Render3DEvent var1) {
      Item var2 = this.llIlIIIl1Il11();
      if (GC.player.playerScreenHandler.slots.stream().filter(var1x -> var1x.id != 45 && var1x.getStack().getItem() == var2).count() < 20L
         && (
            !(GC.currentScreen instanceof GenericContainerScreen var3)
               || !var3.getTitle().getString().contains("Скупщик")
               || !(GC.player.currentScreenHandler instanceof GenericContainerScreenHandler var4)
         )) {
         this.I11Ill1IlIl1lllIll.clear();
      } else if (this.I11111IIII1.IIIIlIllI1111I1lIl(30L)) {
         this.I11111IIII1.reset();
         if (!(GC.currentScreen instanceof GenericContainerScreen) && this.IIIIlll1lI.IIIIlIllI1111I1lIl(3000L)) {
            GC.getNetworkHandler().sendChatCommand("buyer");
            this.IIIIlll1lI.reset();
         } else if (GC.currentScreen instanceof GenericContainerScreen var7
            && var7.getTitle().getString().contains("Скупщик")
            && GC.player.currentScreenHandler instanceof GenericContainerScreenHandler var8) {
            for (Slot var6 : GC.player.currentScreenHandler.slots) {
               if (!this.I11Ill1IlIl1lllIll.contains(var6.id) && var6.id >= var8.getInventory().size() && var6.getStack().getItem() == var2) {
                  this.I11Ill1IlIl1lllIll.add(var6.id);
                  l1lII1IllIII.II1Il11l111II11IIl(var6, 0, SlotActionType.QUICK_MOVE, false);
                  return;
               }
            }

            l1lII1IllIII.II1Il11l111II11IIl(53, 0, SlotActionType.QUICK_MOVE, false);
            GC.player.closeHandledScreen();
         }
      }
   }

   private boolean Il11lIll1lIl1l1IIll(BlockPos var1) {
      return GC.world.getBaseLightLevel(var1.up(), 0) >= this.II1lll1IIll1I11ll().I1l1ll1III;
   }

   public Item I1I1lll1llIlI1l1ll_R1() {
      return this.II1lll1IIll1I11ll().IIIl1l111III1IlIIl11llllII1;
   }

   private List<BlockPos> l1I1IlllIlI(List<BlockPos> var1, List<BlockPos> var2) {
      List var3 = var2.stream().sorted(llII1l1IlI1lI1I1IlI1II1IIlIll1).toList();
      if (var3.isEmpty()) {
         return Collections.emptyList();
      }

      LinkedHashMap var4 = new LinkedHashMap();

      for (BlockPos var6 : var1.stream().sorted(llII1l1IlI1lI1I1IlI1II1IIlIll1).toList()) {
         BitSet var7 = new BitSet(var3.size());

         for (int var8 = 0; var8 < var3.size(); var8++) {
            BlockPos var9 = (BlockPos)var3.get(var8);
            if (Math.abs(var6.getX() - var9.getX()) <= 4 && Math.abs(var6.getZ() - var9.getZ()) <= 4) {
               var7.set(var8);
            }
         }

         if (!var7.isEmpty()) {
            var4.putIfAbsent(var7, var6);
         }
      }

      ArrayList var10 = new ArrayList(var4.values());
      ArrayList var11 = new ArrayList(var4.keySet());
      MilanaFarm.l1lll11l1l var12 = new MilanaFarm.l1lll11l1l(var10, var11, var3.size(), System.nanoTime() + 25000000L);
      return var12.l1II1lIIl1();
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         super.onDisable();
         this.I11Ill1IlIl1lllIll.clear();
         this.lI1111IIIIlll1l11111ll1l1I1.clear();
         this.l11lIIIIII1111111Il1IIl = null;
         this.llI1IIlIl1Il11ll11I1lIl1l11l1l = Collections.emptyList();
         this.IIll1l1Ill1llIIlIlIlII1II1I = false;
         this.lI1ll1IllI1ll1ll1IllllIlII1I = null;
         this.ll1ll1I1lI1IllIlI11Il1I = null;
         this.I1IlIllII11ll1lII111l1I1IlIII = Collections.emptyList();
      } else {
         throw new IllegalStateException();
      }
   }

   public BlockHitResult Il1II11Ill1Il11l1llIl11lIIIIl(Rotation var1) {
      return this.II1Il11l111II11IIl(var1, Collections.emptySet());
   }

   enum II1Il11l111II11IIl {
      II1I1111I1IllIll1I1llllII1("module.cropFarmer.crop.netherWart", Items.NETHER_WART, Items.NETHER_WART, Blocks.SOUL_SAND, 0),
      IlI1lIIIIlIll1ll1lIIl11I("module.cropFarmer.crop.carrot", Items.CARROT, Items.CARROT, Blocks.FARMLAND, 9),
      lIIlIIIII1111lII("module.cropFarmer.crop.potato", Items.POTATO, Items.POTATO, Blocks.FARMLAND, 9),
      lIIlI11lI1I1ll1lI1IIllI("module.cropFarmer.crop.beetroot", Items.BEETROOT_SEEDS, Items.BEETROOT, Blocks.FARMLAND, 9),
      l11lIIlIII11lll1Ill1lllIIll1l("module.cropFarmer.crop.wheat", Items.WHEAT_SEEDS, Items.WHEAT, Blocks.FARMLAND, 9),
      IIll11l1II1I1l1lIIlll1I1Il("module.cropFarmer.crop.torchflower", Items.TORCHFLOWER_SEEDS, Items.TORCHFLOWER, Blocks.FARMLAND, 9),
      lI1I1I111I1lIIlIII11Il("module.cropFarmer.crop.pitcherPlant", Items.PITCHER_POD, Items.PITCHER_PLANT, Blocks.FARMLAND, 8);

      private final String IIl11lIl1lll1II1l11I1l11;
      private final Item IIIl1l111III1IlIIl11llllII1;
      private final Item lIllI11I1I1lII;
      private final Block llI11lI1111lIIll1llIIIlIlIlI;
      private final int I1l1ll1III;
      private static final MilanaFarm.II1Il11l111II11IIl[] IlIlIl1l1Il1 = values();
      private static final int __avt = __aetherealVaultGate();

      private static MilanaFarm.II1Il11l111II11IIl llIlIl1lllI1III1I(String var0) {
         for (MilanaFarm.II1Il11l111II11IIl var4 : IlIlIl1l1Il1) {
            if (var4.IIl11lIl1lll1II1l11I1l11.equals(var0)) {
               return var4;
            }
         }

         return II1I1111I1IllIll1I1llllII1;
      }

      II1Il11l111II11IIl(String var3, Item var4, Item var5, Block var6, int var7) {
         this.IIl11lIl1lll1II1l11I1l11 = var3;
         this.IIIl1l111III1IlIIl11llllII1 = var4;
         this.lIllI11I1I1lII = var5;
         this.llI11lI1111lIIll1llIIIlIlIlI = var6;
         this.I1l1ll1III = var7;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class IllI1l1l1 {
      private final MilanaFarm.l1I1IlllIlI IIll1l1II1IIllI1l11l11I11;
      private final long IIl1I1IIllIlIIl1II;
      private static final int __avt = 0;

      public void lTrniI(MilanaFarm.l1I1IlllIlI var1, long var2) {
      }

      private static int __aetherealVaultGate() {
         return 0;
      }

      private IllI1l1l1(MilanaFarm.l1I1IlllIlI var1, long var2) {
         this.IIll1l1II1IIllI1l11l11I11 = var1;
         this.IIl1I1IIllIlIIl1II = var2;
      }
   }

   enum l1I1IlllIlI {
      lII1IlIl1l1ll1l,
      lIIll1lllll1lIll,
      l1llII1llI1;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class l1lll11l1l {
      private final List<BlockPos> Illll1lI11;
      private final List<BitSet> ll11IIl11Il1lIll1l;
      private final List<List<Integer>> ll1lI11l1IIll11III1lIl1II;
      private final Map<BitSet, Integer> I11I11lllllIlI1IlIIIIIl1l11ll = new HashMap<>();
      private final long II1l1I1IIIllllllIl1lIlIlIIllI1;
      private List<Integer> l111I11Illl1II1I11lI1lll11I;
      private static final int __avt = 23070;

      private List<BlockPos> l1II1lIIl1() {
         if (__avt == 23070) {
            BitSet var1 = new BitSet(this.ll1lI11l1IIll11III1lIl1II.size());
            var1.set(0, this.ll1lI11l1IIll11III1lIl1II.size());
            this.l111I11Illl1II1I11lI1lll11I = this.II1Il11l111II11IIl(var1);
            this.II1Il11l111II11IIl(var1, new ArrayList<>());
            return this.l111I11Illl1II1I11lI1lll11I.stream().map(this.Illll1lI11::get).toList();
         } else {
            throw new IllegalStateException();
         }
      }

      private List<Integer> II1Il11l111II11IIl(BitSet var1) {
         BitSet var2 = (BitSet)var1.clone();
         ArrayList var3 = new ArrayList();

         while (!var2.isEmpty()) {
            int var4 = -1;
            int var5 = 0;

            for (int var6 = 0; var6 < this.ll11IIl11Il1lIll1l.size(); var6++) {
               int var7 = this.II1Il11l111II11IIl(this.ll11IIl11Il1lIll1l.get(var6), var2);
               if (var7 > var5) {
                  var5 = var7;
                  var4 = var6;
               }
            }

            if (var4 == -1) {
               break;
            }

            var3.add(var4);
            var2.andNot(this.ll11IIl11Il1lIll1l.get(var4));
         }

         return var3;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private int l1II1lIIl1(BitSet var1, Integer var2) {
         return 0;
      }

      private int l1I1IlllIlI(BitSet var1) {
         int var2 = var1.nextSetBit(0);
         int var3 = Integer.MAX_VALUE;

         for (int var4 = var2; var4 >= 0; var4 = var1.nextSetBit(var4 + 1)) {
            int var5 = this.ll1lI11l1IIll11III1lIl1II.get(var4).size();
            if (var5 < var3) {
               var3 = var5;
               var2 = var4;
            }
         }

         return var2;
      }

      private int II1Il11l111II11IIl(BitSet var1, BitSet var2) {
         BitSet var3 = (BitSet)var1.clone();
         var3.and(var2);
         return var3.cardinality();
      }

      private l1lll11l1l(List<BlockPos> var1, List<BitSet> var2, int var3, long var4) {
         this.Illll1lI11 = var1;
         this.ll11IIl11Il1lIll1l = var2;
         this.II1l1I1IIIllllllIl1lIlIlIIllI1 = var4;
         this.ll1lI11l1IIll11III1lIl1II = new ArrayList<>(var3);

         for (int var6 = 0; var6 < var3; var6++) {
            this.ll1lI11l1IIll11III1lIl1II.add(new ArrayList<>());
         }

         for (int var8 = 0; var8 < var2.size(); var8++) {
            for (int var7 = ((BitSet)var2.get(var8)).nextSetBit(0); var7 >= 0; var7 = ((BitSet)var2.get(var8)).nextSetBit(var7 + 1)) {
               this.ll1lI11l1IIll11III1lIl1II.get(var7).add(var8);
            }
         }
      }

      private void II1Il11l111II11IIl(BitSet var1, List<Integer> var2) {
         if (__avt != 23070) {
            throw new IllegalStateException();
         }

         if (System.nanoTime() < this.II1l1I1IIIllllllIl1lIlIlIIllI1 && var2.size() < this.l111I11Illl1II1I11lI1lll11I.size()) {
            if (var1.isEmpty()) {
               this.l111I11Illl1II1I11lI1lll11I = new ArrayList<>(var2);
            } else {
               Integer var3 = this.I11I11lllllIlI1IlIIIIIl1l11ll.get(var1);
               if (var3 == null || var3 > var2.size()) {
                  this.I11I11lllllIlI1IlIIIIIl1l11ll.put((BitSet)var1.clone(), var2.size());
                  int var4 = 0;

                  for (BitSet var6 : this.ll11IIl11Il1lIll1l) {
                     var4 = Math.max(var4, this.II1Il11l111II11IIl(var6, var1));
                  }

                  if (var4 != 0 && var2.size() + (var1.cardinality() + var4 - 1) / var4 < this.l111I11Illl1II1I11lI1lll11I.size()) {
                     int var10 = this.l1I1IlllIlI(var1);
                     ArrayList var11 = new ArrayList<>(this.ll1lI11l1IIll11III1lIl1II.get(var10));
                     var11.sort(Comparator.<Integer>comparingInt(var2x -> this.II1Il11l111II11IIl(this.ll11IIl11Il1lIll1l.get(var2x), var1)).reversed());

                     for (int var8 : var11) {
                        BitSet var9 = (BitSet)var1.clone();
                        var9.andNot(this.ll11IIl11Il1lIll1l.get(var8));
                        var2.add(var8);
                        this.II1Il11l111II11IIl(var9, var2);
                        var2.remove(var2.size() - 1);
                        if (System.nanoTime() >= this.II1l1I1IIIllllllIl1lIlIlIIllI1) {
                           return;
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
