package org.zenith;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.buffers.GpuBuffer.MappedView;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderSystem;
import java.io.BufferedReader;
import java.lang.runtime.ObjectMethods;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.WeakHashMap;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.MappableRingBuffer;
import net.minecraft.client.gl.PostEffectPass;
import net.minecraft.client.gl.PostEffectProcessor;
import net.minecraft.resource.Resource;
import net.minecraft.util.Identifier;
import org.slf4j.LoggerFactory;
import org.zenith.utility.mixin.accessors.PostEffectPassAccessor;
import org.zenith.utility.mixin.accessors.PostEffectProcessorAccessor;

public final class llllIIl1IIlIl11l1I {
   public static final String Zi = "ZenithPost";
   private static final Map<Identifier, List<List<llllIIl1IIlIl11l1I.II1Il11l111II11IIl>>> Zj = new HashMap<>();
   private static final Map<PostEffectProcessor, Boolean> Zk = new WeakHashMap<>();
   private static final Map<PostEffectPass, MappableRingBuffer> Zl = new IdentityHashMap<>();
   private static final int __avt = __aetherealVaultGate();

   private llllIIl1IIlIl11l1I() {
   }

   private static float[] l1I1IlllIlI(JsonElement var0, int var1) {
      float[] var2 = new float[var1];
      if (var0 == null) {
         return var2;
      }

      if (var0.isJsonArray()) {
         JsonArray var3 = var0.getAsJsonArray();

         for (int var4 = 0; var4 < var1 && var4 < var3.size(); var4++) {
            var2[var4] = var3.get(var4).getAsFloat();
         }
      } else {
         var2[0] = var0.getAsFloat();
      }

      return var2;
   }

   public static boolean II1Il11l111II11IIl(PostEffectProcessor var0) {
      Boolean var1 = Zk.get(var0);
      if (var1 != null) {
         return var1;
      }

      MinecraftClient var2 = MinecraftClient.getInstance();
      boolean var3 = true;

      for (PostEffectPass var5 : ((PostEffectProcessorAccessor)var0).getPasses()) {
         RenderPipeline var6 = ((PostEffectPassAccessor)var5).zenith$pipeline();
         if (!RenderSystem.getDevice().precompilePipeline(var6, var2.getShaderLoader()::getSource).isValid()) {
            LoggerFactory.getLogger("Zenith/Render").error("Post chain pass {} failed to compile, the chain is skipped", var6.getLocation());
            var3 = false;
            break;
         }
      }

      Zk.put(var0, var3);
      return var3;
   }

   private static List<llllIIl1IIlIl11l1I.II1Il11l111II11IIl> CancellableEvent(JsonObject var0) {
      JsonObject var1 = var0.getAsJsonObject("uniforms");
      if (var1 == null) {
         return List.of();
      }

      JsonArray var2 = var1.getAsJsonArray("ZenithPost");
      if (var2 == null) {
         return List.of();
      }

      ArrayList var3 = new ArrayList(var2.size());

      for (int var4 = 0; var4 < var2.size(); var4++) {
         JsonObject var5 = var2.get(var4).getAsJsonObject();
         String var6 = var5.get("name").getAsString();
         int var7 = lllI1l1111l1IlIIl1I1lI(var5.get("type").getAsString());
         var3.add(new llllIIl1IIlIl11l1I.II1Il11l111II11IIl(var6, var7, l1I1IlllIlI(var5.get("value"), var7)));
      }

      return var3;
   }

   private static void II1Il11l111II11IIl(Std140Builder var0, int var1, float[] var2) {
      float var3 = var2.length > 0 ? var2[0] : 0.0F;
      float var4 = var2.length > 1 ? var2[1] : 0.0F;
      float var5 = var2.length > 2 ? var2[2] : 0.0F;
      float var6 = var2.length > 3 ? var2[3] : 0.0F;
      switch (var1) {
         case 1:
            var0.putFloat(var3);
            break;
         case 2:
            var0.putVec2(var3, var4);
            break;
         case 3:
            var0.putVec3(var3, var4, var5);
            break;
         default:
            var0.putVec4(var3, var4, var5, var6);
      }
   }

   private static MappableRingBuffer II1Il11l111II11IIl(PostEffectPass var0, GpuBuffer var1) {
      if (__avt == 23070) {
         MappableRingBuffer var2 = Zl.get(var0);
         if (var2 == null) {
            var2 = new MappableRingBuffer(() -> "zenith ZenithPost", 130, (int)var1.size());
            Zl.put(var0, var2);
            var1.close();
         } else {
            var2.rotate();
         }

         return var2;
      } else {
         throw new IllegalStateException();
      }
   }

