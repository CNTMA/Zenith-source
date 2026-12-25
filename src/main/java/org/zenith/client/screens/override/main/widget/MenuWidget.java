package org.zenith.client.screens.override.main.widget;

import lombok.Generated;
import org.zenith.Animation;
import org.zenith.Ill111IlI11l;
import org.zenith.client.screens.override.main.MenuTheme;
import org.zenith.utility.render.display.base.MojangApi;

public abstract class MenuWidget {
   protected float x;
   protected float y;
   protected float width;
   protected float height;
   protected final Animation hoverAnimation = new Animation(160L, Ill111IlI11l.ll1I1II1Il);
   protected boolean hovered;
   protected boolean visible = true;
   protected boolean enabled = true;
   private static final int __avt = 23070;

   @Generated
   public float getHeight() {
      return this.height;
   }

   @Generated
   public boolean isEnabled() {
      return this.enabled;
   }

   public boolean mouseReleased(double var1, double var3, int var5) {
      return false;
   }

   @Generated
   public boolean isHovered() {
      return this.hovered;
   }

   public final void render(org.zenith.utility.render.display.base.Animation var1, float var2, float var3) {
      if (this.visible) {
         this.hovered = this.enabled && this.contains(var2, var3);
         this.hoverAnimation.II1Il11l111II11IIl(this.hovered);
         this.draw(var1, var2, var3);
      }
   }

   public boolean mouseScrolled(double var1, double var3, double var5) {
      return false;
   }

   public MojangApi bounds() {
      if (__avt == 23070) {
         return new MojangApi(this.x, this.y, this.width, this.height);
      } else {
         throw new IllegalStateException();
      }
   }

   public boolean charTyped(char var1, int var2) {
      return false;
   }

   @Generated
   public boolean isVisible() {
      return this.visible;
   }

   public void setBounds(float var1, float var2, float var3, float var4) {
      if (__avt == 23070) {
         this.x = MenuTheme.snap(var1);
         this.y = MenuTheme.snap(var2);
         this.width = MenuTheme.snap(var1 + var3) - this.x;
         this.height = MenuTheme.snap(var2 + var4) - this.y;
      } else {
         throw new IllegalStateException();
      }
   }

   protected float hover() {
      return this.hoverAnimation.I1IlII1l1l1lll();
   }

   public boolean mouseClicked(double var1, double var3, int var5) {
      return false;
   }

   @Generated
   public float getX() {
      return this.x;
   }

   @Generated
   public float getWidth() {
      return this.width;
   }

   public boolean contains(double var1, double var3) {
      return var1 >= this.x && var1 <= this.x + this.width && var3 >= this.y && var3 <= this.y + this.height;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public MenuWidget setEnabled(boolean var1) {
      this.enabled = var1;
      return this;
   }

   protected abstract void draw(org.zenith.utility.render.display.base.Animation var1, float var2, float var3);

   public MenuWidget setVisible(boolean var1) {
      this.visible = var1;
      return this;
   }

   @Generated
   public float getY() {
      return this.y;
   }

   public boolean keyPressed(int var1, int var2, int var3) {
      return false;
   }

   public boolean mouseDragged(double var1, double var3, int var5) {
      return false;
   }

   public boolean isVisible(double var1, double var3, int var5) {
      return false;
   }
}
