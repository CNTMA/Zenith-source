package org.zenith;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.SourceFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.lang.runtime.ObjectMethods;
import java.util.Arrays;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;

public final class RenderState {
   private static boolean Xz;
   private static SourceFactor XA = SourceFactor.SRC_ALPHA;
   private static DestFactor XB = DestFactor.ONE_MINUS_SRC_ALPHA;
   private static SourceFactor XC = SourceFactor.ONE;
   private static DestFactor XD = DestFactor.ZERO;
   private static boolean XE = true;
   private static DepthTestFunction XF = DepthTestFunction.LEQUAL_DEPTH_TEST;
   private static boolean XG = true;
   private static boolean XH;
   private static float XI = 1.0F;
   private static float XJ = 1.0F;
   private static float XK = 1.0F;
   private static float alpha = 1.0F;
   private static final GpuTextureView[] XL = new GpuTextureView[8];
   private static final FilterMode[] XM = new FilterMode[8];
   @Nullable
   private static String XN;
   private static float XO = 1.0F;
   private static boolean XP = true;
   private static boolean XQ = true;
   private static final int __avt = __aetherealVaultGate();

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static void l1IlIl1lIlll11IIlI11I1() {
      Arrays.fill(XL, null);
      Arrays.fill(XM, null);
   }

   public static void II1Il11l111II11IIl(DepthTestFunction var0) {
      XF = var0;
      XH = var0 != DepthTestFunction.NO_DEPTH_TEST;
   }

   public static void Il1IIlI1II1lIl11() {
      II1Il11l111II11IIl(SourceFactor.SRC_ALPHA, DestFactor.ONE_MINUS_SRC_ALPHA, SourceFactor.ONE, DestFactor.ZERO);
   }

   public static void ll1I1l1IlIl1111l111l1111lIl(int var0) {
      II1Il11l111II11IIl(var0, (GpuTextureView)null);
   }

   public static void I11lllI1IIl() {
      RenderSystem.disableScissorForRenderTypeDraws();
   }

   public static void II1Il11l111II11IIl(int var0, @Nullable Identifier var1) {
      II1Il11l111II11IIl(var0, I111lIIlI1I1IIIl.l11II1IIl1IIlIll1IIl(var1), I111lIIlI1I1IIIl.IIl1IlII1III1IIl1IIl(var1));
   }

   public static float[] lIllIl1lIIlII1lII() {
      return new float[]{XI, XJ, XK, alpha};
   }

   public static void IIlIlll11I1III1IIlIl111111ll(float var0, float var1, float var2, float var3) {
      XI = var0;
      XJ = var1;
      XK = var2;
      alpha = var3;
   }

   public static float I1lll1IIII11IllllIlll() {
      return XI;
   }

   public static boolean Illl1II1llI11IIl() {
      return XP;
   }

   static void l1lIlIlIl1I1II1l11lI1I111I1I1I() {
      XN = null;
   }

   public static void lllllll1ll11I() {
      if (__avt == 23070) {
         Xz = true;
      } else {
         throw new IllegalStateException();
      }
   }

   public static RenderState.II1Il11l111II11IIl lI1l111I1IIIlll() {
      return new RenderState.II1Il11l111II11IIl(IIl1Il11l1l11lllIl1IIl11(), XH, lIllIl1lIIlII1lII(), (GpuTextureView[])XL.clone(), (FilterMode[])XM.clone());
   }

   public static void Il11l1Il11(String var0) {
      XN = var0;
   }

   public static void II1Il11l111II11IIl(int var0, @Nullable GpuTextureView var1) {
      II1Il11l111II11IIl(var0, var1, FilterMode.NEAREST);
   }

   public static void II1Il11l111II11IIl(boolean var0, boolean var1, boolean var2, boolean var3) {
      XP = var0 || var1 || var2;
      XQ = var3;
   }

   private RenderState() {
   }

   public static void l11I11IIlIlI(float var0) {
      XO = var0;
   }

   public static void I1l11lllI1IIlI1IIIIl1llIIIll() {
      XH = false;
   }

   public static boolean I1I1Il1III1IlI1ll1IlIIl() {
      return XQ;
   }

   public static GpuSampler l111l1Illl1III111(int var0) {
      FilterMode var1 = Ill111l1IIIll1ll1IllI(var0);
      AddressMode var2 = I111lIIlI1I1IIIl.II1Il11l111II11IIl(III11l1l1Il111lII1I1IIl(var0));
      return RenderSystem.getSamplerCache().get(var2, var2, var1, var1, false);
   }

