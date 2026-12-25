package org.zenith.client.modules.impl.misc;

import com.darkmagician6.eventapi.EventTarget;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.Map.Entry;
import java.util.function.Predicate;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ClickSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.network.packet.c2s.play.CraftRequestC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.s2c.play.CloseScreenS2CPacket;
import net.minecraft.network.packet.s2c.play.CraftFailedResponseS2CPacket;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.InventoryS2CPacket;
import net.minecraft.network.packet.s2c.play.OpenScreenS2CPacket;
import net.minecraft.network.packet.s2c.play.ScreenHandlerSlotUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.SetCursorItemS2CPacket;
import net.minecraft.network.packet.s2c.play.SetPlayerInventoryS2CPacket;
import net.minecraft.registry.Registries;
import net.minecraft.screen.CraftingScreenHandler;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.ShulkerBoxScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import org.zenith.Color;
import org.zenith.I1I111ll;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.I1lIIIl1l11II1l1l11lIIIIl11ll;
import org.zenith.I1llIIl1l11lIIl1IlIIl1;
import org.zenith.ButtonSetting;
import org.zenith.II1lI1IlII1l1ll1;
import org.zenith.Rotation;
import org.zenith.IIIII1111111I11l1l1I1l1I1lI1l;
import org.zenith.IlI11lIIlIl1Il1I1lI;
import org.zenith.IllIlII1l1IIII11lllll1III1;
import org.zenith.Module;
import org.zenith.l11Il1IlIl1l;
import org.zenith.l11l1IIlIlIl1l1llIl1Illl1;
import org.zenith.l1III1lI11IlIl11lI1;
import org.zenith.l1IlIII1I1l11l1l11;
import org.zenith.l1l11lII1I;
import org.zenith.BooleanSetting;
import org.zenith.l1lIll1I1llII;
import org.zenith.ClientTickEvent;
import org.zenith.lI11ll1II111;
import org.zenith.Setting;
import org.zenith.Render2DEvent;
import org.zenith.ll11Il11Il1lIlII1IlIIlIl;
import org.zenith.ll1I1Il1111lIIIl;
import org.zenith.ll1lIlI11I1l11lll1ll;
import org.zenith.PacketEvent;
import org.zenith.Render3DEvent;
import org.zenith.llll1lI1lIll1Il11IIII11I1l;
import org.zenith.lllllIIII1l1111IllI;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.screens.nlgui.style.ZenithStyle;

@ModuleInfo(name = "AutoCraft", category = ModuleCategory.MISC, description = "module.autocraft.description")
public final class AutoCraft extends Module {
   public static final AutoCraft I111lllIllI1l = new AutoCraft();
   private static final int IIlIIlII111llll1lI = 0;
   private static final int l1lIII1lII11I1llIllI1I1Il11lI = 36;
   private static final long lIIIllI1l11 = 85L;
   private static final int ll1IIll1l1I = 40;
   private static final int I11IIllIIIIII1ll1Il11llII1l = 30;
   private static final int III1llI1Illlll1l1l1lllI1Il1I1l = 12;
   private static final int II111ll1I1IIl1Il11 = 10;
   private static final int lI11IIl1I11II = 3;
   private static final int Illl1IlllI1I111l1Il = 96;
   private static final int IlIlII1ll1l1llI = 2304;
   private static final int IlllIlllI11lIII11IllIl111 = 4;
   private final ButtonSetting openEditor = new ButtonSetting("module.autoCraft.openEditor", this::lll11l1ll11I1I11I1III1l1l111);
   private final BooleanSetting autoTake = new BooleanSetting("module.autoCraft.autoTake", "module.autoCraft.autoTake.desc", true);
   private final BooleanSetting autoStore = new BooleanSetting("module.autoCraft.autoStore", "module.autoCraft.autoStore.desc", true);
   private final BooleanSetting batch = new BooleanSetting("module.autoCraft.batch", "module.autoCraft.batch.desc", true);
   private final BooleanSetting craftComponents = new BooleanSetting(
      "module.autoCraft.craftComponents", "module.autoCraft.craftComponents.desc", true
   );
   private final BooleanSetting highlight = new BooleanSetting("module.autoCraft.highlight", "module.autoCraft.highlight.desc", true);
   private final II1lI1IlII1l1ll1 Il1ll11IIlI1I1lI1lIIIlllI1ll = new II1lI1IlII1l1ll1();
   private final l11l1IIlIlIl1l1llIl1Illl1 l1I11lIl111l11I = new l11l1IIlIlIl1l1llIl1Illl1(this.Il1ll11IIlI1I1lI1lIIIlllI1ll);
   private final ll1I1Il1111lIIIl Il1IlI1111IlllllIIl1l = new ll1I1Il1111lIIIl();
   private final IlI11lIIlIl1Il1I1lI l11l1l1III1I1l = new IlI11lIIlIl1Il1I1lI();
   private final ItemStack[] ll11IlIII1I = new ItemStack[36];
   private final int[] lI1IlI1IlIII1 = new int[36];
   private final l1III1lI11IlIl11lI1.II1Il11l111II11IIl[] l11I1Illl11 = new l1III1lI11IlIl11lI1.II1Il11l111II11IIl[36];
   private String lI1II1I11IlIIllIIl1III1l1ll1 = "";
   private int IlI1ll1l11IlllI111lIlIll111llI;
   private int II1l1IlI11l1llI1Il1lIII;
   private String statusText = "";
   private ClientWorld Il111IIIIllIII;
   private AutoCraft.l1lll11l1l ll1I11lI11IlIl1I1l1III1l11;
   private AutoCraft.l1I1IlllIlI IIlIIlI1lI1111 = AutoCraft.l1I1IlllIlI.IlIIIIlllIIl1II11I1l111;
   private int lII1lI1l1IlI11lI1Il;
   private int I11III1l = -1;
   private int IlII1I1II1II1lIIllI11;
   private Rotation lI1l11II1IIIIIIII1;
   private String lIlI1l11lI1IlIl1lIlIIII = "";
   private int II111l11I1I;
   private volatile int IIlI111Il11IlIll = -1;
   private volatile int IIlI111Il11I = -1;
   private static final int __avt = __aetherealVaultGate();

   private int II111l11IlIlII111Il() {
      int var1 = 0;

      for (int var2 = 0; var2 < 36; var2++) {
         if (GC.player.getInventory().getStack(var2).isEmpty()) {
            var1++;
         }
      }

      return var1;
   }

   private void ll111l11IIlI1l11lI1lIl11III111() {
      int var1 = 0;

      for (l1IlIII1I1l11l1l11 var3 : this.Il1ll11IIlI1I1lI1lIIIlllI1ll.all()) {
         if (var3.lII1I1l1I11111l1llI1()) {
            var1++;
            ll11Il11Il1lIlII1IlIIlIl.log("recipes:   " + var3);
         }
      }

      ll11Il11Il1lIlII1IlIIlIl.log(
         "recipes: книга пересобрана, верстачных "
            + this.Il1ll11IIlI1I1lI1lIIIlllI1ll.all().size()
            + " (серверных "
            + var1
            + "), прочих "
            + this.Il1ll11IIlI1I1lI1lIIIlllI1ll.ll1llI1l1()
      );
   }

   private l1III1lI11IlIl11lI1.II1Il11l111II11IIl IIIII1111111I11l1l1I1l1I1lI1l(int var1) {
      ItemStack var2 = GC.player.getInventory().getStack(var1);
      if (var2 != this.ll11IlIII1I[var1] || var2.getCount() != this.lI1IlI1IlIII1[var1]) {
         this.ll11IlIII1I[var1] = var2;
         this.lI1IlI1IlIII1[var1] = var2.getCount();
         this.l11I1Illl11[var1] = var2.isEmpty() ? null : l1III1lI11IlIl11lI1.II1Il11l111II11IIl.ll1IlIIl1l1lI11lI111l(var2);
      }

      return this.l11I1Illl11[var1];
   }

   private String l11IllIlIllI() {
      if (GC.player == null) {
         return "-";
      }

      TreeMap var1 = new TreeMap();
      int var2 = 0;

      for (int var3 = 0; var3 < 36; var3++) {
         ItemStack var4 = GC.player.getInventory().getStack(var3);
         if (var4.isEmpty()) {
            var2++;
         } else {
            String var5 = l1III1lI11IlIl11lI1.EventSetScreen(var4);
            var1.merge(l1III1lI11IlIl11lI1.lllll1l1IlIIIIIIIlIlII11(var4) + (var5.isEmpty() ? "" : " '" + var5 + "'"), var4.getCount(), Integer::sum);
         }
      }

      return "free=" + var2 + " " + var1;
   }

   public llll1lI1lIll1Il11IIII11I1l IIlI1IlI1Il1lI1IIl1IlII1lII11() {
      return this.I1lIIIll1lIl11I1111lII();
   }

   private String l1I1IlllIlI(CraftingScreenHandler var1) {
      StringBuilder var2 = new StringBuilder("result=").append(ll11Il11Il1lIlII1IlIIlIl.KeyEvent(var1.getSlot(0).getStack())).append(" grid=[");

      for (int var3 = 1; var3 <= 9; var3++) {
         if (var3 > 1) {
            var2.append(var3 % 3 == 1 ? " / " : ", ");
         }

         var2.append(ll11Il11Il1lIlII1IlIIlIl.KeyEvent(var1.getSlot(var3).getStack()));
      }

      return var2.append(']').toString();
   }

   @Override
   public JsonObject save() {
      JsonObject var1 = super.save();
      JsonObject var2 = new JsonObject();
      var2.addProperty("selectedRecipe", this.lI1II1I11IlIIllIIl1III1l1ll1);
      var2.addProperty("amount", this.IlI1ll1l11IlllI111lIlIll111llI);
      var1.add("AutoCraftData", var2);
      return var1;
   }

   @EventTarget
   public void l1lll11l1l(IIIII1111111I11l1l1I1l1I1lI1l var1) {
      if (this.lI1l11II1IIIIIIII1 != null) {
         Rotation var2 = this.lI1l11II1IIIIIIII1;
         GA.II1Il11l111II11IIl(
            new lllllIIII1l1111IllI(var2, () -> GB.II1Il11l111II11IIl(GB.IIIl11IIII11llIIl111l(), var2), GB.IIIl11IIII11llIIl111l()), 5, this
         );
      }
   }

   public static int II1Il11l111II11IIl(l1IlIII1I1l11l1l11 var0, llll1lI1lIll1Il11IIII11I1l var1) {
      int var2 = Integer.MAX_VALUE;

      for (lI11ll1II111 var4 : var0.IIl1Il1llI11l11I()) {
         var2 = Math.min(var2, var1.l1I1IlllIlI(var4) / Math.max(1, var4.count()));
         if (var2 == 0) {
            return 0;
         }
      }

      return var2 == Integer.MAX_VALUE ? 0 : var2;
   }

