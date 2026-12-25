package org.mozilla.javascript;

import java.io.Closeable;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class IteratorLikeIterable implements Closeable, Iterable<Object> {
   private final Context cx;
   private final Scriptable scope;
   private final Callable next;
   private final Callable returnFunc;
   private final Scriptable iterator;
   private boolean closed;

   public IteratorLikeIterable(Context var1, Scriptable var2, Object var3) {
      this.cx = var1;
      this.scope = var2;
      this.next = ScriptRuntime.getPropFunctionAndThis(var3, "next", var1, var2);
      this.iterator = ScriptRuntime.lastStoredScriptable(var1);
      Object var4 = ScriptRuntime.getObjectPropNoWarn(var3, "return", var1, var2);
      if (var4 != null && !Undefined.isUndefined(var4)) {
         if (!(var4 instanceof Callable)) {
            throw ScriptRuntime.notFunctionError(var3, var4, "return");
         }

         this.returnFunc = (Callable)var4;
      } else {
         this.returnFunc = null;
      }
   }

   @Override
   public void close() {
      if (!this.closed) {
         this.closed = true;
         if (this.returnFunc != null) {
            this.returnFunc.call(this.cx, this.scope, this.iterator, ScriptRuntime.emptyArgs);
         }
      }
   }

   public IteratorLikeIterable.Itr iterator() {
      return new IteratorLikeIterable.Itr();
   }

   public final class Itr implements Iterator<Object> {
      private Object nextVal;
      private boolean isDone;

      @Override
      public boolean hasNext() {
         if (this.isDone) {
            return false;
         }

         Object var1 = IteratorLikeIterable.this.next
            .call(IteratorLikeIterable.this.cx, IteratorLikeIterable.this.scope, IteratorLikeIterable.this.iterator, ScriptRuntime.emptyArgs);
         Object var2 = ScriptableObject.getProperty(ScriptableObject.ensureScriptable(var1), "done");
         if (var2 == Scriptable.NOT_FOUND) {
            var2 = Undefined.instance;
         }

         if (ScriptRuntime.toBoolean(var2)) {
            this.isDone = true;
            return false;
         } else {
            this.nextVal = ScriptRuntime.getObjectPropNoWarn(var1, "value", IteratorLikeIterable.this.cx, IteratorLikeIterable.this.scope);
            return true;
         }
      }

      @Override
      public Object next() {
         if (this.isDone) {
            throw new NoSuchElementException();
         } else {
            return this.nextVal;
         }
      }

      public boolean isDone() {
         return this.isDone;
      }

      public void setDone(boolean var1) {
         this.isDone = var1;
      }
   }
}
