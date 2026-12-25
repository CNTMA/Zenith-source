package org.zenith;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import org.zenith.client.modules.impl.combat.Aura;
import org.zenith.utility.render.display.base.CustomDrawContext;

public class l111llIIl1IlIll1l1I11lI extends l1IIl1III {
   private final Map<String, ll1I1IllIII111l1lllIIll> llIlIlIll1lII11lIII1 = new LinkedHashMap<>();
   private final Set<String> lIl1II1I1111lIlI1I1IIIIII11l = new HashSet<>();
   private LivingEntity Il1I1IlIl1l11I11IIIII1IIl = null;
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Override
   public void l1IIl11lI(CustomDrawContext var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (GC.player != null && GC.world != null) {
         LivingEntity var2 = null;
         if (Aura.lIII11IlIIIlIIl1llllI11I.IlIIl11I1lllI1I1lI() != null
            && GC.world.getEntityById(Aura.lIII11IlIIIlIIl1llllI11I.IlIIl11I1lllI1I1lI().getId()) instanceof LivingEntity var4) {
            var2 = var4;
         }

         this.Il1I1IlIl1l11I11IIIII1IIl = var2;
         this.lIl1II1I1111lIlI1I1IIIIII11l.clear();
         if (var2 != null) {
            for (StatusEffectInstance var7 : var2.getActiveStatusEffects().values()) {
               String var5 = ll1I1IllIII111l1lllIIll.II1Il11l111II11IIl(var7);
               this.lIl1II1I1111lIlI1I1IIIIII11l.add(var5);
               if (!this.llIlIlIll1lII11lIII1.containsKey(var5)) {
                  this.llIlIlIll1lII11lIII1.put(var5, new ll1I1IllIII111l1lllIIll(var7, this.lIl1II1I1111lIlI1I1IIIIII11l, () -> {
                     if (__avt == 23070) {
                        return this.Il1I1IlIl1l11I11IIIII1IIl;
                     } else {
                        throw new IllegalStateException();
                     }
                  }));
               }
            }
         }

         this.llIlIlIll1lII11lIII1.values().removeIf(ll1I1IllIII111l1lllIIll::I11llI1Ill);
         this.II1Il11l111II11IIl(var1, this.llIlIlIll1lII11lIII1.values());
         this.Il1I1IlIl1l11I11IIIII1IIl = null;
      }
   }

   public l111llIIl1IlIll1l1I11lI(String var1, float var2, float var3, float var4, float var5, float var6, float var7, ll1lIl1II1IIl1l.II1Il11l111II11IIl var8) {
      super(var1, var2, var3, var4, var5, var6, var7, var8, "0", "Target potions");
   }
}
