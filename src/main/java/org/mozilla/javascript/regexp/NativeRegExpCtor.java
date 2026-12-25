package org.mozilla.javascript.regexp;

import org.mozilla.javascript.BaseFunction;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.TopLevel;
import org.mozilla.javascript.Undefined;

class NativeRegExpCtor extends BaseFunction {
   private static final long serialVersionUID = -5733330028285400526L;
   private static final int Id_multiline = 1;
   private static final int Id_STAR = 2;
   private static final int Id_input = 3;
   private static final int Id_UNDERSCORE = 4;
   private static final int Id_lastMatch = 5;
   private static final int Id_AMPERSAND = 6;
   private static final int Id_lastParen = 7;
   private static final int Id_PLUS = 8;
   private static final int Id_leftContext = 9;
   private static final int Id_BACK_QUOTE = 10;
   private static final int Id_rightContext = 11;
   private static final int Id_QUOTE = 12;
   private static final int DOLLAR_ID_BASE = 12;
   private static final int Id_DOLLAR_1 = 13;
   private static final int Id_DOLLAR_2 = 14;
   private static final int Id_DOLLAR_3 = 15;
   private static final int Id_DOLLAR_4 = 16;
   private static final int Id_DOLLAR_5 = 17;
   private static final int Id_DOLLAR_6 = 18;
   private static final int Id_DOLLAR_7 = 19;
   private static final int Id_DOLLAR_8 = 20;
   private static final int Id_DOLLAR_9 = 21;
   private static final int MAX_INSTANCE_ID = 21;
   private int multilineAttr = 4;
   private int starAttr = 4;
   private int inputAttr = 4;
   private int underscoreAttr = 4;

   @Override
   public String getFunctionName() {
      return "RegExp";
   }

   @Override
   public int getLength() {
      return 2;
   }

   @Override
   public int getArity() {
      return 2;
   }

   @Override
   public Object call(Context var1, Scriptable var2, Scriptable var3, Object[] var4) {
      return var4.length <= 0 || !(var4[0] instanceof NativeRegExp) || var4.length != 1 && var4[1] != Undefined.instance
         ? this.construct(var1, var2, var4)
         : var4[0];
   }

   @Override
   public Scriptable construct(Context var1, Scriptable var2, Object[] var3) {
      NativeRegExp var4 = NativeRegExpInstantiator.withLanguageVersion(var1.getLanguageVersion());
      var4.compile(var1, var2, var3);
      ScriptRuntime.setBuiltinProtoAndParent(var4, var2, TopLevel.Builtins.RegExp);
      return var4;
   }

   private static RegExpImpl getImpl() {
      Context var0 = Context.getCurrentContext();
      return (RegExpImpl)ScriptRuntime.getRegExpProxy(var0);
   }

   @Override
   protected int getMaxInstanceId() {
      return super.getMaxInstanceId() + 21;
   }

   @Override
   protected int findInstanceIdInfo(String var1) {
      byte var2;
      switch (var1) {
         case "multiline":
            var2 = 1;
            break;
         case "$*":
            var2 = 2;
            break;
         case "input":
            var2 = 3;
            break;
         case "$_":
            var2 = 4;
            break;
         case "lastMatch":
            var2 = 5;
            break;
         case "$&":
            var2 = 6;
            break;
         case "lastParen":
            var2 = 7;
            break;
         case "$+":
            var2 = 8;
            break;
         case "leftContext":
            var2 = 9;
            break;
         case "$`":
            var2 = 10;
            break;
         case "rightContext":
            var2 = 11;
            break;
         case "$'":
            var2 = 12;
            break;
         case "$1":
            var2 = 13;
            break;
         case "$2":
            var2 = 14;
            break;
         case "$3":
            var2 = 15;
            break;
         case "$4":
            var2 = 16;
            break;
         case "$5":
            var2 = 17;
            break;
         case "$6":
            var2 = 18;
            break;
         case "$7":
            var2 = 19;
            break;
         case "$8":
            var2 = 20;
            break;
         case "$9":
            var2 = 21;
            break;
         default:
            var2 = 0;
      }

      if (var2 == 0) {
         return super.findInstanceIdInfo(var1);
      }

      int var5;
      switch (var2) {
         case 1:
            var5 = this.multilineAttr;
            break;
         case 2:
            var5 = this.starAttr;
            break;
         case 3:
            var5 = this.inputAttr;
            break;
         case 4:
            var5 = this.underscoreAttr;
            break;
         default:
            var5 = 5;
      }

      return instanceIdInfo(var5, super.getMaxInstanceId() + var2);
   }

