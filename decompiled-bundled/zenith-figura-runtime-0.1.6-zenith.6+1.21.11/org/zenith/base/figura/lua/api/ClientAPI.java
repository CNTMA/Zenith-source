package org.zenith.base.figura.lua.api;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_1041;
import net.minecraft.class_1059;
import net.minecraft.class_10725;
import net.minecraft.class_155;
import net.minecraft.class_2378;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_3288;
import net.minecraft.class_4844;
import net.minecraft.class_5321;
import net.minecraft.class_7923;
import net.minecraft.client.ClientBrandRetriever;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.luaj.vm2.LuaError;
import org.luaj.vm2.LuaValue;
import org.zenith.base.figura.FiguraMod;
import org.zenith.base.figura.lua.LuaNotNil;
import org.zenith.base.figura.lua.LuaWhitelist;
import org.zenith.base.figura.lua.api.entity.EntityAPI;
import org.zenith.base.figura.lua.api.entity.ViewerAPI;
import org.zenith.base.figura.lua.api.world.WorldAPI;
import org.zenith.base.figura.lua.docs.LuaMethodDoc;
import org.zenith.base.figura.lua.docs.LuaMethodOverload;
import org.zenith.base.figura.lua.docs.LuaTypeDoc;
import org.zenith.base.figura.math.vector.FiguraVec2;
import org.zenith.base.figura.math.vector.FiguraVec3;
import org.zenith.base.figura.utils.LuaUtils;
import org.zenith.base.figura.utils.TextUtils;
import org.zenith.base.figura.utils.Version;

@LuaWhitelist
@LuaTypeDoc(name = "ClientAPI", value = "client")
public final class ClientAPI {
   public static final ClientAPI INSTANCE = new ClientAPI();
   private static final HashMap<String, Boolean> LOADED_MODS = new HashMap<>();

   private ClientAPI() {
   }

   @LuaWhitelist
   @LuaMethodDoc("client.get_fps")
   public static int getFPS() {
      return class_310.method_1551().method_47599();
   }

   @LuaWhitelist
   @LuaMethodDoc("client.get_fps_string")
   public static String getFPSString() {
      return String.valueOf(getFPS());
   }

   @LuaWhitelist
   @LuaMethodDoc("client.is_paused")
   public static boolean isPaused() {
      return class_310.method_1551().method_1493();
   }

   @LuaWhitelist
   @LuaMethodDoc("client.get_version")
   public static String getVersion() {
      return class_155.method_16673().comp_4025();
   }

   @LuaWhitelist
   @LuaMethodDoc("client.get_version_name")
   public static String getVersionName() {
      return class_155.method_16673().comp_4025();
   }

   @LuaWhitelist
   @LuaMethodDoc("client.is_snapshot")
   public static boolean isSnapshot() {
      return !class_155.method_16673().comp_4031();
   }

   @LuaWhitelist
   @LuaMethodDoc("client.get_client_brand")
   public static String getClientBrand() {
      return ClientBrandRetriever.getClientModName();
   }

   @LuaWhitelist
   @LuaMethodDoc("client.get_server_brand")
   public static String getServerBrand() {
      class_310 client = class_310.method_1551();
      if (client.field_1724 == null) {
         return null;
      } else {
         return client.method_1576() != null ? "Integrated" : client.method_1562().method_52790();
      }
   }

   @LuaWhitelist
   @LuaMethodDoc("client.get_java_version")
   public static String getJavaVersion() {
      return System.getProperty("java.version");
   }

   @LuaWhitelist
   @LuaMethodDoc("client.get_used_memory")
   public static long getUsedMemory() {
      return Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
   }

   @LuaWhitelist
   @LuaMethodDoc("client.get_max_memory")
   public static long getMaxMemory() {
      return Runtime.getRuntime().maxMemory();
   }

   @LuaWhitelist
   @LuaMethodDoc("client.get_allocated_memory")
   public static long getAllocatedMemory() {
      return Runtime.getRuntime().totalMemory();
   }

   @LuaWhitelist
   @LuaMethodDoc("client.is_window_focused")
   public static boolean isWindowFocused() {
      return class_310.method_1551().method_1569();
   }

