/*
 * Decompiled with CFR 0.152.
 */
package org.zenith.client.screens.nlgui.panel;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.math.MathHelper;
import org.zenith.Color;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.Animation;
import org.zenith.Ill111IlI11l;
import org.zenith.NetRegionManager;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.base.font.MsdfRenderer;
import org.zenith.base.scripting.IllI1l1l1;
import org.zenith.base.scripting.ScriptModule;
import org.zenith.base.scripting.l1IIl11lI;
import org.zenith.base.scripting.lIIl11l111lIIl1ll;
import org.zenith.client.screens.nlgui.HoverInfo;
import org.zenith.client.screens.nlgui.MenuGlyph;
import org.zenith.client.screens.nlgui.NLMenuScreen;
import org.zenith.client.screens.nlgui.elements.InspectorRow;
import org.zenith.client.screens.nlgui.panel.CloudConfigsSectionPanel;
import org.zenith.client.screens.nlgui.panel.ScriptAiTab;
import org.zenith.client.screens.nlgui.panel.ScriptMarketTab;
import org.zenith.client.screens.nlgui.panel.SectionPanel;
import org.zenith.client.screens.nlgui.style.GuiStyle;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.client.screens.scripts.CodeArea;
import org.zenith.client.screens.scripts.ScriptIcons;
import org.zenith.client.screens.scripts.ScriptInfoPage;
import org.zenith.client.screens.scripts.Smooth;
import org.zenith.StoreManager;
import org.zenith.Setting;
import org.zenith.lIlI1I111IIlI11I1I1l;
import org.zenith.ll1111Il1l1l1lII111;
import org.zenith.ll11IIll1l11l1l1111I1;
import org.zenith.llI1lI1I11lllIIllll;
import org.zenith.utility.render.display.base.MojangApi;

