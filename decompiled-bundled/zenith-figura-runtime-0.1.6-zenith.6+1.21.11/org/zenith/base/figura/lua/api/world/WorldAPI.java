package org.zenith.base.figura.lua.api.world;

import com.mojang.datafixers.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;
import net.minecraft.class_12131;
import net.minecraft.class_12206;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1935;
import net.minecraft.class_1944;
import net.minecraft.class_1959;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_638;
import net.minecraft.class_7923;
import net.minecraft.class_2902.class_2903;
import org.luaj.vm2.LuaError;
import org.luaj.vm2.LuaTable;
import org.zenith.base.figura.avatar.Avatar;
import org.zenith.base.figura.avatar.AvatarManager;
import org.zenith.base.figura.lua.LuaNotNil;
import org.zenith.base.figura.lua.LuaWhitelist;
import org.zenith.base.figura.lua.ReadOnlyLuaTable;
import org.zenith.base.figura.lua.api.entity.EntityAPI;
import org.zenith.base.figura.lua.docs.LuaTypeDoc;
import org.zenith.base.figura.math.vector.FiguraVec2;
import org.zenith.base.figura.math.vector.FiguraVec3;
import org.zenith.base.figura.utils.LuaUtils;

@LuaWhitelist
@LuaTypeDoc(name = "WorldAPI", value = "world")
public final class WorldAPI {
   public static final WorldAPI INSTANCE = new WorldAPI();

   private WorldAPI() {
   }

   public static class_638 getCurrentWorld() {
      return class_310.method_1551().field_1687;
   }

   @LuaWhitelist
   public static BiomeAPI getBiome(Object x, Double y, Double z) {
      class_638 world = getCurrentWorld();
      FiguraVec3 pos = LuaUtils.parseVec3("getBiome", x, y, z);
      class_2338 blockPos = pos.asBlockPos();
      if (world == null) {
         throw new LuaError("World is not loaded");
      } else {
         return new BiomeAPI((class_1959)world.method_23753(blockPos).comp_349(), blockPos);
      }
   }

   @LuaWhitelist
   public static BlockStateAPI getBlockState(Object x, Double y, Double z) {
      FiguraVec3 vector = LuaUtils.parseVec3("getBlockState", x, y, z);
      class_2338 pos = vector.asBlockPos();
      class_638 world = getCurrentWorld();
      return world != null && world.method_22340(pos)
         ? new BlockStateAPI(world.method_8320(pos), pos)
         : new BlockStateAPI(class_2246.field_10124.method_9564(), pos);
   }

   @LuaWhitelist
   public static boolean isChunkLoaded(Object x, Double y, Double z) {
      class_638 world = getCurrentWorld();
      return world != null && world.method_22340(LuaUtils.parseVec3("isChunkLoaded", x, y, z).asBlockPos());
   }

   @LuaWhitelist
   public static List<BlockStateAPI> getBlocks(Object x, Object y, Double z, Double w, Double t, Double h) {
      Pair<FiguraVec3, FiguraVec3> pair = LuaUtils.parse2Vec3("getBlocks", x, y, z, w, t, h, 1);
      List<BlockStateAPI> list = new ArrayList<>();
      class_2338 min = ((FiguraVec3)pair.getFirst()).asBlockPos();
      class_2338 max = ((FiguraVec3)pair.getSecond()).asBlockPos();
      max = new class_2338(
         Math.min(min.method_10263() + 8, max.method_10263()),
         Math.min(min.method_10264() + 8, max.method_10264()),
         Math.min(min.method_10260() + 8, max.method_10260())
      );
      if (min.method_10265(max) > 0) {
         throw new LuaError("Your max value can't be smaller than your min!");
      } else {
         class_638 world = getCurrentWorld();
         if (world != null && world.method_33597(min.method_10263(), min.method_10260(), max.method_10263(), max.method_10260())) {
            class_2338.method_20437(min, max).forEach(blockPos -> list.add(new BlockStateAPI(world.method_8320(blockPos), blockPos)));
            return list;
         } else {
            return list;
         }
      }
   }

   @LuaWhitelist
   public static int getRedstonePower(Object x, Double y, Double z) {
      class_638 world = getCurrentWorld();
      if (world == null) {
         return 0;
      }

      class_2338 blockPos = LuaUtils.parseVec3("getRedstonePower", x, y, z).asBlockPos();
      return !world.method_22340(blockPos) ? 0 : world.method_49804(blockPos);
   }

