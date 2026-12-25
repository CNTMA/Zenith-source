package org.mozilla.javascript;

import java.io.IOException;
import java.io.Reader;
import java.math.BigInteger;

class TokenStream {
   private static final int EOF_CHAR = -1;
   private static final int REPORT_NUMBER_FORMAT_ERROR = -2;
   private static final char BYTE_ORDER_MARK = '\ufeff';
   private static final char NUMERIC_SEPARATOR = '_';
   private StringBuilder rawString = new StringBuilder();
   private boolean dirtyLine;
   String regExpFlags;
   private String string = "";
   private double number;
   private BigInteger bigInt;
   private boolean isBinary;
   private boolean isOldOctal;
   private boolean isOctal;
   private boolean isHex;
   private int quoteChar;
   private char[] stringBuffer = new char[128];
   private int stringBufferTop;
   private ObjToIntMap allStrings = new ObjToIntMap(50);
   private final int[] ungetBuffer = new int[3];
   private int ungetCursor;
   private boolean hitEOF = false;
   private int lineStart = 0;
   private int lineEndChar = -1;
   int lineno;
   private String sourceString;
   private Reader sourceReader;
   private char[] sourceBuffer;
   private int sourceEnd;
   int sourceCursor;
   int cursor;
   int tokenBeg;
   int tokenEnd;
   Token.CommentType commentType;
   private boolean xmlIsAttribute;
   private boolean xmlIsTagContent;
   private int xmlOpenTagsCount;
   private Parser parser;
   private String commentPrefix = "";
   private int commentCursor = -1;

   TokenStream(Parser var1, Reader var2, String var3, int var4) {
      this.parser = var1;
      this.lineno = var4;
      if (var2 != null) {
         if (var3 != null) {
            Kit.codeBug();
         }

         this.sourceReader = var2;
         this.sourceBuffer = new char[512];
         this.sourceEnd = 0;
      } else {
         if (var3 == null) {
            Kit.codeBug();
         }

         this.sourceString = var3;
         this.sourceEnd = var3.length();
      }

      this.sourceCursor = this.cursor = 0;
   }

   String tokenToString(int var1) {
      return "";
   }

   static boolean isKeyword(String var0, int var1, boolean var2) {
      return 0 != stringToKeyword(var0, var1, var2);
   }

   private static int stringToKeyword(String var0, int var1, boolean var2) {
      return var1 < 200 ? stringToKeywordForJS(var0) : stringToKeywordForES(var0, var2);
   }

   private static int stringToKeywordForJS(String var0) {
      byte var1 = 124;
      byte var2 = 119;
      byte var3 = 125;
      byte var4 = 120;
      byte var5 = 31;
      byte var6 = 122;
      byte var7 = 117;
      short var8 = 131;
      byte var9 = 44;
      byte var10 = 123;
      byte var11 = 113;
      byte var12 = 116;
      byte var13 = 52;
      short var14 = 157;
      byte var15 = 30;
      byte var16 = 42;
      byte var17 = 4;
      byte var18 = 118;
      byte var19 = 43;
      byte var20 = 45;
      byte var21 = 32;
      byte var22 = 126;
      short var23 = 130;
      byte var24 = 121;
      byte var25 = 127;
      byte var26 = 73;
      short var27 = 131;
      short var28 = 131;
      short var29 = 131;
      short var30 = 128;
      short var31 = 131;
      short var32 = 131;
      short var33 = 158;
      short var34 = 164;
      short var35 = 131;
      short var36 = 131;
      short var37 = 131;
      short var38 = 131;
      short var39 = 129;
      short var40 = 131;
      short var41 = 131;
      short var42 = 131;
      short var43 = 131;
      byte var44 = 53;
      short var45 = 131;
      short var46 = 131;
      short var47 = 131;
      short var48 = 131;
      short var49 = 131;
      short var50 = 131;
      short var51 = 131;
      short var52 = 131;
      short var53 = 131;
      short var54 = 131;
      short var55 = 131;
      short var56 = 131;
      byte var57 = 50;
      short var58 = 131;
      short var59 = 131;
      byte var60 = 84;
      short var61 = 131;
      short var62;
      switch (var0) {
         case "break":
            var62 = 124;
            break;
         case "case":
            var62 = 119;
            break;
         case "continue":
            var62 = 125;
            break;
         case "default":
            var62 = 120;
            break;
         case "delete":
            var62 = 31;
            break;
         case "do":
            var62 = 122;
            break;
         case "else":
            var62 = 117;
            break;
         case "export":
            var62 = 131;
            break;
         case "false":
            var62 = 44;
            break;
         case "for":
            var62 = 123;
            break;
         case "function":
            var62 = 113;
            break;
         case "if":
            var62 = 116;
            break;
         case "in":
            var62 = 52;
            break;
         case "let":
            var62 = 157;
            break;
         case "new":
            var62 = 30;
            break;
         case "null":
            var62 = 42;
            break;
         case "return":
            var62 = 4;
            break;
         case "switch":
            var62 = 118;
            break;
         case "this":
            var62 = 43;
            break;
         case "true":
            var62 = 45;
            break;
         case "typeof":
            var62 = 32;
            break;
         case "var":
            var62 = 126;
            break;
         case "void":
            var62 = 130;
            break;
         case "while":
            var62 = 121;
            break;
         case "with":
            var62 = 127;
            break;
         case "yield":
            var62 = 73;
            break;
         case "abstract":
            var62 = 131;
            break;
         case "boolean":
            var62 = 131;
            break;
         case "byte":
            var62 = 131;
            break;
         case "catch":
            var62 = 128;
            break;
         case "char":
            var62 = 131;
            break;
         case "class":
            var62 = 131;
            break;
         case "const":
            var62 = 158;
            break;
         case "debugger":
            var62 = 164;
            break;
         case "double":
            var62 = 131;
            break;
         case "enum":
            var62 = 131;
            break;
         case "extends":
            var62 = 131;
            break;
         case "final":
            var62 = 131;
            break;
         case "finally":
            var62 = 129;
            break;
         case "float":
            var62 = 131;
            break;
         case "goto":
            var62 = 131;
            break;
         case "implements":
            var62 = 131;
            break;
         case "import":
            var62 = 131;
            break;
         case "instanceof":
            var62 = 53;
            break;
         case "int":
            var62 = 131;
            break;
         case "interface":
            var62 = 131;
            break;
         case "long":
            var62 = 131;
            break;
         case "native":
            var62 = 131;
            break;
         case "package":
            var62 = 131;
            break;
         case "private":
            var62 = 131;
            break;
         case "protected":
            var62 = 131;
            break;
         case "public":
            var62 = 131;
            break;
         case "short":
            var62 = 131;
            break;
         case "static":
            var62 = 131;
            break;
         case "super":
            var62 = 131;
            break;
         case "synchronized":
            var62 = 131;
            break;
         case "throw":
            var62 = 50;
            break;
         case "throws":
            var62 = 131;
            break;
         case "transient":
            var62 = 131;
            break;
         case "try":
            var62 = 84;
            break;
         case "volatile":
            var62 = 131;
            break;
         default:
            var62 = 0;
      }

      return var62 == 0 ? 0 : var62 & 0xFF;
   }

