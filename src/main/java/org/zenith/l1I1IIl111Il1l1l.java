package org.zenith;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class l1I1IIl111Il1l1l {
   public static final Map<String, String> III1II11I111 = new HashMap<>();
   private static final int __avt = __aetherealVaultGate();

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static List<l11II1IIl1IIlIll1IIl> l11II1IIl1IIlIll1IIl(String var0) {
      if (__avt == 23070) {
         ArrayList var1 = new ArrayList();
         String var2 = var0.trim();
         if (var2.startsWith("[") && var2.endsWith("]")) {
            var2 = var2.substring(1, var2.length() - 1);
         }

         Pattern var3 = Pattern.compile("(EnchantCustom|EnchantVanilla) \\[checked=([^,]+), level=(\\range+)]");
         Matcher var4 = var3.matcher(var2);

         while (var4.find()) {
            String var5 = var4.group(1);
            String var6 = var4.group(2);
            int var7 = Integer.parseInt(var4.group(3));
            String var8 = III1II11I111.getOrDefault(var6, var6);
            l11II1IIl1IIlIll1IIl var9;
            if (var5.equals("EnchantCustom")) {
               var9 = new IIIlll111l111(var8, var6, var7);
            } else {
               var9 = new lI1IlIl1I11II111l11l(var8, var6, var7);
            }

            var1.add(var9);
         }

         return var1;
      } else {
         throw new IllegalStateException();
      }
   }

   static {
      III1II11I111.put("oxidation", "Окисление");
      III1II11I111.put("detection", "Детекция");
      III1II11I111.put("poison", "Яд");
      III1II11I111.put("vampirism", "Вампиризм");
      III1II11I111.put("skilled", "Опытный");
      III1II11I111.put("smelting", "Автоплавка");
      III1II11I111.put("magnet", "Магнит");
      III1II11I111.put("pinger", "Пингер");
      III1II11I111.put("web", "Паутина");
      III1II11I111.put("buldozing", "Бульдозер");
      III1II11I111.put("pulling", "Притягивание");
      III1II11I111.put("stupor", "Ступор");
      III1II11I111.put("demolishing", "Разрушение");
      III1II11I111.put("returning", "Возврат");
      III1II11I111.put("scout", "Скаут");
      III1II11I111.put("minecraft:protection", "Защита");
      III1II11I111.put("minecraft:fire_protection", "Огнеупорность");
      III1II11I111.put("minecraft:feather_falling", "Невесомость (Падение)");
      III1II11I111.put("minecraft:blast_protection", "Взрывоустойчивость");
      III1II11I111.put("minecraft:projectile_protection", "Защита от снарядов");
      III1II11I111.put("minecraft:thorns", "Шипы");
      III1II11I111.put("minecraft:soul_speed", "Скорость души");
      III1II11I111.put("minecraft:respiration", "Подводное дыхание");
      III1II11I111.put("minecraft:depth_strider", "Подводник (Подводная ходьба)");
      III1II11I111.put("minecraft:aqua_affinity", "Подводник (Ускорение добычи под водой)");
      III1II11I111.put("minecraft:frost_walker", "Ледоход");
      III1II11I111.put("minecraft:sharpness", "Острота");
      III1II11I111.put("minecraft:smite", "Небесная кара");
      III1II11I111.put("minecraft:bane_of_arthropods", "Бич членистоногих");
      III1II11I111.put("minecraft:knockback", "Отбрасывание");
      III1II11I111.put("minecraft:fire_aspect", "Заговор огня");
      III1II11I111.put("minecraft:looting", "Добыча");
      III1II11I111.put("minecraft:sweeping_edge", "Разящий клинок");
      III1II11I111.put("minecraft:efficiency", "Эффективность");
      III1II11I111.put("minecraft:silk_touch", "Шёлковое касание");
      III1II11I111.put("minecraft:unbreaking", "Прочность");
      III1II11I111.put("minecraft:fortune", "Удача");
      III1II11I111.put("minecraft:mending", "Починка");
      III1II11I111.put("minecraft:impaling", "Пронзатель");
      III1II11I111.put("minecraft:power", "Сила");
      III1II11I111.put("minecraft:punch", "Откидывание (Удар стрелой)");
      III1II11I111.put("minecraft:flame", "Воспламенение");
      III1II11I111.put("minecraft:infinity", "Бесконечность");
      III1II11I111.put("minecraft:piercing", "Точность");
      III1II11I111.put("minecraft:multishot", "Многострельность");
      III1II11I111.put("minecraft:quick_charge", "Быстрая перезарядка");
      III1II11I111.put("minecraft:riptide", "Замедление");
      III1II11I111.put("minecraft:loyalty", "Верность");
      III1II11I111.put("minecraft:channeling", "Громовержец");
      III1II11I111.put("minecraft:luck_of_the_sea", "Везучий рыбак");
      III1II11I111.put("minecraft:lure", "Приманка");
      III1II11I111.put("minecraft:binding_curse", "Проклятие несъёмности");
      III1II11I111.put("minecraft:vanishing_curse", "Проклятие утраты");
   }
}
