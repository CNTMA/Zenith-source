package org.zenith.base.figura.parsers;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.class_2487;
import net.minecraft.class_2497;
import net.minecraft.class_2499;
import net.minecraft.class_2519;
import org.zenith.base.figura.FiguraMod;
import org.zenith.base.figura.model.ParentType;
import org.zenith.base.figura.model.rendering.texture.RenderTypes;
import org.zenith.base.figura.runtime.RuntimeDefaults;
import org.zenith.base.figura.utils.PathUtils;
import org.zenith.base.figura.utils.Version;

public class AvatarMetadataParser {
   private static final Gson GSON = new GsonBuilder().create();
   private static final Map<String, String> PARTS_TO_MOVE = new HashMap<>();

   public static AvatarMetadataParser.Metadata read(String json) {
      AvatarMetadataParser.Metadata metadata = (AvatarMetadataParser.Metadata)GSON.fromJson(json, AvatarMetadataParser.Metadata.class);
      return metadata == null ? new AvatarMetadataParser.Metadata() : metadata;
   }

   public static class_2487 parse(String json, String filename) {
      AvatarMetadataParser.Metadata metadata = read(json);
      return parse(metadata, json, filename);
   }

   public static class_2487 parse(AvatarMetadataParser.Metadata metadata, String json, String filename) {
      class_2487 nbt = new class_2487();
      JsonElement jsonElement = JsonParser.parseString(json);
      if (jsonElement != null && !jsonElement.isJsonNull() && !jsonElement.getAsJsonObject().asMap().isEmpty()) {
         for (Entry<String, JsonElement> jsonElementEntry : jsonElement.getAsJsonObject().entrySet()) {
            if (jsonElementEntry.getKey() != null && !jsonElementEntry.getKey().isBlank() && jsonElementEntry.getKey().contains("badge_color_")) {
               nbt.method_10582(jsonElementEntry.getKey(), jsonElementEntry.getValue().getAsString());
            }
         }
      }

      Version version = new Version(metadata.version);
      if (version.invalid) {
         version = FiguraMod.VERSION;
      }

      nbt.method_10582("name", metadata.name != null && !metadata.name.isBlank() ? metadata.name : filename);
      nbt.method_10582("ver", version.toString());
      if (metadata.color != null) {
         nbt.method_10582("color", metadata.color);
      }

      if (metadata.background != null) {
         nbt.method_10582("bg", metadata.background);
      }

      if (metadata.id != null) {
         nbt.method_10582("id", metadata.id);
      }

      if (metadata.authors != null) {
         StringBuilder authors = new StringBuilder();

         for (int i = 0; i < metadata.authors.length; i++) {
            String name = metadata.authors[i];
            authors.append(name);
            if (i < metadata.authors.length - 1) {
               authors.append("\n");
            }
         }

         nbt.method_10582("authors", authors.toString());
      } else {
         nbt.method_10582("authors", metadata.author == null ? "?" : metadata.author);
      }

      if (metadata.autoScripts != null) {
         class_2499 autoScripts = new class_2499();

         for (String name : metadata.autoScripts) {
            autoScripts.add(class_2519.method_23256(PathUtils.computeSafeString(name.replaceAll("\\.lua$", ""))));
         }

         nbt.method_10566("autoScripts", autoScripts);
      }

      if (RuntimeDefaults.FORMAT_SCRIPT.value >= 2) {
         nbt.method_10556("minify", true);
      }

      if (metadata.autoAnims != null) {
         class_2499 autoAnims = new class_2499();

         for (String name : metadata.autoAnims) {
            autoAnims.add(class_2519.method_23256(name));
         }

         nbt.method_10566("autoAnims", autoAnims);
      }

      if (metadata.resources != null) {
         class_2499 resourcesPaths = new class_2499();

         for (String resource : metadata.resources) {
            resourcesPaths.add(class_2519.method_23256(resource));
         }

         nbt.method_10566("resources_paths", resourcesPaths);
      }

      return nbt;
   }

