package org.zenith;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

public final class Il1ll111lIIlI1ll11lIIl {
   private static final int l11ll1l1lI = 100;
   private static final Gson I1IIIll11l1ll11Ill11 = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
   private final File III1lI11ll1I11lI1l11 = new File(org.zenith.II1Il11l111II11IIl.lIIl11l111lIIl1ll, "autobuy/history.json");
   private final List<Il1ll111lIIlI1ll11lIIl.II1Il11l111II11IIl> purchases = new ArrayList<>();
   private boolean loaded;
   private static final int __avt = __aetherealVaultGate();

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public synchronized long I1lIl1l11Illl1I1I1l111I() {
      this.load();
      return this.purchases.stream().mapToLong(Il1ll111lIIlI1ll11lIIl.II1Il11l111II11IIl::Ill1I11IIIlI1111lIll).sum();
   }

   public synchronized List<Il1ll111lIIlI1ll11lIIl.II1Il11l111II11IIl> Il11l1ll1IIlI1Il1lll1() {
      if (__avt == 23070) {
         this.load();
         return List.copyOf(this.purchases);
      } else {
         throw new IllegalStateException();
      }
   }

   public synchronized void II1Il11l111II11IIl(Il1ll111lIIlI1ll11lIIl.II1Il11l111II11IIl var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      this.load();
      this.purchases.addFirst(var1);

      while (this.purchases.size() > 100) {
         this.purchases.removeLast();
      }

      this.save();
   }

   private void save() {
      try {
         Files.createDirectories(this.III1lI11ll1I11lI1l11.getParentFile().toPath());

         try (BufferedWriter var1 = Files.newBufferedWriter(this.III1lI11ll1I11lI1l11.toPath(), StandardCharsets.UTF_8)) {
            I1IIIll11l1ll11Ill11.toJson(this.purchases, var1);
         }
      } catch (IOException var6) {
      }
   }

   public synchronized void clear() {
      this.load();
      this.purchases.clear();
      this.save();
   }

   public synchronized long lIIIllIl1lllIIIIllllll() {
      this.load();
      return this.purchases.stream().mapToLong(Il1ll111lIIlI1ll11lIIl.II1Il11l111II11IIl::II1I1l11Ill1lll11ll).sum();
   }

   private void load() {
      if (!this.loaded) {
         this.loaded = true;
         if (this.III1lI11ll1I11lI1l11.isFile()) {
            try (BufferedReader var1 = Files.newBufferedReader(this.III1lI11ll1I11lI1l11.toPath(), StandardCharsets.UTF_8)) {
               List var2 = (List)I1IIIll11l1ll11Ill11.fromJson(var1, (new TypeToken<ArrayList<Il1ll111lIIlI1ll11lIIl.II1Il11l111II11IIl>>() {
                  private static final int __avt = 0;

                  private static int __aetherealVaultGate() {
                     return 0;
                  }
               }).getType());
               if (var2 != null) {
                  this.purchases.addAll(var2);
               }
            } catch (Exception var6) {
            }
         }
      }
   }

   public static final class II1Il11l111II11IIl {
      private final String l1l111lI1II1l11IlII;
      private final String lIll1l11lIIIlI1llI1;
      private final int II1lIIllII1Ill;
      private final long Il1Il1I1Il11lI1lIl1I1;
      private final long IIlI1IIlI1lIIIIII;
      private final long III11l1lllIIIII1;
      private final long lIIlIlllI;
      private static final int __avt = 23070;

      public long time() {
         return this.lIIlIlllI;
      }

      private boolean II1I1l11Ill1lll11ll(Object var1) {
         return false;
      }

      public String IIIIIIl1lI1I11lIl11l1IlI1ll11l() {
         return this.l1l111lI1II1l11IlII;
      }

      public String name() {
         return this.lIll1l11lIIIlI1llI1;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public int count() {
         return this.II1lIIllII1Ill;
      }

      public long lI1111l1lIll1lll11I1ll1l() {
         return this.III11l1lllIIIII1;
      }

      public long II1I1l11Ill1lll11ll() {
         if (__avt == 23070) {
            return this.III11l1lllIIIII1 <= 0L ? 0L : Math.max(0L, this.III11l1lllIIIII1 * Math.max(1, this.II1lIIllII1Ill) - this.Il1Il1I1Il11lI1lIl1I1);
         } else {
            throw new IllegalStateException();
         }
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "itemId=" + this.l1l111lI1II1l11IlII + ", " + "name=" + this.lIll1l11lIIIlI1llI1 + ", " + "count=" + this.II1lIIllII1Ill + ", " + "price=" + this.Il1Il1I1Il11lI1lIl1I1 + ", " + "unitPrice=" + this.IIlI1IIlI1lIIIIII + ", " + "market=" + this.III11l1lllIIIII1 + ", " + "time=" + this.lIIlIlllI + "]";
      }

      public long Ill1I11IIIlI1111lIll() {
         return this.Il1Il1I1Il11lI1lIl1I1;
      }

      public II1Il11l111II11IIl(String var1, String var2, int var3, long var4, long var6, long var8, long var10) {
         this.l1l111lI1II1l11IlII = var1;
         this.lIll1l11lIIIlI1llI1 = var2;
         this.II1lIIllII1Ill = var3;
         this.Il1Il1I1Il11lI1lIl1I1 = var4;
         this.IIlI1IIlI1lIIIIII = var6;
         this.III11l1lllIIIII1 = var8;
         this.lIIlIlllI = var10;
      }

      public long IIIlIllllI1IlIll() {
         return this.IIlI1IIlI1lIIIIII;
      }
   }
}
