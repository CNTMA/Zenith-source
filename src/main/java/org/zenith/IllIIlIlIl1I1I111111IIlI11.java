package org.zenith;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.shaders.ShaderType;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import com.mojang.logging.LogUtils;
import java.io.BufferedReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.StringTokenizer;
import java.util.Map.Entry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.DynamicUniformStorage;
import net.minecraft.resource.Resource;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;

public abstract class IllIIlIlIl1I1I111111IIlI11 {
   private static final Map<String, Integer> Zq = Map.of("float", 1, "int", 1, "vec2", 2, "ivec2", 2, "vec3", 3, "ivec3", 3, "vec4", 4, "ivec4", 4, "mat4", 16);
   private static final Set<String> Zr = Set.of("ModelViewMat", "ProjMat", "ColorModulator", "TextureMat", "ModelOffset");
   private final Identifier Zs;
   private final VertexFormat Zt;
   private final Map<String, float[]> Zu = new HashMap<>();
   private final Map<String, IlI1Il1I11> Zv = new HashMap<>();
   private final String[] Zw;
   private Map<String, Integer> Zx = new LinkedHashMap<>();
   private boolean Zy;
   private final Set<String> Zz = new HashSet<>();
   private int[] ZA = new int[0];
   private int[] ZB = new int[0];
   private float[][] ZC = new float[0][];
   private Map<String, Integer> ZD = new HashMap<>();
   private float[] ZE = new float[0];
   private int ZF;
   @Nullable
   private II1I1Il1II1llIIIlIl11lll.II1Il11l111II11IIl ZG;
   private int ZH = -1;
   private final String ZI;
   private String ZJ;
   @Nullable
   private DynamicUniformStorage<II1I1Il1II1llIIIlIl11lll.II1Il11l111II11IIl> ZK;
   private int ZL;
   @Nullable
   private String[] ZM;
   @Nullable
   public String ZN;
   private static final int __avt = __aetherealVaultGate();

   public IlI1Il1I11 lI11llll1I11II1(String var1) {
      return this.Zv.computeIfAbsent(var1, var1x -> new IlI1Il1I11(this, var1x));
   }

   public VertexFormat lIlI1lI11l111() {
      if (__avt == 23070) {
         return this.Zt;
      } else {
         throw new IllegalStateException();
      }
   }

   private void II11ll1l1Il111lIllIlIl11111() {
      for (String var2 : this.Zu.keySet()) {
         if (!this.Zx.containsKey(var2) && this.Zz.add(var2)) {
            LogUtils.getLogger().warn("Zenith: в блоке {} шейдера {} нет поля {} — значение никуда не попадёт", new Object[]{"ZenithData", this.Zs, var2});
         }
      }
   }