   public static FilterMode Ill111l1IIIll1ll1IllI(int var0) {
      FilterMode var1 = var0 >= 0 && var0 < XM.length ? XM[var0] : null;
      return var1 != null ? var1 : FilterMode.NEAREST;
   }

   public static void IlI1I1llIIlI() {
      XE = false;
   }

   public static void Animation(int var0, int var1, int var2, int var3) {
      RenderSystem.enableScissorForRenderTypeDraws(var0, var1, var2, var3);
   }

   public static void lIllllll1I11IIIlllI11Il11l1() {
      XE = true;
   }

   public static void II1Il11l111II11IIl(SourceFactor var0, DestFactor var1, SourceFactor var2, DestFactor var3) {
      XA = var0;
      XB = var1;
      XC = var2;
      XD = var3;
   }

   public static void l1I1IlllIlI(int var0, @Nullable GpuTextureView var1) {
      II1Il11l111II11IIl(var0, var1, FilterMode.LINEAR);
   }

   public static void ll1lII1l1I1IlIl1II1(int var0, int var1) {
      II1Il11l111II11IIl(var0, (GpuTextureView)null);
   }

   public static float IIllIII1I1I11I() {
      return XJ;
   }

   public static float l1I1IlIIIIIIlI1II1I1l1l1lI1l() {
      return XO;
   }

   public static void II1Il11l111II11IIl(RenderState.II1Il11l111II11IIl var0) {
      l1I1IlllIlI(var0.II11llIllIIll1111111lII1l1Il());
      XH = var0.IIIl11ll1IIll11lllI11IlI11();
      IIlIlll11I1III1IIlIl111111ll(var0.l1llll1lIlI1()[0], var0.l1llll1lIlI1()[1], var0.l1llll1lIlI1()[2], var0.l1llll1lIlI1()[3]);
      System.arraycopy(var0.I1IIIl1lI1llIlIIll1I1lI(), 0, XL, 0, XL.length);
      System.arraycopy(var0.l1l1Il111(), 0, XM, 0, XM.length);
   }

   static String IIIIIl1l() {
      return null;
   }

   public static void II1Il11l111II11IIl(SourceFactor var0, DestFactor var1) {
      II1Il11l111II11IIl(var0, var1, var0, var1);
   }

   public static float II111llI1ll1Ill1Ill1ll1() {
      return XK;
   }

   public static void II1Il11l111II11IIl(int var0, @Nullable AbstractTexture var1) {
      II1Il11l111II11IIl(var0, I111lIIlI1I1IIIl.l1I1IlllIlI(var1));
   }

   public static void l1I1IlllIlI(RenderState.l1I1IlllIlI var0) {
      Xz = var0.l1l11II1ll111I11I1lIl1I11();
      XA = var0.llIl1lIl11I11I1Il1lIII();
      XB = var0.IlIl1II1II();
      XC = var0.IIII1l11l11ll();
      XD = var0.lllll1lIl1II11lI1lIIlIlII();
      XE = var0.lll11l11I11llIII1lllI1l111lll();
      XF = var0.I1IIlIl11II1ll11();
      XG = var0.llII111IIII1l1lII1l1IllI1Ill1();
   }

   @Nullable
   public static GpuTextureView III11l1l1Il111lII1I1IIl(int var0) {
      return var0 >= 0 && var0 < XL.length ? XL[var0] : null;
   }

   public static boolean IIIl11ll1IIll11lllI11IlI11() {
      return XH;
   }

   public static void III11lIlI() {
      if (__avt == 23070) {
         Xz = false;
      } else {
         throw new IllegalStateException();
      }
   }

   public static boolean l1lIlI1II11I() {
      return XI == 1.0F && XJ == 1.0F && XK == 1.0F && alpha == 1.0F;
   }

   public static void I11lI1lII1ll1IIlIIllI11l1l111() {
      XF = DepthTestFunction.NO_DEPTH_TEST;
      XH = false;
   }

   public static void reset() {
      XH = false;
      Xz = false;
      XE = true;
      XF = DepthTestFunction.LEQUAL_DEPTH_TEST;
      XG = true;
      Il1IIlI1II1lIl11();
      lIIlllIlll1I1l11I1I1I1lllI();
      l1IlIl1lIlll11IIlI11I1();
   }

   public static float IllllIIllI111l1lI111IIllI() {
      return alpha;
   }

   public static String I1I1Il1III1IlI1ll1IlIIl_R1() {
      return null;
   }

   @Nullable
   public static String ll111Il1Il() {
      return XN;
   }

