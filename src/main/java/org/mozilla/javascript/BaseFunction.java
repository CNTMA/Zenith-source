package org.mozilla.javascript;

public class BaseFunction extends IdScriptableObject implements Function {
   private static final long serialVersionUID = 5311394446546053859L;
   private static final Object FUNCTION_TAG = "Function";
   private static final String FUNCTION_CLASS = "Function";
   static final String GENERATOR_FUNCTION_CLASS = "__GeneratorFunction";
   protected static final int Id_length = 1;
   protected static final int Id_arity = 2;
   protected static final int Id_name = 3;
   protected static final int Id_prototype = 4;
   protected static final int Id_arguments = 5;
   protected static final int MAX_INSTANCE_ID = 5;
   private static final int Id_constructor = 1;
   private static final int Id_toString = 2;
   private static final int Id_toSource = 3;
   private static final int Id_apply = 4;
   private static final int Id_call = 5;
   private static final int Id_bind = 6;
   private static final int MAX_PROTOTYPE_ID = 6;
   private Object prototypeProperty;
   private Object argumentsObj = NOT_FOUND;
   private String nameValue = null;
   private boolean isGeneratorFunction = false;
   private int prototypePropertyAttributes = 6;
   private int argumentsAttributes = 6;
   private int arityPropertyAttributes = 7;
   private int namePropertyAttributes = 3;
   private int lengthPropertyAttributes = 7;

   static void init(Context var0, Scriptable var1, boolean var2) {
      BaseFunction var3 = new BaseFunction();
      var3.prototypePropertyAttributes = 7;
      if (var0.getLanguageVersion() >= 200) {
         var3.setStandardPropertyAttributes(3);
      }

      var3.exportAsJSClass(6, var1, var2);
   }

   @Deprecated
   static void init(Scriptable var0, boolean var1) {
      init(Context.getContext(), var0, var1);
   }

   static Object initAsGeneratorFunction(Scriptable var0, boolean var1) {
      BaseFunction var2 = new BaseFunction(true);
      var2.prototypePropertyAttributes = 5;
      var2.exportAsJSClass(6, var0, var1);
      return ScriptableObject.getProperty(var0, "__GeneratorFunction");
   }

   public BaseFunction() {
   }

   public BaseFunction(boolean var1) {
      this.isGeneratorFunction = var1;
   }

   public BaseFunction(Scriptable var1, Scriptable var2) {
      super(var1, var2);
   }

   @Override
   public String getClassName() {
      return this.isGeneratorFunction() ? "__GeneratorFunction" : "Function";
   }

   protected boolean isGeneratorFunction() {
      return this.isGeneratorFunction;
   }

   @Override
   public String getTypeOf() {
      return this.avoidObjectDetection() ? "undefined" : "function";
   }

   @Override
   public boolean hasInstance(Scriptable var1) {
      Object var2 = ScriptableObject.getProperty(this, "prototype");
      if (var2 instanceof Scriptable) {
         return ScriptRuntime.jsDelegatesTo(var1, (Scriptable)var2);
      } else {
         throw ScriptRuntime.typeErrorById("msg.instanceof.bad.prototype", this.getFunctionName());
      }
   }

   @Override
   protected int getMaxInstanceId() {
      return 5;
   }

   @Override
   protected int findInstanceIdInfo(String var1) {
      switch (var1) {
         case "length":
            if (this.lengthPropertyAttributes >= 0) {
               return instanceIdInfo(this.lengthPropertyAttributes, 1);
            }
            break;
         case "arity":
            if (this.arityPropertyAttributes >= 0) {
               return instanceIdInfo(this.arityPropertyAttributes, 2);
            }
            break;
         case "name":
            if (this.namePropertyAttributes >= 0) {
               return instanceIdInfo(this.namePropertyAttributes, 3);
            }
            break;
         case "prototype":
            if (this.hasPrototypeProperty()) {
               return instanceIdInfo(this.prototypePropertyAttributes, 4);
            }
            break;
         case "arguments":
            return instanceIdInfo(this.argumentsAttributes, 5);
      }

      return super.findInstanceIdInfo(var1);
   }

