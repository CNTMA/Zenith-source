package org.zenith.client.modules.impl.misc;

import com.darkmagician6.eventapi.EventTarget;
import com.google.gson.JsonObject;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.OpenScreenS2CPacket;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import org.zenith.I11I11lIIIl11l;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.ButtonSetting;
import org.zenith.IlI11lIIlIl1Il1I1lI;
import org.zenith.ItemFilter;
import org.zenith.IlIIlI1llIII1I1Il1IIlIl1lIl1lI;
import org.zenith.Module;
import org.zenith.KeyEvent;
import org.zenith.BooleanSetting;
import org.zenith.ClientTickEvent;
import org.zenith.lI1lIIlIIll11llllll11;
import org.zenith.lIIlIllIIll1;
import org.zenith.PlayerInputEvent;
import org.zenith.PacketEvent;
import org.zenith.lll11I11I1IIIlIIIlI1IlIl;
import org.zenith.ModeSetting;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "AutoInventory", category = ModuleCategory.MISC, description = "module.autoinventory.description")
@Allow2Generation(level = GenerationLevel.FAST)
public class AutoSbor extends Module {
   public static final AutoSbor Il1II111IIIIlIll11II1llII11II1 = new AutoSbor();
   private static final int l11111l111Il1llll11I1I11lIlI = 36;
   private static final long l1II1I11II1IlI11I1lIIIlIl1 = 1000L;
   private static final long Ill1llI111Il1lIIIl = 300L;
   private static final long ll1lIl1l1III1 = 100L;
   private static final long l11lI11IIl1 = 700L;
   private static final int lll1111lII1IIlIlll = 45;
   private static final int l1lIl1ll1l1Ill1 = 50;
   private static final int I1I1lIl111111lIll1I11l1l1lI11 = 2;
   private static final int l1IllIl1l1lll = 3;
   private static final int Ill1l1lIlI = 4;
   private static final int l1lll1lI11I11I1llllIlIlI1II1 = 27;
   private static final int Il1II1IIIlllIIlI11l1lll1 = 0;
   private static final String lIl1lI1lIlllIIl = "[Кyпить]";
   private static final long lIIlIII1I11l = 6000L;
   private static final long I11IIlll1l1Il1 = 6000L;
   private static final int l11Il111I111 = 3;
   private static final Pattern l1l1IllllI1111I1111lI1IIl = Pattern.compile("Цена за 1 ед\\.?:\\s*([\\range ]+)\\s*¤");
   private static final Pattern IllI1ll111IllI1IIlll1IIIIII1I = Pattern.compile("Цена:\\s*([\\range ]+)\\s*¤");
   private static final Pattern l1II11I111111Il1l1lIl11I1111 = Pattern.compile("\\$\\s*(?:(?:Цена|Ценa):\\s*)?([0-9][\\range, ]*)");
   private static final Pattern IllIl1I11lI = Pattern.compile("(\\range+)/(\\range+)");
   private static final String IIllI1II1l1lllII1 = "следующая страница";
   private static final String ll1l11IIl1l1ll = "предыдущая страница";
   private static final String lllII1ll1l1Il1l1ll11l11l1lI = "нажмите, чтобы забрать";
   private static final int lIIII1lIlI11ll = 4;
   private static final int II11l11l1I1I11I1I = 10;
   private static final int I11IIlI1l1lI1IlIIlIl = 8;
   private static final int Ill1lIlll1lIIl = 200;
   private static final String IIII1l11llIlIII1II1IlI11lII11 = "Funtime 1.21";
   private static final String IIIl1111111llIIIIlIll11Il1 = "HolyWorld";
   private final I11I11lIIIl11l l1II1111lIllII1 = new I11I11lIIIl11l("Funtime 1.21");
   private final I11I11lIIIl11l IIlIl1lI11111I11l11I1I = new I11I11lIIIl11l("HolyWorld");
   private final ModeSetting server = new ModeSetting(
      "module.autoInventory.server", "module.autoInventory.server.desc", "Funtime 1.21", "HolyWorld"
   );
   private final ButtonSetting openMenu = new ButtonSetting(
      "module.autoInventory.openMenu", () -> org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI().openTool(1)
   );
   private final BooleanSetting anarchyHop = new BooleanSetting(
      "module.autoInventory.anarchyHop", "module.autoInventory.anarchyHop.desc", false, () -> this.server.lIl11IlII1Ill111llIll("Funtime 1.21")
   );
   private final BooleanSetting record = new BooleanSetting("module.autoInventory.record", "module.autoInventory.record.desc", false);
   private final IlIIlI1llIII1I1Il1IIlIl1lIl1lI IllIIl11111IIII = new IlIIlI1llIII1I1Il1IIlIl1lIl1lI(
      this::II1l11111IlI1I1lIIl11III, this::I1lIl1II11ll111l1lI1Il, this::I1I1lI1Illl1I1Il
   );
   private final lI1lIIlIIll11llllll11 l1IllllIll1lIl1llIIl1ll = new lI1lIIlIIll11llllll11();
   private final lll11I11I1IIIlIIIlI1IlIl IIIl1I11IlIIlII11 = new lll11I11I1IIIlIIIlI1IlIl();
   private final List<AutoSbor.l1IIl11lI> II11Illll1lI11lllIl = new ArrayList<>();
   private final IlI11lIIlIl1Il1I1lI l1lI111ll111 = new IlI11lIIlIl1Il1I1lI();
   private final IlI11lIIlIl1Il1I1lI l1111IIl1lIlI = new IlI11lIIlIl1Il1I1lI();
   private AutoSbor.lIIl11l111lIIl1ll I11Ill1III1lllIllII1 = AutoSbor.lIIl11l111lIIl1ll.I1lII1lI1Il;
   private AutoSbor.l1IIl11lI l1Il1lIII;
   private int ll1IIl1ll11l1l11I = -1;
   private int I111l1Ill1Il;
   private int l11II1I11l11IIl111I11;
   private AutoSbor.l1lll11l1l Illl1lIll1Il1l1II11lI1IIIl;
   private int IIIIlII1lIll1lII1l;
   private int ll11II11Ill1l1Il;
   private int lIIllI1IIlIIllI11I1IlllI1I;
   private long lI11l1l1llIl1I11l11II;
   private final AutoSbor.IllI1l1l1 llllll11lIlllI1 = new AutoSbor.IllI1l1l1();
   private final AutoSbor.IllI1l1l1 II1l1lI1111I1IlI1II1l11l1 = new AutoSbor.IllI1l1l1();
   private final List<AutoSbor.II1Il11l111II11IIl> I1lllIlIlIl = new ArrayList<>();
   private AutoSbor.II1Il11l111II11IIl ll11Ill1Ill1llIII1l1I11I1l;
   private volatile int l11l1I1l1llI11I1lI1II1I1111;
   private int IIlI1l1I1111I1;
   private int I11l111ll11llII1lIIlI1lI1I1;
   private volatile boolean I11I1Il1l1111I1;
   private volatile boolean IllIIl1ll1lllll1IIIIIl1lII1I;
   private volatile boolean ll1lII111l1II1II11;
   private volatile boolean I1llI1Ill1lIlllll1I11l111l1I;
   private boolean IIllIl1Il1lllI1I1Il1lIl11II;
   private static final int __avt = __aetherealVaultGate();

   private boolean I1IIIlll11l1llIl1ll(ItemStack var1) {
      LoreComponent var2 = (LoreComponent)var1.get(DataComponentTypes.LORE);
      if (var2 == null) {
         return false;
      }

      for (Text var4 : var2.lines()) {
         if (var4.getString().toLowerCase(Locale.ROOT).contains("нажмите, чтобы забрать")) {
            return true;
         }
      }

      return false;
   }

