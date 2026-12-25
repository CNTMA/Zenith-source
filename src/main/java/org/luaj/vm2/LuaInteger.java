package org.luaj.vm2;

import org.luaj.vm2.lib.MathLib;

public class LuaInteger extends LuaNumber {
   private static final LuaInteger[] intValues = new LuaInteger[512];
   public final int v;

   public static LuaInteger valueOf(int var0) {
      return var0 <= 255 && var0 >= -256 ? intValues[var0 + 256] : new LuaInteger(var0);
   }

   public static LuaNumber valueOf(long var0) {
      int var2 = (int)var0;
      return var0 == var2 ? (var2 <= 255 && var2 >= -256 ? intValues[var2 + 256] : new LuaInteger(var2)) : LuaDouble.valueOf(var0);
   }

   LuaInteger(int var1) {
      this.v = var1;
   }

   @Override
   public boolean isint() {
      return true;
   }

   @Override
   public boolean isinttype() {
      return true;
   }

   @Override
   public boolean islong() {
      return true;
   }

   @Override
   public byte tobyte() {
      return (byte)this.v;
   }

   @Override
   public char tochar() {
      return (char)this.v;
   }

   @Override
   public double todouble() {
      return this.v;
   }

   @Override
   public float tofloat() {
      return this.v;
   }

   @Override
   public int toint() {
      return this.v;
   }

   @Override
   public long tolong() {
      return this.v;
   }

   @Override
   public short toshort() {
      return (short)this.v;
   }

   @Override
   public double optdouble(double var1) {
      return this.v;
   }

   @Override
   public int optint(int var1) {
      return this.v;
   }

   @Override
   public LuaInteger optinteger(LuaInteger var1) {
      return this;
   }

   @Override
   public long optlong(long var1) {
      return this.v;
   }

   @Override
   public String tojstring() {
      return Integer.toString(this.v);
   }

   @Override
   public LuaString strvalue() {
      return LuaString.valueOf(Integer.toString(this.v));
   }

   @Override
   public LuaString optstring(LuaString var1) {
      return LuaString.valueOf(Integer.toString(this.v));
   }

   @Override
   public LuaValue tostring() {
      return LuaString.valueOf(Integer.toString(this.v));
   }

   @Override
   public String optjstring(String var1) {
      return Integer.toString(this.v);
   }

   @Override
   public LuaInteger checkinteger() {
      return this;
   }

   @Override
   public boolean isstring() {
      return true;
   }

   @Override
   public int hashCode() {
      return this.v;
   }

   public static int hashCode(int var0) {
      return var0;
   }

   @Override
   public LuaValue neg() {
      return valueOf(-this.v);
   }

   @Override
   public boolean equals(Object var1) {
      return var1 instanceof LuaInteger ? ((LuaInteger)var1).v == this.v : false;
   }

   @Override
   public LuaValue eq(LuaValue var1) {
      return var1.raweq(this.v) ? TRUE : FALSE;
   }

   @Override
   public boolean eq_b(LuaValue var1) {
      return var1.raweq(this.v);
   }

   @Override
   public boolean raweq(LuaValue var1) {
      return var1.raweq(this.v);
   }

   @Override
   public boolean raweq(double var1) {
      return this.v == var1;
   }

   @Override
   public boolean raweq(int var1) {
      return this.v == var1;
   }

   @Override
   public LuaValue add(LuaValue var1) {
      return var1.add(this.v);
   }

   @Override
   public LuaValue add(double var1) {
      return LuaDouble.valueOf(var1 + this.v);
   }

   @Override
   public LuaValue add(int var1) {
      return valueOf((long)var1 + this.v);
   }

   @Override
   public LuaValue sub(LuaValue var1) {
      return var1.subFrom(this.v);
   }

   @Override
   public LuaValue sub(double var1) {
      return LuaDouble.valueOf(this.v - var1);
   }

   @Override
   public LuaValue sub(int var1) {
      return LuaValue.valueOf(this.v - var1);
   }

   @Override
   public LuaValue subFrom(double var1) {
      return LuaDouble.valueOf(var1 - this.v);
   }

   @Override
   public LuaValue subFrom(int var1) {
      return valueOf((long)var1 - this.v);
   }

   @Override
   public LuaValue mul(LuaValue var1) {
      return var1.mul(this.v);
   }

   @Override
   public LuaValue mul(double var1) {
      return LuaDouble.valueOf(var1 * this.v);
   }

   @Override
   public LuaValue mul(int var1) {
      return valueOf((long)var1 * this.v);
   }

   @Override
   public LuaValue pow(LuaValue var1) {
      return var1.powWith(this.v);
   }

   @Override
   public LuaValue pow(double var1) {
      return MathLib.dpow(this.v, var1);
   }

   @Override
   public LuaValue pow(int var1) {
      return MathLib.dpow(this.v, var1);
   }

