package org.mozilla.javascript;

import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.concurrent.CopyOnWriteArrayList;

public class NativeJavaMethod extends BaseFunction {
   private static final long serialVersionUID = -3440381785576412928L;
   private static final int PREFERENCE_EQUAL = 0;
   private static final int PREFERENCE_FIRST_ARG = 1;
   private static final int PREFERENCE_SECOND_ARG = 2;
   private static final int PREFERENCE_AMBIGUOUS = 3;
   private static final boolean debug = false;
   MemberBox[] methods;
   private String functionName;
   private final transient CopyOnWriteArrayList<ResolvedOverload> overloadCache = new CopyOnWriteArrayList<>();

   NativeJavaMethod(MemberBox[] var1) {
      this.functionName = var1[0].getName();
      this.methods = var1;
   }

   NativeJavaMethod(MemberBox[] var1, String var2) {
      this.functionName = var2;
      this.methods = var1;
   }

   NativeJavaMethod(MemberBox var1, String var2) {
      this.functionName = var2;
      this.methods = new MemberBox[]{var1};
   }

   public NativeJavaMethod(Method var1, String var2) {
      this(new MemberBox(var1), var2);
   }

   @Override
   public String getFunctionName() {
      return this.functionName;
   }

   static String scriptSignature(Object[] var0) {
      StringBuilder var1 = new StringBuilder();

      for (int var2 = 0; var2 != var0.length; var2++) {
         Object var3 = var0[var2];
         String var4;
         if (var3 == null) {
            var4 = "null";
         } else if (var3 instanceof Boolean) {
            var4 = "boolean";
         } else if (var3 instanceof String) {
            var4 = "string";
         } else if (var3 instanceof Number) {
            var4 = "number";
         } else if (var3 instanceof Scriptable) {
            if (var3 instanceof Undefined) {
               var4 = "undefined";
            } else if (var3 instanceof Wrapper) {
               Object var5 = ((Wrapper)var3).unwrap();
               var4 = var5.getClass().getName();
            } else if (var3 instanceof Function) {
               var4 = "function";
            } else {
               var4 = "object";
            }
         } else {
            var4 = JavaMembers.javaSignature(var3.getClass());
         }

         if (var2 != 0) {
            var1.append(',');
         }

         var1.append(var4);
      }

      return var1.toString();
   }

   @Override
   String decompile(int var1, int var2) {
      StringBuilder var3 = new StringBuilder();
      boolean var4 = 0 != (var2 & 1);
      if (!var4) {
         var3.append("function ");
         var3.append(this.getFunctionName());
         var3.append("() {");
      }

      var3.append("/*\n");
      var3.append(this.toString());
      var3.append(var4 ? "*/\n" : "*/}\n");
      return var3.toString();
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      int var2 = 0;

      for (int var3 = this.methods.length; var2 != var3; var2++) {
         if (this.methods[var2].isMethod()) {
            Method var4 = this.methods[var2].method();
            var1.append(JavaMembers.javaSignature(var4.getReturnType()));
            var1.append(' ');
            var1.append(var4.getName());
         } else {
            var1.append(this.methods[var2].getName());
         }

         var1.append(JavaMembers.liveConnectSignature(this.methods[var2].argTypes));
         var1.append('\n');
      }

      return var1.toString();
   }

