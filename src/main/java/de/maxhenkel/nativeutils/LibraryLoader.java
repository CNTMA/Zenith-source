package de.maxhenkel.nativeutils;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.annotation.Nullable;

class LibraryLoader {
   private static final String OS_NAME = System.getProperty("os.name").toLowerCase();
   private static final String OS_ARCH = System.getProperty("os.arch").toLowerCase();

   private static boolean isWindows() {
      return OS_NAME.contains("win");
   }

   private static boolean isMac() {
      return OS_NAME.contains("mac");
   }

   private static boolean isLinux() {
      return OS_NAME.contains("nux");
   }

   private static String getPlatform() throws UnknownPlatformException {
      if (isWindows()) {
         return "windows";
      } else if (isMac()) {
         return "mac";
      } else if (isLinux()) {
         return "linux";
      } else {
         throw new UnknownPlatformException(String.format("Unknown operating system: %s", OS_NAME));
      }
   }

   private static String getArchitecture() {
      switch (OS_ARCH) {
         case "i386":
         case "i486":
         case "i586":
         case "i686":
         case "x86":
         case "x86_32":
            return "x86";
         case "amd64":
         case "x86_64":
         case "x86-64":
            return "x64";
         case "aarch64":
            return "aarch64";
         default:
            return OS_ARCH;
      }
   }

   private static String getLibraryExtension() throws UnknownPlatformException {
      if (isWindows()) {
         return "dll";
      } else if (isMac()) {
         return "dylib";
      } else if (isLinux()) {
         return "so";
      } else {
         throw new UnknownPlatformException(String.format("Unknown operating system: %s", OS_NAME));
      }
   }

   private static String getLibraryName(String var0) throws UnknownPlatformException {
      return String.format("%s.%s", var0, getLibraryExtension());
   }

   private static String getNativeFolderName() throws UnknownPlatformException {
      return String.format("%s-%s", getPlatform(), getArchitecture());
   }

   private static String getResourcePath(String var0) throws UnknownPlatformException {
      return String.format("natives/%s/%s", getNativeFolderName(), getLibraryName(var0));
   }

   private static File getTempDir() {
      return new File(System.getProperty("java.io.tmpdir"));
   }

   public static void load(String var0) throws UnknownPlatformException, IOException {
      String var1 = getResourcePath(var0);
      InputStream var3 = getResource(var1);

      String var2;
      try {
         if (var3 == null) {
            throw new UnknownPlatformException(String.format("Could not find %s natives for platform %s", var0, getNativeFolderName()));
         }

         var2 = checksum(var3);
      } catch (Throwable var16) {
         if (var3 != null) {
            try {
               var3.close();
            } catch (Throwable var12) {
               var16.addSuppressed(var12);
            }
         }

         throw var16;
      }

      if (var3 != null) {
         var3.close();
      }

      File var17 = new File(getTempDir(), String.format("%s-%s", var0, var2));
      var17.mkdirs();
      File var4 = new File(var17, getLibraryName(var0));
      boolean var5;
      if (var4.exists()) {
         InputStream var7 = Files.newInputStream(var4.toPath());

         String var6;
         try {
            var6 = checksum(var7);
         } catch (Throwable var14) {
            if (var7 != null) {
               try {
                  var7.close();
               } catch (Throwable var11) {
                  var14.addSuppressed(var11);
               }
            }

            throw var14;
         }

         if (var7 != null) {
            var7.close();
         }

         if (!var6.equals(var2)) {
            Files.deleteIfExists(var4.toPath());
            var5 = true;
         } else {
            var5 = false;
         }
      } else {
         var5 = true;
      }

      if (var5) {
         InputStream var18 = getResource(var1);

         try {
            if (var18 == null) {
               throw new UnknownPlatformException(String.format("Could not find %s natives for platform %s", var0, getNativeFolderName()));
            }

            Files.copy(var18, var4.toPath(), StandardCopyOption.REPLACE_EXISTING);
         } catch (Throwable var15) {
            if (var18 != null) {
               try {
                  var18.close();
               } catch (Throwable var10) {
                  var15.addSuppressed(var10);
               }
            }

            throw var15;
         }

         if (var18 != null) {
            var18.close();
         }
      }

      try {
         System.load(var4.getAbsolutePath());
      } catch (UnsatisfiedLinkError var13) {
         throw new UnknownPlatformException(String.format("Could not load %s natives for %s", var0, getNativeFolderName()), var13);
      }
   }

   @Nullable
   private static InputStream getResource(String var0) {
      return LibraryLoader.class.getClassLoader().getResourceAsStream(var0);
   }

   private static String checksum(InputStream var0) throws IOException {
      try {
         byte[] var1 = new byte[1024];
         MessageDigest var2 = MessageDigest.getInstance("MD5");

         int var3;
         do {
            var3 = var0.read(var1);
            if (var3 > 0) {
               var2.update(var1, 0, var3);
            }
         } while (var3 != -1);

         var0.close();
         byte[] var4 = var2.digest();
         StringBuilder var5 = new StringBuilder();

         for (byte var9 : var4) {
            var5.append(String.format("%02x", var9));
         }

         return var5.toString();
      } catch (NoSuchAlgorithmException var10) {
         throw new IOException(var10);
      }
   }
}
