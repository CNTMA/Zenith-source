package org.zenith.client.modules.impl.player;

import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

final class IllI1l1l1 {
   private static final DateTimeFormatter lIl1IIl1llIIIllI1 = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");
   private static final DateTimeFormatter IIll11lI1l1lII1lIl11lI = DateTimeFormatter.ofPattern("HH:mm:ss.SSS");
   private static BufferedWriter lIl11lI11l;
   private static File file;
   private static final int __avt = __aetherealVaultGate();

   static File IlI11l111() {
      if (__avt == 23070) {
         stop();

         try {
            File var0 = new File(org.zenith.II1Il11l111II11IIl.lIIl11l111lIIl1ll, "logs");
            var0.mkdirs();
            file = new File(var0, "chestsorter-" + LocalDateTime.now().format(lIl1IIl1llIIIllI1) + ".log");
            lIl11lI11l = Files.newBufferedWriter(file.toPath(), StandardCharsets.UTF_8);
            return file;
         } catch (IOException var1) {
            lIl11lI11l = null;
            file = null;
            return null;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   static void Animation(int var0, String var1) {
      if (__avt == 23070) {
         if (lIl11lI11l != null) {
            try {
               lIl11lI11l.write(LocalDateTime.now().format(IIll11lI1l1lII1lIl11lI));
               lIl11lI11l.write(" t");
               lIl11lI11l.write(Integer.toString(var0));
               lIl11lI11l.write("  ");
               lIl11lI11l.write(var1);
               lIl11lI11l.newLine();
               lIl11lI11l.flush();
            } catch (IOException var3) {
               stop();
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private IllI1l1l1() {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   static void stop() {
      if (lIl11lI11l != null) {
         try {
            lIl11lI11l.close();
         } catch (IOException var1) {
         }
      }

      lIl11lI11l = null;
   }
}
