package org.mozilla.javascript;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.security.AccessControlContext;
import java.security.AllPermission;
import java.security.Permission;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

class JavaMembers {
   private static final boolean STRICT_REFLECTIVE_ACCESS = isModularJava();
   private static final Permission allPermission = new AllPermission();
   private Class<?> cl;
   private Map<String, Object> members;
   private Map<String, FieldAndMethods> fieldAndMethods;
   private Map<String, Object> staticMembers;
   private Map<String, FieldAndMethods> staticFieldAndMethods;
   NativeJavaMethod ctors;

   JavaMembers(Scriptable var1, Class<?> var2) {
      this(var1, var2, false);
   }

   JavaMembers(Scriptable var1, Class<?> var2, boolean var3) {
      try (Context var4 = ContextFactory.getGlobal().enterContext()) {
         ClassShutter var6 = var4.getClassShutter();
         if (var6 != null && !var6.visibleToScripts(var2.getName())) {
            throw Context.reportRuntimeErrorById("msg.access.prohibited", var2.getName());
         }

         this.members = new HashMap<>();
         this.staticMembers = new HashMap<>();
         this.cl = var2;
         boolean var7 = var4.hasFeature(13);
         this.reflect(var4, var1, var3, var7);
      }
   }

   private static boolean isModularJava() {
      try {
         Class.class.getMethod("getModule");
         return true;
      } catch (NoSuchMethodException var1) {
         return false;
      }
   }

   boolean has(String var1, boolean var2) {
      Map var3 = var2 ? this.staticMembers : this.members;
      Object var4 = var3.get(var1);
      return var4 != null ? true : this.findExplicitFunction(var1, var2) != null;
   }

   Object get(Scriptable var1, String var2, Object var3, boolean var4) {
      Map var5 = var4 ? this.staticMembers : this.members;
      Object var6 = var5.get(var2);
      if (!var4 && var6 == null) {
         var6 = this.staticMembers.get(var2);
      }

      if (var6 == null) {
         var6 = this.getExplicitFunction(var1, var2, var3, var4);
         if (var6 == null) {
            return Scriptable.NOT_FOUND;
         }
      }

      if (var6 instanceof Scriptable) {
         return var6;
      }

      Context var7 = Context.getContext();

      Object var8;
      Class var9;
      try {
         if (var6 instanceof BeanProperty) {
            BeanProperty var10 = (BeanProperty)var6;
            if (var10.getter == null) {
               return Scriptable.NOT_FOUND;
            }

            var8 = var10.getter.invoke(var3, Context.emptyArgs);
            var9 = var10.getter.method().getReturnType();
         } else {
            Field var13 = (Field)var6;
            var8 = var13.get(var4 ? null : var3);
            var9 = var13.getType();
         }
      } catch (Exception var11) {
         throw Context.throwAsScriptRuntimeEx(var11);
      }

      var1 = ScriptableObject.getTopLevelScope(var1);
      return var7.getWrapFactory().wrap(var7, var1, var8, var9);
   }

