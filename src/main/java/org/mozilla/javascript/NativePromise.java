package org.mozilla.javascript;

import java.util.ArrayList;

public class NativePromise extends ScriptableObject {
   private NativePromise.State state = NativePromise.State.PENDING;
   private Object result = null;
   private boolean handled = false;
   private ArrayList<NativePromise.Reaction> fulfillReactions = new ArrayList<>();
   private ArrayList<NativePromise.Reaction> rejectReactions = new ArrayList<>();

   public static void init(Context var0, Scriptable var1, boolean var2) {
      LambdaConstructor var3 = new LambdaConstructor(var1, "Promise", 1, 2, NativePromise::constructor);
      var3.setPrototypePropertyAttributes(7);
      var3.defineConstructorMethod(var1, "resolve", 1, NativePromise::resolve, 2, 3);
      var3.defineConstructorMethod(var1, "reject", 1, NativePromise::reject, 2, 3);
      var3.defineConstructorMethod(var1, "all", 1, NativePromise::all, 2, 3);
      var3.defineConstructorMethod(var1, "allSettled", 1, NativePromise::allSettled, 2, 3);
      var3.defineConstructorMethod(var1, "race", 1, NativePromise::race, 2, 3);
      ScriptRuntimeES6.addSymbolSpecies(var0, var1, var3);
      var3.definePrototypeMethod(var1, "then", 2, (var1x, var2x, var3x, var4) -> {
         NativePromise var5 = LambdaConstructor.convertThisObject(var3x, NativePromise.class);
         return var5.then(var1x, var2x, var3, var4);
      }, 2, 3);
      var3.definePrototypeMethod(var1, "catch", 1, NativePromise::doCatch, 2, 3);
      var3.definePrototypeMethod(var1, "finally", 1, (var1x, var2x, var3x, var4) -> doFinally(var1x, var2x, var3x, var3, var4), 2, 3);
      var3.definePrototypeProperty(SymbolKey.TO_STRING_TAG, "Promise", 3);
      ScriptableObject.defineProperty(var1, "Promise", var3, 2);
      if (var2) {
         var3.sealObject();
      }
   }

   private static Scriptable constructor(Context var0, Scriptable var1, Object[] var2) {
      if (var2.length >= 1 && var2[0] instanceof Callable) {
         Callable var3 = (Callable)var2[0];
         NativePromise var4 = new NativePromise();
         NativePromise.ResolvingFunctions var5 = new NativePromise.ResolvingFunctions(var1, var4);
         Scriptable var6 = Undefined.SCRIPTABLE_UNDEFINED;
         if (!var0.isStrictMode()) {
            Scriptable var7 = var0.topCallScope;
            if (var7 != null) {
               var6 = var7;
            }
         }

         try {
            var3.call(var0, var1, var6, new Object[]{var5.resolve, var5.reject});
         } catch (RhinoException var8) {
            var5.reject.call(var0, var1, var6, new Object[]{getErrorObject(var0, var1, var8)});
         }

         return var4;
      } else {
         throw ScriptRuntime.typeErrorById("msg.function.expected");
      }
   }

   @Override
   public String getClassName() {
      return "Promise";
   }

   Object getResult() {
      return this.result;
   }

   private static Object resolve(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      if (!ScriptRuntime.isObject(var2)) {
         throw ScriptRuntime.typeErrorById("msg.arg.not.object", ScriptRuntime.typeof(var2));
      }

      Object var4 = var3.length > 0 ? var3[0] : Undefined.instance;
      return resolveInternal(var0, var1, var2, var4);
   }

   private static Object resolveInternal(Context var0, Scriptable var1, Object var2, Object var3) {
      if (var3 instanceof NativePromise) {
         Object var4 = ScriptRuntime.getObjectProp(var3, "constructor", var0, var1);
         if (var4 == var2) {
            return var3;
         }
      }

      NativePromise.Capability var5 = new NativePromise.Capability(var0, var1, var2);
      var5.resolve.call(var0, var1, Undefined.SCRIPTABLE_UNDEFINED, new Object[]{var3});
      return var5.promise;
   }

