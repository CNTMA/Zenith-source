package org.luaj.vm2.lib;

import org.luaj.vm2.Globals;
import org.luaj.vm2.LuaFunction;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaThread;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.Varargs;

public class CoroutineLib extends TwoArgFunction {
   static int coroutine_count = 0;
   Globals globals;

   @Override
   public LuaValue call(LuaValue var1, LuaValue var2) {
      this.globals = var2.checkglobals();
      LuaTable var3 = new LuaTable();
      var3.set("create", new CoroutineLib.Create());
      var3.set("resume", new CoroutineLib.Resume());
      var3.set("running", new CoroutineLib.Running());
      var3.set("status", new CoroutineLib.Status());
      var3.set("yield", new CoroutineLib.Yield());
      var3.set("wrap", new CoroutineLib.Wrap());
      var2.set("coroutine", var3);
      if (!var2.get("package").isnil()) {
         var2.get("package").get("loaded").set("coroutine", var3);
      }

      return var3;
   }

   final class Create extends LibFunction {
      @Override
      public LuaValue call(LuaValue var1) {
         return new LuaThread(CoroutineLib.this.globals, var1.checkfunction());
      }
   }

   public static final class Resume extends VarArgFunction {
      @Override
      public Varargs invoke(Varargs var1) {
         LuaThread var2 = var1.checkthread(1);
         return var2.resume(var1.subargs(2));
      }
   }

   final class Running extends VarArgFunction {
      @Override
      public Varargs invoke(Varargs var1) {
         LuaThread var2 = CoroutineLib.this.globals.running;
         return varargsOf(var2, valueOf(var2.isMainThread()));
      }
   }

   public static final class Status extends LibFunction {
      @Override
      public LuaValue call(LuaValue var1) {
         LuaThread var2 = var1.checkthread();
         return valueOf(var2.getStatus());
      }
   }

   final class Wrap extends LibFunction {
      @Override
      public LuaValue call(LuaValue var1) {
         LuaFunction var2 = var1.checkfunction();
         LuaThread var3 = new LuaThread(CoroutineLib.this.globals, var2);
         return new CoroutineLib.Wrapper(var3);
      }
   }

   public static final class Wrapper extends VarArgFunction {
      final LuaThread luathread;

      Wrapper(LuaThread var1) {
         this.luathread = var1;
      }

      @Override
      public Varargs invoke(Varargs var1) {
         Varargs var2 = this.luathread.resume(var1);
         return var2.arg1().toboolean() ? var2.subargs(2) : error(var2.arg(2).tojstring());
      }
   }

   final class Yield extends VarArgFunction {
      @Override
      public Varargs invoke(Varargs var1) {
         return CoroutineLib.this.globals.yield(var1);
      }
   }
}
