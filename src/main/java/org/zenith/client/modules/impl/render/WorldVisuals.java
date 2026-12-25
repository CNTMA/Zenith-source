package org.zenith.client.modules.impl.render;

import com.darkmagician6.eventapi.EventTarget;
import java.util.List;
import org.zenith.Color;
import org.zenith.I1I11llII1ll11lII1ll1IllIl111;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.ColorSetting;
import org.zenith.ListSetting;
import org.zenith.NumberSetting;
import org.zenith.Module;
import org.zenith.Setting;
import org.zenith.client.screens.esp.ModulePreviewStage;
import org.zenith.utility.render.display.base.Animation;

@ModuleInfo(name = "World", category = ModuleCategory.RENDER, llIIl1lllllII = true, description = "module.worldvisuals.description")
public final class WorldVisuals extends Module {
   public static final WorldVisuals mP = new WorldVisuals();
   private static final int mQ = 0;
   private static final int mR = 1;
   private static final int mS = 2;
   private final ListSetting parts = new ListSetting(
      "module.worldVisuals.parts",
      "module.worldVisuals.parts.desc",
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.worldVisuals.part.light", true),
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.worldVisuals.part.saturation", true),
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.worldVisuals.part.fog", false)
   );
   private final NumberSetting brightness = new NumberSetting(
      "module.worldVisuals.brightness",
      1.0F,
      0.0F,
      1.0F,
      0.05F,
      "module.worldVisuals.brightness.desc",
      "%",
      () -> this.parts.EmoteManager(0),
      null
   );
   private final NumberSetting saturation = new NumberSetting(
      "module.worldVisuals.saturation",
      1.0F,
      0.0F,
      3.0F,
      0.05F,
      "module.worldVisuals.saturation.desc",
      "x",
      () -> this.parts.EmoteManager(1),
      null
   );
   private final ColorSetting fogColor = new ColorSetting(
      "module.worldVisuals.fogColor",
      "module.worldVisuals.fogColor.desc",
      II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle().getPrimaryColor().lI11lIl11Il11111llll(),
      () -> this.parts.EmoteManager(2)
   );
   private final NumberSetting fogDistance = new NumberSetting(
      "module.worldVisuals.fogDistance",
      80.0F,
      10.0F,
      255.0F,
      5.0F,
      "module.worldVisuals.fogDistance.desc",
      "b",
      () -> this.parts.EmoteManager(2),
      null
   );
   private static final int __avt = __aetherealVaultGate();

   @EventTarget
   public void II1Il11l111II11IIl(I1I11llII1ll11lII1ll1IllIl111 var1) {
      if (this.II1l1I1I1IIIl_R1()) {
         var1.l1I1IIl111Il1l1l(this.fogDistance.IlIIl1IIl1IlI1IIl1Il1());
         var1.IIIlll111l111(this.fogColor.IIlI1l1l1Il1());
         var1.setCancelled(true);
      }
   }

   public float lI1IIIlIlI1lIlIIll11II111Il1I() {
      return this.isEnabled() && this.parts.EmoteManager(0) ? this.brightness.IlIIl1IIl1IlI1IIl1Il1() : -1.0F;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public float IlI1l11lIIll1I() {
      return this.isEnabled() && this.parts.EmoteManager(1) ? this.saturation.IlIIl1IIl1IlI1IIl1Il1() : 1.0F;
   }

   @Override
   public List<Setting> getSettings() {
      if (__avt == 23070) {
         return List.of(this.parts, this.brightness, this.saturation, this.fogColor, this.fogDistance);
      } else {
         throw new IllegalStateException();
      }
   }

   private float II1l1I1I1IIIl() {
      return 0.0F;
   }

   @Override
   public ModulePreviewStage.Kind previewKind_R1() {
      if (__avt == 23070) {
         return ModulePreviewStage.Kind.WORLD_VISUALS;
      } else {
         throw new IllegalStateException();
      }
   }

   public float l1IIllII1III1IlII1l1llI1Il1() {
      float var1 = this.lI1IIIlIlI1lIlIIll11II111Il1I();
      return var1 < 0.0F ? 1.0F : 0.7F + var1 * 0.55F;
   }

   public float l1l1l1111lll() {
      return 1.0F;
   }

   public void II1Il11l111II11IIl(Animation var1, float var2, float var3, float var4, float var5, float var6) {
      if (this.II1l1I1I1IIIl_R1()) {
         float var7 = 1.0F - Math.clamp((this.fogDistance.IlIIl1IIl1IlI1IIl1Il1() - 10.0F) / 245.0F, 0.0F, 1.0F);
         Color var8 = this.fogColor.lI11lIl11Il11111llll().I1lllIIlIlll(var6 * (0.25F + 0.6F * var7));
         var1.drawRect(var2, var3, var4, var5, var8);
      }
   }

   private WorldVisuals() {
   }

   public boolean II1l1I1I1IIIl_R1() {
      return this.isEnabled() && this.parts.EmoteManager(2);
   }

   public float Ill1lIIllIIl111I11l11II1() {
      return this.IlI1l11lIIll1I();
   }
}
