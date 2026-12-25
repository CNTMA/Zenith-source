package org.zenith;

import com.google.gson.JsonObject;
import java.util.function.Supplier;
import lombok.Generated;

public abstract class Setting {
   protected final String key;
   protected final String description;
   protected Supplier<Boolean> visible;
   protected Supplier<String> titleKey;
   protected Supplier<String> tipKey;
   private static final int __avt = 23070;

   @Generated
   public Supplier<String> getTitleKey() {
      return this.titleKey;
   }

   @Generated
   public void setTitleKey(Supplier<String> var1) {
      this.titleKey = var1;
   }

   public abstract void safe(JsonObject var1);

   @Generated
   public void setVisible(Supplier<Boolean> var1) {
      this.visible = var1;
   }

   public boolean isVisible() {
      return this.visible.get();
   }

   public Setting(String var1) {
      this(var1, "");
   }

   public String getDescription() {
      if (__avt == 23070) {
         return II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate(this.tipKey == null ? this.description : this.tipKey.get());
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public String getKey() {
      return this.key;
   }

   public abstract void load(JsonObject var1);

   public Setting(String var1, String var2) {
      this.key = var1;
      this.description = var2 != null ? var2 : "";
      this.setVisible(() -> true);
   }

   public String getName() {
      if (__avt == 23070) {
         return II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate(this.titleKey == null ? this.key : this.titleKey.get());
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Generated
   public void setTipKey(Supplier<String> var1) {
      this.tipKey = var1;
   }

   @Generated
   public Supplier<Boolean> getVisible() {
      return this.visible;
   }

   @Generated
   public Supplier<String> getTipKey() {
      return this.tipKey;
   }
}
