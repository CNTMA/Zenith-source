package org.zenith;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.recipebook.RecipeResultCollection;
import net.minecraft.recipe.RecipeDisplayEntry;
import net.minecraft.recipe.display.SlotDisplayContexts;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.util.Language;
import net.minecraft.util.context.ContextParameterMap;

public final class II1lI1IlII1l1ll1 {
   private List<l1IlIII1I1l11l1l11> Il1I1lI1IlIIII11lI1 = List.of();
   private Map<String, l1IlIII1I1l11l1l11> lll11III11l1lIl1I11lII11Il = Map.of();
   private Map<String, List<l1IlIII1I1l11l1l11>> IIlIIIlIlIlIllIlIIlIIl = Map.of();
   private final Map<String, List<l1IlIII1I1l11l1l11>> IIIl11l1Illl1lI1Ill1lll1l11ll = new HashMap<>();
   private int version;
   private int I1l11IlIII;
   private List<RecipeResultCollection> IllII1llI1llI;
   private DynamicRegistryManager IlllIIlIl;
   private Language l1IlllIIlll1lllI1lI1l1Il1;
   private static final String lllIll1lll11IlIIII111l1I = "qwertyuiop[]asdfghjkl;'zxcvbnm,.`";
   private static final String I1l11lII1l1l1Il1lIIlI1ll1ll1 = "йцукенгшщзхъфывапролджэячсмитьбюё";
   private static final int __avt = 23070;

   public int version() {
      return this.version;
   }

   private static int IllI1l1l1(l1IlIII1I1l11l1l11 var0, String var1) {
      String[] var2 = var1.split("\\s+");

      for (String var6 : var2) {
         if (!var6.isEmpty() && !var0.l11l11lIlII1l().contains(var6)) {
            return -1;
         }
      }

      String var7 = var0.I1IIIlIIl1IllIlll1lIlllIII1I1();
      if (var7.equals(var1)) {
         return 0;
      } else if (var7.startsWith(var1)) {
         return 2;
      } else if (var7.contains(var1)) {
         return 4;
      } else {
         return II1Il11l111II11IIl(var7, var2) ? 6 : 10;
      }
   }

