package org.mozilla.javascript;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import org.mozilla.javascript.commonjs.module.ModuleScope;

public class FunctionObject extends BaseFunction {
   private static final long serialVersionUID = -5332312783643935019L;
   private static final short VARARGS_METHOD = -1;
   private static final short VARARGS_CTOR = -2;
   private static boolean sawSecurityException;
   public static final int JAVA_UNSUPPORTED_TYPE = 0;
   public static final int JAVA_STRING_TYPE = 1;
   public static final int JAVA_INT_TYPE = 2;
   public static final int JAVA_BOOLEAN_TYPE = 3;
   public static final int JAVA_DOUBLE_TYPE = 4;
   public static final int JAVA_SCRIPTABLE_TYPE = 5;
   public static final int JAVA_OBJECT_TYPE = 6;
   MemberBox member;
   private String functionName;
   private transient byte[] typeTags;
   private int parmsLength;
   private transient boolean hasVoidReturn;
   private transient int returnTypeTag;
   private boolean isStatic;

   public FunctionObject(String var1, Member var2, Scriptable var3) {
      if (var2 instanceof Constructor) {
         this.member = new MemberBox((Constructor<?>)var2);
         this.isStatic = true;
      } else {
         this.member = new MemberBox((Method)var2);
         this.isStatic = this.member.isStatic();
      }

      String var4 = this.member.getName();
      this.functionName = var1;
      Class[] var5 = this.member.argTypes;
      int var6 = var5.length;
      if (var6 == 4 && (var5[1].isArray() || var5[2].isArray())) {
         if (var5[1].isArray()) {
            if (!this.isStatic
               || var5[0] != ScriptRuntime.ContextClass
               || var5[1].getComponentType() != ScriptRuntime.ObjectClass
               || var5[2] != ScriptRuntime.FunctionClass
               || var5[3] != boolean.class) {
               throw Context.reportRuntimeErrorById("msg.varargs.ctor", var4);
            }

            this.parmsLength = -2;
         } else {
            if (!this.isStatic
               || var5[0] != ScriptRuntime.ContextClass
               || var5[1] != ScriptRuntime.ScriptableClass
               || var5[2].getComponentType() != ScriptRuntime.ObjectClass
               || var5[3] != ScriptRuntime.FunctionClass) {
               throw Context.reportRuntimeErrorById("msg.varargs.fun", var4);
            }

            this.parmsLength = -1;
         }
      } else {
         this.parmsLength = var6;
         if (var6 > 0) {
            this.typeTags = new byte[var6];

            for (int var7 = 0; var7 != var6; var7++) {
               int var8 = getTypeTag(var5[var7]);
               if (var8 == 0) {
                  throw Context.reportRuntimeErrorById("msg.bad.parms", var5[var7].getName(), var4);
               }

               this.typeTags[var7] = (byte)var8;
            }
         }
      }

      if (this.member.isMethod()) {
         Method var9 = this.member.method();
         Class var11 = var9.getReturnType();
         if (var11 == void.class) {
            this.hasVoidReturn = true;
         } else {
            this.returnTypeTag = getTypeTag(var11);
         }
      } else {
         Class var10 = this.member.getDeclaringClass();
         if (!ScriptRuntime.ScriptableClass.isAssignableFrom(var10)) {
            throw Context.reportRuntimeErrorById("msg.bad.ctor.return", var10.getName());
         }
      }

      ScriptRuntime.setFunctionProtoAndParent(this, Context.getCurrentContext(), var3, false);
   }

   public static int getTypeTag(Class<?> var0) {
      if (var0 == ScriptRuntime.StringClass) {
         return 1;
      } else if (var0 == ScriptRuntime.IntegerClass || var0 == int.class) {
         return 2;
      } else if (var0 == ScriptRuntime.BooleanClass || var0 == boolean.class) {
         return 3;
      } else if (var0 == ScriptRuntime.DoubleClass || var0 == double.class) {
         return 4;
      } else if (ScriptRuntime.ScriptableClass.isAssignableFrom(var0)) {
         return 5;
      } else {
         return var0 == ScriptRuntime.ObjectClass ? 6 : 0;
      }
   }