   private static Map<String, Integer> l1IIl11lI(String var0, Map<String, Integer> var1) {
      LinkedHashMap var2 = new LinkedHashMap();

      for (Entry var4 : var1.entrySet()) {
         String var5 = (String)var4.getKey();

         for (String var7 : var0.lines().toList()) {
            String var8 = var7.trim();
            if (var8.startsWith("#define ")) {
               StringTokenizer var9 = new StringTokenizer(var8);
               var9.nextToken();
               if (var9.countTokens() >= 2) {
                  String var10 = var9.nextToken();
                  String var11 = var9.nextToken();
                  if (var11.equals(var5 + ".xyz") || var11.equals(var5 + ".rgb")) {
                     var5 = var10;
                     break;
                  }
               }
            }
         }

         var2.put(var5, (Integer)var4.getValue());
      }

      return var2;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Nullable
   private String II1Il11l111II11IIl(MinecraftClient var1, String var2, ShaderType var3) {
      String var4 = this.Zs.getPath();
      int var5 = var4.lastIndexOf(47);
      String var6 = var5 < 0 ? var4 : var4.substring(0, var5);
      return var1.getShaderLoader().getSource(Identifier.of(this.Zs.getNamespace(), var6 + "/" + var2), var3);
   }

   @Nullable
   public GpuBufferSlice ll11IllllI1I1I1I1IIIlIl1Il() {
      this.I1llllI111ll11IllIII11();
      if (this.Zx.isEmpty()) {
         return null;
      }

      if (this.Zu.size() != this.ZH) {
         this.II11ll1l1Il111lIllIlIl11111();
         this.ZH = this.Zu.size();
      }

      int[] var1 = this.ZA;
      float[] var2 = this.ZE;

      for (int var3 = 0; var3 < var1.length; var3++) {
         float[] var4 = this.ZC[var3];
         int var5 = var1[var3];
         int var6 = this.ZB[var3];
         int var7 = var4 == null ? 0 : Math.min(var4.length, var5);
         if (var7 > 0) {
            System.arraycopy(var4, 0, var2, var6, var7);
         }

         for (int var8 = var7; var8 < var5; var8++) {
            var2[var6 + var8] = 0.0F;
         }
      }

      II1I1Il1II1llIIIlIl11lll.II1Il11l111II11IIl var9 = this.ZG;
      if (var9 == null || !var9.II1Il11l111II11IIl(var1, var2)) {
         var9 = new II1I1Il1II1llIIIlIl11lll.II1Il11l111II11IIl((float[])var2.clone(), var1);
         this.ZG = var9;
      }

      return this.II1lI111l1ll1l1l1lIl().write(var9);
   }

   public Identifier llIl1Ill1IIII() {
      if (__avt == 23070) {
         return this.Zs;
      } else {
         throw new IllegalStateException();
      }
   }

   private static Map<String, Integer> l11I1lIll1III(@Nullable String var0) {
      LinkedHashMap var1 = new LinkedHashMap();
      if (var0 == null) {
         return var1;
      }

      int var2 = var0.indexOf("uniform ZenithData");
      if (var2 < 0) {
         return var1;
      }

      int var3 = var0.indexOf(123, var2);
      int var4 = var0.indexOf(125, var3);
      if (var3 >= 0 && var4 >= 0) {
         for (String var8 : var0.substring(var3 + 1, var4).split(";")) {
            ArrayList var9 = new ArrayList();
            StringTokenizer var10 = new StringTokenizer(var8);

            while (var10.hasMoreTokens()) {
               var9.add(var10.nextToken());
            }

            if (var9.size() >= 2) {
               Integer var11 = Zq.get(var9.get(var9.size() - 2));
               if (var11 != null) {
                  var1.put((String)var9.get(var9.size() - 1), var11);
               }
            }
         }

         return l1IIl11lI(var0, var1);
      } else {
         return var1;
      }
   }

   private DynamicUniformStorage<II1I1Il1II1llIIIlIl11lll.II1Il11l111II11IIl> II1lI111l1ll1l1l1lIl() {
      int var1 = this.ZF;
      if (this.ZK == null || this.ZL != var1) {
         if (this.ZK != null) {
            II1I1Il1II1llIIIlIl11lll.II1Il11l111II11IIl(this.ZK);
         }

         this.ZL = var1;
         this.ZK = II1I1Il1II1llIIIlIl11lll.IIIlll111l111("zenith ZenithData " + this.Zs, var1);
      }

      return this.ZK;
   }

   public void II1Il11l111II11IIl(RenderPass var1, @Nullable GpuBufferSlice var2) {
      if (var2 != null) {
         var1.setUniform("ZenithData", var2);
      }
   }

   private void I1I1lI111lII1(MinecraftClient var1) {
      if (var1.getResourceManager() != null) {
         Identifier var2 = Identifier.of(this.Zs.getNamespace(), "shaders/" + this.Zs.getPath() + ".json");
         Optional var3 = var1.getResourceManager().getResource(var2);
         if (!var3.isEmpty()) {
            try (BufferedReader var4 = ((Resource)var3.get()).getReader()) {
               JsonObject var5 = JsonParser.parseReader(var4).getAsJsonObject();
               JsonArray var6 = var5.getAsJsonArray("samplers");
               if (var6 != null) {
                  String[] var7 = new String[var6.size()];

                  for (int var8 = 0; var8 < var7.length; var8++) {
                     var7[var8] = var6.get(var8).getAsJsonObject().get("name").getAsString();
                  }

                  this.ZM = var7;
               }
            } catch (Exception var11) {
               this.ZN = "не удалось прочитать сэмплеры " + var2 + ": " + var11.getMessage();
            }
         }
      }
   }

   public RenderPipeline II1Il11l111II11IIl(VertexFormat var1, DrawMode var2, RenderState.l1I1IlllIlI var3) {
      this.I1llllI111ll11IllIII11();
      return l1lllII11IIIlll1I1IIII1I11.II1Il11l111II11IIl(this.Zs, this.ZI, this.ZJ, var1, var2, var3, this.ZM != null ? this.ZM : this.Zw, !this.Zx.isEmpty());
   }

   private void I1llllI111ll11IllIII11() {
      if (!this.Zy) {
         MinecraftClient var1 = MinecraftClient.getInstance();
         if (var1 != null && var1.getShaderLoader() != null) {
            this.Zx = new LinkedHashMap<>();
            this.ZM = null;
            this.I1I1lI111lII1(var1);
            this.ZJ = String.join(",", this.ZM != null ? this.ZM : this.Zw);
            this.Zy = this.I1l11IIlIIIll1l1lI1II(var1);
            this.IIIl11I1I1IllIl1lI1l1I1Il11ll();
         }
      }
   }

   public boolean lIllIl11I1l1IlIllI1l1l11Il(String var1) {
      this.I1llllI111ll11IllIII11();
      return this.Zx.containsKey(var1);
   }

   private void IIIl11I1I1IllIl1lI1l1I1Il11ll() {
      int var1 = this.Zx.size();
      int[] var2 = new int[var1];
      int[] var3 = new int[var1];
      float[][] var4 = new float[var1][];
      HashMap var5 = new HashMap();
      int var6 = 0;
      int var7 = 0;

      for (Entry var9 : this.Zx.entrySet()) {
         var2[var7] = (Integer)var9.getValue();
         var3[var7] = var6;
         var4[var7] = this.Zu.get(var9.getKey());
         var5.put((String)var9.getKey(), var7);
         var6 += var2[var7];
         var7++;
      }

      this.ZA = var2;
      this.ZB = var3;
      this.ZC = var4;
      this.ZD = var5;
      this.ZE = new float[var6];
      this.ZF = var1 == 0 ? 0 : II1I1Il1II1llIIIlIl11lll.MojangApi(var2);
      this.ZG = null;
      this.ZH = -1;
   }

   protected IllIIlIlIl1I1I111111IIlI11(Identifier var1, VertexFormat var2, String[] var3) {
      this.Zs = var1;
      this.Zt = var2;
      this.Zw = var3;
      this.ZI = var1.toString();
      this.ZJ = String.join(",", var3);
   }

   void II1Il11l111II11IIl(String var1, float[] var2) {
      this.Zu.put(var1, var2);
      Integer var3 = this.ZD.get(var1);
      if (var3 != null) {
         this.ZC[var3] = var2;
      }
   }

   private boolean I1l11IIlIIIll1l1lI1II(MinecraftClient var1) {
      String var2 = this.II1Il11l111II11IIl(var1, "fragment", ShaderType.FRAGMENT);
      Map var3 = l11I1lIll1III(var2);
      String var4 = null;
      if (var3.isEmpty()) {
         var4 = this.II1Il11l111II11IIl(var1, "vertex", ShaderType.VERTEX);
         var3 = l11I1lIll1III(var4);
      }

      this.Zx.putAll(var3);
      return var2 != null || var4 != null;
   }

   public void lI1I1II11I111l1() {
      this.Zy = false;
      this.I1llllI111ll11IllIII11();
   }
}
