package org.zenith;

import com.google.gson.JsonObject;
import java.util.function.Supplier;
import lombok.Generated;

public class NumberSetting extends Setting {
   private final String suffix;
   private final String l1lI1lI1111ll1l;
   private float IIl1l1111ll;
   private final float min;
   private final float max;
   private final float lI1Illl111IIII1llI1I1Ill11IlI;
   private NumberSetting.II1Il11l111II11IIl I1lllIII111lllIlll11l;
   private NumberSetting.l1I1IlllIlI lll1lIllII111III1I;
   private static final int __avt = 23070;

   public NumberSetting II1Il11l111II11IIl(NumberSetting.II1Il11l111II11IIl var1) {
      if (__avt == 23070) {
         this.I1lllIII111lllIlll11l = var1;
         return this;
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public float III11ll1llIlIlI1lllIIl111I1() {
      return this.max;
   }

   public NumberSetting(String var1, float var2, float var3, float var4, float var5, String var6) {
      this(var1, var2, var3, var4, var5, var6, "%", null, null);
   }

   @Override
   public void load(JsonObject var1) {
      float var2 = var1.get(String.valueOf(this.key)).getAsFloat();
      if (Float.isFinite(var2)) {
         if (this.min <= this.max) {
            var2 = Math.max(this.min, Math.min(this.max, var2));
         }

         this.IllIIlIlllIIIIl1lIIl(var2);
      }
   }

   public NumberSetting.l1I1IlllIlI III11ll1llIlIlI1lllIIl111I1_R1() {
      return null;
   }

   public NumberSetting(String var1, float var2, float var3, float var4, float var5, Supplier<Boolean> var6) {
      this(var1, var2, var3, var4, var5, "", "%", var6, null);
   }

   @Override
   public String getDescription() {
      if (__avt == 23070) {
         return org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate(this.l1lI1lI1111ll1l);
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public void safe(JsonObject var1) {
      var1.addProperty(String.valueOf(this.key), this.IlIIl1IIl1IlI1IIl1Il1());
   }

   public NumberSetting(String var1, float var2, float var3, float var4, float var5, String var6, String var7) {
      this(var1, var2, var3, var4, var5, var6, var7, null, null);
   }

   public NumberSetting(
      String var1, float var2, float var3, float var4, float var5, String var6, Supplier<Boolean> var7, NumberSetting.l1I1IlllIlI var8
   ) {
      this(var1, var2, var3, var4, var5, "", var6, var7, var8);
   }

   @Generated
   public float l1I1l1lIIlI1I1lIl11lI1I() {
      return this.min;
   }

   @Generated
   public NumberSetting.II1Il11l111II11IIl l11llI1II1Il1l1III1() {
      return this.I1lllIII111lllIlll11l;
   }

   @Generated
   public NumberSetting.l1I1IlllIlI lIIlIlIl11III1I() {
      return this.lll1lIllII111III1I;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void IllIIlIlllIIIIl1lIIl(float var1) {
      float var2 = this.IIl1l1111ll;
      this.IIl1l1111ll = var1;
      if (this.lll1lIllII111III1I != null) {
         this.lll1lIllII111III1I.apply(var2, var1);
      }
   }

   @Generated
   public String getSuffix() {
      return this.suffix;
   }

   public NumberSetting(
      String var1, float var2, float var3, float var4, float var5, String var6, String var7, Supplier<Boolean> var8, NumberSetting.l1I1IlllIlI var9
   ) {
      super(var1, var6);
      this.min = var3;
      this.max = var4;
      this.IIl1l1111ll = var2;
      this.lI1Illl111IIII1llI1I1Ill11IlI = var5;
      this.l1lI1lI1111ll1l = var6 != null ? var6 : "";
      this.suffix = var7 != null ? var7 : "";
      this.lll1lIllII111III1I = var9;
      if (var8 != null) {
         this.setVisible(var8);
      }
   }

   public NumberSetting(String var1, float var2, float var3, float var4, float var5, String var6, String var7, Supplier<Boolean> var8) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, null);
   }

   @Generated
   public float I1IlIIl1lI1Il1ll11lI1II1l1lI1I() {
      return this.lI1Illl111IIII1llI1I1Ill11IlI;
   }

   @Generated
   public float IlIIl1IIl1IlI1IIl1Il1() {
      return this.IIl1l1111ll;
   }

   public NumberSetting(String var1, float var2, float var3, float var4, float var5, Supplier<Boolean> var6, NumberSetting.l1I1IlllIlI var7) {
      this(var1, var2, var3, var4, var5, "", "%", var6, var7);
   }

   public NumberSetting(String var1, float var2, float var3, float var4, float var5, NumberSetting.l1I1IlllIlI var6) {
      this(var1, var2, var3, var4, var5, "", "%", null, var6);
   }

   public NumberSetting(String var1, float var2, float var3, float var4, float var5) {
      this(var1, var2, var3, var4, var5, "", "%", null, null);
   }

   public interface II1Il11l111II11IIl {
      String text(float var1);
   }

   public interface l1I1IlllIlI {
      void apply(float var1, float var2);
   }
}
