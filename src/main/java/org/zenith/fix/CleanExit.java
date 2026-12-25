package org.zenith.fix;

import java.util.concurrent.atomic.AtomicBoolean;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStopping;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.utility.discord.DiscordManager;

public final class CleanExit implements ClientModInitializer {
   private static final AtomicBoolean stopped = new AtomicBoolean();
   private static volatile boolean closing;

   public void onInitializeClient() {
      Thread var1 = Thread.currentThread();
      ClientLifecycleEvents.CLIENT_STOPPING.register((ClientStopping)var0 -> {
         closing = true;
         stopPresence();
      });
      Runtime.getRuntime().addShutdownHook(new Thread(CleanExit::stopPresence, "Zenith-RPC-shutdown"));
      Thread var2 = new Thread(() -> {
         try {
            var1.join();
         } catch (InterruptedException var2x) {
            Thread.currentThread().interrupt();
            return;
         }

         if (closing) {
            stopPresence();
            System.out.println("[Zenith] Game thread finished; closing background services.");
            System.exit(0);
         }
      }, "Zenith-exit-monitor");
      var2.setDaemon(true);
      var2.start();
   }

   private static void stopPresence() {
      if (stopped.compareAndSet(false, true)) {
         try {
            II1Il11l111II11IIl var0 = II1Il11l111II11IIl.l1I1IlllIlI();
            if (var0 != null) {
               DiscordManager var1 = var0.lIIIlI1III1();
               if (var1 != null) {
                  var1.stopRPC();
               }
            }

            System.out.println("[Zenith] Discord presence stopped.");
         } catch (Throwable var2) {
            System.err.println("[Zenith] RPC cleanup: " + var2);
         }
      }
   }
}
