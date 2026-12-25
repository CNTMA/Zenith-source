package org.luaj.vm2.lib;

import java.io.IOException;
import java.time.format.TextStyle;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.luaj.vm2.Buffer;
import org.luaj.vm2.Globals;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.Varargs;

public class OsLib extends TwoArgFunction {
   public static final String TMP_PREFIX = ".luaj";
   public static final String TMP_SUFFIX = "tmp";
   private static final int CLOCK = 0;
   private static final int DATE = 1;
   private static final int DIFFTIME = 2;
   private static final int EXECUTE = 3;
   private static final int EXIT = 4;
   private static final int GETENV = 5;
   private static final int REMOVE = 6;
   private static final int RENAME = 7;
   private static final int SETLOCALE = 8;
   private static final int TIME = 9;
   private static final int TMPNAME = 10;
   private static final String[] NAMES = new String[]{
      "clock", "date", "difftime", "execute", "exit", "getenv", "remove", "rename", "setlocale", "time", "tmpname"
   };
   private static final long t0 = System.currentTimeMillis();
   private static long tmpnames = t0;
   protected Globals globals;
   private static final String[] WeekdayNameAbbrev = new String[]{"Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};
   private static final String[] WeekdayName = new String[]{"Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"};
   private static final String[] MonthNameAbbrev = new String[]{"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
   private static final String[] MonthName = new String[]{
      "January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"
   };
   private static final Map<String, OsLib.DateConversion> CONVERTERS = new HashMap<>();

   @Override
   public LuaValue call(LuaValue var1, LuaValue var2) {
      this.globals = var2.checkglobals();
      LuaTable var3 = new LuaTable();

      for (int var4 = 0; var4 < NAMES.length; var4++) {
         var3.set(NAMES[var4], new OsLib.OsLibFunc(var4, NAMES[var4]));
      }

      var2.set("os", var3);
      if (!var2.get("package").isnil()) {
         var2.get("package").get("loaded").set("os", var3);
      }

      return var3;
   }

   protected double clock() {
      return (System.currentTimeMillis() - t0) / 1000.0;
   }

   protected double difftime(double var1, double var3) {
      return var1 - var3;
   }

   private static String date(String var0, long var1) {
      Calendar var3 = Calendar.getInstance();
      var3.setTime(new Date(var1 * 1000L));
      if (var0.startsWith("!")) {
         var1 -= timeZoneOffset(var3);
         var3.setTime(new Date(var1 * 1000L));
         var0 = var0.substring(1);
      }

      byte[] var4 = var0.getBytes();
      int var5 = var4.length;
      Buffer var6 = new Buffer(var5);

      for (int var7 = 0; var7 < var5; var7++) {
         byte var8 = var4[var7];
         switch (var8) {
            case 10:
               var6.append("\n");
               break;
            case 37:
               if (++var7 < var5) {
                  String var9 = Character.toString((char)var4[var7]);
                  if (CONVERTERS.containsKey(var9)) {
                     var6.append(CONVERTERS.get(var9).convert(var3));
                  } else {
                     LuaValue.argerror(1, "invalid conversion specifier '%" + var9 + "'");
                  }
               }
               break;
            default:
               var6.append(var8);
         }
      }

      return var6.tojstring();
   }

   private static Calendar beginningOfYear(Calendar var0) {
      Calendar var1 = Calendar.getInstance();
      var1.setTime(var0.getTime());
      var1.set(2, 0);
      var1.set(5, 1);
      var1.set(11, 0);
      var1.set(12, 0);
      var1.set(13, 0);
      var1.set(14, 0);
      return var1;
   }

   private static int weekNumber(Calendar var0, int var1) {
      Calendar var2 = beginningOfYear(var0);
      var2.set(5, 1 + (var1 + 8 - var2.get(7)) % 7);
      if (var2.after(var0)) {
         var2.set(1, var2.get(1) - 1);
         var2.set(5, 1 + (var1 + 8 - var2.get(7)) % 7);
      }

      long var3 = var0.getTime().getTime() - var2.getTime().getTime();
      return 1 + (int)(var3 / 604800000L);
   }

   private static int timeZoneOffset(Calendar var0) {
      int var1 = (var0.get(11) * 3600 + var0.get(12) * 60 + var0.get(13)) * 1000;
      return var0.getTimeZone().getOffset(1, var0.get(1), var0.get(2), var0.get(5), var0.get(7), var1) / 1000;
   }

   private boolean isDaylightSavingsTime(Calendar var1) {
      return timeZoneOffset(var1) != var1.getTimeZone().getRawOffset() / 1000;
   }

   protected Varargs execute(String var1) {
      return varargsOf(NIL, valueOf("exit"), ONE);
   }

   protected void exit(int var1) {
      System.exit(var1);
   }

   protected String getenv(String var1) {
      return System.getProperty(var1);
   }

   protected void remove(String var1) throws IOException {
      throw new IOException("not implemented");
   }

   protected void rename(String var1, String var2) throws IOException {
      throw new IOException("not implemented");
   }

   protected String setlocale(String var1, String var2) {
      return "C";
   }

   protected long time(LuaTable var1) {
      Date var2;
      if (var1 == null) {
         var2 = new Date();
      } else {
         Calendar var3 = Calendar.getInstance();
         var3.set(1, var1.get("year").checkint());
         var3.set(2, var1.get("month").checkint() - 1);
         var3.set(5, var1.get("day").checkint());
         var3.set(11, var1.get("hour").optint(12));
         var3.set(12, var1.get("min").optint(0));
         var3.set(13, var1.get("sec").optint(0));
         var3.set(14, 0);
         var2 = var3.getTime();
      }

      return var2.getTime() / 1000L;
   }

   protected String tmpname() {
      synchronized (OsLib.class) {
         return ".luaj" + tmpnames++ + "tmp";
      }
   }

   static {
      CONVERTERS.put("%", var0 -> "%");
      CONVERTERS.put("a", var0 -> WeekdayNameAbbrev[var0.get(7) - 1]);
      CONVERTERS.put("A", var0 -> WeekdayName[var0.get(7) - 1]);
      CONVERTERS.put("b", var0 -> MonthNameAbbrev[var0.get(2)]);
      CONVERTERS.put("B", var0 -> MonthName[var0.get(2)]);
      CONVERTERS.put("c", var0 -> date("%a %b %e %H:%M:%S %Y", var0.getTimeInMillis() / 1000L));
      CONVERTERS.put("C", var0 -> String.valueOf(var0.get(1)).substring(0, 2));
      CONVERTERS.put("d", var0 -> String.valueOf(100 + var0.get(5)).substring(1));
      CONVERTERS.put("D", var0 -> date("%m/%d/%y", var0.getTimeInMillis() / 1000L));
      CONVERTERS.put("e", var0 -> String.format("%2d", var0.get(5)));
      CONVERTERS.put("F", var0 -> date("%Y-%m-%d", var0.getTimeInMillis() / 1000L));
      CONVERTERS.put("g", var0 -> String.valueOf(var0.get(1)).substring(2));
      CONVERTERS.put("G", var0 -> String.valueOf(var0.get(1)));
      CONVERTERS.put("h", var0 -> MonthNameAbbrev[var0.get(2)]);
      CONVERTERS.put("H", var0 -> String.valueOf(100 + var0.get(11)).substring(1));
      CONVERTERS.put("I", var0 -> String.valueOf(100 + var0.get(11) % 12).substring(1));
      CONVERTERS.put("j", var0 -> {
         Calendar var1 = beginningOfYear(var0);
         int var2 = (int)((var0.getTimeInMillis() - var1.getTimeInMillis()) / 86400000L);
         return String.valueOf(1001 + var2).substring(1);
      });
      CONVERTERS.put("m", var0 -> String.valueOf(101 + var0.get(2)).substring(1));
      CONVERTERS.put("M", var0 -> String.valueOf(100 + var0.get(12)).substring(1));
      CONVERTERS.put("n", var0 -> "\n");
      CONVERTERS.put("p", var0 -> var0.get(11) < 12 ? "AM" : "PM");
      CONVERTERS.put("r", var0 -> date("%I:%M:%S %p", var0.getTimeInMillis() / 1000L));
      CONVERTERS.put("R", var0 -> date("%H:%M", var0.getTimeInMillis() / 1000L));
      CONVERTERS.put("S", var0 -> String.valueOf(100 + var0.get(13)).substring(1));
      CONVERTERS.put("t", var0 -> "\t");
      CONVERTERS.put("T", var0 -> date("%H:%M:%S", var0.getTimeInMillis() / 1000L));
      CONVERTERS.put("u", var0 -> String.valueOf((var0.get(7) + 6) % 7));
      CONVERTERS.put("U", var0 -> String.valueOf(weekNumber(var0, 0)));
      CONVERTERS.put("V", var0 -> String.valueOf(weekNumber(var0, 0)));
      CONVERTERS.put("w", var0 -> String.valueOf((var0.get(7) + 6) % 7));
      CONVERTERS.put("W", var0 -> String.valueOf(weekNumber(var0, 1)));
      CONVERTERS.put("x", var0 -> date("%m/%d/%y", var0.getTimeInMillis() / 1000L));
      CONVERTERS.put("X", var0 -> date("%H:%M:%S", var0.getTimeInMillis() / 1000L));
      CONVERTERS.put("y", var0 -> String.valueOf(var0.get(1)).substring(2));
      CONVERTERS.put("Y", var0 -> String.valueOf(var0.get(1)));
      CONVERTERS.put("z", var0 -> {
         int var1 = timeZoneOffset(var0) / 60;
         int var2 = Math.abs(var1);
         String var3 = String.valueOf(100 + var2 / 60).substring(1);
         String var4 = String.valueOf(100 + var2 % 60).substring(1);
         return (var1 >= 0 ? "+" : "-") + var3 + var4;
      });
      CONVERTERS.put("Z", var0 -> var0.getTimeZone().toZoneId().getDisplayName(TextStyle.SHORT, Locale.getDefault()));
   }

   interface DateConversion {
      String convert(Calendar var1);
   }

   class OsLibFunc extends VarArgFunction {
      public OsLibFunc(int var2, String var3) {
         this.opcode = var2;
         this.name = var3;
      }

      @Override
      public Varargs invoke(Varargs var1) {
         try {
            switch (this.opcode) {
               case 0:
                  return valueOf(OsLib.this.clock());
               case 1:
                  String var9 = var1.optjstring(1, "%c");
                  long var3 = var1.isnumber(2) ? var1.tolong(2) : OsLib.this.time(null);
                  if (var9.equals("*t")) {
                     Calendar var5 = Calendar.getInstance();
                     var5.setTime(new Date(var3 * 1000L));
                     LuaTable var6 = LuaValue.tableOf();
                     var6.set("year", LuaValue.valueOf(var5.get(1)));
                     var6.set("month", LuaValue.valueOf(var5.get(2) + 1));
                     var6.set("day", LuaValue.valueOf(var5.get(5)));
                     var6.set("hour", LuaValue.valueOf(var5.get(11)));
                     var6.set("min", LuaValue.valueOf(var5.get(12)));
                     var6.set("sec", LuaValue.valueOf(var5.get(13)));
                     var6.set("wday", LuaValue.valueOf(var5.get(7)));
                     var6.set("yday", LuaValue.valueOf(var5.get(6)));
                     var6.set("isdst", LuaValue.valueOf(OsLib.this.isDaylightSavingsTime(var5)));
                     return var6;
                  }

                  return valueOf(OsLib.date(var9, var3 == -1L ? OsLib.this.time(null) : var3));
               case 2:
                  return valueOf(OsLib.this.difftime(var1.checkdouble(1), var1.checkdouble(2)));
               case 3:
                  return OsLib.this.execute(var1.optjstring(1, null));
               case 4:
                  OsLib.this.exit(var1.optint(1, 0));
                  return NONE;
               case 5:
                  String var8 = OsLib.this.getenv(var1.checkjstring(1));
                  return var8 != null ? valueOf(var8) : NIL;
               case 6:
                  OsLib.this.remove(var1.checkjstring(1));
                  return LuaValue.TRUE;
               case 7:
                  OsLib.this.rename(var1.checkjstring(1), var1.checkjstring(2));
                  return LuaValue.TRUE;
               case 8:
                  String var2 = OsLib.this.setlocale(var1.optjstring(1, null), var1.optjstring(2, "all"));
                  return var2 != null ? valueOf(var2) : NIL;
               case 9:
                  return valueOf(OsLib.this.time(var1.opttable(1, null)));
               case 10:
                  return valueOf(OsLib.this.tmpname());
               default:
                  return NONE;
            }
         } catch (IOException var7) {
            return varargsOf(NIL, valueOf(var7.getMessage()));
         }
      }
   }
}
