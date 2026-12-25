package org.zenith.base.comand.impl;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.command.CommandSource;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.lIII1111lIIII1lll1ll11Il1;
import org.zenith.base.comand.api.CommandAbstract;

public final class EmoteCommand extends CommandAbstract {
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Override
   public void execute(LiteralArgumentBuilder<CommandSource> var1) {
      if (__avt == 23070) {
         var1.executes(
            var0 -> {
               I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(
                  I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV, "Использование: .emote <id>, .emote stop или .emote list"
               );
               return 1;
            }
         );
         var1.then(
            literal("list")
               .executes(
                  var0 -> {
                     I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(
                        I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV,
                        "Доступные анимации: " + String.join(", ", lIII1111lIIII1lll1ll11Il1.lIl1111Il1I1lIl1IIIIl1IlIIII())
                     );
                     return 1;
                  }
               )
         );
         var1.then(literal("stop").executes(var0 -> {
            if (GC.player != null) {
               lIII1111lIIII1lll1ll11Il1.I1l11IIlIIIll1l1lI1II(GC.player.getUuid());
            }

            return 1;
         }));
         var1.then(
            arg("id", StringArgumentType.word())
               .executes(
                  var0 -> {
                     if (__avt == 23070) {
                        String var1x = StringArgumentType.getString(var0, "id");
                        if (!lIII1111lIIII1lll1ll11Il1.I1lllIIlIlll(var1x)) {
                           I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(
                              I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vU, "Неизвестная анимация: " + var1x + ". Используйте .emote list"
                           );
                        }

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

   public EmoteCommand() {
      super("emote");
   }
}
