package org.zenith;

import com.google.common.reflect.TypeToken;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Type;
import java.lang.runtime.ObjectMethods;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

public class Il111IlI1lI1I1IIIl11lll11l1I extends Setting {
   private List<String> IIll1lI1I1II1lIIIlI1l1I;
   private volatile int version;
   private static final Map<Block, String> IIIll11l1IllIll11III1ll11IlI = new ConcurrentHashMap<>();
   private static final Map<Item, String> IIllIl1IlIll11I = new ConcurrentHashMap<>();
   private volatile Il111IlI1lI1I1IIIl11lll11l1I.l1I1IlllIlI lIllI1lll1;
   private ToIntFunction<Block> IlIIl11I1lII11I1IlIl1111I111;
   private boolean l11Ill1l1IlI1III11Illl1l;
   private List<Il111IlI1lI1I1IIIl11lll11l1I.II1Il11l111II11IIl> lII1Il1lIllI1llI1Il111 = List.of();
   private static final Map<Item, String> I111ll1II1l1I1llI = new ConcurrentHashMap<>();
   private static final Gson l11111I1IlllIlIIIll = new Gson();
   private static final int __avt = __aetherealVaultGate();

   private static String II1Il11l111II11IIl(Block var0) {
      return IIIll11l1IllIll11III1ll11IlI.computeIfAbsent(var0, var0x -> var0x.getTranslationKey().replace("block.minecraft.", ""));
   }

   public Il111IlI1lI1I1IIIl11lll11l1I(String var1, String var2, List<String> var3, Supplier<Boolean> var4) {
      super(var1, var2);
      this.IIll1lI1I1II1lIIIlI1l1I = var3;
   }

   public Il111IlI1lI1I1IIIl11lll11l1I(String var1, List<String> var2) {
      this(var1, "", var2, () -> true);
   }

   public void II1Il11l111II11IIl(ToIntFunction<Block> var1) {
      this.IlIIl11I1lII11I1IlIl1111I111 = var1;
   }

   public static Block Il11lIII1l1lI(String var0) {
      Identifier var1 = var0 == null ? null : Identifier.tryParse("minecraft", var0);
      return var1 != null && Registries.BLOCK.containsId(var1) ? (Block)Registries.BLOCK.get(var1) : null;
   }

   public boolean l1lll11l1l(Block var1) {
      return this.contains(II1Il11l111II11IIl(var1));
   }

