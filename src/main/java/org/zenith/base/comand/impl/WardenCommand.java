package org.zenith.base.comand.impl;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.List;
import net.minecraft.command.CommandSource;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.base.comand.api.CommandAbstract;
import org.zenith.client.modules.impl.player.AutoWarden;

public class WardenCommand extends CommandAbstract {
   private static final int MAX_ANARCHIES = 10;
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Override
   public void execute(LiteralArgumentBuilder<CommandSource> var1) {
      if (__avt == 23070) {
         var1.then(((LiteralArgumentBuilder)literal("add").executes(var0 -> {
            I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV, "Использование: .warden add <анархия>");
            return 1;
         })).then(arg("анархия", IntegerArgumentType.integer(1, 999)).executes(var0 -> {
            int var1x = (Integer)var0.getArgument("анархия", Integer.class);
            List var2 = AutoWarden.l1Il11l1III1I1l11lIl1lI11IIIl.l1IlIII1IlI1I1ll1lII11llIlll();
            if (var2.contains(var1x)) {
               I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vT, "Анархия " + var1x + " уже в списке");
               return 1;
            } else if (var2.size() >= 10) {
               I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vT, "Можно добавить максимум 10 анархий");
               return 1;
            } else {
               var2.add(var1x);
               AutoWarden.l1Il11l1III1I1l11lIl1lI11IIIl.lI1111lI1IlI1lIllIl1Illl();
               I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV, "Анархия " + var1x + " добавлена");
               return 1;
            }
         })));
         var1.then(((LiteralArgumentBuilder)literal("remove").executes(var0 -> {
            I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV, "Использование: .warden remove <анархия>");
            return 1;
         })).then(arg("анархия", IntegerArgumentType.integer(1, 999)).executes(var0 -> {
            int var1x = (Integer)var0.getArgument("анархия", Integer.class);
            List var2 = AutoWarden.l1Il11l1III1I1l11lIl1lI11IIIl.l1IlIII1IlI1I1ll1lII11llIlll();
            if (!var2.remove(Integer.valueOf(var1x))) {
               I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vT, "Анархия " + var1x + " не найдена");
               return 1;
            } else {
               AutoWarden.l1Il11l1III1I1l11lIl1lI11IIIl.lI1111lI1IlI1lIllIl1Illl();
               I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV, "Анархия " + var1x + " удалена");
               return 1;
            }
         })));
         var1.then(
            literal("list")
               .executes(
                  var0 -> {
                     List var1x = AutoWarden.l1Il11l1III1I1l11lIl1lI11IIIl.l1IlIII1IlI1I1ll1lII11llIlll();
                     if (var1x.isEmpty()) {
                        I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV, "Список анархий пуст");
                     } else {
                        I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(
                           I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV, "Анархии (" + var1x.size() + "): " + var1x + " | сдача лута: " + var1x.getFirst()
                        );
                     }

                     return 1;
                  }
               )
         );
         var1.then(literal("clear").executes(var0 -> {
            AutoWarden.l1Il11l1III1I1l11lIl1lI11IIIl.l1IlIII1IlI1I1ll1lII11llIlll().clear();
            AutoWarden.l1Il11l1III1I1l11lIl1lI11IIIl.lI1111lI1IlI1lIllIl1Illl();
            I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV, "Список анархий очищен");
            return 1;
         }));
         var1.executes(var0 -> {
            if (__avt == 23070) {
               I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV, "Использование: .warden <add|remove|list|clear>");
               return 1;
            } else {
               throw new IllegalStateException();
            }
         });
      } else {
         throw new IllegalStateException();
      }
   }

   public WardenCommand() {
      super("warden");
   }
}
