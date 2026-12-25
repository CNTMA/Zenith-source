package org.zenith;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.kosmx.playerAnim.core.data.KeyframeAnimation;
import dev.kosmx.playerAnim.minecraftApi.codec.EmotecraftGsonCodec;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class EmoteManager {
   private static final Logger l11lIllllI1l1Ill1 = LoggerFactory.getLogger("Zenith/Emotes");
   private static final List<String> IlIl11lIIl = List.of(
      "waving", "clap", "crying", "point", "here", "palm", "backflip", "roblox_potion_dance", "kazotsky_kick", "twerk", "club_penguin_dance"
   );
   private static final List<String> llIll11111Il11II1lI = List.of("/assets/zenith/emotes/spemotes/index.txt");
   private final CompletableFuture<Map<String, I1I1lI1Illl1I1Il>> lIllIIlI11l = CompletableFuture.<Map<String, I1I1lI1Illl1I1Il>>supplyAsync(
         EmoteManager::lI1111I1l1l1llI, var0 -> {
            Thread var1 = new Thread(var0, "Zenith Emote Loader");
            var1.setDaemon(true);
            var1.start();
         }
      )
      .exceptionally(var0 -> {
         l11lIllllI1l1Ill1.error("Could not load built-in Zenith emotes", var0);
         return Map.of();
      });
   private static final int __avt = __aetherealVaultGate();

   private static List<String> lll111IIIlI1Il1l1Ill1Il1l(String var0) {
      try (InputStream var1 = EmoteManager.class.getResourceAsStream(var0)) {
         if (var1 == null) {
            l11lIllllI1l1Ill1.warn("Missing built-in emote index {}", var0);
            return List.of();
         }

         try (BufferedReader var2 = new BufferedReader(new InputStreamReader(var1, StandardCharsets.UTF_8))) {
            return var2.lines().map(String::trim).filter(var0x -> !var0x.isEmpty() && !var0x.startsWith("#")).toList();
         }
      } catch (IOException var9) {
         l11lIllllI1l1Ill1.warn("Could not load built-in emote index {}", var0, var9);
         return List.of();
      }
   }

   private Map<String, I1I1lI1Illl1I1Il> IllIlIl1l11l111lII1lIlIlIl1l1() {
      if (__avt == 23070) {
         return this.lIllIIlI11l.join();
      } else {
         throw new IllegalStateException();
      }
   }

   private static Optional<I1I1lI1Illl1I1Il> lIll1l111l1l11II11I1II11II1(String var0) {
      String var1 = "/assets/zenith/emotes/" + var0 + ".json";

      try (InputStream var2 = EmoteManager.class.getResourceAsStream(var1)) {
         if (var2 == null) {
            l11lIllllI1l1Ill1.warn("Missing built-in emote resource {}", var1);
            return Optional.empty();
         } else {
            Collection var3 = EmotecraftGsonCodec.INSTANCE.decode(var2);
            if (var3.isEmpty()) {
               l11lIllllI1l1Ill1.warn("Built-in emote {} contains no animations", var0);
               return Optional.empty();
            } else {
               KeyframeAnimation var4 = (KeyframeAnimation)var3.iterator().next();
               return Optional.of(
                  new I1I1lI1Illl1I1Il(
                     IllIII11lll1lIl11I(var0),
                     var4.getUuid(),
                     II1Il11l111II11IIl(var4, "name", llIll1lIlIIlIlII(var0)),
                     II1Il11l111II11IIl(var4, "author", "Unknown"),
                     Identifier.of("Zenith".toLowerCase(Locale.ROOT), "emotes/" + var0 + ".png"),
                     var4
                  )
               );
            }
         }
      } catch (IOException | RuntimeException var8) {
         l11lIllllI1l1Ill1.warn("Could not load built-in emote {}", var0, var8);
         return Optional.empty();
      }
   }

   private static Map<String, I1I1lI1Illl1I1Il> lI1111I1l1l1llI() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      LinkedHashMap var0 = new LinkedHashMap();

      for (String var2 : IlIl11lIIl) {
         lIll1l111l1l11II11I1II11II1(var2).ifPresent(var1 -> var0.put(var1.RotationManager(), var1));
      }

      for (String var5 : llIll11111Il11II1lI) {
         lll111IIIlI1Il1l1Ill1Il1l(var5).forEach(var1 -> lIll1l111l1l11II11I1II11II1(var1).ifPresent(var1x -> var0.put(var1x.RotationManager(), var1x)));
      }

      Map var4 = Collections.unmodifiableMap(var0);
      l11lIllllI1l1Ill1.info("Loaded {} built-in Zenith emotes", var4.size());
      return var4;
   }

   public Optional<I1I1lI1Illl1I1Il> lIllI1llllIII1(String var1) {
      return var1 != null && !var1.isBlank() ? Optional.ofNullable(this.IllIlIl1l11l111lII1lIlIlIl1l1().get(IllIII11lll1lIl11I(var1))) : Optional.empty();
   }

   public Collection<I1I1lI1Illl1I1Il> all() {
      return this.IllIlIl1l11l111lII1lIlIlIl1l1().values();
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static String IllIII11lll1lIl11I(String var0) {
      return var0.trim().toLowerCase(Locale.ROOT).replace(' ', '_');
   }

   public List<String> l1IllI1lII1111II1III1lllII() {
      return List.copyOf(this.IllIlIl1l11l111lII1lIlIlIl1l1().keySet());
   }

   private static String llIll1lIlIIlIlII(String var0) {
      ArrayList var1 = new ArrayList();

      for (String var5 : var0.split("_")) {
         var1.add(var5.isEmpty() ? var5 : Character.toUpperCase(var5.charAt(0)) + var5.substring(1));
      }

      return String.join(" ", var1);
   }

   private static String II1Il11l111II11IIl(KeyframeAnimation var0, String var1, String var2) {
      if (var0.extraData.get(var1) instanceof String var4 && !var4.isBlank()) {
         try {
            JsonElement var5 = JsonParser.parseString(var4);
            if (var5.isJsonPrimitive() && var5.getAsJsonPrimitive().isString()) {
               return var5.getAsString();
            }

            if (var5.isJsonObject()) {
               JsonObject var6 = var5.getAsJsonObject();
               if (var6.has("fallback") && var6.get("fallback").isJsonPrimitive()) {
                  return var6.get("fallback").getAsString();
               }
            }
         } catch (RuntimeException var7) {
         }

         return var4;
      } else {
         return var2;
      }
   }
}
