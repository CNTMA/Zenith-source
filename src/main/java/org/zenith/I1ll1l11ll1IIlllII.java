package org.zenith;

import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.SourceFactor;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import com.mojang.brigadier.context.CommandContext;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Quaternionf;

public class I1ll1l11ll1IIlllII {
   private static final MinecraftClient Ju = MinecraftClient.getInstance();
   private static double Jv;
   private static double Jw;
   private static double Jx;
   private static final Quaternionf Jy = new Quaternionf();
   private static final Quaternionf Jz = new Quaternionf();
   private static final MatrixStack JA = new MatrixStack();
   private static final Map<String, List<l1lIlI11ll11l111>> JB = new HashMap<>();
   private static final int __avt = __aetherealVaultGate();

   private static int II1Il11l111II11IIl(CommandContext var0) {
      return 0;
   }

   public static void II1Il11l111II11IIl(Camera var0) {
      if (__avt == 23070) {
         Vec3d var1 = var0.getCameraPos();
         Jv = var1.x;
         Jw = var1.y;
         Jx = var1.z;
         float var2 = var0.getPitch();
         float var3 = var0.getYaw();
         Jy.identity();
         Jy.rotateX((float)Math.toRadians(var2));
         Jy.rotateY((float)Math.toRadians(var3 + 180.0F));
         Jz.identity();
         Jz.rotateY((float)Math.toRadians(-var3));
         Jz.rotateX((float)Math.toRadians(var2));
      } else {
         throw new IllegalStateException();
      }
   }

   public static void l1I1IlllIlI(MatrixStack var0, List<Il11I1IIII1l1lIlI1> var1, float var2, float var3) {
      if (!var1.isEmpty()) {
         IIIlllIIlIll1lI11I1lllll1();
         Tessellator var4 = Tessellator.getInstance();
         RenderState.II1Il11l111II11IIl(0, Illl1llIIIl1lI11Ill.II1Il11l111II11IIl.JH.I1lllIlIlI1().get());
         BufferBuilder var5 = var4.begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);

         for (Il11I1IIII1l1lIlI1 var7 : var1) {
            if (!var7.ll11I11l11I1IlllI1I1()) {
               Vec3d var8 = var7.IlI11lIlIII1I1II().lerp(var7.l111Illlll11I1IIIl(), var2);
               float var9 = var7.IlllIl1IIII(var2);
               if (!(var9 < 0.005F)) {
                  II1Il11l111II11IIl(var5, var8, var7.l1I1lII1llI1Il1I11lII1lll(var2), var9 * 0.22F, var7.lI11lIl11Il11111llll(), 0.0F);
                  II1Il11l111II11IIl(var5, var8, var7.ll1lI1l111lllllI1(var2), var9 * 0.48F, var7.lI11lIl11Il11111llll(), 0.0F);
                  Vec3d var10 = var7.I1l1IIIlllII();
                  double var11 = var10.length();
                  if (!(var11 <= 5.0E-4)) {
                     Vec3d var13 = var10.normalize();
                     float var14 = var7.I1I11llII1ll11lII1ll1IllIl111(var3);
                     byte var15 = 16;

                     for (int var16 = 1; var16 <= var15; var16++) {
                        float var17 = (float)var16 / var15;
                        float var18 = var9 * (float)Math.pow(1.0F - var17, 1.45F) * 0.42F;
                        if (!(var18 < 0.01F)) {
                           Vec3d var19 = var8.subtract(var13.multiply(var17 * var14));
                           float var20 = var7.ll1lI1l111lllllI1(var2) * (1.0F - var17 * 0.72F);
                           II1Il11l111II11IIl(var5, var19, var20, var18, var7.lI11lIl11Il11111llll(), 0.0F);
                        }
                     }
                  }
               }
            }
         }

         Il11Il111I11lIl1I1I.II1Il11l111II11IIl(var5);
         RenderState.II1Il11l111II11IIl(0, Illl1llIIIl1lI11Ill.II1Il11l111II11IIl.JI.I1lllIlIlI1().get());
         BufferBuilder var21 = var4.begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);

         for (Il11I1IIII1l1lIlI1 var23 : var1) {
            if (!var23.ll11I11l11I1IlllI1I1()) {
               Vec3d var24 = var23.IlI11lIlIII1I1II().lerp(var23.l111Illlll11I1IIIl(), var2);
               float var25 = var23.IlllIl1IIII(var2);
               if (!(var25 < 0.005F)) {
                  II1Il11l111II11IIl(
                     var21,
                     var24,
                     var23.I1IIlll1lIlI11lll11l11lI1l(var2),
                     var25,
                     var23.lI11lIl11Il11111llll().III1lII1lI1llIlllIl11lI1I1I1l1(0.35F),
                     var23.l1llIl1I11ll11l()
                  );
               }
            }
         }

