package org.mozilla.javascript;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

final class NativeDate extends IdScriptableObject {
   private static final long serialVersionUID = -8307438915861678966L;
   private static final Object DATE_TAG = "Date";
   private static final String js_NaN_date_str = "Invalid Date";
   private static final double HalfTimeDomain = 8.64E15;
   private static final double HoursPerDay = 24.0;
   private static final double MinutesPerHour = 60.0;
   private static final double SecondsPerMinute = 60.0;
   private static final double msPerSecond = 1000.0;
   private static final double MinutesPerDay = 1440.0;
   private static final double SecondsPerDay = 86400.0;
   private static final double SecondsPerHour = 3600.0;
   private static final double msPerDay = 8.64E7;
   private static final double msPerHour = 3600000.0;
   private static final double msPerMinute = 60000.0;
   private static final int MAXARGS = 7;
   private static final int ConstructorId_now = -3;
   private static final int ConstructorId_parse = -2;
   private static final int ConstructorId_UTC = -1;
   private static final int Id_constructor = 1;
   private static final int Id_toString = 2;
   private static final int Id_toTimeString = 3;
   private static final int Id_toDateString = 4;
   private static final int Id_toLocaleString = 5;
   private static final int Id_toLocaleTimeString = 6;
   private static final int Id_toLocaleDateString = 7;
   private static final int Id_toUTCString = 8;
   private static final int Id_toSource = 9;
   private static final int Id_valueOf = 10;
   private static final int Id_getTime = 11;
   private static final int Id_getYear = 12;
   private static final int Id_getFullYear = 13;
   private static final int Id_getUTCFullYear = 14;
   private static final int Id_getMonth = 15;
   private static final int Id_getUTCMonth = 16;
   private static final int Id_getDate = 17;
   private static final int Id_getUTCDate = 18;
   private static final int Id_getDay = 19;
   private static final int Id_getUTCDay = 20;
   private static final int Id_getHours = 21;
   private static final int Id_getUTCHours = 22;
   private static final int Id_getMinutes = 23;
   private static final int Id_getUTCMinutes = 24;
   private static final int Id_getSeconds = 25;
   private static final int Id_getUTCSeconds = 26;
   private static final int Id_getMilliseconds = 27;
   private static final int Id_getUTCMilliseconds = 28;
   private static final int Id_getTimezoneOffset = 29;
   private static final int Id_setTime = 30;
   private static final int Id_setMilliseconds = 31;
   private static final int Id_setUTCMilliseconds = 32;
   private static final int Id_setSeconds = 33;
   private static final int Id_setUTCSeconds = 34;
   private static final int Id_setMinutes = 35;
   private static final int Id_setUTCMinutes = 36;
   private static final int Id_setHours = 37;
   private static final int Id_setUTCHours = 38;
   private static final int Id_setDate = 39;
   private static final int Id_setUTCDate = 40;
   private static final int Id_setMonth = 41;
   private static final int Id_setUTCMonth = 42;
   private static final int Id_setFullYear = 43;
   private static final int Id_setUTCFullYear = 44;
   private static final int Id_setYear = 45;
   private static final int Id_toISOString = 46;
   private static final int Id_toJSON = 47;
   private static final int MAX_PROTOTYPE_ID = 47;
   private static final int Id_toGMTString = 8;
   private static final DateFormat timeZoneFormatter = new SimpleDateFormat("zzz");
   private static final DateFormat localeDateTimeFormatter = new SimpleDateFormat("MMMM d, yyyy h:mm:ss a z");
   private static final DateFormat localeDateFormatter = new SimpleDateFormat("MMMM d, yyyy");
   private static final DateFormat localeTimeFormatter = new SimpleDateFormat("h:mm:ss a z");
   private double date;

   static void init(Scriptable var0, boolean var1) {
      NativeDate var2 = new NativeDate();
      var2.date = Double.NaN;
      var2.exportAsJSClass(47, var0, var1);
   }

   private NativeDate() {
   }

   @Override
   public String getClassName() {
      return "Date";
   }

   @Override
   public Object getDefaultValue(Class<?> var1) {
      if (var1 == null) {
         var1 = ScriptRuntime.StringClass;
      }

      return super.getDefaultValue(var1);
   }

   double getJSTimeValue() {
      return this.date;
   }

   @Override
   protected void fillConstructorProperties(IdFunctionObject var1) {
      this.addIdFunctionProperty(var1, DATE_TAG, -3, "now", 0);
      this.addIdFunctionProperty(var1, DATE_TAG, -2, "parse", 1);
      this.addIdFunctionProperty(var1, DATE_TAG, -1, "UTC", 7);
      super.fillConstructorProperties(var1);
   }

