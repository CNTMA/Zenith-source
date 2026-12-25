package org.zenith.client.screens.nlgui.panel;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.zenith.Color;
import org.zenith.I1llIl11Il;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.Animation;
import org.zenith.Ill111IlI11l;
import org.zenith.KeybindSetting;
import org.zenith.Setting;
import org.zenith.ll1111Il1l1l1lII111;
import org.zenith.ll1I1l1IlIl1111l111l1111lIl;
import org.zenith.ll1lIl1II1IIl1l;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.modules.impl.render.Interface;
import org.zenith.client.modules.impl.render.Menu;
import org.zenith.client.screens.nlgui.HoverInfo;
import org.zenith.client.screens.nlgui.MenuGlyph;
import org.zenith.client.screens.nlgui.style.GuiStyle;
import org.zenith.client.screens.nlgui.style.StyleManager;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.MojangApi;

public class InterfaceSectionPanel extends SectionPanel {
   private static final int TAB_THEME = 0;
   private static final int TAB_HUD = 1;
   private static final int CARD_COLUMNS = 2;
   private static final float CARD_GAP = 5.0F;
   private static final float CARD_PREVIEW = 28.0F;
   private static final float CARD_LABEL = 13.0F;
   private static final float CARD_HEIGHT = 41.0F;
   private static final float HUD_ROW_HEIGHT = 16.0F;
   private static final float HUD_HEADER_HEIGHT = 28.0F;
   private static final float SWITCH_WIDTH = 9.0F;
   private static final float SWITCH_HEIGHT = 5.0F;
   private static final float SWITCH_KNOB = 3.0F;
   private static final float EMPTY_HEIGHT = 22.0F;
   private static final String GROUP_COMBAT = "gui.interface.hud.group.combat";
   private static final String GROUP_INFO = "gui.interface.hud.group.info";
   private static final String GROUP_CONTROL = "gui.interface.hud.group.control";
   private static final String GROUP_CLIENT = "gui.interface.hud.group.client";
   private static final String GROUP_OTHER = "gui.interface.hud.group.other";
   private static final String[] GROUP_ORDER = new String[]{
      "gui.interface.hud.group.combat",
      "gui.interface.hud.group.info",
      "gui.interface.hud.group.control",
      "gui.interface.hud.group.client",
      "gui.interface.hud.group.other"
   };
   private static final Map<String, String> GROUPS = new HashMap<>();
   private static final Map<String, MenuGlyph> GLYPHS = new HashMap<>();
   private static final String[] HINTS = new String[]{"gui.interface.hud.hint.pick", "gui.interface.hud.hint.toggle", "gui.interface.hud.hint.drag"};
   private final Map<ZenithStyle, MojangApi> cardBounds = new LinkedHashMap<>();
   private final Map<ZenithStyle, Animation> cardHover = new HashMap<>();
   private final Map<ll1lIl1II1IIl1l, MojangApi> switchBounds = new LinkedHashMap<>();
   private final Map<ll1lIl1II1IIl1l, Animation> switchKnob = new HashMap<>();
   private final Map<ll1lIl1II1IIl1l, Animation> rowHover = new HashMap<>();
   private final Map<ll1lIl1II1IIl1l, Animation> rowSelect = new HashMap<>();
   private final Animation countBar = new Animation(220L, 0.0F, Ill111IlI11l.ll1I1II1Il);
   private ll1lIl1II1IIl1l selectedElement;
   private String lastSignature = "";
   private ZenithStyle lastStyle;
   private final KeybindSetting menuBind = new InterfaceSectionPanel.MenuBindSetting();
   private static final int __avt = __aetherealVaultGate();

   private static StyleManager styles() {
      return II1Il11l111II11IIl.l1I1IlllIlI().MojangApi();
   }

