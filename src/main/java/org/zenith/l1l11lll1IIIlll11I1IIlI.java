package org.zenith;

import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@Allow2Generation(level = GenerationLevel.MAX, ignoreVirtualization = false)
public final class l1l11lll1IIIlll11I1IIlI {
   private static final byte[] Hi = new byte[]{90, 77, 69, 49};
   private static final int Hj = 12;
   private static final int Hk = 128;
   private static final int __avt = __aetherealVaultGate();

   public static InputStream lIIIIIll1IIlIllIIl11IlllI1ll(String var0) {
      if (__avt == 23070) {
         InputStream var1 = l1l11lll1IIIlll11I1IIlI.class.getClassLoader().getResourceAsStream("models/" + var0);
         return lI1IlIl1I11II111l11l(var1);
      } else {
         throw new IllegalStateException();
      }
   }

   private l1l11lll1IIIlll11I1IIlI() {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static boolean II1Il11l111II11IIl(byte[] var0, byte[] var1, int var2) {
      if (var2 < var1.length) {
         return false;
      }

      for (int var3 = 0; var3 < var1.length; var3++) {
         if (var0[var3] != var1[var3]) {
            return false;
         }
      }

      return true;
   }

   private static int II1Il11l111II11IIl(InputStream var0, byte[] var1) throws IOException {
      int var2 = 0;

      while (var2 < var1.length) {
         int var3 = var0.read(var1, var2, var1.length - var2);
         if (var3 < 0) {
            break;
         }

         var2 += var3;
      }

      return var2;
   }

   public static InputStream lI1IlIl1I11II111l11l(InputStream var0) {
      if (__avt == 23070) {
         if (var0 == null) {
            return null;
         }

         try {
            PushbackInputStream var1 = new PushbackInputStream(var0, Hi.length + 12);
            byte[] var2 = new byte[Hi.length];
            int var3 = II1Il11l111II11IIl(var1, var2);
            if (var3 >= Hi.length && II1Il11l111II11IIl(var2, Hi, var3)) {
               byte[] var4 = new byte[12];
               if (II1Il11l111II11IIl(var1, var4) < 12) {
                  return null;
               }

               byte[] var5 = Il1Il1lIIl11I1lIlIlI1llll.I1ll1lII11();
               if (var5 == null) {
                  return null;
               }

               Cipher var6 = Cipher.getInstance("AES/GCM/NoPadding");
               var6.init(2, new SecretKeySpec(var5, "AES"), new GCMParameterSpec(128, var4));
               return new CipherInputStream(var1, var6);
            } else {
               if (var3 > 0) {
                  var1.unread(var2, 0, var3);
               }

               return var1;
            }
         } catch (Throwable var7) {
            return null;
         }
      } else {
         throw new IllegalStateException();
      }
   }
}
