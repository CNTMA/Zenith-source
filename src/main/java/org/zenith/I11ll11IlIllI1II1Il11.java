package org.zenith;

import texture2.unimi.dsi.fastutil.longs.Long2ObjectMap;
import texture2.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import texture2.unimi.dsi.fastutil.longs.LongArrayList;
import texture2.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import texture2.unimi.dsi.fastutil.objects.ObjectIterator;

public final class I11ll11IlIllI1II1Il11 {
   public static final int act = 4;
   public static final int acu = 16;
   public static final int acv = 64;
   public static final byte acw = -127;
   public static final byte acx = 127;
   public static final byte acy = 0;
   private final Long2ObjectMap<l11lIIlIIllIllIl> acz = new Long2ObjectOpenHashMap();
   private static final int __avt = 23070;

   public void set(int var1, int var2, int var3, byte var4) {
      long var5 = PotionItemFilter(II11IlIlIlI1ll1(var1), II11IlIlIlI1ll1(var2), II11IlIlIlI1ll1(var3));
      l11lIIlIIllIllIl var7 = (l11lIIlIIllIllIl)this.acz.get(var5);
      if (var7 == null) {
         if (var4 == -127) {
            return;
         }

         var7 = new l11lIIlIIllIllIl(64, (byte)-127);
         this.acz.put(var5, var7);
      }

      var7.set(I11llllII1IIlI1Il1(var1), I11llllII1IIlI1Il1(var2), I11llllII1IIlI1Il1(var3), var4);
   }

   public void clear() {
      this.acz.clear();
   }

   public static int II11IlIlIlI1ll1(int var0) {
      return Math.floorDiv(var0, 64);
   }

   public boolean NbtItemFilter(int var1, int var2, int var3) {
      return this.acz.containsKey(PotionItemFilter(var1, var2, var3));
   }

   private static long I11llllII1IIlI1Il1() {
      return 0L;
   }

   public float IlIlII1l1lI1I1l1III1llllI1111(int var1, int var2, int var3) {
      if (__avt == 23070) {
         return this.l11IllI1I11(var1, var2, var3) / 127.0F;
      } else {
         throw new IllegalStateException();
      }
   }

   private static int I11llllII1IIlI1Il1(int var0) {
      return Math.floorMod(var0, 64);
   }

   private static long PotionItemFilter(int var0, int var1, int var2) {
      return (long)(var0 & 2097151) << 43 | (long)(var1 & 2097151) << 22 | var2 & 4194303;
   }

   public byte l11IllI1I11(int var1, int var2, int var3) {
      if (__avt == 23070) {
         l11lIIlIIllIllIl var4 = (l11lIIlIIllIllIl)this.acz.get(PotionItemFilter(II11IlIlIlI1ll1(var1), II11IlIlIlI1ll1(var2), II11IlIlIlI1ll1(var3)));
         return var4 == null ? -127 : var4.l11IllI1I11(I11llllII1IIlI1Il1(var1), I11llllII1IIlI1Il1(var2), I11llllII1IIlI1Il1(var3));
      } else {
         throw new IllegalStateException();
      }
   }

   public long I1IIlI1IIl11lllIllIl1l() {
      long var1 = 0L;
      ObjectIterator var3 = this.acz.values().iterator();

      while (var3.hasNext()) {
         l11lIIlIIllIllIl var4 = (l11lIIlIIllIllIl)var3.next();
         var1 += var4.I1IIlI1IIl11lllIllIl1l();
      }

      return var1;
   }

   public int lII1I1llll11lI1I1l() {
      return this.acz.size();
   }

   public static int l1lI1l11Il1lI1lII(int var0) {
      return var0 * 4;
   }

   public int IlIlIl1lll() {
      LongArrayList var1 = new LongArrayList();
      int var2 = 0;
      ObjectIterator var3 = this.acz.long2ObjectEntrySet().iterator();

      while (var3.hasNext()) {
         Entry var4 = (Entry)var3.next();
         l11lIIlIIllIllIl var5 = (l11lIIlIIllIllIl)var4.getValue();
         boolean var6 = var5.lI1lI1l1lIIl();
         if (var5.l111l11II11() && !var6) {
            var2++;
         }

         if (var5.lI1lI1l1lIIl() && var5.I1IIlllI1l1l11IIIl1l() == -127) {
            var1.add(var4.getLongKey());
         }
      }

      for (int var7 = 0; var7 < var1.size(); var7++) {
         this.acz.remove(var1.getLong(var7));
      }

      return var2;
   }

   public long lIl11IlI11l1l11l1lI1I111lIl1I() {
      long var1 = 0L;
      ObjectIterator var3 = this.acz.values().iterator();

      while (var3.hasNext()) {
         l11lIIlIIllIllIl var4 = (l11lIIlIIllIllIl)var3.next();
         var1 += var4.II1Il11l111II11IIl((byte)0);
      }

      return var1;
   }

   public int llIl1llIl1lllIII11ll1IlIlI() {
      int var1 = 0;
      ObjectIterator var2 = this.acz.values().iterator();

      while (var2.hasNext()) {
         l11lIIlIIllIllIl var3 = (l11lIIlIIllIllIl)var2.next();
         if (var3.lI1lI1l1lIIl()) {
            var1++;
         }
      }

      return var1;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
