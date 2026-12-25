package org.mozilla.javascript;

import java.text.Collator;
import java.text.Normalizer;
import java.text.Normalizer.Form;
import java.util.Locale;
import org.mozilla.javascript.regexp.NativeRegExp;

final class NativeString extends IdScriptableObject {
   private static final long serialVersionUID = 920268368584188687L;
   private static final Object STRING_TAG = "String";
   private static final int Id_length = 1;
   private static final int MAX_INSTANCE_ID = 1;
   private static final int ConstructorId_fromCharCode = -1;
   private static final int ConstructorId_fromCodePoint = -2;
   private static final int ConstructorId_raw = -3;
   private static final int Id_constructor = 1;
   private static final int Id_toString = 2;
   private static final int Id_toSource = 3;
   private static final int Id_valueOf = 4;
   private static final int Id_charAt = 5;
   private static final int Id_charCodeAt = 6;
   private static final int Id_indexOf = 7;
   private static final int Id_lastIndexOf = 8;
   private static final int Id_split = 9;
   private static final int Id_substring = 10;
   private static final int Id_toLowerCase = 11;
   private static final int Id_toUpperCase = 12;
   private static final int Id_substr = 13;
   private static final int Id_concat = 14;
   private static final int Id_slice = 15;
   private static final int Id_bold = 16;
   private static final int Id_italics = 17;
   private static final int Id_fixed = 18;
   private static final int Id_strike = 19;
   private static final int Id_small = 20;
   private static final int Id_big = 21;
   private static final int Id_blink = 22;
   private static final int Id_sup = 23;
   private static final int Id_sub = 24;
   private static final int Id_fontsize = 25;
   private static final int Id_fontcolor = 26;
   private static final int Id_link = 27;
   private static final int Id_anchor = 28;
   private static final int Id_equals = 29;
   private static final int Id_equalsIgnoreCase = 30;
   private static final int Id_match = 31;
   private static final int Id_search = 32;
   private static final int Id_replace = 33;
   private static final int Id_replaceAll = 34;
   private static final int Id_localeCompare = 35;
   private static final int Id_toLocaleLowerCase = 36;
   private static final int Id_toLocaleUpperCase = 37;
   private static final int Id_trim = 38;
   private static final int Id_trimLeft = 39;
   private static final int Id_trimRight = 40;
   private static final int Id_includes = 41;
   private static final int Id_startsWith = 42;
   private static final int Id_endsWith = 43;
   private static final int Id_normalize = 44;
   private static final int Id_repeat = 45;
   private static final int Id_codePointAt = 46;
   private static final int Id_padStart = 47;
   private static final int Id_padEnd = 48;
   private static final int SymbolId_iterator = 49;
   private static final int Id_trimStart = 50;
   private static final int Id_trimEnd = 51;
   private static final int Id_at = 52;
   private static final int MAX_PROTOTYPE_ID = 52;
   private static final int ConstructorId_charAt = -5;
   private static final int ConstructorId_charCodeAt = -6;
   private static final int ConstructorId_indexOf = -7;
   private static final int ConstructorId_lastIndexOf = -8;
   private static final int ConstructorId_split = -9;
   private static final int ConstructorId_substring = -10;
   private static final int ConstructorId_toLowerCase = -11;
   private static final int ConstructorId_toUpperCase = -12;
   private static final int ConstructorId_substr = -13;
   private static final int ConstructorId_concat = -14;
   private static final int ConstructorId_slice = -15;
   private static final int ConstructorId_equalsIgnoreCase = -30;
   private static final int ConstructorId_match = -31;
   private static final int ConstructorId_search = -32;
   private static final int ConstructorId_replace = -33;
   private static final int ConstructorId_replaceAll = -34;
   private static final int ConstructorId_localeCompare = -35;
   private static final int ConstructorId_toLocaleLowerCase = -36;
   private CharSequence string;

   static void init(Scriptable var0, boolean var1) {
      NativeString var2 = new NativeString("");
      var2.exportAsJSClass(52, var0, var1);
   }

   NativeString(CharSequence var1) {
      this.string = var1;
   }

   @Override
   public String getClassName() {
      return "String";
   }

   @Override
   protected int getMaxInstanceId() {
      return 1;
   }

   @Override
   protected int findInstanceIdInfo(String var1) {
      return var1.equals("length") ? instanceIdInfo(7, 1) : super.findInstanceIdInfo(var1);
   }

   @Override
   protected String getInstanceIdName(int var1) {
      return var1 == 1 ? "length" : super.getInstanceIdName(var1);
   }

   @Override
   protected Object getInstanceIdValue(int var1) {
      return var1 == 1 ? ScriptRuntime.wrapInt(this.string.length()) : super.getInstanceIdValue(var1);
   }

