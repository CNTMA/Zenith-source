package org.zenith.client.screens.nlgui.panel;

import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;
import net.minecraft.util.math.MathHelper;
import org.zenith.Color;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.Animation;
import org.zenith.Ill111IlI11l;
import org.zenith.Setting;
import org.zenith.ll1111Il1l1l1lII111;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.base.font.MsdfRenderer;
import org.zenith.client.screens.nlgui.HoverInfo;
import org.zenith.client.screens.nlgui.MenuGlyph;
import org.zenith.client.screens.nlgui.NLMenuScreen;
import org.zenith.client.screens.nlgui.elements.InspectorRow;
import org.zenith.client.screens.nlgui.elements.PressFx;
import org.zenith.client.screens.nlgui.elements.Scrollbar;
import org.zenith.client.screens.nlgui.elements.api.Element;
import org.zenith.client.screens.nlgui.panel.api.ElementPanel;
import org.zenith.client.screens.nlgui.style.GuiStyle;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.MojangApi;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@Allow2Generation(level = GenerationLevel.FAST)
public abstract class SectionPanel extends ElementPanel {
   protected static final float INSET = 8.0F;
   private static final float MIN_TAB_PAD = 3.0F;
   private static final float PLATE_INSET = 2.0F;
   private static final float MIN_INLINE_TAB_FONT = 4.5F;
   private static final float SCROLL_TAB_PAD = 6.0F;
   protected static final float CAPTION_HEIGHT = 16.0F;
   protected static final float LEAD_CAPTION_TRIM = 6.0F;
   protected static final float ICON_COLUMN = 9.0F;
   private final List<SectionPanel.Entry> mainEntries = new ArrayList<>();
   private final List<SectionPanel.Entry> asideEntries = new ArrayList<>();
   private final List<String> tabs = new ArrayList<>();
   private final List<MenuGlyph> tabIcons = new ArrayList<>();
   private SectionPanel.AsideRenderer asideFull;
   private final Animation plateX = new Animation(180L, 0.0F, Ill111IlI11l.ll1I1II1Il);
   private final Animation plateWidth = new Animation(180L, 0.0F, Ill111IlI11l.ll1I1II1Il);
   private boolean plateReady;
   private final Animation switchAnimation = new Animation(200L, 1.0F, Ill111IlI11l.ll1I1II1Il);
   private boolean built;
   private boolean embedded;
   private int activeTab;
   private float panelAlpha = 1.0F;
   private float scroll;
   private float scrollTarget;
   private MojangApi mainBounds;
   private MojangApi asideBounds;
   private float asideScroll;
   private float asideScrollTarget;
   private MojangApi footerBounds;
   private MojangApi mainHeaderBounds;
   private MojangApi lastRightClickBounds;
   private final List<MojangApi> tabBounds = new ArrayList<>();
   private float tabScroll;
   private float tabScrollTarget;
   private boolean tabsScrollable;
   private int tabScrolledTo = -1;
   private MojangApi tabViewport;
   private final Scrollbar mainScrollbar = new Scrollbar();
   private final Scrollbar asideScrollbar = new Scrollbar();
   protected final PressFx pressFx = new PressFx();
   private static final float VALUE_GAP = 6.0F;
   private static final float ACTION_GAP = 3.0F;
   private final Map<String, Animation> actionHover = new HashMap<>();
   private final List<MojangApi> actionBounds = new ArrayList<>();
   private List<SectionPanel.HeaderAction> shownActions = List.of();
   private static final int __avt = 23070;

   protected static String t(String var0) {
      return var0 == null ? "" : II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate(var0);
   }

   protected void custom(float var1, SectionPanel.AsideRenderer var2, Runnable var3, BooleanSupplier var4, Runnable var5) {
      this.mainEntries.add(SectionPanel.Entry.custom(var1, var2, var3, var4, var5));
   }

   protected float mainWidth() {
      return 236.0F;
   }

   protected abstract String sectionDescription();

   protected List<SectionPanel.HeaderAction> headerActions() {
      return List.of();
   }

   @Override
   public boolean onHeaderButtonsClicked(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      return this.clickTabs(var1, var3);
   }

   protected void caption(String var1, MenuGlyph var2) {
      this.mainEntries.add(SectionPanel.Entry.caption(var1, this.mainEntries.isEmpty() && this.mainHeaderHeight() <= 0.0F, var2, this.captionFontSize()));
   }

   protected void asideCustom(float var1, SectionPanel.AsideRenderer var2, Runnable var3, BooleanSupplier var4, Runnable var5) {
      this.asideEntries.add(SectionPanel.Entry.custom(var1, var2, var3, var4, var5));
   }

   protected void renderFooter(
      org.zenith.utility.render.display.base.Animation var1,
      int var2,
      int var3,
      float var4,
      float var5,
      float var6,
      float var7,
      ZenithStyle var8
   ) {
   }

   protected void custom(float var1, SectionPanel.AsideRenderer var2, Runnable var3, BooleanSupplier var4) {
      this.mainEntries.add(SectionPanel.Entry.custom(var1, var2, var3, var4, null));
   }

   protected abstract String headerTitle();

   private float inlineTabsHeight() {
      return this.embedded && this.activeTab < this.stripTabs() ? 19.0F : 0.0F;
   }