   @Override
   protected void initPrototypeId(int var1) {
      String var2;
      byte var3;
      switch (var1) {
         case 1:
            var3 = 7;
            var2 = "constructor";
            break;
         case 2:
            var3 = 0;
            var2 = "toString";
            break;
         case 3:
            var3 = 0;
            var2 = "toTimeString";
            break;
         case 4:
            var3 = 0;
            var2 = "toDateString";
            break;
         case 5:
            var3 = 0;
            var2 = "toLocaleString";
            break;
         case 6:
            var3 = 0;
            var2 = "toLocaleTimeString";
            break;
         case 7:
            var3 = 0;
            var2 = "toLocaleDateString";
            break;
         case 8:
            var3 = 0;
            var2 = "toUTCString";
            break;
         case 9:
            var3 = 0;
            var2 = "toSource";
            break;
         case 10:
            var3 = 0;
            var2 = "valueOf";
            break;
         case 11:
            var3 = 0;
            var2 = "getTime";
            break;
         case 12:
            var3 = 0;
            var2 = "getYear";
            break;
         case 13:
            var3 = 0;
            var2 = "getFullYear";
            break;
         case 14:
            var3 = 0;
            var2 = "getUTCFullYear";
            break;
         case 15:
            var3 = 0;
            var2 = "getMonth";
            break;
         case 16:
            var3 = 0;
            var2 = "getUTCMonth";
            break;
         case 17:
            var3 = 0;
            var2 = "getDate";
            break;
         case 18:
            var3 = 0;
            var2 = "getUTCDate";
            break;
         case 19:
            var3 = 0;
            var2 = "getDay";
            break;
         case 20:
            var3 = 0;
            var2 = "getUTCDay";
            break;
         case 21:
            var3 = 0;
            var2 = "getHours";
            break;
         case 22:
            var3 = 0;
            var2 = "getUTCHours";
            break;
         case 23:
            var3 = 0;
            var2 = "getMinutes";
            break;
         case 24:
            var3 = 0;
            var2 = "getUTCMinutes";
            break;
         case 25:
            var3 = 0;
            var2 = "getSeconds";
            break;
         case 26:
            var3 = 0;
            var2 = "getUTCSeconds";
            break;
         case 27:
            var3 = 0;
            var2 = "getMilliseconds";
            break;
         case 28:
            var3 = 0;
            var2 = "getUTCMilliseconds";
            break;
         case 29:
            var3 = 0;
            var2 = "getTimezoneOffset";
            break;
         case 30:
            var3 = 1;
            var2 = "setTime";
            break;
         case 31:
            var3 = 1;
            var2 = "setMilliseconds";
            break;
         case 32:
            var3 = 1;
            var2 = "setUTCMilliseconds";
            break;
         case 33:
            var3 = 2;
            var2 = "setSeconds";
            break;
         case 34:
            var3 = 2;
            var2 = "setUTCSeconds";
            break;
         case 35:
            var3 = 3;
            var2 = "setMinutes";
            break;
         case 36:
            var3 = 3;
            var2 = "setUTCMinutes";
            break;
         case 37:
            var3 = 4;
            var2 = "setHours";
            break;
         case 38:
            var3 = 4;
            var2 = "setUTCHours";
            break;
         case 39:
            var3 = 1;
            var2 = "setDate";
            break;
         case 40:
            var3 = 1;
            var2 = "setUTCDate";
            break;
         case 41:
            var3 = 2;
            var2 = "setMonth";
            break;
         case 42:
            var3 = 2;
            var2 = "setUTCMonth";
            break;
         case 43:
            var3 = 3;
            var2 = "setFullYear";
            break;
         case 44:
            var3 = 3;
            var2 = "setUTCFullYear";
            break;
         case 45:
            var3 = 1;
            var2 = "setYear";
            break;
         case 46:
            var3 = 0;
            var2 = "toISOString";
            break;
         case 47:
            var3 = 1;
            var2 = "toJSON";
            break;
         default:
            throw new IllegalArgumentException(String.valueOf(var1));
      }

      this.initPrototypeMethod(DATE_TAG, var1, var2, var3);
   }

   @Override
   public Object execIdCall(IdFunctionObject var1, Context var2, Scriptable var3, Scriptable var4, Object[] var5) {
      if (!var1.hasTag(DATE_TAG)) {
         return super.execIdCall(var1, var2, var3, var4, var5);
      }

      int var6 = var1.methodId();
      switch (var6) {
         case -3:
            return ScriptRuntime.wrapNumber(now());
         case -2:
            String var15 = ScriptRuntime.toString(var5, 0);
            return ScriptRuntime.wrapNumber(date_parseString(var2, var15));
         case -1:
            return ScriptRuntime.wrapNumber(jsStaticFunction_UTC(var5));
         case 1:
            if (var4 != null) {
               return date_format(var2, now(), 2);
            }

            return jsConstructor(var2, var5);
         case 47:
            String var14 = "toISOString";
            Scriptable var23 = ScriptRuntime.toObject(var2, var3, var4);
            Object var9 = ScriptRuntime.toPrimitive(var23, ScriptRuntime.NumberClass);
            if (var9 instanceof Number) {
               double var25 = ((Number)var9).doubleValue();
               if (Double.isNaN(var25) || Double.isInfinite(var25)) {
                  return null;
               }
            }

            Object var26 = ScriptableObject.getProperty(var23, "toISOString");
            if (var26 == NOT_FOUND) {
               throw ScriptRuntime.typeErrorById("msg.function.not.found.in", "toISOString", ScriptRuntime.toString(var23));
            } else if (!(var26 instanceof Callable)) {
               throw ScriptRuntime.typeErrorById("msg.isnt.function.in", "toISOString", ScriptRuntime.toString(var23), ScriptRuntime.toString(var26));
            } else {
               Object var11 = ((Callable)var26).call(var2, var3, var23, ScriptRuntime.emptyArgs);
               if (!ScriptRuntime.isPrimitive(var11)) {
                  throw ScriptRuntime.typeErrorById("msg.toisostring.must.return.primitive", ScriptRuntime.toString(var11));
               }

               return var11;
            }
         default:
            NativeDate var7 = ensureType(var4, NativeDate.class, var1);
            double var8 = var7.date;
            switch (var6) {
               case 2:
               case 3:
               case 4:
                  if (!Double.isNaN(var8)) {
                     return date_format(var2, var8, var6);
                  }

                  return "Invalid Date";
               case 5:
               case 6:
               case 7:
                  if (!Double.isNaN(var8)) {
                     return toLocale_helper(var8, var6);
                  }

                  return "Invalid Date";
               case 8:
                  if (!Double.isNaN(var8)) {
                     return js_toUTCString(var8);
                  }

                  return "Invalid Date";
               case 9:
                  return "(new Date(" + ScriptRuntime.toString(var8) + "))";
               case 10:
               case 11:
                  return ScriptRuntime.wrapNumber(var8);
               case 12:
               case 13:
               case 14:
                  if (!Double.isNaN(var8)) {
                     if (var6 != 14) {
                        var8 = LocalTime(var2, var8);
                     }

                     var8 = YearFromTime(var8);
                     if (var6 == 12) {
                        if (var2.hasFeature(1)) {
                           if (1900.0 <= var8 && var8 < 2000.0) {
                              var8 -= 1900.0;
                           }
                        } else {
                           var8 -= 1900.0;
                        }
                     }
                  }

                  return ScriptRuntime.wrapNumber(var8);
               case 15:
               case 16:
                  if (!Double.isNaN(var8)) {
                     if (var6 == 15) {
                        var8 = LocalTime(var2, var8);
                     }

                     var8 = MonthFromTime(var8);
                  }

                  return ScriptRuntime.wrapNumber(var8);
               case 17:
               case 18:
                  if (!Double.isNaN(var8)) {
                     if (var6 == 17) {
                        var8 = LocalTime(var2, var8);
                     }

                     var8 = DateFromTime(var8);
                  }

                  return ScriptRuntime.wrapNumber(var8);
               case 19:
               case 20:
                  if (!Double.isNaN(var8)) {
                     if (var6 == 19) {
                        var8 = LocalTime(var2, var8);
                     }

                     var8 = WeekDay(var8);
                  }

                  return ScriptRuntime.wrapNumber(var8);
               case 21:
               case 22:
                  if (!Double.isNaN(var8)) {
                     if (var6 == 21) {
                        var8 = LocalTime(var2, var8);
                     }

                     var8 = HourFromTime(var8);
                  }

                  return ScriptRuntime.wrapNumber(var8);
               case 23:
               case 24:
                  if (!Double.isNaN(var8)) {
                     if (var6 == 23) {
                        var8 = LocalTime(var2, var8);
                     }

                     var8 = MinFromTime(var8);
                  }

                  return ScriptRuntime.wrapNumber(var8);
               case 25:
               case 26:
                  if (!Double.isNaN(var8)) {
                     if (var6 == 25) {
                        var8 = LocalTime(var2, var8);
                     }

                     var8 = SecFromTime(var8);
                  }

                  return ScriptRuntime.wrapNumber(var8);
               case 27:
               case 28:
                  if (!Double.isNaN(var8)) {
                     if (var6 == 27) {
                        var8 = LocalTime(var2, var8);
                     }

                     var8 = msFromTime(var8);
                  }

                  return ScriptRuntime.wrapNumber(var8);
               case 29:
                  if (!Double.isNaN(var8)) {
                     var8 = (var8 - LocalTime(var2, var8)) / 60000.0;
                  }

                  return ScriptRuntime.wrapNumber(var8);
               case 30:
                  var8 = TimeClip(ScriptRuntime.toNumber(var5, 0));
                  var7.date = var8;
                  return ScriptRuntime.wrapNumber(var8);
               case 31:
               case 32:
               case 33:
               case 34:
               case 35:
               case 36:
               case 37:
               case 38:
                  var8 = makeTime(var2, var8, var5, var6);
                  var7.date = var8;
                  return ScriptRuntime.wrapNumber(var8);
               case 39:
               case 40:
               case 41:
               case 42:
               case 43:
               case 44:
                  var8 = makeDate(var2, var8, var5, var6);
                  var7.date = var8;
                  return ScriptRuntime.wrapNumber(var8);
               case 45:
                  double var24 = ScriptRuntime.toNumber(var5, 0);
                  if (!Double.isNaN(var24) && !Double.isInfinite(var24)) {
                     if (Double.isNaN(var8)) {
                        var8 = 0.0;
                     } else {
                        var8 = LocalTime(var2, var8);
                     }

                     if (var24 >= 0.0 && var24 <= 99.0) {
                        var24 += 1900.0;
                     }

                     double var12 = MakeDay(var24, MonthFromTime(var8), DateFromTime(var8));
                     var8 = MakeDate(var12, TimeWithinDay(var8));
                     var8 = internalUTC(var2, var8);
                     var8 = TimeClip(var8);
                  } else {
                     var8 = Double.NaN;
                  }

                  var7.date = var8;
                  return ScriptRuntime.wrapNumber(var8);
               case 46:
                  if (!Double.isNaN(var8)) {
                     return js_toISOString(var8);
                  }

                  String var10 = ScriptRuntime.getMessageById("msg.invalid.date");
                  throw ScriptRuntime.rangeError(var10);
               default:
                  throw new IllegalArgumentException(String.valueOf(var6));
            }
      }
   }

