package org.zenith.client.modules.impl.misc;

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

@ModuleInfo(name = "AimBot", category = ModuleCategory.COMBAT, description = "module.aimbot.description")
public final class AimBot extends Module {
   public static final AimBot lI11lll1I1IlIlll11l11 = new AimBot();
   private final ButtonSetting IIIIII1l1I1IIlllIlI = l1I1IlllIlI("module.aimBot.bow", BowAimBot.lllI1l11III);
   private final ButtonSetting I1l1IIIlIl1Il11l1Illl11lI1l = l1I1IlllIlI("module.aimBot.trident", TridentAimbot.lIIll1lll1);
   private final List<Module> I1l1l11lllIlI1lIlllI1IlIIl = new ArrayList<>();
   private static final int __avt = __aetherealVaultGate();

   @Override
   public void onDisable() {
      super.onDisable();
      this.I1l1l11lllIlI1lIlllI1IlIIl.clear();

      for (Module var2 : llII1llIIl()) {
         if (var2.isEnabled()) {
            this.I1l1l11lllIlI1lIlllI1IlIIl.add(var2);
            var2.toggle();
         }
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   static JsonObject so1le1ii() {
      return null;
   }

   private static List<Module> llII1llIIl() {
      return List.of(BowAimBot.lllI1l11III, TridentAimbot.lIIll1lll1);
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         super.onEnable();

         for (Module var2 : this.I1l1l11lllIlI1lIlllI1IlIIl) {
            if (!var2.isEnabled()) {
               var2.toggle();
            }
         }

         this.I1l1l11lllIlI1lIlllI1IlIIl.clear();
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public List<Module> getSurfacedModules() {
      return llII1llIIl();
   }

   @Override
   public JsonObject save() {
      JsonObject var1 = super.save();
      var1.addProperty("enabled", true);
      return var1;
   }

   private AimBot() {
      this.setEnabled(true);
   }

   @Override
   public List<Setting> getSettings() {
      if (__avt == 23070) {
         return List.of(this.IIIIII1l1I1IIlllIlI, this.I1l1IIIlIl1Il11l1Illl11lI1l);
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
}
