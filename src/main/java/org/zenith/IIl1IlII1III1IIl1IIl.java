package org.zenith;

import java.util.ArrayList;
import java.util.List;
import lombok.Generated;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.potion.Potions;

public class IIl1IlII1III1IIl1IIl {
   private final ArrayList<ItemFilter> I11lI1lI1llI1ll1Il11111 = new ArrayList<>();
   private final ArrayList<ItemFilter> IllIllIlIIIIl1 = new ArrayList<>();
   private final ArrayList<ItemFilter> II1lIIllI1l1IIlIIII = new ArrayList<>();
   private final ArrayList<ItemFilter> l1lI1l11Il1lI1lII = new ArrayList<>();
   private static final int __avt = 23070;

   private String II1Il11l111II11IIl(ItemFilter var1) {
      if (__avt == 23070) {
         return var1.l1llIlll1IIIIll11l1l11lII() + var1.PreRenderTickEvent() + var1.lll1IIll1Il1lIIIIIllI11I1l1l1().name();
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public ArrayList<ItemFilter> MovementPacketEvent() {
      return this.I11lI1lI1llI1ll1Il11111;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Generated
   public ArrayList<ItemFilter> Ill1I111I1l1() {
      return this.l1lI1l11Il1lI1lII;
   }

   @Generated
   public ArrayList<ItemFilter> PostRenderTickEvent() {
      return this.II1lIIllI1l1IIlIIII;
   }

   private void init() {
      if (__avt == 23070) {
         List var1 = l1I1IIl111Il1l1l.l11II1IIl1IIlIll1IIl(
            "[EnchantVanilla [checked=minecraft:unbreaking, level=5], EnchantVanilla [checked=minecraft:protection, level=5], EnchantVanilla [checked=minecraft:fire_protection, level=5], EnchantVanilla [checked=minecraft:projectile_protection, level=5], EnchantVanilla [checked=minecraft:respiration, level=3], EnchantVanilla [checked=minecraft:mending, level=1], EnchantVanilla [checked=minecraft:blast_protection, level=5], EnchantVanilla [checked=minecraft:aqua_affinity, level=1]]"
         );
         l11IllI1I11 var2 = new l11IllI1I11(
            Items.NETHERITE_HELMET.getDefaultStack(), "Шлем крушителя", ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l
         );
         var1.forEach(var2::II1Il11l111II11IIl);
         List var3 = l1I1IIl111Il1l1l.l11II1IIl1IIlIll1IIl(
            "[EnchantVanilla [checked=minecraft:unbreaking, level=5], EnchantVanilla [checked=minecraft:projectile_protection, level=5], EnchantVanilla [checked=minecraft:protection, level=5], EnchantVanilla [checked=minecraft:fire_protection, level=5], EnchantVanilla [checked=minecraft:blast_protection, level=5], EnchantVanilla [checked=minecraft:mending, level=1]]"
         );
         l11IllI1I11 var4 = new l11IllI1I11(
            Items.NETHERITE_CHESTPLATE.getDefaultStack(), "Нагрудник Крушителя", ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l
         );
         var3.forEach(var4::II1Il11l111II11IIl);
         l11IllI1I11 var5 = new l11IllI1I11(
            Items.NETHERITE_LEGGINGS.getDefaultStack(), "Поножи Крушителя", ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l
         );
         var3.forEach(var5::II1Il11l111II11IIl);
         List var6 = l1I1IIl111Il1l1l.l11II1IIl1IIlIll1IIl(
            "[EnchantVanilla [checked=minecraft:unbreaking, level=5], EnchantVanilla [checked=minecraft:soul_speed, level=3], EnchantVanilla [checked=minecraft:protection, level=5], EnchantVanilla [checked=minecraft:fire_protection, level=5], EnchantVanilla [checked=minecraft:depth_strider, level=3], EnchantVanilla [checked=minecraft:feather_falling, level=4], EnchantVanilla [checked=minecraft:projectile_protection, level=5], EnchantVanilla [checked=minecraft:blast_protection, level=5], EnchantVanilla [checked=minecraft:mending, level=1]]"
         );
         l11IllI1I11 var7 = new l11IllI1I11(
            Items.NETHERITE_BOOTS.getDefaultStack(), "Ботинки Крушителя", ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l
         );
         var6.forEach(var7::II1Il11l111II11IIl);
         List var8 = l1I1IIl111Il1l1l.l11II1IIl1IIlIll1IIl(
            "[EnchantCustom [checked=oxidation, level=2], EnchantCustom [checked=detection, level=3], EnchantCustom [checked=poison, level=3], EnchantCustom [checked=vampirism, level=2], EnchantCustom [checked=skilled, level=3], EnchantVanilla [checked=minecraft:looting, level=5], EnchantVanilla [checked=minecraft:unbreaking, level=5], EnchantVanilla [checked=minecraft:fire_aspect, level=2], EnchantVanilla [checked=minecraft:sweeping_edge, level=3], EnchantVanilla [checked=minecraft:smite, level=7], EnchantVanilla [checked=minecraft:sharpness, level=7], EnchantVanilla [checked=minecraft:bane_of_arthropods, level=7], EnchantVanilla [checked=minecraft:mending, level=1]]"
         );
         l11IllI1I11 var9 = new l11IllI1I11(
            Items.NETHERITE_SWORD.getDefaultStack(), "Меч Крушителя", ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l
         );
         var8.forEach(var9::II1Il11l111II11IIl);
         List var10 = l1I1IIl111Il1l1l.l11II1IIl1IIlIll1IIl(
            "[EnchantCustom [checked=skilled, level=3], EnchantCustom [checked=smelting, level=1], EnchantCustom [checked=magnet, level=1], EnchantCustom [checked=pinger, level=1], EnchantCustom [checked=web, level=1], EnchantCustom [checked=buldozing, level=2], EnchantVanilla [checked=minecraft:unbreaking, level=5], EnchantVanilla [checked=minecraft:efficiency, level=10], EnchantVanilla [checked=minecraft:mending, level=1], EnchantVanilla [checked=minecraft:fortune, level=5]]"
         );
         l11IllI1I11 var11 = new l11IllI1I11(
            Items.NETHERITE_PICKAXE.getDefaultStack(), "Кирка Крушителя", ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l
         );
         var10.forEach(var11::II1Il11l111II11IIl);
         List var12 = l1I1IIl111Il1l1l.l11II1IIl1IIlIll1IIl(
            "[EnchantVanilla [checked=minecraft:unbreaking, level=3], EnchantVanilla [checked=minecraft:mending, level=1], EnchantVanilla [checked=minecraft:multishot, level=1], EnchantVanilla [checked=minecraft:piercing, level=5], EnchantVanilla [checked=minecraft:quick_charge, level=3]]"
         );
         l11IllI1I11 var13 = new l11IllI1I11(
            Items.CROSSBOW.getDefaultStack(), "Арбалет Крушителя", ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l
         );
         var12.forEach(var13::II1Il11l111II11IIl);
         List var14 = l1I1IIl111Il1l1l.l11II1IIl1IIlIll1IIl(
            "[EnchantCustom [checked=detection, level=3], EnchantCustom [checked=poison, level=3], EnchantCustom [checked=demolishing, level=1], EnchantCustom [checked=returning, level=1], EnchantCustom [checked=oxidation, level=2], EnchantCustom [checked=pulling, level=2], EnchantCustom [checked=stupor, level=3], EnchantCustom [checked=vampirism, level=2], EnchantCustom [checked=skilled, level=3], EnchantCustom [checked=scout, level=3], EnchantVanilla [checked=minecraft:unbreaking, level=5], EnchantVanilla [checked=minecraft:fire_aspect, level=2], EnchantVanilla [checked=minecraft:loyalty, level=3], EnchantVanilla [checked=minecraft:impaling, level=5], EnchantVanilla [checked=minecraft:channeling, level=1], EnchantVanilla [checked=minecraft:sharpness, level=7], EnchantVanilla [checked=minecraft:mending, level=1]]"
         );
         l11IllI1I11 var15 = new l11IllI1I11(
            Items.TRIDENT.getDefaultStack(), "Трезубец Крушителя", ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l
         );
         var14.forEach(var15::II1Il11l111II11IIl);
         Illll1l1l1Il var16 = new Illll1l1l1Il(
            Items.DRIED_KELP, "Пласт", ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l, "Каст: Нерушимая стена"
         );
         Illll1l1l1Il var17 = new Illll1l1l1Il(
            Items.NETHERITE_SCRAP, "Трапка", ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l, "Каст: Нерушимая клетка"
         );
         Illll1l1l1Il var18 = new Illll1l1l1Il(
            Items.ENDER_EYE, "Дезориентация", ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l, "Каст: Звуковая волна"
         );
         Illll1l1l1Il var19 = new Illll1l1l1Il(
            Items.SUGAR, "Явная пыль", ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l, "Каст: Световая вспышка"
         );
         Illll1l1l1Il var20 = new Illll1l1l1Il(
            Items.PHANTOM_MEMBRANE, "Божья аура", ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l, "Каст: Божественная аура"
         );
         Illll1l1l1Il var21 = new Illll1l1l1Il(
            Items.SNOWBALL, "Снежок заморозка", ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l, "Каст: Ледяная сфера"
         );
         Illll1l1l1Il var22 = new Illll1l1l1Il(
            Items.TNT, "TNT - TIER WHITE", ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l, "в 10 раз сильнее обычного", "обсидиан"
         );
         Illll1l1l1Il var23 = new Illll1l1l1Il(
            Items.TNT, "TNT - TIER BLACK", ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l, "способен взорвать обсидиан"
         );
         Illll1l1l1Il var24 = new Illll1l1l1Il(
            Items.SOUL_LANTERN, "Проклятая душа", ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l, "Собирателя душ"
         );
         Illll1l1l1Il var25 = new Illll1l1l1Il(
            Items.FIRE_CHARGE, "Огненный шар", ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l, "Каст: Огненный шар"
         );
         Illll1l1l1Il var26 = new Illll1l1l1Il(
            Items.PAPER, "Драконий скин", ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l, "получаете Драконий скин"
         );
         SkullItemFilter var27 = new SkullItemFilter(
            "Сфера Титана",
            ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l,
            "ewogICJ0aW1lc3RhbXAiIDogMTc1MDM1NDQ1NTE5MiwKICAicHJvZmlsZUlkIiA6ICJkOTcwYzEzZTM4YWI0NzlhOTY1OGM1ZDQ1MjZkMTM0YiIsCiAgInByb2ZpbGVOYW1lIiA6ICJDcmltcHlMYWNlODUxMjciLAogICJzaWduYXR1cmVSZXF1aXJlZCIgOiB0cnVlLAogICJ0ZXh0dXJlcyIgOiB7CiAgICAiU0tJTiIgOiB7CiAgICAgICJ1cmwiIDogImh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvODFlOTY5ODQ1OGI3ODQxYzk2YWU0ZjI0ZWM4NGFlMDE3MjQxMDA2NDFjNTY0ZTJhN2IxODVmNDA2ZThlZDIzIiwKICAgICAgIm1ldGFkYXRhIiA6IHsKICAgICAgICAibW9kZWwiIDogInNsaW0iCiAgICAgIH0KICAgIH0KICB9Cn0="
         );
         SkullItemFilter var28 = new SkullItemFilter(
            "Сфера Ареса",
            ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l,
            "ewogICJ0aW1lc3RhbXAiIDogMTc1MDM0Mzc3NDI1NSwKICAicHJvZmlsZUlkIiA6ICJhYWMxYjA2OWNkMjE0NWE2ODNlNzQxNzE4MDcxMGU4MiIsCiAgInByb2ZpbGVOYW1lIiA6ICJqdXNhbXUiLAogICJzaWduYXR1cmVSZXF1aXJlZCIgOiB0cnVlLAogICJ0ZXh0dXJlcyIgOiB7CiAgICAiU0tJTiIgOiB7CiAgICAgICJ1cmwiIDogImh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYzE2YWRjNmJhZmNiNTdmZDcwN2RlZTdkZDZhNzM2ZmUxMjY3MTFkNTNhMWZkNmNlNzg5ZGE0MWIzYmUxM2YyYSIsCiAgICAgICJtZXRhZGF0YSIgOiB7CiAgICAgICAgIm1vZGVsIiA6ICJzbGltIgogICAgICB9CiAgICB9CiAgfQp9"
         );
         SkullItemFilter var29 = new SkullItemFilter(
            "Сфера Афины",
            ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l,
            "ewogICJ0aW1lc3RhbXAiIDogMTc1MDM0Mzg2MTE4NywKICAicHJvZmlsZUlkIiA6ICJlZGUyYzdhMGFjNjM0MTNiYjA5ZDNmMGJlZTllYzhlYyIsCiAgInByb2ZpbGVOYW1lIiA6ICJTcGhlcmVBdGhlbmEiLAogICJzaWduYXR1cmVSZXF1aXJlZCIgOiB0cnVlLAogICJ0ZXh0dXJlcyIgOiB7CiAgICAiU0tJTiIgOiB7CiAgICAgICJ1cmwiIDogImh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOTNmOWVlZGEzYmEyM2ZlMTQyM2M0MDM2ZTdkZDBhNzQ0NjFkZmY5NmJhZGM1YjJmMmI5ZmFhN2NjMTZmMzgyZiIsCiAgICAgICJtZXRhZGF0YSIgOiB7CiAgICAgICAgIm1vZGVsIiA6ICJzbGltIgogICAgICB9CiAgICB9CiAgfQp9"
         );
         SkullItemFilter var30 = new SkullItemFilter(
            "Сфера Бестии",
            ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l,
            "ewogICJ0aW1lc3RhbXAiIDogMTc1MDM0MzgzNDkzMCwKICAicHJvZmlsZUlkIiA6ICI1MzUzNWIxN2M0ZDY0NWQ0YWUwY2U2ZjM4Zjk0NTFjYSIsCiAgInByb2ZpbGVOYW1lIiA6ICJVYml2aXMiLAogICJzaWduYXR1cmVSZXF1aXJlZCIgOiB0cnVlLAogICJ0ZXh0dXJlcyIgOiB7CiAgICAiU0tJTiIgOiB7CiAgICAgICJ1cmwiIDogImh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNTQxMWFjMTczODFiOWZjZTliYWIzYzcyYWZkYjdmMTk4NTcwZGFmNDczMmJkODExZDMxYzIyN2Q4MGZhMzliMSIsCiAgICAgICJtZXRhZGF0YSIgOiB7CiAgICAgICAgIm1vZGVsIiA6ICJzbGltIgogICAgICB9CiAgICB9CiAgfQp9"
         );
         SkullItemFilter var31 = new SkullItemFilter(
            "Сфера Гидры",
            ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l,
            "ewogICJ0aW1lc3RhbXAiIDogMTc1MDI3ODUzMjE4MywKICAicHJvZmlsZUlkIiA6ICI1OGZmZWI5NTMxNGQ0ODcwYTQwYjVjYjQyZDRlYTU5OCIsCiAgInByb2ZpbGVOYW1lIiA6ICJTa2luREJuZXQiLAogICJzaWduYXR1cmVSZXF1aXJlZCIgOiB0cnVlLAogICJ0ZXh0dXJlcyIgOiB7CiAgICAiU0tJTiIgOiB7CiAgICAgICJ1cmwiIDogImh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvM2UzYzExOGQ2OTZkOTEwZTU0ZGUwMmNhNGQ4MDc1NDNmOWIxOGMwMDhjOTgzOGQyZmY2OTM3NzYyMmZiMWQzMiIsCiAgICAgICJtZXRhZGF0YSIgOiB7CiAgICAgICAgIm1vZGVsIiA6ICJzbGltIgogICAgICB9CiAgICB9CiAgfQp9"
         );
         SkullItemFilter var32 = new SkullItemFilter(
            "Сфера Икара",
            ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l,
            "ewogICJ0aW1lc3RhbXAiIDogMTc1MDI3ODU4MjQ5MSwKICAicHJvZmlsZUlkIiA6ICJhZWNkODIxZTQyYzE0ZDJlOThmNTA1OTg1MWI5OWMzNyIsCiAgInByb2ZpbGVOYW1lIiA6ICJSb2RyaVgyMDc1IiwKICAic2lnbmF0dXJlUmVxdWlyZWQiIDogdHJ1ZSwKICAidGV4dHVyZXMiIDogewogICAgIlNLSU4iIDogewogICAgICAidXJsIiA6ICJodHRwOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlL2M2ODAzZTZkNTY2N2EyZDYxMDYyOGJjM2IzMmY4NjNjZGE0OTVjNDY1NjE2ZGU2NTVjYjMyOTkzM2I2MWFmNzciLAogICAgICAibWV0YWRhdGEiIDogewogICAgICAgICJtb2RlbCIgOiAic2xpbSIKICAgICAgfQogICAgfQogIH0KfQ=="
         );
         SkullItemFilter var33 = new SkullItemFilter(
            "Сфера Сатира",
            ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l,
            "ewogICJ0aW1lc3RhbXAiIDogMTc1MDI3ODYwODUyOCwKICAicHJvZmlsZUlkIiA6ICJkMTQ4NjFiM2UwZmM0Njk5OTFlMTcyNTllMzdiZjZhZCIsCiAgInByb2ZpbGVOYW1lIiA6ICJyYXhpdG9jbCIsCiAgInNpZ25hdHVyZVJlcXVpcmVkIiA6IHRydWUsCiAgInRleHR1cmVzIiA6IHsKICAgICJTS0lOIiA6IHsKICAgICAgInVybCIgOiAiaHR0cDovL3RleHR1cmVzLm1pbmVjcmFmdC5uZXQvdGV4dHVyZS83NzFhOWE0OThiNGZhNWVjNDkzNjJmOWJjODhlZGE0ZjUyYjA0ZGU0OWQ3NWFhM2NhMzMyYTFmZWExYWEwZTU3IiwKICAgICAgIm1ldGFkYXRhIiA6IHsKICAgICAgICAibW9kZWwiIDogInNsaW0iCiAgICAgIH0KICAgIH0KICB9Cn0="
         );
         SkullItemFilter var34 = new SkullItemFilter(
            "Сфера Хаоса",
            ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l,
            "ewogICJ0aW1lc3RhbXAiIDogMTc1MDI3ODY0MTkwMCwKICAicHJvZmlsZUlkIiA6ICIxNzRjZmRiNGEzY2I0M2I1YmZjZGU0MjRjM2JiMmM2ZSIsCiAgInByb2ZpbGVOYW1lIiA6ICJtYXJhZWwxOCIsCiAgInNpZ25hdHVyZVJlcXVpcmVkIiA6IHRydWUsCiAgInRleHR1cmVzIiA6IHsKICAgICJTS0lOIiA6IHsKICAgICAgInVybCIgOiAiaHR0cDovL3RleHR1cmVzLm1pbmVjcmFmdC5uZXQvdGV4dHVyZS9lN2E3YWU3Y2RjZjYxNmU4YjdhNDIyMWE2MjFiMjQzNTc1M2M2MGVkNmEyNThlYTA2MGRhZTMwMDJmZmU5ZTI4IiwKICAgICAgIm1ldGFkYXRhIiA6IHsKICAgICAgICAibW9kZWwiIDogInNsaW0iCiAgICAgIH0KICAgIH0KICB9Cn0="
         );
         SkullItemFilter var35 = new SkullItemFilter(
            "Сфера Эрида",
            ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l,
            "ewogICJ0aW1lc3RhbXAiIDogMTc1MDM0Mzg2MTE4NywKICAicHJvZmlsZUlkIiA6ICJlZGUyYzdhMGFjNjM0MTNiYjA5ZDNmMGJlZTllYzhlYyIsCiAgInByb2ZpbGVOYW1lIiA6ICJ0aGVEZXZKYWRlIiwKICAic2lnbmF0dXJlUmVxdWlyZWQiIDogdHJ1ZSwKICAidGV4dHVyZXMiIDogewogICAgIlNLSU4iIDogewogICAgICAidXJsIiA6ICJodHRwOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlLzZlNGUyZjEwNDdmM2VjNmU5ZTQ1OTE4NDczOWUzM2I3YzFmYzYzYWQ4MjAyYmRhYjlmMDI0NTA4YWRkMjNlNWIiLAogICAgICAibWV0YWRhdGEiIDogewogICAgICAgICJtb2RlbCIgOiAic2xpbSIKICAgICAgfQogICAgfQogIH0KfQ=="
         );
         IlIlII1l1lI1I1l1III1llllI1111 var36 = new IlIlII1l1lI1I1l1III1llllI1111(
            Items.TOTEM_OF_UNDYING, "Талисман Мрака", ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l, 1.0F
         );
         IlIlII1l1lI1I1l1III1llllI1111 var37 = new IlIlII1l1lI1I1l1III1llllI1111(
            Items.TOTEM_OF_UNDYING, "Талисман Вихря", ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l, 2.0F
         );
         IlIlII1l1lI1I1l1III1llllI1111 var38 = new IlIlII1l1lI1I1l1III1llllI1111(
            Items.TOTEM_OF_UNDYING, "Талисман Демона", ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l, 3.0F
         );
         IlIlII1l1lI1I1l1III1llllI1111 var39 = new IlIlII1l1lI1I1l1III1llllI1111(
            Items.TOTEM_OF_UNDYING, "Талисман Раздора", ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l, 4.0F
         );
         IlIlII1l1lI1I1l1III1llllI1111 var40 = new IlIlII1l1lI1I1l1III1llllI1111(
            Items.TOTEM_OF_UNDYING, "Талисман Ярости", ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l, 5.0F
         );
         IlIlII1l1lI1I1l1III1llllI1111 var41 = new IlIlII1l1lI1I1l1III1llllI1111(
            Items.TOTEM_OF_UNDYING, "Талисман Крушителя", ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l, 6.0F
         );
         IlIlII1l1lI1I1l1III1llllI1111 var42 = new IlIlII1l1lI1I1l1III1llllI1111(
            Items.TOTEM_OF_UNDYING, "Талисман Карателя", ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l, 7.0F
         );
         IlIlII1l1lI1I1l1III1llllI1111 var43 = new IlIlII1l1lI1I1l1III1llllI1111(
            Items.TOTEM_OF_UNDYING, "Талисман Тирана", ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l, 8.0F
         );
         IlIlII1l1lI1I1l1III1llllI1111 var44 = new IlIlII1l1lI1I1l1III1llllI1111(
            Items.TOTEM_OF_UNDYING, "Нишевый Талисман", ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l, 12.0F
         );
         l1IIIIl1lII1IlIIIll1 var45 = new l1IIIIl1lII1IlIIIll1(
            Items.SPLASH_POTION,
            "Зелье Ассасина",
            ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l,
            3355443,
            "minecraft:strength@3",
            "minecraft:speed@2",
            "minecraft:haste@0",
            "minecraft:instant_damage@1"
         );
         l1IIIIl1lII1IlIIIll1 var46 = new l1IIIIl1lII1IlIIIll1(
            Items.SPLASH_POTION,
            "Зелье Палладина",
            ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l,
            65535,
            "minecraft:resistance@0",
            "minecraft:fire_resistance@0",
            "minecraft:health_boost@2",
            "minecraft:invisibility@0"
         );
         l1IIIIl1lII1IlIIIll1 var47 = new l1IIIIl1lII1IlIIIll1(
            Items.SPLASH_POTION,
            "Зелье Радиации",
            ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l,
            3329330,
            "minecraft:poison@1",
            "minecraft:wither@1",
            "minecraft:slowness@2",
            "minecraft:hunger@4",
            "minecraft:glowing@0"
         );
         l1IIIIl1lII1IlIIIll1 var48 = new l1IIIIl1lII1IlIIIll1(
            Items.SPLASH_POTION,
            "Святая вода",
            ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l,
            16777215,
            "minecraft:regeneration@1",
            "minecraft:invisibility@1",
            "minecraft:instant_health@1"
         );
         l1IIIIl1lII1IlIIIll1 var49 = new l1IIIIl1lII1IlIIIll1(
            Items.SPLASH_POTION,
            "Снотворное",
            ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l,
            255,
            "minecraft:weakness@1",
            "minecraft:mining_fatigue@1",
            "minecraft:wither@2",
            "minecraft:blindness@0"
         );
         l1IIIIl1lII1IlIIIll1 var50 = new l1IIIIl1lII1IlIIIll1(
            Items.SPLASH_POTION,
            "Хлопушка",
            ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l,
            16738740,
            "minecraft:slowness@9",
            "minecraft:speed@4",
            "minecraft:blindness@9",
            "minecraft:glowing@0"
         );
         l1IIIIl1lII1IlIIIll1 var51 = new l1IIIIl1lII1IlIIIll1(
            Items.POTION,
            "Сверх-Зелье",
            ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l,
            16777215,
            "minecraft:invisibility@1",
            "minecraft:strength@2",
            "minecraft:speed@2"
         );
         l1IIIIl1lII1IlIIIll1 var52 = new l1IIIIl1lII1IlIIIll1(
            Items.TIPPED_ARROW,
            "Стрела обледенения",
            ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l,
            65535,
            "minecraft:slowness@9",
            "minecraft:mining_fatigue@2"
         );
         l1IIIIl1lII1IlIIIll1 var53 = new l1IIIIl1lII1IlIIIll1(
            Items.TIPPED_ARROW,
            "Стрела Зевса",
            ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l,
            16776960,
            "minecraft:instant_damage@1",
            "minecraft:slowness@2"
         );
         l1IIIIl1lII1IlIIIll1 var54 = new l1IIIIl1lII1IlIIIll1(
            Items.TIPPED_ARROW,
            "Кровавая стрела",
            ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l,
            16711680,
            "minecraft:weakness@2",
            "minecraft:blindness@0",
            "minecraft:mining_fatigue@0",
            "minecraft:nausea@0"
         );
         l1IIIIl1lII1IlIIIll1 var55 = new l1IIIIl1lII1IlIIIll1(
            Items.TIPPED_ARROW,
            "Световая стрела",
            ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l,
            16777215,
            "minecraft:speed@4",
            "minecraft:haste@2",
            "minecraft:blindness@0"
         );
         l1IIIIl1lII1IlIIIll1 var56 = new l1IIIIl1lII1IlIIIll1(
            Items.TIPPED_ARROW,
            "Мучительная стрела",
            ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l,
            0,
            "minecraft:slowness@2",
            "minecraft:wither@2",
            "minecraft:poison@2"
         );
         l1IIIIl1lII1IlIIIll1 var57 = new l1IIIIl1lII1IlIIIll1(
            Items.TIPPED_ARROW,
            "Стрела терапии",
            ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l,
            65280,
            "minecraft:slowness@4",
            "minecraft:weakness@0",
            "minecraft:instant_health@0"
         );
         this.IllIllIlIIIIl1.add(var2);
         this.IllIllIlIIIIl1.add(var4);
         this.IllIllIlIIIIl1.add(var5);
         this.IllIllIlIIIIl1.add(var7);
         this.IllIllIlIIIIl1.add(var9);
         this.IllIllIlIIIIl1.add(var11);
         this.IllIllIlIIIIl1.add(var13);
         this.IllIllIlIIIIl1.add(var15);
         this.IllIllIlIIIIl1.add(var36);
         this.IllIllIlIIIIl1.add(var37);
         this.IllIllIlIIIIl1.add(var38);
         this.IllIllIlIIIIl1.add(var39);
         this.IllIllIlIIIIl1.add(var40);
         this.IllIllIlIIIIl1.add(var41);
         this.IllIllIlIIIIl1.add(var42);
         this.IllIllIlIIIIl1.add(var43);
         this.IllIllIlIIIIl1.add(var44);
         this.IllIllIlIIIIl1.add(var28);
         this.IllIllIlIIIIl1.add(var29);
         this.IllIllIlIIIIl1.add(var30);
         this.IllIllIlIIIIl1.add(var31);
         this.IllIllIlIIIIl1.add(var32);
         this.IllIllIlIIIIl1.add(var33);
         this.IllIllIlIIIIl1.add(var27);
         this.IllIllIlIIIIl1.add(var34);
         this.IllIllIlIIIIl1.add(var35);
         this.IllIllIlIIIIl1.add(var45);
         this.IllIllIlIIIIl1.add(var46);
         this.IllIllIlIIIIl1.add(var47);
         this.IllIllIlIIIIl1.add(var48);
         this.IllIllIlIIIIl1.add(var49);
         this.IllIllIlIIIIl1.add(var50);
         this.IllIllIlIIIIl1.add(var51);
         this.IllIllIlIIIIl1.add(var52);
         this.IllIllIlIIIIl1.add(var53);
         this.IllIllIlIIIIl1.add(var54);
         this.IllIllIlIIIIl1.add(var55);
         this.IllIllIlIIIIl1.add(var56);
         this.IllIllIlIIIIl1.add(var57);
         this.IllIllIlIIIIl1.add(var16);
         this.IllIllIlIIIIl1.add(var17);
         this.IllIllIlIIIIl1.add(var18);
         this.IllIllIlIIIIl1.add(var19);
         this.IllIllIlIIIIl1.add(var20);
         this.IllIllIlIIIIl1.add(var21);
         this.IllIllIlIIIIl1.add(var22);
         this.IllIllIlIIIIl1.add(var23);
         this.IllIllIlIIIIl1.add(var24);
         this.IllIllIlIIIIl1.add(var25);
         this.IllIllIlIIIIl1.add(var26);
         this.I11lI1lI1llI1ll1Il11111
            .add(
               new ItemFilter(
                  Items.ENCHANTED_GOLDEN_APPLE.getDefaultStack(), "Зачарованное золотое яблоко", ItemFilter.II1Il11l111II11IIl.Il11I1III1l
               )
            );
         this.I11lI1lI1llI1ll1Il11111
            .add(
               new ItemFilter(Items.GOLDEN_APPLE.getDefaultStack(), "Золотое яблоко", ItemFilter.II1Il11l111II11IIl.Il11I1III1l)
            );
         this.I11lI1lI1llI1ll1Il11111
            .add(new ItemFilter(Items.FIREWORK_ROCKET.getDefaultStack(), "Фейерверк", ItemFilter.II1Il11l111II11IIl.Il11I1III1l));
         this.I11lI1lI1llI1ll1Il11111
            .add(
               new ItemFilter(Items.GOLDEN_CARROT.getDefaultStack(), "Золотая морковь", ItemFilter.II1Il11l111II11IIl.Il11I1III1l)
            );
         this.I11lI1lI1llI1ll1Il11111
            .add(
               new ItemFilter(
                  Items.ENDER_PEARL.getDefaultStack(), "Эндер жемчуг", "Эндер-жемчуг", ItemFilter.II1Il11l111II11IIl.Il11I1III1l
               )
            );
         this.I11lI1lI1llI1ll1Il11111
            .add(new ItemFilter(Items.CHORUS_FRUIT.getDefaultStack(), "Плод хоруса", ItemFilter.II1Il11l111II11IIl.Il11I1III1l));
         this.I11lI1lI1llI1ll1Il11111
            .add(
               new ItemFilter(
                  Items.TOTEM_OF_UNDYING.getDefaultStack(), "Тотем бессмертия", ItemFilter.II1Il11l111II11IIl.Il11I1III1l
               )
            );
         this.I11lI1lI1llI1ll1Il11111
            .add(
               new ItemFilter(
                  Items.EXPERIENCE_BOTTLE.getDefaultStack(), "Пузырёк опыта", ItemFilter.II1Il11l111II11IIl.Il11I1III1l
               )
            );
         this.I11lI1lI1llI1ll1Il11111
            .add(new ItemFilter(Items.ELYTRA.getDefaultStack(), "Элитры", ItemFilter.II1Il11l111II11IIl.Il11I1III1l));
         this.I11lI1lI1llI1ll1Il11111
            .add(
               new PotionItemFilter(
                  Items.POTION, Potions.TURTLE_MASTER, "Зелье черепашьей мощи", ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1
               )
            );
         this.I11lI1lI1llI1ll1Il11111
            .add(
               new ItemFilter(
                  Items.CONDUIT.getDefaultStack(), "Артефакт", ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1
               )
            );
         var1 = l1I1IIl111Il1l1l.l11II1IIl1IIlIll1IIl(
            "[EnchantCustom [checked=enchantments:impenetrable-enchant-custom, level=2], EnchantCustom [checked=minecraft:aqua_affinity, level=1], EnchantCustom [checked=minecraft:blast_protection, level=5], EnchantCustom [checked=minecraft:fire_protection, level=5], EnchantCustom [checked=minecraft:projectile_protection, level=5], EnchantCustom [checked=minecraft:protection, level=5], EnchantCustom [checked=minecraft:respiration, level=3], EnchantCustom [checked=minecraft:unbreaking, level=5], EnchantVanilla [checked=minecraft:aqua_affinity, level=1], EnchantVanilla [checked=minecraft:blast_protection, level=5], EnchantVanilla [checked=minecraft:fire_protection, level=5], EnchantVanilla [checked=minecraft:respiration, level=3], EnchantVanilla [checked=minecraft:projectile_protection, level=5], EnchantVanilla [checked=minecraft:protection, level=5], EnchantVanilla [checked=minecraft:unbreaking, level=5]]"
         );
         var2 = new l11IllI1I11(
            Items.NETHERITE_HELMET.getDefaultStack(), "Шлем infinity", ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1
         );
         var1.forEach(var2::II1Il11l111II11IIl);
         var3 = l1I1IIl111Il1l1l.l11II1IIl1IIlIll1IIl(
            "[EnchantCustom [checked=enchantments:impenetrable-enchant-custom, level=2], EnchantCustom [checked=minecraft:blast_protection, level=5], EnchantCustom [checked=minecraft:fire_protection, level=5], EnchantCustom [checked=minecraft:projectile_protection, level=5], EnchantCustom [checked=minecraft:protection, level=5], EnchantCustom [checked=minecraft:unbreaking, level=5], EnchantVanilla [checked=minecraft:projectile_protection, level=5], EnchantVanilla [checked=minecraft:protection, level=5], EnchantVanilla [checked=minecraft:unbreaking, level=5], EnchantVanilla [checked=minecraft:blast_protection, level=5], EnchantVanilla [checked=minecraft:fire_protection, level=5]]"
         );
         var4 = new l11IllI1I11(
            Items.NETHERITE_CHESTPLATE.getDefaultStack(), "Нагрудник infinity", ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1
         );
         var3.forEach(var4::II1Il11l111II11IIl);
         List var79 = l1I1IIl111Il1l1l.l11II1IIl1IIlIll1IIl(
            "[EnchantCustom [checked=enchantments:impenetrable-enchant-custom, level=2], EnchantCustom [checked=minecraft:blast_protection, level=5], EnchantCustom [checked=minecraft:fire_protection, level=5], EnchantCustom [checked=minecraft:projectile_protection, level=5], EnchantCustom [checked=minecraft:protection, level=5], EnchantCustom [checked=minecraft:unbreaking, level=5], EnchantVanilla [checked=minecraft:blast_protection, level=5], EnchantVanilla [checked=minecraft:fire_protection, level=5], EnchantVanilla [checked=minecraft:projectile_protection, level=5], EnchantVanilla [checked=minecraft:protection, level=5], EnchantVanilla [checked=minecraft:unbreaking, level=5]]"
         );
         l11IllI1I11 var80 = new l11IllI1I11(
            Items.NETHERITE_LEGGINGS.getDefaultStack(), "Штаны infinity", ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1
         );
         var79.forEach(var80::II1Il11l111II11IIl);
         List var81 = l1I1IIl111Il1l1l.l11II1IIl1IIlIll1IIl(
            "[EnchantCustom [checked=enchantments:impenetrable-enchant-custom, level=2], EnchantCustom [checked=minecraft:blast_protection, level=5], EnchantCustom [checked=minecraft:depth_strider, level=3], EnchantCustom [checked=minecraft:feather_falling, level=4], EnchantCustom [checked=minecraft:fire_protection, level=5], EnchantCustom [checked=minecraft:projectile_protection, level=5], EnchantCustom [checked=minecraft:protection, level=5], EnchantCustom [checked=minecraft:soul_speed, level=3], EnchantCustom [checked=minecraft:unbreaking, level=5], EnchantVanilla [checked=minecraft:blast_protection, level=5], EnchantVanilla [checked=minecraft:depth_strider, level=3], EnchantVanilla [checked=minecraft:feather_falling, level=4], EnchantVanilla [checked=minecraft:fire_protection, level=5], EnchantVanilla [checked=minecraft:projectile_protection, level=5], EnchantVanilla [checked=minecraft:protection, level=5], EnchantVanilla [checked=minecraft:soul_speed, level=3], EnchantVanilla [checked=minecraft:unbreaking, level=5]]"
         );
         l11IllI1I11 var82 = new l11IllI1I11(
            Items.NETHERITE_BOOTS.getDefaultStack(), "Ботинки infinity", ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1
         );
         var81.forEach(var82::II1Il11l111II11IIl);
         List var83 = l1I1IIl111Il1l1l.l11II1IIl1IIlIll1IIl(
            "[EnchantCustom [checked=enchantments:impenetrable-enchant-custom, level=1], EnchantCustom [checked=minecraft:aqua_affinity, level=1], EnchantCustom [checked=minecraft:blast_protection, level=5], EnchantCustom [checked=minecraft:fire_protection, level=5], EnchantCustom [checked=minecraft:projectile_protection, level=5], EnchantCustom [checked=minecraft:protection, level=5], EnchantCustom [checked=minecraft:respiration, level=3], EnchantCustom [checked=minecraft:unbreaking, level=5], EnchantVanilla [checked=minecraft:aqua_affinity, level=1], EnchantVanilla [checked=minecraft:blast_protection, level=5], EnchantVanilla [checked=minecraft:fire_protection, level=5], EnchantVanilla [checked=minecraft:respiration, level=3], EnchantVanilla [checked=minecraft:projectile_protection, level=5], EnchantVanilla [checked=minecraft:protection, level=5], EnchantVanilla [checked=minecraft:unbreaking, level=5]]"
         );
         l11IllI1I11 var84 = new l11IllI1I11(
            Items.NETHERITE_HELMET.getDefaultStack(), "Шлем eternity", ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1
         );
         var83.forEach(var84::II1Il11l111II11IIl);
         List var85 = l1I1IIl111Il1l1l.l11II1IIl1IIlIll1IIl(
            "[EnchantCustom [checked=enchantments:impenetrable-enchant-custom, level=1], EnchantCustom [checked=minecraft:blast_protection, level=5], EnchantCustom [checked=minecraft:fire_protection, level=5], EnchantCustom [checked=minecraft:projectile_protection, level=5], EnchantCustom [checked=minecraft:protection, level=5], EnchantCustom [checked=minecraft:unbreaking, level=5], EnchantVanilla [checked=minecraft:projectile_protection, level=5], EnchantVanilla [checked=minecraft:protection, level=5], EnchantVanilla [checked=minecraft:unbreaking, level=5], EnchantVanilla [checked=minecraft:blast_protection, level=5], EnchantVanilla [checked=minecraft:fire_protection, level=5]]"
         );
         l11IllI1I11 var86 = new l11IllI1I11(
            Items.NETHERITE_CHESTPLATE.getDefaultStack(), "Нагрудник eternity", ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1
         );
         var85.forEach(var86::II1Il11l111II11IIl);
         var13 = new l11IllI1I11(
            Items.NETHERITE_LEGGINGS.getDefaultStack(), "Штаны eternity", ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1
         );
         var85.forEach(var13::II1Il11l111II11IIl);
         var14 = l1I1IIl111Il1l1l.l11II1IIl1IIlIll1IIl(
            "[EnchantCustom [checked=minecraft:blast_protection, level=5], EnchantCustom [checked=minecraft:depth_strider, level=3], EnchantCustom [checked=minecraft:feather_falling, level=4], EnchantCustom [checked=minecraft:fire_protection, level=5], EnchantCustom [checked=minecraft:projectile_protection, level=5], EnchantCustom [checked=minecraft:protection, level=5], EnchantCustom [checked=minecraft:soul_speed, level=3], EnchantCustom [checked=minecraft:unbreaking, level=5], EnchantVanilla [checked=minecraft:depth_strider, level=3], EnchantVanilla [checked=minecraft:blast_protection, level=5], EnchantVanilla [checked=minecraft:fire_protection, level=5], EnchantVanilla [checked=minecraft:projectile_protection, level=5], EnchantVanilla [checked=minecraft:protection, level=5], EnchantVanilla [checked=minecraft:unbreaking, level=5], EnchantVanilla [checked=minecraft:soul_speed, level=3], EnchantVanilla [checked=minecraft:feather_falling, level=4]]"
         );
         var15 = new l11IllI1I11(
            Items.NETHERITE_BOOTS.getDefaultStack(), "Ботинки eternity", ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1
         );
         var14.forEach(var15::II1Il11l111II11IIl);
         NbtItemFilter var90 = new NbtItemFilter(
            Items.GOLDEN_HELMET.getDefaultStack(),
            "Шлем Солнца",
            ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
            "kringeItems",
            "SunHelmet"
         );
         List var91 = l1I1IIl111Il1l1l.l11II1IIl1IIlIll1IIl(
            "[EnchantCustom [checked=enchantments:critical-enchant-custom, level=2], EnchantCustom [checked=enchantments:destroyer-enchant-custom, level=2], EnchantCustom [checked=enchantments:rich-enchant-custom, level=1], EnchantCustom [checked=minecraft:bane_of_arthropods, level=7], EnchantCustom [checked=minecraft:fire_aspect, level=2], EnchantCustom [checked=minecraft:looting, level=5], EnchantCustom [checked=minecraft:sharpness, level=7], EnchantCustom [checked=minecraft:smite, level=7], EnchantCustom [checked=minecraft:sweeping, level=3], EnchantCustom [checked=minecraft:unbreaking, level=5], EnchantVanilla [checked=minecraft:sweeping_edge, level=3], EnchantVanilla [checked=minecraft:bane_of_arthropods, level=7], EnchantVanilla [checked=minecraft:looting, level=5], EnchantVanilla [checked=minecraft:sharpness, level=7], EnchantVanilla [checked=minecraft:fire_aspect, level=2], EnchantVanilla [checked=minecraft:unbreaking, level=5], EnchantVanilla [checked=minecraft:smite, level=7]]"
         );
         l11IllI1I11 var92 = new l11IllI1I11(
            Items.NETHERITE_SWORD.getDefaultStack(), "Меч eternity", ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1
         );
         var91.forEach(var92::II1Il11l111II11IIl);
         List var93 = l1I1IIl111Il1l1l.l11II1IIl1IIlIll1IIl(
            "[EnchantCustom [checked=enchantments:drill-enchant-custom, level=2], EnchantCustom [checked=enchantments:exp-enchant-custom, level=3], EnchantCustom [checked=enchantments:filter-enchant-custom, level=1], EnchantCustom [checked=enchantments:foundry-enchant-custom, level=1], EnchantCustom [checked=enchantments:internal-enchant-custom, level=1], EnchantCustom [checked=enchantments:magnet-enchant-custom, level=1], EnchantCustom [checked=minecraft:efficiency, level=10], EnchantCustom [checked=minecraft:fortune, level=5], EnchantCustom [checked=minecraft:unbreaking, level=5], EnchantVanilla [checked=minecraft:efficiency, level=10], EnchantVanilla [checked=minecraft:fortune, level=5], EnchantVanilla [checked=minecraft:unbreaking, level=5]]"
         );
         l11IllI1I11 var94 = new l11IllI1I11(
            Items.NETHERITE_PICKAXE.getDefaultStack(), "Кирка eternity", ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1
         );
         var93.forEach(var94::II1Il11l111II11IIl);
         List var95 = l1I1IIl111Il1l1l.l11II1IIl1IIlIll1IIl(
            "[EnchantCustom [checked=enchantments:stun-enchant-custom, level=2], EnchantCustom [checked=minecraft:multishot, level=1], EnchantCustom [checked=minecraft:piercing, level=5], EnchantCustom [checked=minecraft:quick_charge, level=3], EnchantCustom [checked=minecraft:unbreaking, level=3], EnchantVanilla [checked=minecraft:multishot, level=1], EnchantVanilla [checked=minecraft:piercing, level=5], EnchantVanilla [checked=minecraft:quick_charge, level=3], EnchantVanilla [checked=minecraft:unbreaking, level=3]]"
         );
         l11IllI1I11 var96 = new l11IllI1I11(
            Items.CROSSBOW.getDefaultStack(), "Арбалет eternity", ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1
         );
         var95.forEach(var96::II1Il11l111II11IIl);
         List var97 = l1I1IIl111Il1l1l.l11II1IIl1IIlIll1IIl(
            "[EnchantCustom [checked=minecraft:impaling, level=5], EnchantCustom [checked=minecraft:looting, level=5], EnchantCustom [checked=minecraft:loyalty, level=3], EnchantCustom [checked=minecraft:unbreaking, level=5], EnchantVanilla [checked=minecraft:loyalty, level=3], EnchantVanilla [checked=minecraft:looting, level=5], EnchantVanilla [checked=minecraft:impaling, level=5], EnchantVanilla [checked=minecraft:unbreaking, level=5]]"
         );
         l11IllI1I11 var98 = new l11IllI1I11(
            Items.TRIDENT.getDefaultStack(), "Громовержец", ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1
         );
         var97.forEach(var98::II1Il11l111II11IIl);
         NbtItemFilter var99 = new NbtItemFilter(
            Items.NETHERITE_SWORD.getDefaultStack(), "Фармер", ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1, "RepairCost", "Фармер"
         );
         NbtItemFilter var100 = new NbtItemFilter(
            Items.ELYTRA.getDefaultStack(),
            "Броневая элитра",
            ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
            "kringeItems",
            "ArmorElytra"
         );
         NbtItemFilter var101 = new NbtItemFilter(
            Items.MAGENTA_SHULKER_BOX.getDefaultStack(),
            "Рюкзак 4 уровень",
            ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
            "PublicBukkitValues",
            "litebackpacks:backpack"
         );
         NbtItemFilter var102 = new NbtItemFilter(
            Items.RED_SHULKER_BOX.getDefaultStack(),
            "Рюкзак 3 уровень",
            ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
            "PublicBukkitValues",
            "litebackpacks:backpack"
         );
         NbtItemFilter var103 = new NbtItemFilter(
            Items.LIGHT_BLUE_SHULKER_BOX.getDefaultStack(),
            "Рюкзак 2 уровень",
            ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
            "PublicBukkitValues",
            "litebackpacks:backpack"
         );
         NbtItemFilter var104 = new NbtItemFilter(
            Items.PINK_SHULKER_BOX.getDefaultStack(),
            "Рюкзак 1 уровень",
            ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
            "PublicBukkitValues",
            "litebackpacks:backpack"
         );
         NbtItemFilter var105 = new NbtItemFilter(
            Items.EXPERIENCE_BOTTLE.getDefaultStack(),
            "Пузырек с 50 уровнем",
            "50",
            ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
            "holy-exp-bottle-value",
            "5345"
         );
         NbtItemFilter var106 = new NbtItemFilter(
            Items.EXPERIENCE_BOTTLE.getDefaultStack(),
            "Пузырь опыта",
            ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
            "kringeItems",
            "ExpBottle"
         );
         NbtItemFilter var107 = new NbtItemFilter(
            Items.TOTEM_OF_UNDYING.getDefaultStack(),
            "Талисман Сатиры",
            ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
            "sphereEffect",
            "{\"lvl\":2,\"nbtName\":\"hms-rush\"},{\"lvl\":3,\"nbtName\":\"hms-damage\"}"
         );
         NbtItemFilter var108 = new NbtItemFilter(
            Items.TOTEM_OF_UNDYING.getDefaultStack(),
            "Талисман infinity",
            ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
            "sphereEffect",
            "{\"lvl\":2,\"nbtName\":\"hms-speed\"},{\"lvl\":2,\"nbtName\":\"hms-health\"},{\"lvl\":2,\"nbtName\":\"hms-damage\"},{\"lvl\":2,\"nbtName\":\"hms-armor\"}"
         );
         NbtItemFilter var109 = new NbtItemFilter(
            Items.TOTEM_OF_UNDYING.getDefaultStack(),
            "Талисман eternity",
            ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
            "sphereEffect",
            "{\"lvl\":2,\"nbtName\":\"hms-armor\"},{\"lvl\":2,\"nbtName\":\"hms-speed\"},{\"lvl\":2,\"nbtName\":\"hms-damage\"}"
         );
         NbtItemFilter var110 = new NbtItemFilter(
            Items.TOTEM_OF_UNDYING.getDefaultStack(),
            "Талисман stinger",
            ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
            "sphereEffect",
            "{\"lvl\":2,\"nbtName\":\"hms-damage\"},{\"lvl\":2,\"nbtName\":\"hms-armor\"},{\"lvl\":1,\"nbtName\":\"hms-speed\"}"
         );
         NbtItemFilter var111 = new NbtItemFilter(
            Items.TOTEM_OF_UNDYING.getDefaultStack(),
            "Мифический талисман на урон 3 броню 2",
            "Мифический талисман",
            ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
            "sphereEffect",
            "{\"lvl\":3,\"nbtName\":\"hms-damage\"},{\"lvl\":2,\"nbtName\":\"hms-armor\"}"
         );
         NbtItemFilter var112 = new NbtItemFilter(
            Items.TOTEM_OF_UNDYING.getDefaultStack(),
            "Мифический талисман на броню 3 урон 2",
            "Мифический талисман",
            ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
            "sphereEffect",
            "{\"lvl\":3,\"nbtName\":\"hms-armor\"},{\"lvl\":2,\"nbtName\":\"hms-damage\"}"
         );
         NbtItemFilter var113 = new NbtItemFilter(
            Items.TOTEM_OF_UNDYING.getDefaultStack(),
            "Мифический талисман на броню 3 скорость 2",
            "Мифический талисман",
            ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
            "sphereEffect",
            "{\"lvl\":3,\"nbtName\":\"hms-armor\"},{\"lvl\":2,\"nbtName\":\"hms-speed\"}"
         );
         NbtItemFilter var114 = new NbtItemFilter(
            Items.TOTEM_OF_UNDYING.getDefaultStack(),
            "Легендарный талисман на урон 3",
            "Сфера на урон 3",
            ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
            "sphereEffect",
            "{\"lvl\":3,\"nbtName\":\"hms-damage\"}"
         );
         NbtItemFilter var115 = new NbtItemFilter(
            Items.TOTEM_OF_UNDYING.getDefaultStack(),
            "Легендарный талисман на скорость 3",
            "Сфера на скорость 3",
            ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
            "sphereEffect",
            "{\"lvl\":3,\"nbtName\":\"hms-speed\"}"
         );
         SkullItemFilter var116 = new SkullItemFilter(
            "Сфера Цербера",
            ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
            "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYjA5NWE3ZmQ5MGRhYTFiYmU3MDY5MDg5NzQwZTA1ZDBiZmM2NjI5NmVlM2M0MGVlNzFhNGUwYTY2MTZiMmJiYyJ9fX0="
         );
         SkullItemFilter var117 = new SkullItemFilter(
            "Сфера Флеша",
            ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
            "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNzc0MDBlYTE5ZGJkODRmNzVjMzlhZDY4MjNhYzRlZjc4NmYzOWY0OGZjNmY4NDYwMjM2NmFjMjliODM3NDIyIn19fQ=="
         );
         SkullItemFilter var118 = new SkullItemFilter(
            "Сфера Имморталити",
            ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
            "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvODNlZDRjZTIzOTMzZTY2ZTA0ZGYxNjA3MDY0NGY3NTk5ZWViNTUzMDdmN2VhZmU4ZDkyZjQwZmIzNTIwODYzYyJ9fX0="
         );
         SkullItemFilter var119 = new SkullItemFilter(
            "Сфера Арморталити",
            ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
            "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZWE2MmI5ZGU2YTI2Yjg2ODY5Y2EyMmVhNDBmMWJkZTgwYTA0MzBhNTQ1NDdiZWNjZThmZGE4NzA3Nzc3MjU4ZiJ9fX0="
         );
         ItemStack var120 = new SkullItemFilter(
               "",
               ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
               "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZGM5MzY1NjQyYzZlZGRjZmVkZjViNWUxNGUyYmM3MTI1N2Q5ZTRhMzM2M2QxMjNjNmYzM2M1NWNhZmJmNmQifX19"
            )
            .ClientTickEvent();
         NbtItemFilter var121 = new NbtItemFilter(
            var120,
            "Сфера на урон 3",
            ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
            "sphereEffect",
            "{\"lvl\":3,\"nbtName\":\"hms-damage\"}"
         );
         NbtItemFilter var122 = new NbtItemFilter(
            var120,
            "Сфера на Скорость 3",
            ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
            "sphereEffect",
            "{\"lvl\":3,\"nbtName\":\"hms-speed\"}"
         );
         NbtItemFilter var123 = new NbtItemFilter(
            var120,
            "Сфера eternity",
            ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
            "sphereEffect",
            "{\"lvl\":2,\"nbtName\":\"hms-speed\"},{\"lvl\":2,\"nbtName\":\"hms-armor\"},{\"lvl\":2,\"nbtName\":\"hms-damage\"}"
         );
         NbtItemFilter var124 = new NbtItemFilter(
            var120,
            "Сфера stinger",
            ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
            "sphereEffect",
            "{\"lvl\":1,\"nbtName\":\"hms-speed\"},{\"lvl\":2,\"nbtName\":\"hms-damage\"},{\"lvl\":2,\"nbtName\":\"hms-armor\"}"
         );
         ItemStack var125 = new SkullItemFilter(
               "",
               ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
               "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZmFmZjJlYjQ5OGU1YzZhMDQ0ODRmMGM5Zjc4NWI0NDg0NzlhYjIxM2RmOTVlYzkxMTc2YTMwOGExMmFkZDcwIn19fQ=="
            )
            .ClientTickEvent();
         NbtItemFilter var126 = new NbtItemFilter(
            var125,
            "Мифическая сфера на урон 3 броню 2",
            "Мифическая сфера",
            ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
            "sphereEffect",
            "{\"lvl\":3,\"nbtName\":\"hms-damage\"},{\"lvl\":2,\"nbtName\":\"hms-armor\"}"
         );
         NbtItemFilter var127 = new NbtItemFilter(
            var125,
            "Мифическая сфера на броню 3 урон 2",
            "Мифическая сфера",
            ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
            "sphereEffect",
            "{\"lvl\":3,\"nbtName\":\"hms-armor\"},{\"lvl\":2,\"nbtName\":\"hms-damage\"}"
         );
         NbtItemFilter var128 = new NbtItemFilter(
            var125,
            "Мифическая сфера на броню 3 скорость 2",
            "Мифическая сфера",
            ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
            "sphereEffect",
            "{\"lvl\":3,\"nbtName\":\"hms-armor\"},{\"lvl\":2,\"nbtName\":\"hms-speed\"}"
         );
         NbtItemFilter var129 = new NbtItemFilter(
            Items.POTION.getDefaultStack(),
            "Улучшенное зелье силы",
            ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
            "custom_potion_effects",
            "minecraft:strength@2"
         );
         NbtItemFilter var130 = new NbtItemFilter(
            Items.POTION.getDefaultStack(),
            "Улучшенное зелье скорости",
            ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
            "custom_potion_effects",
            "minecraft:speed@2"
         );
         NbtItemFilter var131 = new NbtItemFilter(
            Items.POTION.getDefaultStack(),
            "Зелье Победителя",
            ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
            "kringeItems",
            "win-potion"
         );
         NbtItemFilter var58 = new NbtItemFilter(
            Items.POTION.getDefaultStack(),
            "Зелье исцеления 2",
            "Зелье исцеление",
            ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
            "Potion",
            "minecraft:strong_healing"
         );
         NbtItemFilter var59 = new NbtItemFilter(
            Items.POPPED_CHORUS_FRUIT.getDefaultStack(),
            "Трапка",
            ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
            "pyrotechnic-item",
            "ALTERNATIVE_TRAP"
         );
         NbtItemFilter var60 = new NbtItemFilter(
            Items.PRISMARINE_SHARD.getDefaultStack(),
            "Взрывная Трапка",
            ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
            "pyrotechnic-item",
            "EXPLOSIVE_TRAP"
         );
         NbtItemFilter var61 = new NbtItemFilter(
            Items.NETHER_STAR.getDefaultStack(),
            "Стан",
            ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
            "pyrotechnic-item",
            "STUN_STAR"
         );
         NbtItemFilter var62 = new NbtItemFilter(
            Items.SNOWBALL.getDefaultStack(), "Ком снега", ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1, "kringeItems", "SnowBall"
         );
         NbtItemFilter var63 = new NbtItemFilter(
            Items.FIRE_CHARGE.getDefaultStack(),
            "Взрывная штучка",
            ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
            "kringeItems",
            "ExplosiveStuff"
         );
         NbtItemFilter var64 = new NbtItemFilter(
            Items.ORANGE_DYE.getDefaultStack(),
            "Руна Бессмертие",
            "Бессмертие",
            ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
            "PublicBukkitValues",
            "literunes:rune-id"
         );
         NbtItemFilter var65 = new NbtItemFilter(
            Items.DIAMOND_SWORD.getDefaultStack(),
            "Охотник",
            ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
            "kringeEffect",
            "EXP_DROPPER"
         );
         NbtItemFilter var66 = new NbtItemFilter(
            Items.SNOW_BLOCK.getDefaultStack(),
            "Снеговик",
            ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
            "kringeEffect",
            "BLINDNESS"
         );
         NbtItemFilter var67 = new NbtItemFilter(
            Items.SEA_LANTERN.getDefaultStack(),
            "Иллюминатор",
            ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
            "kringeEffect",
            "PORTHOLE"
         );
         NbtItemFilter var68 = new NbtItemFilter(
            Items.ENDER_PEARL.getDefaultStack(),
            "Эндермен",
            ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
            "kringeEffect",
            "ENDERMAN"
         );
         NbtItemFilter var69 = new NbtItemFilter(
            Items.PHANTOM_MEMBRANE.getDefaultStack(),
            "Анти Фантом",
            ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
            "kringeEffect",
            "ANTI_PHANTOM"
         );
         NbtItemFilter var70 = new NbtItemFilter(
            Items.HONEY_BLOCK.getDefaultStack(),
            "Телекинез",
            ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
            "kringeEffect",
            "TELEKINESIS"
         );
         NbtItemFilter var71 = new NbtItemFilter(
            Items.FEATHER.getDefaultStack(), "Гравитация", ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1, "kringeEffect", "GRAVITY"
         );
         NbtItemFilter var72 = new NbtItemFilter(
            Items.WITHER_SKELETON_SKULL.getDefaultStack(),
            "Вампиризм",
            ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
            "kringeEffect",
            "VAMPIRISM"
         );
         NbtItemFilter var73 = new NbtItemFilter(
            Items.POTION.getDefaultStack(),
            "Справедливость",
            ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
            "kringeEffect",
            "JUSTICE"
         );
         NbtItemFilter var74 = new NbtItemFilter(
            Items.TRIPWIRE_HOOK.getDefaultStack(),
            "Универсальный ключ",
            ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
            "CustomModelData",
            "123433"
         );
         this.II1lIIllI1l1IIlIIII.add(var2);
         this.II1lIIllI1l1IIlIIII.add(var4);
         this.II1lIIllI1l1IIlIIII.add(var80);
         this.II1lIIllI1l1IIlIIII.add(var82);
         this.II1lIIllI1l1IIlIIII.add(var84);
         this.II1lIIllI1l1IIlIIII.add(var86);
         this.II1lIIllI1l1IIlIIII.add(var13);
         this.II1lIIllI1l1IIlIIII.add(var15);
         this.II1lIIllI1l1IIlIIII.add(var90);
         this.II1lIIllI1l1IIlIIII.add(var100);
         this.II1lIIllI1l1IIlIIII.add(var92);
         this.II1lIIllI1l1IIlIIII.add(var94);
         this.II1lIIllI1l1IIlIIII.add(var96);
         this.II1lIIllI1l1IIlIIII.add(var98);
         this.II1lIIllI1l1IIlIIII.add(var116);
         this.II1lIIllI1l1IIlIIII.add(var117);
         this.II1lIIllI1l1IIlIIII.add(var118);
         this.II1lIIllI1l1IIlIIII.add(var119);
         this.II1lIIllI1l1IIlIIII.add(var126);
         this.II1lIIllI1l1IIlIIII.add(var127);
         this.II1lIIllI1l1IIlIIII.add(var128);
         this.II1lIIllI1l1IIlIIII.add(var121);
         this.II1lIIllI1l1IIlIIII.add(var122);
         this.II1lIIllI1l1IIlIIII.add(var123);
         this.II1lIIllI1l1IIlIIII.add(var124);
         this.II1lIIllI1l1IIlIIII.add(var107);
         this.II1lIIllI1l1IIlIIII.add(var108);
         this.II1lIIllI1l1IIlIIII.add(var109);
         this.II1lIIllI1l1IIlIIII.add(var110);
         this.II1lIIllI1l1IIlIIII.add(var111);
         this.II1lIIllI1l1IIlIIII.add(var112);
         this.II1lIIllI1l1IIlIIII.add(var113);
         this.II1lIIllI1l1IIlIIII.add(var114);
         this.II1lIIllI1l1IIlIIII.add(var115);
         this.II1lIIllI1l1IIlIIII.add(var129);
         this.II1lIIllI1l1IIlIIII.add(var130);
         this.II1lIIllI1l1IIlIIII.add(var58);
         this.II1lIIllI1l1IIlIIII.add(var131);
         this.II1lIIllI1l1IIlIIII.add(var105);
         this.II1lIIllI1l1IIlIIII.add(var101);
         this.II1lIIllI1l1IIlIIII.add(var102);
         this.II1lIIllI1l1IIlIIII.add(var103);
         this.II1lIIllI1l1IIlIIII.add(var104);
         this.II1lIIllI1l1IIlIIII.add(var59);
         this.II1lIIllI1l1IIlIIII.add(var60);
         this.II1lIIllI1l1IIlIIII.add(var61);
         this.II1lIIllI1l1IIlIIII.add(var63);
         this.II1lIIllI1l1IIlIIII.add(var62);
         this.II1lIIllI1l1IIlIIII.add(var64);
         this.II1lIIllI1l1IIlIIII.add(var106);
         this.II1lIIllI1l1IIlIIII.add(var65);
         this.II1lIIllI1l1IIlIIII.add(var66);
         this.II1lIIllI1l1IIlIIII.add(var67);
         this.II1lIIllI1l1IIlIIII.add(var68);
         this.II1lIIllI1l1IIlIIII.add(var69);
         this.II1lIIllI1l1IIlIIII.add(var70);
         this.II1lIIllI1l1IIlIIII.add(var71);
         this.II1lIIllI1l1IIlIIII.add(var72);
         this.II1lIIllI1l1IIlIIII.add(var73);
         this.II1lIIllI1l1IIlIIII.add(var74);
         this.II1lIIllI1l1IIlIIII.add(var99);
         this.l1lI1l11Il1lI1lII
            .add(new ItemFilter(Items.GUNPOWDER.getDefaultStack(), "Порох", ItemFilter.II1Il11l111II11IIl.Il11I1III1l));
         this.l1lI1l11Il1lI1lII
            .add(
               new NbtItemFilter(
                  Items.PRISMARINE_CRYSTALS.getDefaultStack(),
                  "Боевой фрагмент",
                  ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
                  "kringeItems",
                  "BattleFragment"
               )
            );
         this.l1lI1l11Il1lI1lII
            .add(
               new NbtItemFilter(
                  Items.CLAY.getDefaultStack(),
                  "Взрывчатое вещество",
                  ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
                  "pyrotechnic-item",
                  "EXPLOSIVE_SUBSTANCE"
               )
            );
         this.l1lI1l11Il1lI1lII
            .add(
               new NbtItemFilter(
                  Items.TNT.getDefaultStack(),
                  "Динамит A",
                  "динамит а",
                  ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
                  "pyrotechnic-item",
                  "A"
               )
            );
         this.l1lI1l11Il1lI1lII
            .add(
               new NbtItemFilter(
                  Items.GOLDEN_PICKAXE.getDefaultStack(),
                  "Золотая кирка Джейка",
                  ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
                  "kringeItems",
                  "jake-pickaxe"
               )
            );
         this.l1lI1l11Il1lI1lII
            .add(
               new ItemFilter(
                  Items.NETHERITE_INGOT.getDefaultStack(), "Незеритовый слиток", ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1
               )
            );
         this.l1lI1l11Il1lI1lII
            .add(
               new NbtItemFilter(
                  Items.TNT.getDefaultStack(),
                  "Динамит B",
                  "динамит б",
                  ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
                  "pyrotechnic-item",
                  "B"
               )
            );
         this.l1lI1l11Il1lI1lII
            .add(
               new SkullItemFilter(
                  "Осколок сферы",
                  ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
                  "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZmY3YmJjZTIzZTgxNjJlNDJkMjA3MDU1YjBjZTkwZjBlZDU3YjAxNWU1MjEyMTM5YWM4ZmM3ZTZkNDVkZGZjYSJ9fX0="
               )
            );
         this.l1lI1l11Il1lI1lII
            .add(
               new NbtItemFilter(
                  Items.TNT.getDefaultStack(),
                  "Динамит B2",
                  "динамит б2",
                  ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
                  "pyrotechnic-item",
                  "B2"
               )
            );
         this.l1lI1l11Il1lI1lII
            .add(
               new NbtItemFilter(
                  Items.TNT.getDefaultStack(),
                  "С4 ВзРыВчАтКа",
                  "с4 взрывчатка",
                  ItemFilter.II1Il11l111II11IIl.lIl1ll1IIIl11IIll1Il1lll1I1,
                  "pyrotechnic-item",
                  "C4"
               )
            );
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public ArrayList<ItemFilter> Illl1IlIlI1Il11ll11() {
      return this.IllIllIlIIIIl1;
   }

   public IIl1IlII1III1IIl1IIl() {
      this.init();
   }
}
