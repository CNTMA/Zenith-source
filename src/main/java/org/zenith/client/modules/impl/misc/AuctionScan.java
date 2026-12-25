package org.zenith.client.modules.impl.misc;

import com.darkmagician6.eventapi.EventTarget;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.InventoryS2CPacket;
import net.minecraft.network.packet.s2c.play.ScreenHandlerSlotUpdateS2CPacket;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.IlI11lIIlIl1Il1I1lI;
import org.zenith.NumberSetting;
import org.zenith.Module;
import org.zenith.StringSetting;
import org.zenith.BooleanSetting;
import org.zenith.Render2DEvent;
import org.zenith.PlayerTickEvent;
import org.zenith.llI11Il1II1ll1I1IIIII11;
import org.zenith.PacketEvent;

@ModuleInfo(name = "AuctionScan", category = ModuleCategory.MISC, description = "module.auctionscan.description")
public class AuctionScan extends Module {
   public static final AuctionScan I11111lIl11l11II11I1 = new AuctionScan();
   private final BooleanSetting openSelf = new BooleanSetting("module.auctionScan.openSelf", true);
   private final StringSetting command = new StringSetting("module.auctionScan.command", "ah", "ah");
   private final BooleanSetting categories = new BooleanSetting("module.auctionScan.categories", true);
   private final NumberSetting pageLimit = new NumberSetting(
      "module.auctionScan.pageLimit", 60.0F, 5.0F, 300.0F, 5.0F, "module.auctionScan.pageLimit.desc", ""
   );
   private final NumberSetting delay = new NumberSetting(
      "module.auctionScan.delay", 60.0F, 20.0F, 1000.0F, 10.0F, "module.auctionScan.delay.desc", "ms"
   );
   private static final String[] l1IlII1l1llIlIlIlll1I = new String[]{"следующая", "next", "вперёд", "вперед", "▶", "»"};
   private static final String[] llI1l1l11lII1IlllIIII1II = new String[]{"категори", "categor"};
   private static final String[] lIl111Illll111I1lIIIllIIl111 = new String[]{"назад", "back", "◀", "«"};
   private final IlI11lIIlIl1Il1I1lI Il1l111IIl1lI = new IlI11lIIlIl1Il1I1lI();
   private final IlI11lIIlIl1Il1I1lI IlII1llIl1I1IlIlIl = new IlI11lIIlIl1Il1I1lI();
   private final Set<String> lIllI1l1IIII1llllI = new HashSet<>();
   private final Set<Integer> Ill1IIIll11l = new LinkedHashSet<>();
   private final Set<Integer> I1lI1l1l111l = new HashSet<>();
   private volatile boolean lll1IllIlIIIIII;
   private AuctionScan.II1Il11l111II11IIl I1I1lI1lIl1 = AuctionScan.II1Il11l111II11IIl.l1lI1llII1ll1;
   private int lll1IlI1Il11Illl1Il1llI;
   private int llI1llIII1l1II1lIlI11;
   private int lI1III1lll1lI111I1IIlI1 = -1;
   private static final int __avt = __aetherealVaultGate();

   private void II1Il11l111II11IIl(ScreenHandler var1, int var2) {
      GC.interactionManager.clickSlot(var1.syncId, var2, 0, SlotActionType.PICKUP, GC.player);
      this.Il1l111IIl1lI.reset();
      this.IlII1llIl1I1IlIlIl.reset();
   }

   private boolean l1I1IlllIlI(ScreenHandler var1) {
      return var1 != null && var1.syncId != 0 && var1.slots.size() > 36;
   }

