package org.mozilla.javascript.regexp;

import org.mozilla.javascript.Context;
import org.mozilla.javascript.IdFunctionObject;
import org.mozilla.javascript.IdScriptableObject;
import org.mozilla.javascript.Kit;
import org.mozilla.javascript.NativeObject;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.ScriptRuntimeES6;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.Symbol;
import org.mozilla.javascript.SymbolKey;
import org.mozilla.javascript.TopLevel;
import org.mozilla.javascript.Undefined;

public class NativeRegExp extends IdScriptableObject {
   private static final long serialVersionUID = 4965263491464903264L;
   private static final Object REGEXP_TAG = new Object();
   public static final int JSREG_GLOB = 1;
   public static final int JSREG_FOLD = 2;
   public static final int JSREG_MULTILINE = 4;
   public static final int JSREG_DOTALL = 8;
   public static final int JSREG_STICKY = 16;
   public static final int TEST = 0;
   public static final int MATCH = 1;
   public static final int PREFIX = 2;
   private static final boolean debug = false;
   private static final byte REOP_SIMPLE_START = 1;
   private static final byte REOP_EMPTY = 1;
   private static final byte REOP_BOL = 2;
   private static final byte REOP_EOL = 3;
   private static final byte REOP_WBDRY = 4;
   private static final byte REOP_WNONBDRY = 5;
   private static final byte REOP_DOT = 6;
   private static final byte REOP_DIGIT = 7;
   private static final byte REOP_NONDIGIT = 8;
   private static final byte REOP_ALNUM = 9;
   private static final byte REOP_NONALNUM = 10;
   private static final byte REOP_SPACE = 11;
   private static final byte REOP_NONSPACE = 12;
   private static final byte REOP_BACKREF = 13;
   private static final byte REOP_FLAT = 14;
   private static final byte REOP_FLAT1 = 15;
   private static final byte REOP_FLATi = 16;
   private static final byte REOP_FLAT1i = 17;
   private static final byte REOP_UCFLAT1 = 18;
   private static final byte REOP_UCFLAT1i = 19;
   private static final byte REOP_CLASS = 22;
   private static final byte REOP_NCLASS = 23;
   private static final byte REOP_SIMPLE_END = 23;
   private static final byte REOP_QUANT = 25;
   private static final byte REOP_STAR = 26;
   private static final byte REOP_PLUS = 27;
   private static final byte REOP_OPT = 28;
   private static final byte REOP_LPAREN = 29;
   private static final byte REOP_RPAREN = 30;
   private static final byte REOP_ALT = 31;
   private static final byte REOP_JUMP = 32;
   private static final byte REOP_ASSERT = 41;
   private static final byte REOP_ASSERT_NOT = 42;
   private static final byte REOP_ASSERTTEST = 43;
   private static final byte REOP_ASSERTNOTTEST = 44;
   private static final byte REOP_MINIMALSTAR = 45;
   private static final byte REOP_MINIMALPLUS = 46;
   private static final byte REOP_MINIMALOPT = 47;
   private static final byte REOP_MINIMALQUANT = 48;
   private static final byte REOP_ENDCHILD = 49;
   private static final byte REOP_REPEAT = 51;
   private static final byte REOP_MINIMALREPEAT = 52;
   private static final byte REOP_ALTPREREQ = 53;
   private static final byte REOP_ALTPREREQi = 54;
   private static final byte REOP_ALTPREREQ2 = 55;
   private static final byte REOP_END = 57;
   private static final int ANCHOR_BOL = -2;
   private static final int INDEX_LEN = 2;
   private static final int Id_lastIndex = 1;
   private static final int Id_source = 2;
   private static final int Id_flags = 3;
   private static final int Id_global = 4;
   private static final int Id_ignoreCase = 5;
   private static final int Id_multiline = 6;
   private static final int Id_dotAll = 7;
   private static final int Id_sticky = 8;
   private static final int MAX_INSTANCE_ID = 8;
   private static final int Id_compile = 1;
   private static final int Id_toString = 2;
   private static final int Id_toSource = 3;
   private static final int Id_exec = 4;
   private static final int Id_test = 5;
   private static final int Id_prefix = 6;
   private static final int SymbolId_match = 7;
   private static final int SymbolId_search = 8;
   private static final int MAX_PROTOTYPE_ID = 8;
   private RECompiled re;
   Object lastIndex = ScriptRuntime.zeroObj;
   private int lastIndexAttr = 6;

   public static void init(Context var0, Scriptable var1, boolean var2) {
      NativeRegExp var3 = NativeRegExpInstantiator.withLanguageVersion(var0.getLanguageVersion());
      var3.re = compileRE(var0, "", null, false);
      var3.activatePrototypeMap(8);
      var3.setParentScope(var1);
      var3.setPrototype(getObjectPrototype(var1));
      NativeRegExpCtor var4 = new NativeRegExpCtor();
      var3.defineProperty("constructor", var4, 2);
      ScriptRuntime.setFunctionProtoAndParent(var4, var0, var1);
      var4.setImmunePrototypeProperty(var3);
      if (var2) {
         var3.sealObject();
         var4.sealObject();
      }

      defineProperty(var1, "RegExp", var4, 2);
      ScriptRuntimeES6.addSymbolSpecies(var0, var1, var4);
   }

   NativeRegExp(Scriptable var1, RECompiled var2) {
      this.re = var2;
      this.setLastIndex(ScriptRuntime.zeroObj);
      ScriptRuntime.setBuiltinProtoAndParent(this, var1, TopLevel.Builtins.RegExp);
   }

   @Override
   public String getClassName() {
      return "RegExp";
   }

   @Override
   public String getTypeOf() {
      return "object";
   }

   Scriptable compile(Context var1, Scriptable var2, Object[] var3) {
      if (var3.length > 0 && var3[0] instanceof NativeRegExp) {
         if (var3.length > 1 && var3[1] != Undefined.instance) {
            throw ScriptRuntime.typeErrorById("msg.bad.regexp.compile");
         }

         NativeRegExp var6 = (NativeRegExp)var3[0];
         this.re = var6.re;
         this.setLastIndex(var6.lastIndex);
         return this;
      } else {
         String var4 = var3.length != 0 && !(var3[0] instanceof Undefined) ? escapeRegExp(var3[0]) : "";
         String var5 = var3.length > 1 && var3[1] != Undefined.instance ? ScriptRuntime.toString(var3[1]) : null;
         this.re = compileRE(var1, var4, var5, false);
         this.setLastIndex(ScriptRuntime.zeroObj);
         return this;
      }
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append('/');
      if (this.re.source.length != 0) {
         var1.append(this.re.source);
      } else {
         var1.append("(?:)");
      }

      var1.append('/');
      this.appendFlags(var1);
      return var1.toString();
   }

   private void appendFlags(StringBuilder var1) {
      if ((this.re.flags & 1) != 0) {
         var1.append('g');
      }

      if ((this.re.flags & 2) != 0) {
         var1.append('i');
      }

      if ((this.re.flags & 4) != 0) {
         var1.append('m');
      }

      if ((this.re.flags & 8) != 0) {
         var1.append('s');
      }

      if ((this.re.flags & 16) != 0) {
         var1.append('y');
      }
   }

   NativeRegExp() {
   }

   private static RegExpImpl getImpl(Context var0) {
      return (RegExpImpl)ScriptRuntime.getRegExpProxy(var0);
   }

   private static String escapeRegExp(Object var0) {
      String var1 = ScriptRuntime.toString(var0);
      StringBuilder var2 = null;
      int var3 = 0;

      for (int var4 = var1.indexOf(47); var4 > -1; var4 = var1.indexOf(47, var4 + 1)) {
         if (var4 == var3 || var1.charAt(var4 - 1) != '\\') {
            if (var2 == null) {
               var2 = new StringBuilder();
            }

            var2.append(var1, var3, var4);
            var2.append("\\/");
            var3 = var4 + 1;
         }
      }

      if (var2 != null) {
         var2.append(var1, var3, var1.length());
         var1 = var2.toString();
      }

      return var1;
   }

   Object execSub(Context var1, Scriptable var2, Object[] var3, int var4) {
      RegExpImpl var5 = getImpl(var1);
      String var6;
      if (var3.length == 0) {
         var6 = var5.input;
         if (var6 == null) {
            var6 = ScriptRuntime.toString(Undefined.instance);
         }
      } else {
         var6 = ScriptRuntime.toString(var3[0]);
      }

      boolean var7 = (this.re.flags & 1) != 0 || (this.re.flags & 16) != 0;
      double var8 = 0.0;
      if (var7) {
         var8 = ScriptRuntime.toInteger(this.lastIndex);
         if (var8 < 0.0 || var6.length() < var8) {
            this.setLastIndex(ScriptRuntime.zeroObj);
            return null;
         }
      }

      int[] var10 = new int[]{(int)var8};
      Object var11 = this.executeRegExp(var1, var2, var5, var6, var10, var4);
      if (var7) {
         if (var11 != null && var11 != Undefined.instance) {
            this.setLastIndex((double)var10[0]);
         } else {
            this.setLastIndex(ScriptRuntime.zeroObj);
         }
      }

      return var11;
   }

