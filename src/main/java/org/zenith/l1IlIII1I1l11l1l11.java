package org.zenith;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map.Entry;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.RecipeDisplayEntry;
import net.minecraft.recipe.display.RecipeDisplay;
import net.minecraft.recipe.display.ShapedCraftingRecipeDisplay;
import net.minecraft.recipe.display.ShapelessCraftingRecipeDisplay;
import net.minecraft.recipe.display.SlotDisplay;
import net.minecraft.util.context.ContextParameterMap;

public final class l1IlIII1I1l11l1l11 {
   private final RecipeDisplayEntry lIl1l111llII1llIll11lllIIlIl;
   private final String lll1lllIlII1I1II;
   private final ItemStack IIlII1llI1l1I1I1IllIlI1II1lll;
   private final l1III1lI11IlIl11lI1.II1Il11l111II11IIl lIl1IllIl1llll1l11l;
   private final int I11IIIIll1111lI111II1111I1lIl;
   private final List<lI11ll1II111> I1lIIlII1llI111lII1I1I1;
   private final lI11ll1II111[] lIllIll1IIl1ll1Il111IIII1ll;
   private final boolean III111Illllll1I11II;
   private final String I1lII1IllIl1l11llIl1lIIIII;
   private final String I111I111II1I1I;
   private final String l1lI111IIIIllIlI1l1Il11l11I1;
   private static final int __avt = 23070;

   public ItemStack lI1lIIl1ll1I1I1lII111IIIIll1I() {
      return this.IIlII1llI1l1I1I1IllIlI1II1lll;
   }

