package org.zenith.client.modules.impl.render;

import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.SourceFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.util.function.Consumer;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import org.lwjgl.opengl.GL20;
import org.zenith.Color;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.RenderState;
import org.zenith.IlI1I11I1II111;
import org.zenith.Module;
import org.zenith.Illlll1IlII11I1llI1111111;
import org.zenith.l1I1IlIlI11III1l111IllI11llIll;
import org.zenith.l1IIl11l11IIl111lllI;
import org.zenith.l1lII1IIl1lllll1II11l11IIl;
import org.zenith.lI1l1l1Il11I1ll;
import org.zenith.lIl1l1l1l1IIIlIl1lI11IlI11l;
import org.zenith.lIl1llIlIlllIl111;

@ModuleInfo(name = "HandFire", category = ModuleCategory.RENDER, description = "module.handfire.description")
public final class HandFire extends Module {
   public static final HandFire fV = new HandFire();
   private static final int fW = 1048576;
   private static final int fX = new Color(255, 255, 255).II11IllIIll1Ill1llIIlllIlI();
   private static final int fY = new Color(24, 12, 36).II11IllIIll1Ill1llIIlllIlI();
   private static final int[] fZ = new int[4];
   private static SimpleFramebuffer ga;
   private static SimpleFramebuffer gb;
   private static SimpleFramebuffer gc;
   private static SimpleFramebuffer gd;
   private static Illlll1IlII11I1llI1111111 ge;
   private static Illlll1IlII11I1llI1111111 gf;
   private static Illlll1IlII11I1llI1111111 gg;
   private static boolean initialized;
   private static boolean gh;
   private static boolean gi;
   private static float gj = 1.0F;
   private static boolean gk;
   private static boolean gl;
   private static boolean gm;
   private static boolean gn;
   private static boolean go;
   private static float gp;
   private static long gq;
   private static BufferAllocator gr;
   private final int[] gs = new int[4];
   private static final float gu = 1.0F;
   private static final float gv = 0.0F;
   private static final float gw = 0.25F;
   private static final float gx = 1.0F;
   private static final float gy = 255.0F;
   private static final int gz = new Color(0, 0, 0).II11IllIIll1Ill1llIIlllIlI();
   private static final int __avt = __aetherealVaultGate();

   private int[] lIlI1IlII1II1ll() {
      if (ShaderHand.jH.l111I1I11lI1II111l()) {
         long var4 = System.currentTimeMillis() / 7L;
         this.gs[0] = l1lll11l1l((var4 + 8L) % 360L, 255);
         this.gs[1] = l1lll11l1l((var4 + 45L) % 360L, 255);
         this.gs[2] = l1lll11l1l((var4 + 120L) % 360L, 255);
         this.gs[3] = l1lll11l1l((var4 + 210L) % 360L, 185);
         return this.gs;
      } else if (ShaderHand.jH.lllI1II1IIIIl1lllII1llI11l11l()) {
         int var3 = ConfigManager(org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(90).II11IllIIll1Ill1llIIlllIlI(), 255);
         this.l1l1I1I1II1Il1l1lI(var3, var3);
         return this.gs;
      } else if (ShaderHand.jH.lI11I11Il1I11Il11IIIl1I()) {
         int var1 = ConfigManager(ShaderHand.jH.lIll1l1llIl1lIl1I(), 255);
         int var2 = ConfigManager(ShaderHand.jH.ll11Il1lI1Il1llI1l1I(), 255);
         this.l1l1I1I1II1Il1l1lI(var1, var2);
         return this.gs;
      } else {
         this.gs[0] = -1;
         this.gs[1] = -1;
         this.gs[2] = -1;
         this.gs[3] = -1;
         return this.gs;
      }
   }

