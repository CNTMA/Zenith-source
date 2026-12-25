package de.maxhenkel.nativeutils;

import java.io.IOException;

public class NativeInitializer {
   private static boolean loaded;
   private static Exception error;

   public static void load(String var0) throws UnknownPlatformException, IOException {
      if (loaded) {
         if (error != null) {
            if (error instanceof IOException) {
               throw new IOException(error.getMessage());
            } else if (error instanceof UnknownPlatformException) {
               throw new UnknownPlatformException(error.getMessage());
            } else {
               throw new RuntimeException(error.getMessage());
            }
         }
      } else {
         try {
            LibraryLoader.load(var0);
            loaded = true;
         } catch (UnknownPlatformException | IOException var2) {
            error = var2;
            throw var2;
         }
      }
   }

   public static boolean isLoaded() {
      return loaded && error == null;
   }
}
