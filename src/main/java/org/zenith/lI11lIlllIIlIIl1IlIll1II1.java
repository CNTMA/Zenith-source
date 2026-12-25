package org.zenith;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.PlayerListEntry;

final class lI11lIlllIIlIIl1IlIll1II1 {
   private static final int __avt = 23070;

   private lI11lIlllIIlIIl1IlIll1II1() {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   static String t(String var0) {
      if (__avt == 23070) {
         return II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate(var0);
      } else {
         throw new IllegalStateException();
      }
   }

   static String llI111IIII111lIIIll1lI1l() {
      if (__avt == 23070) {
         MinecraftClient var0 = MinecraftClient.getInstance();
         if (var0.player != null && var0.getNetworkHandler() != null) {
            PlayerListEntry var1 = var0.getNetworkHandler().getPlayerListEntry(var0.player.getUuid());
            return var1 == null ? "-" : String.valueOf(Math.max(0, var1.getLatency()));
         } else {
            return "-";
         }
      } else {
         throw new IllegalStateException();
      }
   }
}