   static RECompiled compileRE(Context var0, String var1, String var2, boolean var3) {
      RECompiled var4 = new RECompiled(var1);
      int var5 = var1.length();
      byte var6 = 0;
      if (var2 != null) {
         for (int var7 = 0; var7 < var2.length(); var7++) {
            char var8 = var2.charAt(var7);
            byte var9 = 0;
            if (var8 == 'g') {
               var9 = 1;
            } else if (var8 == 'i') {
               var9 = 2;
            } else if (var8 == 'm') {
               var9 = 4;
            } else if (var8 == 's') {
               var9 = 8;
            } else if (var8 == 'y') {
               var9 = 16;
            } else {
               reportError("msg.invalid.re.flag", String.valueOf(var8));
            }

            if ((var6 & var9) != 0) {
               reportError("msg.invalid.re.flag", String.valueOf(var8));
            }

            var6 |= var9;
         }
      }

      var4.flags = var6;
      CompilerState var11 = new CompilerState(var0, var4.source, var5, var6);
      if (var3 && var5 > 0) {
         var11.result = new RENode((byte)14);
         var11.result.chr = var11.cpbegin[0];
         var11.result.length = var5;
         var11.result.flatIndex = 0;
         var11.progLength += 5;
      } else {
         if (!parseDisjunction(var11)) {
            return null;
         }

         if (var11.maxBackReference > var11.parenCount) {
            var11 = new CompilerState(var0, var4.source, var5, var6);
            var11.backReferenceLimit = var11.parenCount;
            if (!parseDisjunction(var11)) {
               return null;
            }
         }
      }

      var4.program = new byte[var11.progLength + 1];
      if (var11.classCount != 0) {
         var4.classList = new RECharSet[var11.classCount];
         var4.classCount = var11.classCount;
      }

      int var12 = emitREBytecode(var11, var4, 0, var11.result);
      var4.program[var12++] = 57;
      var4.parenCount = var11.parenCount;
      switch (var4.program[0]) {
         case 2:
            var4.anchorCh = -2;
         case 3:
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 9:
         case 10:
         case 11:
         case 12:
         case 13:
         case 20:
         case 21:
         case 22:
         case 23:
         case 24:
         case 25:
         case 26:
         case 27:
         case 28:
         case 29:
         case 30:
         default:
            break;
         case 14:
         case 16:
            int var14 = getIndex(var4.program, 1);
            var4.anchorCh = var4.source[var14];
            break;
         case 15:
         case 17:
            var4.anchorCh = (char)(var4.program[1] & 0xFF);
            break;
         case 18:
         case 19:
            var4.anchorCh = (char)getIndex(var4.program, 1);
            break;
         case 31:
            RENode var10 = var11.result;
            if (var10.kid.op == 2 && var10.kid2.op == 2) {
               var4.anchorCh = -2;
            }
      }

      return var4;
   }

   static boolean isDigit(char var0) {
      return '0' <= var0 && var0 <= '9';
   }

   private static boolean isWord(char var0) {
      return 'a' <= var0 && var0 <= 'z' || 'A' <= var0 && var0 <= 'Z' || isDigit(var0) || var0 == '_';
   }

   private static boolean isControlLetter(char var0) {
      return 'a' <= var0 && var0 <= 'z' || 'A' <= var0 && var0 <= 'Z';
   }

   private static boolean isLineTerm(char var0) {
      return ScriptRuntime.isJSLineTerminator(var0);
   }

   private static boolean isREWhiteSpace(int var0) {
      return ScriptRuntime.isJSWhitespaceOrLineTerminator(var0);
   }

   private static char upcase(char var0) {
      if (var0 < 128) {
         return 'a' <= var0 && var0 <= 'z' ? (char)(var0 + -32) : var0;
      }

      char var1 = Character.toUpperCase(var0);
      return var1 < 128 ? var0 : var1;
   }

   private static char downcase(char var0) {
      if (var0 < 128) {
         return 'A' <= var0 && var0 <= 'Z' ? (char)(var0 + ' ') : var0;
      }

      char var1 = Character.toLowerCase(var0);
      return var1 < 128 ? var0 : var1;
   }

   private static int toASCIIHexDigit(int var0) {
      if (var0 < 48) {
         return -1;
      }

      if (var0 <= 57) {
         return var0 - 48;
      }

      var0 |= 32;
      return 97 <= var0 && var0 <= 102 ? var0 - 97 + 10 : -1;
   }

   private static boolean parseDisjunction(CompilerState var0) {
      if (!parseAlternative(var0)) {
         return false;
      }

      char[] var1 = var0.cpbegin;
      int var2 = var0.cp;
      if (var2 != var1.length && var1[var2] == '|') {
         var0.cp++;
         RENode var3 = new RENode((byte)31);
         var3.kid = var0.result;
         if (!parseDisjunction(var0)) {
            return false;
         }

         var3.kid2 = var0.result;
         var0.result = var3;
         if (var3.kid.op == 14 && var3.kid2.op == 14) {
            var3.op = (byte)((var0.flags & 2) == 0 ? 53 : 54);
            var3.chr = var3.kid.chr;
            var3.index = var3.kid2.chr;
            var0.progLength += 13;
         } else if (var3.kid.op == 22 && var3.kid.index < 256 && var3.kid2.op == 14 && (var0.flags & 2) == 0) {
            var3.op = 55;
            var3.chr = var3.kid2.chr;
            var3.index = var3.kid.index;
            var0.progLength += 13;
         } else if (var3.kid.op == 14 && var3.kid2.op == 22 && var3.kid2.index < 256 && (var0.flags & 2) == 0) {
            var3.op = 55;
            var3.chr = var3.kid.chr;
            var3.index = var3.kid2.index;
            var0.progLength += 13;
         } else {
            var0.progLength += 9;
         }
      }

      return true;
   }

   private static boolean parseAlternative(CompilerState var0) {
      RENode var1 = null;
      RENode var2 = null;
      char[] var3 = var0.cpbegin;

      while (var0.cp != var0.cpend && var3[var0.cp] != '|' && (var0.parenNesting == 0 || var3[var0.cp] != ')')) {
         if (!parseTerm(var0)) {
            return false;
         }

         if (var1 == null) {
            var1 = var0.result;
            var2 = var1;
         } else {
            var2.next = var0.result;
         }

         while (var2.next != null) {
            var2 = var2.next;
         }
      }

      if (var1 == null) {
         var0.result = new RENode((byte)1);
      } else {
         var0.result = var1;
      }

      return true;
   }

   private static boolean calculateBitmapSize(CompilerState var0, RENode var1, char[] var2, int var3, int var4) {
      char var5 = 0;
      int var10 = 0;
      boolean var11 = false;
      var1.bmsize = 0;
      var1.sense = true;
      if (var3 == var4) {
         return true;
      }

      if (var2[var3] == '^') {
         var3++;
         var1.sense = false;
      }

      while (var3 != var4) {
         int var21;
         char var12 = '\u0000';
         byte var8 = 2;
         label101:
         switch (var2[var3]) {
            case '\\':
               int var23 = ++var3;
               var3++;
               char var6 = var2[var23];
               switch (var6) {
                  case '0':
                  case '1':
                  case '2':
                  case '3':
                  case '4':
                  case '5':
                  case '6':
                  case '7':
                     int var19 = var6 - '0';
                     var6 = var2[var3];
                     if ('0' <= var6 && var6 <= '7') {
                        var3++;
                        var19 = 8 * var19 + (var6 - '0');
                        var6 = var2[var3];
                        if ('0' <= var6 && var6 <= '7') {
                           var3++;
                           int var20 = 8 * var19 + (var6 - '0');
                           if (var20 <= 255) {
                              var19 = var20;
                           } else {
                              var3--;
                           }
                        }
                     }

                     var21 = var19;
                     break label101;
                  case '8':
                  case '9':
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
                  case 'E':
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
                  case 'T':
                  case 'U':
                  case 'V':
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
                  case 'e':
                  case 'g':
                  case 'h':
                  case 'i':
                  case 'j':
                  case 'k':
                  case 'l':
                  case 'm':
                  case 'o':
                  case 'p':
                  case 'q':
                  default:
                     var21 = var6;
                     break label101;
                  case 'D':
                  case 'S':
                  case 'W':
                  case 's':
                  case 'w':
                     var1.bmsize = 65536;
                     return true;
                  case 'b':
                     var21 = 8;
                     break label101;
                  case 'c':
                     if (var3 < var4 && isControlLetter(var2[var3])) {
                        var12 = (char)(var2[var3++] & 31);
                     } else {
                        var3--;
                     }

                     var21 = 92;
                     break label101;
                  case 'd':
                     if (var11) {
                        var1.bmsize = 65536;
                        return true;
                     }

                     var21 = 57;
                     break label101;
                  case 'f':
                     var21 = 12;
                     break label101;
                  case 'n':
                     var21 = 10;
                     break label101;
                  case 'r':
                     var21 = 13;
                     break label101;
                  case 't':
                     var21 = 9;
                     break label101;
                  case 'u':
                     var8 += 2;
                  case 'x':
                     int var7 = 0;

                     for (int var9 = 0; var9 < var8 && var3 < var4; var9++) {
                        var6 = var2[var3++];
                        var7 = Kit.xDigitToInt(var6, var7);
                        if (var7 < 0) {
                           var3 -= var9 + 1;
                           var7 = 92;
                           break;
                        }
                     }

                     var21 = var7;
                     break label101;
                  case 'v':
                     var21 = 11;
                     break label101;
               }
            default:
               var21 = var2[var3++];
         }

         if (var11) {
            if (var5 > var21) {
               reportError("msg.bad.range", "");
               return false;
            }

            var11 = false;
         } else if (var3 < var4 - 1 && var2[var3] == '-') {
            var3++;
            var11 = true;
            var5 = (char)var21;
            continue;
         }

         if ((var0.flags & 2) != 0) {
            char var13 = upcase((char)var21);
            char var14 = downcase((char)var21);
            var21 = var13 >= var14 ? var13 : var14;
         }

         if (var21 > var10) {
            var10 = var21;
         }
      }

      var1.bmsize = var10 + 1;
      return true;
   }

