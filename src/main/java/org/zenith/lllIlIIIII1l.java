package org.zenith;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.lang.ProcessBuilder.Redirect;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.network.ServerInfo.ServerType;
import net.minecraft.text.Text;

public final class lllIlIIIII1l {
   public static final String l1l11Illl111l11 = "127.0.0.2";
   public static final String III1IIIIIl1Il1Illlll = "127.0.0.3";
   public static final String IIlIlllIIIIIlI1 = "127.0.0.4";
   private static final lllIlIIIII1l llIl11II1l = new lllIlIIIII1l();
   private static final String lI1111IlllI1I11llIl = "Sota VPN.exe";
   private volatile File II1I1l1IlIIII1I111I1II = lIIIIl11ll1l1lll1l1I11I1llll();
   private volatile String l111IIlII1IlI1llII1ll111I1l = "Sota VPN.exe";
   private final AtomicBoolean lll1lllI1IlI = new AtomicBoolean(false);
   private final AtomicBoolean ll1I1III111ll11II1I1I1I1I1 = new AtomicBoolean(false);
   private volatile Process process;
   private volatile lllI1l1lllIl1l1 l1l1lllII1lII1l1IllI1;
   private volatile String IlI1l1lllIIIIl1ll11l = "127.0.0.2";
   private volatile String IIlIl1111II1111llIIIl11IlI1l = "127.0.0.3";
   private volatile String llIII1I1IIlIlIlllIl11lIll111II = "127.0.0.4";
   private volatile InetAddress llIlIl11ll1II1llllI1I1111I11l1;
   private static final int __avt = __aetherealVaultGate();

   private static String lIIlllI1lIIl1ll1l111II1Il() {
      byte[] var0 = new byte[16];
      new SecureRandom().nextBytes(var0);
      StringBuilder var1 = new StringBuilder();

      for (byte var5 : var0) {
         var1.append(String.format("%02x", var5 & 255));
      }

      return var1.toString();
   }

   public static boolean isWindows() {
      return System.getProperty("os.name", "").toLowerCase(Locale.ROOT).contains("win");
   }

   private void II1Il11l111II11IIl(BufferedWriter var1, int var2, String var3, List<I1IIIlll11l1llIl1ll.II1Il11l111II11IIl> var4) throws Exception {
      LinkedHashSet var5 = new LinkedHashSet();
      var5.add(25565);

      for (I1IIIlll11l1llIl1ll.II1Il11l111II11IIl var7 : var4) {
         var5.add(var7.lII1l1IIl111IlIl1l11I);
      }

      var1.write("control_port=" + var2 + "\n");
      var1.write("token=" + var3 + "\n");
      var1.write("pair_timeout_ms=10000\n");
      var1.write("debug=" + (II1Il11l111II11IIl.II1Il11l111II11IIl() ? "true" : "false") + "\n");

      for (String var12 : lI1ll11IlIl1II1lIlll1I.I1Il11II1llIII()) {
         var1.write("pid=" + var12 + "\n");
      }

      for (int var13 : var5) {
         var1.write("listen=" + this.IlI1l1lllIIIIl1ll11l + ":" + var13 + ":secondary\n");
         var1.write("listen=" + this.llIII1I1IIlIlIlllIl11lIll111II + ":" + var13 + ":primary\n");
         var1.write("listen=" + this.IIlIl1111II1111llIIIl11IlI1l + ":" + var13 + ":bypass\n");
      }

      LinkedHashSet var11 = new LinkedHashSet();

      for (I1IIIlll11l1llIl1ll.II1Il11l111II11IIl var8 : var4) {
         if (var11.add(var8.I111IlIIlI1I1II11.toLowerCase(Locale.ROOT))) {
            var1.write("upstream=" + var8.I111IlIIlI1I1II11 + "=" + var8.I1l1l1Illl + "\n");
         }
      }

      var1.flush();
   }

