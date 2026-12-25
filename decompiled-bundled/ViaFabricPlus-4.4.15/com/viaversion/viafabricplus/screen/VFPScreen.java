package com.viaversion.viafabricplus.screen;

import com.viaversion.viafabricplus.ViaFabricPlusImpl;
import java.awt.Color;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_403;
import net.minecraft.class_407;
import net.minecraft.class_4185;
import net.minecraft.class_437;
import net.minecraft.class_7077;
import net.minecraft.class_4185.class_4241;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3x2fStack;

public class VFPScreen extends class_437 {
   private static final String MOD_URL = "https://github.com/ViaVersion/ViaFabricPlus";
   private final boolean backButton;
   public class_437 prevScreen;
   private class_2561 subtitle;
   private class_4241 subtitlePressAction;
   private class_7077 subtitleWidget;

   public VFPScreen(String title, boolean backButton) {
      this(class_2561.method_30163(title), backButton);
   }

   public VFPScreen(class_2561 title, boolean backButton) {
      super(title);
      this.backButton = backButton;
   }

   public void setupDefaultSubtitle() {
      this.setupUrlSubtitle("https://github.com/ViaVersion/ViaFabricPlus");
   }

   public void setupUrlSubtitle(String subtitle) {
      this.setupSubtitle(class_2561.method_30163(subtitle), class_407.method_49625(this, subtitle));
   }

   public void setupSubtitle(@Nullable class_2561 subtitle) {
      this.setupSubtitle(subtitle, null);
   }

   public void setupSubtitle(@Nullable class_2561 subtitle, @Nullable class_4241 subtitlePressAction) {
      this.subtitlePressAction = subtitlePressAction;
      if (this.subtitleWidget != null) {
         this.method_37066(this.subtitleWidget);
         this.subtitleWidget = null;
      }

      if (subtitlePressAction == null) {
         this.subtitle = subtitle;
      } else {
         this.subtitle = null;
         int subtitleWidth = this.field_22793.method_27525(subtitle);
         this.method_37063(
            this.subtitleWidget = new class_7077(
               this.field_22789 / 2 - subtitleWidth / 2, (9 + 2) * 2 + 3, subtitleWidth, 9 + 2, subtitle, subtitlePressAction, this.field_22793
            )
         );
      }
   }

   public void open(class_437 prevScreen) {
      this.prevScreen = prevScreen;
      setScreen(this);
   }

   public class_437 get(class_437 prevScreen) {
      this.prevScreen = prevScreen;
      return this;
   }

   public static void setScreen(class_437 screen) {
      class_310 client = class_310.method_1551();
      client.execute(() -> client.method_1507(screen));
   }

   protected void method_25426() {
      if (this.backButton) {
         this.method_37063(
            class_4185.method_46430(class_2561.method_30163("<-"), button -> this.method_25419()).method_46433(5, 5).method_46437(20, 20).method_46431()
         );
      }
   }

   public void addRefreshButton(Runnable click) {
      this.method_37063(class_4185.method_46430(class_2561.method_43471("base.viafabricplus.refresh"), button -> {
         click.run();
         this.field_22787.method_1507(this);
      }).method_46433(this.field_22789 - 60 - 5, 5).method_46437(60, 20).method_46431());
   }

   public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
      super.method_25394(context, mouseX, mouseY, delta);
      this.renderTitle(context);
   }

   public void method_25419() {
      if (this.prevScreen instanceof VFPScreen vfpScreen) {
         vfpScreen.open(vfpScreen.prevScreen);
      } else {
         class_310.method_1551().method_1507(this.prevScreen);
      }
   }

   public void renderTitle(class_332 context) {
      Matrix3x2fStack matrices = context.method_51448();
      matrices.pushMatrix();
      matrices.scale(2.0F, 2.0F);
      context.method_25300(this.field_22793, "ViaFabricPlus", this.field_22789 / 4, 3, Color.ORANGE.getRGB());
      matrices.popMatrix();
      this.renderSubtitle(context);
   }

   public void renderSubtitle(class_332 context) {
      if (this.subtitle != null && this.subtitlePressAction == null) {
         int startY = (9 + 2) * 2 + 3;
         context.method_27534(this.field_22793, this.subtitle, this.field_22789 / 2, this.subtitleCentered() ? this.field_22790 / 2 - startY : startY, -1);
      }
   }

   protected boolean subtitleCentered() {
      return false;
   }

   public void renderScreenTitle(class_332 context) {
      context.method_27534(this.field_22793, this.field_22785, this.field_22789 / 2, 70, 16777215);
   }

   @Nullable
   public class_2561 getSubtitle() {
      return this.subtitle;
   }

   @Nullable
   public class_7077 getSubtitleWidget() {
      return this.subtitleWidget;
   }

   public static void showErrorScreen(class_2561 title, Throwable throwable, class_437 next) {
      ViaFabricPlusImpl.INSTANCE.getLogger().error("Something went wrong!", throwable);
      class_310 client = class_310.method_1551();
      client.execute(
         () -> client.method_1507(
            new class_403(
               () -> client.method_1507(next),
               title,
               class_2561.method_43471("base.viafabricplus.something_went_wrong").method_27693("\n" + throwable.getMessage()),
               class_2561.method_43471("base.viafabricplus.cancel"),
               false
            )
         )
      );
   }
}
