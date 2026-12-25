package com.altsmod.mixin;

import com.mojang.authlib.minecraft.UserApiService;
import java.net.Proxy;
import net.minecraft.class_310;
import net.minecraft.class_320;
import net.minecraft.class_7497;
import net.minecraft.class_7574;
import net.minecraft.class_7853;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(class_310.class)
public interface MinecraftClientAccessor {
   @Mutable
   @Accessor("field_1726")
   void setSession(class_320 var1);

   @Accessor("field_1739")
   Proxy getNetworkProxy();

   @Mutable
   @Accessor("field_62106")
   void setApiServices(class_7497 var1);

   @Mutable
   @Accessor("field_26902")
   void setUserApiService(UserApiService var1);

   @Mutable
   @Accessor("field_39068")
   void setProfileKeys(class_7853 var1);

   @Mutable
   @Accessor("field_39492")
   void setAbuseReportContext(class_7574 var1);
}
