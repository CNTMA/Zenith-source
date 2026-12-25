package org.zenith;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public final class IlllIlllllllIIlI1lI11I11lIll {
   private final Path l1l11l1I1l1II1llII1I11;
   private final Set<String> II1IlllIIl11l = new LinkedHashSet<>();
   private IlllIlllllllIIlI1lI11I11lIll.II1Il11l111II11IIl lI1111l111111ll;
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public Boolean clear() {
      return null;
   }

   public List<String> all() {
      return new ArrayList<>(this.II1IlllIIl11l);
   }

   public boolean Il1lI1l1I1II1I1IIIllI(String var1) {
      String var2 = var1.toLowerCase(Locale.ROOT);
      if (!this.II1IlllIIl11l.remove(var2)) {
         return false;
      }

      if (this.lI1111l111111ll != null) {
         this.lI1111l111111ll.Il11I1lI1llll1I1111ll(var2);
      }

      return true;
   }

   public void clear_R1() {
      this.II1IlllIIl11l.clear();
      if (this.lI1111l111111ll != null) {
         this.lI1111l111111ll.Render2DEvent();
      }
   }

   private void load() {
      JsonObject var1 = JsonFileUtils.l1IIl11lI(this.l1l11l1I1l1II1llII1I11);
      if (var1 != null && var1.has("friends") && var1.get("friends").isJsonArray()) {
         var1.getAsJsonArray("friends").forEach(var1x -> {
            if (var1x.isJsonPrimitive() && this.II1IlllIIl11l.size() < 200) {
               String var2 = var1x.getAsString();
               if (!var2.isBlank() && var2.length() <= 32) {
                  this.II1IlllIIl11l.add(var2.toLowerCase(Locale.ROOT));
               }
            }
         });
      }
   }

   public boolean II1Il11l111II11IIl(Collection<String> var1) {
      LinkedHashSet var2 = new LinkedHashSet();

      for (String var4 : var1) {
         if (var4 != null && !var4.isBlank()) {
            var2.add(var4.toLowerCase(Locale.ROOT));
         }
      }

      if (var2.equals(this.II1IlllIIl11l)) {
         return false;
      }

      if (var2.size() >= this.II1IlllIIl11l.size()) {
         this.II1IlllIIl11l.clear();
         this.II1IlllIIl11l.addAll(var2);
         return true;
      }

      boolean var6 = false;

      for (String var5 : var2) {
         if (this.II1IlllIIl11l.size() >= 200) {
            break;
         }

         var6 |= this.II1IlllIIl11l.add(var5);
      }

      return var6;
   }

   public boolean add(String var1) {
      String var2 = var1.toLowerCase(Locale.ROOT);
      if (!this.isFull() && this.II1IlllIIl11l.add(var2)) {
         if (this.lI1111l111111ll != null) {
            this.lI1111l111111ll.ConfigManager(var2);
         }

         return true;
      } else {
         return false;
      }
   }

   public void II1Il11l111II11IIl(IlllIlllllllIIlI1lI11I11lIll.II1Il11l111II11IIl var1) {
      if (__avt == 23070) {
         this.lI1111l111111ll = var1;
      } else {
         throw new IllegalStateException();
      }
   }

   public int size() {
      return this.II1IlllIIl11l.size();
   }

   public void save() {
      JsonArray var1 = new JsonArray();
      this.II1IlllIIl11l.forEach(var1::add);
      JsonObject var2 = new JsonObject();
      var2.add("friends", var1);
      JsonFileUtils.II1Il11l111II11IIl(this.l1l11l1I1l1II1llII1I11, var2);
   }

   public boolean l1l1I1I1II1Il1l1lI(String var1) {
      if (__avt == 23070) {
         return var1 != null && !this.II1IlllIIl11l.isEmpty() ? this.II1IlllIIl11l.contains(var1.toLowerCase(Locale.ROOT)) : false;
      } else {
         throw new IllegalStateException();
      }
   }

   public boolean isFull() {
      return this.II1IlllIIl11l.size() >= 200;
   }

   public IlllIlllllllIIlI1lI11I11lIll(Path var1) {
      this.l1l11l1I1l1II1llII1I11 = var1.resolve("nexus-friends.json");
      this.load();
   }

   public interface II1Il11l111II11IIl {
      void ConfigManager(String var1);

      void Il11I1lI1llll1I1111ll(String var1);

      void Render2DEvent();
   }
}
