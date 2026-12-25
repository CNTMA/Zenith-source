package dev.firstdark.rpc.handlers;

import dev.firstdark.rpc.enums.ErrorCode;
import dev.firstdark.rpc.models.DiscordJoinRequest;
import dev.firstdark.rpc.models.User;
import org.jetbrains.annotations.Nullable;

public interface DiscordEventHandler {
   void ready(User var1);

   void disconnected(ErrorCode var1, @Nullable String var2);

   void errored(ErrorCode var1, @Nullable String var2);

   void joinGame(String var1);

   void spectateGame(String var1);

   void joinRequest(DiscordJoinRequest var1);
}
