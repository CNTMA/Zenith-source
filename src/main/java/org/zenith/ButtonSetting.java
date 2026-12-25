package org.zenith;

import com.google.gson.JsonObject;
import lombok.Generated;

public class ButtonSetting extends Setting {
   private String icon;
   private Runnable Il1111l1l1lllI1IIIllllI1Il1;
   private static final int __avt = 23070;

   @Generated
   public void I1l11IIlIIIll1l1lI1II(Runnable var1) {
      this.Il1111l1l1lllI1IIIllllI1Il1 = var1;
   }

   @Generated
   public void lIllIlIIlIlIl1I(String var1) {
      this.icon = var1;
   }

   public ButtonSetting(String var1, String var2, Runnable var3) {
      this(var1, var2, "", var3);
   }

   @Generated
   public String getIcon() {
      return this.icon;
   }

   public void toggle() {
      if (__avt == 23070) {
         this.Il1111l1l1lllI1IIIllllI1Il1.run();
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public Runnable ll11111lI11l11IlI() {
      return this.Il1111l1l1lllI1IIIllllI1Il1;
   }

   public ButtonSetting(String var1, String var2, String var3, Runnable var4) {
      super(var1, var3);
      this.Il1111l1l1lllI1IIIllllI1Il1 = var4;
      this.icon = var2;
   }

   @Override
   public void load(JsonObject var1) {
   }

   @Override
   public void safe(JsonObject var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }
   }

   public ButtonSetting(String var1, Runnable var2) {
      this(var1, "t", var2);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void load(String var1, String var2, String var3, Runnable var4) {
   }
}
