package org.zenith.client.screens.nlgui.elements;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.util.DefaultSkinHelper;
import net.minecraft.util.Identifier;
import org.zenith.IIlIlIIIIlIII11lllI1IllIll1lII;
import org.zenith.Il11Il111I11lIl1I1I;
import org.zenith.Globals;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@Allow2Generation(level = GenerationLevel.FAST)
public final class FriendSkinResolver implements Globals {
   private static final ExecutorService EXECUTOR = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "antidumper228-loader");
      var1.setDaemon(true);
      return var1;
   });
   private static final Map<String, Identifier> CACHE = new ConcurrentHashMap<>();
   private static final Map<String, Boolean> LOADING = new ConcurrentHashMap<>();
   private static final Map<String, Long> FAILED_UNTIL = new ConcurrentHashMap<>();
   private static final Set<Identifier> EXTERNAL_TEXTURES = ConcurrentHashMap.newKeySet();
   private static final int __avt = __aetherealVaultGate();

   private FriendSkinResolver() {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static Identifier getExternalTextureId(String var0) {
      UUID var1 = UUID.nameUUIDFromBytes(("friend_skin_" + var0).getBytes(StandardCharsets.UTF_8));
      return new IIlIlIIIIlIII11lllI1IllIll1lII("friend_heads/" + var1.toString().replace("-", "")).I1l1ll1II11llIlI1ll1lIl();
   }

   private static byte[] downloadHeadPng(String var0) throws Exception {
      String var1 = URLEncoder.encode(var0, StandardCharsets.UTF_8).replace("+", "%20");
      String var2 = "https://minotar.net/helm/" + var1 + "/100.png";
      HttpURLConnection var3 = (HttpURLConnection)URI.create(var2).toURL().openConnection();
      var3.setConnectTimeout(2500);
      var3.setReadTimeout(2500);
      var3.setRequestProperty("User-Agent", "Sasske228");
      int var4 = var3.getResponseCode();
      if (var4 >= 200 && var4 < 300) {
         try (
            InputStream var5 = var3.getInputStream();
            ByteArrayOutputStream var6 = new ByteArrayOutputStream();
         ) {
            byte[] var7 = new byte[4096];

            int var8;
            while ((var8 = var5.read(var7)) != -1) {
               var6.write(var7, 0, var8);
            }

            return var6.toByteArray();
         } finally {
            var3.disconnect();
         }
      } else {
         return null;
      }
   }

   public static Identifier resolveSkin(String var0) {
      if (__avt == 23070) {
         if (var0 != null && !var0.isBlank()) {
            String var1 = var0.trim().toLowerCase();
            Identifier var2 = getOnlineSkin(var0);
            if (var2 != null) {
               CACHE.put(var1, var2);
               return var2;
            }

            Identifier var3 = CACHE.get(var1);
            if (var3 != null) {
               return var3;
            }

            long var4 = System.currentTimeMillis();
            Long var6 = FAILED_UNTIL.get(var1);
            if (var6 != null && var6 > var4) {
               return DefaultSkinHelper.getSteve().body().texturePath();
            }

            if (LOADING.putIfAbsent(var1, Boolean.TRUE) == null) {
               Identifier var7 = getExternalTextureId(var1);
               EXECUTOR.execute(() -> {
                  try {
                     byte[] var3x = downloadHeadPng(var0.trim());
                     if (var3x == null || var3x.length <= 0) {
                        FAILED_UNTIL.put(var1, System.currentTimeMillis() + 30000L);
                        return;
                     }

                     if (LOADING.containsKey(var1)) {
                        Il11Il111I11lIl1I1I.l1I1IlllIlI(new IIlIlIIIIlIII11lllI1IllIll1lII(var7), var3x);
                        CACHE.put(var1, var7);
                        EXTERNAL_TEXTURES.add(var7);
                        FAILED_UNTIL.remove(var1);
                        return;
                     }
                  } catch (Exception var7x) {
                     FAILED_UNTIL.put(var1, System.currentTimeMillis() + 30000L);
                     return;
                  } finally {
                     LOADING.remove(var1);
                  }
               });
            }

            return DefaultSkinHelper.getSteve().body().texturePath();
         } else {
            return DefaultSkinHelper.getSteve().body().texturePath();
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static Identifier getOnlineSkin(String var0) {
      if (GC.getNetworkHandler() == null) {
         return null;
      }

      for (PlayerListEntry var2 : GC.getNetworkHandler().getPlayerList()) {
         if (var2 != null && var2.getProfile() != null && var2.getProfile().name() != null && var2.getProfile().name().equalsIgnoreCase(var0)) {
            if (var2.getSkinTextures() == null) {
               return null;
            }

            return var2.getSkinTextures().body().texturePath();
         }
      }

      return null;
   }

   public Identifier lambda$clearExternalCache$2(String var1) {
      return null;
   }

   public static void clearExternalCache() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      Set var0 = Set.copyOf(EXTERNAL_TEXTURES);

      for (Identifier var2 : var0) {
         try {
            GC.getTextureManager().destroyTexture(var2);
         } catch (Exception var4) {
         }
      }

      EXTERNAL_TEXTURES.clear();
      CACHE.entrySet().removeIf(var1 -> var0.contains(var1.getValue()));
      FAILED_UNTIL.clear();
      LOADING.clear();
   }
}
