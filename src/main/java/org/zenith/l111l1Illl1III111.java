package org.zenith;

import java.lang.runtime.ObjectMethods;

final class l111l1Illl1III111 {
   private static final int I1llll1II1lIlIllIllI = 64;
   private static final int l11IIl1IIl1l1II1ll1IlIIIl = 2;
   private static final int lll1lIIIl = 12;
   private static final int lII1ll1I111l11l1 = 4;
   private static final int lI111II1III1IlIIIl1lllll = 5;
   private static final int IIIIIll111l1Ill1 = 8;
   private static final long llIl1lIIl = 8000L;
   private static final long II1llll = 1000L;
   private static final long llIll1I1I1I1ll1Ill1lIIIl = 400L;
   private final byte[][] lII11lI1Il1IlI1 = new byte[64][];
   private final int[] llI1II11Il1I1l1l1llI = new int[64];
   private l111l1Illl1III111.IllI1l1l1 llIIlII1II = l111l1Illl1III111.IllI1l1l1.lI1IlI1IlI1II111I1lIlI1IlIll1;
   private int next;
   private int I11IlIl1lIll1;
   private int I1lII1lI1II1l1I11 = -1;
   private int l1I11111lI1I1lllI1;
   private long Il1I11l1ll11ll1lII1IIl1l;
   private long lI1lll1IllI;
   private long I1I1lllIIlII11I1IIllll;
   private int I1I1l11lIlII11;
   private double llI1ll1l1Illl111I1IIlII11 = 10.0;
   private int II1l1IlI1lllllIIl11IlI1IIl1;
   private long I1IIll111l1I1lll1lllll1lI1;
   private static final int __avt = 23070;

   private void II1IIlI11I1IlIllIIIIII111lll1I(long var1) {
      if (this.II1l1IlI1lllllIIl11IlI1IIl1 > 0 && var1 - this.I1IIll111l1I1lll1lllll1lI1 > 8000L) {
         this.II1l1IlI1lllllIIl11IlI1IIl1--;
         this.I1IIll111l1I1lll1lllll1lI1 = var1;
      }
   }

   synchronized l111l1Illl1III111.II1Il11l111II11IIl lll11lIl1IlllI11lIlI1IlIlIIIIl(long var1) {
      switch (this.llIIlII1II) {
         case lI1IlI1IlI1II111I1lIlI1IlIll1:
            return l111l1Illl1III111.II1Il11l111II11IIl.Illll11lllI1l1lIl1II1l1llIl;
         case Il1ll1lIIllIIl1lllllIlI1l11Ill:
            int var3 = this.IIIIl1I1I();
            boolean var4 = var3 >= this.III1ll1IIllI1lI1ll1lIIIIlI1()
               || this.I1lII1lI1II1l1I11 != -1
               || var3 > 0 && var1 - this.Il1I11l1ll11ll1lII1IIl1l > 400L;
            if (!var4) {
               if (var1 - this.lI1lll1IllI > 1000L) {
                  this.llIIlII1II = l111l1Illl1III111.IllI1l1l1.lI1IlI1IlI1II111I1lIlI1IlIll1;
               }

               return l111l1Illl1III111.II1Il11l111II11IIl.Illll11lllI1l1lIl1II1l1llIl;
            } else {
               if (var3 > 0) {
                  this.next = this.lIIl1Illl1IllIIl11Il1l111I1I();
               }

               this.llIIlII1II = l111l1Illl1III111.IllI1l1l1.l1I11lIllI;
               this.l1I11111lI1I1lllI1 = 0;
            }
         default:
            this.II1IIlI11I1IlIllIIIIII111lll1I(var1);
            int var7 = l11IllI1I11(this.I11IlIl1lIll1, this.next) + 1;
            int var8 = this.III1ll1IIllI1lI1ll1lIIIIlI1();
            if (var7 > var8 + 4) {
               int var5 = var7 - var8;

               for (int var6 = 0; var6 < var5; var6++) {
                  this.II1IIlI11I1IlIllIIIIII111lll1I(this.next);
                  this.next = this.next + 1 & 65535;
               }
            }

            byte[] var9 = this.II1IIlI11I1IlIllIIIIII111lll1I(this.next);
            if (var9 != null) {
               this.next = this.next + 1 & 65535;
               this.l1I11111lI1I1lllI1 = 0;
               return new l111l1Illl1III111.II1Il11l111II11IIl(l111l1Illl1III111.l1I1IlllIlI.IllIIIIlII1lII1, var9);
            } else if (this.I1lII1lI1II1l1I11 == -1 || l11IllI1I11(this.next, this.I1lII1lI1II1l1I11) < 0) {
               if (var1 - this.lI1lll1IllI > 1000L) {
                  this.llIIlII1II = l111l1Illl1III111.IllI1l1l1.lI1IlI1IlI1II111I1lIlI1IlIll1;
                  return l111l1Illl1III111.II1Il11l111II11IIl.ll1llIIl111III1;
               } else if (l11IllI1I11(this.I11IlIl1lIll1, this.next) > 0) {
                  byte[] var11 = this.llI1l111111I1lll1IIl11lllIIl1(this.next + 1 & 65535);
                  this.next = this.next + 1 & 65535;
                  return var11 != null
                     ? new l111l1Illl1III111.II1Il11l111II11IIl(l111l1Illl1III111.l1I1IlllIlI.ll1Ill1I1IIIIll1111l1ll, var11)
                     : l111l1Illl1III111.II1Il11l111II11IIl.lII1ll11l1;
               } else {
                  if (this.l1I11111lI1I1lllI1 == 0) {
                     this.II1l1IlI1lllllIIl11IlI1IIl1 = Math.min(8, this.II1l1IlI1lllllIIl11IlI1IIl1 + 1);
                     this.I1IIll111l1I1lll1lllll1lI1 = var1;
                  }

                  if (++this.l1I11111lI1I1lllI1 > 5) {
                     this.llIIlII1II = l111l1Illl1III111.IllI1l1l1.Il1ll1lIIllIIl1lllllIlI1l11Ill;
                     this.Il1I11l1ll11ll1lII1IIl1l = var1;
                     return l111l1Illl1III111.II1Il11l111II11IIl.Illll11lllI1l1lIl1II1l1llIl;
                  } else {
                     return l111l1Illl1III111.II1Il11l111II11IIl.lII1ll11l1;
                  }
               }
            } else if (this.IIIIl1I1I() > 0) {
               this.I1lII1lI1II1l1I11 = -1;
               this.next = this.lIIl1Illl1IllIIl11Il1l111I1I();
               byte[] var10 = this.II1IIlI11I1IlIllIIIIII111lll1I(this.next);
               this.next = this.next + 1 & 65535;
               return var10 == null
                  ? l111l1Illl1III111.II1Il11l111II11IIl.lII1ll11l1
                  : new l111l1Illl1III111.II1Il11l111II11IIl(l111l1Illl1III111.l1I1IlllIlI.IllIIIIlII1lII1, var10);
            } else {
               this.llIIlII1II = l111l1Illl1III111.IllI1l1l1.lI1IlI1IlI1II111I1lIlI1IlIll1;
               return l111l1Illl1III111.II1Il11l111II11IIl.ll1llIIl111III1;
            }
      }
   }

