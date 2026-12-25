package org.zenith.client.modules.impl.render;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.util.Arm;
import org.zenith.Color;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.RenderState;
import org.zenith.ColorSetting;
import org.zenith.IlI1I11I1II111;
import org.zenith.NumberSetting;
import org.zenith.IllIl1Illl1Il;
import org.zenith.Module;
import org.zenith.Illlll1IlII11I1llI1111111;
import org.zenith.l1I1IlIlI11III1l111IllI11llIll;
import org.zenith.l1IIl11l11IIl111lllI;
import org.zenith.l1lII1IIl1lllll1II11l11IIl;
import org.zenith.BooleanSetting;
import org.zenith.lIl1l1l1l1IIIlIl1lI11IlI11l;
import org.zenith.ModeSetting;
import org.zenith.utility.mixin.accessors.GameRendererAccessor;
import org.zenith.utility.mixin.accessors.MinecraftClientAccessor;

@ModuleInfo(name = "ShaderHand", category = ModuleCategory.RENDER, llIIl1lllllII = true, description = "module.shaderhand.description")
public final class ShaderHand extends Module {
   public static final ShaderHand jH = new ShaderHand();
   private static final float jI = 0.72F;
   private static final float jJ = 0.72F;
   private static final float jK = 0.28F;
   private static final float jL = 0.22F;
   private static final float jM = 5.0F;
   private static final float jN = 1.0F;
   private static final float jO = 2.15F;
   private static final float jP = 200.0F;
   private static final float jQ = 1.0F;
   private final ModeSetting shaderMode = new ModeSetting(
      "module.shaderHand.shaderMode", "module.shaderHand.shaderMode.desc", ShaderHand.II1Il11l111II11IIl.I1IIII11IIIl1lIl1I1l1l()
   );
   private final NumberSetting fireAlpha = new NumberSetting(
      "module.shaderHand.fireAlpha", 0.86F, 0.1F, 1.0F, 0.01F, "module.shaderHand.fireAlpha.desc", "", this::I1III1III1I11lI, null
   );
   private final BooleanSetting fireUnderHand = new BooleanSetting("module.shaderHand.fireUnderHand", "module.shaderHand.fireUnderHand.desc", false, this::I1III1III1I11lI);
   private final ModeSetting colorMode = new ModeSetting(
      "module.shaderHand.colorMode",
      "module.shaderHand.colorMode.desc",
      this::lI1I11l1IIIlIlIllI1,
      "module.shaderHand.color.rainbow",
      "module.shaderHand.color.client",
      "module.shaderHand.color.custom"
   );
   private final ColorSetting customColor = new ColorSetting(
      "module.shaderHand.customColor", "module.shaderHand.customColor.desc", Color.Sa, this::II1I1llIlIIlIlIIl1
   );
   private final BooleanSetting secondColor = new BooleanSetting("module.shaderHand.secondColor", "module.shaderHand.secondColor.desc", false, this::II1I1llIlIIlIlIIl1);
   private final ColorSetting customSecondColor = new ColorSetting(
      "module.shaderHand.customSecondColor",
      "module.shaderHand.customSecondColor.desc",
      new Color(170, 120, 255),
      () -> this.II1I1llIlIIlIlIIl1() && this.secondColor.isEnabled()
   );
   private long lastFrameNanos = -1L;
   private float jY;
   private float jZ = 0.72F;
   private boolean ka;
   private float kb = 0.22F;
   private boolean kc;
   private boolean kd;
   private SimpleFramebuffer ke;
   private static final int __avt = __aetherealVaultGate();

   private void I11l111I11lIIl1lIIIllll1() {
      this.jZ = GC.player != null && GC.player.getMainArm() == Arm.LEFT ? 0.28F : 0.72F;
      this.kb = 0.22F;
   }

