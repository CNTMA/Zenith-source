package org.zenith;

import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;

public final class l1III1lI11IlIl11lI1 {
   private static final Map<Item, String> l1IIll1I1lIlI1lIll1Ill1II1llIl = new ConcurrentHashMap<>();
   private static final int __avt = __aetherealVaultGate();

   public static String EventSetScreen(ItemStack var0) {
      if (var0 != null && !var0.isEmpty()) {
         String var1 = var0.getName().getString();
         return var1.equals(var0.getItem().getName().getString()) ? "" : var1;
      } else {
         return "";
      }
   }

   public static boolean ll11II1I1l1(ItemStack var0) {
      if (var0 != null && !var0.isEmpty()) {
         return !lllll1l1IlIIIIIIIlIlII11(var0).startsWith("minecraft:")
            ? true
            : !EventSetScreen(var0).isEmpty()
               || var0.contains(DataComponentTypes.LORE)
               || var0.contains(DataComponentTypes.CUSTOM_DATA)
               || var0.contains(DataComponentTypes.CUSTOM_MODEL_DATA)
               || var0.contains(DataComponentTypes.ENCHANTMENT_GLINT_OVERRIDE);
      } else {
         return false;
      }
   }

   public static String lllll1l1IlIIIIIIIlIlII11(ItemStack var0) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return var0 != null && !var0.isEmpty() ? I1I1lI111lII1(var0.getItem()) : "";
      }
   }

   public static String I1I1lI111lII1(Item var0) {
      if (__avt == 23070) {
         return var0 != null && var0 != Items.AIR ? l1IIll1I1lIlI1lIll1Ill1II1llIl.computeIfAbsent(var0, var0x -> Registries.ITEM.getId(var0x).toString()) : "";
      } else {
         throw new IllegalStateException();
      }
   }

   private l1III1lI11IlIl11lI1() {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static String lIllI1IlIlIlII1I1(ItemStack var0) {
      LoreComponent var1 = var0 == null ? null : (LoreComponent)var0.get(DataComponentTypes.LORE);
      if (var1 != null && !var1.lines().isEmpty()) {
         StringBuilder var2 = new StringBuilder();

         for (Text var4 : var1.lines()) {
            var2.append(' ').append(var4.getString());
         }

         return var2.toString().toLowerCase(Locale.ROOT);
      } else {
         return "";
      }
   }

   public static String lllIl11lIl1l1l1l1(ItemStack var0) {
      return var0 != null && !var0.isEmpty() ? var0.getName().getString() : "";
   }

   public static boolean lIIl11l111lIIl1ll(ItemStack var0, ItemStack var1) {
      return var0 != null && var1 != null && !var0.isEmpty() && !var1.isEmpty()
         ? Objects.equals(
            l1III1lI11IlIl11lI1.II1Il11l111II11IIl.ll1IlIIl1l1lI11lI111l(var0).key(), l1III1lI11IlIl11lI1.II1Il11l111II11IIl.ll1IlIIl1l1lI11lI111l(var1).key()
         )
         : false;
   }

   public static final class II1Il11l111II11IIl {
      private final String lI11llI1Ill;
      private final String lIlI11IlI1lIIlIl11;
      private final String lI1I1l1lIIlII11IIl1ll;
      private final String I1llIIlll1IIIIl1I1IlI;
      private final String lllll1IlIIlll1;
      private static final int __avt = 23070;

      public II1Il11l111II11IIl(String var1, String var2, String var3, String var4, String var5) {
         this.lI11llI1Ill = var1;
         this.lIlI11IlI1lIIlIl11 = var2;
         this.lI1I1l1lIIlII11IIl1ll = var3;
         this.I1llIIlll1IIIIl1I1IlI = var4;
         this.lllll1IlIIlll1 = var5;
      }

      public String key() {
         return this.lI11llI1Ill
            + "|"
            + this.lIlI11IlI1lIIlIl11
            + "|"
            + this.lI1I1l1lIIlII11IIl1ll
            + "|"
            + this.I1llIIlll1IIIIl1I1IlI
            + "|"
            + this.lllll1IlIIlll1;
      }

      public void hashCode_R1() {
      }

      public String I1l11l1IIIl1llIlI11II() {
         return this.lI1I1l1lIIlII11IIl1ll;
      }

      public String I1IIIlII11() {
         return this.lllll1IlIIlll1;
      }

      public static l1III1lI11IlIl11lI1.II1Il11l111II11IIl ll1IlIIl1l1lI11lI111l(ItemStack var0) {
         if (__avt == 23070) {
            return var0 != null && !var0.isEmpty()
               ? new l1III1lI11IlIl11lI1.II1Il11l111II11IIl(
                  l1III1lI11IlIl11lI1.lllll1l1IlIIIIIIIlIlII11(var0),
                  l1III1lI11IlIl11lI1.EventSetScreen(var0).toLowerCase(Locale.ROOT).trim(),
                  IIIlll111l111(var0.get(DataComponentTypes.CUSTOM_MODEL_DATA)),
                  IIIlll111l111(var0.get(DataComponentTypes.POTION_CONTENTS)),
                  IIIlll111l111(var0.get(DataComponentTypes.PROFILE))
               )
               : new l1III1lI11IlIl11lI1.II1Il11l111II11IIl("", "", "", "", "");
         } else {
            throw new IllegalStateException();
         }
      }

      public String name() {
         return this.lIlI11IlI1lIIlIl11;
      }

      public String IllIIl111lllIIIll1IIl11I1I1() {
         return this.lI11llI1Ill;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public boolean II1Il11l111II11IIl(l1III1lI11IlIl11lI1.II1Il11l111II11IIl var1) {
         return !this.lI11llI1Ill.equals(var1.lI11llI1Ill)
            ? false
            : (this.lIlI11IlI1lIIlIl11.isEmpty() || this.lIlI11IlI1lIIlIl11.equals(var1.lIlI11IlI1lIIlIl11))
               && (this.lI1I1l1lIIlII11IIl1ll.isEmpty() || this.lI1I1l1lIIlII11IIl1ll.equals(var1.lI1I1l1lIIlII11IIl1ll))
               && (this.I1llIIlll1IIIIl1I1IlI.isEmpty() || this.I1llIIlll1IIIIl1I1IlI.equals(var1.I1llIIlll1IIIIl1I1IlI))
               && (this.lllll1IlIIlll1.isEmpty() || this.lllll1IlIIlll1.equals(var1.lllll1IlIIlll1));
      }

      public String Ill1IlllIIIl1Ill1l1l1() {
         return this.I1llIIlll1IIIIl1I1IlI;
      }

      public boolean Il1lIIIl1IlI() {
         return !this.lIlI11IlI1lIIlIl11.isEmpty()
            || !this.lI1I1l1lIIlII11IIl1ll.isEmpty()
            || !this.I1llIIlll1IIIIl1I1IlI.isEmpty()
            || !this.lllll1IlIIlll1.isEmpty();
      }

      private static String IIIlll111l111(Object var0) {
         if (__avt == 23070) {
            return var0 == null ? "" : String.valueOf(var0);
         } else {
            throw new IllegalStateException();
         }
      }
   }
}
