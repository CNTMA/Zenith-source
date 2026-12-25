package org.zenith.utility.render.display.base;

import java.util.Objects;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.zenith.Color;
import org.zenith.Il1III11llIlIlIl1l1IlI1IIlI;
import org.zenith.IlI111l1l1IlllIIl111I1Il1IIl;
import org.zenith.IllIl1l1llll1lll1I1;
import org.zenith.l11llIIll11l11I1IIllIll1;
import org.zenith.lII11I1III1lll1I11I;
import org.zenith.Globals;
import org.zenith.base.font.Font;
import org.zenith.base.font.MsdfRenderer;
import org.zenith.utility.mixin.accessors.DrawContextAccessor;

public class CustomDrawContext extends DrawContext implements Globals {
   private final IllIl1l1llll1lll1I1 roundedRectBatch = new IllIl1l1llll1lll1I1();
   private final lII11I1III1lll1I11I rectBatch = new lII11I1III1lll1I11I();
   private static final int __avt = 23070;

   public void beginRectBatch() {
      this.rectBatch.begin();
   }

   public boolean isRoundedRectBatchActive() {
      return this.roundedRectBatch.IlI1Illll1l11llI11Il11lIl();
   }

   public void drawRoundedTexture(Identifier var1, float var2, float var3, float var4, float var5, II1Il11l111II11IIl var6) {
      IlI111l1l1IlllIIl111I1Il1IIl.II1Il11l111II11IIl(l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(this.getMatrices()), var1, var2, var3, var4, var5, var6);
   }

   public void drawText(Font var1, String var2, float var3, float var4, int var5, boolean var6, float var7, float var8, float var9) {
      MsdfRenderer.renderText(
         var1.getFont(), var2, var1.getSize(), var5, l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(this.getMatrices()), var3, var4, 0.0F, var6, var7, var8, var9
      );
   }

   public void drawSprite(l1lll11l1l var1, float var2, float var3, float var4, float var5, Color var6) {
      IlI111l1l1IlllIIl111I1Il1IIl.II1Il11l111II11IIl(l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(this.getMatrices()), var1, var2, var3, var4, var5, var6);
   }

   public void draw() {
      if (__avt == 23070) {
         Il1III11llIlIlIl1l1IlI1IIlI.flush();
      } else {
         throw new IllegalStateException();
      }
   }

   public void drawBlurHudBooleanCheck(
      float var1, float var2, float var3, float var4, float var5, II1Il11l111II11IIl var6, Color var7, boolean var8, boolean var9
   ) {
      IlI111l1l1IlllIIl111I1Il1IIl.l1I1IlllIlI(
         l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(this.getMatrices()), var1, var2, var3, var4, var5, var6, var7, var8, var9
      );
   }

   public void drawRectBatched(float var1, float var2, float var3, float var4, Color var5) {
      this.rectBatch.IllI1l1l1(l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(this.getMatrices()), var1, var2, var3, var4, var5);
   }

   public void drawRoundedBorder(float var1, float var2, float var3, float var4, float var5, II1Il11l111II11IIl var6, Color var7) {
      IlI111l1l1IlllIIl111I1Il1IIl.l1lll11l1l(l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(this.getMatrices()), var1, var2, var3, var4, var5, var6, var7);
   }

   public void method_44379(Font var1, Text var2, float var3, float var4, int var5) {
   }

   public void flushRoundedRects() {
      MsdfRenderer.flushBatch();
      this.roundedRectBatch.flush();
   }

   public void drawText(Font var1, String var2, float var3, float var4, Color var5, boolean var6, float var7, float var8, float var9) {
      this.drawText(var1, var2, var3, var4, var5.II11IllIIll1Ill1llIIlllIlI(), var6, var7, var8, var9);
   }

