package org.zenith;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class JsonFileUtils {
   private static final Logger I1lI1111lIIIIlIIlI1IIIlIII1I = LoggerFactory.getLogger("Zenith/Cloud");
   private static final Gson I11IlIlI1II111IIIlIIlI1l = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
   private static final int __avt = __aetherealVaultGate();

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private JsonFileUtils() {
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
         I1lI1111lIIIIlIIlI1IIIlIII1I.error("Не удалось прочитать {}", var0, var6);
         return null;
      }
   }

   public static boolean II1Il11l111II11IIl(Path var0, JsonObject var1) {
      if (__avt == 23070) {
         Path var2 = null;

         try {
            Files.createDirectories(var0.getParent());
            var2 = Files.createTempFile(var0.getParent(), var0.getFileName() + ".", ".tmp");
            Files.writeString(var2, I11IlIlI1II111IIIlIIlI1l.toJson(var1), StandardCharsets.UTF_8);

            try (FileChannel var3 = FileChannel.open(var2, StandardOpenOption.WRITE)) {
               var3.force(true);
            }

            try {
               Files.move(var2, var0, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException var18) {
               Files.move(var2, var0, StandardCopyOption.REPLACE_EXISTING);
            }

            var2 = null;
            return true;
         } catch (IOException | RuntimeException var20) {
            I1lI1111lIIIIlIIlI1IIIlIII1I.error("Не удалось записать {}", var0, var20);
            return false;
         } finally {
            if (var2 != null) {
               try {
                  Files.deleteIfExists(var2);
               } catch (IOException var16) {
               }
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }
}
