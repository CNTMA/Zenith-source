package com.viaversion.viafabricplus.save.impl;

import com.google.gson.JsonObject;
import com.viaversion.viafabricplus.ViaFabricPlusImpl;
import com.viaversion.viafabricplus.save.AbstractSave;
import de.florianreuth.classic4j.model.classicube.account.CCAccount;
import net.raphimc.minecraftauth.MinecraftAuth;
import net.raphimc.minecraftauth.bedrock.BedrockAuthManager;
import net.raphimc.minecraftauth.util.MinecraftAuth4To5Migrator;

public final class AccountsSave extends AbstractSave {
   private BedrockAuthManager bedrockAccount;
   private CCAccount classicubeAccount;

   public AccountsSave() {
      super("accounts");
   }

   @Override
   public void write(JsonObject object) {
      if (this.bedrockAccount != null) {
         object.add("bedrockV3", BedrockAuthManager.toJson(this.bedrockAccount));
      }

      if (this.classicubeAccount != null) {
         object.add("classicube", this.classicubeAccount.asJson());
      }
   }

   @Override
   public void read(JsonObject object) {
      this.handleAccount("bedrockV2", object, account -> {
         JsonObject newAccount = MinecraftAuth4To5Migrator.migrateBedrockSave(account);
         this.bedrockAccount = BedrockAuthManager.fromJson(MinecraftAuth.createHttpClient(), "1.26.30", newAccount);
         this.bedrockAccount.getMinecraftMultiplayerToken().refreshIfExpired();
      });
      this.handleAccount(
         "bedrockV3", object, account -> this.bedrockAccount = BedrockAuthManager.fromJson(MinecraftAuth.createHttpClient(), "1.26.30", account)
      );
      this.handleAccount("classicube", object, account -> this.classicubeAccount = CCAccount.fromJson(account));
   }

   private void handleAccount(String name, JsonObject object, AccountsSave.AccountConsumer output) {
      if (object.has(name)) {
         try {
            output.accept(object.get(name).getAsJsonObject());
         } catch (Exception e) {
            ViaFabricPlusImpl.INSTANCE.getLogger().error("Failed to read {} account!", name, e);
         }
      }
   }

   public BedrockAuthManager getBedrockAccount() {
      return this.bedrockAccount;
   }

   public void setBedrockAccount(BedrockAuthManager bedrockAccount) {
      this.bedrockAccount = bedrockAccount;
   }

   public CCAccount getClassicubeAccount() {
      return this.classicubeAccount;
   }

   public void setClassicubeAccount(CCAccount classicubeAccount) {
      this.classicubeAccount = classicubeAccount;
   }

   @FunctionalInterface
   interface AccountConsumer {
      void accept(JsonObject var1) throws Exception;
   }
}
