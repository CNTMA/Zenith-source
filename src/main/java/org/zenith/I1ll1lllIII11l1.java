package org.zenith;

import java.util.List;
import org.zenith.client.modules.impl.player.AutoMineFT;
import org.zenith.client.modules.impl.player.AutoWarden;
import org.zenith.client.modules.impl.player.ChestSorter;
import org.zenith.client.modules.impl.player.EndLooter;

public final class I1ll1lllIII11l1 implements Globals {
   private static final int IIlll1I11I1111l1 = 2;
   private static Rotation I11II11ll1l11IlIlI1lll1;
   private static int I1ll11lI11I1II1I1I1l111lIIlll = Integer.MIN_VALUE;
   private static final int __avt = __aetherealVaultGate();

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static void reset() {
      I11II11ll1l11IlIlI1lll1 = null;
      I1ll11lI11I1II1I1I1l111lIIlll = Integer.MIN_VALUE;
   }

   public static void l1lll11l1l(float var0, float var1) {
      if (__avt == 23070) {
         if (GC.player != null) {
            I11II11ll1l11IlIlI1lll1 = new Rotation(var0, var1);
            I1ll11lI11I1II1I1I1l111lIIlll = GC.player.age;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public void Inll1t1e(List var1) {
   }

   public static boolean l111I1II() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return AutoWarden.l1Il11l1III1I1l11lIl1lI11IIIl.isEnabled()
            || EndLooter.IlIlIIl1IllllIlIIllI1.isEnabled()
            || ChestSorter.I111I1Ill1I1I1l11l11I11I1111Il.Il1IIIlI1llI1l1lII111IIl11l1I()
            || AutoMineFT.III1I11II11l1llIl.isEnabled();
      }
   }

   private I1ll1lllIII11l1() {
   }

   public static Rotation lllI1l1lIl11llI1ll1llIllllIl() {
      if (GC.player != null && I11II11ll1l11IlIlI1lll1 != null) {
         int var0 = GC.player.age - I1ll11lI11I1II1I1I1l111lIIlll;
         return var0 >= 0 && var0 <= 2 ? I11II11ll1l11IlIlI1lll1 : null;
      } else {
         return null;
      }
   }
}
