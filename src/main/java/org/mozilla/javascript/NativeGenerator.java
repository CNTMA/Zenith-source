package org.mozilla.javascript;

public final class NativeGenerator extends IdScriptableObject {
   private static final long serialVersionUID = 1645892441041347273L;
   private static final Object GENERATOR_TAG = "Generator";
   public static final int GENERATOR_SEND = 0;
   public static final int GENERATOR_THROW = 1;
   public static final int GENERATOR_CLOSE = 2;
   private static final int Id_close = 1;
   private static final int Id_next = 2;
   private static final int Id_send = 3;
   private static final int Id_throw = 4;
   private static final int Id___iterator__ = 5;
   private static final int MAX_PROTOTYPE_ID = 5;
   private NativeFunction function;
   private Object savedState;
   private String lineSource;
   private int lineNumber;
   private boolean firstTime = true;
   private boolean locked;

   static NativeGenerator init(ScriptableObject var0, boolean var1) {
      NativeGenerator var2 = new NativeGenerator();
      if (var0 != null) {
         var2.setParentScope(var0);
         var2.setPrototype(getObjectPrototype(var0));
      }

      var2.activatePrototypeMap(5);
      if (var1) {
         var2.sealObject();
      }

      if (var0 != null) {
         var0.associateValue(GENERATOR_TAG, var2);
      }

      return var2;
   }

   private NativeGenerator() {
   }

   public NativeGenerator(Scriptable var1, NativeFunction var2, Object var3) {
      this.function = var2;
      this.savedState = var3;
      Scriptable var4 = ScriptableObject.getTopLevelScope(var1);
      this.setParentScope(var4);
      NativeGenerator var5 = (NativeGenerator)ScriptableObject.getTopScopeValue(var4, GENERATOR_TAG);
      this.setPrototype(var5);
   }

   @Override
   public String getClassName() {
      return "Generator";
   }

   @Override
   protected void initPrototypeId(int var1) {
      String var2;
      byte var3;
      switch (var1) {
         case 1:
            var3 = 1;
            var2 = "close";
            break;
         case 2:
            var3 = 1;
            var2 = "next";
            break;
         case 3:
            var3 = 0;
            var2 = "send";
            break;
         case 4:
            var3 = 0;
            var2 = "throw";
            break;
         case 5:
            var3 = 1;
            var2 = "__iterator__";
            break;
         default:
            throw new IllegalArgumentException(String.valueOf(var1));
      }

      this.initPrototypeMethod(GENERATOR_TAG, var1, var2, var3);
   }

   @Override
   public Object execIdCall(IdFunctionObject var1, Context var2, Scriptable var3, Scriptable var4, Object[] var5) {
      if (!var1.hasTag(GENERATOR_TAG)) {
         return super.execIdCall(var1, var2, var3, var4, var5);
      }

      int var6 = var1.methodId();
      NativeGenerator var7 = ensureType(var4, NativeGenerator.class, var1);
      switch (var6) {
         case 1:
            return var7.resume(var2, var3, 2, new NativeGenerator.GeneratorClosedException());
         case 2:
            var7.firstTime = false;
            return var7.resume(var2, var3, 0, Undefined.instance);
         case 3:
            Object var8 = var5.length > 0 ? var5[0] : Undefined.instance;
            if (var7.firstTime && !var8.equals(Undefined.instance)) {
               throw ScriptRuntime.typeErrorById("msg.send.newborn");
            }

            return var7.resume(var2, var3, 0, var8);
         case 4:
            return var7.resume(var2, var3, 1, var5.length > 0 ? var5[0] : Undefined.instance);
         case 5:
            return var4;
         default:
            throw new IllegalArgumentException(String.valueOf(var6));
      }
   }

   private Object resume(Context var1, Scriptable var2, int var3, Object var4) {
      if (this.savedState == null) {
         if (var3 == 2) {
            return Undefined.instance;
         }

         Object var5;
         if (var3 == 1) {
            var5 = var4;
         } else {
            var5 = NativeIterator.getStopIterationObject(var2);
         }

         throw new JavaScriptException(var5, this.lineSource, this.lineNumber);
      } else {
         try {
            synchronized (this) {
               if (this.locked) {
                  throw ScriptRuntime.typeErrorById("msg.already.exec.gen");
               }

               this.locked = true;
            }

            return this.function.resumeGenerator(var1, var2, var3, this.savedState, var4);
         } catch (NativeGenerator.GeneratorClosedException var21) {
            return Undefined.instance;
         } catch (RhinoException var22) {
            this.lineNumber = var22.lineNumber();
            this.lineSource = var22.lineSource();
            this.savedState = null;
            throw var22;
         } finally {
            synchronized (this) {
               this.locked = false;
            }

            if (var3 == 2) {
               this.savedState = null;
            }
         }
      }
   }

   @Override
   protected int findPrototypeId(String var1) {
      byte var2;
      switch (var1) {
         case "close":
            var2 = 1;
            break;
         case "next":
            var2 = 2;
            break;
         case "send":
            var2 = 3;
            break;
         case "throw":
            var2 = 4;
            break;
         case "__iterator__":
            var2 = 5;
            break;
         default:
            var2 = 0;
      }

      return var2;
   }

   public static class GeneratorClosedException extends RuntimeException {
      private static final long serialVersionUID = 2561315658662379681L;
   }
}
