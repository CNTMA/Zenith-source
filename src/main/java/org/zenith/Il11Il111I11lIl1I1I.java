package org.zenith;

import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.lang.runtime.ObjectMethods;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.Stack;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.imageio.ImageIO;
import lombok.Generated;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;
import org.apache.commons.lang3.RandomStringUtils;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;
import org.lwjgl.BufferUtils;
import org.zenith.base.font.MsdfRenderer;

public final class Il11Il111I11lIl1I1I implements Globals {
   public static HashMap<Il11Il111I11lIl1I1I.II1Il11l111II11IIl, Il11Il111I11lIl1I1I.l1I1IlllIlI> Qs = new HashMap<>();
   public static HashMap<Integer, Il11Il111I11lIl1I1I.l1I1IlllIlI> Qt = new HashMap<>();
   static final Stack<Il11Il111I11lIl1I1I.lIIl11l111lIIl1ll> Qu = new Stack<>();
   private static final List<Il11Il111I11lIl1I1I.l1lll11l1l> Qv = new ArrayList<>();
   private static final int Qw = 5;
   private static final Set<Il11Il111I11lIl1I1I.II1Il11l111II11IIl> Qx = ConcurrentHashMap.newKeySet();
   private static final ExecutorService Qy = Executors.newSingleThreadExecutor();
   private static final HashMap<Il11Il111I11lIl1I1I.II1Il11l111II11IIl, Il11Il111I11lIl1I1I.II1Il11l111II11IIl> Qz = new HashMap<>();
   private static final int __avt = __aetherealVaultGate();

   public static void II1Il11l111II11IIl(BufferBuilder var0, Matrix4f var1, float var2, float var3, float var4, float var5) {
      var0.vertex(var1, var2, var3, 0.0F);
      var0.vertex(var1, var2, var5, 0.0F);
      var0.vertex(var1, var4, var5, 0.0F);
      var0.vertex(var1, var4, var3, 0.0F);
   }

   public static void lIIIl1ll11ll1IlIII() {
      RenderState.Il1IIlI1II1lIl11();
      RenderState.III11lIlI();
      RenderState.IIlIlll11I1III1IIlIl111111ll(1.0F, 1.0F, 1.0F, 1.0F);
   }

   public static Color II1Il11l111II11IIl(Color var0) {
      float[] var1 = Color.RGBtoHSB(var0.getRed(), var0.getGreen(), var0.getBlue(), null);
      float var2 = 0.84F;
      float var3 = var1[0] - var2;
      return new Color(Color.HSBtoRGB(var3, var1[1], var1[2]));
   }

   public static void II1Il11l111II11IIl(
      BufferBuilder var0,
      MatrixStack var1,
      double var2,
      double var4,
      double var6,
      double var8,
      float var10,
      float var11,
      double var12,
      double var14,
      double var16,
      double var18,
      int var20,
      int var21,
      int var22,
      int var23
   ) {
      double var24 = var2 + var6;
      double var26 = var4 + var8;
      double var28 = 0.0;
      Matrix4f var30 = var1.peek().getPositionMatrix();
      var0.vertex(var30, (float)var2, (float)var26, (float)var28).texture(var10 / (float)var16, (var11 + (float)var14) / (float)var18).color(var20);
      var0.vertex(var30, (float)var24, (float)var26, (float)var28)
         .texture((var10 + (float)var12) / (float)var16, (var11 + (float)var14) / (float)var18)
         .color(var21);
      var0.vertex(var30, (float)var24, (float)var4, (float)var28).texture((var10 + (float)var12) / (float)var16, var11 / (float)var18).color(var22);
      var0.vertex(var30, (float)var2, (float)var4, (float)var28).texture(var10 / (float)var16, (var11 + 0.0F) / (float)var18).color(var23);
   }

   @NotNull
   public static Color II1Il11l111II11IIl(@NotNull Color var0, @NotNull Color var1, float var2, boolean var3) {
      if (!var3) {
         return var2 >= 0.95 ? var1 : var0;
      }

      int var4 = var1.getRed() - var0.getRed();
      int var5 = var1.getGreen() - var0.getGreen();
      int var6 = var1.getBlue() - var0.getBlue();
      int var7 = var1.getAlpha() - var0.getAlpha();
      return new Color(
         IIIlIlI1llI1I11lIlIlllIIII1III(var0.getRed() + (int)(var4 * var2)),
         IIIlIlI1llI1I11lIlIlllIIII1III(var0.getGreen() + (int)(var5 * var2)),
         IIIlIlI1llI1I11lIlIlllIIII1III(var0.getBlue() + (int)(var6 * var2)),
         IIIlIlI1llI1I11lIlIlllIIII1III(var0.getAlpha() + (int)(var7 * var2))
      );
   }

   public static void l1I1IlllIlI(IIlIlIIIIlIII11lllI1IllIll1lII var0, byte[] var1) {
      try {
         ByteBuffer var2 = BufferUtils.createByteBuffer(var1.length).put(var1);
         var2.flip();
         NativeImage var3 = NativeImage.read(var2);
         GC.execute(
            () -> GC.getTextureManager()
               .registerTexture(var0.I1l1ll1II11llIlI1ll1lIl(), new NativeImageBackedTexture(var0.I1l1ll1II11llIlI1ll1lIl()::toString, var3))
         );
      } catch (Exception var4) {
      }
   }

