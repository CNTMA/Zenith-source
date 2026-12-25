package org.zenith;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;

public final class I11I11lIIIl11l {
   public static final int lI1IlIIlII1111 = 36;
   public static final float l1lIl111III = 0.8F;
   public static final String I1llll1I1l1IllI = "Funtime 1.21";
   public static final String I11lI11II11lllI11l11IllIl11 = "HolyWorld";
   private final String l1ll1ll1l111;
   private final ItemFilter[] IIIl1II1I111llI = new ItemFilter[36];
   private final int[] I11lII1ll11lIIl11I = new int[36];
   private final long[] l1Illl1lIIIII111ll = new long[36];
   private final float[] lIlllIlIllI1Il1I = new float[36];
   private static final int __avt = 23070;

   private static boolean lIll1l111l1l11II11I1II11II1(int var0) {
      return var0 >= 0 && var0 < 36;
   }

   public static int IllI1l1l1(ItemFilter var0) {
      return var0 != null && !var0.ClientTickEvent().isEmpty() ? Math.max(1, var0.ClientTickEvent().getCount()) : 1;
   }

   public boolean isEmpty() {
      for (int var1 = 0; var1 < 36; var1++) {
         if (!this.ChatReceiveEvent(var1)) {
            return false;
         }
      }

      return true;
   }