   private static double Day(double var0) {
      return Math.floor(var0 / 8.64E7);
   }

   private static double TimeWithinDay(double var0) {
      double var2 = var0 % 8.64E7;
      if (var2 < 0.0) {
         var2 += 8.64E7;
      }

      return var2;
   }

   private static boolean IsLeapYear(int var0) {
      return var0 % 4 == 0 && (var0 % 100 != 0 || var0 % 400 == 0);
   }

   private static double DayFromYear(double var0) {
      return 365.0 * (var0 - 1970.0) + Math.floor((var0 - 1969.0) / 4.0) - Math.floor((var0 - 1901.0) / 100.0) + Math.floor((var0 - 1601.0) / 400.0);
   }

   private static double TimeFromYear(double var0) {
      return DayFromYear(var0) * 8.64E7;
   }

   private static int YearFromTime(double var0) {
      if (!Double.isInfinite(var0) && !Double.isNaN(var0)) {
         double var2 = Math.floor(var0 / 3.1556952E10) + 1970.0;
         double var4 = TimeFromYear(var2);
         if (var4 > var0) {
            var2--;
         } else if (var4 + 8.64E7 * DaysInYear(var2) <= var0) {
            var2++;
         }

         return (int)var2;
      } else {
         return 0;
      }
   }

   private static double DayFromMonth(int var0, int var1) {
      int var2 = var0 * 30;
      if (var0 >= 7) {
         var2 += var0 / 2 - 1;
      } else if (var0 >= 2) {
         var2 += (var0 - 1) / 2 - 1;
      } else {
         var2 += var0;
      }

      if (var0 >= 2 && IsLeapYear(var1)) {
         var2++;
      }

      return var2;
   }

   private static double DaysInYear(double var0) {
      if (!Double.isInfinite(var0) && !Double.isNaN(var0)) {
         return IsLeapYear((int)var0) ? 366.0 : 365.0;
      } else {
         return Double.NaN;
      }
   }

   private static int DaysInMonth(int var0, int var1) {
      if (var1 == 2) {
         return IsLeapYear(var0) ? 29 : 28;
      } else {
         return var1 >= 8 ? 31 - (var1 & 1) : 30 + (var1 & 1);
      }
   }

   private static int MonthFromTime(double var0) {
      int var2 = YearFromTime(var0);
      int var3 = (int)(Day(var0) - DayFromYear(var2));
      var3 -= 59;
      if (var3 < 0) {
         return var3 < -28 ? 0 : 1;
      }

      if (IsLeapYear(var2)) {
         if (var3 == 0) {
            return 1;
         }

         var3--;
      }

      int var4 = var3 / 30;
      short var5;
      switch (var4) {
         case 0:
            return 2;
         case 1:
            var5 = 31;
            break;
         case 2:
            var5 = 61;
            break;
         case 3:
            var5 = 92;
            break;
         case 4:
            var5 = 122;
            break;
         case 5:
            var5 = 153;
            break;
         case 6:
            var5 = 184;
            break;
         case 7:
            var5 = 214;
            break;
         case 8:
            var5 = 245;
            break;
         case 9:
            var5 = 275;
            break;
         case 10:
            return 11;
         default:
            throw Kit.codeBug();
      }

      return var3 >= var5 ? var4 + 2 : var4 + 1;
   }

