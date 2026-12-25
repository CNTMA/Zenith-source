package org.luaj.vm2;

public abstract class LuaNumber extends LuaValue {
   public static LuaValue s_metatable;

   @Override
   public int type() {
      return 3;
   }

   @Override
   public String typename() {
      return "number";
   }

   @Override
   public LuaNumber checknumber() {
      return this;
   }

   @Override
   public LuaNumber checknumber(String var1) {
      return this;
   }

   @Override
   public LuaNumber optnumber(LuaNumber var1) {
      return this;
   }

   @Override
   public LuaValue tonumber() {
      return this;
   }

   @Override
   public boolean isnumber() {
      return true;
   }

   @Override
   public boolean isstring() {
      return true;
   }

   @Override
   public LuaValue getmetatable() {
      return s_metatable;
   }

   @Override
   public LuaValue concat(LuaValue var1) {
      return var1.concatTo(this);
   }

   @Override
   public Buffer concat(Buffer var1) {
      return var1.concatTo(this);
   }

   @Override
   public LuaValue concatTo(LuaNumber var1) {
      return this.strvalue().concatTo(var1.strvalue());
   }

   @Override
   public LuaValue concatTo(LuaString var1) {
      return this.strvalue().concatTo(var1);
   }
}
