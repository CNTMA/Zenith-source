package org.zenith.client.screens.nlgui.panel.tools;

import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import org.zenith.Color;
import org.zenith.I1lIIIl1l11II1l1l11lIIIIl11ll;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.II1lI1IlII1l1ll1;
import org.zenith.l11Il1IlIl1l;
import org.zenith.l1IlIII1I1l11l1l11;
import org.zenith.BooleanSetting;
import org.zenith.lI11ll1II111;
import org.zenith.ll1111Il1l1l1lII111;
import org.zenith.ll1I1Il1111lIIIl;
import org.zenith.ll1lIlI11I1l11lll1ll;
import org.zenith.llll1lI1lIll1Il11IIII11I1l;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.modules.impl.misc.AutoCraft;
import org.zenith.client.screens.nlgui.HoverInfo;
import org.zenith.client.screens.nlgui.MenuGlyph;
import org.zenith.client.screens.nlgui.elements.ChipStrip;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.Animation;
import org.zenith.utility.render.display.base.MojangApi;

public class AutoCraftToolPanel extends ToolTab {
   private static final int FILTER_SERVER = 0;
   private static final int FILTER_ALL = 1;
   private static final int FILTER_AVAILABLE = 2;
   private static final int[] AMOUNTS = new int[]{0, 1, 16, 64};
   private static final float HERO_HEIGHT = 92.0F;
   private static final float CELL = 15.0F;
   private static final float CELL_GAP = 2.0F;
   private static final float CELL_ICON = 11.0F;
   private static final float RESULT = 28.0F;
   private static final float RESULT_ICON = 18.0F;
   private static final float BUTTON_HEIGHT = 22.0F;
   private static final float LIST_HEAD = 20.0F;
   private static final float RECIPE_ROW = 25.0F;
   private static final float STAT_HEIGHT = 32.0F;
   private static final float SOURCE_ROW = 28.0F;
   private static final float STEP_ROW = 20.0F;
   private static final float TOGGLE_ROW = 22.0F;
   private static final long PROBE_DELAY_MS = 400L;
   private static final int PREVIEW_CAP = 256;
   private static final int COMPONENT_CHECKS_PER_TICK = 24;
   private final ChipStrip filterStrip = new ChipStrip("gui.tools.craft.filter.server", "gui.tools.craft.filter.all", "gui.tools.craft.filter.available");
   private final ChipStrip amountStrip = new ChipStrip("∞", "1", "16", "64");
   private final Map<String, String> summaries = new HashMap<>();
   private int filter = 0;
   private int recipeCount;
   private int planFrom = 3;
   private int recipesFrom = 3;
   private MojangApi filterBounds;
   private MojangApi amountBounds;
   private MojangApi buttonBounds;
   private String contentSignature = "";
   private String shownRecipe = "";
   private llll1lI1lIll1Il11IIII11I1l pool = new llll1lI1lIll1Il11IIII11I1l();
   private llll1lI1lIll1Il11IIII11I1l inventory = new llll1lI1lIll1Il11IIII11I1l();
   private ll1lIlI11I1l11lll1ll preview;
   private int previewDirect;
   private final Map<String, Integer> direct = new HashMap<>();
   private final Set<String> viaComponents = new HashSet<>();
   private final List<l1IlIII1I1l11l1l11> componentQueue = new ArrayList<>();
   private int poolHash;
   private int availabilityVersion;
   private long probedAt;
   private static final int __avt = __aetherealVaultGate();

   private static String statTile(String var0) {
      return null;
   }

   private void selectRecipe(AutoCraft var1, l1IlIII1I1l11l1l11 var2) {
      if (!var2.key().equals(var1.l1l111l111llllll1ll1l1111ll1())) {
         var1.KeybindSetting(var2.key());
         II1Il11l111II11IIl.l1I1IlllIlI().lIIll1llIll11I11Il().llI1llllIllIlll1l1lI11lIIIl();
         this.probedAt = 0L;
         this.resetAsideScroll();
         this.replayAsideFrom(this.planFrom);
         this.invalidate();
      }
   }

   private void toggle(String var1, String var2, BooleanSetting var3, int var4) {
      this.asideCustom(
         22.0F,
         this.entering(
            var4,
            (var4x, var5, var6, var7, var8, var9, var10, var11) -> {
               MojangApi var12 = new MojangApi(var7 + 8.0F, var8 + 1.0F, var9 - 16.0F, 19.0F);
               boolean var13 = var12.contains(var5, var6);
               float var14 = this.hot("tg:" + var1, var13);
               card(var4x, var11, var12.WeatherRenderer(), var12.WeatherPresets(), var12.width(), var12.height(), var14, var10);
               float var15 = 14.0F;
               float var16 = 7.5F;
               float var17 = var12.WeatherRenderer() + var12.width() - 6.0F - var15;
               this.drawSwitch(
                  var4x, var1, var17, var12.WeatherPresets() + (var12.height() - var16) / 2.0F, var15, var16, var3.isEnabled(), var10, var11
               );
               Font var18 = Fonts.NEW_MEDIUM.getFont(5.01F);
               var4x.drawText(
                  var18,
                  var18.clip(t(var1), var17 - var12.WeatherRenderer() - 12.0F),
                  var12.WeatherRenderer() + 7.0F,
                  var12.WeatherPresets() + (var12.height() - var18.height()) / 2.0F,
                  var11.getTextSecondary()
                     .lI11lIl11Il11111llll()
                     .IllI1l1l1(var11.getTextEnable().lI11lIl11Il11111llll(), var14 * 0.7F + (var3.isEnabled() ? 0.3F : 0.0F))
                     .I1lllIIlIlll(var10)
               );
               if (var13) {
                  HoverInfo.request(t(var1), t(var2));
               }
            }
         ),
         () -> {
            var3.toggle();
            II1Il11l111II11IIl.l1I1IlllIlI().lIIll1llIll11I11Il().llI1llllIllIlll1l1lI11lIIIl();
            this.probedAt = 0L;
            this.invalidate();
         },
         null
      );
   }

   @Override
   protected String headerTitle() {
      if (__avt == 23070) {
         return "Crafter";
      } else {
         throw new IllegalStateException();
      }
   }

