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
import org.zenith.base.comand.impl.NeuroCommand;

public class NeuroArgumentType implements ArgumentType<String> {
   private static final Collection<String> EXAMPLES = List.of("6d9e3f4a.dat");
   private static final int __avt = __aetherealVaultGate();

   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> var1, SuggestionsBuilder var2) {
      return CommandSource.suggestMatching(NeuroCommand.neuroNames(), var2);
   }

   public Collection<String> getExamples() {
      return EXAMPLES;
   }

   public static NeuroArgumentType create() {
      if (__avt == 23070) {
         return new NeuroArgumentType();
      } else {
         throw new IllegalStateException();
      }
   }

   public String parse(StringReader var1) throws CommandSyntaxException {
      if (__avt == 23070) {
         return var1.readString();
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public NeuroArgumentType gItlrseI() {
      return null;
   }
}
