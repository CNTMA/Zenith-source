package org.luaj.vm2;

class NonTableMetatable implements Metatable {
   private final LuaValue value;

   public NonTableMetatable(LuaValue var1) {
      this.value = var1;
   }

   @Override
   public boolean useWeakKeys() {
      return false;
   }

   @Override
   public boolean useWeakValues() {
      return false;
   }

   @Override
   public LuaValue toLuaValue() {
      return this.value;
   }

   @Override
   public LuaTable.Slot entry(LuaValue var1, LuaValue var2) {
      return LuaTable.defaultEntry(var1, var2);
   }

   @Override
   public LuaValue wrap(LuaValue var1) {
      return var1;
   }

   @Override
   public LuaValue arrayget(LuaValue[] var1, int var2) {
      return var1[var2];
   }
}
