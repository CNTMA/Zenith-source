package org.zenith.client.screens.override.main.page;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStreamReader;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import net.minecraft.client.MinecraftClient;
import net.minecraft.resource.Resource;
import org.zenith.Color;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.CloudManager;
import org.zenith.Animation;
import org.zenith.Ill111IlI11l;
import org.zenith.lII1l1l11IllII1lIllIIlIlIIl111;
import org.zenith.base.font.Font;
import org.zenith.client.screens.override.main.MenuIcon;
import org.zenith.client.screens.override.main.MenuIcons;
import org.zenith.client.screens.override.main.MenuSkin;
import org.zenith.client.screens.override.main.MenuTheme;
import org.zenith.client.screens.override.main.widget.MenuScroll;
import org.zenith.utility.render.display.base.MojangApi;

public final class HomeMenuPage implements MainMenuPage {
   private static final float WIDTH = MenuTheme.px(402.0F);
   private static final float HEADER_HEIGHT = MenuTheme.px(42.0F);
   private static final float HEADER_GAP = MenuTheme.px(8.0F);
   private static final float LIST_HEIGHT = MenuTheme.px(240.0F);
   private static final float CARD_RADIUS = MenuTheme.px(12.0F);
   private static final float CARD_PADDING_X = MenuTheme.px(16.0F);
   private static final float CARD_PADDING_Y = MenuTheme.px(14.0F);
   private static final float ROW_HEIGHT = MenuTheme.px(14.0F);
   private static final float ROW_GAP = MenuTheme.px(8.0F);
   private static final float MARKER_BOX = MenuTheme.px(14.0F);
   private static final float MARKER_GAP = MenuTheme.px(4.0F);
   private static final float RAIL_GAP = MenuTheme.px(8.0F);
   private static final float RAIL_WIDTH = MenuTheme.px(2.0F);
   private static final float FOOTER_WIDTH = MenuTheme.px(360.0F);
   private static final float FOOTER_HEIGHT = MenuTheme.px(48.0F);
   private static final float STAT_WIDTH = MenuTheme.px(54.0F);
   private static final float STAT_GAP = MenuTheme.px(48.0F);
   private static List<HomeMenuPage.Entry> changelog;
   private final Animation expansion = new Animation(240L, 1.0F, Ill111IlI11l.Illl1IlIlI1Il11ll11);
   private final MenuScroll scroll = new MenuScroll();
   private boolean expanded = true;
   private MojangApi headerBounds = new MojangApi(0.0F, 0.0F, 0.0F, 0.0F);
   private String subscriptionLabel = "-";
   private long subscriptionRevision = Long.MIN_VALUE;
   private long subscriptionCheckedAt;
   private static final int __avt = __aetherealVaultGate();

   @Override
   public float footerWidth() {
      return FOOTER_WIDTH;
   }

   private void drawChangelog(org.zenith.utility.render.display.base.Animation var1, float var2, float var3, float var4, float var5) {
      float var6 = var2 + CARD_PADDING_X;
      float var7 = var3 + CARD_PADDING_Y;
      float var8 = var4 - CARD_PADDING_X * 2.0F - RAIL_GAP - RAIL_WIDTH;
      float var9 = var5 - CARD_PADDING_Y * 2.0F;
      List var10 = changelog();
      float var11 = var10.isEmpty() ? 0.0F : var10.size() * ROW_HEIGHT + (var10.size() - 1) * ROW_GAP;
      this.scroll.update(var9, var11);
      var1.enableScissor(var6, var7, var6 + var8, var7 + var9);
      Font var12 = MenuTheme.regular(11.0F);
      float var13 = var7 - this.scroll.offset();

      for (HomeMenuPage.Entry var15 : var10) {
         MenuIcon var16 = var15.added() ? MenuIcons.PLUS : MenuIcons.MINUS;
         Font var17 = var16.font(11.0F);
         Color var18 = var15.added() ? MenuTheme.accent() : MenuTheme.textTertiary();
         Color var19 = var15.added() ? MenuTheme.text() : MenuTheme.textSecondary();
         var1.drawText(var17, var16.glyph(), var6 + (MARKER_BOX - var16.width(11.0F)) / 2.0F, var13 + (ROW_HEIGHT - var17.height()) / 2.0F, var18);
         var1.drawText(var12, MenuTheme.t(var15.text()), var6 + MARKER_BOX + MARKER_GAP, var13 + (ROW_HEIGHT - var12.height()) / 2.0F, var19);
         var13 += ROW_HEIGHT + ROW_GAP;
      }

      var1.disableScissor();
      this.scroll.renderRail(var1, var2 + var4 - CARD_PADDING_X - RAIL_WIDTH, var7, var9);
   }