   private static int DateFromTime(double var0) {
      int var2 = YearFromTime(var0);
      int var3 = (int)(Day(var0) - DayFromYear(var2));
      var3 -= 59;
      if (var3 < 0) {
         return var3 < -28 ? var3 + 31 + 28 + 1 : var3 + 28 + 1;
      }

      if (IsLeapYear(var2)) {
         if (var3 == 0) {
            return 29;
         }

         var3--;
      }

      byte var4;
      short var5;
      switch (var3 / 30) {
         case 0:
            return var3 + 1;
         case 1:
            var4 = 31;
            var5 = 31;
            break;
         case 2:
            var4 = 30;
            var5 = 61;
            break;
         case 3:
            var4 = 31;
            var5 = 92;
            break;
         case 4:
            var4 = 30;
            var5 = 122;
            break;
         case 5:
            var4 = 31;
            var5 = 153;
            break;
         case 6:
            var4 = 31;
            var5 = 184;
            break;
         case 7:
            var4 = 30;
            var5 = 214;
            break;
         case 8:
            var4 = 31;
            var5 = 245;
            break;
         case 9:
            var4 = 30;
            var5 = 275;
            break;
         case 10:
            return var3 - 275 + 1;
         default:
            throw Kit.codeBug();
      }

      var3 -= var5;
      if (var3 < 0) {
         var3 += var4;
      }

      return var3 + 1;
   }

   private static int WeekDay(double var0) {
      double var2 = Day(var0) + 4.0;
      var2 %= 7.0;
      if (var2 < 0.0) {
         var2 += 7.0;
      }

      return (int)var2;
   }

   private static double now() {
      return System.currentTimeMillis();
   }

   private static double DaylightSavingTA(Context var0, double var1) {
      if (var1 < 0.0) {
         int var3 = EquivalentYear(YearFromTime(var1));
         double var4 = MakeDay(var3, MonthFromTime(var1), DateFromTime(var1));
         var1 = MakeDate(var4, TimeWithinDay(var1));
      }

      Date var6 = new Date((long)var1);
      return var0.getTimeZone().inDaylightTime(var6) ? 3600000.0 : 0.0;
   }

   private static int EquivalentYear(int var0) {
      int var1 = (int)DayFromYear(var0) + 4;
      var1 %= 7;
      if (var1 < 0) {
         var1 += 7;
      }

      if (IsLeapYear(var0)) {
         switch (var1) {
            case 0:
               return 1984;
            case 1:
               return 1996;
            case 2:
               return 1980;
            case 3:
               return 1992;
            case 4:
               return 1976;
            case 5:
               return 1988;
            case 6:
               return 1972;
         }
      } else {
         switch (var1) {
            case 0:
               return 1978;
            case 1:
               return 1973;
            case 2:
               return 1985;
            case 3:
               return 1986;
            case 4:
               return 1981;
            case 5:
               return 1971;
            case 6:
               return 1977;
         }
      }

      throw Kit.codeBug();
   }

   private static double LocalTime(Context var0, double var1) {
      return var1 + var0.getTimeZone().getRawOffset() + DaylightSavingTA(var0, var1);
   }

   private static double internalUTC(Context var0, double var1) {
      double var3 = var1 - var0.getTimeZone().getRawOffset();
      return var3 - DaylightSavingTA(var0, var3);
   }

   private static int HourFromTime(double var0) {
      double var2 = Math.floor(var0 / 3600000.0) % 24.0;
      if (var2 < 0.0) {
         var2 += 24.0;
      }

      return (int)var2;
   }

   private static int MinFromTime(double var0) {
      double var2 = Math.floor(var0 / 60000.0) % 60.0;
      if (var2 < 0.0) {
         var2 += 60.0;
      }

      return (int)var2;
   }

   private static int SecFromTime(double var0) {
      double var2 = Math.floor(var0 / 1000.0) % 60.0;
      if (var2 < 0.0) {
         var2 += 60.0;
      }

      return (int)var2;
   }

   private static int msFromTime(double var0) {
      double var2 = var0 % 1000.0;
      if (var2 < 0.0) {
         var2 += 1000.0;
      }

      return (int)var2;
   }

   private static double MakeTime(double var0, double var2, double var4, double var6) {
      return ((var0 * 60.0 + var2) * 60.0 + var4) * 1000.0 + var6;
   }

   private static double MakeDay(double var0, double var2, double var4) {
      var0 += Math.floor(var2 / 12.0);
      var2 %= 12.0;
      if (var2 < 0.0) {
         var2 += 12.0;
      }

      double var6 = Math.floor(TimeFromYear(var0) / 8.64E7);
      double var8 = DayFromMonth((int)var2, (int)var0);
      return var6 + var8 + var4 - 1.0;
   }

   private static double MakeDate(double var0, double var2) {
      return var0 * 8.64E7 + var2;
   }

   private static double TimeClip(double var0) {
      if (Double.isNaN(var0) || var0 == Double.POSITIVE_INFINITY || var0 == Double.NEGATIVE_INFINITY || Math.abs(var0) > 8.64E15) {
         return Double.NaN;
      } else {
         return var0 > 0.0 ? Math.floor(var0 + 0.0) : Math.ceil(var0 + 0.0);
      }
   }

   private static double date_msecFromDate(double var0, double var2, double var4, double var6, double var8, double var10, double var12) {
      double var14 = MakeDay(var0, var2, var4);
      double var16 = MakeTime(var6, var8, var10, var12);
      return MakeDate(var14, var16);
   }

