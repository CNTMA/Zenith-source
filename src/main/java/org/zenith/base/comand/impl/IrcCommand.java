package org.zenith.base.comand.impl;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.command.CommandSource;
import org.zenith.base.comand.api.CommandAbstract;

public class IrcCommand extends CommandAbstract {
   private static final int __avt = 23070;

   public IrcCommand() {
      super("irc");
   }

   @Override
   public void execute(LiteralArgumentBuilder<CommandSource> var1) {
      if (__avt == 23070) {
         var1.then(literal("message").then(arg("msg", StringArgumentType.word()).executes(var0 -> {
            if (__avt == 23070) {
               return 1;
            } else {
               throw new IllegalStateException();
            }
         })));
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
