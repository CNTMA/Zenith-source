package org.zenith.base.bot.modules.impl;

import com.darkmagician6.eventapi.EventTarget;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import lombok.Generated;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.EnderChestInventory;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.Full;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.ActionResult.Success;
import net.minecraft.util.ActionResult.SwingSource;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.II1IlllIIl11l;
import org.zenith.Rotation;
import org.zenith.IIl1III1I1IlllI1IlIllII1l1lIll;
import org.zenith.IlIll11I1lll1II1llI1I1II;
import org.zenith.l1Il1I1I1I1I1l1l1llI111I;
import org.zenith.lIlIIlI1IlllI11;
import org.zenith.ll11lIllIlI1IlI1I111111IlIlIll;
import org.zenith.ModeSetting;
import org.zenith.base.bot.client.BotRctService;
import org.zenith.base.bot.modules.api.BotModule;
import org.zenith.base.bot.net.BotPlayHandler;
import org.zenith.base.bot.world.BotInteractionManager;
import org.zenith.base.bot.world.BotPlayer;
import org.zenith.base.bot.world.BotRaytracing;
import org.zenith.base.bot.world.BotWorld;
import org.zenith.client.modules.impl.player.WarpFarm;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "BotAutoMine", category = ModuleCategory.PLAYER, description = "module.botautomine.description")
@Allow2Generation(level = GenerationLevel.FAST)
public class BotAutoMine extends BotModule {
   private static final int MINE_DATA_COOLDOWN_TICKS = 40;
   private static final int ROUTE_REFRESH_TICKS = 10;
   private static final ll11lIllIlI1IlI1I111111IlIlIll.IllI1l1l1 MOVE_PATH_SETTINGS = new ll11lIllIlI1IlI1I111111IlIlIll.IllI1l1l1(
      30000, 192, 100, 130, false, true, ll11lIllIlI1IlI1I111111IlIlIll.l1I1IlllIlI.wZ
   );
   private static final Set<Item> BUYER_ITEMS = Set.of(
      Items.REDSTONE,
      Items.QUARTZ,
      Items.DIAMOND,
      Items.ENDER_PEARL,
      Items.END_STONE,
      Items.LAPIS_LAZULI,
      Items.IRON_INGOT,
      Items.GOLD_INGOT,
      Items.GOLD_NUGGET,
      Items.OBSIDIAN,
      Items.NETHER_BRICK,
      Items.NETHER_BRICKS,
      Items.COAL
   );
   private final ModeSetting mineMode = new ModeSetting(
      "module.autoMine.mineMode", "module.autoMine.mineMode.desc", "module.autoMine.modeNormal", "module.autoMine.modeNether", "module.autoMine.modeCombined"
   );
   public static final int airBlocks = 600;
   private final Set<BlockPos> skippedBlocks = new HashSet<>();
   private IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl selectedMine;
   private BlockPos nextRouteBlock;
   private int mineDataCooldown;
   private boolean combinedMineSwitched;
   private ll11lIllIlI1IlI1I111111IlIlIll.lIIl11l111lIIl1ll cachedRoute;
   private BlockPos routeTarget;
   private int routeRefreshTicks;
   private BotWorld world;
   private BotPlayer player;
   private BotInteractionManager interaction;
   private Rotation rotation;
   private static final Comparator<BotAutoMine.BreakCandidate> BREAK_CANDIDATE_ORDER = Comparator.comparingInt(BotAutoMine.BreakCandidate::drillCoverage)
      .reversed()
      .thenComparingDouble(BotAutoMine.BreakCandidate::distanceSquared);
   private static final int __avt = __aetherealVaultGate();

