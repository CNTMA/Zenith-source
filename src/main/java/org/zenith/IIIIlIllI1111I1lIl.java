package org.zenith;

import com.google.gson.reflect.TypeToken;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentHashMap.KeySetView;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;

public class IIIIlIllI1111I1lIl extends I1lllIIlIlll<String> {
   private static final int __avt = 23070;

   public IIIIlIllI1111I1lIl() {
      super("friends.json", "", (new TypeToken<Set<String>>() {
         private static final int __avt = 0;

         private static int __aetherealVaultGate() {
            return 0;
         }
      }).getType(), ConcurrentHashMap::newKeySet);
      KeySetView var1 = ConcurrentHashMap.newKeySet();
      var1.addAll(this.items);
      this.items = var1;
   }

   public boolean l1I1IlllIlI(Entity var1) {
      if (__avt == 23070) {
         return var1 instanceof PlayerEntity var2 ? this.l1l1I1I1II1Il1l1lI(var2.getGameProfile().name()) : false;
      } else {
         throw new IllegalStateException();
      }
   }

   public boolean IIl1111llIIIl1lII1lIlI(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         II1Il11l111II11IIl var2 = II1Il11l111II11IIl.l1I1IlllIlI();
         CloudManager var3 = var2 == null ? null : var2.FriendPreferences();
         if (var3 != null && var3.RenderScreenEvent()) {
            for (I1lIl1lIIl1l111lllIlIIlIIlI1 var5 : var3.state().l111lIIIIIll11lI1l1lI1llIII()) {
               if (var1.equalsIgnoreCase(var5.CosmeticsCatalog())) {
                  return true;
               }
            }

            return false;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public void llI11Il1II1ll1I1IIIII11(String var1) {
      this.getItems().remove(var1);
   }

   public boolean l1l1I1I1II1Il1l1lI(String var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return this.getItems().contains(var1) || this.IIl1111llIIIl1lII1lIlI(var1);
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
