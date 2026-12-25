package org.zenith.base.comand.impl;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import java.util.List;
import net.minecraft.command.CommandSource;
import net.minecraft.util.Util;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.l1Il1IlI1IllIl1I;
import org.zenith.base.comand.api.CommandAbstract;
import org.zenith.base.scripting.Animation;
import org.zenith.base.scripting.IllI1l1l1;
import org.zenith.base.scripting.lIIl11l111lIIl1ll;

public class JsCommand extends CommandAbstract {
   private static final SuggestionProvider<CommandSource> SCRIPTS = (var0, var1) -> CommandSource.suggestMatching(
      host().IIlIIll11ll1l11Il1l1I().stream().map(IllI1l1l1::getId), var1
   );
   private static final int __avt = __aetherealVaultGate();

   public JsCommand() {
      super("deathMinutes");
   }

   private static void error(String var0) {
      I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vU, var0);
   }

   private static lIIl11l111lIIl1ll host() {
      if (__avt == 23070) {
         return II1Il11l111II11IIl.l1I1IlllIlI().IIIlll111l111();
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static void info(String var0) {
      if (__avt == 23070) {
         I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV, var0);
      } else {
         throw new IllegalStateException();
      }
   }

   private static IllI1l1l1 find(String var0) {
      IllI1l1l1 var1 = host().I1lIIl1Il1lIll1lIl1l11lIlI(var0);
      if (var1 == null) {
         error("Скрипт «" + var0 + "» не найден. Список: .deathMinutes list");
      }

      return var1;
   }

   private static int printLog(String var0) {
      List var1 = host().l1llII1lll1I1II();
      IllI1l1l1 var2 = var0 == null ? null : host().I1lIIl1Il1lIll1lIl1l11lIlI(var0);
      int var3 = 0;

      for (int var4 = var1.size() - 1; var4 >= 0 && var3 < 12; var4--) {
         lIIl11l111lIIl1ll.l1I1IlllIlI var5 = (lIIl11l111lIIl1ll.l1I1IlllIlI)var1.get(var4);
         if (var2 == null || var5.II1I11IIl().equals(var2.PreRenderTickEvent())) {
            var3++;

            String var6 = switch (var5.llIIIII1Il11llIllI1I1l1ll1lll()) {
               case "error" -> "§c";
               case "warn" -> "§e";
               default -> "§7";
            };
            info(var6 + "[" + var5.II1I11IIl() + "] §f" + trim(var5.text()));
         }
      }

      if (var3 == 0) {
         info("Консоль пуста");
      }

      return 1;
   }

   @Override
   public void execute(LiteralArgumentBuilder<CommandSource> var1) {
      var1.executes(
         var0 -> {
            info(
               ".deathMinutes list — скрипты · .deathMinutes on/off <имя> · .deathMinutes reload [имя] · .deathMinutes new <имя> ["
                  + String.join("|", Animation.IIIl11ll1IIll11lllI11IlI11)
                  + "]"
            );
            info(".deathMinutes eval [имя] <код> · .deathMinutes log [имя] · .deathMinutes test <имя> · .deathMinutes clear · .deathMinutes folder · .deathMinutes api");
            return 1;
         }
      );
      var1.then(
         literal("list")
            .executes(
               var0 -> {
                  if (host().IIlIIll11ll1l11Il1l1I().isEmpty()) {
                     info("Скриптов нет. Создай: .deathMinutes new hello hud — папка: " + host().IlI1I1l1l1llIl1l1l1l1ll());
                     return 1;
                  }

                  for (IllI1l1l1 var2 : host().IIlIIll11ll1l11Il1l1I()) {
                     String var3 = switch (var2.Ill111IlIll1l1l1l1l1l()) {
                        case lll1I11Illll111lIIlllII -> "§aработает";
                        case Illl111IlllIlllI1IIII1l11 -> "§cошибка";
                        default -> host().II1Il11l111II11IIl(var2) ? "§eожидает" : "§7выключен";
                     };
                     String var4 = var2.lll11III11l1lIl1I11lII11Il().isEmpty() ? "" : " §7· модулей: " + var2.lll11III11l1lIl1I11lII11Il().size();
                     info(
                        "§f"
                           + var2.getId()
                           + (var2.IllIIlIl11llIIlIIl1().isBlank() ? "" : " §7v" + var2.IllIIlIl11llIIlIIl1())
                           + " §7— "
                           + var3
                           + var4
                           + (var2.IlIl1lIIIlIlI1ll1II1l11l1l().isBlank() ? "" : " §c" + trim(var2.IlIl1lIIIlIlI1ll1II1l11l1l()))
                     );
                  }

                  return 1;
               }
            )
      );
      var1.then(literal("on").then(arg("name", StringArgumentType.word()).suggests(SCRIPTS).executes(var0 -> {
         IllI1l1l1 var1x = find((String)var0.getArgument("name", String.class));
         if (var1x != null) {
            host().II1Il11l111II11IIl(var1x, true);
            info(var1x.isRunning() ? "Скрипт " + var1x.PreRenderTickEvent() + " запущен" : "Не запустился: " + trim(var1x.IlIl1lIIIlIlI1ll1II1l11l1l()));
         }

         return 1;
      })));
      var1.then(literal("off").then(arg("name", StringArgumentType.word()).suggests(SCRIPTS).executes(var0 -> {
         IllI1l1l1 var1x = find((String)var0.getArgument("name", String.class));
         if (var1x != null) {
            host().II1Il11l111II11IIl(var1x, false);
            info("Скрипт " + var1x.PreRenderTickEvent() + " выключен");
         }

         return 1;
      })));
      var1.then(((LiteralArgumentBuilder)literal("reload").executes(var0 -> {
         host().lIlIIIl1Il1l1l();
         info("Скрипты перезагружены");
         return 1;
      })).then(arg("name", StringArgumentType.word()).suggests(SCRIPTS).executes(var0 -> {
         IllI1l1l1 var1x = find((String)var0.getArgument("name", String.class));
         if (var1x != null) {
            host().l1I1IlllIlI(var1x);
            info("Перезагружен: " + var1x.PreRenderTickEvent());
         }

         return 1;
      })));
      var1.then(
         literal("new")
            .then(
               ((RequiredArgumentBuilder)arg("name", StringArgumentType.word())
                     .executes(var0 -> create((String)var0.getArgument("name", String.class), "empty")))
                  .then(
                     arg("template", StringArgumentType.word())
                        .suggests((var0, var1x) -> CommandSource.suggestMatching(Animation.IIIl11ll1IIll11lllI11IlI11, var1x))
                        .executes(var0 -> create((String)var0.getArgument("name", String.class), (String)var0.getArgument("template", String.class)))
                  )
            )
      );
      var1.then(literal("eval").then(arg("code", StringArgumentType.greedyString()).executes(var0 -> {
         String var1x = (String)var0.getArgument("code", String.class);
         IllI1l1l1 var2 = null;
         int var3 = var1x.indexOf(32);
         if (var3 > 0) {
            IllI1l1l1 var4 = host().I1lIIl1Il1lIll1lIl1l11lIlI(var1x.substring(0, var3));
            if (var4 != null && var4.isRunning()) {
               var2 = var4;
               var1x = var1x.substring(var3 + 1);
            }
         }

         try {
            info("§7> §f" + trim(String.valueOf(host().I1lIIII1III1lIlIl1l(var2, var1x))));
         } catch (Throwable var5) {
            error(trim(lIIl11l111lIIl1ll.Ill111IlI11l(var5)));
         }

         return 1;
      })));
      var1.then(
         ((LiteralArgumentBuilder)literal("log").executes(var0 -> printLog(null)))
            .then(arg("name", StringArgumentType.word()).suggests(SCRIPTS).executes(var0 -> printLog((String)var0.getArgument("name", String.class))))
      );
      var1.then(literal("test").then(arg("name", StringArgumentType.word()).suggests(SCRIPTS).executes(var0 -> {
         IllI1l1l1 var1x = find((String)var0.getArgument("name", String.class));
         if (var1x != null) {
            if (!var1x.isRunning()) {
               error("Скрипт " + var1x.PreRenderTickEvent() + " не запущен");
            } else {
               info(l1Il1IlI1IllIl1I.II1Il11l111II11IIl(host(), var1x));
            }
         }

         return 1;
      })));
      var1.then(literal("clear").executes(var0 -> {
         host().I1Il1llI1l11();
         info("Консоль скриптов очищена");
         return 1;
      }));
      var1.then(literal("folder").executes(var0 -> {
         Util.getOperatingSystem().open(host().IlI1I1l1l1llIl1l1l1l1ll().toFile());
         return 1;
      }));
      var1.then(literal("api").executes(var0 -> {
         Util.getOperatingSystem().open(host().IlI1I1l1l1llIl1l1l1l1ll().resolve("API.sizeList").toFile());
         return 1;
      }));
   }

   private static String trim(String var0) {
      return var0.length() > 220 ? var0.substring(0, 220) + "…" : var0;
   }

   private static int create(String var0, String var1) {
      try {
         IllI1l1l1 var2 = host().IIlIlll11I1III1IIlIl111111ll(var0, var1);
         host().II1Il11l111II11IIl(var2, true);
         info("Создан " + var2.I1lllI11lI1I11Il1Il11I11() + (var2.isRunning() ? " и запущен" : ""));
      } catch (Exception var3) {
         error("Не удалось создать: " + var3.getMessage());
      }

      return 1;
   }
}
