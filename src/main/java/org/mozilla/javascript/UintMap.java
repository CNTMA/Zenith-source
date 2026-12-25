package org.mozilla.javascript;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class UintMap implements Serializable {
   private static final long serialVersionUID = 4242698212885848444L;
   private static final int A = -1640531527;
   private static final int EMPTY = -1;
   private static final int DELETED = -2;
   private transient int[] keys;
   private transient Object[] values;
   private int power;
   private int keyCount;
   private transient int occupiedCount;
   private transient int ivaluesShift;
   private static final boolean check = false;

   public UintMap() {
      this(4);
   }

   public UintMap(int var1) {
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

   public boolean has(int var1) {
      if (var1 < 0) {
         Kit.codeBug();
      }

      return 0 <= this.findIndex(var1);
   }

   public Object getObject(int var1) {
      if (var1 < 0) {
         Kit.codeBug();
      }

      if (this.values != null) {
         int var2 = this.findIndex(var1);
         if (0 <= var2) {
            return this.values[var2];
         }
      }

      return null;
   }

   public int getInt(int var1, int var2) {
      if (var1 < 0) {
         Kit.codeBug();
      }

      int var3 = this.findIndex(var1);
      if (0 <= var3) {
         return this.ivaluesShift != 0 ? this.keys[this.ivaluesShift + var3] : 0;
      } else {
         return var2;
      }
   }

   public int getExistingInt(int var1) {
      if (var1 < 0) {
         Kit.codeBug();
      }

      int var2 = this.findIndex(var1);
      if (0 <= var2) {
         return this.ivaluesShift != 0 ? this.keys[this.ivaluesShift + var2] : 0;
      }

      Kit.codeBug();
      return 0;
   }

   public void put(int var1, Object var2) {
      if (var1 < 0) {
         Kit.codeBug();
      }

      int var3 = this.ensureIndex(var1, false);
      if (this.values == null) {
         this.values = new Object[1 << this.power];
      }

      this.values[var3] = var2;
   }

   public void put(int var1, int var2) {
      if (var1 < 0) {
         Kit.codeBug();
      }

      int var3 = this.ensureIndex(var1, true);
      if (this.ivaluesShift == 0) {
         int var4 = 1 << this.power;
         if (this.keys.length != var4 * 2) {
            int[] var5 = new int[var4 * 2];
            System.arraycopy(this.keys, 0, var5, 0, var4);
            this.keys = var5;
         }

         this.ivaluesShift = var4;
      }

      this.keys[this.ivaluesShift + var3] = var2;
   }

   public void remove(int var1) {
      if (var1 < 0) {
         Kit.codeBug();
      }

      int var2 = this.findIndex(var1);
      if (0 <= var2) {
         this.keys[var2] = -2;
         this.keyCount--;
         if (this.values != null) {
            this.values[var2] = null;
         }

         if (this.ivaluesShift != 0) {
            this.keys[this.ivaluesShift + var2] = 0;
         }
      }
   }

   public void clear() {
      int var1 = 1 << this.power;
      if (this.keys != null) {
         for (int var2 = 0; var2 != var1; var2++) {
            this.keys[var2] = -1;
         }

         if (this.values != null) {
            for (int var3 = 0; var3 != var1; var3++) {
               this.values[var3] = null;
            }
         }
      }

      this.ivaluesShift = 0;
      this.keyCount = 0;
      this.occupiedCount = 0;
   }

   public int[] getKeys() {
      int[] var1 = this.keys;
      int var2 = this.keyCount;
      int[] var3 = new int[var2];

      for (int var4 = 0; var2 != 0; var4++) {
         int var5 = var1[var4];
         if (var5 != -1 && var5 != -2) {
            var3[--var2] = var5;
         }
      }

      return var3;
   }

   private static int tableLookupStep(int var0, int var1, int var2) {
      int var3 = 32 - 2 * var2;
      return var3 >= 0 ? var0 >>> var3 & var1 | 1 : var0 & var1 >>> -var3 | 1;
   }

   private int findIndex(int var1) {
      int[] var2 = this.keys;
      if (var2 != null) {
         int var3 = var1 * -1640531527;
         int var4 = var3 >>> 32 - this.power;
         int var5 = var2[var4];
         if (var5 == var1) {
            return var4;
         }

         if (var5 != -1) {
            int var6 = (1 << this.power) - 1;
            int var7 = tableLookupStep(var3, var6, this.power);
            boolean var8 = false;

            do {
               var4 = var4 + var7 & var6;
               var5 = var2[var4];
               if (var5 == var1) {
                  return var4;
               }
            } while (var5 != -1);
         }
      }

      return -1;
   }

   private int insertNewKey(int var1) {
      int[] var2 = this.keys;
      int var3 = var1 * -1640531527;
      int var4 = var3 >>> 32 - this.power;
      if (var2[var4] != -1) {
         int var5 = (1 << this.power) - 1;
         int var6 = tableLookupStep(var3, var5, this.power);

         do {
            var4 = var4 + var6 & var5;
         } while (var2[var4] != -1);
      }

      var2[var4] = var1;
      this.occupiedCount++;
      this.keyCount++;
      return var4;
   }

   private void rehashTable(boolean var1) {
      if (this.keys != null && this.keyCount * 2 >= this.occupiedCount) {
         this.power++;
      }

      int var2 = 1 << this.power;
      int[] var3 = this.keys;
      int var4 = this.ivaluesShift;
      if (var4 == 0 && !var1) {
         this.keys = new int[var2];
      } else {
         this.ivaluesShift = var2;
         this.keys = new int[var2 * 2];
      }

      for (int var5 = 0; var5 != var2; var5++) {
         this.keys[var5] = -1;
      }

      Object[] var11 = this.values;
      if (var11 != null) {
         this.values = new Object[var2];
      }

      int var6 = this.keyCount;
      this.occupiedCount = 0;
      if (var6 != 0) {
         this.keyCount = 0;
         int var7 = 0;

         for (int var8 = var6; var8 != 0; var7++) {
            int var9 = var3[var7];
            if (var9 != -1 && var9 != -2) {
               int var10 = this.insertNewKey(var9);
               if (var11 != null) {
                  this.values[var10] = var11[var7];
               }

               if (var4 != 0) {
                  this.keys[this.ivaluesShift + var10] = var3[var4 + var7];
               }

               var8--;
            }
         }
      }
   }

   private int ensureIndex(int var1, boolean var2) {
      int var3 = -1;
      int var4 = -1;
      int[] var5 = this.keys;
      if (var5 != null) {
         int var6 = var1 * -1640531527;
         var3 = var6 >>> 32 - this.power;
         int var7 = var5[var3];
         if (var7 == var1) {
            return var3;
         }

         if (var7 != -1) {
            if (var7 == -2) {
               var4 = var3;
            }

            int var8 = (1 << this.power) - 1;
            int var9 = tableLookupStep(var6, var8, this.power);
            boolean var10 = false;

            do {
               var3 = var3 + var9 & var8;
               var7 = var5[var3];
               if (var7 == var1) {
                  return var3;
               }

               if (var7 == -2 && var4 < 0) {
                  var4 = var3;
               }
            } while (var7 != -1);
         }
      }

      if (var4 >= 0) {
         var3 = var4;
      } else {
         if (var5 == null || this.occupiedCount * 4 >= (1 << this.power) * 3) {
            this.rehashTable(var2);
            return this.insertNewKey(var1);
         }

         this.occupiedCount++;
      }

      var5[var3] = var1;
      this.keyCount++;
      return var3;
   }

   private void writeObject(ObjectOutputStream var1) throws IOException {
      var1.defaultWriteObject();
      int var2 = this.keyCount;
      if (var2 != 0) {
         boolean var3 = this.ivaluesShift != 0;
         boolean var4 = this.values != null;
         var1.writeBoolean(var3);
         var1.writeBoolean(var4);

         for (int var5 = 0; var2 != 0; var5++) {
            int var6 = this.keys[var5];
            if (var6 != -1 && var6 != -2) {
               var2--;
               var1.writeInt(var6);
               if (var3) {
                  var1.writeInt(this.keys[this.ivaluesShift + var5]);
               }

               if (var4) {
                  var1.writeObject(this.values[var5]);
               }
            }
         }
      }
   }

   private void readObject(ObjectInputStream var1) throws IOException, ClassNotFoundException {
      var1.defaultReadObject();
      int var2 = this.keyCount;
      if (var2 != 0) {
         this.keyCount = 0;
         boolean var3 = var1.readBoolean();
         boolean var4 = var1.readBoolean();
         int var5 = 1 << this.power;
         if (var3) {
            this.keys = new int[2 * var5];
            this.ivaluesShift = var5;
         } else {
            this.keys = new int[var5];
         }

         for (int var6 = 0; var6 != var5; var6++) {
            this.keys[var6] = -1;
         }

         if (var4) {
            this.values = new Object[var5];
         }

         for (int var10 = 0; var10 != var2; var10++) {
            int var7 = var1.readInt();
            int var8 = this.insertNewKey(var7);
            if (var3) {
               int var9 = var1.readInt();
               this.keys[this.ivaluesShift + var8] = var9;
            }

            if (var4) {
               this.values[var8] = var1.readObject();
            }
         }
      }
   }
}
