package org.zenith.client.modules.impl.player;

import baritone.api.BaritoneAPI;
import baritone.api.Settings;
import baritone.api.Settings.Setting;
import baritone.api.pathing.goals.GoalBlock;
import baritone.api.pathing.goals.GoalRunAway;
import baritone.api.pathing.path.IPathExecutor;
import com.darkmagician6.eventapi.EventTarget;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.DecoratedPotBlockEntity;
import net.minecraft.client.gui.screen.DeathScreen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.util.InputUtil;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;
import org.zenith.Color;
import org.zenith.I111Ill1lIllIIIl;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.I1ll1lllIII11l1;
import org.zenith.Rotation;
import org.zenith.IIIII1111111I11l1l1I1l1I1lI1l;
import org.zenith.IIlIIIIl1llI;
import org.zenith.IlI11lIIlIl1Il1I1lI;
import org.zenith.GroupSetting;
import org.zenith.NumberSetting;
import org.zenith.Illl1IlIlI1Il11ll11;
import org.zenith.Module;
import org.zenith.StringSetting;
import org.zenith.l1lII1IllIII;
import org.zenith.BooleanSetting;
import org.zenith.AutoWardenManager;
import org.zenith.Setting;
import org.zenith.Render2DEvent;
import org.zenith.PlayerTickEvent;
import org.zenith.PlayerInputEvent;
import org.zenith.lllllIIII1l1111IllI;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.base.rotation.mods.Ill111IlI11l;
import org.zenith.base.rotation.mods.l11IllI1I11;
import org.zenith.base.rotation.mods.lIIl11l111lIIl1ll;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.CustomDrawContext;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "EndLooter", category = ModuleCategory.PLAYER, description = "module.endlooter.description")
@Allow2Generation(level = GenerationLevel.FAST)
public class EndLooter extends Module {
   public static final EndLooter IlIlIIl1IllllIlIIllI1 = new EndLooter();
   private final BooleanSetting useSpeed = new BooleanSetting("module.endLooter.useSpeed", "module.endLooter.useSpeed.desc", false);
   private final BooleanSetting useBrush = new BooleanSetting("module.endLooter.useBrush", "module.endLooter.useBrush.desc", true);
   private final NumberSetting scanRadius = new NumberSetting(
      "module.endLooter.scanRadius", 96.0F, 16.0F, 128.0F, 8.0F, "module.endLooter.scanRadius.desc", "b"
   );
   private final NumberSetting playerRadius = new NumberSetting(
      "module.endLooter.playerRadius", 16.0F, 0.0F, 32.0F, 1.0F, "module.endLooter.playerRadius.desc", "b"
   );
   private final BooleanSetting debug = new BooleanSetting("module.endLooter.debug", "module.endLooter.debug.desc", false);
   private final StringSetting homeAnarchy = new StringSetting(
      "module.endLooter.homeAnarchy", "module.endLooter.homeAnarchy.desc", "", "module.endLooter.homeAnarchy.hint"
   );
   private final StringSetting lootAnarchies = new StringSetting(
      "module.endLooter.lootAnarchies", "module.endLooter.lootAnarchies.desc", "", "101, 102"
   );
   private final StringSetting dungeonCommand = new StringSetting(
      "module.endLooter.dungeonCommand", "module.endLooter.dungeonCommand.desc", "home", "home"
   );
   private final GroupSetting anarchies = new GroupSetting(
      "module.endLooter.anarchies", "module.endLooter.anarchies.desc", this.homeAnarchy, this.lootAnarchies, this.dungeonCommand
   );
   private final List<Integer> IlII11II1Ill = new ArrayList<>();
   private String l1I1l1lI1lIllIIIlllll1IIIll;
   private final Map<BlockPos, Long> Illl1Il1llIll1l1l11lIIIllllIl = new HashMap<>();
   private final Map<Integer, Long> lI1Il11lI1IIlI111l1llll = new HashMap<>();
   private Rotation lI1l11II1IIIIIIII1;
   private final lIIl11l111lIIl1ll I11l11llII1I1l = new lIIl11l111lIIl1ll();
   private final l11IllI1I11 l1111lll1llI1I1Illl11 = new l11IllI1I11();
   private final Ill111IlI11l l11IlIlIIIIll1lI1I1lIl11I1l = new Ill111IlI11l(1.15F, 3, 7);
   private final IIlIIIIl1llI llIll1II1II1lll1I1111lI1Il = new IIlIIIIl1llI(this::II1Il11I11lIlII1I1l11lIlIIl1l);
   private long lIIIIl1IIIIIIIllllI;
   private boolean l1lII111lllII1I1II1lI1l111I;
   private final IlI11lIIlIl1Il1I1lI l11IIlII1IIIlI11l11I11l11I = new IlI11lIIlIl1Il1I1lI();
   private final IlI11lIIlIl1Il1I1lI IIl1l11I11lIII1lIlll1I11 = new IlI11lIIlIl1Il1I1lI();
   private final IlI11lIIlIl1Il1I1lI llI1Illlll = new IlI11lIIlIl1Il1I1lI();
   private final IlI11lIIlIl1Il1I1lI l111I1l1lI111IIl = new IlI11lIIlIl1Il1I1lI();
   private final Map<Setting<?>, Object> I1lIlI1l1IlII1lIIll1l1lII = new HashMap<>();
   private static final long I11llIll11I1 = 6000L;
   private static final long IIl11lIllIl1I1ll = 60000L;
   private static final long II11IIII1ll1Ill1lIl1llII111 = 650L;
   private static final int II1lI11lIl1I111 = 2;
   private static final int lI1I1Ill1llI1III = 9;
   private static final long III1IIl11II1l111lII1111lIl1l1l = 12000L;
   private static final double lI1l11I11I1llI1I1I1l = 10.0;
   private EndLooter.l1I1IlllIlI lI1ll1lIlII11l11II111I = EndLooter.l1I1IlllIlI.lI1Il1I11lI1IlIll1l1;
   private int IlI11llll1l1II11I1I1l = 1;
   private boolean ll1I11IlIl111IIllIIII1Il1;
   private List<BlockPos> lIII11llIIl1lI1lIl1 = new ArrayList<>();
   private BlockPos lI111llIIl1l;
   private BlockPos l11I1lIl1II11llIIll1llI;
   private int I111I1l1ll1 = -1;
   private int lIlllII1I1II1111Il;
   private long l1l1Il1lI1lIl;
   private boolean l1ll1ll11l;
   private long lII11lI1l1Ill1lllIIlII1ll11Ill;
   private long l1I11I11II11Ill;
   private long IIIII11IlllI1l1llIIIlIlllI1;
   private int lIIII1l11I1l1I11I111l11I1;
   private int llIl1IIlll = -1;
   private boolean l11lllII11l1l11l1l;
   private long llIl111I1I;
   private int II111l1I11lIl1ll1l1 = -1;
   private long IIIlI111l1l;
   private int I1llllIl1llIlI1 = -1;
   private Slot llI1IlllI1lII11;
   private Slot lII11IlIIlIIll1I1I1lll;
   private long I1111lIl1IlIII1;
   private long lastClickAt;
   private long I1I11llI111I1llI;
   private long I1ll1lII1IlllIIl;
   private Boolean I111IlIllIl1I1l1111l1IlI;
   private Boolean IlIlIlllIl;
   private String II1I1I1Illll1lll1IIIlll1llI;
   private int l111lllIlIIlIlIlIII1;
   private final Set<String> IIllIlIIIl1lllI1l1I1I11III = new HashSet<>();
   private long lI1lIlIIIl11ll;
   private static final int __avt = __aetherealVaultGate();

   @Override
   public void onEnable() {
      super.onEnable();
      if (this.isEnabledRaw()) {
         if (GC.player != null && GC.world != null) {
            if (this.l1IlIII1IlI1I1ll1lII11llIlll().isEmpty()) {
               int var1 = AutoWardenManager.lIl111I1llll1IlIlllIlI1I();
               if (var1 < 0) {
                  this.notify("Заполни «Анархия дома» в настройках модуля");
                  this.setToggled(false);
                  return;
               }

               this.homeAnarchy.setValue(String.valueOf(var1));
               this.l1I1l1lI1lIllIIIlllll1IIIll = null;
               this.notify("Анархия дома не задана — взял текущую: " + var1);
            }

            this.IlI11llll1l1II11I1I1l = 1;
            this.lI1ll1lIlII11l11II111I = EndLooter.l1I1IlllIlI.II1l1111I1I1;
            this.ll1I11IlIl111IIllIIII1Il1 = false;
            this.l1I1l11I1ll1IIlllIl11111l11lI();
            this.Illl1Il1llIll1l1l11lIIIllllIl.clear();
            this.lI1Il11lI1IIlI111l1llll.clear();
            this.lIII11llIIl1lI1lIl1.clear();
            this.I1llllIl1llIlI1 = -1;
            this.II111l1I11lIl1ll1l1 = -1;
            this.I1ll1lII1IlllIIl = System.currentTimeMillis() + 12000L;
            this.IIllIlIIIl1lllI1l1I1I11III.clear();
            this.II1I1I1Illll1lll1IIIlll1llI = null;
            this.l111lllIlIIlIlIlIII1 = 0;
            this.notify("Shift + Пробел — быстрое выключение функции");
            Settings var2 = BaritoneAPI.getSettings();
            this.II1Il11l111II11IIl(var2.avoidance, Boolean.TRUE);
            this.II1Il11l111II11IIl(var2.maxFallHeightNoWater, 256);
            this.II1Il11l111II11IIl(var2.blockFreeLook, Boolean.TRUE);
            this.II1Il11l111II11IIl(var2.randomLooking, 0.0);
            this.II1Il11l111II11IIl(var2.randomLooking113, 0.0);
            this.II1Il11l111II11IIl(var2.allowParkour, Boolean.FALSE);
            this.II1Il11l111II11IIl(var2.allowBreak, Boolean.FALSE);
            this.II1Il11l111II11IIl(var2.allowPlace, Boolean.FALSE);
         } else {
            this.setToggled(false);
         }
      }
   }

   private void notify(String var1) {
      I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("End Looter: " + var1);
   }