   public static Object convertArg(Context var0, Scriptable var1, Object var2, int var3) {
      switch (var3) {
         case 1:
            if (var2 instanceof String) {
               return var2;
            }

            return ScriptRuntime.toString(var2);
         case 2:
            if (var2 instanceof Integer) {
               return var2;
            }

            return ScriptRuntime.toInt32(var2);
         case 3:
            if (var2 instanceof Boolean) {
               return var2;
            }

            return ScriptRuntime.toBoolean(var2) ? Boolean.TRUE : Boolean.FALSE;
         case 4:
            if (var2 instanceof Double) {
               return var2;
            }

            return ScriptRuntime.toNumber(var2);
         case 5:
            return ScriptRuntime.toObjectOrNull(var0, var2, var1);
         case 6:
            if (var2 instanceof ConsString) {
               return var2.toString();
            }

            return var2;
         default:
            throw new IllegalArgumentException();
      }
   }

   @Override
   public int getArity() {
      return this.parmsLength < 0 ? 1 : this.parmsLength;
   }

   @Override
   public int getLength() {
      return this.getArity();
   }

   @Override
   public String getFunctionName() {
      return this.functionName == null ? "" : this.functionName;
   }

   public Member getMethodOrConstructor() {
      return this.member.isMethod() ? this.member.method() : this.member.ctor();
   }

   static Method findSingleMethod(Method[] var0, String var1) {
      Method var2 = null;
      int var3 = 0;

      for (int var4 = var0.length; var3 != var4; var3++) {
         Method var5 = var0[var3];
         if (var5 != null && var1.equals(var5.getName())) {
            if (var2 != null) {
               throw Context.reportRuntimeErrorById("msg.no.overload", var1, var5.getDeclaringClass().getName());
            }

            var2 = var5;
         }
      }

      return var2;
   }

   static Method[] getMethodList(Class<?> var0) {
      Method[] var1 = null;

      try {
         if (!sawSecurityException) {
            var1 = var0.getDeclaredMethods();
         }
      } catch (SecurityException var9) {
         sawSecurityException = true;
      }

      if (var1 == null) {
         var1 = var0.getMethods();
      }

      int var2 = 0;

      for (int var3 = 0; var3 < var1.length; var3++) {
         if (sawSecurityException ? var1[var3].getDeclaringClass() == var0 : Modifier.isPublic(var1[var3].getModifiers())) {
            var2++;
         } else {
            var1[var3] = null;
         }
      }

      Method[] var10 = new Method[var2];
      int var4 = 0;

      for (Method var8 : var1) {
         if (var8 != null) {
            var10[var4++] = var8;
         }
      }

      return var10;
   }

   public void addAsConstructor(Scriptable var1, Scriptable var2) {
      this.initAsConstructor(var1, var2, 7);
      defineProperty(var1, var2.getClassName(), this, 2);
   }

   public void addAsConstructor(Scriptable var1, Scriptable var2, int var3) {
      this.initAsConstructor(var1, var2, var3);
      defineProperty(var1, var2.getClassName(), this, 2);
   }

   void initAsConstructor(Scriptable var1, Scriptable var2, int var3) {
      ScriptRuntime.setFunctionProtoAndParent(this, Context.getCurrentContext(), var1);
      this.setImmunePrototypeProperty(var2);
      var2.setParentScope(this);
      defineProperty(var2, "constructor", this, var3);
      this.setParentScope(var1);
   }

   @Deprecated
   public static Object convertArg(Context var0, Scriptable var1, Object var2, Class<?> var3) {
      int var4 = getTypeTag(var3);
      if (var4 == 0) {
         throw Context.reportRuntimeErrorById("msg.cant.convert", var3.getName());
      } else {
         return convertArg(var0, var1, var2, var4);
      }
   }

