package org.zenith;

import com.mojang.blaze3d.buffers.GpuFence;
import net.minecraft.client.gl.GlGpuFence;
import org.lwjgl.opengl.GL11;

public final class Il11l1Il11 implements GpuFence {
   private static Il11l1Il11.II1Il11l111II11IIl IJ;
   private final Il11l1Il11.II1Il11l111II11IIl IK;
   private boolean closed;
   private static final int __avt = 23070;

   public static void endFrame() {
      if (__avt == 23070) {
         Il11l1Il11.II1Il11l111II11IIl var0 = IJ;
         if (var0 != null) {
            IJ = null;
            if (var0.IM > 0) {
               var0.IL = new GlGpuFence();
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public void close() {
      if (!this.closed) {
         this.closed = true;
         Il11l1Il11.II1Il11l111II11IIl var1 = this.IK;
         if (--var1.IM == 0 && var1.IL != null) {
            var1.IL.close();
            var1.IL = null;
         }
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static GpuFence l1II1lllII1I11Ill1I1() {
      if (__avt == 23070) {
         Il11l1Il11.II1Il11l111II11IIl var0 = IJ;
         if (var0 == null) {
            var0 = new Il11l1Il11.II1Il11l111II11IIl();
            IJ = var0;
         }

         var0.IM++;
         return new Il11l1Il11(var0);
      } else {
         throw new IllegalStateException();
      }
   }

   public boolean awaitCompletion(long var1) {
      if (this.closed) {
         return true;
      }

      Il11l1Il11.II1Il11l111II11IIl var3 = this.IK;
      if (var3.IL == null) {
         if (IJ == var3) {
            IJ = null;
         }

         var3.IL = new GlGpuFence();
         GL11.glFlush();
      }

      return var3.IL.awaitCompletion(var1);
   }

   private Il11l1Il11(Il11l1Il11.II1Il11l111II11IIl var1) {
      this.IK = var1;
   }

   public static final class II1Il11l111II11IIl {
      private GlGpuFence IL;
      private int IM;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }
}
