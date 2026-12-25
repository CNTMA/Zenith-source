package org.zenith.client.screens.emote;

import dev.kosmx.playerAnim.api.IPlayer;
import dev.kosmx.playerAnim.api.layered.AnimationContainer;
import java.lang.runtime.ObjectMethods;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.input.MouseInput;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.util.math.Vector2f;
import net.minecraft.text.Text;
import org.zenith.Color;
import org.zenith.I1I1lI1Illl1I1Il;
import org.zenith.RenderState;
import org.zenith.IlI111l1l1IlllIIl111I1Il1IIl;
import org.zenith.Animation;
import org.zenith.Ill111IlI11l;
import org.zenith.TextBox;
import org.zenith.Illl11Illl1ll;
import org.zenith.l11llIIll11l11I1IIllIll1;
import org.zenith.lIII1111lIIII1lll1ll11Il1;
import org.zenith.lIIl1llIlI1I11Il1I1Illll;
import org.zenith.ll1111Il1l1l1lII111;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.modules.impl.misc.Emotes;
import org.zenith.client.screens.builder.PlayerPreview3D;
import org.zenith.client.screens.nlgui.style.GuiStyle;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.II1Il11l111II11IIl;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@Allow2Generation(level = GenerationLevel.FAST)
public final class EmoteFavoriteScreen extends Screen {
   private static final int PREVIEW_ANIMATION_PRIORITY = 2000;
   private static final int COLUMNS = 3;
   private static final float GAP = 5.0F;
   private static final float PREVIEW_GAP = 12.0F;
   private static final float CARD_HEIGHT = 72.0F;
   private static final float SCROLL_SPEED = 38.0F;
   private static final float SCROLL_SMOOTH = 0.25F;
   private final Emotes owner;
   private final int favoriteSlot;
   private final List<I1I1lI1Illl1I1Il> allEmotes;
   private final TextBox searchBox;
   private final Animation openAnimation = new Animation(280L, 0.0F, Ill111IlI11l.l1IlI1lll);
   private final Animation contentAnimation = new Animation(220L, 0.0F, Ill111IlI11l.Il1II11111lIl1l1lllllllI11I);
   private final Animation searchAnimation = new Animation(140L, 0.0F, Ill111IlI11l.ll1I1II1Il);
   private final Animation closeAnimation = new Animation(140L, 0.0F, Ill111IlI11l.ll1I1II1Il);
   private final Animation scrollBarAnimation = new Animation(140L, 0.0F, Ill111IlI11l.ll1I1II1Il);
   private final Map<String, Animation> cardAnimations = new HashMap<>();
   private final PlayerPreview3D playerPreview = new PlayerPreview3D(0.0F, 0.0F, 0.0F, 0.0F);
   private final AnimationContainer<lIIl1llIlI1I11Il1I1Illll> previewAnimation = new AnimationContainer(null);
   private List<I1I1lI1Illl1I1Il> filteredEmotes;
   private ClientPlayerEntity previewAnimationEntity;
   private lIIl1llIlI1I11Il1I1Illll previewEmotePlayer;
   private String previewEmoteId;
   private String previousSearch = "";
   private float scroll;
   private float scrollTarget;
   private float interactiveScale = 1.0F;
   private boolean closing;
   private boolean draggingScrollBar;
   private float scrollBarDragOffset;
   private static final int __avt = 23070;

   private void updateFilter() {
      String var1 = this.searchBox.getText().trim().toLowerCase(Locale.ROOT);
      if (!var1.equals(this.previousSearch)) {
         this.previousSearch = var1;
         this.filteredEmotes = var1.isEmpty()
            ? this.allEmotes
            : this.allEmotes
               .stream()
               .filter(
                  var1x -> var1x.l1111IlIlIII1ll1I().toLowerCase(Locale.ROOT).contains(var1)
                     || var1x.RotationManager().toLowerCase(Locale.ROOT).contains(var1)
                     || var1x.author().toLowerCase(Locale.ROOT).contains(var1)
               )
               .toList();
         this.scroll = 0.0F;
         this.scrollTarget = 0.0F;
         this.draggingScrollBar = false;
         this.restartContentAnimation();
      }
   }