   private void II1Il11l111II11IIl(AutoSbor.l1IIl11lI var1) {
      if (GC.player != null && GC.world != null && GC.player.networkHandler != null) {
         this.llIII11l1I11Ill1111I11l11();
         this.Illl1lIll1Il1l1II11lI1IIIl = null;
         this.l1Il1lIII = var1;
         var1.lIl1I11IIlII1Il1Il1lIII = this.II1Il11l111II11IIl(var1.l1lI111lIll1II1I, var1.ll111IlIIlIll11111I);
         GC.player.networkHandler.sendChatCommand("ah search " + var1.llIlI11I1l1l11ll1I1lIIlIll);
         this.l1lI111ll111.reset();
         this.l1111IIl1lIlI.reset();
         this.I11Ill1III1lllIllII1 = AutoSbor.lIIl11l111lIIl1ll.ll111l11I1I11ll;
         this.ll1IIl1ll11l1l11I = -1;
      } else {
         this.II11Illll1lI11lllIl.addFirst(var1);
         this.l1Il1lIII = null;
         this.I11Ill1III1lllIllII1 = AutoSbor.lIIl11l111lIIl1ll.I1lII1lI1Il;
         this.l1lI111ll111.reset();
      }
   }

   private void lII111IIlIlIlll1l11I1() {
      this.l1Il1lIII = null;
      this.Illl1lIll1Il1l1II11lI1IIIl = null;
      this.ll11Ill1Ill1llIII1l1I11I1l = null;
      this.I1lllIlIlIl.clear();

      while (!this.II11Illll1lI11lllIl.isEmpty()) {
         AutoSbor.l1IIl11lI var1 = this.II11Illll1lI11lllIl.removeFirst();
         if (this.II1Il11l111II11IIl(var1.l1lI111lIll1II1I, var1.ll111IlIIlIll11111I) < var1.lI1l1I111lII1IIl111ll) {
            this.l1Il1lIII = var1;
            this.I11Ill1III1lllIllII1 = AutoSbor.lIIl11l111lIIl1ll.ll111l11I1I11ll;
            I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("АвтоСбор: собираю «" + var1.llIlI11I1l1l11ll1I1lIIlIll + "»");
            return;
         }

         this.ll11II11Ill1l1Il++;
      }

      this.I11Ill1III1lllIllII1 = AutoSbor.lIIl11l111lIIl1ll.l1lIIlll11;
   }

   private long I1I1lI1Illl1I1Il(ItemStack var1) {
      LoreComponent var2 = (LoreComponent)var1.get(DataComponentTypes.LORE);
      if (var2 == null) {
         return Long.MAX_VALUE;
      }

      long var3 = Long.MAX_VALUE;

      for (Text var6 : var2.lines()) {
         String var7 = var6.getString().replace(' ', ' ');
         Matcher var8 = l1l1IllllI1111I1111lI1IIl.matcher(var7);
         if (var8.find()) {
            long var9 = this.ColorSetting(var8.group(1));
            if (var9 != Long.MAX_VALUE) {
               return var9;
            }
         } else if (var3 == Long.MAX_VALUE) {
            Matcher var12 = IllI1ll111IllI1IIlll1IIIIII1I.matcher(var7);
            if (var12.find()) {
               var3 = this.ColorSetting(var12.group(1));
            }
         }
      }

      if (var3 != Long.MAX_VALUE) {
         return Math.max(1L, var3 / Math.max(1, lIIlIllIIll1.II1IIIl1ll111III11II1IlllII1(var1)));
      }

      long var11 = this.I1lIl1II11ll111l1lI1Il(var1);
      return var11 != Long.MAX_VALUE ? Math.max(1L, var11 / Math.max(1, lIIlIllIIll1.II1IIIl1ll111III11II1IlllII1(var1))) : Long.MAX_VALUE;
   }

   private void I1II1ll1lIl1IlIl1IlIllll() {
      if (GC.player != null && GC.currentScreen instanceof GenericContainerScreen) {
         GC.player.closeHandledScreen();
      }
   }

   private int II1Il11l111II11IIl(ScreenHandler var1, AutoSbor.l1IIl11lI var2) {
      this.Illl1lIll1Il1l1II11lI1IIIl = null;
      if (var2 != null && GC.interactionManager != null && GC.player != null) {
         Slot var3 = null;
         long var4 = Long.MAX_VALUE;
         int var6 = Math.min(45, var1.slots.size());

         for (int var7 = 0; var7 < var6; var7++) {
            Slot var8 = var1.getSlot(var7);
            if (var8 != null && var8.hasStack()) {
               ItemStack var9 = var8.getStack();
               if (var2.l1lI111lIll1II1I.IllI1l1l1(var9) && this.II1Il11l111II11IIl(var9, var2.ll111IlIIlIll11111I) && !lIIlIllIIll1.BcTestNervRotationConfig(var9)) {
                  long var10 = this.EmoteManager(var9);
                  if (var10 != Long.MAX_VALUE && !this.II1Il11l111II11IIl(var2, var9, var10) && var10 < var4) {
                     var3 = var8;
                     var4 = var10;
                  }
               }
            }
         }

         if (var3 == null) {
            return -1;
         }

         int var12 = lIIlIllIIll1.II1IIIl1ll111III11II1IlllII1(var3.getStack());
         boolean var13 = !this.llll1Il1lll1l1l1IlI11lI1l1I1I() && var12 > var2.II1Illllll1IIlIIllll1l1;
         int var14 = Math.max(1, var13 ? var2.II1Illllll1IIlIIllll1l1 : var12);
         String var15 = var3.getStack().getName().getString();
         this.Illl1lIll1Il1l1II11lI1IIIl = new AutoSbor.l1lll11l1l(
            var3.getStack(), var15 != null && !var15.isBlank() ? var15 : var2.llIlI11I1l1l11ll1I1lIIlIll, var14, this.IllI1l1l1(var4, var14)
         );
         int var11 = var13 ? 1 : 0;
         GC.interactionManager.clickSlot(var1.syncId, var3.id, var11, SlotActionType.PICKUP, GC.player);
         return var13 ? Math.max(0, var2.II1Illllll1IIlIIllll1l1 - 1) : 0;
      } else {
         return -1;
      }
   }

   private void ll11llII111IllI11ll11l11I1lll() {
      if (this.l1Il1lIII == null) {
         this.I11Ill1III1lllIllII1 = AutoSbor.lIIl11l111lIIl1ll.I1lII1lI1Il;
         this.l1lI111ll111.reset();
         this.Il11lI1IIIIlIl1II();
      } else {
         int var1 = this.II1Il11l111II11IIl(this.l1Il1lIII.l1lI111lIll1II1I, this.l1Il1lIII.ll111IlIIlIll11111I);
         if (var1 > this.l1Il1lIII.lIl1I11IIlII1Il1Il1lIII) {
            this.IllI1Ill11lIIlIlI1IIl11();
            this.l11II1I11l11IIl111I11 = 0;
         } else {
            this.l11II1I11l11IIl111I11++;
         }

         this.Illl1lIll1Il1l1II11lI1IIIl = null;
         if (var1 >= this.l1Il1lIII.lI1l1I111lII1IIl111ll) {
            this.ll11II11Ill1l1Il++;
            this.l1Il1lIII = null;
            this.I11Ill1III1lllIllII1 = AutoSbor.lIIl11l111lIIl1ll.I1lII1lI1Il;
            this.l1lI111ll111.reset();
         } else if (this.l11II1I11l11IIl111I11 >= 3) {
            I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI("АвтоСбор: не удалось закупить «" + this.l1Il1lIII.llIlI11I1l1l11ll1I1lIIlIll + "», пропускаю");
            this.lIIllI1IIlIIllI11I1IlllI1I++;
            this.l1Il1lIII = null;
            this.I11Ill1III1lllIllII1 = AutoSbor.lIIl11l111lIIl1ll.I1lII1lI1Il;
            this.l1lI111ll111.reset();
            this.Il11lI1IIIIlIl1II();
         } else {
            this.II1Il11l111II11IIl(
               new AutoSbor.l1IIl11lI(
                  this.l1Il1lIII.l1lI111lIll1II1I,
                  this.l1Il1lIII.llIlI11I1l1l11ll1I1lIIlIll,
                  this.l1Il1lIII.lI1l1I111lII1IIl111ll - var1,
                  this.l1Il1lIII.lI1l1I111lII1IIl111ll,
                  this.l1Il1lIII.ll111IlIIlIll11111I,
                  this.l1Il1lIII.IIl11IIllI1IIl1lIIl
               )
            );
         }
      }
   }

