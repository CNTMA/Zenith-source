package org.zenith.client.modules.impl.render;

import java.util.List;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.I1llllIIIIllIl;
import org.zenith.III1l1lIl1lI1Il11l1;
import org.zenith.NumberSetting;
import org.zenith.Module;
import org.zenith.l1111IIIII1l;
import org.zenith.BooleanSetting;
import org.zenith.Setting;
import org.zenith.ModeSetting;
import org.zenith.client.screens.esp.ModulePreviewStage;

@ModuleInfo(name = "Sky", category = ModuleCategory.RENDER, llIIl1lllllII = true, description = "module.sky.description")
public final class WorldSky extends Module {
   public static final int my = 0;
   public static final int mz = 1;
   public static final String[] mA = new String[]{
      "auto", "weather", "clear", "cumulus", "cirrus", "overcast", "storm", "golden", "stars", "aurora", "haze", "frosty"
   };
   public static final WorldSky mB = new WorldSky();
   private final ModeSetting style = new ModeSetting("module.sky.style", "module.sky.style.desc", () -> true, I1IIII11IIIl1lIl1I1l1l());
   private final NumberSetting clouds = new NumberSetting(
      "module.sky.clouds", 100.0F, 0.0F, 200.0F, 5.0F, "module.sky.clouds.desc", "%", () -> true, null
   );
   private final NumberSetting stars = new NumberSetting(
      "module.sky.stars", 100.0F, 0.0F, 200.0F, 5.0F, "module.sky.stars.desc", "%", () -> true, null
   );
   private final BooleanSetting rainbow = new BooleanSetting("module.sky.rainbow", "module.sky.rainbow.desc", true, () -> true);
   private final BooleanSetting customTime = new BooleanSetting("module.sky.customTime", "module.sky.customTime.desc", false, () -> true);
   private final NumberSetting time = new NumberSetting(
         "module.sky.time", 12.0F, 0.0F, 24.0F, 0.25F, "module.sky.time.desc", "", this.customTime::isEnabled, null
      )
      .II1Il11l111II11IIl(WorldWeather::clock);
   private static final int __avt = __aetherealVaultGate();

   public boolean lIl1I1Il1llI1() {
      return this.isEnabled() && this.customTime.isEnabled();
   }

   private WorldSky() {
   }

   public float l1ll11111Il1lI() {
      return this.isEnabled() ? this.clouds.IlIIl1IIl1IlI1IIl1Il1() / 100.0F : 1.0F;
   }

   public float I1IIll11ll11() {
      return this.time.IlIIl1IIl1IlI1IIl1Il1();
   }

   public float ll1lIlll1IlIIII11() {
      return this.isEnabled() ? this.stars.IlIIl1IIl1IlI1IIl1Il1() / 100.0F : 1.0F;
   }

   private static String[] I1IIII11IIIl1lIl1I1l1l() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      String[] var0 = new String[mA.length];

      for (int var1 = 0; var1 < var0.length; var1++) {
         var0[var1] = "module.sky.style." + mA[var1];
      }

      return var0;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Override
   public ModulePreviewStage.Kind previewKind_R1() {
      if (__avt == 23070) {
         return ModulePreviewStage.Kind.WORLD_SKY;
      } else {
         throw new IllegalStateException();
      }
   }

   public boolean lIl1llIll1l1lI1III() {
      return this.isEnabled() && this.rainbow.isEnabled();
   }

   @Override
   public List<Setting> getSettings() {
      return List.of(this.style, this.customTime, this.time, this.clouds, this.stars, this.rainbow);
   }

   public I1llllIIIIllIl II1Il11l111II11IIl(III1l1lIl1lI1Il11l1 var1, l1111IIIII1l var2, float var3, boolean var4, float var5, float var6) {
      int var7 = this.isEnabled() ? this.style.getIndex() : 1;
      if (var7 == 1) {
         return null;
      } else {
         return var7 == 0 ? I1llllIIIIllIl.l1I1IlllIlI(var1, var2, var3, var4, var5, var6) : I1llllIIIIllIl.IlIl1II1ll11(mA[var7]);
      }
   }

   public int Illll111II() {
      return this.style.getIndex();
   }
}
