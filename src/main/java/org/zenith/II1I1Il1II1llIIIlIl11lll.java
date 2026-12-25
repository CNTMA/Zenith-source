package org.zenith;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.buffers.Std140SizeCalculator;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.client.gl.DynamicUniformStorage;
import net.minecraft.client.gl.DynamicUniformStorage.Uploadable;
import net.minecraft.util.math.MathHelper;
import org.joml.Matrix4f;

public final class II1I1Il1II1llIIIlIl11lll {
   public static final String ZW = "ZenithData";
   private static final int ZX = 16;
   private static final List<DynamicUniformStorage<II1I1Il1II1llIIIlIl11lll.II1Il11l111II11IIl>> ZY = new ArrayList<>();
   private static final List<DynamicUniformStorage<II1I1Il1II1llIIIlIl11lll.II1Il11l111II11IIl>> ZZ = new ArrayList<>();
   private static final int __avt = __aetherealVaultGate();

   public static DynamicUniformStorage<II1I1Il1II1llIIIlIl11lll.II1Il11l111II11IIl> IIIlll111l111(String var0, int var1) {
      DynamicUniformStorage var2 = new DynamicUniformStorage(var0, var1, 16);
      ZY.add(var2);
      return var2;
   }

   public static void endFrame() {
      for (DynamicUniformStorage var1 : ZY) {
         var1.clear();
      }

      for (DynamicUniformStorage var3 : ZZ) {
         var3.close();
      }

      ZZ.clear();
   }

   private II1I1Il1II1llIIIlIl11lll() {
   }

   public static int lllI1l1lllIl1l1(List<float[]> var0) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      int[] var1 = new int[var0.size()];

      for (int var2 = 0; var2 < var1.length; var2++) {
         var1[var2] = ((float[])var0.get(var2)).length;
      }

      return MojangApi(var1);
   }

   public static void ImI1aIIl() {
   }

   public static int MojangApi(int[] var0) {
      if (__avt == 23070) {
         Std140SizeCalculator var1 = new Std140SizeCalculator();

         for (int var5 : var0) {
            switch (var5) {
               case 1:
                  var1.putFloat();
                  break;
               case 2:
                  var1.putVec2();
                  break;
               case 3:
                  var1.putVec3();
                  break;
               case 4:
                  var1.putVec4();
                  break;
               case 16:
                  var1.putMat4f();
                  break;
               default:
                  throw new IllegalArgumentException("Неподдерживаемый размер uniform: " + var5);
            }
         }

         return MathHelper.roundUpToMultiple(var1.get(), 16);
      } else {
         throw new IllegalStateException();
      }
   }

   public static void II1Il11l111II11IIl(DynamicUniformStorage<II1I1Il1II1llIIIlIl11lll.II1Il11l111II11IIl> var0) {
      if (ZY.remove(var0)) {
         ZZ.add(var0);
      }
   }

   public static GpuBufferSlice II1Il11l111II11IIl(DynamicUniformStorage<II1I1Il1II1llIIIlIl11lll.II1Il11l111II11IIl> var0, List<float[]> var1) {
      int[] var2 = new int[var1.size()];
      int var3 = 0;

      for (int var4 = 0; var4 < var2.length; var4++) {
         var2[var4] = ((float[])var1.get(var4)).length;
         var3 += var2[var4];
      }

      float[] var8 = new float[var3];
      int var5 = 0;

      for (float[] var7 : var1) {
         System.arraycopy(var7, 0, var8, var5, var7.length);
         var5 += var7.length;
      }

      return var0.write(new II1I1Il1II1llIIIlIl11lll.II1Il11l111II11IIl(var8, var2));
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static final class II1Il11l111II11IIl implements Uploadable {
      private static final Matrix4f aaa = new Matrix4f();
      private final float[] aab;
      private final int[] aac;
      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public int hashCode() {
         return 31 * Arrays.hashCode(this.aac) + Arrays.hashCode(this.aab);
      }

      boolean II1Il11l111II11IIl(int[] var1, float[] var2) {
         if (__avt != 23070) {
            throw new IllegalStateException();
         } else {
            return this.aac == var1 && Arrays.equals(this.aab, var2);
         }
      }

      public void write(ByteBuffer buffer) {
         if (__avt == 23070) {
            Std140Builder var2 = Std140Builder.intoBuffer(buffer);
            float[] var3 = this.aab;
            int var4 = 0;

            for (int var8 : this.aac) {
               switch (var8) {
                  case 1:
                     var2.putFloat(var3[var4]);
                     break;
                  case 2:
                     var2.putVec2(var3[var4], var3[var4 + 1]);
                     break;
                  case 3:
                     var2.putVec3(var3[var4], var3[var4 + 1], var3[var4 + 2]);
                     break;
                  case 4:
                     var2.putVec4(var3[var4], var3[var4 + 1], var3[var4 + 2], var3[var4 + 3]);
                     break;
                  case 16:
                     var2.putMat4f(aaa.set(var3, var4));
                     break;
                  default:
                     throw new IllegalStateException();
               }

               var4 += var8;
            }
         } else {
            throw new IllegalStateException();
         }
      }

      @Override
      public boolean equals(Object var1) {
         return var1 instanceof II1I1Il1II1llIIIlIl11lll.II1Il11l111II11IIl var2 && Arrays.equals(this.aac, var2.aac) && Arrays.equals(this.aab, var2.aab);
      }

      II1Il11l111II11IIl(float[] var1, int[] var2) {
         this.aab = var1;
         this.aac = var2;
      }
   }
}
