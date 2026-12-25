package org.zenith;

import com.google.common.reflect.TypeToken;
import java.util.HashSet;
import java.util.Set;

public class l11I11IIlIlI extends I1lllIIlIlll<String> {
   private static final int __avt = 23070;

   public l11I11IIlIlI() {
      super("staffName.json", "", (new TypeToken<Set<String>>() {
         private static final int __avt = 0;

         private static int __aetherealVaultGate() {
            return 0;
         }
      }).getType(), HashSet::new);
   }

   public boolean IIIl1l1l1lI11II(String var1) {
      if (__avt == 23070) {
         return this.getItems().contains(var1);
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
