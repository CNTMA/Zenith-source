package org.zenith;

import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import net.minecraft.client.MinecraftClient;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@Allow2Generation(level = GenerationLevel.MAX, ignoreVirtualization = false)
public final class llIIII1Il1IIIIlI111ll1lIIlll {
   private static final int GR = 100000;
   private static final int GS = 1000000;
   private static final AtomicInteger GU = new AtomicInteger();
   private static final long GV = ThreadLocalRandom.current().nextLong();
   private static final int GW = 100000 + (int)((GV & 32767L) % 50000L) - 25000;
   private static final AtomicLong GX = new AtomicLong();
   private static final long GY = 1200L + Math.floorMod(GV >>> 17, 4000L);
   private static final AtomicBoolean GZ = new AtomicBoolean();
   private static final int __avt = __aetherealVaultGate();

   private void II1IIlI11I1IlIllIIIIII111lll1I() {
   }

   public static int IllI1lllllll1I1() {
      return GU.get();
   }

   public static void IllIl1lIll1llll11(int var0) {
      if (__avt == 23070) {
         if (var0 > 0) {
            GU.updateAndGet(var1 -> Math.min(1000000, var1 + var0));
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private llIIII1Il1IIIIlI111ll1lIIlll() {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static double IlIlIl1ll1l() {
      int var0 = GU.get();
      if (var0 <= 0) {
         return 1.0;
      }

      double var1 = Math.min(1.0, (double)var0 / GW);
      double var3 = var1 * var1 * 0.12;
      return 1.0 - var3;
   }

   public static void lI1Il1ll1l1l11III(int var0) {
      if (__avt == 23070) {
         if (var0 > 0) {
            GU.updateAndGet(var1 -> Math.max(0, var1 - var0));
         }
      } else {
         throw new IllegalStateException();
      }
   }

   @Allow2Generation(level = GenerationLevel.MAX, ignoreVirtualization = false)
   public static void MotorRotationConfig(int var0) {
      lIl11I1111lIll1lIll(var0, 1000000);
   }

   @Allow2Generation(level = GenerationLevel.MAX, ignoreVirtualization = false)
   public static void MotorClaudeRotationConfig(int var0) {
      int var1 = GU.get();
      if (var1 >= GW) {
         long var2 = IllI1I1IIIllllI.llll1lIl1I1lI1ll();
         long var4 = GX.get();
         if (var4 == 0L) {
            GX.compareAndSet(0L, var2 == 0L ? 1L : var2);
         } else if (var2 - var4 >= GY) {
            lIl11I1111lIll1lIll(var0, var1);
         }
      }
   }

   @Allow2Generation(level = GenerationLevel.MAX, ignoreVirtualization = false)
   private static void lIl11I1111lIll1lIll(int var0, int var1) {
      if (GZ.compareAndSet(false, true)) {
         int var2 = (int)((GV ^ (long)var0 << 24 ^ (long)var1 << 3) & 2147483647L);
         MinecraftClient var3 = MinecraftClient.getInstance();
         Runnable var4 = () -> org.zenith.client.modules.impl.combat.II1Il11l111II11IIl.FriendPreferences(var2);
         if (var3 != null) {
            var3.execute(var4);
         } else {
            var4.run();
         }
      }
   }
}
