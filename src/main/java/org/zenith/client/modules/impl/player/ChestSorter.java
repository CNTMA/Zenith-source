package org.zenith.client.modules.impl.player;

import baritone.api.BaritoneAPI;
import baritone.api.IBaritone;
import baritone.api.Settings;
import baritone.api.Settings.Setting;
import baritone.api.pathing.goals.Goal;
import baritone.api.pathing.goals.GoalBlock;
import baritone.api.pathing.goals.GoalComposite;
import baritone.api.pathing.goals.GoalNear;
import baritone.api.pathing.path.IPathExecutor;
import com.darkmagician6.eventapi.EventTarget;
import java.io.File;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Predicate;
import net.minecraft.block.Block;
import net.minecraft.block.BlockEntityProvider;
import net.minecraft.block.BlockState;
import net.minecraft.block.ChestBlock;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.block.entity.BarrelBlockEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.block.entity.TrappedChestBlockEntity;
import net.minecraft.block.enums.ChestType;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.util.InputUtil;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ContainerComponent;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.ShulkerBoxScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.util.math.Direction.Type;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import net.minecraft.world.chunk.WorldChunk;
import org.zenith.Color;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.I1ll1lllIII11l1;
import org.zenith.ButtonSetting;
import org.zenith.Rotation;
import org.zenith.IIIII1111111I11l1l1I1l1I1lI1l;
import org.zenith.IIlIIIIl1llI;
import org.zenith.Il111IlI1lI1I1IIIl11lll11l1I;
import org.zenith.ListSetting;
import org.zenith.GroupSetting;
import org.zenith.NumberSetting;
import org.zenith.Module;
import org.zenith.StringSetting;
import org.zenith.l1l1IIlI11l11I1l1l;
import org.zenith.BooleanSetting;
import org.zenith.Setting;
import org.zenith.PlayerTickEvent;
import org.zenith.PlayerInputEvent;
import org.zenith.llIllll1I1I11IIII1II11Il;
import org.zenith.ModeSetting;
import org.zenith.Render3DEvent;
import org.zenith.lllllIIII1l1111IllI;
import org.zenith.base.rotation.mods.Ill111IlI11l;
import org.zenith.base.rotation.mods.l11IllI1I11;
import org.zenith.client.modules.impl.render.ChestLabels;
import org.zenith.client.screens.chestlabel.KitEditorPanel;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "ChestSorter", category = ModuleCategory.PLAYER, description = "module.chestsorter.description")
@Allow2Generation(level = GenerationLevel.FAST)
public final class ChestSorter extends Module {
   public static final ChestSorter I111I1Ill1I1I1l11l11I11I1111Il = new ChestSorter();
   private static final String lIIl11l1I1l11I1I1I1II1 = "@any";
   private static final String lIIlllIl1 = "@donate_head";
   private static final String IIIlI1IlIl11Il = "@enchanted";
   private static final String l1IllI1lIlll = "@named";
   private static final String II1I11III1Il11l11ll = "@lore";
   private static final String l1I1l1I11IllIlI1 = "@filled_shulker";
   public static final String I11I1IIll11l1I1 = "module.chestSorter.storageLabel";
   public static final String Il11l111IlII1I1I = "module.chestSorter.sourceLabel";
   public static final String III11IllIlIIlIIl = "module.chestSorter.targetLabel";
   private static final Item[] lIII11ll1IllIIll11lIIIll1 = new Item[]{
      Items.TOTEM_OF_UNDYING,
      Items.GOLDEN_APPLE,
      Items.ENCHANTED_GOLDEN_APPLE,
      Items.ENDER_PEARL,
      Items.EXPERIENCE_BOTTLE,
      Items.DIAMOND,
      Items.NETHERITE_INGOT,
      Items.ELYTRA,
      Items.END_CRYSTAL,
      Items.OBSIDIAN
   };
   private static final String Ill11IlIl1II1IIl11llI1Il1IIll = "module.chestSorter.speed.legit";
   private static final String llII1IIlIl1IlII11 = "module.chestSorter.speed.fast";
   private static final String Il1Il1lI1I1IlI1llIl111l1111I = "module.chestSorter.speed.max";
   private static final String l1lI1IIlll1Il1I1I11IlIII1l = "module.chestSorter.mode.distribute";
   private static final String l1lI1III1I111I1l1llIl11111 = "module.chestSorter.mode.inside";
   private final ModeSetting mode = new ModeSetting(
      "module.chestSorter.mode", "module.chestSorter.mode.desc", "module.chestSorter.mode.distribute", "module.chestSorter.mode.inside"
   );
   private final BooleanSetting allSources = new BooleanSetting("module.chestSorter.allSources", "module.chestSorter.allSources.desc", true);
   private final ModeSetting speed = new ModeSetting(
      "module.chestSorter.speed",
      "module.chestSorter.speed.desc",
      "module.chestSorter.speed.legit",
      "module.chestSorter.speed.fast",
      "module.chestSorter.speed.max"
   );
   private final BooleanSetting keepHotbar = new BooleanSetting("module.chestSorter.keepHotbar", "module.chestSorter.keepHotbar.desc", true);
   private final BooleanSetting walk = new BooleanSetting("module.chestSorter.walk", "module.chestSorter.walk.desc", true);
   private final NumberSetting radius = new NumberSetting(
      "module.chestSorter.radius", 24.0F, 4.0F, 64.0F, 1.0F, "module.chestSorter.radius.desc", "b"
   );
   private final ListSetting containers = new ListSetting(
      "module.chestSorter.containers",
      "module.chestSorter.containers.desc",
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.chestSorter.containers.chest", true),
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.chestSorter.containers.trapped", true),
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.chestSorter.containers.barrel", true),
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.chestSorter.containers.shulker", false)
   );
   private final NumberSetting playerRadius = new NumberSetting(
      "module.chestSorter.playerRadius", 0.0F, 0.0F, 32.0F, 1.0F, "module.chestSorter.playerRadius.desc", "b"
   );
   private final BooleanSetting autoDisable = new BooleanSetting("module.chestSorter.autoDisable", "module.chestSorter.autoDisable.desc", false);
   private final BooleanSetting debugLog = new BooleanSetting("module.chestSorter.debugLog", "module.chestSorter.debugLog.desc", true);
   private final BooleanSetting render2 = new BooleanSetting("module.chestSorter.render", "module.chestSorter.render.desc", true);
   private final ButtonSetting resetMarks = new ButtonSetting(
      "module.chestSorter.resetMarks", "t", "module.chestSorter.resetMarks.desc", this::l11lI1I11lIl
   );
   private final ButtonSetting clearLabels = new ButtonSetting(
      "module.chestSorter.clearLabels", "t", "module.chestSorter.clearLabels.desc", this::ll11llI11I1IlllIlIl1I11I1I
   );
   private static final int Ill1IIIl1I11111I = 4;
   private final StringSetting[] IllI111IlI1III1lll11llll = new StringSetting[4];
   private final Il111IlI1lI1I1IIIl11lll11l1I[] IlIl1llIllI1lIl11lIIl11I1 = new Il111IlI1lI1I1IIIl11lll11l1I[4];
   private boolean llIl1I11l1II11IllII;
   private final ButtonSetting Ill1II1IIl1lI;
   private final GroupSetting I11IIlIlIlIl1IlIIII111;
   private final Map<BlockPos, ChestSorter.l1I1IlllIlI> lIIII1l1ll11lll1l;
   private final Map<BlockPos, Long> lIll1IlIIIll111lIII1I11;
   private final Map<BlockPos, Long> lII1lIIl1II11II1I;
   private List<BlockPos> I1l1II11l;
   private Map<BlockPos, ChestSorter.II1Il11l111II11IIl> Il1lIll111I11lIl11l;
   private Set<BlockPos> llIl1lll1II1Ill1I1llIl;
   private Map<BlockPos, Set<String>> ll1IIl11l11l1II1I11ll1;
   private boolean lII1lll11lIllllIlIl11l1111lI;
   private int lII1l1IIllI;
   private World lIIlllIlll1I1l11I1I1I1lllI;
   private long l1l1I1IlII1;
   private static final long II11ll1lI1III = 10000L;
   private static final long Il1IlII1IIII = 120000L;
   private static final long llIll1III11IIlIlIIIl1I = 120000L;
   private static final long I111l1I1lI1l111I1llIl1IIl1l11 = 1500L;
   private static final int llIl111111llll1llII = 3;
   private static final int IllIlIIIIIl = 6;
   private static final long IlllI1IIllI1I1IIIllII1 = 350L;
   private BlockPos l1Il1I1l11;
   private BlockPos Il11I11lll;
   private long llllIIl1lI111llIl1ll1I11Il1I1;
   private double lIlI11IlIlllll11l1II11I1111l;
   private int lI1Ill11II1II;
   private BlockPos IlIIIIIl1l;
   private long ll1Illll11Il1lI1lIIIlIII1II1l;
   private long ll11Il1ll111llIII1I111l;
   private long IIIII11IlllI1l1llIIIlIlllI1;
   private long IlII1lll1I1;
   private Vec3d lll1IIllllI;
   private BlockPos lIlII1I1ll1;
   private long lI1111llIlI1I;
   private int l11I1lIl1lIlll1I1IllllIll1l;
   private Vec3d lllI1II1lI11;
   private long l1111Ill1l;
   private int lIlII11lII1l11I;
   private BlockPos I1llI1111IllIlI11Illl1ll1lI;
   private ChestSorter.l1lll11l1l llIlI1I1lI1ll1lI;
   private boolean ll1lIll1l111lIl1I1IIlIII11l;
   private int I1I1IIII1lll1llI;
   private int I1IIIl1l1Ill11I1;
   private int IlIIIIlll11III1;
   private final Map<Integer, Integer> lllIlIl11111Il1I1Illl11;
   private final Map<Integer, Long> lI1Ill11l111lI1lIl1;
   private int Ill11lll1l11Ill1111l1IIIll;
   private int IIll1l1lllIIll1lIll1;
   private long lI1ll111III11lI1l1l1I11l;
   private boolean l1l1I1I1IIlII1I1;
   private BlockPos lII1l1Il1IIIlllI11Il1I;
   private final Map<BlockPos, Integer> l1III1I11l1IlI;
   private BlockPos II1I1lllIl11l;
   private int I1llllIl1llIlI1;
   private Slot llI1IlllI1lII11;
   private Slot lII11IlIIlIIll1I1I1lll;
   private long I1111lIl1IlIII1;
   private long lastClickAt;
   private long I1I11llI111I1llI;
   private final ItemStack[] I1lIllII1l1I1lI1III;
   private int lI1IlI111II11l1I1lll1II;
   private int l11Il1IIlI1lIll;
   private boolean I1lIllI1Il;
   private final Set<String> lI111Il1I1;
   private String status;
   private Rotation lI1l11II1IIIIIIII1;
   private final org.zenith.base.rotation.mods.lIIl11l111lIIl1ll l111IllIlI;
   private final l11IllI1I11 l1Ill1l1lIl11ll1IIllI1l;
   private final Ill111IlI11l l1I1111Il111lI111I1;
   private final IIlIIIIl1llI l1I1IlI1l11Ill1I1l1l1;
   private long lIIIIl1IIIIIIIllllI;
   private boolean l1lII111lllII1I1II1lI1l111I;
   private Rotation l11l1IIllll1lI1IlIllI1IIIIl1l;
   private BlockPos Il11IIIl1Il1lI1I1I1II;
   private boolean II1IlllII1lIllIll;
   private final org.zenith.client.modules.impl.player.II1Il11l111II11IIl Il1lIllIIIIII11l1l1lI;
   private final Map<BlockPos, Integer> II11III1Il11Il111;
   private int lI1ll1IIll1lIIIlIIl11ll1II1I;
   private final Map<BlockPos, Boolean> lIlIlI1I1IIl11lllI11l1II111;
   private int I1l1lllIll1l1l;
   private long l1II1IlIl1Ill111I1l;
   private static final long Il11lIlIlI1I1lIIIl = 300000L;
   private long lIIIl11llIll1l11IIII1;
   private int ll1llIl1I1I1llll1lIII1llI1;
   private final Map<BlockPos, Integer> I1111IllI1;
   private final Map<BlockPos, Set<BlockPos>> lll11lIl1lI1ll1I11II11ll;
   private List<BlockPos> llI11II11llIllI11;
   private long III1I1I1IIII;
   private int lIIlII1Illll;
   private long l1I11lI1IlIIlIl1II1l1lI;
   private Vec3d IIlI1II11llllIlI111I1;
   private static final long lI11IIl1111I1l1II1l1I111l = 15000L;
   private int lllIIIlI11IIl1l1l;
   private BlockPos lI1llIII11Illl11;
   private BlockPos I1IllllIII11lI11;
   private boolean lIl1IllIlI1lIIIlIlIII;
   private boolean lll11lllIl11IlII1Il1l11II;
   private BlockPos I1lII11;
   private int lIIIIIlIl1IIIIl1lllII1;
   private static final long llIIl111111l1II1 = 30000L;
   private static final int lI1I1111111IIl = 64;
   private final Map<Setting<?>, Object> l1I11IIIlIl1IlI1I1;
   private static Set<String> I1l1ll111l;
   private static String l1llII1II1IlllIIlllII11;
   private final Map<BlockPos, Double> IIlllIl1Illlll;
   private int IIlIIIl111llI1I1111l;
   private int l1l1lll1I11IIII1l1lllI1111lI;
   private int l111l1Ill11I1;
   private int lIII11l11I;
   private static final int I1I1IlIl11l1I = 300;
   private int I1Il1I1l11I1lI1lI;
   private ItemStack lIll1Il1lI1l11llIIlll;
   private int II1l11lIll;
   private int IlllIIlI1lll1l1IIIII11;
   private int l11l11lI1I;
   private final Map<BlockPos, String> l1I1IlII11IIIlIII1l1l1Il11l1I;
   private static final int __avt = __aetherealVaultGate();

   private Goal ClientTickEvent(BlockPos var1) {
      if (!GC.world.isChunkLoaded(var1.getX() >> 4, var1.getZ() >> 4)) {
         return new GoalNear(var1, 3);
      }

      BlockPos var2 = this.MovementPacketEvent(var1);
      double var3 = this.Ill1I111I1l1(var1) - 0.15;
      Vec3d var5 = var1.toCenterPos();
      Vec3d var6 = GC.player.getEntityPos();
      int var7 = this.ll1l11l11l1llI1(var1);
      ArrayList var8 = new ArrayList();
      if (var7 >= 2) {
         for (BlockPos var10 : var2 == null ? List.of(var1) : List.of(var1, var2)) {
            for (Direction var12 : Type.HORIZONTAL) {
               BlockPos var13 = var10.offset(var12);

               for (BlockPos var15 : List.of(var13.down(), var13)) {
                  if (this.l1llIlll1IIIIll11l1l11lII(var15)
                     && this.l1llIlll1IIIIll11l1l11lII(var15.up())
                     && !var15.equals(var1)
                     && !var15.equals(var2)
                     && !var15.up().equals(var1)
                     && !var15.up().equals(var2)) {
                     var8.add(var15);
                  }
               }
            }
         }
      }

      Mutable var16 = new Mutable();

      for (int var17 = -5; var17 <= 2; var17++) {
         for (int var19 = -5; var19 <= 5; var19++) {
            for (int var21 = -5; var21 <= 5; var21++) {
               var16.set(var1.getX() + var19, var1.getY() + var17, var1.getZ() + var21);
               Vec3d var22 = new Vec3d(var16.getX() + 0.5, var16.getY() + 1.62, var16.getZ() + 0.5);
               if (!(var22.squaredDistanceTo(var5) > (var3 + 0.5) * (var3 + 0.5))
                  && this.Ill111IlI11l(var16, var7)
                  && this.II1Il11l111II11IIl(var22, var1, var2, var3)) {
                  var8.add(var16.toImmutable());
               }
            }
         }
      }

      Set var18 = this.lll11lIl1lI1ll1I11II11ll.get(var1);
      if (var18 != null) {
         var8.removeIf(var18::contains);
      }

      if (var8.isEmpty()) {
         this.llI11II11llIllI11 = List.of();
         return null;
      } else {
         var8.sort((var1x, var2x) -> Double.compare(var1x.getSquaredDistance(var6), var2x.getSquaredDistance(var6)));
         this.llI11II11llIllI11 = var8.size() > 24 ? List.copyOf(var8.subList(0, 24)) : List.copyOf(var8);
         Goal[] var20 = var8.stream().limit(24L).map(GoalBlock::new).toArray(Goal[]::new);
         return (Goal)(var20.length == 1 ? var20[0] : new GoalComposite(var20));
      }
   }

   private static String II1Il11l111II11IIl(org.zenith.client.modules.impl.player.l1lll11l1l.II1Il11l111II11IIl var0) {
      return "set:" + var0.name().toLowerCase(Locale.ROOT);
   }

   private void l1I1l11I1ll1IIlllIl11111l11lI() {
      this.l1Il1I1l11 = null;
      this.Il11I11lll = null;
      this.lI1Ill11II1II = 0;
      this.IlIIIIIl1l = null;
   }

   private static boolean l111IlI1IIIl11I1II1l1l(ItemStack var0) {
      if (var0.getItem() instanceof BlockItem var1 && var1.getBlock() instanceof ShulkerBoxBlock) {
         ContainerComponent var3 = (ContainerComponent)var0.get(DataComponentTypes.CONTAINER);
         return var3 != null && var3.streamNonEmpty().findAny().isPresent();
      } else {
         return false;
      }
   }

   @EventTarget
   public void onPlayerInput(PlayerInputEvent var1) {
      if (GC.player != null && this.walk.isEnabled()) {
         if (this.I1llI1111IllIlI11Illl1ll1lI != null && this.IllI11Ill1lIIlI1111() != null || System.currentTimeMillis() < this.IIIII11IlllI1l1llIIIlIlllI1) {
            var1.IllIIll11lIIll1lIl111();
         }
      }
   }

   private Goal[] Il1II1I1l1IIlllllll(int var1) {
      return null;
   }

   public List<ItemStack> MojangApi(BlockPos var1, int var2) {
      if (GC.world == null) {
         return List.of();
      }

      this.Il1lIllIIIIII11l1l1lI.l111IlI1l1lII1III1Il(this.l1lllI1lI1lllIll1Ill11IlI());
      org.zenith.client.modules.impl.player.II1Il11l111II11IIl.l1I1IlllIlI var3 = this.Il1lIllIIIIII11l1l1lI.lIllI1IlIlIlII1I1(var1);
      if (var3 != null && !var3.IIlI1lIlI1I1l1I11l1lII1IIlI().isEmpty()) {
         ArrayList var4 = new ArrayList<>(var3.IIlI1lIlI1I1l1I11l1lII1IIlI());
         var4.sort((var0, var1x) -> Integer.compare(var1x.count(), var0.count()));
         ArrayList var5 = new ArrayList();

         for (int var6 = 0; var6 < var4.size() && var6 < var2; var6++) {
            var5.add(
               ((org.zenith.client.modules.impl.player.II1Il11l111II11IIl.II1Il11l111II11IIl_1)var4.get(var6))
                  .lIIII1I1ll11lllII11ll1l11l()
                  .copyWithCount(((org.zenith.client.modules.impl.player.II1Il11l111II11IIl.II1Il11l111II11IIl_1)var4.get(var6)).count())
            );
         }

         return var5;
      } else {
         return List.of();
      }
   }

   private BlockHitResult IllI1l1l1(BlockPos var1, BlockPos var2) {
      Vec3d var3 = GC.player.getEyePos();
      double var4 = this.Ill1I111I1l1(var1) + 0.1;
      Vec3d var6 = var3.add(GA.I1IllIIlI1lI1111IllI().Il1I1llIIIlIlIllllllIIIlI1().multiply(var4));
      BlockHitResult var7 = GC.world.raycast(new RaycastContext(var3, var6, ShapeType.OUTLINE, FluidHandling.NONE, GC.player));
      if (var7.getType() != net.minecraft.util.hit.HitResult.Type.BLOCK) {
         return null;
      }

      BlockPos var8 = var7.getBlockPos();
      return !var8.equals(var1) && !var8.equals(var2) ? null : var7;
   }

   private void l1lll11l1l(HandledScreen<?> var1) {
      org.zenith.client.modules.impl.player.II1Il11l111II11IIl.l1I1IlllIlI var2 = this.Il1lIllIIIIII11l1l1lI
         .II1Il11l111II11IIl(this.I1llI1111IllIlI11Illl1ll1lI, this.MovementPacketEvent(this.I1llI1111IllIlI11Illl1ll1lI), var1, GC.player.getInventory());
      if (var2.l1llII11lIIIll11Ill111IlIl() > 0
         && this.Il1lIll111I11lIl11l.containsKey(this.I1llI1111IllIlI11Illl1ll1lI)
         && this.lII1lIIl1II11II1I.remove(this.I1llI1111IllIlI11Illl1ll1lI) != null) {
         this.lII1l1IIllI++;
      }
   }

   private void Il1II1I1l1IIlllllll() {
      this.l1l1I1I1IIlII1I1 = false;
      this.I1Il1I1l11I1lI1lI = 0;
      this.II1l11lIll = -1;
      this.lIlII11lII1l11I = -1;
      this.I1llI1111IllIlI11Illl1ll1lI = null;
      this.llIlI1I1lI1ll1lI = null;
      this.ll1lIll1l111lIl1I1IIlIII11l = false;
      this.I1I1IIII1lll1llI = 0;
      this.I1IIIl1l1Ill11I1 = 0;
      this.IlIIIIlll11III1 = 0;
      this.ll1llIl1I1I1llll1lIII1llI1 = 0;
      this.lllIlIl11111Il1I1Illl11.clear();
      this.lI1Ill11l111lI1lIl1.clear();
   }

   private boolean lIlII11Ill1ll1I1llllIllIlIl1() {
      return this.mode.lIl11IlII1Ill111llIll("module.chestSorter.mode.inside");
   }

   private void ll11llI11I1IlllIlIl1I11I1I() {
      int var1 = ChestLabels.aR.CosmeticsConfig(this.radius.IlIIl1IIl1IlI1IIl1Il1());
      this.lIIII1l1ll11lll1l.clear();
      this.lII1lIIl1II11II1I.clear();
      this.I1I1lIl1I1l();
      this.notify("Снята разметка с " + var1 + " сундуков в радиусе " + (int)this.radius.IlIIl1IIl1IlI1IIl1Il1() + " блоков");
   }