   private static int stringToKeywordForES(String var0, boolean var1) {
      byte var2 = 124;
      byte var3 = 119;
      short var4 = 128;
      short var5 = 131;
      short var6 = 158;
      byte var7 = 125;
      short var8 = 164;
      byte var9 = 120;
      byte var10 = 31;
      byte var11 = 122;
      byte var12 = 117;
      short var13 = 131;
      short var14 = 131;
      short var15 = 129;
      byte var16 = 123;
      byte var17 = 113;
      byte var18 = 116;
      short var19 = 131;
      byte var20 = 52;
      byte var21 = 53;
      byte var22 = 30;
      byte var23 = 4;
      short var24 = 131;
      byte var25 = 118;
      byte var26 = 43;
      byte var27 = 50;
      byte var28 = 84;
      byte var29 = 32;
      byte var30 = 126;
      short var31 = 130;
      byte var32 = 121;
      byte var33 = 127;
      byte var34 = 73;
      short var35 = 131;
      short var36 = 131;
      short var37 = 131;
      short var38 = 131;
      short var39 = 131;
      short var40 = 131;
      short var41 = 131;
      short var42 = 131;
      byte var43 = 44;
      byte var44 = 42;
      byte var45 = 45;
      short var46 = 157;
      short var47 = 131;
      short var48 = 0;
      switch (var0) {
         case "break":
            var48 = 124;
            break;
         case "case":
            var48 = 119;
            break;
         case "catch":
            var48 = 128;
            break;
         case "class":
            var48 = 131;
            break;
         case "const":
            var48 = 158;
            break;
         case "continue":
            var48 = 125;
            break;
         case "debugger":
            var48 = 164;
            break;
         case "default":
            var48 = 120;
            break;
         case "delete":
            var48 = 31;
            break;
         case "do":
            var48 = 122;
            break;
         case "else":
            var48 = 117;
            break;
         case "export":
            var48 = 131;
            break;
         case "extends":
            var48 = 131;
            break;
         case "finally":
            var48 = 129;
            break;
         case "for":
            var48 = 123;
            break;
         case "function":
            var48 = 113;
            break;
         case "if":
            var48 = 116;
            break;
         case "import":
            var48 = 131;
            break;
         case "in":
            var48 = 52;
            break;
         case "instanceof":
            var48 = 53;
            break;
         case "new":
            var48 = 30;
            break;
         case "return":
            var48 = 4;
            break;
         case "super":
            var48 = 131;
            break;
         case "switch":
            var48 = 118;
            break;
         case "this":
            var48 = 43;
            break;
         case "throw":
            var48 = 50;
            break;
         case "try":
            var48 = 84;
            break;
         case "typeof":
            var48 = 32;
            break;
         case "var":
            var48 = 126;
            break;
         case "void":
            var48 = 130;
            break;
         case "while":
            var48 = 121;
            break;
         case "with":
            var48 = 127;
            break;
         case "yield":
            var48 = 73;
            break;
         case "await":
            var48 = 131;
            break;
         case "enum":
            var48 = 131;
            break;
         case "implements":
            if (var1) {
               var48 = 131;
            }
            break;
         case "interface":
            if (var1) {
               var48 = 131;
            }
            break;
         case "package":
            if (var1) {
               var48 = 131;
            }
            break;
         case "private":
            if (var1) {
               var48 = 131;
            }
            break;
         case "protected":
            if (var1) {
               var48 = 131;
            }
            break;
         case "public":
            if (var1) {
               var48 = 131;
            }
            break;
         case "false":
            var48 = 44;
            break;
         case "null":
            var48 = 42;
            break;
         case "true":
            var48 = 45;
            break;
         case "let":
            var48 = 157;
            break;
         case "static":
            if (var1) {
               var48 = 131;
            }
            break;
         default:
            var48 = 0;
      }

      return var48 == 0 ? 0 : var48 & 0xFF;
   }

   private static boolean isValidIdentifierName(String var0) {
      int var1 = 0;

      for (int var5 : var0.codePoints().toArray()) {
         if (var1++ == 0) {
            if (var5 != 36 && var5 != 95 && !Character.isUnicodeIdentifierStart(var5)) {
               return false;
            }
         } else if (var5 != 36 && var5 != 8204 && var5 != 8205 && !Character.isUnicodeIdentifierPart(var5)) {
            return false;
         }
      }

      return true;
   }

   final String getSourceString() {
      return this.sourceString;
   }

   final int getLineno() {
      return this.lineno;
   }

   final String getString() {
      return this.string;
   }

   final char getQuoteChar() {
      return (char)this.quoteChar;
   }

   final double getNumber() {
      return this.number;
   }

   final BigInteger getBigInt() {
      return this.bigInt;
   }

   final boolean isNumericBinary() {
      return this.isBinary;
   }

   final boolean isNumericOldOctal() {
      return this.isOldOctal;
   }

   final boolean isNumericOctal() {
      return this.isOctal;
   }

   final boolean isNumericHex() {
      return this.isHex;
   }

   final boolean eof() {
      return this.hitEOF;
   }

