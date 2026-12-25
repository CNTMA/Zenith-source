package org.zenith.client.modules.impl.render;

import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.EventTarget;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import org.zenith.I1I11llII1ll11lII1ll1IllIl111;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.ButtonSetting;
import org.zenith.Il1Ill11IllII1;
import org.zenith.Module;
import org.zenith.ClientTickEvent;
import org.zenith.Setting;
import org.zenith.client.screens.esp.SectionSettings;

@ModuleInfo(name = "WorldTweaks", category = ModuleCategory.RENDER, description = "module.worldtweaks.description")
public final class WorldTweaks extends Module {
   private static final WorldTweaks.II1Il11l111II11IIl mI = new WorldTweaks.II1Il11l111II11IIl();
   public static final WorldTweaks mJ = new WorldTweaks();
   private final ButtonSetting mK = l1I1IlllIlI("module.worldTweaks.seasons", WorldSeasons.mf);
   private final ButtonSetting mL = l1I1IlllIlI("module.worldTweaks.weather", WorldWeather.mY);
   private final ButtonSetting mM = l1I1IlllIlI("module.worldTweaks.sky", WorldSky.mB);
   private final ButtonSetting mN = l1I1IlllIlI("module.worldTweaks.visuals", WorldVisuals.mP);
   private final List<Module> mO = new ArrayList<>();
   private static final int __avt = __aetherealVaultGate();

   @Override
   public List<Setting> getSettings() {
      if (__avt == 23070) {
         return List.of(this.mK, this.mL, this.mM, this.mN);
      } else {
         throw new IllegalStateException();
      }
   }

   private WorldTweaks() {
      this.setEnabled(true);
      EventManager.register(mI);
   }

   @Override
   public JsonObject save() {
      JsonObject var1 = super.save();
      var1.addProperty("enabled", true);
      return var1;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static List<Module> llII1llIIl() {
      return List.of(WorldSeasons.mf, WorldWeather.mY, WorldSky.mB, WorldVisuals.mP);
   }

   private static ButtonSetting l1I1IlllIlI(String var0, Module var1) {
      List var2 = SectionSettings.of(var1);
      return new Il1Ill11IllII1(
         var0,
         var1,
         () -> org.zenith.II1Il11l111II11IIl.l1I1IlllIlI()
            .lIll1Il1lll111l11l1I1llllI()
            .getInspectorPanel()
            .openSection(var1.getName(), var2, var1.previewKind_R1(), var1)
      );
   }

   @Override
   public void onDisable() {
      super.onDisable();
      this.mO.clear();

      for (Module var2 : llII1llIIl()) {
         if (var2.isEnabled()) {
            this.mO.add(var2);
            var2.toggle();
         }
      }
   }

   @Override
   public List<Module> getSurfacedModules() {
      return llII1llIIl();
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         super.onEnable();

         for (Module var2 : this.mO) {
            if (!var2.isEnabled()) {
               var2.toggle();
            }
         }

         this.mO.clear();
      } else {
         throw new IllegalStateException();
      }
   }

   public static final class II1Il11l111II11IIl {
      private static final int __avt = 23070;

      @EventTarget
      public void onClientTick(ClientTickEvent var1) {
         if (__avt == 23070) {
            WorldWeather.mY.IllI1l111lI1l11llI1l1();
            WorldSeasons.mf.I1ll11II111lIIIll11111II();
         } else {
            throw new IllegalStateException();
         }
      }

      @EventTarget
      public void II1Il11l111II11IIl(I1I11llII1ll11lII1ll1IllIl111 var1) {
         if (__avt == 23070) {
            WorldWeather.mY.l1I1IlllIlI(var1);
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
