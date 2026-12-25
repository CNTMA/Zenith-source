package org.zenith;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.registry.Registries;

public final class IIII11ll111l1llIlll1l1IllIl11 {
   public static final float Il1I1I11Il111I11lllllllI1lI11 = -1.0F;
   private final String lII1Ill1IlIIII1lIIl11II1;
   private final String I1l111lIlIllll1Ill1llII1l;
   private final List<IIII11ll111l1llIlll1l1IllIl11.II1Il11l111II11IIl> I11l1ll1IlI1lI1lII1;
   private static final int __avt = 23070;

   public JsonObject save() {
      JsonObject var1 = new JsonObject();
      var1.addProperty("name", this.lII1Ill1IlIIII1lIIl11II1);
      var1.addProperty("server", this.I1l111lIlIllll1Ill1llII1l);
      JsonArray var2 = new JsonArray();

      for (IIII11ll111l1llIlll1l1IllIl11.II1Il11l111II11IIl var4 : this.I11l1ll1IlI1lI1lII1) {
         JsonObject var5 = new JsonObject();
         var5.addProperty("slot", var4.lllllIIII1l1111IllI());
         var5.addProperty("search", var4.search());
         var5.addProperty("item", var4.IIIIIIl1lI1I11lIl11l1IlI1ll11l());
         var5.addProperty("count", var4.count());
         var5.addProperty("price", var4.Ill1I11IIIlI1111lIll());
         var5.addProperty("durability", var4.IlI1I1IIIl111l1I11I());
         var2.add(var5);
      }

      var1.add("slots", var2);
      return var1;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static IIII11ll111l1llIlll1l1IllIl11 II1Il11l111II11IIl(String var0, I11I11lIIIl11l var1) {
      ArrayList var2 = new ArrayList();

      for (int var3 = 0; var3 < 36; var3++) {
         ItemFilter var4 = var1.RenderScreenEvent(var3);
         if (var4 != null && !var4.ClientTickEvent().isEmpty()) {
            var2.add(
               new IIII11ll111l1llIlll1l1IllIl11.II1Il11l111II11IIl(
                  var3,
                  var4.l1llIlll1IIIIll11l1l11lII(),
                  Registries.ITEM.getId(var4.ClientTickEvent().getItem()).toString(),
                  var1.l111IlI1IIIl11I1II1l1l(var3),
                  var1.lIllI1llllIII1(var3),
                  var1.lll111IIIlI1Il1l1Ill1Il1l(var3)
               )
            );
         }
      }

      return new IIII11ll111l1llIlll1l1IllIl11(var0, var1.IllIl11lIIll1111111II1l11l1I(), var2);
   }

   public int size() {
      return this.I11l1ll1IlI1lI1lII1.size();
   }

   public List<IIII11ll111l1llIlll1l1IllIl11.II1Il11l111II11IIl> Ill1I111II1I11I1lI1111lII1() {
      return this.I11l1ll1IlI1lI1lII1;
   }

   public boolean lalNla(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      return false;
   }

   public static IIII11ll111l1llIlll1l1IllIl11 EmoteManager(JsonObject var0) {
      if (var0 != null && var0.has("name")) {
         String var1 = var0.get("name").getAsString();
         if (var1 != null && !var1.isBlank()) {
            String var2 = var0.has("server") ? var0.get("server").getAsString() : null;
            ArrayList var3 = new ArrayList();
            if (var0.has("slots") && var0.get("slots").isJsonArray()) {
               for (JsonElement var5 : var0.getAsJsonArray("slots")) {
                  if (var5.isJsonObject()) {
                     JsonObject var6 = var5.getAsJsonObject();
                     if (var6.has("slot") && var6.has("search")) {
                        var3.add(
                           new IIII11ll111l1llIlll1l1IllIl11.II1Il11l111II11IIl(
                              var6.get("slot").getAsInt(),
                              var6.get("search").getAsString(),
                              var6.has("item") ? var6.get("item").getAsString() : null,
                              var6.has("count") ? var6.get("count").getAsInt() : 1,
                              var6.has("price") ? var6.get("price").getAsLong() : 0L,
                              var6.has("durability") ? var6.get("durability").getAsFloat() : -1.0F
                           )
                        );
                     }
                  }
               }
            }

            return new IIII11ll111l1llIlll1l1IllIl11(var1, var2, var3);
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public int II1Il11l111II11IIl(I11I11lIIIl11l var1) {
      var1.Il11I11IIIl11l1I1();
      int var2 = 0;

      for (IIII11ll111l1llIlll1l1IllIl11.II1Il11l111II11IIl var4 : this.I11l1ll1IlI1lI1lII1) {
         ItemFilter var5 = var1.Il1II11Ill1Il11l1llIl11lIIIIl(var4.search(), var4.IIIIIIl1lI1I11lIl11l1IlI1ll11l());
         if (var5 != null && !var5.ClientTickEvent().isEmpty()) {
            var1.II1Il11l111II11IIl(var4.lllllIIII1l1111IllI(), var5);
            if (var4.count() > 0) {
               var1.JsonFileUtils(var4.lllllIIII1l1111IllI(), var4.count());
            }

            var1.IllI1l1l1(var4.lllllIIII1l1111IllI(), var4.Ill1I11IIIlI1111lIll());
            if (var4.IlI1I1IIIl111l1I11I() >= 0.0F) {
               var1.MojangApi(var4.lllllIIII1l1111IllI(), var4.IlI1I1IIIl111l1I11I());
            }
         } else {
            var2++;
         }
      }

      return var2;
   }

   public boolean lI1llIl1lllIl111Il11l(String var1) {
      return this.I1l111lIlIllll1Ill1llII1l != null && this.I1l111lIlIllll1Ill1llII1l.equals(var1);
   }

   public IIII11ll111l1llIlll1l1IllIl11(String var1, String var2, List<IIII11ll111l1llIlll1l1IllIl11.II1Il11l111II11IIl> var3) {
      this.lII1Ill1IlIIII1lIIl11II1 = var1;
      this.I1l111lIlIllll1Ill1llII1l = var2;
      this.I11l1ll1IlI1lI1lII1 = List.copyOf(var3);
   }

   public String IllIl11lIIll1111111II1l11l1I() {
      if (__avt == 23070) {
         return this.I1l111lIlIllll1Ill1llII1l;
      } else {
         throw new IllegalStateException();
      }
   }

   public String getName() {
      if (__avt == 23070) {
         return this.lII1Ill1IlIIII1lIIl11II1;
      } else {
         throw new IllegalStateException();
      }
   }

   public static final class II1Il11l111II11IIl {
      private final int II1llIIl1ll11;
      private final String l1llIlI111IIl111IIII1III;
      private final String IllII1II11II1Il111II;
      private final int lIllIIlllIl1l;
      private final long lIlll111111l1l1111I1I;
      private final float IlI11llIlll1IllI1IIIlIl1I11;
      private static final int __avt = 23070;

      public int count() {
         return this.lIllIIlllIl1l;
      }

      public String IIIIIIl1lI1I11lIl11l1IlI1ll11l() {
         return this.IllII1II11II1Il111II;
      }

      public String search() {
         return this.l1llIlI111IIl111IIII1III;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.II1llIIl1ll11, this.l1llIlI111IIl111IIII1III, this.IllII1II11II1Il111II, this.lIllIIlllIl1l, this.lIlll111111l1l1111I1I, this.IlI11llIlll1IllI1IIIlIl1I11);
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "slot=" + this.II1llIIl1ll11 + ", " + "search=" + this.l1llIlI111IIl111IIII1III + ", " + "itemId=" + this.IllII1II11II1Il111II + ", " + "count=" + this.lIllIIlllIl1l + ", " + "price=" + this.lIlll111111l1l1111I1I + ", " + "durability=" + this.IlI11llIlll1IllI1IIIlIl1I11 + "]";
      }

      public float IlI1I1IIIl111l1I11I() {
         return this.IlI11llIlll1IllI1IIIlIl1I11;
      }

      public int lllllIIII1l1111IllI() {
         return this.II1llIIl1ll11;
      }

      public II1Il11l111II11IIl(int var1, String var2, String var3, int var4, long var5, float var7) {
         this.II1llIIl1ll11 = var1;
         this.l1llIlI111IIl111IIII1III = var2;
         this.IllII1II11II1Il111II = var3;
         this.lIllIIlllIl1l = var4;
         this.lIlll111111l1l1111I1I = var5;
         this.IlI11llIlll1IllI1IIIlIl1I11 = var7;
      }

      public long Ill1I11IIIlI1111lIll() {
         return this.lIlll111111l1l1111I1I;
      }
   }
}
