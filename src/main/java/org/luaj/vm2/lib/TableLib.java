package org.luaj.vm2.lib;

import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.Varargs;

public class TableLib extends TwoArgFunction {
   @Override
   public LuaValue call(LuaValue var1, LuaValue var2) {
      LuaTable var3 = new LuaTable();
      var3.set("concat", new TableLib.concat());
      var3.set("insert", new TableLib.insert());
      var3.set("pack", new TableLib.pack());
      var3.set("remove", new TableLib.remove());
      var3.set("sort", new TableLib.sort());
      var3.set("unpack", new TableLib.unpack());
      var2.set("table", var3);
      if (!var2.get("package").isnil()) {
         var2.get("package").get("loaded").set("table", var3);
      }

      return NIL;
   }

   public static class concat extends TableLibFunction {
      @Override
      public LuaValue call(LuaValue var1) {
         return var1.checktable().concat(EMPTYSTRING, 1, var1.length());
      }

      @Override
      public LuaValue call(LuaValue var1, LuaValue var2) {
         return var1.checktable().concat(var2.checkstring(), 1, var1.length());
      }

      @Override
      public LuaValue call(LuaValue var1, LuaValue var2, LuaValue var3) {
         return var1.checktable().concat(var2.checkstring(), var3.checkint(), var1.length());
      }

      @Override
      public LuaValue call(LuaValue var1, LuaValue var2, LuaValue var3, LuaValue var4) {
         return var1.checktable().concat(var2.checkstring(), var3.checkint(), var4.checkint());
      }
   }

   public static class insert extends VarArgFunction {
      @Override
      public Varargs invoke(Varargs var1) {
         switch (var1.narg()) {
            case 2:
               LuaTable var5 = var1.checktable(1);
               var5.insert(var5.length() + 1, var1.arg(2));
               return NONE;
            case 3:
               LuaTable var2 = var1.checktable(1);
               int var3 = var1.checkint(2);
               int var4 = var2.length() + 1;
               if (var3 < 1 || var3 > var4) {
                  argerror(2, "position out of bounds: " + var3 + " not between 1 and " + var4);
               }

               var2.insert(var3, var1.arg(3));
               return NONE;
            default:
               return error("wrong number of arguments to 'table.insert': " + var1.narg() + " (must be 2 or 3)");
         }
      }
   }

   public static class pack extends VarArgFunction {
      @Override
      public Varargs invoke(Varargs var1) {
         LuaTable var2 = tableOf(var1, 1);
         var2.set("n", var1.narg());
         return var2;
      }
   }

   public static class remove extends VarArgFunction {
      @Override
      public Varargs invoke(Varargs var1) {
         LuaTable var2 = var1.checktable(1);
         int var3 = var2.length();
         int var4 = var1.optint(2, var3);
         if (var4 != var3 && (var4 < 1 || var4 > var3 + 1)) {
            argerror(2, "position out of bounds: " + var4 + " not between 1 and " + (var3 + 1));
         }

         return var2.remove(var4);
      }
   }

   public static class sort extends VarArgFunction {
      @Override
      public Varargs invoke(Varargs var1) {
         var1.checktable(1).sort(var1.isnil(2) ? NIL : var1.checkfunction(2));
         return NONE;
      }
   }

   public static class unpack extends VarArgFunction {
      @Override
      public Varargs invoke(Varargs var1) {
         LuaTable var2 = var1.checktable(1);
         int var3 = var1.arg(3).isnil() ? var2.length() : 0;
         return var2.unpack(var1.optint(2, 1), var1.optint(3, var3));
      }
   }
}