   public void drawRoundedCorner(
      float var1, float var2, float var3, float var4, float var5, float var6, Color var7, II1Il11l111II11IIl var8
   ) {
      var3 = Math.round(var3);
      var4 = Math.round(var4);
      this.enableScissor((int)Math.ceil(var1 - 10.0F), (int)(var2 - 10.0F), (int)(var1 + var6), (int)(var2 + var6));
      this.drawRoundedBorder(var1, var2, var3, var4, var5, var8, var7);
      this.disableScissor();
      this.enableScissor((int)(var1 + var3 - var6), (int)(var2 - 10.0F), (int)(var1 + var3 + 10.0F), (int)(var2 + var6));
      this.drawRoundedBorder(var1, var2, var3, var4, var5, var8, var7);
      this.disableScissor();
      this.enableScissor((int)(var1 - 10.0F), (int)(var2 + var4 - var6), (int)(var1 + var6), (int)(var2 + var4 + 10.0F));
      this.drawRoundedBorder(var1, var2, var3, var4, var5, var8, var7);
      this.disableScissor();
      this.enableScissor((int)(var1 + var3 - var6), (int)(var2 + var4 - var6), (int)(var1 + var3 + 10.0F), (int)(var2 + var4 + 10.0F));
      this.drawRoundedBorder(var1, var2, var3, var4, var5, var8, var7);
      this.disableScissor();
   }

   public CustomDrawContext(DrawContext var1) {
      super(GC, ((DrawContextAccessor)var1).zenith$state(), ((DrawContextAccessor)var1).zenith$mouseX(), ((DrawContextAccessor)var1).zenith$mouseY());
      this.matrices = var1.matrices;
      this.scissorStack = var1.scissorStack;
   }

   public void flushRects() {
      MsdfRenderer.flushBatch();
      this.rectBatch.flush();
   }

   public void drawRect(float var1, float var2, float var3, float var4, Color var5) {
      IlI111l1l1IlllIIl111I1Il1IIl.lIIl11l111lIIl1ll(l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(this.getMatrices()), var1, var2, var3, var4, var5);
   }

   public void drawItemBar(ItemStack var1, int var2, int var3) {
      ((DrawContextAccessor)this).callDrawItemBar(var1, var2, var3);
   }

   public void enableScissor(int x1, int y1, int x2, int y2) {
      super.enableScissor(x1, y1, x2, y2);
   }

   public void drawRoundedRect(float var1, float var2, float var3, float var4, II1Il11l111II11IIl var5, lIIl11l111lIIl1ll var6) {
      IlI111l1l1IlllIIl111I1Il1IIl.l1I1IlllIlI(l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(this.getMatrices()), var1, var2, var3, var4, var5, var6);
   }

   public void pushMatrix() {
      this.getMatrices().pushMatrix();
   }

   public void drawCooldownProgress(ItemStack var1, int var2, int var3) {
      ((DrawContextAccessor)this).callDrawCooldownProgress(var1, var2, var3);
   }

   public int drawTextWithBackground(
      TextRenderer var1, Text var2, int var3, int var4, int var5, II1Il11l111II11IIl var6, Color var7, Color var8
   ) {
      int var9 = var3 - 3;
      int var10 = var4 - 2;
      int var11 = var5 + 6;
      Objects.requireNonNull(var1);
      this.drawRoundedRect(var9, var10, var11, 13.0F, var6, var8);
      this.drawText(var1, var2, var3, var4, var7.II11IllIIll1Ill1llIIlllIlI(), true);
      return var1.getWidth(var2);
   }

   public void drawText(Font var1, String var2, float var3, float var4, Color var5) {
      MsdfRenderer.renderText(
         var1.getFont(),
         var2,
         var1.getSize(),
         var5.II11IllIIll1Ill1llIIlllIlI(),
         l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(this.getMatrices()),
         var3,
         var4,
         0.0F
      );
   }

   public void drawText(Font var1, String var2, float var3, float var4, lIIl11l111lIIl1ll var5) {
      MsdfRenderer.renderText(var1.getFont(), var2, var1.getSize(), var5, l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(this.getMatrices()), var3, var4, 0.0F);
   }

