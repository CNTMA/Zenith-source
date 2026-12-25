package org.zenith;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.function.Supplier;
import lombok.Generated;

public class ModeSetting extends Setting {
   private final List<ModeSetting.II1Il11l111II11IIl> values = new ArrayList<>();
   private ModeSetting.II1Il11l111II11IIl value;
   private static final int __avt = 23070;

   public String get() {
      return this.value != null ? this.value.getKey() : "";
   }

   public ModeSetting(String var1, String var2) {
      super(var1, var2);
   }

   public ModeSetting(String var1, String var2, String... var3) {
      super(var1, var2);

      for (String var7 : var3) {
         if (!var7.isEmpty()) {
            new ModeSetting.II1Il11l111II11IIl(this, var7);
         }
      }

      if (!this.values.isEmpty()) {
         this.value = this.values.getFirst();
      }
   }

   public ModeSetting.II1Il11l111II11IIl I11Il11I11llI1111l1I1ll1l() {
      List var1 = this.values.stream().filter(ModeSetting.II1Il11l111II11IIl::isSelected).toList();
      return !var1.isEmpty() ? (ModeSetting.II1Il11l111II11IIl)var1.get(new Random().nextInt(var1.size())) : null;
   }

   public boolean lIl11IlII1Ill111llIll(String var1) {
      return this.value.getKey().equals(var1);
   }

   @Generated
   public ModeSetting.II1Il11l111II11IIl IlI1ll1lIIl1() {
      return this.value;
   }

   @Generated
   public void l1I1IlllIlI(ModeSetting.II1Il11l111II11IIl var1) {
      this.value = var1;
   }

   public ModeSetting(String var1, Supplier<Boolean> var2, String... var3) {
      this(var1, "", var2, var3);
   }

   @Override
   public void safe(JsonObject var1) {
      var1.addProperty(String.valueOf(this.key), this.get());
   }

   public void II1Il11l111II11IIl(ModeSetting.II1Il11l111II11IIl var1) {
      if (__avt == 23070) {
         this.values.remove(var1);
         if (this.value == var1 && !this.values.isEmpty()) {
            this.value = this.values.getFirst();
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public boolean lI1IlIl1I11II111l11l(int var1) {
      return this.values.get(var1).isSelected();
   }

   public void set(String var1) {
      if (__avt == 23070) {
         this.values.stream().filter(var1x -> var1x.getKey().equals(var1)).findFirst().ifPresent(var1x -> this.value = var1x);
      } else {
         throw new IllegalStateException();
      }
   }

   public int getIndex() {
      return this.values.indexOf(this.value);
   }

   @Generated
   public List<ModeSetting.II1Il11l111II11IIl> getValues() {
      return this.values;
   }

   public ModeSetting(String var1, String var2, Supplier<Boolean> var3, String... var4) {
      super(var1, var2);

      for (String var8 : var4) {
         if (!var8.isEmpty()) {
            new ModeSetting.II1Il11l111II11IIl(this, var8);
         }
      }

      if (!this.values.isEmpty()) {
         this.value = this.values.getFirst();
      }

      this.setVisible(var3);
   }

   @Override
   public void load(JsonObject var1) {
      this.set(var1.get(String.valueOf(this.key)).getAsString());
   }

   public static class II1Il11l111II11IIl {
      private final ModeSetting l111l11Il1l1lIlIlIII111Il1;
      private final String I1111lI1IllI1IlIIlII1Il1llIII1;
      private final String description;
      private static final int __avt = 23070;

      @Override
      public String toString() {
         return this.I1111lI1IllI1IlIIlII1Il1llIII1;
      }

      public II1Il11l111II11IIl(ModeSetting var1, String var2) {
         this.l111l11Il1l1lIlIlIII111Il1 = var1;
         this.I1111lI1IllI1IlIIlII1Il1llIII1 = var2;
         this.description = "";
         if (var1.values.isEmpty()) {
            this.IIllI1lIlI11II1IllI();
         }

         var1.values.add(this);
      }

      public String getName() {
         if (__avt == 23070) {
            return org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate(this.I1111lI1IllI1IlIIlII1Il1llIII1);
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Generated
      public String getKey() {
         return this.I1111lI1IllI1IlIIlII1Il1llIII1;
      }

      @Generated
      public String getDescription() {
         return this.description;
      }

      public II1Il11l111II11IIl(ModeSetting var1, String var2, String var3) {
         this.l111l11Il1l1lIlIlIII111Il1 = var1;
         this.I1111lI1IllI1IlIIlII1Il1llIII1 = var2;
         this.description = var3;
         if (var1.values.isEmpty()) {
            this.IIllI1lIlI11II1IllI();
         }

         var1.values.add(this);
      }

      @Generated
      public ModeSetting ll1llIllIl1llll1IlIIl1ll() {
         return this.l111l11Il1l1lIlIlIII111Il1;
      }

      public ModeSetting.II1Il11l111II11IIl IIllI1lIlI11II1IllI() {
         if (__avt == 23070) {
            this.l111l11Il1l1lIlIlIII111Il1.l1I1IlllIlI(this);
            return this;
         } else {
            throw new IllegalStateException();
         }
      }

      @Override
      public boolean equals(Object var1) {
         if (var1 == this) {
            return true;
         } else if (var1 != null && var1.getClass() == this.getClass()) {
            ModeSetting.II1Il11l111II11IIl var2 = (ModeSetting.II1Il11l111II11IIl)var1;
            return Objects.equals(this.l111l11Il1l1lIlIlIII111Il1, var2.l111l11Il1l1lIlIlIII111Il1)
               && Objects.equals(this.I1111lI1IllI1IlIIlII1Il1llIII1, var2.I1111lI1IllI1IlIIlII1Il1llIII1)
               && Objects.equals(this.description, var2.description);
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         return Objects.hash(this.l111l11Il1l1lIlIlIII111Il1, this.I1111lI1IllI1IlIIlII1Il1llIII1, this.description);
      }

      public boolean isSelected() {
         return this.l111l11Il1l1lIlIlIII111Il1.IlI1ll1lIIl1() == this;
      }
   }
}
