package org.zenith.client.screens.nlgui.panel.support;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.item.Item;
import net.minecraft.util.math.Vec3d;
import org.zenith.Color;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.Animation;
import org.zenith.Ill111IlI11l;
import org.zenith.ll1111Il1l1l1lII111;
import org.zenith.base.cloud.site.I1I1lI111lII1;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.screens.nlgui.MenuGlyph;
import org.zenith.client.screens.nlgui.elements.api.Element;
import org.zenith.client.screens.nlgui.panel.SectionPanel;
import org.zenith.client.screens.nlgui.panel.api.ElementPanel;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.MojangApi;

public class SupportSectionPanel extends ElementPanel {
   private static final float SWITCH_SHIFT = 14.0F;
   private static final float COINS_GAP = 10.0F;
   public static final int TAB_REPORT = 0;
   public static final int TAB_PASS = 1;
   private final BugReportTab report;
   private final BugPassTab pass;
   private final List<SectionPanel> children = new ArrayList<>();
   private final List<String> names = List.of("gui.support.tab.report", "gui.support.tab.pass");
   private final List<MenuGlyph> icons = List.of(MenuGlyph.CHAT, MenuGlyph.SPARKLE);
   private final List<MojangApi> tabBounds = new ArrayList<>();
   private int active;
   private final Animation plateX = new Animation(180L, 0.0F, Ill111IlI11l.ll1I1II1Il);
   private final Animation plateWidth = new Animation(180L, 0.0F, Ill111IlI11l.ll1I1II1Il);
   private boolean plateReady;
   private final Animation switchAnimation = new Animation(200L, 1.0F, Ill111IlI11l.ll1I1II1Il);
   private float switchDirection = 1.0F;
   private final Animation coinsShown = new Animation(600L, 0.0F, Ill111IlI11l.l1llIlll1IIIIll11l1l11lII);
   private boolean coinsReady;
   private long lastFrame;
   private static final int __avt = 23070;

   @Override
   public float getHeaderTitleWidth() {
      return 19.0F + Fonts.NEW_MEDIUM.getFont(5.5F).width("Support");
   }

