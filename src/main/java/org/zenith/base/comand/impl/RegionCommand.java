package org.zenith.base.comand.impl;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.command.CommandSource;
import net.minecraft.util.math.BlockPos;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.base.comand.api.CommandAbstract;

public class RegionCommand extends CommandAbstract {
   private final SuggestionProvider<CommandSource> SUGGEST_X = (var0, var1) -> {
      ClientPlayerEntity var2 = MinecraftClient.getInstance().player;
      if (var2 != null) {
         BlockPos var3 = var2.getBlockPos();
         var1.suggest(var3.getX());
      }

      return var1.buildFuture();
   };
   private final SuggestionProvider<CommandSource> SUGGEST_Y = (var0, var1) -> {
      ClientPlayerEntity var2 = MinecraftClient.getInstance().player;
      if (var2 != null) {
         BlockPos var3 = var2.getBlockPos();
         var1.suggest(var3.getY());
      }

      return var1.buildFuture();
   };
   private final SuggestionProvider<CommandSource> SUGGEST_Z = (var0, var1) -> {
      ClientPlayerEntity var2 = MinecraftClient.getInstance().player;
      if (var2 != null) {
         BlockPos var3 = var2.getBlockPos();
         var1.suggest(var3.getZ());
      }

      return var1.buildFuture();
   };
   private static final int __avt = 23070;

   public RegionCommand() {
      super("region");
   }

   @Override
   public void execute(LiteralArgumentBuilder<CommandSource> var1) {
      if (__avt == 23070) {
         var1.then(
            literal("pos1")
               .then(
                  arg("x", IntegerArgumentType.integer())
                     .suggests(this.SUGGEST_X)
                     .then(
                        arg("y", IntegerArgumentType.integer())
                           .suggests(this.SUGGEST_Y)
                           .then(arg("z", IntegerArgumentType.integer()).suggests(this.SUGGEST_Z).executes(var0 -> {
                              int var1x = IntegerArgumentType.getInteger(var0, "x");
                              int var2 = IntegerArgumentType.getInteger(var0, "y");
                              int var3 = IntegerArgumentType.getInteger(var0, "z");
                              II1Il11l111II11IIl.l1I1IlllIlI().IlIlII1l1lI1I1l1III1llllI1111().II1Il11l111II11IIl(new BlockPos(var1x, var2, var3));
                              return 1;
                           }))
                     )
               )
         );
         var1.then(
            literal("pos2")
               .then(
                  arg("x", IntegerArgumentType.integer())
                     .suggests(this.SUGGEST_X)
                     .then(
                        arg("y", IntegerArgumentType.integer())
                           .suggests(this.SUGGEST_Y)
                           .then(arg("z", IntegerArgumentType.integer()).suggests(this.SUGGEST_Z).executes(var0 -> {
                              int var1x = IntegerArgumentType.getInteger(var0, "x");
                              int var2 = IntegerArgumentType.getInteger(var0, "y");
                              int var3 = IntegerArgumentType.getInteger(var0, "z");
                              II1Il11l111II11IIl.l1I1IlllIlI().IlIlII1l1lI1I1l1III1llllI1111().l1I1IlllIlI(new BlockPos(var1x, var2, var3));
                              return 1;
                           }))
                     )
               )
         );
         var1.then(literal("clear").executes(var0 -> {
            if (__avt == 23070) {
               II1Il11l111II11IIl.l1I1IlllIlI().IlIlII1l1lI1I1l1III1llllI1111().clear();
               return 1;
            } else {
               throw new IllegalStateException();
            }
         }));
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