public class ScriptsSectionPanel
extends SectionPanel {
    private static final int TAB_SCRIPTS = 0;
    private static final int TAB_CONFIGS = 1;
    private static final int TAB_MARKET = 2;
    private static final int TAB_AI = 3;
    private static final float CARD_HEIGHT = 26.0f;
    private static final float LOG_ROW = 9.0f;
    private static final float WORKSPACE_EXTRA = 40.0f;
    private static final float WS_INSPECTOR = 124.0f;
    private static final float WS_CONSOLE = 62.0f;
    private static final float FILE_ROW = 14.0f;
    private static final Color ERROR;
    private static final Color WARN;
    private static final Color OK;
    private static final Color EDITOR_BG;
    private static final SimpleDateFormat TIME;
    private static final String[][] TEMPLATES;
    private static final float HERO_HEIGHT = 32.0f;
    private static final float TEMPLATE_ROW = 19.0f;
    private static final float EMPTY_HEIGHT = 70.0f;
    private static final float ROW_HEIGHT = 36.0f;
    private static final float ROW_GAP = 4.0f;
    private final List<Object[]> homeHits = new ArrayList<Object[]>();
    private final Map<String, Animation> hoverAnimations = new HashMap<String, Animation>();
    private final Animation creatorAnimation = new Animation(260L, 0.0f, Ill111IlI11l.l1llIlll1IIIIll11l1l11lII);
    private boolean creatorOpen;
    private MojangApi headerBack;
    private MojangApi headerRoot;
    private long lastSignature;
    private long lastCheck;
    private final List<Object[]> toggles = new ArrayList<Object[]>();
    private final List<String> evalLines = new ArrayList<String>();
    private IllI1l1l1 workspace;
    private IllI1l1l1 settingsScript;
    private Path file;
    private List<Path> files = new ArrayList<Path>();
    private CodeArea code;
    private final Animation workspaceAnimation = new Animation(360L, 0.0f, Ill111IlI11l.l1llIlll1IIIIll11l1l11lII);
    private final Animation filePlate = new Animation(220L, 0.0f, Ill111IlI11l.l1llIlll1IIIIll11l1l11lII);
    private boolean filePlateReady;
    private final Map<String, MojangApi> headerButtons = new LinkedHashMap<String, MojangApi>();
    private final Map<String, Runnable> headerActions = new LinkedHashMap<String, Runnable>();
    private final List<Object[]> fileRects = new ArrayList<Object[]>();
    private MojangApi backRect;
    private MojangApi newFileRect;
    private MojangApi leftBounds;
    private MojangApi codeBounds;
    private MojangApi consoleBounds;
    private MojangApi inputBounds;
    private MojangApi inspectorBounds;
    private final StringBuilder input = new StringBuilder();
    private boolean inputFocused;
    private final List<String> history = new ArrayList<String>();
    private int historyIndex = -1;
    private float consoleScroll;
    private float inspectorScroll;
    private float inspectorScrollTarget;
    private String toast = "";
    private long toastAt;
    private boolean toastError;
    private final Map<ScriptModule, List<InspectorRow>> moduleRows = new IdentityHashMap<ScriptModule, List<InspectorRow>>();
    private final Map<ScriptModule, Boolean> expanded = new IdentityHashMap<ScriptModule, Boolean>();
    private final List<Object[]> inspectorHits = new ArrayList<Object[]>();
    private InspectorRow activeRow;
    private int filesTick;
    private long filesAt;
    private boolean infoPage;
    private MojangApi infoRect;
    private ScriptInfoPage info;
    private final ScriptMarketTab market = new ScriptMarketTab(this);
    private final ScriptAiTab ai = new ScriptAiTab(this);
    private final CloudConfigsSectionPanel configs = new CloudConfigsSectionPanel();
    private static final float TAB_SHIFT = 14.0f;
    private final Animation tabSwitch = new Animation(220L, 1.0f, Ill111IlI11l.ll1I1II1Il);
    private float tabDirection = 1.0f;
    private int shownTab = -1;
    private long enteredAt;
    private int enteredTab;
    private long asideEnteredAt;
    private final Map<String, FileCount> fileCounts;
    private final Map<String, Animation> switchAnimations;
    private final Map<String, Long> pressedAt;
    private double lastClickX;
    private double lastClickY;
    private static final int __avt = 23070;

    private void closeWorkspace() {
        if (this.workspace == null) {
            return;
        }
        this.showCode();
        if (this.code != null && this.code.isDirty()) {
            this.save();
        }
        this.workspace = null;
        this.activeRow = null;
        this.inputFocused = false;
        this.invalidate();
        II1Il11l111II11IIl.l1I1IlllIlI().Animation().lIIIlI111I1I();
    }

    private long signature() {
        lIIl11l111lIIl1ll lIIl11l111lIIl1ll2 = ScriptsSectionPanel.host();
        if (lIIl11l111lIIl1ll2 == null) {
            return 0L;
        }
        long tracers = (long)this.getActiveTab() * 31L;
        if (this.storeTab()) {
            tracers = tracers * 31L + (long)this.market.revision();
        }
        for (IllI1l1l1 illI1l1l1 : lIIl11l111lIIl1ll2.IIlIIll11ll1l11Il1l1I()) {
            tracers = tracers * 31L + (long)illI1l1l1.getId().hashCode();
            tracers = tracers * 31L + (long)illI1l1l1.Ill111IlIll1l1l1l1l1l().ordinal();
            tracers = tracers * 31L + (long)illI1l1l1.IlIl1lIIIlIlI1ll1II1l11l1l().hashCode();
            tracers = tracers * 31L + (long)illI1l1l1.lll11III11l1lIl1I11lII11Il().size();
            tracers = tracers * 31L + (long)(lIIl11l111lIIl1ll2.II1Il11l111II11IIl(illI1l1l1) ? 1 : 0);
        }
        tracers = tracers * 31L + lIIl11l111lIIl1ll2.Il1IIl1II1I1Il11l1lIIll11() + (long)this.evalLines.size();
        tracers = tracers * 31L + (long)(this.creatorOpen ? 1 : 0) + (long)(ll11IIll1l11l1l1111I1.I11ll1II11ll().isRunning() ? 2 : 0);
        return tracers;
    }

    float asideEnter(int n) {
        float f = (float)(System.currentTimeMillis() - this.asideEnteredAt - (long)Math.min(n, 14) * 38L) / 340.0f;
        if (f <= 0.0f) {
            return 0.0f;
        }
        if (f >= 1.0f) {
            return 1.0f;
        }
        float f2 = 1.0f - f;
        return 1.0f - f2 * f2 * f2;
    }

    @Override
    public boolean mouseScrolled(double range, double d2, double d3, double d4) {
        if (this.configsTab()) {
            return this.configs.mouseScrolled(range, d2, d3, d4);
        }
        if (this.workspace == null) {
            MojangApi l11lIlIIll1III12;
            if (this.settingsScript != null && (l11lIlIIll1III12 = this.asideViewportOrNull()) != null && l11lIlIIll1III12.contains(range, d2)) {
                this.info().mouseScrolled(range, d2, d4);
                return true;
            }
            return super.mouseScrolled(range, d2, d3, d4);
        }
        if (this.infoPage) {
            this.info().mouseScrolled(range, d2, d4);
            return true;
        }
        if (this.code.mouseScrolled(range, d2, d4)) {
            return true;
        }
        if (this.inspectorBounds != null && this.inspectorBounds.contains(range, d2)) {
            this.inspectorScrollTarget += (float)d4 * 18.0f;
            return true;
        }
        if (this.consoleBounds != null && this.consoleBounds.contains(range, d2)) {
            this.consoleScroll += (float)d4;
        }
        return true;
    }

    private /* synthetic */ void lambda$renderInspector$39(ScriptModule scriptModule, boolean bl) {
        this.expanded.put(scriptModule, !bl);
    }

    private void toast(String string, boolean bl) {
        this.toast = string;
        this.toastError = bl;
        this.toastAt = System.currentTimeMillis();
    }

    private ScriptInfoPage info() {
        if (this.info == null) {
            this.info = new ScriptInfoPage(ScriptsSectionPanel.host(), this::listToast, illI1l1l1 -> {
                if (illI1l1l1 == null) {
                    this.settingsScript = null;
                    this.invalidate();
                } else {
                    this.openSettings((IllI1l1l1)illI1l1l1);
                }
            });
        }
        return this.info;
    }

    private String stateText(lIIl11l111lIIl1ll lIIl11l111lIIl1ll2, IllI1l1l1 illI1l1l1) {
        return switch (illI1l1l1.Ill111IlIll1l1l1l1l1l()) {
            case IllI1l1l1.l1I1IlllIlI.lll1I11Illll111lIIlllII -> ScriptsSectionPanel.t("gui.scripts.state.running");
            case IllI1l1l1.l1I1IlllIlI.Illl111IlllIlllI1IIII1l11 -> ScriptsSectionPanel.t("gui.scripts.state.failed");
            default -> lIIl11l111lIIl1ll2.II1Il11l111II11IIl(illI1l1l1) ? ScriptsSectionPanel.t("gui.scripts.state.waiting") : ScriptsSectionPanel.t("gui.scripts.state.off");
        };
    }

    void paragraph(String string, boolean bl) {
        Font font = Fonts.NEW_REGULAR.getFont(4.5f);
        float f5 = (bl ? 144.0f : 236.0f) - 16.0f;
        List<String> list = ScriptsSectionPanel.wrapText(string, font, f5, 10);
        SectionPanel.AsideRenderer asideRenderer = (ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3, f4, zenithStyle) -> {
            float f5 = f2 + 3.0f;
            for (String string : list) {
                ilIlll1llI1I11l11l111I1l1.drawText(font, string, f + 8.0f, f5, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
                f5 += font.height() + 2.0f;
            }
        };
        float f6 = (float)list.size() * (font.height() + 2.0f) + 8.0f;
        if (bl) {
            this.asideCustom(f6, asideRenderer);
        } else {
            this.custom(f6, asideRenderer);
        }
    }

    private void renderEmpty(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, float f, float f2, float f3, float f4, ZenithStyle zenithStyle) {
        Font font = Fonts.NEW_MEDIUM.getFont(5.6f);
        Font font2 = Fonts.NEW_REGULAR.getFont(4.5f);
        float f5 = f2 + 2.0f;
        float f6 = 62.0f;
        ScriptsSectionPanel.card(ilIlll1llI1I11l11l111I1l1, zenithStyle, f + 8.0f, f5, f3 - 16.0f, f6, 0.0f, f4);
        String string = ScriptsSectionPanel.t("gui.scripts.home.emptyTitle");
        List<String> list = ScriptsSectionPanel.wrapText(ScriptsSectionPanel.t("gui.scripts.empty"), font2, f3 - 48.0f, 3);
        float f7 = 6.0f;
        float f8 = 4.0f;
        float f9 = font2.height() + 2.0f;
        float f10 = 6.0f + f7 + font.height() + f8 + (float)list.size() * f9 - 2.0f;
        float f11 = f5 + (f6 - f10) / 2.0f;
        MenuGlyph.CODE.draw(ilIlll1llI1I11l11l111I1l1, f + f3 / 2.0f - 3.0f, f11, zenithStyle.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
        float f12 = f11 + 6.0f + f7;
        ilIlll1llI1I11l11l111I1l1.drawText(font, string, f + (f3 - font.width(string)) / 2.0f, f12, zenithStyle.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
        float f13 = f12 + font.height() + f8;
        for (String string2 : list) {
            ilIlll1llI1I11l11l111I1l1.drawText(font2, string2, f + (f3 - font2.width(string2)) / 2.0f, f13, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
            f13 += font2.height() + 2.0f;
        }
    }

    private float pressFlash(String string) {
        return Smooth.press(this.pressedAt.getOrDefault(string, 0L), 340L);
    }

    private void renderTemplate(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, float f, float f2, float f3, float f4, ZenithStyle zenithStyle, int n3) {
        float f5 = this.creatorAnimation.II1Il11l111II11IIl(1.0f);
        float f6 = MathHelper.clamp(f5 * 1.8f - (float)n3 * 0.15f, 0.0f, 1.0f);
        float f7 = f4 * f6;
        float f8 = (1.0f - f6) * -4.0f;
        MojangApi l11lIlIIll1III12 = new MojangApi(f + 8.0f, f2 + 1.0f + f8, f3 - 16.0f, 16.0f);
        boolean bl = l11lIlIIll1III12.contains(n, n2);
        float f9 = this.hot("template:" + n3, bl);
        ScriptsSectionPanel.card(ilIlll1llI1I11l11l111I1l1, zenithStyle, l11lIlIIll1III12.WeatherRenderer(), l11lIlIIll1III12.WeatherPresets(), l11lIlIIll1III12.width(), l11lIlIIll1III12.height(), f9, f7);
        float f10 = this.pressFlash("hero:template:" + TEMPLATES[n3][0]);
        if (f10 > 0.01f) {
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(l11lIlIIll1III12.WeatherRenderer(), l11lIlIIll1III12.WeatherPresets(), l11lIlIIll1III12.width(), l11lIlIIll1III12.height(), org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent((float)GuiStyle.ROUND.intValue() * 0.7f), zenithStyle.getPrimaryColor().lI11lIl11Il11111llll().CosmeticsCatalog(0.2f * f10).I1lllIIlIlll(f7));
        }
        MenuGlyph menuGlyph = switch (TEMPLATES[n3][0]) {
            case "hud" -> MenuGlyph.WINDOW;
            case "esp" -> MenuGlyph.BOX;
            case "combat" -> MenuGlyph.TARGET;
            case "chat" -> MenuGlyph.CHAT;
            default -> MenuGlyph.CODE;
        };
        menuGlyph.draw(ilIlll1llI1I11l11l111I1l1, l11lIlIIll1III12.WeatherRenderer() + 7.0f, l11lIlIIll1III12.WeatherPresets() + (l11lIlIIll1III12.height() - 6.0f) / 2.0f, (bl ? zenithStyle.getPrimaryColor() : zenithStyle.getTextSecondary()).lI11lIl11Il11111llll().I1lllIIlIlll(f7));
        Object object = Fonts.NEW_MEDIUM.getFont(5.0f);
        Font font = Fonts.NEW_REGULAR.getFont(4.3f);
        String string = ScriptsSectionPanel.t(TEMPLATES[n3][1]);
        ilIlll1llI1I11l11l111I1l1.drawText((Font)object, string, l11lIlIIll1III12.WeatherRenderer() + 18.0f, l11lIlIIll1III12.WeatherPresets() + (l11lIlIIll1III12.height() - ((Font)object).height()) / 2.0f, zenithStyle.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(f7));
        String string2 = bl ? ScriptsSectionPanel.t("gui.scripts.create.value") : ScriptsSectionPanel.t(TEMPLATES[n3][1] + ".short");
        float f11 = l11lIlIIll1III12.WeatherRenderer() + l11lIlIIll1III12.width() - 7.0f - font.width(string2);
        ilIlll1llI1I11l11l111I1l1.drawText(font, font.clip(string2, l11lIlIIll1III12.width() - 30.0f - ((Font)object).width(string)), Math.max(f11, l11lIlIIll1III12.WeatherRenderer() + 24.0f + ((Font)object).width(string)), l11lIlIIll1III12.WeatherPresets() + (l11lIlIIll1III12.height() - font.height()) / 2.0f, (bl ? zenithStyle.getPrimaryColor() : zenithStyle.getTextTertiary()).lI11lIl11Il11111llll().I1lllIIlIlll(f7));
        this.homeHits.add(new Object[]{l11lIlIIll1III12, "template:" + TEMPLATES[n3][0]});
    }

    private static Color levelColor(String string, ZenithStyle zenithStyle) {
        return switch (string) {
            case "error" -> ERROR;
            case "warn" -> WARN;
            case "eval" -> zenithStyle.getTextEnable().lI11lIl11Il11111llll();
            default -> zenithStyle.getTextSecondary().lI11lIl11Il11111llll();
        };
    }

    @Override
    public boolean hasLeftColumn() {
        return this.workspace != null;
    }

    @Override
    protected float asideWidth() {
        return 144.0f;
    }

    @Override
    public boolean charTyped(char c, int n) {
        if (this.configsTab() && !this.inputFocused) {
            return this.configs.charTyped(c, n);
        }
        if (this.inputFocused) {
            if (c >= ' ' && this.input.length() < 2000) {
                this.input.append(c);
            }
            return true;
        }
        if (this.workspace == null) {
            if (this.getActiveTab() == 3 && this.ai.charTyped(c)) {
                return true;
            }
            if (this.storeTab() && this.market.redeem.charTyped(c)) {
                return true;
            }
            if (this.settingsScript != null && this.info().charTyped(c)) {
                return true;
            }
            return super.charTyped(c, n);
        }
        if (this.infoPage) {
            this.info().charTyped(c);
            return true;
        }
        if (this.activeRow != null && this.activeRow.isEditing()) {
            this.activeRow.charTyped(c, n);
            return true;
        }
        this.code.setFocused(true);
        return this.code.charTyped(c);
    }

    private void listToast(String string, boolean bl) {
        if (this.workspace != null) {
            this.toast(string, bl);
        } else {
            this.evalLines.add((bl ? "! " : "  ") + string);
            this.toast(string, bl);
            this.invalidate();
        }
    }

    public void openScriptSettings(IllI1l1l1 illI1l1l1) {
        if (this.workspace != null) {
            this.closeWorkspace();
        }
        super.selectTab(0);
        this.market.showLocal();
        this.openSettings(illI1l1l1);
    }

    @Override
    protected List<SectionPanel.HeaderAction> headerActions() {
        if (this.workspace != null) {
            return List.of();
        }
        return switch (this.getActiveTab()) {
            case 0 -> List.of(new SectionPanel.HeaderAction("new", this.creatorOpen ? MenuGlyph.CLOSE : MenuGlyph.PLUS, ScriptsSectionPanel.t(this.creatorOpen ? "gui.scripts.home.cancel" : "gui.scripts.home.new"), !this.creatorOpen, () -> this.creatorOpen, this::toggleCreator, "gui.scripts.home.new", "gui.scripts.home.new.desc"));
            case 2 -> List.of(this.market.sortAction());
            case 1 -> this.configs.headerActions();
            default -> List.of();
        };
    }

    @Override
    public boolean onMouseClicked(double range, double d2, ll1111Il1l1l1lII111 ll1111Il1l1l1lII1112) {
        return this.handleClick(range, d2, ll1111Il1l1l1lII1112);
    }

    public void filesDropped(List<Path> list) {
        if (this.workspace == null && this.getActiveTab() == 3) {
            this.ai.attachFiles(list);
        }
    }

    static {
        __avt = ScriptsSectionPanel.__aetherealVaultGate();
        ERROR = new Color(242, 79, 68);
        WARN = new Color(247, 206, 59);
        OK = new Color(96, 214, 128);
        EDITOR_BG = new Color(10, 11, 16, 150);
        TIME = new SimpleDateFormat("HH:mm:ss");
        TEMPLATES = new String[][]{{"empty", "gui.scripts.template.empty"}, {"hud", "gui.scripts.template.hud"}, {"esp", "gui.scripts.template.esp"}, {"combat", "gui.scripts.template.combat"}, {"chat", "gui.scripts.template.chat"}, {"fun", "gui.scripts.template.fun"}};
    }

    @Override
    protected void selectTab(int n) {
        if (n != this.getActiveTab()) {
            this.ai.commitFields();
            if (this.settingsScript != null) {
                this.closeSettings();
            }
        }
        super.selectTab(n);
    }

    private boolean handleHome(Object[] objectArray) {
        Object object;
        Object object2;
        lIIl11l111lIIl1ll lIIl11l111lIIl1ll2 = ScriptsSectionPanel.host();
        if (lIIl11l111lIIl1ll2 == null) {
            return false;
        }
        String string = (String)objectArray[1];
        if (objectArray.length > 2 && (object2 = objectArray[2]) instanceof IllI1l1l1) {
            Object object3 = (IllI1l1l1)object2;
            this.pressedAt.put("row:" + ((IllI1l1l1)object3).getId(), System.currentTimeMillis());
        } else {
            this.pressedAt.put("hero:" + string, System.currentTimeMillis());
            object = objectArray[0];
            if (object instanceof MojangApi) {
                object2 = (MojangApi)object;
                this.pressFx.press("hero:" + string, this.lastClickX >= 0.0 ? this.lastClickX : (double)(((MojangApi)object2).WeatherRenderer() + ((MojangApi)object2).width() / 2.0f), this.lastClickY >= 0.0 ? this.lastClickY : (double)(((MojangApi)object2).WeatherPresets() + ((MojangApi)object2).height() / 2.0f));
            }
        }
        switch (string) {
            case "new": {
                this.creatorOpen = !this.creatorOpen;
                this.creatorAnimation.reset(0.0f);
                this.creatorAnimation.IllI1l1l1(1.0f);
                this.invalidate();
                break;
            }
            case "reload": {
                lIIl11l111lIIl1ll2.lIlIIIl1Il1l1l();
                this.invalidate();
                break;
            }
            case "folder": {
                Util.getOperatingSystem().open(lIIl11l111lIIl1ll2.IlI1I1l1l1llIl1l1l1l1ll().toFile());
                break;
            }
            case "api": {
                Util.getOperatingSystem().open(lIIl11l111lIIl1ll2.IlI1I1l1l1llIl1l1l1l1ll().resolve("API.sizeList").toFile());
                break;
            }
            case "toggle": {
                object = (IllI1l1l1)objectArray[2];
                lIIl11l111lIIl1ll2.II1Il11l111II11IIl((IllI1l1l1)object, !lIIl11l111lIIl1ll2.II1Il11l111II11IIl((IllI1l1l1)object));
                this.invalidate();
                break;
            }
            case "open": {
                this.openWorkspace((IllI1l1l1)objectArray[2]);
                break;
            }
            case "update": {
                this.market.update(lIIl11l111lIIl1ll2, (IllI1l1l1)objectArray[2]);
                break;
            }
            default: {
                if (!string.startsWith("template:")) {
                    return false;
                }
                this.creatorOpen = false;
                this.create(string.substring("template:".length()));
            }
        }
        return true;
    }

    @Override
    protected float footerHeight() {
        return this.workspace == null && this.getActiveTab() == 3 ? this.ai.footerHeight() : 0.0f;
    }

    @Override
    public float getContentWidth() {
        return 380.0f + NLMenuScreen.extraWidth;
    }

    @Override
    public boolean keyPressed(int n, int n2, int n3) {
        boolean bl;
        if (this.configsTab() && !this.inputFocused) {
            return this.configs.keyPressed(n, n2, n3);
        }
        boolean bl2 = bl = (n3 & 2) != 0;
        if (this.inputFocused) {
            switch (n) {
                case 257: 
                case 335: {
                    this.runInput();
                    break;
                }
                case 259: {
                    if (this.input.isEmpty()) break;
                    this.input.setLength(this.input.length() - 1);
                    break;
                }
                case 256: {
                    this.inputFocused = false;
                    break;
                }
                case 265: {
                    if (this.history.isEmpty()) break;
                    this.historyIndex = this.historyIndex < 0 ? this.history.size() - 1 : Math.max(0, this.historyIndex - 1);
                    this.input.setLength(0);
                    this.input.append(this.history.get(this.historyIndex));
                    break;
                }
                case 264: {
                    if (this.historyIndex < 0) break;
                    ++this.historyIndex;
                    this.input.setLength(0);
                    if (this.historyIndex < this.history.size()) {
                        this.input.append(this.history.get(this.historyIndex));
                        break;
                    }
                    this.historyIndex = -1;
                    break;
                }
                case 86: {
                    String string;
                    if (!bl || (string = MinecraftClient.getInstance().keyboard.getClipboard()) == null) break;
                    this.input.append(string.replace("\n", " "));
                    break;
                }
            }
            return true;
        }
        if (this.workspace == null) {
            if (this.getActiveTab() == 3 && this.ai.keyPressed(n, n3)) {
                return true;
            }
            if (this.storeTab() && this.market.redeem.isFocused()) {
                if (n == 257 || n == 335) {
                    this.market.doRedeem();
                } else {
                    this.market.redeem.keyPressed(n, n3);
                }
                return true;
            }
            if (this.settingsScript != null) {
                if (bl && n == 83) {
                    this.info().apply();
                    return true;
                }
                if (this.info().keyPressed(n, n3)) {
                    return true;
                }
                if (n == 256) {
                    this.closeSettings();
                    return true;
                }
            }
            return super.keyPressed(n, n2, n3);
        }
        if (bl && n == 83) {
            if (this.infoPage) {
                this.info().apply();
            } else {
                this.save();
            }
            return true;
        }
        if (this.infoPage) {
            if (this.info().keyPressed(n, n3)) {
                return true;
            }
            if (n == 256) {
                this.showCode();
                return true;
            }
            return n < 290;
        }
        if (this.activeRow != null && this.activeRow.isEditing()) {
            this.activeRow.keyPressed(n, n2, n3);
            return true;
        }
        if (n == 256) {
            if (this.code.hasCompletions()) {
                this.code.closeCompletions();
            } else {
                this.closeWorkspace();
            }
            return true;
        }
        if (!this.code.isFocused()) {
            this.code.setFocused(true);
        }
        return this.code.keyPressed(n, n3);
    }

    void openConfigsCloud() {
        this.selectTab(1);
        this.configs.openCloudTab();
    }

    private static lIIl11l111lIIl1ll host() {
        return II1Il11l111II11IIl.l1I1IlllIlI() == null ? null : II1Il11l111II11IIl.l1I1IlllIlI().IIIlll111l111();
    }

    private void save() {
        lIIl11l111lIIl1ll lIIl11l111lIIl1ll2 = ScriptsSectionPanel.host();
        if (lIIl11l111lIIl1ll2 == null || this.workspace == null || this.file == null) {
            return;
        }
        try {
            lIIl11l111lIIl1ll2.II1Il11l111II11IIl(this.workspace, this.file, this.code.getText());
            this.code.markSaved();
            lIIl11l111lIIl1ll2.l1I1IlllIlI(this.workspace);
            this.code.setErrorLine(lIIl11l111lIIl1ll.II1Il11l111II11IIl(this.workspace, this.file));
            this.moduleRows.clear();
            if (this.workspace.IlIl1lIIIlIlI1ll1II1l11l1l().isBlank()) {
                this.toast(ScriptsSectionPanel.t("gui.scripts.toast.saved"), false);
            } else {
                this.toast(this.workspace.IlIl1lIIIlIlI1ll1II1l11l1l(), true);
            }
        }
        catch (Exception exception) {
            this.toast(ScriptsSectionPanel.t("gui.scripts.toast.saveFailed") + " " + exception.getMessage(), true);
        }
    }

    @Override
    protected MenuGlyph headerIcon() {
        return MenuGlyph.CODE;
    }

    @Override
    public void renderPriority(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, float f, float f2, float f3) {
        if (this.configsTab()) {
            this.configs.renderPriority(ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3);
            return;
        }
        super.renderPriority(ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3);
    }

    private void showCode() {
        if (this.infoPage && this.info != null && this.info.isDirty()) {
            this.info.apply();
        }
        this.infoPage = false;
    }

    @Override
    public void close() {
        this.configs.close();
        this.ai.commitFields();
        if (this.workspace != null && this.code != null && this.code.isDirty()) {
            this.save();
        }
        super.close();
    }

    public ScriptsSectionPanel() {
        this.configs.setEmbedded(true);
        this.enteredAt = System.currentTimeMillis();
        this.enteredTab = -1;
        this.asideEnteredAt = System.currentTimeMillis();
        this.fileCounts = new HashMap<String, FileCount>();
        this.switchAnimations = new HashMap<String, Animation>();
        this.pressedAt = new HashMap<String, Long>();
        this.lastClickX = -1.0;
        this.lastClickY = -1.0;
    }

    static void card(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, ZenithStyle zenithStyle, float f, float f2, float f3, float f4, float f5, float f6) {
        org.zenith.utility.render.display.base.II1Il11l111II11IIl iI1Il11l111II11IIl = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent((float)GuiStyle.ROUND.intValue() * 0.7f);
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f, f2, f3, f4, iI1Il11l111II11IIl, ScriptsSectionPanel.cardFill(zenithStyle, f5).I1lllIIlIlll(f6));
        ilIlll1llI1I11l11l111I1l1.drawRoundedBorder(f, f2, f3, f4, 0.15f, iI1Il11l111II11IIl, zenithStyle.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(2.0f + f5 * 2.0f).I1lllIIlIlll(f6));
    }

    void toggleCreator() {
        this.creatorOpen = !this.creatorOpen;
        this.creatorAnimation.reset(0.0f);
        this.creatorAnimation.IllI1l1l1(1.0f);
        this.invalidate();
    }

    boolean toast(double range, double d2, ll1111Il1l1l1lII111 ll1111Il1l1l1lII1112) {
        return false;
    }

    lIIl11l111lIIl1ll hostOrNull() {
        return ScriptsSectionPanel.host();
    }

    @Override
    public float extraWidth() {
        return this.workspace != null ? 40.0f : 0.0f;
    }

    private void create(String string) {
        lIIl11l111lIIl1ll lIIl11l111lIIl1ll2 = ScriptsSectionPanel.host();
        if (lIIl11l111lIIl1ll2 == null) {
            return;
        }
        Object object = "script";
        int n = 2;
        while (lIIl11l111lIIl1ll2.I1lIIl1Il1lIll1lIl1l11lIlI((String)object) != null || Files.exists(lIIl11l111lIIl1ll2.IlI1I1l1l1llIl1l1l1l1ll().resolve((String)object), new LinkOption[0])) {
            object = "script" + n;
            ++n;
        }
        try {
            IllI1l1l1 illI1l1l1 = lIIl11l111lIIl1ll2.IIlIlll11I1III1IIlIl111111ll((String)object, string);
            lIIl11l111lIIl1ll2.II1Il11l111II11IIl(illI1l1l1, true);
            this.invalidate();
            this.openWorkspace(illI1l1l1);
        }
        catch (Exception exception) {
            this.evalLines.add("! " + exception.getMessage());
        }
    }

    private static float crumb(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, Font font, String string, float f, float f2, Color i1111IIl1ll1l111lIIl111lIl, float f3) {
        ilIlll1llI1I11l11l111I1l1.drawText(font, string, f, f2 - font.height() / 2.0f, i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll(f3));
        return f + font.width(string) + 5.0f;
    }

    private void closeSettings() {
        if (this.info != null && this.info.isDirty()) {
            this.info.apply();
        }
        this.settingsScript = null;
        this.invalidate();
    }

    private void renderRow(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, float f, float f2, float f3, float f4, ZenithStyle zenithStyle, lIIl11l111lIIl1ll lIIl11l111lIIl1ll2, RowInfo rowInfo) {
        String string;
        float f5;
        IllI1l1l1 illI1l1l1 = rowInfo.script();
        MojangApi l11lIlIIll1III12 = ScriptMarketTab.cardRect(f, f2, f3);
        boolean bl = l11lIlIIll1III12.contains(n, n2);
        boolean bl2 = this.settingsScript != null && this.settingsScript.getId().equals(illI1l1l1.getId());
        float f6 = this.hot("row:" + illI1l1l1.getId(), bl);
        float f7 = this.hot("rowsel:" + illI1l1l1.getId(), bl2);
        boolean bl3 = illI1l1l1.Ill111IlIll1l1l1l1l1l() == IllI1l1l1.l1I1IlllIlI.Illl111IlllIlllI1IIII1l11;
        Color i1111IIl1ll1l111lIIl111lIl = zenithStyle.getPrimaryColor().lI11lIl11Il11111llll();
        int n3 = illI1l1l1.Il1IIlI11I();
        Color i1111IIl1ll1l111lIIl111lIl2 = bl3 ? ERROR : (n3 == -1 ? i1111IIl1ll1l111lIIl111lIl : new Color(n3));
        ScriptMarketTab.drawCard(ilIlll1llI1I11l11l111I1l1, zenithStyle, l11lIlIIll1III12, f6, f7, this.pressFlash("row:" + illI1l1l1.getId()), i1111IIl1ll1l111lIIl111lIl2, f4);
        float f8 = 22.0f;
        float f9 = l11lIlIIll1III12.WeatherRenderer() + 7.0f;
        float f10 = ScriptMarketTab.cardAvatarY(l11lIlIIll1III12);
        Identifier identifier = ScriptIcons.get(illI1l1l1);
        if (identifier != null) {
            ilIlll1llI1I11l11l111I1l1.drawRoundedTexture(identifier, f9, f10, f8, f8, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(f8 * 0.3f), Color.Sa.I1lllIIlIlll(f4));
        } else {
            ScriptMarketTab.letterAvatar(ilIlll1llI1I11l11l111I1l1, i1111IIl1ll1l111lIIl111lIl2, illI1l1l1.PreRenderTickEvent(), f9, f10, f8, f4);
        }
        Color i1111IIl1ll1l111lIIl111lIl3 = illI1l1l1.isRunning() ? OK : (bl3 ? ERROR : zenithStyle.getTextTertiary().lI11lIl11Il11111llll());
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f9 + f8 - 4.5f, f10 + f8 - 4.5f, 6.0f, 6.0f, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(3.0f), ScriptsSectionPanel.cardFill(zenithStyle, f6).I1lllIIlIlll(f4));
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f9 + f8 - 3.5f, f10 + f8 - 3.5f, 4.0f, 4.0f, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(2.0f), i1111IIl1ll1l111lIIl111lIl3.I1lllIIlIlll(f4));
        float f11 = 14.0f;
        float f12 = 8.0f;
        float f13 = l11lIlIIll1III12.WeatherRenderer() + l11lIlIIll1III12.width() - 7.0f - f11;
        float f14 = l11lIlIIll1III12.WeatherPresets() + (l11lIlIIll1III12.height() - f12) / 2.0f;
        StoreManager.IllI1l1l1 illI1l1l12 = this.market.updateFor(lIIl11l111lIIl1ll2, illI1l1l1);
        boolean bl4 = this.market.updating(lIIl11l111lIIl1ll2, illI1l1l1);
        MojangApi l11lIlIIll1III13 = null;
        if (illI1l1l12 != null || bl4) {
            String string2 = ScriptsSectionPanel.t(bl4 ? "gui.scripts.market.busy" : "gui.scripts.market.update");
            l11lIlIIll1III13 = ScriptMarketTab.pillRect(l11lIlIIll1III12, f13 - 7.0f, string2);
            boolean bl5 = l11lIlIIll1III13.contains(n, n2);
            ScriptMarketTab.drawPill(ilIlll1llI1I11l11l111I1l1, zenithStyle, l11lIlIIll1III13, string2, false, this.hot("upd:" + illI1l1l1.getId(), bl5), bl4, f4);
            if (bl5 && illI1l1l12 != null) {
                HoverInfo.request(ScriptsSectionPanel.t("gui.scripts.market.update"), ScriptsSectionPanel.t("gui.scripts.market.update.row").replace("{v}", String.valueOf(illI1l1l12.lI11lIlllIIlIIl1IlIll1II1())));
            }
        }
        float f15 = ScriptMarketTab.cardTextX(l11lIlIIll1III12);
        float f16 = (l11lIlIIll1III13 != null ? l11lIlIIll1III13.WeatherRenderer() : f13) - 7.0f;
        ScriptMarketTab.CardLines cardLines = ScriptMarketTab.cardLines(l11lIlIIll1III12);
        Font font = ScriptMarketTab.cardNoteFont();
        float f17 = this.hot("open:" + illI1l1l1.getId(), bl && l11lIlIIll1III13 == null);
        String string3 = ScriptsSectionPanel.t("gui.scripts.card.open");
        float f18 = f16 - font.width(string3);
        float f19 = f17 > 0.01f ? f18 - 6.0f : f16;
        ScriptMarketTab.drawTitleLine(ilIlll1llI1I11l11l111I1l1, zenithStyle, illI1l1l1.PreRenderTickEvent(), (String)(illI1l1l1.IllIIlIl11llIIlIIl1().isBlank() ? "" : "v" + illI1l1l1.IllIIlIl11llIIlIIl1()), "", null, f15, f19, cardLines.title(), f4);
        if (f17 > 0.01f) {
            f5 = cardLines.title() + ScriptMarketTab.cardTitleFont().height() - font.height();
            ilIlll1llI1I11l11l111I1l1.drawText(font, string3, f18 + (1.0f - f17) * 6.0f, f5, i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll(f4 * f17));
        }
        if (!illI1l1l1.IlIl1lIIIlIlI1ll1II1l11l1l().isBlank()) {
            ScriptMarketTab.drawDescription(ilIlll1llI1I11l11l111I1l1, zenithStyle, illI1l1l1.IlIl1lIIIlIlI1ll1II1l11l1l(), ERROR, f15, f16, cardLines.note(), f4);
        } else {
            ScriptMarketTab.drawDescription(ilIlll1llI1I11l11l111I1l1, zenithStyle, illI1l1l1.getDescription(), null, f15, f16, cardLines.note(), f4);
        }
        f5 = ScriptMarketTab.drawTags(ilIlll1llI1I11l11l111I1l1, zenithStyle, Arrays.asList(illI1l1l1.lIll1l1II1I1Il11111lII().split(",")), f15, f15, f16, cardLines.meta(), f4);
        ArrayList<String> arrayList = new ArrayList<String>();
        arrayList.add(this.stateText(lIIl11l111lIIl1ll2, illI1l1l1));
        lIlI1I111IIlI11I1I1l.IllI1l1l1 illI1l1l13 = lIlI1I111IIlI11I1I1l.lIl11I1111lIll1lIll(illI1l1l1);
        if (illI1l1l13 != null) {
            arrayList.add(illI1l1l13.mine() ? ScriptsSectionPanel.t("gui.scripts.market.origin.mine") : ScriptsSectionPanel.t("gui.scripts.market.origin.from").replace("{n}", illI1l1l13.I1lllI11l1111lIl111ll().isBlank() ? "?" : illI1l1l13.I1lllI11l1111lIl111ll()));
        }
        if (illI1l1l1.lII111IlII1I11llIl1() && !(string = l1IIl11lI.l11IllI1I11(illI1l1l1)).isEmpty()) {
            arrayList.add(ScriptsSectionPanel.t("gui.scripts.market.rights").replace("{r}", string));
        }
        if (!illI1l1l1.lll11III11l1lIl1I11lII11Il().isEmpty()) {
            arrayList.add(ScriptsSectionPanel.t("gui.scripts.card.modules").replace("{n}", String.valueOf(illI1l1l1.lll11III11l1lIl1I11lII11Il().size())));
        }
        if (!(string = ScriptsSectionPanel.ago(rowInfo.modified())).isEmpty()) {
            arrayList.add(string);
        }
        ScriptMarketTab.drawMeta(ilIlll1llI1I11l11l111I1l1, String.join((CharSequence)"  \u00b7  ", arrayList), zenithStyle.getTextTertiary().lI11lIl11Il11111llll(), f5, f15, f16, cardLines.meta(), f4);
        this.drawSwitch(ilIlll1llI1I11l11l111I1l1, "script:" + illI1l1l1.getId(), f13, f14, f11, f12, lIIl11l111lIIl1ll2.II1Il11l111II11IIl(illI1l1l1), f4, zenithStyle);
        if (bl) {
            HoverInfo.request(illI1l1l1.PreRenderTickEvent(), ScriptsSectionPanel.t("gui.scripts.card.hint"));
        }
        this.homeHits.add(new Object[]{new MojangApi(f13 - 5.0f, l11lIlIIll1III12.WeatherPresets(), f11 + 12.0f, l11lIlIIll1III12.height()), "toggle", illI1l1l1});
        if (l11lIlIIll1III13 != null) {
            this.homeHits.add(new Object[]{l11lIlIIll1III13, "update", illI1l1l1});
        }
        this.homeHits.add(new Object[]{l11lIlIIll1III12, "open", illI1l1l1});
    }

    @Override
    protected String headerTitle() {
        return "Scripts & Configs";
    }

    void drawSwitch(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, String string2, float f, float f2, float f3, float f4, boolean bl, float f5, ZenithStyle zenithStyle) {
        float f6 = this.switchAnimations.computeIfAbsent(string2, string -> new Animation(220L, bl ? 1.0f : 0.0f, Ill111IlI11l.l1llIlll1IIIIll11l1l11lII)).II1Il11l111II11IIl(bl ? 1.0f : 0.0f);
        Color i1111IIl1ll1l111lIIl111lIl = zenithStyle.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(3.0f);
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f, f2, f3, f4, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(f4 / 2.0f), i1111IIl1ll1l111lIIl111lIl.IllI1l1l1(zenithStyle.getPrimaryColor().lI11lIl11Il11111llll(), f6).I1lllIIlIlll(f5));
        float f7 = f4 - 2.0f;
        float f8 = f + 1.0f + (f3 - f7 - 2.0f) * f6;
        float f9 = (float)Math.sin((double)f6 * Math.PI) * 1.5f;
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f8 - f9 * 0.5f, f2 + 1.0f, f7 + f9, f7, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(f7 / 2.0f), zenithStyle.getTextSecondary().lI11lIl11Il11111llll().IllI1l1l1(Color.Sa, f6).I1lllIIlIlll(f5));
    }

    private void showInfo() {
        if (this.workspace == null) {
            return;
        }
        if (this.code != null && this.code.isDirty()) {
            this.save();
        }
        this.infoPage = true;
        this.info().open(this.workspace);
    }

    private void renderWorkspaceConsole(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, float f, ZenithStyle zenithStyle) {
        MojangApi l11lIlIIll1III12 = this.consoleBounds;
        lIIl11l111lIIl1ll lIIl11l111lIIl1ll2 = ScriptsSectionPanel.host();
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(l11lIlIIll1III12.WeatherRenderer(), l11lIlIIll1III12.WeatherPresets(), l11lIlIIll1III12.width(), l11lIlIIll1III12.height(), org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(4.0f), EDITOR_BG.I1lllIIlIlll(f));
        Font font = Fonts.NEW_MEDIUM.getFont(4.2f);
        Font font2 = Fonts.NEW_REGULAR.getFont(4.4f);
        ilIlll1llI1I11l11l111I1l1.drawText(font, ScriptsSectionPanel.t("gui.scripts.ws.console"), l11lIlIIll1III12.WeatherRenderer() + 6.0f, l11lIlIIll1III12.WeatherPresets() + 5.0f, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f));
        List list = lIIl11l111lIIl1ll2 != null ? lIIl11l111lIIl1ll2.I1I1lI111lII1(this.workspace) : List.of();
        int n = list.size() + this.evalLines.size();
        float f2 = font2.height() + 2.5f;
        float f3 = l11lIlIIll1III12.WeatherPresets() + 13.0f;
        float f4 = 13.0f;
        float f5 = l11lIlIIll1III12.WeatherPresets() + l11lIlIIll1III12.height() - f4 - 6.0f;
        int n2 = Math.max(1, (int)((f5 - f3) / f2));
        this.consoleScroll = MathHelper.clamp(this.consoleScroll, 0.0f, (float)Math.max(0, n - n2));
        int n3 = Math.max(0, n - n2 - (int)this.consoleScroll);
        float f6 = f3;
        for (int i = n3; i < Math.min(n, n3 + n2); ++i) {
            String string;
            Object object;
            if (i < list.size()) {
                lIIl11l111lIIl1ll.l1I1IlllIlI l1I1IlllIlI2 = (lIIl11l111lIIl1ll.l1I1IlllIlI)list.get(i);
                object = TIME.format(new Date(l1I1IlllIlI2.time())) + "  " + l1I1IlllIlI2.text();
                string = l1I1IlllIlI2.llIIIII1Il11llIllI1I1l1ll1lll();
            } else {
                object = this.evalLines.get(i - list.size());
                string = ((String)object).startsWith("! ") ? "error" : "eval";
            }
            ilIlll1llI1I11l11l111I1l1.drawText(font2, font2.clip((String)object, l11lIlIIll1III12.width() - 12.0f), l11lIlIIll1III12.WeatherRenderer() + 6.0f, f6, ScriptsSectionPanel.levelColor(string, zenithStyle).I1lllIIlIlll(f));
            f6 += f2;
        }
        this.inputBounds = new MojangApi(l11lIlIIll1III12.WeatherRenderer() + 4.0f, l11lIlIIll1III12.WeatherPresets() + l11lIlIIll1III12.height() - f4 - 4.0f, l11lIlIIll1III12.width() - 8.0f, f4);
        this.renderInput(ilIlll1llI1I11l11l111I1l1, this.inputBounds, f, zenithStyle, this.workspace.isRunning() ? ScriptsSectionPanel.t("gui.scripts.ws.inputHint") : ScriptsSectionPanel.t("gui.scripts.console.hint"));
    }

    static void flowGlow(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, float f, float f2, float f3, float f4, org.zenith.utility.render.display.base.II1Il11l111II11IIl iI1Il11l111II11IIl, Color i1111IIl1ll1l111lIIl111lIl, float f5, float f6) {
        double range = (double)System.currentTimeMillis() / 1000.0;
        double d2 = range * 0.42 + Math.sin(range * 0.31) * 0.9;
        float f7 = (float)Math.cos(d2);
        float f8 = (float)Math.sin(d2);
        float f9 = f5 * (0.85f + 0.15f * (float)Math.sin(range * 0.8));
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f, f2, f3, f4, iI1Il11l111II11IIl, org.zenith.utility.render.display.base.lIIl11l111lIIl1ll.II1Il11l111II11IIl(ScriptsSectionPanel.glowCorner(i1111IIl1ll1l111lIIl111lIl, -f7 - f8, f9, f6), ScriptsSectionPanel.glowCorner(i1111IIl1ll1l111lIIl111lIl, -f7 + f8, f9, f6), ScriptsSectionPanel.glowCorner(i1111IIl1ll1l111lIIl111lIl, f7 - f8, f9, f6), ScriptsSectionPanel.glowCorner(i1111IIl1ll1l111lIIl111lIl, f7 + f8, f9, f6)));
    }

    @Override
    protected boolean pressFeedback() {
        return true;
    }

    @Override
    public boolean hasHeaderSearch() {
        return this.workspace == null && this.getActiveTab() != 3;
    }

    public float[] onMouseReleased(float[][] fArray) {
        return null;
    }

    void closeSettingsIfOpen() {
        if (this.settingsScript != null) {
            this.closeSettings();
        }
        this.creatorOpen = false;
    }

    @Override
    public void renderLeftColumn(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, float f, float f2, float f3, float f4, float f5) {
        String[] stringArray;
        float f6;
        int n3;
        boolean bl;
        long tracers;
        ZenithStyle zenithStyle = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
        lIIl11l111lIIl1ll lIIl11l111lIIl1ll2 = ScriptsSectionPanel.host();
        if (zenithStyle == null || this.workspace == null || lIIl11l111lIIl1ll2 == null) {
            return;
        }
        if (++this.filesTick % 40 == 0 && (tracers = System.currentTimeMillis()) - this.filesAt >= 500L) {
            this.filesAt = tracers;
            this.files = lIIl11l111lIIl1ll2.I1l11IIlIIIll1l1lI1II(this.workspace);
        }
        this.leftBounds = new MojangApi(f2, f3, f4, f5);
        Font font = Fonts.NEW_MEDIUM.getFont(5.2f);
        Font font2 = Fonts.NEW_REGULAR.getFont(4.4f);
        Font font3 = Fonts.NEW_MEDIUM.getFont(4.2f);
        float f7 = 10.0f;
        this.backRect = new MojangApi(f2 + 6.0f, f3 + 6.0f, f4 - 12.0f, 14.0f);
        boolean bl2 = this.backRect.contains(n, n2);
        if (bl2) {
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(this.backRect.WeatherRenderer(), this.backRect.WeatherPresets(), this.backRect.width(), this.backRect.height(), org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(4.0f), zenithStyle.getSurfaceEnableBackground().lI11lIl11Il11111llll().I1lllIIlIlll(f * 0.4f));
        }
        ilIlll1llI1I11l11l111I1l1.drawText(font, "\u2039  " + ScriptsSectionPanel.t("gui.scripts.ws.back"), f2 + f7, this.backRect.WeatherPresets() + (14.0f - font.height()) / 2.0f, (bl2 ? zenithStyle.getTextEnable() : zenithStyle.getTextSecondary()).lI11lIl11Il11111llll().I1lllIIlIlll(f));
        float f8 = f3 + 30.0f;
        Font font4 = Fonts.NEW_SEMIBOLD.getFont(6.0f);
        ScriptInfoPage.drawAvatar(ilIlll1llI1I11l11l111I1l1, zenithStyle, this.workspace, f2 + f7, f8 - 1.0f, 20.0f, f, -2);
        ilIlll1llI1I11l11l111I1l1.drawText(font4, font4.clip(this.workspace.PreRenderTickEvent(), f4 - f7 * 2.0f - 25.0f), f2 + f7 + 25.0f, f8, zenithStyle.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(f));
        boolean bl3 = bl = this.workspace.Ill111IlIll1l1l1l1l1l() == IllI1l1l1.l1I1IlllIlI.Illl111IlllIlllI1IIII1l11;
        Color i1111IIl1ll1l111lIIl111lIl = this.workspace.isRunning() ? OK : (bl ? ERROR : zenithStyle.getTextTertiary().lI11lIl11Il11111llll());
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f2 + f7 + 25.0f, (f8 += font4.height() + 3.0f) + font2.height() / 2.0f - 1.5f, 3.0f, 3.0f, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.5f), i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll(f));
        ilIlll1llI1I11l11l111I1l1.drawText(font2, font2.clip(this.stateText(lIIl11l111lIIl1ll2, this.workspace) + (String)(this.workspace.IllIIlIl11llIIlIIl1().isBlank() ? "" : "  \u00b7  v" + this.workspace.IllIIlIl11llIIlIIl1()), f4 - f7 * 2.0f - 31.0f), f2 + f7 + 31.0f, f8, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f));
        this.infoRect = null;
        ilIlll1llI1I11l11l111I1l1.drawText(font3, ScriptsSectionPanel.t("gui.scripts.ws.files"), f2 + f7, f8 += font2.height() + 10.0f, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f));
        f8 += font3.height() + 5.0f;
        this.fileRects.clear();
        Path path = this.workspace.l1I1l1lIlIl1l1IlI1l11l() == null ? this.workspace.I1lllI11lI1I11Il1Il11I11().getParent() : this.workspace.l1I1l1lIlIl1l1IlI1l11l();
        float f9 = this.workspaceAnimation.I1IlII1l1l1lll();
        float f10 = f3 + f5 - 44.0f;
        float f11 = -1.0f;
        for (n3 = 0; n3 < this.files.size() && !((f6 = f8 + (float)n3 * 15.0f) > f10); ++n3) {
            if (this.infoPage || !this.files.get(n3).equals(this.file)) continue;
            f11 = f6;
        }
        if (f11 >= 0.0f) {
            if (!this.filePlateReady) {
                this.filePlate.reset(f11);
                this.filePlateReady = true;
            }
            float f12 = this.filePlate.II1Il11l111II11IIl(f11);
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f2 + 6.0f, f12, f4 - 12.0f, 14.0f, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(4.0f), zenithStyle.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(f * 0.2f));
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f2 + 6.0f, f12 + 3.5f, 1.5f, 7.0f, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(0.75f), zenithStyle.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(f));
        }
        n3 = 0;
        for (Path stringArray2 : this.files) {
            boolean bl4;
            float stringArray3 = f8 + (float)n3 * 15.0f;
            if (stringArray3 > f10) break;
            float f12 = f * MathHelper.clamp(f9 * 3.0f - (float)n3 * 0.25f, 0.0f, 1.0f);
            MojangApi l11lIlIIll1III12 = new MojangApi(f2 + 6.0f, stringArray3, f4 - 12.0f, 14.0f);
            boolean bl5 = bl4 = !this.infoPage && stringArray2.equals(this.file);
            if (!bl4 && l11lIlIIll1III12.contains(n, n2)) {
                ilIlll1llI1I11l11l111I1l1.drawRoundedRect(l11lIlIIll1III12.WeatherRenderer(), l11lIlIIll1III12.WeatherPresets(), l11lIlIIll1III12.width(), l11lIlIIll1III12.height(), org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(4.0f), zenithStyle.getSurfaceEnableBackground().lI11lIl11Il11111llll().I1lllIIlIlll(f12 * 0.35f));
            }
            String string = path.relativize(stringArray2).toString().replace('\\', '/');
            boolean bl6 = lIIl11l111lIIl1ll.II1Il11l111II11IIl(this.workspace, stringArray2) > 0;
            (string.endsWith(".deathMinutes") ? MenuGlyph.CODE : MenuGlyph.TEXT).draw(ilIlll1llI1I11l11l111I1l1, l11lIlIIll1III12.WeatherRenderer() + 5.0f, stringArray3 + 4.0f, (bl4 ? zenithStyle.getPrimaryColor().lI11lIl11Il11111llll() : zenithStyle.getTextTertiary().lI11lIl11Il11111llll()).I1lllIIlIlll(f12));
            ilIlll1llI1I11l11l111I1l1.drawText(font2, font2.clip(string + (bl4 && this.code.isDirty() ? "  \u2022" : ""), l11lIlIIll1III12.width() - 22.0f), l11lIlIIll1III12.WeatherRenderer() + 15.0f, stringArray3 + (14.0f - font2.height()) / 2.0f, (bl6 ? ERROR : (bl4 ? zenithStyle.getTextEnable().lI11lIl11Il11111llll() : zenithStyle.getTextSecondary().lI11lIl11Il11111llll())).I1lllIIlIlll(f12));
            this.fileRects.add(new Object[]{l11lIlIIll1III12, stringArray2});
            ++n3;
        }
        this.newFileRect = null;
        if (this.workspace.l1I1l1lIlIl1l1IlI1l11l() != null) {
            float f15 = f8 + (float)n3 * 15.0f + 2.0f;
            this.newFileRect = new MojangApi(f2 + 6.0f, f15, f4 - 12.0f, 14.0f);
            boolean bl7 = this.newFileRect.contains(n, n2);
            ilIlll1llI1I11l11l111I1l1.drawText(font2, "+  " + ScriptsSectionPanel.t("gui.scripts.ws.newFile"), f2 + 11.0f, f15 + (14.0f - font2.height()) / 2.0f, (bl7 ? zenithStyle.getTextEnable() : zenithStyle.getTextTertiary()).lI11lIl11Il11111llll().I1lllIIlIlll(f));
        }
        float f16 = f3 + f5 - 74.0f;
        if (!this.infoPage && this.code != null && f16 > f8 + (float)n3 * 15.0f + 24.0f) {
            String[] f17;
            ilIlll1llI1I11l11l111I1l1.drawText(font3, ScriptsSectionPanel.t("gui.scripts.ws.stats"), f2 + f7, f16, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f));
            f16 += font3.height() + 4.0f;
            for (String string : f17 = new String[]{ScriptsSectionPanel.t("gui.scripts.ws.lines").replace("{n}", String.valueOf(this.code.lineCount())), ScriptsSectionPanel.t("gui.scripts.ws.caret").replace("{tracers}", String.valueOf(this.code.caretLine())).replace("{c}", String.valueOf(this.code.caretColumn())), ScriptsSectionPanel.t("gui.scripts.ws.modulesCount").replace("{n}", String.valueOf(this.workspace.lll11III11l1lIl1I11lII11Il().size()))}) {
                ilIlll1llI1I11l11l111I1l1.drawText(font2, font2.clip(string, f4 - f7 * 2.0f), f2 + f7, f16, zenithStyle.getTextSecondary().lI11lIl11Il11111llll().I1lllIIlIlll(f));
                f16 += font2.height() + 2.5f;
            }
        }
        float f13 = f3 + f5 - 36.0f;
        ilIlll1llI1I11l11l111I1l1.drawRect(f2 + f7, f13 - 6.0f, f4 - f7 * 2.0f, 1.0f, zenithStyle.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(f * 2.0f));
        for (String string : stringArray = new String[]{"Ctrl+S  " + ScriptsSectionPanel.t("gui.scripts.hint.save"), "Ctrl+Space  " + ScriptsSectionPanel.t("gui.scripts.hint.complete"), "Esc  " + ScriptsSectionPanel.t("gui.scripts.hint.back")}) {
            ilIlll1llI1I11l11l111I1l1.drawText(font2, font2.clip(string, f4 - f7 * 2.0f), f2 + f7, f13, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f));
            f13 += font2.height() + 2.5f;
        }
    }

    static String ago(long tracers) {
        if (tracers <= 0L) {
            return "";
        }
        long l2 = Math.max(0L, (System.currentTimeMillis() - tracers) / 1000L);
        if (l2 < 60L) {
            return ScriptsSectionPanel.t("gui.scripts.ago.now");
        }
        if (l2 < 3600L) {
            return ScriptsSectionPanel.t("gui.scripts.ago.min").replace("{n}", String.valueOf(l2 / 60L));
        }
        if (l2 < 86400L) {
            return ScriptsSectionPanel.t("gui.scripts.ago.hour").replace("{n}", String.valueOf(l2 / 3600L));
        }
        return ScriptsSectionPanel.t("gui.scripts.ago.day").replace("{n}", String.valueOf(l2 / 86400L));
    }

    @Override
    public boolean onHeaderButtonsClicked(double range, double d2, ll1111Il1l1l1lII111 ll1111Il1l1l1lII1112) {
        if (this.workspace == null) {
            return super.onHeaderButtonsClicked(range, d2, ll1111Il1l1l1lII1112);
        }
        if (this.headerBack != null && this.headerBack.contains(range, d2) || this.headerRoot != null && this.headerRoot.contains(range, d2)) {
            this.closeWorkspace();
            return true;
        }
        for (Map.Entry<String, MojangApi> entry : this.headerButtons.entrySet()) {
            if (!entry.getValue().contains(range, d2)) continue;
            Runnable runnable = this.headerActions.get(entry.getKey());
            if (runnable != null) {
                runnable.run();
            }
            return true;
        }
        return false;
    }

    private MojangApi asideViewportOrNull() {
        float f = NLMenuScreen.leftWidthPanel;
        MojangApi l11lIlIIll1III12 = this.mainViewport();
        if (l11lIlIIll1III12 == null) {
            return null;
        }
        return new MojangApi(l11lIlIIll1III12.WeatherRenderer() + l11lIlIIll1III12.width(), l11lIlIIll1III12.WeatherPresets() - 30.0f, 144.0f, NLMenuScreen.contentBottom - l11lIlIIll1III12.WeatherPresets() + 30.0f);
    }

    private void renderWorkspace(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, float f, float f2, float f3) {
        ZenithStyle zenithStyle = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
        if (zenithStyle == null) {
            return;
        }
        float f4 = this.workspaceAnimation.II1Il11l111II11IIl(1.0f);
        float f5 = f * f4;
        float f6 = (1.0f - f4) * 8.0f;
        float f7 = 380.0f + NLMenuScreen.extraWidth;
        float f8 = NLMenuScreen.contentBottom - f3 - (float)GuiStyle.PADDING.intValue() * 2.0f;
        float f9 = f3 + f6;
        if (this.infoPage) {
            this.codeBounds = new MojangApi(f2 + 8.0f, f9, f7 - 16.0f, f8);
            this.inspectorBounds = null;
            this.consoleBounds = null;
            this.inputBounds = null;
            this.info().render(ilIlll1llI1I11l11l111I1l1, n, n2, f2 + 8.0f, f9, f7 - 16.0f, f8, f5, zenithStyle);
            this.renderToast(ilIlll1llI1I11l11l111I1l1, f5, zenithStyle);
            return;
        }
        float f10 = f9 + f8 - 62.0f;
        this.codeBounds = new MojangApi(f2 + 8.0f, f9, f7 - 16.0f, f10 - f9 - 6.0f);
        this.code.render(ilIlll1llI1I11l11l111I1l1, this.codeBounds.WeatherRenderer(), this.codeBounds.WeatherPresets(), this.codeBounds.width(), this.codeBounds.height(), n, n2, f5, EDITOR_BG);
        this.inspectorBounds = null;
        this.consoleBounds = new MojangApi(f2 + 8.0f, f10, f7 - 16.0f, 62.0f);
        this.renderWorkspaceConsole(ilIlll1llI1I11l11l111I1l1, f5, zenithStyle);
        this.renderToast(ilIlll1llI1I11l11l111I1l1, f5, zenithStyle);
    }

    @Override
    public void tick() {
        if (this.configsTab()) {
            this.configs.tick();
            return;
        }
        super.tick();
    }

    private void renderInspector(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, float f, ZenithStyle zenithStyle) {
        int n3;
        MojangApi l11lIlIIll1III12;
        float f2;
        MojangApi l11lIlIIll1III13 = this.inspectorBounds;
        Font font = Fonts.NEW_MEDIUM.getFont(4.2f);
        Font font2 = Fonts.NEW_MEDIUM.getFont(5.0f);
        Font font3 = Fonts.NEW_REGULAR.getFont(4.4f);
        this.inspectorHits.clear();
        this.inspectorScroll += (this.inspectorScrollTarget - this.inspectorScroll) * 0.3f;
        MsdfRenderer.flushBatch();
        ilIlll1llI1I11l11l111I1l1.enableScissor(l11lIlIIll1III13.WeatherRenderer(), l11lIlIIll1III13.WeatherPresets(), l11lIlIIll1III13.WeatherRenderer() + l11lIlIIll1III13.width(), l11lIlIIll1III13.WeatherPresets() + l11lIlIIll1III13.height());
        float f3 = f2 = l11lIlIIll1III13.WeatherPresets() + 2.0f + this.inspectorScroll;
        if (!this.workspace.IlIl1lIIIlIlI1ll1II1l11l1l().isBlank()) {
            ilIlll1llI1I11l11l111I1l1.drawText(font, ScriptsSectionPanel.t("gui.scripts.ws.error"), l11lIlIIll1III13.WeatherRenderer() + 2.0f, f2, ERROR.I1lllIIlIlll(f));
            Iterator<String> iterator2 = ScriptsSectionPanel.wrapText(this.workspace.IlIl1lIIIlIlI1ll1II1l11l1l(), font3, l11lIlIIll1III13.width() - 12.0f, 6);
            float f4 = (float)iterator2.size() * (font3.height() + 2.0f) + 8.0f;
            l11lIlIIll1III12 = new MojangApi(l11lIlIIll1III13.WeatherRenderer(), f2 += font.height() + 4.0f, l11lIlIIll1III13.width(), f4);
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(l11lIlIIll1III12.WeatherRenderer(), l11lIlIIll1III12.WeatherPresets(), l11lIlIIll1III12.width(), l11lIlIIll1III12.height(), org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(4.0f), ERROR.I1lllIIlIlll(f * 0.12f));
            float f5 = f2 + 4.0f;
            Iterator iterator3 = iterator2.iterator();
            while (iterator3.hasNext()) {
                String string = (String)iterator3.next();
                ilIlll1llI1I11l11l111I1l1.drawText(font3, string, l11lIlIIll1III13.WeatherRenderer() + 6.0f, f5, ERROR.III1lII1lI1llIlllIl11lI1I1I1l1(0.3f).I1lllIIlIlll(f));
                f5 += font3.height() + 2.0f;
            }
            n3 = lIIl11l111lIIl1ll.II1Il11l111II11IIl(this.workspace, this.file);
            if (n3 > 0) {
                this.inspectorHits.add(new Object[]{l11lIlIIll1III12, () -> {
                    this.code.goToLine(n3);
                    this.code.setFocused(true);
                }});
            }
            f2 += f4 + 8.0f;
        }
        ilIlll1llI1I11l11l111I1l1.drawText(font, ScriptsSectionPanel.t("gui.scripts.ws.modules"), l11lIlIIll1III13.WeatherRenderer() + 2.0f, f2, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f));
        f2 += font.height() + 5.0f;
        if (this.workspace.lll11III11l1lIl1I11lII11Il().isEmpty()) {
            for (String string : ScriptsSectionPanel.wrapText(ScriptsSectionPanel.t("gui.scripts.ws.noModules"), font3, l11lIlIIll1III13.width() - 4.0f, 5)) {
                ilIlll1llI1I11l11l111I1l1.drawText(font3, string, l11lIlIIll1III13.WeatherRenderer() + 2.0f, f2, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f));
                f2 += font3.height() + 2.0f;
            }
            f2 += 6.0f;
        }
        for (ScriptModule scriptModule2 : this.workspace.lll11III11l1lIl1I11lII11Il().values()) {
            l11lIlIIll1III12 = new MojangApi(l11lIlIIll1III13.WeatherRenderer(), f2, l11lIlIIll1III13.width(), 16.0f);
            boolean bl = l11lIlIIll1III12.contains(n, n2);
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(l11lIlIIll1III12.WeatherRenderer(), l11lIlIIll1III12.WeatherPresets(), l11lIlIIll1III12.width(), l11lIlIIll1III12.height(), org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(4.0f), zenithStyle.getSurfaceDisableBackground().lI11lIl11Il11111llll().I1lllIIlIlll(f * (bl ? 0.9f : 0.55f)));
            n3 = this.expanded.getOrDefault(scriptModule2, true).booleanValue() ? 1 : 0;
            ilIlll1llI1I11l11l111I1l1.drawText(font2, font2.clip(scriptModule2.getName(), l11lIlIIll1III13.width() - 40.0f), l11lIlIIll1III13.WeatherRenderer() + 6.0f, f2 + (16.0f - font2.height()) / 2.0f, zenithStyle.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(f));
            float f6 = 13.0f;
            float f7 = 7.0f;
            float f8 = l11lIlIIll1III13.WeatherRenderer() + l11lIlIIll1III13.width() - f6 - 5.0f;
            float f9 = f2 + (16.0f - f7) / 2.0f;
            this.drawSwitch(ilIlll1llI1I11l11l111I1l1, "module:" + scriptModule2.getId(), f8, f9, f6, f7, scriptModule2.isEnabled(), f, zenithStyle);
            Object[] objectArray = new Object[2];
            objectArray[0] = new MojangApi(f8 - 4.0f, f2, f6 + 9.0f, 16.0f);
            objectArray[1] = scriptModule2::toggle;
            this.inspectorHits.add(objectArray);
            this.inspectorHits.add(new Object[]{l11lIlIIll1III12, () -> this.lambda$renderInspector$39(scriptModule2, n3 != 0)});
            f2 += 18.0f;
            if (!n3) continue;
            List list = this.moduleRows.computeIfAbsent(scriptModule2, scriptModule -> {
                ArrayList<InspectorRow> arrayList = new ArrayList<InspectorRow>();
                for (Setting lII1II1lll1I1lll1llIll11I11l2 : scriptModule.getSettings()) {
                    arrayList.add(new InspectorRow(lII1II1lll1I1lll1llIll11I11l2, 0));
                }
                return arrayList;
            });
            InspectorRow.alignTracks(list, l11lIlIIll1III13.width());
            for (InspectorRow inspectorRow : list) {
                if (!inspectorRow.isVisible()) continue;
                float f10 = inspectorRow.height();
                inspectorRow.render(ilIlll1llI1I11l11l111I1l1, n, n2, l11lIlIIll1III13.WeatherRenderer(), f2, l11lIlIIll1III13.width(), f);
                f2 += f10;
            }
            f2 += 4.0f;
        }
        MsdfRenderer.flushBatch();
        ilIlll1llI1I11l11l111I1l1.disableScissor();
        float f11 = f2 - f3;
        this.inspectorScrollTarget = MathHelper.clamp(this.inspectorScrollTarget, Math.min(0.0f, l11lIlIIll1III13.height() - f11 - 6.0f), 0.0f);
    }

    @Override
    protected float mainWidth() {
        return 236.0f;
    }

    private void renderHero(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, float f, float f2, float f3, float f4, ZenithStyle zenithStyle, lIIl11l111lIIl1ll lIIl11l111lIIl1ll2) {
        Font font = Fonts.NEW_SEMIBOLD.getFont(6.4f);
        Font font2 = Fonts.NEW_REGULAR.getFont(4.5f);
        Font font3 = Fonts.NEW_MEDIUM.getFont(5.0f);
        long tracers = lIIl11l111lIIl1ll2.IIlIIll11ll1l11Il1l1I().stream().filter(IllI1l1l1::isRunning).count();
        long l2 = lIIl11l111lIIl1ll2.IIlIIll11ll1l11Il1l1I().stream().filter(illI1l1l1 -> illI1l1l1.Ill111IlIll1l1l1l1l1l() == IllI1l1l1.l1I1IlllIlI.Illl111IlllIlllI1IIII1l11).count();
        ilIlll1llI1I11l11l111I1l1.drawText(font, ScriptsSectionPanel.t("gui.scripts.home.title"), f + 8.0f, f2 + 5.0f, zenithStyle.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
        String string = lIIl11l111lIIl1ll2.IIlIIll11ll1l11Il1l1I().isEmpty() ? ScriptsSectionPanel.t("gui.scripts.home.none") : ScriptsSectionPanel.t("gui.scripts.home.running").replace("{r}", String.valueOf(tracers)).replace("{n}", String.valueOf(lIIl11l111lIIl1ll2.IIlIIll11ll1l11Il1l1I().size())) + (String)(l2 > 0L ? "  \u00b7  " + ScriptsSectionPanel.t("gui.scripts.home.failed").replace("{n}", String.valueOf(l2)) : "");
        ilIlll1llI1I11l11l111I1l1.drawText(font2, string, f + 8.0f, f2 + 7.0f + font.height(), (l2 > 0L ? WARN : zenithStyle.getTextTertiary().lI11lIl11Il11111llll()).I1lllIIlIlll(f4));
        Object object = this.creatorOpen ? ScriptsSectionPanel.t("gui.scripts.home.cancel") : "+  " + ScriptsSectionPanel.t("gui.scripts.home.new");
        float f5 = font3.width((String)object) + 16.0f;
        MojangApi l11lIlIIll1III12 = new MojangApi(f + f3 - 8.0f - f5, f2 + 6.0f, f5, 15.0f);
        boolean bl = l11lIlIIll1III12.contains(n, n2);
        float f6 = this.hot("hero:new", bl);
        Color i1111IIl1ll1l111lIIl111lIl = zenithStyle.getPrimaryColor().lI11lIl11Il11111llll();
        org.zenith.utility.render.display.base.II1Il11l111II11IIl iI1Il11l111II11IIl = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent((float)GuiStyle.ROUND.intValue() * 0.7f);
        Color i1111IIl1ll1l111lIIl111lIl2 = ScriptsSectionPanel.cardFill(zenithStyle, f6).IllI1l1l1(i1111IIl1ll1l111lIIl111lIl.CosmeticsCatalog(0.14f), (this.creatorOpen ? 0.25f : 0.6f) + f6 * 0.35f);
        boolean bl2 = this.pressFx.begin(ilIlll1llI1I11l11l111I1l1, "hero:new", l11lIlIIll1III12);
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(l11lIlIIll1III12.WeatherRenderer(), l11lIlIIll1III12.WeatherPresets(), l11lIlIIll1III12.width(), l11lIlIIll1III12.height(), iI1Il11l111II11IIl, i1111IIl1ll1l111lIIl111lIl2.I1lllIIlIlll(f4));
        this.pressFx.ink(ilIlll1llI1I11l11l111I1l1, "hero:new", l11lIlIIll1III12, iI1Il11l111II11IIl.I1I1IIIlllI(), Color.Sa.CosmeticsCatalog(0.18f), f4);
        ilIlll1llI1I11l11l111I1l1.drawRoundedBorder(l11lIlIIll1III12.WeatherRenderer(), l11lIlIIll1III12.WeatherPresets(), l11lIlIIll1III12.width(), l11lIlIIll1III12.height(), 0.15f, iI1Il11l111II11IIl, i1111IIl1ll1l111lIIl111lIl.CosmeticsCatalog(0.25f + f6 * 0.3f).I1lllIIlIlll(f4));
        ilIlll1llI1I11l11l111I1l1.drawText(font3, (String)object, l11lIlIIll1III12.WeatherRenderer() + 8.0f, l11lIlIIll1III12.WeatherPresets() + (15.0f - font3.height()) / 2.0f, (this.creatorOpen ? zenithStyle.getTextSecondary().lI11lIl11Il11111llll() : i1111IIl1ll1l111lIIl111lIl).I1lllIIlIlll(f4 * (0.85f + f6 * 0.15f)));
        this.pressFx.end(ilIlll1llI1I11l11l111I1l1, bl2);
        this.homeHits.add(new Object[]{l11lIlIIll1III12, "new"});
    }

    SectionPanel.AsideRenderer entering(int n, SectionPanel.AsideRenderer asideRenderer) {
        return (ilIlll1llI1I11l11l111I1l1, n2, n3, f, f2, f3, f4, zenithStyle) -> {
            float f5 = this.enter(n);
            if (f5 <= 0.001f) {
                return;
            }
            asideRenderer.render(ilIlll1llI1I11l11l111I1l1, n2, n3, f + (1.0f - f5) * 4.0f, f2 + (1.0f - f5) * 7.0f, f3, f4 * f5, zenithStyle);
        };
    }

    private boolean storeTab() {
        if (__avt == 23070) {
            return this.getActiveTab() == 0 || this.getActiveTab() == 2;
        }
        throw new IllegalStateException();
    }

    float hot(String string2, boolean bl) {
        return this.hoverAnimations.computeIfAbsent(string2, string -> new Animation(160L, 0.0f, Ill111IlI11l.ll1I1II1Il)).II1Il11l111II11IIl(bl ? 1.0f : 0.0f);
    }

    @Override
    protected float mainHeaderHeight() {
        if (this.workspace != null) {
            return 0.0f;
        }
        if (this.storeTab()) {
            return this.market.headerHeight();
        }
        if (this.getActiveTab() == 3) {
            return this.ai.headerHeight();
        }
        return 0.0f;
    }

    void openWorkspaceFile(IllI1l1l1 illI1l1l1, String string) {
        this.openWorkspace(illI1l1l1);
        lIIl11l111lIIl1ll lIIl11l111lIIl1ll2 = ScriptsSectionPanel.host();
        if (lIIl11l111lIIl1ll2 == null) {
            return;
        }
        try {
            Path path;
            Path path2 = path = illI1l1l1.l1I1l1lIlIl1l1IlI1l11l() == null ? illI1l1l1.I1lllI11lI1I11Il1Il11I11() : lIIl11l111lIIl1ll2.MojangApi(illI1l1l1, string);
            if (Files.isRegularFile(path, new LinkOption[0])) {
                this.openFile(path);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    void replayAside() {
        this.asideEnteredAt = System.currentTimeMillis();
    }

    private void runInput() {
        lIIl11l111lIIl1ll lIIl11l111lIIl1ll2 = ScriptsSectionPanel.host();
        String string = this.input.toString().trim();
        if (lIIl11l111lIIl1ll2 == null || string.isEmpty()) {
            return;
        }
        this.history.add(string);
        this.historyIndex = -1;
        this.input.setLength(0);
        this.evalLines.add("> " + string);
        IllI1l1l1 illI1l1l1 = this.workspace != null && this.workspace.isRunning() ? this.workspace : null;
        try {
            this.evalLines.add("  " + String.valueOf(lIIl11l111lIIl1ll2.I1lIIII1III1lIlIl1l(illI1l1l1, string)));
        }
        catch (Throwable throwable) {
            this.evalLines.add("! " + lIIl11l111lIIl1ll.Ill111IlI11l(throwable));
        }
        while (this.evalLines.size() > 200) {
            this.evalLines.remove(0);
        }
        this.consoleScroll = 0.0f;
        if (this.workspace == null) {
            this.invalidate();
            this.scrollToEnd();
        }
    }

    private boolean handleClick(double range, double d2, ll1111Il1l1l1lII111 ll1111Il1l1l1lII1112) {
        this.lastClickX = range;
        this.lastClickY = d2;
        if (this.configsTab()) {
            return this.configs.onMouseClicked(range, d2, ll1111Il1l1l1lII1112);
        }
        if (this.workspace == null) {
            MojangApi l11lIlIIll1III12;
            if (this.storeTab()) {
                l11lIlIIll1III12 = this.mainHeaderBounds();
                if (l11lIlIIll1III12 != null && l11lIlIIll1III12.contains(range, d2) && this.market.clickHeader()) {
                    return true;
                }
                if (this.market.clickRedeem(range, d2)) {
                    return true;
                }
            }
            if (this.getActiveTab() == 3) {
                l11lIlIIll1III12 = this.mainHeaderBounds();
                if (l11lIlIIll1III12 != null && l11lIlIIll1III12.contains(range, d2) && this.ai.clickHeader(range, d2)) {
                    return true;
                }
                this.ai.mouse(range, d2);
                this.ai.blurAll(range, d2);
            }
            if (this.storeTab() && this.settingsScript != null && (l11lIlIIll1III12 = this.asideViewportOrNull()) != null && l11lIlIIll1III12.contains(range, d2)) {
                this.info().mouseClicked(range, d2);
                return true;
            }
            if (this.storeTab() && ll1111Il1l1l1lII1112 == ll1111Il1l1l1lII111.wa && ((l11lIlIIll1III12 = this.mainViewport()) == null || l11lIlIIll1III12.contains(range, d2))) {
                for (Object[] objectArray : new ArrayList<Object[]>(this.homeHits)) {
                    if (!"open".equals(objectArray[1]) || !((MojangApi)objectArray[0]).contains(range, d2)) continue;
                    this.openSettings((IllI1l1l1)objectArray[2]);
                    return true;
                }
            }
            if (this.storeTab() && ll1111Il1l1l1lII1112 == ll1111Il1l1l1lII111.vZ && ((l11lIlIIll1III12 = this.mainViewport()) == null || l11lIlIIll1III12.contains(range, d2))) {
                for (Object[] objectArray : new ArrayList<Object[]>(this.homeHits)) {
                    if (!((MojangApi)objectArray[0]).contains(range, d2) || !this.handleHome(objectArray)) continue;
                    return true;
                }
            }
            l11lIlIIll1III12 = this.footerBounds();
            if (this.inputFocused && (l11lIlIIll1III12 == null || !l11lIlIIll1III12.contains(range, d2))) {
                this.inputFocused = false;
            }
            return super.onMouseClicked(range, d2, ll1111Il1l1l1lII1112);
        }
        if (this.leftBounds != null && this.leftBounds.contains(range, d2)) {
            if (this.backRect != null && this.backRect.contains(range, d2)) {
                this.closeWorkspace();
                return true;
            }
            if (this.infoRect != null && this.infoRect.contains(range, d2)) {
                if (!this.infoPage) {
                    this.showInfo();
                }
                return true;
            }
            if (this.newFileRect != null && this.newFileRect.contains(range, d2)) {
                this.newFile();
                return true;
            }
            for (Object[] objectArray : this.fileRects) {
                if (!((MojangApi)objectArray[0]).contains(range, d2)) continue;
                Path path = (Path)objectArray[1];
                if (this.infoPage) {
                    this.showCode();
                    if (path.equals(this.file)) {
                        return true;
                    }
                }
                if (!path.equals(this.file)) {
                    if (this.code.isDirty()) {
                        this.save();
                    }
                    this.openFile(path);
                }
                return true;
            }
            return true;
        }
        if (this.infoPage) {
            this.info().mouseClicked(range, d2);
            return true;
        }
        if (this.inputBounds != null && this.inputBounds.contains(range, d2)) {
            this.inputFocused = true;
            this.code.setFocused(false);
            return true;
        }
        this.inputFocused = false;
        if (this.inspectorBounds != null && this.inspectorBounds.contains(range, d2)) {
            this.code.setFocused(false);
            for (List<InspectorRow> list : this.moduleRows.values()) {
                for (InspectorRow inspectorRow : list) {
                    if (!inspectorRow.isVisible() || !inspectorRow.onMouseClicked(range, d2, ll1111Il1l1l1lII1112)) continue;
                    this.activeRow = inspectorRow;
                    return true;
                }
            }
            for (Object[] objectArray : this.inspectorHits) {
                if (!((MojangApi)objectArray[0]).contains(range, d2)) continue;
                ((Runnable)objectArray[1]).run();
                return true;
            }
            return true;
        }
        if (this.codeBounds != null && this.codeBounds.contains(range, d2)) {
            return this.code.mouseClicked(range, d2, ll1111Il1l1l1lII1112 == ll1111Il1l1l1lII111.vZ ? 0 : 1);
        }
        this.code.setFocused(false);
        return this.consoleBounds != null && this.consoleBounds.contains(range, d2);
    }

    public final boolean getButtonWidth(double range, double d2, ll1111Il1l1l1lII111 ll1111Il1l1l1lII1112) {
        return false;
    }

    static Color cardFill(ZenithStyle zenithStyle, float f) {
        return zenithStyle.getFieldSurfaceBackground().lI11lIl11Il11111llll().IllI1l1l1(zenithStyle.getDisableActiveBg().lI11lIl11Il11111llll(), 0.35f + f * 0.55f);
    }

    void replayEntrance() {
        this.asideEnteredAt = this.enteredAt = System.currentTimeMillis();
    }

    @Override
    public void renderHeaderButtons(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, float f, float f2, float f3, float f4, float f5) {
        if (this.workspace == null) {
            super.renderHeaderButtons(ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3, f4, f5);
        }
    }

    private RowInfo rowInfo(lIIl11l111lIIl1ll lIIl11l111lIIl1ll2, IllI1l1l1 illI1l1l1) {
        int n;
        long tracers = 0L;
        try {
            tracers = Files.getLastModifiedTime(illI1l1l1.I1lllI11lI1I11Il1Il11I11(), new LinkOption[0]).toMillis();
        }
        catch (Exception exception) {
            // empty catch block
        }
        long l2 = System.currentTimeMillis();
        FileCount fileCount = this.fileCounts.get(illI1l1l1.getId());
        if (fileCount != null && fileCount.modified() == tracers && l2 - fileCount.countedAt() < 2000L) {
            n = fileCount.files();
        } else {
            n = lIIl11l111lIIl1ll2.I1l11IIlIIIll1l1lI1II(illI1l1l1).size();
            this.fileCounts.put(illI1l1l1.getId(), new FileCount(tracers, n, l2));
        }
        return new RowInfo(illI1l1l1, n, tracers);
    }

    static void charTyped(int n) {
    }

    @Override
    protected void renderMainHeader(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, float f, float f2, float f3, float f4, ZenithStyle zenithStyle) {
        if (this.storeTab()) {
            this.market.renderHeader(ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3, f4, zenithStyle);
        } else if (this.getActiveTab() == 3) {
            this.ai.renderHeader(ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3, f4, zenithStyle);
        }
    }

    private void openFile(Path path) {
        lIIl11l111lIIl1ll lIIl11l111lIIl1ll2 = ScriptsSectionPanel.host();
        if (lIIl11l111lIIl1ll2 == null || this.workspace == null) {
            return;
        }
        try {
            this.code.setText(Files.isRegularFile(path, new LinkOption[0]) ? lIIl11l111lIIl1ll2.CloudPresence(path) : "");
            this.file = path;
            this.code.setErrorLine(lIIl11l111lIIl1ll.II1Il11l111II11IIl(this.workspace, this.file));
            this.code.setFocused(true);
            this.inputFocused = false;
        }
        catch (Exception exception) {
            this.toast(ScriptsSectionPanel.t("gui.scripts.toast.openFailed") + " " + exception.getMessage(), true);
        }
    }

    @Override
    protected void build() {
        if (this.enteredTab != this.getActiveTab()) {
            this.enteredTab = this.getActiveTab();
            this.replayEntrance();
        }
        this.tabs("gui.scripts.tab.scripts", "gui.scripts.tab.configs", "gui.scripts.tab.market", "gui.scripts.tab.ai");
        this.tabIcons(MenuGlyph.CODE, MenuGlyph.CONFIGS, MenuGlyph.STORAGE, MenuGlyph.CHAT);
        if (this.getActiveTab() == 1) {
            return;
        }
        lIIl11l111lIIl1ll lIIl11l111lIIl1ll2 = ScriptsSectionPanel.host();
        if (lIIl11l111lIIl1ll2 == null) {
            this.caption("gui.scripts.unavailable");
            return;
        }
        switch (this.getActiveTab()) {
            case 3: {
                this.ai.build(lIIl11l111lIIl1ll2);
                break;
            }
            default: {
                this.market.syncMode(this.getActiveTab() == 2);
                this.market.build(lIIl11l111lIIl1ll2);
            }
        }
    }

    @Override
    protected String sectionDescription() {
        return "gui.scripts.description";
    }

    @Override
    public boolean onMouseReleased(double range, double d2, ll1111Il1l1l1lII111 ll1111Il1l1l1lII1112) {
        if (this.configsTab()) {
            return this.configs.onMouseReleased(range, d2, ll1111Il1l1l1lII1112);
        }
        if (this.workspace == null) {
            return super.onMouseReleased(range, d2, ll1111Il1l1l1lII1112);
        }
        this.code.mouseReleased();
        for (List<InspectorRow> list : this.moduleRows.values()) {
            for (InspectorRow inspectorRow : list) {
                inspectorRow.onMouseReleased(range, d2, ll1111Il1l1l1lII1112);
            }
        }
        return true;
    }

    @Override
    public float getButtonWidth() {
        return this.workspace != null ? 0.0f : super.getButtonWidth();
    }

    private void renderInput(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, MojangApi l11lIlIIll1III12, float f, ZenithStyle zenithStyle, String string) {
        Object object;
        Font font = Fonts.NEW_MEDIUM.getFont(4.8f);
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(l11lIlIIll1III12.WeatherRenderer(), l11lIlIIll1III12.WeatherPresets(), l11lIlIIll1III12.width(), l11lIlIIll1III12.height(), org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(3.0f), zenithStyle.getSurfaceDisableBackground().lI11lIl11Il11111llll().I1lllIIlIlll(f * (this.inputFocused ? 1.0f : 0.55f)));
        boolean bl = this.input.isEmpty();
        if (bl && !this.inputFocused) {
            object = font.clip(string, l11lIlIIll1III12.width() - 12.0f);
        } else {
            String string2;
            String string3 = this.input.toString();
            String string4 = string2 = this.inputFocused && System.currentTimeMillis() / 530L % 2L == 0L ? "\u258f" : "";
            while (font.width("\u203a  " + string3 + string2) > l11lIlIIll1III12.width() - 12.0f && string3.length() > 1) {
                string3 = string3.substring(1);
            }
            object = "\u203a  " + string3 + string2;
        }
        ilIlll1llI1I11l11l111I1l1.drawText(font, (String)object, l11lIlIIll1III12.WeatherRenderer() + 6.0f, l11lIlIIll1III12.WeatherPresets() + (l11lIlIIll1III12.height() - font.height()) / 2.0f, (bl && !this.inputFocused ? zenithStyle.getTextTertiary() : zenithStyle.getTextEnable()).lI11lIl11Il11111llll().I1lllIIlIlll(f));
    }

    @Override
    protected boolean onFooterClicked(double range, double d2, ll1111Il1l1l1lII111 ll1111Il1l1l1lII1112) {
        return this.getActiveTab() == 3 && this.ai.clickFooter(range, d2);
    }

    private static int __aetherealVaultGate() {
        return 23070;
    }

    SectionPanel.AsideRenderer asideEntering(int n, SectionPanel.AsideRenderer asideRenderer) {
        return (ilIlll1llI1I11l11l111I1l1, n2, n3, f, f2, f3, f4, zenithStyle) -> {
            float f5 = this.asideEnter(n);
            if (f5 <= 0.001f) {
                return;
            }
            asideRenderer.render(ilIlll1llI1I11l11l111I1l1, n2, n3, f + (1.0f - f5) * 4.0f, f2 + (1.0f - f5) * 7.0f, f3, f4 * f5, zenithStyle);
        };
    }

    private void openSettings(IllI1l1l1 illI1l1l1) {
        if (this.settingsScript != null && this.info != null && this.info.isDirty()) {
            this.info.apply();
        }
        this.settingsScript = illI1l1l1;
        this.info().setOnClose(this::closeSettings);
        this.info().open(illI1l1l1);
        this.invalidate();
    }

    public void openMarket(int n) {
        if (this.workspace != null) {
            this.closeWorkspace();
        }
        this.selectTab(2);
        this.market.openCategory(n);
        this.invalidate();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void render(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, float f, float f2, float f3) {
        int n3;
        if (this.workspace != null) {
            lIIl11l111lIIl1ll lIIl11l111lIIl1ll2 = ScriptsSectionPanel.host();
            if (lIIl11l111lIIl1ll2 == null || lIIl11l111lIIl1ll2.I1lIIl1Il1lIll1lIl1l11lIlI(this.workspace.getId()) == null) {
                this.workspace = null;
                this.invalidate();
            } else {
                this.renderWorkspace(ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3);
                return;
            }
        }
        this.homeHits.clear();
        long tracers = System.currentTimeMillis();
        if (tracers - this.lastCheck > 250L) {
            this.lastCheck = tracers;
            long l2 = this.signature();
            if (l2 != this.lastSignature) {
                this.lastSignature = l2;
                this.invalidate();
            }
        }
        if (this.getActiveTab() == 3 && this.ai.pollChanged()) {
            this.invalidate();
        }
        if (this.shownTab != (n3 = this.getActiveTab())) {
            if (this.shownTab >= 0 && (this.shownTab == 1 || n3 == 1)) {
                this.tabDirection = n3 > this.shownTab ? 1.0f : -1.0f;
                this.tabSwitch.reset(0.0f);
                this.tabSwitch.IllI1l1l1(1.0f);
            }
            this.shownTab = n3;
        }
        float f4 = this.tabSwitch.II1Il11l111II11IIl(1.0f);
        float f5 = 14.0f * this.tabDirection * (1.0f - f4);
        ilIlll1llI1I11l11l111I1l1.getMatrices().pushMatrix();
        ilIlll1llI1I11l11l111I1l1.getMatrices().translate(f5, 0.0f);
        try {
            if (this.configsTab()) {
                this.configs.render(ilIlll1llI1I11l11l111I1l1, n, n2, f * f4, f2, f3);
            } else {
                super.render(ilIlll1llI1I11l11l111I1l1, n, n2, f * f4, f2, f3);
            }
        }
        finally {
            ilIlll1llI1I11l11l111I1l1.getMatrices().popMatrix();
        }
    }

    @Override
    public boolean onMouseDragged(double range, double d2, int n, double d3, double d4) {
        if (this.configsTab()) {
            return this.configs.onMouseDragged(range, d2, n, d3, d4);
        }
        if (this.workspace == null) {
            return super.onMouseDragged(range, d2, n, d3, d4);
        }
        for (List<InspectorRow> list : this.moduleRows.values()) {
            for (InspectorRow inspectorRow : list) {
                if (!inspectorRow.onMouseDragged(range, d2)) continue;
                return true;
            }
        }
        return true;
    }

    private static Color glowCorner(Color i1111IIl1ll1l111lIIl111lIl, float f, float f2, float f3) {
        float f4 = MathHelper.clamp((f / 1.4142135f + 1.0f) * 0.5f, 0.0f, 1.0f);
        return i1111IIl1ll1l111lIIl111lIl.CosmeticsCatalog(f2 * f4 * f4 * f3);
    }

    float enter(int n) {
        float f = (float)(System.currentTimeMillis() - this.enteredAt - (long)Math.min(n, 14) * 38L) / 340.0f;
        if (f <= 0.0f) {
            return 0.0f;
        }
        if (f >= 1.0f) {
            return 1.0f;
        }
        float f2 = 1.0f - f;
        return 1.0f - f2 * f2 * f2;
    }

    private boolean configsTab() {
        if (__avt == 23070) {
            return this.workspace == null && this.getActiveTab() == 1;
        }
        throw new IllegalStateException();
    }

    private void renderToast(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, float f, ZenithStyle zenithStyle) {
        float f2;
        if (this.toast.isEmpty()) {
            return;
        }
        long tracers = System.currentTimeMillis() - this.toastAt;
        float f3 = tracers < 200L ? (float)tracers / 200.0f : (f2 = tracers > 3600L ? Math.max(0.0f, 1.0f - (float)(tracers - 3600L) / 400.0f) : 1.0f);
        if (f2 <= 0.01f) {
            this.toast = "";
            return;
        }
        Font font = Fonts.NEW_MEDIUM.getFont(4.8f);
        String string = font.clip(this.toast, this.codeBounds.width() - 40.0f);
        float f4 = font.width(string) + 22.0f;
        float f5 = this.codeBounds.WeatherRenderer() + (this.codeBounds.width() - f4) / 2.0f;
        float f6 = this.codeBounds.WeatherPresets() + this.codeBounds.height() - 22.0f + (1.0f - f2) * 6.0f;
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f5, f6, f4, 15.0f, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(7.5f), new Color(18, 20, 28, 240).I1lllIIlIlll(f * f2));
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f5 + 7.0f, f6 + 6.0f, 3.0f, 3.0f, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.5f), (this.toastError ? ERROR : OK).I1lllIIlIlll(f * f2));
        ilIlll1llI1I11l11l111I1l1.drawText(font, string, f5 + 14.0f, f6 + (15.0f - font.height()) / 2.0f, (this.toastError ? ERROR.III1lII1lI1llIlllIl11lI1I1I1l1(0.3f) : zenithStyle.getTextEnable().lI11lIl11Il11111llll()).I1lllIIlIlll(f * f2));
    }

    private void newFile() {
        lIIl11l111lIIl1ll lIIl11l111lIIl1ll2 = ScriptsSectionPanel.host();
        if (lIIl11l111lIIl1ll2 == null || this.workspace == null) {
            return;
        }
        if (this.workspace.l1I1l1lIlIl1l1IlI1l11l() == null) {
            this.toast(ScriptsSectionPanel.t("gui.scripts.toast.singleFile"), true);
            return;
        }
        try {
            for (int i = 1; i < 100; ++i) {
                Path path = lIIl11l111lIIl1ll2.MojangApi(this.workspace, "util" + String.valueOf(i == 1 ? "" : Integer.valueOf(i)) + ".deathMinutes");
                if (Files.exists(path, new LinkOption[0])) continue;
                lIIl11l111lIIl1ll2.II1Il11l111II11IIl(this.workspace, path, "// include(\"" + String.valueOf(path.getFileName()) + "\")\n");
                this.files = lIIl11l111lIIl1ll2.I1l11IIlIIIll1l1lI1II(this.workspace);
                if (this.code.isDirty()) {
                    this.save();
                }
                this.openFile(path);
                return;
            }
        }
        catch (Exception exception) {
            this.toast(exception.getMessage(), true);
        }
    }

    @Override
    protected void renderFooter(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, float f, float f2, float f3, float f4, ZenithStyle zenithStyle) {
        if (this.getActiveTab() == 3) {
            this.ai.renderFooter(ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3, f4, zenithStyle);
        }
    }

    void openWorkspace(IllI1l1l1 illI1l1l1) {
        lIIl11l111lIIl1ll lIIl11l111lIIl1ll2 = ScriptsSectionPanel.host();
        if (lIIl11l111lIIl1ll2 == null) {
            return;
        }
        lIlI1I111IIlI11I1I1l.IllI1l1l1 illI1l1l12 = lIlI1I111IIlI11I1I1l.lIl11I1111lIll1lIll(illI1l1l1);
        if (illI1l1l12 != null && !illI1l1l12.mine() && StoreManager.l1I1IlllIlI(illI1l1l12.llIllll1I1I11IIII1II11Il()).lI111l1l1I1l1()) {
            this.toast(ScriptsSectionPanel.t("gui.market.sealed.locked"), true);
            return;
        }
        if (this.code == null) {
            this.code = new CodeArea(lIIl11l111lIIl1ll2::lIlIlIII1I11l11II11ll1);
        }
        this.workspace = illI1l1l1;
        this.files = lIIl11l111lIIl1ll2.I1l11IIlIIIll1l1lI1II(illI1l1l1);
        this.moduleRows.clear();
        this.expanded.clear();
        this.filePlateReady = false;
        this.inspectorScrollTarget = 0.0f;
        this.inspectorScroll = 0.0f;
        this.consoleScroll = 0.0f;
        this.openFile(illI1l1l1.I1lllI11lI1I11Il1Il11I11());
        this.infoPage = false;
        this.workspaceAnimation.reset(0.0f);
        this.workspaceAnimation.IllI1l1l1(1.0f);
        II1Il11l111II11IIl.l1I1IlllIlI().Animation().ll1IIl1l1IlIIIl();
    }

    boolean creatorOpen() {
        return this.creatorOpen;
    }

    private void runScriptAction(Runnable runnable) {
        lIIl11l111lIIl1ll lIIl11l111lIIl1ll2 = ScriptsSectionPanel.host();
        if (lIIl11l111lIIl1ll2 == null || this.workspace == null) {
            return;
        }
        runnable.run();
        this.moduleRows.clear();
        this.code.setErrorLine(lIIl11l111lIIl1ll.II1Il11l111II11IIl(this.workspace, this.file));
    }

    @Override
    public void renderHeader(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, float f, float f2, float f3, float f4) {
        Object object;
        if (this.workspace == null) {
            super.renderHeader(ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3, f4);
            return;
        }
        ZenithStyle zenithStyle = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
        if (zenithStyle == null) {
            return;
        }
        float f5 = f * this.workspaceAnimation.I1IlII1l1l1lll();
        Font font = Fonts.NEW_MEDIUM.getFont(5.5f);
        Font font2 = Fonts.NEW_MEDIUM.getFont(4.8f);
        float f6 = f3 + 11.5f;
        float f7 = f2 + 8.0f;
        Color i1111IIl1ll1l111lIIl111lIl = zenithStyle.getTextTertiary().lI11lIl11Il11111llll();
        this.headerBack = new MojangApi(f7 - 2.0f, f6 - 7.0f, 14.0f, 14.0f);
        boolean bl = this.headerBack.contains(n, n2);
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(this.headerBack.WeatherRenderer(), this.headerBack.WeatherPresets(), this.headerBack.width(), this.headerBack.height(), org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(4.0f), zenithStyle.getSurfaceDisableBackground().lI11lIl11Il11111llll().I1lllIIlIlll(f5 * (bl ? 1.0f : 0.55f)));
        ilIlll1llI1I11l11l111I1l1.drawText(font, "\u2039", this.headerBack.WeatherRenderer() + (14.0f - font.width("\u2039")) / 2.0f, f6 - font.height() / 2.0f - 0.5f, (bl ? zenithStyle.getTextEnable() : zenithStyle.getTextSecondary()).lI11lIl11Il11111llll().I1lllIIlIlll(f5));
        this.headerRoot = new MojangApi((f7 += 17.0f) - 2.0f, f6 - 7.0f, font.width("Scripts") + 4.0f, 14.0f);
        f7 = ScriptsSectionPanel.crumb(ilIlll1llI1I11l11l111I1l1, font, "Scripts", f7, f6, this.headerRoot.contains(n, n2) ? zenithStyle.getTextEnable().lI11lIl11Il11111llll() : i1111IIl1ll1l111lIIl111lIl, f5);
        f7 = ScriptsSectionPanel.crumb(ilIlll1llI1I11l11l111I1l1, font, "/", f7, f6, i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll(0.6f), f5);
        f7 = ScriptsSectionPanel.crumb(ilIlll1llI1I11l11l111I1l1, font, this.workspace.PreRenderTickEvent(), f7, f6, zenithStyle.getTextEnable().lI11lIl11Il11111llll(), f5);
        if (this.infoPage) {
            f7 = ScriptsSectionPanel.crumb(ilIlll1llI1I11l11l111I1l1, font, "/", f7, f6, i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll(0.6f), f5);
            ScriptsSectionPanel.crumb(ilIlll1llI1I11l11l111I1l1, font, ScriptsSectionPanel.t("gui.scripts.ws.about") + (this.info != null && this.info.isDirty() ? "  \u2022" : ""), f7, f6, this.info != null && this.info.isDirty() ? WARN : zenithStyle.getTextSecondary().lI11lIl11Il11111llll(), f5);
        } else if (this.file != null) {
            Path path = this.workspace.l1I1l1lIlIl1l1IlI1l11l() == null ? this.file.getParent() : this.workspace.l1I1l1lIlIl1l1IlI1l11l();
            f7 = ScriptsSectionPanel.crumb(ilIlll1llI1I11l11l111I1l1, font, "/", f7, f6, i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll(0.6f), f5);
            object = path.relativize(this.file).toString().replace('\\', '/') + (this.code.isDirty() ? "  \u2022" : "");
            ScriptsSectionPanel.crumb(ilIlll1llI1I11l11l111I1l1, font, (String)object, f7, f6, this.code.isDirty() ? WARN : zenithStyle.getTextSecondary().lI11lIl11Il11111llll(), f5);
        }
        this.headerActions.clear();
        this.headerActions.put("gui.scripts.ws.ai", () -> {
            IllI1l1l1 illI1l1l1 = this.workspace;
            this.closeWorkspace();
            llI1lI1I11lllIIllll.lIl1IIl11I1Il1llIII1().Illll1l1l1Il(illI1l1l1);
            this.selectTab(3);
            this.invalidate();
        });
        this.headerActions.put("gui.scripts.ws.reload", () -> this.runScriptAction(() -> {
            if (this.code.isDirty()) {
                this.save();
            } else {
                ScriptsSectionPanel.host().l1I1IlllIlI(this.workspace);
            }
            this.toast(this.workspace.IlIl1lIIIlIlI1ll1II1l11l1l().isBlank() ? ScriptsSectionPanel.t("gui.scripts.toast.reloaded") : this.workspace.IlIl1lIIIlIlI1ll1II1l11l1l(), !this.workspace.IlIl1lIIIlIlI1ll1II1l11l1l().isBlank());
        }));
        this.headerActions.put(this.workspace.isRunning() ? "gui.scripts.ws.stop" : "gui.scripts.ws.run", () -> this.runScriptAction(() -> {
            if (this.code.isDirty()) {
                this.save();
            }
            ScriptsSectionPanel.host().II1Il11l111II11IIl(this.workspace, !this.workspace.isRunning());
            this.toast(this.workspace.isRunning() ? ScriptsSectionPanel.t("gui.scripts.toast.started") : (this.workspace.IlIl1lIIIlIlI1ll1II1l11l1l().isBlank() ? ScriptsSectionPanel.t("gui.scripts.toast.stopped") : this.workspace.IlIl1lIIIlIlI1ll1II1l11l1l()), !this.workspace.IlIl1lIIIlIlI1ll1II1l11l1l().isBlank());
        }));
        if (this.infoPage) {
            this.headerActions.put(this.info != null && this.info.isDirty() ? "gui.scripts.ws.save" : "gui.scripts.ws.saved", () -> this.info().apply());
        } else {
            this.headerActions.put(this.code.isDirty() ? "gui.scripts.ws.save" : "gui.scripts.ws.saved", this::save);
        }
        this.headerButtons.clear();
        float f8 = f2 + f4;
        object = new ArrayList<Map.Entry<String, Runnable>>(this.headerActions.entrySet());
        for (int i = object.size() - 1; i >= 0; --i) {
            String string = (String)((Map.Entry)object.get(i)).getKey();
            String string2 = ScriptsSectionPanel.t(string);
            float f9 = font2.width(string2) + 14.0f;
            MojangApi l11lIlIIll1III12 = new MojangApi(f8 -= f9, f6 - 6.5f, f9, 13.0f);
            boolean bl2 = l11lIlIIll1III12.contains(n, n2);
            boolean bl3 = string.equals("gui.scripts.ws.save");
            Color i1111IIl1ll1l111lIIl111lIl2 = bl3 ? zenithStyle.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(bl2 ? 1.0f : 0.85f) : zenithStyle.getSurfaceDisableBackground().lI11lIl11Il11111llll().I1lllIIlIlll(bl2 ? 1.0f : 0.6f);
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(l11lIlIIll1III12.WeatherRenderer(), l11lIlIIll1III12.WeatherPresets(), l11lIlIIll1III12.width(), l11lIlIIll1III12.height(), org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(4.0f), i1111IIl1ll1l111lIIl111lIl2.I1lllIIlIlll(f5));
            ilIlll1llI1I11l11l111I1l1.drawText(font2, string2, l11lIlIIll1III12.WeatherRenderer() + 7.0f, f6 - font2.height() / 2.0f, (bl3 ? Color.Sa : zenithStyle.getTextEnable().lI11lIl11Il11111llll()).I1lllIIlIlll(f5));
            this.headerButtons.put(string, l11lIlIIll1III12);
            f8 -= 4.0f;
        }
    }

    void buildLocal(lIIl11l111lIIl1ll lIIl11l111lIIl1ll2) {
        int n4 = 1;
        ArrayList<IllI1l1l1> arrayList = new ArrayList<IllI1l1l1>(lIIl11l111lIIl1ll2.IIlIIll11ll1l11Il1l1I());
        String string = this.searchQuery().toLowerCase(Locale.ROOT).strip();
        if (!string.isEmpty()) {
            arrayList.removeIf(illI1l1l1 -> !illI1l1l1.PreRenderTickEvent().toLowerCase(Locale.ROOT).contains(string) && !illI1l1l1.getDescription().toLowerCase(Locale.ROOT).contains(string) && !illI1l1l1.lIll1l1II1I1Il11111lII().toLowerCase(Locale.ROOT).contains(string));
        }
        if (this.creatorOpen) {
            int n5 = 0;
            while (n5 < TEMPLATES.length) {
                int n6 = n5++;
                this.custom(19.0f, (ilIlll1llI1I11l11l111I1l1, n2, n3, f, f2, f3, f4, zenithStyle) -> this.renderTemplate(ilIlll1llI1I11l11l111I1l1, n2, n3, f, f2, f3, f4, zenithStyle, n6));
            }
            this.gap(6.0f);
        }
        if (arrayList.isEmpty() && !this.creatorOpen) {
            this.custom(70.0f, this.entering(1, (ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3, f4, zenithStyle) -> this.renderEmpty(ilIlll1llI1I11l11l111I1l1, f, f2, f3, f4, zenithStyle)));
        }
        for (IllI1l1l1 illI1l1l12 : arrayList) {
            RowInfo rowInfo = this.rowInfo(lIIl11l111lIIl1ll2, illI1l1l12);
            this.custom(40.0f, this.entering(n4++, (ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3, f4, zenithStyle) -> this.renderRow(ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3, f4, zenithStyle, lIIl11l111lIIl1ll2, rowInfo)));
        }
        if (this.settingsScript != null && lIIl11l111lIIl1ll2.I1lIIl1Il1lIll1lIl1l11lIlI(this.settingsScript.getId()) != null) {
            this.asideFull((ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3, f4, zenithStyle) -> this.info().renderCompact(ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3, NLMenuScreen.contentBottom - f2 - (float)GuiStyle.PADDING.intValue() * 4.0f - HoverInfo.boxHeight(), f4, zenithStyle));
            return;
        }
        this.settingsScript = null;
        Collection<IllI1l1l1> collection = lIIl11l111lIIl1ll2.IIlIIll11ll1l11Il1l1I();
        long tracers = collection.stream().filter(IllI1l1l1::isRunning).count();
        long l2 = collection.stream().filter(illI1l1l1 -> illI1l1l1.Ill111IlIll1l1l1l1l1l() == IllI1l1l1.l1I1IlllIlI.Illl111IlllIlllI1IIII1l11).count();
        int n7 = collection.stream().mapToInt(illI1l1l1 -> illI1l1l1.lll11III11l1lIl1I11lII11Il().size()).sum();
        this.asideCaption("gui.scripts.caption.overview");
        this.asideInfo("gui.scripts.info.running", () -> tracers + " / " + collection.size(), "gui.scripts.info.running.desc");
        this.asideInfo("gui.scripts.info.modules", () -> String.valueOf(n7), "gui.scripts.info.modulesAll.desc");
        if (l2 > 0L) {
            this.asideInfo("gui.scripts.info.failed", () -> String.valueOf(l2), "gui.scripts.info.failed.desc");
        }
        this.asideInfo("gui.scripts.info.api", () -> "v3", "gui.scripts.info.api.desc");
        int n8 = this.market.updatesCount(lIIl11l111lIIl1ll2);
        if (n8 > 0) {
            this.asideAction("gui.scripts.market.updateAll", MenuGlyph.CLOUD, () -> String.valueOf(n8), () -> this.market.updateAll(lIIl11l111lIIl1ll2), "gui.scripts.market.updateAll.desc");
        }
        this.asideCaption("gui.scripts.caption.actions");
        this.asideAction("gui.scripts.reloadAll", MenuGlyph.RESET, () -> "", () -> {
            lIIl11l111lIIl1ll2.lIlIIIl1Il1l1l();
            this.invalidate();
        }, "gui.scripts.reloadAll.desc");
        this.asideAction("gui.scripts.folder", MenuGlyph.STORAGE, () -> "", () -> Util.getOperatingSystem().open(lIIl11l111lIIl1ll2.IlI1I1l1l1llIl1l1l1l1ll().toFile()), "gui.scripts.folder.desc");
        this.asideAction("gui.scripts.api", MenuGlyph.TEXT, () -> "", () -> Util.getOperatingSystem().open(lIIl11l111lIIl1ll2.IlI1I1l1l1llIl1l1l1l1ll().resolve("API.sizeList").toFile()), "gui.scripts.api.desc");
        this.asideAction("gui.scripts.docs", MenuGlyph.NETWORK, () -> "", () -> Util.getOperatingSystem().open(NetRegionManager.IllIlll1II11l1I1l().get(0) + "/docs/addons"), "gui.scripts.docs.desc");
        ll11IIll1l11l1l1111I1 ll11IIll1l11l1l1111I12 = ll11IIll1l11l1l1111I1.I11ll1II11ll();
        this.asideAction("gui.scripts.mcp", MenuGlyph.NETWORK, () -> ScriptsSectionPanel.t(ll11IIll1l11l1l1111I12.isRunning() ? "gui.scripts.mcp.on" : "gui.scripts.mcp.off"), () -> {
            ll11IIll1l11l1l1111I12.setEnabled(!ll11IIll1l11l1l1111I12.isRunning());
            this.invalidate();
        }, "gui.scripts.mcp.desc");
        this.market.publishSection(lIIl11l111lIIl1ll2);
        this.asideCaption("gui.scripts.caption.log");
        List<lIIl11l111lIIl1ll.l1I1IlllIlI> list = lIIl11l111lIIl1ll2.l1llII1lll1I1II();
        List<lIIl11l111lIIl1ll.l1I1IlllIlI> list2 = list.subList(Math.max(0, list.size() - 7), list.size());
        if (list2.isEmpty()) {
            this.paragraph(ScriptsSectionPanel.t("gui.scripts.console.empty"), true);
        }
        for (lIIl11l111lIIl1ll.l1I1IlllIlI l1I1IlllIlI2 : list2) {
            this.asideCustom(12.0f, (ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3, f4, zenithStyle) -> {
                Font font = Fonts.NEW_REGULAR.getFont(4.2f);
                String string = l1I1IlllIlI2.II1I11IIl() + "  ";
                ilIlll1llI1I11l11l111I1l1.drawText(font, font.clip(string, f3 * 0.45f), f + 8.0f, f2 + 2.0f, zenithStyle.getTextSecondary().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
                float f5 = f + 8.0f + font.width(font.clip(string, f3 * 0.45f));
                ilIlll1llI1I11l11l111I1l1.drawText(font, font.clip(l1I1IlllIlI2.text(), f + f3 - 8.0f - f5), f5, f2 + 2.0f, ScriptsSectionPanel.levelColor(l1I1IlllIlI2.llIIIII1Il11llIllI1I1l1ll1lll(), zenithStyle).I1lllIIlIlll(f4 * 0.9f));
            });
        }
    }

    record FileCount(long modified, int files, long countedAt) {
        private static final int __avt = 23070;

        private static int __aetherealVaultGate() {
            return 23070;
        }
    }

    record RowInfo(IllI1l1l1 script, int files, long modified) {
        private static final int __avt = 23070;

        private static int __aetherealVaultGate() {
            return 23070;
        }
    }
}