   @Override
   public Object call(Context var1, Scriptable var2, Scriptable var3, Object[] var4) {
      if (this.methods.length == 0) {
         throw new RuntimeException("No methods defined for call");
      }

      int var5 = this.findCachedFunction(var1, var4);
      if (var5 < 0) {
         Class var13 = this.methods[0].method().getDeclaringClass();
         String var14 = var13.getName() + '.' + this.getFunctionName() + '(' + scriptSignature(var4) + ')';
         throw Context.reportRuntimeErrorById("msg.java.no_such_method", var14);
      }

      MemberBox var6 = this.methods[var5];
      Class[] var7 = var6.argTypes;
      if (var6.vararg) {
         Object[] var8 = new Object[var7.length];

         for (int var9 = 0; var9 < var7.length - 1; var9++) {
            var8[var9] = Context.jsToJava(var4[var9], var7[var9]);
         }

         Object var17;
         if (var4.length != var7.length
            || var4[var4.length - 1] != null && !(var4[var4.length - 1] instanceof NativeArray) && !(var4[var4.length - 1] instanceof NativeJavaArray)) {
            Class var10 = var7[var7.length - 1].getComponentType();
            var17 = Array.newInstance(var10, var4.length - var7.length + 1);

            for (int var11 = 0; var11 < Array.getLength(var17); var11++) {
               Object var12 = Context.jsToJava(var4[var7.length - 1 + var11], var10);
               Array.set(var17, var11, var12);
            }
         } else {
            var17 = Context.jsToJava(var4[var4.length - 1], var7[var7.length - 1]);
         }

         var8[var7.length - 1] = var17;
         var4 = var8;
      } else {
         Object[] var15 = var4;

         for (int var18 = 0; var18 < var4.length; var18++) {
            Object var21 = var4[var18];
            Object var24 = Context.jsToJava(var21, var7[var18]);
            if (var24 != var21) {
               if (var15 == var4) {
                  var4 = (Object[])var4.clone();
               }

               var4[var18] = var24;
            }
         }
      }

      Object var16;
      if (var6.isStatic()) {
         var16 = null;
      } else {
         Scriptable var19 = var3;
         Class var22 = var6.getDeclaringClass();

         while (true) {
            if (var19 == null) {
               throw Context.reportRuntimeErrorById("msg.nonjava.method", this.getFunctionName(), ScriptRuntime.toString(var3), var22.getName());
            }

            if (var19 instanceof Wrapper) {
               var16 = ((Wrapper)var19).unwrap();
               if (var22.isInstance(var16)) {
                  break;
               }
            }

            var19 = var19.getPrototype();
         }
      }

      Object var20 = var6.invoke(var16, var4);
      Class var23 = var6.method().getReturnType();
      Object var25 = var1.getWrapFactory().wrap(var1, var2, var20, var23);
      if (var25 == null && var23 == void.class) {
         var25 = Undefined.instance;
      }

      return var25;
   }

   int findCachedFunction(Context var1, Object[] var2) {
      if (this.methods.length > 1) {
         for (ResolvedOverload var4 : this.overloadCache) {
            if (var4.matches(var2)) {
               return var4.index;
            }
         }

         int var5 = findFunction(var1, this.methods, var2);
         if (this.overloadCache.size() < this.methods.length * 2) {
            ResolvedOverload var6 = new ResolvedOverload(var2, var5);
            this.overloadCache.addIfAbsent(var6);
         }

         return var5;
      } else {
         return findFunction(var1, this.methods, var2);
      }
   }