   @Override
   protected void fillConstructorProperties(IdFunctionObject var1) {
      this.addIdFunctionProperty(var1, STRING_TAG, -1, "fromCharCode", 1);
      this.addIdFunctionProperty(var1, STRING_TAG, -2, "fromCodePoint", 1);
      this.addIdFunctionProperty(var1, STRING_TAG, -3, "raw", 1);
      this.addIdFunctionProperty(var1, STRING_TAG, -5, "charAt", 2);
      this.addIdFunctionProperty(var1, STRING_TAG, -6, "charCodeAt", 2);
      this.addIdFunctionProperty(var1, STRING_TAG, -7, "indexOf", 2);
      this.addIdFunctionProperty(var1, STRING_TAG, -8, "lastIndexOf", 2);
      this.addIdFunctionProperty(var1, STRING_TAG, -9, "split", 3);
      this.addIdFunctionProperty(var1, STRING_TAG, -10, "substring", 3);
      this.addIdFunctionProperty(var1, STRING_TAG, -11, "toLowerCase", 1);
      this.addIdFunctionProperty(var1, STRING_TAG, -12, "toUpperCase", 1);
      this.addIdFunctionProperty(var1, STRING_TAG, -13, "substr", 3);
      this.addIdFunctionProperty(var1, STRING_TAG, -14, "concat", 2);
      this.addIdFunctionProperty(var1, STRING_TAG, -15, "slice", 3);
      this.addIdFunctionProperty(var1, STRING_TAG, -30, "equalsIgnoreCase", 2);
      this.addIdFunctionProperty(var1, STRING_TAG, -31, "match", 2);
      this.addIdFunctionProperty(var1, STRING_TAG, -32, "search", 2);
      this.addIdFunctionProperty(var1, STRING_TAG, -33, "replace", 2);
      this.addIdFunctionProperty(var1, STRING_TAG, -34, "replaceAll", 2);
      this.addIdFunctionProperty(var1, STRING_TAG, -35, "localeCompare", 2);
      this.addIdFunctionProperty(var1, STRING_TAG, -36, "toLocaleLowerCase", 1);
      super.fillConstructorProperties(var1);
   }

   @Override
   protected void initPrototypeId(int var1) {
      if (var1 == 49) {
         this.initPrototypeMethod(STRING_TAG, var1, SymbolKey.ITERATOR, "[Symbol.iterator]", 0);
      } else {
         Object var3 = null;
         String var2;
         byte var4;
         switch (var1) {
            case 1:
               var4 = 1;
               var2 = "constructor";
               break;
            case 2:
               var4 = 0;
               var2 = "toString";
               break;
            case 3:
               var4 = 0;
               var2 = "toSource";
               break;
            case 4:
               var4 = 0;
               var2 = "valueOf";
               break;
            case 5:
               var4 = 1;
               var2 = "charAt";
               break;
            case 6:
               var4 = 1;
               var2 = "charCodeAt";
               break;
            case 7:
               var4 = 1;
               var2 = "indexOf";
               break;
            case 8:
               var4 = 1;
               var2 = "lastIndexOf";
               break;
            case 9:
               var4 = 2;
               var2 = "split";
               break;
            case 10:
               var4 = 2;
               var2 = "substring";
               break;
            case 11:
               var4 = 0;
               var2 = "toLowerCase";
               break;
            case 12:
               var4 = 0;
               var2 = "toUpperCase";
               break;
            case 13:
               var4 = 2;
               var2 = "substr";
               break;
            case 14:
               var4 = 1;
               var2 = "concat";
               break;
            case 15:
               var4 = 2;
               var2 = "slice";
               break;
            case 16:
               var4 = 0;
               var2 = "bold";
               break;
            case 17:
               var4 = 0;
               var2 = "italics";
               break;
            case 18:
               var4 = 0;
               var2 = "fixed";
               break;
            case 19:
               var4 = 0;
               var2 = "strike";
               break;
            case 20:
               var4 = 0;
               var2 = "small";
               break;
            case 21:
               var4 = 0;
               var2 = "big";
               break;
            case 22:
               var4 = 0;
               var2 = "blink";
               break;
            case 23:
               var4 = 0;
               var2 = "sup";
               break;
            case 24:
               var4 = 0;
               var2 = "sub";
               break;
            case 25:
               var4 = 0;
               var2 = "fontsize";
               break;
            case 26:
               var4 = 0;
               var2 = "fontcolor";
               break;
            case 27:
               var4 = 0;
               var2 = "link";
               break;
            case 28:
               var4 = 0;
               var2 = "anchor";
               break;
            case 29:
               var4 = 1;
               var2 = "equals";
               break;
            case 30:
               var4 = 1;
               var2 = "equalsIgnoreCase";
               break;
            case 31:
               var4 = 1;
               var2 = "match";
               break;
            case 32:
               var4 = 1;
               var2 = "search";
               break;
            case 33:
               var4 = 2;
               var2 = "replace";
               break;
            case 34:
               var4 = 2;
               var2 = "replaceAll";
               break;
            case 35:
               var4 = 1;
               var2 = "localeCompare";
               break;
            case 36:
               var4 = 0;
               var2 = "toLocaleLowerCase";
               break;
            case 37:
               var4 = 0;
               var2 = "toLocaleUpperCase";
               break;
            case 38:
               var4 = 0;
               var2 = "trim";
               break;
            case 39:
               var4 = 0;
               var2 = "trimLeft";
               break;
            case 40:
               var4 = 0;
               var2 = "trimRight";
               break;
            case 41:
               var4 = 1;
               var2 = "includes";
               break;
            case 42:
               var4 = 1;
               var2 = "startsWith";
               break;
            case 43:
               var4 = 1;
               var2 = "endsWith";
               break;
            case 44:
               var4 = 0;
               var2 = "normalize";
               break;
            case 45:
               var4 = 1;
               var2 = "repeat";
               break;
            case 46:
               var4 = 1;
               var2 = "codePointAt";
               break;
            case 47:
               var4 = 1;
               var2 = "padStart";
               break;
            case 48:
               var4 = 1;
               var2 = "padEnd";
               break;
            case 49:
            default:
               throw new IllegalArgumentException(String.valueOf(var1));
            case 50:
               var4 = 0;
               var2 = "trimStart";
               break;
            case 51:
               var4 = 0;
               var2 = "trimEnd";
               break;
            case 52:
               var4 = 1;
               var2 = "at";
         }

         this.initPrototypeMethod(STRING_TAG, var1, var2, (String)var3, var4);
      }
   }

