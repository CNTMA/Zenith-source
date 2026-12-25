package org.zenith.client.modules.impl.misc;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.client.network.ClientCommonNetworkHandler;
import net.minecraft.network.packet.c2s.common.ResourcePackStatusC2SPacket;
import net.minecraft.network.packet.c2s.common.ResourcePackStatusC2SPacket.Status;
import net.minecraft.network.packet.s2c.common.ResourcePackSendS2CPacket;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.Module;
import org.zenith.PacketEvent;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "ResourcePackSpoof", category = ModuleCategory.MISC, description = "module.srpspoof.description")
@Allow2Generation(level = GenerationLevel.FAST)
public final class SRPSpoof extends Module {
   public static final SRPSpoof lI11ll1l1l1I111II11 = new SRPSpoof();
   private static final int __avt = __aetherealVaultGate();

   static void si1Picl1() {
   }

   private SRPSpoof() {
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (__avt == 23070) {
         if (var1.Ill1ll1I11l1lllIIl() && var1.lII11l1II11lllI111I1l1I1l1() instanceof ResourcePackSendS2CPacket var2) {
            Object var6 = var1.l1IllI11l1lI1ll11I() instanceof ClientCommonNetworkHandler var4 ? var4 : GC.getNetworkHandler();
            if (var6 != null) {
               var1.setCancelled(true);
               var6.sendPacket(new ResourcePackStatusC2SPacket(var2.id(), Status.ACCEPTED));
               var6.sendPacket(new ResourcePackStatusC2SPacket(var2.id(), Status.SUCCESSFULLY_LOADED));
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
