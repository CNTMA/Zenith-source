package org.zenith.client.modules.impl.movement;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.client.input.KeyboardInput;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.Rotation;
import org.zenith.IIIII1111111I11l1l1I1l1I1lI1l;
import org.zenith.Module;
import org.zenith.PlayerInputEvent;
import org.zenith.ll1ll1l11l1lllIIIIl1;
import org.zenith.lllllIIII1l1111IllI;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "Strafe", description = "module.strafe.description", category = ModuleCategory.MOVEMENT)
@Allow2Generation(level = GenerationLevel.FAST)
public final class Strafe extends Module {
   public static final Strafe l11ll1llll1I = new Strafe();
   private static final int __avt = __aetherealVaultGate();

   private Strafe() {
   }

   @EventTarget
   public void Ill111IlI11l(IIIII1111111I11l1l1I1l1I1lI1l var1) {
      if (__avt == 23070) {
         float var2 = KeyboardInput.getMovementMultiplier(GC.options.forwardKey.isPressed(), GC.options.backKey.isPressed());
         float var3 = KeyboardInput.getMovementMultiplier(GC.options.leftKey.isPressed(), GC.options.rightKey.isPressed());
         if (var2 != 0.0F || var3 != 0.0F) {
            float var4 = GC.player.getYaw();
            float var5 = (float)Math.toDegrees(Math.atan2(-var3, var2));
            float var6 = var4 + var5;
            Rotation var7 = GA.I1IIIII1IIlIIllIlI1I1l1l1lIII()
               .II1Il11l111II11IIl(GA.I1IIIII1IIlIIllIlI1I1l1l1lIII().CosmeticsConfig(new Rotation(var6, GC.player.getPitch())));
            GA.II1Il11l111II11IIl(
               new lllllIIII1l1111IllI(var7, () -> GA.I1l1llI1IlI1().II1Il11l111II11IIl(GB.IIIl11IIII11llIIl111l(), var7), GB.IIIl11IIII11llIIl111l()),
               -1,
               this
            );
         }
      } else {
         throw new IllegalStateException();
      }
   }

   @EventTarget
   public void onPlayerInput(PlayerInputEvent var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (ll1ll1l11l1lllIIIIl1.l1I111llIlI11l() && GA.l111llI1I1lI1IlIlII1IIl1lI() == this) {
         var1.Animation(false);
         var1.I1lIIII1III1lIlIl1l(false);
         var1.MojangApi(false);
         var1.IllI1l1l1(
            GC.options.forwardKey.isPressed() || GC.options.backKey.isPressed() || GC.options.rightKey.isPressed() || GC.options.leftKey.isPressed()
         );
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
