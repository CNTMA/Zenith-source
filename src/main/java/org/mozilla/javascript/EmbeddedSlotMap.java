package org.mozilla.javascript;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

public class EmbeddedSlotMap implements SlotMap {
   private Slot[] slots;
   private Slot firstAdded;
   private Slot lastAdded;
   private int count;
   private static final int INITIAL_SLOT_SIZE = 4;

   @Override
   public int size() {
      return this.count;
   }

   @Override
   public boolean isEmpty() {
      return this.count == 0;
   }

   @Override
   public Iterator<Slot> iterator() {
      return new EmbeddedSlotMap.Iter(this.firstAdded);
   }

   @Override
   public Slot query(Object var1, int var2) {
      if (this.slots == null) {
         return null;
      }

      int var3 = var1 != null ? var1.hashCode() : var2;
      int var4 = getSlotIndex(this.slots.length, var3);

      for (Slot var5 = this.slots[var4]; var5 != null; var5 = var5.next) {
         if (var3 == var5.indexOrHash && Objects.equals(var5.name, var1)) {
            return var5;
         }
      }

      return null;
   }

   @Override
   public Slot modify(Object var1, int var2, int var3) {
      int var4 = var1 != null ? var1.hashCode() : var2;
      if (this.slots != null) {
         int var6 = getSlotIndex(this.slots.length, var4);
         Slot var5 = this.slots[var6];

         while (var5 != null && (var4 != var5.indexOrHash || !Objects.equals(var5.name, var1))) {
            var5 = var5.next;
         }

         if (var5 != null) {
            return var5;
         }
      }

      return this.createSlot(var1, var4, var3);
   }

   private Slot createSlot(Object var1, int var2, int var3) {
      if (this.count == 0) {
         this.slots = new Slot[4];
      }

      if (4 * (this.count + 1) > 3 * this.slots.length) {
         Slot[] var4 = new Slot[this.slots.length * 2];
         copyTable(this.slots, var4);
         this.slots = var4;
      }

      Slot var5 = new Slot(var1, var2, var3);
      this.insertNewSlot(var5);
      return var5;
   }

   @Override
   public void replace(Slot var1, Slot var2) {
      int var3 = getSlotIndex(this.slots.length, var1.indexOrHash);
      Slot var4 = this.slots[var3];

      Slot var5;
      for (var5 = var4; var5 != null && var5 != var1; var5 = var5.next) {
         var4 = var5;
      }

      assert var5 == var1;
      if (var4 == var1) {
         this.slots[var3] = var2;
      } else {
         var4.next = var2;
      }

      var2.next = var1.next;
      if (var1 == this.firstAdded) {
         this.firstAdded = var2;
      } else {
         Slot var6 = this.firstAdded;

         while (var6 != null && var6.orderedNext != var1) {
            var6 = var6.orderedNext;
         }

         if (var6 != null) {
            var6.orderedNext = var2;
         }
      }

      var2.orderedNext = var1.orderedNext;
      if (var1 == this.lastAdded) {
         this.lastAdded = var2;
      }
   }

   @Override
   public void add(Slot var1) {
      if (this.slots == null) {
         this.slots = new Slot[4];
      }

      this.insertNewSlot(var1);
   }

   private void insertNewSlot(Slot var1) {
      this.count++;
      if (this.lastAdded != null) {
         this.lastAdded.orderedNext = var1;
      }

      if (this.firstAdded == null) {
         this.firstAdded = var1;
      }

      this.lastAdded = var1;
      addKnownAbsentSlot(this.slots, var1);
   }

   @Override
   public void remove(Object var1, int var2) {
      int var3 = var1 != null ? var1.hashCode() : var2;
      if (this.count != 0) {
         int var4 = getSlotIndex(this.slots.length, var3);
         Slot var5 = this.slots[var4];

         Slot var6;
         for (var6 = var5; var6 != null && (var6.indexOrHash != var3 || !Objects.equals(var6.name, var1)); var6 = var6.next) {
            var5 = var6;
         }

         if (var6 != null) {
            if ((var6.getAttributes() & 4) != 0) {
               Context var7 = Context.getContext();
               if (var7.isStrictMode()) {
                  throw ScriptRuntime.typeErrorById("msg.delete.property.with.configurable.false", var1);
               }

               return;
            }

            this.count--;
            if (var5 == var6) {
               this.slots[var4] = var6.next;
            } else {
               var5.next = var6.next;
            }

            if (var6 == this.firstAdded) {
               var5 = null;
               this.firstAdded = var6.orderedNext;
            } else {
               var5 = this.firstAdded;

               while (var5.orderedNext != var6) {
                  var5 = var5.orderedNext;
               }

               var5.orderedNext = var6.orderedNext;
            }

            if (var6 == this.lastAdded) {
               this.lastAdded = var5;
            }
         }
      }
   }

   private static void copyTable(Slot[] var0, Slot[] var1) {
      for (Slot var5 : var0) {
         while (var5 != null) {
            Slot var6 = var5.next;
            var5.next = null;
            addKnownAbsentSlot(var1, var5);
            var5 = var6;
         }
      }
   }

   private static void addKnownAbsentSlot(Slot[] var0, Slot var1) {
      int var2 = getSlotIndex(var0.length, var1.indexOrHash);
      Slot var3 = var0[var2];
      var0[var2] = var1;
      var1.next = var3;
   }

   private static int getSlotIndex(int var0, int var1) {
      return var1 & var0 - 1;
   }

   private static final class Iter implements Iterator<Slot> {
      private Slot next;

      Iter(Slot var1) {
         this.next = var1;
      }

      @Override
      public boolean hasNext() {
         return this.next != null;
      }

      public Slot next() {
         Slot var1 = this.next;
         if (var1 == null) {
            throw new NoSuchElementException();
         }

         this.next = this.next.orderedNext;
         return var1;
      }
   }
}
