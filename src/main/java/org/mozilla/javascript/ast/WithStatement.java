package org.mozilla.javascript.ast;

public class WithStatement extends AstNode {
   private AstNode expression;
   private AstNode statement;
   private int lp = -1;
   private int rp = -1;

   public WithStatement() {
      this.type = 127;
   }

   public WithStatement(int var1) {
      super(var1);
      this.type = 127;
   }

   public WithStatement(int var1, int var2) {
      super(var1, var2);
      this.type = 127;
   }

   public AstNode getExpression() {
      return this.expression;
   }

   public void setExpression(AstNode var1) {
      this.assertNotNull(var1);
      this.expression = var1;
      var1.setParent(this);
   }

   public AstNode getStatement() {
      return this.statement;
   }

   public void setStatement(AstNode var1) {
      this.assertNotNull(var1);
      this.statement = var1;
      var1.setParent(this);
   }

   public int getLp() {
      return this.lp;
   }

   public void setLp(int var1) {
      this.lp = var1;
   }

   public int getRp() {
      return this.rp;
   }

   public void setRp(int var1) {
      this.rp = var1;
   }

   public void setParens(int var1, int var2) {
      this.lp = var1;
      this.rp = var2;
   }

   @Override
   public String toSource(int var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(this.makeIndent(var1));
      var2.append("with (");
      var2.append(this.expression.toSource(0));
      var2.append(") ");
      if (this.getInlineComment() != null) {
         var2.append(this.getInlineComment().toSource(var1 + 1));
      }

      if (this.statement.getType() == 133) {
         if (this.getInlineComment() != null) {
            var2.append("\n");
         }

         var2.append(this.statement.toSource(var1).trim());
         var2.append("\n");
      } else {
         var2.append("\n").append(this.statement.toSource(var1 + 1));
      }

      return var2.toString();
   }

   @Override
   public void visit(NodeVisitor var1) {
      if (var1.visit(this)) {
         this.expression.visit(var1);
         this.statement.visit(var1);
      }
   }
}
