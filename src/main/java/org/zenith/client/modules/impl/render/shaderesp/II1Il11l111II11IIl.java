package org.zenith.client.modules.impl.render.shaderesp;

import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.SourceFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import java.lang.runtime.ObjectMethods;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.ScissorState;
import net.minecraft.client.gl.SimpleFramebuffer;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.zenith.RenderState;
import org.zenith.Il11II1l1111lIIlllI1I1llII;
import org.zenith.IlI1I11I1II111;
import org.zenith.Illlll1IlII11I1llI1111111;
import org.zenith.l11llIIll11l11I1IIllIll1;
import org.zenith.l1I1IlIlI11III1l111IllI11llIll;
import org.zenith.l1lII1IIl1lllll1II11l11IIl;
import org.zenith.lI1l1l1Il11I1ll;
import org.zenith.utility.render.display.base.Animation;

public final class II1Il11l111II11IIl {
   private static final String sW = "/assets/gl/shaders/esp/esp_screen.vsh";
   private static final String sX = "/assets/gl/shaders/esp/esp_screen_blur.vsh";
   private static final String sY = "/assets/gl/shaders/esp/esp_preview_tint.fsh";
   private static final String sZ = "/assets/gl/shaders/esp/esp_blur.fsh";
   private static final String ta = "/assets/gl/shaders/esp/esp_glow.fsh";
   private static SimpleFramebuffer gb;
   private static SimpleFramebuffer tb;
   private static SimpleFramebuffer tc;
   private static Illlll1IlII11I1llI1111111 td;
   private static Illlll1IlII11I1llI1111111 te;
   private static Illlll1IlII11I1llI1111111 tf;
   private static boolean initialized;
   private static boolean tg;
   private static boolean gi;
   private static final long th = 2000L;
   private static String ti;
   private static long tj;
   private static boolean tk;
   private static final int __avt = 23070;

   private static void rIIalI(Animation var0, float var1, float var2, float var3, float var4) {
   }

   private static void Il1lI1l1I1II1I1IIIllI(int var0, int var1) {
      if (gb == null || tb == null || tc == null || gb.textureWidth != var0 || gb.textureHeight != var1) {
         release();
         gb = IlI1I11I1II111.II1Il11l111II11IIl("zenith esp preview", var0, var1, true);
         tb = IlI1I11I1II111.II1Il11l111II11IIl("zenith esp preview", var0, var1, false);
         tc = IlI1I11I1II111.II1Il11l111II11IIl("zenith esp preview", var0, var1, false);
      }
   }

