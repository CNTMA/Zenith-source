package org.luaj.vm2.ast;

import java.nio.charset.StandardCharsets;
import org.luaj.vm2.LuaString;

public class Str {
   private Str() {
   }

   public static LuaString quoteString(String var0) {
      String var1 = var0.substring(1, var0.length() - 1);
      byte[] var2 = unquote(var1);
      return LuaString.valueUsing(var2);
   }

   public static LuaString charString(String var0) {
      String var1 = var0.substring(1, var0.length() - 1);
      byte[] var2 = unquote(var1);
      return LuaString.valueUsing(var2);
   }

   public static LuaString longString(String var0) {
      int var1 = var0.indexOf(91, var0.indexOf(91) + 1) + 1;
      String[] var2 = var0.substring(var1, var0.length() - var1).split("^\\r?\\n?", 2);
      byte[] var3 = var2[var2.length - 1].getBytes(StandardCharsets.UTF_8);
      return LuaString.valueUsing(var3);
   }

   public static byte[] unquote(String var0) {
      StringBuilder var1 = new StringBuilder();
      char[] var2 = var0.toCharArray();
      int var3 = 0;

      for (int var4 = var2.length; var3 < var4; var3++) {
         if (var2[var3] == '\\' && var3 < var4 - 1) {
            var3++;
            switch (var2[var3]) {
               case '"':
                  var1.append('"');
                  break;
               case '#':
               case '$':
               case '%':
               case '&':
               case '(':
               case ')':
               case '*':
               case '+':
               case ',':
               case '-':
               case '.':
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
               case 'S':
               case 'T':
               case 'U':
               case 'V':
               case 'W':
               case 'X':
               case 'Y':
               case 'Z':
               case '[':
               case ']':
               case '^':
               case '_':
               case '`':
               case 'c':
               case 'd':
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
               case 's':
               case 'u':
               default:
                  var1.append(var2[var3]);
                  break;
               case '\'':
                  var1.append('\'');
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
                  int var5 = var2[var3++] - '0';

                  for (int var6 = 0; var3 < var4 && var6 < 2 && var2[var3] >= '0' && var2[var3] <= '9'; var6++) {
                     var5 = var5 * 10 + var2[var3] - 48;
                     var3++;
                  }

                  var1.append((char)var5);
                  var3--;
                  break;
               case '\\':
                  var1.append('\\');
                  break;
               case 'a':
                  var1.append('\u0007');
                  break;
               case 'b':
                  var1.append('\b');
                  break;
               case 'f':
                  var1.append('\f');
                  break;
               case 'n':
                  var1.append('\n');
                  break;
               case 'r':
                  var1.append('\r');
                  break;
               case 't':
                  var1.append('\t');
                  break;
               case 'v':
                  var1.append('\u000b');
            }
         } else {
            var1.append(var2[var3]);
         }
      }

      return var1.toString().getBytes(StandardCharsets.UTF_8);
   }
}
