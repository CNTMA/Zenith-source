package org.zenith.client.modules.impl.misc;

import baritone.api.BaritoneAPI;
import baritone.api.pathing.goals.GoalXZ;
import com.darkmagician6.eventapi.EventTarget;
import texture2.unimi.dsi.fastutil.ints.Int2ObjectMaps;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ContainerComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ClickSlotC2SPacket;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.InventoryS2CPacket;
import net.minecraft.network.packet.s2c.play.OpenScreenS2CPacket;
import net.minecraft.network.packet.s2c.play.ScreenHandlerSlotUpdateS2CPacket;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.sync.ItemStackHash;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.ButtonSetting;
import org.zenith.Il1ll111lIIlI1ll11lIIl;
import org.zenith.IlIIlI1llIII1I1Il1IIlIl1lIl1lI;
import org.zenith.NumberSetting;
import org.zenith.Module;
import org.zenith.KeyEvent;
import org.zenith.l11llI1Ill1IllIIlI1lllIIlIII;
import org.zenith.StringSetting;
import org.zenith.BooleanSetting;
import org.zenith.ClientTickEvent;
import org.zenith.lI11l1lIlIlI1l;
import org.zenith.lI1l11l1IIIl1l1lIIllIIII;
import org.zenith.lIIlIllIIll1;
import org.zenith.lIllII11I1111llllIl11I;
import org.zenith.PlayerInputEvent;
import org.zenith.ll1lI111IIIIIIIlIl11I11II;
import org.zenith.PacketEvent;
import org.zenith.lll111ll1I1l11l1;
import org.zenith.ModeSetting;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "AutoBuy", category = ModuleCategory.MISC, description = "module.autobuy.description")
@Allow2Generation(level = GenerationLevel.FAST)
public final class AutoBuy extends Module {
   public static final AutoBuy l1IllIlllIlI11l11 = new AutoBuy();
   private static final String l1I1111Il1lI1llI1Ill1III = "module.autoBuy.refreshMode.button";
   private static final String llI11II1l11ll1l111l1II111Il = "module.autoBuy.refreshMode.categories";
   private static final String Il11ll11ll1ll1l1I = "module.autoBuy.refreshMode.pages";
   private static final long llllIII1l1llIll11l = 350L;
   private static final long llI1IlIllIl1II11lI111II1II = 6000L;
   private static final long lI11llI11llllIll1111llI1lll = 4000L;
   private static final long l1IlII11Il1III = 2000L;
   private static final long Il1IIlI111I1ll1IllII = 2500L;
   private static final long lIl1Il1I1Il11I1lIl = 750L;
   private static final long ll1IIlII1ll1l1lIIll11IlIl = 4000L;
   private static final long IlI11l1lI11llIII1II1 = 4500L;
   private static final long llIIIl1Ill1I1l11II = 12000L;
   private static final long llIIIIlI1I11I1 = 2000L;
   private static final long III11Ill11IIllIIIlII1II1I1lll = 4500L;
   private static final long I1I11IlIllI1ll1I11Il = 900L;
   private static final long I111111lI = 600L;
   private static final int II1llI1I11III1III1lIIl1IllI = 4;
   private static final int Il1I1lll1IllIllIIl1I11IIlI1 = 10;
   private static final int II1IIll1I11III1lI1lllIl111 = 12;
   private static final int I1lI1IIlIIllll1 = 2;
   private static final Pattern II1lI1ll11 = Pattern.compile("подождите\\s+(\\range+)\\s*сек");
   private static final Pattern Il11I1l1I1IlII = Pattern.compile("успешно купили.*за\\s*\\$\\s*([0-9][\\range,. ]*)");
   private final ButtonSetting openMenu = new ButtonSetting(
      "module.autoBuy.openMenu", () -> org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI().openTool(3)
   );
   private final NumberSetting discount = new NumberSetting(
      "module.autoBuy.discount", 25.0F, 5.0F, 80.0F, 1.0F, "module.autoBuy.discount.desc", "%"
   );
   private final NumberSetting spendLimit = new NumberSetting(
      "module.autoBuy.spendLimit", 30.0F, 1.0F, 100.0F, 1.0F, "module.autoBuy.spendLimit.desc", "%"
   );
   private final ModeSetting refreshMode = new ModeSetting(
      "module.autoBuy.refreshMode",
      "module.autoBuy.refreshMode.desc",
      "module.autoBuy.refreshMode.button",
      "module.autoBuy.refreshMode.categories",
      "module.autoBuy.refreshMode.pages"
   );
   private final NumberSetting refreshDelay = new NumberSetting(
      "module.autoBuy.refreshDelay", 200.0F, 50.0F, 2000.0F, 10.0F, "module.autoBuy.refreshDelay.desc", "ms"
   );
   private final NumberSetting refreshJitter = new NumberSetting(
      "module.autoBuy.refreshJitter", 10.0F, 0.0F, 200.0F, 5.0F, "module.autoBuy.refreshJitter.desc", "ms"
   );
   private final BooleanSetting fastBuy = new BooleanSetting("module.autoBuy.fastBuy", "module.autoBuy.fastBuy.desc", true);
   private final BooleanSetting shulkers = new BooleanSetting("module.autoBuy.shulkers", "module.autoBuy.shulkers.desc", true);
   private final NumberSetting shulkerProfitPercent = new NumberSetting(
      "module.autoBuy.shulkerProfitPercent",
      18.0F,
      0.0F,
      200.0F,
      1.0F,
      "module.autoBuy.shulkerProfitPercent.desc",
      "%",
      this.shulkers::isEnabled
   );
   private final NumberSetting shulkerProfit = new NumberSetting(
      "module.autoBuy.shulkerProfit", 50000.0F, 0.0F, 1.0E8F, 10000.0F, "module.autoBuy.shulkerProfit.desc", "$", this.shulkers::isEnabled
   );
   private final NumberSetting shulkerValue = new NumberSetting(
      "module.autoBuy.shulkerValue", 100000.0F, 0.0F, 1.0E9F, 10000.0F, "module.autoBuy.shulkerValue.desc", "$", this.shulkers::isEnabled
   );
   private final BooleanSetting bypass = new BooleanSetting("module.autoBuy.bypass", "module.autoBuy.bypass.desc", false);
   private final BooleanSetting anarchyHop = new BooleanSetting("module.autoBuy.anarchyHop", "module.autoBuy.anarchyHop.desc", false);
   private final NumberSetting hopMin = new NumberSetting(
      "module.autoBuy.hopMin", 25.0F, 10.0F, 300.0F, 1.0F, "module.autoBuy.hopMin.desc", "s", this.anarchyHop::isEnabled
   );
   private final NumberSetting hopMax = new NumberSetting(
      "module.autoBuy.hopMax", 35.0F, 10.0F, 300.0F, 1.0F, "module.autoBuy.hopMax.desc", "s", this.anarchyHop::isEnabled
   );
   private final StringSetting anarchies = new StringSetting(
      "module.autoBuy.anarchies",
      "module.autoBuy.anarchies.desc",
      "103-109,202-218,302-311",
      "103-109,202-218,302-311",
      this.anarchyHop::isEnabled
   );
   private final BooleanSetting walk = new BooleanSetting("module.autoBuy.walk", "module.autoBuy.walk.desc", false);
   private final NumberSetting autoParse = new NumberSetting(
      "module.autoBuy.autoParse", 0.0F, 0.0F, 120.0F, 5.0F, "module.autoBuy.autoParse.desc", "min"
   );
   private final NumberSetting setupPages = new NumberSetting(
      "module.autoBuy.setupPages", 3.0F, 1.0F, 10.0F, 1.0F, "module.autoBuy.setupPages.desc", ""
   );
   private final ButtonSetting setup = new ButtonSetting(
      "module.autoBuy.setup", "t", "module.autoBuy.setup.desc", this::l1lII111lIIIl1IIlllI
   );
   private final StringSetting discord = new StringSetting(
         "module.autoBuy.discord", "module.autoBuy.discord.desc", "", "https://discord.com/api/webhooks/..."
      )
      .I1llllIlIlllI1I111();
   private final StringSetting telegramToken = new StringSetting(
         "module.autoBuy.telegramToken", "module.autoBuy.telegramToken.desc", "", "123456:ABC..."
      )
      .I1llllIlIlllI1I111();
   private final StringSetting telegramChat = new StringSetting(
      "module.autoBuy.telegramChat", "module.autoBuy.telegramChat.desc", "", "123456789"
   );
   private final BooleanSetting record = new BooleanSetting("module.autoBuy.record", "module.autoBuy.record.desc", false);
   private final ll1lI111IIIIIIIlIl11I11II llllI11lIlll11l111IIll1lIlI = new ll1lI111IIIIIIIlIl11I11II();
   private final l11llI1Ill1IllIIlI1lllIIlIII lIIIl1lII1llIll11Il1II11 = new l11llI1Ill1IllIIlI1lllIIlIII();
   private final Il1ll111lIIlI1ll11lIIl l1l11l1Il = new Il1ll111lIIlI1ll11lIIl();
   private final IlIIlI1llIII1I1Il1IIlIl1lIl1lI lllIlllIIIII11llIlll1lI1ll1I = new IlIIlI1llIII1I1Il1IIlIl1lIl1lI(
      "autobuy/records",
      true,
      () -> "Funtime 1.21",
      lI1l11l1IIIl1l1lIIllIIII::ll1lI11I11l1Il1II,
      lI1l11l1IIIl1l1lIIllIIII::I1Il11lI11lIIll1l,
      lI1l11l1IIIl1l1lIIllIIII::IIIlIIIll1IlI1lI1ll1,
      lI1l11l1IIIl1l1lIIllIIII::I11IIl1l11IIlI1111
   );
   private final Map<String, Boolean> Il11I11lI1IlllIlIl = new ConcurrentHashMap<>();
   private AutoBuy.l1lll11l1l l1I1llI1l11lIIIllIl1 = AutoBuy.l1lll11l1l.I1I1lIIl1IlIIIIl11l;
   private boolean I1Il1l1lI1ll1lIII11l1Ill;
   private boolean lI111Illl1lI11l;
   private boolean stopRequested;
   private long I11IIIlIllI11lI1l1IIlI1ll1Illl;
   private int I1ll1lIII = -1;
   private int lI1Il1l1lIllllI1III1IlIl1I1 = -1;
   private long seenAt;
   private long lI11lIIIl;
   private int llI1llII1lIl11lIlI;
   private int l1I1l1IlI1lIlIl1l111I;
   private long IlIllIIl11l11ll1ll;
   private long lIl1lI111I;
   private boolean ll1Il1lll1111l = true;
   private long l1lI1ll1l1l1lllIIIIl1lII1;
   private long Ill1Il1Il111I1IIIlII1;
   private long lll1I11III1ll1I111I;
   private boolean lI111l1lII1ll1lI;
   private boolean ll111ll1Il1IlII;
   private long I1IIlI111lII1l;
   private boolean II1Il11lllll;
   private int lIIIl11IIIl11IlII1 = -1;
   private long II11ll11I1l11l1I;
   private long l1IIl11Il11II11l11;
   private long IlI1lIIlIIIl111;
   private AutoBuy.l1I1IlllIlI lI1Il11111Il111;
   private String I1IllII11I11Il;
   private long l11l1111l1IlII11II1IIl;
   private int Il1IIIl11lIIllI1l;
   private String lIlIlI1lI11II11lI1l;
   private final List<Entry<String, List<lI11l1lIlIlI1l>>> Il1l1lllI1lI11Il1I1 = new ArrayList<>();
   private final Map<lI11l1lIlIlI1l, List<l11llI1Ill1IllIIlI1lllIIlIII.l1I1IlllIlI>> lII1II1II1 = new LinkedHashMap<>();
   private Entry<String, List<lI11l1lIlIlI1l>> IIIIIIlI1l1lII;
   private int I1I1III1II;
   private int ll11II1I11II1lI11l111;
   private int I11I1Il1lIIl1l1ll1II1;
   private int l1II11II1111lIIII1II1lll1II;
   private long II1lI11IIIll1Illlll1lIll11;
   private long IlIl1lIl11IllI1I11l1;
   private final ArrayDeque<Long> lII11lI11II11IIllIIl = new ArrayDeque<>();
   private volatile long IlIII1Illll1lIlll;
   private volatile boolean running;
   private volatile long lI1Il1lIIllIl1Ill = -1L;
   private volatile AutoBuy.l1I1IlllIlI llllllIl1l;
   private volatile long ll1lI1l11lIllIIlIII1;
   private volatile int lIIIl11lIlllIII = -1;
   private volatile String IIIllIlIl1l11I1I11I1I1ll1 = "";
   private volatile boolean IIIIl1l1IlIll1III1IllIIlIlI;
   private volatile long lIIIll1IIIlIlIIIll = -1L;
   private volatile boolean llIIllI1Il11I11ll;
   private volatile boolean I1III1I1II11IIIl1llIIllIII1l;
   private volatile boolean Il1Il1I11111llI111lI11II1;
   private volatile boolean I1Illlll11III1111llI111111llI;
   private volatile boolean lIlII111l11lI1llIllI11;
   private volatile int I11IlIIII1lIIlll1lIIllIl1l1I = -1;
   private static final int __avt = __aetherealVaultGate();

