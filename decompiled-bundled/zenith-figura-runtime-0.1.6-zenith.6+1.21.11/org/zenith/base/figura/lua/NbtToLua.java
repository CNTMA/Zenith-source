package org.zenith.base.figura.lua;

import com.mojang.serialization.DynamicOps;
import java.util.Optional;
import net.minecraft.class_2481;
import net.minecraft.class_2483;
import net.minecraft.class_2487;
import net.minecraft.class_2489;
import net.minecraft.class_2494;
import net.minecraft.class_2497;
import net.minecraft.class_2503;
import net.minecraft.class_2509;
import net.minecraft.class_2516;
import net.minecraft.class_2520;
import net.minecraft.class_2960;
import net.minecraft.class_6903;
import net.minecraft.class_7923;
import net.minecraft.class_9323;
import net.minecraft.class_9336;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;
import org.zenith.base.figura.lua.api.world.WorldAPI;

public final class NbtToLua {
   private NbtToLua() {
   }

   public static LuaValue convert(class_2520 element) {
      if (element == null) {
         return LuaValue.NIL;
      } else if (element instanceof class_2481 number) {
         return LuaValue.valueOf(number.method_10698());
      } else if (element instanceof class_2516 number) {
         return LuaValue.valueOf(number.method_10696());
      } else if (element instanceof class_2497 number) {
         return LuaValue.valueOf(number.method_10701());
      } else if (element instanceof class_2503 number) {
         return LuaValue.valueOf(number.method_10699());
      } else if (element instanceof class_2494 number) {
         return LuaValue.valueOf(number.method_10700());
      } else if (element instanceof class_2489 number) {
         return LuaValue.valueOf(number.method_10697());
      } else if (element instanceof class_2487 compound) {
         LuaTable result = new LuaTable();

         for (String key : compound.method_10541()) {
            result.set(key, convert(compound.method_10580(key)));
         }

         return result;
      } else if (!(element instanceof class_2483 list)) {
         return LuaValue.valueOf(element.method_68658().orElse(""));
      } else {
         LuaTable result = new LuaTable();
         int i = 1;

         for (class_2520 child : list) {
            result.set(i++, convert(child));
         }

         return result;
      }
   }

   public static class_2487 convertToNbt(class_9323 components) {
      if (components == null) {
         return null;
      }

      class_2487 tag = new class_2487();
      if (WorldAPI.getCurrentWorld() == null) {
         return tag;
      }

      DynamicOps<class_2520> ops = class_6903.method_46632(class_2509.field_11560, WorldAPI.getCurrentWorld().method_30349());

      for (class_9336<?> component : components) {
         Optional<class_2520> encoded = component.method_57943(ops).result();
         class_2960 id = class_7923.field_49658.method_10221(component.comp_2443());
         if (encoded.isPresent() && id != null) {
            tag.method_10566(id.toString(), encoded.get());
         }
      }

      return tag;
   }
}
