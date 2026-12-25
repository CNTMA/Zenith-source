package org.zenith.client.modules.impl.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.gl.ScissorState;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;
import org.zenith.Color;
import org.zenith.ModuleInfo;
import org.zenith.I1Ill1ll1IIlIIIllIIlI;
import org.zenith.ModuleCategory;
import org.zenith.RenderState;
import org.zenith.ColorSetting;
import org.zenith.ListSetting;
import org.zenith.IlI1I11I1II111;
import org.zenith.NumberSetting;
import org.zenith.Module;
import org.zenith.Illlll1IlII11I1llI1111111;
import org.zenith.l1I1IlIlI11III1l111IllI11llIll;
import org.zenith.l1I1ll1IIl1l1;
import org.zenith.l1IIl11l11IIl111lllI;
import org.zenith.l1lII1IIl1lllll1II11l11IIl;
import org.zenith.BooleanSetting;
import org.zenith.l1lllII11IIIlll1I1IIII1I11;
import org.zenith.lII111IIl1lI1I11lIIlIl1III1I;
import org.zenith.ModeSetting;
import org.zenith.client.modules.impl.combat.AntiBot;
import org.zenith.client.screens.esp.ModulePreviewStage;

@ModuleInfo(name = "Chams", category = ModuleCategory.RENDER, llIIl1lllllII = true, description = "module.chams.description")
public final class Chams extends Module {
   public static final Chams Y = new Chams();
   private static final I1Ill1ll1IIlIIIllIIlI Z = new I1Ill1ll1IIlIIIllIIlI(
      org.zenith.II1Il11l111II11IIl.II1Il11l111II11IIl("core/chams_entity/data"), VertexFormats.POSITION_COLOR_TEXTURE_OVERLAY_LIGHT_NORMAL
   );
   private static RenderLayer aa;
   private static final I1Ill1ll1IIlIIIllIIlI ab = new I1Ill1ll1IIlIIIllIIlI(
      org.zenith.II1Il11l111II11IIl.II1Il11l111II11IIl("core/chams_oil/data"), VertexFormats.POSITION_COLOR_TEXTURE_OVERLAY_LIGHT_NORMAL
   );
   private static final I1Ill1ll1IIlIIIllIIlI ac = new I1Ill1ll1IIlIIIllIIlI(
      org.zenith.II1Il11l111II11IIl.II1Il11l111II11IIl("core/chams_frost/data"), VertexFormats.POSITION_COLOR_TEXTURE_OVERLAY_LIGHT_NORMAL
   );
   private static final I1Ill1ll1IIlIIIllIIlI ad = new I1Ill1ll1IIlIIIllIIlI(
      org.zenith.II1Il11l111II11IIl.II1Il11l111II11IIl("core/chams_fracture/data"), VertexFormats.POSITION_COLOR_TEXTURE_OVERLAY_LIGHT_NORMAL
   );
   private static final I1Ill1ll1IIlIIIllIIlI ae = new I1Ill1ll1IIlIIIllIIlI(
      org.zenith.II1Il11l111II11IIl.II1Il11l111II11IIl("core/chams_liquid/data"), VertexFormats.POSITION_COLOR_TEXTURE_OVERLAY_LIGHT_NORMAL
   );
   private static RenderLayer af;
   private static RenderLayer ag;
   private static RenderLayer ah;
   private static RenderLayer aj;
   private static final float ak = 1.0F;
   private static final float al = 0.0F;
   private static final float am = 1.8F;
   private static final float an = 1.15F;
   private static final float ao = 3.4F;
   private static final float ap = 0.54F;
   private static final long aq = 9000L;
   private static final float ar = 0.1F;
   private static final float as = 0.72F;
   private static final int au = 2;
   private static final Object av = new Object();
   private static final int[] aw = new int[4];
   private static SimpleFramebuffer ax;
   private static SimpleFramebuffer ay;
   private static SimpleFramebuffer az;
   private static long aA = Long.MIN_VALUE;
   private static Illlll1IlII11I1llI1111111 aB;
   private static Illlll1IlII11I1llI1111111 aC;
   private static boolean aD;
   private static boolean aE;
   private static final Set<I1Ill1ll1IIlIIIllIIlI> aF = ConcurrentHashMap.newKeySet();
   private final ModeSetting texture = new ModeSetting(
      "module.chams.texture",
      "module.chams.texture.desc",
      "module.chams.texture.glass",
      "module.chams.texture.oil",
      "module.chams.texture.frost",
      "module.chams.texture.fracture",
      "module.chams.texture.liquid"
   );
   private final NumberSetting blurStrength = new NumberSetting(
      "module.chams.blurStrength", 8.3F, 0.0F, 20.0F, 0.05F, "module.chams.blurStrength.desc", "", this::ll1lII11Il111I1IIll1I, null
   );
   private final ListSetting targets = new ListSetting(
      "module.chams.targets",
      "module.chams.targets.desc",
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.chams.players", true),
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.chams.self", false),
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.chams.friends", true)
   );
   private final ModeSetting colorMode = new ModeSetting(
      "module.chams.colorMode",
      "module.chams.colorMode.desc",
      this::lI1I11l1IIIlIlIllI1,
      "module.chams.color.rainbow",
      "module.chams.color.client",
      "module.chams.color.custom"
   );
   private final ColorSetting customColor = new ColorSetting(
      "module.chams.customColor", "module.chams.customColor.desc", Color.Sa, this::II1I1llIlIIlIlIIl1
   );
   private final BooleanSetting secondColor = new BooleanSetting("module.chams.secondColor", "module.chams.secondColor.desc", false, this::II1I1llIlIIlIlIIl1);
   private final ColorSetting customSecondColor = new ColorSetting(
      "module.chams.customSecondColor",
      "module.chams.customSecondColor.desc",
      new Color(170, 120, 255),
      () -> this.II1I1llIlIIlIlIIl1() && this.secondColor.isEnabled()
   );
   private final NumberSetting brightness = new NumberSetting(
      "module.chams.brightness", 2.15F, 1.0F, 3.0F, 0.05F, "module.chams.brightness.desc", ""
   );
   public static volatile boolean aO;
   private static final long aP = 100000L;
   private static final int __avt = __aetherealVaultGate();

