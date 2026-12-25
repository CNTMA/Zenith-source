package org.zenith;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;

public final class I1IIl1l1I {
   private final List<ll1I1l1ll111111lllI1lI> Id = new ArrayList<>();
   private static final int __avt = 23070;

   public boolean isEmpty() {
      if (__avt == 23070) {
         return this.Id.isEmpty();
      } else {
         throw new IllegalStateException();
      }
   }

   @Nullable
   public I1IIl1l1I.II1Il11l111II11IIl l1I1IlllIlI(TextureManager var1) {
      if (__avt == 23070) {
         ll1I1l1ll111111lllI1lI var2 = this.Id.isEmpty() ? null : this.Id.get(this.Id.size() - 1);
         if (var2 == null || var2.isFull()) {
            try {
               var2 = new ll1I1l1ll111111lllI1lI(var1);
            } catch (Throwable var6) {
               return null;
            }

            this.Id.add(var2);
         }

         int var3 = var2.lI1lIIll11IlI11lI1I();
         if (var3 < 0) {
            return null;
         }

         int var4 = var3 % 16 * 128;
         int var5 = var3 / 16 * 128;
         return new I1IIl1l1I.II1Il11l111II11IIl(var2, var4, var5);
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void IllI1l1l1(TextureManager var1) {
      for (ll1I1l1ll111111lllI1lI var3 : this.Id) {
         var3.II1Il11l111II11IIl(var1);
      }

      this.Id.clear();
   }

   public static final class II1Il11l111II11IIl {
      private final ll1I1l1ll111111lllI1lI Ie;
      private final int If;
      private final int Ig;
      private static final int __avt = 23070;

      public Identifier l1lIlI1Il1lII1IlI() {
         if (__avt == 23070) {
            return this.Ie.I1l1ll1II11llIlI1ll1lIl();
         } else {
            throw new IllegalStateException();
         }
      }

      public float l1lI1I1lll1lI1l1I1III1l11111() {
         if (__avt == 23070) {
            return this.If / 2048.0F;
         } else {
            throw new IllegalStateException();
         }
      }

      public ll1I1l1ll111111lllI1lI I1ll1IIl1I11lIlIll1I() {
         return this.Ie;
      }

      public float IIlIIllI111I11IIII11lIl() {
         return this.Ig / 2048.0F;
      }

      public II1Il11l111II11IIl(ll1I1l1ll111111lllI1lI var1, int var2, int var3) {
         this.Ie = var1;
         this.If = var2;
         this.Ig = var3;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public int I11IIll1l1I1I1Il1I1() {
         return this.Ig;
      }

      public int IlIl1lll1Il11I1Illll1IIl() {
         return this.If;
      }
   }
}
