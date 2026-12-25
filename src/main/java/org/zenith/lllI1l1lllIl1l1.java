package org.zenith;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

final class lllI1l1lllIl1l1 {
   private final int lllIl1l1I;
   private final String IIlIllII11IIlI1I1IIIlII1;
   private final lllIlIIIII1l l11l11II1III1l1IIII1II1I1l1;
   private volatile boolean running = true;
   private volatile Socket I11Ill1lI1lllIllllIll1Il11Il;
   private volatile BufferedWriter lIIII1I1ll11lllII11ll1l11l;
   private Thread thread;
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   void start() {
      if (__avt == 23070) {
         this.thread = new Thread(this::run, "dualclient-control");
         this.thread.setDaemon(true);
         this.thread.start();
      } else {
         throw new IllegalStateException();
      }
   }

   private void run() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      Socket var1 = null;

      for (int var2 = 0; var2 < 30 && this.running; var2++) {
         try {
            var1 = new Socket();
            var1.connect(new InetSocketAddress("127.0.0.1", this.lllIl1l1I), 1000);
            var1.setTcpNoDelay(true);
            break;
         } catch (Exception var13) {
            var1 = null;

            try {
               Thread.sleep(200L);
            } catch (InterruptedException var10) {
               return;
            }
         }
      }

      if (var1 == null) {
         System.err.println("[DualClient] не удалось подключиться к каналу управления");
      } else {
         this.I11Ill1lI1lllIllllIll1Il11Il = var1;

         try {
            BufferedReader var14 = new BufferedReader(new InputStreamReader(var1.getInputStream(), StandardCharsets.UTF_8));
            BufferedWriter var3 = new BufferedWriter(new OutputStreamWriter(var1.getOutputStream(), StandardCharsets.UTF_8));
            this.lIIII1I1ll11lllII11ll1l11l = var3;
            var3.write("HELLO " + this.IIlIllII11IIlI1I1IIIlII1 + "\n");
            var3.flush();

            String var4;
            while (this.running && (var4 = var14.readLine()) != null) {
               this.ll1l1111ll1llII11llI11llIIII1(var4);
            }
         } catch (Exception var11) {
            if (this.running) {
               System.err.println("[DualClient] канал управления закрыт: " + var11.getMessage());
            }
         } finally {
            this.close();
         }
      }
   }

   private void ll1l1111ll1llII11llI11llIIII1(String var1) {
      if (var1.startsWith("PAIR ")) {
         String[] var2 = var1.split(" ");
         if (var2.length >= 3) {
            try {
               this.l11l11II1III1l1IIII1II1I1l1.Animation(var2[1], Integer.parseInt(var2[2]));
            } catch (NumberFormatException var4) {
            }
         }
      } else if (var1.startsWith("LOG ")) {
         String[] var5 = var1.split(" ", 3);
         if (var5.length >= 3) {
            this.l11l11II1III1l1IIII1II1I1l1.SkullItemFilter(var5[1], var5[2]);
         }
      }
   }

   lllI1l1lllIl1l1(int var1, String var2, lllIlIIIII1l var3) {
      this.lllIl1l1I = var1;
      this.IIlIllII11IIlI1I1IIIlII1 = var2;
      this.l11l11II1III1l1IIII1II1I1l1 = var3;
   }

   void shutdown() {
      this.running = false;
      BufferedWriter var1 = this.lIIII1I1ll11lllII11ll1l11l;
      if (var1 != null) {
         try {
            var1.write("SHUTDOWN\n");
            var1.flush();
         } catch (Exception var3) {
         }
      }

      this.close();
   }

   private void close() {
      Socket var1 = this.I11Ill1lI1lllIllllIll1Il11Il;
      this.I11Ill1lI1lllIllllIll1Il11Il = null;
      this.lIIII1I1ll11lllII11ll1l11l = null;
      if (var1 != null) {
         try {
            var1.close();
         } catch (Exception var3) {
         }
      }
   }
}