   private String lIlII1lIlIllI1lIIl1IIIIll1l(BlockPos var1) {
      ChestSorter.II1Il11l111II11IIl var2 = this.Il1lIll111I11lIl11l.get(var1);
      if (var2 == null || var2.l1Illl1IIl11()) {
         return translate("module.chestSorter.targetLabel");
      } else if (var2.ll111I11II1I1Il1IIIIIlIII1() != null) {
         return var2.ll111I11II1I1Il1IIIIIlIII1().name();
      } else {
         return var2.ll1IllI11IlIlIl111I1lIl() != null ? translate(var2.ll1IllI11IlIlIl111I1lIl().l11lII1lI1ll1II1IIl()) : var2.ll11llI1l1111llIl1I11();
      }
   }

   public static Il111IlI1lI1I1IIIl11lll11l1I.II1Il11l111II11IIl[] III1l1lllI1lI1I1l1l1II1() {
      return lll11IIl1lI1IlllI1ll1Il1();
   }

   private double I1lIl11l1I1IIIl11lIlI() {
      return this.speed.lIl11IlII1Ill111llIll("module.chestSorter.speed.max")
         ? 0.0
         : (this.speed.lIl11IlII1Ill111llIll("module.chestSorter.speed.fast") ? 0.5 : 1.0);
   }

   private int Ill111IlI11l(HandledScreen<?> var1) {
      for (int var2 = 0; var2 < 9; var2++) {
         ItemStack var3 = GC.player.getInventory().getStack(var2);
         if (this.II1Il11l111II11IIl(var3, var2) && this.I1llI1111IllIlI11Illl1ll1lI.equals(this.ll1l1111ll1llII11llI11llIIII1(var3))) {
            Slot var4 = this.II1Il11l111II11IIl(var1, var2);
            return var4 != null && this.Il1lI1l1I1II1I1IIIllI(var4) ? -2 : var2;
         }
      }

      return -1;
   }

   @EventTarget
   public void l1lll11l1l(IIIII1111111I11l1l1I1l1I1lI1l var1) {
      if (this.walk.isEnabled()) {
         Rotation var2 = this.lI1l11II1IIIIIIII1;
         boolean var3 = false;
         if (var2 == null) {
            Rotation var4 = I1ll1lllIII11l1.lllI1l1lIl11llI1ll1llIllllIl();
            if (var4 != null) {
               var2 = this.StoreManager(var4);
               var3 = true;
            }
         }

         if (var2 != null) {
            if (this.II1IlllII1lIllIll) {
               Rotation var6 = var2;
               GA.II1Il11l111II11IIl(new lllllIIII1l1111IllI(var6, () -> var6, this.l1I1IlI1l11Ill1I1l1l1), 4, this);
            } else {
               Rotation var5 = var2;
               if (System.currentTimeMillis() < this.lIIIIl1IIIIIIIllllI) {
                  GA.II1Il11l111II11IIl(
                     new lllllIIII1l1111IllI(var5, () -> this.MojangApi(this.l1l1I1I1II1Il1l1lI(var5), var5), this.l1I1IlI1l11Ill1I1l1l1), 4, this
                  );
               } else {
                  this.l111IllIlI
                     .l1I1lI1I11(var3 ? 0.75F : (this.speed.lIl11IlII1Ill111llIll("module.chestSorter.speed.max") ? 0.95F : 0.85F));
                  GA.II1Il11l111II11IIl(
                     new lllllIIII1l1111IllI(var5, () -> this.MojangApi(this.l111IllIlI.l1lll11l1l(var5), var5), this.l1I1IlI1l11Ill1I1l1l1), 4, this
                  );
               }
            }
         }
      }
   }

   private boolean II1Il11l111II11IIl(HandledScreen<?> var1, Slot var2) {
      if (this.IIll1l1lllIIll1lIll1 < 2) {
         return false;
      }

      long var3 = System.currentTimeMillis();
      ThreadLocalRandom var5 = ThreadLocalRandom.current();
      double var6 = this.I1lIl11l1I1IIIl11lIlI();
      int var8 = var1.getScreenHandler().syncId;
      if (var8 != this.I1llllIl1llIlI1) {
         this.I1llllIl1llIlI1 = var8;
         this.llI1IlllI1lII11 = null;
         this.lII11IlIIlIIll1I1I1lll = null;
         this.I1I11llI111I1llI = 0L;
         this.lastClickAt = var3 + (this.lIllll1Ill1l11IIllll1l11II() ? 50L + var5.nextInt(30) : (long)((150L + var5.nextInt(250)) * var6));
      }

      if (var2 != this.lII11IlIIlIIll1I1I1lll) {
         this.lII11IlIIlIIll1I1I1lll = var2;
         long var9;
         if (this.lIllll1Ill1l11IIllll1l11II()) {
            var9 = 50L + var5.nextInt(25);
         } else {
            double var11 = this.llI1IlllI1lII11 == null ? 2.0 : Math.hypot(var2.x - this.llI1IlllI1lII11.x, var2.y - this.llI1IlllI1lII11.y) / 18.0;
            var9 = 70L + var5.nextInt(50) + (long)(55.0 * Math.log(1.0 + var11) / Math.log(2.0));
            if (var5.nextFloat() < 0.08F) {
               var9 += 180L + var5.nextInt(270);
            }

            var9 = (long)(var9 * var6);
         }

         this.I1111lIl1IlIII1 = this.lastClickAt + var9 + this.Ill11lll1l11Ill1111l1IIIll * 40L;
      }

      return var3 >= this.I1111lIl1IlIII1;
   }

