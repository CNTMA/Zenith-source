package org.zenith.client.modules.impl.render;

import com.darkmagician6.eventapi.EventTarget;
import lombok.Generated;
import org.zenith.Color;
import org.zenith.ModuleInfo;
import org.zenith.I1Il11lI11lIIll1l;
import org.zenith.ModuleCategory;
import org.zenith.ColorSetting;
import org.zenith.Module;

@ModuleInfo(name = "AntiInvisible", category = ModuleCategory.RENDER, description = "module.antiinvisible.description")
public final class AntiInvisible extends Module {
   public static final AntiInvisible I1lIl1l111lI1lllIlIl = new AntiInvisible();
   private final ColorSetting colorSetting = new ColorSetting(
      "module.antiInvisible.colorSetting", "module.antiInvisible.colorSetting.desc", Color.Sa.I1lllIIlIlll(0.5F)
   );
   private static final int __avt = __aetherealVaultGate();

   private AntiInvisible() {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Generated
   public ColorSetting ll1II1lIl11l1() {
      if (__avt == 23070) {
         return this.colorSetting;
      } else {
         throw new IllegalStateException();
      }
   }

   @EventTarget
   public void II1Il11l111II11IIl(I1Il11lI11lIIll1l var1) {
      if (__avt == 23070) {
         var1.IIIlll111l111(this.colorSetting.lI11lIl11Il11111llll().II11IllIIll1Ill1llIIlllIlI());
         var1.cancel();
      } else {
         throw new IllegalStateException();
      }
   }
}
