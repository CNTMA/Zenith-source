package org.zenith.client.modules.impl.combat;

import com.darkmagician6.eventapi.EventTarget;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import lombok.Generated;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.TntEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.entity.projectile.TridentEntity;
import net.minecraft.entity.vehicle.TntMinecartEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.common.CommonPongC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientTickEndC2SPacket;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInputC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.network.packet.s2c.play.DeathMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityDamageS2CPacket;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.network.packet.s2c.play.ExplosionS2CPacket;
import net.minecraft.network.packet.s2c.play.HealthUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.InventoryS2CPacket;
import net.minecraft.network.packet.s2c.play.ScreenHandlerSlotUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.SetPlayerInventoryS2CPacket;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.zenith.I11ll1I1lI;
import org.zenith.ModuleInfo;
import org.zenith.I1Illl111l11Illl1Il111;
import org.zenith.ModuleCategory;
import org.zenith.II1ll11lIl1l1I1ll1lllI1l;
import org.zenith.IIIII1111111I11l1l1I1l1I1lI1l;
import org.zenith.ListSetting;
import org.zenith.IlI11lIIlIl1Il1I1lI;
import org.zenith.NumberSetting;
import org.zenith.IllIlII1l1IIII11lllll1III1;
import org.zenith.Module;
import org.zenith.l1lII1IllIII;
import org.zenith.BooleanSetting;
import org.zenith.PostRenderTickEvent;
import org.zenith.lIllI1llllIII1;
import org.zenith.PlayerInputEvent;
import org.zenith.ll1lI111IIIIIIIlIl11I11II;
import org.zenith.PacketEvent;
import org.zenith.client.modules.impl.misc.InventorySetting;

@ModuleInfo(name = "AutoTotem", category = ModuleCategory.COMBAT, description = "module.autototem.description")
public final class AutoTotem extends Module {
   public static final AutoTotem l1ll11lllIlIlll1l11I1II1lll = new AutoTotem();
   private final NumberSetting healthSetting = new NumberSetting(
      "module.autoTotem.healthSetting", 4.0F, 2.0F, 20.0F, 0.5F, "module.autoTotem.healthSetting.desc", "hp"
   );
   private final NumberSetting elytraHealthSetting = new NumberSetting(
      "module.autoTotem.elytraHealthSetting", 4.0F, 2.0F, 20.0F, 0.5F, "module.autoTotem.elytraHealthSetting.desc", "hp"
   );
   private final ListSetting IIllIII1II = ListSetting.II1Il11l111II11IIl(
      "module.autoTotem.triggerSetting",
      "module.autoTotem.triggerSetting.desc",
      List.of(
         "module.autoTotem.triggerCrystal",
         "module.autoTotem.triggerTNT",
         "module.autoTotem.trident",
         "module.autoTotem.minecartTNT",
         "module.autoTotem.triggerPotential",
         "module.autoTotem.triggerCrystalAura",
         "module.autoTotem.triggerCombat"
      )
   );
   private final NumberSetting combatRange = new NumberSetting(
      "module.autoTotem.combatRange",
      10.0F,
      3.0F,
      30.0F,
      1.0F,
      "module.autoTotem.combatRange.desc",
      "b",
      () -> this.IIllIII1II.EmoteManager(6),
      null
   );
   private final NumberSetting crystalMargin = new NumberSetting(
      "module.autoTotem.crystalMargin",
      2.0F,
      0.0F,
      10.0F,
      0.5F,
      "module.autoTotem.crystalMargin.desc",
      "hp",
      () -> this.IIllIII1II.EmoteManager(0)
         || this.IIllIII1II.EmoteManager(4)
         || this.IIllIII1II.EmoteManager(5),
      null
   );
   private final BooleanSetting anyCrystal = new BooleanSetting("module.autoTotem.anyCrystal", "module.autoTotem.anyCrystal.desc", false);
   private final NumberSetting TNTRangeSetting = new NumberSetting(
      "module.autoTotem.TNTRangeSetting",
      8.0F,
      0.0F,
      50.0F,
      4.0F,
      "module.autoTotem.TNTRangeSetting.desc",
      "b",
      () -> this.IIllIII1II.EmoteManager(1),
      null
   );
   private final NumberSetting tridentRangeSetting = new NumberSetting(
      "module.autoTotem.tridentRangeSetting",
      8.0F,
      0.0F,
      50.0F,
      4.0F,
      "module.autoTotem.tridentRangeSetting.desc",
      "b",
      () -> this.IIllIII1II.EmoteManager(2),
      null
   );
   private final BooleanSetting predictSetting = new BooleanSetting("module.autoTotem.predictSetting", "module.autoTotem.predictSetting.desc", false);
   private final NumberSetting predictTicksSetting = new NumberSetting(
      "module.autoTotem.predictTicksSetting",
      10.0F,
      1.0F,
      40.0F,
      1.0F,
      "module.autoTotem.predictTicksSetting.desc",
      "t",
      this.predictSetting::isEnabled,
      null
   );
   private final NumberSetting time = new NumberSetting(
      "module.autoTotem.time", 300.0F, 0.0F, 2000.0F, 100.0F, "module.autoTotem.time.desc", "ms"
   );
   private final BooleanSetting hotbarTotems = new BooleanSetting("module.autoTotem.hotbarTotems", "module.autoTotem.hotbarTotems.desc", true);
   private final ListSetting keepSlots = new ListSetting("module.autoTotem.keepSlots", "module.autoTotem.keepSlots.desc");
   private final ListSetting.II1Il11l111II11IIl l1llI1lII = new ListSetting.II1Il11l111II11IIl(
      this.keepSlots, "module.autoTotem.keepCrystals", true
   );
   private final ListSetting.II1Il11l111II11IIl IIII1IIl1111l1II1ll111Il1lI = new ListSetting.II1Il11l111II11IIl(
      this.keepSlots, "module.autoTotem.keepObsidian", true
   );
   private final ListSetting.II1Il11l111II11IIl IllIl111IIlIIIlII = new ListSetting.II1Il11l111II11IIl(
      this.keepSlots, "module.autoTotem.keepAnchors", true
   );
   private final ListSetting.II1Il11l111II11IIl Il1IIlllI1I1I1lI1 = new ListSetting.II1Il11l111II11IIl(
      this.keepSlots, "module.autoTotem.keepGlowstone", true
   );
   private final ListSetting.II1Il11l111II11IIl Il1I1l1I111IIl1 = new ListSetting.II1Il11l111II11IIl(
      this.keepSlots, "module.autoTotem.keepPickaxe", true
   );
   private final ListSetting.II1Il11l111II11IIl IIlI1l1lII11lIl11I111I1 = new ListSetting.II1Il11l111II11IIl(
      this.keepSlots, "module.autoTotem.keepSword", false
   );
   private final ListSetting.II1Il11l111II11IIl I1IlIl1lIII1l = new ListSetting.II1Il11l111II11IIl(
      this.keepSlots, "module.autoTotem.keepGapples", false
   );
   private final ListSetting.II1Il11l111II11IIl l1IlI1111ll = new ListSetting.II1Il11l111II11IIl(
      this.keepSlots, "module.autoTotem.keepPearls", false
   );
   private final ListSetting.II1Il11l111II11IIl llll1l1I111IlI = new ListSetting.II1Il11l111II11IIl(
         this.keepSlots, "module.autoTotem.keepWebs", false
      )
      .lIll1llIlIll11();
   private final NumberSetting hotbarCount = new NumberSetting(
      "module.autoTotem.hotbarCount", 3.0F, 1.0F, 9.0F, 1.0F, "module.autoTotem.hotbarCount.desc", "", this.hotbarTotems::isEnabled, null
   );
   private final BooleanSetting mainHand = new BooleanSetting("module.autoTotem.mainHand", "module.autoTotem.mainHand.desc", true);
   private static final int II1IIIlllll1IIllIlI1ll1I = 45;
   private static final int II1l1Il1Il11lI1ll1lIl = 40;
   private Slot l11I11l1l11lll1llIlIIIIl = null;
   private IlI11lIIlIl1Il1I1lI lIlIlIIII1IIlI1II1Ill1l11 = new IlI11lIIlIl1Il1I1lI();
   private int lI1llII1Ill11ll = Integer.MIN_VALUE;
   private volatile Boolean ll1IllIlIl1ll11l1l1II1Il1;
   private static final int lll11Illl111l11IIIll111Ill1l1I = 3;
   private static final int l1lI1l1I1I = 10;
   private int IIIllI1IllI = Integer.MIN_VALUE;
   private int l1lIll11lII1IllIl1111 = Integer.MIN_VALUE;
   private int IllIllI1I1111lIll11IIlI = Integer.MIN_VALUE;
   private int IlI1l1III1I = -1;
   private volatile boolean l1l1lI11I1I1ll1IIlI;
   private volatile boolean I11I11IlI1ll;
   private volatile int l1IIl1IIl1lIlll;
   private int lllIIlIII11 = Integer.MIN_VALUE;
   private final Deque<AutoTotem.II1Il11l111II11IIl> ll1l1l11l111I11 = new ArrayDeque<>();
   private float I1IIIII111lIlIIIIl1IIl1I1II = Float.NaN;
   private int llIIIIIIIll11IIlIIlI1111ll1II = -1;
   private final I11ll1I1lI ll1I111IIII1lIlll1lI1I11II = new I11ll1I1lI();
   private volatile boolean lI1I11II1lI11I11II1llII;
   private volatile int l1llIl11lll = Integer.MIN_VALUE;
   private volatile float I1IIIl1ll1I11lllII1I11lII;
   private float II1lIlllII1II1l1lIlI1I;
   private int I11I1lIlII11 = Integer.MIN_VALUE;
   private int l1l1IIIIIlI1llIl1 = Integer.MIN_VALUE;
   private Item I11IlIll1I1l1;
   private int lI1l1IlIIIII11IIll111lll = -1;
   private int I1I1lIll1lI1III1IIII1lIII = Integer.MIN_VALUE;
   private final Map<Item, Integer> l1I1I1IlI1l = new HashMap<>();
   private static final int llIl1lI1IIIIlllI1l1l = 10;
   private boolean lI1lI1lI1IllIIl1IllIl1Il;
   private boolean I1l11IlIllllIIlIIl1lI1I1ll1;
   private int llIlI1lI11II1l = Integer.MIN_VALUE;
   private float IIlIlI1Ill11l111Il11llI1lIIIll;
   private static final double l11lIIII1l1l1l11I1IlII = 14.0;
   private static final float I1I1IIl1IlI1 = 1.0F;
   private boolean l11III1lI1I111lI1IlI;
   private boolean IlII11I1IlII1IlIllIlIlIIl1I1l;
   private boolean II11I1l1Ill1II1lI1lI1I1;
   private boolean lIllI1IIlI1ll;
   private int l1Ill1111IllII1llI11 = Integer.MIN_VALUE;
   private PlayerInput llI1II1llIll1l1llll11II;
   private boolean II1lI1llI1II11I1I1;
   private volatile boolean dirty;
   private int llll11111lll = Integer.MIN_VALUE;
   private static final int I1l1ll1I1l11I1II11I11lI111I11 = 20;
   private boolean I1ll1111IIII1ll1I;
   private int llI1I1llIIII1I1I1 = -1;
   private int IIlII1I1I1lII11lII11Il1l = -1;
   private int l1l1I11l111IlII1IlllI1 = Integer.MIN_VALUE;
   private volatile int l1lllI1l1IIll = -1;
   private volatile int l1lI1IlI11IlllIlI1IlIIl1 = Integer.MIN_VALUE;
   private static final int __avt = __aetherealVaultGate();

