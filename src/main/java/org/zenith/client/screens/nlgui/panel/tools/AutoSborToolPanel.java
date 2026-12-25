/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  org.lwjgl.glfw.GLFW
 */
package org.zenith.client.screens.nlgui.panel.tools;

import com.google.gson.JsonObject;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.util.math.Vector2f;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import org.lwjgl.glfw.GLFW;
import org.zenith.Color;
import org.zenith.I1111lII1IIl1Il1I1lIIIlI11llI;
import org.zenith.I11I11lIIIl11l;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.IIII11ll111l1llIlll1l1IllIl11;
import org.zenith.ItemFilter;
import org.zenith.GownoRotationConfig;
import org.zenith.TextBox;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.base.font.MsdfRenderer;
import org.zenith.client.modules.impl.misc.AutoSbor;
import org.zenith.client.screens.nlgui.MenuGlyph;
import org.zenith.client.screens.nlgui.NLMenuScreen;
import org.zenith.client.screens.nlgui.panel.tools.ToolTab;
import org.zenith.client.screens.nlgui.style.GuiStyle;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.ConfigManager;
import org.zenith.lI11l1I1l11;
import org.zenith.ll1111Il1l1l1lII111;
import org.zenith.lll11I11I1IIIlIIIlI1IlIl;
import org.zenith.utility.render.display.base.Animation;
import org.zenith.utility.render.display.base.MojangApi;

