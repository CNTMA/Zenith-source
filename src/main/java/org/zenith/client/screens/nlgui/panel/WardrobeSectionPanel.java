/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Quaternionf
 *  org.joml.Quaternionfc
 */
package org.zenith.client.screens.nlgui.panel;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Predicate;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.Vector2f;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import org.zenith.Color;
import org.zenith.I1l1II1IIl111IIlI1ll1l111II;
import org.zenith.RenderState;
import org.zenith.II111I1llI1l1;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.WardrobeManager;
import org.zenith.CloudManager;
import org.zenith.Il1lll1IlI11III1;
import org.zenith.NumberSetting;
import org.zenith.Animation;
import org.zenith.Ill111IlI11l;
import org.zenith.TextBox;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.screens.builder.PlayerPreview3D;
import org.zenith.client.screens.nlgui.HoverInfo;
import org.zenith.client.screens.nlgui.MenuGlyph;
import org.zenith.client.screens.nlgui.NLMenuScreen;
import org.zenith.client.screens.nlgui.elements.ChipStrip;
import org.zenith.client.screens.nlgui.panel.tools.ToolTab;
import org.zenith.client.screens.nlgui.style.GuiStyle;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.l1II1IIlII1I11lIll1lll;
import org.zenith.BooleanSetting;
import org.zenith.lI1lIl1I111II1l1II;
import org.zenith.Setting;
import org.zenith.lIIIIIll1I1I1I;
import org.zenith.WardrobeItem;
import org.zenith.ll1111Il1l1l1lII111;
import org.zenith.WardrobeSlot;
import org.zenith.llllII11l1111IlI1l;
import org.zenith.CloudSocial;
import org.zenith.utility.render.display.base.MojangApi;

