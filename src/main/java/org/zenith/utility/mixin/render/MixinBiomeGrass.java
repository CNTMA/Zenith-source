package org.zenith.utility.mixin.render;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.world.biome.Biome;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.zenith.III1l1lIl1lI1Il11l1;
import org.zenith.IIIlI1lI11l1111IlIl11;
import org.zenith.client.modules.impl.render.WorldSeasons;

@Mixin(Biome.class)
public class MixinBiomeGrass {
   @ModifyReturnValue(method = "getGrassColorAt(DD)I", at = @At("RETURN"))
   private int zenith$seasonGrass(int var1, double var2, double var4) {
      III1l1lIl1lI1Il11l1 var6 = WorldSeasons.mf.ll1II1I1lIlIIl11lIIIlIllIllll_R1();
      return var6 == null ? var1 : IIIlI1lI11l1111IlIl11.l1I1IlllIlI(var6, var1, var2, var4, ((Biome)this).getTemperature());
   }
}
