package org.zenith;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.time.LocalDate;
import java.time.temporal.WeekFields;
import java.util.Locale;

public class lII1l1l11IllII1lIllIIlIlIIl111 {
   private static final String II11IIIl11ll1lIIl1IIIIII = "protection.zenith";
   private static final String IlII1I1Ill1IIlll111I1Il11lI1I = "playTimeZnth";
   private final File l1I1111Il1lllI1111lIIl = new File(II1Il11l111II11IIl.lIIl11l111lIIl1ll, "protection.zenith");
   private final long l1Il11ll111I1IIl1Il1lll1l = System.currentTimeMillis();
   private long lIl11ll11IlI1lIlIIlllIlIll1lI;
   private long l1IlI11ll1l11II11;
   private String IIl11Ill = this.llIllI1I1Il1IlIl1I1I1I1lIlI();
   private static final int __avt = 23070;

   public long lI1II11lIl11IlI1Ill1I1III() {
      return this.lIl11ll11IlI1lIlIIlllIlIll1lI + this.Il1IIl111IIll1III();
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void load() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (!this.l1I1111Il1lllI1111lIIl.exists()) {
         this.lIl11ll11IlI1lIlIIlllIlIll1lI = 0L;
         this.l1IlI11ll1l11II11 = 0L;
      } else {
         try (BufferedReader var1 = new BufferedReader(new FileReader(this.l1I1111Il1lllI1111lIIl))) {
            String var2 = var1.readLine();
            if (var2 == null || var2.isEmpty()) {
               this.lIl11ll11IlI1lIlIIlllIlIll1lI = 0L;
               this.l1IlI11ll1l11II11 = 0L;
            } else {
               String var3 = llIlIl1lllI1III1I.lIl11I1111lIll1lIll(var2, "playTimeZnth");
               Gson var4 = new Gson();
               JsonObject var5 = (JsonObject)var4.fromJson(var3, JsonObject.class);
               if (var5 != null) {
                  this.lIl11ll11IlI1lIlIIlllIlIll1lI = var5.has("totalSeconds") ? var5.get("totalSeconds").getAsLong() : 0L;
                  if (var5.has("weeklyData")) {
                     JsonObject var6 = var5.getAsJsonObject("weeklyData");
                     this.l1IlI11ll1l11II11 = var6.has(this.IIl11Ill) ? var6.get(this.IIl11Ill).getAsLong() : 0L;
                  }
               } else {
                  this.lIl11ll11IlI1lIlIIlllIlIll1lI = 0L;
                  this.l1IlI11ll1l11II11 = 0L;
               }
            }
         } catch (Exception var9) {
            this.lIl11ll11IlI1lIlIIlllIlIll1lI = 0L;
            this.l1IlI11ll1l11II11 = 0L;
         }
      }
   }

   private String llIllI1I1Il1IlIl1I1I1I1lIlI() {
      if (__avt == 23070) {
         LocalDate var1 = LocalDate.now();
         WeekFields var2 = WeekFields.of(Locale.getDefault());
         int var3 = var1.get(var2.weekOfWeekBasedYear());
         int var4 = var1.get(var2.weekBasedYear());
         return var4 + "-freeLookSetting" + var3;
      } else {
         throw new IllegalStateException();
      }
   }

   public static String IlII1lII1lIIIll(long var0) {
      long var2 = var0 / 3600L;
      long var4 = var0 % 3600L / 60L;
      return var2 > 0L ? var2 + "h " + var4 + "m" : var4 + "m";
   }

   public void save() {
      long var1 = this.Il1IIl111IIll1III();
      long var3 = this.lIl11ll11IlI1lIlIIlllIlIll1lI + var1;
      String var5 = this.llIllI1I1Il1IlIl1I1I1I1lIlI();
      long var6;
      if (var5.equals(this.IIl11Ill)) {
         var6 = this.l1IlI11ll1l11II11 + var1;
      } else {
         var6 = var1;
      }

      JsonObject var8 = new JsonObject();
      var8.addProperty("totalSeconds", var3);
      JsonObject var9 = new JsonObject();
      var9.addProperty(var5, var6);
      var8.add("weeklyData", var9);

      try {
         String var10 = new Gson().toJson(var8);
         String var11 = llIlIl1lllI1III1I.lIl1IllIII1lI(var10, "playTimeZnth");

         try (FileWriter var12 = new FileWriter(this.l1I1111Il1lllI1111lIIl)) {
            var12.write(var11);
         }
      } catch (Exception var17) {
      }
   }

   public long lII11I1I1lI111l1I1l1lII() {
      String var1 = this.llIllI1I1Il1IlIl1I1I1I1lIlI();
      return var1.equals(this.IIl11Ill) ? this.l1IlI11ll1l11II11 + this.Il1IIl111IIll1III() : this.Il1IIl111IIll1III();
   }

   public long Il1IIl111IIll1III() {
      return (System.currentTimeMillis() - this.l1Il11ll111I1IIl1Il1lll1l) / 1000L;
   }

   public lII1l1l11IllII1lIllIIlIlIIl111() {
      this.load();
   }
}