   final int getToken() throws IOException {
      int var1;
      do {
         var1 = this.getChar();
         if (var1 == -1) {
            this.tokenBeg = this.cursor - 1;
            this.tokenEnd = this.cursor;
            return 0;
         }

         if (var1 == 10) {
            this.dirtyLine = false;
            this.tokenBeg = this.cursor - 1;
            this.tokenEnd = this.cursor;
            return 1;
         }
      } while (isJSSpace(var1));

      if (var1 != 45) {
         this.dirtyLine = true;
      }

      this.tokenBeg = this.cursor - 1;
      this.tokenEnd = this.cursor;
      if (var1 == 64) {
         return 151;
      }

      boolean var3 = false;
      boolean var2;
      if (var1 == 92) {
         var1 = this.getChar();
         if (var1 == 117) {
            var2 = true;
            var3 = true;
            this.stringBufferTop = 0;
         } else {
            var2 = false;
            this.ungetChar(var1);
            var1 = 92;
         }
      } else {
         var2 = Character.isUnicodeIdentifierStart(var1) || var1 == 36 || var1 == 95;
         if (var2) {
            this.stringBufferTop = 0;
            this.addToString(var1);
         }
      }

      if (var2) {
         boolean var27 = var3;

         label520:
         while (true) {
            if (!var3) {
               var1 = this.getChar();
               if (var1 == 92) {
                  var1 = this.getChar();
                  if (var1 != 117) {
                     this.parser.addError("msg.illegal.character", var1);
                     return -1;
                  }

                  var3 = true;
                  var27 = true;
               } else {
                  if (var1 == -1 || var1 == 65279 || !Character.isUnicodeIdentifierPart(var1) && var1 != 36) {
                     break;
                  }

                  this.addToString(var1);
               }
            } else {
               int var31 = 0;
               if (!this.matchTemplateLiteralChar(123)) {
                  for (int var34 = 0; var34 != 4; var34++) {
                     var1 = this.getChar();
                     var31 = Kit.xDigitToInt(var1, var31);
                     if (var31 < 0) {
                        this.parser.reportError("msg.invalid.escape");
                        break;
                     }
                  }
               } else {
                  while (true) {
                     var1 = this.getTemplateLiteralChar();
                     if (var1 != 125) {
                        var31 = Kit.xDigitToInt(var1, var31);
                        if (var31 >= 0) {
                           continue;
                        }
                     }

                     if (var31 < 0 || var31 > 1114111) {
                        this.parser.reportError("msg.invalid.escape");
                        break label520;
                     }
                     break;
                  }
               }

               if (var31 < 0) {
                  this.parser.addError("msg.invalid.escape");
                  return -1;
               }

               this.addToString(var31);
               var3 = false;
            }
         }

         this.ungetChar(var1);
         String var32 = this.getStringFromBuffer();
         if (!var27 || this.parser.compilerEnv.getLanguageVersion() >= 200) {
            int var35 = stringToKeyword(var32, this.parser.compilerEnv.getLanguageVersion(), this.parser.inUseStrictDirective());
            if (var35 != 0) {
               if ((var35 == 157 || var35 == 73) && this.parser.compilerEnv.getLanguageVersion() < 170) {
                  this.string = var35 == 157 ? "let" : "yield";
                  var35 = 39;
               }

               this.string = (String)this.allStrings.intern(var32);
               if (var35 != 131) {
                  return var35;
               }

               if (this.parser.compilerEnv.getLanguageVersion() >= 200) {
                  return var35;
               }

               if (!this.parser.compilerEnv.isReservedKeywordAsIdentifier()) {
                  return var35;
               }
            }
         } else if (isKeyword(var32, this.parser.compilerEnv.getLanguageVersion(), this.parser.inUseStrictDirective())) {
            var32 = convertLastCharToHex(var32);
         }

         if (var27 && this.parser.compilerEnv.getLanguageVersion() >= 200 && !isValidIdentifierName(var32)) {
            this.parser.reportError("msg.invalid.escape");
            return -1;
         } else {
            this.string = (String)this.allStrings.intern(var32);
            return 39;
         }
      } else if (isDigit(var1) || var1 == 46 && isDigit(this.peekChar())) {
         this.stringBufferTop = 0;
         byte var26 = 10;
         this.isHex = this.isOldOctal = this.isOctal = this.isBinary = false;
         boolean var30 = this.parser.compilerEnv.getLanguageVersion() >= 200;
         if (var1 == 48) {
            var1 = this.getChar();
            if (var1 != 120 && var1 != 88) {
               if (!var30 || var1 != 111 && var1 != 79) {
                  if (!var30 || var1 != 98 && var1 != 66) {
                     if (isDigit(var1)) {
                        var26 = 8;
                        this.isOldOctal = true;
                     } else {
                        this.addToString(48);
                     }
                  } else {
                     var26 = 2;
                     this.isBinary = true;
                     var1 = this.getChar();
                  }
               } else {
                  var26 = 8;
                  this.isOctal = true;
                  var1 = this.getChar();
               }
            } else {
               var26 = 16;
               this.isHex = true;
               var1 = this.getChar();
            }
         }

         int var33 = this.stringBufferTop;
         if (var26 != 10 && var26 != 16 && (var26 != 8 || this.isOldOctal) && var26 != 2) {
            while (isDigit(var1)) {
               if (var1 >= 56) {
                  this.parser.addWarning("msg.bad.octal.literal", var1 == 56 ? "8" : "9");
                  var26 = 10;
                  var1 = this.readDigits(var26, var1);
                  if (var1 == -2) {
                     this.parser.addError("msg.caught.nfe");
                     return -1;
                  }
                  break;
               }

               this.addToString(var1);
               var1 = this.getChar();
            }
         } else {
            var1 = this.readDigits(var26, var1);
            if (var1 == -2) {
               this.parser.addError("msg.caught.nfe");
               return -1;
            }
         }

         if (this.stringBufferTop != var33 || !this.isBinary && !this.isOctal && !this.isHex) {
            boolean var37 = true;
            boolean var38 = false;
            if (var30 && var1 == 110) {
               var38 = true;
               var1 = this.getChar();
            } else if (var26 == 10 && (var1 == 46 || var1 == 101 || var1 == 69)) {
               var37 = false;
               if (var1 == 46) {
                  var37 = false;
                  this.addToString(var1);
                  var1 = this.getChar();
                  var1 = this.readDigits(var26, var1);
                  if (var1 == -2) {
                     this.parser.addError("msg.caught.nfe");
                     return -1;
                  }
               }

               if (var1 == 101 || var1 == 69) {
                  var37 = false;
                  this.addToString(var1);
                  var1 = this.getChar();
                  if (var1 == 43 || var1 == 45) {
                     this.addToString(var1);
                     var1 = this.getChar();
                  }

                  if (!isDigit(var1)) {
                     this.parser.addError("msg.missing.exponent");
                     return -1;
                  }

                  var1 = this.readDigits(var26, var1);
                  if (var1 == -2) {
                     this.parser.addError("msg.caught.nfe");
                     return -1;
                  }
               }
            }

            this.ungetChar(var1);
            String var9 = this.getStringFromBuffer();
            this.string = var9;
            int var10 = var9.indexOf(95);
            if (var10 != -1) {
               char[] var11 = var9.toCharArray();

               for (int var12 = var10 + 1; var12 < var11.length; var12++) {
                  if (var11[var12] != '_') {
                     var11[var10++] = var11[var12];
                  }
               }

               var9 = new String(var11, 0, var10);
            }

            if (var38) {
               this.bigInt = new BigInteger(var9, var26);
               return 83;
            }

            double var39;
            if (var26 == 10 && !var37) {
               try {
                  var39 = Double.parseDouble(var9);
               } catch (NumberFormatException var14) {
                  this.parser.addError("msg.caught.nfe");
                  return -1;
               }
            } else {
               var39 = ScriptRuntime.stringPrefixToNumber(var9, 0, var26);
            }

            this.number = var39;
            return 40;
         } else {
            this.parser.addError("msg.caught.nfe");
            return -1;
         }
      } else if (var1 != 34 && var1 != 39) {
         if (var1 == 35 && this.cursor == 1 && this.peekChar() == 33 && !this.parser.calledByCompileFunction) {
            this.skipLine();
            return 165;
         }

         switch (var1) {
            case 33:
               if (this.matchChar(61)) {
                  if (this.matchChar(61)) {
                     return 47;
                  }

                  return 13;
               }

               return 26;
            case 34:
            case 35:
            case 36:
            case 39:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 64:
            case 65:
            case 66:
            case 67:
            case 68:
            case 69:
            case 70:
            case 71:
            case 72:
            case 73:
            case 74:
            case 75:
            case 76:
            case 77:
            case 78:
            case 79:
            case 80:
            case 81:
            case 82:
            case 83:
            case 84:
            case 85:
            case 86:
            case 87:
            case 88:
            case 89:
            case 90:
            case 92:
            case 95:
            case 97:
            case 98:
            case 99:
            case 100:
            case 101:
            case 102:
            case 103:
            case 104:
            case 105:
            case 106:
            case 107:
            case 108:
            case 109:
            case 110:
            case 111:
            case 112:
            case 113:
            case 114:
            case 115:
            case 116:
            case 117:
            case 118:
            case 119:
            case 120:
            case 121:
            case 122:
            default:
               this.parser.addError("msg.illegal.character", var1);
               return -1;
            case 37:
               if (this.matchChar(61)) {
                  return 104;
               }

               return 25;
            case 38:
               if (this.matchChar(38)) {
                  return 109;
               } else {
                  if (this.matchChar(61)) {
                     return 96;
                  }

                  return 11;
               }
            case 40:
               return 90;
            case 41:
               return 91;
            case 42:
               if (this.parser.compilerEnv.getLanguageVersion() >= 200 && this.matchChar(42)) {
                  if (this.matchChar(61)) {
                     return 105;
                  }

                  return 75;
               } else {
                  if (this.matchChar(61)) {
                     return 102;
                  }

                  return 23;
               }
            case 43:
               if (this.matchChar(61)) {
                  return 100;
               } else {
                  if (this.matchChar(43)) {
                     return 110;
                  }

                  return 21;
               }
            case 44:
               return 92;
            case 45:
               byte var18;
               if (this.matchChar(61)) {
                  var18 = 101;
               } else if (this.matchChar(45)) {
                  if (!this.dirtyLine && this.matchChar(62)) {
                     this.markCommentStart("--");
                     this.skipLine();
                     this.commentType = Token.CommentType.HTML;
                     return 165;
                  }

                  var18 = 111;
               } else {
                  var18 = 22;
               }

               this.dirtyLine = true;
               return var18;
            case 46:
               if (this.matchChar(46)) {
                  if (this.parser.compilerEnv.getLanguageVersion() >= 180 && this.matchChar(46)) {
                     return 174;
                  }

                  return 147;
               } else {
                  if (this.matchChar(40)) {
                     return 150;
                  }

                  return 112;
               }
            case 47:
               this.markCommentStart();
               if (this.matchChar(47)) {
                  this.tokenBeg = this.cursor - 2;
                  this.skipLine();
                  this.commentType = Token.CommentType.LINE;
                  return 165;
               } else if (this.matchChar(42)) {
                  boolean var25 = false;
                  this.tokenBeg = this.cursor - 2;
                  if (this.matchChar(42)) {
                     var25 = true;
                     this.commentType = Token.CommentType.JSDOC;
                  } else {
                     this.commentType = Token.CommentType.BLOCK_COMMENT;
                  }

                  while (true) {
                     var1 = this.getChar();
                     if (var1 == -1) {
                        this.tokenEnd = this.cursor - 1;
                        this.parser.addError("msg.unterminated.comment");
                        return 165;
                     }

                     if (var1 == 42) {
                        var25 = true;
                     } else if (var1 == 47) {
                        if (var25) {
                           this.tokenEnd = this.cursor;
                           return 165;
                        }
                     } else {
                        var25 = false;
                        this.tokenEnd = this.cursor;
                     }
                  }
               } else {
                  if (this.matchChar(61)) {
                     return 103;
                  }

                  return 24;
               }
            case 58:
               if (this.matchChar(58)) {
                  return 148;
               }

               return 107;
            case 59:
               return 85;
            case 60:
               if (this.matchChar(33)) {
                  if (this.matchChar(45)) {
                     if (this.matchChar(45)) {
                        this.tokenBeg = this.cursor - 4;
                        this.skipLine();
                        this.commentType = Token.CommentType.HTML;
                        return 165;
                     }

                     this.ungetCharIgnoreLineEnd(45);
                  }

                  this.ungetCharIgnoreLineEnd(33);
               }

               if (this.matchChar(60)) {
                  if (this.matchChar(61)) {
                     return 97;
                  }

                  return 18;
               } else {
                  if (this.matchChar(61)) {
                     return 15;
                  }

                  return 14;
               }
            case 61:
               if (this.matchChar(61)) {
                  if (this.matchChar(61)) {
                     return 46;
                  }

                  return 12;
               } else {
                  if (this.matchChar(62)) {
                     return 168;
                  }

                  return 93;
               }
            case 62:
               if (this.matchChar(62)) {
                  if (this.matchChar(62)) {
                     if (this.matchChar(61)) {
                        return 99;
                     }

                     return 20;
                  } else {
                     if (this.matchChar(61)) {
                        return 98;
                     }

                     return 19;
                  }
               } else {
                  if (this.matchChar(61)) {
                     return 17;
                  }

                  return 16;
               }
            case 63:
               return 106;
            case 91:
               return 86;
            case 93:
               return 87;
            case 94:
               if (this.matchChar(61)) {
                  return 95;
               }

               return 10;
            case 96:
               return 170;
            case 123:
               return 88;
            case 124:
               if (this.matchChar(124)) {
                  return 108;
               } else {
                  if (this.matchChar(61)) {
                     return 94;
                  }

                  return 9;
               }
            case 125:
               return 89;
            case 126:
               return 27;
         }
      } else {
         this.quoteChar = var1;
         this.stringBufferTop = 0;
         var1 = this.getCharIgnoreLineEnd(false);

         label565:
         while (var1 != this.quoteChar) {
            boolean var4 = false;
            if (var1 == -1) {
               var4 = true;
            } else if (var1 == 10) {
               switch (this.lineEndChar) {
                  case 10:
                  case 13:
                     var4 = true;
                     break;
                  case 8232:
                  case 8233:
                     var1 = this.lineEndChar;
               }
            }

            if (var4) {
               this.ungetCharIgnoreLineEnd(var1);
               this.tokenEnd = this.cursor;
               this.parser.addError("msg.unterminated.string.lit");
               return -1;
            }

            if (var1 == 92) {
               var1 = this.getChar();
               switch (var1) {
                  case 10:
                     var1 = this.getChar();
                     continue;
                  case 98:
                     var1 = 8;
                     break;
                  case 102:
                     var1 = 12;
                     break;
                  case 110:
                     var1 = 10;
                     break;
                  case 114:
                     var1 = 13;
                     break;
                  case 116:
                     var1 = 9;
                     break;
                  case 117:
                     int var6 = this.stringBufferTop;
                     this.addToString(117);
                     int var29 = 0;
                     if (!this.matchChar(123)) {
                        for (int var36 = 0; var36 != 4; var36++) {
                           var1 = this.getChar();
                           var29 = Kit.xDigitToInt(var1, var29);
                           if (var29 < 0) {
                              if (this.parser.compilerEnv.getLanguageVersion() >= 200) {
                                 this.parser.reportError("msg.invalid.escape");
                              }
                              continue label565;
                           }

                           this.addToString(var1);
                        }
                     } else {
                        while (true) {
                           var1 = this.getChar();
                           if (var1 == 125) {
                              this.addToString(var1);
                           } else {
                              var29 = Kit.xDigitToInt(var1, var29);
                              if (var29 >= 0) {
                                 this.addToString(var1);
                                 continue;
                              }
                           }

                           if (var29 < 0 || var29 > 1114111) {
                              this.parser.reportError("msg.invalid.escape");
                              continue label565;
                           }
                           break;
                        }
                     }

                     this.stringBufferTop = var6;
                     var1 = var29;
                     break;
                  case 118:
                     var1 = 11;
                     break;
                  case 120:
                     var1 = this.getChar();
                     int var5 = Kit.xDigitToInt(var1, 0);
                     if (var5 < 0) {
                        this.addToString(120);
                        continue;
                     }

                     int var7 = var1;
                     var1 = this.getChar();
                     var5 = Kit.xDigitToInt(var1, var5);
                     if (var5 < 0) {
                        this.addToString(120);
                        this.addToString(var7);
                        continue;
                     }

                     var1 = var5;
                     break;
                  default:
                     if (48 <= var1 && var1 < 56) {
                        int var8 = var1 - 48;
                        var1 = this.getChar();
                        if (48 <= var1 && var1 < 56) {
                           var8 = 8 * var8 + var1 - 48;
                           var1 = this.getChar();
                           if (48 <= var1 && var1 < 56 && var8 <= 31) {
                              var8 = 8 * var8 + var1 - 48;
                              var1 = this.getChar();
                           }
                        }

                        this.ungetChar(var1);
                        var1 = var8;
                     }
               }
            }

            this.addToString(var1);
            var1 = this.getChar(false);
         }

         String var24 = this.getStringFromBuffer();
         this.string = (String)this.allStrings.intern(var24);
         return 41;
      }
   }

