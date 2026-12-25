package org.mozilla.javascript.ast;

public class TaggedTemplateLiteral extends AstNode {
   private AstNode target;
   private AstNode templateLiteral;

   public TaggedTemplateLiteral() {
      this.type = 173;
   }

   public TaggedTemplateLiteral(int var1) {
      super(var1);
      this.type = 173;
   }

   public TaggedTemplateLiteral(int var1, int var2) {
      super(var1, var2);
      this.type = 173;
   }

   public AstNode getTarget() {
      return this.target;
   }

   public void setTarget(AstNode var1) {
      this.target = var1;
      var1.setParent(this);
   }

   public AstNode getTemplateLiteral() {
      return this.templateLiteral;
   }

   public void setTemplateLiteral(AstNode var1) {
      this.templateLiteral = var1;
      var1.setParent(this);
   }

   @Override
   public String toSource(int var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(this.makeIndent(var1));
      var2.append(this.target.toSource(0));
      var2.append(this.templateLiteral.toSource(0));
      return var2.toString();
   }

   @Override
   public void visit(NodeVisitor var1) {
      if (var1.visit(this)) {
         this.target.visit(var1);
         this.templateLiteral.visit(var1);
      }
   }
}
