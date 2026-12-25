package org.zenith;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import texture2.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.CustomModelDataComponent;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public final class I11l1l11ll1I1lIll1I1l11Il {
   private static final DateTimeFormatter l1I11II1lIII1l1IIIII11Il11l1 = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
   private static final DateTimeFormatter ll1IlIII111l1lIIIlI1l11 = DateTimeFormatter.ofPattern("HH:mm:ss.SSS");
   private static final Gson lllI1l1lIl1lI1IIIIll1I = new GsonBuilder().disableHtmlEscaping().create();
   private static final int lII1l1Il111II1lIIlII1IIl1I = 600;
   private final Map<String, Integer> ll1lIIIII = new TreeMap<>();
   private BufferedWriter lIIII1I1ll11lllII11ll1l11l;
   private File file;
   private long startedAt;
   private static final int __avt = __aetherealVaultGate();

   public JsonObject Il1111IIl1I1lll1I11IlI(String var1) {
      JsonObject var2 = new JsonObject();
      var2.addProperty("t", LocalDateTime.now().format(ll1IlIII111l1lIIIlI1l11));
      var2.addProperty("ms", this.llIII1IIllIl());
      var2.addProperty("type", var1);
      return var2;
   }

   public static JsonArray PlayerTickEndEvent(BlockPos var0) {
      JsonArray var1 = new JsonArray();
      var1.add(var0.getX());
      var1.add(var0.getY());
      var1.add(var0.getZ());
      return var1;
   }

   public static String llI11Il1II1ll1I1IIIII11(ItemStack var0) {
      return IIl1III1I1IlllI1IlIllII1l1lIll(Registries.ITEM.getId(var0.getItem()).toString());
   }

   public synchronized Map<String, Integer> IIIlII1I1lIll1II11l1I1I1l() {
      return new TreeMap<>(this.ll1lIIIII);
   }

   public static String IllllI1lIIIIl1I1lll111(ItemStack var0) {
      if (var0 != null && !var0.isEmpty()) {
         String var1 = llI11Il1II1ll1I1IIIII11(var0) + " x" + var0.getCount();
         if (var0.contains(DataComponentTypes.CUSTOM_NAME)) {
            var1 = var1 + " «" + var0.getName().getString() + "»";
         }

         if (var0.isDamageable()) {
            var1 = var1 + " " + (var0.getMaxDamage() - var0.getDamage()) + "/" + var0.getMaxDamage();
         }

         return var1;
      } else {
         return "";
      }
   }

   public static File l1l111I1ll11II1l1ll() {
      if (__avt == 23070) {
         return new File(II1Il11l111II11IIl.lIIl11l111lIIl1ll, "ftmine/records");
      } else {
         throw new IllegalStateException();
      }
   }

   public synchronized void lIIl1llIlI1I11Il1I1Illll(JsonObject var1) {
      if (this.lIIII1I1ll11lllII11ll1l11l != null) {
         try {
            this.lIIII1I1ll11lllII11ll1l11l.write(lllI1l1lIl1lI1IIIIll1I.toJson(var1));
            this.lIIII1I1ll11lllII11ll1l11l.newLine();
            this.lIIII1I1ll11lllII11ll1l11l.flush();
            this.ll1lIIIII.merge(var1.get("type").getAsString(), 1, Integer::sum);
         } catch (IOException var3) {
         }
      }
   }

   public long llIII1IIllIl() {
      return System.currentTimeMillis() - this.startedAt;
   }

   private static String I11II1lllIIlllII1I1(String var0) {
      String var1 = var0.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9._-]", "_");
      return var1.isBlank() ? "unknown" : var1;
   }

   public File getFile() {
      return this.file;
   }

   public boolean isActive() {
      if (__avt == 23070) {
         return this.lIIII1I1ll11lllII11ll1l11l != null;
      } else {
         throw new IllegalStateException();
      }
   }

   public synchronized boolean l11IlII1111I1IlIll11llll11lI1(String var1) {
      this.stop();
      File var2 = l1l111I1ll11II1l1ll();
      this.file = new File(var2, I11II1lllIIlllII1I1(var1) + "_" + LocalDateTime.now().format(l1I11II1lIII1l1IIIII11Il11l1) + ".jsonl");

      try {
         Files.createDirectories(var2.toPath());
         this.lIIII1I1ll11lllII11ll1l11l = Files.newBufferedWriter(this.file.toPath(), StandardCharsets.UTF_8);
      } catch (IOException var4) {
         this.lIIII1I1ll11lllII11ll1l11l = null;
         return false;
      }

      this.ll1lIIIII.clear();
      this.startedAt = System.currentTimeMillis();
      return true;
   }

   public static String MojangApi(Block var0) {
      return IIl1III1I1IlllI1IlIllII1l1lIll(Registries.BLOCK.getId(var0).toString());
   }

   public static JsonArray I111IIll11l(Vec3d var0) {
      JsonArray var1 = new JsonArray();
      var1.add(round(var0.x));
      var1.add(round(var0.y));
      var1.add(round(var0.z));
      return var1;
   }

   public static JsonObject II1Il11l111II11IIl(int var0, ItemStack var1) {
      JsonObject var2 = new JsonObject();
      var2.addProperty("slot", var0);
      var2.addProperty("id", llI11Il1II1ll1I1IIIII11(var1));
      var2.addProperty("count", var1.getCount());
      var2.addProperty("name", var1.getName().getString());
      LoreComponent var3 = (LoreComponent)var1.get(DataComponentTypes.LORE);
      if (var3 != null && !var3.lines().isEmpty()) {
         JsonArray var4 = new JsonArray();
         var3.lines().forEach(var1x -> var4.add(var1x.getString()));
         var2.add("lore", var4);
      }

      if (var1.isDamageable()) {
         var2.addProperty("durability", var1.getMaxDamage() - var1.getDamage() + "/" + var1.getMaxDamage());
      }

      ItemEnchantmentsComponent var8 = var1.getEnchantments();
      if (!var8.isEmpty()) {
         JsonObject var5 = new JsonObject();

         for (Entry var7 : var8.getEnchantmentEntries()) {
            var5.addProperty(((RegistryEntry)var7.getKey()).getIdAsString(), var7.getIntValue());
         }

         var2.add("enchantments", var5);
      }

      CustomModelDataComponent var9 = (CustomModelDataComponent)var1.get(DataComponentTypes.CUSTOM_MODEL_DATA);
      if (var9 != null) {
         var2.addProperty("customModelData", var9.toString());
      }

      NbtComponent var10 = (NbtComponent)var1.get(DataComponentTypes.CUSTOM_DATA);
      if (var10 != null && !var10.isEmpty()) {
         String var11 = var10.copyNbt().toString();
         var2.addProperty("customData", var11.length() > 600 ? var11.substring(0, 600) + "…" : var11);
      }

      return var2;
   }

   public synchronized void stop() {
      if (this.lIIII1I1ll11lllII11ll1l11l != null) {
         try {
            this.lIIII1I1ll11lllII11ll1l11l.close();
         } catch (IOException var2) {
         }

         this.lIIII1I1ll11lllII11ll1l11l = null;
      }
   }

   private static String IIl1III1I1IlllI1IlIllII1l1lIll(String var0) {
      return var0.startsWith("minecraft:") ? var0.substring("minecraft:".length()) : var0;
   }

   public static double round(double var0) {
      return Math.round(var0 * 100.0) / 100.0;
   }

   public static String Illll1l1l1Il(BlockState var0) {
      return MojangApi(var0.getBlock());
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
