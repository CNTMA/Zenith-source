package org.mozilla.javascript;

public final class ES6Generator extends IdScriptableObject {
   private static final long serialVersionUID = 1645892441041347273L;
   private static final Object GENERATOR_TAG = "Generator";
   private static final int Id_next = 1;
   private static final int Id_return = 2;
   private static final int Id_throw = 3;
   private static final int SymbolId_iterator = 4;
   private static final int MAX_PROTOTYPE_ID = 4;
   private NativeFunction function;
   private Object savedState;
   private String lineSource;
   private int lineNumber;
   private ES6Generator.State state = ES6Generator.State.SUSPENDED_START;
   private Object delegee;

   static ES6Generator init(ScriptableObject var0, boolean var1) {
      ES6Generator var2 = new ES6Generator();
      if (var0 != null) {
         var2.setParentScope(var0);
         var2.setPrototype(getObjectPrototype(var0));
      }

      var2.activatePrototypeMap(4);
      if (var1) {
         var2.sealObject();
      }

      if (var0 != null) {
         var0.associateValue(GENERATOR_TAG, var2);
      }

      return var2;
   }

   private ES6Generator() {
   }

   public ES6Generator(Scriptable var1, NativeFunction var2, Object var3) {
      this.function = var2;
      this.savedState = var3;
      Scriptable var4 = ScriptableObject.getTopLevelScope(var1);
      this.setParentScope(var4);
      ES6Generator var5 = (ES6Generator)ScriptableObject.getTopScopeValue(var4, GENERATOR_TAG);
      this.setPrototype(var5);
   }

   @Override
   public String getClassName() {
      return "Generator";
   }

   @Override
   protected void initPrototypeId(int var1) {
      if (var1 == 4) {
         this.initPrototypeMethod(GENERATOR_TAG, var1, SymbolKey.ITERATOR, "[Symbol.iterator]", 0);
      } else {
         String var2;
         byte var3;
         switch (var1) {
            case 1:
               var3 = 1;
               var2 = "next";
               break;
            case 2:
               var3 = 1;
               var2 = "return";
               break;
            case 3:
               var3 = 1;
               var2 = "throw";
               break;
            default:
               throw new IllegalArgumentException(String.valueOf(var1));
         }

         this.initPrototypeMethod(GENERATOR_TAG, var1, var2, var3);
      }
   }

   @Override
   public Object execIdCall(IdFunctionObject var1, Context var2, Scriptable var3, Scriptable var4, Object[] var5) {
      if (!var1.hasTag(GENERATOR_TAG)) {
         return super.execIdCall(var1, var2, var3, var4, var5);
      }

      int var6 = var1.methodId();
      ES6Generator var7 = ensureType(var4, ES6Generator.class, var1);
      Object var8 = var5.length >= 1 ? var5[0] : Undefined.instance;
      switch (var6) {
         case 1:
            if (var7.delegee == null) {
               return var7.resumeLocal(var2, var3, var8);
            }

            return var7.resumeDelegee(var2, var3, var8);
         case 2:
            if (var7.delegee == null) {
               return var7.resumeAbruptLocal(var2, var3, 2, var8);
            }

            return var7.resumeDelegeeReturn(var2, var3, var8);
         case 3:
            if (var7.delegee == null) {
               return var7.resumeAbruptLocal(var2, var3, 1, var8);
            }

            return var7.resumeDelegeeThrow(var2, var3, var8);
         case 4:
            return var4;
         default:
            throw new IllegalArgumentException(String.valueOf(var6));
      }
   }

   private Scriptable resumeDelegee(Context var1, Scriptable var2, Object var3) {
      try {
         Object[] var4 = Undefined.instance.equals(var3) ? ScriptRuntime.emptyArgs : new Object[]{var3};
         Callable var5 = ScriptRuntime.getPropFunctionAndThis(this.delegee, "next", var1, var2);
         Scriptable var6 = ScriptRuntime.lastStoredScriptable(var1);
         Object var7 = var5.call(var1, var2, var6, var4);
         Scriptable var8 = ScriptableObject.ensureScriptable(var7);
         if (ScriptRuntime.isIteratorDone(var1, var8)) {
            this.delegee = null;
            return this.resumeLocal(var1, var2, ScriptableObject.getProperty(var8, "value"));
         } else {
            return var8;
         }
      } catch (RhinoException var9) {
         this.delegee = null;
         return this.resumeAbruptLocal(var1, var2, 1, var9);
      }
   }

