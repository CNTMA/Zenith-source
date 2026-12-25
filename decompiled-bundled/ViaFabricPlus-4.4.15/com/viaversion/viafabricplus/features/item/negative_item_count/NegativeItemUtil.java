package com.viaversion.viafabricplus.features.item.negative_item_count;

import com.viaversion.viafabricplus.util.ItemUtil;
import com.viaversion.viaversion.protocols.v1_10to1_11.Protocol1_10To1_11;
import net.minecraft.class_1799;
import net.minecraft.class_2487;

public final class NegativeItemUtil {
   public static int getCount(class_1799 stack) {
      class_2487 tag = ItemUtil.getTagOrNull(stack);
      return tag != null ? tag.method_68083(ItemUtil.vvNbtName(Protocol1_10To1_11.class), stack.method_7947()) : stack.method_7947();
   }
}
