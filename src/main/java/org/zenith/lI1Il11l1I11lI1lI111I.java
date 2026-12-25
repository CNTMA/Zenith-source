package org.zenith;

import com.google.common.collect.Lists;
import java.util.Collections;
import java.util.List;
import java.util.function.BooleanSupplier;
import lombok.Generated;

public class lI1Il11l1I11lI1lI111I {
   private final I111llllI1I1lllI zj = new I111llllI1I1lllI();
   private final List<lI1Il11l1I11lI1lI111I.l1lll11l1l> zk = Lists.newCopyOnWriteArrayList();
   private final List<lI1Il11l1I11lI1lI111I.lIIl11l111lIIl1ll> zl = Lists.newCopyOnWriteArrayList();
   private int zm;
   private int zn;
   private boolean zo;
   private lI1Il11l1I11lI1lI111I.IllI1l1l1 zp = new lI1Il11l1I11lI1lI111I.II1Il11l111II11IIl(1);
   private static final int __avt = 23070;

   public lI1Il11l1I11lI1lI111I() {
      this.IlIll1l1I1II11lIIIlIIl1();
   }

   @Generated
   public void BcTestNervRotationConfig(int var1) {
      this.zm = var1;
   }

   @Generated
   public boolean lIIIlllIll1I11l11IIlllI() {
      return this.zo;
   }

   public lI1Il11l1I11lI1lI111I II1Il11l111II11IIl(int var1, IIl11I11lI1lI var2, int var3) {
      return this.II1Il11l111II11IIl(var1, var2, () -> true, var3);
   }

   public boolean lllIllllI() {
      return this.zm >= this.zk.size() && this.zn >= this.zl.size() && !this.zo && this.zp.lllIllllI();
   }

   public lI1Il11l1I11lI1lI111I l1I1IlllIlI(int var1, IIl11I11lI1lI var2, BooleanSupplier var3, int var4) {
      this.zl.add(new lI1Il11l1I11lI1lI111I.lIIl11l111lIIl1ll(var1, var2, var3, var4));
      Collections.sort(this.zl);
      return this;
   }

   public lI1Il11l1I11lI1lI111I IlIll1l1I1II11lIIIlIIl1() {
      this.zk.clear();
      this.zl.clear();
      this.Illlll111l11III111lI1IIll();
      this.lIIIlIII11();
      return this;
   }

   public lI1Il11l1I11lI1lI111I l1I1IlllIlI(int var1, IIl11I11lI1lI var2, BooleanSupplier var3) {
      return this.l1I1IlllIlI(var1, var2, var3, 0);
   }

   public void lIIIlIII11() {
      this.zm = 0;
      this.zn = 0;
   }

   @Generated
   public List<lI1Il11l1I11lI1lI111I.l1lll11l1l> lIIl1IIIIIIl11I11ll1l() {
      return this.zk;
   }

   public lI1Il11l1I11lI1lI111I l1I1IlllIlI(int var1, IIl11I11lI1lI var2) {
      return this.l1I1IlllIlI(var1, var2, () -> true, 0);
   }