   public void drawRoundedBorder(float var1, float var2, float var3, float var4, float var5, II1Il11l111II11IIl var6, lIIl11l111lIIl1ll var7) {
      IlI111l1l1IlllIIl111I1Il1IIl.II1Il11l111II11IIl(l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(this.getMatrices()), var1, var2, var3, var4, var5, var6, var7);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void drawText(Font var1, Text var2, float var3, float var4) {
      MsdfRenderer.renderText(var1.getFont(), var2, var1.getSize(), l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(this.getMatrices()), var3, var4, 0.0F);
   }

   public void drawPlayerHeadWithRoundedShader(Identifier var1, float var2, float var3, float var4, II1Il11l111II11IIl var5, Color var6) {
      IlI111l1l1IlllIIl111I1Il1IIl.II1Il11l111II11IIl(l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(this.getMatrices()), var1, var2, var3, var4, var5, var6);
   }

   public void disableScissor() {
      super.disableScissor();
   }

   public void drawText(Font var1, Text var2, float var3, float var4, int var5) {
      MsdfRenderer.renderText(
         var1.getFont(), var2, var1.getSize(), l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(this.getMatrices()), var3, var4, 0.0F, false, 0.0F, 1.0F, 0.0F, var5
      );
   }

   public void drawRoundedCornerOnly(
      float var1, float var2, float var3, float var4, float var5, II1Il11l111II11IIl var6, Color var7, float var8
   ) {
      IlI111l1l1IlllIIl111I1Il1IIl.l1I1IlllIlI(l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(this.getMatrices()), var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public void enableScissor(float var1, float var2, float var3, float var4) {
      this.enableScissor((int)Math.floor(var1), (int)Math.floor(var2), (int)Math.ceil(var3), (int)Math.ceil(var4));
   }

   public void drawRoundedRect(float var1, float var2, float var3, float var4, II1Il11l111II11IIl var5, Color var6) {
      IlI111l1l1IlllIIl111I1Il1IIl.I1lIIII1III1lIlIl1l(l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(this.getMatrices()), var1, var2, var3, var4, var5, var6);
   }

   public void drawTexture(Identifier var1, float var2, float var3, float var4, float var5, Color var6) {
      IlI111l1l1IlllIIl111I1Il1IIl.II1Il11l111II11IIl(l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(this.getMatrices()), var1, var2, var3, var4, var5, var6);
   }

   public void drawBlurHud(float var1, float var2, float var3, float var4, float var5, II1Il11l111II11IIl var6, Color var7) {
      IlI111l1l1IlllIIl111I1Il1IIl.lIIl11l111lIIl1ll(l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(this.getMatrices()), var1, var2, var3, var4, var5, var6, var7);
   }

   public void beginRoundedRectBatch(II1Il11l111II11IIl var1) {
      this.roundedRectBatch.II1Il11l111II11IIl(var1);
   }

   public void drawRoundedRectBatched(float var1, float var2, float var3, float var4, II1Il11l111II11IIl var5, Color var6) {
      this.roundedRectBatch.II1Il11l111II11IIl(var5);
      this.roundedRectBatch.IllI1l1l1(l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(this.getMatrices()), var1, var2, var3, var4, var6);
   }

   public static CustomDrawContext of(DrawContext var0) {
      if (__avt == 23070) {
         return new CustomDrawContext(var0);
      } else {
         throw new IllegalStateException();
      }
   }

   public void drawArcBorder(float var1, float var2, float var3, float var4, float var5, float var6, float var7, Color var8) {
      IlI111l1l1IlllIIl111I1Il1IIl.l1I1IlllIlI(l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(this.getMatrices()), var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public void popMatrix() {
      this.getMatrices().popMatrix();
   }

   public void drawSquircle(float var1, float var2, float var3, float var4, float var5, II1Il11l111II11IIl var6, Color var7) {
      IlI111l1l1IlllIIl111I1Il1IIl.l1I1IlllIlI(l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(this.getMatrices()), var1, var2, var3, var4, var5, var6, var7);
   }

   public void drawRoundedTexture(
      Identifier var1,
      float var2,
      float var3,
      float var4,
      float var5,
      II1Il11l111II11IIl var6,
      Color var7,
      float var8,
      float var9,
      float var10,
      float var11
   ) {
      IlI111l1l1IlllIIl111I1Il1IIl.II1Il11l111II11IIl(
         l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(this.getMatrices()), var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11
      );
   }

   public void drawRoundedTexture(Identifier var1, float var2, float var3, float var4, float var5, II1Il11l111II11IIl var6, Color var7) {
      IlI111l1l1IlllIIl111I1Il1IIl.II1Il11l111II11IIl(l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(this.getMatrices()), var1, var2, var3, var4, var5, var6, var7);
   }
}