   private List<BotAutoMine.BlockMine> getBlocksInZone(BlockPos var1, BlockPos var2) {
      ArrayList var3 = new ArrayList();
      int var4 = Math.min(var1.getX(), var2.getX());
      int var5 = Math.max(var1.getX(), var2.getX());
      int var6 = Math.min(var1.getY(), var2.getY());
      int var7 = Math.max(var1.getY(), var2.getY());
      int var8 = Math.min(var1.getZ(), var2.getZ());
      int var9 = Math.max(var1.getZ(), var2.getZ());

      for (int var10 = var4; var10 <= var5; var10++) {
         for (int var11 = var6; var11 <= var7; var11++) {
            for (int var12 = var8; var12 <= var9; var12++) {
               BlockPos var13 = new BlockPos(var10, var11, var12);
               var3.add(new BotAutoMine.BlockMine(var13, this.world.getBlockState(var13)));
            }
         }
      }

      return var3;
   }

   private void applyInput(boolean var1) {
      if (this.player != null) {
         IlIll11I1lll1II1llI1I1II.II1Il11l111II11IIl(this.player.input, var1 ? 1.0F : 0.0F);
         IlIll11I1lll1II1llI1I1II.l1I1IlllIlI(this.player.input, 0.0F);
         boolean var2 = var1
            && this.nextRouteBlock != null
            && this.world != null
            && WarpFarm.II1Il11l111II11IIl(this.world, this.nextRouteBlock, this.player.getY());
         this.player.input.playerInput = new PlayerInput(var1, false, false, false, var2, false, var1);
      }
   }

   private void displayMineDistance(IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl var1) {
      this.bot().systemMessage(String.valueOf(this.getMineDistance(var1)));
   }

   private boolean hasLoadedMineBlocks(IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl var1) {
      for (BlockPos var3 : BlockPos.iterate(
         var1.lIl1IllII111l111IIIllllll1l1(),
         var1.lI111Il1l1Il(),
         var1.l1llI11IIllII1l1IlII(),
         var1.IIIl11Illl1l11III1(),
         var1.l1ll11ll1III1l1llI(),
         var1.lllIIllllllIIlI1I1()
      )) {
         if (this.world.isChunkLoaded(var3) && !this.world.getBlockState(var3).isAir()) {
            return true;
         }
      }

      return false;
   }

   private BotRctService rct() {
      return this.bot().getRct();
   }

   private boolean isStaticMineable(BotAutoMine.BlockMine var1) {
      BlockState var2 = var1.state();
      return !var2.isAir() && var2.getFluidState().isEmpty() && var2.getHardness(this.world, var1.pos()) >= 0.0F && !var2.isOf(Blocks.OBSIDIAN);
   }

   private List<BotAutoMine.BlockMine> onTeleportation() {
      if (this.rct().isActive()) {
         return null;
      }

      if (this.rct().currentAnarchyHere() == -1) {
         this.reconnectToRandomAnarchy();
         return null;
      }

      if (this.isWaitingForMineData()) {
         return null;
      }

      if (this.mineMode.lIl11IlII1Ill111llIll("module.autoMine.modeCombined")) {
         return this.selectCombinedMine();
      }

      this.combinedMineSwitched = false;
      this.selectedMine = null;
      IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl var1 = IIl1III1I1IlllI1IlIllII1l1lIll.llI1lIII(
         this.mineMode.lIl11IlII1Ill111llIll("module.autoMine.modeNether")
      );
      if (IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl(var1, this.world) && !(this.getMineDistance(var1) > 25.0)) {
         return this.getAvailableMine(var1);
      }

      this.handleWarpTp();
      return null;
   }

   private boolean onMove(List<BotAutoMine.BlockMine> var1) {
      BlockPos var2 = this.findBestMovingTarget(var1);
      if (var2 == null) {
         return false;
      }

      if (!var2.equals(this.routeTarget) || --this.routeRefreshTicks <= 0) {
         this.routeTarget = var2;
         this.routeRefreshTicks = 10;
         this.cachedRoute = ll11lIllIlI1IlI1I111111IlIlIll.II1Il11l111II11IIl(this.world, this.player.getBlockPos(), var2, MOVE_PATH_SETTINGS).orElse(null);
      }

      ll11lIllIlI1IlI1I111111IlIlIll.lIIl11l111lIIl1ll var3 = this.cachedRoute;
      this.nextRouteBlock = var3 == null ? (!this.player.isOnGround() ? var2 : null) : var3.I1lll11Il1l1lIllIll(this.player.getEntityPos());
      if (this.nextRouteBlock == null) {
         return false;
      }

      Vec3d var4 = this.player.getCameraPosVec(1.0F);
      Vec3d var5 = ll11lIllIlI1IlI1I111111IlIlIll.II1l11Il1I1I(this.nextRouteBlock);
      Rotation var6 = Rotation.ItemFilter(new Vec3d(var5.x, var4.y, var5.z), var4);
      Rotation var7 = this.rotation
         .II1Il11l111II11IIl(this.rotation.CosmeticsConfig(var6))
         .IlII1lII1lIIIll((float)lIlIIlI1IlllI11.UserSearchApi(-5.0, 5.0), (float)lIlIIlI1IlllI11.UserSearchApi(-5.0, 5.0));
      this.setRotation(var7);
      return true;
   }