   @Override
   public void renderHeader(
      org.zenith.utility.render.display.base.Animation var1, int var2, int var3, float var4, float var5, float var6, float var7
   ) {
      ZenithStyle var8 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
      if (var8 != null) {
         Font var9 = Fonts.NEW_MEDIUM.getFont(5.5F);
         float var10 = var5 + 8.0F;
         this.headerIcon().draw(var1, var10, var6 + 8.5F, var8.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var4));
         var1.drawText(
            var9, this.headerTitle(), var10 + 11.0F, var6 + (23.0F - var9.height()) / 2.0F, var8.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var4)
         );
      }
   }

   protected float mainHeaderHeight() {
      return 0.0F;
   }

   protected void setting(InspectorRow var1) {
      if (var1 != null) {
         this.mainEntries.add(SectionPanel.Entry.setting(var1));
      }
   }

   protected void scrollToEnd() {
      this.scrollTarget = -8.5070587E37F;
      this.scroll = this.scrollTarget;
   }

   protected void info(String var1, MenuGlyph var2, Supplier<String> var3, String var4) {
      this.row(var1).icon(var2).value(var3).description(var4).add();
   }

   protected boolean preferTabIcons() {
      return false;
   }

   public void setEmbedded(boolean var1) {
      this.embedded = var1;
   }

   protected void asideInfo(String var1, MenuGlyph var2, Supplier<String> var3, String var4) {
      this.asideEntries.add(SectionPanel.Entry.row(var1, var2, var3, var4, null, null, null, false));
   }

   @Override
   public List<? extends Element> getElements() {
      return List.of();
   }

   private static float actionWidth(SectionPanel.HeaderAction var0, float var1) {
      return var0.label() != null && !var0.label().isEmpty() ? 15.0F + actionFont().width(var0.label()) + 7.0F : var1;
   }

   @Override
   public boolean onMouseDragged(double var1, double var3, int var5, double var6, double var8) {
      float var10 = this.mainScrollbar.onMouseDragged(var3);
      if (!Float.isNaN(var10)) {
         this.scrollTarget = var10;
         return true;
      }

      var10 = this.asideScrollbar.onMouseDragged(var3);
      if (!Float.isNaN(var10)) {
         this.asideScrollTarget = var10;
         return true;
      }

      boolean var11 = false;

      for (SectionPanel.Entry var13 : this.mainEntries) {
         if (var13.onMouseDragged(var1, var3)) {
            var11 = true;
         }
      }

      for (SectionPanel.Entry var16 : this.asideEntries) {
         if (var16.onMouseDragged(var1, var3)) {
            var11 = true;
         }
      }

      return var11;
   }

   protected int getActiveTab() {
      return this.activeTab;
   }

   protected void action(String var1, MenuGlyph var2, Supplier<String> var3, Runnable var4, String var5) {
      this.row(var1).icon(var2).value(var3).onClick(var4).description(var5).add();
   }

   @Override
   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      if (this.tabsScrollable && this.tabViewport != null && this.tabViewport.contains(var1, var3)) {
         this.tabScrollTarget -= (float)(var7 + var5) * 24.0F;
         return true;
      } else if (this.asideBounds != null && this.asideBounds.contains(var1, var3)) {
         this.asideScrollTarget = this.asideScrollTarget + (float)var7 * this.scrollStep();
         return true;
      } else if (this.mainBounds != null && this.mainBounds.contains(var1, var3)) {
         this.scrollTarget = this.scrollTarget + (float)var7 * this.scrollStep();
         return true;
      } else {
         return false;
      }
   }

   protected void asideInfo(String var1, Supplier<String> var2, String var3) {
      this.asideEntries.add(SectionPanel.Entry.info(var1, var2, var3));
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   protected int asideEntryCount() {
      return this.asideEntries.size();
   }

   protected void asideSetting(Setting var1) {
      if (var1 != null) {
         this.asideEntries.add(SectionPanel.Entry.setting(new InspectorRow(var1, 0)));
      }
   }

   protected boolean isFullyVisible() {
      NLMenuScreen var1 = II1Il11l111II11IIl.l1I1IlllIlI() == null ? null : II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI();
      float var2 = var1 == null ? 1.0F : var1.getContentDip();
      return this.panelAlpha > 0.995F * var2;
   }

   @Override
   public boolean isHeaderSearchOnly() {
      return false;
   }

   @Override
   public void renderHeaderActions(
      org.zenith.utility.render.display.base.Animation var1, int var2, int var3, float var4, float var5, float var6, float var7
   ) {
      ZenithStyle var8 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
      List var9 = this.headerActions();
      this.shownActions = var9;
      this.actionBounds.clear();
      if (var8 != null && !var9.isEmpty()) {
         Font var10 = actionFont();
         float var11 = var5 - actionsWidth(var9, var7);

         for (SectionPanel.HeaderAction var13 : var9) {
            float var14 = actionWidth(var13, var7);
            MojangApi var15 = new MojangApi(var11, var6, var14, var7);
            this.actionBounds.add(var15);
            boolean var16 = var15.contains(var2, var3);
            float var17 = this.actionHover
               .computeIfAbsent(var13.key(), var0 -> new Animation(130L, 0.0F, Ill111IlI11l.ll1I1II1Il))
               .II1Il11l111II11IIl(var16 ? 1.0F : 0.0F);
            boolean var18 = var13.active() != null && var13.active().getAsBoolean();
            Color var19;
            Color var20;
            if (var13.primary()) {
               var19 = var8.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(0.82F + 0.18F * var17);
               var20 = new Color(255, 255, 255);
            } else {
               var19 = var8.getDisableActiveBg()
                  .lI11lIl11Il11111llll()
                  .I1lllIIlIlll(1.0F + var17 * 0.8F)
                  .IllI1l1l1(var8.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(0.22F), var18 ? 1.0F : 0.0F);
               var20 = var8.getTextTertiary()
                  .lI11lIl11Il11111llll()
                  .IllI1l1l1(var8.getTextEnable().lI11lIl11Il11111llll(), var17)
                  .IllI1l1l1(var8.getPrimaryColor().lI11lIl11Il11111llll(), var18 ? 1.0F : 0.0F);
            }

            var1.drawRoundedRect(
               var15.WeatherRenderer(),
               var15.WeatherPresets(),
               var14,
               var7,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var7 / 2.0F),
               var19.I1lllIIlIlll(var4)
            );
            boolean var21 = var13.label() != null && !var13.label().isEmpty();
            float var22 = var21 ? var15.WeatherRenderer() + 6.0F : var15.WeatherRenderer() + (var14 - 6.0F) / 2.0F;
            var13.icon().draw(var1, var22, var6 + (var7 - 6.0F) / 2.0F, var20.I1lllIIlIlll(var4));
            if (var21) {
               var1.drawText(var10, var13.label(), var22 + 6.0F + 3.0F, var6 + (var7 - var10.height()) / 2.0F, var20.I1lllIIlIlll(var4));
            }

            if (var16 && var13.hintTitle() != null) {
               HoverInfo.request(t(var13.hintTitle()), t(var13.hintText()));
            }

            var11 += var14 + 3.0F;
         }
      }
   }

   protected void gap(float var1) {
      this.mainEntries.add(SectionPanel.Entry.custom(var1, (var0, var1x, var2, var3, var4, var5, var6, var7) -> {}));
   }

   private static Font actionFont() {
      return Fonts.NEW_MEDIUM.getFont(4.8F);
   }

   private void renderAside(
      org.zenith.utility.render.display.base.Animation var1,
      int var2,
      int var3,
      float var4,
      float var5,
      float var6,
      float var7,
      ZenithStyle var8
   ) {
      float var9 = this.asideWidth();
      float var10 = HoverInfo.boxHeight();
      float var11 = var5 + var6 - var10;
      float var12 = var11 - GuiStyle.PADDING.intValue() - var5;
      float var13 = var7 * this.asideAlpha();
      if (this.asideFull != null) {
         this.asideBounds = null;
         this.asideFull.render(var1, var2, var3, var4, var5, var9, var13, var8);
      } else {
         this.asideBounds = new MojangApi(var4, var5, var9, var12);
         InspectorRow.alignTracks(settingRows(this.asideEntries), var9);
         float var14 = 0.0F;

         for (SectionPanel.Entry var16 : this.asideEntries) {
            var14 += var16.height();
         }

         this.asideScrollTarget = clamp(this.asideScrollTarget, var14, var12);
         this.asideScroll = clamp(this.asideScroll, var14, var12);
         this.asideScroll = this.asideScrollbar.isDragging() ? this.asideScrollTarget : this.asideScroll + (this.asideScrollTarget - this.asideScroll) * 0.25F;
         MsdfRenderer.flushBatch();
         var1.enableScissor(var4, var5, var4 + var9, var5 + var12);
         float var21 = var5 + this.asideScroll;
         int var22 = 0;

         for (SectionPanel.Entry var18 : this.asideEntries) {
            int var19 = var22++;
            float var20 = var18.height();
            if (var18.cullable() && (!(var21 + var20 > var5) || !(var21 < var5 + var12))) {
               var18.detach();
            } else {
               this.renderEntry(var18, "aside:" + var19, var19, true, var1, var2, var3, var4, var21, var9, var13, var8);
            }

            var21 += var20;
         }

         MsdfRenderer.flushBatch();
         var1.disableScissor();
         this.asideScrollbar
            .render(var1, var4 + var9 - 2.0F, var5, var12, var14, this.asideScroll, var8.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * 0.6F));
      }

      if (!(var10 <= 0.01F)) {
         var1.drawRect(
            var4 + 8.0F,
            var11 - GuiStyle.PADDING.intValue(),
            var9 - 16.0F,
            1.0F,
            var8.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * var10 / 34.0F)
         );
         if (!HoverInfo.hasText()) {
            HoverInfo.request(this.headerTitle(), t(this.sectionDescription()));
         }

         HoverInfo.render(
            var1, var4 + 8.0F, var11 + GuiStyle.PADDING.intValue(), var9 - 16.0F, Math.max(0.0F, var10 - GuiStyle.PADDING.intValue() * 2.0F), var7
         );
      }
   }

   protected void selectTab(int var1) {
      if (this.activeTab != var1) {
         this.activeTab = var1;
         this.scroll = 0.0F;
         this.scrollTarget = 0.0F;
         this.resetAsideScroll();
         this.restartSwitch();
         this.invalidate();
      }
   }

   protected void asideCustom(float var1, SectionPanel.AsideRenderer var2, Runnable var3, BooleanSupplier var4) {
      this.asideEntries.add(SectionPanel.Entry.custom(var1, var2, var3, var4, null));
   }

   protected void renderMainOverlay(org.zenith.utility.render.display.base.Animation var1) {
   }

   @Override
   public boolean onMouseReleased(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      this.mainScrollbar.release();
      this.asideScrollbar.release();

      for (SectionPanel.Entry var7 : this.mainEntries) {
         var7.onMouseReleased(var1, var3, var5);
      }

      for (SectionPanel.Entry var9 : this.asideEntries) {
         var9.onMouseReleased(var1, var3, var5);
      }

      return false;
   }

   protected void asideFull(SectionPanel.AsideRenderer var1) {
      this.asideFull = var1;
   }

   protected float footerHeight() {
      return 0.0F;
   }

   protected MojangApi mainHeaderBounds() {
      return this.mainHeaderBounds;
   }

   protected String emptyText() {
      return "gui.section.empty";
   }

   @Override
   public boolean onMouseClicked(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      this.ensureBuilt();
      if (this.embedded && this.clickTabs(var1, var3)) {
         return true;
      }

      float var6 = this.mainScrollbar.onMouseClicked(var1, var3);
      if (this.mainScrollbar.isDragging()) {
         if (!Float.isNaN(var6)) {
            this.scrollTarget = var6;
         }

         return true;
      } else {
         var6 = this.asideScrollbar.onMouseClicked(var1, var3);
         if (this.asideScrollbar.isDragging()) {
            if (!Float.isNaN(var6)) {
               this.asideScrollTarget = var6;
            }

            return true;
         } else {
            if (this.footerBounds != null && this.footerBounds.contains(var1, var3) && this.onFooterClicked(var1, var3, var5)) {
               return true;
            }

            if (this.asideBounds == null || this.asideBounds.contains(var1, var3)) {
               int var7 = 0;

               for (SectionPanel.Entry var9 : new ArrayList<>(this.asideEntries)) {
                  String var10 = "aside:" + var7++;
                  if (var9.onMouseClicked(var1, var3, var5)) {
                     this.markPress(var9, var10, var1, var3);
                     return true;
                  }
               }
            }

            if (this.mainBounds != null && this.mainBounds.contains(var1, var3)) {
               int var12 = 0;

               for (SectionPanel.Entry var14 : new ArrayList<>(this.mainEntries)) {
                  String var15 = "main:" + var12++;
                  if (var5 == ll1111Il1l1l1lII111.wa && var14.bounds != null && var14.bounds.contains(var1, var3)) {
                     this.lastRightClickBounds = var14.bounds;
                  }

                  if (var14.onMouseClicked(var1, var3, var5)) {
                     this.markPress(var14, var15, var1, var3);
                     return true;
                  }
               }
            }

            return false;
         }
      }
   }

   protected void renderMainHeader(
      org.zenith.utility.render.display.base.Animation var1,
      int var2,
      int var3,
      float var4,
      float var5,
      float var6,
      float var7,
      ZenithStyle var8
   ) {
   }

   protected void tabs(String... var1) {
      this.tabs.clear();

      for (String var5 : var1) {
         this.tabs.add(var5);
      }

      if (this.activeTab >= this.tabs.size()) {
         this.activeTab = 0;
      }
   }

   protected float captionFontSize() {
      return 4.0F;
   }

   private boolean clickTabs(double var1, double var3) {
      if (this.tabViewport != null && !this.tabViewport.contains(var1, var3)) {
         return false;
      }

      for (int var5 = 0; var5 < this.tabBounds.size(); var5++) {
         if (this.tabBounds.get(var5).contains(var1, var3)) {
            boolean var6 = var5 != this.activeTab;
            this.selectTab(var5);
            if (var6) {
               II1Il11l111II11IIl.l1I1IlllIlI().Animation().l1IIIIl1lII1IlIIIll1(var5, Math.max(1, this.tabBounds.size()));
            }

            return true;
         }
      }

      return false;
   }

   @Override
   public float getButtonWidth() {
      this.ensureBuilt();
      if (!this.tabs.isEmpty() && !this.embedded) {
         Font var1 = Fonts.NEW_MEDIUM.getFont(5.0F);
         float var2 = 0.0F;

         for (int var3 = 0; var3 < this.stripTabs(); var3++) {
            var2 += var1.width(t(this.tabs.get(var3))) + 16.0F;
         }

         return var2;
      } else {
         return 0.0F;
      }
   }

   protected void renderFloating(org.zenith.utility.render.display.base.Animation var1, int var2, int var3, float var4, ZenithStyle var5) {
   }

   protected void resetScroll() {
      this.scroll = 0.0F;
      this.scrollTarget = 0.0F;
   }

   protected abstract void build();

   protected void info(String var1, Supplier<String> var2, String var3) {
      this.row(var1).value(var2).description(var3).add();
   }

   protected SectionPanel.RowBuilder row(String var1) {
      return new SectionPanel.RowBuilder(var1, this.mainEntries);
   }

   private void renderEntry(
      SectionPanel.Entry var1,
      String var2,
      int var3,
      boolean var4,
      org.zenith.utility.render.display.base.Animation var5,
      int var6,
      int var7,
      float var8,
      float var9,
      float var10,
      float var11,
      ZenithStyle var12
   ) {
      float var13 = this.entryEnter(var3, var4);
      if (!(var13 <= 0.001F)) {
         boolean var14 = var13 < 0.999F;
         if (var14) {
            var5.pushMatrix();
            var5.getMatrices().translate((1.0F - var13) * 4.0F, (1.0F - var13) * 6.0F);
         }

         float var15 = var11 * var13;
         boolean var16 = this.pressFeedback() && var1.kind != SectionPanel.Entry.Kind.SETTING && var1.kind != SectionPanel.Entry.Kind.CAPTION;
         MojangApi var17 = var16 ? new MojangApi(var8, var9, var10, var1.height()) : null;
         boolean var18 = var16 && this.pressFx.begin(var5, var2, var17);
         var1.render(var5, var6, var7, var8, var9, var10, var15, var12);
         if (var16 && var1.kind == SectionPanel.Entry.Kind.ROW) {
            this.pressFx.ink(var5, var2, var17, 3.0F, var12.getPrimaryColor().lI11lIl11Il11111llll().CosmeticsCatalog(0.2F), var15);
         }

         this.pressFx.end(var5, var18);
         if (var14) {
            var5.popMatrix();
         }
      }
   }

   protected void asideCaption(String var1, MenuGlyph var2) {
      this.asideEntries.add(SectionPanel.Entry.caption(var1, this.asideEntries.isEmpty(), var2, this.captionFontSize()));
   }

   private void restartSwitch() {
      this.switchAnimation.reset(0.0F);
      this.switchAnimation.IllI1l1l1(1.0F);
   }

   protected MojangApi footerBounds() {
      return this.footerBounds;
   }

   @Override
   public float getHeaderActionsWidth() {
      return actionsWidth(this.headerActions(), 23.0F - GuiStyle.PADDING.intValue() * 2.0F);
   }

   private void markPress(SectionPanel.Entry var1, String var2, double var3, double var5) {
      if (this.pressFeedback() && var1.kind != SectionPanel.Entry.Kind.SETTING) {
         this.pressFx.press(var2, var3, var5);
      }
   }

   protected abstract MenuGlyph headerIcon();

   protected void resetAsideScroll() {
      this.asideScroll = 0.0F;
      this.asideScrollTarget = 0.0F;
   }

   protected float entryEnter(int var1, boolean var2) {
      if (__avt == 23070) {
         return 1.0F;
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public boolean charTyped(char var1, int var2) {
      for (SectionPanel.Entry var4 : this.mainEntries) {
         if (var4.charTyped(var1, var2)) {
            return true;
         }
      }

      for (SectionPanel.Entry var6 : this.asideEntries) {
         if (var6.charTyped(var1, var2)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void render(org.zenith.utility.render.display.base.Animation var1, int var2, int var3, float var4, float var5, float var6) {
      this.ensureBuilt();
      this.panelAlpha = var4;
      ZenithStyle var7 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
      if (var7 != null) {
         float var8 = NLMenuScreen.contentBottom - var6;
         boolean var9 = this.asideFirst();
         float var10 = this.asideWidth();
         float var11 = this.mainWidth();
         boolean var12 = var10 >= 1.0F;
         float var13 = var9 ? var5 : var5 + var11;
         float var14 = var9 ? var5 + var10 : var5;
         float var15 = var9 ? var5 + var10 : var5 + var11;
         if (var12) {
            var1.drawRect(var15, var6, 1.0F, var8 - GuiStyle.PADDING.intValue(), var7.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(var4 * 2.0F));
         }

         float var16 = this.switchAnimation.II1Il11l111II11IIl(1.0F);
         float var17 = var4 * var16;
         float var18 = (1.0F - var16) * 6.0F;
         this.renderMain(var1, var2, var3, var14, var6 + var18, var8 - var18, var17, var7);
         if (var12) {
            this.renderAside(var1, var2, var3, var13, var6 + var18, var8 - var18, var17, var7);
         } else if (!HoverInfo.hasText()) {
            HoverInfo.request(this.headerTitle(), t(this.sectionDescription()));
         }

         this.renderFloating(var1, var2, var3, var17, var7);
      }
   }

   @Override
   public float getHeaderTitleWidth() {
      return 19.0F + Fonts.NEW_MEDIUM.getFont(5.5F).width(this.headerTitle());
   }

   protected void invalidate() {
      this.built = false;
   }

   private void renderTabStrip(
      org.zenith.utility.render.display.base.Animation var1,
      int var2,
      int var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      ZenithStyle var9,
      boolean var10
   ) {
      Font var11 = Fonts.NEW_MEDIUM.getFont(5.0F);
      this.tabBounds.clear();
      int var12 = this.stripTabs();
      boolean var13 = !this.tabIcons.isEmpty();
      float var14 = 8.0F;
      boolean var15 = false;
      float var16 = var10 ? var5 + 8.0F - 2.0F : var5;
      float var17 = var10 ? var8 - 12.0F : var8;
      if (var10) {
         float var18 = this.tabsWidth(var11, true, 0.0F);
         if (var13 && this.preferTabIcons() && this.tabsWidth(var11, true, var14) > var17 && var17 - var18 >= var12 * 3.0F * 2.0F) {
            var14 = Math.min(8.0F, (var17 - var18) / (var12 * 2.0F));
         } else if (this.tabsWidth(var11, var13, var14) > var17) {
            var13 = false;
            float var19 = this.tabsWidth(var11, false, 0.0F);
            float var20 = var17 - var19;
            if (var20 >= var12 * 3.0F * 2.0F) {
               var14 = Math.min(8.0F, var20 / (var12 * 2.0F));
            } else {
               float var21 = var17 - var12 * 3.0F * 2.0F;
               float var22 = (float)Math.floor(5.0F * var21 / var19 * 10.0F) / 10.0F;
               if (var22 >= 4.5F) {
                  var11 = Fonts.NEW_MEDIUM.getFont(var22);
                  var14 = 3.0F;
               } else {
                  var15 = true;
                  var14 = 6.0F;
               }
            }
         }
      } else {
         float var33 = this.tabsWidth(var11, false, 3.0F);
         if (var33 > var8 && var33 > 0.0F) {
            float var35 = this.tabsWidth(var11, false, 0.0F);
            float var38 = var8 - var12 * 3.0F * 2.0F;
            float var41 = Math.max(3.8F, Math.round(5.0F * var38 / var35 * 10.0F) / 10.0F);
            var11 = Fonts.NEW_MEDIUM.getFont(var41);
         }

         for (int var36 = 0; var36 < 2; var36++) {
            float var39 = this.tabsWidth(var11, var13, var14);
            if (var39 <= var8) {
               break;
            }

            if (var36 != 0 || !var13) {
               float var42 = this.tabsWidth(var11, var13, 0.0F);
               var14 = Math.max(3.0F, (var8 - var42) / (var12 * 2.0F));
               break;
            }

            var13 = false;
         }
      }

      float var34 = 0.0F;
      float var37 = 0.0F;
      float var40 = 0.0F;
      float[] var43 = new float[var12];
      float[] var44 = new float[var12];

      for (int var23 = 0; var23 < var12; var23++) {
         String var24 = t(this.tabs.get(var23));
         boolean var25 = var13 && var23 < this.tabIcons.size() && this.tabIcons.get(var23) != null;
         float var26 = var11.width(var24) + var14 * 2.0F + (var25 ? 9.0F : 0.0F);
         var43[var23] = var34;
         var44[var23] = var26;
         if (var23 == this.activeTab) {
            var37 = var34;
            var40 = var26;
         }

         var34 += var26;
      }

      float var45 = 0.0F;
      if (var15) {
         float var46 = Math.max(0.0F, var34 - var17);
         if (this.tabScrolledTo != this.activeTab) {
            this.tabScrolledTo = this.activeTab;
            float var50 = 12.0F;
            if (var37 - var50 < this.tabScrollTarget) {
               this.tabScrollTarget = var37 - var50;
            } else if (var37 + var40 + var50 > this.tabScrollTarget + var17) {
               this.tabScrollTarget = var37 + var40 + var50 - var17;
            }
         }

         this.tabScrollTarget = MathHelper.clamp(this.tabScrollTarget, 0.0F, var46);
         this.tabScroll = MathHelper.clamp(this.tabScroll + (this.tabScrollTarget - this.tabScroll) * 0.25F, 0.0F, var46);
         var45 = this.tabScroll;
      } else {
         this.tabScroll = 0.0F;
         this.tabScrollTarget = 0.0F;
         this.tabScrolledTo = -1;
      }

      this.tabsScrollable = var15;
      this.tabViewport = var10 ? new MojangApi(var16 + 2.0F, var6, var17 - 4.0F, var7) : null;

      for (int var47 = 0; var47 < var12; var47++) {
         this.tabBounds.add(new MojangApi(var16 + var43[var47] - var45, var6, var44[var47], var7));
      }

      if (this.activeTab < var12) {
         if (!this.plateReady) {
            this.plateX.l1I1IlllIlI(var37);
            this.plateWidth.l1I1IlllIlI(var40);
            this.plateReady = true;
         }

         float var48 = var16 - var45 + this.plateX.II1Il11l111II11IIl(var37);
         float var51 = this.plateWidth.II1Il11l111II11IIl(var40);
         float var53 = var7 - 7.0F;
         float var27 = Math.max(0.0F, var51 - 4.0F);
         float var28 = Math.min(var27, var53) / 2.0F;
         var1.drawRoundedRect(
            var48 + 2.0F,
            var6 + (var7 - var53) / 2.0F,
            var27,
            var53,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var28),
            var9.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(var4)
         );
      }

      float var49 = var16 + var17;

      for (int var52 = 0; var52 < var12; var52++) {
         MojangApi var54 = this.tabBounds.get(var52);
         String var55 = t(this.tabs.get(var52));
         boolean var56 = var52 == this.activeTab;
         boolean var29 = var54.contains(var2, var3) && (this.tabViewport == null || this.tabViewport.contains(var2, var3));
         float var30 = 1.0F;
         if (var15) {
            float var31 = Math.min(var54.WeatherRenderer() + var54.width(), var49) - Math.max(var54.WeatherRenderer(), var16);
            var30 = MathHelper.clamp(var31 / var54.width(), 0.0F, 1.0F);
            var30 *= var30;
         }

         Color var58 = (var56 ? var9.getTextEnable() : var9.getTextTertiary())
            .lI11lIl11Il11111llll()
            .IllI1l1l1(var9.getTextEnable().lI11lIl11Il11111llll(), var29 && !var56 ? 0.5F : 0.0F)
            .I1lllIIlIlll(var4 * var30);
         float var32 = var54.WeatherRenderer() + var14;
         if (var13 && var52 < this.tabIcons.size() && this.tabIcons.get(var52) != null) {
            this.tabIcons.get(var52).draw(var1, var32, var6 + (var7 - 6.0F) / 2.0F, var58);
            var32 += 9.0F;
         }

         var1.drawText(var11, var55, var32, var6 + (var7 - var11.height()) / 2.0F, var58);
      }
   }

   protected float scrollStep() {
      return 18.0F;
   }

   protected boolean onFooterClicked(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      return false;
   }

   protected void caption(String var1) {
      this.caption(var1, null);
   }

   protected float asideWidth() {
      return 144.0F;
   }

   protected void setting(Setting var1) {
      if (var1 != null) {
         this.mainEntries.add(SectionPanel.Entry.setting(new InspectorRow(var1, 0)));
      }
   }

   @Override
   public boolean onHeaderActionsClicked(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      if (var5.II11llI1lllIII11llIIllIIIIl() != 0) {
         return false;
      }

      for (int var6 = 0; var6 < this.actionBounds.size() && var6 < this.shownActions.size(); var6++) {
         if (this.actionBounds.get(var6).contains(var1, var3)) {
            this.shownActions.get(var6).run().run();
            II1Il11l111II11IIl.l1I1IlllIlI().Animation().ll1IIl1l1IlIIIl();
            return true;
         }
      }

      return false;
   }

   protected void asideSetting(InspectorRow var1) {
      if (var1 != null) {
         this.asideEntries.add(SectionPanel.Entry.setting(var1));
      }
   }

   protected boolean pressFeedback() {
      if (__avt == 23070) {
         return false;
      } else {
         throw new IllegalStateException();
      }
   }

   private void renderMain(
      org.zenith.utility.render.display.base.Animation var1,
      int var2,
      int var3,
      float var4,
      float var5,
      float var6,
      float var7,
      ZenithStyle var8
   ) {
      float var9 = this.mainWidth();
      float var10 = this.inlineTabsHeight();
      if (var10 > 0.0F) {
         MsdfRenderer.flushBatch();
         var1.enableScissor(var4 + 8.0F, var5, var4 + var9 - 8.0F, var5 + var10);
         this.renderTabStrip(
            var1, var2, var3, Math.min(1.0F, var7 / Math.max(0.001F, this.switchAnimation.I1IlII1l1l1lll())), var4, var5, var10, var9, var8, true
         );
         MsdfRenderer.flushBatch();
         var1.disableScissor();
         var1.drawRect(var4 + 8.0F, var5 + var10, var9 - 16.0F, 1.0F, var8.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(var7));
         var5 += var10 + GuiStyle.PADDING.intValue();
         var6 -= var10 + GuiStyle.PADDING.intValue();
      } else if (this.embedded) {
         this.tabBounds.clear();
         this.tabViewport = null;
         this.tabsScrollable = false;
      }

      float var11 = this.mainHeaderHeight();
      if (var11 > 0.0F) {
         this.mainHeaderBounds = new MojangApi(var4, var5, var9, var11);
         this.renderMainHeader(var1, var2, var3, var4, var5, var9, var7, var8);
         var5 += var11;
         var6 -= var11;
      } else {
         this.mainHeaderBounds = null;
      }

      float var12 = this.footerHeight();
      float var13 = var6 - GuiStyle.PADDING.intValue() - var12;
      this.mainBounds = new MojangApi(var4, var5, var9, var13);
      if (var12 > 0.0F) {
         this.footerBounds = new MojangApi(var4, var5 + var13, var9, var12);
         this.renderFooter(var1, var2, var3, var4, var5 + var13, var9, var7, var8);
      } else {
         this.footerBounds = null;
      }

      InspectorRow.alignTracks(settingRows(this.mainEntries), var9);
      float var14 = 0.0F;

      for (SectionPanel.Entry var16 : this.mainEntries) {
         var14 += var16.height();
      }

      float var24 = var12 > 0.0F ? var13 - GuiStyle.PADDING.intValue() * 2.0F : var13;
      this.clampScroll(var14, var24);
      this.scroll = this.mainScrollbar.isDragging() ? this.scrollTarget : this.scroll + (this.scrollTarget - this.scroll) * 0.25F;
      if (this.mainEntries.isEmpty()) {
         Font var26 = Fonts.NEW_REGULAR.getFont(5.0F);
         float var27 = var5 + 40.0F;

         for (String var29 : wrapText(t(this.emptyText()), var26, var9 - 16.0F, 4)) {
            var1.drawText(var26, var29, var4 + (var9 - var26.width(var29)) / 2.0F, var27, var8.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var7));
            var27 += var26.height() + 2.0F;
         }
      } else {
         float var25 = var5 + var24;
         MsdfRenderer.flushBatch();
         var1.enableScissor(var4, var5, var4 + var9, var25);
         float var17 = var5 + this.scroll;
         float var18 = var25;
         int var19 = 0;

         for (SectionPanel.Entry var21 : this.mainEntries) {
            int var22 = var19++;
            float var23 = var21.height();
            if (var21.cullable() && (!(var17 + var23 > var5) || !(var17 < var18))) {
               var21.detach();
            } else {
               this.renderEntry(var21, "main:" + var22, var22, false, var1, var2, var3, var4, var17, var9, var7, var8);
            }

            var17 += var23;
         }

         this.renderMainOverlay(var1);
         MsdfRenderer.flushBatch();
         var1.disableScissor();
         this.mainScrollbar
            .render(var1, var4 + var9 - 2.0F, var5, var24, var14, this.scroll, var8.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * 0.6F));
      }
   }

   private static float actionsWidth(List<SectionPanel.HeaderAction> var0, float var1) {
      float var2 = 0.0F;

      for (SectionPanel.HeaderAction var4 : var0) {
         var2 += actionWidth(var4, var1) + 3.0F;
      }

      return Math.max(0.0F, var2 - 3.0F);
   }

   protected float asideAlpha() {
      return 1.0F;
   }

   protected MojangApi mainViewport() {
      return this.mainBounds;
   }

   protected MojangApi lastRightClickBounds() {
      return this.lastRightClickBounds;
   }

   private int stripTabs() {
      return Math.max(0, Math.min(this.stripTabCount(), this.tabs.size()));
   }

   protected void asideCustom(float var1, SectionPanel.AsideRenderer var2) {
      this.asideEntries.add(SectionPanel.Entry.custom(var1, var2));
   }

   @Override
   public boolean keyPressed(int var1, int var2, int var3) {
      for (SectionPanel.Entry var5 : this.mainEntries) {
         if (var5.keyPressed(var1, var2, var3)) {
            return true;
         }
      }

      for (SectionPanel.Entry var7 : this.asideEntries) {
         if (var7.keyPressed(var1, var2, var3)) {
            return true;
         }
      }

      return false;
   }

   private static List<InspectorRow> settingRows(List<SectionPanel.Entry> var0) {
      ArrayList var1 = new ArrayList();

      for (SectionPanel.Entry var3 : var0) {
         if (var3.row != null) {
            var1.add(var3.row);
         }
      }

      return var1;
   }

   private void ensureBuilt() {
      if (!this.built) {
         this.built = true;
         this.mainEntries.clear();
         this.asideEntries.clear();
         this.asideFull = null;
         this.build();
      }
   }

   protected boolean asideFirst() {
      return false;
   }

   private float tabsWidth(Font var1, boolean var2, float var3) {
      float var4 = 0.0F;

      for (int var5 = 0; var5 < this.stripTabs(); var5++) {
         boolean var6 = var2 && var5 < this.tabIcons.size() && this.tabIcons.get(var5) != null;
         var4 += var1.width(t(this.tabs.get(var5))) + var3 * 2.0F + (var6 ? 9.0F : 0.0F);
      }

      return var4;
   }

   protected void custom(float var1, SectionPanel.AsideRenderer var2) {
      this.mainEntries.add(SectionPanel.Entry.custom(var1, var2));
   }

   public static List<String> wrapText(String var0, Font var1, float var2, int var3) {
      ArrayList var4 = new ArrayList();
      StringBuilder var5 = new StringBuilder();

      for (String var9 : (var0 == null ? "" : var0).split(" ")) {
         while (var1.width(var9) > var2) {
            if (var5.length() > 0) {
               var4.add(var5.toString());
               if (var4.size() == var3) {
                  return var4;
               }

               var5 = new StringBuilder();
            }

            int var10 = 1;

            while (var10 < var9.length() && var1.width(var9.substring(0, var10 + 1)) <= var2) {
               var10++;
            }

            var4.add(var9.substring(0, var10));
            if (var4.size() == var3) {
               return var4;
            }

            var9 = var9.substring(var10);
         }

         String var11 = var5.length() == 0 ? var9 : var5 + " " + var9;
         if (var1.width(var11) > var2 && var5.length() > 0) {
            var4.add(var5.toString());
            if (var4.size() == var3) {
               return var4;
            }

            var5 = new StringBuilder(var9);
         } else {
            var5 = new StringBuilder(var11);
         }
      }

      if (var5.length() > 0) {
         var4.add(var5.toString());
      }

      return var4;
   }

   protected void asideFull() {
   }

   private static float clamp(float var0, float var1, float var2) {
      return var1 <= var2 ? 0.0F : MathHelper.clamp(var0, var2 - var1, 0.0F);
   }

   protected String searchQuery() {
      String var1 = II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI().getSearchValue();
      return var1 == null ? "" : var1.trim().toLowerCase(Locale.ROOT);
   }

   protected int stripTabCount() {
      return this.tabs.size();
   }

   protected void asideAction(String var1, MenuGlyph var2, Supplier<String> var3, Runnable var4, String var5) {
      this.asideEntries.add(SectionPanel.Entry.action(var1, var2, var3, var4, var5));
   }

   protected int mainEntryCount() {
      return this.mainEntries.size();
   }

   protected void asideCaption(String var1) {
      this.asideCaption(var1, null);
   }

   protected MojangApi asideViewport() {
      return this.asideBounds;
   }

   protected void tabIcons(MenuGlyph... var1) {
      this.tabIcons.clear();

      for (MenuGlyph var5 : var1) {
         this.tabIcons.add(var5);
      }
   }

   @Override
   public void close() {
   }

   public String lambda$gap$0() {
      return null;
   }

   @Override
   public void renderHeaderButtons(
      org.zenith.utility.render.display.base.Animation var1, int var2, int var3, float var4, float var5, float var6, float var7, float var8
   ) {
      if (!this.embedded) {
         this.ensureBuilt();
         ZenithStyle var9 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
         if (var9 != null && !this.tabs.isEmpty()) {
            this.renderTabStrip(var1, var2, var3, var4, var5, var6, 23.0F, var7, var9, false);
         }
      }
   }

   private void clampScroll(float var1, float var2) {
      if (var1 <= var2) {
         this.scrollTarget = 0.0F;
         this.scroll = 0.0F;
      } else {
         float var3 = var2 - var1;
         this.scrollTarget = MathHelper.clamp(this.scrollTarget, var3, 0.0F);
         this.scroll = MathHelper.clamp(this.scroll, var3, 0.0F);
      }
   }

   protected boolean keyPressed(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      return false;
   }

   protected interface AsideRenderer {
      void render(
         org.zenith.utility.render.display.base.Animation var1,
         int var2,
         int var3,
         float var4,
         float var5,
         float var6,
         float var7,
         ZenithStyle var8
      );
   }

   public static final class Entry {
      private final SectionPanel.Entry.Kind kind;
      private final String label;
      private final MenuGlyph icon;
      private final Supplier<String> value;
      private final String description;
      private final Runnable onClick;
      private final Runnable onRightClick;
      private final BooleanSupplier selected;
      private final boolean accentValue;
      private final InspectorRow row;
      private final float customHeight;
      private final SectionPanel.AsideRenderer renderer;
      private MojangApi bounds;
      private boolean lead;
      private SectionPanel.IconRenderer iconRenderer;
      private final Animation hoverAnimation = new Animation(120L, 0.0F, Ill111IlI11l.ll1I1II1Il);
      private final Animation selectAnimation = new Animation(140L, 0.0F, Ill111IlI11l.ll1I1II1Il);
      private String fitSource;
      private float fitRoom = Float.NaN;
      private Object fitFont;
      private float fitSize;
      private String fitShown;
      private static final int __avt = 23070;

      private Entry(
         SectionPanel.Entry.Kind var1,
         String var2,
         MenuGlyph var3,
         Supplier<String> var4,
         String var5,
         Runnable var6,
         Runnable var7,
         BooleanSupplier var8,
         boolean var9,
         InspectorRow var10,
         float var11,
         SectionPanel.AsideRenderer var12
      ) {
         this.kind = var1;
         this.label = var2;
         this.icon = var3;
         this.value = var4;
         this.description = var5;
         this.onClick = var6;
         this.onRightClick = var7;
         this.selected = var8;
         this.accentValue = var9;
         this.row = var10;
         this.customHeight = var11;
         this.renderer = var12;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private void onMouseReleased(double var1, double var3, ll1111Il1l1l1lII111 var5) {
         if (this.kind == SectionPanel.Entry.Kind.SETTING) {
            this.row.onMouseReleased(var1, var3, var5);
         }
      }

      private void renderTextRow(
         org.zenith.utility.render.display.base.Animation var1,
         int var2,
         int var3,
         float var4,
         float var5,
         float var6,
         float var7,
         ZenithStyle var8
      ) {
         this.bounds = new MojangApi(var4, var5, var6, 16.0F);
         boolean var9 = this.bounds.contains(var2, var3);
         boolean var10 = this.onClick != null || this.onRightClick != null;
         boolean var11 = this.selected != null && this.selected.getAsBoolean();
         float var12 = this.hoverAnimation.II1Il11l111II11IIl(var9 && var10 ? 1.0F : 0.0F);
         float var13 = this.selectAnimation.II1Il11l111II11IIl(var11 ? 1.0F : 0.0F);
         float var14 = Math.max(var13, var12 * 0.45F);
         if (var14 > 0.002F) {
            var1.drawRect(var4, var5, var6, 16.0F, var8.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * var14));
         }

         if (var13 > 0.002F) {
            float var15 = 12.0F * var13;
            var1.drawRect(var4, var5 + (16.0F - var15) / 2.0F, 2.0F, var15, var8.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var7));
         }

         if (var9 && this.description != null && !this.description.isBlank()) {
            HoverInfo.request(SectionPanel.t(this.label), SectionPanel.t(this.description));
         }

         Font var24 = Fonts.NEW_MEDIUM.getFont(5.2F);
         Color var16 = var8.getTextSecondary()
            .lI11lIl11Il11111llll()
            .IllI1l1l1(var8.getTextEnable().lI11lIl11Il11111llll(), Math.max(var13, var12 * 0.6F))
            .I1lllIIlIlll(var7);
         float var17 = var4 + 8.0F;
         boolean var18 = II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI().isRenderIcon();
         if (var18 && this.iconRenderer != null && this.iconRenderer.draw(var1, var17, var5 + 8.0F, 14.0F, var7)) {
            var17 += 14.0F;
         } else if (this.icon != null && var18) {
            this.icon.draw(var1, var17, var5 + 5.0F, var16);
            var17 += 9.0F;
         }

         String var19 = SectionPanel.t(this.label);
         var1.drawText(var24, var19, var17, var5 + (16.0F - var24.height()) / 2.0F, var16);
         String var20 = this.value == null ? null : this.value.get();
         if (var20 != null && !var20.isEmpty()) {
            Font var21 = Fonts.NEW_MEDIUM.getFont(5.0F);
            float var22 = var4 + var6 - 8.0F - (var17 + var24.width(var19)) - 6.0F;
            String var23;
            if (var22 == this.fitRoom && var21.getFont() == this.fitFont && var21.getSize() == this.fitSize && var20.equals(this.fitSource)) {
               var23 = this.fitShown;
            } else {
               var23 = fit(var21, var20, var22);
               this.fitSource = var20;
               this.fitRoom = var22;
               this.fitFont = var21.getFont();
               this.fitSize = var21.getSize();
               this.fitShown = var23;
            }

            if (!var23.isEmpty()) {
               var1.drawText(
                  var21,
                  var23,
                  var4 + var6 - 8.0F - var21.width(var23),
                  var5 + (16.0F - var21.height()) / 2.0F,
                  (this.accentValue ? var8.getPrimaryColor() : var8.getTextEnable()).lI11lIl11Il11111llll().I1lllIIlIlll(var7)
               );
               if (var9 && !var23.equals(var20)) {
                  HoverInfo.request(var19, var20);
               }
            }
         }
      }

      private boolean keyPressed(int var1, int var2, int var3) {
         return this.kind == SectionPanel.Entry.Kind.SETTING && this.row.keyPressed(var1, var2, var3);
      }

      private float height() {
         return switch (this.kind) {
            case CAPTION -> this.lead ? 10.0F : 16.0F;
            case SETTING -> this.row.height();
            default -> 16.0F;
            case CUSTOM -> this.customHeight;
         };
      }

      private static SectionPanel.Entry row(
         String var0, MenuGlyph var1, Supplier<String> var2, String var3, Runnable var4, Runnable var5, BooleanSupplier var6, boolean var7
      ) {
         return new SectionPanel.Entry(SectionPanel.Entry.Kind.ROW, var0, var1, var2, var3, var4, var5, var6, var7, null, 0.0F, null);
      }

      private void render(
         org.zenith.utility.render.display.base.Animation var1,
         int var2,
         int var3,
         float var4,
         float var5,
         float var6,
         float var7,
         ZenithStyle var8
      ) {
         switch (this.kind) {
            case CAPTION:
               Font var9 = Fonts.NEW_MEDIUM.getFont(this.customHeight > 0.0F ? this.customHeight : 4.0F);
               Color var10 = var8.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var7);
               float var11 = var5 + (16.0F - var9.height()) / 2.0F + 2.0F - (this.lead ? 6.0F : 0.0F);
               float var12 = var4 + 8.0F;
               if (this.icon != null) {
                  this.icon.draw(var1, var12, var11 + (var9.height() - 6.0F) / 2.0F, var10);
                  var12 += 9.5F;
               }

               var1.drawText(var9, HoverInfo.spaced(SectionPanel.t(this.label).toUpperCase(Locale.ROOT)), var12, var11, var10);
               break;
            case SETTING:
               this.row.render(var1, var2, var3, var4, var5, var6, var7);
               break;
            case ROW:
            default:
               this.renderTextRow(var1, var2, var3, var4, var5, var6, var7, var8);
               break;
            case CUSTOM:
               if (this.onClick != null || this.onRightClick != null) {
                  this.bounds = new MojangApi(var4, var5, var6, this.customHeight);
               }

               this.renderer.render(var1, var2, var3, var4, var5, var6, var7, var8);
         }
      }

      private boolean charTyped(char var1, int var2) {
         return this.kind == SectionPanel.Entry.Kind.SETTING && this.row.charTyped(var1, var2);
      }

      private static SectionPanel.Entry custom(float var0, SectionPanel.AsideRenderer var1) {
         return new SectionPanel.Entry(SectionPanel.Entry.Kind.CUSTOM, null, null, null, null, null, null, null, false, null, var0, var1);
      }

      private static String fit(Font var0, String var1, float var2) {
         if (var2 <= 0.0F) {
            return "";
         }

         if (var0.width(var1) <= var2) {
            return var1;
         }

         String var3 = "…";
         float var4 = var0.width(var3);
         if (var4 > var2) {
            return "";
         }

         int var5 = var1.length();

         while (var5 > 0 && var0.width(var1.substring(0, var5)) + var4 > var2) {
            var5--;
         }

         return var5 == 0 ? "" : var1.substring(0, var5) + var3;
      }

      private String charTyped(Font var1, String var2, float var3) {
         return null;
      }

      private boolean onMouseClicked(double var1, double var3, ll1111Il1l1l1lII111 var5) {
         if (this.kind == SectionPanel.Entry.Kind.SETTING) {
            return this.row.onMouseClicked(var1, var3, var5);
         }

         if ((this.kind == SectionPanel.Entry.Kind.ROW || this.kind == SectionPanel.Entry.Kind.CUSTOM)
            && this.bounds != null
            && this.bounds.contains(var1, var3)) {
            if (var5 == ll1111Il1l1l1lII111.wa && this.onRightClick != null) {
               this.onRightClick.run();
               II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(true);
               return true;
            } else if (this.onClick != null) {
               this.onClick.run();
               II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
               return true;
            } else {
               return false;
            }
         } else {
            return false;
         }
      }

      private static SectionPanel.Entry caption(String var0, boolean var1, MenuGlyph var2, float var3) {
         if (__avt == 23070) {
            SectionPanel.Entry var4 = new SectionPanel.Entry(SectionPanel.Entry.Kind.CAPTION, var0, var2, null, null, null, null, null, false, null, var3, null);
            var4.lead = var1;
            return var4;
         } else {
            throw new IllegalStateException();
         }
      }

      private boolean cullable() {
         return this.kind != SectionPanel.Entry.Kind.SETTING;
      }

      private static SectionPanel.Entry info(String var0, Supplier<String> var1, String var2) {
         return new SectionPanel.Entry(SectionPanel.Entry.Kind.ROW, var0, null, var1, var2, null, null, null, false, null, 0.0F, null);
      }

      private static SectionPanel.Entry custom(float var0, SectionPanel.AsideRenderer var1, Runnable var2, BooleanSupplier var3, Runnable var4) {
         return new SectionPanel.Entry(SectionPanel.Entry.Kind.CUSTOM, null, null, null, null, var2, var4, var3, false, null, var0, var1);
      }

      private boolean onMouseDragged(double var1, double var3) {
         return this.kind == SectionPanel.Entry.Kind.SETTING && this.row.onMouseDragged(var1, var3);
      }

      private static SectionPanel.Entry action(String var0, MenuGlyph var1, Supplier<String> var2, Runnable var3, String var4) {
         return new SectionPanel.Entry(SectionPanel.Entry.Kind.ROW, var0, var1, var2, var4, var3, null, null, true, null, 0.0F, null);
      }

      private static SectionPanel.Entry setting(InspectorRow var0) {
         if (__avt == 23070) {
            return new SectionPanel.Entry(SectionPanel.Entry.Kind.SETTING, null, null, null, null, null, null, null, false, var0, 0.0F, null);
         } else {
            throw new IllegalStateException();
         }
      }

      private void detach() {
         this.bounds = null;
      }

      enum Kind {
         CAPTION,
         SETTING,
         ROW,
         CUSTOM;

         private static final int __avt = __aetherealVaultGate();

         private static int __aetherealVaultGate() {
            return 23070;
         }

         private SectionPanel.Entry.Kind[] gIlsifIl() {
            return null;
         }
      }
   }

   public static final class HeaderAction {
      private final String key;
      private final MenuGlyph icon;
      private final String label;
      private final boolean primary;
      private final BooleanSupplier active;
      private final Runnable run;
      private final String hintTitle;
      private final String hintText;
      private static final int __avt = 23070;

      @Override
      public final String toString() {
         return "HeaderAction[" + "key=" + this.key + ", " + "icon=" + this.icon + ", " + "label=" + this.label + ", " + "primary=" + this.primary + ", " + "active=" + this.active + ", " + "run=" + this.run + ", " + "hintTitle=" + this.hintTitle + ", " + "hintText=" + this.hintText + "]";
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.key, this.icon, this.label, this.primary, this.active, this.run, this.hintTitle, this.hintText);
      }

      public HeaderAction(String var1, MenuGlyph var2, String var3, boolean var4, BooleanSupplier var5, Runnable var6, String var7, String var8) {
         this.key = var1;
         this.icon = var2;
         this.label = var3;
         this.primary = var4;
         this.active = var5;
         this.run = var6;
         this.hintTitle = var7;
         this.hintText = var8;
      }

      public boolean hintTitle_R1() {
         return false;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   @FunctionalInterface
   protected interface IconRenderer {
      boolean draw(org.zenith.utility.render.display.base.Animation var1, float var2, float var3, float var4, float var5);
   }

   protected final class RowBuilder {
      private SectionPanel.IconRenderer iconRenderer;
      private final String label;
      private final List<SectionPanel.Entry> target;
      private MenuGlyph icon;
      private Supplier<String> value;
      private String description;
      private Runnable onClick;
      private Runnable onRightClick;
      private BooleanSupplier selected;
      private boolean accentValue;
      private static final int __avt = 23070;

      public void add() {
         SectionPanel.Entry var1 = SectionPanel.Entry.row(
            this.label, this.icon, this.value, this.description, this.onClick, this.onRightClick, this.selected, this.accentValue
         );
         var1.iconRenderer = this.iconRenderer;
         this.target.add(var1);
      }

      public SectionPanel.RowBuilder value(Supplier<String> var1) {
         this.value = var1;
         return this;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public SectionPanel.RowBuilder iconRenderer(SectionPanel.IconRenderer var1) {
         if (__avt == 23070) {
            this.iconRenderer = var1;
            return this;
         } else {
            throw new IllegalStateException();
         }
      }

      public SectionPanel.RowBuilder onClick(Runnable var1) {
         this.onClick = var1;
         return this;
      }

      public SectionPanel.RowBuilder accent() {
         this.accentValue = true;
         return this;
      }

      public void addAside() {
         SectionPanel.Entry var1 = SectionPanel.Entry.row(
            this.label, this.icon, this.value, this.description, this.onClick, this.onRightClick, this.selected, this.accentValue
         );
         var1.iconRenderer = this.iconRenderer;
         SectionPanel.this.asideEntries.add(var1);
      }

      public SectionPanel.RowBuilder onRightClick(Runnable var1) {
         this.onRightClick = var1;
         return this;
      }

      public SectionPanel.RowBuilder icon(MenuGlyph var1) {
         if (__avt == 23070) {
            this.icon = var1;
            return this;
         } else {
            throw new IllegalStateException();
         }
      }

      public SectionPanel.RowBuilder description(String var1) {
         this.description = var1;
         return this;
      }

      private RowBuilder(String var2, List<SectionPanel.Entry> var3) {
         this.label = var2;
         this.target = var3;
      }

      public SectionPanel.RowBuilder selected(BooleanSupplier var1) {
         this.selected = var1;
         return this;
      }
   }
}