   @LuaWhitelist
   @LuaMethodDoc("client.is_hud_enabled")
   public static boolean isHudEnabled() {
      return class_310.method_1498();
   }

   @LuaWhitelist
   @LuaMethodDoc("client.is_debug_overlay_enabled")
   public static boolean isDebugOverlayEnabled() {
      return class_310.method_1551().field_1705.method_53531().method_53536();
   }

   @LuaWhitelist
   @LuaMethodDoc("client.get_entity_count")
   public static int getEntityCount() {
      class_310 client = class_310.method_1551();
      return client.field_1687 == null ? 0 : client.field_1687.method_18120();
   }

   @LuaWhitelist
   @LuaMethodDoc("client.get_particle_count")
   public static String getParticleCount() {
      return class_310.method_1551().field_1713.method_3052();
   }

   @LuaWhitelist
   @LuaMethodDoc("client.generate_uuid")
   public static int[] generateUUID() {
      return class_4844.method_26275(UUID.randomUUID());
   }

   @LuaWhitelist
   @LuaMethodDoc(overloads = @LuaMethodOverload(argumentTypes = String.class, argumentNames = "text"), value = "client.get_text_width")
   public static int getTextWidth(@LuaNotNil String text) {
      return class_310.method_1551().field_1772.method_27525(TextUtils.tryParseJson(text));
   }

   @LuaWhitelist
   @LuaMethodDoc(overloads = @LuaMethodOverload(argumentTypes = String.class, argumentNames = "text"), value = "client.get_text_height")
   public static int getTextHeight(String text) {
      if (text == null) {
         text = "";
      }

      return TextUtils.getHeight(TextUtils.splitText(TextUtils.tryParseJson(text), "\n"), class_310.method_1551().field_1772);
   }

   @LuaWhitelist
   @LuaMethodDoc("client.get_text_dimensions")
   public static FiguraVec2 getTextDimensions(@LuaNotNil String text, int maxWidth, Boolean wrap) {
      class_2561 component = TextUtils.tryParseJson(text);
      class_327 renderer = class_310.method_1551().field_1772;
      List<class_2561> lines = TextUtils.formatInBounds(component, renderer, maxWidth, wrap == null || wrap);
      return FiguraVec2.of(TextUtils.getWidth(lines, renderer), TextUtils.getHeight(lines, renderer));
   }

   @LuaWhitelist
   @LuaMethodDoc("client.is_integrated_server")
   public static boolean isIntegratedServer() {
      return class_310.method_1551().method_1576() != null;
   }

   @LuaWhitelist
   @LuaMethodDoc("client.get_figura_version")
   public static String getFiguraVersion() {
      return FiguraMod.VERSION.toString();
   }

   @LuaWhitelist
   @LuaMethodDoc("client.get_frame_time")
   public static double getFrameTime() {
      return class_310.method_1551().method_61966().method_60637(true);
   }

   @LuaWhitelist
   @LuaMethodDoc("client.get_system_time")
   public static long getSystemTime() {
      return System.currentTimeMillis();
   }

   @LuaWhitelist
   @LuaMethodDoc("client.get_mouse_pos")
   public static FiguraVec2 getMousePos() {
      return FiguraVec2.of(class_310.method_1551().field_1729.method_1603(), class_310.method_1551().field_1729.method_1604());
   }

   @LuaWhitelist
   @LuaMethodDoc("client.get_window_size")
   public static FiguraVec2 getWindowSize() {
      class_1041 window = class_310.method_1551().method_22683();
      return FiguraVec2.of(window.method_4480(), window.method_4507());
   }

   @LuaWhitelist
   @LuaMethodDoc("client.get_scaled_window_size")
   public static FiguraVec2 getScaledWindowSize() {
      class_1041 window = class_310.method_1551().method_22683();
      return FiguraVec2.of(window.method_4486(), window.method_4502());
   }

   @LuaWhitelist
   @LuaMethodDoc("client.get_gui_scale")
   public static double getGuiScale() {
      return class_310.method_1551().method_22683().method_4495();
   }

