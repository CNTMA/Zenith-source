package org.zenith;

import com.mojang.blaze3d.systems.RenderSystem;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerSkinType;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import org.zenith.client.modules.impl.render.ShaderHand;

public final class IllIl1Illl1Il implements Globals {
   private static final List<IllIl1Illl1Il.II1Il11l111II11IIl> Il1l11111l11Il1 = new ArrayList<>();
   private static final int __avt = __aetherealVaultGate();

   public static boolean l1I1IlllIlI(PlayerEntityRenderState var0) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      WardrobeManager var1 = WardrobeManager.l1llI1II111();
      if (var1 != null && !var1.armorOnSkins.isEnabled()) {
         WardrobeItem var2 = l1Ill111l1ll1IlllIl11.I1lIIII1III1lIlIl1l(var0);
         if (var2 == null) {
            return false;
         }

         lIIIIIll1I1I1I var3 = var1.lll11lI1I1I().lIIl11l111lIIl1ll(var2);
         return var3 != null && (var3.I1llIIllII == null || var3.I1llIIllII.l11lIllllI1l1Ill1());
      } else {
         return false;
      }
   }

   public static boolean IllI1l1l1(PlayerEntityRenderState var0) {
      WardrobeManager var1 = WardrobeManager.l1llI1II111();
      if (var1 != null && !var1.armorOnSkins.isEnabled() && !var0.isGliding) {
         List var2 = l1Ill111l1ll1IlllIl11.l1IIl11lI(var0);
         return var1.II1Il11l111II11IIl(var2, WardrobeSlot.IlIl111lll1IIIIlll1llll) != null
            || var1.II1Il11l111II11IIl(var2, WardrobeSlot.l1I11IlIl1l11llII1II11ll11) != null
            || l1I1IlllIlI(var0);
      } else {
         return false;
      }
   }

   public static boolean II1Il11l111II11IIl(PlayerEntityModel var0, PlayerEntityRenderState var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      WardrobeManager var2 = WardrobeManager.l1llI1II111();
      WardrobeItem var3 = l1Ill111l1ll1IlllIl11.I1lIIII1III1lIlIl1l(var1);
      if (var2 != null && var3 != null) {
         lIIIIIll1I1I1I var4 = var2.lll11lI1I1I().lIIl11l111lIIl1ll(var3);
         if (var4 == null) {
            return false;
         }

         if (var4.I1llIIllII != null && var4.I1llIIllII.III1lIlIlI1lIlII() != null) {
            float var5 = 1.0F - Math.min(1.0F, var1.limbSwingAmplitude * 2.5F);
            if (var1.handSwingProgress > 0.0F || var1.isUsingItem || var1.isGliding || var1.isSwimming || var1.hasVehicle || var1.isInSneakingPose) {
               var5 = 0.0F;
            }

            if (var5 > 0.0F) {
               float[] var6 = var4.I1llIIllII.III1lIlIlI1lIlII();
               ModelPart[] var7 = new ModelPart[]{var0.head, var0.body, var0.rightArm, var0.leftArm, var0.rightLeg, var0.leftLeg};

               for (int var8 = 0; var8 < var7.length; var8++) {
                  ModelPart var9 = var7[var8];
                  float var10 = var6[var8 * 3];
                  float var11 = var6[var8 * 3 + 1];
                  float var12 = var6[var8 * 3 + 2];
                  if (var8 == 0) {
                     var9.pitch += var10 * var5;
                     var9.yaw += var11 * var5;
                     var9.roll += var12 * var5;
                  } else if (var10 != 0.0F || var11 != 0.0F || var12 != 0.0F) {
                     var9.pitch = var9.pitch + (var10 - var9.pitch) * var5;
                     var9.yaw = var9.yaw + (var11 - var9.yaw) * var5;
                     var9.roll = var9.roll + (var12 - var9.roll) * var5;
                  }
               }
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static void llI11IIllI1II1lI111lllI() {
      Il1l11111l11Il1.clear();
   }

   private IllIl1Illl1Il() {
   }

   private static void II1Il11l111II11IIl(MatrixStack var0, IllIl1Illl1Il.II1Il11l111II11IIl var1) {
      var1.llll1l1I1IllIIIlI1Il1I1l().applyTransform(var0);
      var1.IlI11lIl11l1Il1Il1lll1llll().l1I1IlllIlI(var0);
   }

   public static boolean l11lIIl1I1() {
      return !Il1l11111l11Il1.isEmpty();
   }

   public static boolean II1Il11l111II11IIl(OrderedRenderCommandQueue var0) {
      if (Il1l11111l11Il1.isEmpty()) {
         return false;
      }

      for (IllIl1Illl1Il.II1Il11l111II11IIl var2 : Il1l11111l11Il1) {
         MatrixStack var3 = new MatrixStack();
         var3.peek().getPositionMatrix().set(var2.I1lIII1111II1I1lIIII111());
         var3.peek().getNormalMatrix().set(var2.llll11IlII1llI11llIlI1());
         II1Il11l111II11IIl(var3, var2);
         llIll1lI1llIIIlIII1I.II1Il11l111II11IIl(
            var2.IllIIlIll11IIl11ll1I(),
            var2.II1I1l1I1l11II1lI(),
            var2.I1l1ll1I111IIl1lIl(),
            var3,
            var0 != null ? var0 : var2.IlIIII11IIllII1ll11l(),
            var2.IIllIlIl11Il1I1Il11l1I1l111lI1_R1(),
            OverlayTexture.DEFAULT_UV,
            true,
            var2.lIllIIIllIlII1ll1I1llI(),
            -1
         );
      }

      Il1l11111l11Il1.clear();
      return true;
   }

   public static void II1Il11l111II11IIl(Immediate var0) {
      Matrix4fStack var1 = RenderSystem.getModelViewStack();

      for (IllIl1Illl1Il.II1Il11l111II11IIl var3 : Il1l11111l11Il1) {
         MatrixStack var4 = new MatrixStack();
         var4.peek().getPositionMatrix().set(var3.I1lIII1111II1I1lIIII111());
         var4.peek().getNormalMatrix().set(var3.llll11IlII1llI11llIlI1());
         II1Il11l111II11IIl(var4, var3);
         var1.pushMatrix();

         try {
            var1.set(var3.llI1Il11());
            llIll1lI1llIIIlIII1I.II1Il11l111II11IIl(
               var3.IllIIlIll11IIl11ll1I(),
               var3.II1I1l1I1l11II1lI(),
               var3.I1l1ll1I111IIl1lIl(),
               var4,
               var0,
               var3.IIllIlIl11Il1I1Il11l1I1l111lI1_R1(),
               OverlayTexture.DEFAULT_UV,
               true,
               var3.lIllIIIllIlII1ll1I1llI(),
               -1
            );
            var0.draw();
         } finally {
            var1.popMatrix();
         }
      }

      Il1l11111l11Il1.clear();
   }

   private static boolean II1Il11l111II11IIl(WardrobeManager var0, WardrobeItem var1, int var2) {
      lIIIIIll1I1I1I var3 = var0.lll11lI1I1I().lIIl11l111lIIl1ll(var1);
      return var3 != null && var3.ll1lII1l1I1IlIl1II1(var2);
   }

   public static boolean II1Il11l111II11IIl(
      PlayerEntityRenderer var0, MatrixStack var1, OrderedRenderCommandQueue var2, int var3, ModelPart var4, boolean var5, boolean var6
   ) {
      WardrobeManager var7 = WardrobeManager.l1llI1II111();
      if (var7 != null && GC.player != null && var7.showSelf.isEnabled()) {
         if (var0.getModel() instanceof PlayerEntityModel var8) {
            List var16 = List.copyOf(var7.MojangApi(GC.player.getGameProfile().name(), true));
            WardrobeItem var10 = var7.II1Il11l111II11IIl(var16, WardrobeSlot.I1l111llll);
            int var11 = var4 == var8.rightArm
               ? lIIIIIll1I1I1I.II1Il11l111II11IIl.Ill1I1I1Il.ordinal()
               : lIIIIIll1I1I1I.II1Il11l111II11IIl.I1II1Il11111l1I1.ordinal();
            if (!var6 || var10 != null && II1Il11l111II11IIl(var7, var10, var11)) {
               if (!var6 && var10 != null) {
                  return false;
               }

               boolean var12 = GC.player.getSkin().model() == PlayerSkinType.SLIM;
               l1111l1llIlllllllIllI1I.l1I1IlllIlI var13 = l1111l1llIlllllllIllI1I.II1Il11l111II11IIl(var7, var16, var10, var12, var11, var5);
               if (var6) {
                  var4.resetTransform();
                  var4.visible = true;
                  var8.leftArm.roll = -0.1F;
                  var8.rightArm.roll = 0.1F;
                  II1Il11l111II11IIl(var7, var10, var11, var1, var2, var3, var4, false, l1111l1llIlllllllIllI1I.I1lIIII1III1lIlIl1l.lIII1ll1IllIII);
               }

               for (WardrobeItem var15 : var16) {
                  if (var15 != var10
                     && l1111l1llIlllllllIllI1I.l1lll11l1l(var15.I11I1I1l1()) >= 0
                     && II1Il11l111II11IIl(var7, var15, var11)
                     && (var10 == null || var15.I1I11lIIlIlII() == lI1lIl1I111II1l1II.lI1Il1l1Ill1l11)) {
                     II1Il11l111II11IIl(
                        var7,
                        var15,
                        var11,
                        var1,
                        var2,
                        var3,
                        var4,
                        var15.I1I11lIIlIlII() == lI1lIl1I111II1l1II.lI1Il1l1Ill1l11,
                        var13.II1Il11l111II11IIl(var15, var11)
                     );
                  }
               }

               return var6;
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static void II1Il11l111II11IIl(
      WardrobeManager var0,
      WardrobeItem var1,
      int var2,
      MatrixStack var3,
      OrderedRenderCommandQueue var4,
      int var5,
      ModelPart var6,
      boolean var7,
      l1111l1llIlllllllIllI1I.I1lIIII1III1lIlIl1l var8
   ) {
      lIIIIIll1I1I1I var9 = var0.lll11lI1I1I().lIIl11l111lIIl1ll(var1);
      I1l1I11I1111l11IIl1II.II1Il11l111II11IIl var10 = I1l1I11I1111l11IIl1II.II1Il11l111II11IIl(GC.player.getId(), var1, false);
      float var11 = (GC.player.age + GC.getRenderTickCounter().getTickProgress(true)) / 20.0F;
      var10.l1l1IlII1lI11IIlII1llIIl1I1l.II1Il11l111II11IIl(var9, "idle", var11);
      float[] var12 = var10.l1IIIIlII1111IIIIllllI1IIlII.II1Il11l111II11IIl(var9, var10.l1l1IlII1lI11IIlII1llIIl1I1l, var11, null);
      if (var1.I1I11lIIlIlII() == lI1lIl1I111II1l1II.lI11I1I1l1ll11) {
         var10.l1IIIIlII1111IIIIllllI1IIlII.II1Il11l111II11IIl(var9);
      }

      if (var7 && ShaderHand.jH != null && ShaderHand.jH.l1l11l11l1IIII1I1lI()) {
         Il1l11111l11Il1.add(
            new IllIl1Illl1Il.II1Il11l111II11IIl(
               var9,
               (float[])var12.clone(),
               var2,
               new Matrix4f(var3.peek().getPositionMatrix()),
               new Matrix3f(var3.peek().getNormalMatrix()),
               var5,
               var1.IlII1llll1lll11lIl1().lIllIIIllIlII1ll1I1llI(),
               var4,
               new Matrix4f(RenderSystem.getModelViewMatrix()),
               var6,
               var8
            )
         );
      } else {
         boolean var13 = !var7 && var1.I1I11lIIlIlII() != lI1lIl1I111II1l1II.lI11I1I1l1ll11;
         llIll1lI1llIIIlIII1I.II1Il11l111II11IIl(
            var9,
            var12,
            var2,
            var3,
            var4,
            var5,
            OverlayTexture.DEFAULT_UV,
            var1.IlII1llll1lll11lIl1().lIllIIIllIlII1ll1I1llI(),
            var6,
            var8 == l1111l1llIlllllllIllI1I.I1lIIII1III1lIlIl1l.lIII1ll1IllIII ? null : var8::l1I1IlllIlI,
            var13
         );
      }
   }

   public static final class II1Il11l111II11IIl {
      private final lIIIIIll1I1I1I I11lI1lll1lIll;
      private final float[] I11lIl1lI1lI1l;
      private final int IlI1IlI1l1I111l1Il11;
      private final Matrix4f III1lI11lIIII1III1I1llI;
      private final Matrix3f II11III1ll1lIllll1l;
      private final int IlI111111lI111Il11ll1IlI1;
      private final boolean IlllI11lI11l11llIIl1I;
      private final OrderedRenderCommandQueue lI1l11llIl1I;
      private final Matrix4f llIII11ll1ll;
      private final ModelPart IlIlI1I1l111lI1I1lllII11l1ll;
      private final l1111l1llIlllllllIllI1I.I1lIIII1III1lIlIl1l l1l1l1l1llll1lI1I;
      private static final int __avt = 23070;

      public Matrix4f llI1Il11() {
         return this.llIII11ll1ll;
      }

      public ModelPart llll1l1I1IllIIIlI1Il1I1l() {
         return this.IlIlI1I1l111lI1I1lllII11l1ll;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "model=" + this.I11lI1lll1lIll + ", " + "pose=" + this.I11lIl1lI1lI1l + ", " + "group=" + this.IlI1IlI1l1I111l1Il11 + ", " + "position=" + this.III1lI11lIIII1III1I1llI + ", " + "normal=" + this.II11III1ll1lIllll1l + ", " + "light=" + this.IlI111111lI111Il11ll1IlI1 + ", " + "glow=" + this.IlllI11lI11l11llIIl1I + ", " + "queue=" + this.lI1l11llIl1I + ", " + "modelView=" + this.llIII11ll1ll + ", " + "part=" + this.IlIlI1I1l111lI1I1lllII11l1ll + ", " + "fit=" + this.l1l1l1l1llll1lI1I + "]";
      }

      private II1Il11l111II11IIl(
         lIIIIIll1I1I1I var1,
         float[] var2,
         int var3,
         Matrix4f var4,
         Matrix3f var5,
         int var6,
         boolean var7,
         OrderedRenderCommandQueue var8,
         Matrix4f var9,
         ModelPart var10,
         l1111l1llIlllllllIllI1I.I1lIIII1III1lIlIl1l var11
      ) {
         this.I11lI1lll1lIll = var1;
         this.I11lIl1lI1lI1l = var2;
         this.IlI1IlI1l1I111l1Il11 = var3;
         this.III1lI11lIIII1III1I1llI = var4;
         this.II11III1ll1lIllll1l = var5;
         this.IlI111111lI111Il11ll1IlI1 = var6;
         this.IlllI11lI11l11llIIl1I = var7;
         this.lI1l11llIl1I = var8;
         this.llIII11ll1ll = var9;
         this.IlIlI1I1l111lI1I1lllII11l1ll = var10;
         this.l1l1l1l1llll1lI1I = var11;
      }

      public float[] II1I1l1I1l11II1lI() {
         return this.I11lIl1lI1lI1l;
      }

      public int I1l1ll1I111IIl1lIl() {
         return this.IlI1IlI1l1I111l1Il11;
      }

      public Matrix3f IIllIlIl11Il1I1Il11l1I1l111lI1() {
         return null;
      }

      public Matrix3f llll11IlII1llI11llIlI1() {
         return this.II11III1ll1lIllll1l;
      }

      public Matrix4f I1lIII1111II1I1lIIII111() {
         return this.III1lI11lIIII1III1I1llI;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public OrderedRenderCommandQueue IlIIII11IIllII1ll11l() {
         return this.lI1l11llIl1I;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.I11lI1lll1lIll, this.I11lIl1lI1lI1l, this.IlI1IlI1l1I111l1Il11, this.III1lI11lIIII1III1I1llI, this.II11III1ll1lIllll1l, this.IlI111111lI111Il11ll1IlI1, this.IlllI11lI11l11llIIl1I, this.lI1l11llIl1I, this.llIII11ll1ll, this.IlIlI1I1l111lI1I1lllII11l1ll, this.l1l1l1l1llll1lI1I);
      }

      public l1111l1llIlllllllIllI1I.I1lIIII1III1lIlIl1l IlI11lIl11l1Il1Il1lll1llll() {
         return this.l1l1l1l1llll1lI1I;
      }

      public lIIIIIll1I1I1I IllIIlIll11IIl11ll1I() {
         return this.I11lI1lll1lIll;
      }

      public boolean lIllIIIllIlII1ll1I1llI() {
         return this.IlllI11lI11l11llIIl1I;
      }

      public int IIllIlIl11Il1I1Il11l1I1l111lI1_R1() {
         return this.IlI111111lI111Il11ll1IlI1;
      }
   }
}
