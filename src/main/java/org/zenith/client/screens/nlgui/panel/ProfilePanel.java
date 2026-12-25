package org.zenith.client.screens.nlgui.panel;

import com.google.gson.JsonObject;
import java.io.IOException;
import java.util.Locale;
import lombok.Generated;
import net.minecraft.util.Util;
import org.zenith.Color;
import org.zenith.ButtonSetting;
import org.zenith.IlI111l1l1IlllIIl111I1Il1IIl;
import org.zenith.Animation;
import org.zenith.Ill111IlI11l;
import org.zenith.NetRegionManager;
import org.zenith.l11llIIll11l11I1IIllIll1;
import org.zenith.ConfigManager;
import org.zenith.BooleanSetting;
import org.zenith.ll1111Il1l1l1lII111;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.screens.nlgui.elements.setting.GuiBooleanSetting;
import org.zenith.client.screens.nlgui.elements.setting.GuiButtonSetting;
import org.zenith.client.screens.nlgui.panel.api.Panel;
import org.zenith.client.screens.nlgui.style.GuiStyle;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.II1Il11l111II11IIl;
import org.zenith.utility.render.display.base.MojangApi;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@Allow2Generation(level = GenerationLevel.FAST)
public class ProfilePanel extends Panel {
   private final Animation animationVisible = new Animation(300L, 0.0F, Ill111IlI11l.ClientTickEvent);
   private boolean expanded = false;
   private final GuiBooleanSetting steamMode = new GuiBooleanSetting(new BooleanSetting("panel.profile.setting.streamerMode", false), 112.0F);
   private final GuiBooleanSetting discordRPC = new GuiBooleanSetting(new BooleanSetting("panel.profile.setting.discordRpc", true), 112.0F);
   private final GuiButtonSetting webProfile = new GuiButtonSetting(
      new ButtonSetting(
         "panel.profile.setting.webProfile", "J", () -> Util.getOperatingSystem().open(NetRegionManager.IllIlll1II11l1I1l().get(0) + "/dashboard")
      ),
      112.0F
   );
   private final GuiButtonSetting openFolder = new GuiButtonSetting(new ButtonSetting("panel.profile.setting.openFolder", "K", () -> {
      try {
         Runtime.getRuntime().exec("explorer " + ConfigManager.I1lIIl1I1l11l1IlIIII11lIlIll1.getAbsolutePath());
      } catch (IOException var1) {
      }
   }), 112.0F);
   private final Animation languageLeftHoverAnimation = new Animation(140L, 0.0F, Ill111IlI11l.ll1I1II1Il);
   private final Animation languageRightHoverAnimation = new Animation(140L, 0.0F, Ill111IlI11l.ll1I1II1Il);
   private final Animation languageSwitchAnimation = new Animation(120L, 1.0F, Ill111IlI11l.ll1I1II1Il);
   private MojangApi languageLeftBounds;
   private MojangApi languageRightBounds;
   private MojangApi exitBounds;
   private String displayedLanguageName;
   private String outgoingLanguageName;
   private int languageSwitchDirection = 1;
   private boolean languageSwitchActive;
   private static final int __avt = 23070;

   @Generated
   public GuiBooleanSetting getSteamMode() {
      return this.steamMode;
   }