   private I1Ill1ll1IIlIIIllIIlI lllI11ll1IlII11l11l111I11l() {
      if (this.texture.lI1IlIl1I11II111l11l(1)) {
         return ab;
      } else if (this.texture.lI1IlIl1I11II111l11l(2)) {
         return ac;
      } else if (this.texture.lI1IlIl1I11II111l11l(3)) {
         return ad;
      } else {
         return this.texture.lI1IlIl1I11II111l11l(4) ? ae : Z;
      }
   }

   private static int lllIl11lIl1l1l1l1(float var0) {
      float var1 = var0 - (float)Math.floor(var0);
      return Color.CloudAvatarApi(var1, 0.72F, 1.0F).II11IllIIll1Ill1llIIlllIlI();
   }

   private static void II1Il11l111II11IIl(I1Ill1ll1IIlIIIllIIlI var0, float var1, float var2) {
      var0.lI11llll1I11II1("ScreenSize").l1I1IlllIlI(var1, var2);
   }

   private boolean IllllI1IlI1() {
      synchronized (av) {
         return aA == Long.MIN_VALUE ? false : ax != null && ax.getColorAttachment() != null;
      }
   }

   private static void l1I1IlllIlI(SimpleFramebuffer var0) {
      if (var0 != null) {
         var0.delete();
      }
   }

