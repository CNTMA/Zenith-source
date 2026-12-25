package dev.firstdark.rpc.models;

import com.google.gson.annotations.SerializedName;

public class User {
   private String userId;
   private String username;
   @Deprecated
   private String discriminator;
   @SerializedName("global_name")
   private String globalName;
   private String avatar;

   public User(String var1, String var2, String var3, String var4, String var5) {
      this.userId = var1;
      this.username = var2;
      this.discriminator = var3;
      this.globalName = var4;
      this.avatar = var5;
   }

   public User() {
   }

   public String getUserId() {
      return this.userId;
   }

   public String getUsername() {
      return this.username;
   }

   @Deprecated
   public String getDiscriminator() {
      return this.discriminator;
   }

   public String getGlobalName() {
      return this.globalName;
   }

   public String getAvatar() {
      return this.avatar;
   }
}
