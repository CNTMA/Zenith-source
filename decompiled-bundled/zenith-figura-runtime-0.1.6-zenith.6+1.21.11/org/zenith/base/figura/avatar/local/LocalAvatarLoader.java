package org.zenith.base.figura.avatar.local;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.PathMatcher;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.stream.Stream;
import java.util.zip.GZIPOutputStream;
import net.minecraft.class_2479;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import org.zenith.base.figura.FiguraMod;
import org.zenith.base.figura.avatar.AvatarLayer;
import org.zenith.base.figura.avatar.UserData;
import org.zenith.base.figura.parsers.AvatarMetadataParser;
import org.zenith.base.figura.parsers.BlockbenchCommonTypes;
import org.zenith.base.figura.parsers.BlockbenchParser2;
import org.zenith.base.figura.parsers.LuaScriptParser;
import org.zenith.base.figura.parsers.ModelParseResult;
import org.zenith.base.figura.utils.IOUtils;

public final class LocalAvatarLoader {
   private LocalAvatarLoader() {
   }

   public static void loadAvatar(Path path, UserData target) {
      loadAvatar(path, target, AvatarLayer.BODY);
   }

   public static void loadAvatar(Path path, UserData target, AvatarLayer layer) {
      if (path != null && target != null) {
         Path root;
         try {
            root = path.toRealPath();
         } catch (IOException var14) {
            FiguraMod.LOGGER.error("Avatar path does not exist: {}", path, var14);
            return;
         }

         try {
            class_2487 nbt = new class_2487();
            loadScripts(root, nbt);
            loadSounds(root, nbt);
            Path jsonc = root.resolve("avatar.jsonc");
            Path json = root.resolve("avatar.json");
            String metadataSource = IOUtils.readFile(Files.isRegularFile(jsonc) ? jsonc : json);
            AvatarMetadataParser.Metadata metadata = AvatarMetadataParser.read(metadataSource);
            class_2487 textures = new class_2487();
            class_2499 animations = new class_2499();
            class_2487 models = loadModels(root, root, new BlockbenchParser2(), textures, animations, "", metadata.loadOptions);
            models.method_10582("name", "models");
            class_2487 metadataNbt = AvatarMetadataParser.parse(metadata, metadataSource, IOUtils.getFileNameOrEmpty(root));
            metadataNbt.method_10582("uuid", target.id.toString());
            nbt.method_10566("metadata", metadataNbt);
            AvatarMetadataParser.injectToModels(metadata, models);
            AvatarMetadataParser.injectToTextures(metadata, textures);
            if (!models.method_33133()) {
               nbt.method_10566("models", models);
            }

            if (!textures.method_33133()) {
               nbt.method_10566("textures", textures);
            }

            if (!animations.isEmpty()) {
               nbt.method_10566("animations", animations);
            }

            if (metadataNbt.method_10545("resources_paths")) {
               loadResources(nbt, metadataNbt.method_68569("resources_paths"), root);
               metadataNbt.method_10551("resources_paths");
            }

            target.loadAvatar(nbt, layer);
         } catch (Exception var13) {
            FiguraMod.LOGGER.error("Failed to parse local avatar from {}", root, var13);
         }
      }
   }

   private static void loadSounds(Path root, class_2487 nbt) throws IOException {
      class_2487 sounds = new class_2487();

      try (Stream<Path> paths = Files.walk(root)) {
         for (Path path : paths.filter(x$0 -> Files.isRegularFile(x$0)).sorted().toList()) {
            String relative = root.relativize(path).toString().replace('\\', '.').replace('/', '.');
            if (relative.toLowerCase(Locale.US).endsWith(".ogg")) {
               sounds.method_10570(relative.substring(0, relative.length() - 4), Files.readAllBytes(path));
            }
         }
      }

      if (!sounds.method_33133()) {
         nbt.method_10566("sounds", sounds);
      }
   }

