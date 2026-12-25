/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix3x2fc
 */
package org.zenith.client.screens.nlgui.panel.tools;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.util.math.Vector2f;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import org.joml.Matrix3x2fc;
import org.zenith.Color;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.IlI111l1l1IlllIIl111I1Il1IIl;
import org.zenith.Animation;
import org.zenith.Ill111IlI11l;
import org.zenith.TextBox;
import org.zenith.base.bot.BotAvatarCache;
import org.zenith.base.bot.client.BotClient;
import org.zenith.base.bot.client.BotPhase;
import org.zenith.base.bot.client.HeadlessBots;
import org.zenith.base.bot.modules.BotModuleManager;
import org.zenith.base.bot.modules.api.BotModule;
import org.zenith.base.bot.view.BotWorldView;
import org.zenith.base.bot.world.BotPlayer;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.base.font.MsdfRenderer;
import org.zenith.base.font.SvgIcon;
import org.zenith.client.screens.bot.BotControlScreen;
import org.zenith.client.screens.nlgui.HoverInfo;
import org.zenith.client.screens.nlgui.MenuGlyph;
import org.zenith.client.screens.nlgui.panel.SectionPanel;
import org.zenith.client.screens.nlgui.panel.tools.ToolTab;
import org.zenith.client.screens.nlgui.style.GuiStyle;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.l11llIIll11l11I1IIllIll1;
import org.zenith.ll1111Il1l1l1lII111;
import org.zenith.utility.render.display.base.MojangApi;