   private static double date_msecFromArgs(Object[] var0) {
      double[] var1 = new double[7];

      for (int var2 = 0; var2 < 7; var2++) {
         if (var2 < var0.length) {
            double var3 = ScriptRuntime.toNumber(var0[var2]);
            if (Double.isNaN(var3) || Double.isInfinite(var3)) {
               return Double.NaN;
            }

            var1[var2] = ScriptRuntime.toInteger(var0[var2]);
         } else if (var2 == 2) {
            var1[var2] = 1.0;
         } else {
            var1[var2] = 0.0;
         }
      }

      if (var1[0] >= 0.0 && var1[0] <= 99.0) {
         var1[0] += 1900.0;
      }

      return date_msecFromDate(var1[0], var1[1], var1[2], var1[3], var1[4], var1[5], var1[6]);
   }

   private static double jsStaticFunction_UTC(Object[] var0) {
      return var0.length == 0 ? Double.NaN : TimeClip(date_msecFromArgs(var0));
   }

   private static double parseISOString(Context var0, String var1) {
      byte var2 = -1;
      boolean var3 = false;
      boolean var4 = true;
      byte var5 = 2;
      byte var6 = 3;
      byte var7 = 4;
      byte var8 = 5;
      byte var9 = 6;
      byte var10 = 7;
      byte var11 = 8;
      byte var12 = 0;
      int[] var13 = new int[]{1970, 1, 1, 0, 0, 0, 0, -1, -1};
      boolean var14 = false;
      byte var15 = 4;
      byte var16 = 1;
      byte var17 = 1;
      int var18 = 0;
      int var19 = var1.length();
      if (var19 != 0) {
         char var20 = var1.charAt(0);
         if (var20 == '+' || var20 == '-') {
            var18++;
            var15 = 6;
            var16 = (byte)(var20 == '-' ? -1 : 1);
         } else if (var20 == 'T') {
            var18++;
            var12 = 3;
         }
      }

      label195:
      while (var12 != -1) {
         int var31 = var18 + (var12 == 0 ? var15 : (var12 == 6 ? 3 : 2));
         if (var31 > var19) {
            var12 = -1;
            break;
         }

         int var21 = 0;

         while (var18 < var31) {
            char var22 = var1.charAt(var18);
            if (var22 < '0' || var22 > '9') {
               var12 = -1;
               break label195;
            }

            var21 = 10 * var21 + (var22 - '0');
            var18++;
         }

         var13[var12] = var21;
         if (var18 == var19) {
            switch (var12) {
               case 3:
               case 7:
                  var12 = -1;
               default:
                  break label195;
            }
         }

         char var34 = var1.charAt(var18++);
         if (var34 == 'Z') {
            var13[7] = 0;
            var13[8] = 0;
            switch (var12) {
               case 4:
               case 5:
               case 6:
                  break label195;
               default:
                  var12 = -1;
                  break label195;
            }
         }

         switch (var12) {
            case 0:
            case 1:
               var12 = (byte)(var34 == '-' ? var12 + 1 : (var34 == 'T' ? 3 : -1));
               break;
            case 2:
               var12 = (byte)(var34 == 'T' ? 3 : -1);
               break;
            case 3:
               var12 = (byte)(var34 == ':' ? 4 : -1);
               var14 = true;
               break;
            case 4:
               var12 = (byte)(var34 == ':' ? 5 : (var34 != '+' && var34 != '-' ? -1 : 7));
               break;
            case 5:
               var12 = (byte)(var34 == '.' ? 6 : (var34 != '+' && var34 != '-' ? -1 : 7));
               break;
            case 6:
               var12 = (byte)(var34 != '+' && var34 != '-' ? -1 : 7);
               break;
            case 7:
               if (var34 != ':') {
                  var18--;
               }

               var12 = 8;
               break;
            case 8:
               var12 = -1;
         }

         if (var12 == 7) {
            var17 = (byte)(var34 == '-' ? -1 : 1);
         }
      }

      if (var12 != -1 && var18 == var19) {
         int var32 = var13[0];
         int var33 = var13[1];
         int var35 = var13[2];
         int var23 = var13[3];
         int var24 = var13[4];
         int var25 = var13[5];
         int var26 = var13[6];
         int var27 = var13[7];
         int var28 = var13[8];
         if (var32 <= 275943
            && var33 >= 1
            && var33 <= 12
            && var35 >= 1
            && var35 <= DaysInMonth(var32, var33)
            && var23 <= 24
            && (var23 != 24 || var24 <= 0 && var25 <= 0 && var26 <= 0)
            && var24 <= 59
            && var25 <= 59
            && var27 <= 23
            && var28 <= 59) {
            double var29 = date_msecFromDate(var32 * var16, var33 - 1, var35, var23, var24, var25, var26);
            if (var27 == -1) {
               if (var14) {
                  var29 -= var0.getTimeZone().getRawOffset() + DaylightSavingTA(var0, var29);
               }
            } else {
               var29 -= (var27 * 60 + var28) * 60000.0 * var17;
            }

            if (!(var29 < -8.64E15) && !(var29 > 8.64E15)) {
               return var29;
            }
         }
      }

      return Double.NaN;
   }

