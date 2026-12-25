package org.zenith;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

public final class lll111ll1I1l11l1 {
   private static List<lI11l1lIlIlI1l> lIl1lllI1l1I1IllI1;
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static lI11l1lIlIlI1l lIllII11I1111llllIl11I(String var0) {
      if (__avt == 23070) {
         for (lI11l1lIlIlI1l var2 : IIlI1lIlI1I1l1I11l1lII1IIlI()) {
            if (var2.RotationManager().equals(var0)) {
               return var2;
            }
         }

         return null;
      } else {
         throw new IllegalStateException();
      }
   }

   private static String lI1l11l1IIIl1l1lIIllIIII(String var0) {
      return switch (var0) {
         case "STRAY" -> "Зимогор";
         case "PANDA" -> "Панда";
         case "GUARDIAN" -> "Страж";
         default -> var0;
      };
   }

   private static List<lI11l1lIlIlI1l> build() {
      ArrayList var0 = new ArrayList();
      II1Il11l111II11IIl(var0, "talisman_karatel", "Талисман Карателя", 7.0F);
      II1Il11l111II11IIl(var0, "talisman_nishevy", "Нишевый Талисман", 12.0F);
      II1Il11l111II11IIl(var0, "talisman_krush", "Талисман Крушителя", 6.0F);
      II1Il11l111II11IIl(var0, "talisman_devil", "Талисман Дьявола", 13.0F);
      II1Il11l111II11IIl(var0, "talisman_tiran", "Талисман Тирана", 8.0F);
      II1Il11l111II11IIl(var0, "talisman_yarost", "Талисман Ярости", 5.0F);
      II1Il11l111II11IIl(var0, "talisman_vihr", "Талисман Вихря", 2.0F);
      II1Il11l111II11IIl(var0, "talisman_demon", "Талисман Демона", 3.0F);
      II1Il11l111II11IIl(var0, "talisman_mrak", "Талисман Мрака", 1.0F);
      II1Il11l111II11IIl(var0, "talisman_razdor", "Талисман Раздора", 4.0F);

      for (String[] var4 : new String[][]{
         {"sphere_titan", "Сфера Титана"},
         {"sphere_hydra", "Сфера Гидры"},
         {"sphere_chaos", "Сфера Хаоса"},
         {"sphere_ares", "Сфера Ареса"},
         {"sphere_bestia", "Сфера Бестии"},
         {"sphere_satyr", "Сфера Сатира"},
         {"sphere_eris", "Сфера Эрида"},
         {"sphere_icarus", "Сфера Икара"},
         {"sphere_athena", "Сфера Афины"}
      }) {
         II1Il11l111II11IIl(var0, var4[0], var4[1], I1Il1lIll.I1IIIl11Il1l1lIlIl1llIllI1l1, l11llI1Ill1IllIIlI1lllIIlIII(var4[1]), var4[1], true, false);
      }

      String[][] var8 = new String[][]{
         {"crusher_sword", "Меч Крушителя"},
         {"crusher_helmet", "Шлем крушителя"},
         {"crusher_chestplate", "Нагрудник Крушителя"},
         {"crusher_leggings", "Поножи Крушителя"},
         {"crusher_boots", "Ботинки Крушителя"},
         {"crusher_pickaxe", "Кирка Крушителя"},
         {"crusher_trident", "Трезубец Крушителя"},
         {"crusher_crossbow", "Арбалет Крушителя"}
      };

      for (String[] var5 : var8) {
         String var6 = var5[1].replace("крушителя", "Крушителя");
         II1Il11l111II11IIl(var0, var5[0], var6, I1Il1lIll.ll1IlllI11I11Il11llll, l11llI1Ill1IllIIlI1lllIIlIII(var5[1]), var6, true, true);
      }

      II1Il11l111II11IIl(
         var0,
         "crusher_mace",
         "Булава Крушителя",
         I1Il1lIll.ll1IlllI11I11Il11llll,
         new lI11l1lIlIlI1l.II1Il11l111II11IIl(Items.MACE, "Булава Крушителя", "Опытный III", "Вампиризм II", "Окисление II", "Яд III"),
         "Булава Крушителя",
         true,
         true
      );
      II1Il11l111II11IIl(
         var0,
         "ghost_helmet",
         "Призрачный шлем",
         I1Il1lIll.ll1IlllI11I11Il11llll,
         new IlIlII1l1lI1I1l1III1llllI1111(
            Items.NETHERITE_HELMET, "Призрачный шлем", ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l, 3.0F
         ),
         "Призрачный шлем",
         true,
         false
      );

      for (String var21 : new String[]{"Снотворное", "Сверх-Зелье", "Зелье Палладина", "Зелье Ассасина", "Зелье Радиации", "Святая вода", "Хлопушка"}) {
         II1Il11l111II11IIl(
            var0, "potion_" + ll11Il11Il1lIlII1IlIIlIl(var21), var21, I1Il1lIll.I1llII11I11Il111l11l1l, l11llI1Ill1IllIIlI1lllIIlIII(var21), var21, true, false
         );
      }

      II1Il11l111II11IIl(
         var0,
         "potion_gnev",
         "Зелье Гнева",
         I1Il1lIll.I1llII11I11Il111l11l1l,
         new l1IIIIl1lII1IlIIIll1(
            Items.SPLASH_POTION,
            "Зелье Гнева",
            ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l,
            10040115,
            "minecraft:strength@4",
            "minecraft:slowness@3"
         ),
         "Зелье Гнева",
         true,
         false
      );
      II1Il11l111II11IIl(var0, "cast_damager", "Блок дамагер", I1Il1lIll.l1l1l11II1I1ll11IIlI11, Items.JIGSAW, "Каст: Нанесение урона", true);
      II1Il11l111II11IIl(var0, "cast_trap", "Трапка", I1Il1lIll.l1l1l11II1I1ll11IIlI11, l11llI1Ill1IllIIlI1lllIIlIII("Трапка"), "Трапка", true, false);
      II1Il11l111II11IIl(
         var0, "cast_aura", "Божья аура", I1Il1lIll.l1l1l11II1I1ll11IIlI11, l11llI1Ill1IllIIlI1lllIIlIII("Божья аура"), "Божья аура", true, false
      );
      II1Il11l111II11IIl(
         var0,
         "cast_snowball",
         "Снежок заморозка",
         I1Il1lIll.l1l1l11II1I1ll11IIlI11,
         l11llI1Ill1IllIIlI1lllIIlIII("Снежок заморозка"),
         "Снежок заморозка",
         true,
         false
      );
      II1Il11l111II11IIl(
         var0, "cast_dust", "Явная пыль", I1Il1lIll.l1l1l11II1I1ll11IIlI11, l11llI1Ill1IllIIlI1lllIIlIII("Явная пыль"), "Явная пыль", false, false
      );
      II1Il11l111II11IIl(var0, "cast_plast", "Пласт", I1Il1lIll.l1l1l11II1I1ll11IIlI11, l11llI1Ill1IllIIlI1lllIIlIII("Пласт"), "Пласт", false, false);
      II1Il11l111II11IIl(
         var0,
         "cast_disorient",
         "Дезориентация",
         I1Il1lIll.l1l1l11II1I1ll11IIlI11,
         l11llI1Ill1IllIIlI1lllIIlIII("Дезориентация"),
         "Дезориентация",
         false,
         false
      );
      II1Il11l111II11IIl(
         var0, "cast_fireball", "Огненный шар", I1Il1lIll.l1l1l11II1I1ll11IIlI11, l11llI1Ill1IllIIlI1lllIIlIII("Огненный шар"), "Огненный шар", false, false
      );
      II1Il11l111II11IIl(
         var0, "tnt_black", "TNT - TIER BLACK", I1Il1lIll.l1l1l11II1I1ll11IIlI11, l11llI1Ill1IllIIlI1lllIIlIII("TNT - TIER BLACK"), "TNT", true, false
      );
      II1Il11l111II11IIl(
         var0, "tnt_white", "TNT - TIER WHITE", I1Il1lIll.l1l1l11II1I1ll11IIlI11, l11llI1Ill1IllIIlI1lllIIlIII("TNT - TIER WHITE"), "TNT", true, false
      );
      String[][] var11 = new String[][]{
         {"creeper", "Крипер"},
         {"magma", "Магма куб"},
         {"stray", "STRAY"},
         {"panda", "PANDA"},
         {"guardian", "GUARDIAN"},
         {"silverfish", "Чешуйница"},
         {"shulker", "Шалкер"},
         {"ghast", "Гаст"},
         {"empty", "Пустой"},
         {"skeleton", "Скелет"},
         {"cave_spider", "Пещерный паук"},
         {"slime", "Слайм"},
         {"blaze", "Ифрит"},
         {"zombie", "Зомби"}
      };

      for (String[] var25 : var11) {
         II1Il11l111II11IIl(
            var0,
            "spawner_" + var25[0],
            "Спавнер: " + lI1l11l1IIIl1l1lIIllIIII(var25[1]),
            I1Il1lIll.I1l11IlIl1l,
            Items.SPAWNER,
            "Моб: " + var25[1],
            "Спавнер",
            true
         );
      }

      String[][] var15 = new String[][]{
         {"key_privileges", "Кейс с Привилегиями"},
         {"key_eggs", "Кейс с Яйцами призыва"},
         {"key_tokens", "Кейс с Токенами"},
         {"key_weapons", "Кейс с Оружием"},
         {"key_trims", "Кейс с Отделками"},
         {"key_tools", "Кейс с Инструментами"},
         {"key_enchants", "Кейс с Зачарованиями"},
         {"key_common", "Обычный кейс"}
      };

      for (String[] var7 : var15) {
         II1Il11l111II11IIl(
            var0, var7[0], "Ключ: " + var7[1], I1Il1lIll.lIll1III1IIIII11I1I1llIl1I, Items.TRIAL_KEY, "Открывает: " + var7[1], "Ключ от кейса", true
         );
      }

      for (String var28 : new String[]{
         "Оазис", "Цирк уехал", "Роскошь", "Мистика", "Банда оффников", "Адское поместье", "Тропические джунгли", "Космические просторы"
      }) {
         II1Il11l111II11IIl(
            var0,
            "ticket_" + ll11Il11Il1lIlII1IlIIlIl(var28),
            "Билет: " + var28,
            I1Il1lIll.lIll1III1IIIII11I1I1llIl1I,
            Items.NAME_TAG,
            "Открывает: " + var28,
            "Билет к лутбоксу",
            true
         );
      }

      II1Il11l111II11IIl(var0, "mod_fly", "Модификатор полёта", I1Il1lIll.I1IIl11IlI1IllII1l1ll1I, Items.FEATHER, "Доступ к /fly", true);
      II1Il11l111II11IIl(var0, "mod_ec", "Модификатор эндер-сундука", I1Il1lIll.I1IIl11IlI1IllII1l1ll1I, Items.ENDER_EYE, "Доступ к /ec", true);
      II1Il11l111II11IIl(var0, "mod_fix", "Модификатор починки", I1Il1lIll.I1IIl11IlI1IllII1l1ll1I, Items.AMETHYST_SHARD, "Доступ к /fix", true);
      II1Il11l111II11IIl(var0, "god_touch", "Божье касание", I1Il1lIll.lII1l11111III11lIIl11l1l, Items.GOLDEN_PICKAXE, "Может добыть спавнер", true);
      II1Il11l111II11IIl(
         var0,
         "mist_common",
         "Сигнальный огонь: Обычный",
         I1Il1lIll.lII1l11111III11lIIl11l1l,
         Items.CAMPFIRE,
         "Уровень лута: Обычный",
         "Сигнальный огонь",
         true
      );
      II1Il11l111II11IIl(
         var0, "mist_rich", "Сигнальный огонь: Богатый", I1Il1lIll.lII1l11111III11lIIl11l1l, Items.CAMPFIRE, "Уровень лута: Богатый", "Сигнальный огонь", true
      );
      II1Il11l111II11IIl(
         var0,
         "mist_legendary",
         "Сигнальный огонь: Легендарный",
         I1Il1lIll.lII1l11111III11lIIl11l1l,
         Items.SOUL_CAMPFIRE,
         "Уровень лута: Легендарный",
         "Сигнальный огонь",
         true
      );
      II1Il11l111II11IIl(
         var0,
         "chunk_loader",
         "Прогрузчик чанков [1x1]",
         I1Il1lIll.lII1l11111III11lIIl11l1l,
         Items.STRUCTURE_BLOCK,
         "Прогружает чанк, в котором",
         "Прогрузчик чанков",
         true
      );
      II1Il11l111II11IIl(var0, "airdrop", "Аирдроп", I1Il1lIll.lII1l11111III11lIIl11l1l, Items.REDSTONE_TORCH, "призыва Аир", true);
      II1Il11l111II11IIl(var0, "undead_altar", "Алтарь Нежити", I1Il1lIll.lII1l11111III11lIIl11l1l, Items.END_PORTAL_FRAME, "портал в преисподнюю", true);
      II1Il11l111II11IIl(
         var0, "dragon_skin", "Драконий скин", I1Il1lIll.lII1l11111III11lIIl11l1l, l11llI1Ill1IllIIlI1lllIIlIII("Драконий скин"), "Драконий скин", true, false
      );
      II1Il11l111II11IIl(
         var0, "xp_100", "Пузырёк опыта [100 Ур.]", I1Il1lIll.lII1l11111III11lIIl11l1l, Items.EXPERIENCE_BOTTLE, "Содержит: 100 Ур.", "Пузырёк опыта", true
      );
      II1Il11l111II11IIl(
         var0, "xp_50", "Пузырёк опыта [50 Ур.]", I1Il1lIll.lII1l11111III11lIIl11l1l, Items.EXPERIENCE_BOTTLE, "Содержит: 50 Ур.", "Пузырёк опыта", false
      );
      II1Il11l111II11IIl(
         var0,
         "cursed_soul",
         "Проклятая душа",
         I1Il1lIll.lII1l11111III11lIIl11l1l,
         l11llI1Ill1IllIIlI1lllIIlIII("Проклятая душа"),
         "Проклятая душа",
         false,
         false
      );
      II1Il11l111II11IIl(var0, "beacon", "Маяк", Items.BEACON, true);
      II1Il11l111II11IIl(var0, "golden_apple_ench", "Зачарованное золотое яблоко", Items.ENCHANTED_GOLDEN_APPLE, true);
      II1Il11l111II11IIl(var0, "elytra", "Элитры", Items.ELYTRA, true);
      II1Il11l111II11IIl(var0, "totem", "Тотем бессмертия", Items.TOTEM_OF_UNDYING, false);
      II1Il11l111II11IIl(var0, "nether_star", "Звезда Незера", Items.NETHER_STAR, false);
      var0.removeIf(var0x -> var0x.lI1lIl11Il111I() == null);
      return var0;
   }

