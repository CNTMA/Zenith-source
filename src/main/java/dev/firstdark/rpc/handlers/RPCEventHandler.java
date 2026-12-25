package dev.firstdark.rpc.handlers;

import dev.firstdark.rpc.enums.ErrorCode;
import dev.firstdark.rpc.models.DiscordJoinRequest;
import dev.firstdark.rpc.models.User;
import org.jetbrains.annotations.Nullable;

public class RPCEventHandler implements DiscordEventHandler {
   @Override
   public void ready(User var1) {
   }

   @Override
   public void disconnected(ErrorCode var1, @Nullable String var2) {
   }

   @Override
   public void errored(ErrorCode var1, @Nullable String var2) {
   }

   @Override
   public void joinGame(String var1) {
   }

   @Override
   public void spectateGame(String var1) {
   }

   @Override
   public void joinRequest(DiscordJoinRequest var1) {
   }
}
