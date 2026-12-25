package org.mozilla.javascript;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

final class MemberBox implements Serializable {
   private static final long serialVersionUID = 6358550398665688245L;
   private transient Member memberObject;
   transient Class<?>[] argTypes;
   transient boolean vararg;
   transient Function asGetterFunction;
   transient Function asSetterFunction;
   transient Object delegateTo;
   private static final Class<?>[] primitives = new Class[]{
      boolean.class, byte.class, char.class, double.class, float.class, int.class, long.class, short.class, void.class
   };

   MemberBox(Method var1) {
      this.init(var1);
   }

   MemberBox(Constructor<?> var1) {
      this.init(var1);
   }

   private void init(Method var1) {
      this.memberObject = var1;
      this.argTypes = var1.getParameterTypes();
      this.vararg = var1.isVarArgs();
   }

   private void init(Constructor<?> var1) {
      this.memberObject = var1;
      this.argTypes = var1.getParameterTypes();
      this.vararg = var1.isVarArgs();
   }

   Method method() {
      return (Method)this.memberObject;
   }

   Constructor<?> ctor() {
      return (Constructor<?>)this.memberObject;
   }

   Member member() {
      return this.memberObject;
   }

   boolean isMethod() {
      return this.memberObject instanceof Method;
   }

   boolean isCtor() {
      return this.memberObject instanceof Constructor;
   }

   boolean isStatic() {
      return Modifier.isStatic(this.memberObject.getModifiers());
   }

   boolean isPublic() {
      return Modifier.isPublic(this.memberObject.getModifiers());
   }

   String getName() {
      return this.memberObject.getName();
   }

   Class<?> getDeclaringClass() {
      return this.memberObject.getDeclaringClass();
   }

   String toJavaDeclaration() {
      StringBuilder var1 = new StringBuilder();
      if (this.isMethod()) {
         Method var2 = this.method();
         var1.append(var2.getReturnType());
         var1.append(' ');
         var1.append(var2.getName());
      } else {
         Constructor var5 = this.ctor();
         String var3 = var5.getDeclaringClass().getName();
         int var4 = var3.lastIndexOf(46);
         if (var4 >= 0) {
            var3 = var3.substring(var4 + 1);
         }

         var1.append(var3);
      }

      var1.append(JavaMembers.liveConnectSignature(this.argTypes));
      return var1.toString();
   }

   @Override
   public String toString() {
      return this.memberObject.toString();
   }

   Function asGetterFunction(final String var1, Scriptable var2) {
      if (this.asGetterFunction == null) {
         this.asGetterFunction = new BaseFunction(var2, ScriptableObject.getFunctionPrototype(var2)) {
            @Override
            public Object call(Context var1x, Scriptable var2x, Scriptable var3, Object[] var4) {
               MemberBox var5 = MemberBox.this;
               Object var6;
               Object[] var7;
               if (var5.delegateTo == null) {
                  var6 = var3;
                  var7 = ScriptRuntime.emptyArgs;
               } else {
                  var6 = var5.delegateTo;
                  var7 = new Object[]{var3};
               }

               return var5.invoke(var6, var7);
            }

            @Override
            public String getFunctionName() {
               return var1;
            }
         };
      }

      return this.asGetterFunction;
   }

   Function asSetterFunction(final String var1, Scriptable var2) {
      if (this.asSetterFunction == null) {
         this.asSetterFunction = new BaseFunction(var2, ScriptableObject.getFunctionPrototype(var2)) {
            @Override
            public Object call(Context var1x, Scriptable var2x, Scriptable var3, Object[] var4) {
               MemberBox var5 = MemberBox.this;
               Object var8 = var4.length > 0
                  ? FunctionObject.convertArg(var1x, var3, var4[0], FunctionObject.getTypeTag(var5.argTypes[0]))
                  : Undefined.instance;
               Object var6;
               Object[] var7;
               if (var5.delegateTo == null) {
                  var6 = var3;
                  var7 = new Object[]{var8};
               } else {
                  var6 = var5.delegateTo;
                  var7 = new Object[]{var3, var8};
               }

               return var5.invoke(var6, var7);
            }

            @Override
            public String getFunctionName() {
               return var1;
            }
         };
      }

      return this.asSetterFunction;
   }

   Object invoke(Object var1, Object[] var2) {
      Method var3 = this.method();
      if (var1 instanceof Delegator) {
         var1 = ((Delegator)var1).getDelegee();
      }

      for (int var4 = 0; var4 < var2.length; var4++) {
         if (var2[var4] instanceof Delegator) {
            var2[var4] = ((Delegator)var2[var4]).getDelegee();
         }
      }

      try {
         try {
            return var3.invoke(var1, var2);
         } catch (IllegalAccessException var6) {
            Method var9 = searchAccessibleMethod(var3, this.argTypes);
            if (var9 != null) {
               this.memberObject = var9;
               var3 = var9;
            } else if (!VMBridge.instance.tryToMakeAccessible(var3)) {
               throw Context.throwAsScriptRuntimeEx(var6);
            }

            return var3.invoke(var1, var2);
         }
      } catch (InvocationTargetException var7) {
         Throwable var5 = var7;

         do {
            var5 = ((InvocationTargetException)var5).getTargetException();
         } while (var5 instanceof InvocationTargetException);

         if (var5 instanceof ContinuationPending) {
            throw (ContinuationPending)var5;
         } else {
            throw Context.throwAsScriptRuntimeEx(var5);
         }
      } catch (Exception var8) {
         throw Context.throwAsScriptRuntimeEx(var8);
      }
   }

