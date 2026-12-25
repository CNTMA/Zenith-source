package org.zenith.client.screens.nlgui.panel;

import java.io.File;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.IntConsumer;
import java.util.function.IntSupplier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import org.zenith.Color;
import org.zenith.NetRegionManager;
import org.zenith.ConfigManager;
import org.zenith.StoreManager;
import org.zenith.lIlI1I111IIlI11I1I1l;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.base.scripting.IllI1l1l1;
import org.zenith.base.scripting.l1IIl11lI;
import org.zenith.base.scripting.lIIl11l111lIIl1ll;
import org.zenith.client.screens.nlgui.HoverInfo;
import org.zenith.client.screens.nlgui.MenuGlyph;
import org.zenith.client.screens.nlgui.cloud.CloudLibrary;
import org.zenith.client.screens.nlgui.cloud.CloudPreviewTextureCache;
import org.zenith.client.screens.nlgui.elements.ChipStrip;
import org.zenith.client.screens.nlgui.style.GuiStyle;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.client.screens.scripts.FormField;
import org.zenith.client.screens.scripts.ScriptInfoPage;
import org.zenith.client.screens.scripts.Smooth;
import org.zenith.utility.render.display.base.II1Il11l111II11IIl;
import org.zenith.utility.render.display.base.Animation;
import org.zenith.utility.render.display.base.MojangApi;

final class ScriptMarketTab {
   static final int VIEW_LOCAL = 0;
   static final int VIEW_CATALOG = 1;
   static final int VIEW_LIBRARY = 2;
   static final int VIEW_MINE = 3;
   private static final String[] VISIBILITY = new String[]{"PUBLIC", "FRIENDS", "CODE", "PRIVATE"};
   private static final String[] VISIBILITY_KEYS = new String[]{
      "gui.scripts.market.vis.public", "gui.scripts.market.vis.friends", "gui.scripts.market.vis.code", "gui.scripts.market.vis.private"
   };
   static final float ROW = 36.0F;
   static final float GAP = 4.0F;
   static final float CARD_PAD = 7.0F;
   static final float AVATAR = 22.0F;
   static final float PILL_HEIGHT = 14.0F;
   static final float PILL_MIN = 44.0F;
   private static final float TITLE_GAP = 2.0F;
   private static final float NOTE_GAP = 2.5F;
   private static final int MAX_TAGS = 3;
   private static final float LOCAL_ROW = 24.0F;
   private static final float INSET = 8.0F;
   private static final Color OK = new Color(96, 214, 128);
   private static final Color ERROR = new Color(242, 79, 68);
   private static final Color LIKE = new Color(255, 107, 129);
   private static final long REFRESH_MS = 45000L;
   private final ScriptsSectionPanel panel;
   static final int CATEGORY_ALL = 0;
   static final int CATEGORY_SCRIPTS = 1;
   static final int CATEGORY_CONFIGS = 2;
   private final ChipStrip views = new ChipStrip("gui.scripts.market.view.catalog", "gui.scripts.market.view.library", "gui.scripts.market.view.mine");
   private final ChipStrip categories = new ChipStrip("gui.market.category.all", "gui.market.category.scripts", "gui.market.category.configs");
   private int category;
   private final CloudLibrary taken = new CloudLibrary();
   private final ChipStrip sorts = new ChipStrip("gui.scripts.market.sort.fresh", "gui.scripts.market.sort.top", "gui.scripts.market.sort.name");
   private final ChipStrip publishVisibility = new ChipStrip(VISIBILITY_KEYS);
   private final ChipStrip entryVisibility = new ChipStrip(VISIBILITY_KEYS);
   private final List<StoreManager.IllI1l1l1> catalog = new CopyOnWriteArrayList<>();
   private final List<StoreManager.IllI1l1l1> library = new CopyOnWriteArrayList<>();
   private final List<StoreManager.IllI1l1l1> mine = new CopyOnWriteArrayList<>();
   private final Set<UUID> busy = ConcurrentHashMap.newKeySet();
   private final Set<String> publishing = ConcurrentHashMap.newKeySet();
   private final Map<UUID, List<StoreManager.II1Il11l111II11IIl>> codes = new ConcurrentHashMap<>();
   private final Map<Object, Boolean> pillHover = new ConcurrentHashMap<>();
   private final Map<UUID, Long> pressedAt = new ConcurrentHashMap<>();
   final FormField redeem = new FormField(48, false);
   private MojangApi redeemButton;
   private static final String[] SORT_KEYS = new String[]{"gui.scripts.market.sort.fresh", "gui.scripts.market.sort.top", "gui.scripts.market.sort.name"};
   private Map<UUID, IllI1l1l1> installed = Map.of();
   private int view;
   private int sort;
   private int publishVis;
   private UUID selected;
   private final AtomicInteger revision = new AtomicInteger();
   private volatile long fetchedAt;
   private final AtomicInteger loading = new AtomicInteger();
   private volatile String status = "";
   private volatile boolean statusError;
   private volatile long statusAt;
   private String armed = "";
   private long armedAt;
   private final Map<UUID, ScriptMarketTab.Presence> presence = new ConcurrentHashMap<>();
   private static final float FILTER_DIVIDER = 9.0F;
   private static final int __avt = __aetherealVaultGate();

   private static int __aetherealVaultGate() {
      return 23070;
   }

   void renderHeader(Animation var1, int var2, int var3, float var4, float var5, float var6, float var7, ZenithStyle var8) {
      if (this.view != 0) {
         float var9 = var5 + GuiStyle.PADDING.intValue();
         float var10 = var6 - 16.0F;
         if (this.oneRow(var10)) {
            float var11 = this.views.width();
            this.views.render(var1, var2, var3, var4 + 8.0F, var9, var11, this.view - 1, var7, var8);
            float var12 = var4 + 8.0F + var11 + 4.5F;
            var1.drawRect(var12 - 0.5F, var9 + 2.0F, 1.0F, 7.0F, var8.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * 3.0F));
            this.categories.render(var1, var2, var3, var12 + 4.5F, var9, this.categories.width(), this.category, var7, var8);
         } else {
            this.views.render(var1, var2, var3, var4 + 8.0F, var9, var10, this.view - 1, var7, var8);
            this.categories.render(var1, var2, var3, var4 + 8.0F, var9 + 11.0F + GuiStyle.PADDING.intValue(), var10, this.category, var7, var8);
         }

         if (this.categories.hovered() >= 0) {
            HoverInfo.request(t("gui.market.category"), t("gui.market.category.desc"));
         }

         if (this.loading.get() > 0) {
            float var13 = (float)(System.currentTimeMillis() % 900L) / 900.0F;
            var1.drawRoundedRect(
               var4 + 8.0F + (var6 - 16.0F - 30.0F) * var13,
               var5 + this.headerHeight() - 1.5F,
               30.0F,
               1.0F,
               II1Il11l111II11IIl.RenderScreenEvent(0.5F),
               var8.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * 0.8F)
            );
         }