public class AutoSborToolPanel
extends ToolTab {
    private static final float EXTRA_WIDTH = 0.0f;
    private static final float PAD = 6.0f;
    private static final float COL_GAP = 7.0f;
    private static final float LEFT_WIDTH = 142.0f;
    private static final float ITEM_SCALE = 0.55f;
    private static final float TILE_MIN = 19.0f;
    private static final float TILE_GAP = 3.0f;
    private static final float FIELD_HEIGHT = 17.0f;
    private static final float SLOT_BAR = 28.0f;
    private static final float AMOUNT_ROW = 22.0f;
    private static final float BLOCK_GAP = 5.0f;
    private static final float BUTTON_HEIGHT = 17.0f;
    private static final float PRESETS_MIN = 74.0f;
    private static final float PRESET_CARD = 31.0f;
    private static final float PRESET_ICON = 9.0f;
    private static final float PRESET_GAP = 4.0f;
    private static final int COLUMNS = 9;
    private static final int ROWS = 4;
    private static final float SLOT_GAP = 2.5f;
    private static final float HOTBAR_GAP = 3.0f;
    private static final int FAST_STEP = 10;
    private static final long HAVE_REFRESH_MS = 400L;
    private static final long UNDO_MERGE_MS = 900L;
    private static final int UNDO_LIMIT = 40;
    private static final float DRAG_THRESHOLD = 3.0f;
    private static final String KEY_PRICE = "price";
    private static final String KEY_AMOUNT = "amount";
    private static final String[] SERVERS;
    private static final String[] SERVER_SHORT;
    private static final String[] GROUP_KEYS;
    private final MojangApi[] slotBounds = new MojangApi[36];
    private final List<ItemHit> itemHits = new ArrayList<ItemHit>();
    private final List<PresetHit> presetHits = new ArrayList<PresetHit>();
    private final MojangApi[] serverHits = new MojangApi[SERVERS.length];
    private final Map<ItemFilter, Integer> inSetCounts = new HashMap<ItemFilter, Integer>();
    private final int[] haveCounts = new int[36];
    private final Map<IIII11ll111l1llIlll1l1IllIl11, ItemStack[]> previews = new HashMap<IIII11ll111l1llIlll1l1IllIl11, ItemStack[]>();
    private final Deque<Runnable> undo = new ArrayDeque<Runnable>();
    private final Scroll catalogScroll = new Scroll();
    private final Scroll presetScroll = new Scroll();
    private List<ItemFilter> catalogItems = List.of();
    private List<IIII11ll111l1llIlll1l1IllIl11> presetList = List.of();
    private int selectedSlot = -1;
    private TextBox searchInput;
    private TextBox nameInput;
    private TextBox editInput;
    private String editKey;
    private String contentSignature = "";
    private String catalogSignature = "";
    private long haveAt;
    private String lastUndoKey;
    private long lastUndoAt;
    private float panelTop;
    private ItemFilter hoverItem;
    private String hoverSub;
    private ItemFilter pressedItem;
    private int pressedSlot = -1;
    private double pressX;
    private double pressY;
    private boolean dragging;
    private boolean sliderDragging;
    private final ItemStack[] ghosts = new ItemStack[36];
    private final long[] ghostDelays = new long[36];
    private float sliderShown;
    private int sliderSlot = -2;
    private ItemFilter lastHoverItem;
    private String lastHoverSub = "";
    private MojangApi catalogView;
    private MojangApi presetView;
    private MojangApi searchField;
    private MojangApi nameField;
    private MojangApi priceField;
    private MojangApi amountBox;
    private MojangApi sliderTrack;
    private MojangApi startButton;
    private MojangApi createButton;
    private MojangApi captureButton;
    private MojangApi clearButton;
    private static final int __avt = 23070;

    private void refreshPresets() {
        ArrayList<IIII11ll111l1llIlll1l1IllIl11> arrayList = new ArrayList<IIII11ll111l1llIlll1l1IllIl11>(AutoSborToolPanel.presets().lI1lIIlIIll11llllll11(AutoSborToolPanel.module().II1l11111IlI1I1lIIl11III()));
        this.previews.clear();
        I11I11lIIIl11l i11I11lIIIl11l = new I11I11lIIIl11l(AutoSborToolPanel.module().II1l11111IlI1I1lIIl11III());
        for (IIII11ll111l1llIlll1l1IllIl11 iIII11ll111l1llIlll1l1IllIl11 : arrayList) {
            ItemStack[] itemStackArray = new ItemStack[36];
            for (IIII11ll111l1llIlll1l1IllIl11.II1Il11l111II11IIl iI1Il11l111II11IIl : iIII11ll111l1llIlll1l1IllIl11.Ill1I111II1I11I1lI1111lII1()) {
                ItemFilter ilI1ll11lI1IlI11l1I1l11l1 = i11I11lIIIl11l.Il1II11Ill1Il11l1llIl11lIIIIl(iI1Il11l111II11IIl.search(), iI1Il11l111II11IIl.IIIIIIl1lI1I11lIl11l1IlI1ll11l());
                if (ilI1ll11lI1IlI11l1I1l11l1 == null || iI1Il11l111II11IIl.lllllIIII1l1111IllI() < 0 || iI1Il11l111II11IIl.lllllIIII1l1111IllI() >= 36) continue;
                itemStackArray[iI1Il11l111II11IIl.lllllIIII1l1111IllI()] = ilI1ll11lI1IlI11l1I1l11l1.ClientTickEvent();
            }
            this.previews.put(iIII11ll111l1llIlll1l1IllIl11, itemStackArray);
        }
        this.presetList = arrayList;
        this.mark("presets");
        this.contentSignature = AutoSborToolPanel.module().II1l11111IlI1I1lIIl11III() + "|" + arrayList.size();
    }

    private static String nameOf(ItemFilter ilI1ll11lI1IlI11l1I1l11l1) {
        if (ilI1ll11lI1IlI11l1I1l11l1 == null) {
            return "";
        }
        String string = ilI1ll11lI1IlI11l1I1l11l1.PreRenderTickEvent() == null ? ilI1ll11lI1IlI11l1I1l11l1.l1llIlll1IIIIll11l1l11lII() : ilI1ll11lI1IlI11l1I1l11l1.PreRenderTickEvent();
        return string == null ? "" : string;
    }

    private static I11I11lIIIl11l set() {
        if (__avt == 23070) {
            return AutoSborToolPanel.module().I1llII1II11I111lIllIlII11I1III();
        }
        throw new IllegalStateException();
    }

    @Override
    protected String emptyText() {
        return "gui.tools.inv.empty";
    }

    @Override
    public void close() {
        this.commitEdit();
        this.resetPress();
        this.sliderDragging = false;
        ConfigManager l1IIlIIlI1IIII1l1I1lI2 = II1Il11l111II11IIl.l1I1IlllIlI().lIIll1llIll11I11Il();
        if (l1IIlIIlI1IIII1l1I1lI2.I1ll1l11ll1IIlllII()) {
            l1IIlIIlI1IIII1l1I1lI2.save();
        }
        super.close();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void renderCatalogColumn(Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, float f, float f2, float f3, float f4, float f5, ZenithStyle zenithStyle) {
        float f6;
        Object object;
        int n3;
        float f7;
        Color i1111IIl1ll1l111lIIl111lIl = zenithStyle.getPrimaryColor().lI11lIl11Il11111llll();
        Font font = Fonts.NEW_MEDIUM.getFont(4.2f);
        float f8 = 16.0f;
        float f9 = (float)SERVERS.length * f8 + (float)(SERVERS.length - 1) * 2.0f;
        String string = AutoSborToolPanel.module().II1l11111IlI1I1lIIl11III();
        float f10 = f + f3 - f9;
        for (int i = 0; i < SERVERS.length; ++i) {
            MojangApi l11lIlIIll1III12;
            this.serverHits[i] = l11lIlIIll1III12 = new MojangApi(f10 + (float)i * (f8 + 2.0f), f2, f8, 17.0f);
            boolean bl = SERVERS[i].equals(string);
            float f11 = this.hot("server:" + i, l11lIlIIll1III12.contains(n, n2));
            f7 = this.hot("serveron:" + i, bl);
            org.zenith.utility.render.display.base.II1Il11l111II11IIl iI1Il11l111II11IIl = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(CARD_ROUND);
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(l11lIlIIll1III12.WeatherRenderer(), l11lIlIIll1III12.WeatherPresets(), l11lIlIIll1III12.width(), l11lIlIIll1III12.height(), iI1Il11l111II11IIl, AutoSborToolPanel.cardFill(zenithStyle, f11).IllI1l1l1(i1111IIl1ll1l111lIIl111lIl.CosmeticsCatalog(0.2f), 0.8f * f7).I1lllIIlIlll(f5));
            ilIlll1llI1I11l11l111I1l1.drawRoundedBorder(l11lIlIIll1III12.WeatherRenderer(), l11lIlIIll1III12.WeatherPresets(), l11lIlIIll1III12.width(), l11lIlIIll1III12.height(), 0.15f, iI1Il11l111II11IIl, zenithStyle.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(2.0f + f11 * 2.0f).IllI1l1l1(i1111IIl1ll1l111lIIl111lIl.CosmeticsCatalog(0.45f), f7).I1lllIIlIlll(f5));
            ilIlll1llI1I11l11l111I1l1.drawText(font, SERVER_SHORT[i], l11lIlIIll1III12.WeatherRenderer() + (l11lIlIIll1III12.width() - font.width(SERVER_SHORT[i])) / 2.0f, l11lIlIIll1III12.WeatherPresets() + (l11lIlIIll1III12.height() - font.height()) / 2.0f - this.pressed("server:" + i) * 0.6f, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().IllI1l1l1(zenithStyle.getTextSecondary().lI11lIl11Il11111llll(), f11).IllI1l1l1(zenithStyle.getTextEnable().lI11lIl11Il11111llll(), f7).I1lllIIlIlll(f5));
        }
        this.searchField = new MojangApi(f, f2, f10 - 4.0f - f, 17.0f);
        this.field(ilIlll1llI1I11l11l111I1l1, n, n2, "search", this.searchField, this.searchInput(), MenuGlyph.SEARCH, f5, zenithStyle);
        float f12 = f2 + 17.0f + 5.0f;
        float f13 = f2 + f4 - f12;
        this.catalogView = new MojangApi(f, f12, f3, f13);
        AutoSborToolPanel.card(ilIlll1llI1I11l11l111I1l1, zenithStyle, f, f12, f3, f13, 0.0f, f5);
        float f14 = 4.0f;
        int n4 = Math.clamp((long)((int)((f3 - f14 * 2.0f + 3.0f) / 22.0f)), 3, 5);
        f7 = (f3 - f14 * 2.0f - (float)(n4 - 1) * 3.0f) / (float)n4;
        int n5 = (this.catalogItems.size() + n4 - 1) / n4;
        float f15 = f14 * 2.0f + (float)n5 * f7 + (float)Math.max(0, n5 - 1) * 3.0f;
        float f16 = this.catalogScroll.update(f15, f13);
        MsdfRenderer.flushBatch();
        ilIlll1llI1I11l11l111I1l1.enableScissor(f, f12 + 1.0f, f + f3, f12 + f13 - 1.0f);
        org.zenith.utility.render.display.base.II1Il11l111II11IIl iI1Il11l111II11IIl = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent((float)GuiStyle.ROUND.intValue() * 0.5f);
        ArrayList<MojangApi> arrayList = new ArrayList<MojangApi>(this.catalogItems.size());
        float[] fArray = new float[this.catalogItems.size()];
        float[] fArray2 = new float[this.catalogItems.size()];
        for (n3 = 0; n3 < this.catalogItems.size(); ++n3) {
            float f17;
            object = this.catalogItems.get(n3);
            float f18 = f + f14 + (float)(n3 % n4) * (f7 + 3.0f);
            f6 = f12 + f14 + (float)(n3 / n4) * (f7 + 3.0f) - f16;
            MojangApi l11lIlIIll1III13 = new MojangApi(f18, f6, f7, f7);
            arrayList.add(l11lIlIIll1III13);
            if (f6 + f7 < f12 || f6 > f12 + f13) continue;
            this.itemHits.add(new ItemHit(l11lIlIIll1III13, (ItemFilter)object));
            float f19 = this.delayed("catalog", (long)Math.min(n3, 40) * 9L, 300L);
            fArray[n3] = AutoSborToolPanel.backOut(f19);
            boolean bl = !this.dragging && l11lIlIIll1III13.contains(n, n2) && this.catalogView.contains(n, n2);
            String string2 = "cat:" + System.identityHashCode(object);
            fArray2[n3] = f17 = this.hot(string2, bl);
            float f20 = this.hot(string2 + ":on", this.inSetCounts.containsKey(object));
            float f21 = this.pressed("cat:" + n3);
            float f22 = (1.0f - Math.min(1.0f, fArray[n3])) * f7 * 0.18f + f21 * 1.2f;
            float f23 = f7 - f22 * 2.0f;
            float f24 = f5 * AutoSborToolPanel.easeOut(f19);
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(l11lIlIIll1III13.WeatherRenderer() + f22, l11lIlIIll1III13.WeatherPresets() + f22 - f17 * 0.8f, f23, f23, iI1Il11l111II11IIl, zenithStyle.getPanelLeftBackground().lI11lIl11Il11111llll().IllI1l1l1(zenithStyle.getDisableActiveBg().lI11lIl11Il11111llll(), f17 * 0.8f).IllI1l1l1(i1111IIl1ll1l111lIIl111lIl.CosmeticsCatalog(0.18f), f20 * 0.7f).I1lllIIlIlll(f24));
            if (f20 > 0.01f) {
                ilIlll1llI1I11l11l111I1l1.drawRoundedBorder(l11lIlIIll1III13.WeatherRenderer() + f22, l11lIlIIll1III13.WeatherPresets() + f22 - f17 * 0.8f, f23, f23, 0.3f, iI1Il11l111II11IIl, i1111IIl1ll1l111lIIl111lIl.CosmeticsCatalog(0.6f * f20).I1lllIIlIlll(f24));
            }
            if (!bl) continue;
            this.hoverItem = object;
            int n6 = this.inSetCounts.getOrDefault(object, 0);
            this.hoverSub = AutoSborToolPanel.t(GROUP_KEYS[AutoSborToolPanel.groupRank((ItemFilter)object)]) + (String)(n6 > 0 ? " \u00b7 " + AutoSborToolPanel.t("gui.tools.inv.tooltip.inSet").replace("{count}", String.valueOf(n6)) : "");
        }
        lI11l1I1l11.begin();
        try {
            for (n3 = 0; n3 < this.catalogItems.size(); ++n3) {
                object = (MojangApi)arrayList.get(n3);
                if (((MojangApi)object).WeatherPresets() + f7 < f12 || ((MojangApi)object).WeatherPresets() > f12 + f13) continue;
                ItemFilter ilI1ll11lI1IlI11l1I1l11l1 = this.catalogItems.get(n3);
                f6 = f7 * 0.55f * fArray[n3] * (1.0f + 0.14f * fArray2[n3]) * (1.0f - this.pressed("cat:" + n3) * 0.12f);
                if (f6 < 1.0f) continue;
                float f25 = this.dragging && this.pressedItem == ilI1ll11lI1IlI11l1I1l11l1 ? f5 * 0.35f : f5;
                this.drawItem(ilIlll1llI1I11l11l111I1l1, ilI1ll11lI1IlI11l1I1l11l1.ClientTickEvent(), ((MojangApi)object).WeatherRenderer() + (f7 - f6) / 2.0f, ((MojangApi)object).WeatherPresets() + (f7 - f6) / 2.0f - fArray2[n3] * 1.2f, f6, f25);
            }
        }
        finally {
            lI11l1I1l11.end();
        }
        MsdfRenderer.flushBatch();
        ilIlll1llI1I11l11l111I1l1.disableScissor();
        if (this.catalogItems.isEmpty()) {
            Font font2 = Fonts.NEW_REGULAR.getFont(4.4f);
            object = AutoSborToolPanel.capitalize(AutoSborToolPanel.t("gui.tools.inv.catalog.none"));
            ilIlll1llI1I11l11l111I1l1.drawText(font2, font2.clip((String)object, f3 - 10.0f), f + (f3 - Math.min(f3 - 10.0f, font2.width((String)object))) / 2.0f, f12 + 14.0f, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f5));
        }
        AutoSborToolPanel.scrollbar(ilIlll1llI1I11l11l111I1l1, f + f3 - 2.5f, f12 + 3.0f, f13 - 6.0f, f15, f13, f16, f5, zenithStyle);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    protected void renderFloating(Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, float f, ZenithStyle zenithStyle) {
        if (this.dragging) {
            ItemStack itemStack = this.dragStack();
            if (itemStack != null && !itemStack.isEmpty()) {
                boolean bl = this.pressedSlot >= 0 && this.slotAt(n, n2) < 0;
                float f2 = 18.0f * (0.6f + 0.4f * AutoSborToolPanel.backOut(this.since("drag", 240L)));
                float f3 = (float)n - f2 / 2.0f;
                float f4 = (float)n2 - f2 / 2.0f;
                Color i1111IIl1ll1l111lIIl111lIl = bl ? DANGER : zenithStyle.getPrimaryColor().lI11lIl11Il11111llll();
                org.zenith.utility.render.display.base.II1Il11l111II11IIl iI1Il11l111II11IIl = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent((float)GuiStyle.ROUND.intValue() * 0.6f);
                ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f3, f4, f2, f2, iI1Il11l111II11IIl, AutoSborToolPanel.cardFill(zenithStyle, 0.0f).IllI1l1l1(i1111IIl1ll1l111lIIl111lIl.CosmeticsCatalog(0.35f), 0.5f).I1lllIIlIlll(f));
                ilIlll1llI1I11l11l111I1l1.drawRoundedBorder(f3, f4, f2, f2, 0.35f, iI1Il11l111II11IIl, i1111IIl1ll1l111lIIl111lIl.CosmeticsCatalog(0.8f).I1lllIIlIlll(f));
                lI11l1I1l11.begin();
                try {
                    this.drawItem(ilIlll1llI1I11l11l111I1l1, itemStack, f3 + 2.5f, f4 + 2.5f, f2 - 5.0f, f);
                }
                finally {
                    lI11l1I1l11.end();
                }
            }
            return;
        }
        this.renderTooltip(ilIlll1llI1I11l11l111I1l1, n, n2, f, zenithStyle);
    }

    private static int groupRank(ItemFilter ilI1ll11lI1IlI11l1I1l11l1) {
        Item item = ilI1ll11lI1IlI11l1I1l11l1.ClientTickEvent().getItem();
        if (item == Items.TOTEM_OF_UNDYING && ilI1ll11lI1IlI11l1I1l11l1.getClass() != ItemFilter.class) {
            return 0;
        }
        if (item == Items.PLAYER_HEAD) {
            return 1;
        }
        if (item == Items.POTION || item == Items.SPLASH_POTION || item == Items.LINGERING_POTION) {
            return 2;
        }
        if (item == Items.TIPPED_ARROW) {
            return 3;
        }
        if (ilI1ll11lI1IlI11l1I1l11l1.getClass() == ItemFilter.class) {
            return 6;
        }
        if (ilI1ll11lI1IlI11l1I1l11l1.ClientTickEvent().getMaxDamage() > 0) {
            return 5;
        }
        return 4;
    }

    public boolean isLive() {
        return AutoSborToolPanel.module().isEnabled();
    }

    private static AutoSbor module() {
        if (__avt == 23070) {
            return AutoSbor.Il1II111IIIIlIll11II1llII11II1;
        }
        throw new IllegalStateException();
    }

    @Override
    protected MenuGlyph headerIcon() {
        return MenuGlyph.STORAGE;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void renderPresets(Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, float f, float f2, float f3, float f4, float f5, ZenithStyle zenithStyle) {
        int n3;
        this.presetView = new MojangApi(f, f2, f3, f4);
        if (this.presetList.isEmpty()) {
            AutoSborToolPanel.card(ilIlll1llI1I11l11l111I1l1, zenithStyle, f, f2, f3, f4, 0.0f, f5);
            Font font = Fonts.NEW_MEDIUM.getFont(4.8f);
            Font font2 = Fonts.NEW_REGULAR.getFont(4.2f);
            String string = AutoSborToolPanel.capitalize(AutoSborToolPanel.t("gui.tools.inv.presets.none"));
            String string2 = AutoSborToolPanel.t("gui.tools.inv.presets.none.short");
            float f6 = font.height() + 3.0f + font2.height();
            float f7 = f2 + (f4 - f6) / 2.0f;
            ilIlll1llI1I11l11l111I1l1.drawText(font, string, f + (f3 - font.width(string)) / 2.0f, f7, zenithStyle.getTextSecondary().lI11lIl11Il11111llll().I1lllIIlIlll(f5));
            String string3 = font2.clip(string2, f3 - 12.0f);
            ilIlll1llI1I11l11l111I1l1.drawText(font2, string3, f + (f3 - font2.width(string3)) / 2.0f, f7 + font.height() + 3.0f, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f5));
            return;
        }
        int n4 = (this.presetList.size() + 1) / 2;
        float f8 = (float)n4 * 31.0f + (float)Math.max(0, n4 - 1) * 4.0f;
        float f9 = this.presetScroll.update(f8, f4);
        float f10 = f8 > f4 + 0.5f ? f3 - 5.0f : f3;
        float f11 = (f10 - 4.0f) / 2.0f;
        MsdfRenderer.flushBatch();
        ilIlll1llI1I11l11l111I1l1.enableScissor(f, f2, f + f3, f2 + f4);
        List<IIII11ll111l1llIlll1l1IllIl11.II1Il11l111II11IIl> list = IIII11ll111l1llIlll1l1IllIl11.II1Il11l111II11IIl("", AutoSborToolPanel.set()).Ill1I111II1I11I1lI1111lII1();
        MojangApi[] l11lIlIIll1III1Array = new MojangApi[this.presetList.size()];
        float[] fArray = new float[this.presetList.size()];
        Font font = Fonts.NEW_MEDIUM.getFont(4.6f);
        float f12 = 9.0f;
        for (n3 = 0; n3 < this.presetList.size(); ++n3) {
            MojangApi l11lIlIIll1III12;
            IIII11ll111l1llIlll1l1IllIl11 iIII11ll111l1llIlll1l1IllIl11 = this.presetList.get(n3);
            float f13 = f + (float)(n3 % 2) * (f11 + 4.0f);
            float f14 = f2 + (float)(n3 / 2) * 35.0f - f9;
            float f15 = AutoSborToolPanel.easeOut(this.delayed("presets", (long)Math.min(n3, 12) * 40L, 300L));
            fArray[n3] = f5 * f15;
            boolean bl = !this.dragging && this.presetView.contains(n, n2) && new MojangApi(f13, f14, f11, 31.0f).contains(n, n2);
            float f16 = this.hot("preset:" + iIII11ll111l1llIlll1l1IllIl11.getName(), bl);
            l11lIlIIll1III1Array[n3] = l11lIlIIll1III12 = new MojangApi(f13, f14 += (1.0f - f15) * 6.0f - f16 * 0.8f, f11, 31.0f);
            if (f14 + 31.0f < f2 || f14 > f2 + f4) continue;
            float f17 = fArray[n3];
            float f18 = f14 + 4.0f;
            float f19 = Math.max(font.height(), f12);
            MojangApi l11lIlIIll1III13 = new MojangApi(f13 + f11 - f12 - 4.0f, f18 + (f19 - f12) / 2.0f, f12, f12);
            this.presetHits.add(new PresetHit(l11lIlIIll1III12, l11lIlIIll1III13, iIII11ll111l1llIlll1l1IllIl11));
            boolean bl2 = this.presetView.contains(n, n2);
            boolean bl3 = bl2 && l11lIlIIll1III12.contains(n, n2) && !this.dragging;
            boolean bl4 = bl2 && l11lIlIIll1III13.contains(n, n2);
            boolean bl5 = iIII11ll111l1llIlll1l1IllIl11.Ill1I111II1I11I1lI1111lII1().equals(list);
            String string = "preset:" + iIII11ll111l1llIlll1l1IllIl11.getName();
            float f20 = f16;
            float f21 = 1.0f - this.since("loaded:" + iIII11ll111l1llIlll1l1IllIl11.getName(), 600L);
            if (bl5 || f21 > 0.01f) {
                AutoSborToolPanel.accentCard(ilIlll1llI1I11l11l111I1l1, zenithStyle, f13, f14, f11, 31.0f, f20, f17, OK, (bl5 ? 0.5f : 0.0f) + 0.45f * f21);
            } else {
                AutoSborToolPanel.card(ilIlll1llI1I11l11l111I1l1, zenithStyle, f13, f14, f11, 31.0f, f20, f17);
            }
            ilIlll1llI1I11l11l111I1l1.drawText(font, font.clip(iIII11ll111l1llIlll1l1IllIl11.getName(), l11lIlIIll1III13.WeatherRenderer() - 4.0f - (f13 + 5.0f)), f13 + 5.0f, f18 + (f19 - font.height()) / 2.0f, zenithStyle.getTextSecondary().lI11lIl11Il11111llll().IllI1l1l1(zenithStyle.getTextEnable().lI11lIl11Il11111llll(), Math.max(f20, bl5 ? 1.0f : 0.0f)).I1lllIIlIlll(f17));
            float f22 = this.hot(string + ":del", bl4);
            float f23 = this.hot(string + ":x", bl3);
            if (f22 > 0.01f) {
                ilIlll1llI1I11l11l111I1l1.drawRoundedRect(l11lIlIIll1III13.WeatherRenderer(), l11lIlIIll1III13.WeatherPresets(), f12, f12, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(f12 / 2.0f), DANGER.CosmeticsCatalog(0.18f * f22).I1lllIIlIlll(f17));
            }
            if (!(f23 > 0.01f)) continue;
            MenuGlyph.CLOSE.draw(ilIlll1llI1I11l11l111I1l1, l11lIlIIll1III13.WeatherRenderer() + (f12 - 6.0f) / 2.0f, l11lIlIIll1III13.WeatherPresets() + (f12 - 6.0f) / 2.0f, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().IllI1l1l1(DANGER, f22).I1lllIIlIlll(f17 * f23));
        }
        lI11l1I1l11.begin();
        try {
            n3 = Math.max(1, (int)((f11 - 10.0f + 1.5f) / 10.5f));
            for (int i = 0; i < this.presetList.size(); ++i) {
                ItemStack[] itemStackArray;
                MojangApi l11lIlIIll1III14 = l11lIlIIll1III1Array[i];
                if (l11lIlIIll1III14.WeatherPresets() + 31.0f < f2 || l11lIlIIll1III14.WeatherPresets() > f2 + f4 || (itemStackArray = this.previews.get(this.presetList.get(i))) == null) continue;
                int n5 = 0;
                for (ItemStack itemStack : itemStackArray) {
                    if (itemStack == null || n5 >= n3) continue;
                    this.drawItem(ilIlll1llI1I11l11l111I1l1, itemStack, l11lIlIIll1III14.WeatherRenderer() + 5.0f + (float)n5 * 10.5f, l11lIlIIll1III14.WeatherPresets() + 31.0f - 9.0f - 5.0f, 9.0f, fArray[i]);
                    ++n5;
                }
            }
        }
        finally {
            lI11l1I1l11.end();
        }
        MsdfRenderer.flushBatch();
        ilIlll1llI1I11l11l111I1l1.disableScissor();
        AutoSborToolPanel.scrollbar(ilIlll1llI1I11l11l111I1l1, f + f3 - 1.5f, f2 + 2.0f, f4 - 4.0f, f8, f4, f9, f5, zenithStyle);
    }

    private int slotAt(double range, double d2) {
        for (int i = 0; i < 36; ++i) {
            if (!AutoSborToolPanel.hit(this.slotBounds[i], range, d2)) continue;
            return i;
        }
        return -1;
    }

    @Override
    protected String headerTitle() {
        return AutoSborToolPanel.t("gui.tools.tab.inventory");
    }

    private void commitEdit() {
        String string = this.editKey;
        if (string == null) {
            return;
        }
        this.editKey = null;
        this.editInput().I1lIl1II11ll111l1lI1Il(false);
        int n = this.selectedSlot;
        if (n < 0 || AutoSborToolPanel.set().ChatReceiveEvent(n)) {
            return;
        }
        String string2 = this.editInput().getText() == null ? "" : this.editInput().getText().trim();
        ItemFilter ilI1ll11lI1IlI11l1I1l11l1 = AutoSborToolPanel.set().RenderScreenEvent(n);
        if (KEY_PRICE.equals(string)) {
            Long tracers;
            Long l2 = tracers = string2.isEmpty() ? Long.valueOf(0L) : AutoSborToolPanel.parseAmount(string2);
            if (tracers == null) {
                I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI(AutoSborToolPanel.t("gui.tools.inv.value.bad").replace("{value}", string2));
                return;
            }
            this.snapshot(null);
            AutoSborToolPanel.set().IllI1l1l1(n, tracers);
        } else if (!I11I11lIIIl11l.lIIl11l111lIIl1ll(ilI1ll11lI1IlI11l1I1l11l1) && I11I11lIIIl11l.l1IIl11lI(ilI1ll11lI1IlI11l1I1l11l1)) {
            Long tracers = AutoSborToolPanel.parseAmount(string2.replace("%", ""));
            if (tracers == null) {
                return;
            }
            this.snapshot(null);
            AutoSborToolPanel.set().MojangApi(n, (float)Math.clamp((long)tracers, 0L, 100L) / 100.0f);
        } else {
            Long tracers = AutoSborToolPanel.parseAmount(string2.replace("x", "").replace("\u0445", ""));
            if (tracers == null || tracers <= 0L) {
                return;
            }
            this.snapshot(null);
            AutoSborToolPanel.set().JsonFileUtils(n, (int)Math.min(Integer.MAX_VALUE, tracers));
            this.mark("count:" + n);
        }
        this.changed();
    }

    @Override
    protected float mainHeaderHeight() {
        return Math.max(40.0f, NLMenuScreen.contentBottom - this.panelTop - (float)GuiStyle.PADDING.intValue() - 2.0f);
    }

    private void duplicateSlot(int n) {
        int n2 = AutoSborToolPanel.set().l1lIIIllIlI1lI11I1IIIl111I();
        if (n2 < 0) {
            I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI(AutoSborToolPanel.t("gui.tools.inv.full"));
            return;
        }
        this.moveSlot(n, n2, true);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void renderTooltip(Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, float f, ZenithStyle zenithStyle) {
        float f2;
        boolean bl;
        boolean bl2 = bl = this.hoverItem != null;
        if (bl) {
            this.lastHoverItem = this.hoverItem;
            String string = this.lastHoverSub = this.hoverSub == null ? "" : this.hoverSub;
        }
        if ((f2 = this.hot("tooltip", bl)) < 0.02f || this.lastHoverItem == null) {
            return;
        }
        float f3 = f * f2;
        Color i1111IIl1ll1l111lIIl111lIl = zenithStyle.getPrimaryColor().lI11lIl11Il11111llll();
        Font font = Fonts.NEW_MEDIUM.getFont(4.6f);
        Font font2 = Fonts.NEW_REGULAR.getFont(3.9f);
        String string = AutoSborToolPanel.nameOf(this.lastHoverItem);
        boolean bl3 = !this.lastHoverSub.isBlank();
        float f4 = 15.0f;
        float f5 = Math.max(font.width(string), bl3 ? font2.width(this.lastHoverSub) : 0.0f);
        float f6 = 4.0f + f4 + 6.0f + f5 + 7.0f;
        float f7 = f4 + 8.0f;
        float f8 = (float)n + 9.0f;
        float f9 = (float)n2 + 9.0f + (1.0f - f2) * 3.0f;
        org.zenith.utility.render.display.base.II1Il11l111II11IIl iI1Il11l111II11IIl = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(CARD_ROUND + 1.0f);
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f8 - 1.0f, f9 + 1.5f, f6 + 2.0f, f7 + 1.5f, iI1Il11l111II11IIl, Color.Sb.CosmeticsCatalog(0.3f).I1lllIIlIlll(f3));
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f8, f9, f6, f7, iI1Il11l111II11IIl, zenithStyle.getRightBackground().lI11lIl11Il11111llll().CosmeticsCatalog(0.97f).I1lllIIlIlll(f3));
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f8, f9, f6, f7, iI1Il11l111II11IIl, AutoSborToolPanel.cardFill(zenithStyle, 0.2f).I1lllIIlIlll(f3));
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f8, f9, f6, f7, iI1Il11l111II11IIl, i1111IIl1ll1l111lIIl111lIl.CosmeticsCatalog(0.07f).I1lllIIlIlll(f3));
        ilIlll1llI1I11l11l111I1l1.drawRoundedBorder(f8, f9, f6, f7, 0.25f, iI1Il11l111II11IIl, i1111IIl1ll1l111lIIl111lIl.CosmeticsCatalog(0.4f).I1lllIIlIlll(f3));
        AutoSborToolPanel.tile(ilIlll1llI1I11l11l111I1l1, zenithStyle, f8 + 4.0f, f9 + 4.0f, f4, i1111IIl1ll1l111lIIl111lIl, 0.45f, f3);
        float f10 = 11.0f;
        lI11l1I1l11.begin();
        try {
            this.drawItem(ilIlll1llI1I11l11l111I1l1, this.lastHoverItem.ClientTickEvent(), f8 + 4.0f + (f4 - f10) / 2.0f, f9 + 4.0f + (f4 - f10) / 2.0f, f10, f3);
        }
        finally {
            lI11l1I1l11.end();
        }
        float f11 = f8 + 4.0f + f4 + 6.0f;
        float f12 = bl3 ? font.height() + 2.0f + font2.height() : font.height();
        float f13 = f9 + (f7 - f12) / 2.0f;
        ilIlll1llI1I11l11l111I1l1.drawText(font, string, f11, f13, zenithStyle.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(f3));
        if (bl3) {
            ilIlll1llI1I11l11l111I1l1.drawText(font2, this.lastHoverSub, f11, f13 + font.height() + 2.0f, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().IllI1l1l1(i1111IIl1ll1l111lIIl111lIl, 0.25f).I1lllIIlIlll(f3));
        }
    }

    public int refreshSetCounts(ItemFilter ilI1ll11lI1IlI11l1I1l11l1) {
        return 0;
    }

    public static String deletePreset() {
        return null;
    }

    private void selectSlot(int n) {
        this.commitEdit();
        if (n != this.selectedSlot) {
            this.mark("select");
        }
        this.selectedSlot = n;
        this.haveAt = 0L;
    }

    private float gridHeight() {
        return 4.0f * this.slotSize() + 7.5f + 3.0f;
    }

    private static String capitalize(String string) {
        return string == null || string.isEmpty() ? "" : string.substring(0, 1).toUpperCase(Locale.ROOT) + string.substring(1);
    }

    @Override
    public void tick() {
        String string;
        this.refreshSetCounts();
        this.refreshHave();
        String string2 = AutoSborToolPanel.module().II1l11111IlI1I1lIIl11III() + "|" + this.catalogQuery();
        if (!string2.equals(this.catalogSignature)) {
            this.refreshCatalog();
        }
        if (!(string = AutoSborToolPanel.module().II1l11111IlI1I1lIIl11III() + "|" + AutoSborToolPanel.presets().lI1lIIlIIll11llllll11(AutoSborToolPanel.module().II1l11111IlI1I1lIIl11III()).size()).equals(this.contentSignature)) {
            this.refreshPresets();
        }
    }

    private float centerWidth() {
        return this.mainWidth() - 12.0f - 7.0f - 142.0f;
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
        Font font = Fonts.NEW_MEDIUM.getFont(4.6f);
        ill11II1Il1IIlI1Il.II1Il11l111II11IIl(font);
        ill11II1Il1IIlI1Il.setWidth(l11lIlIIll1III12.width() - 20.0f);
        ill11II1Il1IIlI1Il.II1Il11l111II11IIl(ilIlll1llI1I11l11l111I1l1, l11lIlIIll1III12.WeatherRenderer() + 15.0f, l11lIlIIll1III12.WeatherPresets() + (l11lIlIIll1III12.height() - font.height()) / 2.0f, zenithStyle.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(f), zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f));
    }

    private void startEdit(String string) {
        int n = this.selectedSlot;
        if (n < 0 || AutoSborToolPanel.set().ChatReceiveEvent(n)) {
            return;
        }
        this.commitEdit();
        this.editKey = string;
        ItemFilter ilI1ll11lI1IlI11l1I1l11l1 = AutoSborToolPanel.set().RenderScreenEvent(n);
        String string2 = KEY_PRICE.equals(string) ? (AutoSborToolPanel.set().lIllI1llllIII1(n) <= 0L ? "" : AutoSborToolPanel.editablePrice(AutoSborToolPanel.set().lIllI1llllIII1(n))) : (!I11I11lIIIl11l.lIIl11l111lIIl1ll(ilI1ll11lI1IlI11l1I1l11l1) && I11I11lIIIl11l.l1IIl11lI(ilI1ll11lI1IlI11l1I1l11l1) ? String.valueOf(Math.round(AutoSborToolPanel.set().lll111IIIlI1Il1l1Ill1Il1l(n) * 100.0f)) : String.valueOf(AutoSborToolPanel.set().l111IlI1IIIl11I1II1l1l(n)));
        this.focus(null);
        TextBox ill11II1Il1IIlI1Il = this.editInput();
        ill11II1Il1IIlI1Il.setText(string2);
        ill11II1Il1IIlI1Il.llIl1l1lII1IllIIlI1(string2.length());
        ill11II1Il1IIlI1Il.I1lIl1II11ll111l1lI1Il(true);
    }

    private void markDirty() {
        II1Il11l111II11IIl.l1I1IlllIlI().lIIll1llIll11I11Il().llI1llllIllIlll1l1lI11lIIIl();
    }

    private static String shortNumber(long tracers, long l2) {
        return BigDecimal.valueOf(tracers).divide(BigDecimal.valueOf(l2), 2, RoundingMode.DOWN).stripTrailingZeros().toPlainString();
    }

    private void stepPrice(int n, boolean bl) {
        int n2 = this.selectedSlot;
        if (n2 < 0 || AutoSborToolPanel.set().ChatReceiveEvent(n2)) {
            return;
        }
        this.snapshot("price:" + n2);
        long tracers = AutoSborToolPanel.set().lIllI1llllIII1(n2);
        long l2 = AutoSborToolPanel.priceStep(tracers, n > 0) * (long)(bl ? 10 : 1);
        AutoSborToolPanel.set().IllI1l1l1(n2, Math.max(0L, tracers + (long)n * l2));
        this.markDirty();
    }

    @Override
    public boolean onMouseClicked(double range, double d2, ll1111Il1l1l1lII111 ll1111Il1l1l1lII1112) {
        int n;
        if (this.editKey != null) {
            MojangApi l11lIlIIll1III12;
            MojangApi l11lIlIIll1III13 = l11lIlIIll1III12 = KEY_PRICE.equals(this.editKey) ? this.priceField : this.amountBox;
            if (!AutoSborToolPanel.hit(l11lIlIIll1III12, range, d2)) {
                this.commitEdit();
            }
        }
        if (AutoSborToolPanel.hit(this.searchField, range, d2)) {
            this.focus(this.searchInput());
            II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
            return true;
        }
        if (AutoSborToolPanel.hit(this.nameField, range, d2)) {
            this.focus(this.nameInput());
            II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
            return true;
        }
        this.focus(null);
        if (!AutoSborToolPanel.hit(this.mainHeaderBounds(), range, d2)) {
            return false;
        }
        for (n = 0; n < SERVERS.length; ++n) {
            if (!AutoSborToolPanel.hit(this.serverHits[n], range, d2)) continue;
            this.mark("server:" + n);
            this.selectServer(n);
            II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
            return true;
        }
        if (AutoSborToolPanel.hit(this.catalogView, range, d2)) {
            for (ItemHit itemHit : this.itemHits) {
                if (!itemHit.bounds().contains(range, d2)) continue;
                if (ll1111Il1l1l1lII1112 == ll1111Il1l1l1lII111.vZ) {
                    this.mark("cat:" + this.catalogItems.indexOf(itemHit.item()));
                    this.beginPress(itemHit.item(), -1, range, d2);
                } else if (ll1111Il1l1l1lII1112 == ll1111Il1l1l1lII111.wa) {
                    this.removeAll(itemHit.item());
                    II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(true);
                }
                return true;
            }
            return true;
        }
        n = this.slotAt(range, d2);
        if (n >= 0) {
            this.mark("slotp:" + n);
            switch (ll1111Il1l1l1lII1112) {
                case vZ: {
                    this.beginPress(null, n, range, d2);
                    break;
                }
                case wa: {
                    this.removeSlot(n);
                    II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(true);
                    break;
                }
                case wb: {
                    if (AutoSborToolPanel.set().ChatReceiveEvent(n)) break;
                    this.duplicateSlot(n);
                    II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
                    break;
                }
            }
            return true;
        }
        if (AutoSborToolPanel.hit(this.presetView, range, d2)) {
            for (PresetHit presetHit : this.presetHits) {
                if (!presetHit.bounds().contains(range, d2)) continue;
                if (presetHit.delete().contains(range, d2) || ll1111Il1l1l1lII1112 == ll1111Il1l1l1lII111.wa) {
                    this.deletePreset(presetHit.preset());
                    II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(true);
                } else if (ll1111Il1l1l1lII1112 == ll1111Il1l1l1lII111.vZ) {
                    this.loadPreset(presetHit.preset());
                    II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
                }
                return true;
            }
            return true;
        }
        if (ll1111Il1l1l1lII1112 != ll1111Il1l1l1lII111.vZ) {
            return true;
        }
        if (AutoSborToolPanel.hit(this.startButton, range, d2)) {
            this.pressButton("start", range, d2);
            this.commitEdit();
            AutoSborToolPanel.module().toggle();
            II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
            return true;
        }
        if (AutoSborToolPanel.hit(this.priceField, range, d2)) {
            if (!KEY_PRICE.equals(this.editKey)) {
                this.startEdit(KEY_PRICE);
            }
            II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
            return true;
        }
        if (AutoSborToolPanel.hit(this.amountBox, range, d2)) {
            if (!KEY_AMOUNT.equals(this.editKey)) {
                this.startEdit(KEY_AMOUNT);
            }
            II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
            return true;
        }
        if (AutoSborToolPanel.hit(this.sliderTrack, range, d2)) {
            this.sliderDragging = true;
            this.setFromSlider(range);
            return true;
        }
        if (AutoSborToolPanel.hit(this.captureButton, range, d2)) {
            this.pressButton("capture", range, d2);
            this.captureInventory();
            II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
            return true;
        }
        if (AutoSborToolPanel.hit(this.clearButton, range, d2)) {
            this.pressButton("clear", range, d2);
            this.clearSet();
            II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(true);
            return true;
        }
        if (AutoSborToolPanel.hit(this.createButton, range, d2)) {
            this.pressButton("create", range, d2);
            this.savePreset();
            II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
            return true;
        }
        return true;
    }

    private void selectServer(int n) {
        if (n < 0 || n >= SERVERS.length || SERVERS[n].equals(AutoSborToolPanel.module().II1l11111IlI1I1lIIl11III())) {
            return;
        }
        this.commitEdit();
        AutoSborToolPanel.module().IIII1II1IllI1II11111Ill11llIl().set(SERVERS[n]);
        this.selectedSlot = -1;
        this.undo.clear();
        this.lastUndoKey = null;
        this.catalogScroll.reset();
        this.presetScroll.reset();
        this.catalogSignature = "";
        this.refreshPresets();
        this.changed();
    }

    private void iconButton(Animation ilIlll1llI1I11l11l111I1l1, ZenithStyle zenithStyle, String string, MojangApi l11lIlIIll1III12, MenuGlyph menuGlyph, int n, boolean bl, int n2, int n3, float f) {
        boolean bl2 = this.button(ilIlll1llI1I11l11l111I1l1, zenithStyle, string, l11lIlIIll1III12, null, "", n, bl, n2, n3, f);
        float f2 = this.hot("guides:" + string, bl2);
        Color i1111IIl1ll1l111lIIl111lIl = !bl ? zenithStyle.getTextTertiary().lI11lIl11Il11111llll() : (n == 2 ? DANGER.IllI1l1l1(Color.Sa, 0.2f * f2) : zenithStyle.getTextSecondary().lI11lIl11Il11111llll().IllI1l1l1(zenithStyle.getTextEnable().lI11lIl11Il11111llll(), f2));
        menuGlyph.draw(ilIlll1llI1I11l11l111I1l1, l11lIlIIll1III12.WeatherRenderer() + (l11lIlIIll1III12.width() - 6.0f) / 2.0f, l11lIlIIll1III12.WeatherPresets() + (l11lIlIIll1III12.height() - 6.0f) / 2.0f, i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll(f));
    }

    private static String editablePrice(long tracers) {
        String string = AutoSborToolPanel.formatPrice(tracers);
        Long l2 = AutoSborToolPanel.parseAmount(string);
        return l2 != null && l2 == tracers ? string : String.valueOf(tracers);
    }

    private void renderSaveRow(Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, float f, float f2, float f3, float f4, ZenithStyle zenithStyle) {
        float f5 = 17.0f;
        this.clearButton = new MojangApi(f + f3 - f5, f2, f5, f5);
        String string = AutoSborToolPanel.t("gui.tools.inv.capture");
        float f6 = Fonts.NEW_MEDIUM.getFont(4.8f).width(string) + 6.0f + 4.0f + 14.0f;
        this.captureButton = new MojangApi(this.clearButton.WeatherRenderer() - 3.0f - f6, f2, f6, 17.0f);
        this.nameField = new MojangApi(f, f2, this.captureButton.WeatherRenderer() - 3.0f - f, 17.0f);
        this.field(ilIlll1llI1I11l11l111I1l1, n, n2, "name", this.nameField, this.nameInput(), MenuGlyph.CONFIGS, f4, zenithStyle);
        boolean bl = AutoSborToolPanel.set().isEmpty();
        this.button(ilIlll1llI1I11l11l111I1l1, zenithStyle, "capture", this.captureButton, MenuGlyph.STORAGE, string, 0, true, n, n2, f4);
        this.iconButton(ilIlll1llI1I11l11l111I1l1, zenithStyle, "clear", this.clearButton, MenuGlyph.CLOSE, 2, !bl, n, n2, f4);
        if (bl) {
            this.clearButton = null;
        }
    }

    private void beginPress(ItemFilter ilI1ll11lI1IlI11l1I1l11l1, int n, double range, double d2) {
        this.pressedItem = ilI1ll11lI1IlI11l1I1l11l1;
        this.pressedSlot = n;
        this.pressX = range;
        this.pressY = d2;
        this.dragging = false;
    }

    private void renderAmountRow(Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, float f, float f2, float f3, float f4, ZenithStyle zenithStyle) {
        float f5;
        Object object;
        float f6;
        AutoSborToolPanel.card(ilIlll1llI1I11l11l111I1l1, zenithStyle, f, f2, f3, 22.0f, 0.0f, f4);
        Color i1111IIl1ll1l111lIIl111lIl = zenithStyle.getPrimaryColor().lI11lIl11Il11111llll();
        int n3 = this.selectedSlot;
        ItemFilter ilI1ll11lI1IlI11l1I1l11l1 = n3 >= 0 ? AutoSborToolPanel.set().RenderScreenEvent(n3) : null;
        boolean bl2 = ilI1ll11lI1IlI11l1I1l11l1 != null && !ilI1ll11lI1IlI11l1I1l11l1.ClientTickEvent().isEmpty();
        boolean bl3 = bl2 && !I11I11lIIIl11l.lIIl11l111lIIl1ll(ilI1ll11lI1IlI11l1I1l11l1) && I11I11lIIIl11l.l1IIl11lI(ilI1ll11lI1IlI11l1I1l11l1);
        boolean bl4 = bl2 && (bl3 || I11I11lIIIl11l.lIIl11l111lIIl1ll(ilI1ll11lI1IlI11l1I1l11l1));
        Font font = Fonts.NEW_MEDIUM.getFont(4.8f);
        String string = AutoSborToolPanel.t(bl3 ? "gui.tools.inv.durability" : "gui.tools.inv.amount");
        float f7 = Math.min(52.0f, font.width(string));
        ilIlll1llI1I11l11l111I1l1.drawText(font, font.clip(string, 52.0f), f + 6.0f, f2 + (22.0f - font.height()) / 2.0f, (bl4 ? zenithStyle.getTextSecondary() : zenithStyle.getTextTertiary()).lI11lIl11Il11111llll().I1lllIIlIlll(f4));
        float f8 = 26.0f;
        this.amountBox = new MojangApi(f + f3 - 4.0f - f8, f2 + 4.0f, f8, 14.0f);
        if (bl3) {
            int bl = Math.round(AutoSborToolPanel.set().lll111IIIlI1Il1l1Ill1Il1l(n3) * 100.0f);
            f6 = (float)bl / 100.0f;
            object = bl + "%";
        } else if (bl4) {
            int n4 = I11I11lIIIl11l.l1lll11l1l(ilI1ll11lI1IlI11l1I1l11l1);
            int n5 = AutoSborToolPanel.set().l111IlI1IIIl11I1II1l1l(n3);
            f6 = n4 <= 1 ? 1.0f : ((float)n5 - 1.0f) / ((float)n4 - 1.0f);
            object = String.valueOf(n5);
        } else {
            f6 = 0.0f;
            object = bl2 ? "1" : "\u2014";
        }
        boolean bl = KEY_AMOUNT.equals(this.editKey);
        org.zenith.utility.render.display.base.II1Il11l111II11IIl iI1Il11l111II11IIl = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(CARD_ROUND);
        float f9 = this.hot("amount:edit", bl);
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(this.amountBox.WeatherRenderer(), this.amountBox.WeatherPresets(), this.amountBox.width(), this.amountBox.height(), iI1Il11l111II11IIl, zenithStyle.getPanelLeftBackground().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
        ilIlll1llI1I11l11l111I1l1.drawRoundedBorder(this.amountBox.WeatherRenderer(), this.amountBox.WeatherPresets(), this.amountBox.width(), this.amountBox.height(), 0.2f + f9 * 0.15f, iI1Il11l111II11IIl, zenithStyle.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(2.0f).IllI1l1l1(i1111IIl1ll1l111lIIl111lIl.CosmeticsCatalog(0.7f), f9).I1lllIIlIlll(f4));
        Font font2 = Fonts.NEW_MEDIUM.getFont(4.7f);
        if (bl) {
            TextBox ill11II1Il1IIlI1Il = this.editInput();
            ill11II1Il1IIlI1Il.II1Il11l111II11IIl(font2);
            ill11II1Il1IIlI1Il.setWidth(this.amountBox.width() - 4.0f);
            f5 = Math.min(this.amountBox.width() - 4.0f, font2.width(ill11II1Il1IIlI1Il.getText()));
            ill11II1Il1IIlI1Il.II1Il11l111II11IIl(ilIlll1llI1I11l11l111I1l1, this.amountBox.WeatherRenderer() + (this.amountBox.width() - f5) / 2.0f, this.amountBox.WeatherPresets() + (this.amountBox.height() - font2.height()) / 2.0f, zenithStyle.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(f4), zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
        } else {
            float f10 = this.since("count:" + n3, 260L);
            Color i1111IIl1ll1l111lIIl111lIl2 = (bl4 ? zenithStyle.getTextEnable().lI11lIl11Il11111llll() : zenithStyle.getTextTertiary().lI11lIl11Il11111llll()).IllI1l1l1(i1111IIl1ll1l111lIIl111lIl, (1.0f - f10) * 0.8f);
            ilIlll1llI1I11l11l111I1l1.drawText(font2, (String)object, this.amountBox.WeatherRenderer() + (this.amountBox.width() - font2.width((String)object)) / 2.0f, this.amountBox.WeatherPresets() + (this.amountBox.height() - font2.height()) / 2.0f - (float)Math.sin((double)f10 * Math.PI) * 0.9f, i1111IIl1ll1l111lIIl111lIl2.I1lllIIlIlll(f4));
        }
        if (!bl4) {
            this.amountBox = null;
            this.sliderSlot = -2;
        }
        float f11 = f + 6.0f + f7 + 8.0f;
        f5 = f + f3 - 4.0f - f8 - 8.0f - f11;
        float f12 = f2 + 11.0f;
        this.sliderTrack = bl4 ? new MojangApi(f11 - 3.0f, f12 - 5.0f, f5 + 6.0f, 10.0f) : null;
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f11, f12 - 1.0f, f5, 2.0f, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.0f), zenithStyle.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
        if (bl4) {
            if (this.sliderSlot != n3) {
                this.sliderSlot = n3;
                this.sliderShown = f6;
            } else {
                this.sliderShown += (f6 - this.sliderShown) * (this.sliderDragging ? 0.6f : 0.22f);
            }
            float f13 = f5 * Math.clamp(this.sliderShown, 0.0f, 1.0f);
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f11, f12 - 1.0f, Math.max(2.0f, f13), 2.0f, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.0f), i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll(f4));
            float f14 = this.hot("slider", this.sliderDragging || this.sliderTrack.contains(n, n2));
            float f15 = this.hot("slider:grab", this.sliderDragging);
            float f16 = 5.0f + f14 + f15 * 1.2f;
            if (f15 > 0.01f) {
                float f17 = f16 + 4.0f * f15;
                ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f11 + f13 - f17 / 2.0f, f12 - f17 / 2.0f, f17, f17, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(f17 / 2.0f), i1111IIl1ll1l111lIIl111lIl.CosmeticsCatalog(0.25f * f15).I1lllIIlIlll(f4));
            }
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f11 + f13 - f16 / 2.0f, f12 - f16 / 2.0f, f16, f16, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(f16 / 2.0f), zenithStyle.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
        }
    }

    @Override
    public boolean charTyped(char c, int n) {
        if (this.editKey != null) {
            this.editInput().charTyped(c, n);
            return true;
        }
        if (this.searchInput().isSelected() && this.searchInput().charTyped(c, n)) {
            this.refreshCatalog();
            return true;
        }
        if (this.nameInput().isSelected() && this.nameInput().charTyped(c, n)) {
            return true;
        }
        return super.charTyped(c, n);
    }

    private void captureInventory() {
        if (AutoSborToolPanel.GC.player == null) {
            I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI(AutoSborToolPanel.t("gui.tools.inv.capture.noPlayer"));
            return;
        }
        this.commitEdit();
        this.snapshot(null);
        AutoSbor.l1I1IlllIlI l1I1IlllIlI2 = AutoSborToolPanel.module().I11l1I1l1I();
        this.selectedSlot = -1;
        if (l1I1IlllIlI2.ll1IIIl1I1II() == 0) {
            this.undo.pop().run();
            this.changed();
            I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI(AutoSborToolPanel.t("gui.tools.inv.capture.none"));
            return;
        }
        this.markAllPlaced();
        this.changed();
        Object object = AutoSborToolPanel.t("gui.tools.inv.capture.done").replace("{count}", String.valueOf(l1I1IlllIlI2.ll1IIIl1I1II()));
        int n = l1I1IlllIlI2.l1IIII11lII1lI1l1II111lIl1() + l1I1IlllIlI2.l11IlIlIII11I1l1ll1();
        if (n > 0) {
            object = (String)object + " " + AutoSborToolPanel.t("gui.tools.inv.capture.missed").replace("{count}", String.valueOf(n));
        }
        I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III((String)object);
    }

    private TextBox nameInput() {
        if (this.nameInput == null) {
            this.nameInput = new TextBox(new Vector2f(0.0f, 0.0f), Fonts.NEW_MEDIUM.getFont(4.6f), AutoSborToolPanel.t("gui.tools.inv.setName.hint"), 32.0f);
        }
        return this.nameInput;
    }

    private static void scrollbar(Animation ilIlll1llI1I11l11l111I1l1, float f, float f2, float f3, float f4, float f5, float f6, float f7, ZenithStyle zenithStyle) {
        if (f4 <= f5 + 0.5f) {
            return;
        }
        float f8 = Math.max(12.0f, f3 * f5 / f4);
        float f9 = f2 + (f3 - f8) * (f6 / (f4 - f5));
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f, f9, 1.5f, f8, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(0.75f), zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f7 * 0.6f));
    }

    private void cancelEdit() {
        this.editKey = null;
        this.editInput().I1lIl1II11ll111l1lI1Il(false);
    }

    private void removeAll(ItemFilter ilI1ll11lI1IlI11l1I1l11l1) {
        if (!this.inSetCounts.containsKey(ilI1ll11lI1IlI11l1I1l11l1)) {
            return;
        }
        this.snapshot(null);
        for (int i = 0; i < 36; ++i) {
            if (AutoSborToolPanel.set().RenderScreenEvent(i) != ilI1ll11lI1IlI11l1I1l11l1) continue;
            this.ghost(i, 0L);
            AutoSborToolPanel.set().PacketEvent(i);
        }
        this.changed();
    }

    private static int __aetherealVaultGate() {
        return 23070;
    }

    @Override
    protected float asideWidth() {
        return 0.0f;
    }

    static Long parseAmount(String string) {
        int n;
        int n2;
        if (string == null) {
            return null;
        }
        String string2 = string.trim().toLowerCase(Locale.ROOT).replace(" ", "").replace("_", "").replace("\u00a0", "");
        if (string2.isEmpty()) {
            return null;
        }
        long tracers = 1L;
        String[][] stringArrayArray = new String[][]{{"\u043a\u043a\u043a", "kkk", "\u043c\u043b\u0440\u0434", "b"}, {"\u043a\u043a", "kk", "\u043c\u043b\u043d", "m", "\u043c"}, {"\u043a", "k", "\u0442", "\u0442\u044b\u0441"}};
        long[] lArray = new long[]{1000000000L, 1000000L, 1000L};
        block2: for (n2 = 0; n2 < stringArrayArray.length; ++n2) {
            for (String string3 : stringArrayArray[n2]) {
                if (!string2.endsWith(string3) || string2.length() <= string3.length()) continue;
                tracers = lArray[n2];
                string2 = string2.substring(0, string2.length() - string3.length());
                break block2;
            }
        }
        if ((n2 = string2.length() - string2.replace(",", "").length()) + (n = string2.length() - string2.replace(".", "").length()) > 1) {
            string2 = string2.replace(",", "").replace(".", "");
        } else if (n2 == 1) {
            int n3 = string2.indexOf(44);
            string2 = tracers == 1L && string2.length() - n3 - 1 == 3 ? string2.replace(",", "") : string2.replace(',', '.');
        } else if (n == 1 && tracers == 1L && string2.length() - string2.indexOf(46) - 1 == 3) {
            string2 = string2.replace(".", "");
        }
        try {
            BigDecimal bigDecimal = new BigDecimal(string2).multiply(BigDecimal.valueOf(tracers));
            if (bigDecimal.signum() < 0 || bigDecimal.compareTo(BigDecimal.valueOf(Long.MAX_VALUE)) > 0) {
                return null;
            }
            return bigDecimal.setScale(0, RoundingMode.HALF_UP).longValueExact();
        }
        catch (ArithmeticException | NumberFormatException runtimeException) {
            return null;
        }
    }

    private static boolean hit(MojangApi l11lIlIIll1III12, double range, double d2) {
        return l11lIlIIll1III12 != null && l11lIlIIll1III12.contains(range, d2);
    }

    @Override
    public boolean onMouseDragged(double range, double d2, int n, double d3, double d4) {
        if (this.sliderDragging) {
            this.setFromSlider(range);
            return true;
        }
        if (this.pressedItem != null || this.pressedSlot >= 0) {
            if (!this.dragging && Math.hypot(range - this.pressX, d2 - this.pressY) >= 3.0) {
                boolean bl = this.dragging = this.pressedItem != null || !AutoSborToolPanel.set().ChatReceiveEvent(this.pressedSlot);
                if (this.dragging) {
                    this.mark("drag");
                }
            }
            return true;
        }
        return super.onMouseDragged(range, d2, n, d3, d4);
    }

    private TextBox searchInput() {
        if (this.searchInput == null) {
            this.searchInput = new TextBox(new Vector2f(0.0f, 0.0f), Fonts.NEW_MEDIUM.getFont(4.6f), AutoSborToolPanel.t("gui.tools.inv.search.short"), 32.0f);
        }
        return this.searchInput;
    }

    private void undo() {
        if (this.undo.isEmpty()) {
            I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III(AutoSborToolPanel.t("gui.tools.inv.undo.none"));
            return;
        }
        this.undo.pop().run();
        this.lastUndoKey = null;
        if (this.selectedSlot >= 0 && AutoSborToolPanel.set().ChatReceiveEvent(this.selectedSlot)) {
            this.selectedSlot = -1;
        }
        this.markAllPlaced();
        this.changed();
        II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
    }

    private void ghost(int n, long tracers) {
        ItemFilter ilI1ll11lI1IlI11l1I1l11l1 = AutoSborToolPanel.set().RenderScreenEvent(n);
        if (ilI1ll11lI1IlI11l1I1l11l1 == null || ilI1ll11lI1IlI11l1I1l11l1.ClientTickEvent().isEmpty()) {
            return;
        }
        this.ghosts[n] = ilI1ll11lI1IlI11l1I1l11l1.ClientTickEvent();
        this.ghostDelays[n] = tracers;
        this.mark("ghost:" + n);
    }

    @Override
    public boolean onMouseReleased(double range, double d2, ll1111Il1l1l1lII111 ll1111Il1l1l1lII1112) {
        if (ll1111Il1l1l1lII1112 == ll1111Il1l1l1lII111.vZ && this.sliderDragging) {
            this.sliderDragging = false;
            return true;
        }
        if (ll1111Il1l1l1lII1112 == ll1111Il1l1l1lII111.vZ && (this.pressedItem != null || this.pressedSlot >= 0)) {
            ItemFilter ilI1ll11lI1IlI11l1I1l11l1 = this.pressedItem;
            int n = this.pressedSlot;
            boolean bl = this.dragging;
            this.resetPress();
            int n2 = this.slotAt(range, d2);
            if (!bl) {
                if (ilI1ll11lI1IlI11l1I1l11l1 != null) {
                    this.place(ilI1ll11lI1IlI11l1I1l11l1);
                } else {
                    this.selectSlot(this.selectedSlot == n ? -1 : n);
                }
                II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
            } else if (ilI1ll11lI1IlI11l1I1l11l1 != null) {
                if (n2 >= 0) {
                    this.placeAt(n2, ilI1ll11lI1IlI11l1I1l11l1);
                    II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
                }
            } else if (n2 < 0) {
                this.removeSlot(n);
                if (this.selectedSlot == n) {
                    this.selectedSlot = -1;
                }
                II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(true);
            } else if (n2 != n) {
                this.moveSlot(n, n2, I1111lII1IIl1Il1I1lIIIlI11llI.llIlIlllII1llIlII11lll1II1llI1());
                II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
            }
            return true;
        }
        return super.onMouseReleased(range, d2, ll1111Il1l1l1lII1112);
    }

    private void pushUndo(Runnable runnable) {
        this.undo.push(runnable);
        while (this.undo.size() > 40) {
            this.undo.removeLast();
        }
    }

    @Override
    public float extraWidth() {
        return 0.0f;
    }

    private void stepAmount(int n, boolean bl) {
        int n2 = this.selectedSlot;
        if (n2 < 0 || AutoSborToolPanel.set().ChatReceiveEvent(n2)) {
            return;
        }
        ItemFilter ilI1ll11lI1IlI11l1I1l11l1 = AutoSborToolPanel.set().RenderScreenEvent(n2);
        this.snapshot("step:" + n2);
        if (!I11I11lIIIl11l.lIIl11l111lIIl1ll(ilI1ll11lI1IlI11l1I1l11l1) && I11I11lIIIl11l.l1IIl11lI(ilI1ll11lI1IlI11l1I1l11l1)) {
            AutoSborToolPanel.set().MojangApi(n2, AutoSborToolPanel.set().lll111IIIlI1Il1l1Ill1Il1l(n2) + (float)n * (bl ? 0.1f : 0.05f));
        } else {
            AutoSborToolPanel.set().JsonFileUtils(n2, AutoSborToolPanel.set().l111IlI1IIIl11I1II1l1l(n2) + n * (bl ? 10 : 1));
            this.mark("count:" + n2);
        }
        this.markDirty();
    }

    private static float rise(float f) {
        return (1.0f - f) * 7.0f;
    }

    private String inputName() {
        String string = this.nameInput().getText();
        return string == null ? "" : string.trim();
    }

    private void changed() {
        this.haveAt = 0L;
        this.refreshSetCounts();
        this.markDirty();
    }

    @Override
    public boolean hasHeaderSearch() {
        return false;
    }

    @Override
    public void render(Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, float f, float f2, float f3) {
        this.panelTop = f3;
        Arrays.fill(this.slotBounds, null);
        Arrays.fill(this.serverHits, null);
        this.itemHits.clear();
        this.presetHits.clear();
        this.catalogView = null;
        this.presetView = null;
        this.searchField = null;
        this.nameField = null;
        this.priceField = null;
        this.amountBox = null;
        this.sliderTrack = null;
        this.startButton = null;
        this.createButton = null;
        this.captureButton = null;
        this.clearButton = null;
        if ((this.pressedItem != null || this.pressedSlot >= 0 || this.sliderDragging) && GC.getWindow() != null && GLFW.glfwGetMouseButton((long)GC.getWindow().getHandle(), (int)0) != 1) {
            this.resetPress();
            this.sliderDragging = false;
        }
        super.render(ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3);
    }

    private void renderSlotBar(Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, float f, float f2, float f3, float f4, ZenithStyle zenithStyle) {
        MojangApi l11lIlIIll1III12;
        Color i1111IIl1ll1l111lIIl111lIl = zenithStyle.getPrimaryColor().lI11lIl11Il11111llll();
        int n3 = this.selectedSlot;
        ItemFilter ilI1ll11lI1IlI11l1I1l11l1 = n3 >= 0 ? AutoSborToolPanel.set().RenderScreenEvent(n3) : null;
        boolean bl = ilI1ll11lI1IlI11l1I1l11l1 != null && !ilI1ll11lI1IlI11l1I1l11l1.ClientTickEvent().isEmpty();
        Font font = Fonts.NEW_MEDIUM.getFont(5.0f);
        if (!bl) {
            this.renderSetSummary(ilIlll1llI1I11l11l111I1l1, f, f2, f3, f4, zenithStyle, n3, font);
            return;
        }
        AutoSborToolPanel.accentCard(ilIlll1llI1I11l11l111I1l1, zenithStyle, f, f2, f3, 28.0f, 0.0f, f4, i1111IIl1ll1l111lIIl111lIl, 0.3f);
        float f5 = 20.0f;
        AutoSborToolPanel.tile(ilIlll1llI1I11l11l111I1l1, zenithStyle, f + 4.0f, f2 + 4.0f, f5, i1111IIl1ll1l111lIIl111lIl, 0.45f, f4);
        float f6 = this.since("place:" + n3, 380L);
        float f7 = AutoSborToolPanel.backOut(this.since("select", 320L));
        float f8 = 13.0f * f7 * (1.0f + (float)Math.sin((double)f6 * Math.PI) * 0.12f);
        this.drawItem(ilIlll1llI1I11l11l111I1l1, ilI1ll11lI1IlI11l1I1l11l1.ClientTickEvent(), f + 4.0f + (f5 - f8) / 2.0f, f2 + 4.0f + (f5 - f8) / 2.0f, f8, f4);
        float f9 = 62.0f;
        float f10 = 16.0f;
        this.priceField = l11lIlIIll1III12 = new MojangApi(f + f3 - 6.0f - f9, f2 + (28.0f - f10) / 2.0f, f9, f10);
        Font font2 = Fonts.NEW_MEDIUM.getFont(3.9f);
        float f11 = font2.height() + 3.6f;
        float f12 = AutoSborToolPanel.easeOut(this.since("select", 280L));
        float f13 = f4 * (0.2f + 0.8f * f12);
        float f14 = f + 4.0f + f5 + 6.0f + (1.0f - f12) * 5.0f;
        float f15 = l11lIlIIll1III12.WeatherRenderer() - 6.0f - f14;
        float f16 = f2 + (28.0f - (font.height() + 2.5f + f11)) / 2.0f;
        ilIlll1llI1I11l11l111I1l1.drawText(font, font.clip(AutoSborToolPanel.nameOf(ilI1ll11lI1IlI11l1I1l11l1), f15), f14, f16, zenithStyle.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(f13));
        float f17 = f16 + font.height() + 2.5f;
        int n4 = AutoSborToolPanel.set().l111IlI1IIIl11I1II1l1l(n3);
        int n5 = this.haveCounts[n3];
        float f18 = f14 + AutoSborToolPanel.pill(ilIlll1llI1I11l11l111I1l1, font2, f14, f17, AutoSborToolPanel.t("gui.tools.inv.slot") + " " + (n3 + 1), zenithStyle.getTextSecondary().lI11lIl11Il11111llll(), f13) + 3.0f;
        AutoSborToolPanel.pill(ilIlll1llI1I11l11l111I1l1, font2, f18, f17, AutoSborToolPanel.t("gui.tools.inv.have") + " " + n5 + " / " + n4, n5 >= n4 ? OK : (n5 > 0 ? WARN : zenithStyle.getTextTertiary().lI11lIl11Il11111llll()), f13);
        boolean bl2 = KEY_PRICE.equals(this.editKey);
        float f19 = this.hot(KEY_PRICE, l11lIlIIll1III12.contains(n, n2));
        float f20 = this.hot("price:edit", bl2);
        org.zenith.utility.render.display.base.II1Il11l111II11IIl iI1Il11l111II11IIl = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(CARD_ROUND);
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(l11lIlIIll1III12.WeatherRenderer(), l11lIlIIll1III12.WeatherPresets(), f9, f10, iI1Il11l111II11IIl, zenithStyle.getPanelLeftBackground().lI11lIl11Il11111llll().IllI1l1l1(zenithStyle.getDisableActiveBg().lI11lIl11Il11111llll(), f19 * 0.5f).I1lllIIlIlll(f4));
        ilIlll1llI1I11l11l111I1l1.drawRoundedBorder(l11lIlIIll1III12.WeatherRenderer(), l11lIlIIll1III12.WeatherPresets(), f9, f10, 0.2f + f20 * 0.15f, iI1Il11l111II11IIl, zenithStyle.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(2.0f + f19 * 2.0f).IllI1l1l1(i1111IIl1ll1l111lIIl111lIl.CosmeticsCatalog(0.7f), f20).I1lllIIlIlll(f4));
        Font font3 = Fonts.NEW_MEDIUM.getFont(4.6f);
        Font font4 = Fonts.NEW_REGULAR.getFont(4.4f);
        float f21 = l11lIlIIll1III12.WeatherPresets() + (f10 - font3.height()) / 2.0f;
        if (bl2) {
            TextBox ill11II1Il1IIlI1Il = this.editInput();
            ill11II1Il1IIlI1Il.II1Il11l111II11IIl(font3);
            ill11II1Il1IIlI1Il.setWidth(f9 - 10.0f);
            ill11II1Il1IIlI1Il.II1Il11l111II11IIl(ilIlll1llI1I11l11l111I1l1, l11lIlIIll1III12.WeatherRenderer() + 5.0f, f21, zenithStyle.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(f4), zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
            return;
        }
        long tracers = AutoSborToolPanel.set().lIllI1llllIII1(n3);
        if (tracers <= 0L) {
            String string = AutoSborToolPanel.t("gui.tools.inv.price.anyLong");
            ilIlll1llI1I11l11l111I1l1.drawText(font4, font4.clip(string, f9 - 10.0f), l11lIlIIll1III12.WeatherRenderer() + (f9 - Math.min(f9 - 10.0f, font4.width(string))) / 2.0f, l11lIlIIll1III12.WeatherPresets() + (f10 - font4.height()) / 2.0f, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
        } else {
            String string = AutoSborToolPanel.t("gui.tools.inv.toBuy.upTo") + " ";
            String string2 = AutoSborToolPanel.formatPrice(tracers);
            float f22 = font4.width(string) + font3.width(string2);
            float f23 = l11lIlIIll1III12.WeatherRenderer() + (f9 - Math.min(f9 - 10.0f, f22)) / 2.0f;
            ilIlll1llI1I11l11l111I1l1.drawText(font4, string, f23, l11lIlIIll1III12.WeatherPresets() + (f10 - font4.height()) / 2.0f, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
            ilIlll1llI1I11l11l111I1l1.drawText(font3, font3.clip(string2, f9 - 10.0f - font4.width(string)), f23 + font4.width(string), f21, zenithStyle.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
        }
    }

    private float gridWidth() {
        return 9.0f * this.slotSize() + 20.0f;
    }

    private void drawGhost(Animation ilIlll1llI1I11l11l111I1l1, int n, MojangApi l11lIlIIll1III12, float f, float f2) {
        ItemStack itemStack = this.ghosts[n];
        if (itemStack == null) {
            return;
        }
        float f3 = this.delayed("ghost:" + n, this.ghostDelays[n], 260L);
        if (f3 >= 1.0f) {
            this.ghosts[n] = null;
            return;
        }
        float f4 = 1.0f - AutoSborToolPanel.easeOut(f3);
        float f5 = f * 0.55f * (0.4f + 0.6f * f4);
        this.drawItem(ilIlll1llI1I11l11l111I1l1, itemStack, l11lIlIIll1III12.WeatherRenderer() + (f - f5) / 2.0f, l11lIlIIll1III12.WeatherPresets() + (f - f5) / 2.0f + (1.0f - f4) * 2.0f, f5, f2 * f4);
    }

    private TextBox editInput() {
        if (this.editInput == null) {
            this.editInput = new TextBox(new Vector2f(0.0f, 0.0f), Fonts.NEW_MEDIUM.getFont(4.6f), "", 40.0f);
            this.editInput.setMaxLength(16);
        }
        return this.editInput;
    }

    static {
        __avt = AutoSborToolPanel.__aetherealVaultGate();
        SERVERS = new String[]{"Funtime 1.21", "HolyWorld"};
        SERVER_SHORT = new String[]{"FT", "HW"};
        GROUP_KEYS = new String[]{"gui.tools.inv.group.talismans", "gui.tools.inv.group.spheres", "gui.tools.inv.group.potions", "gui.tools.inv.group.arrows", "gui.tools.inv.group.consumables", "gui.tools.inv.group.equipment", "gui.tools.inv.group.vanilla"};
    }

    private void focus(TextBox ill11II1Il1IIlI1Il) {
        this.searchInput().I1lIl1II11ll111l1lI1Il(ill11II1Il1IIlI1Il == this.searchInput);
        this.nameInput().I1lIl1II11ll111l1lI1Il(ill11II1Il1IIlI1Il == this.nameInput);
    }

    static String formatPrice(long tracers) {
        if (tracers >= 1000000000L) {
            return AutoSborToolPanel.shortNumber(tracers, 1000000000L) + "\u043a\u043a\u043a";
        }
        if (tracers >= 1000000L) {
            return AutoSborToolPanel.shortNumber(tracers, 1000000L) + "\u043a\u043a";
        }
        if (tracers >= 1000L) {
            return AutoSborToolPanel.shortNumber(tracers, 1000L) + "\u043a";
        }
        return String.valueOf(Math.max(0L, tracers));
    }

    private void placeAt(int n, ItemFilter ilI1ll11lI1IlI11l1I1l11l1) {
        this.commitEdit();
        this.snapshot(null);
        AutoSborToolPanel.set().II1Il11l111II11IIl(n, ilI1ll11lI1IlI11l1I1l11l1);
        this.mark("place:" + n);
        this.ghosts[n] = null;
        if (n != this.selectedSlot) {
            this.mark("select");
        }
        this.selectedSlot = n;
        this.changed();
    }

    private void refreshCatalog() {
        String string = this.catalogQuery();
        this.catalogSignature = AutoSborToolPanel.module().II1l11111IlI1I1lIIl11III() + "|" + string;
        ArrayList<ItemFilter> arrayList = new ArrayList<ItemFilter>();
        for (ItemFilter ilI1ll11lI1IlI11l1I1l11l1 : I11I11lIIIl11l.I11l1l11ll1I1lIll1I1l11Il(AutoSborToolPanel.module().II1l11111IlI1I1lIIl11III())) {
            String string2 = AutoSborToolPanel.nameOf(ilI1ll11lI1IlI11l1I1l11l1);
            if (string2.isBlank() || !string.isEmpty() && !string2.toLowerCase(Locale.ROOT).contains(string)) continue;
            arrayList.add(ilI1ll11lI1IlI11l1I1l11l1);
        }
        arrayList.sort(Comparator.comparingInt(AutoSborToolPanel::groupRank));
        this.catalogItems = arrayList;
        this.catalogScroll.reset();
        this.mark("catalog");
    }

    private void snapshot(String string) {
        long tracers = System.currentTimeMillis();
        if (string != null && string.equals(this.lastUndoKey) && tracers - this.lastUndoAt < 900L) {
            this.lastUndoAt = tracers;
            return;
        }
        JsonObject jsonObject = AutoSborToolPanel.set().save();
        this.pushUndo(() -> AutoSborToolPanel.set().load(jsonObject));
        this.lastUndoKey = string;
        this.lastUndoAt = tracers;
    }

    private void deletePreset(IIII11ll111l1llIlll1l1IllIl11 iIII11ll111l1llIlll1l1IllIl11) {
        if (!AutoSborToolPanel.presets().l1I1IlllIlI(iIII11ll111l1llIlll1l1IllIl11)) {
            return;
        }
        this.pushUndo(() -> {
            AutoSborToolPanel.presets().II1Il11l111II11IIl(iIII11ll111l1llIlll1l1IllIl11);
            this.refreshPresets();
        });
        this.lastUndoKey = null;
        this.markDirty();
        this.refreshPresets();
        I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III(AutoSborToolPanel.t("gui.tools.inv.presets.deleted").replace("{name}", iIII11ll111l1llIlll1l1IllIl11.getName()));
    }

    @Override
    protected float mainWidth() {
        return 380.0f + NLMenuScreen.extraWidth;
    }

    private float enter(int n) {
        return AutoSborToolPanel.easeOut(this.delayed("enter", (long)n * 45L, 340L));
    }

    private void removeSlot(int n) {
        if (n < 0 || AutoSborToolPanel.set().ChatReceiveEvent(n)) {
            return;
        }
        this.commitEdit();
        this.snapshot(null);
        this.ghost(n, 0L);
        AutoSborToolPanel.set().PacketEvent(n);
        this.changed();
    }

    @Override
    public boolean mouseScrolled(double range, double d2, double d3, double d4) {
        int n;
        if (!AutoSborToolPanel.hit(this.mainHeaderBounds(), range, d2)) {
            return false;
        }
        int n2 = d4 > 0.0 ? 1 : (n = d4 < 0.0 ? -1 : 0);
        if (AutoSborToolPanel.hit(this.catalogView, range, d2)) {
            this.catalogScroll.add((float)(-d4) * 24.0f);
            return true;
        }
        if (AutoSborToolPanel.hit(this.presetView, range, d2)) {
            this.presetScroll.add((float)(-d4) * 36.0f);
            return true;
        }
        if (n == 0) {
            return true;
        }
        boolean bl = I1111lII1IIl1Il1I1lIIIlI11llI.II1lIlI1Il();
        int n3 = this.slotAt(range, d2);
        if (n3 >= 0) {
            ItemFilter ilI1ll11lI1IlI11l1I1l11l1 = AutoSborToolPanel.set().RenderScreenEvent(n3);
            if (I11I11lIIIl11l.lIIl11l111lIIl1ll(ilI1ll11lI1IlI11l1I1l11l1)) {
                this.snapshot("wheel:" + n3);
                AutoSborToolPanel.set().JsonFileUtils(n3, AutoSborToolPanel.set().l111IlI1IIIl11I1II1l1l(n3) + n * (bl ? 10 : 1));
                this.mark("count:" + n3);
                this.markDirty();
            }
            return true;
        }
        if (AutoSborToolPanel.hit(this.sliderTrack, range, d2) || AutoSborToolPanel.hit(this.amountBox, range, d2)) {
            this.stepAmount(n, bl);
            return true;
        }
        if (AutoSborToolPanel.hit(this.priceField, range, d2) && !KEY_PRICE.equals(this.editKey)) {
            this.stepPrice(n, bl);
            return true;
        }
        return true;
    }

    private void setFromSlider(double range) {
        int n = this.selectedSlot;
        if (n < 0 || AutoSborToolPanel.set().ChatReceiveEvent(n) || this.sliderTrack == null) {
            return;
        }
        ItemFilter ilI1ll11lI1IlI11l1I1l11l1 = AutoSborToolPanel.set().RenderScreenEvent(n);
        float f = this.sliderTrack.WeatherRenderer() + 3.0f;
        float f2 = this.sliderTrack.width() - 6.0f;
        float f3 = Math.clamp((float)(range - (double)f) / f2, 0.0f, 1.0f);
        this.snapshot("slider:" + n);
        if (!I11I11lIIIl11l.lIIl11l111lIIl1ll(ilI1ll11lI1IlI11l1I1l11l1) && I11I11lIIIl11l.l1IIl11lI(ilI1ll11lI1IlI11l1I1l11l1)) {
            AutoSborToolPanel.set().MojangApi(n, (float)Math.round(f3 * 20.0f) / 20.0f);
        } else {
            int n2 = I11I11lIIIl11l.l1lll11l1l(ilI1ll11lI1IlI11l1I1l11l1);
            AutoSborToolPanel.set().JsonFileUtils(n, 1 + Math.round(f3 * (float)(n2 - 1)));
            this.mark("count:" + n);
        }
        this.markDirty();
    }

    private void place(ItemFilter ilI1ll11lI1IlI11l1I1l11l1) {
        int n;
        int n2 = n = this.selectedSlot >= 0 ? this.selectedSlot : AutoSborToolPanel.set().l1lIIIllIlI1lI11I1IIIl111I();
        if (n < 0) {
            I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI(AutoSborToolPanel.t("gui.tools.inv.full"));
            return;
        }
        this.placeAt(n, ilI1ll11lI1IlI11l1I1l11l1);
    }

    private void clearSet() {
        this.commitEdit();
        this.snapshot(null);
        int n = 0;
        for (int i = 0; i < 36; ++i) {
            if (AutoSborToolPanel.set().ChatReceiveEvent(i)) continue;
            this.ghost(i, (long)n++ * 14L);
        }
        AutoSborToolPanel.set().Il11I11IIIl11l1I1();
        this.selectedSlot = -1;
        this.changed();
        I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III(AutoSborToolPanel.t("gui.tools.inv.cleared"));
    }

    private static float backOut(float f) {
        float f2 = f - 1.0f;
        return 1.0f + 2.70158f * f2 * f2 * f2 + 1.70158f * f2 * f2;
    }

    private void moveSlot(int n, int n2, boolean bl) {
        this.snapshot(null);
        if (bl) {
            AutoSborToolPanel.set().IlllIlllllllIIlI1lI11I11lIll(n, n2);
        } else {
            AutoSborToolPanel.set().FriendPreferences(n, n2);
            this.mark("place:" + n);
        }
        this.mark("place:" + n2);
        this.selectedSlot = n2;
        this.changed();
    }

    private GownoRotationConfig.II1Il11l111II11IIl tick(float f) {
        return null;
    }

    private static lll11I11I1IIIlIIIlI1IlIl presets() {
        return AutoSborToolPanel.module().II1l1IlIlllIII1l1IlIII1I1ll1l();
    }

    private void renderButtons(Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, float f, float f2, float f3, float f4, ZenithStyle zenithStyle) {
        float f5 = (f3 - 4.0f) / 2.0f;
        this.createButton = new MojangApi(f, f2, f5, 17.0f);
        this.startButton = new MojangApi(f + f5 + 4.0f, f2, f5, 17.0f);
        boolean bl = AutoSborToolPanel.set().isEmpty();
        this.button(ilIlll1llI1I11l11l111I1l1, zenithStyle, "create", this.createButton, MenuGlyph.CHECK, AutoSborToolPanel.t("gui.tools.inv.create"), 0, !bl, n, n2, f4);
        boolean bl2 = AutoSborToolPanel.module().isEnabled();
        this.button(ilIlll1llI1I11l11l111I1l1, zenithStyle, "start", this.startButton, bl2 ? MenuGlyph.CLOSE : MenuGlyph.ACTION, AutoSborToolPanel.t(bl2 ? "gui.tools.inv.stop" : "gui.tools.inv.start"), bl2 ? 2 : 1, bl2 || !bl, n, n2, f4);
        if (bl2) {
            this.shimmer(ilIlll1llI1I11l11l111I1l1, this.startButton, DANGER, f4);
        }
        if (bl) {
            this.createButton = null;
        }
        if (bl && !bl2) {
            this.startButton = null;
        }
    }

    private float slotSize() {
        float f = (this.centerWidth() - 20.0f) / 9.0f;
        float f2 = 183.0f;
        float f3 = (this.mainHeaderHeight() - f2 - 7.5f - 3.0f) / 4.0f;
        return Math.max(12.0f, Math.min(f, f3));
    }

    private static float easeOut(float f) {
        float f2 = 1.0f - f;
        return 1.0f - f2 * f2 * f2;
    }

    private void loadPreset(IIII11ll111l1llIlll1l1IllIl11 iIII11ll111l1llIlll1l1IllIl11) {
        this.commitEdit();
        this.snapshot(null);
        this.selectedSlot = -1;
        int n = iIII11ll111l1llIlll1l1IllIl11.II1Il11l111II11IIl(AutoSborToolPanel.set());
        this.markAllPlaced();
        this.changed();
        this.mark("loaded:" + iIII11ll111l1llIlll1l1IllIl11.getName());
        String string = AutoSborToolPanel.t("gui.tools.inv.presets.loaded").replace("{name}", iIII11ll111l1llIlll1l1IllIl11.getName());
        if (n > 0) {
            I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI(string + " " + AutoSborToolPanel.t("gui.tools.inv.presets.lost").replace("{count}", String.valueOf(n)));
        } else {
            I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III(string);
        }
    }

    private static long priceStep(long tracers, boolean bl) {
        long l2;
        long l3 = l2 = bl ? tracers : tracers - 1L;
        if (l2 < 10000L) {
            return 1000L;
        }
        long l4 = 1L;
        while (l4 * 100L <= l2) {
            l4 *= 10L;
        }
        return l4;
    }

    private ItemStack dragStack() {
        if (this.pressedItem != null) {
            return this.pressedItem.ClientTickEvent();
        }
        if (this.pressedSlot >= 0) {
            ItemFilter ilI1ll11lI1IlI11l1I1l11l1 = AutoSborToolPanel.set().RenderScreenEvent(this.pressedSlot);
            return ilI1ll11lI1IlI11l1I1l11l1 == null ? null : ilI1ll11lI1IlI11l1I1l11l1.ClientTickEvent();
        }
        return null;
    }

    private void renderCenterColumn(Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, float f, float f2, float f3, float f4, float f5, ZenithStyle zenithStyle) {
        float f6 = f2;
        float f7 = this.enter(1);
        this.renderSlotBar(ilIlll1llI1I11l11l111I1l1, n, n2, f, f6 + AutoSborToolPanel.rise(f7), f3, f5 * f7, zenithStyle);
        f7 = this.enter(2);
        this.renderAmountRow(ilIlll1llI1I11l11l111I1l1, n, n2, f, (f6 += 33.0f) + AutoSborToolPanel.rise(f7), f3, f5 * f7, zenithStyle);
        f7 = this.enter(3);
        this.renderGrid(ilIlll1llI1I11l11l111I1l1, n, n2, f + (f3 - this.gridWidth()) / 2.0f, (f6 += 27.0f) + AutoSborToolPanel.rise(f7), f5 * f7, zenithStyle);
        f7 = this.enter(4);
        this.renderSaveRow(ilIlll1llI1I11l11l111I1l1, n, n2, f, (f6 += this.gridHeight() + 5.0f) + AutoSborToolPanel.rise(f7), f3, f5 * f7, zenithStyle);
        f7 = this.enter(5);
        this.renderButtons(ilIlll1llI1I11l11l111I1l1, n, n2, f, (f6 += 22.0f) + AutoSborToolPanel.rise(f7), f3, f5 * f7, zenithStyle);
        f7 = this.enter(6);
        this.renderPresets(ilIlll1llI1I11l11l111I1l1, n, n2, f, (f6 += 22.0f) + AutoSborToolPanel.rise(f7), f3, Math.max(31.0f, f2 + f4 - f6) - AutoSborToolPanel.rise(f7), f5 * f7, zenithStyle);
    }

    @Override
    protected void shown() {
        super.shown();
        this.mark("enter");
        this.mark("catalog");
        this.mark("presets");
    }

    private void markAllPlaced() {
        for (int i = 0; i < 36; ++i) {
            if (AutoSborToolPanel.set().ChatReceiveEvent(i)) continue;
            this.mark("place:" + i);
        }
    }

    private void refreshSetCounts() {
        this.inSetCounts.clear();
        I11I11lIIIl11l i11I11lIIIl11l = AutoSborToolPanel.set();
        for (int i = 0; i < 36; ++i) {
            ItemFilter ilI1ll11lI1IlI11l1I1l11l1 = i11I11lIIIl11l.RenderScreenEvent(i);
            if (ilI1ll11lI1IlI11l1I1l11l1 == null || ilI1ll11lI1IlI11l1I1l11l1.ClientTickEvent().isEmpty()) continue;
            this.inSetCounts.merge(ilI1ll11lI1IlI11l1I1l11l1, i11I11lIIIl11l.l111IlI1IIIl11I1II1l1l(i), Integer::sum);
        }
    }

    @Override
    protected String sectionDescription() {
        return "gui.tools.inv.desc";
    }

    @Override
    protected void renderMainHeader(Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, float f, float f2, float f3, float f4, ZenithStyle zenithStyle) {
        this.hoverItem = null;
        this.hoverSub = null;
        float f5 = this.mainHeaderHeight();
        float f6 = this.enter(0);
        this.renderCatalogColumn(ilIlll1llI1I11l11l111I1l1, n, n2, f + 6.0f, f2 + AutoSborToolPanel.rise(f6), 142.0f, f5 - AutoSborToolPanel.rise(f6), f4 * f6, zenithStyle);
        this.renderCenterColumn(ilIlll1llI1I11l11l111I1l1, n, n2, f + 6.0f + 142.0f + 7.0f, f2, this.centerWidth(), f5, f4, zenithStyle);
    }

    private void renderSetSummary(Animation ilIlll1llI1I11l11l111I1l1, float f, float f2, float f3, float f4, ZenithStyle zenithStyle, int n, Font font) {
        this.priceField = null;
        Color i1111IIl1ll1l111lIIl111lIl = zenithStyle.getPrimaryColor().lI11lIl11Il11111llll();
        AutoSborToolPanel.card(ilIlll1llI1I11l11l111I1l1, zenithStyle, f, f2, f3, 28.0f, 0.0f, f4);
        float f5 = 20.0f;
        AutoSborToolPanel.tile(ilIlll1llI1I11l11l111I1l1, zenithStyle, f + 4.0f, f2 + 4.0f, f5, i1111IIl1ll1l111lIIl111lIl, 0.35f, f4);
        MenuGlyph menuGlyph = n >= 0 ? MenuGlyph.SLOT : MenuGlyph.STORAGE;
        menuGlyph.draw(ilIlll1llI1I11l11l111I1l1, f + 4.0f + (f5 - 6.0f) / 2.0f, f2 + 4.0f + (f5 - 6.0f) / 2.0f, i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll(f4));
        Font font2 = Fonts.NEW_REGULAR.getFont(4.2f);
        Font font3 = Fonts.NEW_MEDIUM.getFont(3.9f);
        float f6 = AutoSborToolPanel.easeOut(this.since("select", 280L));
        float f7 = f + 4.0f + f5 + 6.0f + (1.0f - f6) * 5.0f;
        float f8 = f + f3 - 6.0f - f7;
        float f9 = f2 + (28.0f - (font.height() + 2.0f + font2.height())) / 2.0f;
        String string = n >= 0 ? AutoSborToolPanel.t("gui.tools.inv.slot") + " " + (n + 1) : AutoSborToolPanel.t("gui.tools.inv.caption.set");
        ilIlll1llI1I11l11l111I1l1.drawText(font, font.clip(string, f8), f7, f9, zenithStyle.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(f4 *= 0.2f + 0.8f * f6));
        int n2 = AutoSborToolPanel.set().I1llIllI1IIlI1l11IIlI1llIIlI();
        String string2 = n2 + " / 36";
        float f10 = font3.height() + 3.6f;
        AutoSborToolPanel.pill(ilIlll1llI1I11l11l111I1l1, font3, f7 + font.width(string) + 5.0f, f9 + (font.height() - f10) / 2.0f, string2, n2 > 0 ? i1111IIl1ll1l111lIIl111lIl : zenithStyle.getTextTertiary().lI11lIl11Il11111llll(), f4);
        String string3 = AutoSborToolPanel.t(n >= 0 ? "gui.tools.inv.hint.slotEmpty" : "gui.tools.inv.noSlot.hint");
        ilIlll1llI1I11l11l111I1l1.drawText(font2, font2.clip(string3, f8), f7, f9 + font.height() + 2.0f, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
    }

    private void resetPress() {
        this.pressedItem = null;
        this.pressedSlot = -1;
        this.dragging = false;
    }

    private boolean handleSlotKeys(int n, int n2) {
        int n3 = this.selectedSlot;
        switch (n) {
            case 259: 
            case 261: {
                this.removeSlot(n3);
                II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(true);
                return true;
            }
            case 263: {
                this.selectSlot(n3 % 9 == 0 ? n3 : n3 - 1);
                break;
            }
            case 262: {
                this.selectSlot(n3 % 9 == 8 ? n3 : n3 + 1);
                break;
            }
            case 265: {
                this.selectSlot(n3 < 9 ? n3 : n3 - 9);
                break;
            }
            case 264: {
                this.selectSlot(n3 + 9 >= 36 ? n3 : n3 + 9);
                break;
            }
            case 61: 
            case 334: {
                this.stepAmount(1, (n2 & 1) != 0);
                break;
            }
            case 45: 
            case 333: {
                this.stepAmount(-1, (n2 & 1) != 0);
                break;
            }
            default: {
                return false;
            }
        }
        return true;
    }

    private float delayed(String string, long tracers, long l2) {
        long l3 = tracers + l2;
        float f = this.since(string, l3) * (float)l3;
        return Math.clamp((f - (float)tracers) / (float)l2, 0.0f, 1.0f);
    }

    private void savePreset() {
        if (AutoSborToolPanel.set().isEmpty()) {
            I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI(AutoSborToolPanel.t("gui.tools.inv.presets.needItems"));
            return;
        }
        String string = this.inputName();
        if (string.isEmpty()) {
            string = AutoSborToolPanel.presets().l11Il1Il1IIl_R1(AutoSborToolPanel.t("gui.tools.inv.capture.name"), AutoSborToolPanel.module().II1l11111IlI1I1lIIl11III());
        }
        boolean bl = AutoSborToolPanel.presets().Il11I1lI1llll1I1111ll(string, AutoSborToolPanel.module().II1l11111IlI1I1lIIl11III()) != null;
        AutoSborToolPanel.presets().II1Il11l111II11IIl(IIII11ll111l1llIlll1l1IllIl11.II1Il11l111II11IIl(string, AutoSborToolPanel.set()));
        this.nameInput().setText("");
        this.nameInput().llIl1l1lII1IllIIlI1(0);
        this.nameInput().I1lIl1II11ll111l1lI1Il(false);
        this.markDirty();
        this.refreshPresets();
        I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III(AutoSborToolPanel.t(bl ? "gui.tools.inv.presets.replaced" : "gui.tools.inv.presets.saved").replace("{name}", string));
    }

    private String catalogQuery() {
        String string = this.searchInput().getText();
        return string == null ? "" : string.trim().toLowerCase(Locale.ROOT);
    }

    @Override
    protected void build() {
        this.custom(0.0f, (ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3, f4, zenithStyle) -> {});
    }

    private void refreshHave() {
        long tracers = System.currentTimeMillis();
        if (tracers < this.haveAt) {
            return;
        }
        this.haveAt = tracers + 400L;
        Arrays.fill(this.haveCounts, 0);
        if (AutoSborToolPanel.GC.player == null) {
            return;
        }
        I11I11lIIIl11l i11I11lIIIl11l = AutoSborToolPanel.set();
        PlayerInventory playerInventory = AutoSborToolPanel.GC.player.getInventory();
        for (int i = 0; i < 36; ++i) {
            ItemFilter ilI1ll11lI1IlI11l1I1l11l1 = i11I11lIIIl11l.RenderScreenEvent(i);
            if (ilI1ll11lI1IlI11l1I1l11l1 == null || ilI1ll11lI1IlI11l1I1l11l1.ClientTickEvent().isEmpty()) continue;
            int n = 0;
            for (int j = 0; j < playerInventory.size(); ++j) {
                ItemStack itemStack = playerInventory.getStack(j);
                if (itemStack == null || itemStack.isEmpty() || !ilI1ll11lI1IlI11l1I1l11l1.IllI1l1l1(itemStack)) continue;
                n += Math.max(1, itemStack.getCount());
            }
            this.haveCounts[i] = n;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void renderGrid(Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, float f, float f2, float f3, ZenithStyle zenithStyle) {
        float f4;
        float f5;
        float f6;
        float f7;
        Object object;
        int n3;
        int n4;
        float f8 = this.slotSize();
        I11I11lIIIl11l i11I11lIIIl11l = AutoSborToolPanel.set();
        Color i1111IIl1ll1l111lIIl111lIl = zenithStyle.getPrimaryColor().lI11lIl11Il11111llll();
        org.zenith.utility.render.display.base.II1Il11l111II11IIl iI1Il11l111II11IIl = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent((float)GuiStyle.ROUND.intValue() * 0.5f);
        for (n4 = 0; n4 < 36; ++n4) {
            int n5 = n4 / 9;
            this.slotBounds[n4] = new MojangApi(f + (float)(n4 % 9) * (f8 + 2.5f), f2 + (float)n5 * (f8 + 2.5f) + (n5 == 3 ? 3.0f : 0.0f), f8, f8);
        }
        n4 = this.dragging ? this.slotAt(n, n2) : -1;
        float[] fArray = new float[36];
        for (n3 = 0; n3 < 36; ++n3) {
            object = this.slotBounds[n3];
            boolean bl = ((MojangApi)object).contains(n, n2) && !this.dragging;
            fArray[n3] = f7 = this.hot("slot:" + n3, bl);
            f6 = this.hot("slotsel:" + n3, n3 == this.selectedSlot);
            f5 = this.hot("slotdrop:" + n3, n3 == n4 && (this.pressedItem != null || n3 != this.pressedSlot));
            f4 = this.pressed("slotp:" + n3) * 1.2f - f5 * 1.2f;
            boolean bl2 = i11I11lIIIl11l.ChatReceiveEvent(n3);
            Color i1111IIl1ll1l111lIIl111lIl2 = bl2 ? zenithStyle.getPanelLeftBackground().lI11lIl11Il11111llll().IllI1l1l1(zenithStyle.getDisableActiveBg().lI11lIl11Il11111llll(), f7 * 0.8f) : AutoSborToolPanel.cardFill(zenithStyle, f7).IllI1l1l1(i1111IIl1ll1l111lIIl111lIl.CosmeticsCatalog(0.14f), 0.25f);
            i1111IIl1ll1l111lIIl111lIl2 = i1111IIl1ll1l111lIIl111lIl2.IllI1l1l1(i1111IIl1ll1l111lIIl111lIl.CosmeticsCatalog(0.22f), Math.max(f6, f5) * 0.7f);
            float f9 = f8 - f4;
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(((MojangApi)object).WeatherRenderer() + f4 / 2.0f, ((MojangApi)object).WeatherPresets() + f4 / 2.0f, f9, f9, iI1Il11l111II11IIl, i1111IIl1ll1l111lIIl111lIl2.I1lllIIlIlll(f3));
            float f10 = Math.max(f6 * (0.7f + 0.3f * AutoSborToolPanel.pulse(0.9f)), f5);
            if (f10 > 0.01f) {
                ilIlll1llI1I11l11l111I1l1.drawRoundedBorder(((MojangApi)object).WeatherRenderer() + f4 / 2.0f, ((MojangApi)object).WeatherPresets() + f4 / 2.0f, f9, f9, 0.35f, iI1Il11l111II11IIl, i1111IIl1ll1l111lIIl111lIl.CosmeticsCatalog(0.9f * f10).I1lllIIlIlll(f3));
            } else if (!bl2) {
                ilIlll1llI1I11l11l111I1l1.drawRoundedBorder(((MojangApi)object).WeatherRenderer() + f4 / 2.0f, ((MojangApi)object).WeatherPresets() + f4 / 2.0f, f9, f9, 0.15f, iI1Il11l111II11IIl, zenithStyle.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(f3 * (2.0f + f7 * 2.0f)));
            }
            if (!bl || bl2) continue;
            this.hoverItem = i11I11lIIIl11l.RenderScreenEvent(n3);
            int n6 = i11I11lIIIl11l.l111IlI1IIIl11I1II1l1l(n3);
            this.hoverSub = AutoSborToolPanel.t("gui.tools.inv.slot") + " " + (n3 + 1) + (String)(n6 > 1 ? " \u00b7 " + n6 + " " + AutoSborToolPanel.t("gui.tools.inv.tooltip.pcs") : "");
        }
        lI11l1I1l11.begin();
        try {
            for (n3 = 0; n3 < 36; ++n3) {
                object = i11I11lIIIl11l.RenderScreenEvent(n3);
                MojangApi l11lIlIIll1III12 = this.slotBounds[n3];
                if (object == null || ((ItemFilter)object).ClientTickEvent().isEmpty()) {
                    this.drawGhost(ilIlll1llI1I11l11l111I1l1, n3, l11lIlIIll1III12, f8, f3);
                    continue;
                }
                f7 = this.since("place:" + n3, 380L);
                f6 = 1.0f - (1.0f - f7) * (1.0f - f7) * (1.0f - f7);
                f5 = fArray[n3];
                f4 = f8 * 0.55f * f6 * (1.0f + (float)Math.sin((double)f7 * Math.PI) * 0.18f) * (1.0f + 0.1f * f5);
                if (f4 < 1.0f) continue;
                float f11 = this.dragging && n3 == this.pressedSlot ? f3 * 0.35f : f3;
                float f12 = i11I11lIIIl11l.l111IlI1IIIl11I1II1l1l(n3) > 1 ? f8 * 0.1f : 0.0f;
                this.drawItem(ilIlll1llI1I11l11l111I1l1, ((ItemFilter)object).ClientTickEvent(), l11lIlIIll1III12.WeatherRenderer() + (f8 - f4) / 2.0f - f12, l11lIlIIll1III12.WeatherPresets() + (f8 - f4) / 2.0f - f12, f4, f11);
            }
        }
        finally {
            lI11l1I1l11.end();
        }
        Font font = Fonts.NEW_MEDIUM.getFont(Math.min(4.0f, f8 * 0.22f));
        for (int i = 0; i < 36; ++i) {
            if (i11I11lIIIl11l.ChatReceiveEvent(i)) continue;
            MojangApi l11lIlIIll1III13 = this.slotBounds[i];
            int n7 = i11I11lIIIl11l.l111IlI1IIIl11I1II1l1l(i);
            if (n7 > 1) {
                String string = String.valueOf(n7);
                ilIlll1llI1I11l11l111I1l1.drawText(font, string, l11lIlIIll1III13.WeatherRenderer() + f8 - 2.0f - font.width(string), l11lIlIIll1III13.WeatherPresets() + f8 - 1.6f - font.height(), zenithStyle.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(f3));
            }
            if (this.haveCounts[i] < n7) continue;
            AutoSborToolPanel.dot(ilIlll1llI1I11l11l111I1l1, l11lIlIIll1III13.WeatherRenderer() + 2.6f, l11lIlIIll1III13.WeatherPresets() + 2.6f, 1.8f, OK, 0.0f, f3);
        }
    }

    @Override
    public boolean keyPressed(int n, int n2, int n3) {
        if (this.editKey != null) {
            if (n == 256) {
                this.cancelEdit();
                return true;
            }
            if (n == 257 || n == 335 || n == 258) {
                this.commitEdit();
                return true;
            }
            this.editInput().keyPressed(n, n2, n3);
            return true;
        }
        if (this.searchInput().isSelected()) {
            if (n == 256) {
                this.searchInput().setText("");
                this.searchInput().llIl1l1lII1IllIIlI1(0);
                this.searchInput().I1lIl1II11ll111l1lI1Il(false);
                this.refreshCatalog();
                return true;
            }
            if (this.searchInput().keyPressed(n, n2, n3)) {
                this.refreshCatalog();
                return true;
            }
        }
        if (this.nameInput().isSelected()) {
            if (n == 256) {
                this.nameInput().I1lIl1II11ll111l1lI1Il(false);
                return true;
            }
            if (n == 257 || n == 335) {
                this.savePreset();
                return true;
            }
            if (this.nameInput().keyPressed(n, n2, n3)) {
                return true;
            }
        }
        if (this.dragging && n == 256) {
            this.resetPress();
            return true;
        }
        if ((n3 & 2) != 0 && n == 90) {
            this.undo();
            return true;
        }
        if (this.selectedSlot >= 0 && this.handleSlotKeys(n, n3)) {
            return true;
        }
        return super.keyPressed(n, n2, n3);
    }

    public static final class Scroll {
        private float value;
        private float target;
        private float max;
        private static final int __avt = 23070;

        void add(float f) {
            if (__avt == 23070) {
                this.target = Math.clamp(this.target + f, 0.0f, this.max);
                return;
            }
            throw new IllegalStateException();
        }

        private static int __aetherealVaultGate() {
            return 23070;
        }

        void reset() {
            this.value = 0.0f;
            this.target = 0.0f;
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

        private Scroll() {
        }
    }

    record ItemHit(MojangApi bounds, ItemFilter item) {
        private static final int __avt = 23070;

        private static int __aetherealVaultGate() {
            return 23070;
        }
    }

    record PresetHit(MojangApi bounds, MojangApi delete, IIII11ll111l1llIlll1l1IllIl11 preset) {
        private static final int __avt = 23070;

        private static int __aetherealVaultGate() {
            return 23070;
        }
    }
}

