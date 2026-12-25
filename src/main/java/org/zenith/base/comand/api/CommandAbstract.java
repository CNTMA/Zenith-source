package org.zenith.base.comand.api;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import lombok.Generated;
import net.minecraft.command.CommandSource;
import org.jetbrains.annotations.NotNull;
import org.zenith.IIIlIl1l1IlIl;

public abstract class CommandAbstract implements IIIlIl1l1IlIl {
   private final String command;
   private static final int __avt = 23070;

   public abstract void execute(LiteralArgumentBuilder<CommandSource> var1);

   public void register(CommandDispatcher<CommandSource> var1) {
      if (__avt == 23070) {
         LiteralArgumentBuilder var2 = LiteralArgumentBuilder.literal(this.command);
         this.execute(var2);
         var1.register(var2);
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @NotNull
   protected static <ratioSetting> RequiredArgumentBuilder<CommandSource, ratioSetting> arg(String var0, ArgumentType<ratioSetting> var1) {
      if (__avt == 23070) {
         return RequiredArgumentBuilder.argument(var0, var1);
      } else {
         throw new IllegalStateException();
      }
   }

   @NotNull
   protected static LiteralArgumentBuilder<CommandSource> literal(String var0) {
      return LiteralArgumentBuilder.literal(var0);
   }

   protected CommandAbstract(String var1) {
      this.command = var1;
   }

   @Generated
   public String getCommand() {
      return this.command;
   }
}