   private void restartContentAnimation() {
      this.contentAnimation.l1I1IlllIlI(0.0F);
      this.contentAnimation.II1Il11l111II11IIl(1.0F);
   }

   public boolean mouseClicked(Click click, boolean doubled) {
      return this.mouseClicked(click.x(), click.y(), click.button());
   }

   private void updateDraggedScrollBar(double var1, EmoteFavoriteScreen.Layout var3, EmoteFavoriteScreen.ScrollBarMetrics var4) {
      float var5 = Math.clamp((float)var1 - this.scrollBarDragOffset, var3.gridY, var3.gridY + var4.travel);
      float var6 = var4.travel <= 0.0F ? 0.0F : (var5 - var3.gridY) / var4.travel;
      this.scroll = var4.minimum * var6;
      this.scrollTarget = this.scroll;
   }

   public void tick() {
      if (__avt == 23070) {
         if (this.previewEmotePlayer != null) {
            this.previewEmotePlayer.tick();
         }

         super.tick();
      } else {
         throw new IllegalStateException();
      }
   }

   private void updatePreviewEmote(I1I1lI1Illl1I1Il var1) {
      String var2 = var1 == null ? null : var1.RotationManager();
      if (!Objects.equals(this.previewEmoteId, var2) || this.previewEmotePlayer != null && !this.previewEmotePlayer.isActive()) {
         if (this.previewEmotePlayer != null) {
            this.previewEmotePlayer.stop();
         }

         this.previewEmoteId = var2;
         this.previewEmotePlayer = var1 == null ? null : new lIIl1llIlI1I11Il1I1Illll(var1, 0);
         if (var1 == null) {
            this.detachPreviewAnimationLayer();
         }
      }
   }

   private void renderPlayerPreview(
      DrawContext var1,
      org.zenith.utility.render.display.base.Animation var2,
      EmoteFavoriteScreen.Layout var3,
      float var4,
      float var5,
      Color var6,
      float var7
   ) {
      var2.drawRoundedRect(var3.previewX, var3.gridY, var3.previewWidth, var3.gridHeight, II1Il11l111II11IIl.RenderScreenEvent(6.0F), var6);
      if (this.client != null && this.client.player != null) {
         this.playerPreview.setBounds(var3.previewX, var3.gridY, var3.previewWidth, var3.gridHeight);
         var2.enableScissor((int)var3.previewX, (int)var3.gridY, (int)(var3.previewX + var3.previewWidth), (int)(var3.gridY + var3.gridHeight));
         RenderState.IIlIlll11I1III1IIlIl111111ll(1.0F, 1.0F, 1.0F, var7);

         try {
            if (this.previewEmotePlayer == null) {
               this.detachPreviewAnimationLayer();
               this.playerPreview.render(var1, this.client.player, var4, var5);
            } else {
               this.attachPreviewAnimation(this.client.player);
               this.previewAnimation.setAnim(this.previewEmotePlayer);

               try {
                  this.playerPreview.render(var1, this.client.player, var4, var5);
               } finally {
                  this.previewAnimation.setAnim(null);
               }
            }
         } finally {
            RenderState.IIlIlll11I1III1IIlIl111111ll(1.0F, 1.0F, 1.0F, 1.0F);
            var2.disableScissor();
         }
      }
   }

   public boolean mouseReleased(Click click) {
      return this.mouseReleased(click.x(), click.y(), click.button());
   }

   private void method_25421() {
   }