   private int lllIlIIIII1l(ItemStack var1) {
      int var2 = 0;

      for (int var3 = 0; var3 < 36; var3++) {
         ItemStack var4 = GC.player.getInventory().getStack(var3);
         if (var4.isEmpty()) {
            var2 += var1.getMaxCount();
         } else if (ItemStack.areItemsAndComponentsEqual(var4, var1)) {
            var2 += Math.max(0, var4.getMaxCount() - var4.getCount());
         }
      }

      return var2;
   }

   public l1IlIII1I1l11l1l11 IIll11lI1IlII11l1l1I1lI1() {
      return this.Il1ll11IIlI1I1lI1lIIIlllI1ll.IlIIlI1llIII1I1Il1IIlIl1lIl1lI(this.lI1II1I11IlIIllIIl1III1l1ll1);
   }

   private void Illl1l1l11lllIll111Il() {
      AutoCraft.l1lll11l1l var1 = this.ll1I11lI11IlIl1I1l1III1l11;
      if (var1 == null) {
         this.IIlIIlI1lI1111 = AutoCraft.l1I1IlllIlI.IlIIIIlllIIl1II11I1l111;
      } else {
         BlockHitResult var2 = this.IllI1l1l1(var1);
         if (var2 == null) {
            ll11Il11Il1lIlII1IlIIlIl.log("open: до цели больше не дотянуться, " + var1);
            this.Il11l1l11I1l11IIIlIlIl111();
         } else {
            this.lI1l11II1IIIIIIII1 = I1I111ll.lI1lIIlIIll1(var2.getPos());
            if (this.l11l1l1III1I1l.IIIIlIllI1111I1lIl(85L)) {
               I1llIIl1l11lIIl1IlIIl1 var3 = this.Il1IlI1111IlllllIIl1l.Il11I1lI1llll1I1111ll(var1.llll1l11IIIIl1l);
               BlockPos var4 = var3 == null ? null : (var3.pos().equals(var1.llll1l11IIIIl1l) ? var3.IIIlll1lIl1l1I1II1l1l1Il1I() : var3.pos());
               Vec3d var5 = GC.player.getEyePos();
               double var6 = GC.player.getBlockInteractionRange();
               BlockHitResult var8 = l1lIll1I1llII.II1Il11l111II11IIl(var1.llll1l11IIIIl1l, var4, var5, GA.I1IIIII1IIlIIllIlI1I1l1l1lIII(), var6);
               if (var8 == null) {
                  if (--this.lII1lI1l1IlI11lI1Il <= 0) {
                     ll11Il11Il1lIlII1IlIIlIl.log(
                        "open: поворот не довёл взгляд до цели за 40 тиков, "
                           + var1
                           + " поворот="
                           + GA.I1IIIII1IIlIIllIlI1I1l1l1lIII()
                           + " цель="
                           + this.lI1l11II1IIIIIIII1
                     );
                     this.Il1IlI1111IlllllIIl1l.l11Il1Il1IIl(var1.llll1l11IIIIl1l);
                     this.Il11l1l11I1l11IIIlIlIl111();
                  } else {
                     this.statusText = "Поворачиваюсь к " + this.lI1lIIIll1ll1IlI1I1I();
                  }
               } else if (GC.player.isSneaking()) {
                  this.statusText = "Отпустите Shift — с ним сундук не откроется";
               } else {
                  ll11Il11Il1lIlII1IlIIlIl.log(
                     "open "
                        + var1.l111l1lI1Il11II111l1lII111
                        + ": кликаю "
                        + CloudManager(var8.getBlockPos())
                        + " сторона="
                        + var8.getSide()
                        + " точка="
                        + var8.getPos()
                        + " поворот="
                        + GA.I1IIIII1IIlIIllIlI1I1l1l1lIII()
                        + " вРуке="
                        + ll11Il11Il1lIlII1IlIIlIl.KeyEvent(GC.player.getMainHandStack())
                  );
                  IllIlII1l1IIII11lllll1III1.II1Il11l111II11IIl(var8, Hand.MAIN_HAND);
                  this.IIlIIlI1lI1111 = AutoCraft.l1I1IlllIlI.IlI11l1ll1II;
                  this.lII1lI1l1IlI11lI1Il = 30;
                  this.l11l1l1III1I1l.reset();
                  this.statusText = "Открываю " + this.lI1lIIIll1ll1IlI1I1I() + "...";
               }
            }
         }
      }
   }

   private I1llIIl1l11lIIl1IlIIl1 Ill1I1l1lII() {
      boolean var1 = this.autoTake.isEnabled() || this.autoStore.isEnabled();
      boolean var2 = this.autoStore.isEnabled();

      for (I1llIIl1l11lIIl1IlIIl1 var4 : this.Il1IlI1111IlllllIIl1l.llIIII1llIIIlll1()) {
         if (this.Il1IlI1111IlllllIIl1l.IllI1l1l1(var4)
            && !var4.I11l1IlI11l1llIll1llIl1IlI().lI11IIIl111lI1IIII1lIIII()
            && (
               var4.ll11l1ll1() == I1lIIIl1l11II1l1l11lIIIIl11ll.III11II1I1IlIl && var1
                  || var4.ll11l1ll1() == I1lIIIl1l11II1l1l11lIIIIl11ll.IIlllIIl1lIlI && var2
            )) {
            return var4;
         }
      }

      return null;
   }

   private int l1I1IlllIlI(l1IlIII1I1l11l1l11 var1, int var2) {
      int var3 = 0;

      for (lI11ll1II111 var5 : var1.IIl1Il1llI11l11I()) {
         int var6 = var5.count() * var2 - this.II1Il11l111II11IIl(var5);
         if (var6 > 0) {
            var6 -= this.l1IIl11lI(var5::matches);
            if (var6 > 0) {
               var3 += (var6 + var5.maxStack() - 1) / var5.maxStack();
            }
         }
      }

      int var7 = var1.lIl11Ill1111111l1llII11lllI() * var2 - this.l1IIl11lI(var1::IllIl11l111Il11IlI1Il);
      if (var7 > 0) {
         int var8 = Math.max(1, var1.lI1lIIl1ll1I1I1lII111IIIIll1I().getMaxCount());
         var3 += (var7 + var8 - 1) / var8;
      }

      return var3;
   }

   private void lIIl11l111lIIl1ll(Render2DEvent var1) {
      if (this.isEnabled()) {
         String var2 = this.statusText;
         if (var2 != null && !var2.isBlank()) {
            Font var3 = Fonts.NEW_REGULAR.getFont(8.0F);
            float var4 = var3.width(var2) + 14.0F;
            float var5 = GC.getWindow().getScaledWidth() / 2.0F - var4 / 2.0F;
            float var6 = GC.getWindow().getScaledHeight() - 54;
            ZenithStyle var7 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
            Color var8 = var7 == null
               ? new Color(14, 14, 16, 160)
               : var7.getPanelLeftBackground().lI11lIl11Il11111llll().IlI11I1llI1IIlIIIIlII1l1(160);
            var1.l1llII1IIlIlIIlI1()
               .drawRoundedRect(var5, var6, var4, 16.0F, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(5.0F), var8);
            float var9 = var6 + (16.0F - var3.height()) / 2.0F - 1.0F;
            var1.l1llII1IIlIlIIlI1().drawText(var3, var2, var5 + var4 / 2.0F - var3.width(var2) / 2.0F, var9, Color.Sa);
         }
      }
   }

   private void Il11l1l11I1l11IIIlIlIl111() {
      AutoCraft.l1lll11l1l var1 = this.ll1I11lI11IlIl1I1l1III1l11;
      if (var1 != null
         && var1.l111l1lI1Il11II111l1lII111 == AutoCraft.IllI1l1l1.II1ll1lI11II1l11Il1Il1I1I11l11
         && var1.lll1llI1I1Ill11II1Il >= 0
         && GC.player != null) {
         int var2 = Math.max(0, this.l1I1IlllIlI(var1.IllII11I1l1lIIll11ll1II1I1.recipe()) - var1.lll1llI1I1Ill11II1Il);
         if (var1.llI11Ill1l11) {
            this.II1l1IlI11l1llI1Il1lIII += var2;
         }

         if (var2 > 0 && var1.IllII11I1l1lIIll11ll1II1I1.recipe().key().equals(this.lIlI1l11lI1IlIl1lIlIIII)) {
            this.II111l11I1I = 0;
            this.lIlI1l11lI1IlIl1lIlIIII = "";
         }

         ll11Il11Il1lIlII1IlIIlIl.log(
            "craft: " + var1.IllII11I1l1lIIll11ll1II1I1.recipe().name() + " готово " + var2 + " шт. (итог цели " + this.II1l1IlI11l1llI1Il1lIII + ")"
         );
      }

      if (GC.player != null && GC.player.currentScreenHandler != GC.player.playerScreenHandler) {
         this.lIIl11l111lIIl1ll(GC.player.currentScreenHandler);
         GC.player.closeHandledScreen();
      }

      this.ll1I11lI11IlIl1I1l1III1l11 = null;
      this.IIlIIlI1lI1111 = AutoCraft.l1I1IlllIlI.IlIIIIlllIIl1II11I1l111;
      this.lI1l11II1IIIIIIII1 = null;
      this.I11III1l = -1;
      this.l11l1l1III1I1l.reset();
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      Packet var2 = var1.lII11l1II11lllI111I1l1I1l1();
      if (var1.Ill1ll1I11l1lllIIl()) {
         if (var2 instanceof InventoryS2CPacket var3) {
            this.IIlI111Il11IlIll = var3.syncId();
         } else if (var2 instanceof CraftFailedResponseS2CPacket var4) {
            this.IIlI111Il11I = var4.syncId();
         }
      }

      String var5 = var1.l1IlIl1lllllllI1l1() ? lIIIlI1III1(var2) : IIl1IlII1III1IIl1IIl(var2);
      if (var5 != null) {
         ll11Il11Il1lIlII1IlIIlIl.log((var1.l1IlIl1lllllllI1l1() ? ">> " : "<< ") + var5);
      }
   }

   private void I1Il111Ill11() {
      if (this.IIlIIlI1lI1111 == AutoCraft.l1I1IlllIlI.IlI1lI111lIlllI1l1Il11Illl) {
         this.IIlIIlI1lI1111 = AutoCraft.l1I1IlllIlI.IlIIIIlllIIl1II11I1l111;
         this.ll1I11lI11IlIl1I1l1III1l11 = null;
      }

      this.lI1l11II1IIIIIIII1 = null;
   }

   public BooleanSetting II1l11I11l11lII1lI1I11IIIII() {
      return this.highlight;
   }

