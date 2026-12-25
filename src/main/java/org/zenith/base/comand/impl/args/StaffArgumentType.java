package org.zenith.base.comand.impl.args;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import net.minecraft.command.CommandSource;
import net.minecraft.text.Text;
import org.zenith.II1Il11l111II11IIl;

public class StaffArgumentType implements ArgumentType<String> {
   private static final List<String> EXAMPLES = II1Il11l111II11IIl.l1I1IlllIlI().l11IllI1I11().getItems().stream().limit(5L).toList();
   private static final int __avt = __aetherealVaultGate();

   static CompletableFuture d1llpsIb(CommandContext var0, SuggestionsBuilder var1) {
      return null;
   }

   public Collection<String> getExamples() {
      return EXAMPLES;
   }

   public static StaffArgumentType create() {
      if (__avt == 23070) {
         return new StaffArgumentType();
      } else {
         throw new IllegalStateException();
      }
   }

   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> var1, SuggestionsBuilder var2) {
      return CommandSource.suggestMatching(II1Il11l111II11IIl.l1I1IlllIlI().l11IllI1I11().getItems(), var2);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public String parse(StringReader var1) throws CommandSyntaxException {
      if (__avt == 23070) {
         String var2 = var1.readString();
         if (!II1Il11l111II11IIl.l1I1IlllIlI().l11IllI1I11().IIIl1l1l1lI11II(var2)) {
            throw new DynamicCommandExceptionType(var1x -> Text.literal("Нету в стафе " + var2)).create(var2);
         } else {
            return var2;
         }
      } else {
         throw new IllegalStateException();
      }
   }
}
