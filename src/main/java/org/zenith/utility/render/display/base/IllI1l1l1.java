package org.zenith.utility.render.display.base;

import lombok.Generated;
import net.minecraft.client.input.CharInput;
import org.zenith.Globals;
import org.zenith.ll1111Il1l1l1lII111;

public abstract class IllI1l1l1 implements Globals {
   protected float x;
   protected float y;
   protected float width;
   protected float height;
   private static final int __avt = 23070;

   @Generated
   public void setX(float var1) {
      this.x = var1;
   }

   public void onMouseReleased(double var1, double var3, ll1111Il1l1l1lII111 var5) {
   }

   @Generated
   public float getHeight() {
      return this.height;
   }

   public void I111IIll11l(float var1, float var2, float var3, float var4) {
      this.x = var1;
      this.y = var2;
      this.width = var3;
      this.height = var4;
   }

   public boolean getX(Animation var1) {
      return false;
   }

   @Generated
   public void setY(float var1) {
      this.y = var1;
   }

   protected IllI1l1l1() {
      this(0.0F, 0.0F, 0.0F, 0.0F);
   }

   public boolean CloudManager(double var1, double var3) {
      return I1lIIII1III1lIlIl1l.l1I1IlllIlI(this.x, this.y, this.width, this.height, var1, var3);
   }

   @Generated
   public float getX() {
      return this.x;
   }

   public boolean charTyped(char var1, int var2) {
      return false;
   }

   public void l1IIIIl1lII1IlIIIll1(int var1, int var2, int var3) {
   }

   @Generated
   public void setWidth(float var1) {
      this.width = var1;
   }

   public void I1lIIII1III1lIlIl1l(Animation var1) {
   }

   public void MojangApi(double var1, double var3, double var5, double var7) {
   }

   public boolean charTyped(CharInput var1) {
      return this.charTyped((char)var1.codepoint(), var1.modifiers());
   }

   protected abstract void l1IIl11lI(Animation var1);

   public void llI1l111111I1lll1IIl11lllIIl1(float var1, float var2) {
      this.x = var1;
      this.y = var2;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void lIIl11l111lIIl1ll(Animation var1) {
      if (__avt == 23070) {
         this.I1lIIII1III1lIlIl1l(var1);
         this.l1IIl11lI(var1);
      } else {
         throw new IllegalStateException();
      }
   }

   public void onMouseClicked(double var1, double var3, ll1111Il1l1l1lII111 var5) {
   }

   @Generated
   public float getY() {
      return this.y;
   }

   @Generated
   public void setHeight(float var1) {
      this.height = var1;
   }

   public void l1l1Il11IlI1Il1l1II1() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }
   }

   @Generated
   public float getWidth() {
      return this.width;
   }

   public boolean MojangApi(Animation var1) {
      return this.IlI11II1l1Ill1lllIl1(var1.getMouseX(), var1.getMouseY());
   }

   public boolean IlI11II1l1Ill1lllIl1(float var1, float var2) {
      return I1lIIII1III1lIlIl1l.l1I1IlllIlI(this.x, this.y, this.width, this.height, var1, var2);
   }

   protected IllI1l1l1(float var1, float var2, float var3, float var4) {
      this.x = var1;
      this.y = var2;
      this.width = var3;
      this.height = var4;
   }
}
