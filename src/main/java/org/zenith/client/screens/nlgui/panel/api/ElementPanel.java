package org.zenith.client.screens.nlgui.panel.api;

import java.util.List;
import org.zenith.ll1111Il1l1l1lII111;
import org.zenith.client.screens.nlgui.elements.api.Element;
import org.zenith.utility.render.display.base.Animation;
import org.zenith.utility.render.display.base.MojangApi;

public abstract class ElementPanel extends Panel {
   private static final int __avt = 23070;

   public float getContentWidth() {
      return 380.0F;
   }

   public void hasLeftColumn(Animation var1, int var2, int var3, float var4, float var5, float var6, float var7, float var8) {
   }

   public boolean isRender() {
      return false;
   }

   public void renderHeaderActions(Animation var1, int var2, int var3, float var4, float var5, float var6, float var7) {
   }

   public abstract List<? extends Element> getElements();

   public boolean isHeaderSearchOnly() {
      return false;
   }

   public boolean hasLeftColumn() {
      return false;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public float getButtonWidth() {
      if (__avt == 23070) {
         return 0.0F;
      } else {
         throw new IllegalStateException();
      }
   }

   public boolean onMouseDragged(double var1, double var3, int var5, double var6, double var8) {
      return false;
   }

   public void closeRightDrawer() {
   }

   public MojangApi getRightPanelBlurBounds(float var1, float var2, float var3, float var4) {
      return null;
   }

   public float getRightPanelBlurProgress(float var1, float var2) {
      return var1 * var2;
   }

   public abstract void close();

   public void renderLeftColumn(Animation var1, int var2, int var3, float var4, float var5, float var6, float var7, float var8) {
   }

   public void renderRightPanel(Animation var1, int var2, int var3, float var4, float var5, float var6, float var7) {
   }

   public float extraWidth() {
      return 0.0F;
   }

   public void tick() {
   }

   public float getHeaderTitleWidth() {
      return 0.0F;
   }

   public float getHeaderActionsWidth() {
      return 0.0F;
   }

   public boolean onHeaderActionsClicked(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      return false;
   }

   public boolean hasHeaderSearch() {
      return true;
   }

   public void renderHeaderButtons(Animation var1, int var2, int var3, float var4, float var5, float var6, float var7, float var8) {
   }

   public void renderPriority(Animation var1, int var2, int var3, float var4, float var5, float var6) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }
   }

   public boolean onHeaderButtonsClicked(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      return false;
   }

   public abstract void renderHeader(Animation var1, int var2, int var3, float var4, float var5, float var6, float var7);

   public boolean isRightDrawerOpen() {
      return false;
   }
}
