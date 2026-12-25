package org.zenith.client.modules.impl.player;

import com.darkmagician6.eventapi.EventTarget;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.stream.Collectors;
import lombok.Generated;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.Slot;
import net.minecraft.text.Text;
import org.zenith.Color;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.ColorSetting;
import org.zenith.IlI11lIIlIl1Il1I1lI;
import org.zenith.NumberSetting;
import org.zenith.KeybindSetting;
import org.zenith.Module;
import org.zenith.KeyEvent;
import org.zenith.BooleanSetting;
import org.zenith.lIIlIllIIll1;
import org.zenith.PlayerTickEvent;
import org.zenith.ChatReceiveEvent;
import org.zenith.ModeSetting;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "AH Helper", category = ModuleCategory.PLAYER, description = "module.ahhelper.description")
@Allow2Generation(level = GenerationLevel.FAST)
public final class AHHelper extends Module {
   public static final AHHelper llIlIl1Ill11ll11lll11lI1Il1Il = new AHHelper();
   private final ModeSetting serverMode = new ModeSetting(
      "module.ahHelper.serverMode",
      "module.ahHelper.serverMode.desc",
      "module.ahHelper.serverAuto",
      "module.ahHelper.serverHolyWorld",
      "module.ahHelper.serverFunTime"
   );
   private final KeybindSetting sellKeyHw = new KeybindSetting("module.ahHelper.sellKeyHw", "module.ahHelper.sellKeyHw.desc", -1, this::IIlI1IIII1IIl1ll1lIl);
   private final ModeSetting priceFind = new ModeSetting(
      "module.ahHelper.priceFind",
      "module.ahHelper.priceFind.desc",
      this::IIlI1IIII1IIl1ll1lIl,
      "module.ahHelper.priceFindAutoSell",
      "module.ahHelper.priceFindSearch"
   );
   private final NumberSetting discount = new NumberSetting(
      "module.ahHelper.discount", 0.95F, 0.1F, 1.0F, 0.01F, "module.ahHelper.discount.desc", "x", this::IIlI1IIII1IIl1ll1lIl, null
   );
   private final BooleanSetting autoConfirm = new BooleanSetting(
      "module.ahHelper.autoConfirm", "module.ahHelper.autoConfirm.desc", true, this::IIlI1IIII1IIl1ll1lIl
   );
   private final BooleanSetting fixCount = new BooleanSetting(
      "module.ahHelper.fixCount", "module.ahHelper.fixCount.desc", true, this::IIlI1IIII1IIl1ll1lIl
   );
   private final ColorSetting cheapSlotColor = new ColorSetting(
      "module.ahHelper.cheapSlotColor", "module.ahHelper.cheapSlotColor.desc", new Color(64, 255, 64, 140)
   );
   private final ColorSetting goodSlotColor = new ColorSetting(
      "module.ahHelper.goodSlotColor", "module.ahHelper.goodSlotColor.desc", new Color(255, 255, 64, 140)
   );
   private final IlI11lIIlIl1Il1I1lI IIIlIlll111lll1l = new IlI11lIIlIl1Il1I1lI();
   private final IlI11lIIlIl1Il1I1lI lII1IlI11I1I = new IlI11lIIlIl1Il1I1lI();
   private AHHelper.II1Il11l111II11IIl Il1lIlIl1111lll = AHHelper.II1Il11l111II11IIl.IIIll1II1lIlI1Illl1ll1llI;
   private ItemStack I11IIIIIlll1l11llIl11l = ItemStack.EMPTY;
   private long lIIll1l1I11l1l1IllI1IIIlI11ll1 = -1L;
   private int III1II1Ill11I1IIl11ll = 1;
   private static final int __avt = __aetherealVaultGate();

   public void l1I1IlllIlI(DrawContext var1, Slot var2) {
      this.II1Il11l111II11IIl(var1, 0, 0, var2, false);
   }