   private static void doFlat(CompilerState var0, char var1) {
      var0.result = new RENode((byte)14);
      var0.result.chr = var1;
      var0.result.length = 1;
      var0.result.flatIndex = -1;
      var0.progLength += 3;
   }

   private static int getDecimalValue(char var0, CompilerState var1, int var2, String var3) {
      boolean var4 = false;
      int var5 = var1.cp;
      char[] var6 = var1.cpbegin;
      int var7 = var0 - '0';

      while (var1.cp != var1.cpend) {
         var0 = var6[var1.cp];
         if (!isDigit(var0)) {
            break;
         }

         if (!var4) {
            int var8 = var7 * 10 + (var0 - '0');
            if (var8 < var2) {
               var7 = var8;
            } else {
               var4 = true;
               var7 = var2;
            }
         }

         var1.cp++;
      }

      if (var4) {
         reportError(var3, String.valueOf(var6, var5, var1.cp - var5));
      }

      return var7;
   }

   private static boolean parseTerm(CompilerState var0) {
      char[] var1;
      int var4;
      var1 = var0.cpbegin;
      char var2 = var1[var0.cp++];
      byte var3 = 2;
      var4 = var0.parenCount;
      label220:
      switch (var2) {
         case '$':
            var0.result = new RENode((byte)3);
            var0.progLength++;
            return true;
         case '(':
            RENode var34 = null;
            int var33 = var0.cp;
            if (var0.cp + 1 < var0.cpend && var1[var0.cp] == '?' && ((var2 = var1[var0.cp + 1]) == '=' || var2 == '!' || var2 == ':')) {
               var0.cp += 2;
               if (var2 == '=') {
                  var34 = new RENode((byte)41);
                  var0.progLength += 4;
               } else if (var2 == '!') {
                  var34 = new RENode((byte)42);
                  var0.progLength += 4;
               }
            } else {
               var34 = new RENode((byte)29);
               var0.progLength += 6;
               var34.parenIndex = var0.parenCount++;
            }

            var0.parenNesting++;
            if (!parseDisjunction(var0)) {
               return false;
            }

            if (var0.cp == var0.cpend || var1[var0.cp] != ')') {
               reportError("msg.unterm.paren", "");
               return false;
            }

            var0.cp++;
            var0.parenNesting--;
            if (var34 != null) {
               var34.kid = var0.result;
               var0.result = var34;
            }
            break;
         case ')':
            reportError("msg.re.unmatched.right.paren", "");
            return false;
         case '*':
         case '+':
         case '?':
            reportError("msg.bad.quant", String.valueOf(var1[var0.cp - 1]));
            return false;
         case '.':
            var0.result = new RENode((byte)6);
            var0.progLength++;
            break;
         case '[':
            var0.result = new RENode((byte)22);
            int var32 = var0.cp;

            for (var0.result.startIndex = var32; var0.cp != var0.cpend; var0.cp++) {
               if (var1[var0.cp] == '\\') {
                  var0.cp++;
               } else if (var1[var0.cp] == ']') {
                  var0.result.kidlen = var0.cp - var32;
                  var0.result.index = var0.classCount++;
                  if (!calculateBitmapSize(var0, var0.result, var1, var32, var0.cp++)) {
                     return false;
                  }

                  var0.progLength += 3;
                  break label220;
               }
            }

            reportError("msg.unterm.class", "");
            return false;
         case '\\':
            if (var0.cp >= var0.cpend) {
               reportError("msg.trail.backslash", "");
               return false;
            }

            var2 = var1[var0.cp++];
            switch (var2) {
               case '0':
                  reportWarning(var0.cx, "msg.bad.backref", "");
                  int var31 = 0;

                  while (var31 < 32 && var0.cp < var0.cpend) {
                     var2 = var1[var0.cp];
                     if (var2 < '0' || var2 > '7') {
                        break;
                     }

                     var0.cp++;
                     var31 = 8 * var31 + (var2 - '0');
                  }

                  var2 = (char)var31;
                  doFlat(var0, var2);
                  break label220;
               case '1':
               case '2':
               case '3':
               case '4':
               case '5':
               case '6':
               case '7':
               case '8':
               case '9':
                  int var7 = var0.cp - 1;
                  int var5 = getDecimalValue(var2, var0, 65535, "msg.overlarge.backref");
                  if (var5 > var0.backReferenceLimit) {
                     reportWarning(var0.cx, "msg.bad.backref", "");
                  }

                  if (var5 > var0.backReferenceLimit) {
                     var0.cp = var7;
                     if (var2 >= '8') {
                        var2 = '\\';
                        doFlat(var0, var2);
                     } else {
                        var0.cp++;
                        var5 = var2 - '0';

                        while (var5 < 32 && var0.cp < var0.cpend) {
                           var2 = var1[var0.cp];
                           if (var2 < '0' || var2 > '7') {
                              break;
                           }

                           var0.cp++;
                           var5 = 8 * var5 + (var2 - '0');
                        }

                        var2 = (char)var5;
                        doFlat(var0, var2);
                     }
                  } else {
                     var0.result = new RENode((byte)13);
                     var0.result.parenIndex = var5 - 1;
                     var0.progLength += 3;
                     if (var0.maxBackReference < var5) {
                        var0.maxBackReference = var5;
                     }
                  }
                  break label220;
               case ':':
               case ';':
               case '<':
               case '=':
               case '>':
               case '?':
               case '@':
               case 'A':
               case 'C':
               case 'E':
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
               case 'T':
               case 'U':
               case 'V':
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
               case 'e':
               case 'g':
               case 'h':
               case 'i':
               case 'j':
               case 'k':
               case 'l':
               case 'm':
               case 'o':
               case 'p':
               case 'q':
               default:
                  var0.result = new RENode((byte)14);
                  var0.result.chr = var2;
                  var0.result.length = 1;
                  var0.result.flatIndex = var0.cp - 1;
                  var0.progLength += 3;
                  break label220;
               case 'B':
                  var0.result = new RENode((byte)5);
                  var0.progLength++;
                  return true;
               case 'D':
                  var0.result = new RENode((byte)8);
                  var0.progLength++;
                  break label220;
               case 'S':
                  var0.result = new RENode((byte)12);
                  var0.progLength++;
                  break label220;
               case 'W':
                  var0.result = new RENode((byte)10);
                  var0.progLength++;
                  break label220;
               case 'b':
                  var0.result = new RENode((byte)4);
                  var0.progLength++;
                  return true;
               case 'c':
                  if (var0.cp < var0.cpend && isControlLetter(var1[var0.cp])) {
                     var2 = (char)(var1[var0.cp++] & 31);
                  } else {
                     var0.cp--;
                     var2 = '\\';
                  }

                  doFlat(var0, var2);
                  break label220;
               case 'd':
                  var0.result = new RENode((byte)7);
                  var0.progLength++;
                  break label220;
               case 'f':
                  var2 = '\f';
                  doFlat(var0, var2);
                  break label220;
               case 'n':
                  var2 = '\n';
                  doFlat(var0, var2);
                  break label220;
               case 'r':
                  var2 = '\r';
                  doFlat(var0, var2);
                  break label220;
               case 's':
                  var0.result = new RENode((byte)11);
                  var0.progLength++;
                  break label220;
               case 't':
                  var2 = '\t';
                  doFlat(var0, var2);
                  break label220;
               case 'u':
                  var3 += 2;
               case 'x':
                  int var8 = 0;

                  for (int var9 = 0; var9 < var3 && var0.cp < var0.cpend; var9++) {
                     var2 = var1[var0.cp++];
                     var8 = Kit.xDigitToInt(var2, var8);
                     if (var8 < 0) {
                        var0.cp -= var9 + 2;
                        var8 = var1[var0.cp++];
                        break;
                     }
                  }

                  var2 = (char)var8;
                  doFlat(var0, var2);
                  break label220;
               case 'v':
                  var2 = '\u000b';
                  doFlat(var0, var2);
                  break label220;
               case 'w':
                  var0.result = new RENode((byte)9);
                  var0.progLength++;
                  break label220;
            }
         case '^':
            var0.result = new RENode((byte)2);
            var0.progLength++;
            return true;
         default:
            var0.result = new RENode((byte)14);
            var0.result.chr = var2;
            var0.result.length = 1;
            var0.result.flatIndex = var0.cp - 1;
            var0.progLength += 3;
      }

      RENode var6 = var0.result;
      if (var0.cp == var0.cpend) {
         return true;
      }

      boolean var35 = false;
      switch (var1[var0.cp]) {
         case '*':
            var0.result = new RENode((byte)25);
            var0.result.min = 0;
            var0.result.max = -1;
            var0.progLength += 8;
            var35 = true;
            break;
         case '+':
            var0.result = new RENode((byte)25);
            var0.result.min = 1;
            var0.result.max = -1;
            var0.progLength += 8;
            var35 = true;
            break;
         case '?':
            var0.result = new RENode((byte)25);
            var0.result.min = 0;
            var0.result.max = 1;
            var0.progLength += 8;
            var35 = true;
            break;
         case '{':
            int var36 = 0;
            int var10 = -1;
            int var11 = var0.cp;
            if (++var0.cp < var1.length && isDigit(var2 = var1[var0.cp])) {
               var0.cp++;
               var36 = getDecimalValue(var2, var0, 65535, "msg.overlarge.min");
               if (var0.cp < var1.length) {
                  var2 = var1[var0.cp];
                  if (var2 == ',' && ++var0.cp < var1.length) {
                     var2 = var1[var0.cp];
                     if (isDigit(var2) && ++var0.cp < var1.length) {
                        var10 = getDecimalValue(var2, var0, 65535, "msg.overlarge.max");
                        var2 = var1[var0.cp];
                        if (var36 > var10) {
                           String var12 = ScriptRuntime.getMessageById("msg.max.lt.min", var10, var36);
                           throw ScriptRuntime.constructError("SyntaxError", var12);
                        }
                     }
                  } else {
                     var10 = var36;
                  }

                  if (var2 == '}') {
                     var0.result = new RENode((byte)25);
                     var0.result.min = var36;
                     var0.result.max = var10;
                     var0.progLength += 12;
                     var35 = true;
                  }
               }
            }

            if (!var35) {
               var0.cp = var11;
            }
      }

      if (!var35) {
         return true;
      }

      var0.cp++;
      var0.result.kid = var6;
      var0.result.parenIndex = var4;
      var0.result.parenCount = var0.parenCount - var4;
      if (var0.cp < var0.cpend && var1[var0.cp] == '?') {
         var0.cp++;
         var0.result.greedy = false;
      } else {
         var0.result.greedy = true;
      }

      return true;
   }

