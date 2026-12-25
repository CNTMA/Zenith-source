package org.zenith;

import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;

public class Il1l1II1lI1IIlII111 extends I1Ill1ll1IIlIIIllIIlI implements II1IIlIIll111 {
   private IlI1Il1I11 VQ;
   private IlI1Il1I11 VR;
   private IlI1Il1I11 VS;
   private IlI1Il1I11 VT;
   private IlI1Il1I11 VU;
   private IlI1Il1I11 VV;
   private static final int __avt = 23070;

   public void II1Il11l111II11IIl(
      float var1, float var2, float var3, float var4, float var5, float var6, float var7, org.zenith.utility.render.display.base.II1Il11l111II11IIl var8
   ) {
      if (__avt == 23070) {
         this.VQ.l1I1IlllIlI(var1, var2);
         this.VR.l1I1IlllIlI(var3, var4);
         this.VS.I111IIll11l(var8.I1I1IIIlllI(), var8.llll1III1IIl(), var8.l11lII1I1II11I1111lIllII1IIIl(), var8.IIl11l1lll());
         this.VT.Illll1l1l1Il(var5);
         this.VU.Illll1l1l1Il(var6 * 0.5F);
         this.VV.Illll1l1l1Il(var7);
      } else {
         throw new IllegalStateException();
      }
   }

   public Il1l1II1lI1IIlII111(Identifier var1) {
      super(var1, VertexFormats.POSITION_COLOR);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Override
   protected void l111IlIlllIlIIl1lllI1II1() {
      if (__avt == 23070) {
         this.VQ = this.lI11llll1I11II1("Size");
         this.VR = this.lI11llll1I11II1("ShapeSize");
         this.VS = this.lI11llll1I11II1("Radius");
         this.VT = this.lI11llll1I11II1("Padding");
         this.VU = this.lI11llll1I11II1("Sigma");
         this.VV = this.lI11llll1I11II1("Spread");
         super.l111IlIlllIlIIl1lllI1II1();
      } else {
         throw new IllegalStateException();
      }
   }
}
