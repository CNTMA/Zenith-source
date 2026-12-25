package org.mozilla.javascript;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Supplier;
import org.mozilla.javascript.annotations.JSConstructor;
import org.mozilla.javascript.annotations.JSFunction;
import org.mozilla.javascript.annotations.JSGetter;
import org.mozilla.javascript.annotations.JSSetter;
import org.mozilla.javascript.annotations.JSStaticFunction;
import org.mozilla.javascript.debug.DebuggableObject;

public abstract class ScriptableObject implements Serializable, ConstProperties, Scriptable, SymbolScriptable, DebuggableObject {
   private static final long serialVersionUID = 2829861078851942586L;
   public static final int EMPTY = 0;
   public static final int READONLY = 1;
   public static final int DONTENUM = 2;
   public static final int PERMANENT = 4;
   public static final int UNINITIALIZED_CONST = 8;
   public static final int CONST = 13;
   private Scriptable prototypeObject;
   private Scriptable parentScopeObject;
   private transient SlotMapContainer slotMap;
   private transient ExternalArrayData externalData;
   private volatile Map<Object, Object> associatedValues;
   private boolean isExtensible = true;
   private boolean isSealed = false;
   private static final Method GET_ARRAY_LENGTH;
   private static final Comparator<Object> KEY_COMPARATOR;

   protected static ScriptableObject buildDataDescriptor(Scriptable var0, Object var1, int var2) {
      NativeObject var3 = new NativeObject();
      ScriptRuntime.setBuiltinProtoAndParent(var3, var0, TopLevel.Builtins.Object);
      var3.defineProperty("value", var1, 0);
      var3.setCommonDescriptorProperties(var2, true);
      return var3;
   }

   protected void setCommonDescriptorProperties(int var1, boolean var2) {
      if (var2) {
         this.defineProperty("writable", (var1 & 1) == 0, 0);
      }

      this.defineProperty("enumerable", (var1 & 2) == 0, 0);
      this.defineProperty("configurable", (var1 & 4) == 0, 0);
   }

   static void checkValidAttributes(int var0) {
      byte var1 = 15;
      if ((var0 & -16) != 0) {
         throw new IllegalArgumentException(String.valueOf(var0));
      }
   }

   private static SlotMapContainer createSlotMap(int var0) {
      Context var1 = Context.getCurrentContext();
      return var1 != null && var1.hasFeature(17) ? new ThreadSafeSlotMapContainer(var0) : new SlotMapContainer(var0);
   }

   public ScriptableObject() {
      this.slotMap = createSlotMap(0);
   }

   public ScriptableObject(Scriptable var1, Scriptable var2) {
      if (var1 == null) {
         throw new IllegalArgumentException();
      }

      this.parentScopeObject = var1;
      this.prototypeObject = var2;
      this.slotMap = createSlotMap(0);
   }

   public String getTypeOf() {
      return this.avoidObjectDetection() ? "undefined" : "object";
   }

   @Override
   public abstract String getClassName();

   @Override
   public boolean has(String var1, Scriptable var2) {
      return null != this.slotMap.query(var1, 0);
   }

   @Override
   public boolean has(int var1, Scriptable var2) {
      return this.externalData != null ? var1 < this.externalData.getArrayLength() : null != this.slotMap.query(null, var1);
   }

   @Override
   public boolean has(Symbol var1, Scriptable var2) {
      return null != this.slotMap.query(var1, 0);
   }

   @Override
   public Object get(String var1, Scriptable var2) {
      Slot var3 = this.slotMap.query(var1, 0);
      return var3 == null ? Scriptable.NOT_FOUND : var3.getValue(var2);
   }

   @Override
   public Object get(int var1, Scriptable var2) {
      if (this.externalData != null) {
         return var1 < this.externalData.getArrayLength() ? this.externalData.getArrayElement(var1) : Scriptable.NOT_FOUND;
      }

      Slot var3 = this.slotMap.query(null, var1);
      return var3 == null ? Scriptable.NOT_FOUND : var3.getValue(var2);
   }

   @Override
   public Object get(Symbol var1, Scriptable var2) {
      Slot var3 = this.slotMap.query(var1, 0);
      return var3 == null ? Scriptable.NOT_FOUND : var3.getValue(var2);
   }

   @Override
   public void put(String var1, Scriptable var2, Object var3) {
      if (!this.putImpl(var1, 0, var2, var3)) {
         if (var2 == this) {
            throw Kit.codeBug();
         }

         var2.put(var1, var2, var3);
      }
   }

   @Override
   public void put(int var1, Scriptable var2, Object var3) {
      if (this.externalData != null) {
         if (var1 < this.externalData.getArrayLength()) {
            this.externalData.setArrayElement(var1, var3);
         } else {
            throw new JavaScriptException(
               ScriptRuntime.newNativeError(
                  Context.getCurrentContext(), this, TopLevel.NativeErrors.RangeError, new Object[]{"External array index out of bounds "}
               ),
               null,
               0
            );
         }
      } else if (!this.putImpl(null, var1, var2, var3)) {
         if (var2 == this) {
            throw Kit.codeBug();
         }

         var2.put(var1, var2, var3);
      }
   }

   @Override
   public void put(Symbol var1, Scriptable var2, Object var3) {
      if (!this.putImpl(var1, 0, var2, var3)) {
         if (var2 == this) {
            throw Kit.codeBug();
         }

         ensureSymbolScriptable(var2).put(var1, var2, var3);
      }
   }

   @Override
   public void delete(String var1) {
      this.checkNotSealed(var1, 0);
      this.slotMap.remove(var1, 0);
   }

   @Override
   public void delete(int var1) {
      this.checkNotSealed(null, var1);
      this.slotMap.remove(null, var1);
   }

   @Override
   public void delete(Symbol var1) {
      this.checkNotSealed(var1, 0);
      this.slotMap.remove(var1, 0);
   }

   @Override
   public void putConst(String var1, Scriptable var2, Object var3) {
      if (!this.putConstImpl(var1, 0, var2, var3, 1)) {
         if (var2 == this) {
            throw Kit.codeBug();
         }

         if (var2 instanceof ConstProperties) {
            ((ConstProperties)var2).putConst(var1, var2, var3);
         } else {
            var2.put(var1, var2, var3);
         }
      }
   }

   @Override
   public void defineConst(String var1, Scriptable var2) {
      if (!this.putConstImpl(var1, 0, var2, Undefined.instance, 8)) {
         if (var2 == this) {
            throw Kit.codeBug();
         }

         if (var2 instanceof ConstProperties) {
            ((ConstProperties)var2).defineConst(var1, var2);
         }
      }
   }

   @Override
   public boolean isConst(String var1) {
      Slot var2 = this.slotMap.query(var1, 0);
      return var2 == null ? false : (var2.getAttributes() & 5) == 5;
   }

   @Deprecated
   public final int getAttributes(String var1, Scriptable var2) {
      return this.getAttributes(var1);
   }

