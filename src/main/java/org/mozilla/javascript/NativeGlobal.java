package org.mozilla.javascript;

import java.io.Serializable;
import org.mozilla.javascript.xml.XMLLib;

public class NativeGlobal implements Serializable, IdFunctionCall {
   static final long serialVersionUID = 6080442165748707530L;
   private static final String URI_DECODE_RESERVED = ";/?:@&=+$,#";
   private static final int INVALID_UTF8 = Integer.MAX_VALUE;
   private static final Object FTAG = "Global";
   private static final int Id_decodeURI = 1;
   private static final int Id_decodeURIComponent = 2;
   private static final int Id_encodeURI = 3;
   private static final int Id_encodeURIComponent = 4;
   private static final int Id_escape = 5;
   private static final int Id_eval = 6;
   private static final int Id_isFinite = 7;
   private static final int Id_isNaN = 8;
   private static final int Id_isXMLName = 9;
   private static final int Id_parseFloat = 10;
   private static final int Id_parseInt = 11;
   private static final int Id_unescape = 12;
   private static final int Id_uneval = 13;
   private static final int LAST_SCOPE_FUNCTION_ID = 13;
   private static final int Id_new_CommonError = 14;

   public static void init(Context var0, Scriptable var1, boolean var2) {
      NativeGlobal var3 = new NativeGlobal();

      for (int var4 = 1; var4 <= 13; var4++) {
         byte var6 = 1;
         String var5;
         switch (var4) {
            case 1:
               var5 = "decodeURI";
               break;
            case 2:
               var5 = "decodeURIComponent";
               break;
            case 3:
               var5 = "encodeURI";
               break;
            case 4:
               var5 = "encodeURIComponent";
               break;
            case 5:
               var5 = "escape";
               break;
            case 6:
               var5 = "eval";
               break;
            case 7:
               var5 = "isFinite";
               break;
            case 8:
               var5 = "isNaN";
               break;
            case 9:
               var5 = "isXMLName";
               break;
            case 10:
               var5 = "parseFloat";
               break;
            case 11:
               var5 = "parseInt";
               var6 = 2;
               break;
            case 12:
               var5 = "unescape";
               break;
            case 13:
               var5 = "uneval";
               break;
            default:
               throw Kit.codeBug();
         }

         IdFunctionObject var7 = new IdFunctionObject(var3, FTAG, var4, var5, var6, var1);
         if (var2) {
            var7.sealObject();
         }

         var7.exportAsScopeProperty();
      }

      ScriptableObject.defineProperty(var1, "NaN", ScriptRuntime.NaNobj, 7);
      ScriptableObject.defineProperty(var1, "Infinity", ScriptRuntime.wrapNumber(Double.POSITIVE_INFINITY), 7);
      ScriptableObject.defineProperty(var1, "undefined", Undefined.instance, 7);
      ScriptableObject.defineProperty(var1, "globalThis", var1, 2);
      Scriptable var13 = ScriptableObject.ensureScriptable(ScriptableObject.getProperty(var1, "Error"));
      Scriptable var14 = ScriptableObject.ensureScriptable(ScriptableObject.getProperty(var13, "prototype"));

      for (TopLevel.NativeErrors var9 : TopLevel.NativeErrors.values()) {
         if (var9 != TopLevel.NativeErrors.Error) {
            String var10 = var9.name();
            ScriptableObject var11 = (ScriptableObject)ScriptRuntime.newBuiltinObject(var0, var1, TopLevel.Builtins.Error, ScriptRuntime.emptyArgs);
            var11.defineProperty("name", var10, 2);
            var11.defineProperty("message", "", 2);
            IdFunctionObject var12 = new IdFunctionObject(var3, FTAG, 14, var10, 1, var1);
            var12.markAsConstructor(var11);
            var12.setPrototype(var13);
            var11.put("constructor", var11, var12);
            var11.setAttributes("constructor", 2);
            var11.setPrototype(var14);
            if (var2) {
               var11.sealObject();
               var12.sealObject();
            }

            var12.setAttributes("name", 3);
            var12.setAttributes("length", 3);
            var12.exportAsScopeProperty();
         }
      }
   }

