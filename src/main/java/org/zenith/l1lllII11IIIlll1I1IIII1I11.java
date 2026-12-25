package org.zenith;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.shaders.ShaderType;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.lang.runtime.ObjectMethods;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;

public final class l1lllII11IIIlll1I1IIII1I11 {
   public static final String YS = "core/position_color";
   public static final String YT = "core/position_tex_color";
   public static final String YU = "core/rendertype_lines";
   private static final Map<l1lllII11IIIlll1I1IIII1I11.II1Il11l111II11IIl, RenderPipeline> YV = new ConcurrentHashMap<>();
   private static final String[] YW = new String[]{"Sampler0"};
   private static final String[] YX = new String[0];
   private static final String YZ = "Sampler0";
   private static final String Za = "";
   static final String[] Zb = new String[]{"Sampler0", "Sampler1", "Sampler2", "Sampler3", "Sampler4", "Sampler5", "Sampler6", "Sampler7"};
   private static final int __avt = __aetherealVaultGate();

   private l1lllII11IIIlll1I1IIII1I11() {
   }

   private static boolean II1Il11l111II11IIl(Identifier var0, String var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      return var2 != null && var2.getResourceManager() != null
         ? var2.getResourceManager().getResource(Identifier.of(var0.getNamespace(), "shaders/" + var0.getPath() + var1)).isPresent()
         : false;
   }

   private static boolean l1I1IlllIlI(VertexFormat var0) {
      return var0 == VertexFormats.POSITION_TEXTURE_COLOR || var0 == VertexFormats.POSITION_TEXTURE || var0 == VertexFormats.POSITION_TEXTURE_COLOR_LIGHT;
   }

   public static String[] II1Il11l111II11IIl(VertexFormat var0) {
      return l1I1IlllIlI(var0) ? new String[]{"Sampler0"} : new String[0];
   }

   @Nullable
   public static RenderPipeline II1Il11l111II11IIl(
      Identifier var0, VertexFormat var1, DrawMode var2, RenderState.l1I1IlllIlI var3, String[] var4, boolean var5
   ) {
      return II1Il11l111II11IIl(var0, var0.toString(), String.join(",", var4), var1, var2, var3, var4, var5);
   }

   public static boolean II1Il11l111II11IIl_R1(VertexFormat var0) {
      return false;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static void invalidate() {
      YV.clear();
   }

   private static String II1Il11l111II11IIl(Identifier var0, ShaderType var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2 != null && var2.getShaderLoader() != null) {
         String var3 = var2.getShaderLoader().getSource(var0, var1);
         return var3 == null ? "" : var3;
      } else {
         return "";
      }
   }

   private static RenderPipeline II1Il11l111II11IIl(l1lllII11IIIlll1I1IIII1I11.II1Il11l111II11IIl var0, String[] var1, Identifier var2, boolean var3) {
      Identifier var4;
      Identifier var5;
      if (var2 != null) {
         String var6 = var2.getPath();
         int var7 = var6.lastIndexOf(47);
         var6 = var7 < 0 ? var6 : var6.substring(0, var7);
         var5 = Identifier.of(var2.getNamespace(), var6 + "/fragment");
         Identifier var8 = Identifier.of(var2.getNamespace(), var6 + "/vertex");
         boolean var9 = var0.IlIllllI1().contains(VertexFormatElement.UV0);
         var4 = II1Il11l111II11IIl(var8, ".vsh") ? var8 : Identifier.of(var2.getNamespace(), "core/" + (var9 ? "position_texture_color" : "position_color"));
      } else {
         var4 = Identifier.ofVanilla(var0.I1l1IIlI11I1I111111I1());
         var5 = var4;
      }

      Builder var12 = RenderPipeline.builder(new Snippet[0])
         .withLocation(Identifier.of("zenith", II1Il11l111II11IIl(var0)))
         .withVertexShader(var4)
         .withFragmentShader(var5)
         .withVertexFormat(var0.IlIllllI1(), var0.IIlI1l1I1l1lI())
         .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
         .withUniform("Projection", UniformType.UNIFORM_BUFFER)
         .withCull(var0.II11llIllIIll1111111lII1l1Il().lll11l11I11llIII1lllI1l111lll())
         .withDepthTestFunction(var0.II11llIllIIll1111111lII1l1Il().I1IIlIl11II1ll11())
         .withDepthWrite(var0.II11llIllIIll1111111lII1l1Il().llII111IIII1l1lII1l1IllI1Ill1());

      for (String var10 : var1) {
         var12.withSampler(var10);
      }

      if (II1Il11l111II11IIl(var4, var5, "minecraft:fog.glsl")) {
         var12.withUniform("Fog", UniformType.UNIFORM_BUFFER);
      }

      if (II1Il11l111II11IIl(var4, var5, "minecraft:light.glsl")) {
         var12.withUniform("Lighting", UniformType.UNIFORM_BUFFER);
      }

      if (var3) {
         var12.withUniform("ZenithData", UniformType.UNIFORM_BUFFER);
      }

      BlendFunction var14 = var0.II11llIllIIll1111111lII1l1Il().ll11II11I1();
      if (var14 != null) {
         var12.withBlend(var14);
      } else {
         var12.withoutBlend();
      }

      return var12.build();
   }

