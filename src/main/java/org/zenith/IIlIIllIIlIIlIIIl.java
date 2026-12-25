package org.zenith;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import org.zenith.client.screens.nlgui.MenuGlyph;

public final class IIlIIllIIlIIlIIIl implements Globals {
   private static World world;
   private static boolean At;
   private static boolean Au;
   private static final int __avt = 23070;

   public static void l1I1IlllIlI(PlayerEntity var0, ItemStack var1) {
      if (__avt == 23070) {
         if (var0 != null && var1 != null && !var1.isEmpty()) {
            if (GC.player != null && var0 != GC.player) {
               I1IIII1IlllI1II1lI();
               if (var1.getCount() > var1.getItem().getMaxCount()) {
                  At = true;
                  Au = true;
               }

               if (var1.contains(DataComponentTypes.DAMAGE) && !var1.isDamageable()) {
                  Au = true;
               }
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public static boolean lIIll1llIll11I11Il(PlayerEntity var0) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      I1IIII1IlllI1II1lI();
      return var0 == GC.player || !At;
   }

   private void lIIll1llIll11I11Il(String var1, MenuGlyph var2) {
   }

   private static void I1IIII1IlllI1II1lI() {
      if (GC.world != world) {
         world = GC.world;
         At = false;
         Au = false;
      }
   }

   public static boolean UserSearchApi(PlayerEntity var0) {
      I1IIII1IlllI1II1lI();
      return var0 == GC.player || !Au;
   }

   public static boolean l1I1lllll1I1Il11() {
      I1IIII1IlllI1II1lI();
      return Au;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private IIlIIllIIlIIlIIIl() {
   }
}
