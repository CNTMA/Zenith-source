package org.zenith.client.screens.override.button;

import net.minecraft.client.input.KeyInput;
import org.zenith.ll1111Il1l1l1lII111;
import org.zenith.utility.render.display.base.Animation;
import org.zenith.utility.render.display.base.l1I1IlllIlI;

public abstract class ButtonScreen {
   protected l1I1IlllIlI bounds;
   private static final int __avt = 23070;

   public void onMouseClicked(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      if (this.bounds.contains(var1, var3)) {
         this.onClick(var1, var3, var5);
      }
   }

   public void render(Animation var1, float var2, float var3, float var4, float var5) {
      if (__avt == 23070) {
         this.bounds.setX(var4);
         this.bounds.setY(var5);
      } else {
         throw new IllegalStateException();
      }
   }

   public void onMouseDragged(double var1, double var3, ll1111Il1l1l1lII111 var5, double var6, double var8) {
   }

   public float getHeight() {
      return this.bounds.getHeight();
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      return false;
   }

   public abstract void onClick(double var1, double var3, ll1111Il1l1l1lII111 var5);

   public boolean keyPressed(int var1, int var2, int var3) {
      return false;
   }

   public boolean keyPressed(KeyInput var1) {
      return this.keyPressed(var1.key(), var1.scancode(), var1.modifiers());
   }

   public void onMouseReleased(double var1, double var3, ll1111Il1l1l1lII111 var5) {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   protected ButtonScreen(float var1, float var2) {
      this.bounds = new l1I1IlllIlI(0.0F, 0.0F, var1, var2);
   }

   public float getWidth() {
      if (__avt == 23070) {
         return this.bounds.getWidth();
      } else {
         throw new IllegalStateException();
      }
   }
}
