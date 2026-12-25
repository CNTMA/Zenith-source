package org.mozilla.javascript.ast;

public class XmlMemberGet extends InfixExpression {
   public XmlMemberGet() {
      this.type = 147;
   }

   public XmlMemberGet(int var1) {
      super(var1);
      this.type = 147;
   }

   public XmlMemberGet(int var1, int var2) {
      super(var1, var2);
      this.type = 147;
   }

   public XmlMemberGet(int var1, int var2, AstNode var3, XmlRef var4) {
      super(var1, var2, var3, var4);
      this.type = 147;
   }

   public XmlMemberGet(AstNode var1, XmlRef var2) {
      super(var1, var2);
      this.type = 147;
   }

   public XmlMemberGet(AstNode var1, XmlRef var2, int var3) {
      super(147, var1, var2, var3);
      this.type = 147;
   }

   public AstNode getTarget() {
      return this.getLeft();
   }

   public void setTarget(AstNode var1) {
      this.setLeft(var1);
   }

   public XmlRef getMemberRef() {
      return (XmlRef)this.getRight();
   }

   public void setProperty(XmlRef var1) {
      this.setRight(var1);
   }

   @Override
   public String toSource(int var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(this.makeIndent(var1));
      var2.append(this.getLeft().toSource(0));
      var2.append(this.dotsToString());
      var2.append(this.getRight().toSource(0));
      return var2.toString();
   }

   private String dotsToString() {
      switch (this.getType()) {
         case 112:
            return ".";
         case 147:
            return "..";
         default:
            throw new IllegalArgumentException("Invalid type of XmlMemberGet: " + this.getType());
      }
   }
}
