package org.zenith.client.modules.impl.render;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.ButtonSetting;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.Il1Ill11IllII1;
import org.zenith.Module;
import org.zenith.Setting;
import org.zenith.client.screens.esp.ModulePreviewStage;
import org.zenith.client.screens.esp.SectionSettings;

@ModuleInfo(name = "Particles", category = ModuleCategory.RENDER, description = "module.particles.description")
public final class Particles extends Module {
   public static final Particles ji = new Particles();
   private final ButtonSetting jj = II1Il11l111II11IIl(
      "module.particles.ambient", AmbientParticles.I1l11lI1lI1lllIll1IllI111IIl1, ModulePreviewStage.Kind.PARTICLES_AMBIENT
   );
   private final ButtonSetting jk = II1Il11l111II11IIl("module.particles.totem", TotemParticles.lC, ModulePreviewStage.Kind.PARTICLES_TOTEM);
   private final ButtonSetting jl = II1Il11l111II11IIl("module.particles.hit", HitParticles.gJ, ModulePreviewStage.Kind.PARTICLES_HIT);
   private final List<Module> jm = new ArrayList<>();
   private static final int __avt = __aetherealVaultGate();

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         super.onEnable();

         for (Module var2 : this.jm) {
            if (!var2.isEnabled()) {
               var2.toggle();
            }
         }

         this.jm.clear();
      } else {
         throw new IllegalStateException();
      }
   }

   private static List<Module> llII1llIIl() {
      return List.of(AmbientParticles.I1l11lI1lI1lllIll1IllI111IIl1, TotemParticles.lC, HitParticles.gJ);
   }

   @Override
   public void onDisable() {
      super.onDisable();
      this.jm.clear();

      for (Module var2 : llII1llIIl()) {
         if (var2.isEnabled()) {
            this.jm.add(var2);
            var2.toggle();
         }
      }
   }

   @Override
   public List<Module> getSurfacedModules() {
      return llII1llIIl();
   }

   private static ButtonSetting II1Il11l111II11IIl(String var0, Module var1, ModulePreviewStage.Kind var2) {
      List var3 = SectionSettings.of(var1);
      return new Il1Ill11IllII1(
         var0, var1, () -> II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI().getInspectorPanel().openSection(var1.getName(), var3, var2, var1)
      );
   }

   private Particles() {
      this.setEnabled(true);
   }

   @Override
   public List<Setting> getSettings() {
      if (__avt == 23070) {
         return List.of(this.jj, this.jk, this.jl);
      } else {
         throw new IllegalStateException();
      }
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
}
