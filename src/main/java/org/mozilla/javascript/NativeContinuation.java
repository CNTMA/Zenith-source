package org.mozilla.javascript;

import java.util.Objects;

public final class NativeContinuation extends IdScriptableObject implements Function {
   private static final long serialVersionUID = 1794167133757605367L;
   private static final Object FTAG = "Continuation";
   private Object implementation;
   private static final int Id_constructor = 1;
   private static final int MAX_PROTOTYPE_ID = 1;

   public static void init(Context var0, Scriptable var1, boolean var2) {
      NativeContinuation var3 = new NativeContinuation();
      var3.exportAsJSClass(1, var1, var2);
   }

   public Object getImplementation() {
      return this.implementation;
   }

   public void initImplementation(Object var1) {
      this.implementation = var1;
   }

   @Override
   public String getClassName() {
      return "Continuation";
   }

   @Override
   public Scriptable construct(Context var1, Scriptable var2, Object[] var3) {
      throw Context.reportRuntimeError("Direct call is not supported");
   }

   @Override
   public Object call(Context var1, Scriptable var2, Scriptable var3, Object[] var4) {
      return Interpreter.restartContinuation(this, var1, var2, var4);
   }

   public static boolean isContinuationConstructor(IdFunctionObject var0) {
      return var0.hasTag(FTAG) && var0.methodId() == 1;
   }

   public static boolean equalImplementations(NativeContinuation var0, NativeContinuation var1) {
      return Objects.equals(var0.implementation, var1.implementation);
   }

   @Override
   protected void initPrototypeId(int var1) {
      switch (var1) {
         case 1:
            byte var3 = 0;
            String var2 = "constructor";
            this.initPrototypeMethod(FTAG, var1, var2, var3);
            return;
         default:
            throw new IllegalArgumentException(String.valueOf(var1));
      }
   }

   @Override
   public Object execIdCall(IdFunctionObject var1, Context var2, Scriptable var3, Scriptable var4, Object[] var5) {
      if (!var1.hasTag(FTAG)) {
         return super.execIdCall(var1, var2, var3, var4, var5);
      }

      int var6 = var1.methodId();
      switch (var6) {
         case 1:
            throw Context.reportRuntimeError("Direct call is not supported");
         default:
            throw new IllegalArgumentException(String.valueOf(var6));
      }
   }

   @Override
   protected int findPrototypeId(String var1) {
      byte var2;
      switch (var1) {
         case "constructor":
            var2 = 1;
            break;
         default:
            var2 = 0;
      }

      return var2;
   }
}
