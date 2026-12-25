package org.zenith;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class lllllll1II111IlII1 {
   private static final Logger III1l1llI1lII1IlIl1I1II = LoggerFactory.getLogger("Zenith/Json");
   private static final Gson IllIIlIll11IIl11ll1I = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
   private static final int __avt = __aetherealVaultGate();

   private lllllll1II111IlII1() {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static boolean II1Il11l111II11IIl(Path var0, JsonObject var1) {
      try {
         Files.createDirectories(var0.getParent());
         Path var2 = var0.resolveSibling(var0.getFileName() + ".tmp");

         try (BufferedWriter var3 = Files.newBufferedWriter(var2, StandardCharsets.UTF_8)) {
            IllIIlIll11IIl11ll1I.toJson(var1, var3);
         }

         Files.move(var2, var0, StandardCopyOption.REPLACE_EXISTING);
         return true;
      } catch (IOException | RuntimeException var8) {
         III1l1llI1lII1IlIl1I1II.error("Не удалось записать {}", var0, var8);
         return false;
      }
   }

   public static Gson lI11l11111lI1lII() {
      if (__avt == 23070) {
         return IllIIlIll11IIl11ll1I;
      } else {
         throw new IllegalStateException();
      }
   }

   public static JsonObject l1IIl11lI(Path var0) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (!Files.isRegularFile(var0)) {
         return null;
      }

      try (BufferedReader var1 = Files.newBufferedReader(var0, StandardCharsets.UTF_8)) {
         return JsonParser.parseReader(var1).getAsJsonObject();
      } catch (IOException | RuntimeException var6) {
         III1l1llI1lII1IlIl1I1II.error("Не удалось прочитать {}", var0, var6);
         return null;
      }
   }

   static JsonObject lI11l11111lI1lII(Path var0) {
      return null;
   }
}