   private boolean isBuyerResource(ItemStack var1) {
      return !var1.isEmpty() && BUYER_ITEMS.contains(var1.getItem());
   }

   private void onBreak(List<BotAutoMine.BlockMine> var1) {
      ItemStack var2 = this.player.getMainHandStack();
      if (II1IlllIIl11l.PacketEvent(var2) && var2.getMaxDamage() - var2.getDamage() >= 30) {
         ArrayList var3 = new ArrayList();

         for (BotAutoMine.BlockMine var5 : var1) {
            if (this.isStaticMineable(var5)) {
               var3.add(var5.pos());
            }
         }

         this.skippedBlocks.clear();

         for (int var6 = 0; var6 < 6; var6++) {
            BotAutoMine.BreakTarget var7 = this.findBestBreakTarget(var3);
            if (var7 == null) {
               break;
            }

            this.grimSuperBypass(0.0, var7.rotation());
            if (this.interaction.updateBlockBreakingProgress(var7.hitResult().getBlockPos(), var7.hitResult().getSide())) {
               this.skipDrillArea(var7.hitResult().getBlockPos());
            }
         }
      }
   }

   private void useItem(Hand var1) {
      if (this.interaction.interactItem(this.player, var1) instanceof Success var3 && var3.swingSource() == SwingSource.CLIENT) {
         this.player.swingHand(var1);
      }
   }

   private List<BotAutoMine.BlockMine> getArena(IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl var1) {
      return this.getBlocksInZone(
         new BlockPos(var1.lIl1IllII111l111IIIllllll1l1(), var1.lI111Il1l1Il(), var1.l1llI11IIllII1l1IlII()),
         new BlockPos(var1.IIIl11Illl1l11III1(), var1.l1ll11ll1III1l1llI(), var1.lllIIllllllIIlI1I1())
      );
   }

   private double getMineDistance(IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl var1) {
      double var2 = (var1.lIl1IllII111l111IIIllllll1l1() + var1.IIIl11Illl1l11III1() + 1.0) * 0.5;
      double var4 = (var1.l1llI11IIllII1l1IlII() + var1.lllIIllllllIIlI1I1() + 1.0) * 0.5;
      double var6 = Math.abs(this.player.getX() - var2);
      double var8 = Math.abs(this.player.getZ() - var4);
      return Math.hypot(var6, var8);
   }

   private List<BotAutoMine.BlockMine> selectCombinedMine() {
      IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl var1 = IIl1III1I1IlllI1IlIllII1l1lIll.llI1lIII(false);
      IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl var2 = IIl1III1I1IlllI1IlIllII1l1lIll.llI1lIII(true);
      if (!IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl(var1, this.world) && !IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl(var2, this.world)) {
         this.handleWarpTp();
         return null;
      }

      List var3 = this.getArena(var1);
      List var4 = this.getArena(var2);
      boolean var5 = this.isMineAvailable(var3);
      boolean var6 = this.isMineAvailable(var4);
      if (this.selectedMine != null) {
         if (this.getMineDistance(this.selectedMine) > 25.0) {
            this.handleWarpTp();
            return null;
         }

         boolean var7 = this.selectedMine.equals(var2);
         if (var7 && var6) {
            return var4;
         }

         if (!var7 && var5) {
            return var3;
         }

         if (this.combinedMineSwitched) {
            this.reconnectToRandomAnarchy();
            return null;
         }
      }

      if (!var5 && !var6) {
         IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl var10 = this.selectedMine == null ? var1 : this.selectedMine;
         if (IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl(var10, this.world) && !(this.getMineDistance(var10) > 25.0)) {
            this.reconnectToRandomAnarchy();
            return null;
         } else {
            this.handleWarpTp();
            return null;
         }
      } else {
         IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl var9 = this.selectedMine;
         boolean var8 = var6 && (!var5 || this.getFillPercentage(var4) > this.getFillPercentage(var3));
         this.selectedMine = var8 ? var2 : var1;
         if (!this.selectedMine.equals(var9)) {
            this.combinedMineSwitched = var9 != null;
            this.sendWarpCommand();
            return null;
         } else {
            return var8 ? var4 : var3;
         }
      }
   }