   private void IIIlllII11l11lII() {
      if (ax != null && ay != null && az != null && I1lIII11II1lII11()) {
         RenderState.III11lIlI();
         RenderState.IlI1I1llIIlI();
         RenderState.I11lI1lII1ll1IIlIIllI11l1l111();
         RenderState.I11ll1111lIl11I(false);
         ScissorState var1 = RenderSystem.getScissorStateForRenderTypeDraws();
         boolean var2 = var1.isEnabled();
         int var3 = var1.getX();
         int var4 = var1.getY();
         int var5 = var1.getWidth();
         int var6 = var1.getHeight();
         RenderState.I11lllI1IIl();

         try {
            this.II1lI1Il111IIIlI111IIlI();
         } finally {
            if (var2) {
               RenderState.Animation(var3, var4, var5, var6);
            }
         }
      }
   }

   private boolean lI11IllI1I11Ill() {
      return this.targets.EmoteManager(1);
   }

   private RenderLayer II1lI1Il111IIIlI111IIlI(String var1, I1Ill1ll1IIlIIIllIIlI var2) {
      return null;
   }

   private static void II1Il11l111II11IIl(I1Ill1ll1IIlIIIllIIlI var0, String var1, int var2) {
      var0.lI11llll1I11II1(var1)
         .l1I1lI1I11(
            l1lII1IIl1lllll1II11l11IIl.I1lIlIIIII11IllIl(var2),
            l1lII1IIl1lllll1II11l11IIl.I1IIl1lllI1111I1ll(var2),
            l1lII1IIl1lllll1II11l11IIl.l1II1lIIlII(var2)
         );
   }

   private static void lIl1Il1Il1lI1llllIII() {
      if (aB != null) {
         aB.I1111l1I1ll1lllll11I111ll1Ill();
         aB = null;
      }

      if (aC != null) {
         aC.I1111l1I1ll1lllll11I111ll1Ill();
         aC = null;
      }

      aD = false;
   }

   @Nullable
   public RenderLayer l1IIl11lI(Identifier var1) {
      if (this.texture.lI1IlIl1I11II111l11l(1)) {
         return af != null ? af : (af = II1Il11l111II11IIl("zenith_chams_oil", ab));
      }

      if (this.texture.lI1IlIl1I11II111l11l(2)) {
         return ag != null ? ag : (ag = II1Il11l111II11IIl("zenith_chams_frost", ac));
      }

      if (this.texture.lI1IlIl1I11II111l11l(3)) {
         return ah != null ? ah : (ah = II1Il11l111II11IIl("zenith_chams_fracture", ad));
      }

      if (this.texture.lI1IlIl1I11II111l11l(4)) {
         return aj != null ? aj : (aj = II1Il11l111II11IIl("zenith_chams_liquid", ae));
      }

      if (aa == null) {
         aa = II1Il11l111II11IIl("zenith_chams_glass", Z);
      }

      return aa;
   }

   @Override
   public ModulePreviewStage.Kind previewKind_R1() {
      return ModulePreviewStage.Kind.CHAMS;
   }

   private float llllIIIIIl11lI111I11II1lI() {
      return 0.004675F;
   }

   private boolean I11I11l11lI() {
      I1Ill1ll1IIlIIIllIIlI var1 = this.lllI11ll1IlII11l11l111I11l();
      if (var1 == Z && aE) {
         return true;
      }

      if (aF.contains(var1)) {
         return true;
      }

      boolean var2 = l1lllII11IIIlll1I1IIII1I11.I1I1lI111lII1(var1.llIl1Ill1IIII());
      if (var1 == Z) {
         aE = var2;
      } else if (var2) {
         aF.add(var1);
      }

      return var2;
   }

   private static void II1Il11l111II11IIl(SimpleFramebuffer var0) {
   }

   private static boolean I1lIII11II1lII11() {
      if (aB != null && aC != null) {
         return true;
      }

      if (aD) {
         return false;
      }

      try {
         aB = new Illlll1IlII11I1llI1111111("chams_kawase", "kawase_down", "kawase");
         aC = new Illlll1IlII11I1llI1111111("chams_kawase", "kawase_up", "kawase");
         return true;
      } catch (RuntimeException var1) {
         lIl1Il1Il1lI1llllIII();
         aD = true;
         return false;
      }
   }

