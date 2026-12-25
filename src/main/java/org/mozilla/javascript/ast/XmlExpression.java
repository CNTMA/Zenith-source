package org.mozilla.javascript.ast;

public class XmlExpression extends XmlFragment {
   private AstNode expression;
   private boolean isXmlAttribute;

   public XmlExpression() {
   }

   public XmlExpression(int var1) {
      super(var1);
   }

   public XmlExpression(int var1, int var2) {
      super(var1, var2);
   }

   public XmlExpression(int var1, AstNode var2) {
      super(var1);
      this.setExpression(var2);
   }

   public AstNode getExpression() {
      return this.expression;
   }

   public void setExpression(AstNode var1) {
      this.assertNotNull(var1);
      this.expression = var1;
      var1.setParent(this);
   }

   public boolean isXmlAttribute() {
      return this.isXmlAttribute;
   }

   public void setIsXmlAttribute(boolean var1) {
      this.isXmlAttribute = var1;
   }

   @Override
   public String toSource(int var1) {
      return this.makeIndent(var1) + "{" + this.expression.toSource(var1) + "}";
   }

   @Override
   public void visit(NodeVisitor var1) {
      if (var1.visit(this)) {
         this.expression.visit(var1);
      }
   }
}
