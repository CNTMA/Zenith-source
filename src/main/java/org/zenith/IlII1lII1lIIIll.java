package org.zenith;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.runtime.ObjectMethods;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;

public final class IlII1lII1lIIIll {
   private static final String ll1IIl1l1IlIIIl = "presets.json";
   private static final int lIIIlI111I1I = 64;
   private static final int IIlII11l1I1I11ll = 32;
   private final Path lIIl111111l1I11l11I11l1l1Il;
   private final List<IlII1lII1lIIIll.II1Il11l111II11IIl> lIIIII1IIlIll1Il11 = new ArrayList<>();
   private static final int __avt = 23070;

   public boolean Il1lI1l1I1II1I1IIIllI(String var1) {
      int var2 = this.indexOf(var1);
      if (var2 < 0) {
         return false;
      }

      this.lIIIII1IIlIll1Il11.remove(var2);
      this.l1l11Il1l11IlllIIllI();
      return true;
   }

   public String IlI1IllI111lllllIIlllIll() {
      for (int var1 = 1; var1 <= 65; var1++) {
         String var2 = "Набор " + var1;
         if (this.indexOf(var2) < 0) {
            return var2;
         }
      }

      return "Набор";
   }

   public int size() {
      if (__avt == 23070) {
         return this.lIIIII1IIlIll1Il11.size();
      } else {
         throw new IllegalStateException();
      }
   }

   public List<IlII1lII1lIIIll.II1Il11l111II11IIl> all() {
      if (__avt == 23070) {
         return List.copyOf(this.lIIIII1IIlIll1Il11);
      } else {
         throw new IllegalStateException();
      }
   }

   private void l1l11Il1l11IlllIIllI() {
      JsonObject var1 = new JsonObject();
      JsonArray var2 = new JsonArray();

      for (IlII1lII1lIIIll.II1Il11l111II11IIl var4 : this.lIIIII1IIlIll1Il11) {
         JsonObject var5 = new JsonObject();
         var5.addProperty("name", var4.name());
         JsonArray var6 = new JsonArray();

         for (String var8 : var4.IIlI1lIlI1I1l1I11l1lII1IIlI()) {
            var6.add(var8);
         }

         var5.add("items", var6);
         var2.add(var5);
      }

      var1.add("presets", var2);
      lllllll1II111IlII1.II1Il11l111II11IIl(this.lIIl111111l1I11l11I11l1l1Il, var1);
   }

   public boolean II1Il11l111II11IIl(String var1, Collection<String> var2) {
      String var3 = clean(var1);
      if (!var3.isEmpty() && var2 != null && !var2.isEmpty()) {
         List var4 = List.copyOf(new LinkedHashSet(var2));
         int var5 = this.indexOf(var3);
         if (var5 >= 0) {
            this.lIIIII1IIlIll1Il11.set(var5, new IlII1lII1lIIIll.II1Il11l111II11IIl(var3, var4));
            this.l1l11Il1l11IlllIIllI();
            return true;
         }

         if (this.isFull()) {
            return false;
         }

         this.lIIIII1IIlIll1Il11.add(new IlII1lII1lIIIll.II1Il11l111II11IIl(var3, var4));
         this.l1l11Il1l11IlllIIllI();
         return true;
      } else {
         return false;
      }
   }

   public IlII1lII1lIIIll.II1Il11l111II11IIl IlllIl1IIII(String var1) {
      int var2 = this.indexOf(var1);
      return var2 < 0 ? null : this.lIIIII1IIlIll1Il11.get(var2);
   }

   private void load() {
      JsonObject var1 = lllllll1II111IlII1.l1IIl11lI(this.lIIl111111l1I11l11I11l1l1Il);
      if (var1 != null && var1.has("presets") && var1.get("presets").isJsonArray()) {
         for (JsonElement var3 : var1.getAsJsonArray("presets")) {
            if (var3.isJsonObject()) {
               JsonObject var4 = var3.getAsJsonObject();
               String var5 = var4.has("name") && var4.get("name").isJsonPrimitive() ? clean(var4.get("name").getAsString()) : "";
               if (!var5.isEmpty() && var4.has("items") && var4.get("items").isJsonArray()) {
                  ArrayList var6 = new ArrayList();

                  for (JsonElement var8 : var4.getAsJsonArray("items")) {
                     if (var8.isJsonPrimitive()) {
                        var6.add(var8.getAsString());
                     }
                  }

                  if (!var6.isEmpty() && this.lIIIII1IIlIll1Il11.size() < 64) {
                     this.lIIIII1IIlIll1Il11.add(new IlII1lII1lIIIll.II1Il11l111II11IIl(var5, var6));
                  }
               }
            }
         }
      }
   }

   private int indexOf(String var1) {
      String var2 = clean(var1).toLowerCase(Locale.ROOT);
      if (var2.isEmpty()) {
         return -1;
      }

      for (int var3 = 0; var3 < this.lIIIII1IIlIll1Il11.size(); var3++) {
         if (this.lIIIII1IIlIll1Il11.get(var3).name().toLowerCase(Locale.ROOT).equals(var2)) {
            return var3;
         }
      }

      return -1;
   }

   public boolean isFull() {
      return this.lIIIII1IIlIll1Il11.size() >= 64;
   }

   public IlII1lII1lIIIll(Path var1) {
      this.lIIl111111l1I11l11I11l1l1Il = var1.resolve("presets.json");
      this.load();
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static String clean(String var0) {
      if (var0 == null) {
         return "";
      }

      String var1 = var0.strip();
      return var1.length() > 32 ? var1.substring(0, 32).strip() : var1;
   }

   public static final class II1Il11l111II11IIl {
      private final String II1I1III1IIlI1IlI;
      private final List<String> lllIIll1IIIIllllI1111111ll;
      private static final int __avt = 23070;

      public List<String> IIlI1lIlI1I1l1I11l1lII1IIlI() {
         return this.lllIIll1IIIIllllI1111111ll;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "name=" + this.II1I1III1IIlI1IlI + ", " + "items=" + this.lllIIll1IIIIllllI1111111ll + "]";
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.II1I1III1IIlI1IlI, this.lllIIll1IIIIllllI1111111ll);
      }

      public II1Il11l111II11IIl(String var1, List<String> var2) {
         var2 = List.copyOf(var2);
         this.II1I1III1IIlI1IlI = var1;
         this.lllIIll1IIIIllllI1111111ll = var2;
      }

      public String name() {
         return this.II1I1III1IIlI1IlI;
      }
   }
}
