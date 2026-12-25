package org.zenith.base.figura.lua;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Set;
import java.util.function.Function;
import net.minecraft.class_124;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_310;
import net.minecraft.class_5250;
import net.minecraft.class_2568.class_10613;
import org.luaj.vm2.LuaError;
import org.luaj.vm2.LuaString;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.Varargs;
import org.luaj.vm2.lib.VarArgFunction;
import org.zenith.base.figura.FiguraMod;
import org.zenith.base.figura.runtime.RuntimeDefaults;
import org.zenith.base.figura.utils.ColorUtils;
import org.zenith.base.figura.utils.TextUtils;

public final class FiguraLuaPrinter {
   public static DecimalFormat df;
   private static final Function<FiguraLuaRuntime, LuaValue> PRINT_FUNCTION = runtime -> new VarArgFunction() {
      public Varargs invoke(Varargs args) {
         if (!RuntimeDefaults.LOG_OTHERS.value && !FiguraMod.isLocal(runtime.owner.owner)) {
            return NIL;
         }

         class_5250 text = class_2561.method_43473();

         for (int i = 0; i < args.narg(); i++) {
            text.method_10852(FiguraLuaPrinter.getPrintText(runtime.typeManager, args.arg(i + 1), true, false)).method_27693("\t");
         }

         FiguraLuaPrinter.sendLuaMessage(text, runtime.owner.entityName);
         return LuaValue.valueOf(text.getString());
      }

      public String tojstring() {
         return "function: print";
      }
   };
   private static final Function<FiguraLuaRuntime, LuaValue> PRINT_JSON_FUNCTION = runtime -> new VarArgFunction() {
      public Varargs invoke(Varargs args) {
         if (!RuntimeDefaults.LOG_OTHERS.value && !FiguraMod.isLocal(runtime.owner.owner)) {
            return NIL;
         }

         class_5250 text = class_2561.method_43473();

         for (int i = 0; i < args.narg(); i++) {
            text.method_10852(TextUtils.tryParseJson(args.arg(i + 1).tojstring()));
         }

         FiguraLuaPrinter.sendLuaChatMessage(text);
         return LuaValue.valueOf(text.getString());
      }

      public String tojstring() {
         return "function: printJson";
      }
   };
   private static final Function<FiguraLuaRuntime, LuaValue> PRINT_TABLE_FUNCTION = runtime -> new VarArgFunction() {
      public Varargs invoke(Varargs args) {
         if (!RuntimeDefaults.LOG_OTHERS.value && !FiguraMod.isLocal(runtime.owner.owner)) {
            return NIL;
         }

         boolean silent = false;
         class_5250 text = class_2561.method_43473();
         if (args.narg() > 0) {
            int depth = args.arg(2).isnumber() ? args.arg(2).checkint() : 1;
            text.method_10852(FiguraLuaPrinter.tableToText(runtime.typeManager, args.arg(1), depth, 1, true));
            silent = args.arg(3).isboolean() && args.arg(3).checkboolean();
         }

         if (!silent) {
            FiguraLuaPrinter.sendLuaMessage(text, runtime.owner.entityName);
         }

         return LuaValue.valueOf(text.getString());
      }

      public String tojstring() {
         return "function: printTable";
      }
   };
   private static final LinkedList<class_2561> CHAT_QUEUE = new LinkedList<>();
   private static final int MAX_CHARS_QUEUED = 10000000;
   private static int charsQueued = 0;

   private FiguraLuaPrinter() {
   }

   public static void updateDecimalFormatting() {
      int config = RuntimeDefaults.LOG_NUMBER_LENGTH.value;
      df = new DecimalFormat("0" + (config > 0 ? "." + "#".repeat(config) : ""), DecimalFormatSymbols.getInstance(Locale.US));
      df.setRoundingMode(RoundingMode.DOWN);
   }

   public static void loadPrintFunctions(FiguraLuaRuntime runtime) {
      LuaValue print = PRINT_FUNCTION.apply(runtime);
      runtime.setGlobal("print", print);
      runtime.setGlobal("log", print);
      LuaValue printJson = PRINT_JSON_FUNCTION.apply(runtime);
      runtime.setGlobal("printJson", printJson);
      runtime.setGlobal("logJson", printJson);
      LuaValue printTable = PRINT_TABLE_FUNCTION.apply(runtime);
      runtime.setGlobal("printTable", printTable);
      runtime.setGlobal("logTable", printTable);
   }

