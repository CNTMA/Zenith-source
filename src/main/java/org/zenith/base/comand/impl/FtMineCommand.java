package org.zenith.base.comand.impl;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import net.minecraft.command.CommandSource;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.base.comand.api.CommandAbstract;
import org.zenith.client.modules.impl.player.FtMineDebug;

public class FtMineCommand extends CommandAbstract {
   private static final String USAGE = "Использование: .ftmine mark <buyer|ladder|corner1|corner2|spawn|exit|...> [заметка] | note <текст> | scan | probe | corners reset | status";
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
                  I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV,
                  "Использование: .ftmine mark <buyer|ladder|corner1|corner2|spawn|exit|...> [заметка] | note <текст> | scan | probe | corners reset | status"
               );
               return 1;
            }
         );
         var1.then(((LiteralArgumentBuilder)literal("mark").executes(var0 -> {
            FtMineDebug.I111IIlIIIlll11Ill.lllI1IIllI1II1("point", "");
            return 1;
         })).then(((RequiredArgumentBuilder)arg("метка", StringArgumentType.word()).executes(var0 -> {
            FtMineDebug.I111IIlIIIlll11Ill.lllI1IIllI1II1((String)var0.getArgument("метка", String.class), "");
            return 1;
         })).then(arg("заметка", StringArgumentType.greedyString()).executes(var0 -> {
            FtMineDebug.I111IIlIIIlll11Ill.lllI1IIllI1II1((String)var0.getArgument("метка", String.class), (String)var0.getArgument("заметка", String.class));
            return 1;
         }))));
         var1.then(literal("note").then(arg("текст", StringArgumentType.greedyString()).executes(var0 -> {
            FtMineDebug.I111IIlIIIlll11Ill.lllI1l1lllIl1l1((String)var0.getArgument("текст", String.class));
            return 1;
         })));
         var1.then(literal("scan").executes(var0 -> {
            FtMineDebug.I111IIlIIIlll11Ill.I11111I1ll1Il1IIII11I1lIll();
            return 1;
         }));
         var1.then(literal("probe").executes(var0 -> {
            FtMineDebug.I111IIlIIIlll11Ill.I1lIIlI1IIII1l11l1llIl11I1ll();
            return 1;
         }));
         var1.then(literal("corners").then(literal("reset").executes(var0 -> {
            FtMineDebug.I111IIlIIIlll11Ill.II1I1l111lI11ll11Il1IIll1();
            return 1;
         })));
         var1.then(literal("status").executes(var0 -> {
            if (__avt == 23070) {
               FtMineDebug.I111IIlIIIlll11Ill.IllIIllIIl1llI();
               return 1;
            } else {
               throw new IllegalStateException();
            }
         }));
      } else {
         throw new IllegalStateException();
      }
   }

   public FtMineCommand() {
      super("ftmine");
   }
}
