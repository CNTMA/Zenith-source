package org.zenith;

import lombok.Generated;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public final class I1I111ll implements Globals {
   private static final int __avt = 23070;

   public static Rotation lI1lIIlIIll1(Vec3d var0) {
      return IIIl1llll1lIIlI1lIlII1l1lI1III(var0.subtract(GC.player.getEyePos()));
   }

   @Generated
   private I1I111ll() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   public static Rotation IIIl1llll1lIIlI1lIlII1l1lI1III(Vec3d var0) {
      if (__avt == 23070) {
         return new Rotation(
            (float)MathHelper.wrapDegrees(Math.toDegrees(Math.atan2(var0.z, var0.x)) - 90.0),
            (float)MathHelper.wrapDegrees(Math.toDegrees(-Math.atan2(var0.y, Math.hypot(var0.x, var0.z))))
         );
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static Rotation IIlI1I1IIl1IllllllI1IIIl() {
      if (__avt == 23070) {
         return new Rotation(GC.player.getYaw(), GC.player.getPitch());
      } else {
         throw new IllegalStateException();
      }
   }
}
