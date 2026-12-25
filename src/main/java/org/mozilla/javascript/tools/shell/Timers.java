package org.mozilla.javascript.tools.shell;

import java.util.HashMap;
import java.util.PriorityQueue;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.LambdaFunction;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;
import org.mozilla.javascript.Undefined;

public class Timers {
   private int lastId = 0;
   private final HashMap<Integer, Timers.Timeout> timers = new HashMap<>();
   private final PriorityQueue<Timers.Timeout> timerQueue = new PriorityQueue<>();

   public void install(Scriptable var1) {
      LambdaFunction var2 = new LambdaFunction(var1, "setTimeout", 1, (var1x, var2x, var3x, var4) -> this.setTimeout(var4));
      ScriptableObject.defineProperty(var1, "setTimeout", var2, 2);
      LambdaFunction var3 = new LambdaFunction(var1, "clearTimeout", 1, (var1x, var2x, var3x, var4) -> this.clearTimeout(var4));
      ScriptableObject.defineProperty(var1, "clearTimeout", var3, 2);
   }

   public void runAllTimers(Context var1, Scriptable var2) throws InterruptedException {
      boolean var3;
      do {
         var1.processMicrotasks();
         var3 = this.executeNext(var1, var2);
      } while (var3);

      var1.processMicrotasks();
   }

   private boolean executeNext(Context var1, Scriptable var2) throws InterruptedException {
      Timers.Timeout var3 = this.timerQueue.peek();
      if (var3 == null) {
         return false;
      }

      long var4 = var3.expiration - System.currentTimeMillis();
      if (var4 > 0L) {
         Thread.sleep(var4);
      }

      this.timerQueue.remove();
      this.timers.remove(var3.id);
      var1.enqueueMicrotask(() -> var3.func.call(var1, var2, var2, var3.funcArgs));
      return true;
   }

   private Object setTimeout(Object[] var1) {
      if (var1.length == 0) {
         throw ScriptRuntime.typeError("Expected function parameter");
      }

      if (!(var1[0] instanceof Function)) {
         throw ScriptRuntime.typeError("Expected first argument to be a function");
      }

      int var2 = ++this.lastId;
      Timers.Timeout var3 = new Timers.Timeout();
      var3.id = var2;
      var3.func = (Function)var1[0];
      int var4 = 0;
      if (var1.length > 1) {
         var4 = ScriptRuntime.toInt32(var1[1]);
      }

      var3.expiration = System.currentTimeMillis() + var4;
      if (var1.length > 2) {
         var3.funcArgs = new Object[var1.length - 2];
         System.arraycopy(var1, 2, var3.funcArgs, 0, var3.funcArgs.length);
      }

      this.timers.put(var2, var3);
      this.timerQueue.add(var3);
      return var2;
   }

   private Object clearTimeout(Object[] var1) {
      if (var1.length == 0) {
         throw ScriptRuntime.typeError("Expected function parameter");
      }

      int var2 = ScriptRuntime.toInt32(var1[0]);
      Timers.Timeout var3 = this.timers.remove(var2);
      if (var3 != null) {
         this.timerQueue.remove(var3);
      }

      return Undefined.instance;
   }

   private static final class Timeout implements Comparable<Timers.Timeout> {
      int id;
      Function func;
      Object[] funcArgs = ScriptRuntime.emptyArgs;
      long expiration;

      private Timeout() {
      }

      public int compareTo(Timers.Timeout var1) {
         return Long.compare(this.expiration, var1.expiration);
      }

      @Override
      public boolean equals(Object var1) {
         try {
            return this.expiration == ((Timers.Timeout)var1).expiration;
         } catch (ClassCastException var3) {
            return false;
         }
      }

      @Override
      public int hashCode() {
         assert false;
         return (int)this.expiration;
      }
   }
}
