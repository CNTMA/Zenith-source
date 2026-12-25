package org.zenith.client.modules.impl.player;

import baritone.api.BaritoneAPI;
import baritone.api.Settings;
import baritone.api.Settings.Setting;
import baritone.api.behavior.IPathingBehavior;
import baritone.api.pathing.goals.GoalBlock;
import baritone.api.pathing.goals.GoalTwoBlocks;
import com.darkmagician6.eventapi.EventTarget;
import java.io.File;
import java.io.IOException;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.registry.Registries;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.I1I111ll;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.I1lI1lll1ll11Il;
import org.zenith.I1ll1lllIII11l1;
import org.zenith.II1IlllIIl11l;
import org.zenith.Rotation;
import org.zenith.IIIII1111111I11l1l1I1l1I1lI1l;
import org.zenith.ListSetting;
import org.zenith.NumberSetting;
import org.zenith.Module;
import org.zenith.StringSetting;
import org.zenith.BooleanSetting;
import org.zenith.lIIII11lIIl1;
import org.zenith.PlayerTickEvent;
import org.zenith.PacketEvent;
import org.zenith.ModeSetting;
import org.zenith.lllllIIII1l1111IllI;
import org.zenith.utility.mixin.accessors.ClientPlayerInteractionManagerAccessor;

@ModuleInfo(name = "AutoMineFT", category = ModuleCategory.PLAYER, description = "module.automineft.description")
public final class AutoMineFT extends Module {
   public static final AutoMineFT III1I11II11l1llIl = new AutoMineFT();
   private static final int l1lIllIIIIll1I1lI = 69;
   private static final int lI1I11l11l111lI11l1lI11Il = 89;
   private static final int l1llIIlII1Il1I1IIllIl1lII = 76;
   private static final int IIl1II111Ill1II1IlI111I1IlI = 84;
   private static final int IlIIlIIIlI = -9;
   private static final int II111I111IIl1lI1ll1I1I1 = 11;
   private static final Vec3d lIIIIll11II1lll1IlIII1l = new Vec3d(71.5, 86.0, 1.5);
   private static final long I1l1IllI1I1I111I11l11I = 210000L;
   private static final long l111l1l1l1II1lIIllll = 9500L;
   private static final long l1111111lIl1IIl11 = 25000L;
   private static final double IIllIlIlIlI11IIIllll11 = 0.35;
   private static final double Il1lI11llIII11llIIl = 0.25;
   private static final long lII1IIII1l1ll = 15000L;
   private static final long llll1lI1I11III11lIl111l11llIll = 5000L;
   private static final long IlllIl111l1IIlIl1I = 10000L;
   private static final long lI1l1l11II1I = 40000L;
   private static final Pattern ll1IIll11Illl1I1lI1I1 = Pattern.compile("^(\\range{1,2}):(\\range{2})$");
   private static final Pattern l1Illllll1lII1lllIll1 = Pattern.compile("Следующая:\\s*(.+)");
   private static final Set<Item> lI11IlIIIl1IIlIIlIl = Set.of(
      Items.STONE,
      Items.COBBLESTONE,
      Items.GRANITE,
      Items.DIORITE,
      Items.ANDESITE,
      Items.DEEPSLATE,
      Items.COBBLED_DEEPSLATE,
      Items.TUFF,
      Items.GRAVEL,
      Items.DIRT,
      Items.CALCITE,
      Items.NETHERRACK,
      Items.BLACKSTONE,
      Items.SMOOTH_BASALT,
      Items.FLINT
   );
   private static final String II11II1ll1lI = "module.autoMineFT.pickaxe.auto";
   private static final String Illlll1Il1lIIl1IIl = "module.autoMineFT.pickaxe.normal";
   private static final String lIlIIl1IIlI1llll1lI1 = "module.autoMineFT.pickaxe.bulldozer";
   private static final String lIlI1III1Il1I = "module.autoMineFT.rotation.bcError";
   private static final String lIII1I1llIlI1lIlllI1 = "module.autoMineFT.rotation.instant";
   private static final String IIIIlll1 = "module.autoMineFT.rotation.none";
   private static final String I1III1l1IIII = "module.autoMineFT.loot.all";
   private static final String IIIlIIII1lII1111lIIIl1IIlII1l = "module.autoMineFT.loot.diamonds";
   private static final String IIIIIII1I11lII11Il1IIlIlI1l = "module.autoMineFT.loot.none";
   private static final long ll1111111lIlI1I1I = 8000L;
   private static final double l1l111IlI1l1IIlI1lllI1III = 12.0;
   private final ListSetting ores = new ListSetting("module.autoMineFT.ores", "module.autoMineFT.ores.desc");
   private final ModeSetting pickaxe = new ModeSetting(
      "module.autoMineFT.pickaxe",
      "module.autoMineFT.pickaxe.desc",
      "module.autoMineFT.pickaxe.auto",
      "module.autoMineFT.pickaxe.normal",
      "module.autoMineFT.pickaxe.bulldozer"
   );
   private final NumberSetting bulldozerMin = new NumberSetting(
      "module.autoMineFT.bulldozerMin", 3.0F, 1.0F, 12.0F, 1.0F, "module.autoMineFT.bulldozerMin.desc", " руд"
   );
   private final BooleanSetting bulldozerSmelt = new BooleanSetting("module.autoMineFT.bulldozerSmelt", "module.autoMineFT.bulldozerSmelt.desc", true);
   private final ModeSetting rotation = new ModeSetting(
      "module.autoMineFT.rotation",
      "module.autoMineFT.rotation.desc",
      "module.autoMineFT.rotation.bcError",
      "module.autoMineFT.rotation.instant",
      "module.autoMineFT.rotation.none"
   );
   private final NumberSetting breakDelay = new NumberSetting(
      "module.autoMineFT.breakDelay", 2.0F, 0.0F, 5.0F, 1.0F, "module.autoMineFT.breakDelay.desc", " т"
   );
   private final NumberSetting minDurability = new NumberSetting(
      "module.autoMineFT.minDurability", 40.0F, 5.0F, 500.0F, 5.0F, "module.autoMineFT.minDurability.desc", ""
   );
   private final StringSetting anarchies = new StringSetting(
      "module.autoMineFT.anarchies", "module.autoMineFT.anarchies.desc", "", "105, 109, 209, 305"
   );
   private final NumberSetting waitReset = new NumberSetting(
      "module.autoMineFT.waitReset", 45.0F, 0.0F, 210.0F, 5.0F, "module.autoMineFT.waitReset.desc", " сек"
   );
   private final BooleanSetting rarePriority = new BooleanSetting("module.autoMineFT.rarePriority", "module.autoMineFT.rarePriority.desc", true);
   private final BooleanSetting autoSell = new BooleanSetting("module.autoMineFT.autoSell", "module.autoMineFT.autoSell.desc", true);
   private final BooleanSetting dropJunk = new BooleanSetting("module.autoMineFT.dropJunk", "module.autoMineFT.dropJunk.desc", true);
   private final NumberSetting keepFree = new NumberSetting(
      "module.autoMineFT.keepFree", 2.0F, 1.0F, 9.0F, 1.0F, "module.autoMineFT.keepFree.desc", " сл"
   );
   private final ModeSetting loot = new ModeSetting(
      "module.autoMineFT.loot", "module.autoMineFT.loot.desc", "module.autoMineFT.loot.all", "module.autoMineFT.loot.diamonds", "module.autoMineFT.loot.none"
   );
   private final NumberSetting mineReach = new NumberSetting(
      "module.autoMineFT.mineReach", 3.0F, 1.5F, 4.5F, 0.25F, "module.autoMineFT.mineReach.desc", " бл"
   );
   private final Map<AutoMineFT.l1I1IlllIlI, ListSetting.II1Il11l111II11IIl> I1IlllllIll1lll11lI11Il1lI = new HashMap<>();
   private final Map<Block, AutoMineFT.l1I1IlllIlI> Ill1I1I11III1lIlllIlII1ll1 = new HashMap<>();
   private AutoMineFT.IllI1l1l1 I1lIl1IIIl1l = AutoMineFT.IllI1l1l1.ll11IIlII1;
   private long l1lIl111llI1lII11l;
   private int ticks;
   private int l1lI1Il111II1lll11Il1ll111I = -1;
   private long II111I1lIII1I1l;
   private long lIllIll1lI11l;
   private String l1llllIIlll11 = "";
   private final Map<Integer, AutoMineFT.II1Il11l111II11IIl> l11lI11llI1I111I1lllll1I = new HashMap<>();
   private BlockPos l111l111llll1I1I;
   private Direction llll1II1lI1Illll1II11l1;
   private Vec3d lI1II11lIlI;
   private boolean IIlIIlIlIIlIII1l;
   private boolean II1l1Il11I1I111l111lll1llI11;
   private final Map<BlockPos, Integer> II1IlIl11I1I11IlI1III1llll = new HashMap<>();
   private final Set<BlockPos> IllIIIlIlII = new HashSet<>();
   private final Map<BlockPos, Long> lllll1I1lI1I111l11l11 = new HashMap<>();
   private BlockPos lIlII1I1ll1;
   private long I1llI1l11llllIlI;
   private long llll1IlIII1II1I1lI111II11Il;
   private int l11I1lIl1lIlll1I1IllllIll1l;
   private boolean Ill11IlllII;
   private boolean I1lllI1lI1lIl;
   private int l1IIllII111I11I1lI = -1;
   private long I1IlllIIIl11lllI1Il;
   private final Map<Integer, Long> llIl111IIlllllIIIll1111IllII = new HashMap<>();
   private final Map<Setting<?>, Object> l1Ill1lI11lIllI1I1l1II11l = new HashMap<>();
   private int IIll1l1lllIIll1lIll1;
   private boolean Il1Il1IIllII1IIIIII1ll111;
   private final Set<String> l1I111l1lIlIlIIl1lIII1 = new HashSet<>();
   private boolean IIIl11lllllIIlll1llI1;
   private long IIll1II11ll1ll111IlllIl;
   private long IlIIll1lI1llIll1lI;
   private long I1II1IIlIlllII;
   private int ll1l1I111l1I1ll1lI;
   private final Map<Item, Integer> lllIllI1lllllIllll111lI1I = new HashMap<>();
   private Item l11Il11IlIllIl1l1lll11lI1Il1;
   private int I1Il1lI11I11ll1II;
   private volatile boolean IlIIIlllIl1Il1lIl1III;
   private volatile boolean I1l1l1ll1IIl1Il1;
   private static final int __avt = __aetherealVaultGate();