   private static void II1Il11l111II11IIl(List<lI11l1lIlIlI1l> var0, String var1, String var2, I1Il1lIll var3, Item var4, String var5, boolean var6) {
      II1Il11l111II11IIl(var0, var1, var2, var3, var4, var5, var2, var6);
   }

   private static ItemFilter l11llI1Ill1IllIIlI1lllIIlIII(String var0) {
      for (ItemFilter var2 : II1Il11l111II11IIl.l1I1IlllIlI().I1l1llll1llIlIl1II11II_R1().Illl1IlIlI1Il11ll11()) {
         if (var0.equalsIgnoreCase(var2.l1llIlll1IIIIll11l1l11lII()) || var0.equalsIgnoreCase(var2.PreRenderTickEvent())) {
            return var2;
         }
      }

      return null;
   }

   private static String ll11Il11Il1lIlII1IlIIlIl(String var0) {
      return Integer.toHexString(var0.toLowerCase().hashCode());
   }

   public static lI11l1lIlIlI1l II1Il11l111II11IIl(ItemStack var0, ll1lI111IIIIIIIlIl11I11II var1) {
      if (var0 != null && !var0.isEmpty()) {
         lI11l1lIlIlI1l var2 = null;

         for (lI11l1lIlIlI1l var4 : IIlI1lIlI1I1l1I11l1lII1IIlI()) {
            if (var1 == null ? var4.matches(var0) : var4.l1I1IlllIlI(var0, var1.I1lIIII1III1lIlIl1l(var4))) {
               if (!var4.lII11l1IllI1IIllI111Il()) {
                  return var4;
               }

               if (var2 == null) {
                  var2 = var4;
               }
            }
         }

         return var2 != null && var0.contains(DataComponentTypes.CUSTOM_MODEL_DATA) ? null : var2;
      } else {
         return null;
      }
   }

