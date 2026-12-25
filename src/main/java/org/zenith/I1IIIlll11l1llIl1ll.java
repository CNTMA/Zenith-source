package org.zenith;

import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;
import javax.naming.directory.Attribute;
import javax.naming.directory.Attributes;
import javax.naming.directory.DirContext;
import javax.naming.directory.InitialDirContext;

public final class I1IIIlll11l1llIl1ll {
   private static final int __avt = 23070;

   private I1IIIlll11l1llIl1ll() {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static String l111IlI1IIIl11I1II1l1l(String var0) {
      DirContext var1 = IIlIIII11Il();
      if (var1 != null) {
         try {
            Attributes var2 = var1.getAttributes(var0, new String[]{"A"});
            Attribute var3 = var2.get("a");
            if (var3 != null && var3.size() > 0) {
               String var4 = var3.get(0).toString().trim();
               if (!var4.isEmpty()) {
                  return var4;
               }
            }
         } catch (Throwable var6) {
         }
      }

      try {
         return InetAddress.getByName(var0).getHostAddress();
      } catch (Throwable var5) {
         return null;
      }
   }

   private static String[] II1Il11l111II11IIl(DirContext var0, String var1) {
      try {
         Attributes var2 = var0.getAttributes("_minecraft._tcp." + var1, new String[]{"SRV"});
         Attribute var3 = var2.get("srv");
         if (var3 == null) {
            return null;
         }

         String[] var4 = var3.get().toString().split(" ", 4);
         if (var4.length < 4) {
            return null;
         }

         String var5 = var4[3];
         if (var5.endsWith(".")) {
            var5 = var5.substring(0, var5.length() - 1);
         }

         return new String[]{var5, var4[2]};
      } catch (Throwable var6) {
         return null;
      }
   }

   private static DirContext IIlIIII11Il() {
      if (__avt == 23070) {
         try {
            Hashtable var0 = new Hashtable();
            var0.put("java.naming.factory.initial", "com.sun.jndi.dns.DnsContextFactory");
            var0.put("java.naming.provider.url", "dns:");
            var0.put("com.sun.jndi.dns.timeout.retries", "2");
            var0.put("com.sun.jndi.dns.timeout.initial", "2000");
            return new InitialDirContext(var0);
         } catch (Throwable var1) {
            return null;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public static List<I1IIIlll11l1llIl1ll.II1Il11l111II11IIl> IlIlII1l1lI1I1l1III1llllI1111(List<String> var0) {
      ArrayList var1 = new ArrayList();

      for (String var3 : var0) {
         I1IIIlll11l1llIl1ll.II1Il11l111II11IIl var4 = PacketEvent(var3);
         if (var4 != null) {
            var1.add(var4);
         }
      }

      return var1;
   }

   public static I1IIIlll11l1llIl1ll.II1Il11l111II11IIl PacketEvent(String var0) {
      if (__avt == 23070) {
         String var1 = var0.trim();
         int var2 = 25565;
         int var3 = var1.lastIndexOf(58);
         if (var3 > 0 && var3 == var1.indexOf(58)) {
            try {
               var2 = Integer.parseInt(var1.substring(var3 + 1).trim());
               var1 = var1.substring(0, var3).trim();
            } catch (NumberFormatException var10) {
            }
         }

         if (var1.isEmpty()) {
            return null;
         }

         String var4 = var1;
         int var5 = var2;
         if (var2 == 25565) {
            DirContext var6 = IIlIIII11Il();
            if (var6 != null) {
               String[] var7 = II1Il11l111II11IIl(var6, var1);
               if (var7 != null) {
                  var4 = var7[0];

                  try {
                     var5 = Integer.parseInt(var7[1]);
                  } catch (NumberFormatException var9) {
                  }
               }
            }
         }

         String var11 = l111IlI1IIIl11I1II1l1l(var4);
         return var11 == null ? null : new I1IIIlll11l1llIl1ll.II1Il11l111II11IIl(var4, var5, var11);
      } else {
         throw new IllegalStateException();
      }
   }

   public static final class II1Il11l111II11IIl {
      public final String I111IlIIlI1I1II11;
      public final int lII1l1IIl111IlIl1l11I;
      public final String I1l1l1Illl;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }

      public II1Il11l111II11IIl(String var1, int var2, String var3) {
         this.I111IlIIlI1I1II11 = var1;
         this.lII1l1IIl111IlIl1l11I = var2;
         this.I1l1l1Illl = var3;
      }
   }
}