   @Deprecated
   public final int getAttributes(int var1, Scriptable var2) {
      return this.getAttributes(var1);
   }

   @Deprecated
   public final void setAttributes(String var1, Scriptable var2, int var3) {
      this.setAttributes(var1, var3);
   }

   @Deprecated
   public void setAttributes(int var1, Scriptable var2, int var3) {
      this.setAttributes(var1, var3);
   }

   public int getAttributes(String var1) {
      return this.getAttributeSlot(var1, 0).getAttributes();
   }

   public int getAttributes(int var1) {
      return this.getAttributeSlot(null, var1).getAttributes();
   }

   public int getAttributes(Symbol var1) {
      return this.getAttributeSlot(var1).getAttributes();
   }

   public void setAttributes(String var1, int var2) {
      this.checkNotSealed(var1, 0);
      Slot var3 = this.slotMap.modify(var1, 0, 0);
      var3.setAttributes(var2);
   }

   public void setAttributes(int var1, int var2) {
      this.checkNotSealed(null, var1);
      Slot var3 = this.slotMap.modify(null, var1, 0);
      var3.setAttributes(var2);
   }

   public void setAttributes(Symbol var1, int var2) {
      this.checkNotSealed(var1, 0);
      Slot var3 = this.slotMap.modify(var1, 0, 0);
      var3.setAttributes(var2);
   }

   public void setGetterOrSetter(String var1, int var2, Callable var3, boolean var4) {
      if (var1 != null && var2 != 0) {
         throw new IllegalArgumentException(var1);
      }

      this.checkNotSealed(var1, var2);
      AccessorSlot var5;
      if (this.isExtensible()) {
         Slot var6 = this.slotMap.modify(var1, var2, 0);
         if (var6 instanceof AccessorSlot) {
            var5 = (AccessorSlot)var6;
         } else {
            var5 = new AccessorSlot(var6);
            this.slotMap.replace(var6, var5);
         }
      } else {
         Slot var7 = this.slotMap.query(var1, var2);
         if (!(var7 instanceof AccessorSlot)) {
            return;
         }

         var5 = (AccessorSlot)var7;
      }

      int var8 = var5.getAttributes();
      if ((var8 & 1) != 0) {
         throw Context.reportRuntimeErrorById("msg.modify.readonly", var1);
      }

      if (var4) {
         if (var3 instanceof Function) {
            var5.setter = new AccessorSlot.FunctionSetter(var3);
         } else {
            var5.setter = null;
         }
      } else if (var3 instanceof Function) {
         var5.getter = new AccessorSlot.FunctionGetter(var3);
      } else {
         var5.getter = null;
      }

      var5.value = Undefined.instance;
   }

   public Object getGetterOrSetter(String var1, int var2, Scriptable var3, boolean var4) {
      if (var1 != null && var2 != 0) {
         throw new IllegalArgumentException(var1);
      }

      Slot var5 = this.slotMap.query(var1, var2);
      if (var5 == null) {
         return null;
      }

      Function var6 = var4 ? var5.getSetterFunction(var1, var3) : var5.getGetterFunction(var1, var3);
      return var6 == null ? Undefined.instance : var6;
   }

   @Deprecated
   public Object getGetterOrSetter(String var1, int var2, boolean var3) {
      return this.getGetterOrSetter(var1, var2, this, var3);
   }

   protected boolean isGetterOrSetter(String var1, int var2, boolean var3) {
      Slot var4 = this.slotMap.query(var1, var2);
      return var4 != null && var4.isSetterSlot();
   }

   void addLazilyInitializedValue(String var1, int var2, LazilyLoadedCtor var3, int var4) {
      if (var1 != null && var2 != 0) {
         throw new IllegalArgumentException(var1);
      }

      this.checkNotSealed(var1, var2);
      Slot var5 = this.slotMap.modify(var1, var2, 0);
      LazyLoadSlot var6;
      if (var5 instanceof LazyLoadSlot) {
         var6 = (LazyLoadSlot)var5;
      } else {
         var6 = new LazyLoadSlot(var5);
         this.slotMap.replace(var5, var6);
      }

      var6.setAttributes(var4);
      var6.value = var3;
   }

   public void setExternalArrayData(ExternalArrayData var1) {
      this.externalData = var1;
      if (var1 == null) {
         this.delete("length");
      } else {
         this.defineProperty("length", null, GET_ARRAY_LENGTH, null, 3);
      }
   }

   public ExternalArrayData getExternalArrayData() {
      return this.externalData;
   }

   public Object getExternalArrayLength() {
      return this.externalData == null ? 0 : this.externalData.getArrayLength();
   }

   @Override
   public Scriptable getPrototype() {
      return this.prototypeObject;
   }

   @Override
   public void setPrototype(Scriptable var1) {
      this.prototypeObject = var1;
   }

   @Override
   public Scriptable getParentScope() {
      return this.parentScopeObject;
   }

   @Override
   public void setParentScope(Scriptable var1) {
      this.parentScopeObject = var1;
   }

   @Override
   public Object[] getIds() {
      return this.getIds(false, false);
   }

   @Override
   public Object[] getAllIds() {
      return this.getIds(true, false);
   }

   @Override
   public Object getDefaultValue(Class<?> var1) {
      return getDefaultValue(this, var1);
   }

   public static Object getDefaultValue(Scriptable var0, Class<?> var1) {
      Context var2 = null;

      for (int var3 = 0; var3 < 2; var3++) {
         boolean var4;
         if (var1 == ScriptRuntime.StringClass) {
            var4 = var3 == 0;
         } else {
            var4 = var3 == 1;
         }

         String var5;
         if (var4) {
            var5 = "toString";
         } else {
            var5 = "valueOf";
         }

         Object var6 = getProperty(var0, var5);
         if (var6 instanceof Function) {
            Function var7 = (Function)var6;
            if (var2 == null) {
               var2 = Context.getContext();
            }

            var6 = var7.call(var2, var7.getParentScope(), var0, ScriptRuntime.emptyArgs);
            if (var6 != null) {
               if (!(var6 instanceof Scriptable)) {
                  return var6;
               }

               if (var1 == ScriptRuntime.ScriptableClass || var1 == ScriptRuntime.FunctionClass) {
                  return var6;
               }

               if (var4 && var6 instanceof Wrapper) {
                  Object var8 = ((Wrapper)var6).unwrap();
                  if (var8 instanceof String) {
                     return var8;
                  }
               }
            }
         }
      }

      String var9 = var1 == null ? "undefined" : var1.getName();
      throw ScriptRuntime.typeErrorById("msg.default.value", var9);
   }

   @Override
   public boolean hasInstance(Scriptable var1) {
      return ScriptRuntime.jsDelegatesTo(var1, this);
   }

   public boolean avoidObjectDetection() {
      return false;
   }

   protected Object equivalentValues(Object var1) {
      return this == var1 ? Boolean.TRUE : Scriptable.NOT_FOUND;
   }

