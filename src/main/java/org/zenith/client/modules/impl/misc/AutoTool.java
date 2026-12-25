package org.zenith.client.modules.impl.misc;

import com.darkmagician6.eventapi.EventTarget;
import java.util.Comparator;
import java.util.Objects;
import net.minecraft.block.BlockState;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import org.zenith.I111Ill1lIllIIIl;
import org.zenith.I111llllI1I1lllI;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.IllIlII1l1IIII11lllll1III1;
import org.zenith.Module;
import org.zenith.l1II1IlIlIlIlI11I1;
import org.zenith.l1lII1IllIII;
import org.zenith.PlayerTickEvent;
import org.zenith.ll11II1I1l1;

@ModuleInfo(name = "AutoTool", category = ModuleCategory.MISC, description = "module.autotool.description")
public final class AutoTool extends Module {
   public static final AutoTool l1II1IlIlI1Il11lllllIIII = new AutoTool();
   private final I111llllI1I1lllI lIIIl1IIllllIlll1I = new I111llllI1I1lllI();
   private Slot l11I11l1l11lll1llIlIIIIl = null;
   private boolean I1llIIIIIII1;
   private static final int __avt = __aetherealVaultGate();

   public void II111llIl1Il1IIIlIIl11() {
      this.I1llIIIIIII1 = false;
   }

   private Slot I111IIll11l(BlockPos var1) {
      BlockState var2 = GC.world.getBlockState(var1);
      return IllIlII1l1IIII11lllll1III1.PotionItemFilter(var2)
         ? l1lII1IllIII.I1111ll111l1()
         : GC.player
            .playerScreenHandler
            .slots
            .stream()
            .sorted(Comparator.comparing(var0 -> var0.equals(l1lII1IllIII.I1111ll111l1())))
            .filter(var1x -> var1x.getStack().getMiningSpeedMultiplier(var2) != 1.0F)
            .max(Comparator.comparingDouble(var1x -> var1x.getStack().getMiningSpeedMultiplier(var2)))
            .orElse(null);
   }

   private void lllIl1I1l1I() {
      if (this.l11I11l1l11lll1llIlIIIIl != null && GC.player != null) {
         Slot var1 = this.l11I11l1l11lll1llIlIIIIl;
         I111Ill1lIllIIIl.II1Il11l111II11IIl(AutoTool.class, () -> {
            if (!(GC.player.currentScreenHandler instanceof PlayerScreenHandler)) {
               l1lII1IllIII.closeScreen();
            }

            l1lII1IllIII.II1Il11l111II11IIl(var1, Hand.MAIN_HAND, true);
         });
      }

      this.l11I11l1l11lll1llIlIIIIl = null;
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (I111Ill1lIllIIIl.IllI1l1l1(AutoTool.class)
         && this.l11I11l1l11lll1llIlIIIIl != null
         && this.lIIIl1IIllllIlll1I.l1lll1lllI1I11(400.0)
         && !GC.options.attackKey.isPressed()) {
         Slot var2 = this.l11I11l1l11lll1llIlIIIIl;
         I111Ill1lIllIIIl.II1Il11l111II11IIl(AutoTool.class, () -> {
            if (!(GC.player.currentScreenHandler instanceof PlayerScreenHandler)) {
               l1lII1IllIII.closeScreen();
            }

            l1lII1IllIII.II1Il11l111II11IIl(var2, Hand.MAIN_HAND, true);
         });
         this.l11I11l1l11lll1llIlIIIIl = null;
      }
   }

   @Override
   public void onDisable() {
      this.lllIl1I1l1I();
      super.onDisable();
   }

   @EventTarget
   public void II1Il11l111II11IIl(ll11II1I1l1 var1) {
      if (!this.I1llIIIIIII1) {
         this.lIIIl1IIllllIlll1I.reset();
         if (!Objects.requireNonNull(GC.player).isCreative()) {
            Slot var2 = this.I111IIll11l(var1.IlI1Il111Il1I1I1I1lII());
            if (var2 != null && var2 != l1lII1IllIII.I1111ll111l1()) {
               if (this.l11I11l1l11lll1llIlIIIIl == null) {
                  this.l11I11l1l11lll1llIlIIIIl = var2;
               }

               if (I111Ill1lIllIIIl.IllI1l1l1(AutoTool.class)) {
                  I111Ill1lIllIIIl.II1Il11l111II11IIl(AutoTool.class, () -> {
                     if (!(GC.player.currentScreenHandler instanceof PlayerScreenHandler)) {
                        l1lII1IllIII.closeScreen();
                     }

                     l1lII1IllIII.II1Il11l111II11IIl(var2, Hand.MAIN_HAND, true);
                  });
               }
            }
         }
      }
   }

   private AutoTool() {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @EventTarget
   public void II1Il11l111II11IIl(l1II1IlIlIlIlI11I1 var1) {
      if (__avt == 23070) {
         if (this.l11I11l1l11lll1llIlIIIIl != null) {
            var1.setCancelled(true);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public void lIlI1IIIIlIIIlIIlIl() {
      if (__avt == 23070) {
         this.I1llIIIIIII1 = true;
         this.lllIl1I1l1I();
      } else {
         throw new IllegalStateException();
      }
   }
}
