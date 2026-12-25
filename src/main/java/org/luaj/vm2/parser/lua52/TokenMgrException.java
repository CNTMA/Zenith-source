package org.luaj.vm2.parser.lua52;

public class TokenMgrException extends RuntimeException {
   private static final long serialVersionUID = 1L;
   public static final int LEXICAL_ERROR = 0;
   public static final int STATIC_LEXER_ERROR = 1;
   public static final int INVALID_LEXICAL_STATE = 2;
   public static final int LOOP_DETECTED = 3;
   int errorCode;

   protected static final String addEscapes(String var0) {
      StringBuilder var1 = new StringBuilder();

      for (int var2 = 0; var2 < var0.length(); var2++) {
         char var3 = var0.charAt(var2);
         switch (var3) {
            case '\b':
               var1.append("\\b");
               break;
            case '\t':
               var1.append("\\t");
               break;
            case '\n':
               var1.append("\\n");
               break;
            case '\f':
               var1.append("\\f");
               break;
            case '\r':
               var1.append("\\r");
               break;
            case '"':
               var1.append("\\\"");
               break;
            case '\'':
               var1.append("\\'");
               break;
            case '\\':
               var1.append("\\\\");
               break;
            default:
               if (var3 >= ' ' && var3 <= '~') {
                  var1.append(var3);
               } else {
                  String var4 = "0000" + Integer.toString(var3, 16);
                  var1.append("\\u").append(var4.substring(var4.length() - 4, var4.length()));
               }
         }
      }

      return var1.toString();
   }

   protected static String LexicalErr(boolean var0, int var1, int var2, int var3, String var4, int var5) {
      char var6 = (char)var5;
      return "Lexical error at line "
         + var2
         + ", column "
         + var3
         + ".  Encountered: "
         + (var0 ? "<EOF> " : "\"" + addEscapes(String.valueOf(var6)) + "\"" + " (" + var5 + "), ")
         + "after : \""
         + addEscapes(var4)
         + "\"";
   }

   @Override
   public String getMessage() {
      return super.getMessage();
   }

   public TokenMgrException() {
   }

   public TokenMgrException(String var1, int var2) {
      super(var1);
      this.errorCode = var2;
   }

   public TokenMgrException(boolean var1, int var2, int var3, int var4, String var5, int var6, int var7) {
      this(LexicalErr(var1, var2, var3, var4, var5, var6), var7);
   }
}
