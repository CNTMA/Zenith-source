package org.zenith.base.comand.impl;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.command.CommandSource;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.base.comand.api.CommandAbstract;
import org.zenith.base.comand.impl.args.PlayerArgumentType;
import org.zenith.base.comand.impl.args.StaffArgumentType;

public class StaffCommand extends CommandAbstract {
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public StaffCommand() {
      super("staff");
   }

   @Override
   public void execute(LiteralArgumentBuilder<CommandSource> var1) {
      if (__avt == 23070) {
         var1.then(literal("add").then(arg("player", PlayerArgumentType.create()).executes(var0 -> {
            String var1x = (String)var0.getArgument("player", String.class);
            if (II1Il11l111II11IIl.l1I1IlllIlI().l11IllI1I11().getItems().contains(var1x)) {
               I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vT, "Уже добавлен " + var1x);
               return 1;
            } else {
               II1Il11l111II11IIl.l1I1IlllIlI().l11IllI1I11().add(var1x);
               I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV, "Добавили " + var1x);
               return 1;
            }
         })));
         var1.then(literal("remove").then(arg("player", StaffArgumentType.create()).executes(var0 -> {
            String var1x = (String)var0.getArgument("player", String.class);
            II1Il11l111II11IIl.l1I1IlllIlI().l11IllI1I11().remove(var1x);
            I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV, var1x + " удален из стаффа");
            return 1;
         })));
         var1.then(
            literal("list")
               .executes(
                  var0 -> {
                     if (__avt == 23070) {
                        I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(
                           I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV, II1Il11l111II11IIl.l1I1IlllIlI().l11IllI1I11().getItems().toString()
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
}
