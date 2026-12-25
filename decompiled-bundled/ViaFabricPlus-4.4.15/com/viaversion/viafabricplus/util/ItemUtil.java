package com.viaversion.viafabricplus.util;

import com.viaversion.viaversion.api.protocol.Protocol;
import net.minecraft.class_1799;
import net.minecraft.class_2487;
import net.minecraft.class_9279;
import net.minecraft.class_9334;

public final class ItemUtil {
   public static class_2487 getTagOrNull(class_1799 stack) {
      class_9279 tag = (class_9279)stack.method_58694(class_9334.field_49628);
      return tag != null ? tag.method_57461() : null;
   }

   public static String vvNbtName(Class<? extends Protocol<?, ?, ?, ?>> protocolClass) {
      return "VV|" + protocolClass.getSimpleName();
   }

   public static String vvNbtName(Class<? extends Protocol<?, ?, ?, ?>> protocolClass, String name) {
      return "VV|" + protocolClass.getSimpleName() + "|" + name;
   }
}