   @Generated
   public ModeSetting llll1l1IIlIIII11Ill11() {
      return this.serverMode;
   }

   private boolean IIlI1IIII1IIl1ll1lIl() {
      return Gy.lI1IlIl1I11II111l11l().IIlI1IIII1IIl1ll1lIl();
   }

   private void IlIIII1I11() {
      this.Il1lIlIl1111lll = AHHelper.II1Il11l111II11IIl.IIIll1II1lIlI1Illl1ll1llI;
      this.I11IIIIIlll1l11llIl11l = ItemStack.EMPTY;
      this.lIIll1l1I11l1l1IllI1IIIlI11ll1 = -1L;
      this.III1II1Ill11I1IIl11ll = 1;
      this.IIIlIlll111lll1l.reset();
      this.lII1IlI11I1I.reset();
   }

   @Generated
   public AHHelper.II1Il11l111II11IIl l1IIlIllIIllI1ll1Ill11I11IlIl() {
      return this.Il1lIlIl1111lll;
   }

   private void lII11I1III1IllI11I1l1IllI() {
      if (this.Il1lIlIl1111lll == AHHelper.II1Il11l111II11IIl.IIIll1II1lIlI1Illl1ll1llI && this.IIlI1IIII1IIl1ll1lIl()) {
         ItemStack var1 = GC.player.getMainHandStack();
         if (var1 != null && !var1.isEmpty()) {
            this.I11IIIIIlll1l11llIl11l = var1.copy();
            this.lIIll1l1I11l1l1IllI1IIIlI11ll1 = -1L;
            this.III1II1Ill11I1IIl11ll = 1;
            this.IIllI1I1();
            this.IIIlIlll111lll1l.reset();
            this.lII1IlI11I1I.reset();
         } else {
            I11IlIlI1II111IIIlIIlI1l.SimulatedPlayerInput("Возьми предмет в руку");
         }
      }
   }

   @Generated
   public KeybindSetting l111lllI1Il11Il1llI11lII11() {
      return this.sellKeyHw;
   }

   @Generated
   public ModeSetting llIlIIlll1llI11Ill1llIll() {
      return this.priceFind;
   }

