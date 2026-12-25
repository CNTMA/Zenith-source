package org.zenith;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.regex.Pattern;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.AbstractNbtNumber;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtList;

public class NbtItemFilter extends ItemFilter {
   private static final Pattern I1I11lllIlIIII1IlIII1l11l = Pattern.compile(",?UUID:\\[I;[-0-9]+,[-0-9]+,[-0-9]+,[-0-9]+]");
   private static final Pattern llllII11l1111IlI1l = Pattern.compile(".*\".*\".*");
   private final Map<String, String> IllIl1Illl1Il;
   private static final int __avt = __aetherealVaultGate();

   @Override
   public boolean IllI1l1l1(ItemStack var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (!super.IllI1l1l1(var1)) {
         return false;
      }

      NbtComponent var2 = (NbtComponent)var1.get(DataComponentTypes.CUSTOM_DATA);
      if (var2 == null) {
         return false;
      }

      NbtCompound var3 = var2.copyNbt();

      for (Entry var5 : this.IllIl1Illl1Il.entrySet()) {
         String var6 = (String)var5.getKey();
         String var7 = (String)var5.getValue();
         if (!var3.contains(var6)) {
            return false;
         }

         if (l1I1IlllIlI(var6, var7)) {
            if (!II1Il11l111II11IIl(var3, var6, var7)) {
               return false;
            }
         } else {
            String var8 = I1I11lllIlIIII1IlIII1l11l.matcher(var3.get(var6).toString()).replaceAll("");
            String var9 = I1I11lllIlIIII1IlIII1l11l.matcher(var7).replaceAll("");
            if (!var8.contains(var9)) {
               return false;
            }

            boolean var10 = var9.startsWith("{") || var9.startsWith("[");
            if (!var10 && llllII11l1111IlI1l.matcher(var8).matches()) {
               String var11 = "\"" + var9 + "\"";
               if (!var8.contains(var11)) {
                  return false;
               }
            }
         }
      }

      return true;
   }

   private static String l1I1IIl111Il1l1l(String var0) {
      return var0 != null && var0.startsWith("minecraft:") ? var0.substring("minecraft:".length()) : String.valueOf(var0);
   }

   public NbtItemFilter(ItemStack var1, String var2, String var3, ItemFilter.II1Il11l111II11IIl var4, String var5, String var6) {
      super(var1, var2, var3, var4);
      this.IllIl1Illl1Il = new HashMap<>();
      this.IllIl1Illl1Il.put(var5, var6);
   }

   public NbtItemFilter(ItemStack var1, String var2, ItemFilter.II1Il11l111II11IIl var3, String var4, String var5) {
      super(var1, var2, var3);
      this.IllIl1Illl1Il = new HashMap<>();
      this.IllIl1Illl1Il.put(var4, var5);
   }

   public NbtItemFilter(ItemStack var1, String var2, ItemFilter.II1Il11l111II11IIl var3, Map<String, String> var4) {
      super(var1, var2, var3);
      this.IllIl1Illl1Il = var4;
   }

   private static int II1Il11l111II11IIl(NbtCompound var0) {
      return var0.get("amplifier") instanceof AbstractNbtNumber var1 ? var1.intValue() : 0;
   }

   private static boolean l1I1IlllIlI(String var0, String var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return "custom_potion_effects".equals(var0) && var1.startsWith("minecraft:") && !var1.contains("{") && !var1.contains("[");
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static boolean II1Il11l111II11IIl(NbtCompound var0, String var1, String var2) {
      String var3 = var2;
      int var4 = -1;
      int var5 = var2.indexOf(64);
      if (var5 > 0) {
         var3 = var2.substring(0, var5);

         try {
            var4 = Integer.parseInt(var2.substring(var5 + 1));
         } catch (NumberFormatException var11) {
            var4 = -1;
         }
      }

      if (!(var0.get(var1) instanceof NbtList)) {
         return var0.get(var1).toString().contains(var3);
      }

      String var6 = l1I1IIl111Il1l1l(var3);
      NbtList var7 = var0.getListOrEmpty(var1);
      boolean var8 = false;

      for (int var9 = 0; var9 < var7.size(); var9++) {
         NbtCompound var10 = var7.getCompoundOrEmpty(var9);
         if (!var6.equals(l1I1IIl111Il1l1l(var10.getString("id", "")))) {
            return false;
         }

         if (var4 < 0 || II1Il11l111II11IIl(var10) >= var4) {
            var8 = true;
         }
      }

      return var8;
   }

   public NbtItemFilter(ItemStack var1, String var2, String var3, ItemFilter.II1Il11l111II11IIl var4) {
      super(var1, var2, var3, var4);
      this.IllIl1Illl1Il = new HashMap<>();
   }
}
