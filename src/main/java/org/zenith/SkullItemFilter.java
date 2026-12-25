package org.zenith;

import com.google.common.collect.ImmutableMultimap;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import com.mojang.authlib.properties.PropertyMap;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.util.Base64;
import java.util.Optional;
import java.util.UUID;
import net.minecraft.command.argument.ItemStackArgument;
import net.minecraft.component.ComponentChanges;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.ComponentChanges.Builder;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.component.type.ProfileComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;

public class SkullItemFilter extends ItemFilter {
   private final String l111lIIIIIll11lI1l1lI1llIII;
   private final String l1Ill111l1ll1IlllIl11;
   private static final int __avt = 23070;

   public SkullItemFilter(String var1, ItemFilter.II1Il11l111II11IIl var2, String var3) {
      this(var3, var1, var1, var2);
   }

   @Override
   public boolean IllI1l1l1(ItemStack var1) {
      if (__avt == 23070) {
         if (!super.IllI1l1l1(var1)) {
            return false;
         }

         ProfileComponent var2 = (ProfileComponent)var1.get(DataComponentTypes.PROFILE);
         if (var2 != null) {
            PropertyMap var3 = var2.getGameProfile().properties();
            if (var3 != null && var3.containsKey("textures")) {
               for (Property var5 : var3.get("textures")) {
                  if (this.l1Ill111l1ll1IlllIl11 != null) {
                     String var6 = this.lI1IlIl1I11II111l11l(var5.value());
                     if (var6 != null && var6.equals(this.l1Ill111l1ll1IlllIl11)) {
                        return true;
                     }
                  }

                  if (var5.value().contains(this.l111lIIIIIll11lI1l1lI1llIII)) {
                     return true;
                  }
               }
            }
         }

         NbtComponent var7 = (NbtComponent)var1.get(DataComponentTypes.CUSTOM_DATA);
         NbtCompound var8 = var7 != null ? var7.copyNbt() : null;
         if (var8 != null && var8.contains("SkullOwner")) {
            String var9 = var8.get("SkullOwner").toString();
            if (this.l1Ill111l1ll1IlllIl11 != null && var9.contains(this.l1Ill111l1ll1IlllIl11)) {
               return true;
            }

            if (var9.contains(this.l111lIIIIIll11lI1l1lI1llIII)) {
               return true;
            }
         }

         return false;
      } else {
         throw new IllegalStateException();
      }
   }

   private String lI1IlIl1I11II111l11l(String var1) {
      if (__avt == 23070) {
         try {
            String var2 = new String(Base64.getDecoder().decode(var1));
            int var3 = var2.indexOf("\"url\"");
            if (var3 != -1) {
               int var4 = var2.indexOf("\"", var3 + 5);
               if (var4 != -1) {
                  int var5 = var2.indexOf("\"", var4 + 1);
                  if (var5 != -1) {
                     return var2.substring(var4 + 1, var5);
                  }
               }
            }
         } catch (Exception var6) {
         }

         return null;
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public String I1II11IlIl1Il1II() {
      return this.l111lIIIIIll11lI1l1lI1llIII;
   }

   public SkullItemFilter(String var1, String var2, String var3, ItemFilter.II1Il11l111II11IIl var4) {
      super(Items.PLAYER_HEAD.getDefaultStack(), var2, var3, var4);
      this.l111lIIIIIll11lI1l1lI1llIII = var1;
      this.l1Ill111l1ll1IlllIl11 = this.lI1IlIl1I11II111l11l(var1);
      Builder var5 = ComponentChanges.builder();
      Optional var6 = Optional.of("");
      Optional var7 = Optional.of(UUID.randomUUID());
      ImmutableMultimap var8 = ImmutableMultimap.of("textures", new Property("textures", var1));
      PropertyMap var9 = new PropertyMap(var8);
      ProfileComponent var10 = ProfileComponent.ofStatic(new GameProfile(var7.orElse(UUID.randomUUID()), var6.orElse(""), var9));
      var5.add(DataComponentTypes.PROFILE, var10);
      ItemStackArgument var11 = new ItemStackArgument(this.WardrobeRepository.getRegistryEntry(), var5.build());

      try {
         this.WardrobeRepository = var11.createStack(1, false);
      } catch (CommandSyntaxException var13) {
      }
   }
}