   private int readDigits(int var1, int var2) throws IOException {
      if (!isDigit(var1, var2)) {
         return var2;
      }

      this.addToString(var2);
      var2 = this.getChar();
      if (var2 == -1) {
         return -1;
      }

      while (true) {
         while (var2 != 95) {
            if (!isDigit(var1, var2)) {
               return var2;
            }

            this.addToString(var2);
            var2 = this.getChar();
            if (var2 == -1) {
               return -1;
            }
         }

         var2 = this.getChar();
         if (var2 == 10 || var2 == -1) {
            return -2;
         }

         if (!isDigit(var1, var2)) {
            this.ungetChar(var2);
            return 95;
         }

         this.addToString(95);
      }
   }

   private static boolean isAlpha(int var0) {
      return var0 <= 90 ? 65 <= var0 : 97 <= var0 && var0 <= 122;
   }

   private static boolean isDigit(int var0, int var1) {
      return var0 == 10 && isDigit(var1) || var0 == 16 && isHexDigit(var1) || var0 == 8 && isOctalDigit(var1) || var0 == 2 && isDualDigit(var1);
   }

   private static boolean isDualDigit(int var0) {
      return 48 == var0 || var0 == 49;
   }

   private static boolean isOctalDigit(int var0) {
      return 48 <= var0 && var0 <= 55;
   }