   public void renderSettings(
      org.zenith.utility.render.display.base.Animation var1,
      int var2,
      int var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      ZenithStyle var9
   ) {
      var1.drawRoundedRect(var5, var6, var7, var8, II1Il11l111II11IIl.RO, var9.getRightBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var4));
      float var10 = var5 + GuiStyle.PADDING * 2;
      float var11 = var6 + GuiStyle.PADDING * 2;
      Font var12 = Fonts.NEW_MEDIUM.getFont(5.01F);
      Font var13 = Fonts.NEW_REGULAR.getFont(5.01F);
      var1.drawText(var13, "Settings", var10, var11, var9.getTextSecondary().lI11lIl11Il11111llll().I1lllIIlIlll(var4));
      var11 += var13.height() + GuiStyle.PADDING.intValue();
      boolean var14 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI().isRenderIcon();
      org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI().setRenderIcon(false);
      this.steamMode.render(var1, var2, var3, var10, var11, var4);
      var11 += this.steamMode.getAnimHeight() + GuiStyle.PADDING.intValue();
      float var15 = var11;
      this.discordRPC.render(var1, var2, var3, var10, var15, var4);
      org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI().setRenderIcon(var14);
      float var16 = this.steamMode.getHeight();
      float var17 = var15 + this.discordRPC.getAnimHeight() + GuiStyle.PADDING.intValue();
      String var18 = "A";
      float var19 = GuiStyle.PADDING.intValue();
      float var20 = 6.0F;
      float var21 = 2.0F;
      Font var22 = Fonts.ICONS.getFont(5.01F);
      float var23 = var22.width(var18);
      float var24 = this.getLanguageBlockWidth(var13, var20, var21);
      float var25 = var5 + var7 - GuiStyle.PADDING.intValue() * 2.0F;
      float var26 = var25 - var23;
      float var27 = var26 - var19 - var24;
      float var28 = var27 - var19 - var23;
      float var29 = var17 + (var16 - var12.height()) / 2.0F;
      float var30 = var17 + (var16 - var22.height()) / 2.0F;
      float var31 = var30 + 0.9F;
      float var32 = var17 + 1.4F;
      float var33 = var27 + var20 + var21;
      float var34 = var17 + (var16 - var13.height()) / 2.0F;
      float var35 = 2.0F;
      this.languageLeftBounds = new MojangApi(var28 - var35, var17 - var35, var23 + var35 * 2.0F, var16 + var35 * 2.0F);
      this.languageRightBounds = new MojangApi(var26 - var35, var17 - var35, var23 + var35 * 2.0F, var16 + var35 * 2.0F);
      boolean var36 = this.languageLeftBounds.contains(var2, var3);
      boolean var37 = this.languageRightBounds.contains(var2, var3);
      float var38 = this.languageLeftHoverAnimation.II1Il11l111II11IIl(var36 ? 1.0F : 0.0F);
      float var39 = this.languageRightHoverAnimation.II1Il11l111II11IIl(var37 ? 1.0F : 0.0F);
      String var40 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().getLanguageName();
      this.syncDisplayedLanguage(var40);
      var1.drawText(var12, "Language", var10, var29, var9.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var4));
      this.drawLanguageArrow(var1, var22, var18, var28, var31, var9.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var4), 180.0F);
      if (this.languageSwitchActive) {
         float var41 = this.clamp01(this.languageSwitchAnimation.update());
         float var42 = Math.max(8.0F, var24 + var19);
         float var43 = -this.languageSwitchDirection * var41 * var42;
         float var44 = this.languageSwitchDirection * (1.0F - var41) * var42;
         var1.enableScissor(var27 - 1.0F, var17 - var35, var27 + var24 + 1.0F, var17 + var16 + var35);
         this.drawLanguageValue(var1, var13, this.outgoingLanguageName, var27 + var43, var32, var33 + var43, var34, var20, var4, var9);
         this.drawLanguageValue(var1, var13, this.displayedLanguageName, var27 + var44, var32, var33 + var44, var34, var20, var4, var9);
         var1.disableScissor();
         if (this.languageSwitchAnimation.isDone() || var41 >= 0.999F) {
            this.languageSwitchActive = false;
            this.outgoingLanguageName = null;
         }
      } else {
         this.drawLanguageValue(var1, var13, this.displayedLanguageName, var27, var32, var33, var34, var20, var4, var9);
      }

      this.drawLanguageArrow(var1, var22, var18, var26, var30, var9.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var4), 0.0F);
   }

   @Generated
   public Animation getLanguageLeftHoverAnimation() {
      return this.languageLeftHoverAnimation;
   }

   public float getAnimationProgress() {
      return this.animationVisible.I1IlII1l1l1lll();
   }

   public void renderTill(
      org.zenith.utility.render.display.base.Animation var1,
      int var2,
      int var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      ZenithStyle var9
   ) {
      var1.drawRoundedRect(var5, var6, var7, var8, II1Il11l111II11IIl.RO, var9.getLeftBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var4));
      float var10 = var5 + GuiStyle.PADDING * 2;
      float var11 = var6 + GuiStyle.PADDING * 2;
      Font var12 = Fonts.NEW_MEDIUM.getFont(4.8F);
      org.zenith.II1Il11l111II11IIl.II1Il11l111II11IIl_1 var13 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lI11II1lI11llI1I1lIIl();
      float var14 = 1.4F;
      long var15 = var13.ConfigManager();
      float var17;
      String var18;
      if (var15 == Long.MAX_VALUE) {
         var17 = 1.0F;
         var18 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate("gui.sub.lifetime");
      } else if (var15 == -1L) {
         var17 = 0.0F;
         var18 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate("gui.sub.active");
      } else {
         var17 = Math.min(1.0F, Math.max(0.0F, (float)var15 / 365.0F));
         var18 = var15 + " day";
      }

      var1.drawText(var12, "Active: " + var18, var10, var11, var9.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var4));
      Font var19 = Fonts.NEW_ICONS.getFont(5.0F);
      float var20 = var19.width("G");
      var1.drawText(
         var12,
         "Extend",
         var5 + var7 - GuiStyle.PADDING * 2 - var20 - var12.width("Extend") - GuiStyle.PADDING.intValue(),
         var11,
         var9.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var4)
      );
      var1.drawText(var19, "G", var5 + var7 - GuiStyle.PADDING * 2 - var20, var11, var9.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var4));
      float var21 = var6 + var8 - GuiStyle.PADDING * 2 - var14;
      float var22 = var7 - GuiStyle.PADDING * 4;
      float var23 = var22 * var17;
      var1.drawRoundedRectBatched(
         var10, var21, var22, var14, II1Il11l111II11IIl.RenderScreenEvent(0.01F), var9.getFieldSurfaceBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var4)
      );
      var1.drawRoundedRectBatched(
         var10, var21, var23, var14, II1Il11l111II11IIl.RenderScreenEvent(0.01F), var9.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var4)
      );
      var1.flushRoundedRects();
   }

   @Generated
   public Animation getAnimationVisible() {
      return this.animationVisible;
   }

   private void drawLanguageArrow(
      org.zenith.utility.render.display.base.Animation var1,
      Font var2,
      String var3,
      float var4,
      float var5,
      Color var6,
      float var7
   ) {
      float var8 = var4 + var2.width(var3) / 2.0F;
      float var9 = var5 + var2.height() / 2.0F;
      var1.pushMatrix();
      var1.getMatrices().translate(var8, var9);
      var1.getMatrices().rotate((float)Math.toRadians(var7));
      var1.getMatrices().translate(-var8, -var9);
      var1.drawText(var2, var3, var4, var5, var6);
      var1.popMatrix();
   }

   @Generated
   public int getLanguageSwitchDirection() {
      return this.languageSwitchDirection;
   }

   @Generated
   public String getDisplayedLanguageName() {
      return this.displayedLanguageName;
   }

   private boolean sameLanguage(String var1, String var2) {
      return this.normalizeLanguageName(var1).equals(this.normalizeLanguageName(var2));
   }

   private void drawLanguageValue(
      org.zenith.utility.render.display.base.Animation var1,
      Font var2,
      String var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      ZenithStyle var10
   ) {
      String var11 = this.normalizeLanguageName(var3);
      IlI111l1l1IlllIIl111I1Il1IIl.II1Il11l111II11IIl(
         l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(var1.getMatrices()),
         org.zenith.II1Il11l111II11IIl.II1Il11l111II11IIl(this.getLanguageFlagPath(var11)),
         var4,
         var5,
         var8,
         5.5F,
         II1Il11l111II11IIl.RenderScreenEvent(1.0F),
         Color.Sa.I1lllIIlIlll(var9)
      );
      var1.drawText(var2, var11.toUpperCase(Locale.ENGLISH), var6, var7, var10.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var9));
   }

   @Generated
   public Animation getLanguageSwitchAnimation() {
      return this.languageSwitchAnimation;
   }

   @Generated
   public MojangApi getLanguageLeftBounds() {
      return this.languageLeftBounds;
   }

   private void syncDisplayedLanguage(String var1) {
      if (this.displayedLanguageName == null) {
         this.displayedLanguageName = var1;
      } else {
         if (!this.languageSwitchActive && !this.sameLanguage(this.displayedLanguageName, var1)) {
            this.displayedLanguageName = var1;
         }
      }
   }

   public String renderInfo() {
      return null;
   }

   @Generated
   public MojangApi getExitBounds() {
      return this.exitBounds;
   }

   @Override
   public boolean onMouseClicked(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      if (var5.II11llI1lllIII11llIIllIIIIl() != 0 || !this.expanded) {
         return false;
      }

      if (this.steamMode.onMouseClicked(var1, var3, var5)) {
         return true;
      }

      if (this.discordRPC.onMouseClicked(var1, var3, var5)) {
         return true;
      }

      if (this.webProfile.onMouseClicked(var1, var3, var5)) {
         return true;
      }

      if (this.openFolder.onMouseClicked(var1, var3, var5)) {
         return true;
      }

      if (this.exitBounds != null && this.exitBounds.l1I1IlllIlI(var1, var3, 2.0F)) {
         this.expanded = false;
      }

      if (this.languageLeftBounds != null && this.languageLeftBounds.contains(var1, var3)) {
         this.switchLanguage(false);
         return true;
      } else if (this.languageRightBounds != null && this.languageRightBounds.contains(var1, var3)) {
         this.switchLanguage(true);
         return true;
      } else {
         return false;
      }
   }

   private String normalizeLanguageName(String var1) {
      return var1 != null && !var1.isBlank() ? var1.trim().toLowerCase(Locale.ENGLISH) : "ru";
   }

   public void load(JsonObject var1) {
      if (var1.has("expanded")) {
         this.expanded = var1.get("expanded").getAsBoolean();
      }

      if (var1.has("language")) {
         org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().l1Illl1lllllll1l1l1l1IlI11l1(var1.get("language").getAsString());
      }

      if (var1.has(this.steamMode.getSetting().getKey())) {
         this.steamMode.getSetting().load(var1);
      }

      if (var1.has(this.discordRPC.getSetting().getKey())) {
         this.discordRPC.getSetting().load(var1);
      }
   }

   private float clamp01(float var1) {
      return Math.max(0.0F, Math.min(1.0F, var1));
   }

   public void setExpanded(boolean var1) {
      this.expanded = var1;
   }

   public void toggleExpanded() {
      this.expanded = !this.expanded;
   }

   public void renderInfo(
      org.zenith.utility.render.display.base.Animation var1,
      int var2,
      int var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      ZenithStyle var9
   ) {
      var1.drawRoundedRect(var5, var6, var7, var8, II1Il11l111II11IIl.RO, var9.getLeftBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var4));
      float var10 = var5 + GuiStyle.PADDING * 2;
      float var11 = var6 + GuiStyle.PADDING * 2;
      Font var12 = Fonts.NEW_MEDIUM.getFont(5.0F);
      Font var13 = Fonts.NEW_REGULAR.getFont(5.0F);
      var1.drawText(var13, "Info", var10, var11, var9.getTextSecondary().lI11lIl11Il11111llll().I1lllIIlIlll(var4));
      var11 += var13.height() + GuiStyle.PADDING.intValue();
      this.webProfile.render(var1, var2, var3, var10, var11, var4);
      var11 += this.webProfile.getAnimHeight() + GuiStyle.PADDING.intValue();
      this.openFolder.render(var1, var2, var3, var10, var11, var4);
   }

   @Generated
   public GuiButtonSetting getWebProfile() {
      return this.webProfile;
   }

   @Generated
   public boolean isLanguageSwitchActive() {
      return this.languageSwitchActive;
   }

   @Generated
   public GuiBooleanSetting getDiscordRPC() {
      return this.discordRPC;
   }

   public void safe(JsonObject var1) {
      var1.addProperty("expanded", this.expanded);
      var1.addProperty("language", org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().I1IIlI1l11IllIl());
      this.steamMode.getSetting().safe(var1);
      this.discordRPC.getSetting().safe(var1);
   }

   @Generated
   public boolean isExpanded() {
      return this.expanded;
   }

   @Generated
   public MojangApi getLanguageRightBounds() {
      return this.languageRightBounds;
   }

   @Generated
   public Animation getLanguageRightHoverAnimation() {
      return this.languageRightHoverAnimation;
   }

   private float getLanguageBlockWidth(Font var1, float var2, float var3) {
      float var4 = Math.max(Math.max(var1.width("RU"), var1.width("EN")), Math.max(var1.width("PL"), var1.width("TR")));
      return var2 + var3 + var4;
   }

   public boolean isRender() {
      return this.animationVisible.I1IlII1l1l1lll() > 0.0F || this.expanded;
   }

   @Generated
   public String getOutgoingLanguageName() {
      return this.outgoingLanguageName;
   }

   private String getLanguageFlagPath(String var1) {
      return switch (this.normalizeLanguageName(var1)) {
         case "ru" -> "icons/russia.png";
         case "pl" -> "icons/poland.png";
         case "tr" -> "icons/turkey.png";
         default -> "icons/usa.png";
      };
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void renderHeader(
      org.zenith.utility.render.display.base.Animation var1,
      int var2,
      int var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      ZenithStyle var9
   ) {
      var1.drawRoundedRect(
         var5,
         var6,
         var7,
         var8,
         II1Il11l111II11IIl.lll111IIIlI1Il1l1Ill1Il1l(GuiStyle.ROUND.intValue()),
         var9.getRightBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var4)
      );
      float var10 = var5 + GuiStyle.PADDING * 2;
      float var11 = var6 + GuiStyle.PADDING * 2;
      float var12 = 13.0F;
      IlI111l1l1IlllIIl111I1Il1IIl.II1Il11l111II11IIl(
         l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(var1.getMatrices()),
         org.zenith.II1Il11l111II11IIl.II1Il11l111II11IIl("icons/avatar.png"),
         var10,
         var11,
         var12,
         var12,
         II1Il11l111II11IIl.RenderScreenEvent(4.0F),
         Color.Sa.I1lllIIlIlll(var4)
      );
      Font var13 = Fonts.NEW_MEDIUM.getFont(5.0F);
      Font var14 = Fonts.NEW_REGULAR.getFont(5.0F);
      float var15 = var10 + var12 + GuiStyle.PADDING.intValue();
      org.zenith.II1Il11l111II11IIl.II1Il11l111II11IIl_1 var16 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lI11II1lI11llI1I1lIIl();
      var1.drawText(var13, var16.getUsername(), var15, var11 + 1.0F, var9.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var4));
      var1.drawText(
         var14, "uid: " + var16.I1Il11IlI(), var15, var11 + var12 - var14.height() - 1.0F, var9.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var4)
      );
      Font var17 = Fonts.NEW_ICONS.getFont(4.0F);
      this.exitBounds = new MojangApi(var5 + var7 - var17.width("2") - GuiStyle.PADDING * 2, var11 + 2.0F, 5.0F, 5.0F);
      var1.drawText(
         var17, "2", var5 + var7 - var17.width("2") - GuiStyle.PADDING * 2, var11 + 2.0F, var9.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var4)
      );
   }

   @Generated
   public GuiButtonSetting getOpenFolder() {
      return this.openFolder;
   }

   @Override
   public void render(org.zenith.utility.render.display.base.Animation var1, int var2, int var3, float var4, float var5, float var6) {
      if (__avt == 23070) {
         this.animationVisible.II1Il11l111II11IIl(this.expanded);
         this.animationVisible.IllI1l1l1(200L);
         var4 *= this.animationVisible.I1IlII1l1l1lll();
         float var7 = 128.0F;
         float var8 = 190.0F;
         var1.enableScissor(var5, var6, var5 + var7 + GuiStyle.PADDING * 4, var6 + var8);
         var5 += (var7 + GuiStyle.PADDING.intValue()) * (1.0F - this.animationVisible.I1IlII1l1l1lll());
         if (org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI().getBlurPower() != 0.0F) {
            IlI111l1l1IlllIIl111I1Il1IIl.l1I1IlllIlI(
               l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(var1.getMatrices()),
               var5,
               var6,
               var7,
               var8,
               org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI().getBlurPower(),
               II1Il11l111II11IIl.RenderScreenEvent(GuiStyle.ROUND.intValue()),
               Color.Sa.I1lllIIlIlll(var4),
               true,
               false
            );
         }

         float var9 = 29.0F;
         float var10 = 27.0F;
         float var11 = 56.0F;
         float var12 = 45.0F;
         float var13 = 33.0F;
         ZenithStyle var14 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
         this.renderHeader(var1, var2, var3, var4, var5, var6, var7, var9, var14);
         this.renderTill(var1, var2, var3, var4, var5, var6 + var9, var7, var10, var14);
         this.renderSettings(var1, var2, var3, var4, var5, var6 + var9 + var10, var7, var11, var14);
         this.renderInfo(var1, var2, var3, var4, var5, var6 + var9 + var10 + var11, var7, var12, var14);
         this.renderButton(var1, var2, var3, var4, var5, var6 + var9 + var10 + var11 + var12, var7, var13, var14);
         var1.disableScissor();
      } else {
         throw new IllegalStateException();
      }
   }

   public void renderButton(
      org.zenith.utility.render.display.base.Animation var1,
      int var2,
      int var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      ZenithStyle var9
   ) {
      if (__avt == 23070) {
         var1.drawRoundedRect(
            var5,
            var6,
            var7,
            var8,
            II1Il11l111II11IIl.lIll1l111l1l11II11I1II11II1(GuiStyle.ROUND.intValue()),
            var9.getRightBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var4)
         );
         float var10 = var5 + GuiStyle.PADDING * 2;
         float var11 = var6 + GuiStyle.PADDING * 2;
         float var12 = var7 - GuiStyle.PADDING * 4;
         float var13 = var8 - GuiStyle.PADDING * 4;
         var1.drawRoundedRect(
            var10,
            var11,
            var12,
            var13,
            II1Il11l111II11IIl.RenderScreenEvent(GuiStyle.ROUND.intValue() / 2.0F),
            new Color("#FF97A0").I1lllIIlIlll(var4)
         );
         Font var14 = Fonts.NEW_MEDIUM.getFont(5.0F);
         Font var15 = Fonts.NEW_ICONS.getFont(5.0F);
         float var16 = var15.width("I");
         float var17 = var14.width("Русская рулетка");
         float var18 = var16 + GuiStyle.PADDING.intValue() + var17;
         float var19 = var10 + (var12 - var18) / 2.0F;
         var1.drawText(var15, "I", var19, var11 + (var13 - var15.height()) / 2.0F, var9.getTextEnable().l1111IlIlIII1ll1I(var4));
         var1.drawText(
            var14,
            "Русская рулетка",
            var19 + var16 + GuiStyle.PADDING.intValue(),
            var11 + (var13 - var14.height()) / 2.0F,
            var9.getTextEnable().l1111IlIlIII1ll1I(var4)
         );
      } else {
         throw new IllegalStateException();
      }
   }

   private GuiButtonSetting lambda$new$1() {
      return null;
   }

   private void switchLanguage(boolean var1) {
      String var2 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().getLanguageName();
      org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().lIll1Il1lll111l11l1I1llllI(var1);
      String var3 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().getLanguageName();
      if (!this.sameLanguage(var2, var3)) {
         this.outgoingLanguageName = this.displayedLanguageName == null ? var2 : this.displayedLanguageName;
         this.displayedLanguageName = var3;
         this.languageSwitchDirection = var1 ? 1 : -1;
         this.languageSwitchActive = true;
         this.languageSwitchAnimation.reset(0.0F);
         this.languageSwitchAnimation.IllI1l1l1(1.0F);
      }
   }
}
