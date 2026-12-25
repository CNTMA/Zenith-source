package org.zenith;

import com.darkmagician6.eventapi.events.Event;
import lombok.Generated;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;

public class I1lllII11Il implements Event {
   private final BlockPos IIIIlll1lll1IlIlIl;
   private final BlockState l1l1l111I1lI11Il;
   private static final int __avt = 23070;

   @Generated
   public I1lllII11Il(BlockPos var1, BlockState var2) {
      this.IIIIlll1lll1IlIlIl = var1;
      this.l1l1l111I1lI11Il = var2;
   }

   @Generated
   public BlockPos IlII1Ill() {
      if (__avt == 23070) {
         return this.IIIIlll1lll1IlIlIl;
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Generated
   public BlockState IIIlIII1llI1I1ll11Il1lII() {
      if (__avt == 23070) {
         return this.l1l1l111I1lI11Il;
      } else {
         throw new IllegalStateException();
      }
   }
}
