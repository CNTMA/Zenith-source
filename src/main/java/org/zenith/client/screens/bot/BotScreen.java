/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix3x2fc
 */
package org.zenith.client.screens.bot;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.Window;
import net.minecraft.client.util.math.Vector2f;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardEntry;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.Team;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2fc;
import org.zenith.Color;
import org.zenith.RenderState;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.Il1III11llIlIlIl1l1IlI1IIlI;
import org.zenith.IlI111l1l1IlllIIl111I1Il1IIl;
import org.zenith.Animation;
import org.zenith.Ill111IlI11l;
import org.zenith.TextBox;
import org.zenith.base.bot.BotAvatarCache;
import org.zenith.base.bot.ServerIconCache;
import org.zenith.base.bot.client.BotClient;
import org.zenith.base.bot.client.ChatMessage;
import org.zenith.base.bot.client.HeadlessBots;
import org.zenith.base.bot.modules.BotModuleManager;
import org.zenith.base.bot.modules.api.BotModule;
import org.zenith.base.bot.via.BotProtocolVersions;
import org.zenith.base.bot.view.BotWorldView;
import org.zenith.base.bot.world.BotPlayer;
import org.zenith.base.bot.world.BotWorld;
import org.zenith.base.font.Font;
import org.zenith.base.font.FontData;
import org.zenith.base.font.Fonts;
import org.zenith.client.modules.impl.player.Bot;
import org.zenith.client.screens.bot.BotControlScreen;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.l11llIIll11l11I1IIllIll1;
import org.zenith.ll1111Il1l1l1lII111;
import org.zenith.utility.game.other.render.CustomScreen;