   @Override
   protected String getInstanceIdName(int var1) {
      switch (var1) {
         case 1:
            return "length";
         case 2:
            return "arity";
         case 3:
            return "name";
         case 4:
            return "prototype";
         case 5:
            return "arguments";
         default:
            return super.getInstanceIdName(var1);
      }
   }

   @Override
   protected Object getInstanceIdValue(int var1) {
      switch (var1) {
         case 1:
            return this.lengthPropertyAttributes >= 0 ? this.getLength() : NOT_FOUND;
         case 2:
            return this.arityPropertyAttributes >= 0 ? this.getArity() : NOT_FOUND;
         case 3:
            return this.namePropertyAttributes >= 0 ? (this.nameValue != null ? this.nameValue : this.getFunctionName()) : NOT_FOUND;
         case 4:
            return this.getPrototypeProperty();
         case 5:
            return this.getArguments();
         default:
            return super.getInstanceIdValue(var1);
      }
   }

   @Override
   protected void setInstanceIdValue(int var1, Object var2) {
      switch (var1) {
         case 1:
            if (var2 == NOT_FOUND) {
               this.lengthPropertyAttributes = -1;
            }

            return;
         case 2:
            if (var2 == NOT_FOUND) {
               this.arityPropertyAttributes = -1;
            }

            return;
         case 3:
            if (var2 == NOT_FOUND) {
               this.namePropertyAttributes = -1;
               this.nameValue = null;
            } else if (var2 instanceof CharSequence) {
               this.nameValue = ScriptRuntime.toString(var2);
            } else {
               this.nameValue = "";
            }

            return;
         case 4:
            if ((this.prototypePropertyAttributes & 1) == 0) {
               this.prototypeProperty = var2 != null ? var2 : UniqueTag.NULL_VALUE;
            }

            return;
         case 5:
            if (var2 == NOT_FOUND) {
               Kit.codeBug();
            }

            if (this.defaultHas("arguments")) {
               this.defaultPut("arguments", var2);
            } else if ((this.argumentsAttributes & 1) == 0) {
               this.argumentsObj = var2;
            }

            return;
         default:
            super.setInstanceIdValue(var1, var2);
      }
   }

   @Override
   protected void setInstanceIdAttributes(int var1, int var2) {
      switch (var1) {
         case 1:
            this.lengthPropertyAttributes = var2;
            return;
         case 2:
            this.arityPropertyAttributes = var2;
            return;
         case 3:
            this.namePropertyAttributes = var2;
            return;
         case 4:
            this.prototypePropertyAttributes = var2;
            return;
         case 5:
            this.argumentsAttributes = var2;
            return;
         default:
            super.setInstanceIdAttributes(var1, var2);
      }
   }

   @Override
   protected void fillConstructorProperties(IdFunctionObject var1) {
      var1.setPrototype(this);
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
            var3 = 1;
            var2 = "toSource";
            break;
         case 4:
            var3 = 2;
            var2 = "apply";
            break;
         case 5:
            var3 = 1;
            var2 = "call";
            break;
         case 6:
            var3 = 1;
            var2 = "bind";
            break;
         default:
            throw new IllegalArgumentException(String.valueOf(var1));
      }

