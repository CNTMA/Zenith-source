package org.zenith;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

public final class IIII1IlIlI1l1l1lIllI1lIlIII {
   private static final int __avt = 23070;

   private static ClassLoader lIlI1lIIllllIlllIlI1lI1l1lIIl() {
      ClassLoader var0 = IIII1IlIlI1l1l1lIllI1lIlIII.class.getClassLoader();
      return var0 != null ? var0 : ClassLoader.getSystemClassLoader();
   }

   private static byte[] IIlIl1Il1IIIl(String var0) {
      try (InputStream var1 = lIlI1lIIllllIlllIlI1lI1l1lIIl().getResourceAsStream(var0)) {
         return var1 == null ? null : var1.readAllBytes();
      } catch (IOException var6) {
         throw new RuntimeException("read " + var0, var6);
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static InputStream l1lII1IllIII(String var0) {
      if (__avt == 23070) {
         return II1Il11l111II11IIl("models/" + var0, l11IlII1111I1IlIll11llll11lI1.l1I1IlllIlI.vm);
      } else {
         throw new IllegalStateException();
      }
   }

   public static InputStream II1Il11l111II11IIl(String var0, l11IlII1111I1IlIll11llll11lI1.l1I1IlllIlI var1) {
      if (__avt == 23070) {
         byte[] var2 = IIlIl1Il1IIIl(var0 + ".vault");
         if (var2 == null) {
            InputStream var9 = lIlI1lIIllllIlllIlI1lI1l1lIIl().getResourceAsStream(var0);
            if (var9 != null) {
               return var9;
            } else {
               throw new IllegalStateException("vault resource not found: " + var0);
            }
         } else {
            byte[] var3 = l11IlII1111I1IlIll11llll11lI1.II1Il11l111II11IIl(var1, var0);

            try {
               byte[] var4 = Il1IlIIllI1l1IIll.l1I1IlllIlI(var2, var3, var0);
               return new ByteArrayInputStream(var4);
            } finally {
               Arrays.fill(var3, (byte)0);
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private IIII1IlIlI1l1l1lIllI1lIlIII() {
   }

   public static byte[] l1I1IlllIlI(String var0, l11IlII1111I1IlIll11llll11lI1.l1I1IlllIlI var1) {
      byte[] var2 = IIlIl1Il1IIIl(var0 + ".vault");
      if (var2 == null) {
         throw new IllegalStateException("vault resource not found: " + var0 + ".vault");
      }

      byte[] var3 = l11IlII1111I1IlIll11llll11lI1.II1Il11l111II11IIl(var1, var0);

      try {
         return Il1IlIIllI1l1IIll.l1I1IlllIlI(var2, var3, var0);
      } finally {
         Arrays.fill(var3, (byte)0);
      }
   }
}
