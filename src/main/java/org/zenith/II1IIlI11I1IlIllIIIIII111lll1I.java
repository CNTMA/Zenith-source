package org.zenith;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public final class II1IIlI11I1IlIllIIIIII111lll1I {
   private final Map<String, byte[]> lll11l1llI11llllI1I1II;
   private final String IIllI1lllI1IlII11l111l;
   private final String l1II111l111l11llIlll;
   private final String I1I111llI11lIIl11Il1l;
   private final II1IIlI11I1IlIllIIIIII111lll1I.II1Il11l111II11IIl lI1IIIl1II1111l11lll111IIl1III;
   private static final int __avt = 23070;

   public byte[] llIllllIlI() {
      for (Entry var2 : this.lll11l1llI11llllI1I1II.entrySet()) {
         if (l1lI1l1111II111I11l((String)var2.getKey())) {
            return (byte[])var2.getValue();
         }
      }

      return null;
   }

   public String ll1lIIIIlII() {
      return this.l1II111l111l11llIlll;
   }

   private static byte[] l1I1IlllIlI(InputStream var0) throws IOException {
      ByteArrayOutputStream var1 = new ByteArrayOutputStream(8192);
      byte[] var2 = new byte[8192];

      int var3;
      while ((var3 = var0.read(var2)) > 0) {
         var1.write(var2, 0, var3);
      }

      return var1.toByteArray();
   }

   private static String l11II1IIl1IIlIll1IIl(byte[] var0) {
      return new String(var0, 0, Math.min(var0.length, 512), StandardCharsets.UTF_8);
   }

   public Map<String, byte[]> I1lII1lllll11IIlIIl1l11lII() {
      return this.lll11l1llI11llllI1I1II;
   }

   private static boolean l1lI1l1111II111I11l(String var0) {
      return var0.toLowerCase(Locale.ROOT).endsWith(".png");
   }

   public String lII1I1l1IlIIl1I() {
      return this.I1I111llI11lIIl11Il1l;
   }

   public II1IIlI11I1IlIllIIIIII111lll1I.II1Il11l111II11IIl Il1I11IIlllIl111l11I1I11() {
      if (__avt == 23070) {
         return this.lI1IIIl1II1111l11lll111IIl1III;
      } else {
         throw new IllegalStateException();
      }
   }

   public String ll1lI1l111lllllI1(String var1) {
      byte[] var2 = this.I1IIlll1lIlI11lll11l11lI1l(var1);
      return var2 == null ? null : new String(var2, StandardCharsets.UTF_8);
   }

   public void llllII1lIII1I1ll1lIIIl(Map var1, String var2, String var3, String var4, II1IIlI11I1IlIllIIIIII111lll1I.II1Il11l111II11IIl var5) {
   }

   public byte[] I1I11llII1ll11lII1ll1IllIl111(String var1) {
      if (var1 != null && !var1.isBlank()) {
         byte[] var2 = this.lll11l1llI11llllI1I1II.get(var1);
         if (var2 != null) {
            return var2;
         }

         String var3 = llllII1lIII1I1ll1lIIIl(var1).toLowerCase(Locale.ROOT);

         for (Entry var5 : this.lll11l1llI11llllI1I1II.entrySet()) {
            if (llllII1lIII1I1ll1lIIIl((String)var5.getKey()).toLowerCase(Locale.ROOT).equals(var3)) {
               return (byte[])var5.getValue();
            }
         }

         return this.llIllllIlI();
      } else {
         return this.llIllllIlI();
      }
   }

   public static II1IIlI11I1IlIllIIIIII111lll1I lIll1Il1lll111l11l1I1llllI(Path var0) throws IOException {
      try (InputStream var1 = Files.newInputStream(var0)) {
         return II1Il11l111II11IIl(var1);
      }
   }

   public byte[] I1IIlll1lIlI11lll11l11lI1l(String var1) {
      return var1 == null ? null : this.lll11l1llI11llllI1I1II.get(var1);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private II1IIlI11I1IlIllIIIIII111lll1I(
      Map<String, byte[]> var1, String var2, String var3, String var4, II1IIlI11I1IlIllIIIIII111lll1I.II1Il11l111II11IIl var5
   ) {
      this.lll11l1llI11llllI1I1II = var1;
      this.IIllI1lllI1IlII11l111l = var2;
      this.l1II111l111l11llIlll = var3;
      this.I1I111llI11lIIl11Il1l = var4;
      this.lI1IIIl1II1111l11lll111IIl1III = var5;
   }

   private static String llllII1lIII1I1ll1lIIIl(String var0) {
      int var1 = Math.max(var0.lastIndexOf(47), var0.lastIndexOf(92));
      return var1 < 0 ? var0 : var0.substring(var1 + 1);
   }

   public String lIll1llIl11() {
      if (__avt == 23070) {
         return this.IIllI1lllI1IlII11l111l;
      } else {
         throw new IllegalStateException();
      }
   }

   public static II1IIlI11I1IlIllIIIIII111lll1I II1Il11l111II11IIl(InputStream var0) throws IOException {
      LinkedHashMap var1 = new LinkedHashMap();

      ZipEntry var3;
      try (ZipInputStream var2 = new ZipInputStream(var0)) {
         while ((var3 = var2.getNextEntry()) != null) {
            if (!var3.isDirectory()) {
               var1.put(var3.getName(), l1I1IlllIlI(var2));
            }
         }
      }

      String var14 = null;
      String var15 = null;
      String var4 = null;
      String var5 = null;
      String var6 = null;

      for (Entry var8 : var1.entrySet()) {
         String var9 = (String)var8.getKey();
         String var10 = var9.toLowerCase(Locale.ROOT);
         if (var10.endsWith(".obj")) {
            var14 = var9;
         } else if (var10.endsWith(".mtl")) {
            var6 = var9;
         } else if (var10.endsWith(".json")) {
            String var11 = l11II1IIl1IIlIll1IIl((byte[])var8.getValue());
            if (var11.contains("minecraft:geometry")) {
               var15 = var9;
            } else if (var11.contains("\"Techne\"")) {
               var4 = var9;
            } else if (var11.contains("\"animations\"")) {
               var5 = var9;
            }
         }
      }

      String var16 = var14 != null ? var14 : (var15 != null ? var15 : var4);
      II1IIlI11I1IlIllIIIIII111lll1I.II1Il11l111II11IIl var17 = var14 != null
         ? II1IIlI11I1IlIllIIIIII111lll1I.II1Il11l111II11IIl.IlIIlI1l1IlII1lI1l
         : (
            var15 != null
               ? II1IIlI11I1IlIllIIIIII111lll1I.II1Il11l111II11IIl.IIII1Il1lIllIII11
               : (
                  var4 != null
                     ? II1IIlI11I1IlIllIIIIII111lll1I.II1Il11l111II11IIl.II11IlllI1111Ill11II
                     : II1IIlI11I1IlIllIIIIII111lll1I.II1Il11l111II11IIl.l1lI1l1IIIIlI11lllllll11I1l
               )
         );
      return new II1IIlI11I1IlIllIIIIII111lll1I(Collections.unmodifiableMap(var1), var16, var5, var6, var17);
   }

   public enum II1Il11l111II11IIl {
      IlIIlI1l1IlII1lI1l,
      IIII1Il1lIllIII11,
      II11IlllI1111Ill11II,
      l1lI1l1IIIIlI11lllllll11I1l;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
