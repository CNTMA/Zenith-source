package org.zenith.client.modules.impl.misc;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.util.math.BlockPos;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.NumberSetting;
import org.zenith.Module;
import org.zenith.BooleanSetting;
import org.zenith.PlayerTickEvent;
import org.zenith.PacketEvent;
import org.zenith.ModeSetting;

@ModuleInfo(name = "FastBreak", category = ModuleCategory.MISC, description = "module.fastbreak.description")
public final class FastBreak extends Module {
   public static final FastBreak l11l1111111I11l11l1IIIlllI1 = new FastBreak();
   private final ModeSetting mode = new ModeSetting("module.fastBreak.mode", "module.fastBreak.mode.desc");
   private final ModeSetting.II1Il11l111II11IIl l111l1Il1IIIll1 = new ModeSetting.II1Il11l111II11IIl(
         this.mode, "module.fastBreak.modeNormal"
      )
      .IIllI1lIlI11II1IllI();
   private final ModeSetting.II1Il11l111II11IIl l1IlIIIIIlIl111llI1ll1Il = new ModeSetting.II1Il11l111II11IIl(
      this.mode, "module.fastBreak.modeAir"
   );
   private final NumberSetting breakDamage = new NumberSetting(
      "module.fastBreak.breakDamage", 0.7F, 0.1F, 1.0F, 0.05F, "module.fastBreak.breakDamage.desc", "%", this.l1IlIIIIIlIl111llI1ll1Il::isSelected, null
   );
   private final NumberSetting airMultiplier = new NumberSetting(
      "module.fastBreak.airMultiplier", 5.0F, 1.0F, 10.0F, 0.1F, "module.fastBreak.airMultiplier.desc", "x", this.l1IlIIIIIlIl111llI1ll1Il::isSelected, null
   );
   private final BooleanSetting bypass = new BooleanSetting("module.fastBreak.bypass", "module.fastBreak.bypass.desc", true);
   private static final int __avt = __aetherealVaultGate();

   private FastBreak() {
   }

   public float IIlIlIl11II1I(float var1) {
      if (__avt == 23070) {
         return this.isEnabled() && this.l1IlIIIIIlIl111llI1ll1Il.isSelected() ? var1 / this.airMultiplier.IlIIl1IIl1IlI1IIl1Il1() : var1;
      } else {
         throw new IllegalStateException();
      }
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (this.bypass.isEnabled()) {
         if (var1.lII11l1II11lllI111I1l1I1l1() instanceof PlayerActionC2SPacket var3 && var3.getAction() == Action.STOP_DESTROY_BLOCK) {
            BlockPos var4 = var3.getPos();
            if (var4 != null) {
               GC.getNetworkHandler().sendPacket(new PlayerActionC2SPacket(Action.ABORT_DESTROY_BLOCK, var4.up(), var3.getDirection()));
            }
         }
      }
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (__avt == 23070) {
         if (this.l111l1Il1IIIll1.isSelected()) {
            GC.interactionManager.blockBreakingCooldown = 0;
            if (GC.interactionManager.currentBreakingProgress > 0.0F) {
               GC.interactionManager.currentBreakingProgress = 1.0F;
            }
         } else if (GC.player != null && !GC.player.isOnGround()) {
            GC.interactionManager.blockBreakingCooldown = 0;
            if (GC.interactionManager.currentBreakingProgress >= this.breakDamage.IlIIl1IIl1IlI1IIl1Il1()) {
               GC.interactionManager.currentBreakingProgress = 1.0F;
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
