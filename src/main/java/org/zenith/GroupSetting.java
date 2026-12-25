package org.zenith;

import com.google.common.collect.Lists;
import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;
import lombok.Generated;

public class GroupSetting extends Setting {
   private final List<Setting> settings;
   private boolean active;
   private static final int __avt = 23070;

   @Override
   public void safe(JsonObject var1) {
      this.IllI1l1l1(var1x -> var1x.safe(var1));
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public GroupSetting(String var1, Setting... var2) {
      this(var1, "", () -> true, var2);
   }

   @Generated
   public boolean isActive() {
      return this.active;
   }

   public void toggle() {
      if (__avt == 23070) {
         this.active = !this.active;
      } else {
         throw new IllegalStateException();
      }
   }

   public GroupSetting(String var1, String var2, Supplier<Boolean> var3, Setting... var4) {
      super(var1, var2);
      this.setVisible(var3);
      this.settings = Lists.newArrayList(Arrays.asList(var4));
      this.active = false;
   }

   public GroupSetting(String var1, String var2, Setting... var3) {
      this(var1, var2, () -> true, var3);
   }

   public <ratioSetting extends Setting> ratioSetting CancellableEvent(int var1) {
      if (__avt == 23070) {
         return (ratioSetting)this.settings.get(var1);
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public List<Setting> getSettings() {
      return this.settings;
   }

   @Override
   public void load(JsonObject var1) {
      this.IllI1l1l1(var1x -> {
         if (var1.has(var1x.getKey())) {
            var1x.load(var1);
         }
      });
   }

   public GroupSetting(String var1, Supplier<Boolean> var2, Setting... var3) {
      this(var1, "", var2, var3);
   }

   private void IllI1l1l1(Consumer<Setting> var1) {
      this.settings.forEach(var1);
   }
}
