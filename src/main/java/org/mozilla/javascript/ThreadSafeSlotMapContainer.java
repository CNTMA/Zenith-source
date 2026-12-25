package org.mozilla.javascript;

import java.util.Iterator;
import java.util.concurrent.locks.StampedLock;

class ThreadSafeSlotMapContainer extends SlotMapContainer {
   private final StampedLock lock = new StampedLock();

   ThreadSafeSlotMapContainer() {
   }

   ThreadSafeSlotMapContainer(int var1) {
      super(var1);
   }

   @Override
   public int size() {
      long var1 = this.lock.tryOptimisticRead();
      int var3 = this.map.size();
      if (this.lock.validate(var1)) {
         return var3;
      }

      var1 = this.lock.readLock();

      try {
         return this.map.size();
      } finally {
         this.lock.unlockRead(var1);
      }
   }

   @Override
   public int dirtySize() {
      assert this.lock.isReadLocked();
      return this.map.size();
   }

   @Override
   public boolean isEmpty() {
      long var1 = this.lock.tryOptimisticRead();
      boolean var3 = this.map.isEmpty();
      if (this.lock.validate(var1)) {
         return var3;
      }

      var1 = this.lock.readLock();

      try {
         return this.map.isEmpty();
      } finally {
         this.lock.unlockRead(var1);
      }
   }

   @Override
   public Slot modify(Object var1, int var2, int var3) {
      long var4 = this.lock.writeLock();

      try {
         this.checkMapSize();
         return this.map.modify(var1, var2, var3);
      } finally {
         this.lock.unlockWrite(var4);
      }
   }

   @Override
   public void replace(Slot var1, Slot var2) {
      long var3 = this.lock.writeLock();

      try {
         this.map.replace(var1, var2);
      } finally {
         this.lock.unlockWrite(var3);
      }
   }

   @Override
   public Slot query(Object var1, int var2) {
      long var3 = this.lock.tryOptimisticRead();
      Slot var5 = this.map.query(var1, var2);
      if (this.lock.validate(var3)) {
         return var5;
      }

      var3 = this.lock.readLock();

      try {
         return this.map.query(var1, var2);
      } finally {
         this.lock.unlockRead(var3);
      }
   }

   @Override
   public void add(Slot var1) {
      long var2 = this.lock.writeLock();

      try {
         this.checkMapSize();
         this.map.add(var1);
      } finally {
         this.lock.unlockWrite(var2);
      }
   }

   @Override
   public void remove(Object var1, int var2) {
      long var3 = this.lock.writeLock();

      try {
         this.map.remove(var1, var2);
      } finally {
         this.lock.unlockWrite(var3);
      }
   }

   @Override
   public long readLock() {
      return this.lock.readLock();
   }

   @Override
   public void unlockRead(long var1) {
      this.lock.unlockRead(var1);
   }

   @Override
   public Iterator<Slot> iterator() {
      assert this.lock.isReadLocked();
      return this.map.iterator();
   }

   @Override
   protected void checkMapSize() {
      assert this.lock.isWriteLocked();
      super.checkMapSize();
   }
}