   void put(Scriptable var1, String var2, Object var3, Object var4, boolean var5) {
      Map var6 = var5 ? this.staticMembers : this.members;
      Object var7 = var6.get(var2);
      if (!var5 && var7 == null) {
         var7 = this.staticMembers.get(var2);
      }

      if (var7 == null) {
         throw this.reportMemberNotFound(var2);
      }

      if (var7 instanceof FieldAndMethods) {
         FieldAndMethods var8 = (FieldAndMethods)var6.get(var2);
         var7 = var8.field;
      }

      if (var7 instanceof BeanProperty) {
         BeanProperty var15 = (BeanProperty)var7;
         if (var15.setter == null) {
            throw this.reportMemberNotFound(var2);
         }

         if (var15.setters != null && var4 != null) {
            Object[] var18 = new Object[]{var4};
            var15.setters.call(Context.getContext(), ScriptableObject.getTopLevelScope(var1), var1, var18);
         } else {
            Class var9 = var15.setter.argTypes[0];
            Object[] var10 = new Object[]{Context.jsToJava(var4, var9)};

            try {
               var15.setter.invoke(var3, var10);
            } catch (Exception var12) {
               throw Context.throwAsScriptRuntimeEx(var12);
            }
         }
      } else {
         if (!(var7 instanceof Field)) {
            String var17 = var7 == null ? "msg.java.internal.private" : "msg.java.method.assign";
            throw Context.reportRuntimeErrorById(var17, var2);
         }

         Field var16 = (Field)var7;
         Object var19 = Context.jsToJava(var4, var16.getType());

         try {
            var16.set(var3, var19);
         } catch (IllegalAccessException var13) {
            if ((var16.getModifiers() & 16) != 0) {
               return;
            }

            throw Context.throwAsScriptRuntimeEx(var13);
         } catch (IllegalArgumentException var14) {
            throw Context.reportRuntimeErrorById("msg.java.internal.field.type", var4.getClass().getName(), var16, var3.getClass().getName());
         }
      }
   }

   Object[] getIds(boolean var1) {
      Map var2 = var1 ? this.staticMembers : this.members;
      return var2.keySet().toArray(new Object[0]);
   }

   static String javaSignature(Class<?> var0) {
      if (!var0.isArray()) {
         return var0.getName();
      }

      int var1 = 0;

      do {
         var1++;
         var0 = var0.getComponentType();
      } while (var0.isArray());

      String var2 = var0.getName();
      String var3 = "[]";
      if (var1 == 1) {
         return var2.concat(var3);
      }

      int var4 = var2.length() + var1 * var3.length();
      StringBuilder var5 = new StringBuilder(var4);
      var5.append(var2);

      while (var1 != 0) {
         var1--;
         var5.append(var3);
      }

      return var5.toString();
   }

   static String liveConnectSignature(Class<?>[] var0) {
      int var1 = var0.length;
      if (var1 == 0) {
         return "()";
      }

      StringBuilder var2 = new StringBuilder();
      var2.append('(');

      for (int var3 = 0; var3 != var1; var3++) {
         if (var3 != 0) {
            var2.append(',');
         }

         var2.append(javaSignature(var0[var3]));
      }

      var2.append(')');
      return var2.toString();
   }

   private MemberBox findExplicitFunction(String var1, boolean var2) {
      int var3 = var1.indexOf(40);
      if (var3 < 0) {
         return null;
      }

      Map var4 = var2 ? this.staticMembers : this.members;
      MemberBox[] var5 = null;
      boolean var6 = var2 && var3 == 0;
      if (var6) {
         var5 = this.ctors.methods;
      } else {
         String var7 = var1.substring(0, var3);
         Object var8 = var4.get(var7);
         if (!var2 && var8 == null) {
            var8 = this.staticMembers.get(var7);
         }

         if (var8 instanceof NativeJavaMethod) {
            NativeJavaMethod var9 = (NativeJavaMethod)var8;
            var5 = var9.methods;
         }
      }

      if (var5 != null) {
         for (MemberBox var10 : var5) {
            Class[] var11 = var10.argTypes;
            String var12 = liveConnectSignature(var11);
            if (var3 + var12.length() == var1.length() && var1.regionMatches(var3, var12, 0, var12.length())) {
               return var10;
            }
         }
      }

      return null;
   }

   private Object getExplicitFunction(Scriptable var1, String var2, Object var3, boolean var4) {
      Map var5 = var4 ? this.staticMembers : this.members;
      Object var6 = null;
      MemberBox var7 = this.findExplicitFunction(var2, var4);
      if (var7 != null) {
         Scriptable var8 = ScriptableObject.getFunctionPrototype(var1);
         if (var7.isCtor()) {
            NativeJavaConstructor var9 = new NativeJavaConstructor(var7);
            var9.setPrototype(var8);
            var6 = var9;
            var5.put(var2, var9);
         } else {
            String var11 = var7.getName();
            var6 = var5.get(var11);
            if (var6 instanceof NativeJavaMethod && ((NativeJavaMethod)var6).methods.length > 1) {
               NativeJavaMethod var10 = new NativeJavaMethod(var7, var2);
               var10.setPrototype(var8);
               var5.put(var2, var10);
               var6 = var10;
            }
         }
      }

      return var6;
   }