   private void drawSwitch(
      org.zenith.utility.render.display.base.Animation var1, float var2, float var3, float var4, boolean var5, float var6, ZenithStyle var7
   ) {
      var1.drawRect(var2, var3, 9.0F, 5.0F, var7.getFieldSurfaceBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var6 * 3.0F));
      var1.drawRoundedBorder(
         var2,
         var3,
         9.0F,
         5.0F,
         0.1F,
         org.zenith.utility.render.display.base.II1Il11l111II11IIl.RO,
         var7.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(var6 * (var5 ? 6.0F : 4.0F))
      );
      float var8 = var2 + 1.0F + 4.0F * var4;
      var1.drawRect(
         var8,
         var3 + 1.0F,
         3.0F,
         3.0F,
         var7.getTextTertiary().lI11lIl11Il11111llll().IllI1l1l1(var7.getPrimaryColor().lI11lIl11Il11111llll(), var4).I1lllIIlIlll(var6)
      );
   }

   private static String elementTag(ll1lIl1II1IIl1l var0) {
      ArrayList var1 = new ArrayList(2);
      if (var0.Illl1ll1III()) {
         var1.add(t("gui.interface.hud.tag.conditional"));
      }

      if (var0.II1IIII11lI11()) {
         var1.add(t("gui.interface.hud.tag.locked"));
      }

      if (Math.abs(var0.l1lllIl1IIllI1l1l11IlI().IlIIl1IIl1IlI1IIl1Il1() - 100.0F) >= 1.0F) {
         var1.add(Math.round(var0.l1lllIl1IIllI1l1l11IlI().IlIIl1IIl1IlI1IIl1Il1()) + "%");
      }

      return String.join(" · ", var1);
   }

   @Override
   public void tick() {
      super.tick();
      String var1 = this.getActiveTab() + "|" + this.searchQuery();
      ZenithStyle var2 = styles().getCurrentStyle();
      if (!var1.equals(this.lastSignature) || var2 != this.lastStyle) {
         this.lastSignature = var1;
         this.lastStyle = var2;
         this.invalidate();
      }
   }

   @Override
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
      List var9 = Interface.hr.ll1IIlII1Ill();
      int var10 = var9.size();
      int var11 = 0;

      for (ll1lIl1II1IIl1l var13 : var9) {
         if (var13.isEnabled()) {
            var11++;
         }
      }

      Font var20 = Fonts.NEW_MEDIUM.getFont(5.0F);
      Font var21 = Fonts.NEW_MEDIUM.getFont(5.0F);
      String var14 = t("gui.interface.hud.shown");
      String var15 = var11 + " / " + var10;
      float var16 = var5 + 3.0F;
      var1.drawText(var20, var14, var4 + 8.0F, var16, var8.getTextSecondary().lI11lIl11Il11111llll().I1lllIIlIlll(var7));
      var1.drawText(var21, var15, var4 + var6 - 8.0F - var21.width(var15), var16, var8.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var7));
      float var17 = var6 - 16.0F;
      float var18 = var16 + var20.height() + 5.0F;
      var1.drawRoundedRect(
         var4 + 8.0F,
         var18,
         var17,
         2.0F,
         org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.0F),
         var8.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(var7)
      );
      float var19 = this.countBar.II1Il11l111II11IIl(var10 == 0 ? 0.0F : (float)var11 / var10);
      if (var19 > 0.001F) {
         var1.drawRoundedRect(
            var4 + 8.0F,
            var18,
            Math.max(2.0F, var17 * var19),
            2.0F,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.0F),
            var8.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var7)
         );
      }
   }

   @Override
   protected String sectionDescription() {
      return "gui.interface.desc";
   }

   private void toggleElement(ll1lIl1II1IIl1l var1) {
      var1.toggle();
      ll1I1l1IlIl1111l111l1111lIl var2 = II1Il11l111II11IIl.l1I1IlllIlI().Animation();
      var2.II1Il11l111II11IIl(var1.isEnabled() ? var2.IlI1l1IIlIlI1llI1IllI1II1 : var2.ll1l1IlII);
   }

   private void renderHudRow(
      org.zenith.utility.render.display.base.Animation var1,
      int var2,
      int var3,
      float var4,
      float var5,
      float var6,
      float var7,
      ZenithStyle var8,
      ll1lIl1II1IIl1l var9
   ) {
      MojangApi var10 = new MojangApi(var4, var5, var6, 16.0F);
      boolean var11 = var10.contains(var2, var3);
      float var12 = this.rowHover
         .computeIfAbsent(var9, var0 -> new Animation(120L, 0.0F, Ill111IlI11l.ll1I1II1Il))
         .II1Il11l111II11IIl(var11 ? 1.0F : 0.0F);
      float var13 = this.rowSelect
         .computeIfAbsent(var9, var0 -> new Animation(140L, 0.0F, Ill111IlI11l.ll1I1II1Il))
         .II1Il11l111II11IIl(var9 == this.selectedElement ? 1.0F : 0.0F);
      float var14 = Math.max(var13, var12 * 0.45F);
      if (var14 > 0.002F) {
         var1.drawRect(var4, var5, var6, 16.0F, var8.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * var14));
      }

      if (var13 > 0.002F) {
         float var15 = 11.0F * var13;
         var1.drawRect(var4, var5 + (16.0F - var15) / 2.0F, 2.0F, var15, var8.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var7));
      }

      boolean var34 = var9.isEnabled();
      Font var16 = Fonts.NEW_MEDIUM.getFont(5.01F);
      String var17 = t(var34 ? "gui.value.on" : "gui.value.off");
      float var18 = var16.width(var17);
      float var19 = Math.max(var16.width(t("gui.value.on")), var16.width(t("gui.value.off")));
      float var20 = var4 + var6 - 8.0F;
      float var21 = var20 - var19 - GuiStyle.PADDING.intValue() - 9.0F;
      MojangApi var22 = new MojangApi(var21, var5, var20 - var21, 16.0F);
      this.switchBounds.put(var9, var22);
      boolean var23 = var22.contains(var2, var3);
      String var24 = elementName(var9);
      if (var11) {
         HoverInfo.request(var24, t(var23 ? "gui.interface.hud.show.desc" : "gui.interface.hud.row.desc"));
      }

      Color var25 = var8.getTextSecondary()
         .lI11lIl11Il11111llll()
         .IllI1l1l1(var8.getTextEnable().lI11lIl11Il11111llll(), Math.max(var13, var12 * 0.6F))
         .I1lllIIlIlll(var7);
      float var26 = var4 + 8.0F;
      if (II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI().isRenderIcon()) {
         MenuGlyph var27 = GLYPHS.getOrDefault(var9.getName(), MenuGlyph.INTERFACE);
         var27.draw(var1, var26, var5 + 5.0F, var25);
         var26 += 9.0F;
      }

      Font var35 = Fonts.NEW_MEDIUM.getFont(5.2F);
      Font var28 = Fonts.NEW_REGULAR.getFont(4.4F);
      String var29 = elementTag(var9);
      float var30 = var21 - GuiStyle.PADDING.intValue() - var26;
      float var31 = var29.isEmpty() ? 0.0F : var28.width(var29) + GuiStyle.PADDING.intValue();
      String var32 = fit(var35, var24, var30 - var31);
      var1.drawText(var35, var32, var26, var5 + (16.0F - var35.height()) / 2.0F, var25);
      if (!var29.isEmpty() && var35.width(var32) + var31 <= var30) {
         var1.drawText(
            var28,
            var29,
            var26 + var35.width(var32) + GuiStyle.PADDING.intValue(),
            var5 + (16.0F - var28.height()) / 2.0F,
            var8.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * 0.85F)
         );
      }

      var1.drawText(
         var16,
         var17,
         var20 - var19,
         var5 + (16.0F - var16.height()) / 2.0F,
         (var34 ? var8.getTextEnable() : var8.getTextTertiary()).lI11lIl11Il11111llll().I1lllIIlIlll(var7)
      );
      float var33 = this.switchKnob
         .computeIfAbsent(var9, var0 -> new Animation(140L, 0.0F, Ill111IlI11l.I1I11lIII111lIll1))
         .II1Il11l111II11IIl(var34 ? 1.0F : 0.0F);
      this.drawSwitch(var1, var21, var5 + 5.5F, var33, var23, var7, var8);
   }

   @Override
   protected float mainHeaderHeight() {
      return this.getActiveTab() == 1 ? 28.0F : 0.0F;
   }

   @Override
   public boolean onMouseClicked(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      MojangApi var6 = this.mainViewport();
      if (var5 == ll1111Il1l1l1lII111.vZ && var6 != null && var6.contains(var1, var3)) {
         for (Map.Entry var8 : this.switchBounds.entrySet()) {
            if (((MojangApi)var8.getValue()).contains(var1, var3)) {
               this.toggleElement((ll1lIl1II1IIl1l)var8.getKey());
               return true;
            }
         }

         for (Map.Entry var10 : this.cardBounds.entrySet()) {
            if (((MojangApi)var10.getValue()).contains(var1, var3)) {
               styles().setCurrentStyle((ZenithStyle)var10.getKey());
               II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
               this.invalidate();
               return true;
            }
         }
      }

      return super.onMouseClicked(var1, var3, var5);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void openHudElementSettings(ll1lIl1II1IIl1l var1) {
      this.selectedElement = var1;
      this.selectTab(1);
      this.invalidate();
   }

   private static boolean matches(String var0, String var1) {
      return var1.isEmpty() || var0.toLowerCase(Locale.ROOT).contains(var1);
   }

   static {
      GROUPS.put("TargetHud", "gui.interface.hud.group.combat");
      GROUPS.put("ArmorHud", "gui.interface.hud.group.combat");
      GROUPS.put("Cooldowns", "gui.interface.hud.group.combat");
      GROUPS.put("Potions", "gui.interface.hud.group.combat");
      GROUPS.put("TargetPotions", "gui.interface.hud.group.combat");
      GROUPS.put("Staffs", "gui.interface.hud.group.combat");
      GROUPS.put("Information", "gui.interface.hud.group.info");
      GROUPS.put("Coordinates", "gui.interface.hud.group.info");
      GROUPS.put("TimerBar", "gui.interface.hud.group.info");
      GROUPS.put("ScoreBoard", "gui.interface.hud.group.info");
      GROUPS.put("AnimatedTab", "gui.interface.hud.group.info");
      GROUPS.put("Events", "gui.interface.hud.group.info");
      GROUPS.put("Inventory", "gui.interface.hud.group.info");
      GROUPS.put("Party", "gui.interface.hud.group.info");
      GROUPS.put("Keybinds", "gui.interface.hud.group.control");
      GROUPS.put("ItemBinds", "gui.interface.hud.group.control");
      GROUPS.put("HootBar", "gui.interface.hud.group.control");
      GROUPS.put("Logo", "gui.interface.hud.group.client");
      GROUPS.put("Watermark", "gui.interface.hud.group.client");
      GROUPS.put("Notifications", "gui.interface.hud.group.client");
      GROUPS.put("MusicInfo", "gui.interface.hud.group.client");
      GLYPHS.put("TargetHud", MenuGlyph.TARGET);
      GLYPHS.put("ArmorHud", MenuGlyph.CHESTPLATE);
      GLYPHS.put("Cooldowns", MenuGlyph.TIMER);
      GLYPHS.put("Potions", MenuGlyph.POTION);
      GLYPHS.put("TargetPotions", MenuGlyph.POTION);
      GLYPHS.put("Staffs", MenuGlyph.SHIELD);
      GLYPHS.put("Information", MenuGlyph.CLIENT);
      GLYPHS.put("Coordinates", MenuGlyph.GPS);
      GLYPHS.put("TimerBar", MenuGlyph.TIMER);
      GLYPHS.put("ScoreBoard", MenuGlyph.CONFIGS);
      GLYPHS.put("AnimatedTab", MenuGlyph.FRIENDS);
      GLYPHS.put("Events", MenuGlyph.WORLD);
      GLYPHS.put("Inventory", MenuGlyph.STORAGE);
      GLYPHS.put("Party", MenuGlyph.FRIENDS);
      GLYPHS.put("Keybinds", MenuGlyph.KEY);
      GLYPHS.put("ItemBinds", MenuGlyph.ITEMS);
      GLYPHS.put("HootBar", MenuGlyph.SLOT);
      GLYPHS.put("Logo", MenuGlyph.CLIENT);
      GLYPHS.put("Watermark", MenuGlyph.PIN);
      GLYPHS.put("Notifications", MenuGlyph.CHAT);
      GLYPHS.put("MusicInfo", MenuGlyph.SOUND);
   }

   public boolean isHudTab() {
      return this.getActiveTab() == 1;
   }

   private void renderNoMatch(
      org.zenith.utility.render.display.base.Animation var1,
      int var2,
      int var3,
      float var4,
      float var5,
      float var6,
      float var7,
      ZenithStyle var8
   ) {
      Font var9 = Fonts.NEW_REGULAR.getFont(4.8F);
      String var10 = fit(var9, t("gui.interface.search.empty"), var6 - 16.0F);
      var1.drawText(
         var9,
         var10,
         var4 + (var6 - var9.width(var10)) / 2.0F,
         var5 + (22.0F - var9.height()) / 2.0F,
         var8.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var7)
      );
   }

   @Override
   protected void build() {
      this.tabs("gui.interface.tab.theme", "gui.interface.tab.hud");
      this.tabIcons(MenuGlyph.COLOR, MenuGlyph.INTERFACE);
      switch (this.getActiveTab()) {
         case 1:
            this.buildHud();
            break;
         default:
            this.buildTheme();
      }
   }

   @Override
   public void render(org.zenith.utility.render.display.base.Animation var1, int var2, int var3, float var4, float var5, float var6) {
      this.cardBounds.clear();
      this.switchBounds.clear();
      super.render(var1, var2, var3, var4, var5, var6);
   }

   private void renderCardRow(
      org.zenith.utility.render.display.base.Animation var1,
      int var2,
      int var3,
      float var4,
      float var5,
      float var6,
      float var7,
      ZenithStyle var8,
      List<ZenithStyle> var9,
      int var10
   ) {
      float var11 = var6 - 16.0F;
      float var12 = (var11 - 5.0F) / 2.0F;

      for (int var13 = 0; var13 < 2; var13++) {
         int var14 = var10 + var13;
         if (var14 >= var9.size()) {
            return;
         }

         this.renderCard(var1, var2, var3, (ZenithStyle)var9.get(var14), var4 + 8.0F + var13 * (var12 + 5.0F), var5, var12, var7, var8);
      }
   }

   private void buildTheme() {
      String var1 = this.searchQuery();
      StyleManager var2 = styles();
      ArrayList var3 = new ArrayList();

      for (ZenithStyle var5 : var2.getStyles()) {
         if (matches(styleName(var5), var1)) {
            var3.add(var5);
         }
      }

      boolean var7 = !var1.isEmpty();
      if (!var7) {
         this.buildMenuWindow();
         this.gap(GuiStyle.PADDING.intValue() * 2.0F);
         this.caption("gui.interface.caption.look");

         for (Setting var6 : Interface.hr.IIlIIl1ll1lIl1ll111I()) {
            this.setting(var6);
         }

         this.gap(GuiStyle.PADDING.intValue() * 2.0F);
      }

      this.caption("gui.interface.caption.styles");
      if (var3.isEmpty()) {
         this.custom(22.0F, this::renderNoMatch);
      } else {
         for (byte var9 = 0; var9 < var3.size(); var9 += 2) {
            byte var11 = var9;
            this.custom(
               46.0F,
               (var3x, var4, var5x, var6x, var7x, var8, var9x, var10x) -> this.renderCardRow(var3x, var4, var5x, var6x, var7x, var8, var9x, var10x, var3, var11)
            );
         }
      }

      ZenithStyle var10 = var2.getCurrentStyle();
      if (var10 != null) {
         this.asideCaption("gui.interface.caption.colors");
         this.asideSetting(var10.getPrimaryColor());
         this.asideSetting(var10.getSecondaryPrimaryColor());
         this.asideSetting(var10.getTextEnable());
         this.asideSetting(var10.getTextSecondary());
         this.asideSetting(var10.getTextTertiary());
         this.asideSetting(var10.getLeftBackground());
         this.asideSetting(var10.getRightBackground());
         this.asideSetting(var10.getHudBackground());
         this.asideSetting(var10.getFriendColor());
      }
   }

   private void buildHud() {
      List var1 = Interface.hr.ll1IIlII1Ill();
      if (this.selectedElement != null && !var1.contains(this.selectedElement)) {
         this.selectedElement = null;
      }

      String var2 = this.searchQuery();
      LinkedHashMap var3 = new LinkedHashMap();

      for (String var7 : GROUP_ORDER) {
         var3.put(var7, new ArrayList());
      }

      for (ll1lIl1II1IIl1l var14 : var1) {
         if (matches(elementName(var14), var2) || matches(var14.getName(), var2)) {
            ((List)var3.get(GROUPS.getOrDefault(var14.getName(), "gui.interface.hud.group.other"))).add(var14);
         }
      }

      boolean var13 = false;

      for (String var8 : GROUP_ORDER) {
         List var9 = (List)var3.get(var8);
         if (!var9.isEmpty()) {
            var13 = true;
            this.caption(var8);

            for (ll1lIl1II1IIl1l var11 : var9) {
               this.custom(
                  16.0F,
                  (var2x, var3x, var4, var5, var6, var7x, var8x, var9x) -> this.renderHudRow(var2x, var3x, var4, var5, var6, var7x, var8x, var9x, var11),
                  () -> this.toggleElement(var11),
                  () -> var11 == this.selectedElement,
                  () -> {
                     this.selectedElement = var11;
                     this.resetAsideScroll();
                     this.invalidate();
                  }
               );
            }
         }
      }

      if (!var13) {
         this.custom(22.0F, this::renderNoMatch);
      }

      this.buildHudAside();
   }

   @Override
   protected MenuGlyph headerIcon() {
      if (__avt == 23070) {
         return MenuGlyph.INTERFACE;
      } else {
         throw new IllegalStateException();
      }
   }

   private void buildHudAside() {
      ll1lIl1II1IIl1l var1 = this.selectedElement;
      if (var1 == null) {
         this.asideCaption("gui.interface.caption.actions");

         for (Setting var8 : Interface.hr.Illl1II1l1IlIl1ll11l()) {
            this.asideSetting(var8);
         }

         this.asideCaption("gui.interface.caption.panels");
         ZenithStyle var6 = styles().getCurrentStyle();
         if (var6 != null) {
            this.asideSetting(var6.getHudBackground());
         }

         for (Setting var14 : Interface.hr.Ill1I1ll1Il1I1l1I1IllIIII()) {
            this.asideSetting(var14);
         }

         this.asideCaption("gui.interface.caption.layout");

         for (Setting var15 : Interface.hr.IIIII1lllIlIIlIl1111lll11l11l()) {
            this.asideSetting(var15);
         }

         this.asideCaption("gui.interface.caption.behaviour");

         for (Setting var16 : Interface.hr.I1l11II1ll()) {
            this.asideSetting(var16);
         }

         this.asideCaption("gui.interface.caption.game");

         for (Setting var17 : Interface.hr.IIlII11ll1lII11l1llllIlllIII()) {
            this.asideSetting(var17);
         }

         this.asideCaption("gui.interface.caption.element");
         this.asideCustom(this.hintsHeight(), this::renderHints);
      } else {
         List var2 = var1.l1IllI1l11();
         if (!var2.isEmpty()) {
            this.asideCaption(elementName(var1));

            for (Setting var4 : var2) {
               this.asideSetting(var4);
            }

            this.asideCaption(t("gui.interface.caption.display"));
         } else {
            this.asideCaption(elementName(var1));
         }

         for (Setting var13 : var1.llI1lIIIIl1IlIIIIlII1llIII1ll()) {
            this.asideSetting(var13);
         }
      }
   }

   private float hintsHeight() {
      Font var1 = hintFont();
      float var2 = this.asideWidth() - 16.0F - 7.0F;
      float var3 = 6.0F;

      for (String var7 : HINTS) {
         var3 += wrapText(t(var7), var1, var2, 3).size() * (var1.height() + 2.0F) + 5.0F;
      }

      return var3;
   }

   private static String elementName(ll1lIl1II1IIl1l var0) {
      String var1 = "gui.interface.hud.name." + var0.getName();
      String var2 = t(var1);
      return var2.equals(var1) ? var0.getName() : var2;
   }

   public boolean headerTitle(String var1, String var2) {
      return false;
   }

   private void buildMenuWindow() {
      this.caption("gui.interface.caption.menuWindow");
      this.setting(this.menuBind);

      for (Setting var2 : Menu.iH.IllIl1l111I11l11Il()) {
         this.setting(var2);
      }

      for (Setting var4 : Menu.iH.lI11l1Il1l1llllIlIll_R1()) {
         this.setting(var4);
      }
   }

   @Override
   protected String headerTitle() {
      if (__avt == 23070) {
         return "Interface";
      } else {
         throw new IllegalStateException();
      }
   }

   private void renderHints(
      org.zenith.utility.render.display.base.Animation var1,
      int var2,
      int var3,
      float var4,
      float var5,
      float var6,
      float var7,
      ZenithStyle var8
   ) {
      Font var9 = hintFont();
      float var10 = var6 - 16.0F - 7.0F;
      float var11 = var5 + 6.0F;

      for (String var15 : HINTS) {
         var1.drawRoundedRect(
            var4 + 8.0F,
            var11 + var9.height() / 2.0F - 1.0F,
            2.0F,
            2.0F,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.0F),
            var8.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * 0.8F)
         );

         for (String var17 : wrapText(t(var15), var9, var10, 3)) {
            var1.drawText(var9, var17, var4 + 8.0F + 7.0F, var11, var8.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var7));
            var11 += var9.height() + 2.0F;
         }

         var11 += 5.0F;
      }
   }

   private void renderCard(
      org.zenith.utility.render.display.base.Animation var1,
      int var2,
      int var3,
      ZenithStyle var4,
      float var5,
      float var6,
      float var7,
      float var8,
      ZenithStyle var9
   ) {
      boolean var10 = var4 == styles().getCurrentStyle();
      MojangApi var11 = new MojangApi(var5, var6, var7, 41.0F);
      this.cardBounds.put(var4, var11);
      boolean var12 = var11.contains(var2, var3);
      float var13 = this.cardHover
         .computeIfAbsent(var4, var0 -> new Animation(140L, 0.0F, Ill111IlI11l.ll1I1II1Il))
         .II1Il11l111II11IIl(var12 ? 1.0F : 0.0F);
      if (var12) {
         HoverInfo.request(styleName(var4), t("gui.interface.style.desc"));
      }

      org.zenith.utility.render.display.base.II1Il11l111II11IIl var14 = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(
         GuiStyle.ROUND.intValue() * 0.6F
      );
      var1.drawRoundedRect(
         var5,
         var6,
         var7,
         41.0F,
         var14,
         var9.getFieldSurfaceBackground()
            .lI11lIl11Il11111llll()
            .IllI1l1l1(var9.getDisableActiveBg().lI11lIl11Il11111llll(), 0.35F + var13 * 0.5F)
            .I1lllIIlIlll(var8)
      );
      float var15 = var5 + 3.0F;
      float var16 = var6 + 3.0F;
      float var17 = var7 - 6.0F;
      float var18 = 22.0F;
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var19 = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(3.0F);
      float var20 = var17 * 0.34F;
      var1.drawRoundedRect(var15, var16, var17, var18, var19, var4.getRightBackground().lI11lIl11Il11111llll().IlI11I1llI1IIlIIIIlII1l1(255).I1lllIIlIlll(var8));
      var1.drawRoundedRect(
         var15,
         var16,
         var20,
         var18,
         org.zenith.utility.render.display.base.II1Il11l111II11IIl.lll11lIl1IlllI11lIlI1IlIlIIIIl(3.0F, 3.0F),
         var4.getLeftBackground().lI11lIl11Il11111llll().IlI11I1llI1IIlIIIIlII1l1(255).I1lllIIlIlll(var8)
      );
      float var21 = var20 - 5.0F;
      var1.drawRoundedRect(
         var15 + 2.5F,
         var16 + 3.5F,
         var21,
         1.8F,
         org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(0.9F),
         var4.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var8)
      );
      var1.drawRoundedRect(
         var15 + 2.5F,
         var16 + 8.0F,
         var21 * 0.7F,
         1.3F,
         org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(0.65F),
         var4.getTextTertiary().lI11lIl11Il11111llll().IlI11I1llI1IIlIIIIlII1l1(255).I1lllIIlIlll(var8 * 0.7F)
      );
      var1.drawRoundedRect(
         var15 + 2.5F,
         var16 + 12.0F,
         var21 * 0.85F,
         1.3F,
         org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(0.65F),
         var4.getTextTertiary().lI11lIl11Il11111llll().IlI11I1llI1IIlIIIIlII1l1(255).I1lllIIlIlll(var8 * 0.5F)
      );
      float var22 = var15 + var20 + 3.0F;
      float var23 = var17 - var20 - 6.0F;
      var1.drawRoundedRect(
         var22,
         var16 + 3.5F,
         var23 * 0.8F,
         1.8F,
         org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(0.9F),
         var4.getTextEnable().lI11lIl11Il11111llll().IlI11I1llI1IIlIIIIlII1l1(255).I1lllIIlIlll(var8 * 0.8F)
      );
      var1.drawRoundedRect(
         var22,
         var16 + 8.0F,
         var23 * 0.55F,
         1.3F,
         org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(0.65F),
         var4.getTextSecondary().lI11lIl11Il11111llll().IlI11I1llI1IIlIIIIlII1l1(255).I1lllIIlIlll(var8 * 0.55F)
      );
      var1.drawRoundedRect(
         var22,
         var16 + 12.0F,
         var23 * 0.68F,
         1.3F,
         org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(0.65F),
         var4.getTextTertiary().lI11lIl11Il11111llll().IlI11I1llI1IIlIIIIlII1l1(255).I1lllIIlIlll(var8 * 0.5F)
      );
      var1.drawRoundedRect(
         var22 + var23 - 5.0F,
         var16 + var18 - 5.5F,
         5.0F,
         2.4F,
         org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.2F),
         var4.getSecondaryPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var8)
      );
      var1.drawRoundedBorder(var15, var16, var17, var18, 0.3F, var19, var4.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(var8 * 2.0F));
      Font var24 = Fonts.NEW_MEDIUM.getFont(4.8F);
      float var25 = var6 + 28.0F + (13.0F - var24.height()) / 2.0F - 1.0F;
      float var26 = var7 - 8.0F - (var10 ? 9.0F : 0.0F);
      String var27 = fit(var24, styleName(var4), var26);
      var1.drawText(
         var24,
         var27,
         var5 + 4.0F,
         var25,
         (var10 ? var9.getTextEnable() : var9.getTextSecondary()).lI11lIl11Il11111llll().I1lllIIlIlll(var8 * (var10 ? 1.0F : 0.75F + var13 * 0.25F))
      );
      if (var10) {
         MenuGlyph.CHECK.draw(var1, var5 + var7 - 4.0F - 6.0F, var6 + 28.0F + 3.5F - 1.0F, var9.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var8));
      }

      Color var28 = var10
         ? var9.getPrimaryColor().lI11lIl11Il11111llll().CosmeticsCatalog(0.5F)
         : var9.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(2.0F + var13 * 1.5F);
      var1.drawRoundedBorder(var5, var6, var7, 41.0F, 0.2F, var14, var28.I1lllIIlIlll(var8));
   }

   private static String styleName(ZenithStyle var0) {
      return var0.getName() != null && !var0.getName().isBlank() ? var0.getName() : "Style";
   }

   @Override
   protected String emptyText() {
      return "gui.section.empty";
   }

   private static Font hintFont() {
      return Fonts.NEW_REGULAR.getFont(4.4F);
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

   public static final class MenuBindSetting extends KeybindSetting {
      private static final int __avt = 23070;

      @Override
      public void safe(JsonObject var1) {
      }

      private MenuBindSetting() {
         super("gui.interface.menu.bind", "gui.interface.menu.bind.desc");
      }

      @Override
      public int getKeyCode() {
         if (__avt == 23070) {
            return Menu.iH.getKeyCode();
         } else {
            throw new IllegalStateException();
         }
      }

      @Override
      public void setBind(int var1, int var2) {
         if (var1 != -1) {
            Menu.iH.setKeyCode(var1);
            Menu.iH.setKeyModifiers(I1llIl11Il.Il11II1lIl1II1l1IIlI(var2));
         }
      }

      @Override
      public int getModifiers() {
         if (__avt == 23070) {
            return Menu.iH.getKeyModifiers();
         } else {
            throw new IllegalStateException();
         }
      }

      @Override
      public void load(JsonObject var1) {
      }

      @Override
      public String getNameKey() {
         return I1llIl11Il.lI1lIIlIIll1(Menu.iH.getKeyCode(), Menu.iH.getKeyModifiers());
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
