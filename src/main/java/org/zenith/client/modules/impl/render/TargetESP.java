package org.zenith.client.modules.impl.render;

import com.darkmagician6.eventapi.EventTarget;
import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.SourceFactor;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.Random;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.zenith.Color;
import org.zenith.I111lIIlI1I1IIIl;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.RenderState;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.NumberSetting;
import org.zenith.Animation;
import org.zenith.Ill111IlI11l;
import org.zenith.Module;
import org.zenith.l11llIIll11l11I1IIllIll1;
import org.zenith.l1I1IlIlI11III1l111IllI11llIll;
import org.zenith.l1l1IIlI11l11I1l1l;
import org.zenith.l1lII1IIl1lllll1II11l11IIl;
import org.zenith.BooleanSetting;
import org.zenith.lI1IlllIll;
import org.zenith.lIlIIlI1IlllI11;
import org.zenith.ModeSetting;
import org.zenith.Render3DEvent;
import org.zenith.base.font.SvgIcon;
import org.zenith.client.modules.impl.combat.AimAssist;
import org.zenith.client.modules.impl.combat.Aura;
import org.zenith.client.screens.esp.ModulePreviewStage;

@ModuleInfo(name = "TargetESP", category = ModuleCategory.RENDER, llIIl1lllllII = true, description = "module.targetesp.description")
public class TargetESP extends Module {
   public static final TargetESP kB = new TargetESP();
   private static final Identifier[] kC = I1lII1l11IIIlI("vortex");
   private static final Identifier[] kD = I1lII1l11IIIlI("brackets");
   private static final int kE = 3;
   private static final float kF = 22.0F;
   private static final float kG = (float) (Math.PI / 180.0);
   private static final long kH = 250L;
   private static final float kI = 220.0F;
   private static final long kJ = 100L;
   private final ModeSetting mode = new ModeSetting("module.targetESP.mode", "module.targetESP.mode.desc");
   private final ModeSetting.II1Il11l111II11IIl kL = new ModeSetting.II1Il11l111II11IIl(this.mode, "module.targetESP.texture.vortex")
      .IIllI1lIlI11II1IllI();
   private final ModeSetting.II1Il11l111II11IIl kM = new ModeSetting.II1Il11l111II11IIl(this.mode, "module.targetESP.texture.brackets");
   private final ModeSetting.II1Il11l111II11IIl kN = new ModeSetting.II1Il11l111II11IIl(this.mode, "module.targetESP.hearts");
   private final ModeSetting.II1Il11l111II11IIl kO = new ModeSetting.II1Il11l111II11IIl(this.mode, "module.targetESP.atom");
   private final ModeSetting.II1Il11l111II11IIl kP = new ModeSetting.II1Il11l111II11IIl(this.mode, "module.targetESP.helix");
   private final ModeSetting.II1Il11l111II11IIl kQ = new ModeSetting.II1Il11l111II11IIl(this.mode, "module.targetESP.saturn");
   private final ModeSetting.II1Il11l111II11IIl kR = new ModeSetting.II1Il11l111II11IIl(this.mode, "module.targetESP.stars");
   private final NumberSetting size = new NumberSetting("module.targetESP.size", 1.2F, 0.3F, 3.0F, 0.05F, "module.targetESP.size.desc", "x");
   private final NumberSetting speed = new NumberSetting("module.targetESP.speed", 1.0F, 0.0F, 4.0F, 0.05F, "module.targetESP.speed.desc", "x");
   private final BooleanSetting red = new BooleanSetting("module.targetESP.red", "module.targetESP.red.description", true);
   private final Animation kV = new Animation(250L, Ill111IlI11l.ClientTickEvent);
   private final Random kW = new Random();
   private final float[] kX = new float[3];
   private final float[] kY = new float[3];
   private final float[] kZ = new float[3];
   private final float[] la = new float[3];
   private final float[] lc = new float[3];
   private final float[] ld = new float[3];
   private final int[] le = new int[3];
   private final int[] lf = new int[3];
   private final Matrix4f lg = new Matrix4f();
   private final lI1IlllIll lh = new lI1IlllIll();
   private final int[] li = new int[4];
   private float lj;
   private long lk;
   private LivingEntity IllIlllII1II1111Ill1l1I;
   private long ll;
   private boolean lm;
   private long ln;
   private boolean lo;
   private double lq;
   private double lr;
   private double lt;
   private float lu;
   private float lv;
   private long lw;
   private double lx;
   private double ly;
   private double lz;
   private float lA;
   private float lB;
   private static final int __avt = __aetherealVaultGate();