   private void renderListHead(Animation var1, int var2, int var3, float var4, float var5, float var6, float var7, ZenithStyle var8) {
      Font var9 = Fonts.NEW_MEDIUM.getFont(4.0F);
      float var10 = var5 + (20.0F - var9.height()) / 2.0F;
      String var11 = t("gui.tools.craft.caption.presets");
      caption(var1, var8, var11, var4 + 8.0F, var10, var7);
      String var12 = this.searchQuery();
      String var13 = var12.isEmpty() ? String.valueOf(this.recipeCount) : this.recipeCount + "  «" + var12 + "»";
      float var14 = var4 + 8.0F + var9.width(HoverInfo.spaced(var11.toUpperCase(Locale.ROOT))) + 5.0F;
      float var15 = this.filterStrip.width();
      float var16 = var4 + var6 - 8.0F - var15;
      var1.drawText(var9, var9.clip(var13, var16 - var14 - 6.0F), var14, var10, var8.getTextSecondary().lI11lIl11Il11111llll().I1lllIIlIlll(var7));
      float var17 = var5 + 4.5F;
      this.filterBounds = new MojangApi(var16, var17, var15, 11.0F);
      this.filterStrip.render(var1, var2, var3, var16, var17, var15 + 1.0F, this.filter, var7, var8);
      if (this.filterStrip.hovered() >= 0) {
         HoverInfo.request(this.filterStrip.label(this.filterStrip.hovered()), t("gui.tools.craft.filter.desc"));
      }
   }

   @Override
   public boolean onMouseClicked(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      MojangApi var6 = this.mainViewport();
      if (var6 != null && var6.contains(var1, var3) && var5 == ll1111Il1l1l1lII111.vZ) {
         if (this.buttonBounds != null && this.buttonBounds.contains(var1, var3)) {
            this.pressButton("start", var1, var3);
            module().toggle();
            II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
            this.invalidate();
            return true;
         }

         if (this.amountBounds != null && this.amountBounds.contains(var1, var3)) {
            int var7 = this.amountStrip.hovered();
            if (var7 >= 0) {
               module().lIlIlI1l1IIl(AMOUNTS[var7]);
               II1Il11l111II11IIl.l1I1IlllIlI().lIIll1llIll11I11Il().llI1llllIllIlll1l1lI11lIIIl();
               II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
               return true;
            }
         }

         if (this.filterBounds != null && this.filterBounds.contains(var1, var3)) {
            int var8 = this.filterStrip.hovered();
            if (var8 >= 0) {
               if (var8 != this.filter) {
                  this.filter = var8;
                  this.resetScroll();
                  this.replayMainFrom(this.recipesFrom);
                  this.invalidate();
               }

               II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
               return true;
            }
         }
      }

      return super.onMouseClicked(var1, var3, var5);
   }

   private void renderControls(Animation var1, int var2, int var3, float var4, float var5, float var6, float var7, ZenithStyle var8) {
      AutoCraft var9 = module();
      boolean var10 = var9.isEnabled();
      boolean var11 = var9.IIll11lI1IlII11l1l1I1lI1() != null || var10;
      float var12 = this.amountStrip.width();
      float var13 = var6 - 16.0F - var12 - 8.0F;
      MojangApi var14 = new MojangApi(var4 + 8.0F, var5 + 4.0F, var13, 22.0F);
      this.buttonBounds = var11 ? var14 : null;
      String var15 = t(var11 ? (var10 ? "gui.tools.craft.stop" : "gui.tools.craft.start") : "gui.tools.craft.start.disabled");
      boolean var16 = this.button(var1, var8, "start", var14, var10 ? MenuGlyph.CLOSE : MenuGlyph.CRAFT, var15, var10 ? 2 : 1, var11, var2, var3, var7);
      if (var10) {
         this.shimmer(var1, var14, DANGER, var7);
      }

      if (var16) {
         HoverInfo.request(var15, t(var10 ? "gui.tools.craft.stop.desc" : "gui.tools.craft.start.desc"));
      }

      float var17 = var14.WeatherRenderer() + var14.width() + 8.0F;
      float var18 = var5 + 4.0F + 5.5F;
      this.amountBounds = new MojangApi(var17, var18, var12, 11.0F);
      this.amountStrip.render(var1, var2, var3, var17, var18, var12 + 1.0F, amountIndex(var9.I1IlI1ll1I()), var7, var8);
      if (this.amountStrip.hovered() >= 0) {
         HoverInfo.request(t("gui.tools.craft.amount"), t("gui.tools.craft.amount.desc"));
      }
   }

   private Color stateColor(AutoCraftToolPanel.Readiness var1, ZenithStyle var2) {
      if (module().isEnabled()) {
         return var2.getPrimaryColor().lI11lIl11Il11111llll();
      }

      return switch (var1) {
         case NO_RECIPE -> var2.getTextTertiary().lI11lIl11Il11111llll();
         default -> DANGER;
         case NEEDS_SCAN, FROM_CHESTS -> var2.getPrimaryColor().lI11lIl11Il11111llll();
         case COMPONENTS -> WARN;
         case READY -> OK;
      };
   }

   @Override
   protected MenuGlyph headerIcon() {
      return MenuGlyph.CRAFT;
   }

   boolean lambda$buildAside$8(Object var1) {
      return false;
   }

