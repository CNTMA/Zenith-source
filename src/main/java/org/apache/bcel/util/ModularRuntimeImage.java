package org.apache.bcel.util;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.DirectoryStream;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class ModularRuntimeImage implements Closeable {
   static final String MODULES_PATH = File.separator + "modules";
   static final String PACKAGES_PATH = File.separator + "packages";
   private final URLClassLoader classLoader;
   private final FileSystem fileSystem;

   public ModularRuntimeImage() {
      this(null, FileSystems.getFileSystem(URI.create("jrt:/")));
   }

   public ModularRuntimeImage(String var1) throws IOException {
      Map var2 = Collections.emptyMap();
      Path var3 = Paths.get(var1);
      Path var4 = var3.resolve("lib").resolve("jrt-fs.jar");
      this.classLoader = URLClassLoader.newInstance(new URL[]{var4.toUri().toURL()});
      this.fileSystem = FileSystems.newFileSystem(URI.create("jrt:/"), var2, this.classLoader);
   }

   private ModularRuntimeImage(URLClassLoader var1, FileSystem var2) {
      this.classLoader = var1;
      this.fileSystem = var2;
   }

   @Override
   public void close() throws IOException {
      if (this.classLoader != null) {
         this.classLoader.close();
      }

      if (this.fileSystem != null) {
         this.fileSystem.close();
      }
   }

   public FileSystem getFileSystem() {
      return this.fileSystem;
   }

   public List<Path> list(Path var1) throws IOException {
      ArrayList var2 = new ArrayList();

      try (DirectoryStream var3 = Files.newDirectoryStream(var1)) {
         var3.forEach(var2::add);
      }

      return var2;
   }

   public List<Path> list(String var1) throws IOException {
      return this.list(this.fileSystem.getPath(var1));
   }

   public List<Path> modules() throws IOException {
      return this.list(MODULES_PATH);
   }

   public List<Path> packages() throws IOException {
      return this.list(PACKAGES_PATH);
   }
}
