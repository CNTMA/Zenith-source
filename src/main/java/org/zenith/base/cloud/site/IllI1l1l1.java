package org.zenith.base.cloud.site;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import org.zenith.CloudManager;

public final class IllI1l1l1 {
   private static final Map<String, String> l1ll1III1IlI11I11llI = new LinkedHashMap<>();
   private static final int __avt = __aetherealVaultGate();

   static {
      l1ll1III1IlI11I11llI.put("funtime.su", "FunTime");
      l1ll1III1IlI11I11llI.put("funtime.ru", "FunTime");
      l1ll1III1IlI11I11llI.put("holyworld.ru", "HolyWorld");
      l1ll1III1IlI11I11llI.put("reallyworld.ru", "ReallyWorld");
      l1ll1III1IlI11I11llI.put("masedworld.net", "MasedWorld");
      l1ll1III1IlI11I11llI.put("mineblaze.net", "MineBlaze");
      l1ll1III1IlI11I11llI.put("cheatmine.ru", "CheatMine");
      l1ll1III1IlI11I11llI.put("dexland.ru", "DexLand");
      l1ll1III1IlI11I11llI.put("simpleage.ru", "SimpleAge");
      l1ll1III1IlI11I11llI.put("hypixel.net", "Hypixel");
      l1ll1III1IlI11I11llI.put("2b2t.org", "2b2t");
   }

   public static String I1I1lI111lII1(String var0, String var1) {
      String var2 = normalize(var0);
      if (var2.startsWith("funtime.") && lI1II1ll1IIlI1l1lIl1(var1)) {
         StringBuilder var3 = new StringBuilder();

         for (int var4 = 0; var4 < var1.length(); var4++) {
            char var5 = var1.charAt(var4);
            if (var5 >= '0' && var5 <= '9') {
               var3.append(var5);
            } else if (var3.length() > 0) {
               break;
            }
         }

         return var3.length() != 0 && var3.length() <= 4 ? "/an" + var3 : "";
      } else {
         return "";
      }
   }

   public static String normalize(String var0) {
      if (__avt == 23070) {
         if (var0 == null) {
            return "";
         }

         String var1 = var0.trim().toLowerCase(Locale.ROOT);
         if (!var1.isEmpty() && !var1.startsWith("singleplayer") && !var1.equals("realms")) {
            if (var1.endsWith(":25565")) {
               var1 = var1.substring(0, var1.length() - 6);
            }

            return CloudManager.IlII1lII1lIIIll(var1);
         } else {
            return var1;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public static boolean lI1II1ll1IIlI1l1lIl1(String var0) {
      if (var0 != null && !var0.isBlank()) {
         String var1 = var0.toLowerCase(Locale.ROOT);
         return var1.contains("анарх") || var1.contains("anarch");
      } else {
         return false;
      }
   }

   public static String I1IlII1l1l1lll(String var0) {
      if (var0 == null) {
         return "";
      }

      StringBuilder var1 = new StringBuilder(var0.length());
      boolean var2 = false;

      for (int var3 = 0; var3 < var0.length() && var1.length() < 24; var3++) {
         char var4 = var0.charAt(var3);
         boolean var5 = Character.isLetterOrDigit(var4) || var4 == '-' || var4 == '_' || var4 == '.' || var4 == '#';
         if (var5) {
            var1.append(var4);
            var2 = false;
         } else if (!var2 && var1.length() > 0) {
            var1.append(' ');
            var2 = true;
         }
      }

      return var1.toString().strip();
   }

   public static String lIll1Il1lll111l11l1I1llllI(String var0, String var1) {
      String var2 = display(var0);
      String var3 = I1IlII1l1l1lll(var1);
      if (var2.isEmpty()) {
         return var3;
      } else {
         return !var3.isEmpty() && !var3.equalsIgnoreCase(var2) ? var2 + " · " + var3 : var2;
      }
   }

   private IllI1l1l1() {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static String display(String var0) {
      if (__avt == 23070) {
         String var1 = normalize(var0);
         if (var1.isEmpty()) {
            return "";
         }

         if (var1.startsWith("singleplayer")) {
            return "одиночная игра";
         }

         if (var1.equals("realms")) {
            return "Realms";
         }

         String var2 = l1ll1III1IlI11I11llI.get(var1);
         return var2 == null ? var1 : var2;
      } else {
         throw new IllegalStateException();
      }
   }
}
