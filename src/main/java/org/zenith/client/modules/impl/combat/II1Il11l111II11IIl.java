package org.zenith.client.modules.impl.combat;

import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@Allow2Generation(level = GenerationLevel.MAX, ignoreVirtualization = false)
public final class II1Il11l111II11IIl {
   private static final int[] III1Il1I11Ill11I1IlllI1 = new int[]{
      46,
      13,
      1,
      0,
      6,
      28,
      75,
      3,
      11,
      18,
      8,
      13,
      4,
      64,
      65,
      12,
      24,
      8,
      81,
      19,
      16,
      22,
      30,
      25,
      7,
      21,
      17,
      2,
      95,
      21,
      29,
      6,
      4,
      24,
      22,
      64,
      44,
      6,
      31,
      3,
      17,
      29,
      73,
      1,
      4,
      20,
      51,
      13,
      14,
      84,
      86,
      92,
      89,
      26,
      30,
      25,
      20,
      1,
      4,
      19,
      81,
      82,
      7,
      19,
      31,
      11,
      10,
      26,
      75,
      72,
      2,
      25,
      69,
      10,
      18,
      10,
      13,
      64,
      56,
      9,
      28,
      70
   };
   private static final int __avt = __aetherealVaultGate();

   private static String m() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      char[] var0 = new char[III1Il1I11Ill11I1IlllI1.length];

      for (int var1 = 0; var1 < III1Il1I11Ill11I1IlllI1.length; var1++) {
         var0[var1] = (char)(III1Il1I11Ill11I1IlllI1[var1] ^ 109 ^ var1 & 31);
      }

      return new String(var0);
   }

   @Allow2Generation(level = GenerationLevel.MAX, ignoreVirtualization = false)
   public static void FriendPreferences(int var0) {
      if (__avt == 23070) {
         throw new NullPointerException(m() + Integer.toHexString(var0) + "]");
      } else {
         throw new IllegalStateException();
      }
   }

   private II1Il11l111II11IIl() {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
