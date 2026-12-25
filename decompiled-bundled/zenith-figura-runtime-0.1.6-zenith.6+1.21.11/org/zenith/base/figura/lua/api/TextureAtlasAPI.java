package org.zenith.base.figura.lua.api;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1058;
import net.minecraft.class_1059;
import net.minecraft.class_2960;
import org.zenith.base.figura.lua.LuaNotNil;
import org.zenith.base.figura.lua.LuaWhitelist;
import org.zenith.base.figura.lua.docs.LuaMethodDoc;
import org.zenith.base.figura.lua.docs.LuaMethodOverload;
import org.zenith.base.figura.lua.docs.LuaTypeDoc;
import org.zenith.base.figura.math.vector.FiguraVec4;
import org.zenith.base.figura.mixin.render.TextureAtlasAccessor;
import org.zenith.base.figura.utils.LuaUtils;

@LuaWhitelist
@LuaTypeDoc(name = "TextureAtlas", value = "texture_atlas")
public class TextureAtlasAPI {
   private final class_1059 atlas;

   public TextureAtlasAPI(class_1059 atlas) {
      this.atlas = atlas;
   }

   @LuaWhitelist
   @LuaMethodDoc("texture_atlas.list_sprites")
   public List<String> listSprites() {
      List<String> list = new ArrayList<>();

      for (class_2960 res : ((TextureAtlasAccessor)this.atlas).figura$getTexturesByName().keySet()) {
         list.add(res.toString());
      }

      return list;
   }

   @LuaWhitelist
   @LuaMethodDoc(overloads = @LuaMethodOverload(argumentTypes = String.class, argumentNames = "path"), value = "texture_atlas.get_sprite_uv")
   public FiguraVec4 getSpriteUV(@LuaNotNil String sprite) {
      class_2960 spriteLocation = LuaUtils.parsePath(sprite);
      class_1058 s = this.atlas.method_4608(spriteLocation);
      return FiguraVec4.of(s.method_4594(), s.method_4593(), s.method_4577(), s.method_4575());
   }

   @LuaWhitelist
   @LuaMethodDoc("texture_atlas.get_width")
   public int getWidth() {
      return this.atlas.method_68004().getWidth(0);
   }

   @LuaWhitelist
   @LuaMethodDoc("texture_atlas.get_height")
   public int getHeight() {
      return this.atlas.method_68004().getHeight(0);
   }

   @Override
   public String toString() {
      return "TextureAtlas (" + this.atlas.method_24106() + ")";
   }
}