   public static <T extends Scriptable> void defineClass(Scriptable var0, Class<T> var1) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      defineClass(var0, var1, false, false);
   }

   public static <T extends Scriptable> void defineClass(Scriptable var0, Class<T> var1, boolean var2) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      defineClass(var0, var1, var2, false);
   }

   public static <T extends Scriptable> String defineClass(Scriptable var0, Class<T> var1, boolean var2, boolean var3) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      BaseFunction var4 = buildClassCtor(var0, var1, var2, var3);
      if (var4 == null) {
         return null;
      }

      String var5 = var4.getClassPrototype().getClassName();
      defineProperty(var0, var5, var4, 2);
      return var5;
   }

   static <T extends Scriptable> BaseFunction buildClassCtor(Scriptable var0, Class<T> var1, boolean var2, boolean var3) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      Method[] var4 = FunctionObject.getMethodList(var1);

      for (Method var8 : var4) {
         if (var8.getName().equals("init")) {
            Class[] var9 = var8.getParameterTypes();
            if (var9.length == 3
               && var9[0] == ScriptRuntime.ContextClass
               && var9[1] == ScriptRuntime.ScriptableClass
               && var9[2] == boolean.class
               && Modifier.isStatic(var8.getModifiers())) {
               Object[] var41 = new Object[]{Context.getContext(), var0, var2 ? Boolean.TRUE : Boolean.FALSE};
               var8.invoke(null, var41);
               return null;
            }

            if (var9.length == 1 && var9[0] == ScriptRuntime.ScriptableClass && Modifier.isStatic(var8.getModifiers())) {
               Object[] var10 = new Object[]{var0};
               var8.invoke(null, var10);
               return null;
            }
         }
      }

      Constructor[] var33 = var1.getConstructors();
      Constructor var34 = null;

      for (Constructor var42 : var33) {
         if (var42.getParameterTypes().length == 0) {
            var34 = var42;
            break;
         }
      }

      if (var34 == null) {
         throw Context.reportRuntimeErrorById("msg.zero.arg.ctor", var1.getName());
      }

      Scriptable var36 = (Scriptable)var34.newInstance(ScriptRuntime.emptyArgs);
      String var38 = var36.getClassName();
      Object var40 = getProperty(getTopLevelScope(var0), var38);
      if (var40 instanceof BaseFunction) {
         Object var43 = ((BaseFunction)var40).getPrototypeProperty();
         if (var43 != null && var1.equals(var43.getClass())) {
            return (BaseFunction)var40;
         }
      }

      Scriptable var44 = null;
      if (var3) {
         Class var11 = var1.getSuperclass();
         if (ScriptRuntime.ScriptableClass.isAssignableFrom(var11) && !Modifier.isAbstract(var11.getModifiers())) {
            Class var12 = extendsScriptable(var11);
            String var13 = defineClass(var0, var12, var2, var3);
            if (var13 != null) {
               var44 = getClassPrototype(var0, var13);
            }
         }
      }

      if (var44 == null) {
         var44 = getObjectPrototype(var0);
      }

      var36.setPrototype(var44);
      String var45 = "jsFunction_";
      String var46 = "jsStaticFunction_";
      String var47 = "jsGet_";
      String var14 = "jsSet_";
      String var15 = "jsConstructor";
      Member var16 = findAnnotatedMember(var4, JSConstructor.class);
      if (var16 == null) {
         var16 = findAnnotatedMember(var33, JSConstructor.class);
      }

      if (var16 == null) {
         var16 = FunctionObject.findSingleMethod(var4, "jsConstructor");
      }

      if (var16 == null) {
         if (var33.length == 1) {
            var16 = var33[0];
         } else if (var33.length == 2) {
            if (var33[0].getParameterTypes().length == 0) {
               var16 = var33[1];
            } else if (var33[1].getParameterTypes().length == 0) {
               var16 = var33[0];
            }
         }

         if (var16 == null) {
            throw Context.reportRuntimeErrorById("msg.ctor.multiple.parms", var1.getName());
         }
      }

      FunctionObject var17 = new FunctionObject(var38, var16, var0);
      if (var17.isVarArgsMethod()) {
         throw Context.reportRuntimeErrorById("msg.varargs.ctor", var16.getName());
      }

      var17.initAsConstructor(var0, var36, 7);
      Method var18 = null;
      HashSet var19 = new HashSet();
      HashSet var20 = new HashSet();

      for (Method var24 : var4) {
         if (var24 != var16) {
            String var25 = var24.getName();
            if (var25.equals("finishInit")) {
               Class[] var26 = var24.getParameterTypes();
               if (var26.length == 3
                  && var26[0] == ScriptRuntime.ScriptableClass
                  && var26[1] == FunctionObject.class
                  && var26[2] == ScriptRuntime.ScriptableClass
                  && Modifier.isStatic(var24.getModifiers())) {
                  var18 = var24;
                  continue;
               }
            }

            if (var25.indexOf(36) == -1 && !var25.equals("jsConstructor")) {
               Annotation var50 = null;
               String var27 = null;
               if (var24.isAnnotationPresent(JSFunction.class)) {
                  var50 = var24.getAnnotation(JSFunction.class);
               } else if (var24.isAnnotationPresent(JSStaticFunction.class)) {
                  var50 = var24.getAnnotation(JSStaticFunction.class);
               } else if (var24.isAnnotationPresent(JSGetter.class)) {
                  var50 = var24.getAnnotation(JSGetter.class);
               } else if (var24.isAnnotationPresent(JSSetter.class)) {
                  continue;
               }

               if (var50 == null) {
                  if (var25.startsWith("jsFunction_")) {
                     var27 = "jsFunction_";
                  } else if (var25.startsWith("jsStaticFunction_")) {
                     var27 = "jsStaticFunction_";
                  } else {
                     if (!var25.startsWith("jsGet_")) {
                        continue;
                     }

                     var27 = "jsGet_";
                  }
               }

               boolean var28 = var50 instanceof JSStaticFunction || var27 == "jsStaticFunction_";
               HashSet var29 = var28 ? var19 : var20;
               String var30 = getPropertyName(var25, var27, var50);
               if (var29.contains(var30)) {
                  throw Context.reportRuntimeErrorById("duplicate.defineClass.name", var25, var30);
               }

               var29.add(var30);
               var25 = var30;
               if (!(var50 instanceof JSGetter) && var27 != "jsGet_") {
                  if (var28 && !Modifier.isStatic(var24.getModifiers())) {
                     throw Context.reportRuntimeError("jsStaticFunction must be used with static method.");
                  }

                  FunctionObject var51 = new FunctionObject(var25, var24, var36);
                  if (var51.isVarArgsConstructor()) {
                     throw Context.reportRuntimeErrorById("msg.varargs.fun", var16.getName());
                  }

                  defineProperty(var28 ? var17 : var36, var25, var51, 2);
                  if (var2) {
                     var51.sealObject();
                  }
               } else {
                  if (!(var36 instanceof ScriptableObject)) {
                     throw Context.reportRuntimeErrorById("msg.extend.scriptable", var36.getClass().toString(), var25);
                  }

                  Method var31 = findSetterMethod(var4, var25, "jsSet_");
                  int var32 = 6 | (var31 != null ? 0 : 1);
                  ((ScriptableObject)var36).defineProperty(var25, null, var24, var31, var32);
               }
            }
         }
      }

      if (var18 != null) {
         Object[] var48 = new Object[]{var0, var17, var36};
         var18.invoke(null, var48);
      }

      if (var2) {
         var17.sealObject();
         if (var36 instanceof ScriptableObject) {
            ((ScriptableObject)var36).sealObject();
         }
      }

      return var17;
   }

   private static Member findAnnotatedMember(AccessibleObject[] var0, Class<? extends Annotation> var1) {
      for (AccessibleObject var5 : var0) {
         if (var5.isAnnotationPresent(var1)) {
            return (Member)var5;
         }
      }

      return null;
   }

   private static Method findSetterMethod(Method[] var0, String var1, String var2) {
      String var3 = "set" + Character.toUpperCase(var1.charAt(0)) + var1.substring(1);

      for (Method var7 : var0) {
         JSSetter var8 = var7.getAnnotation(JSSetter.class);
         if (var8 != null && (var1.equals(var8.value()) || "".equals(var8.value()) && var3.equals(var7.getName()))) {
            return var7;
         }
      }

      String var9 = var2 + var1;

      for (Method var13 : var0) {
         if (var9.equals(var13.getName())) {
            return var13;
         }
      }

      return null;
   }

   private static String getPropertyName(String var0, String var1, Annotation var2) {
      if (var1 != null) {
         return var0.substring(var1.length());
      }

      String var3 = null;
      if (var2 instanceof JSGetter) {
         var3 = ((JSGetter)var2).value();
         if ((var3 == null || var3.length() == 0) && var0.length() > 3 && var0.startsWith("get")) {
            var3 = var0.substring(3);
            if (Character.isUpperCase(var3.charAt(0))) {
               if (var3.length() == 1) {
                  var3 = var3.toLowerCase();
               } else if (!Character.isUpperCase(var3.charAt(1))) {
                  var3 = Character.toLowerCase(var3.charAt(0)) + var3.substring(1);
               }
            }
         }
      } else if (var2 instanceof JSFunction) {
         var3 = ((JSFunction)var2).value();
      } else if (var2 instanceof JSStaticFunction) {
         var3 = ((JSStaticFunction)var2).value();
      }

      if (var3 == null || var3.length() == 0) {
         var3 = var0;
      }

      return var3;
   }

   private static <T extends Scriptable> Class<T> extendsScriptable(Class<?> var0) {
      return ScriptRuntime.ScriptableClass.isAssignableFrom(var0) ? var0 : null;
   }

   public void defineProperty(String var1, Object var2, int var3) {
      this.checkNotSealed(var1, 0);
      this.put(var1, this, var2);
      this.setAttributes(var1, var3);
   }

   public void defineProperty(Symbol var1, Object var2, int var3) {
      this.checkNotSealed(var1, 0);
      this.put(var1, this, var2);
      this.setAttributes(var1, var3);
   }

   public static void defineProperty(Scriptable var0, String var1, Object var2, int var3) {
      if (!(var0 instanceof ScriptableObject)) {
         var0.put(var1, var0, var2);
      } else {
         ScriptableObject var4 = (ScriptableObject)var0;
         var4.defineProperty(var1, var2, var3);
      }
   }

   protected void defineProperty(Scriptable var1, String var2, int var3, Callable var4, int var5, int var6) {
      LambdaFunction var7 = new LambdaFunction(var1, var2, var3, var4);
      var7.setStandardPropertyAttributes(var6);
      this.defineProperty(var2, var7, var5);
   }

   public static void defineConstProperty(Scriptable var0, String var1) {
      if (var0 instanceof ConstProperties) {
         ConstProperties var2 = (ConstProperties)var0;
         var2.defineConst(var1, var0);
      } else {
         defineProperty(var0, var1, Undefined.instance, 13);
      }
   }

   public void defineProperty(String var1, Class<?> var2, int var3) {
      int var4 = var1.length();
      if (var4 == 0) {
         throw new IllegalArgumentException();
      }

      char[] var5 = new char[3 + var4];
      var1.getChars(0, var4, var5, 3);
      var5[3] = Character.toUpperCase(var5[3]);
      var5[0] = 'g';
      var5[1] = 'e';
      var5[2] = 't';
      String var6 = new String(var5);
      var5[0] = 's';
      String var7 = new String(var5);
      Method[] var8 = FunctionObject.getMethodList(var2);
      Method var9 = FunctionObject.findSingleMethod(var8, var6);
      Method var10 = FunctionObject.findSingleMethod(var8, var7);
      if (var10 == null) {
         var3 |= 1;
      }

      this.defineProperty(var1, null, var9, var10 == null ? null : var10, var3);
   }

   public void defineProperty(String var1, Object var2, Method var3, Method var4, int var5) {
      MemberBox var6 = null;
      if (var3 != null) {
         var6 = new MemberBox(var3);
         boolean var7;
         if (!Modifier.isStatic(var3.getModifiers())) {
            var7 = var2 != null;
            var6.delegateTo = var2;
         } else {
            var7 = true;
            var6.delegateTo = void.class;
         }

         String var8 = null;
         Class[] var9 = var3.getParameterTypes();
         if (var9.length == 0) {
            if (var7) {
               var8 = "msg.obj.getter.parms";
            }
         } else if (var9.length == 1) {
            Class var10 = var9[0];
            if (var10 != ScriptRuntime.ScriptableClass && var10 != ScriptRuntime.ScriptableObjectClass) {
               var8 = "msg.bad.getter.parms";
            } else if (!var7) {
               var8 = "msg.bad.getter.parms";
            }
         } else {
            var8 = "msg.bad.getter.parms";
         }

         if (var8 != null) {
            throw Context.reportRuntimeErrorById(var8, var3.toString());
         }
      }

      MemberBox var12 = null;
      if (var4 != null) {
         if (var4.getReturnType() != void.class) {
            throw Context.reportRuntimeErrorById("msg.setter.return", var4.toString());
         }

         var12 = new MemberBox(var4);
         boolean var13;
         if (!Modifier.isStatic(var4.getModifiers())) {
            var13 = var2 != null;
            var12.delegateTo = var2;
         } else {
            var13 = true;
            var12.delegateTo = void.class;
         }

         String var15 = null;
         Class[] var17 = var4.getParameterTypes();
         if (var17.length == 1) {
            if (var13) {
               var15 = "msg.setter2.expected";
            }
         } else if (var17.length == 2) {
            Class var11 = var17[0];
            if (var11 != ScriptRuntime.ScriptableClass && var11 != ScriptRuntime.ScriptableObjectClass) {
               var15 = "msg.setter2.parms";
            } else if (!var13) {
               var15 = "msg.setter1.parms";
            }
         } else {
            var15 = "msg.setter.parms";
         }

         if (var15 != null) {
            throw Context.reportRuntimeErrorById(var15, var4.toString());
         }
      }

      Slot var14 = this.slotMap.modify(var1, 0, 0);
      AccessorSlot var16;
      if (var14 instanceof AccessorSlot) {
         var16 = (AccessorSlot)var14;
      } else {
         var16 = new AccessorSlot(var14);
         this.slotMap.replace(var14, var16);
      }

      var16.setAttributes(var5);
      if (var6 != null) {
         var16.getter = new AccessorSlot.MemberBoxGetter(var6);
      }

      if (var12 != null) {
         var16.setter = new AccessorSlot.MemberBoxSetter(var12);
      }
   }

   public void defineOwnProperties(Context var1, ScriptableObject var2) {
      Object[] var3 = var2.getIds(false, true);
      ScriptableObject[] var4 = new ScriptableObject[var3.length];
      int var5 = 0;

      for (int var6 = var3.length; var5 < var6; var5++) {
         Object var7 = ScriptRuntime.getObjectElem(var2, var3[var5], var1);
         ScriptableObject var8 = ensureScriptableObject(var7);
         this.checkPropertyDefinition(var8);
         var4[var5] = var8;
      }

      var5 = 0;

      for (int var10 = var3.length; var5 < var10; var5++) {
         this.defineOwnProperty(var1, var3[var5], var4[var5]);
      }
   }

   public void defineOwnProperty(Context var1, Object var2, ScriptableObject var3) {
      this.checkPropertyDefinition(var3);
      this.defineOwnProperty(var1, var2, var3, true);
   }

   protected void defineOwnProperty(Context var1, Object var2, ScriptableObject var3, boolean var4) {
      Object var5 = null;
      int var6 = 0;
      if (var2 instanceof Symbol) {
         var5 = var2;
      } else {
         ScriptRuntime.StringIdOrIndex var7 = ScriptRuntime.toStringIdOrIndex(var2);
         if (var7.stringId == null) {
            var6 = var7.index;
         } else {
            var5 = var7.stringId;
         }
      }

      Slot var14 = this.slotMap.query(var5, var6);
      boolean var8 = var14 == null;
      if (var4) {
         ScriptableObject var9 = var14 == null ? null : var14.getPropertyDescriptor(var1, this);
         this.checkPropertyChange(var2, var9, var3);
      }

      boolean var15 = isAccessorDescriptor(var3);
      int var10;
      if (var14 == null) {
         var14 = this.slotMap.modify(var5, var6, 0);
         var10 = this.applyDescriptorToAttributeBitset(7, var3);
      } else {
         var10 = this.applyDescriptorToAttributeBitset(var14.getAttributes(), var3);
      }

      if (var15) {
         AccessorSlot var11;
         if (var14 instanceof AccessorSlot) {
            var11 = (AccessorSlot)var14;
         } else {
            var11 = new AccessorSlot(var14);
            this.slotMap.replace(var14, var11);
         }

         Object var12 = getProperty(var3, "get");
         if (var12 != NOT_FOUND) {
            var11.getter = new AccessorSlot.FunctionGetter(var12);
         }

         Object var13 = getProperty(var3, "set");
         if (var13 != NOT_FOUND) {
            var11.setter = new AccessorSlot.FunctionSetter(var13);
         }

         var11.value = Undefined.instance;
         var11.setAttributes(var10);
      } else {
         if (!var14.isValueSlot() && isDataDescriptor(var3)) {
            Slot var16 = new Slot(var14);
            this.slotMap.replace(var14, var16);
            var14 = var16;
         }

         Object var17 = getProperty(var3, "value");
         if (var17 != NOT_FOUND) {
            var14.value = var17;
         } else if (var8) {
            var14.value = Undefined.instance;
         }

         var14.setAttributes(var10);
      }
   }

   public void defineProperty(String var1, Supplier<Object> var2, Consumer<Object> var3, int var4) {
      Slot var5 = this.slotMap.modify(var1, 0, var4);
      LambdaSlot var6;
      if (var5 instanceof LambdaSlot) {
         var6 = (LambdaSlot)var5;
      } else {
         var6 = new LambdaSlot(var5);
         this.slotMap.replace(var5, var6);
      }

      var6.getter = var2;
      var6.setter = var3;
      this.setAttributes(var1, var4);
   }

   protected void checkPropertyDefinition(ScriptableObject var1) {
      Object var2 = getProperty(var1, "get");
      if (var2 != NOT_FOUND && var2 != Undefined.instance && !(var2 instanceof Callable)) {
         throw ScriptRuntime.notFunctionError(var2);
      }

      Object var3 = getProperty(var1, "set");
      if (var3 != NOT_FOUND && var3 != Undefined.instance && !(var3 instanceof Callable)) {
         throw ScriptRuntime.notFunctionError(var3);
      }

      if (isDataDescriptor(var1) && isAccessorDescriptor(var1)) {
         throw ScriptRuntime.typeErrorById("msg.both.data.and.accessor.desc");
      }
   }

   protected void checkPropertyChange(Object var1, ScriptableObject var2, ScriptableObject var3) {
      if (var2 == null) {
         if (!this.isExtensible()) {
            throw ScriptRuntime.typeErrorById("msg.not.extensible");
         }
      } else if (isFalse(var2.get("configurable", var2))) {
         if (isTrue(getProperty(var3, "configurable"))) {
            throw ScriptRuntime.typeErrorById("msg.change.configurable.false.to.true", var1);
         }

         if (isTrue(var2.get("enumerable", var2)) != isTrue(getProperty(var3, "enumerable"))) {
            throw ScriptRuntime.typeErrorById("msg.change.enumerable.with.configurable.false", var1);
         }

         boolean var4 = isDataDescriptor(var3);
         boolean var5 = isAccessorDescriptor(var3);
         if (var4 || var5) {
            if (var4 && isDataDescriptor(var2)) {
               if (isFalse(var2.get("writable", var2))) {
                  if (isTrue(getProperty(var3, "writable"))) {
                     throw ScriptRuntime.typeErrorById("msg.change.writable.false.to.true.with.configurable.false", var1);
                  }

                  if (!this.sameValue(getProperty(var3, "value"), var2.get("value", var2))) {
                     throw ScriptRuntime.typeErrorById("msg.change.value.with.writable.false", var1);
                  }
               }
            } else {
               if (!var5 || !isAccessorDescriptor(var2)) {
                  if (isDataDescriptor(var2)) {
                     throw ScriptRuntime.typeErrorById("msg.change.property.data.to.accessor.with.configurable.false", var1);
                  }

                  throw ScriptRuntime.typeErrorById("msg.change.property.accessor.to.data.with.configurable.false", var1);
               }

               if (!this.sameValue(getProperty(var3, "set"), var2.get("set", var2))) {
                  throw ScriptRuntime.typeErrorById("msg.change.setter.with.configurable.false", var1);
               }

               if (!this.sameValue(getProperty(var3, "get"), var2.get("get", var2))) {
                  throw ScriptRuntime.typeErrorById("msg.change.getter.with.configurable.false", var1);
               }
            }
         }
      }
   }

   protected static boolean isTrue(Object var0) {
      return var0 != NOT_FOUND && ScriptRuntime.toBoolean(var0);
   }

   protected static boolean isFalse(Object var0) {
      return !isTrue(var0);
   }

   protected boolean sameValue(Object var1, Object var2) {
      if (var1 == NOT_FOUND) {
         return true;
      }

      if (var2 == NOT_FOUND) {
         var2 = Undefined.instance;
      }

      if (var2 instanceof Number && var1 instanceof Number) {
         double var3 = ((Number)var2).doubleValue();
         double var5 = ((Number)var1).doubleValue();
         if (Double.isNaN(var3) && Double.isNaN(var5)) {
            return true;
         }

         if (var3 == 0.0 && Double.doubleToLongBits(var3) != Double.doubleToLongBits(var5)) {
            return false;
         }
      }

      return ScriptRuntime.shallowEq(var2, var1);
   }

   protected int applyDescriptorToAttributeBitset(int var1, ScriptableObject var2) {
      Object var3 = getProperty(var2, "enumerable");
      if (var3 != NOT_FOUND) {
         var1 = ScriptRuntime.toBoolean(var3) ? var1 & -3 : var1 | 2;
      }

      Object var4 = getProperty(var2, "writable");
      if (var4 != NOT_FOUND) {
         var1 = ScriptRuntime.toBoolean(var4) ? var1 & -2 : var1 | 1;
      }

      Object var5 = getProperty(var2, "configurable");
      if (var5 != NOT_FOUND) {
         var1 = ScriptRuntime.toBoolean(var5) ? var1 & -5 : var1 | 4;
      }

      return var1;
   }

   protected static boolean isDataDescriptor(ScriptableObject var0) {
      return hasProperty(var0, "value") || hasProperty(var0, "writable");
   }

   protected static boolean isAccessorDescriptor(ScriptableObject var0) {
      return hasProperty(var0, "get") || hasProperty(var0, "set");
   }

   protected boolean isGenericDescriptor(ScriptableObject var1) {
      return !isDataDescriptor(var1) && !isAccessorDescriptor(var1);
   }

   protected static Scriptable ensureScriptable(Object var0) {
      if (!(var0 instanceof Scriptable)) {
         throw ScriptRuntime.typeErrorById("msg.arg.not.object", ScriptRuntime.typeof(var0));
      } else {
         return (Scriptable)var0;
      }
   }

   protected static SymbolScriptable ensureSymbolScriptable(Object var0) {
      if (!(var0 instanceof SymbolScriptable)) {
         throw ScriptRuntime.typeErrorById("msg.object.not.symbolscriptable", ScriptRuntime.typeof(var0));
      } else {
         return (SymbolScriptable)var0;
      }
   }

   protected static ScriptableObject ensureScriptableObject(Object var0) {
      if (var0 instanceof ScriptableObject) {
         return (ScriptableObject)var0;
      } else if (var0 instanceof Delegator) {
         return (ScriptableObject)((Delegator)var0).getDelegee();
      } else {
         throw ScriptRuntime.typeErrorById("msg.arg.not.object", ScriptRuntime.typeof(var0));
      }
   }

   public void defineFunctionProperties(String[] var1, Class<?> var2, int var3) {
      Method[] var4 = FunctionObject.getMethodList(var2);

      for (String var8 : var1) {
         Method var9 = FunctionObject.findSingleMethod(var4, var8);
         if (var9 == null) {
            throw Context.reportRuntimeErrorById("msg.method.not.found", var8, var2.getName());
         }

         FunctionObject var10 = new FunctionObject(var8, var9, this);
         this.defineProperty(var8, var10, var3);
      }
   }

   public static Scriptable getObjectPrototype(Scriptable var0) {
      return TopLevel.getBuiltinPrototype(getTopLevelScope(var0), TopLevel.Builtins.Object);
   }

   public static Scriptable getFunctionPrototype(Scriptable var0) {
      return TopLevel.getBuiltinPrototype(getTopLevelScope(var0), TopLevel.Builtins.Function);
   }

   public static Scriptable getGeneratorFunctionPrototype(Scriptable var0) {
      return TopLevel.getBuiltinPrototype(getTopLevelScope(var0), TopLevel.Builtins.GeneratorFunction);
   }

   public static Scriptable getArrayPrototype(Scriptable var0) {
      return TopLevel.getBuiltinPrototype(getTopLevelScope(var0), TopLevel.Builtins.Array);
   }

   public static Scriptable getClassPrototype(Scriptable var0, String var1) {
      var0 = getTopLevelScope(var0);
      Object var2 = getProperty(var0, var1);
      Object var3;
      if (var2 instanceof BaseFunction) {
         var3 = ((BaseFunction)var2).getPrototypeProperty();
      } else {
         if (!(var2 instanceof Scriptable)) {
            return null;
         }

         Scriptable var4 = (Scriptable)var2;
         var3 = var4.get("prototype", var4);
      }

      return var3 instanceof Scriptable ? (Scriptable)var3 : null;
   }

   public static Scriptable getTopLevelScope(Scriptable var0) {
      while (true) {
         Scriptable var1 = var0.getParentScope();
         if (var1 == null) {
            return var0;
         }

         var0 = var1;
      }
   }

   public boolean isExtensible() {
      return this.isExtensible;
   }

   public void preventExtensions() {
      this.isExtensible = false;
   }

   public void sealObject() {
      if (!this.isSealed) {
         long var1 = this.slotMap.readLock();

         try {
            for (Slot var4 : this.slotMap) {
               Object var5 = var4.value;
               if (var5 instanceof LazilyLoadedCtor) {
                  LazilyLoadedCtor var6 = (LazilyLoadedCtor)var5;

                  try {
                     var6.init();
                  } finally {
                     var4.value = var6.getValue();
                  }
               }
            }

            this.isSealed = true;
         } finally {
            this.slotMap.unlockRead(var1);
         }
      }
   }

   public final boolean isSealed() {
      return this.isSealed;
   }

   private void checkNotSealed(Object var1, int var2) {
      if (this.isSealed()) {
         String var3 = var1 != null ? var1.toString() : Integer.toString(var2);
         throw Context.reportRuntimeErrorById("msg.modify.sealed", var3);
      }
   }

   public static Object getProperty(Scriptable var0, String var1) {
      Scriptable var2 = var0;

      Object var3;
      do {
         var3 = var0.get(var1, var2);
         if (var3 != Scriptable.NOT_FOUND) {
            break;
         }

         var0 = var0.getPrototype();
      } while (var0 != null);

      return var3;
   }

   public static Object getProperty(Scriptable var0, Symbol var1) {
      Scriptable var2 = var0;

      Object var3;
      do {
         var3 = ensureSymbolScriptable(var0).get(var1, var2);
         if (var3 != Scriptable.NOT_FOUND) {
            break;
         }

         var0 = var0.getPrototype();
      } while (var0 != null);

      return var3;
   }

   public static <T> T getTypedProperty(Scriptable var0, int var1, Class<T> var2) {
      Object var3 = getProperty(var0, var1);
      if (var3 == Scriptable.NOT_FOUND) {
         var3 = null;
      }

      return (T)var2.cast(Context.jsToJava(var3, var2));
   }

   public static Object getProperty(Scriptable var0, int var1) {
      Scriptable var2 = var0;

      Object var3;
      do {
         var3 = var0.get(var1, var2);
         if (var3 != Scriptable.NOT_FOUND) {
            break;
         }

         var0 = var0.getPrototype();
      } while (var0 != null);

      return var3;
   }

   public static <T> T getTypedProperty(Scriptable var0, String var1, Class<T> var2) {
      Object var3 = getProperty(var0, var1);
      if (var3 == Scriptable.NOT_FOUND) {
         var3 = null;
      }

      return (T)var2.cast(Context.jsToJava(var3, var2));
   }

   public static boolean hasProperty(Scriptable var0, String var1) {
      return null != getBase(var0, var1);
   }

   public static void redefineProperty(Scriptable var0, String var1, boolean var2) {
      Scriptable var3 = getBase(var0, var1);
      if (var3 != null) {
         if (var3 instanceof ConstProperties) {
            ConstProperties var4 = (ConstProperties)var3;
            if (var4.isConst(var1)) {
               throw ScriptRuntime.typeErrorById("msg.const.redecl", var1);
            }
         }

         if (var2) {
            throw ScriptRuntime.typeErrorById("msg.var.redecl", var1);
         }
      }
   }

   public static boolean hasProperty(Scriptable var0, int var1) {
      return null != getBase(var0, var1);
   }

   public static boolean hasProperty(Scriptable var0, Symbol var1) {
      return null != getBase(var0, var1);
   }

   public static void putProperty(Scriptable var0, String var1, Object var2) {
      Scriptable var3 = getBase(var0, var1);
      if (var3 == null) {
         var3 = var0;
      }

      var3.put(var1, var0, var2);
   }

   public static void putProperty(Scriptable var0, Symbol var1, Object var2) {
      Scriptable var3 = getBase(var0, var1);
      if (var3 == null) {
         var3 = var0;
      }

      ensureSymbolScriptable(var3).put(var1, var0, var2);
   }

   public static void putConstProperty(Scriptable var0, String var1, Object var2) {
      Scriptable var3 = getBase(var0, var1);
      if (var3 == null) {
         var3 = var0;
      }

      if (var3 instanceof ConstProperties) {
         ((ConstProperties)var3).putConst(var1, var0, var2);
      }
   }

   public static void putProperty(Scriptable var0, int var1, Object var2) {
      Scriptable var3 = getBase(var0, var1);
      if (var3 == null) {
         var3 = var0;
      }

      var3.put(var1, var0, var2);
   }

   public static boolean deleteProperty(Scriptable var0, String var1) {
      Scriptable var2 = getBase(var0, var1);
      if (var2 == null) {
         return true;
      }

      var2.delete(var1);
      return !var2.has(var1, var0);
   }

   public static boolean deleteProperty(Scriptable var0, int var1) {
      Scriptable var2 = getBase(var0, var1);
      if (var2 == null) {
         return true;
      }

      var2.delete(var1);
      return !var2.has(var1, var0);
   }

   public static Object[] getPropertyIds(Scriptable var0) {
      if (var0 == null) {
         return ScriptRuntime.emptyArgs;
      }

      Object[] var1 = var0.getIds();
      ObjToIntMap var2 = null;

      while (true) {
         var0 = var0.getPrototype();
         if (var0 == null) {
            if (var2 != null) {
               var1 = var2.getKeys();
            }

            return var1;
         }

         Object[] var3 = var0.getIds();
         if (var3.length != 0) {
            if (var2 == null) {
               if (var1.length == 0) {
                  var1 = var3;
                  continue;
               }

               var2 = new ObjToIntMap(var1.length + var3.length);

               for (int var4 = 0; var4 != var1.length; var4++) {
                  var2.intern(var1[var4]);
               }

               var1 = null;
            }

            for (int var5 = 0; var5 != var3.length; var5++) {
               var2.intern(var3[var5]);
            }
         }
      }
   }

   public static Object callMethod(Scriptable var0, String var1, Object[] var2) {
      return callMethod(null, var0, var1, var2);
   }

   public static Object callMethod(Context var0, Scriptable var1, String var2, Object[] var3) {
      Object var4 = getProperty(var1, var2);
      if (!(var4 instanceof Function)) {
         throw ScriptRuntime.notFunctionError(var1, var2);
      }

      Function var5 = (Function)var4;
      Scriptable var6 = getTopLevelScope(var1);
      return var0 != null ? var5.call(var0, var6, var1, var3) : Context.call(null, var5, var6, var1, var3);
   }

   static Scriptable getBase(Scriptable var0, String var1) {
      Scriptable var2 = var0;

      while (!var2.has(var1, var0)) {
         var2 = var2.getPrototype();
         if (var2 == null) {
            break;
         }
      }

      return var2;
   }

   static Scriptable getBase(Scriptable var0, int var1) {
      Scriptable var2 = var0;

      while (!var2.has(var1, var0)) {
         var2 = var2.getPrototype();
         if (var2 == null) {
            break;
         }
      }

      return var2;
   }

   private static Scriptable getBase(Scriptable var0, Symbol var1) {
      Scriptable var2 = var0;

      while (!ensureSymbolScriptable(var2).has(var1, var0)) {
         var2 = var2.getPrototype();
         if (var2 == null) {
            break;
         }
      }

      return var2;
   }

   public final Object getAssociatedValue(Object var1) {
      Map var2 = this.associatedValues;
      return var2 == null ? null : var2.get(var1);
   }

   public static Object getTopScopeValue(Scriptable var0, Object var1) {
      var0 = getTopLevelScope(var0);

      do {
         if (var0 instanceof ScriptableObject) {
            ScriptableObject var2 = (ScriptableObject)var0;
            Object var3 = var2.getAssociatedValue(var1);
            if (var3 != null) {
               return var3;
            }
         }

         var0 = var0.getPrototype();
      } while (var0 != null);

      return null;
   }

   public final synchronized Object associateValue(Object var1, Object var2) {
      if (var2 == null) {
         throw new IllegalArgumentException();
      }

      Map var3 = this.associatedValues;
      if (var3 == null) {
         var3 = new HashMap();
         this.associatedValues = var3;
      }

      return Kit.initHash(var3, var1, var2);
   }

   private boolean putImpl(Object var1, int var2, Scriptable var3, Object var4) {
      return this.putImpl(var1, var2, var3, var4, Context.isCurrentContextStrict());
   }

   boolean putImpl(Object var1, int var2, Scriptable var3, Object var4, boolean var5) {
      Slot var6;
      if (this != var3) {
         var6 = this.slotMap.query(var1, var2);
         if (!this.isExtensible && (var6 == null || !(var6 instanceof AccessorSlot) && (var6.getAttributes() & 1) != 0) && var5) {
            throw ScriptRuntime.typeErrorById("msg.not.extensible");
         }

         if (var6 == null) {
            return false;
         }
      } else if (!this.isExtensible) {
         var6 = this.slotMap.query(var1, var2);
         if ((var6 == null || !(var6 instanceof AccessorSlot) && (var6.getAttributes() & 1) != 0) && var5) {
            throw ScriptRuntime.typeErrorById("msg.not.extensible");
         }

         if (var6 == null) {
            return true;
         }
      } else {
         if (this.isSealed) {
            this.checkNotSealed(var1, var2);
         }

         var6 = this.slotMap.modify(var1, var2, 0);
      }

      return var6.setValue(var4, this, var3, var5);
   }

   private boolean putConstImpl(String var1, int var2, Scriptable var3, Object var4, int var5) {
      assert var5 != 0;
      if (!this.isExtensible) {
         Context var6 = Context.getContext();
         if (var6.isStrictMode()) {
            throw ScriptRuntime.typeErrorById("msg.not.extensible");
         }
      }

      Slot var8;
      if (this != var3) {
         var8 = this.slotMap.query(var1, var2);
         if (var8 == null) {
            return false;
         }
      } else {
         if (this.isExtensible()) {
            this.checkNotSealed(var1, var2);
            var8 = this.slotMap.modify(var1, var2, 13);
            int var7 = var8.getAttributes();
            if ((var7 & 1) == 0) {
               throw Context.reportRuntimeErrorById("msg.var.redecl", var1);
            }

            if ((var7 & 8) != 0) {
               var8.value = var4;
               if (var5 != 8) {
                  var8.setAttributes(var7 & -9);
               }
            }

            return true;
         }

         var8 = this.slotMap.query(var1, var2);
         if (var8 == null) {
            return true;
         }
      }

      return var8.setValue(var4, this, var3);
   }

   private Slot getAttributeSlot(String var1, int var2) {
      Slot var3 = this.slotMap.query(var1, var2);
      if (var3 == null) {
         String var4 = var1 != null ? var1 : Integer.toString(var2);
         throw Context.reportRuntimeErrorById("msg.prop.not.found", var4);
      } else {
         return var3;
      }
   }

   private Slot getAttributeSlot(Symbol var1) {
      Slot var2 = this.slotMap.query(var1, 0);
      if (var2 == null) {
         throw Context.reportRuntimeErrorById("msg.prop.not.found", var1);
      } else {
         return var2;
      }
   }

   Object[] getIds(boolean var1, boolean var2) {
      int var4 = this.externalData == null ? 0 : this.externalData.getArrayLength();
      Object[] var3;
      if (var4 == 0) {
         var3 = ScriptRuntime.emptyArgs;
      } else {
         var3 = new Object[var4];

         for (int var5 = 0; var5 < var4; var5++) {
            var3[var5] = var5;
         }
      }

      if (this.slotMap.isEmpty()) {
         return var3;
      }

      int var14 = var4;
      long var6 = this.slotMap.readLock();

      try {
         for (Slot var9 : this.slotMap) {
            if ((var1 || (var9.getAttributes() & 2) == 0) && (var2 || !(var9.name instanceof Symbol))) {
               if (var14 == var4) {
                  Object[] var10 = var3;
                  var3 = new Object[this.slotMap.dirtySize() + var4];
                  if (var10 != null) {
                     System.arraycopy(var10, 0, var3, 0, var4);
                  }
               }

               var3[var14++] = var9.name != null ? var9.name : var9.indexOrHash;
            }
         }
      } finally {
         this.slotMap.unlockRead(var6);
      }

      Object[] var15;
      if (var14 == var3.length + var4) {
         var15 = var3;
      } else {
         var15 = new Object[var14];
         System.arraycopy(var3, 0, var15, 0, var14);
      }

      Context var16 = Context.getCurrentContext();
      if (var16 != null && var16.hasFeature(16)) {
         Arrays.sort(var15, KEY_COMPARATOR);
      }

      return var15;
   }

   private void writeObject(ObjectOutputStream var1) throws IOException {
      var1.defaultWriteObject();
      long var2 = this.slotMap.readLock();

      try {
         int var4 = this.slotMap.dirtySize();
         if (var4 == 0) {
            var1.writeInt(0);
         } else {
            var1.writeInt(var4);

            for (Slot var6 : this.slotMap) {
               var1.writeObject(var6);
            }
         }
      } finally {
         this.slotMap.unlockRead(var2);
      }
   }

   private void readObject(ObjectInputStream var1) throws IOException, ClassNotFoundException {
      var1.defaultReadObject();
      int var2 = var1.readInt();
      this.slotMap = createSlotMap(var2);

      for (int var3 = 0; var3 < var2; var3++) {
         Slot var4 = (Slot)var1.readObject();
         this.slotMap.add(var4);
      }
   }

   protected ScriptableObject getOwnPropertyDescriptor(Context var1, Object var2) {
      Slot var3 = this.querySlot(var1, var2);
      return var3 == null ? null : var3.getPropertyDescriptor(var1, this);
   }

   protected Slot querySlot(Context var1, Object var2) {
      if (var2 instanceof Symbol) {
         return this.slotMap.query(var2, 0);
      }

      ScriptRuntime.StringIdOrIndex var3 = ScriptRuntime.toStringIdOrIndex(var2);
      return var3.stringId == null ? this.slotMap.query(null, var3.index) : this.slotMap.query(var3.stringId, 0);
   }

   public int size() {
      return this.slotMap.size();
   }

   public boolean isEmpty() {
      return this.slotMap.isEmpty();
   }

   public Object get(Object var1) {
      Object var2 = null;
      if (var1 instanceof String) {
         var2 = this.get((String)var1, this);
      } else if (var1 instanceof Symbol) {
         var2 = this.get((Symbol)var1, this);
      } else if (var1 instanceof Number) {
         var2 = this.get(((Number)var1).intValue(), this);
      }

      if (var2 == Scriptable.NOT_FOUND || var2 == Undefined.instance) {
         return null;
      } else {
         return var2 instanceof Wrapper ? ((Wrapper)var2).unwrap() : var2;
      }
   }

   static {
      try {
         GET_ARRAY_LENGTH = ScriptableObject.class.getMethod("getExternalArrayLength");
      } catch (NoSuchMethodException var1) {
         throw new RuntimeException(var1);
      }

      KEY_COMPARATOR = new ScriptableObject.KeyComparator();
   }

   public static final class KeyComparator implements Serializable, Comparator<Object> {
      private static final long serialVersionUID = 6411335891523988149L;

      @Override
      public int compare(Object var1, Object var2) {
         if (var1 instanceof Integer) {
            return var2 instanceof Integer ? ((Integer)var1).compareTo((Integer)var2) : -1;
         } else {
            return var2 instanceof Integer ? 1 : 0;
         }
      }
   }
}
