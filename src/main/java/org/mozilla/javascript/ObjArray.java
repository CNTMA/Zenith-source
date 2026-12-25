package org.mozilla.javascript;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class ObjArray implements Serializable {
   private static final long serialVersionUID = 4174889037736658296L;
   private int size;
   private boolean sealed;
   private static final int FIELDS_STORE_SIZE = 5;
   private transient Object f0;
   private transient Object f1;
   private transient Object f2;
   private transient Object f3;
   private transient Object f4;
   private transient Object[] data;

   public final boolean isSealed() {
      return this.sealed;
   }

   public final void seal() {
      this.sealed = true;
   }

   public final boolean isEmpty() {
      return this.size == 0;
   }

   public final int size() {
      return this.size;
   }

   public final void setSize(int var1) {
      if (var1 < 0) {
         throw new IllegalArgumentException();
      }

      if (this.sealed) {
         throw onSeledMutation();
      }

      int var2 = this.size;
      if (var1 < var2) {
         for (int var3 = var1; var3 != var2; var3++) {
            this.setImpl(var3, null);
         }
      } else if (var1 > var2 && var1 > 5) {
         this.ensureCapacity(var1);
      }

      this.size = var1;
   }

   public final Object get(int var1) {
      if (0 <= var1 && var1 < this.size) {
         return this.getImpl(var1);
      } else {
         throw onInvalidIndex(var1, this.size);
      }
   }

   public final void set(int var1, Object var2) {
      if (0 > var1 || var1 >= this.size) {
         throw onInvalidIndex(var1, this.size);
      }

      if (this.sealed) {
         throw onSeledMutation();
      }

      this.setImpl(var1, var2);
   }

   private Object getImpl(int var1) {
      switch (var1) {
         case 0:
            return this.f0;
         case 1:
            return this.f1;
         case 2:
            return this.f2;
         case 3:
            return this.f3;
         case 4:
            return this.f4;
         default:
            return this.data[var1 - 5];
      }
   }

   private void setImpl(int var1, Object var2) {
      switch (var1) {
         case 0:
            this.f0 = var2;
            break;
         case 1:
            this.f1 = var2;
            break;
         case 2:
            this.f2 = var2;
            break;
         case 3:
            this.f3 = var2;
            break;
         case 4:
            this.f4 = var2;
            break;
         default:
            this.data[var1 - 5] = var2;
      }
   }

   public int indexOf(Object var1) {
      int var2 = this.size;

      for (int var3 = 0; var3 != var2; var3++) {
         Object var4 = this.getImpl(var3);
         if (var4 == var1 || var4 != null && var4.equals(var1)) {
            return var3;
         }
      }

      return -1;
   }

   public int lastIndexOf(Object var1) {
      int var2 = this.size;

      while (var2 != 0) {
         Object var3 = this.getImpl(--var2);
         if (var3 == var1 || var3 != null && var3.equals(var1)) {
            return var2;
         }
      }

      return -1;
   }

   public final Object peek() {
      int var1 = this.size;
      if (var1 == 0) {
         throw onEmptyStackTopRead();
      } else {
         return this.getImpl(var1 - 1);
      }
   }

   public final Object pop() {
      if (this.sealed) {
         throw onSeledMutation();
      }

      int var1 = this.size;
      var1--;
      Object var2;
      switch (var1) {
         case -1:
            throw onEmptyStackTopRead();
         case 0:
            var2 = this.f0;
            this.f0 = null;
            break;
         case 1:
            var2 = this.f1;
            this.f1 = null;
            break;
         case 2:
            var2 = this.f2;
            this.f2 = null;
            break;
         case 3:
            var2 = this.f3;
            this.f3 = null;
            break;
         case 4:
            var2 = this.f4;
            this.f4 = null;
            break;
         default:
            var2 = this.data[var1 - 5];
            this.data[var1 - 5] = null;
      }

      this.size = var1;
      return var2;
   }

   public final void push(Object var1) {
      this.add(var1);
   }

   public final void add(Object var1) {
      if (this.sealed) {
         throw onSeledMutation();
      }

      int var2 = this.size;
      if (var2 >= 5) {
         this.ensureCapacity(var2 + 1);
      }

      this.size = var2 + 1;
      this.setImpl(var2, var1);
   }

   public final void add(int var1, Object var2) {
      int var3 = this.size;
      if (0 > var1 || var1 > var3) {
         throw onInvalidIndex(var1, var3 + 1);
      }

      if (this.sealed) {
         throw onSeledMutation();
      }

      switch (var1) {
         case 0:
            if (var3 == 0) {
               this.f0 = var2;
               break;
            } else {
               Object var4 = this.f0;
               this.f0 = var2;
               var2 = var4;
            }
         case 1:
            if (var3 == 1) {
               this.f1 = var2;
               break;
            } else {
               Object var5 = this.f1;
               this.f1 = var2;
               var2 = var5;
            }
         case 2:
            if (var3 == 2) {
               this.f2 = var2;
               break;
            } else {
               Object var6 = this.f2;
               this.f2 = var2;
               var2 = var6;
            }
         case 3:
            if (var3 == 3) {
               this.f3 = var2;
               break;
            } else {
               Object var7 = this.f3;
               this.f3 = var2;
               var2 = var7;
            }
         case 4:
            if (var3 == 4) {
               this.f4 = var2;
               break;
            } else {
               Object var8 = this.f4;
               this.f4 = var2;
               var2 = var8;
               var1 = 5;
            }
         default:
            this.ensureCapacity(var3 + 1);
            if (var1 != var3) {
               System.arraycopy(this.data, var1 - 5, this.data, var1 - 5 + 1, var3 - var1);
            }

            this.data[var1 - 5] = var2;
      }

      this.size = var3 + 1;
   }

   public final void remove(int var1) {
      int var2 = this.size;
      if (0 > var1 || var1 >= var2) {
         throw onInvalidIndex(var1, var2);
      }

      if (this.sealed) {
         throw onSeledMutation();
      }

      var2--;
      switch (var1) {
         case 0:
            if (var2 == 0) {
               this.f0 = null;
               break;
            } else {
               this.f0 = this.f1;
            }
         case 1:
            if (var2 == 1) {
               this.f1 = null;
               break;
            } else {
               this.f1 = this.f2;
            }
         case 2:
            if (var2 == 2) {
               this.f2 = null;
               break;
            } else {
               this.f2 = this.f3;
            }
         case 3:
            if (var2 == 3) {
               this.f3 = null;
               break;
            } else {
               this.f3 = this.f4;
            }
         case 4:
            if (var2 == 4) {
               this.f4 = null;
               break;
            } else {
               this.f4 = this.data[0];
               var1 = 5;
            }
         default:
            if (var1 != var2) {
               System.arraycopy(this.data, var1 - 5 + 1, this.data, var1 - 5, var2 - var1);
            }

            this.data[var2 - 5] = null;
      }

      this.size = var2;
   }

   public final void clear() {
      if (this.sealed) {
         throw onSeledMutation();
      }

      int var1 = this.size;

      for (int var2 = 0; var2 != var1; var2++) {
         this.setImpl(var2, null);
      }

      this.size = 0;
   }

   public final Object[] toArray() {
      Object[] var1 = new Object[this.size];
      this.toArray(var1, 0);
      return var1;
   }

   public final void toArray(Object[] var1) {
      this.toArray(var1, 0);
   }

   public final void toArray(Object[] var1, int var2) {
      int var3 = this.size;
      switch (var3) {
         default:
            System.arraycopy(this.data, 0, var1, var2 + 5, var3 - 5);
         case 5:
            var1[var2 + 4] = this.f4;
         case 4:
            var1[var2 + 3] = this.f3;
         case 3:
            var1[var2 + 2] = this.f2;
         case 2:
            var1[var2 + 1] = this.f1;
         case 1:
            var1[var2 + 0] = this.f0;
         case 0:
      }
   }

   private void ensureCapacity(int var1) {
      int var2 = var1 - 5;
      if (var2 <= 0) {
         throw new IllegalArgumentException();
      }

      if (this.data == null) {
         int var3 = 10;
         if (var3 < var2) {
            var3 = var2;
         }

         this.data = new Object[var3];
      } else {
         int var5 = this.data.length;
         if (var5 < var2) {
            if (var5 <= 5) {
               var5 = 10;
            } else {
               var5 *= 2;
            }

            if (var5 < var2) {
               var5 = var2;
            }

            Object[] var4 = new Object[var5];
            if (this.size > 5) {
               System.arraycopy(this.data, 0, var4, 0, this.size - 5);
            }

            this.data = var4;
         }
      }
   }

   private static RuntimeException onInvalidIndex(int var0, int var1) {
      String var2 = var0 + " ∉ [0, " + var1 + ')';
      throw new IndexOutOfBoundsException(var2);
   }

   private static RuntimeException onEmptyStackTopRead() {
      throw new RuntimeException("Empty stack");
   }

   private static RuntimeException onSeledMutation() {
      throw new IllegalStateException("Attempt to modify sealed array");
   }

   private void writeObject(ObjectOutputStream var1) throws IOException {
      var1.defaultWriteObject();
      int var2 = this.size;

      for (int var3 = 0; var3 != var2; var3++) {
         Object var4 = this.getImpl(var3);
         var1.writeObject(var4);
      }
   }

   private void readObject(ObjectInputStream var1) throws IOException, ClassNotFoundException {
      var1.defaultReadObject();
      int var2 = this.size;
      if (var2 > 5) {
         this.data = new Object[var2 - 5];
      }

      for (int var3 = 0; var3 != var2; var3++) {
         Object var4 = var1.readObject();
         this.setImpl(var3, var4);
      }
   }
}
