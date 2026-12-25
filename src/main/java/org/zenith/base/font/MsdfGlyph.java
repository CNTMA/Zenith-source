package org.zenith.base.font;

import net.minecraft.client.render.VertexConsumer;
import org.joml.Matrix4f;
import org.zenith.utility.render.display.base.lIIl11l111lIIl1ll;

public final class MsdfGlyph {
   private final int charCode;
   private final float minU;
   private final float maxU;
   private final float minV;
   private final float maxV;
   private final float advance;
   private final float topPosition;
   private final float width;
   private final float height;
   private static final int __avt = 23070;

   public MsdfGlyph(FontData.GlyphData var1, float var2, float var3) {
      this.charCode = var1.unicode();
      this.advance = var1.advance();
      FontData.BoundsData var4 = var1.atlasBounds();
      if (var4 != null) {
         this.minU = var4.left() / var2;
         this.maxU = var4.right() / var2;
         this.minV = 1.0F - var4.top() / var3;
         this.maxV = 1.0F - var4.bottom() / var3;
      } else {
         this.minU = this.maxU = this.minV = this.maxV = 0.0F;
      }

      FontData.BoundsData var5 = var1.planeBounds();
      if (var5 != null) {
         this.width = var5.right() - var5.left();
         this.height = var5.top() - var5.bottom();
         this.topPosition = var5.top();
      } else {
         this.width = this.height = this.topPosition = 0.0F;
      }
   }

   public float getInkWidth(float var1) {
      return this.width * var1;
   }

   public float apply(Matrix4f var1, VertexConsumer var2, float var3, float var4, float var5, float var6, int var7) {
      if (__avt == 23070) {
         var5 -= this.topPosition * var3;
         float var8 = var4 + this.width * var3;
         float var9 = var5 + this.height * var3;
         vertex(var2, var1, var4, var5, var6, this.minU, this.minV, var7);
         vertex(var2, var1, var4, var9, var6, this.minU, this.maxV, var7);
         vertex(var2, var1, var8, var9, var6, this.maxU, this.maxV, var7);
         vertex(var2, var1, var8, var5, var6, this.maxU, this.minV, var7);
         return this.advance * var3;
      } else {
         throw new IllegalStateException();
      }
   }

   private static void vertex(VertexConsumer var0, Matrix4f var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      if (__avt == 23070) {
         float var8 = var1.m00() * var2 + var1.m10() * var3 + var1.m20() * var4 + var1.m30();
         float var9 = var1.m01() * var2 + var1.m11() * var3 + var1.m21() * var4 + var1.m31();
         float var10 = var1.m02() * var2 + var1.m12() * var3 + var1.m22() * var4 + var1.m32();
         var0.vertex(var8, var9, var10).texture(var5, var6).color(var7);
      } else {
         throw new IllegalStateException();
      }
   }

   public float getWidth(float var1) {
      return this.advance * var1;
   }

   public float getInkHeight(float var1) {
      return this.height * var1;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public int getCharCode() {
      return this.charCode;
   }

   public float getInkTop(float var1) {
      return this.topPosition * var1;
   }

   public float apply(Matrix4f var1, VertexConsumer var2, float var3, float var4, float var5, float var6, lIIl11l111lIIl1ll var7) {
      var5 -= this.topPosition * var3;
      float var8 = var4 + this.width * var3;
      float var9 = var5 + this.height * var3;
      vertex(var2, var1, var4, var5, var6, this.minU, this.minV, var7.I1IIlIIIIIIll11llI1().II11IllIIll1Ill1llIIlllIlI());
      vertex(var2, var1, var4, var9, var6, this.minU, this.maxV, var7.lllIIlIIll1Il1II1l111().II11IllIIll1Ill1llIIlllIlI());
      vertex(var2, var1, var8, var9, var6, this.maxU, this.maxV, var7.IIlIIl11I111IIl111l111IIl1I().II11IllIIll1Ill1llIIlllIlI());
      vertex(var2, var1, var8, var5, var6, this.maxU, this.minV, var7.l1l1IlI1I11I1ll().II11IllIIll1Ill1llIIlllIlI());
      return this.advance * var3;
   }
}
