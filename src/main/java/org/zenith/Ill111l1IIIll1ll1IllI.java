package org.zenith;

import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.EventTarget;
import java.util.ArrayList;
import java.util.List;
import lombok.Generated;

public class Ill111l1IIIll1ll1IllI {
   private III11l1l1Il111lII1I1IIl llI1l1ll1llIIIIlIlll1111ll;
   private III11l1l1Il111lII1I1IIl l1ll1lIl1lIlI1IIIl11I1I = III11l1l1Il111lII1I1IIl.l11I1llIlIlllIllI11Ill1;
   private final Animation IIl1Il1IIIIlI1Il11I1;
   private final I1l11IIlIIIll1l1lI1II colorCycleIcon;
   private final List<III11l1l1Il111lII1I1IIl> lllll1l1l11111111IlIllI1 = new ArrayList<>(
      List.of(III11l1l1Il111lII1I1IIl.l11I1llIlIlllIllI11Ill1, III11l1l1Il111lII1I1IIl.Ill1lIII1lI11lI11l1I, III11l1l1Il111lII1I1IIl.I1lIlI1llll1I1II1llII1)
   );
   private int I1lIIlIll1llIllII = 0;
   private static final int __avt = 23070;

   public Ill111l1IIIll1ll1IllI() {
      EventManager.register(this);
      this.IIl1Il1IIIIlI1Il11I1 = new Animation(200L, 1.0F, Ill111IlI11l.I1I11lIII111lIll1);
      this.IIl1Il1IIIIlI1Il11I1.setDone(true);
      this.colorCycleIcon = new I1l11IIlIIIll1l1lI1II(1700L);
   }

   private void II1Il11l111II11IIl(
      List<Color> var1,
      Color var2,
      Color var3,
      Color var4,
      Color var5
   ) {
      var1.set(0, var2);
      var1.set(1, var3);
      var1.set(2, var4);
      var1.set(3, var5);
   }

   public void Ill111l1IIIll1ll1IllI(String var1) {
      if (var1 != null) {
         III11l1l1Il111lII1I1IIl var2;
         switch (var1) {
            case "Dark":
               var2 = III11l1l1Il111lII1I1IIl.l11I1llIlIlllIllI11Ill1;
               break;
            case "Light":
               var2 = III11l1l1Il111lII1I1IIl.Ill1lIII1lI11lI11l1I;
               break;
            case "Custom":
               var2 = III11l1l1Il111lII1I1IIl.I1lIlI1llll1I1II1llII1;
               break;
            default:
               return;
         }

         this.II1Il11l111II11IIl(var2);
      }
   }

   @Generated
   public int l1111IlI1I1lIlIIIIl1lIlIIlI() {
      return this.I1lIIlIll1llIllII;
   }

   public boolean l1I1IlllIlI(III11l1l1Il111lII1I1IIl var1) {
      return this.l1ll1lIl1lIlI1IIIl11I1I == var1;
   }

   @Generated
   public List<III11l1l1Il111lII1I1IIl> llllllIl1I1() {
      return this.lllll1l1l11111111IlIllI1;
   }

   public org.zenith.utility.render.display.base.lIIl11l111lIIl1ll getGlowColor() {
      return org.zenith.utility.render.display.base.lIIl11l111lIIl1ll.II1Il11l111II11IIl(
         this.getGlowColor(0), this.getGlowColor(90), this.getGlowColor(180), this.getGlowColor(270)
      );
   }

   public Color getClientColor(int var1) {
      return l1lII1IIl1lllll1II11l11IIl.II1Il11l111II11IIl(
         4, var1, this.l1ll1IlI11lll11I1IlIl1l1IlIl1().lI11lIl11Il11111llll(), this.l1ll1IlI11lll11I1IlIl1l1IlIl1().lll11111llI1lI11I()
      );
   }

   public III11l1l1Il111lII1I1IIl l1ll1IlI11lll11I1IlIl1l1IlIl1() {
      return this.IIl1Il1IIIIlI1Il11I1.isDone()
         ? this.l1ll1lIl1lIlI1IIIl11I1I
         : this.llI1l1ll1llIIIIlIlll1111ll.II1Il11l111II11IIl(this.l1ll1lIl1lIlI1IIIl11I1I, this.IIl1Il1IIIIlI1Il11I1.I1IlII1l1l1lll());
   }

   @Generated
   public I1l11IIlIIIll1l1lI1II getColorCycleIcon() {
      return this.colorCycleIcon;
   }

   public void II1lIl111II1l1I1ll1IlI1II1ll1() {
      if (__avt == 23070) {
         if (this.IIl1Il1IIIIlI1Il11I1.isDone()) {
            this.llI1l1ll1llIIIIlIlll1111ll = this.l1ll1lIl1lIlI1IIIl11I1I;
            this.I1lIIlIll1llIllII = (this.I1lIIlIll1llIllII + 1) % this.lllll1l1l11111111IlIllI1.size();
            this.l1ll1lIl1lIlI1IIIl11I1I = this.lllll1l1l11111111IlIllI1.get(this.I1lIIlIll1llIllII);
            this.IIl1Il1IIIIlI1Il11I1.reset();
         }
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public III11l1l1Il111lII1I1IIl l11lIl1lI1l11IIl11I1IIll() {
      return this.llI1l1ll1llIIIIlIlll1111ll;
   }

   public Color getGlowColor(int var1) {
      return l1lII1IIl1lllll1II11l11IIl.II1Il11l111II11IIl(
         4, var1, this.l1ll1IlI11lll11I1IlIl1l1IlIl1().l11lIII1I1lll11Il1(), this.l1ll1IlI11lll11I1IlIl1l1IlIl1().lIlII1IlIllIll1lll11lIIII1IIl1()
      );
   }

   public void II1Il11l111II11IIl(III11l1l1Il111lII1I1IIl var1) {
      if (__avt == 23070) {
         if (this.IIl1Il1IIIIlI1Il11I1.isDone()) {
            this.llI1l1ll1llIIIIlIlll1111ll = this.l1ll1lIl1lIlI1IIIl11I1I;
            this.l1ll1lIl1lIlI1IIIl11I1I = var1;
            int var2 = this.lllll1l1l11111111IlIllI1.indexOf(var1);
            if (var2 != -1) {
               this.I1lIIlIll1llIllII = var2;
            }

            this.IIl1Il1IIIIlI1Il11I1.reset();
         }
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public Animation Illlll111() {
      return this.IIl1Il1IIIIlI1Il11I1;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @EventTarget
   public void onRenderScreen(RenderScreenEvent var1) {
      this.colorCycleIcon.update();
      this.IIl1Il1IIIIlI1Il11I1.II1Il11l111II11IIl(1.0F);
   }

   public org.zenith.utility.render.display.base.lIIl11l111lIIl1ll getClientColor() {
      return org.zenith.utility.render.display.base.lIIl11l111lIIl1ll.II1Il11l111II11IIl(
         this.getClientColor(0), this.getClientColor(90), this.getClientColor(180), this.getClientColor(270)
      );
   }
}
