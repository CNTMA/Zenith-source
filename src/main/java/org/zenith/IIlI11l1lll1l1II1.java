package org.zenith;

import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.VehicleMoveC2SPacket;

public final class IIlI11l1lll1l1II1 {
   private static final int __avt = 23070;

   public static boolean ItemFilter(Packet<?> var0) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return var0 instanceof PlayerMoveC2SPacket || var0 instanceof VehicleMoveC2SPacket;
      }
   }

   private IIlI11l1lll1l1II1() {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
