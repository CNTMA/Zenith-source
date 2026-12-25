package org.mozilla.javascript;

import java.util.AbstractCollection;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.Map.Entry;

public class NativeObject extends IdScriptableObject implements Map {
   private static final long serialVersionUID = -6345305608474346996L;
   private static final Object OBJECT_TAG = "Object";
   private static final int ConstructorId_getPrototypeOf = -1;
   private static final int ConstructorId_keys = -2;
   private static final int ConstructorId_getOwnPropertyNames = -3;
   private static final int ConstructorId_getOwnPropertyDescriptor = -4;
   private static final int ConstructorId_getOwnPropertyDescriptors = -5;
   private static final int ConstructorId_defineProperty = -6;
   private static final int ConstructorId_isExtensible = -7;
   private static final int ConstructorId_preventExtensions = -8;
   private static final int ConstructorId_defineProperties = -9;
   private static final int ConstructorId_create = -10;
   private static final int ConstructorId_isSealed = -11;
   private static final int ConstructorId_isFrozen = -12;
   private static final int ConstructorId_seal = -13;
   private static final int ConstructorId_freeze = -14;
   private static final int ConstructorId_getOwnPropertySymbols = -15;
   private static final int ConstructorId_assign = -16;
   private static final int ConstructorId_is = -17;
   private static final int ConstructorId_setPrototypeOf = -18;
   private static final int ConstructorId_entries = -19;
   private static final int ConstructorId_fromEntries = -20;
   private static final int ConstructorId_values = -21;
   private static final int ConstructorId_hasOwn = -22;
   private static final int Id_constructor = 1;
   private static final int Id_toString = 2;
   private static final int Id_toLocaleString = 3;
   private static final int Id_valueOf = 4;
   private static final int Id_hasOwnProperty = 5;
   private static final int Id_propertyIsEnumerable = 6;
   private static final int Id_isPrototypeOf = 7;
   private static final int Id_toSource = 8;
   private static final int Id___defineGetter__ = 9;
   private static final int Id___defineSetter__ = 10;
   private static final int Id___lookupGetter__ = 11;
   private static final int Id___lookupSetter__ = 12;
   private static final int MAX_PROTOTYPE_ID = 12;

   static void init(Scriptable var0, boolean var1) {
      NativeObject var2 = new NativeObject();
      var2.exportAsJSClass(12, var0, var1);
   }

   @Override
   public String getClassName() {
      return "Object";
   }

   @Override
   public String toString() {
      return ScriptRuntime.defaultObjectToString(this);
   }

   @Override
   protected void fillConstructorProperties(IdFunctionObject var1) {
      this.addIdFunctionProperty(var1, OBJECT_TAG, -1, "getPrototypeOf", 1);
      if (Context.getCurrentContext().version >= 200) {
         this.addIdFunctionProperty(var1, OBJECT_TAG, -18, "setPrototypeOf", 2);
         this.addIdFunctionProperty(var1, OBJECT_TAG, -19, "entries", 1);
         this.addIdFunctionProperty(var1, OBJECT_TAG, -20, "fromEntries", 1);
         this.addIdFunctionProperty(var1, OBJECT_TAG, -21, "values", 1);
         this.addIdFunctionProperty(var1, OBJECT_TAG, -22, "hasOwn", 1);
      }

      this.addIdFunctionProperty(var1, OBJECT_TAG, -2, "keys", 1);
      this.addIdFunctionProperty(var1, OBJECT_TAG, -3, "getOwnPropertyNames", 1);
      this.addIdFunctionProperty(var1, OBJECT_TAG, -15, "getOwnPropertySymbols", 1);
      this.addIdFunctionProperty(var1, OBJECT_TAG, -4, "getOwnPropertyDescriptor", 2);
      this.addIdFunctionProperty(var1, OBJECT_TAG, -5, "getOwnPropertyDescriptors", 1);
      this.addIdFunctionProperty(var1, OBJECT_TAG, -6, "defineProperty", 3);
      this.addIdFunctionProperty(var1, OBJECT_TAG, -7, "isExtensible", 1);
      this.addIdFunctionProperty(var1, OBJECT_TAG, -8, "preventExtensions", 1);
      this.addIdFunctionProperty(var1, OBJECT_TAG, -9, "defineProperties", 2);
      this.addIdFunctionProperty(var1, OBJECT_TAG, -10, "create", 2);
      this.addIdFunctionProperty(var1, OBJECT_TAG, -11, "isSealed", 1);
      this.addIdFunctionProperty(var1, OBJECT_TAG, -12, "isFrozen", 1);
      this.addIdFunctionProperty(var1, OBJECT_TAG, -13, "seal", 1);
      this.addIdFunctionProperty(var1, OBJECT_TAG, -14, "freeze", 1);
      this.addIdFunctionProperty(var1, OBJECT_TAG, -16, "assign", 2);
      this.addIdFunctionProperty(var1, OBJECT_TAG, -17, "is", 2);
      super.fillConstructorProperties(var1);
   }

