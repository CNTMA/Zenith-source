package org.mozilla.javascript.ast;

public class ForLoop extends Loop {
   private AstNode initializer;
   private AstNode condition;
   private AstNode increment;

   public ForLoop() {
      this.type = 123;
   }

   public ForLoop(int var1) {
      super(var1);
      this.type = 123;
   }

   public ForLoop(int var1, int var2) {
      super(var1, var2);
      this.type = 123;
   }

   public AstNode getInitializer() {
      return this.initializer;
   }

   public void setInitializer(AstNode var1) {
      this.assertNotNull(var1);
      this.initializer = var1;
      var1.setParent(this);
   }

   public AstNode getCondition() {
      return this.condition;
   }

   public void setCondition(AstNode var1) {
      this.assertNotNull(var1);
      this.condition = var1;
      var1.setParent(this);
   }

   public AstNode getIncrement() {
      return this.increment;
   }

   public void setIncrement(AstNode var1) {
      this.assertNotNull(var1);
      this.increment = var1;
      var1.setParent(this);
   }

   @Override
   public String toSource(int var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(this.makeIndent(var1));
      var2.append("for (");
      var2.append(this.initializer.toSource(0));
      var2.append("; ");
      var2.append(this.condition.toSource(0));
      var2.append("; ");
      var2.append(this.increment.toSource(0));
      var2.append(") ");
      if (this.getInlineComment() != null) {
         var2.append(this.getInlineComment().toSource()).append("\n");
      }

      if (this.body.getType() == 133) {
         String var3 = this.body.toSource(var1);
         if (this.getInlineComment() == null) {
            var3 = var3.trim();
         }

         var2.append(var3).append("\n");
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
         this.initializer.visit(var1);
         this.condition.visit(var1);
         this.increment.visit(var1);
         this.body.visit(var1);
      }
   }
}
