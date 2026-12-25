package org.zenith;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import lombok.Generated;

public class ListSetting extends Setting {
   private final List<ListSetting.II1Il11l111II11IIl> lIl1IlIIlIlll11lll1II1111I;
   private final List<List<String>> Il1l1ll1II1l = new ArrayList<>();
   private static final String IIllIII1I1II11lIIlllI1lI1l = ".known";
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public ListSetting(String var1) {
      this(var1, "");
   }

   public List<String> lI1ll11lll1I1Il1() {
      ArrayList var1 = new ArrayList();
      int var2 = 0;

      for (int var3 = this.lIl1IlIIlIlll11lll1II1111I.size(); var2 < var3; var2++) {
         ListSetting.II1Il11l111II11IIl var4 = this.lIl1IlIIlIlll11lll1II1111I.get(var2);
         if (var4.isEnabled()) {
            var1.add(var4.getKey());
         }
      }

      return Collections.unmodifiableList(var1);
   }

   @Generated
   public List<ListSetting.II1Il11l111II11IIl> l1l1lII1Il1ll() {
      return this.lIl1IlIIlIlll11lll1II1111I;
   }

   @Override
   public void safe(JsonObject var1) {
      StringBuilder var2 = new StringBuilder();
      int var3 = 0;

      for (ListSetting.II1Il11l111II11IIl var5 : this.l1l1lII1Il1ll()) {
         if (this.Il11llII1l1(var5.getKey()).isEnabled()) {
            var2.append(var5.getKey()).append("\n");
         }

         var3++;
      }

      var1.addProperty(this.key, var2.toString());
      StringBuilder var7 = new StringBuilder();

      for (ListSetting.II1Il11l111II11IIl var6 : this.l1l1lII1Il1ll()) {
         var7.append(var6.getKey()).append("\n");
      }

      var1.addProperty(this.key + ".known", var7.toString());
   }

   @Generated
   public List<List<String>> l1l1I1lII1II() {
      return this.Il1l1ll1II1l;
   }

   public ListSetting(String var1, ListSetting.II1Il11l111II11IIl... var2) {
      this(var1, "", var2);
   }

   private boolean IllI1l1l1(int var1) {
      return false;
   }

   public boolean lIl1I1I1l1Il(String var1) {
      ListSetting.II1Il11l111II11IIl var2 = this.Il11llII1l1(var1);
      return var2 != null && var2.isEnabled();
   }

   private void l1I1IlllIlI(ListSetting.II1Il11l111II11IIl var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      for (List var3 : this.Il1l1ll1II1l) {
         if (var3.contains(var1.getKey())) {
            for (String var5 : var3) {
               if (!var5.equals(var1.getKey())) {
                  ListSetting.II1Il11l111II11IIl var6 = this.Il11llII1l1(var5);
                  if (var6 != null) {
                     var6.enabled = false;
                  }
               }
            }
         }
      }
   }

   public ListSetting.II1Il11l111II11IIl I1I1lI1Illl1I1Il(int var1) {
      return this.lIl1IlIIlIlll11lll1II1111I.get(var1);
   }

   public ListSetting l1I1IlllIlI(String... var1) {
      if (__avt == 23070) {
         this.Il1l1ll1II1l.add(List.of(var1));
         ListSetting.II1Il11l111II11IIl var2 = null;

         for (String var6 : var1) {
            ListSetting.II1Il11l111II11IIl var7 = this.Il11llII1l1(var6);
            if (var7 != null && var7.isEnabled()) {
               if (var2 == null) {
                  var2 = var7;
               } else {
                  var7.enabled = false;
               }
            }
         }

         return this;
      } else {
         throw new IllegalStateException();
      }
   }

   public ListSetting(String var1, String var2) {
      super(var1, var2);
      this.lIl1IlIIlIlll11lll1II1111I = new ArrayList<>();
   }

   @Override
   public void load(JsonObject var1) {
      HashSet var2 = null;
      if (var1.has(this.key + ".known")) {
         var2 = new HashSet<>(List.of(var1.get(this.key + ".known").getAsString().split("\n")));
      }

      for (ListSetting.II1Il11l111II11IIl var4 : this.l1l1lII1Il1ll()) {
         boolean var5 = var2 != null ? !var2.contains(var4.getKey()) : var4.l11llllI1IIllIl1I;
         var4.setEnabled(var5 && var4.l1Ill1l11II11lllllI);
      }

      String[] var9 = var1.get(String.valueOf(this.key)).getAsString().split("\n");

      for (String var7 : var9) {
         ListSetting.II1Il11l111II11IIl var8 = this.Il11llII1l1(var7);
         if (var8 != null) {
            this.Il11llII1l1(var7).setEnabled(true);
         }
      }
   }

