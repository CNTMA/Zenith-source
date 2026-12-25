package org.mozilla.javascript;

public interface SlotMap extends Iterable<Slot> {
   int size();

   boolean isEmpty();

   Slot modify(Object var1, int var2, int var3);

   Slot query(Object var1, int var2);

   void replace(Slot var1, Slot var2);

   void add(Slot var1);

   void remove(Object var1, int var2);
}
