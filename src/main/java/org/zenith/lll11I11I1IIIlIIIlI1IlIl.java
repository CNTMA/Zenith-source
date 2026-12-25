package org.zenith;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class lll11I11I1IIIlIIIlI1IlIl {
   private final List<IIII11ll111l1llIlll1l1IllIl11> Il1lI1IIl1lIlII1II1lI1IIl1 = new ArrayList<>();
   private boolean lI1lI1111l11lIlIl11llllIII;
   private static final int __avt = 23070;

   public IIII11ll111l1llIlll1l1IllIl11 Il11I1lI1llll1I1111ll(String var1, String var2) {
      if (__avt == 23070) {
         this.I1llIIIII11llIIl();

         for (IIII11ll111l1llIlll1l1IllIl11 var4 : this.Il1lI1IIl1lIlII1II1lI1IIl1) {
            if (var4.lI1llIl1lllIl111Il11l(var2) && var4.getName().equalsIgnoreCase(var1)) {
               return var4;
            }
         }

         return null;
      } else {
         throw new IllegalStateException();
      }
   }

   private static IIII11ll111l1llIlll1l1IllIl11 IllI1l1l1(IllllI1lIIIIl1I1lll111 var0) {
      ArrayList var1 = new ArrayList();

      for (IIIlIIllI1I1lI111I11lIl1lIIl var3 : var0.IIll11IIl11l11IlllIlIIl1Il1()) {
         if (var3 != null && var3.l1llIlll1IIIIll11l1l11lII() != null && !var3.l1llIlll1IIIIll11l1l11lII().isBlank()) {
            var1.add(
               new IIII11ll111l1llIlll1l1IllIl11.II1Il11l111II11IIl(
                  var3.IIIl1lllllIl1lIIIlI1lI(),
                  var3.l1llIlll1IIIIll11l1l11lII(),
                  var3.llIIIIllIIl11l11I1llll1I11I(),
                  var3.lIlI1I11111I11lI1(),
                  var3.I1llIlIl1lIlllIIllIll1(),
                  -1.0F
               )
            );
         }
      }

      return new IIII11ll111l1llIlll1l1IllIl11(var0.getName(), normalize(var0.IllIl11lIIll1111111II1l11l1I()), var1);
   }

   public IIII11ll111l1llIlll1l1IllIl11 l11Il1Il1IIl(String var1, String var2) {
      return null;
   }

   public JsonArray II1l111II1Il11II111llllIl1() {
      this.I1llIIIII11llIIl();
      JsonArray var1 = new JsonArray();

      for (IIII11ll111l1llIlll1l1IllIl11 var3 : this.Il1lI1IIl1lIlII1II1lI1IIl1) {
         var1.add(var3.save());
      }

      return var1;
   }

   public boolean l1I1IlllIlI(IIII11ll111l1llIlll1l1IllIl11 var1) {
      return var1 != null && this.Il1lI1IIl1lIlII1II1lI1IIl1.remove(var1);
   }

   public String l11Il1Il1IIl_R1(String var1, String var2) {
      this.I1llIIIII11llIIl();
      if (this.Il11I1lI1llll1I1111ll(var1, var2) == null) {
         return var1;
      }

      for (int var3 = 2; var3 < 1000; var3++) {
         String var4 = var1 + " " + var3;
         if (this.Il11I1lI1llll1I1111ll(var4, var2) == null) {
            return var4;
         }
      }

      return var1 + " " + System.currentTimeMillis();
   }

   private void I1llIIIII11llIIl() {
      if (!this.lI1lI1111l11lIlIl11llllIII) {
         this.lI1lI1111l11lIlIl11llllIII = true;
         I1IIIIl1lIIlI1Il1lIl1lIII1lI var1 = II1Il11l111II11IIl.l1I1IlllIlI() == null ? null : II1Il11l111II11IIl.l1I1IlllIlI().I1lIIII1III1lIlIl1l();
         if (var1 != null) {
            for (IllllI1lIIIIl1I1lll111 var3 : var1.lIlll111lIlll1l1l111lI1lI1()) {
               if (var3 != null && var3.getName() != null && !var3.getName().isBlank()) {
                  this.Il1lI1IIl1lIlII1II1lI1IIl1.add(IllI1l1l1(var3));
               }
            }
         }
      }
   }

   public List<IIII11ll111l1llIlll1l1IllIl11> lI1lIIlIIll11llllll11(String var1) {
      if (__avt == 23070) {
         this.I1llIIIII11llIIl();
         ArrayList var2 = new ArrayList();

         for (IIII11ll111l1llIlll1l1IllIl11 var4 : this.Il1lI1IIl1lIlII1II1lI1IIl1) {
            if (var4.lI1llIl1lllIl111Il11l(var1)) {
               var2.add(var4);
            }
         }

         return var2;
      } else {
         throw new IllegalStateException();
      }
   }

   public void l11II1IIl1IIlIll1IIl(JsonArray var1) {
      this.lI1lI1111l11lIlIl11llllIII = true;
      this.Il1lI1IIl1lIlII1II1lI1IIl1.clear();
      if (var1 != null) {
         for (JsonElement var3 : var1) {
            if (var3.isJsonObject()) {
               IIII11ll111l1llIlll1l1IllIl11 var4 = IIII11ll111l1llIlll1l1IllIl11.EmoteManager(var3.getAsJsonObject());
               if (var4 != null) {
                  this.Il1lI1IIl1lIlII1II1lI1IIl1.add(var4);
               }
            }
         }
      }
   }

   private static String normalize(String var0) {
      if (var0 == null) {
         return "HolyWorld";
      }

      String var1 = var0.toLowerCase(Locale.ROOT);
      return var1.startsWith("funtime") ? "Funtime 1.21" : "HolyWorld";
   }

   public void II1Il11l111II11IIl(IIII11ll111l1llIlll1l1IllIl11 var1) {
      if (var1 != null) {
         this.I1llIIIII11llIIl();
         IIII11ll111l1llIlll1l1IllIl11 var2 = this.Il11I1lI1llll1I1111ll(var1.getName(), var1.IllIl11lIIll1111111II1l11l1I());
         if (var2 != null) {
            this.Il1lI1IIl1lIlII1II1lI1IIl1.set(this.Il1lI1IIl1lIlII1II1lI1IIl1.indexOf(var2), var1);
         } else {
            this.Il1lI1IIl1lIlII1II1lI1IIl1.add(var1);
         }
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