   private static Object reject(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      if (!ScriptRuntime.isObject(var2)) {
         throw ScriptRuntime.typeErrorById("msg.arg.not.object", ScriptRuntime.typeof(var2));
      }

      Object var4 = var3.length > 0 ? var3[0] : Undefined.instance;
      NativePromise.Capability var5 = new NativePromise.Capability(var0, var1, var2);
      var5.reject.call(var0, var1, Undefined.SCRIPTABLE_UNDEFINED, new Object[]{var4});
      return var5.promise;
   }

   private static Object doAll(Context var0, Scriptable var1, Scriptable var2, Object[] var3, boolean var4) {
      NativePromise.Capability var5 = new NativePromise.Capability(var0, var1, var2);
      Object var6 = var3.length > 0 ? var3[0] : Undefined.instance;

      IteratorLikeIterable var7;
      try {
         Object var8 = ScriptRuntime.callIterator(var6, var0, var1);
         var7 = new IteratorLikeIterable(var0, var1, var8);
      } catch (RhinoException var15) {
         var5.reject.call(var0, var1, Undefined.SCRIPTABLE_UNDEFINED, new Object[]{getErrorObject(var0, var1, var15)});
         return var5.promise;
      }

      IteratorLikeIterable.Itr var18 = var7.iterator();

      try {
         NativePromise.PromiseAllResolver var9 = new NativePromise.PromiseAllResolver(var18, var2, var5, var4);

         try {
            return var9.resolve(var0, var1);
         } finally {
            if (!var18.isDone()) {
               var7.close();
            }
         }
      } catch (RhinoException var17) {
         var5.reject.call(var0, var1, Undefined.SCRIPTABLE_UNDEFINED, new Object[]{getErrorObject(var0, var1, var17)});
         return var5.promise;
      }
   }

   private static Object all(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      return doAll(var0, var1, var2, var3, true);
   }

   private static Object allSettled(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      return doAll(var0, var1, var2, var3, false);
   }

   private static Object race(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      NativePromise.Capability var4 = new NativePromise.Capability(var0, var1, var2);
      Object var5 = var3.length > 0 ? var3[0] : Undefined.instance;

      IteratorLikeIterable var6;
      try {
         Object var7 = ScriptRuntime.callIterator(var5, var0, var1);
         var6 = new IteratorLikeIterable(var0, var1, var7);
      } catch (RhinoException var13) {
         var4.reject.call(var0, var1, Undefined.SCRIPTABLE_UNDEFINED, new Object[]{getErrorObject(var0, var1, var13)});
         return var4.promise;
      }

      IteratorLikeIterable.Itr var16 = var6.iterator();

      try {
         try {
            return performRace(var0, var1, var16, var2, var4);
         } finally {
            if (!var16.isDone()) {
               var6.close();
            }
         }
      } catch (RhinoException var15) {
         var4.reject.call(var0, var1, Undefined.SCRIPTABLE_UNDEFINED, new Object[]{getErrorObject(var0, var1, var15)});
         return var4.promise;
      }
   }

   private static Object performRace(Context var0, Scriptable var1, IteratorLikeIterable.Itr var2, Scriptable var3, NativePromise.Capability var4) {
      Callable var5 = ScriptRuntime.getPropFunctionAndThis(var3, "resolve", var0, var1);
      Scriptable var6 = ScriptRuntime.lastStoredScriptable(var0);

      while (true) {
         Object var8 = Undefined.instance;
         boolean var9 = false;

         boolean var7;
         try {
            var7 = var2.hasNext();
            if (var7) {
               var8 = var2.next();
            }

            var9 = true;
         } finally {
            if (!var9) {
               var2.setDone(true);
            }
         }

         if (!var7) {
            return var4.promise;
         }

         Object var10 = var5.call(var0, var1, var6, new Object[]{var8});
         Callable var11 = ScriptRuntime.getPropFunctionAndThis(var10, "then", var0, var1);
         var11.call(var0, var1, ScriptRuntime.lastStoredScriptable(var0), new Object[]{var4.resolve, var4.reject});
      }
   }

