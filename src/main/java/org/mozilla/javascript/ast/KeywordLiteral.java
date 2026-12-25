package org.mozilla.javascript.ast;

public class KeywordLiteral extends AstNode {
   public KeywordLiteral() {
   }

   public KeywordLiteral(int var1) {
      super(var1);
   }

   public KeywordLiteral(int var1, int var2) {
      super(var1, var2);
   }

   public KeywordLiteral(int var1, int var2, int var3) {
      super(var1, var2);
      this.setType(var3);
   }

   public KeywordLiteral setType(int var1) {
      if (var1 != 43 && var1 != 42 && var1 != 45 && var1 != 44 && var1 != 164) {
         throw new IllegalArgumentException("Invalid node type: " + var1);
      }

      this.type = var1;
      return this;
   }

   public boolean isBooleanLiteral() {
      return this.type == 45 || this.type == 44;
   }

   @Override
   public String toSource(int var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(this.makeIndent(var1));
      switch (this.getType()) {
         case 42:
            var2.append("null");
            break;
         case 43:
            var2.append("this");
            break;
         case 44:
            var2.append("false");
            break;
         case 45:
            var2.append("true");
            break;
         case 164:
            var2.append("debugger;\n");
            break;
         default:
            throw new IllegalStateException("Invalid keyword literal type: " + this.getType());
      }

      return var2.toString();
   }

   @Override
   public void visit(NodeVisitor var1) {
      var1.visit(this);
   }
}
