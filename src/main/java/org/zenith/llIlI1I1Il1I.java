package org.zenith;

import java.net.http.HttpClient;
import java.net.http.HttpClient.Redirect;
import java.time.Duration;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class llIlI1I1Il1I {
   private static final Map<String, HttpClient> Hy = new ConcurrentHashMap<>();
   private static final int __avt = __aetherealVaultGate();

   private llIlI1I1Il1I() {
   }

   public static HttpClient II1Il11l111II11IIl(Duration var0, Redirect var1) {
      if (__avt == 23070) {
         String var2 = var0.toMillis() + ":" + var1;
         return Hy.computeIfAbsent(var2, var2x -> HttpClient.newBuilder().connectTimeout(var0).followRedirects(var1).build());
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static HttpClient II1Il11l111II11IIl(Duration var0) {
      if (__avt == 23070) {
         return II1Il11l111II11IIl(var0, Redirect.NEVER);
      } else {
         throw new IllegalStateException();
      }
   }
}
