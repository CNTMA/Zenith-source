package org.mozilla.javascript;

import java.math.BigInteger;

public class Decompiler {
   public static final int ONLY_BODY_FLAG = 1;
   public static final int TO_SOURCE_FLAG = 2;
   public static final int INITIAL_INDENT_PROP = 1;
   public static final int INDENT_GAP_PROP = 2;
   public static final int CASE_GAP_PROP = 3;
   private static final int FUNCTION_END = 175;
   private char[] sourceBuffer = new char[128];
   private int sourceTop;
   private static final boolean printSource = false;

   String getEncodedSource() {
      return this.sourceToString(0);
   }

   int getCurrentOffset() {
      return this.sourceTop;
   }

   int markFunctionStart(int var1, boolean var2) {
      int var3 = this.getCurrentOffset();
      if (var1 != 4) {
         this.addToken(113);
         if (var2) {
            this.addToken(23);
         }

         this.append((char)var1);
      }

      return var3;
   }

   @Deprecated
   int markFunctionStart(int var1) {
      return this.markFunctionStart(var1, false);
   }

   int markFunctionEnd(int var1) {
      int var2 = this.getCurrentOffset();
      this.append('¯');
      return var2;
   }

   void addToken(int var1) {
      if (0 <= var1 && var1 <= 174) {
         this.append((char)var1);
      } else {
         throw new IllegalArgumentException();
      }
   }

   void addEOL(int var1) {
      if (0 <= var1 && var1 <= 174) {
         this.append((char)var1);
         this.append('\u0001');
      } else {
         throw new IllegalArgumentException();
      }
   }

   void addName(String var1) {
      this.addToken(39);
      this.appendString(var1);
   }

   void addString(String var1) {
      this.addToken(41);
      this.appendString(var1);
   }

   void addTemplateLiteral(String var1) {
      this.addToken(171);
      this.appendString(var1);
   }

   void addRegexp(String var1, String var2) {
      this.addToken(48);
      this.appendString('/' + var1 + '/' + var2);
   }

   void addNumber(double var1) {
      this.addToken(40);
      long var3 = (long)var1;
      if (var3 != var1) {
         var3 = Double.doubleToLongBits(var1);
         this.append('D');
         this.append((char)(var3 >> 48));
         this.append((char)(var3 >> 32));
         this.append((char)(var3 >> 16));
         this.append((char)var3);
      } else {
         if (var3 < 0L) {
            Kit.codeBug();
         }

         if (var3 <= 65535L) {
            this.append('S');
            this.append((char)var3);
         } else {
            this.append('J');
            this.append((char)(var3 >> 48));
            this.append((char)(var3 >> 32));
            this.append((char)(var3 >> 16));
            this.append((char)var3);
         }
      }
   }

   void addBigInt(BigInteger var1) {
      this.addToken(83);
      this.appendString(var1.toString());
   }

   private void appendString(String var1) {
      int var2 = var1.length();
      byte var3 = 1;
      if (var2 >= 32768) {
         var3 = 2;
      }

      int var4 = this.sourceTop + var3 + var2;
      if (var4 > this.sourceBuffer.length) {
         this.increaseSourceCapacity(var4);
      }

      if (var2 >= 32768) {
         this.sourceBuffer[this.sourceTop] = (char)(32768 | var2 >>> 16);
         this.sourceTop++;
      }

      this.sourceBuffer[this.sourceTop] = (char)var2;
      this.sourceTop++;
      var1.getChars(0, var2, this.sourceBuffer, this.sourceTop);
      this.sourceTop = var4;
   }

   private void append(char var1) {
      if (this.sourceTop == this.sourceBuffer.length) {
         this.increaseSourceCapacity(this.sourceTop + 1);
      }

      this.sourceBuffer[this.sourceTop] = var1;
      this.sourceTop++;
   }

   private void increaseSourceCapacity(int var1) {
      if (var1 <= this.sourceBuffer.length) {
         Kit.codeBug();
      }

      int var2 = this.sourceBuffer.length * 2;
      if (var2 < var1) {
         var2 = var1;
      }

      char[] var3 = new char[var2];
      System.arraycopy(this.sourceBuffer, 0, var3, 0, this.sourceTop);
      this.sourceBuffer = var3;
   }