   @Override
   protected void initPrototypeId(int var1) {
      String var2;
      byte var3;
      switch (var1) {
         case 1:
            var3 = 1;
            var2 = "constructor";
            break;
         case 2:
            var3 = 0;
            var2 = "toString";
            break;
         case 3:
            var3 = 0;
            var2 = "toLocaleString";
            break;
         case 4:
            var3 = 0;
            var2 = "valueOf";
            break;
         case 5:
            var3 = 1;
            var2 = "hasOwnProperty";
            break;
         case 6:
            var3 = 1;
            var2 = "propertyIsEnumerable";
            break;
         case 7:
            var3 = 1;
            var2 = "isPrototypeOf";
            break;
         case 8:
            var3 = 0;
            var2 = "toSource";
            break;
         case 9:
            var3 = 2;
            var2 = "__defineGetter__";
            break;
         case 10:
            var3 = 2;
            var2 = "__defineSetter__";
            break;
         case 11:
            var3 = 1;
            var2 = "__lookupGetter__";
            break;
         case 12:
            var3 = 1;
            var2 = "__lookupSetter__";
            break;
         default:
            throw new IllegalArgumentException(String.valueOf(var1));
      }

      this.initPrototypeMethod(OBJECT_TAG, var1, var2, var3);
   }

   @Override
   public Object execIdCall(IdFunctionObject var1, Context var2, Scriptable var3, Scriptable var4, Object[] var5) {
      if (!var1.hasTag(OBJECT_TAG)) {
         return super.execIdCall(var1, var2, var3, var4, var5);
      }

      int var6 = var1.methodId();
      switch (var6) {
         case -22:
            Object var50 = var5.length < 1 ? Undefined.instance : var5[0];
            Object var73 = var5.length < 2 ? Undefined.instance : var5[1];
            return AbstractEcmaObjectOperations.hasOwnProperty(var2, var50, var73);
         case -21:
            Object var49 = var5.length < 1 ? Undefined.instance : var5[0];
            Scriptable var72 = getCompatibleObject(var2, var3, var49);
            Object[] var87 = var72.getIds();
            int var100 = 0;

            for (int var109 = 0; var109 < var87.length; var109++) {
               if (var87[var109] instanceof Integer) {
                  int var115 = (Integer)var87[var109];
                  if (var72.has(var115, var72) && this.isEnumerable(var115, var72)) {
                     var87[var100++] = var72.get(var115, var72);
                  }
               } else {
                  String var116 = ScriptRuntime.toString(var87[var109]);
                  if (var72.has(var116, var72) && this.isEnumerable(var116, var72)) {
                     var87[var100++] = var72.get(var116, var72);
                  }
               }
            }

            if (var100 != var87.length) {
               var87 = Arrays.copyOf(var87, var100);
            }

            return var2.newArray(var3, var87);
         case -20:
            Object var47 = var5.length < 1 ? Undefined.instance : var5[0];
            var47 = getCompatibleObject(var2, var3, var47);
            Scriptable var71 = var2.newObject(var3);
            ScriptRuntime.loadFromIterable(var2, var3, var47, (var1x, var2x) -> {
               if (var1x instanceof Integer) {
                  var71.put((Integer)var1x, var71, var2x);
               } else if (var1x instanceof Symbol && var71 instanceof SymbolScriptable) {
                  ((SymbolScriptable)var71).put((Symbol)var1x, var71, var2x);
               } else {
                  var71.put(ScriptRuntime.toString(var1x), var71, var2x);
               }
            });
            return var71;
         case -19:
            Object var46 = var5.length < 1 ? Undefined.instance : var5[0];
            Scriptable var70 = getCompatibleObject(var2, var3, var46);
            Object[] var86 = var70.getIds();
            int var99 = 0;

            for (int var108 = 0; var108 < var86.length; var108++) {
               if (var86[var108] instanceof Integer) {
                  int var113 = (Integer)var86[var108];
                  if (var70.has(var113, var70) && this.isEnumerable(var113, var70)) {
                     String var119 = ScriptRuntime.toString(var86[var108]);
                     Object[] var123 = new Object[]{var119, var70.get(var113, var70)};
                     var86[var99++] = var2.newArray(var3, var123);
                  }
               } else {
                  String var114 = ScriptRuntime.toString(var86[var108]);
                  if (var70.has(var114, var70) && this.isEnumerable(var114, var70)) {
                     Object[] var120 = new Object[]{var114, var70.get(var114, var70)};
                     var86[var99++] = var2.newArray(var3, var120);
                  }
               }
            }

            if (var99 != var86.length) {
               var86 = Arrays.copyOf(var86, var99);
            }

            return var2.newArray(var3, var86);
         case -18:
            if (var5.length < 2) {
               throw ScriptRuntime.typeErrorById("msg.method.missing.parameter", "Object.setPrototypeOf", "2", Integer.toString(var5.length));
            } else {
               Scriptable var45 = var5[1] == null ? null : ensureScriptable(var5[1]);
               if (var45 instanceof Symbol) {
                  throw ScriptRuntime.typeErrorById("msg.arg.not.object", ScriptRuntime.typeof(var45));
               } else {
                  Object var69 = var5[0];
                  if (var2.getLanguageVersion() >= 200) {
                     ScriptRuntimeES6.requireObjectCoercible(var2, var69, var1);
                  }

                  if (!(var69 instanceof ScriptableObject)) {
                     return var69;
                  } else {
                     ScriptableObject var85 = (ScriptableObject)var69;
                     if (!var85.isExtensible()) {
                        throw ScriptRuntime.typeErrorById("msg.not.extensible");
                     } else {
                        for (Scriptable var98 = var45; var98 != null; var98 = var98.getPrototype()) {
                           if (var98 == var85) {
                              throw ScriptRuntime.typeErrorById("msg.object.cyclic.prototype", var85.getClass().getSimpleName());
                           }
                        }

                        var85.setPrototype(var45);
                        return var85;
                     }
                  }
               }
            }
         case -17:
            Object var44 = var5.length < 1 ? Undefined.instance : var5[0];
            Object var68 = var5.length < 2 ? Undefined.instance : var5[1];
            return ScriptRuntime.wrapBoolean(ScriptRuntime.same(var44, var68));
         case -16:
            Scriptable var43;
            if (var5.length > 0) {
               var43 = ScriptRuntime.toObject(var2, var3, var5[0]);
            } else {
               var43 = ScriptRuntime.toObject(var2, var3, Undefined.instance);
            }

            int var67 = 1;

            for (; var67 < var5.length; var67++) {
               if (var5[var67] != null && !Undefined.isUndefined(var5[var67])) {
                  Scriptable var84 = ScriptRuntime.toObject(var2, var3, var5[var67]);
                  Object[] var97 = var84.getIds();

                  for (Object var122 : var97) {
                     if (var122 instanceof Integer) {
                        int var125 = (Integer)var122;
                        if (var84.has(var125, var84) && this.isEnumerable(var125, var84)) {
                           Object var16 = var84.get(var125, var84);
                           AbstractEcmaObjectOperations.put(var2, var43, var125, var16, true);
                        }
                     } else {
                        String var126 = ScriptRuntime.toString(var122);
                        if (var84.has(var126, var84) && this.isEnumerable(var126, var84)) {
                           Object var127 = var84.get(var126, var84);
                           AbstractEcmaObjectOperations.put(var2, var43, var126, var127, true);
                        }
                     }
                  }
               }
            }

            return var43;
         case -15:
            Object var42 = var5.length < 1 ? Undefined.instance : var5[0];
            Scriptable var66 = getCompatibleObject(var2, var3, var42);
            ScriptableObject var83 = ensureScriptableObject(var66);
            Object[] var96 = var83.getIds(true, true);
            ArrayList var106 = new ArrayList();

            for (Object var124 : var96) {
               if (var124 instanceof Symbol) {
                  var106.add(var124);
               }
            }

            return var2.newArray(var3, var106.toArray());
         case -14:
            Object var41 = var5.length < 1 ? Undefined.instance : var5[0];
            if (var2.getLanguageVersion() >= 200 && !(var41 instanceof ScriptableObject)) {
               return var41;
            }

            AbstractEcmaObjectOperations.setIntegrityLevel(var2, var41, AbstractEcmaObjectOperations.INTEGRITY_LEVEL.FROZEN);
            return var41;
         case -13:
            Object var40 = var5.length < 1 ? Undefined.instance : var5[0];
            if (var2.getLanguageVersion() >= 200 && !(var40 instanceof ScriptableObject)) {
               return var40;
            }

            AbstractEcmaObjectOperations.setIntegrityLevel(var2, var40, AbstractEcmaObjectOperations.INTEGRITY_LEVEL.SEALED);
            return var40;
         case -12:
            Object var39 = var5.length < 1 ? Undefined.instance : var5[0];
            if (var2.getLanguageVersion() >= 200 && !(var39 instanceof ScriptableObject)) {
               return Boolean.TRUE;
            }

            return AbstractEcmaObjectOperations.testIntegrityLevel(var2, var39, AbstractEcmaObjectOperations.INTEGRITY_LEVEL.FROZEN);
         case -11:
            Object var38 = var5.length < 1 ? Undefined.instance : var5[0];
            if (var2.getLanguageVersion() >= 200 && !(var38 instanceof ScriptableObject)) {
               return Boolean.TRUE;
            }

            return AbstractEcmaObjectOperations.testIntegrityLevel(var2, var38, AbstractEcmaObjectOperations.INTEGRITY_LEVEL.SEALED);
         case -10:
            Object var37 = var5.length < 1 ? Undefined.instance : var5[0];
            Scriptable var65 = var37 == null ? null : ensureScriptable(var37);
            NativeObject var82 = new NativeObject();
            var82.setParentScope(var3);
            var82.setPrototype(var65);
            if (var5.length > 1 && !Undefined.isUndefined(var5[1])) {
               Scriptable var95 = Context.toObject(var5[1], var3);
               var82.defineOwnProperties(var2, ensureScriptableObject(var95));
            }

            return var82;
         case -9:
            Object var36 = var5.length < 1 ? Undefined.instance : var5[0];
            ScriptableObject var64 = ensureScriptableObject(var36);
            Object var81 = var5.length < 2 ? Undefined.instance : var5[1];
            Scriptable var94 = Context.toObject(var81, var3);
            var64.defineOwnProperties(var2, ensureScriptableObject(var94));
            return var64;
         case -8:
            Object var35 = var5.length < 1 ? Undefined.instance : var5[0];
            if (var2.getLanguageVersion() >= 200 && !(var35 instanceof ScriptableObject)) {
               return var35;
            }

            ScriptableObject var63 = ensureScriptableObject(var35);
            var63.preventExtensions();
            return var63;
         case -7:
            Object var34 = var5.length < 1 ? Undefined.instance : var5[0];
            if (var2.getLanguageVersion() >= 200 && !(var34 instanceof ScriptableObject)) {
               return Boolean.FALSE;
            }

            ScriptableObject var62 = ensureScriptableObject(var34);
            return var62.isExtensible();
         case -6:
            Object var33 = var5.length < 1 ? Undefined.instance : var5[0];
            ScriptableObject var61 = ensureScriptableObject(var33);
            Object var80 = var5.length < 2 ? Undefined.instance : var5[1];
            Object var93 = var5.length < 3 ? Undefined.instance : var5[2];
            ScriptableObject var105 = ensureScriptableObject(var93);
            var61.defineOwnProperty(var2, var80, var105);
            return var61;
         case -5:
            Object var32 = var5.length < 1 ? Undefined.instance : var5[0];
            Scriptable var60 = getCompatibleObject(var2, var3, var32);
            ScriptableObject var79 = ensureScriptableObject(var60);
            ScriptableObject var92 = (ScriptableObject)var2.newObject(var3);

            for (Object var14 : var79.getIds(true, true)) {
               ScriptableObject var15 = var79.getOwnPropertyDescriptor(var2, var14);
               if (var15 != null) {
                  if (var14 instanceof Symbol) {
                     var92.put((Symbol)var14, var92, var15);
                  } else if (var14 instanceof Integer) {
                     var92.put((Integer)var14, var92, var15);
                  } else {
                     var92.put(ScriptRuntime.toString(var14), var92, var15);
                  }
               }
            }

            return var92;
         case -4:
            Object var31 = var5.length < 1 ? Undefined.instance : var5[0];
            Scriptable var59 = getCompatibleObject(var2, var3, var31);
            ScriptableObject var78 = ensureScriptableObject(var59);
            Object var91 = var5.length < 2 ? Undefined.instance : var5[1];
            ScriptableObject var103 = var78.getOwnPropertyDescriptor(var2, var91);
            return var103 == null ? Undefined.instance : var103;
         case -3:
            Object var30 = var5.length < 1 ? Undefined.instance : var5[0];
            Scriptable var58 = getCompatibleObject(var2, var3, var30);
            ScriptableObject var77 = ensureScriptableObject(var58);
            Object[] var90 = var77.getIds(true, false);

            for (int var102 = 0; var102 < var90.length; var102++) {
               var90[var102] = ScriptRuntime.toString(var90[var102]);
            }

            return var2.newArray(var3, var90);
         case -2:
            Object var29 = var5.length < 1 ? Undefined.instance : var5[0];
            Scriptable var57 = getCompatibleObject(var2, var3, var29);
            Object[] var76 = var57.getIds();

            for (int var89 = 0; var89 < var76.length; var89++) {
               var76[var89] = ScriptRuntime.toString(var76[var89]);
            }

            return var2.newArray(var3, var76);
         case -1:
            Object var28 = var5.length < 1 ? Undefined.instance : var5[0];
            Scriptable var56 = getCompatibleObject(var2, var3, var28);
            return var56.getPrototype();
         case 0:
         default:
            throw new IllegalArgumentException(String.valueOf(var6));
         case 1:
            if (var4 != null) {
               return var1.construct(var2, var3, var5);
            } else {
               if (var5.length != 0 && var5[0] != null && !Undefined.isUndefined(var5[0])) {
                  return ScriptRuntime.toObject(var2, var3, var5[0]);
               }

               return var2.newObject(var3);
            }
         case 2:
            if (var2.hasFeature(4)) {
               String var27 = ScriptRuntime.defaultObjectToSource(var2, var3, var4, var5);
               int var55 = var27.length();
               if (var55 != 0 && var27.charAt(0) == '(' && var27.charAt(var55 - 1) == ')') {
                  var27 = var27.substring(1, var55 - 1);
               }

               return var27;
            }

            return ScriptRuntime.defaultObjectToString(var4);
         case 3:
            if (var4 == null) {
               throw ScriptRuntime.notFunctionError(null);
            } else {
               Object var26 = ScriptableObject.getProperty(var4, "toString");
               if (!(var26 instanceof Callable)) {
                  throw ScriptRuntime.notFunctionError(var26);
               }

               Callable var54 = (Callable)var26;
               return var54.call(var2, var3, var4, ScriptRuntime.emptyArgs);
            }
         case 4:
            if (var2.getLanguageVersion() >= 180 && (var4 == null || Undefined.isUndefined(var4))) {
               throw ScriptRuntime.typeErrorById("msg." + (var4 == null ? "null" : "undef") + ".to.object");
            }

            return var4;
         case 5:
            if (var2.getLanguageVersion() < 180 || var4 != null && !Undefined.isUndefined(var4)) {
               Object var25 = var5.length < 1 ? Undefined.instance : var5[0];
               return AbstractEcmaObjectOperations.hasOwnProperty(var2, var4, var25);
            }

            throw ScriptRuntime.typeErrorById("msg." + (var4 == null ? "null" : "undef") + ".to.object");
         case 6:
            if (var2.getLanguageVersion() < 180 || var4 != null && !Undefined.isUndefined(var4)) {
               Object var53 = var5.length < 1 ? Undefined.instance : var5[0];
               boolean var22;
               if (var53 instanceof Symbol) {
                  var22 = ((SymbolScriptable)var4).has((Symbol)var53, var4);
                  var22 = var22 && this.isEnumerable((Symbol)var53, var4);
               } else {
                  ScriptRuntime.StringIdOrIndex var75 = ScriptRuntime.toStringIdOrIndex(var53);

                  try {
                     if (var75.stringId == null) {
                        var22 = var4.has(var75.index, var4);
                        var22 = var22 && this.isEnumerable(var75.index, var4);
                     } else {
                        var22 = var4.has(var75.stringId, var4);
                        var22 = var22 && this.isEnumerable(var75.stringId, var4);
                     }
                  } catch (EvaluatorException var17) {
                     if (!var17.getMessage()
                        .startsWith(ScriptRuntime.getMessageById("msg.prop.not.found", var75.stringId == null ? Integer.toString(var75.index) : var75.stringId))
                        )
                      {
                        throw var17;
                     }

                     var22 = false;
                  }
               }

               return ScriptRuntime.wrapBoolean(var22);
            }

            throw ScriptRuntime.typeErrorById("msg." + (var4 == null ? "null" : "undef") + ".to.object");
         case 7:
            if (var2.getLanguageVersion() < 180 || var4 != null && !Undefined.isUndefined(var4)) {
               boolean var20 = false;
               if (var5.length != 0 && var5[0] instanceof Scriptable) {
                  Scriptable var52 = (Scriptable)var5[0];

                  do {
                     var52 = var52.getPrototype();
                     if (var52 == var4) {
                        var20 = true;
                        break;
                     }
                  } while (var52 != null);
               }

               return ScriptRuntime.wrapBoolean(var20);
            }

            throw ScriptRuntime.typeErrorById("msg." + (var4 == null ? "null" : "undef") + ".to.object");
         case 8:
            return ScriptRuntime.defaultObjectToSource(var2, var3, var4, var5);
         case 9:
         case 10:
            if (var5.length >= 2 && var5[1] instanceof Callable) {
               if (!(var4 instanceof ScriptableObject)) {
                  throw Context.reportRuntimeErrorById("msg.extend.scriptable", var4 == null ? "null" : var4.getClass().getName(), String.valueOf(var5[0]));
               }

               ScriptableObject var19 = (ScriptableObject)var4;
               ScriptRuntime.StringIdOrIndex var51 = ScriptRuntime.toStringIdOrIndex(var5[0]);
               int var74 = var51.stringId != null ? 0 : var51.index;
               Callable var88 = (Callable)var5[1];
               boolean var101 = var6 == 10;
               var19.setGetterOrSetter(var51.stringId, var74, var88, var101);
               if (var19 instanceof NativeArray) {
                  ((NativeArray)var19).setDenseOnly(false);
               }

               return Undefined.instance;
            }

            Object var18 = var5.length >= 2 ? var5[1] : Undefined.instance;
            throw ScriptRuntime.notFunctionError(var18);
         case 11:
         case 12:
            if (var5.length >= 1 && var4 instanceof ScriptableObject) {
               ScriptableObject var7 = (ScriptableObject)var4;
               ScriptRuntime.StringIdOrIndex var8 = ScriptRuntime.toStringIdOrIndex(var5[0]);
               int var9 = var8.stringId != null ? 0 : var8.index;
               boolean var10 = var6 == 12;

               Object var11;
               while (true) {
                  var11 = var7.getGetterOrSetter(var8.stringId, var9, this, var10);
                  if (var11 != null) {
                     break;
                  }

                  Scriptable var12 = var7.getPrototype();
                  if (var12 == null || !(var12 instanceof ScriptableObject)) {
                     break;
                  }

                  var7 = (ScriptableObject)var12;
               }

               return var11 != null ? var11 : Undefined.instance;
            } else {
               return Undefined.instance;
            }
      }
   }

