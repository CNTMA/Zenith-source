package org.zenith;

import java.util.Collection;
import org.zenith.client.screens.nlgui.style.GuiStyle;
import org.zenith.utility.render.display.base.CustomDrawContext;

public abstract class l1IIl1III extends ll1lIl1II1IIl1l {
   private static final float lIIIllIIII1I111l11lI = 14.0F + GuiStyle.PADDING.intValue() / 2.0F;
   private final String II1IllIllI1Il1IlIIIlIII;
   private final String I11IlllI11IlI11lI1III1;
   private final Animation l1II111III1Il = new Animation(200L, 100.0F, Ill111IlI11l.ClientTickEvent);
   private final Animation Ill1I1llIlll = new Animation(200L, 0.0F, Ill111IlI11l.ClientTickEvent);
   private static final int __avt = __aetherealVaultGate();

   protected void II1Il11l111II11IIl(CustomDrawContext var1, Collection<? extends l1IIl1III.II1Il11l111II11IIl> var2) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      float var3 = this.x;
      float var4 = this.y;
      float var5 = (float)(
         20.0F + GuiStyle.PADDING.intValue() / 2.0F + var2.stream().mapToDouble(var0 -> lIIIllIIII1I111l11lI * var0.l11lI1111I1IIIll11llIII1()).sum()
      );
      float var6 = (float)var2.stream().mapToDouble(l1IIl1III.II1Il11l111II11IIl::width).max().orElse(0.0);
      var6 = this.l1II111III1Il
         .II1Il11l111II11IIl(Math.max(II1l11Il1IIlIlIIl.I1lll11Il1l1lIllIll(this.II1IllIllI1Il1IlIIIlIII, this.I11IlllI11IlI11lI1III1), var6));
      this.width = var6;
      this.height = var5;
      this.Ill1I1llIlll.II1Il11l111II11IIl(this.IlII11IIl1Ill11I1Ill1ll() || !var2.isEmpty());
      var1.pushMatrix();
      II1l11Il1IIlIlIIl.l1I1IlllIlI(var1, var3 + var6 / 2.0F, var4 + var5 / 2.0F, this.Ill1I1llIlll.I1IlII1l1l1lll());
      II1l11Il1IIlIlIIl.II1Il11l111II11IIl(var1, var3, var4, var6, var5);
      II1l11Il1IIlIlIIl.II1Il11l111II11IIl(var1, var3, var4, var6, this.II1IllIllI1Il1IlIIIlIII, this.I11IlllI11IlI11lI1III1);
      if (this.Ill1I1llIlll.I1IlII1l1l1lll() == 1.0F) {
         float var7 = var4 + 20.0F;
         var1.enableScissor((int)var3, (int)var4, (int)(var3 + var6), (int)(var4 + var5));

         for (l1IIl1III.II1Il11l111II11IIl var9 : var2) {
            var9.IllI1l1l1(var1, var3, var7, var6);
            var7 += lIIIllIIII1I111l11lI * var9.l11lI1111I1IIIll11llIII1();
         }

         var1.disableScissor();
      }

      var1.popMatrix();
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   protected static void l1I1IlllIlI(CustomDrawContext var0, float var1, float var2, float var3, float var4) {
      if (__avt == 23070) {
         II1l11Il1IIlIlIIl.l1I1IlllIlI(var0, var1 + var3 / 2.0F, var2 + 7.0F, var4);
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   protected float l1l11I11l11l1Il11I1l() {
      return this.Ill1I1llIlll.I1IlII1l1l1lll();
   }

   protected l1IIl1III(
      String var1, float var2, float var3, float var4, float var5, float var6, float var7, ll1lIl1II1IIl1l.II1Il11l111II11IIl var8, String var9, String var10
   ) {
      super(var1, var2, var3, var4, var5, var6, var7, var8);
      this.II1IllIllI1Il1IlIIIlIII = var9;
      this.I11IlllI11IlI11lI1III1 = var10;
   }

   protected interface II1Il11l111II11IIl {
      float width();

      float l11lI1111I1IIIll11llIII1();

      void IllI1l1l1(CustomDrawContext var1, float var2, float var3, float var4);
   }
}
