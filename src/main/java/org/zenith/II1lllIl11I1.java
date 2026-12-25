package org.zenith;

import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.EventTarget;
import lombok.Generated;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public class II1lllIl11I1 {
   private BlockPos I11lIIIlIl1l1II11ll11lll;
   private BlockPos I111II1I1III1I1l1l;
   private final IlI11lIIlIl1Il1I1lI IlIlI111Il111I11IIIlI1l11I = new IlI11lIIlIl1Il1I1lI();
   private static final int __avt = 23070;

   @Generated
   public IlI11lIIlIl1Il1I1lI l1lIllIl1lIIIIl11lIl1lIll() {
      return this.IlIlI111Il111I11IIIlI1l11I;
   }

   public void II1Il11l111II11IIl(BlockPos var1) {
      if (__avt == 23070) {
         this.I11lIIIlIl1l1II11ll11lll = var1;
         this.IlIlI111Il111I11IIIlI1l11I.reset();
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public BlockPos l11l11llllI11111Il1IIll() {
      return this.I11lIIIlIl1l1II11ll11lll;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public II1lllIl11I1() {
      EventManager.register(this);
   }

   public void l1I1IlllIlI(BlockPos var1) {
      if (__avt == 23070) {
         this.I111II1I1III1I1l1l = var1;
         this.IlIlI111Il111I11IIIlI1l11I.reset();
      } else {
         throw new IllegalStateException();
      }
   }

   @EventTarget
   public void onRender3D(Render3DEvent var1) {
      if (this.I11lIIIlIl1l1II11ll11lll != null && this.I111II1I1III1I1l1l != null && !this.IlIlI111Il111I11IIIlI1l11I.IIIIlIllI1111I1lIl(5000L)) {
         l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(
            new Box(new Vec3d(this.I11lIIIlIl1l1II11ll11lll), new Vec3d(this.I111II1I1III1I1l1l)).expand(1.5, 0.0, 1.5),
            II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(90).II11IllIIll1Ill1llIIlllIlI(),
            1.0F
         );
      } else {
         if (this.I11lIIIlIl1l1II11ll11lll != null) {
            l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(
               new Box(this.I11lIIIlIl1l1II11ll11lll), II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(90).II11IllIIll1Ill1llIIlllIlI(), 1.0F
            );
         }

         if (this.I111II1I1III1I1l1l != null) {
            l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(
               new Box(this.I111II1I1III1I1l1l), II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(90).II11IllIIll1Ill1llIIlllIlI(), 1.0F
            );
         }
      }
   }

   public void clear() {
      this.I11lIIIlIl1l1II11ll11lll = null;
      this.I111II1I1III1I1l1l = null;
   }

   @Generated
   public BlockPos lIlI1ll1I1I() {
      return this.I111II1I1III1I1l1l;
   }

   public void lIlI1ll1I1I(Render3DEvent var1) {
   }
}
