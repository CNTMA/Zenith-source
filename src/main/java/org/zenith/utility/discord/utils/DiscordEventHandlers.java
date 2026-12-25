package org.zenith.utility.discord.utils;

import com.sun.jna.Structure;
import java.util.Arrays;
import java.util.List;
import org.zenith.utility.discord.callbacks.DisconnectedCallback;
import org.zenith.utility.discord.callbacks.ErroredCallback;
import org.zenith.utility.discord.callbacks.JoinGameCallback;
import org.zenith.utility.discord.callbacks.JoinRequestCallback;
import org.zenith.utility.discord.callbacks.ReadyCallback;
import org.zenith.utility.discord.callbacks.SpectateGameCallback;

public class DiscordEventHandlers extends Structure {
   public DisconnectedCallback disconnected;
   public JoinRequestCallback joinRequest;
   public SpectateGameCallback spectateGame;
   public ReadyCallback ready;
   public ErroredCallback errored;
   public JoinGameCallback joinGame;
   private static final int __avt = 23070;

   protected List<String> getFieldOrder() {
      if (__avt == 23070) {
         return Arrays.asList("ready", "disconnected", "errored", "joinGame", "spectateGame", "joinRequest");
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static class Builder {
      private final DiscordEventHandlers handlers = new DiscordEventHandlers();
      private static final int __avt = 23070;

      public DiscordEventHandlers.Builder ready(ReadyCallback var1) {
         this.handlers.ready = var1;
         return this;
      }

      public DiscordEventHandlers.Builder disconnected(DisconnectedCallback var1) {
         if (__avt == 23070) {
            this.handlers.disconnected = var1;
            return this;
         } else {
            throw new IllegalStateException();
         }
      }

      public DiscordEventHandlers.Builder spectateGame(SpectateGameCallback var1) {
         this.handlers.spectateGame = var1;
         return this;
      }

      public DiscordEventHandlers.Builder joinGame(JoinGameCallback var1) {
         this.handlers.joinGame = var1;
         return this;
      }

      public DiscordEventHandlers.Builder errored(ErroredCallback var1) {
         this.handlers.errored = var1;
         return this;
      }

      public DiscordEventHandlers build() {
         if (__avt == 23070) {
            return this.handlers;
         } else {
            throw new IllegalStateException();
         }
      }

      public DiscordEventHandlers.Builder joinRequest(JoinRequestCallback var1) {
         this.handlers.joinRequest = var1;
         return this;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