   private SectionPanel current() {
      if (__avt == 23070) {
         return this.children.get(this.active);
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public float getButtonWidth() {
      Font var1 = Fonts.NEW_MEDIUM.getFont(5.0F);
      float var2 = 0.0F;

      for (int var3 = 0; var3 < this.names.size(); var3++) {
         var2 += this.tabWidth(var1, var3);
      }

      return var2 + 10.0F + this.coinsWidth();
   }

   @Override
   public boolean onHeaderButtonsClicked(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      for (int var6 = 0; var6 < this.tabBounds.size(); var6++) {
         if (this.tabBounds.get(var6).contains(var1, var3)) {
            this.switchTo(var6);
            return true;
         }
      }

      return false;
   }

   @Override
   public void renderPriority(org.zenith.utility.render.display.base.Animation var1, int var2, int var3, float var4, float var5, float var6) {
      this.current().renderPriority(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      return this.current().mouseScrolled(var1, var3, var5, var7);
   }

   public void open(int var1) {
      this.switchTo(var1);
   }

   @Override
   public void tick() {
      I1I1lI111lII1.l11IlII1111I1IlIll11llll11lI1().lIIIl1IllIlIIll1II();
      this.current().tick();
   }

   @Override
   public boolean onMouseClicked(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      return this.current().onMouseClicked(var1, var3, var5);
   }

   @Override
   public boolean onMouseDragged(double var1, double var3, int var5, double var6, double var8) {
      return this.current().onMouseDragged(var1, var3, var5, var6, var8);
   }

   private void switchTo(int var1) {
      if (var1 != this.active && var1 >= 0 && var1 < this.children.size()) {
         this.switchDirection = var1 > this.active ? 1.0F : -1.0F;
         this.active = var1;
         if (this.current() == this.report) {
            this.report.shown();
         } else {
            this.pass.shown();
         }

         this.switchAnimation.reset(0.0F);
         this.switchAnimation.IllI1l1l1(1.0F);
         if (this.switchDirection > 0.0F) {
            II1Il11l111II11IIl.l1I1IlllIlI().Animation().ll1IIl1l1IlIIIl();
         } else {
            II1Il11l111II11IIl.l1I1IlllIlI().Animation().lIIIlI111I1I();
         }
      }
   }

   public SupportSectionPanel() {
      this.report = new BugReportTab(() -> this.switchTo(1));
      this.pass = new BugPassTab(() -> this.switchTo(0));
      this.report.setEmbedded(false);
      this.pass.setEmbedded(false);
      this.children.add(this.report);
      this.children.add(this.pass);
   }

   @Override
   public void close() {
      for (SectionPanel var2 : this.children) {
         var2.close();
      }
   }

   private static String t(String var0) {
      if (__avt == 23070) {
         return II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate(var0);
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public void renderHeaderButtons(
      org.zenith.utility.render.display.base.Animation var1, int var2, int var3, float var4, float var5, float var6, float var7, float var8
   ) {
      ZenithStyle var9 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
      if (var9 != null) {
         Font var10 = Fonts.NEW_MEDIUM.getFont(5.0F);
         this.tabBounds.clear();
         float var11 = var5;
         float var12 = var5;
         float var13 = 0.0F;

         for (int var14 = 0; var14 < this.names.size(); var14++) {
            float var15 = this.tabWidth(var10, var14);
            this.tabBounds.add(new MojangApi(var11, var6, var15, 23.0F));
            if (var14 == this.active) {
               var12 = var11;
               var13 = var15;
            }

            var11 += var15;
         }

         if (!this.plateReady) {
            this.plateX.l1I1IlllIlI(var12);
            this.plateWidth.l1I1IlllIlI(var13);
            this.plateReady = true;
         }

         float var28 = this.plateX.II1Il11l111II11IIl(var12);
         float var29 = this.plateWidth.II1Il11l111II11IIl(var13);
         float var16 = 15.0F;
         var1.drawRoundedRect(
            var28 + 2.0F,
            var6 + 4.0F,
            Math.max(0.0F, var29 - 4.0F),
            var16,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var16 / 2.0F),
            var9.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(var4)
         );
         I1I1lI111lII1 var17 = I1I1lI111lII1.l11IlII1111I1IlIll11llll11lI1();
         I1I1lI111lII1.l1lll11l1l var18 = var17.I11IlIlI1II111IIIlIIlI1l();

         for (int var19 = 0; var19 < this.names.size(); var19++) {
            MojangApi var20 = this.tabBounds.get(var19);
            boolean var21 = var19 == this.active;
            boolean var22 = var20.contains(var2, var3);
            Color var23 = (var21 ? var9.getTextEnable() : var9.getTextTertiary())
               .lI11lIl11Il11111llll()
               .IllI1l1l1(var9.getTextEnable().lI11lIl11Il11111llll(), var22 && !var21 ? 0.5F : 0.0F)
               .I1lllIIlIlll(var4);
            float var24 = var20.WeatherRenderer() + 8.0F;
            this.icons.get(var19).draw(var1, var24, var6 + 8.5F, var23);
            var1.drawText(var10, t(this.names.get(var19)), var24 + 9.0F, var6 + (23.0F - var10.height()) / 2.0F, var23);
            boolean var25 = var19 == 0 ? var17.I1lllI1I1IIl1l1() > 0 : var18 != null && var18.lIIlIllIIll1() > 0;
            if (var25) {
               float var26 = 2.5F;
               float var27 = 0.65F + 0.35F * (float)Math.sin(System.currentTimeMillis() / 260.0);
               var1.drawRoundedRect(
                  var20.WeatherRenderer() + var20.width() - 6.0F,
                  var6 + 6.0F,
                  var26,
                  var26,
                  org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var26 / 2.0F),
                  (var19 == 0 ? var9.getFriendColor().lI11lIl11Il11111llll() : var9.getPrimaryColor().lI11lIl11Il11111llll())
                     .I1lllIIlIlll(var4 * (var21 ? 1.0F : var27))
               );
            }
         }

         if (var18 != null) {
            if (!this.coinsReady) {
               this.coinsShown.l1I1IlllIlI(var18.IIl1Ill1lIII1I11lIl1l1IIIl());
               this.coinsReady = true;
            }

            this.coinsShown.II1Il11l111II11IIl(var18.IIl1Ill1lIII1I11lIl1l1IIIl());
         }

         float var30 = var11 + 10.0F;
         float var31 = var6 + 11.5F;
         MenuGlyph.COINS
            .draw(
               var1,
               var30,
               var31 - 3.0F,
               (var18 == null ? var9.getTextTertiary().lI11lIl11Il11111llll() : var9.getPrimaryColor().lI11lIl11Il11111llll()).I1lllIIlIlll(var4)
            );
         Font var32 = Fonts.NEW_MEDIUM.getFont(5.0F);
         var1.drawText(
            var32, this.coinsText(), var30 + 6.0F + 4.0F, var31 - var32.height() / 2.0F, var9.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var4)
         );
      }
   }

   @Override
   public boolean onMouseReleased(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      return this.current().onMouseReleased(var1, var3, var5);
   }

   @Override
   public boolean hasHeaderSearch() {
      return false;
   }

   public static void mouseScrolled(Item var0, Vec3d var1, double var2) {
   }

   private String coinsText() {
      I1I1lI111lII1.l1lll11l1l var1 = I1I1lI111lII1.l11IlII1111I1IlIll11llll11lI1().I11IlIlI1II111IIIlIIlI1l();
      int var2 = var1 == null ? 0 : Math.round(this.coinsShown.I1IlII1l1l1lll());
      return var1 == null ? "—" : String.valueOf(var2);
   }

   @Override
   public void renderHeader(
      org.zenith.utility.render.display.base.Animation var1, int var2, int var3, float var4, float var5, float var6, float var7
   ) {
      ZenithStyle var8 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
      if (var8 != null) {
         Font var9 = Fonts.NEW_MEDIUM.getFont(5.5F);
         float var10 = var5 + 8.0F;
         MenuGlyph.WARNING.draw(var1, var10, var6 + 8.5F, var8.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var4));
         var1.drawText(var9, "Support", var10 + 11.0F, var6 + (23.0F - var9.height()) / 2.0F, var8.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var4));
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private float tabWidth(Font var1, int var2) {
      return var1.width(t(this.names.get(var2))) + 16.0F + 9.0F;
   }

   @Override
   public void render(org.zenith.utility.render.display.base.Animation var1, int var2, int var3, float var4, float var5, float var6) {
      long var7 = System.currentTimeMillis();
      if (var7 - this.lastFrame > 400L) {
         if (this.current() == this.report) {
            this.report.shown();
         } else {
            this.pass.shown();
         }
      }

      this.lastFrame = var7;
      I1I1lI111lII1.l11IlII1111I1IlIll11llll11lI1().lIIIl1IllIlIIll1II();
      float var9 = this.switchAnimation.II1Il11l111II11IIl(1.0F);
      float var10 = 14.0F * this.switchDirection * (1.0F - var9);
      var1.getMatrices().pushMatrix();
      var1.getMatrices().translate(var10, 0.0F);
      this.current().render(var1, var2, var3, var4 * var9, var5, var6);
      var1.getMatrices().popMatrix();
   }

   public void filesDropped(List<Path> var1) {
      this.switchTo(0);
      this.report.attachFiles(var1);
   }

   @Override
   public boolean keyPressed(int var1, int var2, int var3) {
      return this.current().keyPressed(var1, var2, var3);
   }

   @Override
   public List<? extends Element> getElements() {
      return this.current().getElements();
   }

   @Override
   public boolean charTyped(char var1, int var2) {
      return this.current().charTyped(var1, var2);
   }

   @Override
   public float getContentWidth() {
      return 380.0F;
   }

   private float coinsWidth() {
      return 10.0F + Fonts.NEW_MEDIUM.getFont(5.0F).width(this.coinsText());
   }
}