   private void Illl1Illlll11III1IlI1lI1() {
      if (this.IIIIlII1lIll1lII1l > 0) {
         String var1 = "АвтоСбор: закуплено " + this.ll11II11Ill1l1Il + " из " + this.IIIIlII1lIll1lII1l;
         if (this.lIIllI1IIlIIllI11I1IlllI1I > 0) {
            var1 = var1 + ", пропущено " + this.lIIllI1IIlIIllI11I1IlllI1I;
         }

         if (this.lI11l1l1llIl1I11l11II > 0L) {
            var1 = var1 + ", потрачено " + this.lI11l1l1llIl1I11l11II;
         }

         I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III(var1);
         this.IIIIlII1lIll1lII1l = 0;
      }
   }

   public AutoSbor.l1I1IlllIlI I11l1I1l1I() {
      if (GC.player == null) {
         return new AutoSbor.l1I1IlllIlI(0, 0, 0);
      }

      I11I11lIIIl11l var1 = this.I1llII1II11I111lIllIlII11I1III();
      var1.Il11I11IIIl11l1I1();
      PlayerInventory var2 = GC.player.getInventory();
      int var3 = 0;
      int var4 = 0;
      int var5 = 0;

      for (int var6 = 0; var6 < 36 && var6 < var2.size(); var6++) {
         ItemStack var7 = var2.getStack(var6);
         if (var7 != null && !var7.isEmpty()) {
            int var8 = var6 < 9 ? 27 + var6 : var6 - 9;
            switch (II1Il11l111II11IIl(var1, var7, var8)) {
               case 0:
                  var4++;
                  break;
               case 1:
                  var3++;
                  break;
               default:
                  var5++;
            }
         }
      }

      for (int var9 = 36; var9 < var2.size(); var9++) {
         ItemStack var10 = var2.getStack(var9);
         if (var10 != null && !var10.isEmpty()) {
            switch (II1Il11l111II11IIl(var1, var10, var1.l1lIIIllIlI1lI11I1IIIl111I())) {
               case 0:
                  var4++;
                  break;
               case 1:
                  var3++;
                  break;
               default:
                  var5++;
            }
         }
      }

      return new AutoSbor.l1I1IlllIlI(var3, var4, var5);
   }

   public ModeSetting IIII1II1IllI1II11111Ill11llIl() {
      return this.server;
   }

   private void II1Il11l111II11IIl(ScreenHandler var1, Slot var2, AutoSbor.l1IIl11lI var3, int var4) {
      ItemStack var5 = var2.getStack();
      String var6 = var5.getName().getString();
      long var7 = this.I1lIl1II11ll111l1lI1Il(var5);
      this.Illl1lIll1Il1l1II11lI1IIIl = new AutoSbor.l1lll11l1l(
         var5,
         var6 != null && !var6.isBlank() ? var6 : var3.llIlI11I1l1l11ll1I1lIIlIll,
         Math.max(1, lIIlIllIIll1.II1IIIl1ll111III11II1IlllII1(var5)),
         var7 == Long.MAX_VALUE ? 0L : var7
      );
      this.I11l111ll11llII1lIIlI1lI1I1 = var4;
      GC.interactionManager.clickSlot(var1.syncId, var2.id, 0, SlotActionType.QUICK_MOVE, GC.player);
   }

   private void l1I1IlllIlI(ScreenHandler var1, AutoSbor.l1IIl11lI var2, int var3, int var4, int var5) {
      List var6 = this.l1I1IlllIlI(var1, var2);
      long var7 = var6.stream().mapToLong(var1x -> this.lI1ll11IlIl1II1lIlll1I(var1x.getStack())).min().orElse(0L);
      int var9 = Math.max(1, var2.lI1l1I111lII1IIl111ll);
      int var10 = var9 + Math.round(var9 * 0.2F) - var3;
      int var11 = var9 - var3;
      List var12 = var6.stream()
         .filter(var3x -> this.lI1ll11IlIl1II1lIlll1I(var3x.getStack()) <= Math.round((float)var7 * 2.0F))
         .filter(var1x -> lIIlIllIIll1.II1IIIl1ll111III11II1IlllII1(var1x.getStack()) <= var10)
         .toList();
      Comparator var13 = Comparator.comparingLong(var1x -> this.lI1ll11IlIl1II1lIlll1I(var1x.getStack()));
      Slot var14 = var12.stream()
         .filter(var1x -> lIIlIllIIll1.II1IIIl1ll111III11II1IlllII1(var1x.getStack()) >= var11)
         .min(var13)
         .orElseGet(() -> (Slot)var12.stream().min(var13).orElse(null));
      if (var14 != null) {
         this.II1Il11l111II11IIl(var1, var14, var2, var3);
      } else if (var4 >= var5 || !this.II1Il11l111II11IIl(var1, "следующая страница")) {
         this.l1I1IlllIlI(var2);
      }
   }

   @EventTarget
   public void onPlayerInput(PlayerInputEvent var1) {
      if (this.llll1Il1lll1l1l1IlI11lI1l1I1I() && this.l1Il1lIII != null) {
         if (this.IIlI1l1I1111I1 > 0) {
            ThreadLocalRandom var2 = ThreadLocalRandom.current();
            var1.l1I1IlllIlI(var2.nextBoolean() ? 1.0F : -1.0F, var2.nextBoolean() ? 1.0F : -1.0F);
         } else if (GC.currentScreen instanceof HandledScreen) {
            var1.l1I1IlllIlI(0.0F, 0.0F);
         }
      }
   }

   private void IlI1I1lllIIlI11I1I() {
      if (GC.interactionManager != null) {
         if (GC.currentScreen != null && GC.player.currentScreenHandler != GC.player.playerScreenHandler) {
            ScreenHandler var1 = GC.player.currentScreenHandler;
            if (lIIlIllIIll1.l11II1IIl1IIlIll1IIl(var1)) {
               this.I1lIIII1III1lIlIl1l(var1);
            } else if (this.llll1Il1lll1l1l1IlI11lI1l1I1I()) {
               this.MojangApi(var1);
            } else if (GC.currentScreen.getTitle() != null && GC.currentScreen.getTitle().getString().contains("Покупка предмета")) {
               if (var1.slots.size() > 4) {
                  if (this.ll1IIl1ll11l1l11I != var1.syncId) {
                     this.ll1IIl1ll11l1l11I = var1.syncId;
                     this.l1111IIl1lIlI.reset();
                  } else if (this.l1111IIl1lIlI.IIIIlIllI1111I1lIl(100L)) {
                     if (this.I111l1Ill1Il >= 10) {
                        this.IllI1l1l1(var1, 4);
                        this.I111l1Ill1Il -= 10;
                        this.l1111IIl1lIlI.reset();
                     } else if (this.I111l1Ill1Il > 0) {
                        this.IllI1l1l1(var1, 3);
                        this.I111l1Ill1Il--;
                        this.l1111IIl1lIlI.reset();
                     } else if (var1.slots.size() > 2) {
                        this.IllI1l1l1(var1, 2);
                        this.IllI1Ill11lIIlIlI1IIl11();
                        this.I11Ill1III1lllIllII1 = AutoSbor.lIIl11l111lIIl1ll.Il1111Ill11I1lll1I1ll;
                        this.ll1IIl1ll11l1l11I = -1;
                        this.l1lI111ll111.reset();
                        this.l1111IIl1lIlI.reset();
                     }
                  }
               }
            }
         }
      }
   }

   private void Ill11IlI1l1lll1l1IIIII1IIIII() {
      this.II11Illll1lI11lllIl.clear();
      HashMap var1 = new HashMap();
      HashMap var2 = new HashMap();
      HashMap var3 = new HashMap();
      I11I11lIIIl11l var4 = this.I1llII1II11I111lIllIlII11I1III();

      for (int var5 = 0; var5 < 36; var5++) {
         ItemFilter var6 = var4.RenderScreenEvent(var5);
         if (var6 != null && !var6.ClientTickEvent().isEmpty()) {
            String var7 = var6.l1llIlll1IIIIll11l1l11lII();
            if (var7 != null && !var7.isBlank()) {
               int var8 = var4.l111IlI1IIIl11I1II1l1l(var5);
               float var9 = var4.lll111IIIlI1Il1l1Ill1Il1l(var5);
               long var10 = var4.lIllI1llllIII1(var5);
               String var12 = this.l1I1IlllIlI(var6, var9);
               int var13 = var1.computeIfAbsent(var12, var3x -> this.II1Il11l111II11IIl(var6, var9));
               int var14 = var2.getOrDefault(var12, 0) + var8;
               int var15 = var3.getOrDefault(var12, var13);
               var2.put(var12, var14);
               var3.put(var12, Math.max(var15, var14));
               if (var15 < var14) {
                  this.II11Illll1lI11lllIl.add(new AutoSbor.l1IIl11lI(var6, var7, var14 - var15, var14, var9, var10));
               }
            }
         }
      }
   }

