package org.zenith.client.screens.nlgui.panel;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import org.zenith.Color;
import org.zenith.ModuleCategory;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.Animation;
import org.zenith.Ill111IlI11l;
import org.zenith.Module;
import org.zenith.CloudAvatarApi;
import org.zenith.lI1llIl1lllIl111Il11l;
import org.zenith.ll1111Il1l1l1lII111;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.screens.nlgui.HoverInfo;
import org.zenith.client.screens.nlgui.MenuGlyph;
import org.zenith.client.screens.nlgui.NLMenuScreen;
import org.zenith.client.screens.nlgui.panel.api.Panel;
import org.zenith.client.screens.nlgui.style.GuiStyle;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.MojangApi;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@Allow2Generation(level = GenerationLevel.FAST)
public class CategoryPanel extends Panel {
   private static final float ROW_HEIGHT = 15.0F;
   private static final float TEXT_INSET = 8.0F;
   private static final float MARKER_WIDTH = 2.0F;
   private static final float CARD_HEIGHT = 26.0F;
   private static final float CARD_INSET = 6.0F;
   private static final float CARD_PADDING = 5.0F;
   private static final float BOTTOM_BLOCK_HEIGHT = 38.0F;
   private static final float AVATAR_SIZE = 16.0F;
   private static final float STATUS_DOT = 4.0F;
   private static final float CHIP_HEIGHT = 6.5F;
   private static final Color DOT_RING = new Color("#121214");
   private static final float ICON_COLUMN = 10.0F;
   private static final float MAX_ROW_DELAY = 0.4F;
   private static final String BRAND = HoverInfo.spaced("ZENITH");
   private static final int[] ENABLED_BY_CATEGORY = new int[ModuleCategory.values().length];
   private final List<CategoryPanel.Row> rows = new ArrayList<>();
   private long daysLeftFor = Long.MIN_VALUE;
   private long daysLeftUntil;
   private long daysLeftValue;
   private String statusText = "";
   private String statusLanguage;
   private final Animation profileHover = new Animation(140L, 0.0F, Ill111IlI11l.ll1I1II1Il);
   private final Animation profileSelect = new Animation(160L, 0.0F, Ill111IlI11l.ll1I1II1Il);
   private MojangApi profileBounds;
   private static final int __avt = __aetherealVaultGate();

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Override
   public void render(org.zenith.utility.render.display.base.Animation var1, int var2, int var3, float var4, float var5, float var6) {
      if (__avt == 23070) {
         this.render(var1, var2, var3, var4, var5, var6, 1.0F);
      } else {
         throw new IllegalStateException();
      }
   }

   public CategoryPanel() {
      for (ModuleCategory var4 : ModuleCategory.values()) {
         if (var4 != ModuleCategory.THEMES) {
            this.rows.add(new CategoryPanel.Row(var4.getName(), MenuGlyph.forCategory(var4), new CategoryPanel.CategoryTarget(var4)));
         }
      }

      for (NLMenuScreen.ElementsType var8 : NLMenuScreen.ElementsType.values()) {
         if (var8 != NLMenuScreen.ElementsType.CATEGORY) {
            this.rows.add(new CategoryPanel.Row(var8.getName(), MenuGlyph.forSection(var8), new CategoryPanel.SectionTarget(var8)));
         }
      }
   }

   private static float rowEntrance(float var0, int var1) {
      if (var0 >= 1.0F) {
         return 1.0F;
      }

      float var2 = Math.min(var1 * 0.045F, 0.4F);
      return MathHelper.clamp((var0 - var2) / 0.6F, 0.0F, 1.0F);
   }

   private long daysLeft(II1Il11l111II11IIl.II1Il11l111II11IIl_1 var1) {
      long var2 = System.currentTimeMillis();
      long var4 = var1.I1II1Il1I1ll11Il1I1llI11();
      String var6 = II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate("gui.sub.till");
      if (var2 >= this.daysLeftUntil || var4 != this.daysLeftFor || !var6.equals(this.statusLanguage)) {
         ZoneId var7 = ZoneId.systemDefault();
         LocalDate var8 = LocalDate.now(var7);
         this.daysLeftValue = var1.ConfigManager();
         this.daysLeftFor = var4;
         this.daysLeftUntil = var8.plusDays(1L).atStartOfDay(var7).toInstant().toEpochMilli();
         this.statusLanguage = var6;
         this.statusText = statusText(var1, this.daysLeftValue);
      }

      return this.daysLeftValue;
   }

