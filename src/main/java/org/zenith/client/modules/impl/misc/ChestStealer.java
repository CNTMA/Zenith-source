package org.zenith.client.modules.impl.misc;

import com.darkmagician6.eventapi.EventTarget;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.IlI11lIIlIl1Il1I1lI;
import org.zenith.NumberSetting;
import org.zenith.Module;
import org.zenith.BooleanSetting;
import org.zenith.lIlIIlI1IlllI11;
import org.zenith.ModeSetting;
import org.zenith.Render3DEvent;

@ModuleInfo(name = "ChestStealer", category = ModuleCategory.MISC, description = "module.cheststealer.description")
public final class ChestStealer extends Module {
   private final ModeSetting mode = new ModeSetting(
      "module.chestStealer.mode",
      "module.chestStealer.mode.desc",
      "module.chestStealer.mode.funTime",
      "module.chestStealer.mode.holyWorld",
      "module.chestStealer.mode.reallyWorld",
      "module.chestStealer.mode.custom"
   );
   public static final ChestStealer lIll1lll111I111II1IIII = new ChestStealer();
   private final NumberSetting startDelay = new NumberSetting(
      "module.chestStealer.startDelay", 4.0F, 0.0F, 60.0F, 1.0F, "module.chestStealer.startDelay.desc", "t"
   );
   private final NumberSetting delay = new NumberSetting(
      "module.chestStealer.delay", 0.0F, 0.0F, 60.0F, 1.0F, "module.chestStealer.delay.desc", "t"
   );
   private final NumberSetting maxDelay = new NumberSetting(
      "module.chestStealer.maxDelay", 6.0F, 0.0F, 60.0F, 1.0F, "module.chestStealer.maxDelay.desc", "t"
   );
   private final BooleanSetting closeScreen = new BooleanSetting("module.chestStealer.closeScreen", "module.chestStealer.closeScreen.desc", true);
   private final NumberSetting closeDelay = new NumberSetting(
      "module.chestStealer.closeDelay", 4.0F, 0.0F, 60.0F, 1.0F, "module.chestStealer.closeDelay.desc", "t"
   );
   private final IlI11lIIlIl1Il1I1lI IIlIllII11II1l = new IlI11lIIlIl1Il1I1lI();
   private final IlI11lIIlIl1Il1I1lI llI1Il1I111l1Il1IIl11 = new IlI11lIIlIl1Il1I1lI();
   private final IlI11lIIlIl1Il1I1lI lIl1llllll1IlI = new IlI11lIIlIl1Il1I1lI();
   private int lastId = -1;
   private boolean l11lI11IlI1I1 = false;
   private boolean lIl11IIIll1I1II1II1l1111l1I = false;
   private static final int __avt = __aetherealVaultGate();

   @EventTarget
   public void onRender3D(Render3DEvent var1) {
      if (GC.player.currentScreenHandler instanceof GenericContainerScreenHandler var2 && GC.currentScreen != null) {
         if (this.lastId != var2.syncId) {
            this.lastId = var2.syncId;
            this.llI1Il1I111l1Il1IIl11.reset();
            this.lIl1llllll1IlI.reset();
            this.IIlIllII11II1l.reset();
            this.l11lI11IlI1I1 = false;
            this.lIl11IIIll1I1II1II1l1111l1I = false;
         }

         if (!this.l11lI11IlI1I1) {
            if (!this.llI1Il1I111l1Il1IIl11.IIIIlIllI1111I1lIl((long)this.IlI11I1lIl1llI1III1I1I11ll() * 50L)) {
               return;
            }

            this.l11lI11IlI1I1 = true;
         }

         String var14 = GC.currentScreen.getTitle().getString();
         String var4 = II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate("module.chestStealer.title.auction");
         String var5 = II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate("module.chestStealer.title.purchases");
         boolean var6 = var14.contains(var4) || var14.contains(var5);
         int var7 = var2.getInventory().size();
         List var8 = IntStream.range(0, var7).boxed().collect(Collectors.toList());
         Collections.shuffle(var8);
         if (!var6) {
            for (int var10 : var8) {
               Slot var11 = var2.getSlot(var10);
               if (var11.hasStack()) {
                  long var12 = (long)lIlIIlI1IlllI11.UserSearchApi(
                     Math.min(this.lI1I1IllIllIllI1I1IIl(), this.lIII1lIl1()), Math.max(this.lI1I1IllIllIllI1I1IIl(), this.lIII1lIl1())
                  );
                  if (this.IIlIllII11II1l.IIIIlIllI1111I1lIl(var12 * 50L)) {
                     GC.interactionManager.clickSlot(var2.syncId, var10, 0, SlotActionType.QUICK_MOVE, GC.player);
                     this.IIlIllII11II1l.reset();
                     this.lIl11IIIll1I1II1II1l1111l1I = false;
                     break;
                  }
               }
            }
         }

         boolean var15 = this.II1Il11l111II11IIl(var2);
         if (this.closeScreen.isEnabled() && var15) {
            if (!this.lIl11IIIll1I1II1II1l1111l1I) {
               this.lIl11IIIll1I1II1II1l1111l1I = true;
               this.lIl1llllll1IlI.reset();
               return;
            }

            if (this.lIl1llllll1IlI.IIIIlIllI1111I1lIl((long)this.I1lI11lI1IllllIIl1IlI11II() * 50L)) {
               GC.player.closeHandledScreen();
               this.lIl11IIIll1I1II1II1l1111l1I = false;
            }
         } else {
            this.lIl11IIIll1I1II1II1l1111l1I = false;
         }
      } else {
         this.resetState();
      }
   }

