package org.zenith;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.network.NetworkSide;
import net.minecraft.network.state.ConfigurationStates;
import net.minecraft.network.state.LoginStates;
import net.minecraft.network.state.PlayStateFactories;
import net.minecraft.network.state.NetworkState.Unbound;

public final class lI1ll11IlIl1II1lIlll1I {
   private static final int __avt = 23070;

   private static void II1Il11l111II11IIl(List<String> var0, Unbound var1) {
      String var2 = var1.phase().getId();
      String var3 = var1.side() == NetworkSide.SERVERBOUND ? "c2s" : "s2c";
      var1.forEachPacketType((var3x, var4) -> var0.add(var2 + "." + var3 + "." + var3x.id().getPath() + "=" + var4));
   }

   public static void dump(File var0) throws Exception {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      File var1 = var0.getParentFile();
      if (var1 != null) {
         var1.mkdirs();
      }

      try (BufferedWriter var2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(var0), StandardCharsets.UTF_8))) {
         var2.write("# phase.side.path=id — выгружено Zenith DualClient\n");

         for (String var4 : I1Il11II1llIII()) {
            var2.write(var4 + "\n");
         }
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static List<String> I1Il11II1llIII() {
      if (__avt == 23070) {
         ArrayList var0 = new ArrayList();
         II1Il11l111II11IIl(var0, LoginStates.C2S_FACTORY.buildUnbound());
         II1Il11l111II11IIl(var0, LoginStates.S2C_FACTORY.buildUnbound());
         II1Il11l111II11IIl(var0, ConfigurationStates.C2S_FACTORY.buildUnbound());
         II1Il11l111II11IIl(var0, ConfigurationStates.S2C_FACTORY.buildUnbound());
         II1Il11l111II11IIl(var0, PlayStateFactories.C2S.buildUnbound());
         II1Il11l111II11IIl(var0, PlayStateFactories.S2C.buildUnbound());
         return var0;
      } else {
         throw new IllegalStateException();
      }
   }

   private lI1ll11IlIl1II1lIlll1I() {
   }
}
