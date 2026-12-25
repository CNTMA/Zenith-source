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
import org.zenith.client.screens.esp.SectionSettings;

@ModuleInfo(name = "Hands", category = ModuleCategory.RENDER, description = "module.hands.description")
public final class Hands extends Module {
   public static final Hands gE = new Hands();
   private final ButtonSetting gF = l1I1IlllIlI("module.hands.model", ViewModel.lZ);
   private final ButtonSetting gG = l1I1IlllIlI("module.hands.swing", SwingAnimation.ko);
   private final ButtonSetting gH = l1I1IlllIlI("module.hands.shader", ShaderHand.jH);
   private final List<Module> gI = new ArrayList<>();
   private static final int __avt = __aetherealVaultGate();

   private Hands() {
      this.setEnabled(true);
   }

   @Override
   public List<Setting> getSettings() {
      if (__avt == 23070) {
         return List.of(this.gF, this.gG, this.gH);
      } else {
         throw new IllegalStateException();
      }
   }

   private static ButtonSetting l1I1IlllIlI(String var0, Module var1) {
      List var2 = SectionSettings.of(var1);
      return new Il1Ill11IllII1(
         var0, var1, () -> II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI().getInspectorPanel().openSection(var1.getName(), var2, null, var1)
      );
   }

   @Override
   public JsonObject save() {
      JsonObject var1 = super.save();
      var1.addProperty("enabled", true);
      return var1;
   }

   private static List<Module> llII1llIIl() {
      return List.of(ViewModel.lZ, SwingAnimation.ko, ShaderHand.jH);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         super.onEnable();

         for (Module var2 : this.gI) {
            if (!var2.isEnabled()) {
               var2.toggle();
            }
         }

         this.gI.clear();
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public List<Module> getSurfacedModules() {
      return llII1llIIl();
   }

   @Override
   public void onDisable() {
      super.onDisable();
      this.gI.clear();

      for (Module var2 : llII1llIIl()) {
         if (var2.isEnabled()) {
            this.gI.add(var2);
            var2.toggle();
         }
      }
   }
}
