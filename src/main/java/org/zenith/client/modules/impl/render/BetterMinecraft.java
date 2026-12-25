package org.zenith.client.modules.impl.render;

import com.google.gson.JsonObject;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.ListSetting;
import org.zenith.Module;

@ModuleInfo(name = "BetterMinecraft", description = "module.betterminecraft.description", category = ModuleCategory.RENDER)
public final class BetterMinecraft extends Module {
   public static final BetterMinecraft Il1Il111ll11lIll = new BetterMinecraft();
   public static final long Il11l1IllI1l11l1lII = 130L;
   public static final long ll1Ill1l11llIl11l1I1I = 110L;
   public static final float IIl11lII1I = 0.86F;
   private final ListSetting animate = new ListSetting("module.betterMinecraft.animate");
   private final ListSetting.II1Il11l111II11IIl Illlll1lll1l11I1 = new ListSetting.II1Il11l111II11IIl(
      this.animate, "module.betterMinecraft.animate.storages", true
   );
   private final ListSetting.II1Il11l111II11IIl l1lIIlI1Il1lIIIIlI1l1 = new ListSetting.II1Il11l111II11IIl(
      this.animate, "module.betterMinecraft.animate.inventory", true
   );
   private static final int __avt = __aetherealVaultGate();

   public boolean l11l1l1Il1IIlllII() {
      return this.isEnabled() && this.l1lIIlI1Il1lIIIIlI1l1.isEnabled();
   }

   public boolean IllIlll1II11l1I1l(long var1) {
      return System.currentTimeMillis() - var1 >= 110L;
   }

   private float EventSetScreen(float var1) {
      return Math.clamp(var1, 0.0F, 1.0F);
   }

   private BetterMinecraft() {
      this.setEnabled(true);
   }

   public float l1I1IlllIlI(long var1, float var3) {
      float var4 = this.EventSetScreen((float)(System.currentTimeMillis() - var1) / 110.0F);
      return var3 * (1.0F - this.CloudManager(var4));
   }

   public boolean I1llIlIlll1lI() {
      return this.isEnabled() && this.Illlll1lll1l11I1.isEnabled();
   }

   public float lIlIlI1l1IIl(long var1) {
      float var3 = this.EventSetScreen((float)(System.currentTimeMillis() - var1) / 130.0F);
      return 0.86F + 0.13999999F * this.CloudManager(var3);
   }

   private float CloudManager(float var1) {
      return var1 < 0.5F ? 2.0F * var1 * var1 : 1.0F - (float)Math.pow(-2.0F * var1 + 2.0F, 2.0) / 2.0F;
   }

   @Override
   public void load(JsonObject var1) {
      if (__avt == 23070) {
         super.load(var1);
         this.setToggled(true);
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Override
   public JsonObject save() {
      if (__avt == 23070) {
         JsonObject var1 = super.save();
         var1.addProperty("enabled", true);
         return var1;
      } else {
         throw new IllegalStateException();
      }
   }
}
