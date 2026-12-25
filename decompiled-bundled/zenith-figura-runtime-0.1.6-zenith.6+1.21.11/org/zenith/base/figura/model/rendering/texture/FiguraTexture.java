package org.zenith.base.figura.model.rendering.texture;

import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.TextureFormat;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Base64;
import java.util.UUID;
import net.minecraft.class_1011;
import net.minecraft.class_1049;
import net.minecraft.class_10539;
import net.minecraft.class_1084;
import net.minecraft.class_12253;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3300;
import org.jetbrains.annotations.NotNull;
import org.luaj.vm2.LuaError;
import org.luaj.vm2.LuaFunction;
import org.luaj.vm2.LuaValue;
import org.lwjgl.BufferUtils;
import org.zenith.base.figura.FiguraMod;
import org.zenith.base.figura.avatar.Avatar;
import org.zenith.base.figura.lua.LuaNotNil;
import org.zenith.base.figura.lua.LuaWhitelist;
import org.zenith.base.figura.lua.docs.LuaMethodDoc;
import org.zenith.base.figura.lua.docs.LuaMethodOverload;
import org.zenith.base.figura.lua.docs.LuaTypeDoc;
import org.zenith.base.figura.math.matrix.FiguraMat4;
import org.zenith.base.figura.math.vector.FiguraVec2;
import org.zenith.base.figura.math.vector.FiguraVec3;
import org.zenith.base.figura.math.vector.FiguraVec4;
import org.zenith.base.figura.utils.ColorUtils;
import org.zenith.base.figura.utils.FiguraIdentifier;
import org.zenith.base.figura.utils.LuaUtils;

@LuaWhitelist
@LuaTypeDoc(name = "Texture", value = "texture")
public class FiguraTexture extends class_1049 {
   private boolean registered = false;
   private boolean dirty = true;
   private boolean modified = false;
   private final String name;
   private final Avatar owner;
   private final class_1011 texture;
   private class_1011 backup;
   private boolean isClosed = false;

   public FiguraTexture(Avatar owner, String name, byte[] data) {
      super(createId(owner, false));

      class_1011 image;
      try {
         ByteBuffer wrapper = BufferUtils.createByteBuffer(data.length);
         wrapper.put(data);
         wrapper.rewind();
         image = class_1011.method_4324(wrapper);
      } catch (IOException var6) {
         FiguraMod.LOGGER.error("", var6);
         image = new class_1011(1, 1, true);
      }

      this.texture = image;
      this.name = name;
      this.owner = owner;
   }

   public FiguraTexture(Avatar owner, String name, int width, int height) {
      super(createId(owner, false));
      this.texture = new class_1011(width, height, true);
      this.name = name;
      this.owner = owner;
   }

   public FiguraTexture(Avatar owner, String name, class_1011 image) {
      super(createId(owner, true));
      this.texture = image;
      this.name = name;
      this.owner = owner;
   }

   private static class_2960 createId(Avatar owner, boolean custom) {
      String prefix = "avatar_tex/" + owner.owner + (custom ? "/custom/" : "/");
      return FiguraIdentifier.of(prefix + UUID.randomUUID());
   }

   @NotNull
   public class_10539 method_65809(class_3300 resourceManager) throws IOException {
      return new class_10539(this.texture, new class_1084(false, false, class_12253.field_64076, 0.0F));
   }

   public void method_65857(class_10539 textureContents) {
      this.uploadDirtyTexture();
   }

   public void close() {
      if (!this.isClosed) {
         this.isClosed = true;
         this.texture.close();
         if (this.backup != null) {
            this.backup.close();
         }

         if (this.registered) {
            this.registered = false;
            class_310.method_1551().method_1531().method_4615(this.getLocation());
         }

         super.close();
      }
   }

   public void uploadIfDirty() {
      if (!this.registered) {
         class_310.method_1551().method_1531().method_65876(this.getLocation(), this);
         this.registered = true;
      }

      this.uploadDirtyTexture();
   }

   private void uploadDirtyTexture() {
      if (this.dirty && !this.isClosed) {
         this.dirty = false;
         if (RenderSystem.isOnRenderThread()) {
            this.upload();
         } else {
            class_310.method_1551().execute(this::upload);
         }
      }
   }