   private static void resolveForwardJump(byte[] var0, int var1, int var2) {
      if (var1 > var2) {
         throw Kit.codeBug();
      }

      addIndex(var0, var1, var2 - var1);
   }

   private static int getOffset(byte[] var0, int var1) {
      return getIndex(var0, var1);
   }

   private static int addIndex(byte[] var0, int var1, int var2) {
      if (var2 < 0) {
         throw Kit.codeBug();
      }

      if (var2 > 65535) {
         throw Context.reportRuntimeError("Too complex regexp");
      }

      var0[var1] = (byte)(var2 >> 8);
      var0[var1 + 1] = (byte)var2;
      return var1 + 2;
   }

   private static int getIndex(byte[] var0, int var1) {
      return (var0[var1] & 0xFF) << 8 | var0[var1 + 1] & 0xFF;
   }

   private static int emitREBytecode(CompilerState var0, RECompiled var1, int var2, RENode var3) {
      byte[] var7 = var1.program;

      while (var3 != null) {
         var7[var2++] = var3.op;
         switch (var3.op) {
            case 1:
               var2--;
               break;
            case 13:
               var2 = addIndex(var7, var2, var3.parenIndex);
               break;
            case 14:
               if (var3.flatIndex != -1) {
                  while (var3.next != null && var3.next.op == 14 && var3.flatIndex + var3.length == var3.next.flatIndex) {
                     var3.length = var3.length + var3.next.length;
                     var3.next = var3.next.next;
                  }
               }

               if (var3.flatIndex != -1 && var3.length > 1) {
                  if ((var0.flags & 2) != 0) {
                     var7[var2 - 1] = 16;
                  } else {
                     var7[var2 - 1] = 14;
                  }

                  var2 = addIndex(var7, var2, var3.flatIndex);
                  var2 = addIndex(var7, var2, var3.length);
               } else if (var3.chr < 256) {
                  if ((var0.flags & 2) != 0) {
                     var7[var2 - 1] = 17;
                  } else {
                     var7[var2 - 1] = 15;
                  }

                  var7[var2++] = (byte)var3.chr;
               } else {
                  if ((var0.flags & 2) != 0) {
                     var7[var2 - 1] = 19;
                  } else {
                     var7[var2 - 1] = 18;
                  }

                  var2 = addIndex(var7, var2, var3.chr);
               }
               break;
            case 22:
               if (!var3.sense) {
                  var7[var2 - 1] = 23;
               }

               var2 = addIndex(var7, var2, var3.index);
               var1.classList[var3.index] = new RECharSet(var3.bmsize, var3.startIndex, var3.kidlen, var3.sense);
               break;
            case 25:
               if (var3.min == 0 && var3.max == -1) {
                  var7[var2 - 1] = (byte)(var3.greedy ? 26 : 45);
               } else if (var3.min == 0 && var3.max == 1) {
                  var7[var2 - 1] = (byte)(var3.greedy ? 28 : 47);
               } else if (var3.min == 1 && var3.max == -1) {
                  var7[var2 - 1] = (byte)(var3.greedy ? 27 : 46);
               } else {
                  if (!var3.greedy) {
                     var7[var2 - 1] = 48;
                  }

                  var2 = addIndex(var7, var2, var3.min);
                  var2 = addIndex(var7, var2, var3.max + 1);
               }

               int var24 = addIndex(var7, var2, var3.parenCount);
               int var25 = addIndex(var7, var24, var3.parenIndex);
               int var32 = var25;
               int var26 = var25 + 2;
               var2 = emitREBytecode(var0, var1, var26, var3.kid);
               var7[var2++] = 49;
               resolveForwardJump(var7, var32, var2);
               break;
            case 29:
               var2 = addIndex(var7, var2, var3.parenIndex);
               var2 = emitREBytecode(var0, var1, var2, var3.kid);
               var7[var2++] = 30;
               var2 = addIndex(var7, var2, var3.parenIndex);
               break;
            case 41:
               int var31 = var2;
               int var18 = var2 + 2;
               var2 = emitREBytecode(var0, var1, var18, var3.kid);
               var7[var2++] = 43;
               resolveForwardJump(var7, var31, var2);
               break;
            case 42:
               int var30 = var2;
               int var16 = var2 + 2;
               var2 = emitREBytecode(var0, var1, var16, var3.kid);
               var7[var2++] = 44;
               resolveForwardJump(var7, var30, var2);
               break;
            case 53:
            case 54:
            case 55:
               boolean var8 = var3.op == 54;
               addIndex(var7, var2, var8 ? upcase(var3.chr) : var3.chr);
               var2 += 2;
               addIndex(var7, var2, var8 ? upcase((char)var3.index) : var3.index);
               var2 += 2;
            case 31:
               RENode var4 = var3.kid2;
               int var5 = var2;
               int var10 = var2 + 2;
               int var11 = emitREBytecode(var0, var1, var10, var3.kid);
               var7[var11++] = 32;
               int var6 = var11;
               int var13 = var11 + 2;
               resolveForwardJump(var7, var5, var13);
               int var14 = emitREBytecode(var0, var1, var13, var4);
               var7[var14++] = 32;
               var5 = var14;
               var2 = var14 + 2;
               resolveForwardJump(var7, var6, var2);
               resolveForwardJump(var7, var5, var2);
         }

         var3 = var3.next;
      }

      return var2;
   }

   private static void pushProgState(REGlobalData var0, int var1, int var2, int var3, REBackTrackData var4, int var5, int var6) {
      var0.stateStackTop = new REProgState(var0.stateStackTop, var1, var2, var3, var4, var5, var6);
   }

   private static REProgState popProgState(REGlobalData var0) {
      REProgState var1 = var0.stateStackTop;
      var0.stateStackTop = var1.previous;
      return var1;
   }

   private static void pushBackTrackState(REGlobalData var0, byte var1, int var2) {
      REProgState var3 = var0.stateStackTop;
      var0.backTrackStackTop = new REBackTrackData(var0, var1, var2, var0.cp, var3.continuationOp, var3.continuationPc);
   }

   private static void pushBackTrackState(REGlobalData var0, byte var1, int var2, int var3, int var4, int var5) {
      var0.backTrackStackTop = new REBackTrackData(var0, var1, var2, var3, var4, var5);
   }

