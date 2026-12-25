package org.zenith;

import lombok.Generated;
import net.minecraft.network.listener.PacketListener;
import net.minecraft.network.packet.Packet;

public class PacketEvent extends CancellableEvent {
   private final PacketEvent.II1Il11l111II11IIl Illl1ll1III;
   private Packet<?> llI1Il11;
   private PacketListener lIlI11Ill1IIlIIIIl111l1lIlI;
   private static final int __avt = 23070;

   @Generated
   public void II1Il11l111II11IIl(Packet<?> var1) {
      this.llI1Il11 = var1;
   }

   @Generated
   public Packet<?> lII11l1II11lllI111I1l1I1l1() {
      return this.llI1Il11;
   }

   @Generated
   public PacketListener l1IllI11l1lI1ll11I() {
      return this.lIlI11Ill1IIlIIIIl111l1lIlI;
   }

   @Generated
   public PacketEvent(PacketEvent.II1Il11l111II11IIl var1, Packet<?> var2, PacketListener var3) {
      this.Illl1ll1III = var1;
      this.llI1Il11 = var2;
      this.lIlI11Ill1IIlIIIIl111l1lIlI = var3;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Generated
   public PacketEvent.II1Il11l111II11IIl lIIIlllI11I1III1l1lIlIl() {
      return this.Illl1ll1III;
   }

   public boolean l1IlIl1lllllllI1l1() {
      if (__avt == 23070) {
         return this.lIIIlllI11I1III1l1lIlIl() == PacketEvent.II1Il11l111II11IIl.Ill1llI1IIl11I1;
      } else {
         throw new IllegalStateException();
      }
   }

   public boolean Ill1ll1I11l1lllIIl() {
      if (__avt == 23070) {
         return this.lIIIlllI11I1III1l1lIlIl() == PacketEvent.II1Il11l111II11IIl.lI111l1II111l1I;
      } else {
         throw new IllegalStateException();
      }
   }

   public PacketEvent(PacketEvent.II1Il11l111II11IIl var1, Packet<?> var2) {
      this(var1, var2, null);
   }

   @Generated
   public void II1Il11l111II11IIl(PacketListener var1) {
      this.lIlI11Ill1IIlIIIIl111l1lIlI = var1;
   }

   public enum II1Il11l111II11IIl {
      Ill1llI1IIl11I1,
      lI111l1II111l1I;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
