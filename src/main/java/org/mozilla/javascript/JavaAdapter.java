package org.mozilla.javascript;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.security.CodeSource;
import java.security.ProtectionDomain;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import org.mozilla.classfile.ClassFileWriter;

public final class JavaAdapter implements IdFunctionCall {
   private static final Object FTAG = "JavaAdapter";
   private static final int Id_JavaAdapter = 1;

   public static void init(Context var0, Scriptable var1, boolean var2) {
      JavaAdapter var3 = new JavaAdapter();
      IdFunctionObject var4 = new IdFunctionObject(var3, FTAG, 1, "JavaAdapter", 1, var1);
      var4.markAsConstructor(null);
      if (var2) {
         var4.sealObject();
      }

      var4.exportAsScopeProperty();
   }

   @Override
   public Object execIdCall(IdFunctionObject var1, Context var2, Scriptable var3, Scriptable var4, Object[] var5) {
      if (var1.hasTag(FTAG) && var1.methodId() == 1) {
         return js_createAdapter(var2, var3, var5);
      } else {
         throw var1.unknown();
      }
   }

   public static Object convertResult(Object var0, Class<?> var1) {
      return var0 == Undefined.instance && var1 != ScriptRuntime.ObjectClass && var1 != ScriptRuntime.StringClass ? null : Context.jsToJava(var0, var1);
   }

   public static Scriptable createAdapterWrapper(Scriptable var0, Object var1) {
      Scriptable var2 = ScriptableObject.getTopLevelScope(var0);
      NativeJavaObject var3 = new NativeJavaObject(var2, var1, null, true);
      var3.setPrototype(var0);
      return var3;
   }

   public static Object getAdapterSelf(Class<?> var0, Object var1) throws NoSuchFieldException, IllegalAccessException {
      Field var2 = var0.getDeclaredField("self");
      return var2.get(var1);
   }

   static Object js_createAdapter(Context var0, Scriptable var1, Object[] var2) {
      int var3 = var2.length;
      if (var3 == 0) {
         throw ScriptRuntime.typeErrorById("msg.adapter.zero.args");
      }

      int var4;
      for (var4 = 0; var4 < var3 - 1; var4++) {
         Object var5 = var2[var4];
         if (var5 instanceof NativeObject) {
            break;
         }

         if (!(var5 instanceof NativeJavaClass)) {
            throw ScriptRuntime.typeErrorById("msg.not.java.class.arg", String.valueOf(var4), ScriptRuntime.toString(var5));
         }
      }

      Class var19 = null;
      Class[] var6 = new Class[var4];
      int var7 = 0;

      for (int var8 = 0; var8 < var4; var8++) {
         Class var9 = ((NativeJavaClass)var2[var8]).getClassObject();
         if (!var9.isInterface()) {
            if (var19 != null) {
               throw ScriptRuntime.typeErrorById("msg.only.one.super", var19.getName(), var9.getName());
            }

            var19 = var9;
         } else {
            var6[var7++] = var9;
         }
      }

      if (var19 == null) {
         var19 = ScriptRuntime.ObjectClass;
      }

      Class[] var20 = new Class[var7];
      System.arraycopy(var6, 0, var20, 0, var7);
      Scriptable var21 = ScriptableObject.ensureScriptable(var2[var4]);
      Class var10 = getAdapterClass(var1, var19, var20, var21);
      int var12 = var3 - var4 - 1;

      try {
         Object var11;
         if (var12 > 0) {
            Object[] var13 = new Object[var12 + 2];
            var13[0] = var21;
            var13[1] = var0.getFactory();
            System.arraycopy(var2, var4 + 1, var13, 2, var12);
            NativeJavaClass var14 = new NativeJavaClass(var1, var10, true);
            NativeJavaMethod var15 = var14.members.ctors;
            int var16 = var15.findCachedFunction(var0, var13);
            if (var16 < 0) {
               String var17 = NativeJavaMethod.scriptSignature(var2);
               throw Context.reportRuntimeErrorById("msg.no.java.ctor", var10.getName(), var17);
            }

            var11 = NativeJavaClass.constructInternal(var13, var15.methods[var16]);
         } else {
            Class[] var22 = new Class[]{ScriptRuntime.ScriptableClass, ScriptRuntime.ContextFactoryClass};
            Object[] var24 = new Object[]{var21, var0.getFactory()};
            var11 = var10.getConstructor(var22).newInstance(var24);
         }

         Object var23 = getAdapterSelf(var10, var11);
         if (var23 instanceof Wrapper) {
            Object var25 = ((Wrapper)var23).unwrap();
            if (var25 instanceof Scriptable) {
               if (var25 instanceof ScriptableObject) {
                  ScriptRuntime.setObjectProtoAndParent((ScriptableObject)var25, var1);
               }

               return var25;
            }
         }

         return var23;
      } catch (Exception var18) {
         throw Context.throwAsScriptRuntimeEx(var18);
      }
   }