   private void drawStat(org.zenith.utility.render.display.base.Animation var1, HomeMenuPage.Stat var2, float var3, float var4) {
      Font var5 = var2.icon().font(16.0F);
      Font var6 = MenuTheme.medium(10.0F);
      Font var7 = MenuTheme.regular(9.0F);
      var1.drawText(
         var5,
         var2.icon().glyph(),
         var3 + (STAT_WIDTH - var2.icon().width(16.0F)) / 2.0F,
         var4 + (MenuTheme.px(16.0F) - var5.height()) / 2.0F,
         MenuTheme.accent()
      );
      float var8 = var4 + MenuTheme.px(24.0F);
      var1.drawText(var6, var2.value(), var3 + (STAT_WIDTH - var6.width(var2.value())) / 2.0F, var8, MenuTheme.text());
      var1.drawText(var7, var2.label(), var3 + (STAT_WIDTH - var7.width(var2.label())) / 2.0F, var8 + MenuTheme.px(14.0F), MenuTheme.textTertiary());
   }

   @Override
   public void render(org.zenith.utility.render.display.base.Animation var1, float var2, float var3, MojangApi var4) {
      drawCard(var1, var4.WeatherRenderer(), var4.WeatherPresets(), var4.width(), HEADER_HEIGHT);
      this.drawHeader(var1, var4, var2, var3);
      float var5 = var4.height() - HEADER_HEIGHT - HEADER_GAP;
      if (!(var5 <= 1.0F)) {
         float var6 = var4.WeatherPresets() + HEADER_HEIGHT + HEADER_GAP;
         drawCard(var1, var4.WeatherRenderer(), var6, var4.width(), var5);
         this.drawChangelog(var1, var4.WeatherRenderer(), var6, var4.width(), var5);
      }
   }

   private static String onlineFriends() {
      CloudManager var0 = II1Il11l111II11IIl.l1I1IlllIlI().FriendPreferences();
      return var0 != null && var0.RenderScreenEvent() ? String.valueOf(var0.state().l1111l1llIlllllllIllI1I()) : "0";
   }

   @Override
   public float footerHeight() {
      return FOOTER_HEIGHT;
   }

   private static List<HomeMenuPage.Entry> changelog() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (changelog != null) {
         return changelog;
      }

      ArrayList var0 = new ArrayList();

      try {
         Optional var1 = MinecraftClient.getInstance().getResourceManager().getResource(II1Il11l111II11IIl.II1Il11l111II11IIl("menu/changelog.json"));
         if (var1.isPresent()) {
            try (InputStreamReader var2 = new InputStreamReader(((Resource)var1.get()).getInputStream(), StandardCharsets.UTF_8)) {
               JsonObject var3 = JsonParser.parseReader(var2).getAsJsonObject();

               for (JsonElement var5 : var3.getAsJsonArray("entries")) {
                  JsonObject var6 = var5.getAsJsonObject();
                  var0.add(new HomeMenuPage.Entry(var6.get("text").getAsString(), var6.has("added") && var6.get("added").getAsBoolean()));
               }
            }
         }
      } catch (Exception var9) {
      }

