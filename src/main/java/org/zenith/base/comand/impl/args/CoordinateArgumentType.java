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

public class CoordinateArgumentType implements ArgumentType<Double> {
   private static final Collection<String> EXAMPLES = List.of("-1", "10.5", "-5.2", "100");
   private static final int __avt = __aetherealVaultGate();

   public Double parse(StringReader var1) throws CommandSyntaxException {
      if (__avt == 23070) {
         try {
            return Double.parseDouble(var1.readString());
         } catch (NumberFormatException var3) {
            throw new CommandSyntaxException(null, () -> "Не те циферки пишешь родной");
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public Collection<String> getExamples() {
      return EXAMPLES;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static CoordinateArgumentType create() {
      if (__avt == 23070) {
         return new CoordinateArgumentType();
      } else {
         throw new IllegalStateException();
      }
   }

   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> var1, SuggestionsBuilder var2) {
      return CommandSource.suggestMatching(EXAMPLES, var2);
   }
}
