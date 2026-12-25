package org.zenith.client.modules.impl.misc;

import com.darkmagician6.eventapi.EventTarget;
import com.mojang.datafixers.util.Pair;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.component.Component;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.EntityEquipmentUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.InventoryS2CPacket;
import net.minecraft.network.packet.s2c.play.ScreenHandlerSlotUpdateS2CPacket;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.text.Text;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.Illl1IlIlI1Il11ll11;
import org.zenith.Module;
import org.zenith.BooleanSetting;
import org.zenith.PlayerTickEvent;
import org.zenith.PacketEvent;

@ModuleInfo(name = "ItemDebug", category = ModuleCategory.MISC, description = "module.itemdebug.description")
public class ItemDebug extends Module {
   public static final ItemDebug lI11l11IIlII1III1l1111 = new ItemDebug();
   private final BooleanSetting clickedSlots = new BooleanSetting("module.itemDebug.clickedSlots", true);
   private final BooleanSetting crosshairTarget = new BooleanSetting("module.itemDebug.crosshairTarget", true);
   private final BooleanSetting nearbyPlayers = new BooleanSetting("module.itemDebug.nearbyPlayers", false);
   private final BooleanSetting drops = new BooleanSetting("module.itemDebug.drops", false);
   private final BooleanSetting equipmentPackets = new BooleanSetting("module.itemDebug.equipmentPackets", true);
   private final BooleanSetting containerPackets = new BooleanSetting("module.itemDebug.containerPackets", false);
   private final BooleanSetting chatSummary = new BooleanSetting("module.itemDebug.chatSummary", true);
   private final BooleanSetting toFile = new BooleanSetting("module.itemDebug.toFile", true);
   private static final SimpleDateFormat lI1l11Il1l111I11Il = new SimpleDateFormat("HH:mm:ss.SSS");
   private static final double llll1lII1IIll1lIll1IIl = 16.0;
   private static final long I11IllllII = 500L;
   private final Map<String, String> lIlI1IIl1IlllIII = new HashMap<>();
   private PrintWriter llll1Il1lII1;
   private File I111I1I111I1l1lllIIlIIIl1IIll;
   private long l1III11IIIIII1III1IlI1lII1ll;
   private static final int __avt = __aetherealVaultGate();

