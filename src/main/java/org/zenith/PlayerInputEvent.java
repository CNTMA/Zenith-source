package org.zenith;

import lombok.Generated;
import net.minecraft.util.PlayerInput;

public class PlayerInputEvent extends CancellableEvent {
   private PlayerInput II1lIIll1I1ll1lI;
   private static final int __avt = 23070;

   public void l1lll11l1l(boolean var1) {
      if (__avt == 23070) {
         this.II1lIIll1I1ll1lI = new PlayerInput(
            this.II1lIIll1I1ll1lI.forward(),
            this.II1lIIll1I1ll1lI.backward(),
            this.II1lIIll1I1ll1lI.left(),
            this.II1lIIll1I1ll1lI.right(),
            this.II1lIIll1I1ll1lI.jump(),
            this.II1lIIll1I1ll1lI.sneak(),
            var1
         );
      } else {
         throw new IllegalStateException();
      }
   }

   public void MojangApi(boolean var1) {
      this.II1lIIll1I1ll1lI = new PlayerInput(
         this.II1lIIll1I1ll1lI.forward(),
         this.II1lIIll1I1ll1lI.backward(),
         this.II1lIIll1I1ll1lI.left(),
         var1,
         this.II1lIIll1I1ll1lI.jump(),
         this.II1lIIll1I1ll1lI.sneak(),
         this.II1lIIll1I1ll1lI.sprint()
      );
   }

   public void IllIIll11lIIll1lIl111() {
      this.II1lIIll1I1ll1lI = new PlayerInput(false, false, false, false, false, false, false);
   }

   @Generated
   public void II1Il11l111II11IIl(PlayerInput var1) {
      this.II1lIIll1I1ll1lI = var1;
   }

   private static boolean[] IIl1IlII1III1IIl1IIl(float var0) {
      if (var0 == 1.0F) {
         return new boolean[]{true, false};
      } else {
         return var0 == -1.0F ? new boolean[]{false, true} : new boolean[]{false, false};
      }
   }

   @Generated
   public PlayerInput Il1l11I1I1Il1lIl1lI1l() {
      return this.II1lIIll1I1ll1lI;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void l1IIl11lI(boolean var1) {
      this.II1lIIll1I1ll1lI = new PlayerInput(
         this.II1lIIll1I1ll1lI.forward(),
         this.II1lIIll1I1ll1lI.backward(),
         this.II1lIIll1I1ll1lI.left(),
         this.II1lIIll1I1ll1lI.right(),
         var1,
         this.II1lIIll1I1ll1lI.sneak(),
         this.II1lIIll1I1ll1lI.sprint()
      );
   }

   public void I1lIIII1III1lIlIl1l(boolean var1) {
      this.II1lIIll1I1ll1lI = new PlayerInput(
         this.II1lIIll1I1ll1lI.forward(),
         this.II1lIIll1I1ll1lI.backward(),
         var1,
         this.II1lIIll1I1ll1lI.right(),
         this.II1lIIll1I1ll1lI.jump(),
         this.II1lIIll1I1ll1lI.sneak(),
         this.II1lIIll1I1ll1lI.sprint()
      );
   }

   public void lIIl11l111lIIl1ll(boolean var1) {
      this.II1lIIll1I1ll1lI = new PlayerInput(
         this.II1lIIll1I1ll1lI.forward(),
         this.II1lIIll1I1ll1lI.backward(),
         this.II1lIIll1I1ll1lI.left(),
         this.II1lIIll1I1ll1lI.right(),
         this.II1lIIll1I1ll1lI.jump(),
         var1,
         this.II1lIIll1I1ll1lI.sprint()
      );
   }

   public void Animation(boolean var1) {
      this.II1lIIll1I1ll1lI = new PlayerInput(
         this.II1lIIll1I1ll1lI.forward(),
         var1,
         this.II1lIIll1I1ll1lI.left(),
         this.II1lIIll1I1ll1lI.right(),
         this.II1lIIll1I1ll1lI.jump(),
         this.II1lIIll1I1ll1lI.sneak(),
         this.II1lIIll1I1ll1lI.sprint()
      );
   }

   @Generated
   public PlayerInputEvent(PlayerInput var1) {
      this.II1lIIll1I1ll1lI = var1;
   }

   public void l1I1IlllIlI(float var1, float var2) {
      boolean[] var3 = IIl1IlII1III1IIl1IIl(var1);
      boolean[] var4 = IIl1IlII1III1IIl1IIl(var2);
      this.II1lIIll1I1ll1lI = new PlayerInput(
         var3[0], var3[1], var4[0], var4[1], this.II1lIIll1I1ll1lI.jump(), this.II1lIIll1I1ll1lI.sneak(), this.II1lIIll1I1ll1lI.sprint()
      );
   }

   public void Il1l11I1I1Il1lIl1lI1l(boolean var1) {
   }

   public void IllI1l1l1(boolean var1) {
      if (__avt == 23070) {
         this.II1lIIll1I1ll1lI = new PlayerInput(
            var1,
            this.II1lIIll1I1ll1lI.backward(),
            this.II1lIIll1I1ll1lI.left(),
            this.II1lIIll1I1ll1lI.right(),
            this.II1lIIll1I1ll1lI.jump(),
            this.II1lIIll1I1ll1lI.sneak(),
            this.II1lIIll1I1ll1lI.sprint()
         );
      } else {
         throw new IllegalStateException();
      }
   }
}
