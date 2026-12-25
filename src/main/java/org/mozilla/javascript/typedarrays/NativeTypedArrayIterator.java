package org.mozilla.javascript.typedarrays;

import java.util.ListIterator;
import java.util.NoSuchElementException;

public class NativeTypedArrayIterator<T> implements ListIterator<T> {
   private final NativeTypedArrayView<T> view;
   private int position;
   private int lastPosition = -1;

   NativeTypedArrayIterator(NativeTypedArrayView<T> var1, int var2) {
      this.view = var1;
      this.position = var2;
   }

   @Override
   public boolean hasNext() {
      return this.position < this.view.length;
   }

   @Override
   public boolean hasPrevious() {
      return this.position > 0;
   }

   @Override
   public int nextIndex() {
      return this.position;
   }

   @Override
   public int previousIndex() {
      return this.position - 1;
   }

   @Override
   public T next() {
      if (this.hasNext()) {
         Object var1 = this.view.get(this.position);
         this.lastPosition = this.position++;
         return (T)var1;
      } else {
         throw new NoSuchElementException();
      }
   }

   @Override
   public T previous() {
      if (this.hasPrevious()) {
         this.position--;
         this.lastPosition = this.position;
         return this.view.get(this.position);
      } else {
         throw new NoSuchElementException();
      }
   }

   @Override
   public void set(T var1) {
      if (this.lastPosition < 0) {
         throw new IllegalStateException();
      }

      this.view.js_set(this.lastPosition, var1);
   }

   @Override
   public void remove() {
      throw new UnsupportedOperationException();
   }

   @Override
   public void add(T var1) {
      throw new UnsupportedOperationException();
   }
}
