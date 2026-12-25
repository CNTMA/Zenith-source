package org.zenith.client.screens.nlgui.panel.api;

import org.zenith.Globals;
import org.zenith.ll1111Il1l1l1lII111;
import org.zenith.utility.render.display.base.Animation;

public abstract class Panel implements Globals {
   private static final int __avt = 23070;

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      return false;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public boolean onMouseReleased(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      if (__avt == 23070) {
         return false;
      } else {
         throw new IllegalStateException();
      }
   }

   public abstract void render(Animation var1, int var2, int var3, float var4, float var5, float var6);

   public abstract boolean onMouseClicked(double var1, double var3, ll1111Il1l1l1lII111 var5);

   public boolean keyPressed(int var1, int var2, int var3) {
      if (__avt == 23070) {
         return false;
      } else {
         throw new IllegalStateException();
      }
   }

   public boolean charTyped(char var1, int var2) {
      return false;
   }
}
