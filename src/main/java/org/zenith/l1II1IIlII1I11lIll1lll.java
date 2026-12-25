package org.zenith;

import java.lang.runtime.ObjectMethods;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Quaternionf;

public final class l1II1IIlII1I11lIll1lll implements Globals {
   private static final int lI1lIl1lI1III11IlIIlIll = 15728880;
   private static final long l1llllIl1IIIlIll1ll1l = System.nanoTime();
   private static final l1II1IIlII1I11lIll1lll.II1Il11l111II11IIl[] Il1111l11I = new l1II1IIlII1I11lIll1lll.II1Il11l111II11IIl[]{
      new l1II1IIlII1I11lIll1lll.II1Il11l111II11IIl("idle", 3.0F, false),
      new l1II1IIlII1I11lIll1lll.II1Il11l111II11IIl("play", 2.2F, true),
      new l1II1IIlII1I11lIll1lll.II1Il11l111II11IIl("sit", 3.2F, false),
      new l1II1IIlII1I11lIll1lll.II1Il11l111II11IIl("walk", 2.4F, false),
      new l1II1IIlII1I11lIll1lll.II1Il11l111II11IIl("lie", 3.4F, false),
      new l1II1IIlII1I11lIll1lll.II1Il11l111II11IIl("idle2", 2.6F, true),
      new l1II1IIlII1I11lIll1lll.II1Il11l111II11IIl("perch", 3.0F, false),
      new l1II1IIlII1I11lIll1lll.II1Il11l111II11IIl("happy", 1.8F, true)
   };
   private static final l1II1IIlII1I11lIll1lll.II1Il11l111II11IIl[] lI11Il1lI1IIll11111IlI1Illl = new l1II1IIlII1I11lIll1lll.II1Il11l111II11IIl[]{
      new l1II1IIlII1I11lIll1lll.II1Il11l111II11IIl("idle", 3.0F, false),
      new l1II1IIlII1I11lIll1lll.II1Il11l111II11IIl("play", 2.2F, true),
      new l1II1IIlII1I11lIll1lll.II1Il11l111II11IIl("fly", 2.6F, false),
      new l1II1IIlII1I11lIll1lll.II1Il11l111II11IIl("perch", 3.2F, false),
      new l1II1IIlII1I11lIll1lll.II1Il11l111II11IIl("idle2", 2.6F, true),
      new l1II1IIlII1I11lIll1lll.II1Il11l111II11IIl("sit", 3.0F, false),
      new l1II1IIlII1I11lIll1lll.II1Il11l111II11IIl("happy", 1.8F, true)
   };
   private final lII1llI1Ill1lllIlll11ll11I1l lIll1IIlI1l1l1lIll11I1l = new lII1llI1Ill1lllIlll11ll11I1l();
   private final lIl1ll1IIIl11IIll1Il1lll1I1 II1lI1IlIl1l1l1IllIlll1 = new lIl1ll1IIIl11IIll1Il1lll1I1();
   private lIIIIIll1I1I1I lll1IlIIII111II111lIlIllIII;
   private int IIll11111lIllIIIIIlllII11 = -1;
   private float IlllIlI11IIl1ll1I;
   private static final int __avt = __aetherealVaultGate();

