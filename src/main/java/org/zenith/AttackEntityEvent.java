package org.zenith;

import lombok.Generated;
import net.minecraft.entity.Entity;

public final class AttackEntityEvent extends CancellableEvent {
   private final Entity Illllll1lIllIIIII11I1l;
   private final AttackEntityEvent.II1Il11l111II11IIl II1l1lIlIll1l111IIlIIII1l1I;
   private static final int __avt = 23070;

   @Generated
   public Entity I1l1lII1ll11II1lll11l1l1I() {
      if (__avt == 23070) {
         return this.Illllll1lIllIIIII11I1l;
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Generated
   public AttackEntityEvent(Entity var1, AttackEntityEvent.II1Il11l111II11IIl var2) {
      this.Illllll1lIllIIIII11I1l = var1;
      this.II1l1lIlIll1l111IIlIIII1l1I = var2;
   }

   @Generated
   public AttackEntityEvent.II1Il11l111II11IIl l1I1l11llIIlIIl111l1lllI1I() {
      if (__avt == 23070) {
         return this.II1l1lIlIll1l111IIlIIII1l1I;
      } else {
         throw new IllegalStateException();
      }
   }

   public enum II1Il11l111II11IIl {
      llII1111IIl1lIl1,
      I1l111l1ll11lIl1lIl;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
