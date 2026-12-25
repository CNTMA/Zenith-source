package org.zenith;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.network.packet.Packet;

@Deprecated
public class IlII11Il1lIllI1II implements Globals {
   private static final List<Packet<?>> wi = new ArrayList<>();
   private static final int __avt = __aetherealVaultGate();

   public static void sendPacket(Packet<?> var0) {
      if (__avt == 23070) {
         GC.getNetworkHandler().sendPacket(var0);
      } else {
         throw new IllegalStateException();
      }
   }

   public static List<Packet<?>> I11I1lI1I1() {
      return wi;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static void l1IIIIl1lII1IlIIIll1(Packet<?> var0) {
      if (__avt == 23070) {
         wi.add(var0);

         try {
            GC.getNetworkHandler().sendPacket(var0);
         } finally {
            wi.remove(var0);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public static void I1l1I1Il() {
      wi.clear();
   }
}