   @Override
   public Object execIdCall(IdFunctionObject var1, Context var2, Scriptable var3, Scriptable var4, Object[] var5) {
      if (var1.hasTag(FTAG)) {
         int var6 = var1.methodId();
         switch (var6) {
            case 1:
            case 2:
               String var13 = ScriptRuntime.toString(var5, 0);
               return decode(var13, var6 == 1);
            case 3:
            case 4:
               String var12 = ScriptRuntime.toString(var5, 0);
               return encode(var12, var6 == 3);
            case 5:
               return js_escape(var5);
            case 6:
               return js_eval(var2, var3, var5);
            case 7:
               if (var5.length < 1) {
                  return Boolean.FALSE;
               }

               return NativeNumber.isFinite(var5[0]);
            case 8:
               boolean var11;
               if (var5.length < 1) {
                  var11 = true;
               } else {
                  double var14 = ScriptRuntime.toNumber(var5[0]);
                  var11 = Double.isNaN(var14);
               }

               return ScriptRuntime.wrapBoolean(var11);
            case 9:
               Object var10 = var5.length == 0 ? Undefined.instance : var5[0];
               XMLLib var8 = XMLLib.extractFromScope(var3);
               return ScriptRuntime.wrapBoolean(var8.isXMLName(var2, var10));
            case 10:
               return js_parseFloat(var5);
            case 11:
               return js_parseInt(var2, var5);
            case 12:
               return js_unescape(var5);
            case 13:
               Object var7 = var5.length != 0 ? var5[0] : Undefined.instance;
               return ScriptRuntime.uneval(var2, var3, var7);
            case 14:
               return NativeError.make(var2, var3, var1, var5);
         }
      }

      throw var1.unknown();
   }

   static Object js_parseInt(Context var0, Object[] var1) {
      String var2 = ScriptRuntime.toString(var1, 0);
      int var3 = ScriptRuntime.toInt32(var1, 1);
      int var4 = var2.length();
      if (var4 == 0) {
         return ScriptRuntime.NaNobj;
      }

      boolean var5 = false;
      int var6 = 0;

      char var7;
      do {
         var7 = var2.charAt(var6);
      } while (ScriptRuntime.isStrWhiteSpaceChar(var7) && ++var6 < var4);

      if (var7 == '+' || (var5 = var7 == '-')) {
         var6++;
      }

      byte var8 = -1;
      if (var3 == 0) {
         var3 = -1;
      } else {
         if (var3 < 2 || var3 > 36) {
            return ScriptRuntime.NaNobj;
         }

         if (var3 == 16 && var4 - var6 > 1 && var2.charAt(var6) == '0') {
            var7 = var2.charAt(var6 + 1);
            if (var7 == 'x' || var7 == 'X') {
               var6 += 2;
            }
         }
      }

      if (var3 == -1) {
         var3 = 10;
         if (var4 - var6 > 1 && var2.charAt(var6) == '0') {
            var7 = var2.charAt(var6 + 1);
            if (var7 == 'x' || var7 == 'X') {
               var3 = 16;
               var6 += 2;
            } else if ('0' <= var7 && var7 <= '9' && (var0 == null || var0.getLanguageVersion() < 150)) {
               var3 = 8;
               var6++;
            }
         }
      }

      double var9 = ScriptRuntime.stringPrefixToNumber(var2, var6, var3);
      return ScriptRuntime.wrapNumber(var5 ? -var9 : var9);
   }

