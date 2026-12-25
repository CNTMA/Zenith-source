package com.viaversion.viafabricplus.features.world.item_picking;

import com.mojang.logging.LogUtils;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.v1_21_2to1_21_4.Protocol1_21_2To1_21_4;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.packet.ServerboundPackets1_21_2;
import net.minecraft.class_11362;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1661;
import net.minecraft.class_1747;
import net.minecraft.class_1799;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_239;
import net.minecraft.class_2586;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_5455;
import net.minecraft.class_239.class_240;
import net.minecraft.class_8942.class_11340;
import org.slf4j.Logger;

public final class ItemPick1_21_3 {
   private static final Logger LOGGER = LogUtils.getLogger();

   private static void addPickBlock(class_1661 inventory, class_1799 stack) {
      int index = inventory.method_7395(stack);
      if (class_1661.method_7380(index)) {
         inventory.method_61496(index);
      } else if (index != -1) {
         inventory.method_7365(index);
      } else {
         inventory.method_65126(stack);
      }
   }

   private static void addBlockEntityNbt(class_1799 stack, class_2586 blockEntity, class_5455 manager) {
      class_11340 logging = new class_11340(blockEntity.method_71402(), LOGGER);

      try {
         class_11362 view = class_11362.method_71459(logging, manager);
         blockEntity.method_10999(view);
         class_1747.method_57338(stack, blockEntity.method_11017(), view);
         stack.method_57365(blockEntity.method_57590());
      } catch (Throwable var7) {
         try {
            logging.close();
         } catch (Throwable var6) {
            var7.addSuppressed(var6);
         }

         throw var7;
      }

      logging.close();
   }

   public static void doItemPick(class_310 client) {
      boolean creativeMode = client.field_1724.method_31549().field_7477;
      class_239 crosshairTarget = client.field_1765;
      class_1799 itemStack;
      if (crosshairTarget.method_17783() == class_240.field_1332) {
         class_2338 blockPos = ((class_3965)crosshairTarget).method_17777();
         class_2680 blockState = client.field_1687.method_8320(blockPos);
         if (blockState.method_26215()) {
            return;
         }

         class_2248 block = blockState.method_26204();
         itemStack = block.method_9574(client.field_1687, blockPos, blockState, false);
         if (itemStack.method_7960()) {
            return;
         }

         if (creativeMode && client.method_74188() && blockState.method_31709()) {
            class_2586 blockEntity = client.field_1687.method_8321(blockPos);
            if (blockEntity != null) {
               addBlockEntityNbt(itemStack, blockEntity, client.field_1687.method_30349());
            }
         }
      } else {
         if (crosshairTarget.method_17783() != class_240.field_1331 || !creativeMode) {
            return;
         }

         class_1297 entity = ((class_3966)crosshairTarget).method_17782();
         itemStack = entity.method_31480();
         if (itemStack == null) {
            return;
         }
      }

      if (!itemStack.method_7960()) {
         class_1661 inventory = client.field_1724.method_31548();
         int index = inventory.method_7395(itemStack);
         if (creativeMode) {
            addPickBlock(inventory, itemStack);
            client.field_1761.method_2909(client.field_1724.method_5998(class_1268.field_5808), 36 + inventory.method_67532());
         } else if (index != -1) {
            if (class_1661.method_7380(index)) {
               inventory.method_61496(index);
               return;
            }

            PacketWrapper pickFromInventory = PacketWrapper.create(ServerboundPackets1_21_2.PICK_ITEM, ProtocolTranslator.getPlayNetworkUserConnection());
            pickFromInventory.write(Types.VAR_INT, index);
            pickFromInventory.scheduleSendToServer(Protocol1_21_2To1_21_4.class);
         }
      }
   }
}
