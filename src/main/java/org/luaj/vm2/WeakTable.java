package org.luaj.vm2;

import java.lang.ref.WeakReference;

public class WeakTable implements Metatable {
   private final boolean weakkeys;
   private final boolean weakvalues;
   private final LuaValue backing;

   public static LuaTable make(boolean var0, boolean var1) {
      LuaString var2;
      if (var0 && var1) {
         var2 = LuaString.valueOf("kv");
      } else if (var0) {
         var2 = LuaString.valueOf("k");
      } else {
         if (!var1) {
            return LuaValue.tableOf();
         }

         var2 = LuaString.valueOf("v");
      }

      LuaTable var3 = LuaValue.tableOf();
      LuaTable var4 = LuaValue.tableOf(new LuaValue[]{LuaValue.MODE, var2});
      var3.setmetatable(var4);
      return var3;
   }

   public WeakTable(boolean var1, boolean var2, LuaValue var3) {
      this.weakkeys = var1;
      this.weakvalues = var2;
      this.backing = var3;
   }

   @Override
   public boolean useWeakKeys() {
      return this.weakkeys;
   }

   @Override
   public boolean useWeakValues() {
      return this.weakvalues;
   }

   @Override
   public LuaValue toLuaValue() {
      return this.backing;
   }

   @Override
   public LuaTable.Slot entry(LuaValue var1, LuaValue var2) {
      var2 = var2.strongvalue();
      if (var2 == null) {
         return null;
      } else if (this.weakkeys && !var1.isnumber() && !var1.isstring() && !var1.isboolean()) {
         return this.weakvalues && !var2.isnumber() && !var2.isstring() && !var2.isboolean()
            ? new WeakTable.WeakKeyAndValueSlot(var1, var2, null)
            : new WeakTable.WeakKeySlot(var1, var2, null);
      } else {
         return this.weakvalues && !var2.isnumber() && !var2.isstring() && !var2.isboolean()
            ? new WeakTable.WeakValueSlot(var1, var2, null)
            : LuaTable.defaultEntry(var1, var2);
      }
   }

   protected static LuaValue weaken(LuaValue var0) {
      switch (var0.type()) {
         case 5:
         case 6:
         case 8:
            return new WeakTable.WeakValue(var0);
         case 7:
            return new WeakTable.WeakUserdata(var0);
         default:
            return var0;
      }
   }

   protected static LuaValue strengthen(Object var0) {
      if (var0 instanceof WeakReference) {
         var0 = ((WeakReference)var0).get();
      }

      return var0 instanceof WeakTable.WeakValue ? ((WeakTable.WeakValue)var0).strongvalue() : (LuaValue)var0;
   }

   @Override
   public LuaValue wrap(LuaValue var1) {
      return this.weakvalues ? weaken(var1) : var1;
   }

   @Override
   public LuaValue arrayget(LuaValue[] var1, int var2) {
      LuaValue var3 = var1[var2];
      if (var3 != null) {
         var3 = strengthen(var3);
         if (var3 == null) {
            var1[var2] = null;
         }
      }

      return var3;
   }

   public static class WeakKeyAndValueSlot extends WeakTable.WeakSlot {
      private final int keyhash;

      protected WeakKeyAndValueSlot(LuaValue var1, LuaValue var2, LuaTable.Slot var3) {
         super(WeakTable.weaken(var1), WeakTable.weaken(var2), var3);
         this.keyhash = var1.hashCode();
      }

      protected WeakKeyAndValueSlot(WeakTable.WeakKeyAndValueSlot var1, LuaTable.Slot var2) {
         super(var1.key, var1.value, var2);
         this.keyhash = var1.keyhash;
      }

      @Override
      public int keyindex(int var1) {
         return LuaTable.hashmod(this.keyhash, var1);
      }

      @Override
      public LuaTable.Slot set(LuaValue var1) {
         this.value = WeakTable.weaken(var1);
         return this;
      }

      @Override
      public LuaValue strongkey() {
         return WeakTable.strengthen(this.key);
      }

      @Override
      public LuaValue strongvalue() {
         return WeakTable.strengthen(this.value);
      }

      @Override
      protected WeakTable.WeakSlot copy(LuaTable.Slot var1) {
         return new WeakTable.WeakKeyAndValueSlot(this, var1);
      }
   }

   public static class WeakKeySlot extends WeakTable.WeakSlot {
      private final int keyhash;

      protected WeakKeySlot(LuaValue var1, LuaValue var2, LuaTable.Slot var3) {
         super(WeakTable.weaken(var1), var2, var3);
         this.keyhash = var1.hashCode();
      }

      protected WeakKeySlot(WeakTable.WeakKeySlot var1, LuaTable.Slot var2) {
         super(var1.key, var1.value, var2);
         this.keyhash = var1.keyhash;
      }

      @Override
      public int keyindex(int var1) {
         return LuaTable.hashmod(this.keyhash, var1);
      }

      @Override
      public LuaTable.Slot set(LuaValue var1) {
         this.value = var1;
         return this;
      }

      @Override
      public LuaValue strongkey() {
         return WeakTable.strengthen(this.key);
      }

      @Override
      protected WeakTable.WeakSlot copy(LuaTable.Slot var1) {
         return new WeakTable.WeakKeySlot(this, var1);
      }
   }

