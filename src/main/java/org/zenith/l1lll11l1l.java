package org.zenith;

import java.nio.charset.StandardCharsets;
import java.util.UUID;
import lombok.Generated;

public class l1lll11l1l {
   private l1lll11l1l.II1Il11l111II11IIl ll1l1II1ll1lI1Il = l1lll11l1l.II1Il11l111II11IIl.IIlIlIl11II1I;
   private String name = "";
   private String II1IIIII1ll1IIIl1lI1l1IIlI1I = "";
   private String ll1lI11I11l1Il1II = "";
   private String I1Il11lI11lIIll1l = "";
   private long I1lllII11Il = System.currentTimeMillis();
   private static final int __avt = 23070;

   public static UUID I1I1lI111lII1() {
      return null;
   }

   @Generated
   public long l1lll1lllI1I11() {
      return this.I1lllII11Il;
   }

   public boolean EmoteManager() {
      return this.ll1l1II1ll1lI1Il == l1lll11l1l.II1Il11l111II11IIl.l1II1IlIlIlIlI11I1;
   }

   @Generated
   public void lIll1Il1lll111l11l1I1llllI(String var1) {
      this.ll1lI11I11l1Il1II = var1;
   }

   @Generated
   public void l1I1IlllIlI(long var1) {
      this.I1lllII11Il = var1;
   }

   @Generated
   public String IIIlI11l111Il1ll1I1l1I1lllll() {
      return this.I1Il11lI11lIIll1l;
   }

   @Generated
   public l1lll11l1l.II1Il11l111II11IIl I1lIl1II11ll111l1lI1Il() {
      return this.ll1l1II1ll1lI1Il;
   }

   @Generated
   public String getName() {
      return this.name;
   }

   @Generated
   public void lIIIlI1III1(String var1) {
      this.I1Il11lI11lIIll1l = var1;
   }

   @Generated
   public String lIIl1llIlI1I11Il1I1Illll() {
      return this.II1IIIII1ll1IIIl1lI1l1IIlI1I;
   }

   @Generated
   public void setName(String var1) {
      this.name = var1;
   }

   @Generated
   public String CancellableEvent() {
      return this.ll1lI11I11l1Il1II;
   }

   @Generated
   public void II1Il11l111II11IIl(l1lll11l1l.II1Il11l111II11IIl var1) {
      this.ll1l1II1ll1lI1Il = var1;
   }

   public UUID I1I1lI1Illl1I1Il() {
      try {
         return UUID.fromString(this.II1IIIII1ll1IIIl1lI1l1IIlI1I);
      } catch (Exception var2) {
         return offlineUuid(this.name);
      }
   }

   public static l1lll11l1l I1l11IIlIIIll1l1lI1II(String var0) {
      if (__avt == 23070) {
         l1lll11l1l var1 = new l1lll11l1l();
         var1.ll1l1II1ll1lI1Il = l1lll11l1l.II1Il11l111II11IIl.IIlIlIl11II1I;
         var1.name = var0;
         var1.II1IIIII1ll1IIIl1lI1l1IIlI1I = offlineUuid(var0).toString();
         return var1;
      } else {
         throw new IllegalStateException();
      }
   }

   public static l1lll11l1l II1Il11l111II11IIl(String var0, UUID var1, String var2, String var3) {
      if (__avt == 23070) {
         l1lll11l1l var4 = new l1lll11l1l();
         var4.ll1l1II1ll1lI1Il = l1lll11l1l.II1Il11l111II11IIl.l1II1IlIlIlIlI11I1;
         var4.name = var0;
         var4.II1IIIII1ll1IIIl1lI1l1IIlI1I = var1.toString();
         var4.ll1lI11I11l1Il1II = var2;
         var4.I1Il11lI11lIIll1l = var3;
         return var4;
      } else {
         throw new IllegalStateException();
      }
   }

   public static UUID offlineUuid(String var0) {
      return UUID.nameUUIDFromBytes(("OfflinePlayer:" + var0).getBytes(StandardCharsets.UTF_8));
   }

   @Generated
   public void I1I1lI111lII1(String var1) {
      this.II1IIIII1ll1IIIl1lI1l1IIlI1I = var1;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public enum II1Il11l111II11IIl {
      IIlIlIl11II1I,
      l1II1IlIlIlIlI11I1;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