   @Generated
   public Item ll1IIIl1111lll() {
      return this.I11IlIll1I1l1;
   }

   @Generated
   public int lIIIlllIIl1l11ll() {
      return this.llll11111lll;
   }

   @Generated
   public int II1lI1I11llII111l11llI() {
      return this.lI1llII1Ill11ll;
   }

   public boolean Ill1111IIlII1111llII1Il1() {
      return this.l1l1lI11I1I1ll1IIlI;
   }

   private int I1111llIIIl1I11lII() {
      if (GC.getNetworkHandler() == null) {
         return 2;
      }

      PlayerListEntry var1 = GC.getNetworkHandler().getPlayerListEntry(GC.player.getUuid());
      return var1 == null ? 2 : MathHelper.clamp(Math.round(var1.getLatency() / 50.0F), 0, 20);
   }

   private boolean ll1l1IllII() {
      double var1 = this.combatRange.IlIIl1IIl1IlI1IIl1Il1();

      for (PlayerEntity var4 : GC.world.getPlayers()) {
         if (var4 != GC.player
            && CrystalAura.l1I1IIl111Il1l1l(var4)
            && GC.player.squaredDistanceTo(var4) <= var1 * var1
            && !org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1IIIIl1lII1IlIIIll1().l1I1IlllIlI(var4)
            && !AntiBot.I1lI1111lII.l1IIl11lI(var4)) {
            return true;
         }
      }

      return false;
   }

   @Generated
   public ListSetting.II1Il11l111II11IIl I1I1Illll1II11l11IlI1() {
      return this.Il1IIlllI1I1I1lI1;
   }

   private void II1IIIII1ll1IIIl1lI1l1IIlI1I(int var1) {
      Slot var2 = this.l11I11l1l11lll1llIlIIIIl;
      this.l11I11l1l11lll1llIlIIIIl = null;
      this.l1l1IIIIIlI1llIl1 = var1;
      this.lI1lI1lI1IllIIl1IllIl1Il = true;
      this.I1l11IlIllllIIlIIl1lI1I1ll1 = false;
      this.Ill111IlI11l(var2);
   }

   private void KeyEvent(int var1) {
      this.lI1I11II1lI11I11II1llII = false;
      this.I11I1lIlII11 = var1;
      this.II1lIlllII1II1l1lIlI1I = this.I1IIIl1ll1I11lllII1I11lII;
   }

   @Generated
   public int llIIl11Il1l11111III1I() {
      return this.l1lI1IlI11IlllIlI1IlIIl1;
   }

   @Generated
   public ListSetting.II1Il11l111II11IIl I1l111ll1III1() {
      return this.Il1I1l1I111IIl1;
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (var1.Ill1ll1I11l1lllIIl() && GC.player != null) {
         if (var1.lII11l1II11lllI111I1l1I1l1() instanceof EntityStatusS2CPacket var2 && var2.getStatus() == 35 && var2.entityId == GC.player.getId()) {
            int var16 = GC.player.getInventory().getSelectedSlot();
            if (GC.player.getInventory().getStack(var16).isOf(Items.TOTEM_OF_UNDYING)) {
               this.l1lllI1l1IIll = var16;
               this.l1lI1IlI11IlllIlI1IlIIl1 = GC.player.age;
               this.log("поп: тотем из основной руки, слот " + var16);
            } else {
               this.ll1IllIlIl1ll11l1l1II1Il1 = Boolean.FALSE;
               this.log("поп: левая рука на сервере пуста");
            }

            this.I1IIIl1ll1I11lllII1I11lII = GC.player.getHealth() + GC.player.getAbsorptionAmount();
            this.lI1I11II1lI11I11II1llII = true;
            this.l1llIl11lll = GC.player.age;
            this.dirty = true;
         } else if (var1.lII11l1II11lllI111I1l1I1l1() instanceof ScreenHandlerSlotUpdateS2CPacket var3 && var3.getSyncId() == 0 && var3.getSlot() == 45) {
            this.II1Il11l111II11IIl(var3.getStack(), "слот 45");
            this.dirty = true;
         } else if (var1.lII11l1II11lllI111I1l1I1l1() instanceof InventoryS2CPacket var4 && var4.syncId() == 0 && var4.contents().size() > 45) {
            this.II1Il11l111II11IIl((ItemStack)var4.contents().get(45), "весь инвентарь");
            this.dirty = true;
         } else if (var1.lII11l1II11lllI111I1l1I1l1() instanceof SetPlayerInventoryS2CPacket var5 && var5.slot() == 40) {
            this.II1Il11l111II11IIl(var5.contents(), "слот 40");
            this.dirty = true;
         } else if (var1.lII11l1II11lllI111I1l1I1l1() instanceof HealthUpdateS2CPacket
            || var1.lII11l1II11lllI111I1l1I1l1() instanceof ExplosionS2CPacket
            || var1.lII11l1II11lllI111I1l1I1l1() instanceof EntityDamageS2CPacket var6 && var6.entityId() == GC.player.getId()
            || var1.lII11l1II11lllI111I1l1I1l1() instanceof EntitySpawnS2CPacket var7
               && (var7.getEntityType() == EntityType.END_CRYSTAL || var7.getEntityType() == EntityType.TNT || var7.getEntityType() == EntityType.TNT_MINECART)
            )
          {
            this.dirty = true;
         } else if (var1.lII11l1II11lllI111I1l1I1l1() instanceof DeathMessageS2CPacket var8
            && var8.playerId() == GC.player.getId()
            && !CrystalAura.lllI1ll1IlI1l1111IlIlII.isEnabled()) {
            this.log("СМЕРТЬ: " + var8.message().getString() + ", тотемов в инвентаре " + this.I1IllII1IIl());
         }
      }
   }

   private void Il11lllIl1I111I() {
      this.ll1l1l11l111I11.clear();
      if (GC.player == null) {
         this.I1IIIII111lIlIIIIl1IIl1I1II = Float.NaN;
         this.llIIIIIIIll11IIlIIlI1111ll1II = -1;
      } else {
         this.I1IIIII111lIlIIIIl1IIl1I1II = GC.player.getHealth() + GC.player.getAbsorptionAmount();
         this.llIIIIIIIll11IIlIIlI1111ll1II = GC.player.age;
      }
   }

   @Generated
   public int IIlIIll11lIl() {
      return this.l1l1IIIIIlI1llIl1;
   }

   @Generated
   public BooleanSetting Il11I1Il1111l() {
      return this.mainHand;
   }

   private void II1Il11l111II11IIl(Slot var1, int var2) {
      ItemStack var3 = GC.player.getOffHandStack();
      this.lIlIlIIII1IIlI1II1Ill1l11.reset();
      this.l1l1IIIIIlI1llIl1 = var2;
      int var4 = var1.id >= 36 && var1.id <= 44 ? var1.id - 36 : -1;
      this.lI1lI1lI1IllIIl1IllIl1Il = var4 == -1;
      this.I1l11IlIllllIIlIIl1lI1I1ll1 = false;
      if (var4 != -1) {
         this.I1lllII11Il(var4);
         this.I1l11IlIllllIIlIIl1lI1I1ll1 = true;
         this.log("кладём тотем из хотбара " + var4 + " (смена рук, без кликов по инвентарю)");
      } else {
         if (!this.IlII11I1IlII1IlIllIlIlIIl1I1l
            && !this.III1lll1Il1I1lll11Il1Il1()
            && this.l1I1I1II1Il1II1lllll1lI1II1l1()
            && this.l1lIll11lII1IllIl1111 != Integer.MIN_VALUE
            && var2 - this.l1lIll11lII1IllIl1111 < 10) {
            return;
         }

         this.l1lIll11lII1IllIl1111 = var2;
         this.Ill111IlI11l(var1);
         this.I1l11IlIllllIIlIIl1lI1I1ll1 = true;
         this.log("кладём тотем из инвентаря, слот " + var1.id + " (клик: в хотбаре тотемов нет)");
      }

      this.l1l1lI11I1I1ll1IIlI = true;
      this.I11I11IlI1ll = false;
      this.lllIIlIII11 = var2 + this.I1111llIIIl1I11lII() + 4;
      if (this.l11I11l1l11lll1llIlIIIIl == null && !var3.isEmpty() && !var3.isOf(Items.TOTEM_OF_UNDYING)) {
         this.l11I11l1l11lll1llIlIIIIl = var1;
      }
   }

