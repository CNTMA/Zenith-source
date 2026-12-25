package org.mozilla.javascript;

import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.security.AccessController;
import java.security.PrivilegedAction;

public final class LazilyLoadedCtor implements Serializable {
   private static final long serialVersionUID = 1L;
   private static final int STATE_BEFORE_INIT = 0;
   private static final int STATE_INITIALIZING = 1;
   private static final int STATE_WITH_VALUE = 2;
   private final ScriptableObject scope;
   private final String propertyName;
   private final String className;
   private final boolean sealed;
   private final boolean privileged;
   private Object initializedValue;
   private int state;

   public LazilyLoadedCtor(ScriptableObject var1, String var2, String var3, boolean var4) {
      this(var1, var2, var3, var4, false);
   }

   LazilyLoadedCtor(ScriptableObject var1, String var2, String var3, boolean var4, boolean var5) {
      this.scope = var1;
      this.propertyName = var2;
      this.className = var3;
      this.sealed = var4;
      this.privileged = var5;
      this.state = 0;
      var1.addLazilyInitializedValue(var2, 0, this, 2);
   }

   void init() {
      synchronized (this) {
         if (this.state == 1) {
            throw new IllegalStateException("Recursive initialization for " + this.propertyName);
         }

         if (this.state == 0) {
            this.state = 1;
            Object var2 = Scriptable.NOT_FOUND;

            try {
               var2 = this.buildValue();
            } finally {
               this.initializedValue = var2;
               this.state = 2;
            }
         }
      }
   }

   Object getValue() {
      if (this.state != 2) {
         throw new IllegalStateException(this.propertyName);
      } else {
         return this.initializedValue;
      }
   }

   private Object buildValue() {
      return this.privileged ? AccessController.doPrivileged(new PrivilegedAction<Object>() {
         @Override
         public Object run() {
            return LazilyLoadedCtor.this.buildValue0();
         }
      }) : this.buildValue0();
   }

   private Object buildValue0() {
      Class var1 = cast(Kit.classOrNull(this.className));
      if (var1 != null) {
         try {
            Object var2 = ScriptableObject.buildClassCtor(this.scope, var1, this.sealed, false);
            if (var2 != null) {
               return var2;
            }

            var2 = this.scope.get(this.propertyName, this.scope);
            if (var2 != Scriptable.NOT_FOUND) {
               return var2;
            }
         } catch (InvocationTargetException var4) {
            Throwable var3 = var4.getTargetException();
            if (var3 instanceof RuntimeException) {
               throw (RuntimeException)var3;
            }
         } catch (RhinoException var5) {
         } catch (InstantiationException var6) {
         } catch (IllegalAccessException var7) {
         } catch (SecurityException var8) {
         }
      }

      return Scriptable.NOT_FOUND;
   }

   private static Class<? extends Scriptable> cast(Class<?> var0) {
      return var0;
   }
}
