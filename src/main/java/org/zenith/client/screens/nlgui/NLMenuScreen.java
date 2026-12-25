package org.zenith.client.screens.nlgui;

import com.google.gson.JsonObject;
import java.nio.file.Path;
import java.util.Collection;
import java.util.List;
import java.util.function.Supplier;
import lombok.Generated;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.input.MouseInput;
import net.minecraft.client.util.math.Vector2f;
import net.minecraft.text.Text;
import net.minecraft.util.math.MathHelper;
import org.zenith.Color;
import org.zenith.I1111lII1IIl1Il1I1lIIIlI11llI;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.Il11II1l1111lIIlllI1I1llII;
import org.zenith.Il1III11llIlIlIl1l1IlI1IIlI;
import org.zenith.IlI111l1l1IlllIIl111I1Il1IIl;
import org.zenith.Animation;
import org.zenith.Ill111IlI11l;
import org.zenith.TextBox;
import org.zenith.Module;
import org.zenith.l11llIIll11l11I1IIllIll1;
import org.zenith.Globals;
import org.zenith.ll1111Il1l1l1lII111;
import org.zenith.ll1lIl1II1IIl1l;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.base.scripting.IllI1l1l1;
import org.zenith.client.modules.impl.misc.StreamerMode;
import org.zenith.client.modules.impl.render.Menu;
import org.zenith.client.screens.chestlabel.KitEditorPanel;
import org.zenith.client.screens.crosshair.CrosshairEditorPanel;
import org.zenith.client.screens.esp.ModulePreviewStage;
import org.zenith.client.screens.nlgui.elements.BlockPicker;
import org.zenith.client.screens.nlgui.elements.InspectorRow;
import org.zenith.client.screens.nlgui.panel.CategoryPanel;
import org.zenith.client.screens.nlgui.panel.ClientPanel;
import org.zenith.client.screens.nlgui.panel.CloudChatSectionPanel;
import org.zenith.client.screens.nlgui.panel.CloudSectionPanel;
import org.zenith.client.screens.nlgui.panel.FriendsSectionPanel;
import org.zenith.client.screens.nlgui.panel.GuiModulePanel;
import org.zenith.client.screens.nlgui.panel.InspectorPanel;
import org.zenith.client.screens.nlgui.panel.InterfaceSectionPanel;
import org.zenith.client.screens.nlgui.panel.ProfilePanel;
import org.zenith.client.screens.nlgui.panel.QuickMenuPanel;
import org.zenith.client.screens.nlgui.panel.ScriptsSectionPanel;
import org.zenith.client.screens.nlgui.panel.VoiceSectionPanel;
import org.zenith.client.screens.nlgui.panel.WardrobeSectionPanel;
import org.zenith.client.screens.nlgui.panel.api.ElementPanel;
import org.zenith.client.screens.nlgui.panel.support.SupportSectionPanel;
import org.zenith.client.screens.nlgui.panel.tools.ToolsSectionPanel;
import org.zenith.client.screens.nlgui.style.GuiStyle;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.MojangApi;
import org.zenith.utility.render.display.base.l1IIl11lI;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@Allow2Generation(level = GenerationLevel.FAST)
public class NLMenuScreen extends Screen implements Globals {
   private final Animation animationClose = new Animation(300L, 0.0F, Ill111IlI11l.l1IlI1lll);
   private final Animation searchFocusAnimation = new Animation(170L, 0.0F, Ill111IlI11l.ll1I1II1Il);
   private final Animation searchExpandAnimation = new Animation(200L, 0.0F, Ill111IlI11l.ll1I1II1Il);
   private final Animation searchPresenceAnimation = new Animation(170L, 1.0F, Ill111IlI11l.ll1I1II1Il);
   private float searchExpand;
   private float searchPresence = 1.0F;
   private final Animation languageAnimation = new Animation(260L, 1.0F, Ill111IlI11l.ClientTickEvent);
   private String seenLanguage;
   private float contentDip = 1.0F;
   private ProfilePanel profilePanel;
   private ClientPanel clientPanel;
   private CategoryPanel categoryPanel;
   private final InspectorPanel inspectorPanel = new InspectorPanel();
   private final ModulePreviewStage previewStage = new ModulePreviewStage();
   private final CrosshairEditorPanel crosshairEditor = new CrosshairEditorPanel();
   private GuiModulePanel guiModulePanel;
   private ToolsSectionPanel toolsSectionPanel;
   private CloudSectionPanel cloudSectionPanel;
   private WardrobeSectionPanel cosmeticsSectionPanel;
   private InterfaceSectionPanel interfaceSectionPanel;
   private ScriptsSectionPanel scriptsSectionPanel;
   private SupportSectionPanel supportSectionPanel;
   private QuickMenuPanel quickMenuPanel;
   private NLMenuScreen.ElementsType type = NLMenuScreen.ElementsType.CATEGORY;
   private boolean closing = false;
   public static float widthPanel = 480.0F;
   public static float heightPanel = 320.0F;
   public static float leftWidthPanel = 100.0F;
   public static float rightWidthPanel = 380.0F;
   public static float contentBottom = 320.0F;
   private static final float PANEL_HEIGHT = 320.0F;
   private final Animation previewWidthAnimation = new Animation(220L, 0.0F, Ill111IlI11l.ClientTickEvent);
   private final Animation extraWidthAnimation = new Animation(340L, 0.0F, Ill111IlI11l.l1llIlll1IIIIll11l1l11lII);
   private final Animation leftSwapAnimation = new Animation(420L, 0.0F, Ill111IlI11l.l1llIlll1IIIIll11l1l11lII);
   private ElementPanel leftOwner;
   public static float extraWidth;
   private final Animation crosshairWidthAnimation = new Animation(220L, 0.0F, Ill111IlI11l.ClientTickEvent);
   private final Animation kitWidthAnimation = new Animation(220L, 0.0F, Ill111IlI11l.ClientTickEvent);
   private final Animation clientSwapAnimation = new Animation(460L, 0.0F, Ill111IlI11l.l1llIlll1IIIIll11l1l11lII);
   private static final float SWAP_SHIFT = 16.0F;
   private static final float SECTION_SEARCH_WIDTH = 120.0F;
   private static final float SEARCH_OPEN_RANGE = 30.0F;
   private static final float TAB_STRIP_INSET = 6.0F;
   private static final float TAB_ENTER_SHIFT = 8.0F;
   private static final float HEADER_ACTION_GAP = 3.0F;
   private static final float CONTENT_LEAVE_SHIFT = 10.0F;
   private static final float CONTENT_RISE = 6.0F;
   private static final float SEAM_FADE_IN = 0.8F;
   private static final float SEAM_OVERLAP = 0.5F;
   private static final float SWAP_FADE_OUT = 0.45F;
   private static final float SWAP_FADE_IN = 0.3F;
   private float x;
   private float y;
   private float rawX;
   private float rawY;
   private boolean init = false;
   private TextBox searchField;
   private TextBox commandField;
   private String commandFeedback = "";
   private float smoothScale = Float.NaN;
   private float smoothBlur = Float.NaN;
   private MojangApi dragBounds;
   private MojangApi commandBarBounds;
   private MojangApi searchButtonBounds;
   private boolean draggingGui;
   private boolean scaleLocked;
   private float lockedScale = 1.0F;
   private JsonObject pendingState;
   private final Animation seamRetractAnimation = new Animation(160L, 0.0F, Ill111IlI11l.ClientTickEvent);
   private final Animation setTypeAnimation = new Animation(220L, 1.0F, Ill111IlI11l.I1I11lIII111lIll1);
   private NLMenuScreen.ElementsType prevType;
   private static final float TYPE_TAKEOVER = 0.5F;
   private static final int __avt = __aetherealVaultGate();

   private float headerBandHeight(ElementPanel var1) {
      return 23.0F - GuiStyle.PADDING.intValue() * 2.0F;
   }

   public void openHudElementSettings(ll1lIl1II1IIl1l var1) {
      if (var1 != null) {
         this.ensurePanelsInitialized();
         this.resetSearch();
         this.setType(NLMenuScreen.ElementsType.INTERFACE);
         this.interfaceSectionPanel.openHudElementSettings(var1);
      }
   }

