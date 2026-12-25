package org.luaj.vm2.parser.lua52;

public class ParseException extends Exception {
   protected static final String EOL = System.getProperty("line.separator", "\n");
   public Token currentToken;
   public int[][] expectedTokenSequences;
   public String[] tokenImage;

   public ParseException(Token var1, int[][] var2, String[] var3) {
      super(_initialise(var1, var2, var3));
      this.currentToken = var1;
      this.expectedTokenSequences = var2;
      this.tokenImage = var3;
   }

   public ParseException() {
   }

   public ParseException(String var1) {
      super(var1);
   }

   private static String _initialise(Token var0, int[][] var1, String[] var2) {
      StringBuilder var3 = new StringBuilder();
      int var4 = 0;

      for (int var5 = 0; var5 < var1.length; var5++) {
         if (var4 < var1[var5].length) {
            var4 = var1[var5].length;
         }

         for (int var6 = 0; var6 < var1[var5].length; var6++) {
            var3.append(var2[var1[var5][var6]]).append(' ');
         }

         if (var1[var5][var1[var5].length - 1] != 0) {
            var3.append("...");
         }

         var3.append(EOL).append("    ");
      }

      StringBuilder var10 = new StringBuilder();
      var10.append("Encountered \"");
      Token var11 = var0.next;

      for (int var7 = 0; var7 < var4; var7++) {
         String var8 = var11.image;
         String var9 = add_escapes(var8);
         if (var7 != 0) {
            var10.append(' ');
         }

         if (var11.kind == 0) {
            var10.append(var2[0]);
            break;
         }

         var10.append(" " + var2[var11.kind]);
         var10.append(" \"");
         var10.append(var9);
         var10.append("\"");
         var11 = var11.next;
      }

      var10.append("\" at line ").append(var0.next.beginLine).append(", column ").append(var0.next.beginColumn);
      var10.append(".").append(EOL);
      if (var1.length != 0) {
         var10.append(EOL).append("Was expecting").append(var1.length == 1 ? ":" : " one of:").append(EOL).append(EOL).append(var3);
      }

      return var10.toString();
   }

   static String add_escapes(String var0) {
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
}