   private void miniEmpty(Animation var1, ZenithStyle var2, float var3, float var4, float var5, float var6, String var7, float var8) {
      card(var1, var2, var3, var4, var5, var6, 0.0F, var8);

      for (int var9 = 0; var9 < 2; var9++) {
         float var10 = var4 + 7.0F + var9 * 13.0F;
         skeleton(var1, var2, var3 + 6.0F, var10, 10.0F, 10.0F, var9, var8 * 0.8F);
         skeleton(var1, var2, var3 + 21.0F, var10 + 1.5F, (var5 - 30.0F) * (var9 == 0 ? 0.7F : 0.5F), 3.0F, var9, var8 * 0.8F);
         skeleton(var1, var2, var3 + 21.0F, var10 + 6.5F, (var5 - 30.0F) * 0.9F, 2.0F, var9 + 1, var8 * 0.6F);
      }

      Font var11 = Fonts.NEW_REGULAR.getFont(4.3F);
      String var12 = var11.clip(var7, var5 - 12.0F);
      var1.drawText(
         var11,
         var12,
         var3 + (var5 - var11.width(var12)) / 2.0F,
         var4 + var6 - var11.height() - 6.0F,
         var2.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var8)
      );
   }

   private static AutoCraft module() {
      if (__avt == 23070) {
         return AutoCraft.I111lllIllI1l;
      } else {
         throw new IllegalStateException();
      }
   }

   private int addRecipe(AutoCraft var1, l1IlIII1I1l11l1l11 var2, int var3) {
      this.custom(
         25.0F,
         this.entering(var3, (var2x, var3x, var4, var5, var6, var7, var8, var9) -> this.renderRecipe(var2x, var3x, var4, var5, var6, var7, var8, var9, var2)),
         () -> this.selectRecipe(var1, var2),
         () -> var2.key().equals(var1.l1l111l111llllll1ll1l1111ll1())
      );
      return var3 + 1;
   }

   private String stateText(AutoCraftToolPanel.Readiness var1) {
      AutoCraft var2 = module();
      if (var2.isEnabled()) {
         String var3 = var2.l1l1ll1IlIIll1I1();
         return var3.isBlank() ? t("gui.tools.craft.state.running") : var3;
      }

      if (var1 == AutoCraftToolPanel.Readiness.NO_RESOURCES && this.preview != null && this.preview.lllI1Il1l11llIllIIllIIlI1() != null) {
         return t("gui.tools.craft.state.missing")
            .replace("{item}", this.preview.lllI1Il1l11llIllIIllIIlI1().label())
            .replace("{n}", String.valueOf(this.preview.llIIIIIlII1l1II1lll1llllIl()));
      }

      return switch (var1) {
         case NO_RECIPE -> t("gui.tools.craft.state.noPreset");
         case NO_WORKBENCH -> t("gui.tools.craft.state.noWorkbench");
         case WORKBENCH_BLOCKED -> t("gui.tools.craft.state.workbenchBlocked");
         case NO_RESOURCES -> t("gui.tools.craft.state.noResources");
         case NEEDS_SCAN -> t("gui.tools.craft.state.needsScan");
         case COMPONENTS -> t("gui.tools.craft.state.components");
         case FROM_CHESTS -> t("gui.tools.craft.state.fromChests");
         case READY -> t("gui.tools.craft.state.ready");
      };
   }

   @Override
   protected String sectionDescription() {
      return "gui.tools.craft.desc";
   }

   private void renderRecipe(
      Animation var1, int var2, int var3, float var4, float var5, float var6, float var7, ZenithStyle var8, l1IlIII1I1l11l1l11 var9
   ) {
      AutoCraft var10 = module();
      MojangApi var11 = new MojangApi(var4 + 8.0F, var5 + 1.0F, var6 - 16.0F, 22.0F);
      boolean var12 = var11.contains(var2, var3);
      boolean var13 = var9.key().equals(var10.l1l111l111llllll1ll1l1111ll1());
      float var14 = this.hot("r:" + var9.key(), var12);
      float var15 = this.hot("rs:" + var9.key(), var13);
      Color var16 = var8.getPrimaryColor().lI11lIl11Il11111llll();
      if (var15 > 0.01F) {
         accentCard(var1, var8, var11.WeatherRenderer(), var11.WeatherPresets(), var11.width(), var11.height(), var14, var7, var16, var15 * 0.75F);
      } else {
         card(var1, var8, var11.WeatherRenderer(), var11.WeatherPresets(), var11.width(), var11.height(), var14, var7);
      }

      float var17 = var11.height() - 6.0F;
      float var18 = var11.WeatherRenderer() + 3.0F;
      float var19 = var11.WeatherPresets() + 3.0F;
      tile(
         var1,
         var8,
         var18,
         var19,
         var17,
         var9.lII1I1l1I11111l1llI1() ? l11Il1IlIl1l.IIl11IlI1ll1I1 : var16,
         var15 * 0.6F + var14 * 0.2F + (var9.lII1I1l1I11111l1llI1() ? 0.15F : 0.0F),
         var7
      );
      float var20 = var14 * 0.8F;
      this.drawItem(var1, var9.lI1lIIl1ll1I1I1lII111IIIIll1I(), var18 + (var17 - 12.0F) / 2.0F, var19 + (var17 - 12.0F) / 2.0F - var20, 12.0F, var7);
      Font var21 = Fonts.NEW_MEDIUM.getFont(5.01F);
      Font var22 = Fonts.NEW_REGULAR.getFont(4.0F);
      Font var23 = Fonts.NEW_MEDIUM.getFont(4.0F);
      float var24 = var11.WeatherRenderer() + var11.width() - 6.0F;
      int var25 = this.direct.getOrDefault(var9.key(), 0);
      String var26 = null;
      Color var27 = OK;
      if (var25 > 0) {
         var26 = "×" + Math.min(var25, 9999);
      } else if (this.viaComponents.contains(var9.key())) {
         var26 = t("gui.tools.craft.list.components");
         var27 = WARN;
      }

      if (var26 != null) {
         float var28 = pillWidth(var23, var26);
         pill(var1, var23, var24 - var28, var11.WeatherPresets() + (var11.height() - var23.height() - 3.6F) / 2.0F, var26, var27, var7);
         var24 -= var28 + 5.0F;
      }

      if (var9.lII1I1l1I11111l1llI1()) {
         String var31 = t("gui.tools.craft.badge.server");
         float var29 = pillWidth(var23, var31);
         pill(
            var1,
            var23,
            var24 - var29,
            var11.WeatherPresets() + (var11.height() - var23.height() - 3.6F) / 2.0F,
            var31,
            l11Il1IlIl1l.IIl11IlI1ll1I1,
            var7
         );
         var24 -= var29 + 5.0F;
      }

      float var32 = var18 + var17 + 6.0F;
      float var33 = var24 - var32;
      String var30 = var9.lIl11Ill1111111l1llII11lllI() > 1 ? var9.name() + " ×" + var9.lIl11Ill1111111l1llII11lllI() : var9.name();
      var1.drawText(
         var21,
         var21.clip(var30, var33),
         var32,
         var11.WeatherPresets() + 4.0F,
         var8.getTextSecondary()
            .lI11lIl11Il11111llll()
            .IllI1l1l1(var8.getTextEnable().lI11lIl11Il11111llll(), Math.max(var15, var14 * 0.7F))
            .I1lllIIlIlll(var7)
      );
      var1.drawText(
         var22,
         var22.clip(this.summary(var9), var33),
         var32,
         var11.WeatherPresets() + 6.0F + var21.height(),
         var8.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var7)
      );
      if (var12) {
         HoverInfo.request(var9.name(), t("gui.tools.craft.preset.desc"));
      }
   }

   @Override
   public void render(Animation var1, int var2, int var3, float var4, float var5, float var6) {
      this.buttonBounds = null;
      this.filterBounds = null;
      this.amountBounds = null;
      super.render(var1, var2, var3, var4, var5, var6);
   }

   private void renderStep(
      Animation var1,
      int var2,
      int var3,
      float var4,
      float var5,
      float var6,
      float var7,
      ZenithStyle var8,
      ll1lIlI11I1l11lll1ll.II1Il11l111II11IIl var9
   ) {
      MojangApi var10 = new MojangApi(var4 + 8.0F + 6.0F, var5 + 1.0F, var6 - 16.0F - 6.0F, 17.0F);
      boolean var11 = var10.contains(var2, var3);
      card(
         var1, var8, var10.WeatherRenderer(), var10.WeatherPresets(), var10.width(), var10.height(), this.hot("step:" + var9.recipe().key(), var11), var7
      );
      var1.drawRect(var10.WeatherRenderer() - 4.0F, var10.WeatherPresets() + 3.0F, 1.0F, var10.height() - 6.0F, WARN.I1lllIIlIlll(var7 * 0.8F));
      this.drawItem(
         var1,
         var9.recipe().lI1lIIl1ll1I1I1lII111IIIIll1I(),
         var10.WeatherRenderer() + 4.0F,
         var10.WeatherPresets() + (var10.height() - 10.0F) / 2.0F,
         10.0F,
         var7
      );
      Font var12 = Fonts.NEW_MEDIUM.getFont(4.5F);
      String var13 = t("gui.tools.craft.plan.craft") + " " + var9.recipe().name() + " ×" + var9.IlIlI1ll1IIII();
      var1.drawText(
         var12,
         var12.clip(var13, var10.width() - 22.0F),
         var10.WeatherRenderer() + 18.0F,
         var10.WeatherPresets() + (var10.height() - var12.height()) / 2.0F,
         WARN.IllI1l1l1(var8.getTextEnable().lI11lIl11Il11111llll(), 0.35F).I1lllIIlIlll(var7)
      );
      if (var11) {
         HoverInfo.request(var9.recipe().name(), t("gui.tools.craft.plan.desc"));
      }
   }

   private void buildRecipes(AutoCraft var1) {
      String var2 = this.searchQuery();
      List var3 = var1.I111l11lIl1llIIl1IlI1I1lII1();
      ArrayList var4 = new ArrayList();

      for (l1IlIII1I1l11l1l11 var6 : var3) {
         if ((this.filter != 0 || var6.lII1I1l1I11111l1llI1()) && (this.filter != 2 || this.available(var6))) {
            int var7 = II1lI1IlII1l1ll1.l1I1IlllIlI(var6, var2);
            if (var7 >= 0) {
               var4.add(new AutoCraftToolPanel.Found(var6, var7));
            }
         }
      }

      this.recipeCount = var4.size();
      if (var4.isEmpty()) {
         String var11;
         String var15;
         if (var3.isEmpty()) {
            var11 = "gui.tools.craft.none";
            var15 = "gui.tools.craft.none.desc";
         } else if (!var2.isEmpty()) {
            var11 = "gui.tools.craft.noneFound";
            var15 = this.filter == 1 ? "gui.tools.craft.noneFound.desc" : "gui.tools.craft.noneFound.filter";
         } else if (this.filter == 0) {
            var11 = "gui.tools.craft.noneServer";
            var15 = "gui.tools.craft.noneServer.desc";
         } else {
            var11 = "gui.tools.craft.noneCraftable";
            var15 = "gui.tools.craft.noneCraftable.desc";
         }

         this.custom(
            76.0F,
            this.entering(
               3,
               (var3x, var4x, var5, var6x, var7x, var8x, var9x, var10x) -> this.emptyCard(
                  var3x, var10x, var6x + 8.0F, var7x + 2.0F, var8x - 16.0F, 70.0F, MenuGlyph.CRAFT, capitalize(t(var11)), t(var15), var9x
               )
            )
         );
      } else {
         int var10 = 3;
         if (!var2.isEmpty()) {
            var4.sort(
               Comparator.comparingInt(AutoCraftToolPanel.Found::score)
                  .thenComparing(var0 -> !var0.recipe().lII1I1l1I11111l1llI1())
                  .thenComparing(var0 -> var0.recipe().I1IIIlIIl1IllIlll1lIlllIII1I1())
            );

            for (AutoCraftToolPanel.Found var19 : var4) {
               var10 = this.addRecipe(var1, var19.recipe(), var10);
            }
         } else if (this.filter != 0) {
            boolean var13 = false;

            for (AutoCraftToolPanel.Found var8 : var4) {
               if (var8.recipe().lII1I1l1I11111l1llI1()) {
                  if (!var13) {
                     this.caption("gui.tools.craft.group.server", MenuGlyph.SERVER);
                     var13 = true;
                  }

                  var10 = this.addRecipe(var1, var8.recipe(), var10);
               }
            }

            boolean var18 = false;

            for (AutoCraftToolPanel.Found var9 : var4) {
               if (!var9.recipe().lII1I1l1I11111l1llI1()) {
                  if (!var18 && var13) {
                     this.caption("gui.tools.craft.group.vanilla", MenuGlyph.CRAFT);
                  }

                  var18 = true;
                  var10 = this.addRecipe(var1, var9.recipe(), var10);
               }
            }
         } else {
            for (AutoCraftToolPanel.Found var16 : var4) {
               var10 = this.addRecipe(var1, var16.recipe(), var10);
            }
         }
      }
   }

   private static String capitalize(String var0) {
      return var0 != null && !var0.isEmpty() ? var0.substring(0, 1).toUpperCase(Locale.ROOT) + var0.substring(1) : "";
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Override
   protected void build() {
      AutoCraft var1 = module();
      l1IlIII1I1l11l1l11 var2 = var1.IIll11lI1IlII11l1l1I1lI1();
      String var3 = var2 == null ? "" : var2.key();
      if (!var3.equals(this.shownRecipe)) {
         this.shownRecipe = var3;
         this.mark("preset");
      }

      this.custom(96.0F, this.entering(0, this::renderHero));
      this.custom(32.0F, this.entering(1, this::renderControls));
      this.custom(20.0F, this.entering(2, this::renderListHead));
      this.recipesFrom = this.mainEntryCount();
      this.buildRecipes(var1);
      this.buildAside(var1, var2);
   }

   private void renderAround(Animation var1, int var2, int var3, float var4, float var5, float var6, float var7, ZenithStyle var8) {
      ll1I1Il1111lIIIl var9 = module().l1IIl1I1IIII1I1lllII1();
      float var10 = var6 - 16.0F;
      float var11 = (var10 - 4.0F) / 2.0F;
      float var12 = 28.0F;
      float var13 = var4 + 8.0F;
      float var14 = var13 + var11 + 4.0F;
      float var15 = var5 + 1.0F + 32.0F;
      ll1I1Il1111lIIIl.II1Il11l111II11IIl var16 = var9.lIII11ll();
      boolean var17 = !var9.III1lII1lIllI1IlIIlIIIIIll().isEmpty();
      String var18 = t(var16 != null ? "gui.tools.craft.near.yes" : (var17 ? "gui.tools.craft.near.wall" : "gui.tools.craft.near.no"));
      this.statTile(
         var1,
         var8,
         var2,
         var3,
         var13,
         var5 + 1.0F,
         var11,
         var12,
         Items.CRAFTING_TABLE.getDefaultStack(),
         t("gui.tools.craft.around.workbench"),
         var18,
         var16 != null ? l11Il1IlIl1l.I1III1111Ill11I1I11I11l1I : DANGER,
         "gui.tools.craft.around.workbench.desc",
         var7
      );
      int var19 = var9.II1Il11l111II11IIl(I1lIIIl1l11II1l1l11lIIIIl11ll.IIlllIIl1lIlI, true);
      this.statTile(
         var1,
         var8,
         var2,
         var3,
         var14,
         var5 + 1.0F,
         var11,
         var12,
         Items.HOPPER.getDefaultStack(),
         t("gui.tools.craft.around.output"),
         String.valueOf(var19),
         var19 > 0 ? l11Il1IlIl1l.IIl11IlI1ll1I1 : var8.getTextTertiary().lI11lIl11Il11111llll(),
         "gui.tools.craft.around.output.desc",
         var7
      );
      int var20 = var9.II1Il11l111II11IIl(I1lIIIl1l11II1l1l11lIIIIl11ll.III11II1I1IlIl, true);
      this.statTile(
         var1,
         var8,
         var2,
         var3,
         var13,
         var15,
         var11,
         var12,
         Items.CHEST.getDefaultStack(),
         t("gui.tools.craft.around.resources"),
         String.valueOf(var20),
         var20 > 0 ? l11Il1IlIl1l.I11II11llI1lIIIIl1Il1l : var8.getTextTertiary().lI11lIl11Il11111llll(),
         "gui.tools.craft.around.resources.desc",
         var7
      );
      int var21 = var9.lII1l1I1IlIlll1ll1l1I();
      this.statTile(
         var1,
         var8,
         var2,
         var3,
         var14,
         var15,
         var11,
         var12,
         Items.BARRIER.getDefaultStack(),
         t("gui.tools.craft.around.blocked"),
         String.valueOf(var21),
         var21 > 0 ? l11Il1IlIl1l.l111I1ll111I1l : var8.getTextTertiary().lI11lIl11Il11111llll(),
         "gui.tools.craft.around.blocked.desc",
         var7
      );
   }

   private void renderSource(
      Animation var1, int var2, int var3, float var4, float var5, float var6, float var7, ZenithStyle var8, lI11ll1II111 var9
   ) {
      int var10 = Math.max(1, var9.count());
      int var11 = this.inventory.l1I1IlllIlI(var9);
      int var12 = this.pool.l1I1IlllIlI(var9);
      int var13 = Math.max(0, var12 - var11);
      boolean var14 = var11 >= var10;
      boolean var15 = var12 >= var10;
      Color var16 = var14 ? OK : (var15 ? var8.getPrimaryColor().lI11lIl11Il11111llll() : DANGER);
      MojangApi var17 = new MojangApi(var4 + 8.0F, var5 + 1.0F, var6 - 16.0F, 25.0F);
      boolean var18 = var17.contains(var2, var3);
      card(var1, var8, var17.WeatherRenderer(), var17.WeatherPresets(), var17.width(), var17.height(), this.hot("src:" + var9.key(), var18), var7);
      float var19 = 16.0F;
      tile(var1, var8, var17.WeatherRenderer() + 4.0F, var17.WeatherPresets() + (var17.height() - var19) / 2.0F, var19, var16, 0.3F, var7);
      this.drawItem(var1, var9.icon(), var17.WeatherRenderer() + 6.0F, var17.WeatherPresets() + (var17.height() - 12.0F) / 2.0F, 12.0F, var7);
      Font var20 = Fonts.NEW_MEDIUM.getFont(4.8F);
      Font var21 = Fonts.NEW_MEDIUM.getFont(4.4F);
      Font var22 = Fonts.NEW_REGULAR.getFont(3.9F);
      String var23 = Math.min(var11, 9999) + " / " + var10;
      float var24 = var17.WeatherRenderer() + 4.0F + var19 + 5.0F;
      float var25 = var17.WeatherRenderer() + var17.width() - 6.0F;
      var1.drawText(var21, var23, var25 - var21.width(var23), var17.WeatherPresets() + 4.5F, var16.I1lllIIlIlll(var7));
      var1.drawText(
         var20,
         var20.clip(var9.label(), var25 - var21.width(var23) - 5.0F - var24),
         var24,
         var17.WeatherPresets() + 4.0F,
         var8.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var7)
      );
      String var26 = var13 > 0
         ? t("gui.tools.craft.source.chests").replace("{n}", String.valueOf(Math.min(var13, 99999)))
         : t("gui.tools.craft.source.inventory");
      var1.drawText(
         var22,
         var22.clip(var26, var25 - var24),
         var24,
         var17.WeatherPresets() + var17.height() - var22.height() - 4.0F,
         var8.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var7)
      );
      if (var18) {
         HoverInfo.request(var9.label(), t("gui.tools.craft.source.desc"));
      }
   }

   @Override
   public void tick() {
      AutoCraft var1 = module();
      List var2 = var1.I111l11lIl1llIIl1IlI1I1lII1();
      long var3 = System.currentTimeMillis();
      if (var3 - this.probedAt >= 400L) {
         this.probedAt = var3;
         this.probe(var1, var2);
      }

      if (!this.componentQueue.isEmpty()) {
         boolean var5 = false;

         for (int var6 = 0; var6 < 24 && !this.componentQueue.isEmpty(); var6++) {
            l1IlIII1I1l11l1l11 var7 = this.componentQueue.removeLast();
            if (var1.l1I1IlllIlI(var7, this.pool)) {
               var5 |= this.viaComponents.add(var7.key());
            }
         }

         if (var5) {
            this.availabilityVersion++;
         }
      }

      String var8 = var1.l1l111l111llllll1ll1l1111ll1()
         + "|"
         + var1.ll11llIIl1II1lI1Il1I()
         + "|"
         + this.filter
         + "|"
         + this.searchQuery()
         + "|"
         + (this.preview == null ? 0 : this.preview.lII1I1ll1IIl().size())
         + (this.filter == 2 ? "|" + this.availabilityVersion : "");
      if (!var8.equals(this.contentSignature)) {
         if (this.summaries.size() > 4096) {
            this.summaries.clear();
         }

         this.contentSignature = var8;
         this.invalidate();
      }
   }

   private void buildAside(AutoCraft var1, l1IlIII1I1l11l1l11 var2) {
      this.asideCaption("gui.tools.craft.caption.around");
      this.asideCustom(68.0F, this.entering(1, this::renderAround));
      this.asideCaption("gui.tools.craft.caption.plan");
      this.planFrom = this.asideEntryCount();
      if (var2 == null) {
         this.asideCustom(
            62.0F,
            this.entering(
               2,
               (var1x, var2x, var3x, var4, var5x, var6x, var7x, var8) -> this.miniEmpty(
                  var1x, var8, var4 + 8.0F, var5x + 2.0F, var6x - 16.0F, 56.0F, t("gui.tools.craft.noPreset.desc"), var7x
               )
            )
         );
      } else {
         int var3 = 2;

         for (lI11ll1II111 var5 : var2.IIl1Il1llI11l11I()) {
            this.asideCustom(
               28.0F,
               this.entering(
                  var3++, (var2x, var3x, var4, var5x, var6x, var7x, var8, var9) -> this.renderSource(var2x, var3x, var4, var5x, var6x, var7x, var8, var9, var5)
               )
            );
         }

         ll1lIlI11I1l11lll1ll var7 = this.preview;
         if (var7 != null && var7.l1lIlII1l1I11ll11III1I11lI() == var2 && var7.I1lll1Il1I1IlIlIIll() && var7.lI1l1I1Il11Ill1lI() > 0) {
            for (ll1lIlI11I1l11lll1ll.II1Il11l111II11IIl var6 : var7.lII1I1ll1IIl()) {
               if (var6.recipe() != var2) {
                  this.asideCustom(
                     20.0F,
                     this.entering(
                        var3++,
                        (var2x, var3x, var4, var5x, var6x, var7x, var8, var9) -> this.renderStep(var2x, var3x, var4, var5x, var6x, var7x, var8, var9, var6)
                     )
                  );
               }
            }
         }
      }

      this.asideCaption("gui.tools.craft.caption.options");
      this.toggle("gui.tools.craft.option.take", "gui.tools.craft.option.take.desc", var1.l1IIIl111IlIlI1II1II(), 20);
      this.toggle("gui.tools.craft.option.store", "gui.tools.craft.option.store.desc", var1.l1l1IlII1Il1l1Il11lIllIlII11I(), 21);
      this.toggle("gui.tools.craft.option.components", "gui.tools.craft.option.components.desc", var1.IIlIlllII1II1lllII111l1lIll(), 22);
      this.toggle("gui.tools.craft.option.batch", "gui.tools.craft.option.batch.desc", var1.I1II1lll1I11l11l1Ill1llI11lI(), 23);
      this.toggle("gui.tools.craft.option.highlight", "gui.tools.craft.option.highlight.desc", var1.II1l11I11l11lII1lI1I11IIIII(), 24);
   }

   private static int amountIndex(int var0) {
      for (int var1 = 0; var1 < AMOUNTS.length; var1++) {
         if (AMOUNTS[var1] == var0) {
            return var1;
         }
      }

      return -1;
   }

   private void probe(AutoCraft var1, List<l1IlIII1I1l11l1l11> var2) {
      this.pool = var1.IIlI1IlI1Il1lI1IIl1IlII1lII11();
      this.inventory = var1.ll1ll1ll1l1II();
      int var3 = 1;

      for (llll1lI1lIll1Il11IIII11I1l.II1Il11l111II11IIl var5 : this.pool.lIllllllIIl1IIIIIll1lIl1l()) {
         var3 = 31 * var3 + var5.IlIIl11II11l1().key().hashCode() * 17 + var5.count();
      }

      var3 = 31 * var3 + var2.size() + (var1.IIlIlllII1II1lllII111l1lIll().isEnabled() ? 1 : 0);
      if (var3 != this.poolHash) {
         this.poolHash = var3;
         this.direct.clear();
         this.viaComponents.clear();
         this.componentQueue.clear();

         for (l1IlIII1I1l11l1l11 var10 : var2) {
            int var6 = AutoCraft.II1Il11l111II11IIl(var10, this.pool);
            if (var6 > 0) {
               this.direct.put(var10.key(), var6);
            } else if (var1.IIlIlllII1II1lllII111l1lIll().isEnabled()) {
               this.componentQueue.add(var10);
            }
         }

         this.availabilityVersion++;
      }

      l1IlIII1I1l11l1l11 var9 = var1.IIll11lI1IlII11l1l1I1lI1();
      if (var9 == null) {
         this.preview = null;
         this.previewDirect = 0;
      } else {
         this.previewDirect = AutoCraft.II1Il11l111II11IIl(var9, this.pool);
         this.preview = var1.l1I1IlllIlI(var9, this.pool, 256);
      }
   }

   private void renderHero(Animation var1, int var2, int var3, float var4, float var5, float var6, float var7, ZenithStyle var8) {
      AutoCraft var9 = module();
      l1IlIII1I1l11l1l11 var10 = var9.IIll11lI1IlII11l1l1I1lI1();
      boolean var11 = var9.isEnabled();
      MojangApi var12 = new MojangApi(var4 + 8.0F, var5 + 2.0F, var6 - 16.0F, 92.0F);
      Color var13 = var8.getPrimaryColor().lI11lIl11Il11111llll();
      accentCard(
         var1,
         var8,
         var12.WeatherRenderer(),
         var12.WeatherPresets(),
         var12.width(),
         var12.height(),
         0.0F,
         var7,
         var13,
         var11 ? 0.45F + 0.2F * pulse(0.7F) : 0.18F
      );
      if (var10 == null) {
         float var36 = 30.0F;
         float var37 = var12.WeatherRenderer() + 14.0F;
         float var38 = var12.WeatherPresets() + (var12.height() - var36) / 2.0F + (float)Math.sin(System.currentTimeMillis() / 600.0) * 1.2F;
         tile(var1, var8, var37, var38, var36, var13, 0.55F, var7);
         bigGlyph(var1, MenuGlyph.CRAFT, var37 + var36 / 2.0F, var38 + var36 / 2.0F, 2.0F, var13.I1lllIIlIlll(var7));
         Font var39 = Fonts.NEW_SEMIBOLD.getFont(6.2F);
         Font var42 = Fonts.NEW_REGULAR.getFont(4.5F);
         float var45 = var37 + var36 + 12.0F;
         float var48 = var12.WeatherRenderer() + var12.width() - 10.0F - var45;
         List var50 = wrapText(t("gui.tools.craft.pick.hint"), var42, var48, 3);
         float var52 = var39.height() + 4.0F + var50.size() * (var42.height() + 2.0F);
         float var54 = var12.WeatherPresets() + (var12.height() - var52) / 2.0F;
         var1.drawText(var39, t("gui.tools.craft.pick"), var45, var54, var8.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var7));
         var54 += var39.height() + 4.0F;

         for (String var60 : var50) {
            var1.drawText(var42, var60, var45, var54, var8.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var7));
            var54 += var42.height() + 2.0F;
         }
      } else {
         if (var12.contains(var2, var3)) {
            HoverInfo.request(var10.name(), t("gui.tools.craft.recipe.desc"));
         }

         float var14 = this.since("preset", 520L);
         float var15 = var12.WeatherRenderer() + 10.0F;
         float var16 = var12.WeatherPresets() + 9.0F;
         float var17 = 49.0F;

         for (int var18 = 0; var18 < 9; var18++) {
            float var19 = var15 + var18 % 3 * 17.0F;
            float var20 = var16 + var18 / 3 * 17.0F;
            var1.drawRoundedRect(
               var19,
               var20,
               15.0F,
               15.0F,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(3.5F),
               var8.getPanelLeftBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var7)
            );
         }

         for (int var40 = 0; var40 < 9; var40++) {
            lI11ll1II111 var43 = var10.Render2DEvent(var40);
            if (var43 != null) {
               float var46 = Math.max(0.0F, Math.min(1.0F, var14 * 1.8F - var40 * 0.07F));
               float var21 = var46 <= 0.0F ? 0.0F : 1.0F - (1.0F - var46) * (1.0F - var46) * (1.0F - var46);
               float var22 = 1.0F + (float)Math.sin(var46 * Math.PI) * 0.12F;
               float var23 = 11.0F * var21 * var22;
               if (!(var23 < 1.0F)) {
                  float var24 = var15 + var40 % 3 * 17.0F + (15.0F - var23) / 2.0F;
                  float var25 = var16 + var40 / 3 * 17.0F + (15.0F - var23) / 2.0F;
                  this.drawItem(var1, var43.icon(), var24, var25, var23, var7);
               }
            }
         }

         float var41 = var15 + var17 + 5.0F;
         float var44 = var41 + 18.0F;
         float var47 = var16 + (var17 - 28.0F) / 2.0F;
         this.drawFlow(var1, var41, var47 + 14.0F, 13.0F, var11, var8, var7);
         tile(var1, var8, var44, var47, 28.0F, var10.lII1I1l1I11111l1llI1() ? l11Il1IlIl1l.IIl11IlI1ll1I1 : var13, 0.35F, var7);
         float var49 = Math.max(0.0F, Math.min(1.0F, var14 * 1.6F - 0.35F));
         float var51 = 18.0F * (1.0F - (1.0F - var49) * (1.0F - var49)) * (1.0F + (float)Math.sin(var49 * Math.PI) * 0.1F);
         if (var51 > 1.0F) {
            this.drawItem(var1, var10.lI1lIIl1ll1I1I1lII111IIIIll1I(), var44 + (28.0F - var51) / 2.0F, var47 + (28.0F - var51) / 2.0F, var51, var7);
         }

         Font var53 = Fonts.NEW_MEDIUM.getFont(4.3F);
         if (var10.lIl11Ill1111111l1llII11lllI() > 1) {
            String var56 = "×" + var10.lIl11Ill1111111l1llII11lllI();
            var1.drawText(
               var53,
               var56,
               var44 + 28.0F - var53.width(var56) - 1.5F,
               var47 + 28.0F - var53.height() - 1.0F,
               var8.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var7)
            );
         }

         Font var57 = Fonts.NEW_SEMIBOLD.getFont(6.2F);
         Font var59 = Fonts.NEW_REGULAR.getFont(4.4F);
         float var26 = var44 + 28.0F + 10.0F;
         float var27 = var12.WeatherRenderer() + var12.width() - 9.0F - var26;
         float var28 = var16 + 2.0F;
         var1.drawText(var57, var57.clip(var10.name(), var27), var26, var28, var8.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var7));
         var28 += var57.height() + 3.0F;
         var1.drawText(var59, var59.clip(this.summary(var10), var27), var26, var28, var8.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var7));
         var28 += var59.height() + 5.0F;
         int var29 = this.preview != null && this.preview.l1lIlII1l1I11ll11III1I11lI() == var10 && this.preview.I1lll1Il1I1IlIlIIll()
            ? this.preview.I1IIIl1lllIIIl1l111lIIl1()
            : 0;
         float var30 = var26;
         if (var10.lII1I1l1I11111l1llI1()) {
            var30 += pill(var1, var53, var30, var28, t("gui.tools.craft.badge.server"), l11Il1IlIl1l.IIl11IlI1ll1I1, var7) + 4.0F;
         }

         String var31 = this.previewDirect > 0
            ? t("gui.tools.craft.stock.enough").replace("{n}", String.valueOf(this.previewDirect))
            : t("gui.tools.craft.stock.none");
         var30 += pill(var1, var53, var30, var28, var31, this.previewDirect > 0 ? OK : var8.getTextTertiary().lI11lIl11Il11111llll(), var7) + 4.0F;
         if (var29 > this.previewDirect) {
            String var32 = t("gui.tools.craft.stock.components").replace("{n}", String.valueOf(var29 - this.previewDirect));
            if (var30 + pillWidth(var53, var32) < var12.WeatherRenderer() + var12.width() - 6.0F) {
               pill(var1, var53, var30, var28, var32, WARN, var7);
            }
         }

         if (var9.isEnabled() && var9.IIIlIIIlIl11() > 0) {
            var28 += var53.height() + 7.0F;
            String var65 = t("gui.tools.craft.stock.made").replace("{n}", String.valueOf(var9.IIIlIIIlIl11()));
            var1.drawText(var59, var59.clip(var65, var27), var26, var28, OK.I1lllIIlIlll(var7));
         }

         AutoCraftToolPanel.Readiness var66 = this.readiness(var10, var29);
         Color var33 = this.stateColor(var66, var8);
         float var34 = var12.WeatherPresets() + var12.height() - 17.0F;
         var1.drawRect(var12.WeatherRenderer() + 8.0F, var34, var12.width() - 16.0F, 0.5F, var8.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * 2.5F));
         float var35 = var34 + 8.5F;
         dot(var1, var12.WeatherRenderer() + 12.0F, var35, 3.2F, var33, var11 ? pulse(1.2F) : 0.0F, var7);
         var1.drawText(
            var59,
            var59.clip(this.stateText(var66), var12.width() - 30.0F),
            var12.WeatherRenderer() + 18.0F,
            var35 - var59.height() / 2.0F,
            var33.I1lllIIlIlll(var7)
         );
      }
   }

   private String summary(l1IlIII1I1l11l1l11 var1) {
      return this.summaries.computeIfAbsent(var1.key(), var1x -> {
         ArrayList var2 = new ArrayList();

         for (lI11ll1II111 var4 : var1.IIl1Il1llI11l11I()) {
            var2.add(var4.count() + "× " + var4.label());
         }

         return String.join("  ·  ", var2);
      });
   }

   private AutoCraftToolPanel.Readiness readiness(l1IlIII1I1l11l1l11 var1, int var2) {
      if (var1 == null) {
         return AutoCraftToolPanel.Readiness.NO_RECIPE;
      }

      ll1I1Il1111lIIIl var3 = module().l1IIl1I1IIII1I1lllII1();
      if (var3.lIII11ll() == null) {
         return var3.III1lII1lIllI1IlIIlIIIIIll().isEmpty() ? AutoCraftToolPanel.Readiness.NO_WORKBENCH : AutoCraftToolPanel.Readiness.WORKBENCH_BLOCKED;
      }

      int var4 = AutoCraft.II1Il11l111II11IIl(var1, this.inventory);
      if (var4 > 0) {
         return AutoCraftToolPanel.Readiness.READY;
      }

      if (this.previewDirect > 0) {
         return AutoCraftToolPanel.Readiness.FROM_CHESTS;
      }

      if (var2 > 0) {
         return AutoCraftToolPanel.Readiness.COMPONENTS;
      }

      boolean var5 = var3.llIIII1llIIIlll1()
         .stream()
         .anyMatch(
            var0 -> var0.lI1IlI1I111()
               && var0.ll11l1ll1() != I1lIIIl1l11II1l1l11lIIIIl11ll.Il1IllI1l1Il11l1IllI
               && !var0.I11l1IlI11l1llIll1llIl1IlI().lI11IIIl111lI1IIII1lIIII()
         );
      return var5 ? AutoCraftToolPanel.Readiness.NEEDS_SCAN : AutoCraftToolPanel.Readiness.NO_RESOURCES;
   }

   private void drawFlow(Animation var1, float var2, float var3, float var4, boolean var5, ZenithStyle var6, float var7) {
      Color var8 = var6.getTextTertiary().lI11lIl11Il11111llll();
      Color var9 = var6.getPrimaryColor().lI11lIl11Il11111llll();
      if (!var5) {
         var1.drawRect(var2, var3 - 0.5F, var4 - 3.0F, 1.0F, var8.I1lllIIlIlll(var7));
         var1.drawRect(var2 + var4 - 5.0F, var3 - 2.5F, 1.0F, 2.0F, var8.I1lllIIlIlll(var7));
         var1.drawRect(var2 + var4 - 5.0F, var3 + 0.5F, 1.0F, 2.0F, var8.I1lllIIlIlll(var7));
         var1.drawRect(var2 + var4 - 4.0F, var3 - 1.5F, 1.0F, 3.0F, var8.I1lllIIlIlll(var7));
      } else {
         float var10 = (float)(System.currentTimeMillis() % 900L) / 900.0F;

         for (int var11 = 0; var11 < 3; var11++) {
            float var12 = (var10 + var11 / 3.0F) % 1.0F;
            float var13 = var2 + var12 * var4;
            float var14 = (float)Math.sin(var12 * Math.PI);
            var1.drawRoundedRect(
               var13 - 1.2F,
               var3 - 1.2F,
               2.4F,
               2.4F,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.2F),
               var9.I1lllIIlIlll(var7 * var14)
            );
         }
      }
   }

   public boolean isLive() {
      return module().isEnabled();
   }

   private void statTile(
      Animation var1,
      ZenithStyle var2,
      int var3,
      int var4,
      float var5,
      float var6,
      float var7,
      float var8,
      ItemStack var9,
      String var10,
      String var11,
      Color var12,
      String var13,
      float var14
   ) {
      boolean var15 = new MojangApi(var5, var6, var7, var8).contains(var3, var4);
      float var16 = this.hot("stat:" + var10, var15);
      card(var1, var2, var5, var6, var7, var8, var16, var14);
      float var17 = 16.0F;
      tile(var1, var2, var5 + 5.0F, var6 + (var8 - var17) / 2.0F, var17, var12, 0.35F, var14);
      this.drawItem(var1, var9, var5 + 7.0F, var6 + (var8 - 12.0F) / 2.0F, 12.0F, var14);
      Font var18 = Fonts.NEW_REGULAR.getFont(4.1F);
      Font var19 = Fonts.NEW_MEDIUM.getFont(5.0F);
      float var20 = var5 + 5.0F + var17 + 5.0F;
      float var21 = var5 + var7 - 4.0F - var20;
      float var22 = var18.height() + 2.0F + var19.height();
      float var23 = var6 + (var8 - var22) / 2.0F;
      var1.drawText(var18, var18.clip(var10, var21), var20, var23, var2.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var14));
      var1.drawText(var19, var19.clip(var11, var21), var20, var23 + var18.height() + 2.0F, var12.I1lllIIlIlll(var14));
      if (var15) {
         HoverInfo.request(var10, t(var13));
      }
   }

   private boolean available(l1IlIII1I1l11l1l11 var1) {
      return this.direct.getOrDefault(var1.key(), 0) > 0 || this.viaComponents.contains(var1.key());
   }

   public static final class Found {
      private final l1IlIII1I1l11l1l11 recipe;
      private final int score;
      private static final int __avt = 23070;

      @Override
      public final String toString() {
         return "Found[" + "recipe=" + this.recipe + ", " + "score=" + this.score + "]";
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private Found(l1IlIII1I1l11l1l11 var1, int var2) {
         this.recipe = var1;
         this.score = var2;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.recipe, this.score);
      }
   }

   enum Readiness {
      NO_RECIPE,
      NO_WORKBENCH,
      WORKBENCH_BLOCKED,
      NO_RESOURCES,
      NEEDS_SCAN,
      COMPONENTS,
      FROM_CHESTS,
      READY;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
