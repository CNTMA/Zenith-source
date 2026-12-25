package org.zenith;

import java.util.List;
import net.minecraft.util.math.Vec3d;

public final class I1lIl1lIIl1l111lllIlIIlIIlI1 {
   public static final long IllI1I1IIIllllI = 15000L;
   private static final double IIll111I1I1I = 3.2E7;
   private static final double llIlI1I1Il1I = 1000000.0;
   private final long Ill1IIlll1IIl1III1l1I11I1;
   private final String lI11llll1I11II1;
   private final String lIIlII1IlII1IIl;
   private volatile String I1III1llIIlII11 = "";
   private volatile String ll1I1l1ll111111lllI1lI = "";
   private volatile double I1IIl1l1I;
   private volatile double I11IlIIlI11l111lIIlIl1lIl;
   private volatile double lIlIlI1l11lI1ll1lIll1I;
   private volatile float Il11l1Il11;
   private volatile float lllI1l1111l1IlIIl1I1lI;
   private volatile long lIllIl11I1l1IlIllI1l1l11Il;
   private volatile double l11I1lIll1III;
   private volatile double l1l1ll1IIlll1lIIl11I1II1lll;
   private volatile double l11I11lIII1I1;
   private volatile long IlIl1II1ll11;
   private volatile float llI1llllIllIlll1l1lI11lIIIl;
   private volatile float l1lIlI11ll11l111 = 20.0F;
   private volatile float I1ll1l11ll1IIlllII;
   private volatile int Illl1llIIIl1lI11Ill = 20;
   private volatile I111IIll11l.Animation[] Il11I1IIII1l1lIlI1 = new I111IIll11l.Animation[0];
   private volatile List<I111IIll11l.IllI1l1l1> l1I11IIIl11lIIllI1II1lI1I1 = List.of();
   private volatile int llIl11llIllllIl11ll11I1I1lI1;
   private static final int __avt = 23070;

   public String Il1ll1Il1I1IlII1() {
      return this.I1III1llIIlII11.startsWith("singleplayer") ? "одиночная игра" : this.I1III1llIIlII11;
   }

   public List<I111IIll11l.IllI1l1l1> II1lllIl11I1() {
      return this.l1I11IIIl11lIIllI1II1lI1I1;
   }

   public double ll1I1I1Il1l111l1I11Ill11I11l1() {
      return this.I1IIl1l1I;
   }

   @Override
   public String toString() {
      return this.lI11llll1I11II1 + " (" + this.lIIlII1IlII1IIl + ")";
   }

   void l1lll11l1l(int var1) {
      this.llIl11llIllllIl11ll11I1I1lI1 = var1;
   }

   public I111IIll11l.Animation[] lllIIlI1l1II11I1lII1() {
      return this.Il11I1IIII1l1lIlI1;
   }

   public String dimension() {
      return this.ll1I1l1ll111111lllI1lI;
   }

   public long uid() {
      if (__avt == 23070) {
         return this.Ill1IIlll1IIl1III1l1I11I1;
      } else {
         throw new IllegalStateException();
      }
   }

   void II1Il11l111II11IIl(I111IIll11l.I1l11IIlIIIll1l1lI1II var1) {
      if (l1I1IlllIlI(var1.ll1I1I1Il1l111l1I11Ill11I11l1(), 3.2E7)
         && l1I1IlllIlI(var1.ll1II11l1lI1llI(), 3.2E7)
         && l1I1IlllIlI(var1.l11I1l1l11l111IIl1(), 3.2E7)
         && Float.isFinite(var1.Il1II1lIlll11II1111II1())
         && Float.isFinite(var1.I1l11l1lI1l1I())) {
         long var2 = System.currentTimeMillis();
         double var4 = var1.ll1I1I1Il1l111l1I11Ill11I11l1() - this.I1IIl1l1I;
         double var6 = var1.ll1II11l1lI1llI() - this.I11IlIIlI11l111lIIlIl1lIl;
         double var8 = var1.l11I1l1l11l111IIl1() - this.lIlIlI1l11lI1ll1lIll1I;
         boolean var10 = this.lIllIl11I1l1IlIllI1l1l11Il == 0L || var4 * var4 + var6 * var6 + var8 * var8 > 64.0;
         this.l11I1lIll1III = var10 ? var1.ll1I1I1Il1l111l1I11Ill11I11l1() : this.I1IIl1l1I;
         this.l1l1ll1IIlll1lIIl11I1II1lll = var10 ? var1.ll1II11l1lI1llI() : this.I11IlIIlI11l111lIIlIl1lIl;
         this.l11I11lIII1I1 = var10 ? var1.l11I1l1l11l111IIl1() : this.lIlIlI1l11lI1ll1lIll1I;
         this.IlIl1II1ll11 = this.lIllIl11I1l1IlIllI1l1l11Il;
         this.I1IIl1l1I = var1.ll1I1I1Il1l111l1I11Ill11I11l1();
         this.I11IlIIlI11l111lIIlIl1lIl = var1.ll1II11l1lI1llI();
         this.lIlIlI1l11lI1ll1lIll1I = var1.l11I1l1l11l111IIl1();
         this.Il11l1Il11 = var1.Il1II1lIlll11II1111II1();
         this.lllI1l1111l1IlIIl1I1lI = var1.I1l11l1lI1l1I();
         this.lIllIl11I1l1IlIllI1l1l11Il = var2;
      }
   }

