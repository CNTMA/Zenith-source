package org.mozilla.javascript.ast;

import org.mozilla.javascript.Token;

public class UpdateExpression extends AstNode {
   private AstNode operand;
   private boolean isPostfix;

   public UpdateExpression() {
   }

   public UpdateExpression(int var1) {
      super(var1);
   }

   public UpdateExpression(int var1, int var2) {
      super(var1, var2);
   }

   public UpdateExpression(int var1, int var2, AstNode var3) {
      this(var1, var2, var3, false);
   }

   public UpdateExpression(int var1, int var2, AstNode var3, boolean var4) {
      this.assertNotNull(var3);
      int var5 = var4 ? var3.getPosition() : var2;
      int var6 = var4 ? var2 + 2 : var3.getPosition() + var3.getLength();
      this.setBounds(var5, var6);
      this.setOperator(var1);
      this.setOperand(var3);
      this.isPostfix = var4;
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

   public boolean isPostfix() {
      return this.isPostfix;
   }

   public boolean isPrefix() {
      return !this.isPostfix;
   }

   public void setIsPostfix(boolean var1) {
      this.isPostfix = var1;
   }

   @Override
   public String toSource(int var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(this.makeIndent(var1));
      int var3 = this.getType();
      if (!this.isPostfix) {
         var2.append(operatorToString(var3));
      }

      var2.append(this.operand.toSource());
      if (this.isPostfix) {
         var2.append(operatorToString(var3));
      }

      return var2.toString();
   }

   @Override
   public void visit(NodeVisitor var1) {
      if (var1.visit(this)) {
         this.operand.visit(var1);
      }
   }
}