   private static boolean II1Il11l111II11IIl(List<PlayerEntity> var0, Vec3d var1) {
      for (PlayerEntity var3 : var0) {
         if (var3.getEyePos().squaredDistanceTo(var1) <= 36.0) {
            return true;
         }
      }

      return false;
   }

   private float l1lIIl11ll1II111Ill1Il11() {
      int var1 = GC.player.age;
      if (this.llIlI1lI11II1l == var1) {
         return this.IIlIlI1Ill11l111Il11llI1lIIIll;
      }

      this.llIlI1lI11II1l = var1;
      this.ll1I111IIII1lIlll1lI1I11II.reset();
      Box var2 = GC.player.getBoundingBox();
      float var3 = GC.player.getHealth() + GC.player.getAbsorptionAmount();
      float var4 = 0.0F;
      if (this.IIllIII1II.EmoteManager(0)) {
         for (EndCrystalEntity var6 : GC.world.getEntitiesByClass(EndCrystalEntity.class, var2.expand(12.0), Entity::isAlive)) {
            var4 = Math.max(var4, this.ll1I111IIII1lIlll1lI1I11II.II1Il11l111II11IIl(var6.getEntityPos(), 6.0F, GC.player, var2, null, null));
         }

         if (GC.world.getRegistryKey() != World.NETHER) {
            BlockPos var10 = GC.player.getBlockPos();

            for (BlockPos var7 : BlockPos.iterate(var10.add(-5, -3, -5), var10.add(5, 4, 5))) {
               BlockState var8 = GC.world.getBlockState(var7);
               if (var8.isOf(Blocks.RESPAWN_ANCHOR) && (Integer)var8.get(RespawnAnchorBlock.CHARGES) > 0) {
                  BlockPos var9 = var7.toImmutable();
                  var4 = Math.max(var4, this.ll1I111IIII1lIlll1lI1I11II.II1Il11l111II11IIl(Vec3d.ofCenter(var9), 5.0F, GC.player, var2, var9, null));
               }
            }
         }
      }

      if (this.IIllIII1II.EmoteManager(5) && CrystalAura.lllI1ll1IlI1l1111IlIlII.isEnabled()) {
         var4 = Math.max(var4, CrystalAura.lllI1ll1IlI1l1111IlIlII.I1I1l1I11III1ll1l());
      }

      if (this.IIllIII1II.EmoteManager(4) && var4 < var3 - this.crystalMargin.IlIIl1IIl1IlI1IIl1Il1()) {
         var4 = Math.max(var4, this.l1I1IlllIlI(var2, var3));
      }

      this.IIlIlI1Ill11l111Il11llI1lIIIll = var4;
      this.l11III1lI1I111lI1IlI = this.anyCrystal.isEnabled() && this.l1lll11l1l(var2);
      return var4;
   }

   @Generated
   public NumberSetting I1IllI111l1l1I() {
      return this.healthSetting;
   }

   public boolean lllIIl11lI11lIllI1IllI11l() {
      if (GC.player == null) {
         return false;
      }

      if (this.l1l1lI11I1I1ll1IIlI && this.isEnabled()) {
         return true;
      }

      int var1 = GC.player.age - this.l1l1IIIIIlI1llIl1;
      return this.l1l1IIIIIlI1llIl1 != Integer.MIN_VALUE && var1 >= 0 && var1 <= this.I1111llIIIl1I11lII() + 2;
   }

   private static int II1Il11l111II11IIl(boolean[] var0, PlayerInventory var1) {
      int var2 = var1.getSelectedSlot();

      for (int var3 = 0; var3 < 3; var3++) {
         for (int var4 = 0; var4 < 9; var4++) {
            if (!var0[var4]) {
               ItemStack var5 = var1.getStack(var4);
               if (var4 != var2 || var5.isEmpty()) {
                  boolean var6 = var3 == 0 ? var5.isEmpty() : (var3 == 1 ? !var5.isOf(Items.TOTEM_OF_UNDYING) : true);
                  if (var6) {
                     return var4;
                  }
               }
            }
         }
      }

      return -1;
   }

