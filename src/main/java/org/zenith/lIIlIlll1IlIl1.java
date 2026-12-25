package org.zenith;

import com.google.gson.JsonObject;
import java.util.List;
import java.util.function.Function;

public class lIIlIlll1IlIl1 extends ModeSetting {
   private final String l1l1111l11;
   private final Function<String, String> ll1I1llllIlIll1111111IIIllIlII;
   private String II1lIIlI1IlI1llIlIlIIIlI = "";
   private String shown = "";
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public boolean IIIIlIIl11I1lll11() {
      String var1 = this.I11l1llII1Il();
      if (var1.equals(this.shown)) {
         return false;
      }

      this.II1lIIlI1IlI1llIlIlIIIlI = var1;
      this.shown = var1;
      return true;
   }

   public String I11l1llII1Il() {
      String var1 = this.get();
      return var1.equals(this.l1l1111l11) ? "" : var1;
   }

   @Override
   public void load(JsonObject var1) {
      this.II1lIIlI1IlI1llIlIlIIIlI = var1.get(String.valueOf(this.key)).getAsString();
      this.set(this.II1lIIlI1IlI1llIlIlIIIlI.isEmpty() ? this.l1l1111l11 : this.II1lIIlI1IlI1llIlIlIIIlI);
      this.shown = this.I11l1llII1Il();
   }

   public void NetRegionManager(List<String> var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      this.IIIIlIIl11I1lll11();
      this.getValues().clear();
      new ModeSetting.II1Il11l111II11IIl(this, this.l1l1111l11);

      for (String var3 : var1) {
         if (var3 != null && !var3.isBlank() && !var3.equals(this.l1l1111l11)) {
            new lIIlIlll1IlIl1.II1Il11l111II11IIl(this, var3);
         }
      }

      this.set(this.II1lIIlI1IlI1llIlIlIIIlI.isEmpty() ? this.l1l1111l11 : this.II1lIIlI1IlI1llIlIlIIIlI);
      if (this.IlI1ll1lIIl1() == null || !this.getValues().contains(this.IlI1ll1lIIl1())) {
         this.getValues().getFirst().IIllI1lIlI11II1IllI();
      }

      this.shown = this.I11l1llII1Il();
   }

   @Override
   public void safe(JsonObject var1) {
      this.IIIIlIIl11I1lll11();
      var1.addProperty(String.valueOf(this.key), this.II1lIIlI1IlI1llIlIlIIIlI);
   }

   public void ll1I1lI1l11ll(String var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      this.set(var1 != null && !var1.isEmpty() ? var1 : this.l1l1111l11);
      this.IIIIlIIl11I1lll11();
   }

   public lIIlIlll1IlIl1(String var1, String var2, String var3, Function<String, String> var4) {
      super(var1, var2);
      this.l1l1111l11 = var3;
      this.ll1I1llllIlIll1111111IIIllIlII = var4;
      new ModeSetting.II1Il11l111II11IIl(this, var3);
   }

   final class II1Il11l111II11IIl extends ModeSetting.II1Il11l111II11IIl {
      private static final int __avt = 23070;

      @Override
      public String getName() {
         if (__avt == 23070) {
            return lIIlIlll1IlIl1.this.ll1I1llllIlIll1111111IIIllIlII.apply(this.getKey());
         } else {
            throw new IllegalStateException();
         }
      }

      private II1Il11l111II11IIl(ModeSetting var2, String var3) {
         super(var2, var3);
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
