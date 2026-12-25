package org.zenith;

import java.util.function.Consumer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.text.Text;

public final class Il1111IIl1I1lll1I11IlI extends InventoryScreen {
   private final Screen III1IlI1lI1ll1IlllII11I1lIll1;
   private final Consumer<Item> II1I11II11I1l;
   private static final int __avt = 23070;

   public boolean mouseClicked(Click click, boolean doubled) {
      if (__avt == 23070) {
         if (this.focusedSlot != null && this.focusedSlot.hasStack()) {
            this.II1I11II11I1l.accept(this.focusedSlot.getStack().getItem());
            this.close();
         }

         return true;
      } else {
         throw new IllegalStateException();
      }
   }

   public boolean mouseReleased(Click click) {
      return true;
   }

   public Il1111IIl1I1lll1I11IlI(ClientPlayerEntity var1, Screen var2, Consumer<Item> var3) {
      super(var1);
      this.III1IlI1lI1ll1IlllII11I1lIll1 = var2;
      this.II1I11II11I1l = var3;
   }

   protected void drawForeground(DrawContext context, int mouseX, int mouseY) {
      if (__avt == 23070) {
         context.drawText(
            this.textRenderer,
            Text.literal(II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate("module.spider.chooseItem")),
            this.titleX,
            this.titleY,
            -12566464,
            false
         );
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public boolean keyPressed(KeyInput input) {
      if (input.isEscape()) {
         this.close();
      }

      return true;
   }

   public boolean mouseDragged(Click click, double offsetX, double offsetY) {
      return true;
   }

   public void close() {
      MinecraftClient.getInstance().setScreen(this.III1IlI1lI1ll1IlllII11I1lIll1);
   }
}
