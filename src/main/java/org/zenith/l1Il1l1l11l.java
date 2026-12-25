package org.zenith;

import com.google.gson.JsonObject;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.nio.file.DirectoryStream;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import net.minecraft.client.MinecraftClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class l1Il1l1l11l {
   public static final File I111lIl1lIIl1lI11I11ll = new File(org.zenith.II1Il11l111II11IIl.lIIl11l111lIIl1ll, "combat-logs");
   private static final Logger IlIl1II1l1Il = LoggerFactory.getLogger("Zenith/CombatLog");
   private static final long IIllll11lIII1l1IIl = 10000L;
   private static final DateTimeFormatter l1IlII11lI1IlllIIl1l = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");
   private static final DateTimeFormatter l1l1lI1IIlI11II1I1 = DateTimeFormatter.ofPattern("HH:mm:ss.SSS");
   private static final String l11ll111111l11 = ".log";
   private static final String IIlIl1l1II11111l1l1Ill1IlllI = ".jsonl";
   private static final int llII1III1l = 30;
   private static final long IIllIlIll1lI1IlI1 = 209715200L;
   private static final int ll1111l1Il1l11Il1 = 1000;
   private static final Object I11IlIllI1 = new Object();
   private final Queue<Object> IIlll1IIl1lII = new ConcurrentLinkedQueue<>();
   private final ScheduledExecutorService I111lIll1Il1lI1Il1 = Executors.newSingleThreadScheduledExecutor(var0 -> {
      Thread var1 = new Thread(var0, "Zenith-CombatLog");
      var1.setDaemon(true);
      var1.setPriority(1);
      return var1;
   });
   private BufferedWriter lIl11lI11l;
   private BufferedWriter llII1lI1I1IIl;
   private boolean IIII1I11IIIIl;
   private boolean III1lllll11IIllII;
   private final List<String> lI1ll111llIIllIllll111l = new ArrayList<>();
   private final Object lll1Il111I = new Object();
   private volatile boolean active;
   private volatile int IIl1111llIIIl1lII1lIlI;
   private long IllI1II1Illll1lII1;
   private long IIIIllI1IIll111lIll;
   private String ll1III1lIl1IlI1llI11I1;
   public volatile int llll1lI1lII1IlI1;
   public volatile int I1I11I1Il1IlllIII1l;
   public volatile int ll111I1IllIl1;
   public volatile int lIlI11l1I1l1lIlII1l1I;
   public volatile int I11lIl11I1lllI1I1III1lI1;
   public volatile int IIlIIIlllI11II1lI1IlIII11;
   public volatile int lll1IlIIllI1l1ll1llll;
   public volatile int ll11lIl1llI1I1l;
   public volatile float lII11lII1I11III;
   public volatile float lll1ll1ll1lI11Il;
   private static final int __avt = __aetherealVaultGate();

   public boolean active() {
      if (__avt == 23070) {
         return this.active;
      } else {
         throw new IllegalStateException();
      }
   }

   public void I1Il11lI11lIIll1l(float var1) {
      synchronized (this.lll1Il111I) {
         this.lII11lII1I11III += var1;
      }
   }

   public void IIllll1I1I(String var1) {
      synchronized (this.lll1Il111I) {
         if (this.active) {
            long var3 = (System.currentTimeMillis() - this.IllI1II1Illll1lII1) / 1000L;
            this.II1Il11l111II11IIl("END", "%s, бой %range с", var1, var3);
            this.II1Il11l111II11IIl(
               "TOTAL",
               "кристаллов поставлено %range, сломано %range; блоков защиты %range; выкопано %range; ударов мечом %range",
               this.llll1lI1lII1IlI1,
               this.I1I11I1Il1IlllIII1l,
               this.ll111I1IllIl1,
               this.lIlI11l1I1l1lIlII1l1I,
               this.I11lIl11I1lllI1I1III1lI1
            );
            this.II1Il11l111II11IIl(
               "TOTAL",
               "урон по нам %.1f, по целям (по hp) %.1f; попы: наши %range, их %range; вражеских кристаллов рядом %range",
               this.lII11lII1I11III,
               this.lll1ll1ll1lI11Il,
               this.IIlIIIlllI11II1lI1IlIII11,
               this.lll1IlIIllI1l1ll1llll,
               this.ll11lIl1llI1I1l
            );
            this.IIlll1IIl1lII.add(I11IlIllI1);
            this.active = false;
         }
      }
   }

   public void FriendPreferences(int var1) {
      if (__avt == 23070) {
         this.IIl1111llIIIl1lII1lIlI = var1;
      } else {
         throw new IllegalStateException();
      }
   }

   private void l1I1IlllIlI(Exception var1) {
      if (!this.III1lllll11IIllII) {
         this.III1lllll11IIllII = true;
         IlIl1II1l1Il.warn("Не удалось удалить старые журналы боя в {} (дальше молчим)", I111lIl1lIIl1lI11I11ll, var1);
      }
   }

   public List<String> llI1lIII1lIIIl1() {
      ArrayList var1 = new ArrayList<>(this.lI1ll111llIIllIllll111l);
      this.lI1ll111llIIllIllll111l.clear();
      return var1;
   }

   private void l1IIlllI1II11l(String var1) {
      this.llll1lI1lII1IlI1 = this.I1I11I1Il1IlllIII1l = this.ll111I1IllIl1 = this.lIlI11l1I1l1lIlII1l1I = this.I11lIl11I1lllI1I1III1lI1 = this.IIlIIIlllI11II1lI1IlIII11 = this.lll1IlIIllI1l1ll1llll = this.ll11lIl1llI1I1l = 0;
      this.lII11lII1I11III = this.lll1ll1ll1lI11Il = 0.0F;
      this.ll1III1lIl1IlI1llI11I1 = null;
      this.IllI1II1Illll1lII1 = System.currentTimeMillis();
      this.IIlll1IIl1lII.add(new l1Il1l1l11l.l1I1IlllIlI(LocalDateTime.now().format(l1IlII11lI1IlllIIl1l)));
      this.active = true;
      this.II1Il11l111II11IIl("BEGIN", "%s", var1);
   }

   public void l1lll11l1l(boolean var1, String var2) {
      synchronized (this.lll1Il111I) {
         long var4 = System.currentTimeMillis();
         if (var1) {
            this.IIIIllI1IIll111lIll = var4;
            if (!this.active) {
               this.l1IIlllI1II11l(var2);
            }
         } else if (this.active && var4 - this.IIIIllI1IIll111lIll > 10000L) {
            this.IIllll1I1I("целей нет 10 с");
         }
      }
   }

   private void II1Il11l111II11IIl(String var1, Exception var2) {
      if (!this.IIII1I11IIIIl) {
         this.IIII1I11IIIIl = true;
         IlIl1II1l1Il.warn("{} (дальше молчим)", var1, var2);
      }
   }

   public void II1Il11l111II11IIl(String var1, String var2, Object... var3) {
      if (this.active) {
         String var4 = var3.length == 0 ? var2 : String.format(Locale.ROOT, var2, var3);
         this.IIlll1IIl1lII.add(LocalDateTime.now().format(l1l1lI1IIlI11II1I1) + " t" + this.IIl1111llIIIl1lII1lIlI + " " + var1 + " " + var4);
         if (MinecraftClient.getInstance().isOnThread()) {
            this.lI1ll111llIIllIllll111l.add(var1 + " " + var4);
         }
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private String ll1lIl1II1IIl1l(String var1) throws IOException {
      Path var2 = I111lIl1lIIl1lI11I11ll.toPath();
      Files.createDirectories(var2);
      int var3 = 1;

      String var4;
      BufferedWriter var7;
      while (true) {
         if (var3 > 1000) {
            this.II1Il11l111II11IIl("нет свободного имени для журнала боя " + var1, null);
            return null;
         }

         var4 = var3 == 1 ? var1 : var1 + "-" + var3;
         Path var5 = var2.resolve(var4 + ".log");
         Path var6 = var2.resolve(var4 + ".jsonl");
         label40:
         if (!Files.exists(var5) && !Files.exists(var6)) {
            try {
               var7 = Files.newBufferedWriter(var5, StandardCharsets.UTF_8, StandardOpenOption.CREATE_NEW, StandardOpenOption.WRITE);
            } catch (FileAlreadyExistsException var10) {
               break label40;
            }

            try {
               this.llII1lI1I1IIl = Files.newBufferedWriter(var6, StandardCharsets.UTF_8, StandardOpenOption.CREATE_NEW, StandardOpenOption.WRITE);
               break;
            } catch (IOException var9) {
               var7.close();
               if (!(var9 instanceof FileAlreadyExistsException)) {
                  throw var9;
               }
            }

            Files.deleteIfExists(var5);
         }

         var3++;
      }

      this.lIl11lI11l = var7;
      return var4;
   }

   public void I1I1lI1Illl1I1Il(JsonObject var1) {
      if (this.active) {
         this.IIlll1IIl1lII.add(new l1Il1l1l11l.IllI1l1l1(var1));
      }
   }

   public void I1111lIlll1lI11IIl(String var1) {
      if (this.active) {
         this.IIlll1IIl1lII.add(new l1Il1l1l11l.IllI1l1l1(var1));
      }
   }

   private void llIlI11I1I1lIl1IlIII1lII() {
      try {
         if (this.lIl11lI11l != null) {
            this.lIl11lI11l.close();
         }
      } catch (IOException var3) {
      }

      try {
         if (this.llII1lI1I1IIl != null) {
            this.llII1lI1I1IIl.close();
         }
      } catch (IOException var2) {
      }

      this.lIl11lI11l = null;
      this.llII1lI1I1IIl = null;
   }

   private void I111I11Illl1lllI11I1I11lI11111(String var1) {
      try {
         HashMap var2 = new HashMap();

         try (DirectoryStream var3 = Files.newDirectoryStream(I111lIl1lIIl1lI11I11ll.toPath(), "*.{log,jsonl}")) {
            for (Path var5 : var3) {
               String var6 = var5.getFileName().toString();
               String var7 = var6.endsWith(".jsonl")
                  ? var6.substring(0, var6.length() - ".jsonl".length())
                  : var6.substring(0, var6.length() - ".log".length());
               if (!var7.equals(var1)) {
                  BasicFileAttributes var8 = Files.readAttributes(var5, BasicFileAttributes.class);
                  if (var8.isRegularFile()) {
                     var2.computeIfAbsent(var7, l1Il1l1l11l.II1Il11l111II11IIl::new).II1Il11l111II11IIl(var5, var8);
                  }
               }
            }
         }

         ArrayList var16 = new ArrayList(var2.values());
         var16.sort(Comparator.comparingLong(l1Il1l1l11l.II1Il11l111II11IIl::modified).thenComparing(l1Il1l1l11l.II1Il11l111II11IIl::name));
         int var17 = var16.size() + 1;
         long var18 = 0L;

         for (l1Il1l1l11l.II1Il11l111II11IIl var21 : var16) {
            var18 += var21.bytes;
         }

         for (l1Il1l1l11l.II1Il11l111II11IIl var22 : var16) {
            if (var17 <= 30 && var18 <= 209715200L) {
               break;
            }

            boolean var9 = true;

            for (int var10 = 0; var10 < var22.llI1111lIll.size(); var10++) {
               try {
                  Files.deleteIfExists(var22.llI1111lIll.get(var10));
                  var18 -= var22.l11l1lIIll1l1llIlll1IIl.get(var10);
               } catch (IOException | RuntimeException var13) {
                  var9 = false;
                  this.l1I1IlllIlI(var13);
               }
            }

            if (var9) {
               var17--;
            }
         }
      } catch (IOException | RuntimeException var15) {
         this.l1I1IlllIlI(var15);
      }
   }

   private void I1Il11lI11lIIll1l(Exception var1) {
   }

   private void IIllIl1Il11Il11lIII1IlllI() {
      try {
         while (true) {
            Object var1;
            if ((var1 = this.IIlll1IIl1lII.poll()) != null) {
               if (var1 instanceof l1Il1l1l11l.l1I1IlllIlI var2) {
                  this.llIlI11I1I1lIl1IlIII1lII();
                  String var8 = this.ll1lIl1II1IIl1l(var2.lI11Il1lI1l());
                  if (var8 != null) {
                     this.I111I11Illl1lllI11I1I11lI11111(var8);
                  }
               } else if (var1 == I11IlIllI1) {
                  this.llIlI11I1I1lIl1IlIII1lII();
               } else if (var1 instanceof l1Il1l1l11l.IllI1l1l1 var3) {
                  if (this.llII1lI1I1IIl != null) {
                     String var4;
                     try {
                        var4 = var3.lllI11IllIlI1I111lIlI1Ill().toString();
                     } catch (RuntimeException var6) {
                        this.II1Il11l111II11IIl("трейс тика не сериализовался", var6);
                        continue;
                     }

                     this.llII1lI1I1IIl.write(var4);
                     this.llII1lI1I1IIl.write(10);
                  }
               } else if (this.lIl11lI11l != null) {
                  this.lIl11lI11l.write((String)var1);
                  this.lIl11lI11l.newLine();
               }
            } else {
               if (this.lIl11lI11l != null) {
                  this.lIl11lI11l.flush();
               }

               if (this.llII1lI1I1IIl != null) {
                  this.llII1lI1I1IIl.flush();
               }
               break;
            }
         }
      } catch (IOException | RuntimeException var7) {
         this.II1Il11l111II11IIl("запись журнала боя прервана", var7);
         this.llIlI11I1I1lIl1IlIII1lII();
      }
   }

   public l1Il1l1l11l() {
      this.I111lIll1Il1lI1Il1.scheduleWithFixedDelay(this::IIllIl1Il11Il11lIII1IlllI, 500L, 500L, TimeUnit.MILLISECONDS);
   }

   public void lI1Il1I111IIIlllIIlII(String var1) {
      if (this.active && !var1.equals(this.ll1III1lIl1IlI1llI11I1)) {
         this.ll1III1lIl1IlI1llI11I1 = var1;
         this.II1Il11l111II11IIl("STATE", "%s", var1);
      }
   }

   public void shutdown() {
      this.IIllll1I1I("аура выключена");
      this.I111lIll1Il1lI1Il1.execute(this::IIllIl1Il11Il11lIII1IlllI);
   }

   public static final class II1Il11l111II11IIl {
      private final String ll1llllI1I1IlI1IIII111;
      private final List<Path> llI1111lIll = new ArrayList<>(2);
      private final List<Long> l11l1lIIll1l1llIlll1IIl = new ArrayList<>(2);
      private long bytes;
      private long l1I11lIl1llI1llIIlI = Long.MIN_VALUE;
      private static final int __avt = 23070;

      private void II1Il11l111II11IIl(Path var1, BasicFileAttributes var2) {
         if (__avt == 23070) {
            this.llI1111lIll.add(var1);
            this.l11l1lIIll1l1llIlll1IIl.add(var2.size());
            this.bytes = this.bytes + var2.size();
            this.l1I11lIl1llI1llIIlI = Math.max(this.l1I11lIl1llI1llIIlI, var2.lastModifiedTime().toMillis());
         } else {
            throw new IllegalStateException();
         }
      }

      private II1Il11l111II11IIl(String var1) {
         this.ll1llllI1I1IlI1IIII111 = var1;
      }

      private String name() {
         if (__avt == 23070) {
            return this.ll1llllI1I1IlI1IIII111;
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private long modified() {
         return this.l1I11lIl1llI1llIIlI;
      }
   }

   public static final class IllI1l1l1 {
      private final Object lIll1llI11Il11lIII;
      private static final int __avt = 23070;

      public Object lllI11IllIlI1I111lIlI1Ill() {
         return this.lIll1llI11Il11lIII;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.lIll1llI11Il11lIII);
      }

      @Override
      public final String toString() {
         return "IllI1l1l1[" + "payload=" + this.lIll1llI11Il11lIII + "]";
      }

      private IllI1l1l1(Object var1) {
         this.lIll1llI11Il11lIII = var1;
      }
   }

   public static final class l1I1IlllIlI {
      private final String IlllI1l1IlI;
      private static final int __avt = 23070;

      public String lI11Il1lI1l() {
         return this.IlllI1l1IlI;
      }

      private l1I1IlllIlI(String var1) {
         this.IlllI1l1IlI = var1;
      }

      @Override
      public final String toString() {
         return "l1I1IlllIlI[" + "stamp=" + this.IlllI1l1IlI + "]";
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.IlllI1l1IlI);
      }
   }
}
