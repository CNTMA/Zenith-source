package org.zenith;

import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import org.lwjgl.glfw.GLFW;
import org.zenith.client.modules.impl.render.Interface;
import org.zenith.utility.render.display.base.CustomDrawContext;

public final class I111I11Illl1lllI11I1I11lI11111 implements Globals {
   private static final float llIlll1111l11I1III11lI1Il1lI = 5.0F;
   private static final float lII1IIlI1II111 = 4.0F;
   private static final float llII11lI1II11ll1III = 32.0F;
   private static final float IlIIlI1lIIIllII = 0.035F;
   private final Map<ll1lIl1II1IIl1l, I111I11Illl1lllI11I1I11lI11111.l1I1IlllIlI> IlllI1IlIl11l1ll1Il11ll1ll1I = new IdentityHashMap<>();
   private long ll1IlIII11IIII1Ill1I1l1Il1;
   private final List<I111I11Illl1lllI11I1I11lI11111.II1Il11l111II11IIl> IlIl1llIllII = new ArrayList<>();
   private ll1lIl1II1IIl1l II1l1lI11Ill1lI111I1llllIl1;
   private ll1lIl1II1IIl1l Il1II1IIlllll1l1I11l1IIIl1II1;
   private float lll1l1lIIlIlIIl1Il11II1l11;
   private float Illl1III1ll11;
   private float I11I111l1l11IIlIll1l1l1I1lIl1;
   private float II1Il1III11111Ill;
   private float I11II1llllll1lIll1;
   private float I1l1ll1l11l1lIlI1I1l11Il1Il;
   private float III1Il1llIIIlIl11lIlI1;
   private float I1IIl1II1l1I1lII;
   private float l1Il11Il111lII111l11I1lIlIl;
   private long last;
   private static final int __avt = 23070;

   private void II1Il11l111II11IIl(CustomDrawContext var1, boolean var2, float var3, float var4, float var5, Color var6, boolean var7) {
      if (!var7) {
         float var8 = 4.0F;
         float var9 = 4.0F;

         for (float var10 = var4; var10 < var5; var10 += var8 + var9) {
            float var11 = Math.min(var8, var5 - var10);
            if (var2) {
               var1.drawRect(var3 - 0.5F, var10, 1.0F, var11, var6);
            } else {
               var1.drawRect(var10, var3 - 0.5F, var11, 1.0F, var6);
            }
         }
      }
   }

   private void l1I1IlllIlI(ll1lIl1II1IIl1l var1) {
      float var2 = GC.getWindow().getScaledWidth();
      float var3 = GC.getWindow().getScaledHeight();
      var1.NetRegionManager(this.I11I111l1l11IIlIll1l1l1I1lIl1, this.II1Il1III11111Ill, var2, var3);
      var1.release();
      var1.lllllll1II111IlII1(1.0F);
      if (this.Il1II1IIlllll1l1I11l1IIIl1II1 == var1) {
         this.Il1II1IIlllll1l1I11l1IIIl1II1 = null;
      }
   }

   public boolean II1Il11l111II11IIl(ll1lIl1II1IIl1l var1) {
      return var1 != null && (var1 == this.II1l1lI11Ill1lI111I1llllIl1 || var1 == this.Il1II1IIlllll1l1I11l1IIIl1II1);
   }

   private static I111I11Illl1lllI11I1I11lI11111.IllI1l1l1 II1Il11l111II11IIl(float var0, float var1, List<I111I11Illl1lllI11I1I11lI11111.IllI1l1l1> var2) {
      I111I11Illl1lllI11I1I11lI11111.IllI1l1l1 var3 = null;
      float var4 = 5.0F;

      for (I111I11Illl1lllI11I1I11lI11111.IllI1l1l1 var6 : var2) {
         float var7 = Math.abs(var6.ll1lIl() - (var0 + var6.I1I1IIlII111llI1IIIIllll11() * var1));
         float var8 = var6.IlI1l1lI1111lI111I1IIllllIIII() ? 0.5F : 0.0F;
         if (var7 - var8 < var4) {
            var4 = var7 - var8;
            var3 = var6;
         }
      }

      return var3;
   }

