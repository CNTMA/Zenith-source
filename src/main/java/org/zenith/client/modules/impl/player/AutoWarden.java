package org.zenith.client.modules.impl.player;

import baritone.api.BaritoneAPI;
import baritone.api.Settings;
import baritone.api.Settings.Setting;
import baritone.api.behavior.IPathingBehavior;
import baritone.api.pathing.calc.IPath;
import baritone.api.pathing.goals.GoalNear;
import baritone.api.pathing.goals.GoalRunAway;
import baritone.api.pathing.movement.IMovement;
import baritone.api.pathing.path.IPathExecutor;
import com.darkmagician6.eventapi.EventTarget;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.enums.ChestType;
import net.minecraft.client.gui.screen.DeathScreen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.util.InputUtil;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.WardenEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ArrowItem;
import net.minecraft.item.AxeItem;
import net.minecraft.item.BannerItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.ShovelItem;
import net.minecraft.item.SmithingTemplateItem;
import net.minecraft.network.packet.s2c.play.PlaySoundFromEntityS2CPacket;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.state.property.Properties;
import net.minecraft.util.Hand;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.util.math.Direction.Type;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import org.zenith.Color;
import org.zenith.I111Ill1lIllIIIl;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.I1lI1lll1ll11Il;
import org.zenith.I1ll1lllIII11l1;
import org.zenith.II1IlllIIl11l;
import org.zenith.Rotation;
import org.zenith.IIIII1111111I11l1l1I1l1I1lI1l;
import org.zenith.IIIIIIlIll1I1II1lIlI;
import org.zenith.IIl1Ill1lIII1I11lIl1l1IIIl;
import org.zenith.IIlIIIIl1llI;
import org.zenith.Il11lII1II1I;
import org.zenith.IlI11lIIlIl1Il1I1lI;
import org.zenith.IlIl11llIl1l11l111IIlllllI;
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
import org.zenith.lIlll11l11l1l11lll111I1IllI;
import org.zenith.ChatReceiveEvent;
import org.zenith.PlayerInputEvent;
import org.zenith.PacketEvent;
import org.zenith.ModeSetting;
import org.zenith.lllllIIII1l1111IllI;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.CustomDrawContext;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "AutoWarden", category = ModuleCategory.PLAYER, description = "module.autowarden.description")
@Allow2Generation(level = GenerationLevel.FAST)
public class AutoWarden extends Module {
   public static final AutoWarden l1Il11l1III1I1l11lIl1lI11IIIl = new AutoWarden();
   private final BooleanSetting useSpeed = new BooleanSetting("module.autoWarden.useSpeed", "module.autoWarden.useSpeed.desc", false);
   private final BooleanSetting homeless = new BooleanSetting("module.autoWarden.homeless", "module.autoWarden.homeless.desc", false);
   private final ModeSetting lootPriority = new ModeSetting(
      "module.autoWarden.lootPriority",
      "module.autoWarden.lootPriority.desc",
      "module.autoWarden.lootPriority.medium",
      "module.autoWarden.lootPriority.low",
      "module.autoWarden.lootPriority.high"
   );
   private final NumberSetting escapeLoot = new NumberSetting(
      "module.autoWarden.escapeLoot", 8.0F, 1.0F, 27.0F, 1.0F, "module.autoWarden.escapeLoot.desc", "слот"
   );
   private final NumberSetting anCooldown = new NumberSetting(
      "module.autoWarden.anCooldown", 30.0F, 10.0F, 600.0F, 5.0F, "module.autoWarden.anCooldown.desc", "сек"
   );
   private final BooleanSetting debug = new BooleanSetting("module.autoWarden.debug", "module.autoWarden.debug.desc", false);
   private final StringSetting homeAnarchy = new StringSetting(
      "module.autoWarden.homeAnarchy", "module.autoWarden.homeAnarchy.desc", "", "module.autoWarden.homeAnarchy.empty"
   );
   private final StringSetting wardenAnarchies = new StringSetting(
      "module.autoWarden.wardenAnarchies", "module.autoWarden.wardenAnarchies.desc", "", "303, 304, 318"
   );
   private final GroupSetting anarchySettings = new GroupSetting(
      "module.autoWarden.anarchySettings", "module.autoWarden.anarchySettings.desc", this.homeAnarchy, this.wardenAnarchies
   );
   private final List<Integer> ll11lIl11lIlI1 = new ArrayList<>();
   private String l1I1l1lI1lIllIIIlllll1IIIll;
   private final Map<BlockPos, Integer> lIIIIl11lllI111 = new HashMap<>();
   private final Set<BlockPos> Ill1Il11lllI1I = new HashSet<>();
   private final Map<Object, AutoWarden.II1Il11l111II11IIl> I11l11Illll = new HashMap<>();
   private final Map<Object, AutoWarden.l1lll11l1l> IlI111ll11III11I11lI = new HashMap<>();
   private Vec3d lI1ll1l1llIl;
   private static final long llII1lll1I1Il11 = 45000L;
   private static final long Ill1IIlIl1lII1I1II11llI1l = 10000L;
   private final Queue<Vec3d> IIl1I1I1Il11l1lll = new ConcurrentLinkedQueue<>();
   private final Map<Integer, Long> lllIl1l1l1Il1III1lI1IllI1II = new HashMap<>();
   private final Map<Integer, Long> I1I11IlI1I1I11I = new HashMap<>();
   private int lll11l1ll11I1I11I1III1l1l111 = Integer.MIN_VALUE;
   private Rotation lI1l11II1IIIIIIII1;
   private final IlI11lIIlIl1Il1I1lI Illl11I1llIII = new IlI11lIIlIl1Il1I1lI();
   private static final long lI1lIlllll11111IlI = 30000L;
   private static final double I1I1Ill1lI1IIllllI11l1llII = 22.0;
   private static final double l1Il1IlIIll1 = 40.0;
   private static final double lll1111llI1 = 9.0;
   private static final int lIlI1ll1Ill11II11lI1llIlI1lI = 25;
   private static final double IlllllI1I = 20.0;
   private static final int lI1ll11lll11I = 600;
   private static final double IlI11IIll1Il = 3600.0;
   private static final double II11I1IlIlll = 4.5;
   private static final double I1llIl1IIlI111lllI1I1Il1I = 3.0;
   private static final double IlIl1I1I1lIIl1lIIl1 = 20.0;
   private static final double I1l1lIllll111IlllIl1lIII = 6.0;
   private static final long Il1l11Il1IIIl11lIIIIIlIl = 8000L;
   private static final double l1lIIll1I1l1 = 0.15;
   private static final double Il1I1lIl1l11I1Illl = 1.2;
   private static final long llll11I111l1lI1Il1IIIII = 3000L;
   private static final double IlI1IIIl1I = 32.0;
   private static final double ll11llI1lllII = 3.0;
   private static final long lII1lI1IIIllII1IlIlII1llIllI = 25000L;
   private static final double ll1lI1lII111I11I1IlIl11lIll = 16.0;
   private static final long l1IIl11IIIl = 8000L;
   private static final double IIIllI111Il1I11I1lIII1Il1 = 7.1;
   private static final long II1l1111I1lll1I11III1 = 3000L;
   private static final double lIIlI1lllIlIllIl11lI11I11l = 1.6;
   private static final double l1Il11IIIllIllIll = 4.5;
   private static final long lll1IllIl11llI1lI1lII1 = 3000L;
   private static final double llI1I1I11lI1l1l1 = 0.9;
   private static final double l11IlIllllII1 = 5.0;
   private static final int llII11lllIl1IIl1II1lIl = 10;
   private AutoWarden.l1IIl11lI llIlIl1lIl1l1 = AutoWarden.l1IIl11lI.IlIIll1lIl1IlI1l1III;
   private int IlI11llll1l1II11I1I1l = 1;
   private int IIIl1Ill1lIllll;
   private boolean llI11llllI1ll11ll1;
   private int Il1ll11111I;
   private long IIIl1IllIlIIIIl1I1lIIlIIIIIl1I;
   private int IlI1I1III1 = -1;
   private long llIlIIIIllII1l1ll;
   private final Map<Integer, Long> l1IlIlII11l1 = new HashMap<>();
   private final Map<BlockPos, IIl1Ill1lIII1I11lIl1l1IIIl.l1I1IlllIlI> lI111I1I1IlIIIll = new HashMap<>();
   private boolean I1111IlII1IIl;
   private IIl1Ill1lIII1I11lIl1l1IIIl.l1I1IlllIlI ll1IlIlIlll1l1lIIl1Illl1;
   private IIl1Ill1lIII1I11lIl1l1IIIl.l1I1IlllIlI IIlll1lIII1lIl1IIIIIl11111;
   private int l111l1I11111IlIlI1I;
   private int l1l1l1lI1I1llIl1lllll11III11;
   private final Map<BlockPos, Long> II1II1II1l1lI11IIlllllIl1 = new HashMap<>();
   private long holdUntil;
   private IIl1Ill1lIII1I11lIl1l1IIIl.l1I1IlllIlI lI1lIlIII11lIl1l1lII11l1l;
   private long lIl11llI1IlI1l11II1IIlII;
   private boolean lll1l1IlI1lIlIl1I1lI = true;
   private String IlI11llIlI1IlIlll111lI1I = "";
   private long lII111l111ll1I1II11lI11l;
   private BlockPos lIllIllllII1llll;
   private long l1I1ll11llII1l1111111Ill1l1ll;
   private int Il11I11111I1ll1llI11III1I;
   private BlockPos IIIl11lll1III11lII1ll1I1;
   private BlockPos lIlII1I1ll1;
   private long lI1lIIIlll1llIIl1IlIlI;
   private int lII1I1IllI1I111l1l1IlI;
   private static final int lI1I11I1IIl1I1I = 8;
   private String l11IlII1I1II1IlIlI1lIllI1llI1;
   private long IllII1llllllIIIIIll1;
   private double lI1ll111llllI11lI111l1IlI1II1;
   private boolean l1llII1lIl;
   private float IlIl1l11I1Il1lIlIIIIlIl1I1lI;
   private BlockPos IlIll1111I1l11lI1llII;
   private final IIIIIIlIll1I1II1lIlI l11l1IIl1II1I1I11IlIl = new IIIIIIlIll1I1II1lIlI();
   private float IllIIII111Il1II = Float.NaN;
   private final IIlIIIIl1llI I1I1l111lIllllIIl = new IIlIIIIl1llI(this::II1Il11I11lIlII1I1l11lIlIIl1l);
   private final Map<Setting<?>, Object> l1III1llllI = new HashMap<>();
   private BlockPos II1I1l111Illll1III1I11lI1lI1;
   private Vec3d lI1II11lIlI;
   private boolean l1lII111lllII1I1II1lI1l111I;
   private int lI1I1l11lI11llI1IIIl11lIll1;
   private int ll1Il11lll1 = -1;
   private int I1lIIl1l111lIlI1l1;
   private AutoWarden.IllI1l1l1 ll1lIll11l1lIIlI1l1IlI;
   private int llI111l1l1Il = -1;
   private int lI11IlIl1IlI1I1ll1I1Ill;
   private long I1l1l1I111II1l11I1l1llI1;
   private String I11I1ll11111l11lIlI1l1l1I1III = "";
   private AutoWarden.I1lIIII1III1lIlIl1l l1lIl11II1lII1l1I;
   private int l1IlII1I1l11IlIlllllI11l;
   private boolean lllIIl1llIl1Ill;
   private final List<AutoWarden.l1I1IlllIlI> I1lIll1II111I11I111I11ll11I = new ArrayList<>();
   private int IIII1l11lII1I1;
   private int I1I11lI11lI;
   private int lIIIIll1IIIIllIIl1lI1l1II;
   private long l11IIIl1IIllIl1l1l1II1l1;
   private long l1III11l11IIlII1lIIIllIIIlII;
   private long IlIl1lI1IIIl1;
   private long ll1llIl1111lIl1I1IlIIIII1Ill1;
   private long I1ll1lII1IlllIIl;
   private Boolean I111IlIllIl1I1l1111l1IlI;
   private Boolean IlIlIlllIl;
   private String II1I1I1Illll1lll1IIIlll1llI;
   private int IlIllll1I111lI1;
   private final Set<String> IlllIIlI1lIIll11II = new HashSet<>();
   private long lI1lIlIIIl11ll;
   private long lI1IlIlIIII;
   private int IlIIlllII1I11IIlIlI = -1;
   private long ll1lIlllIIII1l1ll1lII111;
   private static final int lI11IlI1lllI1IIlll = 2400;
   private static final int ll1lIII111II11l1 = 10;
   private static final Set<Item> lIlIIIIl1lllI111llll = Set.of(Items.CHORUS_FRUIT, Items.PUFFERFISH, Items.DRIED_KELP);
   private static final Set<Item> ll1llI1111I1IlII1lIIIl = Set.of(
      Items.BEEF, Items.PORKCHOP, Items.CHICKEN, Items.MUTTON, Items.RABBIT, Items.COD, Items.SALMON, Items.POTATO
   );
   private final Map<BlockPos, Double> l1IlIlIlIl = new HashMap<>();
   private int l111IlIIl11Illl;
   private int I1I11lll111IIIll1II11l11I111l = -1;
   private double Ill1Ill11lI1l1l111III = 3.0;
   private int ll1l111111l1IIl11Il11lI1I1l11 = -1;
   private long l1111lI1I1I1l1lll1llI1ll;
   private long I1I11I11111lII1I;
   private final lIlll11l11l1l11lll111I1IllI lIl11IllIIlI1lllIlIl1ll = new lIlll11l11l1l11lll111I1IllI();
   private final IlIl11llIl1l11l111IIlllllI lI11llI1IlIl1I11IlIl1l = new IlIl11llIl1l11l111IIlllllI();
   private List<BlockPos> Il1Ill1IIlll11;
   private int lllI1I11lll11ll11Il1;
   private long IIllI1IIll1l11l11I1IIIII1;
   private long lll1ll1l1Il111l11Il1l1l1IIll;
   private long I1l1lIIIl1llIl1;
   private int llIl11l1lIl1II11l11I = Integer.MIN_VALUE;
   private double III1llII11l = Double.MAX_VALUE;
   private BlockPos IIII1I11lIlIl1IllIl1;
   private Vec3d l11lI11lIllll1l1111IIll;
   private int I1IlI1IlI11I1lIIIlIIII11l11ll;
   private long IIllIl1I1l1l1l11lI;
   private final ArrayDeque<Vec3d> lIl1IIllIlI11llI1 = new ArrayDeque<>();
   private long I1lIIIIIlI1lll;
   private boolean l1lIllIllIIll1Il1lI1ll1ll;
   private long I11II1III1II1ll11IlI1;
   private long IIIlI111l1l;
   private int II111l1I11lIl1ll1l1 = -1;
   private static final int l1I1l1l1I1I111 = 9;
   private static final int __avt = __aetherealVaultGate();

   private boolean l11IllI1I11(double var1, double var3) {
      Box var5 = GC.player.getBoundingBox();
      double var6 = 0.0;
      double var8 = 0.0;
      double var10 = 0.0;
      double var12 = 0.42;

      for (int var14 = 1; var14 <= 12; var14++) {
         var6 += var1 * 0.33;
         var8 += var3 * 0.33;
         var10 += var12;
         var12 = (var12 - 0.08) * 0.98;
         if (!GC.world.isSpaceEmpty(GC.player, var5.offset(var6, Math.max(0.0, var10), var8))) {
            return false;
         }

         if (var10 <= 0.0) {
            break;
         }
      }

      return this.lI11llI1IlIl1I11IlIl1l
         .lllIlIIllIl1lI1l1lI1lll1IIl()
         .lIIIlI1III1(MathHelper.floor(GC.player.getX() + var6), GC.player.getBlockPos().getY(), MathHelper.floor(GC.player.getZ() + var8));
   }

   private void II1IllIIlIIII11III11IIll1l11() {
      if (AutoWardenManager.lII1l111lIl1I11IIIl11lIlI()) {
         this.IlIllll1I111lI1 = 0;
      }

      if (GC.player.age % 20 == 0 && !this.homeless.isEnabled() && this.IIlIll1I11llIII11lII11l1111Ill() && GC.player.age >= 60) {
         this.I111IlIllIl1I1l1111l1IlI = this.IIIl1llll1lIIlI1lIlII1l1lI1III(true) != null;
         this.IlIlIlllIl = this.IIIl1llll1lIIlI1lIlII1l1lI1III(false) != null;
         if (!this.IIIlllIl1ll1llIl1Ill1I()) {
            this.II1I1I1Illll1lll1IIIlll1llI = null;
         }
      }
   }

   private boolean I1Il11IlI(double var1) {
      for (BlockPos var4 : AutoWardenManager.ll1IlIlIlII11lIIIl11II1Il111()) {
         if (GC.player.squaredDistanceTo(Vec3d.ofCenter(var4)) <= var1 * var1) {
            return true;
         }
      }

      return false;
   }

