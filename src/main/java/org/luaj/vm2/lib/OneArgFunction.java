package org.luaj.vm2.lib;

import org.luaj.vm2.LuaValue;
import org.luaj.vm2.Varargs;

public abstract class OneArgFunction extends LibFunction {
   @Override
   public abstract LuaValue call(LuaValue var1);

   @Override
   public final LuaValue call() {
      return this.call(NIL);
   }

   @Override
   public final LuaValue call(LuaValue var1, LuaValue var2) {
      return this.call(var1);
   }

   @Override
   public LuaValue call(LuaValue var1, LuaValue var2, LuaValue var3) {
      return this.call(var1);
   }

   @Override
   public Varargs invoke(Varargs var1) {
      return this.call(var1.arg1());
   }
}