   private boolean ll1lII11Il111I1IIll1I() {
      return this.texture.lI1IlIl1I11II111l11l(0);
   }

   public void l1I1Il1l111II11I1I11l1IIll1ll() {
      if (__avt == 23070) {
         this.lll1IIll111();
      } else {
         throw new IllegalStateException();
      }
   }

   private boolean I1I1I1IIII1l11IIl1() {
      return this.targets.EmoteManager(2);
   }

   private long ll1llllI111l1lI1lII() {
      if (GC.world == null) {
         return Long.MIN_VALUE;
      }

      long var1 = GC.world.getTime();
      int var3 = Float.floatToIntBits(GC.getRenderTickCounter().getTickProgress(false));
      return var1 << 32 ^ var3 & 4294967295L;
   }

   @Nullable
   private static RenderLayer II1Il11l111II11IIl(String var0, I1Ill1ll1IIlIIIllIIlI var1) {
      RenderState.II1Il11l111II11IIl var2 = RenderState.lI1l111I1IIIlll();
      RenderState.lllllll1ll11I();
      RenderState.Il1IIlI1II1lIl11();
      RenderState.IlI1I1llIIlI();
      RenderState.II1Il1ll1I1I11I1IIl1I();
      RenderState.I11ll1111lIl11I(true);
      RenderPipeline var3 = var1.II1Il11l111II11IIl(
         VertexFormats.POSITION_COLOR_TEXTURE_OVERLAY_LIGHT_NORMAL, DrawMode.QUADS, RenderState.IIl1Il11l1l11lllIl1IIl11()
      );
      RenderState.II1Il11l111II11IIl(var2);
      if (var1 == Z) {
         aE = var1.ZN == null;
      }

      l1I1ll1IIl1l1.II1Il11l111II11IIl(var3, var1, () -> {
         int[] var1x = Y.III1I1I11();
         II1Il11l111II11IIl(var1, "iTime", Y.llII1lIll1l());
         II1Il11l111II11IIl(var1, "PrimaryColor", var1x[0]);
         II1Il11l111II11IIl(var1, "SecondaryColor", var1x[1]);
         II1Il11l111II11IIl(var1, "AlphaMul", 1.0F);
         II1Il11l111II11IIl(var1, "FresnelPower", 1.8F);
         II1Il11l111II11IIl(var1, "Freq", Y.llllIIIIIl11lI111I11II1lI());
         II1Il11l111II11IIl(var1, "ColorTransfer", var1 == Z ? 0.0F : 0.75F);
         II1Il11l111II11IIl(var1, "Brightness", Y.brightness.IlIIl1IIl1IlI1IIl1Il1());
         II1Il11l111II11IIl(var1, "MirrorEnabled", 1.0F);
         II1Il11l111II11IIl(var1, GC.getWindow().getFramebufferWidth(), GC.getWindow().getFramebufferHeight());
      }, Y::lllllI1l1IIlIIIl1, Y::isEnabled);
      return lII111IIl1lI1I11lIIlIl1III1I.II1Il11l111II11IIl(var0, var3, null, true, true, true);
   }

   private Chams() {
   }

   private void lll1IIll111() {
      if (GC.world != null && GC.getWindow() != null && GC.getFramebuffer() != null) {
         synchronized (av) {
            long var2 = this.ll1llllI111l1lI1lII();
            if (aA != var2) {
               Chams.II1Il11l111II11IIl var4 = lllIlIIll1I();

               try {
                  int var5 = Math.max(1, GC.getFramebuffer().textureWidth);
                  int var6 = Math.max(1, GC.getFramebuffer().textureHeight);
                  this.lI11II1lI11llI1I1lIIl(Math.max(1, var5 / 2), Math.max(1, var6 / 2));
                  if (ax != null) {
                     IlI1I11I1II111.II1Il11l111II11IIl(GC.getFramebuffer(), ax);
                     if (this.ll1lII11Il111I1IIll1I()) {
                        this.IIIlllII11l11lII();
                     }

                     aA = var2;
                     return;
                  }
               } finally {
                  var4.restore();
               }
            }
         }
      }
   }