   private Object then(Context var1, Scriptable var2, LambdaConstructor var3, Object[] var4) {
      Constructable var5 = AbstractEcmaObjectOperations.speciesConstructor(var1, this, var3);
      NativePromise.Capability var6 = new NativePromise.Capability(var1, var2, var5);
      Callable var7 = null;
      if (var4.length >= 1 && var4[0] instanceof Callable) {
         var7 = (Callable)var4[0];
      }

      Callable var8 = null;
      if (var4.length >= 2 && var4[1] instanceof Callable) {
         var8 = (Callable)var4[1];
      }

      NativePromise.Reaction var9 = new NativePromise.Reaction(var6, NativePromise.ReactionType.FULFILL, var7);
      NativePromise.Reaction var10 = new NativePromise.Reaction(var6, NativePromise.ReactionType.REJECT, var8);
      if (this.state == NativePromise.State.PENDING) {
         this.fulfillReactions.add(var9);
         this.rejectReactions.add(var10);
      } else if (this.state == NativePromise.State.FULFILLED) {
         var1.enqueueMicrotask(() -> var9.invoke(var1, var2, this.result));
      } else {
         assert this.state == NativePromise.State.REJECTED;
         this.markHandled(var1);
         var1.enqueueMicrotask(() -> var10.invoke(var1, var2, this.result));
      }

      return var6.promise;
   }

   private void markHandled(Context var1) {
      if (!this.handled) {
         var1.getUnhandledPromiseTracker().promiseHandled(this);
         this.handled = true;
      }
   }

   private static Object doCatch(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      Object var4 = var3.length > 0 ? var3[0] : Undefined.instance;
      Scriptable var5 = ScriptRuntime.toObject(var0, var1, var2);
      Callable var6 = ScriptRuntime.getPropFunctionAndThis(var5, "then", var0, var1);
      return var6.call(var0, var1, ScriptRuntime.lastStoredScriptable(var0), new Object[]{Undefined.instance, var4});
   }

   private static Object doFinally(Context var0, Scriptable var1, Scriptable var2, LambdaConstructor var3, Object[] var4) {
      if (!ScriptRuntime.isObject(var2)) {
         throw ScriptRuntime.typeErrorById("msg.arg.not.object", ScriptRuntime.typeof(var2));
      }

      Object var5 = var4.length > 0 ? var4[0] : Undefined.SCRIPTABLE_UNDEFINED;
      Object var6 = var5;
      Object var7 = var5;
      Constructable var8 = AbstractEcmaObjectOperations.speciesConstructor(var0, var2, var3);
      if (var5 instanceof Callable) {
         Callable var9 = (Callable)var6;
         var6 = makeThenFinally(var1, var8, var9);
         var7 = makeCatchFinally(var1, var8, var9);
      }

      Callable var11 = ScriptRuntime.getPropFunctionAndThis(var2, "then", var0, var1);
      Scriptable var10 = ScriptRuntime.lastStoredScriptable(var0);
      return var11.call(var0, var1, var10, new Object[]{var6, var7});
   }

   private static Callable makeThenFinally(Scriptable var0, Object var1, Callable var2) {
      return new LambdaFunction(var0, 1, (var3, var4, var5, var6) -> {
         Object var7 = var6.length > 0 ? var6[0] : Undefined.instance;
         LambdaFunction var8 = new LambdaFunction(var0, 0, (var1xx, var2xx, var3x, var4x) -> var7);
         Object var9 = var2.call(var3, var4, Undefined.SCRIPTABLE_UNDEFINED, ScriptRuntime.emptyArgs);
         Object var10 = resolveInternal(var3, var0, var1, var9);
         Callable var11 = ScriptRuntime.getPropFunctionAndThis(var10, "then", var3, var0);
         return var11.call(var3, var0, ScriptRuntime.lastStoredScriptable(var3), new Object[]{var8});
      });
   }