   private void l1I1IIl111Il1l1l(Runnable var1) {
      Framebuffer var2 = GC.getFramebuffer();
      SimpleFramebuffer var3 = l1IIl11l11IIl111lllI.lIll11Il1l1II111IIlll1llI();
      ShaderHand.II1Il11l111II11IIl var4 = this.llIIIlllI1l111I1II1ll1ll11();
      Illlll1IlII11I1llI1111111 var5 = l1IIl11l11IIl111lllI.I11IlIIlI11l111lIIlIl1lIl(var4.kl);
      if (var2 != null && var5 != null && var3 != null) {
         MinecraftClientAccessor var6 = (MinecraftClientAccessor)GC;
         var6.zenith$setFramebuffer(var3);
         this.kc = true;

         try {
            IlI1I11I1II111.II1Il11l111II11IIl(var3, 0);
            var1.run();
            ((GameRendererAccessor)GC.gameRenderer).zenith$entityRenderDispatcher().render();
            GC.getBufferBuilders().getEntityVertexConsumers().draw();
         } finally {
            this.kc = false;
            var6.zenith$setFramebuffer(var2);
         }

         SimpleFramebuffer var7 = this.II1Il11l111II11IIl(var3, var2);
         RenderState.lllllll1ll11I();
         RenderState.Il1IIlI1II1lIl11();
         RenderState.I11lI1lII1ll1IIlIIllI11l1l111();
         RenderState.l1I1IlllIlI(0, var3.getColorAttachmentView());
         RenderState.l1I1IlllIlI(1, var3.getDepthAttachmentView());

         try {
            var5.IIIl111l1Il111lIlll();
            this.II1Il11l111II11IIl(var5, var3, var4);
            l1IIl11l11IIl111lllI.llll11lIIIl1lII();
            var5.unbind();
         } finally {
            var5.unbind();
            RenderState.ll1I1l1IlIl1111l111l1111lIl(0);
            RenderState.ll1I1l1IlIl1111l111l1111lIl(1);
            RenderState.Il1IIlI1II1lIl11();
            RenderState.III11lIlI();
            RenderState.II1Il1ll1I1I11I1IIl1I();
            l1I1IlIlI11III1l111IllI11llIll.I1lIIII1III1lIlIl1l(null);
         }

         if (var7 != null) {
            this.lIIl11l111lIIl1ll(var7);
         }
      } else {
         var1.run();
      }
   }

