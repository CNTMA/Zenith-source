package org.zenith;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Base64;

public final class Il1IlIIllI1l1IIll {
   private static final byte[] vg = new byte[]{90, 86, 76, 84};
   private static final byte vh = 1;
   private static final int vi = 16;
   private static final SecureRandom vj = new SecureRandom();
   private static final int __avt = __aetherealVaultGate();

   private static void II1Il11l111II11IIl(byte[] var0, long var1, boolean var3) {
      int var4 = var0.length;
      if (var4 >= 2) {
         int[] var5 = new int[var4];
         long var6 = var1 == 0L ? -7046029254386353131L : var1;

         for (int var8 = var4 - 1; var8 > 0; var8--) {
            long var10 = var6 ^ var6 << 13;
            long var11 = var10 ^ var10 >>> 7;
            var6 = var11 ^ var11 << 17;
            int var9 = Math.floorMod(var6, var8 + 1);
            var5[var8] = var9;
         }

         if (!var3) {
            for (int var12 = var4 - 1; var12 > 0; var12--) {
               l1I1IlllIlI(var0, var12, var5[var12]);
            }
         } else {
            for (int var13 = 1; var13 < var4; var13++) {
               l1I1IlllIlI(var0, var13, var5[var13]);
            }
         }
      }
   }

   private static byte[] IllI1l1l1(byte[] var0, byte[] var1) {
      byte[] var2 = Arrays.copyOf(var0, var0.length + var1.length);
      System.arraycopy(var1, 0, var2, var0.length, var1.length);
      return var2;
   }

   private static byte[] PotionItemFilter(byte[] var0) {
      try {
         return MessageDigest.getInstance("SHA-512").digest(var0);
      } catch (Exception var2) {
         throw new RuntimeException(var2);
      }
   }

   private Il1IlIIllI1l1IIll() {
   }

   public static byte[] l1I1IlllIlI(byte[] var0, byte[] var1, String var2) {
      if (__avt == 23070) {
         if (var1.length < 64) {
            throw new IllegalArgumentException("key must be >= 64 bytes");
         }

         try {
            ByteBuffer var3 = ByteBuffer.wrap(var0).order(ByteOrder.BIG_ENDIAN);
            byte[] var4 = new byte[vg.length];
            var3.get(var4);
            if (!Arrays.equals(var4, vg)) {
               throw new IllegalArgumentException("bad magic");
            }

            if (var3.get() != 1) {
               throw new IllegalArgumentException("bad version");
            }

            byte[] var5 = new byte[16];
            var3.get(var5);
            int var6 = Short.toUnsignedInt(var3.getShort());
            int var7 = var3.getInt();
            var3.position(var3.position() + var6);
            byte[] var8 = new byte[var7];
            var3.get(var8);
            long var9 = l1I1IlllIlI(IllI1l1l1(var1, 0, 8), var5);
            II1Il11l111II11IIl(var8, var9, true);
            byte[] var11 = IllI1l1l1(var1, 8, 40);
            l1I1IlllIlI(var8, var11, var5);
            Arrays.fill(var11, (byte)0);
            return llIlIl1lllI1III1I.MojangApi(var8, I1l11IIlIIIll1l1lI1II(var1, var2));
         } catch (RuntimeException var12) {
            throw var12;
         } catch (Exception var13) {
            throw new RuntimeException("vault open failed (wrong key/HWID/session or tampered)", var13);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static void l1I1IlllIlI(byte[] var0, byte[] var1, byte[] var2) {
      try {
         MessageDigest var3 = MessageDigest.getInstance("SHA-256");
         int var4 = 0;

         for (int var5 = 0; var4 < var0.length; var5++) {
            var3.reset();
            var3.update(var1);
            var3.update(var2);
            var3.update((byte)var5);
            var3.update((byte)(var5 >> 8));
            var3.update((byte)(var5 >> 16));
            byte[] var6 = var3.digest();
            int var7 = Math.min(var6.length, var0.length - var4);

            for (int var8 = 0; var8 < var7; var8++) {
               var0[var4 + var8] = (byte)(var0[var4 + var8] ^ var6[var8]);
            }

            var4 += var7;
         }
      } catch (Exception var9) {
         throw new RuntimeException(var9);
      }
   }

   private static void l1I1IlllIlI(byte[] var0, int var1, int var2) {
      byte var3 = var0[var1];
      var0[var1] = var0[var2];
      var0[var2] = var3;
   }

   private static String I1l11IIlIIIll1l1lI1II(byte[] var0, String var1) {
      byte[] var2 = PotionItemFilter(IllI1l1l1(IllI1l1l1(var0, 40, 24), var1.getBytes(StandardCharsets.UTF_8)));
      return Base64.getEncoder().encodeToString(var2);
   }

   private static long l1I1IlllIlI(byte[] var0, byte[] var1) {
      byte[] var2 = PotionItemFilter(IllI1l1l1(var0, var1));
      long var3 = 0L;

      for (int var5 = 0; var5 < 8; var5++) {
         var3 = var3 << 8 | var2[var5] & 255L;
      }

      return var3;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static byte[] II1Il11l111II11IIl(byte[] var0, byte[] var1, String var2) {
      if (__avt == 23070) {
         if (var1.length < 64) {
            throw new IllegalArgumentException("key must be >= 64 bytes");
         }

         try {
            byte[] var3 = new byte[16];
            vj.nextBytes(var3);
            byte[] var4 = llIlIl1lllI1III1I.I1lIIII1III1lIlIl1l((byte[])var0.clone(), I1l11IIlIIIll1l1lI1II(var1, var2));
            byte[] var5 = IllI1l1l1(var1, 8, 40);
            l1I1IlllIlI(var4, var5, var3);
            long var6 = l1I1IlllIlI(IllI1l1l1(var1, 0, 8), var3);
            II1Il11l111II11IIl(var4, var6, false);
            int var8 = 1 + Math.floorMod(var6, 48);
            byte[] var9 = new byte[var8];
            vj.nextBytes(var9);
            ByteBuffer var10 = ByteBuffer.allocate(vg.length + 1 + 16 + 2 + 4 + var8 + var4.length).order(ByteOrder.BIG_ENDIAN);
            var10.put(vg);
            var10.put((byte)1);
            var10.put(var3);
            var10.putShort((short)var8);
            var10.putInt(var4.length);
            var10.put(var9);
            var10.put(var4);
            Arrays.fill(var5, (byte)0);
            return var10.array();
         } catch (RuntimeException var11) {
            throw var11;
         } catch (Exception var12) {
            throw new RuntimeException("vault seal failed", var12);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static byte[] IllI1l1l1(byte[] var0, int var1, int var2) {
      return Arrays.copyOfRange(var0, var1, var1 + var2);
   }
}