   private static boolean isDigit(int var0) {
      return 48 <= var0 && var0 <= 57;
   }

   private static boolean isHexDigit(int var0) {
      return 48 <= var0 && var0 <= 57 || 97 <= var0 && var0 <= 102 || 65 <= var0 && var0 <= 70;
   }

   private static boolean isJSSpace(int var0) {
      return var0 <= 127 ? var0 == 32 || var0 == 9 || var0 == 12 || var0 == 11 : var0 == 160 || var0 == 65279 || Character.getType((char)var0) == 12;
   }

   private static boolean isJSFormatChar(int var0) {
      return var0 > 127 && Character.getType((char)var0) == 16;
   }

   void readRegExp(int var1) throws IOException {
      int var2 = this.tokenBeg;
      this.stringBufferTop = 0;
      if (var1 == 103) {
         this.addToString(61);
      } else {
         if (var1 != 24) {
            Kit.codeBug();
         }

         if (this.peekChar() == 42) {
            this.tokenEnd = this.cursor - 1;
            this.string = new String(this.stringBuffer, 0, this.stringBufferTop);
            this.parser.reportError("msg.unterminated.re.lit");
            return;
         }
      }

      boolean var3 = false;

      int var4;
      while ((var4 = this.getChar()) != 47 || var3) {
         if (var4 == 10 || var4 == -1) {
            this.ungetChar(var4);
            this.tokenEnd = this.cursor - 1;
            this.string = new String(this.stringBuffer, 0, this.stringBufferTop);
            this.parser.reportError("msg.unterminated.re.lit");
            return;
         }

         if (var4 == 92) {
            this.addToString(var4);
            var4 = this.getChar();
            if (var4 == 10 || var4 == -1) {
               this.ungetChar(var4);
               this.tokenEnd = this.cursor - 1;
               this.string = new String(this.stringBuffer, 0, this.stringBufferTop);
               this.parser.reportError("msg.unterminated.re.lit");
               return;
            }
         } else if (var4 == 91) {
            var3 = true;
         } else if (var4 == 93) {
            var3 = false;
         }

         this.addToString(var4);
      }

      int var5 = this.stringBufferTop;

      while (true) {
         while (!this.matchChar(103)) {
            if (this.matchChar(105)) {
               this.addToString(105);
            } else if (this.matchChar(109)) {
               this.addToString(109);
            } else if (this.matchChar(115)) {
               this.addToString(115);
            } else {
               if (!this.matchChar(121)) {
                  this.tokenEnd = var2 + this.stringBufferTop + 2;
                  if (isAlpha(this.peekChar())) {
                     this.parser.reportError("msg.invalid.re.flag", String.valueOf(Character.toChars(this.peekChar())));
                  }

                  this.string = new String(this.stringBuffer, 0, var5);
                  this.regExpFlags = new String(this.stringBuffer, var5, this.stringBufferTop - var5);
                  return;
               }

               this.addToString(121);
            }
         }

         this.addToString(103);
      }
   }

   String readAndClearRegExpFlags() {
      String var1 = this.regExpFlags;
      this.regExpFlags = null;
      return var1;
   }

   String getRawString() {
      return this.rawString.length() == 0 ? "" : this.rawString.toString();
   }

   private int getTemplateLiteralChar() throws IOException {
      int var1 = this.getCharIgnoreLineEnd(false);
      if (var1 == 10) {
         switch (this.lineEndChar) {
            case 13:
               if (this.charAt(this.cursor) == 10) {
                  this.getCharIgnoreLineEnd(false);
               }
               break;
            case 8232:
            case 8233:
               var1 = this.lineEndChar;
         }

         this.lineEndChar = -1;
         this.lineStart = this.sourceCursor - 1;
         this.lineno++;
      }

      this.rawString.append((char)var1);
      return var1;
   }