   private static void II1Il11l111II11IIl(float var0, int[] var1) {
      ShaderESP var2 = ShaderESP.sw;
      float var3 = var2.I11IlII1lI111I();
      int var4 = (int)Math.ceil(Math.max(0.0F, var3)) + 3;
      int var5 = (int)Math.ceil(Math.max(0.0F, var2.lll1Il1l11ll1l1II111IIlI11())) + 3;
      int var6 = Math.max(var4 + 3, var5);

      try {
         l1I1IlIlI11III1l111IllI11llIll.I1lIIII1III1lIlIl1l(tc);
         l1IIIlIII1l11II();
         II1Il11l111II11IIl(var1, var6, var6);
         td.IIIl111l1Il111lIlll();
         td.l1I1IIl111Il1l1l("InSampler", 0);
         td.l1I1IlllIlI("InSize", gb.textureWidth, gb.textureHeight);
         II1Il11l111II11IIl(td, "Tint", var2.l1llIIIIllll11Il1l(), var0);
         RenderState.l1I1IlllIlI(0, gb.getColorAttachmentView());
         llll11lIIIl1lII();
         l1I1IlIlI11III1l111IllI11llIll.I1lIIII1III1lIlIl1l(tb);
         l1IIIlIII1l11II();
         II1Il11l111II11IIl(var1, 3, var4);
         te.IIIl111l1Il111lIlll();
         te.l1I1IIl111Il1l1l("InSampler", 0);
         te.l1I1IlllIlI("InSize", tc.textureWidth, tc.textureHeight);
         te.l1I1IlllIlI("BlurDir", 1.0F, 0.0F);
         te.lIIl11l111lIIl1ll("Radius", var3);
         RenderState.l1I1IlllIlI(0, tc.getColorAttachmentView());
         llll11lIIIl1lII();
         l1I1IlIlI11III1l111IllI11llIll.I1lIIII1III1lIlIl1l(gb);
         l1IIIlIII1l11II();
         II1Il11l111II11IIl(var1, 3, 3);
         te.l1I1IlllIlI("InSize", tb.textureWidth, tb.textureHeight);
         te.l1I1IlllIlI("BlurDir", 0.0F, 1.0F);
         RenderState.l1I1IlllIlI(0, tb.getColorAttachmentView());
         llll11lIIIl1lII();
         te.unbind();
      } finally {
         RenderState.I11lllI1IIl();
      }

      l1I1IlIlI11III1l111IllI11llIll.I1lIIII1III1lIlIl1l(null);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static void l1lll11l1l(SimpleFramebuffer var0) {
      if (var0 != null) {
         var0.delete();
      }
   }

   private II1Il11l111II11IIl() {
   }

   private static void l1I1IlllIlI(II1Il11l111II11IIl.II1Il11l111II11IIl_1 var0) {
      l1I1IlIlI11III1l111IllI11llIll.I1lIIII1III1lIlIl1l(null);
      RenderState.II1Il11l111II11IIl(true, true, true, true);
      RenderState.I11ll1111lIl11I(true);
      RenderState.II1Il1ll1I1I11I1IIl1I();
      RenderState.lllllll1ll11I();
      RenderState.Il1IIlI1II1lIl11();
      RenderState.IIlIlll11I1III1IIlIl111111ll(1.0F, 1.0F, 1.0F, 1.0F);
      RenderState.l1IlIl1lIlll11IIlI11I1();
   }

   private static void II1Il11l111II11IIl(int[] var0, int var1, int var2) {
      int var3 = gb.textureWidth;
      int var4 = gb.textureHeight;
      int var5 = Math.max(0, var0[0] - var1);
      int var6 = Math.max(0, var0[1] - var2);
      int var7 = Math.min(var3, var0[2] + var1);
      int var8 = Math.min(var4, var0[3] + var2);
      RenderState.Animation(var5, var6, Math.max(0, var7 - var5), Math.max(0, var8 - var6));
   }

   private static void l1IIIlIII1l11II() {
      RenderState.I11lI1lII1ll1IIlIIllI11l1l111();
      RenderState.I11ll1111lIl11I(false);
      RenderState.III11lIlI();
      RenderState.II1Il11l111II11IIl(true, true, true, true);
   }

   private static int[] l1I1IlllIlI(Animation var0, float var1, float var2, float var3, float var4) {
      MinecraftClient var5 = MinecraftClient.getInstance();
      float var6 = Math.max(1, var5.getWindow().getScaledWidth());
      float var7 = Math.max(1, var5.getWindow().getScaledHeight());
      Matrix4f var8 = l11llIIll11l11I1IIllIll1.l1lll11l1l(var0);
      Vector3f var9 = var8.transformPosition(new Vector3f(var1, var2, 0.0F));
      Vector3f var10 = var8.transformPosition(new Vector3f(var1 + var3, var2 + var4, 0.0F));
      int var11 = gb.textureWidth;
      int var12 = gb.textureHeight;
      float var13 = Math.min(var9.x, var10.x) / var6 * var11;
      float var14 = Math.max(var9.x, var10.x) / var6 * var11;
      float var15 = var12 - Math.max(var9.y, var10.y) / var7 * var12;
      float var16 = var12 - Math.min(var9.y, var10.y) / var7 * var12;
      return new int[]{(int)Math.floor(var13), (int)Math.floor(var15), (int)Math.ceil(var14), (int)Math.ceil(var16)};
   }

   private static boolean ll1lIlIlI1ll1lI1Il1lIll1IllIl() {
      if (initialized) {
         return true;
      }

      if (tg) {
         return false;
      }

      try {
         td = Illlll1IlII11I1llI1111111.II1IIlI11I1IlIllIIIIII111lll1I("/assets/gl/shaders/esp/esp_screen.vsh", "/assets/gl/shaders/esp/esp_preview_tint.fsh");
         te = Illlll1IlII11I1llI1111111.II1IIlI11I1IlIllIIIIII111lll1I("/assets/gl/shaders/esp/esp_screen_blur.vsh", "/assets/gl/shaders/esp/esp_blur.fsh");
         tf = Illlll1IlII11I1llI1111111.II1IIlI11I1IlIllIIIIII111lll1I("/assets/gl/shaders/esp/esp_screen.vsh", "/assets/gl/shaders/esp/esp_glow.fsh");
         initialized = true;
      } catch (Exception var1) {
         System.err.println("Failed to initialize ShaderESP preview shaders");
         var1.printStackTrace();
         tg = true;
      }

      return initialized;
   }

   public static void l1I1IlllIlI(Animation var0, float var1, float var2, float var3, float var4, float var5) {
      if (__avt == 23070) {
         if (!tk) {
            lllll1l1I11I1Il1111IIl1I111I("mask was not captured this frame");
         } else if (ll1lIlIlI1ll1lI1Il1lIll1IllIl()) {
            II1Il11l111II11IIl.II1Il11l111II11IIl_1 var6 = II1Il11l111II11IIl.II1Il11l111II11IIl_1.lllIl1lIIlIII1ll1l11lI();
            II1Il11l111II11IIl.l1I1IlllIlI var7 = II1Il11l111II11IIl.l1I1IlllIlI.l1111lll1111llI1II1l1II();

            try {
               II1Il11l111II11IIl(var5, l1I1IlllIlI(var0, var1, var2, var3, var4));
               var7.restore();
               II1Il11l111II11IIl(var0, var6, var1, var2, var3, var4, var5);
            } catch (Exception var12) {
               IllI1l1l1(var12);
            } finally {
               tk = false;
               l1I1IlllIlI(var6);
               var7.restore();
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public static void II1Il11l111II11IIl(Animation var0, Runnable var1) {
      if (__avt == 23070) {
         tk = false;
         if (ll1lIlIlI1ll1lI1Il1lIll1IllIl()) {
            Il11II1l1111lIIlllI1I1llII.IIll1lIl1lllI1IlllII1lI1l();
            var0.draw();
            II1Il11l111II11IIl.II1Il11l111II11IIl_1 var2 = II1Il11l111II11IIl.II1Il11l111II11IIl_1.lllIl1lIIlIII1ll1l11lI();
            if (var2.tp > 0 && var2.tq > 0) {
               II1Il11l111II11IIl.l1I1IlllIlI var3 = II1Il11l111II11IIl.l1I1IlllIlI.l1111lll1111llI1II1l1II();

               try {
                  Il1lI1l1I1II1I1IIIllI(var2.tp, var2.tq);
                  IlI1I11I1II111.II1Il11l111II11IIl(gb, 0);
                  l1I1IlIlI11III1l111IllI11llIll.I1lIIII1III1lIlIl1l(gb);
                  RenderState.II1Il11l111II11IIl(true, true, true, true);
                  RenderState.I11ll1111lIl11I(true);
                  RenderState.II1Il1ll1I1I11I1IIl1I();
                  MinecraftClient var4 = MinecraftClient.getInstance();
                  Framebuffer var5 = var4.framebuffer;
                  var4.framebuffer = gb;

                  try {
                     var1.run();
                  } finally {
                     var4.framebuffer = var5;
                     l1I1IlIlI11III1l111IllI11llIll.I1lIIII1III1lIlIl1l(null);
                  }

                  tk = true;
               } catch (Exception var15) {
                  IllI1l1l1(var15);
               } finally {
                  l1I1IlllIlI(var2);
                  var3.restore();
               }
            } else {
               lllll1l1I11I1Il1111IIl1I111I("no render target (" + var2.tp + "x" + var2.tq + ")");
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static void II1Il11l111II11IIl(II1Il11l111II11IIl.II1Il11l111II11IIl_1 var0) {
      l1I1IlIlI11III1l111IllI11llIll.I1lIIII1III1lIlIl1l(null);
   }

   private static void IllI1l1l1(Animation var0, float var1, float var2, float var3, float var4) {
      MinecraftClient var5 = MinecraftClient.getInstance();
      float var6 = Math.max(1, var5.getWindow().getScaledWidth());
      float var7 = Math.max(1, var5.getWindow().getScaledHeight());
      Matrix4f var8 = l11llIIll11l11I1IIllIll1.l1lll11l1l(var0);
      Vector3f var9 = var8.transformPosition(new Vector3f(var1, var2, 0.0F));
      Vector3f var10 = var8.transformPosition(new Vector3f(var1 + var3, var2 + var4, 0.0F));
      float var11 = var9.x / var6 * 2.0F - 1.0F;
      float var12 = var10.x / var6 * 2.0F - 1.0F;
      float var13 = 1.0F - var9.y / var7 * 2.0F;
      float var14 = 1.0F - var10.y / var7 * 2.0F;
      lI1l1l1Il11I1ll.II1Il11l111II11IIl(
         Illlll1IlII11I1llI1111111.lI1IlllllIIlIlI1IIIIIl11lIl1II(), l1I1IlIlI11III1l111IllI11llIll.IIlllIll111lI1lIlIIll11ll(), var11, var14, var12, var13
      );
   }

   private static void llll11lIIIl1lII() {
      lI1l1l1Il11I1ll.II1Il11l111II11IIl(Illlll1IlII11I1llI1111111.lI1IlllllIIlIlI1IIIIIl11lIl1II(), l1I1IlIlI11III1l111IllI11llIll.IIlllIll111lI1lIlIIll11ll());
   }

   private static void IllI1l1l1(Exception var0) {
      if (!gi) {
         System.err.println("ShaderESP preview render failed");
         var0.printStackTrace();
         gi = true;
      }
   }

   public static void release() {
      tk = false;
      if (gb != null || tb != null || tc != null) {
         l1lll11l1l(gb);
         l1lll11l1l(tb);
         l1lll11l1l(tc);
         gb = null;
         tb = null;
         tc = null;
      }
   }

   private static void lllll1l1I11I1Il1111IIl1I111I(String var0) {
      long var1 = System.currentTimeMillis();
      if (!var0.equals(ti) || var1 - tj >= 2000L) {
         ti = var0;
         tj = var1;
         System.err.println("ShaderESP preview skipped: " + var0);
      }
   }

   private static void II1Il11l111II11IIl(Illlll1IlII11I1llI1111111 var0, String var1, int var2, float var3) {
      var0.II1Il11l111II11IIl(
         var1,
         l1lII1IIl1lllll1II11l11IIl.I1lIlIIIII11IllIl(var2),
         l1lII1IIl1lllll1II11l11IIl.I1IIl1lllI1111I1ll(var2),
         l1lII1IIl1lllll1II11l11IIl.l1II1lIIlII(var2),
         l1lII1IIl1lllll1II11l11IIl.lIlI1I111IIlI11I1I1l(var2) * var3
      );
   }

   private static void II1Il11l111II11IIl(
      Animation var0, II1Il11l111II11IIl.II1Il11l111II11IIl_1 var1, float var2, float var3, float var4, float var5, float var6
   ) {
      II1Il11l111II11IIl(var1);
      RenderState.I11lI1lII1ll1IIlIIllI11l1l111();
      RenderState.I11ll1111lIl11I(false);
      RenderState.lllllll1ll11I();
      RenderState.II1Il11l111II11IIl(SourceFactor.SRC_ALPHA, DestFactor.ONE_MINUS_SRC_ALPHA, SourceFactor.ONE, DestFactor.ONE_MINUS_SRC_ALPHA);
      ShaderESP var7 = ShaderESP.sw;
      tf.IIIl111l1Il111lIlll();
      tf.l1I1IIl111Il1l1l("InSampler", 0);
      tf.l1I1IIl111Il1l1l("GlowSampler", 1);
      tf.l1I1IlllIlI("InSize", tc.textureWidth, tc.textureHeight);
      tf.lIIl11l111lIIl1ll("OutlineWidth", var7.lll1Il1l11ll1l1II111IIlI11());
      tf.lIIl11l111lIIl1ll("GlowStrength", var7.I1Il1lIll1lI1());
      tf.lIIl11l111lIIl1ll("FillOpacity", var7.lll1IIIll1lllIlIl());
      tf.lIIl11l111lIIl1ll("Pulse", var7.llI1lIII1l11Il1I1ll1II());
      RenderState.l1I1IlllIlI(0, tc.getColorAttachmentView());
      RenderState.l1I1IlllIlI(1, gb.getColorAttachmentView());
      IllI1l1l1(var0, var2, var3, var4, var5);
      tf.unbind();
      RenderState.l1IlIl1lIlll11IIlI11I1();
   }

   public static final class II1Il11l111II11IIl_1 {
      private final int tl;
      private final int tn;
      private final int tp;
      private final int tq;
      private static final int __avt = 23070;

      public int I11IIll1l1I1I1Il1I1() {
         return this.tn;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private II1Il11l111II11IIl_1(int var1, int var2, int var3, int var4) {
         this.tl = var1;
         this.tn = var2;
         this.tp = var3;
         this.tq = var4;
      }

      public int IlIl1lll1Il11I1Illll1IIl() {
         return this.tl;
      }

      private static II1Il11l111II11IIl.II1Il11l111II11IIl_1 lllIl1lIIlIII1ll1l11lI() {
         if (__avt == 23070) {
            Framebuffer var0 = IlI1I11I1II111.llI11lIII11Ill1I1lI11();
            return new II1Il11l111II11IIl.II1Il11l111II11IIl_1(0, 0, Math.max(1, var0.textureWidth), Math.max(1, var0.textureHeight));
         } else {
            throw new IllegalStateException();
         }
      }

      public int height() {
         return this.tq;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl_1[" + "x=" + this.tl + ", " + "y=" + this.tn + ", " + "width=" + this.tp + ", " + "height=" + this.tq + "]";
      }

      public int width() {
         return this.tp;
      }
   }

   public static final class l1I1IlllIlI {
      private final boolean tr;
      private final int tt;
      private final int tu;
      private final int tv;
      private final int tw;
      private boolean tx;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private void restore() {
         if (__avt == 23070) {
            if (!this.tx) {
               this.tx = true;
               if (this.tr) {
                  RenderState.Animation(this.tt, this.tu, this.tv, this.tw);
               }
            }
         } else {
            throw new IllegalStateException();
         }
      }

      private l1I1IlllIlI(boolean var1, int var2, int var3, int var4, int var5) {
         this.tr = var1;
         this.tt = var2;
         this.tu = var3;
         this.tv = var4;
         this.tw = var5;
      }

      private static II1Il11l111II11IIl.l1I1IlllIlI l1111lll1111llI1II1l1II() {
         if (__avt == 23070) {
            ScissorState var0 = RenderSystem.getScissorStateForRenderTypeDraws();
            II1Il11l111II11IIl.l1I1IlllIlI var1 = new II1Il11l111II11IIl.l1I1IlllIlI(
               var0.isEnabled(), var0.getX(), var0.getY(), var0.getWidth(), var0.getHeight()
            );
            RenderState.I11lllI1IIl();
            return var1;
         } else {
            throw new IllegalStateException();
         }
      }
   }
}