   public static void writeAdapterObject(Object var0, ObjectOutputStream var1) throws IOException {
      Class var2 = var0.getClass();
      var1.writeObject(var2.getSuperclass().getName());
      Class[] var3 = var2.getInterfaces();
      String[] var4 = new String[var3.length];

      for (int var5 = 0; var5 < var3.length; var5++) {
         var4[var5] = var3[var5].getName();
      }

      var1.writeObject(var4);

      try {
         Object var8 = var2.getField("delegee").get(var0);
         var1.writeObject(var8);
         return;
      } catch (IllegalAccessException var6) {
      } catch (NoSuchFieldException var7) {
      }

      throw new IOException();
   }

   public static Object readAdapterObject(Scriptable var0, ObjectInputStream var1) throws IOException, ClassNotFoundException {
      Context var3 = Context.getCurrentContext();
      ContextFactory var2;
      if (var3 != null) {
         var2 = var3.getFactory();
      } else {
         var2 = null;
      }

      Class var4 = Class.forName((String)var1.readObject());
      String[] var5 = (String[])var1.readObject();
      Class[] var6 = new Class[var5.length];

      for (int var7 = 0; var7 < var5.length; var7++) {
         var6[var7] = Class.forName(var5[var7]);
      }

      Scriptable var16 = (Scriptable)var1.readObject();
      Class var8 = getAdapterClass(var0, var4, var6, var16);
      Class[] var9 = new Class[]{ScriptRuntime.ContextFactoryClass, ScriptRuntime.ScriptableClass, ScriptRuntime.ScriptableClass};
      Object[] var10 = new Object[]{var2, var16, var0};

      try {
         return var8.getConstructor(var9).newInstance(var10);
      } catch (InstantiationException var12) {
      } catch (IllegalAccessException var13) {
      } catch (InvocationTargetException var14) {
      } catch (NoSuchMethodException var15) {
      }

      throw new ClassNotFoundException("adapter");
   }

   private static ObjToIntMap getObjectFunctionNames(Scriptable var0) {
      Object[] var1 = ScriptableObject.getPropertyIds(var0);
      ObjToIntMap var2 = new ObjToIntMap(var1.length);

      for (int var3 = 0; var3 != var1.length; var3++) {
         if (var1[var3] instanceof String) {
            String var4 = (String)var1[var3];
            Object var5 = ScriptableObject.getProperty(var0, var4);
            if (var5 instanceof Function) {
               Function var6 = (Function)var5;
               int var7 = ScriptRuntime.toInt32(ScriptableObject.getProperty(var6, "length"));
               if (var7 < 0) {
                  var7 = 0;
               }

               var2.put(var4, var7);
            }
         }
      }

      return var2;
   }