   private void II1Il11l111II11IIl(AutoBuy.l1lll11l1l var1) {
      this.l1I1llI1l11lIIIllIl1 = var1;
      this.I11IIIlIllI11lI1l1IIlI1ll1Illl = System.currentTimeMillis();
   }

   private void II1Il11l111II11IIl(ScreenHandler var1, int var2, AutoBuy.l1lll11l1l var3) {
      GC.interactionManager.clickSlot(var1.syncId, var2, 0, SlotActionType.PICKUP, GC.player);
      this.I1ll1lIII = var1.syncId;
      this.II1Il11l111II11IIl(var3);
   }

   private boolean II1Il11l111II11IIl(List<ItemStack> var1, AutoBuy.l1I1IlllIlI var2) {
      ItemStack var3 = lI1l11l1IIIl1l1lIIllIIII.II1Il11I11lIlII1I1l11lIlIIl1l(var1);
      return var3.isEmpty()
         ? this.IIIllIlIl1l11I1I11I1I1ll1.toLowerCase(Locale.ROOT).contains("подозрит")
         : var3.getItem() == var2.I1llllI1l1111.getItem() && lI1l11l1IIIl1l1lIIllIIII.ll1lI11I11l1Il1II(var3) == var2.IIl1I11ll1IllI1IIlI1I1IIl1;
   }

   private void ll1l1II1ll1lI1Il(long var1) {
      if (lI1l11l1IIIl1l1lIIllIIII.IlI1lllII1IllIl11I1lIIIl() == this.lIIIl11IIIl11IlII1) {
         if (!this.lI111l1lII1ll1lI) {
            this.lI111l1lII1ll1lI = true;
            this.Ill1Il1Il111I1IIIlII1 = var1 + (this.bypass.isEnabled() ? 500L : ThreadLocalRandom.current().nextLong(2000L, 4501L));
         }

         if (var1 >= this.Ill1Il1Il111I1IIIlII1) {
            this.lI1I11IIII1l1IlI1Il1l11I();
         }
      } else {
         this.lI111l1lII1ll1lI = false;
         long var3 = var1 - this.lll1I11III1ll1I111I;
         if (var3 >= 12000L) {
            this.I1IllII11I11Il = null;
            this.lIIIl11IIIl11IlII1 = lI1l11l1IIIl1l1lIIllIIII.IlI1lllII1IllIl11I1lIIIl();
            I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI("AutoBuy: не удалось перейти на другую анархию — остаюсь здесь");
            this.lI1I11IIII1l1IlI1Il1l11I();
         } else {
            if (this.llIIllI1Il11I11ll) {
               this.llIIllI1Il11I11ll = false;
               int var5 = this.IIlIllII11IlIl1l1Il();
               if (var5 >= 0) {
                  this.l1I1IlllIlI(var5, var1);
                  return;
               }
            }

            if (!this.ll111ll1Il1IlII && var3 >= 4500L && this.I1IllII11I11Il == null) {
               this.ll111ll1Il1IlII = true;
               this.lIIlIlll1IlIl1("an " + this.lIIIl11IIIl11IlII1);
            }
         }
      }
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      this.lllIlllIIIII11llIlll1lI1ll1I.II1Il11l111II11IIl(var1.lII11l1II11lllI111I1l1I1l1(), var1.Ill1ll1I11l1lllIIl());
      if (var1.Ill1ll1I11l1lllIIl() && this.isEnabled()) {
         Packet var2 = var1.lII11l1II11lllI111I1l1I1l1();
         if (var2 instanceof InventoryS2CPacket var3) {
            this.II1Il11l111II11IIl(var3);
         } else if (var2 instanceof ScreenHandlerSlotUpdateS2CPacket var4) {
            this.II1Il11l111II11IIl(var4);
         } else if (var2 instanceof OpenScreenS2CPacket var5) {
            this.IIIllIlIl1l11I1I11I1I1ll1 = var5.getName().getString();
         } else if (var2 instanceof GameMessageS2CPacket var6 && !var6.overlay()) {
            this.I111I1III11111IIIlIllll11ll(var6.content().getString().toLowerCase(Locale.ROOT));
         }
      }
   }

   private boolean I1Il11lI11lIIll1l(long var1) {
      if (this.anarchyHop.isEnabled()
         && var1 >= this.l1lI1ll1l1l1lllIIIIl1lII1
         && this.llllllIl1l == null
         && this.lI1Il11111Il111 == null
         && (this.l1I1llI1l11lIIIllIl1 == AutoBuy.l1lll11l1l.IIl11ll1IIlIIll1lIl111I1lI || this.l1I1llI1l11lIIIllIl1 == AutoBuy.l1lll11l1l.lIlIlIIlIllIl1ll)) {
         int var3 = this.IIlIllII11IlIl1l1Il();
         if (var3 < 0) {
            this.lIllI1IIIllIl1();
            return false;
         } else {
            this.l1I1IlllIlI(var3, var1);
            return true;
         }
      } else {
         return false;
      }
   }

   public l11llI1Ill1IllIIlI1lllIIlIII IIIl1IIll() {
      if (__avt == 23070) {
         return this.lIIIl1lII1llIll11Il1II11;
      } else {
         throw new IllegalStateException();
      }
   }

   public int IlllIII1l1II11II1ll1I1IIlI1I() {
      return lI1l11l1IIIl1l1lIIllIIII.IlI1lllII1IllIl11I1lIIIl();
   }

   private void reset() {
      this.Il11I11lI1IlllIlIl.clear();
      this.Il1l1lllI1lI11Il1I1.clear();
      this.lII1II1II1.clear();
      this.IIIIIIlI1l1lII = null;
      this.ll11II1I11II1lI11l111 = 0;
      this.I11I1Il1lIIl1l1ll1II1 = 0;
      this.l1I1llI1l11lIIIllIl1 = AutoBuy.l1lll11l1l.I1I1lIIl1IlIIIIl11l;
      this.stopRequested = false;
      this.I1ll1lIII = -1;
      this.lI1Il1l1lIllllI1III1IlIl1I1 = -1;
      this.llI1llII1lIl11lIlI = 0;
      this.l1I1l1IlI1lIlIl1l111I = 0;
      this.IlIllIIl11l11ll1ll = 0L;
      this.lIl1lI111I = 0L;
      this.lIIIl11IIIl11IlII1 = -1;
      this.lI1Il11111Il111 = null;
      this.llllllIl1l = null;
      this.I1IllII11I11Il = null;
      this.l11l1111l1IlII11II1IIl = 0L;
      this.Il1IIIl11lIIllI1l = 0;
      this.l1II11II1111lIIII1II1lll1II = 0;
      this.II1lI11IIIll1Illlll1lIll11 = 0L;
      this.IlIl1lIl11IllI1I11l1 = 0L;
      this.lII11lI11II11IIllIIl.clear();
      this.IlIII1Illll1lIlll = 0L;
      this.ll1lI1l11lIllIIlIII1 = 0L;
      this.I1IIlI111lII1l = 0L;
      this.II1Il11lllll = false;
      this.lIIIl11lIlllIII = -1;
      this.IIIIl1l1IlIll1III1IllIIlIlI = false;
      this.lIIIll1IIIlIlIIIll = -1L;
      this.llIIllI1Il11I11ll = false;
      this.I1III1I1II11IIIl1llIIllIII1l = false;
      this.Il1Il1I11111llI111lI11II1 = false;
      this.I1Illlll11III1111llI111111llI = false;
      this.lIlII111l11lI1llIllI11 = false;
      this.I11IlIIII1lIIlll1lIIllIl1l1I = -1;
   }

   public long II1Il11l111II11IIl(lI11l1lIlIlI1l var1) {
      long var2 = this.llllI11lIlll11l111IIll1lIlI.l1IIl11lI(var1);
      if (var2 > 0L) {
         return var2;
      }

      l11llI1Ill1IllIIlI1lllIIlIII.II1Il11l111II11IIl var4 = this.lIIIl1lII1llIll11Il1II11.I1llIIl1l11lIIl1IlIIl1(var1.RotationManager());
      return var4 != null && var4.llII1lllIll1l11() >= 3 ? var4.IIIlIllllI1IlIll() * (100L - this.llIllllIlI1l1lllI1II1Illl()) / 100L : -1L;
   }

   public int lIII1Ill1III11IIll1IllI1ll1lII() {
      return this.I11I1Il1lIIl1l1ll1II1;
   }

   private void II1Il11l111II11IIl(int var1, int var2, int var3, SlotActionType var4) {
      ClientPlayNetworkHandler var5 = GC.getNetworkHandler();
      if (var5 != null) {
         var5.sendPacket(new ClickSlotC2SPacket(var1, var2, (short)var3, (byte)0, var4, Int2ObjectMaps.emptyMap(), ItemStackHash.EMPTY));
      }
   }

