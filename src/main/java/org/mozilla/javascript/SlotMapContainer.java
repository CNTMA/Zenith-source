package org.mozilla.javascript;

import java.util.Iterator;

class SlotMapContainer implements SlotMap {
   private static final int LARGE_HASH_SIZE = 2000;
   private static final int DEFAULT_SIZE = 10;
   protected SlotMap map;

   SlotMapContainer() {
      this(10);
   }

   SlotMapContainer(int var1) {
      if (var1 > 2000) {
         this.map = new HashSlotMap();
      } else {
         this.map = new EmbeddedSlotMap();
      }
   }

   @Override
   public int size() {
      return this.map.size();
   }

   public int dirtySize() {
      return this.map.size();
   }

   @Override
   public boolean isEmpty() {
      return this.map.isEmpty();
   }

   @Override
   public Slot modify(Object var1, int var2, int var3) {
      this.checkMapSize();
      return this.map.modify(var1, var2, var3);
   }

   @Override
   public void replace(Slot var1, Slot var2) {
      this.map.replace(var1, var2);
   }

   @Override
   public Slot query(Object var1, int var2) {
      return this.map.query(var1, var2);
   }

   @Override
   public void add(Slot var1) {
      this.checkMapSize();
      this.map.add(var1);
   }

   @Override
   public void remove(Object var1, int var2) {
      this.map.remove(var1, var2);
   }

   @Override
   public Iterator<Slot> iterator() {
      return this.map.iterator();
   }

   public long readLock() {
      return 0L;
   }

   public void unlockRead(long var1) {
   }

   protected void checkMapSize() {
      if (this.map instanceof EmbeddedSlotMap && this.map.size() >= 2000) {
         HashSlotMap var1 = new HashSlotMap();

         for (Slot var3 : this.map) {
            var1.add(var3);
         }

         this.map = var1;
      }
   }
}
