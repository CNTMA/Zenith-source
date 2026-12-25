package org.zenith.client.screens.nlgui.panel.support;

import com.darkmagician6.eventapi.EventManager;
import com.google.gson.JsonObject;
import java.lang.runtime.ObjectMethods;
import java.nio.file.Path;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Consumer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.util.ScreenshotRecorder;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.PointerBuffer;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.util.tinyfd.TinyFileDialogs;
import org.zenith.Color;
import org.zenith.ModuleCategory;
import org.zenith.Animation;
import org.zenith.Ill111IlI11l;
import org.zenith.Module;
import org.zenith.ClientTickEvent;
import org.zenith.ll1111Il1l1l1lII111;
import org.zenith.base.cloud.site.I1I1lI111lII1;
import org.zenith.base.cloud.site.II1Il11l111II11IIl;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.base.font.MsdfRenderer;
import org.zenith.base.font.SvgIcon;
import org.zenith.client.modules.impl.render.Menu;
import org.zenith.client.screens.nlgui.HoverInfo;
import org.zenith.client.screens.nlgui.MenuGlyph;
import org.zenith.client.screens.nlgui.NLMenuScreen;
import org.zenith.client.screens.nlgui.elements.ChipStrip;
import org.zenith.client.screens.nlgui.panel.tools.ToolTab;
import org.zenith.client.screens.nlgui.style.GuiStyle;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.client.screens.scripts.FormField;
import org.zenith.client.screens.scripts.Smooth;
import org.zenith.utility.render.display.base.MojangApi;

final class BugReportTab extends ToolTab {
   private static final float AVATAR = 16.0F;
   private static final float BUBBLE_PAD_X = 7.0F;
   private static final float BUBBLE_PAD_Y = 5.0F;
   private static final float BUBBLE_ROUND = 5.0F;
   private static final float BUBBLE_TAIL = 1.5F;
   private static final float BUBBLE_GAP = 5.0F;
   private static final float BUBBLE_SHARE = 0.8F;
   private static final float CHECK_ROW = 11.0F;
   private static final float HEADER_H = 22.0F;
   private static final float REPORT_ROW = 24.0F;
   private static final float COINS_CARD = 40.0F;
   private static final float STRIP = 26.0F;
   private static final float THUMB_W = 36.0F;
   private static final float THUMB_H = 22.0F;
   private static final float SELECTOR_H = 13.0F;
   private static final float TOOLS_W = 18.0F;
   private static final float SEND_W = 30.0F;
   private static final float DROP_ROW = 13.0F;
   private static final int DROP_VISIBLE = 8;
   private static final long NOTICE_MS = 3500L;
   private static final String[] CATEGORY_KEYS = new String[]{
      "gui.support.cat.all",
      "gui.support.cat.combat",
      "gui.support.cat.movement",
      "gui.support.cat.visuals",
      "gui.support.cat.pve",
      "gui.support.cat.misc",
      "gui.support.cat.other"
   };
   private static final ModuleCategory[] CATEGORY_OF_CHIP = new ModuleCategory[]{
      null,
      ModuleCategory.COMBAT,
      ModuleCategory.MOVEMENT,
      ModuleCategory.RENDER,
      ModuleCategory.PLAYER,
      ModuleCategory.MISC,
      null
   };
   private static final int CHIP_ALL = 0;
   private static final int CHIP_OTHER = CATEGORY_KEYS.length - 1;
   private static final Object[][] SPECIAL = new Object[][]{
      {"GUI", "gui.support.module.gui", MenuGlyph.INTERFACE},
      {"Cloud & Chat", "gui.support.module.cloud", MenuGlyph.CHAT},
      {"Voice", "gui.support.module.voice", MenuGlyph.MIC},
      {"Configs", "gui.support.module.configs", MenuGlyph.CONFIGS},
      {"Scripts", "gui.support.module.scripts", MenuGlyph.CODE},
      {"Cosmetics", "gui.support.module.cosmetics", MenuGlyph.COSMETICS},
      {"Performance", "gui.support.module.performance", MenuGlyph.SPEED},
      {"Other", "gui.support.module.other", MenuGlyph.MISC}
   };
   private final Runnable openPass;
   private final List<BugReportTab.Hit> hits = new ArrayList<>();
   private boolean composing = true;
   private String module = "";
   private String moduleLabel = "";
   private MenuGlyph moduleGlyph = MenuGlyph.TARGET;
   private boolean includeLog;
   private final List<II1Il11l111II11IIl.l1I1IlllIlI> pending = new ArrayList<>();
   private final FormField description = new FormField(4000, true).lines(2, 5);
   private final FormField moduleSearch = new FormField(32, false);
   private final ChipStrip categoryStrip = new ChipStrip(CATEGORY_KEYS);
   private final Animation dropAnimation = new Animation(180L, 0.0F, Ill111IlI11l.l1llIlll1IIIIll11l1l11lII);
   private boolean dropOpen;
   private int category = 0;
   private List<BugReportTab.Choice> choices = List.of();
   private String choicesQuery = "\u0000";
   private int choicesCategory = -1;
   private int highlight;
   private float dropScroll;
   private float dropScrollTarget;
   private MojangApi selectorRect;
   private MojangApi dropBounds;
   private MojangApi dropList;
   private final FormField reply = new FormField(4000, true).lines(1, 4);
   private final List<II1Il11l111II11IIl.l1I1IlllIlI> replyPending = new ArrayList<>();
   private int importing;
   private int builtRevision = -1;
   private int lastThreadSize = -1;
   private long lastThreadTicket;
   private final Animation arrival = new Animation(220L, 1.0F, Ill111IlI11l.ll1I1II1Il);
   private final Animation[] checks = new Animation[]{
      new Animation(260L, 0.0F, Ill111IlI11l.I1llIIIll1Il1l1lIlII1lIIl),
      new Animation(260L, 0.0F, Ill111IlI11l.I1llIIIll1Il1l1lIlII1lIIl),
      new Animation(260L, 0.0F, Ill111IlI11l.I1llIIIll1Il1l1lIlII1lIIl)
   };
   private final Map<II1Il11l111II11IIl.l1I1IlllIlI, Long> addedAt = new IdentityHashMap<>();
   private final Map<String, Long> pressedAt = new HashMap<>();
   private final Set<String> shownRemote = new HashSet<>();
   private II1Il11l111II11IIl.l1I1IlllIlI previewPending;
   private String previewRemote;
   private String previewName = "";
   private final Animation previewAnimation = new Animation(180L, 0.0F, Ill111IlI11l.l1llIlll1IIIIll11l1l11lII);
   private String notice = "";
   private long noticeAt;
   private static final int SHOT_IDLE = -1;
   private static final int SHOT_CLOSING = 0;
   private static final int SHOT_SETTLING = 1;
   private static final long SHOT_CLOSE_TIMEOUT_MS = 3000L;
   private static int shotPhase = -1;
   private static int shotTicks;
   private static long shotStartedAt;
   private static Consumer<NativeImage> shotDone;
   private static boolean shotHooked;
   private static final int __avt = __aetherealVaultGate();

   private float bubbleWidth(float var1, boolean var2) {
      return Math.max(60.0F, (var1 - 16.0F - (var2 ? 20.0F : 0.0F)) * 0.8F);
   }

