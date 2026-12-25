package org.zenith;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import net.minecraft.entity.effect.StatusEffectInstance;
import org.zenith.utility.render.display.base.CustomDrawContext;

public class IlI1IlIl1l1llll1IIIIIlll1Il extends l1IIl1III {
   private final Map<String, ll1I1IllIII111l1lllIIll> l1IIllll1111I11lI11llIlI1I = new LinkedHashMap<>();
   private final Set<String> lIllIIl1l1l1IllI1ll = new HashSet<>();
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Override
   public void l1IIl11lI(CustomDrawContext var1) {
      if (__avt == 23070) {
         if (GC.player != null) {
            this.lIllIIl1l1l1IllI1ll.clear();

            for (StatusEffectInstance var3 : GC.player.getActiveStatusEffects().values()) {
               String var4 = ll1I1IllIII111l1lllIIll.II1Il11l111II11IIl(var3);
               this.lIllIIl1l1l1IllI1ll.add(var4);
               if (!this.l1IIllll1111I11lI11llIlI1I.containsKey(var4)) {
                  this.l1IIllll1111I11lI11llIlI1I.put(var4, new ll1I1IllIII111l1lllIIll(var3, this.lIllIIl1l1l1IllI1ll, () -> {
                     if (__avt == 23070) {
                        return GC.player;
                     } else {
                        throw new IllegalStateException();
                     }
                  }));
               }
            }

            this.l1IIllll1111I11lI11llIlI1I.values().removeIf(ll1I1IllIII111l1lllIIll::I11llI1Ill);
            this.II1Il11l111II11IIl(var1, this.l1IIllll1111I11lI11llIlI1I.values());
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public IlI1IlIl1l1llll1IIIIIlll1Il(
      String var1, float var2, float var3, float var4, float var5, float var6, float var7, ll1lIl1II1IIl1l.II1Il11l111II11IIl var8
   ) {
      super(var1, var2, var3, var4, var5, var6, var7, var8, "o", "Potions");
   }
}
