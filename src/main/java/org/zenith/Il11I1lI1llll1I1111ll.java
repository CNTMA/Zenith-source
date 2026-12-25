package org.zenith;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

public final class Il11I1lI1llll1I1111ll {
   private static final String I1l1lII1l111 = "onboarding.json";
   private static final int llIIll1II1l1IIll = 1;
   private static Boolean l1I1lI1111I1Il;
   private static final int __avt = 23070;

   public static void reset() {
      l1I1lI1111I1Il = false;
      File var0 = new File(II1Il11l111II11IIl.lIIl11l111lIIl1ll, "onboarding.json");
      if (var0.isFile() && !var0.delete()) {
         l1I1lI1111I1Il = null;
      }
   }

   public static boolean IlI1I11lIlll1111Il() {
      if (__avt == 23070) {
         if (l1I1lI1111I1Il != null) {
            return l1I1lI1111I1Il;
         }

         File var0 = new File(II1Il11l111II11IIl.lIIl11l111lIIl1ll, "onboarding.json");
         if (!var0.isFile()) {
            l1I1lI1111I1Il = false;
            return false;
         }

         try (FileReader var1 = new FileReader(var0)) {
            JsonObject var2 = JsonParser.parseReader(var1).getAsJsonObject();
            l1I1lI1111I1Il = var2.has("version") && var2.get("version").getAsInt() >= 1;
         } catch (Exception var6) {
            l1I1lI1111I1Il = false;
         }

         return l1I1lI1111I1Il;
      } else {
         throw new IllegalStateException();
      }
   }

   private Il11I1lI1llll1I1111ll() {
   }

   public static void complete() {
      if (__avt == 23070) {
         l1I1lI1111I1Il = true;
         JsonObject var0 = new JsonObject();
         var0.addProperty("version", 1);
         var0.addProperty("completedAt", System.currentTimeMillis());
         File var1 = II1Il11l111II11IIl.lIIl11l111lIIl1ll;
         if (var1.isDirectory() || var1.mkdirs()) {
            try (FileWriter var2 = new FileWriter(new File(var1, "onboarding.json"))) {
               new Gson().toJson(var0, var2);
            } catch (Exception var7) {
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