   public boolean contains(String var1) {
      return this.I1llII111llllllI1l1().contains(var1);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public Il111IlI1lI1I1IIIl11lll11l1I(String var1, List<String> var2, Supplier<Boolean> var3) {
      this(var1, "", var2, var3);
   }

   public static String II1Il11l111II11IIl(Item var0) {
      return I111ll1II1l1I1llI.computeIfAbsent(var0, var0x -> {
         Identifier var1 = Registries.ITEM.getId(var0x);
         return "minecraft".equals(var1.getNamespace()) ? var1.getPath() : var1.toString();
      });
   }

   public List<String> ll1l1l1I1l1II111l1IIllIl1lI1I() {
      return this.IIll1lI1I1II1lIIIlI1l1I;
   }

   public boolean lIIIIIIll1l() {
      return this.l11Ill1l1IlI1III11Illl1l;
   }

   public List<Il111IlI1lI1I1IIIl11lll11l1I.II1Il11l111II11IIl> l11I11l1l1IlI1l1l11I1lllll1() {
      return this.lII1Il1lIllI1llI1Il111;
   }

   public boolean l1I1IlllIlI(Item var1) {
      return this.contains(II1Il11l111II11IIl(var1));
   }

   public void lIIll1llIll11I11Il(List<String> var1) {
      if (__avt == 23070) {
         this.IIll1lI1I1II1lIIIlI1l1I = var1;
         this.version++;
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public void load(JsonObject var1) {
      Type var2 = (new TypeToken<List<String>>() {
         private static final int __avt = 0;

         private static int __aetherealVaultGate() {
            return 0;
         }
      }).getType();
      JsonElement var3 = var1.get(String.valueOf(this.key));
      if (var3 != null && var3.isJsonArray()) {
         List var4 = (List)l11111I1IlllIlIIIll.fromJson(var3, var2);
         this.lIIll1llIll11I11Il(var4);
      }
   }

   public ToIntFunction<Block> lI1IlIlIl111() {
      return this.IlIIl11I1lII11I1IlIl1111I111;
   }

   public void clear() {
      this.IIll1lI1I1II1lIIIlI1l1I.clear();
      this.version++;
   }

   public int l1l1Il1I11IlI1I1l1IIl1l1111lIl() {
      return this.version;
   }

   public void IllI1l1l1(Block var1) {
      this.remove(var1.getTranslationKey().replace("block.minecraft.", ""));
   }

   public Il111IlI1lI1I1IIIl11lll11l1I II1Il11l111II11IIl(Il111IlI1lI1I1IIIl11lll11l1I.II1Il11l111II11IIl... var1) {
      if (__avt == 23070) {
         this.l11Ill1l1IlI1III11Illl1l = true;
         this.lII1Il1lIllI1llI1Il111 = List.of(var1);
         return this;
      } else {
         throw new IllegalStateException();
      }
   }

   public void lIIl11l111lIIl1ll(Item var1) {
      this.remove(var1.getTranslationKey().replace("item.minecraft.", ""));
   }

   public boolean l1IIl11lI(Item var1) {
      return this.contains(IllI1l1l1(var1));
   }

   @Override
   public void safe(JsonObject var1) {
      var1.add(String.valueOf(this.key), l11111I1IlllIlIIIll.toJsonTree(this.ll1l1l1I1l1II111l1IIllIl1lI1I()));
   }

   private Set<String> I1llII111llllllI1l1() {
      List var1 = this.IIll1lI1I1II1lIIIlI1l1I;
      int var2 = this.version;
      Il111IlI1lI1I1IIIl11lll11l1I.l1I1IlllIlI var3 = this.lIllI1lll1;
      if (var3 == null || var3.version() != var2 || var3.IllIll1IIII11l1I1Il11lII1l1lIl() != var1) {
         Object[] var4 = var1.toArray();
         HashSet var5 = new HashSet(Math.max(16, var4.length * 2));

         for (Object var9 : var4) {
            var5.add((String)var9);
         }

         var3 = new Il111IlI1lI1I1IIIl11lll11l1I.l1I1IlllIlI(var2, var1, var5);
         this.lIllI1lll1 = var3;
      }

      return var3.IlI111l11II1();
   }

   public void l1lll11l1l() {
   }

   private static String IllI1l1l1(Item var0) {
      return IIllIl1IlIll11I.computeIfAbsent(var0, var0x -> var0x.getTranslationKey().replace("item.minecraft.", ""));
   }

   public void remove(String var1) {
      this.IIll1lI1I1II1lIIIlI1l1I.removeIf(var1::equals);
      this.version++;
   }

   public void lI11lIlllIIlIIl1IlIll1II1(String var1) {
      if (!this.IIll1lI1I1II1lIIIlI1l1I.contains(var1)) {
         this.IIll1lI1I1II1lIIIlI1l1I.add(var1);
         this.version++;
      }
   }

   public void l1lll11l1l(Item var1) {
      this.lI11lIlllIIlIIl1IlIll1II1(var1.getTranslationKey().replace("item.minecraft.", ""));
   }

   public void l1I1IlllIlI(Block var1) {
      this.lI11lIlllIIlIIl1IlIll1II1(var1.getTranslationKey().replace("block.minecraft.", ""));
   }

   public static final class II1Il11l111II11IIl {
      private final String ll1I11lllI11IIIII1I1I1lIllIl;
      private final Item lI11l1lI1I1Illl1II1;
      private final String lI1II1lIlll1IIlII11l1II;
      private final String l1lIIIllII;
      private static final int __avt = 23070;

      public Item I11lI1II1() {
         return this.lI11l1lI1I1Illl1II1;
      }

      public String name() {
         return this.lI1II1lIlll1IIlII11l1II;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.ll1I11lllI11IIIII1I1I1lIllIl, this.lI11l1lI1I1Illl1II1, this.lI1II1lIlll1IIlII11l1II, this.l1lIIIllII);
      }

      public II1Il11l111II11IIl(String var1, Item var2, String var3, String var4) {
         this.ll1I11lllI11IIIII1I1I1lIllIl = var1;
         this.lI11l1lI1I1Illl1II1 = var2;
         this.lI1II1lIlll1IIlII11l1II = var3;
         this.l1lIIIllII = var4;
      }

      public String description() {
         return this.l1lIIIllII;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "key=" + this.ll1I11lllI11IIIII1I1I1lIllIl + ", " + "icon=" + this.lI11l1lI1I1Illl1II1 + ", " + "name=" + this.lI1II1lIlll1IIlII11l1II + ", " + "description=" + this.l1lIIIllII + "]";
      }

      public String key() {
         return this.ll1I11lllI11IIIII1I1I1lIllIl;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class l1I1IlllIlI {
      private final int version;
      private final List<String> l1llII1I1l11Ill1I1I;
      private final Set<String> I1IlIIIlIl1I1lIIIIllIl1l111;
      private static final int __avt = 23070;

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.version, this.l1llII1I1l11Ill1I1I, this.I1IlIIIlIl1I1lIIIIllIl1l111);
      }

      public Set<String> IlI111l11II1() {
         return this.I1IlIIIlIl1I1lIIIIllIl1l111;
      }

      @Override
      public final String toString() {
         return "l1I1IlllIlI[" + "version=" + this.version + ", " + "source=" + this.l1llII1I1l11Ill1I1I + ", " + "keys=" + this.I1IlIIIlIl1I1lIIIIllIl1l111 + "]";
      }

      public int version() {
         return this.version;
      }

      private l1I1IlllIlI(int var1, List<String> var2, Set<String> var3) {
         this.version = var1;
         this.l1llII1I1l11Ill1I1I = var2;
         this.I1IlIIIlIl1I1lIIIIllIl1l111 = var3;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public List<String> IllIll1IIII11l1I1Il11lII1l1lIl() {
         return this.l1llII1I1l11Ill1I1I;
      }
   }
}
