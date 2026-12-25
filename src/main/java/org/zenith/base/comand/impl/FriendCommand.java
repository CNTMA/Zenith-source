package org.zenith.base.comand.impl;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.command.CommandSource;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.base.comand.api.CommandAbstract;
import org.zenith.base.comand.impl.args.FriendArgumentType;
import org.zenith.base.comand.impl.args.PlayerArgumentType;

public class FriendCommand extends CommandAbstract {
   private static final int __avt = 23070;

   @Override
   public void execute(LiteralArgumentBuilder<CommandSource> var1) {
      if (__avt == 23070) {
         var1.then(literal("add").then(arg("player", PlayerArgumentType.create()).executes(var0 -> {
            String var1x = (String)var0.getArgument("player", String.class);
            if (II1Il11l111II11IIl.l1I1IlllIlI().l1IIIIl1lII1IlIIIll1().getItems().contains(var1x)) {
               I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vT, "Уже добавлен " + var1x);
               return 1;
            } else {
               II1Il11l111II11IIl.l1I1IlllIlI().l1IIIIl1lII1IlIIIll1().add(var1x);
               I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV, "Добавили " + var1x);
               return 1;
            }
         })));
         var1.then(literal("remove").then(arg("player", FriendArgumentType.create()).executes(var0 -> {
            String var1x = (String)var0.getArgument("player", String.class);
            II1Il11l111II11IIl.l1I1IlllIlI().l1IIIIl1lII1IlIIIll1().llI11Il1II1ll1I1IIIII11(var1x);
            I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV, var1x + " удален из друзей");
            return 1;
         })));
         var1.then(
            literal("list")
               .executes(
                  var0 -> {
                     if (__avt == 23070) {
                        I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(
                           I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV, II1Il11l111II11IIl.l1I1IlllIlI().l1IIIIl1lII1IlIIIll1().getItems().toString()
                        );
                        return 1;
                     } else {
                        throw new IllegalStateException();
                     }
                  }
               )
         );
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public FriendCommand() {
      super("friend");
   }
}