   private void drawRemoteThumb(
      org.zenith.utility.render.display.base.Animation var1,
      ZenithStyle var2,
      I1I1lI111lII1.II1Il11l111II11IIl var3,
      MojangApi var4,
      int var5,
      int var6,
      float var7
   ) {
      II1Il11l111II11IIl.IllI1l1l1 var8 = II1Il11l111II11IIl.I11ll1111lIl11I(var3.lI1Il11l1I11lI1lI111I());
      Identifier var9 = var8.texture();
      if (var9 != null) {
         String var10 = "remote:" + var3.lI1Il11l1I11lI1lI111I();
         if (this.shownRemote.add(var3.lI1Il11l1I11lI1lI111I())) {
            this.mark(var10);
         }

         float var11 = easeOut(this.since(var10, 260L));
         drawCover(var1, var9, var4, var8.ColorSetting(), var7 * var11);
         float var12 = this.hot("remoteHover:" + var3.lI1Il11l1I11lI1lI111I(), var4.contains(var5, var6));
         if (var12 > 0.01F) {
            var1.drawRoundedRect(
               var4.WeatherRenderer(),
               var4.WeatherPresets(),
               var4.width(),
               var4.height(),
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(3.0F),
               Color.Sa.CosmeticsCatalog(0.08F * var12).I1lllIIlIlll(var7)
            );
         }

         this.hit(BugReportTab.Zone.MAIN, var4, var10, false, () -> this.openPreview(null, var3.lI1Il11l1I11lI1lI111I(), var3.lIIII11lIIl1()));
      } else if (var8.ButtonSetting()) {
         var1.drawRoundedRect(
            var4.WeatherRenderer(),
            var4.WeatherPresets(),
            var4.width(),
            var4.height(),
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(3.0F),
            var2.getPanelLeftBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var7)
         );
         MenuGlyph.WARNING
            .draw(
               var1,
               var4.WeatherRenderer() + (var4.width() - 6.0F) / 2.0F,
               var4.WeatherPresets() + (var4.height() - 6.0F) / 2.0F,
               var2.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var7)
            );
      } else {
         skeleton(var1, var2, var4.WeatherRenderer(), var4.WeatherPresets(), var4.width(), var4.height(), 0, var7);
      }
   }

   private int tickShot() {
      return 0;
   }

   private boolean pasteImage() {
      if (II1Il11l111II11IIl.I11l11lllllI11I111Il1() && II1Il11l111II11IIl.I1111lIlll1lI11IIl()) {
         List var1 = this.target();
         int var2 = this.room(var1);
         if (var2 <= 0) {
            this.notice(t("gui.support.shots.limit").replace("{n}", String.valueOf(4)));
            return true;
         } else {
            this.importing++;
            this.invalidate();
            Thread.ofPlatform().daemon(true).name("zenith-bug-paste").start(() -> {
               II1Il11l111II11IIl.II1Il11l111II11IIl_1 var3 = II1Il11l111II11IIl.Ill111IlI11l(var2);
               MinecraftClient.getInstance().execute(() -> {
                  this.importing--;

                  for (II1Il11l111II11IIl.l1I1IlllIlI var4 : var3.IlllIl1IIII()) {
                     if (var1.size() < 4) {
                        var1.add(var4);
                     } else {
                        var4.release();
                     }
                  }

                  if (var3.error() != null) {
                     this.notice(var3.error());
                  } else if (!var3.IlllIl1IIII().isEmpty()) {
                     this.notice(t("gui.support.shots.pasted"));
                  }

                  this.invalidate();
               });
            });
            return true;
         }
      } else {
         return false;
      }
   }

   private void renderDrop(org.zenith.utility.render.display.base.Animation var1, int var2, int var3, float var4, ZenithStyle var5) {
      float var6 = this.dropAnimation.II1Il11l111II11IIl(this.dropOpen ? 1.0F : 0.0F);
      if (!(var6 <= 0.01F) && this.selectorRect != null) {
         this.refreshChoices();
         MojangApi var7 = this.mainViewport();
         float var8 = var7 == null ? this.selectorRect.WeatherRenderer() : var7.WeatherRenderer() + 8.0F;
         float var9 = var7 == null ? 200.0F : var7.width() - 16.0F;
         float var10 = var9 - 10.0F;
         float var11 = this.categoryStrip.height(var10);
         int var12 = Math.max(1, Math.min(8, this.choices.size()));
         float var13 = var12 * 13.0F;
         float var14 = 25.0F + var11 + 4.0F + var13 + 5.0F;
         float var15 = this.selectorRect.WeatherPresets() - 4.0F;
         float var16 = var15 - var14 + (1.0F - var6) * 6.0F;
         float var17 = var4 * var6;
         this.dropBounds = new MojangApi(var8, var16, var9, var14);
         org.zenith.utility.render.display.base.II1Il11l111II11IIl var18 = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(
            GuiStyle.ROUND.intValue() * 0.75F
         );
         var1.drawRoundedRect(
            var8,
            var16,
            var9,
            var14,
            var18,
            var5.getPanelLeftBackground().lI11lIl11Il11111llll().IllI1l1l1(Color.Sb, 0.25F).I1lllIIlIlll(var17 * 0.97F)
         );
         var1.drawRoundedBorder(var8, var16, var9, var14, 0.2F, var18, var5.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(var17 * 3.0F));
         float var19 = var8 + 5.0F;
         float var20 = var16 + 5.0F;
         this.moduleSearch
            .render(
               var1,
               Fonts.NEW_MEDIUM.getFont(4.8F),
               var19,
               var20,
               var10,
               var17,
               t("gui.support.module.search"),
               var5.getFieldSurfaceBackground().lI11lIl11Il11111llll(),
               var5.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(2.0F),
               var5.getPrimaryColor().lI11lIl11Il11111llll(),
               var5.getTextEnable().lI11lIl11Il11111llll(),
               var5.getTextTertiary().lI11lIl11Il11111llll()
            );
         MenuGlyph.SEARCH.draw(var1, var19 + var10 - 6.0F - 5.0F, var20 + 5.0F, var5.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var17));
         if (this.moduleSearch.bounds() != null) {
            this.hit(BugReportTab.Zone.FLOAT, this.moduleSearch.bounds(), "drop:search", false, () -> this.focus(this.moduleSearch));
         }

         var20 += 20.0F;
         this.categoryStrip.render(var1, var2, var3, var19, var20, var10, this.category, var17, var5);
         this.hit(BugReportTab.Zone.FLOAT, new MojangApi(var19, var20, var10, var11), "drop:cats", true, () -> {
            int var1x = this.categoryStrip.hovered();
            if (var1x >= 0 && var1x != this.category) {
               this.category = var1x;
               this.highlight = 0;
               this.refreshChoices();
            }
         });
         var20 += var11 + 4.0F;
         this.dropList = new MojangApi(var8, var20, var9, var13);
         float var21 = Math.max(0.0F, this.choices.size() * 13.0F - var13);
         this.dropScrollTarget = MathHelper.clamp(this.dropScrollTarget, 0.0F, var21);
         this.dropScroll = MathHelper.clamp(this.dropScroll + (this.dropScrollTarget - this.dropScroll) * 0.3F, 0.0F, var21);
         if (this.choices.isEmpty()) {
            Font var37 = smallFont();
            var1.drawText(
               var37,
               t("gui.support.module.none"),
               var19 + 2.0F,
               var20 + (13.0F - var37.height()) / 2.0F,
               var5.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var17)
            );
         } else {
            MsdfRenderer.flushBatch();
            var1.enableScissor(var8, var20, var8 + var9, var20 + var13);
            Font var22 = Fonts.NEW_MEDIUM.getFont(4.8F);
            Font var23 = tinyFont();
            int var24 = Math.max(0, (int)(this.dropScroll / 13.0F));

            for (int var25 = var24; var25 < Math.min(this.choices.size(), var24 + var12 + 2); var25++) {
               BugReportTab.Choice var26 = this.choices.get(var25);
               float var27 = var20 + var25 * 13.0F - this.dropScroll;
               MojangApi var28 = new MojangApi(var8 + 3.0F, var27, var9 - 6.0F, 13.0F);
               boolean var29 = this.dropList.contains(var2, var3) && var28.contains(var2, var3);
               if (var29) {
                  this.highlight = var25;
               }

               float var30 = this.hot("drop:row:" + var26.value(), var29 || var25 == this.highlight);
               if (var30 > 0.01F) {
                  var1.drawRoundedRect(
                     var28.WeatherRenderer(),
                     var28.WeatherPresets() + 0.5F,
                     var28.width(),
                     var28.height() - 1.0F,
                     org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(3.0F),
                     var5.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(var17 * var30)
                  );
               }

               boolean var31 = var26.value().equals(this.module);
               if (var31) {
                  var1.drawRect(
                     var28.WeatherRenderer(),
                     var28.WeatherPresets() + 3.0F,
                     1.5F,
                     var28.height() - 6.0F,
                     var5.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var17)
                  );
               }

               Color var32 = var5.getTextSecondary()
                  .lI11lIl11Il11111llll()
                  .IllI1l1l1(var5.getTextEnable().lI11lIl11Il11111llll(), Math.max(var30, var31 ? 1.0F : 0.0F));
               var26.glyph()
                  .draw(
                     var1,
                     var28.WeatherRenderer() + 4.0F + var30,
                     var27 + 3.5F,
                     (var31 ? var5.getPrimaryColor().lI11lIl11Il11111llll() : var5.getTextTertiary().lI11lIl11Il11111llll().IllI1l1l1(var32, var30))
                        .I1lllIIlIlll(var17)
                  );
               var1.drawText(
                  var22,
                  var22.clip(var26.label(), var28.width() - 40.0F),
                  var28.WeatherRenderer() + 13.0F + var30,
                  var27 + (13.0F - var22.height()) / 2.0F,
                  var32.I1lllIIlIlll(var17)
               );
               if (var26.enabled()) {
                  String var33 = t("gui.support.module.on");
                  float var34 = var28.WeatherRenderer() + var28.width() - 4.0F - var23.width(var33);
                  dot(var1, var34 - 4.0F, var27 + 6.5F, 2.4F, var5.getFriendColor().lI11lIl11Il11111llll(), 0.0F, var17);
                  var1.drawText(
                     var23, var33, var34, var27 + (13.0F - var23.height()) / 2.0F, var5.getFriendColor().lI11lIl11Il11111llll().I1lllIIlIlll(var17 * 0.8F)
                  );
               }

               float var41 = Math.max(var28.WeatherPresets(), var20);
               float var42 = Math.min(var28.WeatherPresets() + var28.height(), var20 + var13);
               if (var42 > var41) {
                  this.hit(
                     BugReportTab.Zone.FLOAT,
                     new MojangApi(var28.WeatherRenderer(), var41, var28.width(), var42 - var41),
                     "drop:pick",
                     true,
                     () -> this.choose(var26)
                  );
               }
            }

            MsdfRenderer.flushBatch();
            var1.disableScissor();
            if (var21 > 0.0F) {
               float var38 = var13 - 4.0F;
               float var39 = Math.max(8.0F, var38 * var13 / (this.choices.size() * 13.0F));
               float var40 = var20 + 2.0F + (var38 - var39) * (this.dropScroll / var21);
               var1.drawRoundedRect(
                  var8 + var9 - 3.0F,
                  var40,
                  1.5F,
                  var39,
                  org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(0.75F),
                  var5.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var17 * 0.6F)
               );
            }
         }
      } else {
         this.dropBounds = null;
         this.dropList = null;
      }
   }

   private static void tickShot_R1() {
      if (shotPhase != -1) {
         MinecraftClient var0 = MinecraftClient.getInstance();
         Menu var1 = Menu.iH;
         if (shotPhase == 0) {
            if (!var1.isEnabled() || System.currentTimeMillis() - shotStartedAt >= 3000L) {
               shotPhase = 1;
               shotTicks = 2;
            }
         } else if (--shotTicks <= 0) {
            shotPhase = -1;
            Consumer var2 = shotDone;
            shotDone = null;

            try {
               ScreenshotRecorder.takeScreenshot(var0.getFramebuffer(), 1, var2x -> var0.execute(() -> {
                  reopenMenu();
                  if (var2 != null) {
                     var2.accept(var2x);
                  }
               }));
            } catch (Throwable var4) {
               reopenMenu();
               if (var2 != null) {
                  var2.accept(null);
               }
            }
         }
      }
   }

   private void buildThread(I1I1lI111lII1 var1) {
      I1I1lI111lII1.lIIl11l111lIIl1ll var2 = var1.ConfigManager(var1.l1l11l1I1l1II1llII1I11());
      float var3 = this.mainWidth();
      if (!var1.I1lI1111lIIIIlIIlI1IIIlIII1I()) {
         this.custom(64.0F, (var0, var1x, var2x, var3x, var4x, var5x, var6x, var7x) -> {
            skeleton(var0, var7x, var3x + 8.0F, var4x + 4.0F, 16.0F, 16.0F, 0, var6x);
            skeleton(var0, var7x, var3x + 8.0F + 16.0F + 4.0F, var4x + 4.0F, var5x * 0.5F, 22.0F, 1, var6x);
            skeleton(var0, var7x, var3x + var5x * 0.42F, var4x + 34.0F, var5x * 0.58F - 8.0F, 18.0F, 2, var6x);
         });
      } else {
         List var4 = var1.II1IlllIIl11l();

         for (int var5 = 0; var5 < var4.size(); var5++) {
            I1I1lI111lII1.IllI1l1l1 var6 = (I1I1lI111lII1.IllI1l1l1)var4.get(var5);
            boolean var7 = var5 == var4.size() - 1;
            boolean var8 = var5 == 0 || !sameAuthor((I1I1lI111lII1.IllI1l1l1)var4.get(var5 - 1), var6);
            this.custom(
               this.messageHeight(var6, var3, var8),
               (var4x, var5x, var6x, var7x, var8x, var9, var10, var11) -> this.renderMessage(
                  var4x, var5x, var6x, var7x, var8x, var9, var10, var11, var6, var8, var7
               )
            );
         }

         if (var2 != null && "accepted".equals(var2.l1II1IlIlIlIlI11I1())) {
            this.custom(
               30.0F, (var2x, var3x, var4x, var5x, var6x, var7x, var8x, var9) -> this.renderReward(var2x, var3x, var4x, var5x, var6x, var7x, var8x, var9, var2)
            );
         } else if (var2 != null && var2.pending()) {
            this.custom(22.0F, this::renderWaiting);
         }

         if (var1.I1lIIIll1lIIl1IllllIlIll11()) {
            this.custom(this.sendingHeight(), this::renderSending);
         }
      }
   }

   @Override
   public boolean charTyped(char var1, int var2) {
      FormField var3 = this.focused();
      if (var3 == null && var1 >= ' ') {
         var3 = this.typingTarget();
         if (var3 != null) {
            this.focus(var3);
         }
      }

      if (var3 != null && var3.charTyped(var1)) {
         this.edited(var3);
         return true;
      } else {
         return super.charTyped(var1, var2);
      }
   }

   @Override
   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      if (this.dropOpen && this.dropBounds != null && this.dropBounds.contains(var1, var3)) {
         this.dropScrollTarget -= (float)var7 * 13.0F * 2.0F;
         return true;
      } else {
         return super.mouseScrolled(var1, var3, var5, var7);
      }
   }

   private void hit(BugReportTab.Zone var1, MojangApi var2, String var3, boolean var4, Runnable var5) {
      this.hits.add(new BugReportTab.Hit(var1, var2, var3, var4, var5));
   }

   private void startCompose() {
      if (!this.composing) {
         this.composing = true;
         I1I1lI111lII1.l11IlII1111I1IlIll11llll11lI1().ll1ll1l11l1lllIIIIl1();
         this.resetScroll();
         this.replayMainFrom(0);
         this.invalidate();
      }

      if (this.module.isEmpty()) {
         this.openDrop();
      } else {
         this.focus(this.description);
      }
   }

   private static boolean sameAuthor(I1I1lI111lII1.IllI1l1l1 var0, I1I1lI111lII1.IllI1l1l1 var1) {
      return var0.kind().equals(var1.kind()) && !var0.l1I11III1lllIII1l() && Objects.equals(var0.author(), var1.author());
   }

   private String statusLabel(I1I1lI111lII1.lIIl11l111lIIl1ll var1) {
      return t("gui.support.status." + var1.l1II1IlIlIlIlI11I1());
   }

   @Override
   protected void build() {
      I1I1lI111lII1 var1 = I1I1lI111lII1.l11IlII1111I1IlIll11llll11lI1();
      this.builtRevision = var1.revision();
      this.buildAside(var1);
      if (!var1.ll11lIllIlI1IlI1I111111IlIlIll()) {
         this.custom(
            96.0F,
            (var1x, var2, var3, var4, var5, var6, var7, var8) -> this.emptyCard(
               var1x,
               var8,
               var4 + 8.0F,
               var5 + 4.0F,
               var6 - 16.0F,
               84.0F,
               MenuGlyph.LOCK,
               t("gui.support.nosession.title"),
               t("gui.support.nosession.hint"),
               var7
            )
         );
      } else {
         if (this.threadOpen()) {
            this.buildThread(var1);
         } else {
            this.custom(this.introHeight(this.mainWidth()), this::renderIntro);
            if (var1.I1lIIIll1lIIl1IllllIlIll11()) {
               this.custom(this.sendingHeight(), this::renderSending);
            }
         }
      }
   }

   private static Font smallFont() {
      return Fonts.NEW_REGULAR.getFont(4.2F);
   }

   private static float lineHeight(Font var0) {
      return var0.height() + 1.5F;
   }

   private float thumbHeight(float var1) {
      return (var1 - 14.0F - 3.0F) / 2.0F * 0.5625F;
   }

   private void removePending(List<II1Il11l111II11IIl.l1I1IlllIlI> var1, int var2) {
      if (var2 >= 0 && var2 < var1.size()) {
         II1Il11l111II11IIl.l1I1IlllIlI var3 = (II1Il11l111II11IIl.l1I1IlllIlI)var1.remove(var2);
         if (var3 == this.previewPending) {
            this.closePreview();
         }

         this.addedAt.remove(var3);
         var3.release();
         this.invalidate();
      }
   }

   private void openReport(I1I1lI111lII1.lIIl11l111lIIl1ll var1) {
      this.composing = false;
      this.closeDrop();
      this.unfocusAll();
      I1I1lI111lII1.l11IlII1111I1IlIll11llll11lI1().Il11I1lI1llll1I1111ll(var1.II1IIlIIll111());
      this.lastThreadSize = -1;
      this.resetScroll();
      this.replayMainFrom(0);
      this.invalidate();
   }

   private static void reopenMenu() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      Menu var1 = Menu.iH;
      if (var0.currentScreen == null) {
         if (!var1.isEnabled()) {
            var1.toggle();
         } else {
            var0.setScreen(org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI());
         }
      }
   }

   private List<II1Il11l111II11IIl.l1I1IlllIlI> target() {
      if (this.threadOpen()) {
         if (!I1I1lI111lII1.l11IlII1111I1IlIll11llll11lI1().lI1111l111111ll()) {
            return this.replyPending;
         }

         this.startCompose();
      }

      return this.pending;
   }

   private void renderReward(
      org.zenith.utility.render.display.base.Animation var1,
      int var2,
      int var3,
      float var4,
      float var5,
      float var6,
      float var7,
      ZenithStyle var8,
      I1I1lI111lII1.lIIl11l111lIIl1ll var9
   ) {
      Font var10 = textFont();
      Font var11 = smallFont();
      String var12 = "+" + var9.IIl1Ill1lIII1I11lIl1l1IIIl() + " " + t("gui.support.coins");
      String var13 = t("gui.support.reward.open");
      float var14 = Math.min(var6 - 16.0F, 12.0F + var10.width(var12) + 8.0F + var11.width(var13) + 18.0F);
      MojangApi var15 = new MojangApi(var4 + (var6 - var14) / 2.0F, var5 + 2.0F, var14, 20.0F);
      boolean var16 = var15.contains(var2, var3);
      float var17 = this.hot("reward", var16);
      float var18 = pulse(0.5F);
      var1.drawRoundedRect(
         var15.WeatherRenderer(),
         var15.WeatherPresets(),
         var15.width(),
         var15.height(),
         org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(10.0F),
         var8.getPrimaryColor().lI11lIl11Il11111llll().CosmeticsCatalog(0.16F + 0.08F * var18 + 0.1F * var17).I1lllIIlIlll(var7)
      );
      float var19 = var15.WeatherRenderer() + 7.0F;
      MenuGlyph.COINS.draw(var1, var19, var15.WeatherPresets() + 7.0F, var8.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var7));
      var19 += 10.0F;
      var1.drawText(
         var10,
         var12,
         var19,
         var15.WeatherPresets() + (20.0F - var10.height()) / 2.0F,
         var8.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var7)
      );
      var19 += var10.width(var12) + 8.0F;
      var1.drawText(
         var11,
         var11.clip(var13, var15.WeatherRenderer() + var15.width() - 14.0F - var19),
         var19,
         var15.WeatherPresets() + (20.0F - var11.height()) / 2.0F,
         var8.getTextSecondary().lI11lIl11Il11111llll().IllI1l1l1(var8.getTextEnable().lI11lIl11Il11111llll(), var17).I1lllIIlIlll(var7)
      );
      MenuGlyph.CHEVRON_RIGHT
         .draw(
            var1,
            var15.WeatherRenderer() + var15.width() - 6.0F - 5.0F + var17 * 1.5F,
            var15.WeatherPresets() + 7.0F,
            var8.getTextSecondary().lI11lIl11Il11111llll().I1lllIIlIlll(var7)
         );
      this.hit(BugReportTab.Zone.MAIN, var15, "reward", true, this.openPass);
   }

   private boolean inZone(BugReportTab.Zone var1, double var2, double var4) {
      MojangApi var6 = switch (var1) {
         case MAIN -> this.mainViewport();
         case ASIDE -> this.asideViewport();
         case FOOTER -> this.footerBounds();
         case HEADER -> this.mainHeaderBounds();
         case FLOAT -> this.dropBounds;
      };
      return var6 != null && var6.contains(var2, var4);
   }

   private void renderSending(
      org.zenith.utility.render.display.base.Animation var1,
      int var2,
      int var3,
      float var4,
      float var5,
      float var6,
      float var7,
      ZenithStyle var8
   ) {
      I1I1lI111lII1 var9 = I1I1lI111lII1.l11IlII1111I1IlIll11llll11lI1();
      Font var10 = textFont();
      int var11 = var9.lllll1l1I11I1Il1111IIl1I111I();
      int var12 = var9.I1lII1l11IIIlI();
      String var13 = var11 > 0 && var12 < var11
         ? t("gui.support.upload").replace("{done}", String.valueOf(var12 + 1)).replace("{total}", String.valueOf(var11))
         : t("gui.support.sending");
      float var14 = Math.min(this.bubbleWidth(var6, false), var10.width(var13) + 16.0F + 14.0F);
      float var15 = this.sendingHeight() - 5.0F;
      float var16 = var4 + var6 - 8.0F - var14;
      bubble(var1, var8, var16, var5, var14, var15, true, var7);
      var1.drawText(var10, var13, var16 + 7.0F, var5 + 5.0F, var8.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * 0.92F));
      typingDots(var1, var16 + 7.0F + var10.width(var13) + 4.0F, var5 + 5.0F + var10.height() / 2.0F, var8, var7);
      float var17 = var11 == 0 ? 0.85F : (var12 + 0.5F) / (var11 + 1.0F);
      progress(var1, var8, var16 + 7.0F, var5 + var15 - 5.0F - 2.0F, var14 - 14.0F, 2.0F, var17, var8.getPrimaryColor().lI11lIl11Il11111llll(), true, var7);
   }

   private void edited(FormField var1) {
      if (var1 == this.moduleSearch) {
         this.highlight = 0;
         this.refreshChoices();
      } else {
         I1I1lI111lII1.l11IlII1111I1IlIll11llll11lI1().l11l1IIlIlIl1l1llIl1Illl1();
      }
   }

   private void toggleDrop() {
      if (this.dropOpen) {
         this.closeDrop();
      } else {
         this.openDrop();
      }
   }

   BugReportTab(Runnable var1) {
      this.openPass = var1;
   }

   private float sendingHeight() {
      return 10.0F + textFont().height() + 6.0F + 5.0F;
   }

   private static Font textFont() {
      return Fonts.NEW_MEDIUM.getFont(5.0F);
   }

   private static void staffAvatar(
      org.zenith.utility.render.display.base.Animation var0, String var1, float var2, float var3, float var4, ZenithStyle var5
   ) {
      var0.drawRoundedRect(
         var2,
         var3,
         16.0F,
         16.0F,
         org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(8.0F),
         var5.getSurfaceEnableBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var4 * 2.4F)
      );
      String var6 = var1 != null && !var1.isEmpty() ? var1.substring(0, 1).toUpperCase(Locale.ROOT) : "?";
      Font var7 = Fonts.NEW_MEDIUM.getFont(8.0F);
      var0.drawText(
         var7,
         var6,
         var2 + (16.0F - var7.width(var6)) / 2.0F,
         var3 + (16.0F - var7.height()) / 2.0F,
         var5.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var4)
      );
   }

   private static MenuGlyph statusGlyph(I1I1lI111lII1.lIIl11l111lIIl1ll var0) {
      return switch (var0.l1II1IlIlIlIlI11I1()) {
         case "accepted" -> MenuGlyph.CHECK;
         case "rejected" -> MenuGlyph.CLOSE;
         case "duplicate" -> MenuGlyph.COPY;
         default -> MenuGlyph.TIMER;
      };
   }

   private float fieldWidth() {
      return this.mainWidth() - 16.0F - 18.0F - 30.0F - 8.0F;
   }

   @Override
   public boolean onMouseClicked(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      if (this.previewOpen()) {
         this.closePreview();
         return true;
      }

      boolean var6 = this.dropOpen && this.dropBounds != null && this.dropBounds.contains(var1, var3);
      if (var5 == ll1111Il1l1l1lII111.vZ) {
         for (int var7 = this.hits.size() - 1; var7 >= 0; var7--) {
            BugReportTab.Hit var8 = this.hits.get(var7);
            if ((!var6 || var8.zone() == BugReportTab.Zone.FLOAT) && var8.rect().contains(var1, var3) && this.inZone(var8.zone(), var1, var3)) {
               boolean var9 = "selector".equals(var8.key()) || "check:0".equals(var8.key());
               if (this.dropOpen && var8.zone() != BugReportTab.Zone.FLOAT && !var9) {
                  this.closeDrop();
               }

               if (var8.sound()) {
                  this.pressButton(var8.key(), var1, var3);
                  org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
               }

               var8.action().run();
               return true;
            }
         }
      }

      if (var6) {
         return true;
      } else if (this.dropOpen) {
         this.closeDrop();
         return true;
      } else {
         this.unfocusAll();
         return super.onMouseClicked(var1, var3, var5);
      }
   }

   private void drawPendingThumb(
      org.zenith.utility.render.display.base.Animation var1,
      ZenithStyle var2,
      II1Il11l111II11IIl.l1I1IlllIlI var3,
      MojangApi var4,
      float var5
   ) {
      Identifier var6 = var3.texture();
      if (var6 != null) {
         drawCover(var1, var6, var4, (float)var3.width() / Math.max(1, var3.height()), var5);
      } else {
         var1.drawRoundedRect(
            var4.WeatherRenderer(),
            var4.WeatherPresets(),
            var4.width(),
            var4.height(),
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(3.0F),
            var2.getPanelLeftBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var5)
         );
         MenuGlyph.FILE_LOG
            .draw(
               var1,
               var4.WeatherRenderer() + (var4.width() - 6.0F) / 2.0F,
               var4.WeatherPresets() + 3.0F,
               var2.getTextSecondary().lI11lIl11Il11111llll().I1lllIIlIlll(var5)
            );
         Font var7 = tinyFont();
         String var8 = var7.clip(var3.name(), var4.width() - 4.0F);
         var1.drawText(
            var7,
            var8,
            var4.WeatherRenderer() + (var4.width() - var7.width(var8)) / 2.0F,
            var4.WeatherPresets() + var4.height() - var7.height() - 2.0F,
            var2.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var5)
         );
      }
   }

   private boolean canReply() {
      I1I1lI111lII1 var1 = I1I1lI111lII1.l11IlII1111I1IlIll11llll11lI1();
      return !var1.I1lIIIll1lIIl1IllllIlIll11() && this.importing == 0 && (!this.reply.get().isEmpty() || !this.replyPending.isEmpty());
   }

   private static Font tinyFont() {
      return Fonts.NEW_REGULAR.getFont(3.8F);
   }

   private void moveHighlight(int var1) {
      if (!this.choices.isEmpty()) {
         this.highlight = MathHelper.clamp(this.highlight + var1, 0, this.choices.size() - 1);
         float var2 = this.highlight * 13.0F;
         float var3 = Math.min(8, this.choices.size()) * 13.0F;
         if (var2 < this.dropScrollTarget) {
            this.dropScrollTarget = var2;
         } else if (var2 + 13.0F > this.dropScrollTarget + var3) {
            this.dropScrollTarget = var2 + 13.0F - var3;
         }
      }
   }

   private void openDrop() {
      if (!this.threadOpen()) {
         this.dropOpen = true;
         this.highlight = 0;
         this.dropScroll = 0.0F;
         this.dropScrollTarget = 0.0F;
         this.moduleSearch.clear();
         this.choicesQuery = "\u0000";
         this.refreshChoices();
         this.focus(this.moduleSearch);
         org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().Animation().ll1IIl1l1IlIIIl();
      }
   }

   private void notice(String var1) {
      this.notice = var1 == null ? "" : var1;
      this.noticeAt = System.currentTimeMillis();
   }

   private boolean previewOpen() {
      return this.previewPending != null || this.previewRemote != null;
   }

   private void closeDrop() {
      if (this.dropOpen) {
         this.dropOpen = false;
         this.moduleSearch.setFocused(false);
      }
   }

   @Override
   public void shown() {
      if (__avt == 23070) {
         super.shown();
      } else {
         throw new IllegalStateException();
      }
   }

   private float introHeight(float var1) {
      Font var2 = textFont();
      int var3 = paragraphs(t("gui.support.bot.intro"), var2, this.bubbleWidth(var1, true) - 14.0F, 8).size();
      return 10.0F + nameFont().height() + 2.0F + var3 * lineHeight(var2) + 3.0F + 44.0F + 5.0F;
   }

   private static String clock(long var0) {
      if (var0 <= 0L) {
         return "";
      }

      ZonedDateTime var2 = Instant.ofEpochMilli(var0).atZone(ZoneId.systemDefault());
      boolean var3 = var2.toLocalDate().equals(LocalDate.now());
      return var2.format(DateTimeFormatter.ofPattern(var3 ? "HH:mm" : "dd.MM HH:mm"));
   }

   private boolean replyClosed() {
      return this.threadOpen() && I1I1lI111lII1.l11IlII1111I1IlIll11llll11lI1().lI1111l111111ll();
   }

   private String renderIntro() {
      return null;
   }

   @Override
   protected float mainHeaderHeight() {
      return this.threadOpen() ? 22.0F : 0.0F;
   }

   @Override
   protected void renderFloating(org.zenith.utility.render.display.base.Animation var1, int var2, int var3, float var4, ZenithStyle var5) {
      this.renderDrop(var1, var2, var3, var4, var5);
      this.renderNotice(var1, var4, var5);
      if (this.previewOpen()) {
         MojangApi var6 = this.mainViewport();
         if (var6 != null) {
            float var7 = this.previewAnimation.II1Il11l111II11IIl(1.0F);
            float var8 = var6.WeatherRenderer();
            float var9 = this.mainHeaderBounds() != null ? this.mainHeaderBounds().WeatherPresets() : var6.WeatherPresets();
            float var10 = this.mainWidth() + this.asideWidth();
            float var11 = NLMenuScreen.contentBottom - var9 - GuiStyle.PADDING.intValue();
            var1.drawRoundedRect(
               var8 + 2.0F,
               var9,
               var10 - 4.0F,
               var11,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(GuiStyle.ROUND.intValue()),
               Color.Sb.CosmeticsCatalog(0.78F).I1lllIIlIlll(var4 * var7)
            );
            Identifier var12;
            float var13;
            if (this.previewPending != null) {
               var12 = this.previewPending.texture();
               var13 = (float)this.previewPending.width() / Math.max(1, this.previewPending.height());
            } else {
               II1Il11l111II11IIl.IllI1l1l1 var14 = II1Il11l111II11IIl.I11ll1111lIl11I(this.previewRemote);
               var12 = var14.texture();
               var13 = var14.ColorSetting();
            }

            Font var20 = smallFont();
            float var15 = var10 - 24.0F;
            float var16 = var11 - 30.0F;
            if (var12 != null) {
               float var17 = var15;
               float var18 = var17 / var13;
               if (var18 > var16) {
                  var18 = var16;
                  var17 = var18 * var13;
               }

               float var19 = 0.94F + 0.06F * var7;
               var1.pushMatrix();
               var1.getMatrices().translate(var8 + var10 / 2.0F, var9 + 10.0F + var16 / 2.0F);
               var1.getMatrices().scale(var19, var19);
               var1.drawRoundedTexture(
                  var12,
                  -var17 / 2.0F,
                  -var18 / 2.0F,
                  var17,
                  var18,
                  org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(5.0F),
                  Color.Sa.I1lllIIlIlll(var4 * var7)
               );
               var1.popMatrix();
            }

            String var21 = this.previewName + " · " + t("gui.support.preview.close");
            var1.drawText(
               var20,
               var20.clip(var21, var10 - 20.0F),
               var8 + (var10 - Math.min(var10 - 20.0F, var20.width(var21))) / 2.0F,
               var9 + var11 - 13.0F,
               Color.Sa.CosmeticsCatalog(0.7F).I1lllIIlIlll(var4 * var7)
            );
         }
      }
   }

   private int room(List<II1Il11l111II11IIl.l1I1IlllIlI> var1) {
      return 4 - var1.size() - this.importing;
   }

   private void renderNotice(org.zenith.utility.render.display.base.Animation var1, float var2, ZenithStyle var3) {
      if (!this.notice.isEmpty()) {
         long var4 = System.currentTimeMillis() - this.noticeAt;
         if (var4 > 3500L) {
            this.notice = "";
         } else {
            MojangApi var6 = this.mainViewport();
            if (var6 != null) {
               float var7 = Math.min(1.0F, Math.min((float)var4 / 150.0F, (float)(3500L - var4) / 300.0F));
               Font var8 = smallFont();
               String var9 = var8.clip(this.notice, var6.width() - 30.0F);
               float var10 = var8.width(var9) + 12.0F;
               float var11 = var8.height() + 6.0F;
               float var12 = var6.WeatherRenderer() + (var6.width() - var10) / 2.0F;
               float var13 = var6.WeatherPresets() + var6.height() - var11 - 4.0F + (1.0F - var7) * 4.0F;
               var1.drawRoundedRect(
                  var12,
                  var13,
                  var10,
                  var11,
                  org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var11 / 2.0F),
                  var3.getPanelLeftBackground().lI11lIl11Il11111llll().IllI1l1l1(Color.Sb, 0.3F).I1lllIIlIlll(var2 * var7)
               );
               var1.drawRoundedBorder(
                  var12,
                  var13,
                  var10,
                  var11,
                  0.2F,
                  org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var11 / 2.0F),
                  var3.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(3.0F).I1lllIIlIlll(var2 * var7)
               );
               var1.drawText(var8, var9, var12 + 6.0F, var13 + 3.0F, var3.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var2 * var7));
            }
         }
      }
   }

   @Override
   protected String sectionDescription() {
      return "gui.support.desc";
   }

   private float messageHeight(I1I1lI111lII1.IllI1l1l1 var1, float var2, boolean var3) {
      Font var4 = textFont();
      String var5 = clean(var1.body());
      if (var1.l1I11III1lllIII1l()) {
         int var10 = paragraphs(var5, smallFont(), var2 - 16.0F - 26.0F, 10).size();
         return var10 * lineHeight(smallFont()) + 8.0F + 5.0F + 2.0F;
      }

      boolean var6 = var1.mine();
      float var7 = this.bubbleWidth(var2, !var6);
      int var8 = var5.isBlank() ? 0 : paragraphs(var5, var4, var7 - 14.0F, 60).size();
      float var9 = 10.0F + var8 * lineHeight(var4) + tinyFont().height() + 1.0F;
      if (!var6 && var3) {
         var9 += nameFont().height() + 2.0F;
      }

      var9 += this.attachmentsHeight(var1.I1I111ll(), var7);
      return Math.max(var9, var6 ? 0.0F : 16.0F) + 5.0F;
   }

   @Override
   public void render(org.zenith.utility.render.display.base.Animation var1, int var2, int var3, float var4, float var5, float var6) {
      this.hits.clear();
      super.render(var1, var2, var3, var4, var5, var6);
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
      I1I1lI111lII1 var9 = I1I1lI111lII1.l11IlII1111I1IlIll11llll11lI1();
      I1I1lI111lII1.lIIl11l111lIIl1ll var10 = var9.ConfigManager(var9.l1l11l1I1l1II1llII1I11());
      float var11 = var5 + 11.0F;
      MojangApi var12 = new MojangApi(var4 + 8.0F - 3.0F, var5 + 4.0F, 13.0F, 14.0F);
      float var13 = this.hot("back", var12.contains(var2, var3));
      if (var13 > 0.01F) {
         var1.drawRoundedRect(
            var12.WeatherRenderer(),
            var12.WeatherPresets(),
            var12.width(),
            var12.height(),
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var12.height() / 2.0F),
            var8.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * var13)
         );
      }

      MenuGlyph.CHEVRON_LEFT
         .draw(
            var1,
            var12.WeatherRenderer() + 3.5F - var13,
            var11 - 3.0F,
            var8.getTextTertiary().lI11lIl11Il11111llll().IllI1l1l1(var8.getTextEnable().lI11lIl11Il11111llll(), var13).I1lllIIlIlll(var7)
         );
      this.hit(BugReportTab.Zone.HEADER, var12, "back", true, this::startCompose);
      Font var14 = Fonts.NEW_MEDIUM.getFont(5.2F);
      Font var15 = tinyFont();
      float var16 = var4 + 8.0F + 14.0F;
      String var17 = var10 == null ? t("gui.support.tab.report") : var10.I111lIlIllIl11Il11l();
      String var18 = "#" + var9.l1l11l1I1l1II1llII1I11();
      String var19 = var10 == null ? "" : this.statusLabel(var10);
      float var20 = var19.isEmpty() ? 0.0F : pillWidth(var15, var19) + 4.0F;
      float var21 = var6 - 16.0F - 14.0F - var20 - var15.width(var18) - 6.0F;
      var1.drawText(var14, var14.clip(var17, var21), var16, var11 - var14.height() / 2.0F, var8.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var7));
      var1.drawText(
         var15,
         var18,
         var16 + Math.min(var14.width(var17), var21) + 4.0F,
         var11 - var15.height() / 2.0F + 0.5F,
         var8.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var7)
      );
      if (var10 != null) {
         pill(var1, var15, var4 + var6 - 8.0F - pillWidth(var15, var19), var11 - (var15.height() + 3.6F) / 2.0F, var19, statusColor(var10, var8), var7);
      }

      var1.drawRect(var4 + 8.0F, var5 + 22.0F - 1.0F, var6 - 16.0F, 1.0F, var8.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * 2.0F));
   }

   @Override
   protected float footerHeight() {
      I1I1lI111lII1 var1 = I1I1lI111lII1.l11IlII1111I1IlIll11llll11lI1();
      if (!var1.ll11lIllIlI1IlI1I111111IlIlIll()) {
         return 0.0F;
      }

      if (this.replyClosed()) {
         return 30.0F;
      }

      boolean var2 = !this.threadOpen();
      List var3 = var2 ? this.pending : this.replyPending;
      FormField var4 = var2 ? this.description : this.reply;
      float var5 = GuiStyle.PADDING.intValue() * 2.0F + 2.0F + var4.height(textFont(), this.fieldWidth());
      if (var2) {
         var5 += 17.0F;
      }

      if (!var3.isEmpty() || this.importing > 0) {
         var5 += 26.0F;
      }

      if (!var1.error().isEmpty()) {
         var5 += tinyFont().height() + 3.0F;
      }

      return var5;
   }

   private void buildAside(I1I1lI111lII1 var1) {
      this.asideCustom(40.0F, this::renderCoinsCard, this.openPass, null);
      this.row("gui.support.new").icon(MenuGlyph.PLUS).onClick(this::startCompose).selected(() -> this.composing).description("gui.support.newHint").addAside();
      this.asideCaption("gui.support.caption.reports");
      List var2 = var1.IIl1III1I1IlllI1IlIllII1l1lIll();
      if (!var1.l1II1Illll1() && !var1.IlII11Il1lIllI1II().isEmpty()) {
         String var5 = var1.IlII11Il1lIllI1II();
         this.asideCustom(
            34.0F,
            (var1x, var2x, var3, var4x, var5x, var6, var7, var8) -> wrapped(
               var1x, var4x + 8.0F, var5x + 3.0F, var6 - 16.0F, t("gui.support.reports.error") + ": " + var5, smallFont(), DANGER.I1lllIIlIlll(var7 * 0.9F), 3
            )
         );
      } else if (!var1.l1II1Illll1() && var1.ll11lIllIlI1IlI1I111111IlIlIll()) {
         this.asideCustom(48.0F, (var0, var1x, var2x, var3, var4x, var5x, var6, var7) -> {
            skeleton(var0, var7, var3 + 8.0F, var4x + 4.0F, var5x - 16.0F, 16.0F, 0, var6);
            skeleton(var0, var7, var3 + 8.0F, var4x + 24.0F + 4.0F, var5x - 16.0F, 16.0F, 1, var6);
         });
      } else if (var2.isEmpty()) {
         this.asideCustom(
            30.0F,
            (var0, var1x, var2x, var3, var4x, var5x, var6, var7) -> wrapped(
               var0,
               var3 + 8.0F,
               var4x + 3.0F,
               var5x - 16.0F,
               t("gui.support.reports.empty"),
               smallFont(),
               var7.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var6),
               3
            )
         );
      } else {
         for (I1I1lI111lII1.lIIl11l111lIIl1ll var4 : var2) {
            this.asideCustom(
               24.0F,
               (var2x, var3, var4x, var5x, var6, var7, var8, var9) -> this.renderReportRow(var2x, var3, var4x, var5x, var6, var7, var8, var9, var4),
               () -> this.openReport(var4),
               () -> !this.composing && I1I1lI111lII1.l11IlII1111I1IlIll11llll11lI1().l1l11l1I1l1II1llII1I11() == var4.II1IIlIIll111()
            );
         }
      }
   }

   private static Font nameFont() {
      return Fonts.NEW_MEDIUM.getFont(4.6F);
   }

   private static void drawCover(
      org.zenith.utility.render.display.base.Animation var0, Identifier var1, MojangApi var2, float var3, float var4
   ) {
      float var5 = var2.width() / Math.max(1.0F, var2.height());
      float var6 = 0.0F;
      float var7 = 0.0F;
      float var8 = 1.0F;
      float var9 = 1.0F;
      if (var3 > var5) {
         float var10 = var5 / var3;
         var6 = (1.0F - var10) / 2.0F;
         var8 = 1.0F - var6;
      } else if (var3 < var5) {
         float var11 = var3 / var5;
         var7 = (1.0F - var11) / 2.0F;
         var9 = 1.0F - var7;
      }

      var0.drawRoundedTexture(
         var1,
         var2.WeatherRenderer(),
         var2.WeatherPresets(),
         var2.width(),
         var2.height(),
         org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(3.0F),
         Color.Sa.I1lllIIlIlll(var4),
         var6,
         var7,
         var8,
         var9
      );
   }

   private void unfocusAll() {
      this.moduleSearch.setFocused(false);
      this.description.setFocused(false);
      this.reply.setFocused(false);
   }

   private FormField focused() {
      if (this.moduleSearch.isFocused()) {
         return this.moduleSearch;
      } else if (this.description.isFocused()) {
         return this.description;
      } else {
         return this.reply.isFocused() ? this.reply : null;
      }
   }

   private static void botAvatar(org.zenith.utility.render.display.base.Animation var0, float var1, float var2, float var3, ZenithStyle var4) {
      var0.drawRoundedRect(
         var1,
         var2,
         16.0F,
         16.0F,
         org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(8.0F),
         var4.getPrimaryColor().lI11lIl11Il11111llll().CosmeticsCatalog(0.22F).I1lllIIlIlll(var3)
      );
      MenuGlyph.WARNING.draw(var0, var1 + 5.0F, var2 + 5.0F - 0.3F, var4.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var3));
   }

   private void renderReportRow(
      org.zenith.utility.render.display.base.Animation var1,
      int var2,
      int var3,
      float var4,
      float var5,
      float var6,
      float var7,
      ZenithStyle var8,
      I1I1lI111lII1.lIIl11l111lIIl1ll var9
   ) {
      I1I1lI111lII1 var10 = I1I1lI111lII1.l11IlII1111I1IlIll11llll11lI1();
      boolean var11 = !this.composing && var10.l1l11l1I1l1II1llII1I11() == var9.II1IIlIIll111();
      MojangApi var12 = new MojangApi(var4 + 8.0F - 2.0F, var5 + 1.0F, var6 - 16.0F + 4.0F, 22.0F);
      float var13 = this.hot("pick:" + var9.II1IIlIIll111(), var11);
      float var14 = this.hot("row:" + var9.II1IIlIIll111(), var12.contains(var2, var3));
      float var15 = Math.max(var13, var14 * 0.45F);
      if (var15 > 0.002F) {
         var1.drawRoundedRect(
            var12.WeatherRenderer(),
            var12.WeatherPresets(),
            var12.width(),
            var12.height(),
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(GuiStyle.ROUND.intValue() * 0.5F),
            var8.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * var15)
         );
      }

      Color var16 = statusColor(var9, var8);
      float var17 = var4 + 8.0F;
      float var18 = var5 + 4.0F;
      var1.drawRoundedRect(
         var17,
         var18,
         16.0F,
         16.0F,
         org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(8.0F),
         var16.CosmeticsCatalog(0.16F).I1lllIIlIlll(var7)
      );
      statusGlyph(var9).draw(var1, var17 + 5.0F, var18 + 5.0F, var16.I1lllIIlIlll(var7));
      Font var19 = Fonts.NEW_MEDIUM.getFont(5.0F);
      Font var20 = smallFont();
      Font var21 = tinyFont();
      float var22 = var17 + 16.0F + 4.0F;
      float var23 = var4 + var6 - 8.0F;
      float var24 = var5 + (24.0F - var19.height() - var20.height() - 1.0F) / 2.0F;
      String var25 = ago(var9.IlI11lIIlIl1Il1I1lI());
      var1.drawText(var21, var25, var23 - var21.width(var25), var24 + 1.0F, var8.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * 0.8F));
      var1.drawText(
         var19,
         var19.clip(var9.I111lIlIllIl11Il11l(), var23 - var22 - var21.width(var25) - 3.0F),
         var22,
         var24,
         var8.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var7)
      );
      String var26 = this.statusLabel(var9)
         + (var9.IIl1Ill1lIII1I11lIl1l1IIIl() > 0 ? " · +" + var9.IIl1Ill1lIII1I11lIl1l1IIIl() : "")
         + " · #"
         + var9.II1IIlIIll111();
      float var27 = var23 - var22;
      float var28 = this.hot("unread:" + var9.II1IIlIIll111(), var10.II1Il11l111II11IIl(var9));
      if (var28 > 0.01F) {
         float var29 = 6.0F;
         float var30 = 0.6F + 0.4F * var28;
         var1.pushMatrix();
         var1.getMatrices().translate(var23 - var29 / 2.0F, var24 + var19.height() + 1.0F + var20.height() / 2.0F);
         var1.getMatrices().scale(var30, var30);
         var1.drawRoundedRect(
            -var29 / 2.0F,
            -var29 / 2.0F,
            var29,
            var29,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var29 / 2.0F),
            var8.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * var28)
         );
         var1.popMatrix();
         var27 -= var29 * var28 + 3.0F;
      }

      var1.drawText(
         var20,
         var20.clip(var26, var27),
         var22,
         var24 + var19.height() + 1.0F,
         var8.getTextTertiary().lI11lIl11Il11111llll().IllI1l1l1(var8.getTextSecondary().lI11lIl11Il11111llll(), var28).I1lllIIlIlll(var7)
      );
      if (var12.contains(var2, var3)) {
         HoverInfo.request(var9.I111lIlIllIl11Il11l(), var9.I11lI1Il11IllIlIl11I());
      }
   }

   private void choose(BugReportTab.Choice var1) {
      this.module = var1.value();
      this.moduleLabel = var1.label();
      this.moduleGlyph = var1.glyph();
      this.closeDrop();
      this.focus(this.description);
      org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().Animation().lIIIII1IIlIll1Il11();
   }

   private static String size(long var0) {
      if (var0 < 1024L) {
         return var0 + " B";
      } else {
         return var0 < 1048576L ? var0 / 1024L + " KB" : String.format(Locale.ROOT, "%.1f MB", (float)var0 / 1024.0F / 1024.0F);
      }
   }

   private void submit(String var1, String var2, List<II1Il11l111II11IIl.l1I1IlllIlI> var3, JsonObject var4) {
      I1I1lI111lII1.l11IlII1111I1IlIll11llll11lI1()
         .II1Il11l111II11IIl(var1, var2, var3, var4)
         .whenComplete((var1x, var2x) -> MinecraftClient.getInstance().execute(() -> {
            if (var2x == null) {
               org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().Animation().lllIIll1IIIIllllI1111111ll();
               this.resetCompose();
               this.composing = false;
               this.lastThreadSize = -1;
               this.resetScroll();
               this.replayMainFrom(0);
               this.notice(t("gui.support.sent"));
            }

            this.invalidate();
         }));
      this.invalidate();
      this.scrollToEnd();
   }

   void attachFiles(List<Path> var1) {
      List var2 = this.target();

      for (Path var4 : var1) {
         if (this.room(var2) <= 0) {
            this.notice(t("gui.support.shots.limit").replace("{n}", String.valueOf(4)));
            break;
         }

         if (!II1Il11l111II11IIl.I1lIIII1III1lIlIl1l(var4)) {
            this.notice(t("gui.support.shots.type") + " " + var4.getFileName());
         } else {
            this.importing++;
            Thread.ofPlatform().daemon(true).name("zenith-bug-attach").start(() -> {
               try {
                  II1Il11l111II11IIl.l1I1IlllIlI var3 = II1Il11l111II11IIl.MojangApi(var4);
                  MinecraftClient.getInstance().execute(() -> {
                     this.importing--;
                     var2.add(var3);
                     this.invalidate();
                  });
               } catch (Exception var4x) {
                  MinecraftClient.getInstance().execute(() -> {
                     this.importing--;
                     this.notice(var4x.getMessage());
                     this.invalidate();
                  });
               }
            });
         }
      }

      this.invalidate();
   }

   private FormField typingTarget() {
      if (this.dropOpen) {
         return this.moduleSearch;
      } else if (!this.threadOpen()) {
         return this.description;
      } else {
         return I1I1lI111lII1.l11IlII1111I1IlIll11llll11lI1().lI1111l111111ll() ? null : this.reply;
      }
   }

   private static void typingDots(org.zenith.utility.render.display.base.Animation var0, float var1, float var2, ZenithStyle var3, float var4) {
      long var5 = System.currentTimeMillis();

      for (int var7 = 0; var7 < 3; var7++) {
         float var8 = (float)Math.sin(var5 / 160.0 - var7 * 0.9);
         float var9 = Math.max(0.0F, var8) * 1.4F;
         var0.drawRoundedRect(
            var1 + var7 * 3.2F,
            var2 - 1.0F - var9,
            2.0F,
            2.0F,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.0F),
            var3.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var4 * (0.45F + 0.55F * Math.max(0.0F, var8)))
         );
      }
   }

   private void renderWaiting(
      org.zenith.utility.render.display.base.Animation var1,
      int var2,
      int var3,
      float var4,
      float var5,
      float var6,
      float var7,
      ZenithStyle var8
   ) {
      Font var9 = smallFont();
      String var10 = t("gui.support.waiting");
      float var11 = var9.width(var10) + 14.0F;
      float var12 = var4 + (var6 - var11) / 2.0F;
      typingDots(var1, var12, var5 + 7.0F, var8, var7);
      var1.drawText(var9, var10, var12 + 12.0F, var5 + 7.0F - var9.height() / 2.0F, var8.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var7));
   }

   @Override
   public void tick() {
      I1I1lI111lII1 var1 = I1I1lI111lII1.l11IlII1111I1IlIll11llll11lI1();
      if (var1.revision() != this.builtRevision) {
         this.invalidate();
         long var2 = var1.l1l11l1I1l1II1llII1I11();
         int var4 = var1.II1IlllIIl11l().size();
         if (!this.composing && (var2 != this.lastThreadTicket || var4 != this.lastThreadSize)) {
            if (var2 == this.lastThreadTicket && var4 > this.lastThreadSize && this.lastThreadSize >= 0) {
               this.arrival.reset(0.0F);
               this.arrival.IllI1l1l1(1.0F);
            }

            this.lastThreadTicket = var2;
            this.lastThreadSize = var4;
            this.scrollToEnd();
         }
      }
   }

   private void openPreview(II1Il11l111II11IIl.l1I1IlllIlI var1, String var2, String var3) {
      this.previewPending = var1;
      this.previewRemote = var2;
      this.previewName = var3 == null ? "" : var3;
      this.previewAnimation.reset(0.0F);
      this.previewAnimation.IllI1l1l1(1.0F);
   }

   private void toolButton(
      org.zenith.utility.render.display.base.Animation var1,
      int var2,
      int var3,
      MojangApi var4,
      String var5,
      MenuGlyph var6,
      boolean var7,
      float var8,
      ZenithStyle var9,
      Runnable var10,
      String var11,
      String var12
   ) {
      boolean var13 = var7 && var4.contains(var2, var3);
      float var14 = this.hot("tool:" + var5, var13);
      float var15 = Smooth.press(this.pressedAt.getOrDefault("tool:" + var5, 0L), 320L);
      Color var16 = var9.getPrimaryColor().lI11lIl11Il11111llll();
      var1.drawRoundedRect(
         var4.WeatherRenderer(),
         var4.WeatherPresets(),
         var4.width(),
         var4.height(),
         org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(4.0F),
         var9.getFieldSurfaceBackground()
            .lI11lIl11Il11111llll()
            .IllI1l1l1(var16.CosmeticsCatalog(0.3F), 0.2F + var14 * 0.5F + var15 * 0.3F)
            .I1lllIIlIlll(var8)
      );
      var6.draw(
         var1,
         var4.WeatherRenderer() + (var4.width() - 6.0F) / 2.0F,
         var4.WeatherPresets() + (var4.height() - 6.0F) / 2.0F,
         (var7 ? var9.getTextSecondary().lI11lIl11Il11111llll().IllI1l1l1(var16, var14) : var9.getTextTertiary().lI11lIl11Il11111llll()).I1lllIIlIlll(var8)
      );
      if (var7) {
         this.hit(BugReportTab.Zone.FOOTER, var4, "tool:" + var5, true, () -> {
            this.pressedAt.put("tool:" + var5, System.currentTimeMillis());
            var10.run();
         });
      }

      if (var4.contains(var2, var3)) {
         HoverInfo.request(t(var11), t(var12));
      }
   }

   @Override
   protected String headerTitle() {
      if (__avt == 23070) {
         return t("gui.support.tab.report");
      } else {
         throw new IllegalStateException();
      }
   }

   private void renderMessage(
      org.zenith.utility.render.display.base.Animation var1,
      int var2,
      int var3,
      float var4,
      float var5,
      float var6,
      float var7,
      ZenithStyle var8,
      I1I1lI111lII1.IllI1l1l1 var9,
      boolean var10,
      boolean var11
   ) {
      float var12 = var11 ? this.arrival.II1Il11l111II11IIl(1.0F) : 1.0F;
      var7 *= 0.25F + 0.75F * var12;
      String var13 = var9.body() == null ? "" : var9.body();
      String var14 = clean(var13);
      if (var9.l1I11III1lllIII1l()) {
         this.renderVerdict(var1, var4, var5, var6, var7, var8, var13, var14, var12);
      } else {
         boolean var15 = var9.mine();
         float var16 = (1.0F - var12) * (var15 ? 12.0F : -12.0F);
         Font var17 = textFont();
         Font var18 = nameFont();
         Font var19 = tinyFont();
         float var20 = this.bubbleWidth(var6, !var15);
         List var21 = var14.isBlank() ? List.of() : paragraphs(var14, var17, var20 - 14.0F, 60);
         String var22 = var9.author() != null && !var9.author().isBlank() ? var9.author() : t("gui.support.staff");
         String var23 = clock(var9.Ill11lI1lIlllIl());
         float var24 = var19.width(var23) + 6.0F;

         for (String var26 : var21) {
            var24 = Math.max(var24, var17.width(var26));
         }

         if (!var15 && var10) {
            var24 = Math.max(var24, var18.width(var22) + 4.0F + tinyFont().width(t("gui.support.staff")));
         }

         boolean var37 = !var9.I1I111ll().isEmpty();
         float var38 = var37 ? var20 : Math.min(var20, var24 + 14.0F);
         float var27 = this.messageHeight(var9, var6, var10) - 5.0F;
         float var28 = (var15 ? var4 + var6 - 8.0F - var38 : var4 + 8.0F + 16.0F + 4.0F) + var16;
         if (!var15 && var10) {
            staffAvatar(var1, var22, var4 + 8.0F + var16, var5, var7, var8);
         }

         bubble(var1, var8, var28, var5, var38, var27, var15, var7);
         float var29 = var5 + 5.0F;
         if (!var15 && var10) {
            var1.drawText(var18, var22, var28 + 7.0F, var29, var8.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var7));
            var1.drawText(
               tinyFont(),
               t("gui.support.staff"),
               var28 + 7.0F + var18.width(var22) + 4.0F,
               var29 + 0.6F,
               var8.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * 0.9F)
            );
            var29 += var18.height() + 2.0F;
         }

         for (String var31 : var21) {
            var1.drawText(var17, var31, var28 + 7.0F, var29, var8.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * 0.92F));
            var29 += lineHeight(var17);
         }

         if (var37) {
            var29 += 2.0F;
            float var40 = (var38 - 14.0F - 3.0F) / 2.0F;
            float var41 = this.thumbHeight(var38);
            int var32 = 0;

            for (I1I1lI111lII1.II1Il11l111II11IIl var34 : var9.I1I111ll()) {
               if (var34.Setting()) {
                  MojangApi var35 = new MojangApi(var28 + 7.0F + var32 * (var40 + 3.0F), var29, var40, var41);
                  this.drawRemoteThumb(var1, var8, var34, var35, var2, var3, var7);
                  if (++var32 == 2) {
                     var32 = 0;
                     var29 += var41 + 3.0F;
                  }
               }
            }

            if (var32 != 0) {
               var29 += var41 + 3.0F;
            }

            Font var42 = smallFont();

            for (I1I1lI111lII1.II1Il11l111II11IIl var44 : var9.I1I111ll()) {
               if (!var44.Setting()) {
                  MenuGlyph.FILE_LOG.draw(var1, var28 + 7.0F, var29 + 2.0F, var8.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var7));
                  var1.drawText(
                     var42,
                     var42.clip(var44.lIIII11lIIl1() + " · " + size(var44.size()), var38 - 14.0F - 9.0F),
                     var28 + 7.0F + 9.0F,
                     var29 + (11.0F - var42.height()) / 2.0F,
                     var8.getTextSecondary().lI11lIl11Il11111llll().I1lllIIlIlll(var7)
                  );
                  var29 += 11.0F;
               }
            }
         }

         var1.drawText(
            var19,
            var23,
            var28 + var38 - 7.0F - var19.width(var23),
            var5 + var27 - 5.0F - var19.height() + 0.5F,
            var8.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var7)
         );
      }
   }

   private void renderCoinsCard(
      org.zenith.utility.render.display.base.Animation var1,
      int var2,
      int var3,
      float var4,
      float var5,
      float var6,
      float var7,
      ZenithStyle var8
   ) {
      I1I1lI111lII1.l1lll11l1l var9 = I1I1lI111lII1.l11IlII1111I1IlIll11llll11lI1().I11IlIlI1II111IIIlIIlI1l();
      MojangApi var10 = new MojangApi(var4 + 8.0F - 2.0F, var5 + 3.0F, var6 - 16.0F + 4.0F, 34.0F);
      boolean var11 = var10.contains(var2, var3);
      float var12 = this.hot("coins", var11);
      var1.drawRoundedRect(
         var10.WeatherRenderer(),
         var10.WeatherPresets(),
         var10.width(),
         var10.height(),
         org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(GuiStyle.ROUND.intValue() * 0.6F),
         var8.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * (0.55F + 0.45F * var12))
      );
      float var13 = var10.WeatherRenderer() + 5.0F;
      float var14 = var10.WeatherPresets() + (var10.height() - 16.0F) / 2.0F;
      var1.drawRoundedRect(
         var13,
         var14,
         16.0F,
         16.0F,
         org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(8.0F),
         var8.getPrimaryColor().lI11lIl11Il11111llll().CosmeticsCatalog(0.16F + 0.08F * var12).I1lllIIlIlll(var7)
      );
      bigGlyph(var1, MenuGlyph.COINS, var13 + 8.0F, var14 + 8.0F, 1.15F + var12 * 0.15F, var8.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var7));
      float var15 = var13 + 16.0F + 5.0F;
      float var16 = var10.WeatherRenderer() + var10.width() - 5.0F;
      Font var17 = Fonts.NEW_MEDIUM.getFont(5.0F);
      Font var18 = smallFont();
      Font var19 = tinyFont();
      if (var9 == null) {
         skeleton(var1, var8, var15, var10.WeatherPresets() + 7.0F, 40.0F, 6.0F, 0, var7);
         skeleton(var1, var8, var15, var10.WeatherPresets() + 17.0F, var16 - var15, 3.0F, 1, var7);
      } else {
         String var20 = var9.IIl1Ill1lIII1I11lIl1l1IIIl() + " " + t("gui.support.coins");
         var1.drawText(var17, var20, var15, var10.WeatherPresets() + 6.0F, var8.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var7));
         String var21 = t("gui.support.pass.levelShort").replace("{n}", String.valueOf(var9.IIl11I11lI1lI()));
         var1.drawText(
            var19, var21, var16 - var19.width(var21), var10.WeatherPresets() + 6.5F, var8.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var7)
         );
         float var22 = var9.IIlIIllIIlIIlIIIl();
         float var23 = var9.lIlll11l11l1l11lll111I1IllI() > 0
            ? (var9.IIl1Ill1lIII1I11lIl1l1IIIl() - var22) / Math.max(1.0F, var9.lIlll11l11l1l11lll111I1IllI() - var22)
            : 1.0F;
         float var24 = var16 - var15;
         var1.drawRoundedRect(
            var15,
            var10.WeatherPresets() + 15.0F,
            var24,
            2.0F,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.0F),
            var8.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * 3.0F)
         );
         var1.drawRoundedRect(
            var15,
            var10.WeatherPresets() + 15.0F,
            Math.max(2.0F, var24 * MathHelper.clamp(var23, 0.0F, 1.0F)),
            2.0F,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.0F),
            var8.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var7)
         );
         int var25 = var9.lIIlIllIIll1();
         String var26 = var25 > 0
            ? t("gui.support.pass.ready").replace("{n}", String.valueOf(var25))
            : (
               var9.lIlll11l11l1l11lll111I1IllI() > 0
                  ? t("gui.support.pass.toNext").replace("{n}", String.valueOf(var9.lIlll11l11l1l11lll111I1IllI() - var9.IIl1Ill1lIII1I11lIl1l1IIIl()))
                  : t("gui.support.pass.done")
            );
         var1.drawText(
            var18,
            var18.clip(var26, var24),
            var15,
            var10.WeatherPresets() + 20.0F,
            (var25 > 0 ? var8.getPrimaryColor() : var8.getTextTertiary()).lI11lIl11Il11111llll().I1lllIIlIlll(var7)
         );
         if (var11) {
            HoverInfo.request(t("gui.support.tab.pass"), t("gui.support.pass.desc"));
         }
      }
   }

   private void send() {
      I1I1lI111lII1 var1 = I1I1lI111lII1.l11IlII1111I1IlIll11llll11lI1();
      if (!var1.I1lIIIll1lIIl1IllllIlIll11() && this.importing <= 0) {
         if (this.module.isEmpty()) {
            this.notice(t("gui.support.send.notReady"));
            this.openDrop();
         } else {
            String var2 = this.description.get();
            if (var2.length() < 15) {
               this.notice(t("gui.support.describe.min").replace("{n}", String.valueOf(15)));
               this.focus(this.description);
            } else {
               ArrayList var3 = new ArrayList<>(this.pending);
               JsonObject var4 = I1I1lI111lII1.l1lII1IllIII();
               String var5 = this.module;
               this.description.setFocused(false);
               if (!this.includeLog) {
                  this.submit(var5, var2, var3, var4);
               } else {
                  Thread.ofPlatform().daemon(true).name("zenith-bug-log").start(() -> {
                     II1Il11l111II11IIl.l1I1IlllIlI var5x = II1Il11l111II11IIl.ll1ll1l1I1lI();
                     MinecraftClient.getInstance().execute(() -> {
                        if (var5x != null) {
                           var3.add(var5x);
                        }

                        this.submit(var5, var2, var3, var4);
                     });
                  });
               }
            }
         }
      }
   }

   @Override
   public void close() {
      this.unfocusAll();
      this.closeDrop();
   }

   private void sendReply() {
      I1I1lI111lII1 var1 = I1I1lI111lII1.l11IlII1111I1IlIll11llll11lI1();
      long var2 = var1.l1l11l1I1l1II1llII1I11();
      String var4 = this.reply.get();
      if (var2 != 0L && this.canReply()) {
         ArrayList var5 = new ArrayList<>(this.replyPending);
         var1.l1I1IlllIlI(var2, var4, var5).whenComplete((var2x, var3) -> MinecraftClient.getInstance().execute(() -> {
            if (var3 == null) {
               org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().Animation().lllIIll1IIIIllllI1111111ll();
               this.reply.clear();

               for (II1Il11l111II11IIl.l1I1IlllIlI var4x : var5) {
                  var4x.release();
                  this.addedAt.remove(var4x);
               }

               this.replyPending.removeAll(var5);
               this.scrollToEnd();
            }

            this.invalidate();
         }));
         this.invalidate();
      }
   }

   private float attachmentsHeight(List<I1I1lI111lII1.II1Il11l111II11IIl> var1, float var2) {
      int var3 = 0;
      int var4 = 0;

      for (I1I1lI111lII1.II1Il11l111II11IIl var6 : var1) {
         if (var6.Setting()) {
            var3++;
         } else {
            var4++;
         }
      }

      return var3 + var4 == 0 ? 0.0F : 2.0F + (var3 + 1) / 2 * (this.thumbHeight(var2) + 3.0F) + var4 * 11.0F;
   }

   private boolean threadOpen() {
      return !this.composing && I1I1lI111lII1.l11IlII1111I1IlIll11llll11lI1().l1l11l1I1l1II1llII1I11() != 0L;
   }

   private static String ago(long var0) {
      if (var0 <= 0L) {
         return "";
      } else {
         long var2 = Math.max(0L, (System.currentTimeMillis() - var0) / 1000L);
         if (var2 < 60L) {
            return t("gui.support.time.now");
         } else if (var2 < 3600L) {
            return t("gui.support.time.min").replace("{n}", String.valueOf(var2 / 60L));
         } else {
            return var2 < 86400L
               ? t("gui.support.time.hour").replace("{n}", String.valueOf(var2 / 3600L))
               : t("gui.support.time.day").replace("{n}", String.valueOf(var2 / 86400L));
         }
      }
   }

   private void lambda$sendReply$31(MinecraftClient var1, Consumer var2, NativeImage var3) {
   }

   @Override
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
      I1I1lI111lII1 var9 = I1I1lI111lII1.l11IlII1111I1IlIll11llll11lI1();
      var1.drawRect(var4 + 8.0F, var5, var6 - 16.0F, 1.0F, var8.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * 2.0F));
      if (this.replyClosed()) {
         this.selectorRect = null;
         Font var30 = smallFont();
         var1.drawText(
            var30,
            t("gui.support.closed"),
            var4 + 8.0F,
            var5 + (30.0F - var30.height()) / 2.0F,
            var8.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var7)
         );
         String var31 = t("gui.support.new");
         float var32 = Fonts.NEW_MEDIUM.getFont(4.8F).width(var31) + 6.0F + 18.0F;
         MojangApi var33 = new MojangApi(var4 + var6 - 8.0F - var32, var5 + 8.0F, var32, 14.0F);
         this.button(var1, var8, "again", var33, MenuGlyph.PLUS, var31, 1, true, var2, var3, var7);
         this.hit(BugReportTab.Zone.FOOTER, var33, "again", true, this::startCompose);
      } else {
         boolean var10 = !this.threadOpen();
         List var11 = var10 ? this.pending : this.replyPending;
         FormField var12 = var10 ? this.description : this.reply;
         float var13 = var5 + GuiStyle.PADDING.intValue() + 2.0F;
         if (var10) {
            this.renderSelector(var1, var2, var3, var4 + 8.0F, var13, var6 - 16.0F, var7, var8);
            var13 += 17.0F;
         } else {
            this.selectorRect = null;
         }

         if (!var11.isEmpty() || this.importing > 0) {
            this.renderStrip(var1, var2, var3, var4 + 8.0F, var13, var7, var8, var11, var10 ? "wiz" : "reply");
            var13 += 26.0F;
         }

         float var14 = var4 + 8.0F + 18.0F + 4.0F;
         float var15 = this.fieldWidth();
         String var16 = t(var10 ? "gui.support.describe.hint" : "gui.support.reply.hint");
         float var17 = var12.render(
            var1,
            textFont(),
            var14,
            var13,
            var15,
            var7,
            var16,
            var8.getFieldSurfaceBackground().lI11lIl11Il11111llll(),
            var8.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(2.0F),
            var8.getPrimaryColor().lI11lIl11Il11111llll(),
            var8.getTextEnable().lI11lIl11Il11111llll(),
            var8.getTextTertiary().lI11lIl11Il11111llll()
         );
         if (var12.bounds() != null) {
            this.hit(BugReportTab.Zone.FOOTER, var12.bounds(), var10 ? "describe" : "reply", false, () -> this.focus(var12));
         }

         float var18 = (var17 - 2.0F) / 2.0F;
         boolean var19 = this.room(var11) > 0;
         this.toolButton(
            var1,
            var2,
            var3,
            new MojangApi(var4 + 8.0F, var13, 18.0F, var18),
            "attach",
            MenuGlyph.PLUS,
            var19,
            var7,
            var8,
            this::pickFiles,
            "gui.support.shots.file",
            II1Il11l111II11IIl.I11l11lllllI11I111Il1() ? "gui.support.shots.hint" : "gui.support.shots.hintNoPaste"
         );
         this.toolButton(
            var1,
            var2,
            var3,
            new MojangApi(var4 + 8.0F, var13 + var18 + 2.0F, 18.0F, var18),
            "shot",
            MenuGlyph.CAMERA,
            var19,
            var7,
            var8,
            this::screenshot,
            "gui.support.shots.capture",
            "gui.support.shots.captureHint"
         );
         boolean var20 = var10 ? this.canSend() : this.canReply();
         MojangApi var21 = new MojangApi(var14 + var15 + 4.0F, var13, 30.0F, var17);
         boolean var22 = var20 && var21.contains(var2, var3);
         float var23 = this.hot("send", var22);
         float var24 = Smooth.press(this.pressedAt.getOrDefault("send", 0L), 320L);
         Color var25 = var8.getPrimaryColor().lI11lIl11Il11111llll();
         float var26 = var20 ? 0.06F * pulse(0.6F) : 0.0F;
         var1.drawRoundedRect(
            var21.WeatherRenderer(),
            var21.WeatherPresets(),
            var21.width(),
            var21.height(),
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(5.0F),
            (var20
                  ? var25.CosmeticsCatalog(0.22F + var26 + var23 * 0.2F + var24 * 0.3F)
                  : var8.getFieldSurfaceBackground().lI11lIl11Il11111llll().IllI1l1l1(var8.getDisableActiveBg().lI11lIl11Il11111llll(), 0.4F))
               .I1lllIIlIlll(var7)
         );
         MenuGlyph.SEND
            .draw(
               var1,
               var21.WeatherRenderer() + 12.0F + var24 * 1.5F + var23 * 0.5F,
               var21.WeatherPresets() + (var17 - 6.0F) / 2.0F,
               (var20 ? var25.IllI1l1l1(Color.Sa, 0.3F + var23 * 0.4F) : var8.getTextTertiary().lI11lIl11Il11111llll()).I1lllIIlIlll(var7)
            );
         if (var20) {
            this.hit(BugReportTab.Zone.FOOTER, var21, "send", false, () -> {
               this.pressedAt.put("send", System.currentTimeMillis());
               if (var10) {
                  this.send();
               } else {
                  this.sendReply();
               }
            });
         }

         if (var21.contains(var2, var3)) {
            HoverInfo.request(t("gui.support.send"), t(var10 ? (var20 ? "gui.support.send.ready" : "gui.support.send.notReady") : "gui.support.reply.sendHint"));
         }

         int var27 = var12.get().length();
         Font var28 = tinyFont();
         if (var27 > 300) {
            String var29 = var27 + "/4000";
            var1.drawText(
               var28,
               var29,
               var14 + var15 - 4.0F - var28.width(var29),
               var13 + var17 - var28.height() - 2.0F,
               var8.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * 0.8F)
            );
         }

         String var34 = var9.error();
         if (!var34.isEmpty()) {
            var1.drawText(var28, var28.clip(var34, var6 - 16.0F), var4 + 8.0F, var13 + var17 + 2.0F, DANGER.I1lllIIlIlll(var7));
         }
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private String smallFont(long var1) {
      return null;
   }

   private static Color statusColor(I1I1lI111lII1.lIIl11l111lIIl1ll var0, ZenithStyle var1) {
      return switch (var0.l1II1IlIlIlIlI11I1()) {
         case "accepted" -> OK;
         case "rejected" -> DANGER;
         case "duplicate" -> var1.getTextTertiary().lI11lIl11Il11111llll();
         default -> var1.getPrimaryColor().lI11lIl11Il11111llll();
      };
   }

   private void resetCompose() {
      for (II1Il11l111II11IIl.l1I1IlllIlI var2 : this.pending) {
         var2.release();
         this.addedAt.remove(var2);
      }

      this.pending.clear();
      this.module = "";
      this.moduleLabel = "";
      this.moduleGlyph = MenuGlyph.TARGET;
      this.includeLog = false;
      this.description.clear();
      this.moduleSearch.clear();
      this.category = 0;
      this.choicesQuery = "\u0000";
   }

   private static float easeOut(float var0) {
      float var1 = 1.0F - MathHelper.clamp(var0, 0.0F, 1.0F);
      return 1.0F - var1 * var1 * var1;
   }

   private void closePreview() {
      this.previewPending = null;
      this.previewRemote = null;
   }

   private static List<String> paragraphs(String var0, Font var1, float var2, int var3) {
      ArrayList var4 = new ArrayList();

      for (String var8 : (var0 == null ? "" : var0).split("\n", -1)) {
         if (var4.size() >= var3) {
            break;
         }

         if (var8.isBlank()) {
            var4.add("");
         } else {
            var4.addAll(wrapText(var8.strip(), var1, var2, var3 - var4.size()));
         }
      }

      while (!var4.isEmpty() && ((String)var4.get(var4.size() - 1)).isEmpty()) {
         var4.remove(var4.size() - 1);
      }

      return var4.isEmpty() ? List.of("") : var4;
   }

   private void focus(FormField var1) {
      this.unfocusAll();
      var1.setFocused(true);
   }

   private boolean canSend() {
      I1I1lI111lII1 var1 = I1I1lI111lII1.l11IlII1111I1IlIll11llll11lI1();
      return !this.module.isEmpty() && this.description.get().length() >= 15 && !var1.I1lIIIll1lIIl1IllllIlIll11() && this.importing == 0;
   }

   private void renderVerdict(
      org.zenith.utility.render.display.base.Animation var1,
      float var2,
      float var3,
      float var4,
      float var5,
      ZenithStyle var6,
      String var7,
      String var8,
      float var9
   ) {
      boolean var10 = var7.startsWith("\ud83d\udd01");
      Color var11 = var7.startsWith("✅")
         ? OK
         : (var7.startsWith("❌") ? DANGER : (var10 ? var6.getTextSecondary().lI11lIl11Il11111llll() : var6.getPrimaryColor().lI11lIl11Il11111llll()));
      MenuGlyph var12 = var11 == OK ? MenuGlyph.CHECK : (var11 == DANGER ? MenuGlyph.CLOSE : (var10 ? MenuGlyph.COPY : MenuGlyph.SPARKLE));
      Font var13 = smallFont();
      List var14 = paragraphs(var8, var13, var4 - 16.0F - 26.0F, 10);
      float var15 = 0.0F;

      for (String var17 : var14) {
         var15 = Math.max(var15, var13.width(var17));
      }

      float var24 = var15 + 22.0F;
      float var25 = var14.size() * lineHeight(var13) + 8.0F;
      float var18 = 0.92F + 0.08F * var9;
      var1.pushMatrix();
      var1.getMatrices().translate(var2 + var4 / 2.0F, var3 + var25 / 2.0F);
      var1.getMatrices().scale(var18, var18);
      float var19 = -var24 / 2.0F;
      float var20 = -var25 / 2.0F;
      var1.drawRoundedRect(
         var19,
         var20,
         var24,
         var25,
         org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(Math.min(var25 / 2.0F, 6.0F)),
         var11.CosmeticsCatalog(0.14F).I1lllIIlIlll(var5)
      );
      var12.draw(var1, var19 + 6.0F, var20 + 4.0F, var11.I1lllIIlIlll(var5));
      float var21 = var20 + 4.0F;

      for (String var23 : var14) {
         var1.drawText(var13, var23, var19 + 16.0F, var21, var6.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var5 * 0.92F));
         var21 += lineHeight(var13);
      }

      var1.popMatrix();
   }

   private static String clean(String var0) {
      if (var0 == null) {
         return "";
      }

      StringBuilder var1 = new StringBuilder(var0.length());
      var0.codePoints().forEach(var1x -> {
         boolean var2 = var1x >= 126976 || var1x >= 9728 && var1x <= 10175 || var1x == 65039 || var1x == 8205;
         if (!var2) {
            var1.appendCodePoint(var1x);
         }
      });
      return var1.toString().replace("\r", "").strip();
   }

   private void pickFiles() {
      Thread.ofPlatform().daemon(true).name("zenith-bug-pick").start(() -> {
         MemoryStack var2 = MemoryStack.stackPush();

         String var1;
         try {
            String[] var3 = new String[]{"*.png", "*.jpg", "*.jpeg", "*.bmp", "*.gif", "*.log", "*.txt"};
            PointerBuffer var4 = var2.mallocPointer(var3.length);

            for (String var8 : var3) {
               var4.put(var2.UTF8(var8));
            }

            var4.flip();
            var1 = TinyFileDialogs.tinyfd_openFileDialog(t("gui.support.shots.file"), "", var4, t("gui.support.shots.filter"), true);
         } catch (Throwable var10) {
            if (var2 != null) {
               try {
                  var2.close();
               } catch (Throwable var9) {
                  var10.addSuppressed(var9);
               }
            }

            throw var10;
         }

         if (var2 != null) {
            var2.close();
         }

         if (var1 != null && !var1.isBlank()) {
            ArrayList var11 = new ArrayList();

            for (String var15 : var1.split("\\|")) {
               if (!var15.isBlank()) {
                  var11.add(Path.of(var15));
               }
            }

            MinecraftClient.getInstance().execute(() -> this.attachFiles(var11));
         }
      });
   }

   private void screenshot() {
      List var1 = this.target();
      if (this.room(var1) <= 0) {
         this.notice(t("gui.support.shots.limit").replace("{n}", String.valueOf(4)));
      } else {
         MinecraftClient var2 = MinecraftClient.getInstance();
         if (var2.world == null) {
            this.notice(t("gui.support.shots.noworld"));
         } else {
            if (!shotHooked) {
               shotHooked = true;
               EventManager.main().subscribe(ClientTickEvent.class, (byte)4, (var0, var1x) -> tickShot_R1());
            }

            if (shotPhase == -1) {
               this.importing++;
               shotDone = var3 -> {
                  if (var3 == null) {
                     this.importing--;
                     this.notice(t("gui.support.shots.failed"));
                     this.invalidate();
                  } else {
                     Thread.ofPlatform().daemon(true).name("zenith-bug-shot").start(() -> {
                        II1Il11l111II11IIl.l1I1IlllIlI var4 = null;
                        String var5 = null;

                        try {
                           var4 = II1Il11l111II11IIl.II1Il11l111II11IIl(var3, "screenshot");
                        } catch (Exception var10) {
                           var5 = var10.getMessage();
                        } finally {
                           var3.close();
                        }

                        II1Il11l111II11IIl.l1I1IlllIlI var6 = var4;
                        String var7 = var5;
                        var2.execute(() -> {
                           this.importing--;
                           if (var6 != null) {
                              var1.add(var6);
                           } else {
                              this.notice(var7);
                           }

                           this.invalidate();
                        });
                     });
                  }
               };
               shotPhase = 0;
               shotStartedAt = System.currentTimeMillis();
               var2.setScreen(null);
            }
         }
      }
   }

   private static void wrapped(
      org.zenith.utility.render.display.base.Animation var0,
      float var1,
      float var2,
      float var3,
      String var4,
      Font var5,
      Color var6,
      int var7
   ) {
      float var8 = var2;

      for (String var10 : wrapText(var4, var5, var3, var7)) {
         var0.drawText(var5, var10, var1, var8, var6);
         var8 += var5.height() + 2.0F;
      }
   }

   @Override
   protected float scrollStep() {
      return 26.0F;
   }

   private static void bubble(
      org.zenith.utility.render.display.base.Animation var0,
      ZenithStyle var1,
      float var2,
      float var3,
      float var4,
      float var5,
      boolean var6,
      float var7
   ) {
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var8 = var6
         ? new org.zenith.utility.render.display.base.II1Il11l111II11IIl(5.0F, 5.0F, 1.5F, 5.0F)
         : new org.zenith.utility.render.display.base.II1Il11l111II11IIl(5.0F, 5.0F, 5.0F, 1.5F);
      Color var9 = var6
         ? var1.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * 0.3F)
         : var1.getSurfaceEnableBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * 2.2F);
      var0.drawRoundedRectBatched(var2, var3, var4, var5, var8, var9);
      var0.flushRoundedRects();
   }

   private void renderSelector(
      org.zenith.utility.render.display.base.Animation var1,
      int var2,
      int var3,
      float var4,
      float var5,
      float var6,
      float var7,
      ZenithStyle var8
   ) {
      Font var9 = Fonts.NEW_MEDIUM.getFont(4.6F);
      Font var10 = tinyFont();
      boolean var11 = !this.module.isEmpty();
      String var12 = var11 ? this.moduleLabel : t("gui.support.module.pick");
      String var13 = this.pending.isEmpty() ? (II1Il11l111II11IIl.I11l11lllllI11I111Il1() ? t("gui.support.shots.pasteHint") : "") : this.pending.size() + "/4";
      float var14 = var13.isEmpty() ? 0.0F : var10.width(var13) + 6.0F;
      float var15 = Math.min(var6 - var14, var9.width(var12) + 12.0F + 16.0F);
      MojangApi var16 = new MojangApi(var4, var5, var15, 13.0F);
      this.selectorRect = var16;
      float var17 = this.dropAnimation.I1IlII1l1l1lll();
      boolean var18 = var16.contains(var2, var3);
      float var19 = Math.max(this.hot("selector", var18), var17);
      Color var20 = var8.getPrimaryColor().lI11lIl11Il11111llll();
      var1.drawRoundedRect(
         var16.WeatherRenderer(),
         var16.WeatherPresets(),
         var16.width(),
         var16.height(),
         org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(6.5F),
         var8.getDisableActiveBg()
            .lI11lIl11Il11111llll()
            .IllI1l1l1(var20.CosmeticsCatalog(0.25F), var11 ? 0.35F * var19 : 0.15F + 0.3F * var19)
            .I1lllIIlIlll(var7 * (0.8F + 0.4F * var19))
      );
      if (!var11) {
         float var21 = 0.35F + 0.35F * pulse(0.7F);
         var1.drawRoundedBorder(
            var16.WeatherRenderer(),
            var16.WeatherPresets(),
            var16.width(),
            var16.height(),
            0.3F,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(6.5F),
            var20.CosmeticsCatalog(var21 * (1.0F - var17)).I1lllIIlIlll(var7)
         );
      }

      float var22 = var16.WeatherRenderer() + 5.0F;
      this.moduleGlyph
         .draw(var1, var22, var5 + 3.5F, (var11 ? var20 : var8.getTextTertiary().lI11lIl11Il11111llll().IllI1l1l1(var20, var19)).I1lllIIlIlll(var7));
      var22 += 10.0F;
      var1.drawText(
         var9,
         var9.clip(var12, var16.WeatherRenderer() + var16.width() - var22 - 6.0F - 6.0F),
         var22,
         var5 + (13.0F - var9.height()) / 2.0F,
         (var11 ? var8.getTextEnable() : var8.getTextSecondary()).lI11lIl11Il11111llll().I1lllIIlIlll(var7)
      );
      MenuGlyph.drawChevron(
         var1,
         var16.WeatherRenderer() + var16.width() - 9.0F,
         var5 + 6.5F,
         1.0F - var17,
         var8.getTextTertiary().lI11lIl11Il11111llll().IllI1l1l1(var8.getTextEnable().lI11lIl11Il11111llll(), var19).I1lllIIlIlll(var7)
      );
      this.hit(BugReportTab.Zone.FOOTER, var16, "selector", true, this::toggleDrop);
      if (var18 && var11) {
         HoverInfo.request(t("gui.support.check.module"), t("gui.support.module.change"));
      }

      if (!var13.isEmpty()) {
         var1.drawText(
            var10,
            var13,
            var4 + var6 - var10.width(var13),
            var5 + (13.0F - var10.height()) / 2.0F,
            var8.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * 0.85F)
         );
      }
   }

   private void renderIntro(
      org.zenith.utility.render.display.base.Animation var1,
      int var2,
      int var3,
      float var4,
      float var5,
      float var6,
      float var7,
      ZenithStyle var8
   ) {
      float var9 = this.bubbleWidth(var6, true);
      float var10 = this.introHeight(var6) - 5.0F;
      botAvatar(var1, var4 + 8.0F, var5, var7, var8);
      float var11 = var4 + 8.0F + 16.0F + 4.0F;
      bubble(var1, var8, var11, var5, var9, var10, false, var7);
      float var12 = var5 + 5.0F;
      Font var13 = nameFont();
      var1.drawText(var13, t("gui.support.bot.name"), var11 + 7.0F, var12, var8.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var7));
      var12 += var13.height() + 2.0F;
      Font var14 = textFont();

      for (String var16 : paragraphs(t("gui.support.bot.intro"), var14, var9 - 14.0F, 8)) {
         var1.drawText(var14, var16, var11 + 7.0F, var12, var8.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * 0.92F));
         var12 += lineHeight(var14);
      }

      var12 += 3.0F;
      int var32 = this.description.get().length();
      String[][] var33 = new String[][]{
         {"gui.support.check.module", this.module.isEmpty() ? t("gui.support.check.choose") : this.moduleLabel},
         {
               "gui.support.check.shots",
               this.pending.isEmpty() ? t("gui.support.check.optional") : t("gui.support.shots.count").replace("{n}", String.valueOf(this.pending.size()))
         },
         {"gui.support.check.describe", var32 == 0 ? t("gui.support.check.empty") : var32 + " / 4000"}
      };
      boolean[] var17 = new boolean[]{!this.module.isEmpty(), !this.pending.isEmpty(), var32 >= 15};
      Runnable[] var18 = new Runnable[]{this::toggleDrop, this::pickFiles, () -> this.focus(this.description)};
      Font var19 = smallFont();

      for (int var20 = 0; var20 < var33.length; var20++) {
         MojangApi var21 = new MojangApi(var11 + 3.0F, var12 - 1.0F, var9 - 6.0F, 11.0F);
         boolean var22 = var21.contains(var2, var3);
         float var23 = this.hot("check:" + var20, var22);
         if (var23 > 0.01F) {
            var1.drawRoundedRect(
               var21.WeatherRenderer(),
               var21.WeatherPresets(),
               var21.width(),
               var21.height(),
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(3.0F),
               var8.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * var23 * 0.7F)
            );
         }

         float var24 = this.checks[var20].II1Il11l111II11IIl(var17[var20] ? 1.0F : 0.0F);
         float var25 = var11 + 7.0F + 3.0F;
         float var26 = var12 + 5.5F - 1.0F;
         var1.drawRoundedBorder(
            var25 - 3.0F,
            var26 - 3.0F,
            6.0F,
            6.0F,
            0.35F,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(3.0F),
            var8.getTextTertiary()
               .lI11lIl11Il11111llll()
               .IllI1l1l1(var8.getPrimaryColor().lI11lIl11Il11111llll(), MathHelper.clamp(var24, 0.0F, 1.0F))
               .I1lllIIlIlll(var7)
         );
         if (var24 > 0.01F) {
            float var27 = 6.0F * MathHelper.clamp(var24, 0.0F, 1.2F);
            var1.drawRoundedRect(
               var25 - var27 / 2.0F,
               var26 - var27 / 2.0F,
               var27,
               var27,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var27 / 2.0F),
               var8.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * MathHelper.clamp(var24, 0.0F, 1.0F))
            );
            SvgIcon.CHECK.draw(var1, var25 - 2.2F, var26 - 2.2F, 4.4F, Color.Sa.I1lllIIlIlll(var7 * MathHelper.clamp(var24, 0.0F, 1.0F)));
         }

         String var38 = t(var33[var20][0]);
         var1.drawText(
            var19,
            var38,
            var25 + 6.0F,
            var12 + (11.0F - var19.height()) / 2.0F - 1.0F,
            (var17[var20] ? var8.getTextEnable() : var8.getTextSecondary()).lI11lIl11Il11111llll().I1lllIIlIlll(var7)
         );
         String var28 = var19.clip(var33[var20][1], var9 - 14.0F - 12.0F - var19.width(var38) - 8.0F);
         Color var29 = var17[var20]
            ? var8.getTextSecondary().lI11lIl11Il11111llll()
            : var8.getTextTertiary().lI11lIl11Il11111llll().IllI1l1l1(var8.getPrimaryColor().lI11lIl11Il11111llll(), var23);
         var1.drawText(var19, var28, var11 + var9 - 7.0F - var19.width(var28), var12 + (11.0F - var19.height()) / 2.0F - 1.0F, var29.I1lllIIlIlll(var7));
         this.hit(BugReportTab.Zone.MAIN, var21, "check:" + var20, true, var18[var20]);
         if (var22) {
            HoverInfo.request(var38, t(var33[var20][0] + ".hint"));
         }

         var12 += 11.0F;
      }

      MojangApi var34 = new MojangApi(var11 + 3.0F, var12 - 1.0F, var9 - 6.0F, 11.0F);
      boolean var35 = var34.contains(var2, var3);
      float var36 = this.hot("check:log", var35);
      if (var36 > 0.01F) {
         var1.drawRoundedRect(
            var34.WeatherRenderer(),
            var34.WeatherPresets(),
            var34.width(),
            var34.height(),
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(3.0F),
            var8.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * var36 * 0.7F)
         );
      }

      MenuGlyph.FILE_LOG
         .draw(
            var1,
            var11 + 7.0F,
            var12 + 2.5F - 1.0F,
            var8.getTextTertiary()
               .lI11lIl11Il11111llll()
               .IllI1l1l1(var8.getPrimaryColor().lI11lIl11Il11111llll(), this.includeLog ? 1.0F : var36)
               .I1lllIIlIlll(var7)
         );
      String var37 = t("gui.support.check.log");
      var1.drawText(
         var19,
         var37,
         var11 + 7.0F + 9.0F,
         var12 + (11.0F - var19.height()) / 2.0F - 1.0F,
         (this.includeLog ? var8.getTextEnable() : var8.getTextSecondary()).lI11lIl11Il11111llll().I1lllIIlIlll(var7)
      );
      this.drawSwitch(var1, "log", var11 + var9 - 7.0F - 12.0F, var12 + 2.0F - 1.0F, 12.0F, 7.0F, this.includeLog, var7, var8);
      this.hit(BugReportTab.Zone.MAIN, var34, "check:log", true, () -> this.includeLog = !this.includeLog);
      if (var35) {
         HoverInfo.request(var37, t("gui.support.describe.logHint"));
      }
   }

   private void renderStrip(
      org.zenith.utility.render.display.base.Animation var1,
      int var2,
      int var3,
      float var4,
      float var5,
      float var6,
      ZenithStyle var7,
      List<II1Il11l111II11IIl.l1I1IlllIlI> var8,
      String var9
   ) {
      float var10 = var4;
      long var11 = System.currentTimeMillis();

      for (int var13 = 0; var13 < var8.size(); var13++) {
         II1Il11l111II11IIl.l1I1IlllIlI var14 = (II1Il11l111II11IIl.l1I1IlllIlI)var8.get(var13);
         MojangApi var15 = new MojangApi(var10, var5, 36.0F, 22.0F);
         boolean var16 = var15.contains(var2, var3);
         float var17 = this.hot(var9 + ":thumb:" + System.identityHashCode(var14), var16);
         long var18 = this.addedAt.computeIfAbsent(var14, var2x -> var11);
         float var20 = easeOut((float)(var11 - var18) / 240.0F);
         float var21 = 0.7F + 0.3F * var20;
         var1.pushMatrix();
         var1.getMatrices().translate(var15.WeatherRenderer() + 18.0F, var15.WeatherPresets() + 11.0F);
         var1.getMatrices().scale(var21, var21);
         MojangApi var22 = new MojangApi(-18.0F, -11.0F, 36.0F, 22.0F);
         this.drawPendingThumb(var1, var7, var14, var22, var6 * var20);
         var1.drawRoundedBorder(
            var22.WeatherRenderer(),
            var22.WeatherPresets(),
            36.0F,
            22.0F,
            0.25F,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(3.0F),
            var7.getPrimaryColor().lI11lIl11Il11111llll().CosmeticsCatalog(0.15F + 0.45F * var17).I1lllIIlIlll(var6 * var20)
         );
         var1.popMatrix();
         MojangApi var23 = new MojangApi(var15.WeatherRenderer() + 36.0F - 8.5F, var15.WeatherPresets() + 1.5F, 7.0F, 7.0F);
         if (var14.Setting()) {
            this.hit(BugReportTab.Zone.FOOTER, var15, var9 + ":open:" + var13, false, () -> this.openPreview(var14, null, var14.name()));
         }

         if (var17 > 0.01F) {
            float var24 = this.hot(var9 + ":x:" + System.identityHashCode(var14), var23.contains(var2, var3));
            var1.drawRoundedRect(
               var23.WeatherRenderer(),
               var23.WeatherPresets(),
               var23.width(),
               var23.height(),
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(3.5F),
               Color.Sb
                  .CosmeticsCatalog(0.55F + 0.25F * var24)
                  .IllI1l1l1(DANGER.CosmeticsCatalog(0.8F), var24)
                  .I1lllIIlIlll(var6 * var17)
            );
            SvgIcon.CLOSE
               .draw(
                  var1, var23.WeatherRenderer() + 1.25F, var23.WeatherPresets() + 1.25F, 4.5F, Color.Sa.I1lllIIlIlll(var6 * var17)
               );
         }

         int var27 = var13;
         this.hit(BugReportTab.Zone.FOOTER, var23, var9 + ":remove:" + var13, true, () -> this.removePending(var8, var27));
         var10 += 40.0F;
      }

      for (int var25 = 0; var25 < this.importing; var25++) {
         float var26 = 0.5F + 0.5F * (float)Math.sin(var11 / 160.0 - var25);
         var1.drawRoundedRect(
            var10,
            var5,
            36.0F,
            22.0F,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(3.0F),
            var7.getPrimaryColor().lI11lIl11Il11111llll().CosmeticsCatalog(0.08F + 0.14F * var26).I1lllIIlIlll(var6)
         );
         var10 += 40.0F;
      }
   }

   @Override
   protected MenuGlyph headerIcon() {
      return MenuGlyph.CHAT;
   }

   @Override
   public boolean keyPressed(int var1, int var2, int var3) {
      boolean var4 = (var3 & 2) != 0;
      if (this.previewOpen() && var1 == 256) {
         this.closePreview();
         return true;
      }

      if (this.dropOpen) {
         switch (var1) {
            case 256:
               this.closeDrop();
               return true;
            case 257:
            case 335:
               if (!this.choices.isEmpty()) {
                  this.choose(this.choices.get(MathHelper.clamp(this.highlight, 0, this.choices.size() - 1)));
               }

               return true;
            case 264:
               this.moveHighlight(1);
               return true;
            case 265:
               this.moveHighlight(-1);
               return true;
            default:
               if (!this.moduleSearch.isFocused()) {
                  this.focus(this.moduleSearch);
               }

               boolean var7 = this.moduleSearch.keyPressed(var1, var3);
               this.edited(this.moduleSearch);
               return var7;
         }
      } else {
         if (var4 && var1 == 86 && I1I1lI111lII1.l11IlII1111I1IlIll11llll11lI1().ll11lIllIlI1IlI1I111111IlIlIll() && this.pasteImage()) {
            return true;
         }

         FormField var5 = this.focused();
         if (var5 != null) {
            if (var1 != 257 && var1 != 335) {
               boolean var6 = var5.keyPressed(var1, var3);
               this.edited(var5);
               return var6;
            }

            if (var5 == this.description) {
               if (var4) {
                  this.send();
               }
            } else if (var5 == this.reply) {
               this.sendReply();
            }

            return true;
         } else {
            return super.keyPressed(var1, var2, var3);
         }
      }
   }

   private void refreshChoices() {
      String var1 = this.moduleSearch.get().toLowerCase(Locale.ROOT);
      if (!var1.equals(this.choicesQuery) || this.category != this.choicesCategory) {
         this.choicesQuery = var1;
         this.choicesCategory = this.category;
         ArrayList var2 = new ArrayList();
         if (this.category == 0 || this.category == CHIP_OTHER) {
            for (Object[] var6 : SPECIAL) {
               String var7 = t((String)var6[1]);
               String var8 = (String)var6[0];
               if (var1.isEmpty() || var7.toLowerCase(Locale.ROOT).contains(var1) || var8.toLowerCase(Locale.ROOT).contains(var1)) {
                  var2.add(new BugReportTab.Choice(var8, var7, (MenuGlyph)var6[2], false));
               }
            }
         }

         ArrayList var9 = new ArrayList();
         if (this.category != CHIP_OTHER) {
            ModuleCategory var10 = CATEGORY_OF_CHIP[this.category];

            for (Module var13 : org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1IIl11lI().l111lll1lIlIIIIll1Il1IlIl1()) {
               if (!var13.isHidden()
                  && var13.getCategory() != null
                  && !var13.isBotModule()
                  && (var10 == null || var13.getCategory() == var10)
                  && (var1.isEmpty() || var13.getName().toLowerCase(Locale.ROOT).contains(var1))) {
                  var9.add(new BugReportTab.Choice(var13.getName(), var13.getName(), MenuGlyph.forCategory(var13.getCategory()), var13.isEnabled()));
               }
            }

            var9.sort(Comparator.<BugReportTab.Choice, Boolean>comparing(var0 -> !var0.enabled()).thenComparing(var0 -> var0.label().toLowerCase(Locale.ROOT)));
         }

         ArrayList var11 = new ArrayList();
         if (var1.isEmpty()) {
            var11.addAll(var2);
            var11.addAll(var9);
         } else {
            var11.addAll(var9);
            var11.addAll(var2);
         }

         this.choices = List.copyOf(var11);
         this.highlight = Math.min(this.highlight, Math.max(0, this.choices.size() - 1));
         this.dropScrollTarget = 0.0F;
      }
   }

   public static final class Choice {
      private final String value;
      private final String label;
      private final MenuGlyph glyph;
      private final boolean enabled;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final String toString() {
         return "Choice[" + "value=" + this.value + ", " + "label=" + this.label + ", " + "glyph=" + this.glyph + ", " + "enabled=" + this.enabled + "]";
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.value, this.label, this.glyph, this.enabled);
      }

      private Choice(String var1, String var2, MenuGlyph var3, boolean var4) {
         this.value = var1;
         this.label = var2;
         this.glyph = var3;
         this.enabled = var4;
      }
   }

   public static final class Hit {
      private final BugReportTab.Zone zone;
      private final MojangApi rect;
      private final String key;
      private final boolean sound;
      private final Runnable action;
      private static final int __avt = 23070;

      private Hit(BugReportTab.Zone var1, MojangApi var2, String var3, boolean var4, Runnable var5) {
         this.zone = var1;
         this.rect = var2;
         this.key = var3;
         this.sound = var4;
         this.action = var5;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.zone, this.rect, this.key, this.sound, this.action);
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final String toString() {
         return "Hit[" + "zone=" + this.zone + ", " + "rect=" + this.rect + ", " + "key=" + this.key + ", " + "sound=" + this.sound + ", " + "action=" + this.action + "]";
      }
   }

   enum Zone {
      MAIN,
      ASIDE,
      FOOTER,
      HEADER,
      FLOAT;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