   @Override
   public LuaValue powWith(double var1) {
      return MathLib.dpow(var1, this.v);
   }

   @Override
   public LuaValue powWith(int var1) {
      return MathLib.dpow(var1, this.v);
   }

   @Override
   public LuaValue div(LuaValue var1) {
      return var1.divInto(this.v);
   }

   @Override
   public LuaValue div(double var1) {
      return LuaDouble.ddiv(this.v, var1);
   }

   @Override
   public LuaValue div(int var1) {
      return LuaDouble.ddiv(this.v, var1);
   }

   @Override
   public LuaValue divInto(double var1) {
      return LuaDouble.ddiv(var1, this.v);
   }

   @Override
   public LuaValue mod(LuaValue var1) {
      return var1.modFrom(this.v);
   }

   @Override
   public LuaValue mod(double var1) {
      return LuaDouble.dmod(this.v, var1);
   }

   @Override
   public LuaValue mod(int var1) {
      return LuaDouble.dmod(this.v, var1);
   }

   @Override
   public LuaValue modFrom(double var1) {
      return LuaDouble.dmod(var1, this.v);
   }

   @Override
   public LuaValue lt(LuaValue var1) {
      return var1 instanceof LuaNumber ? (var1.gt_b(this.v) ? TRUE : FALSE) : super.lt(var1);
   }

   @Override
   public LuaValue lt(double var1) {
      return this.v < var1 ? TRUE : FALSE;
   }

   @Override
   public LuaValue lt(int var1) {
      return this.v < var1 ? TRUE : FALSE;
   }

   @Override
   public boolean lt_b(LuaValue var1) {
      return var1 instanceof LuaNumber ? var1.gt_b(this.v) : super.lt_b(var1);
   }

   @Override
   public boolean lt_b(int var1) {
      return this.v < var1;
   }

   @Override
   public boolean lt_b(double var1) {
      return this.v < var1;
   }

   @Override
   public LuaValue lteq(LuaValue var1) {
      return var1 instanceof LuaNumber ? (var1.gteq_b(this.v) ? TRUE : FALSE) : super.lteq(var1);
   }

   @Override
   public LuaValue lteq(double var1) {
      return this.v <= var1 ? TRUE : FALSE;
   }

   @Override
   public LuaValue lteq(int var1) {
      return this.v <= var1 ? TRUE : FALSE;
   }

   @Override
   public boolean lteq_b(LuaValue var1) {
      return var1 instanceof LuaNumber ? var1.gteq_b(this.v) : super.lteq_b(var1);
   }

   @Override
   public boolean lteq_b(int var1) {
      return this.v <= var1;
   }

   @Override
   public boolean lteq_b(double var1) {
      return this.v <= var1;
   }

   @Override
   public LuaValue gt(LuaValue var1) {
      return var1 instanceof LuaNumber ? (var1.lt_b(this.v) ? TRUE : FALSE) : super.gt(var1);
   }

   @Override
   public LuaValue gt(double var1) {
      return this.v > var1 ? TRUE : FALSE;
   }

   @Override
   public LuaValue gt(int var1) {
      return this.v > var1 ? TRUE : FALSE;
   }

   @Override
   public boolean gt_b(LuaValue var1) {
      return var1 instanceof LuaNumber ? var1.lt_b(this.v) : super.gt_b(var1);
   }

   @Override
   public boolean gt_b(int var1) {
      return this.v > var1;
   }

   @Override
   public boolean gt_b(double var1) {
      return this.v > var1;
   }

   @Override
   public LuaValue gteq(LuaValue var1) {
      return var1 instanceof LuaNumber ? (var1.lteq_b(this.v) ? TRUE : FALSE) : super.gteq(var1);
   }

   @Override
   public LuaValue gteq(double var1) {
      return this.v >= var1 ? TRUE : FALSE;
   }

   @Override
   public LuaValue gteq(int var1) {
      return this.v >= var1 ? TRUE : FALSE;
   }

   @Override
   public boolean gteq_b(LuaValue var1) {
      return var1 instanceof LuaNumber ? var1.lteq_b(this.v) : super.gteq_b(var1);
   }

   @Override
   public boolean gteq_b(int var1) {
      return this.v >= var1;
   }

   @Override
   public boolean gteq_b(double var1) {
      return this.v >= var1;
   }

   @Override
   public int strcmp(LuaString var1) {
      this.typerror("attempt to compare number with string");
      return 0;
   }

   @Override
   public int checkint() {
      return this.v;
   }

   @Override
   public long checklong() {
      return this.v;
   }

   @Override
   public double checkdouble() {
      return this.v;
   }

   @Override
   public String checkjstring() {
      return String.valueOf(this.v);
   }

   @Override
   public LuaString checkstring() {
      return valueOf(String.valueOf(this.v));
   }

   static {
      for (int var0 = 0; var0 < 512; var0++) {
         intValues[var0] = new LuaInteger(var0 - 256);
      }
   }
}