   private static double I1lIIII1III1lIlIl1l(Rotation var0, Rotation var1) {
      float var2 = Math.abs(MathHelper.wrapDegrees(var1.I1lIlI1lI11I1lIIII() - var0.I1lIlI1lI11I1lIIII()));
      float var3 = Math.abs(var1.lIl11l1I1lllI1I1l() - var0.lIl11l1I1lllI1I1l());
      return Math.hypot(var2, var3);
   }

   private void l1II1lI1I1lI1lIII1l1lI1() {
      if (this.l111l111llll1I1I != null && GC.interactionManager != null && GC.interactionManager.isBreakingBlock()) {
         GC.interactionManager.cancelBlockBreaking();
      }

      this.l111l111llll1I1I = null;
      this.llll1II1lI1Illll1II11l1 = null;
      this.lI1II11lIlI = null;
   }

   private void lII1IlIIlIlIII1lIlI() {
      if (this.lIlII1I1ll1 != null || this.lIIl11lIl11l1l1lI11I1111I11()) {
         this.lIlII1I1ll1 = null;
         this.II1ll11lIl11IlIll1Il111l11();
      }
   }

   private AutoMineFT.l1lll11l1l II1Il11l111II11IIl(List<BlockPos> var1, boolean var2, boolean var3) {
      Vec3d var4 = GC.player.getEyePos();
      double var5 = this.Il11l11I1lI1IlI1II1IIl1();
      double var7 = var5 * var5;
      Rotation var9 = GA.I1IIIII1IIlIIllIlI1I1l1l1lIII();
      boolean var10 = !this.rotation.lIl11IlII1Ill111llIll("module.autoMineFT.rotation.none");
      AutoMineFT.l1lll11l1l var11 = null;
      double var12 = -Double.MAX_VALUE;

      for (BlockPos var15 : var1) {
         if (!(l1lll11l1l(var4, var15) > var7)) {
            AutoMineFT.l1lll11l1l var16 = this.II1Il11l111II11IIl(var15, var4, var5, var2, var3);
            if (var16 != null) {
               double var17 = var10 ? I1lIIII1III1lIlIl1l(var9, I1I111ll.IIIl1llll1lIIlI1lIlII1l1lI1III(var16.l1Ill1lIl1IIIlI().subtract(var4))) : 0.0;
               double var19 = var16.value()
                  - Math.sqrt(l1lll11l1l(var4, var16.pos())) * 10.0
                  - var17 * 12.0
                  + (var16.pos().equals(this.l111l111llll1I1I) ? 1000000.0 : 0.0);
               if (var19 > var12) {
                  var12 = var19;
                  var11 = var16;
               }
            }
         }
      }

      return var11;
   }

   private double II1Il11l111II11IIl(int var1, long var2, long var4) {
      long var6 = var2 + var4;
      AutoMineFT.II1Il11l111II11IIl var8 = this.l11lI11llI1I111I1lllll1I.get(var1);
      if (var8 != null && var8.lI111IIl1l11l1II1llIlI1l != 0L) {
         long var9 = II1Il11l111II11IIl(var8, var6);
         long var11 = var9 - 210000L;
         double var13;
         if (var8.II11lIllll >= var11) {
            var13 = var9 - var2;
         } else {
            var13 = var4 + (var6 - var11) * 0.35;
         }

         if (this.rarePriority.isEnabled()
            && !var8.I1l11lIl1I1llIl.isEmpty()
            && !var8.I1l11lIl1I1llIl.toLowerCase().contains("обычн")
            && var8.II11lIllll >= var11) {
            var13 *= 0.5;
         }

         return var13;
      } else {
         return var4 + 25000L;
      }
   }

   private void Il1II11111lIl1l1lllllllI11I(long var1) {
      this.IIIII1II11IIIII11l11IlIIlIllI();
      ArrayList var3 = new ArrayList();
      Mutable var4 = new Mutable();

      for (int var5 = 69; var5 <= 89; var5++) {
         for (int var6 = 76; var6 <= 84; var6++) {
            for (int var7 = -9; var7 <= 11; var7++) {
               var4.set(var5, var6, var7);
               if (this.l1I1IIl111Il1l1l(GC.world.getBlockState(var4)) != null
                  && !this.II1IlIl11I1I11IlI1III1llll.containsKey(var4)
                  && !this.IllIIIlIlII.contains(var4)) {
                  var3.add(var4.toImmutable());
               }
            }
         }
      }

      int var9 = this.II1IIlI11I1IlIllIIIIII111lll1I(false);
      int var10 = this.II1IIlI11I1IlIllIIIIII111lll1I(true);
      if (var3.isEmpty()) {
         if (this.lIIl11l111lIIl1ll(var9 >= 0 ? var9 : var10, var1)) {
            this.l1II1lI1I1lI1lIII1l1lI1();
         } else {
            this.lII11l11I1lIl11II11II1Il1lll(var1);
         }
      } else {
         if (this.I1lIl1IIIl1l != AutoMineFT.IllI1l1l1.ll11IIlII1) {
            this.II1Il11l111II11IIl(AutoMineFT.IllI1l1l1.ll11IIlII1, var1);
         }

         if (var9 < 0 && var10 < 0) {
            this.notice("Нет кирки с прочностью выше " + (int)this.minDurability.IlIIl1IIl1IlI1IIl1Il1() + " — выключаюсь");
            this.toggle();
         } else {
            AutoMineFT.l1lll11l1l var11 = this.l1I1IlllIlI(var9 >= 0, var10 >= 0);
            if (var11 == null) {
               var11 = this.II1Il11l111II11IIl(var3, var9 >= 0, var10 >= 0);
            }

            if (var11 != null) {
               this.Ill11IlllII = false;
               if (this.lIlII1I1ll1 != null) {
                  this.II1ll11lIl11IlIll1Il111l11();
                  this.I1lllI1lI1lIl = true;
               }

               this.II1Il11l111II11IIl(var11, var11.II1I111II() ? var10 : var9);
            } else {
               int var8 = var9 >= 0 ? var9 : var10;
               if (this.lIIl11l111lIIl1ll(var8, var1)) {
                  this.Ill11IlllII = false;
                  this.l1II1lI1I1lI1lIII1l1lI1();
               } else if (this.Ill11IlllII
                  && this.l111l111llll1I1I != null
                  && !GC.world.getBlockState(this.l111l111llll1I1I).isAir()
                  && l1lll11l1l(GC.player.getEyePos(), this.l111l111llll1I1I) <= MathHelper.square(GC.player.getBlockInteractionRange() - 0.25)) {
                  this.II1Il11l111II11IIl(new AutoMineFT.l1lll11l1l(this.l111l111llll1I1I, this.llll1II1lI1Illll1II11l1, this.lI1II11lIlI, 0.0, false), var8);
               } else {
                  this.Ill11IlllII = false;
                  this.l1II1lI1I1lI1lIII1l1lI1();
                  this.II1Il11l111II11IIl(var3, var8, var1);
               }
            }
         }
      }
   }

   public boolean III1I1Il1I1l1I1() {
      return this.isEnabled() && this.l111l111llll1I1I != null;
   }

   private int IlI1lllII1IllIl11I1lIIIl() {
      try {
         return org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lI1IlIl1I11II111l11l().lll1I1l1l111ll();
      } catch (Exception var2) {
         return -1;
      }
   }

   private void Il1lIIlI1llI1l1() {
      PlayerInput var1 = GC.player.input.playerInput;
      boolean var2 = var1.forward()
         || var1.backward()
         || var1.left()
         || var1.right()
         || var1.jump()
         || GC.player.isSprinting()
         || this.lIIl11lIl11l1l1lI11I1111I11();
      this.IIll1l1lllIIll1lIll1 = var2 ? 0 : this.IIll1l1lllIIll1lIll1 + 1;
   }

   private boolean l1lll11l1l(BlockPos var1, int var2) {
      BlockPos var3 = GC.player.getBlockPos();
      ArrayList var4 = new ArrayList();
      if (var1.getY() < var3.getY()) {
         var4.add(var3.down());
      }

      int var5 = var1.getX() - var3.getX();
      int var6 = var1.getZ() - var3.getZ();
      Direction var7 = Math.abs(var5) >= Math.abs(var6) ? (var5 >= 0 ? Direction.EAST : Direction.WEST) : (var6 >= 0 ? Direction.SOUTH : Direction.NORTH);
      var4.add(var3.up().offset(var7));
      var4.add(var3.offset(var7));
      Vec3d var8 = GC.player.getEyePos();
      double var9 = GC.player.getBlockInteractionRange() - 0.25;

      for (BlockPos var12 : var4) {
         BlockState var13 = GC.world.getBlockState(var12);
         if (I1I1lI1Illl1I1Il(var12)
            && !var13.isAir()
            && !this.IllIIIlIlII.contains(var12)
            && !(var13.getHardness(GC.world, var12) < 0.0F)
            && !(l1lll11l1l(var8, var12) > var9 * var9)) {
            BlockHitResult var14 = this.IllI1l1l1(var12, var8, var9);
            if (var14 != null) {
               this.II1ll11lIl11IlIll1Il111l11();
               this.Ill11IlllII = true;
               this.II1Il11l111II11IIl(new AutoMineFT.l1lll11l1l(var12, var14.getSide(), var14.getPos(), 0.0, false), var2);
               return true;
            }
         }
      }

      return false;
   }