   public boolean I111lIIlIII1II1lII() {
      return GC.player != null
         && GC.player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)
         && this.ll1IllIlIl1ll11l1l1II1Il1 != Boolean.FALSE
         && !this.l1l1lI11I1I1ll1IIlI;
   }

   private void Ill111IlI11l(Slot var1) {
      if (!(GC.player.currentScreenHandler instanceof PlayerScreenHandler)) {
         l1lII1IllIII.closeScreen();
      }

      PlayerScreenHandler var2 = GC.player.playerScreenHandler;
      GC.interactionManager.clickSlot(var2.syncId, var1.id, 40, SlotActionType.SWAP, GC.player);
   }

   @Generated
   public boolean llIIl11IIlIlIIl11lIIl1l11I1() {
      return this.I1l11IlIllllIIlIIl1lI1I1ll1;
   }

   @Generated
   public float I1ll1I1l11I11lIll1ll() {
      return this.II1lIlllII1II1l1lIlI1I;
   }

   private boolean IIIll11I11lI1IIl1II1lllI1II1() {
      return GC.player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING) && this.ll1IllIlIl1ll11l1l1II1Il1 != Boolean.FALSE;
   }

   @Generated
   public int l1ll1III11Il111ll1lI() {
      return this.l1IIl1IIl1lIlll;
   }

   private void lIIl11l111lIIl1ll(int var1, float var2) {
      AutoTotem.II1Il11l111II11IIl var3 = this.ll1l1l11l111I11.peekLast();
      if (var3 != null && var1 >= var3.IIlIlI111l && var1 - var3.IIlIlI111l <= 1) {
         var3.Il11lIllllI1IIl1l1lI111I111l += var2;
      } else {
         this.ll1l1l11l111I11.addLast(new AutoTotem.II1Il11l111II11IIl(var1, var2));
      }
   }

   @Generated
   public boolean IIIIlIll1II1I1Ill() {
      return this.lIllI1IIlI1ll;
   }

   @Generated
   public Deque<AutoTotem.II1Il11l111II11IIl> lll1111IIl1I11IIllIII() {
      return this.ll1l1l11l111I11;
   }

   @Generated
   public BooleanSetting I11ll1lIl1() {
      return this.predictSetting;
   }

   public boolean Il1Il11IIIIlI11l1I() {
      if (IllIlII1l1IIII11lllll1III1.lIIllII1ll()) {
         return false;
      }

      if (this.isEnabled() && this.I1IllII1IIl() != 0) {
         boolean var1 = GC.player.getEquippedStack(EquipmentSlot.CHEST).getItem().equals(Items.ELYTRA);
         float var2 = GC.player.getHealth() + GC.player.getAbsorptionAmount();
         if (GC.player.getItemCooldownManager().isCoolingDown(Items.TOTEM_OF_UNDYING.getDefaultStack())) {
            return false;
         }

         if (var2 < (var1 ? this.elytraHealthSetting.IlIIl1IIl1IlI1IIl1Il1() : this.healthSetting.IlIIl1IIl1IlI1IIl1Il1())) {
            return true;
         }

         if (this.predictSetting.isEnabled() && var2 <= this.lIlII1Il11()) {
            return true;
         }

         if (this.lIIlI1I1llllIlll11IlI11I()) {
            return true;
         }

         if (this.IIllIII1II.EmoteManager(6) && this.ll1l1IllII()) {
            return true;
         }

         if ((
               this.IIllIII1II.EmoteManager(0)
                  || this.IIllIII1II.EmoteManager(4)
                  || this.IIllIII1II.EmoteManager(5)
            )
            && var2 - this.l1lIIl11ll1II111Ill1Il11() <= this.crystalMargin.IlIIl1IIl1IlI1IIl1Il1()) {
            return true;
         }

         if (this.anyCrystal.isEnabled()) {
            this.l1lIIl11ll1II111Ill1Il11();
            if (this.l11III1lI1I111lI1IlI) {
               return true;
            }
         }

         return this.IIllIII1II.EmoteManager(2)
               && IllIlII1l1IIII11lllll1III1.lII11l1lIlIl1ll1I1II1IlllIIlll()
                  .anyMatch(
                     var1x -> var1x instanceof TridentEntity var2x
                        && var2x.getOwner() != GC.player
                        && GC.player.squaredDistanceTo(var1x) < this.tridentRangeSetting.IlIIl1IIl1IlI1IIl1Il1() * this.tridentRangeSetting.IlIIl1IIl1IlI1IIl1Il1()
                  )
            ? true
            : this.IIllIII1II.EmoteManager(1)
               && IllIlII1l1IIII11lllll1III1.lII11l1lIlIl1ll1I1II1IlllIIlll()
                  .anyMatch(
                     var1x -> (var1x instanceof TntEntity || var1x instanceof TntMinecartEntity && this.IIllIII1II.EmoteManager(3))
                        && GC.player.squaredDistanceTo(var1x)
                           < this.TNTRangeSetting.IlIIl1IIl1IlI1IIl1Il1() * this.TNTRangeSetting.IlIIl1IIl1IlI1IIl1Il1()
                  );
      } else {
         return false;
      }
   }

   @Generated
   public IlI11lIIlIl1Il1I1lI III1llllll1lI111lI() {
      return this.lIlIlIIII1IIlI1II1Ill1l11;
   }

   @Generated
   public boolean Il1IIlIllII11I1l111IIl1() {
      return this.l11III1lI1I111lI1IlI;
   }

   private void II1Il11l111II11IIl(ItemStack var1, String var2) {
      boolean var3 = var1.isOf(Items.TOTEM_OF_UNDYING);
      this.ll1IllIlIl1ll11l1l1II1Il1 = var3;
      if (var3 && this.l1l1lI11I1I1ll1IIlI) {
         this.l1l1lI11I1I1ll1IIlI = false;
         this.log("сервер подтвердил тотем в левой руке (" + var2 + ")");
      } else if (!var3) {
         if (this.l1l1lI11I1I1ll1IIlI
            && GC.player != null
            && GC.player.age > this.l1l1IIIIIlI1llIl1
            && !this.IIllIlI1llII1l11I11111II11()
            && GC.player.age - this.l1l1IIIIIlI1llIl1 >= Math.max(1, this.I1111llIIIl1I11lII() - 1)) {
            this.l1l1lI11I1I1ll1IIlI = false;
            this.l1IIl1IIl1lIlll++;
         }

         this.log("сервер: в левой руке " + (var1.isEmpty() ? "пусто" : var1.getItem().toString()) + " (" + var2 + ")");
      }
   }

   public boolean l1lll11l1l(ItemStack var1) {
      return false;
   }

   @Generated
   public int ll1l1l1IlII11l1Ill() {
      return this.lI1l1IlIIIII11IIll111lll;
   }

   private boolean IIllIlI1llII1l11I11111II11() {
      int var1 = this.l1llIl11lll;
      return var1 != Integer.MIN_VALUE && GC.player != null && GC.player.age >= var1 && GC.player.age - var1 <= 2 + this.I1111llIIIl1I11lII();
   }

   public void I1l1Ill1IlllllI() {
      if (this.lIlIlIIII1IIlI1II1Ill1l11 == null) {
         this.lIlIlIIII1IIlI1II1Ill1l11 = new IlI11lIIlIl1Il1I1lI();
      }

      if (!IllIlII1l1IIII11lllll1III1.lIIllII1ll() && !GC.player.isDead()) {
         int var1 = GC.player.age;
         if (var1 != this.llll11111lll) {
            this.llll11111lll = var1;
            this.IllIl1111llII1IIII1ll1l1lI();
            CrystalAura.lllI1ll1IlI1l1111IlIlII.IllIIIIlll1l1lI1();
            int var2 = 0;

            for (int var3 = 0; var3 < 9; var3++) {
               if (GC.player.getInventory().getStack(var3).isOf(Items.TOTEM_OF_UNDYING)) {
                  var2++;
               }
            }

            if (var2 != this.IlI1l1III1I) {
               this.log("в хотбаре тотемов: " + var2 + " (было " + Math.max(0, this.IlI1l1III1I) + "), всего " + this.I1IllII1IIl());
               this.IlI1l1III1I = var2;
            }

            if (this.l1l1IIIIIlI1llIl1 > var1) {
               this.l1l1IIIIIlI1llIl1 = Integer.MIN_VALUE;
               this.lI1llII1Ill11ll = Integer.MIN_VALUE;
               this.IIIllI1IllI = Integer.MIN_VALUE;
               this.l1lIll11lII1IllIl1111 = Integer.MIN_VALUE;
               this.IllIllI1I1111lIll11IIlI = Integer.MIN_VALUE;
               this.l1l1lI11I1I1ll1IIlI = false;
               this.ll1IllIlIl1ll11l1l1II1Il1 = null;
               this.l11I11l1l11lll1llIlIIIIl = null;
               this.l1llIl11lll = Integer.MIN_VALUE;
               this.ll1l11l1lIllI11lII111();
               this.I1ll1111IIII1ll1I = false;
               this.llI1I1llIIII1I1I1 = -1;
               this.IIlII1I1I1lII11lII11Il1l = -1;
               this.l1l1I11l111IlII1IlllI1 = Integer.MIN_VALUE;
               this.l1lllI1l1IIll = -1;
            }

            if (this.lI1I11II1lI11I11II1llII) {
               this.KeyEvent(var1);
            }

            boolean var5 = this.II11I1111lI1lIIIlI1();
            boolean var4 = this.Il1Il11IIIIlI11l1I();
            if (var4) {
               this.lI1llII1Ill11ll = var1;
            }

            if (this.IlII11I1IlII1IlIllIlIlIIl1I1l && var1 - this.l1Ill1111IllII1llI11 > 10) {
               this.log("не встали за " + (var1 - this.l1Ill1111IllII1llI11) + " т — клики по инвентарю отменены");
               this.ll1l11l1lIllI11lII111();
            }

            this.II1Il11l111II11IIl(var1, var5, var4);
            this.lIIl11l111lIIl1ll(var1, var4);
         }
      } else {
         this.IllIl1111llII1IIII1ll1l1lI();
      }
   }

   @Generated
   public NumberSetting lI1II1l1ll11I() {
      return this.hotbarCount;
   }

   private void log(String var1) {
      CrystalAura.lllI1ll1IlI1l1111IlIlII.ll1I1IllIII111l1lllIIll(var1);
   }

   private void I1lIIII1III1lIlIl1l(int var1, String var2) {
      GC.player.getInventory().setSelectedSlot(var1);
      GC.interactionManager.syncSelectedSlot();
      CrystalAura.lllI1ll1IlI1l1111IlIlII.lI1l1llI1();
      this.log(var2 + ": слот " + var1);
   }

   @Generated
   public int lIII1II1lll1l1() {
      return this.l1llIl11lll;
   }

   @Generated
   public int lIlIIllI() {
      return this.lllIIlIII11;
   }

   private boolean III1lll1Il1I1lll11Il1Il1() {
      return !this.l1I11111IlI1I1() && !l1I1IlllIlI(GC.player.lastPlayerInput);
   }

   private int CloudAvatarApi(int var1, int var2) {
      int var3 = this.l1lllI1l1IIll;
      int var4 = this.l1lI1IlI11IlllIlI1IlIIl1;
      if (var3 != -1 && (var2 < var4 || var2 - var4 > this.I1111llIIIl1I11lII() + 3)) {
         var3 = -1;
         this.l1lllI1l1IIll = -1;
      }

      PlayerInventory var5 = GC.player.getInventory();
      if (var1 != var3 && var5.getStack(var1).isOf(Items.TOTEM_OF_UNDYING)) {
         return var1;
      }

      for (int var6 = 0; var6 < 9; var6++) {
         if (var6 != var1 && var6 != var3 && var5.getStack(var6).isOf(Items.TOTEM_OF_UNDYING)) {
            return var6;
         }
      }

      return -1;
   }

   private void lIIl11l111lIIl1ll(int var1, boolean var2) {
      int var3 = GC.player.getInventory().getSelectedSlot();
      boolean var4 = CrystalAura.lllI1ll1IlI1l1111IlIlII.III1I1Il1I1l1I1() || CrystalAura.lllI1ll1IlI1l1111IlIlII.IlIlIlI11l1l();
      if (this.I1ll1111IIII1ll1I && var3 != this.llI1I1llIIII1I1I1 && !var4) {
         this.I1ll1111IIII1ll1I = false;
         this.llI1I1llIIII1I1I1 = -1;
         this.IIlII1I1I1lII11lII11Il1l = -1;
         this.l1l1I11l111IlII1IlllI1 = var1 + 20;
         this.log("слот сменил игрок — тотем в основной руке выключен на 20 т");
      }

      if (this.mainHand.isEnabled() && var2 && CrystalAura.lllI1ll1IlI1l1111IlIlII.isEnabled() && !Aura.lIII11IlIIIlIIl1llllI11I.isEnabled()) {
         if (!var4 && !GC.player.isUsingItem() && var1 >= this.l1l1I11l111IlII1IlllI1) {
            int var5 = this.CloudAvatarApi(var3, var1);
            if (var5 == -1) {
               this.I1ll1111IIII1ll1I = false;
            } else {
               if (this.IIlII1I1I1lII11lII11Il1l == -1) {
                  this.IIlII1I1I1lII11lII11Il1l = var3;
               }

               if (var5 != var3) {
                  this.I1lIIII1III1lIlIl1l(var5, var3 == this.l1lllI1l1IIll ? "поп из основной руки" : "тотем в основную руку");
               }

               this.I1ll1111IIII1ll1I = true;
               this.llI1I1llIIII1I1I1 = var5;
            }
         } else {
            this.I1ll1111IIII1ll1I = false;
         }
      } else {
         if (this.llI1I1llIIII1I1I1 != -1
            && var3 == this.llI1I1llIIII1I1I1
            && this.IIlII1I1I1lII11lII11Il1l != -1
            && this.IIlII1I1I1lII11lII11Il1l != var3
            && !GC.player.isUsingItem()) {
            this.I1lIIII1III1lIlIl1l(this.IIlII1I1I1lII11lII11Il1l, "тотем в основной руке больше не нужен");
         }

         this.I1ll1111IIII1ll1I = false;
         this.llI1I1llIIII1I1I1 = -1;
         this.IIlII1I1I1lII11lII11Il1l = -1;
      }
   }

   private void ll1l1II1ll1lI1Il(int var1) {
      if (!this.IlII11I1IlII1IlIllIlIlIIl1I1l) {
         this.IlII11I1IlII1IlIllIlIlIIl1I1l = true;
         this.l1Ill1111IllII1llI11 = var1;
      }
   }

   private void I1lllII11Il(int var1) {
      int var2 = GC.player.getInventory().getSelectedSlot();
      if (var2 != var1) {
         GC.player.getInventory().setSelectedSlot(var1);
         GC.interactionManager.syncSelectedSlot();
      }

      GC.getNetworkHandler().sendPacket(new PlayerActionC2SPacket(Action.SWAP_ITEM_WITH_OFFHAND, BlockPos.ORIGIN, Direction.DOWN));
      if (var2 != var1) {
         GC.player.getInventory().setSelectedSlot(var2);
         GC.interactionManager.syncSelectedSlot();
      }

      if (GC.player.isUsingItem()) {
         GC.player.clearActiveItem();
      }

      CrystalAura.lllI1ll1IlI1l1111IlIlII.lI1l1llI1();
   }

   @EventTarget
   public void II1Il11l111II11IIl(II1ll11lIl1l1I1ll1lllI1l var1) {
      this.IllIl1111llII1IIII1ll1l1lI();
   }

   @Generated
   public float Illl111lI1l1111lIIl1() {
      return this.IIlIlI1Ill11l111Il11llI1lIIIll;
   }

   private void I1l1IIIl111Ill() {
      if (GC.currentScreen == null) {
         GC.getNetworkHandler().sendPacket(new CloseHandledScreenC2SPacket(GC.player.playerScreenHandler.syncId));
      }
   }

   @Generated
   public int Il1l1111l11II111lII1llI1Il() {
      return this.IIIllI1IllI;
   }

   public boolean Il11lIl1lIlI11IlllIl() {
      return GC.player != null && this.I1IllII1IIl() > 0;
   }

   private static boolean Animation(Slot var0) {
      return var0.id >= 36 && var0.id <= 44;
   }

   @Generated
   public Map<Item, Integer> lI1IIIIl1IllllII1() {
      return this.l1I1I1IlI1l;
   }

   @Generated
   public ListSetting.II1Il11l111II11IIl l111II1IIlll1IIIl11lI1l11I1Il() {
      return this.IIII1IIl1111l1II1ll111Il1lI;
   }

   private void lIIl11l111lIIl1ll(int var1, int var2, int var3) {
      Item var4 = GC.player.playerScreenHandler.getSlot(var1).getStack().getItem();
      this.IIIllI1IllI = var3;
      this.I11IlIll1I1l1 = var4;
      this.lI1l1IlIIIII11IIll111lll = var2;
      this.I1I1lIll1lI1III1IIII1lIII = var3;
      GC.interactionManager.clickSlot(GC.player.playerScreenHandler.syncId, var1, var2, SlotActionType.SWAP, GC.player);
      this.log("в хотбар " + var4 + ", слот " + var2);
   }

   private void IllIl1111llII1IIII1ll1l1lI() {
      if (GC.player == null) {
         this.ll1l1l11l111I11.clear();
         this.I1IIIII111lIlIIIIl1IIl1I1II = Float.NaN;
         this.llIIIIIIIll11IIlIIlI1111ll1II = -1;
      } else {
         int var1 = GC.player.age;
         float var2 = GC.player.getHealth() + GC.player.getAbsorptionAmount();
         if (this.llIIIIIIIll11IIlIIlI1111ll1II > var1) {
            this.ll1l1l11l111I11.clear();
            this.I1IIIII111lIlIIIIl1IIl1I1II = Float.NaN;
         }

         if (!Float.isNaN(this.I1IIIII111lIlIIIIl1IIl1I1II)) {
            float var3 = this.I1IIIII111lIlIIIIl1IIl1I1II - var2;
            if (var3 > 0.0F) {
               this.lIIl11l111lIIl1ll(var1, var3);
               this.IllIllI1I1111lIll11IIlI = var1;
            }
         }

         this.I1IIIII111lIlIIIIl1IIl1I1II = var2;
         this.llIIIIIIIll11IIlIIlI1111ll1II = var1;
         this.I111lIlIIll1III1IIII1(var1);
      }
   }

   @Generated
   public boolean Il1lllI11I() {
      return this.I11I11IlI1ll;
   }

   @Generated
   public int l1lllll1l1llIl1IllIlllIl111() {
      return this.IIlII1I1I1lII11lII11Il1l;
   }

   public boolean llIlllI1l1lIllI1Il1l() {
      return GC.player != null
         && this.isEnabled()
         && (
            this.l1l1IIIIIlI1llIl1 != Integer.MIN_VALUE && GC.player.age >= this.l1l1IIIIIlI1llIl1 && GC.player.age - this.l1l1IIIIIlI1llIl1 <= 1
               || this.IlII11I1IlII1IlIllIlIlIIl1I1l && this.II11I1l1Ill1II1lI1lI1I1
         );
   }

   private boolean II11I1111lI1lIIIlI1() {
      if (this.lIIlI1I1llllIlll11IlI11I()) {
         return true;
      }

      float var1 = GC.player.getHealth() + GC.player.getAbsorptionAmount();
      return (
            this.IIllIII1II.EmoteManager(0)
               || this.IIllIII1II.EmoteManager(4)
               || this.IIllIII1II.EmoteManager(5)
         )
         && this.l1lIIl11ll1II111Ill1Il11() >= var1 - 0.5F;
   }

   @EventTarget(0)
   public void lIIl11l111lIIl1ll(IIIII1111111I11l1l1I1l1I1lI1l var1) {
      this.I1l1Ill1IlllllI();
   }

   @Generated
   public int IllIl11l1IlIlIlIIIlIl1() {
      return this.I1I1lIll1lI1III1IIII1lIII;
   }

   @Generated
   public int IIIl1llII11llIll1() {
      return this.l1l1I11l111IlII1IlllI1;
   }

   private Slot l1I1IlllIlI(Predicate<Slot> var1) {
      return l1lII1IllIII.II1Il11l111II11IIl(
         GC.player.playerScreenHandler,
         Items.TOTEM_OF_UNDYING,
         Comparator.<Slot, Boolean>comparing(var0 -> !var0.getStack().hasEnchantments()).thenComparing((var0, var1x) -> {
            NbtComponent var2 = (NbtComponent)var0.getStack().get(DataComponentTypes.CUSTOM_DATA);
            NbtComponent var3 = (NbtComponent)var1x.getStack().get(DataComponentTypes.CUSTOM_DATA);
            if (var2 == null && var3 != null) {
               return -1;
            }

            if (var2 != null && var3 == null) {
               return 1;
            }

            if (var2 == null) {
               return 0;
            }

            boolean var4 = var2.copyNbt().contains("sphereEffect");
            boolean var5 = var3.copyNbt().contains("sphereEffect");
            if (var4 && !var5) {
               return 1;
            }

            if (!var4 && var5) {
               return -1;
            }

            if (!var4) {
               return 0;
            }

            String var6 = var2.copyNbt().get("sphereEffect").toString();
            String var7 = var3.copyNbt().get("sphereEffect").toString();
            return Integer.compare(var7.length(), var6.length());
         }).thenComparing(Comparator.comparingInt(var0 -> var0.id)),
         var1x -> var1x.id != 45 && var1.test(var1x)
      );
   }

   public boolean ll1l1Il1II1II() {
      return GC.player != null && this.isEnabled() && this.IlII11I1IlII1IlIllIlIlIIl1I1l && this.II11I1l1Ill1II1lI1lI1I1;
   }

   private void IIlIlIl11II1I(int var1) {
      if (this.hotbarTotems.isEnabled()
         && !this.IlII11I1IlII1IlIllIlIlIIl1I1l
         && (this.IIIllI1IllI == Integer.MIN_VALUE || var1 - this.IIIllI1IllI >= 3)
         && GC.player.currentScreenHandler == GC.player.playerScreenHandler
         && this.IlllI1l1llII1II1II1llllII1I1l(var1) != null) {
         if (InventorySetting.lI11l1I1l.Ill1ll111IllIlI11ll1() && !this.III1lll1Il1I1lll11Il1Il1()) {
            this.ll1l1II1ll1lI1Il(var1);
         } else {
            if (this.l1II1IlIlIlIlI11I1(var1) > 0) {
               this.I1l1IIIl111Ill();
            }
         }
      }
   }

   @Generated
   public PlayerInput lII1lI111() {
      return this.llI1II1llIll1l1llll11II;
   }

   @Generated
   public BooleanSetting lll1II11l1lIlI111lIlI() {
      return this.anyCrystal;
   }

   @Generated
   public boolean IIllI1II1lll111IIl() {
      return this.l1l1lI11I1I1ll1IIlI;
   }

   private boolean lIIlI1I1llllIlll11IlI11I() {
      if (this.I11I1lIlII11 == Integer.MIN_VALUE) {
         return false;
      }

      int var1 = GC.player.age - this.I11I1lIlII11;
      return var1 >= 0 && var1 <= 20;
   }

   @Generated
   public int II1IIIllll11Illl() {
      return this.IllIllI1I1111lIll11IIlI;
   }

   public void l1I1IlllIlI(ll1lI111IIIIIIIlIl11I11II var1) {
   }

   private void I111lIlIIll1III1IIII1(int var1) {
      int var2 = var1 - (int)this.predictTicksSetting.IlIIl1IIl1IlI1IIl1Il1() + 1;

      while (!this.ll1l1l11l111I11.isEmpty() && this.ll1l1l11l111I11.peekFirst().IIlIlI111l < var2) {
         this.ll1l1l11l111I11.removeFirst();
      }
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         this.ll1l11l1lIllI11lII111();
         this.I1ll1111IIII1ll1I = false;
         this.llI1I1llIIII1I1I1 = -1;
         this.IIlII1I1I1lII11lII11Il1l = -1;
         this.ll1l1l11l111I11.clear();
         this.I1IIIII111lIlIIIIl1IIl1I1II = Float.NaN;
         this.llIIIIIIIll11IIlIIlI1111ll1II = -1;
         super.onDisable();
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public ListSetting.II1Il11l111II11IIl I1I11lI1II1llIII1l11l1() {
      return this.IIlI1l1lII11lIl11I111I1;
   }

   public Slot ll1lI1II1IIII11l1l() {
      return null;
   }

   @Generated
   public int I1llI1I1ll1lIl11() {
      return this.l1lIll11lII1IllIl1111;
   }

   @Generated
   public ListSetting.II1Il11l111II11IIl ll1lI1II1IIII11l1l_R1() {
      return this.llll1l1I111IlI;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Generated
   public NumberSetting Ill1llIl1I1() {
      return this.crystalMargin;
   }

   @Generated
   public boolean l11111IlIlIl111I() {
      return this.I1ll1111IIII1ll1I;
   }

   @Generated
   public ListSetting I1I1llll1l1l1llIlII11() {
      return this.keepSlots;
   }

   private List<Predicate<ItemStack>> Il1llIlllIIl11l1IlI() {
      ArrayList var1 = new ArrayList();
      if (this.l1llI1lII.isEnabled()) {
         var1.add(var0 -> var0.isOf(Items.END_CRYSTAL));
      }

      if (this.IIII1IIl1111l1II1ll111Il1lI.isEnabled()) {
         var1.add(var0 -> var0.isOf(Items.OBSIDIAN));
      }

      if (this.IllIl111IIlIIIlII.isEnabled()) {
         var1.add(var0 -> var0.isOf(Items.RESPAWN_ANCHOR));
      }

      if (this.Il1IIlllI1I1I1lI1.isEnabled()) {
         var1.add(var0 -> var0.isOf(Items.GLOWSTONE));
      }

      if (this.Il1I1l1I111IIl1.isEnabled()) {
         var1.add(var0 -> var0.isIn(ItemTags.PICKAXES));
      }

      if (this.IIlI1l1lII11lIl11I111I1.isEnabled() || CrystalAura.lllI1ll1IlI1l1111IlIlII.lll111I1l1IlIII1I111IIIl()) {
         var1.add(var0 -> var0.isIn(ItemTags.SWORDS) || var0.isIn(ItemTags.AXES));
      }

      if (this.I1IlIl1lIII1l.isEnabled()) {
         var1.add(var0 -> var0.isOf(Items.GOLDEN_APPLE) || var0.isOf(Items.ENCHANTED_GOLDEN_APPLE));
      }

      if (this.l1IlI1111ll.isEnabled()) {
         var1.add(var0 -> var0.isOf(Items.ENDER_PEARL));
      }

      if (this.llll1l1I111IlI.isEnabled() || CrystalAura.lllI1ll1IlI1l1111IlIlII.II1lIIIl1ll1IlI1II1l1()) {
         var1.add(var0 -> var0.isOf(Items.COBWEB));
      }

      return var1;
   }

   @Generated
   public boolean III1llIIllIll1Ill() {
      return this.II1lI1llI1II11I1I1;
   }

   @Generated
   public ListSetting.II1Il11l111II11IIl l1lIIII11ll() {
      return this.IllIl111IIlIIIlII;
   }

   private Slot I11llIIllIIIl11l1I() {
      int var1 = this.I1ll1111IIII1ll1I ? this.llI1I1llIIII1I1I1 : -1;
      int var2 = this.l1lllI1l1IIll;
      Slot var3 = this.l1I1IlllIlI(var2x -> var2x.id >= 36 && var2x.id <= 44 && var2x.id - 36 != var1 && var2x.id - 36 != var2);
      if (var3 == null) {
         var3 = this.l1I1IlllIlI(var1x -> var1x.id >= 36 && var1x.id <= 44 && var1x.id - 36 != var2);
      }

      return var3 != null ? var3 : this.l1I1IlllIlI(var0 -> var0.id != 45 && (var0.id < 36 || var0.id > 44));
   }

   private int l1II1IlIlIlIlI11I1(int var1) {
      if (this.hotbarTotems.isEnabled() && GC.player.currentScreenHandler == GC.player.playerScreenHandler) {
         int var2;
         int[] var3;
         for (var2 = 0; var2 < 9 && (var3 = this.IlllI1l1llII1II1II1llllII1I1l(var1)) != null; var2++) {
            this.lIIl11l111lIIl1ll(var3[0], var3[1], var1);
         }

         return var2;
      } else {
         return 0;
      }
   }

   @Generated
   public float II11II1III1lllllI() {
      return this.I1IIIII111lIlIIIIl1IIl1I1II;
   }

   private int II1Il11l111II11IIl(Predicate<ItemStack> var1) {
      for (int var2 = 9; var2 <= 35; var2++) {
         if (var1.test(GC.player.playerScreenHandler.getSlot(var2).getStack())) {
            return var2;
         }
      }

      return -1;
   }

   @Generated
   public boolean isDirty() {
      return this.dirty;
   }

   @Generated
   public int llIlI1I1111Il11I1I11() {
      return this.IlI1l1III1I;
   }

   private void II1Il11l111II11IIl(int var1, boolean var2, boolean var3) {
      if (this.l1l1lI11I1I1ll1IIlI) {
         if (var1 <= this.lllIIlIII11) {
            return;
         }

         if (!this.I11I11IlI1ll && this.lI1lI1lI1IllIIl1IllIl1Il && (!InventorySetting.lI11l1I1l.Ill1ll111IllIlI11ll1() || this.III1lll1Il1I1lll11Il1Il1())) {
            this.I11I11IlI1ll = true;
            l1lII1IllIII.IIlIlIIIl111IIllIl1IllI111();
            this.lllIIlIII11 = var1 + this.I1111llIIIl1I11lII() + 4;
            this.log("сервер молчит " + (var1 - this.l1l1IIIIIlI1llIl1) + " т — запрашиваем инвентарь");
            return;
         }

         this.l1l1lI11I1I1ll1IIlI = false;
         this.ll1IllIlIl1ll11l1l1II1Il1 = null;
         this.log("ответа нет и на запрос — верим клиенту");
      }

      if (this.l1IIl1IIl1lIlll > 0) {
         this.log("сервер откатил своп (" + this.l1IIl1IIl1lIlll + ") — повторяем");
         this.l1IIl1IIl1lIlll = 0;
      }

      boolean var4 = this.IIIll11I11lI1IIl1II1lllI1II1();
      if (var3) {
         if (var4) {
            this.IIlIlIl11II1I(var1);
         } else {
            Slot var5 = this.I11llIIllIIIl11l1I();
            if (var5 != null) {
               if (Animation(var5)) {
                  this.II1Il11l111II11IIl(var5, var1);
               } else if (GC.player.currentScreenHandler != GC.player.playerScreenHandler) {
                  if (var2) {
                     GC.player.closeHandledScreen();
                     this.log("опасность при открытом контейнере — закрываем его ради тотема");
                  }
               } else if (!InventorySetting.lI11l1I1l.Ill1ll111IllIlI11ll1()) {
                  boolean var6 = var2 || this.lIIlI1I1llllIlll11IlI11I() || this.ll1l1IllII() || GC.player.hurtTime > 0;
                  if (var6 || this.lIlIlIIII1IIlI1II1Ill1l11.IIIIlIllI1111I1lIl(150L)) {
                     this.II1Il11l111II11IIl(var5, var1);
                     this.I1l1IIIl111Ill();
                  }
               } else if (this.III1lll1Il1I1lll11Il1Il1() && !this.IlII11I1IlII1IlIllIlIlIIl1I1l) {
                  this.II1Il11l111II11IIl(var5, var1);
                  l1lII1IllIII.IIlIlIIIl111IIllIl1IllI111();
                  this.I11I11IlI1ll = true;
                  this.I1l1IIIl111Ill();
               } else {
                  this.ll1l1II1ll1lI1Il(var1);
                  this.II11I1l1Ill1II1lI1lI1I1 = true;
               }
            }
         }
      } else if (this.l11I11l1l11lll1llIlIIIIl != null
         && var4
         && this.lI1llII1Ill11ll != Integer.MIN_VALUE
         && var1 - this.lI1llII1Ill11ll >= Math.max(1, Math.round(this.time.IlIIl1IIl1IlI1IIl1Il1() / 50.0F)) + 20
         && !this.ll1l1IllII()
         && !this.IlII11I1IlII1IlIllIlIlIIl1I1l) {
         if (InventorySetting.lI11l1I1l.Ill1ll111IllIlI11ll1()) {
            this.ll1l1II1ll1lI1Il(var1);
            this.lIllI1IIlI1ll = true;
         } else {
            this.II1IIIII1ll1IIIl1lI1l1IIlI1I(var1);
            this.I1l1IIIl111Ill();
         }
      } else {
         this.IIlIlIl11II1I(var1);
      }
   }

   @Generated
   public NumberSetting I1I1ll1IlIlllI1l1ll() {
      return this.time;
   }

   private float lIlII1Il11() {
      this.I111lIlIIll1III1IIII1(GC.player.age);
      int var1 = GC.player.age - this.I11I1lIlII11;
      float var2 = this.I11I1lIlII11 != Integer.MIN_VALUE && var1 >= 0 && var1 < this.predictTicksSetting.IlIIl1IIl1IlI1IIl1Il1()
         ? this.II1lIlllII1II1l1lIlI1I
         : 0.0F;

      for (AutoTotem.II1Il11l111II11IIl var4 : this.ll1l1l11l111I11) {
         var2 = Math.max(var2, var4.Il11lIllllI1IIl1l1lI111I111l);
      }

      return var2;
   }

   @Generated
   public int IlI1I1l1l1lIlI1Ill() {
      return this.llIIIIIIIll11IIlIIlI1111ll1II;
   }

   @Generated
   public boolean Ill11I11I1I() {
      return this.IlII11I1IlII1IlIllIlIlIIl1I1l;
   }

   private void lII1Il1lllIl1l() {
      if (!IllIlII1l1IIII11lllll1III1.lIIllII1ll()
         && !GC.player.isDead()
         && GC.interactionManager != null
         && GC.getNetworkHandler() != null
         && this.isEnabled()) {
         int var1 = GC.player.age;
         if (this.l1l1IIIIIlI1llIl1 <= var1 && this.llI1II1llIll1l1llll11II == null) {
            if (this.lI1I11II1lI11I11II1llII) {
               this.KeyEvent(var1);
            }

            this.llIlI1lI11II1l = Integer.MIN_VALUE;
            this.IllIl1111llII1IIII1ll1l1lI();
            if (!this.l1l1lI11I1I1ll1IIlI && this.Il1Il11IIIIlI11l1I() && !this.IIIll11I11lI1IIl1II1lllI1II1()) {
               this.lI1llII1Ill11ll = var1;
               Slot var2 = this.I11llIIllIIIl11l1I();
               if (var2 != null) {
                  if (Animation(var2)) {
                     if (this.II1lI1llI1II11I1I1) {
                        this.II1Il11l111II11IIl(var2, var1);
                        this.log("до тика: тотем из хотбара сменой рук");
                     }
                  } else if (GC.player.currentScreenHandler == GC.player.playerScreenHandler && !GC.player.hasVehicle()) {
                     if (!InventorySetting.lI11l1I1l.Ill1ll111IllIlI11ll1()) {
                        this.II1Il11l111II11IIl(var2, var1);
                        if (this.l1lIll11lII1IllIl1111 == var1) {
                           this.I1l1IIIl111Ill();
                        }
                     } else if (!this.l1I11111IlI1I1()) {
                        boolean var3 = l1I1IlllIlI(GC.player.lastPlayerInput);
                        if (var3) {
                           PlayerInput var4 = new PlayerInput(false, false, false, false, false, GC.player.lastPlayerInput.sneak(), false);
                           GC.getNetworkHandler().sendPacket(new PlayerInputC2SPacket(var4));
                           GC.player.lastPlayerInput = var4;
                           this.llI1II1llIll1l1llll11II = var4;
                        }

                        this.II1Il11l111II11IIl(var2, var1);
                        l1lII1IllIII.IIlIlIIIl111IIllIl1IllI111();
                        this.I11I11IlI1ll = true;
                        this.I1l1IIIl111Ill();
                        this.log("до тика: тотем из инвентаря кликом" + (var3 ? ", тик стоим" : ""));
                        if (var3) {
                           this.IlII11I1IlII1IlIllIlIlIIl1I1l = true;
                           this.II11I1l1Ill1II1lI1lI1I1 = false;
                           this.lIllI1IIlI1ll = false;
                           this.l1Ill1111IllII1llI11 = var1;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void ll1l11l1lIllI11lII111() {
      this.IlII11I1IlII1IlIllIlIlIIl1I1l = false;
      this.II11I1l1Ill1II1lI1lI1I1 = false;
      this.lIllI1IIlI1ll = false;
      this.llI1II1llIll1l1llll11II = null;
   }

   @Generated
   public NumberSetting I1111l11llll11I11Ill1() {
      return this.predictTicksSetting;
   }

   public boolean Il1Il1l1IlllIIl1() {
      return GC.player != null && this.isEnabled() && this.I1ll1111IIII1ll1I;
   }

   @EventTarget
   public void II1Il11l111II11IIl(I1Illl111l11Illl1Il111 var1) {
      if (this.IlII11I1IlII1IlIllIlIlIIl1I1l && GC.player != null && GC.interactionManager != null) {
         if (this.III1lll1Il1I1lll11Il1Il1()) {
            if (GC.player.currentScreenHandler != GC.player.playerScreenHandler) {
               this.ll1l11l1lIllI11lII111();
            } else {
               int var2 = this.llll11111lll;
               boolean var3 = false;
               boolean var4 = false;
               if (this.II11I1l1Ill1II1lI1lI1I1 && this.Il1Il11IIIIlI11l1I() && !this.IIIll11I11lI1IIl1II1lllI1II1()) {
                  Slot var5 = this.I11llIIllIIIl11l1I();
                  if (var5 != null && !Animation(var5)) {
                     this.II1Il11l111II11IIl(var5, var2);
                     var4 = this.lI1lI1lI1IllIIl1IllIl1Il;
                     var3 = this.lI1lI1lI1IllIIl1IllIl1Il;
                  }
               } else if (this.lIllI1IIlI1ll && this.l11I11l1l11lll1llIlIIIIl != null && this.IIIll11I11lI1IIl1II1lllI1II1()) {
                  this.II1IIIII1ll1IIIl1lI1l1IIlI1I(var2);
                  var3 = true;
               }

               if (this.l1II1IlIlIlIlI11I1(var2) > 0) {
                  var3 = true;
               }

               if (var4) {
                  l1lII1IllIII.IIlIlIIIl111IIllIl1IllI111();
                  this.I11I11IlI1ll = true;
               }

               if (var3) {
                  this.I1l1IIIl111Ill();
               }

               this.ll1l11l1lIllI11lII111();
            }
         }
      }
   }

   @Generated
   public NumberSetting llII1IlIl1() {
      return this.TNTRangeSetting;
   }

   @Generated
   public boolean lll1lll1lll1l1lII1I1111IIII() {
      return this.II11I1l1Ill1II1lI1lI1I1;
   }

   @Generated
   public float lII111I11I1I11I1II() {
      return this.I1IIIl1ll1I11lllII1I11lII;
   }

   private float l1I1IlllIlI(Box var1, float var2) {
      ArrayList var3 = new ArrayList();

      for (PlayerEntity var5 : GC.world.getPlayers()) {
         if (var5 != GC.player
            && CrystalAura.l1I1IIl111Il1l1l(var5)
            && GC.player.squaredDistanceTo(var5) <= 100.0
            && !org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1IIIIl1lII1IlIIIll1().l1I1IlllIlI(var5)) {
            var3.add(var5);
         }
      }

      if (var3.isEmpty()) {
         return 0.0F;
      }

      float var14 = var2 - this.crystalMargin.IlIIl1IIl1IlI1IIl1Il1();
      float var15 = 0.0F;
      BlockPos var6 = GC.player.getBlockPos();

      for (BlockPos var8 : BlockPos.iterate(var6.add(-4, -2, -4), var6.add(4, 2, 4))) {
         BlockState var9 = GC.world.getBlockState(var8);
         if ((var9.isOf(Blocks.OBSIDIAN) || var9.isOf(Blocks.BEDROCK)) && GC.world.isAir(var8.up())) {
            Vec3d var10 = new Vec3d(var8.getX() + 0.5, var8.getY() + 1.0, var8.getZ() + 0.5);
            boolean var11 = false;

            for (PlayerEntity var13 : var3) {
               if (var13.getEyePos().squaredDistanceTo(var10) <= 36.0) {
                  var11 = true;
                  break;
               }
            }

            if (var11) {
               Box var16 = new Box(var8.getX(), var8.getY() + 1.0, var8.getZ(), var8.getX() + 1.0, var8.getY() + 3.0, var8.getZ() + 1.0);
               if (!var16.intersects(var1)
                  && GC.world.getOtherEntities(null, var16, var0 -> !(var0 instanceof EndCrystalEntity)).isEmpty()
                  && !(this.ll1I111IIII1lIlll1lI1I11II.II1Il11l111II11IIl(var10, 6.0F, GC.player, var1) < Math.max(var15, var14))) {
                  var15 = Math.max(var15, this.ll1I111IIII1lIlll1lI1I11II.II1Il11l111II11IIl(var10, 6.0F, GC.player, var1, null, null));
                  if (var15 >= var14) {
                     return var15;
                  }
               }
            }
         }
      }

      return var15;
   }

   @Generated
   public boolean I11llllll1Il() {
      return this.lI1lI1lI1IllIIl1IllIl1Il;
   }

   @Generated
   public ListSetting.II1Il11l111II11IIl ll1III111I11l11lIII11l1I1() {
      return this.l1IlI1111ll;
   }

   @Generated
   public NumberSetting l11lI1I1lIl1() {
      return this.tridentRangeSetting;
   }

   private boolean l1I1I1II1Il1II1lllll1lI1II1l1() {
      return this.ll1l1IllII() || GC.player.hurtTime > 0 || this.lIIlI1I1llllIlll11IlI11I();
   }

   @EventTarget
   public void l1I1IlllIlI(lIllI1llllIII1 var1) {
      if (var1.lII11l1II11lllI111I1l1I1l1() instanceof CommonPongC2SPacket var2) {
         int var4 = var2.getParameter();
         if (var4 == (short)var4 && var4 <= 0) {
            this.II1lI1llI1II11I1I1 = true;
         }
      } else if (var1.lII11l1II11lllI111I1l1I1l1() instanceof ClientTickEndC2SPacket) {
         this.II1lI1llI1II11I1I1 = false;
      }
   }

   @Generated
   public int lllIIll1ll11lIIIlIllIIII1l1II() {
      return this.l1lllI1l1IIll;
   }

   @Generated
   public Boolean IIIlll1l11Il1IlI111() {
      return this.ll1IllIlIl1ll11l1l1II1Il1;
   }

   private int I1IllII1IIl() {
      int var1 = 0;

      for (int var2 = 0; var2 < GC.player.getInventory().size(); var2++) {
         if (GC.player.getInventory().getStack(var2).isOf(Items.TOTEM_OF_UNDYING)) {
            var1++;
         }
      }

      return var1;
   }

   private boolean l1lll11l1l(Box var1) {
      ArrayList var2 = new ArrayList();

      for (PlayerEntity var4 : GC.world.getPlayers()) {
         if (var4 != GC.player
            && CrystalAura.l1I1IIl111Il1l1l(var4)
            && GC.player.squaredDistanceTo(var4) <= 196.0
            && !org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1IIIIl1lII1IlIIIll1().l1I1IlllIlI(var4)
            && !AntiBot.I1lI1111lII.l1IIl11lI(var4)) {
            var2.add(var4);
         }
      }

      if (var2.isEmpty()) {
         return false;
      }

      for (EndCrystalEntity var12 : GC.world.getEntitiesByClass(EndCrystalEntity.class, var1.expand(12.0), Entity::isAlive)) {
         if (II1Il11l111II11IIl(var2, var12.getEntityPos())
            && this.ll1I111IIII1lIlll1lI1I11II.II1Il11l111II11IIl(var12.getEntityPos(), 6.0F, GC.player, var1, null, null) >= 1.0F) {
            return true;
         }
      }

      BlockPos var11 = GC.player.getBlockPos();
      boolean var13 = GC.world.getRegistryKey() != World.NETHER;

      for (BlockPos var6 : BlockPos.iterate(var11.add(-6, -3, -6), var11.add(6, 3, 6))) {
         BlockState var7 = GC.world.getBlockState(var6);
         if (var13 && var7.isOf(Blocks.RESPAWN_ANCHOR) && (Integer)var7.get(RespawnAnchorBlock.CHARGES) > 0) {
            Vec3d var14 = Vec3d.ofCenter(var6);
            if (II1Il11l111II11IIl(var2, var14)
               && this.ll1I111IIII1lIlll1lI1I11II.II1Il11l111II11IIl(var14, 5.0F, GC.player, var1, var6.toImmutable(), null) >= 1.0F) {
               return true;
            }
         } else if ((var7.isOf(Blocks.OBSIDIAN) || var7.isOf(Blocks.BEDROCK)) && GC.world.isAir(var6.up())) {
            Vec3d var8 = new Vec3d(var6.getX() + 0.5, var6.getY() + 1.0, var6.getZ() + 0.5);
            if (II1Il11l111II11IIl(var2, var8)) {
               Box var9 = new Box(var6.getX(), var6.getY() + 1.0, var6.getZ(), var6.getX() + 1.0, var6.getY() + 3.0, var6.getZ() + 1.0);
               if (!var9.intersects(var1)
                  && GC.world.getOtherEntities(null, var9, var0 -> !(var0 instanceof EndCrystalEntity)).isEmpty()
                  && !(this.ll1I111IIII1lIlll1lI1I11II.II1Il11l111II11IIl(var8, 6.0F, GC.player, var1) < 1.0F)
                  && this.ll1I111IIII1lIlll1lI1I11II.II1Il11l111II11IIl(var8, 6.0F, GC.player, var1, null, null) >= 1.0F) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   private int[] IlllI1l1llII1II1II1llllII1I1l(int var1) {
      PlayerInventory var2 = GC.player.getInventory();
      boolean[] var3 = new boolean[9];

      for (Predicate var5 : this.Il1llIlllIIl11l1IlI()) {
         int var6 = -1;

         for (int var7 = 0; var7 < 9; var7++) {
            if (!var3[var7] && var5.test(var2.getStack(var7))) {
               var6 = var7;
               break;
            }
         }

         if (var6 == -1) {
            int var14 = this.II1Il11l111II11IIl(var5);
            if (var14 != -1) {
               int var8 = II1Il11l111II11IIl(var3, var2);
               if (var8 != -1) {
                  Item var9 = GC.player.playerScreenHandler.getSlot(var14).getStack().getItem();
                  if (this.l1I1I1IlI1l.getOrDefault(var9, Integer.MIN_VALUE) <= var1) {
                     if (var9 != this.I11IlIll1I1l1
                        || var8 != this.lI1l1IlIIIII11IIll111lll
                        || var1 - this.I1I1lIll1lI1III1IIII1lIII >= 60
                        || this.I1I1lIll1lI1III1IIII1lIII == var1) {
                        return new int[]{var14, var8};
                     }

                     this.l1I1I1IlI1l.put(var9, var1 + 400);
                     this.log("забивка хотбара зациклилась на " + var9 + " в слот " + var8 + " — не трогаем 20 с");
                  }
               }
            }
         } else {
            var3[var6] = true;
         }
      }

      int var10 = 0;

      for (int var11 = 0; var11 < 9; var11++) {
         if (var2.getStack(var11).isOf(Items.TOTEM_OF_UNDYING)) {
            var10++;
         }
      }

      int var12 = var10 >= this.hotbarCount.IlIIl1IIl1IlI1IIl1Il1() ? -1 : this.II1Il11l111II11IIl(var0 -> var0.isOf(Items.TOTEM_OF_UNDYING));
      if (var12 == -1) {
         return null;
      }

      for (int var13 = 0; var13 < 9; var13++) {
         if (!var3[var13] && !var2.getStack(var13).isOf(Items.TOTEM_OF_UNDYING) && (var13 != var2.getSelectedSlot() || var2.getStack(var13).isEmpty())) {
            return new int[]{var12, var13};
         }
      }

      return null;
   }

   @Generated
   public ListSetting lI1II1I1l1llll11111I1I1I() {
      return this.IIllIII1II;
   }

   private AutoTotem() {
   }

   @Generated
   public int IIlI11II1lllIIIlII1lI11l1I() {
      return this.llI1I1llIIII1I1I1;
   }

   @Generated
   public NumberSetting llI1lIl1l1Il1l1lll1() {
      return this.elytraHealthSetting;
   }

   @Generated
   public NumberSetting IIll1llIlIlI11() {
      return this.combatRange;
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         this.Il11lllIl1I111I();
         super.onEnable();
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public int l11Ill1llII1l() {
      return this.l1Ill1111IllII1llI11;
   }

   private static boolean l1I1IlllIlI(PlayerInput var0) {
      return var0.forward() || var0.backward() || var0.left() || var0.right() || var0.jump();
   }

   @Generated
   public Slot II1l1I1IIIlI1lI1lIl1IIl() {
      return this.l11I11l1l11lll1llIlIIIIl;
   }

   @Generated
   public ListSetting.II1Il11l111II11IIl IlIl1lIIlIl1l1lI11lII1Il11Il() {
      return this.l1llI1lII;
   }

   @Generated
   public int l111Ill1lII1I1lll1ll() {
      return this.I11I1lIlII11;
   }

   @Generated
   public boolean Il1II11lIIlI1l111ll() {
      return this.lI1I11II1lI11I11II1llII;
   }

   @Generated
   public I11ll1I1lI l1I11I11IlIlII1l1ll1lll1II11lI() {
      return this.ll1I111IIII1lIlll1lI1I11II;
   }

   @Generated
   public BooleanSetting lII11111IlIl11lII1Il11l1lI() {
      return this.hotbarTotems;
   }

   private boolean l1I11111IlI1I1() {
      return GC.player.lastSprinting && (!GC.player.isSwimming() || !GC.player.lastOnGround);
   }

   @Generated
   public ListSetting.II1Il11l111II11IIl IIIIIIl1l11() {
      return this.I1IlIl1lIII1l;
   }

   public boolean IlI1I11lll1II1lIIIIIIl() {
      return GC.player != null
         && this.isEnabled()
         && this.l1l1IIIIIlI1llIl1 != Integer.MIN_VALUE
         && GC.player.age >= this.l1l1IIIIIlI1llIl1
         && GC.player.age - this.l1l1IIIIIlI1llIl1 <= this.I1111llIIIl1I11lII() + 3
         && this.I1l11IlIllllIIlIIl1lI1I1ll1;
   }

   @EventTarget(4)
   public void onPlayerInput(PlayerInputEvent var1) {
      if (this.IlII11I1IlII1IlIllIlIlIIl1I1l && GC.player != null) {
         var1.II1Il11l111II11IIl(
            this.llI1II1llIll1l1llll11II != null
               ? this.llI1II1llIll1l1llll11II
               : new PlayerInput(false, false, false, false, false, var1.Il1l11I1I1Il1lIl1lI1l().sneak(), false)
         );
      }
   }

   @EventTarget
   public void onPostRenderTick(PostRenderTickEvent var1) {
      if (this.dirty) {
         this.dirty = false;
         this.lII1Il1lllIl1l();
      }
   }

   @Generated
   public int Ill11I1l111ll111ll() {
      return this.llIlI1lI11II1l;
   }

   public static final class II1Il11l111II11IIl {
      private final int IIlIlI111l;
      private float Il11lIllllI1IIl1l1lI111I111l;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }

      private II1Il11l111II11IIl(int var1, float var2) {
         this.IIlIlI111l = var1;
         this.Il11lIllllI1IIl1l1lI111I111l = var2;
      }
   }
}
