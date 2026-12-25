package org.mozilla.javascript.ast;

public class RegExpLiteral extends AstNode {
   private String value;
   private String flags;

   public RegExpLiteral() {
      this.type = 48;
   }

   public RegExpLiteral(int var1) {
      super(var1);
      this.type = 48;
   }

   public RegExpLiteral(int var1, int var2) {
      super(var1, var2);
      this.type = 48;
   }

   public String getValue() {
      return this.value;
   }

   public void setValue(String var1) {
      this.assertNotNull(var1);
      this.value = var1;
   }

   public String getFlags() {
      return this.flags;
   }

   public void setFlags(String var1) {
      this.flags = var1;
   }

   @Override
   public String toSource(int var1) {
      return this.makeIndent(var1) + "/" + this.value + "/" + (this.flags == null ? "" : this.flags);
   }

   @Override
   public void visit(NodeVisitor var1) {
      var1.visit(this);
   }
}