   private String II1Il11l111II11IIl(String var1, String var2, String var3, ItemStack var4) {
      StringBuilder var5 = new StringBuilder();
      if (var4.contains(DataComponentTypes.CUSTOM_NAME)) {
         var5.append("name ");
      }

      if (var4.contains(DataComponentTypes.ITEM_NAME)) {
         var5.append("itemname ");
      }

      if (var4.contains(DataComponentTypes.LORE)) {
         var5.append("lore ");
      }

      if (var4.contains(DataComponentTypes.ENCHANTMENTS)) {
         var5.append("ench ");
      }

      if (var4.contains(DataComponentTypes.CUSTOM_DATA)) {
         var5.append("nbt ");
      }

      if (var4.contains(DataComponentTypes.CUSTOM_MODEL_DATA)) {
         var5.append("model ");
      }

      if (var4.contains(DataComponentTypes.ITEM_MODEL)) {
         var5.append("itemmodel ");
      }

      if (var4.contains(DataComponentTypes.DAMAGE)) {
         var5.append("damage ");
      }

      if (var5.isEmpty()) {
         var5.append("<empty>");
      }

      int var6 = var4.getComponentChanges().size();
      return var1 + " " + var2 + " " + var3 + ": " + Registries.ITEM.getId(var4.getItem()) + " changes=" + var6 + " [" + var5.toString().trim() + "]";
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         super.onEnable();
         this.lIlI1IIl1IlllIII.clear();
         this.l1III11IIIIII1III1IlI1lII1ll = 0L;
         if (this.toFile.isEnabled()) {
            this.PlayerInputEvent();
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private void II1Il11l111II11IIl(String var1, String var2, String var3, ItemStack var4, boolean var5) {
      String var6 = var1 + "|" + var2 + "|" + var3;
      String var7 = this.I11ll1111lIl11I(var4);
      if (var5 || !var7.equals(this.lIlI1IIl1IlllIII.get(var6))) {
         this.lIlI1IIl1IlllIII.put(var6, var7);
         StringBuilder var8 = new StringBuilder();
         var8.append("==================== ItemDebug [")
            .append(var1)
            .append("] ")
            .append(lI1l11Il1l111I11Il.format(new Date()))
            .append(" ====================\n");
         var8.append("Owner: ").append(var2).append("  Slot: ").append(var3).append("\n");
         var8.append("Item: ").append(Registries.ITEM.getId(var4.getItem())).append("\n");
         var8.append("Name: ").append(var4.getName().getString()).append("\n");
         var8.append("Count: ").append(var4.getCount()).append("  Damage: ").append(var4.getDamage()).append("\n");
         Text var9 = (Text)var4.get(DataComponentTypes.CUSTOM_NAME);
         var8.append("CustomName: ").append(var9 == null ? "<none>" : var9.getString()).append("\n");
         Text var10 = (Text)var4.get(DataComponentTypes.ITEM_NAME);
         var8.append("ItemName: ").append(var10 == null ? "<none>" : var10.getString()).append("\n");
         LoreComponent var11 = (LoreComponent)var4.get(DataComponentTypes.LORE);
         if (var11 != null && !var11.lines().isEmpty()) {
            var8.append("Lore:\n");

            for (Text var13 : var11.lines()) {
               var8.append("  ").append(var13.getString()).append("\n");
            }
         } else {
            var8.append("Lore: <none>\n");
         }

         ItemEnchantmentsComponent var16 = (ItemEnchantmentsComponent)var4.get(DataComponentTypes.ENCHANTMENTS);
         if (var16 != null && !var16.isEmpty()) {
            var8.append("Enchantments:\n");

            for (RegistryEntry var14 : var16.getEnchantments()) {
               String var15 = var14.getKey().map(var0 -> var0.getValue().toString()).orElse("unknown");
               var8.append("  ").append(var15).append(" ").append(var16.getLevel(var14)).append("\n");
            }
         } else {
            var8.append("Enchantments: <none>\n");
         }

         var8.append("ComponentChanges: ").append(var4.getComponentChanges()).append("\n");
         var8.append("Components:\n");

         for (Component var19 : var4.getComponents()) {
            var8.append("  ").append(var19.type()).append(" = ").append(var19.value()).append("\n");
         }

         var8.append("===================================================");
         System.out.println(var8);
         this.ListSetting(var8.toString());
         if (this.chatSummary.isEnabled()) {
            I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III(this.II1Il11l111II11IIl(var1, var2, var3, var4));
         }
      }
   }

   private String I11ll1111lIl11I(ItemStack var1) {
      return Registries.ITEM.getId(var1.getItem()) + "x" + var1.getCount() + ":" + var1.getComponentChanges().hashCode();
   }

   @EventTarget
   public void II1Il11l111II11IIl(Illl1IlIlI1Il11ll11 var1) {
      if (this.clickedSlots.isEnabled() && GC.player != null) {
         ScreenHandler var2 = GC.player.currentScreenHandler;
         if (var2 != null) {
            int var3 = var1.IIIl1lllllIl1lIIIlI1lI();
            if (var2.isValid(var3)) {
               ItemStack var4 = var2.getSlot(var3).getStack();
               if (!var4.isEmpty()) {
                  this.II1Il11l111II11IIl("click", "self", "slot" + var3, var4, true);
               }
            }
         }
      }
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (var1.Ill1ll1I11l1lllIIl()) {
         Packet var2 = var1.lII11l1II11lllI111I1l1I1l1();
         if (var2 instanceof EntityEquipmentUpdateS2CPacket var10) {
            if (this.equipmentPackets.isEnabled()) {
               int var12 = var10.getEntityId();
               ArrayList var14 = new ArrayList();

               for (Pair var19 : var10.getEquipmentList()) {
                  ItemStack var8 = (ItemStack)var19.getSecond();
                  if (var8 != null && !var8.isEmpty()) {
                     var14.add(Pair.of((EquipmentSlot)var19.getFirst(), var8.copy()));
                  }
               }

               if (!var14.isEmpty()) {
                  this.lIll1Il1lll111l11l1I1llllI(() -> {
                     String var3x = this.ll1lI1l111lllllI1(var12);

                     for (Pair var5x : var14) {
                        this.II1Il11l111II11IIl("packet:equip", var3x, ((EquipmentSlot)var5x.getFirst()).asString(), (ItemStack)var5x.getSecond(), false);
                     }
                  });
               }
            }
         } else if (var2 instanceof ScreenHandlerSlotUpdateS2CPacket var9) {
            if (this.containerPackets.isEnabled()) {
               ItemStack var11 = var9.getStack();
               if (var11 != null && !var11.isEmpty()) {
                  ItemStack var13 = var11.copy();
                  String var16 = "window" + var9.getSyncId();
                  String var18 = "slot" + var9.getSlot();
                  this.lIll1Il1lll111l11l1I1llllI(() -> this.II1Il11l111II11IIl("packet:slot", var16, var18, var13, false));
               }
            }
         } else {
            if (var2 instanceof InventoryS2CPacket var3) {
               if (!this.containerPackets.isEnabled()) {
                  return;
               }

               List var4 = var3.contents();
               ArrayList var5 = new ArrayList();

               for (int var6 = 0; var6 < var4.size(); var6++) {
                  ItemStack var7 = (ItemStack)var4.get(var6);
                  if (var7 != null && !var7.isEmpty()) {
                     var5.add(Pair.of("slot" + var6, var7.copy()));
                  }
               }

               if (var5.isEmpty()) {
                  return;
               }

               String var15 = "window" + var3.syncId();
               this.lIll1Il1lll111l11l1I1llllI(() -> {
                  for (Pair var4x : var5) {
                     this.II1Il11l111II11IIl("packet:inv", var15, (String)var4x.getFirst(), (ItemStack)var4x.getSecond(), false);
                  }
               });
            }
         }
      }
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (GC.player != null && GC.world != null) {
         long var2 = System.currentTimeMillis();
         if (var2 - this.l1III11IIIIII1III1IlI1lII1ll >= 500L) {
            this.l1III11IIIIII1III1IlI1lII1ll = var2;
            if (this.crosshairTarget.isEnabled() && GC.targetedEntity instanceof LivingEntity var4) {
               this.II1Il11l111II11IIl("crosshair", var4);
            }

            if (this.nearbyPlayers.isEnabled()) {
               for (PlayerEntity var10 : GC.world.getPlayers()) {
                  if (var10 != GC.player && !(var10.squaredDistanceTo(GC.player) > 256.0)) {
                     this.II1Il11l111II11IIl("nearby", var10);
                  }
               }
            }

            if (this.drops.isEnabled()) {
               for (Entity var11 : GC.world.getEntities()) {
                  if (var11 instanceof ItemEntity var6 && !(var6.squaredDistanceTo(GC.player) > 256.0)) {
                     ItemStack var7 = var6.getStack();
                     if (var7 != null && !var7.isEmpty()) {
                        this.II1Il11l111II11IIl("drop", "id" + var6.getId(), "stack", var7, false);
                     }
                  }
               }
            }
         }
      }
   }

   private void PlayerInputEvent() {
      try {
         File var1 = new File(GC.runDirectory, "zenith-itemdump");
         if (!var1.exists() && !var1.mkdirs()) {
            return;
         }

         this.I111I1I111I1l1lllIIlIIIl1IIll = new File(var1, "dump-" + System.currentTimeMillis() + ".log");
         this.llll1Il1lII1 = new PrintWriter(new FileWriter(this.I111I1I111I1l1lllIIlIIIl1IIll, true), true);
         I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("ItemDebug: лог " + this.I111I1I111I1l1lllIIlIIIl1IIll.getAbsolutePath());
      } catch (Exception var2) {
         this.llll1Il1lII1 = null;
         this.I111I1I111I1l1lllIIlIIIl1IIll = null;
         I11IlIlI1II111IIIlIIlI1l.SimulatedPlayerInput("ItemDebug: не открылся файл лога — " + var2.getMessage());
      }
   }

   private ItemDebug() {
   }

   private void lIll1Il1lll111l11l1I1llllI(Runnable var1) {
      GC.execute(() -> {
         if (this.isEnabled()) {
            var1.run();
         }
      });
   }

   private void II1Il11l111II11IIl(String var1, LivingEntity var2) {
      String var3 = var2.getName().getString();

      for (EquipmentSlot var7 : EquipmentSlot.values()) {
         ItemStack var8;
         try {
            var8 = var2.getEquippedStack(var7);
         } catch (Exception var10) {
            continue;
         }

         if (var8 != null && !var8.isEmpty()) {
            this.II1Il11l111II11IIl(var1, var3, var7.asString(), var8, false);
         }
      }
   }

   private void ListSetting(String var1) {
      if (this.toFile.isEnabled()) {
         if (this.llll1Il1lII1 == null) {
            this.PlayerInputEvent();
         }

         if (this.llll1Il1lII1 != null) {
            this.llll1Il1lII1.println(var1);
         }
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         super.onDisable();
         this.lIlI1IIl1IlllIII.clear();
         this.lllI1l1lIlIIIl1IIl11lIlIIl111();
      } else {
         throw new IllegalStateException();
      }
   }

   public void lIIIlI1III1() {
   }

   private void lllI1l1lIlIIIl1IIl11lIlIIl111() {
      if (this.llll1Il1lII1 != null) {
         try {
            this.llll1Il1lII1.close();
         } catch (Exception var2) {
         }

         this.llll1Il1lII1 = null;
      }
   }

   private String ll1lI1l111lllllI1(int var1) {
      if (GC.world == null) {
         return "id" + var1;
      }

      Entity var2 = GC.world.getEntityById(var1);
      return var2 == null ? "id" + var1 : var2.getName().getString() + "/id" + var1;
   }
}