   public static void l1I1IlllIlI(float var0, float var1, float var2, float var3, int var4) {
      Qv.add(
         new Il11Il111I11lIl1I1I.l1lll11l1l(
            var0, var1, var2, var3, l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(var4, RenderState.IllllIIllI111l1lI111IIllI())
         )
      );
   }

   public static float l1I1IlllIlI(float var0, float var1, double var2) {
      return (float)CloudAvatarApi(var0, var1, (float)var2);
   }

   public static Color II1Il11l111II11IIl(int var0, int var1, Color var2, Color var3, boolean var4) {
      int var5 = (int)((System.currentTimeMillis() / var0 + var1) % 360L);
      var5 = (var5 >= 180 ? 360 - var5 : var5) * 2;
      return var4 ? l1I1IlllIlI(var2, var3, var5 / 360.0F) : II1Il11l111II11IIl(var2, var3, var5 / 360.0F);
   }

   public static Color II1Il11l111II11IIl(Color var0, int var1) {
      return new Color(var0.getRed(), var0.getGreen(), var0.getBlue(), MathHelper.clamp(var1, 0, 255));
   }

   public static void II1Il11l111II11IIl(BufferBuilder var0) {
      MsdfRenderer.flushBatch();
      BuiltBuffer var1 = var0.endNullable();
      if (var1 != null) {
         l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var1);
      }
   }

   private static int IIIlIlI1llI1I11lIlIlllIIII1III(int var0) {
      return var0 > 255 ? 255 : Math.max(var0, 0);
   }

   private static int II1Il11l111II11IIl(Il11Il111I11lIl1I1I.II1Il11l111II11IIl var0, Il11Il111I11lIl1I1I.II1Il11l111II11IIl var1) {
      return var0 != null && var1 != null
         ? Math.abs(var0.width() - var1.width())
            + Math.abs(var0.height() - var1.height())
            + Math.abs(var0.llll1lII1IIl1lI1Ill1I1Il11ll1l() - var1.llll1lII1IIl1lI1Ill1I1Il11ll1l())
            + Math.abs(var0.I1II11lll1lIl11Il11l1111I() - var1.I1II11lll1lIl11Il11l1111I())
            + Math.abs(var0.I1lIlII1IIlIlI() - var1.I1lIlII1IIlIlI())
            + Math.abs(var0.lIlII1IIII() - var1.lIlII1IIII())
            + Math.abs(var0.l1IllI11lllII11() - var1.l1IllI11lllII11())
         : Integer.MAX_VALUE;
   }

   public static void II1Il11l111II11IIl(
      BufferBuilder var0,
      MatrixStack var1,
      double var2,
      double var4,
      double var6,
      double var8,
      float var10,
      float var11,
      double var12,
      double var14,
      double var16,
      double var18,
      Color var20,
      Color var21,
      Color var22,
      Color var23
   ) {
      double var24 = var2 + var6;
      double var26 = var4 + var8;
      double var28 = 0.0;
      Matrix4f var30 = var1.peek().getPositionMatrix();
      var0.vertex(var30, (float)var2, (float)var26, (float)var28).texture(var10 / (float)var16, (var11 + (float)var14) / (float)var18).color(var20.getRGB());
      var0.vertex(var30, (float)var24, (float)var26, (float)var28)
         .texture((var10 + (float)var12) / (float)var16, (var11 + (float)var14) / (float)var18)
         .color(var21.getRGB());
      var0.vertex(var30, (float)var24, (float)var4, (float)var28).texture((var10 + (float)var12) / (float)var16, var11 / (float)var18).color(var22.getRGB());
      var0.vertex(var30, (float)var2, (float)var4, (float)var28).texture(var10 / (float)var16, (var11 + 0.0F) / (float)var18).color(var23.getRGB());
   }

   public static int IllI1l1l1(int var0, int var1, double var2) {
      return (int)CloudAvatarApi(var0, var1, (float)var2);
   }

   public static boolean CaptchaLogger(float var0, float var1, float var2) {
      return l1I1IlllIlI(var0, var1, var2, 0.0F, 0.0F, 0.0F) < l1I1IlllIlI(var0, var1, var2, 1.0F, 1.0F, 1.0F);
   }

   public static Color II1Il11l111II11IIl(Color var0, Color var1, double var2, double var4) {
      int var6 = (int)((System.currentTimeMillis() / var2 + var4) % 360.0);
      var6 = (var6 >= 180 ? 360 - var6 : var6) * 2;
      return II1Il11l111II11IIl(var0, var1, var6 / 360.0F);
   }

   private static BufferedImage IllI1l1l1(Il11Il111I11lIl1I1I.II1Il11l111II11IIl var0) {
      BufferedImage var1 = new BufferedImage(var0.width(), var0.height(), 2);
      int[] var2 = new int[var0.width() * var0.height()];
      int var3 = Math.max(1, var0.width() - var0.llll1lII1IIl1lI1Ill1I1Il11ll1l() * 2);
      int var4 = Math.max(1, var0.height() - var0.llll1lII1IIl1lI1Ill1I1Il11ll1l() * 2);
      float var5 = var3 * 0.5F;
      float var6 = var4 * 0.5F;
      float var7 = Math.max(0.0F, var5 - 1.0F);
      float var8 = Math.max(0.0F, var6 - 1.0F);

      for (int var9 = 0; var9 < var0.height(); var9++) {
         float var10 = var9 + 0.5F - var0.llll1lII1IIl1lI1Ill1I1Il11ll1l();

         for (int var11 = 0; var11 < var0.width(); var11++) {
            float var12 = var11 + 0.5F - var0.llll1lII1IIl1lI1Ill1I1Il11ll1l();
            float var13 = var5 - var12;
            float var14 = var6 - var10;
            float var15 = II1Il11l111II11IIl(
               var13, var14, var7, var8, var0.I1II11lll1lIl11Il11l1111I(), var0.l1IllI11lllII11(), var0.I1lIlII1IIlIlI(), var0.lIlII1IIII()
            );
            float var16 = 1.0F - smoothstep(0.0F, 1.0F, var15);
            if (!(var16 <= 0.0F)) {
               int var17 = MathHelper.clamp(Math.round(var16 * 255.0F), 0, 255);
               var2[var9 * var0.width() + var11] = var17 << 24 | 16777215;
            }
         }
      }

      var1.setRGB(0, 0, var0.width(), var0.height(), var2, 0, var0.width());
      return var1;
   }

   private static NativeImage I1lIIII1III1lIlIl1l(BufferedImage var0) {
      int var1 = var0.getWidth();
      int var2 = var0.getHeight();
      int[] var3 = var0.getRGB(0, 0, var1, var2, null, 0, var1);
      NativeImage var4 = new NativeImage(var1, var2, false);

      for (int var5 = 0; var5 < var2; var5++) {
         int var6 = var5 * var1;

         for (int var7 = 0; var7 < var1; var7++) {
            var4.setColorArgb(var7, var5, var3[var6 + var7]);
         }
      }

      return var4;
   }

   public static Color II1Il11l111II11IIl(int var0, int var1, float var2, float var3, float var4) {
      int var5 = (int)((System.currentTimeMillis() / var0 + var1) % 360L);
      float var6 = var5 / 360.0F;
      Color var7 = new Color(Color.HSBtoRGB(var6, var2, var3));
      return new Color(var7.getRed(), var7.getGreen(), var7.getBlue(), Math.max(0, Math.min(255, (int)(var4 * 255.0F))));
   }

   public static void II1Il11l111II11IIl(Matrix4f var0, float var1, float var2, float var3, float var4, int var5) {
      MsdfRenderer.flushBatch();
      RenderState.Il11l1Il11("core/position_tex_color");
      BufferBuilder var6 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
      var6.vertex(var0, var1, var2 + var4, 0.0F).texture(0.0F, 0.0F).color(var5);
      var6.vertex(var0, var1 + var3, var2 + var4, 0.0F).texture(0.0F, 1.0F).color(var5);
      var6.vertex(var0, var1 + var3, var2, 0.0F).texture(1.0F, 1.0F).color(var5);
      var6.vertex(var0, var1, var2, 0.0F).texture(1.0F, 0.0F).color(var5);
      l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var6.end());
   }

   public static void II1Il11l111II11IIl(MatrixStack var0, float var1, float var2, float var3, float var4, int var5, Color var6) {
   }

   public static void II1Il11l111II11IIl(
      MatrixStack var0,
      float var1,
      float var2,
      float var3,
      float var4,
      int var5,
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var6,
      org.zenith.utility.render.display.base.lIIl11l111lIIl1ll var7
   ) {
      II1Il11l111II11IIl(var0.peek().getPositionMatrix(), var1, var2, var3, var4, var5, var6, var7);
   }

   public static void l1lIlIlIIIllllll1II1II1I1() {
      RenderState.lllllll1ll11I();
      RenderState.Il1IIlI1II1lIl11();
      RenderState.IIlIlll11I1III1IIlIl111111ll(1.0F, 1.0F, 1.0F, 1.0F);
   }

   public static void l1I1IlllIlI(Matrix4f var0, BufferBuilder var1, float var2, float var3, float var4, float var5, int var6) {
      var1.vertex(var0, var2, var3 + var5, 0.0F).texture(0.0F, 0.0F).color(var6);
      var1.vertex(var0, var2 + var4, var3 + var5, 0.0F).texture(0.0F, 1.0F).color(var6);
      var1.vertex(var0, var2 + var4, var3, 0.0F).texture(1.0F, 1.0F).color(var6);
      var1.vertex(var0, var2, var3, 0.0F).texture(1.0F, 0.0F).color(var6);
   }

   public static Color l1I1IlllIlI(Color var0, float var1) {
      return new Color(
         Math.max((int)(var0.getRed() * var1), 0), Math.max((int)(var0.getGreen() * var1), 0), Math.max((int)(var0.getBlue() * var1), 0), var0.getAlpha()
      );
   }

   public static void l1lllllIIllll1Il11lIII111() {
      if (__avt == 23070) {
         MsdfRenderer.flushBatch();
         RenderState.I11lllI1IIl();
      } else {
         throw new IllegalStateException();
      }
   }

   public static void IllI1l1l1(DrawContext var0) {
      MatrixStack var1 = l11llIIll11l11I1IIllIll1.l1I1IlllIlI(var0.getMatrices());
      Matrix4f var2 = var1.peek().getPositionMatrix();
      if (!Qv.isEmpty()) {
         MsdfRenderer.flushBatch();
         RenderState.lllllll1ll11I();
         RenderState.Il1IIlI1II1lIl11();
         RenderState.Il11l1Il11("core/position_color");
         BufferBuilder var3 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
         Qv.forEach(var2x -> II1Il11l111II11IIl(var2, var3, var2x.QM, var2x.QN, var2x.QO, var2x.QP, var2x.QQ));
         l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var3.end());
         RenderState.III11lIlI();
         Qv.clear();
      }
   }

   public static void II1Il11l111II11IIl(
      Matrix4f var0,
      float var1,
      float var2,
      float var3,
      float var4,
      int var5,
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var6,
      org.zenith.utility.render.display.base.lIIl11l111lIIl1ll var7
   ) {
      var3 += var5 * 2;
      var4 += var5 * 2;
      var1 -= var5;
      var2 -= var5;
      Il11Il111I11lIl1I1I.II1Il11l111II11IIl var8 = II1Il11l111II11IIl(var3, var4, var5, var6);
      Il11Il111I11lIl1I1I.l1I1IlllIlI var9 = Qs.get(var8);
      Il11Il111I11lIl1I1I.II1Il11l111II11IIl var10 = var8;
      if (var9 == null) {
         var10 = Qz.get(var8);
         if (var10 == null || !Qs.containsKey(var10)) {
            var10 = II1Il11l111II11IIl(var8);
            if (var10 != null) {
               if (Qz.size() > 512) {
                  Qz.clear();
               }

               Qz.put(var8, var10);
            }
         }

         if (var10 != null) {
            var9 = Qs.get(var10);
         }
      }

      if (var9 == null || II1Il11l111II11IIl(var10, var8) >= 5 || var8.QI != var10.QI) {
         l1I1IlllIlI(var8);
      }

      if (var9 != null) {
         var9.reset();
         IlI111l1l1IlllIIl111I1Il1IIl.II1Il11l111II11IIl(var0, var9.QJ.I1l1ll1II11llIlI1ll1lIl(), var1, var2, var3, var4, var7);
      }
   }

   private static float smoothstep(float var0, float var1, float var2) {
      if (var0 == var1) {
         return var2 < var0 ? 0.0F : 1.0F;
      }

      float var3 = MathHelper.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   public static int I1I1lI111lII1(int var0, float var1) {
      var1 = Math.min(1.0F, Math.max(0.0F, var1));
      Color var2 = new Color(var0);
      return new Color(var2.getRed(), var2.getGreen(), var2.getBlue(), (int)(var2.getAlpha() * var1)).getRGB();
   }

   public static void II1Il11l111II11IIl(MatrixStack var0, float var1, float var2, float var3, float var4, float var5, boolean var6, boolean var7, int var8) {
   }

   public static Color IllI1l1l1(boolean var0, int var1) {
      float var2 = var0 ? 3500.0F : 3000.0F;
      float var3 = (float)(System.currentTimeMillis() % (int)var2 + var1);
      if (var3 > var2) {
         var3 -= var2;
      }

      var3 /= var2;
      if (var3 > 0.5F) {
         var3 = 0.5F - (var3 - 0.5F);
      }

      var3 += 0.5F;
      return Color.getHSBColor(var3, 0.4F, 1.0F);
   }

   public static void II1Il11l111II11IIl(MatrixStack var0, float var1, float var2, float var3, Color var4) {
   }

   public static void II1Il11l111II11IIl(Matrix4f var0, BufferBuilder var1, float var2, float var3, float var4, float var5) {
      var1.vertex(var0, var2, var3, 0.0F);
      var1.vertex(var0, var2, var3 + var5, 0.0F);
      var1.vertex(var0, var2 + var4, var3 + var5, 0.0F);
      var1.vertex(var0, var2 + var4, var3, 0.0F);
   }

   public static Color l1I1IlllIlI(Color var0, Color var1, float var2) {
      var2 = Math.min(1.0F, Math.max(0.0F, var2));
      float[] var3 = Color.RGBtoHSB(var0.getRed(), var0.getGreen(), var0.getBlue(), null);
      float[] var4 = Color.RGBtoHSB(var1.getRed(), var1.getGreen(), var1.getBlue(), null);
      Color var5 = Color.getHSBColor(l1I1IlllIlI(var3[0], var4[0], var2), l1I1IlllIlI(var3[1], var4[1], var2), l1I1IlllIlI(var3[2], var4[2], var2));
      return new Color(var5.getRed(), var5.getGreen(), var5.getBlue(), IllI1l1l1(var0.getAlpha(), var1.getAlpha(), var2));
   }

   public static void II1Il11l111II11IIl(Matrix4f var0, BufferBuilder var1, float var2, float var3, float var4, float var5, int var6) {
      var1.vertex(var0, var2, var3, 0.0F).color(var6);
      var1.vertex(var0, var2, var3 + var5, 0.0F).color(var6);
      var1.vertex(var0, var2 + var4, var3 + var5, 0.0F).color(var6);
      var1.vertex(var0, var2 + var4, var3, 0.0F).color(var6);
   }

   private static org.zenith.utility.render.display.base.II1Il11l111II11IIl II1Il11l111II11IIl(
      int var0, int var1, org.zenith.utility.render.display.base.II1Il11l111II11IIl var2
   ) {
      float var3 = Math.max(0.0F, var0 * 0.5F - 1.0F);
      float var4 = Math.max(0.0F, var1 * 0.5F - 1.0F);
      return new org.zenith.utility.render.display.base.II1Il11l111II11IIl(
         SkullItemFilter(var2.I1I1IIIlllI(), var3, var4),
         SkullItemFilter(var2.l11lII1I1II11I1111lIllII1IIIl(), var3, var4),
         SkullItemFilter(var2.IIl11l1lll(), var3, var4),
         SkullItemFilter(var2.llll1III1IIl(), var3, var4)
      );
   }

   public static void l1I1IlllIlI(MatrixStack var0, float var1, float var2, float var3, float var4, float var5, boolean var6, boolean var7, int var8) {
      MsdfRenderer.flushBatch();
      if (var7) {
         II1Il11l111II11IIl(var0, var1 - var3 * var4, var2, var1 + var3 * var4 - (var1 - var3 * var4), var3, 10, II1Il11l111II11IIl(new Color(var8), 140));
      }

      var0.push();
      l1lIlIlIIIllllll1II1II1I1();
      Matrix4f var9 = var0.peek().getPositionMatrix();
      RenderState.Il11l1Il11("core/position_color");
      BufferBuilder var10 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
      var10.vertex(var9, var1, var2, 0.0F).color(var8);
      var10.vertex(var9, var1 - var3 * var4, var2 + var3, 0.0F).color(var8);
      var10.vertex(var9, var1, var2 + var3 - var5, 0.0F).color(var8);
      var10.vertex(var9, var1, var2, 0.0F).color(var8);
      var8 = l1I1IlllIlI(new Color(var8), 0.8F).getRGB();
      var10.vertex(var9, var1, var2, 0.0F).color(var8);
      var10.vertex(var9, var1, var2 + var3 - var5, 0.0F).color(var8);
      var10.vertex(var9, var1 + var3 * var4, var2 + var3, 0.0F).color(var8);
      var10.vertex(var9, var1, var2, 0.0F).color(var8);
      if (var6) {
         var8 = l1I1IlllIlI(new Color(var8), 0.6F).getRGB();
         var10.vertex(var9, var1 - var3 * var4, var2 + var3, 0.0F).color(var8);
         var10.vertex(var9, var1 + var3 * var4, var2 + var3, 0.0F).color(var8);
         var10.vertex(var9, var1, var2 + var3 - var5, 0.0F).color(var8);
         var10.vertex(var9, var1 - var3 * var4, var2 + var3, 0.0F).color(var8);
      }

      l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var10.end());
      lIIIl1ll11ll1IlIII();
      var0.pop();
   }

   public static void II1Il11l111II11IIl(
      MatrixStack var0,
      double var1,
      double var3,
      double var5,
      double var7,
      float var9,
      float var10,
      double var11,
      double var13,
      double var15,
      double var17,
      Color var19,
      Color var20,
      Color var21,
      Color var22
   ) {
      MsdfRenderer.flushBatch();
      RenderState.Il11l1Il11("core/position_tex_color");
      BufferBuilder var23 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
      II1Il11l111II11IIl(var23, var0, var1, var3, var5, var7, var9, var10, var11, var13, var15, var17, var19, var20, var21, var22);
      l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var23.end());
   }

   public static void II1Il11l111II11IIl(float var0, float var1, float var2, float var3, int var4) {
   }

   private int II1Il11l111II11IIl() {
      return 0;
   }

   public static boolean l1I1IlllIlI(double var0, double var2, double var4, double var6, double var8, double var10) {
      return var0 >= var4 && var0 - var8 <= var4 && var2 >= var6 && var2 - var10 <= var6;
   }

   private static float SkullItemFilter(float var0, float var1, float var2) {
      return Math.max(0.0F, Math.min(var0, Math.min(var1, var2)));
   }

   public static void II1Il11l111II11IIl(IIlIlIIIIlIII11lllI1IllIll1lII var0, byte[] var1) {
      try {
         ByteBuffer var2 = BufferUtils.createByteBuffer(var1.length).put(var1);
         var2.flip();
         NativeImageBackedTexture var3 = new NativeImageBackedTexture(var0.I1l1ll1II11llIlI1ll1lIl()::toString, NativeImage.read(var2));
         GC.getTextureManager().registerTexture(var0.I1l1ll1II11llIlI1ll1lIl(), var3);
      } catch (Exception var4) {
      }
   }

   public static Color II1Il11l111II11IIl(Color var0, Color var1, float var2) {
      var2 = Math.min(1.0F, Math.max(0.0F, var2));
      return new Color(
         IllI1l1l1(var0.getRed(), var1.getRed(), var2),
         IllI1l1l1(var0.getGreen(), var1.getGreen(), var2),
         IllI1l1l1(var0.getBlue(), var1.getBlue(), var2),
         IllI1l1l1(var0.getAlpha(), var1.getAlpha(), var2)
      );
   }

   @Generated
   private Il11Il111I11lIl1I1I() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   public static float I1l1llll1llIlIl1II11II(float var0, float var1, float var2) {
      boolean var3 = var0 > var1;
      if (var2 < 0.0F) {
         var2 = 0.0F;
      } else if (var2 > 1.0F) {
         var2 = 1.0F;
      }

      float var4 = Math.max(var0, var1) - Math.min(var0, var1);
      float var5 = var4 * var2;
      return var1 + (var3 ? var5 : -var5);
   }

   public static float l1I1IlllIlI(float var0, float var1, float var2, float var3, float var4, float var5) {
      float var6 = var3 - var0;
      float var7 = var4 - var1;
      float var8 = var5 - var2;
      return (float)Math.sqrt(var6 * var6 + var7 * var7 + var8 * var8);
   }

   public static Color II1Il11l111II11IIl(Color var0, float var1) {
      var1 = Math.min(1.0F, Math.max(0.0F, var1));
      return new Color(var0.getRed(), var0.getGreen(), var0.getBlue(), (int)(var0.getAlpha() * var1));
   }

   public static void II1Il11l111II11IIl(IIlIlIIIIlIII11lllI1IllIll1lII var0, BufferedImage var1) {
      try {
         ByteArrayOutputStream var2 = new ByteArrayOutputStream();
         ImageIO.write(var1, "png", var2);
         byte[] var3 = var2.toByteArray();
         l1I1IlllIlI(var0, var3);
      } catch (Exception var4) {
      }
   }

   public static void II1Il11l111II11IIl(
      MatrixStack var0, double var1, double var3, double var5, double var7, float var9, float var10, double var11, double var13, double var15, double var17
   ) {
      MsdfRenderer.flushBatch();
      double var19 = var1 + var5;
      double var21 = var3 + var7;
      double var23 = 0.0;
      Matrix4f var25 = var0.peek().getPositionMatrix();
      RenderState.Il11l1Il11("core/position_tex_color");
      BufferBuilder var26 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE);
      var26.vertex(var25, (float)var1, (float)var21, (float)var23).texture(var9 / (float)var15, (var10 + (float)var13) / (float)var17);
      var26.vertex(var25, (float)var19, (float)var21, (float)var23).texture((var9 + (float)var11) / (float)var15, (var10 + (float)var13) / (float)var17);
      var26.vertex(var25, (float)var19, (float)var3, (float)var23).texture((var9 + (float)var11) / (float)var15, var10 / (float)var17);
      var26.vertex(var25, (float)var1, (float)var3, (float)var23).texture(var9 / (float)var15, (var10 + 0.0F) / (float)var17);
      l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var26.end());
   }

   private static Il11Il111I11lIl1I1I.II1Il11l111II11IIl II1Il11l111II11IIl(Il11Il111I11lIl1I1I.II1Il11l111II11IIl var0) {
      Il11Il111I11lIl1I1I.II1Il11l111II11IIl var1 = null;
      int var2 = Integer.MAX_VALUE;

      for (Il11Il111I11lIl1I1I.II1Il11l111II11IIl var4 : Qs.keySet()) {
         int var5 = II1Il11l111II11IIl(var4, var0);
         if (var5 < var2) {
            var2 = var5;
            var1 = var4;
         }
      }

      return var1;
   }

   public static void II1Il11l111II11IIl(
      BufferBuilder var0, Matrix4f var1, float var2, float var3, float var4, float var5, Color var6, Color var7, Color var8, Color var9
   ) {
      if (__avt == 23070) {
         var0.vertex(var1, var2, var5, 0.0F).color(var6.getRGB());
         var0.vertex(var1, var4, var5, 0.0F).color(var7.getRGB());
         var0.vertex(var1, var4, var3, 0.0F).color(var8.getRGB());
         var0.vertex(var1, var2, var3, 0.0F).color(var9.getRGB());
      } else {
         throw new IllegalStateException();
      }
   }

   public static double CloudAvatarApi(double var0, double var2, double var4) {
      return var0 + (var2 - var0) * var4;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static boolean l1I1IlllIlI(Color var0) {
      return CaptchaLogger(var0.getRed() / 255.0F, var0.getGreen() / 255.0F, var0.getBlue() / 255.0F);
   }

   public static void II1Il11l111II11IIl(
      MatrixStack var0,
      double var1,
      double var3,
      double var5,
      double var7,
      float var9,
      float var10,
      double var11,
      double var13,
      double var15,
      double var17,
      int var19,
      int var20,
      int var21,
      int var22
   ) {
      MsdfRenderer.flushBatch();
      RenderState.Il11l1Il11("core/position_tex_color");
      BufferBuilder var23 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
      II1Il11l111II11IIl(var23, var0, var1, var3, var5, var7, var9, var10, var11, var13, var15, var17, var19, var20, var21, var22);
      l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var23.end());
   }

   public static Color l1lll11l1l(int var0, float var1, float var2) {
      double var3 = Math.ceil((float)(System.currentTimeMillis() + var0) / 16.0F);
      var3 %= 360.0;
      return Color.getHSBColor((float)(var3 / 360.0), var1, var2);
   }

   public static BufferBuilder l1I1IlllIlI(MatrixStack var0, float var1, float var2, float var3, float var4) {
      l1lIlIlIIIllllll1II1II1I1();
      Matrix4f var5 = var0.peek().getPositionMatrix();
      BufferBuilder var6 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION);
      II1Il11l111II11IIl(var6, var5, var1, var2, var1 + var3, var2 + var4);
      return var6;
   }

   private static float II1Il11l111II11IIl(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      float var8 = var0 > 0.0F ? var4 : var6;
      float var9 = var0 > 0.0F ? var5 : var7;
      float var10 = var1 > 0.0F ? var8 : var9;
      float var11 = Math.abs(var0) - var2 + var10;
      float var12 = Math.abs(var1) - var3 + var10;
      return Math.min(Math.max(var11, var12), 0.0F) + (float)Math.hypot(Math.max(var11, 0.0F), Math.max(var12, 0.0F)) - var10;
   }

   public static Color Il11lIIlI111Il(int var0, int var1) {
      int var2 = (int)((System.currentTimeMillis() / var0 + var1) % 360L);
      int var3;
      return Color.getHSBColor((float)((var3 = var2 % 360) / 360.0) < 0.5 ? -((float)(var3 / 360.0)) : (float)(var3 / 360.0), 0.5F, 1.0F);
   }

   private static Il11Il111I11lIl1I1I.II1Il11l111II11IIl II1Il11l111II11IIl(
      float var0, float var1, int var2, org.zenith.utility.render.display.base.II1Il11l111II11IIl var3
   ) {
      int var4 = Math.max(1, Math.round(var0));
      int var5 = Math.max(1, Math.round(var1));
      int var6 = Math.max(1, var4 - var2 * 2);
      int var7 = Math.max(1, var5 - var2 * 2);
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var8 = II1Il11l111II11IIl(var6, var7, var3);
      return new Il11Il111I11lIl1I1I.II1Il11l111II11IIl(
         var4,
         var5,
         var2,
         Math.round(var8.I1I1IIIlllI()),
         Math.round(var8.l11lII1I1II11I1111lIllII1IIIl()),
         Math.round(var8.IIl11l1lll()),
         Math.round(var8.llll1III1IIl())
      );
   }

   private static void l1I1IlllIlI(Il11Il111I11lIl1I1I.II1Il11l111II11IIl var0) {
      if (!Qs.containsKey(var0) && Qx.add(var0)) {
         Qy.execute(
            () -> {
               NativeImage var1 = null;

               try {
                  BufferedImage var2 = IllI1l1l1(var0);
                  BufferedImage var3 = var0.llll1lII1IIl1lI1Ill1I1Il11ll1l() > 0
                     ? new l1l1lIIlI1l11(var0.llll1lII1IIl1lI1Ill1I1Il11ll1l()).II1Il11l111II11IIl(var2, (BufferedImage)null)
                     : var2;
                  var1 = I1lIIII1III1lIlIl1l(var3);
                  NativeImage var4 = var1;
                  var1 = null;
                  GC.execute(() -> {
                     try {
                        if (!Qs.containsKey(var0)) {
                           Qs.put(var0, new Il11Il111I11lIl1I1I.l1I1IlllIlI(var4));
                        } else {
                           var4.close();
                        }
                     } finally {
                        Qx.remove(var0);
                     }
                  });
               } catch (Exception var5) {
                  if (var1 != null) {
                     var1.close();
                  }

                  Qx.remove(var0);
                  var5.printStackTrace();
               }
            }
         );
      }
   }

   public static final class II1Il11l111II11IIl {
      private final int QB;
      private final int QD;
      private final int QE;
      private final int QF;
      private final int QG;
      private final int QH;
      private final int QI;
      private static final int __avt = 23070;

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "width=" + this.QB + ", " + "height=" + this.QD + ", " + "blurRadius=" + this.QE + ", " + "topLeftRadius=" + this.QF + ", " + "topRightRadius=" + this.QG + ", " + "bottomRightRadius=" + this.QH + ", " + "bottomLeftRadius=" + this.QI + "]";
      }

      public int llll1lII1IIl1lI1Ill1I1Il11ll1l() {
         return this.QE;
      }

      public int I1lIlII1IIlIlI() {
         return this.QG;
      }

      II1Il11l111II11IIl(int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
         this.QB = var1;
         this.QD = var2;
         this.QE = var3;
         this.QF = var4;
         this.QG = var5;
         this.QH = var6;
         this.QI = var7;
      }

      public int I1II11lll1lIl11Il11l1111I() {
         return this.QF;
      }

      public int width() {
         return this.QB;
      }

      public int l1IllI11lllII11() {
         return this.QI;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public int lIlII1IIII() {
         return this.QH;
      }

      public int height() {
         return this.QD;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.QB, this.QD, this.QE, this.QF, this.QG, this.QH, this.QI);
      }
   }

   public static class IllI1l1l1 {
      public final int QL;
      private int QK = 0;
      private static final int __avt = 23070;

      public void reset() {
         if (__avt == 23070) {
            this.QK = 0;
         } else {
            throw new IllegalStateException();
         }
      }

      public boolean l111IIIlIIl1II1I1lIll() {
         if (__avt == 23070) {
            return ++this.QK > 4;
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public IllI1l1l1(int var1) {
         this.QL = var1;
      }
   }

   public static class l1I1IlllIlI {
      public final IIlIlIIIIlIII11lllI1IllIll1lII QJ;
      private int QK = 0;
      private static final int __avt = 23070;

      public l1I1IlllIlI(BufferedImage var1) {
         this.QJ = new IIlIlIIIIlIII11lllI1IllIll1lII("shadow_" + RandomStringUtils.randomAlphanumeric(8));

         try {
            ByteArrayOutputStream var2 = new ByteArrayOutputStream();
            ImageIO.write(var1, "png", var2);
            byte[] var3 = var2.toByteArray();
            ByteBuffer var4 = BufferUtils.createByteBuffer(var3.length).put(var3);
            var4.flip();
            NativeImageBackedTexture var5 = new NativeImageBackedTexture(this.QJ.I1l1ll1II11llIlI1ll1lIl()::toString, NativeImage.read(var4));
            Globals.GC.getTextureManager().registerTexture(this.QJ.I1l1ll1II11llIlI1ll1lIl(), var5);
         } catch (Exception var6) {
            var6.printStackTrace();
         }
      }

      public void I11ll1IlI1I1l1l() {
         Globals.GC.getTextureManager().destroyTexture(this.QJ.I1l1ll1II11llIlI1ll1lIl());
      }

      public boolean l111IIIlIIl1II1I1lIll() {
         if (__avt == 23070) {
            return ++this.QK > 300;
         } else {
            throw new IllegalStateException();
         }
      }

      public l1I1IlllIlI(NativeImage var1) {
         this.QJ = new IIlIlIIIIlIII11lllI1IllIll1lII("shadow_" + RandomStringUtils.randomAlphanumeric(8));

         try {
            NativeImageBackedTexture var2 = new NativeImageBackedTexture(this.QJ.I1l1ll1II11llIlI1ll1lIl()::toString, var1);
            Globals.GC.getTextureManager().registerTexture(this.QJ.I1l1ll1II11llIlI1ll1lIl(), var2);
         } catch (Exception var3) {
            var1.close();
            var3.printStackTrace();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public void reset() {
         if (__avt == 23070) {
            this.QK = 0;
         } else {
            throw new IllegalStateException();
         }
      }
   }

   public static final class l1lll11l1l {
      private final float QM;
      private final float QN;
      private final float QO;
      private final float QP;
      private final int QQ;
      private static final int __avt = 23070;

      public String h1ttti() {
         return null;
      }

      public float height() {
         return this.QP;
      }

      public l1lll11l1l(float var1, float var2, float var3, float var4, int var5) {
         this.QM = var1;
         this.QN = var2;
         this.QO = var3;
         this.QP = var4;
         this.QQ = var5;
      }

      public float WeatherRenderer() {
         return this.QM;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final String toString() {
         return "l1lll11l1l[" + "x=" + this.QM + ", " + "y=" + this.QN + ", " + "width=" + this.QO + ", " + "height=" + this.QP + ", " + "color=" + this.QQ + "]";
      }

      public float WeatherPresets() {
         return this.QN;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.QM, this.QN, this.QO, this.QP, this.QQ);
      }

      public int color() {
         return this.QQ;
      }

      public float width() {
         return this.QO;
      }
   }

   public static final class lIIl11l111lIIl1ll {
      private final float QR;
      private final float QT;
      private final float QU;
      private final float QV;
      private static final int __avt = 23070;

      public lIIl11l111lIIl1ll(float var1, float var2, float var3, float var4) {
         this.QR = var1;
         this.QT = var2;
         this.QU = var3;
         this.QV = var4;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public float Ill1IIIlIIIIllIlIIl() {
         return this.QV;
      }

      public float WeatherPresets() {
         return this.QT;
      }

      public boolean contains(double var1, double var3) {
         if (__avt != 23070) {
            throw new IllegalStateException();
         } else {
            return var1 >= this.QR && var1 <= this.QU && var3 >= this.QT && var3 <= this.QV;
         }
      }

      public float WeatherRenderer() {
         return this.QR;
      }

      @Override
      public final String toString() {
         return "lIIl11l111lIIl1ll[" + "x=" + this.QR + ", " + "y=" + this.QT + ", " + "x1=" + this.QU + ", " + "y1=" + this.QV + "]";
      }

      public float I1I1I1I11111llII11111IIlI1l1I() {
         return this.QU;
      }
   }
}