   @Nullable
   public static RenderPipeline II1Il11l111II11IIl(
      Identifier var0, String var1, String var2, VertexFormat var3, DrawMode var4, RenderState.l1I1IlllIlI var5, String[] var6, boolean var7
   ) {
      l1lllII11IIIlll1I1IIII1I11.II1Il11l111II11IIl var8 = new l1lllII11IIIlll1I1IIII1I11.II1Il11l111II11IIl(var1, var3, var4, var5, var2, var7);
      RenderPipeline var9 = YV.get(var8);
      if (var9 != null) {
         return var9;
      }

      if (!I1I1lI111lII1(var0)) {
         return null;
      }

      RenderPipeline var10 = II1Il11l111II11IIl(var8, var6, var0, var7);
      YV.put(var8, var10);
      return var10;
   }

   public static RenderPipeline II1Il11l111II11IIl(String var0, VertexFormat var1, DrawMode var2, RenderState.l1I1IlllIlI var3, String[] var4) {
      if (__avt == 23070) {
         return II1Il11l111II11IIl(var0, var1, var2, var3, var4, String.join(",", var4));
      } else {
         throw new IllegalStateException();
      }
   }

   public static String II1Il11l111II11IIl(VertexFormat var0, DrawMode var1) {
      if (var1 == DrawMode.LINES || var1 == DrawMode.DEBUG_LINE_STRIP) {
         return var0 == VertexFormats.POSITION_COLOR_NORMAL_LINE_WIDTH ? "core/rendertype_lines" : "core/position_color";
      } else {
         return var0 != VertexFormats.POSITION_TEXTURE_COLOR && var0 != VertexFormats.POSITION_TEXTURE ? "core/position_color" : "core/position_tex_color";
      }
   }

   public static RenderPipeline II1Il11l111II11IIl(String var0, VertexFormat var1, DrawMode var2, RenderState.l1I1IlllIlI var3) {
      if (__avt == 23070) {
         boolean var4 = l1I1IlllIlI(var1);
         return II1Il11l111II11IIl(var0, var1, var2, var3, var4 ? YW : YX, var4 ? "Sampler0" : "");
      } else {
         throw new IllegalStateException();
      }
   }

   private static boolean II1Il11l111II11IIl(Identifier var0, Identifier var1, String var2) {
      return II1Il11l111II11IIl(var0, ShaderType.VERTEX).contains(var2) || II1Il11l111II11IIl(var1, ShaderType.FRAGMENT).contains(var2);
   }

   private static String II1Il11l111II11IIl(l1lllII11IIIlll1I1IIII1I11.II1Il11l111II11IIl var0) {
      String var1 = var0.I1l1IIlI11I1I111111I1().replace(':', '_').replace('/', '_').toLowerCase(Locale.ROOT);
      return "pipeline/" + var1 + "_" + Integer.toHexString(var0.hashCode() & 2147483647);
   }

   public static boolean I1I1lI111lII1(Identifier var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1 != null && var1.getShaderLoader() != null) {
         String var2 = var0.getPath();
         int var3 = var2.lastIndexOf(47);
         var2 = var3 < 0 ? var2 : var2.substring(0, var3);
         Identifier var4 = Identifier.of(var0.getNamespace(), var2 + "/fragment");
         return var1.getShaderLoader().getSource(var4, ShaderType.FRAGMENT) != null;
      } else {
         return false;
      }
   }

   private static RenderPipeline II1Il11l111II11IIl(String var0, VertexFormat var1, DrawMode var2, RenderState.l1I1IlllIlI var3, String[] var4, String var5) {
      l1lllII11IIIlll1I1IIII1I11.II1Il11l111II11IIl var6 = new l1lllII11IIIlll1I1IIII1I11.II1Il11l111II11IIl(var0, var1, var2, var3, var5, false);
      RenderPipeline var7 = YV.get(var6);
      return var7 != null ? var7 : YV.computeIfAbsent(var6, var1x -> II1Il11l111II11IIl(var1x, var4, null, false));
   }

   public static final class II1Il11l111II11IIl {
      private final String Zc;
      private final VertexFormat Zd;
      private final DrawMode Ze;
      private final RenderState.l1I1IlllIlI Zf;
      private final String Zg;
      private final boolean Zh;
      private static final int __avt = 23070;

      private II1Il11l111II11IIl(String var1, VertexFormat var2, DrawMode var3, RenderState.l1I1IlllIlI var4, String var5, boolean var6) {
         this.Zc = var1;
         this.Zd = var2;
         this.Ze = var3;
         this.Zf = var4;
         this.Zg = var5;
         this.Zh = var6;
      }

      public boolean llIIIll11lIl1I() {
         return this.Zh;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.Zc, this.Zd, this.Ze, this.Zf, this.Zg, this.Zh);
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public RenderState.l1I1IlllIlI II11llIllIIll1111111lII1l1Il() {
         return this.Zf;
      }

      public String I1lIlIl111IIIIlIl1II11lll() {
         return this.Zg;
      }

      public VertexFormat IlIllllI1() {
         return this.Zd;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "shader=" + this.Zc + ", " + "format=" + this.Zd + ", " + "mode=" + this.Ze + ", " + "state=" + this.Zf + ", " + "samplers=" + this.Zg + ", " + "params=" + this.Zh + "]";
      }

      public String I1l1IIlI11I1I111111I1() {
         return this.Zc;
      }

      public DrawMode IIlI1l1I1l1lI() {
         return this.Ze;
      }
   }
}
