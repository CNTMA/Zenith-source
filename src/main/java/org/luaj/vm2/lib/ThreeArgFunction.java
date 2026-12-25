package org.luaj.vm2.lib;

import org.luaj.vm2.LuaValue;
import org.luaj.vm2.Varargs;

public abstract class ThreeArgFunction extends LibFunction {
   @Override
   public abstract LuaValue call(LuaValue var1, LuaValue var2, LuaValue var3);

   @Override
   public final LuaValue call() {
      return this.call(NIL, NIL, NIL);
   }

   @Override
   public final LuaValue call(LuaValue var1) {
      return this.call(var1, NIL, NIL);
   }

   @Override
   public LuaValue call(LuaValue var1, LuaValue var2) {
      return this.call(var1, var2, NIL);
   }

   @Override
   public Varargs invoke(Varargs var1) {
      return this.call(var1.arg1(), var1.arg(2), var1.arg(3));
   }
}
