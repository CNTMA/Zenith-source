package org.zenith;

import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;

public final class lI11l1lIlIlI1l {
   private final String IIlI11Ill11lIl1lIll;
   private final String lI11I1III1Il11lII1Ill1II;
   private final I1Il1lIll group;
   private final ItemFilter IIlI1Ill1l11IlI;
   private final String III1I1I11l;
   private final boolean lIIIll1I111Il11III11Il1I;
   private final boolean l11lll1IIl1I1ll;
   private static final int __avt = 23070;

   public I1Il1lIll Il1lllIII1l111lIIll() {
      return this.group;
   }

   public boolean I1I11ll1ll1l1lIlIllIl() {
      return this.l11lll1IIl1I1ll;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public boolean matches(ItemStack var1) {
      if (__avt == 23070) {
         return this.IIlI1Ill1l11IlI.IllI1l1l1(var1);
      } else {
         throw new IllegalStateException();
      }
   }

   public String search() {
      return this.III1I1I11l;
   }

   public ItemStack icon() {
      if (__avt == 23070) {
         ItemStack var1 = this.IIlI1Ill1l11IlI.ClientTickEvent();
         return var1 == null ? ItemStack.EMPTY : var1;
      } else {
         throw new IllegalStateException();
      }
   }

   public ItemFilter lI1lIl11Il111I() {
      return this.IIlI1Ill1l11IlI;
   }

   public String RotationManager() {
      return this.IIlI11Ill11lIl1lIll;
   }

   public boolean l1I1IlllIlI(ItemStack var1, Set<String> var2) {
      if (!var2.isEmpty()) {
         if (this.IIlI1Ill1l11IlI instanceof l11IllI1I11 var5) {
            return var5.II1Il11l111II11IIl(var1, var2);
         }

         if (this.IIlI1Ill1l11IlI instanceof lI11l1lIlIlI1l.II1Il11l111II11IIl var3) {
            return var3.II1Il11l111II11IIl(var1, var2);
         }
      }

      return this.matches(var1);
   }

   public lI11l1lIlIlI1l(String var1, String var2, I1Il1lIll var3, ItemFilter var4, String var5, boolean var6, boolean var7) {
      this.IIlI11Ill11lIl1lIll = var1;
      this.lI11I1III1Il11lII1Ill1II = var2;
      this.group = var3;
      this.IIlI1Ill1l11IlI = var4;
      this.III1I1I11l = var5;
      this.lIIIll1I111Il11III11Il1I = var6;
      this.l11lll1IIl1I1ll = var7;
   }

   public boolean lII11l1IllI1IIllI111Il() {
      return this.IIlI1Ill1l11IlI.getClass() == ItemFilter.class;
   }

   public List<lI11l1lIlIlI1l.l1I1IlllIlI> IIII111l11llll() {
      ArrayList var1 = new ArrayList();
      if (this.IIlI1Ill1l11IlI instanceof l11IllI1I11 var2) {
         for (l11II1IIl1IIlIll1IIl var5 : var2.ll1I1II1Il()) {
            var1.add(new lI11l1lIlIlI1l.l1I1IlllIlI(var5.I1I11lIII111lIll1(), var5.getName() + " " + var5.IlllI1llllII1II111IlI()));
         }
      } else if (this.IIlI1Ill1l11IlI instanceof lI11l1lIlIlI1l.II1Il11l111II11IIl var3) {
         for (String var9 : var3.I1I1I1l111lI) {
            var1.add(new lI11l1lIlIlI1l.l1I1IlllIlI(var9, var9));
         }
      }

      return var1;
   }

   public boolean IlIIll1l1lllll1I() {
      return this.lIIIll1I111Il11III11Il1I;
   }

   public String name() {
      return this.lI11I1III1Il11lII1Ill1II;
   }

   public static final class II1Il11l111II11IIl extends ItemFilter {
      private final List<String> I1I1I1l111lI;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public II1Il11l111II11IIl(Item var1, String var2, String... var3) {
         super(var1.getDefaultStack(), var2, ItemFilter.II1Il11l111II11IIl.lII1llI1Ill1lllIlll11ll11I1l);
         this.I1I1I1l111lI = List.of(var3);
      }

      public boolean II1Il11l111II11IIl(ItemStack var1, Set<String> var2) {
         if (__avt != 23070) {
            throw new IllegalStateException();
         }

         if (!super.IllI1l1l1(var1)) {
            return false;
         }

         LoreComponent var3 = (LoreComponent)var1.get(DataComponentTypes.LORE);
         if (var3 == null) {
            return false;
         }

         for (String var5 : this.I1I1I1l111lI) {
            if (!var2.contains(var5)) {
               boolean var6 = false;

               for (Text var8 : var3.lines()) {
                  if (var8.getString().contains(var5)) {
                     var6 = true;
                     break;
                  }
               }

               if (!var6) {
                  return false;
               }
            }
         }

         return true;
      }

      @Override
      public boolean IllI1l1l1(ItemStack var1) {
         if (__avt == 23070) {
            return this.II1Il11l111II11IIl(var1, Set.of());
         } else {
            throw new IllegalStateException();
         }
      }
   }

   public static final class l1I1IlllIlI {
      private final String lllllI1IIlII11ll11lI1lIllI;
      private final String Illl1Illl1IIlIIlII1llIll1;
      private static final int __avt = 23070;

      public l1I1IlllIlI(String var1, String var2) {
         this.lllllI1IIlII11ll11lI1lIllI = var1;
         this.Illl1Illl1IIlIIlII1llIll1 = var2;
      }

      public String key() {
         return this.lllllI1IIlII11ll11lI1lIllI;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final String toString() {
         return "l1I1IlllIlI[" + "key=" + this.lllllI1IIlII11ll11lI1lIllI + ", " + "label=" + this.Illl1Illl1IIlIIlII1llIll1 + "]";
      }

      public String label() {
         return this.Illl1Illl1IIlIIlII1llIll1;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.lllllI1IIlII11ll11lI1lIllI, this.Illl1Illl1IIlIIlII1llIll1);
      }
   }
}