   private void IIl1IlII1III1IIl1IIl(Render3DEvent var1) {
      Camera var2 = GC.getEntityRenderDispatcher().camera;
      Vec3d var3 = var2.getCameraPos();
      Vec3d var4 = lIlIIlI1IlllI11.StoreManager(this.IllIlllII1II1111Ill1l1I);
      Box var5 = this.IllIlllII1II1111Ill1l1I.getBoundingBox();
      float var6 = (float)Math.max(var5.getLengthX(), var5.getLengthZ());
      float var7 = (float)var5.getLengthY();
      double var8 = var4.x;
      double var10 = var4.y;
      double var12 = var4.z;
      float var14 = var6;
      float var15 = var7;
      if (this.lw != 0L) {
         float var16 = Math.min(1.0F, (float)(System.currentTimeMillis() - this.lw) / 220.0F);
         float var17 = 1.0F - (1.0F - var16) * (1.0F - var16) * (1.0F - var16);
         var8 = MathHelper.lerp(var17, this.lx, var4.x);
         var10 = MathHelper.lerp(var17, this.ly, var4.y);
         var12 = MathHelper.lerp(var17, this.lz, var4.z);
         var14 = MathHelper.lerp(var17, this.lA, var6);
         var15 = MathHelper.lerp(var17, this.lB, var7);
         if (var16 >= 1.0F) {
            this.lw = 0L;
         }
      }

      this.lo = true;
      this.lq = var8;
      this.lr = var10;
      this.lt = var12;
      this.lu = var14;
      this.lv = var15;
      double var38 = var8 - var3.x;
      double var18 = var10 - var3.y;
      double var20 = var12 - var3.z;
      float var22 = this.IllIlllII1II1111Ill1l1I.hurtTime > 0 ? (this.IllIlllII1II1111Ill1l1I.hurtTime - l1l1IIlI11l11I1l1l.getTickDelta()) / 10.0F : 0.0F;
      float var23 = AttackEntityEvent(MathHelper.clamp(var22, 0.0F, 1.0F));
      float var24 = this.red.isEnabled() ? var23 : 0.0F;
      double var25 = Math.sqrt(var38 * var38 + (var18 + var15 * 0.5) * (var18 + var15 * 0.5) + var20 * var20);
      double var27 = 2.0 * Math.tan(Math.toRadians(((Integer)GC.options.getFov().getValue()).intValue()) / 2.0);
      float var29 = (float)(GC.getWindow().getFramebufferHeight() / var27 / Math.max(0.5, var25));
      Matrix4f var30 = var1.IIlIIl1I111lIl11l().peek().getPositionMatrix();
      float var31 = var2.getYaw() * (float) (Math.PI / 180.0);
      float var32 = var2.getPitch() * (float) (Math.PI / 180.0);
      boolean var33 = this.I111II1lll1l11ll1();
      float var34 = this.kV.I1IlII1l1l1lll();
      int var35 = this.lI1111I111I1l11lIIII1III();
      if (var35 >= 0) {
         this.lh
            .II1Il11l111II11IIl(
               var35,
               var30,
               var38,
               var18,
               var20,
               var14,
               var15,
               this.lj,
               this.lll1IIll1Il1lIIIIIllI11I1l1l1(var24),
               var34,
               var23,
               this.size.IlIIl1IIl1IlI1IIl1Il1() / 1.2F,
               var31,
               var32,
               var33,
               var29
            );
      } else {
         Color var36 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(90);
         if (var24 > 0.0F) {
            var36 = var36.IllI1l1l1(Color.Sd, var24);
         }

         float var37 = var14 * 5.0F * this.size.IlIIl1IIl1IlI1IIl1Il1() * l1l1I1I1II1Il1l1lI(var34, var23);
         this.l1lll11l1l(this.lj, l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(var36.II11IllIIll1Ill1llIIlllIlI(), var34));
         RenderState.lllllll1ll11I();
         if (var33) {
            RenderState.II1Il1ll1I1I11I1IIl1I();
         } else {
            RenderState.I11lI1lII1ll1IIlIIllI11l1l111();
         }

         RenderState.I11ll1111lIl11I(false);
         RenderState.IlI1I1llIIlI();
         this.II1Il11l111II11IIl(var30, var38, var18, var20, var37 * 0.5F, PreRenderTickEvent(var15), this.l1llIlll1IIIIll11l1l11lII(var37 * var29));
         RenderState.I11ll1111lIl11I(true);
         RenderState.II1Il1ll1I1I11I1IIl1I();
         RenderState.lIllllll1I11IIIlllI11Il11l1();
         RenderState.III11lIlI();
         RenderState.Il1IIlI1II1lIl11();
      }
   }