   private static double date_parseString(Context var0, String var1) {
      double var2 = parseISOString(var0, var1);
      if (!Double.isNaN(var2)) {
         return var2;
      }

      byte var4 = -1;
      int var5 = -1;
      int var6 = -1;
      int var7 = -1;
      int var8 = -1;
      int var9 = -1;
      char var10 = '\u0000';
      char var11 = '\u0000';
      int var12 = 0;
      int var13 = -1;
      double var14 = -1.0;
      char var16 = 0;
      int var17 = 0;
      boolean var18 = false;
      var17 = var1.length();

      label319:
      while (var12 < var17) {
         var10 = var1.charAt(var12);
         var12++;
         if (var10 > ' ' && var10 != ',' && var10 != '-') {
            if (var10 == '(') {
               int var19 = 1;

               while (var12 < var17) {
                  var10 = var1.charAt(var12);
                  var12++;
                  if (var10 == '(') {
                     var19++;
                  } else if (var10 == ')') {
                     if (--var19 <= 0) {
                        break;
                     }
                  }
               }
            } else if ('0' > var10 || var10 > '9') {
               if (var10 != '/' && var10 != ':' && var10 != '+' && var10 != '-') {
                  int var32 = var12 - 1;

                  while (var12 < var17) {
                     var10 = var1.charAt(var12);
                     if (('A' > var10 || var10 > 'Z') && ('a' > var10 || var10 > 'z')) {
                        break;
                     }

                     var12++;
                  }

                  int var20 = var12 - var32;
                  if (var20 < 2) {
                     return Double.NaN;
                  }

                  String var21 = "am;pm;monday;tuesday;wednesday;thursday;friday;saturday;sunday;january;february;march;april;may;june;july;august;september;october;november;december;gmt;ut;utc;est;edt;cst;cdt;mst;mdt;pst;pdt;";
                  int var22 = 0;
                  int var23 = 0;

                  while (true) {
                     int var24 = var21.indexOf(59, var23);
                     if (var24 < 0) {
                        return Double.NaN;
                     }

                     if (var21.regionMatches(true, var23, var1, var32, var20)) {
                        if (var22 < 2) {
                           if (var7 > 12 || var7 < 0) {
                              return Double.NaN;
                           }

                           if (var22 == 0) {
                              if (var7 == 12) {
                                 var7 = 0;
                              }
                           } else if (var7 != 12) {
                              var7 += 12;
                           }
                           break;
                        }

                        var22 -= 2;
                        if (var22 >= 7) {
                           var22 -= 7;
                           if (var22 < 12) {
                              if (var5 >= 0) {
                                 return Double.NaN;
                              }

                              var5 = var22;
                           } else {
                              var22 -= 12;
                              switch (var22) {
                                 case 0:
                                    var14 = 0.0;
                                    continue label319;
                                 case 1:
                                    var14 = 0.0;
                                    continue label319;
                                 case 2:
                                    var14 = 0.0;
                                    continue label319;
                                 case 3:
                                    var14 = 300.0;
                                    continue label319;
                                 case 4:
                                    var14 = 240.0;
                                    continue label319;
                                 case 5:
                                    var14 = 360.0;
                                    continue label319;
                                 case 6:
                                    var14 = 300.0;
                                    continue label319;
                                 case 7:
                                    var14 = 420.0;
                                    continue label319;
                                 case 8:
                                    var14 = 360.0;
                                    continue label319;
                                 case 9:
                                    var14 = 480.0;
                                    continue label319;
                                 case 10:
                                    var14 = 420.0;
                                    continue label319;
                                 default:
                                    Kit.codeBug();
                              }
                           }
                        }
                        break;
                     }

                     var23 = var24 + 1;
                     var22++;
                  }
               } else {
                  var16 = var10;
               }
            } else {
               var13 = var10 - '0';

               while (var12 < var17 && '0' <= (var10 = var1.charAt(var12)) && var10 <= '9') {
                  var13 = var13 * 10 + var10 - 48;
                  var12++;
               }

               if (var16 != '+' && var16 != '-') {
                  if (var13 < 70 && (var16 != '/' || var5 < 0 || var6 < 0 || var4 >= 0)) {
                     if (var10 == ':') {
                        if (var7 < 0) {
                           var7 = var13;
                        } else {
                           if (var8 >= 0) {
                              return Double.NaN;
                           }

                           var8 = var13;
                        }
                     } else if (var10 == '/') {
                        if (var5 < 0) {
                           var5 = var13 - 1;
                        } else {
                           if (var6 >= 0) {
                              return Double.NaN;
                           }

                           var6 = var13;
                        }
                     } else {
                        if (var12 < var17 && var10 != ',' && var10 > ' ' && var10 != '-') {
                           return Double.NaN;
                        }

                        if (var18 && var13 < 60) {
                           if (var14 < 0.0) {
                              var14 -= var13;
                           } else {
                              var14 += var13;
                           }
                        } else if (var7 >= 0 && var8 < 0) {
                           var8 = var13;
                        } else if (var8 >= 0 && var9 < 0) {
                           var9 = var13;
                        } else {
                           if (var6 >= 0) {
                              return Double.NaN;
                           }

                           var6 = var13;
                        }
                     }
                  } else {
                     if (var4 >= 0) {
                        return Double.NaN;
                     }

                     if (var10 > ' ' && var10 != ',' && var10 != '/' && var12 < var17) {
                        return Double.NaN;
                     }

                     var4 = (byte)(var13 < 100 ? var13 + 1900 : var13);
                  }
               } else {
                  var18 = true;
                  if (var13 < 24) {
                     var13 *= 60;
                  } else {
                     var13 = var13 % 100 + var13 / 100 * 60;
                  }

                  if (var16 == '+') {
                     var13 = -var13;
                  }

                  if (var14 != 0.0 && var14 != -1.0) {
                     return Double.NaN;
                  }

                  var14 = var13;
               }

               var16 = 0;
            }
         } else if (var12 < var17) {
            var11 = var1.charAt(var12);
            if (var10 == '-' && '0' <= var11 && var11 <= '9') {
               var16 = var10;
            }
         }
      }

      if (var4 >= 0 && var5 >= 0 && var6 >= 0) {
         if (var9 < 0) {
            var9 = 0;
         }

         if (var8 < 0) {
            var8 = 0;
         }

         if (var7 < 0) {
            var7 = 0;
         }

         double var33 = date_msecFromDate(var4, var5, var6, var7, var8, var9, 0.0);
         return var14 == -1.0 ? internalUTC(var0, var33) : var33 + var14 * 60000.0;
      } else {
         return Double.NaN;
      }
   }

   private static String date_format(Context var0, double var1, int var3) {
      StringBuilder var4 = new StringBuilder(60);
      double var5 = LocalTime(var0, var1);
      if (var3 != 3) {
         appendWeekDayName(var4, WeekDay(var5));
         var4.append(' ');
         appendMonthName(var4, MonthFromTime(var5));
         var4.append(' ');
         append0PaddedUint(var4, DateFromTime(var5), 2);
         var4.append(' ');
         int var7 = YearFromTime(var5);
         if (var7 < 0) {
            var4.append('-');
            var7 = -var7;
         }

         append0PaddedUint(var4, var7, 4);
         if (var3 != 4) {
            var4.append(' ');
         }
      }

      if (var3 != 4) {
         append0PaddedUint(var4, HourFromTime(var5), 2);
         var4.append(':');
         append0PaddedUint(var4, MinFromTime(var5), 2);
         var4.append(':');
         append0PaddedUint(var4, SecFromTime(var5), 2);
         int var14 = (int)Math.floor((var0.getTimeZone().getRawOffset() + DaylightSavingTA(var0, var1)) / 60000.0);
         int var8 = var14 / 60 * 100 + var14 % 60;
         if (var8 > 0) {
            var4.append(" GMT+");
         } else {
            var4.append(" GMT-");
            var8 = -var8;
         }

         append0PaddedUint(var4, var8, 4);
         if (var1 < 0.0) {
            int var9 = EquivalentYear(YearFromTime(var5));
            double var10 = MakeDay(var9, MonthFromTime(var1), DateFromTime(var1));
            var1 = MakeDate(var10, TimeWithinDay(var1));
         }

         var4.append(" (");
         Date var15 = new Date((long)var1);
         synchronized (timeZoneFormatter) {
            var4.append(timeZoneFormatter.format(var15));
         }

         var4.append(')');
      }

      return var4.toString();
   }