   private float lI1I1IllIllIllI1I1IIl() {
      if (this.mode.lIl11IlII1Ill111llIll("module.chestStealer.mode.funTime")) {
         return 4.0F;
      } else if (this.mode.lIl11IlII1Ill111llIll("module.chestStealer.mode.holyWorld")) {
         return 1.0F;
      } else {
         return this.mode.lIl11IlII1Ill111llIll("module.chestStealer.mode.reallyWorld") ? 1.0F : this.delay.IlIIl1IIl1IlI1IIl1Il1();
      }
   }

   private boolean II1Il11l111II11IIl(GenericContainerScreenHandler var1) {
      for (int var2 = 0; var2 < (var1.getInventory().size() == 90 ? 54 : 27); var2++) {
         if (var1.getSlot(var2).hasStack()) {
            return false;
         }
      }

      return true;
   }

   private float IlI11I1lIl1llI1III1I1I11ll() {
      if (__avt == 23070) {
         if (this.mode.lIl11IlII1Ill111llIll("module.chestStealer.mode.funTime")) {
            return 8.0F;
         } else if (this.mode.lIl11IlII1Ill111llIll("module.chestStealer.mode.holyWorld")) {
            return 1.0F;
         } else {
            return this.mode.lIl11IlII1Ill111llIll("module.chestStealer.mode.reallyWorld") ? 5.0F : this.startDelay.IlIIl1IIl1IlI1IIl1Il1();
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private float I1lI11lI1IllllIIl1IlI11II() {
      if (this.mode.lIl11IlII1Ill111llIll("module.chestStealer.mode.funTime")) {
         return 7.0F;
      } else if (this.mode.lIl11IlII1Ill111llIll("module.chestStealer.mode.holyWorld")) {
         return 0.0F;
      } else {
         return this.mode.lIl11IlII1Ill111llIll("module.chestStealer.mode.reallyWorld")
            ? 2.0F
            : this.closeDelay.IlIIl1IIl1IlI1IIl1Il1();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void resetState() {
      if (__avt == 23070) {
         this.lastId = -1;
         this.l11lI11IlI1I1 = false;
         this.lIl11IIIll1I1II1II1l1111l1I = false;
         this.llI1Il1I111l1Il1IIl11.reset();
         this.lIl1llllll1IlI.reset();
      } else {
         throw new IllegalStateException();
      }
   }

   private float lIII1lIl1() {
      if (this.mode.lIl11IlII1Ill111llIll("module.chestStealer.mode.funTime")) {
         return 8.0F;
      } else if (this.mode.lIl11IlII1Ill111llIll("module.chestStealer.mode.holyWorld")) {
         return 1.0F;
      } else {
         return this.mode.lIl11IlII1Ill111llIll("module.chestStealer.mode.reallyWorld") ? 4.0F : this.maxDelay.IlIIl1IIl1IlI1IIl1Il1();
      }
   }

   @Override
   public void onDisable() {
      super.onDisable();
      this.resetState();
      this.IIlIllII11II1l.reset();
   }

   @Override
   public void onEnable() {
      super.onEnable();
      this.resetState();
      this.IIlIllII11II1l.reset();
   }

   private ChestStealer() {
      this.startDelay.setVisible(() -> this.mode.lIl11IlII1Ill111llIll("module.chestStealer.mode.custom"));
      this.delay.setVisible(() -> this.mode.lIl11IlII1Ill111llIll("module.chestStealer.mode.custom"));
      this.maxDelay.setVisible(() -> this.mode.lIl11IlII1Ill111llIll("module.chestStealer.mode.custom"));
      this.closeDelay
         .setVisible(() -> this.mode.lIl11IlII1Ill111llIll("module.chestStealer.mode.custom") && this.closeScreen.isEnabled());
   }
}
