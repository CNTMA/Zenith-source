package org.luaj.vm2;

public class LuaNil extends LuaValue {
   static final LuaNil _NIL = new LuaNil();
   public static LuaValue s_metatable;

   LuaNil() {
   }

   @Override
   public int type() {
      return 0;
   }

   @Override
   public String toString() {
      return "nil";
   }

   @Override
   public String typename() {
      return "nil";
   }

   @Override
   public String tojstring() {
      return "nil";
   }

   @Override
   public LuaValue not() {
      return LuaValue.TRUE;
   }

   @Override
   public boolean toboolean() {
      return false;
   }

   @Override
   public boolean isnil() {
      return true;
   }

   @Override
   public LuaValue getmetatable() {
      return s_metatable;
   }

   @Override
   public boolean equals(Object var1) {
      return var1 instanceof LuaNil;
   }

   @Override
   public LuaValue checknotnil() {
      return this.argerror("value");
   }

   @Override
   public boolean isvalidkey() {
      return false;
   }

   @Override
   public boolean optboolean(boolean var1) {
      return var1;
   }

   @Override
   public LuaClosure optclosure(LuaClosure var1) {
      return var1;
   }

   @Override
   public double optdouble(double var1) {
      return var1;
   }

   @Override
   public LuaFunction optfunction(LuaFunction var1) {
      return var1;
   }

   @Override
   public int optint(int var1) {
      return var1;
   }

   @Override
   public LuaInteger optinteger(LuaInteger var1) {
      return var1;
   }

   @Override
   public long optlong(long var1) {
      return var1;
   }

   @Override
   public LuaNumber optnumber(LuaNumber var1) {
      return var1;
   }

   @Override
   public LuaTable opttable(LuaTable var1) {
      return var1;
   }

   @Override
   public LuaThread optthread(LuaThread var1) {
      return var1;
   }

   @Override
   public String optjstring(String var1) {
      return var1;
   }

   @Override
   public LuaString optstring(LuaString var1) {
      return var1;
   }

   @Override
   public Object optuserdata(Object var1) {
      return var1;
   }

   @Override
   public Object optuserdata(Class var1, Object var2) {
      return var2;
   }

   @Override
   public LuaValue optvalue(LuaValue var1) {
      return var1;
   }
}
