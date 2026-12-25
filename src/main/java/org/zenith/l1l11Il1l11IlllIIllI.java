package org.zenith;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.Heightmap.Type;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.Biome.Precipitation;
import org.zenith.client.modules.impl.render.WorldWeather;

public interface l1l11Il1l11IlllIIllI {
   float zenith$realRainGradient(float var1);

   static boolean l1l1I1I1II1Il1l1lI(World var0, BlockPos var1) {
      return false;
   }

   static boolean l1lll11l1l(World var0, BlockPos var1) {
      if (!var0.canHaveWeather() || ((l1l11Il1l11IlllIIllI)var0).zenith$realRainGradient(1.0F) <= 0.2F) {
         return false;
      } else if (!var0.isSkyVisible(var1)) {
         return false;
      } else {
         return var0.getTopPosition(Type.MOTION_BLOCKING, var1).getY() > var1.getY()
            ? false
            : ((Biome)var0.getBiome(var1).value()).getPrecipitation(var1, var0.getSeaLevel()) == Precipitation.RAIN;
      }
   }

   static boolean l1l1I1I1II1Il1l1lI(Entity var0) {
      World var1 = var0.getEntityWorld();
      BlockPos var2 = var0.getBlockPos();
      return l1lll11l1l(var1, var2) || l1lll11l1l(var1, BlockPos.ofFloored(var2.getX(), var0.getBoundingBox().maxY, var2.getZ()));
   }

   static boolean I1IIlIllII() {
      return WorldWeather.mY.lI11Il11I111IlIl1ll1111l1l() >= 0.0F || IIl1111llIIIl1lII1lIlI.llll11l11l11IlIl1III.active();
   }
}
