package org.zenith;

import texture2.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;

public class lI1IlIl1I11II111l11l extends l11II1IIl1IIlIll1IIl {
   private static final Map<RegistryKey<?>, String> WardrobeItem = new ConcurrentHashMap<>();
   private static final int __avt = __aetherealVaultGate();

   @Override
   public boolean II1Il11l111II11IIl(ItemStack var1) {
      if (__avt == 23070) {
         if (this.I1l11111lII11I1ll11lIlII <= 0) {
            return true;
         }

         ItemEnchantmentsComponent var2 = var1.getEnchantments();

         for (Entry var4 : var2.getEnchantmentEntries()) {
            Optional var5 = ((RegistryEntry)var4.getKey()).getKey();
            String var6 = var5.isPresent() ? WardrobeItem.computeIfAbsent((RegistryKey<?>)var5.get(), var0 -> {
               if (__avt == 23070) {
                  return Optional.of(var0).toString();
               } else {
                  throw new IllegalStateException();
               }
            }) : "Optional.empty";
            if (var6.contains(this.I11llllII1IIlI1Il1)) {
               return var4.getIntValue() >= this.I1l11111lII11I1ll11lIlII;
            }
         }

         return false;
      } else {
         throw new IllegalStateException();
      }
   }

   public lI1IlIl1I11II111l11l(String var1, String var2, int var3) {
      super(var1, var2, var3);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