   public static void sendLuaMessage(Object message, String owner) {
      class_5250 component = class_2561.method_43473()
         .method_10852(class_2561.method_43470("[lua] ").method_10862(ColorUtils.Colors.LUA_LOG.style))
         .method_10852(class_2561.method_43470(owner))
         .method_10852(class_2561.method_43470(" : ").method_10862(ColorUtils.Colors.LUA_LOG.style))
         .method_10852((class_2561)(message instanceof class_2561 text ? text : class_2561.method_43470(String.valueOf(message))))
         .method_10852(class_2561.method_43470("\n"));
      if (RuntimeDefaults.LOG_LOCATION.value == 0) {
         sendLuaChatMessage(component);
      } else {
         FiguraMod.LOGGER.info(component.getString());
      }
   }

   public static void sendLuaError(LuaError error, String owner) {
      String message = error.toString()
         .replace("org.luaj.vm2.LuaError: ", "")
         .replace("\n\t[Java]: in ?", "")
         .replace("'<eos>' expected", "Expected end of script");
      class_5250 component = class_2561.method_43473()
         .method_10852(class_2561.method_43470("[error] ").method_10862(ColorUtils.Colors.LUA_ERROR.style))
         .method_10852(class_2561.method_43470(owner))
         .method_10852(class_2561.method_43470(" : " + message).method_10862(ColorUtils.Colors.LUA_ERROR.style))
         .method_10852(class_2561.method_43470("\n"));
      FiguraMod.LOGGER.error("{}", component.getString());
      if (RuntimeDefaults.LOG_LOCATION.value == 0) {
         sendLuaChatMessage(component);
      }
   }

   private static class_2561 tableToText(LuaTypeManager typeManager, LuaValue value, int depth, int indent, boolean hasTooltip) {
      if (value.isuserdata()) {
         return userdataToText(typeManager, value, depth, indent, hasTooltip);
      }

      if (value.istable() && depth > 0) {
         class_5250 text = class_2561.method_43473()
            .method_10852(class_2561.method_43470("table:").method_10862(getTypeColor(value)))
            .method_10852(class_2561.method_43470(" {\n").method_27692(class_124.field_1080));
         String spacing = "\t".repeat(indent - 1);
         LuaTable table = value.checktable();

         for (LuaValue key : table.keys()) {
            text.method_10852(getTableEntry(typeManager, spacing, key, table.get(key), hasTooltip, depth, indent));
         }

         text.method_27693(spacing).method_10852(class_2561.method_43470("}").method_27692(class_124.field_1080));
         return text;
      } else {
         return getPrintText(typeManager, value, hasTooltip, true);
      }
   }

   private static class_2561 userdataToText(LuaTypeManager typeManager, LuaValue value, int depth, int indent, boolean hasTooltip) {
      if (value.isuserdata() && depth > 0) {
         class_5250 text = class_2561.method_43473()
            .method_10852(class_2561.method_43470("userdata:").method_10862(getTypeColor(value)))
            .method_10852(class_2561.method_43470(" {\n").method_27692(class_124.field_1080));
         String spacing = "\t".repeat(indent - 1);
         Object data = value.checkuserdata();
         Class<?> clazz = data.getClass();
         if (clazz.isAnnotationPresent(LuaWhitelist.class)) {
            Set<String> fields = new HashSet<>();

            for (Field field : clazz.getFields()) {
               String name = field.getName();
               if (field.isAnnotationPresent(LuaWhitelist.class) && !fields.contains(name)) {
                  try {
                     Object obj = field.get(data);
                     text.method_10852(
                        getTableEntry(typeManager, spacing, LuaValue.valueOf(name), typeManager.javaToLua(obj).arg1(), hasTooltip, depth, indent)
                     );
                     fields.add(name);
                  } catch (Exception var16) {
                     FiguraMod.LOGGER.error("", var16);
                  }
               }
            }

            Set<String> methods = new HashSet<>();

            for (Method method : clazz.getMethods()) {
               String name = method.getName();
               if (method.isAnnotationPresent(LuaWhitelist.class) && !name.startsWith("__") && !methods.contains(name)) {
                  text.method_10852(getTableEntry(typeManager, spacing, LuaValue.valueOf(name), typeManager.getWrapper(method), hasTooltip, depth, indent));
                  methods.add(name);
               }
            }
         }

         text.method_27693(spacing).method_10852(class_2561.method_43470("}").method_27692(class_124.field_1080));
         return text;
      } else {
         return getPrintText(typeManager, value, hasTooltip, true);
      }
   }

