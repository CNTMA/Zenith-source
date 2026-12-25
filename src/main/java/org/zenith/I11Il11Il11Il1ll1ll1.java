package org.zenith;

import net.minecraft.block.BlockState;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.World;

public final class I11Il11Il11Il1ll1ll1 {
   public static final int abo = 24;
   public static final int abp = 48;
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static void II1Il11l111II11IIl(I11ll11IlIllI1II1Il11 var0, int var1, int var2, int var3, int var4) {
      int var5 = I11ll11IlIllI1II1Il11.l1lI1l11Il1lI1lII(var1);
      int var6 = I11ll11IlIllI1II1Il11.l1lI1l11Il1lI1lII(var3);
      int var7 = I11ll11IlIllI1II1Il11.l1lI1l11Il1lI1lII(var2 + 1);

      for (int var8 = 0; var8 < 4; var8++) {
         for (int var9 = 0; var9 < 4; var9++) {
            for (int var10 = 0; var10 < var4; var10++) {
               int var11 = var10 == var4 - 1 ? 0 : 127;
               var0.set(var5 + var8, var7 + var10, var6 + var9, (byte)var11);
            }
         }
      }
   }

   private static int II1Il11l111II11IIl(World var0, Mutable var1, int var2, int var3, int var4) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      int var5 = var3 + 24;
      int var6 = Math.max(var0.getBottomY(), var3 - 48);
      boolean var7 = false;

      for (int var8 = var5; var8 >= var6; var8--) {
         var1.set(var2, var8, var4);
         if (!var0.isChunkLoaded(var2 >> 4, var4 >> 4)) {
            return Integer.MIN_VALUE;
         }

         BlockState var9 = var0.getBlockState(var1);
         boolean var10 = !var9.isAir() && var9.getFluidState().isEmpty() && var9.isSideSolidFullSquare(var0, var1, Direction.UP);
         if (var10 && var7) {
            return var8;
         }

         var7 = var9.isAir();
      }

      return Integer.MIN_VALUE;
   }

   public static I11Il11Il11Il1ll1ll1.II1Il11l111II11IIl II1Il11l111II11IIl(
      World var0, I11ll11IlIllI1II1Il11 var1, int var2, int var3, int var4, int var5, float var6
   ) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      I11Il11Il11Il1ll1ll1.II1Il11l111II11IIl var7 = new I11Il11Il11Il1ll1ll1.II1Il11l111II11IIl();
      if (var0 != null && var1 != null) {
         int var8 = Math.max(1, Math.round(var6 * 4.0F));
         Mutable var9 = new Mutable();

         for (int var10 = -var5; var10 <= var5; var10++) {
            for (int var11 = -var5; var11 <= var5; var11++) {
               if (var10 * var10 + var11 * var11 <= var5 * var5) {
                  int var12 = var2 + var10;
                  int var13 = var4 + var11;
                  var7.abq++;
                  int var14 = II1Il11l111II11IIl(var0, var9, var12, var3, var13);
                  if (var14 == Integer.MIN_VALUE) {
                     var7.abs++;
                  } else {
                     II1Il11l111II11IIl(var1, var12, var14, var13, var8);
                     var7.abr++;
                  }
               }
            }
         }

         var7.abt = var1.IlIlIl1lll();
         return var7;
      } else {
         return var7;
      }
   }

   private I11Il11Il11Il1ll1ll1() {
   }

   public static final class II1Il11l111II11IIl {
      public int abq;
      public int abr;
      public int abs;
      public int abt;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public String toString() {
         if (__avt == 23070) {
            return "колонок " + this.abq + ", засыпано " + this.abr + ", пропущено " + this.abs + ", схлопнуто чанков " + this.abt;
         } else {
            throw new IllegalStateException();
         }
      }
   }
}