   private void onDrop() {
      BotPlayHandler var1 = this.handler();
      Text var2 = var1.getCurrentScreenTitle();
      if (var2 != null && var2.getString().toLowerCase(Locale.ROOT).contains("для продажи")) {
         if (this.player.currentScreenHandler instanceof GenericContainerScreenHandler var3) {
            if (this.moveBuyerResources()) {
               int var5 = this.getContainerSlotCount(var3);
               if (var5 > 0) {
                  this.clickSlot(var5 - 1, 0, SlotActionType.QUICK_MOVE);
               }
            }

            Slot var6 = this.findTrashSlot();
            if (var6 != null) {
               this.clickSlot(var6.id, 1, SlotActionType.THROW);
            }
         }
      } else {
         if (this.player.age % 40 == 0) {
            var1.sendCommand("buyer");
         }
      }
   }

   private long countAirBlocks(List<BotAutoMine.BlockMine> var1) {
      return var1.stream().filter(var0 -> var0.state().isAir()).count();
   }

   private BotAutoMine.BreakTarget findBestBreakTarget(List<BlockPos> var1) {
      Vec3d var2 = this.player.getCameraPosVec(1.0F);
      double var3 = this.player.getBlockInteractionRange();
      double var5 = 5.4;
      HashSet var7 = new HashSet();

      for (BlockPos var9 : var1) {
         if (!this.skippedBlocks.contains(var9)) {
            var7.add(var9);
         }
      }

      ArrayList var15 = new ArrayList();
      Mutable var16 = new Mutable();

      for (BlockPos var11 : var7) {
         if (this.isWithinMineRange(var11, var2, var5, var3)) {
            var15.add(
               new BotAutoMine.BreakCandidate(var11, this.countDrillCoverage(var11, var7, var16), IIl1III1I1IlllI1IlIllII1l1lIll.l1lll11l1l(var2, var11))
            );
         }
      }

      var15.sort(BREAK_CANDIDATE_ORDER);

      for (BotAutoMine.BreakCandidate var18 : var15) {
         BlockPos var12 = var18.pos();
         Rotation var13 = this.rotation
            .II1Il11l111II11IIl(this.rotation.CosmeticsConfig(Rotation.ItemFilter(var12.toCenterPos(), var2)));
         BlockHitResult var14 = BotRaytracing.rayTracePos(
            this.world, this.player, var2, var13, var3, var1x -> var1x != null && var12.equals(var1x.getBlockPos())
         );
         if (var14 != null && var14.getType() != Type.MISS) {
            return new BotAutoMine.BreakTarget(var13, var14, var18.drillCoverage(), var18.distanceSquared());
         }
      }

      return null;
   }

   private boolean isPlayerInventorySlot(Slot var1) {
      if (this.player.currentScreenHandler instanceof GenericContainerScreenHandler var2) {
         int var4 = this.getContainerSlotCount(var2);
         return var1.inventory == this.player.getInventory() || var1.id >= var4 && var1.id < var4 + 36;
      } else {
         return var1.inventory == this.player.getInventory() && var1.id >= 9 && var1.id <= 44;
      }
   }