         if (this.views.hovered() >= 0) {
            HoverInfo.request(t("gui.scripts.market.views"), t("gui.scripts.market.views.desc"));
         }
      }
   }

   void fetch(boolean var1) {
      long var2 = System.currentTimeMillis();
      if (var1 || var2 - this.fetchedAt >= 45000L) {
         StoreManager var4 = store();
         if (var4 != null) {
            this.fetchedAt = var2;
            this.loading.addAndGet(6);

            for (String var6 : List.of("script", "config")) {
               var4.Ill111IlI11l("PUBLIC", var6)
                  .whenComplete((var2x, var3) -> this.accept(this.catalog, var6, (List<StoreManager.IllI1l1l1>)var2x, var3));
               var4.Ill111IlI11l("LIBRARY", var6)
                  .whenComplete((var2x, var3) -> this.accept(this.library, var6, (List<StoreManager.IllI1l1l1>)var2x, var3));
               var4.EmoteManager(var6)
                  .whenComplete((var2x, var3) -> this.accept(this.mine, var6, (List<StoreManager.IllI1l1l1>)var2x, var3));
            }
         }
      }
   }

   void syncMode(boolean var1) {
      if (var1 && this.view == 0) {
         this.view = 1;
         this.selected = null;
      } else if (!var1 && this.view != 0) {
         this.view = 0;
         this.selected = null;
      }
   }

   private void chips(ChipStrip var1, IntSupplier var2, IntConsumer var3) {
      this.panel.asideCustom(var1.height(128.0F) + 6.0F, (var2x, var3x, var4, var5, var6, var7, var8, var9) -> {
         var1.render(var2x, var3x, var4, var5 + 8.0F, var6 + 3.0F, var7 - 16.0F, var2.getAsInt(), var8, var9);
         if (var1.hovered() >= 0) {
            HoverInfo.request(t("gui.scripts.market.visibility"), t("gui.scripts.market.visibility.desc"));
         }
      }, () -> {
         int var3x = var1.hovered();
         if (var3x >= 0) {
            var3.accept(var3x);
            this.panel.invalidate();
         }
      }, null);
   }

   private void applyConfig(StoreManager.IllI1l1l1 var1) {
      org.zenith.II1Il11l111II11IIl.l1I1IlllIlI()
         .lIIll1llIll11I11Il()
         .l1I1IlllIlI(configFile(var1).getName(), ConfigManager.II1Il11l111II11IIl.IlI1Il111lIlIl11I)
         .whenComplete((var2, var3) -> {
            boolean var4 = var3 == null && Boolean.TRUE.equals(var2);
            this.report(var4 ? t("gui.market.config.applied").replace("{n}", var1.name()) : t("gui.configs.report.unreadable"), !var4);
            this.panel.invalidate();
         });
   }

   void update(lIIl11l111lIIl1ll var1, IllI1l1l1 var2) {
      StoreManager.IllI1l1l1 var3 = this.updateFor(var1, var2);
      if (var3 != null) {
         this.install(var1, var3);
      }
   }

   private void skeleton(int var1) {
      for (int var2 = 0; var2 < var1; var2++) {
         int var3 = var2;
         this.panel
            .custom(
               40.0F,
               this.panel
                  .entering(
                     var2 + 1,
                     (var1x, var2x, var3x, var4, var5, var6, var7, var8) -> {
                        MojangApi var9 = new MojangApi(var4 + 8.0F, var5, var6 - 16.0F, 36.0F);
                        ScriptsSectionPanel.card(var1x, var8, var9.WeatherRenderer(), var9.WeatherPresets(), var9.width(), var9.height(), 0.0F, var7);
                        float var10 = (float)((System.currentTimeMillis() + var3 * 140L) % 1400L) / 1400.0F;
                        float var11 = 0.5F + 0.5F * (float)Math.sin(var10 * Math.PI * 2.0);
                        Color var12 = var8.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(0.5F + 0.5F * var11);
                        var1x.drawRoundedRect(
                           var9.WeatherRenderer() + 7.0F,
                           var9.WeatherPresets() + 7.0F,
                           22.0F,
                           22.0F,
                           II1Il11l111II11IIl.RenderScreenEvent(6.6000004F),
                           var12.I1lllIIlIlll(var7)
                        );
                        float var13 = var9.WeatherRenderer() + 7.0F + 22.0F + 7.0F;
                        float var14 = var9.WeatherPresets() + 18.0F;
                        var1x.drawRoundedRect(var13, var14 - 9.0F, var9.width() * 0.3F, 5.0F, II1Il11l111II11IIl.RenderScreenEvent(2.5F), var12.I1lllIIlIlll(var7));
                        var1x.drawRoundedRect(
                           var13, var14 - 1.5F, var9.width() * 0.48F, 4.0F, II1Il11l111II11IIl.RenderScreenEvent(2.0F), var12.I1lllIIlIlll(var7 * 0.7F)
                        );
                        var1x.drawRoundedRect(
                           var13, var14 + 5.5F, var9.width() * 0.24F, 4.0F, II1Il11l111II11IIl.RenderScreenEvent(2.0F), var12.I1lllIIlIlll(var7 * 0.5F)
                        );
                        var1x.drawRoundedRect(
                           var9.WeatherRenderer() + var9.width() - 7.0F - 44.0F,
                           var14 - 7.0F,
                           44.0F,
                           14.0F,
                           II1Il11l111II11IIl.RenderScreenEvent(7.0F),
                           var12.I1lllIIlIlll(var7 * 0.6F)
                        );
                     }
                  )
            );
      }
   }

   private static String t(String var0) {
      if (__avt == 23070) {
         return SectionPanel.t(var0);
      } else {
         throw new IllegalStateException();
      }
   }

   static float drawTags(Animation var0, ZenithStyle var1, List<String> var2, float var3, float var4, float var5, float var6, float var7) {
      Color var8 = var1.getPrimaryColor().lI11lIl11Il11111llll();
      float var9 = var4 + (var5 - var4) * 0.5F;
      float var10 = var3;
      int var11 = 0;

      for (String var13 : var2) {
         String var14 = var13.trim();
         if (!var14.isEmpty()) {
            String var15 = "#" + var14;
            if (var11 >= 3 || var10 + chipWidth(var15) > var9) {
               break;
            }

            var10 = drawChip(var0, var15, var8.CosmeticsCatalog(0.14F), var8, var10, var6, var7);
            var11++;
         }
      }

      int var16 = 0;

      for (String var19 : var2) {
         if (!var19.isBlank()) {
            var16++;
         }
      }

      if (var11 > 0 && var11 < var16) {
         String var18 = "+" + (var16 - var11);
         if (var10 + chipWidth(var18) <= var9 + 10.0F) {
            var10 = drawChip(var0, var18, var1.getDisableActiveBg().lI11lIl11Il11111llll(), var1.getTextTertiary().lI11lIl11Il11111llll(), var10, var6, var7);
         }
      }

      return var10;
   }

   static MojangApi pillRect(MojangApi var0, float var1, String var2) {
      float var3 = pillWidth(var2);
      return new MojangApi(var1 - var3, var0.WeatherPresets() + (var0.height() - 14.0F) / 2.0F, var3, 14.0F);
   }

   static Font cardTitleFont() {
      return Fonts.NEW_MEDIUM.getFont(5.0F);
   }

   static MojangApi cardRect(float var0, float var1, float var2) {
      return new MojangApi(var0 + 8.0F, var1, var2 - 16.0F, 36.0F);
   }

   int revision() {
      if (__avt == 23070) {
         return this.revision.get() * 31
            + this.loading.get() * 7
            + this.busy.size() * 3
            + this.publishing.size()
            + this.view * 101
            + this.category * 1009
            + (this.selected == null ? 0 : this.selected.hashCode());
      } else {
         throw new IllegalStateException();
      }
   }

   void openCategory(int var1) {
      this.category = Math.max(0, Math.min(2, var1));
      if (this.view == 0) {
         this.view = 1;
      }

      this.selected = null;
      this.revision.incrementAndGet();
   }

   boolean clickHeader() {
      if (this.view != 0) {
         int var1 = this.categories.hovered();
         if (var1 >= 0) {
            if (var1 != this.category) {
               this.category = var1;
               this.selected = null;
               this.panel.resetScroll();
               this.panel.replayEntrance();
               this.panel.invalidate();
            }

            return true;
         }
      }

      int var2 = this.view == 0 ? -1 : this.views.hovered() + 1;
      if (var2 > 0) {
         if (var2 != this.view) {
            this.view = var2;
            this.selected = null;
            this.panel.closeSettingsIfOpen();
            this.panel.resetScroll();
            this.panel.resetAsideScroll();
            this.panel.replayEntrance();
            this.panel.invalidate();
         }

         return true;
      } else {
         return false;
      }
   }

   static float drawTitleLine(
      Animation var0,
      ZenithStyle var1,
      String var2,
      String var3,
      String var4,
      Color var5,
      float var6,
      float var7,
      float var8,
      float var9
   ) {
      Font var10 = cardTitleFont();
      Font var11 = cardNoteFont();
      float var12 = var8 + var10.height() - var11.height();
      float var13 = (var3.isEmpty() ? 0.0F : var11.width(var3) + 4.0F) + (var4.isEmpty() ? 0.0F : var11.width(var4) + 5.0F);
      String var14 = var10.clip(var2, Math.max(20.0F, var7 - var6 - var13));
      var0.drawText(var10, var14, var6, var8, var1.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var9));
      float var15 = var6 + var10.width(var14);
      if (!var3.isEmpty() && var15 + 4.0F + var11.width(var3) <= var7) {
         var0.drawText(var11, var3, var15 + 4.0F, var12, var1.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var9));
         var15 += 4.0F + var11.width(var3);
      }

      if (!var4.isEmpty() && var15 + 5.0F + var11.width(var4) <= var7) {
         var0.drawText(var11, var4, var15 + 5.0F, var12, (var5 == null ? var1.getTextTertiary().lI11lIl11Il11111llll() : var5).I1lllIIlIlll(var9));
         var15 += 5.0F + var11.width(var4);
      }

      return var15;
   }

   boolean updating(lIIl11l111lIIl1ll var1, IllI1l1l1 var2) {
      UUID var3 = this.idOf(var2);
      return var3 != null && this.busy.contains(var3);
   }

   static float drawChip(
      Animation var0, String var1, Color var2, Color var3, float var4, float var5, float var6
   ) {
      Font var7 = cardTagFont();
      float var8 = var7.height() + 2.6F;
      float var9 = var5 + (cardMetaFont().height() - var8) / 2.0F;
      float var10 = var7.width(var1) + 6.0F;
      var0.drawRoundedRect(var4, var9, var10, var8, II1Il11l111II11IIl.RenderScreenEvent(var8 / 2.0F), var2.I1lllIIlIlll(var6));
      var0.drawText(var7, var1, var4 + 3.0F, var9 + (var8 - var7.height()) / 2.0F, var3.I1lllIIlIlll(var6));
      return var4 + var10 + 3.0F;
   }

   static Font cardMetaFont() {
      return Fonts.NEW_REGULAR.getFont(4.1F);
   }

   private int likesOf(StoreManager.IllI1l1l1 var1) {
      StoreManager.IllI1l1l1 var2 = this.entry(var1.llIllll1I1I11IIII1II11Il());
      return var2 == null ? var1.Il11llII1l1() : var2.Il11llII1l1();
   }

   SectionPanel.HeaderAction sortAction() {
      return new SectionPanel.HeaderAction("sort", MenuGlyph.FILTER, t(SORT_KEYS[this.sort]), false, null, () -> {
         this.sort = (this.sort + 1) % SORT_KEYS.length;
         this.panel.replayEntrance();
         this.panel.invalidate();
      }, "gui.scripts.market.sort", "gui.scripts.market.sort.desc");
   }

   private void statusRow() {
      this.panel.asideCustom(14.0F, (var1, var2, var3, var4, var5, var6, var7, var8) -> {
         long var9 = System.currentTimeMillis() - this.statusAt;
         if (!this.status.isEmpty() && var9 <= 8000L) {
            float var11 = var9 > 7000L ? 1.0F - (float)(var9 - 7000L) / 1000.0F : Math.min(1.0F, (float)var9 / 180.0F);
            Font var12 = Fonts.NEW_REGULAR.getFont(4.3F);
            var1.drawText(var12, var12.clip(this.status, var6 - 16.0F), var4 + 8.0F, var5 + 4.0F, (this.statusError ? ERROR : OK).I1lllIIlIlll(var7 * var11));
         }
      });
   }

   private static StoreManager store() {
      return org.zenith.II1Il11l111II11IIl.l1I1IlllIlI() == null ? null : org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().CloudManager();
   }

   private boolean needsPurchase(StoreManager.IllI1l1l1 var1) {
      if (!var1.mine_R1() && StoreManager.l1I1IlllIlI(var1.llIllll1I1I11IIII1II11Il()).lII1l1IlI11Ill1l1()) {
         for (StoreManager.IllI1l1l1 var3 : this.library) {
            if (var3.llIllll1I1I11IIII1II11Il().equals(var1.llIllll1I1I11IIII1II11Il())) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private void like(StoreManager.IllI1l1l1 var1) {
      StoreManager var2 = store();
      if (var2 != null) {
         var2.MojangApi(var1.llIllll1I1I11IIII1II11Il())
            .whenComplete(
               (var2x, var3) -> {
                  if (var3 != null) {
                     this.report(reason(var3), true);
                  } else {
                     StoreManager.IllI1l1l1 var4 = this.entry(var1.llIllll1I1I11IIII1II11Il());
                     if (var4 == null) {
                        var4 = var1;
                     }

                     this.replace(
                        new StoreManager.IllI1l1l1(
                           var4.llIllll1I1I11IIII1II11Il(),
                           var4.kind(),
                           var4.name(),
                           var4.fileName(),
                           var4.description(),
                           var4.server(),
                           var4.II1lIIlIII1(),
                           var4.lIllIlIIlIlIl1I(),
                           var4.ll1I1lI1l11ll(),
                           var4.lI11lIlllIIlIIl1IlIll1II1(),
                           var4.Ill11lI1lIlllIl(),
                           var4.Il11lIII1l1lI(),
                           var4.lIl11IlII1Ill111llIll(),
                           var4.I11llllI1I1lII1Ill1(),
                           var4.mine_R1(),
                           var4.hasPreview(),
                           var2x[0],
                           var2x[1] == 1,
                           var4.l1IIl1III()
                        )
                     );
                     MinecraftClient.getInstance().execute(this.panel::invalidate);
                  }
               }
            );
      }
   }

   void showLocal() {
      if (this.view != 0) {
         this.view = 0;
         this.selected = null;
         this.panel.invalidate();
      }
   }

   private void configAside(StoreManager.IllI1l1l1 var1) {
      this.header(var1);
      if (!var1.description().isBlank()) {
         this.panel.paragraph(var1.description(), true);
      }

      this.panel.asideCaption("gui.scripts.caption.actions");
      if (this.needsPurchase(var1)) {
         this.panel
            .asideAction(
               "gui.market.buy.action",
               MenuGlyph.STORAGE,
               () -> StoreManager.l1I1IlllIlI(var1.llIllll1I1I11IIII1II11Il()).I11lIIl1I1() + " ₽",
               () -> this.buy(var1),
               "gui.market.buy.desc"
            );
      }

      boolean var2 = this.configPresent(var1);
      this.panel
         .asideAction(
            var2 ? "gui.market.config.redownload" : "gui.market.config.download",
            MenuGlyph.STORAGE,
            () -> this.busy.contains(var1.llIllll1I1I11IIII1II11Il()) ? t("gui.scripts.market.busy") : "",
            () -> this.downloadConfig(var1),
            "gui.market.config.download.desc"
         );
      if (var2) {
         this.panel.asideAction("gui.market.config.apply", MenuGlyph.CHECK, () -> "", () -> this.applyConfig(var1), "gui.market.config.apply.desc");
      }

      if (!var1.mine_R1()) {
         this.panel
            .asideAction(
               "gui.scripts.market.like",
               MenuGlyph.HEART,
               () -> (this.entry(var1.llIllll1I1I11IIII1II11Il()) != null && this.entry(var1.llIllll1I1I11IIII1II11Il()).lIl1I1I1l1Il() ? "♥ " : "")
                  + this.likesOf(var1),
               () -> this.like(var1),
               "gui.scripts.market.like.desc"
            );
      }

      this.panel.asideCaption("gui.scripts.market.caption.about");
      this.panel
         .asideInfo(
            "gui.scripts.market.info.author",
            () -> var1.I11llllI1I1lII1Ill1().isBlank() ? "?" : var1.I11llllI1I1lII1Ill1(),
            "gui.scripts.market.info.author.desc"
         );
      this.panel.asideInfo("gui.configs.server", () -> var1.server().isBlank() ? "—" : var1.server(), "gui.configs.server.desc");
      this.panel.asideInfo("gui.scripts.market.info.revision", () -> "#" + var1.lI11lIlllIIlIIl1IlIll1II1(), "gui.scripts.market.info.revision.desc");
      this.panel.asideInfo("gui.scripts.market.info.size", () -> size(var1.II1lIIlIII1()), "gui.scripts.market.info.size.desc");
      this.panel.asideInfo("gui.scripts.market.info.updated", () -> ScriptsSectionPanel.ago(var1.Il11lIII1l1lI()), "gui.scripts.market.info.updated.desc");
      if (var1.mine_R1()) {
         this.panel.asideCaption("gui.scripts.market.caption.publication");
         this.chips(
            this.entryVisibility,
            () -> visibilityIndex(
               this.entry(var1.llIllll1I1I11IIII1II11Il()) == null ? var1.ll1I1lI1l11ll() : this.entry(var1.llIllll1I1I11IIII1II11Il()).ll1I1lI1l11ll()
            ),
            var2x -> this.changeVisibility(var1, var2x)
         );
         this.panel
            .asideAction(
               "gui.scripts.market.codes.create",
               MenuGlyph.KEY,
               () -> String.valueOf(this.codes.getOrDefault(var1.llIllll1I1I11IIII1II11Il(), List.of()).size()),
               () -> this.createCode(var1),
               "gui.scripts.market.codes.create.desc"
            );
         this.panel
            .asideAction(
               "gui.scripts.market.unpublish",
               MenuGlyph.CLOSE,
               () -> this.armed.equals("delete:" + var1.llIllll1I1I11IIII1II11Il()) ? t("gui.scripts.market.again") : "",
               () -> {
                  if (this.armed("delete:" + var1.llIllll1I1I11IIII1II11Il())) {
                     this.unpublish(null, var1);
                  }
               },
               "gui.scripts.market.unpublish.desc"
            );
      }

      this.statusRow();
      this.panel.asideAction("gui.scripts.market.back", MenuGlyph.RESET, () -> "", () -> {
         this.selected = null;
         this.panel.invalidate();
      }, "gui.scripts.market.back.desc");
   }

   private boolean oneRow(float var1) {
      return this.views.width() + 9.0F + this.categories.width() <= var1;
   }

   private void report(String var1, boolean var2) {
      this.status = var1 == null ? "" : var1;
      this.statusError = var2;
      this.statusAt = System.currentTimeMillis();
      this.revision.incrementAndGet();
   }

   static void clickRedeem() {
   }

   static float cardTextX(MojangApi var0) {
      return var0.WeatherRenderer() + 7.0F + 22.0F + 7.0F;
   }

   private static String size(long var0) {
      if (var0 < 1024L) {
         return var0 + " B";
      } else {
         return var0 < 1048576L
            ? String.format(Locale.ROOT, "%.1f KB", (float)var0 / 1024.0F)
            : String.format(Locale.ROOT, "%.1f MB", (float)var0 / 1024.0F / 1024.0F);
      }
   }

   static boolean isConfig(StoreManager.IllI1l1l1 var0) {
      return "config".equalsIgnoreCase(var0.kind());
   }

   static void drawDescription(
      Animation var0, ZenithStyle var1, String var2, Color var3, float var4, float var5, float var6, float var7
   ) {
      Font var8 = cardNoteFont();
      String var9 = var2 == null ? "" : var2.replace('\r', ' ').replace('\n', ' ').strip();
      boolean var10 = var9.isEmpty();
      Color var11 = var10
         ? var1.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(0.7F)
         : (var3 == null ? var1.getTextSecondary().lI11lIl11Il11111llll() : var3);
      var0.drawText(var8, var8.clip(var10 ? t("gui.scripts.info.noDescription") : var9, var5 - var4), var4, var6, var11.I1lllIIlIlll(var7));
   }

   private void unpublish(lIIl11l111lIIl1ll var1, StoreManager.IllI1l1l1 var2) {
      StoreManager var3 = store();
      if (var3 != null) {
         var3.l1IIl11lI(var2.llIllll1I1I11IIII1II11Il()).whenComplete((var3x, var4) -> {
            if (var4 != null) {
               this.report(reason(var4), true);
            } else {
               MinecraftClient.getInstance().execute(() -> {
                  IllI1l1l1 var3xx = this.installed.get(var2.llIllll1I1I11IIII1II11Il());
                  if (var3xx != null) {
                     lIlI1I111IIlI11I1I1l.lll11lIl1IlllI11lIlI1IlIlIIIIl(var3xx);
                  }

                  this.mine.removeIf(var1xxx -> var1xxx.llIllll1I1I11IIII1II11Il().equals(var2.llIllll1I1I11IIII1II11Il()));
                  this.catalog.removeIf(var1xxx -> var1xxx.llIllll1I1I11IIII1II11Il().equals(var2.llIllll1I1I11IIII1II11Il()));
                  this.selected = null;
                  if (var1 != null) {
                     this.installed = lIlI1I111IIlI11I1I1l.IllI1l1l1(var1);
                  }

                  this.report(t("gui.scripts.market.status.unpublished"), false);
                  this.panel.invalidate();
               });
            }
         });
      }
   }

   private void renderEntry(
      Animation var1,
      int var2,
      int var3,
      float var4,
      float var5,
      float var6,
      float var7,
      ZenithStyle var8,
      lIIl11l111lIIl1ll var9,
      StoreManager.IllI1l1l1 var10
   ) {
      MojangApi var11 = cardRect(var4, var5, var6);
      boolean var12 = var11.contains(var2, var3);
      boolean var13 = var10.llIllll1I1I11IIII1II11Il().equals(this.selected);
      float var14 = this.panel.hot("m:" + var10.llIllll1I1I11IIII1II11Il(), var12);
      float var15 = this.panel.hot("msel:" + var10.llIllll1I1I11IIII1II11Il(), var13);
      float var16 = Smooth.press(this.pressedAt.getOrDefault(var10.llIllll1I1I11IIII1II11Il(), 0L), 360L);
      lIlI1I111IIlI11I1I1l.l1I1IlllIlI var17 = lIlI1I111IIlI11I1I1l.l1I1IlllIlI(var10);
      drawCard(var1, var8, var11, var14, var15, var16, tint(var10, var17), var7);
      this.avatar(var1, var10, var17, var11.WeatherRenderer() + 7.0F, cardAvatarY(var11), 22.0F, var7);
      boolean var18 = isConfig(var10);
      boolean var19 = var18 && this.configPresentCached(var10);
      boolean var20 = !var18 && this.installed.containsKey(var10.llIllll1I1I11IIII1II11Il()) && lIlI1I111IIlI11I1I1l.II1Il11l111II11IIl(var9, var10);
      String var21 = this.pillText(var10, var19, var20);
      MojangApi var22 = pillRect(var11, var11.WeatherRenderer() + var11.width() - 7.0F, var21);
      boolean var23 = var22.contains(var2, var3);
      this.pillHover.put(var10.llIllll1I1I11IIII1II11Il(), var23);
      float var24 = cardTextX(var11);
      float var25 = var22.WeatherRenderer() - 7.0F;
      ScriptMarketTab.CardLines var26 = cardLines(var11);
      drawTitleLine(
         var1,
         var8,
         var10.name(),
         var17.version().isBlank() ? "" : "v" + var17.version(),
         var10.Il11llII1l1() <= 0 && !var10.lIl1I1I1l1Il() ? "" : "♥ " + var10.Il11llII1l1(),
         var10.lIl1I1I1l1Il() ? LIKE : null,
         var24,
         var25,
         var26.title(),
         var7
      );
      drawDescription(var1, var8, var10.description(), null, var24, var25, var26.note(), var7);
      float var27 = drawTags(var1, var8, var17.GroupSetting(), var24, var24, var25, var26.meta(), var7);
      ArrayList var28 = new ArrayList();
      if (this.category == 0) {
         var28.add(t(var18 ? "gui.market.kind.config" : "gui.market.kind.script"));
      }

      var28.add(var10.I11llllI1I1lII1Ill1().isBlank() ? "?" : var10.I11llllI1I1lII1Ill1());
      var28.add(size(var10.II1lIIlIII1()));
      String var29 = ScriptsSectionPanel.ago(var10.Il11lIII1l1lI());
      if (!var29.isEmpty()) {
         var28.add(var29);
      }

      if (var10.mine_R1()) {
         var28.add(this.marketLabel(var10));
      } else if (StoreManager.l1I1IlllIlI(var10.llIllll1I1I11IIII1II11Il()).lII1l1IlI11Ill1l1()) {
         var28.add(StoreManager.l1I1IlllIlI(var10.llIllll1I1I11IIII1II11Il()).I11lIIl1I1() + " ₽");
      }

      drawMeta(var1, String.join("  ·  ", var28), var8.getTextTertiary().lI11lIl11Il11111llll(), var27, var24, var25, var26.meta(), var7);
      boolean var30 = var18 ? var19 : this.installed.containsKey(var10.llIllll1I1I11IIII1II11Il());
      boolean var31 = var30 && !var18 && var20;
      drawPill(
         var1,
         var8,
         var22,
         var21,
         var30 && !var31,
         this.panel.hot("mode:" + var10.llIllll1I1I11IIII1II11Il(), var23),
         this.busy.contains(var10.llIllll1I1I11IIII1II11Il()),
         var7
      );
      if (var12 && !var23) {
         HoverInfo.request(var10.name(), t("gui.scripts.market.row.hint"));
      }
   }

   private void loadCodes(StoreManager.IllI1l1l1 var1) {
      StoreManager var2 = store();
      if (var2 != null) {
         var2.Animation(var1.llIllll1I1I11IIII1II11Il()).whenComplete((var2x, var3) -> {
            if (var3 == null) {
               this.codes.put(var1.llIllll1I1I11IIII1II11Il(), (List<StoreManager.II1Il11l111II11IIl>)var2x);
               this.revision.incrementAndGet();
            }
         });
      }
   }

   private void downloadConfig(StoreManager.IllI1l1l1 var1) {
      StoreManager var2 = store();
      if (var2 != null && this.busy.add(var1.llIllll1I1I11IIII1II11Il())) {
         this.revision.incrementAndGet();
         var2.l1lll11l1l(var1.llIllll1I1I11IIII1II11Il()).whenComplete((var2x, var3) -> {
            try {
               if (var3 == null) {
                  File var4 = CloudConfigsSectionPanel.saveDownloaded(var1, var2x);
                  if (!var1.mine_R1()) {
                     this.taken.remember(var1);
                  }

                  String var5 = var4.getName();
                  int var6 = var5.lastIndexOf(46);
                  this.report(t("gui.configs.report.downloaded").replace("{n}", var6 > 0 ? var5.substring(0, var6) : var5), false);
                  return;
               }

               this.report(reason(var3), true);
            } catch (Exception var10) {
               this.report(t("gui.configs.report.writeFailed"), true);
               return;
            } finally {
               this.presence.remove(var1.llIllll1I1I11IIII1II11Il());
               this.busy.remove(var1.llIllll1I1I11IIII1II11Il());
               MinecraftClient.getInstance().execute(this.panel::invalidate);
            }
         });
      }
   }

   private boolean configPresentCached(StoreManager.IllI1l1l1 var1) {
      long var2 = System.currentTimeMillis();
      ScriptMarketTab.Presence var4 = this.presence.get(var1.llIllll1I1I11IIII1II11Il());
      if (var4 != null && var2 - var4.checkedAt() < 1000L && Objects.equals(var4.name(), var1.name())) {
         return var4.present();
      }

      boolean var5 = this.configPresent(var1);
      this.presence.put(var1.llIllll1I1I11IIII1II11Il(), new ScriptMarketTab.Presence(var1.name(), var5, var2));
      return var5;
   }

   private void overviewAside(lIIl11l111lIIl1ll var1) {
      this.panel.asideCaption("gui.scripts.market.caption.overview");
      this.panel.asideInfo("gui.market.info.scripts", () -> String.valueOf(this.count(this.catalog, false)), "gui.market.info.scripts.desc");
      this.panel.asideInfo("gui.market.info.configs", () -> String.valueOf(this.count(this.catalog, true)), "gui.market.info.configs.desc");
      this.panel.asideInfo("gui.scripts.market.info.library", () -> String.valueOf(this.library.size()), "gui.scripts.market.info.library.desc");
      this.panel.asideInfo("gui.scripts.market.info.mine", () -> String.valueOf(this.mine.size()), "gui.scripts.market.info.mine.desc");
      this.panel.asideCaption("gui.scripts.market.caption.redeem");
      this.panel
         .asideCustom(
            22.0F,
            (var1x, var2, var3, var4, var5, var6, var7, var8) -> {
               Font var9 = Fonts.NEW_MEDIUM.getFont(4.6F);
               String var10 = t("gui.scripts.market.redeem.go");
               float var11 = var9.width(var10) + 14.0F;
               float var12 = var4 + 8.0F;
               float var13 = var6 - 16.0F - var11 - 4.0F;
               this.redeem
                  .render(
                     var1x,
                     var9,
                     var12,
                     var5 + 3.0F,
                     var13,
                     var7,
                     t("gui.scripts.market.redeem.hint"),
                     var8.getFieldSurfaceBackground().lI11lIl11Il11111llll(),
                     var8.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(2.0F),
                     var8.getPrimaryColor().lI11lIl11Il11111llll(),
                     var8.getTextEnable().lI11lIl11Il11111llll(),
                     var8.getTextTertiary().lI11lIl11Il11111llll()
                  );
               this.redeemButton = new MojangApi(var12 + var13 + 4.0F, var5 + 3.0F, var11, 16.0F);
               boolean var14 = this.panel.pressFx.begin(var1x, "redeem", this.redeemButton);
               boolean var15 = this.redeemButton.contains(var2, var3);
               float var16 = this.panel.hot("redeem", var15);
               Color var17 = var8.getPrimaryColor().lI11lIl11Il11111llll();
               var1x.drawRoundedRect(
                  this.redeemButton.WeatherRenderer(),
                  this.redeemButton.WeatherPresets(),
                  var11,
                  16.0F,
                  II1Il11l111II11IIl.RenderScreenEvent(4.0F),
                  var17.CosmeticsCatalog(0.18F + 0.2F * var16).I1lllIIlIlll(var7)
               );
               this.panel.pressFx.ink(var1x, "redeem", this.redeemButton, 4.0F, Color.Sa.CosmeticsCatalog(0.2F), var7);
               var1x.drawText(
                  var9,
                  var10,
                  this.redeemButton.WeatherRenderer() + 7.0F,
                  this.redeemButton.WeatherPresets() + (16.0F - var9.height()) / 2.0F,
                  var17.IllI1l1l1(Color.Sa, var16 * 0.5F).I1lllIIlIlll(var7)
               );
               this.panel.pressFx.end(var1x, var14);
            },
            () -> {},
            null
         );
      if (this.category != 2) {
         this.publishSection(var1);
      }

      if (this.category != 1) {
         this.panel.asideCaption("gui.market.caption.publishConfig");
         this.panel.paragraph(t("gui.market.publishConfig.hint"), true);
         this.panel.asideAction("gui.market.publishConfig.go", MenuGlyph.CONFIGS, () -> "", this.panel::openConfigsCloud, "gui.market.publishConfig.go.desc");
      }

      this.panel
         .asideAction(
            "gui.scripts.market.refresh",
            MenuGlyph.RESET,
            () -> this.loading.get() > 0 ? t("gui.scripts.market.busy") : "",
            () -> this.fetch(true),
            "gui.scripts.market.refresh.desc"
         );
      this.statusRow();
   }

   private void replace(StoreManager.IllI1l1l1 var1) {
      for (List var3 : List.of(this.catalog, this.library, this.mine)) {
         for (int var4 = 0; var4 < var3.size(); var4++) {
            if (((StoreManager.IllI1l1l1)var3.get(var4)).llIllll1I1I11IIII1II11Il().equals(var1.llIllll1I1I11IIII1II11Il())) {
               var3.set(var4, var1);
            }
         }
      }

      this.revision.incrementAndGet();
   }

   private void revokeCode(StoreManager.IllI1l1l1 var1, StoreManager.II1Il11l111II11IIl var2) {
      StoreManager var3 = store();
      if (var3 != null) {
         var3.II1Il11l111II11IIl(var1.llIllll1I1I11IIII1II11Il(), var2.llIllll1I1I11IIII1II11Il()).whenComplete((var2x, var3x) -> {
            if (var3x != null) {
               this.report(reason(var3x), true);
            } else {
               this.report(t("gui.scripts.market.status.revoked"), false);
            }

            this.loadCodes(var1);
         });
      }
   }

   static void drawPill(Animation var0, ZenithStyle var1, MojangApi var2, String var3, boolean var4, float var5, boolean var6, float var7) {
      Font var8 = cardButtonFont();
      Color var9 = var1.getPrimaryColor().lI11lIl11Il11111llll();
      II1Il11l111II11IIl var10 = II1Il11l111II11IIl.RenderScreenEvent(var2.height() / 2.0F);
      Color var11 = var4 ? var1.getFieldSurfaceBackground().lI11lIl11Il11111llll() : var9.CosmeticsCatalog(0.2F);
      var0.drawRoundedRect(
         var2.WeatherRenderer(),
         var2.WeatherPresets(),
         var2.width(),
         var2.height(),
         var10,
         var11.IllI1l1l1(var9.CosmeticsCatalog(0.35F), var5 * 0.6F).I1lllIIlIlll(var7)
      );
      var0.drawRoundedBorder(
         var2.WeatherRenderer(),
         var2.WeatherPresets(),
         var2.width(),
         var2.height(),
         0.15F,
         var10,
         var9.CosmeticsCatalog(0.12F + 0.25F * var5).I1lllIIlIlll(var7)
      );
      Color var12 = var4
         ? (var5 > 0.5F ? var1.getTextEnable().lI11lIl11Il11111llll() : OK)
         : var9.IllI1l1l1(Color.Sa, var5 * 0.5F);
      if (var6) {
         float var13 = (float)(System.currentTimeMillis() % 1000L) / 1000.0F;
         var12 = var12.I1lllIIlIlll(0.55F + 0.45F * (float)Math.abs(Math.sin(var13 * Math.PI)));
      }

      var0.drawText(
         var8,
         var3,
         var2.WeatherRenderer() + (var2.width() - var8.width(var3)) / 2.0F,
         var2.WeatherPresets() + (var2.height() - var8.height()) / 2.0F,
         var12.I1lllIIlIlll(var7)
      );
   }

   static float pillWidth(String var0) {
      return Math.max(44.0F, cardButtonFont().width(var0) + 14.0F);
   }

   private boolean configPresent(StoreManager.IllI1l1l1 var1) {
      return configFile(var1).isFile();
   }

   static void lambda$overviewAside$74(
      Animation var0, int var1, int var2, float var3, float var4, float var5, float var6, ZenithStyle var7, IllI1l1l1 var8
   ) {
   }

   ScriptMarketTab(ScriptsSectionPanel var1) {
      this.panel = var1;
   }

   private void createCode(StoreManager.IllI1l1l1 var1) {
      StoreManager var2 = store();
      if (var2 != null) {
         var2.l1I1IlllIlI(var1.llIllll1I1I11IIII1II11Il(), 1).whenComplete((var2x, var3) -> {
            if (var3 != null) {
               this.report(reason(var3), true);
            } else {
               if (!var2x.isEmpty()) {
                  String var4 = var2x.get(0).Ill1lI1l1IlI1ll1llll();
                  MinecraftClient.getInstance().execute(() -> MinecraftClient.getInstance().keyboard.setClipboard(var4));
                  this.report(t("gui.scripts.market.status.codeCreated").replace("{n}", var4), false);
               }

               this.loadCodes(var1);
            }
         });
      }
   }

   private static int visibilityIndex(String var0) {
      for (int var1 = 0; var1 < VISIBILITY.length; var1++) {
         if (VISIBILITY[var1].equalsIgnoreCase(var0)) {
            return var1;
         }
      }

      return 3;
   }

   private static File configFile(StoreManager.IllI1l1l1 var0) {
      return CloudConfigsSectionPanel.targetFile(var0);
   }

   private String marketLabel(StoreManager.IllI1l1l1 var1) {
      StoreManager.lIIl11l111lIIl1ll var2 = StoreManager.l1I1IlllIlI(var1.llIllll1I1I11IIII1II11Il());
      if (var2.pending()) {
         return t("gui.market.status.pending");
      } else if (var2.l1Illl11lI1l11I1lI1llII1l11I1()) {
         return t("gui.market.status.rejected");
      } else {
         return var2.lII1l1lll1()
            ? t(var2.lII1l1IlI11Ill1l1() ? "gui.market.tag.paid" : "gui.market.tag.free").replace("{p}", String.valueOf(var2.I11lIIl1I1()))
            : t(VISIBILITY_KEYS[visibilityIndex(var1.ll1I1lI1l11ll())]);
      }
   }

   private static String reason(Throwable var0) {
      Throwable var1 = var0;

      while (var1.getCause() != null && var1.getCause() != var1) {
         var1 = var1.getCause();
      }

      String var2 = var1.getMessage();
      return var2 != null && !var2.isBlank() ? var2 : var1.getClass().getSimpleName();
   }

   private void uninstall(lIIl11l111lIIl1ll var1, IllI1l1l1 var2) {
      try {
         lIlI1I111IIlI11I1I1l.uninstall(var1, var2);
         this.installed = lIlI1I111IIlI11I1I1l.IllI1l1l1(var1);
         this.report(t("gui.scripts.market.status.removed").replace("{n}", var2.PreRenderTickEvent()), false);
      } catch (Exception var4) {
         this.report(reason(var4), true);
      }

      this.panel.invalidate();
   }

   private void install(lIIl11l111lIIl1ll var1, StoreManager.IllI1l1l1 var2) {
      StoreManager var3 = store();
      if (var3 != null && this.busy.add(var2.llIllll1I1I11IIII1II11Il())) {
         this.revision.incrementAndGet();
         var3.l1lll11l1l(var2.llIllll1I1I11IIII1II11Il())
            .whenComplete(
               (var3x, var4) -> {
                  if (var4 != null) {
                     this.busy.remove(var2.llIllll1I1I11IIII1II11Il());
                     this.report(reason(var4), true);
                  } else {
                     MinecraftClient.getInstance()
                        .execute(
                           () -> {
                              try {
                                 IllI1l1l1 var4x = lIlI1I111IIlI11I1I1l.II1Il11l111II11IIl(var1, var2, var3x);
                                 this.installed = lIlI1I111IIlI11I1I1l.IllI1l1l1(var1);
                                 String var5 = var4x == null ? "" : l1IIl11lI.l11IllI1I11(var4x);
                                 this.report(
                                    t("gui.scripts.market.status.installed").replace("{n}", var4x == null ? var2.name() : var4x.PreRenderTickEvent())
                                       + (var5.isEmpty() ? "" : " · " + t("gui.scripts.market.rights").replace("{r}", var5)),
                                    false
                                 );
                              } catch (Exception var9) {
                                 this.report(reason(var9), true);
                              } finally {
                                 this.busy.remove(var2.llIllll1I1I11IIII1II11Il());
                                 this.panel.invalidate();
                              }
                           }
                        );
                  }
               }
            );
      }
   }

   private boolean armed(String var1) {
      if (this.armed.equals(var1) && System.currentTimeMillis() - this.armedAt < 3000L) {
         this.armed = "";
         return true;
      } else {
         this.armed = var1;
         this.armedAt = System.currentTimeMillis();
         this.report(t("gui.scripts.market.status.confirm"), false);
         return false;
      }
   }

   private void publish(lIIl11l111lIIl1ll var1, IllI1l1l1 var2, int var3) {
      StoreManager var4 = store();
      if (var4 != null && this.publishing.add(var2.getId())) {
         this.revision.incrementAndGet();
         String var5 = VISIBILITY[Math.max(0, Math.min(VISIBILITY.length - 1, var3))];
         lIlI1I111IIlI11I1I1l.IllI1l1l1 var6 = lIlI1I111IIlI11I1I1l.lIl11I1111lIll1lIll(var2);
         boolean var7 = "PUBLIC".equals(var5) && (var6 == null || !StoreManager.l1I1IlllIlI(var6.llIllll1I1I11IIII1II11Il()).lII1l1lll1());
         lIlI1I111IIlI11I1I1l.II1Il11l111II11IIl(var4, var1, var2, var7 ? "PRIVATE" : var5)
            .thenCompose(var2x -> var7 ? var4.II1Il11l111II11IIl(var2x.llIllll1I1I11IIII1II11Il(), 0) : CompletableFuture.completedFuture(var2x))
            .whenComplete((var3x, var4x) -> {
               this.publishing.remove(var2.getId());
               if (var4x != null) {
                  this.report(reason(var4x), true);
               } else {
                  this.report(var7 ? t("gui.market.report.review") : t("gui.scripts.market.status.published").replace("{n}", var3x.name()), false);
                  MinecraftClient.getInstance().execute(() -> {
                     this.fetch(true);
                     this.selected = var3x.llIllll1I1I11IIII1II11Il();
                     this.view = 3;
                     this.panel.invalidate();
                  });
               }
            });
      }
   }

   static Font cardButtonFont() {
      return Fonts.NEW_MEDIUM.getFont(4.4F);
   }

   static float drawMeta(
      Animation var0, String var1, Color var2, float var3, float var4, float var5, float var6, float var7
   ) {
      Font var8 = cardMetaFont();
      float var9 = var3 + (var3 > var4 ? 2.0F : 0.0F);
      if (!var1.isEmpty() && !(var9 >= var5 - 16.0F)) {
         String var10 = var8.clip(var1, var5 - var9);
         var0.drawText(var8, var10, var9, var6, var2.I1lllIIlIlll(var7));
         return var9 + var8.width(var10) + 4.0F;
      } else {
         return var3;
      }
   }

   private void primary(lIIl11l111lIIl1ll var1, StoreManager.IllI1l1l1 var2) {
      if (!this.busy.contains(var2.llIllll1I1I11IIII1II11Il())) {
         if (this.needsPurchase(var2)) {
            this.buy(var2);
         } else if (isConfig(var2)) {
            this.downloadConfig(var2);
         } else {
            IllI1l1l1 var3 = this.installed.get(var2.llIllll1I1I11IIII1II11Il());
            if (var3 != null && !lIlI1I111IIlI11I1I1l.II1Il11l111II11IIl(var1, var2)) {
               this.panel.openWorkspace(var3);
            } else {
               this.install(var1, var2);
            }
         }
      }
   }

   private int count(List<StoreManager.IllI1l1l1> var1, boolean var2) {
      int var3 = 0;

      for (StoreManager.IllI1l1l1 var5 : var1) {
         if (isConfig(var5) == var2) {
            var3++;
         }
      }

      return var3;
   }

   static Font cardNoteFont() {
      return Fonts.NEW_REGULAR.getFont(4.3F);
   }

   private void lambda$configAside$28(
      Animation var1,
      StoreManager.IllI1l1l1 var2,
      lIlI1I111IIlI11I1I1l.l1I1IlllIlI var3,
      float var4,
      float var5,
      float var6,
      float var7
   ) {
   }

   private void header(StoreManager.IllI1l1l1 var1) {
      this.panel
         .asideCustom(
            46.0F,
            (var2, var3, var4, var5, var6, var7, var8, var9) -> {
               lIlI1I111IIlI11I1I1l.l1I1IlllIlI var10 = lIlI1I111IIlI11I1I1l.l1I1IlllIlI(var1);
               float var11 = 34.0F;
               this.avatar(var2, var1, var10, var5 + 8.0F, var6 + 5.0F, var11, var8);
               Font var12 = Fonts.NEW_SEMIBOLD.getFont(5.8F);
               Font var13 = Fonts.NEW_REGULAR.getFont(4.3F);
               float var14 = var5 + 8.0F + var11 + 7.0F;
               var2.drawText(
                  var12,
                  var12.clip(var1.name(), var5 + var7 - 8.0F - var14),
                  var14,
                  var6 + 9.0F,
                  var9.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var8)
               );
               String var15 = (var10.version().isBlank() ? "" : "v" + var10.version() + "  ·  ")
                  + (var1.I11llllI1I1lII1Ill1().isBlank() ? "?" : var1.I11llllI1I1lII1Ill1());
               var2.drawText(
                  var13,
                  var13.clip(var15, var5 + var7 - 8.0F - var14),
                  var14,
                  var6 + 11.0F + var12.height(),
                  var9.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var8)
               );
               if (!var10.GroupSetting().isEmpty()) {
                  Font var16 = Fonts.NEW_MEDIUM.getFont(3.9F);
                  float var17 = var14;
                  float var18 = var6 + 14.0F + var12.height() + var13.height();

                  for (String var20 : var10.GroupSetting()) {
                     String var21 = "#" + var20;
                     float var22 = var16.width(var21) + 6.0F;
                     if (var17 + var22 > var5 + var7 - 8.0F) {
                        break;
                     }

                     var2.drawRoundedRect(
                        var17,
                        var18 - 1.2F,
                        var22,
                        var16.height() + 2.4F,
                        II1Il11l111II11IIl.RenderScreenEvent((var16.height() + 2.4F) / 2.0F),
                        var9.getPrimaryColor().lI11lIl11Il11111llll().CosmeticsCatalog(0.14F).I1lllIIlIlll(var8)
                     );
                     var2.drawText(var16, var21, var17 + 3.0F, var18, var9.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var8));
                     var17 += var22 + 3.0F;
                  }
               }
            }
         );
   }

   static ScriptMarketTab.CardLines cardLines(MojangApi var0) {
      Font var1 = cardTitleFont();
      Font var2 = cardNoteFont();
      float var3 = var1.height() + 2.0F + var2.height() + 2.5F + cardMetaFont().height();
      float var4 = var0.WeatherPresets() + (var0.height() - var3) / 2.0F;
      float var5 = var4 + var1.height() + 2.0F;
      return new ScriptMarketTab.CardLines(var4, var5, var5 + var2.height() + 2.5F);
   }

   private UUID idOf(IllI1l1l1 var1) {
      for (Entry var3 : this.installed.entrySet()) {
         if (var3.getValue() == var1 || ((IllI1l1l1)var3.getValue()).getId().equals(var1.getId())) {
            return (UUID)var3.getKey();
         }
      }

      return null;
   }

   private void buy(StoreManager.IllI1l1l1 var1) {
      Util.getOperatingSystem().open(NetRegionManager.IllIlll1II11l1I1l().get(0) + "/market/" + var1.llIllll1I1I11IIII1II11Il());
      this.report(t("gui.market.buy.opened"), false);
   }

   float headerHeight() {
      if (this.view == 0) {
         return 0.0F;
      }

      float var1 = 11.0F + GuiStyle.PADDING.intValue() * 2.0F;
      return this.oneRow(220.0F) ? var1 : var1 + 11.0F + GuiStyle.PADDING.intValue();
   }

   private List<StoreManager.IllI1l1l1> arrange(List<StoreManager.IllI1l1l1> var1) {
      String var2 = this.panel.searchQuery().toLowerCase(Locale.ROOT).strip();
      ArrayList var3 = new ArrayList();

      for (StoreManager.IllI1l1l1 var5 : var1) {
         if (this.inCategory(var5)
            && (
               var2.isEmpty()
                  || var5.name().toLowerCase(Locale.ROOT).contains(var2)
                  || var5.description().toLowerCase(Locale.ROOT).contains(var2)
                  || var5.I11llllI1I1lII1Ill1().toLowerCase(Locale.ROOT).contains(var2)
                  || String.join(",", lIlI1I111IIlI11I1I1l.l1I1IlllIlI(var5).GroupSetting()).toLowerCase(Locale.ROOT).contains(var2)
            )) {
            var3.add(var5);
         }
      }
      Comparator var6 = switch (this.sort) {
         case 1 -> Comparator.comparingInt(StoreManager.IllI1l1l1::Il11llII1l1)
            .reversed()
            .thenComparing(Comparator.comparingLong(StoreManager.IllI1l1l1::Il11lIII1l1lI).reversed());
         case 2 -> Comparator.comparing(var0 -> var0.name().toLowerCase(Locale.ROOT));
         default -> Comparator.comparingLong(StoreManager.IllI1l1l1::Il11lIII1l1lI).reversed();
      };
      var3.sort(var6);
      return var3;
   }

   static float cardAvatarY(MojangApi var0) {
      return var0.WeatherPresets() + (var0.height() - 22.0F) / 2.0F;
   }

   static Font cardTagFont() {
      return Fonts.NEW_MEDIUM.getFont(3.8F);
   }

   private void avatar(
      Animation var1,
      StoreManager.IllI1l1l1 var2,
      lIlI1I111IIlI11I1I1l.l1I1IlllIlI var3,
      float var4,
      float var5,
      float var6,
      float var7
   ) {
      cloudAvatar(var1, var2, var2.name(), tint(var2, var3), var4, var5, var6, var7);
   }

   private void renderCandidate(
      Animation var1, int var2, int var3, float var4, float var5, float var6, float var7, ZenithStyle var8, IllI1l1l1 var9
   ) {
      MojangApi var10 = new MojangApi(var4 + 8.0F, var5 + 1.0F, var6 - 16.0F, 21.0F);
      boolean var11 = var10.contains(var2, var3);
      float var12 = this.panel.hot("pub:" + var9.getId(), var11);
      ScriptsSectionPanel.card(var1, var8, var10.WeatherRenderer(), var10.WeatherPresets(), var10.width(), var10.height(), var12, var7);
      ScriptInfoPage.drawAvatar(var1, var8, var9, var10.WeatherRenderer() + 4.0F, var10.WeatherPresets() + 3.0F, var10.height() - 6.0F, var7, -2);
      Font var13 = Fonts.NEW_MEDIUM.getFont(4.7F);
      Font var14 = Fonts.NEW_REGULAR.getFont(3.9F);
      lIlI1I111IIlI11I1I1l.IllI1l1l1 var15 = lIlI1I111IIlI11I1I1l.lIl11I1111lIll1lIll(var9);
      boolean var16 = this.publishing.contains(var9.getId());
      String var17 = t(var16 ? "gui.scripts.market.busy" : (var15 != null ? "gui.scripts.market.publish.update" : "gui.scripts.market.publish.go"));
      float var18 = var14.width(var17) + 10.0F;
      float var19 = var10.WeatherRenderer() + var10.height() + 2.0F;
      float var20 = var10.WeatherRenderer() + var10.width() - var18 - 8.0F;
      var1.drawText(
         var13,
         var13.clip(var9.PreRenderTickEvent(), var20 - var19),
         var19,
         var10.WeatherPresets() + 3.5F,
         var8.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var7)
      );
      String var21 = var9.l1I1l1lIlIl1l1IlI1l11l() == null
         ? t("gui.scripts.market.publish.single")
         : (
            var15 != null
               ? t("gui.scripts.market.publish.live").replace("{n}", String.valueOf(var15.lI11lIlllIIlIIl1IlIll1II1()))
               : t("gui.scripts.market.publish.draft")
         );
      var1.drawText(
         var14,
         var14.clip(var21, var20 - var19),
         var19,
         var10.WeatherPresets() + 5.0F + var13.height(),
         var8.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var7)
      );
      Color var22 = var8.getPrimaryColor().lI11lIl11Il11111llll();
      float var23 = var10.WeatherRenderer() + var10.width() - var18 - 4.0F;
      float var24 = var10.WeatherPresets() + (var10.height() - 10.0F) / 2.0F;
      var1.drawRoundedRect(
         var23, var24, var18, 10.0F, II1Il11l111II11IIl.RenderScreenEvent(5.0F), var22.CosmeticsCatalog(0.16F + 0.2F * var12).I1lllIIlIlll(var7)
      );
      var1.drawText(
         var14, var17, var23 + 5.0F, var24 + (10.0F - var14.height()) / 2.0F, var22.IllI1l1l1(Color.Sa, var12 * 0.5F).I1lllIIlIlll(var7)
      );
   }

   static float chipWidth(String var0) {
      return cardTagFont().width(var0) + 6.0F;
   }

   private static Color tint(StoreManager.IllI1l1l1 var0, lIlI1I111IIlI11I1I1l.l1I1IlllIlI var1) {
      if (var1.color() != -1) {
         return new Color(var1.color() | 0xFF000000);
      }

      String var2 = var0.name().isBlank() ? var0.llIllll1I1I11IIII1II11Il().toString() : var0.name().toLowerCase(Locale.ROOT);
      float var3 = (var2.hashCode() & 65535) / 65536.0F;
      return Color.CloudAvatarApi(var3, isConfig(var0) ? 0.45F : 0.55F, 0.95F);
   }

   int updatesCount(lIIl11l111lIIl1ll var1) {
      int var2 = 0;

      for (IllI1l1l1 var4 : var1.IIlIIll11ll1l11Il1l1I()) {
         if (this.updateFor(var1, var4) != null) {
            var2++;
         }
      }

      return var2;
   }

   static void letterAvatar(Animation var0, Color var1, String var2, float var3, float var4, float var5, float var6) {
      II1Il11l111II11IIl var7 = II1Il11l111II11IIl.RenderScreenEvent(var5 * 0.3F);
      var0.drawRoundedRect(
         var3,
         var4,
         var5,
         var5,
         var7,
         org.zenith.utility.render.display.base.lIIl11l111lIIl1ll.II1Il11l111II11IIl(
            var1.CosmeticsCatalog(0.26F * var6),
            var1.CosmeticsCatalog(0.13F * var6),
            var1.CosmeticsCatalog(0.18F * var6),
            var1.CosmeticsCatalog(0.08F * var6)
         )
      );
      var0.drawRoundedBorder(var3, var4, var5, var5, 0.15F, var7, var1.CosmeticsCatalog(0.3F * var6));
      Font var8 = Fonts.NEW_SEMIBOLD.getFont(var5 * 0.42F);
      String var9 = initial(var2);
      Color var10 = var1.IllI1l1l1(Color.Sa, 0.2F).I1lllIIlIlll(var6);
      float[] var11 = var8.inkBounds(var9);
      if (var11 == null) {
         var0.drawText(var8, var9, var3 + (var5 - var8.width(var9)) / 2.0F, var4 + (var5 - var8.height()) / 2.0F, var10);
      } else {
         var0.drawText(var8, var9, var3 + (var5 - var11[0]) / 2.0F, var4 + (var5 - var11[1]) / 2.0F - var8.baseline() + var11[2], var10);
      }
   }

   void build(lIIl11l111lIIl1ll var1) {
      this.fetch(false);
      this.installed = lIlI1I111IIlI11I1I1l.IllI1l1l1(var1);
      if (this.view == 0) {
         this.selected = null;
         this.panel.buildLocal(var1);
      } else {
         switch (this.view) {
            case 2:
               this.entries(var1, this.arrange(this.library), "gui.scripts.market.empty.library", "gui.scripts.market.empty.library.desc");
               break;
            case 3:
               this.entries(var1, this.arrange(this.mine), "gui.scripts.market.empty.mine", "gui.scripts.market.empty.mine.desc");
               break;
            default:
               this.entries(var1, this.arrange(this.catalog), "gui.scripts.market.empty.catalog", "gui.scripts.market.empty.catalog.desc");
         }

         StoreManager.IllI1l1l1 var2 = this.entry(this.selected);
         if (var2 != null) {
            this.entryAside(var1, var2);
         } else {
            this.selected = null;
            this.overviewAside(var1);
         }
      }
   }

   private static String initial(String var0) {
      if (var0 != null) {
         for (int var1 = 0; var1 < var0.length(); var1++) {
            char var2 = var0.charAt(var1);
            if (Character.isLetterOrDigit(var2)) {
               return String.valueOf(var2).toUpperCase(Locale.ROOT);
            }
         }
      }

      return "?";
   }

   boolean clickRedeem(double var1, double var3) {
      MojangApi var5 = this.redeem.bounds();
      boolean var6 = var5 != null && var5.contains(var1, var3);
      this.redeem.setFocused(var6);
      if (this.redeemButton != null && this.redeemButton.contains(var1, var3)) {
         this.panel.pressFx.press("redeem", var1, var3);
         this.doRedeem();
         return true;
      } else {
         return var6;
      }
   }

   private void entries(lIIl11l111lIIl1ll var1, List<StoreManager.IllI1l1l1> var2, String var3, String var4) {
      if (var2.isEmpty()) {
         this.empty(var3, var4);
      } else {
         int var5 = 1;

         for (StoreManager.IllI1l1l1 var7 : var2) {
            UUID var8 = var7.llIllll1I1I11IIII1II11Il();
            this.panel.custom(40.0F, this.panel.entering(var5++, (var3x, var4x, var5x, var6, var7x, var8x, var9, var10) -> {
               StoreManager.IllI1l1l1 var11 = this.entry(var8);
               if (var11 != null) {
                  this.renderEntry(var3x, var4x, var5x, var6, var7x, var8x, var9, var10, var1, var11);
               }
            }), () -> {
               StoreManager.IllI1l1l1 var3x = this.entry(var8);
               if (var3x != null) {
                  if (Boolean.TRUE.equals(this.pillHover.get(var8))) {
                     this.pressedAt.put(var8, System.currentTimeMillis());
                     this.primary(var1, var3x);
                  } else {
                     this.selected = var8.equals(this.selected) ? null : var8;
                     if (this.selected != null && var3x.mine_R1()) {
                        this.loadCodes(var3x);
                     }

                     this.panel.invalidate();
                  }
               }
            }, () -> var8.equals(this.selected), () -> {
               this.selected = var8;
               this.panel.invalidate();
            });
         }
      }
   }

   void publishSection(lIIl11l111lIIl1ll var1) {
      this.panel.asideCaption("gui.scripts.market.caption.publish");
      this.chips(this.publishVisibility, () -> this.publishVis, var1x -> this.publishVis = var1x);
      ArrayList var2 = new ArrayList();

      for (IllI1l1l1 var4 : var1.IIlIIll11ll1l11Il1l1I()) {
         lIlI1I111IIlI11I1I1l.IllI1l1l1 var5 = lIlI1I111IIlI11I1I1l.lIl11I1111lIll1lIll(var4);
         if (var5 == null || var5.mine()) {
            var2.add(var4);
         }
      }

      if (var2.isEmpty()) {
         this.panel.paragraph(t("gui.scripts.market.publish.none"), true);
      }

      for (IllI1l1l1 var7 : var2) {
         this.panel
            .asideCustom(
               24.0F,
               (var2x, var3, var4x, var5x, var6, var7x, var8, var9) -> this.renderCandidate(var2x, var3, var4x, var5x, var6, var7x, var8, var9, var7),
               () -> this.publish(var1, var7, this.publishVis),
               null
            );
      }

      if (this.view == 0) {
         this.statusRow();
      }
   }

   private void changeVisibility(StoreManager.IllI1l1l1 var1, int var2) {
      StoreManager var3 = store();
      if (var3 != null) {
         boolean var4 = "PUBLIC".equals(VISIBILITY[var2])
            && !isConfig(var1)
            && !StoreManager.l1I1IlllIlI(var1.llIllll1I1I11IIII1II11Il()).lII1l1lll1();
         (var4
               ? var3.II1Il11l111II11IIl(var1.llIllll1I1I11IIII1II11Il(), 0)
               : var3.II1Il11l111II11IIl(var1.llIllll1I1I11IIII1II11Il(), null, null, VISIBILITY[var2]))
            .whenComplete((var2x, var3x) -> {
               if (var3x != null) {
                  this.report(reason(var3x), true);
               } else {
                  this.replace(var2x);
                  this.report(t(var4 ? "gui.market.report.review" : "gui.scripts.market.status.visibility"), false);
                  MinecraftClient.getInstance().execute(this.panel::invalidate);
               }
            });
      }
   }

   private void empty(String var1, String var2) {
      if (this.loading.get() > 0) {
         this.skeleton(4);
      } else {
         this.panel.custom(76.0F, (var3, var4, var5, var6, var7, var8, var9, var10) -> {
            Font var11 = Fonts.NEW_SEMIBOLD.getFont(5.6F);
            Font var12 = Fonts.NEW_REGULAR.getFont(4.4F);
            float var13 = var7 + 16.0F;
            String var14 = t(this.loading.get() > 0 ? "gui.scripts.market.loading" : var1);
            var3.drawText(var11, var14, var6 + (var8 - var11.width(var14)) / 2.0F, var13, var10.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var9));
            List var15 = SectionPanel.wrapText(t(var2), var12, var8 - 48.0F, 3);
            float var16 = var13 + var11.height() + 6.0F;

            for (String var18 : var15) {
               var3.drawText(var12, var18, var6 + (var8 - var12.width(var18)) / 2.0F, var16, var10.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var9));
               var16 += var12.height() + 2.0F;
            }
         });
      }
   }

   void doRedeem() {
      String var1 = this.redeem.get();
      StoreManager var2 = store();
      if (!var1.isEmpty() && var2 != null) {
         var2.I1lIl1II11ll111l1lI1Il(var1).whenComplete((var1x, var2x) -> {
            if (var2x != null) {
               this.report(reason(var2x), true);
            } else {
               MinecraftClient.getInstance().execute(() -> {
                  this.redeem.set("");
                  this.report(t("gui.scripts.market.status.redeemed").replace("{n}", var1x.name()), false);
                  this.view = 2;
                  this.category = isConfig(var1x) ? 2 : 1;
                  this.selected = var1x.llIllll1I1I11IIII1II11Il();
                  this.fetch(true);
                  this.panel.invalidate();
               });
            }
         });
      }
   }

   public void lambda$configAside$20(StoreManager.IllI1l1l1 var1, List var2, Throwable var3) {
   }

   StoreManager.IllI1l1l1 updateFor(lIIl11l111lIIl1ll var1, IllI1l1l1 var2) {
      UUID var3 = this.idOf(var2);
      StoreManager.IllI1l1l1 var4 = this.entry(var3);
      return var4 != null && !this.busy.contains(var3) && lIlI1I111IIlI11I1I1l.II1Il11l111II11IIl(var1, var4) ? var4 : null;
   }

   void updateAll(lIIl11l111lIIl1ll var1) {
      for (IllI1l1l1 var3 : new ArrayList<>(var1.IIlIIll11ll1l11Il1l1I())) {
         this.update(var1, var3);
      }
   }

   private boolean inCategory(StoreManager.IllI1l1l1 var1) {
      return switch (this.category) {
         case 1 -> !isConfig(var1);
         case 2 -> isConfig(var1);
         default -> true;
      };
   }

   static void cloudAvatar(
      Animation var0,
      StoreManager.IllI1l1l1 var1,
      String var2,
      Color var3,
      float var4,
      float var5,
      float var6,
      float var7
   ) {
      Identifier var8 = var1 != null && var1.hasPreview() ? CloudPreviewTextureCache.get(var1.llIllll1I1I11IIII1II11Il(), var1.lIllIlIIlIlIl1I()) : null;
      if (var8 != null) {
         var0.drawRoundedTexture(var8, var4, var5, var6, var6, II1Il11l111II11IIl.RenderScreenEvent(var6 * 0.3F), Color.Sa.I1lllIIlIlll(var7));
      } else {
         letterAvatar(var0, var3, var2, var4, var5, var6, var7);
      }
   }

   static void drawCard(
      Animation var0, ZenithStyle var1, MojangApi var2, float var3, float var4, float var5, Color var6, float var7
   ) {
      ScriptsSectionPanel.card(var0, var1, var2.WeatherRenderer(), var2.WeatherPresets(), var2.width(), var2.height(), Math.max(var3, var4 * 0.6F), var7);
      II1Il11l111II11IIl var8 = II1Il11l111II11IIl.RenderScreenEvent(GuiStyle.ROUND.intValue() * 0.7F);
      Color var9 = var1.getPrimaryColor().lI11lIl11Il11111llll();
      if (var3 > 0.01F) {
         Color var10 = var6.CosmeticsCatalog(0.09F * var3 * var7);
         Color var11 = var6.CosmeticsCatalog(0.0F);
         var0.drawRoundedRect(
            var2.WeatherRenderer(),
            var2.WeatherPresets(),
            var2.width(),
            var2.height(),
            var8,
            org.zenith.utility.render.display.base.lIIl11l111lIIl1ll.II1Il11l111II11IIl(var10, var10, var11, var11)
         );
      }

      if (var4 > 0.01F) {
         var0.drawRoundedBorder(
            var2.WeatherRenderer(), var2.WeatherPresets(), var2.width(), var2.height(), 0.25F, var8, var9.I1lllIIlIlll(var7 * 0.7F * var4)
         );
      }

      if (var5 > 0.01F) {
         var0.drawRoundedRect(
            var2.WeatherRenderer(),
            var2.WeatherPresets(),
            var2.width(),
            var2.height(),
            var8,
            var9.CosmeticsCatalog(0.16F * var5).I1lllIIlIlll(var7)
         );
      }
   }

   private void entryAside(lIIl11l111lIIl1ll var1, StoreManager.IllI1l1l1 var2) {
      if (isConfig(var2)) {
         this.configAside(var2);
      } else {
         this.header(var2);
         if (!var2.description().isBlank()) {
            this.panel.paragraph(var2.description(), true);
         }

         IllI1l1l1 var3 = this.installed.get(var2.llIllll1I1I11IIII1II11Il());
         boolean var4 = var3 != null && lIlI1I111IIlI11I1I1l.II1Il11l111II11IIl(var1, var2);
         this.panel.asideCaption("gui.scripts.caption.actions");
         if (this.needsPurchase(var2)) {
            this.panel
               .asideAction(
                  "gui.market.buy.action",
                  MenuGlyph.STORAGE,
                  () -> StoreManager.l1I1IlllIlI(var2.llIllll1I1I11IIII1II11Il()).I11lIIl1I1() + " ₽",
                  () -> this.buy(var2),
                  "gui.market.buy.desc"
               );
         }

         String var5 = var3 == null
            ? (var2.mine_R1() ? "gui.scripts.market.download" : "gui.scripts.market.install")
            : (var4 ? "gui.scripts.market.update" : "gui.scripts.market.open");
         this.panel
            .asideAction(
               var5,
               MenuGlyph.CLOUD,
               () -> this.busy.contains(var2.llIllll1I1I11IIII1II11Il()) ? t("gui.scripts.market.busy") : "",
               () -> this.primary(var1, var2),
               "gui.scripts.market.primary.desc"
            );
         if (var3 != null && !var4) {
            this.panel
               .asideAction("gui.scripts.market.reinstall", MenuGlyph.RESET, () -> "", () -> this.install(var1, var2), "gui.scripts.market.reinstall.desc");
         }

         if (!var2.mine_R1()) {
            this.panel
               .asideAction(
                  "gui.scripts.market.like",
                  MenuGlyph.HEART,
                  () -> (this.entry(var2.llIllll1I1I11IIII1II11Il()) != null && this.entry(var2.llIllll1I1I11IIII1II11Il()).lIl1I1I1l1Il() ? "♥ " : "")
                     + this.likesOf(var2),
                  () -> this.like(var2),
                  "gui.scripts.market.like.desc"
               );
         }

         if (var3 != null) {
            this.panel
               .asideAction(
                  "gui.scripts.market.uninstall",
                  MenuGlyph.CLOSE,
                  () -> this.armed.equals("uninstall:" + var2.llIllll1I1I11IIII1II11Il()) ? t("gui.scripts.market.again") : "",
                  () -> {
                     if (this.armed("uninstall:" + var2.llIllll1I1I11IIII1II11Il())) {
                        this.uninstall(var1, var3);
                     }
                  },
                  "gui.scripts.market.uninstall.desc"
               );
         }

         this.panel.asideCaption("gui.scripts.market.caption.about");
         this.panel
            .asideInfo(
               "gui.scripts.market.info.author",
               () -> var2.I11llllI1I1lII1Ill1().isBlank() ? "?" : var2.I11llllI1I1lII1Ill1(),
               "gui.scripts.market.info.author.desc"
            );
         this.panel.asideInfo("gui.scripts.market.info.revision", () -> "#" + var2.lI11lIlllIIlIIl1IlIll1II1(), "gui.scripts.market.info.revision.desc");
         this.panel.asideInfo("gui.scripts.market.info.size", () -> size(var2.II1lIIlIII1()), "gui.scripts.market.info.size.desc");
         this.panel.asideInfo("gui.scripts.market.info.updated", () -> ScriptsSectionPanel.ago(var2.Il11lIII1l1lI()), "gui.scripts.market.info.updated.desc");
         String var6 = lIlI1I111IIlI11I1I1l.l1I1IlllIlI(var2).II111lIIll1Ill1IlI1();
         if (!var6.isBlank() && (var6.startsWith("https://") || var6.startsWith("http://"))) {
            this.panel
               .asideAction("gui.scripts.market.link", MenuGlyph.NETWORK, () -> "", () -> Util.getOperatingSystem().open(var6), "gui.scripts.market.link.desc");
         }

         if (var2.mine_R1()) {
            this.panel.asideCaption("gui.scripts.market.caption.publication");
            this.panel
               .asideInfo(
                  "gui.market.caption.publish",
                  () -> this.marketLabel(this.entry(var2.llIllll1I1I11IIII1II11Il()) == null ? var2 : this.entry(var2.llIllll1I1I11IIII1II11Il())),
                  "gui.market.status.desc"
               );
            this.chips(
               this.entryVisibility,
               () -> visibilityIndex(
                  this.entry(var2.llIllll1I1I11IIII1II11Il()) == null ? var2.ll1I1lI1l11ll() : this.entry(var2.llIllll1I1I11IIII1II11Il()).ll1I1lI1l11ll()
               ),
               var2x -> this.changeVisibility(var2, var2x)
            );
            if (var3 != null) {
               this.panel
                  .asideAction(
                     "gui.scripts.market.push",
                     MenuGlyph.CLOUD,
                     () -> this.publishing.contains(var3.getId()) ? t("gui.scripts.market.busy") : "",
                     () -> this.publish(var1, var3, visibilityIndex(var2.ll1I1lI1l11ll())),
                     "gui.scripts.market.push.desc"
                  );
            }

            this.panel
               .asideAction(
                  "gui.scripts.market.codes.create",
                  MenuGlyph.KEY,
                  () -> String.valueOf(this.codes.getOrDefault(var2.llIllll1I1I11IIII1II11Il(), List.of()).size()),
                  () -> this.createCode(var2),
                  "gui.scripts.market.codes.create.desc"
               );

            for (StoreManager.II1Il11l111II11IIl var8 : this.codes.getOrDefault(var2.llIllll1I1I11IIII1II11Il(), List.of())) {
               this.panel
                  .asideCustom(
                     12.0F,
                     (var1x, var2x, var3x, var4x, var5x, var6x, var7, var8x) -> {
                        Font var9 = Fonts.NEW_MEDIUM.getFont(4.4F);
                        boolean var10 = new MojangApi(var4x, var5x, var6x, 12.0F).contains(var2x, var3x);
                        Color var11 = "ACTIVE".equalsIgnoreCase(var8.l1II1IlIlIlIlI11I1())
                           ? var8x.getTextSecondary().lI11lIl11Il11111llll()
                           : var8x.getTextTertiary().lI11lIl11Il11111llll();
                        var1x.drawText(
                           var9,
                           var8.Ill1lI1l1IlI1ll1llll().isBlank() ? "••••••" : var8.Ill1lI1l1IlI1ll1llll(),
                           var4x + 8.0F,
                           var5x + 3.0F,
                           (var10 ? var8x.getTextEnable().lI11lIl11Il11111llll() : var11).I1lllIIlIlll(var7)
                        );
                        String var12 = var8.l1II1IlIlIlIlI11I1().toLowerCase(Locale.ROOT);
                        var1x.drawText(
                           var9,
                           var12,
                           var4x + var6x - 8.0F - var9.width(var12),
                           var5x + 3.0F,
                           var8x.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var7)
                        );
                        if (var10) {
                           HoverInfo.request(t("gui.scripts.market.codes"), t("gui.scripts.market.codes.row"));
                        }
                     },
                     () -> {
                        if (!var8.Ill1lI1l1IlI1ll1llll().isBlank()) {
                           MinecraftClient.getInstance().keyboard.setClipboard(var8.Ill1lI1l1IlI1ll1llll());
                           this.report(t("gui.scripts.market.status.copied"), false);
                        }
                     },
                     null,
                     () -> this.revokeCode(var2, var8)
                  );
            }

            this.panel
               .asideAction(
                  "gui.scripts.market.unpublish",
                  MenuGlyph.CLOSE,
                  () -> this.armed.equals("delete:" + var2.llIllll1I1I11IIII1II11Il()) ? t("gui.scripts.market.again") : "",
                  () -> {
                     if (this.armed("delete:" + var2.llIllll1I1I11IIII1II11Il())) {
                        this.unpublish(var1, var2);
                     }
                  },
                  "gui.scripts.market.unpublish.desc"
               );
         }

         this.statusRow();
         this.panel.asideAction("gui.scripts.market.back", MenuGlyph.RESET, () -> "", () -> {
            this.selected = null;
            this.panel.invalidate();
         }, "gui.scripts.market.back.desc");
      }
   }

   private StoreManager.IllI1l1l1 entry(UUID var1) {
      if (var1 == null) {
         return null;
      }

      for (List var3 : List.of(this.mine, this.library, this.catalog)) {
         for (StoreManager.IllI1l1l1 var5 : var3) {
            if (var5.llIllll1I1I11IIII1II11Il().equals(var1)) {
               return var5;
            }
         }
      }

      return null;
   }

   private String pillText(StoreManager.IllI1l1l1 var1, boolean var2, boolean var3) {
      if (this.busy.contains(var1.llIllll1I1I11IIII1II11Il())) {
         return t("gui.scripts.market.busy");
      } else if (this.needsPurchase(var1)) {
         return t("gui.market.buy").replace("{p}", String.valueOf(StoreManager.l1I1IlllIlI(var1.llIllll1I1I11IIII1II11Il()).I11lIIl1I1()));
      } else if (isConfig(var1)) {
         return t(var2 ? "gui.market.config.redownload" : "gui.market.config.download");
      } else {
         IllI1l1l1 var4 = this.installed.get(var1.llIllll1I1I11IIII1II11Il());
         if (var4 == null) {
            return t(var1.mine_R1() ? "gui.scripts.market.download" : "gui.scripts.market.install");
         } else {
            return var3 ? t("gui.scripts.market.update") : t("gui.scripts.market.open");
         }
      }
   }

   private void accept(List<StoreManager.IllI1l1l1> var1, String var2, List<StoreManager.IllI1l1l1> var3, Throwable var4) {
      this.loading.updateAndGet(var0 -> Math.max(0, var0 - 1));
      if (var4 != null) {
         this.report(t("gui.scripts.market.status.offline") + " " + reason(var4), true);
      } else {
         ArrayList var5 = new ArrayList();

         for (StoreManager.IllI1l1l1 var7 : var3) {
            if (isConfig(var7) || lIlI1I111IIlI11I1I1l.IllI1l1l1(var7)) {
               var5.add(var7);
            }
         }

         synchronized (var1) {
            var1.removeIf(var1x -> var2.equalsIgnoreCase(var1x.kind()));
            var1.addAll(var5);
         }

         this.revision.incrementAndGet();
      }
   }

   public static final class CardLines {
      private final float title;
      private final float note;
      private final float meta;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      CardLines(float var1, float var2, float var3) {
         this.title = var1;
         this.note = var2;
         this.meta = var3;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.title, this.note, this.meta);
      }

      @Override
      public final String toString() {
         return "CardLines[" + "title=" + this.title + ", " + "note=" + this.note + ", " + "meta=" + this.meta + "]";
      }
   }

   public static final class Presence {
      private final String name;
      private final boolean present;
      private final long checkedAt;
      private static final int __avt = 23070;

      private Presence(String var1, boolean var2, long var3) {
         this.name = var1;
         this.present = var2;
         this.checkedAt = var3;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.name, this.present, this.checkedAt);
      }

      @Override
      public final String toString() {
         return "Presence[" + "name=" + this.name + ", " + "present=" + this.present + ", " + "checkedAt=" + this.checkedAt + "]";
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