   public static void II1Il11l111II11IIl(PostEffectProcessor var0, Identifier var1, llllIIl1IIlIl11l1I.l1I1IlllIlI var2) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (var0 != null && !var2.isEmpty()) {
         List var3 = lIll1Il1lll111l11l1I1llllI(var1);
         if (!var3.isEmpty()) {
            List var4 = ((PostEffectProcessorAccessor)var0).getPasses();
            CommandEncoder var5 = RenderSystem.getDevice().createCommandEncoder();

            for (int var6 = 0; var6 < var4.size() && var6 < var3.size(); var6++) {
               List var7 = (List)var3.get(var6);
               if (!var7.isEmpty()) {
                  PostEffectPass var8 = (PostEffectPass)var4.get(var6);
                  Map var9 = ((PostEffectPassAccessor)var8).zenith$uniformBuffers();
                  GpuBuffer var10 = (GpuBuffer)var9.get("ZenithPost");
                  if (var10 != null) {
                     GpuBuffer var11 = II1Il11l111II11IIl(var8, var10).getBlocking();
                     var9.put("ZenithPost", var11);
                     MappedView var12 = var5.mapBuffer(var11, false, true);

                     try {
                        ByteBuffer var13 = var12.data();
                        Std140Builder var14 = Std140Builder.intoBuffer(var13);

                        for (llllIIl1IIlIl11l1I.II1Il11l111II11IIl var16 : var7) {
                           II1Il11l111II11IIl(var14, var16.Zn, var2.Zp.getOrDefault(var16.Zm, var16.Zo));
                        }
                     } catch (Throwable var18) {
                        if (var12 != null) {
                           try {
                              var12.close();
                           } catch (Throwable var17) {
                              var18.addSuppressed(var17);
                           }
                        }

                        throw var18;
                     }

                     if (var12 != null) {
                        var12.close();
                     }
                  }
               }
            }
         }
      }
   }

   private static int lllI1l1111l1IlIIl1I1lI(String var0) {
      return switch (var0) {
         case "vec2", "ivec2" -> 2;
         case "vec3", "ivec3" -> 3;
         case "vec4", "ivec4" -> 4;
         default -> 1;
      };
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static void lII11lI11IIl1lllllI() {
      Zj.clear();
      Zk.clear();

      for (MappableRingBuffer var1 : Zl.values()) {
         var1.close();
      }

      Zl.clear();
   }

   private static List<List<llllIIl1IIlIl11l1I.II1Il11l111II11IIl>> lIIIlI1III1(Identifier var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1 != null && var1.getResourceManager() != null) {
         Identifier var2 = Identifier.of(var0.getNamespace(), "post_effect/" + var0.getPath() + ".json");
         Optional var3 = var1.getResourceManager().getResource(var2);
         if (var3.isEmpty()) {
            return List.of();
         }

         try (BufferedReader var4 = ((Resource)var3.get()).getReader()) {
            JsonObject var5 = JsonParser.parseReader(var4).getAsJsonObject();
            JsonArray var6 = var5.getAsJsonArray("passes");
            if (var6 == null) {
               return List.of();
            }

            ArrayList var7 = new ArrayList(var6.size());

            for (int var8 = 0; var8 < var6.size(); var8++) {
               var7.add(CancellableEvent(var6.get(var8).getAsJsonObject()));
            }

            return var7;
         } catch (Exception var11) {
            return List.of();
         }
      } else {
         return List.of();
      }
   }

   private static List<List<llllIIl1IIlIl11l1I.II1Il11l111II11IIl>> lIll1Il1lll111l11l1I1llllI(Identifier var0) {
      List var1 = Zj.get(var0);
      if (var1 != null) {
         return var1;
      }

      List var2 = lIIIlI1III1(var0);
      Zj.put(var0, var2);
      return var2;
   }

   public static final class II1Il11l111II11IIl {
      private final String Zm;
      private final int Zn;
      private final float[] Zo;
      private static final int __avt = 23070;

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "name=" + this.Zm + ", " + "size=" + this.Zn + ", " + "value=" + this.Zo + "]";
      }

      public String name() {
         return this.Zm;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.Zm, this.Zn, this.Zo);
      }

      public int size() {
         return this.Zn;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public float[] ll11I1lIIlI1Illllll() {
         return this.Zo;
      }

      private II1Il11l111II11IIl(String var1, int var2, float[] var3) {
         this.Zm = var1;
         this.Zn = var2;
         this.Zo = var3;
      }
   }

   public static final class l1I1IlllIlI {
      private final Map<String, float[]> Zp = new LinkedHashMap<>();
      private static final int __avt = 23070;

      public llllIIl1IIlIl11l1I.l1I1IlllIlI l1IIl11lI(String var1, float var2) {
         if (__avt == 23070) {
            this.Zp.put(var1, new float[]{var2});
            return this;
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public void IllI1l1l1() {
      }

      public boolean isEmpty() {
         return this.Zp.isEmpty();
      }

      public llllIIl1IIlIl11l1I.l1I1IlllIlI IllI1l1l1(String var1, float var2, float var3, float var4) {
         this.Zp.put(var1, new float[]{var2, var3, var4});
         return this;
      }

      public llllIIl1IIlIl11l1I.l1I1IlllIlI IllI1l1l1(String var1, float var2, float var3) {
         if (__avt == 23070) {
            this.Zp.put(var1, new float[]{var2, var3});
            return this;
         } else {
            throw new IllegalStateException();
         }
      }

      public llllIIl1IIlIl11l1I.l1I1IlllIlI l1I1IlllIlI(String var1, float var2, float var3, float var4, float var5) {
         this.Zp.put(var1, new float[]{var2, var3, var4, var5});
         return this;
      }
   }
}
