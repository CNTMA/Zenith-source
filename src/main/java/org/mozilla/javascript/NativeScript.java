package org.mozilla.javascript;

class NativeScript extends BaseFunction {
   private static final long serialVersionUID = -6795101161980121700L;
   private static final Object SCRIPT_TAG = "Script";
   private static final int Id_constructor = 1;
   private static final int Id_toString = 2;
   private static final int Id_compile = 3;
   private static final int Id_exec = 4;
   private static final int MAX_PROTOTYPE_ID = 4;
   private Script script;

   static void init(Context var0, Scriptable var1, boolean var2) {
      NativeScript var3 = new NativeScript(null);
      var3.exportAsJSClass(4, var1, var2);
   }

   @Deprecated
   static void init(Scriptable var0, boolean var1) {
      init(Context.getContext(), var0, var1);
   }

   private NativeScript(Script var1) {
      this.script = var1;
   }

   @Override
   public String getClassName() {
      return "Script";
   }

   @Override
   public Object call(Context var1, Scriptable var2, Scriptable var3, Object[] var4) {
      return this.script != null ? this.script.exec(var1, var2) : Undefined.instance;
   }

   @Override
   public Scriptable construct(Context var1, Scriptable var2, Object[] var3) {
      throw Context.reportRuntimeErrorById("msg.script.is.not.constructor");
   }

   @Override
   public int getLength() {
      return 0;
   }

   @Override
   public int getArity() {
      return 0;
   }

   @Override
   String decompile(int var1, int var2) {
      return this.script instanceof NativeFunction ? ((NativeFunction)this.script).decompile(var1, var2) : super.decompile(var1, var2);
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
            var2 = "compile";
            break;
         case 4:
            var3 = 0;
            var2 = "exec";
            break;
         default:
            throw new IllegalArgumentException(String.valueOf(var1));
      }

      this.initPrototypeMethod(SCRIPT_TAG, var1, var2, var3);
   }

   @Override
   public Object execIdCall(IdFunctionObject var1, Context var2, Scriptable var3, Scriptable var4, Object[] var5) {
      if (!var1.hasTag(SCRIPT_TAG)) {
         return super.execIdCall(var1, var2, var3, var4, var5);
      }

      int var6 = var1.methodId();
      switch (var6) {
         case 1:
            String var11 = var5.length == 0 ? "" : ScriptRuntime.toString(var5[0]);
            Script var13 = compile(var2, var11);
            NativeScript var9 = new NativeScript(var13);
            ScriptRuntime.setObjectProtoAndParent(var9, var3);
            return var9;
         case 2:
            NativeScript var10 = realThis(var4, var1);
            Script var12 = var10.script;
            if (var12 == null) {
               return "";
            }

            return var2.decompileScript(var12, 0);
         case 3:
            NativeScript var7 = realThis(var4, var1);
            String var8 = ScriptRuntime.toString(var5, 0);
            var7.script = compile(var2, var8);
            return var7;
         case 4:
            throw Context.reportRuntimeErrorById("msg.cant.call.indirect", "exec");
         default:
            throw new IllegalArgumentException(String.valueOf(var6));
      }
   }

   private static NativeScript realThis(Scriptable var0, IdFunctionObject var1) {
      return ensureType(var0, NativeScript.class, var1);
   }

   private static Script compile(Context var0, String var1) {
      int[] var2 = new int[]{0};
      String var3 = Context.getSourcePositionFromStack(var2);
      if (var3 == null) {
         var3 = "<Script object>";
         var2[0] = 1;
      }

      ErrorReporter var4 = DefaultErrorReporter.forEval(var0.getErrorReporter());
      return var0.compileString(var1, null, var4, var3, var2[0], null);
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
         case "compile":
            var2 = 3;
            break;
         case "exec":
            var2 = 4;
            break;
         default:
            var2 = 0;
      }

      return var2;
   }
}
