package org.zenith.client.screens.override.particle;

import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.EventTarget;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.util.Window;
import net.minecraft.util.Identifier;
import org.zenith.Color;
import org.zenith.I111lIlIllIl11Il11l;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.IlI111l1l1IlllIIl111I1Il1IIl;
import org.zenith.l11llIIll11l11I1IIllIll1;
import org.zenith.Globals;
import org.zenith.lll1IIll1Il1lIIIIIllI11I1l1l1;
import org.zenith.utility.render.display.base.Animation;

public class MenuParticleRenderer implements Globals {
   private static final Identifier GLOW = II1Il11l111II11IIl.II1Il11l111II11IIl("textures/glow.png");
   private final List<MenuParticleRenderer.MenuParticle> particles = new ArrayList<>();
   private static final int __avt = __aetherealVaultGate();

   public void renderParticles(Animation var1, float var2) {
      Color var3 = II1Il11l111II11IIl.l1I1IlllIlI()
         .MojangApi()
         .getCurrentStyle()
         .getPrimaryColor()
         .lI11lIl11Il11111llll()
         .IlI11I1llI1IIlIIIIlII1l1(255);
      Window var4 = GC.getWindow();
      float var5 = var4.getScaledWidth();
      float var6 = var4.getScaledHeight();
      Color var7 = Color.Sa.IllI1l1l1(var3, 0.55F);

      for (MenuParticleRenderer.MenuParticle var9 : this.particles) {
         var9.update(var5, var6, var1.getDelta());
         int var10 = (int)(var9.alpha * 180.0F);
         Color var11 = var7.IlI11I1llI1IIlIIIIlII1l1((int)(var10 * var2));
         var1.drawTexture(GLOW, var9.x, var9.y, var9.size, var9.size, var11);
      }
   }

   public void renderParticles(Animation var1) {
      this.renderParticles(var1, 1.0F);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @EventTarget
   public void resize(lll1IIll1Il1lIIIIIllI11I1l1l1 var1) {
      if (__avt == 23070) {
         this.init();
      } else {
         throw new IllegalStateException();
      }
   }

   public MenuParticleRenderer() {
      for (int var1 = 0; var1 < 100; var1++) {
         this.particles.add(new MenuParticleRenderer.MenuParticle(1920.0F, 1080.0F, true));
      }

      EventManager.register(this);
   }

   public void init() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      this.particles.clear();

      for (int var1 = 0; var1 < 100; var1++) {
         this.particles.add(new MenuParticleRenderer.MenuParticle(GC.getWindow().getScaledWidth(), GC.getWindow().getScaledHeight(), true));
      }
   }

   public static void renderBackgroundAndParticles(Animation var0) {
      Window var1 = GC.getWindow();
      float var2 = var1.getScaledWidth();
      float var3 = var1.getScaledHeight();
      Color var4 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle().getPrimaryColor().lI11lIl11Il11111llll();
      Color var5 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle().getSecondaryPrimaryColor().lI11lIl11Il11111llll();
      IlI111l1l1IlllIIl111I1Il1IIl.II1Il11l111II11IIl(l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(var0.getMatrices()), var2, var3, var4, var5, 1.0F);
      II1Il11l111II11IIl.l1I1IlllIlI().l11II1IIl1IIlIll1IIl().renderParticles(var0, getScreenFadeProgress());
   }

   public static float getScreenFadeProgress() {
      Screen var0 = GC.currentScreen;
      if (var0 == null) {
         return 1.0F;
      }

      I111lIlIllIl11Il11l var1 = (I111lIlIllIl11Il11l)var0;
      long var2 = var1.zenithDLC$callGetStartTime();
      long var4 = System.currentTimeMillis();
      float var6 = (float)(var4 - var2) / 200.0F;
      return Math.max(0.0F, Math.min(1.0F, var6));
   }

   class MenuParticle {
      public float x;
      public float y;
      public float size;
      public float speed;
      public float time;
      public float maxTime;
      public float alpha;
      private static final int __avt = 23070;

      public void update(float var1, float var2, float var3) {
         if (__avt == 23070) {
            this.x = this.x + this.speed * var3;
            this.y = this.y + this.speed * var3;
            this.time += var3;
            float var4 = this.maxTime * 0.2F;
            if (this.time < var4) {
               this.alpha = this.time / var4;
            } else if (this.time > this.maxTime - var4) {
               this.alpha = (this.maxTime - this.time) / var4;
            } else {
               this.alpha = 1.0F;
            }

            this.alpha = Math.max(0.0F, Math.min(1.0F, this.alpha));
            if (this.time >= this.maxTime || this.x > var1 + 50.0F || this.y > var2 + 50.0F) {
               this.reset(var1, var2, false);
            }
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public void reset(float var1, float var2, boolean var3) {
         if (__avt == 23070) {
            this.size = 2 + (int)(Math.random() * 4.0);
            this.speed = 2.0F + (float)(Math.random() * 0.8F);
            this.maxTime = 100.0F + (float)(Math.random() * 200.0);
            this.time = var3 ? (float)(Math.random() * this.maxTime) : 0.0F;
            if (var3) {
               this.x = (float)(Math.random() * var1);
               this.y = (float)(Math.random() * var2);
            } else if (Math.random() > 0.5) {
               this.x = -20.0F;
               this.y = (float)(Math.random() * var2);
            } else {
               this.x = (float)(Math.random() * var1);
               this.y = -20.0F;
            }
         } else {
            throw new IllegalStateException();
         }
      }

      public MenuParticle(float var2, float var3, boolean var4) {
         this.reset(var2, var3, var4);
      }
   }
}
