package org.zenith;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.lang.ProcessBuilder.Redirect;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicReference;
import net.minecraft.client.MinecraftClient;

public final class ll1II11l1lI1llI {
   private static final ll1II11l1lI1llI IIlIIll11lIl = new ll1II11l1lI1llI();
   private static final boolean ll1IIIl1111lll = System.getProperty("os.name", "").toLowerCase(Locale.ROOT).contains("win");
   private final ExecutorService ll1l1l1IlII11l1Ill = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "zenith-media-helper");
      var1.setDaemon(true);
      return var1;
   });
   private Process process;
   private BufferedWriter IllIl11l1IlIlIlIIIlIl1;
   private long l1Il1IIl11ll1l1lI1I1I1I;
   private volatile boolean lI1IIIIl1IllllII1;
   private volatile int I11llllll1Il;
   private volatile long llIIl11IIlIlIIl11lIIl1l11I1;
   private volatile boolean Ill11I1l111ll111ll;
   private volatile boolean Illl111lI1l1111lIIl1;
   private final AtomicReference<String> Il1IIlIllII11I1l111IIl1 = new AtomicReference<>();
   private static final int __avt = __aetherealVaultGate();

   private void II1Il11l111II11IIl(Process var1) {
      String var3;
      try (BufferedReader var2 = new BufferedReader(new InputStreamReader(var1.getInputStream(), StandardCharsets.UTF_8))) {
         while ((var3 = var2.readLine()) != null) {
            String var4 = var3.trim();
            if (var4.startsWith("peak ")) {
               Il1ll1Il1I1IlII1.l1Il1lIl1Il1IlI1l1IIIIl1l1().ItemFilter(lIl1IIlI1I1l1111I11(var4.substring(5)));
            } else if (var4.startsWith("time ")) {
               String[] var5 = var4.split(" ");
               if (var5.length >= 5) {
                  double var6 = lIl1IIlI1I1l1111I11(var5[1]);
                  double var8 = lIl1IIlI1I1l1111I11(var5[2]);
                  long var10 = l1lI1l1(var5[3]);
                  boolean var12 = var5[4].trim().equals("4");
                  MinecraftClient.getInstance().execute(() -> ll1I1I1Il1l111l1I11Ill11I11l1.I1II1III1lII11lII().II1Il11l111II11IIl(var6, var8, var10, var12));
               }
            } else if (var4.startsWith("vol ")) {
               float var16 = lIl1IIlI1I1l1111I11(var4.substring(4));
               MinecraftClient.getInstance().execute(() -> Il1ll1Il1I1IlII1.l1Il1lIl1Il1IlI1l1IIIIl1l1().l11IllI1I11(var16));
            } else if (var4.startsWith("state ")) {
               String[] var17 = var4.split(" ");
               if (var17.length >= 3) {
                  this.lI1IIIIl1IllllII1 = var17[1].equalsIgnoreCase("true");
                  this.I11llllll1Il = (int)lIl1IIlI1I1l1111I11(var17[2]);
                  if (var17.length >= 5) {
                     this.Ill11I1l111ll111ll = var17[3].equalsIgnoreCase("true");
                     this.Illl111lI1l1111lIIl1 = var17[4].equalsIgnoreCase("true");
                  }

                  this.llIIl11IIlIlIIl11lIIl1l11I1 = System.currentTimeMillis();
               }
            }
         }
      } catch (Throwable var15) {
      }
   }

   public void RotationManager(String var1) {
      this.IlI11I1111I("repeat|" + clean(var1));
   }

   public int RotationManager(long var1) {
      return 0;
   }

   public void lllllIIII1l1111IllI(String var1) {
      this.IlI11I1111I("time|" + clean(var1));
   }

   public boolean l1II1ll1II1() {
      return this.lI1IIIIl1IllllII1;
   }

   public void llI1I11I1I1l11Il1I111I1lllIII1(String var1) {
      this.IlI11I1111I("state|" + clean(var1));
   }

   private static long l1lI1l1(String var0) {
      try {
         return Long.parseLong(var0.trim());
      } catch (NumberFormatException var2) {
         return 0L;
      }
   }

   public static ll1II11l1lI1llI IlIIIII1lI1ll() {
      if (__avt == 23070) {
         return IIlIIll11lIl;
      } else {
         throw new IllegalStateException();
      }
   }

   private void IlI11I1111I(String var1) {
      if (ll1IIIl1111lll) {
         this.ll1l1l1IlII11l1Ill.execute(() -> this.write(var1));
      }
   }

   public void I1ll1lllIII11l1(String var1) {
      this.IlI11I1111I("shuffle|" + clean(var1));
   }

   public long IIIII1lIIII11llI() {
      return this.llIIl11IIlIlIIl11lIIl1l11I1;
   }

   private boolean IlI1I11Ill1lI1Il11IllII1ll() {
      if (this.process != null && this.process.isAlive()) {
         return true;
      }

      if (System.currentTimeMillis() - this.l1Il1IIl11ll1l1lI1I1I1I < 30000L) {
         return false;
      }

      try {
         Path var1 = II1Il11l111II11IIl.lIIl11l111lIIl1ll.toPath().resolve("media");
         Files.createDirectories(var1);
         Path var2 = var1.resolve("helper.ps1");

         try (InputStream var3 = ll1II11l1lI1llI.class.getResourceAsStream("/assets/zenith/media/helper.ps1")) {
            if (var3 == null) {
               this.l1Il1IIl11ll1l1lI1I1I1I = System.currentTimeMillis();
               return false;
            }

            Files.copy(var3, var2, StandardCopyOption.REPLACE_EXISTING);
         }

         ProcessBuilder var9 = new ProcessBuilder(
            "powershell.exe", "-NoLogo", "-NoProfile", "-NonInteractive", "-ExecutionPolicy", "Bypass", "-WindowStyle", "Hidden", "-File", var2.toString()
         );
         var9.redirectErrorStream(false);
         var9.redirectError(Redirect.DISCARD);
         this.process = var9.start();
         this.IllIl11l1IlIlIlIIIlIl1 = new BufferedWriter(new OutputStreamWriter(this.process.getOutputStream(), StandardCharsets.UTF_8));
         Process var4 = this.process;
         Thread var5 = new Thread(() -> this.II1Il11l111II11IIl(var4), "zenith-media-reader");
         var5.setDaemon(true);
         var5.start();
         return true;
      } catch (Throwable var8) {
         this.l1Il1IIl11ll1l1lI1I1I1I = System.currentTimeMillis();
         this.process = null;
         return false;
      }
   }

   public boolean Ill1I1IIl1l1lIIIlll11I1I1lll1() {
      return this.Illl111lI1l1111lIIl1;
   }

   public boolean I1llI111I1IlIIlIlIII1lI1() {
      return this.Ill11I1l111ll111ll;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void I1lll11l(String var1) {
      this.IlI11I1111I("meter|" + clean(var1));
   }

   public void II1Il11l111II11IIl(String var1, double var2) {
      this.IlI11I1111I("seek|" + clean(var1) + "|" + String.format(Locale.ROOT, "%.3f", var2));
   }

   private ll1II11l1lI1llI() {
   }

   public void II1Il11l111II11IIl(String var1, float var2) {
      String var3 = "vol|" + clean(var1) + "|" + String.format(Locale.ROOT, "%.3f", var2);
      if (this.Il1IIlIllII11I1l111IIl1.getAndSet(var3) == null && ll1IIIl1111lll) {
         this.ll1l1l1IlII11l1Ill.execute(() -> {
            String var1x = this.Il1IIlIllII11I1l111IIl1.getAndSet(null);
            if (var1x != null) {
               this.write(var1x);
            }
         });
      }
   }

   public boolean llIlI1I1Il1I() {
      if (__avt == 23070) {
         return ll1IIIl1111lll;
      } else {
         throw new IllegalStateException();
      }
   }

   public void lIllIIIll11llIlll1ll1l(String var1) {
      this.IlI11I1111I("getvol|" + clean(var1));
   }

   public void II1Il11l111II11IIl(String var1, float var2, int var3) {
      this.IlI11I1111I("fade|" + clean(var1) + "|" + String.format(Locale.ROOT, "%.3f", var2) + "|" + var3);
   }

   public void stop() {
      if (this.process != null) {
         this.process.destroy();
         this.process = null;
      }
   }

   private static float lIl1IIlI1I1l1111I11(String var0) {
      try {
         return Float.parseFloat(var0.trim().replace(',', '.'));
      } catch (NumberFormatException var2) {
         return -1.0F;
      }
   }

   private static String clean(String var0) {
      return var0 == null ? "" : var0.replace('|', ' ').replace('\n', ' ');
   }

   public int lIlIlIlI111IlII1lI1I11() {
      return this.I11llllll1Il;
   }

   private void write(String var1) {
      try {
         if (!this.IlI1I11Ill1lI1Il11IllII1ll()) {
            return;
         }

         this.IllIl11l1IlIlIlIIIlIl1.write(var1);
         this.IllIl11l1IlIlIlIIIlIl1.write(10);
         this.IllIl11l1IlIlIlIIIlIl1.flush();
      } catch (Throwable var3) {
         this.stop();
      }
   }
}