   private void lIl11llllI1II() {
      long var1 = System.nanoTime();
      if (this.lk != 0L) {
         float var3 = Math.min(0.1F, (float)(var1 - this.lk) / 1.0E9F);
         this.lj = this.lj + var3 * this.speed.IlIIl1IIl1IlI1IIl1Il1();
      }

      this.lk = var1;
   }

   private void II1Il11l111II11IIl(
      Matrix4f var1, BufferBuilder var2, double var3, double var5, double var7, float var9, float var10, float var11, float var12, int var13
   ) {
      this.lg
         .set(var1)
         .translate((float)var3, (float)(var5 + var10), (float)var7)
         .rotateY((90.0F + var11) * (float) (Math.PI / 180.0))
         .rotateX(var12 * (float) (Math.PI / 180.0));
      var2.vertex(this.lg, -var9, 0.0F, -var9).texture(0.0F, 0.0F).color(var13);
      var2.vertex(this.lg, -var9, 0.0F, var9).texture(0.0F, 1.0F).color(var13);
      var2.vertex(this.lg, var9, 0.0F, var9).texture(1.0F, 1.0F).color(var13);
      var2.vertex(this.lg, var9, 0.0F, -var9).texture(1.0F, 0.0F).color(var13);
   }

   private static float AttackEntityEvent(float var0) {
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   private TargetESP() {
      this.IIIIIl1l1l1II();
   }

   private static Identifier[] I1lII1l11IIIlI(String var0) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      Identifier[] var1 = new Identifier[3];
      int[] var2 = new int[]{768, 384, 192};

      for (int var3 = 0; var3 < var2.length; var3++) {
         var1[var3] = II1Il11l111II11IIl.II1Il11l111II11IIl("visuals/targetesp/" + var0 + "_" + var2[var3] + ".png");
         I111lIIlI1I1IIIl.smooth(var1[var3]);
      }

      return var1;
   }

