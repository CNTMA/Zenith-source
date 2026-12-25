package org.zenith;

import lombok.Generated;

public class l1Illl1lllllll1l1l1l1IlI11l1 {
   private String host = "";
   private int port = 1080;
   private l1Illl1lllllll1l1l1l1IlI11l1.II1Il11l111II11IIl I1II1IlIIlI = l1Illl1lllllll1l1l1l1IlI11l1.II1Il11l111II11IIl.I11II11IllII1I1l11;
   private String username = "";
   private String password = "";
   private static final int __avt = 23070;

   @Generated
   public void NetRegionManager(int var1) {
      this.port = var1;
   }

   public void getUsername(String var1) {
   }

   public static l1Illl1lllllll1l1l1l1IlI11l1 II1Il11l111II11IIl(String var0, l1Illl1lllllll1l1l1l1IlI11l1.II1Il11l111II11IIl var1) {
      if (__avt == 23070) {
         if (var0 == null) {
            return null;
         }

         String[] var2 = var0.trim().split(":", 4);
         if (var2.length < 2) {
            return null;
         }

         int var3;
         try {
            var3 = Integer.parseInt(var2[1].trim());
         } catch (NumberFormatException var6) {
            return null;
         }

         if (var3 > 0 && var3 <= 65535) {
            String var4 = var2.length > 2 ? var2[2] : "";
            String var5 = var2.length > 3 ? var2[3] : "";
            return new l1Illl1lllllll1l1l1l1IlI11l1(var2[0].trim(), var3, var1, var4, var5);
         } else {
            return null;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public l1Illl1lllllll1l1l1l1IlI11l1() {
   }

   public l1Illl1lllllll1l1l1l1IlI11l1(String var1, int var2, l1Illl1lllllll1l1l1l1IlI11l1.II1Il11l111II11IIl var3, String var4, String var5) {
      this.host = var1;
      this.port = var2;
      this.I1II1IlIIlI = var3;
      this.username = var4 == null ? "" : var4;
      this.password = var5 == null ? "" : var5;
   }

   @Override
   public String toString() {
      return this.I1II1IlIIlI + " " + this.lIII11lI1lI111I();
   }

   public boolean IlIlI1lIl11I1IlII1Il11lII1l() {
      return this.username != null && !this.username.isEmpty();
   }

   @Generated
   public int l1lIIII1IIIIl1lI1I1II1l1l11II1() {
      return this.port;
   }

   @Generated
   public l1Illl1lllllll1l1l1l1IlI11l1.II1Il11l111II11IIl llllII11IllIIl1IIllIIl1I() {
      return this.I1II1IlIIlI;
   }

   public boolean isValid() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return this.host != null && !this.host.isBlank() && this.port > 0 && this.port <= 65535;
      }
   }

   @Generated
   public String getUsername() {
      return this.username;
   }

   @Generated
   public void I1l1I1II1ll1ll1111(String var1) {
      this.username = var1;
   }

   @Generated
   public void II1Il11l111II11IIl(l1Illl1lllllll1l1l1l1IlI11l1.II1Il11l111II11IIl var1) {
      this.I1II1IlIIlI = var1;
   }

   @Generated
   public String III11llI111I() {
      return this.password;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Generated
   public void llIl1I1l1Il1IlIlI(String var1) {
      this.host = var1;
   }

   @Generated
   public void AgentRotationConfig(String var1) {
      this.password = var1;
   }

   public String lIII11lI1lI111I() {
      return this.host + ":" + this.port;
   }

   @Generated
   public String I11I1II1llI1l() {
      return this.host;
   }

   public enum II1Il11l111II11IIl {
      I11II11IllII1I1l11,
      lIlIIIlIIllIIll11I;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
