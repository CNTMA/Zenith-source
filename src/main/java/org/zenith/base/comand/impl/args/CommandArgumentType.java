package org.zenith.base.comand.impl.args;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import net.minecraft.command.CommandSource;

public class CommandArgumentType implements ArgumentType<String> {
   private static final Collection<String> EXAMPLES = List.of("/home", "/events", "/pvp", "/call 1WantToFreak");
   private static final int __avt = __aetherealVaultGate();

   public static CommandArgumentType create() {
      if (__avt == 23070) {
         return new CommandArgumentType();
      } else {
         throw new IllegalStateException();
      }
   }

   public Collection<String> getExamples() {
      return EXAMPLES;
   }

   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> var1, SuggestionsBuilder var2) {
      return CommandSource.suggestMatching(EXAMPLES, var2);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public String parse(StringReader var1) throws CommandSyntaxException {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      StringBuilder var2 = new StringBuilder();

      while (var1.canRead()) {
         var2.append(var1.read());
      }

      return var2.toString();
   }
}