   private String sourceToString(int var1) {
      if (var1 < 0 || this.sourceTop < var1) {
         Kit.codeBug();
      }

      return new String(this.sourceBuffer, var1, this.sourceTop - var1);
   }

   public static String decompile(String var0, int var1, UintMap var2) {
      int var3 = var0.length();
      if (var3 == 0) {
         return "";
      }

      int var4 = var2.getInt(1, 0);
      if (var4 < 0) {
         throw new IllegalArgumentException();
      }

      int var5 = var2.getInt(2, 4);
      if (var5 < 0) {
         throw new IllegalArgumentException();
      }

      int var6 = var2.getInt(3, 2);
      if (var6 < 0) {
         throw new IllegalArgumentException();
      }

      StringBuilder var7 = new StringBuilder();
      boolean var8 = 0 != (var1 & 1);
      boolean var9 = 0 != (var1 & 2);
      int var10 = 0;
      boolean var11 = false;
      int var19 = 0;
      int var13;
      if (var0.charAt(var19) == 140) {
         var19++;
         var13 = -1;
      } else {
         var13 = var0.charAt(var19 + 1);
      }

      if (!var9) {
         var7.append('\n');

         for (int var14 = 0; var14 < var4; var14++) {
            var7.append(' ');
         }
      } else if (var13 == 2) {
         var7.append('(');
      }

      while (var19 < var3) {
         switch (var0.charAt(var19)) {
            case '\u0001':
               if (!var9) {
                  boolean var20 = true;
                  if (!var11) {
                     var11 = true;
                     if (var8) {
                        var7.setLength(0);
                        var4 -= var5;
                        var20 = false;
                     }
                  }

                  if (var20) {
                     var7.append('\n');
                  }

                  if (var19 + 1 < var3) {
                     int var15 = 0;
                     char var16 = var0.charAt(var19 + 1);
                     if (var16 == 'w' || var16 == 'x') {
                        var15 = var5 - var6;
                     } else if (var16 == 'Y') {
                        var15 = var5;
                     } else if (var16 == '\'') {
                        int var17 = getSourceStringEnd(var0, var19 + 2);
                        if (var0.charAt(var17) == 'k') {
                           var15 = var5;
                        }
                     }

                     while (var15 < var4) {
                        var7.append(' ');
                        var15++;
                     }
                  }
               }
               break;
            case '\u0002':
            case '\u0003':
            case '\u0005':
            case '\u0006':
            case '\u0007':
            case '\b':
            case '!':
            case '"':
            case '#':
            case '$':
            case '%':
            case '&':
            case '1':
            case '3':
            case '6':
            case '7':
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
            case 'D':
            case 'E':
            case 'F':
            case 'G':
            case 'H':
            case 'J':
            case 'L':
            case 'M':
            case 'N':
            case 'O':
            case 'P':
            case 'Q':
            case 'R':
            case 'i':
            case 'r':
            case 's':
            case '\u0083':
            case '\u0084':
            case '\u0085':
            case '\u0086':
            case '\u0087':
            case '\u0088':
            case '\u0089':
            case '\u008a':
            case '\u008b':
            case '\u008c':
            case '\u008d':
            case '\u008e':
            case '\u008f':
            case '\u0090':
            case '\u0091':
            case '\u0092':
            case '\u0095':
            case '\u0098':
            case '\u0099':
            case '\u009a':
            case '\u009f':
            case ' ':
            case '¡':
            case '¢':
            case '£':
            case '¥':
            case '¦':
            case '\u00ad':
            default:
               throw new RuntimeException("Token: " + Token.name(var0.charAt(var19)));
            case '\u0004':
               var7.append("return");
               if (85 != getNext(var0, var3, var19)) {
                  var7.append(' ');
               }
               break;
            case '\t':
               var7.append(" | ");
               break;
            case '\n':
               var7.append(" ^ ");
               break;
            case '\u000b':
               var7.append(" & ");
               break;
            case '\f':
               var7.append(" == ");
               break;
            case '\r':
               var7.append(" != ");
               break;
            case '\u000e':
               var7.append(" < ");
               break;
            case '\u000f':
               var7.append(" <= ");
               break;
            case '\u0010':
               var7.append(" > ");
               break;
            case '\u0011':
               var7.append(" >= ");
               break;
            case '\u0012':
               var7.append(" << ");
               break;
            case '\u0013':
               var7.append(" >> ");
               break;
            case '\u0014':
               var7.append(" >>> ");
               break;
            case '\u0015':
               var7.append(" + ");
               break;
            case '\u0016':
               var7.append(" - ");
               break;
            case '\u0017':
               var7.append(" * ");
               break;
            case '\u0018':
               var7.append(" / ");
               break;
            case '\u0019':
               var7.append(" % ");
               break;
            case '\u001a':
               var7.append('!');
               break;
            case '\u001b':
               var7.append('~');
               break;
            case '\u001c':
               var7.append('+');
               break;
            case '\u001d':
               var7.append('-');
               break;
            case '\u001e':
               var7.append("new ");
               break;
            case '\u001f':
               var7.append("delete ");
               break;
            case ' ':
               var7.append("typeof ");
               break;
            case '\'':
            case '0':
               var19 = printSourceString(var0, var19 + 1, false, var7);
               continue;
            case '(':
               var19 = printSourceNumber(var0, var19 + 1, var7);
               continue;
            case ')':
               var19 = printSourceString(var0, var19 + 1, true, var7);
               continue;
            case '*':
               var7.append("null");
               break;
            case '+':
               var7.append("this");
               break;
            case ',':
               var7.append("false");
               break;
            case '-':
               var7.append("true");
               break;
            case '.':
               var7.append(" === ");
               break;
            case '/':
               var7.append(" !== ");
               break;
            case '2':
               var7.append("throw ");
               break;
            case '4':
               var7.append(" in ");
               break;
            case '5':
               var7.append(" instanceof ");
               break;
            case 'C':
               var7.append(": ");
               break;
            case 'I':
               var7.append("yield ");
               break;
            case 'K':
               var7.append(" ** ");
               break;
            case 'S':
               var19 = printSourceBigInt(var0, var19 + 1, var7);
               continue;
            case 'T':
               var7.append("try ");
               break;
            case 'U':
               var7.append(';');
               if (1 != getNext(var0, var3, var19)) {
                  var7.append(' ');
               }
               break;
            case 'V':
               var7.append('[');
               break;
            case 'W':
               var7.append(']');
               break;
            case 'X':
               var10++;
               if (1 == getNext(var0, var3, var19)) {
                  var4 += var5;
               }

               var7.append('{');
               break;
            case 'Y':
               if (!var8 || --var10 != 0) {
                  var7.append('}');
                  switch (getNext(var0, var3, var19)) {
                     case 1:
                     case 175:
                        var4 -= var5;
                        break;
                     case 117:
                     case 121:
                        var4 -= var5;
                        var7.append(' ');
                  }
               }
               break;
            case 'Z':
               var7.append('(');
               break;
            case '[':
               var7.append(')');
               if (88 == getNext(var0, var3, var19)) {
                  var7.append(' ');
               }
               break;
            case '\\':
               var7.append(", ");
               break;
            case ']':
               var7.append(" = ");
               break;
            case '^':
               var7.append(" |= ");
               break;
            case '_':
               var7.append(" ^= ");
               break;
            case '`':
               var7.append(" &= ");
               break;
            case 'a':
               var7.append(" <<= ");
               break;
            case 'b':
               var7.append(" >>= ");
               break;
            case 'c':
               var7.append(" >>>= ");
               break;
            case 'd':
               var7.append(" += ");
               break;
            case 'e':
               var7.append(" -= ");
               break;
            case 'f':
               var7.append(" *= ");
               break;
            case 'g':
               var7.append(" /= ");
               break;
            case 'h':
               var7.append(" %= ");
               break;
            case 'j':
               var7.append(" ? ");
               break;
            case 'k':
               if (1 == getNext(var0, var3, var19)) {
                  var7.append(':');
               } else {
                  var7.append(" : ");
               }
               break;
            case 'l':
               var7.append(" || ");
               break;
            case 'm':
               var7.append(" && ");
               break;
            case 'n':
               var7.append("++");
               break;
            case 'o':
               var7.append("--");
               break;
            case 'p':
               var7.append('.');
               break;
            case 'q':
               if (var0.charAt(++var19) == 23) {
                  var7.append("function* ");
                  var19++;
               } else {
                  var7.append("function ");
               }
               break;
            case 't':
               var7.append("if ");
               break;
            case 'u':
               var7.append("else ");
               break;
            case 'v':
               var7.append("switch ");
               break;
            case 'w':
               var7.append("case ");
               break;
            case 'x':
               var7.append("default");
               break;
            case 'y':
               var7.append("while ");
               break;
            case 'z':
               var7.append("do ");
               break;
            case '{':
               var7.append("for ");
               break;
            case '|':
               var7.append("break");
               if (39 == getNext(var0, var3, var19)) {
                  var7.append(' ');
               }
               break;
            case '}':
               var7.append("continue");
               if (39 == getNext(var0, var3, var19)) {
                  var7.append(' ');
               }
               break;
            case '~':
               var7.append("var ");
               break;
            case '\u007f':
               var7.append("with ");
               break;
            case '\u0080':
               var7.append("catch ");
               break;
            case '\u0081':
               var7.append("finally ");
               break;
            case '\u0082':
               var7.append("void ");
               break;
            case '\u0093':
               var7.append("..");
               break;
            case '\u0094':
               var7.append("::");
               break;
            case '\u0096':
               var7.append(".(");
               break;
            case '\u0097':
               var7.append('@');
               break;
            case '\u009b':
            case '\u009c':
            case '§':
               if (var0.charAt(var19) == 155) {
                  var7.append("get ");
               } else if (var0.charAt(var19) == 156) {
                  var7.append("set ");
               }

               var19 = printSourceString(var0, ++var19 + 1, false, var7);
               var19++;
               break;
            case '\u009d':
               var7.append("let ");
               break;
            case '\u009e':
               var7.append("const ");
               break;
            case '¤':
               var7.append("debugger;\n");
               break;
            case '¨':
               var7.append(" => ");
               break;
            case '©':
               var7.append("yield *");
               break;
            case 'ª':
               var7.append("`");
               break;
            case '«':
               var19 = printSourceString(var0, var19 + 1, false, var7);
               continue;
            case '¬':
               var7.append("${");
               break;
            case '®':
               var7.append("...");
            case '¯':
         }

         var19++;
      }

      if (!var9) {
         if (!var8) {
            var7.append('\n');
         }
      } else if (var13 == 2) {
         var7.append(')');
      }

      return var7.toString();
   }

