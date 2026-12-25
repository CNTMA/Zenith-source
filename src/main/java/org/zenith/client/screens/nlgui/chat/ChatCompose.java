package org.zenith.client.screens.nlgui.chat;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.List;
import java.util.Locale;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.Inflater;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.l1I1lI1I11;
import org.zenith.base.cloud.site.IllI1l1l1;
import org.zenith.base.cloud.site.lIIl11l111lIIl1ll;

public final class ChatCompose {
   private static final int GLOBAL_BUDGET = 380;
   private static final int DIRECT_BUDGET = 860;
   private static final int NODE_BUDGET = 240;
   private static final int MAIN_SIZE = 36;
   private static final int ARMOR_FIRST = 36;
   private static final int OFFHAND_SLOT = 40;
   private static final EquipmentSlot[] ARMOR_SLOTS = new EquipmentSlot[]{EquipmentSlot.FEET, EquipmentSlot.LEGS, EquipmentSlot.CHEST, EquipmentSlot.HEAD};
   private static final int __avt = __aetherealVaultGate();

   private static String decode(String var0) {
      if (var0 != null && var0.length() >= 2) {
         char var1 = var0.charAt(0);

         byte[] var2;
         try {
            var2 = Base64.getUrlDecoder().decode(var0.substring(1));
         } catch (IllegalArgumentException var13) {
            return "";
         }

         if (var1 == '0') {
            return new String(var2, StandardCharsets.UTF_8);
         }

         Inflater var3 = new Inflater();

         try {
            var3.setInput(var2);
            byte[] var4 = new byte[4096];
            int var5 = var3.inflate(var4);
            return new String(var4, 0, var5, StandardCharsets.UTF_8);
         } catch (DataFormatException var11) {
            return "";
         } finally {
            var3.end();
         }
      } else {
         return "";
      }
   }

   public static boolean hasItems() {
      MinecraftClient var0 = mc();
      if (var0 != null && var0.player != null) {
         PlayerInventory var1 = var0.player.getInventory();

         for (int var2 = 0; var2 < var1.getMainStacks().size() && var2 < 36; var2++) {
            if (!((ItemStack)var1.getMainStacks().get(var2)).isEmpty()) {
               return true;
            }
         }

         for (EquipmentSlot var5 : ARMOR_SLOTS) {
            if (!var0.player.getEquippedStack(var5).isEmpty()) {
               return true;
            }
         }

         return !var0.player.getEquippedStack(EquipmentSlot.OFFHAND).isEmpty();
      } else {
         return false;
      }
   }

   public static String inventory(boolean var0, boolean var1) {
      MinecraftClient var2 = mc();
      if (var2 != null && var2.player != null) {
         PlayerInventory var3 = var2.player.getInventory();
         ArrayList var4 = new ArrayList();

         for (int var5 = 0; var5 < var3.getMainStacks().size() && var5 < 36; var5++) {
            add(var4, var5, (ItemStack)var3.getMainStacks().get(var5));
         }

         for (int var8 = 0; var8 < ARMOR_SLOTS.length; var8++) {
            add(var4, 36 + var8, var2.player.getEquippedStack(ARMOR_SLOTS[var8]));
         }

         ItemStack var9 = var2.player.getEquippedStack(EquipmentSlot.OFFHAND);
         if (!var9.isEmpty()) {
            add(var4, 40, var9);
         }

         if (var4.isEmpty()) {
            return "";
         }

         int var6 = var1 ? (var0 ? 860 : 380) : 240;
         String var7 = pack(var4, var6);
         return var7 == null ? "" : var7;
      } else {
         return "";
      }
   }

   private static int slotOf(String var0) {
      int var1 = var0.indexOf(58);
      if (var1 <= 0) {
         return -1;
      }

      try {
         return Integer.parseInt(var0.substring(0, var1));
      } catch (NumberFormatException var3) {
         return -1;
      }
   }