      changelog = var0;
      return changelog;
   }

   private static void drawCard(org.zenith.utility.render.display.base.Animation var0, float var1, float var2, float var3, float var4) {
      MenuSkin.panel(var0, var1, var2, var3, var4);
   }

   @Override
   public void update() {
      this.expansion.II1Il11l111II11IIl(this.expanded ? 1.0F : 0.0F);
   }

   @Override
   public void renderFooter(org.zenith.utility.render.display.base.Animation var1, float var2, float var3, MojangApi var4) {
      II1Il11l111II11IIl.II1Il11l111II11IIl_1 var5 = II1Il11l111II11IIl.l1I1IlllIlI().lI11II1lI11llI1I1lIIl();
      List var6 = List.of(
         new HomeMenuPage.Stat(MenuIcons.SUBSCRIPTION, this.subscriptionDays(var5), MenuTheme.t("menu.home.subscription")),
         new HomeMenuPage.Stat(MenuIcons.UID, var5.I1Il11IlI() == null ? "-" : var5.I1Il11IlI(), MenuTheme.t("menu.home.uid")),
         new HomeMenuPage.Stat(MenuIcons.PLAYTIME, playTime(), MenuTheme.t("menu.home.playtime")),
         new HomeMenuPage.Stat(MenuIcons.ONLINE, onlineFriends(), MenuTheme.t("menu.home.online"))
      );
      float var7 = var4.WeatherRenderer();

      for (HomeMenuPage.Stat var9 : var6) {
         this.drawStat(var1, var9, var7, var4.WeatherPresets());
         var7 += STAT_WIDTH + STAT_GAP;
      }
   }

   private static String playTime() {
      lII1l1l11IllII1lIllIIlIlIIl111 var0 = II1Il11l111II11IIl.l1I1IlllIlI().StoreManager();
      return var0 == null ? "0m" : lII1l1l11IllII1lIllIIlIlIIl111.IlII1lII1lIIIll(var0.lI1II11lIl11IlI1Ill1I1III());
   }

   private static void contentHeight() {
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      if (var5 == 0 && this.headerBounds.contains(var1, var3)) {
         this.expanded = !this.expanded;
         return true;
      } else {
         return false;
      }
   }

   private void drawHeader(org.zenith.utility.render.display.base.Animation var1, MojangApi var2, float var3, float var4) {
      MenuSkin.header(var1, var2.WeatherRenderer(), var2.WeatherPresets(), MenuIcons.REFRESH, MenuTheme.t("menu.home.version") + " 3.5");
      MenuIcon var5 = this.expanded ? MenuIcons.CHEVRON_UP : MenuIcons.CHEVRON_DOWN;
      Font var6 = var5.font(12.0F);
      boolean var7 = this.headerBounds.contains(var3, var4);
      var1.drawText(
         var6,
         var5.glyph(),
         var2.WeatherRenderer() + var2.width() - MenuSkin.EDGE - var5.width(12.0F),
         var2.WeatherPresets() + (HEADER_HEIGHT - var6.height()) / 2.0F,
         var7 ? MenuTheme.text() : MenuTheme.textTertiary()
      );
   }

   private String subscriptionDays(II1Il11l111II11IIl.II1Il11l111II11IIl_1 var1) {
      long var2 = System.currentTimeMillis();
      long var4 = var1.I1II1Il1I1ll11Il1I1llI11();
      if (var4 == this.subscriptionRevision && var2 - this.subscriptionCheckedAt < 60000L) {
         return this.subscriptionLabel;
      }

      this.subscriptionRevision = var4;
      this.subscriptionCheckedAt = var2;
      long var6 = var1.ConfigManager();
      if (var6 == Long.MAX_VALUE) {
         this.subscriptionLabel = MenuTheme.t("gui.sub.lifetime");
      } else if (var6 == -1L) {
         this.subscriptionLabel = MenuTheme.t("gui.sub.active");
      } else {
         this.subscriptionLabel = var6 + " " + MenuTheme.t("menu.home.daysLeft");
      }

      return this.subscriptionLabel;
   }

   @Override
   public float contentHeight_R1() {
      return HEADER_HEIGHT + (HEADER_GAP + LIST_HEIGHT) * this.expansion.I1IlII1l1l1lll();
   }

   @Override
   public void layout(MojangApi var1) {
      this.headerBounds = new MojangApi(var1.WeatherRenderer(), var1.WeatherPresets(), var1.width(), HEADER_HEIGHT);
   }

   @Override
   public float contentWidth() {
      if (__avt == 23070) {
         return WIDTH;
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Override
   public boolean mouseScrolled(double var1, double var3, double var5) {
      return this.scroll.scroll(var5, ROW_HEIGHT + ROW_GAP);
   }

   public static final class Entry {
      private final String text;
      private final boolean added;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.text, this.added);
      }

      private Entry(String var1, boolean var2) {
         this.text = var1;
         this.added = var2;
      }

      @Override
      public final String toString() {
         return "Entry[" + "text=" + this.text + ", " + "added=" + this.added + "]";
      }
   }

   public static final class Stat {
      private final MenuIcon icon;
      private final String value;
      private final String label;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.icon, this.value, this.label);
      }

      private Stat(MenuIcon var1, String var2, String var3) {
         this.icon = var1;
         this.value = var2;
         this.label = var3;
      }

      @Override
      public final String toString() {
         return "Stat[" + "icon=" + this.icon + ", " + "value=" + this.value + ", " + "label=" + this.label + "]";
      }
   }
}