   private boolean II1Il11l111II11IIl(l1IlIII1I1l11l1l11 var1, int var2, boolean var3) {
      if (var3 && !this.batch.isEnabled()) {
         return false;
      }

      if (var2 <= 1) {
         return false;
      }

      for (lI11ll1II111 var5 : var1.IIl1Il1llI11l11I()) {
         if (this.II1Il11l111II11IIl(var5) > var5.count() * var2) {
            return false;
         }
      }

      return true;
   }

   @Override
   public void onDisable() {
      ll11Il11Il1lIlII1IlIIlIl.log(
         "AutoCraft выключен: phase=" + this.IIlIIlI1lI1111 + " task=" + this.ll1I11lI11IlIl1I1l1III1l11 + " статус='" + this.statusText + "'"
      );
      if (GC.player != null && GC.player.currentScreenHandler != GC.player.playerScreenHandler) {
         this.lIIl11l111lIIl1ll(GC.player.currentScreenHandler);
         GC.player.closeHandledScreen();
      }

      this.II11Il1lI1l11I1I();
      super.onDisable();
   }

   public llll1lI1lIll1Il11IIII11I1l ll1ll1ll1l1II() {
      return this.CosmeticsLoader(false);
   }

   public boolean l1I1IlllIlI(l1IlIII1I1l11l1l11 var1, llll1lI1lIll1Il11IIII11I1l var2) {
      if (II1Il11l111II11IIl(var1, var2) > 0) {
         return true;
      }

      if (!this.craftComponents.isEnabled()) {
         return false;
      }

      this.l1I11lIl111l11I.IlII1lII1lIIIll(true);
      return this.l1I11lIl111l11I.II1Il11l111II11IIl(var1, 1, var2).I1lll1Il1I1IlIlIIll();
   }

   private int II1Il11l111II11IIl() {
      return 0;
   }

   private BlockHitResult IllI1l1l1(AutoCraft.l1lll11l1l var1) {
      if (var1.l111l1lI1Il11II111l1lII111 == AutoCraft.IllI1l1l1.II1ll1lI11II1l11Il1Il1I1I11l11) {
         for (ll1I1Il1111lIIIl.II1Il11l111II11IIl var3 : this.Il1IlI1111IlllllIIl1l.III1lII1lIllI1IlIIlIIIIIll()) {
            if (var3.pos().equals(var1.llll1l11IIIIl1l)) {
               return var3.I1I11IIlIl();
            }
         }

         return null;
      } else {
         I1llIIl1l11lIIl1IlIIl1 var2 = this.Il1IlI1111IlllllIIl1l.Il11I1lI1llll1I1111ll(var1.llll1l11IIIIl1l);
         return var2 == null ? null : var2.I1I11IIlIl();
      }
   }