   private void lI11II1lI11llI1I1lIIl(int var1, int var2) {
      int var3 = Math.max(1, var1 / 2);
      int var4 = Math.max(1, var2 / 2);
      int var5 = Math.max(1, var1 / 4);
      int var6 = Math.max(1, var2 / 4);
      if (ax == null
         || ay == null
         || az == null
         || ax.textureWidth != var1
         || ax.textureHeight != var2
         || ay.textureWidth != var3
         || ay.textureHeight != var4
         || az.textureWidth != var5
         || az.textureHeight != var6) {
         l1I1IlllIlI(ax);
         l1I1IlllIlI(ay);
         l1I1IlllIlI(az);
         ax = IlI1I11I1II111.II1Il11l111II11IIl("zenith chams copy", var1, var2, false);
         ay = IlI1I11I1II111.II1Il11l111II11IIl("zenith chams blur 1", var3, var4, false);
         az = IlI1I11I1II111.II1Il11l111II11IIl("zenith chams blur 2", var5, var6, false);
         II1Il11l111II11IIl(ax);
         II1Il11l111II11IIl(ay);
         II1Il11l111II11IIl(az);
         aA = Long.MIN_VALUE;
      }
   }

   public void l1I1Il1l111II11I1I11l1IIll1ll(I1Ill1ll1IIlIIIllIIlI var1, String var2, float var3) {
   }

   public boolean IIl1I11I111() {
      return this.I11I11l11lI() && this.IllllI1IlI1();
   }

   public int IIlI1IIllllIIIl(int var1) {
      int var2 = Math.clamp(Math.round(255.0F), 0, 255);
      return var2 << 24 | var1 & 16777215;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private boolean II1I1llIlIIlIlIIl1() {
      return this.lI1I11l1IIIlIlIllI1() && this.colorMode.lI1IlIl1I11II111l11l(2);
   }

   private int[] III1I1I11() {
      if (this.colorMode.lI1IlIl1I11II111l11l(0)) {
         float var4 = (float)(System.currentTimeMillis() % 9000L) / 9000.0F;
         return new int[]{lllIl11lIl1l1l1l1(var4), lllIl11lIl1l1l1l1(var4 + 0.1F)};
      } else if (this.colorMode.lI1IlIl1I11II111l11l(1)) {
         int var3 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(0).II11IllIIll1Ill1llIIlllIlI();
         int var5 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(180).II11IllIIll1Ill1llIIlllIlI();
         return new int[]{var3, var5};
      } else {
         int var1 = this.customColor.IIlI1l1l1Il1();
         int var2 = this.secondColor.isEnabled() ? this.customSecondColor.IIlI1l1l1Il1() : var1;
         return new int[]{var1, var2};
      }
   }

   private void II1lI1Il111IIIlI111IIlI() {
      float var1 = Math.max(0.0F, this.blurStrength.IlIIl1IIl1IlI1IIl1Il1());
      float var2 = Math.max(0.05F, 3.4F) * (0.35F + var1 * 0.08F) * 0.54F;
      this.II1Il11l111II11IIl(aB, ax, ay, var2);
      this.II1Il11l111II11IIl(aB, ay, az, var2);
      this.II1Il11l111II11IIl(aC, az, ay, var2);
      this.II1Il11l111II11IIl(aC, ay, ax, var2);
   }

   public int IlII1lIIlllIlll11IIl11lIl1ll(int var1) {
      int[] var2 = this.III1I1I11();
      int var3 = var2.length > 0 ? var2[0] : var1;
      return this.IIlI1IIllllIIIl(var3);
   }

   private GpuTextureView lllllI1l1IIlIIIl1() {
      synchronized (av) {
         return IlI1I11I1II111.lIIl11l111lIIl1ll(ax);
      }
   }

   private boolean lI1I11l1IIIlIlIllI1() {
      return !this.ll1lII11Il111I1IIll1I();
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         super.onDisable();
         synchronized (av) {
            l1I1IlllIlI(ax);
            l1I1IlllIlI(ay);
            l1I1IlllIlI(az);
            ax = null;
            ay = null;
            az = null;
            aA = Long.MIN_VALUE;
         }

         lIl1Il1Il1lI1llllIII();
      } else {
         throw new IllegalStateException();
      }
   }