   private IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl getExpectedMineBounds() {
      return this.mineMode.lIl11IlII1Ill111llIll("module.autoMine.modeCombined") && this.selectedMine != null
         ? this.selectedMine
         : IIl1III1I1IlllI1IlIllII1l1lIll.llI1lIII(this.mineMode.lIl11IlII1Ill111llIll("module.autoMine.modeNether"));
   }

   private boolean hasReachableBlockByHeight(List<BotAutoMine.BlockMine> var1) {
      int var2 = MathHelper.floor(this.player.getEyeY() + this.player.getBlockInteractionRange() - 1.0);
      return var1.stream().anyMatch(var1x -> !var1x.state().isAir() && !var1x.state().isOf(Blocks.OBSIDIAN) && var1x.pos().getY() <= var2);
   }

   @Generated
   public ModeSetting getMineMode() {
      return this.mineMode;
   }

   private boolean isTrash(ItemStack var1) {
      return !var1.isEmpty() && !var1.isOf(Items.PLAYER_HEAD) && !var1.isOf(Items.TRIPWIRE_HOOK) && !this.isBuyerResource(var1)
         ? var1.getItem() instanceof BlockItem var2 && !IIl1III1I1IlllI1IlIllII1l1lIll.I1lIIII1III1lIlIl1l(var2.getBlock())
         : false;
   }

   private boolean isMineable(BotAutoMine.BlockMine var1) {
      return !this.skippedBlocks.contains(var1.pos()) && this.isStaticMineable(var1);
   }

   private void setRotation(Rotation var1) {
      this.rotation = var1;
      this.player.setYaw(MathHelper.wrapDegrees(var1.I1lIlI1lI11I1lIIII()));
      this.player.setPitch(MathHelper.clamp(var1.lIl11l1I1lllI1I1l(), -90.0F, 90.0F));
   }

