package org.zenith;

import com.darkmagician6.eventapi.events.Event;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;

public final class IlllI1llllII1II111IlI implements Event {
   private final BlockPos lI1I111II1I1I1ll1l11I1lI;
   private final BlockState lIl1IIl111llIIllIl;
   private final BlockState l11lI1111I1IIIll11llIII1;
   private static final int __avt = 23070;

   public IlllI1llllII1II111IlI(BlockPos var1, BlockState var2, BlockState var3) {
      this.lI1I111II1I1I1ll1l11I1lI = var1;
      this.lIl1IIl111llIIllIl = var2;
      this.l11lI1111I1IIIll11llIII1 = var3;
   }

   public BlockState lIlll1lIIIlI11lI1IlllllIlII() {
      return this.l11lI1111I1IIIll11llIII1;
   }

   public BlockState II1111lII1llllIl111Il1111() {
      if (__avt == 23070) {
         return this.lIl1IIl111llIIllIl;
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public BlockPos l1II1lIIl1ll1l() {
      if (__avt == 23070) {
         return this.lI1I111II1I1I1ll1l11I1lI;
      } else {
         throw new IllegalStateException();
      }
   }
}
