package org.zenith.client.modules.impl.misc;

import com.darkmagician6.eventapi.EventTarget;
import java.util.Locale;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.Module;
import org.zenith.BooleanSetting;
import org.zenith.PacketEvent;

@ModuleInfo(name = "AutoAccept", category = ModuleCategory.MISC, description = "module.autoaccept.description")
public final class AutoAccept extends Module {
   public static final AutoAccept IlI11l1IlIIIIII = new AutoAccept();
   private final BooleanSetting onlyFriend = new BooleanSetting("module.autoAccept.onlyFriend", "module.autoAccept.onlyFriend.desc", false);
   private static final int __avt = __aetherealVaultGate();

   private void ModuleInfo(String var1) {
      if (__avt == 23070) {
         if (GC.player != null) {
            if (this.onlyFriend.isEnabled()) {
               boolean var2 = false;

               for (String var4 : II1Il11l111II11IIl.l1I1IlllIlI().l1IIIIl1lII1IlIIIll1().getItems()) {
                  if (var1.contains(var4.toLowerCase(Locale.ROOT))) {
                     var2 = true;
                     break;
                  }
               }

               if (!var2) {
                  return;
               }
            }

            GC.player.networkHandler.sendChatCommand("tpaccept");
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private AutoAccept() {
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (GC.player != null && GC.world != null) {
         if (var1.Ill1ll1I11l1lllIIl()) {
            if (var1.lII11l1II11lllI111I1l1I1l1() instanceof GameMessageS2CPacket var2) {
               String var4 = var2.content().getString().toLowerCase(Locale.ROOT);
               if (var4.contains("телепортироваться") || var4.contains("has requested teleport") || var4.contains("просит к вам телепортироваться")) {
                  GC.execute(() -> this.ModuleInfo(var4));
               }
            }
         }
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
