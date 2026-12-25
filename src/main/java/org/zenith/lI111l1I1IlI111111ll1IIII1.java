package org.zenith;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.ThreadLocalRandom;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public final class lI111l1I1IlI111111ll1IIII1 {
   private static final String un = "https://api.zenithdlc.com/beacon";
   private static final long uo = 120000L;
   private final IllI1l1llIll1lIl11 up = new IllI1l1llIll1lIl11();
   private final HttpClient uq = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10L)).build();
   private final String ur;
   private final String us;
   private final String ut;
   private final byte[] uu;
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void lllIl1lIl111() {
      while (true) {
         try {
            this.tick();
         } catch (Throwable var5) {
         }

         long var1 = ThreadLocalRandom.current().nextLong(0L, 30000L);

         try {
            Thread.sleep(120000L + var1);
         } catch (InterruptedException var4) {
            return;
         }
      }
   }

   private void tick() {
      long var1 = this.up.IlII1111I11ll111llIlIl1I();
      long var3 = ThreadLocalRandom.current().nextLong();
      long var5 = Instant.now().getEpochSecond();
      String var7 = Long.toUnsignedString(var1);
      String var8 = Long.toUnsignedString(var3);
      String var9 = this.ur + "|" + this.us + "|" + this.ut + "|" + var7 + "|" + var8 + "|" + var5;
      String var10 = l1IIl11lI(this.uu, var9);
      String var11 = "{\"uid\":\""
         + lIIIl1IllIlIIll1II(this.ur)
         + "\",\"hwid\":\""
         + lIIIl1IllIlIIll1II(this.us)
         + "\",\"build_hash\":\""
         + lIIIl1IllIlIIll1II(this.ut)
         + "\",\"taint\":"
         + var7
         + ",\"nonce\":"
         + var8
         + ",\"ts\":"
         + var5
         + ",\"sig\":\""
         + var10
         + "\"}";
      HttpRequest var12 = HttpRequest.newBuilder(URI.create("https://api.zenithdlc.com/beacon"))
         .timeout(Duration.ofSeconds(10L))
         .header("content-type", "application/json")
         .POST(BodyPublishers.ofString(var11, StandardCharsets.UTF_8))
         .build();
      this.uq.sendAsync(var12, BodyHandlers.discarding());
   }

   static String l1IIl11lI(byte[] var0, String var1) {
      try {
         Mac var2 = Mac.getInstance("HmacSHA256");
         var2.init(new SecretKeySpec(var0, "HmacSHA256"));
         byte[] var3 = var2.doFinal(var1.getBytes(StandardCharsets.UTF_8));
         StringBuilder var4 = new StringBuilder(var3.length * 2);

         for (byte var8 : var3) {
            var4.append(Character.forDigit(var8 >> 4 & 15, 16)).append(Character.forDigit(var8 & 15, 16));
         }

         return var4.toString();
      } catch (Exception var9) {
         return "";
      }
   }

   public lI111l1I1IlI111111ll1IIII1(String var1, String var2, byte[] var3, String var4, String var5) {
      this.ur = var1;
      this.us = var2;
      this.uu = var3;
      this.ut = var5 == null ? "" : var5;
      l1l1II11lllll.II1Il11l111II11IIl(this.up, new lIIl1IIllI1llll1llIlII(var4, var5));
   }

   public void start() {
      Thread var1 = new Thread(this::lllIl1lIl111, "zenith-beacon");
      var1.setDaemon(true);
      var1.start();
   }

   public static void ll11lIllIlI1IlI1I111111IlIlIll(String var0) {
      if (__avt == 23070) {
         try {
            String var1 = System.getenv("ZENITH_BEACON_KEY");
            if (var1 == null || var1.isBlank()) {
               return;
            }

            byte[] var2 = I1lllI1I1IIl1l1(var1.trim());
            if (var2.length == 0) {
               return;
            }

            String var3 = System.getenv("ZENITH_BEACON_UID");
            if (var3 == null || var3.isBlank()) {
               var3 = var0 == null ? "" : var0;
            }

            String var4 = System.getenv("ZENITH_BEACON_HWID");
            String var5 = System.getenv("ZENITH_BEACON_EXPECTED_HASH");
            String var6 = System.getenv("ZENITH_BEACON_BUILD_HASH");
            new lI111l1I1IlI111111ll1IIII1(var3, var4 == null ? "" : var4, var2, var5 == null ? "" : var5, var6 == null ? "" : var6).start();
         } catch (Throwable var7) {
         }
      } else {
         throw new IllegalStateException();
      }
   }

   static String lIIIl1IllIlIIll1II(String var0) {
      return var0 == null ? "" : var0.replace("\\", "\\\\").replace("\"", "\\\"");
   }

   private static byte[] I1lllI1I1IIl1l1(String var0) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      int var1 = var0.length();
      if (var1 % 2 != 0) {
         return new byte[0];
      }

      byte[] var2 = new byte[var1 / 2];

      for (byte var3 = 0; var3 < var1; var3 += 2) {
         int var4 = Character.digit(var0.charAt(var3), 16);
         int var5 = Character.digit(var0.charAt(var3 + 1), 16);
         if (var4 < 0 || var5 < 0) {
            return new byte[0];
         }

         var2[var3 / 2] = (byte)(var4 << 4 | var5);
      }

      return var2;
   }
}
