/*
 * Decompiled with CFR 0.152.
 */
package org.zenith.client.screens.nlgui.panel.tools;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import net.minecraft.client.util.math.Vector2f;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import org.zenith.Color;
import org.zenith.I1111lII1IIl1Il1I1lIIIlI11llI;
import org.zenith.I1Il1lIll;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.Il1ll111lIIlI1ll11lIIl;
import org.zenith.TextBox;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.base.font.MsdfRenderer;
import org.zenith.client.modules.impl.misc.AutoBuy;
import org.zenith.client.screens.nlgui.HoverInfo;
import org.zenith.client.screens.nlgui.MenuGlyph;
import org.zenith.client.screens.nlgui.NLMenuScreen;
import org.zenith.client.screens.nlgui.panel.tools.AutoSborToolPanel;
import org.zenith.client.screens.nlgui.panel.tools.ToolTab;
import org.zenith.client.screens.nlgui.style.GuiStyle;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.l11llI1Ill1IllIIlI1lllIIlIII;
import org.zenith.lI11l1I1l11;
import org.zenith.lI11l1lIlIlI1l;
import org.zenith.ll1111Il1l1l1lII111;
import org.zenith.ll1lI111IIIIIIIlIl11I11II;
import org.zenith.lll111ll1I1l11l1;
import org.zenith.utility.render.display.base.Animation;
import org.zenith.utility.render.display.base.MojangApi;