   private int l1IIl11lI(Predicate<ItemStack> var1) {
      int var2 = 0;

      for (int var3 = 0; var3 < 36; var3++) {
         ItemStack var4 = GC.player.getInventory().getStack(var3);
         if (!var4.isEmpty() && var1.test(var4)) {
            var2 += Math.max(0, var4.getMaxCount() - var4.getCount());
         }
      }

      return var2;
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         super.onEnable();
         this.II11Il1lI1l11I1I();
         this.II1l1IlI11l1llI1Il1lIII = 0;
         this.II111l11I1I = 0;
         this.lIlI1l11lI1IlIl1lIlIIII = "";
         this.statusText = "";
         this.Il111IIIIllIII = GC.world;
         this.Il1ll11IIlI1I1lI1lIIIlllI1ll.IIIl1lIl1I1111llIlI1IIlIlI(true);
         this.Il1IlI1111IlllllIIl1l.l11I1I11llI();
         this.Il1IlI1111IlllllIIl1l.II1Il11l111II11IIl(true);
         ll11Il11Il1lIlII1IlIIlIl.l1IIlllI1II11l(
            "AutoCraft включён: сервер="
               + (GC.getCurrentServerEntry() == null ? "одиночка" : GC.getCurrentServerEntry().address)
               + " рецепт="
               + this.lI1II1I11IlIIllIIl1III1l1ll1
               + " количество="
               + (this.IlI1ll1l11IlllI111lIlIll111llI <= 0 ? "∞" : this.IlI1ll1l11IlllI111lIlIll111llI)
               + " autoTake="
               + this.autoTake.isEnabled()
               + " autoStore="
               + this.autoStore.isEnabled()
               + " batch="
               + this.batch.isEnabled()
               + " components="
               + this.craftComponents.isEnabled()
               + " рецептов в книге="
               + this.Il1ll11IIlI1I1lI1lIIIlllI1ll.all().size()
               + (
                  GC.player == null
                     ? ""
                     : " игрок="
                        + CloudManager(GC.player.getBlockPos())
                        + " дальность="
                        + String.format(Locale.ROOT, "%.2f", GC.player.getBlockInteractionRange())
               )
         );
         this.llI111I1lI1llllIIIllll1Il1();
      } else {
         throw new IllegalStateException();
      }
   }

   private boolean II1Il11l111II11IIl(l1IlIII1I1l11l1l11 var1, String var2) {
      ItemStack var3 = this.I1lIIII1III1lIlIl1l(var1::IllIl11l111Il11IlI1Il);
      if (var3.isEmpty()) {
         return false;
      }

      I1llIIl1l11lIIl1IlIIl1 var4 = this.II1Il11l111II11IIl(var3, true);
      if (var4 == null) {
         ll11Il11Il1lIlII1IlIIlIl.ConfigManager("store", "готовое некуда положить: складов со свободным местом нет");
         return false;
      }

      if (var4.ll11l1ll1() != I1lIIIl1l11II1l1l11lIIIIl11ll.IIlllIIl1lIlI) {
         ll11Il11Il1lIlII1IlIIlIl.ConfigManager("store", "склада (сундука с воронкой) со свободным местом нет — кладу готовое в сундук с ресурсами");
      }

      AutoCraft.II1Il11l111II11IIl var5 = new AutoCraft.II1Il11l111II11IIl(var3, var1::IllIl11l111Il11IlI1Il, Integer.MAX_VALUE);
      this.II1Il11l111II11IIl(AutoCraft.l1lll11l1l.II1Il11l111II11IIl(var4.pos(), List.of(var5), "готовое: " + var2));
      return true;
   }

   private void l1lll11l1l(ScreenHandler var1) {
      AutoCraft.l1lll11l1l var2 = this.ll1I11lI11IlIl1I1l1III1l11;
      if (var2 == null) {
         this.Il11l1l11I1l11IIIlIlIl111();
      } else if (var2.l111l1lI1Il11II111l1lII111 == AutoCraft.IllI1l1l1.II1ll1lI11II1l11Il1Il1I1I11l11) {
         if (var1 instanceof CraftingScreenHandler var6) {
            this.II1Il11l111II11IIl(var6, var2);
         } else {
            ll11Il11Il1lIlII1IlIIlIl.log("screen: ждал верстак, открылось " + var1.getClass().getSimpleName());
            this.Il1IlI1111IlllllIIl1l.l11Il1Il1IIl(var2.llll1l11IIIIl1l);
            this.Il11l1l11I1l11IIIlIlIl111();
         }
      } else if (!(var1 instanceof GenericContainerScreenHandler) && !(var1 instanceof ShulkerBoxScreenHandler)) {
         ll11Il11Il1lIlII1IlIIlIl.log("screen: ждал сундук, открылось " + var1.getClass().getSimpleName());
         this.Il1IlI1111IlllllIIl1l.l11Il1Il1IIl(var2.llll1l11IIIIl1l);
         this.Il11l1l11I1l11IIIlIlIl111();
      } else {
         boolean var3 = this.IIlI111Il11IlIll == var1.syncId && this.IlII1I1II1II1lIIllI11 >= 2 || this.IlII1I1II1II1lIIllI11 >= 12;
         if (!var3) {
            this.statusText = "Читаю содержимое сундука...";
         } else {
            int var4 = Math.max(0, var1.slots.size() - 36);
            l1l11lII1I var5 = this.JsonFileUtils(var2.llll1l11IIIIl1l);
            if (var5 != null) {
               var5.l1lll11l1l(var1, var4);
            }

            if (var2.IIIIIl11IIIlI11I1 >= 96) {
               ll11Il11Il1lIlII1IlIIlIl.log("screen: слишком много кликов в одном окне, бросаю " + var2);
               this.Il11l1l11I1l11IIIlIlIl111();
            } else {
               switch (var2.l111l1lI1Il11II111l1lII111) {
                  case IIIl1lI1l1lIlII1II1I11l1:
                     ll11Il11Il1lIlII1IlIIlIl.log(
                        "analyze: " + CloudManager(var2.llll1l11IIIIl1l) + " " + (var5 == null ? "?" : var5.ll1l1II1II1Il())
                     );
                     this.Il11l1l11I1l11IIIlIlIl111();
                     break;
                  case IlIII1l1lIl:
                     this.II1Il11l111II11IIl(var1, var4, var2);
                     break;
                  case lIl1llIllI:
                     this.l1I1IlllIlI(var1, var4, var2);
                     break;
                  default:
                     this.Il11l1l11I1l11IIIlIlIl111();
               }
            }
         }
      }
   }

   private l1l11lII1I JsonFileUtils(BlockPos var1) {
      I1llIIl1l11lIIl1IlIIl1 var2 = this.Il1IlI1111IlllllIIl1l.Il11I1lI1llll1I1111ll(var1);
      return var2 == null ? null : var2.I11l1IlI11l1llIll1llIl1IlI();
   }

   private int II1Il11l111II11IIl(lI11ll1II111 var1) {
      int var2 = 0;

      for (int var3 = 0; var3 < 36; var3++) {
         l1III1lI11IlIl11lI1.II1Il11l111II11IIl var4 = this.IIIII1111111I11l1l1I1l1I1lI1l(var3);
         if (var4 != null && var1.l1I1IlllIlI(var4)) {
            var2 += GC.player.getInventory().getStack(var3).getCount();
         }
      }

      return var2;
   }

   private void II1Il11l111II11IIl(ScreenHandler var1, int var2, SlotActionType var3, String var4) {
      String var5 = "";
      var5 = "slot=" + this.l1I1IlllIlI(var1, var2) + " cursor=" + ll11Il11Il1lIlII1IlIIlIl.KeyEvent(var1.getCursorStack());
      GC.interactionManager.clickSlot(var1.syncId, var2, 0, var3, GC.player);
      ll11Il11Il1lIlII1IlIIlIl.log(
         "click "
            + var4
            + ": sync="
            + var1.syncId
            + " slot="
            + var2
            + " "
            + var3
            + " | до: "
            + var5
            + " | после: slot="
            + this.l1I1IlllIlI(var1, var2)
            + " cursor="
            + ll11Il11Il1lIlII1IlIIlIl.KeyEvent(var1.getCursorStack())
      );
   }

   private void II11Il1lI1l11I1I() {
      this.ll1I11lI11IlIl1I1l1III1l11 = null;
      this.IIlIIlI1lI1111 = AutoCraft.l1I1IlllIlI.IlIIIIlllIIl1II11I1l111;
      this.lII1lI1l1IlI11lI1Il = 0;
      this.I11III1l = -1;
      this.IlII1I1II1II1lIIllI11 = 0;
      this.lI1l11II1IIIIIIII1 = null;
      this.IIlI111Il11IlIll = -1;
      this.IIlI111Il11I = -1;
   }

   private I1llIIl1l11lIIl1IlIIl1 II1Il11l111II11IIl(ItemStack var1, I1lIIIl1l11II1l1l11lIIIIl11ll var2) {
      I1llIIl1l11lIIl1IlIIl1 var3 = null;
      I1llIIl1l11lIIl1IlIIl1 var4 = null;

      for (I1llIIl1l11lIIl1IlIIl1 var6 : this.Il1IlI1111IlllllIIl1l.llIIII1llIIIlll1()) {
         if (var6.ll11l1ll1() == var2
            && this.Il1IlI1111IlllllIIl1l.IllI1l1l1(var6)
            && var6.I11l1IlI11l1llIll1llIl1IlI().lI11IIIl111lI1IIII1lIIII()
            && var6.I11l1IlI11l1llIll1llIl1IlI().lII1llllIIIl111IllIlI(var1) > 0) {
            if (var3 == null && var6.I11l1IlI11l1llIll1llIl1IlI().lIlII1lIlIllI1lIIl1IIIIll1l(var1)) {
               var3 = var6;
            }

            if (var4 == null) {
               var4 = var6;
            }
         }
      }

      return var3 != null ? var3 : var4;
   }

   public ll1lIlI11I1l11lll1ll ll1ll1ll1l1II(l1IlIII1I1l11l1l11 var1, llll1lI1lIll1Il11IIII11I1l var2, int var3) {
      return null;
   }

   private int l1I1IlllIlI(l1IlIII1I1l11l1l11 var1) {
      int var2 = 0;

      for (int var3 = 0; var3 < 36; var3++) {
         l1III1lI11IlIl11lI1.II1Il11l111II11IIl var4 = this.IIIII1111111I11l1l1I1l1I1lI1l(var3);
         if (var4 != null && var1.I1lIllII1lllI1l1II11I11().II1Il11l111II11IIl(var4)) {
            var2 += GC.player.getInventory().getStack(var3).getCount();
         }
      }

      return var2;
   }

   private int II1Il11l111II11IIl(l1IlIII1I1l11l1l11 var1) {
      if (this.IlI1ll1l11IlllI111lIlIll111llI <= 0) {
         return 2304;
      }

      int var2 = this.IlI1ll1l11IlllI111lIlIll111llI - this.II1l1IlI11l1llI1Il1lIII;
      return var2 <= 0 ? 0 : (var2 + var1.lIl11Ill1111111l1llII11lllI() - 1) / var1.lIl11Ill1111111l1llII11lllI();
   }

   public void KeybindSetting(String var1) {
      String var2 = var1 == null ? "" : var1;
      if (!var2.equals(this.lI1II1I11IlIIllIIl1III1l1ll1)) {
         this.lI1II1I11IlIIllIIl1III1l1ll1 = var2;
         this.II1l1IlI11l1llI1Il1lIII = 0;
         this.II111l11I1I = 0;
         this.lIlI1l11lI1IlIl1lIlIIII = "";
         if (this.ll1I11lI11IlIl1I1l1III1l11 != null) {
            this.Il11l1l11I1l11IIIlIlIl111();
         }

         ll11Il11Il1lIlII1IlIIlIl.log("выбран рецепт " + var2);
      }
   }

   private llll1lI1lIll1Il11IIII11I1l I1lIIIll1lIl11I1111lII() {
      return this.CosmeticsLoader(this.autoTake.isEnabled());
   }

   public BooleanSetting I1II1lll1I11l11l1Ill1llI11lI() {
      return this.batch;
   }

   private void Il1ll1l1IIlIIlIl1IIII11l11I111() {
      l1IlIII1I1l11l1l11 var1 = this.IIll11lI1IlII11l1l1I1lI1();
      if (var1 == null) {
         this.statusText = this.Il1ll11IIlI1I1lI1lIIIlllI1ll.all().isEmpty() ? "Книга рецептов пуста" : "Выберите рецепт в меню";
      } else if (this.l11l1l1III1I1l.IIIIlIllI1111I1lIl(85L)) {
         I1llIIl1l11lIIl1IlIIl1 var2 = this.Ill1I1l1lII();
         if (var2 != null) {
            this.II1Il11l111II11IIl(AutoCraft.l1lll11l1l.I1lIl1lIIl1l111lllIlIIlIIlI1(var2.pos()));
         } else {
            int var3 = this.II1Il11l111II11IIl(var1);
            int var4 = this.IllI1l1l1(var1);
            boolean var5 = this.autoStore.isEnabled();
            if (var3 <= 0) {
               if (!var5 || var4 <= 0 || !this.II1Il11l111II11IIl(var1, "собрано сколько нужно")) {
                  this.I1I1lI111lII1("Готово: собрано " + this.II1l1IlI11l1llI1Il1lIII + " × " + var1.name(), true);
               }
            } else {
               llll1lI1lIll1Il11IIII11I1l var6 = this.I1lIIIll1lIl11I1111lII();
               int var7 = this.II1Il11l111II11IIl(var1, var6, var3);
               if (var7 <= 0) {
                  if (!var5 || var4 <= 0 || !this.II1Il11l111II11IIl(var1, "ресурсы кончились")) {
                     ll1lIlI11I1l11lll1ll var16 = this.l1I11lIl111l11I.II1Il11l111II11IIl(var1, 1, var6);
                     String var17 = var16.lllI1Il1l11llIllIIllIIlI1() == null
                        ? "ресурсов"
                        : var16.lllI1Il1l11llIllIIllIIlI1().label() + " ×" + var16.llIIIIIlII1l1II1lll1llllIl();
                     ll11Il11Il1lIlII1IlIIlIl.log("decide: собрать нельзя, не хватает " + var17 + " | пул " + this.II1Il11l111II11IIl(var6));
                     this.I1I1lI111lII1(
                        this.II1l1IlI11l1llI1Il1lIII > 0
                           ? "Готово: собрано " + this.II1l1IlI11l1llI1Il1lIII + ". Дальше не хватает: " + var17
                           : "Не хватает: " + var17,
                        this.II1l1IlI11l1llI1Il1lIII > 0
                     );
                  }
               } else {
                  ll1lIlI11I1l11lll1ll var8 = this.l1I11lIl111l11I.II1Il11l111II11IIl(var1, var7, var6);
                  ll1lIlI11I1l11lll1ll.II1Il11l111II11IIl var9 = var8.llIllIlI1III1ll11lI11IlI1();
                  if (var9 == null) {
                     this.I1I1lI111lII1("Не удалось составить план крафта", false);
                  } else {
                     ll11Il11Il1lIlII1IlIIlIl.ConfigManager("plan", var7 + " × " + var1.name() + ": " + var8.lII1I1ll1IIl());
                     int var10 = this.II1Il11l111II11IIl(var9.recipe(), var9.I1IIIl1lllIIIl1l111lIIl1());
                     if (!var5
                        || var4 <= 0
                        || var4 < 4 && var10 >= var9.I1IIIl1lllIIIl1l111lIIl1()
                        || !this.II1Il11l111II11IIl(var1, var10 < var9.I1IIIl1lllIIIl1l111lIIl1() ? "нужно место" : "накопилось")) {
                        if (var10 <= 0) {
                           if (!this.II1Il11l111II11IIl(var8)) {
                              if (!var5 || var4 <= 0 || !this.II1Il11l111II11IIl(var1, "нужно место")) {
                                 this.I1I1lI111lII1("Инвентарь забит — освободите место", false);
                              }
                           }
                        } else {
                           LinkedHashMap var11 = new LinkedHashMap();
                           boolean var12 = false;

                           for (lI11ll1II111 var14 : var9.recipe().IIl1Il1llI11l11I()) {
                              int var15 = var14.count() * var10;
                              var11.put(var14, var15);
                              var12 |= this.II1Il11l111II11IIl(var14) < var15;
                           }

                           if (!var12) {
                              ll1I1Il1111lIIIl.II1Il11l111II11IIl var18 = this.Il1IlI1111IlllllIIl1l.lIII11ll();
                              if (var18 == null) {
                                 this.I1I1lI111lII1(
                                    this.Il1IlI1111IlllllIIl1l.III1lII1lIllI1IlIIlIIIIIll().isEmpty()
                                       ? "Рядом нет верстака"
                                       : "До верстака не дотянуться — он за стеной или далеко",
                                    false
                                 );
                              } else {
                                 boolean var20 = var9.recipe() == var1;
                                 this.II1Il11l111II11IIl(AutoCraft.l1lll11l1l.II1Il11l111II11IIl(var18.pos(), var9, var10, var20));
                              }
                           } else if (!this.autoTake.isEnabled()) {
                              this.I1I1lI111lII1("В инвентаре не хватает ресурсов (забор из сундуков выключен)", false);
                           } else {
                              I1llIIl1l11lIIl1IlIIl1 var19 = this.l1IIl11lI(var11);
                              if (var19 == null) {
                                 ll11Il11Il1lIlII1IlIIlIl.log("decide: план есть, а сундука с ресурсами нет — перечитаю сундуки. want=" + var11);
                                 this.Il1IlI1111IlllllIIl1l.l11I1I11llI();
                                 this.I1I1lI111lII1("Не нашёл ресурсы в сундуках рядом", false);
                              } else {
                                 this.II1Il11l111II11IIl(
                                    AutoCraft.l1lll11l1l.II1Il11l111II11IIl(var19.pos(), var11, "для " + var9.recipe().name() + " ×" + var10)
                                 );
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public String l1l1ll1IlIIll1I1() {
      return this.statusText == null ? "" : this.statusText;
   }

   @EventTarget
   public void onRender2D(Render2DEvent var1) {
      if (this.highlight.isEnabled() && GC.player != null && var1.l1llII1IIlIlIIlI1() != null) {
         l11Il1IlIl1l.II1Il11l111II11IIl(
            var1.l1llII1IIlIlIIlI1(),
            this.Il1IlI1111IlllllIIl1l,
            this.ll1I11lI11IlIl1I1l1III1l11 == null ? null : this.ll1I11lI11IlIl1I1l1III1l11.llll1l11IIIIl1l
         );
      }

      this.lIIl11l111lIIl1ll(var1);
   }

   private int II1Il11l111II11IIl(ScreenHandler var1, int var2, lI11ll1II111 var3, int var4) {
      int var5 = -1;
      int var6 = -1;
      int var7 = -1;
      int var8 = Integer.MAX_VALUE;

      for (int var9 = 0; var9 < var2; var9++) {
         ItemStack var10 = var1.getSlot(var9).getStack();
         if (!var10.isEmpty() && var3.matches(var10)) {
            int var11 = var10.getCount();
            if (var11 == var4) {
               return var9;
            }

            if (var11 < var4 && var11 > var6) {
               var6 = var11;
               var5 = var9;
            }

            if (var11 > var4 && var11 < var8) {
               var8 = var11;
               var7 = var9;
            }
         }
      }

      return var5 != -1 ? var5 : var7;
   }

   private String lI1lIIIll1ll1IlI1I1I() {
      if (this.ll1I11lI11IlIl1I1l1III1l11 == null) {
         return "блок";
      } else {
         return this.ll1I11lI11IlIl1I1l1III1l11.l111l1lI1Il11II111l1lII111 == AutoCraft.IllI1l1l1.II1ll1lI11II1l11Il1Il1I1I11l11 ? "верстак" : "сундук";
      }
   }

   @EventTarget
   public void onRender3D(Render3DEvent var1) {
      if (this.highlight.isEnabled() && GC.player != null) {
         l11Il1IlIl1l.II1Il11l111II11IIl(
            this.Il1IlI1111IlllllIIl1l, this.ll1I11lI11IlIl1I1l1III1l11 == null ? null : this.ll1I11lI11IlIl1I1l1III1l11.llll1l11IIIIl1l
         );
      }
   }

   private void II1Il11l111II11IIl(AutoCraft.l1lll11l1l var1) {
      this.ll1I11lI11IlIl1I1l1III1l11 = var1;
      this.IIlIIlI1lI1111 = AutoCraft.l1I1IlllIlI.IlI1lI111lIlllI1l1Il11Illl;
      this.lII1lI1l1IlI11lI1Il = 40;
      ll11Il11Il1lIlII1IlIIlIl.log("task: " + var1);
      this.statusText = this.l1I1IlllIlI(var1);
      this.Illl1l1l11lllIll111Il();
   }

   public int I1IlI1ll1I() {
      return this.IlI1ll1l11IlllI111lIlIll111llI;
   }

   private void II1Il11l111II11IIl(CraftingScreenHandler var1, AutoCraft.l1lll11l1l var2, String var3) {
      l1IlIII1I1l11l1l11 var4 = var2.IllII11I1l1lIIll11ll1II1I1.recipe();
      if (!var4.key().equals(this.lIlI1l11lI1IlIl1lIlIIII)) {
         this.lIlI1l11lI1IlIl1lIlIIII = var4.key();
         this.II111l11I1I = 0;
      }

      this.II111l11I1I++;
      ll11Il11Il1lIlII1IlIIlIl.log(
         "craft: отказ ("
            + var3
            + ") по "
            + var4.name()
            + ", попытка "
            + this.II111l11I1I
            + "/3 | "
            + this.l1I1IlllIlI(var1)
            + " | инвентарь "
            + this.l11IllIlIllI()
      );
      var2.lIIlII1I1I11ll11lI = false;
      if (this.II111l11I1I >= 3) {
         this.I1I1lI111lII1("Сервер не даёт скрафтить " + var4.name() + " — рецепт закрыт или ресурсы не те", false);
      } else {
         this.Il11l1l11I1l11IIIlIlIl111();
      }
   }

   private boolean II1Il11l111II11IIl(ll1lIlI11I1l11lll1ll var1) {
      LinkedHashMap var2 = new LinkedHashMap();

      for (ll1lIlI11I1l11lll1ll.II1Il11l111II11IIl var4 : var1.lII1I1ll1IIl()) {
         for (lI11ll1II111 var6 : var4.recipe().IIl1Il1llI11l11I()) {
            var2.merge(var6, var6.count() * var4.I1IIIl1lllIIIl1l111lIIl1(), Integer::sum);
         }
      }

      LinkedHashMap var12 = new LinkedHashMap();

      for (int var13 = 0; var13 < 36; var13++) {
         ItemStack var15 = GC.player.getInventory().getStack(var13);
         l1III1lI11IlIl11lI1.II1Il11l111II11IIl var17 = this.IIIII1111111I11l1l1I1l1I1lI1l(var13);
         if (var17 != null) {
            boolean var7 = false;
            int var8 = 0;

            for (Entry var10 : var2.entrySet()) {
               if (((lI11ll1II111)var10.getKey()).l1I1IlllIlI(var17)) {
                  var7 = true;
                  int var11 = Math.min((Integer)var10.getValue(), var15.getCount() - var8);
                  if (var11 > 0) {
                     var10.setValue((Integer)var10.getValue() - var11);
                     var8 += var11;
                  }
               }
            }

            if (!var7) {
               for (ll1lIlI11I1l11lll1ll.II1Il11l111II11IIl var24 : var1.lII1I1ll1IIl()) {
                  var7 |= var24.recipe().IllIl11l111Il11IlI1Il(var15) && var24.recipe() != var1.l1lIlII1l1I11ll11III1I11lI();
               }
            }

            if (var7 && var8 == 0) {
               ItemStack var22 = var15.copyWithCount(1);
               AutoCraft.II1Il11l111II11IIl var10000 = var12.computeIfAbsent(
                  var17.key(), var1x -> new AutoCraft.II1Il11l111II11IIl(var22, var1xx -> ItemStack.areItemsAndComponentsEqual(var1xx, var22), 0)
               );
               var10000.remaining = var10000.remaining + var15.getCount();
            }
         }
      }

      for (AutoCraft.II1Il11l111II11IIl var16 : var12.values()) {
         I1llIIl1l11lIIl1IlIIl1 var18 = this.II1Il11l111II11IIl(var16.ll1l11l1IIl, false);
         if (var18 != null) {
            ArrayList var19 = new ArrayList();

            for (AutoCraft.II1Il11l111II11IIl var23 : var12.values()) {
               if (var18.I11l1IlI11l1llIll1llIl1IlI().lII1llllIIIl111IllIlI(var23.ll1l11l1IIl) > 0) {
                  var19.add(var23);
               }
            }

            this.II1Il11l111II11IIl(AutoCraft.l1lll11l1l.II1Il11l111II11IIl(var18.pos(), var19, "лишнее из инвентаря"));
            return true;
         }
      }

      return false;
   }

   private static String IIl1IlII1III1IIl1IIl(Packet<?> var0) {
      if (var0 instanceof OpenScreenS2CPacket var11) {
         return "OpenScreen sync="
            + var11.getSyncId()
            + " type="
            + Registries.SCREEN_HANDLER.getId(var11.getScreenHandlerType())
            + " title='"
            + ll11Il11Il1lIlII1IlIIlIl.trim(var11.getName().getString())
            + "'";
      } else if (var0 instanceof CloseScreenS2CPacket var10) {
         return "CloseScreen sync=" + var10.getSyncId();
      } else if (var0 instanceof CraftFailedResponseS2CPacket var9) {
         return "CraftFailedResponse sync=" + var9.syncId() + " display=" + var9.recipeDisplay().getClass().getSimpleName();
      } else if (var0 instanceof InventoryS2CPacket var8) {
         int var2 = 0;

         for (ItemStack var4 : var8.contents()) {
            if (!var4.isEmpty()) {
               var2++;
            }
         }

         return "Inventory sync="
            + var8.syncId()
            + " rev="
            + var8.revision()
            + " slots="
            + var8.contents().size()
            + " filled="
            + var2
            + " cursor="
            + ll11Il11Il1lIlII1IlIIlIl.KeyEvent(var8.cursorStack());
      } else if (var0 instanceof ScreenHandlerSlotUpdateS2CPacket var7) {
         return "SlotUpdate sync="
            + var7.getSyncId()
            + " rev="
            + var7.getRevision()
            + " slot="
            + var7.getSlot()
            + " stack="
            + ll11Il11Il1lIlII1IlIIlIl.KeyEvent(var7.getStack());
      } else if (var0 instanceof SetCursorItemS2CPacket var6) {
         return "SetCursor " + ll11Il11Il1lIlII1IlIIlIl.KeyEvent(var6.contents());
      } else if (var0 instanceof SetPlayerInventoryS2CPacket var5) {
         return "SetPlayerInventory slot=" + var5.slot() + " stack=" + ll11Il11Il1lIlII1IlIIlIl.KeyEvent(var5.contents());
      } else {
         return var0 instanceof GameMessageS2CPacket var1
            ? "Chat" + (var1.overlay() ? "(actionbar)" : "") + " '" + ll11Il11Il1lIlII1IlIIlIl.trim(var1.content().getString()) + "'"
            : null;
      }
   }

   private String l1I1IlllIlI(ScreenHandler var1, int var2) {
      return var2 >= 0 && var2 < var1.slots.size() ? ll11Il11Il1lIlII1IlIIlIl.KeyEvent(var1.getSlot(var2).getStack()) : "вне окна";
   }

   private String l1I1IlllIlI(AutoCraft.l1lll11l1l var1) {
      return switch (var1.l111l1lI1Il11II111l1lII111) {
         case IIIl1lI1l1lIlII1II1I11l1 -> "Читаю сундук " + CloudManager(var1.llll1l11IIIIl1l);
         case IlIII1l1lIl -> "Беру ресурсы " + var1.lIl1l1lIlI1IlIII1II1II1I;
         case lIl1llIllI -> var1.lIl1l1lIlI1IlIII1II1II1I.startsWith("готовое") ? "Складываю готовое" : "Убираю лишнее в сундук";
         case II1ll1lI11II1l11Il1Il1I1I11l11 -> "Крафчу " + var1.lIl1l1lIlI1IlIII1II1II1I;
      };
   }

   private AutoCraft() {
      for (Setting var4 : new Setting[]{
         this.autoTake, this.autoStore, this.batch, this.craftComponents, this.highlight
      }) {
         var4.setVisible(() -> false);
      }
   }

   private void II1Il11l111II11IIl(CraftingScreenHandler var1) {
      for (int var2 = 1; var2 <= 9; var2++) {
         ItemStack var3 = var1.getSlot(var2).getStack();
         if (!var3.isEmpty()
            && this.lllIlIIIII1l(var3) > 0
            && this.ll1I11lI11IlIl1I1l1III1l11 != null
            && this.ll1I11lI11IlIl1I1l1III1l11.IIIIIl11IIIlI11I1 < 96) {
            this.II1Il11l111II11IIl(var1, var2, SlotActionType.QUICK_MOVE, "вернуть из сетки");
            this.ll1I11lI11IlIl1I1l1III1l11.IIIIIl11IIIlI11I1++;
            this.l11l1l1III1I1l.reset();
            return;
         }
      }

      this.Il11l1l11I1l11IIIlIlIl111();
   }

   public int IIIlIIIlIl11() {
      return this.II1l1IlI11l1llI1Il1lIII;
   }

   private static String lIIIlI1III1(Packet<?> var0) {
      if (var0 instanceof ClickSlotC2SPacket var5) {
         return "ClickSlot sync="
            + var5.syncId()
            + " rev="
            + var5.revision()
            + " slot="
            + var5.slot()
            + " button="
            + var5.button()
            + " action="
            + var5.actionType()
            + " changed="
            + var5.modifiedStacks().size();
      } else if (var0 instanceof CraftRequestC2SPacket var4) {
         return "CraftRequest sync=" + var4.syncId() + " recipe=" + var4.recipeId().index() + " craftAll=" + var4.craftAll();
      } else if (var0 instanceof PlayerInteractBlockC2SPacket var3) {
         BlockHitResult var2 = var3.getBlockHitResult();
         return "InteractBlock pos="
            + CloudManager(var2.getBlockPos())
            + " side="
            + var2.getSide()
            + " hand="
            + var3.getHand()
            + " seq="
            + var3.getSequence();
      } else {
         return var0 instanceof CloseHandledScreenC2SPacket var1 ? "CloseHandledScreen sync=" + var1.getSyncId() : null;
      }
   }

   private llll1lI1lIll1Il11IIII11I1l CosmeticsLoader(boolean var1) {
      llll1lI1lIll1Il11IIII11I1l var2 = new llll1lI1lIll1Il11IIII11I1l();
      if (GC.player == null) {
         return var2;
      }

      for (int var3 = 0; var3 < 36; var3++) {
         l1III1lI11IlIl11lI1.II1Il11l111II11IIl var4 = this.IIIII1111111I11l1l1I1l1I1lI1l(var3);
         if (var4 != null) {
            ItemStack var5 = GC.player.getInventory().getStack(var3);
            var2.II1Il11l111II11IIl(var5, var4, var5.getCount());
         }
      }

      if (var1) {
         for (I1llIIl1l11lIIl1IlIIl1 var7 : this.Il1IlI1111IlllllIIl1l.llIIII1llIIIlll1()) {
            if (var7.ll11l1ll1() == I1lIIIl1l11II1l1l11lIIIIl11ll.III11II1I1IlIl
               && this.Il1IlI1111IlllllIIl1l.IllI1l1l1(var7)
               && var7.I11l1IlI11l1llIll1llIl1IlI().lI11IIIl111lI1IIII1lIIII()) {
               var7.I11l1IlI11l1llIll1llIl1IlI().l1I1IlllIlI(var2);
            }
         }
      }

      return var2;
   }

   public void lIlIlI1l1IIl(int var1) {
      this.IlI1ll1l11IlllI111lIlIll111llI = Math.max(0, var1);
   }

   private static String CloudManager(BlockPos var0) {
      return var0 == null ? "?" : var0.getX() + " " + var0.getY() + " " + var0.getZ();
   }

   public String l1l111l111llllll1ll1l1111ll1() {
      return this.lI1II1I11IlIIllIIl1III1l1ll1;
   }

   public BooleanSetting l1l1IlII1Il1l1Il11lIllIlII11I() {
      return this.autoStore;
   }

   private I1llIIl1l11lIIl1IlIIl1 II1Il11l111II11IIl(ItemStack var1, boolean var2) {
      if (var2) {
         I1llIIl1l11lIIl1IlIIl1 var3 = this.II1Il11l111II11IIl(var1, I1lIIIl1l11II1l1l11lIIIIl11ll.IIlllIIl1lIlI);
         if (var3 != null) {
            return var3;
         }
      }

      return this.II1Il11l111II11IIl(var1, I1lIIIl1l11II1l1l11lIIIIl11ll.III11II1I1IlIl);
   }

   private void II1Il11l111II11IIl(CraftingScreenHandler var1, AutoCraft.l1lll11l1l var2) {
      l1IlIII1I1l11l1l11 var3 = var2.IllII11I1l1lIIll11ll1II1I1.recipe();
      if (var2.lll1llI1I1Ill11II1Il < 0) {
         var2.lll1llI1I1Ill11II1Il = this.l1I1IlllIlI(var3);
         ll11Il11Il1lIlII1IlIIlIl.log(
            "craft: верстак открыт, нужно " + var2.lI1lIIlll11I + " × " + var3.name() + " | " + this.l1I1IlllIlI(var1) + " | инвентарь " + this.l11IllIlIllI()
         );
      }

      int var4 = Math.max(0, this.l1I1IlllIlI(var3) - var2.lll1llI1I1Ill11II1Il);
      int var5 = var4 / var3.lIl11Ill1111111l1llII11lllI();
      this.statusText = "Крафчу " + var3.name() + " " + Math.min(var5, var2.lI1lIIlll11I) + "/" + var2.lI1lIIlll11I;
      if (this.l11l1l1III1I1l.IIIIlIllI1111I1lIl(85L)) {
         if (!var1.getCursorStack().isEmpty()) {
            this.lIIl11l111lIIl1ll(var1);
            this.l11l1l1III1I1l.reset();
         } else if (var5 >= var2.lI1lIIlll11I) {
            this.II1Il11l111II11IIl(var1);
         } else {
            ItemStack var6 = var1.getSlot(0).getStack();
            if (!var6.isEmpty()) {
               if (this.lllIlIIIII1l(var6) <= 0) {
                  ll11Il11Il1lIlII1IlIIlIl.log("craft: результат " + ll11Il11Il1lIlII1IlIIlIl.KeyEvent(var6) + " некуда забрать — инвентарь полон");
                  this.II1Il11l111II11IIl(var1);
               } else {
                  this.II1Il11l111II11IIl(var1, 0, SlotActionType.QUICK_MOVE, "забрать результат");
                  var2.lIIlII1I1I11ll11lI = false;
                  var2.IIIIIl11IIIlI11I1++;
                  this.l11l1l1III1I1l.reset();
               }
            } else if (var2.lIIlII1I1I11ll11lI) {
               if (this.IIlI111Il11I == var1.syncId) {
                  this.IIlI111Il11I = -1;
                  this.II1Il11l111II11IIl(var1, var2, "сервер ответил CraftFailedResponse");
               } else {
                  if (--var2.lIIl111I111lIIlIIIIll <= 0) {
                     this.II1Il11l111II11IIl(var1, var2, "сервер не ответил за 10 тиков");
                  }
               }
            } else if (var2.IIIIIl11IIIlI11I1 >= 96) {
               ll11Il11Il1lIlII1IlIIlIl.log("craft: слишком много действий, бросаю " + var2);
               this.II1Il11l111II11IIl(var1);
            } else {
               for (lI11ll1II111 var8 : var3.IIl1Il1llI11l11I()) {
                  if (this.II1Il11l111II11IIl(var8) < var8.count()) {
                     ll11Il11Il1lIlII1IlIIlIl.log("craft: в инвентаре кончился " + var8.label() + " — возвращаюсь к плану");
                     this.II1Il11l111II11IIl(var1);
                     return;
                  }
               }

               if (GC.getNetworkHandler() == null) {
                  this.I1I1lI111lII1("Нет соединения с сервером", false);
               } else {
                  boolean var9 = this.II1Il11l111II11IIl(var3, var2.lI1lIIlll11I - var5, var2.llI11Ill1l11);
                  this.IIlI111Il11I = -1;
                  ll11Il11Il1lIlII1IlIIlIl.log(
                     "craft: запрашиваю рецепт "
                        + var3.lIllI1I1I1l().id().index()
                        + " ("
                        + var3.name()
                        + ") craftAll="
                        + var9
                        + " осталось "
                        + (var2.lI1lIIlll11I - var5)
                        + " | инвентарь "
                        + this.l11IllIlIllI()
                  );
                  GC.getNetworkHandler().sendPacket(new CraftRequestC2SPacket(var1.syncId, var3.lIllI1I1I1l().id(), var9));
                  var2.lIIlII1I1I11ll11lI = true;
                  var2.lIIl111I111lIIlIIIIll = 10;
                  var2.IIIIIl11IIIlI11I1++;
                  this.l11l1l1III1I1l.reset();
               }
            }
         }
      }
   }

   @Override
   public void load(JsonObject var1) {
      super.load(var1);
      if (var1 != null && var1.has("AutoCraftData") && var1.get("AutoCraftData").isJsonObject()) {
         JsonObject var2 = var1.getAsJsonObject("AutoCraftData");
         if (var2.has("selectedRecipe")) {
            this.lI1II1I11IlIIllIIl1III1l1ll1 = var2.get("selectedRecipe").getAsString();
         }

         if (var2.has("amount")) {
            this.IlI1ll1l11IlllI111lIlIll111llI = Math.max(0, var2.get("amount").getAsInt());
         }
      }
   }

   private ItemStack I1lIIII1III1lIlIl1l(Predicate<ItemStack> var1) {
      for (int var2 = 0; var2 < 36; var2++) {
         ItemStack var3 = GC.player.getInventory().getStack(var2);
         if (!var3.isEmpty() && var1.test(var3)) {
            return var3.copyWithCount(1);
         }
      }

      return ItemStack.EMPTY;
   }

   public ll1lIlI11I1l11lll1ll l1I1IlllIlI(l1IlIII1I1l11l1l11 var1, llll1lI1lIll1Il11IIII11I1l var2, int var3) {
      this.l1I11lIl111l11I.IlII1lII1lIIIll(this.craftComponents.isEnabled());
      int var4 = this.l1I11lIl111l11I.IllI1l1l1(var1, var2, var3);
      return this.l1I11lIl111l11I.II1Il11l111II11IIl(var1, Math.max(1, var4), var2);
   }

   private int II1Il11l111II11IIl(l1IlIII1I1l11l1l11 var1, int var2) {
      int var3 = this.II111l11IlIlII111Il();
      if (this.l1I1IlllIlI(var1, 1) > var3) {
         return 0;
      }

      int var4 = 1;
      int var5 = var2;

      while (var4 < var5) {
         int var6 = var4 + (var5 - var4 + 1) / 2;
         if (this.l1I1IlllIlI(var1, var6) <= var3) {
            var4 = var6;
         } else {
            var5 = var6 - 1;
         }
      }

      return var4;
   }

   private void l1I1IlllIlI(ScreenHandler var1, int var2, AutoCraft.l1lll11l1l var3) {
      this.statusText = this.l1I1IlllIlI(var3);
      if (this.l11l1l1III1I1l.IIIIlIllI1111I1lIl(85L)) {
         if (!var1.getCursorStack().isEmpty()) {
            this.lIIl11l111lIIl1ll(var1);
            this.l11l1l1III1I1l.reset();
         } else {
            for (int var4 = var2; var4 < var1.slots.size(); var4++) {
               ItemStack var5 = var1.getSlot(var4).getStack();
               if (!var5.isEmpty()) {
                  for (AutoCraft.II1Il11l111II11IIl var7 : var3.lI1IIlIlll1) {
                     if (var7.remaining > 0 && var7.IlI1l1IlI.test(var5) && (var7.remaining == Integer.MAX_VALUE || var5.getCount() <= var7.remaining)) {
                        if (this.II1Il11l111II11IIl(var1, var2, var5) > 0) {
                           int var8 = var5.getCount();
                           this.II1Il11l111II11IIl(var1, var4, SlotActionType.QUICK_MOVE, "положить " + ll11Il11Il1lIlII1IlIIlIl.KeyEvent(var5));
                           if (var7.remaining != Integer.MAX_VALUE) {
                              var7.remaining -= var8;
                           }

                           var3.IIIIIl11IIIlI11I1++;
                           this.l11l1l1III1I1l.reset();
                           return;
                        }

                        ll11Il11Il1lIlII1IlIIlIl.ConfigManager(
                           "store",
                           "в " + CloudManager(var3.llll1l11IIIIl1l) + " нет места под " + ll11Il11Il1lIlII1IlIIlIl.KeyEvent(var5)
                        );
                     }
                  }
               }
            }

            this.Il11l1l11I1l11IIIlIlIl111();
         }
      }
   }

   private int IllI1l1l1(l1IlIII1I1l11l1l11 var1) {
      int var2 = 0;

      for (int var3 = 0; var3 < 36; var3++) {
         l1III1lI11IlIl11lI1.II1Il11l111II11IIl var4 = this.IIIII1111111I11l1l1I1l1I1lI1l(var3);
         if (var4 != null && var1.I1lIllII1lllI1l1II11I11().II1Il11l111II11IIl(var4)) {
            var2++;
         }
      }

      return var2;
   }

   @EventTarget
   public void onClientTick(ClientTickEvent var1) {
      ll11Il11Il1lIlII1IlIIlIl.tick();

      try {
         this.lI11IlIIllI111I1lllIlIl1l111();
      } catch (RuntimeException var6) {
         ll11Il11Il1lIlII1IlIIlIl.IllI1l1l1("tick, phase=" + this.IIlIIlI1lI1111 + " task=" + this.ll1I11lI11IlIl1I1l1III1l11, var6);
         throw var6;
      } finally {
         this.lI11l11Il1Il1II();
      }
   }

   private void I1I1lI111lII1(String var1, boolean var2) {
      ll11Il11Il1lIlII1IlIIlIl.log("stop: " + var1 + " | инвентарь " + this.l11IllIlIllI());
      this.Il11l1l11I1l11IIIlIlIl111();
      this.statusText = var1;
      org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().CaptchaLogger().II1Il11l111II11IIl(var2 ? "S" : "!", Text.literal(var1));
      if (this.isEnabledRaw()) {
         this.setToggled(false);
      }
   }

   private void lI11l11Il1Il1II() {
      if (GC.player != null) {
         ll11Il11Il1lIlII1IlIIlIl.ConfigManager("phase", this.IIlIIlI1lI1111 + " task=" + this.ll1I11lI11IlIl1I1l1III1l11);
         ll11Il11Il1lIlII1IlIIlIl.ConfigManager("status", this.statusText);
         ScreenHandler var1 = GC.player.currentScreenHandler;
         ll11Il11Il1lIlII1IlIIlIl.ConfigManager(
            "screen",
            (var1 == null ? "null" : var1.getClass().getSimpleName() + " sync=" + var1.syncId + " slots=" + var1.slots.size())
               + " gui="
               + (GC.currentScreen == null ? "null" : GC.currentScreen.getClass().getSimpleName())
         );
         if (var1 != null) {
            ll11Il11Il1lIlII1IlIIlIl.ConfigManager("cursor", ll11Il11Il1lIlII1IlIIlIl.KeyEvent(var1.getCursorStack()));
         }

         if (var1 instanceof CraftingScreenHandler var2) {
            ll11Il11Il1lIlII1IlIIlIl.ConfigManager("grid", this.l1I1IlllIlI(var2));
         }

         ll11Il11Il1lIlII1IlIIlIl.ConfigManager("inventory", this.l11IllIlIllI());
         StringBuilder var5 = new StringBuilder();

         for (I1llIIl1l11lIIl1IlIIl1 var4 : this.Il1IlI1111IlllllIIl1l.llIIII1llIIIlll1()) {
            var5.append(CloudManager(var4.pos()))
               .append('=')
               .append(var4.ll11l1ll1())
               .append(var4.lI1IlI1I111() ? "" : "(нет доступа)")
               .append(var4.I11l1IlI11l1llIll1llIl1IlI().lI11IIIl111lI1IIII1lIIII() ? "" : "(?)")
               .append("; ");
         }

         ll1I1Il1111lIIIl.II1Il11l111II11IIl var6 = this.Il1IlI1111IlllllIIl1l.lIII11ll();
         ll11Il11Il1lIlII1IlIIlIl.ConfigManager(
            "around", "верстак=" + (var6 == null ? "нет" : CloudManager(var6.pos())) + " хранилища: " + var5
         );
      }
   }

   private void llI111I1lI1llllIIIllll1Il1() {
      if (GC.player != null) {
         for (I1llIIl1l11lIIl1IlIIl1 var2 : this.Il1IlI1111IlllllIIl1l.llIIII1llIIIlll1()) {
            ll11Il11Il1lIlII1IlIIlIl.log(
               "scan:   "
                  + CloudManager(var2.pos())
                  + (var2.IIIlll1lIl1l1I1II1l1l1Il1I() == null ? "" : " +" + CloudManager(var2.IIIlll1lIl1l1I1II1l1l1Il1I()))
                  + " "
                  + var2.ll11l1ll1()
                  + (var2.lI1IlI1I111() ? " доступен" : " НЕТ ДОСТУПА")
                  + " "
                  + var2.I11l1IlI11l1llIll1llIl1IlI().ll1l1II1II1Il()
            );
         }

         for (ll1I1Il1111lIIIl.II1Il11l111II11IIl var4 : this.Il1IlI1111IlllllIIl1l.III1lII1lIllI1IlIIlIIIIIll()) {
            ll11Il11Il1lIlII1IlIIlIl.log("scan:   верстак " + CloudManager(var4.pos()) + (var4.lI1IlI1I111() ? " доступен" : " НЕТ ДОСТУПА"));
         }
      }
   }

   public ll1I1Il1111lIIIl l1IIl1I1IIII1I1lllII1() {
      if (GC.player != null) {
         this.Il1IlI1111IlllllIIl1l.II1Il11l111II11IIl(false);
      }

      return this.Il1IlI1111IlllllIIl1l;
   }

   private void II1Il11l111II11IIl(ScreenHandler var1, int var2, AutoCraft.l1lll11l1l var3) {
      this.statusText = "Беру ресурсы " + var3.lIl1l1lIlI1IlIII1II1II1I;
      if (this.l11l1l1III1I1l.IIIIlIllI1111I1lIl(85L)) {
         if (!var1.getCursorStack().isEmpty()) {
            this.lIIl11l111lIIl1ll(var1);
            this.l11l1l1III1I1l.reset();
         } else {
            for (Entry var5 : var3.IlI1l1Ill1IIIlIIl.entrySet()) {
               lI11ll1II111 var6 = (lI11ll1II111)var5.getKey();
               int var7 = (Integer)var5.getValue() - this.II1Il11l111II11IIl(var6);
               if (var7 > 0) {
                  int var8 = this.II1Il11l111II11IIl(var1, var2, var6, var7);
                  if (var8 != -1) {
                     if (this.lllIlIIIII1l(var1.getSlot(var8).getStack()) > 0) {
                        this.II1Il11l111II11IIl(var1, var8, SlotActionType.QUICK_MOVE, "взять " + var6.label() + " (не хватает " + var7 + ")");
                        var3.IIIIIl11IIIlI11I1++;
                        this.l11l1l1III1I1l.reset();
                        return;
                     }

                     ll11Il11Il1lIlII1IlIIlIl.ConfigManager("fetch", "некуда взять " + var6.label() + " — инвентарь полон");
                  }
               }
            }

            this.Il11l1l11I1l11IIIlIlIl111();
         }
      }
   }

   public List<l1IlIII1I1l11l1l11> I111l11lIl1llIIl1IlI1I1lII1() {
      if (GC.player != null && this.Il1ll11IIlI1I1lI1lIIIlllI1ll.IIIl1lIl1I1111llIlI1IIlIlI(false) && this.isEnabled()) {
         this.ll111l11IIlI1l11lI1lIl11III111();
      }

      return this.Il1ll11IIlI1I1lI1lIIIlllI1ll.all();
   }

   private int II1Il11l111II11IIl(l1IlIII1I1l11l1l11 var1, llll1lI1lIll1Il11IIII11I1l var2, int var3) {
      int var4 = this.batch.isEnabled() ? Math.min(var3, 2304) : 1;
      int var5 = this.l1I11lIl111l11I.IllI1l1l1(var1, var2, var4);
      if (var5 <= 1) {
         return var5;
      }

      int var6 = 1;
      int var7 = var5;

      while (var6 < var7) {
         int var8 = var6 + (var7 - var6 + 1) / 2;
         if (this.l1I1IlllIlI(var1, var8) <= this.II111l11IlIlII111Il()) {
            var6 = var8;
         } else {
            var7 = var8 - 1;
         }
      }

      return var6;
   }

   public int ll11llIIl1II1lI1Il1I() {
      return this.Il1ll11IIlI1I1lI1lIIIlllI1ll.version();
   }

   private void lIIl11l111lIIl1ll(ScreenHandler var1) {
      if (!var1.getCursorStack().isEmpty()) {
         for (Slot var3 : var1.slots) {
            if (var3.inventory instanceof PlayerInventory && var3.getIndex() < 36 && var3.getStack().isEmpty()) {
               this.II1Il11l111II11IIl(var1, var3.id, SlotActionType.PICKUP, "убрать курсор");
               return;
            }
         }

         this.II1Il11l111II11IIl(var1, -999, SlotActionType.PICKUP, "убрать курсор: инвентарь полон, выбрасываю");
      }
   }

   public BooleanSetting IIlIlllII1II1lllII111l1lIll() {
      return this.craftComponents;
   }

   private String II1Il11l111II11IIl(llll1lI1lIll1Il11IIII11I1l var1) {
      TreeMap var2 = new TreeMap();

      for (llll1lI1lIll1Il11IIII11I1l.II1Il11l111II11IIl var4 : var1.lIllllllIIl1IIIIIll1lIl1l()) {
         if (var4.count() > 0) {
            String var5 = l1III1lI11IlIl11lI1.EventSetScreen(var4.lIIII1I1ll11lllII11ll1l11l());
            var2.merge(var4.IlIIl11II11l1().IllIIl111lllIIIll1IIl11I1I1() + (var5.isEmpty() ? "" : " '" + var5 + "'"), var4.count(), Integer::sum);
         }
      }

      return var2.toString();
   }

   private void llI111I1lI1llllIIIllll1Il1(ScreenHandler var1, int var2, SlotActionType var3, String var4) {
   }

   public BooleanSetting l1IIIl111IlIlI1II1II() {
      return this.autoTake;
   }

   private I1llIIl1l11lIIl1IlIIl1 l1IIl11lI(Map<lI11ll1II111, Integer> var1) {
      I1llIIl1l11lIIl1IlIIl1 var2 = null;
      int var3 = 0;

      for (I1llIIl1l11lIIl1IlIIl1 var5 : this.Il1IlI1111IlllllIIl1l.llIIII1llIIIlll1()) {
         if (var5.ll11l1ll1() == I1lIIIl1l11II1l1l11lIIIIl11ll.III11II1I1IlIl
            && this.Il1IlI1111IlllllIIl1l.IllI1l1l1(var5)
            && var5.I11l1IlI11l1llIll1llIl1IlI().lI11IIIl111lI1IIII1lIIII()) {
            int var6 = 0;

            for (Entry var8 : var1.entrySet()) {
               int var9 = (Integer)var8.getValue() - this.II1Il11l111II11IIl((lI11ll1II111)var8.getKey());
               if (var9 > 0) {
                  var6 += Math.min(var9, var5.I11l1IlI11l1llIll1llIl1IlI().l1I1IlllIlI((lI11ll1II111)var8.getKey()));
               }
            }

            if (var6 > var3) {
               var2 = var5;
               var3 = var6;
            }
         }
      }

      return var2;
   }

   private int II1Il11l111II11IIl(ScreenHandler var1, int var2, ItemStack var3) {
      int var4 = 0;

      for (int var5 = 0; var5 < var2; var5++) {
         ItemStack var6 = var1.getSlot(var5).getStack();
         if (var6.isEmpty()) {
            var4 += var3.getMaxCount();
         } else if (ItemStack.areItemsAndComponentsEqual(var6, var3)) {
            var4 += Math.max(0, var6.getMaxCount() - var6.getCount());
         }
      }

      return var4;
   }

   private void lll11l1ll11I1I11I1III1l1l111() {
      if (__avt == 23070) {
         org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI().openTool(2);
      } else {
         throw new IllegalStateException();
      }
   }

   private void lI11IlIIllI111I1lllIlIl1l111() {
      if (GC.world != this.Il111IIIIllIII) {
         this.Il111IIIIllIII = GC.world;
         this.II11Il1lI1l11I1I();
         this.Il1IlI1111IlllllIIl1l.reset();
         this.Il1ll11IIlI1I1lI1lIIIlllI1ll.reset();
      }

      if (GC.player != null && GC.world != null && GC.interactionManager != null) {
         if (this.Il1ll11IIlI1I1lI1lIIIlllI1ll.IIIl1lIl1I1111llIlI1IIlIlI(false)) {
            this.ll111l11IIlI1l11lI1lIl11III111();
         }

         this.l1I11lIl111l11I.IlII1lII1lIIIll(this.craftComponents.isEnabled());
         this.Il1IlI1111IlllllIIl1l.II1Il11l111II11IIl(false);
         ScreenHandler var1 = GC.player.currentScreenHandler;
         boolean var2 = var1 != null && var1 != GC.player.playerScreenHandler;
         if (this.IIlIIlI1lI1111 == AutoCraft.l1I1IlllIlI.IlI11l1ll1II) {
            if (!var2) {
               if (--this.lII1lI1l1IlI11lI1Il <= 0) {
                  ll11Il11Il1lIlII1IlIIlIl.log("open: окно не открылось за 30 тиков, " + this.ll1I11lI11IlIl1I1l1III1l11);
                  if (this.ll1I11lI11IlIl1I1l1III1l11 != null) {
                     this.Il1IlI1111IlllllIIl1l.l11Il1Il1IIl(this.ll1I11lI11IlIl1I1l1III1l11.llll1l11IIIIl1l);
                  }

                  this.Il11l1l11I1l11IIIlIlIl111();
                  return;
               }

               this.statusText = "Открываю " + this.lI1lIIIll1ll1IlI1I1I() + "...";
               return;
            }

            this.IIlIIlI1lI1111 = AutoCraft.l1I1IlllIlI.lI1lIIllI1lI1;
            this.I11III1l = var1.syncId;
            this.IlII1I1II1II1lIIllI11 = 0;
            this.lI1l11II1IIIIIIII1 = null;
            ll11Il11Il1lIlII1IlIIlIl.log("open: окно " + var1.getClass().getSimpleName() + " sync=" + var1.syncId + " для " + this.ll1I11lI11IlIl1I1l1III1l11);
         }

         if (this.IIlIIlI1lI1111 == AutoCraft.l1I1IlllIlI.lI1lIIllI1lI1) {
            if (var2 && var1.syncId == this.I11III1l) {
               this.IlII1I1II1II1lIIllI11++;
               this.l1lll11l1l(var1);
            } else {
               ll11Il11Il1lIlII1IlIIlIl.log("screen: окно закрылось само (sync было " + this.I11III1l + "), " + this.ll1I11lI11IlIl1I1l1III1l11);
               this.Il11l1l11I1l11IIIlIlIl111();
            }
         } else if (var2) {
            this.statusText = "Закройте открытое окно — автокрафт ждёт";
            this.I1Il111Ill11();
         } else if (GC.currentScreen != null) {
            this.statusText = "Закройте меню — автокрафт ждёт";
            this.I1Il111Ill11();
         } else if (this.IIlIIlI1lI1111 == AutoCraft.l1I1IlllIlI.IlI1lI111lIlllI1l1Il11Illl) {
            this.Illl1l1l11lllIll111Il();
         } else {
            this.Il1ll1l1IIlIIlIl1IIII11l11I111();
         }
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static final class II1Il11l111II11IIl {
      final ItemStack ll1l11l1IIl;
      final Predicate<ItemStack> IlI1l1IlI;
      int remaining;
      private static final int __avt = 0;

      II1Il11l111II11IIl(ItemStack var1, Predicate<ItemStack> var2, int var3) {
         this.ll1l11l1IIl = var1;
         this.IlI1l1IlI = var2;
         this.remaining = var3;
      }

      private static int __aetherealVaultGate() {
         return 0;
      }
   }

   enum IllI1l1l1 {
      IIIl1lI1l1lIlII1II1I11l1,
      IlIII1l1lIl,
      lIl1llIllI,
      II1ll1lI11II1l11Il1Il1I1I11l11;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   enum l1I1IlllIlI {
      IlIIIIlllIIl1II11I1l111,
      IlI1lI111lIlllI1l1Il11Illl,
      IlI11l1ll1II,
      lI1lIIllI1lI1;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class l1lll11l1l {
      final AutoCraft.IllI1l1l1 l111l1lI1Il11II111l1lII111;
      final BlockPos llll1l11IIIIl1l;
      final String lIl1l1lIlI1IlIII1II1II1I;
      final Map<lI11ll1II111, Integer> IlI1l1Ill1IIIlIIl;
      final List<AutoCraft.II1Il11l111II11IIl> lI1IIlIlll1;
      final ll1lIlI11I1l11lll1ll.II1Il11l111II11IIl IllII11I1l1lIIll11ll1II1I1;
      final int lI1lIIlll11I;
      final boolean llI11Ill1l11;
      int IIIIIl11IIIlI11I1;
      int lll1llI1I1Ill11II1Il = -1;
      boolean lIIlII1I1I11ll11lI;
      int lIIl111I111lIIlIIIIll;
      private static final int __avt = 23070;

      static AutoCraft.l1lll11l1l I1lIl1lIIl1l111lllIlIIlIIlI1(BlockPos var0) {
         if (__avt == 23070) {
            return new AutoCraft.l1lll11l1l(AutoCraft.IllI1l1l1.IIIl1lI1l1lIlII1II1I11l1, var0, "узнать, что внутри", Map.of(), List.of(), null, 0, false);
         } else {
            throw new IllegalStateException();
         }
      }

      static AutoCraft.l1lll11l1l II1Il11l111II11IIl(BlockPos var0, ll1lIlI11I1l11lll1ll.II1Il11l111II11IIl var1, int var2, boolean var3) {
         return new AutoCraft.l1lll11l1l(
            AutoCraft.IllI1l1l1.II1ll1lI11II1l11Il1Il1I1I11l11, var0, var1.recipe().name() + " x" + var2, Map.of(), List.of(), var1, var2, var3
         );
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      static AutoCraft.l1lll11l1l II1Il11l111II11IIl(BlockPos var0, List<AutoCraft.II1Il11l111II11IIl> var1, String var2) {
         return new AutoCraft.l1lll11l1l(AutoCraft.IllI1l1l1.lIl1llIllI, var0, var2, Map.of(), var1, null, 0, false);
      }

      static void tIIItc(
         AutoCraft.IllI1l1l1 var0, BlockPos var1, String var2, Map var3, List var4, ll1lIlI11I1l11lll1ll.II1Il11l111II11IIl var5, int var6, boolean var7
      ) {
      }

      private l1lll11l1l(
         AutoCraft.IllI1l1l1 var1,
         BlockPos var2,
         String var3,
         Map<lI11ll1II111, Integer> var4,
         List<AutoCraft.II1Il11l111II11IIl> var5,
         ll1lIlI11I1l11lll1ll.II1Il11l111II11IIl var6,
         int var7,
         boolean var8
      ) {
         this.l111l1lI1Il11II111l1lII111 = var1;
         this.llll1l11IIIIl1l = var2;
         this.lIl1l1lIlI1IlIII1II1II1I = var3;
         this.IlI1l1Ill1IIIlIIl = var4;
         this.lI1IIlIlll1 = var5;
         this.IllII11I1l1lIIll11ll1II1I1 = var6;
         this.lI1lIIlll11I = var7;
         this.llI11Ill1l11 = var8;
      }

      static AutoCraft.l1lll11l1l II1Il11l111II11IIl(BlockPos var0, Map<lI11ll1II111, Integer> var1, String var2) {
         if (__avt == 23070) {
            return new AutoCraft.l1lll11l1l(AutoCraft.IllI1l1l1.IlIII1l1lIl, var0, var2, var1, List.of(), null, 0, false);
         } else {
            throw new IllegalStateException();
         }
      }

      @Override
      public String toString() {
         return this.l111l1lI1Il11II111l1lII111
            + " "
            + this.llll1l11IIIIl1l.getX()
            + " "
            + this.llll1l11IIIIl1l.getY()
            + " "
            + this.llll1l11IIIIl1l.getZ()
            + " ("
            + this.lIl1l1lIlI1IlIII1II1II1I
            + ")";
      }
   }
}
