package com.viaversion.viafabricplus.protocoltranslator.impl.command;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import com.viaversion.viafabricplus.protocoltranslator.impl.command.classic.ListExtensionsCommand;
import com.viaversion.viafabricplus.protocoltranslator.impl.command.classic.SetTimeCommand;
import com.viaversion.viaversion.commands.ViaCommandHandler;
import java.util.concurrent.CompletableFuture;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.class_2172;

public final class ViaFabricPlusCommandHandler extends ViaCommandHandler {
   public ViaFabricPlusCommandHandler() {
      super(false);
      this.removeSubCommand("list");
      this.removeSubCommand("player");
      this.removeSubCommand("pps");
      this.registerSubCommand(new ListExtensionsCommand());
      this.registerSubCommand(new SetTimeCommand());
      this.registerSubCommand(new SettingsCommand());
   }

   public int execute(CommandContext<FabricClientCommandSource> ctx) {
      String[] args = new String[0];

      try {
         args = StringArgumentType.getString(ctx, "args").split(" ");
      } catch (IllegalArgumentException var4) {
      }

      this.onCommand(new ViaFabricPlusCommandSender((class_2172)ctx.getSource()), args);
      return 1;
   }

   public CompletableFuture<Suggestions> suggestion(CommandContext<FabricClientCommandSource> ctx, SuggestionsBuilder builder) {
      String[] args;
      try {
         args = StringArgumentType.getString(ctx, "args").split(" ", -1);
      } catch (IllegalArgumentException ignored) {
         args = new String[]{""};
      }

      String[] pref = (String[])args.clone();
      pref[pref.length - 1] = "";
      String prefix = String.join(" ", pref);
      this.onTabComplete(new ViaFabricPlusCommandSender((class_2172)ctx.getSource()), args).stream().map(it -> {
         SuggestionsBuilder b = new SuggestionsBuilder(builder.getInput(), prefix.length() + builder.getStart());
         b.suggest(it);
         return b;
      }).forEach(builder::add);
      return builder.buildFuture();
   }
}
