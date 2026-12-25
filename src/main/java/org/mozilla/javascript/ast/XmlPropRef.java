package org.mozilla.javascript.ast;

public class XmlPropRef extends XmlRef {
   private Name propName;

   public XmlPropRef() {
      this.type = 81;
   }

   public XmlPropRef(int var1) {
      super(var1);
      this.type = 81;
   }

   public XmlPropRef(int var1, int var2) {
      super(var1, var2);
      this.type = 81;
   }

   public Name getPropName() {
      return this.propName;
   }

   public void setPropName(Name var1) {
      this.assertNotNull(var1);
      this.propName = var1;
      var1.setParent(this);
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

      var2.append(this.propName.toSource(0));
      return var2.toString();
   }

   @Override
   public void visit(NodeVisitor var1) {
      if (var1.visit(this)) {
         if (this.namespace != null) {
            this.namespace.visit(var1);
         }

         this.propName.visit(var1);
      }
   }
}
