package org.mozilla.javascript.ast;

public class DoLoop extends Loop {
   private AstNode condition;
   private int whilePosition = -1;

   public DoLoop() {
      this.type = 122;
   }

   public DoLoop(int var1) {
      super(var1);
      this.type = 122;
   }

   public DoLoop(int var1, int var2) {
      super(var1, var2);
      this.type = 122;
   }

   public AstNode getCondition() {
      return this.condition;
   }

   public void setCondition(AstNode var1) {
      this.assertNotNull(var1);
      this.condition = var1;
      var1.setParent(this);
   }

   public int getWhilePosition() {
      return this.whilePosition;
   }

   public void setWhilePosition(int var1) {
      this.whilePosition = var1;
   }

   @Override
   public String toSource(int var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(this.makeIndent(var1));
      var2.append("do ");
      if (this.getInlineComment() != null) {
         var2.append(this.getInlineComment().toSource(var1 + 1)).append("\n");
      }

      var2.append(this.body.toSource(var1).trim());
      var2.append(" while (");
      var2.append(this.condition.toSource(0));
      var2.append(");\n");
      return var2.toString();
   }

   @Override
   public void visit(NodeVisitor var1) {
      if (var1.visit(this)) {
         this.body.visit(var1);
         this.condition.visit(var1);
      }
   }
}