   private ItemStack l1I1IlllIlI(ItemFilter var1) {
      for (int var2 = 0; var2 < GC.player.getInventory().size(); var2++) {
         ItemStack var3 = GC.player.getInventory().getStack(var2);
         if (!var3.isEmpty() && var1.IllI1l1l1(var3)) {
            return var3;
         }
      }

      return ItemStack.EMPTY;
   }

   private void l1I1IlllIlI(AutoSbor.l1IIl11lI var1) {
      I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI("АвтоСбор: нет подходящих лотов «" + var1.llIlI11I1l1l11ll1I1lIIlIll + "», пропускаю");
      this.lIIllI1IIlIIllI11I1IlllI1I++;
      this.lII111IIlIlIlll1l11I1();
      this.I1II1ll1lIl1IlIl1IlIllll();
   }

   private void lI1I1l1111ll1IIlIllllllll1I1() {
      if (this.Illl1lIll1Il1l1II11lI1IIIl != null && this.l1Il1lIII != null) {
         if (this.II1Il11l111II11IIl(this.l1Il1lIII.l1lI111lIll1II1I, this.l1Il1lIII.ll111IlIIlIll11111I) > this.I11l111ll11llII1lIIlI1lI1I1) {
            this.IllI1Ill11lIIlIlI1IIl11();
         }
      }
   }

   public String I1l1I11IlIIl() {
      return this.l1Il1lIII == null ? "" : this.l1Il1lIII.llIlI11I1l1l11ll1I1lIIlIll;
   }

   private void Il11lI1IIIIlIl1II() {
      for (this.l1Il1lIII = null; !this.II11Illll1lI11lllIl.isEmpty(); this.ll11II11Ill1l1Il++) {
         AutoSbor.l1IIl11lI var1 = this.II11Illll1lI11lllIl.removeFirst();
         if (this.II1Il11l111II11IIl(var1.l1lI111lIll1II1I, var1.ll111IlIIlIll11111I) < var1.lI1l1I111lII1IIl111ll) {
            this.l11II1I11l11IIl111I11 = 0;
            this.II1Il11l111II11IIl(var1);
            return;
         }
      }

      this.I11Ill1III1lllIllII1 = AutoSbor.lIIl11l111lIIl1ll.l1lIIlll11;
   }

   @EventTarget
   public void onClientTick(ClientTickEvent var1) {
      if (this.I11Ill1III1lllIllII1 == AutoSbor.lIIl11l111lIIl1ll.l1lIIlll11) {
         this.Illl1Illlll11III1IlI1lI1();
         this.setToggled(false);
      } else if (this.IllIIl11111IIII.isActive()) {
         this.IllIIl11111IIII.tick();
      } else if (GC.player == null || GC.world == null || GC.player.networkHandler == null) {
         this.setToggled(false);
      } else if (this.llll1Il1lll1l1l1IlI11lI1l1I1I()) {
         this.lI1Il11llIII111();
      } else {
         switch (this.I11Ill1III1lllIllII1) {
            case I1lII1lI1Il:
               if (this.l1lI111ll111.IIIIlIllI1111I1lIl(1000L)) {
                  this.Il11lI1IIIIlIl1II();
               }
               break;
            case ll111l11I1I11ll:
               if (this.l1lI111ll111.IIIIlIllI1111I1lIl(6000L)) {
                  this.ll11llII111IllI11ll11l11I1lll();
                  return;
               }

               this.I111II1ll1llIlI();
               break;
            case I11ll1IIII1l1I11l1II1ll:
               if (this.l1lI111ll111.IIIIlIllI1111I1lIl(6000L)) {
                  this.ll11llII111IllI11ll11l11I1lll();
                  return;
               }

               this.IlI1I1lllIIlI11I1I();
               break;
            case Il1111Ill11I1lll1I1ll:
               this.I11IIIl1IllIlII1();
         }
      }
   }

   public String II1l11111IlI1I1lIIl11III() {
      return this.server.get();
   }

   private long IllI1l1l1(long var1, int var3) {
      return this.llll1Il1lll1l1l1IlI11lI1l1I1I() ? var1 : var1 * var3;
   }

   private List<Slot> l1I1IlllIlI(ScreenHandler var1, AutoSbor.l1IIl11lI var2) {
      ArrayList var3 = new ArrayList();
      ItemStack var4 = this.l1I1IlllIlI(var2.l1lI111lIll1II1I);
      int var5 = Math.max(0, var1.slots.size() - 36);

      for (int var6 = 0; var6 < var5; var6++) {
         Slot var7 = var1.getSlot(var6);
         if (var7 != null && var7.hasStack() && this.II1Il11l111II11IIl(var7.getStack(), var2, var4)) {
            var3.add(var7);
         }
      }

      return var3;
   }

   private boolean II1Il11l111II11IIl(ItemStack var1, float var2) {
      if (var2 <= 0.0F) {
         return true;
      }

      int var3 = var1.getMaxDamage();
      if (var3 <= 0) {
         return false;
      }

      float var4 = (float)(var3 - var1.getDamage()) / var3;
      return var4 >= var2;
   }

   private void II1Il11l111II11IIl(ScreenHandler var1, String var2, AutoSbor.l1IIl11lI var3) {
      this.I11Ill1III1lllIllII1 = AutoSbor.lIIl11l111lIIl1ll.ll111l11I1I11ll;
      int var4 = this.II1Il11l111II11IIl(var3.l1lI111lIll1II1I, var3.ll111IlIIlIll11111I);
      if (this.llllll11lIlllI1.l1lll11l1l(300L, 80L) && var4 >= var3.lI1l1I111lII1IIl111ll) {
         I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("АвтоСбор: «" + var3.llIlI11I1l1l11ll1I1lIIlIll + "» куплен, перехожу к следующему");
         this.ll11II11Ill1l1Il++;
         this.lII111IIlIlIlll1l11I1();
         this.I1II1ll1lIl1IlIl1IlIllll();
      } else if (this.II1l1lI1111I1IlI1II1l11l1.l1lll11l1l(1000L, 150L)) {
         boolean var5 = I11I11lIIIl11l.l1IIl11lI(var3.l1lI111lIll1II1I);
         if (this.llllll11lIlllI1.l1lll11l1l(var5 ? 400L : 550L, 120L)) {
            Matcher var6 = IllIl1I11lI.matcher(var2);
            int var7 = 1;
            int var8 = 1;
            if (var6.find()) {
               var7 = Integer.parseInt(var6.group(1));
               var8 = Integer.parseInt(var6.group(2));
            }

            if (var5) {
               this.II1Il11l111II11IIl(var1, var3, var4, var7, Math.min(4, var8));
            } else {
               this.l1I1IlllIlI(var1, var3, var4, var7, Math.min(4, var8));
            }

            this.llllll11lIlllI1.reset();
         }
      }
   }

   private void MojangApi(ScreenHandler var1) {
      if (GC.currentScreen.getTitle() != null) {
         if (GC.currentScreen.getTitle().getString().contains("Подтверждение покупки")) {
            int var2 = this.Animation(var1);
            if (var2 >= 0) {
               if (this.ll1IIl1ll11l1l11I != var1.syncId) {
                  this.ll1IIl1ll11l1l11I = var1.syncId;
                  this.l1111IIl1lIlI.reset();
               } else if (this.l1111IIl1lIlI.IIIIlIllI1111I1lIl(100L)) {
                  this.IllI1l1l1(var1, var2);
                  this.I11Ill1III1lllIllII1 = AutoSbor.lIIl11l111lIIl1ll.Il1111Ill11I1lll1I1ll;
                  this.ll1IIl1ll11l1l11I = -1;
                  this.l1lI111ll111.reset();
                  this.l1111IIl1lIlI.reset();
               }
            }
         }
      }
   }

