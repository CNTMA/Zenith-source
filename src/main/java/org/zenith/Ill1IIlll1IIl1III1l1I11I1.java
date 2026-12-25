package org.zenith;

import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.entity.Entity;

public final class Ill1IIlll1IIl1III1l1I11I1 {
   public static long Hz;
   public static int HA;
   private static Thread HB;
   private static final int __avt = 23070;

   private Ill1IIlll1IIl1III1l1I11I1() {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static void Il11lIIl11Ill() {
      HB = null;
   }

   public static boolean II11I1l1IlIIlllI1lllll1ll() {
      Thread var0 = HB;
      return var0 != null && var0 == Thread.currentThread();
   }

   public static void I1l1IIllI111IIllI1llIIll1() {
      if (__avt == 23070) {
         HA++;
      } else {
         throw new IllegalStateException();
      }
   }

   public static void l1111111lIIIIII1llIlIll() {
      if (__avt == 23070) {
         Hz++;
      } else {
         throw new IllegalStateException();
      }
   }

   public static Ill1IIlll1IIl1III1l1I11I1.II1Il11l111II11IIl IllI1l1l1(BlockEntity var0) {
      return ((Ill1IIlll1IIl1III1l1I11I1.l1I1IlllIlI)var0).zenith$optData();
   }

   public static void l1I1IIl1IlIl() {
      HB = Thread.currentThread();
   }

   public static final class II1Il11l111II11IIl {
      public long HC = Long.MIN_VALUE;
      public BlockState HD;
      public Object source;
      public long HE = Long.MIN_VALUE;
      public int HF;
      public int HG;
      public long HH = Long.MIN_VALUE;
      public int l11l111I1l1Il1llIllI1lI1l11;
      public BlockState HI;
      public boolean HJ;
      public long HK = Long.MIN_VALUE;
      public Entity HL;
      public EntityRenderState HM;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }

   public interface l1I1IlllIlI {
      Ill1IIlll1IIl1III1l1I11I1.II1Il11l111II11IIl zenith$optData();
   }
}