   @Generated
   public QuickMenuPanel getQuickMenuPanel() {
      return this.quickMenuPanel;
   }

   public boolean mouseClicked(Click click, boolean doubled) {
      return this.mouseClicked(click.x(), click.y(), click.button());
   }

   public float getBlurPower() {
      if (this.clientPanel == null) {
         return 0.0F;
      } else {
         return Float.isNaN(this.smoothBlur) ? this.clientPanel.getBlurStrength().getSetting().IlIIl1IIl1IlI1IIl1Il1() : this.smoothBlur;
      }
   }

   private float headerSearchWidth(ElementPanel var1) {
      if (var1.isHeaderSearchOnly()) {
         return 236.0F;
      }

      float var2 = this.headerBandHeight(var1) + GuiStyle.PADDING.intValue() * 2.0F;
      float var3 = Math.max(var2, Math.min(120.0F, var1.getContentWidth()));
      return MathHelper.lerp(this.searchExpand, var2, var3);
   }

   public float getGuiScale() {
      if (this.scaleLocked) {
         return this.lockedScale;
      } else if (this.clientPanel == null) {
         return 1.0F;
      } else {
         float var1 = (Float.isNaN(this.smoothScale) ? this.clientPanel.getGuiScale().getApplayValue() : this.smoothScale) / 100.0F;
         float var2 = 0.35F;
         float var3 = 100.0F;
         float var4 = GC.getWindow().getScaledWidth();
         float var5 = GC.getWindow().getScaledHeight();
         float var6 = var4 / (widthPanel + var3);
         float var7 = var5 / (heightPanel + var3);
         float var8 = Math.min(var6, var7);
         if (Float.isNaN(var1) || Float.isInfinite(var1)) {
            return 1.0F;
         } else if (var8 <= 0.0F) {
            return var2;
         } else {
            return var8 < var2 ? var8 : MathHelper.clamp(var1, var2, var8);
         }
      }
   }

