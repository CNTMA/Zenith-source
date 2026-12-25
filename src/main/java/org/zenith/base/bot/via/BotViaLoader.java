package org.zenith.base.bot.via;

import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.platform.ViaPlatformLoader;
import com.viaversion.viaversion.api.protocol.version.VersionProvider;

final class BotViaLoader implements ViaPlatformLoader {
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void load() {
      if (__avt == 23070) {
         Via.getManager().getProviders().use(VersionProvider.class, new BotViaVersionProvider(null));
      } else {
         throw new IllegalStateException();
      }
   }

   public void unload() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }
   }
}