   @Override
   public Object execIdCall(IdFunctionObject var1, Context var2, Scriptable var3, Scriptable var4, Object[] var5) {
      if (!var1.hasTag(STRING_TAG)) {
         return super.execIdCall(var1, var2, var3, var4, var5);
      }

      int var6 = var1.methodId();

      while (true) {
         switch (var6) {
            case -36:
            case -35:
            case -34:
            case -33:
            case -32:
            case -31:
            case -30:
            case -15:
            case -14:
            case -13:
            case -12:
            case -11:
            case -10:
            case -9:
            case -8:
            case -7:
            case -6:
            case -5:
               if (var5.length > 0) {
                  var4 = ScriptRuntime.toObject(var2, var3, ScriptRuntime.toCharSequence(var5[0]));
                  Object[] var18 = new Object[var5.length - 1];
                  System.arraycopy(var5, 1, var18, 0, var18.length);
                  var5 = var18;
               } else {
                  var4 = ScriptRuntime.toObject(var2, var3, ScriptRuntime.toCharSequence(var4));
               }

               var6 = -var6;
               break;
            case -29:
            case -28:
            case -27:
            case -26:
            case -25:
            case -24:
            case -23:
            case -22:
            case -21:
            case -20:
            case -19:
            case -18:
            case -17:
            case -16:
            case -4:
            case 0:
            default:
               throw new IllegalArgumentException("String.prototype has no method: " + var1.getFunctionName());
            case -3:
               return js_raw(var2, var3, var5);
            case -2:
               int var17 = var5.length;
               if (var17 < 1) {
                  return "";
               }

               int[] var23 = new int[var17];

               for (int var26 = 0; var26 != var17; var26++) {
                  Object var45 = var5[var26];
                  int var56 = ScriptRuntime.toInt32(var45);
                  double var62 = ScriptRuntime.toNumber(var45);
                  if (!ScriptRuntime.eqNumber(var62, var56) || !Character.isValidCodePoint(var56)) {
                     throw ScriptRuntime.rangeError("Invalid code point " + ScriptRuntime.toString(var45));
                  }

                  var23[var26] = var56;
               }

               return new String(var23, 0, var17);
            case -1:
               int var16 = var5.length;
               if (var16 < 1) {
                  return "";
               }

               char[] var22 = new char[var16];

               for (int var25 = 0; var25 != var16; var25++) {
                  var22[var25] = ScriptRuntime.toUint16(var5[var25]);
               }

               return new String(var22);
            case 1:
               CharSequence var15;
               if (var5.length == 0) {
                  var15 = "";
               } else if (ScriptRuntime.isSymbol(var5[0]) && var4 != null) {
                  var15 = var5[0].toString();
               } else {
                  var15 = ScriptRuntime.toCharSequence(var5[0]);
               }

               if (var4 == null) {
                  return new NativeString(var15);
               }

               return var15 instanceof String ? var15 : var15.toString();
            case 2:
            case 4:
               CharSequence var7 = realThis(var4, var1).string;
               return var7 instanceof String ? var7 : var7.toString();
            case 3:
               CharSequence var21 = realThis(var4, var1).string;
               return "(new String(\"" + ScriptRuntime.escapeString(var21.toString()) + "\"))";
            case 5:
            case 6:
               CharSequence var20 = ScriptRuntime.toCharSequence(ScriptRuntimeES6.requireObjectCoercible(var2, var4, var1));
               double var24 = ScriptRuntime.toInteger(var5, 0);
               if (!(var24 < 0.0) && !(var24 >= var20.length())) {
                  char var55 = var20.charAt((int)var24);
                  if (var6 == 5) {
                     return String.valueOf(var55);
                  }

                  return ScriptRuntime.wrapInt(var55);
               }

               if (var6 == 5) {
                  return "";
               }

               return ScriptRuntime.NaNobj;
            case 7:
               String var19 = ScriptRuntime.toString(ScriptRuntimeES6.requireObjectCoercible(var2, var4, var1));
               return ScriptRuntime.wrapInt(js_indexOf(7, var19, var5));
            case 8:
               String var44 = ScriptRuntime.toString(ScriptRuntimeES6.requireObjectCoercible(var2, var4, var1));
               return ScriptRuntime.wrapInt(js_lastIndexOf(var44, var5));
            case 9:
               String var43 = ScriptRuntime.toString(ScriptRuntimeES6.requireObjectCoercible(var2, var4, var1));
               return ScriptRuntime.checkRegExpProxy(var2).js_split(var2, var3, var43, var5);
            case 10:
               CharSequence var42 = ScriptRuntime.toCharSequence(ScriptRuntimeES6.requireObjectCoercible(var2, var4, var1));
               return js_substring(var2, var42, var5);
            case 11:
               String var41 = ScriptRuntime.toString(ScriptRuntimeES6.requireObjectCoercible(var2, var4, var1));
               return var41.toLowerCase(Locale.ROOT);
            case 12:
               String var40 = ScriptRuntime.toString(ScriptRuntimeES6.requireObjectCoercible(var2, var4, var1));
               return var40.toUpperCase(Locale.ROOT);
            case 13:
               CharSequence var39 = ScriptRuntime.toCharSequence(ScriptRuntimeES6.requireObjectCoercible(var2, var4, var1));
               return js_substr(var39, var5);
            case 14:
               String var38 = ScriptRuntime.toString(ScriptRuntimeES6.requireObjectCoercible(var2, var4, var1));
               return js_concat(var38, var5);
            case 15:
               CharSequence var37 = ScriptRuntime.toCharSequence(ScriptRuntimeES6.requireObjectCoercible(var2, var4, var1));
               return js_slice(var37, var5);
            case 16:
               return tagify(var2, var4, var1, "b", null, null);
            case 17:
               return tagify(var2, var4, var1, "i", null, null);
            case 18:
               return tagify(var2, var4, var1, "tt", null, null);
            case 19:
               return tagify(var2, var4, var1, "strike", null, null);
            case 20:
               return tagify(var2, var4, var1, "small", null, null);
            case 21:
               return tagify(var2, var4, var1, "big", null, null);
            case 22:
               return tagify(var2, var4, var1, "blink", null, null);
            case 23:
               return tagify(var2, var4, var1, "sup", null, null);
            case 24:
               return tagify(var2, var4, var1, "sub", null, null);
            case 25:
               return tagify(var2, var4, var1, "font", "size", var5);
            case 26:
               return tagify(var2, var4, var1, "font", "color", var5);
            case 27:
               return tagify(var2, var4, var1, "a", "href", var5);
            case 28:
               return tagify(var2, var4, var1, "a", "name", var5);
            case 29:
            case 30:
               String var36 = ScriptRuntime.toString(var4);
               String var54 = ScriptRuntime.toString(var5, 0);
               return ScriptRuntime.wrapBoolean(var6 == 29 ? var36.equals(var54) : var36.equalsIgnoreCase(var54));
            case 31:
            case 32:
            case 33:
            case 34:
               byte var35;
               if (var6 == 31) {
                  var35 = 1;
               } else if (var6 == 32) {
                  var35 = 4;
               } else if (var6 == 33) {
                  var35 = 2;
               } else {
                  var35 = 3;
               }

               ScriptRuntimeES6.requireObjectCoercible(var2, var4, var1);
               return ScriptRuntime.checkRegExpProxy(var2).action(var2, var3, var4, var5, var35);
            case 35:
               String var34 = ScriptRuntime.toString(ScriptRuntimeES6.requireObjectCoercible(var2, var4, var1));
               Collator var53 = Collator.getInstance(var2.getLocale());
               var53.setStrength(3);
               var53.setDecomposition(1);
               return ScriptRuntime.wrapNumber(var53.compare(var34, ScriptRuntime.toString(var5, 0)));
            case 36:
               String var33 = ScriptRuntime.toString(ScriptRuntimeES6.requireObjectCoercible(var2, var4, var1));
               Locale var52 = var2.getLocale();
               if (var5.length > 0 && var2.hasFeature(22)) {
                  String var61 = ScriptRuntime.toString(var5[0]);
                  var52 = new Locale(var61);
               }

               return var33.toLowerCase(var52);
            case 37:
               String var32 = ScriptRuntime.toString(ScriptRuntimeES6.requireObjectCoercible(var2, var4, var1));
               Locale var51 = var2.getLocale();
               if (var5.length > 0 && var2.hasFeature(22)) {
                  String var60 = ScriptRuntime.toString(var5[0]);
                  var51 = new Locale(var60);
               }

               return var32.toUpperCase(var51);
            case 38:
               String var31 = ScriptRuntime.toString(ScriptRuntimeES6.requireObjectCoercible(var2, var4, var1));
               char[] var50 = var31.toCharArray();
               int var59 = 0;

               while (var59 < var50.length && ScriptRuntime.isJSWhitespaceOrLineTerminator(var50[var59])) {
                  var59++;
               }

               int var65 = var50.length;

               while (var65 > var59 && ScriptRuntime.isJSWhitespaceOrLineTerminator(var50[var65 - 1])) {
                  var65--;
               }

               return var31.substring(var59, var65);
            case 39:
            case 50:
               String var30 = ScriptRuntime.toString(ScriptRuntimeES6.requireObjectCoercible(var2, var4, var1));
               char[] var49 = var30.toCharArray();
               int var58 = 0;

               while (var58 < var49.length && ScriptRuntime.isJSWhitespaceOrLineTerminator(var49[var58])) {
                  var58++;
               }

               int var64 = var49.length;
               return var30.substring(var58, var64);
            case 40:
            case 51:
               String var29 = ScriptRuntime.toString(ScriptRuntimeES6.requireObjectCoercible(var2, var4, var1));
               char[] var48 = var29.toCharArray();
               byte var57 = 0;
               int var63 = var48.length;

               while (var63 > var57 && ScriptRuntime.isJSWhitespaceOrLineTerminator(var48[var63 - 1])) {
                  var63--;
               }

               return var29.substring(var57, var63);
            case 41:
            case 42:
            case 43:
               String var8 = ScriptRuntime.toString(ScriptRuntimeES6.requireObjectCoercible(var2, var4, var1));
               if (var5.length > 0
                  && var5[0] instanceof NativeRegExp
                  && ScriptableObject.isTrue(ScriptableObject.getProperty(ScriptableObject.ensureScriptable(var5[0]), SymbolKey.MATCH))) {
                  throw ScriptRuntime.typeErrorById("msg.first.arg.not.regexp", String.class.getSimpleName(), var1.getFunctionName());
               }

               int var9 = js_indexOf(var6, var8, var5);
               if (var6 == 41) {
                  return var9 != -1;
               }

               if (var6 == 42) {
                  return var9 == 0;
               }

               if (var6 == 43) {
                  return var9 != -1;
               }
            case 47:
            case 48:
               return js_pad(var2, var4, var1, var5, var6 == 47);
            case 44:
               if (var5.length != 0 && !Undefined.isUndefined(var5[0])) {
                  String var28 = ScriptRuntime.toString(var5, 0);
                  Form var47;
                  if (Form.NFD.name().equals(var28)) {
                     var47 = Form.NFD;
                  } else if (Form.NFKC.name().equals(var28)) {
                     var47 = Form.NFKC;
                  } else if (Form.NFKD.name().equals(var28)) {
                     var47 = Form.NFKD;
                  } else {
                     if (!Form.NFC.name().equals(var28)) {
                        throw ScriptRuntime.rangeError("The normalization form should be one of 'NFC', 'NFD', 'NFKC', 'NFKD'.");
                     }

                     var47 = Form.NFC;
                  }

                  return Normalizer.normalize(ScriptRuntime.toString(ScriptRuntimeES6.requireObjectCoercible(var2, var4, var1)), var47);
               }

               return Normalizer.normalize(ScriptRuntime.toString(ScriptRuntimeES6.requireObjectCoercible(var2, var4, var1)), Form.NFC);
            case 45:
               return js_repeat(var2, var4, var1, var5);
            case 46:
               String var27 = ScriptRuntime.toString(ScriptRuntimeES6.requireObjectCoercible(var2, var4, var1));
               double var46 = ScriptRuntime.toInteger(var5, 0);
               return !(var46 < 0.0) && !(var46 >= var27.length()) ? var27.codePointAt((int)var46) : Undefined.instance;
            case 49:
               return new NativeStringIterator(var3, ScriptRuntimeES6.requireObjectCoercible(var2, var4, var1));
            case 52:
               String var10 = ScriptRuntime.toString(ScriptRuntimeES6.requireObjectCoercible(var2, var4, var1));
               Object var11 = var5.length >= 1 ? var5[0] : Undefined.instance;
               int var12 = var10.length();
               int var13 = (int)ScriptRuntime.toInteger(var11);
               int var14 = var13 >= 0 ? var13 : var12 + var13;
               if (var14 >= 0 && var14 < var12) {
                  return var10.substring(var14, var14 + 1);
               }

               return Undefined.instance;
         }
      }
   }