   private static Class<?> getAdapterClass(Scriptable var0, Class<?> var1, Class<?>[] var2, Scriptable var3) {
      ClassCache var4 = ClassCache.get(var0);
      Map var5 = var4.getInterfaceAdapterCacheMap();
      ObjToIntMap var6 = getObjectFunctionNames(var3);
      JavaAdapter.JavaAdapterSignature var7 = new JavaAdapter.JavaAdapterSignature(var1, var2, var6);
      Class var8 = (Class)var5.get(var7);
      if (var8 == null) {
         String var9 = "adapter" + var4.newClassSerialNumber();
         byte[] var10 = createAdapterCode(var6, var9, var1, var2, null);
         var8 = loadAdapterClass(var9, var10);
         if (var4.isCachingEnabled()) {
            var5.put(var7, var8);
         }
      }

      return var8;
   }

   public static byte[] createAdapterCode(ObjToIntMap var0, String var1, Class<?> var2, Class<?>[] var3, String var4) {
      ClassFileWriter var5 = new ClassFileWriter(var1, var2.getName(), "<adapter>");
      var5.addField("factory", "Lorg/mozilla/javascript/ContextFactory;", (short)17);
      var5.addField("delegee", "Lorg/mozilla/javascript/Scriptable;", (short)17);
      var5.addField("self", "Lorg/mozilla/javascript/Scriptable;", (short)17);
      int var6 = var3 == null ? 0 : var3.length;

      for (int var7 = 0; var7 < var6; var7++) {
         if (var3[var7] != null) {
            var5.addInterface(var3[var7].getName());
         }
      }

      String var23 = var2.getName().replace('.', '/');
      Constructor[] var8 = var2.getDeclaredConstructors();

      for (Constructor var12 : var8) {
         int var13 = var12.getModifiers();
         if (Modifier.isPublic(var13) || Modifier.isProtected(var13)) {
            generateCtor(var5, var1, var23, var12);
         }
      }

      generateSerialCtor(var5, var1, var23);
      if (var4 != null) {
         generateEmptyCtor(var5, var1, var23, var4);
      }

      ObjToIntMap var24 = new ObjToIntMap();
      ObjToIntMap var25 = new ObjToIntMap();

      for (int var26 = 0; var26 < var6; var26++) {
         Method[] var28 = var3[var26].getMethods();

         for (Method var16 : var28) {
            int var17 = var16.getModifiers();
            if (!Modifier.isStatic(var17) && !Modifier.isFinal(var17) && !var16.isDefault()) {
               String var18 = var16.getName();
               Class[] var19 = var16.getParameterTypes();
               if (!var0.has(var18)) {
                  try {
                     var2.getMethod(var18, var19);
                     continue;
                  } catch (NoSuchMethodException var22) {
                  }
               }

               String var20 = getMethodSignature(var16, var19);
               String var21 = var18 + var20;
               if (!var24.has(var21)) {
                  generateMethod(var5, var1, var18, var19, var16.getReturnType(), true);
                  var24.put(var21, 0);
                  var25.put(var18, 0);
               }
            }
         }
      }

      Method[] var27 = getOverridableMethods(var2);

      for (Method var36 : var27) {
         int var38 = var36.getModifiers();
         boolean var40 = Modifier.isAbstract(var38);
         String var41 = var36.getName();
         if (var40 || var0.has(var41)) {
            Class[] var42 = var36.getParameterTypes();
            String var43 = getMethodSignature(var36, var42);
            String var44 = var41 + var43;
            if (!var24.has(var44)) {
               generateMethod(var5, var1, var41, var42, var36.getReturnType(), true);
               var24.put(var44, 0);
               var25.put(var41, 0);
               if (!var40) {
                  generateSuper(var5, var1, var23, var41, var43, var42, var36.getReturnType());
               }
            }
         }
      }

      ObjToIntMap.Iterator var30 = new ObjToIntMap.Iterator(var0);
      var30.start();

      for (; !var30.done(); var30.next()) {
         String var33 = (String)var30.getKey();
         if (!var25.has(var33)) {
            int var35 = var30.getValue();
            Class[] var37 = new Class[var35];

            for (int var39 = 0; var39 < var35; var39++) {
               var37[var39] = ScriptRuntime.ObjectClass;
            }

            generateMethod(var5, var1, var33, var37, ScriptRuntime.ObjectClass, false);
         }
      }

      return var5.toByteArray();
   }