   private Scriptable resumeDelegeeThrow(Context var1, Scriptable var2, Object var3) {
      boolean var4 = false;

      try {
         Callable var5 = ScriptRuntime.getPropFunctionAndThis(this.delegee, "throw", var1, var2);
         Scriptable var6 = ScriptRuntime.lastStoredScriptable(var1);
         Object var7 = var5.call(var1, var2, var6, new Object[]{var3});
         if (ScriptRuntime.isIteratorDone(var1, var7)) {
            try {
               var4 = true;
               this.callReturnOptionally(var1, var2, Undefined.instance);
            } finally {
               this.delegee = null;
            }

            return this.resumeLocal(var1, var2, ScriptRuntime.getObjectProp(var7, "value", var1, var2));
         } else {
            return ensureScriptable(var7);
         }
      } catch (RhinoException var21) {
         try {
            if (!var4) {
               try {
                  this.callReturnOptionally(var1, var2, Undefined.instance);
               } catch (RhinoException var18) {
                  return this.resumeAbruptLocal(var1, var2, 1, var18);
               }
            }
         } finally {
            this.delegee = null;
         }

         return this.resumeAbruptLocal(var1, var2, 1, var21);
      }
   }

   private Scriptable resumeDelegeeReturn(Context var1, Scriptable var2, Object var3) {
      try {
         Object var4 = this.callReturnOptionally(var1, var2, var3);
         if (var4 != null) {
            if (ScriptRuntime.isIteratorDone(var1, var4)) {
               this.delegee = null;
               return this.resumeAbruptLocal(var1, var2, 2, ScriptRuntime.getObjectPropNoWarn(var4, "value", var1, var2));
            } else {
               return ensureScriptable(var4);
            }
         } else {
            this.delegee = null;
            return this.resumeAbruptLocal(var1, var2, 2, var3);
         }
      } catch (RhinoException var5) {
         this.delegee = null;
         return this.resumeAbruptLocal(var1, var2, 1, var5);
      }
   }

   private Scriptable resumeLocal(Context var1, Scriptable var2, Object var3) {
      if (this.state == ES6Generator.State.COMPLETED) {
         return ES6Iterator.makeIteratorResult(var1, var2, Boolean.TRUE);
      }

      if (this.state == ES6Generator.State.EXECUTING) {
         throw ScriptRuntime.typeErrorById("msg.generator.executing");
      }

      Scriptable var4 = ES6Iterator.makeIteratorResult(var1, var2, Boolean.FALSE);
      this.state = ES6Generator.State.EXECUTING;

      try {
         Object var5 = this.function.resumeGenerator(var1, var2, 0, this.savedState, var3);
         if (var5 instanceof ES6Generator.YieldStarResult) {
            this.state = ES6Generator.State.SUSPENDED_YIELD;
            ES6Generator.YieldStarResult var6 = (ES6Generator.YieldStarResult)var5;

            try {
               this.delegee = ScriptRuntime.callIterator(var6.getResult(), var1, var2);
            } catch (RhinoException var24) {
               return this.resumeAbruptLocal(var1, var2, 1, var24);
            }

            Scriptable var7;
            try {
               var7 = this.resumeDelegee(var1, var2, Undefined.instance);
            } finally {
               this.state = ES6Generator.State.EXECUTING;
            }

            if (ScriptRuntime.isIteratorDone(var1, var7)) {
               this.state = ES6Generator.State.COMPLETED;
            }

            return var7;
         }

         ScriptableObject.putProperty(var4, "value", var5);
      } catch (NativeGenerator.GeneratorClosedException var25) {
         this.state = ES6Generator.State.COMPLETED;
      } catch (JavaScriptException var26) {
         this.state = ES6Generator.State.COMPLETED;
         if (!(var26.getValue() instanceof NativeIterator.StopIteration)) {
            this.lineNumber = var26.lineNumber();
            this.lineSource = var26.lineSource();
            if (var26.getValue() instanceof RhinoException) {
               throw (RhinoException)var26.getValue();
            }

            throw var26;
         }

         ScriptableObject.putProperty(var4, "value", ((NativeIterator.StopIteration)var26.getValue()).getValue());
      } catch (RhinoException var27) {
         this.lineNumber = var27.lineNumber();
         this.lineSource = var27.lineSource();
         throw var27;
      } finally {
         if (this.state == ES6Generator.State.COMPLETED) {
            ScriptableObject.putProperty(var4, "done", Boolean.TRUE);
         } else {
            this.state = ES6Generator.State.SUSPENDED_YIELD;
         }
      }

      return var4;
   }