   public static void II1Il11l111II11IIl(int var0, @Nullable GpuTextureView var1, FilterMode var2) {
      if (var0 >= 0 && var0 < XL.length) {
         XL[var0] = var1;
         XM[var0] = var2;
      }
   }

   public static RenderState.l1I1IlllIlI IIl1Il11l1l11lllIl1IIl11() {
      return new RenderState.l1I1IlllIlI(Xz, XA, XB, XC, XD, XE, XF, XG);
   }

   public static void lIIlllIlll1I1l11I1I1I1lllI() {
      IIlIlll11I1III1IIlIl111111ll(1.0F, 1.0F, 1.0F, 1.0F);
   }

   public static void II1Il1ll1I1I11I1IIl1I() {
      XF = DepthTestFunction.LEQUAL_DEPTH_TEST;
      XH = true;
   }

   public static void I11ll1111lIl11I(boolean var0) {
      XG = var0;
   }

   public static final class II1Il11l111II11IIl {
      private final RenderState.l1I1IlllIlI XR;
      private final boolean XS;
      private final float[] XT;
      private final GpuTextureView[] XU;
      private final FilterMode[] XV;
      private static final int __avt = 23070;

      public II1Il11l111II11IIl(RenderState.l1I1IlllIlI var1, boolean var2, float[] var3, GpuTextureView[] var4, FilterMode[] var5) {
         this.XR = var1;
         this.XS = var2;
         this.XT = var3;
         this.XU = var4;
         this.XV = var5;
      }

      public GpuTextureView[] I1IIIl1lI1llIlIIll1I1lI() {
         return this.XU;
      }

      public float[] l1llll1lIlI1() {
         return this.XT;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.XR, this.XS, this.XT, this.XU, this.XV);
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public boolean IIIl11ll1IIll11lllI11IlI11() {
         return this.XS;
      }

      public FilterMode[] l1l1Il111() {
         return this.XV;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "state=" + this.XR + ", " + "depthRequested=" + this.XS + ", " + "color=" + this.XT + ", " + "textures=" + this.XU + ", " + "filters=" + this.XV + "]";
      }

      public RenderState.l1I1IlllIlI II11llIllIIll1111111lII1l1Il() {
         return this.XR;
      }
   }

   public static final class l1I1IlllIlI {
      private final boolean XW;
      private final SourceFactor XZ;
      private final DestFactor Ya;
      private final SourceFactor Yb;
      private final DestFactor Yc;
      private final boolean Yd;
      private final DepthTestFunction Ye;
      private final boolean Yf;
      private static final int __avt = 23070;

      public boolean l1l11II1ll111I11I1lIl1I11() {
         return this.XW;
      }

      public RenderState.l1I1IlllIlI l1lI1III1I1l11I11111IIlll() {
         return new RenderState.l1I1IlllIlI(this.XW, this.XZ, this.Ya, this.Yb, this.Yc, false, this.Ye, this.Yf);
      }

      public l1I1IlllIlI(
         boolean var1, SourceFactor var2, DestFactor var3, SourceFactor var4, DestFactor var5, boolean var6, DepthTestFunction var7, boolean var8
      ) {
         this.XW = var1;
         this.XZ = var2;
         this.Ya = var3;
         this.Yb = var4;
         this.Yc = var5;
         this.Yd = var6;
         this.Ye = var7;
         this.Yf = var8;
      }

      public SourceFactor IIII1l11l11ll() {
         return this.Yb;
      }

      public DepthTestFunction I1IIlIl11II1ll11() {
         return this.Ye;
      }

      public BlendFunction ll11II11I1() {
         if (__avt == 23070) {
            return this.XW ? new BlendFunction(this.XZ, this.Ya, this.Yb, this.Yc) : null;
         } else {
            throw new IllegalStateException();
         }
      }

      public DestFactor IlIl1II1II() {
         return this.Ya;
      }

      public RenderState.l1I1IlllIlI llIlIl111Illll11Ill() {
         if (__avt == 23070) {
            return new RenderState.l1I1IlllIlI(this.XW, this.XZ, this.Ya, this.Yb, this.Yc, false, DepthTestFunction.NO_DEPTH_TEST, false);
         } else {
            throw new IllegalStateException();
         }
      }

      public DestFactor lllll1lIl1II11lI1lIIlIlII() {
         return this.Yc;
      }

      public SourceFactor llIl1lIl11I11I1Il1lIII() {
         return this.XZ;
      }

      public boolean llII111IIII1l1lII1l1IllI1Ill1() {
         return this.Yf;
      }

      public boolean lll11l11I11llIII1lllI1l111lll() {
         return this.Yd;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
