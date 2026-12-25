package org.zenith.base.comand.impl;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.command.CommandSource;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.base.comand.api.CommandAbstract;

public class GpsCommand extends CommandAbstract {
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public GpsCommand() {
      super("gps");
   }

   @Override
   public void execute(LiteralArgumentBuilder<CommandSource> var1) {
      if (__avt == 23070) {
         var1.executes(var0 -> {
            I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Используй .way");
            return 1;
         });
         var1.then(literal("help").executes(var0 -> {
            if (__avt == 23070) {
               I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Используй .way");
               return 1;
            } else {
               throw new IllegalStateException();
            }
         }));
      } else {
         throw new IllegalStateException();
      }
   }
}