   private Scriptable resumeAbruptLocal(Context var1, Scriptable var2, int var3, Object var4) {
      if (this.state == ES6Generator.State.EXECUTING) {
         throw ScriptRuntime.typeErrorById("msg.generator.executing");
      }

      if (this.state == ES6Generator.State.SUSPENDED_START) {
         this.state = ES6Generator.State.COMPLETED;
      }

      Scriptable var5 = ES6Iterator.makeIteratorResult(var1, var2, Boolean.FALSE);
      if (this.state == ES6Generator.State.COMPLETED) {
         if (var3 == 1) {
            throw new JavaScriptException(var4, this.lineSource, this.lineNumber);
         }

         ScriptableObject.putProperty(var5, "done", Boolean.TRUE);
         return var5;
      } else {
         this.state = ES6Generator.State.EXECUTING;
         Object var6 = var4;
         if (var3 == 2) {
            if (!(var4 instanceof NativeGenerator.GeneratorClosedException)) {
               var6 = new NativeGenerator.GeneratorClosedException();
            }
         } else if (var4 instanceof JavaScriptException) {
            var6 = ((JavaScriptException)var4).getValue();
         } else if (var4 instanceof RhinoException) {
            var6 = ScriptRuntime.wrapException((Throwable)var4, var2, var1);
         }

         try {
            Object var7 = this.function.resumeGenerator(var1, var2, var3, this.savedState, var6);
            ScriptableObject.putProperty(var5, "value", var7);
            this.state = ES6Generator.State.SUSPENDED_YIELD;
         } catch (NativeGenerator.GeneratorClosedException var13) {
            this.state = ES6Generator.State.COMPLETED;
         } catch (JavaScriptException var14) {
            this.state = ES6Generator.State.COMPLETED;
            if (!(var14.getValue() instanceof NativeIterator.StopIteration)) {
               this.lineNumber = var14.lineNumber();
               this.lineSource = var14.lineSource();
               if (var14.getValue() instanceof RhinoException) {
                  throw (RhinoException)var14.getValue();
               }

               throw var14;
            }

            ScriptableObject.putProperty(var5, "value", ((NativeIterator.StopIteration)var14.getValue()).getValue());
         } catch (RhinoException var15) {
            this.state = ES6Generator.State.COMPLETED;
            this.lineNumber = var15.lineNumber();
            this.lineSource = var15.lineSource();
            throw var15;
         } finally {
            if (this.state == ES6Generator.State.COMPLETED) {
               this.delegee = null;
               ScriptableObject.putProperty(var5, "done", Boolean.TRUE);
            }
         }

         return var5;
      }
   }

   private Object callReturnOptionally(Context var1, Scriptable var2, Object var3) {
      Object[] var4 = Undefined.instance.equals(var3) ? ScriptRuntime.emptyArgs : new Object[]{var3};
      Object var5 = ScriptRuntime.getObjectPropNoWarn(this.delegee, "return", var1, var2);
      if (!Undefined.instance.equals(var5)) {
         if (!(var5 instanceof Callable)) {
            throw ScriptRuntime.typeErrorById("msg.isnt.function", "return", ScriptRuntime.typeof(var5));
         } else {
            return ((Callable)var5).call(var1, var2, ensureScriptable(this.delegee), var4);
         }
      } else {
         return null;
      }
   }

   @Override
   protected int findPrototypeId(Symbol var1) {
      return SymbolKey.ITERATOR.equals(var1) ? 4 : 0;
   }

   @Override
   protected int findPrototypeId(String var1) {
      byte var2 = 0;
      String var3 = null;
      int var4 = var1.length();
      if (var4 == 4) {
         var3 = "next";
         var2 = 1;
      } else if (var4 == 5) {
         var3 = "throw";
         var2 = 3;
      } else if (var4 == 6) {
         var3 = "return";
         var2 = 2;
      }

      if (var3 != null && var3 != var1 && !var3.equals(var1)) {
         var2 = 0;
      }

      return var2;
   }

   enum State {
      SUSPENDED_START,
      SUSPENDED_YIELD,
      EXECUTING,
      COMPLETED;
   }

   public static final class YieldStarResult {
      private Object result;

      public YieldStarResult(Object var1) {
         this.result = var1;
      }

      Object getResult() {
         return this.result;
      }
   }
}