   public static boolean II1Il11l111II11IIl(RecipeDisplay var0) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return var0 instanceof ShapedCraftingRecipeDisplay || var0 instanceof ShapelessCraftingRecipeDisplay;
      }
   }

   private static List<ItemStack>[] II1Il11l111II11IIl(RecipeDisplay var0, ContextParameterMap var1) {
      List[] var2 = new List[9];
      if (var0 instanceof ShapedCraftingRecipeDisplay var3) {
         List var5 = var3.ingredients();
         int var6 = Math.min(3, var3.width());
         int var7 = Math.min(3, var3.height());

         for (int var8 = 0; var8 < var7; var8++) {
            for (int var9 = 0; var9 < var6; var9++) {
               int var10 = var8 * var3.width() + var9;
               if (var10 < var5.size()) {
                  var2[var8 * 3 + var9] = II1Il11l111II11IIl((SlotDisplay)var5.get(var10), var1);
               }
            }
         }
      } else if (var0 instanceof ShapelessCraftingRecipeDisplay var4) {
         List var11 = var4.ingredients();

         for (int var12 = 0; var12 < Math.min(9, var11.size()); var12++) {
            var2[var12] = II1Il11l111II11IIl((SlotDisplay)var11.get(var12), var1);
         }
      }

      return var2;
   }

   private l1IlIII1I1l11l1l11(RecipeDisplayEntry var1, String var2, ItemStack var3, List<lI11ll1II111> var4, lI11ll1II111[] var5, boolean var6, String var7) {
      this.lIl1l111llII1llIll11lllIIlIl = var1;
      this.lll1lllIlII1I1II = var2;
      this.IIlII1llI1l1I1I1IllIlI1II1lll = var3;
      this.lIl1IllIl1llll1l11l = l1III1lI11IlIl11lI1.II1Il11l111II11IIl.ll1IlIIl1l1lI11lI111l(var3);
      this.I11IIIIll1111lI111II1111I1lIl = Math.max(1, var3.getCount());
      this.I1lIIlII1llI111lII1I1I1 = var4;
      this.lIllIll1IIl1ll1Il111IIII1ll = var5;
      this.III111Illllll1I11II = var6;
      this.I1lII1IllIl1l11llIl1lIIIII = l1III1lI11IlIl11lI1.lllIl11lIl1l1l1l1(var3);
      this.I111I111II1I1I = this.I1lII1IllIl1l11llIl1lIIIII.toLowerCase(Locale.ROOT);
      this.l1lI111IIIIllIlI1l1Il11l11I1 = var7;
   }

   private static List<ItemStack> II1Il11l111II11IIl(SlotDisplay var0, ContextParameterMap var1) {
      ArrayList var2 = new ArrayList();

      for (ItemStack var4 : var0.getStacks(var1)) {
         if (!var4.isEmpty()) {
            var2.add(var4);
         }
      }

      return var2;
   }

   @Override
   public String toString() {
      return this.lll1lllIlII1I1II
         + " ("
         + this.I1lII1IllIl1l11llIl1lIIIII
         + " x"
         + this.I11IIIIll1111lI111II1111I1lIl
         + " <- "
         + this.I1lIIlII1llI111lII1I1I1
         + ")";
   }

   public String l11l11lIlII1l() {
      return this.l1lI111IIIIllIlI1l1Il11l11I1;
   }

   public static l1IlIII1I1l11l1l11 II1Il11l111II11IIl(RecipeDisplayEntry var0, ContextParameterMap var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      RecipeDisplay var2 = var0.display();
      if (!II1Il11l111II11IIl(var2)) {
         return null;
      }

      ItemStack var3 = var2.result().getFirst(var1);
      if (var3.isEmpty()) {
         return null;
      }

      List[] var4 = II1Il11l111II11IIl(var2, var1);
      LinkedHashMap var5 = new LinkedHashMap();
      LinkedHashMap var6 = new LinkedHashMap();
      String[] var7 = new String[9];

      for (int var8 = 0; var8 < 9; var8++) {
         List var9 = var4[var8];
         if (var9 != null && !var9.isEmpty()) {
            ArrayList var10 = new ArrayList(var9.size());

            for (ItemStack var12 : var9) {
               var10.add(l1III1lI11IlIl11lI1.II1Il11l111II11IIl.ll1IlIIl1l1lI11lI111l(var12));
            }

            String var25 = lI11ll1II111.Il11I1lI1llll1I1111ll(var10);
            var7[var8] = var25;
            var5.putIfAbsent(var25, var9);
            var6.merge(var25, 1, Integer::sum);
         }
      }

      if (var5.isEmpty()) {
         return null;
      }

      LinkedHashMap var19 = new LinkedHashMap();

      for (Entry var22 : var5.entrySet()) {
         var19.put((String)var22.getKey(), new lI11ll1II111((List<ItemStack>)var22.getValue(), (Integer)var6.get(var22.getKey())));
      }

      lI11ll1II111[] var21 = new lI11ll1II111[9];

      for (int var23 = 0; var23 < 9; var23++) {
         if (var7[var23] != null) {
            var21[var23] = (lI11ll1II111)var19.get(var7[var23]);
         }
      }

      List var24 = Collections.unmodifiableList(new ArrayList(var19.values()));
      ItemStack var26 = var3.copy();
      boolean var27 = l1III1lI11IlIl11lI1.ll11II1I1l1(var26);
      StringBuilder var13 = new StringBuilder()
         .append(l1III1lI11IlIl11lI1.lllIl11lIl1l1l1l1(var26))
         .append(' ')
         .append(var26.getItem().getName().getString())
         .append(' ')
         .append(l1III1lI11IlIl11lI1.lllll1l1IlIIIIIIIlIlII11(var26))
         .append(' ')
         .append(l1III1lI11IlIl11lI1.lIllI1IlIlIlII1I1(var26));
      StringBuilder var14 = new StringBuilder(l1III1lI11IlIl11lI1.II1Il11l111II11IIl.ll1IlIIl1l1lI11lI111l(var26).key()).append('x').append(var26.getCount());

      for (lI11ll1II111 var16 : var24) {
         var27 |= var16.lII1I1l1I11111l1llI1();
         var13.append(' ').append(l1III1lI11IlIl11lI1.lllIl11lIl1l1l1l1(var16.I11IlIlIlIllI11lIIlll().getFirst()));
      }

      for (String var18 : var7) {
         var14.append('/').append(var18 == null ? "" : var18);
      }

      String var29 = l1III1lI11IlIl11lI1.lllll1l1IlIIIIIIIlIlII11(var26);
      int var32 = var29.indexOf(58);
      var29 = var32 >= 0 ? var29.substring(var32 + 1) : var29;
      String var33 = var29 + "_" + Integer.toHexString(var14.toString().hashCode());
      return new l1IlIII1I1l11l1l11(var0, var33, var26, var24, var21, var27, var13.toString().toLowerCase(Locale.ROOT));
   }

   public boolean IllI1l1l1(lI11ll1II111 var1) {
      return var1.l1I1IlllIlI(this.lIl1IllIl1llll1l11l);
   }

   public String key() {
      return this.lll1lllIlII1I1II;
   }

   public lI11ll1II111 Render2DEvent(int var1) {
      return this.lIllIll1IIl1ll1Il111IIII1ll[var1];
   }

   public String I1IIIlIIl1IllIlll1lIlllIII1I1() {
      return this.I111I111II1I1I;
   }

   public int lIl11Ill1111111l1llII11lllI() {
      return this.I11IIIIll1111lI111II1111I1lIl;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public boolean lII1I1l1I11111l1llI1() {
      return this.III111Illllll1I11II;
   }

   public RecipeDisplayEntry lIllI1I1I1l() {
      return this.lIl1l111llII1llIll11lllIIlIl;
   }

   public String name() {
      return this.I1lII1IllIl1l11llIl1lIIIII;
   }

   public l1III1lI11IlIl11lI1.II1Il11l111II11IIl I1lIllII1lllI1l1II11I11() {
      return this.lIl1IllIl1llll1l11l;
   }

   public List<lI11ll1II111> IIl1Il1llI11l11I() {
      return this.I1lIIlII1llI111lII1I1I1;
   }

   public l1IlIII1I1l11l1l11 lll11I11I1IIIlIIIlI1IlIl(String var1) {
      return new l1IlIII1I1l11l1l11(
         this.lIl1l111llII1llIll11lllIIlIl,
         var1,
         this.IIlII1llI1l1I1I1IllIlI1II1lll,
         this.I1lIIlII1llI111lII1I1I1,
         this.lIllIll1IIl1ll1Il111IIII1ll,
         this.III111Illllll1I11II,
         this.l1lI111IIIIllIlI1l1Il11l11I1
      );
   }

   private static List lI1lIIl1ll1I1I1lII111IIIIll1I(SlotDisplay var0, ContextParameterMap var1) {
      return null;
   }

   public boolean IllIl11l111Il11IlI1Il(ItemStack var1) {
      return var1 != null && !var1.isEmpty() && this.lIl1IllIl1llll1l11l.II1Il11l111II11IIl(l1III1lI11IlIl11lI1.II1Il11l111II11IIl.ll1IlIIl1l1lI11lI111l(var1));
   }
}