   static Method[] getOverridableMethods(Class<?> var0) {
      ArrayList var1 = new ArrayList();
      HashSet var2 = new HashSet();

      for (Class var3 = var0; var3 != null; var3 = var3.getSuperclass()) {
         appendOverridableMethods(var3, var1, var2);
      }

      for (Class var8 = var0; var8 != null; var8 = var8.getSuperclass()) {
         for (Class var7 : var8.getInterfaces()) {
            appendOverridableMethods(var7, var1, var2);
         }
      }

      return var1.toArray(new Method[0]);
   }

   private static void appendOverridableMethods(Class<?> var0, ArrayList<Method> var1, HashSet<String> var2) {
      Method[] var3 = var0.isInterface() ? var0.getMethods() : var0.getDeclaredMethods();

      for (Method var7 : var3) {
         String var8 = var7.getName() + getMethodSignature(var7, var7.getParameterTypes());
         if (!var2.contains(var8)) {
            int var9 = var7.getModifiers();
            if (!Modifier.isStatic(var9)) {
               if (Modifier.isFinal(var9)) {
                  var2.add(var8);
               } else if (Modifier.isPublic(var9) || Modifier.isProtected(var9)) {
                  var1.add(var7);
                  var2.add(var8);
               }
            }
         }
      }
   }

   static Class<?> loadAdapterClass(String var0, byte[] var1) {
      Class var3 = SecurityController.getStaticSecurityDomainClass();
      Object var2;
      if (var3 != CodeSource.class && var3 != ProtectionDomain.class) {
         var2 = null;
      } else {
         ProtectionDomain var4 = SecurityUtilities.getScriptProtectionDomain();
         if (var4 == null) {
            var4 = JavaAdapter.class.getProtectionDomain();
         }

         if (var3 == CodeSource.class) {
            var2 = var4 == null ? null : var4.getCodeSource();
         } else {
            var2 = var4;
         }
      }

      GeneratedClassLoader var6 = SecurityController.createLoader(null, var2);
      Class var5 = var6.defineClass(var0, var1);
      var6.linkClass(var5);
      return var5;
   }

   public static Function getFunction(Scriptable var0, String var1) {
      Object var2 = ScriptableObject.getProperty(var0, var1);
      if (var2 == Scriptable.NOT_FOUND) {
         return null;
      } else if (!(var2 instanceof Function)) {
         throw ScriptRuntime.notFunctionError(var2, var1);
      } else {
         return (Function)var2;
      }
   }

   public static Object callMethod(ContextFactory var0, Scriptable var1, Function var2, Object[] var3, long var4) {
      if (var2 == null) {
         return null;
      }

      if (var0 == null) {
         var0 = ContextFactory.getGlobal();
      }

      Scriptable var6 = var2.getParentScope();
      if (var4 == 0L) {
         return Context.call(var0, var2, var6, var1, var3);
      }

      Context var7 = Context.getCurrentContext();
      return var7 != null ? doCall(var7, var6, var1, var2, var3, var4) : var0.call(var6x -> doCall(var6x, var6, var1, var2, var3, var4));
   }

   private static Object doCall(Context var0, Scriptable var1, Scriptable var2, Function var3, Object[] var4, long var5) {
      for (int var7 = 0; var7 != var4.length; var7++) {
         if (0L != (var5 & 1 << var7)) {
            Object var8 = var4[var7];
            if (!(var8 instanceof Scriptable)) {
               var4[var7] = var0.getWrapFactory().wrap(var0, var1, var8, null);
            }
         }
      }

      return var3.call(var0, var1, var2, var4);
   }