   @Generated
   public ColorSetting I1l11I1Illl1II1ll1l1I() {
      return this.cheapSlotColor;
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         this.IlIIII1I11();
         super.onEnable();
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public BooleanSetting llIIIl1Ill() {
      return this.autoConfirm;
   }

   @Generated
   public long l11IlIlllIll11Il() {
      return this.lIIll1l1I11l1l1IllI1IIIlI11ll1;
   }

   private void IllI1l1llIll1lIl11(String var1) {
      I11IlIlI1II111IIIlIIlI1l.SimulatedPlayerInput(var1);
      this.closeScreen();
      this.IlIIII1I11();
   }

   private boolean I1IlllIlI11IIIIII() {
      return GC.player != null && GC.player.currentScreenHandler != null && lIIlIllIIll1.l11II1IIl1IIlIll1IIl(GC.player.currentScreenHandler);
   }

   private boolean IllI1l1llIll1lIl11() {
      return false;
   }

   @Generated
   public ColorSetting IllIlll1l1llll1I11lI() {
      return this.goodSlotColor;
   }

   public boolean IlIlIl1I1l1Il() {
      return this.fixCount.isEnabled() && this.fixCount.isVisible();
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (this.isEnabled() && GC.player != null && GC.getNetworkHandler() != null) {
         switch (this.Il1lIlIl1111lll) {
            case I1IlI111II1Il1IIIIl11:
               this.I1III1llI1ll1ll1lll11();
               break;
            case I11lIl111lIlIlllII1lI1:
               this.Il111ll11lI1IlIlII1l1I1I1111I();
               break;
            case II111lIl1I1lIIl1Il:
               if (this.IIIlIlll111lll1l.IIIIlIllI1111I1lIl(5000L)) {
                  this.IlIIII1I11();
               }
         }
      }
   }

   @EventTarget
   public void onChatReceive(ChatReceiveEvent var1) {
      if ((this.autoConfirm.isVisible() && this.autoConfirm.isEnabled() || this.Il1lIlIl1111lll == AHHelper.II1Il11l111II11IIl.II111lIl1I1lIIl1Il)
         && var1.I1I1111111I1l1lIll11().getString().startsWith("▶ Введите /ah sell auto confirm,")) {
         GC.getNetworkHandler().sendChatCommand("ah sell auto confirm");
         this.Il1lIlIl1111lll = AHHelper.II1Il11l111II11IIl.IIIll1II1lIlI1Illl1ll1llI;
      }
   }

   @Generated
   public int II11III1I1I1Il11lIII1llIIII() {
      return this.III1II1Ill11I1IIl11ll;
   }

   public void II1Il11l111II11IIl(DrawContext var1, int var2, int var3, Slot var4, boolean var5) {
      int var6 = var5 ? this.cheapSlotColor.IIlI1l1l1Il1() : this.goodSlotColor.IIlI1l1l1Il1();
      int var7 = var2 + var4.x;
      int var8 = var3 + var4.y;
      var1.fill(var7, var8, var7 + 16, var8 + 16, var6);
   }

   private void I1III1llI1ll1ll1lll11() {
      if (this.lII1IlI11I1I.IIIIlIllI1111I1lIl(250L)) {
         if (!this.I1IlllIlI11IIIIII()) {
            if (this.IIIlIlll111lll1l.IIIIlIllI1111I1lIl(5000L)) {
               this.IllI1l1llIll1lIl11("Аукцион не открылся");
            }
         } else {
            Long var1 = this.lIIlIlIl1IIIlI1I11I1lIIll1lI();
            if (var1 == null) {
               if (this.IIIlIlll111lll1l.IIIIlIllI1111I1lIl(5000L)) {
                  this.IllI1l1llIll1lIl11("Не удалось найти цену на аукционе");
               }
            } else {
               long var2 = var1;
               this.lIIll1l1I11l1l1IllI1IIIlI11ll1 = Math.max(
                  1L,
                  var2 <= 2147483647L
                     ? Math.round((int)var2 * this.discount.IlIIl1IIl1IlI1IIl1Il1())
                     : Math.round((double)var2 * this.discount.IlIIl1IIl1IlI1IIl1Il1())
               );
               this.closeScreen();
               I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Найдена цена: " + this.lIIll1l1I11l1l1IllI1IIIlI11ll1);
               this.Il1lIlIl1111lll = AHHelper.II1Il11l111II11IIl.I11lIl111lIlIlllII1lI1;
               this.IIIlIlll111lll1l.reset();
               this.lII1IlI11I1I.reset();
            }
         }
      }
   }

   @Generated
   public NumberSetting lll11lIll() {
      return this.discount;
   }

   private AHHelper() {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Generated
   public ItemStack l1IlIIl1I11111l1lII() {
      return this.I11IIIIIlll1l11llIl11l;
   }

   private void IIllI1I1() {
      if (GC.getNetworkHandler() != null && this.IIlI1IIII1IIl1ll1lIl()) {
         if (this.priceFind.lI1IlIl1I11II111l11l(0)) {
            GC.getNetworkHandler().sendChatCommand("ah sell auto");
            this.Il1lIlIl1111lll = AHHelper.II1Il11l111II11IIl.II111lIl1I1lIIl1Il;
         } else {
            GC.getNetworkHandler().sendChatCommand("ah search");
            this.Il1lIlIl1111lll = AHHelper.II1Il11l111II11IIl.I1IlI111II1Il1IIIIl11;
         }
      }
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         this.IlIIII1I11();
         super.onDisable();
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public IlI11lIIlIl1Il1I1lI llI11I1ll1lI11IIII1lIl() {
      return this.lII1IlI11I1I;
   }

   @Generated
   public IlI11lIIlIl1Il1I1lI l1Il11l11llI1I1() {
      return this.IIIlIlll111lll1l;
   }

   private void Il111ll11lI1IlIlII1l1I1I1111I() {
      if (this.lIIll1l1I11l1l1IllI1IIIlI11ll1 > 0L && GC.getNetworkHandler() != null) {
         ItemStack var1 = GC.player.getMainHandStack();
         if (var1.isEmpty() || !ItemStack.areItemsAndComponentsEqual(var1, this.I11IIIIIlll1l11llIl11l)) {
            this.IllI1l1llIll1lIl11("Держи тот же предмет в руке");
         } else if (GC.currentScreen == null || this.IIIlIlll111lll1l.IIIIlIllI1111I1lIl(1500L)) {
            if (this.lII1IlI11I1I.IIIIlIllI1111I1lIl(250L)) {
               GC.getNetworkHandler().sendChatCommand("ah sell " + this.lIIll1l1I11l1l1IllI1IIIlI11ll1);
               this.IlIIII1I11();
            }
         }
      } else {
         this.IlIIII1I11();
      }
   }

   private Long lIIlIlIl1IIIlI1I11I1lIIll1lI() {
      if (!this.I1IlllIlI11IIIIII()) {
         return null;
      }

      ArrayList var1 = new ArrayList();
      int var2 = Math.min(45, GC.player.currentScreenHandler.slots.size());

      for (int var3 = 0; var3 < var2; var3++) {
         Slot var4 = GC.player.currentScreenHandler.getSlot(var3);
         ItemStack var5 = var4.getStack();
         if (!var5.isEmpty() && !lIIlIllIIll1.BcTestNervRotationConfig(var5)) {
            long var6 = this.MovementPacketEvent(var5);
            if (var6 != Long.MAX_VALUE) {
               var1.add((int)Math.min(2147483647L, var6));
            }
         }
      }

      if (var1.isEmpty()) {
         return null;
      }

      var1.sort(Comparator.naturalOrder());
      int var8 = Math.min(Math.max(0, this.III1II1Ill11I1IIl11ll - 1), var1.size() - 1);
      return (long)((Integer)var1.get(var8)).intValue() * Math.max(1, this.I11IIIIIlll1l11llIl11l.getCount());
   }

   private long MovementPacketEvent(ItemStack var1) {
      int var2 = lIIlIllIIll1.IlI1111II1l1lI(var1);
      if (var2 == Integer.MAX_VALUE) {
         return Long.MAX_VALUE;
      }

      LoreComponent var3 = (LoreComponent)var1.get(DataComponentTypes.LORE);
      return var3 != null && var3.styledLines().stream().<CharSequence>map(Text::getString).collect(Collectors.joining()).contains("только полностью.")
         ? Long.MAX_VALUE
         : var2 / var1.getCount();
   }

   public void II1Il11l111II11IIl(DrawContext var1, Slot var2) {
      this.II1Il11l111II11IIl(var1, 0, 0, var2, true);
   }

   @EventTarget
   public void onKey(KeyEvent var1) {
      if (this.isEnabled() && this.IIlI1IIII1IIl1ll1lIl() && this.sellKeyHw.getKeyCode() != -1) {
         if (var1.l1IIIIl1lII1IlIIIll1(this.sellKeyHw.getKeyCode())) {
            this.lII11I1III1IllI11I1l1IllI();
         }
      }
   }

   private void closeScreen() {
      if (GC.player != null && GC.currentScreen != null) {
         GC.player.closeHandledScreen();
      }
   }

   @Generated
   public BooleanSetting lI11lIl1Ill1I1Ill1Ill1I() {
      return this.fixCount;
   }

   enum II1Il11l111II11IIl {
      IIIll1II1lIlI1Illl1ll1llI,
      I1IlI111II1Il1IIIIl11,
      I11lIl111lIlIlllII1lI1,
      II111lIl1I1lIIl1Il;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