   private int EmoteManager(BlockPos var1) {
      int var2 = 0;

      for (BlockPos var4 : BlockPos.iterate(var1.add(-1, -1, -1), var1.add(1, 1, 1))) {
         if (I1I1lI1Illl1I1Il(var4) && this.l1I1IIl111Il1l1l(GC.world.getBlockState(var4)) != null && !this.II1IlIl11I1I11IlI1III1llll.containsKey(var4)) {
            var2++;
         }
      }

      return var2;
   }

   public long lII11l11I1lIl11II11II1Il1lll(AutoMineFT.II1Il11l111II11IIl var1, long var2) {
      return 0L;
   }

   private void II1Il11l111II11IIl(List<BlockPos> var1, int var2, long var3) {
      this.lllll1I1lI1I111l11l11.values().removeIf(var2x -> var2x < var3);
      BlockPos var5 = GC.player.getBlockPos();
      BlockPos var6 = null;
      double var7 = -1.0;
      double var9 = -1.0;

      for (BlockPos var12 : var1) {
         if (!this.lllll1I1lI1I111l11l11.containsKey(var12)) {
            AutoMineFT.l1I1IlllIlI var13 = this.l1I1IIl111Il1l1l(GC.world.getBlockState(var12));
            double var14 = (var13 == null ? 0 : var13.lIIl1l1IIllIII1II11ll) / (Math.sqrt(var5.getSquaredDistance(var12)) + 4.0);
            if (var12.equals(this.lIlII1I1ll1)) {
               var9 = var14;
            }

            if (var14 > var7) {
               var7 = var14;
               var6 = var12;
            }
         }
      }

      if (var9 > 0.0 && var7 < var9 * 1.5) {
         var6 = this.lIlII1I1ll1;
      }

      if (var6 == null) {
         this.lllll1I1lI1I111l11l11.clear();
      } else if (GC.player.getInventory().getSelectedSlot() != var2) {
         GC.player.getInventory().setSelectedSlot(var2);
      } else {
         boolean var16 = var6.equals(this.lIlII1I1ll1);
         if (!var16 || (var3 - this.I1llI1l11llllIlI <= 10000L || this.I1llI1l11llllIlI == 0L) && var3 - this.llll1IlIII1II1I1lI111II11Il <= 40000L) {
            if (!var16 || !this.lIIl11lIl11l1l1lI11I1111I11()) {
               if (!var16 || this.I1lllI1lI1lIl || var3 - this.I1llI1l11llllIlI >= 400L) {
                  if (var16 && !this.I1lllI1lI1lIl) {
                     if (++this.l11I1lIl1lIlll1I1IllllIll1l >= 2) {
                        if (this.l1lll11l1l(var6, var2)) {
                           return;
                        }

                        this.lllll1I1lI1I111l11l11.put(var6, var3 + 30000L);
                        this.l11I1lIl1lIlll1I1IllllIll1l = 0;
                        return;
                     }
                  } else if (!var16) {
                     this.l11I1lIl1lIlll1I1IllllIll1l = 0;
                     this.llll1IlIII1II1I1lI111II11Il = var3;
                  }

                  this.I1lllI1lI1lIl = false;
                  this.lIlII1I1ll1 = var6;
                  this.I1llI1l11llllIlI = var3;
                  BaritoneAPI.getProvider().getPrimaryBaritone().getCustomGoalProcess().setGoalAndPath(new GoalTwoBlocks(var6));
               }
            }
         } else {
            this.lllll1I1lI1I111l11l11.put(var6, var3 + 30000L);
            this.lII1IlIIlIlIII1lIlI();
         }
      }
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         this.I1lIl1IIIl1l = AutoMineFT.IllI1l1l1.ll11IIlII1;
         this.l1lIl111llI1lII11l = System.currentTimeMillis();
         this.l1lI1Il111II1lll11Il1ll111I = -1;
         this.II111I1lIII1I1l = this.lIllIll1lI11l = 0L;
         this.l1llllIIlll11 = "";
         this.II1lI11Il1IlI11l1lI1II1();
         this.IllIIIlIlII.clear();
         this.lllll1I1lI1I111l11l11.clear();
         this.lIlII1I1ll1 = null;
         this.l11I1lIl1lIlll1I1IllllIll1l = 0;
         this.l1IIllII111I11I1lI = -1;
         this.llIl111IIlllllIIIll1111IllII.clear();
         this.I1lllI1lI1lIl = false;
         this.Ill11IlllII = false;
         this.Il1Il1IIllII1IIIIII1ll111 = false;
         this.I1II1IIlIlllII = 0L;
         this.IlIIIlllIl1Il1lIl1III = false;
         this.lI1lI11lI1l1111();
         this.l1IllI1l1lI1l1lII1();
         super.onEnable();
      } else {
         throw new IllegalStateException();
      }
   }

   private boolean PlayerInputEvent(ItemStack var1) {
      PlayerInventory var2 = GC.player.getInventory();

      for (int var3 = 0; var3 < 36; var3++) {
         ItemStack var4 = var2.getStack(var3);
         if (var4.isEmpty() || ItemStack.areItemsAndComponentsEqual(var4, var1) && var4.getCount() < var4.getMaxCount()) {
            return true;
         }
      }

      return false;
   }

   private List<Integer> III1I11l1l1l1() {
      ArrayList var1 = new ArrayList();

      for (String var5 : this.anarchies.getValue().split("[,; ]+")) {
         try {
            int var6 = Integer.parseInt(var5.trim());
            if (var6 > 0 && !var1.contains(var6)) {
               var1.add(var6);
            }
         } catch (NumberFormatException var7) {
         }
      }

      return var1;
   }

   private I1lI1lll1ll11Il lI1lIll1ll111lI() {
      return this.rotation.lIl11IlII1Ill111llIll("module.autoMineFT.rotation.bcError")
         ? GB.II11111lllIlIII11ll()
         : GB.IIIl11IIII11llIIl111l();
   }

   private static boolean l11Il1I1IIl1lll111l1111lllIIl(ItemStack var0) {
      NbtComponent var1 = (NbtComponent)var0.get(DataComponentTypes.CUSTOM_DATA);
      if (var1 != null && var1.copyNbt().toString().contains("buldozing")) {
         return true;
      }

      LoreComponent var2 = (LoreComponent)var0.get(DataComponentTypes.LORE);
      if (var2 != null) {
         for (Text var4 : var2.lines()) {
            if (var4.getString().contains("Бульдозер")) {
               return true;
            }
         }
      }

      return false;
   }

   private static long II1Il11l111II11IIl(AutoMineFT.II1Il11l111II11IIl var0, long var1) {
      if (var0.lI111IIl1l11l1II1llIlI1l == 0L) {
         return 0L;
      }

      long var3 = var0.lI111IIl1l11l1II1llIlI1l;

      while (var3 < var1) {
         var3 += 210000L;
      }

      while (var3 - 210000L >= var1) {
         var3 -= 210000L;
      }

      return var3;
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         super.onDisable();
         this.l1II1lI1I1lI1lIII1l1lI1();
         this.lII1IlIIlIlIII1lIlI();
         this.Il11lI1ll1111IIl1llIIlllI1();
         I1ll1lllIII11l1.reset();
      } else {
         throw new IllegalStateException();
      }
   }

   private int II111l11IlIlII111Il() {
      PlayerInventory var1 = GC.player.getInventory();
      int var2 = 0;

      for (int var3 = 0; var3 < 36; var3++) {
         if (var1.getStack(var3).isEmpty()) {
            var2++;
         }
      }

      return var2;
   }

   private AutoMineFT.l1lll11l1l l1I1IlllIlI(boolean var1, boolean var2) {
      if (this.rotation.lIl11IlII1Ill111llIll("module.autoMineFT.rotation.none")) {
         return null;
      } else {
         BlockHitResult var3 = this.Il1lI1l1lIl1lIIl();
         if (var3 == null) {
            return null;
         } else {
            BlockPos var4 = var3.getBlockPos();
            if (this.l111l111llll1I1I != null && !var4.equals(this.l111l111llll1I1I) && GC.interactionManager.isBreakingBlock()) {
               return null;
            } else {
               AutoMineFT.l1I1IlllIlI var5 = this.l1I1IIl111Il1l1l(GC.world.getBlockState(var4));
               double var6 = this.Il11l11I1lI1IlI1II1IIl1();
               if (var5 != null
                  && I1I1lI1Illl1I1Il(var4)
                  && !this.II1IlIl11I1I11IlI1III1llll.containsKey(var4)
                  && !this.IllIIIlIlII.contains(var4)
                  && !(l1lll11l1l(GC.player.getEyePos(), var4) > var6 * var6)) {
                  boolean var8 = this.II1Il11l111II11IIl(var4, var5, var1, var2);
                  return new AutoMineFT.l1lll11l1l(var4.toImmutable(), var3.getSide(), var3.getPos(), var5.lIIl1l1IIllIII1II11ll, var8);
               } else {
                  return null;
               }
            }
         }
      }
   }

   private AutoMineFT.II1Il11l111II11IIl l1lll11l1l(Integer var1) {
      return null;
   }

   private void II1Il11l111II11IIl(int var1, int var2, SlotActionType var3) {
      GC.interactionManager.clickSlot(GC.player.currentScreenHandler.syncId, var1, var2, var3, GC.player);
   }

   private void l1lll11l1l(int var1, long var2) {
      if (var2 - this.II111I1lIII1I1l >= 5000L) {
         this.II111I1lIII1I1l = var2;
         GC.getNetworkHandler().sendChatCommand("an" + var1);
      }
   }

   private BlockPos lIll1Il1lll111l11l1I1llllI(Vec3d var1, Vec3d var2) {
      BlockHitResult var3 = GC.world.raycast(new RaycastContext(var1, var2, ShapeType.OUTLINE, FluidHandling.NONE, GC.player));
      return var3.getType() == Type.BLOCK ? var3.getBlockPos().toImmutable() : null;
   }

   public boolean II1Il11l111II11IIl(int var1, int var2, int var3, BlockState var4) {
      if (!this.isEnabled() || GC.world == null || GC.player == null || !this.I1l1IIIIl111IIlI()) {
         return false;
      } else if (var1 >= 69 && var1 <= 89 && var2 >= 76 && var2 <= 84 && var3 >= -9 && var3 <= 11) {
         return false;
      } else {
         return !var4.isOf(Blocks.LADDER) && !var4.isOf(Blocks.VINE) && !var4.isOf(Blocks.SCAFFOLDING)
            ? !var4.getCollisionShape(GC.world, new BlockPos(var1, var2, var3)).isEmpty()
            : false;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void l1IlI1lll(long var1) {
      this.l1II1lI1I1lI1lIII1l1lI1();
      this.lII1IlIIlIlIII1lIlI();
      this.II1Il11l111II11IIl(AutoMineFT.IllI1l1l1.I11lI1l11Ill1, var1);
      this.IIll1II11ll1ll111IlllIl = var1;
      this.IlIIll1lI1llIll1lI = var1;
      this.ll1l1I111l1I1ll1lI = 1;
      this.lllIllI1lllllIllll111lI1I.clear();
      this.l11Il11IlIllIl1l1lll11lI1Il1 = null;
      this.I1l1l1ll1IIl1Il1 = false;
      this.notice("Включаю авто-скупку на анархии " + this.IlI1lllII1IllIl11I1lIIIl());
      GC.getNetworkHandler().sendChatCommand("buyer");
   }

   private int Il1l11II11I() {
      PlayerListEntry var1 = GC.getNetworkHandler() == null ? null : GC.getNetworkHandler().getPlayerListEntry(GC.player.getUuid());
      int var2 = var1 == null ? 100 : var1.getLatency();
      return MathHelper.clamp(var2 * 2 / 50 + 4, 4, 30);
   }

   private void ll1l11l11l1llI1(long var1) {
      if (var1 - this.IIll1II11ll1ll111IlllIl > 25000L) {
         this.l1I1IlllIlI(var1, false);
      } else if (GC.currentScreen instanceof HandledScreen && GC.player.currentScreenHandler != GC.player.playerScreenHandler) {
         ScreenHandler var3 = GC.player.currentScreenHandler;
         if (this.l11Il11IlIllIl1l1lll11lI1Il1 != null) {
            ItemStack var4 = this.I1Il1lI11I11ll1II < var3.slots.size() ? var3.getSlot(this.I1Il1lI11I11ll1II).getStack() : ItemStack.EMPTY;
            boolean var5 = this.I1l1l1ll1IIl1Il1 || !var4.isOf(this.l11Il11IlIllIl1l1lll11lI1Il1) || !l1lll11l1l(var4, "авто-скупка: выключена");
            if (!var5 && var1 - this.IlIIll1lI1llIll1lI < 2500L) {
               return;
            }

            this.I1l1l1ll1IIl1Il1 = false;
            this.l11Il11IlIllIl1l1lll11lI1Il1 = null;
         }

         if (var1 - this.IlIIll1lI1llIll1lI >= 350L) {
            int var10 = Math.max(0, var3.slots.size() - 36);
            boolean var11 = false;
            int var6 = -1;

            for (int var7 = 0; var7 < var10; var7++) {
               ItemStack var8 = var3.getSlot(var7).getStack();
               if (!var8.isEmpty()) {
                  if (l1lll11l1l(var8, "чтобы продать")) {
                     var11 = true;
                  } else if (var6 < 0 && var8.getName().getString().contains("Шахтёр")) {
                     var6 = var7;
                  }
               }
            }

            if (!var11) {
               if (var6 >= 0) {
                  this.II1Il11l111II11IIl(var6, 0, SlotActionType.PICKUP);
                  this.IlIIll1lI1llIll1lI = var1;
               } else if (var1 - this.IlIIll1lI1llIll1lI > 3000L) {
                  this.l1I1IlllIlI(var1, false);
               }
            } else {
               for (int var12 = 0; var12 < var10; var12++) {
                  ItemStack var13 = var3.getSlot(var12).getStack();
                  if (!var13.isEmpty() && l1lll11l1l(var13, "авто-скупка: выключена")) {
                     int var9 = this.lllIllI1lllllIllll111lI1I.getOrDefault(var13.getItem(), 0);
                     if (var9 < 2) {
                        this.lllIllI1lllllIllll111lI1I.put(var13.getItem(), var9 + 1);
                        this.l11Il11IlIllIl1l1lll11lI1Il1 = var13.getItem();
                        this.I1Il1lI11I11ll1II = var12;
                        this.I1l1l1ll1IIl1Il1 = false;
                        this.II1Il11l111II11IIl(var12, 0, SlotActionType.THROW);
                        this.IlIIll1lI1llIll1lI = var1;
                        return;
                     }
                  }
               }

               this.l1I1IlllIlI(var1, true);
            }
         }
      } else {
         if (var1 - this.IlIIll1lI1llIll1lI > 4000L) {
            if (this.ll1l1I111l1I1ll1lI >= 3) {
               this.l1I1IlllIlI(var1, false);
               return;
            }

            this.ll1l1I111l1I1ll1lI++;
            this.IlIIll1lI1llIll1lI = var1;
            GC.getNetworkHandler().sendChatCommand("buyer");
         }
      }
   }

   private boolean lIIl11l111lIIl1ll(int var1, long var2) {
      if (this.loot.lIl11IlII1Ill111llIll("module.autoMineFT.loot.none")) {
         return false;
      }

      this.llIl111IIlllllIIIll1111IllII.values().removeIf(var2x -> var2x < var2);
      ItemEntity var4 = null;
      double var5 = 0.0;

      for (Entity var8 : GC.world.getEntities()) {
         if (var8 instanceof ItemEntity var9 && var9.isAlive() && !this.llIl111IIlllllIIIll1111IllII.containsKey(var9.getId())) {
            BlockPos var10 = var9.getBlockPos();
            if (var10.getX() >= 68 && var10.getX() <= 90 && var10.getZ() >= -10 && var10.getZ() <= 12 && var10.getY() >= 75 && var10.getY() <= 86) {
               ItemStack var11 = var9.getStack();
               double var12 = this.I1I1l1I11l(var11);
               if (!(var12 <= 0.0) && this.PlayerInputEvent(var11)) {
                  double var14 = var12 / (GC.player.distanceTo(var9) + 2.0);
                  if (var14 > var5) {
                     var5 = var14;
                     var4 = var9;
                  }
               }
            }
         }
      }

      if (var4 == null) {
         this.l1IIllII111I11I1lI = -1;
         return false;
      }

      if (var4.getId() != this.l1IIllII111I11I1lI) {
         this.l1IIllII111I11I1lI = var4.getId();
         this.I1IlllIIIl11lllI1Il = var2;
      }

      if (var2 - this.I1IlllIIIl11lllI1Il > 8000L) {
         this.llIl111IIlllllIIIll1111IllII.put(var4.getId(), var2 + 30000L);
         this.l1IIllII111I11I1lI = -1;
         this.lII1IlIIlIlIII1lIlI();
         return false;
      }

      double var16 = var4.getX() - GC.player.getX();
      double var17 = var4.getZ() - GC.player.getZ();
      double var18 = var4.getY() - GC.player.getY();
      if (var16 * var16 + var17 * var17 < 0.6 && var18 > -1.0 && var18 < 1.5) {
         this.lII1IlIIlIlIII1lIlI();
         return true;
      }

      if (var1 >= 0 && GC.player.getInventory().getSelectedSlot() != var1) {
         GC.player.getInventory().setSelectedSlot(var1);
         return true;
      }

      BlockPos var13 = var4.getBlockPos();
      if (!var13.equals(this.lIlII1I1ll1) || !this.lIIl11lIl11l1l1lI11I1111I11() && var2 - this.I1llI1l11llllIlI > 1000L) {
         this.lIlII1I1ll1 = var13;
         this.I1llI1l11llllIlI = var2;
         this.llll1IlIII1II1I1lI111II11Il = var2;
         BaritoneAPI.getProvider().getPrimaryBaritone().getCustomGoalProcess().setGoalAndPath(new GoalBlock(var13));
      }

      return true;
   }

   private double I1lIl1II11ll111l1lI1Il(BlockPos var1) {
      double var2 = 0.0;

      for (BlockPos var5 : BlockPos.iterate(var1.add(-1, -1, -1), var1.add(1, 1, 1))) {
         if (!var5.equals(var1) && I1I1lI1Illl1I1Il(var5)) {
            AutoMineFT.l1I1IlllIlI var6 = this.l1I1IIl111Il1l1l(GC.world.getBlockState(var5));
            if (var6 != null) {
               var2 += var6.lIIl1l1IIllIII1II11ll;
            }
         }
      }

      return var2;
   }

   private AutoMineFT() {
      for (AutoMineFT.l1I1IlllIlI var4 : AutoMineFT.l1I1IlllIlI.values()) {
         boolean var5 = var4 != AutoMineFT.l1I1IlllIlI.IlIlIIllIIl11I1ll11l11lllI1l
            && var4 != AutoMineFT.l1I1IlllIlI.IIl111I1I1II1II
            && var4 != AutoMineFT.l1I1IlllIlI.Illl1IlI11l11llll1III1lI1l
            && var4 != AutoMineFT.l1I1IlllIlI.l1lllll1llllIII1llI1;
         this.I1IlllllIll1lll11lI11Il1lI.put(var4, new ListSetting.II1Il11l111II11IIl(this.ores, var4.IIIll1I11llIllII, var5));

         for (Block var7 : var4.l1IlIlIlI11ll) {
            this.Ill1I1I11III1lIlllIlII1ll1.put(var7, var4);
         }
      }
   }

   private static File ll1II1II111l11lI() {
      return new File(org.zenith.II1Il11l111II11IIl.lIIl11l111lIIl1ll, "ftmine/autosell.txt");
   }

   private void II1Il11l111II11IIl(AutoMineFT.IllI1l1l1 var1, long var2) {
      if (this.I1lIl1IIIl1l != var1) {
         this.I1lIl1IIIl1l = var1;
         this.l1lIl111llI1lII11l = var2;
      }
   }

   private void llIII1IlIl() {
      File var1 = ll1II1II111l11lI();

      try {
         Files.createDirectories(var1.toPath().getParent());
         Files.write(var1.toPath(), new ArrayList<>(new TreeSet<>(this.l1I111l1lIlIlIIl1lIII1)), StandardCharsets.UTF_8);
      } catch (IOException var3) {
      }
   }

   private double I1I1l1I11l(ItemStack var1) {
      if (!var1.isEmpty() && !var1.contains(DataComponentTypes.CUSTOM_NAME)) {
         boolean var2 = var1.isOf(Items.DIAMOND) || var1.isOf(Items.DIAMOND_BLOCK);
         if (this.loot.lIl11IlII1Ill111llIll("module.autoMineFT.loot.diamonds") && !var2) {
            return 0.0;
         }

         for (AutoMineFT.l1I1IlllIlI var6 : AutoMineFT.l1I1IlllIlI.values()) {
            if (var6.IlllI1lllII1lI11.contains(var1.getItem()) && (var2 || this.I1IlllllIll1lll11lI11Il1lI.get(var6).isEnabled())) {
               double var7 = var6.lIIl1l1IIllIII1II11ll / 2.2 * (Registries.ITEM.getId(var1.getItem()).getPath().endsWith("_block") ? 9.0 : 1.0);
               return var7 * var1.getCount();
            }
         }

         return 0.0;
      } else {
         return 0.0;
      }
   }

   private BlockHitResult IllI1l1l1(BlockPos var1, Vec3d var2, double var3) {
      Vec3d var5 = Vec3d.ofCenter(var1);
      BlockHitResult var6 = null;
      double var7 = Double.MAX_VALUE;
      Mutable var9 = new Mutable();

      for (Direction var13 : Direction.values()) {
         if (!GC.world.getBlockState(var9.set(var1, var13)).isOpaqueFullCube()) {
            Vec3d var14 = var5.add(var13.getOffsetX() * 0.48, var13.getOffsetY() * 0.48, var13.getOffsetZ() * 0.48);
            double var15 = var2.squaredDistanceTo(var14);
            if (!(var15 > (var3 + 0.5) * (var3 + 0.5)) && !(var15 >= var7)) {
               BlockHitResult var17 = GC.world.raycast(new RaycastContext(var2, var14, ShapeType.OUTLINE, FluidHandling.NONE, GC.player));
               if (var17.getType() == Type.BLOCK && var17.getBlockPos().equals(var1)) {
                  var7 = var15;
                  var6 = new BlockHitResult(var14, var13, var1.toImmutable(), false);
               }
            }
         }
      }

      return var6;
   }

   private static double l1lll11l1l(Vec3d var0, BlockPos var1) {
      double var2 = Math.max(var1.getX(), Math.min(var1.getX() + 1.0, var0.x));
      double var4 = Math.max(var1.getY(), Math.min(var1.getY() + 1.0, var0.y));
      double var6 = Math.max(var1.getZ(), Math.min(var1.getZ() + 1.0, var0.z));
      return var0.squaredDistanceTo(var2, var4, var6);
   }

   @EventTarget
   public void l1lll11l1l(IIIII1111111I11l1l1I1l1I1lI1l var1) {
      if (GC.player != null && this.I1lIl1IIIl1l != AutoMineFT.IllI1l1l1.I11lI1l11Ill1) {
         I1lI1lll1ll11Il var2 = this.lI1lIll1ll111lI();
         if (this.lI1II11lIlI != null && !this.rotation.lIl11IlII1Ill111llIll("module.autoMineFT.rotation.none")) {
            Rotation var5 = I1I111ll.IIIl1llll1lIIlI1lIlII1l1lI1III(this.lI1II11lIlI.subtract(GC.player.getEyePos()));
            GA.II1Il11l111II11IIl(new lllllIIII1l1111IllI(var5, () -> GB.II1Il11l111II11IIl(var2, var5), var2), 7, this);
         } else {
            Rotation var3 = I1ll1lllIII11l1.lllI1l1lIl11llI1ll1llIllllIl();
            if (var3 != null) {
               I1lI1lll1ll11Il var4 = GB.IIIl11IIII11llIIl111l();
               GA.II1Il11l111II11IIl(new lllllIIII1l1111IllI(var3, () -> GB.II1Il11l111II11IIl(var4, var3), var4), 7, this);
            }
         }
      }
   }

   private static boolean I1I1lI1Illl1I1Il(BlockPos var0) {
      return var0.getX() >= 69 && var0.getX() <= 89 && var0.getY() >= 76 && var0.getY() <= 84 && var0.getZ() >= -9 && var0.getZ() <= 11;
   }

   private void lIlII1lIlIllI1lIIl1IIIIll1l(long var1) {
      this.l1II1lI1I1lI1lIII1l1lI1();
      this.lII1IlIIlIlIII1lIlI();
      this.II1Il11l111II11IIl(AutoMineFT.IllI1l1l1.I11I1IIllIl1I1lIIl1, var1);
      if (var1 - this.lIllIll1lI11l >= 15000L) {
         this.lIllIll1lI11l = var1;
         GC.getNetworkHandler().sendChatCommand("warp mine");
      }
   }

   private String III1l11111lllI() {
      return GC.player.getName().getString() + ":" + this.IlI1lllII1IllIl11I1lIIIl();
   }

   private boolean l1I1IlllIlI(ItemStack var1, boolean var2) {
      return II1IlllIIl11l.PacketEvent(var1)
         && l11Il1I1IIl1lll111l1111lllIIl(var1) == var2
         && (!var1.isDamageable() || IllI1IIIllIll111l(var1) > this.minDurability.IlIIl1IIl1IlI1IIl1Il1());
   }

   private boolean I1llll1lIlI1Ill1l11l1l1l() {
      if (!this.rotation.lIl11IlII1Ill111llIll("module.autoMineFT.rotation.none") && this.lI1II11lIlI != null) {
         BlockHitResult var1 = this.Il1lI1l1lIl1lIIl();
         if (var1 != null && var1.getBlockPos().equals(this.l111l111llll1I1I)) {
            this.llll1II1lI1Illll1II11l1 = var1.getSide();
            return true;
         } else {
            return false;
         }
      } else {
         return true;
      }
   }

   private void IlI1III1IIl() {
      this.II1lI11Il1IlI11l1lI1II1();
      this.IllIIIlIlII.clear();
      this.lllll1I1lI1I111l11l11.clear();
      this.lIlII1I1ll1 = null;
   }

   private static boolean II1ll11lIl1l1I1ll1lllI1l(ItemStack var0) {
      return !var0.isEmpty() && lI11IlIIIl1IIlIIlIl.contains(var0.getItem()) && !var0.contains(DataComponentTypes.CUSTOM_NAME);
   }

   private void I1I1lI1Illl1I1Il() {
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (GC.player != null && GC.world != null && GC.interactionManager != null) {
         this.ticks++;
         this.II1l1Il11I1I111l111lll1llI11 = false;
         long var2 = System.currentTimeMillis();
         this.Il1lIIlI1llI1l1();
         this.III1III1l1lIlIl1I1();
         this.IlII1111lllIlllIlllII(var2);
         this.II1IlIl11I1I11IlI1III1llll.entrySet().removeIf(var1x -> var1x.getValue() < this.ticks);
         if (this.I1lIl1IIIl1l == AutoMineFT.IllI1l1l1.I11lI1l11Ill1) {
            this.ll1l11l11l1llI1(var2);
         } else if (GC.currentScreen instanceof HandledScreen && !(GC.currentScreen instanceof InventoryScreen)) {
            this.l1II1lI1I1lI1lIII1l1lI1();
            this.lII1IlIIlIlIII1lIlI();
         } else if (!this.lII1llllIIIl111IllIlI(var2)) {
            if (!this.I1l1IIIIl111IIlI()) {
               this.lIlII1lIlIllI1lIIl1IIIIll1l(var2);
            } else if (this.autoSell.isEnabled()
               && var2 >= this.I1II1IIlIlllII
               && !this.l1I111l1lIlIlIIl1lIII1.contains(this.III1l11111lllI())) {
               this.l1IlI1lll(var2);
            } else if (!this.I111lI11lI1lIIIlll11l()) {
               this.Il1II11111lIl1l1lllllllI11I(var2);
            }
         }
      }
   }

   private void III1III1l1lIlIl1I1() {
      if (this.IlIIIlllIl1Il1lIl1III) {
         this.IlIIIlllIl1Il1lIl1III = false;
         if (this.l111l111llll1I1I != null) {
            this.IllIIIlIlII.add(this.l111l111llll1I1I);
            this.l1II1lI1I1lI1lIII1l1lI1();
         }

         if (this.lIlII1I1ll1 != null) {
            this.lllll1I1lI1I111l11l11.put(this.lIlII1I1ll1, System.currentTimeMillis() + 60000L);
            this.lII1IlIIlIlIII1lIlI();
         }
      }
   }

   private void notice(String var1) {
      if (!var1.equals(this.l1llllIIlll11)) {
         this.l1llllIIlll11 = var1;
         I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("AutoMineFT: " + var1);
      }
   }

   private AutoMineFT.l1I1IlllIlI l1I1IIl111Il1l1l(BlockState var1) {
      AutoMineFT.l1I1IlllIlI var2 = this.Ill1I1I11III1lIlllIlII1ll1.get(var1.getBlock());
      return var2 != null && this.I1IlllllIll1lll11lI11Il1lI.get(var2).isEnabled() ? var2 : null;
   }

   private boolean lII1llllIIIl111IllIlI(long var1) {
      int var3 = this.IlI1lllII1IllIl11I1lIIIl();
      if (var3 < 0) {
         List var4 = this.III1I11l1l1l1();
         int var5 = this.l1lI1Il111II1lll11Il1ll111I > 0 ? this.l1lI1Il111II1lll11Il1ll111I : (var4.isEmpty() ? -1 : (Integer)var4.getFirst());
         this.l1II1lI1I1lI1lIII1l1lI1();
         this.lII1IlIIlIlIII1lIlI();
         this.II1Il11l111II11IIl(AutoMineFT.IllI1l1l1.l1lll11lll1IIlIIIII11l1l11lIl, var1);
         if (var5 > 0) {
            this.l1lll11l1l(var5, var1);
         } else {
            this.notice("Не на анархии: зайди на анархию или впиши их в настройку «Анархии»");
         }

         return true;
      } else if (this.l1lI1Il111II1lll11Il1ll111I > 0 && var3 != this.l1lI1Il111II1lll11Il1ll111I) {
         this.l1II1lI1I1lI1lIII1l1lI1();
         this.lII1IlIIlIlIII1lIlI();
         this.II1Il11l111II11IIl(AutoMineFT.IllI1l1l1.l1lll11lll1IIlIIIII11l1l11lIl, var1);
         this.l1lll11l1l(this.l1lI1Il111II1lll11Il1ll111I, var1);
         if (var1 - this.l1lIl111llI1lII11l > 30000L) {
            this.notice("Не удалось перейти на " + this.l1lI1Il111II1lll11Il1ll111I + ", остаюсь на " + var3);
            this.l1lI1Il111II1lll11Il1ll111I = var3;
         }

         return true;
      } else {
         if (this.l1lI1Il111II1lll11Il1ll111I != var3) {
            this.l1lI1Il111II1lll11Il1ll111I = var3;
            this.IlI1III1IIl();
         }

         if (this.I1lIl1IIIl1l == AutoMineFT.IllI1l1l1.l1lll11lll1IIlIIIII11l1l11lIl) {
            this.II1Il11l111II11IIl(AutoMineFT.IllI1l1l1.I11I1IIllIl1I1lIIl1, var1);
         }

         return false;
      }
   }

   private boolean I1l1IIIIl111IIlI() {
      double var1 = GC.player.getX();
      double var3 = GC.player.getY();
      double var5 = GC.player.getZ();
      return var1 >= 55.0 && var1 <= 104.0 && var5 >= -23.0 && var5 <= 26.0 && var3 >= 72.0 && var3 <= 96.0;
   }

   private void II1Il11l111II11IIl(AutoMineFT.l1lll11l1l var1, int var2) {
      PlayerInventory var3 = GC.player.getInventory();
      if (var3.getSelectedSlot() != var2) {
         if (GC.interactionManager.isBreakingBlock()) {
            GC.interactionManager.cancelBlockBreaking();
         }

         var3.setSelectedSlot(var2);
         this.II1l1Il11I1I111l111lll1llI11 = true;
         this.l111l111llll1I1I = var1.pos();
         this.llll1II1lI1Illll1II11l1 = var1.l1llIlI1IlI1I111Ill1111();
         this.lI1II11lIlI = var1.l1Ill1lIl1IIIlI();
         this.IIlIIlIlIIlIII1l = var1.II1I111II();
      } else {
         if (!var1.pos().equals(this.l111l111llll1I1I) && this.l111l111llll1I1I != null && GC.interactionManager.isBreakingBlock()) {
            GC.interactionManager.cancelBlockBreaking();
         }

         this.l111l111llll1I1I = var1.pos();
         this.llll1II1lI1Illll1II11l1 = var1.l1llIlI1IlI1I111Ill1111();
         this.lI1II11lIlI = var1.l1Ill1lIl1IIIlI();
         this.IIlIIlIlIIlIII1l = var1.II1I111II();
         if (!this.II1l1Il11I1I111l111lll1llI11 && this.I1llll1lIlI1Ill1l11l1l1l()) {
            ClientPlayerInteractionManager var4 = GC.interactionManager;
            ClientPlayerInteractionManagerAccessor var5 = (ClientPlayerInteractionManagerAccessor)var4;
            ItemStack var6 = GC.player.getMainHandStack();
            if (var4.breakingBlock && this.l111l111llll1I1I.equals(var5.zenith$getCurrentBreakingPos()) && var5.zenith$getSelectedStack().isOf(var6.getItem())) {
               var5.zenith$setSelectedStack(var6);
            }

            if (var4.updateBlockBreakingProgress(this.l111l111llll1I1I, this.llll1II1lI1Illll1II11l1)) {
               GC.player.swingHand(Hand.MAIN_HAND);
            }

            int var7 = (int)this.breakDelay.IlIIl1IIl1IlI1IIl1Il1();
            if (GC.interactionManager.blockBreakingCooldown > var7) {
               GC.interactionManager.blockBreakingCooldown = var7;
            }
         } else {
            if (GC.interactionManager.blockBreakingCooldown > 0) {
               GC.interactionManager.blockBreakingCooldown--;
            }
         }
      }
   }

   private void Il11lI1ll1111IIl1llIIlllI1() {
      for (Entry var2 : this.l1Ill1lI11lIllI1I1l1II11l.entrySet()) {
         ((Setting)var2.getKey()).value = var2.getValue();
      }

      this.l1Ill1lI11lIllI1I1l1II11l.clear();
   }

   private void lI1lI11lI1l1111() {
      if (!this.IIIl11lllllIIlll1llI1) {
         this.IIIl11lllllIIlll1llI1 = true;
         File var1 = ll1II1II111l11lI();
         if (var1.isFile()) {
            try {
               for (String var3 : Files.readAllLines(var1.toPath(), StandardCharsets.UTF_8)) {
                  if (!var3.isBlank()) {
                     this.l1I111l1lIlIlIIl1lIII1.add(var3.trim());
                  }
               }
            } catch (IOException var4) {
            }
         }
      }
   }

   private void IlII1111lllIlllIlllII(long var1) {
      if (this.ticks % 10 == 0) {
         int var3 = this.IlI1lllII1IllIl11I1lIIIl();
         if (var3 >= 0 && !(GC.player.getEntityPos().distanceTo(lIIIIll11II1lll1IlIII1l) > 64.0)) {
            AutoMineFT.II1Il11l111II11IIl var4 = this.l11lI11llI1I111I1lllll1I.computeIfAbsent(var3, var0 -> new AutoMineFT.II1Il11l111II11IIl());
            Box var5 = new Box(
               lIIIIll11II1lll1IlIII1l.x - 1.5,
               lIIIIll11II1lll1IlIII1l.y - 2.5,
               lIIIIll11II1lll1IlIII1l.z - 1.5,
               lIIIIll11II1lll1IlIII1l.x + 1.5,
               lIIIIll11II1lll1IlIII1l.y + 2.5,
               lIIIIll11II1lll1IlIII1l.z + 1.5
            );

            for (Entity var7 : GC.world.getOtherEntities(GC.player, var5, var0 -> var0 instanceof ArmorStandEntity && var0.hasCustomName())) {
               Text var8 = var7.getCustomName();
               if (var8 != null) {
                  String var9 = var8.getString().trim();
                  Matcher var10 = l1Illllll1lII1lllIll1.matcher(var9);
                  if (var10.find()) {
                     var4.I1l11lIl1I1llIl = var10.group(1).trim();
                  } else {
                     Matcher var11 = ll1IIll11Illl1I1lI1I1.matcher(var9);
                     if (var11.matches()) {
                        int var12 = Integer.parseInt(var11.group(1)) * 60 + Integer.parseInt(var11.group(2));
                        var4.lI111IIl1l11l1II1llIlI1l = var1 + var12 * 1000L;
                        if (var4.lII1Il1l1l1Il1IllllIlllI11 >= 0 && var12 > var4.lII1Il1l1l1Il1IllllIlllI11 + 20 && var3 == this.l1lI1Il111II1lll11Il1ll111I) {
                           this.notice("Шахта обновилась" + (var4.I1l11lIl1I1llIl.isEmpty() ? "" : " (была следующей: " + var4.I1l11lIl1I1llIl + ")"));
                           this.IlI1III1IIl();
                           if (this.I1lIl1IIIl1l == AutoMineFT.IllI1l1l1.I1I1IIl1IIIlll111lIllllIl1IlI) {
                              this.II1Il11l111II11IIl(AutoMineFT.IllI1l1l1.ll11IIlII1, var1);
                           }
                        }

                        var4.lII1Il1l1l1Il1IllllIlllI11 = var12;
                     }
                  }
               }
            }
         }
      }
   }

   private static boolean l1lll11l1l(ItemStack var0, String var1) {
      LoreComponent var2 = (LoreComponent)var0.get(DataComponentTypes.LORE);
      if (var2 == null) {
         return false;
      }

      for (Text var4 : var2.lines()) {
         if (var4.getString().contains(var1)) {
            return true;
         }
      }

      return false;
   }

   private double Il11l11I1lI1IlI1II1IIl1() {
      return Math.min(this.mineReach.IlIIl1IIl1IlI1IIl1Il1(), GC.player.getBlockInteractionRange() - 0.25);
   }

   public boolean lI1IlIl11lIl1111l() {
      return this.isEnabled() && this.rotation.lIl11IlII1Ill111llIll("module.autoMineFT.rotation.bcError");
   }

   private AutoMineFT.l1lll11l1l II1Il11l111II11IIl(BlockPos var1, Vec3d var2, double var3, boolean var5, boolean var6) {
      AutoMineFT.l1I1IlllIlI var7 = this.l1I1IIl111Il1l1l(GC.world.getBlockState(var1));
      if (var7 == null) {
         return null;
      }

      BlockPos var8 = var1;
      double var9 = var7.lIIl1l1IIllIII1II11ll;
      BlockHitResult var11 = this.IllI1l1l1(var1, var2, var3);
      if (var11 == null) {
         BlockPos var12 = this.lIll1Il1lll111l11l1I1llllI(var2, var1.toCenterPos());
         if (var12 == null
            || !I1I1lI1Illl1I1Il(var12)
            || this.IllIIIlIlII.contains(var12)
            || this.II1IlIl11I1I11IlI1III1llll.containsKey(var12)
            || l1lll11l1l(var2, var12) > var3 * var3) {
            return null;
         }

         var11 = this.IllI1l1l1(var12, var2, var3);
         if (var11 == null) {
            return null;
         }

         var8 = var12;
         var9 *= 0.5;
      }

      boolean var13 = this.II1Il11l111II11IIl(var8, var8.equals(var1) ? var7 : null, var5, var6);
      if (var13) {
         var9 += this.I1lIl1II11ll111l1lI1Il(var8) * 0.5;
      }

      return new AutoMineFT.l1lll11l1l(var8, var11.getSide(), var11.getPos(), var9, var13);
   }

   private void l1IllI1l1lI1l1lII1() {
      Settings var1 = BaritoneAPI.getSettings();
      this.II1Il11l111II11IIl(var1.allowPlace, Boolean.FALSE);
      this.II1Il11l111II11IIl(var1.allowBreak, Boolean.TRUE);
      this.II1Il11l111II11IIl(var1.autoTool, Boolean.FALSE);
      this.II1Il11l111II11IIl(var1.allowSprint, Boolean.TRUE);
      this.II1Il11l111II11IIl(var1.allowParkour, Boolean.TRUE);
      this.II1Il11l111II11IIl(var1.maxFallHeightNoWater, Integer.valueOf(5));
      this.II1Il11l111II11IIl(var1.blockFreeLook, Boolean.TRUE);
      this.II1Il11l111II11IIl(var1.randomLooking, 0.0);
      this.II1Il11l111II11IIl(var1.randomLooking113, 0.0);
      this.II1Il11l111II11IIl(var1.primaryTimeoutMS, Long.valueOf(250L));
      this.II1Il11l111II11IIl(var1.failureTimeoutMS, Long.valueOf(1000L));
      this.II1Il11l111II11IIl(var1.planAheadPrimaryTimeoutMS, Long.valueOf(500L));
      this.II1Il11l111II11IIl(var1.planAheadFailureTimeoutMS, Long.valueOf(1500L));
   }

   private void l1I1IlllIlI(long var1, boolean var3) {
      if (GC.currentScreen instanceof HandledScreen) {
         GC.player.closeHandledScreen();
      }

      this.II1Il11l111II11IIl(AutoMineFT.IllI1l1l1.ll11IIlII1, var1);
      if (var3) {
         this.l1I111l1lIlIlIIl1lIII1.add(this.III1l11111lllI());
         this.llIII1IlIl();
         this.notice("Авто-скупка на анархии " + this.IlI1lllII1IllIl11I1lIIIl() + " включена — дальше сервер продаёт сам");
      } else {
         this.I1II1IIlIlllII = var1 + 120000L;
         this.notice("Скупщик не ответил — авто-скупку попробую через 2 минуты");
      }
   }

   private int II1IIlI11I1IlIllIIIIII111lll1I(boolean var1) {
      PlayerInventory var2 = GC.player.getInventory();
      int var3 = -1;

      for (int var4 = 0; var4 < 9; var4++) {
         ItemStack var5 = var2.getStack(var4);
         if (this.l1I1IlllIlI(var5, var1) && (var3 < 0 || IllI1IIIllIll111l(var5) > IllI1IIIllIll111l(var2.getStack(var3)))) {
            var3 = var4;
         }
      }

      return var3;
   }

   private static int I1IIIIl1lIIlI1Il1lIl1lIII1lI(int var0) {
      return var0 < 9 ? var0 + 36 : var0;
   }

   private void II1ll11lIl11IlIll1Il111l11() {
      try {
         BaritoneAPI.getProvider().getPrimaryBaritone().getPathingBehavior().cancelEverything();
      } catch (Throwable var2) {
      }
   }

   private <ratioSetting> void II1Il11l111II11IIl(Setting<ratioSetting> var1, ratioSetting var2) {
      if (!this.l1Ill1lI11lIllI1I1l1II11l.containsKey(var1)) {
         this.l1Ill1lI11lIllI1I1l1II11l.put(var1, var1.value);
      }

      var1.value = var2;
   }

   private void II1lI11Il1IlI11l1lI1II1() {
      this.l1II1lI1I1lI1lIII1l1lI1();
      this.II1IlIl11I1I11IlI1III1llll.clear();
   }

   private void lII11l11I1lIl11II11II1Il1lll(long var1) {
      this.l1II1lI1I1lI1lIII1l1lI1();
      this.lII1IlIIlIlIII1lIlI();
      int var3 = this.IlI1lllII1IllIl11I1lIIIl();
      AutoMineFT.II1Il11l111II11IIl var4 = this.l11lI11llI1I111I1lllll1I.computeIfAbsent(var3, var0 -> new AutoMineFT.II1Il11l111II11IIl());
      if (this.I1lIl1IIIl1l != AutoMineFT.IllI1l1l1.I1I1IIl1IIIlll111lIllllIl1IlI) {
         var4.II11lIllll = var1;
      }

      List var5 = this.III1I11l1l1l1();
      double var6 = this.II1Il11l111II11IIl(var3, var1, 0L);
      long var8 = II1Il11l111II11IIl(var4, var1);
      boolean var10 = var5.isEmpty() || var8 != 0L && var8 - var1 <= this.waitReset.IlIIl1IIl1IlI1IIl1Il1() * 1000.0;
      int var11 = var3;
      double var12 = var6;
      if (!var10) {
         for (int var15 : var5) {
            if (var15 != var3) {
               double var16 = this.II1Il11l111II11IIl(var15, var1, 9500L);
               if (var16 + 5000.0 < var12) {
                  var12 = var16;
                  var11 = var15;
               }
            }
         }
      }

      if (var11 == var3) {
         if (this.I1lIl1IIIl1l != AutoMineFT.IllI1l1l1.I1I1IIl1IIIlll111lIllllIl1IlI) {
            this.notice("Шахта выкопана — жду обновления" + (var8 == 0L ? "" : " (" + (var8 - var1) / 1000L + " с)"));
         }

         this.II1Il11l111II11IIl(AutoMineFT.IllI1l1l1.I1I1IIl1IIIlll111lIllllIl1IlI, var1);
      } else {
         this.notice("Шахта выкопана — иду на " + var11);
         this.l1lI1Il111II1lll11Il1ll111I = var11;
         this.II1Il11l111II11IIl(AutoMineFT.IllI1l1l1.l1lll11lll1IIlIIIII11l1l11lIl, var1);
         this.l1lll11l1l(var11, var1);
      }
   }

   private BlockHitResult Il1lI1l1lIl1lIIl() {
      BlockHitResult var1 = lIIII11lIIl1.II1Il11l111II11IIl(
         GC.player.getEyePos(), GA.I1IIIII1IIlIIllIlI1I1l1l1lIII(), GC.player.getBlockInteractionRange() + 1.0, var0 -> true
      );
      return var1 != null && var1.getType() == Type.BLOCK ? var1 : null;
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (var1.Ill1ll1I11l1lllIIl() && var1.lII11l1II11lllI111I1l1I1l1() instanceof GameMessageS2CPacket var2 && !var2.overlay()) {
         String var4 = var2.content().getString();
         if (var4.contains("не можете ломать блоки")) {
            this.IlIIIlllIl1Il1lIl1III = true;
         } else if (var4.contains("Авто-скупка") && var4.contains("включена")) {
            this.I1l1l1ll1IIl1Il1 = true;
         }
      }
   }

   private void IIIII1II11IIIII11l11IlIIlIllI() {
      if (this.l111l111llll1I1I != null && GC.world.getBlockState(this.l111l111llll1I1I).isAir()) {
         if (this.IIlIIlIlIIlIII1l) {
            int var1 = this.ticks + this.Il1l11II11I();

            for (BlockPos var3 : BlockPos.iterate(this.l111l111llll1I1I.add(-1, -1, -1), this.l111l111llll1I1I.add(1, 1, 1))) {
               if (I1I1lI1Illl1I1Il(var3) && !GC.world.getBlockState(var3).isAir()) {
                  this.II1IlIl11I1I11IlI1III1llll.put(var3.toImmutable(), var1);
               }
            }
         }

         if (this.Ill11IlllII) {
            this.Ill11IlllII = false;
            this.l11I1lIl1lIlll1I1IllllIll1l = 0;
            this.I1llI1l11llllIlI = 0L;
         }

         this.l111l111llll1I1I = null;
         this.lI1II11lIlI = null;
      }
   }

   private boolean lIIl11lIl11l1l1lI11I1111I11() {
      try {
         IPathingBehavior var1 = BaritoneAPI.getProvider().getPrimaryBaritone().getPathingBehavior();
         return var1.hasPath() || var1.getInProgress().isPresent();
      } catch (Throwable var2) {
         return false;
      }
   }

   private boolean I111lI11lI1lIIIlll11l() {
      if (GC.currentScreen != null && !(GC.currentScreen instanceof InventoryScreen)) {
         return false;
      }

      if (GC.player.currentScreenHandler == GC.player.playerScreenHandler
         && this.IIll1l1lllIIll1lIll1 >= 1
         && GC.player.playerScreenHandler.getCursorStack().isEmpty()) {
         PlayerInventory var1 = GC.player.getInventory();

         for (boolean var5 : new boolean[]{false, true}) {
            if (this.II1IIlI11I1IlIllIIIIII111lll1I(var5) < 0) {
               for (int var6 = 9; var6 < 36; var6++) {
                  if (this.l1I1IlllIlI(var1.getStack(var6), var5)) {
                     int var7 = this.lI11I11I1Il1IlI1IlI1lI();
                     if (var7 >= 0) {
                        this.II1Il11l111II11IIl(var6, var7, SlotActionType.SWAP);
                        return true;
                     }
                     break;
                  }
               }
            }
         }

         int var8 = this.II111l11IlIlII111Il();
         if (var8 >= this.keepFree.IlIIl1IIl1IlI1IIl1Il1()) {
            this.Il1Il1IIllII1IIIIII1ll111 = false;
            return false;
         }

         if (this.dropJunk.isEnabled()) {
            int var9 = -1;

            for (int var10 = 35; var10 >= 0; var10--) {
               ItemStack var11 = var1.getStack(var10);
               if (II1ll11lIl1l1I1ll1lllI1l(var11)
                  && var10 != var1.getSelectedSlot()
                  && (var9 < 0 || var10 >= 9 && var9 < 9 || var10 >= 9 == var9 >= 9 && var11.getCount() > var1.getStack(var9).getCount())) {
                  var9 = var10;
               }
            }

            if (var9 >= 0) {
               this.II1Il11l111II11IIl(I1IIIIl1lIIlI1Il1lIl1lIII1lI(var9), 1, SlotActionType.THROW);
               return true;
            }
         }

         if (var8 == 0 && !this.Il1Il1IIllII1IIIIII1ll111) {
            this.Il1Il1IIllII1IIIIII1ll111 = true;
            this.notice("Инвентарь забит не мусором — освободи место: авто-скупка продаёт только товары скупщика");
         }

         return false;
      } else {
         return false;
      }
   }

   private int lI11I11I1Il1IlI1IlI1lI() {
      PlayerInventory var1 = GC.player.getInventory();
      int var2 = -1;

      for (int var3 = 0; var3 < 9; var3++) {
         ItemStack var4 = var1.getStack(var3);
         if (var4.isEmpty() || II1ll11lIl1l1I1ll1lllI1l(var4)) {
            return var3;
         }

         if (!II1IlllIIl11l.PacketEvent(var4) && var2 < 0) {
            var2 = var3;
         }
      }

      return var2;
   }

   private static int IllI1IIIllIll111l(ItemStack var0) {
      return var0.getMaxDamage() - var0.getDamage();
   }

   private boolean II1Il11l111II11IIl(BlockPos var1, AutoMineFT.l1I1IlllIlI var2, boolean var3, boolean var4) {
      if (!var4) {
         return false;
      } else if (!var3 || this.pickaxe.lIl11IlII1Ill111llIll("module.autoMineFT.pickaxe.bulldozer")) {
         return true;
      } else if (this.pickaxe.lIl11IlII1Ill111llIll("module.autoMineFT.pickaxe.normal")) {
         return false;
      } else {
         return var2 != null && var2.Il1I1l1ll1llI1 && this.bulldozerSmelt.isEnabled()
            ? true
            : this.EmoteManager(var1) >= this.bulldozerMin.IlIIl1IIl1IlI1IIl1Il1();
      }
   }

   public static final class II1Il11l111II11IIl {
      private String I1l11lIl1I1llIl = "";
      private long lI111IIl1l11l1II1llIlI1l;
      private long II11lIllll;
      private int lII1Il1l1l1Il1IllllIlllI11 = -1;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }

   enum IllI1l1l1 {
      l1lll11lll1IIlIIIII11l1l11lIl,
      I11I1IIllIl1I1lIIl1,
      ll11IIlII1,
      I1I1IIl1IIIlll111lIllllIl1IlI,
      I11lI1l11Ill1;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   enum l1I1IlllIlI {
      II1I1IIl1II1l111I1llllI(
         "module.autoMineFT.ore.diamond",
         4400,
         false,
         List.of(Blocks.DIAMOND_ORE, Blocks.DEEPSLATE_DIAMOND_ORE, Blocks.DIAMOND_BLOCK),
         List.of(Items.DIAMOND, Items.DIAMOND_BLOCK)
      ),
      l1Illll111llIIIlI1II111l1lIl(
         "module.autoMineFT.ore.emerald",
         2000,
         false,
         List.of(Blocks.EMERALD_ORE, Blocks.DEEPSLATE_EMERALD_ORE, Blocks.EMERALD_BLOCK),
         List.of(Items.EMERALD, Items.EMERALD_BLOCK)
      ),
      IlIl1I1IIIll1l1I1lll11Il11I1(
         "module.autoMineFT.ore.gold",
         570,
         true,
         List.of(Blocks.GOLD_ORE, Blocks.DEEPSLATE_GOLD_ORE, Blocks.GOLD_BLOCK, Blocks.RAW_GOLD_BLOCK),
         List.of(Items.GOLD_INGOT, Items.RAW_GOLD, Items.GOLD_BLOCK, Items.RAW_GOLD_BLOCK)
      ),
      I1II1IlIII111lI(
         "module.autoMineFT.ore.iron",
         440,
         true,
         List.of(Blocks.IRON_ORE, Blocks.DEEPSLATE_IRON_ORE, Blocks.IRON_BLOCK, Blocks.RAW_IRON_BLOCK),
         List.of(Items.IRON_INGOT, Items.RAW_IRON, Items.IRON_BLOCK, Items.RAW_IRON_BLOCK)
      ),
      I1ll1I1IIll11llllII1IlIllII11(
         "module.autoMineFT.ore.copper",
         400,
         true,
         List.of(Blocks.COPPER_ORE, Blocks.DEEPSLATE_COPPER_ORE, Blocks.RAW_COPPER_BLOCK),
         List.of(Items.COPPER_INGOT, Items.RAW_COPPER, Items.RAW_COPPER_BLOCK)
      ),
      l1lllll1llllIII1llI1("module.autoMineFT.ore.quartz", 220, false, List.of(Blocks.NETHER_QUARTZ_ORE), List.of(Items.QUARTZ)),
      IlIlIIllIIl11I1ll11l11lllI1l(
         "module.autoMineFT.ore.lapis",
         120,
         false,
         List.of(Blocks.LAPIS_ORE, Blocks.DEEPSLATE_LAPIS_ORE, Blocks.LAPIS_BLOCK),
         List.of(Items.LAPIS_LAZULI, Items.LAPIS_BLOCK)
      ),
      IIl111I1I1II1II(
         "module.autoMineFT.ore.redstone",
         90,
         false,
         List.of(Blocks.REDSTONE_ORE, Blocks.DEEPSLATE_REDSTONE_ORE, Blocks.REDSTONE_BLOCK),
         List.of(Items.REDSTONE, Items.REDSTONE_BLOCK)
      ),
      Illl1IlI11l11llll1III1lI1l(
         "module.autoMineFT.ore.coal", 45, false, List.of(Blocks.COAL_ORE, Blocks.DEEPSLATE_COAL_ORE, Blocks.COAL_BLOCK), List.of(Items.COAL, Items.COAL_BLOCK)
      );

      private final String IIIll1I11llIllII;
      private final int lIIl1l1IIllIII1II11ll;
      private final boolean Il1I1l1ll1llI1;
      private final List<Block> l1IlIlIlI11ll;
      private final List<Item> IlllI1lllII1lI11;
      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }

      l1I1IlllIlI(String var3, int var4, boolean var5, List<Block> var6, List<Item> var7) {
         this.IIIll1I11llIllII = var3;
         this.lIIl1l1IIllIII1II11ll = var4;
         this.Il1I1l1ll1llI1 = var5;
         this.l1IlIlIlI11ll = var6;
         this.IlllI1lllII1lI11 = var7;
      }
   }

   public static final class l1lll11l1l {
      private final BlockPos lI1lII1llIlIlIIl1llIlI1l;
      private final Direction IlIIIIlI1l1;
      private final Vec3d lIlII1II11I;
      private final double l1ll1Il1II1Il1l1IlllIllI;
      private final boolean Il1I1IIII1;
      private static final int __avt = 23070;

      public Direction l1llIlI1IlI1I111Ill1111() {
         return this.IlIIIIlI1l1;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.lI1lII1llIlIlIIl1llIlI1l, this.IlIIIIlI1l1, this.lIlII1II11I, this.l1ll1Il1II1Il1l1IlllIllI, this.Il1I1IIII1);
      }

      public BlockPos pos() {
         return this.lI1lII1llIlIlIIl1llIlI1l;
      }

      public Vec3d l1Ill1lIl1IIIlI() {
         return this.lIlII1II11I;
      }

      public boolean II1I111II() {
         return this.Il1I1IIII1;
      }

      @Override
      public final String toString() {
         return "l1lll11l1l[" + "pos=" + this.lI1lII1llIlIlIIl1llIlI1l + ", " + "side=" + this.IlIIIIlI1l1 + ", " + "point=" + this.lIlII1II11I + ", " + "value=" + this.l1ll1Il1II1Il1l1IlllIllI + ", " + "bulldozer=" + this.Il1I1IIII1 + "]";
      }

      private l1lll11l1l(BlockPos var1, Direction var2, Vec3d var3, double var4, boolean var6) {
         this.lI1lII1llIlIlIIl1llIlI1l = var1;
         this.IlIIIIlI1l1 = var2;
         this.lIlII1II11I = var3;
         this.l1ll1Il1II1Il1l1IlllIllI = var4;
         this.Il1I1IIII1 = var6;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public double value() {
         return this.l1ll1Il1II1Il1l1IlllIllI;
      }
   }
}
