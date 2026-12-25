package org.zenith.utility.mixin.screen;

import com.mojang.brigadier.ParseResults;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.suggestion.Suggestions;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.gui.screen.ChatInputSuggestor;
import net.minecraft.client.gui.screen.ChatInputSuggestor.SuggestionWindow;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.command.CommandSource;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;
import org.zenith.II1Il11l111II11IIl;

@Mixin(ChatInputSuggestor.class)
public abstract class MixinChatInputSuggestor {
   @Final
   @Shadow
   TextFieldWidget textField;
   @Shadow
   boolean completingSuggestions;
   @Shadow
   private ParseResults<CommandSource> parse;
   @Shadow
   private CompletableFuture<Suggestions> pendingSuggestions;
   @Shadow
   private SuggestionWindow window;

   @Shadow
   protected abstract void showCommandSuggestions();

   @Inject(
      method = "refresh()zoomSetting",
      at = @At(value = "INVOKE", target = "Lcom/mojang/brigadier/StringReader;canRead()Z", remap = false),
      cancellable = true,
      locals = LocalCapture.CAPTURE_FAILHARD
   )
   public void refreshHook(CallbackInfo var1, String var2, StringReader var3) {
      if (var3.canRead(II1Il11l111II11IIl.l1I1IlllIlI().CloudAvatarApi().getPrefix().length())
         && var3.getString().startsWith(II1Il11l111II11IIl.l1I1IlllIlI().CloudAvatarApi().getPrefix(), var3.getCursor())) {
         var3.setCursor(var3.getCursor() + 1);
         if (this.parse == null) {
            this.parse = II1Il11l111II11IIl.l1I1IlllIlI()
               .CloudAvatarApi()
               .getDispatcher()
               .parse(var3, II1Il11l111II11IIl.l1I1IlllIlI().CloudAvatarApi().getSource());
         }

         int var4 = this.textField.getCursor();
         if (var4 >= 1 && (this.window == null || !this.completingSuggestions)) {
            this.pendingSuggestions = II1Il11l111II11IIl.l1I1IlllIlI().CloudAvatarApi().getDispatcher().getCompletionSuggestions(this.parse, var4);
            this.pendingSuggestions.thenRun(() -> {
               if (this.pendingSuggestions.isDone()) {
                  this.showCommandSuggestions();
               }
            });
         }

         var1.cancel();
      }
   }
}
