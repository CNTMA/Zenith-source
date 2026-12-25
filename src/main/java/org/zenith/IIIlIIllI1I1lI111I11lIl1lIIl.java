package org.zenith;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.JsonOps;
import lombok.Generated;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryOps;
import net.minecraft.util.Identifier;

public class IIIlIIllI1I1lI111I11lIl1lIIl {
   private String IIl1lI1I11llI11ll;
   private String WardrobeSlot;
   private int count;
   private int l1I1I1l1ll1lI1l11IlIllllIIll;
   private long IIlIll11lllIlIlII11l11IlI;
   private int l11llIIllI1Il1;
   private String IllII1lll;
   private String lI1Illl1ll11;
   private static final int __avt = 23070;

   @Generated
   public int lIlI1I11111I11lI1() {
      return this.l11llIIllI1Il1;
   }

   @Generated
   public int IIIl1lllllIl1lIIIlI1lI() {
      return this.l1I1I1l1ll1lI1l11IlIllllIIll;
   }

   @Generated
   public String lII1llIIlII11Ill1I1IlIlIl() {
      return this.IllII1lll;
   }

   @Generated
   public void ll1I1I1Il1l111l1I11Ill11I11l1(String var1) {
      this.IIl1lI1I11llI11ll = var1;
   }

   @Generated
   public void l11I1l1l11l111IIl1(String var1) {
      this.IllII1lll = var1;
   }

   public static void load(String var0) {
   }

   @Generated
   public void Illll1l1l1Il(int var1) {
      this.l1I1I1l1ll1lI1l11IlIllllIIll = var1;
   }

   public static IIIlIIllI1I1lI111I11lIl1lIIl II1Il11l111II11IIl(ItemStack var0, String var1, int var2, long var3, int var5) {
      if (__avt == 23070) {
         String var6 = Registries.ITEM.getId(var0.getItem()).toString();
         String var7 = lIll1Il1lll111l11l1I1llllI(var0);
         return new IIIlIIllI1I1lI111I11lIl1lIIl(var6, var1, var0.getCount(), var2, var3, var5, var7);
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public long I1llIlIl1lIlllIIllIll1() {
      return this.IIlIll11lllIlIlII11l11IlI;
   }

   @Generated
   public void I1l1llll1llIlIl1II11II(int var1) {
      this.count = var1;
   }

   public ItemStack l1lI1I111Ill() {
      if (this.IllII1lll != null && !this.IllII1lll.isEmpty()) {
         try {
            MinecraftClient var1 = MinecraftClient.getInstance();
            ClientWorld var2 = var1.world;
            if (var2 == null) {
               throw new IllegalStateException("World is not loaded");
            }

            JsonElement var3 = JsonParser.parseString(this.IllII1lll);
            RegistryOps var4 = var2.getRegistryManager().getOps(JsonOps.INSTANCE);
            DataResult var5 = ItemStack.CODEC.decode(var4, var3);
            if (var5.result().isPresent()) {
               return (ItemStack)((Pair)var5.result().get()).getFirst();
            }
         } catch (Exception var6) {
         }
      }

      Item var7 = (Item)Registries.ITEM.get(Identifier.tryParse(this.IIl1lI1I11llI11ll));
      return new ItemStack(var7, this.count);
   }

   public void load(JsonObject var1) {
      if (var1.has("itemId")) {
         this.IIl1lI1I11llI11ll = var1.get("itemId").getAsString();
      }

      if (var1.has("searchName")) {
         this.WardrobeSlot = var1.get("searchName").getAsString();
      }

      if (var1.has("count")) {
         this.count = var1.get("count").getAsInt();
      }

      if (var1.has("slotId")) {
         this.l1I1I1l1ll1lI1l11IlIllllIIll = var1.get("slotId").getAsInt();
      }

      if (var1.has("maxSumBuy")) {
         this.IIlIll11lllIlIlII11l11IlI = var1.get("maxSumBuy").getAsLong();
      }

      if (var1.has("countBuy")) {
         this.l11llIIllI1Il1 = var1.get("countBuy").getAsInt();
      }

      if (var1.has("componentsJson")) {
         this.IllII1lll = var1.get("componentsJson").getAsString();
      }

      if (var1.has("extraSettingsJson")) {
         this.lI1Illl1ll11 = var1.get("extraSettingsJson").getAsString();
      }
   }

   public IIIlIIllI1I1lI111I11lIl1lIIl(String var1, String var2, int var3, int var4, long var5, int var7, String var8, String var9) {
      this.IIl1lI1I11llI11ll = var1;
      this.WardrobeSlot = var2;
      this.count = var3;
      this.l1I1I1l1ll1lI1l11IlIllllIIll = var4;
      this.IIlIll11lllIlIlII11l11IlI = var5;
      this.l11llIIllI1Il1 = var7;
      this.IllII1lll = var8;
      this.lI1Illl1ll11 = var9;
   }

   public JsonObject save() {
      JsonObject var1 = new JsonObject();
      var1.addProperty("itemId", this.IIl1lI1I11llI11ll);
      if (this.WardrobeSlot != null) {
         var1.addProperty("searchName", this.WardrobeSlot);
      }

      var1.addProperty("count", this.count);
      var1.addProperty("slotId", this.l1I1I1l1ll1lI1l11IlIllllIIll);
      var1.addProperty("maxSumBuy", this.IIlIll11lllIlIlII11l11IlI);
      var1.addProperty("countBuy", this.l11llIIllI1Il1);
      if (this.IllII1lll != null) {
         var1.addProperty("componentsJson", this.IllII1lll);
      }

      if (this.lI1Illl1ll11 != null) {
         var1.addProperty("extraSettingsJson", this.lI1Illl1ll11);
      }

      return var1;
   }

   public static String lIll1Il1lll111l11l1I1llllI(ItemStack var0) {
      if (__avt == 23070) {
         try {
            MinecraftClient var1 = MinecraftClient.getInstance();
            ClientWorld var2 = var1.world;
            if (var2 == null) {
               return null;
            }

            RegistryOps var3 = var2.getRegistryManager().getOps(JsonOps.INSTANCE);
            DataResult var4 = ItemStack.CODEC.encodeStart(var3, var0);
            if (var4.result().isPresent()) {
               return ((JsonElement)var4.result().get()).toString();
            }
         } catch (Exception var5) {
         }

         return null;
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public String l1llIlll1IIIIll11l1l11lII() {
      return this.WardrobeSlot;
   }

   @Generated
   public void ll1II11l1lI1llI(String var1) {
      this.WardrobeSlot = var1;
   }

   @Generated
   public String llIIIIllIIl11l11I1llll1I11I() {
      return this.IIl1lI1I11llI11ll;
   }

   public IIIlIIllI1I1lI111I11lIl1lIIl() {
   }

   public IIIlIIllI1I1lI111I11lIl1lIIl(String var1, String var2, int var3, int var4, long var5, int var7, String var8) {
      this(var1, var2, var3, var4, var5, var7, var8, null);
   }

   @Generated
   public void IIIl1lIl1I1111llIlI1IIlIlI(long var1) {
      this.IIlIll11lllIlIlII11l11IlI = var1;
   }

   @Generated
   public void CaptchaLogger(int var1) {
      this.l11llIIllI1Il1 = var1;
   }

   @Generated
   public void Il1II1lIlll11II1111II1(String var1) {
      this.lI1Illl1ll11 = var1;
   }

   @Generated
   public int getCount() {
      return this.count;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Generated
   public String I111lII1() {
      return this.lI1Illl1ll11;
   }
}
