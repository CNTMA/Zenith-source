package org.zenith.base.comand.impl.args;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import net.minecraft.command.CommandSource;
import net.minecraft.text.Text;
import org.zenith.I1llIl11Il;

public class MacroArgumentType implements ArgumentType<String> {
   private static final Collection<String> EXAMPLES = List.of("b");
   private static final int __avt = __aetherealVaultGate();

   public Collection<String> getExamples() {
      return EXAMPLES;
   }

   public static MacroArgumentType create() {
      if (__avt == 23070) {
         return new MacroArgumentType();
      } else {
         throw new IllegalStateException();
      }
   }

   public String parse(StringReader var1) throws CommandSyntaxException {
      if (__avt == 23070) {
         String var2 = var1.readString();
         if (I1llIl11Il.I111llllI1I1lllI(var2) == -1) {
            throw new DynamicCommandExceptionType(var1x -> Text.literal("Нет такой клавиши " + var2)).create(var2);
         } else {
            return var2;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> var1, SuggestionsBuilder var2) {
      return CommandSource.suggestMatching(Arrays.stream(I1llIl11Il.values()).map(var0 -> var0.Qm), var2);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