public class AutoBuyToolPanel
extends ToolTab {
    private static final float EXTRA_WIDTH = 20.0f;
    private static final float PAD = 6.0f;
    private static final float COL_GAP = 6.0f;
    private static final float SIDE_WIDTH = 92.0f;
    private static final float INSPECTOR_WIDTH = 138.0f;
    private static final float STRIP_HEIGHT = 26.0f;
    private static final float BLOCK_GAP = 5.0f;
    private static final float FIELD_HEIGHT = 18.0f;
    private static final float GROUP_ROW = 18.0f;
    private static final float CAPTION_ROW = 15.0f;
    private static final float HINT_ROW = 12.0f;
    private static final float CARD_MIN_WIDTH = 62.0f;
    private static final float CARD_HEIGHT = 52.0f;
    private static final float CARD_GAP = 4.0f;
    private static final float CARD_PAD = 4.0f;
    private static final float CARD_TILE = 28.0f;
    private static final float CARD_ICON = 24.0f;
    private static final float SUMMARY_ROW = 20.0f;
    private static final float HISTORY_ROW = 23.0f;
    private static final float INSPECTOR_ROW = 16.5f;
    private static final float SWITCH_W = 11.0f;
    private static final float SWITCH_H = 6.5f;
    private static final long DOUBLE_CLICK_MS = 320L;
    private static final long CLEAR_CONFIRM_MS = 2500L;
    private static final long TOOLTIP_DELAY_MS = 380L;
    private static final long HISTORY_REFRESH_MS = 500L;
    static final long STALE_MS = 21600000L;
    private static final int PRICE_DIGITS = 15;
    private static final int DURABILITY_STEP = 5;
    private final List<Hit> hits = new ArrayList<Hit>();
    private final List<ScrollArea> areas = new ArrayList<ScrollArea>();
    private final List<Runnable> afterIcons = new ArrayList<Runnable>();
    private final Scroll sideScroll = new Scroll();
    private final Scroll gridScroll = new Scroll();
    private final Scroll historyScroll = new Scroll();
    private final Scroll inspectorScroll = new Scroll();
    private final Scroll sellersScroll = new Scroll();
    private final Scroll profilesScroll = new Scroll();
    private final Map<String, List<String>> nameLines = new HashMap<String, List<String>>();
    private final int[] groupOn = new int[I1Il1lIll.values().length];
    private final int[] groupTotal = new int[I1Il1lIll.values().length];
    private final ItemStack[] groupIcons = new ItemStack[I1Il1lIll.values().length];
    private I1Il1lIll group = I1Il1lIll.l1l11ll11I1111lI1II1ll1;
    private boolean historyView;
    private boolean settingsView;
    private List<String> sellers = List.of();
    private List<String> profiles = List.of();
    private String armedProfile;
    private long armedProfileAt;
    private String selectedId;
    private List<lI11l1lIlIlI1l> shown = List.of();
    private String shownSignature = "";
    private List<Il1ll111lIIlI1ll11lIIl.II1Il11l111II11IIl> purchases = List.of();
    private long historyAt;
    private boolean countsReady;
    private TextBox searchInput;
    private MojangApi searchField;
    private TextBox sellerInput;
    private TextBox profileInput;
    private MojangApi sellerField;
    private MojangApi profileField;
    private MojangApi priceField;
    private boolean priceEditing;
    private String priceItemId;
    private String priceDigits = "";
    private String lastClickId;
    private long lastClickAt;
    private long clearArmedAt;
    private float panelTop;
    private float inspectorContent;
    private float setupShown;
    private lI11l1lIlIlI1l hoverItem;
    private lI11l1lIlIlI1l hoverCandidate;
    private long hoverSince;
    private lI11l1lIlIlI1l lastHoverItem;
    private static final int __avt = 23070;

    private float centerWidth() {
        return Math.max(80.0f, this.mainWidth() - 12.0f - 12.0f - 92.0f - 138.0f);
    }

    static ItemStack iconFor(Il1ll111lIIlI1ll11lIIl.II1Il11l111II11IIl iI1Il11l111II11IIl) {
        lI11l1lIlIlI1l lI11l1lIlIlI1l2 = lll111ll1I1l11l1.lIllII11I1111llllIl11I(iI1Il11l111II11IIl.IIIIIIl1lI1I11lIl11l1IlI1ll11l());
        ItemStack itemStack = lI11l1lIlIlI1l2 == null ? ItemStack.EMPTY : lI11l1lIlIlI1l2.icon();
        return itemStack == null || itemStack.isEmpty() ? new ItemStack(Items.PAPER) : itemStack;
    }

    @Override
    protected void shown() {
        super.shown();
        this.mark("enter");
        this.mark("grid");
        this.mark("history");
        this.countsReady = false;
    }

    private void priceChar(char c) {
        if (c >= '0' && c <= '9') {
            this.appendDigits(String.valueOf(c));
            return;
        }
        if (this.priceDigits.isEmpty()) {
            return;
        }
        switch (Character.toLowerCase(c)) {
            case 'k': 
            case '\u043a': {
                this.appendDigits("000");
                break;
            }
            case 'm': 
            case '\u043c': {
                this.appendDigits("000000");
                break;
            }
        }
    }

    private TextBox profileInput() {
        if (this.profileInput == null) {
            this.profileInput = new TextBox(new Vector2f(0.0f, 0.0f), Fonts.NEW_MEDIUM.getFont(5.0f), AutoBuyToolPanel.t("gui.tools.autobuy.configs.placeholder"), 32.0f);
            this.profileInput.setMaxLength(24);
        }
        return this.profileInput;
    }

    private void refreshHistory(boolean bl) {
        long tracers = System.currentTimeMillis();
        if (!bl && tracers - this.historyAt < 500L) {
            return;
        }
        this.historyAt = tracers;
        this.purchases = AutoBuyToolPanel.module().l1l11IIll1I111().Il11l1ll1IIlI1Il1lll1();
    }

    private static float metaWidth(List<Chip> list, Font font) {
        float f = 0.0f;
        for (Chip chip : list) {
            f += 6.8f + font.width(chip.value()) + 6.0f;
        }
        return Math.max(0.0f, f - 6.0f);
    }

    @Override
    protected void build() {
        this.custom(0.0f, (ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3, f4, zenithStyle) -> {});
    }

    private void renderSetupButton(Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, MojangApi l11lIlIIll1III12, boolean bl, String string, float f, ZenithStyle zenithStyle) {
        Color i1111IIl1ll1l111lIIl111lIl;
        MenuGlyph menuGlyph;
        String string2;
        boolean bl2 = this.button(ilIlll1llI1I11l11l111I1l1, zenithStyle, "setup", l11lIlIIll1III12, null, "", 0, true, n, n2, f);
        float f2 = this.hot("setup:hover", bl2);
        org.zenith.utility.render.display.base.II1Il11l111II11IIl iI1Il11l111II11IIl = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(Math.min(CARD_ROUND, l11lIlIIll1III12.height() / 2.0f));
        Font font = Fonts.NEW_MEDIUM.getFont(5.2f);
        if (bl) {
            int n3 = Math.max(0, AutoBuyToolPanel.module().llIIl111I11llI1II11l11l1II1ll());
            int n4 = Math.clamp((long)AutoBuyToolPanel.module().lIII1Ill1III11IIll1IllI1ll1lII(), 0, n3);
            float f3 = n3 <= 0 ? 0.0f : (float)n4 / (float)n3;
            this.setupShown += (f3 - this.setupShown) * 0.15f;
            float f4 = Math.max(l11lIlIIll1III12.height(), l11lIlIIll1III12.width() * Math.clamp(this.setupShown, 0.0f, 1.0f));
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(l11lIlIIll1III12.WeatherRenderer(), l11lIlIIll1III12.WeatherPresets(), Math.min(l11lIlIIll1III12.width(), f4), l11lIlIIll1III12.height(), iI1Il11l111II11IIl, WARN.CosmeticsCatalog(0.22f).I1lllIIlIlll(f));
            this.shimmer(ilIlll1llI1I11l11l111I1l1, l11lIlIIll1III12, WARN, f);
            string2 = n3 > 0 ? n4 + "/" + n3 : "\u2026";
            menuGlyph = bl2 ? MenuGlyph.CLOSE : MenuGlyph.REFRESH;
            i1111IIl1ll1l111lIIl111lIl = WARN.IllI1l1l1(Color.Sa, 0.25f + 0.4f * f2);
        } else {
            string2 = string;
            menuGlyph = MenuGlyph.REFRESH;
            i1111IIl1ll1l111lIIl111lIl = zenithStyle.getTextSecondary().lI11lIl11Il11111llll().IllI1l1l1(zenithStyle.getTextEnable().lI11lIl11Il11111llll(), f2);
            this.setupShown = 0.0f;
        }
        float f5 = 10.0f + font.width(string2);
        float f6 = l11lIlIIll1III12.WeatherRenderer() + (l11lIlIIll1III12.width() - Math.min(l11lIlIIll1III12.width() - 8.0f, f5)) / 2.0f;
        menuGlyph.draw(ilIlll1llI1I11l11l111I1l1, f6, l11lIlIIll1III12.WeatherPresets() + (l11lIlIIll1III12.height() - 6.0f) / 2.0f, i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll(f));
        ilIlll1llI1I11l11l111I1l1.drawText(font, font.clip(string2, l11lIlIIll1III12.width() - 12.0f - 6.0f), f6 + 6.0f + 4.0f, l11lIlIIll1III12.WeatherPresets() + (l11lIlIIll1III12.height() - font.height()) / 2.0f, i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll(f));
        this.hits.add(new Hit(l11lIlIIll1III12, null, ll1111Il1l1l1lII1112 -> {
            if (ll1111Il1l1l1lII1112 != ll1111Il1l1l1lII111.vZ) {
                return;
            }
            this.pressButton("setup", n, n2);
            if (AutoBuyToolPanel.module().II1l1II1111Il1Il()) {
                AutoBuyToolPanel.module().II11l11l1IllIlllI();
            } else {
                AutoBuyToolPanel.module().l1lII111lIIIl1IIlllI();
            }
            II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
        }));
    }

    private boolean searching() {
        return !this.query().isEmpty();
    }

    @Override
    protected float mainWidth() {
        return 380.0f + NLMenuScreen.extraWidth;
    }

    private void onCardClicked(lI11l1lIlIlI1l lI11l1lIlIlI1l2, ll1111Il1l1l1lII111 ll1111Il1l1l1lII1112) {
        String string = "card:" + lI11l1lIlIlI1l2.RotationManager();
        switch (ll1111Il1l1l1lII1112) {
            case vZ: {
                long tracers = System.currentTimeMillis();
                this.mark(string);
                if (lI11l1lIlIlI1l2.RotationManager().equals(this.lastClickId) && tracers - this.lastClickAt < 320L) {
                    this.lastClickId = null;
                    this.toggleItem(lI11l1lIlIlI1l2);
                    return;
                }
                this.lastClickId = lI11l1lIlIlI1l2.RotationManager();
                this.lastClickAt = tracers;
                this.select(lI11l1lIlIlI1l2);
                II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
                break;
            }
            case wa: {
                this.mark(string);
                if (this.priceEditing && lI11l1lIlIlI1l2.RotationManager().equals(this.priceItemId)) {
                    this.cancelPrice();
                }
                if (AutoBuyToolPanel.config().l1IIl11lI(lI11l1lIlIlI1l2) > 0L) {
                    AutoBuyToolPanel.config().II1Il11l111II11IIl(lI11l1lIlIlI1l2, 0L);
                    this.mark("flash:" + lI11l1lIlIlI1l2.RotationManager());
                }
                II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(true);
                break;
            }
            case wb: {
                this.mark(string);
                AutoBuyToolPanel.config().l1I1IlllIlI(lI11l1lIlIlI1l2, !AutoBuyToolPanel.config().l1lll11l1l((lI11l1lIlIlI1l)lI11l1lIlIlI1l2).l1I1II1Il111llll1IlI1I1);
                this.mark("flash:" + lI11l1lIlIlI1l2.RotationManager());
                II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
                break;
            }
        }
    }

    private static void glyphCaption(Animation ilIlll1llI1I11l11l111I1l1, ZenithStyle zenithStyle, MenuGlyph menuGlyph, String string, float f, float f2, float f3) {
        Font font = Fonts.NEW_MEDIUM.getFont(4.4f);
        float f4 = 0.8f;
        float f5 = 6.0f * f4;
        AutoBuyToolPanel.bigGlyph(ilIlll1llI1I11l11l111I1l1, menuGlyph, f + f5 / 2.0f, f2 + font.height() / 2.0f, f4, zenithStyle.getPrimaryColor().lI11lIl11Il11111llll().IllI1l1l1(zenithStyle.getTextTertiary().lI11lIl11Il11111llll(), 0.35f).I1lllIIlIlll(f3));
        ilIlll1llI1I11l11l111I1l1.drawText(font, HoverInfo.spaced(string.toUpperCase(Locale.ROOT)), f + f5 + 3.0f, f2, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f3));
    }

    private static void cornerBadge(Animation ilIlll1llI1I11l11l111I1l1, MenuGlyph menuGlyph, float f, float f2, Color i1111IIl1ll1l111lIIl111lIl, ZenithStyle zenithStyle, float f3) {
        float f4 = 9.0f;
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f, f2, f4, f4, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(f4 / 2.0f), zenithStyle.getRightBackground().lI11lIl11Il11111llll().CosmeticsCatalog(0.9f).I1lllIIlIlll(f3));
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f, f2, f4, f4, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(f4 / 2.0f), i1111IIl1ll1l111lIIl111lIl.CosmeticsCatalog(0.2f).I1lllIIlIlll(f3));
        AutoBuyToolPanel.bigGlyph(ilIlll1llI1I11l11l111I1l1, menuGlyph, f + f4 / 2.0f, f2 + f4 / 2.0f, 0.85f, i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll(f3));
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void renderSidebar(Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, float f, float f2, float f3, float f4, float f5, ZenithStyle zenithStyle) {
        float f6;
        float f7;
        float f8;
        Object object;
        int n3;
        this.searchField = new MojangApi(f, f2, f3, 18.0f);
        this.field(ilIlll1llI1I11l11l111I1l1, n, n2, "search", this.searchField, this.searchInput(), MenuGlyph.SEARCH, f5, zenithStyle);
        float f9 = f2 + 18.0f + 5.0f;
        float f10 = f4 - 18.0f - 5.0f;
        MojangApi l11lIlIIll1III12 = new MojangApi(f, f9, f3, f10);
        AutoBuyToolPanel.card(ilIlll1llI1I11l11l111I1l1, zenithStyle, f, f9, f3, f10, 0.0f, f5);
        I1Il1lIll[] i1Il1lIllArray = I1Il1lIll.values();
        float f11 = 4.0f;
        float f12 = 7.0f;
        float f13 = f11 * 2.0f + (float)i1Il1lIllArray.length * 18.0f + f12 + 36.0f;
        float f14 = this.sideScroll.update(f13, f10);
        this.areas.add(new ScrollArea(l11lIlIIll1III12, this.sideScroll, 36.0f));
        Color i1111IIl1ll1l111lIIl111lIl = zenithStyle.getPrimaryColor().lI11lIl11Il11111llll();
        boolean bl = this.searching();
        MsdfRenderer.flushBatch();
        ilIlll1llI1I11l11l111I1l1.enableScissor(f, f9 + 1.0f, f + f3, f9 + f10 - 1.0f);
        Font font = Fonts.NEW_MEDIUM.getFont(4.8f);
        Font font2 = Fonts.NEW_REGULAR.getFont(4.4f);
        float f15 = 11.0f;
        float[] fArray = new float[i1Il1lIllArray.length];
        float[] fArray2 = new float[i1Il1lIllArray.length];
        float[] fArray3 = new float[i1Il1lIllArray.length];
        for (n3 = 0; n3 < i1Il1lIllArray.length; ++n3) {
            object = i1Il1lIllArray[n3];
            f8 = f9 + f11 + (float)n3 * 18.0f - f14;
            MojangApi l11lIlIIll1III13 = new MojangApi(f + 3.0f, f8, f3 - 6.0f, 18.0f);
            boolean bl2 = !this.historyView && !this.settingsView && object == this.group;
            boolean bl3 = l11lIlIIll1III13.contains(n, n2) && l11lIlIIll1III12.contains(n, n2);
            float f16 = this.hot("grp:" + n3, bl3);
            f7 = this.hot("grpsel:" + n3, bl2) * (bl ? 0.4f : 1.0f);
            AutoBuyToolPanel.drawRowPlate(ilIlll1llI1I11l11l111I1l1, zenithStyle, l11lIlIIll1III13, f16, f7, f5);
            int n4 = this.groupOn[n3];
            int n5 = this.groupTotal[n3];
            f6 = l11lIlIIll1III13.WeatherRenderer() + l11lIlIIll1III13.width() - 4.0f - 11.0f;
            float f17 = f8 + 5.75f;
            boolean bl4 = n5 > 0 && n4 == n5;
            this.drawSwitch(ilIlll1llI1I11l11l111I1l1, "grpsw:" + n3, f6, f17, 11.0f, 6.5f, bl4, f5 * (n5 == 0 ? 0.4f : 1.0f), zenithStyle);
            String string = n4 + "/" + n5;
            float f18 = f6 - 3.0f - font2.width(string);
            ilIlll1llI1I11l11l111I1l1.drawText(font2, string, f18, f8 + (18.0f - font2.height()) / 2.0f, (n4 > 0 ? i1111IIl1ll1l111lIIl111lIl.IllI1l1l1(zenithStyle.getTextTertiary().lI11lIl11Il11111llll(), bl4 ? 0.0f : 0.45f) : zenithStyle.getTextTertiary().lI11lIl11Il11111llll()).I1lllIIlIlll(f5));
            float f19 = l11lIlIIll1III13.WeatherRenderer() + 5.0f;
            fArray[n3] = f16;
            fArray3[n3] = f8 + (18.0f - f15) / 2.0f;
            fArray2[n3] = f5 * (n4 > 0 || f7 > 0.5f ? 1.0f : 0.55f + 0.45f * f16);
            float f20 = f19 + f15 + 4.0f;
            ilIlll1llI1I11l11l111I1l1.drawText(font, font.clip(((I1Il1lIll)((Object)object)).l1111IlIlIII1ll1I(), f18 - 3.0f - f20), f20, f8 + (18.0f - font.height()) / 2.0f, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().IllI1l1l1(zenithStyle.getTextEnable().lI11lIl11Il11111llll(), Math.max(f16, f7)).I1lllIIlIlll(f5));
            MojangApi l11lIlIIll1III14 = new MojangApi(f6 - 3.0f, f8, 18.0f, 18.0f);
            this.hits.add(new Hit(l11lIlIIll1III13, l11lIlIIll1III12, arg_0 -> this.lambda$renderSidebar$3((I1Il1lIll)((Object)object), arg_0)));
            this.hits.add(new Hit(l11lIlIIll1III14, l11lIlIIll1III12, arg_0 -> this.lambda$renderSidebar$4((I1Il1lIll)((Object)object), arg_0)));
        }
        lI11l1I1l11.begin();
        try {
            for (n3 = 0; n3 < i1Il1lIllArray.length; ++n3) {
                object = this.groupIcons[n3];
                if (object == null) continue;
                f8 = f15 * (1.0f + 0.12f * fArray[n3]);
                this.drawItem(ilIlll1llI1I11l11l111I1l1, (ItemStack)object, f + 3.0f + 5.0f + (f15 - f8) / 2.0f, fArray3[n3] + (f15 - f8) / 2.0f - fArray[n3] * 0.6f, f8, fArray2[n3]);
            }
        }
        finally {
            lI11l1I1l11.end();
        }
        float f21 = f9 + f11 + (float)i1Il1lIllArray.length * 18.0f - f14 + f12 / 2.0f;
        ilIlll1llI1I11l11l111I1l1.drawRect(f + 8.0f, f21, f3 - 16.0f, 1.0f, zenithStyle.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(f5 * 2.0f));
        float f22 = f9 + f11 + (float)i1Il1lIllArray.length * 18.0f + f12 - f14;
        MojangApi l11lIlIIll1III15 = new MojangApi(f + 3.0f, f22, f3 - 6.0f, 18.0f);
        float f23 = this.hot("grp:history", l11lIlIIll1III15.contains(n, n2) && l11lIlIIll1III12.contains(n, n2));
        float f24 = this.hot("grpsel:history", this.historyView);
        AutoBuyToolPanel.drawRowPlate(ilIlll1llI1I11l11l111I1l1, zenithStyle, l11lIlIIll1III15, f23, f24, f5);
        Color i1111IIl1ll1l111lIIl111lIl2 = zenithStyle.getTextTertiary().lI11lIl11Il11111llll().IllI1l1l1(zenithStyle.getTextEnable().lI11lIl11Il11111llll(), Math.max(f23, f24));
        MenuGlyph.PLAYTIME.draw(ilIlll1llI1I11l11l111I1l1, l11lIlIIll1III15.WeatherRenderer() + 5.0f + (f15 - 6.0f) / 2.0f, f22 + 6.0f, i1111IIl1ll1l111lIIl111lIl2.IllI1l1l1(i1111IIl1ll1l111lIIl111lIl, f24).I1lllIIlIlll(f5));
        String string = String.valueOf(this.purchases.size());
        f7 = AutoBuyToolPanel.pillWidth(font2, string);
        float f25 = l11lIlIIll1III15.WeatherRenderer() + l11lIlIIll1III15.width() - 4.0f - f7;
        if (!this.purchases.isEmpty()) {
            AutoBuyToolPanel.pill(ilIlll1llI1I11l11l111I1l1, font2, f25, f22 + (18.0f - (font2.height() + 3.6f)) / 2.0f, string, i1111IIl1ll1l111lIIl111lIl, f5);
        }
        float f26 = l11lIlIIll1III15.WeatherRenderer() + 5.0f + f15 + 4.0f;
        ilIlll1llI1I11l11l111I1l1.drawText(font, font.clip(AutoBuyToolPanel.t("gui.tools.autobuy.history"), f25 - 4.0f - f26), f26, f22 + (18.0f - font.height()) / 2.0f, i1111IIl1ll1l111lIIl111lIl2.I1lllIIlIlll(f5));
        this.hits.add(new Hit(l11lIlIIll1III15, l11lIlIIll1III12, ll1111Il1l1l1lII1112 -> {
            if (ll1111Il1l1l1lII1112 != ll1111Il1l1l1lII111.vZ) {
                return;
            }
            if (!this.historyView) {
                this.historyView = true;
                this.settingsView = false;
                this.historyScroll.reset();
                this.mark("history");
                this.refreshHistory(true);
                II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
            }
        }));
        f6 = f22 + 18.0f;
        MojangApi l11lIlIIll1III16 = new MojangApi(f + 3.0f, f6, f3 - 6.0f, 18.0f);
        float f27 = this.hot("grp:settings", l11lIlIIll1III16.contains(n, n2) && l11lIlIIll1III12.contains(n, n2));
        float f28 = this.hot("grpsel:settings", this.settingsView);
        AutoBuyToolPanel.drawRowPlate(ilIlll1llI1I11l11l111I1l1, zenithStyle, l11lIlIIll1III16, f27, f28, f5);
        Color i1111IIl1ll1l111lIIl111lIl3 = zenithStyle.getTextTertiary().lI11lIl11Il11111llll().IllI1l1l1(zenithStyle.getTextEnable().lI11lIl11Il11111llll(), Math.max(f27, f28));
        MenuGlyph.CONFIGS.draw(ilIlll1llI1I11l11l111I1l1, l11lIlIIll1III16.WeatherRenderer() + 5.0f + (f15 - 6.0f) / 2.0f, f6 + 6.0f, i1111IIl1ll1l111lIIl111lIl3.IllI1l1l1(i1111IIl1ll1l111lIIl111lIl, f28).I1lllIIlIlll(f5));
        ilIlll1llI1I11l11l111I1l1.drawText(font, font.clip(AutoBuyToolPanel.t("gui.tools.autobuy.settings"), l11lIlIIll1III16.width() - 5.0f - f15 - 4.0f - 4.0f), f26, f6 + (18.0f - font.height()) / 2.0f, i1111IIl1ll1l111lIIl111lIl3.I1lllIIlIlll(f5));
        this.hits.add(new Hit(l11lIlIIll1III16, l11lIlIIll1III12, ll1111Il1l1l1lII1112 -> {
            if (ll1111Il1l1l1lII1112 != ll1111Il1l1l1lII111.vZ) {
                return;
            }
            if (!this.settingsView) {
                this.settingsView = true;
                this.historyView = false;
                this.refreshSettings();
                II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
            }
        }));
        MsdfRenderer.flushBatch();
        ilIlll1llI1I11l11l111I1l1.disableScissor();
        AutoBuyToolPanel.scrollbar(ilIlll1llI1I11l11l111I1l1, f + f3 - 2.5f, f9 + 3.0f, f10 - 6.0f, f13, f10, f14, f5, zenithStyle);
    }

    private static void scrollbar(Animation ilIlll1llI1I11l11l111I1l1, float f, float f2, float f3, float f4, float f5, float f6, float f7, ZenithStyle zenithStyle) {
        if (f4 <= f5 + 0.5f) {
            return;
        }
        float f8 = Math.max(12.0f, f3 * f5 / f4);
        float f9 = f2 + (f3 - f8) * (f6 / (f4 - f5));
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f, f9, 1.5f, f8, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(0.75f), zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f7 * 0.6f));
    }

    @Override
    protected String sectionDescription() {
        return "gui.tools.autobuy.desc";
    }

    private boolean armProfile(String string) {
        if (string.equals(this.armedProfile)) {
            this.armedProfile = null;
            return true;
        }
        this.armedProfile = string;
        this.armedProfileAt = System.currentTimeMillis();
        II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
        return false;
    }

    @Override
    protected void renderMainHeader(Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, float f, float f2, float f3, float f4, ZenithStyle zenithStyle) {
        float f5 = this.mainHeaderHeight();
        float f6 = this.enter(0);
        this.renderStrip(ilIlll1llI1I11l11l111I1l1, n, n2, f + 6.0f, f2 + AutoBuyToolPanel.rise(f6), f3 - 12.0f, f4 * f6, zenithStyle);
        float f7 = f2 + 26.0f + 5.0f;
        float f8 = f5 - 26.0f - 5.0f;
        float f9 = f + 6.0f;
        float f10 = f9 + 92.0f + 6.0f;
        float f11 = this.centerWidth();
        float f12 = f10 + f11 + 6.0f;
        f6 = this.enter(1);
        this.renderSidebar(ilIlll1llI1I11l11l111I1l1, n, n2, f9, f7 + AutoBuyToolPanel.rise(f6), 92.0f, f8 - AutoBuyToolPanel.rise(f6), f4 * f6, zenithStyle);
        f6 = this.enter(2);
        if (this.settingsView) {
            this.renderSettings(ilIlll1llI1I11l11l111I1l1, n, n2, f10, f7 + AutoBuyToolPanel.rise(f6), f11, f8 - AutoBuyToolPanel.rise(f6), f4 * f6, zenithStyle);
        } else if (this.historyView) {
            this.renderHistory(ilIlll1llI1I11l11l111I1l1, n, n2, f10, f7 + AutoBuyToolPanel.rise(f6), f11, f8 - AutoBuyToolPanel.rise(f6), f4 * f6, zenithStyle);
        } else {
            this.renderGrid(ilIlll1llI1I11l11l111I1l1, n, n2, f10, f7 + AutoBuyToolPanel.rise(f6), f11, f8 - AutoBuyToolPanel.rise(f6), f4 * f6, zenithStyle);
        }
        f6 = this.enter(3);
        this.renderInspector(ilIlll1llI1I11l11l111I1l1, n, n2, f12, f7 + AutoBuyToolPanel.rise(f6), 138.0f, f8 - AutoBuyToolPanel.rise(f6), f4 * f6, zenithStyle);
    }

    @Override
    public void tick() {
        this.refreshCounts();
        this.refreshHistory(false);
        if (this.clearArmedAt != 0L && System.currentTimeMillis() - this.clearArmedAt > 2500L) {
            this.clearArmedAt = 0L;
        }
        if (this.armedProfile != null && System.currentTimeMillis() - this.armedProfileAt > 2500L) {
            this.armedProfile = null;
        }
    }

    static String ago(long tracers, long l2) {
        long l3 = Math.max(0L, (tracers - l2) / 60000L);
        if (l3 < 1L) {
            return AutoBuyToolPanel.translate("gui.tools.autobuy.time.now");
        }
        Object object = l3 < 60L ? AutoBuyToolPanel.duration(l3) : (l3 < 1440L ? l3 / 60L + " " + AutoBuyToolPanel.translate("gui.tools.autobuy.unit.h") : l3 / 1440L + " " + AutoBuyToolPanel.translate("gui.tools.autobuy.unit.range"));
        return AutoBuyToolPanel.translate("gui.tools.autobuy.time.ago").replace("{time}", (CharSequence)object);
    }

    @Override
    public boolean charTyped(char c, int n) {
        if (this.priceEditing) {
            this.priceChar(c);
            return true;
        }
        for (TextBox ill11II1Il1IIlI1Il : new TextBox[]{this.sellerInput(), this.profileInput()}) {
            if (!ill11II1Il1IIlI1Il.isSelected()) continue;
            ill11II1Il1IIlI1Il.charTyped(c, n);
            return true;
        }
        if (this.searchInput().isSelected() && this.searchInput().charTyped(c, n)) {
            return true;
        }
        return super.charTyped(c, n);
    }

    private void selectGroup(I1Il1lIll i1Il1lIll) {
        boolean bl;
        boolean bl2 = bl = i1Il1lIll != this.group || this.historyView || this.settingsView || this.searching();
        if (this.searching()) {
            this.searchInput().setText("");
            this.searchInput().llIl1l1lII1IllIIlI1(0);
        }
        this.searchInput().I1lIl1II11ll111l1lI1Il(false);
        this.group = i1Il1lIll;
        this.historyView = false;
        this.settingsView = false;
        if (bl) {
            this.ensureShown();
            this.gridScroll.reset();
            this.mark("grid");
            II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
        }
    }

    static int discountPercent(Il1ll111lIIlI1ll11lIIl.II1Il11l111II11IIl iI1Il11l111II11IIl) {
        if (iI1Il11l111II11IIl.lI1111l1lIll1lll11I1ll1l() <= 0L) {
            return Integer.MIN_VALUE;
        }
        long tracers = iI1Il11l111II11IIl.IIIlIllllI1IlIll() > 0L ? iI1Il11l111II11IIl.IIIlIllllI1IlIll() : iI1Il11l111II11IIl.Ill1I11IIIlI1111lIll() / (long)Math.max(1, iI1Il11l111II11IIl.count());
        return (int)Math.round((1.0 - (double)tracers / (double)iI1Il11l111II11IIl.lI1111l1lIll1lll11I1ll1l()) * 100.0);
    }

    private boolean settingsKey(TextBox ill11II1Il1IIlI1Il, int n, int n2, int n3, Runnable runnable) {
        if (n == 256) {
            ill11II1Il1IIlI1Il.I1lIl1II11ll111l1lI1Il(false);
        } else if (n == 257 || n == 335) {
            runnable.run();
        } else {
            ill11II1Il1IIlI1Il.keyPressed(n, n2, n3);
        }
        return true;
    }

    private float enter(int n) {
        return AutoBuyToolPanel.easeOut(this.delayed("enter", (long)n * 45L, 340L));
    }

    private float delayed(String string, long tracers, long l2) {
        long l3 = tracers + l2;
        float f = this.since(string, l3) * (float)l3;
        return Math.clamp((f - (float)tracers) / (float)l2, 0.0f, 1.0f);
    }

    private /* synthetic */ void lambda$renderSidebar$3(I1Il1lIll i1Il1lIll, ll1111Il1l1l1lII111 ll1111Il1l1l1lII1112) {
        if (ll1111Il1l1l1lII1112 != ll1111Il1l1l1lII111.vZ) {
            return;
        }
        this.selectGroup(i1Il1lIll);
    }

    private static float rise(float f) {
        return (1.0f - f) * 7.0f;
    }

    private void stepPrice(lI11l1lIlIlI1l lI11l1lIlIlI1l2, int n, boolean bl) {
        long tracers = AutoBuyToolPanel.config().l1IIl11lI(lI11l1lIlIlI1l2);
        long l2 = n > 0 ? tracers : tracers - 1L;
        long l3 = 1000L;
        if (l2 >= 10000L) {
            l3 = 1L;
            while (l3 * 100L <= l2) {
                l3 *= 10L;
            }
        }
        long l4 = Math.max(0L, tracers + (long)n * l3 * (bl ? 10L : 1L));
        AutoBuyToolPanel.config().II1Il11l111II11IIl(lI11l1lIlIlI1l2, l4);
        this.mark("price:" + lI11l1lIlIlI1l2.RotationManager());
    }

    static String duration(long tracers) {
        String string = AutoBuyToolPanel.translate("gui.tools.autobuy.unit.min");
        String string2 = AutoBuyToolPanel.translate("gui.tools.autobuy.unit.h");
        String string3 = AutoBuyToolPanel.translate("gui.tools.autobuy.unit.range");
        if (tracers < 60L) {
            return Math.max(0L, tracers) + " " + string;
        }
        if (tracers < 1440L) {
            long l2 = tracers / 60L;
            long l3 = tracers % 60L;
            return l3 == 0L ? l2 + " " + string2 : l2 + " " + string2 + " " + l3 + " " + string;
        }
        long l4 = tracers / 1440L;
        long l5 = tracers % 1440L / 60L;
        return l5 == 0L ? l4 + " " + string3 : l4 + " " + string3 + " " + l5 + " " + string2;
    }

    private TextBox sellerInput() {
        if (this.sellerInput == null) {
            this.sellerInput = new TextBox(new Vector2f(0.0f, 0.0f), Fonts.NEW_MEDIUM.getFont(5.0f), AutoBuyToolPanel.t("gui.tools.autobuy.sellers.placeholder"), 32.0f);
            this.sellerInput.setMaxLength(16);
        }
        return this.sellerInput;
    }

    private void lambda$renderPriceField$28(lI11l1lIlIlI1l lI11l1lIlIlI1l2) {
    }

    @Override
    protected String headerTitle() {
        return AutoBuyToolPanel.t("gui.tools.tab.autobuy");
    }

    private void commitPrice() {
        long tracers;
        if (!this.priceEditing) {
            return;
        }
        this.priceEditing = false;
        lI11l1lIlIlI1l lI11l1lIlIlI1l2 = this.priceItemId == null ? null : lll111ll1I1l11l1.lIllII11I1111llllIl11I(this.priceItemId);
        this.priceItemId = null;
        if (lI11l1lIlIlI1l2 == null) {
            return;
        }
        long l2 = tracers = this.priceDigits.isEmpty() ? 0L : AutoBuyToolPanel.parseDigits(this.priceDigits);
        if (tracers != AutoBuyToolPanel.config().l1IIl11lI(lI11l1lIlIlI1l2)) {
            AutoBuyToolPanel.config().II1Il11l111II11IIl(lI11l1lIlIlI1l2, tracers);
            this.mark("price:" + lI11l1lIlIlI1l2.RotationManager());
        }
    }

    private lI11l1lIlIlI1l selected() {
        return this.selectedId == null ? null : lll111ll1I1l11l1.lIllII11I1111llllIl11I(this.selectedId);
    }

    private static l11llI1Ill1IllIIlI1lllIIlIII prices() {
        return AutoBuyToolPanel.module().IIIl1IIll();
    }

    @Override
    protected float mainHeaderHeight() {
        return Math.max(40.0f, NLMenuScreen.contentBottom - this.panelTop - (float)GuiStyle.PADDING.intValue() - 2.0f);
    }

    @Override
    public boolean mouseScrolled(double range, double d2, double d3, double d4) {
        if (!AutoBuyToolPanel.hit(this.mainHeaderBounds(), range, d2)) {
            return false;
        }
        lI11l1lIlIlI1l lI11l1lIlIlI1l2 = this.selected();
        if (lI11l1lIlIlI1l2 != null && !this.priceEditing && AutoBuyToolPanel.hit(this.priceField, range, d2) && d4 != 0.0) {
            this.stepPrice(lI11l1lIlIlI1l2, d4 > 0.0 ? 1 : -1, I1111lII1IIl1Il1I1lIIIlI11llI.II1lIlI1Il());
            return true;
        }
        for (ScrollArea scrollArea : this.areas) {
            if (!scrollArea.view().contains(range, d2)) continue;
            scrollArea.scroll().add((float)(-d4) * scrollArea.step());
            return true;
        }
        return true;
    }

    @Override
    public float extraWidth() {
        return 20.0f;
    }

    @Override
    public boolean hasHeaderSearch() {
        return false;
    }

    private static float backOut(float f) {
        float f2 = f - 1.0f;
        return 1.0f + 2.70158f * f2 * f2 * f2 + 1.70158f * f2 * f2;
    }

    private void renderSellers(Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, float f, float f2, float f3, float f4, float f5, ZenithStyle zenithStyle) {
        MojangApi l11lIlIIll1III12 = this.settingsSection(ilIlll1llI1I11l11l111I1l1, n, n2, "sellers", AutoBuyToolPanel.t("gui.tools.autobuy.sellers"), MenuGlyph.PROFILE, this.sellerInput(), AutoBuyToolPanel.t("gui.tools.autobuy.sellers.add"), MenuGlyph.PLUS, this::addSeller, f, f2, f3, f4, f5, zenithStyle);
        if (this.sellers.isEmpty()) {
            AutoBuyToolPanel.emptyLine(ilIlll1llI1I11l11l111I1l1, l11lIlIIll1III12, AutoBuyToolPanel.t("gui.tools.autobuy.sellers.empty"), f5, zenithStyle);
            return;
        }
        float f6 = 6.0f + (float)this.sellers.size() * 16.5f;
        float f7 = this.sellersScroll.update(f6, l11lIlIIll1III12.height());
        this.areas.add(new ScrollArea(l11lIlIIll1III12, this.sellersScroll, 33.0f));
        Font font = Fonts.NEW_MEDIUM.getFont(5.0f);
        MsdfRenderer.flushBatch();
        ilIlll1llI1I11l11l111I1l1.enableScissor(l11lIlIIll1III12.WeatherRenderer(), l11lIlIIll1III12.WeatherPresets() + 1.0f, l11lIlIIll1III12.WeatherRenderer() + l11lIlIIll1III12.width(), l11lIlIIll1III12.WeatherPresets() + l11lIlIIll1III12.height() - 1.0f);
        for (int i = 0; i < this.sellers.size(); ++i) {
            String string = this.sellers.get(i);
            float f8 = l11lIlIIll1III12.WeatherPresets() + 3.0f + (float)i * 16.5f - f7;
            MojangApi l11lIlIIll1III13 = new MojangApi(l11lIlIIll1III12.WeatherRenderer() + 3.0f, f8, l11lIlIIll1III12.width() - 6.0f, 16.5f);
            float f9 = this.hot("seller:" + string, l11lIlIIll1III13.contains(n, n2) && l11lIlIIll1III12.contains(n, n2));
            AutoBuyToolPanel.drawRowPlate(ilIlll1llI1I11l11l111I1l1, zenithStyle, l11lIlIIll1III13, f9, 0.0f, f5);
            ilIlll1llI1I11l11l111I1l1.drawText(font, font.clip(string, l11lIlIIll1III13.width() - 22.0f), l11lIlIIll1III13.WeatherRenderer() + 5.0f, f8 + (16.5f - font.height()) / 2.0f, zenithStyle.getTextSecondary().lI11lIl11Il11111llll().IllI1l1l1(zenithStyle.getTextEnable().lI11lIl11Il11111llll(), f9).I1lllIIlIlll(f5));
            MojangApi l11lIlIIll1III14 = new MojangApi(l11lIlIIll1III13.WeatherRenderer() + l11lIlIIll1III13.width() - 14.0f, f8 + 2.5f, 11.5f, 11.5f);
            MenuGlyph.CLOSE.draw(ilIlll1llI1I11l11l111I1l1, l11lIlIIll1III14.WeatherRenderer() + (l11lIlIIll1III14.width() - 6.0f) / 2.0f, f8 + 5.25f, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().IllI1l1l1(DANGER, l11lIlIIll1III14.contains(n, n2) ? 1.0f : 0.0f).I1lllIIlIlll(f5));
            this.hits.add(new Hit(l11lIlIIll1III14, l11lIlIIll1III12, ll1111Il1l1l1lII1112 -> {
                if (ll1111Il1l1l1lII1112 != ll1111Il1l1l1lII111.vZ) {
                    return;
                }
                AutoBuyToolPanel.config().llll1lI1lIll1Il11IIII11I1l(string);
                this.refreshSettings();
                II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(true);
            }));
        }
        MsdfRenderer.flushBatch();
        ilIlll1llI1I11l11l111I1l1.disableScissor();
        AutoBuyToolPanel.scrollbar(ilIlll1llI1I11l11l111I1l1, l11lIlIIll1III12.WeatherRenderer() + l11lIlIIll1III12.width() - 2.5f, l11lIlIIll1III12.WeatherPresets() + 3.0f, l11lIlIIll1III12.height() - 6.0f, f6, l11lIlIIll1III12.height(), f7, f5, zenithStyle);
    }

    public boolean isLive() {
        return AutoBuyToolPanel.module().isEnabled() || AutoBuyToolPanel.module().II1l1II1111Il1Il();
    }

    private static long parseDigits(String string) {
        try {
            return string.isEmpty() ? 0L : Long.parseLong(string);
        }
        catch (NumberFormatException numberFormatException) {
            return 0xCCCCCCCCCCCCCCCL;
        }
    }

    private static float chipsWidth(List<Chip> list, Font font, Font font2, boolean bl) {
        float f = 0.0f;
        for (Chip chip : list) {
            f += AutoBuyToolPanel.chipWidth(chip, font, font2, bl) + 3.0f;
        }
        return Math.max(0.0f, f - 3.0f);
    }

    private static float chipWidth(Chip chip, Font font, Font font2, boolean bl) {
        float f = 11.0f;
        return 2.0f + f + 3.0f + (bl ? font.width(chip.label()) + 3.0f : 0.0f) + font2.width(chip.value()) + 6.0f;
    }

    @Override
    protected float asideWidth() {
        return 0.0f;
    }

    private void saveProfile() {
        this.commitPrice();
        if (AutoBuyToolPanel.config().l1III1lI11IlIl11lI1(this.profileInput().getText())) {
            this.profileInput().setText("");
            this.profileInput().llIl1l1lII1IllIIlI1(0);
            this.refreshSettings();
            II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
        }
    }

    private void renderSettings(Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, float f, float f2, float f3, float f4, float f5, ZenithStyle zenithStyle) {
        float f6 = (f4 - 5.0f) / 2.0f;
        this.renderSellers(ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3, f6, f5, zenithStyle);
        this.renderProfiles(ilIlll1llI1I11l11l111I1l1, n, n2, f, f2 + f6 + 5.0f, f3, f6, f5, zenithStyle);
    }

    private void startPrice(lI11l1lIlIlI1l lI11l1lIlIlI1l2) {
        this.commitPrice();
        this.searchInput().I1lIl1II11ll111l1lI1Il(false);
        this.priceEditing = true;
        this.priceItemId = lI11l1lIlIlI1l2.RotationManager();
        long tracers = AutoBuyToolPanel.config().l1IIl11lI(lI11l1lIlIlI1l2);
        this.priceDigits = tracers > 0L ? Long.toString(tracers) : "";
    }

    private boolean priceKey(int n, int n2) {
        boolean bl = (n2 & 2) != 0;
        switch (n) {
            case 256: {
                this.cancelPrice();
                break;
            }
            case 257: 
            case 258: 
            case 335: {
                this.commitPrice();
                break;
            }
            case 259: {
                if (bl || this.priceDigits.length() <= 1) {
                    this.priceDigits = "";
                    break;
                }
                this.priceDigits = this.priceDigits.substring(0, this.priceDigits.length() - 1);
                break;
            }
            case 261: {
                this.priceDigits = "";
                break;
            }
            case 86: {
                Long tracers;
                if (!bl || AutoBuyToolPanel.GC.keyboard == null || (tracers = AutoSborToolPanel.parseAmount(AutoBuyToolPanel.GC.keyboard.getClipboard())) == null) break;
                this.priceDigits = "";
                this.appendDigits(Long.toString(tracers));
                break;
            }
        }
        return true;
    }

    @Override
    public void render(Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, float f, float f2, float f3) {
        this.panelTop = f3;
        this.hits.clear();
        this.areas.clear();
        this.searchField = null;
        this.sellerField = null;
        this.profileField = null;
        this.priceField = null;
        this.hoverItem = null;
        if (!this.countsReady) {
            this.refreshCounts();
        }
        if (this.purchases.isEmpty() && this.historyAt == 0L) {
            this.refreshHistory(true);
        }
        this.ensureShown();
        super.render(ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3);
    }

    private static void tagPill(Animation ilIlll1llI1I11l11l111I1l1, Font font, float f, float f2, String string, Color i1111IIl1ll1l111lIIl111lIl, float f3) {
        float f4 = font.width(string) + 5.0f;
        float f5 = font.height() + 3.0f;
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f, f2, f4, f5, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(f5 / 2.0f), i1111IIl1ll1l111lIIl111lIl.CosmeticsCatalog(0.18f).I1lllIIlIlll(f3));
        ilIlll1llI1I11l11l111I1l1.drawText(font, string, f + 2.5f, f2 + 1.5f, i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll(f3));
    }

    private String query() {
        String string = this.searchInput().getText();
        return string == null ? "" : string.trim().toLowerCase(Locale.ROOT);
    }

    private void appendDigits(String string) {
        int n;
        Object object = this.priceDigits + string;
        for (n = 0; n < ((String)object).length() - 1 && ((String)object).charAt(n) == '0'; ++n) {
        }
        if (((String)(object = ((String)object).substring(n))).equals("0")) {
            object = "";
        }
        if (((String)object).length() <= 15) {
            this.priceDigits = object;
        }
    }

    private static ll1lI111IIIIIIIlIl11I11II config() {
        if (__avt == 23070) {
            return AutoBuyToolPanel.module().ll1l1II1Illl();
        }
        throw new IllegalStateException();
    }

    private void renderPriceField(Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, MojangApi l11lIlIIll1III12, lI11l1lIlIlI1l lI11l1lIlIlI1l2, MojangApi l11lIlIIll1III13, float f, ZenithStyle zenithStyle) {
        String string;
        boolean bl = this.priceEditing && lI11l1lIlIlI1l2.RotationManager().equals(this.priceItemId);
        long tracers = AutoBuyToolPanel.config().l1IIl11lI(lI11l1lIlIlI1l2);
        Color i1111IIl1ll1l111lIIl111lIl = zenithStyle.getPrimaryColor().lI11lIl11Il11111llll();
        float f2 = this.hot("price:hover", l11lIlIIll1III13.contains(n, n2) && l11lIlIIll1III12.contains(n, n2));
        float f3 = this.hot("price:focus", bl);
        float f4 = 1.0f - this.since("price:" + lI11l1lIlIlI1l2.RotationManager(), 500L);
        org.zenith.utility.render.display.base.II1Il11l111II11IIl iI1Il11l111II11IIl = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(CARD_ROUND);
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(l11lIlIIll1III13.WeatherRenderer(), l11lIlIIll1III13.WeatherPresets(), l11lIlIIll1III13.width(), l11lIlIIll1III13.height(), iI1Il11l111II11IIl, zenithStyle.getPanelLeftBackground().lI11lIl11Il11111llll().IllI1l1l1(zenithStyle.getDisableActiveBg().lI11lIl11Il11111llll(), f2 * 0.4f).IllI1l1l1(i1111IIl1ll1l111lIIl111lIl.CosmeticsCatalog(0.18f), f4 * 0.7f).I1lllIIlIlll(f));
        ilIlll1llI1I11l11l111I1l1.drawRoundedBorder(l11lIlIIll1III13.WeatherRenderer(), l11lIlIIll1III13.WeatherPresets(), l11lIlIIll1III13.width(), l11lIlIIll1III13.height(), 0.2f + f3 * 0.15f, iI1Il11l111II11IIl, zenithStyle.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(2.0f + f2 * 2.0f).IllI1l1l1(i1111IIl1ll1l111lIIl111lIl.CosmeticsCatalog(0.7f), f3).I1lllIIlIlll(f));
        MenuGlyph.COINS.draw(ilIlll1llI1I11l11l111I1l1, l11lIlIIll1III13.WeatherRenderer() + 5.0f, l11lIlIIll1III13.WeatherPresets() + (l11lIlIIll1III13.height() - 6.0f) / 2.0f, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().IllI1l1l1(i1111IIl1ll1l111lIIl111lIl, Math.max(f3, tracers > 0L ? 0.7f : 0.0f)).I1lllIIlIlll(f));
        this.hits.add(new Hit(l11lIlIIll1III13, l11lIlIIll1III12, ll1111Il1l1l1lII1112 -> {
            if (ll1111Il1l1l1lII1112 != ll1111Il1l1l1lII111.vZ) {
                return;
            }
            if (!this.priceEditing || !lI11l1lIlIlI1l2.RotationManager().equals(this.priceItemId)) {
                this.startPrice(lI11l1lIlIlI1l2);
                II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
            }
        }));
        boolean bl2 = bl ? !this.priceDigits.isEmpty() : tracers > 0L;
        float f5 = 11.0f;
        MojangApi l11lIlIIll1III14 = new MojangApi(l11lIlIIll1III13.WeatherRenderer() + l11lIlIIll1III13.width() - 3.0f - f5, l11lIlIIll1III13.WeatherPresets() + (l11lIlIIll1III13.height() - f5) / 2.0f, f5, f5);
        float f6 = l11lIlIIll1III13.WeatherRenderer() + 15.0f;
        float f7 = (bl2 ? l11lIlIIll1III14.WeatherRenderer() - 3.0f : l11lIlIIll1III13.WeatherRenderer() + l11lIlIIll1III13.width() - 5.0f) - f6;
        Font font = Fonts.NEW_MEDIUM.getFont(5.2f);
        Font font2 = Fonts.NEW_REGULAR.getFont(4.8f);
        String string2 = bl ? (this.priceDigits.isEmpty() ? "" : AutoBuyToolPanel.full(AutoBuyToolPanel.parseDigits(this.priceDigits))) : (string = tracers > 0L ? AutoBuyToolPanel.full(tracers) : "");
        if (string.isEmpty()) {
            String string3 = AutoBuyToolPanel.t("gui.tools.autobuy.price.placeholder").replace("{discount}", String.valueOf(AutoBuyToolPanel.module().llIllllIlI1l1lllI1II1Illl()));
            ilIlll1llI1I11l11l111I1l1.drawText(font2, font2.clip(string3, f7), f6, l11lIlIIll1III13.WeatherPresets() + (l11lIlIIll1III13.height() - font2.height()) / 2.0f, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f));
        } else {
            ilIlll1llI1I11l11l111I1l1.drawText(font, font.clip(string, f7), f6, l11lIlIIll1III13.WeatherPresets() + (l11lIlIIll1III13.height() - font.height()) / 2.0f, zenithStyle.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(f));
        }
        if (bl && System.currentTimeMillis() / 500L % 2L == 0L) {
            float f8 = f6 + Math.min(f7, string.isEmpty() ? 0.0f : font.width(string)) + 0.8f;
            ilIlll1llI1I11l11l111I1l1.drawRect(f8, l11lIlIIll1III13.WeatherPresets() + (l11lIlIIll1III13.height() - font.height()) / 2.0f - 1.0f, 0.8f, font.height() + 2.0f, zenithStyle.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(f * 0.85f));
        }
        if (bl2) {
            float f9 = this.hot("price:clear", l11lIlIIll1III14.contains(n, n2) && l11lIlIIll1III12.contains(n, n2));
            if (f9 > 0.01f) {
                ilIlll1llI1I11l11l111I1l1.drawRoundedRect(l11lIlIIll1III14.WeatherRenderer(), l11lIlIIll1III14.WeatherPresets(), f5, f5, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(f5 / 2.0f), DANGER.CosmeticsCatalog(0.18f * f9).I1lllIIlIlll(f));
            }
            MenuGlyph.CLOSE.draw(ilIlll1llI1I11l11l111I1l1, l11lIlIIll1III14.WeatherRenderer() + (f5 - 6.0f) / 2.0f, l11lIlIIll1III14.WeatherPresets() + (f5 - 6.0f) / 2.0f, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().IllI1l1l1(DANGER, f9).I1lllIIlIlll(f));
            this.hits.add(new Hit(l11lIlIIll1III14, l11lIlIIll1III12, ll1111Il1l1l1lII1112 -> {
                if (ll1111Il1l1l1lII1112 != ll1111Il1l1l1lII111.vZ) {
                    return;
                }
                this.cancelPrice();
                AutoBuyToolPanel.config().II1Il11l111II11IIl(lI11l1lIlIlI1l2, 0L);
                this.mark("price:" + lI11l1lIlIlI1l2.RotationManager());
                II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(true);
            }));
        }
    }

    private List<String> nameLines(lI11l1lIlIlI1l lI11l1lIlIlI1l2, Font font, float f) {
        Object object;
        String string = lI11l1lIlIlI1l2.RotationManager() + "|" + Math.round(f * 2.0f);
        List<String> list = this.nameLines.get(string);
        if (list != null) {
            return list;
        }
        String string2 = lI11l1lIlIlI1l2.name() == null ? "" : lI11l1lIlIlI1l2.name().trim();
        ArrayList<String> arrayList = new ArrayList<String>(AutoBuyToolPanel.wrapText(string2, font, f, 2));
        if (arrayList.isEmpty()) {
            arrayList.add("");
        }
        int n = 0;
        for (String string3 : arrayList) {
            n += string3.length() + 1;
        }
        if (n - 1 < string2.length()) {
            object = (String)arrayList.getLast();
            while (!((String)object).isEmpty() && font.width((String)object + "\u2026") > f) {
                object = ((String)object).substring(0, ((String)object).length() - 1);
            }
            arrayList.set(arrayList.size() - 1, ((String)object).stripTrailing() + "\u2026");
        }
        object = List.copyOf(arrayList);
        if (this.nameLines.size() > 512) {
            this.nameLines.clear();
        }
        this.nameLines.put(string, (List<String>)object);
        return object;
    }

    private void cancelPrice() {
        this.priceEditing = false;
        this.priceItemId = null;
    }

    private void renderProfiles(Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, float f, float f2, float f3, float f4, float f5, ZenithStyle zenithStyle) {
        MojangApi l11lIlIIll1III12 = this.settingsSection(ilIlll1llI1I11l11l111I1l1, n, n2, "profiles", AutoBuyToolPanel.t("gui.tools.autobuy.configs"), MenuGlyph.CONFIGS, this.profileInput(), AutoBuyToolPanel.t("gui.tools.autobuy.configs.save"), MenuGlyph.CHECK, this::saveProfile, f, f2, f3, f4, f5, zenithStyle);
        if (this.profiles.isEmpty()) {
            AutoBuyToolPanel.emptyLine(ilIlll1llI1I11l11l111I1l1, l11lIlIIll1III12, AutoBuyToolPanel.t("gui.tools.autobuy.configs.empty"), f5, zenithStyle);
            return;
        }
        float f6 = 6.0f + (float)this.profiles.size() * 16.5f;
        float f7 = this.profilesScroll.update(f6, l11lIlIIll1III12.height());
        this.areas.add(new ScrollArea(l11lIlIIll1III12, this.profilesScroll, 33.0f));
        Font font = Fonts.NEW_MEDIUM.getFont(5.0f);
        Font font2 = Fonts.NEW_MEDIUM.getFont(4.6f);
        MsdfRenderer.flushBatch();
        ilIlll1llI1I11l11l111I1l1.enableScissor(l11lIlIIll1III12.WeatherRenderer(), l11lIlIIll1III12.WeatherPresets() + 1.0f, l11lIlIIll1III12.WeatherRenderer() + l11lIlIIll1III12.width(), l11lIlIIll1III12.WeatherPresets() + l11lIlIIll1III12.height() - 1.0f);
        for (int i = 0; i < this.profiles.size(); ++i) {
            String string = this.profiles.get(i);
            float f8 = l11lIlIIll1III12.WeatherPresets() + 3.0f + (float)i * 16.5f - f7;
            MojangApi l11lIlIIll1III13 = new MojangApi(l11lIlIIll1III12.WeatherRenderer() + 3.0f, f8, l11lIlIIll1III12.width() - 6.0f, 16.5f);
            float f9 = this.hot("profile:" + string, l11lIlIIll1III13.contains(n, n2) && l11lIlIIll1III12.contains(n, n2));
            AutoBuyToolPanel.drawRowPlate(ilIlll1llI1I11l11l111I1l1, zenithStyle, l11lIlIIll1III13, f9, 0.0f, f5);
            String string2 = "delete:" + string;
            String string3 = "load:" + string;
            MojangApi l11lIlIIll1III14 = new MojangApi(l11lIlIIll1III13.WeatherRenderer() + l11lIlIIll1III13.width() - 14.0f, f8 + 2.5f, 11.5f, 11.5f);
            boolean bl = string2.equals(this.armedProfile);
            MenuGlyph menuGlyph = bl ? MenuGlyph.WARNING : MenuGlyph.CLOSE;
            menuGlyph.draw(ilIlll1llI1I11l11l111I1l1, l11lIlIIll1III14.WeatherRenderer() + (l11lIlIIll1III14.width() - 6.0f) / 2.0f, f8 + 5.25f, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().IllI1l1l1(DANGER, bl || l11lIlIIll1III14.contains(n, n2) ? 1.0f : 0.0f).I1lllIIlIlll(f5));
            this.hits.add(new Hit(l11lIlIIll1III14, l11lIlIIll1III12, ll1111Il1l1l1lII1112 -> {
                if (ll1111Il1l1l1lII1112 != ll1111Il1l1l1lII111.vZ || !this.armProfile(string2)) {
                    return;
                }
                AutoBuyToolPanel.config().lI11ll1II111(string);
                this.refreshSettings();
                II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(true);
            }));
            String string4 = AutoBuyToolPanel.t(string3.equals(this.armedProfile) ? "gui.tools.autobuy.history.confirm" : "gui.tools.autobuy.configs.load");
            float f10 = font2.width(string4) + 8.0f;
            MojangApi l11lIlIIll1III15 = new MojangApi(l11lIlIIll1III14.WeatherRenderer() - 3.0f - f10, f8 + 2.0f, f10, 12.5f);
            float f11 = this.hot("profile:load:" + string, l11lIlIIll1III15.contains(n, n2) && l11lIlIIll1III12.contains(n, n2));
            Color i1111IIl1ll1l111lIIl111lIl = zenithStyle.getPrimaryColor().lI11lIl11Il11111llll();
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(l11lIlIIll1III15.WeatherRenderer(), l11lIlIIll1III15.WeatherPresets(), l11lIlIIll1III15.width(), l11lIlIIll1III15.height(), org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(CARD_ROUND * 0.8f), i1111IIl1ll1l111lIIl111lIl.CosmeticsCatalog(0.14f + 0.14f * f11).I1lllIIlIlll(f5));
            ilIlll1llI1I11l11l111I1l1.drawText(font2, string4, l11lIlIIll1III15.WeatherRenderer() + 4.0f, l11lIlIIll1III15.WeatherPresets() + (l11lIlIIll1III15.height() - font2.height()) / 2.0f, i1111IIl1ll1l111lIIl111lIl.IllI1l1l1(Color.Sa, 0.25f + 0.3f * f11).I1lllIIlIlll(f5));
            this.hits.add(new Hit(l11lIlIIll1III15, l11lIlIIll1III12, ll1111Il1l1l1lII1112 -> {
                if (ll1111Il1l1l1lII1112 != ll1111Il1l1l1lII111.vZ || !this.armProfile(string3)) {
                    return;
                }
                this.commitPrice();
                if (AutoBuyToolPanel.config().II1lI1IlII1l1ll1(string)) {
                    this.refreshSettings();
                    this.refreshCounts();
                    II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
                }
            }));
            ilIlll1llI1I11l11l111I1l1.drawText(font, font.clip(string, l11lIlIIll1III15.WeatherRenderer() - 3.0f - (l11lIlIIll1III13.WeatherRenderer() + 5.0f)), l11lIlIIll1III13.WeatherRenderer() + 5.0f, f8 + (16.5f - font.height()) / 2.0f, zenithStyle.getTextSecondary().lI11lIl11Il11111llll().IllI1l1l1(zenithStyle.getTextEnable().lI11lIl11Il11111llll(), f9).I1lllIIlIlll(f5));
        }
        MsdfRenderer.flushBatch();
        ilIlll1llI1I11l11l111I1l1.disableScissor();
        AutoBuyToolPanel.scrollbar(ilIlll1llI1I11l11l111I1l1, l11lIlIIll1III12.WeatherRenderer() + l11lIlIIll1III12.width() - 2.5f, l11lIlIIll1III12.WeatherPresets() + 3.0f, l11lIlIIll1III12.height() - 6.0f, f6, l11lIlIIll1III12.height(), f7, f5, zenithStyle);
    }

    private float switchRow(Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, MojangApi l11lIlIIll1III12, String string, String string2, MenuGlyph menuGlyph, boolean bl, float f, float f2, float f3, float f4, ZenithStyle zenithStyle, Runnable runnable) {
        MojangApi l11lIlIIll1III13 = new MojangApi(f, f2, f3, 16.5f);
        float f5 = this.hot(string, l11lIlIIll1III13.contains(n, n2) && l11lIlIIll1III12.contains(n, n2));
        org.zenith.utility.render.display.base.II1Il11l111II11IIl iI1Il11l111II11IIl = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(CARD_ROUND * 0.8f);
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(l11lIlIIll1III13.WeatherRenderer(), l11lIlIIll1III13.WeatherPresets(), l11lIlIIll1III13.width(), l11lIlIIll1III13.height(), iI1Il11l111II11IIl, zenithStyle.getPanelLeftBackground().lI11lIl11Il11111llll().IllI1l1l1(zenithStyle.getDisableActiveBg().lI11lIl11Il11111llll(), f5 * 0.7f).I1lllIIlIlll(f4));
        Color i1111IIl1ll1l111lIIl111lIl = zenithStyle.getTextSecondary().lI11lIl11Il11111llll().IllI1l1l1(zenithStyle.getTextEnable().lI11lIl11Il11111llll(), f5);
        menuGlyph.draw(ilIlll1llI1I11l11l111I1l1, f + 5.0f, f2 + 5.25f, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().IllI1l1l1(zenithStyle.getPrimaryColor().lI11lIl11Il11111llll(), bl ? 0.8f : 0.0f).I1lllIIlIlll(f4));
        Font font = Fonts.NEW_MEDIUM.getFont(5.0f);
        float f6 = f + f3 - 5.0f - 11.0f;
        float f7 = f + 5.0f + 6.0f + 4.0f;
        ilIlll1llI1I11l11l111I1l1.drawText(font, font.clip(string2, f6 - 4.0f - f7), f7, f2 + (16.5f - font.height()) / 2.0f, i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll(f4));
        this.drawSwitch(ilIlll1llI1I11l11l111I1l1, string + ":sw", f6, f2 + 5.0f, 11.0f, 6.5f, bl, f4, zenithStyle);
        this.hits.add(new Hit(l11lIlIIll1III13, l11lIlIIll1III12, ll1111Il1l1l1lII1112 -> {
            if (ll1111Il1l1l1lII1112 == ll1111Il1l1l1lII111.vZ) {
                runnable.run();
            }
        }));
        return f2 + 16.5f;
    }

    static String compact(long tracers) {
        if (tracers < 0L) {
            return "\u2014";
        }
        return AutoSborToolPanel.formatPrice(tracers);
    }

    private void field(Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, String string, MojangApi l11lIlIIll1III12, TextBox ill11II1Il1IIlI1Il, MenuGlyph menuGlyph, float f, ZenithStyle zenithStyle) {
        boolean bl = ill11II1Il1IIlI1Il.isSelected();
        float f2 = this.hot("field:" + string, l11lIlIIll1III12.contains(n, n2));
        float f3 = this.hot("focus:" + string, bl);
        org.zenith.utility.render.display.base.II1Il11l111II11IIl iI1Il11l111II11IIl = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(CARD_ROUND);
        Color i1111IIl1ll1l111lIIl111lIl = zenithStyle.getPrimaryColor().lI11lIl11Il11111llll();
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(l11lIlIIll1III12.WeatherRenderer(), l11lIlIIll1III12.WeatherPresets(), l11lIlIIll1III12.width(), l11lIlIIll1III12.height(), iI1Il11l111II11IIl, zenithStyle.getPanelLeftBackground().lI11lIl11Il11111llll().IllI1l1l1(zenithStyle.getDisableActiveBg().lI11lIl11Il11111llll(), f2 * 0.4f).I1lllIIlIlll(f));
        ilIlll1llI1I11l11l111I1l1.drawRoundedBorder(l11lIlIIll1III12.WeatherRenderer(), l11lIlIIll1III12.WeatherPresets(), l11lIlIIll1III12.width(), l11lIlIIll1III12.height(), 0.2f + f3 * 0.15f, iI1Il11l111II11IIl, zenithStyle.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(2.0f + f2 * 2.0f).IllI1l1l1(i1111IIl1ll1l111lIIl111lIl.CosmeticsCatalog(0.7f), f3).I1lllIIlIlll(f));
        menuGlyph.draw(ilIlll1llI1I11l11l111I1l1, l11lIlIIll1III12.WeatherRenderer() + 5.0f, l11lIlIIll1III12.WeatherPresets() + (l11lIlIIll1III12.height() - 6.0f) / 2.0f, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().IllI1l1l1(i1111IIl1ll1l111lIIl111lIl, f3).I1lllIIlIlll(f));
        Font font = Fonts.NEW_MEDIUM.getFont(5.0f);
        ill11II1Il1IIlI1Il.II1Il11l111II11IIl(font);
        ill11II1Il1IIlI1Il.setWidth(l11lIlIIll1III12.width() - 20.0f);
        ill11II1Il1IIlI1Il.II1Il11l111II11IIl(ilIlll1llI1I11l11l111I1l1, l11lIlIIll1III12.WeatherRenderer() + 15.0f, l11lIlIIll1III12.WeatherPresets() + (l11lIlIIll1III12.height() - font.height()) / 2.0f, zenithStyle.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(f), zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f));
    }

    private TextBox searchInput() {
        if (this.searchInput == null) {
            this.searchInput = new TextBox(new Vector2f(0.0f, 0.0f), Fonts.NEW_MEDIUM.getFont(5.0f), AutoBuyToolPanel.t("gui.tools.autobuy.search"), 32.0f);
            this.searchInput.setMaxLength(32);
        }
        return this.searchInput;
    }

    private static AutoBuy module() {
        if (__avt == 23070) {
            return AutoBuy.l1IllIlllIlI11l11;
        }
        throw new IllegalStateException();
    }

    static String full(long tracers) {
        String string = Long.toString(Math.abs(tracers));
        StringBuilder stringBuilder = new StringBuilder(string.length() + string.length() / 3);
        for (int i = 0; i < string.length(); ++i) {
            if (i > 0 && (string.length() - i) % 3 == 0) {
                stringBuilder.append(' ');
            }
            stringBuilder.append(string.charAt(i));
        }
        return (tracers < 0L ? "-" : "") + String.valueOf(stringBuilder);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    protected void renderFloating(Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, float f, ZenithStyle zenithStyle) {
        float f2;
        boolean bl;
        long tracers = System.currentTimeMillis();
        if (this.hoverItem != this.hoverCandidate) {
            this.hoverCandidate = this.hoverItem;
            this.hoverSince = tracers;
        }
        boolean bl2 = bl = this.hoverItem != null && tracers - this.hoverSince >= 380L;
        if (bl) {
            this.lastHoverItem = this.hoverItem;
        }
        if ((f2 = this.hot("tooltip", bl)) < 0.02f || this.lastHoverItem == null) {
            return;
        }
        lI11l1lIlIlI1l lI11l1lIlIlI1l2 = this.lastHoverItem;
        float f3 = f * f2;
        Color i1111IIl1ll1l111lIIl111lIl = zenithStyle.getPrimaryColor().lI11lIl11Il11111llll();
        Font font = Fonts.NEW_MEDIUM.getFont(5.0f);
        Font font2 = Fonts.NEW_REGULAR.getFont(4.4f);
        String string = lI11l1lIlIlI1l2.name() == null ? "" : lI11l1lIlIlI1l2.name();
        String string2 = this.tooltipLine(lI11l1lIlIlI1l2);
        float f4 = 15.0f;
        float f5 = Math.max(font.width(string), font2.width(string2));
        float f6 = 4.0f + f4 + 6.0f + f5 + 7.0f;
        float f7 = f4 + 8.0f;
        float f8 = (float)n + 9.0f;
        float f9 = (float)n2 + 9.0f + (1.0f - f2) * 3.0f;
        org.zenith.utility.render.display.base.II1Il11l111II11IIl iI1Il11l111II11IIl = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(CARD_ROUND + 1.0f);
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f8 - 1.0f, f9 + 1.5f, f6 + 2.0f, f7 + 1.5f, iI1Il11l111II11IIl, Color.Sb.CosmeticsCatalog(0.3f).I1lllIIlIlll(f3));
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f8, f9, f6, f7, iI1Il11l111II11IIl, zenithStyle.getRightBackground().lI11lIl11Il11111llll().CosmeticsCatalog(0.97f).I1lllIIlIlll(f3));
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f8, f9, f6, f7, iI1Il11l111II11IIl, AutoBuyToolPanel.cardFill(zenithStyle, 0.2f).I1lllIIlIlll(f3));
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f8, f9, f6, f7, iI1Il11l111II11IIl, i1111IIl1ll1l111lIIl111lIl.CosmeticsCatalog(0.07f).I1lllIIlIlll(f3));
        ilIlll1llI1I11l11l111I1l1.drawRoundedBorder(f8, f9, f6, f7, 0.25f, iI1Il11l111II11IIl, i1111IIl1ll1l111lIIl111lIl.CosmeticsCatalog(0.4f).I1lllIIlIlll(f3));
        AutoBuyToolPanel.tile(ilIlll1llI1I11l11l111I1l1, zenithStyle, f8 + 4.0f, f9 + 4.0f, f4, i1111IIl1ll1l111lIIl111lIl, 0.45f, f3);
        float f10 = 11.0f;
        lI11l1I1l11.begin();
        try {
            this.drawItem(ilIlll1llI1I11l11l111I1l1, lI11l1lIlIlI1l2.icon(), f8 + 4.0f + (f4 - f10) / 2.0f, f9 + 4.0f + (f4 - f10) / 2.0f, f10, f3);
        }
        finally {
            lI11l1I1l11.end();
        }
        float f11 = f8 + 4.0f + f4 + 6.0f;
        float f12 = font.height() + 2.0f + font2.height();
        float f13 = f9 + (f7 - f12) / 2.0f;
        ilIlll1llI1I11l11l111I1l1.drawText(font, string, f11, f13, zenithStyle.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(f3));
        ilIlll1llI1I11l11l111I1l1.drawText(font2, string2, f11, f13 + font.height() + 2.0f, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().IllI1l1l1(i1111IIl1ll1l111lIIl111lIl, 0.25f).I1lllIIlIlll(f3));
    }

    private float drawCard(Animation ilIlll1llI1I11l11l111I1l1, lI11l1lIlIlI1l lI11l1lIlIlI1l2, MojangApi l11lIlIIll1III12, MojangApi l11lIlIIll1III13, float f, float f2, ZenithStyle zenithStyle) {
        Object object;
        boolean bl;
        Color i1111IIl1ll1l111lIIl111lIl = zenithStyle.getPrimaryColor().lI11lIl11Il11111llll();
        ll1lI111IIIIIIIlIl11I11II ll1lI111IIIIIIIlIl11I11II2 = AutoBuyToolPanel.config();
        boolean bl2 = ll1lI111IIIIIIIlIl11I11II2.lIIl11l111lIIl1ll(lI11l1lIlIlI1l2);
        long tracers = ll1lI111IIIIIIIlIl11I11II2.l1IIl11lI(lI11l1lIlIlI1l2);
        l11llI1Ill1IllIIlI1lllIIlIII.II1Il11l111II11IIl iI1Il11l111II11IIl = AutoBuyToolPanel.prices().I1llIIl1l11lIIl1IlIIl1(lI11l1lIlIlI1l2.RotationManager());
        boolean bl3 = lI11l1lIlIlI1l2.RotationManager().equals(this.selectedId);
        String string = "card:" + lI11l1lIlIlI1l2.RotationManager();
        float f3 = this.hot(string + ":on", bl2);
        float f4 = this.hot(string + ":sel", bl3);
        float f5 = 0.4f + 0.6f * Math.max(f3, Math.max(f * 0.5f, f4 * 0.5f));
        float f6 = f2 * f5;
        float f7 = this.pressed(string);
        float f8 = f7 * 1.2f;
        float f9 = f * 0.8f;
        float f10 = l11lIlIIll1III12.WeatherRenderer() + f8;
        float f11 = l11lIlIIll1III12.WeatherPresets() + f8 - f9;
        float f12 = l11lIlIIll1III12.width() - f8 * 2.0f;
        float f13 = l11lIlIIll1III12.height() - f8 * 2.0f;
        org.zenith.utility.render.display.base.II1Il11l111II11IIl iI1Il11l111II11IIl2 = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(CARD_ROUND);
        if (f > 0.01f) {
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f10 - 1.5f, f11 - 1.5f, f12 + 3.0f, f13 + 3.0f, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(CARD_ROUND + 1.5f), i1111IIl1ll1l111lIIl111lIl.CosmeticsCatalog(0.07f * f).I1lllIIlIlll(f2));
        }
        float f14 = 1.0f - this.since("flash:" + lI11l1lIlIlI1l2.RotationManager(), 520L);
        Color i1111IIl1ll1l111lIIl111lIl2 = AutoBuyToolPanel.cardFill(zenithStyle, f).IllI1l1l1(i1111IIl1ll1l111lIIl111lIl.CosmeticsCatalog(0.16f), f3 * 0.35f + f4 * 0.45f + f14 * 0.5f);
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f10, f11, f12, f13, iI1Il11l111II11IIl2, i1111IIl1ll1l111lIIl111lIl2.I1lllIIlIlll(f6));
        float f15 = Math.max(f4 * (0.75f + 0.25f * AutoBuyToolPanel.pulse(0.9f)), 0.0f);
        if (f15 > 0.01f) {
            ilIlll1llI1I11l11l111I1l1.drawRoundedBorder(f10, f11, f12, f13, 0.4f, iI1Il11l111II11IIl2, i1111IIl1ll1l111lIIl111lIl.CosmeticsCatalog(0.9f * f15).I1lllIIlIlll(f2));
        } else {
            Color i1111IIl1ll1l111lIIl111lIl3 = zenithStyle.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(2.0f + f * 2.0f).IllI1l1l1(i1111IIl1ll1l111lIIl111lIl.CosmeticsCatalog(0.45f), f3);
            ilIlll1llI1I11l11l111I1l1.drawRoundedBorder(f10, f11, f12, f13, 0.2f, iI1Il11l111II11IIl2, i1111IIl1ll1l111lIIl111lIl3.I1lllIIlIlll(f6));
        }
        float f16 = f10 + 4.0f;
        float f17 = f11 + 4.0f;
        AutoBuyToolPanel.tile(ilIlll1llI1I11l11l111I1l1, zenithStyle, f16, f17, 28.0f, bl2 ? i1111IIl1ll1l111lIIl111lIl : zenithStyle.getTextTertiary().lI11lIl11Il11111llll(), 0.25f + 0.35f * f3 + 0.2f * f, f6);
        float f18 = f10 + f12 - 4.0f - 11.0f;
        float f19 = f11 + 4.0f + 0.5f;
        this.drawSwitch(ilIlll1llI1I11l11l111I1l1, string + ":sw", f18, f19, 11.0f, 6.5f, bl2, f2 * (0.55f + 0.45f * f5), zenithStyle);
        float f20 = f16 + 28.0f + 4.0f;
        float f21 = f10 + f12 - 4.0f - f20;
        Font font = Fonts.NEW_MEDIUM.getFont(4.4f);
        String string2 = AutoBuyToolPanel.t("gui.tools.autobuy.card.own");
        if (tracers > 0L) {
            float f22 = font.width(string2) + 5.0f;
            if (f22 <= f18 - 2.0f - f20) {
                AutoBuyToolPanel.tagPill(ilIlll1llI1I11l11l111I1l1, font, f20, f11 + 4.0f - 0.5f, string2, i1111IIl1ll1l111lIIl111lIl, f6);
            } else {
                this.afterIcons.add(() -> AutoBuyToolPanel.cornerBadge(ilIlll1llI1I11l11l111I1l1, MenuGlyph.COINS, f16 - 1.5f, f17 - 1.5f, i1111IIl1ll1l111lIIl111lIl, zenithStyle, f6));
            }
        }
        Font font2 = Fonts.NEW_MEDIUM.getFont(4.8f);
        Font font3 = Fonts.NEW_REGULAR.getFont(4.4f);
        float f23 = 0.75f;
        float f24 = 6.0f * f23;
        boolean bl4 = f21 >= 24.0f;
        float f25 = f20 + (bl4 ? f24 + 1.8f : 0.0f);
        float f26 = f10 + f12 - 4.0f - f25;
        float f27 = f11 + 4.0f + 6.5f + 5.5f;
        boolean bl5 = bl = iI1Il11l111II11IIl != null && System.currentTimeMillis() - iI1Il11l111II11IIl.Il1II11lI11I11IIllI1llI() > 21600000L;
        if (bl4) {
            AutoBuyToolPanel.bigGlyph(ilIlll1llI1I11l11l111I1l1, MenuGlyph.PULSE, f20 + f24 / 2.0f, f27 + font2.height() / 2.0f, f23, (bl ? WARN : zenithStyle.getTextTertiary().lI11lIl11Il11111llll()).I1lllIIlIlll(f6));
        }
        if (iI1Il11l111II11IIl != null) {
            String string3 = AutoBuyToolPanel.compact(iI1Il11l111II11IIl.IIIlIllllI1IlIll());
            ilIlll1llI1I11l11l111I1l1.drawText(font2, font2.clip(string3, f26 - (bl ? 4.0f : 0.0f)), f25, f27, zenithStyle.getTextSecondary().lI11lIl11Il11111llll().IllI1l1l1(zenithStyle.getTextEnable().lI11lIl11Il11111llll(), f).I1lllIIlIlll(f6));
            if (bl) {
                AutoBuyToolPanel.dot(ilIlll1llI1I11l11l111I1l1, Math.min(f25 + font2.width(string3) + 2.5f, f10 + f12 - 4.0f - 1.2f), f27 + font2.height() / 2.0f, 2.4f, WARN, 0.0f, f6);
            }
        } else {
            ilIlll1llI1I11l11l111I1l1.drawText(font3, font3.clip(AutoBuyToolPanel.t("gui.tools.autobuy.card.noMarket"), f26), f25, f27 + (font2.height() - font3.height()) / 2.0f, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f6));
        }
        float f28 = f27 + font2.height() + 2.5f;
        long l2 = AutoBuyToolPanel.module().II1Il11l111II11IIl(lI11l1lIlIlI1l2);
        if (bl4) {
            AutoBuyToolPanel.bigGlyph(ilIlll1llI1I11l11l111I1l1, MenuGlyph.LIMIT_MAX, f20 + f24 / 2.0f, f28 + font2.height() / 2.0f, f23, (l2 < 0L ? zenithStyle.getTextTertiary().lI11lIl11Il11111llll() : i1111IIl1ll1l111lIIl111lIl).I1lllIIlIlll(f6));
        }
        String string4 = l2 < 0L ? "\u2014" : "\u2264 " + AutoBuyToolPanel.compact(l2);
        ilIlll1llI1I11l11l111I1l1.drawText(font2, font2.clip(string4, f26), f25, f28, (l2 < 0L ? zenithStyle.getTextTertiary().lI11lIl11Il11111llll() : i1111IIl1ll1l111lIIl111lIl.IllI1l1l1(Color.Sa, 0.2f + 0.2f * f)).I1lllIIlIlll(f6));
        if (!ll1lI111IIIIIIIlIl11I11II2.l1lll11l1l((lI11l1lIlIlI1l)lI11l1lIlIlI1l2).l1I1II1Il111llll1IlI1I1) {
            object = zenithStyle.getTextTertiary().lI11lIl11Il11111llll();
            this.afterIcons.add(() -> AutoBuyToolPanel.lambda$drawCard$8(ilIlll1llI1I11l11l111I1l1, f16, f17, (Color)object, zenithStyle, f6));
        }
        object = Fonts.NEW_MEDIUM.getFont(4.8f);
        float f29 = f12 - 8.0f;
        List<String> list = this.nameLines(lI11l1lIlIlI1l2, (Font)object, f29);
        float f30 = ((Font)object).height() + 1.2f;
        float f31 = f17 + 28.0f + 3.0f;
        float f32 = f11 + f13 - 4.0f;
        float f33 = f31 + Math.max(0.0f, (f32 - f31 - (float)list.size() * f30 + 1.2f) / 2.0f);
        for (String string5 : list) {
            ilIlll1llI1I11l11l111I1l1.drawText((Font)object, string5, f10 + 4.0f, f33, zenithStyle.getTextSecondary().lI11lIl11Il11111llll().IllI1l1l1(zenithStyle.getTextEnable().lI11lIl11Il11111llll(), Math.max(f, f4)).I1lllIIlIlll(f6));
            f33 += f30;
        }
        MojangApi l11lIlIIll1III14 = new MojangApi(f18 - 2.0f, f19 - 2.0f, 15.0f, 10.5f);
        this.hits.add(new Hit(l11lIlIIll1III12, l11lIlIIll1III13, ll1111Il1l1l1lII1112 -> this.onCardClicked(lI11l1lIlIlI1l2, (ll1111Il1l1l1lII111)((Object)ll1111Il1l1l1lII1112))));
        this.hits.add(new Hit(l11lIlIIll1III14, l11lIlIIll1III13, ll1111Il1l1l1lII1112 -> {
            if (ll1111Il1l1l1lII1112 != ll1111Il1l1l1lII111.vZ) {
                return;
            }
            this.toggleItem(lI11l1lIlIlI1l2);
        }));
        return f2 * f5;
    }

    @Override
    protected MenuGlyph headerIcon() {
        return MenuGlyph.COINS;
    }

    private float renderMarket(Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, MojangApi l11lIlIIll1III12, lI11l1lIlIlI1l lI11l1lIlIlI1l2, l11llI1Ill1IllIIlI1lllIIlIII.II1Il11l111II11IIl iI1Il11l111II11IIl, float f, float f2, float f3, float f4, ZenithStyle zenithStyle) {
        AutoBuyToolPanel.glyphCaption(ilIlll1llI1I11l11l111I1l1, zenithStyle, MenuGlyph.PULSE, AutoBuyToolPanel.t("gui.tools.autobuy.market"), f + 1.0f, f2, f4);
        if (iI1Il11l111II11IIl != null) {
            float f5 = 9.0f;
            MojangApi l11lIlIIll1III13 = new MojangApi(f + f3 - f5, f2 - 2.0f, f5, f5);
            float f6 = this.hot("market:forget", l11lIlIIll1III13.contains(n, n2) && l11lIlIIll1III12.contains(n, n2));
            if (f6 > 0.01f) {
                ilIlll1llI1I11l11l111I1l1.drawRoundedRect(l11lIlIIll1III13.WeatherRenderer(), l11lIlIIll1III13.WeatherPresets(), f5, f5, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(f5 / 2.0f), DANGER.CosmeticsCatalog(0.18f * f6).I1lllIIlIlll(f4));
            }
            MenuGlyph.RESET.draw(ilIlll1llI1I11l11l111I1l1, l11lIlIIll1III13.WeatherRenderer() + (f5 - 6.0f) / 2.0f, l11lIlIIll1III13.WeatherPresets() + (f5 - 6.0f) / 2.0f, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().IllI1l1l1(DANGER, f6).I1lllIIlIlll(f4 * (0.5f + 0.5f * f6)));
            this.hits.add(new Hit(l11lIlIIll1III13, l11lIlIIll1III12, ll1111Il1l1l1lII1112 -> {
                if (ll1111Il1l1l1lII1112 != ll1111Il1l1l1lII111.vZ) {
                    return;
                }
                AutoBuyToolPanel.prices().remove(lI11l1lIlIlI1l2.RotationManager());
                this.mark("flash:" + lI11l1lIlIlI1l2.RotationManager());
                II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(true);
            }));
        }
        f2 += 9.0f;
        Font font = Fonts.NEW_REGULAR.getFont(4.8f);
        if (iI1Il11l111II11IIl == null) {
            float f7 = 11.0f;
            List<String> list = AutoBuyToolPanel.wrapText(AutoBuyToolPanel.t("gui.tools.autobuy.market.none"), font, f3 - 12.0f - f7, 3);
            float f8 = 9.0f + (float)list.size() * (font.height() + 2.0f) - 2.0f;
            AutoBuyToolPanel.card(ilIlll1llI1I11l11l111I1l1, zenithStyle, f, f2, f3, f8, 0.0f, f4);
            MenuGlyph.RADAR.draw(ilIlll1llI1I11l11l111I1l1, f + 6.0f, f2 + (f8 - 6.0f) / 2.0f, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
            float f9 = f2 + 4.5f;
            for (String string : list) {
                ilIlll1llI1I11l11l111I1l1.drawText(font, string, f + 6.0f + f7, f9, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
                f9 += font.height() + 2.0f;
            }
            return f2 + f8;
        }
        long tracers = System.currentTimeMillis();
        boolean bl = tracers - iI1Il11l111II11IIl.Il1II11lI11I11IIllI1llI() > 21600000L;
        String[][] stringArrayArray = new String[][]{{AutoBuyToolPanel.t("gui.tools.autobuy.market"), AutoBuyToolPanel.full(iI1Il11l111II11IIl.IIIlIllllI1IlIll())}, {AutoBuyToolPanel.t("gui.tools.autobuy.market.min"), AutoBuyToolPanel.full(iI1Il11l111II11IIl.lllIlI1II())}, {AutoBuyToolPanel.t("gui.tools.autobuy.market.samples"), String.valueOf(iI1Il11l111II11IIl.llII1lllIll1l11())}, {AutoBuyToolPanel.t("gui.tools.autobuy.market.fresh"), String.valueOf(iI1Il11l111II11IIl.IIIIllII11l1111IIllI1Ill())}, {AutoBuyToolPanel.t("gui.tools.autobuy.market.age"), iI1Il11l111II11IIl.ll11I111111l111I11lIIl() < 0 ? "\u2014" : AutoBuyToolPanel.duration(iI1Il11l111II11IIl.ll11I111111l111I11lIIl())}, {AutoBuyToolPanel.t("gui.tools.autobuy.market.updated"), iI1Il11l111II11IIl.Il1II11lI11I11IIllI1llI() <= 0L ? "\u2014" : AutoBuyToolPanel.ago(tracers, iI1Il11l111II11IIl.Il1II11lI11I11IIllI1llI())}};
        MenuGlyph[] menuGlyphArray = new MenuGlyph[]{MenuGlyph.COINS, MenuGlyph.LIMIT_MIN, MenuGlyph.STACK, MenuGlyph.SPARKLE, MenuGlyph.TIMER, MenuGlyph.REFRESH};
        float f10 = 11.5f;
        float f11 = 4.0f + (float)stringArrayArray.length * f10 + 2.0f;
        AutoBuyToolPanel.card(ilIlll1llI1I11l11l111I1l1, zenithStyle, f, f2, f3, f11, 0.0f, f4);
        Font font2 = Fonts.NEW_MEDIUM.getFont(4.8f);
        float f12 = f2 + 4.0f;
        for (int i = 0; i < stringArrayArray.length; ++i) {
            Color i1111IIl1ll1l111lIIl111lIl;
            Color i1111IIl1ll1l111lIIl111lIl2;
            String string = stringArrayArray[i][1];
            float f13 = font2.width(string);
            Color i1111IIl1ll1l111lIIl111lIl3 = i == 0 ? zenithStyle.getTextEnable().lI11lIl11Il11111llll().IllI1l1l1(OK, 0.2f) : (i1111IIl1ll1l111lIIl111lIl2 = i == 5 && bl ? WARN : zenithStyle.getTextSecondary().lI11lIl11Il11111llll());
            Color i1111IIl1ll1l111lIIl111lIl4 = i == 0 ? zenithStyle.getPrimaryColor().lI11lIl11Il11111llll() : (i1111IIl1ll1l111lIIl111lIl = i == 5 && bl ? WARN : zenithStyle.getTextTertiary().lI11lIl11Il11111llll());
            if (i > 0) {
                ilIlll1llI1I11l11l111I1l1.drawRect(f + 6.0f, f12, f3 - 12.0f, 0.5f, zenithStyle.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(f4 * 1.5f));
            }
            menuGlyphArray[i].draw(ilIlll1llI1I11l11l111I1l1, f + 5.0f, f12 + (f10 - 6.0f) / 2.0f, i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll(f4));
            float f14 = f + 5.0f + 6.0f + 4.0f;
            ilIlll1llI1I11l11l111I1l1.drawText(font, font.clip(stringArrayArray[i][0], f + f3 - 6.0f - f13 - 4.0f - f14), f14, f12 + (f10 - font.height()) / 2.0f, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
            ilIlll1llI1I11l11l111I1l1.drawText(font2, string, f + f3 - 6.0f - f13, f12 + (f10 - font2.height()) / 2.0f, i1111IIl1ll1l111lIIl111lIl2.I1lllIIlIlll(f4));
            f12 += f10;
        }
        return f2 + f11;
    }

    private void refreshCounts() {
        Arrays.fill(this.groupOn, 0);
        Arrays.fill(this.groupTotal, 0);
        Arrays.fill(this.groupIcons, null);
        ll1lI111IIIIIIIlIl11I11II ll1lI111IIIIIIIlIl11I11II2 = AutoBuyToolPanel.config();
        for (lI11l1lIlIlI1l lI11l1lIlIlI1l2 : lll111ll1I1l11l1.IIlI1lIlI1I1l1I11l1lII1IIlI()) {
            int n = lI11l1lIlIlI1l2.Il1lllIII1l111lIIll().ordinal();
            if (this.groupIcons[n] == null && !lI11l1lIlIlI1l2.icon().isEmpty()) {
                this.groupIcons[n] = lI11l1lIlIlI1l2.icon();
            }
            int n2 = n;
            this.groupTotal[n2] = this.groupTotal[n2] + 1;
            if (!ll1lI111IIIIIIIlIl11I11II2.lIIl11l111lIIl1ll(lI11l1lIlIlI1l2)) continue;
            int n3 = n;
            this.groupOn[n3] = this.groupOn[n3] + 1;
        }
        this.countsReady = true;
    }

    private void ensureShown() {
        List<lI11l1lIlIlI1l> list = lll111ll1I1l11l1.IIlI1lIlI1I1l1I11l1lII1IIlI();
        String string = this.query();
        String string2 = this.group.name() + "|" + string + "|" + list.size();
        if (string2.equals(this.shownSignature)) {
            return;
        }
        this.shownSignature = string2;
        ArrayList<lI11l1lIlIlI1l> arrayList = new ArrayList<lI11l1lIlIlI1l>();
        for (lI11l1lIlIlI1l lI11l1lIlIlI1l2 : list) {
            if (!(string.isEmpty() ? lI11l1lIlIlI1l2.Il1lllIII1l111lIIll() == this.group : AutoBuyToolPanel.matches(lI11l1lIlIlI1l2, string))) continue;
            arrayList.add(lI11l1lIlIlI1l2);
        }
        this.shown = arrayList;
        this.gridScroll.reset();
        this.mark("grid");
        if (this.selectedId == null && !arrayList.isEmpty()) {
            this.selectedId = ((lI11l1lIlIlI1l)arrayList.getFirst()).RotationManager();
        }
    }

    @Override
    public void close() {
        this.commitPrice();
        this.searchInput().I1lIl1II11ll111l1lI1Il(false);
        this.sellerInput().I1lIl1II11ll111l1lI1Il(false);
        this.profileInput().I1lIl1II11ll111l1lI1Il(false);
        super.close();
    }

    private void addSeller() {
        String string = this.sellerInput().getText();
        if (string == null || string.isBlank()) {
            return;
        }
        AutoBuyToolPanel.config().l11l1IIlIlIl1l1llIl1Illl1(string);
        this.sellerInput().setText("");
        this.sellerInput().llIl1l1lII1IllIIlI1(0);
        this.refreshSettings();
        II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
    }

    private void renderStrip(Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, float f, float f2, float f3, float f4, ZenithStyle zenithStyle) {
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        Object object;
        float f12;
        float f13;
        boolean bl = AutoBuyToolPanel.module().isEnabled();
        boolean bl2 = AutoBuyToolPanel.module().II1l1II1111Il1Il();
        Color i1111IIl1ll1l111lIIl111lIl = AutoBuyToolPanel.statusColor(zenithStyle);
        AutoBuyToolPanel.accentCard(ilIlll1llI1I11l11l111I1l1, zenithStyle, f, f2, f3, 26.0f, 0.0f, f4, i1111IIl1ll1l111lIIl111lIl, bl || bl2 ? 0.35f : 0.0f);
        float f14 = 18.0f;
        Font font = Fonts.NEW_MEDIUM.getFont(5.2f);
        String string = AutoBuyToolPanel.t(bl ? "gui.tools.autobuy.stop" : "gui.tools.autobuy.start");
        float f15 = Math.max(58.0f, font.width(string) + 6.0f + 4.0f + 14.0f);
        MojangApi l11lIlIIll1III12 = new MojangApi(f + f3 - 4.0f - f15, f2 + 4.0f, f15, f14);
        String string2 = AutoBuyToolPanel.t("gui.tools.autobuy.setup");
        float f16 = Math.max(56.0f, font.width(string2) + 6.0f + 4.0f + 14.0f);
        MojangApi l11lIlIIll1III13 = new MojangApi(l11lIlIIll1III12.WeatherRenderer() - 4.0f - f16, f2 + 4.0f, f16, f14);
        this.button(ilIlll1llI1I11l11l111I1l1, zenithStyle, "run", l11lIlIIll1III12, bl ? MenuGlyph.STOP : MenuGlyph.PLAY, string, bl ? 2 : 1, true, n, n2, f4);
        if (bl) {
            this.shimmer(ilIlll1llI1I11l11l111I1l1, l11lIlIIll1III12, DANGER, f4);
        }
        this.hits.add(new Hit(l11lIlIIll1III12, null, ll1111Il1l1l1lII1112 -> {
            if (ll1111Il1l1l1lII1112 != ll1111Il1l1l1lII111.vZ) {
                return;
            }
            this.pressButton("run", n, n2);
            this.commitPrice();
            AutoBuyToolPanel.module().toggle();
            II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
        }));
        this.renderSetupButton(ilIlll1llI1I11l11l111I1l1, n, n2, l11lIlIIll1III13, bl2, string2, f4, zenithStyle);
        float f17 = f + 9.0f;
        float f18 = f2 + 13.0f;
        float f19 = f13 = bl || bl2 ? AutoBuyToolPanel.pulse(1.1f) : 0.0f;
        if (bl || bl2) {
            f12 = 4.0f + 3.0f * f13;
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f17 - f12 / 2.0f, f18 - f12 / 2.0f, f12, f12, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(f12 / 2.0f), i1111IIl1ll1l111lIIl111lIl.CosmeticsCatalog(0.25f * (1.0f - f13)).I1lllIIlIlll(f4));
        }
        AutoBuyToolPanel.dot(ilIlll1llI1I11l11l111I1l1, f17, f18, 4.0f, i1111IIl1ll1l111lIIl111lIl, 0.0f, f4);
        f12 = f17 + 6.0f;
        Color i1111IIl1ll1l111lIIl111lIl2 = zenithStyle.getPrimaryColor().lI11lIl11Il11111llll();
        ArrayList<Chip> arrayList = new ArrayList<Chip>();
        arrayList.add(new Chip(MenuGlyph.CHECK, AutoBuyToolPanel.t("gui.tools.autobuy.chip.bought"), String.valueOf(Math.max(0, AutoBuyToolPanel.module().IIIlI1ll1Illl1ll1I1I1I())), zenithStyle.getTextEnable().lI11lIl11Il11111llll()));
        arrayList.add(new Chip(MenuGlyph.COINS, AutoBuyToolPanel.t("gui.tools.autobuy.chip.spent"), AutoBuyToolPanel.compact(AutoBuyToolPanel.module().IIIIIlIIIIl()), zenithStyle.getTextEnable().lI11lIl11Il11111llll()));
        arrayList.add(new Chip(MenuGlyph.PULSE, AutoBuyToolPanel.t("gui.tools.autobuy.chip.profit"), "+" + AutoBuyToolPanel.compact(AutoBuyToolPanel.module().l1Il1l1lllllll1I1III1Il1I1()), OK));
        long tracers = AutoBuyToolPanel.module().IIIlIIIll1IlI1lI1ll1();
        arrayList.add(new Chip(MenuGlyph.STORAGE, AutoBuyToolPanel.t("gui.tools.autobuy.chip.balance"), tracers < 0L ? "\u2014" : AutoBuyToolPanel.compact(tracers), i1111IIl1ll1l111lIIl111lIl2.IllI1l1l1(Color.Sa, 0.25f)));
        Font font2 = Fonts.NEW_REGULAR.getFont(4.6f);
        Font font3 = Fonts.NEW_MEDIUM.getFont(5.0f);
        float f20 = l11lIlIIll1III13.WeatherRenderer() - 6.0f;
        float f21 = 70.0f;
        boolean bl3 = true;
        float f22 = AutoBuyToolPanel.chipsWidth(arrayList, font2, font3, true);
        if (f20 - f22 < f12 + f21) {
            bl3 = false;
            f22 = AutoBuyToolPanel.chipsWidth(arrayList, font2, font3, false);
        }
        while (!arrayList.isEmpty() && f20 - f22 < f12 + f21) {
            arrayList.removeLast();
            f22 = AutoBuyToolPanel.chipsWidth(arrayList, font2, font3, false);
        }
        float f23 = f20 - f22;
        float f24 = 15.0f;
        for (int i = 0; i < arrayList.size(); ++i) {
            object = (Chip)arrayList.get(i);
            float f25 = AutoBuyToolPanel.chipWidth((Chip)object, font2, font3, bl3);
            f11 = f2 + (26.0f - f24) / 2.0f;
            MojangApi l11lIlIIll1III14 = new MojangApi(f23, f11, f25, f24);
            float f26 = this.hot("chip:" + i, l11lIlIIll1III14.contains(n, n2));
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f23, f11, f25, f24, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(f24 / 2.0f), zenithStyle.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(1.0f + f26 * 0.8f).I1lllIIlIlll(f4));
            float f27 = f24 - 4.0f;
            f10 = f23 + 2.0f;
            f9 = f11 + 2.0f;
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f10, f9, f27, f27, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(f27 / 2.0f), ((Chip)object).color().CosmeticsCatalog(0.16f + f26 * 0.08f).I1lllIIlIlll(f4));
            ((Chip)object).glyph().draw(ilIlll1llI1I11l11l111I1l1, f10 + (f27 - 6.0f) / 2.0f, f9 + (f27 - 6.0f) / 2.0f, ((Chip)object).color().I1lllIIlIlll(f4));
            f8 = f10 + f27 + 3.0f;
            if (bl3) {
                ilIlll1llI1I11l11l111I1l1.drawText(font2, ((Chip)object).label(), f8, f11 + (f24 - font2.height()) / 2.0f, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().IllI1l1l1(zenithStyle.getTextSecondary().lI11lIl11Il11111llll(), f26).I1lllIIlIlll(f4));
                f8 += font2.width(((Chip)object).label()) + 3.0f;
            }
            ilIlll1llI1I11l11l111I1l1.drawText(font3, ((Chip)object).value(), f8, f11 + (f24 - font3.height()) / 2.0f, ((Chip)object).color().I1lllIIlIlll(f4));
            f23 += f25 + 3.0f;
        }
        Font font4 = Fonts.NEW_MEDIUM.getFont(5.2f);
        object = Fonts.NEW_REGULAR.getFont(4.4f);
        String string3 = AutoBuyToolPanel.module().getStatus();
        if (string3 == null || string3.isBlank()) {
            string3 = AutoBuyToolPanel.t("gui.tools.autobuy.status.unknown");
        }
        f11 = (arrayList.isEmpty() ? f20 : f20 - f22) - 6.0f;
        float f28 = f11 - f12;
        ArrayList<Chip> arrayList2 = new ArrayList<Chip>();
        if (bl) {
            int n3 = AutoBuyToolPanel.module().IlllIII1l1II11II1ll1I1IIlI1I();
            if (n3 >= 0) {
                arrayList2.add(new Chip(MenuGlyph.SERVER, "", AutoBuyToolPanel.t("gui.tools.autobuy.meta.anarchy").replace("{n}", String.valueOf(n3)), zenithStyle.getTextSecondary().lI11lIl11Il11111llll()));
            }
            arrayList2.add(new Chip(MenuGlyph.REFRESH, "", AutoBuyToolPanel.t("gui.tools.autobuy.meta.refreshes").replace("{n}", String.valueOf(Math.max(0, AutoBuyToolPanel.module().IIIIl1l1lI1IlI1l1III1Il()))), zenithStyle.getTextSecondary().lI11lIl11Il11111llll()));
            arrayList2.add(new Chip(MenuGlyph.GRID, "", AutoBuyToolPanel.t("gui.tools.autobuy.meta.lots").replace("{n}", AutoBuyToolPanel.compactCount(AutoBuyToolPanel.module().I1111lI1l1lI11lIllIl1l1I11I())), zenithStyle.getTextSecondary().lI11lIl11Il11111llll()));
        }
        float f29 = AutoBuyToolPanel.metaWidth(arrayList2, (Font)object);
        while (!arrayList2.isEmpty() && f29 > f28) {
            arrayList2.removeLast();
            f29 = AutoBuyToolPanel.metaWidth(arrayList2, (Font)object);
        }
        f10 = arrayList2.isEmpty() ? font4.height() : font4.height() + 2.5f + ((Font)object).height();
        f9 = f18 - f10 / 2.0f;
        ilIlll1llI1I11l11l111I1l1.drawText(font4, font4.clip(string3, f28), f12, f9, zenithStyle.getTextSecondary().lI11lIl11Il11111llll().IllI1l1l1(zenithStyle.getTextEnable().lI11lIl11Il11111llll(), bl || bl2 ? 1.0f : 0.0f).I1lllIIlIlll(f4));
        if (!arrayList2.isEmpty()) {
            f8 = f12;
            f7 = f9 + font4.height() + 2.5f;
            f6 = 0.8f;
            f5 = 6.0f * f6;
            for (Chip chip : arrayList2) {
                AutoBuyToolPanel.bigGlyph(ilIlll1llI1I11l11l111I1l1, chip.glyph(), f8 + f5 / 2.0f, f7 + ((Font)object).height() / 2.0f, f6, i1111IIl1ll1l111lIIl111lIl.IllI1l1l1(zenithStyle.getTextTertiary().lI11lIl11Il11111llll(), 0.35f).I1lllIIlIlll(f4));
                ilIlll1llI1I11l11l111I1l1.drawText((Font)object, chip.value(), f8 += f5 + 2.0f, f7, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().IllI1l1l1(zenithStyle.getTextSecondary().lI11lIl11Il11111llll(), 0.4f).I1lllIIlIlll(f4));
                f8 += ((Font)object).width(chip.value()) + 6.0f;
            }
        }
        if (bl || bl2) {
            f8 = f2 + 26.0f - 1.6f;
            f7 = f + CARD_ROUND;
            f6 = f3 - CARD_ROUND * 2.0f;
            f5 = (float)(System.currentTimeMillis() % 2200L) / 2200.0f;
            float f30 = f6 * 0.22f;
            float f31 = f7 - f30 + (f6 + f30) * f5;
            float f32 = Math.max(f7, f31);
            float f33 = Math.min(f7 + f6, f31 + f30);
            if (f33 - f32 > 1.0f) {
                ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f32, f8, f33 - f32, 1.0f, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(0.5f), i1111IIl1ll1l111lIIl111lIl.CosmeticsCatalog(0.55f).I1lllIIlIlll(f4));
            }
        }
    }

    private static boolean matches(lI11l1lIlIlI1l lI11l1lIlIlI1l2, String string) {
        String string2;
        String string3 = string2 = lI11l1lIlIlI1l2.name() == null ? "" : lI11l1lIlIlI1l2.name().toLowerCase(Locale.ROOT);
        if (string2.contains(string)) {
            return true;
        }
        String string4 = lI11l1lIlIlI1l2.search() == null ? "" : lI11l1lIlIlI1l2.search().toLowerCase(Locale.ROOT);
        return string4.contains(string);
    }

    private MojangApi settingsSection(Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, String string, String string2, MenuGlyph menuGlyph, TextBox ill11II1Il1IIlI1Il, String string3, MenuGlyph menuGlyph2, Runnable runnable, float f, float f2, float f3, float f4, float f5, ZenithStyle zenithStyle) {
        AutoBuyToolPanel.glyphCaption(ilIlll1llI1I11l11l111I1l1, zenithStyle, menuGlyph, string2, f + 1.0f, f2, f5);
        float f6 = f2 + 9.0f;
        Font font = Fonts.NEW_MEDIUM.getFont(5.2f);
        float f7 = font.width(string3) + 6.0f + 4.0f + 14.0f;
        MojangApi l11lIlIIll1III12 = new MojangApi(f, f6, f3 - f7 - 4.0f, 18.0f);
        if (ill11II1Il1IIlI1Il == this.sellerInput()) {
            this.sellerField = l11lIlIIll1III12;
        } else {
            this.profileField = l11lIlIIll1III12;
        }
        this.field(ilIlll1llI1I11l11l111I1l1, n, n2, string, l11lIlIIll1III12, ill11II1Il1IIlI1Il, menuGlyph, f5, zenithStyle);
        MojangApi l11lIlIIll1III13 = new MojangApi(f + f3 - f7, f6, f7, 18.0f);
        this.button(ilIlll1llI1I11l11l111I1l1, zenithStyle, string + ":action", l11lIlIIll1III13, menuGlyph2, string3, 1, !ill11II1Il1IIlI1Il.getText().isBlank(), n, n2, f5);
        this.hits.add(new Hit(l11lIlIIll1III13, null, ll1111Il1l1l1lII1112 -> {
            if (ll1111Il1l1l1lII1112 != ll1111Il1l1l1lII111.vZ) {
                return;
            }
            this.pressButton(string + ":action", n, n2);
            runnable.run();
        }));
        float f8 = f6 + 18.0f + 3.0f;
        float f9 = f2 + f4 - f8;
        AutoBuyToolPanel.card(ilIlll1llI1I11l11l111I1l1, zenithStyle, f, f8, f3, f9, 0.0f, f5);
        return new MojangApi(f, f8, f3, f9);
    }

    private static float easeOut(float f) {
        float f2 = 1.0f - f;
        return 1.0f - f2 * f2 * f2;
    }

    private static void drawRowPlate(Animation ilIlll1llI1I11l11l111I1l1, ZenithStyle zenithStyle, MojangApi l11lIlIIll1III12, float f, float f2, float f3) {
        float f4 = Math.max(f * 0.8f, f2);
        if (f4 <= 0.01f) {
            return;
        }
        Color i1111IIl1ll1l111lIIl111lIl = zenithStyle.getPrimaryColor().lI11lIl11Il11111llll();
        org.zenith.utility.render.display.base.II1Il11l111II11IIl iI1Il11l111II11IIl = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(CARD_ROUND * 0.8f);
        Color i1111IIl1ll1l111lIIl111lIl2 = zenithStyle.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(f4).IllI1l1l1(i1111IIl1ll1l111lIIl111lIl.CosmeticsCatalog(0.2f), f2 * 0.8f);
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(l11lIlIIll1III12.WeatherRenderer(), l11lIlIIll1III12.WeatherPresets() + 1.0f, l11lIlIIll1III12.width(), l11lIlIIll1III12.height() - 2.0f, iI1Il11l111II11IIl, i1111IIl1ll1l111lIIl111lIl2.I1lllIIlIlll(f3));
        if (f2 > 0.01f) {
            float f5 = l11lIlIIll1III12.height() - 8.0f;
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(l11lIlIIll1III12.WeatherRenderer() + 1.5f, l11lIlIIll1III12.WeatherPresets() + 4.0f, 1.5f, f5, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(0.75f), i1111IIl1ll1l111lIIl111lIl.CosmeticsCatalog(f2).I1lllIIlIlll(f3));
        }
    }

    @Override
    public boolean keyPressed(int n, int n2, int n3) {
        if (this.priceEditing) {
            return this.priceKey(n, n3);
        }
        if (this.sellerInput().isSelected()) {
            return this.settingsKey(this.sellerInput(), n, n2, n3, this::addSeller);
        }
        if (this.profileInput().isSelected()) {
            return this.settingsKey(this.profileInput(), n, n2, n3, this::saveProfile);
        }
        TextBox ill11II1Il1IIlI1Il = this.searchInput();
        if (ill11II1Il1IIlI1Il.isSelected()) {
            if (n == 256) {
                ill11II1Il1IIlI1Il.setText("");
                ill11II1Il1IIlI1Il.llIl1l1lII1IllIIlI1(0);
                ill11II1Il1IIlI1Il.I1lIl1II11ll111l1lI1Il(false);
                return true;
            }
            if (ill11II1Il1IIlI1Il.keyPressed(n, n2, n3)) {
                return true;
            }
        }
        if ((n3 & 2) != 0 && n == 70) {
            ill11II1Il1IIlI1Il.I1lIl1II11ll111l1lI1Il(true);
            return true;
        }
        lI11l1lIlIlI1l lI11l1lIlIlI1l2 = this.selected();
        if (lI11l1lIlIlI1l2 != null && n == 32) {
            this.toggleItem(lI11l1lIlIlI1l2);
            return true;
        }
        if (!this.historyView && !this.settingsView && lI11l1lIlIlI1l2 != null && this.handleArrows(lI11l1lIlIlI1l2, n)) {
            return true;
        }
        return super.keyPressed(n, n2, n3);
    }

    private static int __aetherealVaultGate() {
        return 23070;
    }

    private /* synthetic */ void lambda$renderSidebar$4(I1Il1lIll i1Il1lIll, ll1111Il1l1l1lII111 ll1111Il1l1l1lII1112) {
        if (ll1111Il1l1l1lII1112 != ll1111Il1l1l1lII111.vZ || this.groupTotal[i1Il1lIll.ordinal()] == 0) {
            return;
        }
        boolean bl = this.groupOn[i1Il1lIll.ordinal()] < this.groupTotal[i1Il1lIll.ordinal()];
        AutoBuyToolPanel.config().II1Il11l111II11IIl(i1Il1lIll, bl);
        this.refreshCounts();
        II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(!bl);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void renderGrid(Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, float f, float f2, float f3, float f4, float f5, ZenithStyle zenithStyle) {
        float f6;
        float f7;
        float f8;
        int n3;
        float f9;
        float f10;
        float f11;
        ItemStack itemStack;
        Color i1111IIl1ll1l111lIIl111lIl = zenithStyle.getPrimaryColor().lI11lIl11Il11111llll();
        Font font = Fonts.NEW_MEDIUM.getFont(5.6f);
        Font font2 = Fonts.NEW_MEDIUM.getFont(4.4f);
        boolean bl = this.searching();
        String string = bl ? AutoBuyToolPanel.t("gui.tools.autobuy.search.results").replace("{count}", String.valueOf(this.shown.size())) : this.group.l1111IlIlIII1ll1I();
        float f12 = 14.0f;
        float f13 = f2 + (15.0f - f12) / 2.0f;
        AutoBuyToolPanel.tile(ilIlll1llI1I11l11l111I1l1, zenithStyle, f, f13, f12, i1111IIl1ll1l111lIIl111lIl, 0.4f, f5);
        ItemStack itemStack2 = itemStack = bl ? null : this.groupIcons[this.group.ordinal()];
        if (itemStack == null) {
            (bl ? MenuGlyph.SEARCH : MenuGlyph.GRID).draw(ilIlll1llI1I11l11l111I1l1, f + (f12 - 6.0f) / 2.0f, f13 + (f12 - 6.0f) / 2.0f, i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll(f5));
        } else {
            f11 = f12 - 3.0f;
            f10 = AutoBuyToolPanel.backOut(this.since("grid", 320L));
            f9 = f11 * f10;
            lI11l1I1l11.begin();
            try {
                this.drawItem(ilIlll1llI1I11l11l111I1l1, itemStack, f + (f12 - f9) / 2.0f, f13 + (f12 - f9) / 2.0f, f9, f5);
            }
            finally {
                lI11l1I1l11.end();
            }
        }
        f11 = f + f12 + 5.0f;
        f10 = f3 - (f11 - f) - 34.0f;
        f9 = Math.min(f10, font.width(string));
        ilIlll1llI1I11l11l111I1l1.drawText(font, font.clip(string, f10), f11, f2 + (15.0f - font.height()) / 2.0f, zenithStyle.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(f5));
        if (!bl) {
            int n4 = this.groupOn[this.group.ordinal()];
            int n5 = this.groupTotal[this.group.ordinal()];
            float f14 = font2.height() + 3.6f;
            AutoBuyToolPanel.pill(ilIlll1llI1I11l11l111I1l1, font2, f11 + f9 + 5.0f, f2 + (15.0f - f14) / 2.0f, n4 + " / " + n5, n4 > 0 ? i1111IIl1ll1l111lIIl111lIl : zenithStyle.getTextTertiary().lI11lIl11Il11111llll(), f5);
        }
        float f15 = f2 + 15.0f + 3.0f;
        float f16 = f4 - 15.0f - 3.0f - 12.0f;
        MojangApi l11lIlIIll1III12 = new MojangApi(f, f15, f3, f16);
        AutoBuyToolPanel.card(ilIlll1llI1I11l11l111I1l1, zenithStyle, f, f15, f3, f16, 0.0f, f5);
        Font font3 = Fonts.NEW_REGULAR.getFont(4.4f);
        String string2 = AutoBuyToolPanel.t("gui.tools.autobuy.hint");
        String string3 = font3.clip(string2, f3 - 4.0f);
        ilIlll1llI1I11l11l111I1l1.drawText(font3, string3, f + (f3 - font3.width(string3)) / 2.0f, f15 + f16 + (12.0f - font3.height()) / 2.0f + 0.5f, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f5 * 0.85f));
        if (this.shown.isEmpty()) {
            this.emptyState(ilIlll1llI1I11l11l111I1l1, zenithStyle, f, f15 + 8.0f, f3, f16 - 8.0f, bl ? MenuGlyph.SEARCH : MenuGlyph.GRID, AutoBuyToolPanel.t(bl ? "gui.tools.autobuy.search.none" : "gui.tools.autobuy.group.empty"), bl ? AutoBuyToolPanel.t("gui.tools.autobuy.search.noneHint") : "", f5, false);
            return;
        }
        float f17 = 4.0f;
        int n6 = Math.clamp((long)((int)((f3 - f17 * 2.0f + 4.0f) / 66.0f)), 2, 6);
        float f18 = (f3 - f17 * 2.0f - (float)(n6 - 1) * 4.0f) / (float)n6;
        int n7 = (this.shown.size() + n6 - 1) / n6;
        float f19 = f17 * 2.0f + (float)n7 * 52.0f + (float)Math.max(0, n7 - 1) * 4.0f;
        float f20 = this.gridScroll.update(f19, f16);
        this.areas.add(new ScrollArea(l11lIlIIll1III12, this.gridScroll, 56.0f));
        MsdfRenderer.flushBatch();
        ilIlll1llI1I11l11l111I1l1.enableScissor(f, f15 + 1.0f, f + f3, f15 + f16 - 1.0f);
        this.afterIcons.clear();
        int n8 = this.shown.size();
        MojangApi[] l11lIlIIll1III1Array = new MojangApi[n8];
        float[] fArray = new float[n8];
        float[] fArray2 = new float[n8];
        float[] fArray3 = new float[n8];
        for (n3 = 0; n3 < n8; ++n3) {
            MojangApi l11lIlIIll1III13;
            lI11l1lIlIlI1l object2 = this.shown.get(n3);
            float f14 = f + f17 + (float)(n3 % n6) * (f18 + 4.0f);
            f8 = f15 + f17 + (float)(n3 / n6) * 56.0f - f20;
            if (f8 + 52.0f < f15 || f8 > f15 + f16) continue;
            f7 = this.delayed("grid", (long)Math.min(n3, 30) * 12L, 300L);
            fArray[n3] = AutoBuyToolPanel.backOut(f7);
            l11lIlIIll1III1Array[n3] = l11lIlIIll1III13 = new MojangApi(f14, f8, f18, 52.0f);
            boolean bl2 = l11lIlIIll1III13.contains(n, n2) && l11lIlIIll1III12.contains(n, n2);
            fArray2[n3] = f6 = this.hot("card:" + object2.RotationManager(), bl2);
            fArray3[n3] = this.drawCard(ilIlll1llI1I11l11l111I1l1, object2, l11lIlIIll1III13, l11lIlIIll1III12, f6, f5 * AutoBuyToolPanel.easeOut(f7), zenithStyle);
            if (!bl2) continue;
            this.hoverItem = object2;
        }
        lI11l1I1l11.begin();
        try {
            for (n3 = 0; n3 < n8; ++n3) {
                lI11l1lIlIlI1l lI11l1lIlIlI1l2;
                MojangApi l11lIlIIll1III14 = l11lIlIIll1III1Array[n3];
                if (l11lIlIIll1III14 == null || (f7 = 24.0f * fArray[n3] * (1.0f + 0.1f * fArray2[n3]) * (1.0f + (float)Math.sin((double)(f8 = this.since("toggle:" + (lI11l1lIlIlI1l2 = this.shown.get(n3)).RotationManager(), 360L)) * Math.PI) * 0.14f)) < 1.0f) continue;
                float f21 = this.pressed("card:" + lI11l1lIlIlI1l2.RotationManager()) * 1.2f;
                float f22 = l11lIlIIll1III14.WeatherRenderer() + 4.0f + f21;
                f6 = l11lIlIIll1III14.WeatherPresets() + 4.0f + f21 - fArray2[n3] * 0.8f;
                this.drawItem(ilIlll1llI1I11l11l111I1l1, lI11l1lIlIlI1l2.icon(), f22 + (28.0f - f7) / 2.0f, f6 + (28.0f - f7) / 2.0f - fArray2[n3] * 0.8f, f7, fArray3[n3]);
            }
        }
        finally {
            lI11l1I1l11.end();
        }
        for (Runnable runnable : this.afterIcons) {
            runnable.run();
        }
        this.afterIcons.clear();
        MsdfRenderer.flushBatch();
        ilIlll1llI1I11l11l111I1l1.disableScissor();
        AutoBuyToolPanel.scrollbar(ilIlll1llI1I11l11l111I1l1, f + f3 - 2.5f, f15 + 3.0f, f16 - 6.0f, f19, f16, f20, f5, zenithStyle);
    }

    private void emptyState(Animation ilIlll1llI1I11l11l111I1l1, ZenithStyle zenithStyle, float f, float f2, float f3, float f4, MenuGlyph menuGlyph, String string, String string2, float f5, boolean bl) {
        if (bl) {
            AutoBuyToolPanel.card(ilIlll1llI1I11l11l111I1l1, zenithStyle, f, f2, f3, f4, 0.0f, f5);
        }
        float f6 = (float)Math.sin((double)System.currentTimeMillis() / 700.0) * 1.2f;
        float f7 = 36.0f;
        float f8 = f + f3 / 2.0f;
        float f9 = f2 + 10.0f + f7 / 2.0f;
        Color i1111IIl1ll1l111lIIl111lIl = zenithStyle.getPrimaryColor().lI11lIl11Il11111llll();
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f8 - f7 / 2.0f, f9 - f7 / 2.0f, f7, f7, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(f7 / 2.0f), i1111IIl1ll1l111lIIl111lIl.CosmeticsCatalog(0.05f).I1lllIIlIlll(f5));
        float f10 = f7 - 10.0f;
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f8 - f10 / 2.0f, f9 - f10 / 2.0f, f10, f10, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(f10 / 2.0f), i1111IIl1ll1l111lIIl111lIl.CosmeticsCatalog(0.06f).I1lllIIlIlll(f5));
        AutoBuyToolPanel.bigGlyph(ilIlll1llI1I11l11l111I1l1, menuGlyph, f8, f9 + f6, 3.2f, i1111IIl1ll1l111lIIl111lIl.CosmeticsCatalog(0.45f).I1lllIIlIlll(f5));
        Font font = Fonts.NEW_MEDIUM.getFont(5.6f);
        Font font2 = Fonts.NEW_REGULAR.getFont(4.8f);
        float f11 = f2 + 10.0f + f7 + 7.0f;
        String string3 = font.clip(string, f3 - 12.0f);
        ilIlll1llI1I11l11l111I1l1.drawText(font, string3, f + (f3 - font.width(string3)) / 2.0f, f11, zenithStyle.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(f5));
        f11 += font.height() + 3.0f;
        for (String string4 : AutoBuyToolPanel.wrapText(string2, font2, f3 - 16.0f, 3)) {
            ilIlll1llI1I11l11l111I1l1.drawText(font2, string4, f + (f3 - font2.width(string4)) / 2.0f, f11, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f5));
            f11 += font2.height() + 2.0f;
        }
    }

    private float renderLimit(Animation ilIlll1llI1I11l11l111I1l1, lI11l1lIlIlI1l lI11l1lIlIlI1l2, boolean bl, float f, float f2, float f3, float f4, ZenithStyle zenithStyle) {
        Font font = Fonts.NEW_REGULAR.getFont(4.8f);
        Font font2 = Fonts.NEW_MEDIUM.getFont(5.0f);
        float f5 = 10.0f;
        float f6 = f2 + (font2.height() - 6.0f) / 2.0f;
        if (!bl) {
            MenuGlyph.MINUS.draw(ilIlll1llI1I11l11l111I1l1, f + 1.0f, f6, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
            String string = AutoBuyToolPanel.t("gui.tools.autobuy.limit.disabled");
            ilIlll1llI1I11l11l111I1l1.drawText(font, font.clip(string, f3 - f5 - 1.0f), f + 1.0f + f5, f2 + (font2.height() - font.height()) / 2.0f, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
            return f2 + font2.height();
        }
        long tracers = AutoBuyToolPanel.module().II1Il11l111II11IIl(lI11l1lIlIlI1l2);
        if (tracers < 0L) {
            Color i1111IIl1ll1l111lIIl111lIl = DANGER.IllI1l1l1(zenithStyle.getTextTertiary().lI11lIl11Il11111llll(), 0.3f);
            MenuGlyph.WARNING.draw(ilIlll1llI1I11l11l111I1l1, f + 1.0f, f2 + (font.height() - 6.0f) / 2.0f, i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll(f4));
            float f7 = f2;
            for (String string : AutoBuyToolPanel.wrapText(AutoBuyToolPanel.t("gui.tools.autobuy.limit.none"), font, f3 - f5 - 2.0f, 3)) {
                ilIlll1llI1I11l11l111I1l1.drawText(font, string, f + 1.0f + f5, f7, i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll(f4));
                f7 += font.height() + 2.0f;
            }
            return f7 - 2.0f;
        }
        MenuGlyph.CHECK.draw(ilIlll1llI1I11l11l111I1l1, f + 1.0f, f6, zenithStyle.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
        f += f5;
        f3 -= f5;
        String string = AutoBuyToolPanel.t("gui.tools.autobuy.limit") + " ";
        String string2 = AutoBuyToolPanel.full(tracers);
        String string3 = " " + AutoBuyToolPanel.t("gui.tools.autobuy.limit.unit");
        Color i1111IIl1ll1l111lIIl111lIl = zenithStyle.getPrimaryColor().lI11lIl11Il11111llll().IllI1l1l1(Color.Sa, 0.15f);
        float f8 = font.width(string) + font2.width(string2) + font.width(string3);
        float f9 = f2 + (font2.height() - font.height()) / 2.0f;
        if (f8 <= f3 - 2.0f) {
            float f10 = f + 1.0f;
            ilIlll1llI1I11l11l111I1l1.drawText(font, string, f10, f9, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
            ilIlll1llI1I11l11l111I1l1.drawText(font2, string2, f10 += font.width(string), f2, i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll(f4));
            ilIlll1llI1I11l11l111I1l1.drawText(font, string3, f10 += font2.width(string2), f9, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
            return f2 + font2.height();
        }
        ilIlll1llI1I11l11l111I1l1.drawText(font, font.clip(string.trim(), f3), f + 1.0f, f2, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
        float f11 = f2 + font.height() + 2.0f;
        ilIlll1llI1I11l11l111I1l1.drawText(font2, font2.clip(string2 + string3, f3 - 2.0f), f + 1.0f, f11, i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll(f4));
        return f11 + font2.height();
    }

    static String discountText(Il1ll111lIIlI1ll11lIIl.II1Il11l111II11IIl iI1Il11l111II11IIl) {
        int n = AutoBuyToolPanel.discountPercent(iI1Il11l111II11IIl);
        if (n == Integer.MIN_VALUE) {
            return AutoBuyToolPanel.translate("gui.tools.autobuy.history.ownPrice");
        }
        if (n >= 0) {
            return AutoBuyToolPanel.translate("gui.tools.autobuy.history.discount").replace("{percent}", String.valueOf(n));
        }
        return AutoBuyToolPanel.translate("gui.tools.autobuy.history.over").replace("{percent}", String.valueOf(-n));
    }

    private static void emptyLine(Animation ilIlll1llI1I11l11l111I1l1, MojangApi l11lIlIIll1III12, String string, float f, ZenithStyle zenithStyle) {
        Font font = Fonts.NEW_REGULAR.getFont(4.8f);
        String string2 = font.clip(string, l11lIlIIll1III12.width() - 8.0f);
        ilIlll1llI1I11l11l111I1l1.drawText(font, string2, l11lIlIIll1III12.WeatherRenderer() + (l11lIlIIll1III12.width() - font.width(string2)) / 2.0f, l11lIlIIll1III12.WeatherPresets() + (l11lIlIIll1III12.height() - font.height()) / 2.0f, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f));
    }

    private boolean priceKey() {
        return false;
    }

    static String translate(String string) {
        return II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate(string);
    }

    private String tooltipLine(lI11l1lIlIlI1l lI11l1lIlIlI1l2) {
        StringBuilder stringBuilder = new StringBuilder(lI11l1lIlIlI1l2.Il1lllIII1l111lIIll().l1111IlIlIII1ll1I());
        if (!AutoBuyToolPanel.config().lIIl11l111lIIl1ll(lI11l1lIlIlI1l2)) {
            stringBuilder.append(" \u00b7 ").append(AutoBuyToolPanel.t("gui.tools.autobuy.limit.disabled"));
            return stringBuilder.toString();
        }
        long tracers = AutoBuyToolPanel.module().II1Il11l111II11IIl(lI11l1lIlIlI1l2);
        if (tracers < 0L) {
            stringBuilder.append(" \u00b7 ").append(AutoBuyToolPanel.t("gui.tools.autobuy.card.noMarket"));
        } else {
            stringBuilder.append(" \u00b7 ").append(AutoBuyToolPanel.t("gui.tools.autobuy.limit")).append(' ').append(AutoBuyToolPanel.compact(tracers));
        }
        l11llI1Ill1IllIIlI1lllIIlIII.II1Il11l111II11IIl iI1Il11l111II11IIl = AutoBuyToolPanel.prices().I1llIIl1l11lIIl1IlIIl1(lI11l1lIlIlI1l2.RotationManager());
        if (iI1Il11l111II11IIl != null && System.currentTimeMillis() - iI1Il11l111II11IIl.Il1II11lI11I11IIllI1llI() > 21600000L) {
            stringBuilder.append(" \u00b7 ").append(AutoBuyToolPanel.t("gui.tools.autobuy.card.stale"));
        }
        if (!AutoBuyToolPanel.config().l1lll11l1l((lI11l1lIlIlI1l)lI11l1lIlIlI1l2).l1I1II1Il111llll1IlI1I1) {
            stringBuilder.append(" \u00b7 ").append(AutoBuyToolPanel.t("gui.tools.autobuy.card.parseOff"));
        }
        return stringBuilder.toString();
    }

    private static boolean hit(MojangApi l11lIlIIll1III12, double range, double d2) {
        return l11lIlIIll1III12 != null && l11lIlIIll1III12.contains(range, d2);
    }

    private static /* synthetic */ void lambda$drawCard$8(Animation ilIlll1llI1I11l11l111I1l1, float f, float f2, Color i1111IIl1ll1l111lIIl111lIl, ZenithStyle zenithStyle, float f3) {
        AutoBuyToolPanel.cornerBadge(ilIlll1llI1I11l11l111I1l1, MenuGlyph.EYE_OFF, f + 28.0f - 8.0f, f2 + 28.0f - 8.0f, i1111IIl1ll1l111lIIl111lIl, zenithStyle, f3);
    }

    private static String compactCount(long tracers) {
        return AutoSborToolPanel.formatPrice(Math.max(0L, tracers));
    }

    private boolean handleArrows(lI11l1lIlIlI1l lI11l1lIlIlI1l2, int n) {
        int n2;
        int n3 = this.shown.indexOf(lI11l1lIlIlI1l2);
        if (n3 < 0) {
            return false;
        }
        float f = 4.0f;
        int n4 = Math.clamp((long)((int)((this.centerWidth() - f * 2.0f + 4.0f) / 66.0f)), 2, 6);
        switch (n) {
            case 263: {
                int n5 = n3 - 1;
                break;
            }
            case 262: {
                int n5 = n3 + 1;
                break;
            }
            case 265: {
                int n5 = n3 - n4;
                break;
            }
            case 264: {
                int n5 = n3 + n4;
                break;
            }
            default: {
                int n5 = n2 = Integer.MIN_VALUE;
            }
        }
        if (n2 == Integer.MIN_VALUE) {
            return false;
        }
        if (n2 >= 0 && n2 < this.shown.size()) {
            this.select(this.shown.get(n2));
        }
        return true;
    }

    private static float hit(Chip chip, Font font, Font font2, boolean bl) {
        return 0.0f;
    }

    @Override
    public boolean onMouseClicked(double range, double d2, ll1111Il1l1l1lII111 ll1111Il1l1l1lII1112) {
        if (this.priceEditing && !AutoBuyToolPanel.hit(this.priceField, range, d2)) {
            this.commitPrice();
        }
        this.sellerInput().I1lIl1II11ll111l1lI1Il(AutoBuyToolPanel.hit(this.sellerField, range, d2));
        this.profileInput().I1lIl1II11ll111l1lI1Il(AutoBuyToolPanel.hit(this.profileField, range, d2));
        if (this.sellerInput().isSelected() || this.profileInput().isSelected()) {
            this.searchInput().I1lIl1II11ll111l1lI1Il(false);
            II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
            return true;
        }
        if (AutoBuyToolPanel.hit(this.searchField, range, d2)) {
            this.searchInput().I1lIl1II11ll111l1lI1Il(true);
            II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
            return true;
        }
        this.searchInput().I1lIl1II11ll111l1lI1Il(false);
        if (!AutoBuyToolPanel.hit(this.mainHeaderBounds(), range, d2)) {
            return false;
        }
        for (int i = this.hits.size() - 1; i >= 0; --i) {
            Hit hit = this.hits.get(i);
            if (!hit.bounds().contains(range, d2) || hit.clip() != null && !hit.clip().contains(range, d2)) continue;
            hit.action().accept(ll1111Il1l1l1lII1112);
            return true;
        }
        return true;
    }

    private void toggleItem(lI11l1lIlIlI1l lI11l1lIlIlI1l2) {
        boolean bl = !AutoBuyToolPanel.config().lIIl11l111lIIl1ll(lI11l1lIlIlI1l2);
        AutoBuyToolPanel.config().II1Il11l111II11IIl(lI11l1lIlIlI1l2, bl);
        this.mark("toggle:" + lI11l1lIlIlI1l2.RotationManager());
        this.mark("flash:" + lI11l1lIlIlI1l2.RotationManager());
        this.refreshCounts();
        II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(!bl);
    }

    private void refreshSettings() {
        this.sellers = AutoBuyToolPanel.config().IIll111111I1lIIIl1III11l();
        this.profiles = AutoBuyToolPanel.config().IIIIl1lI1l1Il1IIllI1I1lllII();
    }

    private float stepRow(Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, MojangApi l11lIlIIll1III12, String string, String string2, MenuGlyph menuGlyph, int n3, float f, float f2, float f3, float f4, ZenithStyle zenithStyle, IntConsumer intConsumer) {
        MojangApi l11lIlIIll1III13 = new MojangApi(f, f2, f3, 16.5f);
        float f5 = this.hot(string, l11lIlIIll1III13.contains(n, n2) && l11lIlIIll1III12.contains(n, n2));
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(l11lIlIIll1III13.WeatherRenderer(), l11lIlIIll1III13.WeatherPresets(), l11lIlIIll1III13.width(), l11lIlIIll1III13.height(), org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(CARD_ROUND * 0.8f), zenithStyle.getPanelLeftBackground().lI11lIl11Il11111llll().IllI1l1l1(zenithStyle.getDisableActiveBg().lI11lIl11Il11111llll(), f5 * 0.7f).I1lllIIlIlll(f4));
        menuGlyph.draw(ilIlll1llI1I11l11l111I1l1, f + 5.0f, f2 + 5.25f, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
        float f6 = 11.5f;
        MojangApi l11lIlIIll1III14 = new MojangApi(f + f3 - 3.0f - f6, f2 + 2.5f, f6, f6);
        Font font = Fonts.NEW_MEDIUM.getFont(5.0f);
        String string3 = n3 + "%";
        float f7 = font.width("100%");
        float f8 = l11lIlIIll1III14.WeatherRenderer() - 2.0f - f7;
        MojangApi l11lIlIIll1III15 = new MojangApi(f8 - 2.0f - f6, f2 + 2.5f, f6, f6);
        float f9 = f + 5.0f + 6.0f + 4.0f;
        ilIlll1llI1I11l11l111I1l1.drawText(font, font.clip(string2, l11lIlIIll1III15.WeatherRenderer() - 3.0f - f9), f9, f2 + (16.5f - font.height()) / 2.0f, zenithStyle.getTextSecondary().lI11lIl11Il11111llll().IllI1l1l1(zenithStyle.getTextEnable().lI11lIl11Il11111llll(), f5).I1lllIIlIlll(f4));
        ilIlll1llI1I11l11l111I1l1.drawText(font, string3, f8 + (f7 - font.width(string3)) / 2.0f, f2 + (16.5f - font.height()) / 2.0f, zenithStyle.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
        for (MojangApi l11lIlIIll1III16 : new MojangApi[]{l11lIlIIll1III15, l11lIlIIll1III14}) {
            boolean bl = l11lIlIIll1III16.contains(n, n2) && l11lIlIIll1III12.contains(n, n2);
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(l11lIlIIll1III16.WeatherRenderer(), l11lIlIIll1III16.WeatherPresets(), f6, f6, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(CARD_ROUND * 0.6f), zenithStyle.getPrimaryColor().lI11lIl11Il11111llll().CosmeticsCatalog(bl ? 0.28f : 0.12f).I1lllIIlIlll(f4));
            (l11lIlIIll1III16 == l11lIlIIll1III14 ? MenuGlyph.PLUS : MenuGlyph.MINUS).draw(ilIlll1llI1I11l11l111I1l1, l11lIlIIll1III16.WeatherRenderer() + (f6 - 6.0f) / 2.0f, l11lIlIIll1III16.WeatherPresets() + (f6 - 6.0f) / 2.0f, zenithStyle.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
            int n4 = l11lIlIIll1III16 == l11lIlIIll1III14 ? 5 : -5;
            this.hits.add(new Hit(l11lIlIIll1III16, l11lIlIIll1III12, ll1111Il1l1l1lII1112 -> {
                if (ll1111Il1l1l1lII1112 != ll1111Il1l1l1lII111.vZ) {
                    return;
                }
                intConsumer.accept(n4);
                II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
            }));
        }
        return f2 + 16.5f;
    }

    private void select(lI11l1lIlIlI1l lI11l1lIlIlI1l2) {
        if (lI11l1lIlIlI1l2 == null || lI11l1lIlIlI1l2.RotationManager().equals(this.selectedId)) {
            return;
        }
        this.commitPrice();
        this.selectedId = lI11l1lIlIlI1l2.RotationManager();
        this.inspectorScroll.reset();
        this.mark("select");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void renderHistory(Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, float f, float f2, float f3, float f4, float f5, ZenithStyle zenithStyle) {
        float f6;
        Font font = Fonts.NEW_MEDIUM.getFont(5.6f);
        boolean bl = this.clearArmedAt != 0L;
        String string = AutoBuyToolPanel.t(bl ? "gui.tools.autobuy.history.confirm" : "gui.tools.autobuy.history.clear");
        float f7 = Fonts.NEW_MEDIUM.getFont(5.2f).width(string) + 6.0f + 4.0f + 14.0f;
        MojangApi l11lIlIIll1III12 = new MojangApi(f + f3 - f7, f2, f7, 15.0f);
        String string2 = AutoBuyToolPanel.t("gui.tools.autobuy.history.title");
        float f8 = 14.0f;
        float f9 = f2 + (15.0f - f8) / 2.0f;
        Color i1111IIl1ll1l111lIIl111lIl = zenithStyle.getPrimaryColor().lI11lIl11Il11111llll();
        AutoBuyToolPanel.tile(ilIlll1llI1I11l11l111I1l1, zenithStyle, f, f9, f8, i1111IIl1ll1l111lIIl111lIl, 0.4f, f5);
        MenuGlyph.PLAYTIME.draw(ilIlll1llI1I11l11l111I1l1, f + (f8 - 6.0f) / 2.0f, f9 + (f8 - 6.0f) / 2.0f, i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll(f5));
        float f10 = f + f8 + 5.0f;
        ilIlll1llI1I11l11l111I1l1.drawText(font, font.clip(string2, l11lIlIIll1III12.WeatherRenderer() - 6.0f - f10), f10, f2 + (15.0f - font.height()) / 2.0f, zenithStyle.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(f5));
        boolean bl2 = this.purchases.isEmpty();
        this.button(ilIlll1llI1I11l11l111I1l1, zenithStyle, "clear", l11lIlIIll1III12, bl ? MenuGlyph.WARNING : MenuGlyph.CLOSE, string, 2, !bl2, n, n2, f5);
        if (!bl2) {
            this.hits.add(new Hit(l11lIlIIll1III12, null, ll1111Il1l1l1lII1112 -> {
                if (ll1111Il1l1l1lII1112 != ll1111Il1l1l1lII111.vZ) {
                    return;
                }
                this.pressButton("clear", n, n2);
                if (this.clearArmedAt == 0L) {
                    this.clearArmedAt = System.currentTimeMillis();
                    II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
                    return;
                }
                this.clearArmedAt = 0L;
                AutoBuyToolPanel.module().l1l11IIll1I111().clear();
                this.refreshHistory(true);
                this.mark("history");
                II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(true);
            }));
        }
        float f11 = f2 + 15.0f + 3.0f;
        AutoBuyToolPanel.card(ilIlll1llI1I11l11l111I1l1, zenithStyle, f, f11, f3, 20.0f, 0.0f, f5);
        long tracers = 0L;
        long l2 = 0L;
        for (Il1ll111lIIlI1ll11lIIl.II1Il11l111II11IIl object22 : this.purchases) {
            tracers += object22.Ill1I11IIIlI1111lIll();
            l2 += object22.II1I1l11Ill1lll11ll();
        }
        Font font2 = Fonts.NEW_REGULAR.getFont(4.6f);
        Font font3 = Fonts.NEW_MEDIUM.getFont(5.0f);
        String[][] stringArrayArray = new String[][]{{AutoBuyToolPanel.t("gui.tools.autobuy.history.count"), String.valueOf(this.purchases.size())}, {AutoBuyToolPanel.t("gui.tools.autobuy.history.spent"), AutoBuyToolPanel.compact(tracers)}, {AutoBuyToolPanel.t("gui.tools.autobuy.history.profit"), "+" + AutoBuyToolPanel.compact(l2)}};
        MenuGlyph[] menuGlyphArray = new MenuGlyph[]{MenuGlyph.CHECK, MenuGlyph.COINS, MenuGlyph.PULSE};
        float f12 = (f3 - 8.0f) / (float)stringArrayArray.length;
        boolean bl3 = true;
        for (String[] f15 : stringArrayArray) {
            if (!(9.0f + font2.width(f15[0]) + 3.0f + font3.width(f15[1]) > f12 - 4.0f)) continue;
            bl3 = false;
            break;
        }
        for (int f17 = 0; f17 < stringArrayArray.length; ++f17) {
            float f18 = f + 4.0f + (float)f17 * f12;
            float l11lIlIIll1III13 = bl3 ? font2.width(stringArrayArray[f17][0]) + 3.0f : 0.0f;
            float f13 = font3.width(stringArrayArray[f17][1]);
            float f14 = 9.0f + l11lIlIIll1III13 + f13;
            f6 = f18 + Math.max(0.0f, (f12 - f14) / 2.0f);
            Color i1111IIl1ll1l111lIIl111lIl2 = f17 == 2 ? OK : (f17 == 1 ? zenithStyle.getPrimaryColor().lI11lIl11Il11111llll().IllI1l1l1(Color.Sa, 0.25f) : zenithStyle.getTextEnable().lI11lIl11Il11111llll());
            menuGlyphArray[f17].draw(ilIlll1llI1I11l11l111I1l1, f6, f11 + 7.0f, i1111IIl1ll1l111lIIl111lIl2.IllI1l1l1(zenithStyle.getTextTertiary().lI11lIl11Il11111llll(), 0.3f).I1lllIIlIlll(f5));
            f6 += 9.0f;
            if (bl3) {
                ilIlll1llI1I11l11l111I1l1.drawText(font2, stringArrayArray[f17][0], f6, f11 + (20.0f - font2.height()) / 2.0f, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f5));
                f6 += l11lIlIIll1III13;
            }
            ilIlll1llI1I11l11l111I1l1.drawText(font3, font3.clip(stringArrayArray[f17][1], f12 - (f6 - f18)), f6, f11 + (20.0f - font3.height()) / 2.0f, i1111IIl1ll1l111lIIl111lIl2.I1lllIIlIlll(f5));
        }
        float f15 = f11 + 20.0f + 5.0f;
        float f16 = f2 + f4 - 12.0f - f15;
        MojangApi l11lIlIIll1III13 = new MojangApi(f, f15, f3, f16);
        Font font4 = Fonts.NEW_REGULAR.getFont(4.4f);
        String string3 = font4.clip(AutoBuyToolPanel.t("gui.tools.autobuy.history.hint"), f3 - 4.0f);
        ilIlll1llI1I11l11l111I1l1.drawText(font4, string3, f + (f3 - font4.width(string3)) / 2.0f, f15 + f16 + (12.0f - font4.height()) / 2.0f + 0.5f, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f5 * 0.85f));
        if (bl2) {
            this.emptyState(ilIlll1llI1I11l11l111I1l1, zenithStyle, f, f15, f3, Math.min(f16, 110.0f), MenuGlyph.PLAYTIME, AutoBuyToolPanel.t("gui.tools.autobuy.history.empty"), AutoBuyToolPanel.t("gui.tools.autobuy.history.emptyHint"), f5, true);
            return;
        }
        AutoBuyToolPanel.card(ilIlll1llI1I11l11l111I1l1, zenithStyle, f, f15, f3, f16, 0.0f, f5);
        f6 = 3.0f;
        float f17 = f6 * 2.0f + (float)this.purchases.size() * 23.0f;
        float f18 = this.historyScroll.update(f17, f16);
        this.areas.add(new ScrollArea(l11lIlIIll1III13, this.historyScroll, 46.0f));
        MsdfRenderer.flushBatch();
        ilIlll1llI1I11l11l111I1l1.enableScissor(f, f15 + 1.0f, f + f3, f15 + f16 - 1.0f);
        Font font5 = Fonts.NEW_MEDIUM.getFont(5.0f);
        Font font6 = Fonts.NEW_REGULAR.getFont(4.4f);
        Font font7 = Fonts.NEW_MEDIUM.getFont(5.0f);
        float f19 = 17.0f;
        int n3 = this.purchases.size();
        MojangApi[] l11lIlIIll1III1Array = new MojangApi[n3];
        float[] fArray = new float[n3];
        long l3 = System.currentTimeMillis();
        for (int i = 0; i < n3; ++i) {
            MojangApi l11lIlIIll1III14;
            Il1ll111lIIlI1ll11lIIl.II1Il11l111II11IIl iI1Il11l111II11IIl = this.purchases.get(i);
            float l11lIlIIll1III15 = f15 + f6 + (float)i * 23.0f - f18;
            if (l11lIlIIll1III15 + 23.0f < f15 || l11lIlIIll1III15 > f15 + f16) continue;
            float f20 = AutoBuyToolPanel.easeOut(this.delayed("history", (long)Math.min(i, 14) * 28L, 280L));
            float f21 = f5 * f20;
            l11lIlIIll1III1Array[i] = l11lIlIIll1III14 = new MojangApi(f + 3.0f, l11lIlIIll1III15 += (1.0f - f20) * 5.0f, f3 - 6.0f, 23.0f);
            fArray[i] = f21;
            lI11l1lIlIlI1l lI11l1lIlIlI1l2 = lll111ll1I1l11l1.lIllII11I1111llllIl11I(iI1Il11l111II11IIl.IIIIIIl1lI1I11lIl11l1IlI1ll11l());
            boolean bl4 = l11lIlIIll1III14.contains(n, n2) && l11lIlIIll1III13.contains(n, n2);
            float f22 = this.hot("hist:" + i, bl4);
            boolean bl5 = lI11l1lIlIlI1l2 != null && lI11l1lIlIlI1l2.RotationManager().equals(this.selectedId);
            AutoBuyToolPanel.drawRowPlate(ilIlll1llI1I11l11l111I1l1, zenithStyle, l11lIlIIll1III14, f22, bl5 ? 0.55f : 0.0f, f21);
            AutoBuyToolPanel.tile(ilIlll1llI1I11l11l111I1l1, zenithStyle, l11lIlIIll1III14.WeatherRenderer() + 3.0f, l11lIlIIll1III15 + 3.0f, f19, zenithStyle.getPrimaryColor().lI11lIl11Il11111llll(), 0.35f, f21);
            String string4 = AutoBuyToolPanel.compact(iI1Il11l111II11IIl.Ill1I11IIIlI1111lIll());
            float f23 = font7.width(string4);
            String string5 = AutoBuyToolPanel.discountText(iI1Il11l111II11IIl);
            float f24 = font6.width(string5);
            float f25 = l11lIlIIll1III14.WeatherRenderer() + l11lIlIIll1III14.width() - 5.0f;
            float f26 = l11lIlIIll1III14.WeatherRenderer() + 3.0f + f19 + 6.0f;
            float f27 = f25 - Math.max(f23, f24) - 6.0f - f26;
            String string6 = iI1Il11l111II11IIl.name() + (String)(iI1Il11l111II11IIl.count() > 1 ? " \u00d7" + iI1Il11l111II11IIl.count() : "");
            float f28 = font5.height() + 2.0f + font6.height();
            float f29 = l11lIlIIll1III15 + (23.0f - f28) / 2.0f;
            ilIlll1llI1I11l11l111I1l1.drawText(font5, font5.clip(string6, f27), f26, f29, zenithStyle.getTextSecondary().lI11lIl11Il11111llll().IllI1l1l1(zenithStyle.getTextEnable().lI11lIl11Il11111llll(), f22).I1lllIIlIlll(f21));
            float f30 = f29 + font5.height() + 2.0f;
            float f31 = 4.5f;
            AutoBuyToolPanel.bigGlyph(ilIlll1llI1I11l11l111I1l1, MenuGlyph.PLAYTIME, f26 + f31 / 2.0f, f30 + font6.height() / 2.0f, 0.75f, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f21 * 0.9f));
            ilIlll1llI1I11l11l111I1l1.drawText(font6, font6.clip(AutoBuyToolPanel.ago(l3, iI1Il11l111II11IIl.time()), f27 - f31 - 2.0f), f26 + f31 + 2.0f, f30, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f21));
            ilIlll1llI1I11l11l111I1l1.drawText(font7, string4, f25 - f23, f29, zenithStyle.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(f21));
            Color i1111IIl1ll1l111lIIl111lIl3 = AutoBuyToolPanel.discountPercent(iI1Il11l111II11IIl) > 0 ? OK : zenithStyle.getTextTertiary().lI11lIl11Il11111llll();
            ilIlll1llI1I11l11l111I1l1.drawText(font6, string5, f25 - f24, f29 + font5.height() + 2.0f, i1111IIl1ll1l111lIIl111lIl3.I1lllIIlIlll(f21));
            if (lI11l1lIlIlI1l2 == null) continue;
            this.hits.add(new Hit(l11lIlIIll1III14, l11lIlIIll1III13, ll1111Il1l1l1lII1112 -> {
                if (ll1111Il1l1l1lII1112 != ll1111Il1l1l1lII111.vZ) {
                    return;
                }
                this.select(lI11l1lIlIlI1l2);
                II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
            }));
        }
        lI11l1I1l11.begin();
        try {
            float f32 = f19 - 3.0f;
            for (int i = 0; i < n3; ++i) {
                MojangApi l11lIlIIll1III15 = l11lIlIIll1III1Array[i];
                if (l11lIlIIll1III15 == null) continue;
                this.drawItem(ilIlll1llI1I11l11l111I1l1, AutoBuyToolPanel.iconFor(this.purchases.get(i)), l11lIlIIll1III15.WeatherRenderer() + 3.0f + (f19 - f32) / 2.0f, l11lIlIIll1III15.WeatherPresets() + 3.0f + (f19 - f32) / 2.0f, f32, fArray[i]);
            }
        }
        finally {
            lI11l1I1l11.end();
        }
        MsdfRenderer.flushBatch();
        ilIlll1llI1I11l11l111I1l1.disableScissor();
        AutoBuyToolPanel.scrollbar(ilIlll1llI1I11l11l111I1l1, f + f3 - 2.5f, f15 + 3.0f, f16 - 6.0f, f17, f16, f18, f5, zenithStyle);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void renderInspector(Animation ilIlll1llI1I11l11l111I1l1, int n2, int n3, float f, float f2, float f3, float f4, float f5, ZenithStyle zenithStyle) {
        List<lI11l1lIlIlI1l.l1I1IlllIlI> list;
        lI11l1lIlIlI1l lI11l1lIlIlI1l2 = this.selected();
        if (lI11l1lIlIlI1l2 == null) {
            AutoBuyToolPanel.card(ilIlll1llI1I11l11l111I1l1, zenithStyle, f, f2, f3, f4, 0.0f, f5);
            this.emptyState(ilIlll1llI1I11l11l111I1l1, zenithStyle, f, f2 + 20.0f, f3, 96.0f, MenuGlyph.COINS, AutoBuyToolPanel.t("gui.tools.autobuy.none.title"), AutoBuyToolPanel.t("gui.tools.autobuy.none.hint"), f5, false);
            return;
        }
        AutoBuyToolPanel.card(ilIlll1llI1I11l11l111I1l1, zenithStyle, f, f2, f3, f4, 0.0f, f5);
        MojangApi l11lIlIIll1III12 = new MojangApi(f, f2, f3, f4);
        float f6 = this.inspectorScroll.update(this.inspectorContent, f4);
        this.areas.add(new ScrollArea(l11lIlIIll1III12, this.inspectorScroll, 22.0f));
        Color i1111IIl1ll1l111lIIl111lIl = zenithStyle.getPrimaryColor().lI11lIl11Il11111llll();
        ll1lI111IIIIIIIlIl11I11II ll1lI111IIIIIIIlIl11I11II2 = AutoBuyToolPanel.config();
        ll1lI111IIIIIIIlIl11I11II.l1I1IlllIlI l1I1IlllIlI2 = ll1lI111IIIIIIIlIl11I11II2.l1lll11l1l(lI11l1lIlIlI1l2);
        l11llI1Ill1IllIIlI1lllIIlIII.II1Il11l111II11IIl iI1Il11l111II11IIl = AutoBuyToolPanel.prices().I1llIIl1l11lIIl1IlIIl1(lI11l1lIlIlI1l2.RotationManager());
        boolean bl = ll1lI111IIIIIIIlIl11I11II2.lIIl11l111lIIl1ll(lI11l1lIlIlI1l2);
        float f7 = f + 7.0f;
        float f8 = f3 - 14.0f;
        float f9 = f2 + 7.0f - f6;
        float f10 = AutoBuyToolPanel.easeOut(this.since("select", 300L));
        float f11 = f5 * (0.25f + 0.75f * f10);
        float f12 = (1.0f - f10) * 6.0f;
        MsdfRenderer.flushBatch();
        ilIlll1llI1I11l11l111I1l1.enableScissor(f, f2 + 1.0f, f + f3, f2 + f4 - 1.0f);
        float f13 = 30.0f;
        AutoBuyToolPanel.tile(ilIlll1llI1I11l11l111I1l1, zenithStyle, f7, f9, f13, bl ? i1111IIl1ll1l111lIIl111lIl : zenithStyle.getTextTertiary().lI11lIl11Il11111llll(), bl ? 0.55f : 0.25f, f11);
        Font font = Fonts.NEW_MEDIUM.getFont(5.6f);
        Font font2 = Fonts.NEW_REGULAR.getFont(4.6f);
        float f14 = f7 + f13 + 6.0f + f12;
        float f15 = f7 + f8 - f14;
        List<String> list2 = AutoBuyToolPanel.wrapText(lI11l1lIlIlI1l2.name(), font, f15, 2);
        float f16 = (float)list2.size() * (font.height() + 1.5f) + 1.5f + font2.height();
        float f17 = f9 + Math.max(0.0f, (f13 - f16) / 2.0f);
        for (String object22 : list2) {
            ilIlll1llI1I11l11l111I1l1.drawText(font, font.clip(object22, f15), f14, f17, zenithStyle.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(f11));
            f17 += font.height() + 1.5f;
        }
        ilIlll1llI1I11l11l111I1l1.drawText(font2, font2.clip(lI11l1lIlIlI1l2.Il1lllIII1l111lIIll().l1111IlIlIII1ll1I(), f15), f14, f17 + 1.5f, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f11));
        float f18 = f9;
        f9 += Math.max(f13, f16) + 7.0f;
        f9 = this.switchRow(ilIlll1llI1I11l11l111I1l1, n2, n3, l11lIlIIll1III12, "insp:buy", AutoBuyToolPanel.t("gui.tools.autobuy.buy"), MenuGlyph.COINS, bl, f7, f9, f8, f11, zenithStyle, () -> this.toggleItem(lI11l1lIlIlI1l2));
        AutoBuyToolPanel.glyphCaption(ilIlll1llI1I11l11l111I1l1, zenithStyle, MenuGlyph.LIMIT_MAX, AutoBuyToolPanel.t("gui.tools.autobuy.price"), f7 + 1.0f, f9 += 5.0f, f11);
        this.priceField = new MojangApi(f7, f9 += 9.0f, f8, 18.0f);
        this.renderPriceField(ilIlll1llI1I11l11l111I1l1, n2, n3, l11lIlIIll1III12, lI11l1lIlIlI1l2, this.priceField, f11, zenithStyle);
        f9 += 23.0f;
        f9 = this.renderLimit(ilIlll1llI1I11l11l111I1l1, lI11l1lIlIlI1l2, bl, f7, f9, f8, f11, zenithStyle);
        f9 += 6.0f;
        f9 = this.renderMarket(ilIlll1llI1I11l11l111I1l1, n2, n3, l11lIlIIll1III12, lI11l1lIlIlI1l2, iI1Il11l111II11IIl, f7, f9, f8, f11, zenithStyle);
        f9 += 5.0f;
        f9 = this.switchRow(ilIlll1llI1I11l11l111I1l1, n2, n3, l11lIlIIll1III12, "insp:parse", AutoBuyToolPanel.t("gui.tools.autobuy.parse"), MenuGlyph.RADAR, l1I1IlllIlI2.l1I1II1Il111llll1IlI1I1, f7, f9, f8, f11, zenithStyle, () -> {
            AutoBuyToolPanel.config().l1I1IlllIlI(lI11l1lIlIlI1l2, !AutoBuyToolPanel.config().l1lll11l1l((lI11l1lIlIlI1l)lI11l1lIlIlI1l2).l1I1II1Il111llll1IlI1I1);
            this.mark("flash:" + lI11l1lIlIlI1l2.RotationManager());
            II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
        });
        if (lI11l1lIlIlI1l2.I1I11ll1ll1l1lIlIllIl()) {
            f9 += 2.0f;
            f9 = this.switchRow(ilIlll1llI1I11l11l111I1l1, n2, n3, l11lIlIIll1III12, "insp:thorns", AutoBuyToolPanel.t("gui.tools.autobuy.thorns"), MenuGlyph.SHIELD, l1I1IlllIlI2.lIlIlIIlIlII11l, f7, f9, f8, f11, zenithStyle, () -> {
                AutoBuyToolPanel.config().IllI1l1l1(lI11l1lIlIlI1l2, !AutoBuyToolPanel.config().l1lll11l1l((lI11l1lIlIlI1l)lI11l1lIlIlI1l2).lIlIlIIlIlII11l);
                II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
            });
            f9 += 2.0f;
            f9 = this.switchRow(ilIlll1llI1I11l11l111I1l1, n2, n3, l11lIlIIll1III12, "insp:knockback", AutoBuyToolPanel.t("gui.tools.autobuy.knockback"), MenuGlyph.CRIT, l1I1IlllIlI2.l1IllIIlll11IIIIlIIlI1Il, f7, f9, f8, f11, zenithStyle, () -> {
                AutoBuyToolPanel.config().l1lll11l1l(lI11l1lIlIlI1l2, !AutoBuyToolPanel.config().l1lll11l1l((lI11l1lIlIlI1l)lI11l1lIlIlI1l2).l1IllIIlll11IIIIlIIlI1Il);
                II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
            });
        }
        if (lI11l1lIlIlI1l2.icon().getMaxDamage() > 0) {
            f9 += 2.0f;
            f9 = this.stepRow(ilIlll1llI1I11l11l111I1l1, n2, n3, l11lIlIIll1III12, "insp:durMin", AutoBuyToolPanel.t("gui.tools.autobuy.durability.min"), MenuGlyph.LIMIT_MIN, l1I1IlllIlI2.IllII11Il, f7, f9, f8, f11, zenithStyle, n -> AutoBuyToolPanel.config().II1Il11l111II11IIl(lI11l1lIlIlI1l2, AutoBuyToolPanel.config().l1lll11l1l((lI11l1lIlIlI1l)lI11l1lIlIlI1l2).IllII11Il + n, AutoBuyToolPanel.config().l1lll11l1l((lI11l1lIlIlI1l)lI11l1lIlIlI1l2).llIlI111l1llIlI1l1III1I1II1llI));
            f9 += 2.0f;
            f9 = this.stepRow(ilIlll1llI1I11l11l111I1l1, n2, n3, l11lIlIIll1III12, "insp:durMax", AutoBuyToolPanel.t("gui.tools.autobuy.durability.max"), MenuGlyph.LIMIT_MAX, l1I1IlllIlI2.llIlI111l1llIlI1l1III1I1II1llI, f7, f9, f8, f11, zenithStyle, n -> AutoBuyToolPanel.config().II1Il11l111II11IIl(lI11l1lIlIlI1l2, AutoBuyToolPanel.config().l1lll11l1l((lI11l1lIlIlI1l)lI11l1lIlIlI1l2).IllII11Il, AutoBuyToolPanel.config().l1lll11l1l((lI11l1lIlIlI1l)lI11l1lIlIlI1l2).llIlI111l1llIlI1l1III1I1II1llI + n));
        }
        if (!(list = lI11l1lIlIlI1l2.IIII111l11llll()).isEmpty()) {
            AutoBuyToolPanel.glyphCaption(ilIlll1llI1I11l11l111I1l1, zenithStyle, MenuGlyph.SPARKLE, AutoBuyToolPanel.t("gui.tools.autobuy.enchants"), f7 + 1.0f, f9 += 5.0f, f11);
            f9 += 9.0f;
            for (lI11l1lIlIlI1l.l1I1IlllIlI f19 : list) {
                boolean f20 = !l1I1IlllIlI2.IlIl1ll11ll1II1l1ll.contains(f19.key());
                f9 = this.switchRow(ilIlll1llI1I11l11l111I1l1, n2, n3, l11lIlIIll1III12, "insp:ench:" + f19.key(), f19.label(), MenuGlyph.SPARKLE, f20, f7, f9, f8, f11, zenithStyle, () -> {
                    AutoBuyToolPanel.config().II1Il11l111II11IIl(lI11l1lIlIlI1l2, l1I1IlllIlI3.key(), !bl2);
                    II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
                });
                f9 += 2.0f;
            }
        }
        MojangApi l11lIlIIll1III13 = new MojangApi(f7, f9 += 7.0f, f8, 18.0f);
        this.button(ilIlll1llI1I11l11l111I1l1, zenithStyle, "find", l11lIlIIll1III13, MenuGlyph.SEARCH, AutoBuyToolPanel.t("gui.tools.autobuy.find"), 1, true, n2, n3, f11);
        this.hits.add(new Hit(l11lIlIIll1III13, l11lIlIIll1III12, ll1111Il1l1l1lII1112 -> {
            if (ll1111Il1l1l1lII1112 != ll1111Il1l1l1lII111.vZ) {
                return;
            }
            this.pressButton("find", n3, n3);
            this.commitPrice();
            AutoBuyToolPanel.module().l1I1IlllIlI(lI11l1lIlIlI1l2);
            II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
        }));
        this.inspectorContent = (f9 += 25.0f) + f6 - f2;
        lI11l1I1l11.begin();
        try {
            float f19 = (float)Math.sin((double)System.currentTimeMillis() / 700.0) * 0.8f;
            float f20 = AutoBuyToolPanel.backOut(this.since("select", 320L));
            float f21 = this.since("toggle:" + lI11l1lIlIlI1l2.RotationManager(), 360L);
            float f22 = 24.0f * f20 * (1.0f + (float)Math.sin((double)f21 * Math.PI) * 0.12f);
            if (f22 >= 1.0f) {
                this.drawItem(ilIlll1llI1I11l11l111I1l1, lI11l1lIlIlI1l2.icon(), f7 + (f13 - f22) / 2.0f, f18 + (f13 - f22) / 2.0f + f19, f22, f11 * (bl ? 1.0f : 0.6f));
            }
        }
        finally {
            lI11l1I1l11.end();
        }
        MsdfRenderer.flushBatch();
        ilIlll1llI1I11l11l111I1l1.disableScissor();
        AutoBuyToolPanel.scrollbar(ilIlll1llI1I11l11l111I1l1, f + f3 - 2.5f, f2 + 3.0f, f4 - 6.0f, this.inspectorContent, f4, f6, f5, zenithStyle);
    }

    static Color statusColor(ZenithStyle zenithStyle) {
        if (AutoBuyToolPanel.module().II1l1II1111Il1Il()) {
            return WARN;
        }
        if (AutoBuyToolPanel.module().isEnabled()) {
            return OK;
        }
        return zenithStyle.getTextTertiary().lI11lIl11Il11111llll();
    }

    public static final class Scroll {
        private float value;
        private float target;
        private float max;
        private static final int __avt = 23070;

        private static int __aetherealVaultGate() {
            return 23070;
        }

        float update(float f, float f2) {
            if (__avt == 23070) {
                this.max = Math.max(0.0f, f - f2);
                this.target = Math.clamp(this.target, 0.0f, this.max);
                this.value += (this.target - this.value) * 0.3f;
                if (Math.abs(this.target - this.value) < 0.05f) {
                    this.value = this.target;
                }
                return this.value;
            }
            throw new IllegalStateException();
        }

        void add(float f) {
            if (__avt == 23070) {
                this.target = Math.clamp(this.target + f, 0.0f, this.max);
                return;
            }
            throw new IllegalStateException();
        }

        private Scroll() {
        }

        void reset() {
            this.value = 0.0f;
            this.target = 0.0f;
        }
    }

    record Hit(MojangApi bounds, MojangApi clip, Consumer<ll1111Il1l1l1lII111> action) {
        private static final int __avt = 23070;

        private static int __aetherealVaultGate() {
            return 23070;
        }
    }

    record Chip(MenuGlyph glyph, String label, String value, Color color) {
        private static final int __avt = 23070;

        private static int __aetherealVaultGate() {
            return 23070;
        }
    }

    record ScrollArea(MojangApi view, Scroll scroll, float step) {
        private static final int __avt = 23070;

        public void toString(Animation ilIlll1llI1I11l11l111I1l1, float f, float f2) {
        }

        private static int __aetherealVaultGate() {
            return 23070;
        }
    }
}

