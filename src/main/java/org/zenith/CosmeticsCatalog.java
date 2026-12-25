package org.zenith;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Stream;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@Allow2Generation(level = GenerationLevel.FAST)
public final class CosmeticsCatalog {
   private static final String lI11lIIl1l111II1I1llI1llI = "avatar.json";
   private static final String lI1II1IlI1lI1llllllIll1l1 = "cosmetics";
   private static final int lI1ll11lll1I1Il1 = 8;
   private static final long l1l1lII1Il1ll = 1000L;
   private static volatile List<CosmeticsCatalog.II1Il11l111II11IIl> l1l1I1lII1II = List.of();
   private static volatile long cachedAt;
   private static final Map<String, CosmeticsCatalog.l1I1IlllIlI> lIll1llIlIll11 = new ConcurrentHashMap<>();
   private static final String l111IlIIlll1IlIIIIIII1lllI1 = "head-";
   private static final String I1II1lI11l1111IIl = "weapon-";
   private static final String[] llII1II1lllIIlII1llll = new String[]{
      "weapon",
      "sword",
      "greatsword",
      "blade",
      "scythe",
      "hammer",
      "halberd",
      "axe",
      "spear",
      "dagger",
      "katana",
      "trident",
      "staff",
      "bow",
      "оружие",
      "меч",
      "коса",
      "молот",
      "топор",
      "клинок",
      "копье",
      "кинжал",
      "катана",
      "посох"
   };
   private static final int __avt = __aetherealVaultGate();

   private static String l1IIIIl1lII1IlIIIll1(Path var0) {
      try {
         String var1 = Files.readString(var0.resolve("avatar.json"), StandardCharsets.UTF_8);
         JsonElement var2 = JsonParser.parseString(var1);
         if (!var2.isJsonObject()) {
            return null;
         }

         JsonElement var3 = var2.getAsJsonObject().get("category");
         return var3 != null && !var3.isJsonNull() ? var3.getAsString() : null;
      } catch (Exception var4) {
         return null;
      }
   }

   public static List<CosmeticsCatalog.II1Il11l111II11IIl> II1Il11l111II11IIl(CosmeticsCatalog.l1I1IlllIlI var0) {
      ArrayList var1 = new ArrayList();

      for (CosmeticsCatalog.II1Il11l111II11IIl var3 : llll111llll()) {
         if (var3.I1I1llI11llI11I1lI() == var0) {
            var1.add(var3);
         }
      }

      return var1;
   }

   public static void invalidate() {
      cachedAt = 0L;
      lIll1llIlIll11.clear();
   }

   private CosmeticsCatalog() {
   }

   private static llIll1lIlIIlIlII I1ll1lllI11l1l1I1l1() {
      org.zenith.II1Il11l111II11IIl var0 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI();
      return var0 == null ? null : var0.Ill111IlI11l();
   }

   private static boolean II1Il11l111II11IIl(Path var0, Path var1) {
      return var0 != null && var1 != null ? var0.toAbsolutePath().normalize().equals(var1.toAbsolutePath().normalize()) : var0 == var1;
   }

   private static List<CosmeticsCatalog.II1Il11l111II11IIl> IllI1I11I1l() {
      ArrayList var0 = new ArrayList();
      HashSet var1 = new HashSet();
      II1Il11l111II11IIl(lIIlIlll1IlIl1(), var0, var1);
      II1Il11l111II11IIl(lIll1l111l1l11II11I1II11II1.lIl1lllI1l1I1IllI1(), var0, var1);
      var0.sort(Comparator.comparing(var0x -> var0x.II11l11ll111II1Il11II1IlIII1l().toLowerCase(Locale.ROOT)));
      return List.copyOf(var0);
   }