   private void ungetTemplateLiteralChar(int var1) {
      this.ungetCharIgnoreLineEnd(var1);
      this.rawString.setLength(this.rawString.length() - 1);
   }

   private boolean matchTemplateLiteralChar(int var1) throws IOException {
      int var2 = this.getTemplateLiteralChar();
      if (var2 == var1) {
         return true;
      }

      this.ungetTemplateLiteralChar(var2);
      return false;
   }

   private int peekTemplateLiteralChar() throws IOException {
      int var1 = this.getTemplateLiteralChar();
      this.ungetTemplateLiteralChar(var1);
      return var1;
   }

   int readTemplateLiteral(boolean var1) throws IOException {
      this.rawString.setLength(0);
      this.stringBufferTop = 0;
      boolean var2 = false;

      while (true) {
         int var3 = this.getTemplateLiteralChar();
         switch (var3) {
            case -1:
               this.string = var2 ? null : this.getStringFromBuffer();
               this.tokenEnd = this.cursor - 1;
               this.parser.reportError("msg.unexpected.eof");
               return -1;
            case 36:
               if (this.matchTemplateLiteralChar(123)) {
                  this.rawString.setLength(this.rawString.length() - 2);
                  this.string = var2 ? null : this.getStringFromBuffer();
                  this.tokenEnd = this.cursor - 1;
                  return 172;
               }

               this.addToString(var3);
               break;
            case 92:
               var3 = this.getTemplateLiteralChar();
               switch (var3) {
                  case 10:
                  case 8232:
                  case 8233:
                     continue;
                  case 34:
                  case 39:
                  case 92:
                  default:
                     break;
                  case 48:
                     int var9 = this.peekTemplateLiteralChar();
                     if (var9 >= 48 && var9 <= 57) {
                        if (!var1) {
                           this.parser.reportError("msg.syntax");
                           return -1;
                        }

                        var2 = true;
                        continue;
                     }

                     var3 = 0;
                     break;
                  case 49:
                  case 50:
                  case 51:
                  case 52:
                  case 53:
                  case 54:
                  case 55:
                  case 56:
                  case 57:
                     if (!var1) {
                        this.parser.reportError("msg.syntax");
                        return -1;
                     }

                     var2 = true;
                     continue;
                  case 98:
                     var3 = 8;
                     break;
                  case 102:
                     var3 = 12;
                     break;
                  case 110:
                     var3 = 10;
                     break;
                  case 114:
                     var3 = 13;
                     break;
                  case 116:
                     var3 = 9;
                     break;
                  case 117:
                     int var8 = 0;
                     if (!this.matchTemplateLiteralChar(123)) {
                        for (int var10 = 0; var10 < 4; var10++) {
                           if (this.peekTemplateLiteralChar() == 96) {
                              var8 = -1;
                              break;
                           }

                           var8 = Kit.xDigitToInt(this.getTemplateLiteralChar(), var8);
                        }

                        if (var8 < 0) {
                           if (!var1) {
                              this.parser.reportError("msg.syntax");
                              return -1;
                           }

                           var2 = true;
                           continue;
                        }

                        var3 = var8;
                        break;
                     }

                     while (true) {
                        if (this.peekTemplateLiteralChar() == 96) {
                           var8 = -1;
                           break;
                        }

                        var3 = this.getTemplateLiteralChar();
                        if (var3 == -1) {
                           this.parser.reportError("msg.syntax");
                           return -1;
                        }

                        if (var3 == 125) {
                           break;
                        }

                        var8 = Kit.xDigitToInt(var3, var8);
                     }

                     if (var8 < 0 || var8 > 1114111) {
                        if (!var1) {
                           this.parser.reportError("msg.syntax");
                           return -1;
                        }

                        var2 = true;
                        continue;
                     }

                     if (var8 > 65535) {
                        this.addToString(Character.highSurrogate(var8));
                        this.addToString(Character.lowSurrogate(var8));
                        continue;
                     }

                     var3 = var8;
                     break;
                  case 118:
                     var3 = 11;
                     break;
                  case 120:
                     int var4 = 0;

                     for (int var5 = 0; var5 < 2; var5++) {
                        if (this.peekTemplateLiteralChar() == 96) {
                           var4 = -1;
                           break;
                        }

                        var4 = Kit.xDigitToInt(this.getTemplateLiteralChar(), var4);
                     }

                     if (var4 < 0) {
                        if (!var1) {
                           this.parser.reportError("msg.syntax");
                           return -1;
                        }

                        var2 = true;
                        continue;
                     }

                     var3 = var4;
               }

               this.addToString(var3);
               break;
            case 96:
               this.rawString.setLength(this.rawString.length() - 1);
               this.string = var2 ? null : this.getStringFromBuffer();
               return 170;
            default:
               this.addToString(var3);
         }
      }
   }

   boolean isXMLAttribute() {
      return this.xmlIsAttribute;
   }

   int getFirstXMLToken() throws IOException {
      this.xmlOpenTagsCount = 0;
      this.xmlIsAttribute = false;
      this.xmlIsTagContent = false;
      if (!this.canUngetChar()) {
         return -1;
      }

      this.ungetChar(60);
      return this.getNextXMLToken();
   }