   private void lIIlIlll1IlIl1(String var1) {
      this.I1IllII11I11Il = var1;
      this.Il1IIIl11lIIllI1l = 0;
   }

   private void lI1I11IIII1l1IlI1Il1l11I() {
      this.lIllI1IIIllIl1();
      if (this.walk.isEnabled() && this.I1Il1lll1II()) {
         this.II1Il11l111II11IIl(AutoBuy.l1lll11l1l.lI1I1lIIl1I1lI);
      } else {
         this.II1Il11l111II11IIl(AutoBuy.l1lll11l1l.I1I1lIIl1IlIIIIl11l);
      }
   }

   private void lIllllII11IIIll11I(long var1) {
      AutoBuy.l1I1IlllIlI var3 = this.llllllIl1l != null ? this.llllllIl1l : this.lI1Il11111Il111;
      if (this.IIIIl1l1IlIll1III1IllIIlIlI) {
         this.IIIIl1l1IlIll1III1IllIIlIlI = false;
         if (var3 != null) {
            this.II1Il11l111II11IIl(var3, this.lIIIll1IIIlIlIIIll);
         }

         this.lIIIll1IIIlIlIIIll = -1L;
         this.lI1IIIl1IlII111ll1IlI1111I11();
      } else if (this.I1III1I1II11IIIl1llIIllIII1l || this.Il1Il1I11111llI111lI11II1) {
         this.I1III1I1II11IIIl1llIIllIII1l = false;
         this.Il1Il1I11111llI111lI11II1 = false;
         this.lI1IIIl1IlII111ll1IlI1111I11();
      } else if (var3 == null) {
         if (this.l1I1llI1l11lIIIllIl1 == AutoBuy.l1lll11l1l.llIllIlI1I11llIII11lI1I1l1Il && var1 - this.I11IIIlIllI11lI1l1IIlI1ll1Illl > 2500L) {
            this.II1Il11l111II11IIl(AutoBuy.l1lll11l1l.IIl11ll1IIlIIll1lIl111I1lI);
         }
      } else {
         long var4 = var3.Il1IIll1l1lI1l1Il1lIlI != 0L ? var1 - var3.Il1IIll1l1lI1l1Il1lIlI : var1 - var3.lI1llI1ll1lll1l;
         long var6 = var3.Il1IIll1l1lI1l1Il1lIlI != 0L ? 2500L : 2000L;
         if (var4 > var6) {
            this.l11l1I1ll1I11l1ll1l11lI1l1l();
         }
      }
   }

