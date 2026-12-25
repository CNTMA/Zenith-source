package org.zenith.base.figura.model.rendertasks;

import java.util.Locale;
import net.minecraft.class_10444;
import net.minecraft.class_11659;
import net.minecraft.class_1309;
import net.minecraft.class_1799;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_811;
import org.luaj.vm2.LuaError;
import org.zenith.base.figura.avatar.Avatar;
import org.zenith.base.figura.lua.LuaNotNil;
import org.zenith.base.figura.lua.LuaWhitelist;
import org.zenith.base.figura.lua.docs.LuaMethodDoc;
import org.zenith.base.figura.lua.docs.LuaMethodOverload;
import org.zenith.base.figura.lua.docs.LuaTypeDoc;
import org.zenith.base.figura.model.FiguraModelPart;
import org.zenith.base.figura.utils.LuaUtils;

@LuaWhitelist
@LuaTypeDoc(name = "ItemTask", value = "item_task")
public class ItemTask extends RenderTask {
   private class_1799 item;
   private class_811 displayMode = class_811.field_4315;
   private boolean left = false;
   private final class_10444 renderState = new class_10444();
   private int cachedComplexity;

   public ItemTask(String name, Avatar owner, FiguraModelPart parent) {
      super(name, owner, parent);
   }

   @Override
   public void render(class_4587 poseStack, class_11659 queue, class_4597 buffer, int light, int overlay) {
      poseStack.method_22905(-16.0F, 16.0F, -16.0F);
      class_1309 var10000;
      if (this.owner.renderer.entity instanceof class_1309 living) {
         var10000 = living;
      } else {
         var10000 = null;
      }

      int newLight = this.customization.light != null ? this.customization.light : light;
      int newOverlay = this.customization.overlay != null ? this.customization.overlay : overlay;
      int seed = var10000 != null ? var10000.method_5628() + this.displayMode.ordinal() : 0;
      class_310 client = class_310.method_1551();
      client.method_65386().method_65598(this.renderState, this.item, this.displayMode, client.field_1687, var10000, seed);
      this.renderState.method_65604(poseStack, queue, newLight, newOverlay, 0);
   }

   @Override
   public int getComplexity() {
      return this.cachedComplexity;
   }

   @Override
   public boolean shouldRender() {
      return super.shouldRender() && this.item != null && !this.item.method_7960();
   }

   @LuaWhitelist
   @LuaMethodDoc(
      overloads = {
            @LuaMethodOverload(argumentTypes = String.class, argumentNames = "item"),
            @LuaMethodOverload(argumentTypes = class_1799.class, argumentNames = "item")
      },
      aliases = "item",
      value = "item_task.set_item"
   )
   public ItemTask setItem(Object item) {
      this.item = LuaUtils.parseItemStack("item", item);
      this.cachedComplexity = this.item.method_7960() ? 0 : 4;
      return this;
   }

   @LuaWhitelist
   public ItemTask item(Object item) {
      return this.setItem(item);
   }

   @LuaWhitelist
   @LuaMethodDoc("item_task.get_display_mode")
   public String getDisplayMode() {
      return this.displayMode.name();
   }

   @LuaWhitelist
   @LuaMethodDoc(
      overloads = @LuaMethodOverload(argumentTypes = String.class, argumentNames = "displayMode"),
      aliases = "displayMode",
      value = "item_task.set_display_mode"
   )
   public ItemTask setDisplayMode(@LuaNotNil String mode) {
      try {
         this.displayMode = class_811.valueOf(mode.toUpperCase(Locale.US));
         this.left = this.displayMode == class_811.field_4321 || this.displayMode == class_811.field_4323;
         return this;
      } catch (Exception var3) {
         throw new LuaError("Illegal display mode: \"" + mode + "\".");
      }
   }

   @LuaWhitelist
   public ItemTask displayMode(@LuaNotNil String mode) {
      return this.setDisplayMode(mode);
   }

   @Override
   public String toString() {
      return this.name + " (Item Render Task)";
   }
}