   int getNextXMLToken() throws IOException {
      this.tokenBeg = this.cursor;
      this.stringBufferTop = 0;

      for (int var1 = this.getChar(); var1 != -1; var1 = this.getChar()) {
         if (this.xmlIsTagContent) {
            switch (var1) {
               case 9:
               case 10:
               case 13:
               case 32:
                  this.addToString(var1);
                  break;
               case 34:
               case 39:
                  this.addToString(var1);
                  if (!this.readQuotedString(var1)) {
                     return -1;
                  }
                  break;
               case 47:
                  this.addToString(var1);
                  if (this.peekChar() == 62) {
                     var1 = this.getChar();
                     this.addToString(var1);
                     this.xmlIsTagContent = false;
                     this.xmlOpenTagsCount--;
                  }
                  break;
               case 61:
                  this.addToString(var1);
                  this.xmlIsAttribute = true;
                  break;
               case 62:
                  this.addToString(var1);
                  this.xmlIsTagContent = false;
                  this.xmlIsAttribute = false;
                  break;
               case 123:
                  this.ungetChar(var1);
                  this.string = this.getStringFromBuffer();
                  return 149;
               default:
                  this.addToString(var1);
                  this.xmlIsAttribute = false;
            }

            if (!this.xmlIsTagContent && this.xmlOpenTagsCount == 0) {
               this.string = this.getStringFromBuffer();
               return 152;
            }
         } else {
            switch (var1) {
               case 60:
                  this.addToString(var1);
                  var1 = this.peekChar();
                  switch (var1) {
                     case 33:
                        var1 = this.getChar();
                        this.addToString(var1);
                        var1 = this.peekChar();
                        switch (var1) {
                           case 45:
                              var1 = this.getChar();
                              this.addToString(var1);
                              var1 = this.getChar();
                              if (var1 != 45) {
                                 this.stringBufferTop = 0;
                                 this.string = null;
                                 this.parser.addError("msg.XML.bad.form");
                                 return -1;
                              }

                              this.addToString(var1);
                              if (!this.readXmlComment()) {
                                 return -1;
                              }
                              continue;
                           case 91:
                              var1 = this.getChar();
                              this.addToString(var1);
                              if (this.getChar() != 67
                                 || this.getChar() != 68
                                 || this.getChar() != 65
                                 || this.getChar() != 84
                                 || this.getChar() != 65
                                 || this.getChar() != 91) {
                                 this.stringBufferTop = 0;
                                 this.string = null;
                                 this.parser.addError("msg.XML.bad.form");
                                 return -1;
                              }

                              this.addToString(67);
                              this.addToString(68);
                              this.addToString(65);
                              this.addToString(84);
                              this.addToString(65);
                              this.addToString(91);
                              if (!this.readCDATA()) {
                                 return -1;
                              }
                              continue;
                           default:
                              if (!this.readEntity()) {
                                 return -1;
                              }
                              continue;
                        }
                     case 47:
                        var1 = this.getChar();
                        this.addToString(var1);
                        if (this.xmlOpenTagsCount == 0) {
                           this.stringBufferTop = 0;
                           this.string = null;
                           this.parser.addError("msg.XML.bad.form");
                           return -1;
                        }

                        this.xmlIsTagContent = true;
                        this.xmlOpenTagsCount--;
                        continue;
                     case 63:
                        var1 = this.getChar();
                        this.addToString(var1);
                        if (!this.readPI()) {
                           return -1;
                        }
                        continue;
                     default:
                        this.xmlIsTagContent = true;
                        this.xmlOpenTagsCount++;
                        continue;
                  }
               case 123:
                  this.ungetChar(var1);
                  this.string = this.getStringFromBuffer();
                  return 149;
               default:
                  this.addToString(var1);
            }
         }
      }

      this.tokenEnd = this.cursor;
      this.stringBufferTop = 0;
      this.string = null;
      this.parser.addError("msg.XML.bad.form");
      return -1;
   }

   private boolean readQuotedString(int var1) throws IOException {
      for (int var2 = this.getChar(); var2 != -1; var2 = this.getChar()) {
         this.addToString(var2);
         if (var2 == var1) {
            return true;
         }
      }

      this.stringBufferTop = 0;
      this.string = null;
      this.parser.addError("msg.XML.bad.form");
      return false;
   }

   private boolean readXmlComment() throws IOException {
      int var1 = this.getChar();

      while (var1 != -1) {
         this.addToString(var1);
         if (var1 == 45 && this.peekChar() == 45) {
            var1 = this.getChar();
            this.addToString(var1);
            if (this.peekChar() == 62) {
               var1 = this.getChar();
               this.addToString(var1);
               return true;
            }
         } else {
            var1 = this.getChar();
         }
      }

      this.stringBufferTop = 0;
      this.string = null;
      this.parser.addError("msg.XML.bad.form");
      return false;
   }

   private boolean readCDATA() throws IOException {
      int var1 = this.getChar();

      while (var1 != -1) {
         this.addToString(var1);
         if (var1 == 93 && this.peekChar() == 93) {
            var1 = this.getChar();
            this.addToString(var1);
            if (this.peekChar() == 62) {
               var1 = this.getChar();
               this.addToString(var1);
               return true;
            }
         } else {
            var1 = this.getChar();
         }
      }

      this.stringBufferTop = 0;
      this.string = null;
      this.parser.addError("msg.XML.bad.form");
      return false;
   }

   private boolean readEntity() throws IOException {
      int var1 = 1;

      for (int var2 = this.getChar(); var2 != -1; var2 = this.getChar()) {
         this.addToString(var2);
         switch (var2) {
            case 60:
               var1++;
               break;
            case 62:
               if (--var1 == 0) {
                  return true;
               }
         }
      }

      this.stringBufferTop = 0;
      this.string = null;
      this.parser.addError("msg.XML.bad.form");
      return false;
   }

   private boolean readPI() throws IOException {
      for (int var1 = this.getChar(); var1 != -1; var1 = this.getChar()) {
         this.addToString(var1);
         if (var1 == 63 && this.peekChar() == 62) {
            var1 = this.getChar();
            this.addToString(var1);
            return true;
         }
      }

      this.stringBufferTop = 0;
      this.string = null;
      this.parser.addError("msg.XML.bad.form");
      return false;
   }

   private String getStringFromBuffer() {
      this.tokenEnd = this.cursor;
      return new String(this.stringBuffer, 0, this.stringBufferTop);
   }

   private void addToString(int var1) {
      int var2 = this.stringBufferTop;
      int var3 = Character.charCount(var1);
      if (var2 + var3 >= this.stringBuffer.length) {
         char[] var4 = new char[this.stringBuffer.length * 2];
         System.arraycopy(this.stringBuffer, 0, var4, 0, var2);
         this.stringBuffer = var4;
      }

      if (var3 == 1) {
         this.stringBuffer[var2] = (char)var1;
      } else {
         this.stringBuffer[var2] = Character.highSurrogate(var1);
         this.stringBuffer[var2 + 1] = Character.lowSurrogate(var1);
      }

      this.stringBufferTop = var2 + var3;
   }

   private boolean canUngetChar() {
      return this.ungetCursor == 0 || this.ungetBuffer[this.ungetCursor - 1] != 10;
   }

   private void ungetChar(int var1) {
      if (this.ungetCursor != 0 && this.ungetBuffer[this.ungetCursor - 1] == 10) {
         Kit.codeBug();
      }

      this.ungetBuffer[this.ungetCursor++] = var1;
      this.cursor--;
   }

   private boolean matchChar(int var1) throws IOException {
      int var2 = this.getCharIgnoreLineEnd();
      if (var2 == var1) {
         this.tokenEnd = this.cursor;
         return true;
      } else {
         this.ungetCharIgnoreLineEnd(var2);
         return false;
      }
   }

   private int peekChar() throws IOException {
      int var1 = this.getChar();
      this.ungetChar(var1);
      return var1;
   }

   private int getChar() throws IOException {
      return this.getChar(true, false);
   }

   private int getChar(boolean var1) throws IOException {
      return this.getChar(var1, false);
   }

