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
import org.zenith.client.modules.impl.render.shaderesp.ShaderESP;
import org.zenith.client.screens.esp.ModulePreviewStage;
import org.zenith.client.screens.esp.SectionSettings;

@ModuleInfo(name = "ESP", category = ModuleCategory.RENDER, description = "module.esp.description")
public final class ESP extends Module {
   public static final ESP de = new ESP();
   private final ButtonSetting df = II1Il11l111II11IIl("module.esp.entities", EntityESP.dm, ModulePreviewStage.Kind.ENTITY);
   private final ButtonSetting dg = II1Il11l111II11IIl("module.esp.target", TargetESP.kB, ModulePreviewStage.Kind.TARGET);
   private final ButtonSetting dh = II1Il11l111II11IIl("module.esp.chams", Chams.Y, ModulePreviewStage.Kind.CHAMS);
   private final ButtonSetting di = II1Il11l111II11IIl("module.esp.shader", ShaderESP.sw, ModulePreviewStage.Kind.SHADER);
   private final ButtonSetting dj = II1Il11l111II11IIl("module.esp.blocks", BlockESP.o, null);
   private final ButtonSetting dk = II1Il11l111II11IIl("module.esp.fireworks", FireWorkESP.fH, ModulePreviewStage.Kind.FIREWORK);
   private final List<Module> dl = new ArrayList<>();
   private static final int __avt = __aetherealVaultGate();

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         super.onEnable();

         for (Module var2 : this.dl) {
            if (!var2.isEnabled()) {
               var2.toggle();
            }
         }

         this.dl.clear();
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public List<Setting> getSettings() {
      if (__avt == 23070) {
         return List.of(this.df, this.dg, this.dh, this.di, this.dj, this.dk);
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public void onDisable() {
      super.onDisable();
      this.dl.clear();

      for (Module var2 : llII1llIIl()) {
         if (var2.isEnabled()) {
            this.dl.add(var2);
            var2.toggle();
         }
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static ButtonSetting II1Il11l111II11IIl(String var0, Module var1, ModulePreviewStage.Kind var2) {
      List var3 = SectionSettings.of(var1);
      return new Il1Ill11IllII1(
         var0, var1, () -> II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI().getInspectorPanel().openSection(var1.getName(), var3, var2, var1)
      );
   }

   @Override
   public List<Module> getSurfacedModules() {
      return llII1llIIl();
   }

   private ESP() {
      this.setEnabled(true);
   }

   @Override
   public JsonObject save() {
      JsonObject var1 = super.save();
      var1.addProperty("enabled", true);
      return var1;
   }

   private static List<Module> llII1llIIl() {
      return List.of(EntityESP.dm, TargetESP.kB, Chams.Y, ShaderESP.sw, BlockESP.o, FireWorkESP.fH);
   }
}
