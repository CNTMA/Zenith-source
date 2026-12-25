package org.zenith.client.modules.impl.player;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class l1lll11l1l {
   private static final Logger II1l11ll1IIlII1111l1l111l = LoggerFactory.getLogger("Zenith/ChestSets");
   private static final Gson llIll1II1l1I1IlI1II1I = new GsonBuilder().setPrettyPrinting().create();
   private static final Type Il1I1Ill11lll1l111I = (new TypeToken<List<l1lll11l1l.II1Il11l111II11IIl>>() {
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }).getType();
   private static final File IlIlI1I11lll111I11Il = new File(org.zenith.II1Il11l111II11IIl.lIIl11l111lIIl1ll, "chest_sets.json");
   private static List<l1lll11l1l.II1Il11l111II11IIl> lI1lIIII11III;
   private static int version;
   private static final int __avt = __aetherealVaultGate();

   public static l1lll11l1l.II1Il11l111II11IIl IIII1IlIlI1l1l1lIllI1lIlIII(String var0) {
      if (var0 == null) {
         return null;
      }

      String var1 = var0.trim().toLowerCase(Locale.ROOT);

      for (l1lll11l1l.II1Il11l111II11IIl var3 : lII1lIIllI1lll()) {
         if (var3.name().trim().toLowerCase(Locale.ROOT).equals(var1)) {
            return var3;
         }
      }

      return null;
   }

   public static void remove(String var0) {
      l1lll11l1l.II1Il11l111II11IIl var1 = IIII1IlIlI1l1l1lIllI1lIlIII(var0);
      if (var1 != null) {
         lII1lIIllI1lll().remove(var1);
         save();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static void save() {
      version++;

      try {
         File var0 = IlIlI1I11lll111I11Il.getParentFile();
         if (var0 != null) {
            var0.mkdirs();
         }

         Files.writeString(IlIlI1I11lll111I11Il.toPath(), llIll1II1l1I1IlI1II1I.toJson(lI1lIIII11III, Il1I1Ill11lll1l111I), StandardCharsets.UTF_8);
      } catch (IOException var1) {
         II1l11ll1IIlII1111l1l111l.warn("не сохранить {}", IlIlI1I11lll111I11Il, var1);
      }
   }

   public static String l11Il1Il1IIl(String var0, String var1) {
      String var2 = var0;

      for (int var3 = 2; IIII1IlIlI1l1l1lIllI1lIlIII(var2) != null && !var2.equalsIgnoreCase(var1 == null ? "" : var1.trim()); var3++) {
         var2 = var0 + " " + var3;
      }

      return var2;
   }

   public static boolean IlII1lII1lIIIll(String var0, String var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      l1lll11l1l.II1Il11l111II11IIl var2 = IIII1IlIlI1l1l1lIllI1lIlIII(var0);
      if (var2 == null) {
         return false;
      }

      ArrayList var3 = new ArrayList<>(var2.lIll1lllllII1lll1IIllIl1ll11());
      boolean var4 = !var3.remove(var1);
      if (var4) {
         var3.add(var1);
      }

      II1Il11l111II11IIl(var2.name(), var2.II1Il11l111II11IIl(var2.Il11lI1IIII1Il11I1II1l111() || var4, var3));
      return var4;
   }

   private l1lll11l1l() {
   }

   public static int version() {
      return version;
   }

   public static void II1Il11l111II11IIl(String var0, l1lll11l1l.II1Il11l111II11IIl var1) {
      List var2 = lII1lIIllI1lll();
      l1lll11l1l.II1Il11l111II11IIl var3 = IIII1IlIlI1l1l1lIllI1lIlIII(var0);
      int var4 = var3 == null ? -1 : var2.indexOf(var3);
      if (var4 >= 0) {
         var2.set(var4, var1);
      } else {
         var2.add(var1);
      }

      save();
   }

   private static List<l1lll11l1l.II1Il11l111II11IIl> lII1lIIllI1lll() {
      if (lI1lIIII11III != null) {
         return lI1lIIII11III;
      }

      lI1lIIII11III = new ArrayList<>();
      if (IlIlI1I11lll111I11Il.isFile()) {
         try {
            List var0 = (List)llIll1II1l1I1IlI1II1I.fromJson(Files.readString(IlIlI1I11lll111I11Il.toPath(), StandardCharsets.UTF_8), Il1I1Ill11lll1l111I);
            if (var0 != null) {
               for (l1lll11l1l.II1Il11l111II11IIl var2 : var0) {
                  if (var2 != null && var2.name() != null && !var2.name().isBlank()) {
                     lI1lIIII11III.add(
                        new l1lll11l1l.II1Il11l111II11IIl(
                           var2.name().trim(), var2.I11l1II1I1(), var2.Il11lI1IIII1Il11I1II1l111(), var2.lIll1lllllII1lll1IIllIl1ll11()
                        )
                     );
                  }
               }
            }
         } catch (IOException | RuntimeException var3) {
            II1l11ll1IIlII1111l1l111l.warn("не прочитать {}", IlIlI1I11lll111I11Il, var3);
         }
      }

      return lI1lIIII11III;
   }

   public static List<l1lll11l1l.II1Il11l111II11IIl> all() {
      if (__avt == 23070) {
         return Collections.unmodifiableList(lII1lIIllI1lll());
      } else {
         throw new IllegalStateException();
      }
   }

   public static final class II1Il11l111II11IIl {
      private final String lI1llIlIlI1I1lllIll111l;
      private final List<String> lll1lII1I11IlIIII;
      private final boolean IlI1llII1ll1lI;
      private final List<String> IIII1I11lI;
      private static final int __avt = 23070;

      public l1lll11l1l.II1Il11l111II11IIl II1Il11l111II11IIl(boolean var1, List<String> var2) {
         if (__avt == 23070) {
            return new l1lll11l1l.II1Il11l111II11IIl(this.lI1llIlIlI1I1lllIll111l, this.lll1lII1I11IlIIII, var1, var2);
         } else {
            throw new IllegalStateException();
         }
      }

      public boolean Il11lI1IIII1Il11I1II1l111() {
         return this.IlI1llII1ll1lI;
      }

      public II1Il11l111II11IIl(String var1, List<String> var2, boolean var3, List<String> var4) {
         var2 = var2 == null ? List.of() : List.copyOf(var2);
         var4 = var4 == null ? List.of() : List.copyOf(var4);
         this.lI1llIlIlI1I1lllIll111l = var1;
         this.lll1lII1I11IlIIII = var2;
         this.IlI1llII1ll1lI = var3;
         this.IIII1I11lI = var4;
      }

      public List<String> I11l1II1I1() {
         return this.lll1lII1I11IlIIII;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public List<String> lIll1lllllII1lll1IIllIl1ll11() {
         return this.IIII1I11lI;
      }

      public II1Il11l111II11IIl(String var1, List<String> var2) {
         this(var1, var2, false, List.of());
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "name=" + this.lI1llIlIlI1I1lllIll111l + ", " + "keys=" + this.lll1lII1I11IlIIII + ", " + "pickedSources=" + this.IlI1llII1ll1lI + ", " + "sources=" + this.IIII1I11lI + "]";
      }

      public String name() {
         return this.lI1llIlIlI1I1lllIll111l;
      }

      public void toString(String var1, List var2) {
      }
   }
}
