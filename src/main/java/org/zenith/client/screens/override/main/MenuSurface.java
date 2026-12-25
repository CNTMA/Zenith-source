package org.zenith.client.screens.override.main;

import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.client.MinecraftClient;
import org.joml.Matrix4f;
import org.zenith.Color;
import org.zenith.Il11Il111I11lIl1I1I;
import org.zenith.IlI111l1l1IlllIIl111I1Il1IIl;
import org.zenith.l11llIIll11l11I1IIllIll1;
import org.zenith.lI1IlI1I1I11I11ll1II1;
import org.zenith.base.font.MsdfRenderer;
import org.zenith.utility.render.display.base.II1Il11l111II11IIl;
import org.zenith.utility.render.display.base.Animation;
import org.zenith.utility.render.display.base.lIIl11l111lIIl1ll;

public final class MenuSurface {
   private static final float BLUR = MenuTheme.px(72.0F);
   private static final float GLASS_SQUIRT = 10.0F;
   private static final float GLASS_POWER = 0.08F;
   private static MainMenuBlurRenderer backgroundBlur;
   private static GpuTextureView menuSource;
   private static final int __avt = __aetherealVaultGate();

   public static void backdrop(Animation var0, float var1, float var2, float var3) {
      blur(var0, 0.0F, 0.0F, var1, var2, II1Il11l111II11IIl.RO, 1.0F);
      if (var3 > 0.0F) {
         var0.drawRect(0.0F, 0.0F, var1, var2, Color.Sb.I1lllIIlIlll(var3));
      }
   }

   public static void useBackgroundBlur(MainMenuBlurRenderer var0) {
      if (__avt == 23070) {
         backgroundBlur = var0;
      } else {
         throw new IllegalStateException();
      }
   }

   public static void card(
      Animation var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      Color var6,
      Color var7
   ) {
      II1Il11l111II11IIl var8 = II1Il11l111II11IIl.RenderScreenEvent(var5);
      blur(var0, var1, var2, var3, var4, var8, 1.0F);
      var0.drawRoundedRect(var1, var2, var3, var4, var8, var6);
      if (var7 != null) {
         var0.drawRoundedBorder(var1, var2, var3, var4, -0.1F, var8, var7);
      }
   }

   public static void blur(Animation var0, float var1, float var2, float var3, float var4, II1Il11l111II11IIl var5, float var6) {
      if (!(var6 <= 0.01F) && !(var3 <= 0.0F) && !(var4 <= 0.0F)) {
         MsdfRenderer.flushBatch();
         Color var7 = Color.Sa.I1lllIIlIlll(var6);
         Matrix4f var8 = l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(var0.getMatrices());
         if (MinecraftClient.getInstance().world == null && menuSource != null) {
            IlI111l1l1IlllIIl111I1Il1IIl.Wn = menuSource;

            try {
               IlI111l1l1IlllIIl111I1Il1IIl.II1Il11l111II11IIl(var8, var1, var2, var3, var4, 10.0F, 0.08F, var5, var7);
            } finally {
               IlI111l1l1IlllIIl111I1Il1IIl.Wn = null;
            }
         } else if (backgroundBlur != null) {
            backgroundBlur.render(var8, var1, var2, var3, var4, var5, var7);
         } else {
            lI1IlI1I1I11I11ll1II1 var9 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1l1I1I1II1Il1l1lI();
            if (var9 != null) {
               if (MinecraftClient.getInstance().world != null) {
                  var9.II1Il11l111II11IIl(var8, var1, var2, var3, var4, var5, var7);
               } else {
                  var9.l1I1IlllIlI(var8, var1, var2, var3, var4, var5, var7);
               }
            }
         }
      }
   }

   public static void clearBackgroundBlur() {
      if (__avt == 23070) {
         backgroundBlur = null;
      } else {
         throw new IllegalStateException();
      }
   }

   public static void glow(
      Animation var0, float var1, float var2, float var3, float var4, float var5, Color var6, float var7
   ) {
      if (!(var7 <= 0.01F)) {
         Il11Il111I11lIl1I1I.II1Il11l111II11IIl(
            l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(var0.getMatrices()),
            var1,
            var2,
            var3,
            var4,
            (int)MenuTheme.px(24.0F),
            II1Il11l111II11IIl.RenderScreenEvent(var5),
            lIIl11l111lIIl1ll.IIlIlll11I1III1IIlIl111111ll(var6.I1lllIIlIlll(var7))
         );
      }
   }

   public static void plate(Animation var0, float var1, float var2, float var3, float var4, float var5, Color var6) {
      var0.drawRoundedRect(var1, var2, var3, var4, II1Il11l111II11IIl.RenderScreenEvent(var5), var6);
   }

   public static void card(Animation var0, float var1, float var2, float var3, float var4, float var5) {
      card(var0, var1, var2, var3, var4, var5, MenuTheme.panel(), null);
   }

   public static void setMenuSource(GpuTextureView var0) {
      menuSource = var0;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private MenuSurface() {
   }
}