   private static Object jsConstructor(Context var0, Object[] var1) {
      NativeDate var2 = new NativeDate();
      if (var1.length == 0) {
         var2.date = now();
         return var2;
      }

      if (var1.length == 1) {
         Object var6 = var1[0];
         if (var6 instanceof NativeDate) {
            var2.date = ((NativeDate)var6).date;
            return var2;
         }

         if (var6 instanceof Scriptable) {
            var6 = ((Scriptable)var6).getDefaultValue(null);
         }

         double var4;
         if (var6 instanceof CharSequence) {
            var4 = date_parseString(var0, var6.toString());
         } else {
            var4 = ScriptRuntime.toNumber(var6);
         }

         var2.date = TimeClip(var4);
         return var2;
      } else {
         double var3 = date_msecFromArgs(var1);
         if (!Double.isNaN(var3) && !Double.isInfinite(var3)) {
            var3 = TimeClip(internalUTC(var0, var3));
         }

         var2.date = var3;
         return var2;
      }
   }

   private static String toLocale_helper(double var0, int var2) {
      DateFormat var3;
      switch (var2) {
         case 5:
            var3 = localeDateTimeFormatter;
            break;
         case 6:
            var3 = localeTimeFormatter;
            break;
         case 7:
            var3 = localeDateFormatter;
            break;
         default:
            throw new AssertionError();
      }

      synchronized (var3) {
         return var3.format(new Date((long)var0));
      }
   }

   private static String js_toUTCString(double var0) {
      StringBuilder var2 = new StringBuilder(60);
      appendWeekDayName(var2, WeekDay(var0));
      var2.append(", ");
      append0PaddedUint(var2, DateFromTime(var0), 2);
      var2.append(' ');
      appendMonthName(var2, MonthFromTime(var0));
      var2.append(' ');
      int var3 = YearFromTime(var0);
      if (var3 < 0) {
         var2.append('-');
         var3 = -var3;
      }

      append0PaddedUint(var2, var3, 4);
      var2.append(' ');
      append0PaddedUint(var2, HourFromTime(var0), 2);
      var2.append(':');
      append0PaddedUint(var2, MinFromTime(var0), 2);
      var2.append(':');
      append0PaddedUint(var2, SecFromTime(var0), 2);
      var2.append(" GMT");
      return var2.toString();
   }

   private static String js_toISOString(double var0) {
      StringBuilder var2 = new StringBuilder(27);
      int var3 = YearFromTime(var0);
      if (var3 < 0) {
         var2.append('-');
         append0PaddedUint(var2, -var3, 6);
      } else if (var3 > 9999) {
         var2.append('+');
         append0PaddedUint(var2, var3, 6);
      } else {
         append0PaddedUint(var2, var3, 4);
      }

      var2.append('-');
      append0PaddedUint(var2, MonthFromTime(var0) + 1, 2);
      var2.append('-');
      append0PaddedUint(var2, DateFromTime(var0), 2);
      var2.append('T');
      append0PaddedUint(var2, HourFromTime(var0), 2);
      var2.append(':');
      append0PaddedUint(var2, MinFromTime(var0), 2);
      var2.append(':');
      append0PaddedUint(var2, SecFromTime(var0), 2);
      var2.append('.');
      append0PaddedUint(var2, msFromTime(var0), 3);
      var2.append('Z');
      return var2.toString();
   }

   private static void append0PaddedUint(StringBuilder var0, int var1, int var2) {
      if (var1 < 0) {
         Kit.codeBug();
      }

      int var3 = 1;
      var2--;
      if (var1 >= 10) {
         if (var1 < 1000000000) {
            while (true) {
               int var4 = var3 * 10;
               if (var1 < var4) {
                  break;
               }

               var2--;
               var3 = var4;
            }
         } else {
            var2 -= 9;
            var3 = 1000000000;
         }
      }

      while (var2 > 0) {
         var0.append('0');
         var2--;
      }

      while (var3 != 1) {
         var0.append((char)(48 + var1 / var3));
         var1 %= var3;
         var3 /= 10;
      }

      var0.append((char)(48 + var1));
   }

   private static void appendMonthName(StringBuilder var0, int var1) {
      String var2 = "JanFebMarAprMayJunJulAugSepOctNovDec";
      var1 *= 3;

      for (int var3 = 0; var3 != 3; var3++) {
         var0.append(var2.charAt(var1 + var3));
      }
   }

   private static void appendWeekDayName(StringBuilder var0, int var1) {
      String var2 = "SunMonTueWedThuFriSat";
      var1 *= 3;

      for (int var3 = 0; var3 != 3; var3++) {
         var0.append(var2.charAt(var1 + var3));
      }
   }

