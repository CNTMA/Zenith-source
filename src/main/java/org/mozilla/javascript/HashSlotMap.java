package org.mozilla.javascript;

import java.util.Iterator;
import java.util.LinkedHashMap;

public class HashSlotMap implements SlotMap {
   private final LinkedHashMap<Object, Slot> map = new LinkedHashMap<>();

   @Override
   public int size() {
      return this.map.size();
   }

   @Override
   public boolean isEmpty() {
      return this.map.isEmpty();
   }

   @Override
   public Slot query(Object var1, int var2) {
      Object var3 = this.makeKey(var1, var2);
      return this.map.get(var3);
   }

   @Override
   public Slot modify(Object var1, int var2, int var3) {
      Object var4 = this.makeKey(var1, var2);
      Slot var5 = this.map.get(var4);
      return var5 != null ? var5 : this.createSlot(var1, var2, var3);
   }

   @Override
   public void replace(Slot var1, Slot var2) {
      Object var3 = this.makeKey(var1);
      this.map.put(var3, var2);
   }

   private Slot createSlot(Object var1, int var2, int var3) {
      Slot var4 = new Slot(var1, var2, var3);
      this.add(var4);
      return var4;
   }

   @Override
   public void add(Slot var1) {
      Object var2 = this.makeKey(var1);
      this.map.put(var2, var1);
   }

   @Override
   public void remove(Object var1, int var2) {
      Object var3 = this.makeKey(var1, var2);
      Slot var4 = this.map.get(var3);
      if (var4 != null) {
         if ((var4.getAttributes() & 4) != 0) {
            Context var5 = Context.getContext();
            if (var5.isStrictMode()) {
               throw ScriptRuntime.typeErrorById("msg.delete.property.with.configurable.false", var1);
            }

            return;
         }

         this.map.remove(var3);
      }
   }

   @Override
   public Iterator<Slot> iterator() {
      return this.map.values().iterator();
   }

   private Object makeKey(Object var1, int var2) {
      return var1 == null ? String.valueOf(var2) : var1;
   }

   private Object makeKey(Slot var1) {
      return var1.name == null ? String.valueOf(var1.indexOrHash) : var1.name;
   }
}
