package org.zenith.utility.render.display.base;

import net.minecraft.client.font.TextRenderer;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import org.zenith.Color;
import org.zenith.Il11II1l1111lIIlllI1I1llII;
import org.zenith.l11llIIll11l11I1IIllIll1;
import org.zenith.base.font.Font;
import org.zenith.base.font.MsdfRenderer;

public class l1IIl11lI extends Animation {
   private static final int __avt = 23070;

   public void drawItem(LivingEntity entity, ItemStack stack, int x, int y, int seed) {
      MsdfRenderer.flushBatch();
      super.drawItem(entity, stack, x, y, seed);
   }

   @Override
   public void flushRoundedRects() {
      if (!Il11II1l1111lIIlllI1I1llII.IIllll1Il1l1l111ll()) {
         super.flushRoundedRects();
      }
   }

   protected l1IIl11lI(Animation var1) {
      super(var1, var1.getMouseX(), var1.getMouseY(), var1.getDelta());
   }

   @Override
   public void drawRoundedRectBatched(float var1, float var2, float var3, float var4, II1Il11l111II11IIl var5, Color var6) {
      if (Il11II1l1111lIIlllI1I1llII.IIllll1Il1l1l111ll()) {
         Il11II1l1111lIIlllI1I1llII.IllI1l1l1(l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(this.getMatrices()), var1, var2, var3, var4, var5, var6);
      } else {
         super.drawRoundedRectBatched(var1, var2, var3, var4, var5, var6);
      }
   }

