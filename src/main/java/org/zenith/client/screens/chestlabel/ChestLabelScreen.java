package org.zenith.client.screens.chestlabel;

import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.client.modules.impl.player.ChestSorter;
import org.zenith.client.modules.impl.player.l1lll11l1l;
import org.zenith.client.modules.impl.render.ChestLabels;

public final class ChestLabelScreen extends Screen {
   private static final int COLUMNS = 4;
   private static final int GRID_BUTTON = 78;
   private final ChestLabels.IllI1l1l1 target;
   private final String initialText;
   private int colorIndex;
   private TextFieldWidget field;
   private int gridTop;
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      super.render(context, mouseX, mouseY, deltaTicks);
      context.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, this.field.getY() - 14, -1);
      context.drawCenteredTextWithShadow(
         this.textRenderer, Text.literal("Или одним кликом — метка для ChestSorter:"), this.width / 2, this.gridTop - 12, -6250336
      );
   }

   public void lambda$init$1(ChestLabelScreen.Quick var1, ButtonWidget var2) {
   }

   private Text colorText() {
      return Text.literal("Цвет ").append(Text.literal("■■■").withColor(ChestLabels.aS[this.colorIndex] & 16777215));
   }

   private static List<ChestLabelScreen.Quick> quickLabels() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      ArrayList var0 = new ArrayList();

      for (ChestSorter.IllI1l1l1 var2 : ChestSorter.I111I1Ill1I1I1l11l11I11I1111Il.quickLabels()) {
         var0.add(new ChestLabelScreen.Quick(var2.name(), var2.color()));
      }

      return var0;
   }

   public boolean keyPressed(KeyInput input) {
      if (input.isEnter()) {
         this.save();
         return true;
      } else {
         return super.keyPressed(input);
      }
   }

   public ChestLabelScreen(ChestLabels.IllI1l1l1 var1, String var2, int var3) {
      super(Text.literal("Табличка сундука"));
      this.target = var1;
      this.initialText = var2 == null ? "" : var2;
      this.colorIndex = Math.floorMod(var3, ChestLabels.aS.length);
   }

   private void save() {
      ChestLabels.aR.II1Il11l111II11IIl(this.target, this.field.getText(), this.colorIndex);
      this.close();
   }

   public boolean shouldPause() {
      return false;
   }

   protected void init() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      short var1 = 324;
      int var2 = this.width / 2 - var1 / 2;
      List var3 = quickLabels();
      int var4 = (var3.size() + 1 + 4 - 1) / 4;
      int var5 = 68 + var4 * 22;
      int var6 = Math.max(28, this.height / 2 - var5 / 2);
      this.field = new TextFieldWidget(this.textRenderer, var2, var6, var1, 20, Text.literal("Подпись"));
      this.field.setMaxLength(48);
      this.field.setText(this.initialText);
      this.addDrawableChild(this.field);
      this.setInitialFocus(this.field);
      int var7 = (var1 - 8) / 3;
      this.addDrawableChild(ButtonWidget.builder(this.colorText(), var1x -> {
         this.colorIndex = (this.colorIndex + 1) % ChestLabels.aS.length;
         var1x.setMessage(this.colorText());
      }).dimensions(var2, var6 + 26, var7, 20).build());
      this.addDrawableChild(ButtonWidget.builder(Text.literal("Сохранить"), var1x -> this.save()).dimensions(var2 + var7 + 4, var6 + 26, var7, 20).build());
      this.addDrawableChild(ButtonWidget.builder(Text.literal("Удалить"), var1x -> {
         ChestLabels.aR.II1Il11l111II11IIl(this.target, null, 0);
         this.close();
      }).dimensions(var2 + (var7 + 4) * 2, var6 + 26, var7, 20).build());
      this.gridTop = var6 + 26 + 20 + 16;

      for (int var8 = 0; var8 < var3.size(); var8++) {
         ChestLabelScreen.Quick var9 = (ChestLabelScreen.Quick)var3.get(var8);
         int var10 = var2 + var8 % 4 * 82;
         int var11 = this.gridTop + var8 / 4 * 22;
         this.addDrawableChild(ButtonWidget.builder(Text.literal(var9.name()).withColor(ChestLabels.aS[var9.color()] & 16777215), var2x -> {
            ChestLabels.aR.II1Il11l111II11IIl(this.target, var9.name(), var9.color());
            this.close();
         }).dimensions(var10, var11, 78, 20).build());
      }

      int var12 = var3.size();
      this.addDrawableChild(ButtonWidget.builder(Text.literal("＋ Новый кит"), var1x -> {
         String var2x = l1lll11l1l.l11Il1Il1IIl("Кит", null);
         l1lll11l1l.II1Il11l111II11IIl(null, new l1lll11l1l.II1Il11l111II11IIl(var2x, List.of()));
         this.client.setScreen(II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI());
         KitEditorPanel.INSTANCE.open(var2x);
      }).dimensions(var2 + var12 % 4 * 82, this.gridTop + var12 / 4 * 22, 78, 20).build());
   }

   public static final class Quick {
      private final String name;
      private final int color;
      private static final int __avt = 23070;

      @Override
      public final String toString() {
         return "Quick[" + "name=" + this.name + ", " + "color=" + this.color + "]";
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.name, this.color);
      }

      private Quick(String var1, int var2) {
         this.name = var1;
         this.color = var2;
      }
   }
}
