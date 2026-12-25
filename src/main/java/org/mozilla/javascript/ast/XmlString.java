package org.mozilla.javascript.ast;

public class XmlString extends XmlFragment {
   private String xml;

   public XmlString() {
   }

   public XmlString(int var1) {
      super(var1);
   }

   public XmlString(int var1, String var2) {
      super(var1);
      this.setXml(var2);
   }

   public void setXml(String var1) {
      this.assertNotNull(var1);
      this.xml = var1;
      this.setLength(var1.length());
   }

   public String getXml() {
      return this.xml;
   }

   @Override
   public String toSource(int var1) {
      return this.makeIndent(var1) + this.xml;
   }

   @Override
   public void visit(NodeVisitor var1) {
      var1.visit(this);
   }
}