   private boolean l1I1IlllIlI(lI11l1lIlIlI1l var1, ItemStack var2) {
      if (!var1.I1I11ll1ll1l1lIlIllIl()) {
         return false;
      }

      ll1lI111IIIIIIIlIl11I11II.l1I1IlllIlI var3 = this.llllI11lIlll11l111IIll1lIlI.l1lll11l1l(var1);

      for (texture2.unimi.dsi.fastutil.objects.Object2IntMap.Entry var5 : var2.getEnchantments().getEnchantmentEntries()) {
         String var6 = ((RegistryEntry)var5.getKey()).getIdAsString();
         if (var6.endsWith(":thorns") && !var3.lIlIlIIlIlII11l) {
            return true;
         }

         if (var6.endsWith(":knockback") && !var3.l1IllIIlll11IIIIlIIlI1Il) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void onDisable() {
      this.running = false;
      if (this.lllIlllIIIII11llIlll1lI1ll1I.isActive()) {
         this.lllIlllIIIII11llIlll1lI1ll1I.stop();
         I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("AutoBuy: лог сохранён — " + this.lllIlllIIIII11llIlll1lI1ll1I.getFile().getPath());
      }

      if (this.l1II11II1111lIIII1II1lll1II > 0) {
         I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III(
            "AutoBuy: куплено лотов "
               + this.l1II11II1111lIIII1II1lll1II
               + " на "
               + IIlIlIl11II1I(this.II1lI11IIIll1Illlll1lIll11)
               + ", по рынку это +"
               + IIlIlIl11II1I(this.IlIl1lIl11IllI1I11l1)
         );
      }

      this.stopWalking();
      super.onDisable();
   }

   public int llIIl111I11llI1II11l11l1II1ll() {
      return this.ll11II1I11II1lI11l111;
   }

   private void stopWalking() {
      try {
         BaritoneAPI.getProvider().getPrimaryBaritone().getPathingBehavior().cancelEverything();
      } catch (Throwable var2) {
      }
   }

   @EventTarget
   public void onKey(KeyEvent var1) {
      if (var1.getKeyCode() == 256 && var1.I1IlllII1ll1() == 1 && GC.currentScreen instanceof GenericContainerScreen) {
         if (this.II1l1II1111Il1Il()) {
            this.II11l11l1IllIlllI();
            I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("AutoBuy: автосетап прерван, собранные цены сохранены");
         } else {
            this.ButtonSetting("остановлен");
         }
      }
   }

   public int llIllllIlI1l1lllI1II1Illl() {
      return Math.round(this.discount.IlIIl1IIl1IlI1IIl1Il1());
   }

   private void I1llI1l111() {
      this.lII1II1II1.forEach(this.lIIIl1lII1llIll11Il1II11::II1Il11l111II11IIl);
      this.lIIIl1lII1llIll11Il1II11.save();
      this.lII1II1II1.clear();
      this.IIIIIIlI1l1lII = null;
      this.I11I1Il1lIIl1l1ll1II1++;
      this.II1Il11l111II11IIl(AutoBuy.l1lll11l1l.I1l1lIlIlII1llI1l11lI);
   }

   @EventTarget
   public void onClientTick(ClientTickEvent var1) {
      if (this.stopRequested) {
         this.stopRequested = false;
         this.setToggled(false);
      } else if (GC.player != null && GC.world != null && GC.interactionManager != null) {
         long var2 = System.currentTimeMillis();
         this.lllIlllIIIII11llIlll1lI1ll1I.tick();
         long var4 = lI1l11l1IIIl1l1lIIllIIII.IIIlIIIll1IlI1lI1ll1();
         if (var4 >= 0L) {
            this.lI1Il1lIIllIl1Ill = var4;
         }

         this.lIllll1l1II1Il1Il(var2);
         this.ll1lI11I11l1Il1II(var2);
         if (!this.stopRequested) {
            if (!this.II1IIIII1ll1IIIl1lI1l1IIlI1I(var2)) {
               if (this.l1I1llI1l11lIIIllIl1 == AutoBuy.l1lll11l1l.llIllIlI1I11llIII11lI1I1l1Il || this.lI1Il11111Il111 != null || this.llllllIl1l != null) {
                  this.lIllllII11IIIll11I(var2);
               }

               if (!this.running || !this.I1Il11lI11lIIll1l(var2)) {
                  if (this.running
                     && this.autoParse.IlIIl1IIl1IlI1IIl1Il1() > 0.0F
                     && this.l1I1llI1l11lIIIllIl1 == AutoBuy.l1lll11l1l.IIl11ll1IIlIIll1lIl111I1lI
                     && this.llllllIl1l == null
                     && var2 - this.l1IIl11Il11II11l11 >= (long)(this.autoParse.IlIIl1IIl1IlI1IIl1Il1() * 60000.0F)) {
                     this.I1lIlIlII1111l();
                  }

                  switch (this.l1I1llI1l11lIIIllIl1) {
                     case I1I1lIIl1IlIIIIl11l:
                        this.IIl1l1IlII11lI1();
                        return;
                     case l1llII1lIII1III1lll:
                     case IIl11I11l1I:
                     case IIl11ll1IIlIIll1lIl111I1lI:
                     case lIlIlIIlIllIl1ll:
                     case lII1Il11lIl1II1I1:
                     case llIllIlI1I11llIII11lI1I1l1Il:
                     default:
                        ScreenHandler var6 = this.lII1IIl1I1Ill1l1l11llI11();
                        if (var6 == null) {
                           this.lI1II1ll1IIlI1l1lIl1(var2);
                           return;
                        } else {
                           List var7 = lI1l11l1IIIl1l1lIIllIIII.Ill111IlI11l(var6);
                           if (var6.syncId != this.lI1Il1l1lIllllI1III1IlIl1I1) {
                              this.lI1Il1l1lIllllI1III1IlIl1I1 = var6.syncId;
                              this.seenAt = var2;
                              this.lI11lIIIl = this.III1lIl1lllI1lI1lllIl1I1I1Il();
                              if (lI1l11l1IIIl1l1lIIllIIII.IIlIlll11I1III1IIlIl111111ll(var7)) {
                                 this.ll1lI1l11lIllIIlIII1 = var2;
                              }
                           }

                           if (lI1l11l1IIIl1l1lIIllIIII.IIlIlll11I1III1IIlIl111111ll(var7)
                              || lI1l11l1IIIl1l1lIIllIIII.CloudPresence(var7)
                              || lI1l11l1IIIl1l1lIIllIIII.I1lll11Il1l1lIllIll(var7) >= 0) {
                              this.I1IIlI111lII1l = var2;
                              this.II1Il11lllll = false;
                           }

                           switch (this.l1I1llI1l11lIIIllIl1) {
                              case l1llII1lIII1III1lll:
                                 this.II1Il11l111II11IIl(var6, var7, var2);
                                 break;
                              case IIl11I11l1I:
                                 this.l1I1IlllIlI(var6, var7, var2);
                                 break;
                              case IIl11ll1IIlIIll1lIl111I1lI:
                                 this.IllI1l1l1(var6, var7, var2);
                                 break;
                              case lIlIlIIlIllIl1ll:
                                 this.lIIl11l111lIIl1ll(var6, var7, var2);
                                 break;
                              case lII1Il11lIl1II1I1:
                                 this.l1IIl11lI(var6, var7, var2);
                              case llIllIlI1I11llIII11lI1I1l1Il:
                              case lI1IIII1lllllll1IIlI:
                              case ll1ll111Ill:
                              case lI1I1lIIl1I1lI:
                              case I1l1lIlIlII1llI1l11lI:
                              default:
                                 break;
                              case II1IIIllll111Il1Illl1:
                                 this.I1lIIII1III1lIlIl1l(var6, var7, var2);
                           }

                           return;
                        }
                     case lI1IIII1lllllll1IIlI:
                        if (--this.l1I1l1IlI1lIlIl1l111I <= 0) {
                           this.II1Il11l111II11IIl(AutoBuy.l1lll11l1l.I1I1lIIl1IlIIIIl11l);
                        }

                        return;
                     case ll1ll111Ill:
                        this.ll1l1II1ll1lI1Il(var2);
                        return;
                     case lI1I1lIIl1I1lI:
                        if (var2 >= this.II11ll11I1l11l1I || !this.Il1IIIlI1llI1l1lII111IIl11l1I()) {
                           this.stopWalking();
                           this.II1Il11l111II11IIl(AutoBuy.l1lll11l1l.I1I1lIIl1IlIIIIl11l);
                        }

                        return;
                     case I1l1lIlIlII1llI1l11lI:
                        this.I1lllII11Il(var2);
                  }
               }
            }
         }
      }
   }

   private void lIIl11l111lIIl1ll(ScreenHandler var1, List<ItemStack> var2, long var3) {
      if (lI1l11l1IIIl1l1lIIllIIII.CloudPresence(var2)) {
         if (this.II1Il11l111II11IIl(var1, var3)) {
            this.II1Il11l111II11IIl(var1, 49, AutoBuy.l1lll11l1l.IIl11ll1IIlIIll1lIl111I1lI, var3);
         }
      } else {
         this.II1Il11l111II11IIl(AutoBuy.l1lll11l1l.IIl11ll1IIlIIll1lIl111I1lI);
         this.IllI1l1l1(var1, var2, var3);
      }
   }

   private int UserSearchApi(List<ItemStack> var1) {
      int var2 = -1;
      double var3 = 0.0;
      AutoBuy.l1I1IlllIlI var5 = null;

      for (int var6 = 0; var6 < Math.min(45, var1.size()); var6++) {
         AutoBuy.II1Il11l111II11IIl var7 = this.lllI1l1lllIl1l1((ItemStack)var1.get(var6));
         if (var7 != null && var7.lI11111lll11lll111lII1I1lI > var3) {
            var2 = var6;
            var3 = var7.lI11111lll11lll111lII1I1lI;
            var5 = var7.lI1l1IlllIll111I1Il1I1I11;
         }
      }

      if (var2 >= 0 && GC.player.getInventory().getEmptySlot() == -1) {
         this.ButtonSetting("инвентарь полон — стоп");
         return -1;
      }

      if (var5 != null) {
         this.Il11I11lI1IlllIlIl.put(var5.I1I111lllIlll11I1IllI1Ill, Boolean.TRUE);
      }

      this.lI1Il11111Il111 = var5;
      return var2;
   }

   private ScreenHandler lII1IIl1I1Ill1l1l11llI11() {
      ScreenHandler var1 = GC.player.currentScreenHandler;
      return GC.currentScreen instanceof GenericContainerScreen && var1 != null && var1.syncId != 0 ? var1 : null;
   }

   public void II11l11l1IllIlllI() {
      if (this.II1l1II1111Il1Il()) {
         this.lIIIl1lII1llIll11Il1II11.save();
         this.Il1l1lllI1lI11Il1I1.clear();
         this.IIIIIIlI1l1lII = null;
         if (this.I1Il1l1lI1ll1lIII11l1Ill) {
            this.stopRequested = true;
         } else {
            this.II1Il11l111II11IIl(AutoBuy.l1lll11l1l.I1I1lIIl1IlIIIIl11l);
         }
      }
   }

   private void l1I1IlllIlI(int var1, long var2) {
      this.lIIIl11IIIl11IlII1 = var1;
      this.lIIlIlll1IlIl1("an " + var1);
      this.lll1I11III1ll1I111I = var2;
      this.Ill1Il1Il111I1IIIlII1 = var2 + 12000L;
      this.lI111l1lII1ll1lI = false;
      this.ll111ll1Il1IlII = false;
      this.llIIllI1Il11I11ll = false;
      this.II1Il11l111II11IIl(AutoBuy.l1lll11l1l.ll1ll111Ill);
   }

   private static String translate(String var0) {
      return org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate(var0);
   }

   private boolean Il1IIIlI1llI1l1lII111IIl11l1I() {
      try {
         return BaritoneAPI.getProvider().getPrimaryBaritone().getCustomGoalProcess().isActive();
      } catch (Throwable var2) {
         return false;
      }
   }

   private void lI1II1ll1IIlI1l1lIl1(long var1) {
      if ((this.l1I1llI1l11lIIIllIl1 == AutoBuy.l1lll11l1l.IIl11ll1IIlIIll1lIl111I1lI || this.l1I1llI1l11lIIIllIl1 == AutoBuy.l1lll11l1l.lIlIlIIlIllIl1ll)
         && !this.II1Il11lllll) {
         if (this.llllllIl1l == null && this.lI1Il11111Il111 == null) {
            if (GC.currentScreen != null) {
               this.I1IIlI111lII1l = var1;
            } else {
               if (var1 - this.I1IIlI111lII1l >= 750L) {
                  this.l11l1I1ll1I11l1ll1l11lI1l1l();
               }
            }
         }
      } else {
         this.I1IlII1l1l1lll(var1);
      }
   }

   private void I111I1III11111IIIlIllll11ll(String var1) {
      if (var1.contains("успешно купили")) {
         Matcher var2 = Il11I1l1I1IlII.matcher(var1);
         this.lIIIll1IIIlIlIIIll = var2.find() ? ColorSetting(var2.group(1)) : -1L;
         this.IIIIl1l1IlIll1III1IllIIlIlI = true;
      } else if (var1.contains("сервер заполнен") || var1.contains("были кикнуты при подключении") || var1.contains("уже подключены к этому серверу")) {
         this.llIIllI1Il11I11ll = true;
      } else if (var1.contains("уже купили")) {
         this.I1III1I1II11IIIl1llIIllIII1l = true;
      } else if (var1.contains("не хватает") || var1.contains("недостаточно монет") || var1.contains("недостаточно средств")) {
         this.Il1Il1I11111llI111lI11II1 = true;
      } else if (var1.contains("не так быстро")) {
         this.lIlII111l11lI1llIllI11 = true;
      } else if (var1.contains("недоступна в режиме afk")) {
         this.I1Illlll11III1111llI111111llI = true;
      } else {
         Matcher var3 = II1lI1ll11.matcher(var1);
         if (var3.find()) {
            this.I11IlIIII1lIIlll1lIIllIl1l1I = Integer.parseInt(var3.group(1));
         }
      }
   }

   public String getStatus() {
      if (!this.isEnabled()) {
         return translate("module.autoBuy.status.off");
      }

      long var1 = System.currentTimeMillis();
      if (this.I11IlIIII1lIIlll1lIIllIl1l1I <= 0 && (this.I1IllII11I11Il == null || this.l11l1111l1IlII11II1IIl <= var1 + 1000L)) {
         AutoBuy.l1I1IlllIlI var3 = this.llllllIl1l != null ? this.llllllIl1l : this.lI1Il11111Il111;

         return switch (this.l1I1llI1l11lIIIllIl1) {
            case I1I1lIIl1IlIIIIl11l, l1llII1lIII1III1lll, IIl11I11l1I -> translate("module.autoBuy.status.open");
            case IIl11ll1IIlIIll1lIl111I1lI, lIlIlIIlIllIl1ll -> var3 != null
               ? translate("module.autoBuy.status.buying").replace("{item}", var3.l1llI11ll1111.name())
               : translate("module.autoBuy.status.refresh").replace("{mode}", translate(this.refreshMode.get()));
            case lII1Il11lIl1II1I1, llIllIlI1I11llIII11lI1I1l1Il -> translate("module.autoBuy.status.buying")
               .replace("{item}", var3 == null ? "…" : var3.l1llI11ll1111.name());
            case lI1IIII1lllllll1IIlI -> translate("module.autoBuy.status.afk");
            case ll1ll111Ill -> translate("module.autoBuy.status.hop")
               .replace("{n}", this.lIIIl11IIIl11IlII1 < 0 ? "?" : String.valueOf(this.lIIIl11IIIl11IlII1))
               .replace("{s}", String.valueOf(Math.max(0L, (this.Ill1Il1Il111I1IIIlII1 - var1) / 1000L)));
            case lI1I1lIIl1I1lI -> translate("module.autoBuy.status.walk");
            case I1l1lIlIlII1llI1l11lI, II1IIIllll111Il1Illl1 -> translate("module.autoBuy.status.setup")
               .replace("{done}", String.valueOf(this.I11I1Il1lIIl1l1ll1II1))
               .replace("{total}", String.valueOf(this.ll11II1I11II1lI11l111))
               .replace("{item}", this.IIIIIIlI1l1lII == null ? "…" : this.IIIIIIlI1l1lII.getKey());
         };
      } else {
         return translate("module.autoBuy.status.cooldown").replace("{s}", String.valueOf(Math.max(1L, (this.l11l1111l1IlII11II1IIl - var1) / 1000L)));
      }
   }

   public boolean II1l1II1111Il1Il() {
      return this.isEnabled()
         && (this.l1I1llI1l11lIIIllIl1 == AutoBuy.l1lll11l1l.I1l1lIlIlII1llI1l11lI || this.l1I1llI1l11lIIIllIl1 == AutoBuy.l1lll11l1l.II1IIIllll111Il1Illl1);
   }

   private void ll1lI11I11l1Il1II(long var1) {
      if (this.I1IllII11I11Il != null && var1 >= this.l11l1111l1IlII11II1IIl) {
         if (GC.currentScreen instanceof GenericContainerScreen) {
            GC.player.closeHandledScreen();
            this.l11l1111l1IlII11II1IIl = var1 + 100L;
         } else {
            this.lIlIlI1lI11II11lI1l = this.I1IllII11I11Il;
            this.I1IllII11I11Il = null;
            this.l11l1111l1IlII11II1IIl = var1 + 350L;
            GC.player.networkHandler.sendChatCommand(this.lIlIlI1lI11II11lI1l);
            this.I11IIIlIllI11lI1l1IIlI1ll1Illl = var1;
         }
      }
   }

   private void II1Il11l111II11IIl(InventoryS2CPacket var1) {
      if (var1.syncId() != 0 && this.running) {
         List var2 = var1.contents();
         List var3 = var2.subList(0, Math.max(0, var2.size() - 36));
         long var4 = System.currentTimeMillis();
         boolean var6 = lI1l11l1IIIl1l1lIIllIIII.IIlIlll11I1III1IIlIl111111ll(var3);
         if (var6) {
            this.lIIIl11lIlllIII = var1.syncId();
            this.ll1lI1l11lIllIIlIII1 = var4;
            long var7 = 0L;

            for (int var9 = 0; var9 < Math.min(45, var3.size()); var9++) {
               if (lI1l11l1IIIl1l1lIIllIIII.ll1lI11I11l1Il1II((ItemStack)var3.get(var9)) != Long.MAX_VALUE) {
                  var7++;
               }
            }

            this.IlIII1Illll1lIlll += var7;
         }

         if (this.III111I11l1l1lI1I1()) {
            if (!var6) {
               AutoBuy.l1I1IlllIlI var12 = this.llllllIl1l;
               if (var12 != null && var12.Il1IIll1l1lI1l1Il1lIlI == 0L && var4 - var12.lI1llI1ll1lll1l <= 2000L) {
                  int var13 = lI1l11l1IIIl1l1lIIllIIII.I1lll11Il1l1lIllIll(var3);
                  if (var13 >= 0 && this.II1Il11l111II11IIl(var3, var12)) {
                     this.IIIIl1l1IlIll1III1IllIIlIlI = false;
                     this.I1III1I1II11IIIl1llIIllIII1l = false;
                     var12.Il1IIll1l1lI1l1Il1lIlI = var4;
                     this.II1Il11l111II11IIl(var1.syncId(), var1.revision(), var13, SlotActionType.PICKUP);
                  }
               }
            } else if (this.llllllIl1l == null) {
               int var11 = -1;
               AutoBuy.II1Il11l111II11IIl var8 = null;

               for (int var14 = 0; var14 < Math.min(45, var3.size()); var14++) {
                  AutoBuy.II1Il11l111II11IIl var10 = this.lllI1l1lllIl1l1((ItemStack)var3.get(var14));
                  if (var10 != null && (var8 == null || var10.lI11111lll11lll111lII1I1lI > var8.lI11111lll11lll111lII1I1lI)) {
                     var11 = var14;
                     var8 = var10;
                  }
               }

               if (var8 != null && this.l1IIII1l1ll11l11l1I1l1l1llll1l()) {
                  this.II1Il11l111II11IIl(var1.syncId(), var1.revision(), var11, var8);
               }
            }
         }
      }
   }

   public Il1ll111lIIlI1ll11lIIl l1l11IIll1I111() {
      return this.l1l11l1Il;
   }

   public void l1lII111lIIIl1IIlllI() {
      if (this.isEnabled()) {
         this.I1lIlIlII1111l();
      } else {
         this.lI111Illl1lI11l = true;
         this.setToggled(true);
      }
   }

   private AutoBuy.II1Il11l111II11IIl lllI1l1lllIl1l1(ItemStack var1) {
      if (!lI1l11l1IIIl1l1lIIllIIII.I1lllII11Il(var1)) {
         return null;
      }

      String var2 = lI1l11l1IIIl1l1lIIllIIII.IlllI1l1llII1II1II1llllII1I1l(var1);
      if (this.Il11I11lI1IlllIlIl.containsKey(var2)) {
         return null;
      }

      long var3 = lI1l11l1IIIl1l1lIIllIIII.ll1lI11I11l1Il1II(var1);
      long var5 = this.lI1Il1lIIllIl1Ill;
      if (var5 <= 0L || var3 > (float)var5 * this.spendLimit.IlIIl1IIl1IlI1IIl1Il1() / 100.0) {
         return null;
      }

      if (this.llllI11lIlll11l111IIll1lIlI.I1Il1IlIl1llIlIl1Il1l1IlllI()
         && this.llllI11lIlll11l111IIll1lIlI.ll1lIlI11I1l11lll1ll(lI1l11l1IIIl1l1lIIllIIII.l1II1IlIlIlIlI11I1(var1))) {
         return null;
      }

      lI11l1lIlIlI1l var7 = lll111ll1I1l11l1.II1Il11l111II11IIl(var1, this.llllI11lIlll11l111IIll1lIlI);
      if (var7 != null) {
         if (!this.II1Il11l111II11IIl(var7, var1)) {
            return null;
         } else {
            long var18 = this.II1Il11l111II11IIl(var7);
            long var19 = lI1l11l1IIIl1l1lIIllIIII.I1Il11lI11lIIll1l(var1);
            if (var18 > 0L && var19 <= var18) {
               l11llI1Ill1IllIIlI1lllIIlIII.II1Il11l111II11IIl var20 = this.lIIIl1lII1llIll11Il1II11.I1llIIl1l11lIIl1IlIIl1(var7.RotationManager());
               long var13 = var20 == null ? 0L : var20.IIIlIllllI1IlIll();
               int var15 = lIIlIllIIll1.II1IIIl1ll111III11II1IlllII1(var1);
               double var21 = var13 > 0L ? 1.0 - (double)var19 / var13 : 1.0 - (double)var19 / var18;
               return new AutoBuy.II1Il11l111II11IIl(new AutoBuy.l1I1IlllIlI(var2, var7, var1.copy(), var15, var3, var19, var13), Math.max(var21, 1.0E-6));
            } else {
               return null;
            }
         }
      } else if (!this.shulkers.isEnabled()) {
         return null;
      } else {
         ContainerComponent var8 = (ContainerComponent)var1.get(DataComponentTypes.CONTAINER);
         if (var8 == null) {
            return null;
         } else {
            AutoBuy.IllI1l1l1 var9 = new AutoBuy.IllI1l1l1();
            this.II1Il11l111II11IIl(var8, 0, var9);
            if (var9.IlIlll1llIlIl1llI1llIlI == null) {
               return null;
            } else {
               long var10 = var9.I1IIlI1IIllll11I1l1lIIl * Math.max(1, var1.getCount());
               long var12 = var9.l1I1l1lll11llIl1IlIII1lI11l1 * Math.max(1, var1.getCount());
               long var14 = var10 - var3;
               if (var10 >= (long)this.shulkerValue.IlIIl1IIl1IlI1IIl1Il1()
                  && var14 >= (long)this.shulkerProfit.IlIIl1IIl1IlI1IIl1Il1()
                  && var14 >= (long)Math.ceil((double)var3 * this.shulkerProfitPercent.IlIIl1IIl1IlI1IIl1Il1() / 100.0)) {
                  double var16 = var12 > 0L ? 1.0 - (double)var3 / var12 : 1.0E-6;
                  return new AutoBuy.II1Il11l111II11IIl(
                     new AutoBuy.l1I1IlllIlI(var2, var9.IlIlll1llIlIl1llI1llIlI, var1.copy(), 1, var3, var3, var12), Math.max(var16, 1.0E-6)
                  );
               } else {
                  return null;
               }
            }
         }
      }
   }

   private void II1Il11l111II11IIl(ScreenHandlerSlotUpdateS2CPacket var1) {
      if (this.running && var1.getSyncId() == this.lIIIl11lIlllIII) {
         this.ll1lI1l11lIllIIlIII1 = System.currentTimeMillis();
      }

      if (this.III111I11l1l1lI1I1() && var1.getSyncId() == this.lIIIl11lIlllIII && var1.getSlot() >= 0 && var1.getSlot() < 45 && this.llllllIl1l == null) {
         AutoBuy.II1Il11l111II11IIl var2 = this.lllI1l1lllIl1l1(var1.getStack());
         if (var2 != null && this.l1IIII1l1ll11l11l1I1l1l1llll1l()) {
            this.II1Il11l111II11IIl(var1.getSyncId(), var1.getRevision(), var1.getSlot(), var2);
         }
      }
   }

   private void IllI1l1l1(ScreenHandler var1, List<ItemStack> var2, long var3) {
      if (lI1l11l1IIIl1l1lIIllIIII.CloudPresence(var2)) {
         this.lIIl11l111lIIl1ll(var1, var2, var3);
      } else {
         int var5 = lI1l11l1IIIl1l1lIIllIIII.I1lll11Il1l1lIllIll(var2);
         if (var5 >= 0) {
            this.l1IIl11lI(var1, var2, var3);
         } else if (lI1l11l1IIIl1l1lIIllIIII.IIlIlll11I1III1IIlIl111111ll(var2)) {
            this.llI1llII1lIl11lIlI = 0;
            this.lIIIl11lIlllIII = var1.syncId;
            if (this.llllllIl1l == null) {
               if (!this.fastBuy.isEnabled() && this.ll1lI1l11lIllIIlIII1 > this.lIl1lI111I && var3 - this.ll1lI1l11lIllIIlIII1 >= 50L) {
                  this.lIl1lI111I = this.ll1lI1l11lIllIIlIII1;
                  int var6 = this.UserSearchApi(var2);
                  if (var6 >= 0) {
                     GC.interactionManager.clickSlot(var1.syncId, var6, 0, SlotActionType.QUICK_MOVE, GC.player);
                     this.I1ll1lIII = var1.syncId;
                     this.II1Il11l111II11IIl(AutoBuy.l1lll11l1l.lII1Il11lIl1II1I1);
                     return;
                  }
               }

               this.l1lll11l1l(var1, var2, var3);
            }
         } else {
            if (this.llllllIl1l == null && (this.II1Il11lllll ? var3 - this.I11IIIlIllI11lI1l1IIlI1ll1Illl > 6000L : var3 - this.I1IIlI111lII1l >= 750L)) {
               this.l11l1I1ll1I11l1ll1l11lI1l1l();
            }
         }
      }
   }

   private int IIlIllII11IlIl1l1Il() {
      ArrayList var1 = new ArrayList();
      int var2 = lI1l11l1IIIl1l1lIIllIIII.IlI1lllII1IllIl11I1lIIIl();

      for (String var6 : this.anarchies.getValue().split("[,;\\s]+")) {
         try {
            String[] var7 = var6.split("-");
            int var8 = Integer.parseInt(var7[0].trim());
            int var9 = var7.length > 1 ? Integer.parseInt(var7[1].trim()) : var8;

            for (int var10 = Math.min(var8, var9); var10 <= Math.max(var8, var9) && var1.size() < 500; var10++) {
               if (var10 != this.lIIIl11IIIl11IlII1 && var10 != var2) {
                  var1.add(var10);
               }
            }
         } catch (NumberFormatException var11) {
         }
      }

      return var1.isEmpty() ? -1 : (Integer)var1.get(ThreadLocalRandom.current().nextInt(var1.size()));
   }

   private void l1IIl11lI(ScreenHandler var1, List<ItemStack> var2, long var3) {
      int var5 = lI1l11l1IIIl1l1lIIllIIII.I1lll11Il1l1lIllIll(var2);
      AutoBuy.l1I1IlllIlI var6 = this.lI1Il11111Il111 != null ? this.lI1Il11111Il111 : this.llllllIl1l;
      if (var5 < 0) {
         if (var6 == null && lI1l11l1IIIl1l1lIIllIIII.IIlIlll11I1III1IIlIl111111ll(var2)) {
            this.II1Il11l111II11IIl(AutoBuy.l1lll11l1l.IIl11ll1IIlIIll1lIl111I1lI);
            this.IllI1l1l1(var1, var2, var3);
         }
      } else if (this.II1Il11l111II11IIl(var1, var3) && (var6 == null || var6.Il1IIll1l1lI1l1Il1lIlI == 0L)) {
         if (var6 == null) {
            this.II1Il11l111II11IIl(AutoBuy.l1lll11l1l.I1I1lIIl1IlIIIIl11l);
         } else if (this.II1Il11l111II11IIl(var2, var6)) {
            this.IIIIl1l1IlIll1III1IllIIlIlI = false;
            this.I1III1I1II11IIIl1llIIllIII1l = false;
            var6.Il1IIll1l1lI1l1Il1lIlI = var3;
            this.II1Il11l111II11IIl(var1, var5, AutoBuy.l1lll11l1l.llIllIlI1I11llIII11lI1I1l1Il);
         } else {
            this.lI1Il11111Il111 = null;
            boolean var7 = var2.size() > 16 && lI1l11l1IIIl1l1lIIllIIII.ll1I1Il1111lIIIl(((ItemStack)var2.get(16)).getName().getString()).contains("вернуться");
            if (var7) {
               this.II1Il11l111II11IIl(var1, 16, AutoBuy.l1lll11l1l.IIl11ll1IIlIIll1lIl111I1lI);
            } else {
               this.II1Il11l111II11IIl(AutoBuy.l1lll11l1l.I1I1lIIl1IlIIIIl11l);
            }
         }
      }
   }

   private void l1lll11l1l(ScreenHandler var1, List<ItemStack> var2, long var3) {
      if (var3 - this.IlIllIIl11l11ll1ll >= this.lI11lIIIl) {
         boolean var5 = this.ll1lI1l11lIllIIlIII1 > this.IlIllIIl11l11ll1ll || var1.syncId != this.I1ll1lIII;
         if (!var5 && var3 - this.ll1lI1l11lIllIIlIII1 >= 4000L) {
            this.l11l1I1ll1I11l1ll1l11lI1l1l();
         } else if (var5 || var3 - this.IlIllIIl11l11ll1ll >= Math.max(1000L, this.lI11lIIIl * 3L)) {
            boolean var6 = lI1l11l1IIIl1l1lIIllIIII.I111IIll11l(var2);
            if (this.refreshMode.lIl11IlII1Ill111llIll("module.autoBuy.refreshMode.categories") && var6) {
               int var10 = lI1l11l1IIIl1l1lIIllIIII.I1lIIIl1l11II1l1l11lIIIIl11ll(GC.currentScreen.getTitle().getString());
               if (var10 == 1 && lI1l11l1IIIl1l1lIIllIIII.l1l1I1I1II1Il1l1lI(var2)) {
                  this.II1Il11l111II11IIl(var1, 51, AutoBuy.l1lll11l1l.IIl11ll1IIlIIll1lIl111I1lI, var3);
               } else {
                  this.II1Il11l111II11IIl(var1, 52, AutoBuy.l1lll11l1l.lIlIlIIlIllIl1ll, var3);
               }
            } else if (this.refreshMode.lIl11IlII1Ill111llIll("module.autoBuy.refreshMode.pages")) {
               boolean var7 = lI1l11l1IIIl1l1lIIllIIII.l1l1I1I1II1Il1l1lI(var2);
               boolean var8 = lI1l11l1IIIl1l1lIIllIIII.Il1lI1l1I1II1I1IIIllI(var2);
               boolean var9 = this.ll1Il1lll1111l ? var7 || !var8 : !var8 && var7;
               if (!var7 && !var8) {
                  this.II1Il11l111II11IIl(var1, 49, AutoBuy.l1lll11l1l.IIl11ll1IIlIIll1lIl111I1lI, var3);
                  return;
               }

               this.ll1Il1lll1111l = !var9;
               this.II1Il11l111II11IIl(var1, var9 ? 51 : 47, AutoBuy.l1lll11l1l.IIl11ll1IIlIIll1lIl111I1lI, var3);
               this.lI11lIIIl = Math.max(this.lI11lIIIl, Math.clamp(this.IlIl1IlIIIl1lII1lIII11l() + 50L, 125L, 400L));
            } else {
               this.II1Il11l111II11IIl(var1, 49, AutoBuy.l1lll11l1l.IIl11ll1IIlIIll1lIl111I1lI, var3);
            }
         }
      }
   }

   private void I1IlII1l1l1lll(long var1) {
      long var3 = this.l1I1llI1l11lIIIllIl1 == AutoBuy.l1lll11l1l.II1IIIllll111Il1Illl1 ? 4000L : 6000L;
      if (var1 - this.I11IIIlIllI11lI1l1IIlI1ll1Illl >= var3 && this.I1IllII11I11Il == null) {
         if (this.l1I1llI1l11lIIIllIl1 == AutoBuy.l1lll11l1l.II1IIIllll111Il1Illl1) {
            this.I1llI1l111();
         } else if (++this.llI1llII1lIl11lIlI > 4) {
            this.ButtonSetting("аукцион не отвечает — стоп");
         } else {
            this.lI1Il11111Il111 = null;
            this.II1Il11l111II11IIl(AutoBuy.l1lll11l1l.I1I1lIIl1IlIIIIl11l);
         }
      }
   }

   public void l1I1IlllIlI(lI11l1lIlIlI1l var1) {
      if (GC.player != null) {
         GC.player.closeHandledScreen();
         GC.player.networkHandler.sendChatCommand("ah search " + var1.search());
      }
   }

   private static String IIlIlIl11II1I(long var0) {
      return String.format(Locale.ROOT, "%,range", var0);
   }

   private static long ColorSetting(String var0) {
      try {
         return Long.parseLong(var0.replaceAll("\\D", ""));
      } catch (NumberFormatException var2) {
         return -1L;
      }
   }

   private void l11l1I1ll1I11l1ll1l11lI1l1l() {
      this.lI1IIIl1IlII111ll1IlI1111I11();
      if (this.l1I1llI1l11lIIIllIl1 == AutoBuy.l1lll11l1l.IIl11ll1IIlIIll1lIl111I1lI || this.l1I1llI1l11lIIIllIl1 == AutoBuy.l1lll11l1l.lIlIlIIlIllIl1ll) {
         this.II1Il11l111II11IIl(AutoBuy.l1lll11l1l.I1I1lIIl1IlIIIIl11l);
      }
   }

   private void II1Il11l111II11IIl(ScreenHandler var1, List<ItemStack> var2, long var3) {
      if (var1.syncId == this.I1ll1lIII) {
         this.I1IlII1l1l1lll(var3);
      } else {
         boolean var5 = GC.currentScreen.getTitle().getString().toLowerCase(Locale.ROOT).contains("аукцион:");
         if (!var5 && lI1l11l1IIIl1l1lIIllIIII.I111IIll11l(var2)) {
            this.II1Il11l111II11IIl(AutoBuy.l1lll11l1l.IIl11ll1IIlIIll1lIl111I1lI);
         } else if (!lI1l11l1IIIl1l1lIIllIIII.lI11II1lI11llI1I1lIIl(var2)) {
            this.I1IlII1l1l1lll(var3);
         } else if (var3 - this.I11IIIlIllI11lI1l1IIlI1ll1Illl >= 900L) {
            this.II1Il11l111II11IIl(var1, 53, AutoBuy.l1lll11l1l.IIl11I11l1I);
            this.lI11lIIIl = ThreadLocalRandom.current().nextLong(50L, 111L);
         }
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public long I1111lI1l1lI11lIllIl1l1I11I() {
      return this.IlIII1Illll1lIlll;
   }

   private void l1I1IlllIlI(ScreenHandler var1, List<ItemStack> var2, long var3) {
      if (var1.syncId == this.I1ll1lIII) {
         this.I1IlII1l1l1lll(var3);
      } else if (lI1l11l1IIIl1l1lIIllIIII.IIlIlll11I1III1IIlIl111111ll(var2)) {
         this.II1Il11l111II11IIl(AutoBuy.l1lll11l1l.IIl11ll1IIlIIll1lIl111I1lI);
      } else if (var3 - this.seenAt >= this.lI11lIIIl) {
         int var5 = lI1l11l1IIIl1l1lIIllIIII.StoreManager(var2);
         if (var5 < 0) {
            this.I1IlII1l1l1lll(var3);
         } else {
            this.II1Il11l111II11IIl(var1, var5, AutoBuy.l1lll11l1l.IIl11ll1IIlIIll1lIl111I1lI);
            this.II1Il11lllll = true;
         }
      }
   }

   public int IIIlI1ll1Illl1ll1I1I1I() {
      return this.l1II11II1111lIIII1II1lll1II;
   }

   private boolean I1llI1l111(long var1) {
      return false;
   }

   public ScreenHandler ll1l1II1ll1lI1Il() {
      return null;
   }

   public int IIIIl1l1lI1IlI1l1III1Il() {
      long var1 = System.currentTimeMillis() - 60000L;

      while (!this.lII11lI11II11IIllIIl.isEmpty() && this.lII11lI11II11IIllIIl.peekFirst() < var1) {
         this.lII11lI11II11IIllIIl.removeFirst();
      }

      return this.lII11lI11II11IIllIIl.size();
   }

   private void II1Il11l111II11IIl(AutoBuy.l1I1IlllIlI var1, long var2) {
      long var4 = var2 > 0L ? var2 : var1.IIl1I11ll1IllI1IIlI1I1IIl1;
      long var6 = var4 == var1.IIl1I11ll1IllI1IIlI1I1IIl1 ? var1.IIII111I1lllI1I : Math.max(1L, var4 / Math.max(1, var1.llll1I1IIlIlll1lIl1IIIlI));
      if (var4 != var1.IIl1I11ll1IllI1IIlI1I1IIl1) {
         I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI(
            "AutoBuy: сервер продал за "
               + IIlIlIl11II1I(var4)
               + ", а лот стоил "
               + IIlIlIl11II1I(var1.IIl1I11ll1IllI1IIlI1I1IIl1)
               + " — список успел сдвинуться"
         );
      }

      Il1ll111lIIlI1ll11lIIl.II1Il11l111II11IIl var8 = new Il1ll111lIIlI1ll11lIIl.II1Il11l111II11IIl(
         var1.l1llI11ll1111.RotationManager(),
         var1.l1llI11ll1111.name(),
         var1.llll1I1IIlIlll1lIl1IIIlI,
         var4,
         var6,
         var1.l1I1l1lll11llIl1IlIII1lI11l1,
         System.currentTimeMillis()
      );
      this.l1l11l1Il.II1Il11l111II11IIl(var8);
      this.l1II11II1111lIIII1II1lll1II++;
      this.II1lI11IIIll1Illlll1lIll11 += var4;
      this.IlIl1lIl11IllI1I11l1 = this.IlIl1lIl11IllI1I11l1 + var8.II1I1l11Ill1lll11ll();
      String var9 = var1.l1I1l1lll11llIl1IlIII1lI11l1 > 0L ? " (−" + Math.round(100.0 - 100.0 * var6 / var1.l1I1l1lll11llIl1IlIII1lI11l1) + "% к рынку)" : "";
      String var10 = "AutoBuy: куплен «"
         + var1.l1llI11ll1111.name()
         + "»"
         + (var1.llll1I1IIlIlll1lIl1IIIlI > 1 ? " ×" + var1.llll1I1IIlIlll1lIl1IIIlI : "")
         + " за "
         + IIlIlIl11II1I(var4)
         + var9;
      I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III(var10);
      lIllII11I1111llllIl11I.IllI1l1l1(
         this.discord.getValue(),
         this.telegramToken.getValue(),
         this.telegramChat.getValue(),
         "\ud83d\uded2 "
            + var1.l1llI11ll1111.name()
            + (var1.llll1I1IIlIlll1lIl1IIIlI > 1 ? " ×" + var1.llll1I1IIlIlll1lIl1IIIlI : "")
            + "\n\ud83d\udcb0 "
            + IIlIlIl11II1I(var4)
            + var9
            + "\n\ud83d\udcb3 Баланс: "
            + IIlIlIl11II1I(Math.max(0L, this.lI1Il1lIIllIl1Ill - var4))
      );
   }

   private long IlIl1IlIIIl1lII1lIII11l() {
      if (GC.getNetworkHandler() != null && GC.player != null) {
         PlayerListEntry var1 = GC.getNetworkHandler().getPlayerListEntry(GC.player.getUuid());
         return var1 == null ? 100L : var1.getLatency();
      } else {
         return 100L;
      }
   }

   private void lIllll1l1II1Il1Il(long var1) {
      if (this.I1Illlll11III1111llI111111llI) {
         this.I1Illlll11III1111llI111111llI = false;
         this.lI1IIIl1IlII111ll1IlI1111I11();
         this.l1I1l1IlI1lIlIl1l111I = 12;
         GC.player.closeHandledScreen();
         this.II1Il11l111II11IIl(AutoBuy.l1lll11l1l.lI1IIII1lllllll1IIlI);
      }

      if (this.lIlII111l11lI1llIllI11) {
         this.lIlII111l11lI1llIllI11 = false;
         this.IlIllIIl11l11ll1ll = var1;
         this.lI11lIIIl = Math.max(this.lI11lIIIl, 600L);
      }

      int var3 = this.I11IlIIII1lIIlll1lIIllIl1l1I;
      if (var3 >= 0) {
         this.I11IlIIII1lIIlll1lIIllIl1l1I = -1;
         if (this.lIlIlI1lI11II11lI1l != null && this.Il1IIIl11lIIllI1l < 10) {
            this.Il1IIIl11lIIllI1l++;
            this.I1IllII11I11Il = this.lIlIlI1lI11II11lI1l;
            this.l11l1111l1IlII11II1IIl = var1 + var3 * 1000L + 2000L + 1000L * this.Il1IIIl11lIIllI1l;
         }
      }
   }

   private boolean I1Il1lll1II() {
      try {
         double var1 = ThreadLocalRandom.current().nextDouble(Math.PI * 2);
         double var3 = ThreadLocalRandom.current().nextDouble(10.0, 30.0);
         int var5 = (int)Math.floor(GC.player.getX() + Math.cos(var1) * var3);
         int var6 = (int)Math.floor(GC.player.getZ() + Math.sin(var1) * var3);
         BaritoneAPI.getProvider().getPrimaryBaritone().getCustomGoalProcess().setGoalAndPath(new GoalXZ(var5, var6));
         this.II11ll11I1l11l1I = System.currentTimeMillis() + 15000L;
         return true;
      } catch (Throwable var7) {
         return false;
      }
   }

   private boolean l1IIII1l1ll11l11l1I1l1l1llll1l() {
      return GC.player != null && GC.player.getInventory().getEmptySlot() != -1;
   }

   private void II1Il11l111II11IIl(int var1, int var2, int var3, AutoBuy.II1Il11l111II11IIl var4) {
      this.Il11I11lI1IlllIlIl.put(var4.lI1l1IlllIll111I1Il1I1I11.I1I111lllIlll11I1IllI1Ill, Boolean.TRUE);
      this.llllllIl1l = var4.lI1l1IlllIll111I1Il1I1I11;
      this.II1Il11l111II11IIl(var1, var2, var3, SlotActionType.QUICK_MOVE);
   }

   @EventTarget
   public void onPlayerInput(PlayerInputEvent var1) {
      if (this.l1I1llI1l11lIIIllIl1 == AutoBuy.l1lll11l1l.lI1IIII1lllllll1IIlI && this.l1I1l1IlI1lIlIl1l111I > 0) {
         ThreadLocalRandom var2 = ThreadLocalRandom.current();
         var1.l1I1IlllIlI(var2.nextBoolean() ? 1.0F : -1.0F, var2.nextBoolean() ? 1.0F : -1.0F);
      }
   }

   private void I1lIIII1III1lIlIl1l(ScreenHandler var1, List<ItemStack> var2, long var3) {
      if (!this.II1Il11l111II11IIl(var1, var3)) {
         if (var1.syncId == this.I1ll1lIII) {
            this.I1IlII1l1l1lll(var3);
         }
      } else if (!lI1l11l1IIIl1l1lIIllIIII.CloudSocial(var2)) {
         this.I1IlII1l1l1lll(var3);
      } else {
         for (int var5 = 0; var5 < 45; var5++) {
            ItemStack var6 = (ItemStack)var2.get(var5);
            if (lI1l11l1IIIl1l1lIIllIIII.II1IIIII1ll1IIIl1lI1l1IIlI1I(var6)) {
               List var7 = this.lII1II1II1.get(lll111ll1I1l11l1.lIllll1l1II1Il1Il(var6));
               if (var7 != null) {
                  var7.add(
                     new l11llI1Ill1IllIIlI1lllIIlIII.l1I1IlllIlI(
                        lI1l11l1IIIl1l1lIIllIIII.I1Il11lI11lIIll1l(var6), lI1l11l1IIIl1l1lIIllIIII.ll1l1II1ll1lI1Il(var6)
                     )
                  );
               }
            }
         }

         if (++this.I1I1III1II < (int)this.setupPages.IlIIl1IIl1IlI1IIl1Il1() && lI1l11l1IIIl1l1lIIllIIII.l1l1I1I1II1Il1l1lI(var2)) {
            this.II1Il11l111II11IIl(var1, 51, AutoBuy.l1lll11l1l.II1IIIllll111Il1Illl1);
         } else {
            this.I1ll1lIII = var1.syncId;
            this.I1llI1l111();
         }
      }
   }

   @Override
   public void onEnable() {
      super.onEnable();
      this.reset();
      this.I1Il1l1lI1ll1lIII11l1Ill = this.lI111Illl1lI11l;
      this.lI111Illl1lI11l = false;
      if (this.record.isEnabled() && this.lllIlllIIIII11llIlll1lI1ll1I.llI1lIIIlII111I11l1lIIl11()) {
         I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("AutoBuy: пишу лог — " + this.lllIlllIIIII11llIlll1lI1ll1I.getFile().getName());
      }

      this.lI1Il1lIIllIl1Ill = lI1l11l1IIIl1l1lIIllIIII.IIIlIIIll1IlI1lI1ll1();
      if (this.I1Il1l1lI1ll1lIII11l1Ill) {
         this.I1lIlIlII1111l();
      } else {
         boolean var1 = false;

         for (lI11l1lIlIlI1l var3 : lll111ll1I1l11l1.IIlI1lIlI1I1l1I11l1lII1IIlI()) {
            if (this.llllI11lIlll11l111IIll1lIlI.lIIl11l111lIIl1ll(var3) && this.II1Il11l111II11IIl(var3) > 0L) {
               var1 = true;
               break;
            }
         }

         if (!var1) {
            I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI("AutoBuy: ни у одной включённой позиции нет цены — запустите «Автосетап» или задайте свою цену в меню");
            this.stopRequested = true;
         } else {
            this.running = true;
            this.l1IIl11Il11II11l11 = System.currentTimeMillis();
            this.lIllI1IIIllIl1();
            I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("AutoBuy: запущен, баланс " + IIlIlIl11II1I(this.lI1Il1lIIllIl1Ill) + ". Esc в окне аукциона — стоп");
            this.II1Il11l111II11IIl(AutoBuy.l1lll11l1l.I1I1lIIl1IlIIIIl11l);
         }
      }
   }

   private void I1lIlIlII1111l() {
      this.Il1l1lllI1lI11Il1I1.clear();
      LinkedHashMap var1 = new LinkedHashMap();

      for (lI11l1lIlIlI1l var3 : lll111ll1I1l11l1.IIlI1lIlI1I1l1I11l1lII1IIlI()) {
         if (this.llllI11lIlll11l111IIll1lIlI.l1lll11l1l(var3).l1I1II1Il111llll1IlI1I1 && var3.search() != null && !var3.search().isBlank()) {
            var1.computeIfAbsent(var3.search(), var0 -> new ArrayList<>()).add(var3);
         }
      }

      this.Il1l1lllI1lI11Il1I1.addAll(var1.entrySet());
      this.ll11II1I11II1lI11l111 = this.Il1l1lllI1lI11Il1I1.size();
      this.I11I1Il1lIIl1l1ll1II1 = 0;
      this.lI1IIIl1IlII111ll1IlI1111I11();
      I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III(
         "AutoBuy: автосетап — " + this.ll11II1I11II1lI11l111 + " поисков по " + (int)this.setupPages.IlIIl1IIl1IlI1IIl1Il1() + " стр."
      );
      this.II1Il11l111II11IIl(AutoBuy.l1lll11l1l.I1l1lIlIlII1llI1l11lI);
   }

   private void IIl1l1IlII11lI1() {
      if (this.I1IllII11I11Il == null) {
         this.I1ll1lIII = GC.player.currentScreenHandler == null ? -1 : GC.player.currentScreenHandler.syncId;
         this.II1Il11lllll = true;
         if (this.bypass.isEnabled()) {
            this.lIIlIlll1IlIl1("ah " + GC.player.getName().getString());
            this.II1Il11l111II11IIl(AutoBuy.l1lll11l1l.l1llII1lIII1III1lll);
         } else {
            this.lIIlIlll1IlIl1("ah");
            this.II1Il11l111II11IIl(AutoBuy.l1lll11l1l.IIl11ll1IIlIIll1lIl111I1lI);
         }
      }
   }

   private void II1Il11l111II11IIl(ContainerComponent var1, int var2, AutoBuy.IllI1l1l1 var3) {
      for (ItemStack var5 : var1.iterateNonEmpty()) {
         lI11l1lIlIlI1l var6 = lll111ll1I1l11l1.II1Il11l111II11IIl(var5, this.llllI11lIlll11l111IIll1lIlI);
         if (var6 == null) {
            ContainerComponent var7 = (ContainerComponent)var5.get(DataComponentTypes.CONTAINER);
            if (var7 != null && var2 < 2) {
               AutoBuy.IllI1l1l1 var8 = new AutoBuy.IllI1l1l1();
               this.II1Il11l111II11IIl(var7, var2 + 1, var8);
               var3.I1IIlI1IIllll11I1l1lIIl = var3.I1IIlI1IIllll11I1l1lIIl + var8.I1IIlI1IIllll11I1l1lIIl * var5.getCount();
               var3.l1I1l1lll11llIl1IlIII1lI11l1 = var3.l1I1l1lll11llIl1IlIII1lI11l1 + var8.l1I1l1lll11llIl1IlIII1lI11l1 * var5.getCount();
               if (var3.IlIlll1llIlIl1llI1llIlI == null) {
                  var3.IlIlll1llIlIl1llI1llIlI = var8.IlIlll1llIlIl1llI1llIlI;
               }
            }
         } else {
            long var10 = this.II1Il11l111II11IIl(var6, var5) ? this.II1Il11l111II11IIl(var6) : -1L;
            if (var10 > 0L) {
               l11llI1Ill1IllIIlI1lllIIlIII.II1Il11l111II11IIl var9 = this.lIIIl1lII1llIll11Il1II11.I1llIIl1l11lIIl1IlIIl1(var6.RotationManager());
               var3.I1IIlI1IIllll11I1l1lIIl = var3.I1IIlI1IIllll11I1l1lIIl + var10 * var5.getCount();
               var3.l1I1l1lll11llIl1IlIII1lI11l1 = var3.l1I1l1lll11llIl1IlIII1lI11l1 + (var9 == null ? var10 : var9.IIIlIllllI1IlIll()) * var5.getCount();
               if (var3.IlIlll1llIlIl1llI1llIlI == null) {
                  var3.IlIlll1llIlIl1llI1llIlI = var6;
               }
            }
         }
      }
   }

   public long l1Il1l1lllllll1I1III1Il1I1() {
      return this.IlIl1lIl11IllI1I11l1;
   }

   private void lI1IIIl1IlII111ll1IlI1111I11() {
      this.llllllIl1l = null;
      this.lI1Il11111Il111 = null;
      if (this.l1I1llI1l11lIIIllIl1 == AutoBuy.l1lll11l1l.llIllIlI1I11llIII11lI1I1l1Il || this.l1I1llI1l11lIIIllIl1 == AutoBuy.l1lll11l1l.lII1Il11lIl1II1I1) {
         this.II1Il11l111II11IIl(AutoBuy.l1lll11l1l.IIl11ll1IIlIIll1lIl111I1lI);
      }
   }

   private boolean II1IIIII1ll1IIIl1lI1l1IIlI1I(long var1) {
      if (this.running && var1 - this.IlI1lIIlIIIl111 >= 1000L && this.l1I1llI1l11lIIIllIl1 != AutoBuy.l1lll11l1l.ll1ll111Ill) {
         this.IlI1lIIlIIIl111 = var1;

         for (int var3 = 0; var3 < 9; var3++) {
            ItemStack var4 = GC.player.getInventory().getStack(var3);
            if (var4.isOf(Items.COMPASS) && var4.getName().getString().toLowerCase(Locale.ROOT).contains("выбор сервера")) {
               int var5 = this.IIlIllII11IlIl1l1Il();
               if (var5 < 0) {
                  var5 = 103;
               }

               I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("AutoBuy: выкинуло в лобби — захожу на анархию " + var5);
               this.l1I1IlllIlI(var5, var1);
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private void I1lllII11Il(long var1) {
      if (this.I1IllII11I11Il == null) {
         if (this.Il1l1lllI1lI11Il1I1.isEmpty()) {
            this.lIIIl1lII1llIll11Il1II11.save();
            this.l1IIl11Il11II11l11 = var1;
            I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("AutoBuy: автосетап готов — цен " + this.lIIIl1lII1llIll11Il1II11.size());
            if (this.I1Il1l1lI1ll1lIII11l1Ill) {
               GC.player.closeHandledScreen();
               this.stopRequested = true;
            } else {
               this.II1Il11l111II11IIl(AutoBuy.l1lll11l1l.I1I1lIIl1IlIIIIl11l);
            }
         } else {
            this.IIIIIIlI1l1lII = this.Il1l1lllI1lI11Il1I1.removeFirst();
            this.lII1II1II1.clear();

            for (lI11l1lIlIlI1l var4 : this.IIIIIIlI1l1lII.getValue()) {
               this.lII1II1II1.put(var4, new ArrayList<>());
            }

            this.I1I1III1II = 0;
            this.I1ll1lIII = GC.player.currentScreenHandler == null ? -1 : GC.player.currentScreenHandler.syncId;
            this.lIIlIlll1IlIl1("ah search " + this.IIIIIIlI1l1lII.getKey());
            this.II1Il11l111II11IIl(AutoBuy.l1lll11l1l.II1IIIllll111Il1Illl1);
         }
      }
   }

   public long IIIIIlIIIIl() {
      return this.II1lI11IIIll1Illlll1lIll11;
   }

   private boolean II1Il11l111II11IIl(lI11l1lIlIlI1l var1, ItemStack var2) {
      if (this.llllI11lIlll11l111IIll1lIlI.lIIl11l111lIIl1ll(var1) && !this.l1I1IlllIlI(var1, var2)) {
         ll1lI111IIIIIIIlIl11I11II.l1I1IlllIlI var3 = this.llllI11lIlll11l111IIll1lIlI.l1lll11l1l(var1);
         int var4 = lI1l11l1IIIl1l1lIIllIIII.IIlIlIl11II1I(var2);
         return var2.getMaxDamage() <= 0 || var4 >= var3.IllII11Il && var4 <= var3.llIlI111l1llIlI1l1III1I1II1llI;
      } else {
         return false;
      }
   }

   private String IIIlIIIll1IlI1lI1ll1(String var1) {
      return null;
   }

   private void II1Il11l111II11IIl(ScreenHandler var1, int var2, AutoBuy.l1lll11l1l var3, long var4) {
      this.II1Il11l111II11IIl(var1, var2, var3);
      if (var3 == AutoBuy.l1lll11l1l.IIl11ll1IIlIIll1lIl111I1lI) {
         this.lII11lI11II11IIllIIl.addLast(var4);
      }

      this.IlIllIIl11l11ll1ll = var4;
      this.lI11lIIIl = this.III1lIl1lllI1lI1lllIl1I1I1Il();
   }

   private boolean III111I11l1l1lI1I1() {
      return this.running
         && this.fastBuy.isEnabled()
         && (
            this.l1I1llI1l11lIIIllIl1 == AutoBuy.l1lll11l1l.IIl11ll1IIlIIll1lIl111I1lI
               || this.l1I1llI1l11lIIIllIl1 == AutoBuy.l1lll11l1l.lIlIlIIlIllIl1ll
               || this.l1I1llI1l11lIIIllIl1 == AutoBuy.l1lll11l1l.llIllIlI1I11llIII11lI1I1l1Il
               || this.l1I1llI1l11lIIIllIl1 == AutoBuy.l1lll11l1l.lII1Il11lIl1II1I1
         );
   }

   private void ButtonSetting(String var1) {
      I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI("AutoBuy: " + var1);
      this.stopRequested = true;
   }

   private boolean II1Il11l111II11IIl(ScreenHandler var1, long var2) {
      return var1.syncId != this.I1ll1lIII && var2 - this.seenAt >= this.lI11lIIIl;
   }

   private void lIllI1IIIllIl1() {
      long var1 = (long)(Math.min(this.hopMin.IlIIl1IIl1IlI1IIl1Il1(), this.hopMax.IlIIl1IIl1IlI1IIl1Il1()) * 1000.0F);
      long var3 = (long)(Math.max(this.hopMin.IlIIl1IIl1IlI1IIl1Il1(), this.hopMax.IlIIl1IIl1IlI1IIl1Il1()) * 1000.0F);
      this.l1lI1ll1l1l1lllIIIIl1lII1 = System.currentTimeMillis() + ThreadLocalRandom.current().nextLong(var1, var3 + 1L);
   }

   private AutoBuy() {
   }

   private long III1lIl1lllI1lI1lllIl1I1I1Il() {
      long var1 = (long)this.refreshDelay.IlIIl1IIl1IlI1IIl1Il1();
      long var3 = (long)this.refreshJitter.IlIIl1IIl1IlI1IIl1Il1();
      return Math.max(30L, var1 + (var3 > 0L ? ThreadLocalRandom.current().nextLong(-var3, var3 + 1L) : 0L));
   }

   public ll1lI111IIIIIIIlIl11I11II ll1l1II1Illl() {
      if (__avt == 23070) {
         return this.llllI11lIlll11l111IIll1lIlI;
      } else {
         throw new IllegalStateException();
      }
   }

   public long IIIlIIIll1IlI1lI1ll1() {
      return this.running && this.lI1Il1lIIllIl1Ill >= 0L ? this.lI1Il1lIIllIl1Ill : lI1l11l1IIIl1l1lIIllIIII.IIIlIIIll1IlI1lI1ll1();
   }

   public static final class II1Il11l111II11IIl {
      private final AutoBuy.l1I1IlllIlI lI1l1IlllIll111I1Il1I1I11;
      private final double lI11111lll11lll111lII1I1lI;
      private static final int __avt = 23070;

      private II1Il11l111II11IIl(AutoBuy.l1I1IlllIlI var1, double var2) {
         this.lI1l1IlllIll111I1Il1I1I11 = var1;
         this.lI11111lll11lll111lII1I1lI = var2;
      }

      public double I1l1I11l11l1IlI() {
         return this.lI11111lll11lll111lII1I1lI;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public AutoBuy.l1I1IlllIlI llll11Il11IIlI1l() {
         return this.lI1l1IlllIll111I1Il1I1I11;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "pending=" + this.lI1l1IlllIll111I1Il1I1I11 + ", " + "score=" + this.lI11111lll11lll111lII1I1lI + "]";
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.lI1l1IlllIll111I1Il1I1I11, this.lI11111lll11lll111lII1I1lI);
      }
   }

   public static final class IllI1l1l1 {
      long I1IIlI1IIllll11I1l1lIIl;
      long l1I1l1lll11llIl1IlIII1lI11l1;
      lI11l1lIlIlI1l IlIlll1llIlIl1llI1llIlI;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }

   public static final class l1I1IlllIlI {
      final String I1I111lllIlll11I1IllI1Ill;
      final lI11l1lIlIlI1l l1llI11ll1111;
      final ItemStack I1llllI1l1111;
      final int llll1I1IIlIlll1lIl1IIIlI;
      final long IIl1I11ll1IllI1IIlI1I1IIl1;
      final long IIII111I1lllI1I;
      final long l1I1l1lll11llIl1IlIII1lI11l1;
      final long lI1llI1ll1lll1l = System.currentTimeMillis();
      volatile long Il1IIll1l1lI1l1Il1lIlI;
      private static final int __avt = 0;

      l1I1IlllIlI(String var1, lI11l1lIlIlI1l var2, ItemStack var3, int var4, long var5, long var7, long var9) {
         this.I1I111lllIlll11I1IllI1Ill = var1;
         this.l1llI11ll1111 = var2;
         this.I1llllI1l1111 = var3;
         this.llll1I1IIlIlll1lIl1IIIlI = var4;
         this.IIl1I11ll1IllI1IIlI1I1IIl1 = var5;
         this.IIII111I1lllI1I = var7;
         this.l1I1l1lll11llIl1IlIII1lI11l1 = var9;
      }

      private static int __aetherealVaultGate() {
         return 0;
      }
   }

   enum l1lll11l1l {
      I1I1lIIl1IlIIIIl11l,
      l1llII1lIII1III1lll,
      IIl11I11l1I,
      IIl11ll1IIlIIll1lIl111I1lI,
      lIlIlIIlIllIl1ll,
      lII1Il11lIl1II1I1,
      llIllIlI1I11llIII11lI1I1l1Il,
      lI1IIII1lllllll1IIlI,
      ll1ll111Ill,
      lI1I1lIIl1I1lI,
      I1l1lIlIlII1llI1l11lI,
      II1IIIllll111Il1Illl1;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