   private static Callable makeCatchFinally(Scriptable var0, Object var1, Callable var2) {
      return new LambdaFunction(var0, 1, (var3, var4, var5, var6) -> {
         Object var7 = var6.length > 0 ? var6[0] : Undefined.instance;
         LambdaFunction var8 = new LambdaFunction(var0, 0, (var1xx, var2xx, var3x, var4x) -> {
            throw new JavaScriptException(var7, null, 0);
         });
         Object var9 = var2.call(var3, var4, Undefined.SCRIPTABLE_UNDEFINED, ScriptRuntime.emptyArgs);
         Object var10 = resolveInternal(var3, var0, var1, var9);
         Callable var11 = ScriptRuntime.getPropFunctionAndThis(var10, "then", var3, var0);
         return var11.call(var3, var0, ScriptRuntime.lastStoredScriptable(var3), new Object[]{var8});
      });
   }

   private Object fulfillPromise(Context var1, Scriptable var2, Object var3) {
      assert this.state == NativePromise.State.PENDING;
      this.result = var3;
      ArrayList var4 = this.fulfillReactions;
      this.fulfillReactions = new ArrayList<>();
      if (!this.rejectReactions.isEmpty()) {
         this.rejectReactions = new ArrayList<>();
      }

      this.state = NativePromise.State.FULFILLED;

      for (NativePromise.Reaction var6 : var4) {
         var1.enqueueMicrotask(() -> var6.invoke(var1, var2, var3));
      }

      return Undefined.instance;
   }

   private Object rejectPromise(Context var1, Scriptable var2, Object var3) {
      assert this.state == NativePromise.State.PENDING;
      this.result = var3;
      ArrayList var4 = this.rejectReactions;
      this.rejectReactions = new ArrayList<>();
      if (!this.fulfillReactions.isEmpty()) {
         this.fulfillReactions = new ArrayList<>();
      }

      this.state = NativePromise.State.REJECTED;
      var1.getUnhandledPromiseTracker().promiseRejected(this);

      for (NativePromise.Reaction var6 : var4) {
         var1.enqueueMicrotask(() -> var6.invoke(var1, var2, var3));
      }

      if (!var4.isEmpty()) {
         this.markHandled(var1);
      }

      return Undefined.instance;
   }

   private void callThenable(Context var1, Scriptable var2, Object var3, Callable var4) {
      NativePromise.ResolvingFunctions var5 = new NativePromise.ResolvingFunctions(var2, this);
      Scriptable var6 = var3 instanceof Scriptable ? (Scriptable)var3 : Undefined.SCRIPTABLE_UNDEFINED;

      try {
         var4.call(var1, var2, var6, new Object[]{var5.resolve, var5.reject});
      } catch (RhinoException var8) {
         var5.reject.call(var1, var2, Undefined.SCRIPTABLE_UNDEFINED, new Object[]{getErrorObject(var1, var2, var8)});
      }
   }

   private static Object getErrorObject(Context var0, Scriptable var1, RhinoException var2) {
      if (var2 instanceof JavaScriptException) {
         return ((JavaScriptException)var2).getValue();
      }

      TopLevel.NativeErrors var3 = TopLevel.NativeErrors.Error;
      if (var2 instanceof EcmaError) {
         EcmaError var4 = (EcmaError)var2;
         switch (var4.getName()) {
            case "EvalError":
               var3 = TopLevel.NativeErrors.EvalError;
               break;
            case "RangeError":
               var3 = TopLevel.NativeErrors.RangeError;
               break;
            case "ReferenceError":
               var3 = TopLevel.NativeErrors.ReferenceError;
               break;
            case "SyntaxError":
               var3 = TopLevel.NativeErrors.SyntaxError;
               break;
            case "TypeError":
               var3 = TopLevel.NativeErrors.TypeError;
               break;
            case "URIError":
               var3 = TopLevel.NativeErrors.URIError;
               break;
            case "InternalError":
               var3 = TopLevel.NativeErrors.InternalError;
               break;
            case "JavaException":
               var3 = TopLevel.NativeErrors.JavaException;
         }
      }

      return ScriptRuntime.newNativeError(var0, var1, var3, new Object[]{var2.getMessage()});
   }

   private static class Capability {
      Object promise;
      private Object rawResolve = Undefined.instance;
      Callable resolve;
      private Object rawReject = Undefined.instance;
      Callable reject;