   private Method[] discoverAccessibleMethods(Class<?> var1, boolean var2, boolean var3) {
      HashMap var4 = new HashMap();
      this.discoverAccessibleMethods(var1, var4, var2, var3);
      return var4.values().toArray(new Method[0]);
   }

   private void discoverAccessibleMethods(Class<?> var1, Map<JavaMembers.MethodSignature, Method> var2, boolean var3, boolean var4) {
      if (Modifier.isPublic(var1.getModifiers()) || var4) {
         try {
            if (!var3 && !var4) {
               this.discoverPublicMethods(var1, var2);
            } else {
               while (var1 != null) {
                  try {
                     Method[] var14 = var1.getDeclaredMethods();

                     for (Method var26 : var14) {
                        int var28 = var26.getModifiers();
                        if (Modifier.isPublic(var28) || Modifier.isProtected(var28) || var4) {
                           JavaMembers.MethodSignature var30 = new JavaMembers.MethodSignature(var26);
                           if (!var2.containsKey(var30)) {
                              if (var4 && !var26.isAccessible()) {
                                 var26.setAccessible(true);
                              }

                              var2.put(var30, var26);
                           }
                        }
                     }

                     Class[] var18 = var1.getInterfaces();

                     for (Class var29 : var18) {
                        this.discoverAccessibleMethods(var29, var2, var3, var4);
                     }

                     var1 = var1.getSuperclass();
                  } catch (SecurityException var12) {
                     Method[] var16 = var1.getMethods();

                     for (Method var10 : var16) {
                        JavaMembers.MethodSignature var11 = new JavaMembers.MethodSignature(var10);
                        if (!var2.containsKey(var11)) {
                           var2.put(var11, var10);
                        }
                     }
                     break;
                  }
               }
            }

            return;
         } catch (SecurityException var13) {
            Context.reportWarning(
               "Could not discover accessible methods of class " + var1.getName() + " due to lack of privileges, attemping superclasses/interfaces."
            );
         }
      }

      Class[] var5 = var1.getInterfaces();

      for (Class var9 : var5) {
         this.discoverAccessibleMethods(var9, var2, var3, var4);
      }

      Class var15 = var1.getSuperclass();
      if (var15 != null) {
         this.discoverAccessibleMethods(var15, var2, var3, var4);
      }
   }

   void discoverPublicMethods(Class<?> var1, Map<JavaMembers.MethodSignature, Method> var2) {
      Method[] var3 = var1.getMethods();

      for (Method var7 : var3) {
         registerMethod(var2, var7);
      }
   }

   static void registerMethod(Map<JavaMembers.MethodSignature, Method> var0, Method var1) {
      JavaMembers.MethodSignature var2 = new JavaMembers.MethodSignature(var1);
      if (!var0.containsKey(var2)) {
         var0.put(var2, var1);
      }
   }

