package org.zenith.base.font;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;
import net.minecraft.resource.ResourceManager;
import net.minecraft.util.Identifier;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.Globals;

public final class ResourceProvider implements Globals {
   private static final ResourceManager RESOURCE_MANAGER = GC.getResourceManager();
   private static final Gson GSON = new Gson();
   private static final int __avt = __aetherealVaultGate();

   public static String toString(Identifier var0) {
      return toString(var0, "\n");
   }

   public static Identifier getShaderIdentifier(String var0) {
      if (__avt == 23070) {
         return II1Il11l111II11IIl.II1Il11l111II11IIl("core/" + var0);
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static <ratioSetting> ratioSetting fromJsonToInstance(Identifier var0, Class<ratioSetting> var1) {
      if (__avt == 23070) {
         return (ratioSetting)GSON.fromJson(toString(var0), var1);
      } else {
         throw new IllegalStateException();
      }
   }

   static CompletableFuture fSsiIIIn(String var0, JsonObject var1) {
      return null;
   }

   public static String toString(Identifier var0, String var1) {
      try (
         InputStream var2 = RESOURCE_MANAGER.open(var0);
         BufferedReader var3 = new BufferedReader(new InputStreamReader(var2));
      ) {
         return var3.lines().collect(Collectors.joining(var1));
      } catch (IOException var10) {
         throw new RuntimeException(var10);
      }
   }
}
