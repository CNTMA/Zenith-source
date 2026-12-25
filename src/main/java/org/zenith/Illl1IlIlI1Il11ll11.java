package org.zenith;

import com.darkmagician6.eventapi.events.callables.EventCancellable;
import lombok.Generated;
import net.minecraft.screen.slot.SlotActionType;

public class Illl1IlIlI1Il11ll11 extends EventCancellable {
   private int l1lllI1II1lll1;
   private int l1I1I1l1ll1lI1l11IlIllllIIll;
   private int lI111II1Il11l1IIIllI11I1lll11;
   private SlotActionType I1IlIIl1lll1IlIlI;
   private static final int __avt = 23070;

   @Generated
   public void ItemFilter(int var1) {
      this.l1lllI1II1lll1 = var1;
   }

   @Generated
   public void II1Il11l111II11IIl(SlotActionType var1) {
      this.I1IlIIl1lll1IlIlI = var1;
   }

   @Generated
   public SlotActionType I111IIl1I111IIII() {
      return this.I1IlIIl1lll1IlIlI;
   }

   @Generated
   public int IIIl1lllllIl1lIIIlI1lI() {
      if (__avt == 23070) {
         return this.l1I1I1l1ll1lI1l11IlIllllIIll;
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Generated
   public void IlIlII1l1lI1I1l1III1llllI1111(int var1) {
      this.lI111II1Il11l1IIIllI11I1lll11 = var1;
   }

   @Generated
   public void Illll1l1l1Il(int var1) {
      this.l1I1I1l1ll1lI1l11IlIllllIIll = var1;
   }

   @Generated
   public int llIIlIllI1llI1l1() {
      if (__avt == 23070) {
         return this.l1lllI1II1lll1;
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public Illl1IlIlI1Il11ll11(int var1, int var2, int var3, SlotActionType var4) {
      this.l1lllI1II1lll1 = var1;
      this.l1I1I1l1ll1lI1l11IlIllllIIll = var2;
      this.lI111II1Il11l1IIIllI11I1lll11 = var3;
      this.I1IlIIl1lll1IlIlI = var4;
   }

   @Generated
   public int l11I1I11I1() {
      return this.lI111II1Il11l1IIIllI11I1lll11;
   }
}