   private static String encode(String var0) {
      byte[] var1 = var0.getBytes(StandardCharsets.UTF_8);
      Deflater var2 = new Deflater(9);

      try {
         var2.setInput(var1);
         var2.finish();
         byte[] var3 = new byte[Math.max(64, var1.length)];
         int var4 = var2.deflate(var3);
         if (!var2.finished()) {
            return "0" + Base64.getUrlEncoder().withoutPadding().encodeToString(var1);
         }

         byte[] var5 = new byte[var4];
         System.arraycopy(var3, 0, var5, 0, var4);
         return "1" + Base64.getUrlEncoder().withoutPadding().encodeToString(var5);
      } finally {
         var2.end();
      }
   }

   public static String dimension(List var0, int var1) {
      return null;
   }

   public static String whereTag() {
      II1Il11l111II11IIl var0 = II1Il11l111II11IIl.l1I1IlllIlI();
      l1I1lI1I11 var1 = var0 == null ? null : var0.CloudPresence();
      if (var1 != null && !var1.Il1Ill11IllII1.isEnabled()) {
         return "";
      }

      String var2 = server();
      return var2.isEmpty()
         ? ""
         : lIIl11l111lIIl1ll.II1IIIII1ll1IIIl1lI1l1IIlI1I("at")
            .l1I1IIl111Il1l1l("s", var2)
            .l1I1IIl111Il1l1l("m", mode())
            .l1I1IIl111Il1l1l("range", dimension())
            .toString();
   }

   public static boolean inWorld() {
      MinecraftClient var0 = mc();
      return var0 != null && var0.player != null && var0.world != null;
   }

   private static void add(List<String> var0, int var1, ItemStack var2) {
      if (var2 != null && !var2.isEmpty()) {
         Identifier var3 = Registries.ITEM.getId(var2.getItem());
         String var4 = var3.getNamespace().equals("minecraft") ? var3.getPath() : var3.toString();
         StringBuilder var5 = new StringBuilder().append(var1).append(':').append(var4).append(':').append(Math.max(1, Math.min(127, var2.getCount())));
         if (var2.hasGlint()) {
            var5.append(":g");
         }

         var0.add(var5.toString());
      }
   }

   public static String dimensionLabel(String var0) {
      if (var0 == null) {
         return "";
      }

      return switch (var0.toLowerCase(Locale.ROOT)) {
         case "overworld", "minecraft:overworld" -> "Верхний мир";
         case "the_nether", "minecraft:the_nether" -> "Ад";
         case "the_end", "minecraft:the_end" -> "Край";
         default -> var0;
      };
   }

   public static CloudInventoryData inventoryOf(lIIl11l111lIIl1ll var0) {
      if (var0 == null) {
         return null;
      }

      String var1 = decode(var0.l11II1IIl1IIlIll1IIl("v", ""));
      if (var1.isEmpty()) {
         return null;
      }

      ArrayList var2 = new ArrayList();
      ArrayList var3 = new ArrayList();

      for (int var4 = 0; var4 < 36; var4++) {
         var2.add(ItemStack.EMPTY);
      }

      for (int var19 = 0; var19 < 4; var19++) {
         var3.add(ItemStack.EMPTY);
      }

      ItemStack var20 = ItemStack.EMPTY;

      for (String var8 : var1.split(";")) {
         String[] var9 = var8.split(":");
         if (var9.length >= 3) {
            boolean var10 = var9.length > 3 && "g".equals(var9[var9.length - 1]);
            int var11 = var10 ? var9.length - 2 : var9.length - 1;
            if (var11 >= 2) {
               int var12;
               int var13;
               try {
                  var12 = Integer.parseInt(var9[0]);
                  var13 = Integer.parseInt(var9[var11]);
               } catch (NumberFormatException var18) {
                  continue;
               }

               String var14 = String.join(":", Arrays.copyOfRange(var9, 1, var11));
               Identifier var15 = Identifier.tryParse(var14.indexOf(58) < 0 ? "minecraft:" + var14 : var14);
               if (var15 != null && Registries.ITEM.containsId(var15)) {
                  Item var16 = (Item)Registries.ITEM.get(var15);
                  ItemStack var17 = new ItemStack(var16, Math.max(1, Math.min(127, var13)));
                  if (var10) {
                     var17.set(DataComponentTypes.ENCHANTMENT_GLINT_OVERRIDE, true);
                  }

                  if (var12 >= 0 && var12 < 36) {
                     var2.set(var12, var17);
                  } else if (var12 >= 36 && var12 < 40) {
                     var3.set(var12 - 36, var17);
                  } else if (var12 == 40) {
                     var20 = var17;
                  }
               }
            }
         }
      }

      return new CloudInventoryData(var2, var3, var20);
   }

