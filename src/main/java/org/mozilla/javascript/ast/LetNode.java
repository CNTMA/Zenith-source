package org.mozilla.javascript.ast;

public class LetNode extends Scope {
   private VariableDeclaration variables;
   private AstNode body;
   private int lp = -1;
   private int rp = -1;

   public LetNode() {
      this.type = 162;
   }

   public LetNode(int var1) {
      super(var1);
      this.type = 162;
   }

   public LetNode(int var1, int var2) {
      super(var1, var2);
      this.type = 162;
   }

   public VariableDeclaration getVariables() {
      return this.variables;
   }

   public void setVariables(VariableDeclaration var1) {
      this.assertNotNull(var1);
      this.variables = var1;
      var1.setParent(this);
   }

   public AstNode getBody() {
      return this.body;
   }

   public void setBody(AstNode var1) {
      this.body = var1;
      if (var1 != null) {
         var1.setParent(this);
      }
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
      String var2 = this.makeIndent(var1);
      StringBuilder var3 = new StringBuilder();
      var3.append(var2);
      var3.append("let (");
      this.printList(this.variables.getVariables(), var3);
      var3.append(") ");
      if (this.body != null) {
         var3.append(this.body.toSource(var1));
      }

      return var3.toString();
   }

   @Override
   public void visit(NodeVisitor var1) {
      if (var1.visit(this)) {
         this.variables.visit(var1);
         if (this.body != null) {
            this.body.visit(var1);
         }
      }
   }
}