   public static Scriptable runScript(Script var0) {
      return ContextFactory.getGlobal().call(var1 -> {
         ScriptableObject var2 = ScriptRuntime.getGlobal(var1);
         var0.exec(var1, var2);
         return var2;
      });
   }

   private static void generateCtor(ClassFileWriter var0, String var1, String var2, Constructor<?> var3) {
      short var4 = 3;
      Class[] var5 = var3.getParameterTypes();
      if (var5.length == 0) {
         var0.startMethod("<init>", "(Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/ContextFactory;)V", (short)1);
         var0.add(42);
         var0.addInvoke(183, var2, "<init>", "()V");
      } else {
         StringBuilder var6 = new StringBuilder("(Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/ContextFactory;");
         int var7 = var6.length();

         for (Class var11 : var5) {
            appendTypeString(var6, var11);
         }

         var6.append(")V");
         var0.startMethod("<init>", var6.toString(), (short)1);
         var0.add(42);
         short var13 = 3;

         for (Class var12 : var5) {
            var13 = (short)(var13 + generatePushParam(var0, var13, var12));
         }

         var4 = var13;
         var6.delete(1, var7);
         var0.addInvoke(183, var2, "<init>", var6.toString());
      }

      var0.add(42);
      var0.add(43);
      var0.add(181, var1, "delegee", "Lorg/mozilla/javascript/Scriptable;");
      var0.add(42);
      var0.add(44);
      var0.add(181, var1, "factory", "Lorg/mozilla/javascript/ContextFactory;");
      var0.add(42);
      var0.add(43);
      var0.add(42);
      var0.addInvoke(
         184,
         "org/mozilla/javascript/JavaAdapter",
         "createAdapterWrapper",
         "(Lorg/mozilla/javascript/Scriptable;Ljava/lang/Object;)Lorg/mozilla/javascript/Scriptable;"
      );
      var0.add(181, var1, "self", "Lorg/mozilla/javascript/Scriptable;");
      var0.add(177);
      var0.stopMethod(var4);
   }

   private static void generateSerialCtor(ClassFileWriter var0, String var1, String var2) {
      var0.startMethod("<init>", "(Lorg/mozilla/javascript/ContextFactory;Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Scriptable;)V", (short)1);
      var0.add(42);
      var0.addInvoke(183, var2, "<init>", "()V");
      var0.add(42);
      var0.add(43);
      var0.add(181, var1, "factory", "Lorg/mozilla/javascript/ContextFactory;");
      var0.add(42);
      var0.add(44);
      var0.add(181, var1, "delegee", "Lorg/mozilla/javascript/Scriptable;");
      var0.add(42);
      var0.add(45);
      var0.add(181, var1, "self", "Lorg/mozilla/javascript/Scriptable;");
      var0.add(177);
      var0.stopMethod((short)4);
   }

   private static void generateEmptyCtor(ClassFileWriter var0, String var1, String var2, String var3) {
      var0.startMethod("<init>", "()V", (short)1);
      var0.add(42);
      var0.addInvoke(183, var2, "<init>", "()V");
      var0.add(42);
      var0.add(1);
      var0.add(181, var1, "factory", "Lorg/mozilla/javascript/ContextFactory;");
      var0.add(187, var3);
      var0.add(89);
      var0.addInvoke(183, var3, "<init>", "()V");
      var0.addInvoke(184, "org/mozilla/javascript/JavaAdapter", "runScript", "(Lorg/mozilla/javascript/Script;)Lorg/mozilla/javascript/Scriptable;");
      var0.add(76);
      var0.add(42);
      var0.add(43);
      var0.add(181, var1, "delegee", "Lorg/mozilla/javascript/Scriptable;");
      var0.add(42);
      var0.add(43);
      var0.add(42);
      var0.addInvoke(
         184,
         "org/mozilla/javascript/JavaAdapter",
         "createAdapterWrapper",
         "(Lorg/mozilla/javascript/Scriptable;Ljava/lang/Object;)Lorg/mozilla/javascript/Scriptable;"
      );
      var0.add(181, var1, "self", "Lorg/mozilla/javascript/Scriptable;");
      var0.add(177);
      var0.stopMethod((short)2);
   }

