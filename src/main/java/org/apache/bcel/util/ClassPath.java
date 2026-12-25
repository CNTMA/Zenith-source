package org.apache.bcel.util;

import java.io.Closeable;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.StringTokenizer;
import java.util.Vector;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

public class ClassPath implements Closeable {
   private static final FilenameFilter ARCHIVE_FILTER = (var0, var1) -> {
      var1 = var1.toLowerCase(Locale.ENGLISH);
      return var1.endsWith(".zip") || var1.endsWith(".jar");
   };
   private static final FilenameFilter MODULES_FILTER = (var0, var1) -> {
      var1 = var1.toLowerCase(Locale.ENGLISH);
      return var1.endsWith(".jmod");
   };
   public static final ClassPath SYSTEM_CLASS_PATH = new ClassPath(getClassPath());
   private final String classPath;
   private ClassPath parent;
   private final ClassPath.AbstractPathEntry[] paths;

   private static void addJdkModules(String var0, List<String> var1) {
      String var2 = System.getProperty("java.modules.path");
      if (var2 == null || var2.trim().isEmpty()) {
         var2 = var0 + File.separator + "jmods";
      }

      File var3 = new File(var2);
      if (var3.exists()) {
         String[] var4 = var3.list(MODULES_FILTER);
         if (var4 != null) {
            for (String var8 : var4) {
               var1.add(var3.getPath() + File.separatorChar + var8);
            }
         }
      }
   }

   public static String getClassPath() {
      String var0 = System.getProperty("java.class.path");
      String var1 = System.getProperty("sun.boot.class.path");
      String var2 = System.getProperty("java.ext.dirs");
      String var3 = System.getProperty("java.home");
      ArrayList var4 = new ArrayList();
      Path var5 = Paths.get(var3).resolve("lib/modules");
      if (Files.exists(var5) && Files.isRegularFile(var5)) {
         var4.add(var5.toAbsolutePath().toString());
      }

      addJdkModules(var3, var4);
      getPathComponents(var0, var4);
      getPathComponents(var1, var4);
      ArrayList var6 = new ArrayList();
      getPathComponents(var2, var6);

      for (String var8 : var6) {
         File var9 = new File(var8);
         String[] var10 = var9.list(ARCHIVE_FILTER);
         if (var10 != null) {
            for (String var14 : var10) {
               var4.add(var9.getPath() + File.separatorChar + var14);
            }
         }
      }

      StringBuilder var15 = new StringBuilder();
      String var16 = "";

      for (String var18 : var4) {
         var15.append(var16);
         var16 = File.pathSeparator;
         var15.append(var18);
      }

      return var15.toString().intern();
   }

   private static void getPathComponents(String var0, List<String> var1) {
      if (var0 != null) {
         StringTokenizer var2 = new StringTokenizer(var0, File.pathSeparator);

         while (var2.hasMoreTokens()) {
            String var3 = var2.nextToken();
            File var4 = new File(var3);
            if (var4.exists()) {
               var1.add(var3);
            }
         }
      }
   }

   static String packageToFolder(String var0) {
      return var0.replace('.', '/');
   }

   @Deprecated
   public ClassPath() {
      this(getClassPath());
   }

   public ClassPath(ClassPath var1, String var2) {
      this(var2);
      this.parent = var1;
   }

   public ClassPath(String var1) {
      this.classPath = var1;
      ArrayList var2 = new ArrayList();
      StringTokenizer var3 = new StringTokenizer(var1, File.pathSeparator);

      while (var3.hasMoreTokens()) {
         String var4 = var3.nextToken();
         if (!var4.isEmpty()) {
            File var5 = new File(var4);

            try {
               if (var5.exists()) {
                  if (var5.isDirectory()) {
                     var2.add(new ClassPath.Dir(var4));
                  } else if (var4.endsWith(".jmod")) {
                     var2.add(new ClassPath.Module(new ZipFile(var5)));
                  } else if (var4.endsWith(ModularRuntimeImage.MODULES_PATH)) {
                     var2.add(new ClassPath.JrtModules(ModularRuntimeImage.MODULES_PATH));
                  } else {
                     var2.add(new ClassPath.Jar(new ZipFile(var5)));
                  }
               }
            } catch (IOException var7) {
               if (var4.endsWith(".zip") || var4.endsWith(".jar")) {
                  System.err.println("CLASSPATH component " + var5 + ": " + var7);
               }
            }
         }
      }

      this.paths = new ClassPath.AbstractPathEntry[var2.size()];
      var2.toArray(this.paths);
   }

