package org.zenith.client.modules.impl.misc;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.network.packet.c2s.play.CommandExecutionC2SPacket;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.Module;
import org.zenith.PacketEvent;

@ModuleInfo(name = "PvpSafe", description = "module.pvpsafe.description", category = ModuleCategory.MISC)
public final class PvpSafe extends Module {
   public static final PvpSafe I11llIII1I111111IIIIlIl1 = new PvpSafe();
   private static final int __avt = __aetherealVaultGate();

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (__avt == 23070) {
         if (var1.l1IlIl1lllllllI1l1()
            && II1Il11l111II11IIl.l1I1IlllIlI().lI1IlIl1I11II111l11l().lII1III1lIlIIll1l11ll1I()
            && var1.lII11l1II11lllI111I1l1I1l1() instanceof CommandExecutionC2SPacket var2) {
            CommandExecutionC2SPacket var10000 = var2;

            try {
               var7 = var10000.command();
            } catch (Throwable var6) {
               throw new MatchException(var6.toString(), var6);
            }

            String var5 = var7;
            String var3 = var5;
            if (var3.contains("hub")) {
               var1.setCancelled(true);
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }
}
