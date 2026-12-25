package org.zenith;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public final class ll1111llIII1IIIlll111II1I11 {
   public static final int uL = 31;
   public static final int uM = 15;
   private static final int uN = 48;
   private int[] uO = new int[961];
   private final Deque<int[]> uP = new ArrayDeque<>();
   private final Deque<int[]> uQ = new ArrayDeque<>();
   private static final int __avt = 23070;

   public boolean llIlIIlll11llI1lI1IllIl1() {
      return !this.uQ.isEmpty();
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static void II1Il11l111II11IIl(StringBuilder var0, int var1, int var2) {
      if (var0.length() > 0) {
         var0.append(';');
      }

      var0.append(var1).append(':').append(Integer.toHexString(var2));
   }

   public void lIll1Il1lll111l11l1I1llllI(int var1, int var2, int var3) {
      int var4 = this.Il11I1lI1llll1I1111ll(var1, var2);
      if (var4 != var3) {
         this.llIll11I1IIIlll1llIIl();
         ArrayDeque var5 = new ArrayDeque();
         var5.push(new int[]{var1, var2});

         while (!var5.isEmpty()) {
            int[] var6 = (int[])var5.pop();
            int var7 = var6[0];
            int var8 = var6[1];
            if (var7 >= 0 && var8 >= 0 && var7 < 31 && var8 < 31 && this.uO[var8 * 31 + var7] == var4) {
               this.uO[var8 * 31 + var7] = var3;
               var5.push(new int[]{var7 + 1, var8});
               var5.push(new int[]{var7 - 1, var8});
               var5.push(new int[]{var7, var8 + 1});
               var5.push(new int[]{var7, var8 - 1});
            }
         }
      }
   }

   public void IllI1l1l1(int[] var1) {
      if (var1 != null && var1.length == this.uO.length) {
         System.arraycopy(var1, 0, this.uO, 0, this.uO.length);
      }
   }

   private void llI1I1lIlll1IIl1l1lI() {
      this.uP.push((int[])this.uO.clone());

      while (this.uP.size() > 48) {
         this.uP.removeLast();
      }
   }

   public int[] IIl1lllIll11I1I1llIl1lI111() {
      return (int[])this.uO.clone();
   }

   public int Il11I1lI1llll1I1111ll(int var1, int var2) {
      if (__avt == 23070) {
         return var1 >= 0 && var2 >= 0 && var1 < 31 && var2 < 31 ? this.uO[var2 * 31 + var1] : 0;
      } else {
         throw new IllegalStateException();
      }
   }

   public void undo() {
      if (!this.uP.isEmpty()) {
         this.uQ.push((int[])this.uO.clone());
         this.uO = this.uP.pop();
      }
   }

   public void clear() {
      this.llI1I1lIlll1IIl1l1lI();
      this.uQ.clear();
      Arrays.fill(this.uO, 0);
   }

   public String II1lI1l111l1lII() {
      StringBuilder var1 = new StringBuilder();
      int var2 = this.uO[0];
      int var3 = 1;

      for (int var4 = 1; var4 < this.uO.length; var4++) {
         if (this.uO[var4] == var2) {
            var3++;
         } else {
            II1Il11l111II11IIl(var1, var3, var2);
            var2 = this.uO[var4];
            var3 = 1;
         }
      }

      II1Il11l111II11IIl(var1, var3, var2);
      return var1.toString();
   }

   public void Il1Il1llIIl1lIlII11l11ll(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         int[] var2 = new int[this.uO.length];
         int var3 = 0;

         try {
            for (String var7 : var1.split(";")) {
               int var8 = var7.indexOf(58);
               if (var8 <= 0) {
                  return;
               }

               int var9 = Integer.parseInt(var7.substring(0, var8));
               int var10 = (int)Long.parseLong(var7.substring(var8 + 1), 16);

               for (int var11 = 0; var11 < var9 && var3 < var2.length; var11++) {
                  var2[var3++] = var10;
               }
            }
         } catch (RuntimeException var12) {
            return;
         }

         if (var3 == var2.length) {
            this.uO = var2;
            this.uP.clear();
            this.uQ.clear();
         }
      }
   }

   public void I1I1lI111lII1(int var1, int var2, int var3) {
      if (__avt == 23070) {
         if (var1 >= 0 && var2 >= 0 && var1 < 31 && var2 < 31) {
            this.uO[var2 * 31 + var1] = var3;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public void redo() {
      if (!this.uQ.isEmpty()) {
         this.uP.push((int[])this.uO.clone());
         this.uO = this.uQ.pop();
      }
   }

   public boolean lllIlII1lI11IlIIlII1() {
      return !this.uP.isEmpty();
   }

   public boolean isEmpty() {
      for (int var4 : this.uO) {
         if (var4 >>> 24 != 0) {
            return false;
         }
      }

      return true;
   }

   public void llIll11I1IIIlll1llIIl() {
      this.llI1I1lIlll1IIl1l1lI();
      this.uQ.clear();
   }
}
