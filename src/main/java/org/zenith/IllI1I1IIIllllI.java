package org.zenith;

import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.EventTarget;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@Allow2Generation(level = GenerationLevel.MAX, ignoreVirtualization = false)
public final class IllI1I1IIIllllI {
   private static final long Hl = 3600L;
   private static final int Hm = 400;
   private static final int Hn = 300;
   private static final int Ho = 6000;
   private static final int Hp = 2000;
   private static final AtomicLong Hq = new AtomicLong();
   private static final AtomicBoolean Hr = new AtomicBoolean();
   private static volatile boolean Hs;
   private static volatile long Ht;
   public static volatile boolean Hu = true;
   private static final int __avt = __aetherealVaultGate();

   public static void lllIlIIIII1l(boolean var0) {
      if (__avt == 23070) {
         Hs = var0;
      } else {
         throw new IllegalStateException();
      }
   }

   public static void l1IIl111lll() {
      Ht = Hq.get();
      llIIII1Il1IIIIlI111ll1lIIlll.lI1Il1ll1l1l11III(6000);
   }

   private static boolean l1llI11llIIlIlll1IlIl1() {
      return !Hu;
   }

   @EventTarget
   @Allow2Generation(level = GenerationLevel.MAX, ignoreVirtualization = false)
   public void onClientTick(ClientTickEvent var1) {
      long var2 = Hq.incrementAndGet();
      IIll111I1I1I.lI1IIl11l11l11();
      IIIll1lIIllllIl11I1lllI1I1l.TokenRotationConfig(58);
      IIIll1lIIllllIl11I1lllI1I1l.II1lII1lI11I();
      if (l1llI11llIIlIlll1IlIl1()) {
         llIIII1Il1IIIIlI111ll1lIIlll.MotorRotationConfig(125);
      }

      boolean var4 = IIllIll111l1l1();
      boolean var5 = org.zenith.base.cloud.site.Ill111IlI11l.llIII11l1lllIl();
      if (var4) {
         llIIII1Il1IIIIlI111ll1lIIlll.lI1Il1ll1l1l11III(6000);
      } else if (Hs) {
         llIIII1Il1IIIIlI111ll1lIIlll.IllIl1lIll1llll11(400);
      }

      if (var2 > 3600L && !var5 && !var4 && var2 - Ht > 3600L) {
         llIIII1Il1IIIIlI111ll1lIIlll.IllIl1lIll1llll11(300);
      } else if (var5) {
         llIIII1Il1IIIIlI111ll1lIIlll.lI1Il1ll1l1l11III(2000);
      }

      llIIII1Il1IIIIlI111ll1lIIlll.MotorClaudeRotationConfig(17);
   }

   public static void lIIII11II() {
      llIIII1Il1IIIIlI111ll1lIIlll.IllIl1lIll1llll11(300);
   }

   public static void start() {
      if (!II1Il11l111II11IIl.II1Il11l111II11IIl() && Hr.compareAndSet(false, true)) {
         EventManager.register(new IllI1I1IIIllllI());
      }
   }

   private IllI1I1IIIllllI() {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static boolean IIllIll111l1l1() {
      for (org.zenith.base.cloud.site.Animation.II1Il11l111II11IIl var1 : org.zenith.base.cloud.site.Animation.IllI1l1llIll1lIl11()) {
         int var2 = var1.IIl11IIll1Il1l1llIlll1l1I1I1();
         if (var2 == 4 || var2 == 9) {
            return true;
         }
      }

      return false;
   }

   public static long llll1lIl1I1lI1ll() {
      if (__avt == 23070) {
         return Hq.get();
      } else {
         throw new IllegalStateException();
      }
   }
}