   @EventTarget
   public void onRender3D(Render3DEvent var1) {
      LivingEntity var2 = Aura.lIII11IlIIIlIIl1llllI11I.l1IlI11ll1l11II11() == null
         ? AimAssist.Ill1II11IIlI1I1I1l.l1IlI11ll1l11II11()
         : Aura.lIII11IlIIIlIIl1llllI11I.l1IlI11ll1l11II11();
      if (var2 != null && (!var2.isAlive() || var2.isRemoved())) {
         var2 = null;
      }

      this.l11II1IIl1IIlIll1IIl(var2);
      this.lIl11llllI1II();
      if (GC.player != null && GC.world != null && this.IllIlllII1II1111Ill1l1I != null && !(this.kV.I1IlII1l1l1lll() <= 0.01F)) {
         this.IIl1IlII1III1IIl1IIl(var1);
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private Identifier l1llIlll1IIIIll11l1l11lII(float var1) {
      Identifier[] var2 = this.kM.isSelected() ? kD : kC;
      if (var1 > 420.0F) {
         return var2[0];
      } else {
         return var1 > 200.0F ? var2[1] : var2[2];
      }
   }

   private int[] lll1IIll1Il1lIIIIIllI11I1l1l1(float var1) {
      for (int var2 = 0; var2 < this.li.length; var2++) {
         Color var3 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(var2 * 90);
         if (var1 > 0.0F) {
            var3 = var3.IllI1l1l1(Color.Sd, var1);
         }

         this.li[var2] = var3.II11IllIIll1Ill1llIIlllIlI();
      }

      return this.li;
   }

   private SvgIcon l1llIlll1IIIIll11l1l11lII() {
      return null;
   }

   @Override
   public ModulePreviewStage.Kind previewKind_R1() {
      if (__avt == 23070) {
         return ModulePreviewStage.Kind.TARGET;
      } else {
         throw new IllegalStateException();
      }
   }

   private void l11II1IIl1IIlIll1IIl(LivingEntity var1) {
      long var2 = System.currentTimeMillis();
      if (var1 != null) {
         this.ln = var2;
      } else if (this.IllIlllII1II1111Ill1l1I != null
         && this.IllIlllII1II1111Ill1l1I.isAlive()
         && !this.IllIlllII1II1111Ill1l1I.isRemoved()
         && var2 - this.ln < 250L) {
         var1 = this.IllIlllII1II1111Ill1l1I;
      }

      if (var1 == null) {
         this.kV.II1Il11l111II11IIl(0.0F);
         if (this.kV.I1IlII1l1l1lll() <= 0.01F) {
            this.IllIlllII1II1111Ill1l1I = null;
            this.lo = false;
            this.lw = 0L;
            this.ll = 0L;
         }
      } else {
         if (var1 != this.IllIlllII1II1111Ill1l1I) {
            if (this.IllIlllII1II1111Ill1l1I != null && this.lo && this.kV.I1IlII1l1l1lll() > 0.05F) {
               this.lw = var2;
               this.lx = this.lq;
               this.ly = this.lr;
               this.lz = this.lt;
               this.lA = this.lu;
               this.lB = this.lv;
            } else {
               this.lw = 0L;
               this.IIIIIl1l1l1II();
            }

            this.IllIlllII1II1111Ill1l1I = var1;
            this.ll = 0L;
         }

         this.kV.II1Il11l111II11IIl(1.0F);
      }
   }

   private static float l1l1I1I1II1Il1l1lI(float var0, float var1) {
      float var2 = 1.0F - (1.0F - var0) * (1.0F - var0) * (1.0F - var0);
      return (0.85F + 0.15F * var2) * (1.0F + 0.08F * var1);
   }

   private int lI1111I111I1l11lIIII1III() {
      if (this.kN.isSelected()) {
         return 0;
      } else if (this.kO.isSelected()) {
         return 1;
      } else if (this.kP.isSelected()) {
         return 2;
      } else if (this.kQ.isSelected()) {
         return 3;
      } else {
         return this.kR.isSelected() ? 4 : -1;
      }
   }

   private void l1lll11l1l(float var1, int var2) {
      for (int var3 = 0; var3 < 3; var3++) {
         float var4 = (MathHelper.sin(var1 * 2.6F + var3 * (float) (Math.PI * 2.0 / 3.0)) + 1.0F) * 0.5F;
         float var5 = MathHelper.lerp(var4, 0.4F, 1.0F);
         this.le[var3] = l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(var2, var5);
         this.lf[var3] = l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(var2, var5 * 0.8F);
         this.lc[var3] = -var1 * 120.0F * this.la[var3] + this.kX[var3];
         this.ld[var3] = MathHelper.sin(var1 * this.kZ[var3] * 0.8F + this.kY[var3]) * 22.0F;
      }
   }

   private boolean I111II1lll1l11ll1() {
      if (GC.player != null && this.IllIlllII1II1111Ill1l1I != null) {
         long var1 = System.currentTimeMillis();
         if (var1 - this.ll >= 100L) {
            this.lm = GC.player.canSee(this.IllIlllII1II1111Ill1l1I);
            this.ll = var1;
         }

         return this.lm;
      } else {
         return false;
      }
   }

   public void II1Il11l111II11IIl(
      org.zenith.utility.render.display.base.Animation var1, float var2, float var3, float var4, float var5, float var6, float var7
   ) {
      this.lIl11llllI1II();
      float var8 = MathHelper.clamp(var5, 0.0F, 1.0F);
      float var9 = AttackEntityEvent(MathHelper.clamp(1.0F - (float)(System.currentTimeMillis() % 3200L) / 500.0F, 0.0F, 1.0F));
      float var10 = 22.0F + var7;
      MatrixStack var11 = l11llIIll11l11I1IIllIll1.l1I1IlllIlI(var1.getMatrices());
      var11.translate(var2, var3, 0.0F);
      var11.scale(var4, -var4, var4);
      var11.multiply(RotationAxis.POSITIVE_X.rotationDegrees(var10));
      var11.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var6));
      Matrix4f var12 = var11.peek().getPositionMatrix();
      float var13 = var6 * (float) (Math.PI / 180.0);
      float var14 = -var10 * (float) (Math.PI / 180.0);
      int var15 = this.lI1111I111I1l11lIIII1III();
      if (var15 >= 0) {
         this.lh
            .II1Il11l111II11IIl(
               var15,
               var12,
               0.0,
               0.0,
               0.0,
               0.6F,
               1.8F,
               this.lj,
               this.lll1IIll1Il1lIIIIIllI11I1l1l1(0.0F),
               var8,
               var9,
               this.size.IlIIl1IIl1IlI1IIl1Il1() / 1.2F,
               var13,
               var14,
               false,
               var4
            );
      } else {
         float var16 = 3.0F * this.size.IlIIl1IIl1IlI1IIl1Il1() * l1l1I1I1II1Il1l1lI(var8, var9);
         this.l1lll11l1l(
            this.lj,
            l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(
               II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(90).II11IllIIll1Ill1llIIlllIlI(), var8
            )
         );
         RenderState.lllllll1ll11I();
         RenderState.I11lI1lII1ll1IIlIIllI11l1l111();
         RenderState.I11ll1111lIl11I(false);
         RenderState.IlI1I1llIIlI();
         this.II1Il11l111II11IIl(var12, 0.0, 0.0, 0.0, var16 * 0.5F, PreRenderTickEvent(1.8F), this.l1llIlll1IIIIll11l1l11lII(var16 * var4));
         RenderState.I11ll1111lIl11I(true);
         RenderState.II1Il1ll1I1I11I1IIl1I();
         RenderState.lIllllll1I11IIIlllI11Il11l1();
         RenderState.III11lIlI();
         RenderState.Il1IIlI1II1lIl11();
      }
   }

