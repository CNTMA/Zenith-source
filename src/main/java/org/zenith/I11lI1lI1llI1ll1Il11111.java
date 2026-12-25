package org.zenith;

import java.util.List;
import org.lwjgl.openal.ALC10;
import org.lwjgl.openal.ALUtil;

public final class I11lI1lI1llI1ll1Il11111 {
   private static final String l1IlI1l1ll1lI1l1I1IlIl = "OpenAL Soft on ";
   private static final int __avt = 23070;

   public static String display(String var0) {
      return var0.startsWith("OpenAL Soft on ") ? var0.substring("OpenAL Soft on ".length()) : var0;
   }

   public static List<String> Il1Il1lI1l1llI11l1() {
      if (__avt == 23070) {
         try {
            List var0;
            if (ALC10.alcIsExtensionPresent(0L, "ALC_ENUMERATE_ALL_EXT")) {
               var0 = ALUtil.getStringList(0L, 4115);
            } else if (ALC10.alcIsExtensionPresent(0L, "ALC_ENUMERATION_EXT")) {
               var0 = ALUtil.getStringList(0L, 4101);
            } else {
               var0 = null;
            }

            return var0 == null ? List.of() : List.copyOf(var0);
         } catch (RuntimeException var1) {
            return List.of();
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public static String l11ll11IllllI1lIlll() {
      try {
         String var0 = ALC10.alcIsExtensionPresent(0L, "ALC_ENUMERATE_ALL_EXT") ? ALC10.alcGetString(0L, 4114) : ALC10.alcGetString(0L, 4100);
         return var0 == null ? "" : var0;
      } catch (RuntimeException var1) {
         return "";
      }
   }

   public static String l1lIIlI1IIlI1l() {
      try {
         String var0 = ALC10.alcGetString(0L, 785);
         return var0 == null ? "" : var0;
      } catch (RuntimeException var1) {
         return "";
      }
   }

   public static List<String> ll1ll1I1l1I1II1l1111l() {
      if (__avt == 23070) {
         try {
            if (!ALC10.alcIsExtensionPresent(0L, "ALC_EXT_CAPTURE")) {
               return List.of();
            }

            List var0 = ALUtil.getStringList(0L, 784);
            return var0 == null ? List.of() : List.copyOf(var0);
         } catch (RuntimeException var1) {
            return List.of();
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private I11lI1lI1llI1ll1Il11111() {
   }
}
