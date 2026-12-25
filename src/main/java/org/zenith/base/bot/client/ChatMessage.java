package org.zenith.base.bot.client;

import java.lang.runtime.ObjectMethods;
import net.minecraft.text.Text;

public final class ChatMessage {
   private final String time;
   private final Text text;
   private static final int __avt = 23070;

   @Override
   public final int hashCode() {
      return java.util.Objects.hash(this.time, this.text);
   }

   @Override
   public final String toString() {
      return "ChatMessage[" + "time=" + this.time + ", " + "text=" + this.text + "]";
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public ChatMessage(String var1, Text var2) {
      this.time = var1;
      this.text = var2;
   }
}
