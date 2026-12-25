package org.zenith.client.modules.impl.player;

import java.util.Locale;
import java.util.Set;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.block.SkullBlock;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.ItemTags;
import org.zenith.Il111IlI1lI1I1IIIl11lll11l1I;

public enum l1I1IlllIlI {
   l11l111lIllIl11IIlIlI("donate", 6, "донат", "donate", "голов", "шар", "сфер"),
   lIlI11IlIl11llI1ll11IIII("enchanted", 5, "чарк", "зачар", "enchant", "книг"),
   ll1lll1l1lIllll11lI("shulkers", 4, "шалк", "shulker"),
   ll1llIlIIl11I("valuables", 1, "ценн", "valuab", "тотем", "сокров"),
   l1ll111Ill1l11lIl11l1("potions", 6, "зель", "potion", "пузыр", "алхим"),
   lllII1I1Il1111I1lIIl1II1ll11I1("food", 1, "еда", "еды", "food", "жратв", "хавк"),
   II1ll1I1IIlIIl111lllIIlII1lI("armor", 3, "брон", "доспех", "armor", "armour"),
   lI1l11l111("weapons", 7, "оруж", "weapon", "меч", "лук", "пвп", "pvp"),
   III11I1l111IlII1lI1lI1IllIIl("tools", 3, "инстр", "tool", "кирк"),
   I1llIlll11I("ores", 3, "руд", "ресурс", "ore", "ingot", "слит"),
   l1lII1IIlIlI1ll1III1I1("redstone", 7, "редст", "redstone", "механ"),
   lll1I1IllIIlIIl11ll1ll1I1l("wood", 1, "дерев", "древес", "wood", "доск", "брев"),
   lIIll1l1Ill11("farm", 2, "ферм", "растен", "семен", "семян", "farm", "plant", "seed", "цвет"),
   l1I11lII1ll111I1("mobs", 5, "моб", "mob", "дроп"),
   IIlll111lIIlll1lllII1("blocks", 0, "блок", "block", "строй", "build"),
   lIIIIIl11IllII("misc", 0, "разн", "misc", "прочее", "other", "мусор", "всяк");