   private static void l1l1l111llIllI111() {
      if (!initialized) {
         try {
            ge = new Illlll1IlII11I1llI1111111("hand", "hand_fire_mask", "smoke");
            gf = new Illlll1IlII11I1llI1111111("hand", "hand_fire_accumulate", "smoke");
            gg = new Illlll1IlII11I1llI1111111("hand", "hand_fire_composite", "smoke");
            initialized = true;
         } catch (Exception var1) {
            if (!gh) {
               System.err.println("Failed to initialize HandFire shaders");
               var1.printStackTrace();
               gh = true;
            }

            initialized = false;
         }
      }
   }

   private void l1l1I1I1II1Il1l1lI(int var1, int var2) {
      this.gs[0] = mix(var1, fX, 0.25F);
      this.gs[1] = var1;
      this.gs[2] = mix(var2, gz, 0.2F);
      this.gs[3] = ConfigManager(mix(var2, fY, 0.58F), 185);
   }

   public static float lIlII1IlIllI() {
      float var0 = gj;
      gj = 1.0F;
      return var0;
   }

   private static void II11llIIIIllllllI() {
      gk = false;
      gl = false;
      gm = false;
      gn = false;
      go = false;
      gj = 1.0F;
      gp = 0.0F;
      gq = 0L;
   }

   private static void ll11111I1IIl1II1llI() {
      RenderState.I11lI1lII1ll1IIlIIllI11l1l111();
      RenderState.I11ll1111lIl11I(false);
      RenderState.III11lIlI();
      ge.IIIl111l1Il111lIlll();
      ge.l1I1IIl111Il1l1l("SourceTex", 0);
      RenderState.l1I1IlllIlI(0, IlI1I11I1II111.lIIl11l111lIIl1ll(ga));
      l1I1IlIlI11III1l111IllI11llIll.I1lIIII1III1lIlIl1l(gb);
      l1IIl11l11IIl111lllI.llll11lIIIl1lII();
      ge.unbind();
      RenderState.ll1I1l1IlIl1111l111l1111lIl(0);
   }

   public void I1I1II111Il1IlII1I1Il() {
      if (this.IlIIl11l1l1lllII1II1II1I111Il() && !lIl1llIlIlllIl111.isActive()) {
         l1l1l111llIllI111();
         if (initialized) {
            HandFire.II1Il11l111II11IIl var1 = HandFire.II1Il11l111II11IIl.IlIIIllll1lII1I1l1IIlI();
            if (var1.gC > 0 && var1.gD > 0) {
               try {
                  Il1lI1l1I1II1I1IIIllI(var1.gC, var1.gD);
                  if (llI1Il1I11l1IlIlI1()) {
                     IllI1l1l1(ga);
                     IllI1l1l1(gb);
                     gk = true;
                     gl = false;
                     gm = false;
                     gn = false;
                     gj = 1.0F;
                     gp = 0.0F;
                     return;
                  }
               } catch (Exception var6) {
                  IllI1l1l1(var6);
                  return;
               } finally {
                  l1I1IlllIlI(var1);
               }
            }
         }
      }
   }

   private float ll11lI1ll1lII11IllI1() {
      return Math.max(0.0F, Math.min(255.0F, 255.0F)) / 255.0F;
   }

   private static int mix(int var0, int var1, float var2) {
      return Color.Ill1lI1l1IlI1ll1llll(var0)
         .IllI1l1l1(Color.Ill1lI1l1IlI1ll1llll(var1), var2)
         .II11IllIIll1Ill1llIIlllIlI();
   }

   private static BufferAllocator I1llIl11I1I1lII11Il1Il1III() {
      if (gr == null) {
         gr = new BufferAllocator(1048576);
      }

      return gr;
   }

