package org.zenith.base.comand.impl.args;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;
import net.minecraft.command.CommandSource;
import net.minecraft.text.Text;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.Module;

public class ModuleArgumentType implements ArgumentType<Module> {
   private static final Collection<String> EXAMPLES = II1Il11l111II11IIl.l1I1IlllIlI()
      .l1IIl11lI()
      .l111lll1lIlIIIIll1Il1IlIl1()
      .stream()
      .map(Module::getName)
      .limit(5L)
      .toList();
   private static final int __avt = __aetherealVaultGate();

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public ModuleArgumentType parse() {
      return null;
   }

   public static ModuleArgumentType create() {
      if (__avt == 23070) {
         return new ModuleArgumentType();
      } else {
         throw new IllegalStateException();
      }
   }

   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> var1, SuggestionsBuilder var2) {
      return CommandSource.suggestMatching(
         II1Il11l111II11IIl.l1I1IlllIlI().l1IIl11lI().l111lll1lIlIIIIll1Il1IlIl1().stream().map(Module::getName), var2
      );
   }

   public Collection<String> getExamples() {
      return EXAMPLES;
   }

   public Module parse(StringReader var1) throws CommandSyntaxException {
      if (__avt == 23070) {
         Module var2 = II1Il11l111II11IIl.l1I1IlllIlI().l1IIl11lI().l1lI1IIlI1lI1l11I11IlII111(var1.readString());
         if (var2 == null) {
            throw new DynamicCommandExceptionType(var0 -> Text.literal(var0.toString() + " не существует.")).create(var1.readString());
         } else {
            return var2;
         }
      } else {
         throw new IllegalStateException();
      }
   }
}
