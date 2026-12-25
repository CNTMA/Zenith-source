package org.zenith;

import net.minecraft.client.texture.AbstractTexture;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL11;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class RenderManager {
   private static final Logger MI = LoggerFactory.getLogger("Zenith/Render");
   private static final int MJ = 34046;
   private static final int MK = 34047;
   public static int ML = 4;
   public static boolean MM = true;
   private static Boolean MN;
   private static float MO;
   private static boolean MP;
   private static final int __avt = __aetherealVaultGate();

   private static boolean lI1Il1ll1l1l11III() {
      if (__avt == 23070) {
         if (MN == null) {
            MN = GL.getCapabilities().GL_EXT_texture_filter_anisotropic;
            MO = MN ? GL11.glGetFloat(34047) : 1.0F;
            MI.info(
               MN
                  ? "Сглаживание дальних текстур: линейное уменьшение, анизотропия до " + (int)MO + "x"
                  : "Сглаживание дальних текстур: линейное уменьшение, анизотропии у драйвера нет"
            );
         }

         return MN;
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private RenderManager() {
   }

   public static void II1Il11l111II11IIl(AbstractTexture var0) {
      if (__avt == 23070) {
         if (MM && var0 != null) {
            if (!MP) {
               MP = true;
               MI.info("Сглаживание дальних текстур: в 1.21.11 задаётся сэмплером, перенос ещё не сделан");
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }
}
