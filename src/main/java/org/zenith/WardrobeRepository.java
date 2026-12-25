package org.zenith;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class WardrobeRepository {
   private static final Logger lII1IIl1I1Il11Il1I11lllII1I1Il = LoggerFactory.getLogger("Zenith/Wardrobe");
   private static final String lI1II1IllI1IlIllIl1 = "/assets/zenith/wardrobe/";
   private final Map<String, WardrobeItem> lIl1IlI1II1I11l11I1l11I1I = new LinkedHashMap<>();
   private final Map<String, II111I1llI1l1> ll1IIl1Il1III = new LinkedHashMap<>();
   private final Map<String, lIIIIIll1I1I1I> II1Il1l1lIllI11lllI = new ConcurrentHashMap<>();
   private final Set<String> IllI1Il11II1lIIlIIllIIl1l1Ill = ConcurrentHashMap.newKeySet();
   private final Set<String> II1II1l1lllIlIl = ConcurrentHashMap.newKeySet();
   private final Map<String, Long> I1IlII1IIll11llIIl = new ConcurrentHashMap<>();
   private final Queue<WardrobeRepository.II1Il11l111II11IIl> lI11l11I = new ConcurrentLinkedQueue<>();
   private final I1IIIIlI1I1l11IlIIII11Il1l lll1I1l11lII111I = new I1IIIIlI1I1l11IlIIII11Il1l();
   private volatile String lllIIllIIlIllI;
   private final ExecutorService IIl11l1llll11ll1l = Executors.newFixedThreadPool(2, var0 -> {
      Thread var1 = new Thread(var0, "zenith-wardrobe-loader");
      var1.setDaemon(true);
      var1.setPriority(1);
      return var1;
   });
   private static final int __avt = __aetherealVaultGate();

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void II1Il11l111II11IIl(MinecraftClient var1, int var2) {
      if (var1.getTextureManager() != null) {
         WardrobeRepository.II1Il11l111II11IIl var3;
         for (int var4 = 0; var4 < var2 && (var3 = this.lI11l11I.poll()) != null; var4++) {
            var1.getTextureManager()
               .registerTexture(var3.IllIIlIll11IIl11ll1I().llI1IIIII11IIlll1, new NativeImageBackedTexture(() -> "zenith wardrobe", var3.IIIlII1I1I()));
            this.II1Il1l1lIllI11lllI.put(var3.name(), var3.IllIIlIll11IIl11ll1I());
            this.II1II1l1lllIlIl.remove(var3.name());
         }
      }
   }

   public II111I1llI1l1 WardrobeItem(String var1) {
      return var1 == null ? null : this.ll1IIl1Il1III.get(var1);
   }

   private void load(String var1) {
      try {
         I1IIIIlI1I1l11IlIIII11Il1l.II1Il11l111II11IIl var2 = this.lll1I1l11lII111I.II111I1llI1l1(var1);
         JsonObject var9 = JsonParser.parseString(new String(var2.llIl11II1l(), StandardCharsets.UTF_8)).getAsJsonObject();
         Identifier var4 = Identifier.of("zenith", "wardrobe/dyn/" + var1);
         lIIIIIll1I1I1I var5 = IIllIl1Il11Il11lIII1IlllI.II1Il11l111II11IIl(var1, var9, var4);
         NativeImage var6 = NativeImage.read(var2.lI1111IlllI1I11llIl());
         this.I1IlII1IIll11llIIl.remove(var1);
         this.lI11l11I.add(new WardrobeRepository.II1Il11l111II11IIl(var1, var5, var6));
         this.lllIIllIIlIllI = null;
      } catch (I1IIIIlI1I1l11IlIIII11Il1l.l1I1IlllIlI var7) {
         this.I1IlII1IIll11llIIl.put(var1, System.nanoTime());
         this.II1II1l1lllIlIl.remove(var1);
         String var3 = var7.getMessage();
         if (!Objects.equals(var3, this.lllIIllIIlIllI)) {
            this.lllIIllIIlIllI = var3;
            lII1IIl1I1Il11Il1I11lllII1I1Il.warn("Гардероб: модель {} отложена — {}", var1, var3);
         }
      } catch (Exception | LinkageError var8) {
         this.IllI1Il11II1lIIlIIllIIl1l1Ill.add(var1);
         this.II1II1l1lllIlIl.remove(var1);
         lII1IIl1I1Il11Il1I11lllII1I1Il.error("Гардероб: модель {} не загружена", var1, var8);
      }
   }

   public List<WardrobeItem> all() {
      return new ArrayList<>(this.lIl1IlI1II1I11l11I1l11I1I.values());
   }

   public void load() {
      if (__avt == 23070) {
         this.lIl1IlI1II1I11l11I1l11I1I.clear();
         this.ll1IIl1Il1III.clear();
         this.II1Il1l1lIllI11lllI.clear();
         this.IllI1Il11II1lIIlIIllIIl1l1Ill.clear();
         JsonObject var1 = WardrobeManager("/assets/zenith/wardrobe/registry.json");
         if (var1 == null) {
            lII1IIl1I1Il11Il1I11lllII1I1Il.warn("Гардероб: registry.json не найден");
         } else {
            for (JsonElement var4 : var1.has("items") && var1.get("items").isJsonArray() ? var1.getAsJsonArray("items") : new JsonArray()) {
               if (var4.isJsonObject()) {
                  JsonObject var5 = var4.getAsJsonObject();
                  String var6 = I1lIIII1III1lIlIl1l(var5, "id");
                  WardrobeSlot var7 = WardrobeSlot.WardrobeRepository(I1lIIII1III1lIlIl1l(var5, "slot"));
                  if (var6 != null && var7 != null) {
                     String var8 = I1lIIII1III1lIlIl1l(var5, "model");
                     this.lIl1IlI1II1I11l11I1l11I1I
                        .put(
                           var6,
                           new WardrobeItem(
                              var6,
                              var7,
                              Il1lll1IlI11III1.WardrobeShotsManager(I1lIIII1III1lIlIl1l(var5, "rarity")),
                              I1lIIII1III1lIlIl1l(var5, "set"),
                              var8 == null ? var6 : var8,
                              I1lIIII1III1lIlIl1l(var5, "theme")
                           )
                        );
                  }
               }
            }

            for (JsonElement var14 : var1.has("sets") && var1.get("sets").isJsonArray() ? var1.getAsJsonArray("sets") : new JsonArray()) {
               if (var14.isJsonObject()) {
                  JsonObject var15 = var14.getAsJsonObject();
                  String var16 = I1lIIII1III1lIlIl1l(var15, "id");
                  if (var16 != null) {
                     ArrayList var17 = new ArrayList();

                     for (WardrobeItem var10 : this.lIl1IlI1II1I11l11I1l11I1I.values()) {
                        if (var16.equals(var10.llIIIl1llll1IlllIlll1II1())) {
                           var17.add(var10.RotationManager());
                        }
                     }

                     int var18 = 16777215;

                     try {
                        var18 = Integer.parseInt(I1lIIII1III1lIlIl1l(var15, "color").replace("#", ""), 16);
                     } catch (RuntimeException var11) {
                        var18 = 16777215;
                     }

                     this.ll1IIl1Il1III
                        .put(var16, new II111I1llI1l1(var16, Collections.unmodifiableList(var17), var18, I1lIIII1III1lIlIl1l(var15, "particle")));
                  }
               }
            }

            lII1IIl1I1Il11Il1I11lllII1I1Il.info("Гардероб: {} предметов, {} сетов", this.lIl1IlI1II1I11l11I1l11I1I.size(), this.ll1IIl1Il1III.size());
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static String I1lIIII1III1lIlIl1l(JsonObject var0, String var1) {
      try {
         return var0.has(var1) && var0.get(var1).isJsonPrimitive() ? var0.get(var1).getAsString() : null;
      } catch (RuntimeException var3) {
         return null;
      }
   }

   public void Il1I11Il11I1IIIlI111IlI1() {
      this.II1Il1l1lIllI11lllI.clear();
      this.IllI1Il11II1lIIlIIllIIl1l1Ill.clear();
      this.I1IlII1IIll11llIIl.clear();
   }

   public List<II111I1llI1l1> llI1111lI1l1IIlllII1I11l1II() {
      return new ArrayList<>(this.ll1IIl1Il1III.values());
   }

   public lIIIIIll1I1I1I lIIl11l111lIIl1ll(WardrobeItem var1) {
      if (var1 == null) {
         return null;
      }

      lIIIIIll1I1I1I var2 = this.II1Il1l1lIllI11lllI.get(var1.I1l11l1IIIl1llIlI11II());
      if (var2 == null && !this.IllI1Il11II1lIIlIIllIIl1l1Ill.contains(var1.I1l11l1IIIl1llIlI11II())) {
         this.I1I1l1I11l(var1.I1l11l1IIIl1llIlI11II());
      }

      return var2;
   }

   private void I1I1l1I11l(String var1) {
      Long var2 = this.I1IlII1IIll11llIIl.get(var1);
      if (var2 == null || System.nanoTime() - var2 >= 15000000000L) {
         if (this.II1II1l1lllIlIl.add(var1)) {
            this.IIl11l1llll11ll1l.execute(() -> this.load(var1));
         }
      }
   }

   public WardrobeItem lI1lIl1I111II1l1II(String var1) {
      if (__avt == 23070) {
         return var1 == null ? null : this.lIl1IlI1II1I11l11I1l11I1I.get(var1);
      } else {
         throw new IllegalStateException();
      }
   }

   private static JsonObject WardrobeManager(String var0) {
      try (InputStream var1 = WardrobeRepository.class.getResourceAsStream(var0)) {
         if (var1 == null) {
            return null;
         }

         try (InputStreamReader var2 = new InputStreamReader(var1, StandardCharsets.UTF_8)) {
            JsonElement var3 = JsonParser.parseReader(var2);
            return var3.isJsonObject() ? var3.getAsJsonObject() : null;
         }
      } catch (IOException | RuntimeException var9) {
         lII1IIl1I1Il11Il1I11lllII1I1Il.error("Гардероб: не прочитан {}", var0, var9);
         return null;
      }
   }

   public List<WardrobeItem> II1Il11l111II11IIl(lI1lIl1I111II1l1II var1) {
      ArrayList var2 = new ArrayList();

      for (WardrobeItem var4 : this.lIl1IlI1II1I11l11I1l11I1I.values()) {
         if (var4.I1I11lIIlIlII() == var1) {
            var2.add(var4);
         }
      }

      return var2;
   }

   public static final class II1Il11l111II11IIl {
      private final String I1llIII11I1;
      private final lIIIIIll1I1I1I IIlIl1I11IlllIl1lIII1Ill;
      private final NativeImage llIIl11llIlI11lIlIl1;
      private static final int __avt = 23070;

      public NativeImage IIIlII1I1I() {
         return this.llIIl11llIlI11lIlIl1;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.I1llIII11I1, this.IIlIl1I11IlllIl1lIII1Ill, this.llIIl11llIlI11lIlIl1);
      }

      public String name() {
         return this.I1llIII11I1;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "name=" + this.I1llIII11I1 + ", " + "model=" + this.IIlIl1I11IlllIl1lIII1Ill + ", " + "image=" + this.llIIl11llIlI11lIlIl1 + "]";
      }

      private II1Il11l111II11IIl(String var1, lIIIIIll1I1I1I var2, NativeImage var3) {
         this.I1llIII11I1 = var1;
         this.IIlIl1I11IlllIl1lIII1Ill = var2;
         this.llIIl11llIlI11lIlIl1 = var3;
      }

      public lIIIIIll1I1I1I IllIIlIll11IIl11ll1I() {
         return this.IIlIl1I11IlllIl1lIII1Ill;
      }
   }
}