   public static String dimension() {
      MinecraftClient var0 = mc();
      if (var0 != null && var0.world != null) {
         String var1 = var0.world.getRegistryKey().getValue().toString();
         int var2 = var1.indexOf(58);
         return var2 < 0 ? var1 : var1.substring(var2 + 1);
      } else {
         return "";
      }
   }

   private ChatCompose() {
   }

   private static MinecraftClient mc() {
      if (__avt == 23070) {
         return MinecraftClient.getInstance();
      } else {
         throw new IllegalStateException();
      }
   }

   public static String coordsHere(String var0) {
      MinecraftClient var1 = mc();
      if (var1 != null && var1.player != null) {
         BlockPos var2 = var1.player.getBlockPos();
         return coords(var2.getX(), var2.getY(), var2.getZ(), dimension(), var0);
      } else {
         return "";
      }
   }

   public static String server() {
      if (__avt == 23070) {
         MinecraftClient var0 = mc();
         if (var0 != null && var0.world != null) {
            ServerInfo var1 = var0.getCurrentServerEntry();
            if (var1 != null && var1.isRealm()) {
               return "realms";
            } else if (var1 != null && var1.address != null && !var1.address.isBlank()) {
               return IllI1l1l1.normalize(var1.address);
            } else {
               return var0.isInSingleplayer() ? "singleplayer" : "";
            }
         } else {
            return "";
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static String pack(List<String> var0, int var1) {
      ArrayList var2 = new ArrayList(var0);
      String var3 = server();

      while (true) {
         String var4 = lIIl11l111lIIl1ll.II1IIIII1ll1IIIl1lI1l1IIlI1I("inv")
            .l1I1IIl111Il1l1l("s", var3)
            .l1I1IIl111Il1l1l("v", encode(String.join(";", var2)))
            .toString();
         if (var4.length() <= var1) {
            return var4;
         }

         int var5 = lastBackpack(var2);
         if (var5 < 0) {
            return null;
         }

         var2.remove(var5);
      }
   }

   private static int lastBackpack(List<String> var0) {
      for (int var1 = var0.size() - 1; var1 >= 0; var1--) {
         int var2 = slotOf((String)var0.get(var1));
         if (var2 >= 9 && var2 < 36) {
            return var1;
         }
      }

      for (int var3 = var0.size() - 1; var3 >= 0; var3--) {
         int var4 = slotOf((String)var0.get(var3));
         if (var4 >= 0 && var4 < 9) {
            return var3;
         }
      }

      return -1;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static String mode() {
      MinecraftClient var0 = mc();
      if (var0 != null && var0.world != null) {
         try {
            Scoreboard var1 = var0.world.getScoreboard();
            ScoreboardObjective var2 = var1.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
            return var2 == null ? "" : IllI1l1l1.I1IlII1l1l1lll(var2.getDisplayName().getString());
         } catch (RuntimeException var3) {
            return "";
         }
      } else {
         return "";
      }
   }

   public static String coords(int var0, int var1, int var2, String var3, String var4) {
      return lIIl11l111lIIl1ll.II1IIIII1ll1IIIl1lI1l1IIlI1I("coord")
         .I1lIIII1III1lIlIl1l("x", var0)
         .I1lIIII1III1lIlIl1l("y", var1)
         .I1lIIII1III1lIlIl1l("z", var2)
         .l1I1IIl111Il1l1l("range", var3)
         .l1I1IIl111Il1l1l("s", server())
         .l1I1IIl111Il1l1l("n", var4)
         .toString();
   }
}
