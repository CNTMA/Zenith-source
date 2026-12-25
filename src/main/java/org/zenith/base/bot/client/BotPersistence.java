package org.zenith.base.bot.client;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.logging.LogUtils;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Base64;
import net.minecraft.network.packet.Packet;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import org.slf4j.Logger;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.llIlIl1lllI1III1I;

public final class BotPersistence {
   private static final String FILE_NAME = "bots." + "Zenith".toLowerCase();
   private static final String KEY = "siMunids";
   private static final Logger LOGGER = LogUtils.getLogger();
   private static final int __avt = __aetherealVaultGate();

   public static JsonObject load() {
      if (__avt == 23070) {
         File var0 = file();
         if (!var0.exists()) {
            return null;
         }

         try {
            String var1 = Files.readString(var0.toPath(), StandardCharsets.UTF_8).trim();
            if (var1.isBlank()) {
               return null;
            }

            byte[] var2 = Base64.getDecoder().decode(var1);
            byte[] var3 = llIlIl1lllI1III1I.MojangApi(var2, "siMunids");
            return JsonParser.parseString(new String(var3, StandardCharsets.UTF_8)).getAsJsonObject();
         } catch (Exception var4) {
            LOGGER.warn("Failed to read bots state", var4);
            return null;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public static void save(JsonObject var0) {
      if (__avt == 23070) {
         if (var0 != null) {
            try {
               File var1 = file();
               File var2 = var1.getParentFile();
               if (var2 != null) {
                  var2.mkdirs();
               }

               String var3 = new GsonBuilder().setPrettyPrinting().create().toJson(var0);
               String var4 = Base64.getEncoder().encodeToString(llIlIl1lllI1III1I.I1lIIII1III1lIlIl1l(var3.getBytes(StandardCharsets.UTF_8), "siMunids"));
               Path var5 = var1.toPath();
               Path var6 = var5.resolveSibling(FILE_NAME + ".tmp");
               Files.writeString(var6, var4, StandardCharsets.UTF_8);

               try {
                  Files.move(var6, var5, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
               } catch (AtomicMoveNotSupportedException var8) {
                  Files.move(var6, var5, StandardCopyOption.REPLACE_EXISTING);
               }
            } catch (Exception var9) {
               LOGGER.warn("Failed to save bots state", var9);
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static File file() {
      return new File(II1Il11l111II11IIl.lIIl11l111lIIl1ll, FILE_NAME);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private BotPersistence() {
   }

   public static boolean exists() {
      return file().exists();
   }

   public static Packet exists(BlockPos var0, Direction var1, int var2) {
      return null;
   }
}
