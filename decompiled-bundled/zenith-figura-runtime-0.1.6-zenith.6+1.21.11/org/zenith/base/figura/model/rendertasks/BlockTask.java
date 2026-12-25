package org.zenith.base.figura.model.rendertasks;

import net.minecraft.class_10889;
import net.minecraft.class_11659;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_5819;
import org.zenith.base.figura.avatar.Avatar;
import org.zenith.base.figura.lua.LuaWhitelist;
import org.zenith.base.figura.lua.api.world.BlockStateAPI;
import org.zenith.base.figura.lua.docs.LuaMethodDoc;
import org.zenith.base.figura.lua.docs.LuaMethodOverload;
import org.zenith.base.figura.lua.docs.LuaTypeDoc;
import org.zenith.base.figura.model.FiguraModelPart;
import org.zenith.base.figura.utils.LuaUtils;

@LuaWhitelist
@LuaTypeDoc(name = "BlockTask", value = "block_task")
public class BlockTask extends RenderTask {
   private class_2680 block;
   private int cachedComplexity;

   public BlockTask(String name, Avatar owner, FiguraModelPart parent) {
      super(name, owner, parent);
   }

   @Override
   public void render(class_4587 poseStack, class_11659 queue, class_4597 buffer, int light, int overlay) {
      poseStack.method_22905(16.0F, 16.0F, 16.0F);
      int newLight = this.customization.light != null ? this.customization.light : light;
      int newOverlay = this.customization.overlay != null ? this.customization.overlay : overlay;
      queue.method_73481(poseStack, this.block, newLight, newOverlay, 0);
   }

   @Override
   public int getComplexity() {
      return this.cachedComplexity;
   }

   @Override
   public boolean shouldRender() {
      return super.shouldRender() && this.block != null && !this.block.method_26215();
   }

   @LuaWhitelist
   @LuaMethodDoc(
      overloads = {
            @LuaMethodOverload(argumentTypes = String.class, argumentNames = "block"),
            @LuaMethodOverload(argumentTypes = BlockStateAPI.class, argumentNames = "block")
      },
      aliases = "block",
      value = "block_task.set_block"
   )
   public BlockTask setBlock(Object block) {
      this.block = LuaUtils.parseBlockState("block", block);
      class_310 client = class_310.method_1551();
      class_5819 random = client.field_1687 != null ? client.field_1687.field_9229 : class_5819.method_43047();
      this.cachedComplexity = 0;

      for (class_10889 part : client.method_1541().method_3349(this.block).method_68512(random)) {
         this.cachedComplexity = this.cachedComplexity + part.method_68509(null).size();

         for (class_2350 dir : class_2350.values()) {
            this.cachedComplexity = this.cachedComplexity + part.method_68509(dir).size();
         }
      }

      return this;
   }

   @LuaWhitelist
   public BlockTask block(Object block) {
      return this.setBlock(block);
   }

   @Override
   public String toString() {
      return this.name + " (Block Render Task)";
   }
}
