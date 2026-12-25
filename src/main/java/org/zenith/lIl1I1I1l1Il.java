package org.zenith;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import org.zenith.utility.render.display.base.CustomDrawContext;

public class lIl1I1I1l1Il extends l1IIl1III {
   private final LinkedHashSet<lIl1I1I1l1Il.II1Il11l111II11IIl> l1lIIl1II1l1Il = new LinkedHashSet<>();
   private final Set<Module> lI1llII11llIl11I1 = Collections.newSetFromMap(new IdentityHashMap<>());
   private static final int __avt = 23070;

   public lIl1I1I1l1Il(String var1, float var2, float var3, float var4, float var5, float var6, float var7, ll1lIl1II1IIl1l.II1Il11l111II11IIl var8) {
      super(var1, var2, var3, var4, var5, var6, var7, var8, "n", "Keybinds");
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Override
   public void l1IIl11lI(CustomDrawContext var1) {
      if (__avt == 23070) {
         for (Module var3 : org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1IIl11lI().l111lll1lIlIIIIll1Il1IlIl1()) {
            if (var3.isEnabled() && var3.getKeyCode() != -1 && !this.lI1llII11llIl11I1.contains(var3)) {
               this.l1lIIl1II1l1Il.addLast(new lIl1I1I1l1Il.II1Il11l111II11IIl(var3));
               this.lI1llII11llIl11I1.add(var3);
            }
         }

         Iterator var4 = this.l1lIIl1II1l1Il.iterator();

         while (var4.hasNext()) {
            lIl1I1I1l1Il.II1Il11l111II11IIl var5 = (lIl1I1I1l1Il.II1Il11l111II11IIl)var4.next();
            if (!var5.II1lIIll1I1ll1lI() && var5.I11llI1Ill()) {
               var4.remove();
               this.lI1llII11llIl11I1.remove(var5.lI1l1lIIlI1II1II1ll1III);
            }
         }

         this.II1Il11l111II11IIl(var1, this.l1lIIl1II1l1Il);
      } else {
         throw new IllegalStateException();
      }
   }

   public static final class II1Il11l111II11IIl implements l1IIl1III.II1Il11l111II11IIl {
      private final Animation I11lIlIII1Il = new Animation(150L, Ill111IlI11l.ClientTickEvent);
      private final Module lI1l1lIIlI1II1II1ll1III;
      private static final int __avt = 23070;

      @Override
      public float l11lI1111I1IIIll11llIII1() {
         return this.I11lIlIII1Il.I1IlII1l1l1lll();
      }

      @Override
      public float width() {
         return II1l11Il1IIlIlIIl.II1Il11I11lIlII1I1l11lIlIIl1l(this.lI1l1lIIlI1II1II1ll1III.getName(), this.l1llI1IIIIl1());
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      boolean I11llI1Ill() {
         return this.I11lIlIII1Il.I1IlII1l1l1lll() == 0.0F;
      }

      II1Il11l111II11IIl(Module var1) {
         this.lI1l1lIIlI1II1II1ll1III = var1;
      }

      @Override
      public int hashCode() {
         return Objects.hash(this.lI1l1lIIlI1II1II1ll1III.getId());
      }

      @Override
      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            lIl1I1I1l1Il.II1Il11l111II11IIl var2 = (lIl1I1I1l1Il.II1Il11l111II11IIl)var1;
            return Objects.equals(this.lI1l1lIIlI1II1II1ll1III.getId(), var2.lI1l1lIIlI1II1II1ll1III.getId());
         } else {
            return false;
         }
      }

      private String l1llI1IIIIl1() {
         if (__avt == 23070) {
            return I1llIl11Il.lI1lIIlIIll1(this.lI1l1lIIlI1II1II1ll1III.getKeyCode(), this.lI1l1lIIlI1II1II1ll1III.getKeyModifiers());
         } else {
            throw new IllegalStateException();
         }
      }

      @Override
      public void IllI1l1l1(CustomDrawContext var1, float var2, float var3, float var4) {
         this.I11lIlIII1Il.II1Il11l111II11IIl(this.II1lIIll1I1ll1lI() ? 1.0F : 0.0F);
         var1.pushMatrix();
         l1IIl1III.l1I1IlllIlI(var1, var2, var3, var4, this.I11lIlIII1Il.I1IlII1l1l1lll());
         float var5 = II1l11Il1IIlIlIIl.II1Il11l111II11IIl(var1, var2, var3, this.lI1l1lIIlI1II1II1ll1III.getCategory().getIcon());
         II1l11Il1IIlIlIIl.l1I1IlllIlI(var1, var5, var3, this.lI1l1lIIlI1II1II1ll1III.getName());
         II1l11Il1IIlIlIIl.II1Il11l111II11IIl(var1, var2, var3, var4, this.l1llI1IIIIl1());
         var1.popMatrix();
      }

      boolean II1lIIll1I1ll1lI() {
         if (__avt != 23070) {
            throw new IllegalStateException();
         } else {
            return this.lI1l1lIIlI1II1II1ll1III.isEnabled() && this.lI1l1lIIlI1II1II1ll1III.getKeyCode() != -1;
         }
      }
   }
}