   private Rotation II1Il11I11lIlII1I1l11lIlIIl1l(Rotation var1) {
      if (!GB.l11lllIIl1lI11lI().lll1I11l1111II111IlIlI1Il()) {
         return var1;
      }

      Rotation var2 = this.MojangApi(GB.II1Il11l111II11IIl(GB.II11111lllIlIII11ll(), var1), var1);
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

   private void II11lIII1II11Il1l11l1III1() {
      if (this.lll1I1I1IlI11I1ll() && ThreadLocalRandom.current().nextInt(4) == 0) {
         this.ll1IIII11lIllI11l11IIllIIllI();
      }
   }

   private void I1I1l11l1ll1() {
      Vec3d var1 = GC.player.getEyePos();
      Vec3d var2 = GC.player.getRotationVector();
      this.lI1l11II1IIIIIIII1 = Rotation.ItemFilter(var1.add(var2.x, 2.5, var2.z), var1);
   }

   private BlockPos II1Il11l111II11IIl(BlockPos var1, long var2) {
      double var4 = this.I1IlII1l1l1lll(var1);
      IIl1Ill1lIII1I11lIl1l1IIIl.l1lll11l1l var6 = this.IlI1I1l1III11llIII11l1l1l11();
      List var7 = this.lIl11IllIIlI1lllIlIl1ll.l1l1I11l11lIlIlIl1I1ll();
      BlockPos var8 = null;
      double var9 = 0.0;

      for (BlockPos var12 : this.l1I1IlIII1I1lI11IIII()) {
         if (!var12.equals(var1)) {
            double var13 = this.I1IlII1l1l1lll(var12);
            if (!(var13 > 6.0) && !(var13 >= var4)) {
               double var15 = var13 + 3.0 + this.l1IIl11lI(Vec3d.ofCenter(var12), var1) - var4;
               if (!(var15 > 4.5)) {
                  long var17 = var2 + (long)(var13 * 1000.0);
                  double var19 = AutoWardenManager.lIll1Il1lll111l11l1I1llllI(var12, var17);
                  if (!(var19 < 0.25) && this.l1I1IlllIlI(var12, var2) == null) {
                     IIl1Ill1lIII1I11lIl1l1IIIl.l1I1IlllIlI var21 = this.II1Il11l111II11IIl(var12, var2, var6, var7, null);
                     if (var21.IlII11lI11IIII11I111II1lI() && !(var21.l11I1II1l11lI1I1() > var13 + 0.5)) {
                        this.lI111I1I1IlIIIll.put(var12, var21);
                        double var22 = (var21.value() * (1.0 - var21.I1I1IIIIl1I1I1lI1I()) - var21.I1I1IIIIl1I1I1lI1I() * var6.IIlIllIllIll1IIl1l1l())
                           / Math.max(0.5, var15);
                        if (var22 > var9) {
                           var9 = var22;
                           var8 = var12;
                        }
                     }
                  }
               }
            }
         }
      }

      return var8;
   }

   private static String II1Il11l111II11IIl(StringSetting var0) {
      return var0.getValue() == null ? "" : var0.getValue();
   }

   private boolean ll1lI1l111lllllI1(ItemStack var1) {
      return this.II1Il11l111II11IIl(var1, StatusEffects.SPEED);
   }

   private static void II1Il11l111II11IIl(List<Vec3d> var0, IPathExecutor var1, int var2) {
      List var3 = var1.getPath().positions();

      for (int var4 = var2; var4 < var3.size(); var4++) {
         var0.add(Vec3d.ofBottomCenter((Vec3i)var3.get(var4)));
      }
   }

   private boolean l1l1llIIIlII11ll() {
      if (this.lIl11IllIIlI1lllIlIl1ll.II1l11Il1I1I(5000L)) {
         return true;
      }

      for (lIlll11l11l1l11lll111I1IllI.l1lll11l1l var2 : this.lIl11IllIIlI1lllIlIl1ll.l1lI1l1111II111I11l(5000L)) {
         if (var2.l1IIllII1IlI1l111IIlllIlI1lI() && var2.I1II1lI1I1IlI() <= 32.0 || var2.IIl1I1Il11I1lIlIIIIlI() <= 1000L && var2.I1II1lI1I1IlI() <= 3.0) {
            return true;
         }
      }

      return false;
   }

   private int ll1II11lII11IIlII1l1I1II11() {
      int var1 = 0;

      for (int var2 = 0; var2 < 36; var2++) {
         ItemStack var3 = GC.player.getInventory().getStack(var2);
         if (this.IllIlll1II11l1I1l(var3) && !this.II1ll11lIl1l1I1ll1lllI1l(var3) && !var3.isOf(Items.GLASS_BOTTLE)) {
            var1++;
         }
      }

      return var1;
   }

   private boolean Ill1IlI1IlIll1l11I1lIllI1lI() {
      return GC.player.getVelocity().horizontalLengthSquared() > 0.0025;
   }

   private void II1Il11l111II11IIl(String var1, long var2, boolean var4) {
      this.I1111lIlll1lI11IIl("ухожу: " + var1);
      this.IIIl1IllIlIIIIl1I1lIIlIIIIIl1I = 0L;
      int var5 = AutoWardenManager.lIl111I1llll1IlIlllIlI1I();
      long var6 = this.II1l1l1l11111ll1ll1l();
      if (var6 > 0L && var5 >= 0) {
         this.lllIl1l1l1Il1III1lI1IllI1II.merge(var5, System.currentTimeMillis() + var6, Math::max);
      }

      this.llI11llllI1ll11ll1 = var4;
      this.IIIl11lll1III11lII1ll1I1 = null;
      this.llIlIl1lIl1l1 = AutoWarden.l1IIl11lI.l1I11lllI1;
   }

   private void lIllIII1IIII1Il1III1IlI11() {
      boolean var1 = this.lll1I1I1IlI11I1ll();
      if (this.l1lII111lllII1I1II1lI1l111I && !var1) {
         if (AutoWardenManager.lII1l111lIl1I11IIIl11lIlI()) {
            this.l11l1IIl1II1I1I11IlIl.Il1l1lI1Il1I1l1lll();
         }

         if (this.ll1l111111l1IIl11Il11lI1I1l11 >= 0) {
            int var2 = Math.max(0, this.ll1II11lII11IIlII1l1I1II11() - this.ll1l111111l1IIl11Il11lI1I1l11);
            this.Ill1Ill11lI1l1l111III = this.Ill1Ill11lI1l1l111III * 0.7 + var2 * 0.3;
            this.ll1l111111l1IIl11Il11lI1I1l11 = -1;
         }

         this.ll1Il11lll1 = -1;
         this.ll1lIll11l1lIIlI1l1IlI = null;
      }

      this.l1lII111lllII1I1II1lI1l111I = var1;
   }

   private int IllI11I() {
      return Math.max(1, (int)Math.ceil(this.Ill1Ill11lI1l1l111III / 2.0));
   }

   private void IIlIlll111l() {
      this.Il1ll1Il1I1IlII1(18);
      if (this.ll1I1l1ll111111lllI1lI()) {
         if (this.Ill1IlI1IlIll1l11I1lIllI1lI()) {
            this.Ill11lllIIlI1111I();
         }
      } else if (!this.I1Il1llI1II1lIllII1IIIIIIl1()) {
         List var1 = this.l1IlIII1IlI1I1ll1lII11llIlll();
         if (var1.size() <= 1) {
            if (GC.player.age % 20 == 0) {
               this.notify("Анархии Вардена не заданы — вписать через запятую в настройках функции");
            }
         } else {
            if (this.IlI11llll1l1II11I1I1l >= var1.size()) {
               this.IlI11llll1l1II11I1I1l = 1;
            }

            int var2 = (Integer)var1.get(this.IlI11llll1l1II11I1I1l);
            if (AutoWardenManager.lIl111I1llll1IlIlllIlI1I() != var2) {
               if (this.IIlIll1I11llIII11lII11l1111Ill()) {
                  int var3 = this.IIIl1l1l1lI11II(-1);
                  if (var3 < 0) {
                     if (this.lI1IlIlIIII == 0L) {
                        this.lI1IlIlIIII = System.currentTimeMillis();
                     }

                     long var4 = this.llIl1IIlIIIllllII1l1l1II1Ill();
                     long var6 = this.llIIl1l1IIllIIlIll1I1I1I1Il1();
                     this.I1111lIlll1lI11IIl(
                        "жду дома: везде всё на откате или опасно"
                           + (var6 > 0L ? ", штраф ещё " + var6 / 1000L + " сек" : "")
                           + (var4 < 0L ? "" : ", ближайший откат через " + var4 / 1000L + " сек")
                     );
                     return;
                  }

                  this.IlI11llll1l1II11I1I1l = var1.indexOf(var3);
                  var2 = var3;
               }

               this.lI1IlIlIIII = 0L;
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

   private boolean PlayerTickEndEvent(ItemStack var1) {
      return !var1.isEmpty()
         && !this.I1I11llII1ll11lII1ll1IllIl111(var1)
         && !var1.isOf(Items.GOLDEN_CARROT)
         && !this.lIIl1llIlI1I11Il1I1Illll(var1)
         && (!this.useSpeed.isEnabled() || !this.ll1lI1l111lllllI1(var1));
   }

   private boolean ll1IIII11lIllI11l11IIllIIllI() {
      if (this.lll1I1I1IlI11I1ll()) {
         GC.player.closeHandledScreen();
      }

      return !this.lll1I1I1IlI11I1ll();
   }

   private void II1Il11l111II11IIl(boolean var1, boolean var2, AutoWarden.l1IIl11lI var3) {
      if (!var1) {
         if (this.lll1I1I1IlI11I1ll()) {
            this.II11lIII1II11Il1l11l1III1();
         } else {
            this.llIlIl1lIl1l1 = var3;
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
            BlockPos var5 = this.IIIl1llll1lIIlI1lIlII1l1lI1III(var2);
            if (var5 != null && this.II1Il11l111II11IIl(var5, GC.player.getEyePos()) == null) {
               BlockPos var6 = this.lIllllII11IIIll11I(var5);
               if (var6 != null && !this.lIIl11lIl11l1l1lI11I1111I11()) {
                  this.I1111lIlll1lI11IIl("подхожу к сундуку " + var5 + ": отсюда луч до него не проходит");
                  this.l1111IlIlIII1ll1I(var6);
               }
            } else {
               this.l1IIl11lI(var5, 2);
            }
         }
      }
   }

   private BlockPos lIIIIII1IIl() {
      long var1 = System.currentTimeMillis();
      if (this.IIIl11lll1III11lII1ll1I1 != null) {
         if (this.Illl11I1llIII.IIIIlIllI1111I1lIl(30000L)) {
            this.l1Il1I1I1I1I1l1l1llI111I(this.IIIl11lll1III11lII1ll1I1);
         } else if (this.IIlll1lIII1lIl1IIIIIl11111 == null || GC.player.age - this.l1l1l1lI1I1llIl1lllll11III11 >= 5) {
            this.l1l1l1lI1I1llIl1lllll11III11 = GC.player.age;
            this.MovementPacketEvent(var1);
         }
      }

      if (this.IIIl11lll1III11lII1ll1I1 != null) {
         boolean var13 = GC.player.getEntityPos().squaredDistanceTo(Vec3d.ofCenter(this.IIIl11lll1III11lII1ll1I1)) < 64.0;
         if (GC.player.age % 5 == 0 && !var13) {
            BlockPos var4 = this.II1Il11l111II11IIl(this.IIIl11lll1III11lII1ll1I1, var1);
            if (var4 != null) {
               this.I1II1Il1I1ll11Il1I1llI11(
                  "detour:" + var4,
                  "по пути заскочу в "
                     + var4.toShortString()
                     + " ("
                     + AutoWardenManager.l111IlI1IIIl11I1II1l1l(var4)
                     + "): "
                     + IIl1Ill1lIII1I11lIl1l1IIIl.l1I1IlllIlI(this.lI111I1I1IlIIIll.get(var4))
               );
               this.IllIIlIlllIIIIl1lIIl(var4);
               this.Illl11I1llIII.reset();
               return this.IIIl11lll1III11lII1ll1I1;
            }
         }

         boolean var14 = this.ll1IlIlIlll1l1lIIl1Illl1 != null
            && this.IIlll1lIII1lIl1IIIIIl11111 != null
            && this.IIlll1lIII1lIl1IIIIIl11111.IllI111lI11I1l11Il11I1() - this.ll1IlIlIlll1l1lIIl1Illl1.IllI111lI11I1l11Il11I1() > 0.15
            && this.Illl11I1llIII.llI11lllI1llI1l111Il1lIIl1I11l() > 1000L;
         if (var14 || GC.player.age % 10 == 0 && !var13 && this.Illl11I1llIII.llI11lllI1llI1l111Il1lIIl1I11l() > 4000L) {
            BlockPos var5 = this.IIIl11lll1III11lII1ll1I1;
            double var6 = Math.max(0.01, this.IIlll1lIII1lIl1IIIIIl11111 != null ? this.IIlll1lIII1lIl1IIIIIl11111.I1lllllI1IlII1II() : 0.01);
            IIl1Ill1lIII1I11lIl1l1IIIl.l1I1IlllIlI var8 = this.ll1IlIlIlll1l1lIIl1Illl1;
            IIl1Ill1lIII1I11lIl1l1IIIl.l1I1IlllIlI var9 = this.IIlll1lIII1lIl1IIIIIl11111;
            BlockPos var10 = this.lIl1I1Il1lII1I11l1IIll1lIIlI();
            double var11 = var14 ? 1.2 : 1.6;
            if (var10 != null && !var10.equals(var5) && this.l1IlIlIlIl.getOrDefault(var10, 0.0) > var6 * var11) {
               this.I1II1Il1I1ll11Il1I1llI11(
                  "switch:" + var10,
                  (var14 ? String.format(Locale.ROOT, "риск пути вырос %.2f→%.2f, ", var8.IllI111lI11I1l11Il11I1(), var9.IllI111lI11I1l11Il11I1()) : "")
                     + "меняю "
                     + var5.toShortString()
                     + " → "
                     + var10.toShortString()
                     + ": "
                     + IIl1Ill1lIII1I11lIl1l1IIIl.l1I1IlllIlI(this.lI111I1I1IlIIIll.get(var10))
               );
               this.IllIIlIlllIIIIl1lIIl(var10);
               this.Illl11I1llIII.reset();
            } else {
               this.IIIl11lll1III11lII1ll1I1 = var5;
               this.ll1IlIlIlll1l1lIIl1Illl1 = var9 != null ? var9 : var8;
               this.IIlll1lIII1lIl1IIIIIl11111 = var9;
            }
         }

         return this.IIIl11lll1III11lII1ll1I1;
      } else {
         BlockPos var3 = this.lIl1I1Il1lII1I11l1IIll1lIIlI();
         if (var3 != null) {
            this.Illl11I1llIII.reset();
         }

         this.IllIIlIlllIIIIl1lIIl(var3);
         return var3;
      }
   }

   private void II1Il11l111II11IIl(HandledScreen<?> var1, Slot var2, int var3, SlotActionType var4) {
      if (var2 != null) {
         GC.interactionManager.clickSlot(var1.getScreenHandler().syncId, var2.id, var3, var4, GC.player);
      }
   }

   private void l1I11lII11l1lIllllll1l() {
      this.I1lIll1II111I11I111I11ll11I.remove(0);
      this.lIIIIll1IIIIllIIl1lI1l1II = 0;
      if (!this.I1lIll1II111I11I111I11ll11I.isEmpty()) {
         this.IIII1l11lII1I1 = this.I1lIll1II111I11I111I11ll11I.get(0).IlIII1I1IlIlIIl11lIlI();
      }
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (var1.Ill1ll1I11l1lllIIl() && GC.player != null) {
         AutoWardenManager.l1I1IlllIlI(var1.lII11l1II11lllI111I1l1I1l1());
         this.l11l1IIl1II1I1I11IlIl.l1I1IlllIlI(var1.lII11l1II11lllI111I1l1I1l1());
         this.lIl11IllIIlI1lllIlIl1ll.l1I1IlllIlI(var1.lII11l1II11lllI111I1l1I1l1());
         this.lI11llI1IlIl1I11IlIl1l.lllIlIIllIl1lI1l1lI1lll1IIl().l1I1IlllIlI(var1.lII11l1II11lllI111I1l1I1l1());
         String var2 = null;
         if (var1.lII11l1II11lllI111I1l1I1l1() instanceof PlaySoundS2CPacket var3) {
            var2 = this.lIIl11l111lIIl1ll(var3.getSound());
            if (var3.getCategory() == SoundCategory.PLAYERS) {
               this.IIl1I1I1Il11l1lll.add(new Vec3d(var3.getX(), var3.getY(), var3.getZ()));
            }
         } else if (var1.lII11l1II11lllI111I1l1I1l1() instanceof PlaySoundFromEntityS2CPacket var4) {
            var2 = this.lIIl11l111lIIl1ll(var4.getSound());
         }

         if (var2 != null) {
            if (var2.contains("warden.roar") || var2.contains("warden.angry") || var2.contains("warden.sonic")) {
               this.IIIl1Ill1lIllll = GC.player.age + 100;
            }
         }
      }
   }

   private boolean l1IIl11lI(BlockPos var1, int var2) {
      if (var1 != null && !this.lll1I1I1IlI11I1ll()) {
         Vec3d var3 = GC.player.getEyePos();
         Vec3d var4 = this.II1Il11l111II11IIl(var1, var3);
         if (var4 == null) {
            this.lI1l11II1IIIIIIII1 = null;
            this.I1111lIlll1lI11IIl("interact: точку прицела не нашёл");
            return false;
         }

         Rotation var5 = Rotation.ItemFilter(var4, var3);
         this.lI1l11II1IIIIIIII1 = var5;
         this.ll1llIl1111lIl1I1IlIIIII1Ill1 = System.currentTimeMillis() + 250L;
         if (GC.player.age % var2 != 0) {
            return false;
         }

         if (GC.player.isOnGround() && !(GC.player.getVelocity().horizontalLengthSquared() > 0.003)) {
            Rotation var6 = GA.I1IllIIlI1lI1111IllI();
            BlockHitResult var7 = this.II1Il11l111II11IIl(var3, var6, var1);
            if (var7 == null) {
               this.I1111lIlll1lI11IIl(String.format("interact: прицел ещё не на сундуке, промах %.1f", var6.IIIl1lIl1I1111llIlI1IIlIlI(var5)));
               return false;
            }

            boolean var8 = !GC.player.getMainHandStack().isEmpty() || !GC.player.getOffHandStack().isEmpty();
            if (var8 && GC.player.isSneaking()) {
               this.l1111lI1I1I1l1lll1llI1ll = System.currentTimeMillis() + 300L;
               return false;
            }

            GC.interactionManager.interactBlock(GC.player, Hand.MAIN_HAND, var7);
            GC.player.swingHand(Hand.MAIN_HAND);
            this.lI1I1l11lI11llI1IIIl11lIll1 = this.IIlIlll11I1III1IIlIl111111ll(4, 7);
            this.I1111lIlll1lI11IIl("interact: ОТКРЫВАЮ " + var1);
            this.II1I1l111Illll1III1I11lI1lI1 = null;
            this.IlIll1111I1l11lI1llII = var1;
            if (AutoWardenManager.lII1l111lIl1I11IIIl11lIlI()) {
               this.l11l1IIl1II1I1I11IlIl.Il1l1lI1Il1I1l1lll();
            }

            return true;
         } else {
            return false;
         }
      } else {
         this.lI1l11II1IIIIIIII1 = null;
         return false;
      }
   }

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

            int var3 = this.l1IlIII1IlI1I1ll1lII11llIlll().indexOf(AutoWardenManager.lIl111I1llll1IlIlllIlI1I());
            this.IlI11llll1l1II11I1I1l = var3 > 0 ? var3 : 1;
            this.llIlIl1lIl1l1 = AutoWarden.l1IIl11lI.l1lIl1IlIl1ll11ll1lI1II1I;
            this.llI11llllI1ll11ll1 = false;
            this.Il1ll11111I = 0;
            this.IIIl1IllIlIIIIl1I1lIIlIIIIIl1I = 0L;
            this.IlI1I1III1 = -1;
            this.l1IlIlII11l1.clear();
            this.I11I11l1lI1Il1l1();
            this.lII1I1IllI1I111l1l1IlI = 0;
            this.lIllIllllII1llll = null;
            this.IlIll1111I1l11lI1llII = null;
            this.II1I1l111Illll1III1I11lI1lI1 = null;
            this.ll1Il11lll1 = -1;
            this.ll1lIll11l1lIIlI1l1IlI = null;
            this.lI1I1l11lI11llI1IIIl11lIll1 = 0;
            this.I1l1l1I111II1l11I1l1llI1 = 0L;
            this.llI111l1l1Il = -1;
            this.lllI1l11111l1IIII111II1IlI1l();
            this.I11l11Illll.clear();
            this.IlI111ll11III11I11lI.clear();
            this.lI1ll1l1llIl = null;
            this.IIl1I1I1Il11l1lll.clear();
            this.l11l1IIl1II1I1I11IlIl.reset();
            this.lIl11IllIIlI1lllIlIl1ll.reset();
            this.lI11llI1IlIl1I11IlIl1l.reset();
            this.Il1Ill1IIlll11 = null;
            AutoWardenManager.reset();
            this.I1ll1lII1IlllIIl = System.currentTimeMillis() + 12000L;
            this.IlllIIlI1lIIll11II.clear();
            this.II1I1I1Illll1lll1IIIlll1llI = null;
            this.IlIllll1I111lI1 = 0;
            this.lI1IlIlIIII = 0L;
            this.notify("Shift + Пробел — быстрое выключение функции");
            Settings var2 = BaritoneAPI.getSettings();
            this.II1Il11l111II11IIl(var2.allowBreak, Boolean.FALSE);
            this.II1Il11l111II11IIl(var2.allowPlace, Boolean.FALSE);
            this.II1Il11l111II11IIl(var2.allowParkour, Boolean.FALSE);
            this.II1Il11l111II11IIl(var2.avoidance, Boolean.TRUE);
            this.II1Il11l111II11IIl(var2.mobAvoidanceRadius, 10);
            this.II1Il11l111II11IIl(var2.mobAvoidanceCoefficient, 3.0);
            this.II1Il11l111II11IIl(var2.maxFallHeightNoWater, 256);
            this.II1Il11l111II11IIl(var2.blockFreeLook, Boolean.TRUE);
            this.II1Il11l111II11IIl(var2.randomLooking, 0.0);
            this.II1Il11l111II11IIl(var2.randomLooking113, 0.0);
            this.II1Il11l111II11IIl(var2.primaryTimeoutMS, Long.valueOf(300L));
            this.II1Il11l111II11IIl(var2.failureTimeoutMS, Long.valueOf(1200L));
            this.II1Il11l111II11IIl(var2.planAheadPrimaryTimeoutMS, Long.valueOf(1000L));
            this.II1Il11l111II11IIl(var2.planAheadFailureTimeoutMS, Long.valueOf(2000L));
            this.llI1l111111I1lll1IIl11lllIIl1(true);
         } else {
            this.setToggled(false);
         }
      }
   }

   @EventTarget
   public void l1lll11l1l(IIIII1111111I11l1l1I1l1I1lI1l var1) {
      if (this.lll1I1I1IlI11I1ll()) {
         this.IllIIII111Il1II = Float.NaN;
         Rotation var6 = GA.I1IIIII1IIlIIllIlI1I1l1l1lIII();
         GA.II1Il11l111II11IIl(new lllllIIII1l1111IllI(var6, () -> var6, this.I1I1l111lIllllIIl), 4, this);
      } else {
         Rotation var2 = this.lI1l11II1IIIIIIII1;
         boolean var3 = false;
         if (var2 == null && this.lllIll11l1I11Il1II11II1I11()) {
            Rotation var4 = this.lII1I11lI();
            if (var4 != null) {
               var2 = var4;
               var3 = true;
            }
         }

         if (var2 == null && this.l1llII1lIl) {
            var2 = new Rotation(this.IlIl1l11I1Il1lIlIIIIlIl1I1lI, 10.0F);
            var3 = true;
         }

         if (var2 == null) {
            Rotation var7 = I1ll1lllIII11l1.lllI1l1lIl11llI1ll1llIllllIl();
            if (var7 != null) {
               var2 = this.StoreManager(var7);
               var3 = true;
            }
         }

         this.IllIIII111Il1II = var3 && var2 != null ? var2.I1lIlI1lI11I1lIIII() : Float.NaN;
         if (var2 != null) {
            Rotation var8 = var2;
            I1lI1lll1ll11Il var5 = GB.II11111lllIlIII11ll();
            GA.II1Il11l111II11IIl(
               new lllllIIII1l1111IllI(var8, () -> this.MojangApi(GB.II1Il11l111II11IIl(var5, var8), var8), this.I1I1l111lIllllIIl), 4, this
            );
         }
      }
   }

   private float I11l11l1Il11l1() {
      return !Float.isNaN(this.IllIIII111Il1II) && this.lI1l11II1IIIIIIII1 == null
         ? Math.abs(MathHelper.wrapDegrees(this.IllIIII111Il1II - GA.I1IIIII1IIlIIllIlI1I1l1l1lIII().I1lIlI1lI11I1lIIII()))
         : 0.0F;
   }

   private boolean II1Il11l111II11IIl(WardenEntity var1) {
      return (GC.player.getX() - var1.getX()) * (var1.getX() - var1.lastX) + (GC.player.getZ() - var1.getZ()) * (var1.getZ() - var1.lastZ) > 0.01;
   }

   private void l1Il1I1I1I1I1l1l1llI111I(BlockPos var1) {
      this.I1111lIlll1lI11IIl("бросаю " + var1 + " на 30 сек");
      this.lIIIIl11lllI111.put(var1, GC.player.age + 600);
      this.IIIl11lll1III11lII1ll1I1 = null;
      this.Illl11I1llIII.reset();
   }

   private boolean lll1I1I1IlI11I1ll() {
      return this.IllI11Ill1lIIlI1111() != null;
   }

   private static int lIIl1IIllI1llll1llIlII(String var0) {
      Iterator var1 = IIl11IIll1Il1l1llIlll1l1I1I1(var0).iterator();
      return var1.hasNext() ? (Integer)var1.next() : -1;
   }

   @Override
   public List<Setting> getSettings() {
      if (__avt == 23070) {
         return org.zenith.II1Il11l111II11IIl.II1Il11l111II11IIl()
            ? List.of(
               this.anarchySettings,
               this.homeless,
               this.lootPriority,
               this.escapeLoot,
               this.anCooldown,
               this.useSpeed,
               this.debug
            )
            : List.of(
               this.anarchySettings,
               this.homeless,
               this.lootPriority,
               this.escapeLoot,
               this.anCooldown,
               this.useSpeed
            );
      } else {
         throw new IllegalStateException();
      }
   }

   private static boolean I1l1llll1llIlIl1II11II(PlayerEntity var0) {
      return Stream.of(EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET)
         .anyMatch(var1 -> II1IlllIIl11l.Ill11II1IlIl1lIIlI1IlIIl(var0.getEquippedStack(var1)));
   }

   private int IlIl1Il1l11l() {
      int var1 = -1;
      int var2 = Integer.MAX_VALUE;

      for (int var3 = 0; var3 < 36 && var2 > 0; var3++) {
         ItemStack var4 = GC.player.getInventory().getStack(var3);
         if (var4.contains(DataComponentTypes.FOOD) && !lIlIIIIl1lllI111llll.contains(var4.getItem()) && !var4.contains(DataComponentTypes.CUSTOM_NAME)) {
            int var5 = var4.isOf(Items.ENCHANTED_GOLDEN_APPLE)
               ? 3
               : (var4.isOf(Items.GOLDEN_APPLE) ? 2 : (ll1llI1111I1IlII1lIIIl.contains(var4.getItem()) ? 1 : 0));
            if (var5 < var2) {
               var2 = var5;
               var1 = var3;
            }
         }
      }

      return var1;
   }

   private int IIIl1l1l1lI11II(int var1) {
      List var2 = this.l1IlIII1IlI1I1ll1lII11llIlll();
      long var3 = System.currentTimeMillis();
      int var5 = -1;
      double var6 = 0.0;

      for (int var8 = 1; var8 < var2.size(); var8++) {
         int var9 = (Integer)var2.get(var8);
         if ((var9 != var1 || var2.size() <= 2) && this.lllIl1l1l1Il1III1lI1IllI1II.getOrDefault(var9, 0L) <= var3) {
            double var10 = AutoWardenManager.I1lIIII1III1lIlIl1l(var9, var3 + 3000L);
            if (var10 < 0.0) {
               var10 = 5.0;
            }

            if (!(var10 < 0.9)) {
               double var12 = Math.min(1.0, (var3 - this.I1I11IlI1I1I11I.getOrDefault(var9, 0L)) / 600000.0);
               double var14 = var10 + var12 * 0.5;
               if (var14 > var6) {
                  var6 = var14;
                  var5 = var9;
               }
            }
         }
      }

      return var5;
   }

   private int II1I1IIIII1l1I() {
      int var1 = 0;

      for (int var2 = 0; var2 < 36; var2++) {
         ItemStack var3 = GC.player.getInventory().getStack(var2);
         if (this.PlayerTickEndEvent(var3)) {
            var1 += var3.getCount();
         }
      }

      return var1;
   }

   private static long II1Il11l111II11IIl(BlockPos var0, long var1, long var3) {
      long var5 = AutoWardenManager.lIllI1llllIII1(var0);
      return var5 > var3 && var5 - var3 <= 3000L ? var5 : var3;
   }

   @EventTarget
   public void l1I1IlllIlI(Illl1IlIlI1Il11ll11 var1) {
      var1.setCancelled(true);
      long var2 = System.currentTimeMillis();
      if (var2 - this.lI1lIlIIIl11ll > 5000L) {
         this.lI1lIlIIIl11ll = var2;
         this.notify("Пока AutoWarden работает, клики в инвентаре заблокированы. Выключить — Shift + Пробел");
      }
   }

   private boolean ll1lIllll111I1lIIl1lIl() {
      float var1 = GA.I1IIIII1IIlIIllIlI1I1l1l1lIII().I1lIlI1lI11I1lIIII();
      double var2 = Math.toRadians(var1);
      Vec3d var4 = GC.player.getEntityPos().add(-Math.sin(var2) * 0.7, -0.5, Math.cos(var2) * 0.7);
      return this.ll1lI11I11l1Il1II(BlockPos.ofFloored(var4));
   }

   private boolean I1IIlll1lIlI11lll11l11lI1l(ItemStack var1) {
      Item var2 = var1.getItem();
      return var2 instanceof ShovelItem
         || var2 instanceof AxeItem
         || var2 instanceof BannerItem
         || var2 instanceof SmithingTemplateItem && !var1.isOf(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE)
         || var1.isOf(Items.BLAZE_ROD)
         || var1.isOf(Items.ENCHANTED_BOOK)
         || var1.isOf(Items.TRIDENT)
         || var1.isOf(Items.NAME_TAG)
         || var1.isOf(Items.SCULK)
         || var1.isOf(Items.SCULK_SENSOR)
         || var1.isOf(Items.ENDER_CHEST)
         || var1.isOf(Items.REINFORCED_DEEPSLATE)
         || var1.isOf(Items.PUFFERFISH)
         || var1.isOf(Items.HONEY_BOTTLE)
         || var1.isOf(Items.FERMENTED_SPIDER_EYE)
         || var1.isOf(Items.ANVIL)
         || var1.isOf(Items.COOKED_PORKCHOP);
   }

   private int lIll1Il1lll111l11l1I1llllI(Predicate<ItemStack> var1) {
      for (int var2 = 0; var2 < 36; var2++) {
         if (var1.test(GC.player.getInventory().getStack(var2))) {
            return var2;
         }
      }

      return -1;
   }

   private int l1I1I11llllIIlIIIIII11() {
      int var1 = -1;

      for (int var2 = 0; var2 < 36; var2++) {
         ItemStack var3 = GC.player.getInventory().getStack(var2);
         if (var3.isOf(Items.GOLDEN_CARROT)) {
            return var2;
         }

         if (var1 < 0 && var3.contains(DataComponentTypes.FOOD) && !var3.isOf(Items.CHORUS_FRUIT) && !var3.isOf(Items.PUFFERFISH)) {
            var1 = var2;
         }
      }

      return var1;
   }

   private boolean PlayerTickEvent(ItemStack var1) {
      if (var1.isEmpty()) {
         return false;
      } else if (this.lIIl1llIlI1I11Il1I1Illll(var1) && this.I11I1IllllIl11l11ll11I1()) {
         return true;
      } else {
         return var1.isOf(Items.GOLDEN_CARROT) && l1lII1IllIII.l1I1IIl111Il1l1l(Items.GOLDEN_CARROT) < 3
            ? true
            : this.ll1lI1l111lllllI1(var1) && this.I1lIIlII1Il1Illl11IIIIlI1();
      }
   }

   private boolean IlllIlllllllIIlI1lI11I11lIll() {
      return false;
   }

   private static double II1Il11l111II11IIl(lIlll11l11l1l11lll111I1IllI.l1I1IlllIlI var0) {
      return Math.max(7.1, Math.min(10.5, var0.II1I11l1I1111IIIlll11Il1l()));
   }

   private boolean IlllIlllllllIIlI1lI11I11lIll(Vec3d var1) {
      for (IIIIIIlIll1I1II1lIlI.l1I1IlllIlI var3 : this.l11l1IIl1II1I1I11IlIl.lIIlllI1lIlIlIIlII()) {
         if (var3.I1II1lI1I1IlI() <= 16.0 && var3.lI1l1llI11lI11Il1llI11I() < 80) {
            return true;
         }
      }

      return false;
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

   private boolean IllIlll1II11l1I1l(ItemStack var1) {
      return !var1.isEmpty() && !this.lIIl1llIlI1I11Il1I1Illll(var1) && !this.ll1lI1l111lllllI1(var1) && !var1.isOf(Items.GOLDEN_CARROT);
   }

   private AutoWarden() {
   }

   private int l1ll11lIl() {
      float var1 = GC.player.getHealth();
      return var1 >= 14.0F ? 5 : (var1 >= 8.0F ? 4 : 3);
   }

   private void lIl1IlllI1II11llllI1IIl1lIlI() {
      if (GC.player.hasStatusEffect(StatusEffects.INVISIBILITY) && !GC.player.isUsingItem()) {
         boolean var1 = !GC.player.getMainHandStack().isEmpty() && !GC.player.getMainHandStack().isOf(Items.GLASS_BOTTLE);
         if (var1) {
            for (int var2 = 0; var2 < 9; var2++) {
               if (GC.player.getInventory().getStack(var2).isEmpty()) {
                  GC.player.getInventory().setSelectedSlot(var2);
                  var1 = false;
                  break;
               }
            }
         }

         boolean var9 = !GC.player.getOffHandStack().isEmpty();
         long var3 = System.currentTimeMillis();
         if ((var1 || var9)
            && GC.currentScreen == null
            && this.lIllIllllII1llll == null
            && var3 >= this.l1III11l11IIlII1lIIIllIIIlII
            && I111Ill1lIllIIIl.IllI1l1l1(AutoWarden.class)) {
            int var5 = GC.player.getInventory().getSelectedSlot();
            this.l1III11l11IIlII1lIIIllIIIlII = var3 + 1000L;
            if (!var1 && GC.player.getOffHandStack().isOf(Items.GLASS_BOTTLE) && AutoWardenManager.lII1l111lIl1I11IIIl11lIlI()) {
               I111Ill1lIllIIIl.II1Il11l111II11IIl(AutoWarden.class, () -> {
                  if (GC.player.currentScreenHandler instanceof PlayerScreenHandler) {
                     l1lII1IllIII.II1Il11l111II11IIl(45, 1, SlotActionType.THROW, false);
                  }
               });
            } else {
               int var6 = -1;

               for (int var7 = 9; var7 < 36 && var6 < 0; var7++) {
                  if (GC.player.getInventory().getStack(var7).isEmpty()) {
                     var6 = var7;
                  }
               }

               for (int var10 = 0; var10 < 9 && var6 < 0 && !var1; var10++) {
                  if (var10 != var5 && GC.player.getInventory().getStack(var10).isEmpty()) {
                     var6 = 36 + var10;
                  }
               }

               if (var6 >= 0) {
                  int var11 = var6;
                  int var8 = var1 ? var5 : 40;
                  I111Ill1lIllIIIl.II1Il11l111II11IIl(AutoWarden.class, () -> {
                     if (GC.player.currentScreenHandler instanceof PlayerScreenHandler && GC.player.currentScreenHandler.getSlot(var11).getStack().isEmpty()) {
                        l1lII1IllIII.II1Il11l111II11IIl(var11, var8, SlotActionType.SWAP, false);
                     }
                  });
               }
            }
         }
      }
   }

   private Vec3d II1Il11l111II11IIl(BlockPos var1, Vec3d var2) {
      double var3 = GC.player.getBlockInteractionRange() - 0.15;
      if (var1.equals(this.II1I1l111Illll1III1I11lI1lI1)
         && this.lI1II11lIlI != null
         && var2.squaredDistanceTo(this.lI1II11lIlI) <= var3 * var3
         && this.II1Il11l111II11IIl(var2, Rotation.ItemFilter(this.lI1II11lIlI, var2), var1) != null) {
         return this.lI1II11lIlI;
      } else {
         List var5 = this.I1lIIII1III1lIlIl1l(var2, var1);
         if (var5.isEmpty()) {
            this.II1I1l111Illll1III1I11lI1lI1 = null;
            return null;
         } else {
            ThreadLocalRandom var6 = ThreadLocalRandom.current();
            Vec3d var7 = (Vec3d)var5.get(var6.nextInt(var5.size()));
            Vec3d var8 = Vec3d.ofCenter(var1);
            Vec3d var9 = var7.add(var8.subtract(var7).multiply(0.35)).add(var6.nextGaussian() * 0.04, var6.nextGaussian() * 0.04, var6.nextGaussian() * 0.04);
            this.II1I1l111Illll1III1I11lI1lI1 = var1;
            this.lI1II11lIlI = this.II1Il11l111II11IIl(var2, Rotation.ItemFilter(var9, var2), var1) != null ? var9 : var7;
            return this.lI1II11lIlI;
         }
      }
   }

   private long llIl1IIlIIIllllII1l1l1II1Ill() {
      long var1 = System.currentTimeMillis();
      long var3 = -1L;
      List var5 = this.l1IlIII1IlI1I1ll1lII11llIlll();

      for (int var6 = 1; var6 < var5.size(); var6++) {
         long var7 = AutoWardenManager.MojangApi((Integer)var5.get(var6), var1);
         if (var7 >= 0L && (var3 < 0L || var7 < var3)) {
            var3 = var7;
         }
      }

      return var3;
   }

   private double I1IlII1l1l1lll(BlockPos var1) {
      return this.l1IIl11lI(GC.player.getEntityPos(), var1);
   }

   private static int l1I1IlllIlI(List<Integer> var0, int var1) {
      for (int var2 = var1; var2 >= 0; var2--) {
         if ((Integer)var0.get(var2) >= 0) {
            return (Integer)var0.get(var2);
         }
      }

      return 2;
   }

   private void I11I11l1lI1Il1l1() {
      this.lI111I1I1IlIIIll.clear();
      this.I1111IlII1IIl = false;
      this.ll1IlIlIlll1l1lIIl1Illl1 = null;
      this.IIlll1lIII1lIl1IIIIIl11111 = null;
      this.l111l1I11111IlIlI1I = 0;
      this.II1II1II1l1lI11IIlllllIl1.clear();
      this.holdUntil = 0L;
      this.lI1lIlIII11lIl1l1lII11l1l = null;
      this.lIl11llI1IlI1l11II1IIlII = 0L;
      this.lll1l1IlI1lIlIl1I1lI = true;
   }

   private boolean IlI1Il1II11l() {
      Box var1 = GC.player.getBoundingBox().expand(0.05, 0.0, 0.05);
      return !GC.world.isSpaceEmpty(GC.player, var1);
   }

   private double l1IIl11lI(Vec3d var1, BlockPos var2) {
      double var3 = var2.getX() + 0.5 - var1.x;
      double var5 = var2.getZ() + 0.5 - var1.z;
      double var7 = var2.getY() - var1.y;
      double var9 = Math.hypot(var3, var5) * 1.25 + Math.abs(var7) * (var7 > 0.0 ? 2.0 : 1.2);
      double var11 = 4.5 * (GC.player.hasStatusEffect(StatusEffects.SPEED) ? 1.3 : 1.0);
      return var9 / var11;
   }

   private void l1111IlIlIII1ll1I(BlockPos var1) {
      if (var1 != null) {
         if (!this.l1llII1IIl1I1lIll1() || GC.player.isOnGround() || GC.player.isClimbing() || GC.player.isTouchingWater()) {
            long var2 = System.currentTimeMillis();
            if (!var1.equals(this.lIlII1I1ll1) || !this.lIIl11lIl11l1l1lI11I1111I11() && var2 - this.lI1lIIIlll1llIIl1IlIlI >= 1000L) {
               this.lIlII1I1ll1 = var1;
               this.lI1lIIIlll1llIIl1IlIlI = var2;
               this.l11IlII1I1II1IlIlI1lIllI1llI1 = null;
               this.l1llII1lIl = false;
               BaritoneAPI.getProvider().getPrimaryBaritone().getCustomGoalProcess().setGoalAndPath(new GoalNear(var1, 1));
            }
         }
      }
   }

   private void IllI1l1l1(HandledScreen<?> var1) {
      if (this.lI1I1l11lI11llI1IIIl11lIll1 > 0) {
         this.lI1I1l11lI11llI1IIIl11lIll1--;
      } else {
         ItemStack var2 = var1.getScreenHandler().getCursorStack();
         if (!var2.isEmpty()) {
            Predicate var6 = var1x -> var1x.isEmpty() || ItemStack.areItemsAndComponentsEqual(var1x, var2);
            if (this.PlayerTickEvent(var2)) {
               Slot var8 = this.II1Il11l111II11IIl(var1, true, var6);
               if (var8 != null) {
                  this.II1Il11l111II11IIl(var1, var8, 1, SlotActionType.PICKUP);
                  this.lI1I1l11lI11llI1IIIl11lIll1 = this.CloudSocial(4, 9);
               }
            } else {
               Slot var7 = this.II1Il11l111II11IIl(var1, false, var6);
               if (var7 == null) {
                  var7 = this.II1Il11l111II11IIl(var1, true, ItemStack::isEmpty);
               }

               this.II1Il11l111II11IIl(var1, var7, 0, SlotActionType.PICKUP);
               this.lI1I1l11lI11llI1IIIl11lIll1 = this.CloudSocial(5, 10);
            }
         } else {
            Slot var3 = this.II1Il11l111II11IIl(var1, false, this::PlayerTickEvent);
            this.II1I1I1Illll1lll1IIIlll1llI = var3 == null && this.IIIlllIl1ll1llIl1Ill1I() ? this.l1IllI11llllII1l1l1() : null;
            if (var3 != null) {
               int var4 = this.ll11l1I1l1II(var3.getStack());
               int var5 = var3.getStack().getCount();
               if (var4 > 0 && var5 > 0) {
                  this.II1Il11l111II11IIl(var1, var3, var5 > 1 && var5 > var4 * 2 ? 1 : 0, SlotActionType.PICKUP);
                  this.lI1I1l11lI11llI1IIIl11lIll1 = this.CloudSocial(5, 10);
               }
            }
         }
      }
   }

   private void llll1llIllIIllI1llll1I1I() {
      if (this.lllIIl1llIl1Ill) {
         GC.options.useKey.setPressed(false);
         this.lllIIl1llIl1Ill = false;
      }
   }

   private List<IlIl11llIl1l11l111IIlllllI.l1lll11l1l> Il1IIIllIIll111I1llIl11Il() {
      Vec3d var1 = GC.player.getEntityPos();
      ArrayList var2 = new ArrayList();

      for (IIIIIIlIll1I1II1lIlI.l1I1IlllIlI var4 : this.l11l1IIl1II1I1I11IlIl.lIIlllI1lIlIlIIlII()) {
         if (var4.I1II1lI1I1IlI() <= 20.0 || var4.I1II1lI1I1IlI() <= 32.0 && var4.lI1l1llI11lI11Il1llI11I() >= 40) {
            double var5 = var4.llIlll1l1I111Il11llI1I() ? Math.min(10.0, var4.llllllIllI1lIIlI1Il() / 1000.0 * 1.5) : 0.0;
            var2.add(new IlIl11llIl1l11l111IIlllllI.l1lll11l1l(var4.Ill1l1lI11Ill(), true, var4.lI1l1llI11lI11Il1llI11I() >= 80, var5, 0.0));
         }
      }

      boolean var12 = this.lIl11IllIIlI1lllIlIl1ll.II1l11Il1I1I(10000L);

      for (lIlll11l11l1l11lll111I1IllI.l1I1IlllIlI var15 : this.lIl11IllIIlI1lllIlIl1ll.l1l1I11l11lIlIlIl1I1ll()) {
         if (!(var15.IlIlIIIlIIII() > 64.0) && (!var15.llIlll1l1I111Il11llI1I() || !(var15.I11ll1IIll1l11() >= 8.0))) {
            boolean var6 = var15.l1IIllII1IlI1l111IIlllIlI1lI()
               || var12 && var15.lIllIIl1lIl1lI() == lIlll11l11l1l11lll111I1IllI.II1Il11l111II11IIl.De && var15.I11ll1IIll1l11() < 10.0;
            if (var15.I11ll1IIll1l11() < 0.5) {
               Vec3d var7 = var6
                  ? new Vec3d(var15.ll1I1I1Il1l111l1I11Ill11I11l1(), var15.ll1II11l1lI1llI(), var15.l11I1l1l11l111IIl1())
                  : new Vec3d(var15.I1IIIlll11l1llIl1ll(1.5), var15.ll1II11l1lI1llI(), var15.lI1ll11IlIl1II1lIlll1I(1.5));
               var2.add(new IlIl11llIl1l11l111IIlllllI.l1lll11l1l(var7, false, var6, 0.0, II1Il11l111II11IIl(var15)));
            } else {
               var2.add(
                  new IlIl11llIl1l11l111IIlllllI.l1lll11l1l(
                     new Vec3d(var15.I1IIIlll11l1llIl1ll(0.0), var15.ll1II11l1lI1llI(), var15.lI1ll11IlIl1II1lIlll1I(0.0)),
                     false,
                     var6,
                     Math.min(15.0, var15.I1I1lI1Illl1I1Il(0.0)),
                     II1Il11l111II11IIl(var15)
                  )
               );
            }
         }
      }

      if (var12
         && this.lIl11IllIIlI1lllIlIl1ll.IIIII1IlIlI1I1lllIIl1() != null
         && this.lIl11IllIIlI1lllIlIl1ll.IIIII1IlIlI1I1lllIIl1().distanceTo(var1) <= 40.0) {
         var2.add(new IlIl11llIl1l11l111IIlllllI.l1lll11l1l(this.lIl11IllIIlI1lllIlIl1ll.IIIII1IlIlI1I1lllIIl1(), false, true));
      }

      long var14 = System.currentTimeMillis();

      for (AutoWarden.l1lll11l1l var17 : this.IlI111ll11III11I11lI.values()) {
         long var8 = var14 - var17.at();
         if (var17.I1lII1I1Illl11Il1Il11lI1ll11ll() && var8 >= 500L && !(var17.Ill1l1lI11Ill().distanceTo(var1) > 64.0)) {
            double var10 = Math.min(15.0, var8 / 1000.0 * 1.5);
            var2.add(new IlIl11llIl1l11l111IIlllllI.l1lll11l1l(var17.Ill1l1lI11Ill(), true, false, var10, 0.0));
         }
      }

      return var2;
   }

   private Slot II1Il11l111II11IIl(HandledScreen<?> var1, boolean var2, Predicate<ItemStack> var3) {
      for (Slot var5 : var1.getScreenHandler().slots) {
         if (var5.inventory == GC.player.getInventory() == var2 && var3.test(var5.getStack())) {
            return var5;
         }
      }

      return null;
   }

   @EventTarget
   public void onRender2D(Render2DEvent var1) {
      CustomDrawContext var2 = var1.l1llII1IIlIlIIlI1();
      if (var2 != null && GC.player != null) {
         List var3 = this.lIIIIIIll();
         boolean var4 = false;
         boolean var5 = false;

         for (AutoWarden.lIIl11l111lIIl1ll var7 : var3) {
            if (var7.ll1I1IllIII111l1lllIIll() == 1) {
               var4 = true;
               if (this.IlllIIlI1lIIll11II.add(var7.text())) {
                  this.notify("⚠ " + var7.text());
               }
            } else if (var7.ll1I1IllIII111l1lllIIll() == 3) {
               var5 = true;
            }
         }

         this.IlllIIlI1lIIll11II.removeIf(var1x -> var3.stream().noneMatch(var1xx -> var1xx.text().equals(var1x)));
         if (var4 || var5 || System.currentTimeMillis() <= this.I1ll1lII1IlllIIl) {
            ZenithStyle var21 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
            Font var22 = Fonts.NEW_MEDIUM.getFont(7.0F);
            Font var8 = Fonts.NEW_MEDIUM.getFont(6.0F);
            float var9 = 240.0F;
            float var10 = var9 - 26.0F;
            ArrayList var11 = new ArrayList();
            ArrayList var12 = new ArrayList();

            for (AutoWarden.lIIl11l111lIIl1ll var14 : var3) {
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
               var4 ? "AutoWarden — чего не хватает" : (var5 ? "AutoWarden — совет" : "AutoWarden — всё готово"),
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

   private void l1lll1ll1II11IIIIIl1IIlII() {
      this.IIIl1Ill1lIllll = 0;
      this.lIIIIl11lllI111.clear();
      if (GC.player.age % 200 == 0 && this.IIIlllIl1ll1llIl1Ill1I() && !this.lll1llIIIl() && this.lll1I1I1IlI11I1ll()) {
         GC.player.closeHandledScreen();
      }

      if (this.IIlIll1I11llIII11lII11l1111Ill()) {
         this.II1Il11l111II11IIl(this.IIIlllIl1ll1llIl1Ill1I() || this.lll1llIIIl(), false, AutoWarden.l1IIl11lI.l1lIl1IlIl1ll11ll1lI1II1I);
      }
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

   private boolean lIIll1IIl1IIII1111l11Illl1l1ll() {
      if (this.ll1I1l1ll111111lllI1lI()) {
         return true;
      } else {
         StatusEffectInstance var1 = GC.player.getStatusEffect(StatusEffects.INVISIBILITY);
         if ((var1 == null || var1.getDuration() < 2400) && this.lIIIlI1III1(this::lIIl1llIlI1I11Il1I1Illll)) {
            this.I1111lIlll1lI11IIl("на спавне пью невидимость");
            return true;
         } else if (this.useSpeed.isEnabled()
            && GC.player.getStatusEffect(StatusEffects.SPEED) == null
            && this.lIIIlI1III1(this::ll1lI1l111lllllI1)) {
            this.I1111lIlll1lI11IIl("на спавне пью скорость");
            return true;
         } else {
            return false;
         }
      }
   }

   private String lIIl11l111lIIl1ll(RegistryEntry<SoundEvent> var1) {
      return var1 != null && !var1.getKey().isEmpty() ? ((RegistryKey)var1.getKey().get()).getValue().getPath() : null;
   }

   private BlockPos l11l1Illl1IlllI1lIlIl111() {
      BlockPos var1 = GC.player.getBlockPos();
      Mutable var2 = new Mutable();
      BlockPos var3 = null;
      double var4 = Double.MAX_VALUE;

      for (int var6 = -16; var6 <= 16; var6++) {
         for (int var7 = -6; var7 <= 6; var7++) {
            for (int var8 = -16; var8 <= 16; var8++) {
               var2.set(var1.getX() + var6, var1.getY() + var7, var1.getZ() + var8);
               if (GC.world.getBlockState(var2).isOf(Blocks.CHEST) && this.I1Il11lI11lIIll1l(var2) && GC.world.getBlockState(var2.up()).isAir()) {
                  double var9 = GC.player.squaredDistanceTo(Vec3d.ofCenter(var2));
                  if (var9 < var4) {
                     var4 = var9;
                     var3 = var2.toImmutable();
                  }
               }
            }
         }
      }

      return var3;
   }

   private void l11lIlllIII1Il1Il() {
      this.notify(
         "состояние "
            + this.llIlIl1lIl1l1
            + " | анархия "
            + AutoWardenManager.lIl111I1llll1IlIlllIlI1I()
            + ", нужна "
            + this.lIl111I1llll1IlIlllIlI1I()
            + " (список: "
            + this.l1IlIII1IlI1I1ll1lII11llIlll().size()
            + ") | в зоне фермы "
            + AutoWardenManager.lII1l111lIl1I11IIIl11lIlI()
            + " | сундуков "
            + AutoWardenManager.ll1IlIlIlII11lIIIl11II1Il111().size()
            + " (в памяти "
            + AutoWardenManager.I11I1l1111I111_R1().size()
            + ") | варден "
            + this.IlI1IllIllI1Il11l11I1Il11Il1()
            + " | пвп "
            + AutoWardenManager.lIl111lllIlIl()
            + " ("
            + AutoWardenManager.llIlllIl1lIlllI1llI1ll1IlI()
            + ") | зелий инвиза "
            + this.I11l1IlII1lIIl1lI1IlII111()
            + ", эффект "
            + this.lIllIIlllIllIIIll()
            + " сек, морковь "
            + l1lII1IllIII.l1I1IIl111Il1l1l(Items.GOLDEN_CARROT)
            + " | слотов "
            + this.Il1IIl1l1llIl()
            + "/"
            + this.II11I11l1IIll1llI1IllI1I1()
            + ", голод "
            + GC.player.getHungerManager().getFoodLevel()
      );
      this.notify(
         "застрял "
            + this.IIlI11Il11l()
            + " | двигаюсь "
            + this.Ill1IlI1IlIll1l11I1lIllI1lI()
            + " | в блоке "
            + this.IlI1Il1II11l()
            + " | лут "
            + this.l111lI1IIIlIlllIl1l1IlI()
            + " | цель "
            + (this.IIIl11lll1III11lII1ll1I1 == null ? "нет" : this.IIIl11lll1III11lII1ll1I1)
            + " | "
            + this.III1lIIIl11()
            + " | приёмник в руке "
            + (this.IIIl1llll1lIIlI1lIlII1l1lI1III(true) == null ? "нет" : "есть")
            + " | ближайший приёмник "
            + (this.l11l1Illl1IlllI1lIlIl111() == null ? "нет" : "есть")
      );
      int var1 = AutoWardenManager.lIl111I1llll1IlIlllIlI1I();
      this.notify(this.l11l1IIl1II1I1I11IlIl.lllIl1Ill1lll1llllIlII() + " | присед " + GC.player.isSneaking());
      this.notify(this.lIl11IllIIlI1lllIlIl1ll.lI1IlI11I1llIl11II1llI());
      this.notify(
         this.lIl11IllIIlI1lllIlIl1ll.lllIl1Ill1lll1llllIlII()
            + " | ценных "
            + this.ll1II11lII11IIlII1l1I1II11()
            + "/"
            + this.II11I11l1IIll1llI1IllI1I1()
            + String.format(" (запас %range, ~%.1f за сундук)", this.IllI11I(), this.Ill1Ill11lI1l1l111III)
      );
      this.notify(
         AutoWardenManager.I1I1IIllIllIl111ll1ll()
            + " | угроз "
            + this.I11l11Illll.size()
            + " | улов здесь "
            + String.format("%.1f", Math.max(0.0, AutoWardenManager.I1lIIII1III1lIlIl1l(var1, System.currentTimeMillis())))
            + " | дальше → "
            + this.IIIl1l1l1lI11II(var1)
      );
   }

   private BlockPos lIllllII11IIIll11I(BlockPos var1) {
      BlockPos var2 = this.lIIl11l111lIIl1ll(var1, 1);
      return var2 != null ? var2 : this.lIIl11l111lIIl1ll(var1, 3);
   }

   private boolean ll1lI11I11l1Il1II(BlockPos var1) {
      return GC.world.getBlockState(var1).getCollisionShape(GC.world, var1).isEmpty();
   }

   private boolean lIIl1llIlI1I11Il1I1Illll(ItemStack var1) {
      return this.II1Il11l111II11IIl(var1, StatusEffects.INVISIBILITY);
   }

   private void lI1llIl1lllIl111Il11l(int var1) {
      long var2 = System.currentTimeMillis();
      if (var1 != this.II111l1I11lIl1ll1l1 || var2 >= this.IIIlI111l1l) {
         GC.player.networkHandler.sendChatCommand("an" + var1);
         this.II111l1I11lIl1ll1l1 = var1;
         this.IIIlI111l1l = var2 + 2000L;
      }
   }

   private int Il1IIl1l1llIl() {
      int var1 = 0;

      for (int var2 = 0; var2 < 36; var2++) {
         if (!GC.player.getInventory().getStack(var2).isEmpty()) {
            var1++;
         }
      }

      return var1;
   }

   private void l1I1IlllIlI(HandledScreen<?> var1) {
      if (this.lI1I1l11lI11llI1IIIl11lIll1 > 0) {
         this.lI1I1l11lI11llI1IIIl11lIll1--;
      } else {
         int var2 = this.II1I1IIIII1l1I();
         if (var2 != this.llI111l1l1Il) {
            this.lI11IlIl1IlI1I1ll1I1Ill = 0;
            this.llI111l1l1Il = var2;
         } else if (++this.lI11IlIl1IlI1I1ll1I1Ill > 80) {
            this.lI11IlIl1IlI1I1ll1I1Ill = 0;
            this.llI111l1l1Il = -1;
            this.I1l1l1I111II1l11I1l1llI1 = System.currentTimeMillis() + 120000L;
            this.notify("Приёмник полон, выгрузка пропущена на 2 минуты");
            this.ll1IIII11lIllI11l11IIllIIllI();
            this.llIlIl1lIl1l1 = AutoWarden.l1IIl11lI.I1IlI1lIllI1lI11llIll;
            return;
         }

         Slot var3 = this.II1Il11l111II11IIl(var1, true, this::PlayerTickEndEvent);
         if (var3 != null) {
            this.II1Il11l111II11IIl(var1, var3, 0, SlotActionType.QUICK_MOVE);
            this.lI1I1l11lI11llI1IIIl11lIll1 = this.CloudSocial(3, 9);
         }
      }
   }

   private void I11lIIIIIlI1IllI1() {
      HandledScreen var1 = this.IllI11Ill1lIIlI1111();
      if (var1 != null) {
         if (this.lIllIllllII1llll != null) {
            AutoWardenManager.IllIII11lll1lIl11I(this.lIllIllllII1llll);
            this.lIllIllllII1llll = null;
            this.Il11I11111I1ll1llI11III1I = 0;
            this.ll1l111111l1IIl11Il11lI1I1l11 = this.ll1II11lII11IIlII1l1I1II11();
         }

         this.II1Il11l111II11IIl(var1);
      } else {
         long var2 = System.currentTimeMillis();
         if (this.lIllIllllII1llll != null) {
            if (var2 - this.l1I1ll11llII1l1111111Ill1l1ll < 1500L) {
               return;
            }

            if (++this.Il11I11111I1ll1llI11III1I >= 3) {
               this.l1Il1I1I1I1I1l1l1llI111I(this.lIllIllllII1llll);
               this.Il11I11111I1ll1llI11III1I = 0;
            }

            this.lIllIllllII1llll = null;
         }

         if (var2 >= this.holdUntil) {
            if (!this.PostRenderTickEvent(var2)) {
               BlockPos var4 = this.lIIIIII1IIl();
               if (var4 == null) {
                  if (!AutoWardenManager.I1lI1lII1l1111lII111l()) {
                     this.I1111lIlll1lI11IIl("жду прогрузку голограмм");
                  } else {
                     if (this.Illl1IlIlI1Il11ll11(var2)) {
                        if (this.IIIl1IllIlIIIIl1I1lIIlIIIIIl1I == 0L) {
                           this.IIIl1IllIlIIIIl1I1lIIlIIIIIl1I = var2;
                           this.I1111lIlll1lI11IIl("все сундуки у игроков — пережидаю подальше от них и от сундуков");
                        }

                        if (var2 - this.IIIl1IllIlIIIIl1I1lIIlIIIIIl1I < 25000L) {
                           this.Il1ll11111I = 0;
                           this.IlI11II1l1Ill1lllIl1(true);
                           return;
                        }
                     }

                     if (++this.Il1ll11111I >= 10) {
                        this.Il1ll11111I = 0;
                        this.MojangApi("лутать нечего: всё рядом на откате или под угрозой", 0L);
                     } else {
                        this.I1111lIlll1lI11IIl("цели нет: подходящих сундуков не нашлось");
                     }
                  }
               } else {
                  this.Il1ll11111I = 0;
                  this.IIIl1IllIlIIIIl1I1lIIlIIIIIl1I = 0L;
                  double var5 = GC.player.getEyePos().squaredDistanceTo(Vec3d.ofCenter(var4));
                  if (var5 > 20.0) {
                     BlockPos var11 = this.ll1lI11I11l1Il1II(var4.up()) ? var4.up() : this.lIllllII11IIIll11I(var4);
                     BlockPos var8 = var11 == null ? var4.up() : var11;
                     this.I1111lIlll1lI11IIl("иду к " + var4 + " (" + AutoWardenManager.l111IlI1IIIl11I1II1l1l(var4) + ", точка " + var8 + ")");
                     this.l1111IlIlIII1ll1I(var8);
                  } else {
                     long var7 = AutoWardenManager.lIllI1llllIII1(var4);
                     if (var7 > 0L && var7 > var2 - 1500L && var7 - var2 <= 3000L) {
                        this.I1111lIlll1lI11IIl("жду обновления " + var4 + ": " + Math.max(0L, var7 - var2) / 1000L + " сек");
                     } else {
                        boolean var9 = this.MojangApi(GC.player.getEyePos(), var4) != null;
                        if (var9 && this.Ill1IlI1IlIll1l11I1lIllI1lI()) {
                           this.Ill11lllIIlI1111I();
                        }

                        if (!var9) {
                           BlockPos var10 = this.lIllllII11IIIll11I(var4);
                           if (var10 != null) {
                              this.I1111lIlll1lI11IIl("не вижу " + var4 + ", перехожу на " + var10);
                              this.l1111IlIlIII1ll1I(var10);
                           } else {
                              this.I1111lIlll1lI11IIl("не вижу " + var4 + " и встать негде — бросаю");
                              this.l1Il1I1I1I1I1l1l1llI111I(var4);
                           }
                        } else {
                           if (this.l1IIl11lI(var4, 1)) {
                              AutoWardenManager.lIll1l111l1l11II11I1II11II1(var4);
                              this.lIllIllllII1llll = var4;
                              this.l1I1ll11llII1l1111111Ill1l1ll = var2;
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private int ll11l1I1l1II(ItemStack var1) {
      if (this.lIIl1llIlI1I11Il1I1Illll(var1)) {
         return this.I11I1IllllIl11l11ll11I1() ? 1 : 0;
      } else if (var1.isOf(Items.GOLDEN_CARROT)) {
         return Math.max(0, 3 - l1lII1IllIII.l1I1IIl111Il1l1l(Items.GOLDEN_CARROT));
      } else {
         return this.ll1lI1l111lllllI1(var1) && this.I1lIIlII1Il1Illl11IIIIlI1() ? 1 : 0;
      }
   }

   private boolean II1ll11lIl1l1I1ll1lllI1l(ItemStack var1) {
      return this.lootPriority.lIl11IlII1Ill111llIll("module.autoWarden.lootPriority.low")
         ? false
         : this.I1IIlll1lIlI11lll11l11lI1l(var1)
            || this.lootPriority.lIl11IlII1Ill111llIll("module.autoWarden.lootPriority.high") && this.l1I1lII1llI1Il1I11lII1lll(var1);
   }

   private int I1llIIIll1Il1l1lIlII1lIIl(ItemStack var1) {
      int var2 = 0;

      for (int var3 = 0; var3 < 36; var3++) {
         ItemStack var4 = GC.player.getInventory().getStack(var3);
         if (!var4.isEmpty() && ItemStack.areItemsAndComponentsEqual(var4, var1)) {
            var2 += var4.getCount();
         }
      }

      return var2;
   }

   private boolean I1lIIlII1Il1Illl11IIIIlI1() {
      return this.useSpeed.isEnabled()
         && this.lIll1Il1lll111l11l1I1llllI(this::ll1lI1l111lllllI1) < 0
         && this.l1IIl11lI(StatusEffects.SPEED) < 2400;
   }

   private void l1I1III1lI() {
      long var1 = System.currentTimeMillis();
      this.IlIl1lI1IIIl1 = var1 + 300L;
      this.Ill11lllIIlI1111I();
      this.Il1Ill1IIlll11 = null;
      this.l1llII1lIl = false;
      if (GC.currentScreen != null) {
         if (this.lll1I1I1IlI11I1ll()) {
            GC.player.closeHandledScreen();
         } else {
            GC.setScreen(null);
         }
      } else if (I111Ill1lIllIIIl.IllI1l1l1(AutoWarden.class) && var1 >= this.l11IIIl1IIllIl1l1l1II1l1) {
         int var3 = -1;
         int var4 = 0;

         for (int var5 = 0; var5 < 36; var5++) {
            if (this.IllIlll1II11l1I1l(GC.player.getInventory().getStack(var5))) {
               if (var3 < 0) {
                  var3 = var5;
               }

               var4++;
            }
         }

         if (var3 < 0) {
            this.I1111lIlll1lI11IIl("лут выкинут, иду на фарм");
            this.l111IlIIl11Illl = 0;
            this.I1I11lll111IIIll1II11l11I111l = -1;
            this.llIlIl1lIl1l1 = AutoWarden.l1IIl11lI.l1lIl1IlIl1ll11ll1lI1II1I;
         } else {
            this.l111IlIIl11Illl = this.I1I11lll111IIIll1II11l11I111l >= 0 && var4 >= this.I1I11lll111IIIll1II11l11I111l ? this.l111IlIIl11Illl + 1 : 0;
            this.I1I11lll111IIIll1II11l11I111l = var4;
            if (this.l111IlIIl11Illl >= 6) {
               this.I1111lIlll1lI11IIl(
                  "не выкидывается " + GC.player.getInventory().getStack(var3).getName().getString() + " (слот " + var3 + ", стаков " + var4 + ")"
               );
               this.l11IIIl1IIllIl1l1l1II1l1 = var1 + 1500L;
               this.l111IlIIl11Illl = 0;
            }

            int var7 = var3;
            int var6 = var3 < 9 ? 36 + var3 : var3;
            I111Ill1lIllIIIl.II1Il11l111II11IIl(AutoWarden.class, () -> {
               if (GC.player.currentScreenHandler instanceof PlayerScreenHandler && this.IllIlll1II11l1I1l(GC.player.getInventory().getStack(var7))) {
                  l1lII1IllIII.II1Il11l111II11IIl(var6, 1, SlotActionType.THROW, false);
               }
            });
            this.l11IIIl1IIllIl1l1l1II1l1 = Math.max(this.l11IIIl1IIllIl1l1l1II1l1, var1 + 180L + ThreadLocalRandom.current().nextInt(320));
         }
      }
   }

   private boolean lll1llIIIl() {
      HandledScreen var1 = this.IllI11Ill1lIIlI1111();
      return var1 != null && !var1.getScreenHandler().getCursorStack().isEmpty();
   }

   private boolean I1Il11lI11lIIll1l(BlockPos var1) {
      if (GC.world.getBlockState(var1.down()).isOf(Blocks.HOPPER)) {
         return true;
      }

      BlockState var2 = GC.world.getBlockState(var1);
      if (var2.contains(Properties.CHEST_TYPE) && var2.get(Properties.CHEST_TYPE) != ChestType.SINGLE) {
         for (Direction var4 : Type.HORIZONTAL) {
            BlockPos var5 = var1.offset(var4);
            BlockState var6 = GC.world.getBlockState(var5);
            if (var6.isOf(Blocks.CHEST)
               && var6.get(Properties.CHEST_TYPE) != ChestType.SINGLE
               && var6.get(Properties.CHEST_TYPE) != var2.get(Properties.CHEST_TYPE)
               && var6.get(Properties.HORIZONTAL_FACING) == var2.get(Properties.HORIZONTAL_FACING)
               && GC.world.getBlockState(var5.down()).isOf(Blocks.HOPPER)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private List<AutoWarden.lIIl11l111lIIl1ll> lIIIIIIll() {
      ArrayList var1 = new ArrayList();
      int var2 = lIIl1IIllI1llll1llIlII(II1Il11l111II11IIl(this.homeAnarchy));
      List var3 = IIl11IIll1Il1l1llIlll1l1I1I1(II1Il11l111II11IIl(this.wardenAnarchies));
      if (var3.isEmpty()) {
         var1.add(
            new AutoWarden.lIIl11l111lIIl1ll(
               "Где фармить? Впиши номера анархий с городом Вардена: настройки → «Анархии» → «Анархии Вардена», через запятую (например 303, 304)", 1
            )
         );
      } else {
         var1.add(new AutoWarden.lIIl11l111lIIl1ll("Фармим на анархиях: " + var3.stream().map(String::valueOf).collect(Collectors.joining(", ")), 0));
         boolean var4 = this.lI1IlIlIIII != 0L && System.currentTimeMillis() - this.lI1IlIlIIII > 20000L;
         if (var4 && var3.size() < 9) {
            var1.add(
               new AutoWarden.lIIl11l111lIIl1ll(
                  "Бот простаивает дома: на всех анархиях фарма откат. Добавь ещё анархий с городом Вардена в «Анархии Вардена» (до 9) — пока на одной откат, он лутает другую",
                  1
               )
            );
         } else if (var3.size() < 3) {
            var1.add(
               new AutoWarden.lIIl11l111lIIl1ll(
                  "Совет: впиши 3–5 анархий фарма, а не "
                     + var3.size()
                     + ". Сундуки обновляются ~10 минут — пока на одной откат, бот лутает другую, и почти не ждёт",
                  2
               )
            );
         }
      }

      if (var2 <= 0) {
         var1.add(new AutoWarden.lIIl11l111lIIl1ll("Нет анархии дома: впиши её номер в «Анархии» → «Анархия дома» — туда бот носит лут", 1));
      } else if (var3.contains(var2)) {
         var1.add(new AutoWarden.lIIl11l111lIIl1ll("Дом (" + var2 + ") стоит и в списке фарма — дом должен быть отдельной анархией, без города Вардена", 1));
      } else {
         var1.add(new AutoWarden.lIIl11l111lIIl1ll("Дом — анархия " + var2, 0));
      }

      long var7 = this.ll1lIlllIIII1l1ll1lII111 - System.currentTimeMillis();
      if (var7 > 0L && this.IlIIlllII1I11IIlIlI >= 0) {
         var1.add(
            new AutoWarden.lIIl11l111lIIl1ll(
               "Пауза после смерти на анархии "
                  + this.IlIIlllII1I11IIlIlI
                  + ": ещё "
                  + (var7 / 1000L + 1L)
                  + " сек. Чтобы не ждать — добавь ещё анархию с городом Вардена: .warden add <номер>",
               3
            )
         );
      }

      if (this.IlIllll1I111lI1 >= 3) {
         var1.add(
            new AutoWarden.lIIl11l111lIIl1ll(
               "На анархии "
                  + AutoWardenManager.lIl111I1llll1IlIlllIlI1I()
                  + " /home не ведёт в город Вардена — встань в городе (или у входа) и пропиши /sethome. Так на каждой анархии фарма",
               1
            )
         );
      }

      if (this.homeless.isEnabled()) {
         var1.add(new AutoWarden.lIIl11l111lIIl1ll("Режим «Бездомный»: база не нужна — дома лут просто выкидывается там, где стоишь", 2));
         return var1;
      }

      String var6 = this.useSpeed.isEnabled() ? ", зелья скорости" : "";
      if (this.I111IlIllIl1I1l1111l1IlI == null) {
         var1.add(new AutoWarden.lIIl11l111lIIl1ll("Приёмник дома проверю, когда бот туда придёт: сундук, под ним воронка", 2));
      } else if (!this.I111IlIllIl1I1l1111l1IlI) {
         var1.add(
            new AutoWarden.lIIl11l111lIIl1ll(
               "Дома рядом нет приёмника. Поставь сундук, под него воронку (воронку — в сундук-хранилище), над сундуком пусто. Сюда бот складывает лут. Стой рядом, когда уходишь с дома: /an вернёт туда же",
               1
            )
         );
      } else {
         var1.add(new AutoWarden.lIIl11l111lIIl1ll("Приёмник на месте — лут пойдёт в него", 0));
      }

      if (this.IlIlIlllIl == null) {
         var1.add(new AutoWarden.lIIl11l111lIIl1ll("Сундук с расходниками проверю дома: обычный сундук без воронки", 2));
      } else if (!this.IlIlIlllIl) {
         var1.add(
            new AutoWarden.lIIl11l111lIIl1ll(
               "Дома рядом нет сундука с расходниками. Поставь обычный сундук (без воронки, сверху пусто) в 4 блоках от приёмника и положи туда зелья невидимости, золотую морковь"
                  + var6,
               1
            )
         );
      } else {
         var1.add(new AutoWarden.lIIl11l111lIIl1ll("Сундук с расходниками на месте", 0));
      }

      if (this.II1I1I1Illll1lll1IIIlll1llI != null && !this.II1I1I1Illll1lll1IIIlll1llI.isEmpty()) {
         var1.add(new AutoWarden.lIIl11l111lIIl1ll("В сундуке с расходниками нет " + this.II1I1I1Illll1lll1IIIlll1llI + " — доложи, бот ждёт дома", 1));
      } else {
         var1.add(
            new AutoWarden.lIIl11l111lIIl1ll(
               "С собой: невидимость "
                  + this.I11l1IlII1lIIl1lI1IlII111()
                  + ", золотая морковь "
                  + l1lII1IllIII.l1I1IIl111Il1l1l(Items.GOLDEN_CARROT)
                  + (
                     this.useSpeed.isEnabled()
                        ? ", скорость " + (this.lIll1Il1lll111l11l1I1llllI(this::ll1lI1l111lllllI1) >= 0 ? "есть" : "нет")
                        : ""
                  ),
               2
            )
         );
      }

      return var1;
   }

   private boolean l1IIII1l11ll1lIIll() {
      return GC.player.hasStatusEffect(StatusEffects.INVISIBILITY) && !this.l1l1II1lI1lI11Il11lII1llI1Ill();
   }

   private boolean I1Il1llI1II1lIllII1IIIIIIl1() {
      boolean var1 = this.IlI1IllIllI1Il11l11I1Il11Il1();
      int var2 = this.ll1II11lII11IIlII1l1I1II11();
      int var3 = this.II11I11l1IIll1llI1IllI1I1();
      int var4 = this.IllI11I();
      boolean var5 = AutoWardenManager.lIl111lllIlIl();
      int var6 = GC.player.getHungerManager().getFoodLevel();
      if (GC.player.age > 100) {
         if (var1 && !this.bold() && System.currentTimeMillis() - this.I1lIIIIIlI1lll >= 10000L) {
            this.II1Il11l111II11IIl("варден агрится", 60000L, false);
            return true;
         }

         if (var6 < 8 && this.IlIl1Il1l11l() < 0 && !this.homeless.isEnabled()) {
            this.MojangApi("голод " + var6 + ", а еды нет", 0L);
            return true;
         }
      }

      if (var2 < var3 && this.II111l11IlIlII111Il() > 1) {
         if (var2 > 0 && var2 >= var3 - var4) {
            if (!var5) {
               this.II1Il11l111II11IIl("почти набрал (" + var2 + " из " + var3 + ") — ещё сундук не стоит 30 с боя", 0L, false);
               return true;
            }

            if (AutoWardenManager.llIlllIl1lIlllI1llI1ll1IlI() < 22) {
               this.II1Il11l111II11IIl("почти набрал (" + var2 + " из " + var3 + "), бой кончается — домой", 0L, false);
               return true;
            }
         }

         return false;
      } else {
         this.II1Il11l111II11IIl("набрал " + var2 + " из " + var3, 0L, false);
         return true;
      }
   }

   private BlockPos lIl1I1Il1lII1I11l1IIll1lIIlI() {
      long var1 = System.currentTimeMillis();
      this.l1IlIlIlIl.clear();
      this.lI111I1I1IlIIIll.clear();
      this.I1111IlII1IIl = false;
      int var3 = 0;
      IIl1Ill1lIII1I11lIl1l1IIIl.l1lll11l1l var4 = this.IlI1I1l1III11llIII11l1l1l11();
      List var5 = this.lIl11IllIIlI1lllIlIl1ll.l1l1I11l11lIlIlIl1I1ll();
      this.II1II1II1l1lI11IIlllllIl1.values().removeIf(var2 -> var2 < var1);
      ArrayList var6 = new ArrayList();

      for (BlockPos var8 : this.l1I1IlIII1I1lI11IIII()) {
         if (this.l1I1IlllIlI(var8, var1) == null) {
            IIl1Ill1lIII1I11lIl1l1IIIl.l1I1IlllIlI var9 = this.II1Il11l111II11IIl(var8, var1, var4, var5, null);
            this.lI111I1I1IlIIIll.put(var8, var9);
            if (!var9.IlII11lI11IIII11I111II1lI()) {
               if (var9.l1l1lIIII111Il1II1Il1ll() && var9.value() >= 0.125) {
                  this.I1111IlII1IIl = true;
                  var3++;
               }
            } else {
               var6.add(var9);
            }
         }
      }

      var6.sort((var1x, var2) -> Double.compare(this.II1Il11l111II11IIl(var2), this.II1Il11l111II11IIl(var1x)));
      BlockPos var37 = null;
      double var38 = 0.0;
      int var10 = Math.min(12, var6.size());

      for (int var11 = 0; var11 < var10; var11++) {
         IIl1Ill1lIII1I11lIl1l1IIIl.l1I1IlllIlI var12 = (IIl1Ill1lIII1I11lIl1l1IIIl.l1I1IlllIlI)var6.get(var11);
         double var13 = this.II1Il11l111II11IIl(var12);
         Vec3d var15 = Vec3d.ofCenter(var12.pos());
         double var16 = var12.l11I1II1l11lI1I1() + var12.lllllllI1Il111II1Ill1I1II();

         for (int var18 = 0; var18 < var10; var18++) {
            IIl1Ill1lIII1I11lIl1l1IIIl.l1I1IlllIlI var19 = (IIl1Ill1lIII1I11lIl1l1IIIl.l1I1IlllIlI)var6.get(var18);
            Vec3d var20 = Vec3d.ofCenter(var19.pos());
            if (var18 != var11 && !(var15.distanceTo(var20) > 35.0)) {
               double var21 = this.l1IIl11lI(var15, var19.pos());
               long var23 = II1Il11l111II11IIl(var19.pos(), var1, var1 + (long)((var16 + var21) * 1000.0));
               double var25 = (var23 - var1) / 1000.0;
               double var27 = AutoWardenManager.lIll1Il1lll111l11l1I1llllI(var19.pos(), var23)
                  * IIl1Ill1lIII1I11lIl1l1IIIl.IllI1l1l1(var5, var20, var25);
               if (!(var27 <= 0.0)) {
                  IIl1Ill1lIII1I11lIl1l1IIIl.II1Il11l111II11IIl var29 = IIl1Ill1lIII1I11lIl1l1IIIl.II1Il11l111II11IIl(
                     List.of(var15, var20), var16, var15.distanceTo(var20) / Math.max(0.1, var21), var5, var4.ll111IIl111II1ll()
                  );
                  IIl1Ill1lIII1I11lIl1l1IIIl.II1Il11l111II11IIl var30 = IIl1Ill1lIII1I11lIl1l1IIIl.II1Il11l111II11IIl(
                     var20, var25, var25 + 3.0, var5, var4.ll111IIl111II1ll()
                  );
                  if (!(var29.Il1IIlIII1l() <= 0.0) && !(var30.Il1IIlIII1l() <= 3.0)) {
                     double var31 = var12.IllI111lI11I1l11Il11I1()
                        + (var29.Il1l111ll1() + var4.I1Il1l1I111Il() * var30.Il1l111ll1()) * var4.lI1Il1lI1l1lIlIIIIl1l();
                     double var33 = IIl1Ill1lIII1I11lIl1l1IIIl.lllI1l1lllIl1l1(var31);
                     double var35 = (var12.value() * (1.0 - var12.I1I1IIIIl1I1I1lI1I()) + var27 * (1.0 - var33) - var33 * var4.IIlIllIllIll1IIl1l1l())
                        / (var25 + 3.0);
                     var13 = Math.max(var13, var35);
                  }
               }
            }
         }

         this.l1IlIlIlIl.put(var12.pos(), var13);
         if (var13 > var38) {
            var38 = var13;
            var37 = var12.pos();
         }
      }

      if (var37 != null) {
         StringBuilder var39 = new StringBuilder();
         int var40 = 0;

         for (int var41 = 0; var40 < var6.size() && var41 < 2; var40++) {
            if (!((IIl1Ill1lIII1I11lIl1l1IIIl.l1I1IlllIlI)var6.get(var40)).pos().equals(var37)) {
               var39.append(var41++ == 0 ? " | ещё: " : "; ")
                  .append(((IIl1Ill1lIII1I11lIl1l1IIIl.l1I1IlllIlI)var6.get(var40)).pos().toShortString())
                  .append(String.format(Locale.ROOT, " U=%.2f", ((IIl1Ill1lIII1I11lIl1l1IIIl.l1I1IlllIlI)var6.get(var40)).I1lllllI1IlII1II()));
            }
         }

         this.I1II1Il1I1ll11Il1I1llI11(
            "pick:" + var37,
            "цель "
               + var37.toShortString()
               + " "
               + IIl1Ill1lIII1I11lIl1l1IIIl.l1I1IlllIlI(this.lI111I1I1IlIIIll.get(var37))
               + var39
               + (var3 > 0 ? " | мешают люди: " + var3 : "")
         );
      } else if (var3 > 0) {
         this.I1II1Il1I1ll11Il1I1llI11("pick:none", "годных сундуков нет: " + var3 + " — у людей или по дороге мимо них");
      }

      return var37;
   }

   private Vec3d MojangApi(Vec3d var1, BlockPos var2) {
      double var3 = GC.player.getBlockInteractionRange() - 0.15;
      double var5 = var3 * var3;
      Vec3d var7 = Vec3d.ofCenter(var2);
      Vec3d var8 = null;
      double var9 = Double.MAX_VALUE;

      for (double var11 = -0.4; var11 <= 0.41; var11 += 0.4) {
         for (double var13 = -0.4; var13 <= 0.41; var13 += 0.4) {
            for (double var15 = -0.4; var15 <= 0.41; var15 += 0.4) {
               Vec3d var17 = var7.add(var11, var13, var15);
               double var18 = var1.squaredDistanceTo(var17);
               if (!(var18 >= var9)
                  && !(var18 > var5)
                  && this.II1Il11l111II11IIl(var1, Rotation.ItemFilter(var17, var1), var2) != null) {
                  var9 = var18;
                  var8 = var17;
               }
            }
         }
      }

      return var8;
   }

   private double II1Il11l111II11IIl(IIl1Ill1lIII1I11lIl1l1IIIl.l1I1IlllIlI var1) {
      return var1.I1lllllI1IlII1II() * (this.II1II1II1l1lI11IIlllllIl1.containsKey(var1.pos()) ? 0.5 : 1.0);
   }

   private <ratioSetting> void II1Il11l111II11IIl(Setting<ratioSetting> var1, ratioSetting var2) {
      if (!this.l1III1llllI.containsKey(var1)) {
         this.l1III1llllI.put(var1, var1.value);
      }

      var1.value = var2;
   }

   private void lIIl1l1I1Il1l1l1IllIIllI1II() {
      if (AutoWardenManager.lII1l111lIl1I11IIIl11lIlI()
         && GC.player.age % 20 == 0
         && !this.Ill1IlI1IlIll1l11I1lIllI1lI()
         && !this.lIIl11lIl11l1l1lI11I1111I11()
         && !this.ll1I1l1ll111111lllI1lI()
         && this.I1lIll1II111I11I111I11ll11I.isEmpty()
         && GC.player.currentScreenHandler instanceof PlayerScreenHandler) {
         for (int var1 = 0; var1 < 36; var1++) {
            if (this.I1I11llII1ll11lII1ll1IllIl111(GC.player.getInventory().getStack(var1))) {
               GC.interactionManager.clickSlot(GC.player.playerScreenHandler.syncId, var1 < 9 ? var1 + 36 : var1, 1, SlotActionType.THROW, GC.player);
               return;
            }
         }
      }
   }

   private double IIIIIl1I1l1Il1ll11() {
      double var1 = 7.1;
      StatusEffectInstance var3 = GC.player.getStatusEffect(StatusEffects.SPEED);
      if (var3 != null) {
         var1 *= 1.0 + 0.18 * (var3.getAmplifier() + 1);
      }

      StatusEffectInstance var4 = GC.player.getStatusEffect(StatusEffects.SLOWNESS);
      if (var4 != null) {
         var1 *= Math.max(0.2, 1.0 - 0.15 * (var4.getAmplifier() + 1));
      }

      return var1;
   }

   private List<Vec3d> I1lIIII1III1lIlIl1l(Vec3d var1, BlockPos var2) {
      double var3 = GC.player.getBlockInteractionRange() - 0.15;
      double var5 = var3 * var3;
      Vec3d var7 = Vec3d.ofCenter(var2);
      ArrayList var8 = new ArrayList();

      for (double var9 = -0.4; var9 <= 0.41; var9 += 0.4) {
         for (double var11 = -0.4; var11 <= 0.41; var11 += 0.4) {
            for (double var13 = -0.4; var13 <= 0.41; var13 += 0.4) {
               Vec3d var15 = var7.add(var9, var11, var13);
               if (var1.squaredDistanceTo(var15) <= var5
                  && this.II1Il11l111II11IIl(var1, Rotation.ItemFilter(var15, var1), var2) != null) {
                  var8.add(var15);
               }
            }
         }
      }

      return var8;
   }

   private void ll1I1I1Il1l111l1I11Ill11I11l1(int var1) {
      if (var1 >= 0 && var1 < 36) {
         ItemStack var2 = GC.player.getInventory().getStack(var1);
         if (var2.contains(DataComponentTypes.FOOD) || var2.isOf(Items.POTION)) {
            if (this.l1IlII1I1l11IlIlllllI11l <= 0 && !this.lll1I1I1IlI11I1ll() && this.l1lIl11II1lII1l1I == null && this.I1lIll1II111I11I111I11ll11I.isEmpty()
               )
             {
               this.l1lIl11II1lII1l1I = new AutoWarden.I1lIIII1III1lIlIl1l(var1, GC.player.getInventory().getSelectedSlot());
            }
         }
      }
   }

   private void I1l1lllIlI1l1III() {
      if (!this.l1lIllIIllI()) {
         this.lII1I1IllI1I111l1l1IlI = 0;
      } else if (++this.lII1I1IllI1I111l1l1IlI >= 8) {
         this.lII1I1IllI1I111l1l1IlI = 0;
         this.I1111lIlll1lI11IIl("путь завис, строю заново: " + this.II11I1Il11Il111l11I1II11I());
         this.Ill11lllIIlI1111I();
      }
   }

   private int I1IlII1l1l1lll(int var1, int var2) {
      return 0;
   }

   private boolean lI1II1ll1IIlI1l1lIl1(BlockPos var1) {
      BlockState var2 = GC.world.getBlockState(var1);
      if (var2.isOf(Blocks.TRAPPED_CHEST)) {
         this.Ill1Il11lllI1I.add(var1);
         return true;
      } else if (var2.isOf(Blocks.CHEST)) {
         this.Ill1Il11lllI1I.remove(var1);
         return false;
      } else {
         return this.Ill1Il11lllI1I.contains(var1);
      }
   }

   private lIlll11l11l1l11lll111I1IllI.l1I1IlllIlI l11llII1I() {
      lIlll11l11l1l11lll111I1IllI.l1I1IlllIlI var1 = null;
      double var2 = Double.MAX_VALUE;

      for (lIlll11l11l1l11lll111I1IllI.l1I1IlllIlI var5 : this.lIl11IllIIlI1lllIlIl1ll.l1l1I11l11lIlIlIl1I1ll()) {
         if (var5.lIllIIl1lIl1lI() == lIlll11l11l1l11lll111I1IllI.II1Il11l111II11IIl.De && !var5.llIlll1l1I111Il11llI1I() && !(var5.I11ll1IIll1l11() >= 30.0)) {
            double var6 = var5.IlIlIIIlIIII() - var5.I1I1lI1Illl1I1Il(0.0);
            if (var6 < var2) {
               var2 = var6;
               var1 = var5;
            }
         }
      }

      return var1;
   }

   private void IllIIlIlllIIIIl1lIIl(BlockPos var1) {
      this.IIIl11lll1III11lII1ll1I1 = var1;
      this.ll1IlIlIlll1l1lIIl1Illl1 = var1 == null ? null : this.lI111I1I1IlIIIll.get(var1);
      this.IIlll1lIII1lIl1IIIIIl11111 = this.ll1IlIlIlll1l1lIIl1Illl1;
      this.l111l1I11111IlIlI1I = 0;
      this.l1l1l1lI1I1llIl1lllll11III11 = GC.player.age;
   }

   private boolean PostRenderTickEvent(long var1) {
      if (GC.player.age % 20 == 0) {
         this.l1IlIlII11l1.values().removeIf(var2 -> var2 < var1);
      }

      ItemEntity var3 = this.Ill1I111I1l1(var1);
      if (var3 == null) {
         this.IlI1I1III1 = -1;
         return false;
      }

      if (var3.getId() != this.IlI1I1III1) {
         this.IlI1I1III1 = var3.getId();
         this.llIlIIIIllII1l1ll = var1;
         this.I1II1Il1I1ll11Il1I1llI11(
            "drop:" + this.IlI1I1III1,
            "подбираю с земли "
               + var3.getStack().getName().getString()
               + " x"
               + var3.getStack().getCount()
               + ": "
               + IIl1Ill1lIII1I11lIl1l1IIIl.l1I1IlllIlI(this.lI1lIlIII11lIl1l1lII11l1l)
         );
      } else if (var1 - this.llIlIIIIllII1l1ll > 8000L) {
         this.I1111lIlll1lI11IIl("не подобрал " + var3.getStack().getName().getString() + " — бросаю");
         this.l1IlIlII11l1.put(this.IlI1I1III1, var1 + 60000L);
         this.IlI1I1III1 = -1;
         return false;
      }

      this.l1111IlIlIII1ll1I(BlockPos.ofFloored(var3.getEntityPos()));
      return true;
   }

   private int II11I11l1IIll1llI1IllI1I1() {
      return Math.max(1, Math.min(33, this.ll1111II11lIlIlI1l1ll1l11II1((int)this.escapeLoot.IlIIl1IIl1IlI1IIl1Il1())));
   }

   private boolean l1l1II1lI1lI11Il11lII1llI1Ill() {
      return GC.player.hasStatusEffect(StatusEffects.GLOWING);
   }

   private IIl1Ill1lIII1I11lIl1l1IIIl.l1I1IlllIlI II1Il11l111II11IIl(
      BlockPos var1, long var2, IIl1Ill1lIII1I11lIl1l1IIIl.l1lll11l1l var4, List<lIlll11l11l1l11lll111I1IllI.l1I1IlllIlI> var5, List<Vec3d> var6
   ) {
      Vec3d var7 = Vec3d.ofCenter(var1);
      List var8 = var6 != null ? var6 : List.of(GC.player.getEntityPos(), var7);
      double var9 = var6 != null ? IIl1Ill1lIII1I11lIl1l1IIIl.llI1l111111I1lll1IIl11lllIIl1(var6) / var4.I11IlllI11Ill11I1IlII11() : this.I1IlII1l1l1lll(var1);
      long var11 = II1Il11l111II11IIl(var1, var2, var2 + (long)(var9 * 1000.0));
      double var13 = (var11 - var2) / 1000.0;
      double var15 = AutoWardenManager.lIll1Il1lll111l11l1I1llllI(var1, var11);
      return IIl1Ill1lIII1I11lIl1l1IIIl.II1Il11l111II11IIl(var1, -1, var15, var9, var13, 3.0, var8, var7, var5, var4);
   }

   private boolean IIIll1l11I() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return org.zenith.II1Il11l111II11IIl.II1Il11l111II11IIl() && this.debug.isEnabled();
      }
   }

   private void Il11lI1ll1111IIl1llIIlllI1() {
      for (Entry var2 : this.l1III1llllI.entrySet()) {
         ((Setting)var2.getKey()).value = var2.getValue();
      }

      this.l1III1llllI.clear();
   }

   private void IlI11I1ll1lI1I11IlI1Il1() {
      StatusEffectInstance var1 = GC.player.getStatusEffect(StatusEffects.INVISIBILITY);
      boolean var2 = this.l1IIII1l11ll1lIIll() && var1 != null && var1.getDuration() >= 400;
      boolean var3 = !this.homeless.isEnabled();
      boolean var4 = var2 || !var3;
      if (var3 && !var2 && var1 == null && this.I11l1IlII1lIIl1lI1IlII111() < 1 && GC.player.age % 5 == 0 && !AutoWardenManager.lIl111lllIlIl()) {
         this.MojangApi("невидимости нет и зелий в инвентаре нет", 0L);
      } else if (!AutoWardenManager.lII1l111lIl1I11IIIl11lIlI()) {
         if (!this.lIIll1IIl1IIII1111l11Illl1l1ll()) {
            if (AutoWardenManager.lIl111I1llll1IlIlllIlI1I() == this.IlIIlllII1I11IIlIlI
               && System.currentTimeMillis() < this.ll1lIlllIIII1l1ll1lII111) {
               this.I1111lIlll1lI11IIl("пауза после смерти: ещё " + (this.ll1lIlllIIII1l1ll1lII111 - System.currentTimeMillis()) / 1000L + " сек");
            } else {
               if (System.currentTimeMillis() >= this.I1I11I11111lII1I) {
                  GC.player.networkHandler.sendChatCommand("home");
                  this.I1I11I11111lII1I = System.currentTimeMillis() + 4000L;
                  this.IlIllll1I111lI1++;
               }
            }
         }
      } else if (this.llll11ll1Ill1llIIlI1III1I()) {
         this.lIlll1llI1l11I1ll11llIll111I();
      } else {
         long var5 = System.currentTimeMillis();
         if (this.l1l1llIIIlII11ll()) {
            if (this.lll1l1IlI1lIlIl1I1lI) {
               this.I1111lIlll1lI11IIl("за мной бегут — убегаю туда, где нет игроков | " + this.lIl11IllIIlI1lllIlIl1ll.lI1IlI11I1llIl11II1llI());
            }

            this.lIl11llI1IlI1l11II1IIlII = var5;
            this.lll1l1IlI1lIlIl1I1lI = false;
            this.lIlll1llI1l11I1ll11llIll111I();
         } else if (var5 - this.lIl11llI1IlI1l11II1IIlII < 3000L) {
            this.lIlll1llI1l11I1ll11llIll111I();
         } else {
            if (!this.lll1l1IlI1lIlIl1I1lI) {
               this.lll1l1IlI1lIlIl1I1lI = true;
               if (this.I1IlI1lIIlll1l1lI11111lIlI()) {
                  return;
               }
            }

            boolean var7 = this.lll1ll1l();
            if (!var2 && !this.l1l1II1lI1lI11Il11lII1llI1Ill() && this.I11l1IlII1lIIl1lI1IlII111() > 0) {
               if (var7) {
                  this.lIIIlI1III1(this::lIIl1llIlI1I11Il1I1Illll);
                  return;
               }

               if (var3) {
                  this.I1111lIlll1lI11IIl("невидимость кончается, а рядом варден — отхожу, чтобы выпить");
                  this.lIlll1llI1l11I1ll11llIll111I();
                  return;
               }
            }

            if (var4) {
               if (!var7
                  || !this.useSpeed.isEnabled()
                  || GC.player.getStatusEffect(StatusEffects.SPEED) != null
                  || !this.lIIIlI1III1(this::ll1lI1l111lllllI1)) {
                  this.I11lIIIIIlI1IllI1();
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

   private HandledScreen<?> IllI11Ill1lIIlI1111() {
      return GC.currentScreen instanceof HandledScreen var1
            && !(GC.currentScreen instanceof InventoryScreen)
            && !(GC.player.currentScreenHandler instanceof PlayerScreenHandler)
         ? var1
         : null;
   }

   private ItemEntity Ill1I111I1l1(long var1) {
      this.lI1lIlIII11lIl1l1lII11l1l = null;
      if (this.II111l11IlIlII111Il() > 1 && AutoWardenManager.lII1l111lIl1I11IIIl11lIlI()) {
         Vec3d var3 = GC.player.getEntityPos();
         IIl1Ill1lIII1I11lIl1l1IIIl.l1lll11l1l var4 = this.IlI1I1l1III11llIII11l1l1l11();
         List var5 = this.lIl11IllIIlI1lllIlIl1ll.l1l1I11l11lIlIlIl1I1ll();
         ItemEntity var6 = null;
         IIl1Ill1lIII1I11lIl1l1IIIl.l1I1IlllIlI var7 = null;

         for (Entity var9 : GC.world.getEntities()) {
            if (var9 instanceof ItemEntity var10 && var10.isAlive()) {
               ItemStack var11 = var10.getStack();
               if (!var11.isEmpty()
                  && !this.II1ll11lIl1l1I1ll1lllI1l(var11)
                  && !this.I1I11llII1ll11lII1ll1IllIl111(var11)
                  && this.l1IlIlII11l1.getOrDefault(var10.getId(), 0L) <= var1) {
                  Vec3d var12 = var10.getEntityPos();
                  if (!(var3.squaredDistanceTo(var12) > 256.0) && !(Math.abs(var12.y - var3.y) > 6.0) && !this.IllI1l1l1(var12, 0.0)) {
                     BlockPos var13 = BlockPos.ofFloored(var12);
                     double var14 = this.I1IlII1l1l1lll(var13);
                     IIl1Ill1lIII1I11lIl1l1IIIl.l1I1IlllIlI var16 = IIl1Ill1lIII1I11lIl1l1IIIl.II1Il11l111II11IIl(
                        var13, var10.getId(), IlllIl1IIII(var11), var14, var14, 0.3, List.of(var3, var12), var12, var5, var4
                     );
                     if (var16.IlII11lI11IIII11I111II1lI() && (var7 == null || var16.I1lllllI1IlII1II() > var7.I1lllllI1IlII1II())) {
                        var7 = var16;
                        var6 = var10;
                     }
                  }
               }
            }
         }

         if (var7 == null) {
            return null;
         }

         double var17 = this.IIlll1lIII1lIl1IIIIIl11111 != null ? this.IIlll1lIII1lIl1IIIIIl11111.I1lllllI1IlII1II() : 0.0;
         if (this.IIIl11lll1III11lII1ll1I1 != null && var7.l1I1I1lI1lII1llIll1() > 3.0 && var7.I1lllllI1IlII1II() < 0.8 * var17) {
            return null;
         }

         this.lI1lIlIII11lIl1l1lII11l1l = var7;
         return var6;
      } else {
         return null;
      }
   }

   private boolean lIllll1l1II1Il1Il(BlockPos var1) {
      return this.ll1lI11I11l1Il1II(var1) && this.ll1lI11I11l1Il1II(var1.up()) && !this.ll1lI11I11l1Il1II(var1.down());
   }

   private int lIllIIlllIllIIIll() {
      StatusEffectInstance var1 = GC.player.getStatusEffect(StatusEffects.INVISIBILITY);
      return var1 == null ? 0 : var1.getDuration() / 20;
   }

   private boolean IIIlll111l111(PlayerInputEvent var1) {
      BlockPos var2 = this.Il1lII1I1l1ll1IlIllllll1Il1ll1();
      if (var2 == null) {
         this.Il1Ill1IIlll11 = null;
         return false;
      }

      Vec3d var3 = GC.player.getEntityPos();
      double var4 = var2.getX() + 0.5 - var3.x;
      double var6 = var2.getZ() + 0.5 - var3.z;
      double var8 = Math.sqrt(var4 * var4 + var6 * var6);
      if (var8 > 1.0E-4) {
         var4 /= var8;
         var6 /= var8;
      }

      double var10 = Math.toRadians(GA.I1IIIII1IIlIIllIlI1I1l1l1lIII().I1lIlI1lI11I1lIIII());
      double var12 = -var4 * Math.sin(var10) + var6 * Math.cos(var10);
      double var14 = var4 * Math.cos(var10) + var6 * Math.sin(var10);
      var1.l1I1IlllIlI(var12 > 0.38 ? 1.0F : (var12 < -0.38 ? -1.0F : 0.0F), var14 > 0.38 ? 1.0F : (var14 < -0.38 ? -1.0F : 0.0F));
      var1.lIIl11l111lIIl1ll(false);
      int var16 = GC.player.getBlockPos().getY();
      boolean var17 = var2.getY() > var16;
      boolean var18 = var2.getY() < var16;
      boolean var19 = var12 > 0.3;
      if (var18 && GC.player.isOnGround() && var8 < 2.0 && !this.II1Il11l111II11IIl(var2, var4, var6)) {
         var19 = false;
         if (Math.hypot(GC.player.getVelocity().x, GC.player.getVelocity().z) > 0.15) {
            var1.l1I1IlllIlI(0.0F, 0.0F);
         }
      }

      var1.l1lll11l1l(var19);
      boolean var20 = var19
         && var12 > 0.9
         && !var18
         && !var17
         && var8 >= 4.0
         && !GC.player.hasStatusEffect(StatusEffects.SPEED)
         && !this.IlllIlllllllIIlI1lI11I11lIll(var3)
         && this.l11IllI1I11(var4, var6);
      var1.l1IIl11lI(GC.player.isOnGround() && (var17 || GC.player.horizontalCollision || var20));
      this.I11ll1111lIl11I(this.Il1Ill1IIlll11.get(this.lllI1I11lll11ll11Il1));
      return true;
   }

   private List<BlockPos> IlIIllllllIlII1IIllIlIIllIl() {
      Vec3d var1 = GC.player.getEntityPos();
      ArrayList var2 = new ArrayList();

      for (IIIIIIlIll1I1II1lIlI.l1I1IlllIlI var4 : this.l11l1IIl1II1I1I11IlIl.lIIlllI1lIlIlIIlII()) {
         if (var4.I1II1lI1I1IlI() <= 20.0 || var4.I1II1lI1I1IlI() <= 32.0 && var4.lI1l1llI11lI11Il1llI11I() >= 40) {
            var2.add(BlockPos.ofFloored(var4.Ill1l1lI11Ill()));
         }
      }

      long var8 = System.currentTimeMillis();

      for (AutoWarden.l1lll11l1l var6 : this.IlI111ll11III11I11lI.values()) {
         if (var6.I1lII1I1Illl11Il1Il11lI1ll11ll() && var8 - var6.at() >= 500L && var6.Ill1l1lI11Ill().distanceTo(var1) <= 64.0) {
            var2.add(BlockPos.ofFloored(var6.Ill1l1lI11Ill()));
         }
      }

      boolean var9 = this.lIl11IllIIlI1lllIlIl1ll.II1l11Il1I1I(10000L);

      for (lIlll11l11l1l11lll111I1IllI.l1I1IlllIlI var7 : this.lIl11IllIIlI1lllIlIl1ll.l1l1I11l11lIlIlIl1I1ll()) {
         if (var7.IlIlIIIlIIII() <= 48.0 && (!var7.llIlll1l1I111Il11llI1I() || var7.I11ll1IIll1l11() < 8.0)) {
            var2.add(BlockPos.ofFloored(var7.I1IIIlll11l1llIl1ll(0.0), var7.ll1II11l1lI1llI(), var7.lI1ll11IlIl1II1lIlll1I(0.0)));
         }
      }

      if (var9 && this.lIl11IllIIlI1lllIlIl1ll.IIIII1IlIlI1I1lllIIl1() != null) {
         var2.add(BlockPos.ofFloored(this.lIl11IllIIlI1lllIlIl1ll.IIIII1IlIlI1I1lllIIl1()));
      }

      if (this.IlIll1111I1l11lI1llII != null && Vec3d.ofCenter(this.IlIll1111I1l11lI1llII).distanceTo(var1) <= 40.0) {
         var2.add(this.IlIll1111I1l11lI1llII);
      }

      return var2;
   }

   private long II1l1l1l11111ll1ll1l() {
      return (long)(Math.max(10.0F, this.anCooldown.IlIIl1IIl1IlI1IIl1Il1()) * 1000.0);
   }

   private void I1111Il11l111lIIlII1lI1() {
      if (this.IIlIll1I11llIII11lII11l1111Ill()) {
         this.llIlIl1lIl1l1 = AutoWarden.l1IIl11lI.IlIIll1lIl1IlI1l1III;
      } else if (this.lll1I1I1IlI11I1ll()) {
         this.ll1IIII11lIllI11l11IIllIIllI();
      } else if (!AutoWardenManager.lIl111lllIlIl()) {
         if (!this.llll11ll1Ill1llIIlI1III1I()) {
            this.Ill11lllIIlI1111I();
         }

         int var1 = AutoWardenManager.lIl111I1llll1IlIlllIlI1I();
         if (var1 >= 0) {
            this.I1I11IlI1I1I11I.put(var1, System.currentTimeMillis());
         }

         int var2 = this.IIIl1l1l1lI11II(var1);
         if (var2 >= 0 && var2 != var1 && this.ll1II11lII11IIlII1l1I1II11() <= 0 && !this.IIIlllIl1ll1llIl1Ill1I()) {
            this.I1111lIlll1lI11IIl("перехожу сразу на " + var2);
            this.IlI11llll1l1II11I1I1l = this.l1IlIII1IlI1I1ll1lII11llIlll().indexOf(var2);
            this.lI1llIl1lllIl111Il11l(var2);
            this.Il1ll11111I = 0;
            this.llIlIl1lIl1l1 = AutoWarden.l1IIl11lI.l1lIl1IlIl1ll11ll1lI1II1I;
         } else {
            if (this.lIl111I1llll1IlIlllIlI1I() >= 0) {
               this.lI1llIl1lllIl111Il11l(this.lIl111I1llll1IlIlllIlI1I());
            }

            this.llIlIl1lIl1l1 = AutoWarden.l1IIl11lI.IlIIll1lIl1IlI1l1III;
         }
      } else if (this.llI11llllI1ll11ll1
         && !this.l1l1II1lI1lI11Il11lII1llI1Ill()
         && (this.l1IIII1l11ll1lIIll() || this.homeless.isEnabled())
         && GC.player.age % 10 == 0
         && this.ll1II11lII11IIlII1l1I1II11() == 0
         && this.lIl1I1Il1lII1I11l1IIll1lIIlI() != null) {
         this.I1111lIlll1lI11IIl("пока жду конец боя, нашлась цель — возвращаюсь к сундукам");
         this.Ill11lllIIlI1111I();
         this.Il1ll11111I = 0;
         this.llIlIl1lIl1l1 = AutoWarden.l1IIl11lI.l1lIl1IlIl1ll11ll1lI1II1I;
      } else {
         this.lIlll1llI1l11I1ll11llIll111I();
      }
   }

   private String l1IllI11llllII1l1l1() {
      ArrayList var1 = new ArrayList();
      if (this.I11I1IllllIl11l11ll11I1()) {
         var1.add("зелий невидимости");
      }

      if (l1lII1IllIII.l1I1IIl111Il1l1l(Items.GOLDEN_CARROT) < 3) {
         var1.add("золотой моркови (нужно 3+)");
      }

      if (this.I1lIIlII1Il1Illl11IIIIlI1()) {
         var1.add("зелий скорости");
      }

      return String.join(", ", var1);
   }

   private List<BlockPos> l1I1IlIII1I1lI11IIII() {
      ArrayList var1 = new ArrayList<>(AutoWardenManager.ll1IlIlIlII11lIIIl11II1Il111());

      for (BlockPos var3 : AutoWardenManager.I11I1l1111I111_R1()) {
         if (!var1.contains(var3) && GC.player.squaredDistanceTo(Vec3d.ofCenter(var3)) <= 3600.0) {
            var1.add(var3);
         }
      }

      return var1;
   }

   private boolean ll1I1l1ll111111lllI1lI() {
      return this.l1lIl11II1lII1l1I != null;
   }

   private void notify(String var1) {
      I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Auto Warden: " + var1);
   }

   private boolean I11I1IllllIl11l11ll11I1() {
      return this.I11l1IlII1lIIl1lI1IlII111() < 1 && this.l1IIl11lI(StatusEffects.INVISIBILITY) < 2400;
   }

   private void MovementPacketEvent(long var1) {
      BlockPos var3 = this.IIIl11lll1III11lII1ll1I1;
      String var4 = this.l1I1IlllIlI(var3, var1);
      if (var4 != null) {
         this.I1111lIlll1lI11IIl("бросаю цель " + var3 + ": " + var4);
         this.IllIIlIlllIIIIl1lIIl(null);
      } else {
         List var5 = this.l1lIIl1IlI1IIII1llIII1l1lI(var3);
         IIl1Ill1lIII1I11lIl1l1IIIl.l1I1IlllIlI var6 = this.II1Il11l111II11IIl(
            var3, var1, this.IlI1I1l1III11llIII11l1l1l11(), this.lIl11IllIIlI1lllIlIl1ll.l1l1I11l11lIlIlIl1I1ll(), var5
         );
         this.IIlll1lIII1lIl1IIIIIl11111 = var6;
         if (var6.IlII11lI11IIII11I111II1lI()) {
            this.l111l1I11111IlIlI1I = 0;
         } else if (var6.I11lII1lI1lllI11lI1l11IIIlI1I() != null || ++this.l111l1I11111IlIlI1I >= 2) {
            this.I1II1Il1I1ll11Il1I1llI11(
               "drop:" + var3,
               "к "
                  + var3.toShortString()
                  + (var6.I11lII1lI1lllI11lI1l11IIIlI1I() != null ? " стало опасно" : " идти не стоит риска")
                  + ": "
                  + IIl1Ill1lIII1I11lIl1l1IIIl.l1I1IlllIlI(var6)
                  + (var5 != null ? " (по пути Baritone)" : " (по прямой)")
            );
            this.II1II1II1l1lI11IIlllllIl1.put(var3, var1 + 8000L);
            if (var6.I11lII1lI1lllI11lI1l11IIIlI1I() != null
               && var6.llI11IlII1IlllI1IIlIIl1IIllll().Il1IIlIII1l() <= 0.0
               && this.l1IIII1l11ll1lIIll()
               && !this.l1l1llIIIlII11ll()) {
               this.holdUntil = var1 + 1000L;
               this.I1111lIlll1lI11IIl("пропускаю " + var6.llI11IlII1IlllI1IIlIIl1IIllll().ll1ll1l1Ill1l() + " — стою секунду");
            }

            this.Ill11lllIIlI1111I();
            this.IllIIlIlllIIIIl1lIIl(null);
         }
      }
   }

   private boolean IllI1l1l1(Vec3d var1, double var2) {
      for (AutoWarden.II1Il11l111II11IIl var5 : this.I11l11Illll.values()) {
         double var6 = var5.lIllI11ll1() + var2;
         if (var5.Ill1l1lI11Ill().squaredDistanceTo(var1) < var6 * var6) {
            return true;
         }
      }

      return false;
   }

   private void l11IIIIIl11l1llIlIIIIII() {
      if (!this.lll1I1I1IlI11I1ll()
         && !this.Ill1IlI1IlIll1l11I1lIllI1lI()
         && !this.lIIl11lIl11l1l1lI11I1111I11()
         && !this.lllIll11l1I11Il1II11II1I11()
         && !this.ll1I1l1ll111111lllI1lI()
         && this.I1lIll1II111I11I111I11ll11I.isEmpty()
         && !this.I1Il11IlI(3.0)) {
         int var1 = this.lIll1Il1lll111l11l1I1llllI(this::lIIl1llIlI1I11Il1I1Illll);
         if (var1 > 8 && !this.lIIl1llIlI1I11Il1I1Illll(GC.player.getInventory().getStack(0))) {
            this.Ill111IlI11l(var1, 0, 1);
         } else {
            int var2 = this.l1I1I11llllIIlIIIIII11();
            if (var2 > 8 && !GC.player.getInventory().getStack(1).contains(DataComponentTypes.FOOD)) {
               this.Ill111IlI11l(var2, 1, 1);
            } else {
               if (this.useSpeed.isEnabled()) {
                  int var3 = this.lIll1Il1lll111l11l1I1llllI(this::ll1lI1l111lllllI1);
                  if (var3 > 8 && !this.ll1lI1l111lllllI1(GC.player.getInventory().getStack(2))) {
                     this.Ill111IlI11l(var3, 2, 1);
                  }
               }
            }
         }
      }
   }

   @EventTarget
   public void onPlayerInput(PlayerInputEvent var1) {
      if (GC.player != null) {
         if (I111Ill1lIllIIIl.IllI1l1l1(AutoWarden.class) && this.I1lIll1II111I11I111I11ll11I.isEmpty()) {
            if (System.currentTimeMillis() < this.IlIl1lI1IIIl1) {
               var1.IllIIll11lIIll1lIl111();
            } else if (!this.lllIll11l1I11Il1II11II1I11() || !this.IIIlll111l111(var1)) {
               boolean var2 = AutoWardenManager.lII1l111lIl1I11IIIl11lIlI();
               boolean var3 = this.llIlIl1lIl1l1 == AutoWarden.l1IIl11lI.l1I11lllI1 && !this.llI11llllI1ll11ll1 || this.llll11ll1Ill1llIIlI1III1I();
               if (var3 || !this.lll1I1I1IlI11I1ll() && System.currentTimeMillis() >= this.ll1llIl1111lIl1I1IlIIIII1Ill1) {
                  if (!GC.player.isOnGround() && !GC.player.isClimbing()) {
                     var1.lIIl11l111lIIl1ll(false);
                  } else if (var2 && !var3 && !this.ll1I1l1ll111111lllI1lI() && this.I1llIllI1lll() && !this.ll1lIllll111I1lIIl1lIl()) {
                     var1.lIIl11l111lIIl1ll(true);
                     var1.l1lll11l1l(false);
                  }

                  if (System.currentTimeMillis() < this.l1111lI1I1I1l1lll1llI1ll) {
                     var1.lIIl11l111lIIl1ll(false);
                  }

                  if (this.l1llII1lIl && var3) {
                     var1.l1I1IlllIlI(1.0F, 0.0F);
                     var1.l1lll11l1l(true);
                  } else {
                     float var6 = GC.player.isOnGround() && !var3 ? this.I11l11l1Il11l1() : 0.0F;
                     if (var6 > 70.0F) {
                        var1.l1I1IlllIlI(0.0F, 0.0F);
                        var1.l1lll11l1l(false);
                     } else if (var6 > 25.0F) {
                        var1.l1lll11l1l(false);
                     }

                     if (this.IIlI11Il11l() && GC.player.getMainHandStack().isEmpty() && !this.I1Il11IlI(3.0)) {
                        int var5 = GC.player.age % 10 <= ThreadLocalRandom.current().nextFloat(3.0F, 8.0F) ? -1 : 1;
                        var1.l1I1IlllIlI(var5, var5);
                     }
                  }
               } else {
                  boolean var4 = var2 && !this.ll1I1l1ll111111lllI1lI() && this.I1llIllI1lll() && System.currentTimeMillis() >= this.l1111lI1I1I1l1lll1llI1ll;
                  var1.IllIIll11lIIll1lIl111();
                  var1.lIIl11l111lIIl1ll(var4);
               }
            }
         } else {
            var1.IllIIll11lIIll1lIl111();
         }
      }
   }

   private int CloudSocial(int var1, int var2) {
      int var3 = this.IIlIlll11I1III1IIlIl111111ll(var1, var2);
      return ThreadLocalRandom.current().nextInt(100) >= 12 ? var3 : var3 * this.IIlIlll11I1III1IIlIl111111ll(2, 3);
   }

   private void I11llI1IIlIIlIll1lll() {
      if (!this.lll1I1I1IlI11I1ll() && !GC.player.getMainHandStack().isEmpty()) {
         for (int var1 = 0; var1 < 9; var1++) {
            if (GC.player.getInventory().getStack(var1).isEmpty()) {
               GC.player.getInventory().setSelectedSlot(var1);
               return;
            }
         }

         for (int var2 = 9; var2 < 36; var2++) {
            if (GC.player.getInventory().getStack(var2).isEmpty()) {
               if (GC.player.age % 10 >= 2 && this.Ill1IlI1IlIll1l11I1lIllI1lI()) {
                  this.Ill11lllIIlI1111I();
               }

               if (GC.player.age % 10 == 4 && this.I1lIll1II111I11I111I11ll11I.isEmpty()) {
                  this.Ill111IlI11l(GC.player.getInventory().getSelectedSlot(), var2, 1);
               }

               return;
            }
         }
      }
   }

   private boolean I1IlI1lIIlll1l1lI11111lIlI() {
      lIlll11l11l1l11lll111I1IllI.l1I1IlllIlI var1 = this.l11llII1I();
      double var2 = var1 == null ? 99.0 : var1.IlIlIIIlIIII() - var1.I1I1lI1Illl1I1Il(0.0);
      boolean var4 = var1 != null && (var1.I11ll1IIll1l11() < 10.0 || var2 < 24.0);
      boolean var5 = var1 != null && (var1.lll111II1II11lIl1lI() || var1.Ill1lllll1ll11IIl());
      int var6 = this.ll1II11lII11IIlII1l1I1II11();
      String var7 = var1 == null
         ? "охотника не видно"
         : String.format(Locale.ROOT, "%s в %range бл., не видно %.0f с", var1.label(), (int)var1.IlIlIIIlIIII(), var1.I11ll1IIll1l11());
      if (!AutoWardenManager.lIl111lllIlIl()) {
         if (var6 <= 0 && !var4 && !var5) {
            this.I1II1Il1I1ll11Il1I1llI11("chase:end", "погоня кончилась (" + var7 + ") — возвращаюсь к сундукам");
            return false;
         } else {
            this.II1Il11l111II11IIl("после погони (" + var7 + "), несу " + var6, 60000L, false);
            return true;
         }
      } else if (!var4 && var6 < this.II11I11l1IIll1llI1IllI1I1() / 2) {
         this.I1II1Il1I1ll11Il1I1llI11("chase:end", "погоня кончилась в бою (" + var7 + "), уйти нельзя — лутаю подальше от него");
         return false;
      } else {
         this.II1Il11l111II11IIl("после погони в бою (" + var7 + ")", 60000L, false);
         return true;
      }
   }

   private String l1I1IlllIlI(BlockPos var1, long var2) {
      if (this.lI1II1ll1IIlI1l1lIl1(var1)) {
         return "сундук-ловушка";
      }

      if (GC.player.age < this.lIIIIl11lllI111.getOrDefault(var1, Integer.MIN_VALUE)) {
         return "в списке пропущенных";
      }

      if (this.IllI1l1l1(Vec3d.ofCenter(var1), 0.0)) {
         return "рядом угроза";
      }

      double var4 = this.I1IlII1l1l1lll(var1);
      if (var4 > 20.0) {
         return "далеко: " + (int)var4 + " сек";
      }

      long var6 = var2 + (long)(var4 * 1000.0);
      long var8 = AutoWardenManager.lIllI1llllIII1(var1);
      if (var8 > var6 && var8 - var6 <= 3000L) {
         var6 = var8;
      }

      double var10 = AutoWardenManager.lIll1Il1lll111l11l1I1llllI(var1, var6);
      if (var10 <= 0.0) {
         return "мы его открывали, обновится " + (var8 > 0L ? "через " + (var8 - var2) / 1000L + " сек" : "неизвестно когда");
      }

      if (var10 < 0.25 && var4 > 6.0) {
         return "малоценный (" + AutoWardenManager.l111IlI1IIIl11I1II1l1l(var1) + ") и не под боком";
      }

      boolean var12 = AutoWardenManager.lIl111lllIlIl();
      int var13 = this.ll1II11lII11IIlII1l1I1II11();
      if (var13 <= 0
         || var13 < this.II11I11l1IIll1llI1IllI1I1() - this.IllI11I()
         || var12 && AutoWardenManager.llIlllIl1lIlllI1llI1ll1IlI() >= 22 && var10 >= 0.8 && var4 <= 6.0) {
         if (!this.bold() && this.l11l1IIl1II1I1I11IlIl.I1lIIII1III1lIlIl1l(Vec3d.ofCenter(var1), 16.0)) {
            if (var13 > 0) {
               return "варден у сундука, а несём " + var13;
            }

            if (var10 < 0.5) {
               return "малоценный, а варден слышит";
            }
         }

         return null;
      } else {
         return "почти набрал — только хороший сундук под боком";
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

   private boolean Illl1IlIlI1Il11ll11(long var1) {
      return this.I1111IlII1IIl;
   }

   private Rotation lII1I11lI() {
      BlockPos var1 = this.Il1lII1I1l1ll1IlIllllll1Il1ll1();
      if (var1 == null) {
         return null;
      }

      Vec3d var2 = GC.player.getEntityPos();
      double var3 = var1.getX() + 0.5 - var2.x;
      double var5 = var1.getZ() + 0.5 - var2.z;

      for (int var7 = this.lllI1I11lll11ll11Il1;
         var3 * var3 + var5 * var5 < 1.0 && var7 < Math.min(this.Il1Ill1IIlll11.size(), this.lllI1I11lll11ll11Il1 + 4);
         var7++
      ) {
         BlockPos var8 = this.Il1Ill1IIlll11.get(var7);
         var3 = var8.getX() + 0.5 - var2.x;
         var5 = var8.getZ() + 0.5 - var2.z;
      }

      return var3 * var3 + var5 * var5 < 1.0
         ? new Rotation(GA.I1IllIIlI1lI1111IllI().I1lIlI1lI11I1lIIII(), 12.0F)
         : new Rotation((float)Math.toDegrees(Math.atan2(-var3, var5)), 12.0F);
   }

   private BlockPos Il1lII1I1l1ll1IlIllllll1Il1ll1() {
      Vec3d var1 = GC.player.getEntityPos();
      double var2 = GC.player.isOnGround() ? 1.0 : 1.6;
      int var4 = Math.min(this.Il1Ill1IIlll11.size(), this.lllI1I11lll11ll11Il1 + 10);

      for (int var5 = var4 - 1; var5 >= this.lllI1I11lll11ll11Il1; var5--) {
         BlockPos var6 = this.Il1Ill1IIlll11.get(var5);
         double var7 = var6.getX() + 0.5 - var1.x;
         double var9 = var6.getZ() + 0.5 - var1.z;
         if (var7 * var7 + var9 * var9 < 0.36 && Math.abs(var1.y - var6.getY()) < var2) {
            this.lllI1I11lll11ll11Il1 = var5 + 1;
            break;
         }
      }

      while (this.lllI1I11lll11ll11Il1 + 1 < this.Il1Ill1IIlll11.size()) {
         BlockPos var11 = this.Il1Ill1IIlll11.get(this.lllI1I11lll11ll11Il1);
         BlockPos var13 = this.Il1Ill1IIlll11.get(this.lllI1I11lll11ll11Il1 + 1);
         double var15 = var1.x - (var11.getX() + 0.5);
         double var17 = var1.z - (var11.getZ() + 0.5);
         if (Math.abs(var1.y - var11.getY()) >= var2
            || var15 * var15 + var17 * var17 > 2.25
            || var15 * (var13.getX() - var11.getX()) + var17 * (var13.getZ() - var11.getZ()) <= 0.0) {
            break;
         }

         this.lllI1I11lll11ll11Il1++;
      }

      if (this.lllI1I11lll11ll11Il1 >= this.Il1Ill1IIlll11.size()) {
         return null;
      }

      BlockPos var12 = this.Il1Ill1IIlll11.get(this.lllI1I11lll11ll11Il1);
      int var14 = GC.player.isOnGround() ? GC.player.getBlockPos().getY() : var12.getY();
      if (var12.getY() == var14 && !GC.player.horizontalCollision) {
         BlockPos var16 = var12;

         for (int var8 = this.lllI1I11lll11ll11Il1 + 1; var8 < Math.min(this.Il1Ill1IIlll11.size(), this.lllI1I11lll11ll11Il1 + 10); var8++) {
            BlockPos var18 = this.Il1Ill1IIlll11.get(var8);
            if (var18.getY() != var14 || !this.lIIl11l111lIIl1ll(var1, var18)) {
               break;
            }

            var16 = var18;
         }

         return var16;
      } else {
         return var12;
      }
   }

   private List<Vec3d> l1lIIl1IlI1IIII1llIII1l1lI(BlockPos var1) {
      try {
         IPathingBehavior var2 = BaritoneAPI.getProvider().getPrimaryBaritone().getPathingBehavior();
         IPathExecutor var3 = var2.getCurrent();
         if (var3 == null) {
            return null;
         }

         ArrayList var4 = new ArrayList();
         Vec3d var5 = GC.player.getEntityPos();
         var4.add(var5);
         II1Il11l111II11IIl(var4, var3, Math.max(0, var3.getPosition() + 1));
         IPathExecutor var6 = var2.getNext();
         if (var6 != null) {
            II1Il11l111II11IIl(var4, var6, 1);
         }

         Vec3d var7 = Vec3d.ofCenter(var1);
         if (((Vec3d)var4.getLast()).distanceTo(var7) > Math.max(8.0, var5.distanceTo(var7))) {
            return null;
         }

         var4.add(var7);
         return var4;
      } catch (Throwable var8) {
         return null;
      }
   }

   private boolean lIIIlI1III1(Predicate<ItemStack> var1) {
      int var2 = this.lIll1Il1lll111l11l1I1llllI(var1);
      if (var2 < 0) {
         return false;
      } else if (this.l1lIl11II1lII1l1I != null || GC.player.age <= 20 || !I111Ill1lIllIIIl.IllI1l1l1(AutoWarden.class)) {
         return true;
      } else if (this.lll1I1I1IlI11I1ll()) {
         this.ll1IIII11lIllI11l11IIllIIllI();
         return true;
      } else {
         this.ll1I1I1Il1l111l1I11Ill11I11l1(var2);
         return true;
      }
   }

   private boolean lIIl11l111lIIl1ll(Vec3d var1, BlockPos var2) {
      double var3 = var2.getX() + 0.5 - var1.x;
      double var5 = var2.getZ() + 0.5 - var1.z;
      double var7 = Math.sqrt(var3 * var3 + var5 * var5);
      if (var7 < 0.001) {
         return true;
      }

      double var9 = 0.3 * (Math.abs(var3) + Math.abs(var5)) / var7 + 0.05;
      double var11 = -var5 / var7 * var9;
      double var13 = var3 / var7 * var9;
      Il11lII1II1I var15 = this.lI11llI1IlIl1I11IlIl1l.lllIlIIllIl1lI1l1lI1lll1IIl();
      int var16 = (int)Math.ceil(var7 / 0.25);

      for (int var17 = 1; var17 <= var16; var17++) {
         double var18 = (double)var17 / var16;
         double var20 = var1.x + var3 * var18;
         double var22 = var1.z + var5 * var18;

         for (int var24 = -1; var24 <= 1; var24++) {
            if (!var15.lIIIlI1III1(MathHelper.floor(var20 + var11 * var24), var2.getY(), MathHelper.floor(var22 + var13 * var24))) {
               return false;
            }
         }
      }

      return true;
   }

   private int lIl111I1llll1IlIlllIlI1I() {
      List var1 = this.l1IlIII1IlI1I1ll1lII11llIlll();
      return var1.isEmpty() ? -1 : (Integer)var1.getFirst();
   }

   private void lllI1l11111l1IIII111II1IlI1l() {
      this.llll1llIllIIllI1llll1I1I();
      this.l1lIl11II1lII1l1I = null;
      this.I1lIll1II111I11I111I11ll11I.clear();
      this.l1IlII1I1l11IlIlllllI11l = 0;
      this.IIII1l11lII1I1 = 0;
      this.I1I11lI11lI = 0;
   }

   private boolean l111lI1IIIlIlllIl1l1IlI() {
      if (this.homeless.isEnabled()) {
         for (int var1 = 0; var1 < 36; var1++) {
            if (this.IllIlll1II11l1I1l(GC.player.getInventory().getStack(var1))) {
               return true;
            }
         }

         return false;
      } else {
         return this.II1I1IIIII1l1I() > 0;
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

   private String III1IIIIllI11llII1() {
      String var1 = this.l11l1IIl1II1I1I11IlIl.I1111IIl1IIlllI1l1I();
      return var1 != null ? var1 : (this.IlI1IllIllI1Il11l11I1Il11Il1() ? "варден агрится (по звуку рыка)" : null);
   }

   private boolean IlI1IllIllI1Il11l11I1Il11Il1() {
      if (GC.player.age >= this.IIIl1Ill1lIllll) {
         return false;
      }

      for (Entity var2 : GC.world.getEntities()) {
         if (var2 instanceof WardenEntity var3) {
            double var4 = GC.player.squaredDistanceTo(var3);
            if (var4 < 900.0 && this.l1I1IlllIlI(var3) && (var4 < 16.0 || this.II1Il11l111II11IIl(var3))) {
               return true;
            }
         }
      }

      return false;
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (GC.currentScreen instanceof DeathScreen && GC.player != null && GC.player.deathTime >= 5) {
         GC.player.requestRespawn();
      }

      if (GC.player != null && GC.world != null) {
         this.lI1l11II1IIIIIIII1 = null;
         org.zenith.base.rotation.mods.l1lll11l1l var2 = GB.l11lllIIl1lI11lI();
         if (var2.lII1lIIIII11lII11IIll1IllI()) {
            this.notify("Модель BcError не загрузилась — AutoWarden выключен");
            this.setToggled(false);
         } else if (var2.lll1I11l1111II111IlIlI1Il()) {
            if (GC.player.age < this.lll11l1ll11I1I11I1III1l1l111) {
               this.lIIIIl11lllI111.clear();
               this.lIllIllllII1llll = null;
               this.IIIl1IllIlIIIIl1I1lIIlIIIIIl1I = 0L;
               this.IlI1I1III1 = -1;
               this.l1IlIlII11l1.clear();
               this.I11I11l1lI1Il1l1();
               this.I11l11Illll.clear();
               this.IlI111ll11III11I11lI.clear();
               this.lI1ll1l1llIl = null;
               this.IIl1I1I1Il11l1lll.clear();
               this.l11l1IIl1II1I1I11IlIl.reset();
               this.lIl11IllIIlI1lllIlIl1ll.reset();
               this.lI11llI1IlIl1I11IlIl1l.reset();
               this.Il1Ill1IIlll11 = null;
               this.lIl1IIllIlI11llI1.clear();
               this.I1lIIIIIlI1lll = System.currentTimeMillis();
               this.IIIlI111l1l = 0L;
               this.I1I11I11111lII1I = 0L;
               this.I11II1III1II1ll11IlI1 = 0L;
               this.lllI1l11111l1IIII111II1IlI1l();
            }

            this.lll11l1ll11I1I11I1III1l1l111 = GC.player.age;
            AutoWardenManager.lllI1l1lllIl1l1(this.IIIll1l11I());
            AutoWardenManager.update();
            this.l11l1IIl1II1I1I11IlIl.update();
            this.lIl11IllIIlI1lllIlIl1ll.update();
            this.lI11llI1IlIl1I11IlIl1l.lllIlIIllIl1lI1l1lI1lll1IIl().tick();
            if (AutoWardenManager.lII1l111lIl1I11IIIl11lIlI() && !this.lllIll11l1I11Il1II11II1I11()) {
               this.lI11llI1IlIl1I11IlIl1l.lllIlIIllIl1lI1l1lI1lll1IIl().lIll1Il1lll111l11l1I1llllI(GC.player.getBlockPos(), 1500);
            }

            this.II1IllIIlIIII11III11IIll1l11();
            boolean var3 = AutoWardenManager.lII1l111lIl1I11IIIl11lIlI();
            if (var3 && !this.l1lIllIllIIll1Il1lI1ll1ll) {
               this.I1lIIIIIlI1lll = System.currentTimeMillis();
            }

            this.l1lIllIllIIll1Il1lI1ll1ll = var3;
            if (GC.player.age % 20 == 0 && AutoWardenManager.lII1l111lIl1I11IIIl11lIlI()) {
               this.lIl1IIllIlI11llI1.addLast(GC.player.getEntityPos());

               while (this.lIl1IIllIlI11llI1.size() > 15) {
                  this.lIl1IIllIlI11llI1.removeFirst();
               }
            }

            this.II1l1Ill1III1I1l11Il11I();
            this.lIllIII1IIII1Il1III1IlI11();
            if (this.IIIll1l11I() && GC.player.age % 20 == 0) {
               this.l11lIlllIII1Il1Il();
               this.l11l1IIl1II1I1I11IlIl.lll11IllIIl1lIlllI1IlII();
            }

            if (InputUtil.isKeyPressed(GC.getWindow(), GC.options.sneakKey.getDefaultKey().getCode())
               && InputUtil.isKeyPressed(GC.getWindow(), GC.options.jumpKey.getDefaultKey().getCode())) {
               this.setToggled(false);
            } else {
               if (this.l1IlII1I1l11IlIlllllI11l > 0) {
                  this.l1IlII1I1l11IlIlllllI11l--;
               }

               this.II11I11II1();
               this.lIl11I111llI();
               if (this.l1lIl11II1lII1l1I == null && this.I1lIll1II111I11I111I11ll11I.isEmpty()) {
                  this.lIIl1l1I1Il1l1l1IllIIllI1II();
                  if (GC.player.age < 5) {
                     this.IIIl1Ill1lIllll = 0;
                  } else {
                     this.lIl1IlllI1II11llllI1IIl1lIlI();
                     if (AutoWardenManager.lIl111I1llll1IlIlllIlI1I() < 0) {
                        if (this.lIl111I1llll1IlIlllIlI1I() >= 0 && GC.player.age > 300) {
                           this.lI1llIl1lllIl111Il11l(this.lIl111I1llll1IlIlllIlI1I());
                        }

                        this.llIlIl1lIl1l1 = AutoWarden.l1IIl11lI.IlIIll1lIl1IlI1l1III;
                     } else {
                        if (this.llIlIl1lIl1l1 == AutoWarden.l1IIl11lI.l1lIl1IlIl1ll11ll1lI1II1I
                           && this.l1l1II1lI1lI11Il11lII1llI1Ill()
                           && AutoWardenManager.lII1l111lIl1I11IIIl11lIlI()
                           && !this.IIlIll1I11llIII11lII11l1111Ill()
                           && !this.bold()) {
                           this.I11l11Illll.put("glow", new AutoWarden.II1Il11l111II11IIl(GC.player.getEntityPos(), 24.0, System.currentTimeMillis() + 30000L));
                           this.MojangApi("свечение: кто-то кинул явную пыль", 300000L);
                        }

                        boolean var4 = System.currentTimeMillis() - this.I1lIIIIIlI1lll < 10000L;
                        if (AutoWardenManager.lII1l111lIl1I11IIIl11lIlI() && !this.bold() && !var4) {
                           String var5 = this.III1IIIIllI11llII1();
                           if (var5 != null) {
                              long var6 = System.currentTimeMillis();
                              if (!this.llll11ll1Ill1llIIlI1III1I()) {
                                 this.I1111lIlll1lI11IIl("паника: " + var5);
                              }

                              this.I11II1III1II1ll11IlI1 = var6 + 10000L;
                              int var8 = AutoWardenManager.lIl111I1llll1IlIlllIlI1I();
                              if (var8 >= 0 && this.II1l1l1l11111ll1ll1l() > 0L) {
                                 this.lllIl1l1l1Il1III1lI1IllI1II.merge(var8, var6 + this.II1l1l1l11111ll1ll1l(), Math::max);
                              }

                              boolean var9 = this.llIlIl1lIl1l1 == AutoWarden.l1IIl11lI.l1lIl1IlIl1ll11ll1lI1II1I
                                 || this.llIlIl1lIl1l1 == AutoWarden.l1IIl11lI.I1IlI1lIllI1lI11llIll
                                 || this.llIlIl1lIl1l1 == AutoWarden.l1IIl11lI.l1I11lllI1 && this.llI11llllI1ll11ll1;
                              if (var9) {
                                 this.MojangApi(var5, 60000L);
                              }
                           }
                        }

                        if (AutoWardenManager.lII1l111lIl1I11IIIl11lIlI()) {
                           this.IllI1IIll11IIIll1lIIl1Ill1IIl();
                        }

                        this.l11IIIIIl11l1llIlIIIIII();
                        switch (this.llIlIl1lIl1l1) {
                           case IlIIll1lIl1IlI1l1III:
                              this.Ill11lIl1lll111llll1II11();
                              break;
                           case I1IlI1lIllI1lI11llIll:
                              this.l1lll1ll1II11IIIIIl1IIlII();
                              break;
                           case l1lIl1IlIl1ll11ll1lI1II1I:
                              this.IIlIlll111l();
                              break;
                           case l1I11lllI1:
                              this.I1111Il11l111lIIlII1lI1();
                        }

                        if (this.IIlI11Il11l() && GC.player.age % 15 == 0) {
                           this.Ill11lllIIlI1111I();
                        }

                        this.I1l1lllIlI1l1III();
                     }
                  }
               }
            }
         }
      } else {
         this.lI1l11II1IIIIIIII1 = null;
      }
   }

   private static String I1II1Il1I1ll11Il1I1llI11(List<BlockPos> var0) {
      return var0.stream()
         .map(var0x -> (var0x.getX() >> 2) + ":" + (var0x.getY() >> 2) + ":" + (var0x.getZ() >> 2))
         .distinct()
         .sorted()
         .collect(Collectors.joining(","));
   }

   private void I1II1Il1I1ll11Il1I1llI11(String var1, String var2) {
      long var3 = System.currentTimeMillis();
      if (this.IIIll1l11I() && (!var1.equals(this.IlI11llIlI1IlIlll111lI1I) || var3 - this.lII111l111ll1I1II11lI11l >= 3000L)) {
         this.IlI11llIlI1IlIlll111lI1I = var1;
         this.lII111l111ll1I1II11lI11l = var3;
         this.notify("[мозг] " + var2);
      }
   }

   @Override
   public void onDisable() {
      super.onDisable();
      this.Il11lI1ll1111IIl1llIIlllI1();
      this.llI1l111111I1lll1IIl11lllIIl1(false);
      this.llll1llIllIIllI1llll1I1I();
      this.Ill11lllIIlI1111I();
      this.lI1l11II1IIIIIIII1 = null;
      I1ll1lllIII11l1.reset();
      this.lllI1l11111l1IIII111II1IlI1l();
   }

   private boolean l1llII1IIl1I1lIll1() {
      try {
         return BaritoneAPI.getProvider() != null && BaritoneAPI.getProvider().getPrimaryBaritone().getPathingBehavior().hasPath();
      } catch (Throwable var2) {
         return false;
      }
   }

   private boolean l1I1lII1llI1Il1I11lII1lll(ItemStack var1) {
      Item var2 = var1.getItem();
      return var2 instanceof ArrowItem
         || II1IlllIIl11l.PacketEvent(var2.getDefaultStack())
         || var2 instanceof AxeItem
         || var1.isOf(Items.CHORUS_FRUIT)
         || var1.isOf(Items.DISC_FRAGMENT_5)
         || var1.isOf(Items.NAUTILUS_SHELL)
         || var1.isOf(Items.BOOKSHELF)
         || var1.isOf(Items.COOKED_MUTTON)
         || var1.isOf(Items.SKELETON_SPAWN_EGG)
         || var1.isOf(Items.CREEPER_SPAWN_EGG)
         || var1.isOf(Items.ZOMBIE_SPAWN_EGG)
         || var1.isOf(Items.VINDICATOR_SPAWN_EGG)
         || var1.isOf(Items.PIGLIN_SPAWN_EGG)
         || var1.isOf(Items.FIRE_CHARGE)
         || var1.isOf(Items.LEATHER)
         || var1.isOf(Items.SHULKER_SHELL)
         || var1.isOf(Items.EXPERIENCE_BOTTLE)
         || var1.isOf(Items.WITHER_ROSE)
         || var1.isOf(Items.EMERALD)
         || var1.isOf(Items.SUGAR)
         || l1lII1IllIII.lIIl11l111lIIl1ll(var1, "potion-popper")
         || var1.contains(DataComponentTypes.JUKEBOX_PLAYABLE)
         || var1.isOf(Items.GHAST_TEAR)
         || var1.isOf(Items.DRAGON_BREATH)
         || var1.isOf(Items.VEX_SPAWN_EGG)
         || var1.isOf(Items.ENDERMITE_SPAWN_EGG)
         || var1.isOf(Items.CAT_SPAWN_EGG)
         || var1.isOf(Items.ENCHANTING_TABLE)
         || var1.isOf(Items.DIAMOND_HELMET)
         || var1.isOf(Items.DIAMOND_CHESTPLATE)
         || var1.isOf(Items.DIAMOND_LEGGINGS)
         || var1.isOf(Items.DIAMOND_BOOTS);
   }

   private void I11ll1111lIl11I(BlockPos var1) {
      double var2 = Math.hypot(var1.getX() + 0.5 - GC.player.getX(), var1.getZ() + 0.5 - GC.player.getZ());
      boolean var4 = this.l11lI11lIllll1l1111IIll != null && GC.player.getEntityPos().distanceTo(this.l11lI11lIllll1l1111IIll) >= 1.0;
      if (!(var2 < this.III1llII11l - 0.3) && !var4 && var1.equals(this.IIII1I11lIlIl1IllIl1)) {
         if (GC.player.age - this.I1IlI1IlI11I1lIIIlIIII11l11ll >= 8) {
            long var5 = System.currentTimeMillis();
            this.I1IlI1IlI11I1lIIIlIIII11l11ll = GC.player.age;
            this.lI11llI1IlIl1I11IlIl1l.l11Il1Il1IIl(var1);
            if (var5 - this.IIllIl1I1l1l1l11lI < 3000L) {
               this.I1111lIlll1lI11IIl("застрял на маршруте — побег через Baritone");
               this.Il1Ill1IIlll11 = null;
               this.lll1ll1l1Il111l11Il1l1l1IIll = var5 + 1000L;
               this.IIllI1IIll1l11l11I1IIIII1 = 0L;
            } else {
               this.I1111lIlll1lI11IIl("застрял на маршруте — пересчитываю");
               this.IIllI1IIll1l11l11I1IIIII1 = 0L;
            }

            this.IIllIl1I1l1l1l11lI = var5;
         }
      } else {
         this.III1llII11l = var2;
         this.IIII1I11lIlIl1IllIl1 = var1;
         this.l11lI11lIllll1l1111IIll = GC.player.getEntityPos();
         this.I1IlI1IlI11I1lIIIlIIII11l11ll = GC.player.age;
      }
   }

   private BlockHitResult II1Il11l111II11IIl(Vec3d var1, Rotation var2, BlockPos var3) {
      Vec3d var4 = var1.add(var2.Il1I1llIIIlIlIllllllIIIlI1().multiply(GC.player.getBlockInteractionRange()));
      BlockHitResult var5 = GC.world.raycast(new RaycastContext(var1, var4, ShapeType.OUTLINE, FluidHandling.NONE, GC.player));
      return var5.getType() == net.minecraft.util.hit.HitResult.Type.BLOCK && var5.getBlockPos().equals(var3) ? var5 : null;
   }

   private void lIl11I111llI() {
      if (this.l1lIl11II1lII1l1I != null && GC.player.age > 40) {
         AutoWarden.I1lIIII1III1lIlIl1l var1 = this.l1lIl11II1lII1l1I;
         var1.ticks++;
         if (this.lll1I1I1IlI11I1ll()) {
            this.lI1lIIlIIll1(false);
         } else {
            if (var1.ticks == 1) {
               if (this.Ill1IlI1IlIll1l11I1lIllI1lI()) {
                  this.Ill11lllIIlI1111I();
               }

               if (var1.llII1lll1llI1I11IlIllIlI11I > 8) {
                  this.Ill111IlI11l(var1.llII1lll1llI1I11IlIllIlI11I, var1.IIl1II1I1II11, 2);
                  var1.l1l1IlII1IIll1l11II1lIIIIlI1ll = true;
               } else {
                  GC.player.getInventory().setSelectedSlot(var1.llII1lll1llI1I11IlIllIlI11I);
               }
            } else if (!var1.I1l111l1l1l11l && var1.ticks >= 3 && var1.ticks < 6) {
               this.I1I1l11l1ll1();
            } else if (!var1.I1l111l1l1l11l && var1.ticks >= 6 && this.l1IlII1I1l11IlIlllllI11l <= 0 && this.I1lIll1II111I11I111I11ll11I.isEmpty()) {
               this.I1I1l11l1ll1();
               if (GC.player.isUsingItem()) {
                  var1.I1l111l1l1l11l = true;
               } else if (!var1.l11II1Il1IlIIIll1III && !this.Ill1IlI1IlIll1l11I1lIllI1lI() && !GC.player.getMainHandStack().isEmpty()) {
                  GC.interactionManager.interactItem(GC.player, Hand.MAIN_HAND);
                  GC.options.useKey.setPressed(true);
                  this.lllIIl1llIl1Ill = true;
                  var1.l11II1Il1IlIIIll1III = true;
                  var1.lIlll1lI1Ill1l11IIlllI11111lI = var1.ticks;
               } else if (var1.l11II1Il1IlIIIll1III && var1.ticks - var1.lIlll1lI1Ill1l11IIlllI11111lI >= 10) {
                  this.lI1lIIlIIll1(false);
                  return;
               }
            } else if (var1.I1l111l1l1l11l && !GC.player.isUsingItem() && this.I1lIll1II111I11I111I11ll11I.isEmpty()) {
               this.lI1lIIlIIll1(true);
               return;
            }

            if (var1.ticks >= 80) {
               this.I1111lIlll1lI11IIl("использовать предмет не вышло");
               this.lI1lIIlIIll1(false);
            }
         }
      }
   }

   private void llllII1lIII1I1ll1lIIIl(int var1) {
   }

   private void II1l1Ill1III1I1l11Il11I() {
      long var1 = System.currentTimeMillis();
      if (this.lIl11IllIIlI1lllIlIl1ll.II1l11Il1I1I(3000L) && this.lIl11IllIIlI1lllIlIl1ll.IIIII1IlIlI1I1lllIIl1() != null) {
         this.I11l11Illll.put("hit", new AutoWarden.II1Il11l111II11IIl(this.lIl11IllIIlI1lllIlIl1ll.IIIII1IlIlI1I1lllIIl1(), 14.0, var1 + 15000L));
      }

      boolean var3 = this.bold();

      for (IIIIIIlIll1I1II1lIlI.l1I1IlllIlI var5 : this.l11l1IIl1II1I1I11IlIl.lIIlllI1lIlIlIIlII()) {
         this.IlI111ll11III11I11lI.put(var5, new AutoWarden.l1lll11l1l(var5.Ill1l1lI11Ill(), true, var1));
         if (!var3) {
            int var6 = var5.lI1l1llI11lI11Il1llI11I();
            double var7 = var6 >= 80 ? 24.0 : (var6 >= 40 ? 16.0 : 7.0);
            this.I11l11Illll.put(var5, new AutoWarden.II1Il11l111II11IIl(var5.Ill1l1lI11Ill(), var7, var1 + 3000L));
         }
      }

      this.IlI111ll11III11I11lI.values().removeIf(var2 -> var1 - var2.at() > 45000L);

      for (Vec3d var11 : AutoWardenManager.I1IIl1l11Il1Il11l()) {
         this.lIl11IllIIlI1lllIlIl1ll.Il11lIIlI111Il(var11);
         this.I1111lIlll1lI11IIl("кто-то открыл сундук у " + BlockPos.ofFloored(var11).toShortString());
      }

      Vec3d var10;
      while ((var10 = this.IIl1I1I1Il11l1lll.poll()) != null) {
         this.lIl11IllIIlI1lllIlIl1ll.ll1lII1l1I1IlIl1II1(var10);
      }

      this.I11l11Illll.values().removeIf(var2 -> var2.I1Il1l1IlllII1llI11I1II1() < var1);
   }

   private void I1111lIlll1lI11IIl(String var1) {
      if (this.IIIll1l11I() && !var1.equals(this.I11I1ll11111l11lIlI1l1l1I1III)) {
         this.I11I1ll11111l11lIlI1l1l1I1III = var1;
         this.notify("[trace] " + var1);
      }
   }

   private void Il1ll1Il1I1IlII1(int var1) {
      if (GC.player.getHungerManager().getFoodLevel() < var1 && !this.llll11ll1Ill1llIIlI1III1I() && this.lll1ll1l()) {
         int var2 = this.IlIl1Il1l11l();
         if (var2 >= 0) {
            this.ll1I1I1Il1l111l1I11Ill11I11l1(var2);
         }
      }
   }

   private boolean II1Il11l111II11IIl(BlockPos var1, double var2, double var4) {
      BlockPos var6 = GC.player.getBlockPos();
      double var7 = (var6.getX() + var1.getX()) * 0.5 + 0.5;
      double var9 = (var6.getZ() + var1.getZ()) * 0.5 + 0.5;
      double var11 = GC.player.getY();
      Vec3d var13 = GC.player.getVelocity();
      double var14 = var13.x;
      double var16 = var13.z;
      double var18 = 0.0;

      for (int var20 = 0; var20 < 40 && var11 > var1.getY(); var20++) {
         var14 = (var14 + var2 * 0.026) * 0.91;
         var16 = (var16 + var4 * 0.026) * 0.91;
         var18 = (var18 - 0.08) * 0.98;
         var7 += var14;
         var9 += var16;
         var11 += var18;
      }

      Il11lII1II1I var23 = this.lI11llI1IlIl1I11IlIl1l.lllIlIIllIl1lI1l1lI1lll1IIl();
      int var21 = MathHelper.floor(var7);
      int var22 = MathHelper.floor(var9);
      return var23.lIIIlI1III1(var21, var1.getY(), var22)
         || !var23.l11II1IIl1IIlIll1IIl(var21, var1.getY(), var22)
         || !var23.l11II1IIl1IIlIll1IIl(var21, var1.getY() + 1, var22);
   }

   private boolean I1I11llII1ll11lII1ll1IllIl111(ItemStack var1) {
      return (var1.isOf(Items.GLASS_BOTTLE) || var1.isOf(Items.BOWL))
         && !var1.contains(DataComponentTypes.CUSTOM_NAME)
         && !var1.contains(DataComponentTypes.CUSTOM_DATA);
   }

   private void Ill11lllIIlI1111I() {
      this.lIlII1I1ll1 = null;
      this.l11IlII1I1II1IlIlI1lIllI1llI1 = null;
      this.l1llII1lIl = false;
      if (BaritoneAPI.getProvider() != null) {
         BaritoneAPI.getProvider().getPrimaryBaritone().getPathingBehavior().cancelEverything();
      }
   }

   private boolean lll1ll1l() {
      Vec3d var1 = GC.player.getEntityPos();
      return !this.l11l1IIl1II1I1I11IlIl.I1lIIII1III1lIlIl1l(var1, 20.0) && !this.IllI1l1l1(var1, 4.0) && !this.lIl11IllIIlI1lllIlIl1ll.II1l11Il1I1I(5000L);
   }

   private boolean l1I1IlllIlI(BlockPos var1, BlockPos var2) {
      Vec3d var3 = Vec3d.ofCenter(var1).add(0.0, GC.player.getEyeHeight(GC.player.getPose()) - 0.5, 0.0);
      Vec3d var4 = this.MojangApi(var3, var2);
      double var5 = GC.player.getBlockInteractionRange() - 0.2;
      return var4 != null && var3.squaredDistanceTo(var4) <= var5 * var5;
   }

   private boolean l1lIllIIllI() {
      long var1 = System.currentTimeMillis();
      if (this.l1llII1IIl1I1lIll1()
         && GC.player.isOnGround()
         && !this.Ill1IlI1IlIll1l11I1lIllI1lI()
         && GC.currentScreen == null
         && !this.ll1I1l1ll111111lllI1lI()
         && !this.lllIll11l1I11Il1II11II1I11()
         && this.lIllIllllII1llll == null
         && var1 >= this.ll1llIl1111lIl1I1IlIIIII1Ill1
         && var1 >= this.IlIl1lI1IIIl1
         && I111Ill1lIllIIIl.IllI1l1l1(AutoWarden.class)
         && !(this.I11l11l1Il11l1() > 70.0F)) {
         PlayerInput var3 = GC.player.input.playerInput;
         return !var3.forward() && !var3.backward() && !var3.left() && !var3.right() && !var3.jump();
      } else {
         return false;
      }
   }

   private boolean bold() {
      return this.homeless.isEnabled() && this.ll1II11lII11IIlII1l1I1II11() == 0;
   }

   public int I1IlII1l1l1lll(IIl1Ill1lIII1I11lIl1l1IIIl.l1I1IlllIlI var1, IIl1Ill1lIII1I11lIl1l1IIIl.l1I1IlllIlI var2) {
      return 0;
   }

   private int IIlIlll11I1III1IIlIl111111ll(int var1, int var2) {
      return var2 > var1 ? var1 + ThreadLocalRandom.current().nextInt(var2 - var1 + 1) : var1;
   }

   private boolean lllI1IIllI1II1(double var1) {
      for (PlayerEntity var4 : GC.world.getPlayers()) {
         if (var4 != GC.player && GC.player.squaredDistanceTo(var4) < var1 * var1) {
            return true;
         }
      }

      return false;
   }

   private IIl1Ill1lIII1I11lIl1l1IIIl.l1lll11l1l IlI1I1l1III11llIII11l1l1l11() {
      boolean var1 = AutoWardenManager.lIl111lllIlIl();
      int var2 = this.ll1II11lII11IIlII1l1I1II11();
      double var3 = (this.bold() ? 0.3 : 1.5) + var2 / Math.max(1.0, this.Ill1Ill11lI1l1l111III) + (var1 && var2 > 0 ? 0.5 : 0.0);
      double var5 = 4.5 * (GC.player.hasStatusEffect(StatusEffects.SPEED) ? 1.3 : 1.0);
      double var7 = this.l1IIII1l11ll1lIIll() && this.lIllIIlllIllIIIll() > 8 ? 0.6 : 1.0;
      return new IIl1Ill1lIII1I11lIl1l1IIIl.l1lll11l1l(var5, var7, var3, var1 ? 1.0 : 1.3, this.l1l1II1lI1lI11Il11lII1llI1Ill() ? 1.5 : 1.0);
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

   private void llI1l111111I1lll1IIl11lllIIl1(boolean var1) {
      Settings var2 = BaritoneAPI.getSettings();
      if (var2 != null) {
         List var3 = (List)var2.blocksToAvoid.value;

         try {
            for (Block var5 : Registries.BLOCK) {
               if (var5.getDefaultState().isIn(BlockTags.CANDLES)
                  || var5 == Blocks.SCULK_SHRIEKER
                  || var5 == Blocks.SCULK_SENSOR
                  || var5 == Blocks.CALIBRATED_SCULK_SENSOR) {
                  if (var1) {
                     if (!var3.contains(var5)) {
                        var3.add(var5);
                     }
                  } else {
                     var3.remove(var5);
                  }
               }
            }
         } catch (IllegalStateException var6) {
         }
      }
   }

   private boolean l1I1IlllIlI(WardenEntity var1) {
      double var2 = Math.toDegrees(Math.atan2(-(GC.player.getX() - var1.getX()), GC.player.getZ() - var1.getZ()));
      return Math.abs(((var1.getBodyYaw() - var2) % 360.0 + 540.0) % 360.0 - 180.0) < 10.0;
   }

   private int ll1111II11lIlIlI1l1ll1l11II1(int var1) {
      double var2 = this.lootPriority.lIl11IlII1Ill111llIll("module.autoWarden.lootPriority.low")
         ? 1.5
         : (this.lootPriority.lIl11IlII1Ill111llIll("module.autoWarden.lootPriority.high") ? 0.8 : 1.0);
      return (int)(var1 * var2);
   }

   private boolean lllIll11l1I11Il1II11II1I11() {
      return this.Il1Ill1IIlll11 != null && GC.player != null && this.llIl11l1lIl1II11l11I >= GC.player.age - 1;
   }

   private long llIIl1l1IIllIIlIll1I1I1I1Il1() {
      long var1 = System.currentTimeMillis();
      long var3 = Long.MAX_VALUE;
      List var5 = this.l1IlIII1IlI1I1ll1lII11llIlll();

      for (int var6 = 1; var6 < var5.size(); var6++) {
         var3 = Math.min(var3, Math.max(0L, this.lllIl1l1l1Il1III1lI1IllI1II.getOrDefault(var5.get(var6), 0L) - var1));
      }

      return var3 == Long.MAX_VALUE ? 0L : var3;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void Ill111IlI11l(int var1, int var2, int var3) {
      if (this.I1lIll1II111I11I111I11ll11I.isEmpty() && var3 > 0) {
         this.IIII1l11lII1I1 = var3;
      }

      this.lIIIIll1IIIIllIIl1lI1l1II = 0;
      this.I1lIll1II111I11I111I11ll11I.add(new AutoWarden.l1I1IlllIlI(var1, var2, var3));
   }

   public List<Integer> l1IlIII1IlI1I1ll1lII11llIlll() {
      String var1 = II1Il11l111II11IIl(this.homeAnarchy);
      String var2 = II1Il11l111II11IIl(this.wardenAnarchies);
      String var3 = var1 + "|" + var2;
      if (this.l1I1l1lI1lIllIIIlllll1IIIll != null && this.l1I1l1lI1lIllIIIlllll1IIIll.equals(var3)) {
         return this.ll11lIl11lIlI1;
      }

      this.l1I1l1lI1lIllIIIlllll1IIIll = var3;
      this.ll11lIl11lIlI1.clear();
      int var4 = lIIl1IIllI1llll1llIlII(var1);
      if (var4 > 0) {
         this.ll11lIl11lIlI1.add(var4);
      }

      for (int var6 : IIl11IIll1Il1l1llIlll1l1I1I1(var2)) {
         if (this.ll11lIl11lIlI1.size() >= 10) {
            break;
         }

         if (!this.ll11lIl11lIlI1.contains(var6)) {
            this.ll11lIl11lIlI1.add(var6);
         }
      }

      return this.ll11lIl11lIlI1;
   }

   private String III1lIIIl11() {
      BlockPos var1 = this.IIIl11lll1III11lII1ll1I1;
      if (var1 == null) {
         return "цели нет";
      }

      Vec3d var2 = GC.player.getEyePos();
      Vec3d var3 = this.MojangApi(var2, var1);
      String var4 = "-";
      if (var3 != null) {
         Rotation var5 = Rotation.ItemFilter(var3, var2);
         var4 = String.format("%.1f", GA.I1IllIIlI1lI1111IllI().IIIl1lIl1I1111llIlI1IIlIlI(var5));
      }

      long var9 = System.currentTimeMillis();
      long var7 = AutoWardenManager.lIllI1llllIII1(var1);
      return "вижу "
         + (var3 != null)
         + " | "
         + AutoWardenManager.l111IlI1IIIl11I1II1l1l(var1)
         + (AutoWardenManager.lll111IIIlI1Il1l1Ill1Il1l(var1) ? " (голограмма)" : "")
         + String.format(" ценн %.2f", AutoWardenManager.lIll1Il1lll111l11l1I1llllI(var1, var9))
         + " | обнов "
         + (var7 > 0L ? (var7 - var9) / 1000L + " сек" : "-")
         + " | дист "
         + (int)Math.sqrt(var2.squaredDistanceTo(Vec3d.ofCenter(var1)))
         + " | угол "
         + var4;
   }

   private void IlI11II1l1Ill1lllIl1(boolean var1) {
      this.ll1IIII11lIllI11l11IIllIIllI();
      if (this.lI1ll1l1llIl == null || GC.player.age - this.llIl11l1lIl1II11l11I > 100) {
         this.lI1ll1l1llIl = GC.player.getEntityPos();
      }

      this.llIl11l1lIl1II11l11I = GC.player.age;
      long var2 = System.currentTimeMillis();
      boolean var4 = this.llll11ll1Ill1llIIlI1III1I() || this.lIl11IllIIlI1lllIlIl1ll.II1l11Il1I1I(5000L);
      long var5 = var4 ? 600L : 1500L;
      boolean var7 = this.Il1Ill1IIlll11 != null && this.lllI1I11lll11ll11Il1 < this.Il1Ill1IIlll11.size();
      IIIIIIlIll1I1II1lIlI.l1I1IlllIlI var8 = this.l11l1IIl1II1I1I11IlIl.l1II1Il1l1llIll11();
      if (var8 != null && var2 - this.I1l1lIIIl1llIl1 > 400L) {
         this.I1l1lIIIl1llIl1 = var2;
         this.IIllI1IIll1l11l11I1IIIII1 = var2;
         List var9 = this.lI11llI1IlIl1I11IlIl1l
            .II1Il11l111II11IIl(
               GC.player.getBlockPos(),
               List.of(),
               new IlIl11llIl1l11l111IIlllllI.II1Il11l111II11IIl(
                  List.of(), List.of(), false, this.l1ll11lIl(), null, this.IIIIIl1I1l1Il1ll11(), true, var8.Ill1l1lI11Ill(), null, 0.0, true
               )
            );
         if (!var9.isEmpty()) {
            this.I1111lIlll1lI11IIl(
               "заряд удара в "
                  + (int)var8.I1II1lI1I1IlI()
                  + " бл. — уклоняюсь к "
                  + ((BlockPos)var9.getLast()).toShortString()
                  + " ("
                  + this.lI11llI1IlIl1I11IlIl1l.lllI1l1111IIIl1lII1IIlIIl()
                  + ")"
            );
            this.Il1II11Ill1Il11l1llIl11lIIIIl(var9);
            return;
         }
      }

      boolean var29 = var7 && !GC.player.isOnGround() && !GC.player.isClimbing();
      if (!var29 && var2 >= this.lll1ll1l1Il111l11Il1l1l1IIll && (var2 - this.IIllI1IIll1l11l11I1IIIII1 > var5 || this.Il1Ill1IIlll11 != null && !var7)) {
         List var10 = this.Il1IIIllIIll111I1llIl11Il();
         this.IIllI1IIll1l11l11I1IIIII1 = var2;
         boolean var11 = this.llll11ll1Ill1llIIlI1III1I()
            || AutoWardenManager.lIl111lllIlIl()
               && (this.llIlIl1lIl1l1 == AutoWarden.l1IIl11lI.l1I11lllI1 || this.llIlIl1lIl1l1 == AutoWarden.l1IIl11lI.IlIIll1lIl1IlI1l1III);
         ArrayList var12 = new ArrayList();
         double var13 = var1 ? 110.0 : 80.0;

         for (BlockPos var16 : AutoWardenManager.I11I1l1111I111_R1()) {
            if (Vec3d.ofCenter(var16).squaredDistanceTo(GC.player.getEntityPos()) < var13 * var13) {
               var12.add(Vec3d.ofCenter(var16));
            }
         }

         BlockPos var34 = this.Il1Ill1IIlll11 != null && !this.Il1Ill1IIlll11.isEmpty() ? this.Il1Ill1IIlll11.getLast() : null;
         IlIl11llIl1l11l111IIlllllI.II1Il11l111II11IIl var36 = new IlIl11llIl1l11l111IIlllllI.II1Il11l111II11IIl(
            var12,
            List.copyOf(this.lIl1IIllIlI11llI1),
            var11,
            this.l1ll11lIl(),
            var34,
            this.IIIIIl1I1l1Il1ll11(),
            var4,
            null,
            this.lI1ll1l1llIl,
            var1 ? 0.6 : 0.25,
            !var1 && (this.l1l1llIIIlII11ll() || this.llll11ll1Ill1llIIlI1III1I())
         );
         List var17 = var10.isEmpty() && !var11 && !var1 ? List.of() : this.lI11llI1IlIl1I11IlIl1l.II1Il11l111II11IIl(GC.player.getBlockPos(), var10, var36);
         if (!var17.isEmpty()) {
            if (this.Il1Ill1IIlll11 == null) {
               this.I1111lIlll1lI11IIl(
                  "бегу своим маршрутом: "
                     + var17.size()
                     + " шагов к "
                     + ((BlockPos)var17.getLast()).toShortString()
                     + " ("
                     + this.lI11llI1IlIl1I11IlIl1l.lllI1l1111IIIl1lII1IIlIIl()
                     + ")"
               );
            }

            this.Il1II11Ill1Il11l1llIl11lIIIIl(var17);
            return;
         }

         if (this.IIIll1l11I() && this.Il1Ill1IIlll11 != null) {
            this.I1111lIlll1lI11IIl("маршрут не нашёлся (" + this.lI11llI1IlIl1I11IlIl1l.lllI1l1111IIIl1lII1IIlIIl() + ")");
         }

         this.Il1Ill1IIlll11 = null;
      }

      if (this.Il1Ill1IIlll11 == null) {
         if (var1) {
            this.l1llII1lIl = false;
         } else {
            List var30 = this.IlIIllllllIlII1IIllIlIIllIl();
            if (var30.isEmpty()) {
               this.l1llII1lIl = false;
               this.lll1ll1l1Il111l11Il1l1l1IIll = 0L;
            } else {
               String var31 = I1II1Il1I1ll11Il1I1llI11(var30);
               boolean var32 = AutoWardenManager.lIl111lllIlIl()
                  && (this.llIlIl1lIl1l1 == AutoWarden.l1IIl11lI.l1I11lllI1 || this.llIlIl1lIl1l1 == AutoWarden.l1IIl11lI.IlIIll1lIl1IlI1l1III);
               double var33 = !this.llll11ll1Ill1llIIlI1III1I() && !var32 ? 22.0 : 40.0;
               if (this.l11IlII1I1II1IlIlI1lIllI1llI1 != null
                  && var31.equals(this.l11IlII1I1II1IlIlI1lIllI1llI1)
                  && !this.lIIl11lIl11l1l1lI11I1111I11()
                  && var2 - this.IllII1llllllIIIIIll1 > 800L) {
                  var33 = Math.min(Math.max(var33, this.lI1ll111llllI11lI111l1IlI1II1) + 8.0, 64.0);
               }

               boolean var35 = this.l11IlII1I1II1IlIlI1lIllI1llI1 == null
                  || !this.lIIl11lIl11l1l1lI11I1111I11() && var2 - this.IllII1llllllIIIIIll1 > 800L
                  || !var31.equals(this.l11IlII1I1II1IlIlI1lIllI1llI1) && var2 - this.IllII1llllllIIIIIll1 > 4000L
                  || var33 != this.lI1ll111llllI11lI111l1IlI1II1;
               if (var35) {
                  this.l11IlII1I1II1IlIlI1lIllI1llI1 = var31;
                  this.IllII1llllllIIIIIll1 = var2;
                  this.lI1ll111llllI11lI111l1IlI1II1 = var33;
                  this.lIlII1I1ll1 = null;
                  this.I1111lIlll1lI11IIl("убегаю от " + var30.size() + " угроз на " + (int)var33 + " блоков");
                  BaritoneAPI.getProvider().getPrimaryBaritone().getCustomGoalProcess().setGoalAndPath(new GoalRunAway(var33, var30.toArray(BlockPos[]::new)));
               }

               this.l1llII1lIl = !this.l1llII1IIl1I1lIll1() && var2 - this.IllII1llllllIIIIIll1 > 600L;
               if (this.l1llII1lIl) {
                  Vec3d var37 = GC.player.getEntityPos();
                  double var38 = 0.0;
                  double var19 = 0.0;

                  for (BlockPos var22 : var30) {
                     double var23 = var37.x - (var22.getX() + 0.5);
                     double var25 = var37.z - (var22.getZ() + 0.5);
                     double var27 = Math.max(1.0, var23 * var23 + var25 * var25);
                     var38 += var23 / var27;
                     var19 += var25 / var27;
                  }

                  this.IlIl1l11I1Il1lIlIIIIlIl1I1lI = (float)Math.toDegrees(Math.atan2(-var38, var19));
               }
            }
         }
      }
   }

   private void lI1lIIlIIll1(boolean var1) {
      this.l11l1IIl1II1I1I11IlIl.Il1l1lI1Il1I1l1lll();
      this.llll1llIllIIllI1llll1I1I();
      AutoWarden.I1lIIII1III1lIlIl1l var2 = this.l1lIl11II1lII1l1I;
      this.l1lIl11II1lII1l1I = null;
      if (var2.l1l1IlII1IIll1l11II1lIIIIlI1ll) {
         this.Ill111IlI11l(var2.IIl1II1I1II11, var2.llII1lll1llI1I11IlIllIlI11I, 2);
      } else {
         GC.player.getInventory().setSelectedSlot(var2.IIl1II1I1II11);
      }

      this.l1IlII1I1l11IlIlllllI11l = var1 ? this.CloudSocial(8, 16) : this.CloudSocial(20, 35);
   }

   private void Ill11lIl1lll111llll1II11() {
      boolean var1 = this.lIl111I1llll1IlIlllIlI1I() >= 0 && AutoWardenManager.lIl111I1llll1IlIlllIlI1I() != this.lIl111I1llll1IlIlllIlI1I();
      if (var1
         && AutoWardenManager.lII1l111lIl1I11IIIl11lIlI()
         && (this.llll11ll1Ill1llIIlI1III1I() || AutoWardenManager.lIl111lllIlIl())) {
         this.lIlll1llI1l11I1ll11llIll111I();
      }

      if (var1 && !AutoWardenManager.lIl111lllIlIl() && GC.player.age > 5) {
         this.lI1llIl1lllIl111Il11l(this.lIl111I1llll1IlIlllIlI1I());
      }

      if (this.IIlIll1I11llIII11lII11l1111Ill()) {
         if (this.homeless.isEnabled()) {
            this.l1I1III1lI();
            return;
         }

         this.I11llI1IIlIIlIll1lll();
         if (!I111Ill1lIllIIIl.IllI1l1l1(AutoWarden.class) || !this.I1lIll1II111I11I111I11ll11I.isEmpty()) {
            return;
         }

         boolean var2 = System.currentTimeMillis() < this.I1l1l1I111II1l11I1l1llI1;
         if (var2 && this.Il1IIl1l1llIl() >= 32) {
            this.notify("И склад, и инвентарь полны — AutoWarden выключен");
            this.setToggled(false);
            return;
         }

         this.II1Il11l111II11IIl(this.l111lI1IIIlIlllIl1l1IlI() && !var2, true, AutoWarden.l1IIl11lI.I1IlI1lIllI1lI11llIll);
      }
   }

   private boolean II1Il11l111II11IIl() {
      return false;
   }

   @EventTarget
   public void onChatReceive(ChatReceiveEvent var1) {
      if (GC.player != null && var1.I1I1111111I1l1lIll11() != null) {
         String var2 = var1.I1I1111111I1l1lIll11().getString();
         if (var2.contains("Помянем. Вы погибли")) {
            int var3 = AutoWardenManager.lIl111I1llll1IlIlllIlI1I();
            this.IIIl11lll1III11lII1ll1I1 = null;
            this.lIllIllllII1llll = null;
            this.IlIll1111I1l11lI1llII = null;
            int var4 = var2.indexOf("Вас убил ");
            if (var4 >= 0) {
               String var5 = var2.substring(var4 + "Вас убил ".length());
               String var6 = var5.split("[,\\s]", 2)[0].trim();
               this.lIl11IllIIlI1lllIlIl1ll.IIIIIIlIll1I1II1lIlI(var6);
               this.I1111lIlll1lI11IIl("убил " + var6 + " — запомнил");
            }

            long var10 = System.currentTimeMillis();
            long var7 = this.II1l1l1l11111ll1ll1l();
            if (var3 >= 0) {
               if (var7 > 0L) {
                  this.lllIl1l1l1Il1III1lI1IllI1II.merge(var3, var10 + var7, Math::max);
               }

               this.I1I11IlI1I1I11I.put(var3, var10);
               this.IlIIlllII1I11IIlIlI = var3;
               this.ll1lIlllIIII1l1ll1lII111 = var10 + var7;
            }

            boolean var9 = this.IIIl1l1l1lI11II(var3) >= 0 && this.IIIl1l1l1lI11II(var3) != var3;
            if (!var9 && var7 > 0L) {
               this.notify(
                  "Умер на "
                     + var3
                     + " — "
                     + var7 / 1000L
                     + " сек туда не возвращаюсь (КД на анархию). Чтобы не ждать, добавь ещё анархию с городом Вардена: .warden add <номер>"
               );
            }

            if (this.homeless.isEnabled()) {
               if (var9) {
                  this.IlI11llll1l1II11I1I1l = this.l1IlIII1IlI1I1ll1lII11llIlll().indexOf(this.IIIl1l1l1lI11II(var3));
               }

               this.I1111lIlll1lI11IIl("погиб на " + var3 + (var9 ? ", перехожу на другую" : ", пережду паузу и вернусь"));
               this.llIlIl1lIl1l1 = AutoWarden.l1IIl11lI.l1lIl1IlIl1ll11ll1lI1II1I;
            } else {
               this.I1111lIlll1lI11IIl("погиб на " + var3 + ", ухожу домой");
               this.llIlIl1lIl1l1 = AutoWarden.l1IIl11lI.IlIIll1lIl1IlI1l1III;
            }
         }
      }
   }

   private boolean IIlI11Il11l() {
      return !GC.world.getBlockState(GC.player.getBlockPos()).isIn(BlockTags.CANDLES)
            && !GC.world.getBlockState(GC.player.getBlockPos().down()).isIn(BlockTags.CANDLES)
         ? !this.IlI1IllIllI1Il11l11I1Il11Il1()
            && this.llIlIl1lIl1l1 == AutoWarden.l1IIl11lI.l1lIl1IlIl1ll11ll1lI1II1I
            && AutoWardenManager.lII1l111lIl1I11IIIl11lIlI()
            && GC.currentScreen == null
            && !this.Ill1IlI1IlIll1l11I1lIllI1lI()
            && !this.ll1I1l1ll111111lllI1lI()
            && !this.lIIl11lIl11l1l1lI11I1111I11()
            && this.IlI1Il1II11l()
         : true;
   }

   private void lIlll1llI1l11I1ll11llIll111I() {
      this.IlI11II1l1Ill1lllIl1(false);
   }

   private void MojangApi(String var1, long var2) {
      this.II1Il11l111II11IIl(var1, var2, var2 <= 0L);
   }

   private String II11I1Il11Il111l11I1II11I() {
      try {
         IPathingBehavior var1 = BaritoneAPI.getProvider().getPrimaryBaritone().getPathingBehavior();
         IPathExecutor var2 = var1.getCurrent();
         IPath var3 = var2.getPath();
         int var4 = var2.getPosition();
         List var5 = var3.movements();
         IMovement var6 = var4 >= 0 && var4 < var5.size() ? (IMovement)var5.get(var4) : null;
         String var7 = var1.getInProgress().flatMap(var0 -> var0.bestPathSoFar()).map(var0 -> String.valueOf(var0.length())).orElse("нет");
         return "ноги "
            + GC.player.getBlockPos()
            + ", y "
            + GC.player.getY()
            + " | шаг "
            + var4
            + "/"
            + var5.size()
            + (var6 == null ? "" : " " + var6.getClass().getSimpleName() + " " + var6.getSrc() + " → " + var6.getDest())
            + " | конец пути "
            + var3.getDest()
            + ", цель достигает: "
            + var3.getGoal().isInGoal(var3.getDest())
            + " | расчёт идёт: "
            + var1.getInProgress().isPresent()
            + ", его лучший кусок: "
            + var7;
      } catch (Throwable var8) {
         return "нет данных (" + var8 + ")";
      }
   }

   public void lI1111lI1IlI1lIllIl1Illl() {
      String var1 = this.ll11lIl11lIlI1.isEmpty() ? "" : String.valueOf(this.ll11lIl11lIlI1.getFirst());
      String var2 = this.ll11lIl11lIlI1.stream().skip(1L).map(String::valueOf).collect(Collectors.joining(", "));
      this.homeAnarchy.setValue(var1);
      this.wardenAnarchies.setValue(var2);
      this.l1I1l1lI1lIllIIIlllll1IIIll = var1 + "|" + var2;
   }

   private int l1IIl11lI(RegistryEntry<StatusEffect> var1) {
      StatusEffectInstance var2 = GC.player.getStatusEffect(var1);
      if (var2 == null) {
         return 0;
      } else {
         return var2.isInfinite() ? Integer.MAX_VALUE : var2.getDuration();
      }
   }

   private static double IlllIl1IIII(ItemStack var0) {
      boolean var1 = var0.hasGlint()
         || var0.isOf(Items.TOTEM_OF_UNDYING)
         || var0.isOf(Items.ELYTRA)
         || var0.isOf(Items.ENCHANTED_GOLDEN_APPLE)
         || var0.isOf(Items.NETHERITE_INGOT)
         || var0.isOf(Items.NETHERITE_SCRAP)
         || var0.isOf(Items.ENCHANTED_BOOK);
      double var2 = Math.min(1.0, var0.getCount() / Math.max(1.0, var0.getMaxCount() / 2.0));
      return (var1 ? 0.8 : 0.35) * Math.max(0.3, var2);
   }

   private String Il1II11Ill1Il11l1llIl11lIIIIl(StringSetting var1) {
      return null;
   }

   private boolean IIlIll1I11llIII11lII11l1111Ill() {
      return this.lIl111I1llll1IlIlllIlI1I() >= 0 && this.lIl111I1llll1IlIlllIlI1I() == AutoWardenManager.lIl111I1llll1IlIlllIlI1I();
   }

   private void II1Il11l111II11IIl(HandledScreen<?> var1) {
      if (this.Ill1IlI1IlIll1l11I1lIllI1lI()) {
         this.Ill11lllIIlI1111I();
      } else {
         int var2 = var1.getScreenHandler().syncId;
         if (this.ll1Il11lll1 != var2) {
            this.ll1Il11lll1 = var2;
            this.I1lIIl1l111lIlI1l1 = 0;
            this.ll1lIll11l1lIIlI1l1IlI = null;
         }

         if (this.ll1lIll11l1lIIlI1l1IlI != null) {
            this.ll1lIll11l1lIIlI1l1IlI.ticks++;
            if (this.I1llIIIll1Il1l1lIlII1lIIl(this.ll1lIll11l1lIIlI1l1IlI.l1l1l1lllll1IlII) <= this.ll1lIll11l1lIIlI1l1IlI.lll1l11llIIl1III11III) {
               if (this.ll1lIll11l1lIIlI1l1IlI.ticks < 3) {
                  return;
               }

               this.ll1lIll11l1lIIlI1l1IlI = null;
               if (++this.I1lIIl1l111lIlI1l1 >= 3) {
                  this.ll1IIII11lIllI11l11IIllIIllI();
                  return;
               }
            } else {
               this.ll1lIll11l1lIIlI1l1IlI = null;
            }
         }

         if (this.lI1I1l11lI11llI1IIIl11lIll1 > 0) {
            this.lI1I1l11lI11llI1IIIl11lIll1--;
         } else {
            Slot var3 = this.II1Il11l111II11IIl(
               var1, false, var1x -> !var1x.isEmpty() && !this.I1I11llII1ll11lII1ll1IllIl111(var1x) && !this.II1ll11lIl1l1I1ll1lllI1l(var1x)
            );
            if (var3 == null) {
               this.ll1IIII11lIllI11l11IIllIIllI();
            } else if (ThreadLocalRandom.current().nextInt(100) < 12) {
               this.lI1I1l11lI11llI1IIIl11lIll1 = 3;
            } else {
               ItemStack var4 = var3.getStack().copy();
               this.ll1lIll11l1lIIlI1l1IlI = new AutoWarden.IllI1l1l1(var4, this.I1llIIIll1Il1l1lIlII1lIIl(var4));
               this.II1Il11l111II11IIl(var1, var3, 0, SlotActionType.QUICK_MOVE);
               this.lI1I1l11lI11llI1IIIl11lIll1 = this.IIlIlll11I1III1IIlIl111111ll(1, 2);
            }
         }
      }
   }

   private boolean IIIlllIl1ll1llIl1Ill1I() {
      return this.homeless.isEnabled()
         ? false
         : this.I11I1IllllIl11l11ll11I1() || l1lII1IllIII.l1I1IIl111Il1l1l(Items.GOLDEN_CARROT) < 3 || this.I1lIIlII1Il1Illl11IIIIlI1();
   }

   private BlockPos IIIl1llll1lIIlI1lIlII1l1lI1III(boolean var1) {
      BlockPos var2 = GC.player.getBlockPos();
      Mutable var3 = new Mutable();

      for (int var4 = -4; var4 <= 4; var4++) {
         for (int var5 = -4; var5 <= 4; var5++) {
            for (int var6 = -4; var6 <= 4; var6++) {
               var3.set(var2.getX() + var4, var2.getY() + var5, var2.getZ() + var6);
               if (GC.world.getBlockState(var3).isOf(Blocks.CHEST) && this.I1Il11lI11lIIll1l(var3) == var1 && GC.world.getBlockState(var3.up()).isAir()) {
                  BlockHitResult var7 = GC.world
                     .raycast(new RaycastContext(GC.player.getEyePos(), Vec3d.ofCenter(var3), ShapeType.COLLIDER, FluidHandling.NONE, GC.player));
                  if (var7.getBlockPos().equals(var3)) {
                     return var3.toImmutable();
                  }
               }
            }
         }
      }

      return null;
   }

   private void IllI1IIll11IIIll1lIIl1Ill1IIl() {
      long var1 = System.currentTimeMillis();
      boolean var3 = AutoWardenManager.lIl111lllIlIl();
      boolean var4 = this.lIl11IllIIlI1lllIlIl1ll.II1l11Il1I1I(3000L);
      boolean var5 = this.llIlIl1lIl1l1 == AutoWarden.l1IIl11lI.l1lIl1IlIl1ll11ll1lI1II1I
         || this.llIlIl1lIl1l1 == AutoWarden.l1IIl11lI.I1IlI1lIllI1lI11llIll
         || this.llIlIl1lIl1l1 == AutoWarden.l1IIl11lI.l1I11lllI1 && this.llI11llllI1ll11ll1;
      int var6 = this.ll1II11lII11IIlII1l1I1II11() + (!this.homeless.isEnabled() && this.I11l1IlII1lIIl1lI1IlII111() > 0 ? 1 : 0);
      if (var4) {
         String var7 = "бьют" + (this.lIl11IllIIlI1lllIlIl1ll.Il1lIII1I1() == null ? "" : " (" + this.lIl11IllIIlI1lllIlIl1ll.Il1lIII1I1() + ")");
         if (!this.llll11ll1Ill1llIIlI1III1I()) {
            this.I1111lIlll1lI11IIl("паника: " + var7 + ", несём " + var6);
         }

         this.I11II1III1II1ll11IlI1 = var1 + 8000L;
         if (var5 && (var6 > 0 || !var3)) {
            this.II1Il11l111II11IIl(var7 + (var6 > 0 ? " — уношу " + var6 : ""), 60000L, false);
         }
      }
   }

   private void Il1II11Ill1Il11l1llIl11lIIIIl(List<BlockPos> var1) {
      if (this.Il1Ill1IIlll11 == null) {
         this.Ill11lllIIlI1111I();
      }

      this.Il1Ill1IIlll11 = var1;
      this.lllI1I11lll11ll11Il1 = 0;
      Vec3d var2 = GC.player.getEntityPos();
      double var3 = Double.MAX_VALUE;

      for (int var5 = 0; var5 < Math.min(4, var1.size()); var5++) {
         BlockPos var6 = (BlockPos)var1.get(var5);
         double var7 = Math.pow(var6.getX() + 0.5 - var2.x, 2.0) + Math.pow(var6.getZ() + 0.5 - var2.z, 2.0);
         if (var7 < var3 && Math.abs(var6.getY() - var2.y) < 1.3) {
            var3 = var7;
            this.lllI1I11lll11ll11Il1 = var5;
         }
      }

      this.l1llII1lIl = false;
   }

   private BlockPos lIIl11l111lIIl1ll(BlockPos var1, int var2) {
      double var3 = GC.player.getBlockInteractionRange() + 0.4;
      double var5 = var3 * var3;
      Vec3d var7 = Vec3d.ofCenter(var1);
      BlockPos var8 = null;
      double var9 = Double.MAX_VALUE;

      for (int var11 = -var2; var11 <= var2; var11++) {
         for (int var12 = -var2; var12 <= var2; var12++) {
            for (int var13 = -var2; var13 <= 1; var13++) {
               BlockPos var14 = var1.add(var11, var13, var12);
               double var15 = Vec3d.ofCenter(var14).squaredDistanceTo(var7);
               if (!var14.equals(var1) && !(var15 >= var9) && !(var15 > var5) && this.lIllll1l1II1Il1Il(var14) && this.l1I1IlllIlI(var14, var1)) {
                  var9 = var15;
                  var8 = var14;
               }
            }
         }
      }

      return var8;
   }

   private boolean I1llIllI1lll() {
      boolean var1 = this.bold();

      for (IIIIIIlIll1I1II1lIlI.l1I1IlllIlI var3 : this.l11l1IIl1II1I1I11IlIl.lIIlllI1lIlIlIIlII()) {
         if (var3.I1II1lI1I1IlI() <= 9.0 || !var1 && var3.I1II1lI1I1IlI() <= 18.0 && var3.lI1l1llI11lI11Il1llI11I() >= 25) {
            return true;
         }
      }

      return false;
   }

   private boolean llll11ll1Ill1llIIlI1III1I() {
      return System.currentTimeMillis() < this.I11II1III1II1ll11IlI1 && AutoWardenManager.lII1l111lIl1I11IIIl11lIlI();
   }

   private void II11I11II1() {
      if (!this.I1lIll1II111I11I111I11ll11I.isEmpty()) {
         if (++this.lIIIIll1IIIIllIIl1lI1l1II > 60 || !(GC.player.currentScreenHandler instanceof PlayerScreenHandler)) {
            this.I1lIll1II111I11I111I11ll11I.clear();
         } else if (this.IIII1l11lII1I1 > 0) {
            this.IIII1l11lII1I1--;
         } else if (this.I1I11lI11lI > 0) {
            this.I1I11lI11lI--;
         } else {
            AutoWarden.l1I1IlllIlI var1 = this.I1lIll1II111I11I111I11ll11I.get(0);
            int var2;
            int var3;
            if (var1.ll1l11IlII() < 9 && var1.llIlllIII1I1Il1Il1I1II111() < 9) {
               if (var1.ll1l11IlII() == var1.llIlllIII1I1Il1Il1I1II111()) {
                  this.l1I11lII11l1lIllllll1l();
                  return;
               }

               var2 = var1.ll1l11IlII() + 36;
               var3 = var1.llIlllIII1I1Il1Il1I1II111();
            } else if (var1.llIlllIII1I1Il1Il1I1II111() < 9) {
               var2 = var1.ll1l11IlII();
               var3 = var1.llIlllIII1I1Il1Il1I1II111();
            } else {
               if (var1.ll1l11IlII() >= 9) {
                  this.l1I11lII11l1lIllllll1l();
                  return;
               }

               var2 = var1.llIlllIII1I1Il1Il1I1II111();
               var3 = var1.ll1l11IlII();
            }

            if (GC.player.playerScreenHandler.getCursorStack().isEmpty()) {
               boolean var4 = GC.player.isSprinting();
               GC.options.sprintKey.setPressed(false);
               GC.player.setSprinting(false);
               PlayerInput var5 = GC.player.lastPlayerInput;
               if (!var4 && !this.Ill1IlI1IlIll1l11I1lIllI1lI() && !var5.forward() && !var5.backward() && !var5.left() && !var5.right() && !var5.jump()) {
                  GC.interactionManager.clickSlot(GC.player.playerScreenHandler.syncId, var2, var3, SlotActionType.SWAP, GC.player);
                  this.I1I11lI11lI = this.IIlIlll11I1III1IIlIl111111ll(2, 4);
                  this.l1I11lII11l1lIllllll1l();
               }
            }
         }
      }
   }

   public static final class I1lIIII1III1lIlIl1l {
      final int llII1lll1llI1I11IlIllIlI11I;
      final int IIl1II1I1II11;
      boolean I1l111l1l1l11l;
      boolean l11II1Il1IlIIIll1III;
      boolean l1l1IlII1IIll1l11II1lIIIIlI1ll;
      int lIlll1lI1Ill1l11IIlllI11111lI;
      int ticks;
      private static final int __avt = 0;

      I1lIIII1III1lIlIl1l(int var1, int var2) {
         this.llII1lll1llI1I11IlIllIlI11I = var1;
         this.IIl1II1I1II11 = var2;
      }

      private static int __aetherealVaultGate() {
         return 0;
      }
   }

   public static final class II1Il11l111II11IIl {
      private final Vec3d ll1l1l1lllIII1;
      private final double l1lI11I1Il111ll111l1l11I11Ill;
      private final long IIlI11ll11IlIII;
      private static final int __avt = 23070;

      public Vec3d Ill1l1lI11Ill() {
         return this.ll1l1l1lllIII1;
      }

      public long I1Il1l1IlllII1llI11I1II1() {
         return this.IIlI11ll11IlIII;
      }

      private II1Il11l111II11IIl(Vec3d var1, double var2, long var4) {
         this.ll1l1l1lllIII1 = var1;
         this.l1lI11I1Il111ll111l1l11I11Ill = var2;
         this.IIlI11ll11IlIII = var4;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "pos=" + this.ll1l1l1lllIII1 + ", " + "radius=" + this.l1lI11I1Il111ll111l1l11I11Ill + ", " + "until=" + this.IIlI11ll11IlIII + "]";
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.ll1l1l1lllIII1, this.l1lI11I1Il111ll111l1l11I11Ill, this.IIlI11ll11IlIII);
      }

      public double lIllI11ll1() {
         return this.l1lI11I1Il111ll111l1l11I11Ill;
      }

      private Vec3d Illgll() {
         return null;
      }
   }

   public static final class IllI1l1l1 {
      final ItemStack l1l1l1lllll1IlII;
      final int lll1l11llIIl1III11III;
      int ticks;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }

      IllI1l1l1(ItemStack var1, int var2) {
         this.l1l1l1lllll1IlII = var1;
         this.lll1l11llIIl1III11III = var2;
      }
   }

   public static final class l1I1IlllIlI {
      private final int lllllIlI1l1l11II1I1I1;
      private final int I1Ill111l;
      private final int ll11I11lI1llll1l1lIlll11l1lIII;
      private static final int __avt = 23070;

      private l1I1IlllIlI(int var1, int var2, int var3) {
         this.lllllIlI1l1l11II1I1I1 = var1;
         this.I1Ill111l = var2;
         this.ll11I11lI1llll1l1lIlll11l1lIII = var3;
      }

      public int llIlllIII1I1Il1Il1I1II111() {
         return this.I1Ill111l;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public int ll1l11IlII() {
         return this.lllllIlI1l1l11II1I1I1;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.lllllIlI1l1l11II1I1I1, this.I1Ill111l, this.ll11I11lI1llll1l1lIlll11l1lIII);
      }

      public int IlIII1I1IlIlIIl11lIlI() {
         return this.ll11I11lI1llll1l1lIlll11l1lIII;
      }

      @Override
      public final String toString() {
         return "l1I1IlllIlI[" + "from=" + this.lllllIlI1l1l11II1I1I1 + ", " + "to=" + this.I1Ill111l + ", " + "delay=" + this.ll11I11lI1llll1l1lIlll11l1lIII + "]";
      }
   }

   enum l1IIl11lI {
      IlIIll1lIl1IlI1l1III,
      I1IlI1lIllI1lI11llIll,
      l1lIl1IlIl1ll11ll1lI1II1I,
      l1I11lllI1;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class l1lll11l1l {
      private final Vec3d Il111llI1I11I1llll1lIlII;
      private final boolean IIlIIl1l1Ill1l1l1l11;
      private final long Il1l1l1lIIl1I1llI1llII111I1;
      private static final int __avt = 23070;

      public long at() {
         return this.Il1l1l1lIIl1I1llI1llII111I1;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.Il111llI1I11I1llll1lIlII, this.IIlIIl1l1Ill1l1l1l11, this.Il1l1l1lIIl1I1llI1llII111I1);
      }

      @Override
      public final String toString() {
         return "l1lll11l1l[" + "pos=" + this.Il111llI1I11I1llll1lIlII + ", " + "warden=" + this.IIlIIl1l1Ill1l1l1l11 + ", " + "at=" + this.Il1l1l1lIIl1I1llI1llII111I1 + "]";
      }

      public boolean I1lII1I1Illl11Il1Il11lI1ll11ll() {
         return this.IIlIIl1l1Ill1l1l1l11;
      }

      private boolean toString(Object var1) {
         return false;
      }

      public Vec3d Ill1l1lI11Ill() {
         return this.Il111llI1I11I1llll1lIlII;
      }

      private l1lll11l1l(Vec3d var1, boolean var2, long var3) {
         this.Il111llI1I11I1llll1lIlII = var1;
         this.IIlIIl1l1Ill1l1l1l11 = var2;
         this.Il1l1l1lIIl1I1llI1llII111I1 = var3;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class lIIl11l111lIIl1ll {
      private final String I1llll1Il1II11Ill1ll1ll1;
      private final int lII1Il111Ill11Il1l1lIIll1IIIl;
      private static final int __avt = 23070;

      public int ll1I1IllIII111l1lllIIll() {
         return this.lII1Il111Ill11Il1l1lIIll1IIIl;
      }

      public String text() {
         return this.I1llll1Il1II11Ill1ll1ll1;
      }

      @Override
      public final String toString() {
         return "lIIl11l111lIIl1ll[" + "text=" + this.I1llll1Il1II11Ill1ll1ll1 + ", " + "status=" + this.lII1Il111Ill11Il1l1lIIll1IIIl + "]";
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.I1llll1Il1II11Ill1ll1ll1, this.lII1Il111Ill11Il1l1lIIll1IIIl);
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private lIIl11l111lIIl1ll(String var1, int var2) {
         this.I1llll1Il1II11Ill1ll1ll1 = var1;
         this.lII1Il111Ill11Il1l1lIIll1IIIl = var2;
      }
   }
}
