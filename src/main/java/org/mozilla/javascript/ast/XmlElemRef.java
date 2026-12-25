package org.mozilla.javascript.ast;

public class XmlElemRef extends XmlRef {
   private AstNode indexExpr;
   private int lb = -1;
   private int rb = -1;

   public XmlElemRef() {
      this.type = 79;
   }

   public XmlElemRef(int var1) {
      super(var1);
      this.type = 79;
   }

   public XmlElemRef(int var1, int var2) {
      super(var1, var2);
      this.type = 79;
   }

   public AstNode getExpression() {
      return this.indexExpr;
   }

   public void setExpression(AstNode var1) {
      this.assertNotNull(var1);
      this.indexExpr = var1;
      var1.setParent(this);
   }

   public int getLb() {
      return this.lb;
   }

   public void setLb(int var1) {
      this.lb = var1;
   }

   public int getRb() {
      return this.rb;
   }

   public void setRb(int var1) {
      this.rb = var1;
   }

   public void setBrackets(int var1, int var2) {
      this.lb = var1;
      this.rb = var2;
   }

   @Override
   public String toSource(int var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(this.makeIndent(var1));
      if (this.isAttributeAccess()) {
         var2.append("@");
      }

      if (this.namespace != null) {
         var2.append(this.namespace.toSource(0));
         var2.append("::");
      }

      var2.append("[");
      var2.append(this.indexExpr.toSource(0));
      var2.append("]");
      return var2.toString();
   }

   @Override
   public void visit(NodeVisitor var1) {
      if (var1.visit(this)) {
         if (this.namespace != null) {
            this.namespace.visit(var1);
         }

         this.indexExpr.visit(var1);
      }
   }
}