   @Override
   public Object call(Context var1, Scriptable var2, Scriptable var3, Object[] var4) {
      boolean var6 = false;
      int var7 = var4.length;
      Object var5;
      if (this.parmsLength < 0) {
         for (int var8 = 0; var8 < var7; var8++) {
            if (var4[var8] instanceof ConsString) {
               var4[var8] = var4[var8].toString();
            }
         }

         if (this.parmsLength == -1) {
            Object[] var12 = new Object[]{var1, var3, var4, this};
            var5 = this.member.invoke(null, var12);
            var6 = true;
         } else {
            boolean var13 = var3 == null;
            Boolean var9 = var13 ? Boolean.TRUE : Boolean.FALSE;
            Object[] var10 = new Object[]{var1, var4, this, var9};
            var5 = this.member.isCtor() ? this.member.newInstance(var10) : this.member.invoke(null, var10);
         }
      } else {
         if (!this.isStatic) {
            Class var14 = this.member.getDeclaringClass();
            if (var3 instanceof Delegator) {
               var3 = ((Delegator)var3).getDelegee();
            }

            if (!var14.isInstance(var3)) {
               boolean var16 = false;
               if (var3 == var2 || var3 instanceof ModuleScope) {
                  Scriptable var19 = this.getParentScope();
                  if (var2 != var19) {
                     var16 = var14.isInstance(var19);
                     if (var16) {
                        var3 = var19;
                     }
                  }
               }

               if (!var16) {
                  throw ScriptRuntime.typeErrorById("msg.incompat.call", this.functionName);
               }
            }
         }

         Object[] var15;
         if (this.parmsLength == var7) {
            var15 = var4;

            for (int var18 = 0; var18 != this.parmsLength; var18++) {
               Object var21 = var4[var18];
               Object var11 = convertArg(var1, var2, var21, this.typeTags[var18]);
               if (var21 != var11) {
                  if (var15 == var4) {
                     var15 = (Object[])var4.clone();
                  }

                  var15[var18] = var11;
               }
            }
         } else if (this.parmsLength == 0) {
            var15 = ScriptRuntime.emptyArgs;
         } else {
            var15 = new Object[this.parmsLength];

            for (int var17 = 0; var17 != this.parmsLength; var17++) {
               Object var20 = var17 < var7 ? var4[var17] : Undefined.instance;
               var15[var17] = convertArg(var1, var2, var20, this.typeTags[var17]);
            }
         }

         if (this.member.isMethod()) {
            var5 = this.member.invoke(var3, var15);
            var6 = true;
         } else {
            var5 = this.member.newInstance(var15);
         }
      }

      if (var6) {
         if (this.hasVoidReturn) {
            var5 = Undefined.instance;
         } else if (this.returnTypeTag == 0) {
            var5 = var1.getWrapFactory().wrap(var1, var2, var5, null);
         }
      }

      return var5;
   }

   @Override
   public Scriptable createObject(Context var1, Scriptable var2) {
      if (!this.member.isCtor() && this.parmsLength != -2) {
         Scriptable var3;
         try {
            var3 = (Scriptable)this.member.getDeclaringClass().getDeclaredConstructor().newInstance();
         } catch (Exception var5) {
            throw Context.throwAsScriptRuntimeEx(var5);
         }

         var3.setPrototype(this.getClassPrototype());
         var3.setParentScope(this.getParentScope());
         return var3;
      } else {
         return null;
      }
   }

   boolean isVarArgsMethod() {
      return this.parmsLength == -1;
   }

   boolean isVarArgsConstructor() {
      return this.parmsLength == -2;
   }

   private void readObject(ObjectInputStream var1) throws IOException, ClassNotFoundException {
      var1.defaultReadObject();
      if (this.parmsLength > 0) {
         Class[] var2 = this.member.argTypes;
         this.typeTags = new byte[this.parmsLength];

         for (int var3 = 0; var3 != this.parmsLength; var3++) {
            this.typeTags[var3] = (byte)getTypeTag(var2[var3]);
         }
      }

      if (this.member.isMethod()) {
         Method var4 = this.member.method();
         Class var5 = var4.getReturnType();
         if (var5 == void.class) {
            this.hasVoidReturn = true;
         } else {
            this.returnTypeTag = getTypeTag(var5);
         }
      }
   }
}
