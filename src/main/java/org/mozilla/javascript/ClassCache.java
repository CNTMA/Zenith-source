package org.mozilla.javascript;

import java.io.Serializable;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

public class ClassCache implements Serializable {
   private static final long serialVersionUID = -8866246036237312215L;
   private static final Object AKEY = "ClassCache";
   private volatile boolean cachingIsEnabled = true;
   private transient Map<ClassCache.CacheKey, JavaMembers> classTable;
   private transient Map<JavaAdapter.JavaAdapterSignature, Class<?>> classAdapterCache;
   private transient Map<Class<?>, Object> interfaceAdapterCache;
   private int generatedClassSerial;
   private Scriptable associatedScope;

   public static ClassCache get(Scriptable var0) {
      ClassCache var1 = (ClassCache)ScriptableObject.getTopScopeValue(var0, AKEY);
      if (var1 == null) {
         throw new RuntimeException("Can't find top level scope for ClassCache.get");
      } else {
         return var1;
      }
   }

   public boolean associate(ScriptableObject var1) {
      if (var1.getParentScope() != null) {
         throw new IllegalArgumentException();
      } else if (this == var1.associateValue(AKEY, this)) {
         this.associatedScope = var1;
         return true;
      } else {
         return false;
      }
   }

   public synchronized void clearCaches() {
      this.classTable = null;
      this.classAdapterCache = null;
      this.interfaceAdapterCache = null;
   }

   public final boolean isCachingEnabled() {
      return this.cachingIsEnabled;
   }

   public synchronized void setCachingEnabled(boolean var1) {
      if (var1 != this.cachingIsEnabled) {
         if (!var1) {
            this.clearCaches();
         }

         this.cachingIsEnabled = var1;
      }
   }

   Map<ClassCache.CacheKey, JavaMembers> getClassCacheMap() {
      if (this.classTable == null) {
         this.classTable = new ConcurrentHashMap<>(16, 0.75F, 1);
      }

      return this.classTable;
   }

   Map<JavaAdapter.JavaAdapterSignature, Class<?>> getInterfaceAdapterCacheMap() {
      if (this.classAdapterCache == null) {
         this.classAdapterCache = new ConcurrentHashMap<>(16, 0.75F, 1);
      }

      return this.classAdapterCache;
   }

   @Deprecated
   public boolean isInvokerOptimizationEnabled() {
      return false;
   }

   @Deprecated
   public synchronized void setInvokerOptimizationEnabled(boolean var1) {
   }

   public final synchronized int newClassSerialNumber() {
      return ++this.generatedClassSerial;
   }

   Object getInterfaceAdapter(Class<?> var1) {
      return this.interfaceAdapterCache == null ? null : this.interfaceAdapterCache.get(var1);
   }

   synchronized void cacheInterfaceAdapter(Class<?> var1, Object var2) {
      if (this.cachingIsEnabled) {
         if (this.interfaceAdapterCache == null) {
            this.interfaceAdapterCache = new ConcurrentHashMap<>(16, 0.75F, 1);
         }

         this.interfaceAdapterCache.put(var1, var2);
      }
   }

   Scriptable getAssociatedScope() {
      return this.associatedScope;
   }

   static class CacheKey {
      final Class<?> cls;
      final Object sec;

      public CacheKey(Class<?> var1, Object var2) {
         this.cls = var1;
         this.sec = var2;
      }

      @Override
      public int hashCode() {
         int var1 = this.cls.hashCode();
         if (this.sec != null) {
            var1 = this.sec.hashCode() * 31;
         }

         return var1;
      }

      @Override
      public boolean equals(Object var1) {
         return var1 instanceof ClassCache.CacheKey
            && Objects.equals(this.cls, ((ClassCache.CacheKey)var1).cls)
            && Objects.equals(this.sec, ((ClassCache.CacheKey)var1).sec);
      }
   }
}
