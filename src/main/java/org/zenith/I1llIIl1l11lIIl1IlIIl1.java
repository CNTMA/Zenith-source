package org.zenith;

import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public final class I1llIIl1l11lIIl1IlIIl1 {
   private final BlockPos llIIlI11l1lIII;
   private final BlockPos l1IIlI1lI1IIII1I11I;
   private final I1lIIIl1l11II1l1l11lIIIIl11ll lIIIIllll11l1l1II1l;
   private final BlockHitResult IlIlllIllIIl;
   private final l1l11lII1I Il1111lIIlllII1IlIl1II1lIl;
   private static final int __avt = 23070;

   public Box lIl1llIIlIlIlI111I() {
      Box var1 = new Box(this.llIIlI11l1lIII);
      return this.l1IIlI1lI1IIII1I11I == null ? var1 : var1.union(new Box(this.l1IIlI1lI1IIII1I11I));
   }

   public I1lIIIl1l11II1l1l11lIIIIl11ll ll11l1ll1() {
      return this.lIIIIllll11l1l1II1l;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public boolean lI1IlI1I111() {
      if (__avt == 23070) {
         return this.IlIlllIllIIl != null;
      } else {
         throw new IllegalStateException();
      }
   }

   public l1l11lII1I I11l1IlI11l1llIll1llIl1IlI() {
      return this.Il1111lIIlllII1IlIl1II1lIl;
   }

   public I1llIIl1l11lIIl1IlIIl1(BlockPos var1, BlockPos var2, I1lIIIl1l11II1l1l11lIIIIl11ll var3, BlockHitResult var4, l1l11lII1I var5) {
      this.llIIlI11l1lIII = var1;
      this.l1IIlI1lI1IIII1I11I = var2;
      this.lIIIIllll11l1l1II1l = var3;
      this.IlIlllIllIIl = var4;
      this.Il1111lIIlllII1IlIl1II1lIl = var5;
   }

   public BlockPos pos() {
      return this.llIIlI11l1lIII;
   }

   public BlockPos IIIlll1lIl1l1I1II1l1l1Il1I() {
      return this.l1IIlI1lI1IIII1I11I;
   }

   public boolean ConfigManager(BlockPos var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return this.llIIlI11l1lIII.equals(var1) || this.l1IIlI1lI1IIII1I11I != null && this.l1IIlI1lI1IIII1I11I.equals(var1);
      }
   }

   public BlockHitResult I1I11IIlIl() {
      return this.IlIlllIllIIl;
   }

   public Vec3d llllllII11Il1Ill1Il1IllIIlIl() {
      return this.lIl1llIIlIlIlI111I().getCenter();
   }
}
