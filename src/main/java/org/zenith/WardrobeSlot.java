package org.zenith;

import java.util.Locale;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.registry.tag.TagKey;

public enum WardrobeSlot {
   lI1IlIIIIll111111IIIl1l11l1lI(lI1lIl1I111II1l1II.I11Il1l11l11lII, null, null),
   IlIll1l11l111lI1(lI1lIl1I111II1l1II.I1l11IlIl1Ill11111I, null, null),
   lllllII11IIlIlll1ll1I111l1I(lI1lIl1I111II1l1II.I1l11IlIl1Ill11111I, null, null),
   I1l1lIIlIl11lll11l1lll(lI1lIl1I111II1l1II.I1l11IlIl1Ill11111I, null, null),
   IlIl111lll1IIIIlll1llll(lI1lIl1I111II1l1II.I1l11IlIl1Ill11111I, null, null),
   l1I11IlIl1l11llII1II11ll11(lI1lIl1I111II1l1II.Illl11IIIllI1111l1lII, null, null),
   lII1II11lIIIlI11llIll1l111Ill1(lI1lIl1I111II1l1II.lI1Il1l1Ill1l11, null, null),
   llIlllI1l1(lI1lIl1I111II1l1II.lI1Il1l1Ill1l11, null, null),
   I1l111llll(lI1lIl1I111II1l1II.lI11I1I1l1ll11, null, null),
   I1l1llIl11I1I1I1lIll11ll(lI1lIl1I111II1l1II.I111IllIIlI11I, ItemTags.SWORDS, null),
   l11lIII11ll1(lI1lIl1I111II1l1II.I111IllIIlI11I, ItemTags.AXES, null),
   l1llIlI1IlI11I1l11Il1111Il1lI(lI1lIl1I111II1l1II.I111IllIIlI11I, null, Items.BOW),
   I1IIIllll1(lI1lIl1I111II1l1II.I111IllIIlI11I, null, Items.MACE),
   I1IlIllIIIIIl1I(lI1lIl1I111II1l1II.I111IllIIlI11I, ItemTags.SPEARS, null),
   l111IIlIllIl(lI1lIl1I111II1l1II.I111IllIIlI11I, null, Items.CROSSBOW),
   lI1l111lI1I1llll1lI(lI1lIl1I111II1l1II.lIlII1llllI1I1, null, Items.GOLDEN_APPLE),
   l1IlI1IIlII1IIll11lI1ll(lI1lIl1I111II1l1II.lIlII1llllI1I1, null, Items.ENCHANTED_GOLDEN_APPLE),
   IIll1I1lll1IlI11lIlII1l1I(lI1lIl1I111II1l1II.lIlII1llllI1I1, null, Items.TOTEM_OF_UNDYING),
   IIlIIllIl11(lI1lIl1I111II1l1II.lIlII1llllI1I1, null, Items.RESPAWN_ANCHOR),
   II111lIIIll1l1III11ll1IIl(lI1lIl1I111II1l1II.lIlII1llllI1I1, null, Items.END_CRYSTAL),
   IIIlIl11IIIlIIlIIIIlI1lIII(lI1lIl1I111II1l1II.lIlII1llllI1I1, null, Items.CHORUS_FRUIT);

   private static final WardrobeSlot[] llll1I1IlI1I1lIIl11II1 = new WardrobeSlot[]{
      I1l1llIl11I1I1I1lIll11ll,
      l11lIII11ll1,
      l1llIlI1IlI11I1l11Il1111Il1lI,
      I1IIIllll1,
      I1IlIllIIIIIl1I,
      l111IIlIllIl,
      lI1l111lI1I1llll1lI,
      l1IlI1IIlII1IIll11lI1ll,
      IIll1I1lll1IlI11lIlII1l1I,
      IIlIIllIl11,
      II111lIIIll1l1III11ll1IIl,
      IIIlIl11IIIlIIlIIIIlI1lIII
   };
   private final lI1lIl1I111II1l1II Il11I1lIIlII1l11lI11IIlII1llI;
   private final TagKey<Item> IllIIlII11IIIIIl1lIlIlIIIl;
   private final Item l1III1lI1ll;
   private static final int __avt = __aetherealVaultGate();

