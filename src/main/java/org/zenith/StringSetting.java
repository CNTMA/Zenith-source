package org.zenith;

import com.google.gson.JsonObject;
import java.util.function.Predicate;
import java.util.function.Supplier;
import lombok.Generated;

public class StringSetting extends Setting {
   private final StringSetting.II1Il11l111II11IIl II1ll1Ill11I1IIlllI1lIlll1l;
   private String value;
   private final String IlI11l1I1III1I1Ill1lI1I;
   private boolean llIIlI1IlIIlIl11I1IIIIII;
   private boolean live;
   private static final int __avt = 23070;

   public StringSetting I1llllIlIlllI1I111() {
      if (__avt == 23070) {
         this.llIIlI1IlIIlIl11I1IIIIII = true;
         return this;
      } else {
         throw new IllegalStateException();
      }
   }

   public StringSetting(String var1, String var2, String var3, String var4, Supplier<Boolean> var5, StringSetting.II1Il11l111II11IIl var6) {
      super(var1, var2);
      this.value = var3;
      this.IlI11l1I1III1I1Ill1lI1I = var4;
      this.II1ll1Ill11I1IIlllI1lIlll1l = var6 == null ? StringSetting.II1Il11l111II11IIl.II11IIIl11ll1lIIl1IIIIII() : var6;
      this.setVisible(var5);
   }

   public StringSetting(String var1, String var2, String var3, String var4, StringSetting.II1Il11l111II11IIl var5) {
      super(var1, var2);
      this.value = var3;
      this.IlI11l1I1III1I1Ill1lI1I = var4;
      this.II1ll1Ill11I1IIlllI1lIlll1l = var5 == null ? StringSetting.II1Il11l111II11IIl.II11IIIl11ll1lIIl1IIIIII() : var5;
   }

   @Override
   public void safe(JsonObject var1) {
      var1.addProperty(String.valueOf(this.key), this.value);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Generated
   public StringSetting.II1Il11l111II11IIl lllII11l1I1() {
      return this.II1ll1Ill11I1IIlllI1lIlll1l;
   }

   public StringSetting I1II1ll1Il() {
      if (__avt == 23070) {
         this.live = true;
         return this;
      } else {
         throw new IllegalStateException();
      }
   }

   public StringSetting(String var1, String var2, String var3, Supplier<Boolean> var4, StringSetting.II1Il11l111II11IIl var5) {
      this(var1, "", var2, var3, var4, var5);
   }

   @Generated
   public boolean isLive() {
      return this.live;
   }

   public StringSetting(String var1, String var2, String var3) {
      this(var1, "", var2, var3);
   }

   public StringSetting(String var1, String var2, String var3, StringSetting.II1Il11l111II11IIl var4) {
      this(var1, "", var2, var3, var4);
   }

   public StringSetting(String var1, String var2, String var3, String var4, Supplier<Boolean> var5) {
      super(var1, var2);
      this.value = var3;
      this.IlI11l1I1III1I1Ill1lI1I = var4;
      this.II1ll1Ill11I1IIlllI1lIlll1l = StringSetting.II1Il11l111II11IIl.II11IIIl11ll1lIIl1IIIIII();
      this.setVisible(var5);
   }

   public StringSetting(String var1, String var2, String var3, String var4) {
      super(var1, var2);
      this.value = var3;
      this.IlI11l1I1III1I1Ill1lI1I = var4;
      this.II1ll1Ill11I1IIlllI1lIlll1l = StringSetting.II1Il11l111II11IIl.II11IIIl11ll1lIIl1IIIIII();
   }

   @Generated
   public boolean lIIIII1I1I1I1I11I11l1() {
      return this.llIIlI1IlIIlIl11I1IIIIII;
   }

   @Generated
   public String getValue() {
      return this.value;
   }

   @Generated
   public void setValue(String var1) {
      this.value = var1;
   }

   public StringSetting(String var1, String var2, String var3, Supplier<Boolean> var4) {
      this(var1, "", var2, var3, var4);
   }

   @Generated
   public String Il1l1l1lIll11Il111IlIIlIIll() {
      return this.IlI11l1I1III1I1Ill1lI1I;
   }

   public boolean l1Illl11lI1l11I1lI1llII1l11I1(String var1) {
      if (this.II1ll1Ill11I1IIlllI1lIlll1l.lII1l1IlI11Ill1l1(var1)) {
         this.value = var1;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void load(JsonObject var1) {
      if (var1.has(String.valueOf(this.key))) {
         String var2 = var1.get(String.valueOf(this.key)).getAsString();
         this.l1Illl11lI1l11I1lI1llII1l11I1(var2);
      }
   }

   public abstract static class II1Il11l111II11IIl {
      private final int maxLength;
      private static final int __avt = 23070;

      public abstract boolean lII1l1IlI11Ill1l1(String var1);

      public static StringSetting.II1Il11l111II11IIl II11IIIl11ll1lIIl1IIIIII() {
         if (__avt == 23070) {
            return new StringSetting.II1Il11l111II11IIl(Integer.MAX_VALUE) {
               private static final int __avt = 23070;

               @Override
               public boolean lII1l1IlI11Ill1l1(String var1) {
                  if (__avt == 23070) {
                     return var1 != null;
                  } else {
                     throw new IllegalStateException();
                  }
               }

               private static int __aetherealVaultGate() {
                  return 23070;
               }
            };
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public static StringSetting.II1Il11l111II11IIl II1Il11l111II11IIl(int var0, final Predicate<String> var1) {
         return new StringSetting.II1Il11l111II11IIl(var0) {
            private static final int __avt = 23070;

            @Override
            public boolean lII1l1IlI11Ill1l1(String var1x) {
               if (__avt != 23070) {
                  throw new IllegalStateException();
               } else {
                  return var1x != null && var1.test(var1x);
               }
            }

            private static int __aetherealVaultGate() {
               return 23070;
            }
         };
      }

      @Generated
      public int IlII1I1Ill1IIlll111I1Il11lI1I() {
         return this.maxLength;
      }

      public II1Il11l111II11IIl() {
         this.maxLength = Integer.MAX_VALUE;
      }

      public static StringSetting.II1Il11l111II11IIl lIIl1llIlI1I11Il1I1Illll(final int var0) {
         if (__avt == 23070) {
            return new StringSetting.II1Il11l111II11IIl(var0) {
               private static final int __avt = 23070;

               private static int __aetherealVaultGate() {
                  return 23070;
               }

               @Override
               public boolean lII1l1IlI11Ill1l1(String var1) {
                  if (__avt != 23070) {
                     throw new IllegalStateException();
                  } else {
                     return var1 != null && var1.length() <= var0;
                  }
               }
            };
         } else {
            throw new IllegalStateException();
         }
      }

      @Generated
      public II1Il11l111II11IIl(int var1) {
         this.maxLength = var1;
      }
   }
}