   private void skipDrillArea(BlockPos var1) {
      for (BlockPos var3 : BlockPos.iterate(var1.add(-1, -1, -1), var1.add(1, 1, 1))) {
         this.skippedBlocks.add(var3.toImmutable());
      }
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         this.selectedMine = null;
         this.nextRouteBlock = null;
         this.mineDataCooldown = 0;
         this.combinedMineSwitched = false;
         this.skippedBlocks.clear();
         this.cachedRoute = null;
         this.routeTarget = null;
         super.onEnable();
      } else {
         throw new IllegalStateException();
      }
   }

   private boolean isMineAvailable(List<BotAutoMine.BlockMine> var1) {
      return var1.size() - this.countAirBlocks(var1) < 600L ? false : !this.player.isOnGround() || this.hasReachableBlockByHeight(var1);
   }

   private void clickSlot(int var1, int var2, SlotActionType var3) {
      this.interaction.clickSlot(this.player.currentScreenHandler.syncId, var1, var2, var3, this.player);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         this.bindContext();
         this.applyInput(false);
         super.onDisable();
      } else {
         throw new IllegalStateException();
      }
   }

   private int getContainerSlotCount(GenericContainerScreenHandler var1) {
      return Math.min(var1.getInventory().size(), Math.max(0, this.player.currentScreenHandler.slots.size() - 36));
   }

   private Slot findTrashSlot() {
      return this.player
         .currentScreenHandler
         .slots
         .stream()
         .filter(this::isPlayerInventorySlot)
         .filter(var1 -> this.isTrash(var1.getStack()))
         .findFirst()
         .orElse(null);
   }

   private boolean isWaitingForMineData() {
      if (this.player.age >= 40 && this.mineDataCooldown <= 0) {
         return false;
      }

      if (this.hasLoadedMineBlocks(this.getExpectedMineBounds())) {
         this.mineDataCooldown = 0;
         return false;
      }

      if (this.mineDataCooldown > 0) {
         this.mineDataCooldown--;
      }

      return true;
   }

   private void bindContext() {
      this.world = this.world();
      this.player = this.player();
      this.interaction = this.interaction();
   }

   public void handleWarpTp() {
      if (this.player.age % 60 == 0) {
         this.sendWarpCommand();
      }
   }

   private boolean moveBuyerResources() {
      boolean var1 = false;
      int var2 = 0;

      for (Slot var4 : this.player.currentScreenHandler.slots) {
         if (this.isPlayerInventorySlot(var4) && this.isBuyerResource(var4.getStack())) {
            if (var2 > 5) {
               break;
            }

            this.clickSlot(var4.id, 0, SlotActionType.QUICK_MOVE);
            var2++;
            var1 = true;
         }
      }

      return var1;
   }

   private void getExpectedMineBounds(Hand var1) {
   }

   private BlockPos findBestMovingTarget(List<BotAutoMine.BlockMine> var1) {
      Vec3d var2 = this.player.getCameraPosVec(1.0F);
      double var3 = this.player.getBlockInteractionRange();
      BlockPos var5 = null;
      double var6 = Double.MAX_VALUE;

      for (BotAutoMine.BlockMine var9 : var1) {
         if (this.isMineable(var9) && !(Math.abs(var9.pos().getY() + 0.5 - var2.y) > var3)) {
            double var10 = var9.pos().getX() + 0.5 - var2.x;
            double var12 = var9.pos().getZ() + 0.5 - var2.z;
            double var14 = var10 * var10 + var12 * var12;
            if (var14 < var6) {
               var5 = var9.pos();
               var6 = var14;
            }
         }
      }

      return var5 != null ? new BlockPos(var5.getX(), this.player.getBlockY(), var5.getZ()) : null;
   }

   private double getFillPercentage(List<BotAutoMine.BlockMine> var1) {
      return var1.isEmpty() ? 0.0 : 1.0 - (double)this.countAirBlocks(var1) / var1.size();
   }

   private void grimSuperBypass(double var1, Rotation var3) {
      this.handler()
         .sendPacket(
            new Full(
               this.player.getX(),
               this.player.getY() + var1,
               this.player.getZ(),
               var3.I1lIlI1lI11I1lIIII(),
               var3.lIl11l1I1lllI1I1l(),
               this.player.isOnGround(),
               this.player.horizontalCollision
            )
         );
   }

   private int countDrillCoverage(BlockPos var1, Set<BlockPos> var2, Mutable var3) {
      int var4 = 0;

      for (int var5 = -1; var5 <= 1; var5++) {
         for (int var6 = -1; var6 <= 1; var6++) {
            for (int var7 = -1; var7 <= 1; var7++) {
               if (var2.contains(var3.set(var1, var5, var6, var7))) {
                  var4++;
               }
            }
         }
      }

      return var4;
   }

   private void reconnectToRandomAnarchy() {
      this.selectedMine = null;
      this.nextRouteBlock = null;
      this.mineDataCooldown = 0;
      this.combinedMineSwitched = false;
      this.skippedBlocks.clear();
      int var1 = this.rct().currentAnarchyHere();

      int var2;
      do {
         var2 = ThreadLocalRandom.current().nextInt(1, 64);
      } while (var2 == var1 || var2 == 2 || var2 == 17 || var2 == 33 || var2 == 49);

      this.rct().reconnect(var2);
   }

   private List<BotAutoMine.BlockMine> getAvailableMine(IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl var1) {
      List var2 = this.getArena(var1);
      if (!this.isMineAvailable(var2)) {
         this.reconnectToRandomAnarchy();
         return null;
      } else {
         return var2;
      }
   }

   @EventTarget
   public void onBotUpdate(l1Il1I1I1I1I1l1l1llI111I var1) {
      this.world = var1.getWorld();
      this.player = var1.getPlayer();
      BotPlayHandler var2 = this.handler();
      this.interaction = var2 == null ? null : var2.getInteractionManager();
      if (this.world != null && this.player != null && this.interaction != null && var2 != null) {
         this.rotation = new Rotation(this.player.getYaw(), this.player.getPitch());
         this.nextRouteBlock = null;
         List var3 = this.onTeleportation();
         boolean var4 = false;
         if (var3 != null) {
            this.onRepair();
            if (!this.isEnabled()) {
               return;
            }

            this.onDrop();
            this.onBreak(var3);
            var4 = this.onMove(var3);
            if (!var4) {
               this.setRotation(
                  this.rotation
                     .IlII1lII1lIIIll((float)lIlIIlI1IlllI11.UserSearchApi(-5.0, 5.0), (float)lIlIIlI1IlllI11.UserSearchApi(-5.0, 5.0))
               );
            }
         }

         this.applyInput(var4 && !this.rct().isActive());
      }
   }

   private boolean isWithinMineRange(BlockPos var1, Vec3d var2, double var3, double var5) {
      Vec3d var7 = var1.toCenterPos();
      return Math.abs(var7.x - var2.x) <= var3 && Math.abs(var7.y - var2.y) <= var5 && Math.abs(var7.z - var2.z) <= var3;
   }

   private void sendWarpCommand() {
      boolean var1 = this.mineMode.lIl11IlII1Ill111llIll("module.autoMine.modeCombined")
         ? IIl1III1I1IlllI1IlIllII1l1lIll.llI1lIII(true).equals(this.selectedMine)
         : this.mineMode.lIl11IlII1Ill111llIll("module.autoMine.modeNether");
      this.handler().sendCommand(var1 ? "warp mine2" : "warp mine");
      this.mineDataCooldown = 20;
   }

   public void onRepair() {
      if (this.player.age % 20 == 0) {
         ItemStack var1 = this.player.getMainHandStack();
         if (II1IlllIIl11l.PacketEvent(var1) && var1.getMaxDamage() - var1.getDamage() < 30) {
            if (this.player.getStackInHand(Hand.OFF_HAND).isOf(Items.EXPERIENCE_BOTTLE)) {
               this.useItem(Hand.OFF_HAND);
            } else {
               Slot var2 = this.player
                  .currentScreenHandler
                  .slots
                  .stream()
                  .filter(var0 -> var0.getStack().isOf(Items.EXPERIENCE_BOTTLE))
                  .max(Comparator.comparingInt(var0 -> var0.id))
                  .orElse(null);
               if (var2 == null) {
                  this.bot().systemMessage("AutoMine: в хотбаре закончились пузырьки опыта");
                  this.toggle();
               } else if (var2.inventory instanceof PlayerInventory || var2.inventory instanceof EnderChestInventory) {
                  this.clickSlot(var2.id, 40, SlotActionType.SWAP);
               }
            }
         }
      }
   }

   public static final class BlockMine {
      private final BlockPos pos;
      private final BlockState state;
      private static final int __avt = 23070;

      @Override
      public final String toString() {
         return "BlockMine[" + "pos=" + this.pos + ", " + "state=" + this.state + "]";
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private BlockMine(BlockPos var1, BlockState var2) {
         this.pos = var1;
         this.state = var2;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.pos, this.state);
      }
   }

   public static final class BreakCandidate {
      private final BlockPos pos;
      private final int drillCoverage;
      private final double distanceSquared;
      private static final int __avt = 23070;

      private BreakCandidate(BlockPos var1, int var2, double var3) {
         this.pos = var1;
         this.drillCoverage = var2;
         this.distanceSquared = var3;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.pos, this.drillCoverage, this.distanceSquared);
      }

      @Override
      public final String toString() {
         return "BreakCandidate[" + "pos=" + this.pos + ", " + "drillCoverage=" + this.drillCoverage + ", " + "distanceSquared=" + this.distanceSquared + "]";
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class BreakTarget {
      private final Rotation rotation;
      private final BlockHitResult hitResult;
      private final int drillCoverage;
      private final double distanceSquared;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.rotation, this.hitResult, this.drillCoverage, this.distanceSquared);
      }

      private BreakTarget(Rotation var1, BlockHitResult var2, int var3, double var4) {
         this.rotation = var1;
         this.hitResult = var2;
         this.drillCoverage = var3;
         this.distanceSquared = var4;
      }

      @Override
      public final String toString() {
         return "BreakTarget[" + "rotation=" + this.rotation + ", " + "hitResult=" + this.hitResult + ", " + "drillCoverage=" + this.drillCoverage + ", " + "distanceSquared=" + this.distanceSquared + "]";
      }
   }
}
