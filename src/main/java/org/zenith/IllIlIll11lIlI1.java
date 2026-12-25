package org.zenith;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.util.IdentityHashMap;
import java.util.Map;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.gui.render.state.TexturedQuadGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector4f;
import org.joml.Vector4fc;

public final class IllIlIll11lIlI1 {
   private static final Map<Object, float[]> Yh = new IdentityHashMap<>();
   private static int Yi;
   private static final int __avt = __aetherealVaultGate();

   @Nullable
   public static float[] III1lI1lIll11I11I1I1llll() {
      if (__avt == 23070) {
         return RenderState.l1lIlI1II11I() ? null : RenderState.lIllIl1lIIlII1lII();
      } else {
         throw new IllegalStateException();
      }
   }

   public static void clear() {
      Yh.clear();
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static Vector4fc II1Il11l111II11IIl(Vector4fc var0) {
      return (Vector4fc)(Yi <= 0 && !RenderState.l1lIlI1II11I()
         ? new Vector4f(var0)
            .mul(
               RenderState.I1lll1IIII11IllllIlll(),
               RenderState.IIllIII1I1I11I(),
               RenderState.II111llI1ll1Ill1Ill1ll1(),
               RenderState.IllllIIllI111l1lI111IIllI()
            )
         : var0);
   }

   private IllIlIll11lIlI1() {
   }

   public static void SkullItemFilter(Object var0) {
      if (__avt == 23070) {
         float[] var1 = III1lI1lIll11I11I1I1llll();
         if (var1 != null) {
            Yh.put(var0, var1);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public static void I1lll1lI11I111lIllllIll() {
      if (Yi > 0) {
         Yi--;
      }
   }

   private static int Ill1lI1III11I111IlIIl(int var0) {
      return Math.max(0, Math.min(255, var0));
   }

   public static void I1IIII11IIlIII() {
      Yi++;
   }

   public static SimpleGuiElementRenderState II1Il11l111II11IIl(SimpleGuiElementRenderState var0) {
      float[] var1 = III1lI1lIll11I11I1I1llll();
      return var1 != null && !(var0 instanceof IllIlIll11lIlI1.II1Il11l111II11IIl) ? new IllIlIll11lIlI1.II1Il11l111II11IIl(var0, (float[])var1.clone()) : var0;
   }

   public static TexturedQuadGuiElementRenderState II1Il11l111II11IIl(TexturedQuadGuiElementRenderState var0, @Nullable Object var1) {
      float[] var2 = var1 == null ? null : Yh.get(var1);
      return var2 == null
         ? var0
         : new TexturedQuadGuiElementRenderState(
            var0.pipeline(),
            var0.textureSetup(),
            var0.pose(),
            var0.x1(),
            var0.y1(),
            var0.x2(),
            var0.y2(),
            var0.u1(),
            var0.u2(),
            var0.v1(),
            var0.v2(),
            II1Il11l111II11IIl(var0.color(), var2, var0.pipeline() == RenderPipelines.GUI_TEXTURED_PREMULTIPLIED_ALPHA),
            var0.scissorArea(),
            var0.bounds()
         );
   }

   public static int II1Il11l111II11IIl(int var0, float[] var1, boolean var2) {
      float var3 = var1[3];
      float var4 = var2 ? var3 : 1.0F;
      int var5 = Math.round((var0 >>> 24 & 0xFF) * var3);
      int var6 = Math.round((var0 >> 16 & 0xFF) * var1[0] * var4);
      int var7 = Math.round((var0 >> 8 & 0xFF) * var1[1] * var4);
      int var8 = Math.round((var0 & 0xFF) * var1[2] * var4);
      return Ill1lI1III11I111IlIIl(var5) << 24 | Ill1lI1III11I111IlIIl(var6) << 16 | Ill1lI1III11I111IlIIl(var7) << 8 | Ill1lI1III11I111IlIIl(var8);
   }

   public static final class II1Il11l111II11IIl implements SimpleGuiElementRenderState {
      private final SimpleGuiElementRenderState Yj;
      private final float[] Yk;
      private static final int __avt = 23070;

      public RenderPipeline pipeline() {
         if (__avt == 23070) {
            return this.Yj.pipeline();
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public void setupVertices(VertexConsumer vertices) {
         if (__avt == 23070) {
            this.Yj.setupVertices(new IllIlIll11lIlI1.l1I1IlllIlI(vertices, this.Yk, this.Yj.pipeline() == RenderPipelines.GUI_TEXTURED_PREMULTIPLIED_ALPHA));
         } else {
            throw new IllegalStateException();
         }
      }

      @Nullable
      public ScreenRect scissorArea() {
         return this.Yj.scissorArea();
      }

      private II1Il11l111II11IIl(SimpleGuiElementRenderState var1, float[] var2) {
         this.Yj = var1;
         this.Yk = var2;
      }

      @Nullable
      public ScreenRect bounds() {
         return this.Yj.bounds();
      }

      public TextureSetup textureSetup() {
         return this.Yj.textureSetup();
      }

      public SimpleGuiElementRenderState lIl11l11ll1l() {
         return this.Yj;
      }

      public float[] IIIlll1l1lIIl1lII1l1II1ll11IlI() {
         return this.Yk;
      }

      public String IIIlll1l1lIIl1lII1l1II1ll11IlI_R1() {
         return null;
      }
   }

   public static final class l1I1IlllIlI implements VertexConsumer {
      private final VertexConsumer Yl;
      private final float[] Ym;
      private final boolean Yn;
      private static final int __avt = 23070;

      public final VertexConsumer method_1336(float var1, float var2, float var3) {
         return null;
      }

      public VertexConsumer lineWidth(float width) {
         this.Yl.lineWidth(width);
         return this;
      }

      public boolean lI1Il1l1ll1lIll() {
         return this.Yn;
      }

      public VertexConsumer color(int argb) {
         this.Yl.color(IllIlIll11lIlI1.II1Il11l111II11IIl(argb, this.Ym, this.Yn));
         return this;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public VertexConsumer overlay(int u, int v) {
         this.Yl.overlay(u, v);
         return this;
      }

      public VertexConsumer color(int red, int green, int blue, int alpha) {
         if (__avt == 23070) {
            return this.color(alpha << 24 | red << 16 | green << 8 | blue);
         } else {
            throw new IllegalStateException();
         }
      }

      public VertexConsumer normal(float x, float y, float z) {
         this.Yl.normal(x, y, z);
         return this;
      }

      public VertexConsumer light(int u, int v) {
         this.Yl.light(u, v);
         return this;
      }

      public float[] IIIlll1l1lIIl1lII1l1II1ll11IlI() {
         return this.Ym;
      }

      public VertexConsumer texture(float u, float v) {
         this.Yl.texture(u, v);
         return this;
      }

      public VertexConsumer I11l1l11lllI1lI() {
         return this.Yl;
      }

      public VertexConsumer vertex(float x, float y, float z) {
         if (__avt == 23070) {
            this.Yl.vertex(x, y, z);
            return this;
         } else {
            throw new IllegalStateException();
         }
      }

      private l1I1IlllIlI(VertexConsumer var1, float[] var2, boolean var3) {
         this.Yl = var1;
         this.Ym = var2;
         this.Yn = var3;
      }
   }
}
