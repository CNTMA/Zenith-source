package org.zenith.client.modules.impl.combat;

import com.darkmagician6.eventapi.EventTarget;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.player.PlayerEntity;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.IlI11lIIlIl1Il1I1lI;
import org.zenith.Module;
import org.zenith.AttackEntityEvent;

@ModuleInfo(name = "AntiBot", category = ModuleCategory.COMBAT, description = "module.antibot.description")
public final class AntiBot extends Module {
   public static final AntiBot I1lI1111lII = new AntiBot();
   private final List<PlayerEntity> IlI111llII = new ArrayList<>();
   private final IlI11lIIlIl1Il1I1lI Il1I1l1ll1l1II1IlI1IlllI = new IlI11lIIlIl1Il1I1lI();
   private final Set<Integer> II1l1l1lII1 = HashSet.newHashSet(4);
   private static final int __avt = __aetherealVaultGate();

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         super.onEnable();
         if (!this.IlI111llII.isEmpty()) {
            this.IlI111llII.clear();
         }
      } else {
         throw new IllegalStateException();
      }
   }

   @EventTarget
   public void onAttackEntity(AttackEntityEvent var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }
   }

   @Override
   public void onDisable() {
      super.onDisable();
      if (!this.IlI111llII.isEmpty()) {
         this.IlI111llII.clear();
      }
   }

   public boolean l1IIl11lI(PlayerEntity var1) {
      if (!this.isEnabled()) {
         return false;
      }

      if (GC.player == null) {
         return false;
      }

      double var2 = GC.player.distanceTo(var1);
      if (var2 < 8.0) {
         if (GC.getNetworkHandler() == null) {
            return false;
         } else {
            PlayerListEntry var4 = GC.getNetworkHandler().getPlayerListEntry(var1.getUuid());
            if (var4 == null) {
               return true;
            } else {
               return var4.getDisplayName() == null ? true : var4.getDisplayName().getString().equals(var1.getGameProfile().name());
            }
         }
      } else {
         return false;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private AntiBot() {
   }
}