   private static int getNext(String var0, int var1, int var2) {
      return var2 + 1 < var1 ? var0.charAt(var2 + 1) : 0;
   }

   private static int getSourceStringEnd(String var0, int var1) {
      return printSourceString(var0, var1, false, null);
   }

   private static int printSourceString(String var0, int var1, boolean var2, StringBuilder var3) {
      int var4 = var0.charAt(var1);
      var1++;
      if ((32768 & var4) != 0) {
         var4 = (32767 & var4) << 16 | var0.charAt(var1);
         var1++;
      }

      if (var3 != null) {
         String var5 = var0.substring(var1, var1 + var4);
         if (!var2) {
            var3.append(var5);
         } else {
            var3.append('"');
            var3.append(ScriptRuntime.escapeString(var5));
            var3.append('"');
         }
      }

      return var1 + var4;
   }

   private static int printSourceNumber(String var0, int var1, StringBuilder var2) {
      double var3 = 0.0;
      char var5 = var0.charAt(var1);
      var1++;
      if (var5 == 'S') {
         if (var2 != null) {
            var3 = var0.charAt(var1);
         }

         var1++;
      } else {
         if (var5 != 'J' && var5 != 'D') {
            throw new RuntimeException();
         }

         if (var2 != null) {
            long var6 = (long)var0.charAt(var1) << 48;
            var6 |= (long)var0.charAt(var1 + 1) << 32;
            var6 |= (long)var0.charAt(var1 + 2) << 16;
            var6 |= var0.charAt(var1 + 3);
            if (var5 == 'J') {
               var3 = var6;
            } else {
               var3 = Double.longBitsToDouble(var6);
            }
         }

         var1 += 4;
      }

      if (var2 != null) {
         var2.append(ScriptRuntime.numberToString(var3, 10));
      }

      return var1;
   }

   private static int printSourceBigInt(String var0, int var1, StringBuilder var2) {
      int var3 = var0.charAt(var1);
      var1++;
      if ((32768 & var3) != 0) {
         var3 = (32767 & var3) << 16 | var0.charAt(var1);
         var1++;
      }

      if (var2 != null) {
         String var4 = var0.substring(var1, var1 + var3);
         var2.append(var4);
         var2.append('n');
      }

      return var1 + var3;
   }
}
