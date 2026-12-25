package org.zenith;

import java.util.Comparator;
import java.util.concurrent.PriorityBlockingQueue;
import net.minecraft.client.MinecraftClient;

public class Ill11II1IlIl1lIIlI1IlIIl<ratioSetting> {
   private int l1II1lI1I1lI1lIII1l1lI1 = 0;
   private final PriorityBlockingQueue<Ill11II1IlIl1lIIlI1IlIIl.II1Il11l111II11IIl<ratioSetting>> I1lIIl11IIl1II1I1lI1l1ll = new PriorityBlockingQueue<>(
      11, Comparator.comparingInt(var0 -> -var0.ll1lIll1II1I11l1lI)
   );
   private static final int __avt = 23070;

   public void II1Il11l111II11IIl(Ill11II1IlIl1lIIlI1IlIIl.II1Il11l111II11IIl<ratioSetting> var1) {
      this.I1lIIl11IIl1II1I1lI1l1ll.removeIf(var1x -> var1x.lI1lI1lIll == var1.lI1lI1lIll);
      var1.I1IlII1l1l1lll = var1.I1IlII1l1l1lll + this.l1II1lI1I1lI1lIII1l1lI1;
      this.I1lIIl11IIl1II1I1lI1l1ll.add(var1);
   }

   public void clear() {
      this.I1lIIl11IIl1II1I1lI1l1ll.clear();
   }

   public void tick() {
      if (__avt == 23070) {
         this.FriendPreferences(1);
      } else {
         throw new IllegalStateException();
      }
   }

   public ratioSetting lI11I1IIlI1lll1I1l1() {
      Ill11II1IlIl1lIIlI1IlIIl.II1Il11l111II11IIl var1 = this.I1lIIl11IIl1II1I1lI1l1ll.peek();
      if (var1 == null) {
         return null;
      }

      if (MinecraftClient.getInstance().isOnThread()) {
         while (var1 != null && (var1.I1IlII1l1l1lll <= this.l1II1lI1I1lI1lIII1l1lI1 || !var1.lI1lI1lIll.isEnabled())) {
            this.I1lIIl11IIl1II1I1lI1l1ll.poll();
            var1 = this.I1lIIl11IIl1II1I1lI1l1ll.peek();
         }
      }

      return var1 != null ? var1.l11lIlIlI1111Il1Ill11l1lIll : null;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void FriendPreferences(int var1) {
      if (__avt == 23070) {
         this.l1II1lI1I1lI1lIII1l1lI1 += var1;
      } else {
         throw new IllegalStateException();
      }
   }

   public Ill11II1IlIl1lIIlI1IlIIl.II1Il11l111II11IIl<ratioSetting> lII111l111I1l1Ill1llI() {
      Ill11II1IlIl1lIIlI1IlIIl.II1Il11l111II11IIl var1 = this.I1lIIl11IIl1II1I1lI1l1ll.peek();
      if (var1 == null) {
         return null;
      }

      if (MinecraftClient.getInstance().isOnThread()) {
         while (var1 != null && (var1.I1IlII1l1l1lll <= this.l1II1lI1I1lI1lIII1l1lI1 || !var1.lI1lI1lIll.isEnabled())) {
            this.I1lIIl11IIl1II1I1lI1l1ll.poll();
            var1 = this.I1lIIl11IIl1II1I1lI1l1ll.peek();
         }
      }

      return var1;
   }

   public static class II1Il11l111II11IIl<ratioSetting> {
      public int I1IlII1l1l1lll;
      public final int ll1lIll1II1I11l1lI;
      public final Module lI1lI1lIll;
      public final ratioSetting l11lIlIlI1111Il1Ill11l1lIll;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }

      public II1Il11l111II11IIl(int var1, int var2, Module var3, ratioSetting var4) {
         this.I1IlII1l1l1lll = var1;
         this.ll1lIll1II1I11l1lI = var2;
         this.lI1lI1lIll = var3;
         this.l11lIlIlI1111Il1Ill11l1lIll = (ratioSetting)var4;
      }
   }
}
