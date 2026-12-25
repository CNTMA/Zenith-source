package org.zenith.base.figura.lua.api;

import java.util.Optional;
import java.util.function.Predicate;
import net.minecraft.class_1297;
import net.minecraft.class_1675;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import org.luaj.vm2.LuaError;
import org.luaj.vm2.LuaFunction;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;
import org.zenith.base.figura.avatar.Avatar;
import org.zenith.base.figura.lua.LuaWhitelist;
import org.zenith.base.figura.lua.api.entity.EntityAPI;
import org.zenith.base.figura.lua.api.world.BlockStateAPI;
import org.zenith.base.figura.lua.api.world.WorldAPI;
import org.zenith.base.figura.lua.docs.LuaTypeDoc;
import org.zenith.base.figura.math.vector.FiguraVec3;

@LuaWhitelist
@LuaTypeDoc(name = "RaycastAPI", value = "raycast")
public final class RaycastAPI {
   private final Avatar owner;

   public RaycastAPI(Avatar owner) {
      this.owner = owner;
   }

   private static FiguraVec3 vector(Object value, String argument) {
      if (value instanceof FiguraVec3 vector) {
         return vector;
      } else {
         throw new LuaError(argument + " must be a Vector3");
      }
   }

   @LuaWhitelist
   public Object[] block(Object startValue, Object endValue) {
      if (WorldAPI.getCurrentWorld() != null && class_310.method_1551().field_1724 != null) {
         FiguraVec3 start = vector(startValue, "start");
         FiguraVec3 end = vector(endValue, "end");
         class_3965 hit = WorldAPI.getCurrentWorld()
            .method_17742(new class_3959(start.asVec3(), end.asVec3(), class_3960.field_17558, class_242.field_1348, class_310.method_1551().field_1724));
         class_2338 pos = hit.method_17777();
         return new Object[]{
            new BlockStateAPI(WorldAPI.getCurrentWorld().method_8320(pos), pos), FiguraVec3.fromVec3(hit.method_17784()), hit.method_17780().method_15434()
         };
      } else {
         return null;
      }
   }

   @LuaWhitelist
   public Object[] entity(Object startValue, Object endValue, LuaFunction predicateFunction) {
      if (WorldAPI.getCurrentWorld() != null && class_310.method_1551().field_1724 != null) {
         class_243 start = vector(startValue, "start").asVec3();
         class_243 end = vector(endValue, "end").asVec3();
         Predicate<class_1297> predicate = candidate -> {
            if (predicateFunction == null) {
               return true;
            }

            LuaValue result = predicateFunction.call(this.owner.luaRuntime.typeManager.javaToLua(EntityAPI.wrap(candidate)).arg1());
            return !result.isnil() && (!result.isboolean() || result.toboolean());
         };
         class_3966 hit = class_1675.method_18075(
            class_310.method_1551().field_1724, start, end, new class_238(start, end).method_1014(1.0), predicate, start.method_1025(end)
         );
         return hit == null ? null : new Object[]{EntityAPI.wrap(hit.method_17782()), FiguraVec3.fromVec3(hit.method_17784())};
      } else {
         return null;
      }
   }

   @LuaWhitelist
   public Object[] aabb(Object startValue, Object endValue, LuaTable boxes) {
      class_243 start = vector(startValue, "start").asVec3();
      class_243 end = vector(endValue, "end").asVec3();
      double bestDistance = Double.MAX_VALUE;
      Object[] best = null;

      for (int i = 1; i <= boxes.length(); i++) {
         LuaValue entry = boxes.get(i);
         if (entry.istable()) {
            LuaValue min = entry.get(1);
            LuaValue max = entry.get(2);
            if (min.isuserdata(FiguraVec3.class) && max.isuserdata(FiguraVec3.class)) {
               FiguraVec3 minimum = (FiguraVec3)min.checkuserdata(FiguraVec3.class);
               FiguraVec3 maximum = (FiguraVec3)max.checkuserdata(FiguraVec3.class);
               class_238 box = new class_238(minimum.asVec3(), maximum.asVec3());
               Optional<class_243> hit = box.method_992(start, end);
               if (hit.isPresent()) {
                  double distance = start.method_1025(hit.get());
                  if (distance < bestDistance) {
                     bestDistance = distance;
                     best = new Object[]{entry, FiguraVec3.fromVec3(hit.get()), null, i};
                  }
               }
            }
         }
      }

      return best;
   }

   @Override
   public String toString() {
      return "RaycastAPI";
   }
}
