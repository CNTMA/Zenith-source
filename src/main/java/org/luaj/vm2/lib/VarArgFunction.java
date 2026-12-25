package org.luaj.vm2.lib;

import org.luaj.vm2.LuaValue;
import org.luaj.vm2.Varargs;

public abstract class VarArgFunction extends LibFunction {
   @Override
   public LuaValue call() {
      return this.invoke(NONE).arg1();
   }

   @Override
   public LuaValue call(LuaValue var1) {
      return this.invoke(var1).arg1();
   }

   @Override
   public LuaValue call(LuaValue var1, LuaValue var2) {
      return this.invoke(varargsOf(var1, var2)).arg1();
   }

   @Override
   public LuaValue call(LuaValue var1, LuaValue var2, LuaValue var3) {
      return this.invoke(varargsOf(var1, var2, var3)).arg1();
   }

   @Override
   public Varargs invoke(Varargs var1) {
      return this.onInvoke(var1).eval();
   }

   @Override
   public Varargs onInvoke(Varargs var1) {
      return this.invoke(var1);
   }
}
