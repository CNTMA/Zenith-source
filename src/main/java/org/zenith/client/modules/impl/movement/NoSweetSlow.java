package org.zenith.client.modules.impl.movement;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.Vec3d;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.NumberSetting;
import org.zenith.Ill1I111I1l1;
import org.zenith.Module;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "NoSweetSlow", category = ModuleCategory.MOVEMENT, description = "module.nosweetslow.description")
@Allow2Generation(level = GenerationLevel.FAST)
public final class NoSweetSlow extends Module {
   public static final NoSweetSlow IlIIIllIllIII11l = new NoSweetSlow();
   private final NumberSetting speed = new NumberSetting(
      "module.noSweetSlow.speed", 1.5F, 0.8F, 1.8F, 0.05F, "module.noSweetSlow.speed.desc", "x"
   );
   private static final int __avt = __aetherealVaultGate();

   private NoSweetSlow() {
   }

   @EventTarget
   public void l1I1IlllIlI(Ill1I111I1l1 var1) {
      if (__avt == 23070) {
         if (var1.IllIlIII1I1IIIIll1ll() == Blocks.SWEET_BERRY_BUSH) {
            var1.setCancelled(true);
            GC.player
               .slowMovement(
                  GC.world.getBlockState(var1.l1II1lIIl1ll1l()),
                  new Vec3d(this.speed.IlIIl1IIl1IlI1IIl1Il1(), 0.75, this.speed.IlIIl1IIl1IlI1IIl1Il1())
               );
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
