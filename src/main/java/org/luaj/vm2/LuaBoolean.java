package org.luaj.vm2;

public final class LuaBoolean extends LuaValue {
   static final LuaBoolean _TRUE = new LuaBoolean(true);
   static final LuaBoolean _FALSE = new LuaBoolean(false);
   public static LuaValue s_metatable;
   public final boolean v;

   LuaBoolean(boolean var1) {
      this.v = var1;
   }

   @Override
   public int type() {
      return 1;
   }

   @Override
   public String typename() {
      return "boolean";
   }

   @Override
   public boolean isboolean() {
      return true;
   }

   @Override
   public LuaValue not() {
      return this.v ? FALSE : LuaValue.TRUE;
   }

   public boolean booleanValue() {
      return this.v;
   }

   @Override
   public boolean toboolean() {
      return this.v;
   }

   @Override
   public String tojstring() {
      return this.v ? "true" : "false";
   }

   @Override
   public boolean optboolean(boolean var1) {
      return this.v;
   }

   @Override
   public boolean checkboolean() {
      return this.v;
   }

   @Override
   public LuaValue getmetatable() {
      return s_metatable;
   }
}