   private void upload() {
      if (!this.isClosed) {
         this.field_63613 = RenderSystem.getSamplerCache().method_75293(AddressMode.REPEAT, AddressMode.REPEAT, FilterMode.NEAREST, FilterMode.NEAREST, false);
         GpuDevice device = RenderSystem.getDevice();
         int width = this.texture.method_4307();
         int height = this.texture.method_4323();
         if (this.field_56974 == null || this.field_56974.getWidth(0) != width || this.field_56974.getHeight(0) != height) {
            super.close();
            this.field_56974 = device.createTexture(this.method_65859()::toString, 5, TextureFormat.RGBA8, width, height, 1, 1);
            this.field_60597 = device.createTextureView(this.field_56974);
         }

         device.createCommandEncoder().writeToTexture(this.field_56974, this.texture);
      }
   }

   public void writeTexture(Path dest) throws IOException {
      this.texture.method_4314(dest);
   }

   private void backupImage() {
      this.modified = true;
      if (this.backup == null) {
         this.backup = this.copy();
      }
   }

   public class_1011 copy() {
      class_1011 image = new class_1011(this.texture.method_4318(), this.texture.method_4307(), this.texture.method_4323(), true);
      image.method_4317(this.texture);
      return image;
   }

   public int getWidth() {
      return this.texture.method_4307();
   }

   public int getHeight() {
      return this.texture.method_4323();
   }

   public class_2960 getLocation() {
      return this.method_65859();
   }

   private FiguraVec4 parseColor(String method, Object r, Double g, Double b, Double a) {
      return LuaUtils.parseVec4(method, r, g, b, a, 0.0, 0.0, 0.0, 1.0);
   }

   @LuaWhitelist
   @LuaMethodDoc("texture.get_name")
   public String getName() {
      return this.name;
   }

   @LuaWhitelist
   @LuaMethodDoc("texture.get_path")
   public String getPath() {
      return this.getLocation().toString();
   }

   @LuaWhitelist
   @LuaMethodDoc("texture.get_dimensions")
   public FiguraVec2 getDimensions() {
      return FiguraVec2.of(this.getWidth(), this.getHeight());
   }

   @LuaWhitelist
   @LuaMethodDoc(overloads = @LuaMethodOverload(argumentTypes = {Integer.class, Integer.class}, argumentNames = {"x", "y"}), value = "texture.get_pixel")
   public FiguraVec4 getPixel(int x, int y) {
      try {
         int argb = this.texture.method_61940(x, y);
         return FiguraVec4.of((argb >> 16 & 0xFF) / 255.0, (argb >> 8 & 0xFF) / 255.0, (argb & 0xFF) / 255.0, (argb >>> 24) / 255.0);
      } catch (Exception var4) {
         throw new LuaError(var4.getMessage());
      }
   }

   @LuaWhitelist
   @LuaMethodDoc(
      overloads = {
            @LuaMethodOverload(argumentTypes = {Integer.class, Integer.class, FiguraVec3.class}, argumentNames = {"x", "y", "rgb"}),
            @LuaMethodOverload(argumentTypes = {Integer.class, Integer.class, FiguraVec4.class}, argumentNames = {"x", "y", "rgba"}),
            @LuaMethodOverload(
               argumentTypes = {Integer.class, Integer.class, Double.class, Double.class, Double.class, Double.class},
               argumentNames = {"x", "y", "r", "g", "b", "a"}
            )
      },
      aliases = "pixel",
      value = "texture.set_pixel"
   )
   public FiguraTexture setPixel(int x, int y, Object r, Double g, Double b, Double a) {
      try {
         this.backupImage();
         this.texture.method_61941(x, y, ColorUtils.rgbaToIntARGB(this.parseColor("setPixel", r, g, b, a)));
         return this;
      } catch (Exception var8) {
         throw new LuaError(var8.getMessage());
      }
   }

   @LuaWhitelist
   public FiguraTexture pixel(int x, int y, Object r, Double g, Double b, Double a) {
      return this.setPixel(x, y, r, g, b, a);
   }

