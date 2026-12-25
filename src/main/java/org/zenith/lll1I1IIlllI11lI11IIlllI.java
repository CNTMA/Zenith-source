package org.zenith;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.mojang.logging.LogUtils;
import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import org.slf4j.Logger;

public final class lll1I1IIlllI11lI11IIlllI {
   private static final Logger IIlIII1l11lI = LogUtils.getLogger();
   private static final Gson IIl1l1I1IIlllI1l1ll1111I11lI = new GsonBuilder().setPrettyPrinting().create();
   private static final Type IIIlI1llll1l1II1l1lI1l = (new TypeToken<List<lll1I1IIlllI11lI11IIlllI.l1I1IlllIlI>>() {
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }).getType();
   private final Path lII1Il1111 = org.zenith.II1Il11l111II11IIl.lIIl11l111lIIl1ll.toPath().resolve("sort-layouts.json");
   private final List<lll1I1IIlllI11lI11IIlllI.l1I1IlllIlI> lll1II1lIIl1I1l1I11lIIl1IIII1 = new ArrayList<>();
   private static final int __avt = __aetherealVaultGate();

   public boolean II1Il11l111II11IIl(String var1, Collection<lll1I1IIlllI11lI11IIlllI.II1Il11l111II11IIl> var2) {
      ArrayList var3 = new ArrayList<>(this.lll1II1lIIl1I1l1I11lIIl1IIII1);
      this.lll1II1lIIl1I1l1I11lIIl1IIII1.removeIf(var1x -> var1x.getName().equalsIgnoreCase(var1));
      this.lll1II1lIIl1I1l1I11lIIl1IIII1.add(new lll1I1IIlllI11lI11IIlllI.l1I1IlllIlI(var1, System.currentTimeMillis(), var2));
      if (this.llIllII1IIll1ll1I1I1lIIIl()) {
         return true;
      }

      this.lll1II1lIIl1I1l1I11lIIl1IIII1.clear();
      this.lll1II1lIIl1I1l1I11lIIl1IIII1.addAll(var3);
      return false;
   }

