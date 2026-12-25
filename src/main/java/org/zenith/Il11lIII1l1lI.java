package org.zenith;

import java.util.ArrayList;
import java.util.Locale;
import org.zenith.utility.render.display.base.CustomDrawContext;

public class Il11lIII1l1lI extends ll1lIl1II1IIl1l {
   private final ListSetting infoBoxes = new ListSetting("hud.infoBoxes", "hud.infoBoxes.desc");
   private final ListSetting.II1Il11l111II11IIl II1II11lIll = new ListSetting.II1Il11l111II11IIl(this.infoBoxes, "TPS", true);
   private final ListSetting.II1Il11l111II11IIl IIllIllI1lIII111llllI1l11 = new ListSetting.II1Il11l111II11IIl(
      this.infoBoxes, "Ping", true
   );
   private final ListSetting.II1Il11l111II11IIl Il1lI1IlII1Il1I = new ListSetting.II1Il11l111II11IIl(this.infoBoxes, "FPS", true);
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public Il11lIII1l1lI(String var1, float var2, float var3, float var4, float var5, float var6, float var7, ll1lIl1II1IIl1l.II1Il11l111II11IIl var8) {
      super(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   @Override
   public void l1IIl11lI(CustomDrawContext var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (GC.player != null && II1l11Il1IIlIlIIl.style() != null) {
         boolean var2 = !this.II1II11lIll.isEnabled() && !this.IIllIllI1lIII111llllI1l11.isEnabled() && !this.Il1lI1IlII1Il1I.isEnabled();
         ArrayList var3 = new ArrayList(3);
         if (var2 || this.II1II11lIll.isEnabled()) {
            String var4 = String.format(Locale.US, "%.2f", org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lI1IlIl1I11II111l11l().I1l11IlIlI());
            var3.add(II1l11Il1IIlIlIIl.II1Il11l111II11IIl.l1IIl11lI("h", var4, " tps"));
         }

         if (var2 || this.IIllIllI1lIII111llllI1l11.isEnabled()) {
            var3.add(II1l11Il1IIlIlIIl.II1Il11l111II11IIl.l1IIl11lI("H", lI11lIlllIIlIIl1IlIll1II1.llI111IIII111lIIIll1lI1l(), " ms"));
         }

         if (var2 || this.Il1lI1IlII1Il1I.isEnabled()) {
            var3.add(II1l11Il1IIlIlIIl.II1Il11l111II11IIl.l1IIl11lI("F", String.valueOf(GC.getCurrentFps()), " fps"));
         }

         this.width = II1l11Il1IIlIlIIl.CloudAvatarApi(var3);
         this.height = var3.isEmpty() ? 0.0F : 17.0F;
         II1l11Il1IIlIlIIl.II1Il11l111II11IIl(var1, this.x, this.y, var3);
      }
   }
}
