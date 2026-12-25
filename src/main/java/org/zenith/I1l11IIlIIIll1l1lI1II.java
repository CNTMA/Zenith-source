package org.zenith;

public class I1l11IIlIIIll1l1lI1II {
   private final Animation ll1l1111ll1llII11llI11llIIII1;
   private float RenderScreenEvent;
   private static final int __avt = 23070;

   public org.zenith.utility.render.display.base.lIIl11l111lIIl1ll II1Il11l111II11IIl(Color var1, Color var2) {
      float var3 = (float)((Math.sin(Math.toRadians(this.RenderScreenEvent)) + 1.0) / 2.0);
      float var4 = (float)((Math.sin(Math.toRadians(this.RenderScreenEvent + 90.0F)) + 1.0) / 2.0);
      float var5 = (float)((Math.sin(Math.toRadians(this.RenderScreenEvent + 180.0F)) + 1.0) / 2.0);
      float var6 = (float)((Math.sin(Math.toRadians(this.RenderScreenEvent + 270.0F)) + 1.0) / 2.0);
      Color var7 = var1.IllI1l1l1(var2, var3);
      Color var8 = var1.IllI1l1l1(var2, var4);
      Color var9 = var1.IllI1l1l1(var2, var5);
      Color var10 = var1.IllI1l1l1(var2, var6);
      return org.zenith.utility.render.display.base.lIIl11l111lIIl1ll.II1Il11l111II11IIl(var7, var10, var8, var9);
   }

   public I1l11IIlIIIll1l1lI1II(long var1) {
      this.ll1l1111ll1llII11llI11llIIII1 = new Animation(var1, Ill111IlI11l.I1I11lIII111lIll1);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public org.zenith.utility.render.display.base.lIIl11l111lIIl1ll IIlIlIl11II1I() {
      if (__avt == 23070) {
         Color var1 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle().getPrimaryColor().lI11lIl11Il11111llll();
         return this.II1Il11l111II11IIl(var1);
      } else {
         throw new IllegalStateException();
      }
   }

   public org.zenith.utility.render.display.base.lIIl11l111lIIl1ll II1Il11l111II11IIl(Color var1) {
      return this.II1Il11l111II11IIl(var1, var1.I1lllIIlIlll(0.4F));
   }

   public void update() {
      if (__avt == 23070) {
         this.ll1l1111ll1llII11llI11llIIII1.II1Il11l111II11IIl(1.0F);
         this.RenderScreenEvent = this.ll1l1111ll1llII11llI11llIIII1.I1IlII1l1l1lll() * 360.0F;
         if (this.RenderScreenEvent >= 360.0F) {
            this.RenderScreenEvent = 0.0F;
            this.ll1l1111ll1llII11llI11llIIII1.reset();
         }
      } else {
         throw new IllegalStateException();
      }
   }
}