   @LuaWhitelist
   @LuaMethodDoc("client.get_fov")
   public static double getFOV() {
      return ((Integer)class_310.method_1551().field_1690.method_41808().method_41753()).intValue();
   }

   @LuaWhitelist
   @LuaMethodDoc("client.get_camera_pos")
   public static FiguraVec3 getCameraPos() {
      return FiguraVec3.fromVec3(class_310.method_1551().field_1773.method_19418().method_71156());
   }

   @LuaWhitelist
   @LuaMethodDoc("client.get_camera_rot")
   public static FiguraVec3 getCameraRot() {
      Quaternionf quaternion = class_310.method_1551().field_1773.method_19418().method_23767();
      Vector3f vec = new Vector3f();
      quaternion.getEulerAnglesYXZ(vec);
      double f = 180.0 / Math.PI;
      vec.y = (float)(Math.PI - vec.y);
      if (vec.y > Math.PI) {
         vec.y -= (float) (Math.PI * 2);
      } else if (vec.y < -Math.PI) {
         vec.y += (float) (Math.PI * 2);
      }

      return FiguraVec3.of(vec.x * f, vec.y * f, vec.z * f);
   }

   @LuaWhitelist
   @LuaMethodDoc("client.get_camera_dir")
   public static FiguraVec3 getCameraDir() {
      return FiguraVec3.fromVec3f(new Vector3f(class_310.method_1551().field_1773.method_19418().method_19335()));
   }

   @LuaWhitelist
   @LuaMethodDoc("client.get_active_lang")
   public static String getActiveLang() {
      return class_310.method_1551().field_1690.field_1883;
   }

   @LuaWhitelist
   @LuaMethodDoc(overloads = @LuaMethodOverload(argumentTypes = String.class, argumentNames = "modID"), value = "client.is_mod_loaded")
   public static boolean isModLoaded(String id) {
      return !"optifine".equals(id) && !"optifabric".equals(id) ? LOADED_MODS.computeIfAbsent(id, FabricLoader.getInstance()::isModLoaded) : false;
   }

   @LuaWhitelist
   @LuaMethodDoc("client.has_shader_pack_mod")
   public static boolean hasShaderPackMod() {
      return FabricLoader.getInstance().isModLoaded("iris") || FabricLoader.getInstance().isModLoaded("oculus");
   }

   @LuaWhitelist
   @LuaMethodDoc("client.has_shader_pack")
   public static boolean hasShaderPack() {
      if (!hasShaderPackMod()) {
         return false;
      }

      try {
         Class<?> apiClass = Class.forName("net.irisshaders.iris.api.v0.IrisApi");
         Object instance = apiClass.getMethod("getInstance").invoke(null);
         return (Boolean)apiClass.getMethod("isShaderPackInUse").invoke(instance);
      } catch (ReflectiveOperationException var2) {
         return false;
      }
   }

   @LuaWhitelist
   @LuaMethodDoc(overloads = @LuaMethodOverload(argumentTypes = String.class, argumentNames = "path"), value = "client.has_resource")
   public static boolean hasResource(@LuaNotNil String path) {
      class_2960 resource = LuaUtils.parsePath(path);

      try {
         return class_310.method_1551().method_1478().method_14486(resource).isPresent();
      } catch (Exception var3) {
         return false;
      }
   }

   @LuaWhitelist
   @LuaMethodDoc("client.get_active_resource_packs")
   public static List<String> getActiveResourcePacks() {
      List<String> result = new ArrayList<>();

      for (class_3288 profile : class_310.method_1551().method_1520().method_14444()) {
         result.add(profile.method_14457().getString());
      }

      return result;
   }