   private final String lIl1ll1lllI111I;
   private final int colorIndex;
   private final String[] lIIlI1l1l1lllI1;
   private static final Set<String> lIl1IllI1IlIII = Set.of(
      "totem_of_undying",
      "enchanted_golden_apple",
      "golden_apple",
      "elytra",
      "nether_star",
      "heart_of_the_sea",
      "beacon",
      "dragon_egg",
      "dragon_head",
      "netherite_ingot",
      "netherite_block",
      "netherite_scrap",
      "ancient_debris",
      "diamond",
      "diamond_block",
      "emerald_block",
      "experience_bottle",
      "trial_key",
      "ominous_trial_key",
      "heavy_core"
   );
   private static final Set<String> IIIIIlII1I11l = Set.of(
      "bow", "crossbow", "trident", "mace", "arrow", "spectral_arrow", "tipped_arrow", "end_crystal", "firework_rocket", "wind_charge"
   );
   private static final Set<String> llIl1lll1lI1llIll1ll = Set.of("shield", "turtle_helmet", "elytra", "wolf_armor");
   private static final Set<String> l1IIIl1IIIl = Set.of("saddle", "carved_pumpkin");
   private static final Set<String> l1llIl1111Ill1lll111IllIII11 = Set.of(
      "fishing_rod",
      "flint_and_steel",
      "brush",
      "bucket",
      "compass",
      "recovery_compass",
      "clock",
      "spyglass",
      "lead",
      "name_tag",
      "carrot_on_a_stick",
      "warped_fungus_on_a_stick",
      "shears"
   );
   private static final Set<String> II1111I1lI1l1llI = Set.of(
      "diamond",
      "emerald",
      "coal",
      "charcoal",
      "lapis_lazuli",
      "redstone",
      "quartz",
      "netherite_scrap",
      "ancient_debris",
      "amethyst_shard",
      "glowstone_dust",
      "diamond_block",
      "emerald_block",
      "coal_block",
      "lapis_block",
      "iron_block",
      "gold_block",
      "copper_block",
      "netherite_block",
      "quartz_block",
      "raw_iron_block",
      "raw_gold_block",
      "raw_copper_block"
   );
   private static final Set<String> I1IIII1l111I1l11 = Set.of(
      "repeater",
      "comparator",
      "piston",
      "sticky_piston",
      "observer",
      "hopper",
      "dropper",
      "dispenser",
      "lever",
      "tripwire_hook",
      "daylight_detector",
      "target",
      "tnt",
      "note_block",
      "crafter",
      "sculk_sensor",
      "calibrated_sculk_sensor",
      "redstone_torch",
      "redstone_lamp",
      "redstone_block",
      "slime_block",
      "honey_block",
      "rail",
      "powered_rail",
      "detector_rail",
      "activator_rail",
      "lightning_rod",
      "redstone"
   );
   private static final Set<String> lII111lI1Ill11IllIl11I = Set.of(
      "wheat",
      "sugar_cane",
      "bamboo",
      "bone_meal",
      "pumpkin",
      "melon",
      "cocoa_beans",
      "nether_wart",
      "kelp",
      "cactus",
      "hay_block",
      "vine",
      "lily_pad",
      "sweet_berries",
      "glow_berries",
      "moss_block",
      "dried_kelp_block",
      "pitcher_pod",
      "torchflower_seeds"
   );
   private static final Set<String> Il1I1I1Ill11II = Set.of(
      "string",
      "bone",
      "gunpowder",
      "rotten_flesh",
      "spider_eye",
      "ender_pearl",
      "slime_ball",
      "blaze_rod",
      "blaze_powder",
      "ghast_tear",
      "leather",
      "feather",
      "ink_sac",
      "glow_ink_sac",
      "phantom_membrane",
      "rabbit_hide",
      "rabbit_foot",
      "prismarine_shard",
      "prismarine_crystals",
      "shulker_shell",
      "magma_cream",
      "breeze_rod",
      "armadillo_scute",
      "turtle_scute",
      "honeycomb",
      "egg",
      "nautilus_shell",
      "echo_shard",
      "ender_eye"
   );
   private static final int __avt = __aetherealVaultGate();

   public boolean III1lII1lI1llIlllIl11lI1I1I1l1(ItemStack var1) {
      return this.II1Il11l111II11IIl(var1, Il111IlI1lI1I1IIIl11lll11l1I.II1Il11l111II11IIl(var1.getItem()), var1.getItem() instanceof BlockItem);
   }

   public static l1I1IlllIlI IIIIlIllI1111I1lIl(ItemStack var0) {
      String var1 = Il111IlI1lI1I1IIIl11lll11l1I.II1Il11l111II11IIl(var0.getItem());
      boolean var2 = var0.getItem() instanceof BlockItem;

      for (l1I1IlllIlI var6 : values()) {
         if (var6.II1Il11l111II11IIl(var0, var1, var2)) {
            return var6;
         }
      }

      return lIIIIIl11IllII;
   }