   Object newInstance(Object[] var1) {
      Constructor var2 = this.ctor();

      try {
         try {
            return var2.newInstance(var1);
         } catch (IllegalAccessException var4) {
            if (!VMBridge.instance.tryToMakeAccessible(var2)) {
               throw Context.throwAsScriptRuntimeEx(var4);
            } else {
               return var2.newInstance(var1);
            }
         }
      } catch (Exception var5) {
         throw Context.throwAsScriptRuntimeEx(var5);
      }
   }

   private static Method searchAccessibleMethod(Method var0, Class<?>[] var1) {
      int var2 = var0.getModifiers();
      if (Modifier.isPublic(var2) && !Modifier.isStatic(var2)) {
         Class var3 = var0.getDeclaringClass();
         if (!Modifier.isPublic(var3.getModifiers())) {
            String var4 = var0.getName();
            Class[] var5 = var3.getInterfaces();
            int var6 = 0;

            for (int var7 = var5.length; var6 != var7; var6++) {
               Class var8 = var5[var6];
               if (Modifier.isPublic(var8.getModifiers())) {
                  try {
                     return var8.getMethod(var4, var1);
                  } catch (NoSuchMethodException var12) {
                  } catch (SecurityException var13) {
                  }
               }
            }

            while (true) {
               var3 = var3.getSuperclass();
               if (var3 == null) {
                  break;
               }

               if (Modifier.isPublic(var3.getModifiers())) {
                  try {
                     Method var14 = var3.getMethod(var4, var1);
                     int var15 = var14.getModifiers();
                     if (Modifier.isPublic(var15) && !Modifier.isStatic(var15)) {
                        return var14;
                     }
                  } catch (NoSuchMethodException var10) {
                  } catch (SecurityException var11) {
                  }
               }
            }
         }
      }

      return null;
   }

   private void readObject(ObjectInputStream var1) throws IOException, ClassNotFoundException {
      var1.defaultReadObject();
      Member var2 = readMember(var1);
      if (var2 instanceof Method) {
         this.init((Method)var2);
      } else {
         this.init((Constructor<?>)var2);
      }
   }

   private void writeObject(ObjectOutputStream var1) throws IOException {
      var1.defaultWriteObject();
      writeMember(var1, this.memberObject);
   }

   private static void writeMember(ObjectOutputStream var0, Member var1) throws IOException {
      if (var1 == null) {
         var0.writeBoolean(false);
      } else {
         var0.writeBoolean(true);
         if (!(var1 instanceof Method) && !(var1 instanceof Constructor)) {
            throw new IllegalArgumentException("not Method or Constructor");
         }

         var0.writeBoolean(var1 instanceof Method);
         var0.writeObject(var1.getName());
         var0.writeObject(var1.getDeclaringClass());
         if (var1 instanceof Method) {
            writeParameters(var0, ((Method)var1).getParameterTypes());
         } else {
            writeParameters(var0, ((Constructor)var1).getParameterTypes());
         }
      }
   }

   private static Member readMember(ObjectInputStream var0) throws IOException, ClassNotFoundException {
      if (!var0.readBoolean()) {
         return null;
      }

      boolean var1 = var0.readBoolean();
      String var2 = (String)var0.readObject();
      Class var3 = (Class)var0.readObject();
      Class[] var4 = readParameters(var0);

      try {
         return var1 ? var3.getMethod(var2, var4) : var3.getConstructor(var4);
      } catch (NoSuchMethodException var6) {
         throw new IOException("Cannot find member: " + var6);
      }
   }

   private static void writeParameters(ObjectOutputStream var0, Class<?>[] var1) throws IOException {
      var0.writeShort(var1.length);

      label28:
      for (Class var5 : var1) {
         boolean var6 = var5.isPrimitive();
         var0.writeBoolean(var6);
         if (!var6) {
            var0.writeObject(var5);
         } else {
            for (int var7 = 0; var7 < primitives.length; var7++) {
               if (var5.equals(primitives[var7])) {
                  var0.writeByte(var7);
                  continue label28;
               }
            }

            throw new IllegalArgumentException("Primitive " + var5 + " not found");
         }
      }
   }

   private static Class<?>[] readParameters(ObjectInputStream var0) throws IOException, ClassNotFoundException {
      Class[] var1 = new Class[var0.readShort()];

      for (int var2 = 0; var2 < var1.length; var2++) {
         if (!var0.readBoolean()) {
            var1[var2] = (Class)var0.readObject();
         } else {
            var1[var2] = primitives[var0.readByte()];
         }
      }

      return var1;
   }
}
