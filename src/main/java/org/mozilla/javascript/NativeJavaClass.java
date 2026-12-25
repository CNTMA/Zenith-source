package org.mozilla.javascript;

import java.lang.reflect.Array;
import java.lang.reflect.Modifier;
import java.util.Map;

public class NativeJavaClass extends NativeJavaObject implements Function {
   private static final long serialVersionUID = -6460763940409461664L;
   static final String javaClassPropertyName = "__javaObject__";
   private Map<String, FieldAndMethods> staticFieldAndMethods;

   public NativeJavaClass() {
   }

   public NativeJavaClass(Scriptable var1, Class<?> var2) {
      this(var1, var2, false);
   }

   public NativeJavaClass(Scriptable var1, Class<?> var2, boolean var3) {
      super(var1, var2, null, var3);
   }

   @Override
   protected void initMembers() {
      Class var1 = (Class)this.javaObject;
      this.members = JavaMembers.lookupClass(this.parent, var1, var1, this.isAdapter);
      this.staticFieldAndMethods = this.members.getFieldAndMethodsObjects(this, var1, true);
   }

   @Override
   public String getClassName() {
      return "JavaClass";
   }

   @Override
   public boolean has(String var1, Scriptable var2) {
      return this.members.has(var1, true) || "__javaObject__".equals(var1);
   }

   @Override
   public Object get(String var1, Scriptable var2) {
      if (var1.equals("prototype")) {
         return null;
      }

      if (this.staticFieldAndMethods != null) {
         Object var3 = this.staticFieldAndMethods.get(var1);
         if (var3 != null) {
            return var3;
         }
      }

      if (this.members.has(var1, true)) {
         return this.members.get(this, var1, this.javaObject, true);
      } else {
         Context var8 = Context.getContext();
         Scriptable var4 = ScriptableObject.getTopLevelScope(var2);
         WrapFactory var5 = var8.getWrapFactory();
         if ("__javaObject__".equals(var1)) {
            return var5.wrap(var8, var4, this.javaObject, ScriptRuntime.ClassClass);
         } else {
            Class var6 = findNestedClass(this.getClassObject(), var1);
            if (var6 != null) {
               Scriptable var7 = var5.wrapJavaClass(var8, var4, var6);
               var7.setParentScope(this);
               return var7;
            } else {
               throw this.members.reportMemberNotFound(var1);
            }
         }
      }
   }

   @Override
   public void put(String var1, Scriptable var2, Object var3) {
      this.members.put(this, var1, this.javaObject, var3, true);
   }

   @Override
   public Object[] getIds() {
      return this.members.getIds(true);
   }

   public Class<?> getClassObject() {
      return (Class<?>)super.unwrap();
   }

   @Override
   public Object getDefaultValue(Class<?> var1) {
      if (var1 == null || var1 == ScriptRuntime.StringClass) {
         return this.toString();
      } else if (var1 == ScriptRuntime.BooleanClass) {
         return Boolean.TRUE;
      } else {
         return var1 == ScriptRuntime.NumberClass ? ScriptRuntime.NaNobj : this;
      }
   }

   @Override
   public Object call(Context var1, Scriptable var2, Scriptable var3, Object[] var4) {
      if (var4.length == 1 && var4[0] instanceof Scriptable) {
         Class var5 = this.getClassObject();
         Scriptable var6 = (Scriptable)var4[0];

         do {
            if (var6 instanceof Wrapper) {
               Object var7 = ((Wrapper)var6).unwrap();
               if (var5.isInstance(var7)) {
                  return var6;
               }
            }

            var6 = var6.getPrototype();
         } while (var6 != null);
      }

      return this.construct(var1, var2, var4);
   }