   private boolean isEnumerable(int var1, Object var2) {
      if (var2 instanceof ScriptableObject) {
         ScriptableObject var3 = (ScriptableObject)var2;
         int var4 = var3.getAttributes(var1);
         return (var4 & 2) == 0;
      } else {
         return true;
      }
   }

   private boolean isEnumerable(String var1, Object var2) {
      if (var2 instanceof ScriptableObject) {
         ScriptableObject var3 = (ScriptableObject)var2;
         int var4 = var3.getAttributes(var1);
         return (var4 & 2) == 0;
      } else {
         return true;
      }
   }

   private boolean isEnumerable(Symbol var1, Object var2) {
      if (var2 instanceof ScriptableObject) {
         ScriptableObject var3 = (ScriptableObject)var2;
         int var4 = var3.getAttributes(var1);
         return (var4 & 2) == 0;
      } else {
         return true;
      }
   }

   private static Scriptable getCompatibleObject(Context var0, Scriptable var1, Object var2) {
      if (var0.getLanguageVersion() >= 200) {
         Scriptable var3 = ScriptRuntime.toObject(var0, var1, var2);
         return ensureScriptable(var3);
      } else {
         return ensureScriptable(var2);
      }
   }

   @Override
   public boolean containsKey(Object var1) {
      if (var1 instanceof String) {
         return this.has((String)var1, this);
      } else {
         return var1 instanceof Number ? this.has(((Number)var1).intValue(), this) : false;
      }
   }