      this.initPrototypeMethod(FUNCTION_TAG, var1, var2, var3);
   }

   static boolean isApply(IdFunctionObject var0) {
      return var0.hasTag(FUNCTION_TAG) && var0.methodId() == 4;
   }

   static boolean isApplyOrCall(IdFunctionObject var0) {
      if (var0.hasTag(FUNCTION_TAG)) {
         switch (var0.methodId()) {
            case 4:
            case 5:
               return true;
         }
      }

      return false;
   }

   @Override
   public Object execIdCall(IdFunctionObject var1, Context var2, Scriptable var3, Scriptable var4, Object[] var5) {
      if (!var1.hasTag(FUNCTION_TAG)) {
         return super.execIdCall(var1, var2, var3, var4, var5);
      }

      int var6 = var1.methodId();
      switch (var6) {
         case 1:
            return this.jsConstructor(var2, var3, var5);
         case 2:
            BaseFunction var12 = realFunction(var4, var1);
            int var14 = ScriptRuntime.toInt32(var5, 0);
            return var12.decompile(var14, 0);
         case 3:
            BaseFunction var11 = realFunction(var4, var1);
            int var13 = 0;
            byte var15 = 2;
            if (var5.length != 0) {
               var13 = ScriptRuntime.toInt32(var5[0]);
               if (var13 >= 0) {
                  var15 = 0;
               } else {
                  var13 = 0;
               }
            }

            return var11.decompile(var13, var15);
         case 4:
         case 5:
            return ScriptRuntime.applyOrCall(var6 == 4, var2, var3, var4, var5);
         case 6:
            if (!(var4 instanceof Callable)) {
               throw ScriptRuntime.notFunctionError(var4);
            }

            Callable var7 = (Callable)var4;
            int var8 = var5.length;
            Scriptable var9;
            Object[] var10;
            if (var8 > 0) {
               var9 = ScriptRuntime.toObjectOrNull(var2, var5[0], var3);
               var10 = new Object[var8 - 1];
               System.arraycopy(var5, 1, var10, 0, var8 - 1);
            } else {
               var9 = null;
               var10 = ScriptRuntime.emptyArgs;
            }

            return new BoundFunction(var2, var3, var7, var9, var10);
         default:
            throw new IllegalArgumentException(String.valueOf(var6));
      }
   }

   private static BaseFunction realFunction(Scriptable var0, IdFunctionObject var1) {
      if (var0 == null) {
         throw ScriptRuntime.notFunctionError(null);
      }

      Object var2 = var0.getDefaultValue(ScriptRuntime.FunctionClass);
      if (var2 instanceof Delegator) {
         var2 = ((Delegator)var2).getDelegee();
      }

      return ensureType(var2, BaseFunction.class, var1);
   }

   public void setImmunePrototypeProperty(Object var1) {
      if ((this.prototypePropertyAttributes & 1) != 0) {
         throw new IllegalStateException();
      }

      this.prototypeProperty = var1 != null ? var1 : UniqueTag.NULL_VALUE;
      this.prototypePropertyAttributes = 7;
   }

   protected Scriptable getClassPrototype() {
      Object var1 = this.getPrototypeProperty();
      return var1 instanceof Scriptable ? (Scriptable)var1 : ScriptableObject.getObjectPrototype(this);
   }

   @Override
   public Object call(Context var1, Scriptable var2, Scriptable var3, Object[] var4) {
      return Undefined.instance;
   }

   @Override
   public Scriptable construct(Context var1, Scriptable var2, Object[] var3) {
      Scriptable var4 = this.createObject(var1, var2);
      if (var4 != null) {
         Object var5 = this.call(var1, var2, var4, var3);
         if (var5 instanceof Scriptable) {
            var4 = (Scriptable)var5;
         }
      } else {
         Object var7 = this.call(var1, var2, null, var3);
         if (!(var7 instanceof Scriptable)) {
            throw new IllegalStateException("Bad implementation of call as constructor, name=" + this.getFunctionName() + " in " + this.getClass().getName());
         }

         var4 = (Scriptable)var7;
         if (var4.getPrototype() == null) {
            Scriptable var6 = this.getClassPrototype();
            if (var4 != var6) {
               var4.setPrototype(var6);
            }
         }

         if (var4.getParentScope() == null) {
            Scriptable var8 = this.getParentScope();
            if (var4 != var8) {
               var4.setParentScope(var8);
            }
         }
      }

      return var4;
   }

   public Scriptable createObject(Context var1, Scriptable var2) {
      NativeObject var3 = new NativeObject();
      var3.setPrototype(this.getClassPrototype());
      var3.setParentScope(this.getParentScope());
      return var3;
   }

   String decompile(int var1, int var2) {
      StringBuilder var3 = new StringBuilder();
      boolean var4 = 0 != (var2 & 1);
      if (!var4) {
         var3.append("function ");
         var3.append(this.getFunctionName());
         var3.append("() {\n\t");
      }

      var3.append("[native code, arity=");
      var3.append(this.getArity());
      var3.append("]\n");
      if (!var4) {
         var3.append("}\n");
      }

      return var3.toString();
   }

   public int getArity() {
      return 0;
   }

   public int getLength() {
      return 0;
   }

   public String getFunctionName() {
      return "";
   }

   public void setStandardPropertyAttributes(int var1) {
      this.namePropertyAttributes = var1;
      this.lengthPropertyAttributes = var1;
      this.arityPropertyAttributes = var1;
   }

   public void setPrototypePropertyAttributes(int var1) {
      this.prototypePropertyAttributes = var1;
   }

   protected boolean hasPrototypeProperty() {
      return this.prototypeProperty != null || this instanceof NativeFunction;
   }

   protected Object getPrototypeProperty() {
      Object var1 = this.prototypeProperty;
      if (var1 == null) {
         if (this instanceof NativeFunction) {
            var1 = this.setupDefaultPrototype();
         } else {
            var1 = Undefined.instance;
         }
      } else if (var1 == UniqueTag.NULL_VALUE) {
         var1 = null;
      }

      return var1;
   }

   protected void setPrototypeProperty(Object var1) {
      this.prototypeProperty = var1;
   }

   protected synchronized Object setupDefaultPrototype() {
      if (this.prototypeProperty != null) {
         return this.prototypeProperty;
      }

      NativeObject var1 = new NativeObject();
      var1.setParentScope(this.getParentScope());
      this.prototypeProperty = var1;
      Scriptable var2 = getObjectPrototype(this);
      if (var2 != var1) {
         var1.setPrototype(var2);
      }

      var1.defineProperty("constructor", this, 2);
      return var1;
   }

   private Object getArguments() {
      Object var1 = this.defaultHas("arguments") ? this.defaultGet("arguments") : this.argumentsObj;
      if (var1 != NOT_FOUND) {
         return var1;
      }

      Context var2 = Context.getContext();
      NativeCall var3 = ScriptRuntime.findFunctionActivation(var2, this);
      return var3 == null ? null : var3.get("arguments", var3);
   }

   private Object jsConstructor(Context var1, Scriptable var2, Object[] var3) {
      int var4 = var3.length;
      StringBuilder var5 = new StringBuilder();
      var5.append("function ");
      if (this.isGeneratorFunction()) {
         var5.append("* ");
      }

      if (var1.getLanguageVersion() != 120) {
         var5.append("anonymous");
      }

      var5.append('(');

      for (int var6 = 0; var6 < var4 - 1; var6++) {
         if (var6 > 0) {
            var5.append(',');
         }

         var5.append(ScriptRuntime.toString(var3[var6]));
      }

      var5.append(") {");
      if (var4 != 0) {
         String var13 = ScriptRuntime.toString(var3[var4 - 1]);
         var5.append(var13);
      }

      var5.append("\n}");
      String var14 = var5.toString();
      int[] var7 = new int[1];
      String var8 = Context.getSourcePositionFromStack(var7);
      if (var8 == null) {
         var8 = "<eval'ed string>";
         var7[0] = 1;
      }

      String var9 = ScriptRuntime.makeUrlForGeneratedScript(false, var8, var7[0]);
      Scriptable var10 = ScriptableObject.getTopLevelScope(var2);
      ErrorReporter var11 = DefaultErrorReporter.forEval(var1.getErrorReporter());
      Evaluator var12 = Context.createInterpreter();
      if (var12 == null) {
         throw new JavaScriptException("Interpreter not present", var8, var7[0]);
      } else {
         return var1.compileFunction(var10, var14, var12, var11, var9, 1, null);
      }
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
         case "toSource":
            var2 = 3;
            break;
         case "apply":
            var2 = 4;
            break;
         case "call":
            var2 = 5;
            break;
         case "bind":
            var2 = 6;
            break;
         default:
            var2 = 0;
      }

      return var2;
   }
}