   @Override
   public void drawText(Font var1, String var2, float var3, float var4, Color var5) {
      if (__avt == 23070) {
         if (Il11II1l1111lIIlllI1I1llII.IIllll1Il1l1l111ll()) {
            Il11II1l1111lIIlllI1I1llII.II1Il11l111II11IIl(
               var1, var2, l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(this.getMatrices()), var3, var4, var5.II11IllIIll1Ill1llIIlllIlI()
            );
         } else {
            super.drawText(var1, var2, var3, var4, var5);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public void method_55231(LivingEntity var1, ItemStack var2, int var3, int var4, int var5) {
   }

   @Override
   public void enableScissor(int x1, int y1, int x2, int y2) {
      MsdfRenderer.flushBatch();
      super.enableScissor(x1, y1, x2, y2);
   }

   @Override
   public void drawRect(float var1, float var2, float var3, float var4, Color var5) {
      if (Il11II1l1111lIIlllI1I1llII.IIllll1Il1l1l111ll()) {
         Il11II1l1111lIIlllI1I1llII.II1Il11l111II11IIl(l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(this.getMatrices()), var1, var2, var3, var4, var5);
      } else {
         super.drawRect(var1, var2, var3, var4, var5);
      }
   }

   @Override
   public void beginRoundedRectBatch(II1Il11l111II11IIl var1) {
      if (!Il11II1l1111lIIlllI1I1llII.IIllll1Il1l1l111ll()) {
         super.beginRoundedRectBatch(var1);
      }
   }

   @Override
   public void disableScissor() {
      MsdfRenderer.flushBatch();
      super.disableScissor();
   }

   public static Animation Animation(Animation var0) {
      if (__avt == 23070) {
         return Il11II1l1111lIIlllI1I1llII.enabled && !(var0 instanceof l1IIl11lI) ? new l1IIl11lI(var0) : var0;
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void drawItem(ItemStack var1, int var2, int var3, int var4, int var5) {
      MsdfRenderer.flushBatch();
      super.drawItem(var1, var2, var3, var4);
   }

   @Override
   public void drawRoundedBorder(float var1, float var2, float var3, float var4, float var5, II1Il11l111II11IIl var6, lIIl11l111lIIl1ll var7) {
      if (Il11II1l1111lIIlllI1I1llII.IIllll1Il1l1l111ll()) {
         Il11II1l1111lIIlllI1I1llII.II1Il11l111II11IIl(
            l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(this.getMatrices()),
            var1,
            var2,
            var3,
            var4,
            var5,
            var6,
            var7.I1IIlIIIIIIll11llI1(),
            var7.lllIIlIIll1Il1II1l111(),
            var7.IIlIIl11I111IIl111l111IIl1I(),
            var7.l1l1IlI1I11I1ll()
         );
      } else {
         super.drawRoundedBorder(var1, var2, var3, var4, var5, var6, var7);
      }
   }

   public void drawItemWithoutEntity(ItemStack stack, int x, int y, int seed) {
      MsdfRenderer.flushBatch();
      super.drawItemWithoutEntity(stack, x, y, seed);
   }

   public void drawItem(ItemStack item, int x, int y) {
      MsdfRenderer.flushBatch();
      super.drawItem(item, x, y);
   }

   @Override
   public void drawText(Font var1, String var2, float var3, float var4, int var5, boolean var6, float var7, float var8, float var9) {
      if (Il11II1l1111lIIlllI1I1llII.IIllll1Il1l1l111ll()) {
         Il11II1l1111lIIlllI1I1llII.II1Il11l111II11IIl(
            var1, var2, l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(this.getMatrices()), var3, var4, var5, var6, var7, var8, var9
         );
      } else {
         super.drawText(var1, var2, var3, var4, var5, var6, var7, var8, var9);
      }
   }

   public void drawStackOverlay(TextRenderer textRenderer, ItemStack stack, int x, int y) {
      MsdfRenderer.flushBatch();
      super.drawStackOverlay(textRenderer, stack, x, y);
   }

   @Override
   public void drawRoundedRect(float var1, float var2, float var3, float var4, II1Il11l111II11IIl var5, lIIl11l111lIIl1ll var6) {
      if (Il11II1l1111lIIlllI1I1llII.IIllll1Il1l1l111ll()) {
         Il11II1l1111lIIlllI1I1llII.II1Il11l111II11IIl(l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(this.getMatrices()), var1, var2, var3, var4, var5, var6);
      } else {
         super.drawRoundedRect(var1, var2, var3, var4, var5, var6);
      }
   }

   public void drawStackOverlay(TextRenderer textRenderer, ItemStack stack, int x, int y, String stackCountText) {
      MsdfRenderer.flushBatch();
      super.drawStackOverlay(textRenderer, stack, x, y, stackCountText);
   }

   @Override
   public void drawRoundedRect(float var1, float var2, float var3, float var4, II1Il11l111II11IIl var5, Color var6) {
      if (Il11II1l1111lIIlllI1I1llII.IIllll1Il1l1l111ll()) {
         Il11II1l1111lIIlllI1I1llII.l1lll11l1l(l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(this.getMatrices()), var1, var2, var3, var4, var5, var6);
      } else {
         super.drawRoundedRect(var1, var2, var3, var4, var5, var6);
      }
   }

   public void drawItem(ItemStack stack, int x, int y, int seed) {
      MsdfRenderer.flushBatch();
      super.drawItem(stack, x, y, seed);
   }

   public void drawItemWithoutEntity(ItemStack stack, int x, int y) {
      MsdfRenderer.flushBatch();
      super.drawItemWithoutEntity(stack, x, y);
   }

   @Override
   public void drawText(Font var1, String var2, float var3, float var4, lIIl11l111lIIl1ll var5) {
      if (Il11II1l1111lIIlllI1I1llII.IIllll1Il1l1l111ll()) {
         Il11II1l1111lIIlllI1I1llII.II1Il11l111II11IIl(var1, var2, l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(this.getMatrices()), var3, var4, var5);
      } else {
         super.drawText(var1, var2, var3, var4, var5);
      }
   }

   @Override
   public void drawRoundedBorder(float var1, float var2, float var3, float var4, float var5, II1Il11l111II11IIl var6, Color var7) {
      if (Il11II1l1111lIIlllI1I1llII.IIllll1Il1l1l111ll()) {
         Il11II1l1111lIIlllI1I1llII.II1Il11l111II11IIl(
            l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(this.getMatrices()), var1, var2, var3, var4, var5, var6, var7, var7, var7, var7
         );
      } else {
         super.drawRoundedBorder(var1, var2, var3, var4, var5, var6, var7);
      }
   }
}
