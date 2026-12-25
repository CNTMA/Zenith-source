package org.zenith.utility.mixin.render;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.color.world.BiomeColors;
import net.minecraft.world.biome.Biome;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.zenith.III1l1lIl1lI1Il11l1;
import org.zenith.IIIlI1lI11l1111IlIl11;
import org.zenith.client.modules.impl.render.WorldSeasons;

@Mixin(BiomeColors.class)
public class MixinBiomeColors {
   @ModifyReturnValue(method = "method_23791(Lnet/minecraft/world/biome/Biome;DD)I", at = @At("RETURN"))
   private static int zenith$seasonFoliage(int var0, Biome var1, double var2, double var4) {
      III1l1lIl1lI1Il11l1 var6 = WorldSeasons.mf.ll1II1I1lIlIIl11lIIIlIllIllll_R1();
      return var6 == null ? var0 : IIIlI1lI11l1111IlIl11.II1Il11l111II11IIl(var6, var0, var2, var4, var1.getTemperature());
   }

   @ModifyReturnValue(method = "method_68162(Lnet/minecraft/world/biome/Biome;DD)I", at = @At("RETURN"))
   private static int zenith$seasonDryFoliage(int var0, Biome var1, double var2, double var4) {
      III1l1lIl1lI1Il11l1 var6 = WorldSeasons.mf.ll1II1I1lIlIIl11lIIIlIllIllll_R1();
      return var6 == null ? var0 : IIIlI1lI11l1111IlIl11.II1Il11l111II11IIl(var6, var0);
   }
}
