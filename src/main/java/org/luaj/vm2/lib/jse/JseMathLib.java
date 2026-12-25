package org.luaj.vm2.lib.jse;

import org.luaj.vm2.LuaValue;
import org.luaj.vm2.lib.MathLib;
import org.luaj.vm2.lib.TwoArgFunction;

public class JseMathLib extends MathLib {
   @Override
   public LuaValue call(LuaValue var1, LuaValue var2) {
      super.call(var1, var2);
      LuaValue var3 = var2.get("math");
      var3.set("acos", new JseMathLib.acos());
      var3.set("asin", new JseMathLib.asin());
      var3.set("atan", new JseMathLib.atan());
      var3.set("atan2", new JseMathLib.atan2());
      var3.set("cosh", new JseMathLib.cosh());
      var3.set("exp", new JseMathLib.exp());
      var3.set("log", new JseMathLib.log());
      var3.set("pow", new JseMathLib.pow());
      var3.set("sinh", new JseMathLib.sinh());
      var3.set("tanh", new JseMathLib.tanh());
      return var3;
   }

   @Override
   public double dpow_lib(double var1, double var3) {
      return Math.pow(var1, var3);
   }

   public static final class acos extends MathLib.UnaryOp {
      @Override
      protected double call(double var1) {
         return Math.acos(var1);
      }
   }

   public static final class asin extends MathLib.UnaryOp {
      @Override
      protected double call(double var1) {
         return Math.asin(var1);
      }
   }

   public static final class atan extends TwoArgFunction {
      @Override
      public LuaValue call(LuaValue var1, LuaValue var2) {
         return valueOf(Math.atan2(var1.checkdouble(), var2.optdouble(1.0)));
      }
   }

   public static final class atan2 extends TwoArgFunction {
      @Override
      public LuaValue call(LuaValue var1, LuaValue var2) {
         return valueOf(Math.atan2(var1.checkdouble(), var2.checkdouble()));
      }
   }

   public static final class cosh extends MathLib.UnaryOp {
      @Override
      protected double call(double var1) {
         return Math.cosh(var1);
      }
   }

   public static final class exp extends MathLib.UnaryOp {
      @Override
      protected double call(double var1) {
         return Math.exp(var1);
      }
   }

   public static final class log extends TwoArgFunction {
      @Override
      public LuaValue call(LuaValue var1, LuaValue var2) {
         double var3 = Math.log(var1.checkdouble());
         double var5 = var2.optdouble(Math.E);
         if (var5 != Math.E) {
            var3 /= Math.log(var5);
         }

         return valueOf(var3);
      }
   }

   public static final class pow extends MathLib.BinaryOp {
      @Override
      protected double call(double var1, double var3) {
         return Math.pow(var1, var3);
      }
   }

   public static final class sinh extends MathLib.UnaryOp {
      @Override
      protected double call(double var1) {
         return Math.sinh(var1);
      }
   }

   public static final class tanh extends MathLib.UnaryOp {
      @Override
      protected double call(double var1) {
         return Math.tanh(var1);
      }
   }
}
