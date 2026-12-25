package org.zenith;

import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;

public class lIIIIIIIl1lI1 extends I1Ill1ll1IIlIIIllIIlI implements II1IIlIIll111 {
   private IlI1Il1I11 Wr;
   private IlI1Il1I11 Ws;
   private IlI1Il1I11 Wt;
   private IlI1Il1I11 Wu;
   private IlI1Il1I11 Wv;
   private static final int __avt = 23070;

   public lIIIIIIIl1lI1(Identifier var1) {
      super(var1, VertexFormats.POSITION_TEXTURE_COLOR);
   }

   @Override
   protected void l111IlIlllIlIIl1lllI1II1() {
      if (__avt == 23070) {
         this.Wr = this.lI11llll1I11II1("Resolution");
         this.Ws = this.lI11llll1I11II1("Offset");
         this.Wt = this.lI11llll1I11II1("Saturation");
         this.Wu = this.lI11llll1I11II1("TintIntensity");
         this.Wv = this.lI11llll1I11II1("TintColor");
         super.l111IlIlllIlIIl1lllI1II1();
      } else {
         throw new IllegalStateException();
      }
   }

   public void lII1l1l11IllII1lIllIIlIlIIl111(float var1) {
      if (__avt == 23070) {
         this.Ws.Illll1l1l1Il(var1);
         this.Wr.l1I1IlllIlI(1.0F / GD.getWidth(), 1.0F / GD.getHeight());
         this.Wt.Illll1l1l1Il(1.0F);
         this.Wu.Illll1l1l1Il(0.0F);
         this.Wv.l1I1lI1I11(1.0F, 1.0F, 1.0F);
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