   static int findFunction(Context var0, MemberBox[] var1, Object[] var2) {
      if (var1.length == 0) {
         return -1;
      }

      if (var1.length == 1) {
         MemberBox var16 = var1[0];
         Class[] var17 = var16.argTypes;
         int var18 = var17.length;
         if (var16.vararg) {
            if (--var18 > var2.length) {
               return -1;
            }
         } else if (var18 != var2.length) {
            return -1;
         }

         for (int var20 = 0; var20 != var18; var20++) {
            if (!NativeJavaObject.canConvert(var2[var20], var17[var20])) {
               return -1;
            }
         }

         return 0;
      } else {
         int var3 = -1;
         int[] var4 = null;
         int var5 = 0;

         label149:
         for (int var6 = 0; var6 < var1.length; var6++) {
            MemberBox var7 = var1[var6];
            Class[] var8 = var7.argTypes;
            int var9 = var8.length;
            if (var7.vararg ? --var9 <= var2.length : var9 == var2.length) {
               for (int var10 = 0; var10 < var9; var10++) {
                  if (!NativeJavaObject.canConvert(var2[var10], var8[var10])) {
                     continue label149;
                  }
               }

               if (var3 < 0) {
                  var3 = var6;
               } else {
                  int var26 = 0;
                  int var11 = 0;

                  for (int var12 = -1; var12 != var5; var12++) {
                     int var13;
                     if (var12 == -1) {
                        var13 = var3;
                     } else {
                        var13 = var4[var12];
                     }

                     MemberBox var14 = var1[var13];
                     if (!var0.hasFeature(13) || var14.isPublic() == var7.isPublic()) {
                        int var15 = preferSignature(var2, var8, var7.vararg, var14.argTypes, var14.vararg);
                        if (var15 == 3) {
                           break;
                        }

                        if (var15 == 1) {
                           var26++;
                        } else {
                           if (var15 != 2) {
                              if (var15 != 0) {
                                 Kit.codeBug();
                              }

                              if (var14.isStatic() && var14.getDeclaringClass().isAssignableFrom(var7.getDeclaringClass())) {
                                 if (var12 == -1) {
                                    var3 = var6;
                                 } else {
                                    var4[var12] = var6;
                                 }
                              }
                              continue label149;
                           }

                           var11++;
                        }
                     } else if (!var14.isPublic()) {
                        var26++;
                     } else {
                        var11++;
                     }
                  }

                  if (var26 == 1 + var5) {
                     var3 = var6;
                     var5 = 0;
                  } else if (var11 != 1 + var5) {
                     if (var4 == null) {
                        var4 = new int[var1.length - 1];
                     }

                     var4[var5] = var6;
                     var5++;
                  }
               }
            }
         }

         if (var3 < 0) {
            return -1;
         }

         if (var5 == 0) {
            return var3;
         }

         StringBuilder var19 = new StringBuilder();

         for (int var21 = -1; var21 != var5; var21++) {
            int var23;
            if (var21 == -1) {
               var23 = var3;
            } else {
               var23 = var4[var21];
            }

            var19.append("\n    ");
            var19.append(var1[var23].toJavaDeclaration());
         }

         MemberBox var22 = var1[var3];
         String var24 = var22.getName();
         String var25 = var22.getDeclaringClass().getName();
         if (var1[0].isCtor()) {
            throw Context.reportRuntimeErrorById("msg.constructor.ambiguous", var24, scriptSignature(var2), var19.toString());
         } else {
            throw Context.reportRuntimeErrorById("msg.method.ambiguous", var25, var24, scriptSignature(var2), var19.toString());
         }
      }
   }

   private static int preferSignature(Object[] var0, Class<?>[] var1, boolean var2, Class<?>[] var3, boolean var4) {
      byte var5 = 0;

      for (int var6 = 0; var6 < var0.length; var6++) {
         Class var7 = var2 && var6 >= var1.length ? var1[var1.length - 1] : var1[var6];
         Class var8 = var4 && var6 >= var3.length ? var3[var3.length - 1] : var3[var6];
         if (var7 != var8) {
            Object var9 = var0[var6];
            int var10 = NativeJavaObject.getConversionWeight(var9, var7);
            int var11 = NativeJavaObject.getConversionWeight(var9, var8);
            byte var12;
            if (var10 < var11) {
               var12 = 1;
            } else if (var10 > var11) {
               var12 = 2;
            } else if (var10 == 0) {
               if (var7.isAssignableFrom(var8)) {
                  var12 = 2;
               } else if (var8.isAssignableFrom(var7)) {
                  var12 = 1;
               } else {
                  var12 = 3;
               }
            } else {
               var12 = 3;
            }

            var5 |= var12;
            if (var5 == 3) {
               break;
            }
         }
      }

      return var5;
   }

   private static void printDebug(String var0, MemberBox var1, Object[] var2) {
   }
}