   private static boolean flatNMatcher(REGlobalData var0, int var1, int var2, String var3, int var4) {
      if (var0.cp + var2 > var4) {
         return false;
      }

      for (int var5 = 0; var5 < var2; var5++) {
         if (var0.regexp.source[var1 + var5] != var3.charAt(var0.cp + var5)) {
            return false;
         }
      }

      var0.cp += var2;
      return true;
   }

   private static boolean flatNIMatcher(REGlobalData var0, int var1, int var2, String var3, int var4) {
      if (var0.cp + var2 > var4) {
         return false;
      }

      char[] var5 = var0.regexp.source;

      for (int var6 = 0; var6 < var2; var6++) {
         char var7 = var5[var1 + var6];
         char var8 = var3.charAt(var0.cp + var6);
         if (var7 != var8 && upcase(var7) != upcase(var8)) {
            return false;
         }
      }

      var0.cp += var2;
      return true;
   }

   private static boolean backrefMatcher(REGlobalData var0, int var1, String var2, int var3) {
      if (var0.parens != null && var1 < var0.parens.length) {
         int var6 = var0.parensIndex(var1);
         if (var6 == -1) {
            return true;
         }

         int var4 = var0.parensLength(var1);
         if (var0.cp + var4 > var3) {
            return false;
         }

         if ((var0.regexp.flags & 2) != 0) {
            for (int var5 = 0; var5 < var4; var5++) {
               char var7 = var2.charAt(var6 + var5);
               char var8 = var2.charAt(var0.cp + var5);
               if (var7 != var8 && upcase(var7) != upcase(var8)) {
                  return false;
               }
            }
         } else if (!var2.regionMatches(var6, var2, var0.cp, var4)) {
            return false;
         }

         var0.cp += var4;
         return true;
      } else {
         return false;
      }
   }

   private static void addCharacterToCharSet(RECharSet var0, char var1) {
      int var2 = var1 / '\b';
      if (var1 >= var0.length) {
         throw ScriptRuntime.constructError("SyntaxError", "invalid range in character class");
      }

      var0.bits[var2] = (byte)(var0.bits[var2] | 1 << (var1 & 7));
   }

   private static void addCharacterRangeToCharSet(RECharSet var0, char var1, char var2) {
      int var4 = var1 / '\b';
      int var5 = var2 / '\b';
      if (var2 < var0.length && var1 <= var2) {
         var1 = (char)(var1 & 7);
         var2 = (char)(var2 & 7);
         if (var4 == var5) {
            var0.bits[var4] = (byte)(var0.bits[var4] | 255 >> 7 - (var2 - var1) << var1);
         } else {
            var0.bits[var4] = (byte)(var0.bits[var4] | 255 << var1);

            for (int var3 = var4 + 1; var3 < var5; var3++) {
               var0.bits[var3] = -1;
            }

            var0.bits[var5] = (byte)(var0.bits[var5] | 255 >> 7 - var2);
         }
      } else {
         throw ScriptRuntime.constructError("SyntaxError", "invalid range in character class");
      }
   }

   private static void processCharSet(REGlobalData var0, RECharSet var1) {
      synchronized (var1) {
         if (!var1.converted) {
            processCharSetImpl(var0, var1);
            var1.converted = true;
         }
      }
   }

   private static void processCharSetImpl(REGlobalData var0, RECharSet var1) {
      int var2 = var1.startIndex;
      int var3 = var2 + var1.strlength;
      char var4 = 0;
      boolean var11 = false;
      int var6 = (var1.length + 7) / 8;
      var1.bits = new byte[var6];
      if (var2 != var3) {
         if (var0.regexp.source[var2] == '^') {
            assert !var1.sense;
            var2++;
         } else {
            assert var1.sense;
         }

         label197:
         while (var2 != var3) {
            char var5;
            byte var9 = 2;
            label187:
            switch (var0.regexp.source[var2]) {
               case '\\':
                  int var26 = ++var2;
                  var2++;
                  char var7 = var0.regexp.source[var26];
                  switch (var7) {
                     case '0':
                     case '1':
                     case '2':
                     case '3':
                     case '4':
                     case '5':
                     case '6':
                     case '7':
                        int var19 = var7 - '0';
                        var7 = var0.regexp.source[var2];
                        if ('0' <= var7 && var7 <= '7') {
                           var2++;
                           var19 = 8 * var19 + (var7 - '0');
                           var7 = var0.regexp.source[var2];
                           if ('0' <= var7 && var7 <= '7') {
                              var2++;
                              int var24 = 8 * var19 + (var7 - '0');
                              if (var24 <= 255) {
                                 var19 = var24;
                              } else {
                                 var2--;
                              }
                           }
                        }

                        var5 = (char)var19;
                        break label187;
                     case '8':
                     case '9':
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
                     case 'E':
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
                     case 'T':
                     case 'U':
                     case 'V':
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
                     case 'e':
                     case 'g':
                     case 'h':
                     case 'i':
                     case 'j':
                     case 'k':
                     case 'l':
                     case 'm':
                     case 'o':
                     case 'p':
                     case 'q':
                     default:
                        var5 = var7;
                        break label187;
                     case 'D':
                        if (var11) {
                           addCharacterToCharSet(var1, '-');
                           var11 = false;
                        }

                        addCharacterRangeToCharSet(var1, '\u0000', '/');
                        addCharacterRangeToCharSet(var1, ':', (char)(var1.length - 1));
                        continue;
                     case 'S':
                        if (var11) {
                           addCharacterToCharSet(var1, '-');
                           var11 = false;
                        }

                        int var23 = var1.length - 1;

                        while (true) {
                           if (var23 < 0) {
                              continue label197;
                           }

                           if (!isREWhiteSpace(var23)) {
                              addCharacterToCharSet(var1, (char)var23);
                           }

                           var23--;
                        }
                     case 'W':
                        if (var11) {
                           addCharacterToCharSet(var1, '-');
                           var11 = false;
                        }

                        int var22 = var1.length - 1;

                        while (true) {
                           if (var22 < 0) {
                              continue label197;
                           }

                           if (!isWord((char)var22)) {
                              addCharacterToCharSet(var1, (char)var22);
                           }

                           var22--;
                        }
                     case 'b':
                        var5 = '\b';
                        break label187;
                     case 'c':
                        if (var2 < var3 && isControlLetter(var0.regexp.source[var2])) {
                           var5 = (char)(var0.regexp.source[var2++] & 31);
                        } else {
                           var2--;
                           var5 = '\\';
                        }
                        break label187;
                     case 'd':
                        if (var11) {
                           addCharacterToCharSet(var1, '-');
                           var11 = false;
                        }

                        addCharacterRangeToCharSet(var1, '0', '9');
                        continue;
                     case 'f':
                        var5 = '\f';
                        break label187;
                     case 'n':
                        var5 = '\n';
                        break label187;
                     case 'r':
                        var5 = '\r';
                        break label187;
                     case 's':
                        if (var11) {
                           addCharacterToCharSet(var1, '-');
                           var11 = false;
                        }

                        int var21 = var1.length - 1;

                        while (true) {
                           if (var21 < 0) {
                              continue label197;
                           }

                           if (isREWhiteSpace(var21)) {
                              addCharacterToCharSet(var1, (char)var21);
                           }

                           var21--;
                        }
                     case 't':
                        var5 = '\t';
                        break label187;
                     case 'u':
                        var9 += 2;
                     case 'x':
                        int var8 = 0;

                        for (int var20 = 0; var20 < var9 && var2 < var3; var20++) {
                           var7 = var0.regexp.source[var2++];
                           int var12 = toASCIIHexDigit(var7);
                           if (var12 < 0) {
                              var2 -= var20 + 1;
                              var8 = 92;
                              break;
                           }

                           var8 = var8 << 4 | var12;
                        }

                        var5 = (char)var8;
                        break label187;
                     case 'v':
                        var5 = 11;
                        break label187;
                     case 'w':
                        if (var11) {
                           addCharacterToCharSet(var1, '-');
                           var11 = false;
                        }

                        for (int var10 = var1.length - 1; var10 >= 0; var10--) {
                           if (isWord((char)var10)) {
                              addCharacterToCharSet(var1, (char)var10);
                           }
                        }
                        continue;
                  }
               default:
                  var5 = var0.regexp.source[var2++];
            }

            if (!var11) {
               if ((var0.regexp.flags & 2) != 0) {
                  addCharacterToCharSet(var1, upcase(var5));
                  addCharacterToCharSet(var1, downcase(var5));
               } else {
                  addCharacterToCharSet(var1, var5);
               }

               if (var2 < var3 - 1 && var0.regexp.source[var2] == '-') {
                  var2++;
                  var11 = true;
                  var4 = var5;
               }
            } else {
               if ((var0.regexp.flags & 2) != 0) {
                  assert var4 <= var5;
                  char var18 = var4;

                  while (var18 <= var5) {
                     addCharacterToCharSet(var1, var18);
                     char var25 = upcase(var18);
                     char var13 = downcase(var18);
                     if (var18 != var25) {
                        addCharacterToCharSet(var1, var25);
                     }

                     if (var18 != var13) {
                        addCharacterToCharSet(var1, var13);
                     }

                     if (++var18 == 0) {
                        break;
                     }
                  }
               } else {
                  addCharacterRangeToCharSet(var1, var4, var5);
               }

               var11 = false;
            }
         }
      }
   }