   private static void loadScripts(Path root, class_2487 nbt) throws IOException {
      class_2487 scripts = new class_2487();

      try (Stream<Path> paths = Files.walk(root)) {
         paths.filter(x$0 -> Files.isRegularFile(x$0))
            .filter(path -> path.getFileName().toString().toLowerCase(Locale.US).endsWith(".lua"))
            .sorted()
            .forEach(path -> {
               try {
                  String relative = root.relativize(path).toString().replace('\\', '.').replace('/', '.');
                  String name = relative.substring(0, relative.length() - 4);
                  scripts.method_10566(name, LuaScriptParser.parseScript(name, IOUtils.readFile(path)));
               } catch (IOException var5) {
                  throw new LocalAvatarLoader.AvatarReadException(var5);
               }
            });
      } catch (LocalAvatarLoader.AvatarReadException var8) {
         throw var8.ioException;
      }

      if (!scripts.method_33133()) {
         nbt.method_10566("scripts", scripts);
      }
   }

   private static class_2487 loadModels(
      Path avatarRoot,
      Path current,
      BlockbenchParser2 parser,
      class_2487 textures,
      class_2499 animations,
      String folders,
      BlockbenchParser2.LoadOptions options
   ) throws Exception {
      class_2487 result = new class_2487();
      class_2499 children = new class_2499();

      List<Path> entries;
      try (Stream<Path> paths = Files.list(current)) {
         entries = paths.sorted(Comparator.comparing(path -> path.getFileName().toString())).toList();
      }

      for (Path file : entries) {
         if (!isHidden(file)) {
            String name = IOUtils.getFileNameOrEmpty(file);
            if (Files.isDirectory(file)) {
               class_2487 folder = loadModels(avatarRoot, file, parser, textures, animations, folders + name + ".", options);
               if (!folder.method_33133()) {
                  folder.method_10582("name", name);
                  BlockbenchCommonTypes.parseParent(name, folder);
                  children.add(folder);
               }
            } else if (name.toLowerCase(Locale.US).endsWith(".bbmodel")) {
               ModelParseResult data = parser.parseModel(avatarRoot, file, IOUtils.readFile(file), name.substring(0, name.length() - 8), folders, options);
               children.add(data.modelNbt());
               animations.addAll(data.animationList());
               class_2487 modelTextures = data.textures();
               if (!modelTextures.method_33133()) {
                  if (textures.method_33133()) {
                     textures.method_10566("data", new class_2499());
                     textures.method_10566("src", new class_2487());
                  }

                  textures.method_68569("data").addAll(modelTextures.method_68569("data"));
                  textures.method_68568("src").method_10543(modelTextures.method_68568("src"));
               }
            }
         }
      }

      if (!children.isEmpty()) {
         result.method_10566("chld", children);
      }

      return result;
   }

   private static void loadResources(class_2487 nbt, class_2499 patterns, Path root) throws IOException {
      FileSystem fileSystem = FileSystems.getDefault();
      List<PathMatcher> matchers = new ArrayList<>();

      for (int i = 0; i < patterns.size(); i++) {
         matchers.add(fileSystem.getPathMatcher("glob:" + patterns.method_68577(i, "")));
      }

      class_2487 resources = new class_2487();

      try (Stream<Path> paths = Files.walk(root)) {
         for (Path file : paths.filter(x$0 -> Files.isRegularFile(x$0)).toList()) {
            Path relative = root.relativize(file).normalize();
            if (!matchers.stream().noneMatch(matcher -> matcher.matches(relative))) {
               try (
                  InputStream input = Files.newInputStream(file);
                  ByteArrayOutputStream output = new ByteArrayOutputStream();
                  GZIPOutputStream gzip = new GZIPOutputStream(output);
               ) {
                  input.transferTo(gzip);
                  gzip.finish();
                  resources.method_10566(relative.toString().replace('\\', '/'), new class_2479(output.toByteArray()));
               }
            }
         }
      }

      nbt.method_10566("resources", resources);
   }

   private static boolean isHidden(Path path) {
      try {
         return Files.isHidden(path) || path.getFileName().toString().startsWith(".");
      } catch (IOException var2) {
         return false;
      }
   }

   private static final class AvatarReadException extends RuntimeException {
      private final IOException ioException;

      private AvatarReadException(IOException ioException) {
         super(ioException);
         this.ioException = ioException;
      }
   }
}
