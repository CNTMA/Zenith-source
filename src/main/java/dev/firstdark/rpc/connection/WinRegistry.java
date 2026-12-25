package dev.firstdark.rpc.connection;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.prefs.Preferences;
import org.jetbrains.annotations.ApiStatus.Internal;

@Internal
class WinRegistry {
   static final int HKEY_CURRENT_USER = -2147483647;
   private static final int REG_SUCCESS = 0;
   private static final int KEY_ALL_ACCESS = 983103;
   private static final int KEY_READ = 131097;
   static final Preferences userRoot = Preferences.userRoot();
   private static final Class<? extends Preferences> userClass = (Class<? extends Preferences>)userRoot.getClass();
   private static final Method regOpenKey;
   private static final Method regCloseKey;
   private static final Method regQueryValueEx;
   private static final Method regCreateKeyEx;
   private static final Method regSetValueEx;

   private WinRegistry() {
   }

   static void createKey(String var0) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
      int[] var1 = createKey(userRoot, -2147483647, var0);
      regCloseKey.invoke(userRoot, var1[0]);
      if (var1[1] != 0) {
         throw new IllegalArgumentException("rc=" + var1[1] + "  key=" + var0);
      }
   }

   static void writeStringValue(String var0, String var1, String var2) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
      writeStringValue(userRoot, -2147483647, var0, var1, var2);
   }

   static String readString() throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
      int[] var0 = (int[])regOpenKey.invoke(userRoot, -2147483647, toCstr("Software\\\\Valve\\\\Steam"), 131097);
      if (var0[1] != 0) {
         return null;
      }

      byte[] var1 = (byte[])regQueryValueEx.invoke(userRoot, var0[0], toCstr("SteamExe"));
      regCloseKey.invoke(userRoot, var0[0]);
      return var1 != null ? new String(var1).trim() : null;
   }

   private static int[] createKey(Preferences var0, int var1, String var2) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
      return (int[])regCreateKeyEx.invoke(var0, var1, toCstr(var2));
   }

   private static void writeStringValue(Preferences var0, int var1, String var2, String var3, String var4) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
      int[] var5 = (int[])regOpenKey.invoke(var0, var1, toCstr(var2), 983103);
      regSetValueEx.invoke(var0, var5[0], toCstr(var3), toCstr(var4));
      regCloseKey.invoke(var0, var5[0]);
   }

   private static byte[] toCstr(String var0) {
      byte[] var1 = new byte[var0.length() + 1];

      for (int var2 = 0; var2 < var0.length(); var2++) {
         var1[var2] = (byte)var0.charAt(var2);
      }

      var1[var0.length()] = 0;
      return var1;
   }

   static {
      try {
         regOpenKey = userClass.getDeclaredMethod("WindowsRegOpenKey", int.class, byte[].class, int.class);
         regOpenKey.setAccessible(true);
         regCloseKey = userClass.getDeclaredMethod("WindowsRegCloseKey", int.class);
         regCloseKey.setAccessible(true);
         regQueryValueEx = userClass.getDeclaredMethod("WindowsRegQueryValueEx", int.class, byte[].class);
         regQueryValueEx.setAccessible(true);
         regCreateKeyEx = userClass.getDeclaredMethod("WindowsRegCreateKeyEx", int.class, byte[].class);
         regCreateKeyEx.setAccessible(true);
         regSetValueEx = userClass.getDeclaredMethod("WindowsRegSetValueEx", int.class, byte[].class, byte[].class);
         regSetValueEx.setAccessible(true);
      } catch (Exception var1) {
         throw new RuntimeException(var1);
      }
   }
}
