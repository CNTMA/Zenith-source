package org.zenith;

import com.google.gson.JsonObject;
import lombok.Generated;

public class I111I1III11111IIIlIllll11ll extends Setting {
   private final ll1111llIII1IIIlll111II1I11 canvas = new ll1111llIII1IIIlll111II1I11();
   private static final int __avt = 23070;

   @Generated
   public ll1111llIII1IIIlll111II1I11 ll1I111l1l1lIllllIlI1l1() {
      return this.canvas;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Override
   public void load(JsonObject var1) {
      if (__avt == 23070) {
         if (var1.has(this.key)) {
            this.canvas.Il1Il1llIIl1lIlII11l11ll(var1.get(this.key).getAsString());
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public I111I1III11111IIIlIllll11ll(String var1) {
      super(var1, "");
   }

   @Override
   public void safe(JsonObject var1) {
      if (__avt == 23070) {
         var1.addProperty(this.key, this.canvas.II1lI1l111l1lII());
      } else {
         throw new IllegalStateException();
      }
   }
}
