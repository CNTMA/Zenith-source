package org.zenith;

import java.util.Optional;
import net.minecraft.client.MinecraftClient;
import net.minecraft.resource.DefaultResourcePack;
import net.minecraft.resource.Resource;
import net.minecraft.resource.ResourceManager;
import net.minecraft.resource.ResourcePack;
import net.minecraft.util.Identifier;

public final class lI11llll1I11II1 {
   public static final int HN = 256;
   public static final int HO = 1024;
   private static final String[] HP = new String[]{
      "position_color",
      "position_tex",
      "position_tex_color",
      "rendertype_text",
      "rendertype_text_background",
      "rendertype_text_background_see_through",
      "rendertype_text_intensity",
      "rendertype_text_intensity_see_through",
      "rendertype_text_see_through",
      "rendertype_item_entity_translucent_cull"
   };
   private static final int __avt = __aetherealVaultGate();

   private static boolean II1Il11l111II11IIl(ResourceManager var0, DefaultResourcePack var1, String var2) {
      Optional var3 = var0.getResource(Identifier.ofVanilla("shaders/core/" + var2));
      if (var3.isEmpty()) {
         return false;
      }

      ResourcePack var4 = ((Resource)var3.get()).getPack();
      return var4 != null && var4 != var1;
   }

   private static boolean IIIIIIlI1lI() {
      if (__avt == 23070) {
         try {
            MinecraftClient var0 = MinecraftClient.getInstance();
            if (var0 == null) {
               return true;
            }

            ResourceManager var1 = var0.getResourceManager();
            DefaultResourcePack var2 = var0.getDefaultResourcePack();
            if (var1 != null && var2 != null) {
               for (String var6 : HP) {
                  if (II1Il11l111II11IIl(var1, var2, var6 + ".vsh") || II1Il11l111II11IIl(var1, var2, var6 + ".fsh")) {
                     return true;
                  }
               }

               return false;
            } else {
               return true;
            }
         } catch (Throwable var7) {
            return true;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public static int lIllII11ll111I1lII1III11IIIlIl() {
      if (__avt == 23070) {
         if (!I11IlIIlI11l111lIIlIl1lIl.Ix) {
            return 256;
         } else {
            return IIIIIIlI1lI() ? 256 : 1024;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private lI11llll1I11II1() {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