   private static NativeString realThis(Scriptable var0, IdFunctionObject var1) {
      return ensureType(var0, NativeString.class, var1);
   }

   private static String tagify(Context var0, Scriptable var1, IdFunctionObject var2, String var3, String var4, Object[] var5) {
      String var6 = ScriptRuntime.toString(ScriptRuntimeES6.requireObjectCoercible(var0, var1, var2));
      StringBuilder var7 = new StringBuilder();
      var7.append('<').append(var3);
      if (var4 != null && var4.length() > 0) {
         String var8 = ScriptRuntime.toString(var5, 0);
         var8 = var8.replace("\"", "&quot;");
         var7.append(' ').append(var4).append("=\"").append(var8).append('"');
      }

      var7.append('>').append(var6).append("</").append(var3).append('>');
      return var7.toString();
   }

   public CharSequence toCharSequence() {
      return this.string;
   }

   @Override
   public String toString() {
      return this.string instanceof String ? (String)this.string : this.string.toString();
   }

   @Override
   public Object get(int var1, Scriptable var2) {
      return 0 <= var1 && var1 < this.string.length() ? String.valueOf(this.string.charAt(var1)) : super.get(var1, var2);
   }

   @Override
   public void put(int var1, Scriptable var2, Object var3) {
      if (0 > var1 || var1 >= this.string.length()) {
         super.put(var1, var2, var3);
      }
   }