   static Object js_parseFloat(Object[] var0) {
      if (var0.length < 1) {
         return ScriptRuntime.NaNobj;
      }

      String var1 = ScriptRuntime.toString(var0[0]);
      int var2 = var1.length();

      for (int var3 = 0; var3 != var2; var3++) {
         char var4 = var1.charAt(var3);
         if (!ScriptRuntime.isStrWhiteSpaceChar(var4)) {
            int var5 = var3;
            if (var4 == '+' || var4 == '-') {
               if (++var5 == var2) {
                  return ScriptRuntime.NaNobj;
               }

               var4 = var1.charAt(var5);
            }

            if (var4 == 'I') {
               if (var5 + 8 <= var2 && var1.regionMatches(var5, "Infinity", 0, 8)) {
                  double var12;
                  if (var1.charAt(var3) == '-') {
                     var12 = Double.NEGATIVE_INFINITY;
                  } else {
                     var12 = Double.POSITIVE_INFINITY;
                  }

                  return ScriptRuntime.wrapNumber(var12);
               }

               return ScriptRuntime.NaNobj;
            }

            int var6 = -1;
            int var7 = -1;
            boolean var8 = false;

            label86:
            while (var5 < var2) {
               switch (var1.charAt(var5)) {
                  case '+':
                  case '-':
                     if (var7 == var5 - 1) {
                        if (var5 == var2 - 1) {
                           var5--;
                           break label86;
                        }
                        break;
                     }
                  case ',':
                  case '/':
                  case ':':
                  case ';':
                  case '<':
                  case '=':
                  case '>':
                  case '?':
                  case '@':
                  case 'A':
                  case 'B':
                  case 'C':
                  case 'D':
                  case 'F':
                  case 'G':
                  case 'H':
                  case 'I':
                  case 'J':
                  case 'K':
                  case 'L':
                  case 'M':
                  case 'N':
                  case 'O':
                  case 'P':
                  case 'Q':
                  case 'R':
                  case 'S':
                  case 'T':
                  case 'U':
                  case 'V':
                  case 'W':
                  case 'X':
                  case 'Y':
                  case 'Z':
                  case '[':
                  case '\\':
                  case ']':
                  case '^':
                  case '_':
                  case '`':
                  case 'a':
                  case 'b':
                  case 'c':
                  case 'd':
                  default:
                     break label86;
                  case '.':
                     if (var6 != -1) {
                        break label86;
                     }

                     var6 = var5;
                     break;
                  case '0':
                  case '1':
                  case '2':
                  case '3':
                  case '4':
                  case '5':
                  case '6':
                  case '7':
                  case '8':
                  case '9':
                     if (var7 != -1) {
                        var8 = true;
                     }
                     break;
                  case 'E':
                  case 'e':
                     if (var7 != -1 || var5 == var2 - 1) {
                        break label86;
                     }

                     var7 = var5;
               }

               var5++;
            }

            if (var7 != -1 && !var8) {
               var5 = var7;
            }

            var1 = var1.substring(var3, var5);

            try {
               return Double.valueOf(var1);
            } catch (NumberFormatException var10) {
               return ScriptRuntime.NaNobj;
            }
         }
      }

      return ScriptRuntime.NaNobj;
   }

   private static Object js_escape(Object[] var0) {
      boolean var1 = true;
      byte var2 = 2;
      byte var3 = 4;
      String var4 = ScriptRuntime.toString(var0, 0);
      int var5 = 7;
      if (var0.length > 1) {
         double var6 = ScriptRuntime.toNumber(var0[1]);
         if (Double.isNaN(var6) || (var5 = (int)var6) != var6 || 0 != (var5 & -8)) {
            throw Context.reportRuntimeErrorById("msg.bad.esc.mask");
         }
      }

      StringBuilder var14 = null;
      int var7 = 0;

      for (int var8 = var4.length(); var7 != var8; var7++) {
         char var9 = var4.charAt(var7);
         if (var5 == 0
            || (var9 < '0' || var9 > '9')
               && (var9 < 'A' || var9 > 'Z')
               && (var9 < 'a' || var9 > 'z')
               && var9 != '@'
               && var9 != '*'
               && var9 != '_'
               && var9 != '-'
               && var9 != '.'
               && (0 == (var5 & 4) || var9 != '/' && var9 != '+')) {
            if (var14 == null) {
               var14 = new StringBuilder(var8 + 3);
               var14.append(var4);
               var14.setLength(var7);
            }

            byte var10;
            if (var9 < 256) {
               if (var9 == ' ' && var5 == 2) {
                  var14.append('+');
                  continue;
               }

               var14.append('%');
               var10 = 2;
            } else {
               var14.append('%');
               var14.append('u');
               var10 = 4;
            }

            for (int var11 = (var10 - 1) * 4; var11 >= 0; var11 -= 4) {
               int var12 = 15 & var9 >> var11;
               int var13 = var12 < 10 ? 48 + var12 : 55 + var12;
               var14.append((char)var13);
            }
         } else if (var14 != null) {
            var14.append((char)var9);
         }
      }

      return var14 == null ? var4 : var14.toString();
   }

