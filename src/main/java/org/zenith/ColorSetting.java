package org.zenith;

import com.google.gson.JsonObject;
import java.util.function.Supplier;
import lombok.Generated;

public class ColorSetting extends Setting {
   private Color IIIl1llll1l11I11lI1lII1IIIII;
   private final ColorSetting.II1Il11l111II11IIl llIl11IIIIl1llIlll1;
   private static final int __avt = 23070;

   public ColorSetting(String var1, Color var2, Supplier<Boolean> var3) {
      this(var1, "", var2, () -> var2);
      this.setVisible(var3);
   }

   @Generated
   public Color lI11lIl11Il11111llll() {
      return this.IIIl1llll1l11I11lI1lII1IIIII;
   }

   public ColorSetting(String var1, String var2, Color var3) {
      this(var1, var2, var3, () -> var3);
   }

   public void IllI1l1l1(Color var1) {
      this.IIIl1llll1l11I11lI1lII1IIIII = var1;
   }

   public ColorSetting(String var1, Color var2) {
      this(var1, "", var2, () -> var2);
   }

   public void reset() {
      this.IIIl1llll1l11I11lI1lII1IIIII = this.llIl11IIIIl1llIlll1.getDefaultColor();
   }

   public Color l1111IlIlIII1ll1I(float var1) {
      return this.IIIl1llll1l11I11lI1lII1IIIII.I1lllIIlIlll(var1);
   }

   @Override
   public void safe(JsonObject var1) {
      var1.addProperty(String.valueOf(this.key), this.IIlI1l1l1Il1());
   }

   public int IIlI1l1l1Il1() {
      if (__avt == 23070) {
         return this.IIIl1llll1l11I11lI1lII1IIIII.II11IllIIll1Ill1llIIlllIlI();
      } else {
         throw new IllegalStateException();
      }
   }

   public void IIIlll111l111(int var1) {
      if (__avt == 23070) {
         this.IIIl1llll1l11I11lI1lII1IIIII = new Color(var1);
      } else {
         throw new IllegalStateException();
      }
   }

   public ColorSetting(String var1, String var2, Color var3, Supplier<Boolean> var4) {
      this(var1, var2, var3, () -> var3);
      this.setVisible(var4);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public ColorSetting(String var1, String var2, Color var3, ColorSetting.II1Il11l111II11IIl var4) {
      super(var1, var2);
      if (var3 == null) {
         throw new RuntimeException(var1 + " color is null");
      }

      this.IIIl1llll1l11I11lI1lII1IIIII = var3;
      this.IllI1l1l1(var3);
      this.llIl11IIIIl1llIlll1 = var4;
   }

   public ColorSetting(String var1, Color var2, ColorSetting.II1Il11l111II11IIl var3) {
      this(var1, "", var2, var3);
   }

   public ColorSetting(String var1, ColorSetting.II1Il11l111II11IIl var2) {
      this(var1, "", var2.getDefaultColor(), var2);
   }

   @Override
   public void load(JsonObject var1) {
      this.IIIlll111l111(var1.get(String.valueOf(this.key)).getAsInt());
   }

   public lIIIIIll1I1I1I reset_R1() {
      return null;
   }

   public void update() {
   }

   public ColorSetting(String var1, Color var2, Supplier<Boolean> var3, ColorSetting.II1Il11l111II11IIl var4) {
      this(var1, "", var2, var4);
      this.setVisible(var3);
   }

   public interface II1Il11l111II11IIl {
      Color getDefaultColor();
   }
}