   @Override
   public boolean has(int var1, Scriptable var2) {
      return 0 <= var1 && var1 < this.string.length() ? true : super.has(var1, var2);
   }

   @Override
   public int getAttributes(int var1) {
      if (0 <= var1 && var1 < this.string.length()) {
         byte var2 = 5;
         if (Context.getContext().getLanguageVersion() < 200) {
            var2 |= 2;
         }

         return var2;
      } else {
         return super.getAttributes(var1);
      }
   }

   @Override
   protected Object[] getIds(boolean var1, boolean var2) {
      Context var3 = Context.getCurrentContext();
      if (var3 != null && var3.getLanguageVersion() >= 200) {
         Object[] var4 = super.getIds(var1, var2);
         Object[] var5 = new Object[var4.length + this.string.length()];

         int var6;
         for (var6 = 0; var6 < this.string.length(); var6++) {
            var5[var6] = var6;
         }

         System.arraycopy(var4, 0, var5, var6, var4.length);
         return var5;
      } else {
         return super.getIds(var1, var2);
      }
   }

   @Override
   protected ScriptableObject getOwnPropertyDescriptor(Context var1, Object var2) {
      if (!(var2 instanceof Symbol) && var1 != null && var1.getLanguageVersion() >= 200) {
         ScriptRuntime.StringIdOrIndex var3 = ScriptRuntime.toStringIdOrIndex(var2);
         if (var3.stringId == null && 0 <= var3.index && var3.index < this.string.length()) {
            String var4 = String.valueOf(this.string.charAt(var3.index));
            return this.defaultIndexPropertyDescriptor(var4);
         }
      }

      return super.getOwnPropertyDescriptor(var1, var2);
   }