   private List<I111I11Illl1lllI11I1I11lI11111.IllI1l1l1> l1I1IlllIlI(List<ll1lIl1II1IIl1l> var1, float var2) {
      ArrayList var3 = new ArrayList();
      float var4 = this.II1l1lI11Ill1lI111I1llllIl1.lI1ll11IlIl1II1lIlll1I(var2);
      float var5 = this.II1l1lI11Ill1lI111I1llllIl1.I1I1lI1Illl1I1Il(var2);
      var3.add(new I111I11Illl1lllI11I1I11lI11111.IllI1l1l1(var4, 0.0F, null, false));
      var3.add(new I111I11Illl1lllI11I1I11lI11111.IllI1l1l1(var5, 1.0F, null, false));
      var3.add(new I111I11Illl1lllI11I1I11lI11111.IllI1l1l1(var2 / 2.0F, 0.5F, null, true));

      for (ll1lIl1II1IIl1l var7 : var1) {
         if (var7 != this.II1l1lI11Ill1lI111I1llllIl1) {
            float var8 = var7.lIl11lIIIlI1lI1llll();
            float var9 = var8 + var7.lIl1IlllI1I1l1I1l();
            float var10 = (var8 + var9) / 2.0F;

            for (float var14 : new float[]{0.0F, 0.5F, 1.0F}) {
               var3.add(new I111I11Illl1lllI11I1I11lI11111.IllI1l1l1(var8, var14, var7, false));
               var3.add(new I111I11Illl1lllI11I1I11lI11111.IllI1l1l1(var10, var14, var7, false));
               var3.add(new I111I11Illl1lllI11I1I11lI11111.IllI1l1l1(var9, var14, var7, false));
            }

            var3.add(new I111I11Illl1lllI11I1I11lI11111.IllI1l1l1(var9 + 4.0F, 0.0F, var7, false));
            var3.add(new I111I11Illl1lllI11I1I11lI11111.IllI1l1l1(var8 - 4.0F, 1.0F, var7, false));
         }
      }

      return var3;
   }

   private List<I111I11Illl1lllI11I1I11lI11111.IllI1l1l1> II1Il11l111II11IIl(List<ll1lIl1II1IIl1l> var1, float var2) {
      ArrayList var3 = new ArrayList();
      float var4 = this.II1l1lI11Ill1lI111I1llllIl1.lllI1l1lllIl1l1(var2);
      float var5 = this.II1l1lI11Ill1lI111I1llllIl1.lllIlIIIII1l(var2);
      var3.add(new I111I11Illl1lllI11I1I11lI11111.IllI1l1l1(var4, 0.0F, null, false));
      var3.add(new I111I11Illl1lllI11I1I11lI11111.IllI1l1l1(var5, 1.0F, null, false));
      var3.add(new I111I11Illl1lllI11I1I11lI11111.IllI1l1l1(var2 / 2.0F, 0.5F, null, true));

      for (ll1lIl1II1IIl1l var7 : var1) {
         if (var7 != this.II1l1lI11Ill1lI111I1llllIl1) {
            float var8 = var7.llll1Il11Il1II11Ill1I1l1II();
            float var9 = var8 + var7.llI1I1l1III1III1l1();
            float var10 = (var8 + var9) / 2.0F;

            for (float var14 : new float[]{0.0F, 0.5F, 1.0F}) {
               var3.add(new I111I11Illl1lllI11I1I11lI11111.IllI1l1l1(var8, var14, var7, false));
               var3.add(new I111I11Illl1lllI11I1I11lI11111.IllI1l1l1(var10, var14, var7, false));
               var3.add(new I111I11Illl1lllI11I1I11lI11111.IllI1l1l1(var9, var14, var7, false));
            }

            var3.add(new I111I11Illl1lllI11I1I11lI11111.IllI1l1l1(var9 + 4.0F, 0.0F, var7, false));
            var3.add(new I111I11Illl1lllI11I1I11lI11111.IllI1l1l1(var8 - 4.0F, 1.0F, var7, false));
         }
      }

      return var3;
   }

   private static float lIll1Il1lll111l11l1I1llllI(float var0, float var1, float var2) {
      return var0 < var1 ? Math.min(var1, var0 + var2) : Math.max(var1, var0 - var2);
   }