   private void l1111IlIlIII1ll1I(BlockPos var1) {
      if (var1 != null) {
         if (GC.player.age % 10 == 0 || !this.Ill1IlI1IlIll1l11I1lIllI1lI() && GC.player.age % 5 == 0) {
            BaritoneAPI.getProvider().getPrimaryBaritone().getCustomGoalProcess().setGoalAndPath(new GoalBlock(var1));
         }
      }
   }

   private boolean ll1IIII11lIllI11l11IIllIIllI() {
      if (this.lll1I1I1IlI11I1ll() && GC.player.age % 2 == 0) {
         GC.player.closeHandledScreen();
      }

      return !this.lll1I1I1IlI11I1ll();
   }

   private boolean lI1l11Il1II1Il1Il1IlI() {
      return this.l1I11I11II11Ill != 0L;
   }

   private List<Slot> l1I1IlllIlI(HandledScreen<?> var1, boolean var2, Predicate<ItemStack> var3) {
      ArrayList var4 = new ArrayList();

      for (Slot var6 : var1.getScreenHandler().slots) {
         if (var6.inventory == GC.player.getInventory() == var2 && var3.test(var6.getStack())) {
            var4.add(var6);
         }
      }

      return var4;
   }

   @Override
   public List<Setting> getSettings() {
      if (__avt == 23070) {
         return org.zenith.II1Il11l111II11IIl.II1Il11l111II11IIl()
            ? List.of(
               this.anarchies,
               this.scanRadius,
               this.playerRadius,
               this.useBrush,
               this.useSpeed,
               this.debug
            )
            : List.of(
               this.anarchies, this.scanRadius, this.playerRadius, this.useBrush, this.useSpeed
            );
      } else {
         throw new IllegalStateException();
      }
   }

   private boolean llII1llI11l() {
      if (this.lIIII1l11I1l1I11I111l11I1 == 0) {
         return false;
      }

      if (this.lIIII1l11I1l1I11I111l11I1 == 3) {
         return this.I1I1111II1lIlII1IlIIII1I11();
      }

      if (this.lll1I1I1IlI11I1ll()) {
         this.I1I1lIIIII1IIl11I();
         return true;
      }

      this.Ill11lllIIlI1111I();
      if (this.lIIII1l11I1l1I11I111l11I1 == 1) {
         if (!I111Ill1lIllIIIl.IllI1l1l1(EndLooter.class)) {
            if (System.currentTimeMillis() - this.llIl111I1I > 4000L) {
               this.llIl1IIlll = -1;
               this.I1I1lIIIII1IIl11I();
               return true;
            }

            this.l11IIlII1IIIlI11l11I11l11I.reset();
            return true;
         }

         if (!this.l11IIlII1IIIlI11l11I11l11I.IIIIlIllI1111I1lIl(150L)) {
            return true;
         }

         this.lIIII1l11I1l1I11I111l11I1 = 2;
         this.l11lllII11l1l11l1l = false;
         this.l11IIlII1IIIlI11l11I11l11I.reset();
      }

      GC.options.useKey.setPressed(true);
      if (GC.player.isUsingItem()) {
         this.l11lllII11l1l11l1l = true;
      } else if (this.l11lllII11l1l11l1l) {
         this.I1I1lIIIII1IIl11I();
         return true;
      }

      if (!this.l11lllII11l1l11l1l && this.l11IIlII1IIIlI11l11I11l11I.IIIIlIllI1111I1lIl(1000L) || this.l11IIlII1IIIlI11l11I11l11I.IIIIlIllI1111I1lIl(6000L)) {
         this.I1I1lIIIII1IIl11I();
      }

      return true;
   }

   @EventTarget
   public void l1I1IlllIlI(Illl1IlIlI1Il11ll11 var1) {
      var1.setCancelled(true);
      long var2 = System.currentTimeMillis();
      if (var2 - this.lI1lIlIIIl11ll > 5000L) {
         this.lI1lIlIIIl11ll = var2;
         this.notify("Пока EndLooter работает, клики в инвентаре заблокированы. Выключить — Shift + Пробел");
      }
   }

   public List<Integer> l1IlIII1IlI1I1ll1lII11llIlll() {
      String var1 = II1Il11l111II11IIl(this.homeAnarchy);
      String var2 = II1Il11l111II11IIl(this.lootAnarchies);
      String var3 = var1 + "|" + var2;
      if (this.l1I1l1lI1lIllIIIlllll1IIIll != null && this.l1I1l1lI1lIllIIIlllll1IIIll.equals(var3)) {
         return this.IlII11II1Ill;
      }

      this.l1I1l1lI1lIllIIIlllll1IIIll = var3;
      this.IlII11II1Ill.clear();
      int var4 = lIIl1IIllI1llll1llIlII(var1);
      if (var4 > 0) {
         this.IlII11II1Ill.add(var4);
      }

      for (int var6 : IIl11IIll1Il1l1llIlll1l1I1I1(var2)) {
         if (this.IlII11II1Ill.size() >= 10) {
            break;
         }

         if (!this.IlII11II1Ill.contains(var6)) {
            this.IlII11II1Ill.add(var6);
         }
      }

      return this.IlII11II1Ill;
   }

   private int I11l1IlII1lIIl1lI1IlII111() {
      int var1 = 0;

      for (int var2 = 0; var2 < 36; var2++) {
         if (this.lIIl1llIlI1I11Il1I1Illll(GC.player.getInventory().getStack(var2))) {
            var1++;
         }
      }

      if (this.lIIl1llIlI1I11Il1I1Illll(GC.player.getOffHandStack())) {
         var1++;
      }

      return var1;
   }

   private List I1111lIlll1lI11IIl(HandledScreen var1, boolean var2, Predicate var3) {
      return null;
   }

   @EventTarget
   public void onPlayerInput(PlayerInputEvent var1) {
      if (GC.player != null) {
         if (!I111Ill1lIllIIIl.IllI1l1l1(EndLooter.class)) {
            var1.IllIIll11lIIll1lIl111();
         } else {
            if (this.lI1ll1lIlII11l11II111I != EndLooter.l1I1IlllIlI.lI1l11IlII1l111llllI1Ill111
               && (this.lll1I1I1IlI11I1ll() || System.currentTimeMillis() < this.IIIII11IlllI1l1llIIIlIlllI1)) {
               var1.IllIIll11lIIll1lIl111();
            }
         }
      }
   }

   private void l11II1IIl1IIlIll1IIl(Predicate<ItemStack> var1) {
      Slot var2 = l1lII1IllIII.l1I1IIl111Il1l1l(var1x -> var1x.inventory == GC.player.getInventory() && var1.test(var1x.getStack()));
      if (var2 != null && this.lIIII1l11I1l1I11I111l11I1 == 0 && GC.player.age > 20 && I111Ill1lIllIIIl.IllI1l1l1(EndLooter.class)) {
         if (this.lll1I1I1IlI11I1ll()) {
            this.ll1IIII11lIllI11l11IIllIIllI();
         } else {
            this.Ill11lllIIlI1111I();

            for (int var3 = 0; var3 < 9; var3++) {
               if (var1.test(GC.player.getInventory().getStack(var3))) {
                  GC.player.getInventory().setSelectedSlot(var3);
                  this.llIl1IIlll = -1;
                  this.lIIII1l11I1l1I11I111l11I1 = 2;
                  this.l11lllII11l1l11l1l = false;
                  this.l11IIlII1IIIlI11l11I11l11I.reset();
                  this.llIl111I1I = System.currentTimeMillis();
                  return;
               }
            }

            this.llIl1IIlll = var2.id;
            I111Ill1lIllIIIl.II1Il11l111II11IIl(EndLooter.class, () -> {
               if (GC.player.currentScreenHandler instanceof PlayerScreenHandler) {
                  l1lII1IllIII.II1Il11l111II11IIl(var2, Hand.OFF_HAND, false);
               }
            });
            this.lIIII1l11I1l1I11I111l11I1 = 1;
            this.l11IIlII1IIIlI11l11I11l11I.reset();
            this.llIl111I1I = System.currentTimeMillis();
         }
      }
   }

   private void II1IllIIlIIII11III11IIll1l11() {
      if (GC.player.age % 20 == 0 && this.IIlIll1I11llIII11lII11l1111Ill() && GC.player.age >= 60) {
         this.I111IlIllIl1I1l1111l1IlI = this.IIIl1llll1lIIlI1lIlII1l1lI1III(true) != null;
         this.IlIlIlllIl = this.IIIl1llll1lIIlI1lIlII1l1lI1III(false) != null;
         if (!this.IIIlllIl1ll1llIl1Ill1I()) {
            this.II1I1I1Illll1lll1IIIlll1llI = null;
         }
      }
   }