   @Override
   public boolean containsValue(Object var1) {
      for (Object var3 : this.values()) {
         if (var1 == var3 || var1 != null && var1.equals(var3)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public Object remove(Object var1) {
      Object var2 = this.get(var1);
      if (var1 instanceof String) {
         this.delete((String)var1);
      } else if (var1 instanceof Number) {
         this.delete(((Number)var1).intValue());
      }

      return var2;
   }

   @Override
   public Set<Object> keySet() {
      return new NativeObject.KeySet();
   }

   @Override
   public Collection<Object> values() {
      return new NativeObject.ValueCollection();
   }

   @Override
   public Set<Entry<Object, Object>> entrySet() {
      return new NativeObject.EntrySet();
   }

   @Override
   public Object put(Object var1, Object var2) {
      throw new UnsupportedOperationException();
   }

   @Override
   public void putAll(Map var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public void clear() {
      throw new UnsupportedOperationException();
   }

   @Override
   protected int findPrototypeId(String var1) {
      byte var2;
      switch (var1) {
         case "constructor":
            var2 = 1;
            break;
         case "toString":
            var2 = 2;
            break;
         case "toLocaleString":
            var2 = 3;
            break;
         case "valueOf":
            var2 = 4;
            break;
         case "hasOwnProperty":
            var2 = 5;
            break;
         case "propertyIsEnumerable":
            var2 = 6;
            break;
         case "isPrototypeOf":
            var2 = 7;
            break;
         case "toSource":
            var2 = 8;
            break;
         case "__defineGetter__":
            var2 = 9;
            break;
         case "__defineSetter__":
            var2 = 10;
            break;
         case "__lookupGetter__":
            var2 = 11;
            break;
         case "__lookupSetter__":
            var2 = 12;
            break;
         default:
            var2 = 0;
      }

      return var2;
   }

   class EntrySet extends AbstractSet<Entry<Object, Object>> {
      @Override
      public Iterator<Entry<Object, Object>> iterator() {
         return new Iterator<Entry<Object, Object>>() {
            Object[] ids = NativeObject.this.getIds();
            Object key = null;
            int index = 0;

            @Override
            public boolean hasNext() {
               return this.index < this.ids.length;
            }

            public Entry<Object, Object> next() {
               final Object var1 = this.key = this.ids[this.index++];
               final Object var2 = NativeObject.this.get(this.key);
               return new Entry<Object, Object>() {
                  @Override
                  public Object getKey() {
                     return var1;
                  }

                  @Override
                  public Object getValue() {
                     return var2;
                  }

                  @Override
                  public Object setValue(Object var1x) {
                     throw new UnsupportedOperationException();
                  }

                  @Override
                  public boolean equals(Object var1x) {
                     if (!(var1x instanceof Entry)) {
                        return false;
                     }

                     Entry var2x = (Entry)var1x;
                     return (var1 == null ? var2x.getKey() == null : var1.equals(var2x.getKey()))
                        && (var2 == null ? var2x.getValue() == null : var2.equals(var2x.getValue()));
                  }

                  @Override
                  public int hashCode() {
                     return (var1 == null ? 0 : var1.hashCode()) ^ (var2 == null ? 0 : var2.hashCode());
                  }

                  @Override
                  public String toString() {
                     return var1 + "=" + var2;
                  }
               };
            }

            @Override
            public void remove() {
               if (this.key == null) {
                  throw new IllegalStateException();
               }

               NativeObject.this.remove(this.key);
               this.key = null;
            }
         };
      }

      @Override
      public int size() {
         return NativeObject.this.size();
      }
   }

   class KeySet extends AbstractSet<Object> {
      @Override
      public boolean contains(Object var1) {
         return NativeObject.this.containsKey(var1);
      }

      @Override
      public Iterator<Object> iterator() {
         return new Iterator<Object>() {
            Object[] ids = NativeObject.this.getIds();
            Object key;
            int index = 0;

            @Override
            public boolean hasNext() {
               return this.index < this.ids.length;
            }

            @Override
            public Object next() {
               try {
                  return this.key = this.ids[this.index++];
               } catch (ArrayIndexOutOfBoundsException var2) {
                  this.key = null;
                  throw new NoSuchElementException();
               }
            }

            @Override
            public void remove() {
               if (this.key == null) {
                  throw new IllegalStateException();
               }

               NativeObject.this.remove(this.key);
               this.key = null;
            }
         };
      }

      @Override
      public int size() {
         return NativeObject.this.size();
      }
   }

   class ValueCollection extends AbstractCollection<Object> {
      @Override
      public Iterator<Object> iterator() {
         return new Iterator<Object>() {
            Object[] ids = NativeObject.this.getIds();
            Object key;
            int index = 0;

            @Override
            public boolean hasNext() {
               return this.index < this.ids.length;
            }

            @Override
            public Object next() {
               return NativeObject.this.get(this.key = this.ids[this.index++]);
            }

            @Override
            public void remove() {
               if (this.key == null) {
                  throw new IllegalStateException();
               }

               NativeObject.this.remove(this.key);
               this.key = null;
            }
         };
      }

      @Override
      public int size() {
         return NativeObject.this.size();
      }
   }
}