   private boolean llIllII1IIll1ll1I1I1lIIIl() {
      Path var1 = this.lII1Il1111.resolveSibling(this.lII1Il1111.getFileName() + ".tmp");

      try {
         Files.createDirectories(this.lII1Il1111.getParent());
         Files.writeString(
            var1,
            IIl1l1I1IIlllI1l1ll1111I11lI.toJson(this.lll1II1lIIl1I1l1I11lIIl1IIII1),
            StandardCharsets.UTF_8,
            StandardOpenOption.CREATE,
            StandardOpenOption.TRUNCATE_EXISTING
         );

         try {
            Files.move(var1, this.lII1Il1111, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
         } catch (AtomicMoveNotSupportedException var3) {
            Files.move(var1, this.lII1Il1111, StandardCopyOption.REPLACE_EXISTING);
         }

         return true;
      } catch (IOException var4) {
         IIlIII1l11lI.warn("Не удалось сохранить раскладки сортировки в {}", this.lII1Il1111, var4);
         return false;
      }
   }

   public lll1I1IIlllI11lI11IIlllI.l1I1IlllIlI ll1I1l1IlIl1111l111l1111lIl(String var1) {
      if (__avt == 23070) {
         return var1 == null
            ? null
            : this.lll1II1lIIl1I1l1I11lIIl1IIII1.stream().filter(var1x -> var1x.getName().equalsIgnoreCase(var1)).findFirst().orElse(null);
      } else {
         throw new IllegalStateException();
      }
   }

   private void load() {
      this.lll1II1lIIl1I1l1I11lIIl1IIII1.clear();
      if (Files.isRegularFile(this.lII1Il1111)) {
         try {
            String var1 = Files.readString(this.lII1Il1111, StandardCharsets.UTF_8);
            if (var1.isBlank()) {
               return;
            }

            List var2 = (List)IIl1l1I1IIlllI1l1ll1111I11lI.fromJson(var1, IIIlI1llll1l1II1l1lI1l);
            if (var2 == null) {
               return;
            }

            for (lll1I1IIlllI11lI11IIlllI.l1I1IlllIlI var4 : var2) {
               if (var4 != null && var4.IIlllI1II111l1II11()) {
                  this.lll1II1lIIl1I1l1I11lIIl1IIII1.add(var4);
               }
            }
         } catch (Exception var5) {
            IIlIII1l11lI.warn("Не удалось загрузить раскладки сортировки из {}", this.lII1Il1111, var5);
         }
      }
   }

   public lll1I1IIlllI11lI11IIlllI() {
      this.load();
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public List<lll1I1IIlllI11lI11IIlllI.l1I1IlllIlI> lII1llI1I1I1I11lIlIll() {
      if (__avt == 23070) {
         return List.copyOf(this.lll1II1lIIl1I1l1I11lIIl1IIII1);
      } else {
         throw new IllegalStateException();
      }
   }

   public boolean III11l1l1Il111lII1I1IIl(String var1) {
      ArrayList var2 = new ArrayList<>(this.lll1II1lIIl1I1l1I11lIIl1IIII1);
      if (!this.lll1II1lIIl1I1l1I11lIIl1IIII1.removeIf(var1x -> var1x.getName().equalsIgnoreCase(var1))) {
         return false;
      }

      if (this.llIllII1IIll1ll1I1I1lIIIl()) {
         return true;
      }

      this.lll1II1lIIl1I1l1I11lIIl1IIII1.clear();
      this.lll1II1lIIl1I1l1I11lIIl1IIII1.addAll(var2);
      return false;
   }

   public static final class II1Il11l111II11IIl {
      private int slot;
      private String IIl1lI1I11llI11ll;
      private boolean I1llIlIlIllIllI1l1IlI11llI;
      private Set<String> lIlIl1III1l11111Il111;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public II1Il11l111II11IIl(int var1, String var2, boolean var3, Collection<String> var4) {
         this.slot = var1;
         this.IIl1lI1I11llI11ll = var2;
         this.I1llIlIlIllIllI1l1IlI11llI = var3;
         this.lIlIl1III1l11111Il111 = new LinkedHashSet<>(var4);
      }

      public int lIllll1IIIl1l1lIIll11111111lII() {
         if (__avt == 23070) {
            return this.slot;
         } else {
            throw new IllegalStateException();
         }
      }

      public String llIIIIllIIl11l11I1llll1I11I() {
         if (__avt == 23070) {
            return this.IIl1lI1I11llI11ll;
         } else {
            throw new IllegalStateException();
         }
      }

      public boolean l1lIlllIIl() {
         return this.I1llIlIlIllIllI1l1IlI11llI;
      }

      public Set<String> I1I11IlII111II1ll1lIl11() {
         return Set.copyOf(this.lIlIl1III1l11111Il111);
      }

      private boolean IIlllI1II111l1II11() {
         if (this.IIl1lI1I11llI11ll != null && !this.IIl1lI1I11llI11ll.isBlank()) {
            if (this.lIlIl1III1l11111Il111 == null) {
               this.lIlIl1III1l11111Il111 = new LinkedHashSet<>();
            } else {
               this.lIlIl1III1l11111Il111.removeIf(Objects::isNull);
            }

            return true;
         } else {
            return false;
         }
      }
   }

   public static final class l1I1IlllIlI {
      private String name;
      private long l1II1I111lIlIIl1;
      private List<lll1I1IIlllI11lI11IIlllI.II1Il11l111II11IIl> lIl1lllI1l1I1IllI1;
      private static final int __avt = 23070;

      public String getName() {
         if (__avt == 23070) {
            return this.name;
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public List<lll1I1IIlllI11lI11IIlllI.II1Il11l111II11IIl> IIll11IIl11l11IlllIlIIl1Il1() {
         return List.copyOf(this.lIl1lllI1l1I1IllI1);
      }

      public long I1I1I1lIlIIl11IIIlIIll() {
         if (__avt == 23070) {
            return this.l1II1I111lIlIIl1;
         } else {
            throw new IllegalStateException();
         }
      }

      private boolean IIlllI1II111l1II11() {
         if (this.name != null && !this.name.isBlank()) {
            if (this.lIl1lllI1l1I1IllI1 == null) {
               this.lIl1lllI1l1I1IllI1 = new ArrayList<>();
            } else {
               this.lIl1lllI1l1I1IllI1.removeIf(var0 -> var0 == null || !var0.IIlllI1II111l1II11());
            }

            return true;
         } else {
            return false;
         }
      }

      private l1I1IlllIlI(String var1, long var2, Collection<lll1I1IIlllI11lI11IIlllI.II1Il11l111II11IIl> var4) {
         this.name = var1;
         this.l1II1I111lIlIIl1 = var2;
         this.lIl1lllI1l1I1IllI1 = new ArrayList<>(var4);
      }
   }
}