   @LuaWhitelist
   @LuaMethodDoc(
      overloads = {
            @LuaMethodOverload(
               argumentTypes = {Integer.class, Integer.class, Integer.class, Integer.class, FiguraVec3.class},
               argumentNames = {"x", "y", "width", "height", "rgb"}
            ),
            @LuaMethodOverload(
               argumentTypes = {Integer.class, Integer.class, Integer.class, Integer.class, FiguraVec4.class},
               argumentNames = {"x", "y", "width", "height", "rgba"}
            ),
            @LuaMethodOverload(
               argumentTypes = {Integer.class, Integer.class, Integer.class, Integer.class, Double.class, Double.class, Double.class, Double.class},
               argumentNames = {"x", "y", "width", "height", "r", "g", "b", "a"}
            )
      },
      value = "texture.fill"
   )
   public FiguraTexture fill(int x, int y, int width, int height, Object r, Double g, Double b, Double a) {
      try {
         this.backupImage();
         this.texture.method_4326(x, y, width, height, ColorUtils.rgbaToIntABGR(this.parseColor("fill", r, g, b, a)));
         return this;
      } catch (Exception var10) {
         throw new LuaError(var10.getMessage());
      }
   }

   @LuaWhitelist
   @LuaMethodDoc("texture.update")
   public FiguraTexture update() {
      this.dirty = true;
      return this;
   }

   @LuaWhitelist
   @LuaMethodDoc("texture.restore")
   public FiguraTexture restore() {
      if (this.modified) {
         this.texture.method_4317(this.backup);
         this.modified = false;
      }

      return this;
   }

   @LuaWhitelist
   @LuaMethodDoc("texture.save")
   public String save() {
      Path temporary = null;

      String e;
      try {
         temporary = Files.createTempFile("zenith-figura-texture-", ".png");
         this.texture.method_4314(temporary);
         e = Base64.getEncoder().encodeToString(Files.readAllBytes(temporary));
      } catch (Exception var11) {
         throw new LuaError(var11.getMessage());
      } finally {
         if (temporary != null) {
            try {
               Files.deleteIfExists(temporary);
            } catch (IOException var10) {
            }
         }
      }

      return e;
   }

   @LuaWhitelist
   @LuaMethodDoc(
      overloads = @LuaMethodOverload(
         argumentTypes = {Integer.class, Integer.class, Integer.class, Integer.class, LuaFunction.class},
         argumentNames = {"x", "y", "width", "height", "func"}
      ),
      value = "texture.apply_func"
   )
   public FiguraTexture applyFunc(int x, int y, int width, int height, @LuaNotNil LuaFunction function) {
      for (int i = y; i < y + height; i++) {
         for (int j = x; j < x + width; j++) {
            FiguraVec4 color = this.getPixel(j, i);
            LuaValue result = function.call(this.owner.luaRuntime.typeManager.javaToLua(color).arg1(), LuaValue.valueOf(j), LuaValue.valueOf(i));
            if (!result.isnil() && result.isuserdata(FiguraVec4.class)) {
               this.setPixel(j, i, result.checkuserdata(FiguraVec4.class), (Double)null, (Double)null, (Double)null);
            }
         }
      }

      return this;
   }

   @LuaWhitelist
   @LuaMethodDoc(
      overloads = @LuaMethodOverload(
         argumentTypes = {Integer.class, Integer.class, Integer.class, Integer.class, FiguraMat4.class, Boolean.class},
         argumentNames = {"x", "y", "width", "height", "matrix", "clip"}
      ),
      value = "texture.apply_matrix"
   )
   public FiguraTexture applyMatrix(int x, int y, int width, int height, @LuaNotNil FiguraMat4 matrix, boolean clip) {
      for (int i = y; i < y + height; i++) {
         for (int j = x; j < x + width; j++) {
            FiguraVec4 color = this.getPixel(j, i);
            color.transform(matrix);
            if (clip) {
               color.x = Math.max(0.0, Math.min(color.x, 1.0));
               color.y = Math.max(0.0, Math.min(color.y, 1.0));
               color.z = Math.max(0.0, Math.min(color.z, 1.0));
               color.w = Math.max(0.0, Math.min(color.w, 1.0));
            }

            this.setPixel(j, i, color, (Double)null, (Double)null, (Double)null);
         }
      }

      return this;
   }

   @LuaWhitelist
   public Object __index(String arg) {
      return "name".equals(arg) ? this.name : null;
   }

   public String toString() {
      String var10000 = this.name;
      return (T)(var10000 + " (" + this.getWidth() + "x" + this.getHeight() + ") (Texture)");
   }
}