   public void II1Il11l111II11IIl(
      DrawContext var1, WardrobeItem var2, lIIIIIll1I1I1I var3, float var4, float var5, float var6, float var7, float var8, float var9
   ) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (var3 != null && var3.Il1lIIIl1Il11IIlIl1IIl1I1 != 0) {
         float var10 = (float)(System.nanoTime() - l1llllIl1IIIlIll1ll1l) / 1.0E9F;
         if (var3 != this.lll1IlIIII111II111lIlIllIII) {
            this.lll1IlIIII111II111lIlIllIII = var3;
            this.IIll11111lIllIIIIIlllII11 = -1;
         }

         l1II1IIlII1I11lIll1lll.II1Il11l111II11IIl[] var11 = var3.lIl1IlIl111IIIlIl1lIIlI1IlIl == null
               || var3.lIl1IlIl111IIIlIl1lIIlI1IlIl.l1l1I1l1Illll1l11llIIl11l() != lIIIIIll1I1I1I.lIIl11l111lIIl1ll.lIlI1III1I1IlI1llllI
                  && var3.lIl1IlIl111IIIlIl1lIIlI1IlIl.l1l1I1l1Illll1l11llIIl11l() != lIIIIIll1I1I1I.lIIl11l111lIIl1ll.llI11III1llI1llI1I1IlII1
            ? Il1111l11I
            : lI11Il1lI1IIll11111IlI1Illl;
         if (this.IIll11111lIllIIIIIlllII11 < 0 || var10 - this.IlllIlI11IIl1ll1I >= var11[this.IIll11111lIllIIIIIlllII11].l1lIIIl1l1I1ll11III1II11()) {
            this.IIll11111lIllIIIIIlllII11 = (this.IIll11111lIllIIIIIlllII11 + 1) % var11.length;
            this.IlllIlI11IIl1ll1I = var10;
            l1II1IIlII1I11lIll1lll.II1Il11l111II11IIl var12 = var11[this.IIll11111lIllIIIIIlllII11];
            if (var12.I11IIlIl1II111lIIIIlIIll()) {
               if (!this.lIll1IIlI1l1l1lIll11I1l.l1I1IlllIlI(var3, var12.l1lll1III1IIIl11IIl1ll1I1IIl(), var10)) {
                  this.lIll1IIlI1l1l1lIll11I1l.II1Il11l111II11IIl(var3, "idle", var10);
               }
            } else {
               this.lIll1IIlI1l1l1lIll11I1l.II1Il11l111II11IIl(var3, var12.l1lll1III1IIIl11IIl1ll1I1IIl(), var10);
               this.lIll1IIlI1l1l1lIll11I1l.CosmeticsConfig(var10);
            }
         }

         float[] var26 = this.II1lI1IlIl1l1l1IllIlll1.II1Il11l111II11IIl(var3, this.lIll1IIlI1l1l1lIll11I1l, var10, null);
         MatrixStack var13 = l11llIIll11l11I1IIllIll1.l1I1IlllIlI(var1.getMatrices());
         Il1III11llIlIlIl1l1IlI1IIlI.flush();
         RenderState.II1Il1ll1I1I11I1IIl1I();
         RenderState.I11ll1111lIl11I(true);
         Immediate var14 = GC.getBufferBuilders().getEntityVertexConsumers();
         var1.enableScissor((int)Math.floor(var4), (int)Math.floor(var5), (int)Math.ceil(var6), (int)Math.ceil(var7));
         var13.push();

         try {
            float[] var15 = var3.l1lIllllI11lIl;
            float var16 = (var15[0] + var15[3]) / 2.0F;
            float var17 = (var15[1] + var15[4]) / 2.0F;
            float var18 = (var15[2] + var15[5]) / 2.0F;
            float var19 = Math.max(Math.max(var15[3] - var15[0], var15[4] - var15[1]), var15[5] - var15[2]);
            float var20 = Math.min(var6 - var4, var7 - var5) * 0.62F;
            float var21 = var20 / Math.max(0.05F, var19);
            var13.translate((var4 + var6) / 2.0F, (var5 + var7) / 2.0F + (var7 - var5) * 0.06F, 80.0F);
            var13.scale(var21, var21, -var21);
            var13.multiply(new Quaternionf().rotationX((float)Math.toRadians(var9)));
            var13.multiply(new Quaternionf().rotationY((float)Math.toRadians(var8)));
            var13.translate(-var16, -var17, -var18);
            boolean var22 = var2.IlII1llll1lll11lIl1().lIllIIIllIlII1ll1I1llI();
            lIl1l1l1l1IIIlIl1lI11IlI11l.II1Il11l111II11IIl(var14, var4x -> {
               for (int var5x = 0; var5x <= 6; var5x++) {
                  if (var3.ll1lII1l1I1IlIl1II1(var5x)) {
                     llIll1lI1llIIIlIII1I.II1Il11l111II11IIl(var3, var26, var5x, var13, var4x, 15728880, OverlayTexture.DEFAULT_UV, true, var22, -1);
                  }
               }
            });
         } finally {
            var13.pop();
         }

         var14.draw();
         var1.disableScissor();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void reset() {
      if (__avt == 23070) {
         this.lll1IlIIII111II111lIlIllIII = null;
         this.IIll11111lIllIIIIIlllII11 = -1;
      } else {
         throw new IllegalStateException();
      }
   }

   public static final class II1Il11l111II11IIl {
      private final String l1IlIIlI1IIlIlllI1I;
      private final float lII11llIll;
      private final boolean lI111ll1lI1l1IIlI1I11Ill;
      private static final int __avt = 23070;

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "clip=" + this.l1IlIIlI1IIlIlllI1I + ", " + "seconds=" + this.lII11llIll + ", " + "once=" + this.lI111ll1lI1l1IIlI1I11Ill + "]";
      }

      public String l1lll1III1IIIl11IIl1ll1I1IIl() {
         return this.l1IlIIlI1IIlIlllI1I;
      }

      private II1Il11l111II11IIl(String var1, float var2, boolean var3) {
         this.l1IlIIlI1IIlIlllI1I = var1;
         this.lII11llIll = var2;
         this.lI111ll1lI1l1IIlI1I11Ill = var3;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.l1IlIIlI1IIlIlllI1I, this.lII11llIll, this.lI111ll1lI1l1IIlI1I11Ill);
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public boolean I11IIlIl1II111lIIIIlIIll() {
         return this.lI111ll1lI1l1IIlI1I11Ill;
      }

      public float l1lIIIl1l1I1ll11III1II11() {
         return this.lII11llIll;
      }
   }
}
