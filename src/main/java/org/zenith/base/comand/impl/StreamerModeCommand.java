package org.zenith.base.comand.impl;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.command.CommandSource;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.base.comand.api.CommandAbstract;
import org.zenith.client.modules.impl.misc.StreamerMode;

public class StreamerModeCommand extends CommandAbstract {
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public StreamerModeCommand() {
      super("streamermode");
   }

   @Override
   public void execute(LiteralArgumentBuilder<CommandSource> var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      for (String var5 : new String[]{"parseAnarchy", "parseanarchy"}) {
         var1.then(literal(var5).then(arg("anarchy", IntegerArgumentType.integer(1, 999)).executes(var0 -> {
            StreamerMode.IlIII1IIlIlll.l1lI1l1111II111I11l(IntegerArgumentType.getInteger(var0, "anarchy"));
            return 1;
         })));
      }

      var1.then(literal("clear").executes(var0 -> {
         StreamerMode.IlIII1IIlIlll.ll1lIlllII1l1lI1();
         return 1;
      }));
      var1.executes(var0 -> {
         if (__avt == 23070) {
            I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Использование: .streamermode parseAnarchy <номер анки> и .streamermode clear");
            return 1;
         } else {
            throw new IllegalStateException();
         }
      });
   }
}
