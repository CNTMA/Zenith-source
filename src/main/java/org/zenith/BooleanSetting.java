package org.zenith;

import com.google.gson.JsonObject;
import java.util.function.Supplier;
import lombok.Generated;

public class BooleanSetting extends Setting {
   private boolean enabled;
   private final String description;
   private static final int __avt = 23070;

   public BooleanSetting(String var1, boolean var2, Supplier<Boolean> var3) {
      super(var1, "");
      this.enabled = var2;
      this.setVisible(var3);
      this.description = "";
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static BooleanSetting of(String var0, boolean var1) {
      if (__avt == 23070) {
         return new BooleanSetting(var0, var1);
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public String getDescription() {
      if (__avt == 23070) {
         return II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate(this.description);
      } else {
         throw new IllegalStateException();
      }
   }

   public static BooleanSetting of(String var0) {
      return new BooleanSetting(var0, true);
   }

   @Override
   public void safe(JsonObject var1) {
      var1.addProperty(String.valueOf(this.key), this.isEnabled());
   }

   @Override
   public void load(JsonObject var1) {
      this.setEnabled(var1.get(String.valueOf(this.key)).getAsBoolean());
   }

   public void toggle() {
      this.enabled = !this.enabled;
   }

   @Generated
   public boolean isEnabled() {
      return this.enabled;
   }

   public BooleanSetting(String var1, String var2, boolean var3, Supplier<Boolean> var4) {
      super(var1, var2);
      this.enabled = var3;
      this.setVisible(var4);
      this.description = var2;
   }

   public BooleanSetting setEnabled(String var1) {
      return null;
   }

   @Generated
   public void setEnabled(boolean var1) {
      this.enabled = var1;
   }

   public BooleanSetting(String var1, boolean var2) {
      super(var1, "");
      this.enabled = var2;
      this.description = "";
   }

   public BooleanSetting(String var1, String var2, boolean var3) {
      super(var1, var2);
      this.enabled = var3;
      this.description = var2;
   }
}
