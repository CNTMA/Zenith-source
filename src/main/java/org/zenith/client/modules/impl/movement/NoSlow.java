package org.zenith.client.modules.impl.movement;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.util.Hand;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.IlIll11I1lll1II1llI1I1II;
import org.zenith.IllIlII1l1IIII11lllll1III1;
import org.zenith.Module;
import org.zenith.IlllIl1IIII;
import org.zenith.BooleanSetting;
import org.zenith.PlayerTickEvent;
import org.zenith.ModeSetting;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "NoSlow", category = ModuleCategory.MOVEMENT, description = "module.noslow.description")
@Allow2Generation(level = GenerationLevel.FAST)
public final class NoSlow extends Module {
   private static final int[] I1IlIIIl1IlllIIII1llIll1ll1I11 = new int[]{2, 3, 3};
   public static final NoSlow l1lllll111I1 = new NoSlow();
   private int II1IIIIIlI11IllIl1I1II1l11l;
   private int IlIlI1lI1l1II1lII1lI1l1;
   private final ModeSetting mode = new ModeSetting("module.noSlow.mode", "module.noSlow.mode.desc");
   private final ModeSetting.II1Il11l111II11IIl Ill11l1ll111Illl1ll1I11l1I = new ModeSetting.II1Il11l111II11IIl(
      this.mode, "module.noSlow.mode.grimNew"
   );
   private final ModeSetting.II1Il11l111II11IIl I1Ill1lIlIIl = new ModeSetting.II1Il11l111II11IIl(
      this.mode, "module.noSlow.mode.realyWorld"
   );
   private final ModeSetting.II1Il11l111II11IIl IIl1I1lI11IlllI = new ModeSetting.II1Il11l111II11IIl(
         this.mode, "module.noSlow.mode.grimOld"
      )
      .IIllI1lIlI11II1IllI();
   private final BooleanSetting sprint = new BooleanSetting(
      "module.noSlow.sprint", "module.noSlow.sprint.desc", true, this.IIl1I1lI11IlllI::isSelected
   );
   private static final int __avt = __aetherealVaultGate();

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         this.IlIIl11l11111Ill11l();
         super.onEnable();
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         this.IlIIl11l11111Ill11l();
         super.onDisable();
      } else {
         throw new IllegalStateException();
      }
   }

   @EventTarget
   public void II1Il11l111II11IIl(IlllIl1IIII var1) {
      if (this.Ill11l1ll111Illl1ll1I11l1I.isSelected() && GC.player.getItemUseTime() % 2 == 0) {
         var1.setCancelled(true);
      }

      if (this.I1Ill1lIlIIl.isSelected() && !GC.player.isGliding()) {
         int var2 = I1IlIIIl1IlllIIII1llIll1ll1I11[this.IlIlI1lI1l1II1lII1lI1l1 % I1IlIIIl1IlllIIII1llIll1ll1I11.length];
         if (this.II1IIIIIlI11IllIl1I1II1l11l >= var2) {
            var1.setCancelled(true);
            this.II1IIIIIlI11IllIl1I1II1l11l = 0;
            this.IlIlI1lI1l1II1lII1lI1l1++;
         }
      }

      if (this.IIl1I1lI11IlllI.isSelected()) {
         Hand var3 = GC.player.getActiveHand();
         if (this.sprint.isEnabled()) {
            GC.player
               .setSprinting(
                  GC.player.canSprint(true)
                     && (
                        GC.player.isSubmergedInWater()
                           ? GC.player.input.hasForwardMovement()
                           : IlIll11I1lll1II1llI1I1II.II1Il11l111II11IIl(GC.player.input) >= 0.8F
                     )
                     && !GC.player.isGliding()
                     && (!GC.player.shouldSlowDown() || GC.player.isSubmergedInWater())
               );
         }

         IllIlII1l1IIII11lllll1III1.useItem(var3.equals(Hand.MAIN_HAND) ? Hand.OFF_HAND : Hand.MAIN_HAND);
         var1.setCancelled(true);
      }
   }

   private void IlIIl11l11111Ill11l() {
      this.II1IIIIIlI11IllIl1I1II1l11l = 0;
      this.IlIlI1lI1l1II1lII1lI1l1 = 0;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private NoSlow() {
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (this.I1Ill1lIlIIl.isSelected() && GC.player != null && GC.world != null && !GC.player.isGliding() && GC.player.isUsingItem()) {
         this.II1IIIIIlI11IllIl1I1II1l11l++;
      } else {
         this.IlIIl11l11111Ill11l();
      }
   }
}
