package org.zenith.client.screens.nlgui.elements;

import net.minecraft.util.math.MathHelper;
import org.zenith.Color;
import org.zenith.utility.render.display.base.Animation;
import org.zenith.utility.render.display.base.MojangApi;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@Allow2Generation(level = GenerationLevel.FAST)
public final class Scrollbar {
   public static final float MIN_THUMB = 12.0F;
   private static final float GRAB = 3.0F;
   private MojangApi track;
   private MojangApi thumb;
   private float span;
   private float travel;
   private boolean dragging;
   private float grab;
   private static final int __avt = 23070;

   private float scrollAt(double var1) {
      if (this.travel <= 0.0F) {
         return 0.0F;
      }

      float var3 = MathHelper.clamp((float)(var1 - this.grab - this.track.WeatherPresets()) / this.travel, 0.0F, 1.0F);
      return -var3 * this.span;
   }

   public void clear() {
      this.track = null;
      this.thumb = null;
      this.span = 0.0F;
      this.travel = 0.0F;
      this.dragging = false;
   }

   public float onMouseClicked(double var1, double var3) {
      if (this.track != null && this.thumb != null && this.track.contains(var1, var3)) {
         this.dragging = true;
         if (var3 >= this.thumb.WeatherPresets() && var3 <= this.thumb.WeatherPresets() + this.thumb.height()) {
            this.grab = (float)(var3 - this.thumb.WeatherPresets());
            return Float.NaN;
         } else {
            this.grab = this.thumb.height() / 2.0F;
            return this.scrollAt(var3);
         }
      } else {
         return Float.NaN;
      }
   }

   public void render(Animation var1, float var2, float var3, float var4, float var5, float var6, Color var7) {
      if (__avt == 23070) {
         this.render(var1, var2, var3, var4, var5, var5, var6, var7);
      } else {
         throw new IllegalStateException();
      }
   }

   public boolean onMouseDragged() {
      return false;
   }

   public float onMouseDragged(double var1) {
      return this.dragging ? this.scrollAt(var1) : Float.NaN;
   }

   public void release() {
      this.dragging = false;
   }

   public boolean isDragging() {
      return this.dragging;
   }

   public void render(Animation var1, float var2, float var3, float var4, float var5, float var6, float var7, Color var8) {
      if (__avt == 23070) {
         if (!(var5 <= var4) && !(var4 <= 0.0F) && var8.I1I111Il11l11lIlIll11I11l() != 0) {
            float var9 = MathHelper.clamp(var4 * (var4 / var5), Math.min(12.0F, var4), var4);
            this.span = Math.max(0.0F, var6 - var4);
            this.travel = Math.max(0.0F, var4 - var9);
            float var10 = this.span > 0.0F ? MathHelper.clamp(-var7 / this.span, 0.0F, 1.0F) : 0.0F;
            float var11 = var3 + this.travel * var10;
            if (this.span > 0.0F) {
               this.track = new MojangApi(var2 - 3.0F, var3, 7.0F, var4);
               this.thumb = new MojangApi(var2, var11, 1.0F, var9);
            } else {
               this.clear();
            }

            var1.drawRect(var2, var11, 1.0F, var9, var8);
         } else {
            this.clear();
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