   private void reflect(Context var1, Scriptable var2, boolean var3, boolean var4) {
      Method[] var5 = this.discoverAccessibleMethods(this.cl, var3, var4);

      for (Method var9 : var5) {
         int var10 = var9.getModifiers();
         boolean var11 = Modifier.isStatic(var10);
         Map var12 = var11 ? this.staticMembers : this.members;
         String var13 = var9.getName();
         Object var14 = var12.get(var13);
         if (var14 == null) {
            var12.put(var13, var9);
         } else {
            ObjArray var15;
            if (var14 instanceof ObjArray) {
               var15 = (ObjArray)var14;
            } else {
               if (!(var14 instanceof Method)) {
                  Kit.codeBug();
               }

               var15 = new ObjArray();
               var15.add(var14);
               var12.put(var13, var15);
            }

            var15.add(var9);
         }
      }

      for (int var28 = 0; var28 != 2; var28++) {
         boolean var30 = var28 == 0;
         Map var34 = var30 ? this.staticMembers : this.members;

         for (Entry var42 : var34.entrySet()) {
            Object var48 = var42.getValue();
            MemberBox[] var45;
            if (var48 instanceof Method) {
               var45 = new MemberBox[]{new MemberBox((Method)var48)};
            } else {
               ObjArray var51 = (ObjArray)var48;
               int var55 = var51.size();
               if (var55 < 2) {
                  Kit.codeBug();
               }

               var45 = new MemberBox[var55];

               for (int var58 = 0; var58 != var55; var58++) {
                  Method var16 = (Method)var51.get(var58);
                  var45[var58] = new MemberBox(var16);
               }
            }

            NativeJavaMethod var52 = new NativeJavaMethod(var45);
            if (var2 != null) {
               ScriptRuntime.setFunctionProtoAndParent(var52, var1, var2, false);
            }

            var34.put(var42.getKey(), var52);
         }
      }

      Field[] var29 = this.getAccessibleFields(var3, var4);

      for (Field var43 : var29) {
         String var46 = var43.getName();
         int var49 = var43.getModifiers();

         try {
            boolean var53 = Modifier.isStatic(var49);
            Map var56 = var53 ? this.staticMembers : this.members;
            Object var59 = var56.get(var46);
            if (var59 == null) {
               var56.put(var46, var43);
            } else if (var59 instanceof NativeJavaMethod) {
               NativeJavaMethod var61 = (NativeJavaMethod)var59;
               FieldAndMethods var17 = new FieldAndMethods(var2, var61.methods, var43);
               Map var18 = var53 ? this.staticFieldAndMethods : this.fieldAndMethods;
               if (var18 == null) {
                  var18 = new HashMap();
                  if (var53) {
                     this.staticFieldAndMethods = var18;
                  } else {
                     this.fieldAndMethods = var18;
                  }
               }

               var18.put(var46, var17);
               var56.put(var46, var17);
            } else if (var59 instanceof Field) {
               Field var62 = (Field)var59;
               if (var62.getDeclaringClass().isAssignableFrom(var43.getDeclaringClass())) {
                  var56.put(var46, var43);
               }
            } else {
               Kit.codeBug();
            }
         } catch (SecurityException var27) {
            Context.reportWarning("Could not access field " + var46 + " of class " + this.cl.getName() + " due to lack of privileges.");
         }
      }

      for (int var32 = 0; var32 != 2; var32++) {
         boolean var36 = var32 == 0;
         Map var40 = var36 ? this.staticMembers : this.members;
         HashMap var44 = new HashMap();

         for (String var50 : var40.keySet()) {
            boolean var54 = var50.startsWith("get");
            boolean var57 = var50.startsWith("set");
            boolean var60 = var50.startsWith("is");
            if (var54 || var60 || var57) {
               String var63 = var50.substring(var60 ? 2 : 3);
               if (var63.length() != 0) {
                  String var64 = var63;
                  char var65 = var63.charAt(0);
                  if (Character.isUpperCase(var65)) {
                     if (var63.length() == 1) {
                        var64 = var63.toLowerCase();
                     } else {
                        char var19 = var63.charAt(1);
                        if (!Character.isUpperCase(var19)) {
                           var64 = Character.toLowerCase(var65) + var63.substring(1);
                        }
                     }
                  }

                  if (!var44.containsKey(var64)) {
                     Object var66 = var40.get(var64);
                     if (var66 == null || var4 && var66 instanceof Member && Modifier.isPrivate(((Member)var66).getModifiers())) {
                        MemberBox var20 = null;
                        var20 = findGetter(var36, var40, "get", var63);
                        if (var20 == null) {
                           var20 = findGetter(var36, var40, "is", var63);
                        }

                        MemberBox var21 = null;
                        NativeJavaMethod var22 = null;
                        String var23 = "set".concat(var63);
                        if (var40.containsKey(var23)) {
                           Object var24 = var40.get(var23);
                           if (var24 instanceof NativeJavaMethod) {
                              NativeJavaMethod var25 = (NativeJavaMethod)var24;
                              if (var20 != null) {
                                 Class var26 = var20.method().getReturnType();
                                 var21 = extractSetMethod(var26, var25.methods, var36);
                              } else {
                                 var21 = extractSetMethod(var25.methods, var36);
                              }

                              if (var25.methods.length > 1) {
                                 var22 = var25;
                              }
                           }
                        }

                        BeanProperty var68 = new BeanProperty(var20, var21, var22);
                        var44.put(var64, var68);
                     }
                  }
               }
            }
         }

         var40.putAll(var44);
      }

      Constructor[] var33 = this.getAccessibleConstructors(var4);
      MemberBox[] var37 = new MemberBox[var33.length];

      for (int var41 = 0; var41 != var33.length; var41++) {
         var37[var41] = new MemberBox(var33[var41]);
      }

      this.ctors = new NativeJavaMethod(var37, this.cl.getSimpleName());
   }