   @Override
   protected String getInstanceIdName(int var1) {
      int var2 = var1 - super.getMaxInstanceId();
      if (1 <= var2 && var2 <= 21) {
         switch (var2) {
            case 1:
               return "multiline";
            case 2:
               return "$*";
            case 3:
               return "input";
            case 4:
               return "$_";
            case 5:
               return "lastMatch";
            case 6:
               return "$&";
            case 7:
               return "lastParen";
            case 8:
               return "$+";
            case 9:
               return "leftContext";
            case 10:
               return "$`";
            case 11:
               return "rightContext";
            case 12:
               return "$'";
            default:
               int var3 = var2 - 12 - 1;
               char[] var4 = new char[]{'$', (char)(49 + var3)};
               return new String(var4);
         }
      } else {
         return super.getInstanceIdName(var1);
      }
   }

   @Override
   protected Object getInstanceIdValue(int var1) {
      int var2 = var1 - super.getMaxInstanceId();
      if (1 <= var2 && var2 <= 21) {
         RegExpImpl var3 = getImpl();
         Object var4;
         switch (var2) {
            case 1:
            case 2:
               return ScriptRuntime.wrapBoolean(var3.multiline);
            case 3:
            case 4:
               var4 = var3.input;
               break;
            case 5:
            case 6:
               var4 = var3.lastMatch;
               break;
            case 7:
            case 8:
               var4 = var3.lastParen;
               break;
            case 9:
            case 10:
               var4 = var3.leftContext;
               break;
            case 11:
            case 12:
               var4 = var3.rightContext;
               break;
            default:
               int var5 = var2 - 12 - 1;
               var4 = var3.getParenSubString(var5);
         }

         return var4 == null ? "" : var4.toString();
      } else {
         return super.getInstanceIdValue(var1);
      }
   }

   @Override
   protected void setInstanceIdValue(int var1, Object var2) {
      int var3 = var1 - super.getMaxInstanceId();
      switch (var3) {
         case 1:
         case 2:
            getImpl().multiline = ScriptRuntime.toBoolean(var2);
            return;
         case 3:
         case 4:
            getImpl().input = ScriptRuntime.toString(var2);
            return;
         case 5:
         case 6:
         case 7:
         case 8:
         case 9:
         case 10:
         case 11:
         case 12:
            return;
         default:
            int var4 = var3 - 12 - 1;
            if (0 > var4 || var4 > 8) {
               super.setInstanceIdValue(var1, var2);
            }
      }
   }

   @Override
   protected void setInstanceIdAttributes(int var1, int var2) {
      int var3 = var1 - super.getMaxInstanceId();
      switch (var3) {
         case 1:
            this.multilineAttr = var2;
            return;
         case 2:
            this.starAttr = var2;
            return;
         case 3:
            this.inputAttr = var2;
            return;
         case 4:
            this.underscoreAttr = var2;
            return;
         case 5:
         case 6:
         case 7:
         case 8:
         case 9:
         case 10:
         case 11:
         case 12:
            return;
         default:
            int var4 = var3 - 12 - 1;
            if (0 > var4 || var4 > 8) {
               super.setInstanceIdAttributes(var1, var2);
            }
      }
   }
}