      Capability(Context var1, Scriptable var2, Object var3) {
         if (!(var3 instanceof Constructable)) {
            throw ScriptRuntime.typeErrorById("msg.constructor.expected");
         }

         Constructable var4 = (Constructable)var3;
         LambdaFunction var5 = new LambdaFunction(var2, 2, (var1x, var2x, var3x, var4x) -> this.executor(var4x));
         this.promise = var4.construct(var1, var2, new Object[]{var5});
         if (!(this.rawResolve instanceof Callable)) {
            throw ScriptRuntime.typeErrorById("msg.function.expected");
         }

         this.resolve = (Callable)this.rawResolve;
         if (!(this.rawReject instanceof Callable)) {
            throw ScriptRuntime.typeErrorById("msg.function.expected");
         }

         this.reject = (Callable)this.rawReject;
      }

      private Object executor(Object[] var1) {
         if (Undefined.isUndefined(this.rawResolve) && Undefined.isUndefined(this.rawReject)) {
            if (var1.length > 0) {
               this.rawResolve = var1[0];
            }

            if (var1.length > 1) {
               this.rawReject = var1[1];
            }

            return Undefined.instance;
         } else {
            throw ScriptRuntime.typeErrorById("msg.promise.capability.state");
         }
      }
   }

   private static class PromiseAllResolver {
      private static final int MAX_PROMISES = 2097152;
      final ArrayList<Object> values = new ArrayList<>();
      int remainingElements = 1;
      IteratorLikeIterable.Itr iterator;
      Scriptable thisObj;
      NativePromise.Capability capability;
      boolean failFast;

      PromiseAllResolver(IteratorLikeIterable.Itr var1, Scriptable var2, NativePromise.Capability var3, boolean var4) {
         this.iterator = var1;
         this.thisObj = var2;
         this.capability = var3;
         this.failFast = var4;
      }

      Object resolve(Context var1, Scriptable var2) {
         int var3 = 0;
         Callable var4 = ScriptRuntime.getPropFunctionAndThis(this.thisObj, "resolve", var1, var2);
         Scriptable var5 = ScriptRuntime.lastStoredScriptable(var1);

         while (var3 != 2097152) {
            Object var7 = Undefined.instance;
            boolean var8 = false;

            boolean var6;
            try {
               var6 = this.iterator.hasNext();
               if (var6) {
                  var7 = this.iterator.next();
               }

               var8 = true;
            } finally {
               if (!var8) {
                  this.iterator.setDone(true);
               }
            }

            if (!var6) {
               if (--this.remainingElements == 0) {
                  this.finalResolution(var1, var2);
               }

               return this.capability.promise;
            }

            this.values.add(Undefined.instance);
            Object var9 = var4.call(var1, var2, var5, new Object[]{var7});
            NativePromise.PromiseElementResolver var10 = new NativePromise.PromiseElementResolver(var3);
            LambdaFunction var11 = new LambdaFunction(var2, 1, (var2x, var3x, var4x, var5x) -> {
               Object var6x = var5x.length > 0 ? var5x[0] : Undefined.instance;
               if (!this.failFast) {
                  Scriptable var7x = var2x.newObject(var3x);
                  var7x.put("status", var7x, "fulfilled");
                  var7x.put("value", var7x, var6x);
                  var6x = var7x;
               }

               return var10.resolve(var2x, var3x, var6x, this);
            });
            Callable var12 = this.capability.reject;
            if (!this.failFast) {
               LambdaFunction var13 = new LambdaFunction(var2, 1, (var2x, var3x, var4x, var5x) -> {
                  Scriptable var6x = var2x.newObject(var3x);
                  var6x.put("status", var6x, " rejected");
                  var6x.put("reason", var6x, var5x.length > 0 ? var5x[0] : Undefined.instance);
                  return var10.resolve(var2x, var3x, var6x, this);
               });
               var13.setStandardPropertyAttributes(3);
               var12 = var13;
            }

            this.remainingElements++;
            Callable var16 = ScriptRuntime.getPropFunctionAndThis(var9, "then", var1, var2);
            var16.call(var1, var2, ScriptRuntime.lastStoredScriptable(var1), new Object[]{var11, var12});
            var3++;
         }

         throw ScriptRuntime.rangeErrorById("msg.promise.all.toobig");
      }