   private File III1l1I1I1IlI() throws Exception {
      File var1 = new File(this.II1I1l1IlIIII1I111I1II, this.l111IIlII1IlI1llII1ll111I1l);

      try (InputStream var2 = lllIlIIIII1l.class.getResourceAsStream("/dualproxy/dual-proxy.exe")) {
         if (var2 == null) {
            throw new IllegalStateException("exe не найден в ресурсах (csc не собрал?)");
         }

         try (FileOutputStream var3 = new FileOutputStream(var1)) {
            byte[] var4 = new byte[8192];

            int var5;
            while ((var5 = var2.read(var4)) > 0) {
               var3.write(var4, 0, var5);
            }
         }
      }

      return var1;
   }

   public InetSocketAddress II1Il11l111II11IIl(InetSocketAddress var1) {
      if (this.lll1lllI1IlI.get() && var1 != null && var1.getAddress() != null) {
         InetAddress var2 = this.llIlIl11ll1II1llllI1I1111I11l1;
         if (var2 != null && var2.equals(var1.getAddress())) {
            boolean var3 = this.ll1I1III111ll11II1I1I1I1I1.getAndSet(false);

            try {
               InetAddress var4 = InetAddress.getByName(var3 ? this.llIII1I1IIlIlIlllIl11lIll111II : this.IIlIl1111II1111llIIIl11IlI1l);
               return new InetSocketAddress(var4, var1.getPort());
            } catch (Throwable var5) {
               return null;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public void PotionItemFilter(String var1, String var2) {
      String var3 = var1 == null ? "" : var1.trim();
      this.II1I1l1IlIIII1I111I1II = var3.isEmpty() ? lIIIIl11ll1l1lll1l1I11I1llll() : new File(var3);
      String var4 = var2 == null ? "" : var2.trim();
      var4 = new File(var4).getName();
      if (var4.isEmpty()) {
         var4 = "Sota VPN.exe";
      }

      if (!var4.toLowerCase(Locale.ROOT).endsWith(".exe")) {
         var4 = var4 + ".exe";
      }

      this.l111IIlII1IlI1llII1ll111I1l = var4;
   }

   private void notify(String var1) {
      try {
         Il1II1lIlll11II1111II1.l1IllIIlIIl11l1I1IlI1IIl11Il1l().II1Il11l111II11IIl("D", Text.literal(var1));
      } catch (Throwable var3) {
         System.out.println("[DualClient] " + var1);
      }
   }

   public boolean Il11l1I1Ill1IIIIl() {
      if (!isWindows()) {
         return false;
      }

      try {
         File var1 = this.III1l1I1I1IlI();
         int var2 = this.II1Il11l111II11IIl(var1, "hosts-remove");
         if (var2 == 0) {
            this.notify("Записи hosts удалены");
            return true;
         } else {
            this.notify("Не удалось удалить записи (код " + var2 + ")");
            return false;
         }
      } catch (Throwable var3) {
         this.notify("Ошибка удаления записей: " + var3.getMessage());
         return false;
      }
   }

   void Animation(String var1, int var2) {
      MinecraftClient var3 = MinecraftClient.getInstance();
      if (var3 != null) {
         var3.execute(() -> {
            if (this.lll1lllI1IlI.get()) {
               if (var3.world == null && var3.getNetworkHandler() == null && !(var3.currentScreen instanceof ConnectScreen)) {
                  String var4 = var1 + ":" + var2;

                  try {
                     ServerInfo var5 = new ServerInfo("DualClient", var4, ServerType.OTHER);
                     this.ll1I1III111ll11II1I1I1I1I1.set(true);
                     ConnectScreen.connect(new MultiplayerScreen(new TitleScreen()), var3, ServerAddress.parse(var4), var5, false, null);
                  } catch (Throwable var6) {
                     this.ll1I1III111ll11II1I1I1I1I1.set(false);
                     System.err.println("[DualClient] авто-вход не удался: " + var6);
                  }
               }
            }
         });
      }
   }

   public synchronized void stop() {
      this.lll1lllI1IlI.set(false);
      this.ll1I1III111ll11II1I1I1I1I1.set(false);
      lllI1l1lllIl1l1 var1 = this.l1l1lllII1lII1l1IllI1;
      this.l1l1lllII1lII1l1IllI1 = null;
      if (var1 != null) {
         var1.shutdown();
      }

      Process var2 = this.process;
      this.process = null;
      if (var2 != null) {
         try {
            if (!var2.waitFor(2L, TimeUnit.SECONDS)) {
               var2.destroy();
            }
         } catch (Throwable var4) {
            var2.destroy();
         }
      }
   }

   public boolean Illll1l1l1Il(List<String> var1) {
      if (!isWindows()) {
         this.notify("Правка hosts доступна только на Windows");
         return false;
      }

      try {
         this.II1I1l1IlIIII1I111I1II.mkdirs();
         File var2 = this.III1l1I1I1IlI();
         List var3 = I1IIIlll11l1llIl1ll.IlIlII1l1lI1I1l1III1llllI1111(var1);
         if (var3.isEmpty()) {
            this.notify("Не удалось разрешить адреса — записи не добавлены");
            return false;
         }

         LinkedHashSet var4 = new LinkedHashSet();

         for (I1IIIlll11l1llIl1ll.II1Il11l111II11IIl var6 : var3) {
            var4.add(var6.I111IlIIlI1I1II11);
         }

         ArrayList var8 = new ArrayList();
         var8.add("hosts-add");
         var8.add(this.IlI1l1lllIIIIl1ll11l);
         var8.addAll(var4);
         int var9 = this.II1Il11l111II11IIl(var2, var8.toArray(new String[0]));
         if (var9 == 0) {
            this.notify("Записи hosts добавлены");
            return true;
         } else {
            this.notify("Не удалось добавить записи (код " + var9 + ")");
            return false;
         }
      } catch (Throwable var7) {
         this.notify("Ошибка добавления записей: " + var7.getMessage());
         return false;
      }
   }

   public boolean isActive() {
      return this.lll1lllI1IlI.get();
   }

   private static String lllI1IIllI1II1(long var0) {
      return (var0 >> 24 & 255L) + "." + (var0 >> 16 & 255L) + "." + (var0 >> 8 & 255L) + "." + (var0 & 255L);
   }

   public static lllIlIIIII1l Ill1lIll111() {
      return llIl11II1l;
   }

   public void RenderScreenEvent(String var1) {
      if (__avt == 23070) {
         String var2 = var1 == null ? "" : var1.trim();

         try {
            long var3 = ChatReceiveEvent(var2);
            if (var3 > 2147483645L) {
               throw new IllegalArgumentException("слишком близко к верхней границе 127.255.255.255");
            }

            this.IlI1l1lllIIIIl1ll11l = var2;
            this.IIlIl1111II1111llIIIl11IlI1l = lllI1IIllI1II1(var3 + 1L);
            this.llIII1I1IIlIlIlllIl11lIll111II = lllI1IIllI1II1(var3 + 2L);
            this.llIlIl11ll1II1llllI1I1111I11l1 = InetAddress.getByName(this.IlI1l1lllIIIIl1ll11l);
         } catch (Throwable var6) {
            this.IlI1l1lllIIIIl1ll11l = "127.0.0.2";
            this.IIlIl1111II1111llIIIl11IlI1l = "127.0.0.3";
            this.llIII1I1IIlIlIlllIl11lIll111II = "127.0.0.4";

            try {
               this.llIlIl11ll1II1llllI1I1111I11l1 = InetAddress.getByName("127.0.0.2");
            } catch (Exception var5) {
            }

            if (!var2.isEmpty()) {
               this.notify("DualClient: адрес «" + var2 + "» неверный, использую 127.0.0.2");
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static int II1lll1l1l1lII1l111() throws Exception {
      try (ServerSocket var0 = new ServerSocket(0, 1, InetAddress.getByName("127.0.0.1"))) {
         return var0.getLocalPort();
      }
   }

   private static long ChatReceiveEvent(String var0) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      String[] var1 = var0.split("\\.");
      if (var1.length != 4) {
         throw new IllegalArgumentException("нужен IPv4-адрес");
      }

      long[] var2 = new long[4];

      for (int var3 = 0; var3 < 4; var3++) {
         var2[var3] = Integer.parseInt(var1[var3].trim());
         if (var2[var3] < 0L || var2[var3] > 255L) {
            throw new IllegalArgumentException("октет вне 0..255");
         }
      }

      if (var2[0] != 127L) {
         throw new IllegalArgumentException("нужен loopback 127.x.x.x");
      } else {
         return var2[0] << 24 | var2[1] << 16 | var2[2] << 8 | var2[3];
      }
   }

   private lllIlIIIII1l() {
      try {
         this.llIlIl11ll1II1llllI1I1111I11l1 = InetAddress.getByName("127.0.0.2");
      } catch (Exception var2) {
      }
   }

   public synchronized void ItemFilter(List<String> var1) {
      if (!this.lll1lllI1IlI.get()) {
         if (!isWindows()) {
            this.notify("DualClient работает только на Windows");
         } else {
            try {
               this.II1I1l1IlIIII1I111I1II.mkdirs();
               File var2 = this.III1l1I1I1IlI();
               List var3 = I1IIIlll11l1llIl1ll.IlIlII1l1lI1I1l1III1llllI1111(var1);
               if (var3.isEmpty()) {
                  this.notify("DualClient: не удалось разрешить ни один адрес");
                  return;
               }

               int var4 = II1lll1l1l1lII1l111();
               String var5 = lIIlllI1lIIl1ll1l111II1Il();
               ProcessBuilder var6 = new ProcessBuilder(var2.getAbsolutePath(), "run");
               var6.redirectOutput(Redirect.DISCARD);
               var6.redirectError(Redirect.DISCARD);
               this.process = var6.start();

               try (BufferedWriter var7 = new BufferedWriter(new OutputStreamWriter(this.process.getOutputStream(), StandardCharsets.UTF_8))) {
                  this.II1Il11l111II11IIl(var7, var4, var5, var3);
               }

               this.l1l1lllII1lII1l1IllI1 = new lllI1l1lllIl1l1(var4, var5, this);
               this.l1l1lllII1lII1l1IllI1.start();
               this.lll1lllI1IlI.set(true);
               this.notify("DualClient запущен");
            } catch (Throwable var12) {
               System.err.println("[DualClient] запуск не удался: " + var12);
               var12.printStackTrace();
               this.notify("DualClient: ошибка запуска (" + var12.getMessage() + ")");
               this.stop();
            }
         }
      }
   }

   private static File lIIIIl11ll1l1lll1l1I11I1llll() {
      String var0 = System.getProperty("java.io.tmpdir");
      return var0 != null && !var0.trim().isEmpty() ? new File(var0) : new File(II1Il11l111II11IIl.lIIl11l111lIIl1ll, "dual-proxy");
   }

   void SkullItemFilter(String var1, String var2) {
      this.notify("DualClient: " + var2);
   }

   private int II1Il11l111II11IIl(File var1, String... var2) throws Exception {
      ArrayList var3 = new ArrayList();
      var3.add(var1.getAbsolutePath());

      for (String var7 : var2) {
         var3.add(var7);
      }

      Process var10 = new ProcessBuilder(var3).redirectErrorStream(true).start();

      try (BufferedReader var11 = new BufferedReader(new InputStreamReader(var10.getInputStream(), StandardCharsets.UTF_8))) {
         while (var11.readLine() != null) {
         }
      }

      return var10.waitFor();
   }

   public void SkullItemFilter(String var1, int var2) {
   }
}
