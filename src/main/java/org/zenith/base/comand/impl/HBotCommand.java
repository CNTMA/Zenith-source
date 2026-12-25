package org.zenith.base.comand.impl;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.command.CommandSource;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.base.bot.client.BotClient;
import org.zenith.base.bot.client.BotClientConfig;
import org.zenith.base.bot.client.HeadlessBots;
import org.zenith.base.bot.modules.api.BotModule;
import org.zenith.base.comand.api.CommandAbstract;

public class HBotCommand extends CommandAbstract {
   private static final int __avt = 23070;

   private static int connect(String var0, String var1, String var2) {
      if (__avt == 23070) {
         String var3 = var1;
         if (var3 == null) {
            ServerInfo var4 = MinecraftClient.getInstance().getCurrentServerEntry();
            if (var4 == null) {
               I11IlIlI1II111IIIlIIlI1l.SimulatedPlayerInput("Не подключён к серверу — укажи адрес: .hbot connect <ник> <host:port>");
               return 1;
            }

            var3 = var4.address;
         }

         if (!HeadlessBots.isValidName(var0)) {
            I11IlIlI1II111IIIlIIlI1l.SimulatedPlayerInput("Ник длиннее 16 символов");
            return 1;
         }

         if (var2 != null && !HeadlessBots.isValidProxy(var2)) {
            I11IlIlI1II111IIIlIIlI1l.SimulatedPlayerInput("Не удалось разобрать прокси");
            return 1;
         }

         ServerAddress var6 = ServerAddress.parse(var3);
         HeadlessBots.add(var0);
         if (var2 != null) {
            HeadlessBots.setProxy(var0, var2);
         }

         HeadlessBots.setLastAddress(var3);
         BotClient var5 = HeadlessBots.connect(
            BotClientConfig.offline(var0, var6.getAddress(), var6.getPort(), HeadlessBots.getProxy(var0), HeadlessBots.getProtocolVersion(var0))
         );
         I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Бот " + var5.getName() + " подключается к " + var3);
         return 1;
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public void execute(LiteralArgumentBuilder<CommandSource> var1) {
      if (__avt == 23070) {
         var1.then(
            literal("connect")
               .then(
                  ((RequiredArgumentBuilder)arg("name", StringArgumentType.word())
                        .executes(var0 -> connect(StringArgumentType.getString(var0, "name"), null, null)))
                     .then(
                        ((RequiredArgumentBuilder)arg("address", StringArgumentType.word())
                              .executes(var0 -> connect(StringArgumentType.getString(var0, "name"), StringArgumentType.getString(var0, "address"), null)))
                           .then(
                              arg("proxy", StringArgumentType.greedyString())
                                 .executes(
                                    var0 -> connect(
                                       StringArgumentType.getString(var0, "name"),
                                       StringArgumentType.getString(var0, "address"),
                                       StringArgumentType.getString(var0, "proxy")
                                    )
                                 )
                           )
                     )
               )
         );
         var1.then(literal("disconnect").then(arg("name", StringArgumentType.word()).executes(var0 -> {
            String var1x = StringArgumentType.getString(var0, "name");
            if (var1x.equalsIgnoreCase("all")) {
               HeadlessBots.disconnectAll();
               I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Все headless-боты отключены");
            } else if (HeadlessBots.disconnect(var1x)) {
               I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Бот " + var1x + " отключён");
            } else {
               I11IlIlI1II111IIIlIIlI1l.SimulatedPlayerInput("Бот " + var1x + " не найден");
            }

            return 1;
         })));
         var1.then(literal("list").executes(var0 -> {
            if (HeadlessBots.all().isEmpty()) {
               I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Нет активных headless-ботов");
               return 1;
            }

            for (BotClient var2 : HeadlessBots.all()) {
               I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III(var2.getName() + " — " + var2.getPhase());
            }

            return 1;
         }));
         var1.then(literal("say").then(arg("name", StringArgumentType.word()).then(arg("message", StringArgumentType.greedyString()).executes(var0 -> {
            BotClient var1x = requireBot(StringArgumentType.getString(var0, "name"));
            if (var1x == null) {
               return 1;
            }

            String var2 = StringArgumentType.getString(var0, "message");
            if (var1x.sendChat(var2)) {
               I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Бот " + var1x.getName() + " отправил: " + var2);
            } else {
               I11IlIlI1II111IIIlIIlI1l.SimulatedPlayerInput("Бот " + var1x.getName() + " ещё не в игре");
            }

            return 1;
         }))));
         var1.then(
            literal("module")
               .then(
                  arg("name", StringArgumentType.word())
                     .then(arg("module", StringArgumentType.word()).then(arg("state", StringArgumentType.word()).executes(var0 -> {
                        BotClient var1x = requireBot(StringArgumentType.getString(var0, "name"));
                        if (var1x == null) {
                           return 1;
                        } else {
                           String var2 = StringArgumentType.getString(var0, "module");
                           boolean var3 = StringArgumentType.getString(var0, "state").equalsIgnoreCase("on");
                           BotModule var4 = var1x.getModules().getModule(var2);
                           if (var4 == null) {
                              I11IlIlI1II111IIIlIIlI1l.SimulatedPlayerInput("Модуль " + var2 + " не найден");
                              return 1;
                           } else {
                              HeadlessBots.setModuleEnabled(var1x.getName(), var4.getName(), var3);
                              I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III(
                                 "Бот " + var1x.getName() + ": модуль " + var4.getName() + (var3 ? " включен" : " выключен")
                              );
                              return 1;
                           }
                        }
                     })))
               )
         );
         var1.then(literal("reconnect").then(arg("state", StringArgumentType.word()).executes(var0 -> {
            boolean var1x = StringArgumentType.getString(var0, "state").equalsIgnoreCase("on");
            HeadlessBots.setAutoReconnect(var1x);
            I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Автопереподключение ботов " + (var1x ? "включено" : "выключено"));
            return 1;
         })));
         var1.then(literal("modules").then(arg("name", StringArgumentType.word()).executes(var0 -> {
            BotClient var1x = requireBot(StringArgumentType.getString(var0, "name"));
            if (var1x == null) {
               return 1;
            }

            for (BotModule var3 : var1x.getModules().getModules()) {
               I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III(var3.getName() + " — " + (var3.isEnabled() ? "вкл" : "выкл"));
            }

            return 1;
         })));
      } else {
         throw new IllegalStateException();
      }
   }

   private static BotClient requireBot(String var0) {
      BotClient var1 = HeadlessBots.get(var0);
      if (var1 == null) {
         I11IlIlI1II111IIIlIIlI1l.SimulatedPlayerInput("Бот " + var0 + " не найден");
      }

      return var1;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public HBotCommand() {
      super("hbot");
   }
}
