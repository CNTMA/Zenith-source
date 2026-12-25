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
import java.util.stream.Stream;
import net.minecraft.command.CommandSource;
import org.zenith.Globals;
import org.zenith.client.modules.impl.misc.StreamerMode;

public class PlayerArgumentType implements ArgumentType<String>, Globals {
   private static final Collection<String> EXAMPLES = List.of("Steve", "Alex", "Bogdan");
   private final boolean displayedNames;
   private static final int __avt = __aetherealVaultGate();

   public static PlayerArgumentType create() {
      if (__avt == 23070) {
         return new PlayerArgumentType(false);
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public Collection<String> getExamples() {
      return EXAMPLES;
   }

   private PlayerArgumentType(boolean var1) {
      this.displayedNames = var1;
   }

   public String parse(StringReader var1) throws CommandSyntaxException {
      return var1.readUnquotedString();
   }

   public static PlayerArgumentType createDisplayed() {
      if (__avt == 23070) {
         return new PlayerArgumentType(true);
      } else {
         throw new IllegalStateException();
      }
   }

   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> var1, SuggestionsBuilder var2) {
      Stream var3 = GC.getNetworkHandler().getPlayerList().stream().map(var0 -> var0.getProfile().name());
      if (this.displayedNames && StreamerMode.IlIII1IIlIlll.llI1ll11II1l1() && GC.player != null) {
         String var4 = GC.player.getNameForScoreboard();
         var3 = var3.filter(var1x -> !var1x.equals(var4)).map(StreamerMode.IlIII1IIlIlll::ll1lI111IIIIIIIlIl11I11II);
      }

      return CommandSource.suggestMatching(var3, var2);
   }
}