   private boolean II1Il11l111II11IIl(HandledScreen<?> var1, Slot var2) {
      long var3 = System.currentTimeMillis();
      ThreadLocalRandom var5 = ThreadLocalRandom.current();
      int var6 = var1.getScreenHandler().syncId;
      if (var6 != this.I1llllIl1llIlI1) {
         this.I1llllIl1llIlI1 = var6;
         this.llI1IlllI1lII11 = null;
         this.lII11IlIIlIIll1I1I1lll = null;
         this.I1I11llI111I1llI = 0L;
         this.lastClickAt = var3 + 150L + var5.nextInt(250);
      }

      if (var2 != this.lII11IlIIlIIll1I1I1lll) {
         this.lII11IlIIlIIll1I1I1lll = var2;
         double var7 = this.llI1IlllI1lII11 == null ? 2.0 : Math.hypot(var2.x - this.llI1IlllI1lII11.x, var2.y - this.llI1IlllI1lII11.y) / 18.0;
         long var9 = 70L + var5.nextInt(50) + (long)(55.0 * Math.log(1.0 + var7) / Math.log(2.0));
         if (var5.nextFloat() < 0.08F) {
            var9 += 180L + var5.nextInt(270);
         }

         this.I1111lIl1IlIII1 = this.lastClickAt + var9;
      }

      return var3 >= this.I1111lIl1IlIII1;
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

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (GC.currentScreen instanceof DeathScreen && GC.player != null && GC.player.deathTime >= 5) {
         GC.player.requestRespawn();
         if (!this.ll1I11IlIl111IIllIIII1Il1) {
            this.ll1I11IlIl111IIllIIII1Il1 = true;
            this.lI1ll1lIlII11l11II111I = EndLooter.l1I1IlllIlI.lI1Il1I11lI1IlIll1l1;
            this.l1I1l11I1ll1IIlllIl11111l11lI();
            this.I1111lIlll1lI11IIl("погиб — домой за расходниками");
         }
      }

      if (GC.player != null && GC.world != null) {
         this.lI1l11II1IIIIIIII1 = null;
         boolean var2 = this.l1ll1ll11l;
         this.l1ll1ll11l = false;
         if (this.IIIll1l11I() && GC.player.age % 20 == 0) {
            this.l11lIlllIII1Il1Il();
         }

         if (InputUtil.isKeyPressed(GC.getWindow(), GC.options.sneakKey.getDefaultKey().getCode())
            && InputUtil.isKeyPressed(GC.getWindow(), GC.options.jumpKey.getDefaultKey().getCode())) {
            this.setToggled(false);
         } else {
            this.lIllIII1IIII1Il1III1IlI11();
            this.II1IllIIlIIII11III11IIll1l11();
            if (!this.llII1llI11l()) {
               this.tick();
            }

            if (this.l1ll1ll11l) {
               GC.options.useKey.setPressed(true);
            } else if (var2 && this.lIIII1l11I1l1I11I111l11I1 == 0) {
               GC.options.useKey.setPressed(false);
            }
         }
      } else {
         this.lI1l11II1IIIIIIII1 = null;
      }
   }

   private boolean ll1lI1l111lllllI1(ItemStack var1) {
      return this.II1Il11l111II11IIl(var1, StatusEffects.SPEED);
   }