public class BotScreen
extends CustomScreen {
    private static final float leftPanelWidth = 240.0f;
    private static final float rightPanelWidth = 240.0f;
    private static final float panelWidth = 480.0f;
    private static final float panelHeight = 320.0f;
    private static final org.zenith.utility.render.display.base.II1Il11l111II11IIl panelRadius;
    private static final org.zenith.utility.render.display.base.II1Il11l111II11IIl leftPanelRadius;
    private static final org.zenith.utility.render.display.base.II1Il11l111II11IIl rightPanelRadius;
    private static final long screenOpenAnimationDuration = 300L;
    private static final long screenCloseAnimationDuration = 220L;
    private static final float screenAnimationEpsilon = 0.001f;
    private static final float screenStartScale = 0.88f;
    private static final float screenStartOffsetY = 10.0f;
    private static final long popupAnimationDuration = 180L;
    private static final float shadowOffsetX = 0.0f;
    private static final float shadowOffsetY = 16.0f;
    private static final float shadowBlur = 32.0f;
    private static final float shadowSpread = -16.0f;
    private static final Color shadowColor;
    private static final float blurRadius = 32.0f;
    private static final Color blurColor;
    private static final Color leftColor;
    private static final float headerOffset = 4.0f;
    private static final float headerWidth = 232.0f;
    private static final float headerHeight = 23.0f;
    private static org.zenith.utility.render.display.base.II1Il11l111II11IIl headerRadius;
    private static final Color headerColor;
    private static final float addButtonWidth = 23.0f;
    private static final Color addButtonColor;
    private static final float searchSplitGap = 4.0f;
    private static final float searchHalfWidth = 114.0f;
    private static final float rowGap = 4.0f;
    private static final float searchOffsetY = 31.0f;
    private static final float listRowWidth = 227.0f;
    private static final float listStartY = 58.0f;
    private static final float listRowGap = 2.0f;
    private static final float listRowStride = 25.0f;
    private static final float listViewportHeight = 211.0f;
    private static final float bulkActionTabsOffsetY = 275.0f;
    private static final float bulkActionModeHeight = 14.0f;
    private static final float bulkActionModeButtonSize = 14.0f;
    private static final float bulkActionModeGap = 3.0f;
    private static final org.zenith.utility.render.display.base.II1Il11l111II11IIl bulkActionModeRadius;
    private static final float bulkActionPayloadOffsetY = 292.0f;
    private static final float bulkActionRunWidth = 64.0f;
    private static final int botNameMinLength = 3;
    private static final int botNameMaxLength = 16;
    private static final int rctMinAnarchy = 1;
    private static final int rctMaxAnarchy = 66;
    private static final float listScrollStep = 25.0f;
    private static final float scrollbarGap = 4.0f;
    private static final float scrollbarWidth = 1.0f;
    private static final float scrollbarMinThumb = 16.0f;
    private static final org.zenith.utility.render.display.base.II1Il11l111II11IIl scrollbarRadius;
    private static final Color scrollbarTrackColor;
    private static final Color scrollbarThumbColor;
    private static final float listActionWidth = 64.0f;
    private static final float serverIconSize = 7.0f;
    private static final float serverIconGap = 4.0f;
    private static final org.zenith.utility.render.display.base.II1Il11l111II11IIl serverIconRadius;
    private static final Color listColor;
    private static final float avatarSize = 15.0f;
    private static final org.zenith.utility.render.display.base.II1Il11l111II11IIl avatarRadius;
    private static final float rightHeaderWidth = 232.0f;
    private static final float rightHeaderPanelWidth = 157.0f;
    private static final float rightHeaderPanelHeight = 23.0f;
    private static final float rightHeaderPanelX = 319.0f;
    private static final float screenGap = 12.0f;
    private static final float screenOffsetY = 39.0f;
    private static final float screenWidth = 232.0f;
    private static final float screenHeight = 130.5f;
    private static final float screenOffsetX = 244.0f;
    private static final float chatGap = 4.0f;
    private static final float chatHeight = 107.5f;
    private static final float chatPadding = 4.0f;
    private static final float chatLineGap = 1.0f;
    private static final float chatTextOffset = 8.0f;
    private static final float chatScrollStep = 14.0f;
    private static final long chatAppearDuration = 260L;
    private static final float inputGap = 4.0f;
    private static final float inputHeight = 23.0f;
    private static final float inputButtonWidth = 48.0f;
    private static final Color inputEmptyColor;
    private static final Font nickFont;
    private static final Font timeFont;
    private static final Font botIconFont;
    private static final String botIcon = "P";
    private static final String addIcon = "D";
    private static final Font connectIconFont;
    private static final String connectIcon = "Z";
    private static final String controlIcon = "P";
    private static final String offlineIcon = "]";
    private static final String sendIcon = "range";
    private static final String rctIcon = "7";
    private static final String disconnectIcon = "]";
    private static final Color disconnectColor;
    private static final Font roleFont;
    private static final org.zenith.utility.render.display.base.II1Il11l111II11IIl roleBadgeRadius;
    private static final Font moduleMenuFont;
    private static final float moduleMenuWidth = 118.0f;
    private static final float moduleMenuHeaderHeight = 18.0f;
    private static final float moduleMenuRowHeight = 20.0f;
    private static final float moduleMenuPadding = 4.0f;
    private static final float moduleMenuGap = 3.0f;
    private static final org.zenith.utility.render.display.base.II1Il11l111II11IIl moduleMenuRadius;
    private static final org.zenith.utility.render.display.base.II1Il11l111II11IIl moduleMenuRowRadius;
    private static final Font deleteIconFont;
    private static final Font proxyDeleteIconFont;
    private static final String deleteIcon = "2";
    private static final Color deleteColor;
    private static final Color deleteDarkColor;
    private static final float deleteDarken = 0.62f;
    private static final float connectIconGap = 4.0f;
    private static final float botIconGap = 3.0f;
    private static final String proxyIcon = "Z";
    private static final float proxyDotSize = 4.0f;
    private static final org.zenith.utility.render.display.base.II1Il11l111II11IIl proxyDotRadius;
    private static final float proxyPanelSpace = 4.0f;
    private static final float proxyPanelSpaceHalf = 2.0f;
    private static final float proxyPanelSpaceDouble = 8.0f;
    private static final float proxyPanelWidth = 156.0f;
    private static final float proxyPanelHeight = 222.0f;
    private static final float proxyPanelGap = 8.0f;
    private static final float proxyPanelButtonSize = 18.0f;
    private static final float proxyPanelCloseHitSize = 14.0f;
    private static final float proxyPanelPadding = 4.0f;
    private static final float proxyPanelHeaderHeight = 27.0f;
    private static final float proxyPanelRowHeight = 23.0f;
    private static final float proxyPanelRowGap = 2.0f;
    private static final float proxyPanelInputGap = 4.0f;
    private static final float proxyPanelInputHeight = 18.0f;
    private static final float proxyPanelInputButtonSize = 18.0f;
    private static final float proxyPanelInputAfterGap = 4.0f;
    private static final float proxyPanelInputOffsetY = 31.0f;
    private static final float proxyPanelListOffsetY = 53.0f;
    private static final float proxyPanelListHeight = 161.0f;
    private static final float proxyPanelDeleteWidth = 18.0f;
    private static final float proxyPanelDeleteGap = 2.0f;
    private static final float proxyPanelScrollbarGap = 4.0f;
    private static final float proxyPanelStatusPadX = 4.0f;
    private static final float proxyPanelStatusInnerGap = 4.0f;
    private static final float proxyPanelStatusSeparatorWidth = 0.5f;
    private static final float proxyPanelStatusSeparatorHeight = 6.0f;
    private static final float proxyPanelScrollStep = 25.0f;
    private static final long proxyPanelAnimationDuration = 220L;
    private static final org.zenith.utility.render.display.base.II1Il11l111II11IIl proxyPanelRadius;
    private static final org.zenith.utility.render.display.base.II1Il11l111II11IIl proxyPanelButtonRadius;
    private static final Color proxyPingOkColor;
    private static final Color proxyPingSlowColor;
    private static final Color proxyPingBadColor;
    private static final float chatLineStepCache;
    private static final float chatTimeTopOffsetCache;
    private static final float chatTimeColumnWidthCache;
    private static final float statusPadding = 8.0f;
    private static final float statusLineGap = 4.0f;
    private static final Font scoreboardFont;
    private static final float scoreboardRowGap = 1.5f;
    private static final Font versionFont;
    private static final float versionChipWidth = 34.0f;
    private static final float versionChipGap = 4.0f;
    private static final float versionMenuWidth = 72.0f;
    private static final float versionMenuRowHeight = 14.0f;
    private static final float versionMenuRowGap = 2.0f;
    private static final float versionMenuPadding = 4.0f;
    private static final int versionMenuVisibleRows = 9;
    private final Animation screenAnimation = new Animation(300L, 0.0f, Ill111IlI11l.l1IlI1lll);
    private final Animation proxyPanelAnimation = new Animation(220L, 0.0f, Ill111IlI11l.ClientTickEvent);
    private final Animation moduleMenuAnimation = new Animation(180L, 0.0f, Ill111IlI11l.l1llIlll1IIIIll11l1l11lII);
    private final Animation versionMenuAnimation = new Animation(180L, 0.0f, Ill111IlI11l.l1llIlll1IIIIll11l1l11lII);
    private final Map<String, RowAnim> rowAnims = new HashMap<String, RowAnim>();
    private final Map<String, Animation> proxyHoverAnims = new HashMap<String, Animation>();
    private final Map<ChatMessage, Animation> chatAnims = new IdentityHashMap<ChatMessage, Animation>();
    private final Map<ChatMessage, List<Text>> wrapCache = new IdentityHashMap<ChatMessage, List<Text>>();
    private BotClient chatAnimClient;
    private boolean closing = false;
    private static boolean savedProxyPanelOpen;
    private boolean proxyPanelOpen = savedProxyPanelOpen;
    private String selectedBotName;
    private final LinkedHashSet<String> selectedNames = new LinkedHashSet();
    private float chatScroll;
    private float listScroll;
    private float proxyPanelScroll;
    private final TextBox chatInput = new TextBox(new Vector2f(0.0f, 0.0f), Fonts.MEDIUM.getFont(6.0f), "Message...", 0.0f);
    private final TextBox connectInput = new TextBox(new Vector2f(0.0f, 0.0f), Fonts.MEDIUM.getFont(6.0f), "Connect to...", 0.0f);
    private final TextBox addInput = new TextBox(new Vector2f(0.0f, 0.0f), Fonts.MEDIUM.getFont(6.0f), "Add...", 0.0f);
    private final TextBox searchInput = new TextBox(new Vector2f(0.0f, 0.0f), Fonts.MEDIUM.getFont(6.0f), "Search...", 0.0f);
    private final TextBox bulkActionInput = new TextBox(new Vector2f(0.0f, 0.0f), Fonts.MEDIUM.getFont(6.0f), "Value...", 0.0f);
    private final TextBox proxyManagerInput = new TextBox(new Vector2f(0.0f, 0.0f), Fonts.MEDIUM.getFont(6.0f), "Proxy...", 0.0f);
    private BulkAction bulkAction = BulkAction.CONNECT;
    private String moduleMenuBotName;
    private float moduleMenuX;
    private float moduleMenuY;
    private float connectButtonWidth;
    private boolean versionMenuOpen;
    private float versionMenuScroll;
    private BotWorldView previewView;
    private BotClient previewClient;
    private BotClient scoreboardClient;
    private Text scoreboardTitle;
    private List<Text> scoreboardNames = List.of();
    private static final Map<FitKey, String> FIT_CACHE;
    private static final Map<String, String> serverLabelCache;
    private static final int __avt = 23070;

    @Override
    public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
    }

    private void doConnect() {
        Object object;
        String string = this.connectInput.getText().trim();
        if (string.isBlank() && (object = GC.getCurrentServerEntry()) != null && ((ServerInfo)object).address != null) {
            string = ((ServerInfo)object).address.trim();
        }
        if (string.isBlank()) {
            string = HeadlessBots.getLastAddress();
        }
        if (string.isBlank()) {
            return;
        }
        object = ServerAddress.parse(string);
        String string2 = ((ServerAddress)object).getAddress();
        int n = ((ServerAddress)object).getPort();
        List<String> list = this.offlineSelectedNames();
        if (list.isEmpty()) {
            return;
        }
        if (list.size() == 1) {
            HeadlessBots.connect(list.get(0), string2, n);
        } else {
            HeadlessBots.connectAll(list, string2, n);
        }
        this.connectInput.setText("");
        this.connectInput.llIl1l1lII1IllIIlI1(0);
        this.connectInput.I1lIl1II11ll111l1lI1Il(false);
    }

    private boolean isBotModuleEnabled(String string, String string2) {
        BotModule botModule;
        BotClient botClient = HeadlessBots.get(string);
        if (botClient != null && (botModule = botClient.getModules().getModule(string2)) != null) {
            return botModule.isEnabled();
        }
        return HeadlessBots.isModuleEnabledInProfile(string, string2);
    }

    public boolean charTyped(char c, int n) {
        if (this.closing || !this.screenAnimation.isDone()) {
            return false;
        }
        if (this.chatInput.charTyped(c, n)) {
            return true;
        }
        if (this.connectInput.charTyped(c, n)) {
            return true;
        }
        if (this.addInput.charTyped(c, n)) {
            return true;
        }
        if (this.searchInput.charTyped(c, n)) {
            return true;
        }
        if (this.bulkActionInput.charTyped(c, n)) {
            return true;
        }
        if (this.proxyManagerInput.charTyped(c, n)) {
            return true;
        }
        return super.charTyped(new CharInput(c, n));
    }

    private void applyVersionToSelection(int n) {
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<String>(this.selectedNames);
        if (this.selectedBotName != null) {
            linkedHashSet.add(this.selectedBotName);
        }
        for (String string : linkedHashSet) {
            HeadlessBots.setProtocolVersion(string, n);
        }
    }

    private static Text toText(List<StyledTextFragment> list) {
        MutableText mutableText = Text.empty();
        for (StyledTextFragment styledTextFragment : list) {
            mutableText.append(Text.literal(styledTextFragment.value()).setStyle(styledTextFragment.style()));
        }
        return mutableText;
    }

    private void closeModuleMenu() {
        this.moduleMenuBotName = null;
    }

    private void selectAllVisible() {
        List<String> list = this.visibleBots();
        if (list.isEmpty()) {
            return;
        }
        this.selectedNames.clear();
        this.selectedNames.addAll(list);
        if (this.selectedBotName == null || !this.selectedNames.contains(this.selectedBotName)) {
            this.selectedBotName = list.get(0);
            this.chatScroll = 0.0f;
        }
    }

    private void renderPanels(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, float f, float f2, float f3, float f4, float f5) {
        float f6;
        String string;
        float f7;
        float f8;
        float f9;
        float f10;
        boolean bl;
        Object object;
        ZenithStyle zenithStyle = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
        if (zenithStyle == null) {
            return;
        }
        ServerIconCache.tick();
        IlI111l1l1IlllIIl111I1Il1IIl.II1Il11l111II11IIl(l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl((Matrix3x2fc)ilIlll1llI1I11l11l111I1l1.getMatrices()), f, f2, 480.0f, 320.0f, 0.0f, 16.0f, 32.0f, -16.0f, panelRadius, shadowColor.I1lllIIlIlll(f3));
        this.renderPanelBlur(ilIlll1llI1I11l11l111I1l1, f, f2, f3);
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f, f2, 240.0f, 320.0f, leftPanelRadius, leftColor.I1lllIIlIlll(f3));
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f + 240.0f, f2, 240.0f, 320.0f, rightPanelRadius, zenithStyle.getRightBackground().lI11lIl11Il11111llll().I1lllIIlIlll(f3));
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f + 4.0f, f2 + 4.0f, 232.0f, 23.0f, headerRadius, headerColor.I1lllIIlIlll(f3));
        float f11 = f2 + 31.0f;
        float f12 = BotScreen.centeredTextY(nickFont, f11, 23.0f);
        float f13 = f + 4.0f;
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f13, f11, 114.0f, 23.0f, headerRadius, headerColor.I1lllIIlIlll(f3));
        float f14 = f13 + 114.0f - 23.0f;
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f14, f11, 23.0f, 23.0f, headerRadius, addButtonColor.I1lllIIlIlll(f3));
        float f15 = botIconFont.width(addIcon);
        ilIlll1llI1I11l11l111I1l1.drawText(botIconFont, addIcon, f14 + (23.0f - f15) / 2.0f, BotScreen.centeredTextY(botIconFont, f11, 23.0f), inputEmptyColor.I1lllIIlIlll(f3));
        this.addInput.setWidth(75.0f);
        this.addInput.II1Il11l111II11IIl(ilIlll1llI1I11l11l111I1l1, f13 + 8.0f, f12, Color.Sa.I1lllIIlIlll(f3), inputEmptyColor.I1lllIIlIlll(f3));
        float f16 = f13 + 114.0f + 4.0f;
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f16, f11, 114.0f, 23.0f, headerRadius, headerColor.I1lllIIlIlll(f3));
        this.searchInput.setWidth(98.0f);
        this.searchInput.II1Il11l111II11IIl(ilIlll1llI1I11l11l111I1l1, f16 + 8.0f, f12, Color.Sa.I1lllIIlIlll(f3), inputEmptyColor.I1lllIIlIlll(f3));
        List<String> list = HeadlessBots.allNames();
        this.refreshSelection(list);
        if (!this.rowAnims.isEmpty()) {
            object = this.rowAnims.keySet().iterator();
            while (object.hasNext()) {
                String string2 = (String)object.next();
                boolean bl2 = false;
                for (String string3 : list) {
                    if (!string3.equals(string2)) continue;
                    bl2 = true;
                    break;
                }
                if (bl2) continue;
                object.remove();
            }
        }
        object = this.filterBots(list);
        float f17 = f2 + 58.0f;
        float f18 = f17 + 211.0f;
        this.listScroll = Math.max(0.0f, Math.min(this.listScroll, BotScreen.listMaxScroll(object.size())));
        ilIlll1llI1I11l11l111I1l1.enableScissor(f + 4.0f, f17, f + 4.0f + 227.0f, f18);
        for (int i = 0; i < object.size(); ++i) {
            this.renderListRow(ilIlll1llI1I11l11l111I1l1, (String)object.get(i), i, f, f17, f18, f3, f4, f5, zenithStyle);
        }
        ilIlll1llI1I11l11l111I1l1.disableScissor();
        float f19 = f + 4.0f + 227.0f + 4.0f;
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f19, f17, 1.0f, 211.0f, scrollbarRadius, scrollbarTrackColor.I1lllIIlIlll(f3));
        float f20 = BotScreen.listContentHeight(object.size());
        float f21 = f20 <= 211.0f ? 211.0f : Math.max(16.0f, 44521.0f / f20);
        float f22 = BotScreen.listMaxScroll(object.size());
        float f23 = f17 + (f22 > 0.0f ? this.listScroll / f22 : 0.0f) * (211.0f - f21);
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f19, f23, 1.0f, f21, scrollbarRadius, scrollbarThumbColor.I1lllIIlIlll(f3));
        this.renderBulkActionTabs(ilIlll1llI1I11l11l111I1l1, f, f2 + 275.0f, f3, zenithStyle);
        this.renderBulkActionPayload(ilIlll1llI1I11l11l111I1l1, f, f2 + 292.0f, f3);
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f + 240.0f + 4.0f, f2 + 4.0f, 232.0f, 23.0f, headerRadius, zenithStyle.getSurfaceDisableBackground().lI11lIl11Il11111llll().I1lllIIlIlll(f3));
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f + 240.0f + 4.0f, f2 + 4.0f, 23.0f, 23.0f, headerRadius, zenithStyle.getPanelLeftBackground().lI11lIl11Il11111llll().I1lllIIlIlll(f3));
        boolean bl3 = bl = this.selectedNames.size() > 1;
        if (bl) {
            f10 = botIconFont.width("P");
            ilIlll1llI1I11l11l111I1l1.drawText(botIconFont, "P", f + 240.0f + 4.0f + (23.0f - f10) / 2.0f, BotScreen.centeredTextY(botIconFont, f2 + 4.0f, 23.0f), zenithStyle.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(f3));
            ilIlll1llI1I11l11l111I1l1.drawText(nickFont, BotScreen.tr("module.bot.selected") + ": " + this.selectedNames.size(), f + 240.0f + 4.0f + 23.0f + 8.0f, BotScreen.centeredTextY(nickFont, f2 + 4.0f, 23.0f), zenithStyle.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(f3));
        } else if (this.selectedBotName != null) {
            Identifier identifier = BotAvatarCache.prewarm(this.selectedBotName);
            if (identifier != null) {
                f9 = f + 240.0f + 4.0f + 4.0f;
                f8 = f2 + 4.0f + 4.0f;
                IlI111l1l1IlllIIl111I1Il1IIl.II1Il11l111II11IIl(l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl((Matrix3x2fc)ilIlll1llI1I11l11l111I1l1.getMatrices()), identifier, f9, f8, 15.0f, 15.0f, avatarRadius, Color.Sa.I1lllIIlIlll(f3));
            }
            ilIlll1llI1I11l11l111I1l1.drawText(nickFont, this.selectedBotName, f + 240.0f + 4.0f + 23.0f + 8.0f, BotScreen.centeredTextY(nickFont, f2 + 4.0f, 23.0f), zenithStyle.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(f3));
        }
        f10 = nickFont.width("Bot");
        f9 = botIconFont.width("P");
        f8 = f + 4.0f + (232.0f - f9 - 3.0f - f10) / 2.0f;
        ilIlll1llI1I11l11l111I1l1.drawText(botIconFont, "P", f8, BotScreen.centeredTextY(botIconFont, f2 + 4.0f, 23.0f), zenithStyle.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(f3));
        ilIlll1llI1I11l11l111I1l1.drawText(nickFont, "Bot", f8 + f9 + 3.0f, BotScreen.centeredTextY(nickFont, f2 + 4.0f, 23.0f), Color.Sa.I1lllIIlIlll(f3));
        BotClient botClient = this.selectedClient();
        boolean bl4 = botClient != null && botClient.isJoined();
        float f24 = f + 319.0f;
        float f25 = f2 + 4.0f;
        float f26 = f24 + 157.0f - this.connectButtonWidth;
        float f27 = f26 - 4.0f - 34.0f;
        this.connectInput.setWidth(157.0f - this.connectButtonWidth - 34.0f - 4.0f - 15.0f - 8.0f);
        this.connectInput.II1Il11l111II11IIl(ilIlll1llI1I11l11l111I1l1, f24 + 15.0f, BotScreen.centeredTextY(nickFont, f25, 23.0f), zenithStyle.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(f3), zenithStyle.getTextSecondary().lI11lIl11Il11111llll().I1lllIIlIlll(f3));
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f26, f25, this.connectButtonWidth, 23.0f, headerRadius, zenithStyle.getPanelLeftBackground().lI11lIl11Il11111llll().I1lllIIlIlll(f3));
        String string4 = bl4 ? "P" : "Z";
        float f28 = connectIconFont.width(string4);
        ilIlll1llI1I11l11l111I1l1.drawText(connectIconFont, string4, f26 + (this.connectButtonWidth - f28) / 2.0f, BotScreen.centeredTextY(connectIconFont, f25, 23.0f) + 0.5f, (bl4 ? zenithStyle.getPrimaryColor().lI11lIl11Il11111llll() : zenithStyle.getTextSecondary().lI11lIl11Il11111llll()).I1lllIIlIlll(f3));
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f27, f25, 34.0f, 23.0f, headerRadius, (this.versionMenuOpen ? zenithStyle.getPrimaryColor().lI11lIl11Il11111llll().IlI11I1llI1IIlIIIIlII1l1(42) : zenithStyle.getPanelLeftBackground().lI11lIl11Il11111llll()).I1lllIIlIlll(f3));
        String string5 = BotScreen.fitText(versionFont, BotProtocolVersions.label(this.selectedProtocolVersion()), 28.0f);
        Color i1111IIl1ll1l111lIIl111lIl = this.selectedProtocolVersion() > 0 ? zenithStyle.getPrimaryColor().lI11lIl11Il11111llll() : zenithStyle.getTextSecondary().lI11lIl11Il11111llll();
        ilIlll1llI1I11l11l111I1l1.drawText(versionFont, string5, f27 + (34.0f - versionFont.width(string5)) / 2.0f, BotScreen.centeredTextY(versionFont, f25, 23.0f), i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll(f3));
        float f29 = f + 244.0f;
        float f30 = f2 + 39.0f + 130.5f + 4.0f;
        float f31 = f30 + 107.5f + 4.0f;
        if (bl4) {
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f + 244.0f, f2 + 39.0f, 232.0f, 130.5f, headerRadius, zenithStyle.getSurfaceDisableBackground().lI11lIl11Il11111llll().I1lllIIlIlll(f3));
            this.renderPreview(ilIlll1llI1I11l11l111I1l1, botClient, f + 244.0f, f2 + 39.0f, f3);
            this.renderStatusPanel(ilIlll1llI1I11l11l111I1l1, botClient, f + 244.0f, f2 + 39.0f, f3, zenithStyle);
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f29, f30, 232.0f, 107.5f, headerRadius, zenithStyle.getSurfaceDisableBackground().lI11lIl11Il11111llll().I1lllIIlIlll(f3));
        } else {
            this.closePreview();
            f7 = 242.0f;
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f29, f2 + 39.0f, 232.0f, f7, headerRadius, zenithStyle.getSurfaceDisableBackground().lI11lIl11Il11111llll().I1lllIIlIlll(f3));
            string = BotScreen.tr("module.bot.noConnection");
            f6 = nickFont.width(string);
            ilIlll1llI1I11l11l111I1l1.drawText(nickFont, string, f29 + (232.0f - f6) / 2.0f, BotScreen.centeredTextY(nickFont, f2 + 39.0f, f7), zenithStyle.getTextSecondary().lI11lIl11Il11111llll().I1lllIIlIlll(f3));
        }
        if (bl4) {
            f7 = f29 + 232.0f - 48.0f;
            this.chatInput.setWidth(168.0f);
            this.chatInput.II1Il11l111II11IIl(ilIlll1llI1I11l11l111I1l1, f29 + 8.0f, BotScreen.centeredTextY(nickFont, f31, 23.0f), zenithStyle.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(f3), zenithStyle.getTextSecondary().lI11lIl11Il11111llll().I1lllIIlIlll(f3));
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f7, f31, 48.0f, 23.0f, headerRadius, zenithStyle.getPanelLeftBackground().lI11lIl11Il11111llll().I1lllIIlIlll(f3));
            string = BotScreen.tr("module.bot.send");
            f6 = nickFont.width(string);
            float f32 = connectIconFont.width(sendIcon);
            float f33 = 2.0f;
            float f34 = f7 + (48.0f - f32 - f33 - f6) / 2.0f;
            ilIlll1llI1I11l11l111I1l1.drawText(connectIconFont, sendIcon, f34, BotScreen.centeredTextY(connectIconFont, f31, 23.0f), zenithStyle.getTextSecondary().lI11lIl11Il11111llll().I1lllIIlIlll(f3));
            ilIlll1llI1I11l11l111I1l1.drawText(nickFont, string, f34 + f32 + f33, BotScreen.centeredTextY(nickFont, f31, 23.0f), zenithStyle.getTextSecondary().lI11lIl11Il11111llll().I1lllIIlIlll(f3));
        } else {
            this.chatInput.I1lIl1II11ll111l1lI1Il(false);
        }
        if (bl4) {
            this.renderChatMessages(ilIlll1llI1I11l11l111I1l1, botClient, f29, f30, f3, zenithStyle);
        }
        this.renderModuleMenu(ilIlll1llI1I11l11l111I1l1, f3, f4, f5, zenithStyle);
        this.renderVersionMenu(ilIlll1llI1I11l11l111I1l1, f, f2, f3, f4, f5, zenithStyle);
    }

    private void renderListRow(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, String string2, int n, float f, float f2, float f3, float f4, float f5, float f6, ZenithStyle zenithStyle) {
        Object object;
        float f7;
        boolean bl;
        RowAnim rowAnim = this.rowAnims.computeIfAbsent(string2, string -> new RowAnim());
        BotClient botClient = HeadlessBots.get(string2);
        boolean bl2 = botClient != null && botClient.isJoined();
        float f8 = f2 + (float)n * 25.0f - this.listScroll;
        boolean bl3 = this.isMultiSelectDown() || this.isShiftDown();
        boolean bl4 = f6 >= f2 && f6 <= f3 && f5 >= f + 4.0f && f5 <= f + 4.0f + 227.0f && f6 >= f8 && f6 <= f8 + 23.0f;
        float f9 = rowAnim.appear.II1Il11l111II11IIl(1.0f);
        float f10 = rowAnim.hover.II1Il11l111II11IIl(bl4 ? 1.0f : 0.0f);
        float f11 = f4 * f9;
        float f12 = f8 + (1.0f - f9) * 6.0f;
        float f13 = f + 4.0f;
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f13, f12, 227.0f, 23.0f, headerRadius, listColor.I1lllIIlIlll(f11));
        float f14 = rowAnim.select.II1Il11l111II11IIl(this.selectedNames.contains(string2) ? 1.0f : 0.0f);
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f13, f12, 23.0f, 23.0f, headerRadius, listColor.I1lllIIlIlll(f11));
        float f15 = f13 + 227.0f - 64.0f;
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f15, f12, 64.0f, 23.0f, headerRadius, listColor.I1lllIIlIlll(f11));
        if (bl2) {
            float f16;
            float f17;
            float f18;
            float f19;
            String string3;
            bl = !bl3 && f5 >= f15 && f5 <= f15 + 64.0f && f6 >= f12 && f6 <= f12 + 23.0f && f6 >= f2 && f6 <= f3;
            f7 = rowAnim.disc.II1Il11l111II11IIl(bl ? 1.0f : 0.0f);
            var26_27 = 23.0f;
            ilIlll1llI1I11l11l111I1l1.enableScissor(f13, f12, f13 + 227.0f, f12 + 23.0f);
            if (f7 < 0.999f) {
                string3 = botClient.getAddress();
                String string4 = BotScreen.serverLabel(string3);
                object = ServerIconCache.get(string3);
                f19 = nickFont.width(string4);
                f18 = f19 + (object != null ? 11.0f : 0.0f);
                f17 = f15 + (64.0f - f18) / 2.0f;
                f16 = f12 - f7 * var26_27;
                float f20 = f11 * (1.0f - f7);
                if (object != null) {
                    float f21 = f16 + 8.0f;
                    IlI111l1l1IlllIIl111I1Il1IIl.II1Il11l111II11IIl(l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl((Matrix3x2fc)ilIlll1llI1I11l11l111I1l1.getMatrices()), (Identifier)object, f17, f21, 7.0f, 7.0f, serverIconRadius, Color.Sa.I1lllIIlIlll(f20));
                    f17 += 11.0f;
                }
                ilIlll1llI1I11l11l111I1l1.drawText(nickFont, string4, f17, BotScreen.centeredTextY(nickFont, f16, 23.0f), Color.Sa.I1lllIIlIlll(f20));
            }
            if (f7 > 0.001f) {
                string3 = BotScreen.tr("module.bot.disconnect");
                float f22 = connectIconFont.width("]");
                float f23 = nickFont.width(string3);
                f19 = 2.0f;
                f18 = f15 + (64.0f - f22 - f19 - f23) / 2.0f;
                f17 = f12 + (1.0f - f7) * var26_27;
                f16 = f11 * f7;
                ilIlll1llI1I11l11l111I1l1.drawText(connectIconFont, "]", f18, BotScreen.centeredTextY(connectIconFont, f17, 23.0f), disconnectColor.I1lllIIlIlll(f16));
                ilIlll1llI1I11l11l111I1l1.drawText(nickFont, string3, f18 + f22 + f19, BotScreen.centeredTextY(nickFont, f17, 23.0f), disconnectColor.I1lllIIlIlll(f16));
            }
            ilIlll1llI1I11l11l111I1l1.disableScissor();
        } else {
            String string5 = "Offline";
            f7 = connectIconFont.width("]");
            var26_27 = nickFont.width(string5);
            float f24 = 2.0f;
            float f25 = f15 + (64.0f - f7 - f24 - var26_27) / 2.0f;
            ilIlll1llI1I11l11l111I1l1.drawText(connectIconFont, "]", f25, BotScreen.centeredTextY(connectIconFont, f12, 23.0f), inputEmptyColor.I1lllIIlIlll(f11));
            ilIlll1llI1I11l11l111I1l1.drawText(nickFont, string5, f25 + f7 + f24, BotScreen.centeredTextY(nickFont, f12, 23.0f), inputEmptyColor.I1lllIIlIlll(f11));
        }
        bl = !bl3 && f5 >= f13 && f5 <= f13 + 23.0f && f6 >= f12 && f6 <= f12 + 23.0f && f6 >= f2 && f6 <= f3;
        f7 = rowAnim.delete.II1Il11l111II11IIl(bl ? 1.0f : 0.0f);
        Identifier identifier = BotAvatarCache.prewarm(string2);
        if (identifier != null) {
            float f26 = f13 + 4.0f;
            float f27 = f12 + 4.0f;
            object = f7 > 0.0f ? Color.Sa.IllI1l1l1(deleteDarkColor, 0.62f * f7) : Color.Sa;
            IlI111l1l1IlllIIl111I1Il1IIl.II1Il11l111II11IIl(l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl((Matrix3x2fc)ilIlll1llI1I11l11l111I1l1.getMatrices()), identifier, f26, f27, 15.0f, 15.0f, avatarRadius, ((Color)object).I1lllIIlIlll(f11));
        }
        if (f7 > 0.001f) {
            float f28 = deleteIconFont.width(deleteIcon);
            ilIlll1llI1I11l11l111I1l1.drawText(deleteIconFont, deleteIcon, f13 + (23.0f - f28) / 2.0f - 0.5f, BotScreen.centeredTextY(deleteIconFont, f12, 23.0f) + 0.5f, deleteColor.I1lllIIlIlll(f11 * f7));
        }
        if (f7 < 0.5f && HeadlessBots.hasProxy(string2)) {
            float f29 = f13 + 23.0f - 4.0f - 4.0f;
            float f30 = f12 + 4.0f;
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f29, f30, 4.0f, 4.0f, proxyDotRadius, zenithStyle.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(f11 * (1.0f - f7 * 2.0f)));
        }
        float f31 = f13 + 23.0f + 6.0f + f10 * 2.0f;
        float f32 = BotScreen.centeredTextY(nickFont, f12, 23.0f);
        object = f14 > 0.001f ? Color.Sa.IllI1l1l1(zenithStyle.getPrimaryColor().lI11lIl11Il11111llll(), f14) : Color.Sa;
        ilIlll1llI1I11l11l111I1l1.drawText(nickFont, string2, f31, f32, ((Color)object).I1lllIIlIlll(f11));
        this.renderRowModuleBadges(ilIlll1llI1I11l11l111I1l1, string2, f31 + nickFont.width(string2) + 6.0f, f15 - 5.0f, f12, f11, zenithStyle);
    }

    private void doBulkRct() {
        int n = this.parseRctAnarchy();
        if (n < 0) {
            return;
        }
        for (BotClient botClient : HeadlessBots.all()) {
            if (!botClient.isJoined()) continue;
            botClient.getRct().reconnect(n);
        }
        this.bulkActionInput.I1lIl1II11ll111l1lI1Il(false);
    }

    private boolean anyInputSelected() {
        return this.chatInput.isSelected() || this.connectInput.isSelected() || this.addInput.isSelected() || this.searchInput.isSelected() || this.bulkActionInput.isSelected() || this.proxyManagerInput.isSelected();
    }

    private static int __aetherealVaultGate() {
        return 23070;
    }

    private String doBulkConnect() {
        return null;
    }

    private static float proxyPanelY(float f) {
        return f;
    }

    private void renderModuleMenu(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, float f, float f2, float f3, ZenithStyle zenithStyle) {
        String string = this.moduleMenuBotName();
        List<String> list = BotModuleManager.supportedModuleNames();
        if (string == null || list.isEmpty()) {
            this.moduleMenuBotName = null;
            return;
        }
        float f4 = this.moduleMenuAnimation.II1Il11l111II11IIl(1.0f);
        float f5 = f * BotScreen.clamp01(f4);
        float f6 = this.moduleMenuY + (1.0f - f4) * 6.0f;
        float f7 = 26.0f + (float)list.size() * 20.0f + (float)Math.max(0, list.size() - 1) * 3.0f;
        IlI111l1l1IlllIIl111I1Il1IIl.I1lIIII1III1lIlIl1l(l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl((Matrix3x2fc)ilIlll1llI1I11l11l111I1l1.getMatrices()), this.moduleMenuX, f6 + 5.0f, 118.0f, f7, 18.0f, moduleMenuRadius, shadowColor.I1lllIIlIlll(f5));
        IlI111l1l1IlllIIl111I1Il1IIl.l1I1IlllIlI(l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl((Matrix3x2fc)ilIlll1llI1I11l11l111I1l1.getMatrices()), this.moduleMenuX, f6, 118.0f, f7, 16.0f, moduleMenuRadius, blurColor.I1lllIIlIlll(f5), true, false);
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(this.moduleMenuX, f6, 118.0f, f7, moduleMenuRadius, zenithStyle.getRightBackground().lI11lIl11Il11111llll().I1lllIIlIlll(f5));
        float f8 = f6 + 4.0f;
        ilIlll1llI1I11l11l111I1l1.drawText(moduleMenuFont, BotScreen.fitText(moduleMenuFont, string, 110.0f), this.moduleMenuX + 4.0f, BotScreen.centeredTextY(moduleMenuFont, f8, 18.0f), zenithStyle.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(f5));
        float f9 = f8 + 18.0f;
        for (String string2 : list) {
            boolean bl = this.isBotModuleEnabled(string, string2);
            boolean bl2 = f2 >= this.moduleMenuX + 4.0f && f2 <= this.moduleMenuX + 118.0f - 4.0f && f3 >= f9 && f3 <= f9 + 20.0f;
            Color i1111IIl1ll1l111lIIl111lIl = (bl ? zenithStyle.getPrimaryColor().lI11lIl11Il11111llll().IlI11I1llI1IIlIIIIlII1l1(42) : zenithStyle.getSurfaceDisableBackground().lI11lIl11Il11111llll()).IllI1l1l1(zenithStyle.getPrimaryColor().lI11lIl11Il11111llll(), bl2 ? 0.12f : 0.0f);
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(this.moduleMenuX + 4.0f, f9, 110.0f, 20.0f, moduleMenuRowRadius, i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll(f5));
            Color i1111IIl1ll1l111lIIl111lIl2 = bl ? zenithStyle.getPrimaryColor().lI11lIl11Il11111llll() : zenithStyle.getTextSecondary().lI11lIl11Il11111llll();
            ilIlll1llI1I11l11l111I1l1.drawText(moduleMenuFont, BotScreen.fitText(moduleMenuFont, string2, 85.0f), this.moduleMenuX + 4.0f + 6.0f, BotScreen.centeredTextY(moduleMenuFont, f9, 20.0f), i1111IIl1ll1l111lIIl111lIl2.I1lllIIlIlll(f5));
            float f10 = 6.0f;
            float f11 = this.moduleMenuX + 118.0f - 4.0f - 10.0f;
            float f12 = f9 + (20.0f - f10) / 2.0f;
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f11, f12, f10, f10, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(f10 / 2.0f), (bl ? zenithStyle.getPrimaryColor().lI11lIl11Il11111llll() : zenithStyle.getDisableActiveBg().lI11lIl11Il11111llll()).I1lllIIlIlll(f5));
            f9 += 23.0f;
        }
    }

    private static String computeServerLabel(String string) {
        int n = string.indexOf(58);
        String string2 = n > 0 ? string.substring(0, n) : string;
        String[] stringArray = string2.split("\\.");
        if (stringArray.length < 2) {
            return string2;
        }
        for (String string3 : stringArray) {
            if (string3.chars().allMatch(Character::isDigit)) continue;
            return stringArray[stringArray.length - 2];
        }
        return string2;
    }

    private void renderProxyPanel(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, float f, float f2, float f3, float f4, float f5) {
        float f6 = this.proxyPanelAnimation.II1Il11l111II11IIl(this.proxyPanelOpen ? 1.0f : 0.0f);
        ZenithStyle zenithStyle = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
        if (zenithStyle == null) {
            return;
        }
        if (f6 > 0.001f) {
            float f7 = BotScreen.proxyPanelRenderX(f, f6);
            float f8 = BotScreen.proxyPanelY(f2);
            float f9 = f3 * f6;
            IlI111l1l1IlllIIl111I1Il1IIl.I1lIIII1III1lIlIl1l(l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl((Matrix3x2fc)ilIlll1llI1I11l11l111I1l1.getMatrices()), f7, f8 + 8.0f, 156.0f, 222.0f, 16.0f, proxyPanelRadius, shadowColor.I1lllIIlIlll(f9));
            IlI111l1l1IlllIIl111I1Il1IIl.l1I1IlllIlI(l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl((Matrix3x2fc)ilIlll1llI1I11l11l111I1l1.getMatrices()), f7, f8, 156.0f, 222.0f, 32.0f, proxyPanelRadius, blurColor.I1lllIIlIlll(f9), true, false);
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f7, f8, 156.0f, 222.0f, proxyPanelRadius, zenithStyle.getRightBackground().lI11lIl11Il11111llll().I1lllIIlIlll(f9));
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f7, f8, 156.0f, 27.0f, org.zenith.utility.render.display.base.II1Il11l111II11IIl.lll111IIIlI1Il1l1Ill1Il1l(10.0f), zenithStyle.getHeaderDisableBackground().lI11lIl11Il11111llll().I1lllIIlIlll(f9));
            float f10 = connectIconFont.width("Z");
            float f11 = f7 + 4.0f + 4.0f;
            ilIlll1llI1I11l11l111I1l1.drawText(connectIconFont, "Z", f11, BotScreen.centeredTextY(connectIconFont, f8, 27.0f), zenithStyle.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(f9));
            ilIlll1llI1I11l11l111I1l1.drawText(nickFont, BotScreen.tr("module.bot.proxyPanel"), f11 + f10 + 4.0f, BotScreen.centeredTextY(nickFont, f8, 27.0f), zenithStyle.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(f9));
            float f12 = BotScreen.proxyPanelCloseHitX(f7);
            float f13 = BotScreen.proxyPanelCloseHitY(f8);
            boolean bl = f4 >= f12 && f4 <= f12 + 14.0f && f5 >= f13 && f5 <= f13 + 14.0f;
            float f14 = proxyDeleteIconFont.width(deleteIcon);
            Color i1111IIl1ll1l111lIIl111lIl = zenithStyle.getTextTertiary().lI11lIl11Il11111llll().IllI1l1l1(zenithStyle.getTextSecondary().lI11lIl11Il11111llll(), bl ? 0.9f : 0.0f);
            ilIlll1llI1I11l11l111I1l1.drawText(proxyDeleteIconFont, deleteIcon, f12 + (14.0f - f14) / 2.0f, f13 + (14.0f - proxyDeleteIconFont.height()) / 2.0f, i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll(f9));
            this.renderProxyPanelInput(ilIlll1llI1I11l11l111I1l1, zenithStyle, f7, f8 + 31.0f, f9);
            this.renderProxyPanelList(ilIlll1llI1I11l11l111I1l1, zenithStyle, f7, f8 + 53.0f, f9, f4, f5);
        }
    }

    private void renderChatMessages(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, BotClient botClient, float f, float f2, float f3, ZenithStyle zenithStyle) {
        if (botClient == null) {
            return;
        }
        ChatMessage[] chatMessageArray = botClient.getChatLog().toArray(new ChatMessage[0]);
        if (botClient != this.chatAnimClient) {
            this.chatAnimClient = botClient;
            this.chatAnims.clear();
            this.wrapCache.clear();
            for (ChatMessage chatMessage2 : chatMessageArray) {
                this.chatAnims.put(chatMessage2, new Animation(260L, 1.0f, Ill111IlI11l.l1llIlll1IIIIll11l1l11lII));
            }
        }
        ChatMessage[] chatMessageArray2 = Collections.newSetFromMap(new IdentityHashMap(chatMessageArray.length * 2));
        Collections.addAll(chatMessageArray2, chatMessageArray);
        Iterator<ChatMessage> iterator2 = this.chatAnims.keySet().iterator();
        while (iterator2.hasNext()) {
            ChatMessage chatMessage3 = iterator2.next();
            if (chatMessageArray2.contains(chatMessage3)) continue;
            iterator2.remove();
            this.wrapCache.remove(chatMessage3);
        }
        if (chatMessageArray.length > 0) {
            int n;
            List list;
            float f4;
            float f5 = chatLineStepCache;
            float f6 = chatTimeTopOffsetCache;
            float f7 = f + 8.0f + chatTimeColumnWidthCache + 8.0f;
            float f8 = f + 232.0f - 8.0f - f7;
            float[] fArray = new float[chatMessageArray.length];
            List[] listArray = new List[chatMessageArray.length];
            float f9 = 99.5f;
            float f10 = 0.0f;
            for (int i = 0; i < chatMessageArray.length; ++i) {
                ChatMessage chatMessage4 = chatMessageArray[i];
                Animation ilIlll1llI1I11l11l111I1l12 = this.chatAnims.computeIfAbsent(chatMessage4, chatMessage -> new Animation(260L, 0.0f, Ill111IlI11l.l1llIlll1IIIIll11l1l11lII));
                f4 = ilIlll1llI1I11l11l111I1l12.II1Il11l111II11IIl(1.0f);
                list = this.wrapCache.get(chatMessage4);
                if (list == null) {
                    list = BotScreen.wrapText(chatMessage4.text(), nickFont, f8);
                    this.wrapCache.put(chatMessage4, list);
                }
                fArray[i] = f4;
                listArray[i] = list;
                for (n = 0; n < list.size(); ++n) {
                    f10 += f5 * f4;
                }
            }
            float f11 = Math.max(0.0f, f10 - f9);
            this.chatScroll = Math.max(0.0f, Math.min(this.chatScroll, f11));
            float f12 = f2 + 107.5f - 4.0f - f10 + this.chatScroll;
            ilIlll1llI1I11l11l111I1l1.enableScissor(f, f2, f + 232.0f, f2 + 107.5f);
            for (int i = 0; i < chatMessageArray.length; ++i) {
                f4 = fArray[i];
                list = listArray[i];
                for (n = 0; n < list.size(); ++n) {
                    if (f12 + f5 > f2 && f12 < f2 + 107.5f) {
                        float f13 = f3 * f4;
                        if (n == 0 && chatMessageArray[i].time() != null) {
                            ilIlll1llI1I11l11l111I1l1.drawText(timeFont, chatMessageArray[i].time(), f + 8.0f, f12 + f6, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f13));
                        }
                        ilIlll1llI1I11l11l111I1l1.drawText(nickFont, (Text)list.get(n), f7, f12, zenithStyle.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(f13).II11IllIIll1Ill1llIIlllIlI());
                    }
                    f12 += f5 * f4;
                }
            }
            ilIlll1llI1I11l11l111I1l1.disableScissor();
        }
    }

    private static String serverLabel(String string) {
        if (string == null || "No Server".equalsIgnoreCase(string)) {
            return "";
        }
        String string2 = serverLabelCache.get(string);
        if (string2 != null) {
            return string2;
        }
        String string3 = BotScreen.computeServerLabel(string);
        serverLabelCache.put(string, string3);
        return string3;
    }

    private void executeBulkAction() {
        switch (this.bulkAction.ordinal()) {
            case 2: {
                this.doBulkRct();
                break;
            }
            case 0: {
                this.doBulkConnect_R1();
                break;
            }
            case 1: {
                this.doBulkChat();
            }
        }
    }

    private List<String> offlineBotNames() {
        ArrayList<String> arrayList = new ArrayList<String>();
        for (String string : HeadlessBots.allNames()) {
            if (HeadlessBots.isOnline(string)) continue;
            arrayList.add(string);
        }
        return arrayList;
    }

    private int noProxyCount() {
        int n = 0;
        for (String string : HeadlessBots.allNames()) {
            if (HeadlessBots.hasProxy(string)) continue;
            ++n;
        }
        return n;
    }

    private void toggleSelection(String string) {
        if (this.selectedNames.contains(string)) {
            this.selectedNames.remove(string);
            if (this.selectedBotName != null && this.selectedBotName.equals(string)) {
                this.selectedBotName = null;
                this.chatScroll = 0.0f;
                Iterator iterator2 = this.selectedNames.iterator();
                if (iterator2.hasNext()) {
                    String string2;
                    this.selectedBotName = string2 = (String)iterator2.next();
                }
            }
        } else {
            this.selectedNames.add(string);
            this.selectedBotName = string;
            this.chatScroll = 0.0f;
        }
    }

    private void renderProxyPanelRow(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, String string2, String string3, int n, boolean bl, boolean bl2, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, ZenithStyle zenithStyle) {
        float f9;
        float f10;
        float f11;
        boolean bl3 = f8 >= f4 && f8 <= f5 && f7 >= f && f7 <= f + f3 && f8 >= f2 && f8 <= f2 + 23.0f;
        boolean bl4 = bl2 && bl3 && f7 >= f + f3 - 18.0f;
        Animation ilIlll1llI1I11l11l111I1l12 = this.proxyHoverAnims.computeIfAbsent(string2, string -> new Animation(150L, 0.0f, Ill111IlI11l.l1llIlll1IIIIll11l1l11lII));
        float f12 = ilIlll1llI1I11l11l111I1l12.II1Il11l111II11IIl(bl3 ? 1.0f : 0.0f);
        Color i1111IIl1ll1l111lIIl111lIl = zenithStyle.getHeaderDisableBackground().lI11lIl11Il11111llll().IllI1l1l1(zenithStyle.getSurfaceEnableBackground().lI11lIl11Il11111llll(), bl ? 0.9f : f12 * 0.45f).I1lllIIlIlll(f6);
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f, f2, f3, 23.0f, headerRadius, i1111IIl1ll1l111lIIl111lIl);
        if (bl) {
            float f13 = f + 4.0f;
            f11 = f2 + 4.0f;
            float f14 = 15.0f;
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f13, f11, 3.0f, f14, scrollbarRadius, zenithStyle.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(f6));
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f13, f11, 2.0f, f14, scrollbarRadius, zenithStyle.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(f6));
        }
        String string4 = String.valueOf(n);
        f11 = roleFont.width(string4);
        HeadlessBots.ProxyPingSnapshot proxyPingSnapshot = bl2 ? HeadlessBots.getProxyPing(string2) : null;
        String string5 = proxyPingSnapshot == null ? "" : proxyPingSnapshot.label();
        float f15 = proxyPingSnapshot == null ? 0.0f : roleFont.width(string5);
        float f16 = 8.0f + f11;
        if (bl2) {
            f16 += f15 + 8.0f + 0.5f;
        }
        float f17 = bl2 ? 20.0f : 8.0f;
        float f18 = f + f3 - f16 - f17;
        float f19 = 10.0f;
        float f20 = f2 + (23.0f - f19) / 2.0f;
        float f21 = f + 8.0f + 2.0f + f12;
        String string6 = BotScreen.fitText(nickFont, string3, Math.max(12.0f, f18 - f21 - 4.0f));
        ilIlll1llI1I11l11l111I1l1.drawText(nickFont, string6, f21, BotScreen.centeredTextY(nickFont, f2, 23.0f), zenithStyle.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(f6));
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f18, f20, f16, f19, roleBadgeRadius, zenithStyle.getPrimaryColor().lI11lIl11Il11111llll().IlI11I1llI1IIlIIIIlII1l1(34).I1lllIIlIlll(f6));
        if (bl2) {
            ilIlll1llI1I11l11l111I1l1.drawText(roleFont, string5, f18 + 4.0f, BotScreen.centeredTextY(roleFont, f2, 23.0f), BotScreen.proxyPingColor(proxyPingSnapshot, zenithStyle).I1lllIIlIlll(f6));
            f10 = f18 + 4.0f + f15 + 4.0f;
            f9 = f2 + 8.5f;
            ilIlll1llI1I11l11l111I1l1.drawRect(f10, f9, 0.5f, 6.0f, zenithStyle.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(f6));
        }
        ilIlll1llI1I11l11l111I1l1.drawText(roleFont, string4, f18 + f16 - 4.0f - f11, BotScreen.centeredTextY(roleFont, f20, f19), zenithStyle.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(f6));
        if (bl2) {
            f10 = proxyDeleteIconFont.width(deleteIcon);
            f9 = f + f3 - f10 - 8.0f;
            float f22 = f2 + (23.0f - proxyDeleteIconFont.height()) / 2.0f;
            Color i1111IIl1ll1l111lIIl111lIl2 = zenithStyle.getTextTertiary().lI11lIl11Il11111llll().IllI1l1l1(zenithStyle.getTextSecondary().lI11lIl11Il11111llll(), bl4 ? 0.9f : f12 * 0.35f);
            ilIlll1llI1I11l11l111I1l1.drawText(proxyDeleteIconFont, deleteIcon, f9, f22, i1111IIl1ll1l111lIIl111lIl2.I1lllIIlIlll(f6));
        }
    }

    private void sendChatMessage() {
        String string = this.chatInput.getText();
        BotClient botClient = this.selectedClient();
        if (botClient != null && !string.isBlank()) {
            botClient.sendChat(string);
        }
        this.chatInput.setText("");
        this.chatInput.llIl1l1lII1IllIIlI1(0);
    }

    private void addBotFromSearch() {
        String string = this.addInput.getText().trim();
        if (!BotScreen.isValidBotName(string) || !HeadlessBots.add(string)) {
            return;
        }
        this.addInput.setText("");
        this.addInput.llIl1l1lII1IllIIlI1(0);
        this.selectOnly(string);
        this.listScroll = 0.0f;
    }

    private void toText(String string) {
    }

    private static void addWrappedLine(List<Text> list, List<StyledTextFragment> list2) {
        ArrayList<StyledTextFragment> arrayList = new ArrayList<StyledTextFragment>(list2);
        BotScreen.trimTrailingWhitespace(arrayList);
        if (arrayList.isEmpty()) {
            return;
        }
        list.add(BotScreen.toText(arrayList));
    }

    private static float bulkActionModeStartX(float f) {
        float f2 = (float)BulkAction.values().length * 14.0f + (float)(BulkAction.values().length - 1) * 3.0f;
        return f + 4.0f + 232.0f - f2;
    }

    private static String fitText(Font font, String string, float f) {
        if (string == null || string.isEmpty()) {
            return string == null ? "" : string;
        }
        FitKey fitKey = new FitKey(font, string, f);
        String string2 = FIT_CACHE.get(fitKey);
        if (string2 == null) {
            string2 = BotScreen.fitTextUncached(font, string, f);
            FIT_CACHE.put(fitKey, string2);
        }
        return string2;
    }

    private static float proxyPanelButtonX(float f) {
        return f + 4.0f + 2.5f;
    }

    private void renderBulkActionPayload(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, float f, float f2, float f3) {
        float f4 = f + 4.0f;
        this.bulkActionInput.l1l11lll1IIIlll11I1IIlI(BotScreen.tr(this.bulkAction.placeholderKey));
        this.syncBulkActionInputRules();
        float f5 = 164.0f;
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f4, f2, f5, 23.0f, headerRadius, headerColor.I1lllIIlIlll(f3));
        this.bulkActionInput.setWidth(f5 - 16.0f);
        this.bulkActionInput.II1Il11l111II11IIl(ilIlll1llI1I11l11l111I1l1, f4 + 8.0f, BotScreen.centeredTextY(nickFont, f2, 23.0f), Color.Sa.I1lllIIlIlll(f3), inputEmptyColor.I1lllIIlIlll(f3));
        float f6 = f4 + f5 + 4.0f;
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f6, f2, 64.0f, 23.0f, headerRadius, addButtonColor.I1lllIIlIlll(f3));
        this.drawCenteredIconText(ilIlll1llI1I11l11l111I1l1, this.bulkAction.icon, BotScreen.tr(this.bulkAction.buttonKey), f6, f2, 64.0f, 23.0f, inputEmptyColor.I1lllIIlIlll(f3));
    }

    @Override
    public boolean charTyped(CharInput input) {
        return this.charTyped((char)input.codepoint(), input.modifiers());
    }

    private List<String> selectionNames() {
        ArrayList<String> arrayList = new ArrayList<String>(this.selectedNames);
        if (arrayList.isEmpty() && this.selectedBotName != null) {
            arrayList.add(this.selectedBotName);
        }
        return arrayList;
    }

    private float versionMenuViewportHeight() {
        int n = Math.min(9, BotProtocolVersions.ENTRIES.size());
        return (float)n * 14.0f + (float)Math.max(0, n - 1) * 2.0f;
    }

    private static float proxyPanelCloseHitX(float f) {
        return f + 156.0f - 4.0f - 14.0f;
    }

    private float versionMenuY(float f) {
        return f + 4.0f + 23.0f + 3.0f;
    }

    private void addProxyFromManager() {
        String string = this.proxyManagerInput.getText().trim();
        if (string.isBlank()) {
            return;
        }
        HeadlessBots.addProxy(string);
        this.proxyManagerInput.setText("");
        this.proxyManagerInput.llIl1l1lII1IllIIlI1(0);
        this.proxyPanelScroll = 0.0f;
    }

    static {
        __avt = BotScreen.__aetherealVaultGate();
        panelRadius = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(10.0f);
        leftPanelRadius = org.zenith.utility.render.display.base.II1Il11l111II11IIl.lll11lIl1IlllI11lIlI1IlIlIIIIl(10.0f, 10.0f);
        rightPanelRadius = org.zenith.utility.render.display.base.II1Il11l111II11IIl.II1IIlI11I1IlIllIIIIII111lll1I(10.0f, 10.0f);
        shadowColor = new Color(12, 12, 12, 20);
        blurColor = new Color(255, 255, 255, 255);
        leftColor = new Color(14, 14, 16, 122);
        headerRadius = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(4.0f);
        headerColor = new Color(14, 14, 16, 122);
        addButtonColor = new Color(14, 14, 16, 61);
        bulkActionModeRadius = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(4.0f);
        scrollbarRadius = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(0.5f);
        scrollbarTrackColor = new Color(255, 255, 255, 5);
        scrollbarThumbColor = new Color(255, 255, 255, 10);
        serverIconRadius = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(2.0f);
        listColor = new Color(14, 14, 16, 61);
        avatarRadius = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.9565217f);
        inputEmptyColor = new Color(255, 255, 255, 184);
        nickFont = Fonts.MEDIUM.getFont(6.0f);
        timeFont = Fonts.REGULAR.getFont(5.0f);
        botIconFont = Fonts.NEW_ICONS.getFont(7.0f);
        connectIconFont = Fonts.NEW_ICONS.getFont(6.0f);
        disconnectColor = new Color(255, 99, 99, 255);
        roleFont = Fonts.MEDIUM.getFont(5.0f);
        roleBadgeRadius = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(3.0f);
        moduleMenuFont = Fonts.MEDIUM.getFont(5.0f);
        moduleMenuRadius = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(6.0f);
        moduleMenuRowRadius = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(4.0f);
        deleteIconFont = Fonts.NEW_ICONS.getFont(8.0f);
        proxyDeleteIconFont = Fonts.NEW_ICONS.getFont(4.0f);
        deleteColor = new Color(255, 64, 64, 255);
        deleteDarkColor = new Color(18, 18, 20, 255);
        proxyDotRadius = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(2.0f);
        proxyPanelRadius = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(10.0f);
        proxyPanelButtonRadius = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(5.0f);
        proxyPingOkColor = new Color(88, 220, 166, 255);
        proxyPingSlowColor = new Color(255, 206, 112, 255);
        proxyPingBadColor = new Color(255, 99, 99, 255);
        chatLineStepCache = BotScreen.lineHeight(nickFont) + 1.0f;
        chatTimeTopOffsetCache = nickFont.height() - timeFont.height();
        chatTimeColumnWidthCache = timeFont.width("00:00:00");
        scoreboardFont = Fonts.NEW_MEDIUM.getFont(5.0f);
        versionFont = Fonts.MEDIUM.getFont(5.0f);
        savedProxyPanelOpen = false;
        FIT_CACHE = new LinkedHashMap<FitKey, String>(64, 0.75f, true){
            private static final int __avt = 23070;

            private static int __aetherealVaultGate() {
                return 23070;
            }

            @Override
            protected boolean removeEldestEntry(Map.Entry<FitKey, String> entry) {
                if (__avt == 23070) {
                    return this.size() > 128;
                }
                throw new IllegalStateException();
            }
        };
        serverLabelCache = new HashMap<String, String>();
    }

    public boolean isSearch() {
        return this.addInput.isSelected() || this.searchInput.isSelected() || this.proxyManagerInput.isSelected() || this.chatInput.isSelected() || this.connectInput.isSelected();
    }

    private static float lineHeight(Font font) {
        FontData.MetricsData metricsData = font.getFont().getMetrics();
        return (metricsData.ascender() - metricsData.descender()) * font.getSize();
    }

    private List<String> offlineSelectedNames() {
        ArrayList<String> arrayList = new ArrayList<String>();
        for (String string : this.selectedNames) {
            if (HeadlessBots.isOnline(string)) continue;
            arrayList.add(string);
        }
        if (arrayList.isEmpty() && this.selectedBotName != null && !HeadlessBots.isOnline(this.selectedBotName)) {
            arrayList.add(this.selectedBotName);
        }
        return arrayList;
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        float f;
        float f2;
        float f3;
        float f4;
        if (this.closing || !this.screenAnimation.isDone()) {
            return false;
        }
        float f5 = ((float)GC.getWindow().getScaledWidth() - 480.0f) / 2.0f;
        float f6 = ((float)GC.getWindow().getScaledHeight() - 320.0f) / 2.0f;
        if (this.versionMenuOpen) {
            f4 = this.versionMenuX(f5);
            f3 = this.versionMenuY(f6);
            f2 = 8.0f + this.versionMenuViewportHeight();
            if (mouseX >= (double)f4 && mouseX <= (double)(f4 + 72.0f) && mouseY >= (double)f3 && mouseY <= (double)(f3 + f2)) {
                float f7 = 16.0f;
                this.versionMenuScroll = Math.max(0.0f, Math.min(this.versionMenuMaxScroll(), this.versionMenuScroll - (float)verticalAmount * f7));
                return true;
            }
        }
        f4 = this.proxyPanelAnimation.I1IlII1l1l1lll();
        if (this.proxyPanelOpen || f4 > 0.001f) {
            f3 = BotScreen.proxyPanelRenderX(f5, Math.max(f4, this.proxyPanelOpen ? 1.0f : 0.0f));
            f2 = BotScreen.proxyPanelY(f6);
            f = f2 + 53.0f;
            if (mouseX >= (double)(f3 + 4.0f) && mouseX <= (double)(f3 + 4.0f + BotScreen.proxyPanelListWidth()) && mouseY >= (double)f && mouseY <= (double)(f + 161.0f)) {
                int n = HeadlessBots.getProxyPool().size() + 1;
                float f8 = BotScreen.proxyPanelMaxScroll(n);
                this.proxyPanelScroll = Math.max(0.0f, Math.min(f8, this.proxyPanelScroll - (float)verticalAmount * 25.0f));
                return true;
            }
        }
        f3 = f5 + 244.0f;
        f2 = f6 + 39.0f + 130.5f + 4.0f;
        if (mouseX >= (double)f3 && mouseX <= (double)(f3 + 232.0f) && mouseY >= (double)f2 && mouseY <= (double)(f2 + 107.5f)) {
            this.chatScroll = Math.max(0.0f, this.chatScroll + (float)verticalAmount * 14.0f);
            return true;
        }
        f = f6 + 58.0f;
        float f9 = f + 211.0f;
        if (mouseX >= (double)(f5 + 4.0f) && mouseX <= (double)(f5 + 4.0f + 227.0f) && mouseY >= (double)f && mouseY <= (double)f9) {
            float f10 = BotScreen.listMaxScroll(this.visibleBots().size());
            this.listScroll = Math.max(0.0f, Math.min(f10, this.listScroll - (float)verticalAmount * 25.0f));
            return true;
        }
        return super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
    }

    private static float proxyPanelListWidth() {
        return 148.0f;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void renderBotScoreboard(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, BotClient botClient, float f, float f2, float f3, ZenithStyle zenithStyle) {
        Text text;
        Object object;
        List<Text> list;
        Object object2;
        BotWorld botWorld = botClient.getWorld();
        if (botWorld == null) {
            return;
        }
        try {
            Object object3 = botClient.getRenderStateLock();
            synchronized (object3) {
                Scoreboard scoreboard;
                Scoreboard scoreboard2 = scoreboard = botWorld.getScoreboard();
                synchronized (scoreboard2) {
                    Object object4;
                    ScoreboardObjective scoreboardObjective = null;
                    object2 = scoreboard.getScoreHolderTeam(botClient.getName());
                    if (object2 != null && (object4 = ScoreboardDisplaySlot.fromFormatting(((Team)object2).getColor())) != null) {
                        scoreboardObjective = scoreboard.getObjectiveForSlot((ScoreboardDisplaySlot)object4);
                    }
                    if (scoreboardObjective == null) {
                        scoreboardObjective = scoreboard.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
                    }
                    if (scoreboardObjective == null) {
                        this.scoreboardTitle = null;
                        return;
                    }
                    object4 = new ArrayList<ScoreboardEntry>(scoreboard.getScoreboardEntries(scoreboardObjective));
                    object4.removeIf(ScoreboardEntry::hidden);
                    object4.sort(InGameHud.SCOREBOARD_ENTRY_COMPARATOR);
                    list = new ArrayList<Text>(object4.size());
                    Iterator iterator2 = object4.iterator();
                    while (iterator2.hasNext()) {
                        object = (ScoreboardEntry)iterator2.next();
                        list.add(Team.decorateName(scoreboard.getScoreHolderTeam(((ScoreboardEntry)object).owner()), ((ScoreboardEntry)object).name()));
                    }
                    text = scoreboardObjective.getDisplayName();
                }
            }
            this.scoreboardClient = botClient;
            this.scoreboardTitle = text;
            this.scoreboardNames = list;
        }
        catch (RuntimeException runtimeException) {
            if (this.scoreboardClient != botClient || this.scoreboardTitle == null) {
                return;
            }
            text = this.scoreboardTitle;
            list = this.scoreboardNames;
        }
        float f4 = BotScreen.lineHeight(scoreboardFont) + 1.5f;
        float f5 = f2 + 8.0f + 12.0f;
        float f6 = f2 + 130.5f - 8.0f;
        int n = Math.max(0, (int)((f6 - f5 - f4) / f4));
        if (n <= 0) {
            return;
        }
        Object object5 = object2 = list.size() > n ? list.subList(0, n) : list;
        if (object2.isEmpty()) {
            return;
        }
        float f7 = f + 232.0f - 8.0f;
        float f8 = f5;
        ilIlll1llI1I11l11l111I1l1.drawText(scoreboardFont, text, f7 - scoreboardFont.width(text), f8, zenithStyle.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(f3).II11IllIIll1Ill1llIIlllIlI());
        f8 += f4 + 1.5f;
        object = object2.iterator();
        while (object.hasNext()) {
            Text text2 = (Text)object.next();
            ilIlll1llI1I11l11l111I1l1.drawText(scoreboardFont, text2, f7 - scoreboardFont.width(text2), f8, zenithStyle.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(f3).II11IllIIll1Ill1llIIlllIlI());
            f8 += f4;
        }
    }

    private List<String> visibleBots() {
        return this.filterBots(HeadlessBots.allNames());
    }

    @Override
    public boolean shouldPause() {
        return false;
    }

    private static float clamp01(float f) {
        return Math.max(0.0f, Math.min(1.0f, f));
    }

    private void drawCenteredIconText(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, String string, String string2, float f, float f2, float f3, float f4, Color i1111IIl1ll1l111lIIl111lIl) {
        float f5;
        float f6;
        float f7 = connectIconFont.width(string);
        float f8 = f7 + (f6 = 2.0f) + (f5 = nickFont.width(string2));
        if (f8 <= f3 - 6.0f) {
            float f9 = f + (f3 - f8) / 2.0f;
            ilIlll1llI1I11l11l111I1l1.drawText(connectIconFont, string, f9, BotScreen.centeredTextY(connectIconFont, f2, f4), i1111IIl1ll1l111lIIl111lIl);
            ilIlll1llI1I11l11l111I1l1.drawText(nickFont, string2, f9 + f7 + f6, BotScreen.centeredTextY(nickFont, f2, f4), i1111IIl1ll1l111lIIl111lIl);
            return;
        }
        if (f5 <= f3 - 8.0f) {
            ilIlll1llI1I11l11l111I1l1.drawText(nickFont, string2, f + (f3 - f5) / 2.0f, BotScreen.centeredTextY(nickFont, f2, f4), i1111IIl1ll1l111lIIl111lIl);
            return;
        }
        ilIlll1llI1I11l11l111I1l1.drawText(connectIconFont, string, f + (f3 - f7) / 2.0f, BotScreen.centeredTextY(connectIconFont, f2, f4), i1111IIl1ll1l111lIIl111lIl);
    }

    private static void trimLeadingWhitespace(List<StyledTextFragment> list) {
        while (!list.isEmpty() && list.get(0).isWhitespace()) {
            list.remove(0);
        }
    }

    private int parseRctAnarchy() {
        String string = this.bulkActionInput.getText().trim();
        if (string.isEmpty()) {
            return -1;
        }
        try {
            int n = Integer.parseInt(string);
            return n >= 1 && n <= 66 ? n : -1;
        }
        catch (NumberFormatException numberFormatException) {
            return -1;
        }
    }

    private void focusTextBox(TextBox ill11II1Il1IIlI1Il, double range, double d2) {
        ill11II1Il1IIlI1Il.onMouseClicked(range, d2, ll1111Il1l1l1lII111.vZ);
        if (!ill11II1Il1IIlI1Il.isSelected()) {
            ill11II1Il1IIlI1Il.I1lIl1II11ll111l1lI1Il(true);
            ill11II1Il1IIlI1Il.lIIl1llIlI1I11Il1I1Illll(false);
        }
    }

    private String moduleMenuBotName() {
        if (this.moduleMenuBotName == null) {
            return null;
        }
        for (String string : HeadlessBots.allNames()) {
            if (!string.equalsIgnoreCase(this.moduleMenuBotName)) continue;
            return string;
        }
        return null;
    }

    private static float proxyPanelRenderX(float f, float f2) {
        return f - 8.0f - 156.0f * f2;
    }

    @Override
    public void render(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, float f, float f2) {
        if (__avt == 23070) {
            if (!Bot.ll111l111l1IIIll11I1I.isEnabled()) {
                this.renderTop(ilIlll1llI1I11l11l111I1l1, f, f2);
            }
            return;
        }
        throw new IllegalStateException();
    }

    private void syncBulkActionInputRules() {
        switch (this.bulkAction.ordinal()) {
            case 2: {
                this.bulkActionInput.II1Il11l111II11IIl(TextBox.II1Il11l111II11IIl.Ro);
                this.bulkActionInput.setMaxLength(2);
                break;
            }
            case 0: {
                this.bulkActionInput.II1Il11l111II11IIl(TextBox.II1Il11l111II11IIl.Rm);
                this.bulkActionInput.setMaxLength(256);
                break;
            }
            case 1: {
                this.bulkActionInput.II1Il11l111II11IIl(TextBox.II1Il11l111II11IIl.Ri);
                this.bulkActionInput.setMaxLength(256);
            }
        }
    }

    private List<String[]> statusLines(BotClient botClient) {
        BotWorld botWorld;
        ArrayList<String[]> arrayList = new ArrayList<String[]>();
        arrayList.add(new String[]{"Server", botClient.getAddress()});
        BotPlayer botPlayer = botClient.getPlayer();
        if (botPlayer != null) {
            arrayList.add(new String[]{"Health", String.format(Locale.ROOT, "%.1f", Float.valueOf(botPlayer.getHealth()))});
            arrayList.add(new String[]{"Pos", (int)botPlayer.getX() + " " + (int)botPlayer.getY() + " " + (int)botPlayer.getZ()});
        }
        if ((botWorld = botClient.getWorld()) != null) {
            arrayList.add(new String[]{"World", botWorld.getRegistryKey().getValue().getPath()});
        }
        arrayList.add(new String[]{"RCT", botClient.getRct().isActive() ? "active" : "idle"});
        StringBuilder stringBuilder = new StringBuilder();
        for (BotModule botModule : botClient.getModules().getModules()) {
            if (!botModule.isEnabled()) continue;
            if (stringBuilder.length() > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(botModule.getName());
        }
        arrayList.add(new String[]{"Modules", stringBuilder.length() == 0 ? "-" : stringBuilder.toString()});
        return arrayList;
    }

    private static float proxyPanelMaxScroll(int n) {
        return Math.max(0.0f, BotScreen.proxyPanelContentHeight(n) - 161.0f);
    }

    private void openModuleMenu(String string, float f, float f2) {
        if (string == null) {
            this.closeModuleMenu();
            return;
        }
        this.versionMenuOpen = false;
        this.moduleMenuAnimation.l1I1IlllIlI(0.0f);
        this.moduleMenuBotName = string;
        this.moduleMenuX = f + 227.0f + 3.0f;
        this.moduleMenuY = f2;
    }

    public void renderTop(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, float f, float f2) {
        float f3 = ((float)GC.getWindow().getScaledWidth() - 480.0f) / 2.0f;
        float f4 = ((float)GC.getWindow().getScaledHeight() - 320.0f) / 2.0f;
        float f5 = this.screenAnimation.II1Il11l111II11IIl(this.closing ? 0.0f : 1.0f);
        if (this.closing && this.screenAnimation.isDone() && f5 <= 0.001f) {
            GC.setScreen(null);
            return;
        }
        float f6 = BotScreen.clamp01(f5);
        float f7 = f3 + 240.0f;
        float f8 = f4 + 160.0f;
        float f9 = this.closing ? f6 : f5;
        float f10 = 0.88f + 0.120000005f * f9;
        float f11 = 10.0f * (1.0f - f6);
        float f12 = (f - f7) / f10 + f7;
        float f13 = (f2 - f8 - f11) / f10 + f8;
        ilIlll1llI1I11l11l111I1l1.getMatrices().pushMatrix();
        ilIlll1llI1I11l11l111I1l1.getMatrices().translate(f7, f8 + f11);
        ilIlll1llI1I11l11l111I1l1.getMatrices().scale(f10, f10);
        ilIlll1llI1I11l11l111I1l1.getMatrices().translate(-f7, -f8);
        RenderState.lllllll1ll11I();
        RenderState.Il1IIlI1II1lIl11();
        this.renderProxyPanel(ilIlll1llI1I11l11l111I1l1, f3, f4, f6, f12, f13);
        this.renderPanels(ilIlll1llI1I11l11l111I1l1, f3, f4, f6, f12, f13);
        this.renderProxyPanelButton(ilIlll1llI1I11l11l111I1l1, f3, f4, f6, f12, f13);
        RenderState.IIlIlll11I1III1IIlIl111111ll(1.0f, 1.0f, 1.0f, 1.0f);
        ilIlll1llI1I11l11l111I1l1.getMatrices().popMatrix();
    }

    private void renderVersionMenu(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, float f, float f2, float f3, float f4, float f5, ZenithStyle zenithStyle) {
        if (!this.versionMenuOpen) {
            return;
        }
        if (this.selectedBotName == null) {
            this.versionMenuOpen = false;
            return;
        }
        float f6 = this.versionMenuX(f);
        float f7 = this.versionMenuAnimation.II1Il11l111II11IIl(1.0f);
        float f8 = f3 * BotScreen.clamp01(f7);
        float f9 = this.versionMenuY(f2) + (1.0f - f7) * 6.0f;
        float f10 = this.versionMenuViewportHeight();
        float f11 = 8.0f + f10;
        IlI111l1l1IlllIIl111I1Il1IIl.I1lIIII1III1lIlIl1l(l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl((Matrix3x2fc)ilIlll1llI1I11l11l111I1l1.getMatrices()), f6, f9 + 5.0f, 72.0f, f11, 18.0f, moduleMenuRadius, shadowColor.I1lllIIlIlll(f8));
        IlI111l1l1IlllIIl111I1Il1IIl.l1I1IlllIlI(l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl((Matrix3x2fc)ilIlll1llI1I11l11l111I1l1.getMatrices()), f6, f9, 72.0f, f11, 16.0f, moduleMenuRadius, blurColor.I1lllIIlIlll(f8), true, false);
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f6, f9, 72.0f, f11, moduleMenuRadius, zenithStyle.getRightBackground().lI11lIl11Il11111llll().I1lllIIlIlll(f8));
        this.versionMenuScroll = Math.max(0.0f, Math.min(this.versionMenuScroll, this.versionMenuMaxScroll()));
        float f12 = 16.0f;
        float f13 = f9 + 4.0f;
        int n = this.selectedProtocolVersion();
        ilIlll1llI1I11l11l111I1l1.enableScissor(f6, f13, f6 + 72.0f, f13 + f10);
        float f14 = f13 - this.versionMenuScroll;
        for (BotProtocolVersions.Entry entry : BotProtocolVersions.ENTRIES) {
            if (f14 + 14.0f >= f13 && f14 <= f13 + f10) {
                boolean bl = entry.protocol() == n;
                boolean bl2 = f4 >= f6 + 4.0f && f4 <= f6 + 72.0f - 4.0f && f5 >= Math.max(f14, f13) && f5 <= Math.min(f14 + 14.0f, f13 + f10);
                Color i1111IIl1ll1l111lIIl111lIl = (bl ? zenithStyle.getPrimaryColor().lI11lIl11Il11111llll().IlI11I1llI1IIlIIIIlII1l1(42) : zenithStyle.getSurfaceDisableBackground().lI11lIl11Il11111llll()).IllI1l1l1(zenithStyle.getPrimaryColor().lI11lIl11Il11111llll(), bl2 ? 0.12f : 0.0f);
                ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f6 + 4.0f, f14, 64.0f, 14.0f, moduleMenuRowRadius, i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll(f8));
                Color i1111IIl1ll1l111lIIl111lIl2 = bl ? zenithStyle.getPrimaryColor().lI11lIl11Il11111llll() : zenithStyle.getTextSecondary().lI11lIl11Il11111llll();
                ilIlll1llI1I11l11l111I1l1.drawText(versionFont, entry.label(), f6 + 4.0f + 5.0f, BotScreen.centeredTextY(versionFont, f14, 14.0f), i1111IIl1ll1l111lIIl111lIl2.I1lllIIlIlll(f8));
            }
            f14 += f12;
        }
        ilIlll1llI1I11l11l111I1l1.disableScissor();
    }

    private static float proxyPanelCloseHitY(float f) {
        return f + 6.5f;
    }

    private static int serverLabel() {
        return 0;
    }

    private float versionMenuX(float f) {
        return Math.min(this.versionChipLeftX(f), f + 480.0f - 4.0f - 72.0f);
    }

    private static String proxyNoneKey() {
        return "__none__";
    }

    private void refreshSelection(List<String> list) {
        if (this.selectedBotName != null) {
            for (String string : list) {
                if (!string.equalsIgnoreCase(this.selectedBotName)) continue;
                if (!string.equals(this.selectedBotName)) {
                    this.selectedBotName = string;
                }
                return;
            }
            this.selectedBotName = null;
        }
        for (String string : this.selectedNames) {
            for (String string2 : list) {
                if (!string2.equalsIgnoreCase(string)) continue;
                this.selectedBotName = string2;
                return;
            }
        }
    }

    private int selectedProtocolVersion() {
        return this.selectedBotName == null ? -1 : HeadlessBots.getProtocolVersion(this.selectedBotName);
    }

    private static float proxyPanelScrollbarX(float f) {
        return f + 156.0f - 4.0f - 1.0f;
    }

    private float versionMenuMaxScroll() {
        float f = 16.0f;
        float f2 = (float)BotProtocolVersions.ENTRIES.size() * f - 2.0f;
        return Math.max(0.0f, f2 - this.versionMenuViewportHeight());
    }

    @Override
    protected void init() {
        if (__avt == 23070) {
            Object object;
            super.init();
            this.closing = false;
            this.screenAnimation.IllI1l1l1(300L);
            this.screenAnimation.II1Il11l111II11IIl(Ill111IlI11l.l1IlI1lll);
            this.screenAnimation.l1I1IlllIlI(0.0f);
            this.screenAnimation.II1Il11l111II11IIl(1.0f);
            this.moduleMenuAnimation.l1I1IlllIlI(this.moduleMenuBotName == null ? 0.0f : 1.0f);
            this.versionMenuAnimation.l1I1IlllIlI(this.versionMenuOpen ? 1.0f : 0.0f);
            this.connectButtonWidth = 23.0f;
            this.chatInput.l1l11lll1IIIlll11I1IIlI(BotScreen.tr("module.bot.message"));
            this.connectInput.l1l11lll1IIIlll11I1IIlI(BotScreen.tr("module.bot.connectTo"));
            this.connectInput.II1Il11l111II11IIl(TextBox.II1Il11l111II11IIl.Rm);
            if (this.connectInput.getText().isBlank() && (object = GC.getCurrentServerEntry()) != null && ((ServerInfo)object).address != null && !((ServerInfo)object).address.isBlank()) {
                this.connectInput.setText(((ServerInfo)object).address.trim());
                this.connectInput.llIl1l1lII1IllIIlI1(this.connectInput.getText().length());
            }
            this.addInput.l1l11lll1IIIlll11I1IIlI(BotScreen.tr("module.bot.add"));
            this.addInput.II1Il11l111II11IIl(TextBox.II1Il11l111II11IIl.Rl);
            this.addInput.setMaxLength(16);
            this.searchInput.l1l11lll1IIIlll11I1IIlI(BotScreen.tr("module.bot.search"));
            this.bulkActionInput.setMaxLength(256);
            this.proxyManagerInput.l1l11lll1IIIlll11I1IIlI(BotScreen.tr("module.bot.proxy"));
            this.proxyManagerInput.setMaxLength(256);
            this.proxyManagerInput.II1Il11l111II11IIl(TextBox.II1Il11l111II11IIl.Ri);
            if (this.selectedBotName == null && !(object = HeadlessBots.allNames()).isEmpty()) {
                this.selectedBotName = (String)object.get(0);
            }
            if (this.selectedBotName != null && this.selectedNames.isEmpty()) {
                this.selectedNames.add(this.selectedBotName);
            }
            return;
        }
        throw new IllegalStateException();
    }

    private static String fitTextUncached(Font font, String string, float f) {
        int n;
        if (font.width(string) <= f) {
            return string;
        }
        String string2 = "...";
        for (n = string.length(); n > 0 && font.width(string.substring(0, n) + string2) > f; --n) {
        }
        return n <= 0 ? string2 : string.substring(0, n) + string2;
    }

    private void renderProxyPanelButton(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, float f, float f2, float f3, float f4, float f5) {
        ZenithStyle zenithStyle = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
        if (zenithStyle == null) {
            return;
        }
        float f6 = this.proxyPanelAnimation.I1IlII1l1l1lll();
        float f7 = BotScreen.proxyPanelButtonX(f);
        float f8 = BotScreen.proxyPanelButtonY(f2);
        boolean bl = f4 >= f7 && f4 <= f7 + 18.0f && f5 >= f8 && f5 <= f8 + 18.0f;
        Color i1111IIl1ll1l111lIIl111lIl = (this.proxyPanelOpen ? zenithStyle.getHeaderDisableBackground().lI11lIl11Il11111llll() : zenithStyle.getDisableActiveBg().lI11lIl11Il11111llll()).IllI1l1l1(zenithStyle.getPrimaryColor().lI11lIl11Il11111llll(), bl || this.proxyPanelOpen ? 0.18f : 0.0f);
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f7, f8, 18.0f, 18.0f, proxyPanelButtonRadius, i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll(f3));
        float f9 = connectIconFont.width("Z");
        ilIlll1llI1I11l11l111I1l1.drawText(connectIconFont, "Z", f7 + (18.0f - f9) / 2.0f, BotScreen.centeredTextY(connectIconFont, f8, 18.0f), zenithStyle.getTextSecondary().lI11lIl11Il11111llll().IllI1l1l1(zenithStyle.getPrimaryColor().lI11lIl11Il11111llll(), f6 > 0.01f ? 1.0f : 0.0f).I1lllIIlIlll(f3));
    }

    private static List<Text> wrapText(Text text, Font font, float f) {
        ArrayList<Text> arrayList = new ArrayList<Text>();
        ArrayList<StyledTextFragment> arrayList2 = new ArrayList<StyledTextFragment>();
        float f2 = 0.0f;
        int n = -1;
        for (StyledTextFragment styledTextFragment : BotScreen.splitTextToGlyphs(text)) {
            if (styledTextFragment.isLineBreak()) {
                BotScreen.addWrappedLine(arrayList, arrayList2);
                arrayList2.clear();
                f2 = 0.0f;
                n = -1;
                continue;
            }
            if (arrayList2.isEmpty() && styledTextFragment.isWhitespace()) continue;
            arrayList2.add(styledTextFragment);
            f2 += styledTextFragment.width(font);
            if (styledTextFragment.isWhitespace()) {
                n = arrayList2.size() - 1;
            }
            if (!(f > 0.0f) || !(f2 > f) || arrayList2.size() <= 1) continue;
            if (n > 0) {
                BotScreen.addWrappedLine(arrayList, arrayList2.subList(0, n));
                arrayList2 = new ArrayList(arrayList2.subList(n + 1, arrayList2.size()));
                BotScreen.trimLeadingWhitespace(arrayList2);
            } else {
                StyledTextFragment styledTextFragment2 = (StyledTextFragment)arrayList2.remove(arrayList2.size() - 1);
                BotScreen.addWrappedLine(arrayList, arrayList2);
                arrayList2 = new ArrayList();
                if (!styledTextFragment2.isWhitespace()) {
                    arrayList2.add(styledTextFragment2);
                }
            }
            f2 = BotScreen.textWidth(arrayList2, font);
            n = BotScreen.lastWhitespace(arrayList2);
        }
        BotScreen.addWrappedLine(arrayList, arrayList2);
        return arrayList;
    }

    private boolean handleVersionMenuClick(double range, double d2, float f, float f2) {
        boolean bl;
        if (!this.versionMenuOpen) {
            return false;
        }
        float f3 = this.versionMenuX(f);
        float f4 = this.versionMenuY(f2);
        float f5 = this.versionMenuViewportHeight();
        float f6 = 8.0f + f5;
        boolean bl2 = bl = range >= (double)f3 && range <= (double)(f3 + 72.0f) && d2 >= (double)f4 && d2 <= (double)(f4 + f6);
        if (!bl) {
            this.versionMenuOpen = false;
            return false;
        }
        float f7 = 16.0f;
        float f8 = (float)d2 - (f4 + 4.0f) + this.versionMenuScroll;
        int n = (int)Math.floor(f8 / f7);
        List<BotProtocolVersions.Entry> list = BotProtocolVersions.ENTRIES;
        if (n >= 0 && n < list.size() && f8 - (float)n * f7 <= 14.0f) {
            this.applyVersionToSelection(list.get(n).protocol());
            this.versionMenuOpen = false;
        }
        return true;
    }

    private boolean selectionHasNoProxy() {
        List<String> list = this.selectionNames();
        if (list.isEmpty()) {
            return false;
        }
        for (String string : list) {
            if (!HeadlessBots.hasProxy(string)) continue;
            return false;
        }
        return true;
    }

    @Override
    public void close() {
        if (this.closing) {
            return;
        }
        this.screenAnimation.IllI1l1l1(220L);
        this.screenAnimation.II1Il11l111II11IIl(Ill111IlI11l.lll1IIll1Il1lIIIIIllI11I1l1l1);
        this.closing = true;
    }

    private static String tr(String string) {
        return II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate(string);
    }

    private boolean selectionUsesProxy(String string) {
        List<String> list = this.selectionNames();
        if (list.isEmpty() || string == null || string.isBlank()) {
            return false;
        }
        for (String string2 : list) {
            String string3 = HeadlessBots.getProxy(string2);
            if (string3 != null && string3.equalsIgnoreCase(string)) continue;
            return false;
        }
        return true;
    }

    private void renderPanelBlur(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, float f, float f2, float f3) {
        IlI111l1l1IlllIIl111I1Il1IIl.l1I1IlllIlI(l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl((Matrix3x2fc)ilIlll1llI1I11l11l111I1l1.getMatrices()), f, f2, 480.0f, 320.0f, 32.0f, panelRadius, blurColor.I1lllIIlIlll(f3), true, false);
    }

    private void pruneProxyHoverAnimations(List<String> list) {
        HashSet<String> hashSet = new HashSet<String>(list);
        hashSet.add(BotScreen.proxyNoneKey());
        this.proxyHoverAnims.keySet().removeIf(string -> !hashSet.contains(string));
    }

    private void rangeSelect(List<String> list, int n) {
        int n2;
        int n3 = -1;
        if (this.selectedBotName != null) {
            for (n2 = 0; n2 < list.size(); ++n2) {
                if (!list.get(n2).equalsIgnoreCase(this.selectedBotName)) continue;
                n3 = n2;
                break;
            }
        }
        if (n3 < 0) {
            this.selectOnly(list.get(n));
            this.chatScroll = 0.0f;
            return;
        }
        this.selectedNames.clear();
        for (n2 = Math.min(n3, n); n2 <= Math.max(n3, n); ++n2) {
            this.selectedNames.add(list.get(n2));
        }
    }

    private static float listContentHeight(int n) {
        return n <= 0 ? 0.0f : (float)n * 25.0f - 2.0f;
    }

    private static float proxyPanelContentHeight(int n) {
        return n <= 0 ? 0.0f : (float)n * 25.0f - 2.0f;
    }

    private static float centeredTextY(Font font, float f, float f2) {
        FontData.MetricsData metricsData = font.getFont().getMetrics();
        float f3 = (metricsData.ascender() - metricsData.descender()) * font.getSize();
        return f + (f2 - f3) / 2.0f;
    }

    private static void trimTrailingWhitespace(List<StyledTextFragment> list) {
        while (!list.isEmpty() && list.get(list.size() - 1).isWhitespace()) {
            list.remove(list.size() - 1);
        }
    }

    private void renderPreview(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, BotClient botClient, float f, float f2, float f3) {
        if (this.previewClient != botClient) {
            this.closePreview();
            this.previewClient = botClient;
            this.previewView = new BotWorldView(botClient);
        }
        double range = GC.getWindow().getScaleFactor();
        int n = (int)(232.0 * range);
        int n2 = (int)(130.5 * range);
        Il1III11llIlIlIl1l1IlI1IIlI.flush();
        if (this.previewView.renderToFbo(n, n2)) {
            IlI111l1l1IlllIIl111I1Il1IIl.II1Il11l111II11IIl(l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl((Matrix3x2fc)ilIlll1llI1I11l11l111I1l1.getMatrices()), this.previewView.getColorAttachment(), f, f2, 232.0f, 130.5f, headerRadius, Color.Sa.I1lllIIlIlll(f3), 0.0f, 1.0f, 1.0f, 0.0f);
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f, f2, 232.0f, 130.5f, headerRadius, new Color(10, 10, 14, 150).I1lllIIlIlll(f3));
        }
    }

    private void clearMainInputFocus() {
        this.chatInput.I1lIl1II11ll111l1lI1Il(false);
        this.connectInput.I1lIl1II11ll111l1lI1Il(false);
        this.addInput.I1lIl1II11ll111l1lI1Il(false);
        this.searchInput.I1lIl1II11ll111l1lI1Il(false);
        this.bulkActionInput.I1lIl1II11ll111l1lI1Il(false);
    }

    private void renderProxyPanelInput(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, ZenithStyle zenithStyle, float f, float f2, float f3) {
        float f4 = f + 4.0f;
        float f5 = 126.0f;
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f4, f2, f5, 18.0f, headerRadius, zenithStyle.getHeaderHudBackground().lI11lIl11Il11111llll().I1lllIIlIlll(f3));
        this.proxyManagerInput.setWidth(f5 - 16.0f);
        this.proxyManagerInput.II1Il11l111II11IIl(ilIlll1llI1I11l11l111I1l1, f4 + 8.0f, BotScreen.centeredTextY(nickFont, f2, 18.0f), zenithStyle.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(f3), zenithStyle.getTextSecondary().lI11lIl11Il11111llll().I1lllIIlIlll(f3));
        float f6 = f4 + f5 + 4.0f;
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f6, f2, 18.0f, 18.0f, headerRadius, zenithStyle.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(0.25f).I1lllIIlIlll(f3));
        float f7 = botIconFont.width(addIcon);
        ilIlll1llI1I11l11l111I1l1.drawText(botIconFont, addIcon, f6 + (18.0f - f7) / 2.0f + 1.0f, BotScreen.centeredTextY(botIconFont, f2, 18.0f), zenithStyle.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(f3));
    }

    private boolean isMultiSelectDown() {
        Window window = GC.getWindow();
        return InputUtil.isKeyPressed(window, 341) || InputUtil.isKeyPressed(window, 345) || InputUtil.isKeyPressed(window, 343) || InputUtil.isKeyPressed(window, 347);
    }

    private void selectOnly(String string) {
        this.selectedNames.clear();
        if (string != null) {
            this.selectedNames.add(string);
        }
        this.selectedBotName = string;
    }

    public boolean keyPressed(int n, int n2, int n3) {
        if (this.closing || !this.screenAnimation.isDone()) {
            return false;
        }
        if (this.proxyManagerInput.isSelected()) {
            if (n == 257 || n == 335) {
                this.addProxyFromManager();
                return true;
            }
            if (n == 256) {
                this.proxyManagerInput.I1lIl1II11ll111l1lI1Il(false);
                return true;
            }
            if (this.proxyManagerInput.keyPressed(n, n2, n3)) {
                return true;
            }
        }
        if (this.chatInput.isSelected()) {
            if (n == 257 || n == 335) {
                this.sendChatMessage();
                return true;
            }
            if (this.chatInput.keyPressed(n, n2, n3)) {
                return true;
            }
        }
        if (this.connectInput.isSelected()) {
            if (n == 257 || n == 335) {
                this.doConnect();
                return true;
            }
            if (this.connectInput.keyPressed(n, n2, n3)) {
                return true;
            }
        }
        if (this.addInput.isSelected()) {
            if (n == 257 || n == 335) {
                this.addBotFromSearch();
                return true;
            }
            if (this.addInput.keyPressed(n, n2, n3)) {
                return true;
            }
        }
        if (this.searchInput.isSelected() && this.searchInput.keyPressed(n, n2, n3)) {
            return true;
        }
        if (this.bulkActionInput.isSelected()) {
            if (n == 257 || n == 335) {
                this.executeBulkAction();
                return true;
            }
            if (n == 256) {
                this.bulkActionInput.I1lIl1II11ll111l1lI1Il(false);
                return true;
            }
            if (this.bulkActionInput.keyPressed(n, n2, n3)) {
                return true;
            }
        }
        if (n == 65 && (n3 & 0xA) != 0 && !this.anyInputSelected()) {
            this.selectAllVisible();
            return true;
        }
        return super.keyPressed(new KeyInput(n, n2, n3));
    }

    private boolean handleProxyPanelClick(double range, double d2, float f, float f2) {
        float f3 = BotScreen.proxyPanelButtonX(f);
        float f4 = BotScreen.proxyPanelButtonY(f2);
        if (range >= (double)f3 && range <= (double)(f3 + 18.0f) && d2 >= (double)f4 && d2 <= (double)(f4 + 18.0f)) {
            savedProxyPanelOpen = this.proxyPanelOpen = !this.proxyPanelOpen;
            this.proxyManagerInput.I1lIl1II11ll111l1lI1Il(false);
            return true;
        }
        float f5 = this.proxyPanelAnimation.I1IlII1l1l1lll();
        if (!this.proxyPanelOpen && f5 <= 0.001f) {
            return false;
        }
        float f6 = BotScreen.proxyPanelRenderX(f, Math.max(f5, this.proxyPanelOpen ? 1.0f : 0.0f));
        float f7 = BotScreen.proxyPanelY(f2);
        if (range < (double)f6 || range > (double)(f6 + 156.0f) || d2 < (double)f7 || d2 > (double)(f7 + 222.0f)) {
            return false;
        }
        float f8 = BotScreen.proxyPanelCloseHitX(f6);
        float f9 = BotScreen.proxyPanelCloseHitY(f7);
        if (range >= (double)f8 && range <= (double)(f8 + 14.0f) && d2 >= (double)f9 && d2 <= (double)(f9 + 14.0f)) {
            this.proxyPanelOpen = false;
            savedProxyPanelOpen = false;
            this.proxyManagerInput.I1lIl1II11ll111l1lI1Il(false);
            return true;
        }
        this.handleProxyPanelBodyClick(range, d2, f6, f7);
        return true;
    }

    private void doBulkConnect_R1() {
        List<String> list;
        String string = this.bulkActionInput.getText().trim();
        if (string.isBlank() && (list = GC.getCurrentServerEntry()) != null && ((ServerInfo)((Object)list)).address != null) {
            string = ((ServerInfo)((Object)list)).address.trim();
        }
        if (string.isBlank()) {
            string = HeadlessBots.getLastAddress();
        }
        if (string.isBlank()) {
            return;
        }
        list = this.offlineBotNames();
        if (list.isEmpty()) {
            return;
        }
        ServerAddress serverAddress = ServerAddress.parse(string);
        HeadlessBots.connectAll((Collection<String>)list, serverAddress.getAddress(), serverAddress.getPort());
        this.bulkActionInput.setText("");
        this.bulkActionInput.llIl1l1lII1IllIIlI1(0);
        this.bulkActionInput.I1lIl1II11ll111l1lI1Il(false);
    }

    private static float listMaxScroll(int n) {
        return Math.max(0.0f, BotScreen.listContentHeight(n) - 211.0f);
    }

    private static List<StyledTextFragment> splitTextToGlyphs(Text text) {
        ArrayList<StyledTextFragment> arrayList = new ArrayList<StyledTextFragment>();
        text.visit((style, string) -> {
            int n = 0;
            while (n < string.length()) {
                int n2 = string.codePointAt(n);
                int n3 = n + Character.charCount(n2);
                arrayList.add(new StyledTextFragment(string.substring(n, n3), style));
                n = n3;
            }
            return Optional.empty();
        }, Style.EMPTY);
        return arrayList;
    }

    private boolean isShiftDown() {
        Window window = GC.getWindow();
        return InputUtil.isKeyPressed(window, 340) || InputUtil.isKeyPressed(window, 344);
    }

    private static float proxyPanelButtonY(float f) {
        return f + 4.0f + 2.5f;
    }

    private void renderProxyPanelList(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, ZenithStyle zenithStyle, float f, float f2, float f3, float f4, float f5) {
        List<String> list = HeadlessBots.getProxyPool();
        this.pruneProxyHoverAnimations(list);
        int n = list.size() + 1;
        this.proxyPanelScroll = Math.max(0.0f, Math.min(this.proxyPanelScroll, BotScreen.proxyPanelMaxScroll(n)));
        float f6 = f + 4.0f;
        float f7 = BotScreen.proxyPanelRowWidth();
        float f8 = f2 + 161.0f;
        ilIlll1llI1I11l11l111I1l1.enableScissor(f6, f2, f6 + f7, f8);
        float f9 = f2 - this.proxyPanelScroll;
        this.renderProxyPanelRow(ilIlll1llI1I11l11l111I1l1, BotScreen.proxyNoneKey(), BotScreen.tr("module.bot.proxyNone"), this.noProxyCount(), this.selectionHasNoProxy(), false, f6, f9, f7, f2, f8, f3, f4, f5, zenithStyle);
        f9 += 25.0f;
        for (String string : list) {
            this.renderProxyPanelRow(ilIlll1llI1I11l11l111I1l1, string, string, HeadlessBots.getProxyUseCount(string), this.selectionUsesProxy(string), true, f6, f9, f7, f2, f8, f3, f4, f5, zenithStyle);
            f9 += 25.0f;
        }
        ilIlll1llI1I11l11l111I1l1.disableScissor();
        float f10 = BotScreen.proxyPanelScrollbarX(f);
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f10, f2, 1.0f, 161.0f, scrollbarRadius, zenithStyle.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(f3 * 0.65f));
        if (BotScreen.proxyPanelMaxScroll(n) > 0.0f) {
            float f11 = BotScreen.proxyPanelContentHeight(n);
            float f12 = Math.max(16.0f, 25921.0f / f11);
            float f13 = f2 + this.proxyPanelScroll / BotScreen.proxyPanelMaxScroll(n) * (161.0f - f12);
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f10, f13, 1.0f, f12, scrollbarRadius, zenithStyle.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(f3));
        }
    }

    private static float textWidth(List<StyledTextFragment> list, Font font) {
        float f = 0.0f;
        for (StyledTextFragment styledTextFragment : list) {
            f += styledTextFragment.width(font);
        }
        return f;
    }

    @Override
    public void onMouseClicked(double range, double d2, ll1111Il1l1l1lII111 ll1111Il1l1l1lII1112) {
        float f;
        float f2;
        float f3;
        if (this.closing || !this.screenAnimation.isDone()) {
            return;
        }
        if (ll1111Il1l1l1lII1112 == ll1111Il1l1l1lII111.wa) {
            f3 = ((float)GC.getWindow().getScaledWidth() - 480.0f) / 2.0f;
            f2 = ((float)GC.getWindow().getScaledHeight() - 320.0f) / 2.0f;
            List<String> list = this.visibleBots();
            float f4 = f2 + 58.0f;
            f = f4 + 211.0f;
            for (int i = 0; i < list.size(); ++i) {
                float f5 = f4 + (float)i * 25.0f - this.listScroll;
                if (!(d2 >= (double)f4) || !(d2 <= (double)f) || !(range >= (double)(f3 + 4.0f)) || !(range <= (double)(f3 + 4.0f + 227.0f)) || !(d2 >= (double)f5) || !(d2 <= (double)(f5 + 23.0f))) continue;
                this.openModuleMenu(list.get(i), f3 + 4.0f, f5);
                return;
            }
            this.closeModuleMenu();
        }
        if (ll1111Il1l1l1lII1112 == ll1111Il1l1l1lII111.vZ) {
            boolean bl;
            float f6;
            int n;
            float f7;
            float f8;
            int n2;
            boolean bl2;
            boolean bl3;
            boolean bl4;
            f3 = ((float)GC.getWindow().getScaledWidth() - 480.0f) / 2.0f;
            if (this.handleProxyPanelClick(range, d2, f3, f2 = ((float)GC.getWindow().getScaledHeight() - 320.0f) / 2.0f)) {
                return;
            }
            this.proxyManagerInput.I1lIl1II11ll111l1lI1Il(false);
            if (this.handleModuleMenuClick(range, d2)) {
                return;
            }
            if (this.handleVersionMenuClick(range, d2, f3, f2)) {
                return;
            }
            float f9 = f2 + 31.0f;
            boolean bl5 = d2 >= (double)f9 && d2 <= (double)(f9 + 23.0f);
            f = f3 + 4.0f;
            float f10 = f + 114.0f - 23.0f;
            boolean bl6 = bl4 = bl5 && range >= (double)f && range <= (double)(f + 114.0f);
            if (bl4 && range >= (double)f10) {
                this.bulkActionInput.I1lIl1II11ll111l1lI1Il(false);
                this.addBotFromSearch();
                return;
            }
            boolean bl7 = bl3 = bl4 && range < (double)f10;
            if (bl3) {
                this.focusTextBox(this.addInput, range, d2);
                this.chatInput.I1lIl1II11ll111l1lI1Il(false);
                this.connectInput.I1lIl1II11ll111l1lI1Il(false);
                this.searchInput.I1lIl1II11ll111l1lI1Il(false);
                this.bulkActionInput.I1lIl1II11ll111l1lI1Il(false);
                return;
            }
            this.addInput.I1lIl1II11ll111l1lI1Il(false);
            float f11 = f + 114.0f + 4.0f;
            boolean bl8 = bl2 = bl5 && range >= (double)f11 && range <= (double)(f11 + 114.0f);
            if (bl2) {
                this.focusTextBox(this.searchInput, range, d2);
                this.chatInput.I1lIl1II11ll111l1lI1Il(false);
                this.connectInput.I1lIl1II11ll111l1lI1Il(false);
                this.addInput.I1lIl1II11ll111l1lI1Il(false);
                this.bulkActionInput.I1lIl1II11ll111l1lI1Il(false);
                return;
            }
            this.searchInput.I1lIl1II11ll111l1lI1Il(false);
            float f12 = f2 + 275.0f;
            boolean bl9 = d2 >= (double)f12 && d2 <= (double)(f12 + 14.0f);
            float f13 = BotScreen.bulkActionModeStartX(f3);
            float f14 = f3 + 4.0f + 232.0f;
            if (bl9 && range >= (double)f13 && range <= (double)f14) {
                BulkAction[] bulkActionArray = BulkAction.values();
                n2 = bulkActionArray.length;
                for (int i = 0; i < n2; ++i) {
                    BulkAction bulkAction = bulkActionArray[i];
                    if (range >= (double)f13 && range <= (double)(f13 + 14.0f)) {
                        if (this.bulkAction != bulkAction) {
                            this.bulkActionInput.setText("");
                            this.bulkActionInput.llIl1l1lII1IllIIlI1(0);
                        }
                        this.bulkAction = bulkAction;
                        this.syncBulkActionInputRules();
                        this.clearMainInputFocus();
                        this.bulkActionInput.I1lIl1II11ll111l1lI1Il(true);
                        this.bulkActionInput.lIIl1llIlI1I11Il1I1Illll(false);
                        return;
                    }
                    f13 += 17.0f;
                }
            }
            int n3 = n2 = d2 >= (double)(f8 = f2 + 292.0f) && d2 <= (double)(f8 + 23.0f) ? 1 : 0;
            if (n2 != 0 && range >= (double)(f3 + 4.0f) && range <= (double)(f3 + 4.0f + 232.0f)) {
                float f15 = f3 + 4.0f;
                float f16 = 164.0f;
                f7 = f15 + f16 + 4.0f;
                if (range >= (double)f7) {
                    this.executeBulkAction();
                    return;
                }
                int n4 = n = range < (double)(f15 + f16) ? 1 : 0;
                if (n != 0) {
                    this.clearMainInputFocus();
                    this.focusTextBox(this.bulkActionInput, range, d2);
                } else {
                    this.bulkActionInput.I1lIl1II11ll111l1lI1Il(false);
                }
                if (n != 0) {
                    return;
                }
            }
            if (n2 != 0 && range >= (double)(f3 + 4.0f) && range <= (double)(f3 + 4.0f + 232.0f)) {
                this.chatInput.I1lIl1II11ll111l1lI1Il(false);
                this.connectInput.I1lIl1II11ll111l1lI1Il(false);
                this.addInput.I1lIl1II11ll111l1lI1Il(false);
                this.searchInput.I1lIl1II11ll111l1lI1Il(false);
                this.bulkActionInput.I1lIl1II11ll111l1lI1Il(false);
                return;
            }
            this.bulkActionInput.I1lIl1II11ll111l1lI1Il(false);
            List<String> list = this.visibleBots();
            float f17 = f2 + 58.0f;
            f7 = f17 + 211.0f;
            for (n = 0; n < list.size(); ++n) {
                f6 = f17 + (float)n * 25.0f - this.listScroll;
                if (!(d2 >= (double)f17) || !(d2 <= (double)f7) || !(range >= (double)(f3 + 4.0f)) || !(range <= (double)(f3 + 4.0f + 227.0f)) || !(d2 >= (double)f6) || !(d2 <= (double)(f6 + 23.0f))) continue;
                String string = list.get(n);
                if (this.isMultiSelectDown()) {
                    this.toggleSelection(string);
                    return;
                }
                if (this.isShiftDown()) {
                    this.rangeSelect(list, n);
                    return;
                }
                if (range <= (double)(f3 + 4.0f + 23.0f)) {
                    HeadlessBots.remove(string);
                    this.rowAnims.remove(string);
                    this.selectedNames.remove(string);
                    if (string.equals(this.selectedBotName)) {
                        this.chatScroll = 0.0f;
                        this.selectedBotName = null;
                        Iterator iterator2 = this.selectedNames.iterator();
                        if (iterator2.hasNext()) {
                            String string2;
                            this.selectedBotName = string2 = (String)iterator2.next();
                        }
                        if (this.selectedBotName == null && this.selectedNames.isEmpty() && !(iterator2 = HeadlessBots.allNames()).isEmpty()) {
                            this.selectOnly((String)iterator2.get(0));
                        }
                    }
                    return;
                }
                if (HeadlessBots.isOnline(string) && range >= (double)(f3 + 4.0f + 227.0f - 64.0f)) {
                    HeadlessBots.disconnect(string);
                    return;
                }
                this.selectOnly(string);
                this.chatScroll = 0.0f;
                return;
            }
            float f18 = f3 + 319.0f;
            f6 = f2 + 4.0f;
            boolean bl10 = range >= (double)f18 && range <= (double)(f18 + 157.0f) && d2 >= (double)f6 && d2 <= (double)(f6 + 23.0f);
            float f19 = f18 + 157.0f - this.connectButtonWidth;
            if (bl10 && range >= (double)f19) {
                BotClient botClient = this.selectedClient();
                if (botClient != null && botClient.isJoined()) {
                    GC.setScreen(new BotControlScreen(botClient.getName()));
                } else {
                    this.doConnect();
                }
                return;
            }
            float f20 = f19 - 4.0f - 34.0f;
            if (bl10 && range >= (double)f20) {
                boolean bl11 = this.versionMenuOpen = !this.versionMenuOpen;
                if (this.versionMenuOpen) {
                    this.versionMenuAnimation.l1I1IlllIlI(0.0f);
                }
                this.versionMenuScroll = 0.0f;
                this.clearMainInputFocus();
                return;
            }
            boolean bl12 = bl = bl10 && range < (double)f20;
            if (bl) {
                this.focusTextBox(this.connectInput, range, d2);
                this.chatInput.I1lIl1II11ll111l1lI1Il(false);
                return;
            }
            this.connectInput.I1lIl1II11ll111l1lI1Il(false);
            BotClient botClient = this.selectedClient();
            if (botClient != null && botClient.isJoined()) {
                boolean bl13;
                float f21 = f3 + 244.0f;
                float f22 = f2 + 39.0f + 130.5f + 4.0f + 107.5f + 4.0f;
                float f23 = f21 + 232.0f - 48.0f;
                if (range >= (double)f23 && range <= (double)(f23 + 48.0f) && d2 >= (double)f22 && d2 <= (double)(f22 + 23.0f)) {
                    this.sendChatMessage();
                    return;
                }
                boolean bl14 = bl13 = range >= (double)f21 && range <= (double)(f21 + 232.0f) && d2 >= (double)f22 && d2 <= (double)(f22 + 23.0f);
                if (bl13) {
                    this.focusTextBox(this.chatInput, range, d2);
                    return;
                }
                this.chatInput.I1lIl1II11ll111l1lI1Il(false);
            }
        }
        super.onMouseClicked(range, d2, ll1111Il1l1l1lII1112);
    }

    private void closePreview() {
        if (this.previewView != null) {
            this.previewView.close();
            this.previewView = null;
        }
        this.previewClient = null;
    }

    private float versionChipLeftX(float f) {
        return f + 319.0f + 157.0f - this.connectButtonWidth - 4.0f - 34.0f;
    }

    private void renderStatusPanel(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, BotClient botClient, float f, float f2, float f3, ZenithStyle zenithStyle) {
        float f4 = f + 8.0f;
        float f5 = f2 + 8.0f;
        float f6 = BotScreen.lineHeight(nickFont) + 4.0f;
        ilIlll1llI1I11l11l111I1l1.drawText(nickFont, botClient.getName(), f4, f5, zenithStyle.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(f3));
        String string = botClient.getPhase().name();
        float f7 = roleFont.width(string);
        float f8 = f7 + 8.0f;
        float f9 = f + 232.0f - 8.0f - f8;
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f9, f5 - 1.5f, f8, 10.0f, roleBadgeRadius, zenithStyle.getPrimaryColor().lI11lIl11Il11111llll().IlI11I1llI1IIlIIIIlII1l1(34).I1lllIIlIlll(f3));
        ilIlll1llI1I11l11l111I1l1.drawText(roleFont, string, f9 + 4.0f, f5, zenithStyle.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(f3));
        f5 += f6 + 4.0f;
        this.renderBotScoreboard(ilIlll1llI1I11l11l111I1l1, botClient, f, f2, f3, zenithStyle);
    }

    private void renderRowModuleBadges(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, String string, float f, float f2, float f3, float f4, ZenithStyle zenithStyle) {
        float f5 = f;
        float f6 = f3 + 6.5f;
        int n = 0;
        for (String string2 : BotModuleManager.supportedModuleNames()) {
            if (!this.isBotModuleEnabled(string, string2)) continue;
            String string3 = this.shortModuleName(string2);
            float f7 = moduleMenuFont.width(string3) + 7.0f;
            if (f5 + f7 > f2 || n >= 2) break;
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f5, f6, f7, 10.0f, roleBadgeRadius, zenithStyle.getPrimaryColor().lI11lIl11Il11111llll().IlI11I1llI1IIlIIIIlII1l1(34).I1lllIIlIlll(f4));
            ilIlll1llI1I11l11l111I1l1.drawText(moduleMenuFont, string3, f5 + 3.5f, BotScreen.centeredTextY(moduleMenuFont, f6, 10.0f), zenithStyle.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
            f5 += f7 + 3.0f;
            ++n;
        }
    }

    private void applyProxyToSelection(String string) {
        String string2;
        String string3 = string2 = string == null ? "" : string.trim();
        if (!string2.isBlank()) {
            HeadlessBots.addProxy(string2);
        }
        for (String string4 : this.selectionNames()) {
            HeadlessBots.setProxy(string4, string2);
        }
        this.proxyManagerInput.I1lIl1II11ll111l1lI1Il(false);
    }

    @Override
    public void removed() {
        this.closePreview();
        ServerIconCache.clear();
        BotAvatarCache.clear();
        super.removed();
    }

    @Override
    public boolean keyPressed(KeyInput input) {
        return this.keyPressed(input.key(), input.scancode(), input.modifiers());
    }

    private void handleProxyPanelBodyClick(double range, double d2, float f, float f2) {
        float f3 = f2 + 31.0f;
        float f4 = f + 4.0f;
        float f5 = 126.0f;
        float f6 = f4 + f5 + 4.0f;
        if (d2 >= (double)f3 && d2 <= (double)(f3 + 18.0f)) {
            if (range >= (double)f6 && range <= (double)(f6 + 18.0f)) {
                this.addProxyFromManager();
                this.proxyManagerInput.I1lIl1II11ll111l1lI1Il(false);
                return;
            }
            if (range >= (double)f4 && range <= (double)(f4 + f5)) {
                this.focusTextBox(this.proxyManagerInput, range, d2);
                this.clearMainInputFocus();
                return;
            }
            this.proxyManagerInput.I1lIl1II11ll111l1lI1Il(false);
            return;
        }
        float f7 = f2 + 53.0f;
        float f8 = BotScreen.proxyPanelRowWidth();
        if (range < (double)f4 || range > (double)(f4 + f8) || d2 < (double)f7 || d2 > (double)(f7 + 161.0f)) {
            this.proxyManagerInput.I1lIl1II11ll111l1lI1Il(false);
            return;
        }
        float f9 = (float)(d2 - (double)f7 + (double)this.proxyPanelScroll);
        float f10 = 25.0f;
        int n = (int)(f9 / f10);
        if (n < 0) {
            return;
        }
        if (f9 - (float)n * f10 > 23.0f) {
            this.proxyManagerInput.I1lIl1II11ll111l1lI1Il(false);
            return;
        }
        if (n == 0) {
            this.applyProxyToSelection("");
            return;
        }
        int n2 = n - 1;
        List<String> list = HeadlessBots.getProxyPool();
        if (n2 >= list.size()) {
            return;
        }
        String string = list.get(n2);
        float f11 = f4 + f8 - 18.0f;
        if (range >= (double)f11 && range <= (double)(f11 + 18.0f)) {
            if (HeadlessBots.removeProxy(string)) {
                this.proxyHoverAnims.remove(string);
                this.proxyPanelScroll = Math.min(this.proxyPanelScroll, BotScreen.proxyPanelMaxScroll(HeadlessBots.getProxyPool().size() + 1));
            }
            this.proxyManagerInput.I1lIl1II11ll111l1lI1Il(false);
            return;
        }
        this.applyProxyToSelection(string);
    }

    private static boolean isValidBotName(String string) {
        int n = string == null ? 0 : string.trim().length();
        return n >= 3 && n <= 16;
    }

    private static /* synthetic */ void isValidBotName(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, float f, float f2, float f3, float f4, float f5) {
    }

    private void renderBulkActionTabs(org.zenith.utility.render.display.base.Animation ilIlll1llI1I11l11l111I1l1, float f, float f2, float f3, ZenithStyle zenithStyle) {
        float f4 = f + 4.0f;
        ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f4, f2 - 3.0f, 232.0f, 1.0f, scrollbarRadius, scrollbarThumbColor.I1lllIIlIlll(f3));
        float f5 = connectIconFont.width(this.bulkAction.icon);
        float f6 = 2.0f;
        ilIlll1llI1I11l11l111I1l1.drawText(connectIconFont, this.bulkAction.icon, f4 + 3.0f, BotScreen.centeredTextY(connectIconFont, f2, 14.0f), zenithStyle.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(f3));
        ilIlll1llI1I11l11l111I1l1.drawText(nickFont, BotScreen.tr(this.bulkAction.tabKey), f4 + 3.0f + f5 + f6, BotScreen.centeredTextY(nickFont, f2, 14.0f), Color.Sa.I1lllIIlIlll(f3));
        float f7 = BotScreen.bulkActionModeStartX(f);
        for (BulkAction bulkAction : BulkAction.values()) {
            boolean bl = bulkAction == this.bulkAction;
            ilIlll1llI1I11l11l111I1l1.drawRoundedRect(f7, f2, 14.0f, 14.0f, bulkActionModeRadius, (bl ? headerColor : addButtonColor).I1lllIIlIlll(f3));
            float f8 = connectIconFont.width(bulkAction.icon);
            ilIlll1llI1I11l11l111I1l1.drawText(connectIconFont, bulkAction.icon, f7 + (14.0f - f8) / 2.0f, BotScreen.centeredTextY(connectIconFont, f2, 14.0f), (bl ? zenithStyle.getPrimaryColor().lI11lIl11Il11111llll() : inputEmptyColor).I1lllIIlIlll(f3));
            f7 += 17.0f;
        }
    }

    public String getSelectedBotName() {
        return this.selectedBotName;
    }

    private List<String> filterBots(List<String> list) {
        String string = this.searchInput.getText().trim();
        if (string.isEmpty()) {
            return list;
        }
        String string2 = string.toLowerCase(Locale.ROOT);
        ArrayList<String> arrayList = new ArrayList<String>();
        for (String string3 : list) {
            if (!string3.toLowerCase(Locale.ROOT).contains(string2)) continue;
            arrayList.add(string3);
        }
        return arrayList;
    }

    private BotClient selectedClient() {
        return this.selectedBotName == null ? null : HeadlessBots.get(this.selectedBotName);
    }

    private boolean handleModuleMenuClick(double range, double d2) {
        boolean bl;
        String string = this.moduleMenuBotName();
        List<String> list = BotModuleManager.supportedModuleNames();
        if (string == null || list.isEmpty()) {
            this.closeModuleMenu();
            return false;
        }
        float f = 26.0f + (float)list.size() * 20.0f + (float)Math.max(0, list.size() - 1) * 3.0f;
        boolean bl2 = bl = range >= (double)this.moduleMenuX && range <= (double)(this.moduleMenuX + 118.0f) && d2 >= (double)this.moduleMenuY && d2 <= (double)(this.moduleMenuY + f);
        if (!bl) {
            this.closeModuleMenu();
            return false;
        }
        float f2 = this.moduleMenuY + 4.0f + 18.0f;
        for (String string2 : list) {
            if (range >= (double)(this.moduleMenuX + 4.0f) && range <= (double)(this.moduleMenuX + 118.0f - 4.0f) && d2 >= (double)f2 && d2 <= (double)(f2 + 20.0f)) {
                boolean bl3 = this.isBotModuleEnabled(string, string2);
                HeadlessBots.setModuleEnabled(string, string2, !bl3);
                return true;
            }
            f2 += 23.0f;
        }
        return true;
    }

    private static Color proxyPingColor(HeadlessBots.ProxyPingSnapshot proxyPingSnapshot, ZenithStyle zenithStyle) {
        if (proxyPingSnapshot == null) {
            return zenithStyle.getTextTertiary().lI11lIl11Il11111llll();
        }
        return switch (proxyPingSnapshot.status()) {
            default -> throw new MatchException(null, null);
            case HeadlessBots.ProxyPingStatus.OK -> {
                if (proxyPingSnapshot.latencyMs() <= 750) {
                    yield proxyPingOkColor;
                }
                yield proxyPingSlowColor;
            }
            case HeadlessBots.ProxyPingStatus.FAILED -> proxyPingBadColor;
            case HeadlessBots.ProxyPingStatus.CHECKING, HeadlessBots.ProxyPingStatus.UNKNOWN -> zenithStyle.getTextTertiary().lI11lIl11Il11111llll();
        };
    }

    private String shortModuleName(String string) {
        if (string == null || string.isBlank()) {
            return "";
        }
        String string2 = string.replace("BotAuto", "A").replace("Auto", "A").replace("Bot", "");
        return string2.length() <= 6 ? string2 : string2.substring(0, 6);
    }

    private static int lastWhitespace(List<StyledTextFragment> list) {
        for (int i = list.size() - 1; i >= 0; --i) {
            if (!list.get(i).isWhitespace()) continue;
            return i;
        }
        return -1;
    }

    private void doBulkChat() {
        String string = this.bulkActionInput.getText();
        if (string.isBlank()) {
            return;
        }
        for (BotClient botClient : HeadlessBots.all()) {
            if (!botClient.isJoined()) continue;
            botClient.sendChat(string);
        }
        this.bulkActionInput.setText("");
        this.bulkActionInput.llIl1l1lII1IllIIlI1(0);
        this.bulkActionInput.I1lIl1II11ll111l1lI1Il(false);
    }

    private static float proxyPanelRowWidth() {
        return BotScreen.proxyPanelListWidth() - 1.0f - 4.0f;
    }

    public static final class BulkAction
    extends Enum<BulkAction> {
        public static final /* enum */ BulkAction CONNECT;
        public static final /* enum */ BulkAction CHAT;
        public static final /* enum */ BulkAction RCT;
        final String icon;
        final String tabKey;
        final String buttonKey;
        final String placeholderKey;
        private static final /* synthetic */ BulkAction[] $VALUES;
        private static final int __avt = 23070;

        private BulkAction(String string2, String string3, String string4, String string5) {
            this.icon = string2;
            this.tabKey = string3;
            this.buttonKey = string4;
            this.placeholderKey = string5;
        }

        public static BulkAction valueOf(String string) {
            if (__avt == 23070) {
                return Enum.valueOf(BulkAction.class, string);
            }
            throw new IllegalStateException();
        }

        private static /* synthetic */ BulkAction[] $values() {
            return new BulkAction[]{CONNECT, CHAT, RCT};
        }

        static {
            __avt = BulkAction.__aetherealVaultGate();
            CONNECT = new BulkAction("Z", "module.bot.connect", "module.bot.connect", "module.bot.connectTo");
            CHAT = new BulkAction(BotScreen.sendIcon, "module.bot.chat", "module.bot.send", "module.bot.message");
            RCT = new BulkAction(BotScreen.rctIcon, "module.bot.rct", "module.bot.rct", "module.bot.anarchy");
            $VALUES = BulkAction.$values();
        }

        public static BulkAction[] values() {
            if (__avt == 23070) {
                return (BulkAction[])$VALUES.clone();
            }
            throw new IllegalStateException();
        }

        private static int __aetherealVaultGate() {
            return 23070;
        }
    }

    public static final class RowAnim {
        final Animation appear = new Animation(220L, 0.0f, Ill111IlI11l.l1llIlll1IIIIll11l1l11lII);
        final Animation hover = new Animation(150L, 0.0f, Ill111IlI11l.l1llIlll1IIIIll11l1l11lII);
        final Animation delete = new Animation(160L, 0.0f, Ill111IlI11l.l1llIlll1IIIIll11l1l11lII);
        final Animation disc = new Animation(220L, 0.0f, Ill111IlI11l.l1llIlll1IIIIll11l1l11lII);
        final Animation select = new Animation(160L, 0.0f, Ill111IlI11l.l1llIlll1IIIIll11l1l11lII);
        private static final int __avt = 0;

        private RowAnim() {
        }

        private static int __aetherealVaultGate() {
            return 0;
        }
    }

    record FitKey(Font font, String text, float maxWidth) {
        private static final int __avt = 23070;

        private static int __aetherealVaultGate() {
            return 23070;
        }
    }

    record StyledTextFragment(String value, Style style) {
        private static final int __avt = 23070;

        private boolean isLineBreak() {
            return "\n".equals(this.value) || "\r".equals(this.value);
        }

        private float width(Font font) {
            if (__avt == 23070) {
                return font.width(this.asText());
            }
            throw new IllegalStateException();
        }

        private Text asText() {
            if (__avt == 23070) {
                return Text.literal(this.value).setStyle(this.style);
            }
            throw new IllegalStateException();
        }

        private boolean isWhitespace() {
            if (this.value.isEmpty() || this.isLineBreak()) {
                return false;
            }
            return Character.isWhitespace(this.value.codePointAt(0));
        }

        private static int __aetherealVaultGate() {
            return 23070;
        }
    }
}