   private static boolean classMatcher(REGlobalData var0, RECharSet var1, char var2) {
      if (!var1.converted) {
         processCharSet(var0, var1);
      }

      int var3 = var2 >> 3;
      return (var1.length == 0 || var2 >= var1.length || (var1.bits[var3] & 1 << (var2 & 7)) == 0) ^ var1.sense;
   }

   private static boolean reopIsSimple(int var0) {
      return var0 >= 1 && var0 <= 23;
   }

   private static int simpleMatch(REGlobalData var0, String var1, int var2, byte[] var3, int var4, int var5, boolean var6) {
      boolean var7 = false;
      int var13 = var0.cp;
      switch (var2) {
         case 1:
            var7 = true;
            break;
         case 2:
            if (var0.cp == 0 || var0.multiline && isLineTerm(var1.charAt(var0.cp - 1))) {
               var7 = true;
            }
            break;
         case 3:
            if (var0.cp == var5 || var0.multiline && isLineTerm(var1.charAt(var0.cp))) {
               var7 = true;
            }
            break;
         case 4:
            var7 = (var0.cp == 0 || !isWord(var1.charAt(var0.cp - 1))) ^ (var0.cp >= var5 || !isWord(var1.charAt(var0.cp)));
            break;
         case 5:
            var7 = (var0.cp == 0 || !isWord(var1.charAt(var0.cp - 1))) ^ (var0.cp < var5 && isWord(var1.charAt(var0.cp)));
            break;
         case 6:
            if (var0.cp != var5 && ((var0.regexp.flags & 8) != 0 || !isLineTerm(var1.charAt(var0.cp)))) {
               var7 = true;
               var0.cp++;
            }
            break;
         case 7:
            if (var0.cp != var5 && isDigit(var1.charAt(var0.cp))) {
               var7 = true;
               var0.cp++;
            }
            break;
         case 8:
            if (var0.cp != var5 && !isDigit(var1.charAt(var0.cp))) {
               var7 = true;
               var0.cp++;
            }
            break;
         case 9:
            if (var0.cp != var5 && isWord(var1.charAt(var0.cp))) {
               var7 = true;
               var0.cp++;
            }
            break;
         case 10:
            if (var0.cp != var5 && !isWord(var1.charAt(var0.cp))) {
               var7 = true;
               var0.cp++;
            }
            break;
         case 11:
            if (var0.cp != var5 && isREWhiteSpace(var1.charAt(var0.cp))) {
               var7 = true;
               var0.cp++;
            }
            break;
         case 12:
            if (var0.cp != var5 && !isREWhiteSpace(var1.charAt(var0.cp))) {
               var7 = true;
               var0.cp++;
            }
            break;
         case 13:
            int var9 = getIndex(var3, var4);
            var4 += 2;
            var7 = backrefMatcher(var0, var9, var1, var5);
            break;
         case 14:
            int var20 = getIndex(var3, var4);
            var4 += 2;
            int var21 = getIndex(var3, var4);
            var4 += 2;
            var7 = flatNMatcher(var0, var20, var21, var1, var5);
            break;
         case 15:
            char var19 = (char)(var3[var4++] & 0xFF);
            if (var0.cp != var5 && var1.charAt(var0.cp) == var19) {
               var7 = true;
               var0.cp++;
            }
            break;
         case 16:
            int var10 = getIndex(var3, var4);
            var4 += 2;
            int var11 = getIndex(var3, var4);
            var4 += 2;
            var7 = flatNIMatcher(var0, var10, var11, var1, var5);
            break;
         case 17:
            char var18 = (char)(var3[var4++] & 0xFF);
            if (var0.cp != var5) {
               char var22 = var1.charAt(var0.cp);
               if (var18 == var22 || upcase(var18) == upcase(var22)) {
                  var7 = true;
                  var0.cp++;
               }
            }
            break;
         case 18:
            char var17 = (char)getIndex(var3, var4);
            var4 += 2;
            if (var0.cp != var5 && var1.charAt(var0.cp) == var17) {
               var7 = true;
               var0.cp++;
            }
            break;
         case 19:
            char var8 = (char)getIndex(var3, var4);
            var4 += 2;
            if (var0.cp != var5) {
               char var14 = var1.charAt(var0.cp);
               if (var8 == var14 || upcase(var8) == upcase(var14)) {
                  var7 = true;
                  var0.cp++;
               }
            }
            break;
         case 20:
         case 21:
         default:
            throw Kit.codeBug();
         case 22:
         case 23:
            int var12 = getIndex(var3, var4);
            var4 += 2;
            if (var0.cp != var5 && classMatcher(var0, var0.regexp.classList[var12], var1.charAt(var0.cp))) {
               var0.cp++;
               var7 = true;
            }
      }

      if (var7) {
         if (!var6) {
            var0.cp = var13;
         }

         return var4;
      } else {
         var0.cp = var13;
         return -1;
      }
   }