   public boolean II1Il11l111II11IIl(LivingEntityRenderState var1) {
      if (!aO) {
         if (this.isEnabled() && GC.player != null && GC.world != null && var1 instanceof PlayerEntityRenderState var2) {
            return GC.world.getEntityById(var2.id) instanceof AbstractClientPlayerEntity var3 ? this.MojangApi(var3) : false;
         } else {
            return false;
         }
      } else {
         return this.isEnabled() && var1 instanceof PlayerEntityRenderState;
      }
   }

   private boolean lll1I1lI1l1Il111() {
      return this.targets.EmoteManager(0);
   }

   private static void II1Il11l111II11IIl(I1Ill1ll1IIlIIIllIIlI var0, String var1, float var2) {
      var0.lI11llll1I11II1(var1).Illll1l1l1Il(var2);
   }

   private void II1Il11l111II11IIl(Illlll1IlII11I1llI1111111 var1, SimpleFramebuffer var2, SimpleFramebuffer var3, float var4) {
      if (var1 != null && var2 != null && var3 != null) {
         var1.IIIl111l1Il111lIlll();
         var1.l1I1IIl111Il1l1l("image", 0);
         var1.lIIl11l111lIIl1ll("offset", var4);
         var1.l1I1IlllIlI("resolution", 1.0F / Math.max(1.0F, var3.textureWidth), 1.0F / Math.max(1.0F, var3.textureHeight));
         RenderState.l1I1IlllIlI(0, IlI1I11I1II111.lIIl11l111lIIl1ll(var2));
         l1I1IlIlI11III1l111IllI11llIll.I1lIIII1III1lIlIl1l(var3);
         l1IIl11l11IIl111lllI.llll11lIIIl1lII();
         RenderState.ll1I1l1IlIl1111l111l1111lIl(0);
         var1.unbind();
      }
   }

   private boolean MojangApi(AbstractClientPlayerEntity var1) {
      if (!var1.isAlive() || var1.isSpectator()) {
         return false;
      } else if (var1 == GC.player) {
         return this.lI11IllI1I11Ill() && GC.options.getPerspective() != Perspective.FIRST_PERSON;
      } else if (!this.lll1I1lI1l1Il111()) {
         return false;
      } else {
         return !this.I1I1I1IIII1l11IIl1() && org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1IIIIl1lII1IlIIIll1().l1I1IlllIlI(var1)
            ? false
            : !AntiBot.I1lI1111lII.isEnabled() || !AntiBot.I1lI1111lII.l1IIl11lI(var1);
      }
   }

   public static Chams.II1Il11l111II11IIl lllIlIIll1I() {
      return Chams.II1Il11l111II11IIl.lI11Il11I();
   }

   private float llII1lIll1l() {
      if (GC.world == null) {
         return 0.0F;
      }

      float var1 = GC.getRenderTickCounter().getTickProgress(false);
      double var2 = (double)(GC.world.getTime() % 100000L) + var1;
      return (float)(var2 * 0.05 * 1.15F);
   }

   public static final class II1Il11l111II11IIl {
      private final RenderState.II1Il11l111II11IIl aQ = RenderState.lI1l111I1IIIlll();
      private static final int __avt = 23070;

      private static Chams.II1Il11l111II11IIl lI11Il11I() {
         if (__avt == 23070) {
            return new Chams.II1Il11l111II11IIl();
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public void restore() {
         if (__avt == 23070) {
            RenderState.II1Il11l111II11IIl(this.aQ);
         } else {
            throw new IllegalStateException();
         }
      }
   }
}
