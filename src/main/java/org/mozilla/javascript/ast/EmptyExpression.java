package org.mozilla.javascript.ast;

public class EmptyExpression extends AstNode {
   public EmptyExpression() {
      this.type = 132;
   }

   public EmptyExpression(int var1) {
      super(var1);
      this.type = 132;
   }

   public EmptyExpression(int var1, int var2) {
      super(var1, var2);
      this.type = 132;
   }

   @Override
   public String toSource(int var1) {
      return this.makeIndent(var1);
   }

   @Override
   public void visit(NodeVisitor var1) {
      var1.visit(this);
   }
}