   private static double makeTime(Context var0, double var1, Object[] var3, int var4) {
      if (var3.length == 0) {
         return Double.NaN;
      }

      boolean var6 = true;
      byte var5;
      switch (var4) {
         case 32:
            var6 = false;
         case 31:
            var5 = 1;
            break;
         case 34:
            var6 = false;
         case 33:
            var5 = 2;
            break;
         case 36:
            var6 = false;
         case 35:
            var5 = 3;
            break;
         case 38:
            var6 = false;
         case 37:
            var5 = 4;
            break;
         default:
            throw Kit.codeBug();
      }

      boolean var7 = false;
      int var8 = var3.length < var5 ? var3.length : var5;
      assert var8 <= 4;
      double[] var9 = new double[4];

      for (int var10 = 0; var10 < var8; var10++) {
         double var11 = ScriptRuntime.toNumber(var3[var10]);
         if (!Double.isNaN(var11) && !Double.isInfinite(var11)) {
            var9[var10] = ScriptRuntime.toInteger(var11);
         } else {
            var7 = true;
         }
      }

      if (!var7 && !Double.isNaN(var1)) {
         int var26 = 0;
         int var28 = var8;
         double var20;
         if (var6) {
            var20 = LocalTime(var0, var1);
         } else {
            var20 = var1;
         }

         double var12;
         if (var5 >= 4 && var26 < var28) {
            var12 = var9[var26++];
         } else {
            var12 = HourFromTime(var20);
         }

         double var14;
         if (var5 >= 3 && var26 < var28) {
            var14 = var9[var26++];
         } else {
            var14 = MinFromTime(var20);
         }

         double var16;
         if (var5 >= 2 && var26 < var28) {
            var16 = var9[var26++];
         } else {
            var16 = SecFromTime(var20);
         }

         double var18;
         if (var5 >= 1 && var26 < var28) {
            var18 = var9[var26++];
         } else {
            var18 = msFromTime(var20);
         }

         double var22 = MakeTime(var12, var14, var16, var18);
         double var24 = MakeDate(Day(var20), var22);
         if (var6) {
            var24 = internalUTC(var0, var24);
         }

         return TimeClip(var24);
      } else {
         return Double.NaN;
      }
   }

   private static double makeDate(Context var0, double var1, Object[] var3, int var4) {
      if (var3.length == 0) {
         return Double.NaN;
      }

      boolean var6 = true;
      byte var5;
      switch (var4) {
         case 40:
            var6 = false;
         case 39:
            var5 = 1;
            break;
         case 42:
            var6 = false;
         case 41:
            var5 = 2;
            break;
         case 44:
            var6 = false;
         case 43:
            var5 = 3;
            break;
         default:
            throw Kit.codeBug();
      }

      boolean var7 = false;
      int var8 = var3.length < var5 ? var3.length : var5;
      assert 1 <= var8 && var8 <= 3;
      double[] var9 = new double[3];

      for (int var10 = 0; var10 < var8; var10++) {
         double var11 = ScriptRuntime.toNumber(var3[var10]);
         if (!Double.isNaN(var11) && !Double.isInfinite(var11)) {
            var9[var10] = ScriptRuntime.toInteger(var11);
         } else {
            var7 = true;
         }
      }

      if (var7) {
         return Double.NaN;
      }

      int var22 = 0;
      int var24 = var8;
      double var18;
      if (Double.isNaN(var1)) {
         if (var5 < 3) {
            return Double.NaN;
         }

         var18 = 0.0;
      } else if (var6) {
         var18 = LocalTime(var0, var1);
      } else {
         var18 = var1;
      }

      double var12;
      if (var5 >= 3 && var22 < var24) {
         var12 = var9[var22++];
      } else {
         var12 = YearFromTime(var18);
      }

      double var14;
      if (var5 >= 2 && var22 < var24) {
         var14 = var9[var22++];
      } else {
         var14 = MonthFromTime(var18);
      }

      double var16;
      if (var5 >= 1 && var22 < var24) {
         var16 = var9[var22++];
      } else {
         var16 = DateFromTime(var18);
      }

      var16 = MakeDay(var12, var14, var16);
      double var20 = MakeDate(var16, TimeWithinDay(var18));
      if (var6) {
         var20 = internalUTC(var0, var20);
      }

      return TimeClip(var20);
   }

   @Override
   protected int findPrototypeId(String var1) {
      byte var2;
      switch (var1) {
         case "constructor":
            var2 = 1;
            break;
         case "toString":
            var2 = 2;
            break;
         case "toTimeString":
            var2 = 3;
            break;
         case "toDateString":
            var2 = 4;
            break;
         case "toLocaleString":
            var2 = 5;
            break;
         case "toLocaleTimeString":
            var2 = 6;
            break;
         case "toLocaleDateString":
            var2 = 7;
            break;
         case "toUTCString":
            var2 = 8;
            break;
         case "toSource":
            var2 = 9;
            break;
         case "valueOf":
            var2 = 10;
            break;
         case "getTime":
            var2 = 11;
            break;
         case "getYear":
            var2 = 12;
            break;
         case "getFullYear":
            var2 = 13;
            break;
         case "getUTCFullYear":
            var2 = 14;
            break;
         case "getMonth":
            var2 = 15;
            break;
         case "getUTCMonth":
            var2 = 16;
            break;
         case "getDate":
            var2 = 17;
            break;
         case "getUTCDate":
            var2 = 18;
            break;
         case "getDay":
            var2 = 19;
            break;
         case "getUTCDay":
            var2 = 20;
            break;
         case "getHours":
            var2 = 21;
            break;
         case "getUTCHours":
            var2 = 22;
            break;
         case "getMinutes":
            var2 = 23;
            break;
         case "getUTCMinutes":
            var2 = 24;
            break;
         case "getSeconds":
            var2 = 25;
            break;
         case "getUTCSeconds":
            var2 = 26;
            break;
         case "getMilliseconds":
            var2 = 27;
            break;
         case "getUTCMilliseconds":
            var2 = 28;
            break;
         case "getTimezoneOffset":
            var2 = 29;
            break;
         case "setTime":
            var2 = 30;
            break;
         case "setMilliseconds":
            var2 = 31;
            break;
         case "setUTCMilliseconds":
            var2 = 32;
            break;
         case "setSeconds":
            var2 = 33;
            break;
         case "setUTCSeconds":
            var2 = 34;
            break;
         case "setMinutes":
            var2 = 35;
            break;
         case "setUTCMinutes":
            var2 = 36;
            break;
         case "setHours":
            var2 = 37;
            break;
         case "setUTCHours":
            var2 = 38;
            break;
         case "setDate":
            var2 = 39;
            break;
         case "setUTCDate":
            var2 = 40;
            break;
         case "setMonth":
            var2 = 41;
            break;
         case "setUTCMonth":
            var2 = 42;
            break;
         case "setFullYear":
            var2 = 43;
            break;
         case "setUTCFullYear":
            var2 = 44;
            break;
         case "setYear":
            var2 = 45;
            break;
         case "toISOString":
            var2 = 46;
            break;
         case "toJSON":
            var2 = 47;
            break;
         case "toGMTString":
            var2 = 8;
            break;
         default:
            var2 = 0;
      }

      return var2;
   }
}