   @LuaWhitelist
   public static int getStrongRedstonePower(Object x, Double y, Double z) {
      class_638 world = getCurrentWorld();
      if (world == null) {
         return 0;
      }

      class_2338 blockPos = LuaUtils.parseVec3("getStrongRedstonePower", x, y, z).asBlockPos();
      return !world.method_22340(blockPos) ? 0 : world.method_49809(blockPos);
   }

   @LuaWhitelist
   public static double getTime(double delta) {
      class_638 world = getCurrentWorld();
      if (world == null) {
         return 0.0;
      }

      long time = world.method_75260();
      return class_3532.method_16436(delta, time - 1.0, time);
   }

   @LuaWhitelist
   public static double getTimeOfDay(double delta) {
      class_638 world = getCurrentWorld();
      if (world == null) {
         return 0.0;
      }

      long time = world.method_8532();
      return class_3532.method_16436(delta, time - 1.0, time);
   }

   @LuaWhitelist
   public static double getDayTime(double delta) {
      class_638 world = getCurrentWorld();
      if (world == null) {
         return 0.0;
      }

      long time = world.method_8532();
      return class_3532.method_16436(delta, time - 1.0, time) % 24000.0;
   }

   @LuaWhitelist
   public static double getDay(double delta) {
      class_638 world = getCurrentWorld();
      if (world == null) {
         return 0.0;
      }

      long time = world.method_8532();
      return Math.floor(class_3532.method_16436(delta, time - 1.0, time) / 24000.0);
   }

   @LuaWhitelist
   public static int getMoonPhase() {
      class_638 world = getCurrentWorld();
      return world == null ? 0 : ((class_12131)world.method_75728().method_75694(class_12206.field_64343)).method_75261();
   }

   @LuaWhitelist
   public static boolean isThundering() {
      return getCurrentWorld() != null && getCurrentWorld().method_8546();
   }

   @LuaWhitelist
   public static double getRainGradient(Float delta) {
      class_638 world = getCurrentWorld();
      return world == null ? 0.0 : world.method_8430(delta == null ? 1.0F : delta);
   }

   @LuaWhitelist
   public static Integer getLightLevel(Object x, Double y, Double z) {
      class_638 world = getCurrentWorld();
      if (world == null) {
         return null;
      }

      class_2338 blockPos = LuaUtils.parseVec3("getLightLevel", x, y, z).asBlockPos();
      return !world.method_22340(blockPos) ? null : world.method_22339(blockPos);
   }

   @LuaWhitelist
   public static Integer getSkyLightLevel(Object x, Double y, Double z) {
      class_638 world = getCurrentWorld();
      if (world == null) {
         return null;
      }

      class_2338 blockPos = LuaUtils.parseVec3("getSkyLightLevel", x, y, z).asBlockPos();
      return !world.method_22340(blockPos) ? null : world.method_8314(class_1944.field_9284, blockPos);
   }

   @LuaWhitelist
   public static Integer getBlockLightLevel(Object x, Double y, Double z) {
      class_638 world = getCurrentWorld();
      if (world == null) {
         return null;
      }

      class_2338 blockPos = LuaUtils.parseVec3("getBlockLightLevel", x, y, z).asBlockPos();
      return !world.method_22340(blockPos) ? null : world.method_8314(class_1944.field_9282, blockPos);
   }

   @LuaWhitelist
   public static Integer getHeight(Object x, Double z, String heightmap) {
      class_638 world = getCurrentWorld();
      if (world == null) {
         return null;
      }

      FiguraVec2 pos = LuaUtils.parseVec2("getHeight", x, z);
      class_2338 blockPos = class_2338.method_49637(pos.x(), 0.0, pos.y());
      if (!world.method_22340(blockPos)) {
         return null;
      }

      class_2903 heightmapType;
      try {
         heightmapType = heightmap != null ? class_2903.valueOf(heightmap.toUpperCase(Locale.US)) : class_2903.field_13197;
      } catch (IllegalArgumentException var8) {
         throw new LuaError("Invalid heightmap type provided");
      }

      return world.method_8624(heightmapType, (int)pos.x(), (int)pos.y());
   }

