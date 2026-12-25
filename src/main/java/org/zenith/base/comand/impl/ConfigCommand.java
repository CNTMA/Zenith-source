package org.zenith.base.comand.impl;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.io.IOException;
import java.util.List;
import net.minecraft.command.CommandSource;
import net.minecraft.util.Util;
import net.minecraft.util.Util.OperatingSystem;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.ConfigManager;
import org.zenith.base.comand.api.CommandAbstract;
import org.zenith.base.comand.impl.args.CfgArgumentType;

public class ConfigCommand extends CommandAbstract {
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public ConfigCommand() {
      super("cfg");
   }

   @Override
   public void execute(LiteralArgumentBuilder<CommandSource> var1) {
      if (__avt == 23070) {
         var1.then(((LiteralArgumentBuilder)literal("save").executes(var0 -> {
            boolean var1x = II1Il11l111II11IIl.l1I1IlllIlI().lIIll1llIll11I11Il().Illl1IlIlI1Il11ll11("current_config");
            if (var1x) {
               I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV, "Конфигурация сохранена");
            } else {
               I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vT, "Ошибка при сохранении конфигурации");
            }

            return 1;
         })).then(arg("name", CfgArgumentType.create()).executes(var0 -> {
            boolean var1x = II1Il11l111II11IIl.l1I1IlllIlI().lIIll1llIll11I11Il().Illl1IlIlI1Il11ll11((String)var0.getArgument("name", String.class));
            if (var1x) {
               I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV, "Конфигурация сохранена");
            } else {
               I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vT, "Ошибка при сохранении конфигурации");
            }

            return 1;
         })));
         var1.then(literal("list").executes(var0 -> {
            List var1x = II1Il11l111II11IIl.l1I1IlllIlI().lIIll1llIll11I11Il().IlIl1II1ll11();
            if (var1x.isEmpty()) {
               I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Список конфигов пуст!");
            } else {
               var1x.forEach(I11IlIlI1II111IIIlIIlI1l::lI1Il1ll1l1l11III);
            }

            return 1;
         }));
         var1.then(((LiteralArgumentBuilder)literal("load").executes(var0 -> {
            boolean var1x = II1Il11l111II11IIl.l1I1IlllIlI().lIIll1llIll11I11Il().lII11l11I1lIl11II11II1Il1lll("current_config");
            if (var1x) {
               I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV, "Конфигурация загружена");
            } else {
               I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vT, "Ошибка при загрузке конфигурации");
            }

            return 1;
         })).then(arg("name", CfgArgumentType.create()).executes(var0 -> {
            boolean var1x = II1Il11l111II11IIl.l1I1IlllIlI().lIIll1llIll11I11Il().lII11l11I1lIl11II11II1Il1lll((String)var0.getArgument("name", String.class));
            if (var1x) {
               I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV, "Конфигурация загружена");
            } else {
               I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vT, "Ошибка при загрузке конфигурации");
            }

            return 1;
         })));
         var1.then(literal("help").executes(var0 -> {
            I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV, "Использование: .config <list/save/load/help>");
            I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV, "Команды:");
            I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV, ".config save - сохранить конфигурацию");
            I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV, ".config load - загрузить конфигурацию");
            return 1;
         }));
         var1.then(literal("dir").executes(var0 -> {
            if (__avt == 23070) {
               try {
                  if (Util.getOperatingSystem() == OperatingSystem.WINDOWS) {
                     new ProcessBuilder("explorer", ConfigManager.I1lIIl1I1l11l1IlIIII11lIlIll1.getAbsolutePath()).start();
                  } else {
                     Util.getOperatingSystem().open(ConfigManager.I1lIIl1I1l11l1IlIIII11lIlIll1);
                  }
               } catch (IOException var2) {
               }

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