   private static Object js_unescape(Object[] var0) {
      String var1 = ScriptRuntime.toString(var0, 0);
      int var2 = var1.indexOf(37);
      if (var2 >= 0) {
         int var3 = var1.length();
         char[] var4 = var1.toCharArray();
         int var5 = var2;

         for (int var6 = var2; var6 != var3; var5++) {
            char var7 = var4[var6];
            if (var7 == '%' && ++var6 != var3) {
               int var8;
               int var9;
               if (var4[var6] == 'u') {
                  var9 = var6 + 1;
                  var8 = var6 + 5;
               } else {
                  var9 = var6;
                  var8 = var6 + 2;
               }

               if (var8 <= var3) {
                  int var10 = 0;

                  for (int var11 = var9; var11 != var8; var11++) {
                     var10 = Kit.xDigitToInt(var4[var11], var10);
                  }

                  if (var10 >= 0) {
                     var7 = (char)var10;
                     var6 = var8;
                  }
               }
            }

            var4[var5] = var7;
         }

         var1 = new String(var4, 0, var5);
      }

      return var1;
   }

   private static Object js_eval(Context var0, Scriptable var1, Object[] var2) {
      Scriptable var3 = ScriptableObject.getTopLevelScope(var1);
      return ScriptRuntime.evalSpecial(var0, var3, var3, var2, "eval code", 1);
   }

   static boolean isEvalFunction(Object var0) {
      if (var0 instanceof IdFunctionObject) {
         IdFunctionObject var1 = (IdFunctionObject)var0;
         if (var1.hasTag(FTAG) && var1.methodId() == 6) {
            return true;
         }
      }

      return false;
   }

   @Deprecated
   public static EcmaError constructError(Context var0, String var1, String var2, Scriptable var3) {
      return ScriptRuntime.constructError(var1, var2);
   }

   @Deprecated
   public static EcmaError constructError(Context var0, String var1, String var2, Scriptable var3, String var4, int var5, int var6, String var7) {
      return ScriptRuntime.constructError(var1, var2, var4, var5, var7, var6);
   }

   private static String encode(String var0, boolean var1) {
      byte[] var2 = null;
      StringBuilder var3 = null;
      int var4 = 0;

      for (int var5 = var0.length(); var4 != var5; var4++) {
         char var6 = var0.charAt(var4);
         if (encodeUnescaped(var6, var1)) {
            if (var3 != null) {
               var3.append(var6);
            }
         } else {
            if (var3 == null) {
               var3 = new StringBuilder(var5 + 3);
               var3.append(var0);
               var3.setLength(var4);
               var2 = new byte[6];
            }

            if ('\udc00' <= var6 && var6 <= '\udfff') {
               throw uriError();
            }

            int var7;
            if (var6 >= '\ud800' && '\udbff' >= var6) {
               if (++var4 == var5) {
                  throw uriError();
               }

               char var8 = var0.charAt(var4);
               if ('\udc00' > var8 || var8 > '\udfff') {
                  throw uriError();
               }

               var7 = (var6 - '\ud800' << 10) + (var8 - '\udc00') + 65536;
            } else {
               var7 = var6;
            }

            int var11 = oneUcs4ToUtf8Char(var2, var7);

            for (int var9 = 0; var9 < var11; var9++) {
               int var10 = 255 & var2[var9];
               var3.append('%');
               var3.append(toHexChar(var10 >>> 4));
               var3.append(toHexChar(var10 & 15));
            }
         }
      }

      return var3 == null ? var0 : var3.toString();
   }

   private static char toHexChar(int var0) {
      if (var0 >> 4 != 0) {
         Kit.codeBug();
      }

      return (char)(var0 < 10 ? var0 + 48 : var0 - 10 + 65);
   }

   private static int unHex(char var0) {
      if ('A' <= var0 && var0 <= 'F') {
         return var0 - 65 + 10;
      } else if ('a' <= var0 && var0 <= 'f') {
         return var0 - 97 + 10;
      } else {
         return 48 <= var0 && var0 <= 57 ? var0 - 48 : -1;
      }
   }

   private static int unHex(char var0, char var1) {
      int var2 = unHex(var0);
      int var3 = unHex(var1);
      return var2 >= 0 && var3 >= 0 ? var2 << 4 | var3 : -1;
   }

