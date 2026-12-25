package org.zenith.utility.render.display.base;

import java.util.List;
import lombok.Generated;
import org.zenith.Color;

public class lIIl11l111lIIl1ll {
   protected final Color RR;
   protected final Color RS;
   protected final Color RT;
   protected final Color RU;
   private static final int __avt = 23070;

   @Generated
   public Color I1IIlIIIIIIll11llI1() {
      return this.RR;
   }

   @Generated
   public Color lllIIlIIll1Il1II1l111() {
      return this.RS;
   }

   public static lIIl11l111lIIl1ll II1Il11l111II11IIl(
      Color var0, Color var1, Color var2, Color var3
   ) {
      if (__avt == 23070) {
         return new lIIl11l111lIIl1ll(var0, var1, var2, var3);
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static lIIl11l111lIIl1ll llII1lI1I1l(List<Color> var0) {
      return new lIIl11l111lIIl1ll(
         (Color)var0.get(0),
         (Color)var0.get(1),
         (Color)var0.get(2),
         (Color)var0.get(3)
      );
   }

   @Generated
   public Color l1l1IlI1I11I1ll() {
      return this.RT;
   }

   public static lIIl11l111lIIl1ll IIlIlll11I1III1IIlIl111111ll(Color var0) {
      if (__avt == 23070) {
         return new lIIl11l111lIIl1ll(var0, var0, var0, var0);
      } else {
         throw new IllegalStateException();
      }
   }

   public lIIl11l111lIIl1ll lIl1I1IIIlll11Ill1() {
      return this;
   }

   @Generated
   public Color IIlIIl11I111IIl111l111IIl1I() {
      return this.RU;
   }

   protected lIIl11l111lIIl1ll(
      Color var1, Color var2, Color var3, Color var4
   ) {
      this.RR = var1;
      this.RS = var2;
      this.RT = var3;
      this.RU = var4;
   }

   public lIIl11l111lIIl1ll IllIII11lll1lIl11I(float var1) {
      return new lIIl11l111lIIl1ll(this.RR.I1lllIIlIlll(var1), this.RS.I1lllIIlIlll(var1), this.RT.I1lllIIlIlll(var1), this.RU.I1lllIIlIlll(var1));
   }
}