   private ScriptableObject defaultIndexPropertyDescriptor(Object var1) {
      Scriptable var2 = this.getParentScope();
      if (var2 == null) {
         var2 = this;
      }

      NativeObject var3 = new NativeObject();
      ScriptRuntime.setBuiltinProtoAndParent(var3, var2, TopLevel.Builtins.Object);
      var3.defineProperty("value", var1, 0);
      var3.defineProperty("writable", Boolean.FALSE, 0);
      var3.defineProperty("enumerable", Boolean.TRUE, 0);
      var3.defineProperty("configurable", Boolean.FALSE, 0);
      return var3;
   }

   private static int js_indexOf(int var0, String var1, Object[] var2) {
      String var3 = ScriptRuntime.toString(var2, 0);
      double var4 = ScriptRuntime.toInteger(var2, 1);
      if (var0 != 42 && var0 != 43 && var3.length() == 0) {
         return var4 > var1.length() ? var1.length() : (int)var4;
      }

      if (var0 != 42 && var0 != 43 && var4 > var1.length()) {
         return -1;
      }

      if (var4 < 0.0) {
         var4 = 0.0;
      } else if (var4 > var1.length()) {
         var4 = var1.length();
      } else if (var0 == 43 && (Double.isNaN(var4) || var4 > var1.length())) {
         var4 = var1.length();
      }

      if (43 != var0) {
         return var0 == 42 ? (var1.startsWith(var3, (int)var4) ? 0 : -1) : var1.indexOf(var3, (int)var4);
      }

      if (var2.length == 0 || var2.length == 1 || var2.length == 2 && var2[1] == Undefined.instance) {
         var4 = var1.length();
      }

      return var1.substring(0, (int)var4).endsWith(var3) ? 0 : -1;
   }

