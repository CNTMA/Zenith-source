package org.mozilla.javascript;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class Hashtable implements Serializable, Iterable<Hashtable.Entry> {
   private static final long serialVersionUID = -7151554912419543747L;
   private final HashMap<Object, Hashtable.Entry> map = new HashMap<>();
   private Hashtable.Entry first = null;
   private Hashtable.Entry last = null;

   private static Hashtable.Entry makeDummy() {
      Hashtable.Entry var0 = new Hashtable.Entry();
      var0.clear();
      return var0;
   }

   public int size() {
      return this.map.size();
   }

   public void put(Object var1, Object var2) {
      Hashtable.Entry var3 = new Hashtable.Entry(var1, var2);
      if (!this.map.containsKey(var3)) {
         this.map.put(var3, var3);
         if (this.first == null) {
            this.first = this.last = var3;
         } else {
            this.last.next = var3;
            var3.prev = this.last;
            this.last = var3;
         }
      } else {
         this.map.get(var3).value = var2;
      }
   }

   /** @deprecated */
   public Object get(Object var1) {
      Hashtable.Entry var2 = new Hashtable.Entry(var1, null);
      Hashtable.Entry var3 = this.map.get(var2);
      return var3 == null ? null : var3.value;
   }

   public Hashtable.Entry getEntry(Object var1) {
      Hashtable.Entry var2 = new Hashtable.Entry(var1, null);
      return this.map.get(var2);
   }

   public boolean has(Object var1) {
      Hashtable.Entry var2 = new Hashtable.Entry(var1, null);
      return this.map.containsKey(var2);
   }

   /** @deprecated */
   public Object delete(Object var1) {
      Hashtable.Entry var2 = new Hashtable.Entry(var1, null);
      Hashtable.Entry var3 = this.map.remove(var2);
      if (var3 == null) {
         return null;
      }

      if (var3 == this.first) {
         if (var3 == this.last) {
            var3.clear();
            var3.prev = null;
         } else {
            this.first = var3.next;
            this.first.prev = null;
            if (this.first.next != null) {
               this.first.next.prev = this.first;
            }
         }
      } else {
         Hashtable.Entry var4 = var3.prev;
         var4.next = var3.next;
         var3.prev = null;
         if (var3.next != null) {
            var3.next.prev = var4;
         } else {
            assert var3 == this.last;
            this.last = var4;
         }
      }

      Object var5 = var3.value;
      var3.clear();
      return var5;
   }

   public boolean deleteEntry(Object var1) {
      Hashtable.Entry var2 = new Hashtable.Entry(var1, null);
      Hashtable.Entry var3 = this.map.remove(var2);
      if (var3 == null) {
         return false;
      }

      if (var3 == this.first) {
         if (var3 == this.last) {
            var3.clear();
            var3.prev = null;
         } else {
            this.first = var3.next;
            this.first.prev = null;
            if (this.first.next != null) {
               this.first.next.prev = this.first;
            }
         }
      } else {
         Hashtable.Entry var4 = var3.prev;
         var4.next = var3.next;
         var3.prev = null;
         if (var3.next != null) {
            var3.next.prev = var4;
         } else {
            assert var3 == this.last;
            this.last = var4;
         }
      }

      var3.clear();
      return true;
   }

   public void clear() {
      Iterator var1 = this.iterator();
      var1.forEachRemaining(Hashtable.Entry::clear);
      if (this.first != null) {
         Hashtable.Entry var2 = makeDummy();
         this.last.next = var2;
         this.first = this.last = var2;
      }

      this.map.clear();
   }

   @Override
   public Iterator<Hashtable.Entry> iterator() {
      return new Hashtable.Iter(this.first);
   }

   public static final class Entry implements Serializable {
      private static final long serialVersionUID = 4086572107122965503L;
      protected Object key;
      protected Object value;
      protected boolean deleted;
      protected Hashtable.Entry next;
      protected Hashtable.Entry prev;
      private final int hashCode;

      Entry() {
         this.hashCode = 0;
      }

      Entry(Object var1, Object var2) {
         if (var1 instanceof Number) {
            if (!(var1 instanceof Double) && !(var1 instanceof BigInteger)) {
               this.key = ((Number)var1).doubleValue();
            } else {
               this.key = var1;
            }
         } else if (var1 instanceof ConsString) {
            this.key = var1.toString();
         } else {
            this.key = var1;
         }

         if (this.key == null) {
            this.hashCode = 0;
         } else if (var1.equals(ScriptRuntime.negativeZeroObj)) {
            this.hashCode = 0;
         } else {
            this.hashCode = this.key.hashCode();
         }

         this.value = var2;
      }

      public Object key() {
         return this.key;
      }

      public Object value() {
         return this.value;
      }

      void clear() {
         this.key = Undefined.instance;
         this.value = Undefined.instance;
         this.deleted = true;
      }

      @Override
      public int hashCode() {
         return this.hashCode;
      }

      @Override
      public boolean equals(Object var1) {
         if (var1 == null) {
            return false;
         }

         try {
            return ScriptRuntime.sameZero(this.key, ((Hashtable.Entry)var1).key);
         } catch (ClassCastException var3) {
            return false;
         }
      }
   }

   private static final class Iter implements Iterator<Hashtable.Entry> {
      private Hashtable.Entry pos;

      Iter(Hashtable.Entry var1) {
         Hashtable.Entry var2 = Hashtable.makeDummy();
         var2.next = var1;
         this.pos = var2;
      }

      private void skipDeleted() {
         while (this.pos.next != null && this.pos.next.deleted) {
            this.pos = this.pos.next;
         }
      }

      @Override
      public boolean hasNext() {
         this.skipDeleted();
         return this.pos != null && this.pos.next != null;
      }

      public Hashtable.Entry next() {
         this.skipDeleted();
         if (this.pos != null && this.pos.next != null) {
            Hashtable.Entry var1 = this.pos.next;
            this.pos = this.pos.next;
            return var1;
         } else {
            throw new NoSuchElementException();
         }
      }
   }
}
