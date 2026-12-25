package org.mozilla.javascript.ast;

public class ThrowStatement extends AstNode {
   private AstNode expression;

   public ThrowStatement() {
      this.type = 50;
   }

   public ThrowStatement(int var1) {
      super(var1);
      this.type = 50;
   }

   public ThrowStatement(int var1, int var2) {
      super(var1, var2);
      this.type = 50;
   }

   public ThrowStatement(AstNode var1) {
      this.type = 50;
      this.setExpression(var1);
   }

   public ThrowStatement(int var1, AstNode var2) {
      super(var1, var2.getLength());
      this.type = 50;
      this.setExpression(var2);
   }

   public ThrowStatement(int var1, int var2, AstNode var3) {
      super(var1, var2);
      this.type = 50;
      this.setExpression(var3);
   }

   public AstNode getExpression() {
      return this.expression;
   }

   public void setExpression(AstNode var1) {
      this.assertNotNull(var1);
      this.expression = var1;
      var1.setParent(this);
   }

   @Override
   public String toSource(int var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(this.makeIndent(var1));
      var2.append("throw");
      var2.append(" ");
      var2.append(this.expression.toSource(0));
      var2.append(";\n");
      return var2.toString();
   }

   @Override
   public void visit(NodeVisitor var1) {
      if (var1.visit(this)) {
         this.expression.visit(var1);
      }
   }
}
