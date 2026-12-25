package org.zenith;

import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.text.Text;
import org.zenith.client.modules.impl.render.Interface;
import org.zenith.client.modules.impl.render.Menu;

public class Il1II1lIlll11II1111II1 {
   private static volatile Il1II1lIlll11II1111II1 lll1lll1lll1l1lII1I1111IIII;
   private lII1l1IlI11Ill1l1 IIIIlIll1II1I1Ill;
   private static final int __avt = 23070;

   public Il1II1lIlll11II1111II1() {
      lll1lll1lll1l1lII1I1111IIII = this;
      EventManager.register(this);
   }

   public void II1Il11l111II11IIl(lII1l1IlI11Ill1l1 var1) {
      if (__avt == 23070) {
         this.IIIIlIll1II1I1Ill = var1;
      } else {
         throw new IllegalStateException();
      }
   }

   public void II1Il11l111II11IIl(Module var1, boolean var2) {
      if (this.IIIIlIll1II1I1Ill != null
         && this.IIIIlIll1II1I1Ill.lIlI11I11l1()
         && !IllIlII1l1IIII11lllll1III1.lIIllII1ll()
         && Interface.hr.isEnabled()
         && Interface.hr.l1111II111lIlIIII1ll1l()) {
         this.IIIIlIll1II1I1Ill.II1Il11l111II11IIl(var1, var2);
      }
   }

   @EventTarget
   public void II1Il11l111II11IIl(ll1l11l11l1llI1 var1) {
      if (var1.getModule() != Menu.iH && !IllIlII1l1IIII11lllll1III1.lIIllII1ll()) {
         try {
            II1Il11l111II11IIl.l1I1IlllIlI().Animation().NbtItemFilter(var1.isEnabled());
         } catch (Exception var3) {
            var3.printStackTrace();
         }

         if (this.IIIIlIll1II1I1Ill != null && this.IIIIlIll1II1I1Ill.lIlI11I11l1() && Interface.hr.isEnabled() && Interface.hr.l1111II111lIlIIII1ll1l()) {
            this.IIIIlIll1II1I1Ill.II1Il11l111II11IIl(var1.getModule(), var1.isEnabled());
         }
      }
   }

   public static Il1II1lIlll11II1111II1 l1IllIIlIIl11l1I1IlI1IIl11Il1l() {
      if (__avt == 23070) {
         II1Il11l111II11IIl var0 = II1Il11l111II11IIl.l1I1IlllIlI();
         Il1II1lIlll11II1111II1 var1 = var0 == null ? null : var0.CaptchaLogger();
         if (var1 != null) {
            return var1;
         }

         Il1II1lIlll11II1111II1 var2 = lll1lll1lll1l1lII1I1111IIII;
         if (var2 == null) {
            synchronized (Il1II1lIlll11II1111II1.class) {
               var2 = lll1lll1lll1l1lII1I1111IIII;
               if (var2 == null) {
                  var2 = new Il1II1lIlll11II1111II1();
               }
            }
         }

         return var2;
      } else {
         throw new IllegalStateException();
      }
   }

   public void II1Il11l111II11IIl(String var1, Text var2) {
      if (this.IIIIlIll1II1I1Ill != null && !IllIlII1l1IIII11lllll1III1.lIIllII1ll() && Interface.hr.isEnabled() && Interface.hr.l1111II111lIlIIII1ll1l()) {
         this.IIIIlIll1II1I1Ill.l1I1IlllIlI(var1, var2);
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void II1Il11l111II11IIl(String var1, Text var2, long var3) {
      if (this.IIIIlIll1II1I1Ill != null && !IllIlII1l1IIII11lllll1III1.lIIllII1ll() && Interface.hr.isEnabled() && Interface.hr.l1111II111lIlIIII1ll1l()) {
         this.IIIIlIll1II1I1Ill.l1I1IlllIlI(var1, var2, var3);
      }
   }
}
