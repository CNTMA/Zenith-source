package org.zenith;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import net.minecraft.client.MinecraftClient;

public final class CaptchaLogger {
   private static final DateTimeFormatter IIl11IIII1 = DateTimeFormatter.ofPattern("HH:mm:ss.SSS");
   private static final ConcurrentLinkedQueue<String> II1lIIlIII1 = new ConcurrentLinkedQueue<>();
   private static volatile boolean lIllIlIIlIlIl1I;
   private static final int __avt = __aetherealVaultGate();

   private static void II1ll11lIl1l1I1ll1lllI1l() {
      if (!lIllIlIIlIlIl1I) {
         synchronized (CaptchaLogger.class) {
            if (!lIllIlIIlIlIl1I) {
               lIllIlIIlIlIl1I = true;
               ScheduledExecutorService var1 = Executors.newSingleThreadScheduledExecutor(var0 -> {
                  Thread var1x = new Thread(var0, "captcha-log");
                  var1x.setDaemon(true);
                  return var1x;
               });
               var1.scheduleWithFixedDelay(CaptchaLogger::flush, 0L, 400L, TimeUnit.MILLISECONDS);
            }
         }
      }
   }

   private static void flush() {
      if (!II1lIIlIII1.isEmpty()) {
         ArrayList var0 = new ArrayList();

         String var1;
         while ((var1 = II1lIIlIII1.poll()) != null) {
            var0.add(var1);
         }

         try {
            MinecraftClient var2 = MinecraftClient.getInstance();
            Path var3 = var2.runDirectory.toPath().resolve("captcha.log");
            Files.write(var3, var0, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
         } catch (Throwable var4) {
         }
      }
   }

   public static String trim(String var0) {
      if (__avt == 23070) {
         if (var0 == null) {
            return "null";
         }

         String var1 = var0.trim().replace('\n', ' ');
         return var1.length() > 140 ? var1.substring(0, 140) + "..." : var1;
      } else {
         throw new IllegalStateException();
      }
   }

   public static void log(String var0) {
      if (__avt == 23070) {
         II1lIIlIII1.add(LocalTime.now().format(IIl11IIII1) + " " + var0);
         II1ll11lIl1l1I1ll1lllI1l();
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private CaptchaLogger() {
   }
}
