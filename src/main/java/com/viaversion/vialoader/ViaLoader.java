package com.viaversion.vialoader;

import com.viaversion.vialoader.impl.platform.ViaVersionPlatformImpl;
import com.viaversion.vialoader.impl.viaversion.VLCommandHandler;
import com.viaversion.vialoader.impl.viaversion.VLInjector;
import com.viaversion.vialoader.impl.viaversion.VLLoader;
import com.viaversion.vialoader.util.JLoggerToSLF4J;
import com.viaversion.viaversion.ViaManagerImpl;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.platform.ViaInjector;
import com.viaversion.viaversion.api.platform.ViaPlatform;
import com.viaversion.viaversion.api.platform.ViaPlatformLoader;
import com.viaversion.viaversion.commands.ViaCommandHandler;
import com.viaversion.viaversion.protocol.ProtocolManagerImpl;
import java.util.function.Supplier;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.slf4j.LoggerFactory;

public class ViaLoader {
   public static final String VERSION = "4.0.6";
   private static final Logger LOGGER = new JLoggerToSLF4J(LoggerFactory.getLogger("ViaLoader"));

   public static void init(ViaPlatform<?> var0, ViaPlatformLoader var1, ViaInjector var2, ViaCommandHandler var3, Supplier<?>... var4) {
      if (var0 == null) {
         var0 = new ViaVersionPlatformImpl(null);
      }

      if (var1 == null) {
         var1 = new VLLoader();
      }

      if (var2 == null) {
         var2 = new VLInjector();
      }

      if (var3 == null) {
         var3 = new VLCommandHandler();
      }

      Via.init(ViaManagerImpl.builder().platform(var0).loader(var1).injector(var2).commandHandler(var3).build());
      Via.getConfig().reload();
      if (var4 != null) {
         Via.getManager().addEnableListener(() -> {
            for (Supplier var4x : var4) {
               try {
                  var4x.get();
               } catch (Throwable var6) {
                  LOGGER.log(Level.SEVERE, "Platform failed to load", var6);
               }
            }
         });
      }

      ViaManagerImpl var5 = (ViaManagerImpl)Via.getManager();
      var5.init();
      var5.onServerLoaded();
      Via.getManager().getProtocolManager().setMaxProtocolPathSize(Integer.MAX_VALUE);
      Via.getManager().getProtocolManager().setMaxPathDeltaIncrease(-1);
      ((ProtocolManagerImpl)Via.getManager().getProtocolManager()).refreshVersions();
   }
}