   static void generatePushWrappedArgs(ClassFileWriter var0, Class<?>[] var1, int var2) {
      var0.addPush(var2);
      var0.add(189, "java/lang/Object");
      int var3 = 1;

      for (int var4 = 0; var4 != var1.length; var4++) {
         var0.add(89);
         var0.addPush(var4);
         var3 += generateWrapArg(var0, var3, var1[var4]);
         var0.add(83);
      }
   }

   private static int generateWrapArg(ClassFileWriter var0, int var1, Class<?> var2) {
      byte var3 = 1;
      if (!var2.isPrimitive()) {
         var0.add(25, var1);
      } else if (var2 == boolean.class) {
         var0.add(187, "java/lang/Boolean");
         var0.add(89);
         var0.add(21, var1);
         var0.addInvoke(183, "java/lang/Boolean", "<init>", "(Z)V");
      } else if (var2 == char.class) {
         var0.add(21, var1);
         var0.addInvoke(184, "java/lang/String", "valueOf", "(C)Ljava/lang/String;");
      } else {
         var0.add(187, "java/lang/Double");
         var0.add(89);
         String var4 = var2.getName();
         switch (var4.charAt(0)) {
            case 'b':
            case 'i':
            case 's':
               var0.add(21, var1);
               var0.add(135);
            case 'c':
            case 'e':
            case 'g':
            case 'h':
            case 'j':
            case 'k':
            case 'm':
            case 'n':
            case 'o':
            case 'p':
            case 'q':
            case 'r':
            default:
               break;
            case 'd':
               var0.add(24, var1);
               var3 = 2;
               break;
            case 'f':
               var0.add(23, var1);
               var0.add(141);
               break;
            case 'l':
               var0.add(22, var1);
               var0.add(138);
               var3 = 2;
         }

         var0.addInvoke(183, "java/lang/Double", "<init>", "(D)V");
      }

      return var3;
   }

   static void generateReturnResult(ClassFileWriter var0, Class<?> var1, boolean var2) {
      if (var1 == void.class) {
         var0.add(87);
         var0.add(177);
      } else if (var1 == boolean.class) {
         var0.addInvoke(184, "org/mozilla/javascript/Context", "toBoolean", "(Ljava/lang/Object;)Z");
         var0.add(172);
      } else if (var1 == char.class) {
         var0.addInvoke(184, "org/mozilla/javascript/Context", "toString", "(Ljava/lang/Object;)Ljava/lang/String;");
         var0.add(3);
         var0.addInvoke(182, "java/lang/String", "charAt", "(I)C");
         var0.add(172);
      } else if (var1.isPrimitive()) {
         var0.addInvoke(184, "org/mozilla/javascript/Context", "toNumber", "(Ljava/lang/Object;)D");
         String var3 = var1.getName();
         switch (var3.charAt(0)) {
            case 'b':
            case 'i':
            case 's':
               var0.add(142);
               var0.add(172);
               break;
            case 'c':
            case 'e':
            case 'g':
            case 'h':
            case 'j':
            case 'k':
            case 'm':
            case 'n':
            case 'o':
            case 'p':
            case 'q':
            case 'r':
            default:
               throw new RuntimeException("Unexpected return type " + var1);
            case 'd':
               var0.add(175);
               break;
            case 'f':
               var0.add(144);
               var0.add(174);
               break;
            case 'l':
               var0.add(143);
               var0.add(173);
         }
      } else {
         String var4 = var1.getName();
         if (var2) {
            var0.addLoadConstant(var4);
            var0.addInvoke(184, "java/lang/Class", "forName", "(Ljava/lang/String;)Ljava/lang/Class;");
            var0.addInvoke(184, "org/mozilla/javascript/JavaAdapter", "convertResult", "(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object;");
         }

         var0.add(192, var4);
         var0.add(176);
      }
   }