   private static boolean lI1IIIl1I1() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return ga != null || gb != null || gc != null || gd != null;
      }
   }

   private static void IllI1l1l1(SimpleFramebuffer var0) {
      if (var0 != null) {
         IlI1I11I1II111.II1Il11l111II11IIl(var0, 0);
      }
   }

   private HandFire() {
   }

   private GpuTextureView lI1l11IlIll1lll() {
      if (!go) {
         IllI1l1l1(gc);
         IllI1l1l1(gd);
         go = true;
      }

      RenderState.I11lI1lII1ll1IIlIIllI11l1l111();
      RenderState.I11ll1111lIl11I(false);
      RenderState.III11lIlI();
      RenderState.II1Il11l111II11IIl(true, true, true, true);
      int[] var1 = this.lIlI1IlII1II1ll();
      gf.IIIl111l1Il111lIlll();
      gf.l1I1IIl111Il1l1l("PreviousTex", 0);
      gf.l1I1IIl111Il1l1l("HandTex", 1);
      gf.l1I1IIl111Il1l1l("MaskTex", 2);
      gf.l1I1IlllIlI("TexelSize", 1.0F / gd.textureWidth, 1.0F / gd.textureHeight);
      gf.lIIl11l111lIIl1ll("Time", llII1lIll1l());
      gf.lIIl11l111lIIl1ll("Decay", 1.0F);
      gf.lIIl11l111lIIl1ll("Intensity", 1.0F);
      gf.lIIl11l111lIIl1ll("Lift", 0.0F);
      gf.lIIl11l111lIIl1ll("Turbulence", 0.25F);
      gf.lIIl11l111lIIl1ll("Alpha", ShaderHand.jH.lIlIIll1lI());
      gf.lIIl11l111lIIl1ll("EmitStrength", gp);
      II1Il11l111II11IIl(gf, "ColorHot", var1[0]);
      II1Il11l111II11IIl(gf, "ColorMid", var1[1]);
      II1Il11l111II11IIl(gf, "ColorEdge", var1[2]);
      II1Il11l111II11IIl(gf, "ColorSmoke", var1[3]);
      RenderState.l1I1IlllIlI(0, IlI1I11I1II111.lIIl11l111lIIl1ll(gc));
      RenderState.l1I1IlllIlI(1, IlI1I11I1II111.lIIl11l111lIIl1ll(ga));
      RenderState.l1I1IlllIlI(2, IlI1I11I1II111.lIIl11l111lIIl1ll(gb));
      l1I1IlIlI11III1l111IllI11llIll.I1lIIII1III1lIlIl1l(gd);
      l1IIl11l11IIl111lllI.llll11lIIIl1lII();
      gf.unbind();
      l1IllI1llII11lllll();
      SimpleFramebuffer var2 = gc;
      gc = gd;
      gd = var2;
      return IlI1I11I1II111.lIIl11l111lIIl1ll(gc);
   }

   private static void llll1l1lII1ll1Il() {
      if (gp <= 0.001F && gq > 0L && System.currentTimeMillis() - gq > 2200L) {
         go = false;
         IllI1l1l1(gc);
         IllI1l1l1(gd);
      }
   }

   public static boolean llIlIIlll111I() {
      return lIl1llIlIlllIl111.isActive();
   }

   private static void l1llIlI111lI1IIl111Il1IlI() {
      if (gr != null) {
         gr.close();
         gr = null;
      }
   }

   private static float llII1lIll1l() {
      return (float)(System.currentTimeMillis() % 100000L) / 1000.0F;
   }

   public void Il1IIl11l1I11ll() {
      if (gk) {
         HandFire.II1Il11l111II11IIl var1 = HandFire.II1Il11l111II11IIl.IlIIIllll1lII1I1l1IIlI();

         try {
            if (ShaderHand.jH.Il11I1Il111ll1lII1lIllII1()) {
               if (gn) {
                  ll11111I1IIl1II1llI();
                  this.lI1l11IlIll1lll();
               }

               llll1l1lII1ll1Il();
            } else if (gl || go) {
               if (gl) {
                  ll11111I1IIl1II1llI();
               }

               GpuTextureView var2 = this.lI1l11IlIll1lll();
               this.II1Il11l111II11IIl(var1, var2);
               llll1l1lII1ll1Il();
            }
         } catch (Exception var6) {
            IllI1l1l1(var6);
         } finally {
            gk = false;
            gl = false;
            gm = false;
            gn = false;
            gj = 1.0F;
            l1I1IlllIlI(var1);
         }
      }
   }

   private static void onDisable(HandFire.II1Il11l111II11IIl var0) {
   }

   private static void III11lllIll1II1I1l() {
      l1lll11l1l(ga);
      l1lll11l1l(gb);
      l1lll11l1l(gc);
      l1lll11l1l(gd);
      ga = null;
      gb = null;
      gc = null;
      gd = null;
      II11llIIIIllllllI();
      l1llIlI111lI1IIl111Il1IlI();
   }

   private static void II1Il11l111II11IIl(Illlll1IlII11I1llI1111111 var0, String var1, int var2) {
      var0.II1Il11l111II11IIl(
         var1,
         l1lII1IIl1lllll1II11l11IIl.I1lIlIIIII11IllIl(var2),
         l1lII1IIl1lllll1II11l11IIl.I1IIl1lllI1111I1ll(var2),
         l1lII1IIl1lllll1II11l11IIl.l1II1lIIlII(var2),
         l1lII1IIl1lllll1II11l11IIl.lIlI1I111IIlI11I1I1l(var2)
      );
   }

   private static boolean llI1Il1I11l1IlIlI1() {
      return ga != null && gb != null && gc != null && gd != null;
   }

   private static int l1lll11l1l(long var0, int var2) {
      float var3 = (float)((var0 % 360L + 360L) % 360L) / 360.0F;
      return Color.CloudAvatarApi(var3, 1.0F, 1.0F).IlI11I1llI1IIlIIIIlII1l1(var2).II11IllIIll1Ill1llIIlllIlI();
   }

   private static void l1I1IlllIlI(HandFire.II1Il11l111II11IIl var0) {
      RenderState.II1Il11l111II11IIl(true, true, true, true);
      RenderState.I11ll1111lIl11I(true);
      RenderState.II1Il1ll1I1I11I1IIl1I();
      RenderState.Il1IIlI1II1lIl11();
      RenderState.III11lIlI();
      RenderState.IIlIlll11I1III1IIlIl111111ll(1.0F, 1.0F, 1.0F, 1.0F);
      GL20.glUseProgram(0);
      lI1l1l1Il11I1ll.IIllI1111llI1lll11I1Ill();
   }

   @Override
   public void onDisable() {
      super.onDisable();
      II11llIIIIllllllI();
      l1llIlI111lI1IIl111Il1IlI();
   }

   private static void Il1lI1l1I1II1I1IIIllI(int var0, int var1) {
      if (ga == null
         || gb == null
         || gc == null
         || gd == null
         || ga.textureWidth != var0
         || ga.textureHeight != var1
         || gb.textureWidth != var0
         || gb.textureHeight != var1
         || gc.textureWidth != var0
         || gc.textureHeight != var1
         || gd.textureWidth != var0
         || gd.textureHeight != var1) {
         l1lll11l1l(ga);
         l1lll11l1l(gb);
         l1lll11l1l(gc);
         l1lll11l1l(gd);
         ga = IlI1I11I1II111.II1Il11l111II11IIl("zenith handfire", var0, var1, true);
         gb = IlI1I11I1II111.II1Il11l111II11IIl("zenith handfire", var0, var1, false);
         gc = IlI1I11I1II111.II1Il11l111II11IIl("zenith handfire", var0, var1, false);
         gd = IlI1I11I1II111.II1Il11l111II11IIl("zenith handfire", var0, var1, false);
         II1Il11l111II11IIl(ga);
         II1Il11l111II11IIl(gb);
         II1Il11l111II11IIl(gc);
         II1Il11l111II11IIl(gd);
         go = false;
      }
   }

   private static int ConfigManager(int var0, int var1) {
      return Color.Ill1lI1l1IlI1ll1llll(var0).IlI11I1llI1IIlIIIIlII1l1(var1).II11IllIIll1Ill1llIIlllIlI();
   }

   private static void IllI1l1l1(Exception var0) {
      if (!gi) {
         System.err.println("HandFire render failed");
         var0.printStackTrace();
         gi = true;
      }
   }

   private static void l1IllI1llII11lllll() {
      RenderState.ll1I1l1IlIl1111l111l1111lIl(0);
      RenderState.ll1I1l1IlIl1111l111l1111lIl(1);
      RenderState.ll1I1l1IlIl1111l111l1111lIl(2);
   }

   public boolean IlIIl11l1l1lllII1II1II1I111Il() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (!ShaderHand.jH.II1lll1lIIIIlll11l111IlI11II11()) {
         if ((lI1IIIl1I1() || gr != null) && GC.isOnThread()) {
            III11lllIll1II1I1l();
         }

         return false;
      } else {
         return GC.player != null && GC.world != null && GC.getWindow() != null;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void II1Il11l111II11IIl(
      AbstractClientPlayerEntity var1,
      float var2,
      float var3,
      Hand var4,
      float var5,
      ItemStack var6,
      float var7,
      MatrixStack var8,
      OrderedRenderCommandQueue var9,
      int var10,
      Consumer<OrderedRenderCommandQueue> var11
   ) {
      if (this.IlIIl11l1l1lllII1II1II1I111Il() && !lIl1llIlIlllIl111.isActive()) {
         if (!gk) {
            this.I1I1II111Il1IlII1I1Il();
         }

         l1l1l111llIllI111();
         if (initialized && gk) {
            HandFire.II1Il11l111II11IIl var12 = HandFire.II1Il11l111II11IIl.IlIIIllll1lII1I1l1IIlI();
            if (var12.gC > 0 && var12.gD > 0) {
               float var13 = this.ll11lI1ll1lII11IllI1();
               gj = var13;
               gp = Math.max(gp, 1.0F);

               try {
                  RenderState.II1Il11l111II11IIl(true, true, true, true);
                  RenderState.I11ll1111lIl11I(true);
                  RenderState.II1Il1ll1I1I11I1IIl1I();
                  lIl1llIlIlllIl111.begin_R1();
                  BufferAllocator var14 = I1llIl11I1I1lII11Il1Il1III();

                  try {
                     Immediate var15 = VertexConsumerProvider.immediate(var14);
                     GpuTextureView var16 = RenderSystem.outputColorTextureOverride;
                     GpuTextureView var17 = RenderSystem.outputDepthTextureOverride;
                     RenderSystem.outputColorTextureOverride = ga.getColorAttachmentView();
                     RenderSystem.outputDepthTextureOverride = ga.getDepthAttachmentView();

                     try {
                        lIl1l1l1l1IIIlIl1lI11IlI11l.II1Il11l111II11IIl(var15, var11::accept);
                     } finally {
                        RenderSystem.outputColorTextureOverride = var16;
                        RenderSystem.outputDepthTextureOverride = var17;
                     }

                     gl = true;
                     gq = System.currentTimeMillis();
                  } finally {
                     var14.reset();
                     lIl1llIlIlllIl111.end();
                  }

                  if (ShaderHand.jH.Il11I1Il111ll1lII1lIllII1()) {
                     if (gm) {
                        gn = true;
                     } else {
                        ll11111I1IIl1II1llI();
                        GpuTextureView var37 = this.lI1l11IlIll1lll();
                        this.II1Il11l111II11IIl(var12, var37);
                        gm = true;
                        l1I1IlllIlI(var12);
                     }
                  }

                  if (var13 > 0.0F) {
                     II1Il11l111II11IIl(var12);
                     var11.accept(var9);
                  }
               } catch (Exception var35) {
                  II1Il11l111II11IIl(var12);
                  if (var13 > 0.0F) {
                     gj = var13;
                     var11.accept(var9);
                  }

                  IllI1l1l1(var35);
               } finally {
                  lIl1llIlIlllIl111.end();
                  l1I1IlllIlI(var12);
               }
            } else {
               var11.accept(var9);
            }
         } else {
            var11.accept(var9);
         }
      } else {
         var11.accept(var9);
      }
   }

   private static void II1Il11l111II11IIl(HandFire.II1Il11l111II11IIl var0) {
      l1I1IlIlI11III1l111IllI11llIll.I1lIIII1III1lIlIl1l(null);
   }

   private static void l1lll11l1l(SimpleFramebuffer var0) {
      if (var0 != null) {
         var0.delete();
      }
   }

   private static void II1Il11l111II11IIl(SimpleFramebuffer var0) {
      if (var0 != null) {
      }
   }

   private void II1Il11l111II11IIl(HandFire.II1Il11l111II11IIl var1, GpuTextureView var2) {
      II1Il11l111II11IIl(var1);
      RenderState.I11lI1lII1ll1IIlIIllI11l1l111();
      RenderState.I11ll1111lIl11I(false);
      RenderState.lllllll1ll11I();
      RenderState.II1Il11l111II11IIl(SourceFactor.SRC_ALPHA, DestFactor.ONE_MINUS_CONSTANT_ALPHA);
      gg.IIIl111l1Il111lIlll();
      gg.l1I1IIl111Il1l1l("FireTex", 0);
      gg.l1I1IIl111Il1l1l("HandTex", 1);
      gg.l1I1IIl111Il1l1l("MaskTex", 2);
      gg.l1I1IlllIlI("TexelSize", 1.0F / var1.gC, 1.0F / var1.gD);
      gg.lIIl11l111lIIl1ll("Time", llII1lIll1l());
      gg.lIIl11l111lIIl1ll("Intensity", 1.0F);
      gg.lIIl11l111lIIl1ll("Alpha", ShaderHand.jH.lIlIIll1lI());
      int[] var3 = this.lIlI1IlII1II1ll();
      II1Il11l111II11IIl(gg, "ColorHot", var3[0]);
      II1Il11l111II11IIl(gg, "ColorMid", var3[1]);
      II1Il11l111II11IIl(gg, "ColorEdge", var3[2]);
      RenderState.l1I1IlllIlI(0, var2);
      RenderState.l1I1IlllIlI(1, IlI1I11I1II111.lIIl11l111lIIl1ll(ga));
      RenderState.l1I1IlllIlI(2, IlI1I11I1II111.lIIl11l111lIIl1ll(gb));
      l1IIl11l11IIl111lllI.llll11lIIIl1lII();
      gg.unbind();
      l1IllI1llII11lllll();
   }

   public static final class II1Il11l111II11IIl {
      private final int gA;
      private final int gB;
      private final int gC;
      private final int gD;
      private static final int __avt = 23070;

      public int height() {
         return this.gD;
      }

      public int IlIl1lll1Il11I1Illll1IIl() {
         return this.gA;
      }

      void restore() {
         if (__avt != 23070) {
            throw new IllegalStateException();
         }
      }

      static HandFire.II1Il11l111II11IIl IlIIIllll1lII1I1l1IIlI() {
         if (__avt == 23070) {
            Framebuffer var0 = IlI1I11I1II111.llI11lIII11Ill1I1lI11();
            return new HandFire.II1Il11l111II11IIl(0, 0, var0.textureWidth, var0.textureHeight);
         } else {
            throw new IllegalStateException();
         }
      }

      private II1Il11l111II11IIl(int var1, int var2, int var3, int var4) {
         this.gA = var1;
         this.gB = var2;
         this.gC = var3;
         this.gD = var4;
      }

      public int I11IIll1l1I1I1Il1I1() {
         return this.gB;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public int width() {
         return this.gC;
      }
   }
}