   public static void injectToModels(AvatarMetadataParser.Metadata metadata, class_2487 models) throws IOException {
      PARTS_TO_MOVE.clear();
      if (metadata != null && metadata.customizations != null) {
         for (Entry<String, AvatarMetadataParser.Customization> entry : metadata.customizations.entrySet()) {
            injectCustomization(entry.getKey(), entry.getValue(), models);
         }
      }

      for (Entry<String, String> entry : PARTS_TO_MOVE.entrySet()) {
         class_2487 modelPart = getTag(models, entry.getKey(), true);
         class_2487 targetPart = getTag(models, entry.getValue(), false);
         class_2499 list = !targetPart.method_10545("chld") ? new class_2499() : targetPart.method_68569("chld");
         list.add(modelPart);
         targetPart.method_10566("chld", list);
      }
   }

   public static void injectToTextures(AvatarMetadataParser.Metadata metadata, class_2487 textures) {
      if (metadata != null && metadata.ignoredTextures != null) {
         class_2487 src = textures.method_68568("src");

         for (String texture : metadata.ignoredTextures) {
            byte[] bytes = src.method_10547(texture).orElse(new byte[0]);
            BlockbenchCommonTypes.IntPair size = BlockbenchCommonTypes.getPNGDimensions(bytes);
            class_2499 list = new class_2499();
            list.add(class_2497.method_23247(size.x));
            list.add(class_2497.method_23247(size.y));
            src.method_10566(texture, list);
         }
      }
   }

   private static void injectCustomization(String path, AvatarMetadataParser.Customization customization, class_2487 models) throws IOException {
      boolean remove = customization.remove != null && customization.remove;
      class_2487 modelPart = getTag(models, path, remove);
      if (!remove) {
         if (customization.primaryRenderType != null) {
            try {
               modelPart.method_10582("primary", RenderTypes.valueOf(customization.primaryRenderType.toUpperCase(Locale.US)).name());
            } catch (Exception var7) {
               throw new IOException("Invalid render type \"" + customization.primaryRenderType + "\"!");
            }
         }

         if (customization.secondaryRenderType != null) {
            try {
               modelPart.method_10582("secondary", RenderTypes.valueOf(customization.secondaryRenderType.toUpperCase(Locale.US)).name());
            } catch (Exception var6) {
               throw new IOException("Invalid render type \"" + customization.secondaryRenderType + "\"!");
            }
         }

         if (customization.parentType != null) {
            ParentType type = ParentType.get(customization.parentType);
            if (type == ParentType.None) {
               modelPart.method_10551("pt");
            } else {
               modelPart.method_10582("pt", type.name());
            }
         }

         if (customization.moveTo != null) {
            PARTS_TO_MOVE.put(path, customization.moveTo);
         }

         if (customization.visible != null) {
            if (customization.visible) {
               modelPart.method_10551("vsb");
            } else {
               modelPart.method_10556("vsb", false);
            }
         }

         if (customization.smooth != null) {
            modelPart.method_10556("smo", customization.smooth);
         }
      }
   }

   private static class_2487 getTag(class_2487 models, String path, boolean remove) throws IOException {
      String[] keys = path.replaceFirst("^models", "").split("\\.", 0);
      class_2487 current = models;

      for (int i = 0; i < keys.length; i++) {
         if (!keys[i].isEmpty()) {
            if (!current.method_10545("chld")) {
               throw new IOException("Invalid part path: \"" + path + "\"");
            }

            class_2499 children = current.method_68569("chld");

            int j;
            for (j = 0; j < children.size(); j++) {
               class_2487 child = children.method_68582(j);
               if (child.method_68564("name", "").equals(keys[i])) {
                  current = child;
                  break;
               }

               if (j == children.size() - 1) {
                  throw new IOException("Invalid part path: \"" + path + "\"");
               }
            }

            if (remove && i == keys.length - 1) {
               children.remove(j);
            }
         }
      }

      return current;
   }

   public static class Customization {
      public String primaryRenderType;
      public String secondaryRenderType;
      public String parentType;
      public String moveTo;
      public Boolean visible;
      public Boolean remove;
      public Boolean smooth;
   }

   public static class Metadata {
      public String name;
      public String description;
      public String author;
      public String version;
      public String color;
      public String background;
      public String id;
      public String[] authors;
      public String[] autoScripts;
      public String[] autoAnims;
      public String[] ignoredTextures;
      public String[] resources;
      public HashMap<String, AvatarMetadataParser.Customization> customizations;
      public BlockbenchParser2.LoadOptions loadOptions;
   }
}
