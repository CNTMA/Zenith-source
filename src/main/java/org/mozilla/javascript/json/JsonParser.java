package org.mozilla.javascript.json;

import java.util.ArrayList;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Scriptable;

public class JsonParser {
   private Context cx;
   private Scriptable scope;
   private int pos;
   private int length;
   private String src;

   public JsonParser(Context var1, Scriptable var2) {
      this.cx = var1;
      this.scope = var2;
   }

   public synchronized Object parseValue(String var1) throws JsonParser.ParseException {
      if (var1 == null) {
         throw new JsonParser.ParseException("Input string may not be null");
      } else {
         this.pos = 0;
         this.length = var1.length();
         this.src = var1;
         Object var2 = this.readValue();
         this.consumeWhitespace();
         if (this.pos < this.length) {
            throw new JsonParser.ParseException("Expected end of stream at char " + this.pos);
         } else {
            return var2;
         }
      }
   }

   private Object readValue() throws JsonParser.ParseException {
      this.consumeWhitespace();
      if (this.pos < this.length) {
         char var1 = this.src.charAt(this.pos++);
         switch (var1) {
            case '"':
               return this.readString();
            case '-':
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
               return this.readNumber(var1);
            case '[':
               return this.readArray();
            case 'f':
               return this.readFalse();
            case 'n':
               return this.readNull();
            case 't':
               return this.readTrue();
            case '{':
               return this.readObject();
            default:
               throw new JsonParser.ParseException("Unexpected token: " + var1);
         }
      } else {
         throw new JsonParser.ParseException("Empty JSON string");
      }
   }

   private Object readObject() throws JsonParser.ParseException {
      this.consumeWhitespace();
      Scriptable var1 = this.cx.newObject(this.scope);
      if (this.pos < this.length && this.src.charAt(this.pos) == '}') {
         this.pos++;
         return var1;
      }

      boolean var4 = false;

      while (this.pos < this.length) {
         char var5 = this.src.charAt(this.pos++);
         switch (var5) {
            case '"':
               if (var4) {
                  throw new JsonParser.ParseException("Missing comma in object literal");
               }

               String var2 = this.readString();
               this.consume(':');
               Object var3 = this.readValue();
               ScriptRuntime.StringIdOrIndex var6 = ScriptRuntime.toStringIdOrIndex(var2);
               if (var6.getStringId() == null) {
                  var1.put(var6.getIndex(), var1, var3);
               } else {
                  var1.put(var6.getStringId(), var1, var3);
               }

               var4 = true;
               break;
            case ',':
               if (!var4) {
                  throw new JsonParser.ParseException("Unexpected comma in object literal");
               }

               var4 = false;
               break;
            case '}':
               if (!var4) {
                  throw new JsonParser.ParseException("Unexpected comma in object literal");
               }

               return var1;
            default:
               throw new JsonParser.ParseException("Unexpected token in object literal");
         }

         this.consumeWhitespace();
      }

      throw new JsonParser.ParseException("Unterminated object literal");
   }

   private Object readArray() throws JsonParser.ParseException {
      this.consumeWhitespace();
      if (this.pos < this.length && this.src.charAt(this.pos) == ']') {
         this.pos++;
         return this.cx.newArray(this.scope, 0);
      }

      ArrayList var1 = new ArrayList();
      boolean var2 = false;

      while (this.pos < this.length) {
         char var3 = this.src.charAt(this.pos);
         switch (var3) {
            case ',':
               if (!var2) {
                  throw new JsonParser.ParseException("Unexpected comma in array literal");
               }

               var2 = false;
               this.pos++;
               break;
            case ']':
               if (!var2) {
                  throw new JsonParser.ParseException("Unexpected comma in array literal");
               }

               this.pos++;
               return this.cx.newArray(this.scope, var1.toArray());
            default:
               if (var2) {
                  throw new JsonParser.ParseException("Missing comma in array literal");
               }

               var1.add(this.readValue());
               var2 = true;
         }

         this.consumeWhitespace();
      }

      throw new JsonParser.ParseException("Unterminated array literal");
   }

   private String readString() throws JsonParser.ParseException {
      int var1 = this.pos;

      while (this.pos < this.length) {
         char var2 = this.src.charAt(this.pos++);
         if (var2 <= 31) {
            throw new JsonParser.ParseException("String contains control character");
         }

         if (var2 == '\\') {
            break;
         }

         if (var2 == '"') {
            return this.src.substring(var1, this.pos - 1);
         }
      }

      StringBuilder var5 = new StringBuilder();

      while (this.pos < this.length) {
         assert this.src.charAt(this.pos - 1) == '\\';
         var5.append(this.src, var1, this.pos - 1);
         if (this.pos >= this.length) {
            throw new JsonParser.ParseException("Unterminated string");
         }

         char var3 = this.src.charAt(this.pos++);
         switch (var3) {
            case '"':
               var5.append('"');
               break;
            case '/':
               var5.append('/');
               break;
            case '\\':
               var5.append('\\');
               break;
            case 'b':
               var5.append('\b');
               break;
            case 'f':
               var5.append('\f');
               break;
            case 'n':
               var5.append('\n');
               break;
            case 'r':
               var5.append('\r');
               break;
            case 't':
               var5.append('\t');
               break;
            case 'u':
               if (this.length - this.pos < 5) {
                  throw new JsonParser.ParseException("Invalid character code: \\u" + this.src.substring(this.pos));
               }

               int var4 = fromHex(this.src.charAt(this.pos + 0)) << 12
                  | fromHex(this.src.charAt(this.pos + 1)) << 8
                  | fromHex(this.src.charAt(this.pos + 2)) << 4
                  | fromHex(this.src.charAt(this.pos + 3));
               if (var4 < 0) {
                  throw new JsonParser.ParseException("Invalid character code: " + this.src.substring(this.pos, this.pos + 4));
               }

               this.pos += 4;
               var5.append((char)var4);
               break;
            default:
               throw new JsonParser.ParseException("Unexpected character in string: '\\" + var3 + "'");
         }

         var1 = this.pos;

         while (this.pos < this.length) {
            var3 = this.src.charAt(this.pos++);
            if (var3 <= 31) {
               throw new JsonParser.ParseException("String contains control character");
            }

            if (var3 == '\\') {
               break;
            }

            if (var3 == '"') {
               var5.append(this.src, var1, this.pos - 1);
               return var5.toString();
            }
         }
      }

      throw new JsonParser.ParseException("Unterminated string literal");
   }

