package org.mozilla.javascript.ast;

public class XmlDotQuery extends InfixExpression {
   private int rp = -1;

   public XmlDotQuery() {
      this.type = 150;
   }

   public XmlDotQuery(int var1) {
      super(var1);
      this.type = 150;
   }

   public XmlDotQuery(int var1, int var2) {
      super(var1, var2);
      this.type = 150;
   }

   public int getRp() {
      return this.rp;
   }

   public void setRp(int var1) {
      this.rp = var1;
   }

   @Override
   public String toSource(int var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(this.makeIndent(var1));
      var2.append(this.getLeft().toSource(0));
      var2.append(".(");
      var2.append(this.getRight().toSource(0));
      var2.append(")");
      return var2.toString();
   }
}
