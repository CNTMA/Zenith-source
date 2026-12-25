package dev.firstdark.rpc.models;

public class DiscordJoinRequest {
   private final User user;

   public DiscordJoinRequest(User var1) {
      this.user = var1;
   }

   public User getUser() {
      return this.user;
   }
}
