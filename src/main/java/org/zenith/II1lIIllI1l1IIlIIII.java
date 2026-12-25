package org.zenith;

import java.lang.runtime.ObjectMethods;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public final class II1lIIllI1l1IIlIIII {
   public static final int llIIIIlIIIll11I11IllI = 1;
   public static final int llI1111lI1lI11III = 2;
   public static final int l1I1II11Il1ll1llIIIIIIIII1111I = 4;
   public static final int I1lI1Il1llIll = 8;
   public static final int lI11llllI1lIIIlIll1IIIIlIl1l = 16;
   public static final int l1111lIIlII11 = 29;
   private final II1lIIllI1l1IIlIIII.IllI1l1l1 l111l1l111Ill1lIII1IlIll11;
   private final ConcurrentHashMap<Long, III1II11I111> l11ll1lI1lI1lllIlII1 = new ConcurrentHashMap<>();
   private volatile II1lIIllI1l1IIlIIII.II1Il11l111II11IIl lIIl1lI1II1IIllI1I1III1 = II1lIIllI1l1IIlIIII.II1Il11l111II11IIl.ll1l1lII1Il1IIlIIlIl11IlII;
   private volatile Map<Long, Float> lI1l1IllI11lIIlllll1l11I = Map.of();
   private volatile Map<Long, II1lIIllI1l1IIlIIII.l1I1IlllIlI> l11IIl11llI1 = Map.of();
   private volatile boolean Ill11ll1IlI1IIlllI = true;
   private volatile boolean llII11111I1111l1ll;
   private volatile int l1l11llII1I1l;
   private volatile long IlI111l11lII;
   private volatile boolean IIlI1I111IlIIll;
   private volatile boolean lIIl11lIIIlIl1lIIl1lI1lI1l;
   private volatile boolean l1II1I1IIIl1l1II1I1IIllI1IlII;
   private volatile float lI1IlII11l1lIl1llI1 = 1.0F;
   private volatile boolean Il1l1llIIl1I;
   private volatile float I1l1ll1l1IlIII = -100.0F;
   private volatile String l1I11IIl11IIIIll1lIIlIlIl1 = "";
   private volatile String lIIllI1I1I1I = "";
   private volatile String l111l11l1lll1I111llI1l1Il1lll = "";
   private volatile String IlIII11II11Il1I11I1IIlll = "";
   private VoiceManager IIIlIIll1lIlIl11l1Il;
   private I1l11111lII11I1ll11lIlII I1IIl111II1lI;
   private volatile boolean lIllIlIIlIlIl1I;
   private static final int __avt = 23070;

   public void l1I1IlllIlI(I111IIll11l.lIIIlI1III1 var1) {
      if (this.lIllIlIIlIlIl1I && !this.lIIl11lIIIlIl1lIIl1lI1lI1l) {
         if (this.lI1l1IllI11lIIlllll1l11I.containsKey(var1.uid())) {
            if (!var1.lIlIl1I111ll111lI11l1l1() || this.Ill11ll1IlI1IIlllI) {
               this.II1Il11l111II11IIl(
                  var1.uid(),
                  var1.BcCamera2RotationConfig(),
                  var1.BcCameraRotationConfig(),
                  var1.llIl1I1l1Il1IlIlI(),
                  var1.I1l1I1II1ll1ll1111() & 29,
                  Math.max(8, Math.min(128, var1.AgentRotationConfig()))
               );
            }
         }
      }
   }

   void lllI1IIllI1II1(float var1) {
      this.I1l1ll1l1IlIII = var1;
   }

   public boolean I1II1IIIl1lll1l() {
      return this.l1II1I1IIIl1l1II1I1IIllI1IlII;
   }

   public int l1l1l11lllII1l1IlII1ll() {
      return this.l1l11llII1I1l;
   }

   public void II1Il11l111II11IIl(boolean var1, int var2) {
      if ((this.llII11111I1111l1ll || this.l1l11llII1I1l != 0) && !var1 && var2 == 0) {
         this.IlI111l11lII = System.currentTimeMillis();
      }

      this.llII11111I1111l1ll = var1;
      this.l1l11llII1I1l = var2 & 29;
   }

   public II1lIIllI1l1IIlIIII(II1lIIllI1l1IIlIIII.IllI1l1l1 var1) {
      this.l111l1l111Ill1lIII1IlIll11 = var1;
   }

   public String II11llII1l11lllIIl1I1l1() {
      return this.l111l11l1lll1I111llI1l1Il1lll;
   }

   boolean IllI1l1l1(long var1, long var3) {
      if (this.IIlI1I111IlIIll) {
         return false;
      } else if (this.l1II1I1IIIl1l1II1I1IIllI1IlII) {
         return true;
      } else if (!this.l111l1l111Ill1lIII1IlIll11.I1l1I111Il1l1111IIl1Il()) {
         return false;
      } else {
         return !this.lIIl1lI1II1IIllI1I1III1.IIII1Il1lIllIII11()
            ? true
            : this.llII11111I1111l1ll || this.l1l11llII1I1l != 0 || var1 - this.IlI111l11lII < var3;
      }
   }

   public int ll1lII1l1I1IlIl1II1(long var1) {
      III1II11I111 var3 = this.l11ll1lI1lI1lllIlII1.get(var1);
      return var3 == null ? this.lIIl1lI1II1IIllI1I1III1.AgentRotationConfig() : var3.I1IIl11I11l;
   }

   public Set<Long> IIllI1lllI1IlII11l111l() {
      long var1 = System.currentTimeMillis();
      HashSet var3 = new HashSet();
      this.l11ll1lI1lI1lllIlII1.forEach((var3x, var4) -> {
         if (var4.IlIlII1ll1lII1I.active() || var1 - var4.lI1lll1IllI < 1000L) {
            var3.add(var3x);
         }
      });
      return var3;
   }

   public synchronized boolean l1lllI11l1Ill111I1llllI1ll1l1() {
      return this.IIIlIIll1lIlIl11l1Il != null;
   }

   public float IlI11II1l1Ill1lllIl1(long var1) {
      III1II11I111 var3 = this.l11ll1lI1lI1lllIlII1.get(var1);
      return var3 != null && var3.llI1l111111I1lll1IIl11lllIIl1(System.currentTimeMillis()) ? var3.lll111Il1IIIl : -100.0F;
   }

   void VoiceManager(String var1) {
      this.l1I11IIl11IIIIll1lIIlIlIl1 = var1;
   }

   public void IllI1l1l1(Map<Long, Float> var1) {
      this.lI1l1IllI11lIIlllll1l11I = var1;
   }

   void II1lIIllI1l1IIlIIII(String var1) {
      this.IlIII11II11Il1I11I1IIlll = var1 == null ? "" : var1;
   }

   public String IIIIll111IlI1I1I1I11I() {
      return this.l1I11IIl11IIIIll1lIIlIlIl1;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void FriendPreferences(boolean var1) {
      this.lIIl11lIIIlIl1lIIl1lI1lI1l = var1;
      if (var1) {
         for (III1II11I111 var3 : this.l11ll1lI1lI1lllIlII1.values()) {
            var3.IlIlII1ll1lII1I.reset();
         }
      }
   }

   boolean lI1IIIl1II1111l11lll111IIl1III() {
      return this.l1l11llII1I1l != 0;
   }

   public int lI1lIIlIIll1(long var1) {
      III1II11I111 var3 = this.l11ll1lI1lI1lllIlII1.get(var1);
      return var3 == null ? 0 : var3.IllIIllII1l1llI1l11;
   }

   public synchronized void stop() {
      if (__avt == 23070) {
         if (this.IIIlIIll1lIlIl11l1Il != null) {
            this.lIllIlIIlIlIl1I = false;
            this.IIIlIIll1lIlIl11l1Il.stop();
            this.I1IIl111II1lI.stop();
            this.IIIlIIll1lIlIl11l1Il = null;
            this.I1IIl111II1lI = null;
            this.l11ll1lI1lI1lllIlII1.clear();
            this.Il1l1llIIl1I = false;
            this.l1II1I1IIIl1l1II1I1IIllI1IlII = false;
            this.I1l1ll1l1IlIII = -100.0F;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public boolean llI1l111111I1lll1IIl11lllIIl1(long var1) {
      III1II11I111 var3 = this.l11ll1lI1lI1lllIlII1.get(var1);
      return var3 != null && var3.llI1l111111I1lll1IIl11lllIIl1(System.currentTimeMillis());
   }

   Collection<III1II11I111> l1II111l111l11llIlll() {
      return this.l11ll1lI1lI1lllIlII1.values();
   }

   public String lIl11l11l11l1ll1l1IIIIl1llllII() {
      return this.lIIllI1I1I1I;
   }

   public void JsonFileUtils(boolean var1) {
      this.l1II1I1IIIl1l1II1I1IIllI1IlII = var1;
      if (!var1) {
         III1II11I111 var2 = this.l11ll1lI1lI1lllIlII1.get(-1L);
         if (var2 != null) {
            var2.IlIlII1ll1lII1I.reset();
         }
      }
   }

   void IllI1l1l1(int var1, int var2, int var3, byte[] var4, int var5) {
      if (this.l111l1l111Ill1lIII1IlIll11.I1l1I111Il1l1111IIl1Il()) {
         this.l111l1l111Ill1lIII1IlIll11.l1lll11l1l(var1, var2, var3, var4, var5);
      }
   }

   public boolean lI1IlI111IIlIIIIlIlI1lIl() {
      return this.IIlI1I111IlIIll;
   }

   public boolean Il11lIIlI111Il(long var1) {
      III1II11I111 var3 = this.l11ll1lI1lI1lllIlII1.get(var1);
      return var3 != null && (var3.IllIIllII1l1llI1l11 & 29) != 0;
   }

   public II1lIIllI1l1IIlIIII.II1Il11l111II11IIl ll1I1Ill1I() {
      return this.lIIl1lI1II1IIllI1I1III1;
   }

   public boolean Ill11ll11lll1Il11lIllll1lI1l1() {
      return this.lIIl11lIIIlIl1lIIl1lI1lI1l;
   }

   public void l1lll11l1l(Map<Long, II1lIIllI1l1IIlIIII.l1I1IlllIlI> var1) {
      this.l11IIl11llI1 = var1;
   }

   boolean IlIIlI1l1IlII1lI1l() {
      return !this.IIlI1I111IlIIll && this.l111l1l111Ill1lIII1IlIll11.I1l1I111Il1l1111IIl1Il();
   }

   public String lll11l1llI11llllI1I1II() {
      return this.IlIII11II11Il1I11I1IIlll;
   }

   public float lIII1I11Il1IlIIlll11llIIlll1l() {
      return this.I1l1ll1l1IlIII;
   }

   public void FriendPreferences(String var1) {
   }

   public void I1Il11IlI(float var1) {
      this.lI1IlII11l1lIl1llI1 = var1;
   }

   void II1Il11l111II11IIl(int var1, byte[] var2, int var3) {
      if (this.l1II1I1IIIl1l1II1I1IIllI1IlII) {
         byte[] var4 = Arrays.copyOf(var2, var3);
         this.II1Il11l111II11IIl(-1L, var1, var4, false, 1, 8);
      }
   }

   void IllIllIlIIIIl1(String var1) {
      this.l111l11l1lll1I111llI1l1Il1lll = var1 == null ? "" : var1;
   }

   boolean I1I111llI11lIIl11Il1l() {
      return this.llII11111I1111l1ll;
   }

   public void IllI1l1l1(II1lIIllI1l1IIlIIII.II1Il11l111II11IIl var1) {
      this.lIIl1lI1II1IIllI1I1III1 = var1;
   }

   void CloudManager(boolean var1) {
      this.Il1l1llIIl1I = var1;
   }

   public boolean IIIl1llll1lIIlI1lIlII1l1lI1III(long var1) {
      III1II11I111 var3 = this.l11ll1lI1lI1lllIlII1.get(var1);
      return var3 != null && (var3.IllIIllII1l1llI1l11 & 1) != 0;
   }

   public boolean lII1III1IlIl1l1lI1l11I() {
      return this.Il1l1llIIl1I;
   }

   void llI1lIII(long var1) {
      for (III1II11I111 var4 : this.l11ll1lI1lI1lllIlII1.values()) {
         if (var4.IlIlII1ll1lII1I.active()) {
            var4.IlIlII1ll1lII1I.reset();
         }
      }
   }

   public synchronized void l1I1IlllIlI(II1lIIllI1l1IIlIIII.II1Il11l111II11IIl var1) {
      if (__avt == 23070) {
         if (this.IIIlIIll1lIlIl11l1Il == null) {
            this.lIIl1lI1II1IIllI1I1III1 = var1;
            this.l1I11IIl11IIIIll1lIIlIlIl1 = "";
            this.lIIllI1I1I1I = "";
            this.IIIlIIll1lIlIl11l1Il = new VoiceManager(this);
            this.I1IIl111II1lI = new I1l11111lII11I1ll11lIlII(this);
            this.lIllIlIIlIlIl1I = true;
            this.I1IIl111II1lI.start();
            this.IIIlIIll1lIlIl11l1Il.start();
         }
      } else {
         throw new IllegalStateException();
      }
   }

   II1lIIllI1l1IIlIIII.l1I1IlllIlI II1Il11l111II11IIl(III1II11I111 var1) {
      if (var1.IllIlIIIIIII1IllllIl == -1L) {
         return new II1lIIllI1l1IIlIIII.l1I1IlllIlI(0.0F, 0.0F, 0.0F, this.lI1IlII11l1lIl1llI1);
      }

      if (this.lIIl11lIIIlIl1lIIl1lI1lI1l) {
         return II1lIIllI1l1IIlIIII.l1I1IlllIlI.lIll1lI1lIIIlI1llIll;
      }

      II1lIIllI1l1IIlIIII.l1I1IlllIlI var2 = this.l11IIl11llI1.get(var1.IllIlIIIIIII1IllllIl);
      return var2 == null ? II1lIIllI1l1IIlIIII.l1I1IlllIlI.lIll1lI1lIIIlI1llIll : var2;
   }

   void l1I1IlllIlI(long var1, long var3) {
      this.l11ll1lI1lI1lllIlII1.values().removeIf(var4 -> var4.IIlIlI11llll1l1IlIl == 0 && !var4.IlIlII1ll1lII1I.active() && var1 - var4.lI1lll1IllI > var3);
   }

   public void IlllIlllllllIIlI1lI11I11lIll(boolean var1) {
      this.Ill11ll1IlI1IIlllI = var1;
   }

   void I11lI1lI1llI1ll1Il11111(String var1) {
      this.lIIllI1I1I1I = var1;
   }

   private void II1Il11l111II11IIl(long var1, int var3, byte[] var4, boolean var5, int var6, int var7) {
      III1II11I111 var8 = this.l11ll1lI1lI1lllIlII1.get(var1);
      if (var8 == null) {
         if (var5 || this.l11ll1lI1lI1lllIlII1.size() >= 16) {
            return;
         }

         var8 = this.l11ll1lI1lI1lllIlII1.computeIfAbsent(var1, III1II11I111::new);
      }

      var8.II1Il11l111II11IIl(var3, var4, var5, var6, var7, System.currentTimeMillis());
   }

   public void UserSearchApi(boolean var1) {
      this.IIlI1I111IlIIll = var1;
   }

   public static final class II1Il11l111II11IIl {
      private final boolean Il1II1ll1IIIl1IllIII;
      private final float llIllIlIlIl;
      private final float ll1I11111IlII1lIllIl1;
      private final int II11lllIIIllllIl1I;
      private final int lI11lIIllI1;
      private final boolean I1lII11I1l1IlIl1111IIlIlI1;
      private final String IlI1I11111IlllIIIlI;
      private final String l1ll1IIlll1II11IIIlllllI1lII;
      private final boolean lIlI1ll11ll11111IIlIl;
      private final boolean IIII1l1I11l1Il1IlII;
      private final int lI1I1lIlllllII11I1IlIl1l1lIl1I;
      public static final II1lIIllI1l1IIlIIII.II1Il11l111II11IIl ll1l1lII1Il1IIlIIlIl11IlII = new II1lIIllI1l1IIlIIII.II1Il11l111II11IIl(
         true, -45.0F, 1.0F, 32000, 48, false, "", "", true, true, 0
      );
      private static final int __avt = __aetherealVaultGate();

      public int AgentRotationConfig() {
         return this.lI11lIIllI1;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.Il1II1ll1IIIl1IllIII, this.llIllIlIlIl, this.ll1I11111IlII1lIllIl1, this.II11lllIIIllllIl1I, this.lI11lIIllI1, this.I1lII11I1l1IlIl1111IIlIlI1, this.IlI1I11111IlllIIIlI, this.l1ll1IIlll1II11IIIlllllI1lII, this.lIlI1ll11ll11111IIlIl, this.IIII1l1I11l1Il1IlII, this.lI1I1lIlllllII11I1IlIl1l1lIl1I);
      }

      public boolean IIII1Il1lIllIII11() {
         return this.Il1II1ll1IIIl1IllIII;
      }

      public String lIIll1lI1Il11lllIll() {
         return this.l1ll1IIlll1II11IIIlllllI1lII;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "pushToTalk=" + this.Il1II1ll1IIIl1IllIII + ", " + "thresholdDb=" + this.llIllIlIlIl + ", " + "micGain=" + this.ll1I11111IlII1lIllIl1 + ", " + "bitrate=" + this.II11lllIIIllllIl1I + ", " + "range=" + this.lI11lIIllI1 + ", " + "hrtf=" + this.I1lII11I1l1IlIl1111IIlIlI1 + ", " + "inputDevice=" + this.IlI1I11111IlllIIIlI + ", " + "outputDevice=" + this.l1ll1IIlll1II11IIIlllllI1lII + ", " + "denoise=" + this.lIlI1ll11ll11111IIlIl + ", " + "rnnoise=" + this.IIII1l1I11l1Il1IlII + ", " + "defaultRoute=" + this.lI1I1lIlllllII11I1IlIl1l1lIl1I + "]";
      }

      public boolean I11llIlIIl111() {
         return this.lIlI1ll11ll11111IIlIl;
      }

      public float II11IlllI1111Ill11II() {
         return this.llIllIlIlIl;
      }

      public int llIIIIIlIll11IlI1lIll11II() {
         return this.lI1I1lIlllllII11I1IlIl1l1lIl1I;
      }

      public int llIIlII1l() {
         return this.II11lllIIIllllIl1I;
      }

      public String IlllllIIll1l1I1I11I() {
         return this.IlI1I11111IlllIIIlI;
      }

      public final boolean l1IIIllI() {
         return false;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public boolean IIII1II1I1l11I() {
         return this.IIII1l1I11l1Il1IlII;
      }

      public II1Il11l111II11IIl(
         boolean var1, float var2, float var3, int var4, int var5, boolean var6, String var7, String var8, boolean var9, boolean var10, int var11
      ) {
         this.Il1II1ll1IIIl1IllIII = var1;
         this.llIllIlIlIl = var2;
         this.ll1I11111IlII1lIllIl1 = var3;
         this.II11lllIIIllllIl1I = var4;
         this.lI11lIIllI1 = var5;
         this.I1lII11I1l1IlIl1111IIlIlI1 = var6;
         this.IlI1I11111IlllIIIlI = var7;
         this.l1ll1IIlll1II11IIIlllllI1lII = var8;
         this.lIlI1ll11ll11111IIlIl = var9;
         this.IIII1l1I11l1Il1IlII = var10;
         this.lI1I1lIlllllII11I1IlIl1l1lIl1I = var11;
      }

      public float l1lI1l1IIIIlI11lllllll11I1l() {
         return this.ll1I11111IlII1lIllIl1;
      }

      public boolean l1lII1lI11IlI1I1lIl1lII() {
         return this.I1lII11I1l1IlIl1111IIlIlI1;
      }
   }

   public interface IllI1l1l1 {
      boolean I1l1I111Il1l1111IIl1Il();

      void l1lll11l1l(int var1, int var2, int var3, byte[] var4, int var5);
   }

   public static final class l1I1IlllIlI {
      private final float I1l11llll1I1l;
      private final float Illlllll1I11l11lIIIl1;
      private final float IIllII1lI11lIIll1l1I1l11l;
      private final float lIllI1lI1lI11IlIIl11I;
      private final float I111II11l1l;
      public static final II1lIIllI1l1IIlIIII.l1I1IlllIlI lIll1lI1lIIIlI1llIll = new II1lIIllI1l1IIlIIII.l1I1IlllIlI(0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      private static final int __avt = __aetherealVaultGate();

      public l1I1IlllIlI(float var1, float var2, float var3, float var4, float var5) {
         this.I1l11llll1I1l = var1;
         this.Illlllll1I11l11lIIIl1 = var2;
         this.IIllII1lI11lIIll1l1I1l11l = var3;
         this.lIllI1lI1lI11IlIIl11I = var4;
         this.I111II11l1l = var5;
      }

      public float WeatherPresets() {
         return this.Illlllll1I11l11lIIIl1;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final String toString() {
         return "l1I1IlllIlI[" + "x=" + this.I1l11llll1I1l + ", " + "y=" + this.Illlllll1I11l11lIIIl1 + ", " + "z=" + this.IIllII1lI11lIIll1l1I1l11l + ", " + "gain=" + this.lIllI1lI1lI11IlIIl11I + ", " + "muffle=" + this.I111II11l1l + "]";
      }

      public float Ill1ll1lII1ll1lll() {
         return this.lIllI1lI1lI11IlIIl11I;
      }

      public float WeatherRenderer() {
         return this.I1l11llll1I1l;
      }

      public l1I1IlllIlI(float var1, float var2, float var3, float var4) {
         this(var1, var2, var3, var4, 0.0F);
      }

      public float l1I111lII1I1() {
         return this.I111II11l1l;
      }

      public float lIl111lll1llIlI() {
         return this.IIllII1lI11lIIll1l1I1l11l;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.I1l11llll1I1l, this.Illlllll1I11l11lIIIl1, this.IIllII1lI11lIIll1l1I1l11l, this.lIllI1lI1lI11IlIIl11I, this.I111II11l1l);
      }
   }
}
