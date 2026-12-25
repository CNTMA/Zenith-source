package org.zenith.client.screens.override.main.page;

import org.zenith.utility.render.display.base.Animation;
import org.zenith.utility.render.display.base.MojangApi;

public interface MainMenuPage {
   default void onHide() {
   }

   default void update() {
   }

   default boolean mouseDragged(double var1, double var3, int var5) {
      return false;
   }

   default float footerWidth() {
      return this.contentWidth();
   }

   default void onShow() {
   }

   void render(Animation var1, float var2, float var3, MojangApi var4);

   void layout(MojangApi var1);

   default void renderFooter(Animation var1, float var2, float var3, MojangApi var4) {
   }

   default boolean charTyped(char var1, int var2) {
      return false;
   }

   float contentWidth();

   default boolean mouseReleased(double var1, double var3, int var5) {
      return false;
   }

   default float footerHeight() {
      return 0.0F;
   }

   default boolean mouseScrolled(double var1, double var3, double var5) {
      return false;
   }

   default boolean keyPressed(int var1, int var2, int var3) {
      return false;
   }

   float contentHeight_R1();

   default boolean mouseClicked(double var1, double var3, int var5) {
      return false;
   }

   default void tick() {
   }
}
