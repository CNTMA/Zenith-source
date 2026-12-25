package org.zenith.client.modules.impl.misc;

import com.darkmagician6.eventapi.EventTarget;
import java.util.List;
import net.minecraft.entity.player.PlayerEntity;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.ListSetting;
import org.zenith.NumberSetting;
import org.zenith.Module;
import org.zenith.StringSetting;
import org.zenith.PlayerTickEvent;

@ModuleInfo(name = "AutoLeave", category = ModuleCategory.MISC, description = "module.autoleave.description")
public final class AutoLeave extends Module {
   public static final AutoLeave llIll11I1111ll11lIl1lll11I = new AutoLeave();
   private final ListSetting IllI1III1IllllII11l11lI1llI1lI = ListSetting.II1Il11l111II11IIl(
      "leave.factor", "module.autoLeave.leaveFactor.desc", List.of("leave.health", "leave.players", "leave.distance")
   );
   private final NumberSetting health = new NumberSetting(
      "leave.health",
      15.0F,
      1.0F,
      20.0F,
      1.0F,
      "module.autoLeave.minHealth.desc",
      "hp",
      () -> this.IllI1III1IllllII11l11lI1llI1lI.EmoteManager(0),
      null
   );
   private final NumberSetting leaveRadius = new NumberSetting(
      "module.autoLeave.leaveRadius",
      300.0F,
      3.0F,
      300.0F,
      10.0F,
      "module.autoLeave.leaveRadius.desc",
      "b",
      () -> this.IllI1III1IllllII11l11lI1llI1lI.EmoteManager(2),
      null
   );
   private final NumberSetting time = new NumberSetting(
      "leave.time", 0.0F, 0.0F, 200.0F, 10.0F, "module.autoLeave.leaveTime.desc", "t"
   );
   private final StringSetting command = new StringSetting(
      "leave.command", "module.autoLeave.command.desc", "/hub", "leave.command.description"
   );
   private int I1I1ll1Il1lI1Il1llI1Il1IlIIlI1 = 0;
   private static final int __avt = __aetherealVaultGate();

   private AutoLeave() {
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         this.I1I1ll1Il1lI1Il1llI1Il1IlIIlI1 = -1;
         super.onEnable();
      } else {
         throw new IllegalStateException();
      }
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (__avt == 23070) {
         if (this.Il1Il11IIIIlI11l1I()) {
            this.I1I1ll1Il1lI1Il1llI1Il1IlIIlI1++;
         } else {
            this.I1I1ll1Il1lI1Il1llI1Il1IlIIlI1 = -1;
         }

         if (this.I1I1ll1Il1lI1Il1llI1Il1IlIIlI1 >= this.time.IlIIl1IIl1IlI1IIl1Il1()) {
            if (this.command.getValue().startsWith("/")) {
               GC.player.networkHandler.sendChatCommand(this.command.getValue().substring(1));
            } else {
               GC.player.networkHandler.sendChatMessage(this.command.getValue());
            }

            this.toggle();
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private boolean Il1Il11IIIIlI11l1I() {
      if (GC.player.getHealth() < this.health.IlIIl1IIl1IlI1IIl1Il1()
         && this.IllI1III1IllllII11l11lI1llI1lI.EmoteManager(0)) {
         return true;
      }

      boolean var1 = this.IllI1III1IllllII11l11lI1llI1lI.EmoteManager(1);
      boolean var2 = this.IllI1III1IllllII11l11lI1llI1lI.EmoteManager(2);
      if (!var1 && !var2) {
         return false;
      }

      for (PlayerEntity var4 : GC.world.getPlayers()) {
         if (!II1Il11l111II11IIl.l1I1IlllIlI().l1IIIIl1lII1IlIIIll1().l1I1IlllIlI(var4)
            && var4 != GC.player
            && (!var2 || !(var4.squaredDistanceTo(GC.player) > this.leaveRadius.IlIIl1IIl1IlI1IIl1Il1() * this.leaveRadius.IlIIl1IIl1IlI1IIl1Il1()))
            )
          {
            return true;
         }
      }

      return false;
   }
}
