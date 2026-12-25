package org.zenith.client.modules.impl.movement;

import com.darkmagician6.eventapi.EventTarget;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.block.Blocks;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.IlIll11I1lll1II1llI1I1II;
import org.zenith.Ill1I111I1l1;
import org.zenith.IllIlII1l1IIII11lllll1III1;
import org.zenith.Module;
import org.zenith.ll1ll1l11l1lllIIIIl1;
import org.zenith.ModeSetting;

@ModuleInfo(name = "NoWeb", category = ModuleCategory.MOVEMENT, description = "module.noweb.description")
public final class NoWeb extends Module {
   public static final NoWeb llIIIl1l1IlI1II11IlI11IlIIIII = new NoWeb();
   private final ModeSetting mode = new ModeSetting("module.noweb.mode", "module.noweb.mode.desc");
   private final ModeSetting.II1Il11l111II11IIl IIl1ll1Ill1lIlllI1 = new ModeSetting.II1Il11l111II11IIl(
      this.mode, "module.noweb.mode.default"
   );
   private final ModeSetting.II1Il11l111II11IIl llI1lI1lIII1llII = new ModeSetting.II1Il11l111II11IIl(
      this.mode, "module.noweb.mode.rw116"
   );
   private final ModeSetting.II1Il11l111II11IIl IIl11ll1l1ll = new ModeSetting.II1Il11l111II11IIl(
      this.mode, "module.noweb.mode.rw121"
   );
   private static final int __avt = __aetherealVaultGate();

   @EventTarget
   public void l1I1IlllIlI(Ill1I111I1l1 var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (var1.IllIlIII1I1IIIIll1ll() == Blocks.COBWEB) {
         if (this.IIl11ll1l1ll.isSelected()) {
            GC.interactionManager.sendSequencedPacket(GC.world, var1x -> {
               if (__avt == 23070) {
                  return new PlayerActionC2SPacket(Action.STOP_DESTROY_BLOCK, var1.l1II1lIIl1ll1l(), Direction.UP, var1x);
               } else {
                  throw new IllegalStateException();
               }
            });
            var1.setCancelled(true);
         } else if (this.llI1lI1lIII1llII.isSelected()) {
            double var5 = 0.0;
            if (IllIlII1l1IIII11lllll1III1.II1Il11l111II11IIl(KeyBindingHelper.getBoundKeyOf(GC.options.jumpKey))) {
               var5 = 0.8;
            } else if (IllIlII1l1IIII11lllll1III1.II1Il11l111II11IIl(KeyBindingHelper.getBoundKeyOf(GC.options.sneakKey))) {
               var5 = -0.8;
            }

            if (ll1ll1l11l1lllIIIIl1.l1I111llIlI11l()) {
               double[] var4 = ll1ll1l11l1lllIIIIl1.lll11lIl1IlllI11lIlI1IlIlIIIIl(0.22F);
               GC.player.setVelocity(new Vec3d(var4[0], var5, var4[1]));
            } else {
               GC.player.setVelocity(new Vec3d(0.0, var5, 0.0));
            }
         } else {
            if (IllIlII1l1IIII11lllll1III1.II1Il11l111II11IIl(KeyBindingHelper.getBoundKeyOf(GC.options.jumpKey))) {
               GC.player.setVelocity(new Vec3d(0.0, 1.0, 0.0));
            } else if (IllIlII1l1IIII11lllll1III1.II1Il11l111II11IIl(KeyBindingHelper.getBoundKeyOf(GC.options.sneakKey))) {
               GC.player.setVelocity(new Vec3d(0.0, -3.0, 0.0));
            }

            if (IlIll11I1lll1II1llI1I1II.II1Il11l111II11IIl(GC.player.input) != 0.0F || IlIll11I1lll1II1llI1I1II.l1I1IlllIlI(GC.player.input) != 0.0F) {
               double[] var2 = ll1ll1l11l1lllIIIIl1.lll11lIl1IlllI11lIlI1IlIlIIIIl(0.62F);
               GC.player.setVelocity(new Vec3d(var2[0], GC.player.getVelocity().y, var2[1]));
            }
         }
      }
   }

   private NoWeb() {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