   private static int js_lastIndexOf(String var0, Object[] var1) {
      String var2 = ScriptRuntime.toString(var1, 0);
      double var3 = ScriptRuntime.toNumber(var1, 1);
      if (Double.isNaN(var3) || var3 > var0.length()) {
         var3 = var0.length();
      } else if (var3 < 0.0) {
         var3 = 0.0;
      }

      return var0.lastIndexOf(var2, (int)var3);
   }

   private static CharSequence js_substring(Context var0, CharSequence var1, Object[] var2) {
      int var3 = var1.length();
      double var4 = ScriptRuntime.toInteger(var2, 0);
      if (var4 < 0.0) {
         var4 = 0.0;
      } else if (var4 > var3) {
         var4 = var3;
      }

      double var6;
      if (var2.length > 1 && var2[1] != Undefined.instance) {
         var6 = ScriptRuntime.toInteger(var2[1]);
         if (var6 < 0.0) {
            var6 = 0.0;
         } else if (var6 > var3) {
            var6 = var3;
         }

         if (var6 < var4) {
            if (var0.getLanguageVersion() != 120) {
               double var8 = var4;
               var4 = var6;
               var6 = var8;
            } else {
               var6 = var4;
            }
         }
      } else {
         var6 = var3;
      }

      return var1.subSequence((int)var4, (int)var6);
   }

   int getLength() {
      return this.string.length();
   }

   private static CharSequence js_substr(CharSequence var0, Object[] var1) {
      if (var1.length < 1) {
         return var0;
      }

      double var2 = ScriptRuntime.toInteger(var1[0]);
      int var6 = var0.length();
      if (var2 < 0.0) {
         var2 += var6;
         if (var2 < 0.0) {
            var2 = 0.0;
         }
      } else if (var2 > var6) {
         var2 = var6;
      }

      double var4 = var6;
      if (var1.length > 1) {
         Object var7 = var1[1];
         if (!Undefined.isUndefined(var7)) {
            var4 = ScriptRuntime.toInteger(var7);
            if (var4 < 0.0) {
               var4 = 0.0;
            }

            var4 += var2;
            if (var4 > var6) {
               var4 = var6;
            }
         }
      }

      return var0.subSequence((int)var2, (int)var4);
   }

   private static String js_concat(String var0, Object[] var1) {
      int var2 = var1.length;
      if (var2 == 0) {
         return var0;
      }

      if (var2 == 1) {
         String var7 = ScriptRuntime.toString(var1[0]);
         return var0.concat(var7);
      }

      int var3 = var0.length();
      String[] var4 = new String[var2];

      for (int var5 = 0; var5 != var2; var5++) {
         String var6 = ScriptRuntime.toString(var1[var5]);
         var4[var5] = var6;
         var3 += var6.length();
      }

      StringBuilder var8 = new StringBuilder(var3);
      var8.append(var0);

      for (int var9 = 0; var9 != var2; var9++) {
         var8.append(var4[var9]);
      }

      return var8.toString();
   }

   private static CharSequence js_slice(CharSequence var0, Object[] var1) {
      double var2 = var1.length < 1 ? 0.0 : ScriptRuntime.toInteger(var1[0]);
      int var6 = var0.length();
      if (var2 < 0.0) {
         var2 += var6;
         if (var2 < 0.0) {
            var2 = 0.0;
         }
      } else if (var2 > var6) {
         var2 = var6;
      }

      double var4;
      if (var1.length >= 2 && var1[1] != Undefined.instance) {
         var4 = ScriptRuntime.toInteger(var1[1]);
         if (var4 < 0.0) {
            var4 += var6;
            if (var4 < 0.0) {
               var4 = 0.0;
            }
         } else if (var4 > var6) {
            var4 = var6;
         }

         if (var4 < var2) {
            var4 = var2;
         }
      } else {
         var4 = var6;
      }

      return var0.subSequence((int)var2, (int)var4);
   }

   private static String js_repeat(Context var0, Scriptable var1, IdFunctionObject var2, Object[] var3) {
      String var4 = ScriptRuntime.toString(ScriptRuntimeES6.requireObjectCoercible(var0, var1, var2));
      double var5 = ScriptRuntime.toInteger(var3, 0);
      if (var5 < 0.0 || var5 == Double.POSITIVE_INFINITY) {
         throw ScriptRuntime.rangeError("Invalid count value");
      }

      if (var5 != 0.0 && var4.length() != 0) {
         long var7 = var4.length() * (long)var5;
         if (!(var5 > 2.147483647E9) && var7 <= 2147483647L) {
            StringBuilder var9 = new StringBuilder((int)var7);
            var9.append(var4);
            byte var10 = 1;

            int var11;
            for (var11 = (int)var5; var10 <= var11 / 2; var10 *= 2) {
               var9.append(var9);
            }

            if (var10 < var11) {
               var9.append(var9.substring(0, var4.length() * (var11 - var10)));
            }

            return var9.toString();
         } else {
            throw ScriptRuntime.rangeError("Invalid size or count value");
         }
      } else {
         return "";
      }
   }

