package org.mozilla.javascript;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashSet;

public class InterfaceAdapter {
   private final Object proxyHelper;

   static Object create(Context var0, Class<?> var1, ScriptableObject var2) {
      if (!var1.isInterface()) {
         throw new IllegalArgumentException();
      }

      Scriptable var3 = ScriptRuntime.getTopCallScope(var0);
      ClassCache var4 = ClassCache.get(var3);
      InterfaceAdapter var5 = (InterfaceAdapter)var4.getInterfaceAdapter(var1);
      ContextFactory var6 = var0.getFactory();
      if (var5 == null) {
         if (var2 instanceof Callable) {
            Method[] var7 = var1.getMethods();
            HashSet var8 = new HashSet();
            HashSet var9 = new HashSet();

            for (Method var13 : var7) {
               if (isFunctionalMethodCandidate(var13)) {
                  var8.add(var13.getName());
                  if (var8.size() > 1) {
                     break;
                  }
               } else {
                  var9.add(var13.getName());
               }
            }

            boolean var14 = var8.size() == 1 || var8.isEmpty() && var9.size() == 1;
            if (!var14) {
               if (var8.isEmpty() && var9.isEmpty()) {
                  throw Context.reportRuntimeErrorById("msg.no.empty.interface.conversion", var1.getName());
               }

               throw Context.reportRuntimeErrorById("msg.no.function.interface.conversion", var1.getName());
            }
         }

         var5 = new InterfaceAdapter(var6, var1);
         var4.cacheInterfaceAdapter(var1, var5);
      }

      return VMBridge.instance.newInterfaceProxy(var5.proxyHelper, var6, var5, var2, var3);
   }

   private static boolean isFunctionalMethodCandidate(Method var0) {
      return !var0.getName().equals("equals") && !var0.getName().equals("hashCode") && !var0.getName().equals("toString")
         ? Modifier.isAbstract(var0.getModifiers())
         : false;
   }

   private InterfaceAdapter(ContextFactory var1, Class<?> var2) {
      this.proxyHelper = VMBridge.instance.getInterfaceProxyHelper(var1, new Class[]{var2});
   }

   public Object invoke(ContextFactory var1, Object var2, Scriptable var3, Object var4, Method var5, Object[] var6) {
      return var1.call(var6x -> this.invokeImpl(var6x, var2, var3, var4, var5, var6));
   }

   Object invokeImpl(Context var1, Object var2, Scriptable var3, Object var4, Method var5, Object[] var6) {
      Callable var7;
      if (var2 instanceof Callable) {
         var7 = (Callable)var2;
      } else {
         Scriptable var8 = (Scriptable)var2;
         String var9 = var5.getName();
         Object var10 = ScriptableObject.getProperty(var8, var9);
         if (var10 == Scriptable.NOT_FOUND) {
            Context.reportWarning(ScriptRuntime.getMessageById("msg.undefined.function.interface", var9));
            Class var19 = var5.getReturnType();
            if (var19 == void.class) {
               return null;
            }

            return Context.jsToJava(null, var19);
         }

         if (!(var10 instanceof Callable)) {
            throw Context.reportRuntimeErrorById("msg.not.function.interface", var9);
         }

         var7 = (Callable)var10;
      }

      WrapFactory var12 = var1.getWrapFactory();
      if (var6 == null) {
         var6 = ScriptRuntime.emptyArgs;
      } else {
         int var13 = 0;

         for (int var15 = var6.length; var13 != var15; var13++) {
            Object var11 = var6[var13];
            if (!(var11 instanceof String) && !(var11 instanceof Number) && !(var11 instanceof Boolean)) {
               var6[var13] = var12.wrap(var1, var3, var11, null);
            }
         }
      }

      Scriptable var14 = var12.wrapAsJavaObject(var1, var3, var4, null);
      Object var16 = var7.call(var1, var3, var14, var6);
      Class var18 = var5.getReturnType();
      if (var18 == void.class) {
         var16 = null;
      } else {
         var16 = Context.jsToJava(var16, var18);
      }

      return var16;
   }
}
