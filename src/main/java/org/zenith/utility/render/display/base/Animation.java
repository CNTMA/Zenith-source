package org.zenith.utility.render.display.base;

import lombok.Generated;
import net.minecraft.client.gui.DrawContext;

public class Animation extends CustomDrawContext {
   private final int mouseX;
   private final int mouseY;
   private final float delta;
   private static final int __avt = 23070;

   public static Animation of(DrawContext var0, int var1, int var2, float var3) {
      if (__avt == 23070) {
         return new Animation(var0, var1, var2, var3);
      } else {
         throw new IllegalStateException();
      }
   }

   protected Animation(DrawContext var1, int var2, int var3, float var4) {
      super(var1);
      this.mouseX = var2;
      this.mouseY = var3;
      this.delta = var4;
   }

   @Generated
   public int getMouseX() {
      if (__avt == 23070) {
         return this.mouseX;
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public float getDelta() {
      return this.delta;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Generated
   public int getMouseY() {
      return this.mouseY;
   }
}
