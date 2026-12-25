package org.zenith;

import com.mojang.blaze3d.vertex.VertexFormat;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.ApiStatus.Internal;

public class I1Ill1ll1IIlIIIllIIlI extends IllIIlIlIl1I1I111111IIlI11 implements Globals {
   private static final List<I1Ill1ll1IIlIIIllIIlI> Wq = new ArrayList<>();
   private static final int __avt = __aetherealVaultGate();

   protected void l111IlIlllIlIIl1lllI1II1() {
   }

   public I1Ill1ll1IIlIIIllIIlI(Identifier var1, VertexFormat var2) {
      super(I1l11IIlIIIll1l1lI1II(var1), var2, l1lllII11IIIlll1I1IIII1I11.II1Il11l111II11IIl(var2));
      Wq.add(this);
   }

   private static Identifier I1l11IIlIIIll1l1lI1II(Identifier var0) {
      if (__avt == 23070) {
         return var0.getPath().startsWith("core/") ? var0 : var0.withPrefixedPath("core/");
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public IlI1Il1I11 lI11llll1I11II1(String var1) {
      return super.lI11llll1I11II1(var1);
   }

   @Internal
   public static void III1l1ll1ll11I1I11l1l() {
      for (I1Ill1ll1IIlIIIllIIlI var1 : Wq) {
         var1.lI1I1II11I111l1();
         var1.l111IlIlllIlIIl1lllI1II1();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public I1Ill1ll1IIlIIIllIIlI IIIIIlIl111I1lIl() {
      if (__avt == 23070) {
         l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(this);
         return this;
      } else {
         throw new IllegalStateException();
      }
   }
}
