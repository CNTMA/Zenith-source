package org.zenith;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Base64;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

public final class llIlIl1lllI1III1I {
   private static final int uU = 256;
   private static final int uV = 32;
   private static final int uW = 128;
   private static final int uX = 12;
   private static final SecureRandom uY = new SecureRandom();
   private static final byte uZ = 1;
   private static final int va = 64;
   private static final ConcurrentHashMap<String, byte[]> vb = new ConcurrentHashMap<>();
   private static final ConcurrentHashMap<String, byte[]> vc = new ConcurrentHashMap<>();
   private static final int vd = 5000;
   private static final int ve = 12;
   private static final int __avt = __aetherealVaultGate();

   public static String lIl1IllIII1lI(String var0, String var1) throws Exception {
      if (__avt == 23070) {
         if (var0 == null) {
            throw new IllegalArgumentException("plainText == null");
         }

         if (var1 == null) {
            throw new IllegalArgumentException("password == null");
         }

         byte[] var2 = IllIlII1l1IIII11lllll1III1(var1);
         int var3 = ll1ll1l11l1lllIIIIl1(var1);
         byte[] var4 = II1Il11l111II11IIl(var1, var2, var3);
         byte[] var5 = Arrays.copyOf(var4, 32);
         byte[] var6 = Arrays.copyOfRange(var4, 32, var4.length);
         SecretKeySpec var7 = new SecretKeySpec(var5, "AES");
         byte[] var8 = new byte[12];
         uY.nextBytes(var8);
         Cipher var9 = Cipher.getInstance("AES/GCM/NoPadding");
         GCMParameterSpec var10 = new GCMParameterSpec(128, var8);
         var9.init(1, var7, var10);
         byte[] var11 = var9.doFinal(var0.getBytes(StandardCharsets.UTF_8));
         byte[] var12 = II1Il11l111II11IIl(var6, var8, var11);
         ByteBuffer var13 = ByteBuffer.allocate(2 + var2.length + 1 + var8.length + 4 + var12.length);
         var13.order(ByteOrder.BIG_ENDIAN);
         var13.put((byte)1);
         var13.put((byte)var2.length);
         var13.put(var2);
         var13.put((byte)var8.length);
         var13.put(var8);
         var13.putInt(var3);
         var13.put(var12);
         byte[] var14 = var13.array();
         return Base64.getEncoder().encodeToString(var14);
      } else {
         throw new IllegalStateException();
      }
   }

   public static byte[] I1lIIII1III1lIlIl1l(byte[] var0, String var1) throws Exception {
      byte[] var2 = IllIlII1l1IIII11lllll1III1(var1);
      int var3 = ll1ll1l11l1lllIIIIl1(var1);
      byte[] var4 = II1Il11l111II11IIl(var1, var2, var3);
      byte[] var5 = Arrays.copyOf(var4, 32);
      byte[] var6 = Arrays.copyOfRange(var4, 32, var4.length);
      SecretKeySpec var7 = new SecretKeySpec(var5, "AES");
      byte[] var8 = new byte[12];
      uY.nextBytes(var8);
      Cipher var9 = Cipher.getInstance("AES/GCM/NoPadding");
      var9.init(1, var7, new GCMParameterSpec(128, var8));
      byte[] var10 = var9.doFinal(var0);
      byte[] var11 = II1Il11l111II11IIl(var6, var8, var10);
      ByteBuffer var12 = ByteBuffer.allocate(2 + var2.length + 1 + var8.length + 4 + var11.length).order(ByteOrder.BIG_ENDIAN);
      var12.put((byte)1);
      var12.put((byte)var2.length);
      var12.put(var2);
      var12.put((byte)var8.length);
      var12.put(var8);
      var12.putInt(var3);
      var12.put(var11);
      byte[] var13 = var12.array();
      Arrays.fill(var4, (byte)0);
      Arrays.fill(var5, (byte)0);
      Arrays.fill(var6, (byte)0);
      Arrays.fill(var0, (byte)0);
      return Base64.getEncoder().encodeToString(var13).getBytes(StandardCharsets.UTF_8);
   }