   private void renderScrollBar(
      org.zenith.utility.render.display.base.Animation var1,
      EmoteFavoriteScreen.Layout var2,
      float var3,
      float var4,
      ZenithStyle var5,
      float var6
   ) {
      EmoteFavoriteScreen.ScrollBarMetrics var7 = this.scrollBarMetrics(var2);
      if (var7 != null) {
         boolean var8 = inside(var3, var4, var2.scrollBarX - 2.0F, var2.gridY, 7.0F, var2.gridHeight);
         float var9 = this.scrollBarAnimation.II1Il11l111II11IIl(!var8 && !this.draggingScrollBar ? 0.0F : 1.0F);
         float var10 = 3.0F + var9;
         float var11 = var2.scrollBarX - var9 / 2.0F;
         Color var12 = var5.getFieldSurfaceBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var6);
         Color var13 = var5.getTextTertiary()
            .lI11lIl11Il11111llll()
            .I1lllIIlIlll(var6)
            .IllI1l1l1(var5.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var6), var9 * 0.35F);
         var1.drawRoundedRect(var11, var2.gridY, var10, var2.gridHeight, II1Il11l111II11IIl.RenderScreenEvent(var10 / 2.0F), var12);
         var1.drawRoundedRect(var11, var7.thumbY, var10, var7.thumbHeight, II1Il11l111II11IIl.RenderScreenEvent(var10 / 2.0F), var13);
      }
   }

   private float transformX(double var1, EmoteFavoriteScreen.Layout var3) {
      return (float)((var1 - var3.centerX()) / this.interactiveScale + var3.centerX());
   }

   private float contentHeight() {
      if (this.filteredEmotes.isEmpty()) {
         return 0.0F;
      }

      int var1 = (this.filteredEmotes.size() + 3 - 1) / 3;
      return var1 * 72.0F + Math.max(0, var1 - 1) * 5.0F;
   }

   private float transformY(double var1, EmoteFavoriteScreen.Layout var3) {
      return (float)((var1 - var3.centerY()) / this.interactiveScale + var3.centerY());
   }

   private void renderCards(
      org.zenith.utility.render.display.base.Animation var1,
      EmoteFavoriteScreen.Layout var2,
      float var3,
      float var4,
      Color var5,
      Color var6,
      Color var7,
      Color var8,
      Color var9,
      Color var10,
      float var11
   ) {
      float var12 = this.contentHeight();
      this.clampScroll(var12, var2.gridHeight);
      this.scroll = this.scroll + (this.scrollTarget - this.scroll) * 0.25F;
      float var13 = Math.clamp(this.contentAnimation.II1Il11l111II11IIl(1.0F), 0.0F, 1.0F);
      String var14 = this.owner.l1I1lII1llI1Il1I11lII1lll(this.favoriteSlot);
      Font var15 = Fonts.NEW_MEDIUM.getFont(5.2F);
      Font var16 = Fonts.NEW_REGULAR.getFont(4.3F);
      var1.enableScissor((int)var2.gridX, (int)var2.gridY, (int)(var2.gridX + var2.gridWidth), (int)(var2.gridY + var2.gridHeight));
      int var17 = 0;
      I1I1lI1Illl1I1Il var18 = null;

      for (int var19 = 0; var19 < this.filteredEmotes.size(); var19++) {
         I1I1lI1Illl1I1Il var20 = this.filteredEmotes.get(var19);
         int var21 = var19 % 3;
         int var22 = var19 / 3;
         float var23 = var2.gridX + var21 * (var2.cardWidth + 5.0F);
         float var24 = var2.gridY + var22 * 77.0F + this.scroll;
         if (!(var24 + 72.0F < var2.gridY) && !(var24 > var2.gridY + var2.gridHeight)) {
            boolean var25 = inside(var3, var4, var2.gridX, var2.gridY, var2.gridWidth, var2.gridHeight)
               && inside(var3, var4, var23, var24, var2.cardWidth, 72.0F);
            if (var25) {
               var18 = var20;
            }

            boolean var26 = var20.RotationManager().equals(var14);
            float var27 = this.cardAnimations.get(var20.RotationManager()).II1Il11l111II11IIl(var25 ? 1.0F : 0.0F);
            float var28 = Math.clamp(var13 * 1.25F - var17 * 0.035F, 0.0F, 1.0F);
            float var29 = var24 + (1.0F - var28) * 8.0F;
            float var30 = var11 * var28;
            var17++;
            Color var31 = var5.I1lllIIlIlll(var28).IllI1l1l1(var6.I1lllIIlIlll(var28), var27);
            if (var26) {
               var31 = var31.IllI1l1l1(var7.I1lllIIlIlll(var28), 0.75F);
            }

            var1.drawRoundedRect(var23, var29, var2.cardWidth, 72.0F, II1Il11l111II11IIl.RenderScreenEvent(6.0F), var31);
            float var32 = 39.0F + var27 * 3.0F;
            float var33 = var23 + (var2.cardWidth - var32) / 2.0F;
            float var34 = var29 + 5.0F - var27;
            var1.drawTexture(var20.I111lIlIl1111I1IIIIII11I(), var33, var34, var32, var32, Color.Sa.I1lllIIlIlll(var30));
            String var35 = fit(var15, var20.l1111IlIlIII1ll1I(), var2.cardWidth - 8.0F);
            var1.drawText(var15, var35, var23 + (var2.cardWidth - var15.width(var35)) / 2.0F, var29 + 72.0F - 17.0F, var8.I1lllIIlIlll(var28));
            String var36 = var20.RotationManager().startsWith("spemotes/") ? "SPEmotes" : "Zenith";
            Color var37 = var26 ? var10.I1lllIIlIlll(var28) : var9.I1lllIIlIlll(var28);
            var1.drawText(var16, var36, var23 + (var2.cardWidth - var16.width(var36)) / 2.0F, var29 + 72.0F - 8.0F, var37);
         }
      }

      if (var18 != null) {
         this.updatePreviewEmote(var18);
      }

      if (this.filteredEmotes.isEmpty()) {
         Font var38 = Fonts.NEW_MEDIUM.getFont(5.5F);
         String var39 = t("gui.configs.empty.query");
         var1.drawText(var38, var39, var2.gridX + (var2.gridWidth - var38.width(var39)) / 2.0F, var2.gridY + (var2.gridHeight - var38.height()) / 2.0F, var9);
      }

      var1.disableScissor();
   }

   private static boolean inside(double var0, double var2, float var4, float var5, float var6, float var7) {
      return var0 >= var4 && var2 >= var5 && var0 <= var4 + var6 && var2 <= var5 + var7;
   }

   private void finishClose() {
      if (this.client != null && this.client.currentScreen == this) {
         this.client.setScreen(null);
      }
   }

   private void renderHeader(
      org.zenith.utility.render.display.base.Animation var1,
      EmoteFavoriteScreen.Layout var2,
      float var3,
      float var4,
      ZenithStyle var5,
      Color var6,
      Color var7,
      Color var8,
      Color var9,
      float var10
   ) {
      Font var11 = Fonts.NEW_MEDIUM.getFont(5.8F);
      String var12 = t("gui.emote.pick");
      var1.drawText(var11, var12, var2.contentX, var2.panelY + (37.0F - var11.height()) / 2.0F + 6.0F, var8);
      boolean var13 = inside(var3, var4, var2.closeX, var2.closeY, 18.0F, 18.0F);
      float var14 = this.closeAnimation.II1Il11l111II11IIl(var13 ? 1.0F : 0.0F);
      var1.drawRoundedRect(var2.closeX, var2.closeY, 18.0F, 18.0F, II1Il11l111II11IIl.RenderScreenEvent(5.0F), var6.IllI1l1l1(var7, var14));
      Font var15 = Fonts.NEW_SEMIBOLD.getFont(6.0F);
      var1.drawText(var15, "×", var2.closeX + (18.0F - var15.width("×")) / 2.0F, var2.closeY + (18.0F - var15.height()) / 2.0F - 0.5F, var8);
      float var16 = this.searchAnimation.II1Il11l111II11IIl(this.searchBox.isSelected() ? 1.0F : 0.0F);
      Color var17 = var5.getFieldSurfaceBackground()
         .lI11lIl11Il11111llll()
         .I1lllIIlIlll(var10)
         .IllI1l1l1(var5.getPanelLeftBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var10), var16 * 0.35F);
      var1.drawRoundedRect(var2.searchX, var2.searchY, var2.searchWidth, 20.0F, II1Il11l111II11IIl.RenderScreenEvent(GuiStyle.ROUND.intValue()), var17);
      this.searchBox.setWidth(var2.searchWidth - 23.0F);
      this.searchBox
         .II1Il11l111II11IIl(var1, var2.searchX + 7.0F, var2.searchY + (20.0F - this.searchBox.Illl111IlllIlllI1IIII1l11().height()) / 2.0F, var8, var9);
      Font var18 = Fonts.NEW_ICONS.getFont(4.5F);
      var1.drawText(var18, "S", var2.searchX + var2.searchWidth - var18.width("S") - 7.0F, var2.searchY + (20.0F - var18.height()) / 2.0F, var9);
   }

   public boolean charTyped(char var1, int var2) {
      return this.closing ? true : this.searchBox.charTyped(var1, var2) || super.charTyped(new CharInput(var1, var2));
   }

   public boolean keyPressed(KeyInput input) {
      return this.keyPressed(input.key(), input.scancode(), input.modifiers());
   }

   public void removed() {
      this.detachPreviewAnimation();
      super.removed();
   }

   public boolean mouseDragged(Click click, double offsetX, double offsetY) {
      return this.mouseDragged(click.x(), click.y(), click.button(), offsetX, offsetY);
   }

   private static String fit(Font var0, String var1, float var2) {
      if (var0.width(var1) <= var2) {
         return var1;
      }

      String var3 = "…";
      int var4 = var1.length();

      while (var4 > 0 && var0.width(var1.substring(0, var4) + var3) > var2) {
         var4--;
      }

      return var1.substring(0, var4) + var3;
   }

   private int cardAt(double var1, double var3, EmoteFavoriteScreen.Layout var5) {
      for (int var6 = 0; var6 < this.filteredEmotes.size(); var6++) {
         int var7 = var6 % 3;
         int var8 = var6 / 3;
         float var9 = var5.gridX + var7 * (var5.cardWidth + 5.0F);
         float var10 = var5.gridY + var8 * 77.0F + this.scroll;
         if (inside(var1, var3, var9, var10, var5.cardWidth, 72.0F)) {
            return var6;
         }
      }

      return -1;
   }

   private static String t(String var0) {
      return org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate(var0);
   }

   public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      float var5 = this.openAnimation.II1Il11l111II11IIl(this.closing ? 0.0F : 1.0F);
      float var6 = Math.clamp(var5, 0.0F, 1.0F);
      if (this.closing && var6 <= 0.001F) {
         this.finishClose();
      } else {
         ZenithStyle var7 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
         if (var7 != null) {
            org.zenith.utility.render.display.base.Animation var8 = org.zenith.utility.render.display.base.Animation.of(
               context, mouseX, mouseY, deltaTicks
            );
            var8.drawRect(0.0F, 0.0F, this.width, this.height, var7.getRightBackground().lI11lIl11Il11111llll().IlI11I1llI1IIlIIIIlII1l1((int)(145.0F * var6)));
            EmoteFavoriteScreen.Layout var9 = this.layout();
            this.updateFilter();
            this.interactiveScale = 0.9F + 0.1F * var5;
            float var10 = this.transformX(mouseX, var9);
            float var11 = this.transformY(mouseY, var9);
            var8.getMatrices().pushMatrix();
            var8.getMatrices().translate(var9.centerX(), var9.centerY());
            var8.getMatrices().scale(this.interactiveScale, this.interactiveScale);
            var8.getMatrices().translate(-var9.centerX(), -var9.centerY());
            Color var12 = var7.getLeftBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var6);
            Color var13 = var7.getRightBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var6);
            Color var14 = var7.getSurfaceDisableBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var6);
            Color var15 = var7.getSurfaceEnableBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var6);
            Color var16 = var7.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(var6);
            Color var17 = var7.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var6);
            Color var18 = var7.getTextSecondary().lI11lIl11Il11111llll().I1lllIIlIlll(var6);
            Color var19 = var7.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var6);
            Color var20 = var7.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var6);
            float var21 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI().getBlurPower();
            if (var21 != 0.0F) {
               IlI111l1l1IlllIIl111I1Il1IIl.l1I1IlllIlI(
                  l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(var8.getMatrices()),
                  var9.panelX,
                  var9.panelY,
                  var9.panelWidth,
                  var9.panelHeight,
                  var21,
                  II1Il11l111II11IIl.RenderScreenEvent(GuiStyle.ROUND.intValue()),
                  Color.Sa.I1lllIIlIlll(var6),
                  true,
                  false
               );
            }

            var8.drawRoundedRect(var9.panelX, var9.panelY, var9.panelWidth, var9.panelHeight, II1Il11l111II11IIl.RenderScreenEvent(GuiStyle.ROUND.intValue()), var12);
            var8.drawRoundedRect(
               var9.panelX + 6.0F, var9.panelY + 6.0F, var9.panelWidth - 12.0F, 37.0F, II1Il11l111II11IIl.RenderScreenEvent(GuiStyle.ROUND.intValue() - 1.0F), var13
            );
            this.renderHeader(var8, var9, var10, var11, var7, var14, var15, var17, var18, var6);
            this.renderCards(var8, var9, var10, var11, var14, var15, var16, var17, var19, var20, var6);
            this.renderScrollBar(var8, var9, var10, var11, var7, var6);
            this.renderPlayerPreview(context, var8, var9, var10, var11, var14, var6);
            var8.getMatrices().popMatrix();
         }
      }
   }

   private EmoteFavoriteScreen.ScrollBarMetrics scrollBarMetrics(EmoteFavoriteScreen.Layout var1) {
      float var2 = this.contentHeight();
      if (var2 <= var1.gridHeight) {
         return null;
      }

      float var3 = var1.gridHeight - var2;
      float var4 = Math.max(24.0F, var1.gridHeight * var1.gridHeight / var2);
      var4 = Math.min(var1.gridHeight, var4);
      float var5 = var1.gridHeight - var4;
      float var6 = Math.clamp(this.scroll / var3, 0.0F, 1.0F);
      return new EmoteFavoriteScreen.ScrollBarMetrics(var1.gridY + var5 * var6, var4, var5, var3);
   }

   public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
      if (!this.closing && verticalAmount != 0.0) {
         EmoteFavoriteScreen.Layout var9 = this.layout();
         mouseX = this.transformX(mouseX, var9);
         mouseY = this.transformY(mouseY, var9);
         if (this.playerPreview.onMouseScrolled(mouseX, mouseY, verticalAmount)) {
            return true;
         }

         if (!inside(mouseX, mouseY, var9.gridX, var9.gridY, var9.gridWidth, var9.gridHeight)) {
            return false;
         }

         float var10 = this.contentHeight();
         if (var10 <= var9.gridHeight) {
            return false;
         }

         this.scrollTarget += (float)verticalAmount * 38.0F;
         this.clampScroll(var10, var9.gridHeight);
         return true;
      } else {
         return false;
      }
   }

   public boolean mouseReleased(double var1, double var3, int var5) {
      if (this.playerPreview.onMouseReleased(var1, var3, var5)) {
         return true;
      } else if (var5 == 0 && this.draggingScrollBar) {
         this.draggingScrollBar = false;
         return true;
      } else {
         return super.mouseReleased(new Click(var1, var3, new MouseInput(var5, 0)));
      }
   }

   public boolean mouseDragged(double var1, double var3, int var5, double var6, double var8) {
      EmoteFavoriteScreen.Layout var10 = this.layout();
      double var11 = this.transformX(var1, var10);
      double var13 = this.transformY(var3, var10);
      if (this.playerPreview.onMouseDragged(var11, var13, var5, var6, var8)) {
         return true;
      }

      if (this.draggingScrollBar && var5 == 0) {
         var3 = var13;
         EmoteFavoriteScreen.ScrollBarMetrics var15 = this.scrollBarMetrics(var10);
         if (var15 != null) {
            this.updateDraggedScrollBar(var3, var10, var15);
            return true;
         }
      }

      return super.mouseDragged(new Click(var1, var3, new MouseInput(var5, 0)), var6, var8);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void attachPreviewAnimation(ClientPlayerEntity var1) {
      if (this.previewAnimationEntity != var1) {
         this.detachPreviewAnimationLayer();
         ((IPlayer)var1).playerAnimator$getAnimationStack().addAnimLayer(2000, this.previewAnimation);
         this.previewAnimationEntity = var1;
      }
   }

   public boolean mouseClicked(double var1, double var3, int var5) {
      if (this.closing) {
         return true;
      }

      EmoteFavoriteScreen.Layout var6 = this.layout();
      var1 = this.transformX(var1, var6);
      var3 = this.transformY(var3, var6);
      if (inside(var1, var3, var6.closeX, var6.closeY, 18.0F, 18.0F)) {
         this.close();
         return true;
      }

      if (this.searchBox.onMouseClicked(var1, var3, ll1111Il1l1l1lII111.llIl1I1l1Il1IlIlI(var5))) {
         return true;
      }

      if (this.playerPreview.onMouseClicked(var1, var3, var5)) {
         return true;
      }

      EmoteFavoriteScreen.ScrollBarMetrics var7 = this.scrollBarMetrics(var6);
      if (var5 == 0 && var7 != null && inside(var1, var3, var6.scrollBarX - 2.0F, var6.gridY, 7.0F, var6.gridHeight)) {
         this.draggingScrollBar = true;
         if (inside(var1, var3, var6.scrollBarX - 2.0F, var7.thumbY, 7.0F, var7.thumbHeight)) {
            this.scrollBarDragOffset = (float)var3 - var7.thumbY;
         } else {
            this.scrollBarDragOffset = var7.thumbHeight / 2.0F;
            this.updateDraggedScrollBar(var3, var6, var7);
         }

         return true;
      } else if (var5 == 0 && inside(var1, var3, var6.gridX, var6.gridY, var6.gridWidth, var6.gridHeight)) {
         int var8 = this.cardAt(var1, var3, var6);
         if (var8 >= 0 && var8 < this.filteredEmotes.size()) {
            this.owner.MojangApi(this.favoriteSlot, this.filteredEmotes.get(var8).RotationManager());
            this.close();
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public boolean charTyped(CharInput input) {
      return this.charTyped((char)input.codepoint(), input.modifiers());
   }

   private EmoteFavoriteScreen.Layout layout() {
      float var1 = Math.min(this.width - 30.0F, 520.0F);
      float var2 = Math.min(this.height - 24.0F, 360.0F);
      float var3 = (this.width - var1) / 2.0F;
      float var4 = (this.height - var2) / 2.0F;
      float var5 = var3 + 14.0F;
      float var6 = var1 - 28.0F;
      float var7 = Math.min(190.0F, var6 * 0.4F);
      float var8 = var3 + var1 - 14.0F - var7;
      float var9 = var4 + 14.5F;
      float var10 = var4 + 51.0F;
      float var11 = var4 + var2 - 14.0F - var10;
      float var12 = var6 * 0.39F;
      float var13 = var6 - var12 - 12.0F;
      float var14 = var5 + var13 + 3.0F;
      float var15 = var5 + var13 + 12.0F;
      float var16 = (var13 - 10.0F) / 3.0F;
      return new EmoteFavoriteScreen.Layout(
         var3, var4, var1, var2, var5, var8, var9, var7, var5, var10, var13, var11, var16, var14, var15, var12, var8 - 24.0F, var4 + 15.5F
      );
   }

   public boolean shouldPause() {
      return false;
   }

   public boolean keyPressed(int var1, int var2, int var3) {
      if (this.closing) {
         return true;
      } else if (var1 == 256) {
         this.close();
         return true;
      } else {
         return this.searchBox.keyPressed(var1, var2, var3) || super.keyPressed(new KeyInput(var1, var2, var3));
      }
   }

   protected void init() {
      if (__avt == 23070) {
         this.openAnimation.l1I1IlllIlI(0.0F);
         this.openAnimation.II1Il11l111II11IIl(1.0F);
         this.restartContentAnimation();
         this.closing = false;
         this.searchBox.I1lIl1II11ll111l1lI1Il(false);
      } else {
         throw new IllegalStateException();
      }
   }

   public EmoteFavoriteScreen(Emotes var1, int var2) {
      super(Text.literal("Favorite emote"));
      this.owner = var1;
      this.favoriteSlot = var2;
      this.allEmotes = lIII1111lIIII1lll1ll11Il1.ll1I11ll1l11l11IlI1l1I()
         .stream()
         .sorted(Comparator.comparing(I1I1lI1Illl1I1Il::l1111IlIlIII1ll1I, String.CASE_INSENSITIVE_ORDER))
         .toList();
      this.filteredEmotes = this.allEmotes;
      this.searchBox = new TextBox(new Vector2f(0.0F, 0.0F), Fonts.NEW_MEDIUM.getFont(5.0F), t("gui.emote.search"), 180.0F);
      this.searchBox.setMaxLength(80);

      for (I1I1lI1Illl1I1Il var4 : this.allEmotes) {
         this.cardAnimations.put(var4.RotationManager(), new Animation(140L, 0.0F, Ill111IlI11l.ll1I1II1Il));
      }
   }

   private void detachPreviewAnimationLayer() {
      this.previewAnimation.setAnim(null);
      if (this.previewAnimationEntity != null) {
         ((IPlayer)this.previewAnimationEntity).playerAnimator$getAnimationStack().removeLayer(this.previewAnimation);
         this.previewAnimationEntity = null;
      }
   }

   private void clampScroll(float var1, float var2) {
      if (var1 <= var2) {
         this.scroll = 0.0F;
         this.scrollTarget = 0.0F;
      } else {
         float var3 = var2 - var1;
         this.scrollTarget = Math.clamp(this.scrollTarget, var3, 0.0F);
         this.scroll = Math.clamp(this.scroll, var3, 0.0F);
      }
   }

   public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
   }

   public void close() {
      if (!this.closing) {
         this.closing = true;
         this.draggingScrollBar = false;
         this.searchBox.I1lIl1II11ll111l1lI1Il(false);
      }
   }

   private void detachPreviewAnimation() {
      this.detachPreviewAnimationLayer();
      if (this.previewEmotePlayer != null) {
         this.previewEmotePlayer.stop();
      }

      this.previewEmotePlayer = null;
      this.previewEmoteId = null;
   }

   public static final class Layout {
      private final float panelX;
      private final float panelY;
      private final float panelWidth;
      private final float panelHeight;
      private final float contentX;
      private final float searchX;
      private final float searchY;
      private final float searchWidth;
      private final float gridX;
      private final float gridY;
      private final float gridWidth;
      private final float gridHeight;
      private final float cardWidth;
      private final float scrollBarX;
      private final float previewX;
      private final float previewWidth;
      private final float closeX;
      private final float closeY;
      private static final int __avt = 23070;

      private float centerX() {
         if (__avt == 23070) {
            return this.panelX + this.panelWidth / 2.0F;
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private float centerY() {
         if (__avt == 23070) {
            return this.panelY + this.panelHeight / 2.0F;
         } else {
            throw new IllegalStateException();
         }
      }

      private Illl11Illl1ll cardWidth_R1() {
         return null;
      }

      private Layout(
         float var1,
         float var2,
         float var3,
         float var4,
         float var5,
         float var6,
         float var7,
         float var8,
         float var9,
         float var10,
         float var11,
         float var12,
         float var13,
         float var14,
         float var15,
         float var16,
         float var17,
         float var18
      ) {
         this.panelX = var1;
         this.panelY = var2;
         this.panelWidth = var3;
         this.panelHeight = var4;
         this.contentX = var5;
         this.searchX = var6;
         this.searchY = var7;
         this.searchWidth = var8;
         this.gridX = var9;
         this.gridY = var10;
         this.gridWidth = var11;
         this.gridHeight = var12;
         this.cardWidth = var13;
         this.scrollBarX = var14;
         this.previewX = var15;
         this.previewWidth = var16;
         this.closeX = var17;
         this.closeY = var18;
      }
   }

   public static final class ScrollBarMetrics {
      private final float thumbY;
      private final float thumbHeight;
      private final float travel;
      private final float minimum;
      private static final int __avt = 23070;

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.thumbY, this.thumbHeight, this.travel, this.minimum);
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final String toString() {
         return "ScrollBarMetrics[" + "thumbY=" + this.thumbY + ", " + "thumbHeight=" + this.thumbHeight + ", " + "travel=" + this.travel + ", " + "minimum=" + this.minimum + "]";
      }

      private ScrollBarMetrics(float var1, float var2, float var3, float var4) {
         this.thumbY = var1;
         this.thumbHeight = var2;
         this.travel = var3;
         this.minimum = var4;
      }
   }
}
