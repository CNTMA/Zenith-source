package org.zenith.utility.mixin.optimization;

import net.minecraft.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.zenith.Ill1IIlll1IIl1III1l1I11I1;

@Mixin(BlockEntity.class)
public class MixinOptBlockEntity implements Ill1IIlll1IIl1III1l1I11I1.l1I1IlllIlI {
   @Unique
   private Ill1IIlll1IIl1III1l1I11I1.II1Il11l111II11IIl zenith$optData;

   @Override
   public Ill1IIlll1IIl1III1l1I11I1.II1Il11l111II11IIl zenith$optData() {
      Ill1IIlll1IIl1III1l1I11I1.II1Il11l111II11IIl var1 = this.zenith$optData;
      if (var1 == null) {
         var1 = new Ill1IIlll1IIl1III1l1I11I1.II1Il11l111II11IIl();
         this.zenith$optData = var1;
      }

      return var1;
   }
}
