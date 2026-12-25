package org.mozilla.javascript.ast;

public class ParenthesizedExpression extends AstNode {
   private AstNode expression;

   public ParenthesizedExpression() {
      this.type = 90;
   }

   public ParenthesizedExpression(int var1) {
      super(var1);
      this.type = 90;
   }

   public ParenthesizedExpression(int var1, int var2) {
      super(var1, var2);
      this.type = 90;
   }

   public ParenthesizedExpression(AstNode var1) {
      this(var1 != null ? var1.getPosition() : 0, var1 != null ? var1.getLength() : 1, var1);
   }

   public ParenthesizedExpression(int var1, int var2, AstNode var3) {
      super(var1, var2);
      this.type = 90;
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
      return this.makeIndent(var1) + "(" + this.expression.toSource(0) + ")";
   }

   @Override
   public void visit(NodeVisitor var1) {
      if (var1.visit(this)) {
         this.expression.visit(var1);
      }
   }
}
