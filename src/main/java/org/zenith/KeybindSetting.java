package org.zenith;

import com.google.gson.JsonObject;
import java.util.function.Supplier;
import lombok.Generated;

public class KeybindSetting extends Setting {
   private String nameKey;
   private int keyCode;
   private int modifiers;
   private static final int __avt = 23070;

   public KeybindSetting(String var1, String var2, int var3) {
      super(var1, var2);
      this.keyCode = var3;
      this.nameKey = I1llIl11Il.IIlI1I11II1l1l11Il(var3);
   }

   @Override
   public void load(JsonObject var1) {
      int var2 = var1.has(this.key + "_mods") ? var1.get(this.key + "_mods").getAsInt() : 0;
      this.setBind(var1.get(String.valueOf(this.key)).getAsInt(), var2);
   }

   public void setKeyCode(int var1) {
      if (__avt == 23070) {
         this.setBind(var1, 0);
      } else {
         throw new IllegalStateException();
      }
   }

   public KeybindSetting(String var1, int var2, Supplier<Boolean> var3) {
      this(var1, "", var2, var3);
   }

   public KeybindSetting(String var1) {
      this(var1, "");
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Generated
   public int getModifiers() {
      return this.modifiers;
   }

   public KeybindSetting(String var1, Supplier<Boolean> var2) {
      this(var1, "", var2);
   }

   @Generated
   public String getNameKey() {
      return this.nameKey;
   }

   public void s1rIII(int var1) {
   }

   public KeybindSetting(String var1, String var2, int var3, Supplier<Boolean> var4) {
      super(var1, var2);
      this.setVisible(var4);
      this.keyCode = var3;
      this.nameKey = I1llIl11Il.IIlI1I11II1l1l11Il(var3);
   }

   public KeybindSetting(String var1, int var2) {
      this(var1, "", var2);
   }

   @Override
   public void safe(JsonObject var1) {
      var1.addProperty(String.valueOf(this.key), this.getKeyCode());
      var1.addProperty(this.key + "_mods", this.modifiers);
   }

   public KeybindSetting(String var1, String var2, Supplier<Boolean> var3) {
      super(var1, var2);
      this.setVisible(var3);
      this.keyCode = -1;
      this.nameKey = I1llIl11Il.IIlI1I11II1l1l11Il(this.keyCode);
   }

   public void setBind(int var1, int var2) {
      if (__avt == 23070) {
         this.keyCode = var1;
         this.modifiers = I1llIl11Il.Il11II1lIl1II1l1IIlI(var2);
         this.nameKey = I1llIl11Il.lI1lIIlIIll1(this.keyCode, this.modifiers);
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public int getKeyCode() {
      return this.keyCode;
   }

   public KeybindSetting(String var1, String var2) {
      super(var1, var2);
      this.keyCode = -1;
      this.nameKey = "";
   }
}