   private Rotation II1Il11I11lIlII1I1l11lIlIIl1l(Rotation var1) {
      this.l1111lll1llI1I1Illl11.CloudPresence(1.0F);
      Rotation var2 = this.MojangApi(this.l1111lll1llI1I1Illl11.II1Il11l111II11IIl(var1, true), var1);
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

   private static boolean II1ll11lIl1l1I1ll1lllI1l(ItemStack var0) {
      return var0.isEmpty() || var0.isOf(Items.GLASS_BOTTLE);
   }

   private <ratioSetting> void II1Il11l111II11IIl(Setting<ratioSetting> var1, ratioSetting var2) {
      if (!this.I1lIlI1l1IlII1lIIll1l1lII.containsKey(var1)) {
         this.I1lIlI1l1IlII1lIIll1l1lII.put(var1, var1.value);
      }

      var1.value = var2;
   }

   private boolean IIIlllIl1ll1llIl1Ill1I() {
      return this.I11l1IlII1lIIl1lI1IlII111() < 1
         || l1lII1IllIII.l1I1IIl111Il1l1l(Items.GOLDEN_CARROT) < 3
         || this.useBrush.isEnabled() && this.lIll1Il1lll111l11l1I1llllI(var0 -> var0.isOf(Items.BRUSH)) < 0
         || this.useSpeed.isEnabled() && this.lIll1Il1lll111l11l1I1llllI(this::ll1lI1l111lllllI1) < 0;
   }

   private boolean ll1I1l1ll111111lllI1lI() {
      return this.lIIII1l11I1l1I11I111l11I1 != 0;
   }

   private boolean II1Il11l111II11IIl(ItemStack var1, RegistryEntry<StatusEffect> var2) {
      if (!var1.isOf(Items.POTION)) {
         return false;
      }

      PotionContentsComponent var3 = (PotionContentsComponent)var1.get(DataComponentTypes.POTION_CONTENTS);
      if (var3 == null) {
         return false;
      }

      for (StatusEffectInstance var5 : var3.getEffects()) {
         if (var5.getEffectType().equals(var2)) {
            return true;
         }
      }

      return false;
   }

   private void l1lll11l1l(BlockPos var1, String var2) {
      if (var1 != null) {
         this.Illl1Il1llIll1l1l11lIIIllllIl.put(var1, System.currentTimeMillis() + 60000L);
         this.I1111lIlll1lI11IIl("пропускаю " + var1.toShortString() + " — " + var2);
         this.l1I1l11I1ll1IIlllIl11111l11lI();
      }
   }

   private void I1111Il11l111lIIlII1lI1() {
      if (this.IIlIll1I11llIII11lII11l1111Ill()) {
         this.lI1ll1lIlII11l11II111I = EndLooter.l1I1IlllIlI.lI1Il1I11lI1IlIll1l1;
      } else if (AutoWardenManager.lIl111lllIlIl()) {
         this.I111Il1I1IIlllIIlII1lI1();
      } else {
         this.lI1ll1lIlII11l11II111I = EndLooter.l1I1IlllIlI.lI1Il1I11lI1IlIll1l1;
      }
   }

   private void I111Il1I1IIlllIIlII1lI1() {
      this.ll1IIII11lIllI11l11IIllIIllI();
      this.I11llI1IIlIIlIll1lll();
      ArrayList var1 = new ArrayList();

      for (PlayerEntity var3 : GC.world.getPlayers()) {
         if (var3 != GC.player && var3.distanceTo(GC.player) < 48.0F) {
            var1.add(var3.getBlockPos());
         }
      }

      if (!var1.isEmpty() && GC.player.age % 20 == 0) {
         BaritoneAPI.getProvider().getPrimaryBaritone().getCustomGoalProcess().setGoalAndPath(new GoalRunAway(30.0, var1.toArray(BlockPos[]::new)));
      }
   }

   private HandledScreen<?> IllI11Ill1lIIlI1111() {
      return GC.currentScreen instanceof HandledScreen var1
            && !(GC.currentScreen instanceof InventoryScreen)
            && !(GC.player.currentScreenHandler instanceof PlayerScreenHandler)
         ? var1
         : null;
   }

   private Rotation l1l1I1I1II1Il1l1lI(Rotation var1) {
      Rotation var2 = GA.I1IIIII1IIlIIllIlI1I1l1l1lIII();
      Rotation var3 = this.l11IlIlIIIIll1lI1I1lIl11I1l.l1lll11l1l(var1);
      return var2.equals(var3) ? var3 : var2.II1Il11l111II11IIl(var2.CosmeticsConfig(var3)).Ill1lI1III11I111IlIIl(var2);
   }

   private void Il11lI1ll1111IIl1llIIlllI1() {
      for (Entry var2 : this.I1lIlI1l1IlII1lIIll1l1lII.entrySet()) {
         ((Setting)var2.getKey()).value = var2.getValue();
      }

      this.I1lIlI1l1IlII1lIIll1l1lII.clear();
   }

   private boolean PlayerTickEvent(ItemStack var1) {
      if (var1.isEmpty()) {
         return false;
      } else if (this.lIIl1llIlI1I11Il1I1Illll(var1) && this.I11l1IlII1lIIl1lI1IlII111() < 1) {
         return true;
      } else if (var1.isOf(Items.GOLDEN_CARROT) && l1lII1IllIII.l1I1IIl111Il1l1l(Items.GOLDEN_CARROT) < 3) {
         return true;
      } else {
         return this.useBrush.isEnabled() && var1.isOf(Items.BRUSH) && this.lIll1Il1lll111l11l1I1llllI(var0 -> var0.isOf(Items.BRUSH)) < 0
            ? true
            : this.useSpeed.isEnabled() && this.ll1lI1l111lllllI1(var1) && this.lIll1Il1lll111l11l1I1llllI(this::ll1lI1l111lllllI1) < 0;
      }
   }

   private static List<String> wrap(Font var0, String var1, float var2) {
      ArrayList var3 = new ArrayList();
      StringBuilder var4 = new StringBuilder();

      for (String var8 : var1.split(" ")) {
         String var9 = var4.isEmpty() ? var8 : var4 + " " + var8;
         if (!var4.isEmpty() && var0.width(var9) > var2) {
            var3.add(var4.toString());
            var4 = new StringBuilder(var8);
         } else {
            var4 = new StringBuilder(var9);
         }
      }

      if (!var4.isEmpty()) {
         var3.add(var4.toString());
      }

      return var3;
   }

   private void II1Il11l111II11IIl(boolean var1, boolean var2, EndLooter.l1I1IlllIlI var3) {
      if (!var1) {
         if (this.lll1I1I1IlI11I1ll()) {
            this.II11lIII1II11Il1l11l1III1();
         } else {
            this.lI1ll1lIlII11l11II111I = var3;
         }
      } else {
         HandledScreen var4 = this.IllI11Ill1lIIlI1111();
         if (var4 != null) {
            if (var2) {
               this.l1I1IlllIlI(var4);
            } else {
               this.IllI1l1l1(var4);
            }
         } else {
            this.I1I1l1I11l(this.IIIl1llll1lIIlI1lIlII1l1lI1III(var2));
         }
      }
   }

   private int lIIIlI1III1(Predicate var1) {
      return 0;
   }

   private boolean lIIl1llIlI1I11Il1I1Illll(ItemStack var1) {
      return this.II1Il11l111II11IIl(var1, StatusEffects.INVISIBILITY);
   }

   private void Ill11lIl1lll111llll1II11() {
      if (this.lIl111I1llll1IlIlllIlI1I() >= 0
         && AutoWardenManager.lIl111I1llll1IlIlllIlI1I() != this.lIl111I1llll1IlIlllIlI1I()
         && !AutoWardenManager.lIl111lllIlIl()
         && GC.player.age > 5) {
         this.lI1llIl1lllIl111Il11l(this.lIl111I1llll1IlIlllIlI1I());
      }

      if (this.IIlIll1I11llIII11lII11l1111Ill()) {
         this.I11llI1IIlIIlIll1lll();
         this.II1Il11l111II11IIl(this.l111lI1IIIlIlllIl1l1IlI(), true, EndLooter.l1I1IlllIlI.l1l1lIlIl1);
      }
   }

   private void l1I1l11I1ll1IIlllIl11111l11lI() {
      this.lI111llIIl1l = null;
      this.l11I1lIl1II11llIIll1llI = null;
      this.I111I1l1ll1 = -1;
      this.lIlllII1I1II1111Il = 0;
      this.l1I11I11II11Ill = 0L;
      this.IIl1l11I11lIII1lIlll1I11.reset();
   }

   private void l11lIlllIII1Il1Il() {
      this.notify(
         "состояние "
            + this.lI1ll1lIlII11l11II111I
            + " | анархия "
            + AutoWardenManager.lIl111I1llll1IlIlllIlI1I()
            + ", нужна "
            + this.lIl111I1llll1IlIlllIlI1I()
            + " (список: "
            + this.l1IlIII1IlI1I1ll1lII11llIlll().size()
            + ") | в данже "
            + this.llll1111IllllI()
            + " | ваз "
            + this.lIII11llIIl1lI1lIl1.size()
            + " | в чёрном списке "
            + this.Illl1Il1llIll1l1l11lIIIllllIl.size()
            + " | пвп "
            + AutoWardenManager.lIl111lllIlIl()
            + " ("
            + AutoWardenManager.llIlllIl1lIlllI1llI1ll1IlI()
            + ")"
      );
      this.notify(
         "цель "
            + (this.lI111llIIl1l == null ? "нет" : this.lI111llIIl1l.toShortString())
            + " | песок "
            + (this.l11I1lIl1II11llIIll1llI == null ? "нет" : this.l11I1lIl1II11llIIll1llI.toShortString())
            + " | дроп "
            + this.I111I1l1ll1
            + " | лут "
            + this.l1l1IlIll1lI11IllIlIllllll()
            + " | кисть "
            + (this.lIll1Il1lll111l11l1I1llllI(var0 -> var0.isOf(Items.BRUSH)) >= 0)
            + (this.l1I11I11II11Ill != 0L ? " | чищу " + (System.currentTimeMillis() - this.l1I11I11II11Ill) / 1000L + " сек" : "")
      );
   }

   private int l1l1IlIll1lI11IllIlIllllll() {
      int var1 = 0;

      for (int var2 = 0; var2 < 36; var2++) {
         ItemStack var3 = GC.player.getInventory().getStack(var2);
         if (!var3.isEmpty()
            && !this.lIIl1llIlI1I11Il1I1Illll(var3)
            && !this.ll1lI1l111lllllI1(var3)
            && !var3.isOf(Items.GOLDEN_CARROT)
            && !var3.isOf(Items.BRUSH)
            && !var3.isOf(Items.GLASS_BOTTLE)) {
            var1++;
         }
      }

      return var1;
   }

   @EventTarget
   public void l1lll11l1l(IIIII1111111I11l1l1I1l1I1lI1l var1) {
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
         Rotation var5 = var2;
         if (System.currentTimeMillis() < this.lIIIIl1IIIIIIIllllI) {
            GA.II1Il11l111II11IIl(
               new lllllIIII1l1111IllI(var5, () -> this.MojangApi(this.l1l1I1I1II1Il1l1lI(var5), var5), this.llIll1II1II1lll1I1111lI1Il), 4, this
            );
         } else {
            this.I11l11llII1I1l.l1I1lI1I11(this.lI1ll1lIlII11l11II111I == EndLooter.l1I1IlllIlI.lI1l11IlII1l111llllI1Ill111 ? 0.85F : (var3 ? 0.75F : 0.85F));
            GA.II1Il11l111II11IIl(
               new lllllIIII1l1111IllI(var5, () -> this.MojangApi(this.I11l11llII1I1l.l1lll11l1l(var5), var5), this.llIll1II1II1lll1I1111lI1Il), 4, this
            );
         }
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void lIllIII1IIII1Il1III1IlI11() {
      boolean var1 = this.lll1I1I1IlI11I1ll();
      if (this.l1lII111lllII1I1II1lI1l111I && !var1) {
         this.lIIIIl1IIIIIIIllllI = System.currentTimeMillis() + 500L;
         this.I1llllIl1llIlI1 = -1;
         this.I1I11llI111I1llI = 0L;
      }

      this.l1lII111lllII1I1II1lI1l111I = var1;
   }

   private boolean l111lI1IIIlIlllIl1l1IlI() {
      boolean var1 = false;
      boolean var2 = false;

      for (int var3 = 0; var3 < 36; var3++) {
         ItemStack var4 = GC.player.getInventory().getStack(var3);
         if (!var4.isEmpty() && !var4.isOf(Items.BRUSH) && (!this.useSpeed.isEnabled() || !this.ll1lI1l111lllllI1(var4))) {
            if (!var1 && this.lIIl1llIlI1I11Il1I1Illll(var4)) {
               var1 = true;
            } else {
               if (var2 || !var4.isOf(Items.GOLDEN_CARROT)) {
                  return true;
               }

               var2 = true;
            }
         }
      }

      return false;
   }

   private int lIl111I1llll1IlIlllIlI1I() {
      List var1 = this.l1IlIII1IlI1I1ll1lII11llIlll();
      return var1.isEmpty() ? -1 : (Integer)var1.getFirst();
   }

   private static int l1I1IlllIlI(List<Integer> var0, int var1) {
      for (int var2 = var1; var2 >= 0; var2--) {
         if ((Integer)var0.get(var2) >= 0) {
            return (Integer)var0.get(var2);
         }
      }

      return 2;
   }

   private EndLooter() {
   }

   private void l1I1IlllIlI(HandledScreen<?> var1) {
      boolean var2 = false;
      boolean var3 = false;
      ArrayList var4 = new ArrayList();

      for (Slot var6 : var1.getScreenHandler().slots) {
         ItemStack var7 = var6.getStack();
         if (var6.inventory == GC.player.getInventory()
            && !var7.isEmpty()
            && (!this.useSpeed.isEnabled() || !this.ll1lI1l111lllllI1(var7))
            && !var7.isOf(Items.BRUSH)) {
            if (!var2 && this.lIIl1llIlI1I11Il1I1Illll(var7)) {
               var2 = true;
            } else if (!var3 && var7.isOf(Items.GOLDEN_CARROT)) {
               var3 = true;
            } else {
               var4.add(var6);
            }
         }
      }

      Slot var8 = this.CosmeticsLoader(var4);
      if (var8 != null && this.II1Il11l111II11IIl(var1, var8)) {
         this.l1I1IlllIlI(var1, var8, 0, SlotActionType.QUICK_MOVE);
      }
   }

   private void I1I1l1I11l(BlockPos var1) {
      if (var1 != null && !this.lll1I1I1IlI11I1ll()) {
         BlockHitResult var2 = this.I1I11lIII111lIll1(var1);
         if (var2 == null) {
            this.l1111IlIlIII1ll1I(var1);
         } else {
            if (this.Ill1IlI1IlIll1l11I1lIllI1lI()) {
               this.Ill11lllIIlI1111I();
            }

            this.IIIII11IlllI1l1llIIIlIlllI1 = System.currentTimeMillis() + 250L;
            Rotation var3 = Rotation.ItemFilter(var2.getPos(), GC.player.getEyePos());
            this.lI1l11II1IIIIIIII1 = var3;
            if (GC.player.age % 2 == 0
               && !(GA.I1IllIIlI1lI1111IllI().IIIl1lIl1I1111llIlI1IIlIlI(var3) > 5.0F)
               && !(GC.player.getVelocity().horizontalLengthSquared() > 0.003)) {
               GC.interactionManager.interactBlock(GC.player, Hand.MAIN_HAND, var2);
               GC.player.swingHand(Hand.MAIN_HAND);
            }
         }
      }
   }

   private BlockPos I111IlIll1I1llI1l1I1ll1II111() {
      if (this.l11I1lIl1II11llIIll1llI != null) {
         boolean var1 = GC.world.getBlockState(this.l11I1lIl1II11llIIll1llI).isOf(Blocks.SUSPICIOUS_SAND);
         if (var1 && !this.IIl1l11I11lIII1lIlll1I11.IIIIlIllI1111I1lIl(this.lI1l11Il1II1Il1Il1IlI() ? 12000L : 6000L)) {
            return this.l11I1lIl1II11llIIll1llI;
         }

         if (var1) {
            this.l1lll11l1l(this.l11I1lIl1II11llIIll1llI, this.lI1l11Il1II1Il1Il1IlI() ? "песок не чистится слишком долго" : "не подошёл к песку");
         } else {
            this.l11I1lIl1II11llIIll1llI = null;
            this.l1I11I11II11Ill = 0L;
         }
      }

      int var24 = Math.min(24, (int)this.scanRadius.IlIIl1IIl1IlI1IIl1Il1());
      BlockPos var2 = GC.player.getBlockPos();
      Mutable var3 = new Mutable();
      BlockPos var4 = null;
      double var5 = Double.MAX_VALUE;
      int var7 = var2.getX() - var24 >> 4;
      int var8 = var2.getY() - 12 >> 4;
      int var9 = var2.getZ() - var24 >> 4;
      int var10 = (var2.getX() + var24 >> 4) - var7 + 1;
      int var11 = (var2.getY() + 12 >> 4) - var8 + 1;
      int var12 = (var2.getZ() + var24 >> 4) - var9 + 1;
      boolean[] var13 = new boolean[var10 * var11 * var12];
      boolean var14 = false;

      for (int var15 = 0; var15 < var10; var15++) {
         for (int var16 = 0; var16 < var12; var16++) {
            int var17 = var7 + var15;
            int var18 = var9 + var16;
            if (GC.world.isChunkLoaded(var17, var18)) {
               WorldChunk var19 = GC.world.getChunk(var17, var18);
               ChunkSection[] var20 = var19.getSectionArray();

               for (int var21 = 0; var21 < var11; var21++) {
                  int var22 = var19.getSectionIndex(var8 + var21 << 4);
                  if (var22 >= 0 && var22 < var20.length) {
                     ChunkSection var23 = var20[var22];
                     if (!var23.isEmpty() && var23.hasAny(var0 -> var0.isOf(Blocks.SUSPICIOUS_SAND))) {
                        var13[(var15 * var11 + var21) * var12 + var16] = true;
                        var14 = true;
                     }
                  }
               }
            }
         }
      }

      for (int var25 = -var24; var14 && var25 <= var24; var25++) {
         for (int var26 = -12; var26 <= 12; var26++) {
            for (int var27 = -var24; var27 <= var24; var27++) {
               var3.set(var2.getX() + var25, var2.getY() + var26, var2.getZ() + var27);
               if (var13[(((var3.getX() >> 4) - var7) * var11 + ((var3.getY() >> 4) - var8)) * var12 + ((var3.getZ() >> 4) - var9)]
                  && GC.world.getBlockState(var3).isOf(Blocks.SUSPICIOUS_SAND)) {
                  BlockPos var28 = var3.toImmutable();
                  if (!this.Illl1Il1llIll1l1l11lIIIllllIl.containsKey(var28)
                     && !this.l1lll11l1l(var28, this.playerRadius.IlIIl1IIl1IlI1IIl1Il1())) {
                     double var29 = GC.player.squaredDistanceTo(var28.toCenterPos());
                     if (var29 < var5) {
                        var5 = var29;
                        var4 = var28;
                     }
                  }
               }
            }
         }
      }

      if (var4 != null && !var4.equals(this.l11I1lIl1II11llIIll1llI)) {
         this.l11I1lIl1II11llIIll1llI = var4;
         this.l1I11I11II11Ill = 0L;
         this.IIl1l11I11lIII1lIlll1I11.reset();
      }

      return var4;
   }

   @Override
   public void onDisable() {
      super.onDisable();
      this.Il11lI1ll1111IIl1llIIlllI1();
      this.llll1llIllIIllI1llll1I1I();
      this.Ill11lllIIlI1111I();
      I1ll1lllIII11l1.reset();
      this.lI1l11II1IIIIIIII1 = null;
      this.l1I1l11I1ll1IIlllIl11111l11lI();
      this.lIIII1l11I1l1I11I111l11I1 = 0;
      this.llIl1IIlll = -1;
   }

   private void llIl1lIl1l() {
      if (GC.player.age % 60 == 0) {
         double var1 = GC.player.age / 60 * 2.4;
         this.l1111IlIlIII1ll1I(GC.player.getBlockPos().add((int)(Math.cos(var1) * 16.0), 0, (int)(Math.sin(var1) * 16.0)));
      }
   }

   private void tick() {
      if (GC.player.age >= 5) {
         if (AutoWardenManager.lIl111I1llll1IlIlllIlI1I() < 0) {
            if (this.lIl111I1llll1IlIlllIlI1I() >= 0 && GC.player.age > 300) {
               this.lI1llIl1lllIl111Il11l(this.lIl111I1llll1IlIlllIlI1I());
            }

            this.lI1ll1lIlII11l11II111I = EndLooter.l1I1IlllIlI.lI1Il1I11lI1IlIll1l1;
         } else {
            switch (this.lI1ll1lIlII11l11II111I) {
               case lI1Il1I11lI1IlIll1l1:
                  this.Ill11lIl1lll111llll1II11();
                  break;
               case l1l1lIlIl1:
                  this.l1lll1ll1II11IIIIIl1IIlII();
                  break;
               case II1l1111I1I1:
                  this.IIlIlll111l();
                  break;
               case lI1l11IlII1l111llllI1Ill111:
                  this.I1111Il11l111lIIlII1lI1();
            }
         }
      }
   }

   private void I1111lIlll1lI11IIl(String var1) {
      if (this.IIIll1l11I()) {
         this.notify("[trace] " + var1);
      }
   }

   private boolean II1Il11l111II11IIl() {
      return false;
   }

   private static String II1Il11l111II11IIl(StringSetting var0) {
      return var0.getValue() == null ? "" : var0.getValue();
   }

   private List<BlockPos> IIII1l111III111llI1() {
      ArrayList var1 = new ArrayList();
      int var2 = (int)this.scanRadius.IlIIl1IIl1IlI1IIl1Il1();
      int var3 = Math.max(1, (int)Math.ceil(var2 / 16.0));
      ChunkPos var4 = GC.player.getChunkPos();

      for (int var5 = var4.x - var3; var5 <= var4.x + var3; var5++) {
         for (int var6 = var4.z - var3; var6 <= var4.z + var3; var6++) {
            if (GC.world.isChunkLoaded(var5, var6)) {
               WorldChunk var7 = GC.world.getChunk(var5, var6);
               if (var7 != null) {
                  for (Entry var9 : var7.getBlockEntities().entrySet()) {
                     if (var9.getValue() instanceof DecoratedPotBlockEntity) {
                        BlockPos var10 = (BlockPos)var9.getKey();
                        if (!(GC.player.squaredDistanceTo(var10.toCenterPos()) > (double)var2 * var2)) {
                           var1.add(var10.toImmutable());
                        }
                     }
                  }
               }
            }
         }
      }

      return var1;
   }

   private boolean lll1I1I1IlI11I1ll() {
      return this.IllI11Ill1lIIlI1111() != null;
   }

   @EventTarget
   public void onRender2D(Render2DEvent var1) {
      CustomDrawContext var2 = var1.l1llII1IIlIlIIlI1();
      if (var2 != null && GC.player != null && GC.world != null) {
         List var3 = this.lIIIIIIll();
         boolean var4 = false;
         boolean var5 = false;

         for (EndLooter.II1Il11l111II11IIl var7 : var3) {
            if (var7.ll1I1IllIII111l1lllIIll() == 1) {
               var4 = true;
               if (this.IIllIlIIIl1lllI1l1I1I11III.add(var7.text())) {
                  this.notify("⚠ " + var7.text());
               }
            } else if (var7.ll1I1IllIII111l1lllIIll() == 3) {
               var5 = true;
            }
         }

         this.IIllIlIIIl1lllI1l1I1I11III.removeIf(var1x -> var3.stream().noneMatch(var1xx -> var1xx.text().equals(var1x)));
         if (var4 || var5 || System.currentTimeMillis() <= this.I1ll1lII1IlllIIl) {
            ZenithStyle var21 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
            Font var22 = Fonts.NEW_MEDIUM.getFont(7.0F);
            Font var8 = Fonts.NEW_MEDIUM.getFont(6.0F);
            float var9 = 240.0F;
            float var10 = var9 - 26.0F;
            ArrayList var11 = new ArrayList();
            ArrayList var12 = new ArrayList();

            for (EndLooter.II1Il11l111II11IIl var14 : var3) {
               List var15 = wrap(var8, var14.text(), var10);

               for (int var16 = 0; var16 < var15.size(); var16++) {
                  var11.add((String)var15.get(var16));
                  var12.add(var16 == 0 ? var14.ll1I1IllIII111l1lllIIll() : -1);
               }
            }

            float var23 = 9.0F;
            float var24 = 20.0F + var11.size() * var23 + 4.0F;
            float var25 = GC.getWindow().getScaledWidth() / 2.0F - var9 / 2.0F;
            float var26 = 34.0F;
            var2.drawRoundedRect(
               var25,
               var26,
               var9,
               var24,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(6.0F),
               var21.getHudBackground().lI11lIl11Il11111llll()
            );
            var2.drawText(
               var22,
               var4 ? "EndLooter — чего не хватает" : (var5 ? "EndLooter — совет" : "EndLooter — всё готово"),
               var25 + 8.0F,
               var26 + 7.0F,
               !var4 && !var5 ? new Color(51, 214, 166) : new Color(242, 169, 59)
            );

            for (int var17 = 0; var17 < var11.size(); var17++) {
               float var18 = var26 + 20.0F + var17 * var23;
               int var19 = (Integer)var12.get(var17);
               if (var19 >= 0) {
                  Color var20 = var19 == 0
                     ? new Color(51, 214, 166)
                     : (
                        var19 == 1
                           ? new Color(239, 83, 83)
                           : (var19 == 3 ? new Color(242, 169, 59) : var21.getTextTertiary().lI11lIl11Il11111llll())
                     );
                  var2.drawRoundedRect(
                     var25 + 9.0F, var18 + 2.0F, 4.0F, 4.0F, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(2.0F), var20
                  );
               }

               int var27 = var19 >= 0 ? var19 : l1I1IlllIlI(var12, var17);
               var2.drawText(
                  var8,
                  (String)var11.get(var17),
                  var25 + 18.0F,
                  var18,
                  var27 != 1 && var27 != 3 ? var21.getTextSecondary().lI11lIl11Il11111llll() : var21.getTextEnable().lI11lIl11Il11111llll()
               );
            }
         }
      }
   }

   private void Ill11lllIIlI1111I() {
      if (BaritoneAPI.getProvider() != null) {
         BaritoneAPI.getProvider().getPrimaryBaritone().getPathingBehavior().cancelEverything();
      }
   }

   private void IIl111l1IIl11I1IIII11(BlockPos var1) {
      int var2 = this.lIll1Il1lll111l11l1I1llllI(var0 -> var0.isOf(Items.BRUSH));
      if (var2 < 0) {
         this.l1lll11l1l(var1, "нет кисти археолога");
      } else {
         BlockHitResult var3 = this.I1I11lIII111lIll1(var1);
         if (var3 == null) {
            this.l1111IlIlIII1ll1I(var1);
         } else if (this.I1I1lIllIllll11(var2)) {
            if (this.Ill1IlI1IlIll1l11I1lIllI1lI()) {
               this.Ill11lllIIlI1111I();
            }

            long var4 = System.currentTimeMillis();
            this.IIIII11IlllI1l1llIIIlIlllI1 = var4 + 250L;
            Rotation var6 = Rotation.ItemFilter(var3.getPos(), GC.player.getEyePos());
            this.lI1l11II1IIIIIIII1 = var6;
            if (!(GA.I1IllIIlI1lI1111IllI().IIIl1lIl1I1111llIlI1IIlIlI(var6) > 4.0F) && GC.player.isOnGround()) {
               this.Illl1ll1IIlIIll1I1I1I();
               if (GC.player.isUsingItem() && GC.player.getActiveItem().isOf(Items.BRUSH)) {
                  this.l1ll1ll11l = true;
               } else if (var4 - this.lII11lI1l1Ill1lllIIlII1ll11Ill >= 400L) {
                  this.lII11lI1l1Ill1lllIIlII1ll11Ill = var4;
                  if (this.l1I11I11II11Ill == 0L) {
                     this.l1I11I11II11Ill = var4;
                     this.IIl1l11I11lIII1lIlll1I11.reset();
                  }

                  GC.interactionManager.interactBlock(GC.player, Hand.MAIN_HAND, var3);
                  GC.player.swingHand(Hand.MAIN_HAND);
                  this.l1ll1ll11l = true;
               }
            }
         }
      }
   }

   private void l1I1IlllIlI(HandledScreen<?> var1, Slot var2, int var3, SlotActionType var4) {
      this.II1Il11l111II11IIl(var1, var2, var3, var4);
      this.llI1IlllI1lII11 = var2;
      this.lastClickAt = System.currentTimeMillis();
      this.lII11IlIIlIIll1I1I1lll = null;
   }

   private void I1I1lI111lII1(BlockPos var1, long var2) {
      BlockHitResult var4 = this.I1I11lIII111lIll1(var1);
      if (var4 == null) {
         this.l1111IlIlIII1ll1I(var1);
      } else {
         if (this.Ill1IlI1IlIll1l11I1lIllI1lI()) {
            this.Ill11lllIIlI1111I();
         }

         this.IIIII11IlllI1l1llIIIlIlllI1 = var2 + 250L;
         Rotation var5 = Rotation.ItemFilter(var4.getPos(), GC.player.getEyePos());
         this.lI1l11II1IIIIIIII1 = var5;
         if (!(GA.I1IllIIlI1lI1111IllI().IIIl1lIl1I1111llIlI1IIlIlI(var5) > 5.0F) && GC.player.isOnGround()) {
            if (var2 >= this.l1l1Il1lI1lIl) {
               if (this.lIlllII1I1II1111Il >= 2) {
                  this.l1lll11l1l(var1, "не сломалась после разрешённых попыток");
               } else {
                  this.l1l1Il1lI1lIl = var2 + 650L + ThreadLocalRandom.current().nextLong(350L);
                  if (GC.interactionManager.attackBlock(var1, var4.getSide())) {
                     this.lIlllII1I1II1111Il++;
                     GC.player.swingHand(Hand.MAIN_HAND);
                  }
               }
            }
         }
      }
   }

   private void IllI1l1l1(HandledScreen<?> var1) {
      ItemStack var2 = var1.getScreenHandler().getCursorStack();
      if (!var2.isEmpty()) {
         Predicate var6 = var1x -> var1x.isEmpty() || ItemStack.areItemsAndComponentsEqual(var1x, var2);
         boolean var7 = this.PlayerTickEvent(var2);
         Slot var5 = this.CosmeticsLoader(this.l1I1IlllIlI(var1, var7, var6));
         if (var5 != null && this.II1Il11l111II11IIl(var1, var5)) {
            this.l1I1IlllIlI(var1, var5, var7 ? 1 : 0, SlotActionType.PICKUP);
         }
      } else {
         List var3 = this.l1I1IlllIlI(var1, false, this::PlayerTickEvent);
         this.II1I1I1Illll1lll1IIIlll1llI = var3.isEmpty() && this.IIIlllIl1ll1llIl1Ill1I() ? this.l1IllI11llllII1l1l1() : null;
         Slot var4 = this.CosmeticsLoader(var3);
         if (var4 != null && this.II1Il11l111II11IIl(var1, var4)) {
            this.l1I1IlllIlI(var1, var4, 0, SlotActionType.PICKUP);
         }
      }
   }

   private void IIlIlll111l() {
      if (!this.I1Il1llI1II1lIllII1IIIIIIl1()) {
         if (this.ll1I1l1ll111111lllI1lI()) {
            if (this.Ill1IlI1IlIll1l11I1lIllI1lI()) {
               this.Ill11lllIIlI1111I();
            }
         } else {
            List var1 = this.l1IlIII1IlI1I1ll1lII11llIlll();
            if (var1.size() > 1) {
               if (this.IlI11llll1l1II11I1I1l >= var1.size()) {
                  this.IlI11llll1l1II11I1I1l = 1;
               }

               int var2 = (Integer)var1.get(this.IlI11llll1l1II11I1I1l);
               if (AutoWardenManager.lIl111I1llll1IlIlllIlI1I() != var2) {
                  if (GC.player.age > 10) {
                     this.lI1llIl1lllIl111Il11l(var2);
                  }
               } else {
                  if (GC.player.age > 5) {
                     this.IlI11I1ll1lI1I11IlI1Il1();
                  }
               }
            }
         }
      }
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

   private void l1lll1ll1II11IIIIIl1IIlII() {
      if (this.ll1I11IlIl111IIllIIII1Il1
         && this.l1IlIII1IlI1I1ll1lII11llIlll().size() > 2
         && ++this.IlI11llll1l1II11I1I1l >= this.l1IlIII1IlI1I1ll1lII11llIlll().size()) {
         this.IlI11llll1l1II11I1I1l = 1;
      }

      this.ll1I11IlIl111IIllIIII1Il1 = false;
      if (GC.player.age % 200 == 0 && this.IIIlllIl1ll1llIl1Ill1I() && !this.lll1llIIIl() && this.lll1I1I1IlI11I1ll()) {
         GC.player.closeHandledScreen();
      }

      if (this.IIlIll1I11llIII11lII11l1111Ill()) {
         this.II1Il11l111II11IIl(this.IIIlllIl1ll1llIl1Ill1I() || this.lll1llIIIl(), false, EndLooter.l1I1IlllIlI.II1l1111I1I1);
      }
   }

   private void IlI11I1ll1lI1I11IlI1Il1() {
      StatusEffectInstance var1 = GC.player.getStatusEffect(StatusEffects.INVISIBILITY);
      boolean var2 = GC.player.hasStatusEffect(StatusEffects.GLOWING) || var1 != null && var1.getDuration() >= 400;
      if (!var2 && var1 == null && this.I11l1IlII1lIIl1lI1IlII111() < 1 && GC.player.age % 5 == 0 && !AutoWardenManager.lIl111lllIlIl()) {
         this.I1111lIlll1lI11IIl("невидимости нет и зелий нет — домой");
         this.lI1ll1lIlII11l11II111I = EndLooter.l1I1IlllIlI.lI1l11IlII1l111llllI1Ill111;
      } else if (!var2) {
         this.l11II1IIl1IIlIll1IIl(this::lIIl1llIlI1I11Il1I1Illll);
      } else if (!this.llll1111IllllI()) {
         if (GC.player.age % 50 == 0) {
            GC.player.networkHandler.sendChatCommand(II1Il11l111II11IIl(this.dungeonCommand).replace("/", "").trim());
            this.l111lllIlIIlIlIlIII1++;
         }
      } else {
         this.l111lllIlIIlIlIlIII1 = 0;
         if (this.useSpeed.isEnabled()
            && GC.player.getStatusEffect(StatusEffects.SPEED) == null
            && this.lIll1Il1lll111l11l1I1llllI(this::ll1lI1l111lllllI1) >= 0) {
            this.l11II1IIl1IIlIll1IIl(this::ll1lI1l111lllllI1);
         } else {
            this.l1I1llIlIlll1Il1IIlI();
         }
      }
   }

   private boolean Ill1IlI1IlIll1l11I1lIllI1lI() {
      return GC.player.getVelocity().horizontalLengthSquared() > 0.0025;
   }

   private void Illl1ll1IIlIIll1I1I1I() {
      Rotation var1 = GA.I1IllIIlI1lI1111IllI();
      float var2 = GC.player.getYaw() + MathHelper.wrapDegrees(var1.I1lIlI1lI11I1lIIII() - GC.player.getYaw());
      float var3 = var2 - GC.player.getYaw();
      float var4 = var1.lIl11l1I1lllI1I1l() - GC.player.getPitch();
      GC.player.setYaw(var2);
      GC.player.setPitch(var1.lIl11l1I1lllI1I1l());
      GC.player.lastYaw += var3;
      GC.player.lastPitch += var4;
   }

   private List<EndLooter.II1Il11l111II11IIl> lIIIIIIll() {
      ArrayList var1 = new ArrayList();
      int var2 = lIIl1IIllI1llll1llIlII(II1Il11l111II11IIl(this.homeAnarchy));
      List var3 = IIl11IIll1Il1l1llIlll1l1I1I1(II1Il11l111II11IIl(this.lootAnarchies));
      if (var3.isEmpty()) {
         var1.add(
            new EndLooter.II1Il11l111II11IIl(
               "Где лутать? Впиши номера анархий с энд-данжем: настройки → «Анархии» → «Анархии лутания», через запятую (например 101, 102)", 1
            )
         );
      } else {
         var1.add(new EndLooter.II1Il11l111II11IIl("Лутаем на анархиях: " + var3.stream().map(String::valueOf).collect(Collectors.joining(", ")), 0));
         if (var3.size() < 2) {
            var1.add(
               new EndLooter.II1Il11l111II11IIl(
                  "Совет: впиши 2–3 анархии лутания — после смерти бот уходит на следующую, а не возвращается к тем, кто его убил", 2
               )
            );
         }
      }

      if (var2 <= 0) {
         var1.add(new EndLooter.II1Il11l111II11IIl("Нет анархии дома: впиши её номер в «Анархии» → «Анархия дома» — туда бот носит лут", 1));
      } else if (var3.contains(var2)) {
         var1.add(new EndLooter.II1Il11l111II11IIl("Дом (" + var2 + ") стоит и в списке лутания — дом должен быть отдельной анархией", 1));
      } else {
         var1.add(new EndLooter.II1Il11l111II11IIl("Дом — анархия " + var2, 0));
      }

      if (this.l111lllIlIIlIlIlIII1 >= 4) {
         var1.add(
            new EndLooter.II1Il11l111II11IIl(
               "Команда «/"
                  + II1Il11l111II11IIl(this.dungeonCommand).replace("/", "").trim()
                  + "» не ведёт в энд-данж — встань у данжа в Энде и пропиши /sethome (или впиши свою команду в «Команда в данж»)",
               1
            )
         );
      }

      String var4 = this.useSpeed.isEnabled() ? ", зелья скорости" : "";
      String var5 = this.useBrush.isEnabled() ? ", кисти археолога" : "";
      if (this.I111IlIllIl1I1l1111l1IlI == null) {
         var1.add(new EndLooter.II1Il11l111II11IIl("Приёмник дома проверю, когда бот туда придёт: сундук, под ним воронка", 2));
      } else if (!this.I111IlIllIl1I1l1111l1IlI) {
         var1.add(
            new EndLooter.II1Il11l111II11IIl(
               "Дома рядом нет приёмника. Поставь сундук, под него воронку (воронку — в сундук-хранилище), над сундуком пусто. Сюда бот складывает лут. Стой рядом, когда уходишь с дома: /an вернёт туда же",
               1
            )
         );
      } else {
         var1.add(new EndLooter.II1Il11l111II11IIl("Приёмник на месте — лут пойдёт в него", 0));
      }

      if (this.IlIlIlllIl == null) {
         var1.add(new EndLooter.II1Il11l111II11IIl("Сундук с расходниками проверю дома: обычный сундук без воронки", 2));
      } else if (!this.IlIlIlllIl) {
         var1.add(
            new EndLooter.II1Il11l111II11IIl(
               "Дома рядом нет сундука с расходниками. Поставь обычный сундук (без воронки, сверху пусто) в 4 блоках от приёмника и положи туда зелья невидимости, золотую морковь"
                  + var5
                  + var4,
               1
            )
         );
      } else {
         var1.add(new EndLooter.II1Il11l111II11IIl("Сундук с расходниками на месте", 0));
      }

      if (this.II1I1I1Illll1lll1IIIlll1llI != null && !this.II1I1I1Illll1lll1IIIlll1llI.isEmpty()) {
         var1.add(new EndLooter.II1Il11l111II11IIl("В сундуке с расходниками нет " + this.II1I1I1Illll1lll1IIIlll1llI + " — доложи, бот ждёт дома", 1));
      } else {
         var1.add(
            new EndLooter.II1Il11l111II11IIl(
               "С собой: невидимость "
                  + this.I11l1IlII1lIIl1lI1IlII111()
                  + ", золотая морковь "
                  + l1lII1IllIII.l1I1IIl111Il1l1l(Items.GOLDEN_CARROT)
                  + (
                     this.useBrush.isEnabled()
                        ? ", кисть " + (this.lIll1Il1lll111l11l1I1llllI(var0 -> var0.isOf(Items.BRUSH)) >= 0 ? "есть" : "нет")
                        : ""
                  ),
               2
            )
         );
      }

      if (this.useBrush.isEnabled() && this.llll1111IllllI() && this.lIll1Il1lll111l11l1I1llllI(var0 -> var0.isOf(Items.BRUSH)) < 0) {
         var1.add(new EndLooter.II1Il11l111II11IIl("Кисти нет — песок не чищу, только ломаю вазы. Положи кисти в сундук с расходниками", 3));
      }

      return var1;
   }

   private void llll1llIllIIllI1llll1I1I() {
      GC.options.useKey.setPressed(false);
      GC.options.sneakKey.setPressed(false);
   }

   private boolean IllI1IIIllIll111l(BlockPos var1) {
      return var1 != null && GC.world.getBlockEntity(var1) instanceof DecoratedPotBlockEntity;
   }

   private BlockHitResult I1I11lIII111lIll1(BlockPos var1) {
      Vec3d var2 = GC.player.getEyePos();
      double var3 = GC.player.getBlockInteractionRange() - 0.2;
      Vec3d var5 = var1.toCenterPos();
      if (var2.squaredDistanceTo(var5) > var3 * var3) {
         return null;
      }

      for (double var6 = -0.4; var6 <= 0.41; var6 += 0.4) {
         for (double var8 = -0.4; var8 <= 0.41; var8 += 0.4) {
            for (double var10 = -0.4; var10 <= 0.41; var10 += 0.4) {
               Vec3d var12 = var5.add(var6, var8, var10);
               if (!(var2.squaredDistanceTo(var12) > var3 * var3)) {
                  BlockHitResult var13 = GC.world.raycast(new RaycastContext(var2, var12, ShapeType.COLLIDER, FluidHandling.NONE, GC.player));
                  if (var13.getBlockPos().equals(var1)) {
                     return var13;
                  }
               }
            }
         }
      }

      return null;
   }

   private void I11llI1IIlIIlIll1lll() {
      if (!GC.player.getMainHandStack().isEmpty()) {
         for (int var1 = 0; var1 < 9; var1++) {
            if (GC.player.getInventory().getStack(var1).isEmpty()) {
               GC.player.getInventory().setSelectedSlot(var1);
               return;
            }
         }
      }
   }

   private void II1Il11l111II11IIl(HandledScreen<?> var1, Slot var2, int var3, SlotActionType var4) {
      if (var2 != null) {
         GC.interactionManager.clickSlot(var1.getScreenHandler().syncId, var2.id, var3, var4, GC.player);
      }
   }

   private void II11lIII1II11Il1l11l1III1() {
      HandledScreen var1 = this.IllI11Ill1lIIlI1111();
      if (var1 != null) {
         long var2 = System.currentTimeMillis();
         if (var1.getScreenHandler().syncId != this.I1llllIl1llIlI1) {
            this.I1llllIl1llIlI1 = var1.getScreenHandler().syncId;
            this.llI1IlllI1lII11 = null;
            this.lII11IlIIlIIll1I1I1lll = null;
            this.lastClickAt = var2 + 100L;
            this.I1I11llI111I1llI = 0L;
         }

         if (this.I1I11llI111I1llI == 0L) {
            this.I1I11llI111I1llI = Math.max(var2, this.lastClickAt) + 150L + ThreadLocalRandom.current().nextInt(230);
         }

         if (var2 >= this.I1I11llI111I1llI && !this.lll1llIIIl()) {
            GC.player.closeHandledScreen();
         }
      }
   }

   private void lI1llIl1lllIl111Il11l(int var1) {
      long var2 = System.currentTimeMillis();
      if (var1 != this.II111l1I11lIl1ll1l1 || var2 >= this.IIIlI111l1l) {
         GC.player.networkHandler.sendChatCommand("an" + var1);
         this.II111l1I11lIl1ll1l1 = var1;
         this.IIIlI111l1l = var2 + 2000L;
      }
   }

   private boolean lll1llIIIl() {
      HandledScreen var1 = this.IllI11Ill1lIIlI1111();
      return var1 != null && !var1.getScreenHandler().getCursorStack().isEmpty();
   }

   private static int lIIl1IIllI1llll1llIlII(String var0) {
      Iterator var1 = IIl11IIll1Il1l1llIlll1l1I1I1(var0).iterator();
      return var1.hasNext() ? (Integer)var1.next() : -1;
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

   private BlockPos I1II1lII1111IIlII1lIIIl11() {
      if (this.lI111llIIl1l != null
         && this.IllI1IIIllIll111l(this.lI111llIIl1l)
         && !this.Illl1Il1llIll1l1l11lIIIllllIl.containsKey(this.lI111llIIl1l)
         && !this.IIl1l11I11lIII1lIlll1I11.IIIIlIllI1111I1lIl(6000L)) {
         return this.lI111llIIl1l;
      }

      if (this.lI111llIIl1l != null && this.IIl1l11I11lIII1lIlll1I11.IIIIlIllI1111I1lIl(6000L)) {
         this.l1lll11l1l(this.lI111llIIl1l, "не приблизился за 6 секунд");
      }

      BlockPos var1 = null;
      double var2 = Double.MAX_VALUE;

      for (BlockPos var5 : this.lIII11llIIl1lI1lIl1) {
         if (!this.Illl1Il1llIll1l1l11lIIIllllIl.containsKey(var5)
            && this.IllI1IIIllIll111l(var5)
            && !this.l1lll11l1l(var5, this.playerRadius.IlIIl1IIl1IlI1IIl1Il1())) {
            double var6 = GC.player.squaredDistanceTo(var5.toCenterPos());
            if (var6 < var2) {
               var2 = var6;
               var1 = var5;
            }
         }
      }

      if (var1 != null && !var1.equals(this.lI111llIIl1l)) {
         this.lI111llIIl1l = var1;
         this.lIlllII1I1II1111Il = 0;
         this.IIl1l11I11lIII1lIlll1I11.reset();
      }

      return var1;
   }

   private boolean IIIll1l11I() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return org.zenith.II1Il11l111II11IIl.II1Il11l111II11IIl() && this.debug.isEnabled();
      }
   }

   private ItemEntity l11l111ll1IIIIl11Ill111IlI() {
      if (this.II111l11IlIlII111Il() == 0) {
         return null;
      }

      if (this.I111I1l1ll1 >= 0) {
         Entity var1 = GC.world.getEntityById(this.I111I1l1ll1);
         if (var1 instanceof ItemEntity var2 && var2.isAlive() && !this.IIl1l11I11lIII1lIlll1I11.IIIIlIllI1111I1lIl(6000L)) {
            return var2;
         }

         if (var1 != null && this.IIl1l11I11lIII1lIlll1I11.IIIIlIllI1111I1lIl(6000L)) {
            this.lI1Il11lI1IIlI111l1llll.put(this.I111I1l1ll1, System.currentTimeMillis() + 60000L);
         }

         this.I111I1l1ll1 = -1;
      }

      ItemEntity var9 = null;
      double var10 = 100.0;

      for (Entity var5 : GC.world.getEntities()) {
         if (var5 instanceof ItemEntity var6 && !this.lI1Il11lI1IIlI111l1llll.containsKey(var6.getId()) && !II1ll11lIl1l1I1ll1lllI1l(var6.getStack())) {
            double var7 = GC.player.squaredDistanceTo(var6);
            if (var7 < var10 && !this.l1lll11l1l(var6.getBlockPos(), this.playerRadius.IlIIl1IIl1IlI1IIl1Il1())) {
               var10 = var7;
               var9 = var6;
            }
         }
      }

      if (var9 != null) {
         this.I111I1l1ll1 = var9.getId();
         this.IIl1l11I11lIII1lIlll1I11.reset();
      }

      return var9;
   }

   private String l1IllI11llllII1l1l1() {
      ArrayList var1 = new ArrayList();
      if (this.I11l1IlII1lIIl1lI1IlII111() < 1) {
         var1.add("зелий невидимости");
      }

      if (l1lII1IllIII.l1I1IIl111Il1l1l(Items.GOLDEN_CARROT) < 3) {
         var1.add("золотой моркови (нужно 3+)");
      }

      if (this.useBrush.isEnabled() && this.lIll1Il1lll111l11l1I1llllI(var0 -> var0.isOf(Items.BRUSH)) < 0) {
         var1.add("кисти археолога");
      }

      if (this.useSpeed.isEnabled() && this.lIll1Il1lll111l11l1I1llllI(this::ll1lI1l111lllllI1) < 0) {
         var1.add("зелий скорости");
      }

      return String.join(", ", var1);
   }

   private boolean lllI1IIllI1II1(double var1) {
      for (PlayerEntity var4 : GC.world.getPlayers()) {
         if (var4 != GC.player && GC.player.squaredDistanceTo(var4) < var1 * var1) {
            return true;
         }
      }

      return false;
   }

   private void l1I1llIlIlll1Il1IIlI() {
      if (this.lll1I1I1IlI11I1ll()) {
         this.ll1IIII11lIllI11l11IIllIIllI();
      } else {
         long var1 = System.currentTimeMillis();
         this.Illl1Il1llIll1l1l11lIIIllllIl.values().removeIf(var2 -> var1 > var2);
         this.lI1Il11lI1IIlI111l1llll.values().removeIf(var2 -> var1 > var2);
         if (this.llI1Illlll.IIIIlIllI1111I1lIl(350L)) {
            this.llI1Illlll.reset();
            this.lIII11llIIl1lI1lIl1 = this.IIII1l111III111llI1();
         }

         ItemEntity var3 = this.l11l111ll1IIIIl11Ill111IlI();
         if (var3 != null) {
            this.l111I1l1lI111IIl.reset();
            this.l1111IlIlIII1ll1I(var3.getBlockPos());
         } else {
            this.I111I1l1ll1 = -1;
            BlockPos var4 = this.I1II1lII1111IIlII1lIIIl11();
            if (var4 != null) {
               this.l111I1l1lI111IIl.reset();
               this.I1I1lI111lII1(var4, var1);
            } else {
               this.lI111llIIl1l = null;
               if (this.useBrush.isEnabled()) {
                  BlockPos var5 = this.I111IlIll1I1llI1l1I1ll1II111();
                  if (var5 != null) {
                     this.l111I1l1lI111IIl.reset();
                     this.IIl111l1IIl11I1IIII11(var5);
                     return;
                  }
               }

               this.l11I1lIl1II11llIIll1llI = null;
               if (this.l111I1l1lI111IIl.IIIIlIllI1111I1lIl(30000L)) {
                  this.l111I1l1lI111IIl.reset();
                  this.notify("Ваз не видно — продолжаю обход данжа.");
               }

               this.llIl1lIl1l();
            }
         }
      }
   }

   private BlockPos IIIl1llll1lIIlI1lIlII1l1lI1III(boolean var1) {
      BlockPos var2 = GC.player.getBlockPos();
      Mutable var3 = new Mutable();

      for (int var4 = -4; var4 <= 4; var4++) {
         for (int var5 = -4; var5 <= 4; var5++) {
            for (int var6 = -4; var6 <= 4; var6++) {
               var3.set(var2.getX() + var4, var2.getY() + var5, var2.getZ() + var6);
               if (GC.world.getBlockState(var3).isOf(Blocks.CHEST)
                  && GC.world.getBlockState(var3.down()).isOf(Blocks.HOPPER) == var1
                  && GC.world.getBlockState(var3.up()).isAir()) {
                  BlockPos var7 = var3.toImmutable();
                  if (this.I1I11lIII111lIll1(var7) != null) {
                     return var7;
                  }
               }
            }
         }
      }

      return null;
   }

   private boolean IIlIll1I11llIII11lII11l1111Ill() {
      return this.lIl111I1llll1IlIlllIlI1I() >= 0 && this.lIl111I1llll1IlIlllIlI1I() == AutoWardenManager.lIl111I1llll1IlIlllIlI1I();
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

   private boolean I1I1lIllIllll11(int var1) {
      if (var1 < 9) {
         GC.player.getInventory().setSelectedSlot(var1);
         return true;
      }

      if (I111Ill1lIllIIIl.IllI1l1l1(EndLooter.class)) {
         int var2 = GC.player.getInventory().getSelectedSlot();
         I111Ill1lIllIIIl.II1Il11l111II11IIl(EndLooter.class, () -> {
            if (GC.player.currentScreenHandler instanceof PlayerScreenHandler) {
               l1lII1IllIII.II1Il11l111II11IIl(var1, var2, SlotActionType.SWAP, false);
            }
         });
      }

      return false;
   }

   private static List<Integer> IIl11IIll1Il1l1llIlll1l1I1I1(String var0) {
      ArrayList var1 = new ArrayList();

      for (String var5 : var0.split("[^0-9]+")) {
         if (!var5.isEmpty() && var5.length() <= 3) {
            try {
               int var6 = Integer.parseInt(var5);
               if (var6 >= 1 && var6 <= 999 && !var1.contains(var6)) {
                  var1.add(var6);
               }
            } catch (NumberFormatException var7) {
            }
         }
      }

      return var1;
   }

   private int lIll1Il1lll111l11l1I1llllI(Predicate<ItemStack> var1) {
      for (int var2 = 0; var2 < 36; var2++) {
         if (var1.test(GC.player.getInventory().getStack(var2))) {
            return var2;
         }
      }

      return -1;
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

   private boolean I1I1111II1lIlII1IlIIII1I11() {
      if (this.lll1I1I1IlI11I1ll()) {
         this.ll1IIII11lIllI11l11IIllIIllI();
         return true;
      }

      if (!GC.player.getOffHandStack().isEmpty() && !this.l11IIlII1IIIlI11l11I11l11I.IIIIlIllI1111I1lIl(3000L)) {
         if (this.l11IIlII1IIIlI11l11I11l11I.IIIIlIllI1111I1lIl(600L) && I111Ill1lIllIIIl.IllI1l1l1(EndLooter.class)) {
            int var1 = this.llIl1IIlll;
            boolean var2 = GC.player.getOffHandStack().isOf(Items.GLASS_BOTTLE);
            I111Ill1lIllIIIl.II1Il11l111II11IIl(EndLooter.class, () -> {
               if (GC.player.currentScreenHandler instanceof PlayerScreenHandler) {
                  if (var2) {
                     l1lII1IllIII.II1Il11l111II11IIl(45, 1, SlotActionType.THROW, false);
                  } else {
                     l1lII1IllIII.II1Il11l111II11IIl(var1, 40, SlotActionType.SWAP, false);
                  }
               }
            });
            this.llIl1IIlll = -1;
            this.lIIII1l11I1l1I11I111l11I1 = 0;
            this.l11IIlII1IIIlI11l11I11l11I.reset();
         }

         return true;
      } else {
         this.llIl1IIlll = -1;
         this.lIIII1l11I1l1I11I111l11I1 = 0;
         this.l11IIlII1IIIlI11l11I11l11I.reset();
         return false;
      }
   }

   private boolean I1Il1llI1II1lIllII1IIIIIIl1() {
      int var1 = this.l1l1IlIll1lI11IllIlIllllll();
      if (var1 > 20 || this.II111l11IlIlII111Il() <= 1 || GC.player.getHungerManager().getFoodLevel() < 8) {
         this.I1111lIlll1lI11IIl("ухожу: лута " + var1 + ", свободно " + this.II111l11IlIlII111Il());
         this.lI1ll1lIlII11l11II111I = EndLooter.l1I1IlllIlI.lI1l11IlII1l111llllI1Ill111;
         return true;
      } else if (!AutoWardenManager.lIl111lllIlIl() && var1 > 8) {
         this.I1111lIlll1lI11IIl("ухожу: лута " + var1 + ", боя нет");
         this.lI1ll1lIlII11l11II111I = EndLooter.l1I1IlllIlI.lI1l11IlII1l111llllI1Ill111;
         return true;
      } else {
         int var2 = AutoWardenManager.llIlllIl1lIlllI1llI1ll1IlI();
         if (var2 >= 0 && var2 < 7 && !this.lllI1IIllI1II1(14.0) && var1 > 7) {
            this.lI1ll1lIlII11l11II111I = EndLooter.l1I1IlllIlI.lI1l11IlII1l111llllI1Ill111;
            return true;
         } else {
            return false;
         }
      }
   }

   private void I1I1lIIIII1IIl11I() {
      this.llll1llIllIIllI1llll1I1I();
      this.lIIII1l11I1l1I11I111l11I1 = this.llIl1IIlll >= 0 ? 3 : 0;
      this.l11IIlII1IIIlI11l11I11l11I.reset();
   }

   private boolean llll1111IllllI() {
      if (!GC.world.getRegistryKey().getValue().toString().equals("minecraft:the_end")) {
         return false;
      }

      BlockPos var1 = GC.player.getBlockPos();

      for (int var2 = -3; var2 <= 1; var2++) {
         for (int var3 = -4; var3 <= 4; var3++) {
            for (int var4 = -4; var4 <= 4; var4++) {
               if (GC.world.getBlockState(var1.add(var3, var2, var4)).isOf(Blocks.END_STONE)) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   public static final class II1Il11l111II11IIl {
      private final String Il1lllII11ll1l1llII1l111IlIlll;
      private final int l111llI1lll1I;
      private static final int __avt = 23070;

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.Il1lllII11ll1l1llII1l111IlIlll, this.l111llI1lll1I);
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public String text() {
         return this.Il1lllII11ll1l1llII1l111IlIlll;
      }

      public int ll1I1IllIII111l1lllIIll() {
         return this.l111llI1lll1I;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "text=" + this.Il1lllII11ll1l1llII1l111IlIlll + ", " + "status=" + this.l111llI1lll1I + "]";
      }

      private II1Il11l111II11IIl(String var1, int var2) {
         this.Il1lllII11ll1l1llII1l111IlIlll = var1;
         this.l111llI1lll1I = var2;
      }
   }

   enum l1I1IlllIlI {
      lI1Il1I11lI1IlIll1l1,
      l1l1lIlIl1,
      II1l1111I1I1,
      lI1l11IlII1l111llllI1Ill111;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