   public abstract static class WeakSlot implements LuaTable.Slot {
      protected Object key;
      protected Object value;
      protected LuaTable.Slot next;

      protected WeakSlot(Object var1, Object var2, LuaTable.Slot var3) {
         this.key = var1;
         this.value = var2;
         this.next = var3;
      }

      @Override
      public abstract int keyindex(int var1);

      public abstract LuaTable.Slot set(LuaValue var1);

      @Override
      public LuaTable.StrongSlot first() {
         LuaValue var1 = this.strongkey();
         LuaValue var2 = this.strongvalue();
         if (var1 != null && var2 != null) {
            return new LuaTable.NormalEntry(var1, var2);
         }

         this.key = null;
         this.value = null;
         return null;
      }

      @Override
      public LuaTable.StrongSlot find(LuaValue var1) {
         LuaTable.StrongSlot var2 = this.first();
         return var2 != null ? var2.find(var1) : null;
      }

      @Override
      public boolean keyeq(LuaValue var1) {
         LuaTable.StrongSlot var2 = this.first();
         return var2 != null && var2.keyeq(var1);
      }

      @Override
      public LuaTable.Slot rest() {
         return this.next;
      }

      @Override
      public int arraykey(int var1) {
         return 0;
      }

      @Override
      public LuaTable.Slot set(LuaTable.StrongSlot var1, LuaValue var2) {
         LuaValue var3 = this.strongkey();
         if (var3 != null && var1.find(var3) != null) {
            return this.set(var2);
         } else if (var3 != null) {
            this.next = this.next.set(var1, var2);
            return this;
         } else {
            return this.next.set(var1, var2);
         }
      }

      @Override
      public LuaTable.Slot add(LuaTable.Slot var1) {
         this.next = this.next != null ? this.next.add(var1) : var1;
         return this.strongkey() != null && this.strongvalue() != null ? this : this.next;
      }

      @Override
      public LuaTable.Slot remove(LuaTable.StrongSlot var1) {
         LuaValue var2 = this.strongkey();
         if (var2 == null) {
            return this.next.remove(var1);
         } else if (var1.keyeq(var2)) {
            this.value = null;
            return this;
         } else {
            this.next = this.next.remove(var1);
            return this;
         }
      }

      @Override
      public LuaTable.Slot relink(LuaTable.Slot var1) {
         if (this.strongkey() == null || this.strongvalue() == null) {
            return var1;
         } else {
            return var1 == null && this.next == null ? this : this.copy(var1);
         }
      }

      public LuaValue strongkey() {
         return (LuaValue)this.key;
      }

      public LuaValue strongvalue() {
         return (LuaValue)this.value;
      }

      protected abstract WeakTable.WeakSlot copy(LuaTable.Slot var1);
   }

   public static final class WeakUserdata extends WeakTable.WeakValue {
      private final WeakReference ob;
      private final LuaValue mt;

      private WeakUserdata(LuaValue var1) {
         super(var1);
         this.ob = new WeakReference<>(var1.touserdata());
         this.mt = var1.getmetatable();
      }

      @Override
      public LuaValue strongvalue() {
         Object var1 = this.ref.get();
         if (var1 != null) {
            return (LuaValue)var1;
         } else {
            Object var2 = this.ob.get();
            if (var2 != null) {
               LuaUserdata var3 = LuaValue.userdataOf(var2, this.mt);
               this.ref = new WeakReference<>(var3);
               return var3;
            } else {
               return null;
            }
         }
      }
   }

   public static class WeakValue extends LuaValue {
      WeakReference ref;

      protected WeakValue(LuaValue var1) {
         this.ref = new WeakReference<>(var1);
      }

      @Override
      public int type() {
         this.illegal("type", "weak value");
         return 0;
      }

      @Override
      public String typename() {
         this.illegal("typename", "weak value");
         return null;
      }

      @Override
      public String toString() {
         return "weak<" + this.ref.get() + ">";
      }

      @Override
      public LuaValue strongvalue() {
         Object var1 = this.ref.get();
         return (LuaValue)var1;
      }

      @Override
      public boolean raweq(LuaValue var1) {
         Object var2 = this.ref.get();
         return var2 != null && var1.raweq((LuaValue)var2);
      }
   }

   public static class WeakValueSlot extends WeakTable.WeakSlot {
      protected WeakValueSlot(LuaValue var1, LuaValue var2, LuaTable.Slot var3) {
         super(var1, WeakTable.weaken(var2), var3);
      }

      protected WeakValueSlot(WeakTable.WeakValueSlot var1, LuaTable.Slot var2) {
         super(var1.key, var1.value, var2);
      }

      @Override
      public int keyindex(int var1) {
         return LuaTable.hashSlot(this.strongkey(), var1);
      }

      @Override
      public LuaTable.Slot set(LuaValue var1) {
         this.value = WeakTable.weaken(var1);
         return this;
      }

      @Override
      public LuaValue strongvalue() {
         return WeakTable.strengthen(this.value);
      }

      @Override
      protected WeakTable.WeakSlot copy(LuaTable.Slot var1) {
         return new WeakTable.WeakValueSlot(this, var1);
      }
   }
}
