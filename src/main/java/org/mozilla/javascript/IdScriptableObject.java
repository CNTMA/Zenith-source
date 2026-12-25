package org.mozilla.javascript;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public abstract class IdScriptableObject extends ScriptableObject implements IdFunctionCall {
   private static final long serialVersionUID = -3744239272168621609L;
   private transient IdScriptableObject.PrototypeValues prototypeValues;

   public IdScriptableObject() {
   }

   public IdScriptableObject(Scriptable var1, Scriptable var2) {
      super(var1, var2);
   }

   protected final boolean defaultHas(String var1) {
      return super.has(var1, this);
   }

   protected final Object defaultGet(String var1) {
      return super.get(var1, this);
   }

   protected final void defaultPut(String var1, Object var2) {
      super.put(var1, this, var2);
   }

   @Override
   public boolean has(String var1, Scriptable var2) {
      int var3 = this.findInstanceIdInfo(var1);
      if (var3 != 0) {
         int var6 = var3 >>> 16;
         if ((var6 & 4) != 0) {
            return true;
         }

         int var5 = var3 & 65535;
         return NOT_FOUND != this.getInstanceIdValue(var5);
      } else {
         if (this.prototypeValues != null) {
            int var4 = this.prototypeValues.findId(var1);
            if (var4 != 0) {
               return this.prototypeValues.has(var4);
            }
         }

         return super.has(var1, var2);
      }
   }

   @Override
   public boolean has(Symbol var1, Scriptable var2) {
      int var3 = this.findInstanceIdInfo(var1);
      if (var3 != 0) {
         int var6 = var3 >>> 16;
         if ((var6 & 4) != 0) {
            return true;
         }

         int var5 = var3 & 65535;
         return NOT_FOUND != this.getInstanceIdValue(var5);
      } else {
         if (this.prototypeValues != null) {
            int var4 = this.prototypeValues.findId(var1);
            if (var4 != 0) {
               return this.prototypeValues.has(var4);
            }
         }

         return super.has(var1, var2);
      }
   }

   @Override
   public Object get(String var1, Scriptable var2) {
      Object var3 = super.get(var1, var2);
      if (var3 != NOT_FOUND) {
         return var3;
      }

      int var4 = this.findInstanceIdInfo(var1);
      if (var4 != 0) {
         int var5 = var4 & 65535;
         var3 = this.getInstanceIdValue(var5);
         if (var3 != NOT_FOUND) {
            return var3;
         }
      }

      if (this.prototypeValues != null) {
         int var8 = this.prototypeValues.findId(var1);
         if (var8 != 0) {
            var3 = this.prototypeValues.get(var8);
            if (var3 != NOT_FOUND) {
               return var3;
            }
         }
      }

      return NOT_FOUND;
   }

   @Override
   public Object get(Symbol var1, Scriptable var2) {
      Object var3 = super.get(var1, var2);
      if (var3 != NOT_FOUND) {
         return var3;
      }

      int var4 = this.findInstanceIdInfo(var1);
      if (var4 != 0) {
         int var5 = var4 & 65535;
         var3 = this.getInstanceIdValue(var5);
         if (var3 != NOT_FOUND) {
            return var3;
         }
      }

      if (this.prototypeValues != null) {
         int var8 = this.prototypeValues.findId(var1);
         if (var8 != 0) {
            var3 = this.prototypeValues.get(var8);
            if (var3 != NOT_FOUND) {
               return var3;
            }
         }
      }

      return NOT_FOUND;
   }

   @Override
   public void put(String var1, Scriptable var2, Object var3) {
      int var4 = this.findInstanceIdInfo(var1);
      if (var4 != 0) {
         if (var2 == this && this.isSealed()) {
            throw Context.reportRuntimeErrorById("msg.modify.sealed", var1);
         }

         int var7 = var4 >>> 16;
         if ((var7 & 1) == 0) {
            if (var2 == this) {
               int var6 = var4 & 65535;
               this.setInstanceIdValue(var6, var3);
            } else {
               var2.put(var1, var2, var3);
            }
         }
      } else {
         if (this.prototypeValues != null) {
            int var5 = this.prototypeValues.findId(var1);
            if (var5 != 0) {
               if (var2 == this && this.isSealed()) {
                  throw Context.reportRuntimeErrorById("msg.modify.sealed", var1);
               }

               this.prototypeValues.set(var5, var2, var3);
               return;
            }
         }

         super.put(var1, var2, var3);
      }
   }

   @Override
   public void put(Symbol var1, Scriptable var2, Object var3) {
      int var4 = this.findInstanceIdInfo(var1);
      if (var4 != 0) {
         if (var2 == this && this.isSealed()) {
            throw Context.reportRuntimeErrorById("msg.modify.sealed");
         }

         int var7 = var4 >>> 16;
         if ((var7 & 1) == 0) {
            if (var2 == this) {
               int var6 = var4 & 65535;
               this.setInstanceIdValue(var6, var3);
            } else {
               ensureSymbolScriptable(var2).put(var1, var2, var3);
            }
         }
      } else {
         if (this.prototypeValues != null) {
            int var5 = this.prototypeValues.findId(var1);
            if (var5 != 0) {
               if (var2 == this && this.isSealed()) {
                  throw Context.reportRuntimeErrorById("msg.modify.sealed");
               }

               this.prototypeValues.set(var5, var2, var3);
               return;
            }
         }

         super.put(var1, var2, var3);
      }
   }

   @Override
   public void delete(String var1) {
      int var2 = this.findInstanceIdInfo(var1);
      if (var2 != 0 && !this.isSealed()) {
         int var5 = var2 >>> 16;
         if ((var5 & 4) != 0) {
            Context var4 = Context.getContext();
            if (var4.isStrictMode()) {
               throw ScriptRuntime.typeErrorById("msg.delete.property.with.configurable.false", var1);
            }
         } else {
            int var6 = var2 & 65535;
            this.setInstanceIdValue(var6, NOT_FOUND);
         }
      } else {
         if (this.prototypeValues != null) {
            int var3 = this.prototypeValues.findId(var1);
            if (var3 != 0) {
               if (!this.isSealed()) {
                  this.prototypeValues.delete(var3);
               }

               return;
            }
         }

         super.delete(var1);
      }
   }

   @Override
   public void delete(Symbol var1) {
      int var2 = this.findInstanceIdInfo(var1);
      if (var2 != 0 && !this.isSealed()) {
         int var5 = var2 >>> 16;
         if ((var5 & 4) != 0) {
            Context var4 = Context.getContext();
            if (var4.isStrictMode()) {
               throw ScriptRuntime.typeErrorById("msg.delete.property.with.configurable.false");
            }
         } else {
            int var6 = var2 & 65535;
            this.setInstanceIdValue(var6, NOT_FOUND);
         }
      } else {
         if (this.prototypeValues != null) {
            int var3 = this.prototypeValues.findId(var1);
            if (var3 != 0) {
               if (!this.isSealed()) {
                  this.prototypeValues.delete(var3);
               }

               return;
            }
         }

         super.delete(var1);
      }
   }

   @Override
   public int getAttributes(String var1) {
      int var2 = this.findInstanceIdInfo(var1);
      if (var2 != 0) {
         return var2 >>> 16;
      }

      if (this.prototypeValues != null) {
         int var3 = this.prototypeValues.findId(var1);
         if (var3 != 0) {
            return this.prototypeValues.getAttributes(var3);
         }
      }

      return super.getAttributes(var1);
   }

   @Override
   public int getAttributes(Symbol var1) {
      int var2 = this.findInstanceIdInfo(var1);
      if (var2 != 0) {
         return var2 >>> 16;
      }

      if (this.prototypeValues != null) {
         int var3 = this.prototypeValues.findId(var1);
         if (var3 != 0) {
            return this.prototypeValues.getAttributes(var3);
         }
      }

      return super.getAttributes(var1);
   }

   @Override
   public void setAttributes(String var1, int var2) {
      ScriptableObject.checkValidAttributes(var2);
      int var3 = this.findInstanceIdInfo(var1);
      if (var3 != 0) {
         int var6 = var3 & 65535;
         int var5 = var3 >>> 16;
         if (var2 != var5) {
            this.setInstanceIdAttributes(var6, var2);
         }
      } else {
         if (this.prototypeValues != null) {
            int var4 = this.prototypeValues.findId(var1);
            if (var4 != 0) {
               this.prototypeValues.setAttributes(var4, var2);
               return;
            }
         }

         super.setAttributes(var1, var2);
      }
   }

   @Override
   Object[] getIds(boolean var1, boolean var2) {
      Object[] var3 = super.getIds(var1, var2);
      if (this.prototypeValues != null) {
         var3 = this.prototypeValues.getNames(var1, var2, var3);
      }

      int var4 = this.getMaxInstanceId();
      if (var4 != 0) {
         Object[] var5 = null;
         int var6 = 0;

         for (int var7 = var4; var7 != 0; var7--) {
            String var8 = this.getInstanceIdName(var7);
            int var9 = this.findInstanceIdInfo(var8);
            if (var9 != 0) {
               int var10 = var9 >>> 16;
               if (((var10 & 4) != 0 || NOT_FOUND != this.getInstanceIdValue(var7)) && (var1 || (var10 & 2) == 0)) {
                  if (var6 == 0) {
                     var5 = new Object[var7];
                  }

                  var5[var6++] = var8;
               }
            }
         }

         if (var6 != 0) {
            if (var3.length == 0 && var5.length == var6) {
               var3 = var5;
            } else {
               Object[] var11 = new Object[var3.length + var6];
               System.arraycopy(var3, 0, var11, 0, var3.length);
               System.arraycopy(var5, 0, var11, var3.length, var6);
               var3 = var11;
            }
         }
      }

      return var3;
   }

   protected int getMaxInstanceId() {
      return 0;
   }

   protected static int instanceIdInfo(int var0, int var1) {
      return var0 << 16 | var1;
   }

   protected int findInstanceIdInfo(String var1) {
      return 0;
   }

   protected int findInstanceIdInfo(Symbol var1) {
      return 0;
   }

   protected String getInstanceIdName(int var1) {
      throw new IllegalArgumentException(String.valueOf(var1));
   }

   protected Object getInstanceIdValue(int var1) {
      throw new IllegalStateException(String.valueOf(var1));
   }

   protected void setInstanceIdValue(int var1, Object var2) {
      throw new IllegalStateException(String.valueOf(var1));
   }

   protected void setInstanceIdAttributes(int var1, int var2) {
      throw ScriptRuntime.constructError(
         "InternalError", "Changing attributes not supported for " + this.getClassName() + " " + this.getInstanceIdName(var1) + " property"
      );
   }

   @Override
   public Object execIdCall(IdFunctionObject var1, Context var2, Scriptable var3, Scriptable var4, Object[] var5) {
      throw var1.unknown();
   }

   public final IdFunctionObject exportAsJSClass(int var1, Scriptable var2, boolean var3) {
      if (var2 != this && var2 != null) {
         this.setParentScope(var2);
         this.setPrototype(getObjectPrototype(var2));
      }

      this.activatePrototypeMap(var1);
      IdFunctionObject var4 = this.prototypeValues.createPrecachedConstructor();
      if (var3) {
         this.sealObject();
      }

      this.fillConstructorProperties(var4);
      if (var3) {
         var4.sealObject();
      }

      var4.exportAsScopeProperty();
      return var4;
   }

   public final boolean hasPrototypeMap() {
      return this.prototypeValues != null;
   }

   public final void activatePrototypeMap(int var1) {
      IdScriptableObject.PrototypeValues var2 = new IdScriptableObject.PrototypeValues(this, var1);
      synchronized (this) {
         if (this.prototypeValues != null) {
            throw new IllegalStateException();
         }

         this.prototypeValues = var2;
      }
   }

   public final IdFunctionObject initPrototypeMethod(Object var1, int var2, String var3, int var4) {
      return this.initPrototypeMethod(var1, var2, var3, var3, var4);
   }

   public final IdFunctionObject initPrototypeMethod(Object var1, int var2, String var3, String var4, int var5) {
      Scriptable var6 = ScriptableObject.getTopLevelScope(this);
      IdFunctionObject var7 = this.newIdFunction(var1, var2, var4 != null ? var4 : var3, var5, var6);
      this.prototypeValues.initValue(var2, var3, var7, 2);
      return var7;
   }

   public final IdFunctionObject initPrototypeMethod(Object var1, int var2, Symbol var3, String var4, int var5) {
      Scriptable var6 = ScriptableObject.getTopLevelScope(this);
      IdFunctionObject var7 = this.newIdFunction(var1, var2, var4, var5, var6);
      this.prototypeValues.initValue(var2, var3, var7, 2);
      return var7;
   }

   public final void initPrototypeConstructor(IdFunctionObject var1) {
      int var2 = this.prototypeValues.constructorId;
      if (var2 == 0) {
         throw new IllegalStateException();
      }

      if (var1.methodId() != var2) {
         throw new IllegalArgumentException();
      }

      if (this.isSealed()) {
         var1.sealObject();
      }

      this.prototypeValues.initValue(var2, "constructor", var1, 2);
   }

   public final void initPrototypeValue(int var1, String var2, Object var3, int var4) {
      this.prototypeValues.initValue(var1, var2, var3, var4);
   }

   public final void initPrototypeValue(int var1, Symbol var2, Object var3, int var4) {
      this.prototypeValues.initValue(var1, var2, var3, var4);
   }

   protected void initPrototypeId(int var1) {
      throw new IllegalStateException(String.valueOf(var1));
   }

   protected int findPrototypeId(String var1) {
      throw new IllegalStateException(var1);
   }

   protected int findPrototypeId(Symbol var1) {
      return 0;
   }

   protected void fillConstructorProperties(IdFunctionObject var1) {
   }

   protected void addIdFunctionProperty(Scriptable var1, Object var2, int var3, String var4, int var5) {
      Scriptable var6 = ScriptableObject.getTopLevelScope(var1);
      IdFunctionObject var7 = this.newIdFunction(var2, var3, var4, var5, var6);
      var7.addAsProperty(var1);
   }

   protected static <T> T ensureType(Object var0, Class<T> var1, IdFunctionObject var2) {
      if (var1.isInstance(var0)) {
         return (T)var0;
      } else if (var0 == null) {
         throw ScriptRuntime.typeErrorById("msg.incompat.call.details", var2.getFunctionName(), "null", var1.getName());
      } else {
         throw ScriptRuntime.typeErrorById("msg.incompat.call.details", var2.getFunctionName(), var0.getClass().getName(), var1.getName());
      }
   }

   private IdFunctionObject newIdFunction(Object var1, int var2, String var3, int var4, Scriptable var5) {
      IdFunctionObject var6 = null;
      if (Context.getContext().getLanguageVersion() < 200) {
         var6 = new IdFunctionObject(this, var1, var2, var3, var4, var5);
      } else {
         var6 = new IdFunctionObjectES6(this, var1, var2, var3, var4, var5);
      }

      if (this.isSealed()) {
         var6.sealObject();
      }

      return var6;
   }

   @Override
   protected void defineOwnProperty(Context var1, Object var2, ScriptableObject var3, boolean var4) {
      if (var2 instanceof String) {
         String var5 = (String)var2;
         int var6 = this.findInstanceIdInfo(var5);
         if (var6 != 0) {
            int var7 = var6 & 65535;
            if (!isAccessorDescriptor(var3)) {
               this.checkPropertyDefinition(var3);
               ScriptableObject var13 = this.getOwnPropertyDescriptor(var1, var2);
               this.checkPropertyChange(var5, var13, var3);
               int var14 = var6 >>> 16;
               Object var16 = getProperty(var3, "value");
               if (var16 != NOT_FOUND && ((var14 & 1) == 0 || (var14 & 4) == 0)) {
                  Object var17 = this.getInstanceIdValue(var7);
                  if (!this.sameValue(var16, var17)) {
                     this.setInstanceIdValue(var7, var16);
                  }
               }

               var14 = this.applyDescriptorToAttributeBitset(var14, var3);
               this.setAttributes(var5, var14);
               return;
            }

            this.delete(var7);
         }

         if (this.prototypeValues != null) {
            int var12 = this.prototypeValues.findId(var5);
            if (var12 != 0) {
               if (!isAccessorDescriptor(var3)) {
                  this.checkPropertyDefinition(var3);
                  ScriptableObject var8 = this.getOwnPropertyDescriptor(var1, var2);
                  this.checkPropertyChange(var5, var8, var3);
                  int var9 = this.prototypeValues.getAttributes(var12);
                  Object var10 = getProperty(var3, "value");
                  if (var10 != NOT_FOUND && (var9 & 1) == 0) {
                     Object var11 = this.prototypeValues.get(var12);
                     if (!this.sameValue(var10, var11)) {
                        this.prototypeValues.set(var12, this, var10);
                     }
                  }

                  this.prototypeValues.setAttributes(var12, this.applyDescriptorToAttributeBitset(var9, var3));
                  if (super.has(var5, this)) {
                     super.delete(var5);
                  }

                  return;
               }

               this.prototypeValues.delete(var12);
            }
         }
      }

      super.defineOwnProperty(var1, var2, var3, var4);
   }

   @Override
   protected ScriptableObject getOwnPropertyDescriptor(Context var1, Object var2) {
      ScriptableObject var3 = super.getOwnPropertyDescriptor(var1, var2);
      if (var3 == null) {
         if (var2 instanceof String) {
            return this.getBuiltInDescriptor((String)var2);
         }

         if (ScriptRuntime.isSymbol(var2)) {
            if (var2 instanceof SymbolKey) {
               return this.getBuiltInDescriptor((SymbolKey)var2);
            }

            return this.getBuiltInDescriptor(((NativeSymbol)var2).getKey());
         }
      }

      return var3;
   }

   private ScriptableObject getBuiltInDescriptor(String var1) {
      Object var2 = null;
      int var3 = 0;
      Scriptable var4 = this.getParentScope();
      if (var4 == null) {
         var4 = this;
      }

      int var5 = this.findInstanceIdInfo(var1);
      if (var5 != 0) {
         int var11 = var5 & 65535;
         var2 = this.getInstanceIdValue(var11);
         var3 = var5 >>> 16;
         return buildDataDescriptor(var4, var2, var3);
      }

      if (this.prototypeValues != null) {
         int var6 = this.prototypeValues.findId(var1);
         if (var6 != 0) {
            var2 = this.prototypeValues.get(var6);
            var3 = this.prototypeValues.getAttributes(var6);
            return buildDataDescriptor(var4, var2, var3);
         }
      }

      return null;
   }

   private ScriptableObject getBuiltInDescriptor(Symbol var1) {
      Object var2 = null;
      int var3 = 0;
      Scriptable var4 = this.getParentScope();
      if (var4 == null) {
         var4 = this;
      }

      if (this.prototypeValues != null) {
         int var5 = this.prototypeValues.findId(var1);
         if (var5 != 0) {
            var2 = this.prototypeValues.get(var5);
            var3 = this.prototypeValues.getAttributes(var5);
            return buildDataDescriptor(var4, var2, var3);
         }
      }

      return null;
   }

   private void readObject(ObjectInputStream var1) throws IOException, ClassNotFoundException {
      var1.defaultReadObject();
      int var2 = var1.readInt();
      if (var2 != 0) {
         this.activatePrototypeMap(var2);
      }
   }

   private void writeObject(ObjectOutputStream var1) throws IOException {
      var1.defaultWriteObject();
      int var2 = 0;
      if (this.prototypeValues != null) {
         var2 = this.prototypeValues.getMaxId();
      }

      var1.writeInt(var2);
   }

   private static final class PrototypeValues implements Serializable {
      private static final long serialVersionUID = 3038645279153854371L;
      private static final int NAME_SLOT = 1;
      private static final int SLOT_SPAN = 2;
      private IdScriptableObject obj;
      private int maxId;
      private Object[] valueArray;
      private short[] attributeArray;
      int constructorId;
      private IdFunctionObject constructor;
      private short constructorAttrs;

      PrototypeValues(IdScriptableObject var1, int var2) {
         if (var1 == null) {
            throw new IllegalArgumentException();
         }

         if (var2 < 1) {
            throw new IllegalArgumentException();
         }

         this.obj = var1;
         this.maxId = var2;
      }

      final int getMaxId() {
         return this.maxId;
      }

      final void initValue(int var1, String var2, Object var3, int var4) {
         if (1 > var1 || var1 > this.maxId) {
            throw new IllegalArgumentException();
         }

         if (var2 == null) {
            throw new IllegalArgumentException();
         }

         if (var3 == Scriptable.NOT_FOUND) {
            throw new IllegalArgumentException();
         }

         ScriptableObject.checkValidAttributes(var4);
         if (this.obj.findPrototypeId(var2) != var1) {
            throw new IllegalArgumentException(var2);
         }

         if (var1 != this.constructorId) {
            this.initSlot(var1, var2, var3, var4);
         } else {
            if (!(var3 instanceof IdFunctionObject)) {
               throw new IllegalArgumentException("consructor should be initialized with IdFunctionObject");
            }

            this.constructor = (IdFunctionObject)var3;
            this.constructorAttrs = (short)var4;
         }
      }

      final void initValue(int var1, Symbol var2, Object var3, int var4) {
         if (1 > var1 || var1 > this.maxId) {
            throw new IllegalArgumentException();
         }

         if (var2 == null) {
            throw new IllegalArgumentException();
         }

         if (var3 == Scriptable.NOT_FOUND) {
            throw new IllegalArgumentException();
         }

         ScriptableObject.checkValidAttributes(var4);
         if (this.obj.findPrototypeId(var2) != var1) {
            throw new IllegalArgumentException(var2.toString());
         }

         if (var1 != this.constructorId) {
            this.initSlot(var1, var2, var3, var4);
         } else {
            if (!(var3 instanceof IdFunctionObject)) {
               throw new IllegalArgumentException("consructor should be initialized with IdFunctionObject");
            }

            this.constructor = (IdFunctionObject)var3;
            this.constructorAttrs = (short)var4;
         }
      }

      private void initSlot(int var1, Object var2, Object var3, int var4) {
         Object[] var5 = this.valueArray;
         if (var5 == null) {
            throw new IllegalStateException();
         }

         if (var3 == null) {
            var3 = UniqueTag.NULL_VALUE;
         }

         int var6 = (var1 - 1) * 2;
         synchronized (this) {
            Object var8 = var5[var6];
            if (var8 == null) {
               var5[var6] = var3;
               var5[var6 + 1] = var2;
               this.attributeArray[var1 - 1] = (short)var4;
            } else if (!var2.equals(var5[var6 + 1])) {
               throw new IllegalStateException();
            }
         }
      }

      final IdFunctionObject createPrecachedConstructor() {
         if (this.constructorId != 0) {
            throw new IllegalStateException();
         }

         this.constructorId = this.obj.findPrototypeId("constructor");
         if (this.constructorId == 0) {
            throw new IllegalStateException("No id for constructor property");
         }

         this.obj.initPrototypeId(this.constructorId);
         if (this.constructor == null) {
            throw new IllegalStateException(this.obj.getClass().getName() + ".initPrototypeId() did not initialize id=" + this.constructorId);
         }

         this.constructor.initFunction(this.obj.getClassName(), ScriptableObject.getTopLevelScope(this.obj));
         this.constructor.markAsConstructor(this.obj);
         return this.constructor;
      }

      final int findId(String var1) {
         return this.obj.findPrototypeId(var1);
      }

      final int findId(Symbol var1) {
         return this.obj.findPrototypeId(var1);
      }

      final boolean has(int var1) {
         Object[] var2 = this.valueArray;
         if (var2 == null) {
            return true;
         }

         int var3 = (var1 - 1) * 2;
         Object var4 = var2[var3];
         return var4 == null ? true : var4 != Scriptable.NOT_FOUND;
      }

      final Object get(int var1) {
         Object var2 = this.ensureId(var1);
         if (var2 == UniqueTag.NULL_VALUE) {
            var2 = null;
         }

         return var2;
      }

      final void set(int var1, Scriptable var2, Object var3) {
         if (var3 == Scriptable.NOT_FOUND) {
            throw new IllegalArgumentException();
         }

         this.ensureId(var1);
         short var4 = this.attributeArray[var1 - 1];
         if ((var4 & 1) == 0) {
            if (var2 == this.obj) {
               if (var3 == null) {
                  var3 = UniqueTag.NULL_VALUE;
               }

               int var5 = (var1 - 1) * 2;
               synchronized (this) {
                  this.valueArray[var5] = var3;
               }
            } else {
               int var9 = (var1 - 1) * 2 + 1;
               Object var6 = this.valueArray[var9];
               if (var6 instanceof Symbol) {
                  if (var2 instanceof SymbolScriptable) {
                     ((SymbolScriptable)var2).put((Symbol)var6, var2, var3);
                  }
               } else {
                  var2.put((String)var6, var2, var3);
               }
            }
         }
      }

      final void delete(int var1) {
         this.ensureId(var1);
         short var2 = this.attributeArray[var1 - 1];
         if ((var2 & 4) != 0) {
            Context var3 = Context.getContext();
            if (var3.isStrictMode()) {
               int var4 = (var1 - 1) * 2 + 1;
               String var5 = (String)this.valueArray[var4];
               throw ScriptRuntime.typeErrorById("msg.delete.property.with.configurable.false", var5);
            }
         } else {
            int var8 = (var1 - 1) * 2;
            synchronized (this) {
               this.valueArray[var8] = Scriptable.NOT_FOUND;
               this.attributeArray[var1 - 1] = 0;
            }
         }
      }

      final int getAttributes(int var1) {
         this.ensureId(var1);
         return this.attributeArray[var1 - 1];
      }

      final void setAttributes(int var1, int var2) {
         ScriptableObject.checkValidAttributes(var2);
         this.ensureId(var1);
         synchronized (this) {
            this.attributeArray[var1 - 1] = (short)var2;
         }
      }

      final Object[] getNames(boolean var1, boolean var2, Object[] var3) {
         Object[] var4 = null;
         int var5 = 0;

         for (int var6 = 1; var6 <= this.maxId; var6++) {
            Object var7 = this.ensureId(var6);
            if ((var1 || (this.attributeArray[var6 - 1] & 2) == 0) && var7 != Scriptable.NOT_FOUND) {
               int var8 = (var6 - 1) * 2 + 1;
               Object var9 = this.valueArray[var8];
               if (var9 instanceof String) {
                  if (var4 == null) {
                     var4 = new Object[this.maxId];
                  }

                  var4[var5++] = var9;
               } else if (var2 && var9 instanceof Symbol) {
                  if (var4 == null) {
                     var4 = new Object[this.maxId];
                  }

                  var4[var5++] = var9.toString();
               }
            }
         }

         if (var5 == 0) {
            return var3;
         }

         if (var3 != null && var3.length != 0) {
            int var11 = var3.length;
            Object[] var12 = new Object[var11 + var5];
            System.arraycopy(var3, 0, var12, 0, var11);
            System.arraycopy(var4, 0, var12, var11, var5);
            return var12;
         }

         if (var5 != var4.length) {
            Object[] var10 = new Object[var5];
            System.arraycopy(var4, 0, var10, 0, var5);
            var4 = var10;
         }

         return var4;
      }

      private Object ensureId(int var1) {
         Object[] var2 = this.valueArray;
         if (var2 == null) {
            synchronized (this) {
               var2 = this.valueArray;
               if (var2 == null) {
                  var2 = new Object[this.maxId * 2];
                  this.valueArray = var2;
                  this.attributeArray = new short[this.maxId];
               }
            }
         }

         int var3 = (var1 - 1) * 2;
         Object var4 = var2[var3];
         if (var4 == null) {
            if (var1 == this.constructorId) {
               this.initSlot(this.constructorId, "constructor", this.constructor, this.constructorAttrs);
               this.constructor = null;
            } else {
               this.obj.initPrototypeId(var1);
            }

            var4 = var2[var3];
            if (var4 == null) {
               throw new IllegalStateException(this.obj.getClass().getName() + ".initPrototypeId(int id) did not initialize id=" + var1);
            }
         }

         return var4;
      }
   }
}