   public lI1Il11l1I11lI1lI111I II1Il11l111II11IIl(int var1, IIl11I11lI1lI var2) {
      if (__avt == 23070) {
         return this.II1Il11l111II11IIl(var1, var2, () -> true, 0);
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public void II1IIIl1ll111III11II1IlllII1(int var1) {
      this.zn = var1;
   }

   @Generated
   public lI1Il11l1I11lI1lI111I.IllI1l1l1 IIl11lIIlIlllll1l111lI() {
      return this.zp;
   }

   @Generated
   public List<lI1Il11l1I11lI1lI111I.lIIl11l111lIIl1ll> I1IlI1l1lI() {
      return this.zl;
   }

   public void update() {
      if ((!this.zk.isEmpty() || !this.zl.isEmpty()) && !this.zo) {
         this.zk.forEach(var1 -> {
            if (this.zm < this.zk.size()) {
               lI1Il11l1I11lI1lI111I.l1lll11l1l var2 = this.zk.get(this.zm);
               if (var2.IIlIl11l1lllI1l11lIIlllI().getAsBoolean() && this.zj.l1lll1lllI1I11(var2.IlIII1I1IlIlIIl11lIlI())) {
                  var2.IlI111l().I1llI1I1I1I1lI1llII11IlII();
                  this.zm++;
                  this.Illlll111l11III111lI1IIll();
                  if (this.zp.IlII1lII1lIIIll(this.zm, this.zk.size())) {
                     this.lIIIlIII11();
                     this.zp.IIIlIlIIlII11Il1();
                  }
               }
            }
         });
         this.zl.forEach(var1 -> {
            if (this.zn < this.zl.size()) {
               lI1Il11l1I11lI1lI111I.lIIl11l111lIIl1ll var2 = this.zl.get(this.zn);
               if (var2.IIlIl11l1lllI1l11lIIlllI().getAsBoolean() && var2.I1ll11lI11I1II1I1I1l111lIIlll() <= 0) {
                  var2.IlI111l().I1llI1I1I1I1lI1llII11IlII();
                  this.zn++;
                  this.Illlll111l11III111lI1IIll();
                  if (this.zp.IlII1lII1lIIIll(this.zn, this.zl.size())) {
                     this.lIIIlIII11();
                     this.zp.IIIlIlIIlII11Il1();
                  }
               }

               var2.IllI1lll1I();
            }
         });
         this.zm = Math.min(this.zm, this.zk.size());
         this.zn = Math.min(this.zn, this.zl.size());
      }
   }

   public lI1Il11l1I11lI1lI111I II1Il11l111II11IIl(int var1, IIl11I11lI1lI var2, BooleanSupplier var3, int var4) {
      this.zk.add(new lI1Il11l1I11lI1lI111I.l1lll11l1l(var1, var2, var3, var4));
      Collections.sort(this.zk);
      return this;
   }

   public lI1Il11l1I11lI1lI111I Il11lllIlllIl1I1llIllllI() {
      if (this.lllIllllI()) {
         this.IlIll1l1I1II11lIIIlIIl1();
      }

      return this;
   }

   public lI1Il11l1I11lI1lI111I II1Il11l111II11IIl(lI1Il11l1I11lI1lI111I.IllI1l1l1 var1) {
      this.zp = var1;
      return this;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public lI1Il11l1I11lI1lI111I II1Il11l111II11IIl(int var1, IIl11I11lI1lI var2, BooleanSupplier var3) {
      if (__avt == 23070) {
         return this.II1Il11l111II11IIl(var1, var2, var3, 0);
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public void lllllll1II111IlII1(boolean var1) {
      this.zo = var1;
   }

   @Generated
   public int lIIIllI11Il1l11IllllI11l() {
      return this.zn;
   }

   public lI1Il11l1I11lI1lI111I l1I1IlllIlI(int var1, IIl11I11lI1lI var2, int var3) {
      return this.l1I1IlllIlI(var1, var2, () -> true, var3);
   }

   @Generated
   public int IllIIIIl1llllIllI1lI1() {
      return this.zm;
   }

   public lI1Il11l1I11lI1lI111I lIIIllI11Il1l11IllllI11l(int var1, IIl11I11lI1lI var2) {
      return null;
   }

   @Generated
   public I111llllI1I1lllI I1lII1ll111l11lIIIl() {
      return this.zj;
   }

   public void Illlll111l11III111lI1IIll() {
      this.zj.reset();
   }

   public static class II1Il11l111II11IIl implements lI1Il11l1I11lI1lI111I.IllI1l1l1 {
      private final int zq;
      private int zr;
      private static final int __avt = 23070;

      @Override
      public boolean lllIllllI() {
         return this.zr >= this.zq;
      }

      @Override
      public boolean IlII1lII1lIIIll(int var1, int var2) {
         if (__avt != 23070) {
            throw new IllegalStateException();
         } else {
            return var1 >= var2 && this.zr < this.zq;
         }
      }

      public II1Il11l111II11IIl(int var1) {
         this.zq = var1 - 1;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public void IIIlIlIIlII11Il1() {
         if (__avt == 23070) {
            this.zr++;
         } else {
            throw new IllegalStateException();
         }
      }
   }

   public interface IllI1l1l1 {
      boolean IlII1lII1lIIIll(int var1, int var2);

      void IIIlIlIIlII11Il1();

      boolean lllIllllI();
   }

   public static class l1I1IlllIlI implements lI1Il11l1I11lI1lI111I.IllI1l1l1 {
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public void IIIlIlIIlII11Il1() {
         if (__avt != 23070) {
            throw new IllegalStateException();
         }
      }

      @Override
      public boolean lllIllllI() {
         return false;
      }

      @Override
      public boolean IlII1lII1lIIIll(int var1, int var2) {
         if (__avt == 23070) {
            return var1 >= var2;
         } else {
            throw new IllegalStateException();
         }
      }
   }

   public static final class l1lll11l1l implements Comparable<lI1Il11l1I11lI1lI111I.l1lll11l1l> {
      private int lIIll1IIl1IIII1111l11Illl1l1ll;
      private IIl11I11lI1lI zs;
      private BooleanSupplier l11I11l1l1I;
      private int I111l11l1lIlll1lI111llIIl111II;
      private static final int __avt = 23070;

      @Generated
      public lI1Il11l1I11lI1lI111I.l1lll11l1l GownoV2RotationConfig(int var1) {
         this.I111l11l1lIlll1lI111llIIl111II = var1;
         return this;
      }

      public int l1I1IlllIlI(lI1Il11l1I11lI1lI111I.l1lll11l1l var1) {
         if (__avt == 23070) {
            return Integer.compare(var1.I1II1l1IIl1I1lIIIlIIl1I1III(), this.I1II1l1IIl1I1lIIIlIIl1I1III());
         } else {
            throw new IllegalStateException();
         }
      }

      public l1lll11l1l(int var1, IIl11I11lI1lI var2, BooleanSupplier var3, int var4) {
         this.lIIll1IIl1IIII1111l11Illl1l1ll = var1;
         this.zs = var2;
         this.l11I11l1l1I = var3;
         this.I111l11l1lIlll1lI111llIIl111II = var4;
      }

      @Generated
      public int IlIII1I1IlIlIIl11lIlI() {
         if (__avt == 23070) {
            return this.lIIll1IIl1IIII1111l11Illl1l1ll;
         } else {
            throw new IllegalStateException();
         }
      }

      @Generated
      public lI1Il11l1I11lI1lI111I.l1lll11l1l GownoRotationConfig(int var1) {
         this.lIIll1IIl1IIII1111l11Illl1l1ll = var1;
         return this;
      }

      @Generated
      public lI1Il11l1I11lI1lI111I.l1lll11l1l II1Il11l111II11IIl(BooleanSupplier var1) {
         this.l11I11l1l1I = var1;
         return this;
      }

      @Generated
      public BooleanSupplier IIlIl11l1lllI1l11lIIlllI() {
         return this.l11I11l1l1I;
      }

      @Generated
      public int I1II1l1IIl1I1lIIIlIIl1I1III() {
         return this.I111l11l1lIlll1lI111llIIl111II;
      }

      @Generated
      public lI1Il11l1I11lI1lI111I.l1lll11l1l II1Il11l111II11IIl(IIl11I11lI1lI var1) {
         this.zs = var1;
         return this;
      }

      @Generated
      public IIl11I11lI1lI IlI111l() {
         return this.zs;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class lIIl11l111lIIl1ll implements Comparable<lI1Il11l1I11lI1lI111I.lIIl11l111lIIl1ll> {
      private int ticks;
      private IIl11I11lI1lI zs;
      private BooleanSupplier l11I11l1l1I;
      private int I111l11l1lIlll1lI111llIIl111II;
      private static final int __avt = 23070;

      @Generated
      public int I1ll11lI11I1II1I1I1l111lIIlll() {
         return this.ticks;
      }

      public void IllI1lll1I() {
         if (__avt == 23070) {
            this.ticks--;
         } else {
            throw new IllegalStateException();
         }
      }

      @Generated
      public lI1Il11l1I11lI1lI111I.lIIl11l111lIIl1ll GownoV4RotationConfig(int var1) {
         this.I111l11l1lIlll1lI111llIIl111II = var1;
         return this;
      }

      @Generated
      public BooleanSupplier IIlIl11l1lllI1l11lIIlllI() {
         return this.l11I11l1l1I;
      }

      @Generated
      public lI1Il11l1I11lI1lI111I.lIIl11l111lIIl1ll GownoV3RotationConfig(int var1) {
         this.ticks = var1;
         return this;
      }

      @Generated
      public int I1II1l1IIl1I1lIIIlIIl1I1III() {
         return this.I111l11l1lIlll1lI111llIIl111II;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public lIIl11l111lIIl1ll(int var1, IIl11I11lI1lI var2, BooleanSupplier var3, int var4) {
         this.ticks = var1;
         this.zs = var2;
         this.l11I11l1l1I = var3;
         this.I111l11l1lIlll1lI111llIIl111II = var4;
      }

      public int l1I1IlllIlI(lI1Il11l1I11lI1lI111I.lIIl11l111lIIl1ll var1) {
         if (__avt == 23070) {
            return Integer.compare(var1.I1II1l1IIl1I1lIIIlIIl1I1III(), this.I1II1l1IIl1I1lIIIlIIl1I1III());
         } else {
            throw new IllegalStateException();
         }
      }

      @Generated
      public IIl11I11lI1lI IlI111l() {
         return this.zs;
      }

      public lI1Il11l1I11lI1lI111I.lIIl11l111lIIl1ll IlI111l(int var1) {
         return null;
      }

      @Generated
      public lI1Il11l1I11lI1lI111I.lIIl11l111lIIl1ll l1I1IlllIlI(IIl11I11lI1lI var1) {
         this.zs = var1;
         return this;
      }

      @Generated
      public lI1Il11l1I11lI1lI111I.lIIl11l111lIIl1ll l1I1IlllIlI(BooleanSupplier var1) {
         this.l11I11l1l1I = var1;
         return this;
      }
   }
}
