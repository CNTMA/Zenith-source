package org.zenith.base.comand.impl;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.command.CommandSource;
import net.minecraft.util.math.BlockPos;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.base.comand.api.CommandAbstract;
import org.zenith.base.comand.impl.args.WayArgumentType;
import org.zenith.base.filemanager.impl.way.Way;

public class WayCommand extends CommandAbstract {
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

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void handleAddWay(String var1, int var2, int var3, int var4) {
      if (__avt == 23070) {
         Way var5 = II1Il11l111II11IIl.l1I1IlllIlI().ItemFilter().getWay(var1);
         if (var5 != null) {
            I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI("Метка с таким именем уже есть в списке!");
            I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Наведи мышку на сообщение ниже чтобы удалить ее");
            GC.player.sendMessage(var5.toText(), false);
         } else {
            String var6 = GC.getNetworkHandler().getServerInfo() != null ? GC.getNetworkHandler().getServerInfo().address : "VANILLA";
            Way var7 = new Way(var1, new BlockPos(var2, var3, var4), var6);
            GC.player.sendMessage(var7.toText(), false);
            II1Il11l111II11IIl.l1I1IlllIlI().ItemFilter().addWay(var7);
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
                        arg("x", IntegerArgumentType.integer())
                           .suggests(this.SUGGEST_X)
                           .then(
                              arg("y", IntegerArgumentType.integer())
                                 .suggests(this.SUGGEST_Y)
                                 .then(arg("z", IntegerArgumentType.integer()).suggests(this.SUGGEST_Z).executes(var1x -> {
                                    String var2 = (String)var1x.getArgument("name", String.class);
                                    int var3 = IntegerArgumentType.getInteger(var1x, "x");
                                    int var4 = IntegerArgumentType.getInteger(var1x, "y");
                                    int var5 = IntegerArgumentType.getInteger(var1x, "z");
                                    this.handleAddWay(var2, var3, var4, var5);
                                    return 1;
                                 }))
                           )
                     )
               )
         );
         var1.then(literal("event").executes(var0 -> {
            II1Il11l111II11IIl.l1I1IlllIlI().ItemFilter().startEventCapture();
            I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Ожидание координат из следующих 2 сообщений чата");
            GC.getNetworkHandler().sendChatCommand("event");
            return 1;
         }));
         var1.then(literal("clear").executes(var0 -> {
            II1Il11l111II11IIl.l1I1IlllIlI().ItemFilter().clearList();
            return 1;
         }));
         var1.then(literal("remove").then(arg("name", WayArgumentType.create()).executes(var0 -> {
            String var1x = (String)var0.getArgument("name", String.class);
            II1Il11l111II11IIl.l1I1IlllIlI().ItemFilter().deleteWay(var1x);
            I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV, var1x + " удален ");
            return 1;
         })));
         var1.then(literal("list").executes(var0 -> {
            if (!II1Il11l111II11IIl.l1I1IlllIlI().ItemFilter().getItems().isEmpty()) {
               for (Way var2 : II1Il11l111II11IIl.l1I1IlllIlI().ItemFilter().getItems()) {
                  GC.player.sendMessage(var2.toText(), false);
               }
            } else {
               I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Список пуст!");
            }

            return 1;
         }));
      } else {
         throw new IllegalStateException();
      }
   }

   public WayCommand() {
      super("way");
   }
}