   private static void generateMethod(ClassFileWriter var0, String var1, String var2, Class<?>[] var3, Class<?> var4, boolean var5) {
      StringBuilder var6 = new StringBuilder();
      int var7 = appendMethodSignature(var3, var4, var6);
      String var8 = var6.toString();
      var0.startMethod(var2, var8, (short)1);
      var0.add(42);
      var0.add(180, var1, "factory", "Lorg/mozilla/javascript/ContextFactory;");
      var0.add(42);
      var0.add(180, var1, "self", "Lorg/mozilla/javascript/Scriptable;");
      var0.add(42);
      var0.add(180, var1, "delegee", "Lorg/mozilla/javascript/Scriptable;");
      var0.addPush(var2);
      var0.addInvoke(
         184, "org/mozilla/javascript/JavaAdapter", "getFunction", "(Lorg/mozilla/javascript/Scriptable;Ljava/lang/String;)Lorg/mozilla/javascript/Function;"
      );
      generatePushWrappedArgs(var0, var3, var3.length);
      if (var3.length > 64) {
         throw Context.reportRuntimeErrorById("JavaAdapter can not subclass methods with more then 64 arguments.");
      }

      long var9 = 0L;

      for (int var11 = 0; var11 != var3.length; var11++) {
         if (!var3[var11].isPrimitive()) {
            var9 |= 1 << var11;
         }
      }

      var0.addPush(var9);
      var0.addInvoke(
         184,
         "org/mozilla/javascript/JavaAdapter",
         "callMethod",
         "(Lorg/mozilla/javascript/ContextFactory;Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Function;[Ljava/lang/Object;J)Ljava/lang/Object;"
      );
      generateReturnResult(var0, var4, var5);
      var0.stopMethod((short)var7);
   }

   private static int generatePushParam(ClassFileWriter var0, int var1, Class<?> var2) {
      if (!var2.isPrimitive()) {
         var0.addALoad(var1);
         return 1;
      }

      String var3 = var2.getName();
      switch (var3.charAt(0)) {
         case 'b':
         case 'c':
         case 'i':
         case 's':
         case 'z':
            var0.addILoad(var1);
            return 1;
         case 'd':
            var0.addDLoad(var1);
            return 2;
         case 'e':
         case 'g':
         case 'h':
         case 'j':
         case 'k':
         case 'm':
         case 'n':
         case 'o':
         case 'p':
         case 'q':
         case 'r':
         case 't':
         case 'u':
         case 'v':
         case 'w':
         case 'x':
         case 'y':
         default:
            throw Kit.codeBug();
         case 'f':
            var0.addFLoad(var1);
            return 1;
         case 'l':
            var0.addLLoad(var1);
            return 2;
      }
   }

   private static void generatePopResult(ClassFileWriter var0, Class<?> var1) {
      if (var1.isPrimitive()) {
         String var2 = var1.getName();
         switch (var2.charAt(0)) {
            case 'b':
            case 'c':
            case 'i':
            case 's':
            case 'z':
               var0.add(172);
               break;
            case 'd':
               var0.add(175);
            case 'e':
            case 'g':
            case 'h':
            case 'j':
            case 'k':
            case 'm':
            case 'n':
            case 'o':
            case 'p':
            case 'q':
            case 'r':
            case 't':
            case 'u':
            case 'v':
            case 'w':
            case 'x':
            case 'y':
            default:
               break;
            case 'f':
               var0.add(174);
               break;
            case 'l':
               var0.add(173);
         }
      } else {
         var0.add(176);
      }
   }

