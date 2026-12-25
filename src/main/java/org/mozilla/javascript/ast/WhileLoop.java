package org.mozilla.javascript.ast;

public class WhileLoop extends Loop {
   private AstNode condition;

   public WhileLoop() {
      this.type = 121;
   }

   public WhileLoop(int var1) {
      super(var1);
      this.type = 121;
   }

   public WhileLoop(int var1, int var2) {
      super(var1, var2);
      this.type = 121;
   }

   public AstNode getCondition() {
      return this.condition;
   }

   public void setCondition(AstNode var1) {
      this.assertNotNull(var1);
      this.condition = var1;
      var1.setParent(this);
   }

   @Override
   public String toSource(int var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(this.makeIndent(var1));
      var2.append("while (");
      var2.append(this.condition.toSource(0));
      var2.append(") ");
      if (this.getInlineComment() != null) {
         var2.append(this.getInlineComment().toSource(var1 + 1)).append("\n");
      }

      if (this.body.getType() == 133) {
         var2.append(this.body.toSource(var1).trim());
         var2.append("\n");
      } else {
         if (this.getInlineComment() == null) {
            var2.append("\n");
         }

         var2.append(this.body.toSource(var1 + 1));
      }

      return var2.toString();
   }

   @Override
   public void visit(NodeVisitor var1) {
      if (var1.visit(this)) {
         this.condition.visit(var1);
         this.body.visit(var1);
      }
   }
}