   public static WardrobeSlot l1I1IIl111Il1l1l(ItemStack var0) {
      if (var0 != null && !var0.isEmpty()) {
         for (WardrobeSlot var4 : llll1I1IlI1I1lIIl11II1) {
            if (var4.matches(var0)) {
               return var4;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public ItemStack lIIII1I1ll11lllII11ll1l11l() {
      return switch (this) {
         case I1l1llIl11I1I1I1lIll11ll -> new ItemStack(Items.DIAMOND_SWORD);
         case l11lIII11ll1 -> new ItemStack(Items.DIAMOND_AXE);
         case l1llIlI1IlI11I1l11Il1111Il1lI -> new ItemStack(Items.BOW);
         case I1IIIllll1 -> new ItemStack(Items.MACE);
         case I1IlIllIIIIIl1I -> new ItemStack(Items.IRON_SPEAR);
         case l111IIlIllIl -> new ItemStack(Items.CROSSBOW);
         case lI1l111lI1I1llll1lI -> new ItemStack(Items.GOLDEN_APPLE);
         case l1IlI1IIlII1IIll11lI1ll -> new ItemStack(Items.ENCHANTED_GOLDEN_APPLE);
         case IIll1I1lll1IlI11lIlII1l1I -> new ItemStack(Items.TOTEM_OF_UNDYING);
         case IIlIIllIl11 -> new ItemStack(Items.RESPAWN_ANCHOR);
         case II111lIIIll1l1III11ll1IIl -> new ItemStack(Items.END_CRYSTAL);
         case IIIlIl11IIIlIIlIIIIlI1lIII -> new ItemStack(Items.CHORUS_FRUIT);
         default -> ItemStack.EMPTY;
      };
   }

   public static WardrobeSlot WardrobeRepository(String var0) {
      if (var0 == null) {
         return null;
      }

      try {
         return valueOf(var0.strip().toUpperCase(Locale.ROOT));
      } catch (IllegalArgumentException var2) {
         return null;
      }
   }

   public boolean l11l11II1III1l1IIII1II1I1l1() {
      return this.Il11I1lIIlII1l11lI11IIlII1llI == lI1lIl1I111II1l1II.I111IllIIlI11I;
   }

   public boolean matches(ItemStack var1) {
      return var1 != null && !var1.isEmpty()
         ? this.IllIIlII11IIIIIl1lIlIlIIIl != null && var1.isIn(this.IllIIlII11IIIIIl1lIlIlIIIl) || this.l1III1lI1ll != null && var1.isOf(this.l1III1lI1ll)
         : false;
   }

   public String key() {
      return "wardrobe.slot." + this.name().toLowerCase(Locale.ROOT);
   }

   public boolean I11Ill1lI1lllIllllIll1Il11Il() {
      return this.Il11I1lIIlII1l11lI11IIlII1llI == lI1lIl1I111II1l1II.I111IllIIlI11I || this.Il11I1lIIlII1l11lI11IIlII1llI == lI1lIl1I111II1l1II.lIlII1llllI1I1;
   }

   public lI1lIl1I111II1l1II I1I11lIIlIlII() {
      return this.Il11I1lIIlII1l11lI11IIlII1llI;
   }

   WardrobeSlot(lI1lIl1I111II1l1II var3, TagKey<Item> var4, Item var5) {
      this.Il11I1lIIlII1l11lI11IIlII1llI = var3;
      this.IllIIlII11IIIIIl1lIlIlIIIl = var4;
      this.l1III1lI1ll = var5;
   }

   public ItemStack I11Ill1lI1lllIllllIll1Il11Il_R1() {
      return null;
   }
}