public class BotsToolPanel
extends ToolTab {
    private static final float MAIN_WIDTH = 208.0f;
    private static final float ASIDE_WIDTH = 172.0f;
    private static final float INPUT_HEIGHT = 18.0f;
    private static final float SERVER_BAR_HEIGHT = 24.0f;
    private static final float PROXY_BAR_HEIGHT = 48.0f;
    private static final float CHIP_HEIGHT = 16.0f;
    private static final float CARD_HEIGHT = 26.0f;
    private static final float PROXY_ROW_HEIGHT = 25.0f;
    private static final float PROXY_STATE_HEIGHT = 32.0f;
    private static final float PROXY_CHOICE_HEIGHT = 15.0f;
    private static final float REMOVE_SIZE = 12.0f;
    private static final int SLOW_PROXY_MS = 300;
    private static final float AVATAR = 13.0f;
    private static final float POWER = 14.0f;
    private static final float PREVIEW_HEIGHT = 98.0f;
    private static final float BOT_HEAD_HEIGHT = 34.0f;
    private static final float PREVIEW_ROUND = 6.0f;
    private static final float ACTION_HEIGHT = 26.0f;
    private static final float VIEW_BUTTON_WIDTH = 30.0f;
    private static final float VITALS_HEIGHT = 22.0f;
    private static final float DOT = 4.0f;
    private static final float EMPTY_LIST_HEIGHT = 217.0f;
    private static final int DEFAULT_PORT = 25565;
    private TextBox nameInput;
    private TextBox addressInput;
    private TextBox proxyInput;
    private String selected;
    private String contentSignature = "";
    private boolean proxyMode;
    private boolean proxyPickerOpen;
    private final Animation proxyPlateHover = new Animation(130L, 0.0f, Ill111IlI11l.ll1I1II1Il);
    private final Animation proxyPlateOpen = new Animation(180L, 0.0f, Ill111IlI11l.ll1I1II1Il);
    private MojangApi distributeBounds;
    private MojangApi recheckBounds;
    private final Map<String, MojangApi> proxyRemoveBounds = new LinkedHashMap<String, MojangApi>();
    private BotWorldView previewView;
    private BotClient previewClient;
    private String previewOwner;
    private MojangApi previewRect;
    private float previewAlpha;
    private boolean previewHovered;
    private boolean previewHasFrame;
    private final Map<String, MojangApi> powerBounds = new LinkedHashMap<String, MojangApi>();
    private MojangApi connectAllBounds;
    private MojangApi disconnectAllBounds;
    private MojangApi asideViewBounds;
    private double lastClickX;
    private double lastClickY;
    private final Map<String, CardAnimations> cardAnimations = new LinkedHashMap<String, CardAnimations>();
    private static final ChipIcon PLAY_ICON;
    private static final ChipIcon STOP_ICON;
    private static final int __avt = 23070;

    private void buildProxyChoice(String string, String string2) {
        this.asideCustom(15.0f, (ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3, f4, zenithStyle) -> {
            String string3;
            Object object;
            String string4 = HeadlessBots.getProxy(string);
            boolean bl = string2 == null ? string4 == null || string4.isBlank() : string2.equalsIgnoreCase(string4);
            MojangApi l11lIlIIll1III12 = new MojangApi(f + 8.0f + 3.0f, f2 + 1.0f, f3 - 16.0f - 3.0f, 13.0f);
            boolean bl2 = this.insideAside(n, n2) && l11lIlIIll1III12.contains(n, n2);
            org.zenith.utility.render.display.base.II1Il11l111II11IIl iI1Il11l111II11IIl = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(4.0f);
            if (bl) {
                ilIlll1llI1I11l11l111I1l1.drawRoundedRect(l11lIlIIll1III12.WeatherRenderer(), l11lIlIIll1III12.WeatherPresets(), l11lIlIIll1III12.width(), l11lIlIIll1III12.height(), iI1Il11l111II11IIl, zenithStyle.getPrimaryColor().lI11lIl11Il11111llll().CosmeticsCatalog(0.12f).I1lllIIlIlll(f4));
            } else if (bl2) {
                ilIlll1llI1I11l11l111I1l1.drawRoundedRect(l11lIlIIll1III12.WeatherRenderer(), l11lIlIIll1III12.WeatherPresets(), l11lIlIIll1III12.width(), l11lIlIIll1III12.height(), iI1Il11l111II11IIl, zenithStyle.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(f4 * 0.8f));
            }
            float f5 = 5.0f;
            float f6 = l11lIlIIll1III12.WeatherRenderer() + 5.0f;
            float f7 = l11lIlIIll1III12.WeatherPresets() + (l11lIlIIll1III12.height() - f5) / 2.0f;
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f6, f7, f5, f5, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(f5 / 2.0f), (bl ? zenithStyle.getPrimaryColor().lI11lIl11Il11111llll().CosmeticsCatalog(0.35f) : zenithStyle.getFieldSurfaceBackground().lI11lIl11Il11111llll().I1lllIIlIlll(4.0f)).I1lllIIlIlll(f4));
            if (bl) {
                ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f6 + 1.25f, f7 + 1.25f, f5 - 2.5f, f5 - 2.5f, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent((f5 - 2.5f) / 2.0f), zenithStyle.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
            }
            float f8 = l11lIlIIll1III12.WeatherRenderer() + l11lIlIIll1III12.width() - 4.0f;
            if (string2 != null) {
                object = HeadlessBots.getProxyPing(string2);
                string3 = ((HeadlessBots.ProxyPingSnapshot)object).label();
                Font font = Fonts.NEW_MEDIUM.getFont(4.4f);
                float f9 = font.width(string3) + 9.0f;
                this.drawPill(ilIlll1llI1I11l11l111I1l1, f8 -= f9, l11lIlIIll1III12.WeatherPresets() + (l11lIlIIll1III12.height() - 9.0f) / 2.0f, f9, string3, BotsToolPanel.pingColor((HeadlessBots.ProxyPingSnapshot)object, zenithStyle), f4);
                f8 -= 4.0f;
            }
            object = Fonts.NEW_MEDIUM.getFont(4.8f);
            string3 = string2 == null ? BotsToolPanel.t("gui.tools.bots.proxy.none") : HeadlessBots.proxyLabel(string2);
            float f10 = f6 + f5 + 5.0f;
            ilIlll1llI1I11l11l111I1l1.drawText((Font)object, BotsToolPanel.fit((Font)object, string3, f8 - f10), f10, l11lIlIIll1III12.WeatherPresets() + (l11lIlIIll1III12.height() - ((Font)object).height()) / 2.0f, (bl ? zenithStyle.getTextEnable() : zenithStyle.getTextSecondary()).lI11lIl11Il11111llll().I1lllIIlIlll(f4));
            if (bl2) {
                HoverInfo.request(string3, BotsToolPanel.t(string2 == null ? "gui.tools.bots.proxy.choose.none.desc" : "gui.tools.bots.proxy.choose.desc"));
            }
        }, () -> {
            HeadlessBots.setProxy(string, string2);
            this.proxyPickerOpen = false;
            II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
            this.invalidate();
        }, null);
    }

    private boolean insideAside(double range, double d2) {
        MojangApi l11lIlIIll1III12 = this.asideViewport();
        return l11lIlIIll1III12 == null || l11lIlIIll1III12.contains(range, d2);
    }

    @Override
    protected MenuGlyph headerIcon() {
        return MenuGlyph.BOTS;
    }

    private void reconnect(String string) {
        BotClient botClient = HeadlessBots.get(string);
        if (botClient == null || botClient.getPhase() == BotPhase.DISCONNECTED) {
            return;
        }
        String string2 = botClient.getConfig().host();
        int n = botClient.getConfig().port();
        HeadlessBots.disconnect(string);
        HeadlessBots.connect(string, string2, n);
        this.invalidate();
    }

    @Override
    protected String emptyText() {
        return "gui.tools.bots.empty";
    }

    private static void drawPlay(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, float f, float f2, Color i1111IIl1ll1l111lIIl111lIl) {
        SvgIcon.PLAY.draw(ilIlll1llI1I11l11l111I1l1, f - 1.5f, f2, 6.0f, i1111IIl1ll1l111lIIl111lIl);
    }

    private static void animations(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, float f, float f2, float f3) {
    }

    @Override
    public void renderPriority(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, float f, float f2, float f3) {
        boolean bl;
        BotClient botClient;
        MojangApi l11lIlIIll1III12 = this.previewRect;
        this.previewRect = null;
        String string = this.previewOwner;
        BotClient botClient2 = botClient = string == null ? null : HeadlessBots.get(string);
        if (botClient == null || !botClient.isJoined() || BotsToolPanel.GC.currentScreen != II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI()) {
            this.releasePreview();
            this.previewHasFrame = false;
            return;
        }
        if (l11lIlIIll1III12 == null || this.previewAlpha < 0.9f || f < 0.9f) {
            return;
        }
        ZenithStyle zenithStyle = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
        if (zenithStyle == null) {
            return;
        }
        if (this.previewClient != botClient) {
            this.releasePreview();
            this.previewClient = botClient;
            this.previewView = new BotWorldView(botClient);
        }
        MsdfRenderer.flushBatch();
        ilIlll1llI1I11l11l111I1l1.draw();
        double range = (float)GC.getWindow().getScaleFactor() * Math.max(0.5f, II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI().getGuiScale());
        int n3 = MathHelper.clamp((int)((double)l11lIlIIll1III12.width() * range), 64, 960);
        int n4 = MathHelper.clamp((int)((double)l11lIlIIll1III12.height() * range), 64, 960);
        this.previewHasFrame = this.previewView.renderToFbo(n3, n4);
        if (!this.previewHasFrame) {
            return;
        }
        MojangApi l11lIlIIll1III13 = this.asideViewport();
        boolean bl2 = bl = l11lIlIIll1III13 != null;
        if (bl) {
            ilIlll1llI1I11l11l111I1l1.enableScissor(l11lIlIIll1III13.WeatherRenderer(), l11lIlIIll1III13.WeatherPresets(), l11lIlIIll1III13.WeatherRenderer() + l11lIlIIll1III13.width(), l11lIlIIll1III13.WeatherPresets() + l11lIlIIll1III13.height());
        }
        IlI111l1l1IlllIIl111I1Il1IIl.II1Il11l111II11IIl(l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl((Matrix3x2fc)ilIlll1llI1I11l11l111I1l1.getMatrices()), this.previewView.getColorAttachment(), l11lIlIIll1III12.WeatherRenderer(), l11lIlIIll1III12.WeatherPresets(), l11lIlIIll1III12.width(), l11lIlIIll1III12.height(), org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(6.0f), Color.Sa.I1lllIIlIlll(this.previewAlpha), 0.0f, 1.0f, 1.0f, 0.0f);
        this.renderPreviewOverlay(ilIlll1llI1I11l11l111I1l1, string, botClient, l11lIlIIll1III12, zenithStyle);
        if (bl) {
            MsdfRenderer.flushBatch();
            ilIlll1llI1I11l11l111I1l1.disableScissor();
        }
    }

    private void releasePreview() {
        if (this.previewView != null) {
            this.previewView.close();
            this.previewView = null;
        }
        this.previewClient = null;
    }

    protected void drawChip(String string) {
    }

    private void drawInput(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, TextBox ill11II1Il1IIlI1Il, MenuGlyph menuGlyph, float f, float f2, float f3, float f4, ZenithStyle zenithStyle) {
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f + 8.0f, f2, f3 - 16.0f, 18.0f, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent((float)GuiStyle.ROUND.intValue() / 2.0f), zenithStyle.getPanelLeftBackground().lI11lIl11Il11111llll().IllI1l1l1(zenithStyle.getPrimaryColor().lI11lIl11Il11111llll(), ill11II1Il1IIlI1Il.isSelected() ? 0.18f : 0.0f).I1lllIIlIlll(f4));
        Font font = Fonts.NEW_MEDIUM.getFont(5.0f);
        menuGlyph.draw(ilIlll1llI1I11l11l111I1l1, f + 8.0f + 5.0f, f2 + 6.0f, (ill11II1Il1IIlI1Il.isSelected() ? zenithStyle.getTextEnable() : zenithStyle.getTextTertiary()).lI11lIl11Il11111llll().I1lllIIlIlll(f4));
        ill11II1Il1IIlI1Il.II1Il11l111II11IIl(font);
        ill11II1Il1IIlI1Il.setWidth(f3 - 16.0f - 20.0f);
        ill11II1Il1IIlI1Il.II1Il11l111II11IIl(ilIlll1llI1I11l11l111I1l1, f + 8.0f + 15.0f, f2 + (18.0f - font.height()) / 2.0f, zenithStyle.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(f4), zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
    }

    private void renderAddProxy(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, float f, float f2, float f3, float f4, ZenithStyle zenithStyle) {
        boolean bl;
        MojangApi l11lIlIIll1III12 = new MojangApi(f + 8.0f + 3.0f, f2 + 1.0f, f3 - 16.0f - 3.0f, 13.0f);
        boolean bl2 = bl = this.insideAside(n, n2) && l11lIlIIll1III12.contains(n, n2);
        if (bl) {
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(l11lIlIIll1III12.WeatherRenderer(), l11lIlIIll1III12.WeatherPresets(), l11lIlIIll1III12.width(), l11lIlIIll1III12.height(), org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(4.0f), zenithStyle.getPrimaryColor().lI11lIl11Il11111llll().CosmeticsCatalog(0.1f).I1lllIIlIlll(f4));
            HoverInfo.request(BotsToolPanel.t("gui.tools.bots.proxy.add"), BotsToolPanel.t("gui.tools.bots.proxy.add.desc"));
        }
        Font font = Fonts.NEW_MEDIUM.getFont(4.8f);
        Color i1111IIl1ll1l111lIIl111lIl = zenithStyle.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(f4 * (bl ? 1.0f : 0.85f));
        MenuGlyph.PLUS.draw(ilIlll1llI1I11l11l111I1l1, l11lIlIIll1III12.WeatherRenderer() + 4.0f, l11lIlIIll1III12.WeatherPresets() + (l11lIlIIll1III12.height() - 6.0f) / 2.0f, i1111IIl1ll1l111lIIl111lIl);
        ilIlll1llI1I11l11l111I1l1.drawText(font, BotsToolPanel.t("gui.tools.bots.proxy.add"), l11lIlIIll1III12.WeatherRenderer() + 4.0f + 6.0f + 4.0f, l11lIlIIll1III12.WeatherPresets() + (l11lIlIIll1III12.height() - font.height()) / 2.0f, i1111IIl1ll1l111lIIl111lIl);
    }

    private String phaseLabel(String string) {
        BotClient botClient = HeadlessBots.get(string);
        if (botClient == null) {
            return BotsToolPanel.t("gui.tools.bots.phase.offline");
        }
        return switch (botClient.getPhase()) {
            default -> throw new MatchException(null, null);
            case BotPhase.PLAY -> BotsToolPanel.t("gui.tools.bots.phase.play");
            case BotPhase.CONNECTING -> BotsToolPanel.t("gui.tools.bots.phase.connecting");
            case BotPhase.LOGIN -> BotsToolPanel.t("gui.tools.bots.phase.login");
            case BotPhase.CONFIGURATION -> BotsToolPanel.t("gui.tools.bots.phase.config");
            case BotPhase.DISCONNECTED -> BotsToolPanel.t("gui.tools.bots.phase.offline");
        };
    }

    @Override
    protected float mainWidth() {
        return 208.0f;
    }

    @Override
    protected boolean pressFeedback() {
        if (__avt == 23070) {
            return false;
        }
        throw new IllegalStateException();
    }

    private void drawPill(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, float f, float f2, float f3, String string, Color i1111IIl1ll1l111lIIl111lIl, float f4) {
        float f5 = 9.0f;
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f, f2, f3, f5, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(f5 / 2.0f), i1111IIl1ll1l111lIIl111lIl.IlI11I1llI1IIlIIIIlII1l1(34).I1lllIIlIlll(f4));
        Font font = Fonts.NEW_MEDIUM.getFont(4.4f);
        ilIlll1llI1I11l11l111I1l1.drawText(font, string, f + (f3 - font.width(string)) / 2.0f, f2 + (f5 - font.height()) / 2.0f, i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll(f4));
    }

    private void renderEmptyList(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, float f, float f2, float f3, float f4, ZenithStyle zenithStyle) {
        float f5;
        Color i1111IIl1ll1l111lIIl111lIl = zenithStyle.getPrimaryColor().lI11lIl11Il11111llll();
        float f6 = f + 8.0f;
        float f7 = f3 - 16.0f;
        ToolTab.card(ilIlll1llI1I11l11l111I1l1, zenithStyle, f6, f2 + 4.0f, f7, 62.0f, 0.0f, f4);
        float f8 = 22.0f;
        float f9 = (float)Math.sin((double)System.currentTimeMillis() / 650.0) * 1.2f;
        float f10 = f6 + 10.0f;
        float f11 = f2 + 4.0f + (62.0f - f8) / 2.0f + f9;
        ToolTab.tile(ilIlll1llI1I11l11l111I1l1, zenithStyle, f10, f11, f8, i1111IIl1ll1l111lIIl111lIl, 0.55f, f4);
        ToolTab.bigGlyph(ilIlll1llI1I11l11l111I1l1, MenuGlyph.BOTS, f10 + f8 / 2.0f, f11 + f8 / 2.0f, 1.6f, i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll(f4));
        Font font = Fonts.NEW_SEMIBOLD.getFont(5.8f);
        Font font2 = Fonts.NEW_REGULAR.getFont(4.4f);
        float f12 = f10 + f8 + 10.0f;
        float f13 = f6 + f7 - 8.0f - f12;
        List<String> list = BotsToolPanel.wrapText(BotsToolPanel.t("gui.tools.bots.empty"), font2, f13, 3);
        float f14 = font.height() + 4.0f + (float)list.size() * (font2.height() + 2.0f);
        float f15 = f2 + 4.0f + (62.0f - f14) / 2.0f;
        ilIlll1llI1I11l11l111I1l1.drawText(font, font.clip(BotsToolPanel.t("gui.tools.bots.emptyTitle"), f13), f12, f15, zenithStyle.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
        f15 += font.height() + 4.0f;
        for (String string : list) {
            ilIlll1llI1I11l11l111I1l1.drawText(font2, string, f12, f15, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
            f15 += font2.height() + 2.0f;
        }
        boolean bl = this.addressInput != null && !this.addressInput.getText().isBlank();
        boolean bl2 = this.nameInput != null && !this.nameInput.getText().isBlank();
        String[] stringArray = new String[]{BotsToolPanel.t("gui.tools.bots.step.address"), BotsToolPanel.t("gui.tools.bots.step.name"), BotsToolPanel.t("gui.tools.bots.step.add")};
        boolean[] blArray = new boolean[]{bl, bl2, false};
        int n3 = !bl ? 0 : (!bl2 ? 1 : 2);
        float f16 = f2 + 72.0f;
        Font font3 = Fonts.NEW_MEDIUM.getFont(4.7f);
        Font font4 = Fonts.NEW_MEDIUM.getFont(4.3f);
        for (int i = 0; i < stringArray.length; ++i) {
            String string;
            float f17 = f16 + (float)i * 18.0f;
            boolean bl3 = i == n3;
            float f18 = f5 = bl3 ? ToolTab.pulse(0.8f) : 0.0f;
            Color i1111IIl1ll1l111lIIl111lIl2 = blArray[i] ? ToolTab.OK : (bl3 ? i1111IIl1ll1l111lIIl111lIl : zenithStyle.getTextTertiary().lI11lIl11Il11111llll());
            ToolTab.card(ilIlll1llI1I11l11l111I1l1, zenithStyle, f6, f17, f7, 15.0f, bl3 ? 0.4f : 0.0f, f4);
            float f19 = 10.0f;
            float f20 = f6 + 4.0f;
            float f21 = f17 + 2.5f;
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f20, f21, f19, f19, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(f19 / 2.0f), i1111IIl1ll1l111lIIl111lIl2.CosmeticsCatalog(0.18f + 0.12f * f5).I1lllIIlIlll(f4));
            String string2 = string = blArray[i] ? "\u2713" : String.valueOf(i + 1);
            if (blArray[i]) {
                MenuGlyph.CHECK.draw(ilIlll1llI1I11l11l111I1l1, f20 + (f19 - 6.0f) / 2.0f, f21 + (f19 - 6.0f) / 2.0f, i1111IIl1ll1l111lIIl111lIl2.I1lllIIlIlll(f4));
            } else {
                ilIlll1llI1I11l11l111I1l1.drawText(font4, string, f20 + (f19 - font4.width(string)) / 2.0f, f21 + (f19 - font4.height()) / 2.0f, i1111IIl1ll1l111lIIl111lIl2.I1lllIIlIlll(f4));
            }
            ilIlll1llI1I11l11l111I1l1.drawText(font3, font3.clip(stringArray[i], f7 - 22.0f), f20 + f19 + 6.0f, f17 + (15.0f - font3.height()) / 2.0f, (blArray[i] ? zenithStyle.getTextTertiary() : (bl3 ? zenithStyle.getTextEnable() : zenithStyle.getTextSecondary())).lI11lIl11Il11111llll().I1lllIIlIlll(f4));
        }
        float f22 = f16 + (float)stringArray.length * 18.0f + 6.0f;
        for (int i = 0; i < 3; ++i) {
            float f23 = f22 + (float)i * 27.0f;
            f5 = f4 * (0.55f - (float)i * 0.15f);
            ToolTab.skeleton(ilIlll1llI1I11l11l111I1l1, zenithStyle, f6, f23 + 6.5f, 13.0f, 13.0f, i, f5);
            ToolTab.skeleton(ilIlll1llI1I11l11l111I1l1, zenithStyle, f6 + 13.0f + 6.0f, f23 + 13.0f - 2.0f, f7 * (0.35f - (float)i * 0.05f), 4.0f, i + 1, f5);
            ToolTab.skeleton(ilIlll1llI1I11l11l111I1l1, zenithStyle, f6 + f7 - 14.0f, f23 + 6.0f, 14.0f, 14.0f, i + 2, f5);
            ToolTab.skeleton(ilIlll1llI1I11l11l111I1l1, zenithStyle, f6 + f7 - 14.0f - 34.0f, f23 + 9.0f, 28.0f, 8.0f, i + 3, f5);
        }
    }

    private void renderPreviewFrame(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, String string, int n, int n2, float f, float f2, float f3, float f4, ZenithStyle zenithStyle) {
        Object object;
        float f5 = f + 8.0f;
        float f6 = f2 + 2.0f;
        float f7 = f3 - 16.0f;
        float f8 = 90.0f;
        org.zenith.utility.render.display.base.II1Il11l111II11IIl iI1Il11l111II11IIl = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(6.0f);
        MojangApi l11lIlIIll1III12 = new MojangApi(f5, f6, f7, f8);
        boolean bl = string != null && this.insideAside(n, n2) && l11lIlIIll1III12.contains(n, n2);
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f5, f6, f7, f8, iI1Il11l111II11IIl, zenithStyle.getPanelLeftBackground().lI11lIl11Il11111llll().IlI11I1llI1IIlIIIIlII1l1(190).I1lllIIlIlll(f4));
        ilIlll1llI1I11l11l111I1l1.drawRoundedBorder(f5, f6, f7, f8, 0.1f, iI1Il11l111II11IIl, zenithStyle.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(f4 * (bl ? 6.0f : 3.0f)));
        if (string == null) {
            this.previewRect = null;
            this.renderEmptyPreview(ilIlll1llI1I11l11l111I1l1, f5, f6, f7, f8, f4, zenithStyle);
            return;
        }
        boolean bl2 = this.isJoined(string);
        if (!bl2) {
            object = BotAvatarCache.prewarm(string);
            float f9 = 22.0f;
            float f10 = f6 + f8 / 2.0f - f9 / 2.0f - 7.0f;
            if (object != null) {
                IlI111l1l1IlllIIl111I1Il1IIl.II1Il11l111II11IIl(l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl((Matrix3x2fc)ilIlll1llI1I11l11l111I1l1.getMatrices()), (Identifier)object, f5 + (f7 - f9) / 2.0f, f10, f9, f9, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(5.0f), Color.Sa.I1lllIIlIlll(f4 * 0.75f));
            }
            Font font = Fonts.NEW_MEDIUM.getFont(5.0f);
            String string2 = this.phaseLabel(string);
            ilIlll1llI1I11l11l111I1l1.drawText(font, string2, f5 + (f7 - font.width(string2)) / 2.0f, f10 + f9 + 6.0f, this.phaseColor(string, zenithStyle).I1lllIIlIlll(f4));
            Font font2 = Fonts.NEW_REGULAR.getFont(4.6f);
            String string3 = BotsToolPanel.t(this.isOnline(string) ? "gui.tools.bots.hint.wait" : "gui.tools.bots.hint.connect");
            ilIlll1llI1I11l11l111I1l1.drawText(font2, string3, f5 + (f7 - font2.width(string3)) / 2.0f, f10 + f9 + 6.0f + font.height() + 4.0f, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f4 * 0.8f));
        } else if (!this.previewHasFrame) {
            object = Fonts.NEW_REGULAR.getFont(4.8f);
            String string4 = BotsToolPanel.t("gui.bot.loadingWorld");
            ilIlll1llI1I11l11l111I1l1.drawText((Font)object, string4, f5 + (f7 - ((Font)object).width(string4)) / 2.0f, f6 + f8 / 2.0f - ((Font)object).height() / 2.0f, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
        }
        if (bl) {
            object = bl2 ? "gui.tools.bots.view.desc" : (this.isOnline(string) ? "gui.tools.bots.disconnect.desc" : "gui.tools.bots.connect.desc");
            HoverInfo.request(string, BotsToolPanel.t((String)object));
        }
        this.previewRect = bl2 ? l11lIlIIll1III12 : null;
        this.previewAlpha = f4;
        this.previewHovered = bl;
    }

    private void renderPreviewOverlay(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, String string, BotClient botClient, MojangApi l11lIlIIll1III12, ZenithStyle zenithStyle) {
        float f = 15.0f;
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(l11lIlIIll1III12.WeatherRenderer(), l11lIlIIll1III12.WeatherPresets() + l11lIlIIll1III12.height() - f, l11lIlIIll1III12.width(), f, org.zenith.utility.render.display.base.II1Il11l111II11IIl.lIll1l111l1l11II11I1II11II1(6.0f), new Color(10, 10, 14, 195).I1lllIIlIlll(this.previewAlpha));
        Font font = Fonts.NEW_MEDIUM.getFont(5.0f);
        float f2 = l11lIlIIll1III12.WeatherPresets() + l11lIlIIll1III12.height() - f / 2.0f - font.height() / 2.0f;
        BotPlayer botPlayer = botClient.getPlayer();
        String string2 = botPlayer == null ? "" : String.format(Locale.ROOT, "%.0f HP", Float.valueOf(botPlayer.getHealth()));
        float f3 = font.width(string2);
        ilIlll1llI1I11l11l111I1l1.drawText(font, BotsToolPanel.fit(font, string, l11lIlIIll1III12.width() - 16.0f - f3), l11lIlIIll1III12.WeatherRenderer() + 6.0f, f2, Color.Sa.I1lllIIlIlll(this.previewAlpha));
        if (!string2.isEmpty()) {
            ilIlll1llI1I11l11l111I1l1.drawText(font, string2, l11lIlIIll1III12.WeatherRenderer() + l11lIlIIll1III12.width() - 6.0f - f3, f2, zenithStyle.getHeartIcon().lI11lIl11Il11111llll().I1lllIIlIlll(this.previewAlpha));
        }
        if (this.previewHovered) {
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(l11lIlIIll1III12.WeatherRenderer(), l11lIlIIll1III12.WeatherPresets(), l11lIlIIll1III12.width(), l11lIlIIll1III12.height(), org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(6.0f), new Color(10, 10, 14, 120).I1lllIIlIlll(this.previewAlpha));
            Font font2 = Fonts.NEW_MEDIUM.getFont(5.2f);
            String string3 = BotsToolPanel.t("gui.tools.bots.hint.control");
            ilIlll1llI1I11l11l111I1l1.drawText(font2, string3, l11lIlIIll1III12.WeatherRenderer() + (l11lIlIIll1III12.width() - font2.width(string3)) / 2.0f, l11lIlIIll1III12.WeatherPresets() + l11lIlIIll1III12.height() / 2.0f - font2.height() / 2.0f, Color.Sa.I1lllIIlIlll(this.previewAlpha));
        }
    }

    @Override
    protected float footerHeight() {
        return 34.0f;
    }

    private void renderBotCard(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, String string, int n, int n2, float f, float f2, float f3, float f4, ZenithStyle zenithStyle) {
        CardAnimations cardAnimations = this.animations(string);
        boolean bl = this.insideMain(n, n2);
        MojangApi l11lIlIIll1III12 = new MojangApi(f + 2.0f, f2 + 1.0f, f3 - 4.0f, 24.0f);
        MojangApi l11lIlIIll1III13 = new MojangApi(f + f3 - 8.0f - 14.0f, f2 + 6.0f, 14.0f, 14.0f);
        this.powerBounds.put(string, l11lIlIIll1III13);
        boolean bl2 = bl && l11lIlIIll1III13.contains(n, n2);
        boolean bl3 = bl && l11lIlIIll1III12.contains(n, n2) && !bl2;
        boolean bl4 = string.equalsIgnoreCase(this.selected);
        boolean bl5 = this.isOnline(string);
        float f5 = cardAnimations.hover.II1Il11l111II11IIl(bl3 ? 1.0f : 0.0f);
        float f6 = cardAnimations.select.II1Il11l111II11IIl(bl4 ? 1.0f : 0.0f);
        float f7 = cardAnimations.power.II1Il11l111II11IIl(bl2 ? 1.0f : 0.0f);
        org.zenith.utility.render.display.base.II1Il11l111II11IIl iI1Il11l111II11IIl = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(5.0f);
        if (f5 > 0.002f && f6 < 0.999f) {
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(l11lIlIIll1III12.WeatherRenderer(), l11lIlIIll1III12.WeatherPresets(), l11lIlIIll1III12.width(), l11lIlIIll1III12.height(), iI1Il11l111II11IIl, zenithStyle.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(f4 * f5 * 0.6f * (1.0f - f6)));
        }
        if (f6 > 0.002f) {
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(l11lIlIIll1III12.WeatherRenderer(), l11lIlIIll1III12.WeatherPresets(), l11lIlIIll1III12.width(), l11lIlIIll1III12.height(), iI1Il11l111II11IIl, zenithStyle.getPrimaryColor().lI11lIl11Il11111llll().CosmeticsCatalog(0.09f * f6).I1lllIIlIlll(f4));
            ilIlll1llI1I11l11l111I1l1.drawRoundedBorder(l11lIlIIll1III12.WeatherRenderer(), l11lIlIIll1III12.WeatherPresets(), l11lIlIIll1III12.width(), l11lIlIIll1III12.height(), 0.15f, iI1Il11l111II11IIl, zenithStyle.getPrimaryColor().lI11lIl11Il11111llll().CosmeticsCatalog(0.3f * f6).I1lllIIlIlll(f4));
        }
        if (bl3) {
            HoverInfo.request(string, BotsToolPanel.t("gui.tools.bots.row.desc"));
        }
        float f8 = f + 8.0f;
        float f9 = f2 + 6.5f;
        Identifier identifier = BotAvatarCache.prewarm(string);
        if (identifier != null) {
            IlI111l1l1IlllIIl111I1Il1IIl.II1Il11l111II11IIl(l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl((Matrix3x2fc)ilIlll1llI1I11l11l111I1l1.getMatrices()), identifier, f8, f9, 13.0f, 13.0f, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(3.5f), Color.Sa.I1lllIIlIlll(f4));
        } else {
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f8, f9, 13.0f, 13.0f, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(3.5f), zenithStyle.getFieldSurfaceBackground().lI11lIl11Il11111llll().I1lllIIlIlll(f4 * 4.0f));
        }
        Color i1111IIl1ll1l111lIIl111lIl = this.phaseColor(string, zenithStyle);
        float f10 = f8 + 13.0f - 4.0f + 1.0f;
        float f11 = f9 + 13.0f - 4.0f + 1.0f;
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f10 - 1.0f, f11 - 1.0f, 6.0f, 6.0f, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(3.0f), zenithStyle.getRightBackground().lI11lIl11Il11111llll().IlI11I1llI1IIlIIIIlII1l1(255).I1lllIIlIlll(f4));
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f10, f11, 4.0f, 4.0f, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(2.0f), i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll(f4));
        String string2 = this.phaseLabel(string);
        Font font = Fonts.NEW_MEDIUM.getFont(4.4f);
        float f12 = font.width(string2) + 9.0f;
        float f13 = l11lIlIIll1III13.WeatherRenderer() - 5.0f - f12;
        this.drawPill(ilIlll1llI1I11l11l111I1l1, f13, f2 + 8.5f, f12, string2, i1111IIl1ll1l111lIIl111lIl, f4);
        Font font2 = Fonts.NEW_MEDIUM.getFont(5.2f);
        Font font3 = Fonts.NEW_REGULAR.getFont(4.3f);
        Color i1111IIl1ll1l111lIIl111lIl2 = zenithStyle.getTextSecondary().lI11lIl11Il11111llll().IllI1l1l1(zenithStyle.getTextEnable().lI11lIl11Il11111llll(), Math.max(f6, f5 * 0.6f)).I1lllIIlIlll(f4);
        float f14 = f8 + 13.0f + 6.0f;
        float f15 = f13 - 5.0f - f14;
        float f16 = font2.height() + 2.0f + font3.height();
        float f17 = f2 + (26.0f - f16) / 2.0f;
        ilIlll1llI1I11l11l111I1l1.drawText(font2, BotsToolPanel.fit(font2, string, f15), f14, f17, i1111IIl1ll1l111lIIl111lIl2);
        float f18 = f17 + font2.height() + 2.0f;
        String string3 = HeadlessBots.getProxy(string);
        if (string3 == null || string3.isBlank()) {
            ilIlll1llI1I11l11l111I1l1.drawText(font3, BotsToolPanel.fit(font3, BotsToolPanel.t("gui.tools.bots.proxy.none"), f15), f14, f18, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f4 * 0.8f));
        } else {
            HeadlessBots.ProxyPingSnapshot proxyPingSnapshot = HeadlessBots.getProxyPing(string3);
            float f19 = 3.0f;
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f14, f18 + (font3.height() - f19) / 2.0f, f19, f19, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(f19 / 2.0f), BotsToolPanel.pingColor(proxyPingSnapshot, zenithStyle).I1lllIIlIlll(f4));
            String string4 = HeadlessBots.proxyLabel(string3) + "  " + proxyPingSnapshot.label();
            ilIlll1llI1I11l11l111I1l1.drawText(font3, BotsToolPanel.fit(font3, string4, f15 - f19 - 3.0f), f14 + f19 + 3.0f, f18, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
        }
        this.drawPowerButton(ilIlll1llI1I11l11l111I1l1, l11lIlIIll1III13, bl5, f7, f4, zenithStyle);
        if (bl2) {
            HoverInfo.request(string, BotsToolPanel.t(bl5 ? "gui.tools.bots.disconnect.desc" : "gui.tools.bots.connect.desc"));
        }
    }

    private static boolean proxyPending(String string) {
        String string2 = HeadlessBots.getProxy(string);
        String string3 = HeadlessBots.getActiveProxy(string);
        return string2 == null ? string3 != null : !string2.equalsIgnoreCase(string3);
    }

    private void renderProxyRow(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, String string, int n, int n2, float f, float f2, float f3, float f4, ZenithStyle zenithStyle) {
        boolean bl;
        boolean bl2 = this.insideMain(n, n2);
        MojangApi l11lIlIIll1III12 = new MojangApi(f + 2.0f, f2 + 1.0f, f3 - 4.0f, 23.0f);
        MojangApi l11lIlIIll1III13 = new MojangApi(f + f3 - 8.0f - 12.0f, f2 + 6.5f, 12.0f, 12.0f);
        this.proxyRemoveBounds.put(string, l11lIlIIll1III13);
        boolean bl3 = bl2 && l11lIlIIll1III13.contains(n, n2);
        boolean bl4 = bl2 && l11lIlIIll1III12.contains(n, n2) && !bl3;
        boolean bl5 = bl = this.selected != null && string.equalsIgnoreCase(HeadlessBots.getProxy(this.selected));
        if (bl4 || bl) {
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(l11lIlIIll1III12.WeatherRenderer(), l11lIlIIll1III12.WeatherPresets(), l11lIlIIll1III12.width(), l11lIlIIll1III12.height(), org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(5.0f), zenithStyle.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(f4 * (bl ? 1.0f : 0.5f)));
        }
        if (bl) {
            float f5 = l11lIlIIll1III12.height() * 0.62f;
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(l11lIlIIll1III12.WeatherRenderer(), l11lIlIIll1III12.WeatherPresets() + (l11lIlIIll1III12.height() - f5) / 2.0f, 1.5f, f5, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(0.75f), zenithStyle.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
        }
        HeadlessBots.ProxyPingSnapshot proxyPingSnapshot = HeadlessBots.getProxyPing(string);
        Color i1111IIl1ll1l111lIIl111lIl = BotsToolPanel.pingColor(proxyPingSnapshot, zenithStyle);
        float f6 = f + 8.0f + 1.0f;
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f6, f2 + 10.5f, 4.0f, 4.0f, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(2.0f), i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll(f4));
        Color i1111IIl1ll1l111lIIl111lIl2 = (bl3 ? ToolTab.DANGER : zenithStyle.getTextTertiary().lI11lIl11Il11111llll()).I1lllIIlIlll(f4);
        if (bl3) {
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(l11lIlIIll1III13.WeatherRenderer(), l11lIlIIll1III13.WeatherPresets(), l11lIlIIll1III13.width(), l11lIlIIll1III13.height(), org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(3.0f), ToolTab.DANGER.IlI11I1llI1IIlIIIIlII1l1(40).I1lllIIlIlll(f4));
        }
        MenuGlyph.CLOSE.draw(ilIlll1llI1I11l11l111I1l1, l11lIlIIll1III13.WeatherRenderer() + 3.0f, l11lIlIIll1III13.WeatherPresets() + 3.0f, i1111IIl1ll1l111lIIl111lIl2);
        String string2 = proxyPingSnapshot.label();
        Font font = Fonts.NEW_MEDIUM.getFont(4.4f);
        float f7 = font.width(string2) + 9.0f;
        float f8 = l11lIlIIll1III13.WeatherRenderer() - 5.0f - f7;
        this.drawPill(ilIlll1llI1I11l11l111I1l1, f8, f2 + 8.0f, f7, string2, i1111IIl1ll1l111lIIl111lIl, f4);
        Font font2 = Fonts.NEW_MEDIUM.getFont(5.2f);
        Font font3 = Fonts.NEW_REGULAR.getFont(4.3f);
        float f9 = f6 + 4.0f + 6.0f;
        float f10 = f8 - 5.0f - f9;
        float f11 = font2.height() + 2.0f + font3.height();
        float f12 = f2 + (25.0f - f11) / 2.0f;
        ilIlll1llI1I11l11l111I1l1.drawText(font2, BotsToolPanel.fit(font2, HeadlessBots.proxyLabel(string), f10), f9, f12, (bl4 || bl ? zenithStyle.getTextEnable() : zenithStyle.getTextSecondary()).lI11lIl11Il11111llll().I1lllIIlIlll(f4));
        List<String> list = HeadlessBots.getProxyUsers(string);
        String string3 = list.isEmpty() ? BotsToolPanel.t("gui.tools.bots.proxy.free") : String.format(Locale.ROOT, BotsToolPanel.t("gui.tools.bots.proxy.users"), list.size()) + "  " + String.join((CharSequence)", ", list);
        ilIlll1llI1I11l11l111I1l1.drawText(font3, BotsToolPanel.fit(font3, string3, f10), f9, f12 + font2.height() + 2.0f, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
        if (bl3) {
            HoverInfo.request(BotsToolPanel.t("gui.tools.bots.proxy.remove"), BotsToolPanel.t("gui.tools.bots.proxy.remove.desc"));
        } else if (bl4) {
            HoverInfo.request(HeadlessBots.proxyLabel(string), this.selected == null ? BotsToolPanel.t("gui.tools.bots.proxy.row.noBot") : String.format(Locale.ROOT, BotsToolPanel.t("gui.tools.bots.proxy.row.desc"), this.selected));
        }
    }

    private void buildBotCard(String string) {
        this.custom(26.0f, (ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3, f4, zenithStyle) -> this.renderBotCard(ilIlll1llI1I11l11l111I1l1, string, n, n2, f, f2, f3, f4, zenithStyle), () -> {
            if (!string.equalsIgnoreCase(this.selected)) {
                this.proxyPickerOpen = false;
            }
            this.selected = string;
            this.resetAsideScroll();
            this.invalidate();
        }, null, () -> {
            this.toggleConnection(string);
            this.invalidate();
        });
    }

    private void buildProxyRow(String string) {
        this.custom(25.0f, (ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3, f4, zenithStyle) -> this.renderProxyRow(ilIlll1llI1I11l11l111I1l1, string, n, n2, f, f2, f3, f4, zenithStyle), () -> this.assignProxyToSelected(string), null, () -> {
            HeadlessBots.removeProxy(string);
            this.invalidate();
        });
    }

    @Override
    protected String headerTitle() {
        if (__avt == 23070) {
            return "Bots";
        }
        throw new IllegalStateException();
    }

    private static int botsWithoutProxy() {
        int n = 0;
        for (HeadlessBots.SavedBot savedBot : HeadlessBots.savedBots()) {
            if (savedBot.proxy() != null && !savedBot.proxy().isBlank()) continue;
            ++n;
        }
        return n;
    }

    @Override
    public void tick() {
        String string = String.join((CharSequence)",", HeadlessBots.allNames()) + "|" + this.onlineCount() + "|" + this.selected + "|" + (String)(this.selected == null ? "" : this.phaseLabel(this.selected) + this.isJoined(this.selected)) + "|" + this.proxyMode + "|" + String.join((CharSequence)",", HeadlessBots.getProxyPool()) + "|" + (String)(this.selected == null ? "" : HeadlessBots.getProxy(this.selected) + ">" + HeadlessBots.getActiveProxy(this.selected));
        if (!string.equals(this.contentSignature)) {
            this.contentSignature = string;
            this.invalidate();
        }
    }

    @Override
    protected List<SectionPanel.HeaderAction> headerActions() {
        return List.of(new SectionPanel.HeaderAction("proxies", MenuGlyph.NETWORK, BotsToolPanel.t("gui.tools.bots.mode.proxies") + " \u00b7 " + HeadlessBots.getProxyPool().size(), false, () -> this.proxyMode, () -> this.setProxyMode(!this.proxyMode), "gui.tools.bots.mode.proxies", "gui.tools.bots.mode.proxies.desc"));
    }

    private void renderVitals(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, String string, int n, int n2, float f, float f2, float f3, float f4, ZenithStyle zenithStyle) {
        BotClient botClient = HeadlessBots.get(string);
        BotPlayer botPlayer = botClient == null ? null : botClient.getPlayer();
        float f5 = botPlayer == null ? 0.0f : botPlayer.getHealth();
        float f6 = botPlayer == null ? 20.0f : Math.max(1.0f, botPlayer.getMaxHealth());
        float f7 = MathHelper.clamp(f5 / f6, 0.0f, 1.0f);
        Font font = Fonts.NEW_MEDIUM.getFont(5.0f);
        String string2 = BotsToolPanel.t("gui.tools.bots.health");
        ilIlll1llI1I11l11l111I1l1.drawText(font, string2, f + 8.0f, f2 + 3.0f, zenithStyle.getTextSecondary().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
        String string3 = botPlayer == null ? "\u2014" : String.format(Locale.ROOT, "%.1f", Float.valueOf(f5));
        ilIlll1llI1I11l11l111I1l1.drawText(font, string3, f + f3 - 8.0f - font.width(string3), f2 + 3.0f, (botPlayer == null ? zenithStyle.getTextTertiary() : zenithStyle.getTextEnable()).lI11lIl11Il11111llll().I1lllIIlIlll(f4));
        float f8 = f2 + 3.0f + font.height() + 4.0f;
        float f9 = f3 - 16.0f;
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f + 8.0f, f8, f9, 3.0f, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.5f), zenithStyle.getFieldSurfaceBackground().lI11lIl11Il11111llll().I1lllIIlIlll(f4 * 4.0f));
        if (f7 > 0.0f) {
            Color i1111IIl1ll1l111lIIl111lIl = f7 > 0.35f ? zenithStyle.getFriendColor().lI11lIl11Il11111llll() : zenithStyle.getHeartIcon().lI11lIl11Il11111llll();
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f + 8.0f, f8, Math.max(3.0f, f9 * f7), 3.0f, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.5f), i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll(f4));
        }
        if (this.insideAside(n, n2) && new MojangApi(f, f2, f3, 22.0f).contains(n, n2)) {
            HoverInfo.request(string2, BotsToolPanel.t("gui.tools.bots.health.desc"));
        }
    }

    private static void drawStop(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, float f, float f2, Color i1111IIl1ll1l111lIIl111lIl) {
        SvgIcon.STOP.draw(ilIlll1llI1I11l11l111I1l1, f - 0.5f, f2 - 0.5f, 6.0f, i1111IIl1ll1l111lIIl111lIl);
    }

    private void buildListCaption(int n) {
        this.custom(16.0f, (ilIlll1llI1I11l11l111I1l1, n2, n3, f, f2, f3, f4, zenithStyle) -> {
            Font font = Fonts.NEW_MEDIUM.getFont(4.0f);
            float f5 = f2 + (16.0f - font.height()) / 2.0f + 2.0f;
            ilIlll1llI1I11l11l111I1l1.drawText(font, HoverInfo.spaced(BotsToolPanel.t("gui.tools.bots.caption.list").toUpperCase(Locale.ROOT)), f + 8.0f, f5, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
            int n4 = this.onlineCount();
            String string = n4 + " / " + n + " " + BotsToolPanel.t("gui.tools.bots.online");
            ilIlll1llI1I11l11l111I1l1.drawText(font, string, f + f3 - 8.0f - font.width(string), f5, (n4 > 0 ? zenithStyle.getFriendColor() : zenithStyle.getTextTertiary()).lI11lIl11Il11111llll().I1lllIIlIlll(f4));
        });
    }

    @Override
    protected void renderFooter(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, float f, float f2, float f3, float f4, ZenithStyle zenithStyle) {
        if (this.nameInput == null) {
            this.nameInput = new TextBox(new Vector2f(0.0f, 0.0f), Fonts.NEW_MEDIUM.getFont(5.0f), BotsToolPanel.t("gui.tools.bots.add.hint"), 16.0f);
            this.nameInput.II1Il11l111II11IIl(TextBox.II1Il11l111II11IIl.Rj);
            this.nameInput.II1Il11l111II11IIl(TextBox.IllI1l1l1.RH);
        }
        ilIlll1llI1I11l11l111I1l1.drawRect(f + 8.0f, f2 - (float)GuiStyle.PADDING.intValue(), f3 - 16.0f, 1.0f, zenithStyle.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(f4 * 2.0f));
        float f5 = f2 + 8.0f;
        float f6 = 26.0f;
        float f7 = f3 - 16.0f - f6 - (float)GuiStyle.PADDING.intValue();
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f + 8.0f, f5, f7, 18.0f, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent((float)GuiStyle.ROUND.intValue() / 2.0f), zenithStyle.getPanelLeftBackground().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
        boolean bl = this.addButtonBounds(f, f5, f3, f6).contains(n, n2);
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f + f3 - 8.0f - f6, f5, f6, 18.0f, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent((float)GuiStyle.ROUND.intValue() / 2.0f), zenithStyle.getPrimaryColor().lI11lIl11Il11111llll().IlI11I1llI1IIlIIIIlII1l1(bl ? 62 : 30).I1lllIIlIlll(f4));
        Font font = Fonts.NEW_MEDIUM.getFont(5.0f);
        boolean bl2 = this.nameInput.isSelected();
        MenuGlyph.PROFILE.draw(ilIlll1llI1I11l11l111I1l1, f + 8.0f + 5.0f, f5 + 6.0f, (bl2 ? zenithStyle.getTextEnable() : zenithStyle.getTextTertiary()).lI11lIl11Il11111llll().I1lllIIlIlll(f4));
        this.nameInput.II1Il11l111II11IIl(font);
        this.nameInput.setWidth(f7 - 20.0f);
        this.nameInput.II1Il11l111II11IIl(ilIlll1llI1I11l11l111I1l1, f + 8.0f + 15.0f, f5 + (18.0f - font.height()) / 2.0f, zenithStyle.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(f4), zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
        float f8 = f + f3 - 8.0f - f6 / 2.0f;
        float f9 = f5 + 9.0f;
        Color i1111IIl1ll1l111lIIl111lIl = zenithStyle.getPrimaryColor().lI11lIl11Il11111llll().IlI11I1llI1IIlIIIIlII1l1(bl ? 255 : 215).I1lllIIlIlll(f4);
        ilIlll1llI1I11l11l111I1l1.drawRect(f8 - 3.0f, f9 - 0.5f, 6.0f, 1.0f, i1111IIl1ll1l111lIIl111lIl);
        ilIlll1llI1I11l11l111I1l1.drawRect(f8 - 0.5f, f9 - 3.0f, 1.0f, 6.0f, i1111IIl1ll1l111lIIl111lIl);
        if (bl) {
            HoverInfo.request(BotsToolPanel.t("gui.tools.bots.caption.list"), BotsToolPanel.t("gui.tools.bots.add.hint"));
        }
    }

    private void openPreview(String string) {
        if (this.isJoined(string)) {
            this.openControl(string);
            return;
        }
        this.toggleConnection(string);
        this.invalidate();
    }

    @Override
    public boolean keyPressed(int n, int n2, int n3) {
        TextBox ill11II1Il1IIlI1Il = this.focusedInput();
        if (ill11II1Il1IIlI1Il != null) {
            if (n == 256) {
                ill11II1Il1IIlI1Il.I1lIl1II11ll111l1lI1Il(false);
                return true;
            }
            if (n == 257 || n == 335) {
                if (ill11II1Il1IIlI1Il == this.nameInput) {
                    this.addBot();
                } else if (ill11II1Il1IIlI1Il == this.proxyInput) {
                    this.submitProxyInput();
                } else {
                    HeadlessBots.setLastAddress(ill11II1Il1IIlI1Il.getText());
                    ill11II1Il1IIlI1Il.I1lIl1II11ll111l1lI1Il(false);
                }
                return true;
            }
            if (ill11II1Il1IIlI1Il.keyPressed(n, n2, n3)) {
                return true;
            }
        }
        return super.keyPressed(n, n2, n3);
    }

    @Override
    public void close() {
        this.releasePreview();
    }

    private Color phaseColor(String string, ZenithStyle zenithStyle) {
        BotClient botClient = HeadlessBots.get(string);
        BotPhase botPhase = botClient == null ? BotPhase.DISCONNECTED : botClient.getPhase();
        return switch (botPhase) {
            case BotPhase.PLAY -> zenithStyle.getFriendColor().lI11lIl11Il11111llll();
            case BotPhase.DISCONNECTED -> zenithStyle.getTextTertiary().lI11lIl11Il11111llll();
            default -> zenithStyle.getPrimaryColor().lI11lIl11Il11111llll();
        };
    }

    private void headerTitle(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, float f, float f2, float f3, float f4, ZenithStyle zenithStyle) {
    }

    private void setProxyMode(boolean bl) {
        if (this.proxyMode == bl) {
            return;
        }
        this.proxyMode = bl;
        if (this.addressInput != null) {
            this.addressInput.I1lIl1II11ll111l1lI1Il(false);
        }
        if (this.proxyInput != null) {
            this.proxyInput.I1lIl1II11ll111l1lI1Il(false);
        }
        this.resetScroll();
        this.invalidate();
    }

    private void buildProxyBar() {
        this.custom(48.0f, (ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3, f4, zenithStyle) -> {
            this.ensureProxyInput();
            float f5 = f2 + 3.0f;
            this.drawInput(ilIlll1llI1I11l11l111I1l1, this.proxyInput, MenuGlyph.NETWORK, f, f5, f3, f4, zenithStyle);
            float f6 = f5 + 18.0f + 5.0f;
            float f7 = f3 - 16.0f;
            float f8 = (f7 - (float)GuiStyle.PADDING.intValue()) / 2.0f;
            float f9 = f + 8.0f;
            float f10 = f9 + f8 + (float)GuiStyle.PADDING.intValue();
            this.distributeBounds = new MojangApi(f9, f6, f8, 16.0f);
            this.recheckBounds = new MojangApi(f10, f6, f8, 16.0f);
            int n3 = HeadlessBots.getProxyPool().size();
            int n4 = BotsToolPanel.botsWithoutProxy();
            this.drawChip(ilIlll1llI1I11l11l111I1l1, n, n2, this.distributeBounds, BotsToolPanel.t("gui.tools.bots.proxy.distribute"), String.valueOf(n4), zenithStyle.getPrimaryColor().lI11lIl11Il11111llll(), n3 > 0 && n4 > 0, f4, zenithStyle, BotsToolPanel.glyphIcon(MenuGlyph.RANDOM));
            this.drawChip(ilIlll1llI1I11l11l111I1l1, n, n2, this.recheckBounds, BotsToolPanel.t("gui.tools.bots.proxy.recheck"), String.valueOf(n3), zenithStyle.getTextEnable().lI11lIl11Il11111llll(), n3 > 0, f4, zenithStyle, BotsToolPanel.glyphIcon(MenuGlyph.RESET));
            if (!this.insideMain(n, n2)) {
                return;
            }
            if (this.distributeBounds.contains(n, n2)) {
                HoverInfo.request(BotsToolPanel.t("gui.tools.bots.proxy.distribute"), BotsToolPanel.t("gui.tools.bots.proxy.distribute.desc"));
            } else if (this.recheckBounds.contains(n, n2)) {
                HoverInfo.request(BotsToolPanel.t("gui.tools.bots.proxy.recheck"), BotsToolPanel.t("gui.tools.bots.proxy.recheck.desc"));
            } else if (new MojangApi(f, f5, f3, 18.0f).contains(n, n2)) {
                HoverInfo.request(BotsToolPanel.t("gui.tools.bots.mode.proxies"), BotsToolPanel.t("gui.tools.bots.proxy.input.desc"));
            }
        });
    }

    private boolean insideMain(double range, double d2) {
        MojangApi l11lIlIIll1III12 = this.mainViewport();
        return l11lIlIIll1III12 == null || l11lIlIIll1III12.contains(range, d2);
    }

    private CardAnimations animations(String string2) {
        return this.cardAnimations.computeIfAbsent(string2.toLowerCase(Locale.ROOT), string -> new CardAnimations());
    }

    private void buildProxyList() {
        List<String> list = HeadlessBots.getProxyPool();
        this.custom(16.0f, (ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3, f4, zenithStyle) -> {
            Font font = Fonts.NEW_MEDIUM.getFont(4.0f);
            float f5 = f2 + (16.0f - font.height()) / 2.0f + 2.0f;
            ilIlll1llI1I11l11l111I1l1.drawText(font, HoverInfo.spaced(BotsToolPanel.t("gui.tools.bots.caption.pool").toUpperCase(Locale.ROOT)), f + 8.0f, f5, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
            int n3 = 0;
            for (String string : list) {
                if (HeadlessBots.getProxyPing(string).status() != HeadlessBots.ProxyPingStatus.OK) continue;
                ++n3;
            }
            String string = n3 + " / " + list.size() + " " + BotsToolPanel.t("gui.tools.bots.proxy.alive");
            ilIlll1llI1I11l11l111I1l1.drawText(font, string, f + f3 - 8.0f - font.width(string), f5, (n3 > 0 ? zenithStyle.getFriendColor() : zenithStyle.getTextTertiary()).lI11lIl11Il11111llll().I1lllIIlIlll(f4));
        });
        String string = this.searchQuery();
        int n3 = 0;
        for (String string2 : list) {
            if (!string.isEmpty() && !string2.toLowerCase(Locale.ROOT).contains(string)) continue;
            this.buildProxyRow(string2);
            ++n3;
        }
        if (n3 == 0) {
            String string3 = BotsToolPanel.t(list.isEmpty() ? "gui.tools.bots.proxy.empty" : "gui.tools.bots.notFound");
            this.custom(44.0f, (ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3, f4, zenithStyle) -> this.drawHint(ilIlll1llI1I11l11l111I1l1, f, f2 + 8.0f, f3, string3, f4, zenithStyle));
        }
    }

    private MojangApi addButtonBounds(float f, float f2, float f3, float f4) {
        return new MojangApi(f + f3 - 8.0f - f4, f2, f4, 18.0f);
    }

    private static /* synthetic */ void lambda$buildProxyList$12() {
    }

    @Override
    protected void build() {
        List<String> list = HeadlessBots.allNames();
        if (this.selected != null && list.stream().noneMatch(string -> string.equalsIgnoreCase(this.selected))) {
            this.selected = null;
        }
        if (this.selected == null && !list.isEmpty()) {
            this.selected = list.getFirst();
        }
        this.pruneCardAnimations(list);
        if (this.proxyMode) {
            this.buildProxyBar();
            this.buildProxyList();
            this.gap(GuiStyle.PADDING.intValue());
            this.buildAside();
            return;
        }
        this.buildServerBar();
        String string2 = this.searchQuery();
        ArrayList<String> arrayList = new ArrayList<String>();
        for (String string3 : list) {
            if (!string2.isEmpty() && !string3.toLowerCase(Locale.ROOT).contains(string2)) continue;
            arrayList.add(string3);
        }
        this.buildListCaption(list.size());
        if (arrayList.isEmpty()) {
            boolean bl;
            boolean bl2 = bl = !list.isEmpty();
            if (bl) {
                this.custom(44.0f, (ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3, f4, zenithStyle) -> this.drawHint(ilIlll1llI1I11l11l111I1l1, f, f2 + 8.0f, f3, BotsToolPanel.t("gui.tools.bots.notFound"), f4, zenithStyle));
            } else {
                this.custom(217.0f, this::renderEmptyList);
            }
        } else {
            for (String string3 : arrayList) {
                this.buildBotCard(string3);
            }
        }
        this.gap(GuiStyle.PADDING.intValue());
        this.buildAside();
    }

    private void buildAside() {
        String string;
        this.previewOwner = string = this.selected;
        if (string == null) {
            this.asideCustom(98.0f, (ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3, f4, zenithStyle) -> this.renderPreviewFrame(ilIlll1llI1I11l11l111I1l1, null, n, n2, f, f2, f3, f4, zenithStyle));
            this.asideCustom(32.0f, (ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3, f4, zenithStyle) -> {
                float f5 = f3 - 16.0f;
                float f6 = f5 - 30.0f - (float)GuiStyle.PADDING.intValue();
                ToolTab.skeleton(ilIlll1llI1I11l11l111I1l1, zenithStyle, f + 8.0f, f2 + 3.0f, f6, 26.0f, 0, f4);
                ToolTab.skeleton(ilIlll1llI1I11l11l111I1l1, zenithStyle, f + 8.0f + f6 + (float)GuiStyle.PADDING.intValue(), f2 + 3.0f, 30.0f, 26.0f, 1, f4);
            });
            this.asideCaption("gui.tools.bots.caption.state");
            this.asideCustom(22.0f, (ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3, f4, zenithStyle) -> {
                float f5 = f3 - 16.0f;
                float f6 = (f5 - 6.0f) / 2.0f;
                ToolTab.skeleton(ilIlll1llI1I11l11l111I1l1, zenithStyle, f + 8.0f, f2 + 6.0f, f6, 4.0f, 2, f4);
                ToolTab.skeleton(ilIlll1llI1I11l11l111I1l1, zenithStyle, f + 8.0f + f6 + 6.0f, f2 + 6.0f, f6, 4.0f, 3, f4);
                ToolTab.skeleton(ilIlll1llI1I11l11l111I1l1, zenithStyle, f + 8.0f, f2 + 14.0f, f5 * 0.4f, 3.0f, 4, f4 * 0.7f);
            });
            this.asideCaption("gui.tools.bots.caption.modules");
            int n4 = 0;
            while (n4 < 4) {
                int n5 = n4++;
                this.asideCustom(16.0f, (ilIlll1llI1I11l11l111I1l1, n2, n3, f, f2, f3, f4, zenithStyle) -> {
                    float f5 = f3 - 16.0f;
                    ToolTab.skeleton(ilIlll1llI1I11l11l111I1l1, zenithStyle, f + 8.0f, f2 + 6.0f, f5 * (0.35f + 0.12f * (float)(n5 % 3)), 4.0f, 5 + n5, f4 * 0.8f);
                    ToolTab.skeleton(ilIlll1llI1I11l11l111I1l1, zenithStyle, f + f3 - 8.0f - 12.0f, f2 + 5.0f, 12.0f, 6.0f, 6 + n5, f4 * 0.8f);
                });
            }
            return;
        }
        if (this.isJoined(string)) {
            this.asideCustom(98.0f, (ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3, f4, zenithStyle) -> this.renderPreviewFrame(ilIlll1llI1I11l11l111I1l1, string, n, n2, f, f2, f3, f4, zenithStyle), () -> this.openPreview(string), null);
        } else {
            this.asideCustom(34.0f, (ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3, f4, zenithStyle) -> this.renderBotHead(ilIlll1llI1I11l11l111I1l1, string, n, n2, f, f2, f3, f4, zenithStyle));
        }
        this.buildActionRow(string);
        if (this.isJoined(string)) {
            this.asideCaption("gui.tools.bots.caption.state");
            this.asideCustom(22.0f, (ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3, f4, zenithStyle) -> this.renderVitals(ilIlll1llI1I11l11l111I1l1, string, n, n2, f, f2, f3, f4, zenithStyle));
            this.asideInfo("gui.tools.bots.pos", () -> {
                BotClient botClient = HeadlessBots.get(string);
                BotPlayer botPlayer = botClient == null ? null : botClient.getPlayer();
                return botPlayer == null ? "\u2014" : (int)botPlayer.getX() + " " + (int)botPlayer.getY() + " " + (int)botPlayer.getZ();
            }, "gui.tools.bots.pos.desc");
        }
        this.asideCaption("gui.tools.bots.caption.modules");
        for (String string2 : BotModuleManager.supportedModuleNames()) {
            this.buildModuleRow(string, string2);
        }
        this.asideCaption("gui.tools.bots.caption.network");
        this.asideCustom(32.0f, (ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3, f4, zenithStyle) -> this.renderProxyState(ilIlll1llI1I11l11l111I1l1, string, n, n2, f, f2, f3, f4, zenithStyle), () -> {
            this.proxyPickerOpen = !this.proxyPickerOpen;
            II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
            this.invalidate();
        }, null);
        if (this.proxyPickerOpen) {
            this.buildProxyChoice(string, null);
            for (String string2 : HeadlessBots.getProxyPool()) {
                this.buildProxyChoice(string, string2);
            }
            this.asideCustom(15.0f, (ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3, f4, zenithStyle) -> this.renderAddProxy(ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3, f4, zenithStyle), () -> {
                this.setProxyMode(true);
                this.ensureProxyInput();
                if (this.nameInput != null) {
                    this.nameInput.I1lIl1II11ll111l1lI1Il(false);
                }
                this.proxyInput.I1lIl1II11ll111l1lI1Il(true);
            }, null);
            this.asideCustom(GuiStyle.PADDING.intValue(), (ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3, f4, zenithStyle) -> {});
        }
        if (HeadlessBots.isOnline(string) && BotsToolPanel.proxyPending(string)) {
            this.asideAction("gui.tools.bots.reconnect", MenuGlyph.RESET, () -> "", () -> this.reconnect(string), "gui.tools.bots.reconnect.desc");
        }
        this.asideInfo("gui.tools.bots.protocol", () -> {
            int n = HeadlessBots.getProtocolVersion(string);
            return n <= 0 ? BotsToolPanel.t("gui.tools.bots.protocol.native") : String.valueOf(n);
        }, "gui.tools.bots.protocol.desc");
        this.asideAction("gui.tools.bots.remove", MenuGlyph.CLOSE, () -> "", () -> {
            HeadlessBots.disconnect(string);
            HeadlessBots.remove(string);
            this.selected = null;
            this.invalidate();
        }, "gui.tools.bots.remove.desc");
    }

    public boolean isLive() {
        for (BotClient botClient : HeadlessBots.all()) {
            if (botClient.getPhase() == BotPhase.DISCONNECTED) continue;
            return true;
        }
        return false;
    }

    @Override
    public boolean charTyped(char c, int n) {
        TextBox ill11II1Il1IIlI1Il = this.focusedInput();
        if (ill11II1Il1IIlI1Il != null && ill11II1Il1IIlI1Il.charTyped(c, n)) {
            return true;
        }
        return super.charTyped(c, n);
    }

    static {
        __avt = BotsToolPanel.__aetherealVaultGate();
        PLAY_ICON = (ilIlll1llI1I11l11l111I1l1, f, f2, i1111IIl1ll1l111lIIl111lIl) -> BotsToolPanel.drawPlay(ilIlll1llI1I11l11l111I1l1, f, f2 - 3.0f, i1111IIl1ll1l111lIIl111lIl);
        STOP_ICON = (ilIlll1llI1I11l11l111I1l1, f, f2, i1111IIl1ll1l111lIIl111lIl) -> BotsToolPanel.drawStop(ilIlll1llI1I11l11l111I1l1, f, f2 - 2.5f, i1111IIl1ll1l111lIIl111lIl);
    }

    @Override
    public void render(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, float f, float f2, float f3) {
        this.powerBounds.clear();
        this.proxyRemoveBounds.clear();
        this.connectAllBounds = null;
        this.disconnectAllBounds = null;
        this.distributeBounds = null;
        this.recheckBounds = null;
        super.render(ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3);
    }

    private void connectAll() {
        String[] stringArray = this.resolveAddress();
        if (stringArray == null) {
            return;
        }
        HeadlessBots.connectAll(HeadlessBots.allNames(), stringArray[0], Integer.parseInt(stringArray[1]));
        this.invalidate();
    }

    @Override
    protected String sectionDescription() {
        return "gui.tools.bots.desc";
    }

    private void addBot() {
        if (this.nameInput == null) {
            return;
        }
        String string = this.nameInput.getText();
        if (string == null || string.isBlank()) {
            return;
        }
        if (!HeadlessBots.isValidName(string)) {
            I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI(BotsToolPanel.t("gui.tools.bots.add.tooLong"));
            return;
        }
        if (!HeadlessBots.add(string.trim())) {
            I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI(BotsToolPanel.t("gui.tools.bots.add.exists"));
            return;
        }
        this.selected = string.trim();
        this.nameInput.setText("");
        this.nameInput.llIl1l1lII1IllIIlI1(0);
        this.invalidate();
        this.scrollToEnd();
    }

    private static int __aetherealVaultGate() {
        return 23070;
    }

    private void renderBotHead(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, String string, int n, int n2, float f, float f2, float f3, float f4, ZenithStyle zenithStyle) {
        float f5 = f + 8.0f;
        float f6 = f2 + 2.0f;
        float f7 = f3 - 16.0f;
        float f8 = 28.0f;
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f5, f6, f7, f8, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(6.0f), zenithStyle.getPanelLeftBackground().lI11lIl11Il11111llll().IlI11I1llI1IIlIIIIlII1l1(190).I1lllIIlIlll(f4));
        float f9 = f8 - 10.0f;
        Identifier identifier = BotAvatarCache.prewarm(string);
        if (identifier != null) {
            IlI111l1l1IlllIIl111I1Il1IIl.II1Il11l111II11IIl(l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl((Matrix3x2fc)ilIlll1llI1I11l11l111I1l1.getMatrices()), identifier, f5 + 5.0f, f6 + 5.0f, f9, f9, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(4.0f), Color.Sa.I1lllIIlIlll(f4));
        } else {
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f5 + 5.0f, f6 + 5.0f, f9, f9, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(4.0f), zenithStyle.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(f4 * 2.0f));
        }
        Font font = Fonts.NEW_MEDIUM.getFont(5.6f);
        Font font2 = Fonts.NEW_REGULAR.getFont(4.6f);
        float f10 = f5 + 5.0f + f9 + 6.0f;
        float f11 = font.height() + 3.0f + font2.height();
        float f12 = f6 + (f8 - f11) / 2.0f;
        ilIlll1llI1I11l11l111I1l1.drawText(font, BotsToolPanel.fit(font, string, f5 + f7 - 5.0f - f10), f10, f12, zenithStyle.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
        String string2 = this.phaseLabel(string);
        String string3 = HeadlessBots.getLastAddress();
        String string4 = string3 == null || string3.isBlank() ? string2 : string2 + " \u00b7 " + string3;
        ilIlll1llI1I11l11l111I1l1.drawText(font2, BotsToolPanel.fit(font2, string4, f5 + f7 - 5.0f - f10), f10, f12 + font.height() + 3.0f, this.phaseColor(string, zenithStyle).I1lllIIlIlll(f4));
        if (this.insideAside(n, n2) && new MojangApi(f5, f6, f7, f8).contains(n, n2)) {
            HoverInfo.request(string, BotsToolPanel.t(this.isOnline(string) ? "gui.tools.bots.hint.wait" : "gui.tools.bots.hint.connect"));
        }
    }

    private void buildServerBar() {
        this.custom(24.0f, (ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3, f4, zenithStyle) -> {
            if (this.addressInput == null) {
                this.addressInput = new TextBox(new Vector2f(0.0f, 0.0f), Fonts.NEW_MEDIUM.getFont(5.0f), BotsToolPanel.t("gui.tools.bots.address.hint"), 64.0f);
                this.addressInput.setText(HeadlessBots.getLastAddress());
                this.addressInput.llIl1l1lII1IllIIlI1(this.addressInput.getText().length());
            }
            float f5 = f2 + 3.0f;
            int n3 = HeadlessBots.allNames().size();
            int n4 = this.onlineCount();
            Font font = Fonts.NEW_MEDIUM.getFont(4.8f);
            float f6 = 22.0f + font.width(String.valueOf(n3));
            float f7 = 22.0f + font.width(String.valueOf(n4));
            float f8 = f6 + (float)GuiStyle.PADDING.intValue() + f7;
            float f9 = f3 - f8 - (float)GuiStyle.PADDING.intValue();
            this.drawInput(ilIlll1llI1I11l11l111I1l1, this.addressInput, MenuGlyph.NETWORK, f, f5, f9, f4, zenithStyle);
            float f10 = f + f3 - 8.0f - f8;
            this.connectAllBounds = new MojangApi(f10, f5, f6, 18.0f);
            this.disconnectAllBounds = new MojangApi(f10 + f6 + (float)GuiStyle.PADDING.intValue(), f5, f7, 18.0f);
            this.drawChip(ilIlll1llI1I11l11l111I1l1, n, n2, this.connectAllBounds, "", String.valueOf(n3), zenithStyle.getPrimaryColor().lI11lIl11Il11111llll(), n3 > 0, f4, zenithStyle, PLAY_ICON);
            this.drawChip(ilIlll1llI1I11l11l111I1l1, n, n2, this.disconnectAllBounds, "", String.valueOf(n4), zenithStyle.getHeartIcon().lI11lIl11Il11111llll(), n4 > 0, f4, zenithStyle, STOP_ICON);
            if (!this.insideMain(n, n2)) {
                return;
            }
            if (this.connectAllBounds.contains(n, n2)) {
                HoverInfo.request(BotsToolPanel.t("gui.tools.bots.connectAll"), BotsToolPanel.t("gui.tools.bots.connectAll.desc"));
            } else if (this.disconnectAllBounds.contains(n, n2)) {
                HoverInfo.request(BotsToolPanel.t("gui.tools.bots.disconnectAll"), BotsToolPanel.t("gui.tools.bots.disconnectAll.desc"));
            } else if (new MojangApi(f, f5, f9, 18.0f).contains(n, n2)) {
                HoverInfo.request(BotsToolPanel.t("gui.tools.bots.caption.server"), BotsToolPanel.t("gui.tools.bots.address.desc"));
            }
        });
    }

    private void drawSwitch(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, float f, float f2, float f3, float f4, boolean bl, float f5, ZenithStyle zenithStyle) {
        ilIlll1llI1I11l11l111I1l1.drawRect(f, f2, f3, f4, zenithStyle.getFieldSurfaceBackground().lI11lIl11Il11111llll().I1lllIIlIlll(f5 * 3.0f));
        ilIlll1llI1I11l11l111I1l1.drawRoundedBorder(f, f2, f3, f4, 0.1f, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RO, zenithStyle.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(f5 * 4.0f));
        float f6 = 3.0f;
        float f7 = bl ? f + f3 - f6 - 1.0f : f + 1.0f;
        ilIlll1llI1I11l11l111I1l1.drawRect(f7, f2 + 1.0f, f6, f4 - 2.0f, (bl ? zenithStyle.getPrimaryColor() : zenithStyle.getTextTertiary()).lI11lIl11Il11111llll().I1lllIIlIlll(f5));
    }

    private static void drawChevron(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, float f, float f2, float f3, Color i1111IIl1ll1l111lIIl111lIl) {
        float f4 = 3.2f;
        ilIlll1llI1I11l11l111I1l1.pushMatrix();
        ilIlll1llI1I11l11l111I1l1.getMatrices().translate(f + 2.5f, f2);
        ilIlll1llI1I11l11l111I1l1.getMatrices().rotate((float)(Math.PI * (double)f3));
        for (int i = -1; i <= 1; i += 2) {
            ilIlll1llI1I11l11l111I1l1.pushMatrix();
            ilIlll1llI1I11l11l111I1l1.getMatrices().rotate((float)Math.toRadians(45 * i));
            ilIlll1llI1I11l11l111I1l1.drawRect(-0.5f, -f4 + 0.6f, 1.0f, f4, i1111IIl1ll1l111lIIl111lIl);
            ilIlll1llI1I11l11l111I1l1.popMatrix();
        }
        ilIlll1llI1I11l11l111I1l1.popMatrix();
    }

    private void renderProxyState(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, String string, int n, int n2, float f, float f2, float f3, float f4, ZenithStyle zenithStyle) {
        Color i1111IIl1ll1l111lIIl111lIl;
        String string2;
        String string3 = HeadlessBots.getProxy(string);
        boolean bl = string3 == null || string3.isBlank();
        MojangApi l11lIlIIll1III12 = new MojangApi(f + 8.0f, f2 + 2.0f, f3 - 16.0f, 28.0f);
        boolean bl2 = this.insideAside(n, n2) && l11lIlIIll1III12.contains(n, n2);
        float f5 = this.proxyPlateHover.II1Il11l111II11IIl(bl2 ? 1.0f : 0.0f);
        float f6 = this.proxyPlateOpen.II1Il11l111II11IIl(this.proxyPickerOpen ? 1.0f : 0.0f);
        org.zenith.utility.render.display.base.II1Il11l111II11IIl iI1Il11l111II11IIl = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(5.0f);
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(l11lIlIIll1III12.WeatherRenderer(), l11lIlIIll1III12.WeatherPresets(), l11lIlIIll1III12.width(), l11lIlIIll1III12.height(), iI1Il11l111II11IIl, zenithStyle.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(f4 * (0.7f + 0.5f * f5 + 0.3f * f6)));
        if (f6 > 0.002f) {
            ilIlll1llI1I11l11l111I1l1.drawRoundedBorder(l11lIlIIll1III12.WeatherRenderer(), l11lIlIIll1III12.WeatherPresets(), l11lIlIIll1III12.width(), l11lIlIIll1III12.height(), 0.15f, iI1Il11l111II11IIl, zenithStyle.getPrimaryColor().lI11lIl11Il11111llll().CosmeticsCatalog(0.3f * f6).I1lllIIlIlll(f4));
        }
        Font font = Fonts.NEW_MEDIUM.getFont(5.0f);
        Font font2 = Fonts.NEW_REGULAR.getFont(4.4f);
        String string4 = BotsToolPanel.t("gui.tools.bots.proxy");
        MenuGlyph.NETWORK.draw(ilIlll1llI1I11l11l111I1l1, l11lIlIIll1III12.WeatherRenderer() + 6.0f, l11lIlIIll1III12.WeatherPresets() + (l11lIlIIll1III12.height() - 6.0f) / 2.0f, (bl ? zenithStyle.getTextTertiary() : zenithStyle.getTextSecondary()).lI11lIl11Il11111llll().I1lllIIlIlll(f4));
        float f7 = l11lIlIIll1III12.WeatherRenderer() + 6.0f + 6.0f + 5.0f;
        float f8 = l11lIlIIll1III12.WeatherRenderer() + l11lIlIIll1III12.width() - 10.0f;
        float f9 = f8 - 4.0f - f7;
        String string5 = bl ? BotsToolPanel.t("gui.tools.bots.proxy.none") : HeadlessBots.proxyLabel(string3);
        float f10 = font.height() + 3.0f + font2.height();
        float f11 = l11lIlIIll1III12.WeatherPresets() + (l11lIlIIll1III12.height() - f10) / 2.0f;
        ilIlll1llI1I11l11l111I1l1.drawText(font, BotsToolPanel.fit(font, string5, f9), f7, f11, (bl ? zenithStyle.getTextSecondary() : zenithStyle.getTextEnable()).lI11lIl11Il11111llll().I1lllIIlIlll(f4));
        BotsToolPanel.drawChevron(ilIlll1llI1I11l11l111I1l1, f8, l11lIlIIll1III12.WeatherPresets() + l11lIlIIll1III12.height() / 2.0f, f6, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().IllI1l1l1(zenithStyle.getTextEnable().lI11lIl11Il11111llll(), Math.max(f5, f6)).I1lllIIlIlll(f4));
        if (HeadlessBots.isOnline(string) && BotsToolPanel.proxyPending(string)) {
            string2 = BotsToolPanel.t("gui.tools.bots.proxy.state.pending");
            i1111IIl1ll1l111lIIl111lIl = ToolTab.WARN;
        } else if (bl) {
            string2 = BotsToolPanel.t("gui.tools.bots.proxy.state.direct");
            i1111IIl1ll1l111lIIl111lIl = zenithStyle.getTextTertiary().lI11lIl11Il11111llll();
        } else {
            HeadlessBots.ProxyPingSnapshot proxyPingSnapshot = HeadlessBots.getProxyPing(string3);
            i1111IIl1ll1l111lIIl111lIl = BotsToolPanel.pingColor(proxyPingSnapshot, zenithStyle);
            string2 = switch (proxyPingSnapshot.status()) {
                default -> throw new MatchException(null, null);
                case HeadlessBots.ProxyPingStatus.OK -> String.format(Locale.ROOT, BotsToolPanel.t("gui.tools.bots.proxy.state.ok"), proxyPingSnapshot.label());
                case HeadlessBots.ProxyPingStatus.FAILED -> BotsToolPanel.t("gui.tools.bots.proxy.state.failed");
                case HeadlessBots.ProxyPingStatus.CHECKING, HeadlessBots.ProxyPingStatus.UNKNOWN -> BotsToolPanel.t("gui.tools.bots.proxy.state.checking");
            };
        }
        float f12 = f11 + font.height() + 3.0f;
        float f13 = 3.0f;
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f7, f12 + (font2.height() - f13) / 2.0f, f13, f13, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(f13 / 2.0f), i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll(f4));
        ilIlll1llI1I11l11l111I1l1.drawText(font2, BotsToolPanel.fit(font2, string2, f9 - f13 - 4.0f), f7 + f13 + 4.0f, f12, i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll(f4 * 0.9f));
        if (bl2) {
            HoverInfo.request(string4, BotsToolPanel.t("gui.tools.bots.proxy.desc"));
        }
    }

    private void openControl(String string) {
        this.releasePreview();
        GC.setScreen(new BotControlScreen(string, true));
    }

    @Override
    public boolean onMouseClicked(double range, double d2, ll1111Il1l1l1lII111 ll1111Il1l1l1lII1112) {
        Iterator<Map.Entry<String, MojangApi>> iterator2;
        this.lastClickX = range;
        this.lastClickY = d2;
        if (ll1111Il1l1l1lII1112 == ll1111Il1l1l1lII111.vZ && this.insideMain(range, d2)) {
            if (this.distributeBounds != null && this.distributeBounds.contains(range, d2)) {
                this.distributeProxies();
                II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
                return true;
            }
            if (this.recheckBounds != null && this.recheckBounds.contains(range, d2)) {
                HeadlessBots.recheckProxies();
                II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
                return true;
            }
            for (Map.Entry<String, MojangApi> entry : this.proxyRemoveBounds.entrySet()) {
                if (!((MojangApi)entry.getValue()).contains(range, d2)) continue;
                HeadlessBots.removeProxy((String)entry.getKey());
                II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
                this.invalidate();
                return true;
            }
            if (this.connectAllBounds != null && this.connectAllBounds.contains(range, d2)) {
                this.connectAll();
                II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
                return true;
            }
            if (this.disconnectAllBounds != null && this.disconnectAllBounds.contains(range, d2)) {
                HeadlessBots.disconnectAll();
                II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
                this.invalidate();
                return true;
            }
            iterator2 = this.powerBounds.entrySet().iterator();
            while (iterator2.hasNext()) {
                Map.Entry<String, MojangApi> entry;
                entry = iterator2.next();
                if (!entry.getValue().contains(range, d2)) continue;
                this.toggleConnection(entry.getKey());
                II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
                this.invalidate();
                return true;
            }
        }
        Iterator<Map.Entry<String, MojangApi>> iterator3 = iterator2 = this.proxyMode ? this.proxyInput : this.addressInput;
        if (iterator2 != null && this.insideMain(range, d2) && ((TextBox)((Object)iterator2)).onMouseClicked(range, d2, ll1111Il1l1l1lII1112)) {
            if (this.nameInput != null) {
                this.nameInput.I1lIl1II11ll111l1lI1Il(false);
            }
            return true;
        }
        return super.onMouseClicked(range, d2, ll1111Il1l1l1lII1112);
    }

    private void pruneCardAnimations(List<String> list) {
        HashSet<String> hashSet = new HashSet<String>();
        for (String string : list) {
            hashSet.add(string.toLowerCase(Locale.ROOT));
        }
        this.cardAnimations.keySet().retainAll(hashSet);
    }

    private TextBox focusedInput() {
        if (this.nameInput != null && this.nameInput.isSelected()) {
            return this.nameInput;
        }
        if (this.addressInput != null && this.addressInput.isSelected()) {
            return this.addressInput;
        }
        if (this.proxyInput != null && this.proxyInput.isSelected()) {
            return this.proxyInput;
        }
        return null;
    }

    private void drawPowerButton(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, MojangApi l11lIlIIll1III12, boolean bl, float f, float f2, ZenithStyle zenithStyle) {
        Color i1111IIl1ll1l111lIIl111lIl = bl ? zenithStyle.getHeartIcon().lI11lIl11Il11111llll() : zenithStyle.getPrimaryColor().lI11lIl11Il11111llll();
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(l11lIlIIll1III12.WeatherRenderer(), l11lIlIIll1III12.WeatherPresets(), l11lIlIIll1III12.width(), l11lIlIIll1III12.height(), org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(l11lIlIIll1III12.height() / 2.0f), i1111IIl1ll1l111lIIl111lIl.IlI11I1llI1IIlIIIIlII1l1((int)(26.0f + 40.0f * f)).I1lllIIlIlll(f2));
        Color i1111IIl1ll1l111lIIl111lIl2 = i1111IIl1ll1l111lIIl111lIl.IlI11I1llI1IIlIIIIlII1l1((int)(170.0f + 85.0f * f)).I1lllIIlIlll(f2);
        if (bl) {
            BotsToolPanel.drawStop(ilIlll1llI1I11l11l111I1l1, l11lIlIIll1III12.WeatherRenderer() + (l11lIlIIll1III12.width() - 5.0f) / 2.0f, l11lIlIIll1III12.WeatherPresets() + (l11lIlIIll1III12.height() - 5.0f) / 2.0f, i1111IIl1ll1l111lIIl111lIl2);
        } else {
            BotsToolPanel.drawPlay(ilIlll1llI1I11l11l111I1l1, l11lIlIIll1III12.WeatherRenderer() + (l11lIlIIll1III12.width() - 3.0f) / 2.0f + 0.5f, l11lIlIIll1III12.WeatherPresets() + (l11lIlIIll1III12.height() - 6.0f) / 2.0f, i1111IIl1ll1l111lIIl111lIl2);
        }
    }

    private void submitProxyInput() {
        if (this.proxyInput == null || this.proxyInput.getText().isBlank()) {
            return;
        }
        int[] nArray = HeadlessBots.addProxies(this.proxyInput.getText());
        if (nArray[0] > 0) {
            I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III(String.format(Locale.ROOT, BotsToolPanel.t("gui.tools.bots.proxy.added"), nArray[0]));
        } else if (nArray[1] == 0) {
            I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI(BotsToolPanel.t("gui.tools.bots.proxy.duplicate"));
        }
        if (nArray[1] > 0) {
            I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI(String.format(Locale.ROOT, BotsToolPanel.t("gui.tools.bots.proxy.invalid"), nArray[1]));
        }
        this.proxyInput.setText("");
        this.proxyInput.llIl1l1lII1IllIIlI1(0);
        this.invalidate();
    }

    private void assignProxyToSelected(String string) {
        if (this.selected == null) {
            I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI(BotsToolPanel.t("gui.tools.bots.proxy.row.noBot"));
            return;
        }
        HeadlessBots.setProxy(this.selected, string);
        II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
        this.invalidate();
    }

    private void buildActionRow(String string) {
        this.asideCustom(32.0f, (ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3, f4, zenithStyle) -> {
            MojangApi l11lIlIIll1III12;
            float f5 = f2 + 3.0f;
            float f6 = f3 - 16.0f;
            float f7 = f6 - 30.0f - (float)GuiStyle.PADDING.intValue();
            MojangApi l11lIlIIll1III13 = new MojangApi(f + 8.0f, f5, f7, 26.0f);
            this.asideViewBounds = l11lIlIIll1III12 = new MojangApi(f + 8.0f + f7 + (float)GuiStyle.PADDING.intValue(), f5, 30.0f, 26.0f);
            boolean bl = this.insideAside(n, n2);
            boolean bl2 = this.isOnline(string);
            boolean bl3 = bl && l11lIlIIll1III13.contains(n, n2);
            boolean bl4 = bl && l11lIlIIll1III12.contains(n, n2);
            Color i1111IIl1ll1l111lIIl111lIl = bl2 ? zenithStyle.getHeartIcon().lI11lIl11Il11111llll() : zenithStyle.getPrimaryColor().lI11lIl11Il11111llll();
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(l11lIlIIll1III13.WeatherRenderer(), l11lIlIIll1III13.WeatherPresets(), l11lIlIIll1III13.width(), l11lIlIIll1III13.height(), org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(6.0f), i1111IIl1ll1l111lIIl111lIl.IlI11I1llI1IIlIIIIlII1l1(bl3 ? 62 : 34).I1lllIIlIlll(f4));
            Font font = Fonts.NEW_MEDIUM.getFont(5.4f);
            String string2 = BotsToolPanel.t(bl2 ? "gui.tools.bots.disconnect" : "gui.tools.bots.connect");
            float f8 = font.width(string2);
            float f9 = l11lIlIIll1III13.WeatherRenderer() + (l11lIlIIll1III13.width() - f8 - 9.0f) / 2.0f;
            Color i1111IIl1ll1l111lIIl111lIl2 = i1111IIl1ll1l111lIIl111lIl.IlI11I1llI1IIlIIIIlII1l1(bl3 ? 255 : 225).I1lllIIlIlll(f4);
            if (bl2) {
                BotsToolPanel.drawStop(ilIlll1llI1I11l11l111I1l1, f9, l11lIlIIll1III13.WeatherPresets() + (l11lIlIIll1III13.height() - 5.0f) / 2.0f, i1111IIl1ll1l111lIIl111lIl2);
            } else {
                BotsToolPanel.drawPlay(ilIlll1llI1I11l11l111I1l1, f9 + 1.0f, l11lIlIIll1III13.WeatherPresets() + (l11lIlIIll1III13.height() - 6.0f) / 2.0f, i1111IIl1ll1l111lIIl111lIl2);
            }
            ilIlll1llI1I11l11l111I1l1.drawText(font, string2, f9 + 9.0f, l11lIlIIll1III13.WeatherPresets() + (l11lIlIIll1III13.height() - font.height()) / 2.0f, i1111IIl1ll1l111lIIl111lIl2);
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(l11lIlIIll1III12.WeatherRenderer(), l11lIlIIll1III12.WeatherPresets(), l11lIlIIll1III12.width(), l11lIlIIll1III12.height(), org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(6.0f), zenithStyle.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(f4 * (bl4 ? 1.7f : 1.0f)));
            MenuGlyph.WORLD.draw(ilIlll1llI1I11l11l111I1l1, l11lIlIIll1III12.WeatherRenderer() + (l11lIlIIll1III12.width() - 6.0f) / 2.0f, l11lIlIIll1III12.WeatherPresets() + (l11lIlIIll1III12.height() - 6.0f) / 2.0f, (bl4 ? zenithStyle.getTextEnable() : zenithStyle.getTextSecondary()).lI11lIl11Il11111llll().I1lllIIlIlll(f4));
            if (bl3) {
                HoverInfo.request(string2, BotsToolPanel.t(bl2 ? "gui.tools.bots.disconnect.desc" : "gui.tools.bots.connect.desc"));
            } else if (bl4) {
                HoverInfo.request(BotsToolPanel.t("gui.tools.bots.view"), BotsToolPanel.t("gui.tools.bots.view.desc"));
            }
        }, () -> {
            if (this.asideViewBounds != null && this.asideViewBounds.contains(this.lastClickX, this.lastClickY)) {
                this.openControl(string);
                return;
            }
            this.toggleConnection(string);
            this.invalidate();
        }, null);
    }

    private int onlineCount() {
        int n = 0;
        for (BotClient botClient : HeadlessBots.all()) {
            if (botClient.getPhase() == BotPhase.DISCONNECTED) continue;
            ++n;
        }
        return n;
    }

    private static Color pingColor(HeadlessBots.ProxyPingSnapshot proxyPingSnapshot, ZenithStyle zenithStyle) {
        return switch (proxyPingSnapshot.status()) {
            default -> throw new MatchException(null, null);
            case HeadlessBots.ProxyPingStatus.OK -> {
                if (proxyPingSnapshot.latencyMs() >= 300) {
                    yield ToolTab.WARN;
                }
                yield zenithStyle.getFriendColor().lI11lIl11Il11111llll();
            }
            case HeadlessBots.ProxyPingStatus.FAILED -> ToolTab.DANGER;
            case HeadlessBots.ProxyPingStatus.CHECKING, HeadlessBots.ProxyPingStatus.UNKNOWN -> zenithStyle.getTextTertiary().lI11lIl11Il11111llll();
        };
    }

    private String[] resolveAddress() {
        String string;
        String string2 = string = this.addressInput == null ? HeadlessBots.getLastAddress() : this.addressInput.getText();
        if (string == null || string.isBlank()) {
            I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI(BotsToolPanel.t("gui.tools.bots.address.missing"));
            return null;
        }
        int n = (string = string.trim()).lastIndexOf(58);
        if (n < 0) {
            return new String[]{string, String.valueOf(25565)};
        }
        String string3 = string.substring(0, n);
        String string4 = string.substring(n + 1);
        try {
            int n2 = Integer.parseInt(string4);
            if (n2 <= 0 || n2 > 65535) {
                throw new NumberFormatException(string4);
            }
            return new String[]{string3, String.valueOf(n2)};
        }
        catch (NumberFormatException numberFormatException) {
            I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI(BotsToolPanel.t("gui.tools.bots.address.badPort"));
            return null;
        }
    }

    private boolean isOnline(String string) {
        BotClient botClient = HeadlessBots.get(string);
        return botClient != null && botClient.getPhase() != BotPhase.DISCONNECTED;
    }

    private void drawChip(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, int n, int n2, MojangApi l11lIlIIll1III12, String string, String string2, Color i1111IIl1ll1l111lIIl111lIl, boolean bl, float f, ZenithStyle zenithStyle, ChipIcon chipIcon) {
        boolean bl2 = bl && l11lIlIIll1III12.contains(n, n2) && this.insideMain(n, n2);
        Color i1111IIl1ll1l111lIIl111lIl2 = bl ? i1111IIl1ll1l111lIIl111lIl : zenithStyle.getTextTertiary().lI11lIl11Il11111llll();
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(l11lIlIIll1III12.WeatherRenderer(), l11lIlIIll1III12.WeatherPresets(), l11lIlIIll1III12.width(), l11lIlIIll1III12.height(), org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(l11lIlIIll1III12.height() / 2.0f), i1111IIl1ll1l111lIIl111lIl2.IlI11I1llI1IIlIIIIlII1l1(bl2 ? 46 : 24).I1lllIIlIlll(f));
        Font font = Fonts.NEW_MEDIUM.getFont(4.8f);
        float f2 = l11lIlIIll1III12.WeatherRenderer() + 7.0f;
        float f3 = l11lIlIIll1III12.WeatherPresets() + l11lIlIIll1III12.height() / 2.0f;
        Color i1111IIl1ll1l111lIIl111lIl3 = i1111IIl1ll1l111lIIl111lIl2.IlI11I1llI1IIlIIIIlII1l1(bl ? (bl2 ? 255 : 220) : 130).I1lllIIlIlll(f);
        chipIcon.draw(ilIlll1llI1I11l11l111I1l1, f2, f3, i1111IIl1ll1l111lIIl111lIl3);
        float f4 = f2 + 8.0f;
        float f5 = font.width(string2);
        float f6 = l11lIlIIll1III12.WeatherRenderer() + l11lIlIIll1III12.width() - 7.0f - f5 - 4.0f - f4;
        ilIlll1llI1I11l11l111I1l1.drawText(font, BotsToolPanel.fit(font, string, f6), f4, f3 - font.height() / 2.0f, i1111IIl1ll1l111lIIl111lIl3);
        ilIlll1llI1I11l11l111I1l1.drawText(font, string2, l11lIlIIll1III12.WeatherRenderer() + l11lIlIIll1III12.width() - 7.0f - f5, f3 - font.height() / 2.0f, i1111IIl1ll1l111lIIl111lIl3.I1lllIIlIlll(0.7f));
    }

    private void ensureProxyInput() {
        if (this.proxyInput == null) {
            this.proxyInput = new TextBox(new Vector2f(0.0f, 0.0f), Fonts.NEW_MEDIUM.getFont(5.0f), BotsToolPanel.t("gui.tools.bots.proxy.input.hint"), 64.0f);
            this.proxyInput.setMaxLength(16384);
        }
    }

    @Override
    protected float asideWidth() {
        return 172.0f;
    }

    private static ChipIcon glyphIcon(MenuGlyph menuGlyph) {
        return (ilIlll1llI1I11l11l111I1l1, f, f2, i1111IIl1ll1l111lIIl111lIl) -> menuGlyph.draw(ilIlll1llI1I11l11l111I1l1, f - 1.5f, f2 - 3.0f, i1111IIl1ll1l111lIIl111lIl);
    }

    private boolean isJoined(String string) {
        BotClient botClient = HeadlessBots.get(string);
        return botClient != null && botClient.isJoined();
    }

    private String moduleDescription(String string) {
        String string2 = BotModuleManager.supportedModuleDescription(string);
        return string2 == null || string2.isBlank() ? BotsToolPanel.t("gui.tools.bots.module.desc") : string2;
    }

    private static String displayModuleName(String string) {
        return string.startsWith("Bot") && string.length() > 3 ? string.substring(3) : string;
    }

    private void toggleConnection(String string) {
        BotClient botClient = HeadlessBots.get(string);
        if (botClient != null && botClient.getPhase() != BotPhase.DISCONNECTED) {
            HeadlessBots.disconnect(string);
            return;
        }
        String[] stringArray = this.resolveAddress();
        if (stringArray == null) {
            return;
        }
        HeadlessBots.connect(string, stringArray[0], Integer.parseInt(stringArray[1]));
    }

    private boolean isModuleEnabled(String string, String string2) {
        BotModule botModule;
        BotClient botClient = HeadlessBots.get(string);
        if (botClient != null && (botModule = botClient.getModules().getModule(string2)) != null) {
            return botModule.isEnabled();
        }
        return HeadlessBots.isModuleEnabledInProfile(string, string2);
    }

    private void renderEmptyPreview(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, float f, float f2, float f3, float f4, float f5, ZenithStyle zenithStyle) {
        float f6;
        float[][] fArrayArray;
        Color i1111IIl1ll1l111lIIl111lIl = zenithStyle.getPrimaryColor().lI11lIl11Il11111llll();
        float f7 = (float)(System.currentTimeMillis() % 2600L) / 2600.0f;
        float f8 = f2 + 4.0f + (f4 - 8.0f) * f7;
        float f9 = (float)Math.sin((double)f7 * Math.PI);
        ilIlll1llI1I11l11l111I1l1.drawRect(f + 6.0f, f8, f3 - 12.0f, 0.6f, i1111IIl1ll1l111lIIl111lIl.CosmeticsCatalog(0.35f * f9).I1lllIIlIlll(f5));
        ilIlll1llI1I11l11l111I1l1.drawRect(f + 6.0f, f8 - 6.0f, f3 - 12.0f, 6.0f, i1111IIl1ll1l111lIIl111lIl.CosmeticsCatalog(0.04f * f9).I1lllIIlIlll(f5));
        float f10 = 7.0f;
        Color i1111IIl1ll1l111lIIl111lIl2 = zenithStyle.getTextTertiary().lI11lIl11Il11111llll().CosmeticsCatalog(0.5f).I1lllIIlIlll(f5);
        for (float[] fArray : fArrayArray = new float[][]{{f + 6.0f, f2 + 6.0f, 1.0f, 1.0f}, {f + f3 - 6.0f, f2 + 6.0f, -1.0f, 1.0f}, {f + 6.0f, f2 + f4 - 6.0f, 1.0f, -1.0f}, {f + f3 - 6.0f, f2 + f4 - 6.0f, -1.0f, -1.0f}}) {
            float f11 = fArray[2] > 0.0f ? fArray[0] : fArray[0] - f10;
            float f12 = fArray[3] > 0.0f ? fArray[1] : fArray[1] - 0.6f;
            ilIlll1llI1I11l11l111I1l1.drawRect(f11, f12, f10, 0.6f, i1111IIl1ll1l111lIIl111lIl2);
            float f13 = fArray[2] > 0.0f ? fArray[0] : fArray[0] - 0.6f;
            f6 = fArray[3] > 0.0f ? fArray[1] : fArray[1] - f10;
            ilIlll1llI1I11l11l111I1l1.drawRect(f13, f6, 0.6f, f10, i1111IIl1ll1l111lIIl111lIl2);
        }
        float f14 = 26.0f;
        float f15 = (float)Math.sin((double)System.currentTimeMillis() / 650.0) * 1.3f;
        float f16 = f + (f3 - f14) / 2.0f;
        float f17 = f2 + f4 / 2.0f - f14 / 2.0f - 10.0f + f15;
        ToolTab.tile(ilIlll1llI1I11l11l111I1l1, zenithStyle, f16, f17, f14, i1111IIl1ll1l111lIIl111lIl, 0.55f, f5);
        ToolTab.bigGlyph(ilIlll1llI1I11l11l111I1l1, MenuGlyph.BOTS, f16 + f14 / 2.0f, f17 + f14 / 2.0f, 2.0f, i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll(f5));
        Font font = Fonts.NEW_MEDIUM.getFont(5.2f);
        Font font2 = Fonts.NEW_REGULAR.getFont(4.3f);
        String string = BotsToolPanel.t("gui.tools.bots.preview.title");
        f6 = f17 + f14 + 7.0f - f15;
        ilIlll1llI1I11l11l111I1l1.drawText(font, string, f + (f3 - font.width(string)) / 2.0f, f6, zenithStyle.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(f5));
        f6 += font.height() + 3.0f;
        for (String string2 : BotsToolPanel.wrapText(BotsToolPanel.t("gui.tools.bots.preview.hint"), font2, f3 - 24.0f, 2)) {
            ilIlll1llI1I11l11l111I1l1.drawText(font2, string2, f + (f3 - font2.width(string2)) / 2.0f, f6, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f5));
            f6 += font2.height() + 2.0f;
        }
    }

    private void buildModuleRow(String string, String string2) {
        String string3 = BotsToolPanel.displayModuleName(string2);
        this.asideCustom(16.0f, (ilIlll1llI1I11l11l111I1l1, n, n2, f, f2, f3, f4, zenithStyle) -> {
            boolean bl;
            boolean bl2 = this.isModuleEnabled(string, string2);
            boolean bl3 = bl = this.insideAside(n, n2) && new MojangApi(f, f2, f3, 16.0f).contains(n, n2);
            if (bl) {
                ilIlll1llI1I11l11l111I1l1.drawRect(f, f2, f3, 16.0f, zenithStyle.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(f4 * 0.45f));
                HoverInfo.request(string3, this.moduleDescription(string2));
            }
            Font font = Fonts.NEW_MEDIUM.getFont(5.2f);
            Color i1111IIl1ll1l111lIIl111lIl = (bl2 ? zenithStyle.getTextEnable() : zenithStyle.getTextSecondary()).lI11lIl11Il11111llll().I1lllIIlIlll(f4);
            ilIlll1llI1I11l11l111I1l1.drawText(font, string3, f + 8.0f, f2 + (16.0f - font.height()) / 2.0f, i1111IIl1ll1l111lIIl111lIl);
            float f5 = 9.0f;
            float f6 = 5.0f;
            this.drawSwitch(ilIlll1llI1I11l11l111I1l1, f + f3 - 8.0f - f5, f2 + (16.0f - f6) / 2.0f, f5, f6, bl2, f4, zenithStyle);
        }, () -> {
            HeadlessBots.setModuleEnabled(string, string2, !this.isModuleEnabled(string, string2));
            II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
        }, null);
    }

    private void distributeProxies() {
        int n = HeadlessBots.distributeProxies();
        if (n > 0) {
            I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III(String.format(Locale.ROOT, BotsToolPanel.t("gui.tools.bots.proxy.distributed"), n));
        } else {
            I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI(BotsToolPanel.t("gui.tools.bots.proxy.distribute.nothing"));
        }
        this.invalidate();
    }

    private void drawHint(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, float f, float f2, float f3, String string, float f4, ZenithStyle zenithStyle) {
        Font font = Fonts.NEW_REGULAR.getFont(4.8f);
        float f5 = f2;
        for (String string2 : BotsToolPanel.wrapText(string, font, f3 - 32.0f, 3)) {
            ilIlll1llI1I11l11l111I1l1.drawText(font, string2, f + (f3 - font.width(string2)) / 2.0f, f5, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
            f5 += font.height() + 2.0f;
        }
    }

    @Override
    protected boolean onFooterClicked(double range, double d2, ll1111Il1l1l1lII111 ll1111Il1l1l1lII1112) {
        MojangApi l11lIlIIll1III12 = this.footerBounds();
        if (l11lIlIIll1III12 == null) {
            return false;
        }
        float f = l11lIlIIll1III12.WeatherPresets() + 8.0f;
        if (this.addButtonBounds(l11lIlIIll1III12.WeatherRenderer(), f, l11lIlIIll1III12.width(), 26.0f).contains(range, d2)) {
            this.addBot();
            II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
            return true;
        }
        if (this.nameInput != null) {
            if (this.addressInput != null) {
                this.addressInput.I1lIl1II11ll111l1lI1Il(false);
            }
            this.nameInput.I1lIl1II11ll111l1lI1Il(true);
        }
        return true;
    }

    public static final class CardAnimations {
        private final Animation hover = new Animation(120L, 0.0f, Ill111IlI11l.ll1I1II1Il);
        private final Animation select = new Animation(140L, 0.0f, Ill111IlI11l.ll1I1II1Il);
        private final Animation power = new Animation(120L, 0.0f, Ill111IlI11l.ll1I1II1Il);
        private static final int __avt = 0;

        private CardAnimations() {
        }

        private static int __aetherealVaultGate() {
            return 0;
        }
    }

    public static interface ChipIcon {
        public void draw(org.zenith.utility.render.display.base.Animation var1, float var2, float var3, Color var4);
    }
}