   private static boolean executeREBytecode(Context var0, REGlobalData var1, String var2, int var3) {
      int var30 = 0;
      byte[] var5 = var1.regexp.program;
      int var6 = 57;
      int var7 = 0;
      boolean var8 = false;
      int var9 = var5[var30++];
      if (var1.regexp.anchorCh < 0 && reopIsSimple(var9)) {
         boolean var10 = false;

         while (var1.cp <= var3) {
            int var11 = simpleMatch(var1, var2, var9, var5, var30, var3, true);
            if (var11 >= 0) {
               var10 = true;
               var30 = var11;
               var9 = var5[var30++];
               break;
            }

            var1.skipped++;
            var1.cp++;
         }

         if (!var10) {
            return false;
         }
      }

      while (true) {
         ScriptRuntime.addInstructionCount(var0, 5);
         if (reopIsSimple(var9)) {
            int var59 = simpleMatch(var1, var2, var9, var5, var30, var3, true);
            var8 = var59 >= 0;
            if (var8) {
               var30 = var59;
            }
         } else {
            label210:
            switch (var9) {
               case 25:
               case 26:
               case 27:
               case 28:
               case 45:
               case 46:
               case 47:
               case 48:
                  boolean var74 = false;
                  int var58;
                  int var68;
                  switch (var9) {
                     case 25:
                        var74 = true;
                     case 48:
                        var58 = getOffset(var5, var30);
                        var30 += 2;
                        var68 = getOffset(var5, var30) - 1;
                        var30 += 2;
                        break;
                     case 26:
                        var74 = true;
                     case 45:
                        var58 = 0;
                        var68 = -1;
                        break;
                     case 27:
                        var74 = true;
                     case 46:
                        var58 = 1;
                        var68 = -1;
                        break;
                     case 28:
                        var74 = true;
                     case 47:
                        var58 = 0;
                        var68 = 1;
                        break;
                     case 29:
                     case 30:
                     case 31:
                     case 32:
                     case 33:
                     case 34:
                     case 35:
                     case 36:
                     case 37:
                     case 38:
                     case 39:
                     case 40:
                     case 41:
                     case 42:
                     case 43:
                     case 44:
                     default:
                        throw Kit.codeBug();
                  }

                  pushProgState(var1, var58, var68, var1.cp, null, var6, var7);
                  if (var74) {
                     pushBackTrackState(var1, (byte)51, var30);
                     var6 = 51;
                     var7 = var30;
                     var30 += 6;
                     var9 = var5[var30++];
                  } else if (var58 != 0) {
                     var6 = 52;
                     var7 = var30;
                     var30 += 6;
                     var9 = var5[var30++];
                  } else {
                     pushBackTrackState(var1, (byte)52, var30);
                     popProgState(var1);
                     int var43 = var30 + 4;
                     var30 = var43 + getOffset(var5, var43);
                     var9 = var5[var30++];
                  }
                  continue;
               case 29:
                  int var57 = getIndex(var5, var30);
                  var30 += 2;
                  var1.setParens(var57, var1.cp, 0);
                  var9 = var5[var30++];
                  continue;
               case 30:
                  int var56 = getIndex(var5, var30);
                  var30 += 2;
                  int var67 = var1.parensIndex(var56);
                  var1.setParens(var56, var67, var1.cp - var67);
                  var9 = var5[var30++];
                  continue;
               case 32:
                  int var55 = getOffset(var5, var30);
                  var30 += var55;
                  var9 = var5[var30++];
                  continue;
               case 33:
               case 34:
               case 35:
               case 36:
               case 37:
               case 38:
               case 39:
               case 40:
               case 50:
               case 56:
               default:
                  throw Kit.codeBug("invalid bytecode");
               case 41:
                  int var54 = var30 + getIndex(var5, var30);
                  var30 += 2;
                  var9 = var5[var30++];
                  if (!reopIsSimple(var9) || simpleMatch(var1, var2, var9, var5, var30, var3, false) >= 0) {
                     pushProgState(var1, 0, 0, var1.cp, var1.backTrackStackTop, var6, var7);
                     pushBackTrackState(var1, (byte)43, var54);
                     continue;
                  }

                  var8 = false;
                  break;
               case 42:
                  int var53 = var30 + getIndex(var5, var30);
                  var30 += 2;
                  var9 = var5[var30++];
                  if (reopIsSimple(var9)) {
                     int var66 = simpleMatch(var1, var2, var9, var5, var30, var3, false);
                     if (var66 >= 0 && var5[var66] == 44) {
                        var8 = false;
                        break;
                     }
                  }

                  pushProgState(var1, 0, 0, var1.cp, var1.backTrackStackTop, var6, var7);
                  pushBackTrackState(var1, (byte)44, var53);
                  continue;
               case 43:
               case 44:
                  REProgState var52 = popProgState(var1);
                  var1.cp = var52.index;
                  var1.backTrackStackTop = var52.backTrack;
                  var7 = var52.continuationPc;
                  var6 = var52.continuationOp;
                  if (var9 == 44) {
                     var8 = !var8;
                  }
                  break;
               case 49:
                  var8 = true;
                  var30 = var7;
                  var9 = var6;
                  continue;
               case 51:
                  int var50;
                  do {
                     REProgState var73 = popProgState(var1);
                     if (!var8) {
                        if (var73.min == 0) {
                           var8 = true;
                        }

                        var7 = var73.continuationPc;
                        var6 = var73.continuationOp;
                        var30 += 4;
                        var30 += getOffset(var5, var30);
                        break label210;
                     }

                     if (var73.min == 0 && (var1.cp == var73.index || var73.max == 0)) {
                        var8 = false;
                        var7 = var73.continuationPc;
                        var6 = var73.continuationOp;
                        var30 += 4;
                        var30 += getOffset(var5, var30);
                        break label210;
                     }

                     int var76 = var73.min;
                     int var77 = var73.max;
                     if (var76 != 0) {
                        var76--;
                     }

                     if (var77 != -1) {
                        var77--;
                     }

                     if (var77 == 0) {
                        var8 = true;
                        var7 = var73.continuationPc;
                        var6 = var73.continuationOp;
                        var30 += 4;
                        var30 += getOffset(var5, var30);
                        break label210;
                     }

                     var50 = var30 + 6;
                     byte var65 = var5[var50];
                     int var78 = var1.cp;
                     if (reopIsSimple(var65)) {
                        int var16 = simpleMatch(var1, var2, var65, var5, ++var50, var3, true);
                        if (var16 < 0) {
                           var8 = var76 == 0;
                           var7 = var73.continuationPc;
                           var6 = var73.continuationOp;
                           var30 += 4;
                           var30 += getOffset(var5, var30);
                           break label210;
                        }

                        var8 = true;
                        var50 = var16;
                     }

                     var6 = 51;
                     var7 = var30;
                     pushProgState(var1, var76, var77, var78, null, var73.continuationOp, var73.continuationPc);
                     if (var76 == 0) {
                        pushBackTrackState(var1, (byte)51, var30, var78, var73.continuationOp, var73.continuationPc);
                        int var79 = getIndex(var5, var30);
                        int var17 = getIndex(var5, var30 + 2);

                        for (int var18 = 0; var18 < var79; var18++) {
                           var1.setParens(var17 + var18, -1, 0);
                        }
                     }
                  } while (var5[var50] == 49);

                  var30 = var50;
                  var9 = var5[var30++];
                  continue;
               case 52:
                  REProgState var49 = popProgState(var1);
                  if (!var8) {
                     if (var49.max != -1 && var49.max <= 0) {
                        var7 = var49.continuationPc;
                        var6 = var49.continuationOp;
                        break;
                     }

                     pushProgState(var1, var49.min, var49.max, var1.cp, null, var49.continuationOp, var49.continuationPc);
                     var6 = 52;
                     var7 = var30;
                     int var64 = getIndex(var5, var30);
                     var30 += 2;
                     int var72 = getIndex(var5, var30);
                     var30 += 4;

                     for (int var75 = 0; var75 < var64; var75++) {
                        var1.setParens(var72 + var75, -1, 0);
                     }

                     var9 = var5[var30++];
                  } else {
                     if (var49.min == 0 && var1.cp == var49.index) {
                        var8 = false;
                        var7 = var49.continuationPc;
                        var6 = var49.continuationOp;
                        break;
                     }

                     int var63 = var49.min;
                     int var71 = var49.max;
                     if (var63 != 0) {
                        var63--;
                     }

                     if (var71 != -1) {
                        var71--;
                     }

                     pushProgState(var1, var63, var71, var1.cp, null, var49.continuationOp, var49.continuationPc);
                     if (var63 == 0) {
                        var7 = var49.continuationPc;
                        var6 = var49.continuationOp;
                        pushBackTrackState(var1, (byte)52, var30);
                        popProgState(var1);
                        int var26 = var30 + 4;
                        var30 = var26 + getOffset(var5, var26);
                        var9 = var5[var30++];
                        continue;
                     }

                     var6 = 52;
                     var7 = var30;
                     int var13 = getIndex(var5, var30);
                     var30 += 2;
                     int var14 = getIndex(var5, var30);
                     var30 += 4;

                     for (int var15 = 0; var15 < var13; var15++) {
                        var1.setParens(var14 + var15, -1, 0);
                     }

                     var9 = var5[var30++];
                  }
                  continue;
               case 53:
               case 54:
               case 55:
                  char var45 = (char)getIndex(var5, var30);
                  var30 += 2;
                  char var61 = (char)getIndex(var5, var30);
                  var30 += 2;
                  if (var1.cp == var3) {
                     var8 = false;
                     break;
                  } else {
                     char var12 = var2.charAt(var1.cp);
                     if (var9 == 55) {
                        if (var12 != var45 && !classMatcher(var1, var1.regexp.classList[var61], var12)) {
                           var8 = false;
                           break;
                        }
                     } else {
                        if (var9 == 54) {
                           var12 = upcase(var12);
                        }

                        if (var12 != var45 && var12 != var61) {
                           var8 = false;
                           break;
                        }
                     }
                  }
               case 31:
                  int var46 = var30 + getOffset(var5, var30);
                  var30 += 2;
                  var9 = var5[var30++];
                  int var62 = var1.cp;
                  if (reopIsSimple(var9)) {
                     int var69 = simpleMatch(var1, var2, var9, var5, var30, var3, true);
                     if (var69 < 0) {
                        var9 = var5[var46++];
                        var30 = var46;
                        continue;
                     }

                     var8 = true;
                     var30 = var69;
                     var9 = var5[var30++];
                  }

                  byte var70 = var5[var46++];
                  pushBackTrackState(var1, var70, var46, var62, var6, var7);
                  continue;
               case 57:
                  return true;
            }
         }

         if (!var8) {
            REBackTrackData var60 = var1.backTrackStackTop;
            if (var60 == null) {
               return false;
            }

            var1.backTrackStackTop = var60.previous;
            var1.parens = var60.parens;
            var1.cp = var60.cp;
            var1.stateStackTop = var60.stateStackTop;
            var6 = var60.continuationOp;
            var7 = var60.continuationPc;
            var30 = var60.pc;
            var9 = var60.op;
         } else {
            var9 = var5[var30++];
         }
      }
   }

   private static boolean matchRegExp(Context var0, REGlobalData var1, RECompiled var2, String var3, int var4, int var5, boolean var6) {
      if (var2.parenCount != 0) {
         var1.parens = new long[var2.parenCount];
      } else {
         var1.parens = null;
      }

      var1.backTrackStackTop = null;
      var1.stateStackTop = null;
      var1.multiline = var6 || (var2.flags & 4) != 0;
      var1.regexp = var2;
      int var7 = var1.regexp.anchorCh;

      for (int var10 = var4; var10 <= var5; var10++) {
         if (var7 >= 0) {
            while (true) {
               if (var10 == var5) {
                  return false;
               }

               char var9 = var3.charAt(var10);
               if (var9 == var7 || (var1.regexp.flags & 2) != 0 && upcase(var9) == upcase((char)var7)) {
                  break;
               }

               if ((var1.regexp.flags & 16) != 0) {
                  return false;
               }

               var10++;
            }
         }

         var1.cp = var10;
         var1.skipped = var10 - var4;

         for (int var11 = 0; var11 < var2.parenCount; var11++) {
            var1.parens[var11] = -1L;
         }

         boolean var12 = executeREBytecode(var0, var1, var3, var5);
         var1.backTrackStackTop = null;
         var1.stateStackTop = null;
         if (var12) {
            return true;
         }

         if (var7 == -2 && !var1.multiline) {
            var1.skipped = var5;
            return false;
         }

         if ((var1.regexp.flags & 16) != 0) {
            return false;
         }

         var10 = var4 + var1.skipped;
      }

      return false;
   }

