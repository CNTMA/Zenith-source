package org.zenith;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public class lllIl11lIl1l1l1l1 extends CancellableEvent {
   private final BlockPos I11l1I1II;
   private final Direction I1I111IIl111Il1l11IlIl1lll1;
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public Direction lIllllI1IlI1l11III1IIl() {
      if (__avt == 23070) {
         return this.I1I111IIl111Il1l11IlIl1lll1;
      } else {
         throw new IllegalStateException();
      }
   }

   public BlockPos IlI1Il111Il1I1I1I1lII() {
      if (__avt == 23070) {
         return this.I11l1I1II;
      } else {
         throw new IllegalStateException();
      }
   }

   public lllIl11lIl1l1l1l1(BlockPos var1, Direction var2) {
      this.I11l1I1II = var1;
      this.I1I111IIl111Il1l11IlIl1lll1 = var2;
   }
}