   public l1IlIII1I1l11l1l11 IlIIlI1llIII1I1Il1IIlIl1lIl1lI(String var1) {
      return var1 != null && !var1.isBlank() ? this.lll11III11l1lIl1I11lII11Il.get(var1) : null;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static String I11I11lIIIl11l(String var0) {
      StringBuilder var1 = new StringBuilder(var0.length());

      for (char var5 : var0.toCharArray()) {
         int var6 = "qwertyuiop[]asdfghjkl;'zxcvbnm,.`".indexOf(var5);
         int var7 = "йцукенгшщзхъфывапролджэячсмитьбюё".indexOf(var5);
         var1.append(var6 >= 0 ? "йцукенгшщзхъфывапролджэячсмитьбюё".charAt(var6) : (var7 >= 0 ? "qwertyuiop[]asdfghjkl;'zxcvbnm,.`".charAt(var7) : var5));
      }

      return var1.toString();
   }

   public static int l1I1IlllIlI(l1IlIII1I1l11l1l11 var0, String var1) {
      if (var1 != null && !var1.isBlank()) {
         String var2 = var1.toLowerCase(Locale.ROOT).trim();
         int var3 = IllI1l1l1(var0, var2);
         int var4 = IllI1l1l1(var0, I11I11lIIIl11l(var2));
         if (var3 < 0) {
            return var4 < 0 ? -1 : var4 + 1;
         } else {
            return var4 < 0 ? var3 : Math.min(var3, var4 + 1);
         }
      } else {
         return 0;
      }
   }

   private static boolean II1Il11l111II11IIl(String var0, String[] var1) {
      for (String var5 : var1) {
         if (!var5.isEmpty() && !var0.contains(var5)) {
            return false;
         }
      }

      return true;
   }

   public int ll1llI1l1() {
      return this.I1l11IlIII;
   }

   public List<l1IlIII1I1l11l1l11> all() {
      return this.Il1I1lI1IlIIII11lI1;
   }

   public List<l1IlIII1I1l11l1l11> l1lll11l1l(lI11ll1II111 var1) {
      List var2 = this.IIIl11l1Illl1lI1Ill1lll1l11ll.get(var1.key());
      if (var2 != null) {
         return var2;
      }

      LinkedHashSet var3 = new LinkedHashSet();

      for (String var5 : var1.Il11IIlllIIII11ll1lI1I1II()) {
         for (l1IlIII1I1l11l1l11 var7 : this.IIlIIIlIlIlIllIlIIlIIl.getOrDefault(var5, List.of())) {
            if (var7.IllI1l1l1(var1)) {
               var3.add(var7);
            }
         }
      }

      ArrayList var8 = new ArrayList(var3);
      var8.sort(Comparator.<l1IlIII1I1l11l1l11>comparingInt(var0 -> var0.IIl1Il1llI11l11I().size()).thenComparing(var0 -> -var0.lIl11Ill1111111l1llII11lllI()));
      List var9 = Collections.unmodifiableList(var8);
      this.IIIl11l1Illl1lI1Ill1lll1l11ll.put(var1.key(), var9);
      return var9;
   }

   public boolean IIIl1lIl1I1111llIlI1IIlIlI(boolean var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.player != null && var2.world != null) {
         List var3 = var2.player.getRecipeBook().getOrderedResults();
         DynamicRegistryManager var4 = var2.world.getRegistryManager();
         Language var5 = Language.getInstance();
         if (!var1 && var3 == this.IllII1llI1llI && var4 == this.IlllIIlIl && var5 == this.l1IlllIIlll1lllI1lI1l1Il1) {
            return false;
         }

         this.IllII1llI1llI = var3;
         this.IlllIIlIl = var4;
         this.l1IlllIIlll1lllI1lI1l1Il1 = var5;
         ContextParameterMap var6 = SlotDisplayContexts.createParameters(var2.world);
         ArrayList var7 = new ArrayList();
         HashMap var8 = new HashMap();
         HashMap var9 = new HashMap();
         int var10 = 0;

         for (RecipeResultCollection var12 : var3) {
            for (RecipeDisplayEntry var14 : var12.getAllRecipes()) {
               l1IlIII1I1l11l1l11 var15;
               try {
                  var15 = l1IlIII1I1l11l1l11.II1Il11l111II11IIl(var14, var6);
               } catch (RuntimeException var18) {
                  var15 = null;
               }

               if (var15 == null) {
                  var10++;
               } else {
                  String var16 = var15.key();
                  int var17 = 2;

                  while (var8.containsKey(var16)) {
                     var16 = var15.key() + "_" + var17++;
                  }

                  if (!var16.equals(var15.key())) {
                     var15 = var15.lll11I11I1IIIlIIIlI1IlIl(var16);
                  }

                  var8.put(var16, var15);
                  var7.add(var15);
                  var9.computeIfAbsent(var15.I1lIllII1lllI1l1II11I11().IllIIl111lllIIIll1IIl11I1I1(), var0 -> new ArrayList<>()).add(var15);
               }
            }
         }

         var7.sort(Comparator.comparing(l1IlIII1I1l11l1l11::I1IIIlIIl1IllIlll1lIlllIII1I1));
         this.Il1I1lI1IlIIII11lI1 = Collections.unmodifiableList(var7);
         this.lll11III11l1lIl1I11lII11Il = var8;
         this.IIlIIIlIlIlIllIlIIlIIl = var9;
         this.IIIl11l1Illl1lI1Ill1lll1l11ll.clear();
         this.I1l11IlIII = var10;
         this.version++;
         return true;
      } else {
         return false;
      }
   }

   public void reset() {
      if (__avt == 23070) {
         this.Il1I1lI1IlIIII11lI1 = List.of();
         this.lll11III11l1lIl1I11lII11Il = Map.of();
         this.IIlIIIlIlIlIllIlIIlIIl = Map.of();
         this.IIIl11l1Illl1lI1Ill1lll1l11ll.clear();
         this.IllII1llI1llI = null;
         this.IlllIIlIl = null;
         this.l1IlllIIlll1lllI1lI1l1Il1 = null;
         this.version++;
      } else {
         throw new IllegalStateException();
      }
   }
}