   private static void generateSuper(ClassFileWriter var0, String var1, String var2, String var3, String var4, Class<?>[] var5, Class<?> var6) {
      var0.startMethod("super$" + var3, var4, (short)1);
      var0.add(25, 0);
      int var7 = 1;

      for (Class var11 : var5) {
         var7 += generatePushParam(var0, var7, var11);
      }

      var0.addInvoke(183, var2, var3, var4);
      if (!var6.equals(void.class)) {
         generatePopResult(var0, var6);
      } else {
         var0.add(177);
      }

      var0.stopMethod((short)(var7 + 1));
   }

   private static String getMethodSignature(Method var0, Class<?>[] var1) {
      StringBuilder var2 = new StringBuilder();
      appendMethodSignature(var1, var0.getReturnType(), var2);
      return var2.toString();
   }

   static int appendMethodSignature(Class<?>[] var0, Class<?> var1, StringBuilder var2) {
      var2.append('(');
      int var3 = 1 + var0.length;

      for (Class var7 : var0) {
         appendTypeString(var2, var7);
         if (var7 == long.class || var7 == double.class) {
            var3++;
         }
      }

      var2.append(')');
      appendTypeString(var2, var1);
      return var3;
   }

   private static StringBuilder appendTypeString(StringBuilder var0, Class<?> var1) {
      while (var1.isArray()) {
         var0.append('[');
         var1 = var1.getComponentType();
      }

      if (var1.isPrimitive()) {
         char var2;
         if (var1 == boolean.class) {
            var2 = 'Z';
         } else if (var1 == long.class) {
            var2 = 'J';
         } else {
            String var3 = var1.getName();
            var2 = Character.toUpperCase(var3.charAt(0));
         }

         var0.append(var2);
      } else {
         var0.append('L');
         var0.append(var1.getName().replace('.', '/'));
         var0.append(';');
      }

      return var0;
   }

   static int[] getArgsToConvert(Class<?>[] var0) {
      int var1 = 0;

      for (int var2 = 0; var2 != var0.length; var2++) {
         if (!var0[var2].isPrimitive()) {
            var1++;
         }
      }

      if (var1 == 0) {
         return null;
      }

      int[] var5 = new int[var1];
      var1 = 0;

      for (int var3 = 0; var3 != var0.length; var3++) {
         if (!var0[var3].isPrimitive()) {
            var5[var1++] = var3;
         }
      }

      return var5;
   }

   static class JavaAdapterSignature {
      Class<?> superClass;
      Class<?>[] interfaces;
      ObjToIntMap names;

      JavaAdapterSignature(Class<?> var1, Class<?>[] var2, ObjToIntMap var3) {
         this.superClass = var1;
         this.interfaces = var2;
         this.names = var3;
      }

      @Override
      public boolean equals(Object var1) {
         if (!(var1 instanceof JavaAdapter.JavaAdapterSignature)) {
            return false;
         }

         JavaAdapter.JavaAdapterSignature var2 = (JavaAdapter.JavaAdapterSignature)var1;
         if (this.superClass != var2.superClass) {
            return false;
         }

         if (this.interfaces != var2.interfaces) {
            if (this.interfaces.length != var2.interfaces.length) {
               return false;
            }

            for (int var3 = 0; var3 < this.interfaces.length; var3++) {
               if (this.interfaces[var3] != var2.interfaces[var3]) {
                  return false;
               }
            }
         }

         if (this.names.size() != var2.names.size()) {
            return false;
         }

         ObjToIntMap.Iterator var6 = new ObjToIntMap.Iterator(this.names);
         var6.start();

         while (!var6.done()) {
            String var4 = (String)var6.getKey();
            int var5 = var6.getValue();
            if (var5 != var2.names.get(var4, var5 + 1)) {
               return false;
            }

            var6.next();
         }

         return true;
      }

      @Override
      public int hashCode() {
         return this.superClass.hashCode() + Arrays.hashCode(this.interfaces) ^ this.names.size();
      }
   }
}