   private void II1Il11l111II11IIl(CustomDrawContext var1, List<ll1lIl1II1IIl1l> var2, float var3, float var4, ll1lIl1II1IIl1l var5, boolean var6, boolean var7) {
      Color var8 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI()
         .MojangApi()
         .getCurrentStyle()
         .getPrimaryColor()
         .lI11lIl11Il11111llll();
      Color var9 = Color.Sa;
      if (this.l1Il11Il111lII111l11I1lIlIl > 0.01F) {
         float var10 = var3 / 2.0F;
         float var11 = var4 / 2.0F;
         this.II1Il11l111II11IIl(
            var1, true, var10, 0.0F, var4, var9.CosmeticsCatalog(0.1F * this.l1Il11Il111lII111l11I1lIlIl * this.I1IIl1II1l1I1lII), var6
         );
         this.II1Il11l111II11IIl(
            var1, false, var11, 0.0F, var3, var9.CosmeticsCatalog(0.1F * this.l1Il11Il111lII111l11I1lIlIl * this.I1IIl1II1l1I1lII), var7
         );
         var1.drawRoundedRect(
            var10 - 2.0F,
            var11 - 2.0F,
            4.0F,
            4.0F,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(2.0F),
            var9.CosmeticsCatalog(0.25F * this.l1Il11Il111lII111l11I1lIlIl * this.I1IIl1II1l1I1lII)
         );
      }

      for (ll1lIl1II1IIl1l var19 : var2) {
         I111I11Illl1lllI11I1I11lI11111.l1I1IlllIlI var12 = this.IlllI1IlIl11l1ll1Il11ll1ll1I.get(var19);
         float var13 = var12 == null ? 0.0F : var12.value;
         if (var13 > 0.02F && !var19.II1IIII11lI11() && var19 == var5 && !this.II1Il11l111II11IIl(var19)) {
            float var14 = 5.0F;
            float var15 = var19.llll1Il11Il1II11Ill1I1l1II() + var19.llI1I1l1III1III1l1();
            float var16 = var19.lIl11lIIIlI1lI1llll() + var19.lIl1IlllI1I1l1I1l();
            var1.drawRoundedRect(
               var15 - var14 + 1.0F,
               var16 - var14 + 1.0F,
               var14,
               var14,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.5F),
               var8.CosmeticsCatalog(0.85F * var13 * this.I1IIl1II1l1I1lII)
            );
         }
      }