   private Constructor<?>[] getAccessibleConstructors(boolean var1) {
      if (var1 && this.cl != ScriptRuntime.ClassClass) {
         try {
            Constructor[] var2 = this.cl.getDeclaredConstructors();
            AccessibleObject.setAccessible(var2, true);
            return var2;
         } catch (SecurityException var3) {
            Context.reportWarning("Could not access constructor  of class " + this.cl.getName() + " due to lack of privileges.");
         }
      }

      return this.cl.getConstructors();
   }

   private Field[] getAccessibleFields(boolean var1, boolean var2) {
      if (var2 || var1) {
         try {
            ArrayList var3 = new ArrayList();

            for (Class var4 = this.cl; var4 != null; var4 = var4.getSuperclass()) {
               Field[] var5 = var4.getDeclaredFields();

               for (Field var9 : var5) {
                  int var10 = var9.getModifiers();
                  if (var2 || Modifier.isPublic(var10) || Modifier.isProtected(var10)) {
                     if (!var9.isAccessible()) {
                        var9.setAccessible(true);
                     }

                     var3.add(var9);
                  }
               }
            }

            return var3.toArray(new Field[0]);
         } catch (SecurityException var11) {
         }
      }

      return this.cl.getFields();
   }

   private static MemberBox findGetter(boolean var0, Map<String, Object> var1, String var2, String var3) {
      String var4 = var2.concat(var3);
      if (var1.containsKey(var4)) {
         Object var5 = var1.get(var4);
         if (var5 instanceof NativeJavaMethod) {
            NativeJavaMethod var6 = (NativeJavaMethod)var5;
            return extractGetMethod(var6.methods, var0);
         }
      }

      return null;
   }

   private static MemberBox extractGetMethod(MemberBox[] var0, boolean var1) {
      for (MemberBox var5 : var0) {
         if (var5.argTypes.length == 0 && (!var1 || var5.isStatic())) {
            Class var6 = var5.method().getReturnType();
            if (var6 != void.class) {
               return var5;
            }
            break;
         }
      }

      return null;
   }

   private static MemberBox extractSetMethod(Class<?> var0, MemberBox[] var1, boolean var2) {
      for (int var3 = 1; var3 <= 2; var3++) {
         for (MemberBox var7 : var1) {
            if (!var2 || var7.isStatic()) {
               Class[] var8 = var7.argTypes;
               if (var8.length == 1) {
                  if (var3 == 1) {
                     if (var8[0] == var0) {
                        return var7;
                     }
                  } else {
                     if (var3 != 2) {
                        Kit.codeBug();
                     }

                     if (var8[0].isAssignableFrom(var0)) {
                        return var7;
                     }
                  }
               }
            }
         }
      }

      return null;
   }