   public Vec3d lII1lll1l1lI1II1IIIllII() {
      if (this.lIllIl11I1l1IlIllI1l1l11Il == 0L) {
         return null;
      } else if (this.IlIl1II1ll11 == 0L) {
         return new Vec3d(this.I1IIl1l1I, this.I11IlIIlI11l111lIIlIl1lIl, this.lIlIlI1l11lI1ll1lIll1I);
      } else {
         long var1 = Math.max(1L, this.lIllIl11I1l1IlIllI1l1l11Il - this.IlIl1II1ll11);
         double var3 = (double)(System.currentTimeMillis() - this.lIllIl11I1l1IlIllI1l1l11Il) / var1;
         if (var3 <= 0.0) {
            return new Vec3d(this.l11I1lIll1III, this.l1l1ll1IIlll1lIIl11I1II1lll, this.l11I11lIII1I1);
         } else {
            return var3 >= 1.0
               ? new Vec3d(this.I1IIl1l1I, this.I11IlIIlI11l111lIIlIl1lIl, this.lIlIlI1l11lI1ll1lIll1I)
               : new Vec3d(
                  this.l11I1lIll1III + (this.I1IIl1l1I - this.l11I1lIll1III) * var3,
                  this.l1l1ll1IIlll1lIIl11I1II1lll + (this.I11IlIIlI11l111lIIlIl1lIl - this.l1l1ll1IIlll1lIIl11I1II1lll) * var3,
                  this.l11I11lIII1I1 + (this.lIlIlI1l11lI1ll1lIll1I - this.l11I11lIII1I1) * var3
               );
         }
      }
   }

   void II1Il11l111II11IIl(I111IIll11l.MojangApi var1) {
      this.Il11I1IIII1l1lIlI1 = var1.lIl1IIlI1I1l1111I11();
   }

   public boolean I1I1l111lI() {
      long var1 = this.lIllIl11I1l1IlIllI1l1l11Il;
      return var1 != 0L && System.currentTimeMillis() - var1 <= 15000L;
   }

   public String username() {
      if (__avt == 23070) {
         return this.lI11llll1I11II1;
      } else {
         throw new IllegalStateException();
      }
   }

   public boolean I1I1lIllIllll11() {
      return this.lIllIl11I1l1IlIllI1l1l11Il != 0L;
   }

   public float l1Illl1lllllll1l1l1l1IlI11l1() {
      return this.l1lIlI11ll11l111;
   }

   void II1Il11l111II11IIl(I111IIll11l.I1lIIII1III1lIlIl1l var1) {
      if (l1I1IlllIlI(var1.I111II1l11(), 1000000.0)
         && l1I1IlllIlI(var1.IIlI1IIllllIIIl(), 1000000.0)
         && l1I1IlllIlI(var1.l1Illl1lllllll1l1l1l1IlI11l1(), 1000000.0)
         && !(var1.l1Illl1lllllll1l1l1l1IlI11l1() <= 0.0F)) {
         this.llI1llllIllIlll1l1lI11lIIIl = var1.I111II1l11();
         this.l1lIlI11ll11l111 = var1.l1Illl1lllllll1l1l1l1IlI11l1();
         this.I1ll1l11ll1IIlllII = var1.IIlI1IIllllIIIl();
         this.Illl1llIIIl1lI11Ill = var1.IlII1lIIlllIlll11IIl11lIl1ll();
      }
   }

   public long lIl1lIll1IllIllllIl() {
      return this.lIllIl11I1l1IlIllI1l1l11Il;
   }

   public float I1l11l1lI1l1I() {
      return this.lllI1l1111l1IlIIl1I1lI;
   }

   public double l11I1l1l11l111IIl1() {
      return this.lIlIlI1l11lI1ll1lIll1I;
   }

   I1lIl1lIIl1l111lllIlIIlIIlI1(long var1, String var3, String var4) {
      this.Ill1IIlll1IIl1III1l1I11I1 = var1;
      this.lI11llll1I11II1 = var3;
      this.lIIlII1IlII1IIl = var4;
   }

   private static boolean l1I1IlllIlI(double var0, double var2) {
      return Double.isFinite(var0) && Math.abs(var0) <= var2;
   }

   public String server() {
      return this.I1III1llIIlII11;
   }

   public UserSearchApi.II1Il11l111II11IIl II1Il11l111II11IIl(String var1) {
      return null;
   }

   public double ll1II11l1lI1llI() {
      return this.I11IlIIlI11l111lIIlIl1lIl;
   }

   void IllI1l1l1(I111IIll11l.l1lll11l1l var1) {
      this.l1I11IIIl11lIIllI1II1lI1I1 = var1.llI1I11I1I1l11Il1I111I1lllIII1();
   }

   public float I111II1l11() {
      return this.llI1llllIllIlll1l1lI11lIIIl;
   }

   public String CosmeticsCatalog() {
      return this.lIIlII1IlII1IIl;
   }

   public boolean I1lIIII1III1lIlIl1l(String var1, String var2) {
      return this.I1I1l111lI() && this.I1III1llIIlII11.equals(var1) && this.ll1I1l1ll111111lllI1lI.equals(var2);
   }

   public float IIlI1IIllllIIIl() {
      return this.I1ll1l11ll1IIlllII;
   }

   public int IlII1lIIlllIlll11IIl11lIl1ll() {
      return this.Illl1llIIIl1lI11Ill;
   }

   public boolean ll1111II11lIlIlI1l1ll1l11II1() {
      return (this.llIl11llIllllIl11ll11I1I1lI1 & 1) != 0;
   }

   void II1Il11l111II11IIl(I111IIll11l.IIIlll111l111 var1) {
      this.I1III1llIIlII11 = var1.server();
      this.ll1I1l1ll111111lllI1lI = var1.dimension();
   }

   public float Il1II1lIlll11II1111II1() {
      return this.Il11l1Il11;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
