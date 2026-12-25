package org.zenith;

import texture2.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import texture2.unimi.dsi.fastutil.longs.LongArrayList;
import texture2.unimi.dsi.fastutil.objects.ObjectIterator;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.Heightmap.Type;
import org.zenith.client.modules.impl.render.WorldWeather;

public final class lll1lI1I1l1l {
   private static final long agL = 15000L;
   private static final int agM = 12;
   public static final long agN = 900L;
   private static final int agO = 96;
   private static final int agP = 4096;
   private static final Long2ObjectOpenHashMap<lll1lI1I1l1l.l1I1IlllIlI> agQ = new Long2ObjectOpenHashMap();
   private static final List<lll1lI1I1l1l.II1Il11l111II11IIl> agR = new ArrayList<>();
   private static final LongArrayList agS = new LongArrayList();
   private static final int agT = 2048;
   private static boolean IIlIIl1Ill1ll1l1lI;
   private static long llI1lIl111l1I1l1;
   private static final int __avt = __aetherealVaultGate();

   public static void IIl1111llIIIl1lII1lIlI(long var0) {
      if (!agR.isEmpty()) {
         agR.removeIf(var2 -> var0 - var2.at() > 900L);
      }

      if (!agQ.isEmpty()) {
         agQ.values().removeIf(var2 -> {
            if (var0 - var2.Fq < 15000L) {
               return false;
            }

            llI1lIl111l1I1l1++;
            return true;
         });
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static lll1lI1I1l1l.l1I1IlllIlI l1111IlIlIII1ll1I(int var0, int var1) {
      long var2 = IllIIlIlllIIIIl1lIIl(var0, var1);
      lll1lI1I1l1l.l1I1IlllIlI var4 = (lll1lI1I1l1l.l1I1IlllIlI)agQ.get(var2);
      if (var4 != null) {
         return var4;
      }

      if (agQ.size() >= 4096) {
         agQ.clear();
      }

      var4 = new lll1lI1I1l1l.l1I1IlllIlI();
      agQ.put(var2, var4);
      return var4;
   }

   public static float II1Il11l111II11IIl(int var0, int var1, double var2, long var4) {
      if (agQ.isEmpty()) {
         return 1.0F;
      } else {
         lll1lI1I1l1l.l1I1IlllIlI var6 = (lll1lI1I1l1l.l1I1IlllIlI)agQ.get(IllIIlIlllIIIIl1lIIl(var0, var1));
         if (var6 == null) {
            return 1.0F;
         } else {
            return Math.abs(var6.agZ - var2) > 0.05 ? 1.0F : Math.clamp(II1Il11l111II11IIl(var6, var4) / 12.0F, 0.0F, 1.0F);
         }
      }
   }

   private static long IllIIlIlllIIIIl1lIIl(int var0, int var1) {
      return (long)var0 << 32 | var1 & 4294967295L;
   }

   private static int II1Il11l111II11IIl(lll1lI1I1l1l.l1I1IlllIlI var0, long var1) {
      long var3 = var1 - var0.Fq;
      if (var3 <= 0L) {
         return 0;
      }

      if (var3 >= 15000L) {
         return 12;
      }

      float var5 = (float)var3 / 15000.0F;
      return (int)(var5 * var5 * 12.0F);
   }

   private lll1lI1I1l1l() {
   }

   public static List<lll1lI1I1l1l.II1Il11l111II11IIl> l11I1l1IIlI1lll111lII1I1IlI1() {
      return agR;
   }

   public static boolean l1lIII1I1I1l() {
      return !agQ.isEmpty();
   }

   private static void I11ll1111lIl11I(int var0, int var1) {
      if (__avt == 23070) {
         if (!IIlIIl1Ill1ll1l1lI) {
            if (agS.size() >= 2048) {
               IIlIIl1Ill1ll1l1lI = true;
               agS.clear();
            } else {
               agS.add(IllIIlIlllIIIIl1lIIl(var0, var1));
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public static void II1Il11l111II11IIl(World var0, BlockPos var1, BlockState var2, BlockState var3) {
      if (__avt == 23070) {
         if (var2 != var3 && WorldWeather.mY.II1111Il1Il1l1l11I11IIIl11I()) {
            int var4 = var1.getX();
            int var5 = var1.getZ();
            if (var0.isChunkLoaded(var4 >> 4, var5 >> 4)) {
               I11ll1111lIl11I(var4, var5);
               boolean var6 = !var2.isAir();
               boolean var7 = !var3.isAir();
               if (var6 != var7) {
                  int var8 = var0.getTopY(Type.MOTION_BLOCKING, var4, var5);
                  long var9 = System.currentTimeMillis();
                  if (var7) {
                     if (var8 != var1.getY() + 1) {
                        return;
                     }

                     double var11 = II1IIll1IlI1llII1lIlI1I1.II1Il11l111II11IIl(var3, var0, var1);
                     lll1lI1I1l1l.l1I1IlllIlI var13 = l1111IlIlIII1ll1I(var4, var5);
                     var13.Fq = var9;
                     var13.agZ = var11 > 0.0 ? var1.getY() + var11 : var8;
                     llI1lIl111l1I1l1++;
                  } else {
                     if (var8 > var1.getY()) {
                        return;
                     }

                     float var16 = lI11l1IIl1II11l11lI11.CloudSocial(var4 + 0.5, var5 + 0.5);
                     if (var16 <= 0.02F) {
                        agQ.remove(IllIIlIlllIIIIl1lIIl(var4, var5));
                        return;
                     }

                     agQ.remove(IllIIlIlllIIIIl1lIIl(var4, var5));
                     if (agR.size() >= 96) {
                        agR.remove(0);
                     }

                     double var12 = II1IIll1IlI1llII1lIlI1I1.II1Il11l111II11IIl(var2, var0, var1);
                     double var14 = var12 > 0.0 ? var1.getY() + var12 : var1.getY() + 1;
                     agR.add(new lll1lI1I1l1l.II1Il11l111II11IIl(var4, var5, var14 + var16, var8, var9));
                     llI1lIl111l1I1l1++;
                  }
               }
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public static long llI11Il1II1ll1I1IIIII11(long var0) {
      long var2 = llI1lIl111l1I1l1;
      ObjectIterator var4 = agQ.values().iterator();

      while (var4.hasNext()) {
         lll1lI1I1l1l.l1I1IlllIlI var5 = (lll1lI1I1l1l.l1I1IlllIlI)var4.next();
         var2 = var2 * 31L + II1Il11l111II11IIl(var5, var0);
      }

      return var2;
   }

   public static void II1Il11l111II11IIl(World var0, II1IIll1IlI1llII1lIlI1I1 var1) {
      if (IIlIIl1Ill1ll1l1lI) {
         IIlIIl1Ill1ll1l1lI = false;
         agS.clear();
         var1.II1Il11l111II11IIl(var0, var1.l1I1I1I1l11(), var1.I1l1l1l1llI());
      } else if (!agS.isEmpty()) {
         for (int var2 = 0; var2 < agS.size(); var2++) {
            long var3 = agS.getLong(var2);
            var1.IllI1l1l1(var0, (int)(var3 >> 32), (int)var3);
         }

         agS.clear();
      }
   }

   public static void ll1lI1l111lllllI1() {
      agQ.clear();
      agR.clear();
      agS.clear();
      IIlIIl1Ill1ll1l1lI = false;
      llI1lIl111l1I1l1++;
   }

   public static final class II1Il11l111II11IIl {
      private final double agU;
      private final double agV;
      private final double agW;
      private final double agX;
      private final long agY;
      private static final int __avt = 23070;

      public double ll1I1I1Il1l111l1I11Ill11I11l1() {
         return this.agU;
      }

      public double lllIIll11() {
         return this.agW;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public double II1I1IllIl() {
         return this.agX;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "x=" + this.agU + ", " + "z=" + this.agV + ", " + "from=" + this.agW + ", " + "to=" + this.agX + ", " + "at=" + this.agY + "]";
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.agU, this.agV, this.agW, this.agX, this.agY);
      }

      public long at() {
         return this.agY;
      }

      public II1Il11l111II11IIl(double var1, double var3, double var5, double var7, long var9) {
         this.agU = var1;
         this.agV = var3;
         this.agW = var5;
         this.agX = var7;
         this.agY = var9;
      }

      public final void ll1I1I1Il1l111l1I11Ill11I11l1(double var1, double var3, double var5, double var7, long var9) {
      }

      public double l11I1l1l11l111IIl1() {
         return this.agV;
      }
   }

   public static final class l1I1IlllIlI {
      private long Fq;
      private double agZ;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }
}