   private boolean I1ahI1(ItemStack var1) {
      return false;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static boolean l11I11IIlIlI(ItemStack var0) {
      return var0.isOf(Items.PLAYER_HEAD)
         ? true
         : var0.getItem() instanceof BlockItem var1
            && var1.getBlock() instanceof SkullBlock
            && (var0.contains(DataComponentTypes.CUSTOM_NAME) || HookManager(var0));
   }

   l1I1IlllIlI(String var3, int var4, String... var5) {
      this.lIl1ll1lllI111I = var3;
      this.colorIndex = var4;
      this.lIIlI1l1l1lllI1 = var5;
   }

   public static boolean HookManager(ItemStack var0) {
      LoreComponent var1 = (LoreComponent)var0.get(DataComponentTypes.LORE);
      return var1 != null && !var1.lines().isEmpty();
   }

   public int lI1I1I1llIIll1I1llll1II1IlI() {
      return this.colorIndex;
   }

   public static l1I1IlllIlI lI1Il11I1IIlII1IIIlI111lI11(String var0) {
      String var1 = var0.toLowerCase(Locale.ROOT);

      for (l1I1IlllIlI var5 : values()) {
         for (String var9 : var5.lIIlI1l1l1lllI1) {
            if (var1.contains(var9)) {
               return var5;
            }
         }
      }

      return null;
   }

   public static boolean lII1l1l11IllII1lIllIIlIlIIl111(ItemStack var0) {
      return l11I11IIlIlI(var0) || var0.contains(DataComponentTypes.CUSTOM_NAME) || HookManager(var0);
   }

   private boolean II1Il11l111II11IIl(ItemStack var1, String var2, boolean var3) {
      return switch (this) {
         case l11l111lIllIl11IIlIlI -> lII1l1l11IllII1lIllIIlIlIIl111(var1);
         case lIlI11IlIl11llI1ll11IIII -> EnchantmentHelper.hasEnchantments(var1);
         case ll1lll1l1lIllll11lI -> var3 && ((BlockItem)var1.getItem()).getBlock() instanceof ShulkerBoxBlock;
         case ll1llIlIIl11I -> lIl1IllI1IlIII.contains(var2);
         case l1ll111Ill1l11lIl11l1 -> var1.isOf(Items.POTION)
            || var1.isOf(Items.SPLASH_POTION)
            || var1.isOf(Items.LINGERING_POTION)
            || var1.isOf(Items.EXPERIENCE_BOTTLE);
         case lllII1I1Il1111I1lIIl1II1ll11I1 -> var1.contains(DataComponentTypes.FOOD);
         case II1ll1I1IIlIIl111lllIIlII1lI -> !l1IIIl1IIIl.contains(var2)
            && (
               llIl1lll1lI1llIll1ll.contains(var2)
                  || var2.endsWith("_helmet")
                  || var2.endsWith("_chestplate")
                  || var2.endsWith("_leggings")
                  || var2.endsWith("_boots")
                  || var2.endsWith("_horse_armor")
                  || !var3 && var1.contains(DataComponentTypes.EQUIPPABLE) && !var2.endsWith("_harness")
            );
         case lI1l11l111 -> var2.endsWith("_sword") || var2.endsWith("_spear") || IIIIIlII1I11l.contains(var2);
         case III11I1l111IlII1lI1lI1IllIIl -> l1llIl1111Ill1lll111IllIII11.contains(var2)
            || var2.endsWith("_bucket")
            || var1.contains(DataComponentTypes.TOOL) && !var2.endsWith("_sword") && !var2.endsWith("_spear") && !IIIIIlII1I11l.contains(var2);
         case I1llIlll11I -> var2.endsWith("_ore")
            || var2.startsWith("raw_")
            || var2.endsWith("_ingot")
            || var2.endsWith("_nugget")
            || II1111I1lI1l1llI.contains(var2);
         case l1lII1IIlIlI1ll1III1I1 -> I1IIII1l111I1l11.contains(var2) || var2.endsWith("_button") || var2.endsWith("_pressure_plate");
         case lll1I1IllIIlIIl11ll1ll1I1l -> var2.endsWith("_log")
            || var2.endsWith("_wood")
            || var2.endsWith("_planks")
            || var2.endsWith("_stem")
            || var2.endsWith("_hyphae")
            || var2.equals("stick")
            || var2.equals("bamboo_block")
            || var1.isIn(ItemTags.LOGS)
            || var1.isIn(ItemTags.PLANKS);
         case lIIll1l1Ill11 -> var2.endsWith("_seeds")
            || var2.endsWith("_sapling")
            || var2.endsWith("_propagule")
            || lII111lI1Ill11IllIl11I.contains(var2)
            || var1.isIn(ItemTags.SAPLINGS)
            || var1.isIn(ItemTags.FLOWERS);
         case l1I11lII1ll111I1 -> var2.endsWith("_spawn_egg") || Il1I1I1Ill11II.contains(var2);
         case IIlll111lIIlll1lllII1 -> var3;
         case lIIIIIl11IllII -> true;
      };
   }

   public String l11lII1lI1ll1II1IIl() {
      return "module.chestSorter.category." + this.lIl1ll1lllI111I;
   }
}