   public void JsonFileUtils(int var1, int var2) {
      if (lIll1l111l1l11II11I1II11II1(var1)) {
         ItemFilter var3 = this.RenderScreenEvent(var1);
         this.I11lII1ll11lIIl11I[var1] = var3 == null ? 0 : Math.max(1, Math.min(l1lll11l1l(var3), var2));
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public boolean ChatReceiveEvent(int var1) {
      ItemFilter var2 = this.RenderScreenEvent(var1);
      return var2 == null || var2.ClientTickEvent().isEmpty();
   }

   public static int l1lll11l1l(ItemFilter var0) {
      if (var0 == null || var0.ClientTickEvent().isEmpty()) {
         return 64;
      } else {
         return I1lIIII1III1lIlIl1l(var0) ? 64 : Math.min(64, Math.max(1, var0.ClientTickEvent().getMaxCount()));
      }
   }

   public boolean Il1II11111lIl1l1lllllllI11I(ItemFilter var1) {
      return false;
   }

   public float lll111IIIlI1Il1l1Ill1Il1l(int var1) {
      return lIll1l111l1l11II11I1II11II1(var1) && l1IIl11lI(this.RenderScreenEvent(var1)) ? this.lIlllIlIllI1Il1I[var1] : 0.0F;
   }

   public static List<ItemFilter> I11l1l11ll1I1lIll1I1l11Il(String var0) {
      ArrayList var1 = new ArrayList();
      IIl1IlII1III1IIl1IIl var2 = II1Il11l111II11IIl.l1I1IlllIlI().I1l1llll1llIlIl1II11II_R1();
      if (lllIIIll111lI(var0)) {
         var1.addAll(var2.Illl1IlIlI1Il11ll11());
      } else {
         var1.addAll(var2.PostRenderTickEvent());
      }

      var1.addAll(var2.MovementPacketEvent());
      return var1;
   }

   public void Il11I11IIIl11l1I1() {
      for (int var1 = 0; var1 < 36; var1++) {
         this.PacketEvent(var1);
      }
   }

   public int I1llIllI1IIlI1l11IIlI1llIIlI() {
      int var1 = 0;

      for (int var2 = 0; var2 < 36; var2++) {
         if (!this.ChatReceiveEvent(var2)) {
            var1++;
         }
      }

      return var1;
   }

   public static boolean lllIIIll111lI(String var0) {
      return "Funtime 1.21".equals(var0);
   }

   public String IllIl11lIIll1111111II1l11l1I() {
      if (__avt == 23070) {
         return this.l1ll1ll1l111;
      } else {
         throw new IllegalStateException();
      }
   }

   public I11I11lIIIl11l(String var1) {
      this.l1ll1ll1l111 = var1;
   }

   public void MojangApi(int var1, float var2) {
      if (lIll1l111l1l11II11I1II11II1(var1)) {
         this.lIlllIlIllI1Il1I[var1] = Math.max(0.0F, Math.min(1.0F, var2));
      }
   }

   public void PacketEvent(int var1) {
      if (lIll1l111l1l11II11I1II11II1(var1)) {
         this.IIIl1II1I111llI[var1] = null;
         this.I11lII1ll11lIIl11I[var1] = 0;
         this.l1Illl1lIIIII111ll[var1] = 0L;
         this.lIlllIlIllI1Il1I[var1] = 0.0F;
      }
   }

   public ItemFilter Il1II11111lIl1l1lllllllI11I(ItemStack var1) {
      if (var1 != null && !var1.isEmpty()) {
         ItemFilter var2 = null;

         for (ItemFilter var4 : I11l1l11ll1I1lIll1I1l11Il(this.l1ll1ll1l111)) {
            if (var4.IllI1l1l1(var1)) {
               if (var4.getClass() != ItemFilter.class) {
                  return var4;
               }

               if (var2 == null) {
                  var2 = var4;
               }
            }
         }

         return var2;
      } else {
         return null;
      }
   }

   public void load(JsonObject var1) {
      this.Il11I11IIIl11l1I1();
      if (var1 != null && var1.has("slots") && var1.get("slots").isJsonArray()) {
         for (JsonElement var3 : var1.getAsJsonArray("slots")) {
            if (var3.isJsonObject()) {
               JsonObject var4 = var3.getAsJsonObject();
               int var5 = var4.has("slot") ? var4.get("slot").getAsInt() : -1;
               if (lIll1l111l1l11II11I1II11II1(var5)) {
                  ItemFilter var6 = this.Il1II11Ill1Il11l1llIl11lIIIIl(
                     var4.has("search") ? var4.get("search").getAsString() : null, var4.has("item") ? var4.get("item").getAsString() : null
                  );
                  if (var6 != null) {
                     this.II1Il11l111II11IIl(var5, var6);
                     if (var4.has("count")) {
                        this.JsonFileUtils(var5, var4.get("count").getAsInt());
                     }

                     if (var4.has("price")) {
                        this.IllI1l1l1(var5, var4.get("price").getAsLong());
                     }

                     if (var4.has("durability")) {
                        this.MojangApi(var5, var4.get("durability").getAsFloat());
                     }
                  }
               }
            }
         }
      }
   }

   public static boolean l1IIl11lI(ItemFilter var0) {
      if (var0 == null || var0.ClientTickEvent().isEmpty()) {
         return false;
      } else {
         return "Шлем Солнца".equals(var0.l1llIlll1IIIIll11l1l11lII()) ? false : var0.ClientTickEvent().getMaxDamage() > 0;
      }
   }

   public int l1lIIIllIlI1lI11I1IIIl111I() {
      for (int var1 = 0; var1 < 36; var1++) {
         if (this.ChatReceiveEvent(var1)) {
            return var1;
         }
      }

      return -1;
   }

   public void IlllIlllllllIIlI1lI11I11lIll(int var1, int var2) {
      if (lIll1l111l1l11II11I1II11II1(var1) && lIll1l111l1l11II11I1II11II1(var2) && var1 != var2) {
         this.IIIl1II1I111llI[var2] = this.IIIl1II1I111llI[var1];
         this.I11lII1ll11lIIl11I[var2] = this.I11lII1ll11lIIl11I[var1];
         this.l1Illl1lIIIII111ll[var2] = this.l1Illl1lIIIII111ll[var1];
         this.lIlllIlIllI1Il1I[var2] = this.lIlllIlIllI1Il1I[var1];
      }
   }

   private static boolean I1lIIII1III1lIlIl1l(ItemFilter var0) {
      Item var1 = var0.ClientTickEvent().getItem();
      return var1 == Items.POTION || var1 == Items.SPLASH_POTION || var1 == Items.LINGERING_POTION;
   }

   public JsonObject save() {
      JsonArray var1 = new JsonArray();

      for (int var2 = 0; var2 < 36; var2++) {
         ItemFilter var3 = this.RenderScreenEvent(var2);
         if (var3 != null && !var3.ClientTickEvent().isEmpty()) {
            JsonObject var4 = new JsonObject();
            var4.addProperty("slot", var2);
            var4.addProperty("search", var3.l1llIlll1IIIIll11l1l11lII());
            var4.addProperty("item", Registries.ITEM.getId(var3.ClientTickEvent().getItem()).toString());
            var4.addProperty("count", this.l111IlI1IIIl11I1II1l1l(var2));
            var4.addProperty("price", this.lIllI1llllIII1(var2));
            var4.addProperty("durability", this.lll111IIIlI1Il1l1Ill1Il1l(var2));
            var1.add(var4);
         }
      }

      JsonObject var5 = new JsonObject();
      var5.add("slots", var1);
      return var5;
   }

   public void IllI1l1l1(int var1, long var2) {
      if (lIll1l111l1l11II11I1II11II1(var1)) {
         this.l1Illl1lIIIII111ll[var1] = Math.max(0L, var2);
      }
   }

   public long lIllI1llllIII1(int var1) {
      return lIll1l111l1l11II11I1II11II1(var1) ? Math.max(0L, this.l1Illl1lIIIII111ll[var1]) : 0L;
   }

   public int l111IlI1IIIl11I1II1l1l(int var1) {
      ItemFilter var2 = this.RenderScreenEvent(var1);
      if (var2 == null) {
         return 0;
      }

      if (!lIIl11l111lIIl1ll(var2)) {
         return IllI1l1l1(var2);
      }

      int var3 = lIll1l111l1l11II11I1II11II1(var1) ? this.I11lII1ll11lIIl11I[var1] : 0;
      return var3 > 0 ? Math.min(l1lll11l1l(var2), var3) : IllI1l1l1(var2);
   }

   public ItemFilter RenderScreenEvent(int var1) {
      if (__avt == 23070) {
         return lIll1l111l1l11II11I1II11II1(var1) ? this.IIIl1II1I111llI[var1] : null;
      } else {
         throw new IllegalStateException();
      }
   }

   public void FriendPreferences(int var1, int var2) {
      if (lIll1l111l1l11II11I1II11II1(var1) && lIll1l111l1l11II11I1II11II1(var2) && var1 != var2) {
         ItemFilter var3 = this.IIIl1II1I111llI[var1];
         int var4 = this.I11lII1ll11lIIl11I[var1];
         long var5 = this.l1Illl1lIIIII111ll[var1];
         float var7 = this.lIlllIlIllI1Il1I[var1];
         this.IIIl1II1I111llI[var1] = this.IIIl1II1I111llI[var2];
         this.I11lII1ll11lIIl11I[var1] = this.I11lII1ll11lIIl11I[var2];
         this.l1Illl1lIIIII111ll[var1] = this.l1Illl1lIIIII111ll[var2];
         this.lIlllIlIllI1Il1I[var1] = this.lIlllIlIllI1Il1I[var2];
         this.IIIl1II1I111llI[var2] = var3;
         this.I11lII1ll11lIIl11I[var2] = var4;
         this.l1Illl1lIIIII111ll[var2] = var5;
         this.lIlllIlIllI1Il1I[var2] = var7;
      }
   }

   public void II1Il11l111II11IIl(int var1, ItemFilter var2) {
      if (lIll1l111l1l11II11I1II11II1(var1)) {
         this.IIIl1II1I111llI[var1] = var2;
         this.I11lII1ll11lIIl11I[var1] = IllI1l1l1(var2);
         this.l1Illl1lIIIII111ll[var1] = 0L;
         this.lIlllIlIllI1Il1I[var1] = l1IIl11lI(var2) ? 0.8F : 0.0F;
      }
   }

   public static boolean lIIl11l111lIIl1ll(ItemFilter var0) {
      return var0 != null && !var0.ClientTickEvent().isEmpty()
         ? var0.ClientTickEvent().getMaxCount() > 1 || I1lIIII1III1lIlIl1l(var0)
         : false;
   }

   public ItemFilter Il1II11Ill1Il11l1llIl11lIIIIl(String var1, String var2) {
      if (var1 != null && !var1.isBlank()) {
         ItemFilter var3 = null;

         for (ItemFilter var5 : I11l1l11ll1I1lIll1I1l11Il(this.l1ll1ll1l111)) {
            if (var1.equals(var5.l1llIlll1IIIIll11l1l11lII())) {
               if (var2 == null || var2.isBlank()) {
                  return var5;
               }

               if (Registries.ITEM.getId(var5.ClientTickEvent().getItem()).toString().equals(var2)) {
                  return var5;
               }

               if (var3 == null) {
                  var3 = var5;
               }
            }
         }

         return var3;
      } else {
         return null;
      }
   }
}