      for (I111I11Illl1lllI11I1I11lI11111.II1Il11l111II11IIl var20 : this.IlIl1llIllII) {
         float var21 = var20.alpha * this.I1IIl1II1l1I1lII;
         if (!(var21 <= 0.01F)) {
            Color var22 = (var20.IllI1IlIl1IlIlIlIlI ? var9.IllI1l1l1(var8, 0.35F) : var8).CosmeticsCatalog(0.9F * var21);
            if (var20.I11lI11IIlIllI1lI1I111) {
               var1.drawRect(
                  var20.lI1ll11IIIl1111111Illl1 - 0.5F,
                  var20.I1lIllIII1llII1lIlIl1Il1IIllI,
                  1.0F,
                  var20.I1I1lllI11lIII - var20.I1lIllIII1llII1lIlIl1Il1IIllI,
                  var22
               );
               II1Il11l111II11IIl(var1, var20.lI1ll11IIIl1111111Illl1, var20.I1lIllIII1llII1lIlIl1Il1IIllI, var22);
               II1Il11l111II11IIl(var1, var20.lI1ll11IIIl1111111Illl1, var20.I1I1lllI11lIII, var22);
            } else {
               var1.drawRect(
                  var20.I1lIllIII1llII1lIlIl1Il1IIllI,
                  var20.lI1ll11IIIl1111111Illl1 - 0.5F,
                  var20.I1I1lllI11lIII - var20.I1lIllIII1llII1lIlIl1Il1IIllI,
                  1.0F,
                  var22
               );
               II1Il11l111II11IIl(var1, var20.I1lIllIII1llII1lIlIl1Il1IIllI, var20.lI1ll11IIIl1111111Illl1, var22);
               II1Il11l111II11IIl(var1, var20.I1I1lllI11lIII, var20.lI1ll11IIIl1111111Illl1, var22);
            }
         }
      }
   }

   public void end() {
      if (__avt == 23070) {
         if (this.II1l1lI11Ill1lI111I1llllIl1 != null) {
            this.Il1II1IIlllll1l1I11l1IIIl1II1 = this.II1l1lI11Ill1lI111I1llllIl1;
            this.II1l1lI11Ill1lI111I1llllIl1 = null;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public void cancel() {
      if (this.II1l1lI11Ill1lI111I1llllIl1 != null) {
         this.Il1II1IIlllll1l1I11l1IIIl1II1 = this.II1l1lI11Ill1lI111I1llllIl1;
         this.II1l1lI11Ill1lI111I1llllIl1 = null;
      }

      if (this.Il1II1IIlllll1l1I11l1IIIl1II1 != null) {
         this.l1I1IlllIlI(this.Il1II1IIlllll1l1I11l1IIIl1II1);
      }
   }

   private void II1Il11l111II11IIl(boolean var1, I111I11Illl1lllI11I1I11lI11111.IllI1l1l1 var2, float var3, float var4, float var5) {
      float var6;
      float var7;
      if (var2.Il1I1IIIl11I1IIlI() != null) {
         ll1lIl1II1IIl1l var8 = var2.Il1I1IIIl11I1IIlI();
         float var9 = var1 ? var8.lIl11lIIIlI1lI1llll() : var8.llll1Il11Il1II11Ill1I1l1II();
         float var10 = var9 + (var1 ? var8.lIl1IlllI1I1l1I1l() : var8.llI1I1l1III1III1l1());
         var6 = Math.min(var3, var9) - 3.0F;
         var7 = Math.max(var4, var10) + 3.0F;
      } else if (var2.IlI1l1lI1111lI111I1IIllllIIII()) {
         var6 = 0.0F;
         var7 = var5;
      } else {
         var6 = var3 - 6.0F;
         var7 = var4 + 6.0F;
      }

      for (I111I11Illl1lllI11I1I11lI11111.II1Il11l111II11IIl var13 : this.IlIl1llIllII) {
         if (var13.I11lI11IIlIllI1lI1I111 == var1 && Math.abs(var13.lI1ll11IIIl1111111Illl1 - var2.ll1lIl()) < 0.5F) {
            var13.Ill1lII1lII1lIllI1IIl1IIl = true;
            var13.lI1ll11IIIl1111111Illl1 = var2.ll1lIl();
            var13.I1lIllIII1llII1lIlIl1Il1IIllI = var6;
            var13.I1I1lllI11lIII = var7;
            return;
         }
      }

      I111I11Illl1lllI11I1I11lI11111.II1Il11l111II11IIl var12 = new I111I11Illl1lllI11I1I11lI11111.II1Il11l111II11IIl(
         var1, var2.IlI1l1lI1111lI111I1IIllllIIII(), var2.ll1lIl()
      );
      var12.I1lIllIII1llII1lIlIl1Il1IIllI = var6;
      var12.I1I1lllI11lIII = var7;
      var12.Ill1lII1lII1lIllI1IIl1IIl = true;
      this.IlIl1llIllII.add(var12);
   }

   public boolean II1Il11l111II11IIl(ll1lIl1II1IIl1l var1, float var2, float var3) {
      if (__avt == 23070) {
         if (var1 == null) {
            return false;
         }

         if (this.Il1II1IIlllll1l1I11l1IIIl1II1 != null && this.Il1II1IIlllll1l1I11l1IIIl1II1 != var1) {
            this.l1I1IlllIlI(this.Il1II1IIlllll1l1I11l1IIIl1II1);
         }

         this.II1l1lI11Ill1lI111I1llllIl1 = var1;
         this.Il1II1IIlllll1l1I11l1IIIl1II1 = null;
         this.I11II1llllll1lIll1 = var1.llll1Il11Il1II11Ill1I1l1II();
         this.I1l1ll1l11l1lIlI1I1l11Il1Il = var1.lIl11lIIIlI1lI1llll();
         this.I11I111l1l11IIlIll1l1l1I1lIl1 = this.I11II1llllll1lIll1;
         this.II1Il1III11111Ill = this.I1l1ll1l11l1lIlI1I1l11Il1Il;
         this.lll1l1lIIlIlIIl1Il11II1l11 = var2 - this.I11II1llllll1lIll1;
         this.Illl1III1ll11 = var3 - this.I1l1ll1l11l1lIlI1I1l11Il1Il;
         return true;
      } else {
         throw new IllegalStateException();
      }
   }

   public ll1lIl1II1IIl1l IllIllIII1lI11II1Il11lIll1II() {
      return this.II1l1lI11Ill1lI111I1llllIl1;
   }

   public void II1Il11l111II11IIl(CustomDrawContext var1, List<ll1lIl1II1IIl1l> var2, float var3, float var4, float var5, float var6, boolean var7) {
      long var8 = System.nanoTime();
      float var10 = this.last == 0L ? 0.016F : Math.min(0.05F, (float)(var8 - this.last) / 1.0E9F);
      this.last = var8;
      this.I1IIl1II1l1I1lII = lIll1Il1lll111l11l1I1llllI(this.I1IIl1II1l1I1lII, var7 ? 1.0F : 0.0F, var10 * 7.0F);
      this.III1Il1llIIIlIl11lIlI1 = lIll1Il1lll111l11l1I1llllI(
         this.III1Il1llIIIlIl11lIlI1, this.II1l1lI11Ill1lI111I1llllIl1 != null ? 1.0F : 0.0F, var10 * 9.0F
      );

      for (I111I11Illl1lllI11I1I11lI11111.II1Il11l111II11IIl var12 : this.IlIl1llIllII) {
         var12.Ill1lII1lII1lIllI1IIl1IIl = false;
      }

      ll1lIl1II1IIl1l var24 = this.II1l1lI11Ill1lI111I1llllIl1 != null ? this.II1l1lI11Ill1lI111I1llllIl1 : this.Il1II1IIlllll1l1I11l1IIIl1II1;
      boolean var25 = false;
      boolean var13 = false;
      if (this.II1l1lI11Ill1lI111I1llllIl1 != null && Float.isFinite(var3 - this.lll1l1lIIlIlIIl1Il11II1l11) && Float.isFinite(var4 - this.Illl1III1ll11)) {
         float var14 = var3 - this.lll1l1lIIlIlIIl1Il11II1l11;
         float var15 = var4 - this.Illl1III1ll11;
         boolean var16 = GLFW.glfwGetKey(GC.getWindow().getHandle(), 340) == 1;
         float var17 = this.II1l1lI11Ill1lI111I1llllIl1.llI1I1l1III1III1l1();
         float var18 = this.II1l1lI11Ill1lI111I1llllIl1.lIl1IlllI1I1l1I1l();
         I111I11Illl1lllI11I1I11lI11111.IllI1l1l1 var19 = var16 ? null : II1Il11l111II11IIl(var14, var17, this.II1Il11l111II11IIl(var2, var5));
         I111I11Illl1lllI11I1I11lI11111.IllI1l1l1 var20 = var16 ? null : II1Il11l111II11IIl(var15, var18, this.l1I1IlllIlI(var2, var6));
         this.I11I111l1l11IIlIll1l1l1I1lIl1 = var19 != null ? var19.ll1lIl() - var19.I1I1IIlII111llI1IIIIllll11() * var17 : var14;
         this.II1Il1III11111Ill = var20 != null ? var20.ll1lIl() - var20.I1I1IIlII111llI1IIIIllll11() * var18 : var15;
         float var21 = Interface.hr.III11l11Il1();
         if (var21 >= 1.0F) {
            if (var19 == null) {
               this.I11I111l1l11IIlIll1l1l1I1lIl1 = Math.round(this.I11I111l1l11IIlIll1l1l1I1lIl1 / var21) * var21;
            }

            if (var20 == null) {
               this.II1Il1III11111Ill = Math.round(this.II1Il1III11111Ill / var21) * var21;
            }
         }

         this.I11I111l1l11IIlIll1l1l1I1lIl1 = this.II1l1lI11Ill1lI111I1llllIl1.IlllIlllllllIIlI1lI11I11lIll(this.I11I111l1l11IIlIll1l1l1I1lIl1, var5);
         this.II1Il1III11111Ill = this.II1l1lI11Ill1lI111I1llllIl1.JsonFileUtils(this.II1Il1III11111Ill, var6);
         if (var19 != null) {
            this.II1Il11l111II11IIl(true, var19, this.II1Il1III11111Ill, this.II1Il1III11111Ill + var18, var6);
            var25 = var19.IlI1l1lI1111lI111I1IIllllIIII();
         }

         if (var20 != null) {
            this.II1Il11l111II11IIl(false, var20, this.I11I111l1l11IIlIll1l1l1I1lIl1, this.I11I111l1l11IIlIll1l1l1I1lIl1 + var17, var5);
            var13 = var20.IlI1l1lI1111lI111I1IIllllIIII();
         }
      }

      this.l1Il11Il111lII111l11I1lIlIl = lIll1Il1lll111l11l1I1llllI(
         this.l1Il11Il111lII111l11I1lIlIl, this.II1l1lI11Ill1lI111I1llllIl1 != null ? 1.0F : 0.0F, var10 * 6.0F
      );
      if (var24 != null) {
         if (!Float.isFinite(this.I11II1llllll1lIll1) || !Float.isFinite(this.I1l1ll1l11l1lIlI1I1l11Il1Il)) {
            this.I11II1llllll1lIll1 = var24.llll1Il11Il1II11Ill1I1l1II();
            this.I1l1ll1l11l1lIlI1I1l11Il1Il = var24.lIl11lIIIlI1lI1llll();
         }

         float var26 = 1.0F - (float)Math.exp(-var10 * 32.0F);
         this.I11II1llllll1lIll1 = this.I11II1llllll1lIll1 + (this.I11I111l1l11IIlIll1l1l1I1lIl1 - this.I11II1llllll1lIll1) * var26;
         this.I1l1ll1l11l1lIlI1I1l11Il1Il = this.I1l1ll1l11l1lIlI1I1l11Il1Il + (this.II1Il1III11111Ill - this.I1l1ll1l11l1lIlI1I1l11Il1Il) * var26;
         var24.NetRegionManager(this.I11II1llllll1lIll1, this.I1l1ll1l11l1lIlI1I1l11Il1Il, var5, var6);
         var24.lllllll1II111IlII1(1.0F + 0.035F * this.III1Il1llIIIlIl11lIlI1);
         if (var24 == this.Il1II1IIlllll1l1I11l1IIIl1II1
            && Math.abs(this.I11I111l1l11IIlIll1l1l1I1lIl1 - this.I11II1llllll1lIll1) < 0.15F
            && Math.abs(this.II1Il1III11111Ill - this.I1l1ll1l11l1lIlI1I1l11Il1Il) < 0.15F
            && this.III1Il1llIIIlIl11lIlI1 < 0.02F) {
            this.l1I1IlllIlI(var24);
         }
      }

      Iterator var27 = this.IlIl1llIllII.iterator();

      while (var27.hasNext()) {
         I111I11Illl1lllI11I1I11lI11111.II1Il11l111II11IIl var28 = (I111I11Illl1lllI11I1I11lI11111.II1Il11l111II11IIl)var27.next();
         var28.alpha = lIll1Il1lll111l11l1I1llllI(
            var28.alpha, var28.Ill1lII1lII1lIllI1IIl1IIl ? 1.0F : 0.0F, var10 * (var28.Ill1lII1lII1lIllI1IIl1IIl ? 14.0F : 6.0F)
         );
         if (!var28.Ill1lII1lII1lIllI1IIl1IIl && var28.alpha <= 0.01F) {
            var27.remove();
         }
      }

      ll1lIl1II1IIl1l var29 = null;
      if (var7) {
         for (int var30 = var2.size() - 1; var30 >= 0; var30--) {
            if (((ll1lIl1II1IIl1l)var2.get(var30)).l1I1IIl111Il1l1l(var3, var4)) {
               var29 = (ll1lIl1II1IIl1l)var2.get(var30);
               break;
            }
         }
      }

      ll1lIl1II1IIl1l var31 = var24 != null ? var24 : var29;
      long var32 = ++this.ll1IlIII11IIII1Ill1I1l1Il1;

      for (ll1lIl1II1IIl1l var35 : var2) {
         float var37 = var35 == var31 && var7 ? 1.0F : 0.0F;
         I111I11Illl1lllI11I1I11lI11111.l1I1IlllIlI var22 = this.IlllI1IlIl11l1ll1Il11ll1ll1I
            .computeIfAbsent(var35, var0 -> new I111I11Illl1lllI11I1I11lI11111.l1I1IlllIlI());
         float var23 = lIll1Il1lll111l11l1I1llllI(var22.value, var37, var10 * 12.0F);
         var22.value = var23;
         var22.IlIIlIIIIlIIIIlIl = var32;
         var35.II1Il11l111II11IIl(var23 * Math.max(this.I1IIl1II1l1I1lII, 0.001F), this.II1Il11l111II11IIl(var35));
      }

      Iterator var34 = this.IlllI1IlIl11l1ll1Il11ll1ll1I.entrySet().iterator();

      while (var34.hasNext()) {
         Entry var36 = (Entry)var34.next();
         if (((I111I11Illl1lllI11I1I11lI11111.l1I1IlllIlI)var36.getValue()).IlIIlIIIIlIIIIlIl != var32) {
            ((ll1lIl1II1IIl1l)var36.getKey()).II1Il11l111II11IIl(0.0F, false);
            var34.remove();
         }
      }

      if (!(this.I1IIl1II1l1I1lII <= 0.01F)) {
         this.II1Il11l111II11IIl(var1, var2, var5, var6, var29, var25, var13);
      }
   }

   private static List cancel(List var0, float var1) {
      return null;
   }

   private static void II1Il11l111II11IIl(CustomDrawContext var0, float var1, float var2, Color var3) {
      var0.drawRoundedRect(var1 - 1.5F, var2 - 1.5F, 3.0F, 3.0F, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.5F), var3);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static final class II1Il11l111II11IIl {
      final boolean I11lI11IIlIllI1lI1I111;
      final boolean IllI1IlIl1IlIlIlIlI;
      float lI1ll11IIIl1111111Illl1;
      float I1lIllIII1llII1lIlIl1Il1IIllI;
      float I1I1lllI11lIII;
      float alpha;
      boolean Ill1lII1lII1lIllI1IIl1IIl;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }

      II1Il11l111II11IIl(boolean var1, boolean var2, float var3) {
         this.I11lI11IIlIllI1lI1I111 = var1;
         this.IllI1IlIl1IlIlIlIlI = var2;
         this.lI1ll11IIIl1111111Illl1 = var3;
      }
   }

   public static final class IllI1l1l1 {
      private final float IllIl1lIlI1lI1l11IlI11l11l1I;
      private final float lIl111I11Illl1l11II11111II11Il;
      private final ll1lIl1II1IIl1l ll1II1I11IlI1lllllIlIll1Il;
      private final boolean llIII1IIIII1I11I1IlIlIl;
      private static final int __avt = 23070;

      public float I1I1IIlII111llI1IIIIllll11() {
         return this.lIl111I11Illl1l11II11111II11Il;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private IllI1l1l1(float var1, float var2, ll1lIl1II1IIl1l var3, boolean var4) {
         this.IllIl1lIlI1lI1l11IlI11l11l1I = var1;
         this.lIl111I11Illl1l11II11111II11Il = var2;
         this.ll1II1I11IlI1lllllIlIll1Il = var3;
         this.llIII1IIIII1I11I1IlIlIl = var4;
      }

      public float ll1lIl() {
         return this.IllIl1lIlI1lI1l11IlI11l11l1I;
      }

      public ll1lIl1II1IIl1l Il1I1IIIl11I1IIlI() {
         return this.ll1II1I11IlI1lllllIlIll1Il;
      }

      @Override
      public final String toString() {
         return "IllI1l1l1[" + "pos=" + this.IllIl1lIlI1lI1l11IlI11l11l1I + ", " + "anchor=" + this.lIl111I11Illl1l11II11111II11Il + ", " + "owner=" + this.ll1II1I11IlI1lllllIlIll1Il + ", " + "center=" + this.llIII1IIIII1I11I1IlIlIl + "]";
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.IllIl1lIlI1lI1l11IlI11l11l1I, this.lIl111I11Illl1l11II11111II11Il, this.ll1II1I11IlI1lllllIlIll1Il, this.llIII1IIIII1I11I1IlIlIl);
      }

      public boolean IlI1l1lI1111lI111I1IIllllIIII() {
         return this.llIII1IIIII1I11I1IlIlIl;
      }
   }

   public static final class l1I1IlllIlI {
      float value;
      long IlIIlIIIIlIIIIlIl;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }
}