   private static String decode(String var0, boolean var1) {
      char[] var2 = null;
      int var3 = 0;
      int var4 = 0;
      int var5 = var0.length();

      while (var4 != var5) {
         char var6 = var0.charAt(var4);
         if (var6 == '%') {
            if (var2 == null) {
               var2 = new char[var5];
               var0.getChars(0, var4, var2, 0);
               var3 = var4;
            }

            int var7 = var4;
            if (var4 + 3 > var5) {
               throw uriError();
            }

            int var8 = unHex(var0.charAt(var4 + 1), var0.charAt(var4 + 2));
            if (var8 < 0) {
               throw uriError();
            }

            var4 += 3;
            if ((var8 & 128) == 0) {
               var6 = (char)var8;
            } else {
               if ((var8 & 192) == 128) {
                  throw uriError();
               }

               byte var9;
               int var10;
               int var11;
               if ((var8 & 32) == 0) {
                  var9 = 1;
                  var10 = var8 & 31;
                  var11 = 128;
               } else if ((var8 & 16) == 0) {
                  var9 = 2;
                  var10 = var8 & 15;
                  var11 = 2048;
               } else if ((var8 & 8) == 0) {
                  var9 = 3;
                  var10 = var8 & 7;
                  var11 = 65536;
               } else if ((var8 & 4) == 0) {
                  var9 = 4;
                  var10 = var8 & 3;
                  var11 = 2097152;
               } else {
                  if ((var8 & 2) != 0) {
                     throw uriError();
                  }

                  var9 = 5;
                  var10 = var8 & 1;
                  var11 = 67108864;
               }

               if (var4 + 3 * var9 > var5) {
                  throw uriError();
               }

               for (int var12 = 0; var12 != var9; var12++) {
                  if (var0.charAt(var4) != '%') {
                     throw uriError();
                  }

                  var8 = unHex(var0.charAt(var4 + 1), var0.charAt(var4 + 2));
                  if (var8 < 0 || (var8 & 192) != 128) {
                     throw uriError();
                  }

                  var10 = var10 << 6 | var8 & 63;
                  var4 += 3;
               }

               if (var10 >= var11 && (var10 < 55296 || var10 > 57343)) {
                  if (var10 == 65534 || var10 == 65535) {
                     var10 = 65533;
                  }
               } else {
                  var10 = Integer.MAX_VALUE;
               }

               if (var10 >= 65536) {
                  var10 -= 65536;
                  if (var10 > 1048575) {
                     throw uriError();
                  }

                  char var17 = (char)((var10 >>> 10) + 55296);
                  var6 = (char)((var10 & 1023) + 56320);
                  var2[var3++] = var17;
               } else {
                  var6 = (char)var10;
               }
            }

            if (var1 && ";/?:@&=+$,#".indexOf(var6) >= 0) {
               for (int var15 = var7; var15 != var4; var15++) {
                  var2[var3++] = var0.charAt(var15);
               }
            } else {
               var2[var3++] = var6;
            }
         } else {
            if (var2 != null) {
               var2[var3++] = var6;
            }

            var4++;
         }
      }

      return var2 == null ? var0 : new String(var2, 0, var3);
   }

   private static boolean encodeUnescaped(char var0, boolean var1) {
      if (('A' > var0 || var0 > 'Z') && ('a' > var0 || var0 > 'z') && ('0' > var0 || var0 > '9')) {
         if ("-_.!~*'()".indexOf(var0) >= 0) {
            return true;
         } else {
            return var1 ? ";/?:@&=+$,#".indexOf(var0) >= 0 : false;
         }
      } else {
         return true;
      }
   }

   private static EcmaError uriError() {
      return ScriptRuntime.constructError("URIError", ScriptRuntime.getMessageById("msg.bad.uri"));
   }

   private static int oneUcs4ToUtf8Char(byte[] var0, int var1) {
      int var2 = 1;
      if ((var1 & -128) == 0) {
         var0[0] = (byte)var1;
      } else {
         int var4 = var1 >>> 11;

         for (var2 = 2; var4 != 0; var2++) {
            var4 >>>= 5;
         }

         for (int var3 = var2; --var3 > 0; var1 >>>= 6) {
            var0[var3] = (byte)(var1 & 63 | 128);
         }

         var0[0] = (byte)(256 - (1 << 8 - var2) + var1);
      }

      return var2;
   }
}
