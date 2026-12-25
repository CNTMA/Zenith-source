package org.zenith;

import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.util.Identifier;

public final class lIIIIIll1I1I1I {
   public static final int II1lIIl1llIl1IlI1Il11I = 1;
   public static final int ll1lI11II = 2;
   public static final int Illll1IIll = 4;
   public static final int II111lI1II11lI1l11llI = 8;
   public static final int llI1lllII1IIIl1 = 16;
   public static final int IIll11l1lIlI = 32;
   public static final int Il1l11I1lIIIlIl = 64;
   public static final int I1III1IIlI1l11ll1 = 6;
   public static final int llIl111lIlIlllll1IIII11Il = 1;
   public static final int I1lIIII11lI11lI1IlIII1I1 = 2;
   public static final int l1I1I11I11lI1I11I11Il11lIIII1 = 4;
   public static final int llIlllllll111I11 = 8;
   public static final int ll1Il11IllIIll111I11lIlIl = 16;
   public final String lIIlIIIl1lII11lIll1llIllI;
   public final Identifier llI1IIIII11IIlll1;
   public final int Il1l1I1II1l1l11IIllI;
   public final int l1Ill1lI111I1IlI1ll1lI;
   public final String[] I1I1I1ll1lII11llI1I1;
   public final int[] IIlll1l1I1I1lIlI;
   public final float[] I1l1l1l1Il1IllI1Il;
   public final float[] III111I11I1IlllIl1IIIllI;
   public final int[] Il1IIl1IIIll1lIl11IlIIll1l11I1;
   public final int[] lII1lI1l1I1I1IIIl111lI1lII1ll1;
   public final lIIIIIll1I1I1I.IllI1l1l1[] I1IllIIl1I1II;
   public final float[] Il1II1lll1l1;
   public final int Il1lIIIl1Il11IIlIl1IIl1I1;
   public final float[] llII11I1lIll1lII111II11l1I;
   public final float[] I11lIll1I;
   public final float[] l11l1Il111;
   public final int[] Ill1II1lI11IIl1lIl;
   public final int[] IlII11Il1l11IlI111IlII1I1I;
   public final float[] l1lIllllI11lIl;
   public final Map<String, I1I11llIlIIl1I1Illl1l1llI> l1lI11I1I;
   public final List<lIIIIIll1I1I1I.l1lll11l1l> I1I111l111l1ll1I1I11II1;
   public final lIIIIIll1I1I1I.l1IIl11lI lIl1IlIl111IIIlIl1lIIlI1IlIl;
   public final lIIIIIll1I1I1I.MojangApi lll1II1lllI1111I1l1l1I;
   public final lIIIIIll1I1I1I.I1lIIII1III1lIlIl1l I1llIIllII;
   public final float l1Il1I1l11llIII1111;
   public final int IlIl1lIl11Il1II1lI1ll1;
   public final List<lIIIIIll1I1I1I.l1lll11l1l> Ill1lllIl1I;
   public final Map<Object, float[]> II1lllII1I1 = new HashMap<>();
   private final boolean[] IIIII1IlIIll1I1 = new boolean[7];
   private final int[] lIIII1llll1l = new int[7];
   private final int[] IlIlII1I = new int[7];
   private final int IlIlIlIIl1l11l111;
   private static final int __avt = 23070;

