package org.luaj.vm2.lib;

import org.luaj.vm2.LuaValue;
import org.luaj.vm2.Varargs;

public abstract class ZeroArgFunction extends LibFunction {
   @Override
   public abstract LuaValue call();

   @Override
   public LuaValue call(LuaValue var1) {
      return this.call();
   }

   @Override
   public LuaValue call(LuaValue var1, LuaValue var2) {
      return this.call();
   }

   @Override
   public LuaValue call(LuaValue var1, LuaValue var2, LuaValue var3) {
      return this.call();
   }

   @Override
   public Varargs invoke(Varargs var1) {
      return this.call();
   }
}