         Il11Il111I11lIl1I1I.II1Il11l111II11IIl(var21);
         lIIllI11l1llI1I1IlII1l1I();
      }
   }

   private static void IIIlllIIlIll1lI11I1lllll1() {
      RenderState.lllllll1ll11I();
      RenderState.II1Il11l111II11IIl(SourceFactor.SRC_ALPHA, DestFactor.ONE);
      RenderState.II1Il1ll1I1I11I1IIl1I();
      RenderState.I11ll1111lIl11I(false);
      RenderState.Il11l1Il11("core/position_tex_color");
   }

   private static void lIIllI11l1llI1I1IlII1l1I() {
      RenderState.I11ll1111lIl11I(true);
      RenderState.III11lIlI();
      RenderState.Il1IIlI1II1lIl11();
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static void II1Il11l111II11IIl(BufferBuilder var0, Vec3d var1, float var2, float var3, Color var4, float var5) {
      if (!(var3 < 0.001F)) {
         float var6 = (float)(var1.x - Jv);
         float var7 = (float)(var1.y - Jw);
         float var8 = (float)(var1.z - Jx);
         int var9 = (int)(var3 * var4.I1I111Il11l11lIlIll11I11l()) << 24
            | var4.ll1Il1I111I1II11l1() << 16
            | var4.I11l1III1l11l1llII() << 8
            | var4.l111lIlll1l();
         float var10 = var2 / 2.0F;
         JA.push();
         JA.multiply(Jy);
         JA.translate(var6, var7, var8);
         JA.multiply(Jz);
         if (var5 != 0.0F) {
            JA.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var5));
         }

         Matrix4f var11 = JA.peek().getPositionMatrix();
         var0.vertex(var11, var10, -var10, 0.0F).texture(0.0F, 1.0F).color(var9);
         var0.vertex(var11, -var10, -var10, 0.0F).texture(1.0F, 1.0F).color(var9);
         var0.vertex(var11, -var10, var10, 0.0F).texture(1.0F, 0.0F).color(var9);
         var0.vertex(var11, var10, var10, 0.0F).texture(0.0F, 0.0F).color(var9);
         JA.pop();
      }
   }

   public static void II1Il11l111II11IIl(MatrixStack var0, Vec3d var1, Vec3d var2, float var3, float var4, Color var5, float var6) {
      IIIlllIIlIll1lI11I1lllll1();
      RenderState.II1Il11l111II11IIl(0, Illl1llIIIl1lI11Ill.II1Il11l111II11IIl.JG.I1lllIlIlI1().get());
      Tessellator var7 = Tessellator.getInstance();
      BufferBuilder var8 = var7.begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
      double var9 = var2.length();
      Vec3d var11 = var9 > 0.001 ? var2.normalize() : new Vec3d(0.0, 0.0, -1.0);
      byte var12 = 60;
      boolean var13 = false;

      for (int var14 = 0; var14 < var12; var14++) {
         float var15 = (float)var14 / var12;
         float var16 = var4 * (1.0F - var15 * 0.7F) * 2.0F;
         float var17 = (float)Math.pow(1.0F - var15, 0.5) * 0.9F;
         if (!(var17 < 0.01F) && !(var16 < 0.01F)) {
            Vec3d var18 = var1.subtract(var11.multiply(var15 * var3));
            II1Il11l111II11IIl(var8, var18, var16 * 1.8F, var17 * 0.4F, var5);
            II1Il11l111II11IIl(var8, var18, var16, var17, var5);
            var13 = true;
         }
      }

      if (var13) {
         l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var8.end());
      }

      lIIllI11l1llI1I1IlII1l1I();
   }

   private static void II1Il11l111II11IIl(BufferBuilder var0, l1lIlI11ll11l111 var1, float var2) {
      Vec3d var3 = var1.IlI11lIlIII1I1II().lerp(var1.l111Illlll11I1IIIl(), var2);
      float var4 = (float)(var3.x - Jv);
      float var5 = (float)(var3.y - Jw);
      float var6 = (float)(var3.z - Jx);
      float var7 = var1.IlllIl1IIII(var2);
      if (!(var7 < 0.001F)) {
         float var8 = var1.getSize();
         Color var9 = var1.lI11lIl11Il11111llll();
         int var10 = (int)(var7 * var9.I1I111Il11l11lIlIll11I11l()) << 24
            | var9.ll1Il1I111I1II11l1() << 16
            | var9.I11l1III1l11l1llII() << 8
            | var9.l111lIlll1l();
         JA.push();
         JA.multiply(Jy);
         JA.translate(var4, var5, var6);
         JA.multiply(Jz);
         float var11 = var1.l1llIl1I11ll11l();
         if (var11 != 0.0F) {
            JA.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var11));
         }

         Matrix4f var12 = JA.peek().getPositionMatrix();
         var0.vertex(var12, 0.0F, -var8, 0.0F).texture(0.0F, 1.0F).color(var10);
         var0.vertex(var12, -var8, -var8, 0.0F).texture(1.0F, 1.0F).color(var10);
         var0.vertex(var12, -var8, 0.0F, 0.0F).texture(1.0F, 0.0F).color(var10);
         var0.vertex(var12, 0.0F, 0.0F, 0.0F).texture(0.0F, 0.0F).color(var10);
         JA.pop();
      }
   }

   @SafeVarargs
   public static void II1Il11l111II11IIl(MatrixStack var0, float var1, List<? extends l1lIlI11ll11l111>... var2) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      JB.clear();
      int var3 = 0;

      for (List var7 : var2) {
         if (var7 != null) {
            for (l1lIlI11ll11l111 var9 : var7) {
               if (!var9.ll11I11l11I1IlllI1I1()) {
                  JB.computeIfAbsent(var9.I1llI1I1lI1I111l11lI1l(), var0x -> new ArrayList<>()).add(var9);
                  var3++;
               }
            }
         }
      }

      if (var3 != 0) {
         IIIlllIIlIll1lI11I1lllll1();
         Tessellator var13 = Tessellator.getInstance();

         for (Entry var15 : JB.entrySet()) {
            Identifier var16 = Illl1llIIIl1lI11Ill.ll1IIIII1I11l11((String)var15.getKey());
            if (var16 != null) {
               RenderState.II1Il11l111II11IIl(0, var16);
               List var17 = (List)var15.getValue();
               BufferBuilder var18 = var13.begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
               boolean var10 = false;

               for (l1lIlI11ll11l111 var12 : var17) {
                  if (var12.IlllIl1IIII(var1) >= 0.001F) {
                     II1Il11l111II11IIl(var18, var12, var1);
                     var10 = true;
                  }
               }

               if (var10) {
                  l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var18.end());
               }

               var17.clear();
            }
         }

         JB.clear();
         lIIllI11l1llI1I1IlII1l1I();
      }
   }

   private static void II1Il11l111II11IIl(BufferBuilder var0, Vec3d var1, float var2, float var3, Color var4) {
      II1Il11l111II11IIl(var0, var1, var2, var3, var4, 0.0F);
   }

   public static void II1Il11l111II11IIl(MatrixStack var0, List<IlIl1II1ll11> var1, float var2, float var3) {
      if (!var1.isEmpty()) {
         IIIlllIIlIll1lI11I1lllll1();
         RenderState.II1Il11l111II11IIl(0, Illl1llIIIl1lI11Ill.II1Il11l111II11IIl.JG.I1lllIlIlI1().get());
         Tessellator var4 = Tessellator.getInstance();
         BufferBuilder var5 = var4.begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
         float var6 = var3 + 2.5F;
         boolean var7 = false;

         for (IlIl1II1ll11 var9 : var1) {
            Vec3d var10 = var9.IlI11lIlIII1I1II().lerp(var9.l111Illlll11I1IIIl(), var2);
            Vec3d var11 = var9.I1l1IIIlllII();
            double var12 = var11.length();
            float var14 = 1.0F - (float)var9.IllII1IllIllIlIlI1() / var9.ll111l1III1();
            float var15 = Math.min(var14 / 0.15F, 1.0F);
            float var16 = var14 > 0.8F ? 1.0F - (var14 - 0.8F) / 0.2F : 1.0F;
            float var17 = var15 * var16;
            Vec3d var18 = var12 > 0.001 ? var11.normalize() : new Vec3d(0.0, 1.0, 0.0);
            float var19 = (float)Math.min(var12 / 0.2, 1.0);
            float var20 = Math.max(var19 * var17, 0.1F);
            byte var21 = 80;

            for (int var22 = 0; var22 < var21; var22++) {
               float var23 = (float)var22 / var21;
               if (!(var23 >= var20)) {
                  float var24 = var23 / var20;
                  float var25 = var9.getSize() * (1.0F - var24 * 0.5F) * 2.0F * var17;
                  float var26 = (float)Math.pow(1.0F - var24, 0.4) * var9.IlllIl1IIII(var2) * var17 * 0.8F;
                  if (!(var26 < 0.01F)) {
                     Vec3d var27 = var10.subtract(var18.multiply(var24 * var20 * var6));
                     float var28 = (float)Math.pow(1.0F - var24, 1.2) * var17;
                     float var29 = var25 * (1.8F + var28 * 0.8F);
                     float var30 = var26 * 0.5F * var28;
                     if (var30 > 0.01F) {
                        II1Il11l111II11IIl(var5, var27, var29, var30, var9.lI11lIl11Il11111llll());
                        var7 = true;
                     }

                     II1Il11l111II11IIl(var5, var27, var25, var26, var9.lI11lIl11Il11111llll());
                     var7 = true;
                  }
               }
            }
         }

         if (var7) {
            l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var5.end());
         }

         lIIllI11l1llI1I1IlII1l1I();
      }
   }
}
