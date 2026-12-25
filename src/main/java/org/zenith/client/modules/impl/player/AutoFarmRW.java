package org.zenith.client.modules.impl.player;

import baritone.api.BaritoneAPI;
import baritone.api.IBaritone;
import baritone.api.Settings;
import baritone.api.Settings.Setting;
import baritone.api.pathing.goals.Goal;
import baritone.api.pathing.goals.GoalBlock;
import baritone.api.pathing.goals.GoalGetToBlock;
import baritone.api.process.IBaritoneProcess;
import baritone.api.process.PathingCommand;
import baritone.api.process.PathingCommandType;
import baritone.api.utils.Rotation;
import baritone.api.utils.RotationUtils;
import baritone.api.utils.input.Input;
import com.darkmagician6.eventapi.EventTarget;
import texture2.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.regex.Pattern;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Disconnect;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.CropBlock;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.ItemEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.network.packet.s2c.play.ProfilelessChatMessageS2CPacket;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.World;
import org.zenith.I111Ill1lIllIIIl;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.IlI11lIIlIl1Il1I1lI;
import org.zenith.NumberSetting;
import org.zenith.Module;
import org.zenith.BooleanSetting;
import org.zenith.PlayerTickEvent;
import org.zenith.Globals;
import org.zenith.PacketEvent;
import org.zenith.client.modules.impl.misc.AutoTool;

@ModuleInfo(name = "AutoFarmRW", category = ModuleCategory.PLAYER, description = "module.autofarmrw.description")
public final class AutoFarmRW extends Module {
   public static final AutoFarmRW l1111lIlIl1llIl1IIlIl1I = new AutoFarmRW();
   private static final long lI1lIlIlI11l1Il111111lllI1 = 30000L;
   private static final long l1Il1Ill11I = 15000L;
   private static final long lIIIl1II1lI1ll1ll11llII1 = 10000L;
   private static final int IllIIll1I11ll11l = 8;
   private static final int I111I1II1l1II1lllll = 8;
   private static final Set<Item> llIl11ll11 = Set.of(
      Items.WHEAT, Items.BEETROOT, Items.CARROT, Items.POTATO, Items.PUMPKIN, Items.MELON, Items.MELON_SLICE, Items.WHEAT_SEEDS, Items.BEETROOT_SEEDS
   );
   private final NumberSetting sellInterval = new NumberSetting(
      "module.autoFarmRW.sellInterval", 180.0F, 30.0F, 600.0F, 15.0F, "module.autoFarmRW.sellInterval.desc", "с"
   );
   private final NumberSetting warpDelay = new NumberSetting(
      "module.autoFarmRW.warpDelay", 8.0F, 3.0F, 30.0F, 1.0F, "module.autoFarmRW.warpDelay.desc", "с"
   );
   private final NumberSetting radius2 = new NumberSetting(
      "module.autoFarmRW.radius", 48.0F, 16.0F, 96.0F, 8.0F, "module.autoFarmRW.radius.desc", ""
   );
   private final BooleanSetting sellWhenFull = new BooleanSetting("module.autoFarmRW.sellWhenFull", "module.autoFarmRW.sellWhenFull.desc", true);
   private final AutoFarmRW.HarvestProcess lI1llI11l = new AutoFarmRW.HarvestProcess();
   private final AutoFarmRW.IllI1l1l1 III1lIlII1IIl1I1Il1IllI = new AutoFarmRW.IllI1l1l1();
   private final IlI11lIIlIl1Il1I1lI IlIll1lIll1lIIl11Il11l = new IlI11lIIlIl1Il1I1lI();
   private final IlI11lIIlIl1Il1I1lI II11I1IlI1 = new IlI11lIIlIl1Il1I1lI();
   private AutoFarmRW.l1I1IlllIlI IlIlI1llIlIIl1l11II1Ill1Ill1Il = AutoFarmRW.l1I1IlllIlI.I1I1Il1I1lIl1ll1IllllIlIlIll11;
   private long lIllIll1lI11l;
   private World IIl1I11l11II11lllIl111I;
   private BlockPos center;
   private static final int __avt = __aetherealVaultGate();