   @Override
   public Scriptable construct(Context var1, Scriptable var2, Object[] var3) {
      Class var4 = this.getClassObject();
      int var5 = var4.getModifiers();
      if (!Modifier.isInterface(var5) && !Modifier.isAbstract(var5)) {
         NativeJavaMethod var12 = this.members.ctors;
         int var13 = var12.findCachedFunction(var1, var3);
         if (var13 < 0) {
            String var15 = NativeJavaMethod.scriptSignature(var3);
            throw Context.reportRuntimeErrorById("msg.no.java.ctor", var4.getName(), var15);
         } else {
            return constructSpecific(var1, var2, var3, var12.methods[var13]);
         }
      } else {
         if (var3.length == 0) {
            throw Context.reportRuntimeErrorById("msg.adapter.zero.args");
         }

         Scriptable var6 = ScriptableObject.getTopLevelScope(this);
         String var7 = "";

         try {
            if ("Dalvik".equals(System.getProperty("java.vm.name")) && var4.isInterface()) {
               Object var14 = createInterfaceAdapter(var4, ScriptableObject.ensureScriptableObject(var3[0]));
               return var1.getWrapFactory().wrapAsJavaObject(var1, var2, var14, null);
            }

            Object var8 = var6.get("JavaAdapter", var6);
            if (var8 != NOT_FOUND) {
               Function var16 = (Function)var8;
               Object[] var10 = new Object[]{this, var3[0]};
               return var16.construct(var1, var6, var10);
            }
         } catch (Exception var11) {
            String var9 = var11.getMessage();
            if (var9 != null) {
               var7 = var9;
            }
         }

         throw Context.reportRuntimeErrorById("msg.cant.instantiate", var7, var4.getName());
      }
   }

   static Scriptable constructSpecific(Context var0, Scriptable var1, Object[] var2, MemberBox var3) {
      Object var4 = constructInternal(var2, var3);
      Scriptable var5 = ScriptableObject.getTopLevelScope(var1);
      return var0.getWrapFactory().wrapNewObject(var0, var5, var4);
   }

   static Object constructInternal(Object[] var0, MemberBox var1) {
      Class[] var2 = var1.argTypes;
      if (var1.vararg) {
         Object[] var3 = new Object[var2.length];

         for (int var4 = 0; var4 < var2.length - 1; var4++) {
            var3[var4] = Context.jsToJava(var0[var4], var2[var4]);
         }

         Object var9;
         if (var0.length != var2.length
            || var0[var0.length - 1] != null && !(var0[var0.length - 1] instanceof NativeArray) && !(var0[var0.length - 1] instanceof NativeJavaArray)) {
            Class var5 = var2[var2.length - 1].getComponentType();
            var9 = Array.newInstance(var5, var0.length - var2.length + 1);

            for (int var6 = 0; var6 < Array.getLength(var9); var6++) {
               Object var7 = Context.jsToJava(var0[var2.length - 1 + var6], var5);
               Array.set(var9, var6, var7);
            }
         } else {
            var9 = Context.jsToJava(var0[var0.length - 1], var2[var2.length - 1]);
         }

         var3[var2.length - 1] = var9;
         var0 = var3;
      } else {
         Object[] var8 = var0;

         for (int var10 = 0; var10 < var0.length; var10++) {
            Object var11 = var0[var10];
            Object var12 = Context.jsToJava(var11, var2[var10]);
            if (var12 != var11) {
               if (var0 == var8) {
                  var0 = (Object[])var8.clone();
               }

               var0[var10] = var12;
            }
         }
      }

      return var1.newInstance(var0);
   }

   @Override
   public String toString() {
      return "[JavaClass " + this.getClassObject().getName() + "]";
   }

   @Override
   public boolean hasInstance(Scriptable var1) {
      if (var1 instanceof Wrapper && !(var1 instanceof NativeJavaClass)) {
         Object var2 = ((Wrapper)var1).unwrap();
         return this.getClassObject().isInstance(var2);
      } else {
         return false;
      }
   }

   private static Class<?> findNestedClass(Class<?> var0, String var1) {
      String var2 = var0.getName() + '$' + var1;
      ClassLoader var3 = var0.getClassLoader();
      return var3 == null ? Kit.classOrNull(var2) : Kit.classOrNull(var3, var2);
   }

   @Override
   public boolean equals(Object var1) {
      return super.equals(var1);
   }

   @Override
   public int hashCode() {
      return super.hashCode();
   }
}
