package org.luaj.vm2;

public abstract class LuaFunction extends LuaValue {
   public static LuaValue s_metatable;

   @Override
   public int type() {
      return 6;
   }

   @Override
   public String typename() {
      return "function";
   }

   @Override
   public boolean isfunction() {
      return true;
   }

   @Override
   public LuaFunction checkfunction() {
      return this;
   }

   @Override
   public LuaFunction optfunction(LuaFunction var1) {
      return this;
   }

   @Override
   public LuaValue getmetatable() {
      return s_metatable;
   }

   @Override
   public String tojstring() {
      return "function: " + this.classnamestub();
   }

   @Override
   public LuaString strvalue() {
      return valueOf(this.tojstring());
   }

   public String classnamestub() {
      String var1 = this.getClass().getName();
      int var2 = Math.max(var1.lastIndexOf(46), var1.lastIndexOf(36)) + 1;
      if (var1.charAt(var2) == '_') {
         var2++;
      }

      return var1.substring(var2);
   }

   public String name() {
      return this.classnamestub();
   }
}
