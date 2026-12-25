package org.zenith.base.comand.impl;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import net.minecraft.command.CommandSource;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.I1llIl11Il;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.III1lII1lI1llIlllIl11lI1I1I1l1;
import org.zenith.base.comand.api.CommandAbstract;

public class MacroCommand extends CommandAbstract {
   private final SuggestionProvider<CommandSource> SUGGEST_KEYS = (var0, var1) -> {
      for (I1llIl11Il var5 : I1llIl11Il.values()) {
         if (!var5.Qm.isEmpty()) {
            var1.suggest(var5.Qm);
         }
      }

      return var1.buildFuture();
   };
   private static final int __avt = 23070;

   public MacroCommand() {
      super("macro");
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void handleAddMacro(String var1, String var2, String var3) {
      if (__avt == 23070) {
         III1lII1lI1llIlllIl11lI1I1I1l1 var4 = II1Il11l111II11IIl.l1I1IlllIlI().Illll1l1l1Il();
         int var5 = I1llIl11Il.I111llllI1I1lllI(var2);
         if (var5 == I1llIl11Il.Ql.Qn) {
            I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI("Неизвестная клавиша: " + var2);
         } else {
            III1lII1lI1llIlllIl11lI1I1I1l1.II1Il11l111II11IIl var6 = var4.IIIlIIllI1I1lI111I11lIl1lIIl(var1);
            if (var6 != null) {
               I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI("Макрос с таким именем уже существует!");
               I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Наведи мышку на сообщение ниже чтобы удалить его");
               GC.player.sendMessage(var6.toText(), false);
            } else {
               III1lII1lI1llIlllIl11lI1I1I1l1.II1Il11l111II11IIl var7 = new III1lII1lI1llIlllIl11lI1I1I1l1.II1Il11l111II11IIl(var1, var5, var3);
               var4.II1Il11l111II11IIl(var7);
               GC.player.sendMessage(var7.toText(), false);
               I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Макрос добавлен");
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public void execute(LiteralArgumentBuilder<CommandSource> var1) {
      if (__avt == 23070) {
         var1.then(
            literal("add")
               .then(
                  arg("name", StringArgumentType.word())
                     .then(
                        arg("key", StringArgumentType.word())
                           .suggests(this.SUGGEST_KEYS)
                           .then(arg("command", StringArgumentType.greedyString()).executes(var1x -> {
                              String var2 = (String)var1x.getArgument("name", String.class);
                              String var3 = (String)var1x.getArgument("key", String.class);
                              String var4 = (String)var1x.getArgument("command", String.class);
                              this.handleAddMacro(var2, var3, var4);
                              return 1;
                           }))
                     )
               )
         );
         var1.then(literal("remove").then(arg("name", StringArgumentType.word()).executes(var0 -> {
            String var1x = (String)var0.getArgument("name", String.class);
            III1lII1lI1llIlllIl11lI1I1I1l1.II1Il11l111II11IIl var2 = II1Il11l111II11IIl.l1I1IlllIlI().Illll1l1l1Il().IIIlIIllI1I1lI111I11lIl1lIIl(var1x);
            if (var2 == null) {
               I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI("Макрос не найден!");
               return 1;
            } else {
               II1Il11l111II11IIl.l1I1IlllIlI().Illll1l1l1Il().IllllI1lIIIIl1I1lll111(var1x);
               I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III(var1x + " удален");
               return 1;
            }
         })));
         var1.then(literal("clear").executes(var0 -> {
            II1Il11l111II11IIl.l1I1IlllIlI().Illll1l1l1Il().clear();
            I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Все макросы удалены");
            return 1;
         }));
         var1.then(literal("list").executes(var0 -> {
            if (!II1Il11l111II11IIl.l1I1IlllIlI().Illll1l1l1Il().getItems().isEmpty()) {
               for (III1lII1lI1llIlllIl11lI1I1I1l1.II1Il11l111II11IIl var2 : II1Il11l111II11IIl.l1I1IlllIlI().Illll1l1l1Il().getItems()) {
                  GC.player.sendMessage(var2.toText(), false);
               }
            } else {
               I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Список макросов пуст!");
            }

            return 1;
         }));
      } else {
         throw new IllegalStateException();
      }
   }
}