   private static String js_pad(Context var0, Scriptable var1, IdFunctionObject var2, Object[] var3, boolean var4) {
      String var5 = ScriptRuntime.toString(ScriptRuntimeES6.requireObjectCoercible(var0, var1, var2));
      long var6 = ScriptRuntime.toLength(var3, 0);
      if (var6 <= var5.length()) {
         return var5;
      }

      String var8 = " ";
      if (var3.length >= 2 && !Undefined.isUndefined(var3[1])) {
         var8 = ScriptRuntime.toString(var3[1]);
         if (var8.length() < 1) {
            return var5;
         }
      }

      int var9 = (int)(var6 - var5.length());
      StringBuilder var10 = new StringBuilder();

      do {
         var10.append(var8);
      } while (var10.length() < var9);

      var10.setLength(var9);
      return var4 ? var10.append(var5).toString() : var10.insert(0, var5).toString();
   }

   @Override
   protected int findPrototypeId(Symbol var1) {
      return SymbolKey.ITERATOR.equals(var1) ? 49 : 0;
   }

   private static CharSequence js_raw(Context var0, Scriptable var1, Object[] var2) {
      Object var3 = var2.length > 0 ? var2[0] : Undefined.instance;
      Scriptable var4 = ScriptRuntime.toObject(var0, var1, var3);
      Object var5 = ScriptRuntime.getObjectProp(var4, "raw", var0);
      Scriptable var6 = ScriptRuntime.toObject(var0, var1, var5);
      long var7 = NativeArray.getLengthProperty(var0, var6);
      if (var7 > 2147483647L) {
         throw ScriptRuntime.rangeError("raw.length > 2147483647");
      }

      int var9 = (int)var7;
      if (var9 <= 0) {
         return "";
      }

      StringBuilder var10 = new StringBuilder();
      int var11 = 0;

      while (true) {
         Object var12 = ScriptRuntime.getObjectIndex(var6, var11, var0);
         String var13 = ScriptRuntime.toString(var12);
         var10.append(var13);
         if (++var11 == var9) {
            return var10;
         }

         if (var2.length > var11) {
            var12 = var2[var11];
            String var14 = ScriptRuntime.toString(var12);
            var10.append(var14);
         }
      }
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
         case "toSource":
            var2 = 3;
            break;
         case "valueOf":
            var2 = 4;
            break;
         case "charAt":
            var2 = 5;
            break;
         case "charCodeAt":
            var2 = 6;
            break;
         case "indexOf":
            var2 = 7;
            break;
         case "lastIndexOf":
            var2 = 8;
            break;
         case "split":
            var2 = 9;
            break;
         case "substring":
            var2 = 10;
            break;
         case "toLowerCase":
            var2 = 11;
            break;
         case "toUpperCase":
            var2 = 12;
            break;
         case "substr":
            var2 = 13;
            break;
         case "concat":
            var2 = 14;
            break;
         case "slice":
            var2 = 15;
            break;
         case "bold":
            var2 = 16;
            break;
         case "italics":
            var2 = 17;
            break;
         case "fixed":
            var2 = 18;
            break;
         case "strike":
            var2 = 19;
            break;
         case "small":
            var2 = 20;
            break;
         case "big":
            var2 = 21;
            break;
         case "blink":
            var2 = 22;
            break;
         case "sup":
            var2 = 23;
            break;
         case "sub":
            var2 = 24;
            break;
         case "fontsize":
            var2 = 25;
            break;
         case "fontcolor":
            var2 = 26;
            break;
         case "link":
            var2 = 27;
            break;
         case "anchor":
            var2 = 28;
            break;
         case "equals":
            var2 = 29;
            break;
         case "equalsIgnoreCase":
            var2 = 30;
            break;
         case "match":
            var2 = 31;
            break;
         case "search":
            var2 = 32;
            break;
         case "replace":
            var2 = 33;
            break;
         case "replaceAll":
            var2 = 34;
            break;
         case "localeCompare":
            var2 = 35;
            break;
         case "toLocaleLowerCase":
            var2 = 36;
            break;
         case "toLocaleUpperCase":
            var2 = 37;
            break;
         case "trim":
            var2 = 38;
            break;
         case "trimLeft":
            var2 = 39;
            break;
         case "trimRight":
            var2 = 40;
            break;
         case "includes":
            var2 = 41;
            break;
         case "startsWith":
            var2 = 42;
            break;
         case "endsWith":
            var2 = 43;
            break;
         case "normalize":
            var2 = 44;
            break;
         case "repeat":
            var2 = 45;
            break;
         case "codePointAt":
            var2 = 46;
            break;
         case "padStart":
            var2 = 47;
            break;
         case "padEnd":
            var2 = 48;
            break;
         case "trimStart":
            var2 = 50;
            break;
         case "trimEnd":
            var2 = 51;
            break;
         case "at":
            var2 = 52;
            break;
         default:
            var2 = 0;
      }

      return var2;
   }
}