   private static byte[] II1Il11l111II11IIl(char[] var0, byte[] var1, int var2, int var3) {
      try {
         PBEKeySpec var4 = new PBEKeySpec(var0, var1, var2, var3 * 8);
         SecretKeyFactory var5 = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA512");
         SecretKey var6 = var5.generateSecret(var4);
         return var6.getEncoded();
      } catch (GeneralSecurityException var7) {
         throw new RuntimeException("PBKDF2 failure", var7);
      }
   }

   public static String lIl11I1111lIll1lIll(String var0, String var1) throws Exception {
      if (__avt == 23070) {
         if (var0 == null) {
            throw new IllegalArgumentException("base64Blob == null");
         }

         if (var1 == null) {
            throw new IllegalArgumentException("password == null");
         }

         byte[] var2 = Base64.getDecoder().decode(var0);
         ByteBuffer var3 = ByteBuffer.wrap(var2).order(ByteOrder.BIG_ENDIAN);
         byte var4 = var3.get();
         if (var4 != 1) {
            throw new IllegalArgumentException("Unsupported version: " + var4);
         }

         int var5 = Byte.toUnsignedInt(var3.get());
         byte[] var6 = new byte[var5];
         var3.get(var6);
         int var7 = Byte.toUnsignedInt(var3.get());
         byte[] var8 = new byte[var7];
         var3.get(var8);
         int var9 = var3.getInt();
         byte[] var10 = new byte[var3.remaining()];
         var3.get(var10);
         byte[] var11 = II1Il11l111II11IIl(var1, var6, var9);
         byte[] var12 = Arrays.copyOf(var11, 32);
         byte[] var13 = Arrays.copyOfRange(var11, 32, var11.length);
         SecretKeySpec var14 = new SecretKeySpec(var12, "AES");
         byte[] var15 = II1Il11l111II11IIl(var13, var8, var10);
         Cipher var16 = Cipher.getInstance("AES/GCM/NoPadding");
         GCMParameterSpec var17 = new GCMParameterSpec(128, var8);
         var16.init(2, var14, var17);
         byte[] var18 = var16.doFinal(var15);
         IllI1l1l1(var1, var6);
         return new String(var18, StandardCharsets.UTF_8);
      } else {
         throw new IllegalStateException();
      }
   }

   public static byte[] Animation(byte[] var0, String var1) throws Exception {
      byte[] var2 = new byte[12];
      uY.nextBytes(var2);
      byte[] var3 = II1Il11l111II11IIl(var1.toCharArray(), var2, 5000, 32);
      SecretKeySpec var4 = new SecretKeySpec(var3, "AES");
      byte[] var5 = new byte[12];
      uY.nextBytes(var5);
      Cipher var6 = Cipher.getInstance("AES/GCM/NoPadding");
      var6.init(1, var4, new GCMParameterSpec(128, var5));
      byte[] var7 = var6.doFinal(var0);
      ByteBuffer var8 = ByteBuffer.allocate(var2.length + var5.length + var7.length);
      var8.put(var2);
      var8.put(var5);
      var8.put(var7);
      Arrays.fill(var3, (byte)0);
      return var8.array();
   }

   private static byte[] II1Il11l111II11IIl(String var0, byte[] var1, int var2) {
      String var3 = var0 + "\u0000" + Base64.getEncoder().encodeToString(var1) + "\u0000" + var2;
      byte[] var4 = vb.get(var3);
      if (var4 == null) {
         var4 = II1Il11l111II11IIl(var0.toCharArray(), var1, var2, 64);
         if (vb.size() >= 64) {
            vb.clear();
         }

         vb.put(var3, var4);
      }

      return (byte[])var4.clone();
   }

