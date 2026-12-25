package org.mozilla.javascript;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;

public class Kit {
   public static Class<?> classOrNull(String var0) {
      try {
         return Class.forName(var0);
      } catch (ClassNotFoundException var2) {
      } catch (SecurityException var3) {
      } catch (LinkageError var4) {
      } catch (IllegalArgumentException var5) {
      }

      return null;
   }

   public static Class<?> classOrNull(ClassLoader var0, String var1) {
      try {
         return var0.loadClass(var1);
      } catch (ClassNotFoundException var3) {
      } catch (SecurityException var4) {
      } catch (LinkageError var5) {
      } catch (IllegalArgumentException var6) {
      }

      return null;
   }

   static Object newInstanceOrNull(Class<?> var0) {
      try {
         return var0.getDeclaredConstructor().newInstance();
      } catch (SecurityException | LinkageError | InstantiationException | IllegalAccessException | NoSuchMethodException | InvocationTargetException var2) {
         return null;
      }
   }

   static boolean testIfCanLoadRhinoClasses(ClassLoader var0) {
      Class var1 = ScriptRuntime.ContextFactoryClass;
      Class var2 = classOrNull(var0, var1.getName());
      return var2 == var1;
   }

   public static int xDigitToInt(int var0, int var1) {
      if (var0 <= 57) {
         var0 -= 48;
         if (0 > var0) {
            return -1;
         }
      } else if (var0 <= 70) {
         if (65 > var0) {
            return -1;
         }

         var0 -= 55;
      } else {
         if (var0 > 102 || 97 > var0) {
            return -1;
         }

         var0 -= 87;
      }

      return var1 << 4 | var0;
   }

   public static Object addListener(Object var0, Object var1) {
      if (var1 == null) {
         throw new IllegalArgumentException();
      }

      if (var1 instanceof Object[]) {
         throw new IllegalArgumentException();
      }

      if (var0 == null) {
         var0 = var1;
      } else if (!(var0 instanceof Object[])) {
         var0 = new Object[]{var0, var1};
      } else {
         Object[] var2 = (Object[])var0;
         int var3 = var2.length;
         if (var3 < 2) {
            throw new IllegalArgumentException();
         }

         Object[] var4 = new Object[var3 + 1];
         System.arraycopy(var2, 0, var4, 0, var3);
         var4[var3] = var1;
         var0 = var4;
      }

      return var0;
   }

   public static Object removeListener(Object var0, Object var1) {
      if (var1 == null) {
         throw new IllegalArgumentException();
      }

      if (var1 instanceof Object[]) {
         throw new IllegalArgumentException();
      }

      if (var0 == var1) {
         var0 = null;
      } else if (var0 instanceof Object[]) {
         Object[] var2 = (Object[])var0;
         int var3 = var2.length;
         if (var3 < 2) {
            throw new IllegalArgumentException();
         }

         if (var3 == 2) {
            if (var2[1] == var1) {
               var0 = var2[0];
            } else if (var2[0] == var1) {
               var0 = var2[1];
            }
         } else {
            int var4 = var3;

            do {
               if (var2[--var4] == var1) {
                  Object[] var5 = new Object[var3 - 1];
                  System.arraycopy(var2, 0, var5, 0, var4);
                  System.arraycopy(var2, var4 + 1, var5, var4, var3 - (var4 + 1));
                  var0 = var5;
                  break;
               }
            } while (var4 != 0);
         }
      }

      return var0;
   }

   public static Object getListener(Object var0, int var1) {
      if (var1 == 0) {
         if (var0 == null) {
            return null;
         } else if (!(var0 instanceof Object[])) {
            return var0;
         } else {
            Object[] var5 = (Object[])var0;
            if (var5.length < 2) {
               throw new IllegalArgumentException();
            } else {
               return var5[0];
            }
         }
      } else if (var1 == 1) {
         if (!(var0 instanceof Object[])) {
            if (var0 == null) {
               throw new IllegalArgumentException();
            } else {
               return null;
            }
         } else {
            Object[] var4 = (Object[])var0;
            return var4[1];
         }
      } else {
         Object[] var2 = (Object[])var0;
         int var3 = var2.length;
         if (var3 < 2) {
            throw new IllegalArgumentException();
         } else {
            return var1 == var3 ? null : var2[var1];
         }
      }
   }

   static Object initHash(Map<Object, Object> var0, Object var1, Object var2) {
      synchronized (var0) {
         Object var4 = var0.get(var1);
         if (var4 == null) {
            var0.put(var1, var2);
         } else {
            var2 = var4;
         }

         return var2;
      }
   }

   public static Object makeHashKeyFromPair(Object var0, Object var1) {
      if (var0 == null) {
         throw new IllegalArgumentException();
      } else if (var1 == null) {
         throw new IllegalArgumentException();
      } else {
         return new Kit.ComplexKey(var0, var1);
      }
   }

   public static String readReader(Reader var0) throws IOException {
      try (BufferedReader var1 = new BufferedReader(var0)) {
         char[] var3 = new char[1024];
         StringBuilder var4 = new StringBuilder(1024);

         int var5;
         while ((var5 = var1.read(var3, 0, 1024)) != -1) {
            var4.append(var3, 0, var5);
         }

         return var4.toString();
      }
   }

   public static byte[] readStream(InputStream var0, int var1) throws IOException {
      if (var1 <= 0) {
         throw new IllegalArgumentException("Bad initialBufferCapacity: " + var1);
      }

      byte[] var2 = new byte[var1];
      int var3 = 0;

      while (true) {
         int var4 = var0.read(var2, var3, var2.length - var3);
         if (var4 < 0) {
            if (var3 != var2.length) {
               byte[] var7 = new byte[var3];
               System.arraycopy(var2, 0, var7, 0, var3);
               var2 = var7;
            }

            return var2;
         }

         var3 += var4;
         if (var3 == var2.length) {
            int var5 = -1;
            if (var3 == var1) {
               var5 = var0.read();
               if (var5 < 0) {
                  return var2;
               }
            }

            byte[] var6 = new byte[var2.length * 2];
            System.arraycopy(var2, 0, var6, 0, var3);
            var2 = var6;
            if (var5 != -1) {
               var2[var3++] = (byte)var5;
               byte var8 = -1;
            }
         }
      }
   }

   public static RuntimeException codeBug() throws RuntimeException {
      IllegalStateException var0 = new IllegalStateException("FAILED ASSERTION");
      var0.printStackTrace(System.err);
      throw var0;
   }

   public static RuntimeException codeBug(String var0) throws RuntimeException {
      var0 = "FAILED ASSERTION: " + var0;
      IllegalStateException var1 = new IllegalStateException(var0);
      var1.printStackTrace(System.err);
      throw var1;
   }

   private static final class ComplexKey {
      private Object key1;
      private Object key2;
      private int hash;

      ComplexKey(Object var1, Object var2) {
         this.key1 = var1;
         this.key2 = var2;
      }

      @Override
      public boolean equals(Object var1) {
         if (!(var1 instanceof Kit.ComplexKey)) {
            return false;
         }

         Kit.ComplexKey var2 = (Kit.ComplexKey)var1;
         return this.key1.equals(var2.key1) && this.key2.equals(var2.key2);
      }

      @Override
      public int hashCode() {
         if (this.hash == 0) {
            this.hash = this.key1.hashCode() ^ this.key2.hashCode();
         }

         return this.hash;
      }
   }
}