   public long lI111Il1l1I1lI1I() {
      return this.lI11l1l1llIl1I11l11II;
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         if (this.IllIIl11111IIII.isActive()) {
            this.IllIIl11111IIII.stop();
            I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III(
               "АвтоСбор: запись сохранена (" + this.IllIIl11111IIII.II1ll1II1l11lI() + " окон) — " + this.IllIIl11111IIII.getFile().getPath()
            );
         }

         this.lll1I1lllIIlI111();
         super.onDisable();
      } else {
         throw new IllegalStateException();
      }
   }

   private static boolean I1l11IIlIIIll1l1lI1II(Item var0) {
      return var0 == Items.POTION || var0 == Items.SPLASH_POTION || var0 == Items.LINGERING_POTION;
   }

   private boolean II1Il11l111II11IIl(ItemStack var1, AutoSbor.l1IIl11lI var2, ItemStack var3) {
      if (!var2.l1lI111lIll1II1I.IllI1l1l1(var1)) {
         return false;
      }

      if (!this.II1Il11l111II11IIl(var1, var2.ll111IlIIlIll11111I)) {
         return false;
      }

      if (lIIlIllIIll1.BcTestNervRotationConfig(var1)) {
         return false;
      }

      if (this.I1IIIlll11l1llIl1ll(var1)) {
         return false;
      }

      long var4 = this.lI1ll11IlIl1II1lIlll1I(var1);
      if (var4 <= 0L || var4 == Long.MAX_VALUE) {
         return false;
      }

      if (var2.IIl11IIllI1IIl1lIIl > 0L && var4 > var2.IIl11IIllI1IIl1lIIl) {
         return false;
      }

      if (!var3.isEmpty()) {
         if (I1l11IIlIIIll1l1lI1II(var1.getItem())
            && !Objects.equals(var1.get(DataComponentTypes.POTION_CONTENTS), var3.get(DataComponentTypes.POTION_CONTENTS))) {
            return false;
         }

         if (!var1.getName().getString().trim().equalsIgnoreCase(var3.getName().getString().trim())) {
            return false;
         }
      }

      return !var1.isOf(Items.TOTEM_OF_UNDYING) || var2.l1lI111lIll1II1I.getClass() != ItemFilter.class || !var1.hasGlint();
   }

   public int Illl1lI11Il11lllllIl1IIl111I() {
      return this.IIIIlII1lIll1lII1l;
   }

   private int II1Il11l111II11IIl(ItemFilter var1, float var2) {
      if (GC.player == null) {
         return 0;
      }

      int var3 = 0;

      for (int var4 = 0; var4 < GC.player.getInventory().size(); var4++) {
         ItemStack var5 = GC.player.getInventory().getStack(var4);
         if (var5 != null && !var5.isEmpty() && var1.IllI1l1l1(var5) && this.II1Il11l111II11IIl(var5, var2)) {
            var3 += Math.max(1, var5.getCount());
         }
      }

      return var3;
   }

   public boolean I11IIIl1IllIlII1(Slot var1) {
      return false;
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (this.IllIIl11111IIII.isActive()) {
         this.IllIIl11111IIII.II1Il11l111II11IIl(var1.lII11l1II11lllI111I1l1I1l1(), var1.Ill1ll1I11l1lllIIl());
      } else if (var1.Ill1ll1I11l1lllIIl() && this.l1Il1lIII != null && this.llll1Il1lll1l1l1IlI11lI1l1I1I()) {
         if (var1.lII11l1II11lllI111I1l1I1l1() instanceof GameMessageS2CPacket var2) {
            String var4 = var2.content().getString().toLowerCase(Locale.ROOT);
            if (var4.contains("этот товар уже купили")) {
               this.I11I1Il1l1111I1 = true;
            } else if (var4.contains("не хватает монет")) {
               this.IllIIl1ll1lllll1IIIIIl1lII1I = true;
            } else if (var4.contains("недоступна в режиме afk")) {
               this.ll1lII111l1II1II11 = true;
            }
         }

         if (var1.lII11l1II11lllI111I1l1I1l1() instanceof OpenScreenS2CPacket && !(GC.currentScreen instanceof GenericContainerScreen)) {
            if (this.l11l1I1l1llI11I1lI1II1I1111 >= 8) {
               this.I1llI1Ill1lIlllll1I11l111l1I = true;
            }

            this.II1l1lI1111I1IlI1II1l11l1.reset();
         }
      }
   }

   private long I1lIl1II11ll111l1lI1Il(ItemStack var1) {
      LoreComponent var2 = (LoreComponent)var1.get(DataComponentTypes.LORE);
      if (var2 == null) {
         return Long.MAX_VALUE;
      }

      for (Text var4 : var2.lines()) {
         String var5 = var4.getString().replace(' ', ' ');
         Matcher var6 = l1II11I111111Il1l1lIl11I1111.matcher(var5);
         if (var6.find()) {
            long var7 = this.ColorSetting(var6.group(1));
            if (var7 != Long.MAX_VALUE) {
               return var7;
            }
         }
      }

      return Long.MAX_VALUE;
   }

   private void lll1I1lllIIlI111() {
      this.II11Illll1lI11lllIl.clear();
      this.l1lI111ll111.reset();
      this.l1111IIl1lIlI.reset();
      this.I11Ill1III1lllIllII1 = AutoSbor.lIIl11l111lIIl1ll.I1lII1lI1Il;
      this.l1Il1lIII = null;
      this.ll1IIl1ll11l1l11I = -1;
      this.I111l1Ill1Il = 0;
      this.l11II1I11l11IIl111I11 = 0;
      this.Illl1lIll1Il1l1II11lI1IIIl = null;
      this.IIIIlII1lIll1lII1l = 0;
      this.ll11II11Ill1l1Il = 0;
      this.lIIllI1IIlIIllI11I1IlllI1I = 0;
      this.lI11l1l1llIl1I11l11II = 0L;
      this.I1lllIlIlIl.clear();
      this.ll11Ill1Ill1llIII1l1I11I1l = null;
      this.l11l1I1l1llI11I1lI1II1I1111 = 0;
      this.IIlI1l1I1111I1 = 0;
      this.I11l111ll11llII1lIIlI1lI1I1 = 0;
      this.I11I1Il1l1111I1 = false;
      this.IllIIl1ll1lllll1IIIIIl1lII1I = false;
      this.ll1lII111l1II1II11 = false;
      this.I1llI1Ill1lIlllll1I11l111l1I = false;
      this.IIllIl1Il1lllI1I1Il1lIl11II = false;
   }

   private boolean II1Il11l111II11IIl(AutoSbor.l1IIl11lI var1, ItemStack var2, long var3) {
      if (var1.IIl11IIllI1IIl1lIIl <= 0L) {
         return false;
      }

      long var5 = this.llll1Il1lll1l1l1IlI11lI1l1I1I() ? Math.max(1L, var3 / Math.max(1, lIIlIllIIll1.II1IIIl1ll111III11II1IlllII1(var2))) : var3;
      return var5 > var1.IIl11IIllI1IIl1lIIl;
   }

   private static int II1Il11l111II11IIl(I11I11lIIIl11l var0, ItemStack var1, int var2) {
      ItemFilter var3 = var0.Il1II11111lIl1l1lllllllI11I(var1);
      if (var3 == null) {
         return 0;
      }

      if (var2 < 0) {
         return -1;
      }

      var0.II1Il11l111II11IIl(var2, var3);
      var0.JsonFileUtils(var2, var1.getCount());
      return 1;
   }

   private boolean II1Il11l111II11IIl(ScreenHandler var1, String var2) {
      String var3 = var2.toLowerCase(Locale.ROOT);
      int var4 = Math.max(0, var1.slots.size() - 36);

      for (int var5 = 0; var5 < var4; var5++) {
         Slot var6 = var1.getSlot(var5);
         if (var6 != null && var6.hasStack() && var6.getStack().getName().getString().toLowerCase(Locale.ROOT).contains(var3)) {
            GC.interactionManager.clickSlot(var1.syncId, var6.id, 0, SlotActionType.QUICK_MOVE, GC.player);
            return true;
         }
      }

      return false;
   }

   public lll11I11I1IIIlIIIlI1IlIl II1l1IlIlllIII1l1IlIII1I1ll1l() {
      return this.IIIl1I11IlIIlII11;
   }

   private boolean llll1Il1lll1l1l1IlI11lI1l1I1I() {
      return "Funtime 1.21".equals(this.II1l11111IlI1I1lIIl11III());
   }

   private long EmoteManager(ItemStack var1) {
      if (!this.llll1Il1lll1l1l1IlI11lI1l1I1I()) {
         return this.I1I1lI1Illl1I1Il(var1);
      }

      long var2 = this.I1lIl1II11ll111l1lI1Il(var1);
      if (var2 != Long.MAX_VALUE) {
         return var2;
      }

      long var4 = this.I1I1lI1Illl1I1Il(var1);
      return var4 == Long.MAX_VALUE ? Long.MAX_VALUE : var4 * Math.max(1, lIIlIllIIll1.II1IIIl1ll111III11II1IlllII1(var1));
   }

   private int Animation(ScreenHandler var1) {
      int var2 = Math.max(0, var1.slots.size() - 36);
      if (var2 == 27) {
         return 0;
      }

      if (var2 <= 27) {
         return -1;
      }

      int var3 = Math.min(var2, var1.slots.size());

      for (int var4 = 0; var4 < var3; var4++) {
         Slot var5 = var1.getSlot(var4);
         if (var5 != null && var5.hasStack()) {
            ItemStack var6 = var5.getStack();
            if (var6.getItem() == Items.PAPER && "[Кyпить]".equals(var6.getName().getString())) {
               return var4;
            }
         }
      }

      return -1;
   }

   private void I111II1ll1llIlI() {
      if (GC.interactionManager != null) {
         if (GC.currentScreen != null && GC.player.currentScreenHandler != GC.player.playerScreenHandler) {
            ScreenHandler var1 = GC.player.currentScreenHandler;
            if (lIIlIllIIll1.l11II1IIl1IIlIll1IIl(var1)) {
               if (this.l1Il1lIII == null) {
                  this.I11Ill1III1lllIllII1 = AutoSbor.lIIl11l111lIIl1ll.I1lII1lI1Il;
                  this.l1lI111ll111.reset();
               } else if (this.ll1IIl1ll11l1l11I != var1.syncId) {
                  this.ll1IIl1ll11l1l11I = var1.syncId;
                  this.l1111IIl1lIlI.reset();
               } else if (this.l1111IIl1lIlI.IIIIlIllI1111I1lIl(300L)) {
                  int var2 = this.II1Il11l111II11IIl(var1, this.l1Il1lIII);
                  this.ll1IIl1ll11l1l11I = -1;
                  if (var2 >= 0) {
                     this.I11Ill1III1lllIllII1 = AutoSbor.lIIl11l111lIIl1ll.I11ll1IIII1l1I11l1II1ll;
                     this.I111l1Ill1Il = this.llll1Il1lll1l1l1IlI11lI1l1I1I() ? 0 : var2;
                     this.ll1IIl1ll11l1l11I = -1;
                     this.l1lI111ll111.reset();
                     this.l1111IIl1lIlI.reset();
                  } else if (!this.l1IIl11lI(var1)) {
                     I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI("АвтоСбор: нет подходящих лотов «" + this.l1Il1lIII.llIlI11I1l1l11ll1I1lIIlIll + "»");
                     this.lIIllI1IIlIIllI11I1IlllI1I++;
                     this.l1Il1lIII = null;
                     this.I11Ill1III1lllIllII1 = AutoSbor.lIIl11l111lIIl1ll.I1lII1lI1Il;
                     this.l1lI111ll111.reset();
                     this.Il11lI1IIIIlIl1II();
                  }
               }
            }
         }
      }
   }

   @Override
   public JsonObject save() {
      JsonObject var1 = super.save();
      var1.add("SetFuntime", this.l1II1111lIllII1.save());
      var1.add("SetHolyWorld", this.IIlIl1lI11111I11l11I1I.save());
      var1.add("Presets", this.IIIl1I11IlIIlII11.II1l111II1Il11II111llllIl1());
      return var1;
   }

   private void II1Il11l111II11IIl(ScreenHandler var1, AutoSbor.l1IIl11lI var2, int var3, int var4, int var5) {
      List var6 = this.l1I1IlllIlI(var1, var2);
      if (this.ll11Ill1Ill1llIII1l1I11I1l != null) {
         if (var4 == this.ll11Ill1Ill1llIII1l1I11I1l.II11lIl1llI) {
            Slot var9 = var6.stream()
               .filter(var1x -> this.lI1ll11IlIl1II1lIlll1I(var1x.getStack()) == this.ll11Ill1Ill1llIII1l1I11I1l.I1Il1lIIlllI1IlIllIIII1II)
               .findFirst()
               .orElseGet(() -> var6.stream().min(Comparator.comparingLong(var1xx -> this.lI1ll11IlIl1II1lIlll1I(var1xx.getStack()))).orElse(null));
            if (var9 != null) {
               this.II1Il11l111II11IIl(var1, var9, var2, var3);
            } else {
               I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("АвтоСбор: лот пропал, пересканирую");
               this.ll11Ill1Ill1llIII1l1I11I1l = null;
               this.I1lllIlIlIl.clear();
               this.I1II1ll1lIl1IlIl1IlIllll();
            }
         } else {
            this.II1Il11l111II11IIl(var1, var4 < this.ll11Ill1Ill1llIII1l1I11I1l.II11lIl1llI ? "следующая страница" : "предыдущая страница");
         }
      } else {
         if (this.I1lllIlIlIl.stream().noneMatch(var1x -> var1x.II11lIl1llI == var4)) {
            for (Slot var8 : var6) {
               this.I1lllIlIlIl.add(new AutoSbor.II1Il11l111II11IIl(var4, this.lI1ll11IlIl1II1lIlll1I(var8.getStack())));
            }
         }

         if (var4 >= var5 || !this.II1Il11l111II11IIl(var1, "следующая страница")) {
            this.ll11Ill1Ill1llIII1l1I11I1l = this.I1lllIlIlIl
               .stream()
               .min(Comparator.comparingLong(AutoSbor.II1Il11l111II11IIl::Ill1I11IIIlI1111lIll))
               .orElse(null);
            if (this.ll11Ill1Ill1llIII1l1I11I1l == null) {
               this.l1I1IlllIlI(var2);
            }
         }
      }
   }

   private void llIII11l1I11Ill1111I11l11() {
      if (GC.player != null) {
         if (GC.currentScreen != null) {
            if (GC.player.currentScreenHandler != GC.player.playerScreenHandler) {
               GC.player.closeHandledScreen();
            }

            GC.setScreen(null);
         }
      }
   }

   public float I1I1lI1Illl1I1Il() {
      return 0.0F;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public I11I11lIIIl11l I1llII1II11I111lIllIlII11I1III() {
      return this.llll1Il1lll1l1l1IlI11lI1l1I1I() ? this.l1II1111lIllII1 : this.IIlIl1lI11111I11l11I1I;
   }

   public int IlII11I1III1() {
      return this.ll11II11Ill1l1Il;
   }

   public lI1lIIlIIll11llllll11 Il1I1Ill1I1IlII1III1l1I1() {
      return this.l1IllllIll1lIl1llIIl1ll;
   }

   private long ColorSetting(String var1) {
      try {
         return Long.parseLong(var1.replace(" ", "").replace(",", ""));
      } catch (NumberFormatException var3) {
         return Long.MAX_VALUE;
      }
   }

   private String l1I1IlllIlI(ItemFilter var1, float var2) {
      return var1.l1llIlll1IIIIll11l1l11lII() + "|" + var1.ClientTickEvent().getItem() + "|" + var2;
   }

   public String llIlIl1111Il1IIllll1II1l11lll() {
      if (this.IllIIl11111IIII.isActive()) {
         return "запись";
      }

      return switch (this.I11Ill1III1lllIllII1) {
         case I1lII1lI1Il -> this.isEnabled() ? "пауза" : "остановлен";
         case ll111l11I1I11ll -> "поиск";
         case I11ll1IIII1l1I11l1II1ll -> "покупка";
         case Il1111Ill11I1lll1I1ll -> "ожидание";
         case l1lIIlll11 -> "готово";
      };
   }

   @Override
   public void load(JsonObject var1) {
      super.load(var1);
      if (var1 != null) {
         if (var1.has("SetFuntime") && var1.get("SetFuntime").isJsonObject()) {
            this.l1II1111lIllII1.load(var1.getAsJsonObject("SetFuntime"));
         }

         if (var1.has("SetHolyWorld") && var1.get("SetHolyWorld").isJsonObject()) {
            this.IIlIl1lI11111I11l11I1I.load(var1.getAsJsonObject("SetHolyWorld"));
         }

         if (var1.has("Presets") && var1.get("Presets").isJsonArray()) {
            this.IIIl1I11IlIIlII11.l11II1IIl1IIlIll1IIl(var1.getAsJsonArray("Presets"));
         }
      }
   }

   private long lI1ll11IlIl1II1lIlll1I(ItemStack var1) {
      long var2 = this.I1lIl1II11ll111l1lI1Il(var1);
      return var2 == Long.MAX_VALUE ? Long.MAX_VALUE : var2 / Math.max(1, lIIlIllIIll1.II1IIIl1ll111III11II1IlllII1(var1));
   }

   private void I1lIIII1III1lIlIl1l(ScreenHandler var1) {
      if (this.l1Il1lIII == null) {
         this.I11Ill1III1lllIllII1 = AutoSbor.lIIl11l111lIIl1ll.I1lII1lI1Il;
         this.l1lI111ll111.reset();
      } else if (this.l1111IIl1lIlI.IIIIlIllI1111I1lIl(300L)) {
         int var2 = this.II1Il11l111II11IIl(var1, this.l1Il1lIII);
         this.ll1IIl1ll11l1l11I = -1;
         if (var2 < 0) {
            if (!this.l1IIl11lI(var1)) {
               this.I11Ill1III1lllIllII1 = AutoSbor.lIIl11l111lIIl1ll.I1lII1lI1Il;
               this.l1lI111ll111.reset();
               this.Il11lI1IIIIlIl1II();
            }
         } else {
            this.I111l1Ill1Il = this.llll1Il1lll1l1l1IlI11lI1l1I1I() ? 0 : var2;
            this.l1lI111ll111.reset();
            this.l1111IIl1lIlI.reset();
         }
      }
   }

   private void IllI1Ill11lIIlIlI1IIl11() {
      if (this.Illl1lIll1Il1l1II11lI1IIIl != null) {
         this.l1IllllIll1lIl1llIIl1ll
            .II1Il11l111II11IIl(
               this.Illl1lIll1Il1l1II11lI1IIIl.l1l1lIIl1l1lII,
               this.Illl1lIll1Il1l1II11lI1IIIl.l1lIIII1I11IIIlIIllI1II,
               this.Illl1lIll1Il1l1II11lI1IIIl.III1I1IlI11l1II1IlIlIlIIllI1l,
               this.Illl1lIll1Il1l1II11lI1IIIl.llIl11Il1I111I111ll11ll
            );
         this.lI11l1l1llIl1I11l11II = this.lI11l1l1llIl1I11l11II + Math.max(0L, this.Illl1lIll1Il1l1II11lI1IIIl.llIl11Il1I111I111ll11ll);
         this.Illl1lIll1Il1l1II11lI1IIIl = null;
      }
   }

   @EventTarget
   public void onKey(KeyEvent var1) {
      if (this.llll1Il1lll1l1l1IlI11lI1l1I1I() && this.l1Il1lIII != null && var1.getKeyCode() == 256 && var1.I1IlllII1ll1() == 1) {
         this.IIllIl1Il1lllI1I1Il1lIl11II = true;
      }
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         this.lll1I1lllIIlI111();
         if (this.record.isEnabled()) {
            super.onEnable();
            if (this.IllIIl11111IIII.llI1lIIIlII111I11l1lIIl11()) {
               I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("АвтоСбор: запись идёт, ничего не покупаю. Файл: " + this.IllIIl11111IIII.getFile().getName());
            } else {
               I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI("АвтоСбор: не удалось открыть файл записи");
               this.I11Ill1III1lllIllII1 = AutoSbor.lIIl11l111lIIl1ll.l1lIIlll11;
            }
         } else {
            this.Ill11IlI1l1lll1l1IIIII1IIIII();
            this.IIIIlII1lIll1lII1l = this.II11Illll1lI11lllIl.size();
            if (this.II11Illll1lI11lllIl.isEmpty()) {
               if (this.I1llII1II11I111lIllIlII11I1III().isEmpty()) {
                  I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI("АвтоСбор: набор пуст, добавьте предметы через меню");
               } else {
                  I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("АвтоСбор: все предметы из набора уже есть в инвентаре");
               }

               this.I11Ill1III1lllIllII1 = AutoSbor.lIIl11l111lIIl1ll.l1lIIlll11;
               super.onEnable();
            } else {
               super.onEnable();
               if (this.llll1Il1lll1l1l1IlI11lI1l1I1I()) {
                  I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI("АвтоСбор: берутся самые дешёвые лоты из тех, что есть, — будьте внимательны");
                  this.llllll11lIlllI1.I1lI1I1Il();
                  this.lII111IIlIlIlll1l11I1();
               } else {
                  this.Il11lI1IIIIlIl1II();
               }
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private void I11IIIl1IllIlII1() {
      if (this.l1Il1lIII == null) {
         this.I11Ill1III1lllIllII1 = AutoSbor.lIIl11l111lIIl1ll.I1lII1lI1Il;
         this.l1lI111ll111.reset();
      } else {
         int var1 = this.II1Il11l111II11IIl(this.l1Il1lIII.l1lI111lIll1II1I, this.l1Il1lIII.ll111IlIIlIll11111I);
         if (var1 < this.l1Il1lIII.lI1l1I111lII1IIl111ll) {
            if (this.l1111IIl1lIlI.IIIIlIllI1111I1lIl(700L)) {
               this.ll11llII111IllI11ll11l11I1lll();
            }
         } else {
            this.IllI1Ill11lIIlIlI1IIl11();
            this.ll11II11Ill1l1Il++;
            this.l1Il1lIII = null;
            this.I11Ill1III1lllIllII1 = AutoSbor.lIIl11l111lIIl1ll.I1lII1lI1Il;
            this.l1lI111ll111.reset();
         }
      }
   }

   private void lI1Il11llIII111() {
      if (this.IIllIl1Il1lllI1I1Il1lIl11II) {
         I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("АвтоСбор: работа принудительно завершена");
         this.I11Ill1III1lllIllII1 = AutoSbor.lIIl11l111lIIl1ll.l1lIIlll11;
      } else if (this.IllIIl1ll1lllll1IIIIIl1lII1I) {
         I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI("АвтоСбор: не хватает монет, выключаюсь");
         this.I1II1ll1lIl1IlIl1IlIllll();
         this.I11Ill1III1lllIllII1 = AutoSbor.lIIl11l111lIIl1ll.l1lIIlll11;
      } else {
         if (this.I11I1Il1l1111I1) {
            this.I11I1Il1l1111I1 = false;
            this.ll11Ill1Ill1llIII1l1I11I1l = null;
            this.I1lllIlIlIl.clear();
            this.Illl1lIll1Il1l1II11lI1IIIl = null;
         }

         if (this.ll1lII111l1II1II11) {
            this.ll1lII111l1II1II11 = false;
            this.IIlI1l1I1111I1 = 10;
         }

         if (this.IIlI1l1I1111I1 > 0) {
            this.IIlI1l1I1111I1--;
            ThreadLocalRandom var1 = ThreadLocalRandom.current();
            GC.player.setYaw(GC.player.getYaw() + (float)var1.nextDouble(-2.0, 2.0));
            GC.player.setPitch(Math.max(-90.0F, Math.min(90.0F, GC.player.getPitch() + (float)var1.nextDouble(-1.0, 1.0))));
         }

         if (this.I1llI1Ill1lIlllll1I11l111l1I) {
            this.I1llI1Ill1lIlllll1I11l111l1I = false;
            if (this.anarchyHop.isEnabled()) {
               ThreadLocalRandom var4 = ThreadLocalRandom.current();
               int var2 = var4.nextBoolean() ? var4.nextInt(205, 231) : var4.nextInt(305, 325);
               GC.player.networkHandler.sendChatCommand("an" + var2);
               I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("АвтоСбор: аукцион тормозит, перехожу на " + var2 + " анархию");
            }
         }

         this.lI1I1l1111ll1IIlIllllllll1I1();
         if (this.l1Il1lIII == null) {
            this.I11Ill1III1lllIllII1 = AutoSbor.lIIl11l111lIIl1ll.l1lIIlll11;
         } else if (GC.player.getInventory().getEmptySlot() == -1) {
            I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI("АвтоСбор: нет свободных слотов в инвентаре, освободите место");
            this.I1II1ll1lIl1IlIl1IlIllll();
            this.I11Ill1III1lllIllII1 = AutoSbor.lIIl11l111lIIl1ll.l1lIIlll11;
         } else {
            this.l11l1I1l1llI11I1lI1II1I1111++;
            if (GC.currentScreen instanceof GenericContainerScreen var5) {
               ScreenHandler var7 = var5.getScreenHandler();
               String var3 = var5.getTitle().getString().replaceAll("§.", "").toLowerCase(Locale.ROOT).trim();
               if (var3.contains(this.l1Il1lIII.llIlI11I1l1l11ll1I1lIIlIll.toLowerCase(Locale.ROOT)) || lIIlIllIIll1.IIIlll111l111(var7)) {
                  this.II1Il11l111II11IIl(var7, var3, this.l1Il1lIII);
               } else if (!var3.contains("подтверждение покупки") && !var3.contains("подозрительная цена")) {
                  this.I1II1ll1lIl1IlIl1IlIllll();
               } else {
                  this.I11Ill1III1lllIllII1 = AutoSbor.lIIl11l111lIIl1ll.I11ll1IIII1l1I11l1II1ll;
                  if (this.llllll11lIlllI1.l1lll11l1l(200L, 90L)) {
                     this.II1Il11l111II11IIl(var7, "[Кyпить]");
                     this.llllll11lIlllI1.reset();
                  }
               }
            } else {
               this.I11Ill1III1lllIllII1 = AutoSbor.lIIl11l111lIIl1ll.ll111l11I1I11ll;
               if (GC.player.age >= 200 && this.llllll11lIlllI1.l1lll11l1l(1000L, 300L)) {
                  GC.player.networkHandler.sendChatCommand("ah search " + this.l1Il1lIII.llIlI11I1l1l11ll1I1lIIlIll);
                  this.llllll11lIlllI1.reset();
                  this.l11l1I1l1llI11I1lI1II1I1111 = 0;
               }
            }
         }
      }
   }

   private AutoSbor() {
   }

   private boolean l1IIl11lI(ScreenHandler var1) {
      if (var1.slots.size() <= 50) {
         return false;
      }

      if (GC.interactionManager != null && GC.player != null) {
         Slot var2 = var1.getSlot(50);
         if (var2 != null && var2.hasStack()) {
            if (var2.getStack().getItem() != Items.LIME_DYE) {
               return false;
            }

            this.Illl1lIll1Il1l1II11lI1IIIl = null;
            GC.interactionManager.clickSlot(var1.syncId, var2.id, 0, SlotActionType.PICKUP, GC.player);
            this.ll1IIl1ll11l1l11I = -1;
            this.l1lI111ll111.reset();
            this.l1111IIl1lIlI.reset();
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private void IllI1l1l1(ScreenHandler var1, int var2) {
      if (var2 >= 0 && var2 < var1.slots.size()) {
         if (GC.interactionManager != null && GC.player != null) {
            GC.interactionManager.clickSlot(var1.syncId, var1.getSlot(var2).id, 0, SlotActionType.PICKUP, GC.player);
         }
      }
   }

   public static final class II1Il11l111II11IIl {
      private final int II11lIl1llI;
      private final long I1Il1lIIlllI1IlIllIIII1II;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private II1Il11l111II11IIl(int var1, long var2) {
         this.II11lIl1llI = var1;
         this.I1Il1lIIlllI1IlIllIIII1II = var2;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.II11lIl1llI, this.I1Il1lIIlllI1IlIllIIII1II);
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "page=" + this.II11lIl1llI + ", " + "price=" + this.I1Il1lIIlllI1IlIllIIII1II + "]";
      }

      public long Ill1I11IIIlI1111lIll() {
         return this.I1Il1lIIlllI1IlIllIIII1II;
      }

      public int I1I11ll111llIllIII1I() {
         return this.II11lIl1llI;
      }
   }

   public static final class IllI1l1l1 {
      private volatile long last = System.currentTimeMillis();
      private volatile long lll11I1III1lIlIl1IIl;
      private static final int __avt = 23070;

      void I1lI1I1Il() {
         if (__avt == 23070) {
            this.last = 0L;
         } else {
            throw new IllegalStateException();
         }
      }

      boolean l1lll11l1l(long var1, long var3) {
         return System.currentTimeMillis() - (var1 + this.lll11I1III1lIlIl1IIl % (var3 + 1L)) >= this.last;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      void reset() {
         if (__avt == 23070) {
            this.last = System.currentTimeMillis();
            this.lll11I1III1lIlIl1IIl = ThreadLocalRandom.current().nextLong(Long.MAX_VALUE);
         } else {
            throw new IllegalStateException();
         }
      }
   }

   public static final class l1I1IlllIlI {
      private final int II1III1ll1IlII;
      private final int lI1lll1lIIlI11l11ll11;
      private final int I11IIlIIl1III1IIIIlII1I11;
      private static final int __avt = 23070;

      public int l11IlIlIII11I1l1ll1() {
         return this.I11IIlIIl1III1IIIIlII1I11;
      }

      public l1I1IlllIlI(int var1, int var2, int var3) {
         this.II1III1ll1IlII = var1;
         this.lI1lll1lIIlI11l11ll11 = var2;
         this.I11IIlIIl1III1IIIIlII1I11 = var3;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.II1III1ll1IlII, this.lI1lll1lIIlI11l11ll11, this.I11IIlIIl1III1IIIIlII1I11);
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public int l1IIII11lII1lI1l1II111lIl1() {
         return this.lI1lll1lIIlI11l11ll11;
      }

      @Override
      public final String toString() {
         return "l1I1IlllIlI[" + "placed=" + this.II1III1ll1IlII + ", " + "unknown=" + this.lI1lll1lIIlI11l11ll11 + ", " + "overflow=" + this.I11IIlIIl1III1IIIIlII1I11 + "]";
      }

      public int ll1IIIl1I1II() {
         return this.II1III1ll1IlII;
      }
   }

   public static class l1IIl11lI {
      private final ItemFilter l1lI111lIll1II1I;
      private final String llIlI11I1l1l11ll1I1lIIlIll;
      private final int II1Illllll1IIlIIllll1l1;
      private final int lI1l1I111lII1IIl111ll;
      private final float ll111IlIIlIll11111I;
      private final long IIl11IIllI1IIl1lIIl;
      private int lIl1I11IIlII1Il1Il1lIII;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }

      private l1IIl11lI(ItemFilter var1, String var2, int var3, int var4, float var5, long var6) {
         this.l1lI111lIll1II1I = var1;
         this.llIlI11I1l1l11ll1I1lIIlIll = var2;
         this.II1Illllll1IIlIIllll1l1 = var3;
         this.lI1l1I111lII1IIl111ll = var4;
         this.ll111IlIIlIll11111I = var5;
         this.IIl11IIllI1IIl1lIIl = var6;
      }
   }

   public static class l1lll11l1l {
      private final ItemStack l1l1lIIl1l1lII;
      private final String l1lIIII1I11IIIlIIllI1II;
      private final int III1I1IlI11l1II1IlIlIlIIllI1l;
      private final long llIl11Il1I111I111ll11ll;
      private static final int __avt = 0;

      private l1lll11l1l(ItemStack var1, String var2, int var3, long var4) {
         this.l1l1lIIl1l1lII = var1.copy();
         this.l1lIIII1I11IIIlIIllI1II = var2;
         this.III1I1IlI11l1II1IlIlIlIIllI1l = var3;
         this.llIl11Il1I111I111ll11ll = var4;
      }

      private static int __aetherealVaultGate() {
         return 0;
      }
   }

   enum lIIl11l111lIIl1ll {
      I1lII1lI1Il,
      ll111l11I1I11ll,
      I11ll1IIII1l1I11l1II1ll,
      Il1111Ill11I1lll1I1ll,
      l1lIIlll11;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