   private static void l1I1IlllIlI(Illlll1IlII11I1llI1111111 var0, String var1, int var2) {
      var0.l1I1IlllIlI(
         var1,
         l1lII1IIl1lllll1II11l11IIl.I1lIlIIIII11IllIl(var2),
         l1lII1IIl1lllll1II11l11IIl.I1IIl1lllI1111I1ll(var2),
         l1lII1IIl1lllll1II11l11IIl.l1II1lIIlII(var2)
      );
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private int l1IIl11lI(SimpleFramebuffer var1) {
      int var2 = Math.max(1, var1.textureHeight);
      return Math.min(var2, Math.max(1, (int)(var2 * 0.72F)));
   }

   private ShaderHand.II1Il11l111II11IIl llIIIlllI1l111I1II1ll1ll11() {
      return this.shaderMode == null ? ShaderHand.II1Il11l111II11IIl.kf : ShaderHand.II1Il11l111II11IIl.lIllIIIll11llIlll1ll1l(this.shaderMode.getIndex());
   }

   private boolean lI1I11l1IIIlIlIllI1() {
      ShaderHand.II1Il11l111II11IIl var1 = this.llIIIlllI1l111I1II1ll1ll11();
      return var1 == ShaderHand.II1Il11l111II11IIl.kg || var1 == ShaderHand.II1Il11l111II11IIl.kh || var1 == ShaderHand.II1Il11l111II11IIl.kj;
   }

   public boolean l111I1I11lI1II111l() {
      return this.colorMode.lI1IlIl1I11II111l11l(0);
   }

   private void II1Il11l111II11IIl(Illlll1IlII11I1llI1111111 var1, SimpleFramebuffer var2, ShaderHand.II1Il11l111II11IIl var3) {
      int var4 = Math.max(1, var2.textureWidth);
      int var5 = Math.max(1, var2.textureHeight);
      var1.l1I1IIl111Il1l1l("ColorTexture", 0);
      var1.l1I1IIl111Il1l1l("DepthTexture", 1);
      var1.l1I1IlllIlI("resolution", var4, var5);
      var1.lIIl11l111lIIl1ll("time", this.l1IllIl1III111lllIllI1I11I() * var3.km);
      this.I11l111I11lIIl1lIIIllll1();
      var1.l1I1IlllIlI("handMotion", this.jZ, this.kb);
      var1.l1I1IlllIlI("handSway", 0.0F, 0.0F);
      var1.lIIl11l111lIIl1ll("effectAlpha", 1.0F);
      int[] var6 = this.III1I1I11();
      l1I1IlllIlI(var1, "PrimaryColor", var6[0]);
      l1I1IlllIlI(var1, "SecondaryColor", var6[1]);
      var1.lIIl11l111lIIl1ll("Brightness", 2.15F);
      var1.lIIl11l111lIIl1ll("ScanDensity", 200.0F);
      var1.lIIl11l111lIIl1ll("Glitch", 1.0F);
   }

   public boolean Il11I1Il111ll1lII1lIllII1() {
      return this.fireUnderHand.isEnabled();
   }

   public boolean l1l11l11l1IIII1I1lI() {
      if (__avt == 23070) {
         return this.kc;
      } else {
         throw new IllegalStateException();
      }
   }

   private boolean I1III1III1I11lI() {
      return this.llIIIlllI1l111I1II1ll1ll11() == ShaderHand.II1Il11l111II11IIl.kj;
   }

   private int[] III1I1I11() {
      if (this.colorMode.lI1IlIl1I11II111l11l(0)) {
         float var2 = (float)(System.currentTimeMillis() % 9000L) / 9000.0F;
         return new int[]{lllIl11lIl1l1l1l1(var2), lllIl11lIl1l1l1l1(var2 + 0.1F)};
      }

      if (this.colorMode.lI1IlIl1I11II111l11l(1)) {
         return new int[]{
            org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(0).II11IllIIll1Ill1llIIlllIlI(),
            org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(180).II11IllIIll1Ill1llIIlllIlI()
         };
      }

      int var1 = this.customColor.IIlI1l1l1Il1();
      return new int[]{var1, this.secondColor.isEnabled() ? this.customSecondColor.IIlI1l1l1Il1() : var1};
   }

   public boolean lI11I11Il1I11Il11IIIl1I() {
      return this.colorMode.lI1IlIl1I11II111l11l(2);
   }

   public boolean II1lll1lIIIIlll11l111IlI11II11() {
      return this.isEnabled() && this.I1III1III1I11lI();
   }

   public float lIlIIll1lI() {
      return this.fireAlpha.IlIIl1IIl1IlI1IIl1Il1();
   }

   public boolean lllI1II1IIIIl1lllII1llI11l11l() {
      return this.colorMode.lI1IlIl1I11II111l11l(1);
   }

   private void lIIl11l111lIIl1ll(SimpleFramebuffer var1) {
      Illlll1IlII11I1llI1111111 var2 = l1IIl11l11IIl111lllI.I11IlIIlI11l111lIIlIl1lIl("zenith_passthrough");
      if (var2 != null) {
         RenderState.lllllll1ll11I();
         RenderState.Il1IIlI1II1lIl11();
         RenderState.I11lI1lII1ll1IIlIIllI11l1l111();
         RenderState.l1I1IlllIlI(0, var1.getColorAttachmentView());
         RenderState.l1I1IlllIlI(1, var1.getDepthAttachmentView());

         try {
            var2.IIIl111l1Il111lIlll();
            var2.l1I1IIl111Il1l1l("ColorTexture", 0);
            var2.l1I1IIl111Il1l1l("DepthTexture", 1);
            l1IIl11l11IIl111lllI.llll11lIIIl1lII();
         } finally {
            var2.unbind();
            RenderState.ll1I1l1IlIl1111l111l1111lIl(0);
            RenderState.ll1I1l1IlIl1111l111l1111lIl(1);
            RenderState.Il1IIlI1II1lIl11();
            RenderState.III11lIlI();
            RenderState.II1Il1ll1I1I11I1IIl1I();
            l1I1IlIlI11III1l111IllI11llIll.I1lIIII1III1lIlIl1l(null);
         }
      }
   }

   private float l1IllIl1III111lllIllI1I11I() {
      long var1 = System.nanoTime();
      if (this.lastFrameNanos < 0L) {
         this.lastFrameNanos = var1;
         return this.jY;
      } else {
         float var3 = Math.min((float)(var1 - this.lastFrameNanos) / 1.0E9F, 0.1F);
         this.lastFrameNanos = var1;
         this.jY = (this.jY + var3 * 5.0F) % 100000.0F;
         return this.jY;
      }
   }

   private ShaderHand() {
      this.colorMode.set("module.shaderHand.color.client");
   }

   public boolean IIll1I1lI1ll1l1I1lIlIlllIII() {
      if (!this.kc) {
         return false;
      }

      this.kd = true;
      return true;
   }

   public void l11II1IIl1IIlIll1IIl(Runnable var1) {
      if (__avt == 23070) {
         this.II1Il11l111II11IIl(var1, 0.0F);
      } else {
         throw new IllegalStateException();
      }
   }

   private void lIIll11Il1l111III1IlIlI11III() {
      if (this.kd) {
         this.kd = false;
         if (GC.player != null && GC.world != null) {
            Framebuffer var1 = GC.getFramebuffer();
            if (var1 != null) {
               Immediate var2 = GC.getBufferBuilders().getEntityVertexConsumers();
               float var3 = GC.getRenderTickCounter().getTickProgress(false);
               lIl1l1l1l1IIIlIl1lI11IlI11l.II1Il11l111II11IIl(
                  var2, var1x -> ((GameRendererAccessor)GC.gameRenderer).zenith$overlayRenderer().renderOverlays(GC.player.isSleeping(), var3, var1x)
               );
            }
         }
      }
   }

   public void II1Il11l111II11IIl(Runnable var1, float var2) {
      if (!l1IIl11l11IIl111lllI.isInitialized()) {
         var1.run();
      } else {
         IllIl1Illl1Il.llI11IIllI1II1lI111lllI();
         if (this.I1III1III1I11lI()) {
            var1.run();
         } else {
            try {
               this.l1I1IIl111Il1l1l(var1);
            } catch (Exception var7) {
               if (!this.ka) {
                  this.ka = true;
                  var7.printStackTrace();
               }
            } finally {
               IllIl1Illl1Il.llI11IIllI1II1lI111lllI();
               this.lIIll11Il1l111III1IlIlI11III();
            }
         }
      }
   }

   public int lIll1l1llIl1lIl1I() {
      return this.customColor.IIlI1l1l1Il1();
   }

   public int ll11Il1lI1Il1llI1l1I() {
      return this.secondColor.isEnabled() ? this.customSecondColor.IIlI1l1l1Il1() : this.customColor.IIlI1l1l1Il1();
   }

   private boolean II1I1llIlIIlIlIIl1() {
      return this.lI1I11l1IIIlIlIllI1() && this.colorMode.lI1IlIl1I11II111l11l(2);
   }

   public static void II1lll1lIIIIlll11l111IlI11II11_R1() {
   }

   private SimpleFramebuffer II1Il11l111II11IIl(SimpleFramebuffer var1, Framebuffer var2) {
      if (!IllIl1Illl1Il.l11lIIl1I1()) {
         return null;
      }

      if (this.ke == null || this.ke.textureWidth != var1.textureWidth || this.ke.textureHeight != var1.textureHeight) {
         if (this.ke != null) {
            this.ke.delete();
         }

         this.ke = IlI1I11I1II111.II1Il11l111II11IIl("zenith hand accessories", var1.textureWidth, var1.textureHeight, true);
      }

      MinecraftClientAccessor var3 = (MinecraftClientAccessor)GC;
      var3.zenith$setFramebuffer(this.ke);

      try {
         IlI1I11I1II111.II1Il11l111II11IIl(this.ke, 0);
         if (this.ke.getDepthAttachment() != null) {
            RenderSystem.getDevice().createCommandEncoder().clearDepthTexture(this.ke.getDepthAttachment(), 1.0);
         }

         Immediate var4 = GC.getBufferBuilders().getEntityVertexConsumers();
         IllIl1Illl1Il.II1Il11l111II11IIl(var4);
         var4.draw();
      } finally {
         var3.zenith$setFramebuffer(var2);
      }

      return this.ke;
   }

   private static int lllIl11lIl1l1l1l1(float var0) {
      float var1 = var0 - (float)Math.floor(var0);
      return Color.CloudAvatarApi(var1, 0.72F, 1.0F).II11IllIIll1Ill1llIIlllIlI();
   }

   enum II1Il11l111II11IIl {
      kf("module.shaderHand.shader.ice", "zenith_ice", 1.0F),
      kg("module.shaderHand.shader.hologram", "zenith_hologram", 1.0F),
      kh("module.shaderHand.shader.matrix", "zenith_matrix", 1.0F),
      ki("module.shaderHand.shader.chrome", "zenith_chrome", 1.0F),
      kj("module.shaderHand.shader.fire", null, 1.0F);

      private final String kk;
      private final String kl;
      private final float km;
      private static final int __avt = __aetherealVaultGate();

      private static ShaderHand.II1Il11l111II11IIl lIllIIIll11llIlll1ll1l(int var0) {
         ShaderHand.II1Il11l111II11IIl[] var1 = values();
         return var0 >= 0 && var0 < var1.length ? var1[var0] : kf;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      II1Il11l111II11IIl(String var3, String var4, float var5) {
         this.kk = var3;
         this.kl = var4;
         this.km = var5;
      }

      private static String[] I1IIII11IIIl1lIl1I1l1l() {
         ShaderHand.II1Il11l111II11IIl[] var0 = values();
         String[] var1 = new String[var0.length];

         for (int var2 = 0; var2 < var0.length; var2++) {
            var1[var2] = var0[var2].kk;
         }

         return var1;
      }
   }
}
