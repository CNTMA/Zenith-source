package org.zenith.base.comand.impl;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.command.CommandSource;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.base.comand.api.CommandAbstract;
import org.zenith.base.comand.impl.args.CoordinateArgumentType;

public class ClipCommand extends CommandAbstract {
   private static final int __avt = 23070;

   @Override
   public void execute(LiteralArgumentBuilder<CommandSource> var1) {
      if (__avt == 23070) {
         var1.then(literal("vclip").then(arg("distance", CoordinateArgumentType.create()).executes(var0 -> {
            double var1x = (Double)var0.getArgument("distance", Double.class);
            ClientPlayerEntity var3 = MinecraftClient.getInstance().player;
            if (var3 != null) {
               var3.setPosition(var3.getX(), var3.getY() + var1x + 0.1, var3.getZ());
               I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV, "Вертикальный вклип на " + var1x + " блоков");
            }

            return 1;
         })));
         var1.then(literal("hclip").then(arg("distance", CoordinateArgumentType.create()).executes(var0 -> {
            double var1x = (Double)var0.getArgument("distance", Double.class);
            ClientPlayerEntity var3 = MinecraftClient.getInstance().player;
            if (var3 != null) {
               double var4 = Math.toRadians(var3.getYaw());
               var3.setPosition(var3.getX() - Math.sin(var4) * var1x, var3.getY() + 0.1, var3.getZ() + Math.cos(var4) * var1x);
               I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV, "Горизонтальный вклип на " + var1x + " блоков");
            }

            return 1;
         })));
         var1.then(literal("up").then(arg("distance", CoordinateArgumentType.create()).executes(var0 -> {
            double var1x = (Double)var0.getArgument("distance", Double.class);
            ClientPlayerEntity var3 = MinecraftClient.getInstance().player;
            if (var3 != null) {
               var3.setPosition(var3.getX(), var3.getY() + var1x + 0.1, var3.getZ());
               I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV, "Вклип вверх на " + var1x + " блоков");
            }

            return 1;
         })));
         var1.then(literal("down").then(arg("distance", CoordinateArgumentType.create()).executes(var0 -> {
            double var1x = (Double)var0.getArgument("distance", Double.class);
            ClientPlayerEntity var3 = MinecraftClient.getInstance().player;
            if (var3 != null) {
               var3.setPosition(var3.getX(), var3.getY() - var1x + 0.1, var3.getZ());
               I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV, "Вклип вниз на " + var1x + " блоков");
            }

            return 1;
         })));
         var1.then(literal("forward").then(arg("distance", CoordinateArgumentType.create()).executes(var0 -> {
            double var1x = (Double)var0.getArgument("distance", Double.class);
            ClientPlayerEntity var3 = MinecraftClient.getInstance().player;
            if (var3 != null) {
               double var4 = Math.toRadians(var3.getYaw());
               var3.setPosition(var3.getX() - Math.sin(var4) * var1x, var3.getY() + 0.1, var3.getZ() + Math.cos(var4) * var1x);
               I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV, "Вклип вперед на " + var1x + " блоков");
            }

            return 1;
         })));
         var1.then(literal("back").then(arg("distance", CoordinateArgumentType.create()).executes(var0 -> {
            double var1x = (Double)var0.getArgument("distance", Double.class);
            ClientPlayerEntity var3 = MinecraftClient.getInstance().player;
            if (var3 != null) {
               double var4 = Math.toRadians(var3.getYaw());
               var3.setPosition(var3.getX() + Math.sin(var4) * var1x, var3.getY() + 0.1, var3.getZ() - Math.cos(var4) * var1x);
               I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV, "Вклип назад на " + var1x + " блоков");
            }

            return 1;
         })));
         var1.then(
            literal("help")
               .executes(
                  var0 -> {
                     if (__avt == 23070) {
                        I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(
                           I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV, "Использование: .clip <vclip/hclip/up/down/forward/back/help> [расстояние]"
                        );
                        I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV, "Примеры:");
                        I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV, ".clip vclip 10 - вклип вверх на 10 блоков");
                        I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(
                           I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV, ".clip hclip 5 - горизонтальный вклип на 5 блоков"
                        );
                        I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV, ".clip up 3 - вклип вверх на 3 блока");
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

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public ClipCommand() {
      super("clip");
   }
}
