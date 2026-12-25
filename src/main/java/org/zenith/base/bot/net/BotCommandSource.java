/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.suggestion.Suggestions
 *  com.mojang.brigadier.suggestion.SuggestionsBuilder
 */
package org.zenith.base.bot.net;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.command.CommandSource;
import net.minecraft.command.permission.PermissionPredicate;
import net.minecraft.network.packet.c2s.play.RequestCommandCompletionsC2SPacket;
import net.minecraft.network.packet.s2c.play.ChatSuggestionsS2CPacket;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;
import org.zenith.base.bot.net.BotPlayHandler;

public final class BotCommandSource
implements CommandSource {
    private final BotPlayHandler handler;
    private int completionId = -1;
    @Nullable
    private CompletableFuture<Suggestions> pendingCommandCompletion;
    private final Set<String> chatSuggestions = new HashSet<String>();
    private static final int __avt = 23070;

    @Override
    public PermissionPredicate getPermissions() {
        return PermissionPredicate.ALL;
    }

    synchronized void onChatSuggestions(ChatSuggestionsS2CPacket.Action action, List<String> list) {
        switch (action) {
            case ADD: {
                this.chatSuggestions.addAll(list);
                break;
            }
            case REMOVE: {
                list.forEach(this.chatSuggestions::remove);
                break;
            }
            case SET: {
                this.chatSuggestions.clear();
                this.chatSuggestions.addAll(list);
            }
        }
    }

    public Stream method_30497() {
        return null;
    }

    @Override
    public synchronized Collection<String> getChatSuggestions() {
        if (__avt == 23070) {
            if (this.chatSuggestions.isEmpty()) {
                return this.getPlayerNames();
            }
            HashSet<String> hashSet = new HashSet<String>(this.getPlayerNames());
            hashSet.addAll(this.chatSuggestions);
            return hashSet;
        }
        throw new IllegalStateException();
    }

    @Override
    public Collection<String> getPlayerNames() {
        if (__avt == 23070) {
            ArrayList<String> arrayList = new ArrayList<String>();
            for (PlayerListEntry playerListEntry : this.handler.getPlayerList()) {
                arrayList.add(playerListEntry.getProfile().name());
            }
            return arrayList;
        }
        throw new IllegalStateException();
    }

    @Override
    public FeatureSet getEnabledFeatures() {
        return this.handler.getEnabledFeatures();
    }

    @Override
    public synchronized CompletableFuture<Suggestions> getCompletions(CommandContext<?> context) {
        if (this.pendingCommandCompletion != null) {
            this.pendingCommandCompletion.cancel(false);
        }
        CompletableFuture<Suggestions> completableFuture = new CompletableFuture<Suggestions>();
        this.pendingCommandCompletion = completableFuture;
        int n = ++this.completionId;
        this.handler.sendPacket(new RequestCommandCompletionsC2SPacket(n, context.getInput()));
        return completableFuture;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public Collection<String> getTeamNames() {
        Scoreboard scoreboard;
        Scoreboard scoreboard2 = scoreboard = this.handler.getScoreboard();
        synchronized (scoreboard2) {
            return List.copyOf(scoreboard.getTeamNames());
        }
    }

    synchronized void onCommandSuggestions(int n, Suggestions suggestions) {
        if (n == this.completionId && this.pendingCommandCompletion != null) {
            this.pendingCommandCompletion.complete(suggestions);
            this.pendingCommandCompletion = null;
            this.completionId = -1;
        }
    }

    @Override
    public Stream<Identifier> getSoundIds() {
        return Registries.SOUND_EVENT.getIds().stream();
    }

    private static int __aetherealVaultGate() {
        return 23070;
    }

    @Override
    public CompletableFuture<Suggestions> listIdSuggestions(RegistryKey<? extends Registry<?>> registryRef, CommandSource.SuggestedIdType suggestedIdType, SuggestionsBuilder builder, CommandContext<?> context) {
        return this.getRegistryManager().getOptional(registryRef).map(registry -> {
            this.suggestIdentifiers((RegistryWrapper<?>)registry, suggestedIdType, builder);
            return builder.buildFuture();
        }).orElseGet(() -> this.getCompletions(context));
    }

    @Override
    public Set<RegistryKey<World>> getWorldKeys() {
        return this.handler.getWorldKeys();
    }

    @Override
    public DynamicRegistryManager getRegistryManager() {
        return this.handler.getRegistryManager();
    }

    BotCommandSource(BotPlayHandler botPlayHandler) {
        this.handler = botPlayHandler;
    }
}

