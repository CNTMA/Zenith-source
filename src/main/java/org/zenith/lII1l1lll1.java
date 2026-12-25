package org.zenith;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.zenith.utility.render.display.base.CustomDrawContext;

public class lII1l1lll1 extends ll1lIl1II1IIl1l {
   private final ListSetting infoBoxes = new ListSetting("hud.infoBoxes", "hud.infoBoxes.desc");
   private final ListSetting.II1Il11l111II11IIl ll1I1l1Il11IIlIlI1 = new ListSetting.II1Il11l111II11IIl(
      this.infoBoxes, "hud.infoBoxes.coordinates", true
   );
   private final ListSetting.II1Il11l111II11IIl IlIIlI1lllI1IIl1111I = new ListSetting.II1Il11l111II11IIl(this.infoBoxes, "BPS", true);
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public lII1l1lll1(String var1, float var2, float var3, float var4, float var5, float var6, float var7, ll1lIl1II1IIl1l.II1Il11l111II11IIl var8) {
      super(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   @Override
   public void l1IIl11lI(CustomDrawContext var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (GC.player != null && II1l11Il1IIlIlIIl.style() != null) {
         boolean var2 = !this.ll1I1l1Il11IIlIlI1.isEnabled() && !this.IlIIlI1lllI1IIl1111I.isEnabled();
         ArrayList var3 = new ArrayList(2);
         if (var2 || this.ll1I1l1Il11IIlIlI1.isEnabled()) {
            int var4 = (int)GC.player.getX();
            int var5 = (int)GC.player.getY();
            int var6 = (int)GC.player.getZ();
            if (I1lIIIll1lIIl1IllllIlIll11.isActive_R1()) {
               var4 = I1lIIIll1lIIl1IllllIlIll11.I1l1I1II1ll1ll1111(var4);
               var6 = I1lIIIll1lIIl1IllllIlIll11.AgentRotationConfig(var6);
            }

            var3.add(
               new II1l11Il1IIlIlIIl.II1Il11l111II11IIl(
                  "Y",
                  List.of(
                     II1l11Il1IIlIlIIl.II1Il11l111II11IIl.I1l1II1IIl111IIlI1ll1l111II(String.valueOf(var4)),
                     II1l11Il1IIlIlIIl.II1Il11l111II11IIl.lllIlIlI1lI1111l("x "),
                     II1l11Il1IIlIlIIl.II1Il11l111II11IIl.I1l1II1IIl111IIlI1ll1l111II(String.valueOf(var5)),
                     II1l11Il1IIlIlIIl.II1Il11l111II11IIl.lllIlIlI1lI1111l("y "),
                     II1l11Il1IIlIlIIl.II1Il11l111II11IIl.I1l1II1IIl111IIlI1ll1l111II(String.valueOf(var6)),
                     II1l11Il1IIlIlIIl.II1Il11l111II11IIl.lllIlIlI1lI1111l("z")
                  )
               )
            );
         }

         if (var2 || this.IlIIlI1lllI1IIl1111I.isEnabled()) {
            double var7 = Math.hypot(GC.player.getX() - GC.player.lastX, GC.player.getZ() - GC.player.lastZ) * 20.0;
            var3.add(II1l11Il1IIlIlIIl.II1Il11l111II11IIl.l1IIl11lI("4", String.format(Locale.US, "%.2f", var7), " bps"));
         }

         this.width = II1l11Il1IIlIlIIl.CloudAvatarApi(var3);
         this.height = var3.isEmpty() ? 0.0F : 17.0F;
         II1l11Il1IIlIlIIl.II1Il11l111II11IIl(var1, this.x, this.y, var3);
      }
   }
}
