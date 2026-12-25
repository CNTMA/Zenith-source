package org.zenith.client.screens.proxy;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.LoadingDisplay;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Text;
import net.minecraft.util.Util;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.IIlI1IIllllIIIl;
import org.zenith.lllIIlI1l1II11I1lII1;

public final class FreeProxyScreen extends Screen {
   private static final int BUTTON_WIDTH = 200;
   private static final int TEXT_WIDTH = 320;
   private static final int LINE = 10;
   private static final int WHITE = -1;
   private static final int GRAY = -6250336;
   private static final int GREEN = -8323200;
   private static final int RED = -32640;
   private final Screen parent;
   private ButtonWidget primary;
   private ButtonWidget cancel;
   private static final int __avt = 23070;

   public void tick() {
      if (__avt == 23070) {
         this.updateButtons();
      } else {
         throw new IllegalStateException();
      }
   }

   static String t(String var0) {
      return II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate(var0);
   }

   static String duration(long var0) {
      long var2 = Math.max(0L, var0) / 60000L;
      long var4 = var2 / 60L;
      String var6 = var2 % 60L + " " + t("menu.proxy.free.minutes");
      return var4 > 0L ? var4 + " " + t("menu.proxy.free.hours") + " " + var6 : var6;
   }

   private void updateButtons() {
      lllIIlI1l1II11I1lII1 var1 = free();
      FreeProxyScreen.Action var2 = FreeProxyScreen.Action.of(var1);
      this.primary.visible = var2 != FreeProxyScreen.Action.NONE;
      String var3 = var2.label(var1);
      if (!var3.equals(this.primary.getMessage().getString())) {
         this.primary.setMessage(Text.literal(var3));
      }

      lllIIlI1l1II11I1lII1.II1Il11l111II11IIl var4 = var1.I1llll1Il1l1Il1llIl1II();
      this.cancel.visible = var4 == lllIIlI1l1II11I1lII1.II1Il11l111II11IIl.I1I1111lIIlIII111IlI1IlII1ll11
         || var4 == lllIIlI1l1II11I1lII1.II1Il11l111II11IIl.I1lll1111lI;
   }

   public void close() {
      this.client.setScreen(this.parent);
   }

   public FreeProxyScreen(Screen var1) {
      super(Text.literal(t("menu.proxy.free.title")));
      this.parent = var1;
   }

