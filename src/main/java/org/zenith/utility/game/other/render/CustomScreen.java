package org.zenith.utility.game.other.render;

import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.zenith.Globals;
import org.zenith.ll1111Il1l1l1lII111;
import org.zenith.utility.render.display.base.Animation;

public abstract class CustomScreen extends Screen implements Globals {
   private static final int __avt = 23070;

   protected CustomScreen() {
      super(Text.empty());
   }

   public void onMouseDragged(double var1, double var3, ll1111Il1l1l1lII111 var5, double var6, double var8) {
   }

   public abstract void render(Animation var1, float var2, float var3);

   public void onMouseClicked(double var1, double var3, ll1111Il1l1l1lII111 var5) {
   }

   public void onMouseReleased(double var1, double var3, ll1111Il1l1l1lII111 var5) {
   }

   public final boolean mouseDragged(Click click, double offsetX, double offsetY) {
      this.onMouseDragged(click.x(), click.y(), ll1111Il1l1l1lII111.llIl1I1l1Il1IlIlI(click.button()), offsetX, offsetY);
      return super.mouseDragged(click, offsetX, offsetY);
   }

   public void tick() {
   }

   private boolean le3oI1(Click var1, double var2, double var4) {
      return false;
   }

   public final void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      if (__avt == 23070) {
         Animation var5 = Animation.of(context, mouseX, mouseY, deltaTicks);
         this.render(var5, mouseX, mouseY);
         super.render(context, mouseX, mouseY, deltaTicks);
         var5.drawDeferredElements();
      } else {
         throw new IllegalStateException();
      }
   }

   public final boolean mouseReleased(Click click) {
      this.onMouseReleased(click.x(), click.y(), ll1111Il1l1l1lII111.llIl1I1l1Il1IlIlI(click.button()));
      return super.mouseReleased(click);
   }

   public final boolean mouseClicked(Click click, boolean doubled) {
      if (__avt == 23070) {
         this.onMouseClicked(click.x(), click.y(), ll1111Il1l1l1lII111.llIl1I1l1Il1IlIlI(click.button()));
         return super.mouseClicked(click, doubled);
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
