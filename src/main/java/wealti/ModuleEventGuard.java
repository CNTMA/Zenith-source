package wealti;

import java.lang.reflect.Field;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public final class ModuleEventGuard {
   private static final Set<String> SEEN = ConcurrentHashMap.newKeySet();
   private static final Set<String> REPORTED = ConcurrentHashMap.newKeySet();
   private static final ClassValue<Optional<Field>> FLAGS = new ClassValue<Optional<Field>>() {
      protected Optional<Field> computeValue(Class<?> var1) {
         for (Class var2 = var1; var2 != null; var2 = var2.getSuperclass()) {
            if (var2.getName().equals("org.zenith.Module")) {
               try {
                  Field var3 = var2.getDeclaredField("enabled");
                  var3.setAccessible(true);
                  return Optional.of(var3);
               } catch (ReflectiveOperationException var4) {
                  throw new IllegalStateException("Module state is unavailable", var4);
               }
            }
         }

         return Optional.empty();
      }
   };

   public static boolean allowSource(Object var0) {
      if (var0 == null) {
         return true;
      }

      if (SEEN.add(var0.getClass().getName())) {
         System.out.println("[WealtiTrace] source=" + var0.getClass().getName());
         if (var0.getClass().getName().contains("AutoZamok") || var0.getClass().getName().contains("AutoCraft")) {
            for (String var4 : new String[]{"getName", "getId", "isEnabled", "isEnabledRaw"}) {
               try {
                  System.out.println("[WealtiTrace] " + var4 + "=" + var0.getClass().getMethod(var4).invoke(var0));
               } catch (ReflectiveOperationException var7) {
                  System.out.println("[WealtiTrace] " + var4 + " unavailable");
               }
            }
         }
      }

      Optional var8 = FLAGS.get(var0.getClass());
      if (var8.isEmpty()) {
         return true;
      }

      try {
         boolean var9 = ((Field)var8.get()).getBoolean(var0);
         if (!var9 && REPORTED.add(var0.getClass().getName())) {
            System.out.println("[Wealti] Ignored stale event subscription for disabled " + var0.getClass().getName());
         }

         return var9;
      } catch (IllegalAccessException var6) {
         throw new IllegalStateException("Cannot check module state", var6);
      }
   }

   static {
      System.out.println("[WealtiTrace] Event guard v2 loaded");
   }
}