   private static int fromHex(char var0) {
      return var0 >= 48 && var0 <= 57 ? var0 - 48 : (var0 >= 65 && var0 <= 70 ? var0 - 65 + 10 : (var0 >= 97 && var0 <= 102 ? var0 - 97 + 10 : -1));
   }

   private Number readNumber(char var1) throws JsonParser.ParseException {
      assert var1 == '-' || var1 >= '0' && var1 <= '9';
      int var2 = this.pos - 1;
      if (var1 == '-') {
         var1 = this.nextOrNumberError(var2);
         if (var1 < '0' || var1 > '9') {
            throw this.numberError(var2, this.pos);
         }
      }

      if (var1 != '0') {
         this.readDigits();
      }

      if (this.pos < this.length) {
         var1 = this.src.charAt(this.pos);
         if (var1 == '.') {
            this.pos++;
            var1 = this.nextOrNumberError(var2);
            if (var1 < '0' || var1 > '9') {
               throw this.numberError(var2, this.pos);
            }

            this.readDigits();
         }
      }

      if (this.pos < this.length) {
         var1 = this.src.charAt(this.pos);
         if (var1 == 'e' || var1 == 'E') {
            this.pos++;
            var1 = this.nextOrNumberError(var2);
            if (var1 == '-' || var1 == '+') {
               var1 = this.nextOrNumberError(var2);
            }

            if (var1 < '0' || var1 > '9') {
               throw this.numberError(var2, this.pos);
            }

            this.readDigits();
         }
      }

      String var3 = this.src.substring(var2, this.pos);
      double var4 = Double.parseDouble(var3);
      int var6 = (int)var4;
      return var6 == var4 ? var6 : var4;
   }

   private JsonParser.ParseException numberError(int var1, int var2) {
      return new JsonParser.ParseException("Unsupported number format: " + this.src.substring(var1, var2));
   }

   private char nextOrNumberError(int var1) throws JsonParser.ParseException {
      if (this.pos >= this.length) {
         throw this.numberError(var1, this.length);
      } else {
         return this.src.charAt(this.pos++);
      }
   }

   private void readDigits() {
      while (this.pos < this.length) {
         char var1 = this.src.charAt(this.pos);
         if (var1 >= '0' && var1 <= '9') {
            this.pos++;
            continue;
         }
         break;
      }
   }

   private Boolean readTrue() throws JsonParser.ParseException {
      if (this.length - this.pos >= 3 && this.src.charAt(this.pos) == 'r' && this.src.charAt(this.pos + 1) == 'u' && this.src.charAt(this.pos + 2) == 'e') {
         this.pos += 3;
         return Boolean.TRUE;
      } else {
         throw new JsonParser.ParseException("Unexpected token: t");
      }
   }

   private Boolean readFalse() throws JsonParser.ParseException {
      if (this.length - this.pos >= 4
         && this.src.charAt(this.pos) == 'a'
         && this.src.charAt(this.pos + 1) == 'l'
         && this.src.charAt(this.pos + 2) == 's'
         && this.src.charAt(this.pos + 3) == 'e') {
         this.pos += 4;
         return Boolean.FALSE;
      } else {
         throw new JsonParser.ParseException("Unexpected token: f");
      }
   }

   private Object readNull() throws JsonParser.ParseException {
      if (this.length - this.pos >= 3 && this.src.charAt(this.pos) == 'u' && this.src.charAt(this.pos + 1) == 'l' && this.src.charAt(this.pos + 2) == 'l') {
         this.pos += 3;
         return null;
      } else {
         throw new JsonParser.ParseException("Unexpected token: n");
      }
   }

   private void consumeWhitespace() {
      while (this.pos < this.length) {
         char var1 = this.src.charAt(this.pos);
         switch (var1) {
            case '\t':
            case '\n':
            case '\r':
            case ' ':
               this.pos++;
               break;
            default:
               return;
         }
      }
   }

   private void consume(char var1) throws JsonParser.ParseException {
      this.consumeWhitespace();
      if (this.pos >= this.length) {
         throw new JsonParser.ParseException("Expected " + var1 + " but reached end of stream");
      } else {
         char var2 = this.src.charAt(this.pos++);
         if (var2 != var1) {
            throw new JsonParser.ParseException("Expected " + var1 + " found " + var2);
         }
      }
   }

   public static class ParseException extends Exception {
      private static final long serialVersionUID = 4804542791749920772L;

      ParseException(String var1) {
         super(var1);
      }

      ParseException(Exception var1) {
         super(var1);
      }
   }
}