   private static void II1Il11l111II11IIl(List<lI11l1lIlIlI1l> var0, String var1, String var2, Item var3, boolean var4) {
      II1Il11l111II11IIl(
         var0,
         var1,
         var2,
         I1Il1lIll.lII1l11111III11lIIl11l1l,
         new ItemFilter(var3.getDefaultStack(), var2, ItemFilter.II1Il11l111II11IIl.Il11I1III1l),
         var2,
         var4,
         false
      );
   }

   private lll111ll1I1l11l1() {
   }

   private static void II1Il11l111II11IIl(List<lI11l1lIlIlI1l> var0, String var1, String var2, float var3) {
      II1Il11l111II11IIl(
         var0,
         var1,
         var2,
         I1Il1lIll.l1l11ll11I1111lI1II1ll1,
         new IlIlII1l1lI1I1l1III1llllI1111(Items.TOTEM_OF_UNDYING, var2, ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l, var3),
         var2,
         true,
         false
      );
   }

   public static synchronized List<lI11l1lIlIlI1l> IIlI1lIlI1I1l1I11l1lII1IIlI() {
      if (__avt == 23070) {
         if (lIl1lllI1l1I1IllI1 == null) {
            lIl1lllI1l1I1IllI1 = Collections.unmodifiableList(build());
         }

         return lIl1lllI1l1I1IllI1;
      } else {
         throw new IllegalStateException();
      }
   }

   private static void II1Il11l111II11IIl(
      List<lI11l1lIlIlI1l> var0, String var1, String var2, I1Il1lIll var3, Item var4, String var5, String var6, boolean var7
   ) {
      II1Il11l111II11IIl(
         var0,
         var1,
         var2,
         var3,
         new Illll1l1l1Il(var4, var6, ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l, var5),
         var6,
         var7,
         false
      );
   }

   private static void II1Il11l111II11IIl(
      List<lI11l1lIlIlI1l> var0, String var1, String var2, I1Il1lIll var3, ItemFilter var4, String var5, boolean var6, boolean var7
   ) {
      var0.add(new lI11l1lIlIlI1l(var1, var2, var3, var4, var5, var6, var7));
   }

   public static lI11l1lIlIlI1l lIllll1l1II1Il1Il(ItemStack var0) {
      return II1Il11l111II11IIl(var0, null);
   }
}
