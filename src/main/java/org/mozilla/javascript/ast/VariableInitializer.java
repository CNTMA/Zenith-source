package org.mozilla.javascript.ast;

public class VariableInitializer extends AstNode {
   private AstNode target;
   private AstNode initializer;

   public void setNodeType(int var1) {
      if (var1 != 126 && var1 != 158 && var1 != 157) {
         throw new IllegalArgumentException("invalid node type");
      }

      this.setType(var1);
   }

   public VariableInitializer() {
      this.type = 126;
   }

   public VariableInitializer(int var1) {
      super(var1);
      this.type = 126;
   }

   public VariableInitializer(int var1, int var2) {
      super(var1, var2);
      this.type = 126;
   }

   public boolean isDestructuring() {
      return !(this.target instanceof Name);
   }

   public AstNode getTarget() {
      return this.target;
   }

   public void setTarget(AstNode var1) {
      if (var1 == null) {
         throw new IllegalArgumentException("invalid target arg");
      }

      this.target = var1;
      var1.setParent(this);
   }

   public AstNode getInitializer() {
      return this.initializer;
   }

   public void setInitializer(AstNode var1) {
      this.initializer = var1;
      if (var1 != null) {
         var1.setParent(this);
      }
   }

   @Override
   public String toSource(int var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(this.makeIndent(var1));
      var2.append(this.target.toSource(0));
      if (this.initializer != null) {
         var2.append(" = ");
         var2.append(this.initializer.toSource(0));
      }

      return var2.toString();
   }

   @Override
   public void visit(NodeVisitor var1) {
      if (var1.visit(this)) {
         this.target.visit(var1);
         if (this.initializer != null) {
            this.initializer.visit(var1);
         }
      }
   }
}