   public int Il11lIIlI111Il(int var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return var1 >= 0 && var1 < this.IlIlII1I.length ? this.IlIlII1I[var1] : this.Il1lIIIl1Il11IIlIl1IIl1I1;
      }
   }

   public int lII1llI1Ill1lllIlll11ll11I1l(String var1) {
      for (int var2 = 0; var2 < this.I1I1I1ll1lII11llI1I1.length; var2++) {
         if (this.I1I1I1ll1lII11llI1I1[var2].equals(var1)) {
            return var2;
         }
      }

      return -1;
   }

   lIIIIIll1I1I1I(
      String var1,
      Identifier var2,
      int var3,
      int var4,
      String[] var5,
      int[] var6,
      float[] var7,
      float[] var8,
      int[] var9,
      int[] var10,
      lIIIIIll1I1I1I.IllI1l1l1[] var11,
      float[] var12,
      float[] var13,
      float[] var14,
      float[] var15,
      int[] var16,
      int[] var17,
      Map<String, I1I11llIlIIl1I1Illl1l1llI> var18,
      List<lIIIIIll1I1I1I.l1lll11l1l> var19,
      lIIIIIll1I1I1I.l1IIl11lI var20,
      lIIIIIll1I1I1I.MojangApi var21,
      lIIIIIll1I1I1I.I1lIIII1III1lIlIl1l var22,
      float var23,
      float[] var24,
      int var25
   ) {
      this.lIIlIIIl1lII11lIll1llIllI = var1;
      this.llI1IIIII11IIlll1 = var2;
      this.Il1l1I1II1l1l11IIllI = var3;
      this.l1Ill1lI111I1IlI1ll1lI = var4;
      this.I1I1I1ll1lII11llI1I1 = var5;
      this.IIlll1l1I1I1lIlI = var6;
      this.I1l1l1l1Il1IllI1Il = var7;
      this.III111I11I1IlllIl1IIIllI = var8;
      this.Il1IIl1IIIll1lIl11IlIIll1l11I1 = var9;
      this.lII1lI1l1I1I1IIIl111lI1lII1ll1 = var10;
      this.I1IllIIl1I1II = var11;
      this.Il1II1lll1l1 = var12;
      this.llII11I1lIll1lII111II11l1I = var13;
      this.I11lIll1I = var14;
      this.l11l1Il111 = var15;
      this.Ill1II1lI11IIl1lIl = var16;
      this.IlII11Il1l11IlI111IlII1I1I = var17;
      this.Il1lIIIl1Il11IIlIl1IIl1I1 = var16.length;
      this.l1lI11I1I = var18;
      this.I1I111l111l1ll1I1I11II1 = var19;
      this.lIl1IlIl111IIIlIl1lIIlI1IlIl = var20;
      this.lll1II1lllI1111I1l1l1I = var21;
      this.I1llIIllII = var22;
      this.l1Il1I1l11llIII1111 = var23;
      this.l1lIllllI11lIl = var24;
      this.IlIl1lIl11Il1II1lI1ll1 = var25;
      int var26 = 0;
      boolean var27 = true;
      int var28 = -1;
      Arrays.fill(this.lIIII1llll1l, -1);

      for (int var29 = 0; var29 < var16.length; var29++) {
         int var30 = var10[var16[var29]];
         this.IIIII1IlIIll1I1[var30] = true;
         var26 |= var17[var29];
         if (var30 < var28) {
            var27 = false;
         }

         var28 = var30;
         if (this.lIIII1llll1l[var30] < 0) {
            this.lIIII1llll1l[var30] = var29;
         }

         this.IlIlII1I[var30] = var29 + 1;
      }

      for (int var31 = 0; var31 <= 6; var31++) {
         if (!var27) {
            this.lIIII1llll1l[var31] = 0;
            this.IlIlII1I[var31] = var16.length;
         } else if (this.lIIII1llll1l[var31] < 0) {
            this.lIIII1llll1l[var31] = 0;
            this.IlIlII1I[var31] = 0;
         }
      }

      this.IlIlIlIIl1l11l111 = var26;
      List var32 = var22 == null ? null : var22.IlIl11lIIl();
      if (var32 == null || var32.isEmpty()) {
         this.Ill1lllIl1I = var19;
      } else if (var19.isEmpty()) {
         this.Ill1lllIl1I = var32;
      } else {
         ArrayList var33 = new ArrayList(var19);
         var33.addAll(var32);
         this.Ill1lllIl1I = var33;
      }
   }

   public boolean II1Il11l111II11IIl(lIIIIIll1I1I1I.II1Il11l111II11IIl var1) {
      return this.ll1lII1l1I1IlIl1II1(var1.ordinal());
   }

   public boolean llI1lIII(int var1) {
      return (this.IlIlIlIIl1l11l111 & var1) != 0;
   }

   public boolean ll1lII1l1I1IlIl1II1(int var1) {
      return var1 >= 0 && var1 < this.IIIII1IlIIll1I1.length && this.IIIII1IlIIll1I1[var1];
   }

   public int llllIII11IIl1ll1llI1lII1I() {
      return this.I1I1I1ll1lII11llI1I1.length;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public int lI1lIIlIIll1(int var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return var1 >= 0 && var1 < this.lIIII1llll1l.length ? this.lIIII1llll1l[var1] : 0;
      }
   }

   public I1I11llIlIIl1I1Illl1l1llI lIl1ll1IIIl11IIll1Il1lll1I1(String var1) {
      return this.l1lI11I1I.get(var1);
   }

   public static final class I1lIIII1III1lIlIl1l {
      private final float[] IIIl1lI11lll1lIlI11IIl11lI11ll;
      private final boolean l11I11IlIll11llllllI111;
      private final List<lIIIIIll1I1I1I.l1lll11l1l> I11ll1I111II11IIl1lII1l1lIl1;
      private static final int __avt = 23070;

      public List<lIIIIIll1I1I1I.l1lll11l1l> IlIl11lIIl() {
         return this.I11ll1I111II11IIl1lII1l1lIl1;
      }

      public float[] III1lIlIlI1lIlII() {
         return this.IIIl1lI11lll1lIlI11IIl11lI11ll;
      }

      public I1lIIII1III1lIlIl1l(float[] var1, boolean var2, List<lIIIIIll1I1I1I.l1lll11l1l> var3) {
         this.IIIl1lI11lll1lIlI11IIl11lI11ll = var1;
         this.l11I11IlIll11llllllI111 = var2;
         this.I11ll1I111II11IIl1lII1l1lIl1 = var3;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.IIIl1lI11lll1lIlI11IIl11lI11ll, this.l11I11IlIll11llllllI111, this.I11ll1I111II11IIl1lII1l1lIl1);
      }

      @Override
      public final String toString() {
         return "I1lIIII1III1lIlIl1l[" + "idlePose=" + this.IIIl1lI11lll1lIlI11IIl11lI11ll + ", " + "hideArmor=" + this.l11I11IlIll11llllllI111 + ", " + "aura=" + this.I11ll1I111II11IIl1lII1l1lIl1 + "]";
      }

      public boolean l11lIllllI1l1Ill1() {
         return this.l11I11IlIll11llllllI111;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public enum II1Il11l111II11IIl {
      II1IIll1I11lIIl,
      I1l1I1ll,
      Ill1I1I1Il,
      I1II1Il11111l1I1,
      llIIIIllll1I1lI1Illl1lI1Il,
      I1IIll11llIllIII1ll1llllI1;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public enum IllI1l1l1 {
      lIII11lll1llllIIIlI1ll,
      I1l1l111l,
      l1I1ll1lIIlI1IlI111,
      lI1IIIll,
      lll11lIl1l1llI11I1llI1l,
      llIlI1III1l1ll1lI1l1lII11,
      I11lI11IIII111II1Ill1I,
      I1II1IIIllll1lII1lI;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class MojangApi {
      private final float I11I11I1ll1lIl11IIIllIl;
      private final float Il11l1IlI111l;
      private final float IIIIIl11llIIlIllIllI1Il11;
      private final float lll1IlllII;
      private final float ll1I11II11llI;
      private final float Il1II1ll1II;
      private final ParticleEffect IIlIl1111ll1Il1IlIIII1IlIIIII1;
      private final ParticleEffect lI111lII1lll;
      private final int lll11l111l1IIIl1Il1111Il11l1;
      private static final int __avt = 23070;

      public float llIll11111Il11II1lI() {
         return this.I11I11I1ll1lIl11IIIllIl;
      }

      @Override
      public final String toString() {
         return "MojangApi[" + "gripX=" + this.I11I11I1ll1lIl11IIIllIl + ", " + "gripY=" + this.Il11l1IlI111l + ", " + "gripZ=" + this.IIIIIl11llIIlIllIllI1Il11 + ", " + "angle=" + this.lll1IlllII + ", " + "roll=" + this.ll1I11II11llI + ", " + "scale=" + this.Il1II1ll1II + ", " + "trail=" + this.IIlIl1111ll1Il1IlIIII1IlIIIII1 + ", " + "hit=" + this.lI111lII1lll + ", " + "arrowBone=" + this.lll11l111l1IIIl1Il1111Il11l1 + "]";
      }

      public MojangApi(float var1, float var2, float var3, float var4, float var5, float var6, ParticleEffect var7, ParticleEffect var8, int var9) {
         this.I11I11I1ll1lIl11IIIllIl = var1;
         this.Il11l1IlI111l = var2;
         this.IIIIIl11llIIlIllIllI1Il11 = var3;
         this.lll1IlllII = var4;
         this.ll1I11II11llI = var5;
         this.Il1II1ll1II = var6;
         this.IIlIl1111ll1Il1IlIIII1IlIIIII1 = var7;
         this.lI111lII1lll = var8;
         this.lll11l111l1IIIl1Il1111Il11l1 = var9;
      }

      public ParticleEffect IIIIlI1Il1llIl1I1ll1llI1l() {
         return this.lI111lII1lll;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public float lI1lllIIl1l1I111IllIlII1l1lI() {
         return this.IIIIIl11llIIlIllIllI1Il11;
      }

      public final void IIII1I1I1IllllIIlIlIII11(long var1, org.zenith.base.cloud.site.I1lIIII1III1lIlIl1l.II1Il11l111II11IIl var3, Throwable var4) {
      }

      public ParticleEffect ll11II1111ll11I1llI() {
         return this.IIlIl1111ll1Il1IlIIII1IlIIIII1;
      }

      public float l11lIIlIIllIllIl() {
         return this.ll1I11II11llI;
      }

      public float I1ll1Ill1l1I1() {
         return this.Il1II1ll1II;
      }

      public float lIllIIlI11l() {
         return this.Il11l1IlI111l;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.I11I11I1ll1lIl11IIIllIl, this.Il11l1IlI111l, this.IIIIIl11llIIlIllIllI1Il11, this.lll1IlllII, this.ll1I11II11llI, this.Il1II1ll1II, this.IIlIl1111ll1Il1IlIIII1IlIIIII1, this.lI111lII1lll, this.lll11l111l1IIIl1Il1111Il11l1);
      }

      public float ll1llI11I1lI11lIl1Il() {
         return this.lll1IlllII;
      }

      public int IIII1I1I1IllllIIlIlIII11() {
         return this.lll11l111l1IIIl1Il1111Il11l1;
      }
   }

   public enum l1I1IlllIlI {
      IIl1ll11II1,
      II1llIIIlIllI1111II1I11I11,
      I1I1Il1Il11,
      l1l1IIIlII11IllI11I11IlI1lI,
      ll1IllIIllIl1II1l,
      Ill111Il1IlI1l1Il;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class l1IIl11lI {
      private final lIIIIIll1I1I1I.lIIl11l111lIIl1ll lI1lIl1l1ll1l;
      private final float Il1IlllIllIIIIIlI1;
      private final float lI111IIIIIl1ll1lIl1IlIl;
      private final float lIIl1lII1l1l;
      private final String l1IIIIIlI1lll11II;
      private final ParticleEffect Illl11lIll1I1111ll1l;
      private final List<String> II1ll1lIl11Il1l11l;
      private static final int __avt = 23070;

      public lIIIIIll1I1I1I.lIIl11l111lIIl1ll l1l1I1l1Illll1l11llIIl11l() {
         return this.lI1lIl1l1ll1l;
      }

      public float hover() {
         return this.lIIl1lII1l1l;
      }

      @Override
      public final String toString() {
         return "l1IIl11lI[" + "kind=" + this.lI1lIl1l1ll1l + ", " + "scale=" + this.Il1IlllIllIIIIIlI1 + ", " + "speed=" + this.lI111IIIIIl1ll1lIl1IlIl + ", " + "hover=" + this.lIIl1lII1l1l + ", " + "quirk=" + this.l1IIIIIlI1lll11II + ", " + "accent=" + this.Illl11lIll1I1111ll1l + ", " + "behaviors=" + this.II1ll1lIl11Il1l11l + "]";
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public l1IIl11lI(lIIIIIll1I1I1I.lIIl11l111lIIl1ll var1, float var2, float var3, float var4, String var5, ParticleEffect var6, List<String> var7) {
         this.lI1lIl1l1ll1l = var1;
         this.Il1IlllIllIIIIIlI1 = var2;
         this.lI111IIIIIl1ll1lIl1IlIl = var3;
         this.lIIl1lII1l1l = var4;
         this.l1IIIIIlI1lll11II = var5;
         this.Illl11lIll1I1111ll1l = var6;
         this.II1ll1lIl11Il1l11l = var7;
      }

      public String IlIllllIII1I1II1lI11I1l11() {
         return this.l1IIIIIlI1lll11II;
      }

      public float I1ll1Ill1l1I1() {
         return this.Il1IlllIllIIIIIlI1;
      }

      public float ll1llII1IIII1I1lII11I() {
         return this.lI111IIIIIl1ll1lIl1IlIl;
      }

      public List<String> l1I1lllIll11() {
         return this.II1ll1lIl11Il1l11l;
      }

      public boolean Il11I1III1l(String var1) {
         if (__avt == 23070) {
            return this.II1ll1lIl11Il1l11l.contains(var1);
         } else {
            throw new IllegalStateException();
         }
      }

      public ParticleEffect I1III11IIlllIII1() {
         return this.Illl11lIll1I1111ll1l;
      }
   }

   public static final class l1lll11l1l {
      private final ParticleEffect III1l1lIlll1IlIlIIIIlI1I11l1;
      private final int lII11l1I1;
      private final float lII1IIl11I1l1lI;
      private final float IlllIll1IIlIll1llIl;
      private final float l1I1I1III1IlIIIll1IlIIl;
      private final float I1l11lI1IlII1II;
      private final float l1llIII1llI1llI1l;
      private final float IIllIlIll11I11l1lI1IlllIl;
      private final float lI1IIIl1lI1Ill11lIl1IllI11l;
      private final float l111III11l;
      private final lIIIIIll1I1I1I.l1I1IlllIlI lIlllIll1lll111llI11lIll1l1I;
      private static final int __avt = 23070;

      public float llIlIl11ll1II1llllI1I1111I11l1() {
         return this.lI1IIIl1lI1Ill11lIl1IllI11l;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.III1l1lIlll1IlIlIIIIlI1I11l1, this.lII11l1I1, this.lII1IIl11I1l1lI, this.IlllIll1IIlIll1llIl, this.l1I1I1III1IlIIIll1IlIIl, this.I1l11lI1IlII1II, this.l1llIII1llI1llI1l, this.IIllIlIll11I11l1lI1IlllIl, this.lI1IIIl1lI1Ill11lIl1IllI11l, this.l111III11l, this.lIlllIll1lll111llI11lIll1l1I);
      }

      public ParticleEffect l1l1lllII1lII1l1IllI1() {
         return this.III1l1lIlll1IlIlIIIIlI1I11l1;
      }

      public float lIl111lll1llIlI() {
         return this.l1I1I1III1IlIIIll1IlIIl;
      }

      public float I111IlIIlI1I1II11() {
         return this.l111III11l;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public float IlI1l1lllIIIIl1ll11l() {
         return this.I1l11lI1IlII1II;
      }

      public float llIII1I1IIlIlIlllIl11lIll111II() {
         return this.IIllIlIll11I11l1lI1IlllIl;
      }

      public float WeatherRenderer() {
         return this.lII1IIl11I1l1lI;
      }

      public float WeatherPresets() {
         return this.IlllIll1IIlIll1llIl;
      }

      public float IIlIl1111II1111llIIIl11IlI1l() {
         return this.l1llIII1llI1llI1l;
      }

      public lIIIIIll1I1I1I.l1I1IlllIlI lII1l1IIl111IlIl1l11I() {
         return this.lIlllIll1lll111llI11lIll1l1I;
      }

      public l1lll11l1l(
         ParticleEffect var1,
         int var2,
         float var3,
         float var4,
         float var5,
         float var6,
         float var7,
         float var8,
         float var9,
         float var10,
         lIIIIIll1I1I1I.l1I1IlllIlI var11
      ) {
         this.III1l1lIlll1IlIlIIIIlI1I11l1 = var1;
         this.lII11l1I1 = var2;
         this.lII1IIl11I1l1lI = var3;
         this.IlllIll1IIlIll1llIl = var4;
         this.l1I1I1III1IlIIIll1IlIIl = var5;
         this.I1l11lI1IlII1II = var6;
         this.l1llIII1llI1llI1l = var7;
         this.IIllIlIll11I11l1lI1IlllIl = var8;
         this.lI1IIIl1lI1Ill11lIl1IllI11l = var9;
         this.l111III11l = var10;
         this.lIlllIll1lll111llI11lIll1l1I = var11;
      }

      @Override
      public final String toString() {
         return "l1lll11l1l[" + "particle=" + this.III1l1lIlll1IlIlIIIIlI1I11l1 + ", " + "bone=" + this.lII11l1I1 + ", " + "x=" + this.lII1IIl11I1l1lI + ", " + "y=" + this.IlllIll1IIlIll1llIl + ", " + "z=" + this.l1I1I1III1IlIIIll1IlIIl + ", " + "rate=" + this.I1l11lI1IlII1II + ", " + "vx=" + this.l1llIII1llI1llI1l + ", " + "vy=" + this.IIllIlIll11I11l1lI1IlllIl + ", " + "vz=" + this.lI1IIIl1lI1Ill11lIl1IllI11l + ", " + "spread=" + this.l111III11l + ", " + "when=" + this.lIlllIll1lll111llI11lIll1l1I + "]";
      }

      public int l1l1II1I1ll11l1IlI1lI11l1() {
         return this.lII11l1I1;
      }
   }

   public enum lIIl11l111lIIl1ll {
      l1l11lIlIl,
      IlIIl11lIIlll11,
      lIlI1III1I1IlI1llllI,
      llI11III1llI1llI1I1IlII1,
      l11l11IllI;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