   private int IIIIl1I1I() {
      int var1 = 0;

      for (int var2 = 0; var2 < 64; var2++) {
         if (this.lII11lI1Il1IlI1[var2] != null && l11IllI1I11(this.llI1II11Il1I1l1l1llI[var2], this.next) >= 0) {
            var1++;
         }
      }

      return var1;
   }

   private byte[] llI1l111111I1lll1IIl11lllIIl1(int var1) {
      int var2 = var1 & 63;
      byte[] var3 = this.lII11lI1Il1IlI1[var2];
      return var3 != null && this.llI1II11Il1I1l1l1llI[var2] == var1 ? var3 : null;
   }

   private int III1ll1IIllI1lI1ll1lIIIIlI1() {
      int var1 = (int)Math.ceil((this.llI1ll1l1Illl111I1IIlII11 * 2.0 + 20.0) / 20.0);
      return Math.max(2, Math.min(12, var1 + this.II1l1IlI1lllllIIl11IlI1IIl1));
   }

   synchronized void II1Il11l111II11IIl(int var1, byte[] var2, boolean var3, long var4) {
      if (__avt == 23070) {
         var1 &= 65535;
         this.lI1lll1IllI = var4;
         if (this.llIIlII1II == l111l1Illl1III111.IllI1l1l1.lI1IlI1IlI1II111I1lIlI1IlIll1) {
            this.clear();
            this.llIIlII1II = l111l1Illl1III111.IllI1l1l1.Il1ll1lIIllIIl1lllllIlI1l11Ill;
            this.Il1I11l1ll11ll1lII1IIl1l = var4;
            this.next = var1;
            this.I11IlIl1lIll1 = var1;
            this.I1lII1lI1II1l1I11 = -1;
            this.l1I11111lI1I1lllI1 = 0;
            this.I1I1lllIIlII11I1IIllll = var4;
            this.I1I1l11lIlII11 = var1;
         } else {
            int var6 = l11IllI1I11(var1, this.I1I1l11lIlII11);
            if (var6 > 0) {
               double var7 = var4 - this.I1I1lllIIlII11I1IIllll - var6 * 20.0;
               this.llI1ll1l1Illl111I1IIlII11 = this.llI1ll1l1Illl111I1IIlII11 + (Math.abs(var7) - this.llI1ll1l1Illl111I1IIlII11) / 16.0;
               this.I1I1lllIIlII11I1IIllll = var4;
               this.I1I1l11lIlII11 = var1;
            }

            int var11 = l11IllI1I11(var1, this.next);
            if (var11 < 0) {
               return;
            }

            if (var11 >= 64) {
               this.clear();
               this.llIIlII1II = l111l1Illl1III111.IllI1l1l1.Il1ll1lIIllIIl1lllllIlI1l11Ill;
               this.Il1I11l1ll11ll1lII1IIl1l = var4;
               this.next = var1;
               this.I11IlIl1lIll1 = var1;
               this.I1lII1lI1II1l1I11 = -1;
            }
         }

         if (var3) {
            this.I1lII1lI1II1l1I11 = var1;
         }

         if (var2 != null && var2.length > 0) {
            int var10 = var1 & 63;
            this.lII11lI1Il1IlI1[var10] = var2;
            this.llI1II11Il1I1l1l1llI[var10] = var1;
         }

         if (l11IllI1I11(var1, this.I11IlIl1lIll1) > 0) {
            this.I11IlIl1lIll1 = var1;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   synchronized boolean active() {
      return this.llIIlII1II != l111l1Illl1III111.IllI1l1l1.lI1IlI1IlI1II111I1lIlI1IlIll1;
   }

   static int l11IllI1I11(int var0, int var1) {
      if (__avt == 23070) {
         return (short)(var0 - var1);
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   synchronized void reset() {
      this.clear();
      this.llIIlII1II = l111l1Illl1III111.IllI1l1l1.lI1IlI1IlI1II111I1lIlI1IlIll1;
      this.I1lII1lI1II1l1I11 = -1;
   }

   private byte[] II1IIlI11I1IlIllIIIIII111lll1I(int var1) {
      int var2 = var1 & 63;
      byte[] var3 = this.lII11lI1Il1IlI1[var2];
      if (var3 != null && this.llI1II11Il1I1l1l1llI[var2] == var1) {
         this.lII11lI1Il1IlI1[var2] = null;
         return var3;
      } else {
         return null;
      }
   }

   private void clear() {
      for (int var1 = 0; var1 < 64; var1++) {
         this.lII11lI1Il1IlI1[var1] = null;
      }
   }

   private int lIIl1Illl1IllIIl11Il1l111I1I() {
      int var1 = this.next;
      int var2 = Integer.MAX_VALUE;

      for (int var3 = 0; var3 < 64; var3++) {
         if (this.lII11lI1Il1IlI1[var3] != null) {
            int var4 = l11IllI1I11(this.llI1II11Il1I1l1l1llI[var3], this.next);
            if (var4 >= 0 && var4 < var2) {
               var2 = var4;
               var1 = this.llI1II11Il1I1l1l1llI[var3];
            }
         }
      }

      return var1;
   }

   public static final class II1Il11l111II11IIl {
      private final l111l1Illl1III111.l1I1IlllIlI IIIlII1lllIlIl11IIll;
      private final byte[] llIlIll11lIl11I11II;
      static final l111l1Illl1III111.II1Il11l111II11IIl Illll11lllI1l1lIl1II1l1llIl = new l111l1Illl1III111.II1Il11l111II11IIl(
         l111l1Illl1III111.l1I1IlllIlI.I1Il11I11ll, null
      );
      static final l111l1Illl1III111.II1Il11l111II11IIl lII1ll11l1 = new l111l1Illl1III111.II1Il11l111II11IIl(l111l1Illl1III111.l1I1IlllIlI.I1IlIl1ll, null);
      static final l111l1Illl1III111.II1Il11l111II11IIl ll1llIIl111III1 = new l111l1Illl1III111.II1Il11l111II11IIl(
         l111l1Illl1III111.l1I1IlllIlI.llIlII1lllI11II1I, null
      );
      private static final int __avt = __aetherealVaultGate();

      II1Il11l111II11IIl(l111l1Illl1III111.l1I1IlllIlI var1, byte[] var2) {
         this.IIIlII1lllIlIl11IIll = var1;
         this.llIlIll11lIl11I11II = var2;
      }

      public l111l1Illl1III111.l1I1IlllIlI IlI1ll111l() {
         return this.IIIlII1lllIlIl11IIll;
      }

      public byte[] ModuleInfo() {
         return this.llIlIll11lIl11I11II;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.IIIlII1lllIlIl11IIll, this.llIlIll11lIl11I11II);
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "kind=" + this.IIIlII1lllIlIl11IIll + ", " + "data=" + this.llIlIll11lIl11I11II + "]";
      }
   }

   enum IllI1l1l1 {
      lI1IlI1IlI1II111I1lIlI1IlIll1,
      Il1ll1lIIllIIl1lllllIlI1l11Ill,
      l1I11lIllI;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   enum l1I1IlllIlI {
      I1Il11I11ll,
      IllIIIIlII1lII1,
      ll1Ill1I1IIIIll1111l1ll,
      I1IlIl1ll,
      llIlII1lllI11II1I;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
