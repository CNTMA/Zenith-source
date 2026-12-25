package org.zenith;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.item.Item;
import net.minecraft.item.Items;

public enum l1II1Illll1 {
   vx("module.autoPotionBrewing.fireResistance", Items.MAGMA_CREAM, Items.REDSTONE),
   vy("module.autoPotionBrewing.invisibility", Items.GOLDEN_CARROT, Items.FERMENTED_SPIDER_EYE, Items.REDSTONE),
   vz("module.autoPotionBrewing.strength", Items.BLAZE_POWDER, Items.GLOWSTONE_DUST),
   vA("module.autoPotionBrewing.speed", Items.SUGAR, Items.GLOWSTONE_DUST),
   vB("module.autoPotionBrewing.jumpBoost", Items.RABBIT_FOOT, Items.REDSTONE);

   public final String vC;
   private final List<Item> vD;
   private static final int __avt = __aetherealVaultGate();

   l1II1Illll1(String var3, Item... var4) {
      this.vC = var3;
      this.vD = List.of(var4);
   }

   public List<Item> lII1I1ll1IIl() {
      ArrayList var1 = new ArrayList(this.vD.size() + 1);
      var1.add(Items.NETHER_WART);
      var1.addAll(this.vD);
      return var1;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static l1II1Illll1 IIIlI11IllIIlIllII1l1(String var0) {
      for (l1II1Illll1 var4 : values()) {
         if (var4.vC.equals(var0)) {
            return var4;
         }
      }

      return vx;
   }
}