public class WardrobeSectionPanel
extends ToolTab {
    private static final int TAB_PETS = 0;
    private static final int TAB_CLOTHING = 1;
    private static final int TAB_ACCESSORIES = 2;
    private static final int TAB_SKINS = 3;
    private static final int TAB_WEAPONS = 4;
    private static final float SUB_ROW = 22.0f;
    private static final WardrobeSlot[] DRESS;
    private final ChipStrip clothingSubs = new ChipStrip("wardrobe.sub.all", "wardrobe.slot.head", "wardrobe.slot.body", "wardrobe.sub.legs", "wardrobe.slot.back", "wardrobe.sub.capes", "wardrobe.panel.sets").icons(MenuGlyph.GRID, MenuGlyph.CROWN, MenuGlyph.CHESTPLATE, MenuGlyph.MOVEMENT, MenuGlyph.STORAGE, MenuGlyph.ELYTRA, MenuGlyph.STACK);
    private final ChipStrip accessorySubs = new ChipStrip("wardrobe.sub.all", "wardrobe.slot.watch", "wardrobe.sub.bracelets", "wardrobe.sub.neck").icons(MenuGlyph.GRID, MenuGlyph.TIMER, MenuGlyph.PULSE, MenuGlyph.SPARKLE);
    private final ChipStrip skinSubs = new ChipStrip("wardrobe.sub.all", "wardrobe.panel.characters", "wardrobe.panel.politics").icons(MenuGlyph.GRID, MenuGlyph.PROFILE, MenuGlyph.WORLD);
    private final ChipStrip weaponSubs = new ChipStrip("wardrobe.sub.all", "wardrobe.slot.sword", "wardrobe.slot.axe", "wardrobe.slot.bow", "wardrobe.slot.mace", "wardrobe.slot.spear", "wardrobe.slot.crossbow").icons(MenuGlyph.GRID, MenuGlyph.COMBAT, MenuGlyph.PICKAXE, MenuGlyph.BOW, MenuGlyph.STRENGTH, MenuGlyph.TRIDENT, MenuGlyph.CROSSBOW);
    private final ChipStrip itemSubs = new ChipStrip("wardrobe.sub.all", "wardrobe.slot.gapple", "wardrobe.slot.enchanted_gapple", "wardrobe.slot.totem", "wardrobe.slot.anchor", "wardrobe.slot.crystal", "wardrobe.slot.chorus").icons(MenuGlyph.GRID, MenuGlyph.FOOD, MenuGlyph.EXPERIENCE, MenuGlyph.TOTEM, MenuGlyph.ANCHOR, MenuGlyph.CRYSTAL, MenuGlyph.SPARKLE);
    private final int[] subs = new int[8];
    private MojangApi subBounds;
    private ChipStrip shownSubs;
    private static final int TAB_ITEMS = 5;
    private static final int TAB_PRESETS = 6;
    private static final int TAB_SETTINGS = 7;
    private static final float WORN_CARD = 80.0f;
    private static final float WORN_TILE = 19.0f;
    private static final float WORN_TILE_GAP = 3.0f;
    private static final float FIELD_HEIGHT = 18.0f;
    private static final float PRESET_ROW = 42.0f;
    private static final float LOOK_CARD = 64.0f;
    private static final long STATUS_SHOWN = 5000L;
    private static final long LOOK_TIMEOUT = 8000L;
    private static final int STATUS_INFO = 0;
    private static final int STATUS_OK = 1;
    private static final int STATUS_ERROR = 2;
    private static final float TOGGLE_LINE = 30.0f;
    private static final float SLIDER_LINE = 42.0f;
    private static final float NESTED_INDENT = 12.0f;
    private static final float RESET_ROW = 22.0f;
    private TextBox presetName;
    private MojangApi presetField;
    private MojangApi presetSave;
    private MojangApi presetShare;
    private MojangApi undressBounds;
    private String presetStatus = "";
    private int presetStatusKind;
    private long presetStatusAt;
    private String armedDelete = "";
    private long armedAt;
    private final Map<String, MojangApi> deleteBounds = new HashMap<String, MojangApi>();
    private final Map<WardrobeManager.II1Il11l111II11IIl, MojangApi> shareBounds = new HashMap<WardrobeManager.II1Il11l111II11IIl, MojangApi>();
    private final Map<MojangApi, WardrobeItem> wornTiles = new HashMap<MojangApi, WardrobeItem>();
    private WardrobeManager.II1Il11l111II11IIl sharedPreset;
    private String sharedCode = "";
    private long sharedAt;
    private long shareWaitingAt;
    private TextBox lookInput;
    private MojangApi lookField;
    private MojangApi lookApply;
    private String lookStatus = "";
    private int lookStatusKind;
    private long lookStatusAt;
    private boolean lookWaiting;
    private final Map<NumberSetting, MojangApi> sliderTracks = new HashMap<NumberSetting, MojangApi>();
    private final Map<MojangApi, BooleanSetting> toggleBounds = new HashMap<MojangApi, BooleanSetting>();
    private final Map<MojangApi, NumberSetting> resetBounds = new HashMap<MojangApi, NumberSetting>();
    private MojangApi resetAllBounds;
    private long resetArmedAt;
    private NumberSetting draggingSlider;
    private static final String POLITICS = "politics";
    private static final WardrobeSlot[] ACCESSORIES;
    private static final WardrobeSlot[] WEAPONS;
    private static final WardrobeSlot[] ITEMS;
    private static final int COLUMNS = 3;
    private static final float CARD_GAP = 5.0f;
    private static final float CARD_HEIGHT = 88.0f;
    private static final float CARD_LABEL = 23.0f;
    private static final float CARD_RADIUS = 6.0f;
    private static final float CAPTION_BAND = 14.0f;
    private static final float DEFAULT_FOCUS = 1.05f;
    private static final float LEGACY_BASE = 66.0f;
    private float autoZoom = 1.1f;
    private float previewFit = 66.0f;
    private final I1l1II1IIl111IIlI1ll1l111II thumbnails = new I1l1II1IIl111IIlI1ll1l111II();
    private final l1II1IIlII1I11lIll1lll stage = new l1II1IIlII1I11lIll1lll();
    private WardrobeSlot focusSlot;
    private float stageYaw = 210.0f;
    private boolean stageDrag;
    private long stageFrame;
    private float stageX0;
    private float stageY0;
    private float stageX1;
    private float stageY1;
    private final Map<String, Animation> lift = new HashMap<String, Animation>();
    private final Map<String, Animation> worn = new HashMap<String, Animation>();
    private PlayerPreview3D preview;
    private WardrobeItem hovered;
    private static final String[] VIEWS;
    private static final MenuGlyph[] VIEW_ICONS;
    private final List<MojangApi> viewBounds = new ArrayList<MojangApi>();
    private final Animation viewPlateX = new Animation(180L, 0.0f, Ill111IlI11l.ll1I1II1Il);
    private final Animation viewPlateWidth = new Animation(180L, 0.0f, Ill111IlI11l.ll1I1II1Il);
    private boolean viewPlateReady;
    private int catalogTab = 0;
    private int lastVersion = -1;
    private String lastSearch = "";
    private final Map<String, Animation> slides = new HashMap<String, Animation>();
    private static final float WATCH_YAW = -90.0f;
    private static final int __avt = 23070;

    private void field(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, ZenithStyle zenithStyle, TextBox ill11II1Il1IIlI1Il, MojangApi l11lIlIIll1III12, MenuGlyph menuGlyph, String string, float f) {
        Color i1111IIl1ll1l111lIIl111lIl = zenithStyle.getPrimaryColor().lI11lIl11Il11111llll();
        float f2 = this.hot(string + ":focus", ill11II1Il1IIlI1Il.isSelected());
        org.zenith.utility.render.display.base.II1Il11l111II11IIl iI1Il11l111II11IIl = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(CARD_ROUND);
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(l11lIlIIll1III12.WeatherRenderer(), l11lIlIIll1III12.WeatherPresets(), l11lIlIIll1III12.width(), l11lIlIIll1III12.height(), iI1Il11l111II11IIl, zenithStyle.getPanelLeftBackground().lI11lIl11Il11111llll().I1lllIIlIlll(f));
        ilIlll1llI1I11l11l111I1l1.drawRoundedBorder(l11lIlIIll1III12.WeatherRenderer(), l11lIlIIll1III12.WeatherPresets(), l11lIlIIll1III12.width(), l11lIlIIll1III12.height(), 0.2f + f2 * 0.15f, iI1Il11l111II11IIl, zenithStyle.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(2.5f).IllI1l1l1(i1111IIl1ll1l111lIIl111lIl.CosmeticsCatalog(0.7f), f2).I1lllIIlIlll(f));
        menuGlyph.draw(ilIlll1llI1I11l11l111I1l1, l11lIlIIll1III12.WeatherRenderer() + 5.0f, l11lIlIIll1III12.WeatherPresets() + (l11lIlIIll1III12.height() - 6.0f) / 2.0f, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().IllI1l1l1(i1111IIl1ll1l111lIIl111lIl, f2).I1lllIIlIlll(f));
        Font font = Fonts.NEW_MEDIUM.getFont(5.2f);
        ill11II1Il1IIlI1Il.II1Il11l111II11IIl(font);
        ill11II1Il1IIlI1Il.setWidth(l11lIlIIll1III12.width() - 20.0f);
        ill11II1Il1IIlI1Il.II1Il11l111II11IIl(ilIlll1llI1I11l11l111I1l1, l11lIlIIll1III12.WeatherRenderer() + 15.0f, l11lIlIIll1III12.WeatherPresets() + (l11lIlIIll1III12.height() - font.height()) / 2.0f, zenithStyle.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(f), zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f));
    }

    @Override
    public boolean charTyped(char c, int n) {
        if (this.presetName != null && this.presetName.isSelected() && this.presetName.charTyped(c, n)) {
            return true;
        }
        if (this.lookInput != null && this.lookInput.isSelected() && this.lookInput.charTyped(c, n)) {
            return true;
        }
        return super.charTyped(c, n);
    }

    private static CloudSocial social() {
        CloudManager iIl1Il1lI1lIl111lIll1lllI11ll = II1Il11l111II11IIl.l1I1IlllIlI().FriendPreferences();
        return iIl1Il1lI1lIl111lIll1lllI11ll == null || !iIl1Il1lI1lIl111lIll1lllI11ll.ll1l1111ll1llII11llI11llIIII1() ? null : iIl1Il1lI1lIl111lIll1lllI11ll.social();
    }

    @Override
    protected boolean preferTabIcons() {
        return true;
    }

    private void renderWornCard(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, WardrobeManager iI1lllIl1lll, int n, int n2, float f, float f2, float f3, float f4, ZenithStyle zenithStyle) {
        Object object;
        Object object2;
        int n3;
        float f5;
        Object object3;
        float f6;
        MojangApi l11lIlIIll1III12 = new MojangApi(f + 8.0f, f2 + 2.0f, f3 - 16.0f, 80.0f);
        Color i1111IIl1ll1l111lIIl111lIl = zenithStyle.getPrimaryColor().lI11lIl11Il11111llll();
        WardrobeSectionPanel.accentCard(ilIlll1llI1I11l11l111I1l1, zenithStyle, l11lIlIIll1III12.WeatherRenderer(), l11lIlIIll1III12.WeatherPresets(), l11lIlIIll1III12.width(), l11lIlIIll1III12.height(), 0.0f, f4, i1111IIl1ll1l111lIIl111lIl, 0.18f);
        this.expireShare();
        List<WardrobeItem> list = WardrobeSectionPanel.worn(iI1lllIl1lll);
        int n4 = list.size();
        Font font = Fonts.NEW_SEMIBOLD.getFont(6.0f);
        Font font2 = Fonts.NEW_REGULAR.getFont(5.0f);
        Font font3 = Fonts.NEW_MEDIUM.getFont(5.0f);
        Color i1111IIl1ll1l111lIIl111lIl2 = zenithStyle.getTextTertiary().lI11lIl11Il11111llll();
        float f7 = l11lIlIIll1III12.WeatherRenderer() + 8.0f;
        float f8 = l11lIlIIll1III12.WeatherPresets() + 7.0f;
        String string = WardrobeSectionPanel.t("wardrobe.presets.current");
        ilIlll1llI1I11l11l111I1l1.drawText(font, string, f7, f8, zenithStyle.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
        float f9 = l11lIlIIll1III12.WeatherRenderer() + l11lIlIIll1III12.width() - 8.0f;
        if (n4 > 0) {
            String string2 = WardrobeSectionPanel.t("wardrobe.panel.undressAll");
            f6 = font3.width(string2) + 6.0f + 3.0f;
            object3 = new MojangApi(f9 - f6 - 6.0f, f8 - 2.5f, f6 + 6.0f, font.height() + 5.0f);
            boolean bl = ((MojangApi)object3).contains(n, n2);
            f5 = this.hot("undress", bl);
            if (f5 > 0.01f) {
                ilIlll1llI1I11l11l111I1l1.drawRoundedRect(((MojangApi)object3).WeatherRenderer(), ((MojangApi)object3).WeatherPresets(), ((MojangApi)object3).width(), ((MojangApi)object3).height(), org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(((MojangApi)object3).height() / 2.0f), DANGER.CosmeticsCatalog(0.12f * f5).I1lllIIlIlll(f4));
            }
            Color i1111IIl1ll1l111lIIl111lIl3 = i1111IIl1ll1l111lIIl111lIl2.IllI1l1l1(DANGER, f5);
            MenuGlyph.CLOSE.draw(ilIlll1llI1I11l11l111I1l1, ((MojangApi)object3).WeatherRenderer() + 3.0f, ((MojangApi)object3).WeatherPresets() + (((MojangApi)object3).height() - 6.0f) / 2.0f, i1111IIl1ll1l111lIIl111lIl3.I1lllIIlIlll(f4));
            ilIlll1llI1I11l11l111I1l1.drawText(font3, string2, ((MojangApi)object3).WeatherRenderer() + 6.0f + 6.0f, ((MojangApi)object3).WeatherPresets() + (((MojangApi)object3).height() - font3.height()) / 2.0f, i1111IIl1ll1l111lIIl111lIl3.I1lllIIlIlll(f4));
            this.undressBounds = object3;
            f9 = ((MojangApi)object3).WeatherRenderer() - 6.0f;
            if (bl) {
                HoverInfo.request(string2, WardrobeSectionPanel.t("wardrobe.panel.localOnly"));
            }
        }
        float f10 = f7 + font.width(string) + 4.0f;
        float f11 = this.presetStatus.isEmpty() ? 0.0f : (f6 = WardrobeSectionPanel.statusFade(this.presetStatusAt, this.shareWaitingAt != 0L));
        object3 = f6 > 0.01f ? this.presetStatus : (n4 == 0 ? "" : "\u00b7 " + WardrobeSectionPanel.t("wardrobe.presets.items").replace("{n}", String.valueOf(n4)));
        Color i1111IIl1ll1l111lIIl111lIl4 = f6 > 0.01f ? WardrobeSectionPanel.statusColor(this.presetStatusKind, zenithStyle) : i1111IIl1ll1l111lIIl111lIl2;
        ilIlll1llI1I11l11l111I1l1.drawText(font2, font2.clip((String)object3, f9 - f10), f10, f8 + (font.height() - font2.height()) / 2.0f, i1111IIl1ll1l111lIIl111lIl4.I1lllIIlIlll(f4 * (f6 > 0.01f ? f6 : 1.0f)));
        f5 = f8 + font.height() + 6.0f;
        if (n4 == 0) {
            ilIlll1llI1I11l11l111I1l1.drawText(font2, font2.clip(WardrobeSectionPanel.t("wardrobe.presets.nothing"), l11lIlIIll1III12.width() - 16.0f), f7, f5 + (19.0f - font2.height()) / 2.0f, i1111IIl1ll1l111lIIl111lIl2.I1lllIIlIlll(f4));
        } else {
            int n5 = Math.max(1, (int)((l11lIlIIll1III12.width() - 16.0f + 3.0f) / 22.0f));
            n3 = n4 > n5 ? n5 - 1 : n4;
            for (int i = 0; i < n3; ++i) {
                object2 = list.get(i);
                object = new MojangApi(f7 + (float)i * 22.0f, f5, 19.0f, 19.0f);
                boolean bl = ((MojangApi)object).contains(n, n2);
                this.miniTile(ilIlll1llI1I11l11l111I1l1, iI1lllIl1lll, (WardrobeItem)object2, (MojangApi)object, "wt:" + ((WardrobeItem)object2).RotationManager(), bl, f4, zenithStyle);
                this.wornTiles.put((MojangApi)object, (WardrobeItem)object2);
                if (!bl) continue;
                HoverInfo.request(WardrobeSectionPanel.t(((WardrobeItem)object2).Il1llI1I()), WardrobeSectionPanel.t(((WardrobeItem)object2).IlII1llll1lll11lIl1().key()) + " \u00b7 " + WardrobeSectionPanel.t(((WardrobeItem)object2).I11I1I1l1().key()) + ". " + WardrobeSectionPanel.t("wardrobe.presets.tile.desc"));
            }
            if (n4 > n3) {
                MojangApi l11lIlIIll1III13 = new MojangApi(f7 + (float)n3 * 22.0f, f5, 19.0f, 19.0f);
                ilIlll1llI1I11l11l111I1l1.drawRoundedRect(l11lIlIIll1III13.WeatherRenderer(), l11lIlIIll1III13.WeatherPresets(), l11lIlIIll1III13.width(), l11lIlIIll1III13.height(), org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(4.0f), zenithStyle.getPanelLeftBackground().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
                object2 = "+" + (n4 - n3);
                ilIlll1llI1I11l11l111I1l1.drawText(font3, (String)object2, l11lIlIIll1III13.WeatherRenderer() + (l11lIlIIll1III13.width() - font3.width((String)object2)) / 2.0f, l11lIlIIll1III13.WeatherPresets() + (l11lIlIIll1III13.height() - font3.height()) / 2.0f, i1111IIl1ll1l111lIIl111lIl2.I1lllIIlIlll(f4));
            }
        }
        float f12 = l11lIlIIll1III12.WeatherPresets() + l11lIlIIll1III12.height() - 8.0f - 18.0f;
        n3 = WardrobeSectionPanel.social() != null ? 1 : 0;
        float f13 = l11lIlIIll1III12.WeatherRenderer() + l11lIlIIll1III12.width() - 8.0f;
        object2 = Fonts.NEW_MEDIUM.getFont(5.2f);
        object = WardrobeSectionPanel.t("wardrobe.presets.save");
        float f14 = ((Font)object2).width((String)object) + 26.0f;
        this.presetShare = n3 != 0 ? new MojangApi(f13 - 18.0f, f12, 18.0f, 18.0f) : null;
        float f15 = this.presetShare != null ? this.presetShare.WeatherRenderer() - 4.0f : f13;
        this.presetSave = new MojangApi(f15 - f14, f12, f14, 18.0f);
        this.presetField = new MojangApi(f7, f12, this.presetSave.WeatherRenderer() - 4.0f - f7, 18.0f);
        this.field(ilIlll1llI1I11l11l111I1l1, zenithStyle, this.presetInput(), this.presetField, MenuGlyph.TEXT, "pf", f4);
        if (this.button(ilIlll1llI1I11l11l111I1l1, zenithStyle, "presetSave", this.presetSave, MenuGlyph.CHECK, (String)object, 1, n4 > 0, n, n2, f4)) {
            HoverInfo.request((String)object, WardrobeSectionPanel.t("wardrobe.presets.save.desc"));
        }
        if (this.presetShare != null) {
            boolean bl;
            boolean bl2 = bl = n4 > 0 && this.shareWaitingAt == 0L;
            if (this.iconButton(ilIlll1llI1I11l11l111I1l1, zenithStyle, "presetShare", this.presetShare, MenuGlyph.SEND, i1111IIl1ll1l111lIIl111lIl, bl, n, n2, f4)) {
                HoverInfo.request(WardrobeSectionPanel.t("wardrobe.look.share"), WardrobeSectionPanel.t("wardrobe.look.share.desc"));
            }
            if (!bl) {
                this.presetShare = null;
            }
        }
        if (n4 == 0) {
            this.presetSave = null;
        }
    }

    @Override
    protected String sectionDescription() {
        return "wardrobe.desc";
    }

    private static int __aetherealVaultGate() {
        return 23070;
    }

    @Override
    protected float entryEnter(int n, boolean bl) {
        if (__avt == 23070) {
            if (bl || this.getActiveTab() != 7) {
                return 1.0f;
            }
            return super.entryEnter(n, false);
        }
        throw new IllegalStateException();
    }

    private static float animate(Map<String, Animation> map, String string, boolean bl, long tracers) {
        float f;
        Animation ilIlll1llI1I11l11l111I1l1 = map.get(string);
        if (ilIlll1llI1I11l11l111I1l1 == null) {
            if (!bl) {
                return 0.0f;
            }
            ilIlll1llI1I11l11l111I1l1 = new Animation(tracers, 0.0f, Ill111IlI11l.ll1I1II1Il);
            map.put(string, ilIlll1llI1I11l11l111I1l1);
        }
        if ((f = ilIlll1llI1I11l11l111I1l1.II1Il11l111II11IIl(bl ? 1.0f : 0.0f)) < 0.004f && !bl) {
            map.remove(string);
            return 0.0f;
        }
        return f;
    }

    private void shareCurrent() {
        WardrobeManager iI1lllIl1lll = WardrobeSectionPanel.manager();
        if (iI1lllIl1lll == null || iI1lllIl1lll.l1IIIIlIIIl1llI11lI11ll() == 0) {
            return;
        }
        String string = WardrobeSectionPanel.text(this.presetInput()).strip();
        this.share(string.isEmpty() ? WardrobeSectionPanel.t("wardrobe.presets.defaultName") : string, iI1lllIl1lll.l1IlllIlI1IIIlll1llI11I1IIII().values(), null);
    }

    private static Color color(int n) {
        return new Color(n >> 16 & 0xFF, n >> 8 & 0xFF, n & 0xFF);
    }

    private List<WardrobeItem> filter(WardrobeManager iI1lllIl1lll, WardrobeSlot llI11l1l112) {
        String string = this.searchQuery();
        ArrayList<WardrobeItem> arrayList = new ArrayList<WardrobeItem>();
        for (WardrobeItem lIll1l1llIII1ll11ll1I11ll4 : iI1lllIl1lll.lll11lI1I1I().all()) {
            if (lIll1l1llIII1ll11ll1I11ll4.I11I1I1l1() != llI11l1l112 || !string.isEmpty() && !WardrobeSectionPanel.t(lIll1l1llIII1ll11ll1I11ll4.Il1llI1I()).toLowerCase(Locale.ROOT).contains(string) && !lIll1l1llIII1ll11ll1I11ll4.RotationManager().contains(string)) continue;
            arrayList.add(lIll1l1llIII1ll11ll1I11ll4);
        }
        arrayList.sort((lIll1l1llIII1ll11ll1I11ll2, lIll1l1llIII1ll11ll1I11ll3) -> Integer.compare(lIll1l1llIII1ll11ll1I11ll3.IlII1llll1lll11lIl1().lIIIlIlllII1I1Il1I1IlI(), lIll1l1llIII1ll11ll1I11ll2.IlII1llll1lll11lIl1().lIIIlIlllII1I1Il1I1IlI()));
        return arrayList;
    }

    private static void renderPet(WardrobeManager iI1lllIl1lll, WardrobeItem lIll1l1llIII1ll11ll1I11ll2, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, int n) {
        lIIIIIll1I1I1I lIIIIIll1I1I1I2 = iI1lllIl1lll.lll11lI1I1I().lIIl11l111lIIl1ll(lIll1l1llIII1ll11ll1I11ll2);
        if (lIIIIIll1I1I1I2 == null || lIIIIIll1I1I1I2.lIl1IlIl111IIIlIl1lIIlI1IlIl == null) {
            return;
        }
        float f = lIIIIIll1I1I1I2.lIl1IlIl111IIIlIl1lIIlI1IlIl.I1ll1Ill1l1I1() * iI1lllIl1lll.petScale.IlIIl1IIl1IlI1IIl1Il1();
        matrixStack.multiply((Quaternionfc)new Quaternionf().rotationY((float)Math.PI));
        matrixStack.scale(-1.0f, -1.0f, 1.0f);
        matrixStack.translate(0.0f, -1.501f, 0.0f);
        matrixStack.translate(0.95f, 1.5f, 0.35f);
        matrixStack.multiply((Quaternionfc)new Quaternionf().rotationY((float)Math.toRadians(-35.0)));
        matrixStack.scale(f, f, f);
        matrixStack.translate(0.0f, -1.5f, 0.0f);
        float f2 = (float)(System.nanoTime() / 1000000L % 1000000L) / 1000.0f;
        llllII11l1111IlI1l.II1Il11l111II11IIl(lIll1l1llIII1ll11ll1I11ll2, lIIIIIll1I1I1I2, matrixStack, orderedRenderCommandQueue, n, f2);
    }

    @Override
    protected int stripTabCount() {
        return 6;
    }

    private void section(WardrobeManager iI1lllIl1lll, WardrobeSlot llI11l1l112, String string, boolean bl) {
        List<WardrobeItem> list = this.filter(iI1lllIl1lll, llI11l1l112);
        list.removeIf(lIll1l1llIII1ll11ll1I11ll2 -> POLITICS.equals(lIll1l1llIII1ll11ll1I11ll2.l1lIIIIl1I()) != bl);
        WardrobeItem lIll1l1llIII1ll11ll1I11ll3 = iI1lllIl1lll.II1Il11l111II11IIl(llI11l1l112);
        boolean bl2 = lIll1l1llIII1ll11ll1I11ll3 != null && POLITICS.equals(lIll1l1llIII1ll11ll1I11ll3.l1lIIIIl1I()) == bl;
        this.caption(WardrobeSectionPanel.t(string) + " \u00b7 " + list.size() + (String)(bl2 ? " \u00b7 " + WardrobeSectionPanel.t(lIll1l1llIII1ll11ll1I11ll3.Il1llI1I()) : ""));
        this.cards(iI1lllIl1lll, list);
    }

    private void slide(NumberSetting ilIlIlIIIll1l1lIlIllII1, double range) {
        MojangApi l11lIlIIll1III12 = this.sliderTracks.get(ilIlIlIIIll1l1lIlIllII1);
        if (l11lIlIIll1III12 == null) {
            return;
        }
        float f = l11lIlIIll1III12.WeatherRenderer() + 3.0f;
        float f2 = l11lIlIIll1III12.width() - 6.0f;
        float f3 = Math.max(0.0f, Math.min(1.0f, (float)((range - (double)f) / (double)f2)));
        float f4 = ilIlIlIIIll1l1lIlIllII1.l1I1l1lIIlI1I1lIl11lI1I() + (ilIlIlIIIll1l1lIlIllII1.III11ll1llIlIlI1lllIIl111I1() - ilIlIlIIIll1l1lIlIllII1.l1I1l1lIIlI1I1lIl11lI1I()) * f3;
        float f5 = ilIlIlIIIll1l1lIlIllII1.I1IlIIl1lI1Il1ll11lI1II1l1lI1I() <= 0.0f ? 0.01f : ilIlIlIIIll1l1lIlIllII1.I1IlIIl1lI1Il1ll11lI1II1l1lI1I();
        float f6 = (float)Math.round(f4 / f5) * f5;
        ilIlIlIIIll1l1lIlIllII1.IllIIlIlllIIIIl1lIIl(Math.max(ilIlIlIIIll1l1lIlIllII1.l1I1l1lIIlI1I1lIl11lI1I(), Math.min(ilIlIlIIIll1l1lIlIllII1.III11ll1llIlIlI1lllIIl111I1(), f6)));
    }

    @Override
    protected void build() {
        this.tabs("wardrobe.category.pet", "wardrobe.category.clothing", "wardrobe.category.accessory", "wardrobe.category.character", "wardrobe.category.weapon", "wardrobe.category.item", "wardrobe.panel.looks", "wardrobe.panel.settings");
        this.tabIcons(MenuGlyph.ANIMAL, MenuGlyph.CHESTPLATE, MenuGlyph.TIMER, MenuGlyph.PROFILE, MenuGlyph.COMBAT, MenuGlyph.TOTEM, MenuGlyph.CONFIGS, MenuGlyph.INTERFACE);
        WardrobeManager iI1lllIl1lll = WardrobeSectionPanel.manager();
        if (iI1lllIl1lll == null) {
            return;
        }
        switch (this.getActiveTab()) {
            case 0: {
                this.section(iI1lllIl1lll, WardrobeSlot.lI1IlIIIIll111111IIIl1l11l1lI, true);
                break;
            }
            case 1: {
                this.subStrip(this.clothingSubs);
                int n = this.subs[1];
                if (n == 0) {
                    for (WardrobeSlot llI11l1l112 : DRESS) {
                        this.section(iI1lllIl1lll, llI11l1l112, false);
                    }
                    this.buildSets(iI1lllIl1lll);
                    break;
                }
                if (n <= DRESS.length) {
                    this.section(iI1lllIl1lll, DRESS[n - 1], false);
                    if (DRESS[n - 1] != WardrobeSlot.l1I11IlIl1l11llII1II11ll11) break;
                    this.caption("wardrobe.panel.capeHint");
                    break;
                }
                this.buildSets(iI1lllIl1lll);
                break;
            }
            case 2: {
                this.subStrip(this.accessorySubs);
                int n = this.subs[2];
                if (n == 0 || n == 1) {
                    this.section(iI1lllIl1lll, WardrobeSlot.lII1II11lIIIlI11llIll1l111Ill1, "wardrobe.slot.watch", lIll1l1llIII1ll11ll1I11ll2 -> !WardrobeSectionPanel.isBracelet(lIll1l1llIII1ll11ll1I11ll2));
                }
                if (n == 0 || n == 2) {
                    this.section(iI1lllIl1lll, WardrobeSlot.lII1II11lIIIlI11llIll1l111Ill1, "wardrobe.sub.bracelets", WardrobeSectionPanel::isBracelet);
                }
                if (n != 0 && n != 3) break;
                this.section(iI1lllIl1lll, WardrobeSlot.llIlllI1l1, false);
                break;
            }
            case 3: {
                this.subStrip(this.skinSubs);
                int n = this.subs[3];
                if (n != 2) {
                    this.section(iI1lllIl1lll, WardrobeSlot.I1l111llll, "wardrobe.panel.characters", false);
                }
                if (n != 1) {
                    this.section(iI1lllIl1lll, WardrobeSlot.I1l111llll, "wardrobe.panel.politics", true);
                }
                this.caption("wardrobe.panel.skinHides");
                break;
            }
            case 4: {
                this.subStrip(this.weaponSubs);
                int n = this.subs[4];
                if (n == 0) {
                    for (WardrobeSlot llI11l1l113 : WEAPONS) {
                        this.section(iI1lllIl1lll, llI11l1l113, false);
                    }
                    break;
                }
                this.section(iI1lllIl1lll, WEAPONS[Math.min(n, WEAPONS.length) - 1], false);
                break;
            }
            case 5: {
                this.subStrip(this.itemSubs);
                int n = this.subs[5];
                if (n == 0) {
                    for (WardrobeSlot llI11l1l114 : ITEMS) {
                        this.section(iI1lllIl1lll, llI11l1l114, false);
                    }
                    break;
                }
                this.section(iI1lllIl1lll, ITEMS[Math.min(n, ITEMS.length) - 1], false);
                break;
            }
            case 7: {
                this.buildSettings(iI1lllIl1lll);
                break;
            }
            default: {
                this.buildPresets(iI1lllIl1lll);
            }
        }
        this.buildAside(iI1lllIl1lll);
    }

    private WardrobeSlot subSlot() {
        int n;
        int n2 = this.getActiveTab();
        int n3 = n = n2 >= 0 && n2 < this.subs.length ? this.subs[n2] : 0;
        if (n <= 0) {
            return null;
        }
        return switch (n2) {
            case 1 -> {
                if (n <= DRESS.length) {
                    yield DRESS[n - 1];
                }
                yield null;
            }
            case 2 -> {
                if (n == 3) {
                    yield WardrobeSlot.llIlllI1l1;
                }
                yield WardrobeSlot.lII1II11lIIIlI11llIll1l111Ill1;
            }
            case 4 -> {
                if (n <= WEAPONS.length) {
                    yield WEAPONS[n - 1];
                }
                yield null;
            }
            case 5 -> {
                if (n <= ITEMS.length) {
                    yield ITEMS[n - 1];
                }
                yield null;
            }
            default -> null;
        };
    }

    @Override
    public boolean onHeaderButtonsClicked(double range, double d2, ll1111Il1l1l1lII111 ll1111Il1l1l1lII1112) {
        for (int i = 0; i < this.viewBounds.size(); ++i) {
            if (!this.viewBounds.get(i).contains(range, d2)) continue;
            if (i != this.activeView()) {
                this.selectTab(i == 1 ? 6 : (i == 2 ? 7 : this.catalogTab));
                II1Il11l111II11IIl.l1I1IlllIlI().Animation().l1IIIIl1lII1IlIIIll1(i, VIEWS.length);
            }
            return true;
        }
        return false;
    }

    private float lineIcon(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, SettingLine settingLine, MojangApi l11lIlIIll1III12, boolean bl, float f, float f2, ZenithStyle zenithStyle) {
        float f3 = l11lIlIIll1III12.WeatherRenderer() + 8.0f;
        if (settingLine.icon() != null) {
            Color i1111IIl1ll1l111lIIl111lIl = zenithStyle.getTextTertiary().lI11lIl11Il11111llll().IllI1l1l1(zenithStyle.getTextEnable().lI11lIl11Il11111llll(), f * 0.6f).IllI1l1l1(zenithStyle.getPrimaryColor().lI11lIl11Il11111llll(), bl ? 0.85f : 0.0f);
            settingLine.icon().draw(ilIlll1llI1I11l11l111I1l1, f3, l11lIlIIll1III12.WeatherPresets() + (l11lIlIIll1III12.height() - 6.0f) / 2.0f, i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll(f2));
        }
        return f3 + 12.0f;
    }

    private void share(String string2, Collection<String> collection, WardrobeManager.II1Il11l111II11IIl iI1Il11l111II11IIl) {
        CloudSocial lllllllll1l1Il11Il11l111l1l2 = WardrobeSectionPanel.social();
        if (lllllllll1l1Il11Il11l111l1l2 == null || collection.isEmpty() || this.shareWaitingAt != 0L) {
            return;
        }
        this.shareWaitingAt = System.currentTimeMillis();
        this.sharedPreset = iI1Il11l111II11IIl;
        this.sharedCode = "";
        if (iI1Il11l111II11IIl == null) {
            this.status(WardrobeSectionPanel.t("wardrobe.look.saving"), 0);
        }
        lllllllll1l1Il11Il11l111l1l2.II1Il11l111II11IIl(string2, new ArrayList<String>(collection), string -> GC.execute(() -> {
            if (this.shareWaitingAt == 0L) {
                return;
            }
            this.shareWaitingAt = 0L;
            if (string == null || string.isEmpty()) {
                this.sharedPreset = null;
                this.status(WardrobeSectionPanel.t("wardrobe.look.timeout"), 2);
                return;
            }
            if (WardrobeSectionPanel.GC.keyboard != null) {
                WardrobeSectionPanel.GC.keyboard.setClipboard((String)string);
            }
            String string2 = WardrobeSectionPanel.t("wardrobe.look.copied").replace("{c}", (CharSequence)string);
            if (iI1Il11l111II11IIl == null) {
                this.status(string2, 1);
            } else {
                this.sharedCode = string;
                this.sharedAt = System.currentTimeMillis();
            }
        }));
    }

    private int activeView() {
        int n = this.getActiveTab();
        return n == 6 ? 1 : (n == 7 ? 2 : 0);
    }

    private boolean iconButton(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, ZenithStyle zenithStyle, String string, MojangApi l11lIlIIll1III12, MenuGlyph menuGlyph, Color i1111IIl1ll1l111lIIl111lIl, boolean bl, int n, int n2, float f) {
        boolean bl2 = bl && l11lIlIIll1III12.contains(n, n2);
        float f2 = this.hot("guides:" + string, bl2);
        org.zenith.utility.render.display.base.II1Il11l111II11IIl iI1Il11l111II11IIl = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(Math.min(CARD_ROUND, l11lIlIIll1III12.height() / 2.0f));
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(l11lIlIIll1III12.WeatherRenderer(), l11lIlIIll1III12.WeatherPresets(), l11lIlIIll1III12.width(), l11lIlIIll1III12.height(), iI1Il11l111II11IIl, WardrobeSectionPanel.cardFill(zenithStyle, f2).IllI1l1l1(i1111IIl1ll1l111lIIl111lIl.CosmeticsCatalog(0.16f), f2 * 0.6f).I1lllIIlIlll(f));
        ilIlll1llI1I11l11l111I1l1.drawRoundedBorder(l11lIlIIll1III12.WeatherRenderer(), l11lIlIIll1III12.WeatherPresets(), l11lIlIIll1III12.width(), l11lIlIIll1III12.height(), 0.18f, iI1Il11l111II11IIl, zenithStyle.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(2.0f + f2 * 2.5f).IllI1l1l1(i1111IIl1ll1l111lIIl111lIl.CosmeticsCatalog(0.5f), f2).I1lllIIlIlll(f));
        Color i1111IIl1ll1l111lIIl111lIl2 = bl ? zenithStyle.getTextSecondary().lI11lIl11Il11111llll().IllI1l1l1(i1111IIl1ll1l111lIIl111lIl, f2) : zenithStyle.getTextTertiary().lI11lIl11Il11111llll().CosmeticsCatalog(0.5f);
        menuGlyph.draw(ilIlll1llI1I11l11l111I1l1, l11lIlIIll1III12.WeatherRenderer() + (l11lIlIIll1III12.width() - 6.0f) / 2.0f, l11lIlIIll1III12.WeatherPresets() + (l11lIlIIll1III12.height() - 6.0f) / 2.0f, i1111IIl1ll1l111lIIl111lIl2.I1lllIIlIlll(f));
        return bl2;
    }

    @Override
    public float getButtonWidth() {
        Font font = Fonts.NEW_MEDIUM.getFont(5.0f);
        float f = 0.0f;
        for (int i = 0; i < VIEWS.length; ++i) {
            f += WardrobeSectionPanel.viewWidth(font, i);
        }
        return f;
    }

    public void devTab(int n) {
        this.selectTab(n);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void renderCard(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, WardrobeManager iI1lllIl1lll, WardrobeItem lIll1l1llIII1ll11ll1I11ll2, boolean bl, float f, float f2, float f3, float f4, ZenithStyle zenithStyle) {
        Object object;
        boolean bl2;
        boolean bl3 = iI1lllIl1lll.II1Il11l111II11IIl(lIll1l1llIII1ll11ll1I11ll2);
        float f5 = WardrobeSectionPanel.animate(this.lift, lIll1l1llIII1ll11ll1I11ll2.RotationManager(), bl, 150L);
        float f6 = WardrobeSectionPanel.animate(this.worn, lIll1l1llIII1ll11ll1I11ll2.RotationManager(), bl3, 220L);
        Il1lll1IlI11III1 il1lll1IlI11III1 = lIll1l1llIII1ll11ll1I11ll2.IlII1llll1lll11lIl1();
        Color i1111IIl1ll1l111lIIl111lIl = WardrobeSectionPanel.color(il1lll1IlI11III1.I1lll11l());
        org.zenith.utility.render.display.base.II1Il11l111II11IIl iI1Il11l111II11IIl = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(6.0f);
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f, f2, f3, 88.0f, iI1Il11l111II11IIl, zenithStyle.getFieldSurfaceBackground().lI11lIl11Il11111llll().I1lllIIlIlll((2.2f + f5 * 1.6f + f6 * 2.2f) * f4));
        float f7 = 39.6f;
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f, f2 + 88.0f - f7, f3, f7, iI1Il11l111II11IIl, i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll((0.07f + f5 * 0.06f + f6 * 0.08f) * f4));
        float f8 = il1lll1IlI11III1.lIllIIIllIlII1ll1I1llI() ? 0.5f + 0.5f * (float)Math.sin((double)System.currentTimeMillis() / 420.0 + (double)f * 0.05) : 0.0f;
        Color i1111IIl1ll1l111lIIl111lIl2 = i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll((0.45f + f5 * 0.35f + f6 * 0.2f + f8 * 0.2f) * f4);
        ilIlll1llI1I11l11l111I1l1.drawRoundedBorder(f, f2, f3, 88.0f, 1.0f + f6 * 0.6f, iI1Il11l111II11IIl, i1111IIl1ll1l111lIIl111lIl2);
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f + 6.0f, f2, f3 - 12.0f, 1.6f, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(0.8f), i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll((0.8f + f8 * 0.2f) * f4));
        float f9 = 65.0f;
        float f10 = f + f3 / 2.0f;
        float f11 = f2 + f9 / 2.0f + 2.0f;
        float f12 = (Math.min(f3, f9) - 10.0f) * (1.0f + f5 * 0.08f);
        lIIIIIll1I1I1I lIIIIIll1I1I1I2 = iI1lllIl1lll.lll11lI1I1I().lIIl11l111lIIl1ll(lIll1l1llIII1ll11ll1I11ll2);
        boolean bl4 = bl2 = this.isFullyVisible() && this.thumbnails.II1Il11l111II11IIl(lIll1l1llIII1ll11ll1I11ll2, lIIIIIll1I1I1I2, f10, f11, f12, f + 1.0f, f2 + 1.0f, f + f3 - 1.0f, f2 + f9, f5);
        if (!bl2) {
            object = switch (lIll1l1llIII1ll11ll1I11ll2.I1I11lIIlIlII()) {
                case lI1lIl1I111II1l1II.I11Il1l11l11lII -> MenuGlyph.PVE;
                case lI1lIl1I111II1l1II.I111IllIIlI11I -> MenuGlyph.COMBAT;
                case lI1lIl1I111II1l1II.lIlII1llllI1I1 -> MenuGlyph.POTION;
                case lI1lIl1I111II1l1II.lI11I1I1l1ll11 -> MenuGlyph.PROFILE;
                case lI1lIl1I111II1l1II.Illl11IIIllI1111l1lII -> MenuGlyph.SHIELD;
                case lI1lIl1I111II1l1II.lI1Il1l1Ill1l11 -> MenuGlyph.TIMER;
                default -> MenuGlyph.COSMETICS;
            };
            ((MenuGlyph)((Object)object)).draw(ilIlll1llI1I11l11l111I1l1, f10 - 3.0f, f11 - 3.0f, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f4 * 0.6f));
        }
        if (f6 > 0.01f) {
            float f13 = 9.0f;
            float f14 = f + f3 - 4.0f - f13;
            ilIlll1llI1I11l11l111I1l1.pushMatrix();
            try {
                ilIlll1llI1I11l11l111I1l1.getMatrices().translate(f14 + f13 / 2.0f, f2 + 5.0f + f13 / 2.0f);
                ilIlll1llI1I11l11l111I1l1.getMatrices().scale(f6, f6);
                ilIlll1llI1I11l11l111I1l1.drawRoundedRect(-f13 / 2.0f, -f13 / 2.0f, f13, f13, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(f13 / 2.0f), i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll(f4));
                MenuGlyph.CHECK.draw(ilIlll1llI1I11l11l111I1l1, -3.0f, -3.0f, new Color(14, 14, 16).I1lllIIlIlll(f4));
            }
            finally {
                ilIlll1llI1I11l11l111I1l1.popMatrix();
            }
        }
        object = Fonts.NEW_MEDIUM.getFont(5.2f);
        Font font = Fonts.NEW_MEDIUM.getFont(4.4f);
        String string = WardrobeSectionPanel.fit((Font)object, WardrobeSectionPanel.t(lIll1l1llIII1ll11ll1I11ll2.Il1llI1I()), f3 - 8.0f);
        ilIlll1llI1I11l11l111I1l1.drawText((Font)object, string, f10 - ((Font)object).width(string) / 2.0f, f2 + f9 + 2.0f, zenithStyle.getTextSecondary().lI11lIl11Il11111llll().IllI1l1l1(zenithStyle.getTextEnable().lI11lIl11Il11111llll(), Math.max(f6, f5 * 0.5f)).I1lllIIlIlll(f4));
        String string2 = WardrobeSectionPanel.t(il1lll1IlI11III1.key()).toUpperCase(Locale.ROOT);
        ilIlll1llI1I11l11l111I1l1.drawText(font, string2, f10 - font.width(string2) / 2.0f, f2 + f9 + 2.0f + ((Font)object).height() + 1.5f, i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll(f4 * 0.9f));
        if (bl) {
            HoverInfo.request(WardrobeSectionPanel.t(lIll1l1llIII1ll11ll1I11ll2.Il1llI1I()), WardrobeSectionPanel.t(il1lll1IlI11III1.key()) + " \u00b7 " + WardrobeSectionPanel.t(lIll1l1llIII1ll11ll1I11ll2.I11I1I1l1().key()) + ". " + WardrobeSectionPanel.t(lIll1l1llIII1ll11ll1I11ll2.lI111l1I111()) + " " + WardrobeSectionPanel.t(bl3 ? "wardrobe.panel.unequip" : "wardrobe.panel.equip"));
        }
    }

    @Override
    public boolean keyPressed(int n, int n2, int n3) {
        if (this.presetName != null && this.presetName.isSelected()) {
            if (n == 256) {
                this.presetName.I1lIl1II11ll111l1lI1Il(false);
                return true;
            }
            if (n == 257 || n == 335) {
                this.savePreset();
                return true;
            }
            if (this.presetName.keyPressed(n, n2, n3)) {
                return true;
            }
        }
        if (this.lookInput != null && this.lookInput.isSelected()) {
            if (n == 256) {
                this.lookInput.I1lIl1II11ll111l1lI1Il(false);
                return true;
            }
            if (n == 257 || n == 335) {
                this.applyLook();
                return true;
            }
            if (this.lookInput.keyPressed(n, n2, n3)) {
                return true;
            }
        }
        return super.keyPressed(n, n2, n3);
    }

    private static String format(NumberSetting ilIlIlIIIll1l1lIlIllII1) {
        return WardrobeSectionPanel.format(ilIlIlIIIll1l1lIlIllII1, ilIlIlIIIll1l1lIlIllII1.IlIIl1IIl1IlI1IIl1Il1());
    }

    private void buildAside(WardrobeManager iI1lllIl1lll) {
        this.asideFull((ilIlll1llI1I11l11l111I1l1, n2, n3, f2, f3, f4, f5, zenithStyle) -> {
            boolean bl;
            Object object;
            WardrobeItem lIll1l1llIII1ll11ll1I11ll2;
            Font font = Fonts.NEW_MEDIUM.getFont(4.0f);
            ilIlll1llI1I11l11l111I1l1.drawText(font, HoverInfo.spaced(WardrobeSectionPanel.t("wardrobe.panel.fitting")), f2 + 8.0f, f3 + 4.0f, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f5));
            float f6 = f3 + 14.0f;
            float f7 = NLMenuScreen.contentBottom - HoverInfo.boxHeight() - (float)GuiStyle.PADDING.intValue();
            float f8 = f2 + 4.0f;
            float f9 = f4 - 8.0f;
            float f10 = Math.max(60.0f, f7 - f6);
            float f11 = Math.min(f10 / 2.55f, f9 / 1.3f);
            if (this.preview == null) {
                this.preview = new PlayerPreview3D(f8, f6, f9, f10);
                this.preview.setIdleSpin(10.0f);
                this.autoZoom = f11 / 60.0f;
                this.preview.setZoom(this.autoZoom);
            } else {
                this.preview.setBounds(f8, f6, f9, f10);
                if (Math.abs(this.preview.getZoom() - this.autoZoom) < 5.0E-4f) {
                    this.autoZoom = f11 / 60.0f;
                    this.preview.setZoom(this.autoZoom);
                }
            }
            this.previewFit = f11;
            this.preview.setMaxSize(f11 * 2.4f);
            WardrobeItem lIll1l1llIII1ll11ll1I11ll3 = lIll1l1llIII1ll11ll1I11ll2 = this.mainViewport() != null && this.mainViewport().contains(n2, n3) ? this.hovered : null;
            if (lIll1l1llIII1ll11ll1I11ll2 != null) {
                this.focusSlot = lIll1l1llIII1ll11ll1I11ll2.I11I1I1l1();
            }
            if (this.getActiveTab() == 0 && WardrobeSectionPanel.GC.player != null) {
                Object object2 = object = lIll1l1llIII1ll11ll1I11ll2 != null && lIll1l1llIII1ll11ll1I11ll2.I11I1I1l1() == WardrobeSlot.lI1IlIIIIll111111IIIl1l11l1lI ? lIll1l1llIII1ll11ll1I11ll2 : iI1lllIl1lll.II1Il11l111II11IIl(WardrobeSlot.lI1IlIIIIll111111IIIl1l11l1lI);
                if (object == null) {
                    List<WardrobeItem> list = this.filter(iI1lllIl1lll, WardrobeSlot.lI1IlIIIIll111111IIIl1l11l1lI);
                    Object object3 = object = list.isEmpty() ? null : list.get(0);
                }
                if (object != null && f5 > 0.01f && this.isFullyVisible()) {
                    long tracers = System.nanoTime();
                    float f12 = this.stageFrame == 0L ? 0.0f : Math.min(0.1f, (float)(tracers - this.stageFrame) / 1.0E9f);
                    this.stageFrame = tracers;
                    if (!this.stageDrag) {
                        this.stageYaw += f12 * 14.0f;
                    }
                    this.stageX0 = f8;
                    this.stageY0 = f6;
                    this.stageX1 = f8 + f9;
                    this.stageY1 = f6 + f10;
                    float f13 = f6 + f10 * 0.8f;
                    ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f8 + f9 * 0.2f, f13 - 4.0f, f9 * 0.6f, 8.0f, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(4.0f), new Color(0, 0, 0).I1lllIIlIlll(f5 * 0.25f));
                    this.stage.II1Il11l111II11IIl(ilIlll1llI1I11l11l111I1l1, (WardrobeItem)object, iI1lllIl1lll.lll11lI1I1I().lIIl11l111lIIl1ll((WardrobeItem)object), this.stageX0, this.stageY0, this.stageX1, this.stageY1, this.stageYaw, -14.0f);
                    if ((float)n2 >= this.stageX0 && (float)n2 <= this.stageX1 && (float)n3 >= this.stageY0 && (float)n3 <= this.stageY1) {
                        HoverInfo.request(WardrobeSectionPanel.t(((WardrobeItem)object).Il1llI1I()), WardrobeSectionPanel.t("wardrobe.panel.drag"));
                    }
                    return;
                }
            }
            this.applyFocus(iI1lllIl1lll);
            object = this.subSlot();
            boolean bl2 = bl = this.getActiveTab() == 4 || this.getActiveTab() == 5;
            Object object4 = lIll1l1llIII1ll11ll1I11ll2 != null && lIll1l1llIII1ll11ll1I11ll2.I11I1I1l1().I11Ill1lI1lllIllllIll1Il11Il() ? lIll1l1llIII1ll11ll1I11ll2.I11I1I1l1() : (object != null && ((WardrobeSlot)((Object)((Object)object))).I11Ill1lI1lllIllllIll1Il11Il() ? object : WardrobeSectionPanel.equippedHeldSlot(iI1lllIl1lll, this.getActiveTab() == 5 ? ITEMS : WEAPONS));
            this.preview.setForcedMainHand(bl && object4 != null ? ((WardrobeSlot)((Object)((Object)object4))).lIIII1I1ll11lllII11ll1l11l() : null);
            this.preview.setHideHeldItems(!bl);
            WardrobeItem lIll1l1llIII1ll11ll1I11ll4 = lIll1l1llIII1ll11ll1I11ll2 != null && lIll1l1llIII1ll11ll1I11ll2.I11I1I1l1() == WardrobeSlot.lI1IlIIIIll111111IIIl1l11l1lI ? lIll1l1llIII1ll11ll1I11ll2 : iI1lllIl1lll.II1Il11l111II11IIl(WardrobeSlot.lI1IlIIIIll111111IIIl1l11l1lI);
            boolean bl3 = this.getActiveTab() == 1 && (object == WardrobeSlot.l1I11IlIl1l11llII1II11ll11 || lIll1l1llIII1ll11ll1I11ll2 != null && lIll1l1llIII1ll11ll1I11ll2.I11I1I1l1() == WardrobeSlot.l1I11IlIl1l11llII1II11ll11);
            this.preview.setQueueOverlay(lIll1l1llIII1ll11ll1I11ll4 == null || this.getActiveTab() == 2 || bl3 ? null : (matrixStack, orderedRenderCommandQueue, n, livingEntity, f) -> WardrobeSectionPanel.renderPet(iI1lllIl1lll, lIll1l1llIII1ll11ll1I11ll4, matrixStack, orderedRenderCommandQueue, n));
            if (WardrobeSectionPanel.GC.player == null) {
                Font font2 = Fonts.NEW_REGULAR.getFont(5.0f);
                String string = WardrobeSectionPanel.t("wardrobe.panel.enterWorld");
                ilIlll1llI1I11l11l111I1l1.drawText(font2, string, f2 + (f4 - font2.width(string)) / 2.0f, f6 + f10 / 2.0f - 3.0f, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f5));
                return;
            }
            if (f5 > 0.01f && this.isFullyVisible()) {
                ilIlll1llI1I11l11l111I1l1.enableScissor(f8, f6, f8 + f9, f6 + f10);
                RenderState.IIlIlll11I1III1IIlIl111111ll(1.0f, 1.0f, 1.0f, f5);
                iI1lllIl1lll.l1lll11l1l(lIll1l1llIII1ll11ll1I11ll2);
                iI1lllIl1lll.I111IIll11l(true);
                try {
                    this.preview.render(ilIlll1llI1I11l11l111I1l1, WardrobeSectionPanel.GC.player, n2, n3);
                }
                finally {
                    iI1lllIl1lll.I111IIll11l(false);
                    iI1lllIl1lll.l1lll11l1l(null);
                    RenderState.IIlIlll11I1III1IIlIl111111ll(1.0f, 1.0f, 1.0f, 1.0f);
                }
                ilIlll1llI1I11l11l111I1l1.disableScissor();
            }
            if ((float)n2 >= f8 && (float)n2 <= f8 + f9 && (float)n3 >= f6 && (float)n3 <= f6 + f10) {
                HoverInfo.request(WardrobeSectionPanel.t("wardrobe.panel.fitting"), WardrobeSectionPanel.t("wardrobe.panel.drag") + " " + WardrobeSectionPanel.t("wardrobe.panel.tryOn"));
            }
        });
    }

    private static WardrobeManager manager() {
        return WardrobeManager.l1llI1II111();
    }

    private static boolean isBracelet(WardrobeItem lIll1l1llIII1ll11ll1I11ll2) {
        String string = lIll1l1llIII1ll11ll1I11ll2.RotationManager();
        return "bracelet".equals(lIll1l1llIII1ll11ll1I11ll2.l1lIIIIl1I()) || string.startsWith("watch_tennis") || string.contains("bracelet");
    }

    @Override
    protected String emptyText() {
        return "wardrobe.panel.empty";
    }

    private void focus(float f, float f2, float f3) {
        this.preview.setFocus(f, Math.max(1.0f, f2 * 66.0f / Math.max(1.0f, this.previewFit)), f3);
    }

    private static WardrobeSlot equippedHeldSlot(WardrobeManager iI1lllIl1lll, WardrobeSlot[] llI11l1l11Array) {
        for (WardrobeSlot llI11l1l112 : llI11l1l11Array) {
            if (iI1lllIl1lll.II1Il11l111II11IIl(llI11l1l112) == null) continue;
            return llI11l1l112;
        }
        return llI11l1l11Array[0];
    }

    @Override
    public boolean mouseScrolled(double range, double d2, double d3, double d4) {
        if (this.preview != null && this.preview.onMouseScrolled(range, d2, d4)) {
            return true;
        }
        return super.mouseScrolled(range, d2, d3, d4);
    }

    private void expireShare() {
        if (this.shareWaitingAt != 0L && System.currentTimeMillis() - this.shareWaitingAt > 8000L) {
            this.shareWaitingAt = 0L;
            this.sharedPreset = null;
            this.status(WardrobeSectionPanel.t("wardrobe.look.timeout"), 2);
        }
    }

    private void renderLookCard(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, float f, float f2, float f3, float f4, ZenithStyle zenithStyle) {
        float f5;
        boolean bl;
        MojangApi l11lIlIIll1III12 = new MojangApi(f + 8.0f, f2 + 2.0f, f3 - 16.0f, 64.0f);
        WardrobeSectionPanel.card(ilIlll1llI1I11l11l111I1l1, zenithStyle, l11lIlIIll1III12.WeatherRenderer(), l11lIlIIll1III12.WeatherPresets(), l11lIlIIll1III12.width(), l11lIlIIll1III12.height(), 0.0f, f4);
        Font font = Fonts.NEW_REGULAR.getFont(5.0f);
        Color i1111IIl1ll1l111lIIl111lIl = zenithStyle.getTextTertiary().lI11lIl11Il11111llll();
        float f6 = l11lIlIIll1III12.WeatherRenderer() + 8.0f;
        if (WardrobeSectionPanel.social() == null) {
            float f7 = 18.0f;
            float f8 = l11lIlIIll1III12.WeatherPresets() + (l11lIlIIll1III12.height() - f7) / 2.0f;
            WardrobeSectionPanel.tile(ilIlll1llI1I11l11l111I1l1, zenithStyle, f6, f8, f7, i1111IIl1ll1l111lIIl111lIl, 0.4f, f4);
            MenuGlyph.CLOUD.draw(ilIlll1llI1I11l11l111I1l1, f6 + (f7 - 6.0f) / 2.0f, f8 + (f7 - 6.0f) / 2.0f, i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll(f4));
            Font font2 = Fonts.NEW_MEDIUM.getFont(5.6f);
            float f9 = f6 + f7 + 7.0f;
            float f10 = l11lIlIIll1III12.WeatherRenderer() + l11lIlIIll1III12.width() - 8.0f - f9;
            float f11 = font2.height() + 2.5f + font.height();
            float f12 = l11lIlIIll1III12.WeatherPresets() + (l11lIlIIll1III12.height() - f11) / 2.0f;
            ilIlll1llI1I11l11l111I1l1.drawText(font2, font2.clip(WardrobeSectionPanel.t("wardrobe.look.offline"), f10), f9, f12, zenithStyle.getTextSecondary().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
            ilIlll1llI1I11l11l111I1l1.drawText(font, font.clip(WardrobeSectionPanel.t("wardrobe.look.offline.desc"), f10), f9, f12 + font2.height() + 2.5f, i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll(f4));
            return;
        }
        if (this.lookWaiting && System.currentTimeMillis() - this.lookStatusAt > 8000L) {
            this.lookWaiting = false;
            this.lookStatus(WardrobeSectionPanel.t("wardrobe.look.timeout"), 2);
        }
        ilIlll1llI1I11l11l111I1l1.drawText(font, font.clip(WardrobeSectionPanel.t("wardrobe.look.hint"), l11lIlIIll1III12.width() - 16.0f), f6, l11lIlIIll1III12.WeatherPresets() + 7.0f, i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll(f4));
        float f13 = l11lIlIIll1III12.WeatherPresets() + 7.0f + font.height() + 5.0f;
        Font font3 = Fonts.NEW_MEDIUM.getFont(5.2f);
        String string = WardrobeSectionPanel.t("wardrobe.look.apply");
        float f14 = font3.width(string) + 26.0f;
        this.lookApply = new MojangApi(l11lIlIIll1III12.WeatherRenderer() + l11lIlIIll1III12.width() - 8.0f - f14, f13, f14, 18.0f);
        this.lookField = new MojangApi(f6, f13, this.lookApply.WeatherRenderer() - 4.0f - f6, 18.0f);
        this.field(ilIlll1llI1I11l11l111I1l1, zenithStyle, this.lookInput(), this.lookField, MenuGlyph.CODE, "lf", f4);
        boolean bl2 = bl = !this.lookWaiting && WardrobeSectionPanel.text(this.lookInput()).strip().length() >= 4;
        if (this.button(ilIlll1llI1I11l11l111I1l1, zenithStyle, "lookApply", this.lookApply, MenuGlyph.ACTION, string, 0, bl, n, n2, f4)) {
            HoverInfo.request(string, WardrobeSectionPanel.t("wardrobe.look.apply.desc"));
        }
        if (!bl) {
            this.lookApply = null;
        }
        float f15 = f5 = this.lookStatus.isEmpty() ? 0.0f : WardrobeSectionPanel.statusFade(this.lookStatusAt, this.lookWaiting);
        if (f5 > 0.01f) {
            float f16 = f13 + 18.0f + 5.0f;
            Color i1111IIl1ll1l111lIIl111lIl2 = WardrobeSectionPanel.statusColor(this.lookStatusKind, zenithStyle).I1lllIIlIlll(f4 * f5);
            MenuGlyph menuGlyph = this.lookStatusKind == 1 ? MenuGlyph.CHECK : (this.lookStatusKind == 2 ? MenuGlyph.WARNING : MenuGlyph.CLOUD);
            menuGlyph.draw(ilIlll1llI1I11l11l111I1l1, f6, f16 + (font.height() - 6.0f) / 2.0f, i1111IIl1ll1l111lIIl111lIl2);
            ilIlll1llI1I11l11l111I1l1.drawText(font, font.clip(this.lookStatus, l11lIlIIll1III12.width() - 26.0f), f6 + 6.0f + 4.0f, f16, i1111IIl1ll1l111lIIl111lIl2);
        }
    }

    static {
        __avt = WardrobeSectionPanel.__aetherealVaultGate();
        DRESS = new WardrobeSlot[]{WardrobeSlot.IlIll1l11l111lI1, WardrobeSlot.lllllII11IIlIlll1ll1I111l1I, WardrobeSlot.I1l1lIIlIl11lll11l1lll, WardrobeSlot.IlIl111lll1IIIIlll1llll, WardrobeSlot.l1I11IlIl1l11llII1II11ll11};
        ACCESSORIES = new WardrobeSlot[]{WardrobeSlot.lII1II11lIIIlI11llIll1l111Ill1, WardrobeSlot.llIlllI1l1};
        WEAPONS = new WardrobeSlot[]{WardrobeSlot.I1l1llIl11I1I1I1lIll11ll, WardrobeSlot.l11lIII11ll1, WardrobeSlot.l1llIlI1IlI11I1l11Il1111Il1lI, WardrobeSlot.I1IIIllll1, WardrobeSlot.I1IlIllIIIIIl1I, WardrobeSlot.l111IIlIllIl};
        ITEMS = new WardrobeSlot[]{WardrobeSlot.lI1l111lI1I1llll1lI, WardrobeSlot.l1IlI1IIlII1IIll11lI1ll, WardrobeSlot.IIll1I1lll1IlI11lIlII1l1I, WardrobeSlot.IIlIIllIl11, WardrobeSlot.II111lIIIll1l1III11ll1IIl, WardrobeSlot.IIIlIl11IIIlIIlIIIIlI1lIII};
        VIEWS = new String[]{"wardrobe.panel.catalog", "wardrobe.panel.looks", "wardrobe.panel.settings"};
        VIEW_ICONS = new MenuGlyph[]{MenuGlyph.ITEMS, MenuGlyph.CONFIGS, MenuGlyph.INTERFACE};
    }

    @Override
    public void tick() {
        WardrobeManager iI1lllIl1lll = WardrobeSectionPanel.manager();
        if (iI1lllIl1lll == null) {
            return;
        }
        String string = this.searchQuery();
        if (iI1lllIl1lll.version() != this.lastVersion || !string.equals(this.lastSearch)) {
            this.lastVersion = iI1lllIl1lll.version();
            this.lastSearch = string;
            this.invalidate();
        }
    }

    @Override
    protected void selectTab(int n) {
        if (n < 6) {
            this.catalogTab = n;
        }
        if (this.preview != null) {
            this.preview.resetRotation();
        }
        this.lift.clear();
        this.hovered = null;
        this.focusSlot = null;
        this.stage.reset();
        super.selectTab(n);
        this.shown();
    }

    @Override
    public boolean onMouseClicked(double range, double d2, ll1111Il1l1l1lII111 ll1111Il1l1l1lII1112) {
        int n;
        int n2;
        if (this.subBounds != null && this.shownSubs != null && this.subBounds.contains(range, d2)) {
            n2 = this.shownSubs.hovered();
            n = this.getActiveTab();
            if (n2 >= 0 && n >= 0 && n < this.subs.length) {
                if (n2 != this.subs[n]) {
                    this.subs[n] = n2;
                    this.focusSlot = this.subSlot();
                    this.hovered = null;
                    this.lift.clear();
                    this.resetScroll();
                    this.invalidate();
                }
                II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
                return true;
            }
        }
        if (this.getActiveTab() == 6) {
            n2 = this.presetField != null && this.presetField.contains(range, d2) ? 1 : 0;
            n = this.lookField != null && this.lookField.contains(range, d2) ? 1 : 0;
            this.presetInput().I1lIl1II11ll111l1lI1Il(n2 != 0);
            this.lookInput().I1lIl1II11ll111l1lI1Il(n != 0);
            if (n2 != 0 || n != 0) {
                II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
                return true;
            }
            if (ll1111Il1l1l1lII1112 == ll1111Il1l1l1lII111.vZ && this.presetSave != null && this.presetSave.contains(range, d2)) {
                this.pressButton("presetSave", range, d2);
                this.savePreset();
                II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
                return true;
            }
            if (ll1111Il1l1l1lII1112 == ll1111Il1l1l1lII111.vZ && this.presetShare != null && this.presetShare.contains(range, d2)) {
                this.shareCurrent();
                II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
                return true;
            }
            if (ll1111Il1l1l1lII1112 == ll1111Il1l1l1lII111.vZ && this.lookApply != null && this.lookApply.contains(range, d2)) {
                this.pressButton("lookApply", range, d2);
                this.applyLook();
                II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
                return true;
            }
            if (ll1111Il1l1l1lII1112 == ll1111Il1l1l1lII111.vZ && this.undressBounds != null && this.undressBounds.contains(range, d2)) {
                WardrobeManager iI1lllIl1lll = WardrobeSectionPanel.manager();
                if (iI1lllIl1lll != null) {
                    iI1lllIl1lll.IlI1I11I1II111();
                    this.invalidate();
                }
                II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(true);
                return true;
            }
            for (Map.Entry<MojangApi, WardrobeItem> entry : this.wornTiles.entrySet()) {
                if (!entry.getKey().contains(range, d2)) continue;
                WardrobeManager iI1lllIl1lll = WardrobeSectionPanel.manager();
                if (iI1lllIl1lll != null) {
                    iI1lllIl1lll.IllI1l1l1(entry.getValue());
                    this.invalidate();
                }
                II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(true);
                return true;
            }
            for (Map.Entry<WardrobeManager.II1Il11l111II11IIl, MojangApi> entry : this.shareBounds.entrySet()) {
                if (!entry.getValue().contains(range, d2)) continue;
                WardrobeManager.II1Il11l111II11IIl iI1Il11l111II11IIl = entry.getKey();
                this.share(iI1Il11l111II11IIl.name(), iI1Il11l111II11IIl.lll11llll1l().values(), iI1Il11l111II11IIl);
                II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
                return true;
            }
            for (Map.Entry<String, MojangApi> entry : this.deleteBounds.entrySet()) {
                if (!entry.getValue().contains(range, d2)) continue;
                WardrobeManager iI1lllIl1lll = WardrobeSectionPanel.manager();
                if (iI1lllIl1lll == null) {
                    return true;
                }
                if (this.armedDelete.equals(entry.getKey()) && System.currentTimeMillis() - this.armedAt < 3000L) {
                    for (WardrobeManager.II1Il11l111II11IIl iI1Il11l111II11IIl : iI1lllIl1lll.IlI1l1Il1l1Ill1Ill1IlIIlll()) {
                        if (!entry.getKey().equals("pr:" + iI1Il11l111II11IIl.name() + ":" + iI1Il11l111II11IIl.Ill11lI1lIlllIl())) continue;
                        iI1lllIl1lll.l1I1IlllIlI(iI1Il11l111II11IIl);
                        II1Il11l111II11IIl.l1I1IlllIlI().lIIll1llIll11I11Il().llI1llllIllIlll1l1lI11lIIIl();
                        break;
                    }
                    this.armedDelete = "";
                    this.invalidate();
                } else {
                    this.armedDelete = entry.getKey();
                    this.armedAt = System.currentTimeMillis();
                }
                II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(true);
                return true;
            }
        }
        if (this.getActiveTab() == 7 && ll1111Il1l1l1lII1112 == ll1111Il1l1l1lII111.vZ) {
            WardrobeManager iI1lllIl1lll = WardrobeSectionPanel.manager();
            for (Map.Entry<MojangApi, NumberSetting> entry : this.resetBounds.entrySet()) {
                if (iI1lllIl1lll == null || !entry.getKey().contains(range, d2)) continue;
                entry.getValue().IllIIlIlllIIIIl1lIIl(iI1lllIl1lll.II1Il11l111II11IIl(entry.getValue()));
                II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
                return true;
            }
            for (Map.Entry<Object, Object> entry : this.sliderTracks.entrySet()) {
                if (!((MojangApi)entry.getValue()).contains(range, d2)) continue;
                this.draggingSlider = (NumberSetting)entry.getKey();
                this.slide(this.draggingSlider, range);
                return true;
            }
            for (Map.Entry<Object, Object> entry : this.toggleBounds.entrySet()) {
                if (!((MojangApi)entry.getKey()).contains(range, d2)) continue;
                ((BooleanSetting)entry.getValue()).toggle();
                II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
                return true;
            }
            if (iI1lllIl1lll != null && this.resetAllBounds != null && this.resetAllBounds.contains(range, d2)) {
                if (System.currentTimeMillis() - this.resetArmedAt < 3000L) {
                    iI1lllIl1lll.I1lI11ll1111II1111Il1IlIlII1();
                    this.resetArmedAt = 0L;
                } else {
                    this.resetArmedAt = System.currentTimeMillis();
                }
                II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(true);
                return true;
            }
        }
        if (this.getActiveTab() == 0 && range >= (double)this.stageX0 && range <= (double)this.stageX1 && d2 >= (double)this.stageY0 && d2 <= (double)this.stageY1 && this.stageX1 > this.stageX0) {
            this.stageDrag = true;
            return true;
        }
        if (this.preview != null && this.preview.onMouseClicked(range, d2, ll1111Il1l1l1lII1112.II11llI1lllIII11llIIllIIIIl())) {
            return true;
        }
        return super.onMouseClicked(range, d2, ll1111Il1l1l1lII1112);
    }

    private void toggle(WardrobeManager iI1lllIl1lll) {
        WardrobeItem lIll1l1llIII1ll11ll1I11ll2 = this.hovered;
        if (lIll1l1llIII1ll11ll1I11ll2 == null) {
            return;
        }
        iI1lllIl1lll.IllI1l1l1(lIll1l1llIII1ll11ll1I11ll2);
        this.invalidate();
    }

    private void applyLook() {
        WardrobeManager iI1lllIl1lll = WardrobeSectionPanel.manager();
        CloudSocial lllllllll1l1Il11Il11l111l1l2 = WardrobeSectionPanel.social();
        if (iI1lllIl1lll == null || lllllllll1l1Il11Il11l111l1l2 == null || this.lookWaiting) {
            return;
        }
        String string = WardrobeSectionPanel.text(this.lookInput()).strip();
        if (string.length() < 4) {
            this.lookStatus(WardrobeSectionPanel.t("wardrobe.look.badCode"), 2);
            return;
        }
        this.lookWaiting = true;
        this.lookStatus(WardrobeSectionPanel.t("wardrobe.look.loading"), 0);
        lllllllll1l1Il11Il11l111l1l2.l1I1IlllIlI(string, lIIl11l111lIIl1ll2 -> GC.execute(() -> {
            if (!this.lookWaiting) {
                return;
            }
            this.lookWaiting = false;
            if (lIIl11l111lIIl1ll2 == null || lIIl11l111lIIl1ll2.IIlI1lIlI1I1l1I11l1lII1IIlI().isEmpty()) {
                this.lookStatus(WardrobeSectionPanel.t("wardrobe.look.missing"), 2);
                return;
            }
            int n = iI1lllIl1lll.l1IIl11lI(lIIl11l111lIIl1ll2.IIlI1lIlI1I1l1I11l1lII1IIlI());
            this.lookStatus(WardrobeSectionPanel.t("wardrobe.look.applied").replace("{n}", String.valueOf(n)).replace("{o}", lIIl11l111lIIl1ll2.I11llllI1I1lII1Ill1().isEmpty() ? "?" : lIIl11l111lIIl1ll2.I11llllI1I1lII1Ill1()).replace("{t}", lIIl11l111lIIl1ll2.name().isEmpty() ? lIIl11l111lIIl1ll2.Ill1lI1l1IlI1ll1llll() : lIIl11l111lIIl1ll2.name()), 1);
            this.lookInput().setText("");
            this.lookInput().llIl1l1lII1IllIIlI1(0);
            this.invalidate();
        }));
    }

    private void rowHover(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, MojangApi l11lIlIIll1III12, float f, float f2, ZenithStyle zenithStyle) {
        if (f > 0.01f) {
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(l11lIlIIll1III12.WeatherRenderer() + 2.0f, l11lIlIIll1III12.WeatherPresets() + 1.0f, l11lIlIIll1III12.width() - 4.0f, l11lIlIIll1III12.height() - 2.0f, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(CARD_ROUND - 1.0f), zenithStyle.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(f2 * 0.45f * f));
        }
    }

    private void section(WardrobeManager iI1lllIl1lll, WardrobeSlot llI11l1l112, boolean bl) {
        List<WardrobeItem> list = this.filter(iI1lllIl1lll, llI11l1l112);
        String string = bl ? WardrobeSectionPanel.t(llI11l1l112.I1I11lIIlIlII().key()) : WardrobeSectionPanel.t(llI11l1l112.key());
        WardrobeItem lIll1l1llIII1ll11ll1I11ll2 = iI1lllIl1lll.II1Il11l111II11IIl(llI11l1l112);
        this.caption(string + " \u00b7 " + list.size() + (String)(lIll1l1llIII1ll11ll1I11ll2 != null ? " \u00b7 " + WardrobeSectionPanel.t(lIll1l1llIII1ll11ll1I11ll2.Il1llI1I()) : ""));
        this.cards(iI1lllIl1lll, list);
    }

    private void cards(WardrobeManager iI1lllIl1lll, List<WardrobeItem> list) {
        if (list.isEmpty()) {
            this.info("wardrobe.panel.soon", () -> "", "wardrobe.panel.soon.desc");
            this.gap(5.0f);
            return;
        }
        this.grid(iI1lllIl1lll, list);
        this.gap(5.0f);
    }

    @Override
    public boolean onMouseReleased(double range, double d2, ll1111Il1l1l1lII111 ll1111Il1l1l1lII1112) {
        this.stageDrag = false;
        if (this.draggingSlider != null) {
            this.draggingSlider = null;
            II1Il11l111II11IIl.l1I1IlllIlI().lIIll1llIll11I11Il().llI1llllIllIlll1l1lI11lIIIl();
        }
        if (this.preview != null) {
            this.preview.onMouseReleased(range, d2, ll1111Il1l1l1lII1112.II11llI1lllIII11llIIllIIIIl());
        }
        return super.onMouseReleased(range, d2, ll1111Il1l1l1lII1112);
    }

    @Override
    protected boolean pressFeedback() {
        if (__avt == 23070) {
            return false;
        }
        throw new IllegalStateException();
    }

    private void miniTile(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, WardrobeManager iI1lllIl1lll, WardrobeItem lIll1l1llIII1ll11ll1I11ll2, MojangApi l11lIlIIll1III12, String string, boolean bl, float f, ZenithStyle zenithStyle) {
        boolean bl2;
        float f2 = this.hot(string, bl);
        Color i1111IIl1ll1l111lIIl111lIl = WardrobeSectionPanel.color(lIll1l1llIII1ll11ll1I11ll2.IlII1llll1lll11lIl1().I1lll11l());
        org.zenith.utility.render.display.base.II1Il11l111II11IIl iI1Il11l111II11IIl = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(Math.min(4.0f, l11lIlIIll1III12.width() / 3.0f));
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(l11lIlIIll1III12.WeatherRenderer(), l11lIlIIll1III12.WeatherPresets(), l11lIlIIll1III12.width(), l11lIlIIll1III12.height(), iI1Il11l111II11IIl, zenithStyle.getPanelLeftBackground().lI11lIl11Il11111llll().IllI1l1l1(i1111IIl1ll1l111lIIl111lIl.CosmeticsCatalog(0.3f), 0.2f + f2 * 0.3f).I1lllIIlIlll(f));
        ilIlll1llI1I11l11l111I1l1.drawRoundedBorder(l11lIlIIll1III12.WeatherRenderer(), l11lIlIIll1III12.WeatherPresets(), l11lIlIIll1III12.width(), l11lIlIIll1III12.height(), 0.15f + f2 * 0.15f, iI1Il11l111II11IIl, i1111IIl1ll1l111lIIl111lIl.IllI1l1l1(DANGER, f2).CosmeticsCatalog(0.3f + f2 * 0.5f).I1lllIIlIlll(f));
        float f3 = l11lIlIIll1III12.WeatherRenderer() + l11lIlIIll1III12.width() / 2.0f;
        float f4 = l11lIlIIll1III12.WeatherPresets() + l11lIlIIll1III12.height() / 2.0f;
        lIIIIIll1I1I1I lIIIIIll1I1I1I2 = iI1lllIl1lll.lll11lI1I1I().lIIl11l111lIIl1ll(lIll1l1llIII1ll11ll1I11ll2);
        boolean bl3 = bl2 = this.isFullyVisible() && this.thumbnails.II1Il11l111II11IIl(lIll1l1llIII1ll11ll1I11ll2, lIIIIIll1I1I1I2, f3, f4, l11lIlIIll1III12.width() - 3.0f, l11lIlIIll1III12.WeatherRenderer() + 0.5f, l11lIlIIll1III12.WeatherPresets() + 0.5f, l11lIlIIll1III12.WeatherRenderer() + l11lIlIIll1III12.width() - 0.5f, l11lIlIIll1III12.WeatherPresets() + l11lIlIIll1III12.height() - 0.5f, f2);
        if (!bl2) {
            WardrobeSectionPanel.glyphFor(lIll1l1llIII1ll11ll1I11ll2).draw(ilIlll1llI1I11l11l111I1l1, f3 - 3.0f, f4 - 3.0f, i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll(f * 0.8f));
        }
        float f5 = Math.max(2.4f, l11lIlIIll1III12.width() * 0.16f);
        WardrobeSectionPanel.dot(ilIlll1llI1I11l11l111I1l1, l11lIlIIll1III12.WeatherRenderer() + l11lIlIIll1III12.width() - f5 * 0.9f, l11lIlIIll1III12.WeatherPresets() + l11lIlIIll1III12.height() - f5 * 0.9f, f5, i1111IIl1ll1l111lIIl111lIl, 0.0f, f);
    }

    private void savePreset() {
        int n;
        WardrobeManager iI1lllIl1lll = WardrobeSectionPanel.manager();
        if (iI1lllIl1lll == null) {
            return;
        }
        if (iI1lllIl1lll.l1IIIIlIIIl1llI11lI11ll() == 0) {
            this.status(WardrobeSectionPanel.t("wardrobe.presets.nothing"), 2);
            return;
        }
        Object object = WardrobeSectionPanel.text(this.presetInput()).strip();
        if (((String)object).isEmpty()) {
            n = iI1lllIl1lll.IlI1l1Il1l1Ill1Ill1IlIIlll().size() + 1;
            while (iI1lllIl1lll.III1II11I111((String)(object = WardrobeSectionPanel.t("wardrobe.presets.defaultName") + " " + n++))) {
            }
        }
        n = iI1lllIl1lll.III1II11I111((String)object);
        iI1lllIl1lll.I1l11111lII11I1ll11lIlII((String)object);
        this.presetInput().setText("");
        this.presetInput().llIl1l1lII1IllIIlI1(0);
        this.presetInput().I1lIl1II11ll111l1lI1Il(false);
        this.status(WardrobeSectionPanel.t(n != 0 ? "wardrobe.presets.replaced" : "wardrobe.presets.saved").replace("{n}", (CharSequence)object), 1);
        II1Il11l111II11IIl.l1I1IlllIlI().lIIll1llIll11I11Il().llI1llllIllIlll1l1lI11lIIIl();
        this.invalidate();
    }

    private static MenuGlyph glyphFor(WardrobeItem lIll1l1llIII1ll11ll1I11ll2) {
        return switch (lIll1l1llIII1ll11ll1I11ll2.I1I11lIIlIlII()) {
            case lI1lIl1I111II1l1II.I11Il1l11l11lII -> MenuGlyph.PVE;
            case lI1lIl1I111II1l1II.I111IllIIlI11I -> MenuGlyph.COMBAT;
            case lI1lIl1I111II1l1II.lIlII1llllI1I1 -> MenuGlyph.POTION;
            case lI1lIl1I111II1l1II.lI11I1I1l1ll11 -> MenuGlyph.PROFILE;
            case lI1lIl1I111II1l1II.Illl11IIIllI1111l1lII -> MenuGlyph.SHIELD;
            case lI1lIl1I111II1l1II.lI1Il1l1Ill1l11 -> MenuGlyph.TIMER;
            default -> MenuGlyph.COSMETICS;
        };
    }

    private void isBracelet(WardrobeManager iI1lllIl1lll) {
    }

    private void buildSets(WardrobeManager iI1lllIl1lll) {
        List<II111I1llI1l1> list = iI1lllIl1lll.lll11lI1I1I().llI1111lI1l1IIlllII1I11l1II();
        if (list.isEmpty()) {
            this.caption("wardrobe.panel.sets");
            this.info("wardrobe.panel.soon", () -> "", "wardrobe.panel.soon.desc");
            return;
        }
        this.caption(WardrobeSectionPanel.t("wardrobe.panel.sets") + " \u00b7 " + list.size());
        for (II111I1llI1l1 iI111I1llI1l1 : list) {
            this.row(iI111I1llI1l1.Il1llI1I()).icon(MenuGlyph.COSMETICS).value(() -> iI111I1llI1l1.pieces().size() + " " + WardrobeSectionPanel.t("gui.unit.pieces")).description(iI111I1llI1l1.lllIl1l1I()).selected(() -> iI1lllIl1lll.CaptchaLogger(iI1lllIl1lll.MojangApi(null, true)) == iI111I1llI1l1).onClick(() -> {
                iI1lllIl1lll.II1Il11l111II11IIl(iI111I1llI1l1);
                this.invalidate();
            }).add();
        }
    }

    private static List<WardrobeItem> worn(WardrobeManager iI1lllIl1lll) {
        ArrayList<WardrobeItem> arrayList = new ArrayList<WardrobeItem>();
        for (WardrobeSlot llI11l1l112 : WardrobeSlot.values()) {
            WardrobeItem lIll1l1llIII1ll11ll1I11ll2 = iI1lllIl1lll.II1Il11l111II11IIl(llI11l1l112);
            if (lIll1l1llIII1ll11ll1I11ll2 == null) continue;
            arrayList.add(lIll1l1llIII1ll11ll1I11ll2);
        }
        return arrayList;
    }

    private boolean field(char c, int n) {
        return false;
    }

    private void buildSettings(WardrobeManager iI1lllIl1lll) {
        this.settingsGroup(iI1lllIl1lll, "wardrobe.settings.group.display", new SettingLine(iI1lllIl1lll.showSelf, MenuGlyph.PROFILE, null), new SettingLine(iI1lllIl1lll.showOthers, MenuGlyph.FRIENDS, null));
        this.settingsGroup(iI1lllIl1lll, "wardrobe.settings.group.armor", new SettingLine(iI1lllIl1lll.clothesOverArmor, MenuGlyph.CHESTPLATE, null), new SettingLine(iI1lllIl1lll.armorOnSkins, MenuGlyph.SHIELD, null));
        this.settingsGroup(iI1lllIl1lll, "wardrobe.settings.group.effects", new SettingLine(iI1lllIl1lll.particles, MenuGlyph.PARTICLES, null), new SettingLine(iI1lllIl1lll.particleBudget, null, iI1lllIl1lll.particles));
        this.settingsGroup(iI1lllIl1lll, "wardrobe.settings.group.pet", new SettingLine(iI1lllIl1lll.petScale, MenuGlyph.ANIMAL, null));
        this.custom(28.0f, (ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3, f4, zenithStyle) -> this.renderResetAll(ilIlll1llI1I11l11l111I1l1, iI1lllIl1lll, n, n2, f, f2 + 6.0f, f3, f4, zenithStyle));
    }

    private void status(String string, int n) {
        this.presetStatus = string;
        this.presetStatusKind = n;
        this.presetStatusAt = System.currentTimeMillis();
    }

    @Override
    protected void renderMainOverlay(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1) {
        if (!this.isFullyVisible()) {
            this.thumbnails.lllIllIII1I11II1lIIll1IIlIll();
            return;
        }
        this.thumbnails.II1Il11l111II11IIl(ilIlll1llI1I11l11l111I1l1);
    }

    private void settingsGroup(WardrobeManager iI1lllIl1lll, String string, SettingLine ... settingLineArray) {
        this.caption(string);
        float f = 2.0f;
        for (SettingLine settingLine : settingLineArray) {
            f += settingLine.height_R1();
        }
        float f6 = f;
        this.custom(f6 + 4.0f, (ilIlll1llI1I11l11l111I1l1, n, n2, f2, f3, f4, f5, zenithStyle) -> {
            MojangApi l11lIlIIll1III12 = new MojangApi(f2 + 8.0f, f3 + 1.0f, f4 - 16.0f, f6);
            WardrobeSectionPanel.card(ilIlll1llI1I11l11l111I1l1, zenithStyle, l11lIlIIll1III12.WeatherRenderer(), l11lIlIIll1III12.WeatherPresets(), l11lIlIIll1III12.width(), l11lIlIIll1III12.height(), 0.0f, f5);
            float f6 = l11lIlIIll1III12.WeatherPresets() + 1.0f;
            for (int i = 0; i < settingLineArray.length; ++i) {
                SettingLine settingLine = settingLineArray[i];
                if (i > 0) {
                    ilIlll1llI1I11l11l111I1l1.drawRect(l11lIlIIll1III12.WeatherRenderer() + 8.0f, f6, l11lIlIIll1III12.width() - 16.0f, 0.5f, zenithStyle.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(f5 * 2.0f));
                }
                MojangApi l11lIlIIll1III13 = new MojangApi(l11lIlIIll1III12.WeatherRenderer(), f6, l11lIlIIll1III12.width(), settingLine.height_R1());
                Setting lII1II1lll1I1lll1llIll11I11l2 = settingLine.setting();
                if (lII1II1lll1I1lll1llIll11I11l2 instanceof BooleanSetting) {
                    BooleanSetting l1lIIlIIIIl1I2 = (BooleanSetting)lII1II1lll1I1lll1llIll11I11l2;
                    this.renderToggleLine(ilIlll1llI1I11l11l111I1l1, settingLine, l1lIIlIIIIl1I2, l11lIlIIll1III13, n, n2, f5, zenithStyle);
                } else {
                    lII1II1lll1I1lll1llIll11I11l2 = settingLine.setting();
                    if (lII1II1lll1I1lll1llIll11I11l2 instanceof NumberSetting) {
                        NumberSetting ilIlIlIIIll1l1lIlIllII1 = (NumberSetting)lII1II1lll1I1lll1llIll11I11l2;
                        this.renderSliderLine(ilIlll1llI1I11l11l111I1l1, iI1lllIl1lll, settingLine, ilIlIlIIIll1l1lIlIllII1, l11lIlIIll1III13, n, n2, f5, zenithStyle);
                    }
                }
                f6 += settingLine.height_R1();
            }
        });
    }

    @Override
    protected MenuGlyph headerIcon() {
        return MenuGlyph.COSMETICS;
    }

    private static String format(NumberSetting ilIlIlIIIll1l1lIlIllII1, float f) {
        String string = ilIlIlIIIll1l1lIlIllII1.getSuffix() == null ? "" : ilIlIlIIIll1l1lIlIllII1.getSuffix();
        String string2 = ilIlIlIIIll1l1lIlIllII1.I1IlIIl1lI1Il1ll11lI1II1l1lI1I() >= 1.0f ? String.valueOf(Math.round(f)) : String.format(Locale.ROOT, "%.2f", Float.valueOf(f));
        return string2 + string;
    }

    private float hotValue(String string2, float f) {
        Animation ilIlll1llI1I11l11l111I1l1 = this.slides.computeIfAbsent(string2, string -> new Animation(140L, f, Ill111IlI11l.ll1I1II1Il));
        return ilIlll1llI1I11l11l111I1l1.II1Il11l111II11IIl(f);
    }

    public String lambda$renderPreset$16(NumberSetting ilIlIlIIIll1l1lIlIllII1, float f) {
        return null;
    }

    private void renderSliderLine(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, WardrobeManager iI1lllIl1lll, SettingLine settingLine, NumberSetting ilIlIlIIIll1l1lIlIllII1, MojangApi l11lIlIIll1III12, int n, int n2, float f, ZenithStyle zenithStyle) {
        float f2;
        float f3;
        String string = ilIlIlIIIll1l1lIlIllII1.getKey();
        boolean bl = settingLine.parent() == null || settingLine.parent().isEnabled();
        float f4 = f * this.hotValue("en:" + string, bl ? 1.0f : 0.4f);
        boolean bl2 = bl && l11lIlIIll1III12.contains(n, n2);
        float f5 = this.hot("sl:" + string, bl2 || this.draggingSlider == ilIlIlIIIll1l1lIlIllII1);
        this.rowHover(ilIlll1llI1I11l11l111I1l1, l11lIlIIll1III12, f5, f, zenithStyle);
        Color i1111IIl1ll1l111lIIl111lIl = zenithStyle.getPrimaryColor().lI11lIl11Il11111llll();
        Color i1111IIl1ll1l111lIIl111lIl2 = zenithStyle.getTextTertiary().lI11lIl11Il11111llll();
        float f6 = this.lineIcon(ilIlll1llI1I11l11l111I1l1, settingLine, l11lIlIIll1III12, false, f5, f4, zenithStyle);
        Font font = Fonts.NEW_MEDIUM.getFont(5.4f);
        Font font2 = Fonts.NEW_MEDIUM.getFont(4.8f);
        Font font3 = Fonts.NEW_REGULAR.getFont(4.4f);
        float f7 = l11lIlIIll1III12.WeatherRenderer() + l11lIlIIll1III12.width() - 8.0f;
        float f8 = l11lIlIIll1III12.WeatherPresets() + 6.0f;
        String string2 = WardrobeSectionPanel.format(ilIlIlIIIll1l1lIlIllII1);
        float f9 = WardrobeSectionPanel.pillWidth(font2, string2);
        WardrobeSectionPanel.pill(ilIlll1llI1I11l11l111I1l1, font2, f7 - f9, f8 - 1.0f, string2, i1111IIl1ll1l111lIIl111lIl, f4);
        f7 -= f9 + 3.0f;
        float f10 = iI1lllIl1lll.II1Il11l111II11IIl(ilIlIlIIIll1l1lIlIllII1);
        boolean bl3 = false;
        if (bl && Math.abs(ilIlIlIIIll1l1lIlIllII1.IlIIl1IIl1IlI1IIl1Il1() - f10) > 1.0E-4f) {
            f3 = font2.height() + 3.6f;
            MojangApi l11lIlIIll1III13 = new MojangApi(f7 - f3, f8 - 1.0f, f3, f3);
            bl3 = l11lIlIIll1III13.contains(n, n2);
            f2 = this.hot("rs:" + string, bl3);
            if (f2 > 0.01f) {
                ilIlll1llI1I11l11l111I1l1.drawRoundedRect(l11lIlIIll1III13.WeatherRenderer(), l11lIlIIll1III13.WeatherPresets(), f3, f3, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(f3 / 2.0f), zenithStyle.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(f4 * f2));
            }
            MenuGlyph.RESET.draw(ilIlll1llI1I11l11l111I1l1, l11lIlIIll1III13.WeatherRenderer() + (f3 - 6.0f) / 2.0f, l11lIlIIll1III13.WeatherPresets() + (f3 - 6.0f) / 2.0f, i1111IIl1ll1l111lIIl111lIl2.IllI1l1l1(zenithStyle.getTextEnable().lI11lIl11Il11111llll(), f2).I1lllIIlIlll(f4));
            this.resetBounds.put(l11lIlIIll1III13, ilIlIlIIIll1l1lIlIllII1);
            f7 = l11lIlIIll1III13.WeatherRenderer() - 3.0f;
        }
        ilIlll1llI1I11l11l111I1l1.drawText(font, font.clip(ilIlIlIIIll1l1lIlIllII1.getName(), f7 - f6 - 4.0f), f6, f8, zenithStyle.getTextSecondary().lI11lIl11Il11111llll().IllI1l1l1(zenithStyle.getTextEnable().lI11lIl11Il11111llll(), 0.3f + f5 * 0.7f).I1lllIIlIlll(f4));
        f3 = f6;
        float f11 = l11lIlIIll1III12.WeatherRenderer() + l11lIlIIll1III12.width() - 8.0f - f3;
        f2 = l11lIlIIll1III12.WeatherPresets() + 23.0f;
        float f12 = ilIlIlIIIll1l1lIlIllII1.III11ll1llIlIlI1lllIIl111I1() - ilIlIlIIIll1l1lIlIllII1.l1I1l1lIIlI1I1lIl11lI1I();
        float f13 = f12 <= 0.0f ? 0.0f : (ilIlIlIIIll1l1lIlIllII1.IlIIl1IIl1IlI1IIl1Il1() - ilIlIlIIIll1l1lIlIllII1.l1I1l1lIIlI1I1lIl11lI1I()) / f12;
        float f14 = this.hotValue("slv:" + string, f13);
        if (bl) {
            this.sliderTracks.put(ilIlIlIIIll1l1lIlIllII1, new MojangApi(f3 - 3.0f, f2 - 5.0f, f11 + 6.0f, 12.0f));
        }
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f3, f2, f11, 2.5f, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.25f), zenithStyle.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(f4 * 1.4f));
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f3, f2, Math.max(2.5f, f11 * f14), 2.5f, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.25f), i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll(f4));
        float f15 = 6.0f + f5 * 1.5f;
        float f16 = f3 + f11 * f14 - f15 / 2.0f;
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f16, f2 + 1.25f - f15 / 2.0f, f15, f15, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(f15 / 2.0f), Color.Sa.IllI1l1l1(i1111IIl1ll1l111lIIl111lIl, 0.15f).I1lllIIlIlll(f4));
        String string3 = WardrobeSectionPanel.format(ilIlIlIIIll1l1lIlIllII1, ilIlIlIIIll1l1lIlIllII1.l1I1l1lIIlI1I1lIl11lI1I());
        String string4 = WardrobeSectionPanel.format(ilIlIlIIIll1l1lIlIllII1, ilIlIlIIIll1l1lIlIllII1.III11ll1llIlIlI1lllIIl111I1());
        ilIlll1llI1I11l11l111I1l1.drawText(font3, string3, f3, f2 + 5.5f, i1111IIl1ll1l111lIIl111lIl2.I1lllIIlIlll(f4 * 0.8f));
        ilIlll1llI1I11l11l111I1l1.drawText(font3, string4, f3 + f11 - font3.width(string4), f2 + 5.5f, i1111IIl1ll1l111lIIl111lIl2.I1lllIIlIlll(f4 * 0.8f));
        if (bl3) {
            HoverInfo.request(WardrobeSectionPanel.t("wardrobe.settings.resetOne"), WardrobeSectionPanel.format(ilIlIlIIIll1l1lIlIllII1, f10));
        } else if (bl2) {
            HoverInfo.request(ilIlIlIIIll1l1lIlIllII1.getName(), ilIlIlIIIll1l1lIlIllII1.getDescription());
        } else if (!bl && l11lIlIIll1III12.contains(n, n2)) {
            HoverInfo.request(ilIlIlIIIll1l1lIlIllII1.getName(), WardrobeSectionPanel.t("wardrobe.settings.needsParent").replace("{p}", settingLine.parent().getName()));
        }
    }

    @Override
    public boolean onMouseDragged(double range, double d2, int n, double d3, double d4) {
        if (this.draggingSlider != null) {
            this.slide(this.draggingSlider, range);
            return true;
        }
        if (this.stageDrag) {
            this.stageYaw += (float)d3 * 1.4f;
            return true;
        }
        if (this.preview != null && this.preview.onMouseDragged(range, d2, n, d3, d4)) {
            return true;
        }
        return super.onMouseDragged(range, d2, n, d3, d4);
    }

    private static float statusFade(long tracers, boolean bl) {
        if (bl) {
            return 1.0f;
        }
        long l2 = System.currentTimeMillis() - tracers;
        if (l2 >= 5000L) {
            return 0.0f;
        }
        return l2 > 4000L ? (float)(5000L - l2) / 1000.0f : 1.0f;
    }

    private void lookStatus(String string, int n) {
        this.lookStatus = string;
        this.lookStatusKind = n;
        this.lookStatusAt = System.currentTimeMillis();
    }

    private static float viewWidth(Font font, int n) {
        return font.width(WardrobeSectionPanel.t(VIEWS[n])) + 16.0f + 9.0f;
    }

    private TextBox presetInput() {
        if (this.presetName == null) {
            this.presetName = new TextBox(new Vector2f(0.0f, 0.0f), Fonts.NEW_MEDIUM.getFont(5.2f), WardrobeSectionPanel.t("wardrobe.presets.name.hint"), 32.0f);
            this.presetName.setMaxLength(32);
        }
        return this.presetName;
    }

    private void renderRow(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, WardrobeManager iI1lllIl1lll, WardrobeItem[] lIll1l1llIII1ll11ll1I11llArray, int n, int n2, float f, float f2, float f3, float f4, ZenithStyle zenithStyle) {
        float f5 = (f3 - 16.0f - 10.0f) / 3.0f;
        if ((float)n2 >= f2 && (float)n2 < f2 + 88.0f + 5.0f) {
            this.hovered = null;
        }
        boolean bl = (float)n2 >= f2 && (float)n2 < f2 + 88.0f;
        for (int i = 0; i < lIll1l1llIII1ll11ll1I11llArray.length; ++i) {
            boolean bl2;
            float f6 = f + 8.0f + (f5 + 5.0f) * (float)i;
            boolean bl3 = bl2 = bl && (float)n >= f6 && (float)n < f6 + f5;
            if (bl2) {
                this.hovered = lIll1l1llIII1ll11ll1I11llArray[i];
            }
            this.renderCard(ilIlll1llI1I11l11l111I1l1, iI1lllIl1lll, lIll1l1llIII1ll11ll1I11llArray[i], bl2, f6, f2, f5, f4, zenithStyle);
        }
    }

    private void applyFocus(WardrobeManager iI1lllIl1lll) {
        WardrobeSlot llI11l1l112 = this.focusSlot;
        int n = this.getActiveTab();
        WardrobeSlot llI11l1l113 = this.subSlot();
        if (llI11l1l113 != null && (llI11l1l112 == null || llI11l1l112.I1I11lIIlIlII() != llI11l1l113.I1I11lIIlIlII() || llI11l1l112.I11Ill1lI1lllIllllIll1Il11Il())) {
            llI11l1l112 = llI11l1l113;
        }
        if (n == 1 && (llI11l1l112 == WardrobeSlot.l1I11IlIl1l11llII1II11ll11 || llI11l1l113 == WardrobeSlot.l1I11IlIl1l11llII1II11ll11)) {
            llI11l1l112 = WardrobeSlot.l1I11IlIl1l11llII1II11ll11;
        } else if (n == 2) {
            if (llI11l1l112 != WardrobeSlot.lII1II11lIIIlI11llIll1l111Ill1 && llI11l1l112 != WardrobeSlot.llIlllI1l1) {
                llI11l1l112 = iI1lllIl1lll.II1Il11l111II11IIl(WardrobeSlot.lII1II11lIIIlI11llIll1l111Ill1) != null && iI1lllIl1lll.II1Il11l111II11IIl(WardrobeSlot.llIlllI1l1) == null ? WardrobeSlot.lII1II11lIIIlI11llIll1l111Ill1 : WardrobeSlot.llIlllI1l1;
            }
        } else if (n == 1) {
            if (llI11l1l112 == null || llI11l1l112.I1I11lIIlIlII() != lI1lIl1I111II1l1II.I1l11IlIl1Ill11111I) {
                llI11l1l112 = null;
            }
        } else {
            llI11l1l112 = n == 4 ? (llI11l1l113 != null ? llI11l1l113 : WardrobeSlot.I1l1llIl11I1I1I1lIll11ll) : (n == 5 ? (llI11l1l113 != null ? llI11l1l113 : WardrobeSectionPanel.equippedHeldSlot(iI1lllIl1lll, ITEMS)) : null);
        }
        if (llI11l1l112 == null) {
            this.preview.setFocus(1.05f, 1.0f, Float.NaN);
            return;
        }
        switch (llI11l1l112) {
            case IlIll1l11l111lI1: {
                this.focus(1.62f, 2.3f, 0.0f);
                break;
            }
            case lllllII11IIlIlll1ll1I111l1I: {
                this.focus(1.12f, 1.5f, 25.0f);
                break;
            }
            case I1l1lIIlIl11lll11l1lll: {
                this.focus(0.45f, 1.6f, 25.0f);
                break;
            }
            case IlIl111lll1IIIIlll1llll: {
                this.focus(1.15f, 1.35f, 180.0f);
                break;
            }
            case l1I11IlIl1l11llII1II11ll11: {
                this.focus(1.0f, 1.05f, 180.0f);
                break;
            }
            case llIlllI1l1: {
                this.focus(1.4f, 3.2f, 0.0f);
                break;
            }
            case lII1II11lIIIlI11llIll1l111Ill1: {
                this.focus(0.98f, 3.6f, -90.0f);
                break;
            }
            default: {
                if (llI11l1l112.I1I11lIIlIlII() == lI1lIl1I111II1l1II.lIlII1llllI1I1) {
                    this.focus(0.95f, 2.3f, -35.0f);
                    break;
                }
                if (llI11l1l112.l11l11II1III1l1IIII1II1I1l1()) {
                    this.focus(0.98f, 1.7f, -35.0f);
                    break;
                }
                this.preview.setFocus(1.05f, 1.0f, Float.NaN);
            }
        }
    }

    private void buildPresets(WardrobeManager iI1lllIl1lll) {
        this.custom(84.0f, (ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3, f4, zenithStyle) -> this.renderWornCard(ilIlll1llI1I11l11l111I1l1, iI1lllIl1lll, n, n2, f, f2, f3, f4, zenithStyle));
        List<WardrobeManager.II1Il11l111II11IIl> list = iI1lllIl1lll.IlI1l1Il1l1Ill1Ill1IlIIlll();
        this.caption(WardrobeSectionPanel.t("wardrobe.presets.caption") + " \u00b7 " + list.size());
        if (list.isEmpty()) {
            this.custom(78.0f, (ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3, f4, zenithStyle) -> this.emptyCard(ilIlll1llI1I11l11l111I1l1, zenithStyle, f + 8.0f, f2 + 2.0f, f3 - 16.0f, 72.0f, MenuGlyph.CONFIGS, WardrobeSectionPanel.t("wardrobe.presets.empty"), WardrobeSectionPanel.t("wardrobe.presets.empty.desc"), f4));
        } else {
            for (WardrobeManager.II1Il11l111II11IIl iI1Il11l111II11IIl : list) {
                this.custom(42.0f, (ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3, f4, zenithStyle) -> this.renderPreset(ilIlll1llI1I11l11l111I1l1, iI1lllIl1lll, iI1Il11l111II11IIl, n, n2, f, f2, f3, f4, zenithStyle), () -> {
                    int n = iI1lllIl1lll.II1Il11l111II11IIl(iI1Il11l111II11IIl);
                    this.status(WardrobeSectionPanel.t("wardrobe.presets.applied").replace("{n}", iI1Il11l111II11IIl.name()) + " \u00b7 " + n, 1);
                    this.invalidate();
                }, () -> iI1lllIl1lll.IllI1l1l1(iI1Il11l111II11IIl));
            }
        }
        this.caption("wardrobe.look.caption");
        this.custom(68.0f, (ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3, f4, zenithStyle) -> this.renderLookCard(ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3, f4, zenithStyle));
    }

    private TextBox lookInput() {
        if (this.lookInput == null) {
            this.lookInput = new TextBox(new Vector2f(0.0f, 0.0f), Fonts.NEW_MEDIUM.getFont(5.2f), WardrobeSectionPanel.t("wardrobe.look.code.empty"), 32.0f);
            this.lookInput.setMaxLength(8);
            this.lookInput.II1Il11l111II11IIl(TextBox.II1Il11l111II11IIl.Rk);
        }
        return this.lookInput;
    }

    private static Color statusColor(int n, ZenithStyle zenithStyle) {
        return n == 1 ? OK : (n == 2 ? DANGER : zenithStyle.getTextTertiary().lI11lIl11Il11111llll());
    }

    private void renderToggleLine(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, SettingLine settingLine, BooleanSetting l1lIIlIIIIl1I2, MojangApi l11lIlIIll1III12, int n, int n2, float f, ZenithStyle zenithStyle) {
        boolean bl = l11lIlIIll1III12.contains(n, n2);
        float f2 = this.hot("tg:" + l1lIIlIIIIl1I2.getKey(), bl);
        this.rowHover(ilIlll1llI1I11l11l111I1l1, l11lIlIIll1III12, f2, f, zenithStyle);
        this.toggleBounds.put(l11lIlIIll1III12, l1lIIlIIIIl1I2);
        float f3 = 15.0f;
        float f4 = 8.0f;
        float f5 = l11lIlIIll1III12.WeatherRenderer() + l11lIlIIll1III12.width() - 8.0f - f3;
        this.drawSwitch(ilIlll1llI1I11l11l111I1l1, l1lIIlIIIIl1I2.getKey(), f5, l11lIlIIll1III12.WeatherPresets() + (l11lIlIIll1III12.height() - f4) / 2.0f, f3, f4, l1lIIlIIIIl1I2.isEnabled(), f, zenithStyle);
        float f6 = this.lineIcon(ilIlll1llI1I11l11l111I1l1, settingLine, l11lIlIIll1III12, l1lIIlIIIIl1I2.isEnabled(), f2, f, zenithStyle);
        Font font = Fonts.NEW_MEDIUM.getFont(5.4f);
        Font font2 = Fonts.NEW_REGULAR.getFont(4.7f);
        float f7 = f5 - f6 - 6.0f;
        float f8 = font.height() + 2.0f + font2.height();
        float f9 = l11lIlIIll1III12.WeatherPresets() + (l11lIlIIll1III12.height() - f8) / 2.0f;
        ilIlll1llI1I11l11l111I1l1.drawText(font, font.clip(l1lIIlIIIIl1I2.getName(), f7), f6, f9, zenithStyle.getTextSecondary().lI11lIl11Il11111llll().IllI1l1l1(zenithStyle.getTextEnable().lI11lIl11Il11111llll(), 0.3f + f2 * 0.7f).I1lllIIlIlll(f));
        ilIlll1llI1I11l11l111I1l1.drawText(font2, font2.clip(l1lIIlIIIIl1I2.getDescription(), f7), f6, f9 + font.height() + 2.0f, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f));
        if (bl) {
            HoverInfo.request(l1lIIlIIIIl1I2.getName(), l1lIIlIIIIl1I2.getDescription());
        }
    }

    @Override
    public void renderHeaderButtons(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, float f, float f2, float f3, float f4, float f5) {
        float f6;
        ZenithStyle zenithStyle = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
        if (zenithStyle == null) {
            return;
        }
        Font font = Fonts.NEW_MEDIUM.getFont(5.0f);
        int n3 = this.activeView();
        this.viewBounds.clear();
        float f7 = f2;
        float f8 = f2;
        float f9 = 0.0f;
        for (int i = 0; i < VIEWS.length; ++i) {
            f6 = WardrobeSectionPanel.viewWidth(font, i);
            this.viewBounds.add(new MojangApi(f7, f3, f6, 23.0f));
            if (i == n3) {
                f8 = f7;
                f9 = f6;
            }
            f7 += f6;
        }
        if (!this.viewPlateReady) {
            this.viewPlateX.l1I1IlllIlI(f8);
            this.viewPlateWidth.l1I1IlllIlI(f9);
            this.viewPlateReady = true;
        }
        float f10 = this.viewPlateX.II1Il11l111II11IIl(f8);
        f6 = this.viewPlateWidth.II1Il11l111II11IIl(f9);
        float f11 = 15.0f;
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f10 + 2.0f, f3 + 4.0f, Math.max(0.0f, f6 - 4.0f), f11, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(f11 / 2.0f), zenithStyle.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(f));
        for (int i = 0; i < VIEWS.length; ++i) {
            MojangApi l11lIlIIll1III12 = this.viewBounds.get(i);
            boolean bl = i == n3;
            float f12 = this.hot("view:" + i, !bl && l11lIlIIll1III12.contains(n, n2));
            Color i1111IIl1ll1l111lIIl111lIl = (bl ? zenithStyle.getTextEnable() : zenithStyle.getTextTertiary()).lI11lIl11Il11111llll().IllI1l1l1(zenithStyle.getTextEnable().lI11lIl11Il11111llll(), f12 * 0.5f).I1lllIIlIlll(f);
            float f13 = l11lIlIIll1III12.WeatherRenderer() + 8.0f;
            VIEW_ICONS[i].draw(ilIlll1llI1I11l11l111I1l1, f13, f3 + 8.5f, i1111IIl1ll1l111lIIl111lIl);
            ilIlll1llI1I11l11l111I1l1.drawText(font, WardrobeSectionPanel.t(VIEWS[i]), f13 + 9.0f, f3 + (23.0f - font.height()) / 2.0f, i1111IIl1ll1l111lIIl111lIl);
        }
    }

    private void grid(WardrobeManager iI1lllIl1lll, List<WardrobeItem> list) {
        for (int i = 0; i < list.size(); i += 3) {
            WardrobeItem[] lIll1l1llIII1ll11ll1I11llArray = new WardrobeItem[Math.min(3, list.size() - i)];
            for (int j = 0; j < lIll1l1llIII1ll11ll1I11llArray.length; ++j) {
                lIll1l1llIII1ll11ll1I11llArray[j] = list.get(i + j);
            }
            this.custom(93.0f, (ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3, f4, zenithStyle) -> this.renderRow(ilIlll1llI1I11l11l111I1l1, iI1lllIl1lll, lIll1l1llIII1ll11ll1I11llArray, n, n2, f, f2, f3, f4, zenithStyle), () -> this.toggle(iI1lllIl1lll), null);
        }
    }

    private void renderPreset(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, WardrobeManager iI1lllIl1lll, WardrobeManager.II1Il11l111II11IIl iI1Il11l111II11IIl, int n, int n2, float f, float f2, float f3, float f4, ZenithStyle zenithStyle) {
        Object object;
        boolean bl;
        float f5;
        boolean bl2;
        Object object2;
        Object object3;
        MojangApi l11lIlIIll1III12 = new MojangApi(f + 8.0f, f2 + 1.0f, f3 - 16.0f, 38.0f);
        boolean bl3 = l11lIlIIll1III12.contains(n, n2);
        boolean bl4 = iI1lllIl1lll.IllI1l1l1(iI1Il11l111II11IIl);
        String string = "pr:" + iI1Il11l111II11IIl.name() + ":" + iI1Il11l111II11IIl.Ill11lI1lIlllIl();
        float f6 = this.hot(string, bl3);
        float f7 = this.hot(string + ":on", bl4);
        Color i1111IIl1ll1l111lIIl111lIl = zenithStyle.getPrimaryColor().lI11lIl11Il11111llll();
        if (f7 > 0.01f) {
            WardrobeSectionPanel.accentCard(ilIlll1llI1I11l11l111I1l1, zenithStyle, l11lIlIIll1III12.WeatherRenderer(), l11lIlIIll1III12.WeatherPresets(), l11lIlIIll1III12.width(), l11lIlIIll1III12.height(), f6, f4, i1111IIl1ll1l111lIIl111lIl, f7 * 0.6f);
        } else {
            WardrobeSectionPanel.card(ilIlll1llI1I11l11l111I1l1, zenithStyle, l11lIlIIll1III12.WeatherRenderer(), l11lIlIIll1III12.WeatherPresets(), l11lIlIIll1III12.width(), l11lIlIIll1III12.height(), f6, f4);
        }
        ArrayList<WardrobeItem> arrayList = new ArrayList<WardrobeItem>();
        for (String string2 : iI1Il11l111II11IIl.lll11llll1l().values()) {
            WardrobeItem lIll1l1llIII1ll11ll1I11ll4 = iI1lllIl1lll.lll11lI1I1I().lI1lIl1I111II1l1II(string2);
            if (lIll1l1llIII1ll11ll1I11ll4 == null) continue;
            arrayList.add(lIll1l1llIII1ll11ll1I11ll4);
        }
        arrayList.sort((lIll1l1llIII1ll11ll1I11ll2, lIll1l1llIII1ll11ll1I11ll3) -> Integer.compare(lIll1l1llIII1ll11ll1I11ll3.IlII1llll1lll11lIl1().lIIIlIlllII1I1Il1I1IlI(), lIll1l1llIII1ll11ll1I11ll2.IlII1llll1lll11lIl1().lIIIlIlllII1I1Il1I1IlI()));
        float f8 = l11lIlIIll1III12.height() - 8.0f;
        float f9 = l11lIlIIll1III12.WeatherRenderer() + 4.0f;
        float f10 = l11lIlIIll1III12.WeatherPresets() + 4.0f;
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f9, f10, f8, f8, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(5.0f), zenithStyle.getPanelLeftBackground().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
        float f11 = (f8 - 3.0f) / 2.0f;
        for (int i = 0; i < Math.min(4, arrayList.size()); ++i) {
            object3 = new MojangApi(f9 + 1.0f + (float)(i % 2) * (f11 + 1.0f), f10 + 1.0f + (float)(i / 2) * (f11 + 1.0f), f11, f11);
            object2 = (WardrobeItem)arrayList.get(i);
            Color i1111IIl1ll1l111lIIl111lIl2 = WardrobeSectionPanel.color(((WardrobeItem)object2).IlII1llll1lll11lIl1().I1lll11l());
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(((MojangApi)object3).WeatherRenderer(), ((MojangApi)object3).WeatherPresets(), ((MojangApi)object3).width(), ((MojangApi)object3).height(), org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(3.0f), i1111IIl1ll1l111lIIl111lIl2.CosmeticsCatalog(0.12f + f6 * 0.06f).I1lllIIlIlll(f4));
            lIIIIIll1I1I1I lIIIIIll1I1I1I2 = iI1lllIl1lll.lll11lI1I1I().lIIl11l111lIIl1ll((WardrobeItem)object2);
            boolean bl5 = bl2 = this.isFullyVisible() && this.thumbnails.II1Il11l111II11IIl((WardrobeItem)object2, lIIIIIll1I1I1I2, ((MojangApi)object3).WeatherRenderer() + f11 / 2.0f, ((MojangApi)object3).WeatherPresets() + f11 / 2.0f, f11 - 1.0f, ((MojangApi)object3).WeatherRenderer(), ((MojangApi)object3).WeatherPresets(), ((MojangApi)object3).WeatherRenderer() + f11, ((MojangApi)object3).WeatherPresets() + f11, f6);
            if (bl2) continue;
            WardrobeSectionPanel.glyphFor((WardrobeItem)object2).draw(ilIlll1llI1I11l11l111I1l1, ((MojangApi)object3).WeatherRenderer() + (f11 - 6.0f) / 2.0f, ((MojangApi)object3).WeatherPresets() + (f11 - 6.0f) / 2.0f, i1111IIl1ll1l111lIIl111lIl2.I1lllIIlIlll(f4 * 0.8f));
        }
        if (arrayList.isEmpty()) {
            MenuGlyph.COSMETICS.draw(ilIlll1llI1I11l11l111I1l1, f9 + (f8 - 6.0f) / 2.0f, f10 + (f8 - 6.0f) / 2.0f, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
        }
        Font font = Fonts.NEW_MEDIUM.getFont(5.6f);
        object3 = Fonts.NEW_REGULAR.getFont(4.8f);
        object2 = Fonts.NEW_MEDIUM.getFont(4.6f);
        float f12 = l11lIlIIll1III12.WeatherRenderer() + l11lIlIIll1III12.width() - 6.0f;
        boolean bl6 = this.armedDelete.equals(string) && System.currentTimeMillis() - this.armedAt < 3000L;
        bl2 = false;
        boolean bl7 = false;
        if (bl3 || bl6) {
            Object object4;
            float f13 = 13.0f;
            f5 = l11lIlIIll1III12.WeatherPresets() + (l11lIlIIll1III12.height() - f13) / 2.0f;
            MojangApi l11lIlIIll1III13 = new MojangApi(f12 - f13, f5, f13, f13);
            this.deleteBounds.put(string, l11lIlIIll1III13);
            bl2 = this.iconButton(ilIlll1llI1I11l11l111I1l1, zenithStyle, string + ":del", l11lIlIIll1III13, MenuGlyph.CLOSE, DANGER, true, n, n2, f4);
            f12 = l11lIlIIll1III13.WeatherRenderer() - 3.0f;
            if (WardrobeSectionPanel.social() != null) {
                object4 = new MojangApi(f12 - f13, f5, f13, f13);
                bl = this.shareWaitingAt == 0L;
                bl7 = this.iconButton(ilIlll1llI1I11l11l111I1l1, zenithStyle, string + ":share", (MojangApi)object4, MenuGlyph.SEND, i1111IIl1ll1l111lIIl111lIl, bl, n, n2, f4);
                if (bl) {
                    this.shareBounds.put(iI1Il11l111II11IIl, (MojangApi)object4);
                }
                f12 = ((MojangApi)object4).WeatherRenderer() - 3.0f;
            }
            if (!bl4 && !bl6) {
                object4 = WardrobeSectionPanel.t("wardrobe.presets.wear");
                float f14 = Fonts.NEW_MEDIUM.getFont(4.8f).width((String)object4) + 14.0f;
                object = new MojangApi(f12 - f14, f5, f14, f13);
                this.button(ilIlll1llI1I11l11l111I1l1, zenithStyle, string + ":wear", (MojangApi)object, null, (String)object4, 1, true, n, n2, f4);
                f12 = ((MojangApi)object).WeatherRenderer() - 4.0f;
            }
        }
        if (bl6) {
            String string3 = WardrobeSectionPanel.t("wardrobe.presets.again");
            f5 = WardrobeSectionPanel.pillWidth((Font)object2, string3);
            WardrobeSectionPanel.pill(ilIlll1llI1I11l11l111I1l1, (Font)object2, f12 - f5, l11lIlIIll1III12.WeatherPresets() + (l11lIlIIll1III12.height() - ((Font)object2).height() - 3.6f) / 2.0f, string3, DANGER, f4);
            f12 -= f5 + 4.0f;
        } else if (bl4) {
            String string4 = WardrobeSectionPanel.t("wardrobe.presets.wearing");
            f5 = WardrobeSectionPanel.pillWidth((Font)object2, string4);
            WardrobeSectionPanel.pill(ilIlll1llI1I11l11l111I1l1, (Font)object2, f12 - f5, l11lIlIIll1III12.WeatherPresets() + (l11lIlIIll1III12.height() - ((Font)object2).height() - 3.6f) / 2.0f, string4, OK, f4);
            f12 -= f5 + 4.0f;
        }
        float f15 = f9 + f8 + 7.0f;
        f5 = f12 - f15;
        float f16 = font.height() + 2.5f + ((Font)object3).height();
        float f17 = l11lIlIIll1III12.WeatherPresets() + (l11lIlIIll1III12.height() - f16) / 2.0f;
        ilIlll1llI1I11l11l111I1l1.drawText(font, font.clip(iI1Il11l111II11IIl.name(), f5), f15, f17, zenithStyle.getTextSecondary().lI11lIl11Il11111llll().IllI1l1l1(zenithStyle.getTextEnable().lI11lIl11Il11111llll(), Math.max(f7, f6 * 0.7f)).I1lllIIlIlll(f4));
        bl = this.sharedPreset == iI1Il11l111II11IIl && (this.shareWaitingAt != 0L || !this.sharedCode.isEmpty() && System.currentTimeMillis() - this.sharedAt < 5000L);
        Color i1111IIl1ll1l111lIIl111lIl3 = zenithStyle.getTextTertiary().lI11lIl11Il11111llll();
        if (bl) {
            object = this.shareWaitingAt != 0L ? WardrobeSectionPanel.t("wardrobe.look.saving") : WardrobeSectionPanel.t("wardrobe.look.copied").replace("{c}", this.sharedCode);
            i1111IIl1ll1l111lIIl111lIl3 = this.shareWaitingAt != 0L ? i1111IIl1ll1l111lIIl111lIl3 : OK;
        } else {
            ArrayList<String> arrayList2 = new ArrayList<String>();
            for (WardrobeItem lIll1l1llIII1ll11ll1I11ll5 : arrayList) {
                arrayList2.add(WardrobeSectionPanel.t(lIll1l1llIII1ll11ll1I11ll5.Il1llI1I()));
            }
            object = WardrobeSectionPanel.t("wardrobe.presets.items").replace("{n}", String.valueOf(arrayList.size())) + "  \u00b7  " + String.join((CharSequence)", ", arrayList2);
        }
        ilIlll1llI1I11l11l111I1l1.drawText((Font)object3, ((Font)object3).clip((String)object, f5), f15, f17 + font.height() + 2.5f, i1111IIl1ll1l111lIIl111lIl3.I1lllIIlIlll(f4));
        if (bl2) {
            HoverInfo.request(WardrobeSectionPanel.t("wardrobe.presets.delete"), WardrobeSectionPanel.t("wardrobe.presets.delete.desc"));
        } else if (bl7) {
            HoverInfo.request(WardrobeSectionPanel.t("wardrobe.look.share"), WardrobeSectionPanel.t("wardrobe.look.share.desc"));
        } else if (bl3) {
            HoverInfo.request(iI1Il11l111II11IIl.name(), WardrobeSectionPanel.t("wardrobe.presets.row.desc"));
        }
    }

    private void subStrip(ChipStrip chipStrip) {
        this.shownSubs = chipStrip;
        int n = this.getActiveTab();
        float f = Math.max(22.0f, chipStrip.height(this.mainWidth() - 16.0f) + 22.0f - 11.0f);
        this.custom(f, (ilIlll1llI1I11l11l111I1l1, n2, n3, f2, f3, f4, f5, zenithStyle) -> {
            float f6 = f4 - 16.0f;
            float f7 = f3 + (f - chipStrip.height(f6)) / 2.0f;
            this.subBounds = new MojangApi(f2 + 8.0f, f7, f6, chipStrip.height(f6));
            chipStrip.render(ilIlll1llI1I11l11l111I1l1, n2, n3, f2 + 8.0f, f7, f6, this.subs[n], f5, zenithStyle);
        });
    }

    private void section(WardrobeManager iI1lllIl1lll, WardrobeSlot llI11l1l112, String string, Predicate<WardrobeItem> predicate) {
        List<WardrobeItem> list = this.filter(iI1lllIl1lll, llI11l1l112);
        list.removeIf(lIll1l1llIII1ll11ll1I11ll2 -> !predicate.test((WardrobeItem)lIll1l1llIII1ll11ll1I11ll2));
        WardrobeItem lIll1l1llIII1ll11ll1I11ll3 = iI1lllIl1lll.II1Il11l111II11IIl(llI11l1l112);
        boolean bl = lIll1l1llIII1ll11ll1I11ll3 != null && predicate.test(lIll1l1llIII1ll11ll1I11ll3);
        this.caption(WardrobeSectionPanel.t(string) + " \u00b7 " + list.size() + (String)(bl ? " \u00b7 " + WardrobeSectionPanel.t(lIll1l1llIII1ll11ll1I11ll3.Il1llI1I()) : ""));
        this.cards(iI1lllIl1lll, list);
    }

    @Override
    protected String headerTitle() {
        return WardrobeSectionPanel.t("wardrobe.tab");
    }

    private void renderResetAll(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, WardrobeManager iI1lllIl1lll, int n, int n2, float f, float f2, float f3, float f4, ZenithStyle zenithStyle) {
        float f5;
        String string;
        if (iI1lllIl1lll.isDefault()) {
            return;
        }
        boolean bl = System.currentTimeMillis() - this.resetArmedAt < 3000L;
        Font font = Fonts.NEW_MEDIUM.getFont(5.0f);
        float f6 = font.width(string = WardrobeSectionPanel.t(bl ? "wardrobe.settings.reset.confirm" : "wardrobe.settings.reset")) + 6.0f + 4.0f;
        MojangApi l11lIlIIll1III12 = new MojangApi(f + (f3 - f6) / 2.0f - 6.0f, f2, f6 + 12.0f, f5 = 16.0f);
        boolean bl2 = l11lIlIIll1III12.contains(n, n2);
        float f7 = this.hot("resetAll", bl2 || bl);
        if (f7 > 0.01f) {
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(l11lIlIIll1III12.WeatherRenderer(), l11lIlIIll1III12.WeatherPresets(), l11lIlIIll1III12.width(), l11lIlIIll1III12.height(), org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(f5 / 2.0f), (bl ? DANGER.CosmeticsCatalog(0.14f) : zenithStyle.getDisableActiveBg().lI11lIl11Il11111llll()).I1lllIIlIlll(f4 * f7));
        }
        Color i1111IIl1ll1l111lIIl111lIl = bl ? DANGER : zenithStyle.getTextTertiary().lI11lIl11Il11111llll().IllI1l1l1(zenithStyle.getTextEnable().lI11lIl11Il11111llll(), f7);
        MenuGlyph.RESET.draw(ilIlll1llI1I11l11l111I1l1, l11lIlIIll1III12.WeatherRenderer() + 6.0f, l11lIlIIll1III12.WeatherPresets() + (f5 - 6.0f) / 2.0f, i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll(f4));
        ilIlll1llI1I11l11l111I1l1.drawText(font, string, l11lIlIIll1III12.WeatherRenderer() + 10.0f + 6.0f, l11lIlIIll1III12.WeatherPresets() + (f5 - font.height()) / 2.0f, i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll(f4));
        this.resetAllBounds = l11lIlIIll1III12;
        if (bl2) {
            HoverInfo.request(WardrobeSectionPanel.t("wardrobe.settings.reset"), WardrobeSectionPanel.t("wardrobe.settings.reset.desc"));
        }
    }

    private static String text(TextBox ill11II1Il1IIlI1Il) {
        return ill11II1Il1IIlI1Il.getText() == null ? "" : ill11II1Il1IIlI1Il.getText();
    }

    @Override
    public void render(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, float f, float f2, float f3) {
        this.subBounds = null;
        this.presetField = null;
        this.presetSave = null;
        this.presetShare = null;
        this.undressBounds = null;
        this.lookField = null;
        this.lookApply = null;
        this.resetAllBounds = null;
        this.deleteBounds.clear();
        this.shareBounds.clear();
        this.wornTiles.clear();
        this.sliderTracks.clear();
        this.toggleBounds.clear();
        this.resetBounds.clear();
        super.render(ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3);
    }

    record SettingLine(Setting setting, MenuGlyph icon, BooleanSetting parent) {
        private static final int __avt = 23070;

        private static int __aetherealVaultGate() {
            return 23070;
        }

        public Setting height() {
            return null;
        }

        float height_R1() {
            if (__avt == 23070) {
                return this.setting instanceof NumberSetting ? 42.0f : 30.0f;
            }
            throw new IllegalStateException();
        }
    }
}

