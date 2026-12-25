package org.zenith;

import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.SourceFactor;
import net.minecraft.client.MinecraftClient;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.lwjgl.opengl.GL20;

public final class l1I11Il1lllI {
   private static final String aly = "/assets/gl/shaders/weather/weather_preview.vsh";
   private static final String alz = "/assets/gl/shaders/weather/weather_sky.fsh";
   private static final float alA = 82.0F;
   private static final float alB = 12.0F;
   private static Illlll1IlII11I1llI1111111 alC;
   private static boolean tg;
   private static boolean gi;
   private static final int __avt = 23070;

   private static void IIllI11IIII11I1I1llIlI1lll() {
      RenderState.I11ll1111lIl11I(true);
      RenderState.II1Il1ll1I1I11I1IIl1I();
      RenderState.lllllll1ll11I();
      RenderState.Il1IIlI1II1lIl11();
      RenderState.IIlIlll11I1III1IIlIl111111ll(1.0F, 1.0F, 1.0F, 1.0F);
      GL20.glUseProgram(0);
   }

   private static boolean ll1lIlIlI1ll1lI1Il1lIll1IllIl() {
      if (__avt == 23070) {
         if (alC != null) {
            return true;
         }

         if (tg) {
            return false;
         }

         try {
            alC = Illlll1IlII11I1llI1111111.II1IIlI11I1IlIllIIIIII111lll1I(
               "/assets/gl/shaders/weather/weather_preview.vsh", "/assets/gl/shaders/weather/weather_sky.fsh"
            );
         } catch (Exception var1) {
            System.err.println("Failed to initialize weather sky preview shader");
            var1.printStackTrace();
            tg = true;
         }

         return alC != null;
      } else {
         throw new IllegalStateException();
      }
   }

   private static void IllI1l1l1(org.zenith.utility.render.display.base.Animation var0, float var1, float var2, float var3, float var4) {
      MinecraftClient var5 = MinecraftClient.getInstance();
      float var6 = Math.max(1, var5.getWindow().getScaledWidth());
      float var7 = Math.max(1, var5.getWindow().getScaledHeight());
      Matrix4f var8 = l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(var0.getMatrices());
      Vector3f var9 = var8.transformPosition(new Vector3f(var1, var2, 0.0F));
      Vector3f var10 = var8.transformPosition(new Vector3f(var1 + var3, var2 + var4, 0.0F));
      float var11 = var9.x / var6 * 2.0F - 1.0F;
      float var12 = var10.x / var6 * 2.0F - 1.0F;
      float var13 = 1.0F - var9.y / var7 * 2.0F;
      float var14 = 1.0F - var10.y / var7 * 2.0F;
      alC.II1Il11l111II11IIl("QuadRect", var11, var14, var12 - var11, var13 - var14);
      lI1l1l1Il11I1ll.II1Il11l111II11IIl(
         Illlll1IlII11I1llI1111111.lI1IlllllIIlIlI1IIIIIl11lIl1II(), l1I1IlIlI11III1l111IllI11llIll.IIlllIll111lI1lIlIIll11ll(), var11, var14, var12, var13
      );
   }

   private l1I11Il1lllI() {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static void II1Il11l111II11IIl(
      org.zenith.utility.render.display.base.Animation var0,
      float var1,
      float var2,
      float var3,
      float var4,
      l1111IIIII1l var5,
      float var6,
      float var7,
      float var8,
      float var9
   ) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (!(var9 <= 0.004F) && !(var3 <= 1.0F) && !(var4 <= 1.0F) && ll1lIlIlI1ll1lI1Il1lIll1IllIl()) {
         Il11II1l1111lIIlllI1I1llII.IIll1lIl1lllI1IlllII1lI1l();
         var0.draw();

         try {
            alC.IIIl111l1Il111lIlll();
            alC.l1I1IIl111Il1l1l("InSampler", 0);
            alC.l1I1IlllIlI("InSize", var3, var4);
            alC.lIIl11l111lIIl1ll("Opacity", var9);
            float var10 = var3 / var4;
            float var11 = (float)Math.tan(Math.toRadians(82.0) * 0.5);
            llIII1ll1IlllllIlI.II1Il11l111II11IIl(
               new l1I11Il1lllI.II1Il11l111II11IIl(alC), var5, var6, var7, var8, 0.0, 0.0, 0.0, (float)Math.toRadians(12.0), (float) Math.PI, var11, var10
            );
            RenderState.I11lI1lII1ll1IIlIIllI11l1l111();
            RenderState.I11ll1111lIl11I(false);
            RenderState.lllllll1ll11I();
            RenderState.II1Il11l111II11IIl(SourceFactor.SRC_ALPHA, DestFactor.ONE_MINUS_SRC_ALPHA, SourceFactor.ONE, DestFactor.ONE_MINUS_SRC_ALPHA);
            IllI1l1l1(var0, var1, var2, var3, var4);
         } catch (Exception var15) {
            if (!gi) {
               System.err.println("Weather sky preview render failed");
               var15.printStackTrace();
               gi = true;
            }
         } finally {
            alC.unbind();
            IIllI11IIII11I1I1llIlI1lll();
         }
      }
   }

   public static final class II1Il11l111II11IIl implements llIII1ll1IlllllIlI.l1I1IlllIlI {
      private final Illlll1IlII11I1llI1111111 alD;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public void I1lIIII1III1lIlIl1l(String var1, float var2) {
         if (__avt == 23070) {
            this.alD.lIIl11l111lIIl1ll(var1, var2);
         } else {
            throw new IllegalStateException();
         }
      }

      @Override
      public void l1lll11l1l(String var1, float var2, float var3, float var4) {
         if (__avt == 23070) {
            this.alD.l1I1IlllIlI(var1, var2, var3, var4);
         } else {
            throw new IllegalStateException();
         }
      }

      private II1Il11l111II11IIl(Illlll1IlII11I1llI1111111 var1) {
         this.alD = var1;
      }

      public Illlll1IlII11I1llI1111111 llllIll11IIIl11lI() {
         return this.alD;
      }
   }
}