   @LuaWhitelist
   public static Boolean isOpenSky(Object x, Double y, Double z) {
      class_638 world = getCurrentWorld();
      if (world == null) {
         return null;
      }

      class_2338 blockPos = LuaUtils.parseVec3("isOpenSky", x, y, z).asBlockPos();
      return !world.method_22340(blockPos) ? null : world.method_8311(blockPos);
   }

   @LuaWhitelist
   public static String getDimension() {
      class_638 world = getCurrentWorld();
      return world == null ? "minecraft:overworld" : world.method_27983().method_29177().toString();
   }

   @LuaWhitelist
   public static int[] getBuildHeight() {
      class_638 world = getCurrentWorld();
      return world == null ? new int[]{-64, 320} : new int[]{world.method_31607(), world.method_31600()};
   }

   @LuaWhitelist
   public static Map<String, EntityAPI<?>> getPlayers() {
      Map<String, EntityAPI<?>> result = new LinkedHashMap<>();
      class_638 world = getCurrentWorld();
      if (world != null) {
         for (class_1657 player : world.method_18456()) {
            result.put(player.method_5845(), EntityAPI.wrap(player));
         }
      }

      return result;
   }

   @LuaWhitelist
   public static List<EntityAPI<?>> getEntities(Object x1, Object y1, Double z1, Double x2, Double y2, Double z2) {
      class_638 world = getCurrentWorld();
      if (world == null) {
         return List.of();
      }

      Pair<FiguraVec3, FiguraVec3> pair = LuaUtils.parse2Vec3("getEntities", x1, y1, z1, x2, y2, z2, 1);
      class_238 box = new class_238(((FiguraVec3)pair.getFirst()).asVec3(), ((FiguraVec3)pair.getSecond()).asVec3());
      return world.method_8390(class_1297.class, box, entity -> true).stream().map(EntityAPI::wrap).collect(Collectors.toList());
   }

   @LuaWhitelist
   public static EntityAPI<?> getEntity(@LuaNotNil String uuid) {
      class_638 world = getCurrentWorld();
      if (world == null) {
         return null;
      }

      try {
         UUID id = UUID.fromString(uuid);

         for (class_1657 player : world.method_18456()) {
            if (player.method_5667().equals(id)) {
               return EntityAPI.wrap(player);
            }
         }
      } catch (IllegalArgumentException var5) {
      }

      return null;
   }

   @LuaWhitelist
   public static Map<String, LuaTable> avatarVars() {
      HashMap<String, LuaTable> varList = new HashMap<>();

      for (Avatar avatar : AvatarManager.getAllAvatars()) {
         LuaTable tbl = avatar.luaRuntime != null && avatar.luaRuntime.avatar_meta != null ? avatar.luaRuntime.avatar_meta.storedStuff : new LuaTable();
         varList.put(avatar.owner.toString(), new ReadOnlyLuaTable(tbl));
      }

      return varList;
   }

   @LuaWhitelist
   public static boolean exists() {
      return getCurrentWorld() != null;
   }

   @LuaWhitelist
   public static FiguraVec3 getSpawnPoint() {
      class_638 world = getCurrentWorld();
      return FiguraVec3.fromBlockPos(world == null ? class_2338.field_10980 : world.method_74854().method_74897());
   }

   @LuaWhitelist
   public static BlockStateAPI newBlock(@LuaNotNil String id, Object x, Double y, Double z) {
      class_2960 identifier = class_2960.method_12829(id);
      class_2248 block = identifier == null ? class_2246.field_10124 : (class_2248)class_7923.field_41175.method_63535(identifier);
      class_2338 pos = x == null ? null : LuaUtils.parseVec3("newBlock", x, y, z).asBlockPos();
      return new BlockStateAPI(block.method_9564(), pos);
   }

   @LuaWhitelist
   public static ItemStackAPI newItem(@LuaNotNil String id, Integer count, Integer damage) {
      class_2960 identifier = class_2960.method_12829(id);
      class_1799 stack = identifier == null
         ? class_1799.field_8037
         : new class_1799((class_1935)class_7923.field_41178.method_63535(identifier), count == null ? 1 : count);
      if (damage != null && stack.method_7963()) {
         stack.method_7974(damage);
      }

      return ItemStackAPI.verify(stack);
   }

   @Override
   public String toString() {
      return "WorldAPI";
   }
}