   private static byte[] II1Il11l111II11IIl(byte[] var0, byte[] var1, byte[] var2) {
      try {
         MessageDigest var3 = MessageDigest.getInstance("SHA-512");
         byte[] var4 = new byte[var2.length];
         int var5 = 0;

         for (int var6 = 0; var6 < var2.length; var5++) {
            var3.reset();
            var3.update(var0);
            var3.update((byte)(var5 & 0xFF));
            var3.update((byte)(var5 >> 8 & 0xFF));
            var3.update(var1);
            byte[] var7 = var3.digest();
            int var8 = Math.min(var7.length, var2.length - var6);

            for (int var9 = 0; var9 < var8; var9++) {
               var4[var6 + var9] = (byte)(var2[var6 + var9] ^ var7[var9]);
            }

            var6 += var8;
         }

         return var4;
      } catch (NoSuchAlgorithmException var10) {
         throw new RuntimeException(var10);
      }
   }

   private static byte[] IllIlII1l1IIII11lllll1III1(String var0) {
      byte[] var1 = vc.computeIfAbsent(var0, var0x -> {
         byte[] var1x = new byte[16];
         uY.nextBytes(var1x);
         return var1x;
      });
      return (byte[])var1.clone();
   }

   private static void IllI1l1l1(String var0, byte[] var1) {
      if (var1.length == 16) {
         vc.putIfAbsent(var0, (byte[])var1.clone());
      }
   }

   public static byte[] Ill111IlI11l(byte[] var0, String var1) throws Exception {
      ByteBuffer var2 = ByteBuffer.wrap(var0);
      byte[] var3 = new byte[12];
      var2.get(var3);
      byte[] var4 = new byte[12];
      var2.get(var4);
      byte[] var5 = new byte[var2.remaining()];
      var2.get(var5);
      byte[] var6 = II1Il11l111II11IIl(var1.toCharArray(), var3, 5000, 32);
      SecretKeySpec var7 = new SecretKeySpec(var6, "AES");
      Cipher var8 = Cipher.getInstance("AES/GCM/NoPadding");
      var8.init(2, var7, new GCMParameterSpec(128, var4));
      byte[] var9 = var8.doFinal(var5);
      Arrays.fill(var6, (byte)0);
      return var9;
   }

   public static byte[] MojangApi(byte[] var0, String var1) throws Exception {
      String var2 = new String(var0, StandardCharsets.UTF_8);
      byte[] var3 = Base64.getDecoder().decode(var2);
      ByteBuffer var4 = ByteBuffer.wrap(var3).order(ByteOrder.BIG_ENDIAN);
      byte var5 = var4.get();
      if (var5 != 1) {
         throw new IllegalArgumentException("Unsupported version: " + var5);
      }

      int var6 = Byte.toUnsignedInt(var4.get());
      byte[] var7 = new byte[var6];
      var4.get(var7);
      int var8 = Byte.toUnsignedInt(var4.get());
      byte[] var9 = new byte[var8];
      var4.get(var9);
      int var10 = var4.getInt();
      byte[] var11 = new byte[var4.remaining()];
      var4.get(var11);
      byte[] var12 = II1Il11l111II11IIl(var1, var7, var10);
      byte[] var13 = Arrays.copyOf(var12, 32);
      byte[] var14 = Arrays.copyOfRange(var12, 32, var12.length);
      SecretKeySpec var15 = new SecretKeySpec(var13, "AES");
      byte[] var16 = II1Il11l111II11IIl(var14, var9, var11);
      Cipher var17 = Cipher.getInstance("AES/GCM/NoPadding");
      var17.init(2, var15, new GCMParameterSpec(128, var9));
      byte[] var18 = var17.doFinal(var16);
      IllI1l1l1(var1, var7);
      Arrays.fill(var12, (byte)0);
      Arrays.fill(var13, (byte)0);
      Arrays.fill(var14, (byte)0);
      return var18;
   }

   private static String IIlll1(String var0, String var1) {
      return null;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static int ll1ll1l11l1lllIIIIl1(String var0) {
      int var1 = Math.max(1, var0.length());
      int var2 = 0;
      int var3 = 0;

      for (int var4 = 0; var4 < var0.length(); var4++) {
         char var5 = var0.charAt(var4);
         var2 += var5 * (var4 + 1);
         var3 ^= var5 << var4 % 8;
      }

      long var7 = var2 * 31L ^ var3 & 255L ^ var0.hashCode();
      int var6 = 20000 + (int)(Math.abs(var7) % 100000L);
      return Math.max(10000, Math.min(200000, var6));
   }
}
