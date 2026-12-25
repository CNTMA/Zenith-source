package org.zenith;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import org.zenith.utility.render.display.base.CustomDrawContext;

public class lIllIlIIlIlIl1I extends l1IIl1III {
   private final Map<String, lIllIlIIlIlIl1I.II1Il11l111II11IIl> lIlllIlII11l11IllIl = new LinkedHashMap<>();
   private final Set<String> llIIllllll1II1I11ll = new HashSet<>();
   private static final int __avt = 23070;

   private static String II1Il11l111II11IIl(IIIlII11IIlIllllI11IIlIll1ll var0) {
      if (__avt == 23070) {
         return var0.l1111IIlI1llI11l1().name() + "|" + var0.IlllIIlI1111lII1I1lI() + "|" + var0.getMessage();
      } else {
         throw new IllegalStateException();
      }
   }

   public lIllIlIIlIlIl1I(String var1, float var2, float var3, float var4, float var5, float var6, float var7, ll1lIl1II1IIl1l.II1Il11l111II11IIl var8) {
      super(var1, var2, var3, var4, var5, var6, var7, var8, "L", "Events");
   }

   @Override
   public void l1IIl11lI(CustomDrawContext var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      this.llIIllllll1II1I11ll.clear();

      for (IIIlII11IIlIllllI11IIlIll1ll var3 : org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().SkullItemFilter().ll1IIIl1IIlI1I11IlII1Il1II()) {
         String var4 = II1Il11l111II11IIl(var3);
         this.llIIllllll1II1I11ll.add(var4);
         this.lIlllIlII11l11IllIl.computeIfAbsent(var4, var1x -> new lIllIlIIlIlIl1I.II1Il11l111II11IIl(var1x)).l1I1IlllIlI(var3);
      }

      this.lIlllIlII11l11IllIl.values().removeIf(lIllIlIIlIlIl1I.II1Il11l111II11IIl::I11llI1Ill);
      this.II1Il11l111II11IIl(var1, this.lIlllIlII11l11IllIl.values());
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   class II1Il11l111II11IIl implements l1IIl1III.II1Il11l111II11IIl {
      private final Animation ll1lIIl11 = new Animation(150L, 0.01F, Ill111IlI11l.ClientTickEvent);
      private final String lIIII1IIIIIlll1l11I1l11lII1l;
      private IIIlII11IIlIllllI11IIlIll1ll lllI1111IlllI11IIIl1lIIllII1l;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private String I1l111l1ll11lIl1lIl() {
         if (__avt != 23070) {
            throw new IllegalStateException();
         }

         String var1 = this.lllI1111IlllI11IIIl1lIIllII1l.Il1I1lll111();
         return var1 != null && !var1.isEmpty() ? var1 : "-";
      }

      @Override
      public float width() {
         return II1l11Il1IIlIlIIl.II1Il11I11lIlII1I1l11lIlIIl1l(this.lllI1111IlllI11IIIl1lIIllII1l.PreRenderTickEvent(), this.I1l111l1ll11lIl1lIl());
      }

      boolean I11llI1Ill() {
         return this.ll1lIIl11.I1IlII1l1l1lll() == 0.0F;
      }

      @Override
      public float l11lI1111I1IIIll11llIII1() {
         return this.ll1lIIl11.I1IlII1l1l1lll();
      }

      void l1I1IlllIlI(IIIlII11IIlIllllI11IIlIll1ll var1) {
         if (__avt == 23070) {
            this.lllI1111IlllI11IIIl1lIIllII1l = var1;
         } else {
            throw new IllegalStateException();
         }
      }

      II1Il11l111II11IIl(String var2) {
         this.lIIII1IIIIIlll1l11I1l11lII1l = var2;
      }

      @Override
      public void IllI1l1l1(CustomDrawContext var1, float var2, float var3, float var4) {
         this.ll1lIIl11.II1Il11l111II11IIl(lIllIlIIlIlIl1I.this.llIIllllll1II1I11ll.contains(this.lIIII1IIIIIlll1l11I1l11lII1l) ? 1.0F : 0.0F);
         var1.pushMatrix();
         l1IIl1III.l1I1IlllIlI(var1, var2, var3, var4, this.ll1lIIl11.I1IlII1l1l1lll());
         float var5 = II1l11Il1IIlIlIIl.II1Il11l111II11IIl(var1, var2, var3, this.lllI1111IlllI11IIIl1lIIllII1l.getIcon());
         II1l11Il1IIlIlIIl.l1I1IlllIlI(var1, var5, var3, this.lllI1111IlllI11IIIl1lIIllII1l.PreRenderTickEvent());
         II1l11Il1IIlIlIIl.II1Il11l111II11IIl(var1, var2, var3, var4, this.I1l111l1ll11lIl1lIl());
         var1.popMatrix();
      }
   }
}
