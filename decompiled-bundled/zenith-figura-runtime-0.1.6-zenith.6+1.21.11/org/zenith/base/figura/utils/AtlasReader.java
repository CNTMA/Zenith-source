package org.zenith.base.figura.utils;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBuffer.MappedView;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import java.util.Optional;
import net.minecraft.class_1011;
import net.minecraft.class_1044;
import net.minecraft.class_1047;
import net.minecraft.class_1059;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3298;
import org.luaj.vm2.LuaError;

public final class AtlasReader {
   private AtlasReader() {
   }

   public static class_1011 read(class_2960 id) {
      class_1044 texture = class_310.method_1551().method_1531().method_4619(id);
      if (texture instanceof class_1059) {
         GpuTexture gpu = texture.method_68004();
         int width = gpu.getWidth(0);
         int height = gpu.getHeight(0);
         int pixel = gpu.getFormat().pixelSize();
         class_1011 image = new class_1011(width, height, false);
         CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
         GpuBuffer buffer = RenderSystem.getDevice().createBuffer(() -> "Figura atlas read", 9, (long)width * height * pixel);
         encoder.copyTextureToBuffer(gpu, buffer, 0L, () -> {
            MappedView view = encoder.mapBuffer(buffer, true, false);

            try {
               for (int y = 0; y < height; y++) {
                  for (int x = 0; x < width; x++) {
                     image.method_4305(x, height - y - 1, view.data().getInt((x + y * width) * pixel) | 0xFF000000);
                  }
               }
            } catch (Throwable var10x) {
               if (view != null) {
                  try {
                     view.close();
                  } catch (Throwable var9x) {
                     var10x.addSuppressed(var9x);
                  }
               }

               throw var10x;
            }

            if (view != null) {
               view.close();
            }

            buffer.close();
         }, 0);
         return image;
      }

      try {
         Optional<class_3298> resource = class_310.method_1551().method_1478().method_14486(id);
         return resource.isPresent() ? class_1011.method_4309(resource.get().method_14482()) : class_1047.method_65855();
      } catch (Exception e) {
         throw new LuaError(e.getMessage());
      }
   }
}
