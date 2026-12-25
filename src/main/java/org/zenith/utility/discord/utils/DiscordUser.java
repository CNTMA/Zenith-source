package org.zenith.utility.discord.utils;

import com.sun.jna.Structure;
import java.util.Arrays;
import java.util.List;

public class DiscordUser extends Structure {
   public String userId;
   public String username;
   @Deprecated
   public String discriminator;
   public String avatar;
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   protected List<String> getFieldOrder() {
      if (__avt == 23070) {
         return Arrays.asList("userId", "username", "discriminator", "avatar");
      } else {
         throw new IllegalStateException();
      }
   }
}
