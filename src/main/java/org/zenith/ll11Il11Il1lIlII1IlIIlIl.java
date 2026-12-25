package org.zenith;

import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;

public final class ll11Il11Il1lIlII1IlIIlIl {
   public static final boolean llI1l1l111I = true;
   private static final File l1I11I1I1 = new File(II1Il11l111II11IIl.lIIl11l111lIIl1ll, "autocraft.log");
   private static final File IlII1II1lll1IIIIllI1 = new File(II1Il11l111II11IIl.lIIl11l111lIIl1ll, "autocraft.old.log");
   private static final long IlIl11Illl1III = 33554432L;
   private static final DateTimeFormatter l1IIIlI1Il1ll1lIl = DateTimeFormatter.ofPattern("HH:mm:ss.SSS");
   private static final Object IIllIlII1llI1ll1l111lllII1l = new Object();
   private static final ConcurrentLinkedQueue<Object> llI1l1l1II1lIl = new ConcurrentLinkedQueue<>();
   private static final Map<String, String> II111IllI11II1lll11II111 = new ConcurrentHashMap<>();
   private static volatile boolean lIllIlIIlIlIl1I;
   private static volatile int IIl1111llIIIl1lII1lIlI;
   private static boolean I1lII1ll1l11ll;
   private static final int __avt = __aetherealVaultGate();

   private static void II1ll11lIl1l1I1ll1lllI1l() {
      if (!lIllIlIIlIlIl1I) {
         synchronized (ll11Il11Il1lIlII1IlIIlIl.class) {
            if (!lIllIlIIlIlIl1I) {
               lIllIlIIlIlIl1I = true;
               ScheduledExecutorService var1 = Executors.newSingleThreadScheduledExecutor(var0 -> {
                  Thread var1x = new Thread(var0, "Zenith-AutoCraftLog");
                  var1x.setDaemon(true);
                  var1x.setPriority(1);
                  return var1x;
               });
               var1.scheduleWithFixedDelay(ll11Il11Il1lIlII1IlIIlIl::flush, 0L, 300L, TimeUnit.MILLISECONDS);
            }
         }
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static String KeyEvent(ItemStack var0) {
      if (var0 != null && !var0.isEmpty()) {
         StringBuilder var1 = new StringBuilder().append(Registries.ITEM.getId(var0.getItem())).append(" x").append(var0.getCount());
         String var2 = var0.getName().getString();
         if (!var2.equals(var0.getItem().getName().getString())) {
            var1.append(" '").append(var2).append('\'');
         }

         return var1.toString();
      } else {
         return "-";
      }
   }

   public static void ConfigManager(String var0, String var1) {
      String var2 = var1 == null ? "null" : var1;
      if (!Objects.equals(II111IllI11II1lll11II111.put(var0, var2), var2)) {
         log(var0 + ": " + var2);
      }
   }

   private ll11Il11Il1lIlII1IlIIlIl() {
   }

   public static void IllI1l1l1(String var0, Throwable var1) {
      StringWriter var2 = new StringWriter();
      var1.printStackTrace(new PrintWriter(var2));
      log("ОШИБКА в " + var0 + ": " + var2);
   }

   public static void tick() {
      if (__avt == 23070) {
         IIl1111llIIIl1lII1lIlI++;
      } else {
         throw new IllegalStateException();
      }
   }

   private static void flush() {
      if (!llI1l1l1II1lIl.isEmpty()) {
         ArrayList var0 = new ArrayList();

         Object var1;
         while ((var1 = llI1l1l1II1lIl.poll()) != null) {
            if (var1 == IIllIlII1llI1ll1l111lllII1l) {
               ConfigManager(var0);
               var0.clear();
               I111lllIII();
            } else {
               var0.add((String)var1);
            }
         }

         ConfigManager(var0);
      }
   }

   public static void l1IIlllI1II11l(String var0) {
      if (__avt == 23070) {
         II111IllI11II1lll11II111.clear();
         IIl1111llIIIl1lII1lIlI = 0;
         llI1l1l1II1lIl.add(IIllIlII1llI1ll1l111lllII1l);
         log("===== " + var0 + " =====");
      } else {
         throw new IllegalStateException();
      }
   }

   public static void log(String var0) {
      llI1l1l1II1lIl.add(LocalTime.now().format(l1IIIlI1Il1ll1lIl) + " t=" + IIl1111llIIIl1lII1lIlI + " [" + Thread.currentThread().getName() + "] " + var0);
      II1ll11lIl1l1I1ll1lllI1l();
   }

   private static void I111lllIII() {
      I1lII1ll1l11ll = false;

      try {
         Path var0 = l1I11I1I1.toPath();
         if (Files.exists(var0)) {
            Files.move(var0, IlII1II1lll1IIIIllI1.toPath(), StandardCopyOption.REPLACE_EXISTING);
         }
      } catch (Throwable var1) {
      }
   }

   public static String trim(String var0) {
      if (var0 == null) {
         return "null";
      }

      String var1 = var0.trim().replace('\n', ' ');
      return var1.length() > 200 ? var1.substring(0, 200) + "..." : var1;
   }

   private static void ConfigManager(List<String> var0) {
      if (!var0.isEmpty() && !I1lII1ll1l11ll) {
         try {
            Path var1 = l1I11I1I1.toPath();
            Files.createDirectories(var1.getParent());
            if (Files.exists(var1) && Files.size(var1) > 33554432L) {
               I1lII1ll1l11ll = true;
               var0 = List.of("----- журнал больше 32 МБ, дальше не пишу до следующего включения -----");
            }

            Files.write(var1, var0, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
         } catch (Throwable var2) {
         }
      }
   }
}
