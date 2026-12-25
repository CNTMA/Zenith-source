package org.mozilla.javascript;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class ObjToIntMap implements Serializable {
   private static final long serialVersionUID = -1542220580748809402L;
   private static final int A = -1640531527;
   private static final Object DELETED = new Object();
   private transient Object[] keys;
   private transient int[] values;
   private int power;
   private int keyCount;
   private transient int occupiedCount;
   private static final boolean check = false;

   public ObjToIntMap() {
      this(4);
   }

   public ObjToIntMap(int var1) {
      if (var1 < 0) {
         Kit.codeBug();
      }

      int var2 = var1 * 4 / 3;
      int var3 = 2;

      while (1 << var3 < var2) {
         var3++;
      }

      this.power = var3;
   }

   public boolean isEmpty() {
      return this.keyCount == 0;
   }

   public int size() {
      return this.keyCount;
   }

   public boolean has(Object var1) {
      if (var1 == null) {
         var1 = UniqueTag.NULL_VALUE;
      }

      return 0 <= this.findIndex(var1);
   }

   public int get(Object var1, int var2) {
      if (var1 == null) {
         var1 = UniqueTag.NULL_VALUE;
      }

      int var3 = this.findIndex(var1);
      return 0 <= var3 ? this.values[var3] : var2;
   }

   public int getExisting(Object var1) {
      if (var1 == null) {
         var1 = UniqueTag.NULL_VALUE;
      }

      int var2 = this.findIndex(var1);
      if (0 <= var2) {
         return this.values[var2];
      }

      Kit.codeBug();
      return 0;
   }

   public void put(Object var1, int var2) {
      if (var1 == null) {
         var1 = UniqueTag.NULL_VALUE;
      }

      int var3 = this.ensureIndex(var1);
      this.values[var3] = var2;
   }

   public Object intern(Object var1) {
      boolean var2 = false;
      if (var1 == null) {
         var2 = true;
         var1 = UniqueTag.NULL_VALUE;
      }

      int var3 = this.ensureIndex(var1);
      this.values[var3] = 0;
      return var2 ? null : this.keys[var3];
   }

   public void remove(Object var1) {
      if (var1 == null) {
         var1 = UniqueTag.NULL_VALUE;
      }

      int var2 = this.findIndex(var1);
      if (0 <= var2) {
         this.keys[var2] = DELETED;
         this.keyCount--;
      }
   }

   public void clear() {
      int var1 = this.keys.length;

      while (var1 != 0) {
         this.keys[--var1] = null;
      }

      this.keyCount = 0;
      this.occupiedCount = 0;
   }

   public ObjToIntMap.Iterator newIterator() {
      return new ObjToIntMap.Iterator(this);
   }

   final void initIterator(ObjToIntMap.Iterator var1) {
      var1.init(this.keys, this.values, this.keyCount);
   }

   public Object[] getKeys() {
      Object[] var1 = new Object[this.keyCount];
      this.getKeys(var1, 0);
      return var1;
   }

   public void getKeys(Object[] var1, int var2) {
      int var3 = this.keyCount;

      for (int var4 = 0; var3 != 0; var4++) {
         Object var5 = this.keys[var4];
         if (var5 != null && var5 != DELETED) {
            if (var5 == UniqueTag.NULL_VALUE) {
               var5 = null;
            }

            var1[var2] = var5;
            var2++;
            var3--;
         }
      }
   }

   private static int tableLookupStep(int var0, int var1, int var2) {
      int var3 = 32 - 2 * var2;
      return var3 >= 0 ? var0 >>> var3 & var1 | 1 : var0 & var1 >>> -var3 | 1;
   }

   private int findIndex(Object var1) {
      if (this.keys != null) {
         int var2 = var1.hashCode();
         int var3 = var2 * -1640531527;
         int var4 = var3 >>> 32 - this.power;
         Object var5 = this.keys[var4];
         if (var5 != null) {
            int var6 = 1 << this.power;
            if (var5 == var1 || this.values[var6 + var4] == var2 && var5.equals(var1)) {
               return var4;
            }

            int var7 = var6 - 1;
            int var8 = tableLookupStep(var3, var7, this.power);
            boolean var9 = false;

            while (true) {
               var4 = var4 + var8 & var7;
               var5 = this.keys[var4];
               if (var5 == null) {
                  break;
               }

               if (var5 == var1 || this.values[var6 + var4] == var2 && var5.equals(var1)) {
                  return var4;
               }
            }
         }
      }

      return -1;
   }

   private int insertNewKey(Object var1, int var2) {
      int var3 = var2 * -1640531527;
      int var4 = var3 >>> 32 - this.power;
      int var5 = 1 << this.power;
      if (this.keys[var4] != null) {
         int var6 = var5 - 1;
         int var7 = tableLookupStep(var3, var6, this.power);

         do {
            var4 = var4 + var7 & var6;
         } while (this.keys[var4] != null);
      }

      this.keys[var4] = var1;
      this.values[var5 + var4] = var2;
      this.occupiedCount++;
      this.keyCount++;
      return var4;
   }

   private void rehashTable() {
      if (this.keys == null) {
         int var1 = 1 << this.power;
         this.keys = new Object[var1];
         this.values = new int[2 * var1];
      } else {
         if (this.keyCount * 2 >= this.occupiedCount) {
            this.power++;
         }

         int var10 = 1 << this.power;
         Object[] var2 = this.keys;
         int[] var3 = this.values;
         int var4 = var2.length;
         this.keys = new Object[var10];
         this.values = new int[2 * var10];
         int var5 = this.keyCount;
         this.occupiedCount = this.keyCount = 0;

         for (int var6 = 0; var5 != 0; var6++) {
            Object var7 = var2[var6];
            if (var7 != null && var7 != DELETED) {
               int var8 = var3[var4 + var6];
               int var9 = this.insertNewKey(var7, var8);
               this.values[var9] = var3[var6];
               var5--;
            }
         }
      }
   }

   private int ensureIndex(Object var1) {
      int var2 = var1.hashCode();
      int var3 = -1;
      int var4 = -1;
      if (this.keys != null) {
         int var5 = var2 * -1640531527;
         var3 = var5 >>> 32 - this.power;
         Object var6 = this.keys[var3];
         if (var6 != null) {
            int var7 = 1 << this.power;
            if (var6 == var1 || this.values[var7 + var3] == var2 && var6.equals(var1)) {
               return var3;
            }

            if (var6 == DELETED) {
               var4 = var3;
            }

            int var8 = var7 - 1;
            int var9 = tableLookupStep(var5, var8, this.power);
            boolean var10 = false;

            while (true) {
               var3 = var3 + var9 & var8;
               var6 = this.keys[var3];
               if (var6 == null) {
                  break;
               }

               if (var6 == var1 || this.values[var7 + var3] == var2 && var6.equals(var1)) {
                  return var3;
               }

               if (var6 == DELETED && var4 < 0) {
                  var4 = var3;
               }
            }
         }
      }

      if (var4 >= 0) {
         var3 = var4;
      } else {
         if (this.keys == null || this.occupiedCount * 4 >= (1 << this.power) * 3) {
            this.rehashTable();
            return this.insertNewKey(var1, var2);
         }

         this.occupiedCount++;
      }

      this.keys[var3] = var1;
      this.values[(1 << this.power) + var3] = var2;
      this.keyCount++;
      return var3;
   }

   private void writeObject(ObjectOutputStream var1) throws IOException {
      var1.defaultWriteObject();
      int var2 = this.keyCount;

      for (int var3 = 0; var2 != 0; var3++) {
         Object var4 = this.keys[var3];
         if (var4 != null && var4 != DELETED) {
            var2--;
            var1.writeObject(var4);
            var1.writeInt(this.values[var3]);
         }
      }
   }

   private void readObject(ObjectInputStream var1) throws IOException, ClassNotFoundException {
      var1.defaultReadObject();
      int var2 = this.keyCount;
      if (var2 != 0) {
         this.keyCount = 0;
         int var3 = 1 << this.power;
         this.keys = new Object[var3];
         this.values = new int[2 * var3];

         for (int var4 = 0; var4 != var2; var4++) {
            Object var5 = var1.readObject();
            int var6 = var5.hashCode();
            int var7 = this.insertNewKey(var5, var6);
            this.values[var7] = var1.readInt();
         }
      }
   }

   public static class Iterator {
      ObjToIntMap master;
      private int cursor;
      private int remaining;
      private Object[] keys;
      private int[] values;

      Iterator(ObjToIntMap var1) {
         this.master = var1;
      }

      final void init(Object[] var1, int[] var2, int var3) {
         this.keys = var1;
         this.values = var2;
         this.cursor = -1;
         this.remaining = var3;
      }

      public void start() {
         this.master.initIterator(this);
         this.next();
      }

      public boolean done() {
         return this.remaining < 0;
      }

      public void next() {
         if (this.remaining == -1) {
            Kit.codeBug();
         }

         if (this.remaining == 0) {
            this.remaining = -1;
            this.cursor = -1;
         } else {
            this.cursor++;

            while (true) {
               Object var1 = this.keys[this.cursor];
               if (var1 != null && var1 != ObjToIntMap.DELETED) {
                  this.remaining--;
                  break;
               }

               this.cursor++;
            }
         }
      }

      public Object getKey() {
         Object var1 = this.keys[this.cursor];
         if (var1 == UniqueTag.NULL_VALUE) {
            var1 = null;
         }

         return var1;
      }

      public int getValue() {
         return this.values[this.cursor];
      }

      public void setValue(int var1) {
         this.values[this.cursor] = var1;
      }
   }
}