      void finalResolution(Context var1, Scriptable var2) {
         Scriptable var3 = var1.newArray(var2, this.values.toArray());
         this.capability.resolve.call(var1, var2, Undefined.SCRIPTABLE_UNDEFINED, new Object[]{var3});
      }
   }

   private static class PromiseElementResolver {
      private boolean alreadyCalled = false;
      private final int index;

      PromiseElementResolver(int var1) {
         this.index = var1;
      }

      Object resolve(Context var1, Scriptable var2, Object var3, NativePromise.PromiseAllResolver var4) {
         if (this.alreadyCalled) {
            return Undefined.instance;
         }

         this.alreadyCalled = true;
         var4.values.set(this.index, var3);
         if (--var4.remainingElements == 0) {
            var4.finalResolution(var1, var2);
         }

         return Undefined.instance;
      }
   }

   private static class Reaction {
      NativePromise.Capability capability;
      NativePromise.ReactionType reaction = NativePromise.ReactionType.REJECT;
      Callable handler;

      Reaction(NativePromise.Capability var1, NativePromise.ReactionType var2, Callable var3) {
         this.capability = var1;
         this.reaction = var2;
         this.handler = var3;
      }

      void invoke(Context var1, Scriptable var2, Object var3) {
         try {
            Object var4 = null;
            if (this.handler == null) {
               switch (this.reaction) {
                  case FULFILL:
                     var4 = var3;
                     break;
                  case REJECT:
                     this.capability.reject.call(var1, var2, Undefined.SCRIPTABLE_UNDEFINED, new Object[]{var3});
                     return;
               }
            } else {
               var4 = this.handler.call(var1, var2, Undefined.SCRIPTABLE_UNDEFINED, new Object[]{var3});
            }

            this.capability.resolve.call(var1, var2, Undefined.SCRIPTABLE_UNDEFINED, new Object[]{var4});
         } catch (RhinoException var5) {
            this.capability.reject.call(var1, var2, Undefined.SCRIPTABLE_UNDEFINED, new Object[]{NativePromise.getErrorObject(var1, var2, var5)});
         }
      }
   }

   enum ReactionType {
      FULFILL,
      REJECT;
   }

   private static class ResolvingFunctions {
      private boolean alreadyResolved = false;
      LambdaFunction resolve;
      LambdaFunction reject;

      ResolvingFunctions(Scriptable var1, NativePromise var2) {
         this.resolve = new LambdaFunction(
            var1, 1, (var2x, var3, var4, var5) -> this.resolve(var2x, var3, var2, var5.length > 0 ? var5[0] : Undefined.instance)
         );
         this.reject = new LambdaFunction(var1, 1, (var2x, var3, var4, var5) -> this.reject(var2x, var3, var2, var5.length > 0 ? var5[0] : Undefined.instance));
      }

      private Object reject(Context var1, Scriptable var2, NativePromise var3, Object var4) {
         if (this.alreadyResolved) {
            return Undefined.instance;
         }

         this.alreadyResolved = true;
         return var3.rejectPromise(var1, var2, var4);
      }

      private Object resolve(Context var1, Scriptable var2, NativePromise var3, Object var4) {
         if (this.alreadyResolved) {
            return Undefined.instance;
         }

         this.alreadyResolved = true;
         if (var4 == var3) {
            Scriptable var7 = ScriptRuntime.newNativeError(var1, var2, TopLevel.NativeErrors.TypeError, new Object[]{"No promise self-resolution"});
            return var3.rejectPromise(var1, var2, var7);
         }

         if (!ScriptRuntime.isObject(var4)) {
            return var3.fulfillPromise(var1, var2, var4);
         }

         Scriptable var5 = ScriptableObject.ensureScriptable(var4);
         Object var6 = ScriptableObject.getProperty(var5, "then");
         if (!(var6 instanceof Callable)) {
            return var3.fulfillPromise(var1, var2, var4);
         }

         var1.enqueueMicrotask(() -> var3.callThenable(var1, var2, var4, (Callable)var6));
         return Undefined.instance;
      }
   }

   enum State {
      PENDING,
      FULFILLED,
      REJECTED;
   }
}