   public void render(org.zenith.utility.render.display.base.Animation var1, int var2, int var3, float var4, float var5, float var6, float var7) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      ZenithStyle var8 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
      if (var8 != null) {
         if (!(var4 <= 0.01F)) {
            float var20 = 100.0F;
            float var21 = NLMenuScreen.heightPanel;
            Font var11 = Fonts.NEW_MEDIUM.getFont(4.6F);
            var1.drawText(var11, BRAND, var5 + 8.0F, var6 + (23.0F - var11.height()) / 2.0F, var8.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var4));
            float var12 = var6 + 23.0F + GuiStyle.PADDING.intValue();
            int var13 = 0;

            for (int var14 = 0; var14 < this.rows.size(); var14++) {
               if (this.rows.get(var14).target instanceof CategoryPanel.CategoryTarget) {
                  var13 = var14;
               }
            }

            float var22 = GuiStyle.PADDING.intValue() * 2.0F + 1.0F;
            float var15 = var21 - 23.0F - GuiStyle.PADDING.intValue() - var22 - 38.0F;
            float var16 = Math.min(15.0F, var15 / this.rows.size());
            countEnabled();

            for (int var17 = 0; var17 < this.rows.size(); var17++) {
               CategoryPanel.Row var18 = this.rows.get(var17);
               float var19 = rowEntrance(var7, var17);
               if (var19 > 0.001F) {
                  var18.render(var1, var2, var3, var5 - (1.0F - var19) * 7.0F, var12, var20, var16, var4 * var19);
               } else {
                  var18.bounds = null;
               }

               var12 += var16;
               if (var17 == var13) {
                  var1.drawRect(
                     var5 + 8.0F, var12 + GuiStyle.PADDING.intValue(), var20 - 16.0F, 1.0F, var8.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(var4)
                  );
                  var12 += var22;
               }
            }

            float var23 = rowEntrance(var7, this.rows.size());
            if (var23 > 0.001F) {
               this.renderProfileCard(var1, var2, var3, var5, var6 + var21, var20, var4 * var23);
            } else {
               this.profileBounds = null;
            }
         } else {
            this.profileBounds = null;

            for (CategoryPanel.Row var10 : this.rows) {
               var10.bounds = null;
            }
         }
      }
   }

   private static void countEnabled() {
      Arrays.fill(ENABLED_BY_CATEGORY, 0);

      for (Module var1 : II1Il11l111II11IIl.l1I1IlllIlI().l1IIl11lI().l111lll1lIlIIIIll1Il1IlIl1()) {
         if (!var1.isHidden() && var1.isEnabled() && var1.getCategory() != null) {
            ENABLED_BY_CATEGORY[var1.getCategory().ordinal()]++;
         }
      }
   }

   private static String statusText(II1Il11l111II11IIl.II1Il11l111II11IIl_1 var0, long var1) {
      lI1llIl1lllIl111Il11l var3 = II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll();
      if (var1 == Long.MAX_VALUE) {
         return var3.translate("gui.sub.lifetime");
      } else if (var1 == -1L) {
         return var3.translate("gui.sub.active");
      } else if (var1 == 0L) {
         return var3.translate("gui.sub.expired");
      } else {
         return var1 <= 365L
            ? var1 + " " + var3.translate("gui.sub.daysShort")
            : var3.translate("gui.sub.till").replace("{date}", var0.Il1II11Ill1Il11l1llIl11lIIIIl());
      }
   }

   private void drawAvatar(
      org.zenith.utility.render.display.base.Animation var1,
      String var2,
      String var3,
      float var4,
      float var5,
      float var6,
      float var7,
      ZenithStyle var8
   ) {
      Identifier var9 = CloudAvatarApi.get(var2);
      if (var9 != null) {
         var1.drawRoundedTexture(
            var9,
            var4,
            var5,
            var6,
            var6,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var6 / 2.0F),
            Color.Sa.I1lllIIlIlll(var7)
         );
      } else {
         var1.drawRoundedRectBatched(
            var4,
            var5,
            var6,
            var6,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var6 / 2.0F),
            var8.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * 0.3F)
         );
         var1.flushRoundedRects();
         Font var10 = Fonts.NEW_MEDIUM.getFont(var6 * 0.42F);
         String var11 = var3.substring(0, 1).toUpperCase(Locale.ROOT);
         var1.drawText(
            var10,
            var11,
            var4 + (var6 - var10.width(var11)) / 2.0F,
            var5 + (var6 - var10.height()) / 2.0F,
            var8.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var7)
         );
      }
   }

   @Override
   public boolean onMouseClicked(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      if (this.profileBounds != null && this.profileBounds.contains(var1, var3)) {
         NLMenuScreen var8 = II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI();
         if (var8.getQuickMenuPanel() != null) {
            var8.getQuickMenuPanel().toggleExpanded();
         }

         II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
         return true;
      } else {
         for (CategoryPanel.Row var7 : this.rows) {
            if (var7.onMouseClicked(var1, var3)) {
               return true;
            }
         }

         return false;
      }
   }

   private void renderProfileCard(
      org.zenith.utility.render.display.base.Animation var1, int var2, int var3, float var4, float var5, float var6, float var7
   ) {
      ZenithStyle var8 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
      if (var8 != null) {
         float var9 = var4 + 6.0F;
         float var10 = var6 - 12.0F;
         float var11 = var5 - 6.0F - 26.0F;
         org.zenith.utility.render.display.base.II1Il11l111II11IIl var12 = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(
            GuiStyle.HUD_ROUND.intValue()
         );
         this.profileBounds = new MojangApi(var9, var11, var10, 26.0F);
         boolean var13 = this.profileBounds.contains(var2, var3);
         boolean var14 = II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI().getQuickMenuPanel() != null
            && II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI().getQuickMenuPanel().isExpanded();
         float var15 = this.profileHover.II1Il11l111II11IIl(var13 ? 1.0F : 0.0F);
         float var16 = this.profileSelect.II1Il11l111II11IIl(var14 ? 1.0F : 0.0F);
         var1.drawRoundedRect(
            var9, var11, var10, 26.0F, var12, var8.getFieldSurfaceBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * (2.5F + var15 * 2.0F + var16 * 1.5F))
         );
         Color var17 = var8.getFieldBorder()
            .lI11lIl11Il11111llll()
            .I1lllIIlIlll(1.6F + var15 * 1.4F)
            .IllI1l1l1(var8.getPrimaryColor().lI11lIl11Il11111llll().IlI11I1llI1IIlIIIIlII1l1(110), var16);
         var1.drawRoundedBorder(var9, var11, var10, 26.0F, 0.15F, var12, var17.I1lllIIlIlll(var7));
         II1Il11l111II11IIl.II1Il11l111II11IIl_1 var18 = II1Il11l111II11IIl.l1I1IlllIlI().lI11II1lI11llI1I1lIIl();
         String var19 = var18.getUsername() != null && !var18.getUsername().isBlank() ? var18.getUsername() : "guest";
         II1Il11l111II11IIl.II1Il11l111II11IIl_1.II1Il11l111II11IIl_2 var20 = var18.Il1lI1l1I1II1I1IIIllI();
         String var21 = var20 == null ? "user" : var20.getName().toLowerCase(Locale.ROOT);
         long var22 = this.daysLeft(var18);
         boolean var24 = var22 == Long.MAX_VALUE;
         boolean var25 = var22 == -1L;
         boolean var26 = var22 == 0L;
         boolean var27 = !var26 && !var24 && !var25 && var22 <= 365L;
         float var28 = var9 + 5.0F;
         float var29 = var11 + 5.0F;
         this.drawAvatar(var1, var18.I1Il11IlI(), var19, var28, var29, 16.0F, var7, var8);
         float var30 = var28 + 16.0F - 4.0F + 0.5F;
         float var31 = var29 + 16.0F - 4.0F + 0.5F;
         var1.drawRoundedRect(
            var30 - 1.0F, var31 - 1.0F, 6.0F, 6.0F, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(3.0F), DOT_RING.I1lllIIlIlll(var7)
         );
         var1.drawRoundedRect(
            var30,
            var31,
            4.0F,
            4.0F,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(2.0F),
            (var26 ? var8.getHeartIcon() : var8.getFriendColor()).lI11lIl11Il11111llll().IlI11I1llI1IIlIIIIlII1l1(255).I1lllIIlIlll(var7)
         );
         Font var32 = Fonts.NEW_MEDIUM.getFont(5.5F);
         Font var33 = Fonts.NEW_REGULAR.getFont(4.2F);
         Font var34 = Fonts.NEW_MEDIUM.getFont(3.4F);
         float var35 = var28 + 16.0F + 5.0F;
         float var36 = var9 + var10 - 5.0F;
         float var37 = var32.height() + 2.0F + 6.5F;
         float var38 = var29 + (16.0F - var37) / 2.0F;
         float var39 = var38 + var32.height() + 2.0F;
         var1.drawText(var32, var32.clip(var19, var36 - var35), var35, var38, var8.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var7));
         String var40 = var21.toUpperCase(Locale.ROOT);
         float var41 = Math.min(var34.width(var40) + 5.0F, var36 - var35);
         boolean var42 = var20 == null || var20 == II1Il11l111II11IIl.II1Il11l111II11IIl_1.II1Il11l111II11IIl_2.IIIl1llll1lIIlI1lIlII1l1lI1III;
         Color var43 = var42 ? var8.getTextSecondary().lI11lIl11Il11111llll() : var8.getPrimaryColor().lI11lIl11Il11111llll();
         var1.drawRoundedRect(
            var35,
            var39,
            var41,
            6.5F,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(3.25F),
            var43.IlI11I1llI1IIlIIIIlII1l1(var42 ? 20 : 38).I1lllIIlIlll(var7)
         );
         var1.drawText(
            var34,
            var34.clip(var40, var41 - 4.0F),
            var35 + (var41 - var34.width(var34.clip(var40, var41 - 4.0F))) / 2.0F,
            var39 + (6.5F - var34.height()) / 2.0F,
            var43.I1lllIIlIlll(var7)
         );
         String var44 = this.statusText;
         Color var45 = var26
            ? var8.getHeartIcon().lI11lIl11Il11111llll()
            : (var27 ? var8.getPrimaryColor().lI11lIl11Il11111llll() : var8.getTextTertiary().lI11lIl11Il11111llll());
         float var46 = var35 + var41 + 3.0F;
         var1.drawText(var33, var33.clip(var44, var36 - var46), var46, var39 + (6.5F - var33.height()) / 2.0F, var45.I1lllIIlIlll(var7));
         if (var27) {
            float var47 = var11 + 26.0F - 3.0F;
            float var48 = var36 - var35;
            var1.drawRoundedRectBatched(
               var35,
               var47,
               var48,
               1.0F,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(0.5F),
               var8.getFieldSurfaceBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * 3.0F)
            );
            var1.drawRoundedRectBatched(
               var35,
               var47,
               var48 * ((float)var22 / 365.0F),
               1.0F,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(0.5F),
               var8.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var7)
            );
            var1.flushRoundedRects();
         }

         if (var13) {
            HoverInfo.request(
               var19,
               II1Il11l111II11IIl.l1I1IlllIlI()
                  .lIIl11l111lIIl1ll()
                  .translate("gui.profileCard.desc")
                  .replace("{uid}", var18.I1Il11IlI())
                  .replace("{role}", var21)
            );
         }
      }
   }

   public static final class CategoryTarget implements CategoryPanel.Target {
      private final ModuleCategory category;
      private static final int __avt = 23070;

      @Override
      public void activate() {
         if (__avt == 23070) {
            NLMenuScreen var1 = II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI();
            var1.resetSearch();
            var1.getGuiModulePanel().setCategory(this.category);
            var1.setType(NLMenuScreen.ElementsType.CATEGORY);
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private CategoryTarget(ModuleCategory var1) {
         this.category = var1;
      }

      @Override
      public boolean isSelected() {
         if (__avt != 23070) {
            throw new IllegalStateException();
         }

         NLMenuScreen var1 = II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI();
         return var1.getType() == NLMenuScreen.ElementsType.CATEGORY && var1.getGuiModulePanel().getCurrentCategory() == this.category;
      }

      @Override
      public String counter() {
         return String.valueOf(CategoryPanel.ENABLED_BY_CATEGORY[this.category.ordinal()]);
      }
   }

   public static final class Row {
      private final String label;
      private final MenuGlyph icon;
      private final CategoryPanel.Target target;
      private final Animation selection = new Animation(140L, 0.0F, Ill111IlI11l.ll1I1II1Il);
      private final Animation hover = new Animation(120L, 0.0F, Ill111IlI11l.ll1I1II1Il);
      private MojangApi bounds;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private Row(String var1, MenuGlyph var2, CategoryPanel.Target var3) {
         this.label = var1;
         this.icon = var2;
         this.target = var3;
      }

      private void render(
         org.zenith.utility.render.display.base.Animation var1, int var2, int var3, float var4, float var5, float var6, float var7, float var8
      ) {
         if (__avt == 23070) {
            ZenithStyle var9 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
            if (var9 != null) {
               this.bounds = new MojangApi(var4, var5, var6, var7);
               boolean var10 = this.target.isSelected();
               boolean var11 = this.bounds.contains(var2, var3);
               float var12 = this.selection.II1Il11l111II11IIl(var10 ? 1.0F : 0.0F);
               float var13 = this.hover.II1Il11l111II11IIl(var11 ? 1.0F : 0.0F);
               if (var12 > 0.01F) {
                  var1.drawRect(var4, var5 + 2.0F, 2.0F, var7 - 4.0F, var9.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var8 * var12));
               }

               Font var14 = Fonts.NEW_MEDIUM.getFont(5.5F);
               Color var15 = var9.getTextSecondary()
                  .lI11lIl11Il11111llll()
                  .IllI1l1l1(var9.getTextEnable().lI11lIl11Il11111llll(), Math.max(var12, var13))
                  .I1lllIIlIlll(var8);
               this.icon.draw(var1, var4 + 8.0F, var5 + (var7 - 6.0F) / 2.0F, var15);
               var1.drawText(var14, this.label, var4 + 8.0F + 10.0F, var5 + (var7 - var14.height()) / 2.0F, var15);
               String var16 = this.target.counter();
               if (var16 != null) {
                  Font var17 = Fonts.NEW_REGULAR.getFont(5.0F);
                  var1.drawText(
                     var17,
                     var16,
                     var4 + var6 - 8.0F - var17.width(var16),
                     var5 + (var7 - var17.height()) / 2.0F,
                     var9.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var8)
                  );
               }
            }
         } else {
            throw new IllegalStateException();
         }
      }

      private boolean onMouseClicked(double var1, double var3) {
         if (__avt == 23070) {
            if (this.bounds != null && this.bounds.contains(var1, var3)) {
               this.target.activate();
               if (this.target instanceof CategoryPanel.CategoryTarget var5) {
                  ModuleCategory var7 = var5.category();
                  II1Il11l111II11IIl.l1I1IlllIlI().Animation().l1IIIIl1lII1IlIIIll1(var7.ordinal(), ModuleCategory.values().length);
               } else {
                  II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
               }

               return true;
            } else {
               return false;
            }
         } else {
            throw new IllegalStateException();
         }
      }
   }

   public static final class SectionTarget implements CategoryPanel.Target {
      private final NLMenuScreen.ElementsType type;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public boolean isSelected() {
         if (__avt == 23070) {
            return II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI().getType() == this.type;
         } else {
            throw new IllegalStateException();
         }
      }

      @Override
      public void activate() {
         if (__avt == 23070) {
            NLMenuScreen var1 = II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI();
            var1.resetSearch();
            var1.setType(this.type);
         } else {
            throw new IllegalStateException();
         }
      }

      private SectionTarget(NLMenuScreen.ElementsType var1) {
         this.type = var1;
      }
   }

   interface Target {
      void activate();

      default String counter() {
         return null;
      }

      boolean isSelected();
   }
}