   private static class_5250 getTableEntry(LuaTypeManager typeManager, String spacing, LuaValue key, LuaValue value, boolean hasTooltip, int depth, int indent) {
      class_5250 text = class_2561.method_43473().method_27693(spacing).method_27693("\t");
      text.method_10852(class_2561.method_43470("[").method_27692(class_124.field_1080))
         .method_10852(getPrintText(typeManager, key, hasTooltip, true))
         .method_10852(class_2561.method_43470("] = ").method_27692(class_124.field_1080));
      if (!value.istable() && !value.isuserdata()) {
         text.method_10852(getPrintText(typeManager, value, hasTooltip, true));
      } else {
         text.method_10852(tableToText(typeManager, value, depth - 1, indent + 1, hasTooltip));
      }

      text.method_27693("\n");
      return text;
   }

   private static class_5250 getPrintText(LuaTypeManager typeManager, LuaValue value, boolean hasTooltip, boolean quoteStrings) {
      String ret;
      if (!(value instanceof LuaString) && value.isnumber()) {
         double d = value.checkdouble();
         ret = d == Math.rint(d) ? value.tojstring() : df.format(d);
      } else {
         ret = value.tojstring();
         if (value.isstring() && quoteStrings) {
            ret = "\"" + ret + "\"";
         }
      }

      class_5250 text = class_2561.method_43470(ret).method_10862(getTypeColor(value));
      if (hasTooltip && (value.istable() || value.isuserdata())) {
         class_2561 table = tableToText(typeManager, value, 1, 1, false);
         text.method_10862(text.method_10866().method_10949(new class_10613(table)));
      }

      return text;
   }

   private static class_2583 getTypeColor(LuaValue value) {
      if (value.istable()) {
         return ColorUtils.Colors.AWESOME_BLUE.style;
      } else if (!(value instanceof LuaString) && value.isnumber()) {
         return ColorUtils.Colors.FIGURA_BLUE.style;
      } else if (value.isnil()) {
         return ColorUtils.Colors.LUA_ERROR.style;
      } else if (value.isboolean()) {
         return ColorUtils.Colors.LUA_PING.style;
      } else if (value.isfunction()) {
         return class_2583.field_24360.method_10977(class_124.field_1060);
      } else if (value.isuserdata()) {
         return class_2583.field_24360.method_10977(class_124.field_1054);
      } else {
         return value.isthread() ? class_2583.field_24360.method_10977(class_124.field_1065) : class_2583.field_24360.method_10977(class_124.field_1068);
      }
   }

   private static void sendLuaChatMessage(class_2561 message) throws LuaError {
      charsQueued = charsQueued + message.getString().length();
      if (charsQueued > 10000000) {
         CHAT_QUEUE.clear();
         charsQueued = 0;
         throw new LuaError("Chat overflow: printing too much!");
      }

      CHAT_QUEUE.offer(message);
      printChatFromQueue();
   }

   public static void clearPrintQueue() {
      CHAT_QUEUE.clear();
      charsQueued = 0;
   }

   public static void printChatFromQueue() {
      class_310 client = class_310.method_1551();
      class_2561 message;
      if (client.field_1705 != null) {
         while ((message = CHAT_QUEUE.poll()) != null) {
            charsQueued = Math.max(0, charsQueued - message.getString().length());

            for (class_2561 line : splitLines(message)) {
               client.field_1705.method_1743().method_1812(line);
            }
         }
      }
   }

   private static Iterable<class_2561> splitLines(class_2561 message) {
      LinkedList<class_2561> lines = new LinkedList<>();

      for (class_2561 line : TextUtils.splitText(message, "\n")) {
         if (!line.getString().isEmpty()) {
            lines.add(line);
         }
      }

      return lines;
   }

   static {
      updateDecimalFormatting();
   }
}
