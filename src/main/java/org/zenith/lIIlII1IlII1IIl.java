package org.zenith;

import com.google.common.collect.MapMaker;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.minecraft.client.render.model.BakedQuad;
import net.minecraft.util.math.Direction.Axis;
import org.joml.Vector3fc;

public final class lIIlII1IlII1IIl {
   private static final float HQ = 0.0626F;
   private static final int HR = 8;
   private static final Map<BakedQuad, lIIlII1IlII1IIl.II1Il11l111II11IIl> HS = new MapMaker().weakKeys().concurrencyLevel(1).makeMap();
   private static final int __avt = __aetherealVaultGate();

   public static List<BakedQuad> lI1lIIlIIll1(List<BakedQuad> var0) {
      if (__avt == 23070) {
         int var1 = var0.size();
         if (var1 < 8) {
            return var0;
         }

         BakedQuad var2 = (BakedQuad)var0.get(0);
         BakedQuad var3 = (BakedQuad)var0.get(var1 - 1);
         lIIlII1IlII1IIl.II1Il11l111II11IIl var4 = HS.get(var3);
         if (var4 == null || var4.HU != var1 || var4.HT != var2) {
            var4 = new lIIlII1IlII1IIl.II1Il11l111II11IIl(var2, var1, Il11lIIlI111Il(var0));
            HS.put(var3, var4);
         }

         return var4.HV == null ? var0 : var4.HV;
      } else {
         throw new IllegalStateException();
      }
   }

   private lIIlII1IlII1IIl() {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static boolean II1Il11l111II11IIl(BakedQuad var0) {
      float var1 = Float.MAX_VALUE;
      float var2 = -Float.MAX_VALUE;

      for (int var3 = 0; var3 < 4; var3++) {
         Vector3fc var4 = var0.getPosition(var3);
         var1 = Math.min(var1, var4.z());
         var2 = Math.max(var2, var4.z());
      }

      return var2 - var1 <= 0.0626F;
   }

   private static List<BakedQuad> Il11lIIlI111Il(List<BakedQuad> var0) {
      if (__avt == 23070) {
         int var1 = 0;
         int var2 = 0;

         for (int var3 = var0.size(); var2 < var3; var2++) {
            BakedQuad var4 = (BakedQuad)var0.get(var2);
            if (var4.face().getAxis() == Axis.Z) {
               var1++;
            } else if (!II1Il11l111II11IIl(var4)) {
               return null;
            }
         }

         if (var1 != 0 && var1 != var0.size()) {
            ArrayList var6 = new ArrayList(var1);
            int var7 = 0;

            for (int var8 = var0.size(); var7 < var8; var7++) {
               BakedQuad var5 = (BakedQuad)var0.get(var7);
               if (var5.face().getAxis() == Axis.Z) {
                  var6.add(var5);
               }
            }

            return List.copyOf(var6);
         } else {
            return null;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public static final class II1Il11l111II11IIl {
      private final BakedQuad HT;
      private final int HU;
      private final List<BakedQuad> HV;
      private static final int __avt = 23070;

      public int size() {
         return this.HU;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "first=" + this.HT + ", " + "size=" + this.HU + ", " + "faces=" + this.HV + "]";
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.HT, this.HU, this.HV);
      }

      public List<BakedQuad> lll11ll1IlI11lllIII1II() {
         return this.HV;
      }

      public BakedQuad llIll1I1l1lllI1llI1Il1Ill1111() {
         return this.HT;
      }

      private II1Il11l111II11IIl(BakedQuad var1, int var2, List<BakedQuad> var3) {
         this.HT = var1;
         this.HU = var2;
         this.HV = var3;
      }
   }
}