   @LuaWhitelist
   @LuaMethodDoc("client.get_date")
   public static Map<String, Object> getDate() {
      Map<String, Object> map = new HashMap<>();
      Calendar calendar = Calendar.getInstance();
      calendar.setTime(new Date());
      map.put("day", calendar.get(5));
      map.put("month", calendar.get(2) + 1);
      map.put("year", calendar.get(1));
      map.put("hour", calendar.get(11));
      map.put("minute", calendar.get(12));
      map.put("second", calendar.get(13));
      map.put("millisecond", calendar.get(14));
      map.put("week_day", calendar.get(7));
      map.put("year_day", calendar.get(6));
      map.put("week", calendar.get(3));
      map.put("timezone", calendar.getTimeZone().getID());
      map.put("timezone_offset", calendar.getTimeZone().getOffset(calendar.getTimeInMillis()) / 1000);
      map.put("daylight_saving", calendar.getTimeZone().inDaylightTime(calendar.getTime()));
      return map;
   }

   @LuaWhitelist
   @LuaMethodDoc(
      overloads = @LuaMethodOverload(argumentTypes = {String.class, String.class}, argumentNames = {"first", "second"}),
      value = "client.compare_versions"
   )
   public static int compareVersions(@LuaNotNil String first, @LuaNotNil String second) {
      return new Version(first).compareTo(new Version(second));
   }

   @LuaWhitelist
   @LuaMethodDoc(overloads = @LuaMethodOverload(argumentTypes = String.class, argumentNames = "uuid"), value = "client.uuid_to_int_array")
   public static int[] uuidToIntArray(@LuaNotNil String uuid) {
      return class_4844.method_26275(UUID.fromString(uuid));
   }

   @LuaWhitelist
   @LuaMethodDoc("client.int_uuid_to_string")
   public static String intUUIDToString(int a, int b, int c, int d) {
      return class_4844.method_26276(new int[]{a, b, c, d}).toString();
   }

   @LuaWhitelist
   @LuaMethodDoc("client.get_viewer")
   public static ViewerAPI getViewer() {
      return class_310.method_1551().field_1724 == null ? null : new ViewerAPI(class_310.method_1551().field_1724);
   }

   @LuaWhitelist
   @LuaMethodDoc("client.get_camera_entity")
   public static EntityAPI<?> getCameraEntity() {
      return EntityAPI.wrap(class_310.method_1551().method_1560());
   }

   @LuaWhitelist
   @LuaMethodDoc("client.list_atlases")
   public static List<String> listAtlases() {
      List<String> atlases = new ArrayList<>();

      for (Field field : class_10725.class.getFields()) {
         try {
            if (field.get(null) instanceof class_2960 id) {
               atlases.add(id.method_45134(path -> "textures/atlas/" + path + ".png").toString());
            }
         } catch (IllegalAccessException var7) {
         }
      }

      return atlases;
   }

   @LuaWhitelist
   @LuaMethodDoc("client.get_atlas")
   public static TextureAtlasAPI getAtlas(@LuaNotNil String atlas) {
      try {
         return new TextureAtlasAPI((class_1059)class_310.method_1551().method_1531().method_4619(LuaUtils.parsePath(atlas)));
      } catch (RuntimeException var2) {
         return null;
      }
   }

   @LuaWhitelist
   @LuaMethodDoc("client.get_translated_string")
   public static String getTranslatedString(@LuaNotNil String key, LuaValue args) {
      if (args == null) {
         return class_2561.method_43471(key).getString();
      }

      if (!args.istable()) {
         return class_2561.method_43469(key, new Object[]{args.tojstring()}).getString();
      }

      Object[] arguments = new Object[args.length()];

      for (int i = 0; i < arguments.length; i++) {
         arguments[i] = args.get(i + 1).tojstring();
      }

      return class_2561.method_43469(key, arguments).getString();
   }

   @LuaWhitelist
   @LuaMethodDoc("client.get_registry")
   public static List<String> getRegistry(@LuaNotNil String registryName) {
      class_2378<?> registry = (class_2378<?>)class_7923.field_41167.method_63535(class_2960.method_60654(registryName));
      if (registry == null) {
         throw new LuaError("Registry " + registryName + " does not exist");
      } else {
         return registry.method_45919(WorldAPI.getCurrentWorld().method_45162())
            .method_46754()
            .map(class_5321::method_29177)
            .<String>map(class_2960::toString)
            .collect(Collectors.toList());
      }
   }

   @Override
   public String toString() {
      return (R)"ClientAPI";
   }
}