   public ListSetting(String var1, String var2, ListSetting.II1Il11l111II11IIl... var3) {
      super(var1, var2);
      this.lIl1IlIIlIlll11lll1II1111I = new ArrayList<>(Arrays.asList(var3));
      this.lIl1IlIIlIlll11lll1II1111I.forEach(var1x -> var1x.l1Il1IlII11lIl1II1IlIlII = this);
   }

   public boolean EmoteManager(int var1) {
      if (var1 >= this.l1l1lII1Il1ll().size()) {
         return false;
      }

      ListSetting.II1Il11l111II11IIl var2 = this.I1I1lI1Illl1I1Il(var1);
      return var2 != null && var2.isEnabled();
   }

   public ListSetting.II1Il11l111II11IIl Il11llII1l1(String var1) {
      int var2 = 0;

      for (int var3 = this.lIl1IlIIlIlll11lll1II1111I.size(); var2 < var3; var2++) {
         ListSetting.II1Il11l111II11IIl var4 = this.lIl1IlIIlIlll11lll1II1111I.get(var2);
         if (var4.getKey().equalsIgnoreCase(var1)) {
            return var4;
         }
      }

      return null;
   }

   public static ListSetting II1Il11l111II11IIl(String var0, String var1, List<String> var2) {
      ListSetting.II1Il11l111II11IIl[] var3 = var2.stream()
         .map(var0x -> new ListSetting.II1Il11l111II11IIl(var0x, true))
         .toArray(ListSetting.II1Il11l111II11IIl[]::new);
      return new ListSetting(var0, var1, var3);
   }

   public static ListSetting l1lll11l1l(String var0, List<String> var1) {
      return II1Il11l111II11IIl(var0, "", var1);
   }

   public List<ListSetting.II1Il11l111II11IIl> lI1II1IlI1lI1llllllIll1l1() {
      ArrayList var1 = new ArrayList();
      int var2 = 0;

      for (int var3 = this.lIl1IlIIlIlll11lll1II1111I.size(); var2 < var3; var2++) {
         ListSetting.II1Il11l111II11IIl var4 = this.lIl1IlIIlIlll11lll1II1111I.get(var2);
         if (var4.isEnabled()) {
            var1.add(var4);
         }
      }

      return var1;
   }

   public static class II1Il11l111II11IIl {
      private boolean enabled;
      private final boolean l1Ill1l11II11lllllI;
      private boolean l11llllI1IIllIl1I;
      private ListSetting l1Il1IlII11lIl1II1IlIlII;
      private final String l111llI1lll;
      private static final int __avt = 23070;

      @Generated
      public boolean isEnabled() {
         return this.enabled;
      }

      private II1Il11l111II11IIl(String var1, boolean var2) {
         this.enabled = var2;
         this.l1Ill1l11II11lllllI = var2;
         this.l111llI1lll = var1;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public ListSetting.II1Il11l111II11IIl lIll1llIlIll11() {
         this.l11llllI1IIllIl1I = true;
         return this;
      }

      public void setEnabled(boolean var1) {
         this.enabled = var1;
         if (var1 && this.l1Il1IlII11lIl1II1IlIlII != null) {
            this.l1Il1IlII11lIl1II1IlIlII.l1I1IlllIlI(this);
         }
      }

      public byte[] I1II1lI11l1111IIl() {
         return null;
      }

      public void toggle() {
         this.setEnabled(!this.enabled);
      }

      public String getKey() {
         if (__avt == 23070) {
            return this.l111llI1lll;
         } else {
            throw new IllegalStateException();
         }
      }

      @Generated
      public boolean I1II1lI11l1111IIl_R1() {
         return this.l11llllI1IIllIl1I;
      }

      @Generated
      public ListSetting llII1II1lllIIlII1llll() {
         return this.l1Il1IlII11lIl1II1IlIlII;
      }

      @Generated
      public boolean l111IlIIlll1IlIIIIIII1lllI1() {
         return this.l1Ill1l11II11lllllI;
      }

      public II1Il11l111II11IIl(ListSetting var1, String var2, boolean var3) {
         this.enabled = var3;
         this.l1Ill1l11II11lllllI = var3;
         this.l111llI1lll = var2;
         this.l1Il1IlII11lIl1II1IlIlII = var1;
         var1.lIl1IlIIlIlll11lll1II1111I.add(this);
      }

      public String getName() {
         if (__avt == 23070) {
            return org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate(this.l111llI1lll);
         } else {
            throw new IllegalStateException();
         }
      }

      public static ListSetting.II1Il11l111II11IIl lII1l1lll1(String var0) {
         return new ListSetting.II1Il11l111II11IIl(var0, true);
      }

      public static ListSetting.II1Il11l111II11IIl Ill111IlI11l(String var0, boolean var1) {
         return new ListSetting.II1Il11l111II11IIl(var0, var1);
      }
   }
}