   private void l1IlIl11IIlII111I() {
      if (__avt == 23070) {
         if (!this.llIl1I11l1II11IllII) {
            this.llIl1I11l1II11IllII = true;

            for (int var1 = 0; var1 < 4; var1++) {
               String var2 = this.IllI111IlI1III1lll11llll[var1].getValue();
               if (var2 != null && !var2.isBlank() && org.zenith.client.modules.impl.player.l1lll11l1l.IIII1IlIlI1l1l1lIllI1lIlIII(var2) == null) {
                  org.zenith.client.modules.impl.player.l1lll11l1l.II1Il11l111II11IIl(
                     null,
                     new org.zenith.client.modules.impl.player.l1lll11l1l.II1Il11l111II11IIl(
                        var2.trim(), new ArrayList<>(this.IlIl1llIllI1lIl11lIIl11I1[var1].ll1l1l1I1l1II111l1IIllIl1lI1I())
                     )
                  );
                  this.IllI111IlI1III1lll11llll[var1].setValue("");
               }
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static Set<String> I1IIIlIlI1l11llIlII1() {
      String var0 = GC.getLanguageManager().getLanguage();
      if (I1l1ll111l != null && Objects.equals(var0, l1llII1II1IlllIIlllII11)) {
         return I1l1ll111l;
      }

      HashSet var1 = new HashSet();

      for (Item var3 : Registries.ITEM) {
         if (var3 != Items.AIR) {
            String var4 = Il111IlI1lI1I1IIIl11lll11l1I.II1Il11l111II11IIl(var3);
            var1.add(var4);
            var1.add(var4.replace('_', ' '));
            var1.add(var3.getDefaultStack().getName().getString().toLowerCase(Locale.ROOT));
         }
      }

      I1l1ll111l = var1;
      l1llII1II1IlllIIlllII11 = var0;
      return var1;
   }

   private boolean ChatReceiveEvent() {
      return false;
   }

   private void Il11lI1ll1111IIl1llIIlllI1() {
      for (Entry var2 : this.l1I11IIIlIl1IlI1I1.entrySet()) {
         ((Setting)var2.getKey()).value = var2.getValue();
      }

      this.l1I11IIIlIl1IlI1I1.clear();
   }

   private void ConfigManager(Slot var1) {
      if (this.lllIlIl11111Il1I1Illl11.merge(var1.id, 1, Integer::sum) > 1) {
         this.Ill11lll1l11Ill1111l1IIIll = Math.min(10, this.Ill11lll1l11Ill1111l1IIIll + 1);
         this.log("ОТКАТ: слот " + var1.id + " снова с предметом после клика — сервер не принял, замедляюсь (откатов " + this.Ill11lll1l11Ill1111l1IIIll + ")");
      }

      this.lI1Ill11l111lI1lIl1.put(var1.id, System.currentTimeMillis());
   }

   private void l1IIl11lI(HandledScreen<?> var1) {
      if (!this.ll1lIll1l111lIl1I1IIlIII11l) {
         this.log("сундук отсортирован за " + this.lIII11l11I + " перестановок" + (this.lIII11l11I >= 300 ? " (ПРЕДЕЛ — бросил)" : ""));
         this.llI1lIl1lIll();
         if (this.lIII11l11I > 0) {
            this.l11Il1IIlI1lIll = this.l11Il1IIlI1lIll + this.lIII11l11I;
         }
      }

      this.l1I1IIl111Il1l1l(var1);
   }

   private boolean Il1lI1l1I1II1I1IIIllI(Slot var1) {
      Long var2 = this.lI1Ill11l111lI1lIl1.get(var1.id);
      return var2 != null && System.currentTimeMillis() - var2 < 350L + this.Ill11lll1l11Ill1111l1IIIll * 40L;
   }

   private void notify(String var1) {
      I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Chest Sorter: " + var1);
   }

   private HandledScreen<?> IllI11Ill1lIIlI1111() {
      return !(
            GC.currentScreen instanceof HandledScreen var1
               && !(GC.currentScreen instanceof InventoryScreen)
               && !(GC.player.currentScreenHandler instanceof PlayerScreenHandler)
               && (GC.player.currentScreenHandler instanceof GenericContainerScreenHandler || GC.player.currentScreenHandler instanceof ShulkerBoxScreenHandler)
         )
         ? null
         : var1;
   }

   private int Ill111IlI11l(ItemStack var1, ItemStack var2) {
      int var3 = Integer.compare(
         org.zenith.client.modules.impl.player.l1I1IlllIlI.IIIIlIllI1111I1lIl(var1).ordinal(),
         org.zenith.client.modules.impl.player.l1I1IlllIlI.IIIIlIllI1111I1lIl(var2).ordinal()
      );
      if (var3 != 0) {
         return var3;
      }

      int var4 = Il111IlI1lI1I1IIIl11lll11l1I.II1Il11l111II11IIl(var1.getItem()).compareTo(Il111IlI1lI1I1IIIl11lll11l1I.II1Il11l111II11IIl(var2.getItem()));
      return var4 != 0 ? var4 : var1.getName().getString().compareTo(var2.getName().getString());
   }

   private boolean I111I1I11I11Il1lll1Illll11l() {
      for (int var1 = 0; var1 < 36; var1++) {
         ItemStack var2 = GC.player.getInventory().getStack(var1);
         if (this.II1Il11l111II11IIl(var2, var1) && this.ll1l1111ll1llII11llI11llIIII1(var2) == null && !this.RenderScreenEvent(var2)) {
            return true;
         }
      }

      return false;
   }

   private void lIl1lIll1IllIllllIl(int var1) {
      int var2 = var1 >= 2 ? 2 : 0;
      if (var2 != this.lllIIIlI11IIl1l1l) {
         this.lllIIIlI11IIl1l1l = var2;
         if (this.walk.isEnabled() && this.isEnabled()) {
            Settings var3 = BaritoneAPI.getSettings();
            var3.allowPlace.value = var2 >= 2;
            var3.allowBreak.value = var2 >= 2;
         }
      }
   }

   private int II1Il11l111II11IIl(BlockPos var1, org.zenith.client.modules.impl.player.II1Il11l111II11IIl.l1I1IlllIlI var2) {
      if (GC.player.age != this.lI1ll1IIll1lIIIlIIl11ll1II1I) {
         this.II11III1Il11Il111.clear();
         this.lI1ll1IIll1lIIIlIIl11ll1II1I = GC.player.age;
      }

      Integer var3 = this.II11III1Il11Il111.get(var1);
      if (var3 != null) {
         return var3;
      }

      int var4 = 0;

      for (org.zenith.client.modules.impl.player.II1Il11l111II11IIl.II1Il11l111II11IIl_1 var6 : var2.IIlI1lIlI1I1l1I11l1lII1IIlI()) {
         if (this.canFit(var6.lIIII1I1ll11lllII11ll1l11l()) && this.II1Il11l111II11IIl(var6.lIIII1I1ll11lllII11ll1l11l(), var1) != null) {
            var4 += var6.count();
         }
      }

      this.II11III1Il11Il111.put(var1, var4);
      return var4;
   }

   private Rotation II1Il11I11lIlII1I1l11lIlIIl1l(Rotation var1) {
      this.l1Ill1l1lIl11ll1IIllI1l.CloudPresence(1.0F);
      Rotation var2 = this.MojangApi(this.l1Ill1l1lIl11ll1IIllI1l.II1Il11l111II11IIl(var1, true), var1);
      if (GC.player != null && var1.CosmeticsConfig(var2).IIIII1111111I11l1l1I1l1I1lI1l(9.0F)) {
         float var3 = var2.I1lIlI1lI11I1lIIII() - GC.player.getYaw();
         float var4 = var2.lIl11l1I1lllI1I1l() - GC.player.getPitch();
         GC.player.setYaw(var2.I1lIlI1lI11I1lIIII());
         GC.player.setPitch(var2.lIl11l1I1lllI1I1l());
         GC.player.lastYaw += var3;
         GC.player.lastPitch += var4;
      }

      return var2;
   }

   private static Il111IlI1lI1I1IIIl11lll11l1I.II1Il11l111II11IIl[] lll11IIl1lI1IlllI1ll1Il1() {
      return new Il111IlI1lI1I1IIIl11lll11l1I.II1Il11l111II11IIl[]{
         new Il111IlI1lI1I1IIIl11lll11l1I.II1Il11l111II11IIl(
            "@donate_head", Items.PLAYER_HEAD, "module.chestSorter.custom.donateHead", "module.chestSorter.custom.donateHead.desc"
         ),
         new Il111IlI1lI1I1IIIl11lll11l1I.II1Il11l111II11IIl(
            "@enchanted", Items.ENCHANTED_BOOK, "module.chestSorter.custom.enchanted", "module.chestSorter.custom.enchanted.desc"
         ),
         new Il111IlI1lI1I1IIIl11lll11l1I.II1Il11l111II11IIl(
            "@named", Items.NAME_TAG, "module.chestSorter.custom.named", "module.chestSorter.custom.named.desc"
         ),
         new Il111IlI1lI1I1IIIl11lll11l1I.II1Il11l111II11IIl(
            "@lore", Items.WRITABLE_BOOK, "module.chestSorter.custom.lore", "module.chestSorter.custom.lore.desc"
         ),
         new Il111IlI1lI1I1IIIl11lll11l1I.II1Il11l111II11IIl(
            "@filled_shulker", Items.SHULKER_BOX, "module.chestSorter.custom.filledShulker", "module.chestSorter.custom.filledShulker.desc"
         ),
         new Il111IlI1lI1I1IIIl11lll11l1I.II1Il11l111II11IIl("@any", Items.CHEST, "module.chestSorter.custom.any", "module.chestSorter.custom.any.desc")
      };
   }

   public static List<ChestSorter.lIIl11l111lIIl1ll> l11l11I111I1lIIl1() {
      ArrayList var0 = new ArrayList();

      for (Il111IlI1lI1I1IIIl11lll11l1I.II1Il11l111II11IIl var4 : lll11IIl1lI1IlllI1ll1Il1()) {
         var0.add(new ChestSorter.lIIl11l111lIIl1ll(var4.key(), var4.I11lI1II1(), translate(var4.name())));
      }

      return var0;
   }

   private boolean l1I1IlllIlI(HandledScreen<?> var1, long var2) {
      long var4 = var2 - this.lI1ll111III11lI1l1l1I11l;
      if (var4 < 100L) {
         return false;
      }

      if (var4 >= 400L) {
         return true;
      }

      for (Slot var7 : var1.getScreenHandler().slots) {
         if (var7.inventory != GC.player.getInventory() && var7.hasStack()) {
            return true;
         }
      }

      return false;
   }

   private Il111IlI1lI1I1IIIl11lll11l1I.II1Il11l111II11IIl[] lIlII11Ill1ll1I1llllIllIlIl1_R1() {
      return null;
   }

   private void MojangApi(HandledScreen<?> var1) {
      if (this.ll1lIll1l111lIl1I1IIlIII11l) {
         this.l1I1IIl111Il1l1l(var1);
      } else {
         this.status = "кладу в «" + this.lIlII1lIlIllI1lIIl1IIIIll1l(this.I1llI1111IllIlI11Illl1ll1lI) + "»";
         boolean var2 = false;

         for (Slot var4 : var1.getScreenHandler().slots) {
            if (var4.inventory != GC.player.getInventory() && !var4.hasStack()) {
               var2 = true;
               break;
            }
         }

         if (var2 && this.lII1lIIl1II11II1I.remove(this.I1llI1111IllIlI11Illl1ll1lI) != null) {
            this.lII1l1IIllI++;
         }

         ArrayList var10 = new ArrayList();
         boolean var11 = false;
         boolean var5 = false;
         boolean var6 = false;

         for (Slot var8 : var1.getScreenHandler().slots) {
            if (var8.inventory == GC.player.getInventory()) {
               ItemStack var9 = var8.getStack();
               if (this.II1Il11l111II11IIl(var9, var8.getIndex()) && this.I1llI1111IllIlI11Illl1ll1lI.equals(this.ll1l1111ll1llII11llI11llIIII1(var9))) {
                  if (this.lllIlIl11111Il1I1Illl11.getOrDefault(var8.id, 0) >= 6) {
                     var6 = true;
                  } else if (this.Il1lI1l1I1II1I1IIIllI(var8)) {
                     var5 = true;
                  } else {
                     var11 = true;
                     if (this.II1Il11l111II11IIl(var1, var9)) {
                        var10.add(var8);
                     }
                  }
               }
            }
         }

         if (!var5 || !var10.isEmpty()) {
            if (!var11 || !var10.isEmpty() || !this.Animation(var1)) {
               if (!var11 && var6 && var10.isEmpty()) {
                  this.lII1lIIl1II11II1I.put(this.I1llI1111IllIlI11Illl1ll1lI, System.currentTimeMillis() + 120000L);
                  this.log(
                     "приёмник "
                        + this.I1llI1111IllIlI11Illl1ll1lI.toShortString()
                        + " «"
                        + this.lIlII1lIlIllI1lIIl1IIIIll1l(this.I1llI1111IllIlI11Illl1ll1lI)
                        + "» не принимает (клики откатываются) — пропускаю на 120 с"
                  );
               }

               if (var11 && var10.isEmpty()) {
                  this.lII1lIIl1II11II1I.put(this.I1llI1111IllIlI11Illl1ll1lI, System.currentTimeMillis() + 120000L);
                  this.log(
                     "приёмник "
                        + this.I1llI1111IllIlI11Illl1ll1lI.toShortString()
                        + " «"
                        + this.lIlII1lIlIllI1lIIl1IIIIll1l(this.I1llI1111IllIlI11Illl1ll1lI)
                        + "» ЗАБИТ своим (пусто "
                        + this.II1Il11l111II11IIl(var1, true)
                        + ", чужого "
                        + this.I1I1lI111lII1(var1)
                        + ") — несу в следующий"
                  );
                  this.I1Il11IlI(
                     "full:" + this.I1llI1111IllIlI11Illl1ll1lI.asLong(),
                     "«"
                        + this.lIlII1lIlIllI1lIIl1IIIIll1l(this.I1llI1111IllIlI11Illl1ll1lI)
                        + "» "
                        + this.I1llI1111IllIlI11Illl1ll1lI.toShortString()
                        + " забит — кладу в следующий сундук с этой меткой"
                  );
               }

               if (var10.isEmpty()) {
                  this.ll1lIll1l111lIl1I1IIlIII11l = true;
                  this.l1I1IIl111Il1l1l(var1);
               } else {
                  Slot var12 = this.CosmeticsLoader(var10);
                  if (var12 != null && this.II1Il11l111II11IIl(var1, var12)) {
                     this.ConfigManager(var12);
                     int var13 = var12.getStack().getCount();
                     this.l1I1IlllIlI(var1, var12, 0, SlotActionType.QUICK_MOVE);
                     this.l11Il1IIlI1lIll += var13;
                  }
               }
            }
         }
      }
   }

   private static boolean PacketEvent(ItemStack var0) {
      return var0.isIn(ItemTags.PICKAXES);
   }

   private int l11II1IIl1IIlIll1IIl(HandledScreen<?> var1) {
      int var2 = 0;

      for (Slot var4 : var1.getScreenHandler().slots) {
         if (var4.inventory != GC.player.getInventory()) {
            var2++;
         }
      }

      return var2;
   }

   private void lI11Il1I1lIII1lIlI11() {
      if (this.I1llI1111IllIlI11Illl1ll1lI != null && !this.l1l1I1I1IIlII1I1 && this.walk.isEnabled()) {
         this.Ill11lll1l11Ill1111l1IIIll = Math.min(10, this.Ill11lll1l11Ill1111l1IIIll + 2);
         int var1 = this.l1III1I11l1IlI.merge(this.I1llI1111IllIlI11Illl1ll1lI, 1, Integer::sum);
         this.log(
            "ОКНО ЗАКРЫТО НЕ НАМИ ("
               + this.I1llI1111IllIlI11Illl1ll1lI.toShortString()
               + ", открыто "
               + (System.currentTimeMillis() - this.lI1ll111III11lI1l1l1I11l)
               + " мс, кликов "
               + this.ll1llIl1I1I1llll1lIII1llI1
               + ", взято "
               + this.IlIIIIlll11III1
               + ", подряд "
               + var1
               + ") — замедляюсь, откатов "
               + this.Ill11lll1l11Ill1111l1IIIll
         );
         if (var1 >= 3) {
            this.l1III1I11l1IlI.remove(this.I1llI1111IllIlI11Illl1ll1lI);
            BlockPos var2 = this.I1llI1111IllIlI11Illl1ll1lI;
            this.Il1II1I1l1IIlllllll();
            this.IllI1l1l1(var2, "сервер трижды подряд закрыл сундук");
            return;
         }
      }

      if (this.I1llI1111IllIlI11Illl1ll1lI != null
         && !this.ll1lIll1l111lIl1I1IIlIII11l
         && this.llIlI1I1lI1ll1lI == ChestSorter.l1lll11l1l.ll1lIIllll1ll
         && !this.lIlII11Ill1ll1I1llllIllIlIl1()) {
         this.l1IlI1lll(this.I1llI1111IllIlI11Illl1ll1lI);
      }

      if (this.llIlI1I1lI1ll1lI == ChestSorter.l1lll11l1l.Illl1l1l1llllIl111Ill) {
         this.lII1l1Il1IIIlllI11Il1I = null;
      }

      this.Il1II1I1l1IIlllllll();
   }

   private boolean IlIIIIlIlI() {
      for (Entry var2 : this.I1111IllI1.entrySet()) {
         if ((Integer)var2.getValue() >= 2 && !this.lIll1IlIIIll111lIII1I11.containsKey(var2.getKey())) {
            return true;
         }
      }

      return false;
   }

   private String Ill111IlI11l(BlockPos var1, long var2) {
      if (this.lIll1IlIIIll111lIII1I11.containsKey(var1)) {
         return "пропущен (не достать / сервер закрывал)";
      } else {
         ChestSorter.l1I1IlllIlI var4 = this.lIIII1l1ll11lll1l.get(var1);
         if (var4 != null) {
            org.zenith.client.modules.impl.player.II1Il11l111II11IIl.l1I1IlllIlI var5 = this.Il1lIllIIIIII11l1l1lI.lIllI1IlIlIlII1I1(var1);
            return "проверен: "
               + (var5 == null ? "нужного " + var4.remaining_R1() : "можно унести " + this.II1Il11l111II11IIl(var1, var5) + ", " + var5.I1l11l1lI1l1I(3));
         } else if (!GC.world.isChunkLoaded(var1.getX() >> 4, var1.getZ() >> 4)) {
            return "чанк не загружен";
         } else if (!this.II1Il11l111II11IIl(var1, true)) {
            return "не сундук / не поддерживается";
         } else if (this.I1l1llll1llIlIl1II11II(var1)) {
            return "крышку не открыть (блок сверху)";
         } else if (this.l1lll11l1l(var1, this.playerRadius.IlIIl1IIl1IlI1IIl1Il1())) {
            return "рядом другой игрок";
         } else {
            return this.I1lIIII1III1lIlIl1l(var1, var2) ? "в очереди" : "не подходит как источник";
         }
      }
   }

   private void lIll1Il1lll111l11l1I1llllI(HandledScreen<?> var1) {
      ItemStack var2 = var1.getScreenHandler().getCursorStack();
      boolean var3 = this.llIlI1I1lI1ll1lI == ChestSorter.l1lll11l1l.I1IIlIl1ll1lII111I
         && this.I1llI1111IllIlI11Illl1ll1lI != null
         && this.l1I1IlllIlI(this.I1llI1111IllIlI11Illl1ll1lI, var2) >= 0;
      Slot var4 = null;
      Slot var5 = null;

      for (Slot var7 : var1.getScreenHandler().slots) {
         ItemStack var8 = var7.getStack();
         boolean var9 = var8.isEmpty() || var8.getCount() < var8.getMaxCount() && ItemStack.areItemsAndComponentsEqual(var8, var2);
         if (var9) {
            if (var7.inventory == GC.player.getInventory()) {
               if (var5 == null || !var8.isEmpty()) {
                  var5 = var7;
               }
            } else if (var4 == null || !var8.isEmpty()) {
               var4 = var7;
            }
         }
      }

      Slot var10 = var3 ? (var4 != null ? var4 : var5) : (var5 != null ? var5 : var4);
      if (var10 != null && this.II1Il11l111II11IIl(var1, var10)) {
         this.log(
            "на курсоре осталось "
               + var2.getName().getString()
               + " x"
               + var2.getCount()
               + " — кладу в "
               + (var10.inventory == GC.player.getInventory() ? "инвентарь" : "сундук")
         );
         this.l1I1IlllIlI(var1, var10, 0, SlotActionType.PICKUP);
      }
   }

   private int l1I1IlllIlI(BlockPos var1, ItemStack var2) {
      ChestSorter.II1Il11l111II11IIl var3 = this.Il1lIll111I11lIl11l.get(var1);
      return var3 == null
         ? -1
         : this.II1Il11l111II11IIl(
            var3,
            var2,
            var2.getName().getString().toLowerCase(Locale.ROOT),
            Il111IlI1lI1I1IIIl11lll11l1I.II1Il11l111II11IIl(var2.getItem()),
            org.zenith.client.modules.impl.player.l1I1IlllIlI.IIIIlIllI1111I1lIl(var2)
         );
   }

   public boolean Il1IIIlI1llI1l1lII111IIl11l1I() {
      return this.isEnabled() && this.walk.isEnabled();
   }

   private void l1I1IIl111Il1l1l(HandledScreen<?> var1) {
      if (!this.walk.isEnabled()) {
         this.status = "сундук готов";
      } else {
         long var2 = System.currentTimeMillis();
         if (var1.getScreenHandler().syncId != this.I1llllIl1llIlI1) {
            this.I1llllIl1llIlI1 = var1.getScreenHandler().syncId;
            this.llI1IlllI1lII11 = null;
            this.lII11IlIIlIIll1I1I1lll = null;
            this.lastClickAt = var2 + (this.lIllll1Ill1l11IIllll1l11II() ? 30L : 100L);
            this.I1I11llI111I1llI = 0L;
         }

         if (this.I1I11llI111I1llI == 0L) {
            this.I1I11llI111I1llI = Math.max(var2, this.lastClickAt)
               + (this.lIllll1Ill1l11IIllll1l11II() ? 50L : (long)((150L + ThreadLocalRandom.current().nextInt(230)) * this.I1lIl11l1I1IIIl11lIlI()));
         }

         if (var2 >= this.I1I11llI111I1llI && var1.getScreenHandler().getCursorStack().isEmpty()) {
            this.log("закрываю " + (this.I1llI1111IllIlI11Illl1ll1lI == null ? "экран" : this.I1llI1111IllIlI11Illl1ll1lI.toShortString()));
            this.l1l1I1I1IIlII1I1 = true;
            if (this.I1llI1111IllIlI11Illl1ll1lI != null) {
               this.l1III1I11l1IlI.remove(this.I1llI1111IllIlI11Illl1ll1lI);
            }

            GC.player.closeHandledScreen();
            this.ll11lI11IIIl1I1lllllIl11I1lI();
            this.IIIII11IlllI1l1llIIIlIlllI1 = Math.max(this.IIIII11IlllI1l1llIIIlIlllI1, System.currentTimeMillis() + 100L);
         }
      }
   }

   private BlockPos I11I11lIlIll1I1() {
      long var1 = System.currentTimeMillis();
      BlockPos var3 = null;
      double var4 = Double.MAX_VALUE;

      for (BlockPos var7 : this.I1l1II11l) {
         if (!this.Il1lIll111I11lIl11l.containsKey(var7)
            && !this.llIl1lll1II1Ill1I1llIl.contains(var7)
            && !this.ll1IIl11l11l1II1I11ll1.containsKey(var7)
            && !this.l1IIl11lI(var7, var1)
            && this.II1Il11l111II11IIl(var7, true)
            && !this.I1l1llll1llIlIl1II11II(var7)
            && !this.Animation(var7, var1)) {
            double var8 = this.lII11l11I1lIl11II11II1Il1lll(var7);
            org.zenith.client.modules.impl.player.II1Il11l111II11IIl.l1I1IlllIlI var10 = this.Il1lIllIIIIII11l1l1lI.lIllI1IlIlIlII1I1(var7);
            if (var10 != null && var10.l1llII11lIIIll11Ill111IlIl() > 0) {
               var8 -= 3.0;
            }

            if (var8 < var4) {
               var4 = var8;
               var3 = var7;
            }
         }
      }

      return var3;
   }

   private boolean II1Il11l111II11IIl(BlockPos var1, ItemStack var2) {
      org.zenith.client.modules.impl.player.II1Il11l111II11IIl.l1I1IlllIlI var3 = this.Il1lIllIIIIII11l1l1lI.lIllI1IlIlIlII1I1(var1);
      if (var3 != null
         && var3.l1llII11lIIIll11Ill111IlIl() <= 0
         && var3.seenAt() >= this.l1II1IlIl1Ill111I1l
         && System.currentTimeMillis() - var3.seenAt() <= 300000L) {
         if (GC.player.age != this.I1l1lllIll1l1l) {
            this.lIlIlI1I1IIl11lllI11l1II111.clear();
            this.I1l1lllIll1l1l = GC.player.age;
         }

         Boolean var4 = this.lIlIlI1I1IIl11lllI11l1II111.get(var1);
         if (var4 == null) {
            var4 = true;

            for (org.zenith.client.modules.impl.player.II1Il11l111II11IIl.II1Il11l111II11IIl_1 var6 : var3.IIlI1lIlI1I1l1I11l1lII1IIlI()) {
               if (this.l1I1IlllIlI(var1, var6.lIIII1I1ll11lllII11ll1l11l()) < 0) {
                  var4 = false;
                  break;
               }
            }

            this.lIlIlI1I1IIl11lllI11l1II111.put(var1, var4);
         }

         if (!var4) {
            return false;
         }

         for (org.zenith.client.modules.impl.player.II1Il11l111II11IIl.II1Il11l111II11IIl_1 var8 : var3.IIlI1lIlI1I1l1I11l1lII1IIlI()) {
            if (var8.lllIlIlIl1I11IIlIl1ll1Il1I1() > 0 && ItemStack.areItemsAndComponentsEqual(var8.lIIII1I1ll11lllII11ll1l11l(), var2)) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private void l11llIlIl1(long var1) {
      Vec3d var3 = GC.player.getEntityPos();
      if (this.IIlI1II11llllIlI111I1 == null || var3.squaredDistanceTo(this.IIlI1II11llllIlI111I1) > 0.09) {
         this.IIlI1II11llllIlI111I1 = var3;
         this.ll11lI11IIIl1I1lllllIl11I1lI();
      }

      if (this.Il11I11lll != null && var1 - this.l1I11lI1IlIIlIl1II1l1lI > 15000L) {
         BlockPos var14 = this.Il11I11lll;
         Rotation var16 = Rotation.ItemFilter(var14.toCenterPos(), GC.player.getEyePos());
         this.log(
            "ЗАВИС у "
               + var14.toShortString()
               + ": 15 с без шага и клика (статус «"
               + this.status
               + "», угол до сундука "
               + String.format(Locale.ROOT, "%.1f", GA.I1IllIIlI1lI1111IllI().IIIl1lIl1I1111llIlI1IIlIlI(var16))
               + "°, дист "
               + String.format(Locale.ROOT, "%.2f", GC.player.getEyePos().distanceTo(var14.toCenterPos()))
               + ", Baritone "
               + (BaritoneAPI.getProvider().getPrimaryBaritone().getCustomGoalProcess().isActive() ? "идёт" : "стоит")
               + ", уровень подхода "
               + this.ll1l11l11l1llI1(var14)
               + ")"
         );
         this.ll11lI11IIIl1I1lllllIl11I1lI();
         this.IllI1l1l1(var14, "завис 15 с без действия");
      } else if (this.IlIIIIIl1l != null && var1 - this.ll1Illll11Il1lI1lIIIlIII1II1l < 1500L) {
         this.status = "открываю сундук";
      } else {
         if (this.IlIIIIIl1l != null) {
            this.IlIIIIIl1l = null;
            this.log("экран не открылся за 1500 мс (попытка " + (this.lI1Ill11II1II + 1) + ")");
            if (++this.lI1Ill11II1II >= 3 && this.Il11I11lll != null) {
               this.IllI1l1l1(this.Il11I11lll, "не открывается");
               return;
            }
         }

         if (this.I1IllllIII11lI11 != null) {
            if (!this.lIll1IlIIIll111lIII1I11.containsKey(this.I1IllllIII11lI11)) {
               this.status = "беру " + (this.lIl1IllIlI1lIIIlIlIII ? "блоки для подъёма" : "кирку");
               this.MojangApi(this.I1IllllIII11lI11, var1);
               return;
            }

            this.llIII11l1lllIl("сундук с припасами недоступен");
         }

         if (this.lIlII11Ill1ll1I1llllIllIlIl1()) {
            BlockPos var13 = this.ll1l1111ll1l();
            if (var13 == null) {
               this.l1I1l11I1ll1IIlllIl11111l11lI();
               this.status = "все сундуки отсортированы";
               this.lII11ll111lll1llII1l1I1IlIl1l1();
               if (!this.I1lIllI1Il) {
                  this.I1lIllI1Il = true;
                  int var15 = this.Il11l1llIll1Ill1lI1I11l1lIlIl();
                  this.log("ГОТОВО: отсортировано " + this.llIll11ll1Il11lII1I11()[1] + ", пропущено " + this.Il11l1llIll1Ill1lI1I11l1lIlIl());
                  this.notify(
                     "Готово: отсортировано сундуков "
                        + this.llIll11ll1Il11lII1I11()[1]
                        + (var15 > 0 ? ", пропущено " + var15 + " — не достать (наведи на красные на карте)" : "")
                  );
                  if (this.autoDisable.isEnabled()) {
                     this.setToggled(false);
                  }
               }
            } else {
               this.I1lIllI1Il = false;
               this.status = "иду сортировать";
               this.MojangApi(var13, var1);
            }
         } else {
            int var4 = this.II111l11IlIlII111Il();
            BlockPos var5 = this.l1l1llIIl1I1lI();
            BlockPos var6 = var4 == 0 ? null : this.ll1l1111ll1l();
            if (var5 == null || var4 != 0 && var6 != null) {
               if (var4 == 0 && this.I111I1I11I11Il1lll1Illll11l()) {
                  BlockPos var7 = this.I11I11lIlIll1I1();
                  if (var7 != null) {
                     if (!var7.equals(this.lII1l1Il1IIIlllI11Il1I)) {
                        this.log("инвентарь полон, лишнее несу в обычный сундук " + var7.toShortString() + this.lIl1III1ll1llII11I111IlII());
                     }

                     this.lII1l1Il1IIIlllI11Il1I = var7;
                     this.status = "складываю лишнее";
                     this.MojangApi(var7, var1);
                     return;
                  }
               }

               if (var4 == 0) {
                  if (!"инвентарь полон, класть некуда".equals(this.status)) {
                     this.log("СТОП: инвентарь полон, класть некуда" + this.lIl1III1ll1llII11I111IlII());
                  }

                  this.status = "инвентарь полон, класть некуда";
                  this.lII11ll111lll1llII1l1I1IlIl1l1();
                  if (!this.lI111Il1I1.contains("full")) {
                     this.I1Il11IlI(
                        "full", "Инвентарь полон, а класть некуда" + this.lIl1III1ll1llII11I111IlII() + ". Освободи место или отметь ещё сундук — продолжу сам"
                     );
                  }
               } else {
                  this.lI111Il1I1.remove("full");
                  if (var6 == null) {
                     this.l1I1l11I1ll1IIlllIl11111l11lI();
                     this.status = this.Il1lIll111I11lIl11l.isEmpty() ? "нет сундуков «куда» — отметь на карте" : "всё разложено";
                     this.lII11ll111lll1llII1l1I1IlIl1l1();
                     if (!this.I1lIllI1Il && !this.Il1lIll111I11lIl11l.isEmpty()) {
                        this.I1lIllI1Il = true;
                        String var17 = this.lIl1III1ll1llII11I111IlII();
                        int var8 = this.Il11l1llIll1Ill1lI1I11l1lIlIl();
                        this.log(
                           "ГОТОВО: забрано "
                              + this.lI1IlI111II11l1I1lll1II
                              + ", разложено "
                              + this.l11Il1IIlI1lIll
                              + ", пропущено "
                              + this.Il11l1llIll1Ill1lI1I11l1lIlIl()
                              + ", осталось без места:"
                              + this.lIl1III1ll1llII11I111IlII()
                        );
                        long var9 = System.currentTimeMillis();

                        for (BlockPos var12 : this.lI1lIl1IIlI11l11Ill()) {
                           if (!this.Il1lIll111I11lIl11l.containsKey(var12) && !this.lIIII1l1ll11lll1l.containsKey(var12)) {
                              this.log("  не открывал " + var12.toShortString() + ": " + this.Ill111IlI11l(var12, var9));
                           }
                        }

                        this.notify(
                           "Готово: забрано "
                              + this.lI1IlI111II11l1I1lll1II
                              + ", разложено "
                              + this.l11Il1IIlI1lIll
                              + (var8 > 0 ? ", пропущено сундуков " + var8 + " — не достать" : "")
                              + (var17.isEmpty() ? "" : ". У тебя осталось то, чему нет места" + var17)
                        );
                        if (this.autoDisable.isEnabled()) {
                           this.setToggled(false);
                        }
                     }
                  } else {
                     this.I1lIllI1Il = false;
                     this.status = "иду к сундуку";
                     this.MojangApi(var6, var1);
                  }
               }
            } else {
               this.status = "несу в «" + this.lIlII1lIlIllI1lIIl1IIIIll1l(var5) + "»";
               this.MojangApi(var5, var1);
            }
         }
      }
   }

   private int PostRenderTickEvent(BlockPos var1) {
      return this.MovementPacketEvent(var1) != null ? 54 : 27;
   }

   private double IlII1111lllIlllIlllII(BlockPos var1) {
      double var2 = this.lII11l11I1lIl11II11II1Il1lll(var1);
      org.zenith.client.modules.impl.player.II1Il11l111II11IIl.l1I1IlllIlI var4 = this.lIlII11Ill1ll1I1llllIllIlIl1()
         ? null
         : this.Il1lIllIIIIII11l1l1lI.lIllI1IlIlIlII1I1(var1);
      if (var4 != null) {
         var2 += this.II1Il11l111II11IIl(var1, var4) > 0 ? -4.0 : 25.0;
      }

      if (this.lll1IIllllI != null) {
         Vec3d var5 = var1.toCenterPos();
         double var6 = var5.x - this.lll1IIllllI.x;
         double var8 = var5.z - this.lll1IIllllI.z;
         var2 += 0.6 * (Math.sqrt(var6 * var6 + var8 * var8) + Math.abs(var5.y - 0.5 - this.lll1IIllllI.y) * 1.5);
      }

      return var2;
   }

   private void MojangApi(BlockPos var1, long var2) {
      double var4 = GC.player.getEyePos().distanceTo(var1.toCenterPos());
      if (!var1.equals(this.Il11I11lll)) {
         this.lIl1lIll1IllIllllIl(this.ll1l11l11l1llI1(var1));
         this.III1I1I1IIII = 0L;
         this.lIIlII1Illll = 0;
         this.ll11lI11IIIl1I1lllllIl11I1lI();
         this.Il11I11lll = var1;
         this.llllIIl1lI111llIl1ll1I11Il1I1 = var2;
         this.lIlI11IlIlllll11l1II11I1111l = var4;
         this.lI1Ill11II1II = 0;
         this.II1I1lllIl11l = null;
         this.log(
            "цель "
               + var1.toShortString()
               + " — "
               + (
                  this.Il1lIll111I11lIl11l.containsKey(var1) && !this.lIlII11Ill1ll1I1llllIllIlIl1()
                     ? "несу в «" + this.lIlII1lIlIllI1lIIl1IIIIll1l(var1) + "»"
                     : (this.lIlII11Ill1ll1I1llllIllIlIl1() ? "сортировать" : "источник")
               )
               + ", дист "
               + String.format(Locale.ROOT, "%.1f", var4)
               + ", свободно слотов "
               + this.II111l11IlIlII111Il()
         );
      }

      if (var4 < this.lIlI11IlIlllll11l1II11I1111l - 1.0) {
         this.lIlI11IlIlllll11l1II11I1111l = var4;
         this.llllIIl1lI111llIl1ll1I11Il1I1 = var2;
      }

      long var6 = this.ll1l11l11l1llI1(var1) >= 2 ? 30000L : 10000L;
      if (var2 - this.llllIIl1lI111llIl1ll1I11Il1I1 > var6) {
         if (!this.l1I1IlllIlI(var1, "не подошёл ближе за " + var6 / 1000L + " с")) {
            this.IllI1l1l1(var1, "не подошёл ближе за " + var6 / 1000L + " секунд");
         }
      } else {
         BlockHitResult var8 = GC.world.isChunkLoaded(var1.getX() >> 4, var1.getZ() >> 4) ? this.I1I11lIII111lIll1(var1) : null;
         BlockPos var9 = GC.world.isChunkLoaded(var1.getX() >> 4, var1.getZ() >> 4) ? this.MovementPacketEvent(var1) : null;
         if (var8 == null && var9 != null) {
            var8 = this.I1I11lIII111lIll1(var9);
         }

         Set var10 = this.lll11lIl1lI1ll1I11II11ll.get(var1);
         if (var8 != null && var10 != null && var10.contains(GC.player.getBlockPos())) {
            var8 = null;
         }

         if (var8 == null) {
            if (!this.ll1I1II1Il(var1) && !this.l1I1IlllIlI(var1, "некуда встать или нет пути")) {
               this.IllI1l1l1(var1, "не достать: некуда встать, чтобы дотянуться, или нет пути, даже строя и копая");
            }
         } else {
            if (this.Ill1IlI1IlIll1l11I1lIllI1lI() || this.lIlII1I1ll1 != null) {
               this.Ill11lllIIlI1111I();
            }

            this.IIIII11IlllI1l1llIIIlIlllI1 = var2 + (this.lIllll1Ill1l11IIllll1l11II() ? 120L : 300L);
            Vec3d var11 = this.l1I1IlllIlI(var1, var9, this.lIIlII1Illll);
            Rotation var12 = Rotation.ItemFilter(var11 != null ? var11 : var8.getPos(), GC.player.getEyePos());
            this.lI1l11II1IIIIIIII1 = var12;
            if (var2 >= this.ll11Il1ll111llIII1I111l
               && !(GA.I1IllIIlI1lI1111IllI().IIIl1lIl1I1111llIlI1IIlIlI(var12) > 8.0F)
               && !(GC.player.getVelocity().horizontalLengthSquared() > 0.003)
               && !GC.player.isSneaking()) {
               BlockHitResult var13 = this.IllI1l1l1(var1, var9);
               if (var13 == null) {
                  float var16 = GA.I1IllIIlI1lI1111IllI().IIIl1lIl1I1111llIlI1IIlIlI(var12);
                  if (this.III1I1I1IIII == 0L) {
                     this.III1I1I1IIII = var2;
                  } else if (var2 - this.III1I1I1IIII > 700L && var16 < 3.0F) {
                     this.lIIlII1Illll++;
                     this.III1I1I1IIII = var2;
                     this.llllIIl1lI111llIl1ll1I11Il1I1 = var2;
                     if (this.lIIlII1Illll > 6) {
                        BlockPos var15 = GC.player.getBlockPos();
                        this.lll11lIl1lI1ll1I11II11ll.computeIfAbsent(var1, var0 -> new HashSet<>()).add(var15);
                        this.lIIlII1Illll = 0;
                        this.log(
                           "с "
                              + var15.toShortString()
                              + " луч в "
                              + var1.toShortString()
                              + " не попадает ни в одну точку прицела — иду на другую точку подхода"
                        );
                        this.lIlII1I1ll1 = null;
                        this.l11I1lIl1lIlll1I1IllllIll1l = 0;
                        if (!this.ll1I1II1Il(var1)) {
                           this.IllI1l1l1(var1, "луч взгляда не попадает в сундук ни с одной точки подхода");
                        }

                        return;
                     }

                     this.log(
                        "луч мимо "
                           + var1.toShortString()
                           + " при угле "
                           + String.format(Locale.ROOT, "%.1f", var16)
                           + "° — другая точка прицела ("
                           + this.lIIlII1Illll
                           + ")"
                     );
                     this.ll11lI11IIIl1I1lllllIl11I1lI();
                  }

                  if (!var1.equals(this.II1I1lllIl11l)) {
                     this.II1I1lllIl11l = var1;
                     this.log(
                        "открытие "
                           + var1.toShortString()
                           + ": луч серверного взгляда мимо сундука (угол "
                           + String.format(Locale.ROOT, "%.1f", GA.I1IllIIlI1lI1111IllI().IIIl1lIl1I1111llIlI1IIlIlI(var12))
                           + "°), жду доворота"
                     );
                  }
               } else {
                  this.III1I1I1IIII = 0L;
                  this.ll11lI11IIIl1I1lllllIl11I1lI();
                  this.log(
                     "открываю "
                        + var1.toShortString()
                        + " грань "
                        + var13.getSide()
                        + " дист "
                        + String.format(Locale.ROOT, "%.2f", GC.player.getEyePos().distanceTo(var13.getPos()))
                        + " угол "
                        + String.format(Locale.ROOT, "%.1f", GA.I1IllIIlI1lI1111IllI().IIIl1lIl1I1111llIlI1IIlIlI(var12))
                        + "° спринт="
                        + GC.player.isSprinting()
                        + " попытка "
                        + (this.lI1Ill11II1II + 1)
                  );
                  GC.interactionManager.interactBlock(GC.player, Hand.MAIN_HAND, var13);
                  GC.player.swingHand(Hand.MAIN_HAND);
                  Rotation var14 = GA.I1IllIIlI1lI1111IllI();
                  this.l11l1IIllll1lI1IlIllI1IIIIl1l = new Rotation(var14.I1lIlI1lI11I1lIIII(), var14.lIl11l1I1lllI1I1l());
                  this.Il11IIIl1Il1lI1I1I1II = this.Illl1IlIlI1Il11ll11(var1);
                  this.IlIIIIIl1l = this.Illl1IlIlI1Il11ll11(var1);
                  this.ll1Illll11Il1lI1lIIIlIII1II1l = var2;
                  this.ll11Il1ll111llIII1I111l = var2 + (this.lIllll1Ill1l11IIllll1l11II() ? 150L : 400L + ThreadLocalRandom.current().nextInt(200));
               }
            }
         }
      }
   }

   private int II111l11IlIlII111Il() {
      int var1 = 0;

      for (int var2 = 0; var2 < 36; var2++) {
         if (GC.player.getInventory().getStack(var2).isEmpty()) {
            var1++;
         }
      }

      return var1;
   }

   private boolean RenderScreenEvent(ItemStack var1) {
      for (ChestSorter.II1Il11l111II11IIl var3 : this.Il1lIll111I11lIl11l.values()) {
         if (!var3.l1Illl1IIl11() && this.l1I1IlllIlI(var3.pos(), var1) >= 0) {
            return true;
         }
      }

      return false;
   }

   private boolean II1Il11l111II11IIl(BlockPos var1, boolean var2) {
      BlockEntity var3 = GC.world.getBlockEntity(var1);
      return !var2 ? this.l1I1IlllIlI(var3) : var3 instanceof ChestBlockEntity || var3 instanceof BarrelBlockEntity || var3 instanceof ShulkerBoxBlockEntity;
   }

   private boolean l1I1IlllIlI(ItemStack var1, int var2) {
      ItemStack var3 = this.I1lIllII1l1I1lI1III[var2];
      return var3 != null && ItemStack.areItemsAndComponentsEqual(var3, var1);
   }

   private void l1I1IlllIlI(HandledScreen<?> var1, Slot var2, int var3, SlotActionType var4) {
      ItemStack var5 = var2.getStack();
      ItemStack var6 = var1.getScreenHandler().getCursorStack();
      this.log(
         "клик "
            + var4
            + " слот "
            + var2.id
            + (var2.inventory == GC.player.getInventory() ? " (инв " + var2.getIndex() + ")" : "")
            + ": "
            + (var5.isEmpty() ? "пусто" : var5.getName().getString() + " x" + var5.getCount())
            + (var6.isEmpty() ? "" : ", на курсоре " + var6.getName().getString() + " x" + var6.getCount())
            + (this.Ill11lll1l11Ill1111l1IIIll > 0 ? " [откатов " + this.Ill11lll1l11Ill1111l1IIIll + "]" : "")
      );
      GC.interactionManager.clickSlot(var1.getScreenHandler().syncId, var2.id, var3, var4, GC.player);
      this.ll1llIl1I1I1llll1lIII1llI1++;
      this.ll11lI11IIIl1I1lllllIl11I1lI();
      this.llI1IlllI1lII11 = var2;
      this.lastClickAt = System.currentTimeMillis();
      this.lII11IlIIlIIll1I1I1lll = null;
   }

   private void I1Il11IlI(String var1, String var2) {
      if (this.lI111Il1I1.add(var1)) {
         this.notify(var2);
      }
   }

   private BlockPos ll1l1111ll1l() {
      long var1 = System.currentTimeMillis();
      boolean var3 = this.l1Il1I1l11 != null && this.I1lIIII1III1lIlIl1l(this.l1Il1I1l11, var1);
      if (var3 && var1 < this.IlII1lll1I1) {
         return this.l1Il1I1l11;
      }

      this.IlII1lll1I1 = var1 + 1000L;
      Set var4 = this.lI1lIl1IIlI11l11Ill();
      BlockPos var5 = null;
      double var6 = Double.MAX_VALUE;

      for (BlockPos var9 : var4) {
         if (this.I1lIIII1III1lIlIl1l(var9, var1)) {
            double var10 = this.IlII1111lllIlllIlllII(var9);
            if (var10 < var6) {
               var6 = var10;
               var5 = var9;
            }
         }
      }

      if (!var3 || var5 != null && !(this.IlII1111lllIlllIlllII(this.l1Il1I1l11) <= var6 + 2.0)) {
         this.l1Il1I1l11 = var5;
         return var5;
      } else {
         return this.l1Il1I1l11;
      }
   }

   private boolean Ill111IlI11l(BlockPos var1, int var2) {
      return var2 <= 1
         ? this.lll1IIll1Il1lIIIIIllI11I1l1l1(var1)
         : this.PreRenderTickEvent(var1) && this.PreRenderTickEvent(var1.up()) || this.l1llIlll1IIIIll11l1l11lII(var1) && this.l1llIlll1IIIIll11l1l11lII(var1.up());
   }

   private BlockPos Illl1IlIlI1Il11ll11(BlockPos var1) {
      BlockPos var2 = this.MovementPacketEvent(var1);
      return var2 != null && var1.compareTo(var2) > 0 ? var2 : var1.toImmutable();
   }

   private Rotation MojangApi(Rotation var1, Rotation var2) {
      Rotation var3 = GA.I1IIIII1IIlIIllIlI1I1l1l1lIII();
      float var4 = Math.abs(var1.lIl11l1I1lllI1I1l() - var3.lIl11l1I1lllI1I1l());
      if (var1.I1lIlI1lI11I1lIIII() == var3.I1lIlI1lI11I1lIIII() && var4 != 0.0F && !(var4 >= 1.0F) && Math.abs(var1.lIl11l1I1lllI1I1l()) != 90.0F) {
         float var5 = Rotation.IllI11l1III();
         if (!(var5 > 0.0F) || Float.isInfinite(var5)) {
            var5 = 0.15F;
         }

         float var6 = MathHelper.wrapDegrees(var2.I1lIlI1lI11I1lIIII() - var3.I1lIlI1lI11I1lIIII());
         float var7 = Math.abs(var6) > var5 * 0.5F ? Math.signum(var6) : (ThreadLocalRandom.current().nextBoolean() ? 1.0F : -1.0F);
         return new Rotation(var1.I1lIlI1lI11I1lIIII() + var7 * var5, var1.lIl11l1I1lllI1I1l(), true);
      } else {
         return var1;
      }
   }

   private ChestSorter() {
      for (int var1 = 0; var1 < 4; var1++) {
         String var2 = "module.chestSorter.set" + (var1 + 1);
         this.IllI111IlI1III1lll11llll[var1] = new StringSetting(var2 + ".name", "", "", "");
         this.IlIl1llIllI1lIl11lIIl11I1[var1] = new Il111IlI1lI1I1IIIl11lll11l1I(var2 + ".items", "", new ArrayList<>(), () -> true).II1Il11l111II11IIl();
      }

      this.Ill1II1IIl1lI = new ButtonSetting(
         "module.chestSorter.sets", "t", "module.chestSorter.sets.desc", () -> KitEditorPanel.INSTANCE.open(null)
      );
      this.I11IIlIlIlIl1IlIIII111 = new GroupSetting(
         "module.chestSorter.group.more",
         "module.chestSorter.group.more.desc",
         this.radius,
         this.containers,
         this.playerRadius,
         this.autoDisable,
         this.render2,
         this.debugLog,
         this.resetMarks,
         this.clearLabels
      );
      this.lIIII1l1ll11lll1l = new HashMap<>();
      this.lIll1IlIIIll111lIII1I11 = new HashMap<>();
      this.lII1lIIl1II11II1I = new HashMap<>();
      this.I1l1II11l = new ArrayList<>();
      this.Il1lIll111I11lIl11l = new HashMap<>();
      this.llIl1lll1II1Ill1I1llIl = new HashSet<>();
      this.ll1IIl11l11l1II1I11ll1 = new HashMap<>();
      this.lIlII11lII1l11I = -1;
      this.lllIlIl11111Il1I1Illl11 = new HashMap<>();
      this.lI1Ill11l111lI1lIl1 = new HashMap<>();
      this.l1III1I11l1IlI = new HashMap<>();
      this.I1llllIl1llIlI1 = -1;
      this.I1lIllII1l1I1lI1III = new ItemStack[9];
      this.lI111Il1I1 = new HashSet<>();
      this.status = "";
      this.l111IllIlI = new org.zenith.base.rotation.mods.lIIl11l111lIIl1ll();
      this.l1Ill1l1lIl11ll1IIllI1l = new l11IllI1I11();
      this.l1I1111Il111lI111I1 = new Ill111IlI11l(1.15F, 3, 7);
      this.l1I1IlI1l11Ill1I1l1l1 = new IIlIIIIl1llI(this::II1Il11I11lIlII1I1l11lIlIIl1l);
      this.Il1lIllIIIIII11l1l1lI = new org.zenith.client.modules.impl.player.II1Il11l111II11IIl();
      this.II11III1Il11Il111 = new HashMap<>();
      this.lI1ll1IIll1lIIIlIIl11ll1II1I = -1;
      this.lIlIlI1I1IIl11lllI11l1II111 = new HashMap<>();
      this.I1l1lllIll1l1l = -1;
      this.I1111IllI1 = new HashMap<>();
      this.lll11lIl1lI1ll1I11II11ll = new HashMap<>();
      this.llI11II11llIllI11 = List.of();
      this.l1I11IIIlIl1IlI1I1 = new HashMap<>();
      this.IIlllIl1Illlll = new HashMap<>();
      this.IIlIIIl111llI1I1111l = Integer.MIN_VALUE;
      this.l1l1lll1I11IIII1l1lllI1111lI = -1;
      this.l111l1Ill11I1 = -1;
      this.lIll1Il1lI1l11llIIlll = ItemStack.EMPTY;
      this.II1l11lIll = -1;
      this.IlllIIlI1lll1l1IIIII11 = -1;
      this.l11l11lI1I = -1;
      this.l1I1IlII11IIIlIII1l1l1Il11l1I = new HashMap<>();
      this.playerRadius.setVisible(this.walk::isEnabled);
      this.autoDisable.setVisible(this.walk::isEnabled);
      this.keepHotbar.setVisible(() -> !this.lIlII11Ill1ll1I1llllIllIlIl1());
      this.Ill1II1IIl1lI.setVisible(() -> !this.lIlII11Ill1ll1I1llllIllIlIl1());
   }

   private BlockPos IllI1l1l1(boolean var1, boolean var2) {
      BlockPos var3 = null;
      double var4 = Double.MAX_VALUE;

      for (BlockPos var7 : this.I1l1II11l) {
         org.zenith.client.modules.impl.player.II1Il11l111II11IIl.l1I1IlllIlI var8 = this.Il1lIllIIIIII11l1l1lI.lIllI1IlIlIlII1I1(var7);
         if (var8 != null && !this.lIll1IlIIIll111lIII1I11.containsKey(var7) && !var7.equals(this.I1lII11)) {
            boolean var9 = false;

            for (org.zenith.client.modules.impl.player.II1Il11l111II11IIl.II1Il11l111II11IIl_1 var11 : var8.IIlI1lIlI1I1l1I11l1lII1IIlI()) {
               if (var1 && ChatReceiveEvent(var11.lIIII1I1ll11lllII11ll1l11l()) || var2 && PacketEvent(var11.lIIII1I1ll11lllII11ll1l11l())) {
                  var9 = true;
                  break;
               }
            }

            if (var9) {
               double var12 = this.lII11l11I1lIl11II11II1Il1lll(var7);
               if (var12 < var4) {
                  var4 = var12;
                  var3 = var7;
               }
            }
         }
      }

      return var3;
   }

   private boolean I1lIIII1III1lIlIl1l(BlockPos var1, long var2) {
      if ((this.lIlII11Ill1ll1I1llllIllIlIl1() || !this.Il1lIll111I11lIl11l.containsKey(var1)) && !this.lIll1IlIIIll111lIII1I11.containsKey(var1)) {
         boolean var4 = this.llIl1lll1II1Ill1I1llIl.contains(var1) || this.ll1IIl11l11l1II1I11ll1.containsKey(var1);
         if (var4
            || (this.allSources.isEnabled() || this.lII1lll11lIllllIlIl11l1111lI || this.lIlII11Ill1ll1I1llllIllIlIl1())
               && this.II1Il11l111II11IIl(var1, false)) {
            if (var4 && GC.world.isChunkLoaded(var1.getX() >> 4, var1.getZ() >> 4) && !this.II1Il11l111II11IIl(var1, true)) {
               return false;
            } else {
               ChestSorter.l1I1IlllIlI var5 = this.lIIII1l1ll11lll1l.get(var1);
               if (var5 != null && !this.II1Il11l111II11IIl(var1, var5)) {
                  return false;
               } else {
                  return !GC.world.isChunkLoaded(var1.getX() >> 4, var1.getZ() >> 4)
                     ? true
                     : !this.I1l1llll1llIlIl1II11II(var1) && !this.l1lll11l1l(var1, this.playerRadius.IlIIl1IIl1IlI1IIl1Il1());
               }
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean II1Il11l111II11IIl(Vec3d var1, BlockPos var2, BlockPos var3, double var4) {
      Vec3d var6 = var2.toCenterPos();

      for (double var7 = -0.35; var7 <= 0.36; var7 += 0.35) {
         for (double var9 = -0.3; var9 <= 0.31; var9 += 0.3) {
            for (double var11 = -0.35; var11 <= 0.36; var11 += 0.35) {
               Vec3d var13 = var6.add(var7, var9, var11);
               if (!(var1.squaredDistanceTo(var13) > var4 * var4)) {
                  BlockHitResult var14 = GC.world.raycast(new RaycastContext(var1, var13, ShapeType.OUTLINE, FluidHandling.NONE, GC.player));
                  BlockPos var15 = var14.getBlockPos();
                  if ((var15.equals(var2) || var15.equals(var3)) && var1.squaredDistanceTo(var14.getPos()) <= var4 * var4) {
                     return true;
                  }
               }
            }
         }
      }

      return false;
   }

   private boolean ll1I1II1Il(BlockPos var1) {
      long var2 = System.currentTimeMillis();
      IBaritone var4 = BaritoneAPI.getProvider().getPrimaryBaritone();
      boolean var5 = var4.getCustomGoalProcess().isActive();
      Vec3d var6 = GC.player.getEntityPos();
      if (this.lllI1II1lI11 == null || var6.squaredDistanceTo(this.lllI1II1lI11) > 0.36) {
         this.lllI1II1lI11 = var6;
         this.l1111Ill1l = var2;
      }

      boolean var7 = var5 && var2 - this.l1111Ill1l > (this.ll1l11l11l1llI1(var1) >= 2 ? 10000L : 4000L);
      boolean var8 = !var5 && var2 - this.lI1111llIlI1I > 800L;
      if (var1.equals(this.lIlII1I1ll1) && !var7 && !var8) {
         return true;
      }

      if (var1.equals(this.lIlII1I1ll1)) {
         BlockPos var9 = GC.player.getBlockPos();
         boolean var10 = var8 && this.llI11II11llIllI11.contains(var9);
         if (var10) {
            this.lll11lIl1lI1ll1I11II11ll.computeIfAbsent(var1, var0 -> new HashSet<>()).add(var9);
         }

         this.log(
            "Baritone "
               + (
                  var7
                     ? "застрял (4 с без продвижения)"
                     : (var10 ? "привёл на точку " + var9.toShortString() + ", но отсюда сундук не открыть — вычёркиваю её" : "бросил цель (пути нет)")
               )
               + " у "
               + var1.toShortString()
               + ", неудач подряд "
               + (this.l11I1lIl1lIlll1I1IllllIll1l + 1)
         );
         if (++this.l11I1lIl1lIlll1I1IllllIll1l >= 2) {
            this.lIlII1I1ll1 = null;
            this.l11I1lIl1lIlll1I1IllllIll1l = 0;
            return false;
         }
      } else {
         this.l11I1lIl1lIlll1I1IllllIll1l = 0;
      }

      Goal var11 = this.ClientTickEvent(var1);
      if (var11 == null) {
         this.log("к " + var1.toShortString() + " некуда встать: нет точки, откуда видно и достать");
         this.lIlII1I1ll1 = null;
         this.l11I1lIl1lIlll1I1IllllIll1l = 0;
         return false;
      } else {
         this.log(
            "Baritone → " + var1.toShortString() + ": " + (var11 instanceof GoalComposite var12 ? "точек подхода " + var12.goals().length : var11.toString())
         );
         var4.getCustomGoalProcess().setGoalAndPath(var11);
         this.lIlII1I1ll1 = var1;
         this.lI1111llIlI1I = var2;
         this.lllI1II1lI11 = var6;
         this.l1111Ill1l = var2;
         return true;
      }
   }

   private String lIl1III1ll1llII11I111IlII() {
      LinkedHashSet var1 = new LinkedHashSet();

      for (int var2 = 0; var2 < 36; var2++) {
         ItemStack var3 = GC.player.getInventory().getStack(var2);
         if (this.II1Il11l111II11IIl(var3, var2) && this.ll1l1111ll1llII11llI11llIIII1(var3) == null && this.RenderScreenEvent(var3)) {
            var1.add(var3.getName().getString());
         }
      }

      return var1.isEmpty() ? "" : ": " + String.join(", ", var1);
   }

   private Il111IlI1lI1I1IIIl11lll11l1I.II1Il11l111II11IIl[] PreRenderTickEvent() {
      return null;
   }

   private void I1111lIlll1lI11IIl(String var1) {
      if (org.zenith.II1Il11l111II11IIl.II1Il11l111II11IIl()) {
         this.notify("[trace] " + var1);
      }
   }

   private boolean l1IIl11lI(BlockPos var1, long var2) {
      Long var4 = this.lII1lIIl1II11II1I.get(var1);
      return var4 != null && var4 > var2 || this.lIll1IlIIIll111lIII1I11.containsKey(var1);
   }

   private Set<BlockPos> lI1lIl1IIlI11l11Ill() {
      LinkedHashSet var1 = new LinkedHashSet();
      if (this.allSources.isEnabled() || this.lII1lll11lIllllIlIl11l1111lI || this.lIlII11Ill1ll1I1llllIllIlIl1()) {
         var1.addAll(this.I1l1II11l);
      }

      var1.addAll(this.llIl1lll1II1Ill1I1llIl);
      var1.addAll(this.ll1IIl11l11l1II1I11ll1.keySet());
      return var1;
   }

   private int Il11l1llIll1Ill1lI1I11l1lIlIl() {
      int var1 = 0;

      for (BlockPos var3 : this.lIll1IlIIIll111lIII1I11.keySet()) {
         if (this.I1l1II11l.contains(var3) || this.llIl1lll1II1Ill1I1llIl.contains(var3) || this.Il1lIll111I11lIl11l.containsKey(var3)) {
            var1++;
         }
      }

      return var1;
   }

   private <ratioSetting> void II1Il11l111II11IIl(Setting<ratioSetting> var1, ratioSetting var2) {
      if (!this.l1I11IIIlIl1IlI1I1.containsKey(var1)) {
         this.l1I11IIIlIl1IlI1I1.put(var1, var1.value);
      }

      var1.value = var2;
   }

   private Slot CosmeticsLoader(List<Slot> var1) {
      if (var1.isEmpty()) {
         this.lII11IlIIlIIll1I1I1lll = null;
         return null;
      }

      if (this.lII11IlIIlIIll1I1I1lll != null && var1.contains(this.lII11IlIIlIIll1I1I1lll)) {
         return this.lII11IlIIlIIll1I1I1lll;
      }

      ThreadLocalRandom var2 = ThreadLocalRandom.current();
      Slot var3 = null;
      double var4 = Double.MAX_VALUE;

      for (Slot var7 : var1) {
         double var8 = this.llI1IlllI1lII11 == null
            ? var7.y * 3.0 + var7.x
            : Math.hypot(var7.x - this.llI1IlllI1lII11.x, (var7.y - this.llI1IlllI1lII11.y) * 1.3);
         var8 += var2.nextDouble() * 22.0;
         if (var8 < var4) {
            var4 = var8;
            var3 = var7;
         }
      }

      return var3;
   }

   public void I11Il1lI11l1IlllIllIl1IIl() {
      if (GC.player != null && GC.world != null) {
         this.I1I1lIl1I1l();
      }
   }

   private void llIII11l1lllIl(String var1) {
      this.log("припасы: " + var1 + " — блоков " + this.Il1II11lIII11l11Ill11I1I1I() + ", кирка " + (this.II1llll1l111l11l11Illl1IIlIll() ? "есть" : "нет"));
      BlockPos var2 = this.I1lII11;
      int var3 = this.lIIIIIlIl1IIIIl1lllII1;
      this.I1IllllIII11lI11 = null;
      this.I1lII11 = null;
      if (var2 != null) {
         this.Animation(var2, var3);
      }
   }

   private boolean l1I1IlllIlI(BlockEntity var1) {
      if (var1 instanceof TrappedChestBlockEntity) {
         return this.containers.lIl1I1I1l1Il("module.chestSorter.containers.trapped");
      } else if (var1 instanceof ChestBlockEntity) {
         return this.containers.lIl1I1I1l1Il("module.chestSorter.containers.chest");
      } else if (var1 instanceof BarrelBlockEntity) {
         return this.containers.lIl1I1I1l1Il("module.chestSorter.containers.barrel");
      } else {
         return var1 instanceof ShulkerBoxBlockEntity ? this.containers.lIl1I1I1l1Il("module.chestSorter.containers.shulker") : false;
      }
   }

   private void l1IlI1lll(BlockPos var1) {
      ChestSorter.l1I1IlllIlI var2 = this.lIIII1l1ll11lll1l.get(var1);
      int var3 = (var2 == null ? 0 : var2.ll1l1IlIII11l11IIIIIlII111ll()) + this.IlIIIIlll11III1;
      ChestSorter.l1I1IlllIlI var4 = new ChestSorter.l1I1IlllIlI(
         System.currentTimeMillis(),
         var3,
         this.I1I1IIII1lll1llI + this.I1IIIl1l1Ill11I1,
         this.I1I1IIII1lll1llI > 0,
         this.I1IIIl1l1Ill11I1 > 0,
         this.lII1l1IIllI,
         this.IlIIIIlll11III1,
         this.II111l11IlIlII111Il()
      );
      this.lIIII1l1ll11lll1l.put(var1, var4);
      BlockPos var5 = this.MovementPacketEvent(var1);
      if (var5 != null) {
         this.lIIII1l1ll11lll1l.put(var5, var4);
      }

      this.log(
         "отметка "
            + var1.toShortString()
            + ": взято за заход "
            + this.IlIIIIlll11III1
            + " (всего "
            + var3
            + "), осталось нужного "
            + this.I1I1IIII1lll1llI
            + ", без места "
            + this.I1IIIl1l1Ill11I1
            + (var4.Il1l11ll1llll11I11IIl1lI1Il() ? " → вернусь, когда освобожу инвентарь" : "")
            + (var4.IllII1IllI1I11I() ? " → вернусь, когда появится место/сундук" : "")
            + (var4.remaining_R1() == 0 ? " → нужного нет, больше не иду" : "")
      );
      org.zenith.client.modules.impl.player.II1Il11l111II11IIl.l1I1IlllIlI var6 = this.Il1lIllIIIIII11l1l1lI.lIllI1IlIlIlII1I1(var1);
      if (var6 != null) {
         this.log("  в нём: " + var6.I1l11l1lI1l1I(5));
      }

      if (var1.equals(this.l1Il1I1l11)) {
         this.l1Il1I1l11 = null;
      }
   }

   private void lIllIII1IIII1Il1III1IlI11() {
      boolean var1 = this.IllI11Ill1lIIlI1111() != null;
      if (this.l1lII111lllII1I1II1lI1l111I && !var1) {
         this.lIIIIl1IIIIIIIllllI = System.currentTimeMillis() + (this.lIllll1Ill1l11IIllll1l11II() ? 120L : 250L);
         this.I1llllIl1llIlI1 = -1;
         this.I1I11llI111I1llI = 0L;
      }

      this.l1lII111lllII1I1II1lI1l111I = var1;
   }

   private int ll1l11l11l1llI1(BlockPos var1) {
      return var1 == null ? 0 : this.I1111IllI1.getOrDefault(var1, 0);
   }

   private Vec3d l1I1IlllIlI(BlockPos var1, BlockPos var2, int var3) {
      Vec3d var4 = GC.player.getEyePos();
      double var5 = this.Ill1I111I1l1(var1);
      ArrayList var7 = new ArrayList();
      double[][] var8 = new double[][]{
         {0.0, 0.0, 0.0},
         {0.5, 0.0, 0.0},
         {-0.5, 0.0, 0.0},
         {0.0, 0.5, 0.0},
         {0.0, -0.5, 0.0},
         {0.0, 0.0, 0.5},
         {0.0, 0.0, -0.5},
         {0.45, 0.45, 0.0},
         {-0.45, 0.45, 0.0},
         {0.0, 0.45, 0.45},
         {0.0, 0.45, -0.45}
      };

      for (BlockPos var10 : var2 == null ? List.of(var1) : List.of(var1, var2)) {
         VoxelShape var11 = GC.world.getBlockState(var10).getOutlineShape(GC.world, var10);
         Box var12 = var11.isEmpty() ? new Box(var10) : var11.getBoundingBox().offset(var10);
         Vec3d var13 = var12.getCenter();

         for (double[] var17 : var8) {
            Vec3d var18 = var13.add(var17[0] * var12.getLengthX() / 2.0, var17[1] * var12.getLengthY() / 2.0, var17[2] * var12.getLengthZ() / 2.0);
            if (!(var4.squaredDistanceTo(var18) > (var5 + 0.4) * (var5 + 0.4))) {
               BlockHitResult var19 = GC.world.raycast(new RaycastContext(var4, var18, ShapeType.OUTLINE, FluidHandling.NONE, GC.player));
               BlockPos var20 = var19.getBlockPos();
               if (var19.getType() == net.minecraft.util.hit.HitResult.Type.BLOCK
                  && (var20.equals(var1) || var20.equals(var2))
                  && var4.squaredDistanceTo(var19.getPos()) <= var5 * var5) {
                  var7.add(var18);
               }
            }
         }
      }

      return var7.isEmpty() ? null : (Vec3d)var7.get(var3 % var7.size());
   }

   private void lIIl11l111lIIl1ll(HandledScreen<?> var1) {
      this.status = "сортирую сундук";
      ArrayList var2 = new ArrayList();

      for (Slot var4 : var1.getScreenHandler().slots) {
         if (var4.inventory != GC.player.getInventory()) {
            var2.add(var4);
         }
      }

      ItemStack var9 = var1.getScreenHandler().getCursorStack();
      if (!var9.isEmpty()) {
         int var12 = this.l1l1lll1I11IIII1l1lllI1111lI != -1 ? this.l1l1lll1I11IIII1l1lllI1111lI : this.l111l1Ill11I1;
         Slot var15 = var12 == -1 ? null : var1.getScreenHandler().getSlot(var12);
         if (var15 == null
            || !var15.getStack().isEmpty() && !ItemStack.areItemsAndComponentsEqual(var15.getStack(), var9) && this.l1l1lll1I11IIII1l1lllI1111lI == -1) {
            var15 = null;

            for (Slot var20 : var2) {
               if (var20.getStack().isEmpty()) {
                  var15 = var20;
                  break;
               }
            }
         }

         if (var15 != null && this.II1Il11l111II11IIl(var1, var15)) {
            this.l1I1IlllIlI(var1, var15, 0, SlotActionType.PICKUP);
            if (this.l1l1lll1I11IIII1l1lllI1111lI != -1) {
               this.l1l1lll1I11IIII1l1lllI1111lI = -1;
            } else {
               this.l111l1Ill11I1 = -1;
            }
         }
      } else {
         this.l1l1lll1I11IIII1l1lllI1111lI = -1;
         this.l111l1Ill11I1 = -1;
         if (this.lIII11l11I >= 300) {
            this.l1IIl11lI(var1);
         } else {
            for (int var10 = 0; var10 < var2.size(); var10++) {
               ItemStack var5 = ((Slot)var2.get(var10)).getStack();
               if (!var5.isEmpty() && var5.getCount() < var5.getMaxCount()) {
                  for (int var6 = var2.size() - 1; var6 > var10; var6--) {
                     ItemStack var7 = ((Slot)var2.get(var6)).getStack();
                     if (!var7.isEmpty() && var7.getCount() < var7.getMaxCount() && ItemStack.areItemsAndComponentsEqual(var5, var7)) {
                        this.II1Il11l111II11IIl(var1, (Slot)var2.get(var6), (Slot)var2.get(var10));
                        return;
                     }
                  }
               }
            }

            ArrayList var11 = new ArrayList();

            for (Slot var16 : var2) {
               if (!var16.getStack().isEmpty()) {
                  var11.add(var16.getStack());
               }
            }

            var11.sort(this::Ill111IlI11l);

            for (int var14 = 0; var14 < var2.size(); var14++) {
               ItemStack var17 = var14 < var11.size() ? (ItemStack)var11.get(var14) : ItemStack.EMPTY;
               ItemStack var19 = ((Slot)var2.get(var14)).getStack();
               if (!lIIl11l111lIIl1ll(var19, var17)) {
                  if (!var17.isEmpty()) {
                     for (int var8 = var14 + 1; var8 < var2.size(); var8++) {
                        if (lIIl11l111lIIl1ll(((Slot)var2.get(var8)).getStack(), var17)) {
                           this.II1Il11l111II11IIl(var1, (Slot)var2.get(var8), (Slot)var2.get(var14));
                           return;
                        }
                     }
                  }
                  break;
               }
            }

            this.l1IIl11lI(var1);
         }
      }
   }

   @Override
   public void onEnable() {
      super.onEnable();
      if (this.isEnabledRaw()) {
         if (GC.player != null && GC.world != null) {
            this.l1I1l11I1ll1IIlllIl11111l11lI();
            this.Il1II1I1l1IIlllllll();
            this.I1111IllI1.clear();
            this.lll11lIl1lI1ll1I11II11ll.clear();
            this.lllIIIlI11IIl1l1l = 0;
            this.lI1llIII11Illl11 = null;
            this.lIIII1l1ll11lll1l.clear();
            this.lIll1IlIIIll111lIII1I11.clear();
            this.lII1lIIl1II11II1I.clear();
            this.lI111Il1I1.clear();
            this.I1lIllI1Il = false;

            for (int var1 = 0; var1 < 9; var1++) {
               ItemStack var2 = GC.player.getInventory().getStack(var1);
               this.I1lIllII1l1I1lI1III[var1] = var2.isEmpty() ? null : var2.copy();
            }

            this.lI1IlI111II11l1I1lll1II = 0;
            this.l11Il1IIlI1lIll = 0;
            this.l1l1I1IlII1 = 0L;
            this.lll1IIllllI = GC.player.getEntityPos();
            this.Il1lIllIIIIII11l1l1lI.l111IlI1l1lII1III1Il(this.l1lllI1lI1lllIll1Ill11IlI());
            this.l1II1IlIl1Ill111I1l = System.currentTimeMillis();
            if (!ChestLabels.aR.isEnabled()) {
               ChestLabels.aR.setToggled(true);
            }

            this.I1I1lIl1I1l();
            if (this.debugLog.isEnabled()) {
               File var6 = org.zenith.client.modules.impl.player.IllI1l1l1.IlI11l111();
               if (var6 != null) {
                  this.notify("Журнал действий: Zenith/logs/" + var6.getName() + " — пришли его, если что-то пойдёт не так");
               }

               this.ll1111llIII1IIIlll111II1I11("старт");
            }

            if (this.Il1lIll111I11lIl11l.isEmpty() && !this.lIlII11Ill1ll1I1llllIllIlIl1()) {
               this.notify(
                  "Сундуков «Куда» нет. Зажми Tab и кликни ЛКМ по сундуку: раз — «Откуда», два — «Куда» (сюда всё). Tab + ПКМ — точная метка: «Броня», «Тотем бессмертия», свой набор"
               );
            } else if (!this.allSources.isEnabled() && this.llIl1lll1II1Ill1I1llIl.isEmpty()) {
               this.notify("Сундуков «Откуда» нет, а «Брать из всех рядом» выключено — Tab + ЛКМ по сундуку, чтобы отметить");
            }

            if (this.walk.isEnabled()) {
               this.notify("Shift + Пробел — быстрое выключение функции");
               Settings var7 = BaritoneAPI.getSettings();
               this.II1Il11l111II11IIl(var7.blockFreeLook, Boolean.TRUE);
               this.II1Il11l111II11IIl(var7.randomLooking, 0.0);
               this.II1Il11l111II11IIl(var7.randomLooking113, 0.0);
               this.II1Il11l111II11IIl(var7.allowParkour, Boolean.TRUE);
               this.II1Il11l111II11IIl(var7.allowParkourAscend, Boolean.TRUE);
               this.II1Il11l111II11IIl(var7.allowParkourPlace, Boolean.FALSE);
               this.II1Il11l111II11IIl(var7.allowBreak, Boolean.FALSE);
               this.II1Il11l111II11IIl(var7.allowPlace, Boolean.FALSE);
               ArrayList var8 = new ArrayList((Collection)var7.blocksToDisallowBreaking.value);

               for (Block var4 : Registries.BLOCK) {
                  if (var4 instanceof BlockEntityProvider && !var8.contains(var4)) {
                     var8.add(var4);
                  }
               }

               this.II1Il11l111II11IIl(var7.blocksToDisallowBreaking, var8);
               ArrayList var9 = new ArrayList((Collection)var7.acceptableThrowawayItems.value);

               for (Item var5 : Registries.ITEM) {
                  if (new ItemStack(var5).isIn(ItemTags.PLANKS) && !var9.contains(var5)) {
                     var9.add(var5);
                  }
               }

               for (Item var12 : List.of(
                  Items.COBBLESTONE,
                  Items.STONE,
                  Items.DIRT,
                  Items.NETHERRACK,
                  Items.COBBLED_DEEPSLATE,
                  Items.DEEPSLATE,
                  Items.ANDESITE,
                  Items.DIORITE,
                  Items.GRANITE,
                  Items.TUFF,
                  Items.BLACKSTONE,
                  Items.END_STONE
               )) {
                  if (!var9.contains(var12)) {
                     var9.add(var12);
                  }
               }

               this.II1Il11l111II11IIl(var7.acceptableThrowawayItems, var9);
               this.II1Il11l111II11IIl(var7.autoTool, Boolean.TRUE);
            }
         } else {
            this.setToggled(false);
         }
      }
   }

   private boolean l1I1IlllIlI(ItemStack var1, BlockPos var2) {
      String var3 = var1.getName().getString().toLowerCase(Locale.ROOT);
      String var4 = Il111IlI1lI1I1IIIl11lll11l1I.II1Il11l111II11IIl(var1.getItem());
      org.zenith.client.modules.impl.player.l1I1IlllIlI var5 = org.zenith.client.modules.impl.player.l1I1IlllIlI.IIIIlIllI1111I1lIl(var1);

      for (ChestSorter.II1Il11l111II11IIl var7 : this.Il1lIll111I11lIl11l.values()) {
         if (this.II1Il11l111II11IIl(var7, var1, var3, var4, var5) >= 0 && this.II1Il11l111II11IIl(var7, var2)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void onDisable() {
      super.onDisable();
      llIllll1I1I11IIII1II11Il.drop("chestsorter");
      this.lII1l1Il1IIIlllI11Il1I = null;
      this.log("выключен: забрано " + this.lI1IlI111II11l1I1lll1II + ", разложено " + this.l11Il1IIlI1lIll);
      org.zenith.client.modules.impl.player.IllI1l1l1.stop();
      this.Il11lI1ll1111IIl1llIIlllI1();
      this.Ill11lllIIlI1111I();
      I1ll1lllIII11l1.reset();
      this.lI1l11II1IIIIIIII1 = null;
      this.I1IllllIII11lI11 = null;
      this.I1lII11 = null;
      this.I1111IllI1.clear();
      this.lIl1lIll1IllIllllIl(0);
      this.lI1llIII11Illl11 = null;
      this.l1I1l11I1ll1IIlllIl11111l11lI();
      this.Il1II1I1l1IIlllllll();
   }

   private BlockHitResult I1I11lIII111lIll1(BlockPos var1) {
      Vec3d var2 = GC.player.getEyePos();
      double var3 = this.Ill1I111I1l1(var1);
      Vec3d var5 = var1.toCenterPos();
      if (var2.squaredDistanceTo(var5) > (var3 + 0.9) * (var3 + 0.9)) {
         return null;
      }

      for (double var6 = -0.4; var6 <= 0.41; var6 += 0.4) {
         for (double var8 = -0.4; var8 <= 0.41; var8 += 0.4) {
            for (double var10 = -0.4; var10 <= 0.41; var10 += 0.4) {
               Vec3d var12 = var5.add(var6, var8 * 0.8, var10);
               if (!(var2.squaredDistanceTo(var12) > var3 * var3)) {
                  BlockHitResult var13 = GC.world.raycast(new RaycastContext(var2, var12, ShapeType.OUTLINE, FluidHandling.NONE, GC.player));
                  if (var13.getBlockPos().equals(var1) && var2.squaredDistanceTo(var13.getPos()) <= var3 * var3) {
                     return var13;
                  }
               }
            }
         }
      }

      return null;
   }

   private boolean l1llIlll1IIIIll11l1l11lII(BlockPos var1) {
      BlockState var2 = GC.world.getBlockState(var1);
      return GC.world.getFluidState(var1).isEmpty() && GC.world.getBlockEntity(var1) == null ? var2.isAir() || var2.getHardness(GC.world, var1) >= 0.0F : false;
   }

   private int[] llIll11ll1Il11lII1I11() {
      Set var1 = this.lI1lIl1IIlI11l11Ill();
      int var2 = 0;
      int var3 = 0;
      int var4 = 0;

      for (BlockPos var6 : var1) {
         if (this.lIlII11Ill1ll1I1llllIllIlIl1() || !this.Il1lIll111I11lIl11l.containsKey(var6)) {
            var2++;
            ChestSorter.l1I1IlllIlI var7 = this.lIIII1l1ll11lll1l.get(var6);
            if (var7 == null && this.lIll1IlIIIll111lIII1I11.containsKey(var6)) {
               var3++;
            } else if (var7 != null) {
               var3++;
               if (var7.remaining_R1() > 0) {
                  var4++;
               }
            }
         }
      }

      return new int[]{var2, var3, var4};
   }

   private boolean II1Il11l111II11IIl(ItemStack var1, int var2) {
      if (var1.isEmpty()) {
         return false;
      } else {
         return this.I1IllllIII11lI11 == null && !this.IlIIIIlIlI() || !ChatReceiveEvent(var1) && !PacketEvent(var1)
            ? !this.keepHotbar.isEnabled() || var2 < 0 || var2 >= 9 || !this.l1I1IlllIlI(var1, var2)
            : false;
      }
   }

   private boolean Animation(BlockPos var1, long var2) {
      org.zenith.client.modules.impl.player.II1Il11l111II11IIl.l1I1IlllIlI var4 = this.Il1lIllIIIIII11l1l1lI.lIllI1IlIlIlII1I1(var1);
      if (var4 != null && var4.l1llII11lIIIll11Ill111IlIl() <= 0 && var2 - var4.seenAt() <= 300000L) {
         for (int var5 = 0; var5 < 36; var5++) {
            ItemStack var6 = GC.player.getInventory().getStack(var5);
            if (this.II1Il11l111II11IIl(var6, var5) && this.ll1l1111ll1llII11llI11llIIII1(var6) == null && !this.RenderScreenEvent(var6)) {
               for (org.zenith.client.modules.impl.player.II1Il11l111II11IIl.II1Il11l111II11IIl_1 var8 : var4.IIlI1lIlI1I1l1I11l1lII1IIlI()) {
                  if (var8.lllIlIlIl1I11IIlIl1ll1Il1I1() > 0 && ItemStack.areItemsAndComponentsEqual(var8.lIIII1I1ll11lllII11ll1l11l(), var6)) {
                     return false;
                  }
               }
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private double lII11l11I1lIl11II11II1Il1lll(BlockPos var1) {
      if (GC.player.age != this.IIlIIIl111llI1I1111l) {
         this.IIlllIl1Illlll.clear();
         this.IIlIIIl111llI1I1111l = GC.player.age;
      }

      Double var2 = this.IIlllIl1Illlll.get(var1);
      if (var2 != null) {
         return var2;
      }

      double var3 = this.Il1II11111lIl1l1lllllllI11I(var1);
      this.IIlllIl1Illlll.put(var1, var3);
      return var3;
   }

   private void I1l11IIlIIIll1l1lI1II(HandledScreen<?> var1) {
      ItemStack var2 = var1.getScreenHandler().getCursorStack();
      if (var2.isEmpty()) {
         this.I1Il1I1l11I1lI1lI = 0;
      } else {
         Slot var3 = var1.getScreenHandler().getSlot(this.l11l11lI1I);
         Slot var4 = var1.getScreenHandler().getSlot(this.IlllIIlI1lll1l1IIIII11);
         boolean var5 = this.I1Il1I1l11I1lI1lI == 1
            ? ItemStack.areItemsAndComponentsEqual(var2, this.lIll1Il1lI1l11llIIlll)
               && var3 != null
               && var3.hasStack()
               && !ItemStack.areItemsAndComponentsEqual(var3.getStack(), var2)
            : var4 != null && !var4.hasStack() && !ItemStack.areItemsAndComponentsEqual(var2, this.lIll1Il1lI1l11llIIlll);
         if (!var5) {
            this.log("обмен сбился на шаге " + this.I1Il1I1l11I1lI1lI + " (на курсоре " + var2.getName().getString() + ") — бросаю");
            this.I1Il1I1l11I1lI1lI = 0;
            this.II1l11lIll = this.l11l11lI1I;
         } else {
            Slot var6 = this.I1Il1I1l11I1lI1lI == 1 ? var3 : var4;
            if (this.II1Il11l111II11IIl(var1, var6)) {
               this.l1I1IlllIlI(var1, var6, 0, SlotActionType.PICKUP);
               if (this.I1Il1I1l11I1lI1lI == 1) {
                  this.I1Il1I1l11I1lI1lI = 2;
               } else {
                  this.I1Il1I1l11I1lI1lI = 0;
                  this.l11Il1IIlI1lIll++;
                  this.II1l11lIll = this.l11l11lI1I;
               }
            }
         }
      }
   }

   private boolean Ill1IlI1IlIll1l11I1lIllI1lI() {
      return GC.player.getVelocity().horizontalLengthSquared() > 0.0025;
   }

   private void I1lIIII1III1lIlIl1l(HandledScreen<?> var1) {
      this.status = "забираю";
      ArrayList var2 = new ArrayList();
      ArrayList var3 = new ArrayList();
      int var4 = 0;
      boolean var5 = false;

      for (Slot var7 : var1.getScreenHandler().slots) {
         ItemStack var8 = var7.getStack();
         if (var7.inventory != GC.player.getInventory() && !var8.isEmpty()) {
            if (this.II1Il11l111II11IIl(var8, this.I1llI1111IllIlI11Illl1ll1lI) == null) {
               if (this.l1I1IlllIlI(var8, this.I1llI1111IllIlI11Illl1ll1lI)) {
                  var4++;
               }
            } else if (this.lllIlIl11111Il1I1Illl11.getOrDefault(var7.id, 0) < 6) {
               var2.add(var7);
               if (this.Il1lI1l1I1II1I1IIIllI(var7)) {
                  var5 = true;
               } else if (this.canFit(var8)) {
                  var3.add(var7);
               }
            }
         }
      }

      this.I1I1IIII1lll1llI = var2.size();
      this.I1IIIl1l1Ill11I1 = var4;
      if (var3.isEmpty()) {
         if (!var5) {
            this.llI1lIl1lIll();
            this.l1I1IIl111Il1l1l(var1);
         }
      } else {
         this.II1Il11l111II11IIl(var1, var3);
      }
   }

   private boolean I1l1llll1llIlIl1II11II(BlockPos var1) {
      BlockState var2 = GC.world.getBlockState(var1);
      if (!(var2.getBlock() instanceof ChestBlock)) {
         if (var2.getBlock() instanceof ShulkerBoxBlock && var2.contains(ShulkerBoxBlock.FACING)) {
            BlockPos var4 = var1.offset((Direction)var2.get(ShulkerBoxBlock.FACING));
            return !GC.world.getBlockState(var4).getCollisionShape(GC.world, var4).isEmpty();
         } else {
            return false;
         }
      } else {
         BlockPos var3 = this.MovementPacketEvent(var1);
         return ChestBlock.isChestBlocked(GC.world, var1) || var3 != null && ChestBlock.isChestBlocked(GC.world, var3);
      }
   }

   private void II1Il11l111II11IIl(HandledScreen<?> var1, long var2) {
      int var4 = var1.getScreenHandler().syncId;
      if (var4 != this.lIlII11lII1l11I) {
         if (this.lIlII11lII1l11I != -1) {
            this.lI11Il1I1lIII1lIlI11();
         }

         this.lIlII11lII1l11I = var4;
         this.Ill11lll1l11Ill1111l1IIIll /= 2;
         this.lllIlIl11111Il1I1Illl11.clear();
         this.lI1Ill11l111lI1lIl1.clear();
         this.ll1lIll1l111lIl1I1IIlIII11l = false;
         this.I1I1IIII1lll1llI = 0;
         this.I1IIIl1l1Ill11I1 = 0;
         this.IlIIIIlll11III1 = 0;
         this.ll1llIl1I1I1llll1lIII1llI1 = 0;
         BlockPos var5 = null;
         if (this.IlIIIIIl1l != null && var2 - this.ll1Illll11Il1lI1lIIIlIII1II1l < 2000L) {
            var5 = this.IlIIIIIl1l;
         } else if (!this.walk.isEnabled()
            && GC.crosshairTarget instanceof BlockHitResult var6
            && this.II1Il11l111II11IIl(var6.getBlockPos(), true)
            && GC.player.getEyePos().squaredDistanceTo(var6.getPos()) < 36.0) {
            var5 = this.Illl1IlIlI1Il11ll11(var6.getBlockPos());
         }

         this.IlIIIIIl1l = null;
         if (var5 != null && this.l11II1IIl1IIlIll1IIl(var1) != this.PostRenderTickEvent(var5)) {
            var5 = null;
         }

         this.I1llI1111IllIlI11Illl1ll1lI = var5;
         this.llIlI1I1lI1ll1lI = var5 != null && var5.equals(this.I1IllllIII11lI11)
            ? ChestSorter.l1lll11l1l.IIlIl1l111ll1l
            : (
               var5 != null && this.Il1lIll111I11lIl11l.containsKey(var5) && !this.lIlII11Ill1ll1I1llllIllIlIl1()
                  ? ChestSorter.l1lll11l1l.I1IIlIl1ll1lII111I
                  : (
                     var5 != null && var5.equals(this.lII1l1Il1IIIlllI11Il1I) && !this.lIlII11Ill1ll1I1llllIllIlIl1()
                        ? ChestSorter.l1lll11l1l.Illl1l1l1llllIl111Ill
                        : ChestSorter.l1lll11l1l.ll1lIIllll1ll
                  )
            );
         this.lI1ll111III11lI1l1l1I11l = var2;
         this.l1l1I1I1IIlII1I1 = false;
         this.log(
            "экран syncId="
               + var4
               + " слотов "
               + this.l11II1IIl1IIlIll1IIl(var1)
               + " → "
               + (
                  var5 == null
                     ? "ЧУЖОЕ меню, не трогаю (" + var1.getTitle().getString() + ")"
                     : var5.toShortString()
                        + " "
                        + (
                           this.llIlI1I1lI1ll1lI == ChestSorter.l1lll11l1l.I1IIlIl1ll1lII111I
                              ? "приёмник «" + this.lIlII1lIlIllI1lIIl1IIIIll1l(var5) + "»"
                              : (
                                 this.llIlI1I1lI1ll1lI == ChestSorter.l1lll11l1l.Illl1l1l1llllIl111Ill
                                    ? "сундук для лишнего"
                                    : (
                                       this.llIlI1I1lI1ll1lI == ChestSorter.l1lll11l1l.IIlIl1l111ll1l
                                          ? "беру припасы"
                                          : (this.lIlII11Ill1ll1I1llllIllIlIl1() ? "сортировка" : "источник")
                                    )
                              )
                        )
               )
         );
         this.l1l1lll1I11IIII1l1lllI1111lI = -1;
         this.l111l1Ill11I1 = -1;
         this.lIII11l11I = 0;
         if (var5 != null) {
            this.lI1Ill11II1II = 0;
         }
      }
   }

   private void II1Il11l111II11IIl(HandledScreen<?> var1, Slot var2, Slot var3) {
      if (this.II1Il11l111II11IIl(var1, var2)) {
         this.log("сортировка: " + var2.getStack().getName().getString() + " x" + var2.getStack().getCount() + " из слота " + var2.id + " в " + var3.id);
         this.l1I1IlllIlI(var1, var2, 0, SlotActionType.PICKUP);
         this.l1l1lll1I11IIII1l1lllI1111lI = var3.id;
         this.l111l1Ill11I1 = var2.id;
         this.lIII11l11I++;
      }
   }

   private void log(String var1) {
      if (this.debugLog.isEnabled() && GC.player != null) {
         org.zenith.client.modules.impl.player.IllI1l1l1.Animation(GC.player.age, var1);
      }
   }

   @EventTarget
   public void onRender3D(Render3DEvent var1) {
      if (this.render2.isEnabled() && GC.player != null && GC.world != null) {
         long var2 = System.currentTimeMillis();
         HashSet var4 = new HashSet();

         for (ChestSorter.II1Il11l111II11IIl var6 : this.Il1lIll111I11lIl11l.values()) {
            l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(
               this.IlllI1llllII1II111IlI(var6.pos()), this.I1l11IIlIIIll1l1lI1II(var6.pos(), var2) & 16777215 | 1426063360, 1.0F
            );
            var4.add(var6.pos());
         }

         for (BlockPos var8 : this.lI1lIl1IIlI11l11Ill()) {
            if (!var4.contains(var8)) {
               l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(this.IlllI1llllII1II111IlI(var8), this.I1l11IIlIIIll1l1lI1II(var8, var2) & 16777215 | 1073741824, 1.0F);
            }
         }
      }
   }

   private void lII11ll111lll1llII1l1I1IlIl1l1() {
      if (this.walk.isEnabled() && (this.Ill1IlI1IlIll1l11I1lIllI1lI() || this.lIlII1I1ll1 != null)) {
         this.Ill11lllIIlI1111I();
      }
   }

   private static boolean II1Il11l111II11IIl(Predicate<String> var0, ItemStack var1) {
      if (var1.isEmpty()) {
         return false;
      } else if (var0.test("@any") || var0.test(Il111IlI1lI1I1IIIl11lll11l1I.II1Il11l111II11IIl(var1.getItem()))) {
         return true;
      } else if (var0.test("@donate_head") && org.zenith.client.modules.impl.player.l1I1IlllIlI.l11I11IIlIlI(var1)) {
         return true;
      } else if (var0.test("@enchanted") && EnchantmentHelper.hasEnchantments(var1)) {
         return true;
      } else if (var0.test("@named") && var1.contains(DataComponentTypes.CUSTOM_NAME)) {
         return true;
      } else {
         return var0.test("@lore") && org.zenith.client.modules.impl.player.l1I1IlllIlI.HookManager(var1)
            ? true
            : var0.test("@filled_shulker") && l111IlI1IIIl11I1II1l1l(var1);
      }
   }

   private String l1lllI1lI1lllIll1Ill11IlI() {
      ServerInfo var1 = GC.getCurrentServerEntry();
      String var2 = var1 == null ? "local" : var1.address;
      return var2.toLowerCase(Locale.ROOT) + "|" + GC.world.getRegistryKey().getValue();
   }

   private int I1111I1lllIllI11lI11Il1I() {
      int var1 = GC.player.getInventory().getSelectedSlot();
      int var2 = var1 == 8 ? 7 : 8;

      for (int var3 = 8; var3 >= 0; var3--) {
         ItemStack var4 = GC.player.getInventory().getStack(var3);
         if (var3 != var1 && (var4.isEmpty() || this.ll1l1111ll1llII11llI11llIIII1(var4) == null)) {
            return var3;
         }
      }

      return var2;
   }

   private boolean II1Il11l111II11IIl(BlockPos var1, ChestSorter.l1I1IlllIlI var2) {
      if (this.lIlII11Ill1ll1I1llllIllIlIl1()) {
         return false;
      } else {
         org.zenith.client.modules.impl.player.II1Il11l111II11IIl.l1I1IlllIlI var3 = this.Il1lIllIIIIII11l1l1lI.lIllI1IlIlIlII1I1(var1);
         if (var3 == null) {
            return var2.Il1l11ll1llll11I11IIl1lI1Il() && this.II111l11IlIlII111Il() > 0
               || var2.IllII1IllI1I11I() && var2.l1IIIlI11lIllIII() != this.lII1l1IIllI;
         } else {
            return this.II1Il11l111II11IIl(var1, var3) <= 0
               ? false
               : var2.IIllIlIIIIIl11IllIl1111I1() > 0
                  || this.II111l11IlIlII111Il() > var2.lII1I1Il1IIIlIll11Il111I1l()
                  || var2.l1IIIlI11lIllIII() != this.lII1l1IIllI;
         }
      }
   }

   private ChestSorter.II1Il11l111II11IIl II1Il11l111II11IIl(BlockPos var1, String var2) {
      if (var2.isEmpty()) {
         return null;
      }

      if (!var2.equals(translate("module.chestSorter.targetLabel").toLowerCase(Locale.ROOT))
         && !var2.equals("куда")
         && !var2.equals("to")
         && !var2.equals(translate("module.chestSorter.storageLabel").toLowerCase(Locale.ROOT))
         && !var2.contains("хранилищ")
         && !var2.contains("storage")
         && !var2.contains("склад")) {
         org.zenith.client.modules.impl.player.l1lll11l1l.II1Il11l111II11IIl var3 = org.zenith.client.modules.impl.player.l1lll11l1l.IIII1IlIlI1l1l1lIllI1lIlIII(
            var2
         );
         if (var3 != null) {
            return new ChestSorter.II1Il11l111II11IIl(var1, null, null, var3, false);
         }

         for (org.zenith.client.modules.impl.player.l1I1IlllIlI var7 : org.zenith.client.modules.impl.player.l1I1IlllIlI.values()) {
            if (var2.equals(translate(var7.l11lII1lI1ll1II1IIl()).toLowerCase(Locale.ROOT))) {
               return new ChestSorter.II1Il11l111II11IIl(var1, var7, null, null, false);
            }
         }

         if ((!var2.endsWith("*") || var2.length() <= 2) && !I1IIIlIlI1l11llIlII1().contains(var2)) {
            org.zenith.client.modules.impl.player.l1I1IlllIlI var8 = org.zenith.client.modules.impl.player.l1I1IlllIlI.lI1Il11I1IIlII1IIIlI111lI11(var2);
            return var8 == null ? null : new ChestSorter.II1Il11l111II11IIl(var1, var8, null, null, false);
         } else {
            return new ChestSorter.II1Il11l111II11IIl(var1, null, var2, null, false);
         }
      } else {
         return new ChestSorter.II1Il11l111II11IIl(var1, null, null, null, true);
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void lIIIlI1III1(HandledScreen<?> var1) {
      if (this.ll1lIll1l111lIl1I1IIlIII11l) {
         this.l1I1IIl111Il1l1l(var1);
      } else {
         this.status = "складываю лишнее";
         ArrayList var2 = new ArrayList();
         boolean var3 = false;
         boolean var4 = false;
         boolean var5 = false;

         for (Slot var7 : var1.getScreenHandler().slots) {
            if (var7.inventory != GC.player.getInventory() && !var7.hasStack()) {
               var5 = true;
               break;
            }
         }

         boolean var11 = false;

         for (Slot var8 : var1.getScreenHandler().slots) {
            if (var8.inventory == GC.player.getInventory()) {
               ItemStack var9 = var8.getStack();
               if (this.lllIlIl11111Il1I1Illl11.getOrDefault(var8.id, 0) >= 6) {
                  var11 |= !var9.isEmpty();
               } else if (this.II1Il11l111II11IIl(var9, var8.getIndex()) && this.ll1l1111ll1llII11llI11llIIII1(var9) == null && !this.RenderScreenEvent(var9)) {
                  if (this.Il1lI1l1I1II1I1IIIllI(var8)) {
                     var4 = true;
                  } else {
                     var3 = true;
                     if (this.II1Il11l111II11IIl(var1, var9)) {
                        var2.add(var8);
                     }
                  }
               }
            }
         }

         if (!var4 || !var2.isEmpty()) {
            if (!var2.isEmpty()) {
               Slot var13 = this.CosmeticsLoader(var2);
               if (var13 != null && this.II1Il11l111II11IIl(var1, var13)) {
                  this.ConfigManager(var13);
                  this.l1I1IlllIlI(var1, var13, 0, SlotActionType.QUICK_MOVE);
               }
            } else {
               if (var3 || var11) {
                  this.lII1lIIl1II11II1I.put(this.I1llI1111IllIlI11Illl1ll1lI, System.currentTimeMillis() + 120000L);
                  this.log("сундук для лишнего " + this.I1llI1111IllIlI11Illl1ll1lI.toShortString() + " забит — возьму другой");
               }

               this.lII1l1Il1IIIlllI11Il1I = null;
               this.ll1lIll1l111lIl1I1IIlIII11l = true;
               this.l1I1IIl111Il1l1l(var1);
            }
         }
      }
   }

   private List<BlockPos> IllI1I11I1l() {
      LinkedHashSet var1 = new LinkedHashSet();
      int var2 = (int)this.radius.IlIIl1IIl1IlI1IIl1Il1();
      int var3 = Math.max(1, (int)Math.ceil(var2 / 16.0));
      ChunkPos var4 = GC.player.getChunkPos();
      double var5 = (double)var2 * var2;

      for (int var7 = var4.x - var3; var7 <= var4.x + var3; var7++) {
         for (int var8 = var4.z - var3; var8 <= var4.z + var3; var8++) {
            if (GC.world.isChunkLoaded(var7, var8)) {
               WorldChunk var9 = GC.world.getChunk(var7, var8);
               if (var9 != null) {
                  for (Entry var11 : var9.getBlockEntities().entrySet()) {
                     if (this.l1I1IlllIlI((BlockEntity)var11.getValue())) {
                        BlockPos var12 = (BlockPos)var11.getKey();
                        if (!(GC.player.squaredDistanceTo(var12.toCenterPos()) > var5)) {
                           var1.add(this.Illl1IlIlI1Il11ll11(var12.toImmutable()));
                        }
                     }
                  }
               }
            }
         }
      }

      return new ArrayList<>(var1);
   }

   private Slot II1Il11l111II11IIl(HandledScreen<?> var1, int var2) {
      for (Slot var4 : var1.getScreenHandler().slots) {
         if (var4.inventory == GC.player.getInventory() && var4.getIndex() == var2) {
            return var4;
         }
      }

      return null;
   }

   public void CosmeticsLoader(String var1, String var2) {
      if (GC.world != null) {
         for (Entry var4 : ChestLabels.aR.Ill11I111IIl1().entrySet()) {
            if (((String)var4.getValue()).trim().equalsIgnoreCase(var1.trim())) {
               ChestLabels.aR.II1Il11l111II11IIl(ChestLabels.aR.ll1lI1l111lllllI1((BlockPos)var4.getKey()), var2, 4);
            }
         }
      }
   }

   private int II1Il11l111II11IIl(HandledScreen<?> var1, boolean var2) {
      int var3 = 0;

      for (Slot var5 : var1.getScreenHandler().slots) {
         if (var5.inventory != GC.player.getInventory() && (!var2 || !var5.hasStack())) {
            var3++;
         }
      }

      return var3;
   }

   private void ll11lI11IIIl1I1lllllIl11I1lI() {
      this.l1I11lI1IlIIlIl1II1l1lI = System.currentTimeMillis();
   }

   private double Ill1I111I1l1(BlockPos var1) {
      return this.ll1l11l11l1llI1(var1) >= 1 ? this.I11IIlIlII() : Math.min(GC.player.getBlockInteractionRange() - 0.2, 3.6);
   }

   private void II11l1IllI111II1l11l1() {
      if (GC.player != null) {
         int[] var1 = this.llIll11ll1Il11lII1I11();
         float var2 = var1[0] == 0 ? -1.0F : Math.min(1.0F, (float)var1[1] / var1[0]);
         String var3 = this.status.isEmpty() ? "ChestSorter" : "ChestSorter · " + this.status;
         ZenithStyle var4 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
         Color var5 = var4 == null ? new Color(110, 180, 255) : var4.getPrimaryColor().lI11lIl11Il11111llll();
         llIllll1I1I11IIII1II11Il.II1Il11l111II11IIl("chestsorter", var3, var5, 50, var2, var1[1] + "/" + var1[0]);
      }
   }

   @Override
   public List<Setting> getSettings() {
      if (__avt == 23070) {
         return List.of(
            this.mode,
            this.allSources,
            this.Ill1II1IIl1lI,
            this.speed,
            this.keepHotbar,
            this.walk,
            this.I11IIlIlIlIl1IlIIII111
         );
      } else {
         throw new IllegalStateException();
      }
   }

   private double Il1II11111lIl1l1lllllllI11I(BlockPos var1) {
      if (this.I1I11lIII111lIll1(var1) != null) {
         return 0.0;
      }

      Vec3d var2 = GC.player.getEntityPos();
      Vec3d var3 = var1.toCenterPos();
      double var4 = var3.x - var2.x;
      double var6 = var3.z - var2.z;
      return 1.0 + Math.sqrt(var4 * var4 + var6 * var6) + Math.abs(var3.y - 0.5 - var2.y) * 2.0;
   }

   private BlockPos MovementPacketEvent(BlockPos var1) {
      BlockState var2 = GC.world.getBlockState(var1);
      if (var2.getBlock() instanceof ChestBlock && var2.contains(ChestBlock.CHEST_TYPE) && var2.get(ChestBlock.CHEST_TYPE) != ChestType.SINGLE) {
         BlockPos var3 = var1.offset(ChestBlock.getFacing(var2));
         BlockState var4 = GC.world.getBlockState(var3);
         if (var4.getBlock() == var2.getBlock()) {
            return var3.toImmutable();
         }
      }

      return null;
   }

   private boolean lll1IIll1Il1lIIIIIllI11I1l1l1(BlockPos var1) {
      BlockPos var2 = var1.up();
      BlockPos var3 = var1.down();
      if (!GC.world.getBlockState(var1).getCollisionShape(GC.world, var1).isEmpty()
         || !GC.world.getBlockState(var2).getCollisionShape(GC.world, var2).isEmpty()) {
         return false;
      } else if (GC.world.getFluidState(var1).isEmpty() && GC.world.getFluidState(var2).isEmpty()) {
         VoxelShape var4 = GC.world.getBlockState(var3).getCollisionShape(GC.world, var3);
         return !var4.isEmpty() && var4.getMax(Axis.Y) >= 0.5;
      } else {
         return false;
      }
   }

   private static String translate(String var0) {
      return org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate(var0);
   }

   private boolean Animation(HandledScreen<?> var1) {
      if (this.II1l11lIll >= 0 && this.Il1lI1l1I1II1I1IIIllI(var1.getScreenHandler().getSlot(this.II1l11lIll))) {
         return true;
      }

      if (this.II1l11lIll >= 0) {
         Slot var2 = var1.getScreenHandler().getSlot(this.II1l11lIll);
         if (var2 != null && (var2.getStack().isEmpty() || this.l1I1IlllIlI(this.I1llI1111IllIlI11Illl1ll1lI, var2.getStack()) < 0)) {
            this.lllIlIl11111Il1I1Illl11.put(this.II1l11lIll, 6);
            this.log(
               "обмен со слотом "
                  + this.II1l11lIll
                  + " не удался ("
                  + (var2.getStack().isEmpty() ? "пусто" : var2.getStack().getName().getString())
                  + ") — этот слот пропускаю"
            );
         }

         this.II1l11lIll = -1;
      }

      boolean var9 = this.II111l11IlIlII111Il() > 0;
      Slot var3 = null;

      for (Slot var5 : var1.getScreenHandler().slots) {
         ItemStack var6 = var5.getStack();
         if (var5.inventory != GC.player.getInventory()
            && !var6.isEmpty()
            && !this.Il1lI1l1I1II1I1IIIllI(var5)
            && this.lllIlIl11111Il1I1Illl11.getOrDefault(var5.id, 0) < 6
            && this.l1I1IlllIlI(this.I1llI1111IllIlI11Illl1ll1lI, var6) < 0
            && (var9 || !var6.contains(DataComponentTypes.BUNDLE_CONTENTS))) {
            var3 = var5;
         }
      }

      if (var3 == null) {
         return false;
      }

      this.status = "убираю мусор из «" + this.lIlII1lIlIllI1lIIl1IIIIll1l(this.I1llI1111IllIlI11Illl1ll1lI) + "»";
      if (this.canFit(var3.getStack())) {
         if (this.II1Il11l111II11IIl(var1, var3)) {
            this.log(
               "в «"
                  + this.lIlII1lIlIllI1lIIl1IIIIll1l(this.I1llI1111IllIlI11Illl1ll1lI)
                  + "» чужое — вынимаю "
                  + var3.getStack().getName().getString()
                  + " x"
                  + var3.getStack().getCount()
                  + " (слот "
                  + var3.id
                  + ")"
            );
            this.ConfigManager(var3);
            this.l1I1IlllIlI(var1, var3, 0, SlotActionType.QUICK_MOVE);
         }

         return true;
      } else {
         int var10 = this.Ill111IlI11l(var1);
         if (var10 == -2) {
            return true;
         }

         if (var10 >= 0) {
            if (this.II1Il11l111II11IIl(var1, var3)) {
               this.log(
                  "в «"
                     + this.lIlII1lIlIllI1lIIl1IIIIll1l(this.I1llI1111IllIlI11Illl1ll1lI)
                     + "» нет места, инвентарь полон — меняю чужое "
                     + var3.getStack().getName().getString()
                     + " x"
                     + var3.getStack().getCount()
                     + " (слот "
                     + var3.id
                     + ") на "
                     + GC.player.getInventory().getStack(var10).getName().getString()
                     + " из хотбара "
                     + (var10 + 1)
               );
               this.ConfigManager(var3);
               this.II1l11lIll = var3.id;
               this.l11Il1IIlI1lIll++;
               this.l1I1IlllIlI(var1, var3, var10, SlotActionType.SWAP);
            }

            return true;
         } else {
            Slot var11 = null;

            for (Slot var7 : var1.getScreenHandler().slots) {
               ItemStack var8 = var7.getStack();
               if (var7.inventory == GC.player.getInventory()
                  && this.II1Il11l111II11IIl(var8, var7.getIndex())
                  && this.I1llI1111IllIlI11Illl1ll1lI.equals(this.ll1l1111ll1llII11llI11llIIII1(var8))
                  && !this.Il1lI1l1I1II1I1IIIllI(var7)) {
                  var11 = var7;
                  break;
               }
            }

            if (var11 == null) {
               return false;
            }

            if (!this.keepHotbar.isEnabled()) {
               int var13 = this.I1111I1lllIllI11lI11Il1I();
               if (this.II1Il11l111II11IIl(var1, var11)) {
                  this.log("для обмена несу " + var11.getStack().getName().getString() + " в хотбар " + (var13 + 1));
                  this.ConfigManager(var11);
                  Slot var14 = this.II1Il11l111II11IIl(var1, var13);
                  if (var14 != null) {
                     this.lI1Ill11l111lI1lIl1.put(var14.id, System.currentTimeMillis());
                  }

                  this.l1I1IlllIlI(var1, var11, var13, SlotActionType.SWAP);
               }

               return true;
            } else {
               if (this.II1Il11l111II11IIl(var1, var11)) {
                  this.log(
                     "в «"
                        + this.lIlII1lIlIllI1lIIl1IIIIll1l(this.I1llI1111IllIlI11Illl1ll1lI)
                        + "» нет места, инвентарь полон — меняю "
                        + var11.getStack().getName().getString()
                        + " на чужое "
                        + var3.getStack().getName().getString()
                        + " (слоты "
                        + var11.id
                        + " ↔ "
                        + var3.id
                        + ")"
                  );
                  this.IlllIIlI1lll1l1IIIII11 = var11.id;
                  this.l11l11lI1I = var3.id;
                  this.lIll1Il1lI1l11llIIlll = var11.getStack().copy();
                  this.I1Il1I1l11I1lI1lI = 1;
                  this.ConfigManager(var3);
                  this.l1I1IlllIlI(var1, var11, 0, SlotActionType.PICKUP);
               }

               return true;
            }
         }
      }
   }

   private boolean lII1llllIIIl111IllIlI(BlockPos var1) {
      return !GC.world.isChunkLoaded(var1.getX() >> 4, var1.getZ() >> 4) || this.II1Il11l111II11IIl(var1, true);
   }

   private void I1I1lIl1I1l() {
      this.l1IlIl11IIlII111I();
      HashMap var1 = new HashMap();
      HashSet var2 = new HashSet();
      double var3 = Math.pow(this.radius.IlIIl1IIl1IlI1IIl1Il1() + 48.0, 2.0);

      for (Entry var6 : ChestLabels.aR.Ill11I111IIl1().entrySet()) {
         BlockPos var7 = (BlockPos)var6.getKey();
         if (!(GC.player.squaredDistanceTo(var7.toCenterPos()) > var3) && this.lII1llllIIIl111IllIlI(var7)) {
            if (GC.world.isChunkLoaded(var7.getX() >> 4, var7.getZ() >> 4)) {
               var7 = this.Illl1IlIlI1Il11ll11(var7);
            }

            String var8 = ((String)var6.getValue()).trim().toLowerCase(Locale.ROOT);
            if (!var8.equals(translate("module.chestSorter.sourceLabel").toLowerCase(Locale.ROOT))
               && !var8.equals("откуда")
               && !var8.equals("source")
               && !var8.equals("from")) {
               ChestSorter.II1Il11l111II11IIl var9 = this.II1Il11l111II11IIl(var7, var8);
               if (var9 != null) {
                  var1.put(var7, var9);
               }
            } else {
               var2.add(var7);
            }
         }
      }

      HashMap var12 = new HashMap();
      boolean var13 = false;

      for (org.zenith.client.modules.impl.player.l1lll11l1l.II1Il11l111II11IIl var17 : org.zenith.client.modules.impl.player.l1lll11l1l.all()) {
         if (var17.Il11lI1IIII1Il11I1II1l111()) {
            for (BlockPos var10 : ChestLabels.aR.IllI1l1l1(var17)) {
               BlockPos var11 = GC.world.isChunkLoaded(var10.getX() >> 4, var10.getZ() >> 4) ? this.Illl1IlIlI1Il11ll11(var10) : var10;
               var12.computeIfAbsent(var11, var0 -> new HashSet<>()).add(var17.name().toLowerCase(Locale.ROOT));
            }
         }
      }

      for (ChestSorter.II1Il11l111II11IIl var18 : var1.values()) {
         if (var18.ll111I11II1I1Il1IIIIIlIII1() != null && !var18.ll111I11II1I1Il1IIIIIlIII1().Il11lI1IIII1Il11I1II1l111()) {
            var13 = true;
         }
      }

      boolean var16 = !var1.equals(this.Il1lIll111I11lIl11l)
         || !var2.equals(this.llIl1lll1II1Ill1I1llIl)
         || !var12.equals(this.ll1IIl11l11l1II1I11ll1)
         || var13 != this.lII1lll11lIllllIlIl11l1111lI;
      if (var16) {
         this.lII1l1IIllI++;
      }

      this.ll1IIl11l11l1II1I11ll1 = var12;
      this.lII1lll11lIllllIlIl11l1111lI = var13;
      this.Il1lIll111I11lIl11l = var1;
      this.llIl1lll1II1Ill1I1llIl = var2;
      if (var16 && this.isEnabled()) {
         this.ll1111llIII1IIIlll111II1I11("разметка изменилась");
      }
   }

   private void l11lI1I11lIl() {
      this.lIIII1l1ll11lll1l.clear();
      this.Il1lIllIIIIII11l1l1lI.clear();
      this.lIll1IlIIIll111lIII1I11.clear();
      this.lII1lIIl1II11II1I.clear();
      this.I1lIllI1Il = false;
      this.lI111Il1I1.clear();
      this.lII1l1IIllI++;
      this.notify("Отметки сброшены — все сундуки проверю заново");
   }

   private int I1l11IIlIIIll1l1lI1II(BlockPos var1, long var2) {
      ChestSorter.II1Il11l111II11IIl var4 = this.Il1lIll111I11lIl11l.get(var1);
      if (var4 != null) {
         if (this.l1IIl11lI(var1, var2)) {
            return -1092781;
         } else {
            return var4.l1Illl1IIl11()
               ? ChestLabels.aS[5]
               : (
                  var4.ll111I11II1I1Il1IIIIIlIII1() != null
                     ? ChestLabels.aS[4]
                     : (
                        var4.ll11llI1l1111llIl1I11() != null
                           ? ChestLabels.aS[1]
                           : (
                              var4.ll1IllI11IlIlIl111I1lIl().lI1I1I1llIIll1I1llll1II1IlI() == 0
                                 ? -3092272
                                 : ChestLabels.aS[var4.ll1IllI11IlIlIl111I1lIl().lI1I1I1llIIll1I1llll1II1IlI()]
                           )
                     )
               );
         }
      } else if (this.lIll1IlIIIll111lIII1I11.containsKey(var1)) {
         return -7718342;
      } else {
         ChestSorter.l1I1IlllIlI var5 = this.lIIII1l1ll11lll1l.get(var1);
         if (var5 == null) {
            return -9799024;
         } else {
            return var5.remaining_R1() > 0 ? -874181 : -13725836;
         }
      }
   }

   private void Ill11lllIIlI1111I() {
      this.lIlII1I1ll1 = null;
      if (BaritoneAPI.getProvider() != null) {
         BaritoneAPI.getProvider().getPrimaryBaritone().getPathingBehavior().cancelEverything();
      }
   }

   private void IIl1IlII1III1IIl1IIl(HandledScreen<?> var1) {
      if (this.ll1lIll1l111lIl1I1IIlIII11l) {
         this.l1I1IIl111Il1l1l(var1);
      } else {
         this.status = "беру " + (this.lIl1IllIlI1lIIIlIlIII ? "блоки для подъёма" : "кирку");
         Slot var2 = null;
         boolean var3 = false;

         for (Slot var5 : var1.getScreenHandler().slots) {
            ItemStack var6 = var5.getStack();
            if (var5.inventory != GC.player.getInventory() && !var6.isEmpty() && this.lllIlIl11111Il1I1Illl11.getOrDefault(var5.id, 0) < 6) {
               boolean var7 = this.lIl1IllIlI1lIIIlIlIII && this.Il1II11lIII11l11Ill11I1I1I() < 64 && ChatReceiveEvent(var6);
               boolean var8 = this.lll11lllIl11IlII1Il1l11II && !this.II1llll1l111l11l11Illl1IIlIll() && PacketEvent(var6);
               if (var7 || var8) {
                  if (this.Il1lI1l1I1II1I1IIIllI(var5)) {
                     var3 = true;
                  } else if (this.canFit(var6)) {
                     var2 = var5;
                     break;
                  }
               }
            }
         }

         if (var2 == null) {
            if (!var3) {
               this.ll1lIll1l111lIl1I1IIlIII11l = true;
               this.llIII11l1lllIl("взял из " + this.I1llI1111IllIlI11Illl1ll1lI.toShortString());
               this.l1I1IIl111Il1l1l(var1);
            }
         } else {
            if (this.II1Il11l111II11IIl(var1, var2)) {
               this.log("беру для подъёма " + var2.getStack().getName().getString() + " x" + var2.getStack().getCount());
               this.ConfigManager(var2);
               this.l1I1IlllIlI(var1, var2, 0, SlotActionType.QUICK_MOVE);
            }
         }
      }
   }

   private boolean canFit(ItemStack var1) {
      for (int var2 = 0; var2 < 36; var2++) {
         ItemStack var3 = GC.player.getInventory().getStack(var2);
         if (var3.isEmpty()) {
            return true;
         }

         if (var3.getCount() < var3.getMaxCount() && ItemStack.areItemsAndComponentsEqual(var3, var1)) {
            return true;
         }
      }

      return false;
   }

   private int I1I1lI111lII1(HandledScreen<?> var1) {
      int var2 = 0;

      for (Slot var4 : var1.getScreenHandler().slots) {
         if (var4.inventory != GC.player.getInventory() && var4.hasStack() && this.l1I1IlllIlI(this.I1llI1111IllIlI11Illl1ll1lI, var4.getStack()) < 0) {
            var2++;
         }
      }

      return var2;
   }

   private boolean II1Il11l111II11IIl(ChestSorter.II1Il11l111II11IIl var1, BlockPos var2) {
      if (var2 == null) {
         return true;
      }

      org.zenith.client.modules.impl.player.l1lll11l1l.II1Il11l111II11IIl var3 = var1.ll111I11II1I1Il1IIIIIlIII1();
      if (var3 != null) {
         if (!var3.Il11lI1IIII1Il11I1II1l111()) {
            return true;
         }

         Set var4 = this.ll1IIl11l11l1II1I11ll1.get(var2);
         return var4 != null && var4.contains(var3.name().toLowerCase(Locale.ROOT));
      } else {
         return this.allSources.isEnabled() || this.llIl1lll1II1Ill1I1llIl.contains(var2);
      }
   }

   public List<ChestSorter.IllI1l1l1> quickLabels() {
      ArrayList var1 = new ArrayList();
      var1.add(new ChestSorter.IllI1l1l1("module.chestSorter.sourceLabel", translate("module.chestSorter.sourceLabel"), 2));
      var1.add(new ChestSorter.IllI1l1l1("module.chestSorter.targetLabel", translate("module.chestSorter.targetLabel"), 5));

      for (Item var5 : lIII11ll1IllIIll11lIIIll1) {
         var1.add(new ChestSorter.IllI1l1l1("item:" + Il111IlI1lI1I1IIIl11lll11l1I.II1Il11l111II11IIl(var5), var5.getDefaultStack().getName().getString(), 1));
      }

      for (org.zenith.client.modules.impl.player.l1lll11l1l.II1Il11l111II11IIl var8 : org.zenith.client.modules.impl.player.l1lll11l1l.all()) {
         var1.add(new ChestSorter.IllI1l1l1(II1Il11l111II11IIl(var8), var8.name(), 4));
      }

      for (org.zenith.client.modules.impl.player.l1I1IlllIlI var11 : org.zenith.client.modules.impl.player.l1I1IlllIlI.values()) {
         var1.add(new ChestSorter.IllI1l1l1(var11.l11lII1lI1ll1II1IIl(), translate(var11.l11lII1lI1ll1II1IIl()), var11.lI1I1I1llIIll1I1llll1II1IlI()));
      }

      return var1;
   }

   private boolean II1Il11l111II11IIl(HandledScreen<?> var1, ItemStack var2) {
      for (Slot var4 : var1.getScreenHandler().slots) {
         if (var4.inventory != GC.player.getInventory() && var4.canInsert(var2)) {
            ItemStack var5 = var4.getStack();
            if (var5.isEmpty() || var5.getCount() < var5.getMaxCount() && ItemStack.areItemsAndComponentsEqual(var5, var2)) {
               return true;
            }
         }
      }

      return false;
   }

   private Box IlllI1llllII1II111IlI(BlockPos var1) {
      Box var2 = new Box(var1);
      if (GC.world.getBlockState(var1).getBlock() instanceof ChestBlock) {
         var2 = new Box(var1.getX() + 0.0625, var1.getY(), var1.getZ() + 0.0625, var1.getX() + 0.9375, var1.getY() + 0.875, var1.getZ() + 0.9375);
         BlockPos var3 = this.MovementPacketEvent(var1);
         if (var3 != null) {
            var2 = var2.union(new Box(var3.getX() + 0.0625, var3.getY(), var3.getZ() + 0.0625, var3.getX() + 0.9375, var3.getY() + 0.875, var3.getZ() + 0.9375));
         }
      }

      return var2;
   }

   private boolean l1I1IlllIlI(BlockPos var1, String var2) {
      int var3 = this.ll1l11l11l1llI1(var1);
      if (var3 < 2 && this.walk.isEnabled() && !var1.equals(this.I1IllllIII11lI11)) {
         int var4 = var3 + 1;
         boolean var5 = var4 >= 2 && this.Il1II11lIII11l11Ill11I1I1I() < 16 && this.IllI1l1l1(true, false) != null;
         boolean var6 = var4 >= 2 && !this.II1llll1l111l11l11Illl1IIlIll() && this.IllI1l1l1(false, true) != null;
         BlockPos var7 = !var5 && !var6 ? null : this.IllI1l1l1(var5, var6);
         this.log(
            "к "
               + var1.toShortString()
               + " не попасть ("
               + var2
               + ") — "
               + (
                  var4 == 1
                     ? "тянусь издалека (до " + String.format(Locale.ROOT, "%.1f", this.I11IIlIlII()) + " блока)"
                     : "крайний случай: строю подъём / копаю, блоков "
                        + this.Il1II11lIII11l11Ill11I1I1I()
                        + ", кирка "
                        + (this.II1llll1l111l11l11Illl1IIlIll() ? "есть" : "нет")
               )
               + (var7 != null ? ", сначала беру припасы из " + var7.toShortString() : "")
         );
         if (var7 != null) {
            this.I1IllllIII11lI11 = var7;
            this.lIl1IllIlI1lIIIlIlIII = var5;
            this.lll11lllIl11IlII1Il1l11II = var6;
            this.I1lII11 = var1;
            this.lIIIIIlIl1IIIIl1lllII1 = var4;
            this.l1I1l11I1ll1IIlllIl11111l11lI();
            this.Ill11lllIIlI1111I();
            return true;
         } else {
            this.Animation(var1, var4);
            this.llllIIl1lI111llIl1ll1I11Il1I1 = System.currentTimeMillis();
            this.lIlI11IlIlllll11l1II11I1111l = GC.player.getEyePos().distanceTo(var1.toCenterPos());
            return true;
         }
      } else {
         return false;
      }
   }

   private boolean I1I1lIl1I1l(BlockPos var1, String var2) {
      return false;
   }

   private BlockPos ll1l1111ll1llII11llI11llIIII1(ItemStack var1) {
      return this.II1Il11l111II11IIl(var1, null);
   }

   private boolean lIllll1Ill1l11IIllll1l11II() {
      return this.speed.lIl11IlII1Ill111llIll("module.chestSorter.speed.max");
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      this.lI1l11II1IIIIIIII1 = null;
      this.II1IlllII1lIllIll = false;
      if (GC.player != null && GC.world != null) {
         if (GC.world != this.lIIlllIlll1I1l11I1I1I1lllI) {
            this.lIIlllIlll1I1l11I1I1I1lllI = GC.world;
            this.Il1lIllIIIIII11l1l1lI.l111IlI1l1lII1III1Il(this.l1lllI1lI1lllIll1Ill11IlI());
            this.lIIII1l1ll11lll1l.clear();
            this.lIll1IlIIIll111lIII1I11.clear();
            this.lII1lIIl1II11II1I.clear();
            this.lll1IIllllI = GC.player.getEntityPos();
            this.I1l1II11l = new ArrayList<>();
            this.Il1lIll111I11lIl11l = new HashMap<>();
            this.llIl1lll1II1Ill1I1llIl = new HashSet<>();
            this.l1I1l11I1ll1IIlllIl11111l11lI();
            this.Il1II1I1l1IIlllllll();
         }

         if (this.walk.isEnabled()
            && InputUtil.isKeyPressed(GC.getWindow(), GC.options.sneakKey.getDefaultKey().getCode())
            && InputUtil.isKeyPressed(GC.getWindow(), GC.options.jumpKey.getDefaultKey().getCode())) {
            this.setToggled(false);
         } else {
            long var2 = System.currentTimeMillis();
            this.lIll1IlIIIll111lIII1I11.values().removeIf(var2x -> var2 > var2x);
            if (this.lII1lIIl1II11II1I.values().removeIf(var2x -> var2 > var2x)) {
               this.lII1l1IIllI++;
            }

            if (var2 - this.l1l1I1IlII1 > 500L) {
               this.l1l1I1IlII1 = var2;
               this.I1l1II11l = this.IllI1I11I1l();
               this.I1I1lIl1I1l();
            }

            this.lIllIII1IIII1Il1III1IlI11();
            this.II11l1IllI111II1l11l1();
            boolean var4 = GC.player.isSprinting() || GC.player.input != null && GC.player.input.getMovementInput().lengthSquared() > 1.0E-4F;
            this.IIll1l1lllIIll1lIll1 = var4 ? 0 : this.IIll1l1lllIIll1lIll1 + 1;
            HandledScreen var5 = this.IllI11Ill1lIIlI1111();
            if (var5 == null) {
               if (this.lIlII11lII1l11I != -1) {
                  this.lI11Il1I1lIII1lIlI11();
               }

               if (!this.walk.isEnabled()) {
                  this.status = this.lIlII11Ill1ll1I1llllIllIlIl1() ? "открывай сундуки — отсортирую" : "открывай сундуки — разложу сам";
               } else if (GC.currentScreen != null) {
                  this.lII11ll111lll1llII1l1I1IlIl1l1();
               } else {
                  this.l11llIlIl1(var2);
               }
            } else {
               if (this.walk.isEnabled() && GC.player.isSprinting()) {
                  GC.player.setSprinting(false);
                  this.log("сундук открыт, а спринт включён — снимаю (Grim MultiActionsC отменил бы клики)");
               }

               this.II1Il11l111II11IIl(var5, var2);
               if (this.I1llI1111IllIlI11Illl1ll1lI == null) {
                  this.status = "чужое меню — жду";
                  this.lII11ll111lll1llII1l1I1IlIl1l1();
               } else {
                  if (this.walk.isEnabled()) {
                     this.lI1l11II1IIIIIIII1 = this.l11l1IIllll1lI1IlIllI1IIIIl1l != null
                           && this.I1llI1111IllIlI11Illl1ll1lI.equals(this.Il11IIIl1Il1lI1I1I1II)
                        ? this.l11l1IIllll1lI1IlIllI1IIIIl1l
                        : Rotation.ItemFilter(this.I1llI1111IllIlI11Illl1ll1lI.toCenterPos(), GC.player.getEyePos());
                     this.II1IlllII1lIllIll = true;
                  }

                  if (!this.l1I1IlllIlI(var5, var2)) {
                     this.status = "жду содержимое сундука";
                  } else {
                     this.l1lll11l1l(var5);
                     if (var5.getScreenHandler().getCursorStack().isEmpty()) {
                        this.lIIIl11llIll1l11IIII1 = 0L;
                     } else if (this.lIIIl11llIll1l11IIII1 == 0L) {
                        this.lIIIl11llIll1l11IIII1 = var2;
                     } else if (var2 - this.lIIIl11llIll1l11IIII1 > 3000L && this.walk.isEnabled()) {
                        this.log("на курсоре " + var5.getScreenHandler().getCursorStack().getName().getString() + " 3 с некуда положить — закрываю сундук");
                        this.lIIIl11llIll1l11IIII1 = 0L;
                        this.l1l1I1I1IIlII1I1 = true;
                        this.I1Il1I1l11I1lI1lI = 0;
                        GC.player.closeHandledScreen();
                        this.IIIII11IlllI1l1llIIIlIlllI1 = Math.max(this.IIIII11IlllI1l1llIIIlIlllI1, var2 + 100L);
                        return;
                     }

                     if (this.llIlI1I1lI1ll1lI == ChestSorter.l1lll11l1l.IIlIl1l111ll1l) {
                        this.IIl1IlII1III1IIl1IIl(var5);
                     } else if (this.lIlII11Ill1ll1I1llllIllIlIl1()) {
                        this.lIIl11l111lIIl1ll(var5);
                     } else if (this.I1Il1I1l11I1lI1lI != 0) {
                        this.I1l11IIlIIIll1l1lI1II(var5);
                     } else if (!var5.getScreenHandler().getCursorStack().isEmpty()) {
                        this.lIll1Il1lll111l11l1I1llllI(var5);
                     } else if (this.llIlI1I1lI1ll1lI == ChestSorter.l1lll11l1l.I1IIlIl1ll1lII111I) {
                        this.MojangApi(var5);
                     } else if (this.llIlI1I1lI1ll1lI == ChestSorter.l1lll11l1l.Illl1l1l1llllIl111Ill) {
                        this.lIIIlI1III1(var5);
                     } else {
                        this.I1lIIII1III1lIlIl1l(var5);
                     }
                  }
               }
            }
         }
      }
   }

   private void IllI1l1l1(BlockPos var1, String var2) {
      this.l1I1IlII11IIIlIII1l1l1Il11l1I.put(var1, var2);
      this.lIll1IlIIIll111lIII1I11.put(var1, System.currentTimeMillis() + 120000L);
      this.I1111lIlll1lI11IIl("пропускаю " + var1.toShortString() + " — " + var2);
      this.log("ПРОПУСК " + var1.toShortString() + " — " + var2);
      if (this.Il1lIll111I11lIl11l.containsKey(var1)) {
         this.I1Il11IlI(
            "skip:" + var1.asLong(),
            "К сундуку «"
               + this.lIlII1lIlIllI1lIIl1IIIIll1l(var1)
               + "» "
               + var1.toShortString()
               + " не попасть ("
               + var2
               + ") — кладу в другой с той же меткой"
         );
      }

      this.l1I1l11I1ll1IIlllIl11111l11lI();
      this.Ill11lllIIlI1111I();
   }

   private void ll1IlIIl1l1lI11lI111l(BlockPos var1) {
      this.lIIII1l1ll11lll1l.remove(var1);
      this.lII1lIIl1II11II1I.remove(var1);
      this.lIll1IlIIIll111lIII1I11.remove(var1);
      if (GC.world != null) {
         BlockPos var2 = this.MovementPacketEvent(var1);
         if (var2 != null) {
            this.lIIII1l1ll11lll1l.remove(var2);
         }
      }
   }

   private boolean PreRenderTickEvent(BlockPos var1) {
      return GC.world.getBlockState(var1).getCollisionShape(GC.world, var1).isEmpty() && GC.world.getFluidState(var1).isEmpty();
   }

   private boolean l1lll11l1l(BlockPos var1, double var2) {
      if (var2 <= 0.0) {
         return false;
      }

      for (PlayerEntity var5 : GC.world.getPlayers()) {
         if (var5 != GC.player && var5.getEntityPos().squaredDistanceTo(Vec3d.ofCenter(var1)) < var2 * var2) {
            return true;
         }
      }

      return false;
   }

   private BlockPos II1Il11l111II11IIl(ItemStack var1, BlockPos var2) {
      if (!this.Il1lIll111I11lIl11l.isEmpty() && !var1.isEmpty()) {
         long var3 = System.currentTimeMillis();
         String var5 = var1.getName().getString().toLowerCase(Locale.ROOT);
         String var6 = Il111IlI1lI1I1IIIl11lll11l1I.II1Il11l111II11IIl(var1.getItem());
         org.zenith.client.modules.impl.player.l1I1IlllIlI var7 = org.zenith.client.modules.impl.player.l1I1IlllIlI.IIIIlIllI1111I1lIl(var1);
         BlockPos var8 = null;
         int var9 = Integer.MAX_VALUE;
         double var10 = Double.MAX_VALUE;

         for (ChestSorter.II1Il11l111II11IIl var13 : this.Il1lIll111I11lIl11l.values()) {
            int var14 = this.II1Il11l111II11IIl(var13, var1, var5, var6, var7);
            if (var14 >= 0
               && var14 <= var9
               && !this.l1IIl11lI(var13.pos(), var3)
               && this.II1Il11l111II11IIl(var13, var2)
               && !this.II1Il11l111II11IIl(var13.pos(), var1)) {
               double var15 = this.lII11l11I1lIl11II11II1Il1lll(var13.pos());
               if (var14 < var9 || var15 < var10) {
                  var9 = var14;
                  var10 = var15;
                  var8 = var13.pos();
               }
            }
         }

         return var8;
      } else {
         return null;
      }
   }

   private BlockPos l1l1llIIl1I1lI() {
      if (this.Il1lIll111I11lIl11l.isEmpty()) {
         return null;
      }

      HashSet var1 = new HashSet();

      for (int var2 = 0; var2 < 36; var2++) {
         ItemStack var3 = GC.player.getInventory().getStack(var2);
         if (this.II1Il11l111II11IIl(var3, var2)) {
            BlockPos var4 = this.ll1l1111ll1llII11llI11llIIII1(var3);
            if (var4 != null) {
               var1.add(var4);
            }
         }
      }

      BlockPos var9 = null;
      double var10 = Double.MAX_VALUE;

      for (BlockPos var6 : var1) {
         double var7 = this.lII11l11I1lIl11II11II1Il1lll(var6);
         if (var7 < var10) {
            var10 = var7;
            var9 = var6;
         }
      }

      if (this.lI1llIII11Illl11 != null
         && var1.contains(this.lI1llIII11Illl11)
         && var9 != null
         && this.lII11l11I1lIl11II11II1Il1lll(this.lI1llIII11Illl11) <= var10 + 2.0) {
         return this.lI1llIII11Illl11;
      }

      this.lI1llIII11Illl11 = var9;
      return var9;
   }

   private Rotation l1l1I1I1II1Il1l1lI(Rotation var1) {
      Rotation var2 = GA.I1IIIII1IIlIIllIlI1I1l1l1lIII();
      Rotation var3 = this.l1I1111Il111lI111I1.l1lll11l1l(var1);
      return var2.equals(var3) ? var3 : var2.II1Il11l111II11IIl(var2.CosmeticsConfig(var3)).Ill1lI1III11I111IlIIl(var2);
   }

   private void llI1lIl1lIll() {
      if (this.I1llI1111IllIlI11Illl1ll1lI != null && !this.ll1lIll1l111lIl1I1IIlIII11l && this.llIlI1I1lI1ll1lI == ChestSorter.l1lll11l1l.ll1lIIllll1ll) {
         this.ll1lIll1l111lIl1I1IIlIII11l = true;
         this.l1IlI1lll(this.I1llI1111IllIlI11Illl1ll1lI);
      }
   }

   private Rotation StoreManager(Rotation var1) {
      Rotation var2 = new Rotation(var1.I1lIlI1lI11I1lIIII(), 14.0F);

      try {
         IPathExecutor var3 = BaritoneAPI.getProvider().getPrimaryBaritone().getPathingBehavior().getCurrent();
         if (var3 != null && var3.getPath() != null) {
            List var4 = var3.getPath().positions();
            int var5 = var3.getPosition();
            if (var5 >= 0 && var5 + 2 < var4.size()) {
               Vec3d var6 = GC.player.getEntityPos();
               BlockPos var7 = (BlockPos)var4.get(var5 + 1);
               double var8 = var7.getX() + 0.5 - var6.x;
               double var10 = var7.getZ() + 0.5 - var6.z;
               if (!(var8 * var8 + var10 * var10 > 0.16) && GC.player.getBlockPos().equals(var7)) {
                  BlockPos var12 = (BlockPos)var4.get(var5 + 2);
                  double var13 = var12.getX() + 0.5 - var6.x;
                  double var15 = var12.getZ() + 0.5 - var6.z;
                  return new Rotation((float)Math.toDegrees(Math.atan2(-var13, var15)), 14.0F);
               } else {
                  return var2;
               }
            } else {
               return var2;
            }
         } else {
            return var2;
         }
      } catch (Throwable var17) {
         return var2;
      }
   }

   private int Il1II11lIII11l11Ill11I1I1I() {
      int var1 = 0;

      for (int var2 = 0; var2 < 36; var2++) {
         ItemStack var3 = GC.player.getInventory().getStack(var2);
         if (ChatReceiveEvent(var3)) {
            var1 += var3.getCount();
         }
      }

      return var1;
   }

   private void II1Il11l111II11IIl(HandledScreen<?> var1, List<Slot> var2) {
      Slot var3 = this.CosmeticsLoader(var2);
      if (var3 != null && this.II1Il11l111II11IIl(var1, var3)) {
         this.ConfigManager(var3);
         int var4 = var3.getStack().getCount();
         this.l1I1IlllIlI(var1, var3, 0, SlotActionType.QUICK_MOVE);
         this.IlIIIIlll11III1 += var4;
         this.lI1IlI111II11l1I1lll1II += var4;
      }
   }

   private int II1Il11l111II11IIl(
      ChestSorter.II1Il11l111II11IIl var1, ItemStack var2, String var3, String var4, org.zenith.client.modules.impl.player.l1I1IlllIlI var5
   ) {
      if (var1.l1Illl1IIl11()) {
         return 4;
      }

      if (var1.ll111I11II1I1Il1IIIIIlIII1() != null) {
         return II1Il11l111II11IIl(var1.ll111I11II1I1Il1IIIIIlIII1().I11l1II1I1()::contains, var2) ? 0 : -1;
      }

      if (var1.ll11llI1l1111llIl1I11() == null) {
         if (var1.ll1IllI11IlIlIl111I1lIl() == var5) {
            return 1;
         } else if (var1.ll1IllI11IlIlIl111I1lIl() == org.zenith.client.modules.impl.player.l1I1IlllIlI.lIIIIIl11IllII) {
            return 3;
         } else {
            return var1.ll1IllI11IlIlIl111I1lIl().III1lII1lI1llIlllIl11lI1I1I1l1(var2) ? 2 : -1;
         }
      } else {
         String var6 = var1.ll11llI1l1111llIl1I11();
         boolean var7 = var6.endsWith("*")
            ? var3.startsWith(var6.substring(0, var6.length() - 1)) || var4.startsWith(var6.substring(0, var6.length() - 1))
            : var6.equals(var3) || var6.equals(var4) || var6.equals(var4.replace('_', ' '));
         return var7 ? 0 : -1;
      }
   }

   private double I11IIlIlII() {
      return GC.player.getBlockInteractionRange() - 0.25;
   }

   private void Animation(BlockPos var1, int var2) {
      this.I1111IllI1.put(var1, var2);
      if (var1.equals(this.Il11I11lll)) {
         this.lIl1lIll1IllIllllIl(var2);
      }

      this.lIlII1I1ll1 = null;
      this.l11I1lIl1lIlll1I1IllllIll1l = 0;
   }

   private void ll1111llIII1IIIlll111II1I11(String var1) {
      if (this.debugLog.isEnabled() && GC.player != null) {
         this.log(
            "=== "
               + var1
               + ": режим "
               + this.mode.IlI1ll1lIIl1().getName()
               + ", из всех рядом "
               + this.allSources.isEnabled()
               + ", скорость "
               + this.speed.IlI1ll1lIIl1().getName()
               + ", ходить "
               + this.walk.isEnabled()
               + ", хотбар беречь "
               + this.keepHotbar.isEnabled()
               + ", радиус "
               + (int)this.radius.IlIIl1IIl1IlI1IIl1Il1()
               + ", игрок "
               + GC.player.getBlockPos().toShortString()
               + ", в памяти сундуков "
               + this.Il1lIllIIIIII11l1l1lI.size()
         );

         for (ChestSorter.II1Il11l111II11IIl var3 : this.Il1lIll111I11lIl11l.values()) {
            this.log(
               "  куда "
                  + var3.pos().toShortString()
                  + " «"
                  + this.lIlII1lIlIllI1lIIl1IIIIll1l(var3.pos())
                  + "»"
                  + (
                     var3.ll111I11II1I1Il1IIIIIlIII1() != null
                        ? " кит, откуда: " + (var3.ll111I11II1I1Il1IIIIIlIII1().Il11lI1IIII1Il11I1II1l111() ? "выбранные" : "отовсюду")
                        : ""
                  )
            );
         }

         for (BlockPos var6 : this.llIl1lll1II1Ill1I1llIl) {
            this.log("  откуда (метка) " + var6.toShortString());
         }

         this.ll1IIl11l11l1II1I11ll1.forEach((var1x, var2) -> this.log("  откуда для китов " + var2 + ": " + var1x.toShortString()));

         for (org.zenith.client.modules.impl.player.l1lll11l1l.II1Il11l111II11IIl var7 : org.zenith.client.modules.impl.player.l1lll11l1l.all()) {
            this.log("  кит «" + var7.name() + "»: " + var7.I11l1II1I1());
         }

         this.log("  сундуков в радиусе " + this.I1l1II11l.size() + ", кандидатов-источников " + this.lI1lIl1IIlI11l11Ill().size());
      }
   }

   private boolean II1llll1l111l11l11Illl1IIlIll() {
      for (int var1 = 0; var1 < 36; var1++) {
         if (PacketEvent(GC.player.getInventory().getStack(var1))) {
            return true;
         }
      }

      return false;
   }

   private static boolean ChatReceiveEvent(ItemStack var0) {
      return !var0.isEmpty() && ((List)BaritoneAPI.getSettings().acceptableThrowawayItems.value).contains(var0.getItem());
   }

   private static boolean lIIl11l111lIIl1ll(ItemStack var0, ItemStack var1) {
      return !var0.isEmpty() && !var1.isEmpty()
         ? var0.getItem() == var1.getItem() && var0.getName().getString().equals(var1.getName().getString())
         : var0.isEmpty() && var1.isEmpty();
   }

   public static final class II1Il11l111II11IIl {
      private final BlockPos IIl1111llI;
      private final org.zenith.client.modules.impl.player.l1I1IlllIlI I1ll1lII11ll11lIlll1II1;
      private final String Il11Il1l1lIl11lIlI11lIl;
      private final org.zenith.client.modules.impl.player.l1lll11l1l.II1Il11l111II11IIl ll1l11I11II111IIlI1;
      private final boolean Il1l1lII11lII1lII1lI;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.IIl1111llI, this.I1ll1lII11ll11lIlll1II1, this.Il11Il1l1lIl11lIlI11lIl, this.ll1l11I11II111IIlI1, this.Il1l1lII11lII1lII1lI);
      }

      public BlockPos pos() {
         return this.IIl1111llI;
      }

      public boolean l1Illl1IIl11() {
         return this.Il1l1lII11lII1lII1lI;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "pos=" + this.IIl1111llI + ", " + "category=" + this.I1ll1lII11ll11lIlll1II1 + ", " + "itemLabel=" + this.Il11Il1l1lIl11lIlI11lIl + ", " + "set=" + this.ll1l11I11II111IIlI1 + ", " + "storage=" + this.Il1l1lII11lII1lII1lI + "]";
      }

      public String ll11llI1l1111llIl1I11() {
         return this.Il11Il1l1lIl11lIlI11lIl;
      }

      public org.zenith.client.modules.impl.player.l1lll11l1l.II1Il11l111II11IIl ll111I11II1I1Il1IIIIIlIII1() {
         return this.ll1l11I11II111IIlI1;
      }

      public org.zenith.client.modules.impl.player.l1I1IlllIlI ll1IllI11IlIlIl111I1lIl() {
         return this.I1ll1lII11ll11lIlll1II1;
      }

      private II1Il11l111II11IIl(
         BlockPos var1,
         org.zenith.client.modules.impl.player.l1I1IlllIlI var2,
         String var3,
         org.zenith.client.modules.impl.player.l1lll11l1l.II1Il11l111II11IIl var4,
         boolean var5
      ) {
         this.IIl1111llI = var1;
         this.I1ll1lII11ll11lIlll1II1 = var2;
         this.Il11Il1l1lIl11lIlI11lIl = var3;
         this.ll1l11I11II111IIlI1 = var4;
         this.Il1l1lII11lII1lII1lI = var5;
      }
   }

   public static final class IllI1l1l1 {
      private final String I1l1II1Il1I1llIl;
      private final String llI1I1l1Ill1l1ll1;
      private final int l1lI111ll1Ill1IIll11;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final String toString() {
         return "IllI1l1l1[" + "key=" + this.I1l1II1Il1I1llIl + ", " + "name=" + this.llI1I1l1Ill1l1ll1 + ", " + "color=" + this.l1lI111ll1Ill1IIll11 + "]";
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.I1l1II1Il1I1llIl, this.llI1I1l1Ill1l1ll1, this.l1lI111ll1Ill1IIll11);
      }

      public String key() {
         return this.I1l1II1Il1I1llIl;
      }

      public int color() {
         return this.l1lI111ll1Ill1IIll11;
      }

      public IllI1l1l1(String var1, String var2, int var3) {
         this.I1l1II1Il1I1llIl = var1;
         this.llI1I1l1Ill1l1ll1 = var2;
         this.l1lI111ll1Ill1IIll11 = var3;
      }

      public String name() {
         return this.llI1I1l1Ill1l1ll1;
      }
   }

   public static final class l1I1IlllIlI {
      private final long lllII1lllIIllIllI;
      private final int l1I1lIIl;
      private final int lI1III1lIIl1l11lII11111I;
      private final boolean I1lIl1llIl1Il;
      private final boolean Il11Il11lIl1l1Il1IIl1;
      private final int I1IllI1llllII1l1;
      private final int lIII1I1IlII;
      private final int l11lIllI11I111lI111III11lll;
      private static final int __avt = 23070;

      public final String remaining() {
         return null;
      }

      public int IIllIlIIIIIl11IllIl1111I1() {
         return this.lIII1I1IlII;
      }

      public int ll1l1IlIII11l11IIIIIlII111ll() {
         return this.l1I1lIIl;
      }

      public boolean Il1l11ll1llll11I11IIl1lI1Il() {
         return this.I1lIl1llIl1Il;
      }

      private l1I1IlllIlI(long var1, int var3, int var4, boolean var5, boolean var6, int var7, int var8, int var9) {
         this.lllII1lllIIllIllI = var1;
         this.l1I1lIIl = var3;
         this.lI1III1lIIl1l11lII11111I = var4;
         this.I1lIl1llIl1Il = var5;
         this.Il11Il11lIl1l1Il1IIl1 = var6;
         this.I1IllI1llllII1l1 = var7;
         this.lIII1I1IlII = var8;
         this.l11lIllI11I111lI111III11lll = var9;
      }

      public int lII1I1Il1IIIlIll11Il111I1l() {
         return this.l11lIllI11I111lI111III11lll;
      }

      public int l1IIIlI11lIllIII() {
         return this.I1IllI1llllII1l1;
      }

      public long checkedAt() {
         return this.lllII1lllIIllIllI;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.lllII1lllIIllIllI, this.l1I1lIIl, this.lI1III1lIIl1l11lII11111I, this.I1lIl1llIl1Il, this.Il11Il11lIl1l1Il1IIl1, this.I1IllI1llllII1l1, this.lIII1I1IlII, this.l11lIllI11I111lI111III11lll);
      }

      public boolean IllII1IllI1I11I() {
         return this.Il11Il11lIl1l1Il1IIl1;
      }

      @Override
      public final String toString() {
         return "l1I1IlllIlI[" + "checkedAt=" + this.lllII1lllIIllIllI + ", " + "taken=" + this.l1I1lIIl + ", " + "remaining=" + this.lI1III1lIIl1l11lII11111I + ", " + "leftover=" + this.I1lIl1llIl1Il + ", " + "waitDest=" + this.Il11Il11lIl1l1Il1IIl1 + ", " + "destsVersion=" + this.I1IllI1llllII1l1 + ", " + "lastTaken=" + this.lIII1I1IlII + ", " + "freeAtMark=" + this.l11lIllI11I111lI111III11lll + "]";
      }

      public int remaining_R1() {
         return this.lI1III1lIIl1l11lII11111I;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   enum l1lll11l1l {
      ll1lIIllll1ll,
      I1IIlIl1ll1lII111I,
      Illl1l1l1llllIl111Ill,
      IIlIl1l111ll1l;

      private static final int __avt = __aetherealVaultGate();

      public static void valueOf(String var0, int var1) {
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class lIIl11l111lIIl1ll {
      private final String l111I1IlIIll1I;
      private final Item l11l1lllIII111III1IllIIlI;
      private final String l11lll1IIllIIIl1l1l1III111I;
      private static final int __avt = 23070;

      public lIIl11l111lIIl1ll(String var1, Item var2, String var3) {
         this.l111I1IlIIll1I = var1;
         this.l11l1lllIII111III1IllIIlI = var2;
         this.l11lll1IIllIIIl1l1l1III111I = var3;
      }

      public Item I11lI1II1() {
         return this.l11l1lllIII111III1IllIIlI;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final String toString() {
         return "lIIl11l111lIIl1ll[" + "key=" + this.l111I1IlIIll1I + ", " + "icon=" + this.l11l1lllIII111III1IllIIlI + ", " + "name=" + this.l11lll1IIllIIIl1l1l1III111I + "]";
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.l111I1IlIIll1I, this.l11l1lllIII111III1IllIIlI, this.l11lll1IIllIIIl1l1l1III111I);
      }

      public String key() {
         return this.l111I1IlIIll1I;
      }

      public String name() {
         return this.l11lll1IIllIIIl1l1l1III111I;
      }
   }
}