   public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      super.render(context, mouseX, mouseY, deltaTicks);
      lllIIlI1l1II11I1lII1 var5 = free();
      int var6 = this.width / 2;
      int var7 = this.height / 2 - 62;
      context.drawCenteredTextWithShadow(this.textRenderer, this.title, var6, var7, -1);
      FreeProxyScreen.Status var8 = FreeProxyScreen.Status.of(var5);
      var7 = this.drawLines(context, var8.headline(), var6, var7 + 20, var8.color());
      var7 = this.drawLines(context, var8.detail(), var6, var7 + 4, -6250336);
      if (var5.l1I1l11l111llIIIllllllll1ll()) {
         context.drawCenteredTextWithShadow(this.textRenderer, LoadingDisplay.get(Util.getMeasuringTimeMs()), var6, var7 + 4, -6250336);
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private int drawLines(DrawContext var1, String var2, int var3, int var4, int var5) {
      if (var2 != null && !var2.isEmpty()) {
         int var6 = Math.min(320, this.width - 40);

         for (OrderedText var8 : this.textRenderer.wrapLines(Text.literal(var2), var6)) {
            var1.drawCenteredTextWithShadow(this.textRenderer, var8, var3, var4, var5);
            var4 += 10;
         }

         return var4;
      } else {
         return var4;
      }
   }

   private static lllIIlI1l1II11I1lII1 free() {
      return II1Il11l111II11IIl.l1I1IlllIlI().I1lll11Il1l1lIllIll().l11II11I1111I1l1IllII1l();
   }

   protected void init() {
      if (__avt == 23070) {
         free().I1ll111l11l1I1();
         int var1 = this.width / 2 - 100;
         int var2 = this.height / 2 + 20;
         this.primary = (ButtonWidget)this.addDrawableChild(
            ButtonWidget.builder(Text.empty(), var0 -> FreeProxyScreen.Action.of(free()).run(free())).dimensions(var1, var2, 200, 20).build()
         );
         this.cancel = (ButtonWidget)this.addDrawableChild(
            ButtonWidget.builder(Text.literal(t("menu.proxy.free.cancel")), var0 -> free().l1l11l1111l1ll1lIllll1())
               .dimensions(var1, var2 + 24, 200, 20)
               .build()
         );
         this.addDrawableChild(ButtonWidget.builder(ScreenTexts.BACK, var1x -> this.close()).dimensions(var1, var2 + 52, 200, 20).build());
         this.updateButtons();
      } else {
         throw new IllegalStateException();
      }
   }

   enum Action {
      NONE,
      GET,
      REOPEN,
      TOGGLE,
      RENEW,
      BUY,
      RETRY;

      private static final int __avt = __aetherealVaultGate();

      static FreeProxyScreen.Action of(lllIIlI1l1II11I1lII1 var0) {
         return switch (var0.I1llll1Il1l1Il1llIl1II()) {
            case I1IlIl1lII1I, Il1Il1IlIlllIlll1IIIIlIlIlI1I -> GET;
            case lIIIl111II11IlI111111llll1l1I -> NONE;
            case I1I1111lIIlIII111IlI1IlII1ll11, I1lll1111lI -> REOPEN;
            case Il1Il11IIl1lIII1 -> TOGGLE;
            case I111l1I1IIll1lIlII1 -> RENEW;
            case IlII11ll11llIll1IIlIll1ll -> BUY;
            case l1III11lIIlII1Il1IlIl, lI1I1l1lll, I1Il1I11lIlllIII1lI1I1IIlI1lII, llII111I1IllIlIl1Illl -> RETRY;
         };
      }

      String label(lllIIlI1l1II11I1lII1 var1) {
         return switch (this) {
            case NONE -> "";
            case GET -> FreeProxyScreen.t("menu.proxy.free.get");
            case REOPEN -> FreeProxyScreen.t("menu.proxy.free.reopen");
            case TOGGLE -> FreeProxyScreen.t(var1.isEnabled() ? "menu.proxy.free.turnOff" : "menu.proxy.free.turnOn");
            case RENEW -> FreeProxyScreen.t("menu.proxy.free.renew");
            case BUY -> FreeProxyScreen.t("menu.proxy.free.buy");
            case RETRY -> FreeProxyScreen.t("menu.proxy.free.retry");
         };
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      void run(lllIIlI1l1II11I1lII1 var1) {
         switch (this) {
            case NONE:
            default:
               break;
            case GET:
            case RETRY:
               var1.IlI1lI1llIlIIlI1l1l1I1I1III1();
               break;
            case REOPEN:
               var1.IIlllIlIIlIIIlllll1llII1III11I();
               break;
            case TOGGLE:
               var1.toggle();
               break;
            case RENEW:
            case BUY:
               var1.I11lII11lI11I1I1IIIl();
         }
      }
   }

   public static final class Status {
      private final String headline;
      private final String detail;
      private final int color;
      private static final int __avt = 23070;

      private static String errorText(String var0) {
         return "network".equals(var0)
            ? FreeProxyScreen.t("menu.proxy.free.error.network")
            : FreeProxyScreen.t("menu.proxy.free.error.code").replace("{code}", var0 != null && !var0.isBlank() ? var0 : "?");
      }

      private Status(String var1, String var2, int var3) {
         this.headline = var1;
         this.detail = var2;
         this.color = var3;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private static FreeProxyScreen.Status active(lllIIlI1l1II11I1lII1 var0) {
         if (__avt == 23070) {
            IIlI1IIllllIIIl var1 = var0.I111Il1II1I11lIlIlIl11l();
            String var2 = var1 == null ? "" : var1.l111l11I1II1IIlllI1Il1();
            String var3 = FreeProxyScreen.t("menu.proxy.free.active.desc").replace("{server}", var2);
            long var4 = var0.I1lI111ll11llII1l1lllI();
            if (var4 != Long.MIN_VALUE) {
               var3 = var3 + " " + FreeProxyScreen.t("menu.proxy.free.left").replace("{time}", FreeProxyScreen.duration(var4));
            }

            boolean var6 = var0.isEnabled();
            String var7 = FreeProxyScreen.t(var6 ? "menu.proxy.free.active" : "menu.proxy.free.paused").replace("{server}", var2);
            return new FreeProxyScreen.Status(var7, var3, var6 ? -8323200 : -6250336);
         } else {
            throw new IllegalStateException();
         }
      }

      static FreeProxyScreen.Status of(lllIIlI1l1II11I1lII1 var0) {
         if (__avt == 23070) {
            return switch (var0.I1llll1Il1l1Il1llIl1II()) {
               case I1IlIl1lII1I -> new FreeProxyScreen.Status(FreeProxyScreen.t("menu.proxy.free.offer"), FreeProxyScreen.t("menu.proxy.free.offer.desc"), -1);
               case Il1Il1IlIlllIlll1IIIIlIlIlI1I -> new FreeProxyScreen.Status(
                  FreeProxyScreen.t("menu.proxy.free.linkExpired"), FreeProxyScreen.t("menu.proxy.free.linkExpired.desc"), -32640
               );
               case lIIIl111II11IlI111111llll1l1I -> new FreeProxyScreen.Status(FreeProxyScreen.t("menu.proxy.free.creating"), "", -1);
               case I1I1111lIIlIII111IlI1IlII1ll11 -> new FreeProxyScreen.Status(
                  FreeProxyScreen.t("menu.proxy.free.waiting"), FreeProxyScreen.t("menu.proxy.free.waiting.desc"), -1
               );
               case I1lll1111lI -> new FreeProxyScreen.Status(FreeProxyScreen.t("menu.proxy.free.linked"), FreeProxyScreen.t("menu.proxy.free.linked.desc"), -1);
               case Il1Il11IIl1lIII1 -> active(var0);
               case I111l1I1IIll1lIlII1 -> new FreeProxyScreen.Status(
                  FreeProxyScreen.t("menu.proxy.free.expired"), FreeProxyScreen.t("menu.proxy.free.expired.desc"), -32640
               );
               case IlII11ll11llIll1IIlIll1ll -> new FreeProxyScreen.Status(
                  FreeProxyScreen.t("menu.proxy.free.used"), FreeProxyScreen.t("menu.proxy.free.used.desc"), -32640
               );
               case l1III11lIIlII1Il1IlIl -> new FreeProxyScreen.Status(
                  FreeProxyScreen.t("menu.proxy.free.stock"), FreeProxyScreen.t("menu.proxy.free.stock.desc"), -32640
               );
               case lI1I1l1lll -> new FreeProxyScreen.Status(FreeProxyScreen.t("menu.proxy.free.off"), FreeProxyScreen.t("menu.proxy.free.off.desc"), -32640);
               case I1Il1I11lIlllIII1lI1I1IIlI1lII -> new FreeProxyScreen.Status(
                  FreeProxyScreen.t("menu.proxy.free.rate"), FreeProxyScreen.t("menu.proxy.free.rate.desc"), -32640
               );
               case llII111I1IllIlIl1Illl -> new FreeProxyScreen.Status(
                  FreeProxyScreen.t("menu.proxy.free.error"), errorText(var0.IlIl1lIIIlIlI1ll1II1l11l1l()), -32640
               );
            };
         } else {
            throw new IllegalStateException();
         }
      }
   }
}
