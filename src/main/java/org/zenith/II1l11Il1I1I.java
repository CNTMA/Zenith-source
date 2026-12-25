package org.zenith;

import com.darkmagician6.eventapi.events.Event;
import lombok.Generated;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;

public class II1l11Il1I1I implements Event {
   private AbstractClientPlayerEntity ll11lII1;
   private ItemStack l111ll1I11ll1ll1IlIllI;
   private Hand IIl1I1111ll11111III11Il1I;
   private static final int __avt = 23070;

   @Generated
   public AbstractClientPlayerEntity II1111llIIl1() {
      if (__avt == 23070) {
         return this.ll11lII1;
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public Hand IIlII11lll11I1IlllIlll1I11l11l() {
      return this.IIl1I1111ll11111III11Il1I;
   }

   @Generated
   public ItemStack l11Il1I1lI11l() {
      if (__avt == 23070) {
         return this.l111ll1I11ll1ll1IlIllI;
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Generated
   public void II1Il11l111II11IIl(Hand var1) {
      this.IIl1I1111ll11111III11Il1I = var1;
   }

   @Generated
   public void II1Il11l111II11IIl(AbstractClientPlayerEntity var1) {
      this.ll11lII1 = var1;
   }

   @Generated
   public void lIIl11l111lIIl1ll(ItemStack var1) {
      this.l111ll1I11ll1ll1IlIllI = var1;
   }

   @Generated
   public II1l11Il1I1I(AbstractClientPlayerEntity var1, ItemStack var2, Hand var3) {
      this.ll11lII1 = var1;
      this.l111ll1I11ll1ll1IlIllI = var2;
      this.IIl1I1111ll11111III11Il1I = var3;
   }
}
