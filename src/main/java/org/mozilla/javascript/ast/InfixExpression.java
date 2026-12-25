package org.mozilla.javascript.ast;

import org.mozilla.javascript.Token;

public class InfixExpression extends AstNode {
   protected AstNode left;
   protected AstNode right;
   protected int operatorPosition = -1;

   public InfixExpression() {
   }

   public InfixExpression(int var1) {
      super(var1);
   }

   public InfixExpression(int var1, int var2) {
      super(var1, var2);
   }

   public InfixExpression(int var1, int var2, AstNode var3, AstNode var4) {
      super(var1, var2);
      this.setLeft(var3);
      this.setRight(var4);
   }

   public InfixExpression(AstNode var1, AstNode var2) {
      this.setLeftAndRight(var1, var2);
   }

   public InfixExpression(int var1, AstNode var2, AstNode var3, int var4) {
      this.setType(var1);
      this.setOperatorPosition(var4 - var2.getPosition());
      this.setLeftAndRight(var2, var3);
   }

   public void setLeftAndRight(AstNode var1, AstNode var2) {
      this.assertNotNull(var1);
      this.assertNotNull(var2);
      int var3 = var1.getPosition();
      int var4 = var2.getPosition() + var2.getLength();
      this.setBounds(var3, var4);
      this.setLeft(var1);
      this.setRight(var2);
   }

   public int getOperator() {
      return this.getType();
   }

   public void setOperator(int var1) {
      if (!Token.isValidToken(var1)) {
         throw new IllegalArgumentException("Invalid token: " + var1);
      }

      this.setType(var1);
   }

   public AstNode getLeft() {
      return this.left;
   }

   public void setLeft(AstNode var1) {
      this.assertNotNull(var1);
      this.left = var1;
      this.setLineno(var1.getLineno());
      var1.setParent(this);
   }

   public AstNode getRight() {
      return this.right;
   }

   public void setRight(AstNode var1) {
      this.assertNotNull(var1);
      this.right = var1;
      var1.setParent(this);
   }

   public int getOperatorPosition() {
      return this.operatorPosition;
   }

   public void setOperatorPosition(int var1) {
      this.operatorPosition = var1;
   }

   @Override
   public boolean hasSideEffects() {
      switch (this.getType()) {
         case 92:
            return this.right != null && this.right.hasSideEffects();
         case 108:
         case 109:
            return this.left != null && this.left.hasSideEffects() || this.right != null && this.right.hasSideEffects();
         default:
            return super.hasSideEffects();
      }
   }

   @Override
   public String toSource(int var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(this.makeIndent(var1));
      var2.append(this.left.toSource());
      var2.append(" ");
      var2.append(operatorToString(this.getType()));
      var2.append(" ");
      var2.append(this.right.toSource());
      return var2.toString();
   }

   @Override
   public void visit(NodeVisitor var1) {
      if (var1.visit(this)) {
         this.left.visit(var1);
         this.right.visit(var1);
      }
   }
}