   Object executeRegExp(Context var1, Scriptable var2, RegExpImpl var3, String var4, int[] var5, int var6) {
      REGlobalData var7 = new REGlobalData();
      int var8 = var5[0];
      int var9 = var4.length();
      if (var8 > var9) {
         var8 = var9;
      }

      boolean var10 = matchRegExp(var1, var7, this.re, var4, var8, var9, var3.multiline);
      if (!var10) {
         return var6 != 2 ? null : Undefined.instance;
      }

      int var11 = var7.cp;
      int var12 = var5[0] = var11;
      int var13 = var12 - (var8 + var7.skipped);
      var11 -= var13;
      Object var14;
      Scriptable var15;
      if (var6 == 0) {
         var14 = Boolean.TRUE;
         var15 = null;
      } else {
         var14 = var1.newArray(var2, 0);
         var15 = (Scriptable)var14;
         String var16 = var4.substring(var11, var11 + var13);
         var15.put(0, var15, var16);
      }

      if (this.re.parenCount == 0) {
         var3.parens = null;
         var3.lastParen = new SubString();
      } else {
         SubString var21 = null;
         var3.parens = new SubString[this.re.parenCount];

         for (int var17 = 0; var17 < this.re.parenCount; var17++) {
            int var18 = var7.parensIndex(var17);
            if (var18 != -1) {
               int var19 = var7.parensLength(var17);
               var21 = new SubString(var4, var18, var19);
               var3.parens[var17] = var21;
               if (var6 != 0) {
                  var15.put(var17 + 1, var15, var21.toString());
               }
            } else if (var6 != 0) {
               var15.put(var17 + 1, var15, Undefined.instance);
            }
         }

         var3.lastParen = var21;
      }

      if (var6 != 0) {
         var15.put("index", var15, var8 + var7.skipped);
         var15.put("input", var15, var4);
      }

      if (var3.lastMatch == null) {
         var3.lastMatch = new SubString();
         var3.leftContext = new SubString();
         var3.rightContext = new SubString();
      }

      var3.lastMatch.str = var4;
      var3.lastMatch.index = var11;
      var3.lastMatch.length = var13;
      var3.leftContext.str = var4;
      if (var1.getLanguageVersion() == 120) {
         var3.leftContext.index = var8;
         var3.leftContext.length = var7.skipped;
      } else {
         var3.leftContext.index = 0;
         var3.leftContext.length = var8 + var7.skipped;
      }

      var3.rightContext.str = var4;
      var3.rightContext.index = var12;
      var3.rightContext.length = var9 - var12;
      return var14;
   }

   int getFlags() {
      return this.re.flags;
   }

   private static void reportWarning(Context var0, String var1, String var2) {
      if (var0.hasFeature(11)) {
         String var3 = ScriptRuntime.getMessageById(var1, var2);
         Context.reportWarning(var3);
      }
   }

   private static void reportError(String var0, String var1) {
      String var2 = ScriptRuntime.getMessageById(var0, var1);
      throw ScriptRuntime.constructError("SyntaxError", var2);
   }

   @Override
   protected int getMaxInstanceId() {
      return 8;
   }

   @Override
   protected int findInstanceIdInfo(String var1) {
      byte var2;
      switch (var1) {
         case "lastIndex":
            var2 = 1;
            break;
         case "source":
            var2 = 2;
            break;
         case "flags":
            var2 = 3;
            break;
         case "global":
            var2 = 4;
            break;
         case "ignoreCase":
            var2 = 5;
            break;
         case "multiline":
            var2 = 6;
            break;
         case "dotAll":
            var2 = 7;
            break;
         case "sticky":
            var2 = 8;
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
            var5 = this.lastIndexAttr;
            break;
         case 2:
         case 3:
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
            var5 = 7;
            break;
         default:
            throw new IllegalStateException();
      }

      return instanceIdInfo(var5, var2);
   }

   @Override
   protected String getInstanceIdName(int var1) {
      switch (var1) {
         case 1:
            return "lastIndex";
         case 2:
            return "source";
         case 3:
            return "flags";
         case 4:
            return "global";
         case 5:
            return "ignoreCase";
         case 6:
            return "multiline";
         case 7:
            return "dotAll";
         case 8:
            return "sticky";
         default:
            return super.getInstanceIdName(var1);
      }
   }

   @Override
   protected Object getInstanceIdValue(int var1) {
      switch (var1) {
         case 1:
            return this.lastIndex;
         case 2:
            return new String(this.re.source);
         case 3:
            StringBuilder var2 = new StringBuilder();
            this.appendFlags(var2);
            return var2.toString();
         case 4:
            return ScriptRuntime.wrapBoolean((this.re.flags & 1) != 0);
         case 5:
            return ScriptRuntime.wrapBoolean((this.re.flags & 2) != 0);
         case 6:
            return ScriptRuntime.wrapBoolean((this.re.flags & 4) != 0);
         case 7:
            return ScriptRuntime.wrapBoolean((this.re.flags & 8) != 0);
         case 8:
            return ScriptRuntime.wrapBoolean((this.re.flags & 16) != 0);
         default:
            return super.getInstanceIdValue(var1);
      }
   }

   private void setLastIndex(Object var1) {
      if ((this.lastIndexAttr & 1) != 0) {
         throw ScriptRuntime.typeErrorById("msg.modify.readonly", "lastIndex");
      }

      this.lastIndex = var1;
   }

   @Override
   protected void setInstanceIdValue(int var1, Object var2) {
      switch (var1) {
         case 1:
            this.setLastIndex(var2);
            return;
         case 2:
         case 3:
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
            return;
         default:
            super.setInstanceIdValue(var1, var2);
      }
   }

   @Override
   protected void setInstanceIdAttributes(int var1, int var2) {
      switch (var1) {
         case 1:
            this.lastIndexAttr = var2;
            return;
         default:
            super.setInstanceIdAttributes(var1, var2);
      }
   }

   @Override
   protected void initPrototypeId(int var1) {
      if (var1 == 7) {
         this.initPrototypeMethod(REGEXP_TAG, var1, SymbolKey.MATCH, "[Symbol.match]", 1);
      } else if (var1 == 8) {
         this.initPrototypeMethod(REGEXP_TAG, var1, SymbolKey.SEARCH, "[Symbol.search]", 1);
      } else {
         String var2;
         byte var3;
         switch (var1) {
            case 1:
               var3 = 2;
               var2 = "compile";
               break;
            case 2:
               var3 = 0;
               var2 = "toString";
               break;
            case 3:
               var3 = 0;
               var2 = "toSource";
               break;
            case 4:
               var3 = 1;
               var2 = "exec";
               break;
            case 5:
               var3 = 1;
               var2 = "test";
               break;
            case 6:
               var3 = 1;
               var2 = "prefix";
               break;
            default:
               throw new IllegalArgumentException(String.valueOf(var1));
         }

         this.initPrototypeMethod(REGEXP_TAG, var1, var2, var3);
      }
   }

   @Override
   public Object execIdCall(IdFunctionObject var1, Context var2, Scriptable var3, Scriptable var4, Object[] var5) {
      if (!var1.hasTag(REGEXP_TAG)) {
         return super.execIdCall(var1, var2, var3, var4, var5);
      }

      int var6 = var1.methodId();
      switch (var6) {
         case 1:
            return realThis(var4, var1).compile(var2, var3, var5);
         case 2:
            if (var4 != var3 && var4 instanceof NativeObject) {
               Object var12 = var4.get("source", var4);
               String var8 = var12.equals(NOT_FOUND) ? "undefined" : escapeRegExp(var12);
               Object var9 = var4.get("flags", var4);
               String var10 = var9.equals(NOT_FOUND) ? "undefined" : var9.toString();
               return "/" + var8 + "/" + var10;
            }

            return realThis(var4, var1).toString();
         case 3:
            return realThis(var4, var1).toString();
         case 4:
            return realThis(var4, var1).execSub(var2, var3, var5, 1);
         case 5:
            Object var11 = realThis(var4, var1).execSub(var2, var3, var5, 0);
            return Boolean.TRUE.equals(var11) ? Boolean.TRUE : Boolean.FALSE;
         case 6:
            return realThis(var4, var1).execSub(var2, var3, var5, 2);
         case 7:
            return realThis(var4, var1).execSub(var2, var3, var5, 1);
         case 8:
            Scriptable var7 = (Scriptable)realThis(var4, var1).execSub(var2, var3, var5, 1);
            return var7 == null ? -1 : var7.get("index", var7);
         default:
            throw new IllegalArgumentException(String.valueOf(var6));
      }
   }

   private static NativeRegExp realThis(Scriptable var0, IdFunctionObject var1) {
      return ensureType(var0, NativeRegExp.class, var1);
   }

   @Override
   protected int findPrototypeId(Symbol var1) {
      if (SymbolKey.MATCH.equals(var1)) {
         return 7;
      } else {
         return SymbolKey.SEARCH.equals(var1) ? 8 : 0;
      }
   }

   @Override
   protected int findPrototypeId(String var1) {
      byte var2;
      switch (var1) {
         case "compile":
            var2 = 1;
            break;
         case "toString":
            var2 = 2;
            break;
         case "toSource":
            var2 = 3;
            break;
         case "exec":
            var2 = 4;
            break;
         case "test":
            var2 = 5;
            break;
         case "prefix":
            var2 = 6;
            break;
         default:
            var2 = 0;
      }

      return var2;
   }
}
