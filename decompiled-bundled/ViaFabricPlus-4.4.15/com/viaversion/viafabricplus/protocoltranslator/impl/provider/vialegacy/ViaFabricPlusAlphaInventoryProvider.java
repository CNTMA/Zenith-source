package com.viaversion.viafabricplus.protocoltranslator.impl.provider.vialegacy;

import com.viaversion.viafabricplus.protocoltranslator.translator.ItemTranslator;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.minecraft.item.Item;
import java.util.List;
import net.minecraft.class_1304;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1799;
import net.minecraft.class_310;
import net.raphimc.vialegacy.api.LegacyProtocolVersion;
import net.raphimc.vialegacy.protocol.alpha.a1_2_3_5_1_2_6tob1_0_1_1_1.provider.AlphaInventoryProvider;

public final class ViaFabricPlusAlphaInventoryProvider extends AlphaInventoryProvider {
   public boolean usesInventoryTracker() {
      return false;
   }

   private Item[] convertItems(List<class_1799> stacks) {
      Item[] items = new Item[stacks.size()];

      for (int i = 0; i < items.length; i++) {
         items[i] = this.convertItem(stacks.get(i));
      }

      return items;
   }

   private Item convertItem(class_1799 stack) {
      if (!stack.method_7960()) {
         Item item = ItemTranslator.mcToVia(stack, LegacyProtocolVersion.b1_8tob1_8_1);
         if (item != null) {
            return item.copy();
         }
      }

      return null;
   }

   public Item[] getMainInventoryItems(UserConnection connection) {
      class_1657 player = class_310.method_1551().field_1724;
      return player == null ? new Item[37] : this.convertItems(player.method_31548().method_67533());
   }

   public Item[] getCraftingInventoryItems(UserConnection connection) {
      class_1657 player = class_310.method_1551().field_1724;
      return player == null ? new Item[4] : this.convertItems(player.field_7498.method_29281().method_51305());
   }

   public Item[] getArmorInventoryItems(UserConnection connection) {
      class_1657 player = class_310.method_1551().field_1724;
      Item[] items = new Item[4];
      if (player != null) {
         class_1661 inventory = player.method_31548();
         items[0] = this.convertItem(inventory.field_56552.method_66659(class_1304.field_6166));
         items[1] = this.convertItem(inventory.field_56552.method_66659(class_1304.field_6172));
         items[2] = this.convertItem(inventory.field_56552.method_66659(class_1304.field_6174));
         items[3] = this.convertItem(inventory.field_56552.method_66659(class_1304.field_6169));
      }

      return items;
   }

   public Item[] getContainerItems(UserConnection connection) {
      class_1657 player = class_310.method_1551().field_1724;
      return player == null ? new Item[37] : this.convertItems(player.field_7512.method_7602());
   }

   public void addToInventory(UserConnection connection, Item item) {
      class_1657 player = class_310.method_1551().field_1724;
      player.method_31548().method_7394(ItemTranslator.viaToMc(item, LegacyProtocolVersion.b1_8tob1_8_1));
   }
}