   public static boolean II1Il11l111II11IIl(CosmeticsCatalog.II1Il11l111II11IIl var0) {
      llIll1lIlIIlIlII var1 = I1ll1lllI11l1l1I1l1();
      if (var1 == null) {
         return false;
      }

      Path var2 = var0.I1I1llI11llI11I1lI() == CosmeticsCatalog.l1I1IlllIlI.I1llllIlIlllI1I111
         ? var1.I111llIIlIllI11I1IlI1111IIl()
         : var1.l11IllIlI1II1lllI11l11();
      return II1Il11l111II11IIl(var2, var0.IllIIlIlllIIIIl1lIIl());
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static void II1Il11l111II11IIl(Path var0, List<CosmeticsCatalog.II1Il11l111II11IIl> var1, Set<String> var2) {
      if (var0 != null) {
         Path var3 = var0.toAbsolutePath().normalize();
         ArrayList var4 = new ArrayList();
         II1Il11l111II11IIl(var3, var4, 0);

         for (Path var6 : var4) {
            String var7 = var3.relativize(var6).toString().replace('\\', '/');
            if (var2.add(var7.toLowerCase(Locale.ROOT))) {
               Path var8 = var6.getFileName();
               String var9 = var8 == null ? var7 : var8.toString();
               var1.add(new CosmeticsCatalog.II1Il11l111II11IIl(var9, var7, var6, II1Il11l111II11IIl(var6, var7, var9)));
            }
         }
      }
   }

   public List l11IllI1I11() {
      return null;
   }

   private static boolean isHidden(Path var0) {
      Path var1 = var0.getFileName();
      return var1 != null && var1.toString().startsWith(".");
   }

   public static Path lIIlIlll1IlIl1() {
      if (__avt == 23070) {
         try {
            Path var0 = org.zenith.II1Il11l111II11IIl.lIIl11l111lIIl1ll.toPath().resolve("cosmetics");
            Files.createDirectories(var0);
            return var0;
         } catch (Exception var1) {
            return null;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public static String llIllIlIIIlIl1I1l1l() {
      List var0 = llll111llll();
      StringBuilder var1 = new StringBuilder(var0.size() * 16);

      for (CosmeticsCatalog.II1Il11l111II11IIl var3 : var0) {
         var1.append(var3.II11l11ll111II1Il11II1IlIII1l()).append('|');
      }

      return var1.toString();
   }

   private static void II1Il11l111II11IIl(Path var0, List<Path> var1, int var2) {
      if (var2 <= 8 && Files.isDirectory(var0) && !isHidden(var0)) {
         if (Files.isRegularFile(var0.resolve("avatar.json"))) {
            var1.add(var0.toAbsolutePath().normalize());
         } else {
            try (Stream var3 = Files.list(var0)) {
               var3.filter(var0x -> Files.isDirectory(var0x)).forEach(var2x -> II1Il11l111II11IIl(var2x, var1, var2 + 1));
            } catch (Exception var8) {
            }
         }
      }
   }

   public static List<CosmeticsCatalog.II1Il11l111II11IIl> llll111llll() {
      if (__avt == 23070) {
         long var0 = System.currentTimeMillis();
         List var2 = l1l1I1lII1II;
         if (var0 - cachedAt < 1000L) {
            return var2;
         }

         cachedAt = var0;
         l1l1I1lII1II = IllI1I11I1l();
         return l1l1I1lII1II;
      } else {
         throw new IllegalStateException();
      }
   }

   public static void l1I1IlllIlI(CosmeticsCatalog.II1Il11l111II11IIl var0) {
      llIll1lIlIIlIlII var1 = I1ll1lllI11l1l1I1l1();
      if (var1 != null) {
         Path var2 = II1Il11l111II11IIl(var0) ? null : var0.IllIIlIlllIIIIl1lIIl();
         if (var0.I1I1llI11llI11I1lI() == CosmeticsCatalog.l1I1IlllIlI.I1llllIlIlllI1I111) {
            var1.IIIlll111l111(var2);
         } else {
            var1.l1I1IIl111Il1l1l(var2);
         }
      }
   }

   private static CosmeticsCatalog.l1I1IlllIlI II1Il11l111II11IIl(Path var0, String var1, String var2) {
      String var3 = var0.toString();
      CosmeticsCatalog.l1I1IlllIlI var4 = lIll1llIlIll11.get(var3);
      if (var4 != null) {
         return var4;
      }

      CosmeticsCatalog.l1I1IlllIlI var5 = CosmeticsCatalog.l1I1IlllIlI.l1lll11l1l(var1, var2, l1IIIIl1lII1IlIIIll1(var0));
      lIll1llIlIll11.put(var3, var5);
      return var5;
   }

   public static final class II1Il11l111II11IIl {
      private final String IlIIl1IIl1IlI1IIl1Il1;
      private final String l1I1l1lIIlI1I1lIl11lI1I;
      private final Path III11ll1llIlIlI1lllIIl111I1;
      private final CosmeticsCatalog.l1I1IlllIlI I1IlIIl1lI1Il1ll11lI1II1l1lI1I;
      private static final int __avt = 23070;

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "name=" + this.IlIIl1IIl1IlI1IIl1Il1 + ", " + "relativePath=" + this.l1I1l1lIIlI1I1lIl11lI1I + ", " + "path=" + this.III11ll1llIlIlI1lllIIl111I1 + ", " + "kind=" + this.I1IlIIl1lI1Il1ll11lI1II1l1lI1I + "]";
      }

      public CosmeticsCatalog.l1I1IlllIlI I1I1llI11llI11I1lI() {
         return this.I1IlIIl1lI1Il1ll11lI1II1l1lI1I;
      }

      public II1Il11l111II11IIl(String var1, String var2, Path var3, CosmeticsCatalog.l1I1IlllIlI var4) {
         this.IlIIl1IIl1IlI1IIl1Il1 = var1;
         this.l1I1l1lIIlI1I1lIl11lI1I = var2;
         this.III11ll1llIlIlI1lllIIl111I1 = var3;
         this.I1IlIIl1lI1Il1ll11lI1II1l1lI1I = var4;
      }

      public String name() {
         return this.IlIIl1IIl1IlI1IIl1Il1;
      }

      public Path IllIIlIlllIIIIl1lIIl() {
         return this.III11ll1llIlIlI1lllIIl111I1;
      }

      public String I1dinm() {
         return null;
      }

      public String II11l11ll111II1Il11II1IlIII1l() {
         return this.l1I1l1lIIlI1I1lIl11lI1I;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.IlIIl1IIl1IlI1IIl1Il1, this.l1I1l1lIIlI1I1lIl11lI1I, this.III11ll1llIlIlI1lllIIl111I1, this.I1IlIIl1lI1Il1ll11lI1II1l1lI1I);
      }
   }

   public enum l1I1IlllIlI {
      l11llI1II1Il1l1III1,
      lIIlIlIl11III1I,
      I1llllIlIlllI1I111;

      private static final int __avt = __aetherealVaultGate();

      private static boolean HookManager(String var0) {
         String var1 = var0.toLowerCase(Locale.ROOT);

         for (String var5 : CosmeticsCatalog.llII1II1lllIIlII1llll) {
            if (var1.contains(var5)) {
               return true;
            }
         }

         return false;
      }

      private static CosmeticsCatalog.l1I1IlllIlI l1lll11l1l(String var0, String var1, String var2) {
         if (lIIl11l111lIIl1ll(var0, var1, "weapon-")) {
            return I1llllIlIlllI1I111;
         } else if (lIIl11l111lIIl1ll(var0, var1, "head-")) {
            return lIIlIlIl11III1I;
         } else if (l11I11IIlIlI(var2)) {
            return I1llllIlIlllI1I111;
         } else {
            return HookManager(var0 + " " + var1) ? I1llllIlIlllI1I111 : l11llI1II1Il1l1III1;
         }
      }

      private static boolean lIIl11l111lIIl1ll(String var0, String var1, String var2) {
         return var0.toLowerCase(Locale.ROOT).startsWith(var2) || var1.toLowerCase(Locale.ROOT).startsWith(var2);
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private static boolean l11I11IIlIlI(String var0) {
         if (var0 == null) {
            return false;
         }

         String var1 = var0.strip().toLowerCase(Locale.ROOT);
         return var1.equals("weapon") || var1.equals("weapons") || var1.equals("оружие");
      }
   }
}
