package org.zenith;

import net.minecraft.util.math.Vec3d;

public interface l1lIlI11ll11l111 {
   Color lI11lIl11Il11111llll();

   Vec3d IlI11lIlIII1I1II();

   String I1llI1I1lI1I111l11lI1l();

   default float IlllIl1IIII(float var1) {
      return this.getAlpha();
   }

   float getAlpha();

   float getSize();

   boolean ll11I11l11I1IlllI1I1();

   float l1llIl1I11ll11l();

   Vec3d l111Illlll11I1IIIl();
}