   private void IIl1l1IlII11lI1() {
      String var1 = this.command.getValue().trim();
      if (var1.isEmpty()) {
         var1 = "ah";
      }

      GC.getNetworkHandler().sendChatCommand(var1);
      this.I1I1lI1lIl1 = AuctionScan.II1Il11l111II11IIl.IllI1l1l11Il111I1ll1Il11l;
      this.Il1l111IIl1lI.reset();
      this.IlII1llIl1I1IlIlIl.reset();
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (var1.Ill1ll1I11l1lllIIl()
         && this.I1I1lI1lIl1 != AuctionScan.II1Il11l111II11IIl.l1lI1llII1ll1
         && this.I1I1lI1lIl1 != AuctionScan.II1Il11l111II11IIl.Ill1I1II11I1) {
         Packet var2 = var1.lII11l1II11lllI111I1l1I1l1();
         if (var2 instanceof InventoryS2CPacket || var2 instanceof ScreenHandlerSlotUpdateS2CPacket) {
            this.lll1IllIlIIIIII = true;
         }
      }
   }

   private AuctionScan() {
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         super.onDisable();
         this.I1I1lI1lIl1 = AuctionScan.II1Il11l111II11IIl.l1lI1llII1ll1;
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         super.onEnable();
         this.lIllI1l1IIII1llllI.clear();
         this.Ill1IIIll11l.clear();
         this.I1lI1l1l111l.clear();
         this.lll1IlI1Il11Illl1Il1llI = 0;
         this.lI1III1lll1lI111I1IIlI1 = -1;
         this.llI1llIII1l1II1lIlI11 = llI11Il1II1ll1I1IIIII11.size();
         this.Il1l111IIl1lI.reset();
         this.IlII1llIl1I1IlIlIl.reset();
         this.lll1IllIlIIIIII = true;
         this.I1I1lI1lIl1 = this.openSelf.isEnabled()
            ? AuctionScan.II1Il11l111II11IIl.llll1l1lI1I11111IIl1lI11Il1lI
            : AuctionScan.II1Il11l111II11IIl.IllI1l1l11Il111I1ll1Il11l;
      } else {
         throw new IllegalStateException();
      }
   }

   private void l1IIIlIl11lII11111lIll1() {
      ScreenHandler var1 = GC.player.currentScreenHandler;
      if (!this.l1I1IlllIlI(var1)) {
         this.llllIl111l11llllll1Il11II();
      } else {
         Integer var2 = this.Ill1IIIll11l.stream().filter(var1x -> !this.I1lI1l1l111l.contains(var1x)).findFirst().orElse(null);
         if (var2 == null) {
            this.llllIl111l11llllll1Il11II();
         } else {
            this.I1lI1l1l111l.add(var2);
            this.Ill1IIIll11l.remove(var2);
            this.lI1III1lll1lI111I1IIlI1 = var2;
            this.lIllI1l1IIII1llllI.clear();
            this.II1Il11l111II11IIl(var1, var2);
            this.I1I1lI1lIl1 = AuctionScan.II1Il11l111II11IIl.IllI1l1l11Il111I1ll1Il11l;
         }
      }
   }

   private void llllIl111l11llllll1Il11II() {
      int var1 = llI11Il1II1ll1I1IIIII11.size() - this.llI1llIII1l1II1lIlI11;
      I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("AuctionScan: страниц " + this.lll1IlI1Il11Illl1Il1llI + ", новых записей " + var1);
      llI11Il1II1ll1I1IIIII11.save();
      this.I1I1lI1lIl1 = AuctionScan.II1Il11l111II11IIl.Ill1I1II11I1;
      this.setToggled(false);
   }

   private void IIIIlII11llIIIlIlIl() {
      if (GC.player != null && GC.getNetworkHandler() != null) {
         if (this.Il1l111IIl1lI.IIIIlIllI1111I1lIl((long)this.delay.IlIIl1IIl1IlI1IIl1Il1())) {
            if (this.I1I1lI1lIl1 != AuctionScan.II1Il11l111II11IIl.IllI1l1l11Il111I1ll1Il11l
               || this.lll1IllIlIIIIII
               || this.IlII1llIl1I1IlIlIl.IIIIlIllI1111I1lIl(6000L)) {
               this.lll1IllIlIIIIII = false;
               switch (this.I1I1lI1lIl1) {
                  case llll1l1lI1I11111IIl1lI11Il1lI:
                     this.IIl1l1IlII11lI1();
                     break;
                  case IllI1l1l11Il111I1ll1Il11l:
                     this.lIl11II11lIIlll1I1lllIlIIIlII();
                     break;
                  case II11lII1I1I1llIl1:
                     this.l1IIIlIl11lII11111lIll1();
                     break;
                  case Ill1I1II11I1:
                     this.llllIl111l11llllll1Il11II();
               }
            }
         }
      }
   }

   private void III1lIll1Il1() {
      if (this.categories.isEnabled() && !this.Ill1IIIll11l.isEmpty()) {
         this.I1I1lI1lIl1 = AuctionScan.II1Il11l111II11IIl.II11lII1I1I1llIl1;
         this.Il1l111IIl1lI.reset();
      } else {
         this.llllIl111l11llllll1Il11II();
      }
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      this.IIIIlII11llIIIlIlIl();
   }

   private void II1Il11l111II11IIl(ScreenHandler var1) {
      int var2 = this.II1Il11l111II11IIl(var1, llI1l1l11lII1IlllIIII1II);
      if (var2 >= 0) {
         this.Ill1IIIll11l.add(var2);
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private String IllI1l1l1(ScreenHandler var1) {
      StringBuilder var2 = new StringBuilder();
      int var3 = var1.slots.size() - 36;

      for (int var4 = 0; var4 < var3; var4++) {
         ItemStack var5 = var1.getSlot(var4).getStack();
         if (!var5.isEmpty()) {
            var2.append(var4).append(var5.getItem()).append(var5.getName().getString()).append(';');
         }
      }

      return this.lI1III1lll1lI111I1IIlI1 + "#" + var2;
   }

   private int II1Il11l111II11IIl(ScreenHandler var1, String[] var2) {
      int var3 = var1.slots.size() - 36;

      for (int var4 = 0; var4 < var3; var4++) {
         Slot var5 = var1.getSlot(var4);
         ItemStack var6 = var5.getStack();
         if (!var6.isEmpty()) {
            String var7 = var6.getName().getString().toLowerCase(Locale.ROOT);

            for (String var11 : var2) {
               if (var7.contains(var11)) {
                  return var4;
               }
            }
         }
      }

      return -1;
   }

   @EventTarget
   public void onRender2D(Render2DEvent var1) {
      this.IIIIlII11llIIIlIlIl();
   }

   private void lIl11II11lIIlll1I1lllIlIIIlII() {
      ScreenHandler var1 = GC.player.currentScreenHandler;
      if (!this.l1I1IlllIlI(var1)) {
         if (this.IlII1llIl1I1IlIlIl.IIIIlIllI1111I1lIl(6000L)) {
            I11IlIlI1II111IIIlIIlI1l.SimulatedPlayerInput("AuctionScan: окно аукциона не открылось");
            this.llllIl111l11llllll1Il11II();
         }
      } else {
         this.IlII1llIl1I1IlIlIl.reset();
         String var2 = this.IllI1l1l1(var1);
         boolean var3 = !this.lIllI1l1IIII1llllI.add(var2);
         if (!var3) {
            this.lll1IlI1Il11Illl1Il1llI++;
         }

         if (this.categories.isEnabled() && this.lI1III1lll1lI111I1IIlI1 < 0 && this.Ill1IIIll11l.isEmpty()) {
            this.II1Il11l111II11IIl(var1);
         }

         if (this.lll1IlI1Il11Illl1Il1llI >= (int)this.pageLimit.IlIIl1IIl1IlI1IIl1Il1()) {
            this.III1lIll1Il1();
         } else {
            int var4 = this.II1Il11l111II11IIl(var1, l1IlII1l1llIlIlIlll1I);
            if (var4 >= 0 && !var3) {
               this.II1Il11l111II11IIl(var1, var4);
            } else {
               this.III1lIll1Il1();
            }
         }
      }
   }

   enum II1Il11l111II11IIl {
      l1lI1llII1ll1,
      llll1l1lI1I11111IIl1lI11Il1lI,
      IllI1l1l11Il111I1ll1Il11l,
      II11lII1I1I1llIl1,
      Ill1I1II11I1;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