   private static float PreRenderTickEvent(float var0) {
      return var0 * 0.62F - 0.006F;
   }

   private void II1Il11l111II11IIl(Matrix4f var1, double var2, double var4, double var6, float var8, float var9, Identifier var10) {
      RenderState.Il11l1Il11("core/position_tex_color");
      RenderState.II1Il11l111II11IIl(0, var10);
      RenderState.II1Il11l111II11IIl(SourceFactor.SRC_ALPHA, DestFactor.ONE_MINUS_SRC_ALPHA, SourceFactor.ZERO, DestFactor.ONE);
      BufferBuilder var11 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
      float var12 = var9;

      for (int var13 = 0; var13 < 3; var12 += 0.006F) {
         this.II1Il11l111II11IIl(var1, var11, var2, var4, var6, var8, var12, this.lc[var13], this.ld[var13], this.le[var13]);
         var13++;
      }

      l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var11.end());
      int var17 = 0;

      for (int var14 = 0; var14 < 3; var14++) {
         var17 = Math.max(var17, this.lf[var14] >>> 24);
      }

      if (var17 > 0) {
         RenderState.II1Il11l111II11IIl(SourceFactor.SRC_ALPHA, DestFactor.ONE, SourceFactor.ZERO, DestFactor.ONE);
         var11 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
         var12 = var9;

         for (int var18 = 0; var18 < 3; var12 += 0.006F) {
            if (this.lf[var18] >>> 24 != 0) {
               this.II1Il11l111II11IIl(var1, var11, var2, var4, var6, var8, var12, this.lc[var18], this.ld[var18], this.lf[var18]);
            }

            var18++;
         }

         l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var11.end());
      }
   }

   private void IIIIIl1l1l1II() {
      for (int var1 = 0; var1 < 3; var1++) {
         this.la[var1] = 0.75F + this.kW.nextFloat() * 0.5F;
         this.kZ[var1] = 0.8F + this.kW.nextFloat() * 0.8F;
         this.kY[var1] = this.kW.nextFloat() * (float) (Math.PI * 2);
      }

      for (int var5 = 0; var5 < 64; var5++) {
         for (int var2 = 0; var2 < 3; var2++) {
            this.kX[var2] = -30.0F + this.kW.nextFloat() * 60.0F;
         }

         boolean var6 = true;

         for (int var3 = 0; var3 < 3 && var6; var3++) {
            for (int var4 = var3 + 1; var4 < 3 && var6; var4++) {
               if (Math.abs(this.kX[var3] - this.kX[var4]) < 22.0F) {
                  var6 = false;
               }
            }
         }

         if (var6) {
            return;
         }
      }

      this.kX[0] = -30.0F + this.kW.nextFloat() * 4.0F;
      this.kX[1] = -2.0F + this.kW.nextFloat() * 4.0F;
      this.kX[2] = 30.0F - this.kW.nextFloat() * 4.0F;
   }
}
