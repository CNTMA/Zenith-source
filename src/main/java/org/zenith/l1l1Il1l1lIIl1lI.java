package org.zenith;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.systems.RenderSystem;
import java.nio.ByteBuffer;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryStack;

final class l1l1Il1l1lIIl1lI {
   private final GpuBuffer ZO;
   private final GpuBufferSlice ZP;
   private final Matrix4f ZQ = new Matrix4f().scale(0.0F);
   private static final int __avt = 23070;

   GpuBufferSlice I1lIIII1III1lIlIl1l(Matrix4f var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (!this.ZQ.equals(var1)) {
         this.ZQ.set(var1);
         MemoryStack var2 = MemoryStack.stackPush();

         try {
            ByteBuffer var3 = Std140Builder.onStack(var2, RenderSystem.PROJECTION_MATRIX_UBO_SIZE).putMat4f(var1).get();
            RenderSystem.getDevice().createCommandEncoder().writeToBuffer(this.ZO.slice(), var3);
         } catch (Throwable var6) {
            if (var2 != null) {
               try {
                  var2.close();
               } catch (Throwable var5) {
                  var6.addSuppressed(var5);
               }
            }

            throw var6;
         }

         if (var2 != null) {
            var2.close();
         }
      }

      return this.ZP;
   }

   l1l1Il1l1lIIl1lI(String var1) {
      this.ZO = RenderSystem.getDevice().createBuffer(() -> {
         if (__avt == 23070) {
            return "Projection matrix UBO " + var1;
         } else {
            throw new IllegalStateException();
         }
      }, 136, RenderSystem.PROJECTION_MATRIX_UBO_SIZE);
      this.ZP = this.ZO.slice(0L, RenderSystem.PROJECTION_MATRIX_UBO_SIZE);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
