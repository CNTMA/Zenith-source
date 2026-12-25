package org.zenith;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class l11l1IIlIlIl1l1llIl1Illl1 {
   public static final int l1lIIlIIl1lllIlIlll1l1lI = 5;
   private static final int IIll1I1111Il1l1llllll1I1Illll1 = 3000;
   private final II1lI1IlII1l1ll1 llII1I1IlIlll111IlllIll;
   private boolean l1111II11I1I1lIl1ll1IIl1I1;
   private int lI1I11II1l;
   private lI11ll1II111 lIIIIll1111;
   private int lIIl1l1II;
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public int IllI1l1l1(l1IlIII1I1l11l1l11 var1, llll1lI1lIll1Il11IIII11I1l var2, int var3) {
      if (var1 != null && var3 > 0 && this.II1Il11l111II11IIl(var1, 1, var2).I1lll1Il1I1IlIlIIll()) {
         int var4 = 1;
         int var5 = -1;

         while (var4 < var3) {
            int var6 = Math.min(var3, var4 * 2);
            if (!this.II1Il11l111II11IIl(var1, var6, var2).I1lll1Il1I1IlIlIIll()) {
               var5 = var6;
               break;
            }

            var4 = var6;
         }

         if (var5 == -1) {
            return var4;
         }

         while (var5 - var4 > 1) {
            int var7 = var4 + (var5 - var4) / 2;
            if (this.II1Il11l111II11IIl(var1, var7, var2).I1lll1Il1I1IlIlIIll()) {
               var4 = var7;
            } else {
               var5 = var7;
            }
         }

         return var4;
      } else {
         return 0;
      }
   }

   public l11l1IIlIlIl1l1llIl1Illl1(II1lI1IlII1l1ll1 var1) {
      this.llII1I1IlIlll111IlllIll = var1;
   }

   public ll1lIlI11I1l11lll1ll II1Il11l111II11IIl(l1IlIII1I1l11l1l11 var1, int var2, llll1lI1lIll1Il11IIII11I1l var3) {
      this.lI1I11II1l = 0;
      this.lIIIIll1111 = null;
      this.lIIl1l1II = 0;
      if (var1 != null && var2 > 0) {
         l11l1IIlIlIl1l1llIl1Illl1.II1Il11l111II11IIl var4 = new l11l1IIlIlIl1l1llIl1Illl1.II1Il11l111II11IIl(var3.ll1lI1IIllIlIl(), new ArrayList<>());
         HashSet var5 = new HashSet();
         var5.add(var1.I1lIllII1lllI1l1II11I11().key());

         for (lI11ll1II111 var7 : var1.IIl1Il1llI11l11I()) {
            if (!this.II1Il11l111II11IIl(var4, var7, var7.count() * var2, 1, var5)) {
               return ll1lIlI11I1l11lll1ll.II1Il11l111II11IIl(var1, var2, this.lIIIIll1111 == null ? var7 : this.lIIIIll1111, Math.max(1, this.lIIl1l1II));
            }
         }

         var4.l111111II11lll1I111I1l1IlI111.add(new ll1lIlI11I1l11lll1ll.II1Il11l111II11IIl(var1, var2, 0));
         return new ll1lIlI11I1l11lll1ll(var1, var2, List.copyOf(var4.l111111II11lll1I111I1l1IlI111), null, 0);
      } else {
         return ll1lIlI11I1l11lll1ll.II1Il11l111II11IIl(var1, var2, null, 0);
      }
   }

   private boolean II1Il11l111II11IIl(l11l1IIlIlIl1l1llIl1Illl1.II1Il11l111II11IIl var1, lI11ll1II111 var2, int var3, int var4, Set<String> var5) {
      if (++this.lI1I11II1l > 3000) {
         return false;
      }

      int var6 = var3 - var1.pool.II1Il11l111II11IIl(var2, var3);
      if (var6 <= 0) {
         return true;
      }

      if (this.l1111II11I1I1lIl1ll1IIl1I1 && var4 <= 5) {
         for (l1IlIII1I1l11l1l11 var8 : this.llII1I1IlIlll111IlllIll.l1lll11l1l(var2)) {
            String var9 = var8.I1lIllII1lllI1l1II11I11().key();
            if (!var5.contains(var9)) {
               l11l1IIlIlIl1l1llIl1Illl1.II1Il11l111II11IIl var10 = var1.I1IIllIIIll111III1IllIIl1I1Ill();
               int var11 = (var6 + var8.lIl11Ill1111111l1llII11lllI() - 1) / var8.lIl11Ill1111111l1llII11lllI();
               var5.add(var9);
               boolean var12 = true;

               for (lI11ll1II111 var14 : var8.IIl1Il1llI11l11I()) {
                  if (!this.II1Il11l111II11IIl(var10, var14, var14.count() * var11, var4 + 1, var5)) {
                     var12 = false;
                     break;
                  }
               }

               var5.remove(var9);
               if (var12) {
                  var10.l111111II11lll1I111I1l1IlI111.add(new ll1lIlI11I1l11lll1ll.II1Il11l111II11IIl(var8, var11, var4));
                  int var15 = var11 * var8.lIl11Ill1111111l1llII11lllI() - var6;
                  if (var15 > 0) {
                     var10.pool.II1Il11l111II11IIl(var8.lI1lIIl1ll1I1I1lII111IIIIll1I(), var8.I1lIllII1lllI1l1II11I11(), var15);
                  }

                  var1.II1Il11l111II11IIl(var10);
                  return true;
               }
            }
         }
      }

      if (var4 == 1) {
         this.lIIIIll1111 = var2;
         this.lIIl1l1II = var6;
      }

      return false;
   }

   public void IlII1lII1lIIIll(boolean var1) {
      if (__avt == 23070) {
         this.l1111II11I1I1lIl1ll1IIl1I1 = var1;
      } else {
         throw new IllegalStateException();
      }
   }

   public boolean llIl1Illlll1IIll() {
      if (__avt == 23070) {
         return this.l1111II11I1I1lIl1ll1IIl1I1;
      } else {
         throw new IllegalStateException();
      }
   }

   public static final class II1Il11l111II11IIl {
      llll1lI1lIll1Il11IIII11I1l pool;
      List<ll1lIlI11I1l11lll1ll.II1Il11l111II11IIl> l111111II11lll1I111I1l1IlI111;
      private static final int __avt = 23070;

      II1Il11l111II11IIl(llll1lI1lIll1Il11IIII11I1l var1, List<ll1lIlI11I1l11lll1ll.II1Il11l111II11IIl> var2) {
         this.pool = var1;
         this.l111111II11lll1I111I1l1IlI111 = var2;
      }

      void II1Il11l111II11IIl(l11l1IIlIlIl1l1llIl1Illl1.II1Il11l111II11IIl var1) {
         if (__avt == 23070) {
            this.pool = var1.pool;
            this.l111111II11lll1I111I1l1IlI111 = var1.l111111II11lll1I111I1l1IlI111;
         } else {
            throw new IllegalStateException();
         }
      }

      l11l1IIlIlIl1l1llIl1Illl1.II1Il11l111II11IIl I1IIllIIIll111III1IllIIl1I1Ill() {
         if (__avt == 23070) {
            return new l11l1IIlIlIl1l1llIl1Illl1.II1Il11l111II11IIl(this.pool.ll1lI1IIllIlIl(), new ArrayList<>(this.l111111II11lll1I111I1l1IlI111));
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
