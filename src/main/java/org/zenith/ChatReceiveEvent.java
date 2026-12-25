package org.zenith;

import lombok.Generated;
import net.minecraft.text.Text;

public class ChatReceiveEvent extends CancellableEvent {
   private Text IIllIlIl11Il1I1Il11l1I1l111lI1;
   private boolean II1IIII11lI11;
   private boolean hidden;
   private static final int __avt = 23070;

   @Generated
   public Text I1I1111111I1l1lIll11() {
      return this.IIllIlIl11Il1I1Il11l1I1l111lI1;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Generated
   public boolean isHidden() {
      return this.hidden;
   }

   @Override
   public void cancel() {
      super.cancel();
      this.hidden = true;
   }

   public ChatReceiveEvent(Text var1) {
      this.IIllIlIl11Il1I1Il11l1I1l111lI1 = var1;
   }

   public boolean lIllll1IlllI1ll1ll() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return this.II1IIII11lI11 && !this.hidden;
      }
   }

   @Override
   public void setCancelled(boolean var1) {
      super.setCancelled(var1);
      this.hidden = var1;
   }

   public void II1Il11l111II11IIl(Text var1) {
      if (__avt == 23070) {
         this.II1IIII11lI11 = true;
         this.IIllIlIl11Il1I1Il11l1I1l111lI1 = var1;
         super.cancel();
      } else {
         throw new IllegalStateException();
      }
   }
}