   private void renderSearch(
      org.zenith.utility.render.display.base.Animation var1,
      int var2,
      int var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      boolean var9,
      float var10
   ) {
      ZenithStyle var11 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
      if (var11 != null) {
         float var12 = var4 + GuiStyle.PADDING.intValue();
         float var13 = var7 - GuiStyle.PADDING.intValue() * 2.0F;
         if (var8 <= 0.01F) {
            this.searchButtonBounds = null;
            this.searchField.II1Il11l111II11IIl(new Vector2f(-10000.0F, -10000.0F));
         } else {
            boolean var14 = this.searchField != null && this.searchField.isSelected();
            float var15 = 8.0F;
            float var16 = this.searchFocusAnimation.II1Il11l111II11IIl(var14 ? 1.0F : 0.0F);
            MojangApi var17 = new MojangApi(var12, var5, var13, var6);
            boolean var18 = !var9 && var17.contains(var2, var3);
            org.zenith.utility.render.display.base.II1Il11l111II11IIl var19 = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var6 / 2.0F);
            var1.drawRoundedRectBatched(var12, var5, var13, var6, var19, var11.getPanelLeftBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var8));
            var1.flushRoundedRects();
            if (var16 > 0.01F) {
               var1.drawRoundedBorder(
                  var12,
                  var5,
                  var13,
                  var6,
                  0.15F,
                  var19,
                  var11.getPrimaryColor().lI11lIl11Il11111llll().CosmeticsCatalog(0.34F).I1lllIIlIlll(var8 * var16)
               );
            }

            Font var20 = Fonts.NEW_MEDIUM.getFont(5.2F);
            float var21 = var5 + (var6 - var20.height()) / 2.0F;
            float var22 = MathHelper.clamp((var13 - var6) / 30.0F, 0.0F, 1.0F);
            float var23 = MathHelper.lerp(var22, var12 + (var13 - 6.0F) / 2.0F, var12 + var15);
            MenuGlyph.SEARCH
               .draw(
                  var1,
                  var23,
                  var5 + (var6 - 6.0F) / 2.0F,
                  var11.getTextTertiary()
                     .lI11lIl11Il11111llll()
                     .IllI1l1l1(var11.getTextEnable().lI11lIl11Il11111llll(), Math.max(var16, var18 ? 0.6F : 0.0F))
                     .I1lllIIlIlll(var8)
               );
            this.searchField.II1Il11l111II11IIl(var20);
            float var24 = var23 + 8.0F;
            float var25 = var9 ? 22.0F : var15;
            if (var22 > 0.02F) {
               this.searchField.setWidth(Math.max(1.0F, var12 + var13 - var25 - var24));
               this.searchField
                  .II1Il11l111II11IIl(
                     var1,
                     var24,
                     var21,
                     var11.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var8 * var22),
                     var11.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var8 * var22)
                  );
            } else {
               this.searchField.II1Il11l111II11IIl(new Vector2f(var12, var21));
               this.searchField.setWidth(var13);
            }

            this.searchButtonBounds = var9 ? null : var17;
            if (var9 && this.guiModulePanel != null && var10 > 0.01F) {
               String var26 = String.valueOf(this.guiModulePanel.getVisibleCount());
               Font var27 = Fonts.NEW_REGULAR.getFont(4.8F);
               var1.drawText(
                  var27,
                  var26,
                  var4 + var7 - var15 - GuiStyle.PADDING.intValue() - var27.width(var26),
                  var5 + (var6 - var27.height()) / 2.0F,
                  var11.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var8 * var10)
               );
            }
         }
      }
   }

   @Generated
   public InspectorPanel getInspectorPanel() {
      return this.inspectorPanel;
   }

   public void removed() {
      this.closing = true;
      this.crosshairEditor.close();
      KitEditorPanel.INSTANCE.close();
      BindCapture.reset();
      this.previewStage.releaseModel();
      if (this.toolsSectionPanel != null) {
         this.toolsSectionPanel.close();
      }

      if (this.searchField != null) {
         this.searchField.I1lIl1II11ll111l1lI1Il(false);
      }

      this.draggingGui = false;
      this.mouseReleased(0.0, 0.0, 0);
      this.mouseReleased(0.0, 0.0, 0);
      this.mouseReleased(0.0, 0.0, 0);
      super.removed();
   }

   private float getBlurLayerAlpha(float var1) {
      float var2 = MathHelper.clamp(var1, 0.0F, 1.0F);
      if (var2 >= 0.75F) {
         float var4 = (1.0F - var2) / 0.25F;
         return var4 * var4 * (3.0F - 2.0F * var4);
      }

      if (var2 >= 0.3F) {
         return 1.0F;
      }

      float var3 = var2 / 0.3F;
      return (float)Math.sqrt(var3);
   }

   private void renderPanelHeader(
      org.zenith.utility.render.display.base.Animation var1,
      int var2,
      int var3,
      ElementPanel var4,
      float var5,
      float var6,
      float var7,
      float var8,
      boolean var9,
      float var10
   ) {
      if (!(var7 <= 0.001F)) {
         if (var4.getHeaderActionsWidth() > 0.01F) {
            var4.renderHeaderActions(var1, var2, var3, var7, var10, var6 + GuiStyle.PADDING.intValue(), 23.0F - GuiStyle.PADDING.intValue() * 2.0F);
         }

         float var11 = var4.getButtonWidth();
         if (var11 <= 0.01F) {
            float var14 = Math.max(0.0F, var4.getContentWidth() - this.headerSearchWidth(var4) - GuiStyle.PADDING.intValue());
            var4.renderHeader(var1, var2, var3, var7, var5, var6 + GuiStyle.PADDING.intValue(), var14);
         } else {
            float var12 = 0.0F;
            if (!var9) {
               float var13 = 1.0F - var8;
               var12 = -8.0F * var13 * var13;
            }

            float var15 = var6 + GuiStyle.PADDING.intValue() + (23.0F - GuiStyle.PADDING.intValue() * 2.0F) / 2.0F - 11.5F;
            var4.renderHeaderButtons(var1, var2, var3, var7, var5 + 6.0F + var12, var15, var11, var8);
         }
      }
   }

   @Generated
   public CloudSectionPanel getCloudSectionPanel() {
      return this.cloudSectionPanel;
   }

   private float seamRetract() {
      boolean var1 = !this.closing && this.prevType != null && Menu.iH.lIIl11II11lIl1() && this.getBlurPower() != 0.0F;
      return this.seamRetractAnimation.II1Il11l111II11IIl(var1 ? 1.0F : 0.0F);
   }

   private static float swapOut(float var0, boolean var1) {
      float var2 = var1 ? var0 : 1.0F - var0;
      return MathHelper.clamp(1.0F - var2 / 0.45F, 0.0F, 1.0F);
   }

   public boolean isRenderHud() {
      return GC.currentScreen == this && !this.closing && this.getType() == NLMenuScreen.ElementsType.INTERFACE && this.interfaceSectionPanel.isHudTab();
   }

   public void onFilesDropped(List<Path> paths) {
      if (this.type == NLMenuScreen.ElementsType.SUPPORT && this.supportSectionPanel != null) {
         this.supportSectionPanel.filesDropped(paths);
      } else {
         if (this.scriptsSectionPanel != null) {
            this.scriptsSectionPanel.filesDropped(paths);
         }
      }
   }

   protected void init() {
      if (__avt == 23070) {
         this.animationClose.l1I1IlllIlI(0.0F);
         this.animationClose.II1Il11l111II11IIl(1.0F);
         BindCapture.reset();
         this.crosshairWidthAnimation.l1I1IlllIlI(0.0F);
         this.kitWidthAnimation.l1I1IlllIlI(0.0F);
         this.unlockGuiScale();
         this.ensurePanelsInitialized();
         this.closing = false;
         if (this.searchField == null) {
            this.searchField = new TextBox(new Vector2f(0.0F, 0.0F), Fonts.MEDIUM.getFont(7.0F), "Search for elements...", 100.0F);
            this.searchField.II1Il11l111II11IIl(TextBox.II1Il11l111II11IIl.Rj);
            this.searchField.II1Il11l111II11IIl(TextBox.IllI1l1l1.RH);
         }

         if (this.commandField == null) {
            this.commandField = new TextBox(
               new Vector2f(0.0F, 0.0F),
               Fonts.NEW_MEDIUM.getFont(5.4F),
               II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate("gui.command.hint"),
               100.0F
            );
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public void ensurePanelsInitialized(long var1) {
   }

   @Generated
   public float getX() {
      return this.x;
   }

   private void renderContentHeader(
      org.zenith.utility.render.display.base.Animation var1,
      int var2,
      int var3,
      float var4,
      float var5,
      float var6,
      ElementPanel var7,
      ElementPanel var8,
      float var9,
      boolean var10
   ) {
      float var11 = var6 + GuiStyle.PADDING.intValue();
      this.updateSearchState(var7);
      float var12 = this.headerSearchWidth(var7);
      float var13 = this.headerSearchX(var5, var7, var12);
      float var14 = var13 + var12;
      float var15 = var13;
      float var16 = var12;
      float var17 = this.headerBandHeight(var7);
      if (var8 != null) {
         float var18 = this.headerSearchWidth(var8);
         float var19 = this.headerSearchX(var5, var8, var18);
         float var20 = var19 + var18;
         var17 = MathHelper.lerp(var9, this.headerBandHeight(var8), var17);
         var15 = MathHelper.lerp(var9, var19, var13);
         var16 = MathHelper.lerp(var9, var20, var14) - var15;
      }

      float var21 = var10 ? 1.0F : this.searchPresence;
      float var22 = MathHelper.lerp(var21, var5 + var7.getContentWidth() - GuiStyle.PADDING.intValue(), var15 + GuiStyle.PADDING.intValue() - 3.0F);
      if (var8 != null) {
         this.renderPanelHeader(var1, var2, var3, var8, var5, var6, var4 * (1.0F - var9), 1.0F - var9, true, var22);
      }

      this.renderPanelHeader(var1, var2, var3, var7, var5, var6, var4 * var9, var9, false, var22);
      this.renderSearch(var1, var2, var3, var15, var11, var17, var16, var4 * var21, var10, var10 ? var9 : 0.0F);
   }

   public boolean isStreamerMode() {
      return StreamerMode.IlIII1IIlIlll.isEnabled();
   }

   private void ensurePanelsInitialized() {
      if (!this.init) {
         this.guiModulePanel = new GuiModulePanel();
         this.toolsSectionPanel = new ToolsSectionPanel();
         this.cloudSectionPanel = new CloudSectionPanel(new FriendsSectionPanel(), new CloudChatSectionPanel(), new VoiceSectionPanel());
         this.cosmeticsSectionPanel = new WardrobeSectionPanel();
         this.cosmeticsSectionPanel.setEmbedded(true);
         this.interfaceSectionPanel = new InterfaceSectionPanel();
         this.scriptsSectionPanel = new ScriptsSectionPanel();
         this.supportSectionPanel = new SupportSectionPanel();
         this.profilePanel = new ProfilePanel();
         this.clientPanel = new ClientPanel();
         this.categoryPanel = new CategoryPanel();
         this.init = true;
         this.quickMenuPanel = new QuickMenuPanel();
         if (this.pendingState != null) {
            JsonObject var1 = this.pendingState;
            this.pendingState = null;

            try {
               this.load(var1);
            } catch (Exception var3) {
               var3.printStackTrace();
            }
         }
      }
   }

   public void initialize() {
      this.ensurePanelsInitialized();
   }

   public void openScriptSettings(IllI1l1l1 var1) {
      this.ensurePanelsInitialized();
      this.resetSearch();
      this.setType(NLMenuScreen.ElementsType.SCRIPTS);
      this.scriptsSectionPanel.openScriptSettings(var1);
      if (GC.currentScreen != this) {
         GC.setScreen(this);
      }
   }

   private boolean handleNavigation(int var1) {
      if (var1 != 70
         || !I1111lII1IIl1Il1I1lIIIlI11llI.llIlIlllII1llIlII11lll1II1llI1()
         || this.type != NLMenuScreen.ElementsType.CATEGORY && !this.type.getPanelSupplier().get().hasHeaderSearch()) {
         if (this.type == NLMenuScreen.ElementsType.CATEGORY && this.guiModulePanel != null) {
            boolean var2 = this.searchField != null && this.searchField.isSelected();
            switch (var1) {
               case 257:
               case 335:
                  return this.guiModulePanel.toggleCaret();
               case 262:
                  if (var2) {
                     return false;
                  }

                  return this.guiModulePanel.openCaret();
               case 263:
                  if (var2) {
                     return false;
                  } else {
                     if (this.inspectorPanel.isOpen()) {
                        this.inspectorPanel.close();
                        return true;
                     }

                     return false;
                  }
               case 264:
                  this.guiModulePanel.moveCaret(1);
                  return true;
               case 265:
                  this.guiModulePanel.moveCaret(-1);
                  return true;
               default:
                  return false;
            }
         } else {
            return false;
         }
      } else {
         this.searchField.I1lIl1II11ll111l1lI1Il(true);
         return true;
      }
   }

   public boolean mouseReleased(Click click) {
      return this.mouseReleased(click.x(), click.y(), click.button());
   }

   private String load() {
      return null;
   }

   @Generated
   public ToolsSectionPanel getToolsSectionPanel() {
      return this.toolsSectionPanel;
   }

   public void load(JsonObject var1) {
      if (var1.has("NLMenuScreen") && var1.get("NLMenuScreen").isJsonObject()) {
         if (!this.init) {
            this.pendingState = var1.deepCopy();
         } else {
            JsonObject var2 = var1.getAsJsonObject("NLMenuScreen");
            if (var2.has("type") && MinecraftClient.getInstance().currentScreen != this) {
               try {
                  this.setType(NLMenuScreen.ElementsType.valueOf(var2.get("type").getAsString()));
               } catch (IllegalArgumentException var4) {
               }
            }

            if (var2.has("profilePanel") && var2.get("profilePanel").isJsonObject()) {
               this.profilePanel.load(var2.getAsJsonObject("profilePanel"));
            }

            if (var2.has("clientPanel") && var2.get("clientPanel").isJsonObject()) {
               this.clientPanel.load(var2.getAsJsonObject("clientPanel"));
            }
         }
      }
   }

   public void setRenderIcon(boolean var1) {
      this.clientPanel.getRenderIcon().getSetting().setEnabled(var1);
   }

   public void openMarket(int var1) {
      this.ensurePanelsInitialized();
      this.resetSearch();
      this.setType(NLMenuScreen.ElementsType.SCRIPTS);
      this.scriptsSectionPanel.openMarket(var1);
      if (GC.currentScreen != this) {
         GC.setScreen(this);
      }
   }

   @Generated
   public GuiModulePanel getGuiModulePanel() {
      return this.guiModulePanel;
   }

   private void drawRightPanelBlur(
      org.zenith.utility.render.display.base.Animation var1,
      ElementPanel var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8
   ) {
      if (var2 != null && var2.isRender()) {
         MojangApi var9 = var2.getRightPanelBlurBounds(var5, var6, var3, var4);
         if (var9 != null) {
            this.drawBlurLayer(var1, var9.WeatherRenderer(), var9.WeatherPresets(), var9.width(), var9.height(), GuiStyle.ROUND.intValue(), var7, var8);
         }
      }
   }

   public String getSearchValue() {
      return this.searchField == null ? "" : this.searchField.getText();
   }

   public boolean isSearch() {
      return this.searchField != null && this.searchField.isSelected();
   }

   @Generated
   public SupportSectionPanel getSupportSectionPanel() {
      return this.supportSectionPanel;
   }

   private void renderMenuBlurLayers(
      org.zenith.utility.render.display.base.Animation var1,
      float var2,
      ElementPanel var3,
      ElementPanel var4,
      float var5,
      float var6,
      float var7,
      float var8
   ) {
      if (Menu.iH.lIIl11II11lIl1()) {
         float var9 = this.getBlurPower();
         if (var9 != 0.0F) {
            if (this.closing) {
               this.drawBlurLayer(var1, this.x, this.y, widthPanel, heightPanel, var8, var2, var9);
               this.drawRightPanelBlur(var1, var4, var2 * (1.0F - var5), 1.0F - var5, var6, var7, var2, var9);
               this.drawRightPanelBlur(var1, var3, var2 * var5, var5, var6, var7, var2, var9);
            }
         }
      }
   }

   @Generated
   public InterfaceSectionPanel getInterfaceSectionPanel() {
      return this.interfaceSectionPanel;
   }

   public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
      float var9 = this.getGuiScale();
      float var10 = this.x + widthPanel / 2.0F;
      float var11 = this.y + heightPanel / 2.0F;
      mouseX = (mouseX - var10) / var9 + var10;
      mouseY = (mouseY - var11) / var9 + var11;
      if (this.crosshairEditor.onMouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount)) {
         return true;
      }

      if (KitEditorPanel.INSTANCE.onMouseScrolled(mouseX, mouseY, verticalAmount)) {
         return true;
      }

      if (this.quickMenuPanel != null && this.quickMenuPanel.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount)) {
         return true;
      }

      if (this.inspectorPanel.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount)) {
         return true;
      }

      this.type.getPanelSupplier().get().mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
      return super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
   }

   @Generated
   public float getContentDip() {
      return this.contentDip;
   }

   private void renderTopDeferred(org.zenith.utility.render.display.base.Animation var1, int var2, int var3, ZenithStyle var4) {
      this.updateSmoothValues();
      float var5 = GuiStyle.PANEL_ROUND.intValue();
      this.animationClose.IllI1l1l1(Menu.iH.IlllIIlI111IIlll1II1I1lll1l1I1());
      this.setTypeAnimation.IllI1l1l1(Menu.iH.I1ll1lI111IIll1ll1I1lll111111l());
      float var6 = this.animationClose.II1Il11l111II11IIl(this.closing ? 0.0F : 1.0F);
      this.contentDip = 0.32F + 0.68F * this.languageSwitch();
      float var7 = var6 * this.contentDip;
      ElementPanel var8 = this.type.getPanelSupplier().get();
      ElementPanel var9 = this.prevType != null ? this.prevType.getPanelSupplier().get() : null;
      float var10 = this.setTypeAnimation.I1IlII1l1l1lll();
      float var11 = GC.getWindow().getScaledWidth();
      float var12 = GC.getWindow().getScaledHeight();
      boolean var13 = var8 == this.guiModulePanel;
      leftWidthPanel = 100.0F;
      boolean var14 = var13 && this.inspectorPanel.hasPreview();
      if (var14) {
         this.previewStage.show(this.inspectorPanel.previewKind(), this.inspectorPanel.previewOwner());
      } else if (this.previewStage.isOpen()) {
         this.previewStage.hide();
      }

      float var15 = this.previewWidthAnimation.II1Il11l111II11IIl(var14 ? 128.0F : 0.0F);
      float var16 = this.crosshairWidthAnimation.II1Il11l111II11IIl(this.crosshairEditor.isOpen() ? 176.0F : 0.0F);
      float var17 = this.kitWidthAnimation.II1Il11l111II11IIl(KitEditorPanel.INSTANCE.isOpen() ? 196.0F : 0.0F);
      extraWidth = this.extraWidthAnimation.II1Il11l111II11IIl(var8.extraWidth());
      widthPanel = leftWidthPanel + 380.0F + var15 + var16 + var17 + extraWidth;
      heightPanel = 320.0F;
      float var18 = var11 / 2.0F - widthPanel / 2.0F;
      float var19 = var12 / 1.9F - heightPanel / 2.0F;
      this.rawX = Menu.iH.l1II1I1I1lII1lIllllIlI() ? Menu.iH.ll1I1II1Il(var18) : var18;
      this.rawY = Menu.iH.l1II1I1I1lII1lIllllIlI() ? Menu.iH.ClientTickEvent(var19) : var19;
      this.x = this.clampRenderPosition(this.rawX, widthPanel, var11);
      this.y = this.clampRenderPosition(this.rawY, heightPanel, var12);
      float var20 = this.getGuiScale();
      float var21 = this.x + widthPanel / 2.0F;
      float var22 = this.y + heightPanel / 2.0F;
      var2 = (int)((var2 - var21) / var20 + var21);
      var3 = (int)((var3 - var22) / var20 + var22);
      var1.pushMatrix();
      var1.getMatrices().translate(var21, var22);
      var1.getMatrices().scale(var20, var20);
      var1.getMatrices().translate(-var21, -var22);
      float var23 = this.x + leftWidthPanel;
      float var24 = var23 + 236.0F;
      float var25 = this.x + widthPanel + GuiStyle.PADDING * 2;
      float var26 = this.getBlurPower() * var6;
      if (var26 != 0.0F) {
         IlI111l1l1IlllIIl111I1Il1IIl.l1I1IlllIlI(
            l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(var1.getMatrices()),
            this.x,
            this.y,
            widthPanel,
            heightPanel,
            var26,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var5),
            Color.Sa.I1lllIIlIlll(var6),
            true,
            false
         );
      }

      var1.drawRoundedRect(
         this.x,
         this.y,
         leftWidthPanel + 0.5F,
         heightPanel,
         org.zenith.utility.render.display.base.II1Il11l111II11IIl.lll11lIl1IlllI11lIlI1IlIlIIIIl(var5, var5),
         var4.getLeftBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var6)
      );
      var1.drawRoundedRect(
         var23 - 0.5F,
         this.y,
         380.0F + var15 + var16 + var17 + extraWidth + 0.5F,
         heightPanel,
         org.zenith.utility.render.display.base.II1Il11l111II11IIl.II1IIlI11I1IlIllIIIIII111lll1I(var5, var5),
         var4.getRightBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var6)
      );
      this.dragBounds = new MojangApi(this.x, this.y, widthPanel, 23.0F);
      float var27 = this.clientSwapAnimation.II1Il11l111II11IIl(this.quickMenuPanel.isExpanded() ? 1.0F : 0.0F);
      boolean var28 = this.quickMenuPanel.isExpanded();
      float var29 = swapOut(var27, var28);
      float var30 = swapIn(var27, var28);
      boolean var31 = var8.hasLeftColumn();
      if (var31) {
         this.leftOwner = var8;
      }

      float var32 = this.leftSwapAnimation.II1Il11l111II11IIl(var31 ? 1.0F : 0.0F);
      float var33 = 1.0F - MathHelper.clamp(var32 * 1.6F, 0.0F, 1.0F);
      boolean var34 = var27 > 0.001F && var27 < 0.999F || var32 > 0.001F && var32 < 0.999F;
      if (var34) {
         var1.enableScissor(this.x, this.y, this.x + leftWidthPanel, this.y + heightPanel);
      }

      try {
         if (var33 > 0.001F) {
            this.categoryPanel
               .render(
                  var1,
                  var2,
                  var3,
                  var7 * (var28 ? var29 : var30) * var33,
                  this.x - (var28 ? 16.0F * var27 : 0.0F) - 16.0F * var32,
                  this.y,
                  var28 ? 1.0F : var30
               );
         }

         if (var32 > 0.001F && this.leftOwner != null) {
            float var35 = MathHelper.clamp((var32 - 0.25F) / 0.75F, 0.0F, 1.0F);
            this.leftOwner.renderLeftColumn(var1, var2, var3, var7 * var35, this.x + 16.0F * (1.0F - var32), this.y, leftWidthPanel, heightPanel);
         }

         if (var31 && this.quickMenuPanel.isExpanded()) {
            this.quickMenuPanel.setExpanded(false);
         }

         this.quickMenuPanel
            .renderColumn(var1, var2, var3, var7 * (var28 ? var30 : var29) * var33, this.x + (var28 ? 0.0F : 16.0F * (1.0F - var27)), this.y, leftWidthPanel);
      } finally {
         if (var34) {
            var1.disableScissor();
         }
      }

      if (this.setTypeAnimation.isDone() && this.prevType != null) {
         this.prevType.getPanelSupplier().get().close();
         this.prevType = null;
      } else {
         this.setTypeAnimation.II1Il11l111II11IIl(1.0F);
      }

      float var50 = this.y
         + (var9 != null ? MathHelper.lerp(var10, this.headerContentOffset(var9), this.headerContentOffset(var8)) : this.headerContentOffset(var8));
      contentBottom = this.y + heightPanel;
      float var36 = MathHelper.lerp(this.seamRetract(), this.y + GuiStyle.PADDING.intValue(), var50);
      this.renderColumnSeams(var1, var4, var23, var24, var36, var6, var13, var10);
      this.renderContentHeader(var1, var2, var3, var7, var23, this.y, var8, var9, var10, var13);
      float var37 = 1.0F - (1.0F - var10) * (1.0F - var10);
      if (var9 != null) {
         rightWidthPanel = var9.getContentWidth();
         var1.getMatrices().pushMatrix();
         var1.getMatrices().translate(-10.0F * var37, 0.0F);
         var9.render(var1, var2, var3, var7 * (1.0F - var10), var23, var50);
         var1.getMatrices().popMatrix();
      }

      rightWidthPanel = var8.getContentWidth();
      boolean var38 = var9 != null && var37 < 0.999F;
      if (var38) {
         var1.getMatrices().pushMatrix();
         var1.getMatrices().translate(0.0F, 6.0F * (1.0F - var37));
      }

      var8.render(var1, var2, var3, var7 * var10, var23, var50);
      if (var38) {
         var1.getMatrices().popMatrix();
      }

      this.inspectorPanel.setActive(var13);
      if (var13) {
         this.inspectorPanel.render(var1, var2, var3, var7 * var10, var24, this.y);
         if (var15 > 1.0F) {
            this.renderPreviewColumn(var1, var2, var3, var24 + 144.0F, this.y, var15, var6 * var10, var4);
         }

         this.renderCommandBar(var1, var2, var3, var23, this.y + heightPanel - 20.0F, 236.0F, var7 * var10);
      } else {
         this.commandBarBounds = null;
         if (this.commandField != null) {
            this.commandField.I1lIl1II11ll111l1lI1Il(false);
         }
      }

      if (var9 != null && var9.isRender()) {
         var9.renderRightPanel(var1, var2, var3, var6 * (1.0F - var10), var25, this.y, 1.0F - var10);
      }

      if (var8.isRender()) {
         var8.renderRightPanel(var1, var2, var3, var6 * var10, var25, this.y, var10);
      }

      Il1III11llIlIlIl1l1IlI1IIlI.flush();
      II1Il11l111II11IIl.l1I1IlllIlI().l1l1I1I1II1Il1l1lI().l1lll11l1l(var1);
      if (var9 != null) {
         var9.renderPriority(var1, var2, var3, var7 * (1.0F - var10), var23, var50);
      }

      var8.renderPriority(var1, var2, var3, var7 * var10, var23, var50);
      if (!this.closing && this.prevType != null) {
         float var39 = var9 != null ? Math.max(var9.getContentWidth(), var8.getContentWidth()) : var8.getContentWidth();
         this.renderElementSwapBlur(
            var1,
            var23,
            var50,
            var39,
            contentBottom - var50,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.lIl11I1111lIll1lIll(0.0F, var5),
            1.0F - var10
         );
      }

      this.renderMenuBlurLayers(var1, var6, var8, var9, var10, var25, this.y, var5);
      if (var16 > 1.0F) {
         this.renderCrosshairColumn(var1, var2, var3, this.x + widthPanel - var17 - var16, this.y, var16, var6);
      }

      if (var17 > 1.0F) {
         float var51 = this.x + widthPanel - var17;
         var1.drawRect(
            var51,
            this.y + GuiStyle.PADDING.intValue(),
            1.0F,
            heightPanel - GuiStyle.PADDING.intValue() * 2.0F,
            var4.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(var6 * 2.0F)
         );
         float var40 = MathHelper.clamp(var17 / 196.0F, 0.0F, 1.0F);
         var1.enableScissor(var51, this.y, var51 + var17, this.y + heightPanel);

         try {
            KitEditorPanel.INSTANCE.render(var1, var2, var3, var51, this.y, 196.0F, heightPanel, var6 * var40 * var40);
         } finally {
            var1.disableScissor();
         }
      }

      var1.popMatrix();
   }

   private float clampRenderPosition(float var1, float var2, float var3) {
      float var4 = Math.max(0.0F, var3 - var2);
      return MathHelper.clamp(var1, 0.0F, var4);
   }

   @Generated
   public ModulePreviewStage getPreviewStage() {
      return this.previewStage;
   }

   private void drawBlurLayer(
      org.zenith.utility.render.display.base.Animation var1,
      float var2,
      float var3,
      float var4,
      float var5,
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var6,
      float var7,
      float var8
   ) {
      float var9 = this.getBlurLayerAlpha(var7);
      if (!(var9 <= 0.001F)) {
         IlI111l1l1IlllIIl111I1Il1IIl.l1IIl11lI(
            l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(var1.getMatrices()),
            var2,
            var3,
            var4,
            var5,
            var8,
            var6,
            Color.Sa.I1lllIIlIlll(var9)
         );
      }
   }

   public void refreshModules(Collection<Module> var1) {
      for (Module var3 : var1) {
         this.inspectorPanel.forget(var3);
      }

      if (this.init && this.guiModulePanel != null) {
         this.guiModulePanel.rebuild();
      }
   }

   public boolean mouseReleased(double var1, double var3, int var5) {
      if (var5 == 2) {
         this.draggingGui = false;
      }

      this.unlockGuiScale();
      float var6 = this.getGuiScale();
      float var7 = this.x + widthPanel / 2.0F;
      float var8 = this.y + heightPanel / 2.0F;
      var1 = (var1 - var7) / var6 + var7;
      var3 = (var3 - var8) / var6 + var8;
      this.crosshairEditor.onMouseReleased(var1, var3, ll1111Il1l1l1lII111.llIl1I1l1Il1IlIlI(var5));
      KitEditorPanel.INSTANCE.onMouseReleased();
      this.previewStage.onMouseReleased();
      if (this.quickMenuPanel != null) {
         this.quickMenuPanel.onMouseReleased(var1, var3, ll1111Il1l1l1lII111.llIl1I1l1Il1IlIlI(var5));
      }

      if (this.getType().getPanelSupplier().get().onMouseReleased(var1, var3, ll1111Il1l1l1lII111.llIl1I1l1Il1IlIlI(var5))) {
         return true;
      }

      this.inspectorPanel.onMouseReleased(var1, var3, ll1111Il1l1l1lII111.llIl1I1l1Il1IlIlI(var5));
      return super.mouseReleased(new Click(var1, var3, new MouseInput(var5, 0)));
   }

   @Generated
   public WardrobeSectionPanel getCosmeticsSectionPanel() {
      return this.cosmeticsSectionPanel;
   }

   private void runCommand() {
      String var1 = this.commandField.getText();
      if (var1 != null && !var1.isBlank()) {
         String var2;
         try {
            II1Il11l111II11IIl.l1I1IlllIlI()
               .CloudAvatarApi()
               .getDispatcher()
               .execute(var1.trim(), II1Il11l111II11IIl.l1I1IlllIlI().CloudAvatarApi().getSource());
            var2 = "gui.command.ok";
         } catch (Exception var4) {
            var2 = "gui.command.error";
         }

         this.commandFeedback = II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate(var2);
         this.commandField.setText("");
         this.commandField.llIl1l1lII1IllIIlI1(0);
      }
   }

   @Generated
   public CrosshairEditorPanel getCrosshairEditor() {
      return this.crosshairEditor;
   }

   public void lockGuiScale() {
      if (!this.scaleLocked) {
         this.lockedScale = this.getGuiScale();
         this.scaleLocked = true;
      }
   }

   private static float swapIn(float var0, boolean var1) {
      float var2 = var1 ? var0 : 1.0F - var0;
      return MathHelper.clamp((var2 - 0.3F) / 0.7F, 0.0F, 1.0F);
   }

   public void safe(JsonObject var1) {
      if (!this.init) {
         if (this.pendingState != null && this.pendingState.has("NLMenuScreen")) {
            var1.add("NLMenuScreen", this.pendingState.get("NLMenuScreen").deepCopy());
         }
      } else {
         JsonObject var2 = new JsonObject();
         var2.addProperty("type", this.type.name());
         JsonObject var3 = new JsonObject();
         this.profilePanel.safe(var3);
         var2.add("profilePanel", var3);
         JsonObject var4 = new JsonObject();
         this.clientPanel.safe(var4);
         var2.add("clientPanel", var4);
         var1.add("NLMenuScreen", var2);
      }
   }

   public boolean charTyped(CharInput input) {
      return this.charTyped((char)input.codepoint(), input.modifiers());
   }

   private float headerSearchX(float var1, ElementPanel var2, float var3) {
      return var2.isHeaderSearchOnly() ? var1 : var1 + var2.getContentWidth() - var3;
   }

   @Generated
   public boolean isClosing() {
      return this.closing;
   }

   private static float approach(float var0, float var1, float var2, float var3) {
      if (Float.isNaN(var0)) {
         return var1;
      }

      float var4 = MathHelper.lerp(var2, var0, var1);
      return Math.abs(var1 - var4) < var3 ? var1 : var4;
   }

   public void toggleStreamerMode() {
      StreamerMode.IlIII1IIlIlll.toggle();
   }

   private float headerContentOffset(ElementPanel var1) {
      return 23.0F;
   }

   private void drawBlurLayer(
      org.zenith.utility.render.display.base.Animation var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8
   ) {
      this.drawBlurLayer(var1, var2, var3, var4, var5, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var6), var7, var8);
   }

   public boolean mouseClicked(double var1, double var3, int var5) {
      float var6 = this.getGuiScale();
      float var7 = this.x + widthPanel / 2.0F;
      float var8 = this.y + heightPanel / 2.0F;
      var1 = (var1 - var7) / var6 + var7;
      var3 = (var3 - var8) / var6 + var8;
      ll1111Il1l1l1lII111 var9 = ll1111Il1l1l1lII111.llIl1I1l1Il1IlIlI(var5);
      InspectorRow.commitNumberEditOutside(var1, var3);
      BlockPicker.blurOutside(var1, var3);
      if (BindCapture.owner() == this.inspectorPanel && !MouseBindTarget.bindable(var9)) {
         this.inspectorPanel.cancelHeaderBindingOutside(var1, var3);
      }

      if (BindCapture.owner() instanceof InspectorRow var10 && !MouseBindTarget.bindable(var9)) {
         var10.cancelModuleBindingOutside(var1, var3);
      }

      if (this.crosshairEditor.onMouseClicked(var1, var3, var9)) {
         return true;
      } else if (KitEditorPanel.INSTANCE.onMouseClicked(var1, var3, var9)) {
         return true;
      } else if (BindCapture.owner() instanceof MouseBindTarget var15 && MouseBindTarget.bindable(var9) && var15.bindMouse(var9)) {
         return true;
      } else {
         if (this.quickMenuPanel != null && !this.getType().getPanelSupplier().get().hasLeftColumn() && this.quickMenuPanel.onMouseClicked(var1, var3, var9)) {
            return true;
         }

         if (this.previewStage.onMouseClicked(var1, var3, var9)) {
            return true;
         }

         if (this.searchField.onMouseClicked(var1, var3, var9)) {
            this.commandField.I1lIl1II11ll111l1lI1Il(false);
            return true;
         }

         if (var9.II11llI1lllIII11llIIllIIIIl() == 0 && this.searchButtonBounds != null && this.searchButtonBounds.contains(var1, var3)) {
            this.searchField.I1lIl1II11ll111l1lI1Il(true);
            this.commandField.I1lIl1II11ll111l1lI1Il(false);
            return true;
         }

         if (this.commandBarBounds != null && this.commandBarBounds.contains(var1, var3)) {
            this.searchField.I1lIl1II11ll111l1lI1Il(false);
            this.commandField.I1lIl1II11ll111l1lI1Il(true);
            this.commandFeedback = "";
            return true;
         }

         if (this.commandField.onMouseClicked(var1, var3, var9)) {
            return true;
         }

         try {
            ElementPanel var16 = this.getType().getPanelSupplier().get();
            if (var16.onHeaderActionsClicked(var1, var3, var9)) {
               return true;
            }

            if (var16.onHeaderButtonsClicked(var1, var3, var9)) {
               return true;
            }

            if (Menu.iH.l1II1I1I1lII1lIllllIlI() && var5 == 2 && this.dragBounds != null && this.dragBounds.contains(var1, var3)) {
               this.draggingGui = true;
               return true;
            }

            if (this.inspectorPanel.onMouseClicked(var1, var3, var9)) {
               return true;
            }

            if (var16.onMouseClicked(var1, var3, var9)) {
               return true;
            }
         } catch (Exception var12) {
            var12.printStackTrace();
         }

         return !this.getType().getPanelSupplier().get().hasLeftColumn() && this.categoryPanel.onMouseClicked(var1, var3, var9)
            ? true
            : super.mouseClicked(new Click(var1, var3, new MouseInput(var5, 0)), false);
      }
   }

   private float languageSwitch() {
      II1Il11l111II11IIl var1 = II1Il11l111II11IIl.l1I1IlllIlI();
      String var2 = var1 == null ? null : var1.lIIl11l111lIIl1ll().getLanguageName();
      if (var2 == null) {
         return 1.0F;
      }

      if (this.seenLanguage == null) {
         this.seenLanguage = var2;
      } else if (!this.seenLanguage.equals(var2)) {
         this.seenLanguage = var2;
         this.languageAnimation.reset(0.0F);
         this.languageAnimation.IllI1l1l1(1.0F);
      }

      return this.languageAnimation.update();
   }

   public void openTool(int var1) {
      this.ensurePanelsInitialized();
      this.resetSearch();
      this.setType(NLMenuScreen.ElementsType.TOOLS);
      this.toolsSectionPanel.open(var1);
      if (GC.currentScreen != this) {
         GC.setScreen(this);
      }
   }

   public boolean mouseDragged(Click click, double offsetX, double offsetY) {
      return this.mouseDragged(click.x(), click.y(), click.button(), offsetX, offsetY);
   }

   public boolean isRenderIcon() {
      return this.clientPanel.getRenderIcon().getSetting().isEnabled();
   }

   @Generated
   public NLMenuScreen.ElementsType getType() {
      return this.type;
   }

   public NLMenuScreen() {
      super(Text.literal("NLMenu"));
   }

   public boolean charTyped(char var1, int var2) {
      if (this.crosshairEditor.charTyped(var1, var2)) {
         return true;
      } else if (KitEditorPanel.INSTANCE.charTyped(var1, var2)) {
         return true;
      } else if (this.commandField != null && this.commandField.isSelected() && this.commandField.charTyped(var1, var2)) {
         return true;
      } else if (this.searchField.charTyped(var1, var2)) {
         return true;
      } else if (this.inspectorPanel.charTyped(var1, var2)) {
         return true;
      } else {
         return this.getType().getPanelSupplier().get().charTyped(var1, var2) ? true : super.charTyped(new CharInput(var1, var2));
      }
   }

   public boolean keyPressed(int var1, int var2, int var3) {
      if (this.crosshairEditor.keyPressed(var1, var2, var3)) {
         return true;
      }

      if (KitEditorPanel.INSTANCE.keyPressed(var1, var2, var3)) {
         return true;
      }

      if (BindCapture.isActive()) {
         if (BindCapture.owner() == this.inspectorPanel && this.inspectorPanel.keyPressed(var1, var2, var3)) {
            return true;
         }

         if (this.getType().getPanelSupplier().get().keyPressed(var1, var2, var3)) {
            return true;
         }

         if (this.inspectorPanel.keyPressed(var1, var2, var3)) {
            return true;
         }

         BindCapture.reset();
      }

      if (this.commandField != null && this.commandField.isSelected()) {
         if (var1 == 257 || var1 == 335) {
            this.runCommand();
            return true;
         }

         if (var1 == 256) {
            this.commandField.I1lIl1II11ll111l1lI1Il(false);
            return true;
         }

         if (this.commandField.keyPressed(var1, var2, var3)) {
            return true;
         }
      }

      if (this.searchField.keyPressed(var1, var2, var3)) {
         return true;
      }

      if (this.getType().getPanelSupplier().get().keyPressed(var1, var2, var3)) {
         return true;
      }

      if (this.inspectorPanel.keyPressed(var1, var2, var3)) {
         return true;
      }

      if (this.handleNavigation(var1)) {
         return true;
      }

      if (var1 == 256 && !this.closing) {
         if (this.quickMenuPanel != null) {
            this.quickMenuPanel.collapseOpenRow();
            this.quickMenuPanel.setExpanded(false);
         }

         if (this.searchField != null) {
            this.searchField.I1lIl1II11ll111l1lI1Il(false);
         }

         BindCapture.reset();
         this.closing = true;
         this.mouseReleased(0.0, 0.0, 0);
         this.mouseReleased(0.0, 0.0, 0);
         this.mouseReleased(0.0, 0.0, 0);
         II1Il11l111II11IIl.l1I1IlllIlI()
            .Animation()
            .II1Il11l111II11IIl(II1Il11l111II11IIl.l1I1IlllIlI().Animation().I1II1IIII1I1);
      }

      return super.keyPressed(new KeyInput(var1, var2, var3));
   }

   public boolean isElementSwapBlurActive() {
      return this.prevType != null || this.guiModulePanel != null && this.guiModulePanel.isCategorySwitching();
   }

   private void updateSmoothValues() {
      if (this.clientPanel != null) {
         this.smoothBlur = approach(this.smoothBlur, this.clientPanel.getBlurStrength().getSetting().IlIIl1IIl1IlI1IIl1Il1(), 0.3F, 0.05F);
         this.smoothScale = approach(this.smoothScale, this.clientPanel.getGuiScale().getApplayValue(), 0.3F, 0.15F);
      }
   }

   public void devShowModule(Module var1) {
      this.ensurePanelsInitialized();
      this.setType(NLMenuScreen.ElementsType.CATEGORY);
      this.inspectorPanel.showFor(var1);
   }

   public void openCosmetics(int var1) {
      this.ensurePanelsInitialized();
      this.resetSearch();
      this.setType(NLMenuScreen.ElementsType.COSMETICS);
      if (var1 >= 0) {
         this.cosmeticsSectionPanel.devTab(var1);
      }

      if (GC.currentScreen != this) {
         GC.setScreen(this);
      }
   }

   public void setType(NLMenuScreen.ElementsType var1) {
      if (var1 != this.type) {
         if (this.prevType != null && !this.setTypeAnimation.isDone()) {
            float var2 = this.setTypeAnimation.I1IlII1l1l1lll();
            NLMenuScreen.ElementsType var3 = this.type;
            if (this.prevType == var1) {
               this.prevType = var3;
               this.type = var1;
               this.setTypeAnimation.reset(1.0F - var2);
               this.setTypeAnimation.IllI1l1l1(1.0F);
               return;
            }

            if (var2 < 0.5F) {
               var3.getPanelSupplier().get().close();
               this.type = var1;
               return;
            }

            this.prevType.getPanelSupplier().get().close();
         }

         this.setTypeAnimation.reset(0.0F);
         this.setTypeAnimation.IllI1l1l1(1.0F);
         this.prevType = this.type;
         this.type = var1;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Generated
   public float getY() {
      return this.y;
   }

   private void renderCommandBar(
      org.zenith.utility.render.display.base.Animation var1, int var2, int var3, float var4, float var5, float var6, float var7
   ) {
      ZenithStyle var8 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
      if (var8 != null) {
         var1.drawRect(
            var4 + GuiStyle.PADDING.intValue() * 2.0F,
            var5,
            var6 - GuiStyle.PADDING.intValue() * 4.0F,
            1.0F,
            var8.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * 2.0F)
         );
         Font var9 = Fonts.NEW_MEDIUM.getFont(5.0F);
         float var10 = var5 + (20.0F - var9.height()) / 2.0F + 1.0F;
         float var11 = 8.0F;
         boolean var12 = this.commandField != null && this.commandField.isSelected();
         var1.drawText(var9, ":", var4 + var11, var10, (var12 ? var8.getPrimaryColor() : var8.getTextTertiary()).lI11lIl11Il11111llll().I1lllIIlIlll(var7));
         this.commandField.II1Il11l111II11IIl(var9);
         this.commandField.setWidth(var6 - var11 * 2.0F - 12.0F);
         this.commandField
            .II1Il11l111II11IIl(
               var1,
               var4 + var11 + 8.0F,
               var10,
               var8.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var7),
               var8.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var7)
            );
         this.commandBarBounds = new MojangApi(var4, var5, var6, 20.0F);
         if (!this.commandFeedback.isEmpty() && !var12) {
            Font var13 = Fonts.NEW_REGULAR.getFont(4.8F);
            var1.drawText(
               var13,
               this.commandFeedback,
               var4 + var6 - var11 - var13.width(this.commandFeedback),
               var10,
               var8.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var7)
            );
         }
      }
   }

   public void renderElementSwapBlur(
      org.zenith.utility.render.display.base.Animation var1,
      float var2,
      float var3,
      float var4,
      float var5,
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var6,
      float var7
   ) {
      if (Menu.iH.lIIl11II11lIl1()) {
         float var8 = this.getBlurPower();
         if (var8 != 0.0F) {
            this.drawBlurLayer(var1, var2, var3, var4, var5, var6, var7, var8);
         }
      }
   }

   public boolean isFinish() {
      return this.animationClose.I1IlII1l1l1lll() == 0.0F && this.closing;
   }

   public boolean mouseDragged(double var1, double var3, int var5, double var6, double var8) {
      if (Menu.iH.l1II1I1I1lII1lIllllIlI() && this.draggingGui && var5 == 2) {
         this.rawX += (float)var6;
         this.rawY += (float)var8;
         Menu.iH.lI11II1lI11llI1I1lIIl(this.rawX, this.rawY);
         return true;
      } else {
         float var10 = this.getGuiScale();
         float var11 = this.x + widthPanel / 2.0F;
         float var12 = this.y + heightPanel / 2.0F;
         double var13 = (var1 - var11) / var10 + var11;
         double var15 = (var3 - var12) / var10 + var12;
         if (this.quickMenuPanel != null && this.quickMenuPanel.onMouseDragged(var6, var10)) {
            return true;
         } else if (this.inspectorPanel.onMouseDragged(var13, var15)) {
            return true;
         } else if (this.crosshairEditor.onMouseDragged(var6, var8)) {
            return true;
         } else if (KitEditorPanel.INSTANCE.onMouseDragged(var15)) {
            return true;
         } else if (this.previewStage.onMouseDragged(var13, var15, var6, var8)) {
            return true;
         } else {
            return this.getType().getPanelSupplier().get().onMouseDragged(var13, var15, var5, var6, var8)
               ? true
               : super.mouseDragged(new Click(var1, var3, new MouseInput(var5, 0)), var6, var8);
         }
      }
   }

   @Generated
   public ProfilePanel getProfilePanel() {
      return this.profilePanel;
   }

   public ClientPanel getClientPanel() {
      return this.clientPanel;
   }

   public boolean keyPressed(KeyInput input) {
      return this.keyPressed(input.key(), input.scancode(), input.modifiers());
   }

   private void renderColumnSeams(
      org.zenith.utility.render.display.base.Animation var1,
      ZenithStyle var2,
      float var3,
      float var4,
      float var5,
      float var6,
      boolean var7,
      float var8
   ) {
      float var9 = this.y + heightPanel - GuiStyle.PADDING.intValue() - var5;
      if (!(var9 <= 0.0F)) {
         var1.drawRect(var3, var5, 1.0F, var9, var2.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(var6 * 2.0F));
         if (var7) {
            float var10 = MathHelper.clamp((var8 - 0.8F) / 0.19999999F, 0.0F, 1.0F);
            if (var10 > 0.001F) {
               var1.drawRect(var4, var5, 1.0F, var9, var2.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(var6 * var10 * 2.0F));
            }
         }
      }
   }

   public void renderTop(org.zenith.utility.render.display.base.Animation var1, int var2, int var3) {
      if (__avt == 23070) {
         ZenithStyle var4 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
         if (var4 != null) {
            HoverInfo.beginFrame();
            Il11II1l1111lIIlllI1I1llII.begin();

            try {
               this.renderTopDeferred(l1IIl11lI.Animation(var1), var2, var3, var4);
            } finally {
               Il11II1l1111lIIlllI1I1llII.llllIl111l11llllll1Il11II();
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public void resetSearch() {
      if (this.searchField != null) {
         this.searchField.setText("");
         this.searchField.I1lIl1II11ll111l1lI1Il(false);
         this.searchField.llIl1l1lII1IllIIlI1(0);
      }
   }

   public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
   }

   public boolean isShortMode() {
      return this.clientPanel != null && !this.clientPanel.getRenderDescription().getSetting().isEnabled();
   }

   private void updateSearchState(ElementPanel var1) {
      boolean var2 = var1.isHeaderSearchOnly() || var1.hasHeaderSearch();
      if (!var2 && this.searchField.isSelected()) {
         this.searchField.I1lIl1II11ll111l1lI1Il(false);
      }

      this.searchPresence = this.searchPresenceAnimation.II1Il11l111II11IIl(var2 ? 1.0F : 0.0F);
      boolean var3 = this.searchField.isSelected() || !this.searchField.isEmpty();
      this.searchExpand = this.searchExpandAnimation.II1Il11l111II11IIl(var3 ? 1.0F : 0.0F);
   }

   private void renderPreviewColumn(
      org.zenith.utility.render.display.base.Animation var1,
      int var2,
      int var3,
      float var4,
      float var5,
      float var6,
      float var7,
      ZenithStyle var8
   ) {
      var1.drawRect(
         var4,
         var5 + GuiStyle.PADDING.intValue(),
         1.0F,
         heightPanel - GuiStyle.PADDING.intValue() * 2.0F,
         var8.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * 2.0F)
      );
      float var9 = MathHelper.clamp(var6 / 128.0F, 0.0F, 1.0F);
      float var10 = var7 * var9 * var9;
      if (!(var10 <= 0.01F)) {
         Font var11 = Fonts.NEW_MEDIUM.getFont(5.0F);
         Font var12 = Fonts.NEW_REGULAR.getFont(4.3F);
         float var13 = var4 + GuiStyle.PADDING * 2;
         float var14 = var5 + GuiStyle.PADDING * 2;
         var1.drawText(
            var11,
            II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate("esp.preview"),
            var13,
            var14 + 1.0F,
            var8.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var10)
         );
         var1.drawText(
            var12,
            II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate("esp.preview.desc"),
            var13,
            var14 + var11.height() + 3.0F,
            var8.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var10)
         );
         if (!this.previewStage.isLive()) {
            Font var15 = Fonts.NEW_REGULAR.getFont(4.6F);
            String var16 = II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate("esp.preview.disabled");
            var1.drawText(
               var15,
               var16,
               var4 + (var6 - var15.width(var16)) / 2.0F,
               var5 + 23.0F + GuiStyle.PADDING * 2,
               var8.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var10)
            );
         }

         boolean var20 = var9 < 0.995F;
         if (var20) {
            var1.enableScissor(var4, var5, var4 + var6, var5 + heightPanel);
         }

         try {
            this.previewStage.render(var1, var2, var3, var4, var5 + 23.0F, 128.0F, heightPanel - 23.0F, var10, var9);
         } finally {
            if (var20) {
               var1.disableScissor();
            }
         }
      }
   }

   private void swapOut() {
   }

   public void tick() {
      if (this.closing && this.animationClose.I1IlII1l1l1lll() == 0.0F) {
         this.close();
      }

      this.getType().getPanelSupplier().get().tick();
      super.tick();
   }

   private void renderCrosshairColumn(
      org.zenith.utility.render.display.base.Animation var1, int var2, int var3, float var4, float var5, float var6, float var7
   ) {
      ZenithStyle var8 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
      if (var8 != null) {
         var1.drawRect(
            var4,
            var5 + GuiStyle.PADDING.intValue(),
            1.0F,
            heightPanel - GuiStyle.PADDING.intValue() * 2.0F,
            var8.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * 2.0F)
         );
         float var9 = MathHelper.clamp(var6 / 176.0F, 0.0F, 1.0F);
         this.crosshairEditor.render(var1, var2, var3, var4, var5, 176.0F, heightPanel, var7, var9);
      }
   }

   public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
   }

   public void unlockGuiScale() {
      this.scaleLocked = false;
   }

   public enum ElementsType {
      CATEGORY("Category", "0", () -> II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI().guiModulePanel),
      TOOLS("Tools", "7", () -> II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI().toolsSectionPanel),
      CLOUD("Cloud", "8", () -> II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI().cloudSectionPanel),
      COSMETICS("Cosmetics", "9", () -> II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI().cosmeticsSectionPanel),
      INTERFACE("Interface", ":", () -> II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI().interfaceSectionPanel),
      SCRIPTS("Scripts & Configs", ";", () -> II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI().scriptsSectionPanel),
      SUPPORT("Support", "<", () -> II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI().supportSectionPanel);

      final String name;
      final String icon;
      final Supplier<ElementPanel> panelSupplier;
      private static final int __avt = __aetherealVaultGate();

      @Generated
      public String getName() {
         return this.name;
      }

      @Generated
      public String getIcon() {
         return this.icon;
      }

      @Generated
      public Supplier<ElementPanel> getPanelSupplier() {
         return this.panelSupplier;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Generated
      ElementsType(String var3, String var4, Supplier<ElementPanel> var5) {
         this.name = var3;
         this.icon = var4;
         this.panelSupplier = var5;
      }
   }
}
