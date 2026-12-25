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
import org.zenith.II1Il11l111II11IIl;

public class CfgArgumentType implements ArgumentType<String> {
   private static final Collection<String> EXAMPLES = List.of("current_config");
   private static final int __avt = __aetherealVaultGate();

   public static CfgArgumentType create() {
      if (__avt == 23070) {
         return new CfgArgumentType();
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> var1, SuggestionsBuilder var2) {
      return CommandSource.suggestMatching(II1Il11l111II11IIl.l1I1IlllIlI().lIIll1llIll11I11Il().IlIl1II1ll11(), var2);
   }

   public String parse(StringReader var1) throws CommandSyntaxException {
      if (__avt == 23070) {
         return var1.readString();
      } else {
         throw new IllegalStateException();
      }
   }

   public Collection<String> getExamples() {
      return EXAMPLES;
   }
}