   @Override
   public void close() throws IOException {
      if (this.paths != null) {
         for (ClassPath.AbstractPathEntry var4 : this.paths) {
            var4.close();
         }
      }
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 instanceof ClassPath) {
         ClassPath var2 = (ClassPath)var1;
         return this.classPath.equals(var2.toString());
      } else {
         return false;
      }
   }

   public byte[] getBytes(String var1) throws IOException {
      return this.getBytes(var1, ".class");
   }

   public byte[] getBytes(String var1, String var2) throws IOException {
      DataInputStream var3 = null;

      try (InputStream var4 = this.getInputStream(var1, var2)) {
         if (var4 == null) {
            throw new IOException("Couldn't find: " + var1 + var2);
         }

         var3 = new DataInputStream(var4);
         byte[] var6 = new byte[var4.available()];
         var3.readFully(var6);
         return var6;
      } finally {
         if (var3 != null) {
            var3.close();
         }
      }
   }

   public ClassPath.ClassFile getClassFile(String var1) throws IOException {
      return this.getClassFile(var1, ".class");
   }

   public ClassPath.ClassFile getClassFile(String var1, String var2) throws IOException {
      ClassPath.ClassFile var3 = null;
      if (this.parent != null) {
         var3 = this.parent.getClassFileInternal(var1, var2);
      }

      if (var3 == null) {
         var3 = this.getClassFileInternal(var1, var2);
      }

      if (var3 != null) {
         return var3;
      } else {
         throw new IOException("Couldn't find: " + var1 + var2);
      }
   }

   private ClassPath.ClassFile getClassFileInternal(String var1, String var2) {
      for (ClassPath.AbstractPathEntry var6 : this.paths) {
         ClassPath.ClassFile var7 = var6.getClassFile(var1, var2);
         if (var7 != null) {
            return var7;
         }
      }

      return null;
   }

   public InputStream getInputStream(String var1) throws IOException {
      return this.getInputStream(packageToFolder(var1), ".class");
   }

   public InputStream getInputStream(String var1, String var2) throws IOException {
      InputStream var3 = null;

      try {
         var3 = this.getClass().getClassLoader().getResourceAsStream(var1 + var2);
      } catch (Exception var5) {
      }

      return var3 != null ? var3 : this.getClassFile(var1, var2).getInputStream();
   }

   public String getPath(String var1) throws IOException {
      int var2 = var1.lastIndexOf(46);
      String var3 = "";
      if (var2 > 0) {
         var3 = var1.substring(var2);
         var1 = var1.substring(0, var2);
      }

      return this.getPath(var1, var3);
   }

   public String getPath(String var1, String var2) throws IOException {
      return this.getClassFile(var1, var2).getPath();
   }

   public URL getResource(String var1) {
      for (ClassPath.AbstractPathEntry var5 : this.paths) {
         URL var6;
         if ((var6 = var5.getResource(var1)) != null) {
            return var6;
         }
      }

      return null;
   }

   public InputStream getResourceAsStream(String var1) {
      for (ClassPath.AbstractPathEntry var5 : this.paths) {
         InputStream var6;
         if ((var6 = var5.getResourceAsStream(var1)) != null) {
            return var6;
         }
      }

      return null;
   }

   public Enumeration<URL> getResources(String var1) {
      Vector var2 = new Vector();

      for (ClassPath.AbstractPathEntry var6 : this.paths) {
         URL var7;
         if ((var7 = var6.getResource(var1)) != null) {
            var2.add(var7);
         }
      }

      return var2.elements();
   }

   @Override
   public int hashCode() {
      return this.parent != null ? this.classPath.hashCode() + this.parent.hashCode() : this.classPath.hashCode();
   }

   @Override
   public String toString() {
      return this.parent != null ? this.parent + File.pathSeparator + this.classPath : this.classPath;
   }

   private abstract static class AbstractPathEntry implements Closeable {
      private AbstractPathEntry() {
      }

      abstract ClassPath.ClassFile getClassFile(String var1, String var2);

      abstract URL getResource(String var1);

      abstract InputStream getResourceAsStream(String var1);
   }

   private abstract static class AbstractZip extends ClassPath.AbstractPathEntry {
      private final ZipFile zipFile;

      AbstractZip(ZipFile var1) {
         this.zipFile = Objects.requireNonNull(var1, "zipFile");
      }

      @Override
      public void close() throws IOException {
         if (this.zipFile != null) {
            this.zipFile.close();
         }
      }

      @Override
      ClassPath.ClassFile getClassFile(String var1, String var2) {
         final ZipEntry var3 = this.zipFile.getEntry(this.toEntryName(var1, var2));
         return var3 == null ? null : new ClassPath.ClassFile() {
            @Override
            public String getBase() {
               return AbstractZip.this.zipFile.getName();
            }

            @Override
            public InputStream getInputStream() throws IOException {
               return AbstractZip.this.zipFile.getInputStream(var3);
            }

            @Override
            public String getPath() {
               return var3.toString();
            }

            @Override
            public long getSize() {
               return var3.getSize();
            }

            @Override
            public long getTime() {
               return var3.getTime();
            }
         };
      }

      @Override
      URL getResource(String var1) {
         ZipEntry var2 = this.zipFile.getEntry(var1);

         try {
            return var2 != null ? new URL("jar:file:" + this.zipFile.getName() + "!/" + var1) : null;
         } catch (MalformedURLException var4) {
            return null;
         }
      }

      @Override
      InputStream getResourceAsStream(String var1) {
         ZipEntry var2 = this.zipFile.getEntry(var1);

         try {
            return var2 != null ? this.zipFile.getInputStream(var2) : null;
         } catch (IOException var4) {
            return null;
         }
      }

      protected abstract String toEntryName(String var1, String var2);

      @Override
      public String toString() {
         return this.zipFile.getName();
      }
   }

   public interface ClassFile {
      String getBase();

      InputStream getInputStream() throws IOException;

      String getPath();

      long getSize();

      long getTime();
   }

   private static class Dir extends ClassPath.AbstractPathEntry {
      private final String dir;

      Dir(String var1) {
         this.dir = var1;
      }

      @Override
      public void close() throws IOException {
      }

      @Override
      ClassPath.ClassFile getClassFile(String var1, String var2) {
         final File var3 = new File(this.dir + File.separatorChar + var1.replace('.', File.separatorChar) + var2);
         return var3.exists() ? new ClassPath.ClassFile() {
            @Override
            public String getBase() {
               return Dir.this.dir;
            }

            @Override
            public InputStream getInputStream() throws IOException {
               return new FileInputStream(var3);
            }

            @Override
            public String getPath() {
               try {
                  return var3.getCanonicalPath();
               } catch (IOException var2x) {
                  return null;
               }
            }

            @Override
            public long getSize() {
               return var3.length();
            }

            @Override
            public long getTime() {
               return var3.lastModified();
            }
         } : null;
      }

      @Override
      URL getResource(String var1) {
         File var2 = this.toFile(var1);

         try {
            return var2.exists() ? var2.toURI().toURL() : null;
         } catch (MalformedURLException var4) {
            return null;
         }
      }

      @Override
      InputStream getResourceAsStream(String var1) {
         File var2 = this.toFile(var1);

         try {
            return var2.exists() ? new FileInputStream(var2) : null;
         } catch (IOException var4) {
            return null;
         }
      }

      private File toFile(String var1) {
         return new File(this.dir + File.separatorChar + var1.replace('/', File.separatorChar));
      }

      @Override
      public String toString() {
         return this.dir;
      }
   }

   private static class Jar extends ClassPath.AbstractZip {
      Jar(ZipFile var1) {
         super(var1);
      }

      @Override
      protected String toEntryName(String var1, String var2) {
         return ClassPath.packageToFolder(var1) + var2;
      }
   }

   private static class JrtModule extends ClassPath.AbstractPathEntry {
      private final Path modulePath;

      public JrtModule(Path var1) {
         this.modulePath = Objects.requireNonNull(var1, "modulePath");
      }

      @Override
      public void close() throws IOException {
      }

      @Override
      ClassPath.ClassFile getClassFile(String var1, String var2) {
         final Path var3 = this.modulePath.resolve(ClassPath.packageToFolder(var1) + var2);
         return Files.exists(var3) ? new ClassPath.ClassFile() {
            @Override
            public String getBase() {
               return Objects.toString(var3.getFileName(), null);
            }

            @Override
            public InputStream getInputStream() throws IOException {
               return Files.newInputStream(var3);
            }

            @Override
            public String getPath() {
               return var3.toString();
            }

            @Override
            public long getSize() {
               try {
                  return Files.size(var3);
               } catch (IOException var2x) {
                  return 0L;
               }
            }

            @Override
            public long getTime() {
               try {
                  return Files.getLastModifiedTime(var3).toMillis();
               } catch (IOException var2x) {
                  return 0L;
               }
            }
         } : null;
      }

      @Override
      URL getResource(String var1) {
         Path var2 = this.modulePath.resolve(var1);

         try {
            return Files.exists(var2) ? new URL("jrt:" + this.modulePath + "/" + var1) : null;
         } catch (MalformedURLException var4) {
            return null;
         }
      }

      @Override
      InputStream getResourceAsStream(String var1) {
         try {
            return Files.newInputStream(this.modulePath.resolve(var1));
         } catch (IOException var3) {
            return null;
         }
      }

      @Override
      public String toString() {
         return this.modulePath.toString();
      }
   }

   private static class JrtModules extends ClassPath.AbstractPathEntry {
      private final ModularRuntimeImage modularRuntimeImage = new ModularRuntimeImage();
      private final ClassPath.JrtModule[] modules;

      public JrtModules(String var1) throws IOException {
         this.modules = this.modularRuntimeImage.list(var1).stream().map(ClassPath.JrtModule::new).toArray(ClassPath.JrtModule[]::new);
      }

      @Override
      public void close() throws IOException {
         if (this.modules != null) {
            for (ClassPath.JrtModule var4 : this.modules) {
               var4.close();
            }
         }

         if (this.modularRuntimeImage != null) {
            this.modularRuntimeImage.close();
         }
      }

      @Override
      ClassPath.ClassFile getClassFile(String var1, String var2) {
         for (ClassPath.JrtModule var6 : this.modules) {
            ClassPath.ClassFile var7 = var6.getClassFile(var1, var2);
            if (var7 != null) {
               return var7;
            }
         }

         return null;
      }

      @Override
      URL getResource(String var1) {
         for (ClassPath.JrtModule var5 : this.modules) {
            URL var6 = var5.getResource(var1);
            if (var6 != null) {
               return var6;
            }
         }

         return null;
      }

      @Override
      InputStream getResourceAsStream(String var1) {
         for (ClassPath.JrtModule var5 : this.modules) {
            InputStream var6 = var5.getResourceAsStream(var1);
            if (var6 != null) {
               return var6;
            }
         }

         return null;
      }

      @Override
      public String toString() {
         return Arrays.toString(this.modules);
      }
   }

   private static class Module extends ClassPath.AbstractZip {
      Module(ZipFile var1) {
         super(var1);
      }

      @Override
      protected String toEntryName(String var1, String var2) {
         return "classes/" + ClassPath.packageToFolder(var1) + var2;
      }
   }
}