   private static MemberBox extractSetMethod(MemberBox[] var0, boolean var1) {
      for (MemberBox var5 : var0) {
         if ((!var1 || var5.isStatic()) && var5.method().getReturnType() == void.class && var5.argTypes.length == 1) {
            return var5;
         }
      }

      return null;
   }

   Map<String, FieldAndMethods> getFieldAndMethodsObjects(Scriptable var1, Object var2, boolean var3) {
      Map var4 = var3 ? this.staticFieldAndMethods : this.fieldAndMethods;
      if (var4 == null) {
         return null;
      }

      int var5 = var4.size();
      HashMap var6 = new HashMap(var5);

      for (FieldAndMethods var8 : var4.values()) {
         FieldAndMethods var9 = new FieldAndMethods(var1, var8.methods, var8.field);
         var9.javaObject = var2;
         var6.put(var8.field.getName(), var9);
      }

      return var6;
   }

   static JavaMembers lookupClass(Scriptable var0, Class<?> var1, Class<?> var2, boolean var3) {
      ClassCache var5 = ClassCache.get(var0);
      Map var6 = var5.getClassCacheMap();
      Class var7 = var1;
      Object var8 = getSecurityContext();

      while (true) {
         JavaMembers var4 = (JavaMembers)var6.get(new ClassCache.CacheKey(var7, var8));
         if (var4 != null) {
            if (var7 != var1) {
               var6.put(new ClassCache.CacheKey(var1, var8), var4);
            }

            return var4;
         }

         try {
            var4 = createJavaMembers(var5.getAssociatedScope(), var7, var3);
         } catch (SecurityException var11) {
            if (var2 != null && var2.isInterface()) {
               var7 = var2;
               var2 = null;
               continue;
            }

            Class var10 = var7.getSuperclass();
            if (var10 == null) {
               if (!var7.isInterface()) {
                  throw var11;
               }

               var10 = ScriptRuntime.ObjectClass;
            }

            var7 = var10;
            continue;
         }

         if (var5.isCachingEnabled()) {
            var6.put(new ClassCache.CacheKey(var7, var8), var4);
            if (var7 != var1) {
               var6.put(new ClassCache.CacheKey(var1, var8), var4);
            }
         }

         return var4;
      }
   }

   private static JavaMembers createJavaMembers(Scriptable var0, Class<?> var1, boolean var2) {
      return STRICT_REFLECTIVE_ACCESS ? new JavaMembers_jdk11(var0, var1, var2) : new JavaMembers(var0, var1, var2);
   }

   private static Object getSecurityContext() {
      Object var0 = null;
      SecurityManager var1 = System.getSecurityManager();
      if (var1 != null) {
         var0 = var1.getSecurityContext();
         if (var0 instanceof AccessControlContext) {
            try {
               ((AccessControlContext)var0).checkPermission(allPermission);
               return null;
            } catch (SecurityException var3) {
            }
         }
      }

      return var0;
   }

   RuntimeException reportMemberNotFound(String var1) {
      return Context.reportRuntimeErrorById("msg.java.member.not.found", this.cl.getName(), var1);
   }

   static final class MethodSignature {
      private final String name;
      private final Class<?>[] args;

      private MethodSignature(String var1, Class<?>[] var2) {
         this.name = var1;
         this.args = var2;
      }

      MethodSignature(Method var1) {
         this(var1.getName(), var1.getParameterTypes());
      }

      @Override
      public boolean equals(Object var1) {
         if (!(var1 instanceof JavaMembers.MethodSignature)) {
            return false;
         }

         JavaMembers.MethodSignature var2 = (JavaMembers.MethodSignature)var1;
         return var2.name.equals(this.name) && Arrays.equals(this.args, var2.args);
      }

      @Override
      public int hashCode() {
         return this.name.hashCode() ^ this.args.length;
      }
   }
}