   public static boolean II1Il11l111II11IIl(BlockPos var0, BlockPos var1, int var2) {
      if (var0 != null && var1 != null && var2 >= 0) {
         long var3 = (long)var1.getX() - var0.getX();
         long var5 = (long)var1.getZ() - var0.getZ();
         return var3 * var3 + var5 * var5 <= (long)var2 * var2 && Math.abs((long)var1.getY() - var0.getY()) <= 8L;
      } else {
         return false;
      }
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         this.reset();
         super.onDisable();
      } else {
         throw new IllegalStateException();
      }
   }

   private void reset() {
      this.lI1llI11l.close();
      this.III1lIlII1IIl1I1Il1IllI.reset();
      this.IlIlI1llIlIIl1l11II1Ill1Ill1Il = AutoFarmRW.l1I1IlllIlI.I1I1Il1I1lIl1ll1IllllIlIlIll11;
      this.lIllIll1lI11l = 0L;
      this.IIl1I11l11II11lllIl111I = null;
      this.center = null;
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (var1.Ill1ll1I11l1lllIIl() && this.IlIlI1llIlIIl1l11II1Ill1Ill1Il == AutoFarmRW.l1I1IlllIlI.Il1I111l11) {
         if (var1.lII11l1II11lllI111I1l1I1l1() instanceof PlayerPositionLookS2CPacket) {
            this.III1lIlII1IIl1I1Il1IllI.ll1IlIIl1l1lI11lI111l(l1I1lII1llI1Il1I11lII1lll());
         } else if (var1.lII11l1II11lllI111I1l1I1l1() instanceof GameMessageS2CPacket var2) {
            this.III1lIlII1IIl1I1Il1IllI.I1lIIII1III1lIlIl1l(var2.content().getString(), l1I1lII1llI1Il1I11lII1lll());
         } else if (var1.lII11l1II11lllI111I1l1I1l1() instanceof ProfilelessChatMessageS2CPacket var3) {
            this.III1lIlII1IIl1I1Il1IllI.I1lIIII1III1lIlIl1l(var3.chatType().applyChatDecoration(var3.message()).getString(), l1I1lII1llI1Il1I11lII1lll());
         }
      }
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         super.onEnable();
         if (this.isEnabled()) {
            this.reset();
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private AutoFarmRW() {
      ClientPlayConnectionEvents.DISCONNECT.register((Disconnect)(var1, var2) -> var2.execute(() -> {
         if (this.isEnabled()) {
            this.setToggled(false);
         }
      }));
   }

   public static boolean isHarvesting() {
      return l1111lIlIl1llIl1IIlIl1I.isEnabled()
         && l1111lIlIl1llIl1IIlIl1I.IlIlI1llIlIIl1l11II1Ill1Ill1Il == AutoFarmRW.l1I1IlllIlI.IlIlII1I11ll1IIl1ll1IIllI1I1l
         && l1111lIlIl1llIl1IIlIl1I.lI1llI11l.isHarvesting()
         && GC.currentScreen == null;
   }

   private static long l1I1lII1llI1Il1I11lII1lll() {
      return System.nanoTime() / 1000000L;
   }

   private void ButtonSetting(String var1) {
      I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI("AutoFarmRW: " + var1);
      this.setToggled(false);
   }

   private void III1IlI11IIl() {
      this.IlIll1lIll1lIIl11Il11l.reset();
      this.II11I1IlI1.reset();
      GC.player.networkHandler.sendChatCommand("sellfarm");
   }

   private static boolean I1l11l1I1I11I1I1IIll1Il1() {
      return GC.currentScreen == null
         && GC.getOverlay() == null
         && GC.player.currentScreenHandler == GC.player.playerScreenHandler
         && GC.player.currentScreenHandler.getCursorStack().isEmpty();
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (GC.player != null && GC.world != null && GC.interactionManager != null && GC.getNetworkHandler() != null) {
         if (!GC.player.isAlive()) {
            this.ButtonSetting("сбор остановлен — игрок погиб");
         } else {
            switch (this.IlIlI1llIlIIl1l11II1Ill1Ill1Il) {
               case I1I1Il1I1lIl1ll1IllllIlIlIll11:
                  if (!I1l11l1I1I11I1I1IIll1Il1()) {
                     return;
                  }

                  BaritoneAPI.getProvider().getPrimaryBaritone().getPathingBehavior().cancelEverything();
                  this.lIllIll1lI11l = l1I1lII1llI1Il1I11lII1lll();
                  this.III1lIlII1IIl1I1Il1IllI.lIllI1IlIlIlII1I1(this.lIllIll1lI11l);
                  this.IlIlI1llIlIIl1l11II1Ill1Ill1Il = AutoFarmRW.l1I1IlllIlI.Il1I111l11;
                  GC.player.networkHandler.sendChatCommand("warp farm");
                  break;
               case Il1I111l11:
                  this.ll11II1I1l1(l1I1lII1llI1Il1I11lII1lll());
                  break;
               case IlIlII1I11ll1IIl1ll1IIllI1I1l:
                  this.II1I1l1I1111II1llI11l1lI();
            }
         }
      }
   }

   public static boolean IIl1IlII1III1IIl1IIl(BlockState var0) {
      if (var0.isOf(Blocks.PUMPKIN) || var0.isOf(Blocks.MELON)) {
         return true;
      } else {
         return !var0.isOf(Blocks.WHEAT) && !var0.isOf(Blocks.CARROTS) && !var0.isOf(Blocks.POTATOES) && !var0.isOf(Blocks.BEETROOTS)
            ? false
            : var0.getBlock() instanceof CropBlock var1 && var1.isMature(var0);
      }
   }

   private void ll11II1I1l1(long var1) {
      long var3 = (long)this.warpDelay.IlIIl1IIl1IlI1IIl1Il1() * 1000L;
      if (this.III1lIlII1IIl1I1Il1IllI.I1lIIII1III1lIlIl1l(var1, var3)) {
         this.center = GC.player.getBlockPos();
         this.IIl1I11l11II11lllIl111I = GC.world;
         if (!GC.world.isPosLoaded(this.center)) {
            this.ButtonSetting("ферма не загрузилась — включи модуль снова после загрузки мира");
            return;
         }

         this.IlIll1lIll1lIIl11Il11l.reset();
         this.II11I1IlI1.reset();
         this.IlIlI1llIlIIl1l11II1Ill1Ill1Il = AutoFarmRW.l1I1IlllIlI.IlIlII1I11ll1IIl1ll1IIllI1I1l;
         I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("AutoFarmRW: сбор начат, /sellfarm каждые " + (int)this.sellInterval.IlIIl1IIl1IlI1IIl1Il1() + " сек.");
      } else if (var1 - this.lIllIll1lI11l >= Math.max(30000L, var3 + 15000L)) {
         this.ButtonSetting("не удалось дождаться /warp farm — проверь доступ к варпу и включи модуль снова");
      }
   }

   private void II1I1l1I1111II1llI11l1lI() {
      if (GC.world != this.IIl1I11l11II11lllIl111I) {
         this.ButtonSetting("сбор остановлен — мир сменился");
      } else {
         int var1 = (int)this.radius2.IlIIl1IIl1IlI1IIl1Il1();
         if (!II1Il11l111II11IIl(this.center, GC.player.getBlockPos(), var1 + 8)) {
            this.ButtonSetting("сбор остановлен — игрок ушёл с фермы");
         } else if (GC.isPaused()) {
            this.lI1llI11l.pause();
         } else {
            if (this.IlIll1lIll1lIIl11Il11l.IIIIlIllI1111I1lIl((long)this.sellInterval.IlIIl1IIl1IlI1IIl1Il1() * 1000L)) {
               this.III1IlI11IIl();
            } else if (this.sellWhenFull.isEnabled() && this.II11I1IlI1.IIIIlIllI1111I1lIl(10000L) && GC.player.getInventory().getEmptySlot() == -1) {
               this.III1IlI11IIl();
            }

            if (!I1l11l1I1I11I1I1IIll1Il1()) {
               this.lI1llI11l.pause();
            } else if (!this.lI1llI11l.isActive()) {
               this.lI1llI11l.start(this.center, var1);
            }
         }
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static final class HarvestProcess implements IBaritoneProcess {
      private static final int SCAN_PER_TICK = 4096;
      private static final int SCAN_HALF_HEIGHT = 6;
      private static final int TARGET_TIMEOUT_TICKS = 400;
      private static final int BLACKLIST_TICKS = 600;
      private static final int HARVEST_GRACE_TICKS = 6;
      private static final double DROP_PRIORITY_SQ = 36.0;
      private final Set<BlockPos> crops = new HashSet<>();
      private final Map<BlockPos, Integer> blacklist = new HashMap<>();
      private final List<Runnable> settingRestores = new ArrayList<>();
      private final AutoFarmRW.II1Il11l111II11IIl tool = new AutoFarmRW.II1Il11l111II11IIl();
      private IBaritone baritone;
      private World world;
      private BlockPos center;
      private int radius;
      private int scanCursor;
      private int ticks;
      private int targetSince;
      private int lastHarvestTick = -1000;
      private BlockPos cropTarget;
      private ItemEntity dropTarget;
      private boolean active;
      private static final int __avt = 23070;

      private <ratioSetting> void override(Setting<ratioSetting> var1, ratioSetting var2) {
         Object var3 = var1.value;
         this.settingRestores.add(() -> var1.value = var3);
         var1.value = var2;
      }

      private boolean withinFarm(BlockPos var1, int var2) {
         return AutoFarmRW.II1Il11l111II11IIl(this.center, var1, var2);
      }

      void pause() {
         if (__avt != 23070) {
            throw new IllegalStateException();
         }

         boolean var1 = this.active
            || this.baritone != null && this.baritone.getPathingControlManager().mostRecentInControl().filter(var1x -> var1x == this).isPresent();
         this.active = false;
         this.cropTarget = null;
         this.dropTarget = null;
         if (this.baritone != null && var1) {
            this.baritone.getInputOverrideHandler().clearAllKeys();
            this.baritone.getPathingBehavior().cancelEverything();
         }

         this.tool.close();
      }

      void close() {
         this.pause();

         for (int var1 = this.settingRestores.size() - 1; var1 >= 0; var1--) {
            this.settingRestores.get(var1).run();
         }

         this.settingRestores.clear();
         this.crops.clear();
         this.blacklist.clear();
         this.world = null;
         this.center = null;
      }

      public boolean isActive() {
         return this.active;
      }

      public String displayName0() {
         return "AutoFarmRW";
      }

      private static PathingCommand path(Goal var0) {
         return new PathingCommand(var0, PathingCommandType.REVALIDATE_GOAL_AND_PATH);
      }

      private boolean isBlacklisted(BlockPos var1) {
         return this.blacklist.getOrDefault(var1, 0) > this.ticks;
      }

      public PathingCommand onTick(boolean var1, boolean var2) {
         this.ticks++;
         this.baritone.getInputOverrideHandler().clearAllKeys();
         if (Globals.GC.player == null
            || Globals.GC.world != this.world
            || !Globals.GC.player.isAlive()) {
            this.onLostControl();
            return pauseCommand();
         }

         if (Globals.GC.currentScreen == null
            && Globals.GC.player.currentScreenHandler == Globals.GC.player.playerScreenHandler) {
            if (!this.withinFarm(Globals.GC.player.getBlockPos(), this.radius + 8)) {
               this.onLostControl();
               return new PathingCommand(null, PathingCommandType.CANCEL_AND_SET_GOAL);
            }

            this.scan();
            if (this.ticks % 100 == 0) {
               this.blacklist.values().removeIf(var1x -> var1x <= this.ticks);
            }

            if ((this.cropTarget != null || this.dropTarget != null) && (var1 || this.ticks - this.targetSince > 400)) {
               BlockPos var3 = this.cropTarget != null ? this.cropTarget : this.dropTarget.getBlockPos();
               this.blacklist.put(var3.toImmutable(), this.ticks + 600);
               this.cropTarget = null;
               this.dropTarget = null;
            }

            if (this.cropTarget != null
               && (!this.world.isPosLoaded(this.cropTarget) || !AutoFarmRW.IIl1IlII1III1IIl1IIl(this.world.getBlockState(this.cropTarget)))) {
               this.crops.remove(this.cropTarget);
               this.cropTarget = null;
            }

            if (this.dropTarget != null
               && (!this.dropTarget.isAlive() || !this.withinFarm(this.dropTarget.getBlockPos(), this.radius) || !this.canFit(this.dropTarget.getStack()))) {
               this.dropTarget = null;
            }

            if (this.cropTarget == null && this.dropTarget == null) {
               this.chooseTarget();
            }

            if (this.dropTarget != null) {
               return path(new GoalBlock(this.dropTarget.getBlockPos()));
            }

            if (this.cropTarget == null) {
               return pauseCommand();
            }

            Optional var5 = RotationUtils.reachable(
               this.baritone.getPlayerContext(), this.cropTarget, Globals.GC.player.getBlockInteractionRange()
            );
            if (var5.isEmpty()) {
               return path(new GoalGetToBlock(this.cropTarget));
            }

            this.baritone.getLookBehavior().updateTarget((Rotation)var5.get(), true);
            BlockState var4 = this.world.getBlockState(this.cropTarget);
            if (AutoFarmRW.IIl1IlII1III1IIl1IIl(var4) && this.tool.l11II1IIl1IIlIll1IIl(var4) && this.baritone.getPlayerContext().isLookingAt(this.cropTarget)) {
               this.baritone.getInputOverrideHandler().setInputForceState(Input.CLICK_LEFT, true);
               this.lastHarvestTick = this.ticks;
            }

            return pauseCommand();
         } else {
            return pauseCommand();
         }
      }

      private void chooseTarget() {
         double var1 = Double.MAX_VALUE;
         Box var3 = new Box(this.center).expand(this.radius, 6.0, this.radius);

         for (ItemEntity var5 : this.world
            .getEntitiesByClass(
               ItemEntity.class, var3, var1x -> var1x.isAlive() && AutoFarmRW.llIl11ll11.contains(var1x.getStack().getItem()) && this.canFit(var1x.getStack())
            )) {
            if (this.withinFarm(var5.getBlockPos(), this.radius) && !this.isBlacklisted(var5.getBlockPos())) {
               double var6 = Globals.GC.player.squaredDistanceTo(var5);
               if (var6 < var1) {
                  var1 = var6;
                  this.dropTarget = var5;
               }
            }
         }

         double var10 = Double.MAX_VALUE;
         Iterator var11 = this.crops.iterator();

         while (var11.hasNext()) {
            BlockPos var7 = (BlockPos)var11.next();
            if (!this.world.isPosLoaded(var7) || !AutoFarmRW.IIl1IlII1III1IIl1IIl(this.world.getBlockState(var7))) {
               var11.remove();
            } else if (!this.isBlacklisted(var7)) {
               double var8 = Globals.GC.player.squaredDistanceTo(var7.getX() + 0.5, var7.getY() + 0.5, var7.getZ() + 0.5);
               if (var8 < var10) {
                  var10 = var8;
                  this.cropTarget = var7;
               }
            }
         }

         if (this.dropTarget == null || !(var1 <= 36.0) && !(var1 <= var10)) {
            this.dropTarget = null;
         } else {
            this.cropTarget = null;
         }

         this.targetSince = this.ticks;
      }

      private void configureSettings() {
         Settings var1 = BaritoneAPI.getSettings();
         this.override(var1.allowBreak, false);
         this.override(var1.allowBreakAnyway, List.of());
         this.override(var1.allowPlace, false);
         this.override(var1.allowInventory, false);
         this.override(var1.autoTool, false);
         this.override(var1.assumeExternalAutoTool, true);
         this.override(var1.allowParkour, false);
         this.override(var1.allowParkourPlace, false);
         this.override(var1.allowParkourAscend, false);
         this.override(var1.allowSprint, false);
         this.override(var1.allowDownward, false);
         this.override(var1.maxFallHeightNoWater, 1);
         this.override(var1.allowWaterBucketFall, false);
         this.override(var1.allowVines, false);
         this.override(var1.walkWhileBreaking, false);
         this.override(var1.freeLook, true);
         this.override(var1.blockFreeLook, true);
         this.override(var1.antiCheatCompatibility, true);
         this.override(var1.disconnectOnArrival, false);
      }

      private boolean canFit(ItemStack var1) {
         for (int var2 = 0; var2 < 36; var2++) {
            ItemStack var3 = Globals.GC.player.getInventory().getStack(var2);
            if (var3.isEmpty() || ItemStack.areItemsAndComponentsEqual(var3, var1) && var3.getCount() < var3.getMaxCount()) {
               return true;
            }
         }

         return false;
      }

      boolean isHarvesting() {
         return this.active && this.ticks - this.lastHarvestTick <= 6;
      }

      public boolean isTemporary() {
         return false;
      }

      private void scan() {
         int var1 = this.radius * 2 + 1;
         byte var2 = 13;
         int var3 = var1 * var1 * var2;
         Mutable var4 = new Mutable();

         for (int var5 = 0; var5 < 4096; var5++) {
            int var6 = this.scanCursor;
            this.scanCursor = (this.scanCursor + 1) % var3;
            int var7 = var6 / (var1 * var1);
            int var8 = var6 % (var1 * var1);
            var4.set(this.center.getX() + var8 % var1 - this.radius, this.center.getY() + var7 - 6, this.center.getZ() + var8 / var1 - this.radius);
            if (this.withinFarm(var4, this.radius) && this.world.isPosLoaded(var4)) {
               if (AutoFarmRW.IIl1IlII1III1IIl1IIl(this.world.getBlockState(var4))) {
                  this.crops.add(var4.toImmutable());
               } else {
                  this.crops.remove(var4);
               }
            }
         }
      }

      public int canFit() {
         return 0;
      }

      private static PathingCommand pauseCommand() {
         return new PathingCommand(null, PathingCommandType.REQUEST_PAUSE);
      }

      void start(BlockPos var1, int var2) {
         if (__avt == 23070) {
            if (Globals.GC.player != null && Globals.GC.world != null && var1 != null) {
               if (this.baritone == null) {
                  this.baritone = BaritoneAPI.getProvider().getPrimaryBaritone();
                  this.baritone.getPathingControlManager().registerProcess(this);
               }

               this.baritone.getPathingBehavior().cancelEverything();
               if (this.settingRestores.isEmpty()) {
                  this.configureSettings();
               }

               this.world = Globals.GC.world;
               this.center = var1.toImmutable();
               this.radius = Math.max(8, Math.min(96, var2));
               this.scanCursor = 0;
               this.ticks = 0;
               this.lastHarvestTick = -1000;
               this.crops.clear();
               this.blacklist.clear();
               this.cropTarget = null;
               this.dropTarget = null;
               this.tool.begin();
               this.active = true;

               for (BlockPos var4 : BlockPos.iterate(this.center.add(-6, -6, -6), this.center.add(6, 6, 6))) {
                  if (this.withinFarm(var4, this.radius) && this.world.isPosLoaded(var4) && AutoFarmRW.IIl1IlII1III1IIl1IIl(this.world.getBlockState(var4))) {
                     this.crops.add(var4.toImmutable());
                  }
               }
            }
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public void onLostControl() {
         boolean var1 = this.active;
         this.active = false;
         this.cropTarget = null;
         this.dropTarget = null;
         if (this.baritone != null && var1) {
            this.baritone.getInputOverrideHandler().clearAllKeys();
         }

         this.tool.close();
      }
   }

   public static final class II1Il11l111II11IIl {
      private ClientPlayerEntity IIl11lI1Il11l11lI1l1l1I;
      private int IIllll11111ll1 = -1;
      private int IIIlIll1IllIIIIl1I11llI = -1;
      private static final int __avt = 23070;

      void begin() {
         if (__avt == 23070) {
            if (this.IIl11lI1Il11l11lI1l1l1I != Globals.GC.player || this.IIllll11111ll1 == -1) {
               this.close();
               if (Globals.GC.player != null) {
                  this.IIl11lI1Il11l11lI1l1l1I = Globals.GC.player;
                  this.IIllll11111ll1 = this.IIl11lI1Il11l11lI1l1l1I.getInventory().getSelectedSlot();
                  AutoTool.l1II1IlIlI1Il11lllllIIII.lIlI1IIIIlIIIlIIlIl();
               }
            }
         } else {
            throw new IllegalStateException();
         }
      }

      void close() {
         if (__avt == 23070) {
            AutoTool.l1II1IlIlI1Il11lllllIIII.II111llIl1Il1IIIlIIl11();
            if (this.IIl11lI1Il11l11lI1l1l1I != null
               && this.IIl11lI1Il11l11lI1l1l1I == Globals.GC.player
               && this.IIllll11111ll1 >= 0
               && this.IIllll11111ll1 < 9) {
               this.IIl11lI1Il11l11lI1l1l1I.getInventory().setSelectedSlot(this.IIllll11111ll1);
            }

            this.IIl11lI1Il11l11lI1l1l1I = null;
            this.IIllll11111ll1 = -1;
            this.IIIlIll1IllIIIIl1I11llI = -1;
         } else {
            throw new IllegalStateException();
         }
      }

      private static int l1I1IlllIlI(ItemStack var0, RegistryKey<Enchantment> var1) {
         for (Entry var3 : var0.getEnchantments().getEnchantmentEntries()) {
            if (((RegistryEntry)var3.getKey()).matchesKey(var1)) {
               return var3.getIntValue();
            }
         }

         return 0;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      boolean l11II1IIl1IIlIll1IIl(BlockState var1) {
         if (this.IIl11lI1Il11l11lI1l1l1I != null
            && Globals.GC.player == this.IIl11lI1Il11l11lI1l1l1I
            && Globals.GC.interactionManager != null
            && Globals.GC.world != null
            && var1 != null
            && !var1.isAir()
            && this.IIl11lI1Il11l11lI1l1l1I.currentScreenHandler == this.IIl11lI1Il11l11lI1l1l1I.playerScreenHandler
            && this.IIl11lI1Il11l11lI1l1l1I.currentScreenHandler.getCursorStack().isEmpty()
            && I111Ill1lIllIIIl.IllI1l1l1(AutoTool.class)
            && this.IIIlIll1IllIIIIl1I11llI != this.IIl11lI1Il11l11lI1l1l1I.age) {
            int var2 = this.IIl11lI1Il11l11lI1l1l1I.getInventory().getSelectedSlot();
            int var3 = -1;
            AutoFarmRW.II1Il11l111II11IIl.II1Il11l111II11IIl_2 var4 = null;

            for (int var5 = 0; var5 < 36; var5++) {
               ItemStack var6 = this.IIl11lI1Il11l11lI1l1l1I.getInventory().getStack(var5);
               if (!var6.isDamageable() || var6.getMaxDamage() - var6.getDamage() > 1) {
                  AutoFarmRW.II1Il11l111II11IIl.II1Il11l111II11IIl_2 var7 = AutoFarmRW.II1Il11l111II11IIl.II1Il11l111II11IIl_2.II1Il11l111II11IIl(var1, var6);
                  int var8 = var4 == null ? 1 : var7.II1Il11l111II11IIl(var4);
                  if (var8 > 0 || var8 == 0 && var5 == var2) {
                     var3 = var5;
                     var4 = var7;
                  }
               }
            }

            if (var3 == -1) {
               return false;
            }

            if (var3 < 9) {
               this.IIl11lI1Il11l11lI1l1l1I.getInventory().setSelectedSlot(var3);
               return true;
            }

            int var9 = this.IIllll11111ll1;

            for (int var10 = 0; var10 < 9; var10++) {
               if (this.IIl11lI1Il11l11lI1l1l1I.getInventory().getStack(var10).isEmpty()) {
                  var9 = var10;
                  break;
               }
            }

            Globals.GC
               .interactionManager
               .clickSlot(this.IIl11lI1Il11l11lI1l1l1I.playerScreenHandler.syncId, var3, var9, SlotActionType.SWAP, this.IIl11lI1Il11l11lI1l1l1I);
            this.IIl11lI1Il11l11lI1l1l1I.getInventory().setSelectedSlot(var9);
            this.IIIlIll1IllIIIIl1I11llI = this.IIl11lI1Il11l11lI1l1l1I.age;
            return false;
         } else {
            return false;
         }
      }

      public static final class II1Il11l111II11IIl_2 implements Comparable<AutoFarmRW.II1Il11l111II11IIl.II1Il11l111II11IIl_2> {
         private final boolean l1IIlIl1I1Il1l1I1IlIIlIl1Il;
         private final double lI1lIIIIIl1lI1I1I1l;
         private final double l111l111llIIIIII1lIII1ll1l;
         private final double I1l11111III;
         private static final int __avt = 23070;

         public int II1Il11l111II11IIl(AutoFarmRW.II1Il11l111II11IIl.II1Il11l111II11IIl_2 var1) {
            if (__avt == 23070) {
               int var2 = Double.compare(this.lI1lIIIIIl1lI1I1I1l, var1.lI1lIIIIIl1lI1I1I1l);
               if (var2 == 0) {
                  var2 = Double.compare(this.l111l111llIIIIII1lIII1ll1l, var1.l111l111llIIIIII1lIII1ll1l);
               }

               if (var2 == 0) {
                  var2 = Boolean.compare(this.l1IIlIl1I1Il1l1I1IlIIlIl1Il, var1.l1IIlIl1I1Il1l1I1IlIIlIl1Il);
               }

               if (var2 == 0) {
                  var2 = Double.compare(this.I1l11111III, var1.I1l11111III);
               }

               return var2;
            } else {
               throw new IllegalStateException();
            }
         }

         public double primary() {
            return this.lI1lIIIIIl1lI1I1I1l;
         }

         static AutoFarmRW.II1Il11l111II11IIl.II1Il11l111II11IIl_2 II1Il11l111II11IIl(BlockState var0, ItemStack var1) {
            if (__avt != 23070) {
               throw new IllegalStateException();
            }

            boolean var2 = var0.isOf(Blocks.MELON);
            boolean var3 = var2 || var0.isOf(Blocks.PUMPKIN);
            int var4 = AutoFarmRW.II1Il11l111II11IIl.l1I1IlllIlI(var1, Enchantments.FORTUNE);
            boolean var5 = !var2 || AutoFarmRW.II1Il11l111II11IIl.l1I1IlllIlI(var1, Enchantments.SILK_TOUCH) == 0;
            double var6 = var1.getMiningSpeedMultiplier(var0);
            if (var6 > 1.0) {
               int var8 = AutoFarmRW.II1Il11l111II11IIl.l1I1IlllIlI(var1, Enchantments.EFFICIENCY);
               if (var8 > 0) {
                  var6 += var8 * var8 + 1.0;
               }
            }

            double var14 = var3 ? var6 : var4;
            double var10 = var3 ? (var2 ? var4 : 0.0) : (var1.isIn(ItemTags.HOES) ? 1.0 : 0.0);
            double var12 = var1.isDamageable() ? (double)(var1.getMaxDamage() - var1.getDamage()) / var1.getMaxDamage() : 1.0;
            return new AutoFarmRW.II1Il11l111II11IIl.II1Il11l111II11IIl_2(var5, var14, var10, var12);
         }

         public double IlIl11II1I1() {
            return this.l111l111llIIIIII1lIII1ll1l;
         }

         public double l1I11lll1() {
            return this.I1l11111III;
         }

         private II1Il11l111II11IIl_2(boolean var1, double var2, double var4, double var6) {
            this.l1IIlIl1I1Il1l1I1IlIIlIl1Il = var1;
            this.lI1lIIIIIl1lI1I1I1l = var2;
            this.l111l111llIIIIII1lIII1ll1l = var4;
            this.I1l11111III = var6;
         }

         private static int __aetherealVaultGate() {
            return 23070;
         }

         public boolean II1lI1lII1I11lIlI() {
            return this.l1IIlIl1I1Il1l1I1IlIIlIl1Il;
         }
      }
   }

   public static final class IllI1l1l1 {
      private static final Pattern I11lll111llII11I11I11lI11I = Pattern.compile("(?i)§[0-9a-fk-orx]");
      private static final Pattern l1Il11l11l111Il = Pattern.compile("[\\s\\p{Z}]+");
      private static final Pattern I111l1lIIIIII1lIlIIII1Illll = Pattern.compile("варпы\\s*[»›>:]\\s*вы успешно телепортированы на варп farm[!.]?");
      private static final long IIl1lIll1l1ll1l11llII1I11l1ll = 1000L;
      private volatile boolean lll11ll1l1I11I;
      private volatile boolean l1IIl1I1;
      private volatile long lI1llI1ll1lll1l;
      private volatile long Il1IIll1l1lI1l1Il1lIlI;
      private static final int __avt = __aetherealVaultGate();

      void I1lIIII1III1lIlIl1l(String var1, long var2) {
         if (var1 != null) {
            String var4 = l1Il11l11l111Il.matcher(I11lll111llII11I11I11lI11I.matcher(var1).replaceAll("")).replaceAll(" ").trim().toLowerCase(Locale.ROOT);
            if (I111l1lIIIIII1lIlIIII1Illll.matcher(var4).matches()) {
               this.ll1IlIIl1l1lI11lI111l(var2);
            }
         }
      }

      void lIllI1IlIlIlII1I1(long var1) {
         if (__avt == 23070) {
            this.lI1llI1ll1lll1l = var1;
            this.Il1IIll1l1lI1l1Il1lIlI = 0L;
            this.l1IIl1I1 = false;
            this.lll11ll1l1I11I = true;
         } else {
            throw new IllegalStateException();
         }
      }

      void reset() {
         if (__avt == 23070) {
            this.lll11ll1l1I11I = false;
            this.l1IIl1I1 = false;
            this.lI1llI1ll1lll1l = 0L;
            this.Il1IIll1l1lI1l1Il1lIlI = 0L;
         } else {
            throw new IllegalStateException();
         }
      }

      boolean I1lIIII1III1lIlIl1l(long var1, long var3) {
         return this.lll11ll1l1I11I && this.l1IIl1I1 && var1 - this.lI1llI1ll1lll1l >= var3 && var1 - this.Il1IIll1l1lI1l1Il1lIlI >= 1000L;
      }

      void ll1IlIIl1l1lI11lI111l(long var1) {
         if (this.lll11ll1l1I11I && !this.l1IIl1I1 && var1 >= this.lI1llI1ll1lll1l) {
            this.Il1IIll1l1lI1l1Il1lIlI = var1;
            this.l1IIl1I1 = true;
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   enum l1I1IlllIlI {
      I1I1Il1I1lIl1ll1IllllIlIlIll11,
      Il1I111l11,
      IlIlII1I11ll1IIl1ll1IIllI1I1l;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
