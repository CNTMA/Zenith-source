package com.altsmod.auth;

import com.altsmod.mixin.MinecraftClientAccessor;
import com.mojang.authlib.Environment;
import com.mojang.authlib.minecraft.UserApiService;
import com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService;
import net.minecraft.class_310;
import net.minecraft.class_320;
import net.minecraft.class_7497;
import net.minecraft.class_7569;
import net.minecraft.class_7574;
import net.minecraft.class_7853;

public final class SessionHelper {
   private static final Environment MOJANG_PROD = new Environment(
      "https://sessionserver.mojang.com", "https://api.minecraftservices.com", "https://api.mojang.com", "PROD"
   );

   private SessionHelper() {
   }

   public static void applySession(class_310 mc, class_320 session) {
      MinecraftClientAccessor mca = (MinecraftClientAccessor)mc;
      mca.setSession(session);

      try {
         YggdrasilAuthenticationService authService = new YggdrasilAuthenticationService(mca.getNetworkProxy(), MOJANG_PROD);

         try {
            class_7497 apiServices = class_7497.method_44143(authService, mc.field_1697);
            mca.setApiServices(apiServices);
            System.out.println("[AltsMod] Updated ApiServices to Mojang PROD environment.");
         } catch (Throwable t) {
            System.err.println("[AltsMod] Failed to update ApiServices: " + t.getMessage());
            t.printStackTrace();
         }

         UserApiService apiService = UserApiService.OFFLINE;

         try {
            if (session.method_1674() != null && !session.method_1674().isBlank()) {
               apiService = authService.createUserApiService(session.method_1674());
               System.out.println("[AltsMod] UserApiService created with access token.");
            }
         } catch (Throwable var8) {
         }

         mca.setUserApiService(apiService);

         try {
            mca.setProfileKeys(class_7853.method_46532(apiService, session, mc.field_1697.toPath()));
         } catch (Throwable var7) {
         }

         try {
            mca.setAbuseReportContext(class_7574.method_44599(class_7569.method_44586(), apiService));
         } catch (Throwable var6) {
         }
      } catch (Throwable t) {
         System.err.println("[AltsMod] Error in applySession: " + t.getMessage());
         t.printStackTrace();
      }
   }
}
