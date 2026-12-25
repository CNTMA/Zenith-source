package org.mozilla.javascript.ast;

import org.mozilla.javascript.Token;

public class UnaryExpression extends AstNode {
   private AstNode operand;

   public UnaryExpression() {
   }

   public UnaryExpression(int var1) {
      super(var1);
   }

   public UnaryExpression(int var1, int var2) {
      super(var1, var2);
   }

   public UnaryExpression(int var1, int var2, AstNode var3) {
      this.assertNotNull(var3);
      int var4 = var3.getPosition();
      int var5 = var3.getPosition() + var3.getLength();
      this.setBounds(var4, var5);
      this.setOperator(var1);
      this.setOperand(var3);
   }

   public int getOperator() {
      return this.type;
   }

   public void setOperator(int var1) {
      if (!Token.isValidToken(var1)) {
         throw new IllegalArgumentException("Invalid token: " + var1);
      }

      this.setType(var1);
   }

   public AstNode getOperand() {
      return this.operand;
   }

   public void setOperand(AstNode var1) {
      this.assertNotNull(var1);
      this.operand = var1;
      var1.setParent(this);
   }

   @Override
   public String toSource(int var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(this.makeIndent(var1));
      int var3 = this.getType();
      var2.append(operatorToString(var3));
      if (var3 == 32 || var3 == 31 || var3 == 130) {
         var2.append(" ");
      }

      var2.append(this.operand.toSource());
      return var2.toString();
   }

   @Override
   public void visit(NodeVisitor var1) {
      if (var1.visit(this)) {
         this.operand.visit(var1);
      }
   }
}
