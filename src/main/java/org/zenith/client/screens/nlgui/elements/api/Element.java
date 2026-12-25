package org.zenith.client.screens.nlgui.elements.api;

import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import org.zenith.Globals;
import org.zenith.ll1111Il1l1l1lII111;

public abstract class Element implements Globals {
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public abstract float getHeight();

   public boolean keyPressed(KeyInput var1) {
      if (__avt == 23070) {
         return this.keyPressed(var1.key(), var1.scancode(), var1.modifiers());
      } else {
         throw new IllegalStateException();
      }
   }

   public boolean charTyped(CharInput var1) {
      return this.charTyped((char)var1.codepoint(), var1.modifiers());
   }

   public boolean isVisible() {
      if (__avt == 23070) {
         return true;
      } else {
         throw new IllegalStateException();
      }
   }

   public boolean keyPressed(int var1, int var2, int var3) {
      return false;
   }

   public abstract String getName();

   public abstract boolean onMouseClicked(double var1, double var3, ll1111Il1l1l1lII111 var5);

   public boolean charTyped(char var1, int var2) {
      return false;
   }

   public void onMouseReleased(double var1, double var3, ll1111Il1l1l1lII111 var5) {
   }

   public abstract float getWidth();
}
