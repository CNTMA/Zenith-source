package org.zenith;

import java.net.InetAddress;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Locale;

public final class lI1Il11I1IIlII1IIIlI111lI11 {
   private static volatile byte[] vf;
   private static final int __avt = 23070;

   private static byte[] Il11111I1lIIIII1() {
      if (__avt == 23070) {
         StringBuilder var0 = new StringBuilder(256);
         l1I1IlllIlI(var0, "os", System.getProperty("os.name"));
         l1I1IlllIlI(var0, "arch", System.getProperty("os.arch"));
         l1I1IlllIlI(var0, "user", System.getProperty("user.name"));
         l1I1IlllIlI(var0, "cpu", Integer.toString(Runtime.getRuntime().availableProcessors()));

         try {
            l1I1IlllIlI(var0, "host", InetAddress.getLocalHost().getHostName());
         } catch (Exception var3) {
            l1I1IlllIlI(var0, "host", "?");
         }

         l1I1IlllIlI(var0, "mguid", l111IlIIlII1lIlllI1lIIl1());

         try {
            MessageDigest var1 = MessageDigest.getInstance("SHA-256");
            return var1.digest(var0.toString().getBytes(StandardCharsets.UTF_8));
         } catch (Exception var2) {
            throw new RuntimeException("SHA-256 unavailable", var2);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private lI1Il11I1IIlII1IIIlI111lI11() {
   }

   public static byte[] l1l11IlII() {
      if (__avt == 23070) {
         byte[] var0 = vf;
         if (var0 != null) {
            return (byte[])var0.clone();
         }

         synchronized (lI1Il11I1IIlII1IIIlI111lI11.class) {
            if (vf == null) {
               vf = Il11111I1lIIIII1();
            }

            return (byte[])vf.clone();
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static String l111IlIIlII1lIlllI1lIIl1() {
      String var0 = System.getProperty("os.name", "");
      if (!var0.toLowerCase(Locale.ROOT).contains("win")) {
         return "nonwin";
      }

      try {
         Process var1 = new ProcessBuilder("reg", "query", "HKLM\\SOFTWARE\\Microsoft\\Cryptography", "/v", "MachineGuid").redirectErrorStream(true).start();
         byte[] var2 = var1.getInputStream().readAllBytes();
         var1.waitFor();
         String var3 = new String(var2, StandardCharsets.UTF_8);
         int var4 = var3.indexOf("REG_SZ");
         if (var4 >= 0) {
            return var3.substring(var4 + 6).trim();
         }
      } catch (Exception var5) {
      }

      return "noguid";
   }

   private static void l1I1IlllIlI(StringBuilder var0, String var1, String var2) {
      var0.append(var1).append('=').append(var2 == null ? "" : var2.toLowerCase(Locale.ROOT)).append('\n');
   }
}