   private int getChar(boolean var1, boolean var2) throws IOException {
      if (this.ungetCursor != 0) {
         this.cursor++;
         return this.ungetBuffer[--this.ungetCursor];
      }

      int var3;
      while (true) {
         while (true) {
            if (this.sourceString != null) {
               if (this.sourceCursor == this.sourceEnd) {
                  this.hitEOF = true;
                  return -1;
               }

               this.cursor++;
               var3 = this.sourceString.codePointAt(this.sourceCursor);
               this.sourceCursor = this.sourceCursor + Character.charCount(var3);
            } else {
               if (this.sourceCursor == this.sourceEnd && !this.fillSourceBuffer()) {
                  this.hitEOF = true;
                  return -1;
               }

               this.cursor++;
               var3 = this.sourceBuffer[this.sourceCursor++];
            }

            if (var2 || this.lineEndChar < 0) {
               break;
            }

            if (this.lineEndChar != 13 || var3 != 10) {
               this.lineEndChar = -1;
               this.lineStart = this.sourceCursor - 1;
               this.lineno++;
               break;
            }

            this.lineEndChar = 10;
         }

         if (var3 <= 127) {
            if (var3 == 10 || var3 == 13) {
               this.lineEndChar = var3;
               var3 = 10;
            }
            break;
         }

         if (var3 == 65279) {
            return var3;
         }

         if (!var1 || !isJSFormatChar(var3)) {
            if (ScriptRuntime.isJSLineTerminator(var3)) {
               this.lineEndChar = var3;
               var3 = 10;
            }
            break;
         }
      }

      return var3;
   }

   private int getCharIgnoreLineEnd() throws IOException {
      return this.getChar(true, true);
   }

   private int getCharIgnoreLineEnd(boolean var1) throws IOException {
      return this.getChar(var1, true);
   }

   private void ungetCharIgnoreLineEnd(int var1) {
      this.ungetBuffer[this.ungetCursor++] = var1;
      this.cursor--;
   }

   private void skipLine() throws IOException {
      int var1;
      while ((var1 = this.getChar()) != -1 && var1 != 10) {
      }

      this.ungetChar(var1);
      this.tokenEnd = this.cursor;
   }

   final int getOffset() {
      int var1 = this.sourceCursor - this.lineStart;
      if (this.lineEndChar >= 0) {
         var1--;
      }

      return var1;
   }

   private final int charAt(int var1) {
      if (var1 < 0) {
         return -1;
      }

      if (this.sourceString != null) {
         return var1 >= this.sourceEnd ? -1 : this.sourceString.charAt(var1);
      }

      if (var1 >= this.sourceEnd) {
         int var2 = this.sourceCursor;

         try {
            if (!this.fillSourceBuffer()) {
               return -1;
            }
         } catch (IOException var4) {
            return -1;
         }

         var1 -= var2 - this.sourceCursor;
      }

      return this.sourceBuffer[var1];
   }

   private final String substring(int var1, int var2) {
      if (this.sourceString != null) {
         return this.sourceString.substring(var1, var2);
      }

      int var3 = var2 - var1;
      return new String(this.sourceBuffer, var1, var3);
   }

   final String getLine() {
      int var1 = this.sourceCursor;
      if (this.lineEndChar >= 0) {
         if (this.lineEndChar == 10 && this.charAt(--var1 - 1) == 13) {
            var1--;
         }
      } else {
         int var2 = var1 - this.lineStart;

         while (true) {
            int var3 = this.charAt(this.lineStart + var2);
            if (var3 == -1 || ScriptRuntime.isJSLineTerminator(var3)) {
               var1 = this.lineStart + var2;
               break;
            }

            var2++;
         }
      }

      return this.substring(this.lineStart, var1);
   }

   final String getLine(int var1, int[] var2) {
      assert var1 >= 0 && var1 <= this.cursor;
      assert var2.length == 2;
      int var3 = this.cursor + this.ungetCursor - var1;
      int var4 = this.sourceCursor;
      if (var3 > var4) {
         return null;
      }

      int var5 = 0;
      int var6 = 0;

      while (var3 > 0) {
         assert var4 > 0;
         int var7 = this.charAt(var4 - 1);
         if (ScriptRuntime.isJSLineTerminator(var7)) {
            if (var7 == 10 && this.charAt(var4 - 2) == 13) {
               var3--;
               var4--;
            }

            var6++;
            var5 = var4 - 1;
         }

         var3--;
         var4--;
      }

      int var10 = 0;

      int var8;
      for (var8 = 0; var4 > 0; var8++) {
         int var9 = this.charAt(var4 - 1);
         if (ScriptRuntime.isJSLineTerminator(var9)) {
            var10 = var4;
            break;
         }

         var4--;
      }

      var2[0] = this.lineno - var6 + (this.lineEndChar >= 0 ? 1 : 0);
      var2[1] = var8;
      return var6 == 0 ? this.getLine() : this.substring(var10, var5);
   }

   private boolean fillSourceBuffer() throws IOException {
      if (this.sourceString != null) {
         Kit.codeBug();
      }

      if (this.sourceEnd == this.sourceBuffer.length) {
         if (this.lineStart != 0 && !this.isMarkingComment()) {
            System.arraycopy(this.sourceBuffer, this.lineStart, this.sourceBuffer, 0, this.sourceEnd - this.lineStart);
            this.sourceEnd = this.sourceEnd - this.lineStart;
            this.sourceCursor = this.sourceCursor - this.lineStart;
            this.lineStart = 0;
         } else {
            char[] var1 = new char[this.sourceBuffer.length * 2];
            System.arraycopy(this.sourceBuffer, 0, var1, 0, this.sourceEnd);
            this.sourceBuffer = var1;
         }
      }

      int var2 = this.sourceReader.read(this.sourceBuffer, this.sourceEnd, this.sourceBuffer.length - this.sourceEnd);
      if (var2 < 0) {
         return false;
      }

      this.sourceEnd += var2;
      return true;
   }

   public int getCursor() {
      return this.cursor;
   }

   public int getTokenBeg() {
      return this.tokenBeg;
   }

   public int getTokenEnd() {
      return this.tokenEnd;
   }

   public int getTokenLength() {
      return this.tokenEnd - this.tokenBeg;
   }

   public Token.CommentType getCommentType() {
      return this.commentType;
   }

   private void markCommentStart() {
      this.markCommentStart("");
   }

   private void markCommentStart(String var1) {
      if (this.parser.compilerEnv.isRecordingComments() && this.sourceReader != null) {
         this.commentPrefix = var1;
         this.commentCursor = this.sourceCursor - 1;
      }
   }

   private boolean isMarkingComment() {
      return this.commentCursor != -1;
   }

   final String getAndResetCurrentComment() {
      if (this.sourceString != null) {
         if (this.isMarkingComment()) {
            Kit.codeBug();
         }

         return this.sourceString.substring(this.tokenBeg, this.tokenEnd);
      } else {
         if (!this.isMarkingComment()) {
            Kit.codeBug();
         }

         StringBuilder var1 = new StringBuilder(this.commentPrefix);
         var1.append(this.sourceBuffer, this.commentCursor, this.getTokenLength() - this.commentPrefix.length());
         this.commentCursor = -1;
         return var1.toString();
      }
   }

   private static String convertLastCharToHex(String var0) {
      int var1 = var0.length() - 1;
      StringBuilder var2 = new StringBuilder(var0.substring(0, var1));
      var2.append("\\u");
      String var3 = Integer.toHexString(var0.charAt(var1));

      for (int var4 = 0; var4 < 4 - var3.length(); var4++) {
         var2.append('0');
      }

      var2.append(var3);
      return var2.toString();
   }
}
