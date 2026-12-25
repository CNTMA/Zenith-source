package org.zenith;

import java.util.Map;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtList;
import net.minecraft.text.Text;

public class IIIlll111l111 extends l11II1IIl1IIlIll1IIl {
   private static final Map<String, String> WardrobeShotsManager = Map.ofEntries(
      Map.entry("oxidation", "Окисление"),
      Map.entry("detection", "Детекция"),
      Map.entry("poison", "Яд"),
      Map.entry("vampirism", "Вампиризм"),
      Map.entry("skilled", "Опытный"),
      Map.entry("smelting", "Авто-Плавка"),
      Map.entry("magnet", "Магнит"),
      Map.entry("pinger", "Пингер"),
      Map.entry("web", "Паутина"),
      Map.entry("buldozing", "Бульдозер"),
      Map.entry("pulling", "Притяжение"),
      Map.entry("stupor", "Ступор"),
      Map.entry("demolishing", "Подрывник"),
      Map.entry("returning", "Возвращение"),
      Map.entry("scout", "Скаут")
   );
   private static final String[] lI1lIl1I111II1l1II = new String[]{"I", "II", "III", "IV", "zoomSetting", "VI", "VII", "VIII", "IX", "freeLookClip"};
   private static final int __avt = __aetherealVaultGate();

   @Override
   public boolean II1Il11l111II11IIl(ItemStack var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      NbtComponent var2 = (NbtComponent)var1.get(DataComponentTypes.CUSTOM_DATA);
      if (var2 != null) {
         boolean var3 = II1Il11l111II11IIl.l1I1IlllIlI().lI1IlIl1I11II111l11l().l1I1IIll1IlI111IlI11III1Ill1Il();
         String var4 = var3 ? "custom-enchantments" : "Enchantments";
         NbtCompound var5 = var2.copyNbt();
         if (var5.contains(var4)) {
            NbtList var6 = var5.getListOrEmpty(var4);

            for (int var7 = 0; var7 < var6.size(); var7++) {
               NbtCompound var8 = var6.getCompoundOrEmpty(var7);
               String var9 = var8.getString(var3 ? "type" : "id", "");
               int var10 = var8.getInt(var3 ? "level" : "lvl", 0);
               if (var9.equals(this.I11llllII1IIlI1Il1)) {
                  return var10 >= this.I1l11111lII11I1ll11lIlII;
               }
            }
         }
      }

      return this.l1I1IlllIlI(var1) >= this.I1l11111lII11I1ll11lIlII;
   }

   private int l1I1IlllIlI(ItemStack var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      String var2 = WardrobeShotsManager.get(this.I11llllII1IIlI1Il1);
      LoreComponent var3 = (LoreComponent)var1.get(DataComponentTypes.LORE);
      if (var2 != null && var3 != null) {
         for (Text var5 : var3.lines()) {
            String var6 = var5.getString().trim();
            if (var6.equals(var2)) {
               return 1;
            }

            if (var6.startsWith(var2 + " ")) {
               String var7 = var6.substring(var2.length() + 1).trim();

               for (int var8 = 0; var8 < lI1lIl1I111II1l1II.length; var8++) {
                  if (lI1lIl1I111II1l1II[var8].equals(var7)) {
                     return var8 + 1;
                  }
               }
            }
         }

         return 0;
      } else {
         return 0;
      }
   }

   public IIIlll111l111(String var1, String var2, int var3) {
      super(var1, var2, var3);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
